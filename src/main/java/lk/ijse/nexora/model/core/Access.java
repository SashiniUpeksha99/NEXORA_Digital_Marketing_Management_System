package lk.ijse.nexora.model.core;

import java.sql.*;
import java.util.*;

final class Access {

    record Actor(long id,String username,String role) {
        boolean staff(){
            return role.equals("ADMIN")||role.equals("MANAGER");
        }
    }

    private static final Set<String> PUBLIC_CATALOG=Set.of("Service","Package","PackageService","Department");

    private Access() {

    }

    static Long employee(Connection c,Actor a) throws SQLException {

        var rows=Rows.query(c,"SELECT `employee_id` FROM `Employee` WHERE `user_id`=? AND `active`=TRUE",a.id());

        return rows.isEmpty()?null:((Number)rows.getFirst().get("employee_id")).longValue();
    }

    static boolean read(Connection c,Actor a,String entity,Map<String,Object> row) throws SQLException {
        if(a.role().equals("ADMIN"))return true;

        if(entity.equals("Notification"))return Rules.same(row.get("recipient_id"),a.id());

        if(a.role().equals("MANAGER"))return !Set.of("User","SystemSetting","EmployeeBiometric","AuditLog").contains(entity);

        if(PUBLIC_CATALOG.contains(entity))return !row.containsKey("active") || Boolean.TRUE.equals(row.get("active"));

        if(entity.equals("Approval"))return read(c,a,row.get("subject_type").toString(),Rows.get(c,row.get("subject_type").toString(),row.get("subject_id")));

        if(entity.equals("Client"))return Rules.same(row.get("user_id"),a.id());

        if(a.role().equals("CLIENT")) {
            return switch(entity) {
                case "Subscription","ServiceRequest","SocialAccount" -> parent(c,a,row,"client_id","Client");
                case "RequestItem","Quotation" -> parent(c,a,row,"request_id","ServiceRequest");
                case "QuotationItem","Campaign","Invoice" -> parent(c,a,row,"quotation_id","Quotation");
                case "InvoiceItem","Payment" -> parent(c,a,row,"invoice_id","Invoice");
                case "Project","Task","Content","Design","CampaignReport","CampaignSocialAccount" -> parent(c,a,row,"campaign_id","Campaign");
                case "ContentVersion" -> parent(c,a,row,"content_id","Content");
                case "DesignRevision" -> parent(c,a,row,"design_id","Design");
                case "SocialPost" -> parent(c,a,row,"account_id","SocialAccount");
                default -> false;
            };
        }

        Long employee=employee(c,a);

        if(employee==null)return false;

        return switch(entity) {
            case "Employee" -> Rules.same(row.get("employee_id"),employee);
            case "Attendance","LeaveRequest","Payroll","CampaignAssignment","ProjectMember" -> Rules.same(row.get("employee_id"),employee);
            case "SalaryPayment" -> parent(c,a,row,"payroll_id","Payroll");
            case "Task","Content" -> Rules.same(row.get("assignee_id"),employee);
            case "Design" -> Rules.same(row.get("designer_id"),employee);
            case "Campaign" -> Rules.same(row.get("manager_id"),employee) || !Rows.query(c,"SELECT `campaign_id` FROM `CampaignAssignment` WHERE `campaign_id`=? AND `employee_id`=?",row.get("campaign_id"),employee).isEmpty()
                || !Rows.query(c,"SELECT `task_id` FROM `Task` WHERE `campaign_id`=? AND `assignee_id`=?",row.get("campaign_id"),employee).isEmpty()
                || !Rows.query(c,"SELECT `content_id` FROM `Content` WHERE `campaign_id`=? AND `assignee_id`=?",row.get("campaign_id"),employee).isEmpty()
                || !Rows.query(c,"SELECT `design_id` FROM `Design` WHERE `campaign_id`=? AND `designer_id`=?",row.get("campaign_id"),employee).isEmpty();
            case "Project" -> Rules.same(row.get("manager_id"),employee) || !Rows.query(c,"SELECT `project_id` FROM `ProjectMember` WHERE `project_id`=? AND `employee_id`=?",row.get("project_id"),employee).isEmpty();
            case "ContentVersion" -> parent(c,a,row,"content_id","Content");
            case "DesignRevision" -> parent(c,a,row,"design_id","Design");
            case "SocialPost" -> parent(c,a,row,"content_version_id","ContentVersion");
            case "ProjectTask" -> parent(c,a,row,"task_id","Task");
            default -> false;

        };
    }
    private static boolean parent(Connection c,Actor a,Map<String,Object> row,String field,String table) throws SQLException {

        return row.get(field)!=null && read(c,a,table,Rows.get(c,table,row.get(field)));

    }

    static void write(Connection c,Actor a,String entity,String operation,Map<String,Object> before,Map<String,Object> changes) throws SQLException {

        if(Set.of("AuditLog","Approval","QuotationReview","ContentReview","DesignReview").contains(entity))deny();

        if(a.role().equals("ADMIN"))return;

        if(a.role().equals("MANAGER")) {
            if(Set.of("User","SystemSetting","EmployeeBiometric").contains(entity))deny();
            return;
        }

        if(a.role().equals("CLIENT")) {

            if(entity.equals("Client") && operation.equals("UPDATE") &&
                    changes.keySet().stream().allMatch(field->Set.of("contact_name","email","phone").contains(field)))return;

            if(!Set.of("ServiceRequest","RequestItem").contains(entity))deny();

            var request=entity.equals("ServiceRequest")?before:Rows.get(c,"ServiceRequest",changes.getOrDefault("request_id",before.get("request_id")));

            if(!request.isEmpty() && !Objects.equals(request.get("status"),"PENDING"))deny();
            return;

        }

        if(entity.equals("LeaveRequest")) {
            if(!before.isEmpty() && !Objects.equals(before.get("status"),"PENDING"))deny();

            if(changes.get("status")!=null && !Set.of("PENDING","CANCELLED").contains(changes.get("status")))deny();

            if(changes.containsKey("reviewer_id") && changes.get("reviewer_id")!=null)deny();
            return;
        }

        if(entity.equals("Task") && operation.equals("UPDATE") && changes.keySet().stream().allMatch(k->k.equals("status")))return;

        if(Set.of("ContentVersion","DesignRevision").contains(entity) && operation.equals("CREATE"))return;
        deny();

    }

    static void require(boolean allowed) {
        if(!allowed)deny();
    }

    static void deny() {
        throw new BackendException("Your account does not have permission for this operation.");
    }

}
