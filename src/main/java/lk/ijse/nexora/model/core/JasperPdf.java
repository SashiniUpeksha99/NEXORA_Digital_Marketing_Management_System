package lk.ijse.nexora.model.core;

import net.sf.jasperreports.engine.JasperCompileManager;
import net.sf.jasperreports.engine.JasperExportManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JRException;
import net.sf.jasperreports.engine.data.JRMapCollectionDataSource;
import net.sf.jasperreports.engine.design.JRDesignBand;
import net.sf.jasperreports.engine.design.JRDesignExpression;
import net.sf.jasperreports.engine.design.JRDesignField;
import net.sf.jasperreports.engine.design.JRDesignLine;
import net.sf.jasperreports.engine.design.JRDesignRectangle;
import net.sf.jasperreports.engine.design.JRDesignSection;
import net.sf.jasperreports.engine.design.JRDesignStaticText;
import net.sf.jasperreports.engine.design.JRDesignTextField;
import net.sf.jasperreports.engine.design.JasperDesign;
import net.sf.jasperreports.engine.type.WhenNoDataTypeEnum;
import net.sf.jasperreports.engine.type.ModeEnum;

import java.awt.Color;
import java.io.InputStream;
import java.nio.file.Path;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** Builds a Jasper report from the selected database report and exports it as PDF. */
public final class JasperPdf {
    private JasperPdf() {}

    private static final Map<String,String> TEMPLATES=Map.of(
            "Client directory","client_directory",
            "Employee directory","employee_directory",
            "Service catalog","service_catalog",
            "Package catalog","package_catalog",
            "Quotation summary","quotation_summary",
            "Invoice balances","invoice_balances",
            "Campaign performance","campaign_performance",
            "Employee workload","employee_workload",
            "Attendance summary","attendance_summary",
            "Payroll summary","payroll_summary");

    public static void export(Path file, String reportName, List<Map<String,Object>> records) {
        String template=TEMPLATES.get(reportName);
        if(template!=null) {
            exportTemplate(file,template,records);
            return;
        }
        try {
            List<String> columns = records.isEmpty() ? List.of("Result") : new ArrayList<>(records.getFirst().keySet());
            List<Integer> widths=new ArrayList<>();
            for(String column:columns)widths.add(columnWidth(column));
            int naturalWidth=widths.stream().mapToInt(Integer::intValue).sum();
            if(naturalWidth<778) {
                int extra=(778-naturalWidth)/widths.size();
                for(int i=0;i<widths.size();i++)widths.set(i,widths.get(i)+extra);
            }
            int pageWidth = Math.max(842, widths.stream().mapToInt(Integer::intValue).sum() + 64);
            int contentWidth = pageWidth - 64;
            JasperDesign design = new JasperDesign();
            design.setName("Nexora_" + reportName.replaceAll("[^A-Za-z0-9]", "_"));
            design.setPageWidth(pageWidth);
            design.setPageHeight(595);
            design.setColumnWidth(pageWidth - 64);
            design.setLeftMargin(32);
            design.setRightMargin(32);
            design.setTopMargin(28);
            design.setBottomMargin(28);
            design.setWhenNoDataType(WhenNoDataTypeEnum.ALL_SECTIONS_NO_DETAIL);

            JRDesignBand title = new JRDesignBand();
            title.setHeight(106);
            title.addElement(box(0, 0, contentWidth, 44, new Color(23, 37, 84)));
            title.addElement(label("NEXORA  |  DIGITAL MARKETING", 16, 9, contentWidth - 32, 28, 16, true, Color.WHITE));
            title.addElement(label(reportName, 0, 52, contentWidth, 29, 18, true, new Color(23, 37, 84)));
            title.addElement(label("Generated " + LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd MMM yyyy, HH:mm"))
                    + "     |     " + records.size() + " records", 0, 82, contentWidth, 20, 10, false, new Color(80, 97, 123)));
            design.setTitle(title);

            JRDesignBand header = new JRDesignBand();
            header.setHeight(38);
            header.addElement(box(0, 0, contentWidth, 38, new Color(37, 67, 118)));
            JRDesignBand detail = new JRDesignBand();
            detail.setHeight(54);
            detail.addElement(box(0, 0, contentWidth, 54, new Color(246, 249, 253)));
            detail.addElement(rule(0, 53, contentWidth, 1, new Color(211, 222, 236)));
            List<Map<String, ?>> data = new ArrayList<>();
            if (records.isEmpty()) {
                JRDesignBand noData = new JRDesignBand();
                noData.setHeight(40);
                noData.addElement(label("No records for this report.", 0, 0, pageWidth - 64, 35, 12, false, new Color(80, 97, 123)));
                design.setNoData(noData);
            }
            int x=0;
            for (int index = 0; index < columns.size(); index++) {
                String fieldName = "column" + index;
                JRDesignField field = new JRDesignField();
                field.setName(fieldName);
                field.setValueClass(String.class);
                design.addField(field);
                int columnWidth=widths.get(index);
                header.addElement(label(heading(columns.get(index)), x + 8, 8, columnWidth - 16, 22, 11, true, Color.WHITE));
                if(index>0) {
                    header.addElement(rule(x, 0, 1, 38, new Color(100, 126, 165)));
                    detail.addElement(rule(x, 0, 1, 54, new Color(211, 222, 236)));
                }
                JRDesignTextField value = new JRDesignTextField();
                value.setX(x + 8);
                value.setY(7);
                value.setWidth(columnWidth - 16);
                value.setHeight(40);
                value.setFontName("SansSerif");
                value.setFontSize(10f);
                value.setForecolor(new Color(40, 57, 79));
                value.setExpression(new JRDesignExpression("$F{" + fieldName + "}"));
                detail.addElement(value);
                x+=columnWidth;
            }
            for (Map<String,Object> record : records) {
                Map<String,Object> line = new LinkedHashMap<>();
                for (int index = 0; index < columns.size(); index++) {
                    Object value = record.get(columns.get(index));
                    line.put("column" + index, value == null ? "" : value.toString());
                }
                data.add(line);
            }
            design.setColumnHeader(header);
            ((JRDesignSection) design.getDetailSection()).addBand(detail);
            JRDesignBand footer = new JRDesignBand();
            footer.setHeight(24);
            footer.addElement(rule(0, 0, contentWidth, 1, new Color(211, 222, 236)));
            footer.addElement(label("NEXORA  |  Confidential business report", 0, 5, contentWidth - 110, 18, 9, false, new Color(80, 97, 123)));
            JRDesignTextField page = new JRDesignTextField();
            page.setX(contentWidth - 100);page.setY(5);page.setWidth(100);page.setHeight(18);
            page.setFontName("SansSerif");page.setFontSize(9f);page.setForecolor(new Color(80, 97, 123));
            page.setExpression(new JRDesignExpression("\"Page \" + $V{PAGE_NUMBER}"));
            footer.addElement(page);
            design.setPageFooter(footer);
            var compiled = JasperCompileManager.compileReport(design);
            var printed = JasperFillManager.fillReport(compiled, new java.util.HashMap<String,Object>(), new JRMapCollectionDataSource(data));
            JasperExportManager.exportReportToPdfFile(printed, file.toAbsolutePath().toString());
        } catch (JRException exception) {
            throw new BackendException("Could not create the Jasper PDF report.", exception);
        }
    }

    private static void exportTemplate(Path file,String template,List<Map<String,Object>> records) {
        try(InputStream source=JasperPdf.class.getResourceAsStream("/reports/"+template+".jrxml")) {
            if(source==null)throw new BackendException("Missing Jasper template: "+template);
            var compiled=JasperCompileManager.compileReport(source);
            List<Map<String,?>> data=new ArrayList<>();
            for(var record:records) {
                Map<String,Object> line=new LinkedHashMap<>();
                record.forEach((key,value)->line.put(key,value==null?"":value.toString()));
                data.add(line);
            }
            Map<String,Object> parameters=new java.util.HashMap<>();
            parameters.put("logo",JasperPdf.class.getResource("/images/NEXORA_Logo_White.png"));
            var print=JasperFillManager.fillReport(compiled,parameters,new JRMapCollectionDataSource(data));
            JasperExportManager.exportReportToPdfFile(print,file.toAbsolutePath().toString());
        } catch(java.io.IOException|JRException exception) {
            throw new BackendException("Could not create the Jasper PDF report.",exception);
        }
    }

    public static void exportBusinessDocument(Path file,Backend backend,Backend.Session session,
                                              String entity,Map<String,Object> record) {
        if(entity.equals("Payment") || entity.equals("SalaryPayment")) {
            exportReceipt(file,backend,session,entity,record);
            return;
        }
        if(!entity.equals("Invoice") && !entity.equals("Quotation"))
            throw new BackendException("No document template for "+entity);
        boolean invoice=entity.equals("Invoice");
        String idField=invoice?"invoice_id":"quotation_id";
        Object id=record.get(idField);
        Map<String,Object> quote=invoice?find(backend.list(session,"Quotation"),"quotation_id",record.get("quotation_id")):record;
        Map<String,Object> request=find(backend.list(session,"ServiceRequest"),"request_id",quote.get("request_id"));
        Map<String,Object> client=find(backend.list(session,"Client"),"client_id",request.get("client_id"));
        Map<String,Object> pack=find(backend.list(session,"Package"),"package_id",request.get("package_id"));
        List<Map<String,Object>> services=backend.list(session,"Service");
        List<Map<String,Object>> source=backend.list(session,invoice?"InvoiceItem":"QuotationItem");
        List<Map<String,?>> lines=new ArrayList<>();
        BigDecimal subtotal=BigDecimal.ZERO;
        for(var item:source)if(Rules.same(item.get(idField),id)) {
            BigDecimal amount=Rules.decimal(item,"quantity").multiply(Rules.decimal(item,"unit_price"));
            subtotal=subtotal.add(amount);
            Map<String,Object> line=new LinkedHashMap<>();
            line.put("service",text(find(services,"service_id",item.get("service_id")).get("name")));
            line.put("description",text(item.get("description")));
            line.put("quantity",text(item.get("quantity")));
            line.put("unit_price",money(Rules.decimal(item,"unit_price")));
            line.put("line_total",money(amount));
            lines.add(line);
        }
        BigDecimal discount=Rules.decimal(record,"discount");
        BigDecimal total=subtotal.subtract(discount);
        Map<String,Object> params=new java.util.HashMap<>();
        params.put("logo",JasperPdf.class.getResource("/images/NEXORA_Logo_White.png"));
        params.put("document_no",(invoice?"INV-":"QT-")+String.format("%05d",((Number)id).longValue()));
        params.put("client",text(client.get("business_name")));
        params.put("contact",text(client.get("contact_name")));
        params.put("email",text(client.get("email")));
        params.put("package_name",pack.isEmpty()?"Custom services":text(pack.get("name")));
        params.put("date_label",invoice?"Issued": "Valid until");
        params.put("date_value",text(record.get(invoice?"issued_on":"valid_until")));
        params.put("due_label",invoice?"Due":"Status");
        params.put("due_value",text(record.get(invoice?"due_on":"status")));
        params.put("subtotal",money(subtotal));params.put("discount",money(discount));
        params.put("total",money(total));
        if(invoice) {
            var summary=backend.invoiceSummary(session,((Number)id).longValue());
            params.put("paid",money(Rules.decimal(summary,"paid")));
            params.put("balance",money(Rules.decimal(summary,"balance")));
            params.put("status",text(summary.get("status")));
        } else {
            params.put("paid","—");params.put("balance","—");params.put("status",text(record.get("status")));
        }
        try(InputStream sourceFile=JasperPdf.class.getResourceAsStream("/reports/"+(invoice?"invoice_document":"quotation_document")+".jrxml")) {
            if(sourceFile==null)throw new BackendException("Missing document Jasper template.");
            var compiled=JasperCompileManager.compileReport(sourceFile);
            var print=JasperFillManager.fillReport(compiled,params,new JRMapCollectionDataSource(lines));
            JasperExportManager.exportReportToPdfFile(print,file.toAbsolutePath().toString());
        } catch(java.io.IOException|JRException exception) {
            throw new BackendException("Could not create the "+entity+" PDF.",exception);
        }
    }

    private static Map<String,Object> find(List<Map<String,Object>> rows,String key,Object value) {
        return rows.stream().filter(row->Rules.same(row.get(key),value)).findFirst().orElse(Map.of());
    }
    private static String text(Object value) {return value==null?"—":value.toString();}
    private static String money(BigDecimal value) {return "LKR "+value.setScale(2,java.math.RoundingMode.HALF_UP).toPlainString();}

    private static void exportReceipt(Path file,Backend backend,Backend.Session session,
                                      String entity,Map<String,Object> record) {
        boolean salary=entity.equals("SalaryPayment");
        Map<String,Object> params=new java.util.HashMap<>();
        params.put("logo",JasperPdf.class.getResource("/images/NEXORA_Logo_White.png"));
        params.put("heading",salary?"SALARY PAYMENT SLIP":"PAYMENT RECEIPT");
        Object id=record.get(salary?"salary_payment_id":"payment_id");
        params.put("receipt_no",(salary?"SAL-":"PAY-")+String.format("%05d",((Number)id).longValue()));
        params.put("date",text(record.get(salary?"paid_at":"paid_at")));
        params.put("method",text(record.get("method")));
        params.put("reference",text(record.get("reference")));
        params.put("amount",money(Rules.decimal(record,"amount")));
        if(salary) {
            var payroll=find(backend.list(session,"Payroll"),"payroll_id",record.get("payroll_id"));
            var employee=find(backend.list(session,"Employee"),"employee_id",payroll.get("employee_id"));
            BigDecimal net=Rules.decimal(payroll,"basic_salary").add(Rules.decimal(payroll,"allowances"))
                    .subtract(Rules.decimal(payroll,"deductions"));
            params.put("party_label","Employee");params.put("party",text(employee.get("name")));
            params.put("related_label","Payroll Period");params.put("related",text(payroll.get("period")));
            params.put("total_label","Net Salary");params.put("total",money(net));
            params.put("balance_label","Payroll Balance");
            BigDecimal paid=backend.list(session,"SalaryPayment").stream()
                    .filter(row->Rules.same(row.get("payroll_id"),record.get("payroll_id")))
                    .map(row->Rules.decimal(row,"amount")).reduce(BigDecimal.ZERO,BigDecimal::add);
            params.put("balance",money(net.subtract(paid)));
        } else {
            var invoice=find(backend.list(session,"Invoice"),"invoice_id",record.get("invoice_id"));
            var quote=find(backend.list(session,"Quotation"),"quotation_id",invoice.get("quotation_id"));
            var request=find(backend.list(session,"ServiceRequest"),"request_id",quote.get("request_id"));
            var client=find(backend.list(session,"Client"),"client_id",request.get("client_id"));
            var summary=backend.invoiceSummary(session,((Number)record.get("invoice_id")).longValue());
            params.put("party_label","Received From");params.put("party",text(client.get("business_name")));
            params.put("related_label","Invoice");
            params.put("related","INV-"+String.format("%05d",((Number)record.get("invoice_id")).longValue()));
            params.put("total_label","Invoice Total");params.put("total",money(Rules.decimal(summary,"total")));
            params.put("balance_label","Current Balance");params.put("balance",money(Rules.decimal(summary,"balance")));
        }
        try(InputStream sourceFile=JasperPdf.class.getResourceAsStream("/reports/"+
                (salary?"salary_payment_slip":"payment_receipt")+".jrxml")) {
            if(sourceFile==null)throw new BackendException("Missing payment Jasper template.");
            var compiled=JasperCompileManager.compileReport(sourceFile);
            var print=JasperFillManager.fillReport(compiled,params,new net.sf.jasperreports.engine.JREmptyDataSource(1));
            JasperExportManager.exportReportToPdfFile(print,file.toAbsolutePath().toString());
        } catch(java.io.IOException|JRException exception) {
            throw new BackendException("Could not create the payment PDF.",exception);
        }
    }

    private static String heading(String field) {
        String text=field.replace('_',' ');
        return text.isEmpty()?text:Character.toUpperCase(text.charAt(0))+text.substring(1);
    }

    private static int columnWidth(String field) {
        String name=field.toLowerCase();
        if(name.contains("description")||name.contains("requirements")||name.contains("notes"))return 260;
        if(name.contains("email")||name.contains("address"))return 210;
        if(name.endsWith("_id")||name.equals("status")||name.equals("active"))return 100;
        if(name.contains("name")||name.contains("title")||name.contains("designation"))return 180;
        return 150;
    }

    private static JRDesignRectangle box(int x,int y,int width,int height,Color color) {
        JRDesignRectangle rectangle=new JRDesignRectangle();
        rectangle.setX(x);rectangle.setY(y);rectangle.setWidth(width);rectangle.setHeight(height);
        rectangle.setMode(ModeEnum.OPAQUE);rectangle.setBackcolor(color);
        rectangle.getLinePen().setLineColor(color);
        return rectangle;
    }

    private static JRDesignLine rule(int x,int y,int width,int height,Color color) {
        JRDesignLine line=new JRDesignLine();
        line.setX(x);line.setY(y);line.setWidth(width);line.setHeight(height);
        line.getLinePen().setLineColor(color);
        return line;
    }

    private static JRDesignStaticText label(String text, int x, int y, int width, int height,
                                             int fontSize, boolean bold, Color color) {
        JRDesignStaticText label = new JRDesignStaticText();
        label.setText(text);
        label.setX(x);
        label.setY(y);
        label.setWidth(width);
        label.setHeight(height);
        label.setFontName("SansSerif");
        label.setFontSize((float) fontSize);
        label.setBold(bold);
        label.setForecolor(color);
        return label;
    }
}
