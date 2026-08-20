/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.dimata.wpupload.print;

import com.dimata.webclient.AppSetting;
import com.dimata.wpupload.entity.esptpd.PstReklameSkpdMain;
import com.dimata.wpupload.entity.wpnamabadan.NamaBadan;
import com.dimata.wpupload.entity.wpnamabadan.PstNamaBadan;
import com.lowagie.text.Cell;
import com.lowagie.text.Chunk;
import com.lowagie.text.Document;
import com.lowagie.text.Element;
import com.lowagie.text.Font;
import com.lowagie.text.PageSize;
import com.lowagie.text.Table;
import com.lowagie.text.pdf.PdfWriter;
import java.awt.Color;
import java.awt.Rectangle;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.Vector;
import javax.servlet.ServletException;
import javax.servlet.ServletOutputStream;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 *
 * @author Asus
 */
public class printSemuaDataKepemillikan extends HttpServlet {
    
    public static final Color bgColor = new Color(220, 220, 220);
    public static final Color border = new Color(0x00, 0x00, 0x00);
    
    public static final Font fontHeaderBig = new Font(Font.TIMES_NEW_ROMAN, 10, Font.NORMAL, border);
    public static final Font fontHeader = new Font(Font.TIMES_NEW_ROMAN, 9, Font.NORMAL, border);

    /**
     * Processes requests for both HTTP <code>GET</code> and <code>POST</code>
     * methods.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        Document document = new Document(PageSize.A4.rotate(), 20, 20, 10, 50);
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        
        try {

            PdfWriter writer = PdfWriter.getInstance(document, baos);
            document.addTitle("Data Kepemilikan Reklame");

            document.open();
            document.add(getTitleHeader());
            document.add(getTitleHeaderLv2());
            document.add(getRincian());

        } catch (Throwable de) {
            System.err.println(de.getMessage());
            de.printStackTrace();
        }
        document.close();
        
        response.setContentType("application/pdf");
        response.setContentLength(baos.size());
        ServletOutputStream out = response.getOutputStream();
        baos.writeTo(out);
        out.flush();
        
    }
    
    public static Table getTitleHeader() {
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
        } catch (Throwable e) {
            System.out.println(e.toString());
        }
        return null;
    }
    
    public static Table getTitleHeaderLv2() {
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

            Cell cnt = new Cell(new Chunk("DATA KEPEMILIKAN MEDIA REKLAME", fontHeaderBig));
            cnt.setColspan(4);
            cnt.setBorderColor(new Color(255, 255, 255));
            cnt.setVerticalAlignment(Element.ALIGN_MIDDLE);
            cnt.setHorizontalAlignment(Element.ALIGN_CENTER);
            content.addCell(cnt);
            
            cnt = new Cell(new Chunk("DI WILAYAH KABUPATEN TABANAN", fontHeaderBig));
            cnt.setColspan(4);
            cnt.setBorderColor(new Color(255, 255, 255));
            cnt.setVerticalAlignment(Element.ALIGN_MIDDLE);
            cnt.setHorizontalAlignment(Element.ALIGN_CENTER);
            content.addCell(cnt);
            
            return content;
        } catch (Throwable e) {
            System.out.println(e.toString());
        }
        return null;
    }
    
    public static Table getRincian() {
        /* start creating content */
        try {

            Table content = getHeaderRincian();
            
            String wrClause = " `PARENT_ID` <> 0 AND `KODE_JENIS_WP` = 4 ";
            String order = " `NPWPD` ASC";
            Vector listWp = PstNamaBadan.list(0, 0, wrClause, order);
            int no = 1;
            
            for (int i = 0; i < 1; i++) {
                NamaBadan namaBadan = (NamaBadan)listWp.get(4);
            
                int jmlhRek = PstReklameSkpdMain.countReklame(namaBadan.getOID());
                
                int main = 1;
                String whereKec = " main.`BADAN_ID` = "+namaBadan.getOID();
                String orderKec = " GROUP BY detail.`ID_KEC`";
                Vector dataKec = PstReklameSkpdMain.getDataKepemilikan(whereKec, orderKec, namaBadan.getOID());
                
                int colspan = dataKec.size() + jmlhRek;
                
                Cell cnt = new Cell(new Chunk(""+no, fontHeaderBig));
                cnt.setRowspan(colspan);
                cnt.setVerticalAlignment(Element.ALIGN_MIDDLE);
                cnt.setHorizontalAlignment(Element.ALIGN_CENTER);
                content.addCell(cnt);

                cnt = new Cell(new Chunk(""+dataNamaBadan(namaBadan), fontHeaderBig));
                cnt.setRowspan(colspan);
                cnt.setVerticalAlignment(Element.ALIGN_MIDDLE);
                cnt.setHorizontalAlignment(Element.ALIGN_LEFT);
                content.addCell(cnt);

                cnt = new Cell(new Chunk(""+jmlhRek, fontHeaderBig));
                cnt.setRowspan(colspan);
                cnt.setVerticalAlignment(Element.ALIGN_MIDDLE);
                cnt.setHorizontalAlignment(Element.ALIGN_CENTER);
                content.addCell(cnt);

                for (int j = 0; j < dataKec.size(); j++) {
                    HashMap<String,String> dataParent = (HashMap) dataKec.get(j);
                    
                    cnt = new Cell(new Chunk(main+". "+dataParent.get("NMKEC"), fontHeaderBig));
                    cnt.setBackgroundColor(bgColor);
                    cnt.setColspan(3);
                    cnt.setVerticalAlignment(Element.ALIGN_MIDDLE);
                    cnt.setHorizontalAlignment(Element.ALIGN_LEFT);
                    content.addCell(cnt);
                    
                    int detail = 1;
                    String whereChild = " main.`BADAN_ID` = "+namaBadan.getOID()+" AND detail.`ID_KEC` = "+dataParent.get("IDKEC");
                    String orderChild = " GROUP BY main.`NOMER_PAJAK`";
                    Vector dataWilayahChild = PstReklameSkpdMain.getDataKepemilikan(whereChild, orderChild, namaBadan.getOID());
                    for (int b = 0; b < dataWilayahChild.size(); b++) {
                        HashMap<String,String> dataChild = (HashMap) dataWilayahChild.get(b);
                        
                        cnt = new Cell(new Chunk(main+"."+detail+". "+dataChild.get("LOKASI"), fontHeaderBig));
                        cnt.setVerticalAlignment(Element.ALIGN_LEFT);
                        cnt.setHorizontalAlignment(Element.ALIGN_LEFT);
                        content.addCell(cnt);

                        String ukuran = dataChild.get("PANJANG")+"x"+dataChild.get("LEBAR")+"x"+dataChild.get("SISI")+"x"+dataChild.get("JUMLAH");
                        cnt = new Cell(new Chunk(""+ukuran, fontHeaderBig));
                        cnt.setVerticalAlignment(Element.ALIGN_MIDDLE);
                        cnt.setHorizontalAlignment(Element.ALIGN_CENTER);
                        content.addCell(cnt);

                        cnt = new Cell(new Chunk("-", fontHeaderBig));
                        cnt.setVerticalAlignment(Element.ALIGN_MIDDLE);
                        cnt.setHorizontalAlignment(Element.ALIGN_CENTER);
                        content.addCell(cnt);
                        
                        detail++;
                    }
                    main++;
                }
                
                no++;
            }
            
            return content;
        } catch (Throwable e) {
            System.out.println(e.toString());
        }
        return null;
    }
    
    public static String dataNamaBadan(NamaBadan namaBadan){
        String data = "";
        data += "Nama Usaha     : "+namaBadan.getNbNamaBadan()+"\n";
        data += "NIK                   : -"+"\n";
        data += "NPWPD            : "+namaBadan.getNbNPWPD()+"\n";
        data += "Alamat              : "+namaBadan.getNbAlamatUsaha()+"\n";
        data += "No Hp/Hp         : "+namaBadan.getnNoTelepon()+"";
        return data;
    }
    
    public static Table getHeaderRincian() {
        /* start creating content */ 
        try {
            int contentWith[] = {3, 25, 10, 20, 10, 10};

            Table content = new Table(6);

            content.setWidth(100);
            content.setWidths(contentWith);
            content.setAlignment(0);
            content.setBorderWidth(0);
            content.setCellpadding(0);
            content.setCellspacing(1);
            
            Cell spasi = new Cell(new Chunk("", fontHeaderBig));
            spasi.setBorderColor(new Color(255, 255, 255));
            spasi.setColspan(6);
            spasi.setVerticalAlignment(Element.ALIGN_MIDDLE);
            spasi.setHorizontalAlignment(Element.ALIGN_CENTER);
            content.addCell(spasi); 

            Cell cnt = new Cell(new Chunk("NO", fontHeaderBig));
            cnt.setVerticalAlignment(Element.ALIGN_MIDDLE);
            cnt.setHorizontalAlignment(Element.ALIGN_CENTER);
            content.addCell(cnt);
            
            cnt = new Cell(new Chunk("NAMA WP", fontHeaderBig));
            cnt.setVerticalAlignment(Element.ALIGN_MIDDLE);
            cnt.setHorizontalAlignment(Element.ALIGN_CENTER);
            content.addCell(cnt);
            
            cnt = new Cell(new Chunk("JUMLAH MEDIA", fontHeaderBig));
            cnt.setVerticalAlignment(Element.ALIGN_MIDDLE);
            cnt.setHorizontalAlignment(Element.ALIGN_CENTER);
            content.addCell(cnt);
            
            cnt = new Cell(new Chunk("LOKASI", fontHeaderBig));
            cnt.setVerticalAlignment(Element.ALIGN_MIDDLE);
            cnt.setHorizontalAlignment(Element.ALIGN_CENTER);
            content.addCell(cnt);
            
            cnt = new Cell(new Chunk("UKURAN", fontHeaderBig));
            cnt.setVerticalAlignment(Element.ALIGN_MIDDLE);
            cnt.setHorizontalAlignment(Element.ALIGN_CENTER);
            content.addCell(cnt);
            
            cnt = new Cell(new Chunk("KET", fontHeaderBig));
            cnt.setVerticalAlignment(Element.ALIGN_MIDDLE);
            cnt.setHorizontalAlignment(Element.ALIGN_CENTER);
            content.addCell(cnt);
            
            return content;
        } catch (Throwable e) {
            System.out.println(e.toString());
        }
        return null;
    }

    // <editor-fold defaultstate="collapsed" desc="HttpServlet methods. Click on the + sign on the left to edit the code.">
    /**
     * Handles the HTTP <code>GET</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    /**
     * Handles the HTTP <code>POST</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    /**
     * Returns a short description of the servlet.
     *
     * @return a String containing servlet description
     */
    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}
