package lk.ijse.nexora.model.core;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.*;
import java.util.zip.*;

public final class Exports {
    private Exports() {}
    /** UTF-8 CSV, quoted values, formula injection neutralized for spreadsheet readers. */
    public static void csv(Path path,List<Map<String,Object>> rows,List<String> columns) throws IOException {
        try(BufferedWriter writer=Files.newBufferedWriter(path,StandardCharsets.UTF_8)) {
            writer.write('\ufeff');writer.write(line(columns));writer.newLine();
            for(var row:rows) {writer.write(line(columns.stream().map(row::get).toList()));writer.newLine();}
        }
    }
    private static String line(List<?> values) {return values.stream().map(value->{
        String v=Objects.toString(value,"");
        String safe=v.stripLeading();if(!(value instanceof Number)&&!safe.isEmpty() && "=+-@\t\r".indexOf(safe.charAt(0))>=0)v="'"+v;
        return "\""+v.replace("\"","\"\"")+"\"";
    }).collect(java.util.stream.Collectors.joining(","));}

    /** Formatted Excel workbook using the built-in ZIP/XML APIs; no extra dependency. */
    public static void xlsx(Path path,String title,List<Map<String,Object>> rows,List<String> columns) throws IOException {
        if(columns.isEmpty())throw new IOException("No columns to export.");
        try(ZipOutputStream zip=new ZipOutputStream(Files.newOutputStream(path))) {
            entry(zip,"[Content_Types].xml","""
                    <?xml version="1.0" encoding="UTF-8"?>
                    <Types xmlns="http://schemas.openxmlformats.org/package/2006/content-types">
                    <Default Extension="rels" ContentType="application/vnd.openxmlformats-package.relationships+xml"/>
                    <Default Extension="xml" ContentType="application/xml"/>
                    <Override PartName="/xl/workbook.xml" ContentType="application/vnd.openxmlformats-officedocument.spreadsheetml.sheet.main+xml"/>
                    <Override PartName="/xl/worksheets/sheet1.xml" ContentType="application/vnd.openxmlformats-officedocument.spreadsheetml.worksheet+xml"/>
                    <Override PartName="/xl/styles.xml" ContentType="application/vnd.openxmlformats-officedocument.spreadsheetml.styles+xml"/>
                    </Types>""");
            entry(zip,"_rels/.rels","""
                    <?xml version="1.0" encoding="UTF-8"?>
                    <Relationships xmlns="http://schemas.openxmlformats.org/package/2006/relationships">
                    <Relationship Id="rId1" Type="http://schemas.openxmlformats.org/officeDocument/2006/relationships/officeDocument" Target="xl/workbook.xml"/>
                    </Relationships>""");
            entry(zip,"xl/workbook.xml","""
                    <?xml version="1.0" encoding="UTF-8"?>
                    <workbook xmlns="http://schemas.openxmlformats.org/spreadsheetml/2006/main" xmlns:r="http://schemas.openxmlformats.org/officeDocument/2006/relationships">
                    <sheets><sheet name="Report" sheetId="1" r:id="rId1"/></sheets></workbook>""");
            entry(zip,"xl/_rels/workbook.xml.rels","""
                    <?xml version="1.0" encoding="UTF-8"?>
                    <Relationships xmlns="http://schemas.openxmlformats.org/package/2006/relationships">
                    <Relationship Id="rId1" Type="http://schemas.openxmlformats.org/officeDocument/2006/relationships/worksheet" Target="worksheets/sheet1.xml"/>
                    <Relationship Id="rId2" Type="http://schemas.openxmlformats.org/officeDocument/2006/relationships/styles" Target="styles.xml"/>
                    </Relationships>""");
            entry(zip,"xl/styles.xml","""
                    <?xml version="1.0" encoding="UTF-8"?>
                    <styleSheet xmlns="http://schemas.openxmlformats.org/spreadsheetml/2006/main">
                    <fonts count="3"><font><sz val="11"/><name val="Calibri"/></font><font><b/><sz val="15"/><color rgb="FFFFFFFF"/><name val="Calibri"/></font><font><b/><sz val="11"/><color rgb="FF24324D"/><name val="Calibri"/></font></fonts>
                    <fills count="4"><fill><patternFill patternType="none"/></fill><fill><patternFill patternType="gray125"/></fill><fill><patternFill patternType="solid"><fgColor rgb="FF172554"/><bgColor indexed="64"/></patternFill></fill><fill><patternFill patternType="solid"><fgColor rgb="FFEDF2F7"/><bgColor indexed="64"/></patternFill></fill></fills>
                    <borders count="2"><border><left/><right/><top/><bottom/><diagonal/></border><border><left/><right/><top/><bottom style="thin"><color rgb="FFCED7E2"/></bottom><diagonal/></border></borders>
                    <cellStyleXfs count="1"><xf numFmtId="0" fontId="0" fillId="0" borderId="0"/></cellStyleXfs>
                    <cellXfs count="4"><xf numFmtId="0" fontId="0" fillId="0" borderId="0" xfId="0"/><xf numFmtId="0" fontId="1" fillId="2" borderId="0" xfId="0" applyFont="1" applyFill="1"/><xf numFmtId="0" fontId="2" fillId="3" borderId="1" xfId="0" applyFont="1" applyFill="1" applyBorder="1"/><xf numFmtId="0" fontId="0" fillId="0" borderId="1" xfId="0" applyBorder="1"/></cellXfs>
                    </styleSheet>""");
            StringBuilder sheet=new StringBuilder("<?xml version=\"1.0\" encoding=\"UTF-8\"?><worksheet xmlns=\"http://schemas.openxmlformats.org/spreadsheetml/2006/main\">");
            sheet.append("<sheetViews><sheetView workbookViewId=\"0\"><pane ySplit=\"4\" topLeftCell=\"A5\" activePane=\"bottomLeft\" state=\"frozen\"/></sheetView></sheetViews><cols>");
            for(int i=0;i<columns.size();i++) {
                int length=columns.get(i).length();
                for(var row:rows)length=Math.max(length,Objects.toString(row.get(columns.get(i)),"").length());
                sheet.append("<col min=\"").append(i+1).append("\" max=\"").append(i+1).append("\" width=\"")
                        .append(Math.min(42,Math.max(14,length+3))).append("\" customWidth=\"1\"/>");
            }
            sheet.append("</cols><sheetData><row r=\"1\">");
            cell(sheet,"A1","NEXORA  |  "+title,1);
            sheet.append("</row><row r=\"2\">");
            cell(sheet,"A2","Generated "+java.time.LocalDate.now()+"  •  "+rows.size()+" records",0);
            sheet.append("</row><row r=\"4\">");
            for(int i=0;i<columns.size();i++)cell(sheet,col(i)+"4",heading(columns.get(i)),2);
            sheet.append("</row>");
            for(int r=0;r<rows.size();r++) {
                int rowNo=r+5;sheet.append("<row r=\"").append(rowNo).append("\">");
                for(int c=0;c<columns.size();c++)cell(sheet,col(c)+rowNo,rows.get(r).get(columns.get(c)),3);
                sheet.append("</row>");
            }
            sheet.append("</sheetData><mergeCells count=\"2\"><mergeCell ref=\"A1:").append(col(columns.size()-1)).append("1\"/>")
                    .append("<mergeCell ref=\"A2:").append(col(columns.size()-1)).append("2\"/></mergeCells>");
            sheet.append("<autoFilter ref=\"A4:").append(col(columns.size()-1)).append(Math.max(4,rows.size()+4)).append("\"/>");
            sheet.append("</worksheet>");
            entry(zip,"xl/worksheets/sheet1.xml",sheet.toString());
        }
    }
    private static void entry(ZipOutputStream zip,String name,String xml) throws IOException {
        zip.putNextEntry(new ZipEntry(name));zip.write(xml.getBytes(StandardCharsets.UTF_8));zip.closeEntry();
    }
    private static void cell(StringBuilder out,String ref,Object value,int style) {
        if(value instanceof Number number)out.append("<c r=\"").append(ref).append("\" s=\"").append(style).append("\"><v>")
                .append(number).append("</v></c>");
        else out.append("<c r=\"").append(ref).append("\" s=\"").append(style).append("\" t=\"inlineStr\"><is><t>")
                .append(xml(Objects.toString(value,""))).append("</t></is></c>");
    }
    private static String xml(String text) {return text.replace("&","&amp;").replace("<","&lt;").replace(">","&gt;").replace("\"","&quot;");}
    private static String col(int index) {StringBuilder name=new StringBuilder();for(int n=index+1;n>0;n=(n-1)/26)name.insert(0,(char)('A'+(n-1)%26));return name.toString();}
    private static String heading(String name) {String text=name.replace('_',' ');return Character.toUpperCase(text.charAt(0))+text.substring(1);}
}
