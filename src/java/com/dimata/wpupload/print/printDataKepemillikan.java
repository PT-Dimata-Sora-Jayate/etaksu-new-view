/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.dimata.wpupload.print;

import com.dimata.qdep.form.FRMQueryString;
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
public class printDataKepemillikan extends HttpServlet {
    // setting the color values
    public static final Color border = new Color(0x00, 0x00, 0x00);
    public static final Color bgColor = new Color(220, 220, 220);
    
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
        
        
        long idBadan = FRMQueryString.requestLong(request, "idBadan");
        
        Document document = new Document(PageSize.A4, 20, 20, 10, 50);
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        
        try {

            PdfWriter writer = PdfWriter.getInstance(document, baos);
            document.addTitle("Data Kepemilikan Reklame");

            document.open();
            document.add(getTitleHeader());
            document.add(getTitleHeaderLv2());
            document.add(getDataWP(idBadan));
            document.add(getRincian(idBadan));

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
    
    public static Table getDataWP(long oid) {
        /* start creating content */
        try {
            //getdata wp
            NamaBadan namaBadan = PstNamaBadan.fetchExc(oid);
            int jmlhRek = PstReklameSkpdMain.countReklame(oid);
            
            int contentWith[] = {4, 1,20};

            Table content = new Table(3);

            content.setWidth(100);
            content.setWidths(contentWith);
            content.setAlignment(0);
            content.setBorderWidth(0);
            content.setCellpadding(0);
            content.setCellspacing(1);
            
            Cell spasi = new Cell(new Chunk("", fontHeaderBig));
            spasi.setColspan(3);
            spasi.setBorderColor(new Color(255, 255, 255));
            spasi.setVerticalAlignment(Element.ALIGN_MIDDLE);
            spasi.setHorizontalAlignment(Element.ALIGN_CENTER); 
            content.addCell(spasi);

            Cell nama = new Cell(new Chunk("Nama", fontHeaderBig));
            nama.setBorderColor(new Color(255, 255, 255));
            nama.setVerticalAlignment(Element.ALIGN_MIDDLE);
            nama.setHorizontalAlignment(Element.ALIGN_LEFT);
            content.addCell(nama);
            
            nama = new Cell(new Chunk(":", fontHeaderBig));
            nama.setBorderColor(new Color(255, 255, 255));
            nama.setVerticalAlignment(Element.ALIGN_MIDDLE);
            nama.setHorizontalAlignment(Element.ALIGN_CENTER);
            content.addCell(nama);
            
            nama = new Cell(new Chunk(""+namaBadan.getNbNamaBadan(), fontHeaderBig));
            nama.setBorderColor(new Color(255, 255, 255));
            nama.setVerticalAlignment(Element.ALIGN_MIDDLE);
            nama.setHorizontalAlignment(Element.ALIGN_LEFT);
            content.addCell(nama);
            
            Cell nik = new Cell(new Chunk("NIK", fontHeaderBig));
            nik.setBorderColor(new Color(255, 255, 255));
            nik.setVerticalAlignment(Element.ALIGN_MIDDLE);
            nik.setHorizontalAlignment(Element.ALIGN_LEFT);
            content.addCell(nik);
            
            nik = new Cell(new Chunk(":", fontHeaderBig));
            nik.setBorderColor(new Color(255, 255, 255));
            nik.setVerticalAlignment(Element.ALIGN_MIDDLE);
            nik.setHorizontalAlignment(Element.ALIGN_CENTER);
            content.addCell(nik);
            
            nik = new Cell(new Chunk("-", fontHeaderBig));
            nik.setBorderColor(new Color(255, 255, 255));
            nik.setVerticalAlignment(Element.ALIGN_MIDDLE);
            nik.setHorizontalAlignment(Element.ALIGN_LEFT);
            content.addCell(nik);
            
            Cell npwpd = new Cell(new Chunk("NPWPD", fontHeaderBig));
            npwpd.setBorderColor(new Color(255, 255, 255));
            npwpd.setVerticalAlignment(Element.ALIGN_MIDDLE);
            npwpd.setHorizontalAlignment(Element.ALIGN_LEFT);
            content.addCell(npwpd);
            
            npwpd = new Cell(new Chunk(":", fontHeaderBig));
            npwpd.setBorderColor(new Color(255, 255, 255));
            npwpd.setVerticalAlignment(Element.ALIGN_MIDDLE);
            npwpd.setHorizontalAlignment(Element.ALIGN_CENTER);
            content.addCell(npwpd);
            
            npwpd = new Cell(new Chunk(""+namaBadan.getNbNPWPD(), fontHeaderBig));
            npwpd.setBorderColor(new Color(255, 255, 255));
            npwpd.setVerticalAlignment(Element.ALIGN_MIDDLE);
            npwpd.setHorizontalAlignment(Element.ALIGN_LEFT);
            content.addCell(npwpd);
            
            Cell alamat = new Cell(new Chunk("Alamat", fontHeaderBig));
            alamat.setBorderColor(new Color(255, 255, 255));
            alamat.setVerticalAlignment(Element.ALIGN_MIDDLE);
            alamat.setHorizontalAlignment(Element.ALIGN_LEFT);
            content.addCell(alamat);
            
            alamat = new Cell(new Chunk(":", fontHeaderBig));
            alamat.setBorderColor(new Color(255, 255, 255));
            alamat.setVerticalAlignment(Element.ALIGN_MIDDLE);
            alamat.setHorizontalAlignment(Element.ALIGN_CENTER);
            content.addCell(alamat);
            
            alamat = new Cell(new Chunk(""+namaBadan.getNbAlamatUsaha(), fontHeaderBig));
            alamat.setBorderColor(new Color(255, 255, 255));
            alamat.setVerticalAlignment(Element.ALIGN_MIDDLE);
            alamat.setHorizontalAlignment(Element.ALIGN_LEFT);
            content.addCell(alamat);
            
            Cell nohp = new Cell(new Chunk("NO. Hp/Wa", fontHeaderBig));
            nohp.setBorderColor(new Color(255, 255, 255));
            nohp.setVerticalAlignment(Element.ALIGN_MIDDLE);
            nohp.setHorizontalAlignment(Element.ALIGN_LEFT);
            content.addCell(nohp);
            
            nohp = new Cell(new Chunk(":", fontHeaderBig));
            nohp.setBorderColor(new Color(255, 255, 255));
            nohp.setVerticalAlignment(Element.ALIGN_MIDDLE);
            nohp.setHorizontalAlignment(Element.ALIGN_CENTER);
            content.addCell(nohp);
            
            nohp = new Cell(new Chunk(""+namaBadan.getnNoTelepon(), fontHeaderBig));
            nohp.setBorderColor(new Color(255, 255, 255));
            nohp.setVerticalAlignment(Element.ALIGN_MIDDLE);
            nohp.setHorizontalAlignment(Element.ALIGN_LEFT);
            content.addCell(nohp);
            
            Cell jmlhrek = new Cell(new Chunk("Jumlah Media Yang Di Miliki  :   "+jmlhRek, fontHeaderBig));
            jmlhrek.setBorderColor(new Color(255, 255, 255));
            jmlhrek.setColspan(3);
            jmlhrek.setVerticalAlignment(Element.ALIGN_MIDDLE);
            jmlhrek.setHorizontalAlignment(Element.ALIGN_LEFT);
            content.addCell(jmlhrek);
            
            
            return content;
        } catch (Throwable e) {
            System.out.println(e.toString());
        }
        return null;
    }
    
    public static Table getHeaderRincian() {
        /* start creating content */
        try {
            int contentWith[] = {3, 30, 10, 20};

            Table content = new Table(4);

            content.setWidth(100);
            content.setWidths(contentWith);
            content.setAlignment(0);
            content.setBorderWidth(0);
            content.setCellpadding(0);
            content.setCellspacing(1);
            
            Cell spasi = new Cell(new Chunk("", fontHeaderBig));
            spasi.setColspan(4);
            spasi.setBorderColor(new Color(255, 255, 255));
            spasi.setColspan(4);
            spasi.setVerticalAlignment(Element.ALIGN_MIDDLE);
            spasi.setHorizontalAlignment(Element.ALIGN_CENTER);
            content.addCell(spasi);
            
            Cell title = new Cell(new Chunk("RINCIAN", fontHeaderBig));
            title.setBorderColor(new Color(255, 255, 255));
            title.setColspan(4);
            title.setVerticalAlignment(Element.ALIGN_MIDDLE);
            title.setHorizontalAlignment(Element.ALIGN_CENTER);
            content.addCell(title);

            Cell cnt = new Cell(new Chunk("NO", fontHeaderBig));
            cnt.setVerticalAlignment(Element.ALIGN_MIDDLE);
            cnt.setHorizontalAlignment(Element.ALIGN_CENTER);
            content.addCell(cnt);
            
            cnt = new Cell(new Chunk("LOKASI", fontHeaderBig));
            cnt.setVerticalAlignment(Element.ALIGN_MIDDLE);
            cnt.setHorizontalAlignment(Element.ALIGN_CENTER);
            content.addCell(cnt);
            
            cnt = new Cell(new Chunk("UKURAN MEDIA", fontHeaderBig));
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
    
    public static Table getRincian(long oid) {
        /* start creating content */
        try {

            Table content = getHeaderRincian();
            
            int main = 1;
            String where = " main.`BADAN_ID` = "+oid;
            String order= " GROUP BY detail.`ID_KEC`";
            Vector dataWilayah = PstReklameSkpdMain.getDataKepemilikan(where, order, oid);
                
            for (int a = 0; a < dataWilayah.size(); a++) {
                HashMap<String,String> dataParent = (HashMap) dataWilayah.get(a);
                
                Cell cnt = new Cell(new Chunk(""+main, fontHeaderBig));

                cnt.setBackgroundColor(bgColor);
                cnt.setVerticalAlignment(Element.ALIGN_MIDDLE);
                cnt.setHorizontalAlignment(Element.ALIGN_LEFT);
                content.addCell(cnt);

                cnt = new Cell(new Chunk(dataParent.get("NMKEC"), fontHeaderBig));

                cnt.setBackgroundColor(bgColor);
                cnt.setColspan(3);
                cnt.setVerticalAlignment(Element.ALIGN_MIDDLE);
                cnt.setHorizontalAlignment(Element.ALIGN_LEFT);
                content.addCell(cnt);
                
                int detail = 1;
                String whereChild = " main.`BADAN_ID` = "+oid+" AND detail.`ID_KEC` = "+dataParent.get("IDKEC");
                String orderChild = " GROUP BY main.`NOMER_PAJAK`";
                Vector dataWilayahChild = PstReklameSkpdMain.getDataKepemilikan(whereChild, orderChild, oid);
                for (int b = 0; b < dataWilayahChild.size(); b++) {
                    HashMap<String,String> dataChild = (HashMap) dataWilayahChild.get(b);
                    
                    String details = main+"."+detail;
                    
                    Cell detailCel = new Cell(new Chunk(details, fontHeaderBig));
                    detailCel.setVerticalAlignment(Element.ALIGN_MIDDLE);
                    detailCel.setHorizontalAlignment(Element.ALIGN_RIGHT);
                    content.addCell(detailCel);

                    detailCel = new Cell(new Chunk(dataChild.get("LOKASI"), fontHeaderBig));
                    detailCel.setVerticalAlignment(Element.ALIGN_MIDDLE);
                    detailCel.setHorizontalAlignment(Element.ALIGN_LEFT);
                    content.addCell(detailCel);

                    String ukuran = dataChild.get("PANJANG")+"x"+dataChild.get("LEBAR")+"x"+dataChild.get("SISI")+"x"+dataChild.get("JUMLAH");
                    detailCel = new Cell(new Chunk(ukuran, fontHeaderBig));
                    detailCel.setVerticalAlignment(Element.ALIGN_MIDDLE);
                    detailCel.setHorizontalAlignment(Element.ALIGN_CENTER);
                    content.addCell(detailCel);

                    detailCel = new Cell(new Chunk("-", fontHeaderBig));
                    detailCel.setVerticalAlignment(Element.ALIGN_MIDDLE);
                    detailCel.setHorizontalAlignment(Element.ALIGN_CENTER);
                    content.addCell(detailCel);
                    detail++;
                }
                main++;
            }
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
