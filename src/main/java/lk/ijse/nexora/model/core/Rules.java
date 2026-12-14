package lk.ijse.nexora.model.core;

import java.math.BigDecimal;
import java.sql.*;
import java.time.*;
import java.util.*;

public final class Rules {

    private Rules() {

    }

    public static List<String> choices(String entity,String field) {

        String options=switch(field) {
            case "role" -> "ADMIN MANAGER EMPLOYEE CLIENT";
            case "priority" -> "LOW MEDIUM HIGH URGENT";
            case "billing_cycle" -> "MONTHLY QUARTERLY SEMI_ANNUALLY ANNUALLY";
            case "platform" -> "FACEBOOK INSTAGRAM TIKTOK LINKEDIN YOUTUBE";
            case "method" -> "CASH BANK_TRANSFER CARD ONLINE";
            case "stage" -> "INTERNAL MANAGER CLIENT";
            case "decision" -> "PENDING APPROVED REJECTED REVISION_REQUESTED";
            case "source" -> entity.equals("Attendance") ? "MANUAL SYSTEM" : "";
            case "type" -> entity.equals("Payment") ? "INVOICE_PAYMENT REFUND" : "";

            case "status" -> switch(entity) {
                case "Quotation" -> "DRAFT SENT APPROVED REJECTED EXPIRED CANCELLED";
                case "ServiceRequest" -> "PENDING IN_REVIEW APPROVED REJECTED COMPLETED CANCELLED";
                case "Subscription" -> "ACTIVE PAUSED EXPIRED CANCELLED";
                case "Campaign" -> "DRAFT PLANNED ACTIVE PAUSED COMPLETED CANCELLED";
                case "Task","Project" -> "TODO IN_PROGRESS IN_REVIEW COMPLETED CANCELLED";
                case "Content","Design" -> "DRAFT IN_PROGRESS IN_REVIEW APPROVED COMPLETED CANCELLED";
                case "SocialPost" -> "DRAFT SCHEDULED PUBLISHED CANCELLED";
                case "LeaveRequest" -> "PENDING APPROVED REJECTED CANCELLED";
                case "Attendance" -> "PRESENT ABSENT LATE HALF_DAY ON_LEAVE";
                case "Payroll" -> "DRAFT PROCESSED PAID CANCELLED";
                default -> "";
            };
            default -> "";
        };
        return options.isEmpty()?List.of():List.of(options.split(" "));
    }

    static Map<String,Object> normalize(Schema.Entity e,Map<String,Object> input,boolean create) {

        Map<String,Object> values=new LinkedHashMap<>();

        for(var entry:input.entrySet()) {
            Schema.Column col=e.column(entry.getKey());
            if(col.generated()) {if(create && entry.getValue()!=null) throw new BackendException("IDs are assigned by the database.");continue;}
            if(!create && e.keys().contains(col.name())) continue;
            Object value=entry.getValue();
            if(value instanceof String s) value=col.name().equals("password_hash")?s:s.trim();
            if(value instanceof String s && s.isEmpty())value=null;
            try {
                if(value!=null) value=switch(col.type()) {
                    case "INT","BIGINT" -> new BigDecimal(value.toString()).longValueExact();
                    case "DECIMAL" -> new BigDecimal(value.toString()).setScale(2,java.math.RoundingMode.UNNECESSARY);
                    case "BOOLEAN" -> parseBoolean(value);
                    case "DATE" -> value instanceof LocalDate?value:LocalDate.parse(value.toString());
                    case "DATETIME","TIMESTAMP" -> value instanceof LocalDateTime?value:LocalDateTime.parse(value.toString().replace(' ','T'));
                    default -> value.toString();
                };
            } catch(RuntimeException ex) {throw new BackendException("Invalid "+label(col.name())+". Use a valid "+col.type().toLowerCase()+" value.");}
            if(value!=null && col.length()>0 && value.toString().length()>col.length())throw new BackendException(label(col.name())+" is too long (maximum "+col.length()+").");
            List<String> options=choices(e.name(),col.name());
            if(value!=null && !options.isEmpty() && !options.contains(value.toString()))throw new BackendException("Choose a valid "+label(col.name())+".");
            values.put(col.name(),value);
        }
        if(create) for(Schema.Column col:e.columns()) {
            if(col.generated() || values.containsKey(col.name())) continue;
            if(col.defaultValue()!=null) {
                values.put(col.name(),col.type().equals("BOOLEAN")?parseBoolean(col.defaultValue()):new BigDecimal(col.defaultValue()));
            } else if(Set.of("created_at","updated_at","occurred_at","reviewed_at","paid_at").contains(col.name()))values.put(col.name(),LocalDateTime.now());
        }
        return values;
    }

    static void validate(Connection c,Schema.Entity e,Map<String,Object> row) throws SQLException {
        for(Schema.Column col:e.columns()) {
            Object v=row.get(col.name());
            if(!col.generated() && col.required() && v==null)throw new BackendException(label(col.name())+" is required.");
            if(v instanceof String s && col.required() && s.isBlank())throw new BackendException(label(col.name())+" is required.");
            if(v instanceof Number n && new BigDecimal(n.toString()).signum()<0)throw new BackendException(label(col.name())+" cannot be negative.");
            if(v!=null && col.name().equals("email") && !v.toString().matches("[^\\s@]+@[^\\s@]+\\.[^\\s@]+"))throw new BackendException("Enter a valid email address.");
            if(v!=null && col.name().equals("quantity") && new BigDecimal(v.toString()).signum()<=0)throw new BackendException("Quantity must be greater than zero.");
            if(v!=null && (col.name().endsWith("_id") || col.name().equals("revision_no") || col.name().equals("version_no")) && new BigDecimal(v.toString()).signum()<=0)throw new BackendException(label(col.name())+" must be greater than zero.");
            if(v!=null && col.type().equals("DECIMAL") && new BigDecimal(v.toString()).precision()>12)throw new BackendException(label(col.name())+" is too large.");
        }
        dates(row,"start_date","end_date");dates(row,"start_date","deadline");dates(row,"period_start","period_end");dates(row,"issued_on","due_on");dates(row,"check_in","check_out");
        if(row.get("progress")!=null && decimal(row,"progress").compareTo(BigDecimal.valueOf(100))>0)throw new BackendException("Progress must be between 0 and 100.");
        if(e.name().equals("Payroll")) {
            try {YearMonth.parse(Objects.toString(row.get("period"),""));}catch(Exception ex){throw new BackendException("Payroll period must use YYYY-MM.");}
            if(decimal(row,"basic_salary").add(decimal(row,"allowances")).compareTo(decimal(row,"deductions"))<0)throw new BackendException("Deductions cannot exceed salary and allowances.");
        }
        if(e.name().equals("Attendance")) {
            if(row.get("check_out")!=null && row.get("check_in")==null)throw new BackendException("Enter check-in before check-out.");
            for(String field:List.of("check_in","check_out"))if(row.get(field) instanceof LocalDateTime time && !time.toLocalDate().equals(row.get("attendance_date")))throw new BackendException("Check-in and check-out must match the attendance date.");
        }
        if(e.name().equals("LeaveRequest") && !Set.of("REJECTED","CANCELLED").contains(Objects.toString(row.get("status"),""))) {
            for(var other:Rows.query(c,"SELECT * FROM `LeaveRequest` WHERE `employee_id`=? AND `status` IN ('PENDING','APPROVED') AND `start_date`<=? AND `end_date`>=?",row.get("employee_id"),row.get("end_date"),row.get("start_date")))
                if(!same(other.get("leave_id"),row.get("leave_id")))throw new BackendException("This leave request overlaps an existing request.");
        }
        if(e.name().equals("ProjectTask")) {
            var p=Rows.get(c,"Project",row.get("project_id"));var t=Rows.get(c,"Task",row.get("task_id"));
            if(!same(p.get("campaign_id"),t.get("campaign_id")))throw new BackendException("Project and task must belong to the same campaign.");
        }
        if(row.get("campaign_id")!=null && !e.name().equals("Campaign")) {
            var campaign=Rows.get(c,"Campaign",row.get("campaign_id"));
            if(row.get("deadline") instanceof LocalDate deadline && campaign.get("end_date") instanceof LocalDate end && deadline.isAfter(end))throw new BackendException("The deadline is after the campaign end date.");
            if(row.get("start_date") instanceof LocalDate start && start.isBefore((LocalDate)campaign.get("start_date")))throw new BackendException("The project cannot start before its campaign.");
        }
    }

    static boolean same(Object a,Object b) {
        return a!=null && b!=null && a.toString().equals(b.toString());
    }

    static BigDecimal decimal(Map<String,Object> row,String field) {
        return new BigDecimal(Objects.toString(row.get(field),"0"));
    }

    private static boolean parseBoolean(Object v) {
        if(v instanceof Boolean b)return b;

        if(Set.of("true","1","TRUE").contains(v.toString()))return true;
        if(Set.of("false","0","FALSE").contains(v.toString()))return false;

        throw new IllegalArgumentException();
    }

    private static void dates(Map<String,Object> row,String from,String to) {

        if(row.get(from)!=null && row.get(to)!=null
                && row.get(from).toString().compareTo(row.get(to).toString())>0)
                throw new BackendException(label(to)+" must be on or after "+label(from)+".");
    }

    public static String label(String field) {
        String s=field.replace('_',' ');
        return Character.toUpperCase(s.charAt(0))+s.substring(1);
    }

}
