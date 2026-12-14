package lk.ijse.nexora.model.core;

import java.math.BigDecimal;
import java.sql.*;
import java.time.*;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

import static lk.ijse.nexora.model.core.Rows.values;

/** The local application's use-case boundary. All writes enforce roles and business rules here. */
public final class Backend {

    public record Session(String token) {

    }

    private final Database db;

    private final Map<String,Long> sessions=new ConcurrentHashMap<>();

    public Backend(Database db) {
        this.db=db;
        db.initialize();
    }

    public boolean needsSetup() {
        return db.read(c->Rows.all(c,"User").isEmpty());
    }

    public Session setup(String username,String password) {
        long id=db.write(c->{
            Rows.query(c,"SELECT `version` FROM `NexoraMigration` WHERE `version`=1 FOR UPDATE");
            if(!Rows.all(c,"User").isEmpty())throw new BackendException("An administrator already exists. Sign in.");
            if(username==null || !username.matches("[A-Za-z0-9_.-]{3,50}"))throw new BackendException("Choose a username of 3–50 letters, digits, dots, underscores or hyphens.");
            var user=Rows.insert(c,"User",values("username",username,"password_hash",Passwords.hash(password),"role","ADMIN","active",true));
            long key=((Number)user.get("user_id")).longValue();
            audit(c,new Access.Actor(key,username,"ADMIN"),"CREATE","User",user);
            return key;
        });
        return issue(id);
    }
    public Session login(String identity,String password) {
        long id=db.read(c->{
            var users=Rows.query(c,"SELECT * FROM `User` WHERE LOWER(`username`)=LOWER(?) OR LOWER(`email`)=LOWER(?)",identity==null?"":identity.trim(),identity==null?"":identity.trim());
            if(users.size()!=1 || !Boolean.TRUE.equals(users.getFirst().get("active")) || !Passwords.verify(password,Objects.toString(users.getFirst().get("password_hash"),"")))
                throw new BackendException("Invalid username/email or password, or this account is inactive.");
            return ((Number)users.getFirst().get("user_id")).longValue();
        });
        Session session=issue(id);
        db.write(c->{audit(c,actor(c,session),"LOGIN","User",values("user_id",id));return null;});
        return session;
    }
    private Session issue(long id) {String token=UUID.randomUUID().toString();sessions.put(token,id);return new Session(token);}
    public void logout(Session session) {if(session!=null)sessions.remove(session.token());}
    private Access.Actor actor(Connection c,Session session) throws SQLException {
        Long id=session==null?null:sessions.get(session.token());
        if(id==null)throw new BackendException("Sign in to continue.");
        var user=Rows.get(c,"User",id);
        if(!Boolean.TRUE.equals(user.get("active"))) {logout(session);throw new BackendException("Your account is inactive.");}
        return new Access.Actor(id,user.get("username").toString(),user.get("role").toString());
    }
    public Map<String,Object> profile(Session session) {return db.read(c->{var a=actor(c,session);return clean(Rows.get(c,"User",a.id()));});}
    public List<Map<String,Object>> list(Session session,String entity) {
        Schema.entity(entity);
        return db.read(c->{var a=actor(c,session);List<Map<String,Object>> result=new ArrayList<>();
            for(var row:Rows.all(c,entity))if(Access.read(c,a,entity,row))result.add(clean(row));
            return result;
        });
    }
    public Map<String,Object> get(Session session,String entity,Map<String,Object> key) {
        return db.read(c->{var a=actor(c,session);var row=Rows.get(c,entity,key);Access.require(Access.read(c,a,entity,row));return clean(row);});
    }
    public Map<String,Object> create(Session session,String entity,Map<String,Object> input) {
        return db.write(c->{var a=actor(c,session);return clean(save(c,a,entity,null,input));});
    }
    public Map<String,Object> update(Session session,String entity,Map<String,Object> key,Map<String,Object> input) {
        return db.write(c->{var a=actor(c,session);return clean(save(c,a,entity,key,input));});
    }
    private Map<String,Object> save(Connection c,Access.Actor a,String entity,Map<String,Object> key,Map<String,Object> input) throws SQLException {
        Schema.Entity e=Schema.entity(entity);boolean create=key==null;
        Map<String,Object> before=create?Map.of():Rows.lock(c,entity,key);
        if(!create)Access.require(Access.read(c,a,entity,before));
        Map<String,Object> changes=Rules.normalize(e,input,create);
        if(!create)changes.entrySet().removeIf(x->Objects.equals(x.getValue(),before.get(x.getKey()))||Rules.same(x.getValue(),before.get(x.getKey())));
        Access.write(c,a,entity,create?"CREATE":"UPDATE",before,changes);
        if(entity.equals("User") && changes.get("password_hash")!=null)changes.put("password_hash",Passwords.hash(changes.get("password_hash").toString()));
        for(String field:List.of("recorded_by","updated_by"))if(e.columns().stream().anyMatch(x->x.name().equals(field)))changes.put(field,a.id());
        if(entity.equals("LeaveRequest") && !a.staff() && create)changes.put("employee_id",Access.employee(c,a));
        if(entity.equals("ServiceRequest") && a.role().equals("CLIENT") && create) {
            var clients=Rows.query(c,"SELECT `client_id` FROM `Client` WHERE `user_id`=? AND `active`=TRUE",a.id());
            if(clients.size()!=1)throw new BackendException("Your account needs an active client profile.");
            changes.put("client_id",clients.getFirst().get("client_id"));changes.put("status","PENDING");
        }
        Map<String,Object> row=new LinkedHashMap<>(before);row.putAll(changes);
        Rules.validate(c,e,row);
        for(var ref:e.references())if(row.get(ref.column())!=null) {
            var parent=Rows.get(c,ref.table(),row.get(ref.column()));
            if(!a.staff() && !(entity.equals("Client") && ref.table().equals("User") &&
                    Rules.same(parent.get("user_id"),a.id())))
                Access.require(Access.read(c,a,ref.table(),parent));
            if(create && Boolean.FALSE.equals(parent.get("active")))throw new BackendException("Choose an active "+ref.table()+" record.");
        }
        if(!a.staff())Access.require(Access.read(c,a,entity,row));
        businessRules(c,a,entity,before,row,create);
        Map<String,Object> saved;
        if(create)saved=Rows.insert(c,entity,changes);
        else {Rows.update(c,entity,key,changes);saved=Rows.get(c,entity,key);}
        audit(c,a,create?"CREATE":"UPDATE",entity,saved);
        if(Set.of("ContentVersion","DesignRevision").contains(entity)) {
            String parent=entity.equals("ContentVersion")?"Content":"Design";
            String field=entity.equals("ContentVersion")?"content_id":"design_id";
            Rows.update(c,parent,values(field,row.get(field)),values("status","DRAFT"));
        }
        if(entity.equals("SalaryPayment")) {
            var payroll=Rows.lock(c,"Payroll",row.get("payroll_id"));
            if(payrollBalance(c,payroll).signum()==0)Rows.update(c,"Payroll",payroll,values("status","PAID"));
        }
        return saved;
    }
    private void businessRules(Connection c,Access.Actor a,String entity,Map<String,Object> old,Map<String,Object> row,boolean create) throws SQLException {
        if(!create) {
            String ownershipField=switch(entity) {
                case "Campaign" -> "quotation_id";
                case "Project","Task","Content","Design" -> "campaign_id";
                case "SocialAccount","Subscription" -> "client_id";
                default -> null;
            };
            if(ownershipField!=null && !Rules.same(old.get(ownershipField),row.get(ownershipField)))throw new BackendException("This record's client/campaign relationship cannot be changed. Create a new record instead.");
        }
        if(entity.equals("User")) {
            if(!row.get("username").toString().matches("[A-Za-z0-9_.-]{3,50}"))throw new BackendException("Use a username of 3–50 letters, digits, dots, underscores or hyphens.");
            if(!Rows.query(c,"SELECT `user_id` FROM `User` WHERE LOWER(`username`)=LOWER(?) AND `user_id`<>?",row.get("username"),row.getOrDefault("user_id",0)).isEmpty())throw new BackendException("This username is already in use.");
            if(row.get("email")!=null && !Rows.query(c,"SELECT `user_id` FROM `User` WHERE LOWER(`email`)=LOWER(?) AND `user_id`<>?",row.get("email"),row.getOrDefault("user_id",0)).isEmpty())throw new BackendException("This email is already in use.");
            if(!create && Rules.same(row.get("user_id"),a.id()) && (!Objects.equals(row.get("role"),"ADMIN") || Boolean.FALSE.equals(row.get("active"))))throw new BackendException("You cannot remove your own administrator access.");
            if(!create && !Objects.equals(old.get("role"),row.get("role"))) {
                if(!Objects.equals(row.get("role"),"CLIENT") && !Rows.query(c,"SELECT `client_id` FROM `Client` WHERE `user_id`=?",row.get("user_id")).isEmpty())throw new BackendException("Unlink the client profile before changing this user's role.");
                if(Objects.equals(row.get("role"),"CLIENT") && !Rows.query(c,"SELECT `employee_id` FROM `Employee` WHERE `user_id`=?",row.get("user_id")).isEmpty())throw new BackendException("Unlink the employee profile before changing this user's role.");
            }
        }
        if(Set.of("Client","Employee").contains(entity) && row.get("user_id")!=null) {
            var linked=Rows.get(c,"User",row.get("user_id"));
            if(entity.equals("Client") && !Objects.equals(linked.get("role"),"CLIENT"))throw new BackendException("A client profile must link to a CLIENT user.");
            if(entity.equals("Employee") && Objects.equals(linked.get("role"),"CLIENT"))throw new BackendException("An employee profile must link to a staff user.");
        }
        if(entity.equals("Notification") && !Objects.equals(row.get("channel"),"IN_APP"))throw new BackendException("Notifications use the IN_APP channel.");
        if(entity.equals("Approval"))Access.deny();
        if(Set.of("Payment","SalaryPayment").contains(entity)) {
            if(!create)throw new BackendException("Recorded payments are immutable. Record a refund or a correcting transaction.");
            BigDecimal amount=Rules.decimal(row,"amount");if(amount.signum()<=0)throw new BackendException("Payment amount must be greater than zero.");
            if(entity.equals("Payment")) {
                var invoice=Rows.lock(c,"Invoice",row.get("invoice_id"));BigDecimal total=invoiceTotal(c,invoice);BigDecimal paid=paid(c,row.get("invoice_id"));
                if(Objects.equals(row.get("type"),"REFUND")) {if(amount.compareTo(paid)>0)throw new BackendException("Refund exceeds the amount paid.");}
                else if(amount.compareTo(total.subtract(paid))>0)throw new BackendException("Payment exceeds the outstanding invoice balance.");
            } else {
                var payroll=Rows.lock(c,"Payroll",row.get("payroll_id"));
                if(!Objects.equals(payroll.get("status"),"PROCESSED"))throw new BackendException("Process the payroll before recording salary payments.");
                if(amount.compareTo(payrollBalance(c,payroll))>0)throw new BackendException("Salary payment exceeds the payroll balance.");
            }
        }
        if(entity.equals("Invoice") || entity.equals("InvoiceItem"))throw new BackendException("Create invoices using Convert to invoice or Bill subscription. Issued invoice details are immutable.");
        if(entity.equals("Quotation")) {
            if(create && !Objects.equals(row.get("status"),"DRAFT"))throw new BackendException("New quotations must start as DRAFT.");
            if(!create && !Objects.equals(old.get("status"),"DRAFT"))throw new BackendException("Revise the quotation before editing it.");
            if(!Objects.equals(row.get("status"),"DRAFT"))throw new BackendException("Use Submit for review to send this quotation.");
            if(create && (Rules.decimal(row,"revision_no").intValue()!=1 || row.get("supersedes_id")!=null))throw new BackendException("Use Revise quotation to create a revision.");
            if(!create && (!Rules.same(old.get("revision_no"),row.get("revision_no")) || !Objects.equals(old.get("supersedes_id"),row.get("supersedes_id"))))throw new BackendException("Revision metadata cannot be edited.");
            if(row.get("subscription_id")!=null && !Rules.same(Rows.get(c,"Subscription",row.get("subscription_id")).get("client_id"),Rows.get(c,"ServiceRequest",row.get("request_id")).get("client_id")))throw new BackendException("The quotation and subscription must belong to the same client.");
        }
        if(entity.equals("QuotationItem")) {
            if(!Objects.equals(Rows.lock(c,"Quotation",row.get("quotation_id")).get("status"),"DRAFT"))throw new BackendException("Only draft quotation items can be changed.");
            if(!create && !Rules.same(old.get("quotation_id"),row.get("quotation_id")))throw new BackendException("Quotation items cannot be moved.");
        }
        if(entity.equals("Campaign")) {
            var quote=Rows.get(c,"Quotation",row.get("quotation_id"));
            if(!Objects.equals(quote.get("status"),"APPROVED"))throw new BackendException("A campaign requires an approved quotation.");
            if(!create && sum(c,"SELECT COALESCE(SUM(`amount`),0) AS n FROM `AdExpense` WHERE `campaign_id`=?",row.get("campaign_id")).compareTo(Rules.decimal(row,"ad_budget"))>0)throw new BackendException("The advertising budget cannot be reduced below recorded expenses.");
        }
        if(entity.equals("ServiceRequest")&&!create&&!Rules.same(old.get("client_id"),row.get("client_id"))&&!Rows.query(c,"SELECT `quotation_id` FROM `Quotation` WHERE `request_id`=?",row.get("request_id")).isEmpty())throw new BackendException("A request with quotations cannot be transferred to another client.");
        if(entity.equals("Payroll")) {
            if(Objects.equals(row.get("status"),"PAID") && !Objects.equals(old.get("status"),"PAID"))throw new BackendException("Payroll becomes PAID when all salary payments are recorded.");
            if(!create && (!Rows.query(c,"SELECT `salary_payment_id` FROM `SalaryPayment` WHERE `payroll_id`=?",old.get("payroll_id")).isEmpty()))throw new BackendException("Payroll with recorded payments cannot be changed.");
        }
        if(entity.equals("LeaveRequest")) {
            if(create && !Objects.equals(row.get("status"),"PENDING"))throw new BackendException("Leave requests must start as PENDING.");
            if(!create && !Objects.equals(old.get("status"),row.get("status")) && !Objects.equals(row.get("status"),"CANCELLED"))throw new BackendException("Use Approve leave or Reject leave.");
        }
        if(Set.of("Content","Design").contains(entity)) {
            if(create && !Objects.equals(row.get("status"),"DRAFT"))throw new BackendException("New work must start as DRAFT.");
            if(!create && !Objects.equals(old.get("status"),row.get("status")) && !Set.of("DRAFT","IN_PROGRESS","CANCELLED").contains(row.get("status")))throw new BackendException("Use Submit for review and approval actions to change this status.");
        }
        if(Set.of("ContentVersion","DesignRevision").contains(entity)) {
            if(!create)throw new BackendException("Versions are immutable. Add a new version.");
            if(entity.equals("ContentVersion") && row.get("body")==null && row.get("file_uri")==null)throw new BackendException("A content version needs text or a local file reference.");
            String parent=entity.equals("ContentVersion")?"Content":"Design",fk=entity.equals("ContentVersion")?"content_id":"design_id",version=entity.equals("ContentVersion")?"version_no":"revision_no";
            Rows.lock(c,parent,row.get(fk));
            var latest=Rows.query(c,"SELECT MAX("+Schema.quote(version)+") AS n FROM "+Schema.quote(entity)+" WHERE "+Schema.quote(fk)+"=?",row.get(fk));
            int next=latest.getFirst().get("n")==null?1:((Number)latest.getFirst().get("n")).intValue()+1;
            if(Rules.decimal(row,version).intValue()!=next)throw new BackendException("The next version number must be "+next+".");
            var p=Rows.get(c,parent,row.get(fk));
            if(Objects.equals(p.get("status"),"COMPLETED"))throw new BackendException("Completed work cannot be revised.");
        }
        if(entity.equals("SocialPost")) {
            var version=Rows.get(c,"ContentVersion",row.get("content_version_id"));var content=Rows.get(c,"Content",version.get("content_id"));
            var account=Rows.get(c,"SocialAccount",row.get("account_id"));
            if(!Rules.same(clientForCampaign(c,content.get("campaign_id")),account.get("client_id")))throw new BackendException("The social account belongs to a different client.");
            if(!Objects.equals(content.get("status"),"APPROVED") || latestVersion(c,"Content",content).number()!=((Number)version.get("version_no")).intValue())throw new BackendException("Schedule the latest approved content version.");
            if(Objects.equals(row.get("status"),"PUBLISHED"))throw new BackendException("Use Record published to confirm a post was published manually.");
            if(!create && Objects.equals(old.get("status"),"PUBLISHED"))throw new BackendException("Published posts cannot be changed.");
        }
        if(row.get("account_id")!=null && row.get("campaign_id")!=null) {
            var account=Rows.get(c,"SocialAccount",row.get("account_id"));
            if(!Rules.same(account.get("client_id"),clientForCampaign(c,row.get("campaign_id"))))throw new BackendException("Campaign and social account must belong to the same client.");
        }
        if(entity.equals("Subscription") && row.get("start_date") instanceof LocalDate start && ((LocalDate)row.get("next_bill_date")).isBefore(start))throw new BackendException("Next bill date cannot precede the subscription start date.");
        if(entity.equals("AdExpense")) {
            var campaign=Rows.lock(c,"Campaign",row.get("campaign_id"));
            BigDecimal sum=sum(c,"SELECT COALESCE(SUM(`amount`),0) AS n FROM `AdExpense` WHERE `campaign_id`=? AND `expense_id`<>?",row.get("campaign_id"),row.getOrDefault("expense_id",0));
            if(sum.add(Rules.decimal(row,"amount")).compareTo(Rules.decimal(campaign,"ad_budget"))>0)throw new BackendException("This expense exceeds the campaign advertising budget.");
        }
        if(entity.equals("CampaignReport")) {
            Rows.lock(c,"Campaign",row.get("campaign_id"));
            for(var existing:Rows.query(c,"SELECT `report_id` FROM `CampaignReport` WHERE `campaign_id`=? AND `period_start`<=? AND `period_end`>=?",row.get("campaign_id"),row.get("period_end"),row.get("period_start")))
                if(!Rules.same(existing.get("report_id"),row.get("report_id")))throw new BackendException("Campaign reporting periods cannot overlap.");
        }
    }
    public void delete(Session session,String entity,Map<String,Object> key) {
        db.write(c->{var a=actor(c,session);var row=Rows.lock(c,entity,key);Access.require(Access.read(c,a,entity,row));Access.write(c,a,entity,"DELETE",row,Map.of());
            if(Set.of("Payment","SalaryPayment","Invoice","InvoiceItem","ContentVersion","DesignRevision","User").contains(entity))throw new BackendException("This record must be retained. Deactivate, cancel, refund, or add a revision instead.");
            if(entity.equals("Quotation") && !Objects.equals(row.get("status"),"DRAFT"))throw new BackendException("Submitted quotations must be retained.");
            if(entity.equals("QuotationItem") && !Objects.equals(Rows.lock(c,"Quotation",row.get("quotation_id")).get("status"),"DRAFT"))throw new BackendException("Only draft quotation items can be deleted.");
            if(entity.equals("LeaveRequest") && !Objects.equals(row.get("status"),"PENDING"))throw new BackendException("Reviewed leave requests must be retained.");
            Rows.delete(c,entity,row);audit(c,a,"DELETE",entity,row);return null;
        });
    }
    public void changePassword(Session session,String oldPassword,String newPassword) {
        db.write(c->{var a=actor(c,session);var user=Rows.get(c,"User",a.id());
            if(!Passwords.verify(oldPassword,user.get("password_hash").toString()))throw new BackendException("Current password is incorrect.");
            Rows.update(c,"User",user,values("password_hash",Passwords.hash(newPassword)));audit(c,a,"PASSWORD_CHANGED","User",user);return null;
        });
        Long id=sessions.get(session.token());sessions.entrySet().removeIf(x->Objects.equals(x.getValue(),id)&&!x.getKey().equals(session.token()));
    }
    public void resetPassword(Session session,long userId,String newPassword) {
        db.write(c->{var a=actor(c,session);Access.require(a.role().equals("ADMIN"));var user=Rows.get(c,"User",userId);
            Rows.update(c,"User",user,values("password_hash",Passwords.hash(newPassword)));audit(c,a,"PASSWORD_RESET","User",user);return null;});
        sessions.entrySet().removeIf(x->x.getValue()==userId);
    }
    public void submit(Session session,String entity,long id) {
        db.write(c->{var a=actor(c,session);Access.require(Set.of("Quotation","Content","Design").contains(entity));var row=Rows.lock(c,entity,id);
            Access.require(Access.read(c,a,entity,row) && !a.role().equals("CLIENT"));
            if(!Set.of("DRAFT","IN_PROGRESS").contains(row.get("status")))throw new BackendException("Only draft work can be submitted.");
            Version version=latestVersion(c,entity,row);
            if(!Rows.query(c,"SELECT `approval_id` FROM `Approval` WHERE `subject_type`=? AND `subject_id`=? AND `version_no`=?",entity,id,version.number()).isEmpty())throw new BackendException("Add a new version or quotation revision before resubmitting reviewed work.");
            if(entity.equals("Quotation")) {
                if(((LocalDate)row.get("valid_until")).isBefore(LocalDate.now()))throw new BackendException("The quotation has expired.");
                if(quotationTotal(c,row).signum()<=0)throw new BackendException("Add quotation items and a valid discount before submitting.");
            }
            Rows.update(c,entity,row,values("status",entity.equals("Quotation")?"SENT":"IN_REVIEW"));
            audit(c,a,"SUBMIT",entity,row);notifyStaff(c,"APPROVAL",entity,id,"Approval requested for "+entity+" #"+id);return null;
        });
    }
    private record Version(int number,long id) {}
    private Version latestVersion(Connection c,String entity,Map<String,Object> row) throws SQLException {
        if(entity.equals("Quotation"))return new Version(((Number)row.get("revision_no")).intValue(),((Number)row.get("quotation_id")).longValue());
        String table=entity.equals("Content")?"ContentVersion":"DesignRevision",fk=entity.equals("Content")?"content_id":"design_id",version=entity.equals("Content")?"version_no":"revision_no";
        var list=Rows.query(c,"SELECT * FROM "+Schema.quote(table)+" WHERE "+Schema.quote(fk)+"=? ORDER BY "+Schema.quote(version)+" DESC",row.get(fk));
        if(list.isEmpty())throw new BackendException("Add a version or revision before submitting for review.");
        var latest=list.getFirst();return new Version(((Number)latest.get(version)).intValue(),((Number)latest.get(Schema.entity(table).keys().getFirst())).longValue());
    }
    public void review(Session session,String entity,long id,String decision,String comments) {
        db.write(c->{var a=actor(c,session);Access.require(Set.of("Quotation","Content","Design").contains(entity));
            Access.require(a.staff()||a.role().equals("CLIENT"));
            if(!Set.of("APPROVED","REJECTED","REVISION_REQUESTED").contains(decision))throw new BackendException("Choose a review decision.");
            var row=Rows.lock(c,entity,id);Access.require(Access.read(c,a,entity,row));
            String pending=entity.equals("Quotation")?"SENT":"IN_REVIEW";
            if(!Objects.equals(row.get("status"),pending))throw new BackendException("This record is not awaiting approval.");
            if(entity.equals("Quotation") && ((LocalDate)row.get("valid_until")).isBefore(LocalDate.now()))throw new BackendException("Expired quotations cannot be approved.");
            Version v=latestVersion(c,entity,row);String stage=a.role().equals("CLIENT")?"CLIENT":"MANAGER";
            var approvals=Rows.query(c,"SELECT * FROM `Approval` WHERE `subject_type`=? AND `subject_id`=? AND `version_no`=? AND `stage`=? ORDER BY `approval_id` DESC",entity,id,v.number(),stage);
            if(!approvals.isEmpty())throw new BackendException("This stage already has a decision for this version.");
            if(stage.equals("CLIENT") && Rows.query(c,"SELECT `approval_id` FROM `Approval` WHERE `subject_type`=? AND `subject_id`=? AND `version_no`=? AND `stage`='MANAGER' AND `decision`='APPROVED'",entity,id,v.number()).isEmpty())throw new BackendException("Manager approval is required before client review.");
            Rows.insert(c,"Approval",values("subject_type",entity,"subject_id",id,"version_no",v.number(),"stage",stage,"decision",decision,"comments",comments,"actor_id",a.id(),"reviewed_at",LocalDateTime.now()));
            String status=pending;
            if(!decision.equals("APPROVED"))status=entity.equals("Quotation")?"REJECTED":"DRAFT";
            else if(stage.equals("CLIENT"))status="APPROVED";
            Rows.update(c,entity,row,values("status",status));audit(c,a,"REVIEW_"+decision,entity,row);
            if(stage.equals("MANAGER") && decision.equals("APPROVED")) {
                Object client=entity.equals("Quotation")?Rows.get(c,"ServiceRequest",row.get("request_id")).get("client_id"):clientForCampaign(c,row.get("campaign_id"));
                var profile=Rows.get(c,"Client",client);
                if(profile.get("user_id")!=null)notify(c,profile.get("user_id"),"APPROVAL",entity,id,"Your review is requested for "+entity+" #"+id);
            }
            return null;
        });
    }
    public Map<String,Object> reviseQuotation(Session session,long id) {
        return db.write(c->{var a=actor(c,session);Access.require(a.staff());var old=Rows.lock(c,"Quotation",id);
            Map<String,Object> copy=new LinkedHashMap<>(old);copy.remove("quotation_id");copy.put("supersedes_id",id);copy.put("revision_no",((Number)old.get("revision_no")).intValue()+1);copy.put("status","DRAFT");
            if(!Rows.query(c,"SELECT `quotation_id` FROM `Quotation` WHERE `supersedes_id`=?",id).isEmpty())throw new BackendException("A revision already exists for this quotation.");
            var quote=Rows.insert(c,"Quotation",copy);
            for(var item:Rows.query(c,"SELECT * FROM `QuotationItem` WHERE `quotation_id`=?",id)) {item.remove("quotation_item_id");item.put("quotation_id",quote.get("quotation_id"));Rows.insert(c,"QuotationItem",item);}
            audit(c,a,"REVISE","Quotation",quote);return clean(quote);
        });
    }
    public Map<String,Object> convertToInvoice(Session session,long quotationId,LocalDate dueOn) {
        return db.write(c->{var a=actor(c,session);Access.require(a.staff());var quote=Rows.lock(c,"Quotation",quotationId);
            if(quote.get("subscription_id")!=null)throw new BackendException("Use Bill subscription for a subscription quotation.");
            if(!Rows.query(c,"SELECT `invoice_id` FROM `Invoice` WHERE `quotation_id`=? AND `period_start` IS NULL",quotationId).isEmpty())throw new BackendException("This quotation has already been invoiced.");
            return clean(invoice(c,a,quote,dueOn,null,null));
        });
    }
    private Map<String,Object> invoice(Connection c,Access.Actor a,Map<String,Object> quote,LocalDate due,LocalDate start,LocalDate end) throws SQLException {
        if(!Objects.equals(quote.get("status"),"APPROVED"))throw new BackendException("Only client-approved quotations can be invoiced.");
        if(due==null || due.isBefore(LocalDate.now()))throw new BackendException("Due date cannot be before today.");
        if(quotationTotal(c,quote).signum()<=0)throw new BackendException("The quotation total must be positive.");
        var campaigns=Rows.query(c,"SELECT `campaign_id` FROM `Campaign` WHERE `quotation_id`=?",quote.get("quotation_id"));
        var inv=Rows.insert(c,"Invoice",values("quotation_id",quote.get("quotation_id"),"campaign_id",campaigns.isEmpty()?null:campaigns.getFirst().get("campaign_id"),"subscription_id",quote.get("subscription_id"),"period_start",start,"period_end",end,"issued_on",LocalDate.now(),"due_on",due,"discount",quote.get("discount")));
        for(var item:Rows.query(c,"SELECT * FROM `QuotationItem` WHERE `quotation_id`=?",quote.get("quotation_id")))Rows.insert(c,"InvoiceItem",values("invoice_id",inv.get("invoice_id"),"service_id",item.get("service_id"),"description",item.get("description"),"quantity",item.get("quantity"),"unit_price",item.get("unit_price")));
        audit(c,a,"ISSUE_INVOICE","Invoice",inv);return inv;
    }
    public Map<String,Object> billSubscription(Session session,long subscriptionId) {
        return db.write(c->{var a=actor(c,session);Access.require(a.staff());var sub=Rows.lock(c,"Subscription",subscriptionId);
            if(!Objects.equals(sub.get("status"),"ACTIVE"))throw new BackendException("Only active subscriptions can be billed.");
            LocalDate start=(LocalDate)sub.get("next_bill_date");if(start.isAfter(LocalDate.now()))throw new BackendException("This subscription is not due for billing yet.");
            if(sub.get("end_date") instanceof LocalDate end && start.isAfter(end))throw new BackendException("The subscription has ended.");
            int months=switch(sub.get("billing_cycle").toString()){case "MONTHLY"->1;case "QUARTERLY"->3;case "SEMI_ANNUALLY"->6;case "ANNUALLY"->12;default->throw new BackendException("Invalid billing cycle.");};
            LocalDate next=start.plusMonths(months);
            if(sub.get("start_date") instanceof LocalDate anchor)next=next.withDayOfMonth(Math.min(anchor.getDayOfMonth(),next.lengthOfMonth()));
            LocalDate end=next.minusDays(1);
            if(sub.get("end_date") instanceof LocalDate last && end.isAfter(last))end=last;
            if(!Rows.query(c,"SELECT `invoice_id` FROM `Invoice` WHERE `subscription_id`=? AND `period_start`=?",subscriptionId,start).isEmpty())throw new BackendException("This subscription period was already billed.");
            var quotes=Rows.query(c,"SELECT * FROM `Quotation` WHERE `subscription_id`=? AND `status`='APPROVED' ORDER BY `quotation_id` DESC",subscriptionId);
            if(quotes.isEmpty())throw new BackendException("Link an approved quotation to this subscription before billing.");
            if(quotationTotal(c,quotes.getFirst()).compareTo(Rules.decimal(sub,"agreed_fee"))!=0)throw new BackendException("The approved quotation total must match the subscription's agreed fee.");
            var inv=invoice(c,a,quotes.getFirst(),LocalDate.now().plusDays(14),start,end);
            Rows.update(c,"Subscription",sub,values("next_bill_date",next));audit(c,a,"BILL","Subscription",sub);return clean(inv);
        });
    }
    public Map<String,Object> invoiceSummary(Session session,long id) {
        return db.read(c->{var a=actor(c,session);var inv=Rows.get(c,"Invoice",id);Access.require(Access.read(c,a,"Invoice",inv));
            BigDecimal total=invoiceTotal(c,inv),paid=paid(c,id),balance=total.subtract(paid);
            return values("invoice_id",id,"total",total,"paid",paid,"balance",balance,"status",balance.signum()==0?"PAID":((LocalDate)inv.get("due_on")).isBefore(LocalDate.now())?"OVERDUE":paid.signum()>0?"PARTIAL":"UNPAID");
        });
    }
    public void reviewLeave(Session session,long id,boolean approved) {
        db.write(c->{var a=actor(c,session);Access.require(a.staff());var leave=Rows.lock(c,"LeaveRequest",id);
            if(!Objects.equals(leave.get("status"),"PENDING"))throw new BackendException("Only pending leave requests can be reviewed.");
            Long employee=Access.employee(c,a);if(Rules.same(employee,leave.get("employee_id")))throw new BackendException("You cannot review your own leave.");
            Rows.update(c,"LeaveRequest",leave,values("status",approved?"APPROVED":"REJECTED","reviewer_id",employee));
            if(approved)for(LocalDate date=(LocalDate)leave.get("start_date");!date.isAfter((LocalDate)leave.get("end_date"));date=date.plusDays(1)) {
                if(Rows.query(c,"SELECT `attendance_id` FROM `Attendance` WHERE `employee_id`=? AND `attendance_date`=?",leave.get("employee_id"),date).isEmpty())Rows.insert(c,"Attendance",values("employee_id",leave.get("employee_id"),"attendance_date",date,"source","SYSTEM","status","ON_LEAVE"));
            }
            audit(c,a,approved?"APPROVE_LEAVE":"REJECT_LEAVE","LeaveRequest",leave);return null;
        });
    }
    public void recordPublished(Session session,long id,String publicUrl) {
        db.write(c->{var a=actor(c,session);Access.require(a.staff());var post=Rows.lock(c,"SocialPost",id);
            if(!Objects.equals(post.get("status"),"SCHEDULED"))throw new BackendException("Only scheduled posts can be marked published.");
            if(publicUrl==null || !publicUrl.matches("https?://[^\\s]+") || publicUrl.length()>255)throw new BackendException("Enter the public post URL.");
            var version=Rows.get(c,"ContentVersion",post.get("content_version_id"));var content=Rows.get(c,"Content",version.get("content_id"));
            if(!Objects.equals(content.get("status"),"APPROVED") || latestVersion(c,"Content",content).number()!=((Number)version.get("version_no")).intValue())throw new BackendException("This version is no longer the latest approved content.");
            Rows.update(c,"SocialPost",post,values("status","PUBLISHED","published_at",LocalDateTime.now(),"public_url",publicUrl));audit(c,a,"RECORD_PUBLISHED","SocialPost",post);return null;
        });
    }
    public void markNotificationRead(Session session,long id) {
        db.write(c->{var a=actor(c,session);var row=Rows.get(c,"Notification",id);Access.require(Rules.same(row.get("recipient_id"),a.id()));
            Rows.update(c,"Notification",row,values("read_at",LocalDateTime.now()));return null;});
    }
    public void refreshReminders(Session session) {
        db.write(c->{var a=actor(c,session);Access.require(a.staff());
            for(var task:Rows.query(c,"SELECT * FROM `Task` WHERE `deadline`<? AND `status` NOT IN ('COMPLETED','CANCELLED')",LocalDate.now())) {
                var employee=Rows.get(c,"Employee",task.get("assignee_id"));
                if(employee.get("user_id")!=null)notify(c,employee.get("user_id"),"OVERDUE","Task",task.get("task_id"),"Task overdue: "+task.get("title"));
            }
            for(var inv:Rows.query(c,"SELECT * FROM `Invoice` WHERE `due_on`<?",LocalDate.now()))if(invoiceTotal(c,inv).subtract(paid(c,inv.get("invoice_id"))).signum()>0) {
                var quote=Rows.get(c,"Quotation",inv.get("quotation_id"));var request=Rows.get(c,"ServiceRequest",quote.get("request_id"));var client=Rows.get(c,"Client",request.get("client_id"));
                if(client.get("user_id")!=null)notify(c,client.get("user_id"),"OVERDUE","Invoice",inv.get("invoice_id"),"Invoice #"+inv.get("invoice_id")+" is overdue.");
                notifyStaff(c,"OVERDUE","Invoice",inv.get("invoice_id"),"Invoice #"+inv.get("invoice_id")+" has an outstanding balance.");
            }
            audit(c,a,"REFRESH_REMINDERS","Notification",Map.of());return null;
        });
    }
    private void notifyStaff(Connection c,String type,String entity,Object id,String message) throws SQLException {
        for(var u:Rows.query(c,"SELECT `user_id` FROM `User` WHERE `role` IN ('ADMIN','MANAGER') AND `active`=TRUE"))notify(c,u.get("user_id"),type,entity,id,message);
    }
    private void notify(Connection c,Object user,String type,String entity,Object id,String message) throws SQLException {
        if(Rows.query(c,"SELECT `notification_id` FROM `Notification` WHERE `recipient_id`=? AND `type`=? AND `subject_type`=? AND `subject_id`=? AND `read_at` IS NULL",user,type,entity,id).isEmpty())
            Rows.insert(c,"Notification",values("recipient_id",user,"type",type,"message",message,"channel","IN_APP","delivery_status","DELIVERED","subject_type",entity,"subject_id",id,"created_at",LocalDateTime.now()));
    }
    private BigDecimal quotationTotal(Connection c,Map<String,Object> quote) throws SQLException {
        return sum(c,"SELECT COALESCE(SUM(`quantity`*`unit_price`),0) AS n FROM `QuotationItem` WHERE `quotation_id`=?",quote.get("quotation_id")).subtract(Rules.decimal(quote,"discount"));
    }
    private BigDecimal invoiceTotal(Connection c,Map<String,Object> inv) throws SQLException {
        return sum(c,"SELECT COALESCE(SUM(`quantity`*`unit_price`),0) AS n FROM `InvoiceItem` WHERE `invoice_id`=?",inv.get("invoice_id")).subtract(Rules.decimal(inv,"discount"));
    }
    private BigDecimal paid(Connection c,Object invoice) throws SQLException {return sum(c,"SELECT COALESCE(SUM(CASE WHEN `type`='REFUND' THEN -`amount` ELSE `amount` END),0) AS n FROM `Payment` WHERE `invoice_id`=?",invoice);}
    private BigDecimal payrollBalance(Connection c,Map<String,Object> payroll) throws SQLException {
        return Rules.decimal(payroll,"basic_salary").add(Rules.decimal(payroll,"allowances")).subtract(Rules.decimal(payroll,"deductions")).subtract(sum(c,"SELECT COALESCE(SUM(`amount`),0) AS n FROM `SalaryPayment` WHERE `payroll_id`=?",payroll.get("payroll_id")));
    }
    private BigDecimal sum(Connection c,String sql,Object...args) throws SQLException {return Rules.decimal(Rows.query(c,sql,args).getFirst(),"n");}
    private Object clientForCampaign(Connection c,Object campaign) throws SQLException {var ca=Rows.get(c,"Campaign",campaign);var q=Rows.get(c,"Quotation",ca.get("quotation_id"));return Rows.get(c,"ServiceRequest",q.get("request_id")).get("client_id");}
    private void audit(Connection c,Access.Actor actor,String action,String entity,Map<String,Object> row) throws SQLException {
        var e=Schema.entity(entity);String ref=e.keys().stream().map(k->Objects.toString(row.get(k),"")).collect(java.util.stream.Collectors.joining(":"));
        Rows.insert(c,"AuditLog",values("actor_id",actor.id(),"action",action,"module",entity,"record_ref",ref,"description",action+" "+e.label(),"occurred_at",LocalDateTime.now()));
    }
    private Map<String,Object> clean(Map<String,Object> row) {var result=new LinkedHashMap<>(row);result.remove("password_hash");return result;}
}
