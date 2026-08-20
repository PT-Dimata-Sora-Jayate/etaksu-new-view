package com.dimata.wpupload.print;

/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author dimata005
 */
import com.dimata.qdep.form.FRMHandler;
import com.dimata.qdep.form.FRMQueryString;
import com.lowagie.text.Element;
import com.lowagie.text.DocumentException;
import com.lowagie.text.Table;
import com.lowagie.text.Chunk;
import com.lowagie.text.PageSize;
import com.lowagie.text.Document;
import com.lowagie.text.Cell;
import com.dimata.webclient.AppSetting;
import com.dimata.wpupload.entity.esptpd.PstESPTPD;
import com.dimata.wpupload.entity.reklame.PstReklamepermohonan;
import com.dimata.wpupload.entity.reklame.Reklamepermohonan;
import com.dimata.wpupload.entity.wpnamabadan.NamaBadan;
import com.dimata.wpupload.entity.wpnamabadan.PstNamaBadan;
import com.dimata.wpupload.entity.wpnamabadan.PstSubjenisusaha;
import com.dimata.wpupload.entity.wpnamabadan.Subjenisusaha;
import com.lowagie.text.Font;
import com.lowagie.text.pdf.PdfWriter;
import javax.servlet.ServletConfig;
import javax.servlet.ServletException;
import javax.servlet.ServletOutputStream;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.awt.*;
import java.io.ByteArrayOutputStream;
import java.util.Vector;
import org.json.JSONArray;
import org.json.JSONObject;

public class printDataBankReklame  extends HttpServlet {
    
    // setting the color values
    public static final Color border = new Color(0x00, 0x00, 0x00);
    public static final Color bgColor = new Color(220, 220, 220);
    // setting some fonts in the color chosen by the user
    public static final Font fontHeaderBig = new Font(Font.TIMES_NEW_ROMAN, 10, Font.NORMAL, border);
    public static final Font fontHeader = new Font(Font.TIMES_NEW_ROMAN, 9, Font.NORMAL, border);
    public static final Font addrFont = new Font(Font.TIMES_NEW_ROMAN, 9, Font.NORMAL, border);
    public static final Font fontImage = new Font(Font.TIMES_NEW_ROMAN, 10, Font.BOLD, border);
    public static final Font tableContent = new Font(Font.TIMES_NEW_ROMAN, 11, Font.NORMAL, border);
    public static final Font fontContent = new Font(Font.TIMES_NEW_ROMAN, 11, Font.BOLD, border);
    public static final Font fontContentSmall = new Font(Font.TIMES_NEW_ROMAN, 7, Font.NORMAL, border);

    public void init(ServletConfig config) throws ServletException {

        super.init(config);

    }

    /**
     * Destroys the servlet.
     *
     */
    public void destroy() {
    }

    /**
     * Processes requests for both HTTP <code>GET</code> and <code>POST</code>
     * methods.
     *
     * @param request servlet request
     *
     * @param response servlet response
     *
     */
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, java.io.IOException {
        
        String idBadan = FRMQueryString.requestString(request, "idBadan");
        String periode = FRMQueryString.requestString(request, "periode");
        String jenisPajak = FRMQueryString.requestString(request, "jenisPajak");
        int nowprek = FRMQueryString.requestInt(request,"NoWp");

        String startDate = "10";
        String oDate = "";//FRMQueryString.requestString(request, "tanggalEnd");

        String startEnd = "10";
        String oEnd = "";//FRMQueryString.requestString(request, "tanggalEnd");
       
        /*data table payment*/
        Vector listPaymentReklame = new Vector();
        if(AppSetting.SQL_VERSION == AppSetting.DBSVR_ORACLE){
        }else{
            switch (AppSetting.TYPE_APP_BACKOFFICE_JALAN) {
            }
        }

        switch (AppSetting.TYPE_APP_BACKOFFICE_JALAN) {
        }

        Document document = new Document(PageSize.A4, 20, 20, 10, 50);
        document.addTitle("Data Bank Reklame");

        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        try {

            PdfWriter writer = PdfWriter.getInstance(document, baos);
            document.addSubject("This is a subject.");
            document.addSubject("This is a subject two.");

            document.open();
            document.add(getTitleHeader(startDate, startEnd));
            document.add(getHr(startDate, startEnd));
            document.add(getTitle(periode,idBadan,jenisPajak));
            
            String wrClause = " BADAN_ID = "+idBadan;
            if(nowprek!=0){
                wrClause += " AND NOMER_PAJAK = "+nowprek;
            }
            if(!periode.equals("0")){
            wrClause += " AND YEAR(TANGGAL_MULAI_IJIN) = "+periode;
            }
            JSONObject data = PstESPTPD.getDataBankRek(0, 0, wrClause, " NOMER_PAJAK,TANGGAL_MULAI_IJIN ASC ");
            
            document.add(getContent(writer, document, data,periode,idBadan,jenisPajak));
            

        } catch (DocumentException de) {

            System.err.println(de.getMessage());

            de.printStackTrace();

        }

        // step 5: closing the document
        document.close();

        // we have written the pdfstream to a ByteArrayOutputStream,
        // now we are going to write this outputStream to the ServletOutputStream
        // after we have set the contentlength (see http://www.lowagie.com/iText/faq.html#msie)
        response.setContentType("application/pdf");

        response.setContentLength(baos.size());

        ServletOutputStream out = response.getOutputStream();

        baos.writeTo(out);

        out.flush();

        // }
        // else{
        // }
    }
    
    public static Table getTitleHeader(String startDate, String startEnd) {

        /* start creating content */
        try {

            int contentWith[] = {40, 20, 20, 20};

            Table content = new Table(4);

            content.setWidth(100);

            content.setWidths(contentWith);

            content.setAlignment(0);

            content.setBorderWidth(0);

            content.setCellpadding(0);

            content.setCellspacing(1);

            Cell cnt = new Cell(new Chunk(""+AppSetting.REPORT_INSTANSI, fontHeaderBig));

            cnt.setColspan(4);

            cnt.setBorderColor(new Color(255, 255, 255));

            cnt.setVerticalAlignment(Element.ALIGN_MIDDLE);

            cnt.setHorizontalAlignment(Element.ALIGN_CENTER);

            content.addCell(cnt);
            
            cnt = new Cell(new Chunk(""+AppSetting.REPORT_DINAS, fontHeaderBig));

            cnt.setColspan(4);

            cnt.setBorderColor(new Color(255, 255, 255));

            cnt.setVerticalAlignment(Element.ALIGN_MIDDLE);

            cnt.setHorizontalAlignment(Element.ALIGN_CENTER);

            content.addCell(cnt);
            
            cnt = new Cell(new Chunk(""+AppSetting.REPORT_INSTANSI_ALAMAT, fontHeaderBig));

            cnt.setColspan(4);

            cnt.setBorderColor(new Color(255, 255, 255));

            cnt.setVerticalAlignment(Element.ALIGN_MIDDLE);

            cnt.setHorizontalAlignment(Element.ALIGN_CENTER);

            content.addCell(cnt);

            cnt = new Cell(new Chunk("", fontHeader));

            cnt.setColspan(4);
            
            cnt.setBorder(Rectangle.OUT_TOP);

            cnt.setBorderColor(Color.BLACK);

            cnt.setVerticalAlignment(Element.ALIGN_MIDDLE);

            cnt.setHorizontalAlignment(Element.ALIGN_CENTER);

            content.addCell(cnt);

            return content;

        } catch (Exception e) {

            System.out.println(e.toString());

        }

        return null;
    }

    public static Table getTitle(String periode, String idBadan,String jenisPajak) {

        /* start creating content */
        try {
            //get nama badan
            NamaBadan entNamaBadan = PstNamaBadan.fetchExc(Long.valueOf(idBadan));

            int contentWith[] = {20, 20, 20, 20};

            Table content = new Table(4);

            content.setWidth(100);

            content.setWidths(contentWith);

            content.setAlignment(0);

            content.setBorderWidth(0);

            content.setCellpadding(0);

            content.setCellspacing(0);

            Cell cnt = new Cell(new Chunk("BANK DATA", fontHeaderBig));

            cnt.setColspan(4);

            cnt.setBorderColor(new Color(255, 255, 255));

            cnt.setVerticalAlignment(Element.ALIGN_MIDDLE);

            cnt.setHorizontalAlignment(Element.ALIGN_CENTER);

            content.addCell(cnt);

            cnt = new Cell(new Chunk("Periode "+periode, fontHeader));//cnt = new Cell(new Chunk("TANGGAL " + startDate.substring(0, 11) + " s/d " + startEnd.substring(0, 11), fontHeader));

            cnt.setColspan(4);

            cnt.setBorderColor(new Color(255, 255, 255));

            cnt.setVerticalAlignment(Element.ALIGN_MIDDLE);

            cnt.setHorizontalAlignment(Element.ALIGN_CENTER);

            content.addCell(cnt);
            
            //space
             cnt = new Cell(new Chunk("", fontHeaderBig));

            cnt.setColspan(4);

            cnt.setBorderColor(new Color(255, 255, 255));

            cnt.setVerticalAlignment(Element.ALIGN_MIDDLE);

            cnt.setHorizontalAlignment(Element.ALIGN_CENTER);

            content.addCell(cnt);

            //row 1
            cnt = new Cell(new Chunk("NPWPD", fontHeader));

            cnt.setColspan(1);

            cnt.setBorderColor(new Color(255, 255, 255));

            cnt.setVerticalAlignment(Element.ALIGN_MIDDLE);

            cnt.setHorizontalAlignment(Element.ALIGN_LEFT);

            content.addCell(cnt);
            
            cnt = new Cell(new Chunk(":"+entNamaBadan.getNbNPWPD(), fontHeader));

            cnt.setColspan(1);

            cnt.setBorderColor(new Color(255, 255, 255));

            cnt.setVerticalAlignment(Element.ALIGN_MIDDLE);

            cnt.setHorizontalAlignment(Element.ALIGN_LEFT);

            content.addCell(cnt);
            
            cnt = new Cell(new Chunk("Usaha", fontHeader));

            cnt.setColspan(1);

            cnt.setBorderColor(new Color(255, 255, 255));

            cnt.setVerticalAlignment(Element.ALIGN_MIDDLE);

            cnt.setHorizontalAlignment(Element.ALIGN_LEFT);

            content.addCell(cnt);
            
            //get nama jenis usaha
            Subjenisusaha entSubjenisusaha = PstSubjenisusaha.fetchExc(Long.valueOf(entNamaBadan.getNbJenisUsaha()));
            
            cnt = new Cell(new Chunk(":"+entSubjenisusaha.getNama(), fontHeader));

            cnt.setColspan(1);

            cnt.setBorderColor(new Color(255, 255, 255));

            cnt.setVerticalAlignment(Element.ALIGN_MIDDLE);

            cnt.setHorizontalAlignment(Element.ALIGN_LEFT);

            content.addCell(cnt);
            
            //row 2
            cnt = new Cell(new Chunk("Nama", fontHeader));

            cnt.setColspan(1);

            cnt.setBorderColor(new Color(255, 255, 255));

            cnt.setVerticalAlignment(Element.ALIGN_MIDDLE);

            cnt.setHorizontalAlignment(Element.ALIGN_LEFT);

            content.addCell(cnt);
            
            cnt = new Cell(new Chunk(":"+entNamaBadan.getNbNamaBadan(), fontHeader));

            cnt.setColspan(1);

            cnt.setBorderColor(new Color(255, 255, 255));

            cnt.setVerticalAlignment(Element.ALIGN_MIDDLE);

            cnt.setHorizontalAlignment(Element.ALIGN_LEFT);

            content.addCell(cnt);
            
            cnt = new Cell(new Chunk("Alamat", fontHeader));

            cnt.setColspan(1);

            cnt.setBorderColor(new Color(255, 255, 255));

            cnt.setVerticalAlignment(Element.ALIGN_MIDDLE);

            cnt.setHorizontalAlignment(Element.ALIGN_LEFT);

            content.addCell(cnt);
            
            cnt = new Cell(new Chunk(":"+entNamaBadan.getNbAlamatUsaha(), fontHeader));

            cnt.setColspan(1);

            cnt.setBorderColor(new Color(255, 255, 255));

            cnt.setVerticalAlignment(Element.ALIGN_MIDDLE);

            cnt.setHorizontalAlignment(Element.ALIGN_LEFT);

            content.addCell(cnt);
            
            return content;

        } catch (Exception e) {

            System.out.println(e.toString());

        }

        return null;
    }
    
    public static Table getHr(String startDate, String startEnd) {

        /* start creating content */
        try {

            int contentWith[] = {40, 20, 20, 20};

            Table content = new Table(4);

            content.setWidth(100);

            content.setWidths(contentWith);

            content.setAlignment(0);

            content.setBorderWidth(1);

            content.setCellpadding(0);

            content.setCellspacing(1);

            return content;

        } catch (Exception e) {

            System.out.println(e.toString());

        }

        return null;
    }
    
    public static Table getContent(PdfWriter writer, Document document, JSONObject result,String periode,String idBadan,String jenisPajak) {
        try {
            Table content = getHeader();
            
            double jmlhPajak = 0.0;
            double jmlhDenda = 0.0;
            double jmlhJbb = 0.0;

            int count = 0;
            double total = 0.0;
            int no = 1;
            JSONArray dataArry = (JSONArray) result.getJSONArray("data");
            if(dataArry.length() >0 ){
                for (int i = 0; i < dataArry.length(); i++) {
                    JSONObject list = (JSONObject) dataArry.get(i);
                    String Status = "";
                    String dtStatus = ""+list.getString("STATUS");
                    if(dtStatus.equals("3")){
                        Status = "TURUN";
                    }else{
                        String wrcalusePermo = " "+PstReklamepermohonan.fieldNames[PstReklamepermohonan.FLD_ID_PERMOHONAN]+"="+list.getString("JNSPERMO");
                        Vector jsnPemo = PstReklamepermohonan.list(0, 0, wrcalusePermo, "");
                        if(jsnPemo.size()>0){
                            for (int j = 0; j < jsnPemo.size(); j++) {
                                Reklamepermohonan entReklamepermohonan = (Reklamepermohonan) jsnPemo.get(j);
                                Status = entReklamepermohonan.getJenis_permohonan();
                            }
                        }
                    }

                    //get jenis ketetapan
                    String wrGetKetetap = "";
                    String nameKete = "";
                    JSONObject dataKetetap = PstESPTPD.getJnsKetetapan(0, 0, wrGetKetetap, "");
                    JSONArray dataArryKetetap = (JSONArray) dataKetetap.getJSONArray("data");
                    if(dataArryKetetap.length() >0 ){
                        JSONObject listKetetap = (JSONObject) dataArryKetetap.get(0);
                        nameKete = listKetetap.getString("JNSKTP");
                    }
                    try {
                        count = count + 1;

                        Cell cnt = new Cell(new Chunk("" + (count), fontContentSmall));//1
                        cnt.setVerticalAlignment(Element.ALIGN_MIDDLE);
                        cnt.setHorizontalAlignment(Element.ALIGN_CENTER);
                        content.addCell(cnt);

                        cnt = new Cell(new Chunk(""+nameKete, fontContentSmall));//2
                        cnt.setVerticalAlignment(Element.ALIGN_MIDDLE);
                        cnt.setHorizontalAlignment(Element.ALIGN_CENTER);
                        content.addCell(cnt);
                        
                        cnt = new Cell(new Chunk(""+list.getString("NOPAJAK"), fontContentSmall));//2
                        cnt.setVerticalAlignment(Element.ALIGN_MIDDLE);
                        cnt.setHorizontalAlignment(Element.ALIGN_LEFT);
                        content.addCell(cnt);
                        
                        cnt = new Cell(new Chunk(""+Status, fontContentSmall));//2
                        cnt.setVerticalAlignment(Element.ALIGN_MIDDLE);
                        cnt.setHorizontalAlignment(Element.ALIGN_CENTER);
                        content.addCell(cnt);
                        
                        cnt = new Cell(new Chunk(""+list.getString("TGLMULAI"), fontContentSmall));//2
                        cnt.setVerticalAlignment(Element.ALIGN_MIDDLE);
                        cnt.setHorizontalAlignment(Element.ALIGN_CENTER);
                        content.addCell(cnt);
                        
                        cnt = new Cell(new Chunk(""+list.getString("TGLSELESAI"), fontContentSmall));//2
                        cnt.setVerticalAlignment(Element.ALIGN_MIDDLE);
                        cnt.setHorizontalAlignment(Element.ALIGN_CENTER);
                        content.addCell(cnt);
                        
                        cnt = new Cell(new Chunk(""+FRMHandler.FormatRupiah(Double.valueOf(list.getString("PAJAK"))), fontContentSmall));//2
                        cnt.setVerticalAlignment(Element.ALIGN_MIDDLE);
                        cnt.setHorizontalAlignment(Element.ALIGN_RIGHT);
                        content.addCell(cnt);
                        
                        cnt = new Cell(new Chunk(""+FRMHandler.FormatRupiah(Double.valueOf(list.getString("DENDA"))), fontContentSmall));//2
                        cnt.setVerticalAlignment(Element.ALIGN_MIDDLE);
                        cnt.setHorizontalAlignment(Element.ALIGN_RIGHT);
                        content.addCell(cnt);
                        
                        cnt = new Cell(new Chunk(""+FRMHandler.FormatRupiah(Double.valueOf(list.getString("JBB"))), fontContentSmall));//2
                        cnt.setVerticalAlignment(Element.ALIGN_MIDDLE);
                        cnt.setHorizontalAlignment(Element.ALIGN_RIGHT);
                        content.addCell(cnt);
                        
                        jmlhPajak += Double.valueOf(list.getString("PAJAK"));
                        jmlhDenda += Double.valueOf(list.getString("DENDA"));
                        jmlhJbb += Double.valueOf(list.getString("JBB"));

                    } catch (Exception exc1) {
                        System.out.println(exc1);
                    }
                }
            }
                
            Cell cnt = new Cell(new Chunk("", fontContentSmall));//1
            cnt.setVerticalAlignment(Element.ALIGN_MIDDLE);
            cnt.setHorizontalAlignment(Element.ALIGN_CENTER);
            content.addCell(cnt);

            cnt = new Cell(new Chunk("", fontContentSmall));//3
            cnt.setVerticalAlignment(Element.ALIGN_MIDDLE);
            cnt.setHorizontalAlignment(Element.ALIGN_LEFT);
            content.addCell(cnt);
            
            cnt = new Cell(new Chunk("", fontContentSmall));//3
            cnt.setVerticalAlignment(Element.ALIGN_MIDDLE);
            cnt.setHorizontalAlignment(Element.ALIGN_LEFT);
            content.addCell(cnt);
            
            cnt = new Cell(new Chunk("", fontContentSmall));//3
            cnt.setVerticalAlignment(Element.ALIGN_MIDDLE);
            cnt.setHorizontalAlignment(Element.ALIGN_LEFT);
            content.addCell(cnt);
            
            cnt = new Cell(new Chunk("", fontContentSmall));//3
            cnt.setVerticalAlignment(Element.ALIGN_MIDDLE);
            cnt.setHorizontalAlignment(Element.ALIGN_LEFT);
            content.addCell(cnt);

            cnt = new Cell(new Chunk(" TOTAL ", fontContentSmall));//4
            cnt.setVerticalAlignment(Element.ALIGN_MIDDLE);
            cnt.setHorizontalAlignment(Element.ALIGN_LEFT);
            content.addCell(cnt);

            cnt = new Cell(new Chunk("" + FRMHandler.FormatRupiah(jmlhPajak), fontContentSmall));//5
            cnt.setVerticalAlignment(Element.ALIGN_MIDDLE);
            cnt.setHorizontalAlignment(Element.ALIGN_RIGHT);
            content.addCell(cnt);

            cnt = new Cell(new Chunk("" + FRMHandler.FormatRupiah(jmlhDenda), fontContentSmall));//5
            cnt.setVerticalAlignment(Element.ALIGN_MIDDLE);
            cnt.setHorizontalAlignment(Element.ALIGN_RIGHT);
            content.addCell(cnt);

            cnt = new Cell(new Chunk("" + FRMHandler.FormatRupiah(jmlhJbb), fontContentSmall));//5
            cnt.setVerticalAlignment(Element.ALIGN_MIDDLE);
            cnt.setHorizontalAlignment(Element.ALIGN_RIGHT);
            content.addCell(cnt);

            return content;
        } catch (Exception e) {
            System.out.println(e.toString());
        }
        return null;
    }
    

    public static Table getHeader() throws Exception {

        int contentWith[] = {2,8,8,10,10,10,10,10,10};
        Table content = new Table(9);
        content.setWidth(100);
        content.setWidths(contentWith);
        content.setAlignment(0);
        content.setBorderWidth(0);
        content.setCellpadding(0);
        content.setCellspacing(1);

        Cell cnt = new Cell(new Chunk("NO", fontContentSmall));
        cnt.setBackgroundColor(bgColor);
        cnt.setVerticalAlignment(Element.ALIGN_MIDDLE);
        cnt.setHorizontalAlignment(Element.ALIGN_CENTER);
        content.addCell(cnt);

        cnt = new Cell(new Chunk("JENIS PELAPORAN", fontContentSmall));

        cnt.setBackgroundColor(bgColor);

        cnt.setVerticalAlignment(Element.ALIGN_MIDDLE);

        cnt.setHorizontalAlignment(Element.ALIGN_CENTER);

        content.addCell(cnt);

        cnt = new Cell(new Chunk("NO.WP", fontContentSmall));

        cnt.setBackgroundColor(bgColor);

        cnt.setVerticalAlignment(Element.ALIGN_MIDDLE);

        cnt.setHorizontalAlignment(Element.ALIGN_CENTER);

        content.addCell(cnt);

        cnt = new Cell(new Chunk("STATUS", fontContentSmall));

        cnt.setBackgroundColor(bgColor);

        cnt.setVerticalAlignment(Element.ALIGN_MIDDLE);

        cnt.setHorizontalAlignment(Element.ALIGN_CENTER);

        content.addCell(cnt);

        cnt = new Cell(new Chunk("AWAL MASSA PAJAK", fontContentSmall));

        cnt.setBackgroundColor(bgColor);

        cnt.setVerticalAlignment(Element.ALIGN_MIDDLE);

        cnt.setHorizontalAlignment(Element.ALIGN_CENTER);

        content.addCell(cnt);
        
        
        cnt = new Cell(new Chunk("AKHIR MASSA PAJAK", fontContentSmall));

        cnt.setBackgroundColor(bgColor);

        cnt.setVerticalAlignment(Element.ALIGN_MIDDLE);

        cnt.setHorizontalAlignment(Element.ALIGN_CENTER);

        content.addCell(cnt);
        
        cnt = new Cell(new Chunk("PAJAK", fontContentSmall));

        cnt.setBackgroundColor(bgColor);

        cnt.setVerticalAlignment(Element.ALIGN_MIDDLE);

        cnt.setHorizontalAlignment(Element.ALIGN_CENTER);

        content.addCell(cnt);
        
        cnt = new Cell(new Chunk("DENDA", fontContentSmall));

        cnt.setBackgroundColor(bgColor);

        cnt.setVerticalAlignment(Element.ALIGN_MIDDLE);

        cnt.setHorizontalAlignment(Element.ALIGN_CENTER);

        content.addCell(cnt);
        
        cnt = new Cell(new Chunk("JBB", fontContentSmall));

        cnt.setBackgroundColor(bgColor);

        cnt.setVerticalAlignment(Element.ALIGN_MIDDLE);

        cnt.setHorizontalAlignment(Element.ALIGN_CENTER);

        content.addCell(cnt);

        return content;

    }

    /**
     * Handles the HTTP <code>GET</code> method.
     *
     * @param request servlet request
     *
     * @param response servlet response
     *
     */
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, java.io.IOException {

        processRequest(request, response);

    }

    /**
     * Handles the HTTP <code>POST</code> method.
     *
     * @param request servlet request
     *
     * @param response servlet response
     *
     */
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, java.io.IOException {

        processRequest(request, response);

    }

    /**
     * Returns a short description of the servlet.
     *
     */
    public String getServletInfo() {

        return "Short description";

    }
}
