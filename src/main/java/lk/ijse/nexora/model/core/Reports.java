package lk.ijse.nexora.model.core;

import java.math.*;
import java.util.*;

/** Calculated from stored local records. No platform APIs or simulated analytics. */
public final class Reports {

    public static final List<String> NAMES=List.of("Client directory","Employee directory","Service catalog","Package catalog","Quotation summary","Invoice balances","Campaign performance","Employee workload","Attendance summary","Payroll summary");

    private Reports() {

    }

    public static List<Map<String,Object>> build(Backend backend,Backend.Session session,String report) {

        List<Map<String,Object>> result=new ArrayList<>();

        switch(report) {
            case "Client directory" -> {
                for(var client:backend.list(session,"Client"))
                    result.add(Rows.values("business_name",client.get("business_name"),
                            "contact_name",client.get("contact_name"),"email",client.get("email"),
                            "phone",client.get("phone"),"status",status(client.get("active"))));
            }

            case "Employee directory" -> {
                var departments=backend.list(session,"Department");
                for(var employee:backend.list(session,"Employee")) {
                    String department=departments.stream().filter(row->Rules.same(row.get("department_id"),employee.get("department_id")))
                            .map(row->Objects.toString(row.get("name"),"" )).findFirst().orElse("Unassigned");
                    result.add(Rows.values("name",employee.get("name"),
                            "designation",employee.get("designation"),"department",department,
                            "basic_salary",employee.get("basic_salary"),"status",status(employee.get("active"))));
                }
            }

            case "Service catalog" -> {
                for(var service:backend.list(session,"Service"))
                    result.add(Rows.values("name",service.get("name"),
                            "description",service.get("description"),"base_price",service.get("base_price"),
                            "status",status(service.get("active"))));
            }

            case "Package catalog" -> {
                var services=backend.list(session,"Service");var links=backend.list(session,"PackageService");
                for(var pack:backend.list(session,"Package")) {
                    String included=links.stream().filter(link->Rules.same(link.get("package_id"),pack.get("package_id")))
                            .map(link->name(services,"service_id",link.get("service_id"),"name")+" x"+link.get("quantity"))
                            .collect(java.util.stream.Collectors.joining(", "));
                    result.add(Rows.values("package",pack.get("name"),"included_services",included,
                            "price",pack.get("price"),"billing_cycle",pack.get("billing_cycle"),"status",status(pack.get("active"))));
                }
            }

            case "Quotation summary" -> {
                var requests=backend.list(session,"ServiceRequest");var clients=backend.list(session,"Client");
                var items=backend.list(session,"QuotationItem");var services=backend.list(session,"Service");
                for(var quote:backend.list(session,"Quotation")) {
                    var request=find(requests,"request_id",quote.get("request_id"));
                    String client=name(clients,"client_id",request.get("client_id"),"business_name");
                    var lines=items.stream().filter(item->Rules.same(item.get("quotation_id"),quote.get("quotation_id"))).toList();
                    BigDecimal subtotal=lines.stream().map(item->Rules.decimal(item,"quantity").multiply(Rules.decimal(item,"unit_price")))
                            .reduce(BigDecimal.ZERO,BigDecimal::add);
                    String servicesText=lines.stream().map(item->name(services,"service_id",item.get("service_id"),"name"))
                            .distinct().collect(java.util.stream.Collectors.joining(", "));
                    BigDecimal discount=Rules.decimal(quote,"discount");
                    result.add(Rows.values("quotation",String.format("QT-%05d",((Number)quote.get("quotation_id")).longValue()),
                            "client",client,"services",servicesText,"subtotal",subtotal,"discount",discount,
                            "total",subtotal.subtract(discount),"valid_until",quote.get("valid_until"),"status",quote.get("status")));
                }
            }

            case "Invoice balances" -> {
                var quotes=backend.list(session,"Quotation");var requests=backend.list(session,"ServiceRequest");
                var clients=backend.list(session,"Client");var packages=backend.list(session,"Package");
                var items=backend.list(session,"InvoiceItem");var services=backend.list(session,"Service");
                for(var row:backend.list(session,"Invoice")) {
                    var summary=backend.invoiceSummary(session,((Number)row.get("invoice_id")).longValue());
                    var quote=find(quotes,"quotation_id",row.get("quotation_id"));
                    var request=find(requests,"request_id",quote.get("request_id"));
                    String client=name(clients,"client_id",request.get("client_id"),"business_name");
                    String pack=name(packages,"package_id",request.get("package_id"),"name");
                    String servicesText=items.stream().filter(item->Rules.same(item.get("invoice_id"),row.get("invoice_id")))
                            .map(item->name(services,"service_id",item.get("service_id"),"name"))
                            .distinct().collect(java.util.stream.Collectors.joining(", "));
                    result.add(Rows.values("invoice",String.format("INV-%05d",((Number)row.get("invoice_id")).longValue()),
                            "client",client,"package",pack,"services",servicesText,"issued_on",row.get("issued_on"),
                            "due_on",row.get("due_on"),"total",summary.get("total"),"paid",summary.get("paid"),
                            "balance",summary.get("balance"),"status",summary.get("status")));
                }
            }

            case "Campaign performance" -> {
                var reports=backend.list(session,"CampaignReport");var expenses=backend.list(session,"AdExpense");
                var quotes=backend.list(session,"Quotation");var requests=backend.list(session,"ServiceRequest");var clients=backend.list(session,"Client");
                for(var campaign:backend.list(session,"Campaign")) {
                    var quote=find(quotes,"quotation_id",campaign.get("quotation_id"));
                    var request=find(requests,"request_id",quote.get("request_id"));
                    var row=Rows.values("client",name(clients,"client_id",request.get("client_id"),"business_name"),
                            "campaign",campaign.get("name"),"agency_fee",campaign.get("agency_fee"),"ad_budget",campaign.get("ad_budget"));
                    for(String field:List.of("reach","impressions","clicks","conversions","attributed_revenue","cost_basis"))row.put(field,total(reports,"campaign_id",campaign.get("campaign_id"),field));
                    BigDecimal spent=total(expenses,"campaign_id",campaign.get("campaign_id"),"amount");
                    row.put("recorded_ad_spend",spent);row.put("click_through_percent",ratio(Rules.decimal(row,"clicks"),Rules.decimal(row,"impressions")));
                    row.put("conversion_percent",ratio(Rules.decimal(row,"conversions"),Rules.decimal(row,"clicks")));
                    BigDecimal cost=Rules.decimal(row,"cost_basis");row.put("roi_percent",cost.signum()==0?null:ratio(Rules.decimal(row,"attributed_revenue").subtract(cost),cost));
                    result.add(row);
                }
            }

            case "Employee workload" -> {
                var tasks=backend.list(session,"Task");
                for(var employee:backend.list(session,"Employee")) {
                    long id=((Number)employee.get("employee_id")).longValue();
                    long assigned=tasks.stream().filter(t->Rules.same(t.get("assignee_id"),id)).count();
                    long completed=tasks.stream().filter(t->Rules.same(t.get("assignee_id"),id)&&Objects.equals(t.get("status"),"COMPLETED")).count();
                    result.add(Rows.values("name",employee.get("name"),"assigned",assigned,"completed",completed,"remaining",assigned-completed));
                }
            }

            case "Attendance summary" -> {
                var attendance=backend.list(session,"Attendance");
                for(var employee:backend.list(session,"Employee")) {
                    var row=Rows.values("name",employee.get("name"));
                    for(String status:Rules.choices("Attendance","status"))row.put(status.toLowerCase(Locale.ROOT),attendance.stream().filter(r->Rules.same(r.get("employee_id"),employee.get("employee_id"))&&status.equals(r.get("status"))).count());
                    result.add(row);
                }
            }

            case "Payroll summary" -> {
                var payments=backend.list(session,"SalaryPayment");
                for(var payroll:backend.list(session,"Payroll")) {

                    var row=Rows.values("employee",name(backend.list(session,"Employee"),"employee_id",payroll.get("employee_id"),"name"),
                            "period",payroll.get("period"),
                            "basic_salary",payroll.get("basic_salary"),"allowances",payroll.get("allowances"),
                            "deductions",payroll.get("deductions"));
                    BigDecimal net=Rules.decimal(row,"basic_salary").
                            add(Rules.decimal(row,"allowances")).
                            subtract(Rules.decimal(row,"deductions"));

                    BigDecimal paid=total(payments,"payroll_id",payroll.get("payroll_id"),"amount");
                    row.put("net_salary",net);row.put("paid",paid);
                    row.put("balance",net.subtract(paid));result.add(row);
                }
            }

            default -> throw new BackendException("Unknown report.");
        }
        return result;
    }

    private static BigDecimal total(List<Map<String,Object>> rows,String key,Object value,String field) {
        return rows.stream().filter(r->
                Rules.same(r.get(key),value)).map(r->
                Rules.decimal(r,field)).reduce(BigDecimal.ZERO,BigDecimal::add);
    }

    private static Map<String,Object> find(List<Map<String,Object>> rows,String key,Object value) {
        return rows.stream().filter(row->Rules.same(row.get(key),value)).findFirst().orElse(Map.of());
    }

    private static String name(List<Map<String,Object>> rows,String key,Object value,String label) {
        if(value==null)return "—";
        Object text=find(rows,key,value).get(label);
        return text==null?"—":text.toString();
    }

    private static String status(Object value) {
        return Boolean.TRUE.equals(value)||
                (value instanceof Number number&&number.intValue()!=0)?"Active":"Disabled";
    }

    private static BigDecimal ratio(BigDecimal a,BigDecimal b) {
        return b.signum()==0?null:a.multiply(BigDecimal.valueOf(100)).divide(b,2,RoundingMode.HALF_UP);
    }
}
