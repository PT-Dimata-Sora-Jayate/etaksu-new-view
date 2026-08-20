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

import com.dimata.abt_pdam.entity.jenisPajak.PstJenisPajak;
import com.dimata.qdep.form.FRMQueryString;
import com.lowagie.text.Element;
import com.lowagie.text.DocumentException;
import com.lowagie.text.Table;
import com.lowagie.text.Chunk;
import com.lowagie.text.PageSize;
import com.lowagie.text.Document;
import com.lowagie.text.Cell;
import com.dimata.webclient.AppSetting;
import com.dimata.wpupload.entity.wpnamabadan.PstNamaBadan;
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
import java.util.HashMap;
import java.util.Vector;

public class printListWp  extends HttpServlet {
    
    // setting the color values
    public static final Color border = new Color(0x00, 0x00, 0x00);
    public static final Color bgColor = new Color(240, 240, 240);
    // setting some fonts in the color chosen by the user
    public static final Font fontHeaderBig = new Font(Font.TIMES_NEW_ROMAN, 10, Font.NORMAL, border);
    public static final Font fontHeader = new Font(Font.TIMES_NEW_ROMAN, 9, Font.NORMAL, border);
    public static final Font addrFont = new Font(Font.TIMES_NEW_ROMAN, 9, Font.NORMAL, border);
    public static final Font fontImage = new Font(Font.TIMES_NEW_ROMAN, 10, Font.BOLD, border);
    public static final Font tableContent = new Font(Font.TIMES_NEW_ROMAN, 11, Font.NORMAL, border);
    public static final Font fontContent = new Font(Font.TIMES_NEW_ROMAN, 11, Font.BOLD, border);
    public static final Font fontContentSmall = new Font(Font.TIMES_NEW_ROMAN, 5, Font.NORMAL, border);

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
        
        long jnsPajak = FRMQueryString.requestLong(request, "schJenisPajak");
        int tahun = FRMQueryString.requestInt(request, "schtahun");
        long kabupaten = FRMQueryString.requestLong(request, "schkabupaten");
        long kecamatan = FRMQueryString.requestLong(request, "schkecamatan");
        long kelurahan = FRMQueryString.requestLong(request, "schkelurahan");
        
        /*data table payment*/
        if(AppSetting.SQL_VERSION == AppSetting.DBSVR_ORACLE){
        }else{
            switch (AppSetting.TYPE_APP_BACKOFFICE_JALAN) {
            }
        }

        switch (AppSetting.TYPE_APP_BACKOFFICE_JALAN) {
        }

        Document document = new Document(PageSize.A4.rotate(), 20, 20, 10, 50);
        document.addTitle("Data List WP");

        ByteArrayOutputStream baos = new ByteArrayOutputStream();

        //System.out.println("masuk--0");
        try {

            // step2.2: creating an instance of the writer
            PdfWriter writer = PdfWriter.getInstance(document, baos);

            // step 3.1: adding some metadata to the document
            document.addSubject("This is a subject.");

            document.addSubject("This is a subject two.");

            document.open();
            document.add(getTitle());
            
            document.add(getContent(writer, document, kecamatan, tahun, jnsPajak, kabupaten, kelurahan));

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
    
    public static Table getTitleHeader(String kecamatan) {

        /* start creating content */
        try {

            int contentWith[] = {40};

            Table content = new Table(1);

            content.setWidth(100);

            content.setWidths(contentWith);

            content.setAlignment(0);

            content.setBorderWidth(0);

            content.setCellpadding(0);

            content.setCellspacing(1);

            Cell cnt = new Cell(new Chunk(""+kecamatan, fontHeader));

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

    public static Table getTitle() {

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

            cnt.setBorderColor(new Color(255, 255, 255));

            cnt.setVerticalAlignment(Element.ALIGN_MIDDLE);

            cnt.setHorizontalAlignment(Element.ALIGN_CENTER);

            content.addCell(cnt);

            return content;

        } catch (Exception e) {

            System.out.println(e.toString());

        }

        return null;
    }
    
    public static Table getContent(PdfWriter writer, Document document,long schkecamatan,int tahun,long jnsPajak,long schkabupaten,long schkelurahan) {
        
        String[] indoMonth = {
            "",
	    "Januari",
	    "Februari",
	    "Maret",
	    "April",
	    "Mei",
	    "Juni",
	    "Juli",
	    "Agustus",
	    "September",
	    "Oktober",
	    "November",
	    "Desember"
	};
        
        String namabadanas = "view_nama_badan";
        
        try {
            int contentWith[] = {2,7,4,10,10,16,16,6,6,6,10,10,3,3,4,4};//,10,10};//,10};
            
            Table content = getHeader();
            
            int count = 0;
            //if(listKecamatan.size()>0){
                //for (int a = 0; a < listKecamatan.size(); a++) {
                    //Kecamatan entKecamatan = (Kecamatan) listKecamatan.get(a);
               
                String wrClause = "";
                wrClause += " `"+PstNamaBadan.TBL_NAMABADAN+"`.`"+PstNamaBadan.fieldNames[PstNamaBadan.FLD_PARENT_ID]+"` != 0 ";
                if(jnsPajak != 0){
                    wrClause +=" AND jenis_pajak."+PstJenisPajak.fieldNames[PstJenisPajak.FLD_OID_JENIS]+"="+jnsPajak+"";
                }
                if(tahun != 0){
                    wrClause +=" AND YEAR("+namabadanas+"."+PstNamaBadan.fieldNames[PstNamaBadan.FLD_CREATE_DATA]+")='"+tahun+"'";
                }
                if(schkabupaten !=0){
                    wrClause +=" AND "+namabadanas+"."+PstNamaBadan.fieldNames[PstNamaBadan.FLD_KABUPATEN]+"="+schkabupaten+"";
                }
                if(schkecamatan != 0){
                    wrClause +=" AND "+namabadanas+"."+PstNamaBadan.fieldNames[PstNamaBadan.FLD_KECAMATAN]+"="+schkecamatan+"";
                }
                if(schkelurahan != 0){
                    wrClause +=" AND "+namabadanas+"."+PstNamaBadan.fieldNames[PstNamaBadan.FLD_KELURAHAN]+"="+schkelurahan+"";
                }
                //must
                wrClause += " GROUP BY `"+PstNamaBadan.TBL_NAMABADAN+"`.`"+PstNamaBadan.fieldNames[PstNamaBadan.FLD_BADAN_ID]+"` ";

                Vector dataVector = PstNamaBadan.listPrinWp(0, 0, ""+wrClause, "`"+PstNamaBadan.TBL_NAMABADAN+"`.`"+PstNamaBadan.fieldNames[PstNamaBadan.FLD_KODE_JENIS_WP]+"` DESC");
                if(dataVector.size()>0){
                    for (int i = 0; i < dataVector.size(); i++) {

                        count += 1;
                        HashMap<String,String> dataHash = (HashMap) dataVector.get(i);

                        content.setWidth(100);

                        content.setWidths(contentWith);

                        content.setAlignment(0);

                        content.setBorderWidth(0);

                        content.setCellpadding(0);

                        content.setCellspacing(1);

                        Cell cnt = new Cell(new Chunk(""+count, fontContentSmall));

                        cnt.setVerticalAlignment(Element.ALIGN_MIDDLE);

                        cnt.setHorizontalAlignment(Element.ALIGN_CENTER);

                        content.addCell(cnt);

                        cnt = new Cell(new Chunk(""+dataHash.get("NPWPD"), fontContentSmall));

                        cnt.setVerticalAlignment(Element.ALIGN_MIDDLE);

                        cnt.setHorizontalAlignment(Element.ALIGN_CENTER);

                        content.addCell(cnt);

                        cnt = new Cell(new Chunk(""+dataHash.get("JENISPAJAK"), fontContentSmall));

                        cnt.setVerticalAlignment(Element.ALIGN_MIDDLE);

                        cnt.setHorizontalAlignment(Element.ALIGN_CENTER);

                        content.addCell(cnt);

                        cnt = new Cell(new Chunk(""+dataHash.get("NAMA"), fontContentSmall));
                        cnt.setVerticalAlignment(Element.ALIGN_MIDDLE);

                        cnt.setHorizontalAlignment(Element.ALIGN_CENTER);

                        content.addCell(cnt);

                        cnt = new Cell(new Chunk(""+dataHash.get("NAMA_BADAN"), fontContentSmall));

                        cnt.setVerticalAlignment(Element.ALIGN_MIDDLE);

                        cnt.setHorizontalAlignment(Element.ALIGN_CENTER);

                        content.addCell(cnt);

                        cnt = new Cell(new Chunk(""+dataHash.get("ALAMAT"), fontContentSmall));

                        cnt.setVerticalAlignment(Element.ALIGN_MIDDLE);

                        cnt.setHorizontalAlignment(Element.ALIGN_CENTER);

                        content.addCell(cnt);

                        cnt = new Cell(new Chunk(""+dataHash.get("ALAMAT_USAHA"), fontContentSmall));

                        cnt.setVerticalAlignment(Element.ALIGN_MIDDLE);

                        cnt.setHorizontalAlignment(Element.ALIGN_CENTER);

                        content.addCell(cnt);

    //                    cnt = new Cell(new Chunk(""+dataHash.get("EMAIL"), fontContentSmall));
    //
    //                    cnt.setBackgroundColor(bgColor);
    //
    //                    cnt.setVerticalAlignment(Element.ALIGN_MIDDLE);
    //
    //                    cnt.setHorizontalAlignment(Element.ALIGN_CENTER);
    //
    //                    content.addCell(cnt);
    //
    //                    cnt = new Cell(new Chunk(""+dataHash.get("NOTLP"), fontContentSmall));
    //
    //                    cnt.setBackgroundColor(bgColor);
    //
    //                    cnt.setVerticalAlignment(Element.ALIGN_MIDDLE);
    //
    //                    cnt.setHorizontalAlignment(Element.ALIGN_CENTER);
    //
    //                    content.addCell(cnt);

                        cnt = new Cell(new Chunk(""+dataHash.get("NAMA_KAB"), fontContentSmall));

                        cnt.setVerticalAlignment(Element.ALIGN_MIDDLE);

                        cnt.setHorizontalAlignment(Element.ALIGN_CENTER);

                        content.addCell(cnt);

                        cnt = new Cell(new Chunk(""+dataHash.get("KEC"), fontContentSmall));

                        cnt.setVerticalAlignment(Element.ALIGN_MIDDLE);

                        cnt.setHorizontalAlignment(Element.ALIGN_CENTER);

                        content.addCell(cnt);

                        cnt = new Cell(new Chunk(""+dataHash.get("KEL"), fontContentSmall));

                        cnt.setVerticalAlignment(Element.ALIGN_MIDDLE);

                        cnt.setHorizontalAlignment(Element.ALIGN_CENTER);

                        content.addCell(cnt);

                        cnt = new Cell(new Chunk(""+dataHash.get("BANJAR"), fontContentSmall));

                        cnt.setVerticalAlignment(Element.ALIGN_MIDDLE);

                        cnt.setHorizontalAlignment(Element.ALIGN_CENTER);

                        content.addCell(cnt);

    //                    cnt = new Cell(new Chunk(""+dataHash.get("NO_IJIN"), fontContentSmall));
    //
    //                    cnt.setBackgroundColor(bgColor);
    //
    //                    cnt.setVerticalAlignment(Element.ALIGN_MIDDLE);
    //
    //                    cnt.setHorizontalAlignment(Element.ALIGN_CENTER);
    //
    //                    content.addCell(cnt);

                        cnt = new Cell(new Chunk(""+dataHash.get("JENISUSAHA"), fontContentSmall));

                        cnt.setVerticalAlignment(Element.ALIGN_MIDDLE);

                        cnt.setHorizontalAlignment(Element.ALIGN_CENTER);

                        content.addCell(cnt);

                        cnt = new Cell(new Chunk(""+dataHash.get("TARIF"), fontContentSmall));
                        
                        cnt.setVerticalAlignment(Element.ALIGN_MIDDLE);

                        cnt.setHorizontalAlignment(Element.ALIGN_CENTER);

                        content.addCell(cnt);

                        cnt = new Cell(new Chunk(""+dataHash.get("STATUS"), fontContentSmall));

                        cnt.setVerticalAlignment(Element.ALIGN_MIDDLE);

                        cnt.setHorizontalAlignment(Element.ALIGN_CENTER);

                        content.addCell(cnt);

                        cnt = new Cell(new Chunk(""+dataHash.get("CREATEDATE"), fontContentSmall));

                        cnt.setVerticalAlignment(Element.ALIGN_MIDDLE);

                        cnt.setHorizontalAlignment(Element.ALIGN_CENTER);

                        content.addCell(cnt);

                        cnt = new Cell(new Chunk(""+dataHash.get("TMT"), fontContentSmall));

                        cnt.setVerticalAlignment(Element.ALIGN_MIDDLE);

                        cnt.setHorizontalAlignment(Element.ALIGN_CENTER);

                        content.addCell(cnt);
                    }
                }   
                //}
            //}
            return content;
        } catch (Exception e) {
            System.out.println(e.toString());
        }
        return null;
    }

    public static Table getHeader() throws Exception {

        int contentWith[] = {5,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10};//,10,10};//,10};

        Table content = new Table(16);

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

        cnt = new Cell(new Chunk("NPWPD", fontContentSmall));

        cnt.setBackgroundColor(bgColor);

        cnt.setVerticalAlignment(Element.ALIGN_MIDDLE);

        cnt.setHorizontalAlignment(Element.ALIGN_CENTER);

        content.addCell(cnt);

        cnt = new Cell(new Chunk("PAJAK", fontContentSmall));

        cnt.setBackgroundColor(bgColor);

        cnt.setVerticalAlignment(Element.ALIGN_MIDDLE);

        cnt.setHorizontalAlignment(Element.ALIGN_CENTER);

        content.addCell(cnt);
        
        cnt = new Cell(new Chunk("NAMA", fontContentSmall));

        cnt.setBackgroundColor(bgColor);

        cnt.setVerticalAlignment(Element.ALIGN_MIDDLE);

        cnt.setHorizontalAlignment(Element.ALIGN_CENTER);

        content.addCell(cnt);
        
        cnt = new Cell(new Chunk("NAMA USAHA", fontContentSmall));

        cnt.setBackgroundColor(bgColor);

        cnt.setVerticalAlignment(Element.ALIGN_MIDDLE);

        cnt.setHorizontalAlignment(Element.ALIGN_CENTER);

        content.addCell(cnt);
        
        cnt = new Cell(new Chunk("ALAMAT", fontContentSmall));

        cnt.setBackgroundColor(bgColor);

        cnt.setVerticalAlignment(Element.ALIGN_MIDDLE);

        cnt.setHorizontalAlignment(Element.ALIGN_CENTER);

        content.addCell(cnt);
        
        cnt = new Cell(new Chunk("ALAMAT USAHA", fontContentSmall));

        cnt.setBackgroundColor(bgColor);

        cnt.setVerticalAlignment(Element.ALIGN_MIDDLE);

        cnt.setHorizontalAlignment(Element.ALIGN_CENTER);

        content.addCell(cnt);
        
//        cnt = new Cell(new Chunk("EMAIL", fontContentSmall));
//
//        cnt.setBackgroundColor(bgColor);
//
//        cnt.setVerticalAlignment(Element.ALIGN_MIDDLE);
//
//        cnt.setHorizontalAlignment(Element.ALIGN_CENTER);
//
//        content.addCell(cnt);
//        
//        cnt = new Cell(new Chunk("NO.TELEPOM", fontContentSmall));
//
//        cnt.setBackgroundColor(bgColor);
//
//        cnt.setVerticalAlignment(Element.ALIGN_MIDDLE);
//
//        cnt.setHorizontalAlignment(Element.ALIGN_CENTER);
//
//        content.addCell(cnt);
        
        cnt = new Cell(new Chunk("KABUPATEN", fontContentSmall));

        cnt.setBackgroundColor(bgColor);

        cnt.setVerticalAlignment(Element.ALIGN_MIDDLE);

        cnt.setHorizontalAlignment(Element.ALIGN_CENTER);

        content.addCell(cnt);
        
        cnt = new Cell(new Chunk("KECAMATAN", fontContentSmall));

        cnt.setBackgroundColor(bgColor);

        cnt.setVerticalAlignment(Element.ALIGN_MIDDLE);

        cnt.setHorizontalAlignment(Element.ALIGN_CENTER);

        content.addCell(cnt);
        
        cnt = new Cell(new Chunk("KELURAHAN", fontContentSmall));

        cnt.setBackgroundColor(bgColor);

        cnt.setVerticalAlignment(Element.ALIGN_MIDDLE);

        cnt.setHorizontalAlignment(Element.ALIGN_CENTER);

        content.addCell(cnt);
        
        cnt = new Cell(new Chunk("BANJAR", fontContentSmall));

        cnt.setBackgroundColor(bgColor);

        cnt.setVerticalAlignment(Element.ALIGN_MIDDLE);

        cnt.setHorizontalAlignment(Element.ALIGN_CENTER);

        content.addCell(cnt);
        
//        cnt = new Cell(new Chunk("NO.IJIN", fontContentSmall));
//
//        cnt.setBackgroundColor(bgColor);
//
//        cnt.setVerticalAlignment(Element.ALIGN_MIDDLE);
//
//        cnt.setHorizontalAlignment(Element.ALIGN_CENTER);
//
//        content.addCell(cnt);
        
        cnt = new Cell(new Chunk("JENIS USAHA", fontContentSmall));

        cnt.setBackgroundColor(bgColor);

        cnt.setVerticalAlignment(Element.ALIGN_MIDDLE);

        cnt.setHorizontalAlignment(Element.ALIGN_CENTER);

        content.addCell(cnt);
        
        cnt = new Cell(new Chunk("TARIF", fontContentSmall));

        cnt.setBackgroundColor(bgColor);

        cnt.setVerticalAlignment(Element.ALIGN_MIDDLE);

        cnt.setHorizontalAlignment(Element.ALIGN_CENTER);

        content.addCell(cnt);
        
        cnt = new Cell(new Chunk("STATUS", fontContentSmall));

        cnt.setBackgroundColor(bgColor);

        cnt.setVerticalAlignment(Element.ALIGN_MIDDLE);

        cnt.setHorizontalAlignment(Element.ALIGN_CENTER);

        content.addCell(cnt);
        
        cnt = new Cell(new Chunk("TGL DAFTAR", fontContentSmall));

        cnt.setBackgroundColor(bgColor);

        cnt.setVerticalAlignment(Element.ALIGN_MIDDLE);

        cnt.setHorizontalAlignment(Element.ALIGN_CENTER);

        content.addCell(cnt);
        
        cnt = new Cell(new Chunk("TMT", fontContentSmall));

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
