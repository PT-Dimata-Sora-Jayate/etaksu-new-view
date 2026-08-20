/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.dimata.wpupload.print;

import com.dimata.dtaxintegration.entity.payment.PstPaymentPhr;
import com.dimata.dtaxintegration.entity.payment.PstPaymentPhrforOpenPhr;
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
import com.dimata.wpupload.entity.esptpd.PstReklameSkpdMain;
import com.dimata.wpupload.entity.esptpd.PstViewSudahBayar;
import com.dimata.wpupload.entity.wpnamabadan.PstNamaBadan;
import com.dimata.wpupload.entity.wpnamabadan.PstSubjenisusaha;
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
import java.text.DecimalFormat;
import java.util.HashMap;
import java.util.Vector;

public class phr_report_sudahbayar_pdf extends HttpServlet {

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

        String tglawal = FRMQueryString.requestString(request,"schDateFrom");
        String tglakhir = FRMQueryString.requestString(request,"schDateTo");
        String jenisPajak = FRMQueryString.requestString(request,"schJenisPajak");
        String jenisDokumen = FRMQueryString.requestString(request,"schDocType");
        String abtJenis = FRMQueryString.requestString(request,"schAbtJenis");
        String statusRek = FRMQueryString.requestString(request,"schStatusRek");
        String jenisUsaha = FRMQueryString.requestString(request,"schJenisUsaha");
        String blnBulan = FRMQueryString.requestString(request,"schBulanBln");
        String blnTahun = FRMQueryString.requestString(request,"schTahunBln");
        String tahun = FRMQueryString.requestString(request,"schTahun");
        String typeBayar = FRMQueryString.requestString(request,"schJenisPembayaraan");
        String jthBulan = FRMQueryString.requestString(request,"schJthBulan");
        String jthTahun = FRMQueryString.requestString(request,"schJthTahun");
        
        String typeSearch = FRMQueryString.requestString(request,"typeSearch");
        String randomSearch = FRMQueryString.requestString(request,"randomsearch");
        String baseOn = FRMQueryString.requestString(request,"baseOn");
        
        /*data table payment*/
        Vector listPaymentPhr = new Vector();
        String whereClause = " 1=1 ";
        
        String perHari = "";
        if(!tglawal.equals("0") && !tglakhir.equals("0") && typeSearch.equals("1")){
            if(baseOn.equals("0")){
                perHari += " AND "+PstESPTPD.TBL_ESPTPD+".`TGL_INPUT` BETWEEN MONTH('"+tglawal+"') AND MONTH('"+tglakhir+"') \n"; 
                perHari += " AND "+PstESPTPD.TBL_ESPTPD+".`TGL_INPUT` BETWEEN YEAR('"+tglawal+"') AND YEAR('"+tglakhir+"') "; 
            }else{
                perHari += " AND "+PstESPTPD.TBL_ESPTPD+".`TGL_INPUT` BETWEEN '"+tglawal+"' AND '"+tglakhir+" 23:59:59' ";
            }
        }
        
        if (randomSearch == null){
            whereClause += perHari;               
        }else{
            whereClause +=" AND ("+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"."+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_TGLTRANSAKSI]+" like '%"+randomSearch+"%'";
            whereClause +=" or `"+PstNamaBadan.TBL_NAMABADAN+"`.`"+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NAMA_BADAN]+"` like '%"+randomSearch+"%'";
            whereClause +=" or `"+PstSubjenisusaha.TBL_SUBJENISUSAHA+"`.`"+PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_NAMA]+"` like '%"+randomSearch+"%'";
            whereClause +=" or `"+PstNamaBadan.TBL_NAMABADAN+"`.`"+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NPWPD]+"` like '%"+randomSearch+"%'";
            whereClause +=" or `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_MASA_PAJAK]+"` like '%"+randomSearch+"%'";
            whereClause +=" or `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_TAHUN_PAJAK]+"` like '%"+randomSearch+"%'";
            whereClause +=" or `"+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"`.`"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_POKOK]+"` like '%"+randomSearch+"%'";
            whereClause +=" or `"+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"`.`"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_DENDA]+"` like '%"+randomSearch+"%'";
            whereClause +=" or `"+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"`.`"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_TAGIHAN]+"` like '%"+randomSearch+"%'";
            whereClause +=" or `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_ID_ESPTPD]+"` like '%"+randomSearch+"%'";
            whereClause += ")";
            
            whereClause += perHari; 
        }
        
        if (AppSetting.SQL_VERSION == AppSetting.DBSVR_ORACLE) {
            whereClause = PstPaymentPhr.fieldNames[PstPaymentPhr.FLD_STATUS] + "='0'"
                    + " AND " + PstPaymentPhr.fieldNames[PstPaymentPhr.FLD_TANGGAL]
                    + " BETWEEN TO_DATE ('" + tglawal + "','YYYY-MM-DD HH24:MI:SS')"
                    + " AND TO_DATE ('" + tglakhir + "','YYYY-MM-DD HH24:MI:SS')";
        } else {
            switch (AppSetting.TYPE_APP_BACKOFFICE) {
                case AppSetting.APP_OPEN_PHR:
                    whereClause = PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_STATUSREVERSAL] + "='0'"
                            + " AND " + PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_TGLTRANSAKSI]
                            + " BETWEEN ('" + tglawal + "')"
                            + " AND ('" + tglakhir + "')";
                    break;
                case AppSetting.APP_PHRH:
                    if(!tglawal.equals("0") && !tglakhir.equals("0") && typeSearch.equals("1")){
                        whereClause += " AND "+PstESPTPD.TBL_ESPTPD+".`TGL_INPUT` BETWEEN '"+tglawal+"' AND '"+tglakhir+" 23:59:59' "; 
                    }  
                    break;
                default:
                    whereClause = PstPaymentPhr.fieldNames[PstPaymentPhr.FLD_STATUS] + "='0'"
                            + " AND " + PstPaymentPhr.fieldNames[PstPaymentPhr.FLD_TANGGAL]
                            + " BETWEEN ('" + tglawal + "')"
                            + " AND ('" + tglakhir + "')";
                    break;
            }
        }

        //listPaymentPhr = PstPaymentPhr.list(0, 0, whereClause, "");
        switch (AppSetting.TYPE_APP_BACKOFFICE) {
            case AppSetting.APP_OPEN_PHR:
                listPaymentPhr = PstPaymentPhrforOpenPhr.list2(0, 0, whereClause, "");
                break;
            case AppSetting.APP_PHRH:
                String WeCategory = " "+whereClause;
                WeCategory +=" And "+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_PAJAK]+"="+AppSetting.TYPE_REPORT_PHR;
//                if(jenisPajak != ""){
//                   WeCategory +=" And "+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_PAJAK]+"="+jenisPajak;
//                }
                if(jenisDokumen != ""){
                    WeCategory +=" And "+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_LAPORAN]+"="+jenisDokumen;
                }if(abtJenis != "") {
                   WeCategory += " And "+PstNamaBadan.TBL_NAMABADAN+"."+PstNamaBadan.fieldNames[PstNamaBadan.FLD_ABT_JENIS_ID]+"="+abtJenis;
                }if(statusRek != "" && statusRek.equals("3") && jenisPajak.equals(""+AppSetting.TYPE_REPORT_REKLAME)) {
                   WeCategory += " AND "+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_STATUS]+"="+statusRek+"";
                }else if(statusRek != "" && jenisPajak.equals(""+AppSetting.TYPE_REPORT_REKLAME)){
                    WeCategory += " And "+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_JENIS_PERMOHONAN]+"="+statusRek+"";
                     WeCategory += " AND "+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_STATUS]+"!=3";
                }if(jenisUsaha != ""){
                    WeCategory += " And "+PstNamaBadan.TBL_NAMABADAN+"."+PstNamaBadan.fieldNames[PstNamaBadan.FLD_KODE_JENIS_USAHA]+"="+jenisUsaha;
                }if(blnBulan != "" && blnTahun != "" && typeSearch.equals("2")){
                    if(baseOn.equals("0")){
                        WeCategory += " And ("+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_MASA_PAJAK]+"='"+blnBulan+"'";
                        WeCategory += " And "+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_TAHUN_PAJAK]+"='"+blnTahun+"')"; 
                    }else{
                        WeCategory += " And (MONTH("+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_TGL_INPUT]+") = '"+blnBulan+"'";
                        WeCategory += " And YEAR("+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_TGL_INPUT]+") = '"+blnTahun+"')";
                    }
                }if(tahun != "" && typeSearch.equals("3")){
                    if(baseOn.equals("0")){
                        WeCategory += " And ("+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_TAHUN_PAJAK]+"='"+tahun+"')"; 
                    }else{
                        WeCategory += " And YEAR("+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_TGL_INPUT]+") = '"+tahun+"'";
                    }
                }if(typeBayar != "" ){
                    WeCategory += " And "+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"."+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_TYPE_BAYAR]+"='"+typeBayar+"'";
                }

                WeCategory += " AND `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_STATUS_DOC]+"` <> 2";
                String wrJthTempo = typeSearch+","+jthBulan+","+jthTahun;
                String ordeBy = "`"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_ID_ESPTPD]+"` DESC";
                listPaymentPhr = PstViewSudahBayar.listAllSudahBayar(0, 0,WeCategory,ordeBy,wrJthTempo);
                break;
            default:
                listPaymentPhr = PstPaymentPhr.list(0, 0, whereClause, "");
                break;
        }

        Document document = new Document(PageSize.A4.rotate(), 20, 20, 10, 50);
        document.addTitle("Data PHR Sudah Bayar");

        ByteArrayOutputStream baos = new ByteArrayOutputStream();

        //System.out.println("masuk--0");
        try {

            // step2.2: creating an instance of the writer
            PdfWriter writer = PdfWriter.getInstance(document, baos);

            // step 3.1: adding some metadata to the document
            document.addSubject("This is a subject.");

            document.addSubject("This is a subject two.");

            document.open();

            if(typeSearch.equals("1")){
                document.add(getTitleHarian(tglawal, tglakhir));
            }else if(typeSearch.equals("2")){
                document.add(getTitleBulan(blnBulan, blnTahun));
            }else if(typeSearch.equals("3")){
                document.add(getTitleTahun(tahun));
            }else if(typeSearch.equals("4")){
                document.add(getTitleJthTempo(blnBulan, blnTahun));
            }else{
                document.add(getTitleAll(blnBulan, blnTahun));
            }

            document.add(getContent(writer, document, listPaymentPhr));
            
            //document.add(getfooter());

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

    public static Table getTitleHarian(String startDate, String startEnd) {
        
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

            Cell cnt = new Cell(new Chunk("" + AppSetting.REPORT_INSTANSI, fontHeaderBig));

            cnt.setColspan(4);

            cnt.setBorderColor(new Color(255, 255, 255));

            cnt.setVerticalAlignment(Element.ALIGN_MIDDLE);

            cnt.setHorizontalAlignment(Element.ALIGN_CENTER);

            content.addCell(cnt);

            cnt = new Cell(new Chunk("" + AppSetting.REPORT_DINAS, fontHeaderBig));

            cnt.setColspan(4);

            cnt.setBorderColor(new Color(255, 255, 255));

            cnt.setVerticalAlignment(Element.ALIGN_MIDDLE);

            cnt.setHorizontalAlignment(Element.ALIGN_CENTER);

            content.addCell(cnt);

            cnt = new Cell(new Chunk("" + AppSetting.REPORT_INSTANSI_ALAMAT, fontHeaderBig));

            cnt.setColspan(4);

            cnt.setBorderColor(new Color(255, 255, 255));

            cnt.setVerticalAlignment(Element.ALIGN_MIDDLE);

            cnt.setHorizontalAlignment(Element.ALIGN_CENTER);

            content.addCell(cnt);

            cnt = new Cell(new Chunk("", fontHeaderBig));

            cnt.setColspan(4);

            cnt.setBorderColor(new Color(255, 255, 255));

            cnt.setVerticalAlignment(Element.ALIGN_MIDDLE);

            cnt.setHorizontalAlignment(Element.ALIGN_CENTER);

            content.addCell(cnt);

            //--
            cnt = new Cell(new Chunk("LAPORAN SUDAH BAYAR DETAIL HARIAN PHR ", fontHeaderBig));

            cnt.setColspan(4);

            cnt.setBorderColor(new Color(255, 255, 255));

            cnt.setVerticalAlignment(Element.ALIGN_MIDDLE);

            cnt.setHorizontalAlignment(Element.ALIGN_CENTER);

            content.addCell(cnt);

            cnt = new Cell(new Chunk("TANGGAL " + startDate + " s/d " + startEnd, fontHeader));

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
    
    public static Table getTitleBulan(String startDate, String startEnd) {
        String[] indoMonth = {
	    "JANUARI",
	    "FEBRUARI",
	    "MARET",
	    "APRIL",
	    "MEI",
	    "JUNI",
	    "JULI",
	    "AGUSTUS",
	    "SEPTEMBER",
	    "OKTOBER",
	    "NOVEMBER",
	    "DESEMBER"};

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

            Cell cnt = new Cell(new Chunk("" + AppSetting.REPORT_INSTANSI, fontHeaderBig));

            cnt.setColspan(4);

            cnt.setBorderColor(new Color(255, 255, 255));

            cnt.setVerticalAlignment(Element.ALIGN_MIDDLE);

            cnt.setHorizontalAlignment(Element.ALIGN_CENTER);

            content.addCell(cnt);

            cnt = new Cell(new Chunk("" + AppSetting.REPORT_DINAS, fontHeaderBig));

            cnt.setColspan(4);

            cnt.setBorderColor(new Color(255, 255, 255));

            cnt.setVerticalAlignment(Element.ALIGN_MIDDLE);

            cnt.setHorizontalAlignment(Element.ALIGN_CENTER);

            content.addCell(cnt);

            cnt = new Cell(new Chunk("" + AppSetting.REPORT_INSTANSI_ALAMAT, fontHeaderBig));

            cnt.setColspan(4);

            cnt.setBorderColor(new Color(255, 255, 255));

            cnt.setVerticalAlignment(Element.ALIGN_MIDDLE);

            cnt.setHorizontalAlignment(Element.ALIGN_CENTER);

            content.addCell(cnt);

            cnt = new Cell(new Chunk("", fontHeaderBig));

            cnt.setColspan(4);

            cnt.setBorderColor(new Color(255, 255, 255));

            cnt.setVerticalAlignment(Element.ALIGN_MIDDLE);

            cnt.setHorizontalAlignment(Element.ALIGN_CENTER);

            content.addCell(cnt);

            //--
            cnt = new Cell(new Chunk("LAPORAN SUDAH BAYAR DETAIL BULANAN PHR ", fontHeaderBig));

            cnt.setColspan(4);

            cnt.setBorderColor(new Color(255, 255, 255));

            cnt.setVerticalAlignment(Element.ALIGN_MIDDLE);

            cnt.setHorizontalAlignment(Element.ALIGN_CENTER);

            content.addCell(cnt);

            cnt = new Cell(new Chunk("BULAN " +indoMonth[Integer.valueOf(startDate)-1] + " TAHUN " + startEnd, fontHeader));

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
    
    public static Table getTitleJthTempo(String startDate, String startEnd) {
        String[] indoMonth = {
	    "JANUARI",
	    "FEBRUARI",
	    "MARET",
	    "APRIL",
	    "MEI",
	    "JUNI",
	    "JULI",
	    "AGUSTUS",
	    "SEPTEMBER",
	    "OKTOBER",
	    "NOVEMBER",
	    "DESEMBER"};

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

            Cell cnt = new Cell(new Chunk("" + AppSetting.REPORT_INSTANSI, fontHeaderBig));

            cnt.setColspan(4);

            cnt.setBorderColor(new Color(255, 255, 255));

            cnt.setVerticalAlignment(Element.ALIGN_MIDDLE);

            cnt.setHorizontalAlignment(Element.ALIGN_CENTER);

            content.addCell(cnt);

            cnt = new Cell(new Chunk("" + AppSetting.REPORT_DINAS, fontHeaderBig));

            cnt.setColspan(4);

            cnt.setBorderColor(new Color(255, 255, 255));

            cnt.setVerticalAlignment(Element.ALIGN_MIDDLE);

            cnt.setHorizontalAlignment(Element.ALIGN_CENTER);

            content.addCell(cnt);

            cnt = new Cell(new Chunk("" + AppSetting.REPORT_INSTANSI_ALAMAT, fontHeaderBig));

            cnt.setColspan(4);

            cnt.setBorderColor(new Color(255, 255, 255));

            cnt.setVerticalAlignment(Element.ALIGN_MIDDLE);

            cnt.setHorizontalAlignment(Element.ALIGN_CENTER);

            content.addCell(cnt);

            cnt = new Cell(new Chunk("", fontHeaderBig));

            cnt.setColspan(4);

            cnt.setBorderColor(new Color(255, 255, 255));

            cnt.setVerticalAlignment(Element.ALIGN_MIDDLE);

            cnt.setHorizontalAlignment(Element.ALIGN_CENTER);

            content.addCell(cnt);

            //--
            cnt = new Cell(new Chunk("LAPORAN SUDAH BAYAR DETAIL JATUH TEMPO BULANAN PHR ", fontHeaderBig));

            cnt.setColspan(4);

            cnt.setBorderColor(new Color(255, 255, 255));

            cnt.setVerticalAlignment(Element.ALIGN_MIDDLE);

            cnt.setHorizontalAlignment(Element.ALIGN_CENTER);

            content.addCell(cnt);

            cnt = new Cell(new Chunk("BULAN " +indoMonth[Integer.valueOf(startDate)-1] + " TAHUN " + startEnd, fontHeader));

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
    
    public static Table getTitleAll(String startDate, String startEnd) {
        String[] indoMonth = {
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

            Cell cnt = new Cell(new Chunk("" + AppSetting.REPORT_INSTANSI, fontHeaderBig));

            cnt.setColspan(4);

            cnt.setBorderColor(new Color(255, 255, 255));

            cnt.setVerticalAlignment(Element.ALIGN_MIDDLE);

            cnt.setHorizontalAlignment(Element.ALIGN_CENTER);

            content.addCell(cnt);

            cnt = new Cell(new Chunk("" + AppSetting.REPORT_DINAS, fontHeaderBig));

            cnt.setColspan(4);

            cnt.setBorderColor(new Color(255, 255, 255));

            cnt.setVerticalAlignment(Element.ALIGN_MIDDLE);

            cnt.setHorizontalAlignment(Element.ALIGN_CENTER);

            content.addCell(cnt);

            cnt = new Cell(new Chunk("" + AppSetting.REPORT_INSTANSI_ALAMAT, fontHeaderBig));

            cnt.setColspan(4);

            cnt.setBorderColor(new Color(255, 255, 255));

            cnt.setVerticalAlignment(Element.ALIGN_MIDDLE);

            cnt.setHorizontalAlignment(Element.ALIGN_CENTER);

            content.addCell(cnt);

            cnt = new Cell(new Chunk("", fontHeaderBig));

            cnt.setColspan(4);

            cnt.setBorderColor(new Color(255, 255, 255));

            cnt.setVerticalAlignment(Element.ALIGN_MIDDLE);

            cnt.setHorizontalAlignment(Element.ALIGN_CENTER);

            content.addCell(cnt);

            //--
            cnt = new Cell(new Chunk("LAPORAN SUDAH BAYAR PHR ", fontHeaderBig));

            cnt.setColspan(4);

            cnt.setBorderColor(new Color(255, 255, 255));

            cnt.setVerticalAlignment(Element.ALIGN_MIDDLE);

            cnt.setHorizontalAlignment(Element.ALIGN_CENTER);

            content.addCell(cnt);

            cnt = new Cell(new Chunk("BULAN " +indoMonth[Integer.valueOf(startDate)-1] + " TAHUN " + startEnd, fontHeader));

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
    
    public static Table getTitleTahun(String startDate) {
        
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

            Cell cnt = new Cell(new Chunk("" + AppSetting.REPORT_INSTANSI, fontHeaderBig));

            cnt.setColspan(4);

            cnt.setBorderColor(new Color(255, 255, 255));

            cnt.setVerticalAlignment(Element.ALIGN_MIDDLE);

            cnt.setHorizontalAlignment(Element.ALIGN_CENTER);

            content.addCell(cnt);

            cnt = new Cell(new Chunk("" + AppSetting.REPORT_DINAS, fontHeaderBig));

            cnt.setColspan(4);

            cnt.setBorderColor(new Color(255, 255, 255));

            cnt.setVerticalAlignment(Element.ALIGN_MIDDLE);

            cnt.setHorizontalAlignment(Element.ALIGN_CENTER);

            content.addCell(cnt);

            cnt = new Cell(new Chunk("" + AppSetting.REPORT_INSTANSI_ALAMAT, fontHeaderBig));

            cnt.setColspan(4);

            cnt.setBorderColor(new Color(255, 255, 255));

            cnt.setVerticalAlignment(Element.ALIGN_MIDDLE);

            cnt.setHorizontalAlignment(Element.ALIGN_CENTER);

            content.addCell(cnt);

            cnt = new Cell(new Chunk("", fontHeaderBig));

            cnt.setColspan(4);

            cnt.setBorderColor(new Color(255, 255, 255));

            cnt.setVerticalAlignment(Element.ALIGN_MIDDLE);

            cnt.setHorizontalAlignment(Element.ALIGN_CENTER);

            content.addCell(cnt);

            //--
            cnt = new Cell(new Chunk("LAPORAN SUDAH BAYAR DETAIL TAHUNAN ", fontHeaderBig));

            cnt.setColspan(4);

            cnt.setBorderColor(new Color(255, 255, 255));

            cnt.setVerticalAlignment(Element.ALIGN_MIDDLE);

            cnt.setHorizontalAlignment(Element.ALIGN_CENTER);

            content.addCell(cnt);

            cnt = new Cell(new Chunk("TAHUN " + startDate + "", fontHeader));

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

    public static Table getContent(PdfWriter writer, Document document, Vector result) {
        String[] indoMonth = {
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
        
        String pattern = "###,###.##";
        DecimalFormat rupiah = new DecimalFormat(pattern);
        
        try {
            
            Table content = getHeader();

            int adult = 0;

            int child = 0;

            int TotalLOS = 0;

            int count = 0;
            double total = 0.0;
            double pokok = 0.0;
            double denda = 0.0;

            if (result != null && result.size() > 0) {

                for (int i = 0; i < result.size(); i++) {

                    try {
                        HashMap<String,String> data = (HashMap) result.get(i);
                        

                        count = count + 1;

                        String sts = "";

                        Cell cnt = new Cell(new Chunk("" + count, fontContentSmall));//2

                        cnt.setVerticalAlignment(Element.ALIGN_MIDDLE);

                        cnt.setHorizontalAlignment(Element.ALIGN_CENTER);

                        content.addCell(cnt); 
                        
                        cnt = new Cell(new Chunk("" + data.get("TANGGAlBAYAR"), fontContentSmall));//2

                        cnt.setVerticalAlignment(Element.ALIGN_MIDDLE);

                        cnt.setHorizontalAlignment(Element.ALIGN_CENTER);

                        content.addCell(cnt); 
                            
                        cnt = new Cell(new Chunk("" + data.get("KODEESPTPD"), fontContentSmall));//2

                        cnt.setVerticalAlignment(Element.ALIGN_MIDDLE);

                        cnt.setHorizontalAlignment(Element.ALIGN_LEFT);

                        content.addCell(cnt);

                        cnt = new Cell(new Chunk("" + data.get("NAMABADAN"), fontContentSmall));//2

                        cnt.setVerticalAlignment(Element.ALIGN_MIDDLE);

                        cnt.setHorizontalAlignment(Element.ALIGN_LEFT);

                        content.addCell(cnt);
                        
                        cnt = new Cell(new Chunk("" + data.get("JENISUSAHA"), fontContentSmall));//2

                        cnt.setVerticalAlignment(Element.ALIGN_MIDDLE);

                        cnt.setHorizontalAlignment(Element.ALIGN_CENTER);

                        content.addCell(cnt);
                        
                        cnt = new Cell(new Chunk("" + data.get("NPWPD"), fontContentSmall));//2

                        cnt.setVerticalAlignment(Element.ALIGN_MIDDLE);

                        cnt.setHorizontalAlignment(Element.ALIGN_CENTER);

                        content.addCell(cnt);

                        cnt = new Cell(new Chunk("" + indoMonth[Integer.parseInt(data.get("MASAPAJAK"))-1], fontContentSmall));//4

                        cnt.setVerticalAlignment(Element.ALIGN_MIDDLE);

                        cnt.setHorizontalAlignment(Element.ALIGN_CENTER);

                        content.addCell(cnt);

                        cnt = new Cell(new Chunk("" + data.get("TAHUNPAJAK"), fontContentSmall));//5

                        cnt.setVerticalAlignment(Element.ALIGN_MIDDLE);

                        cnt.setHorizontalAlignment(Element.ALIGN_CENTER);

                        content.addCell(cnt);
                        
                        double jmhpajak = Double.valueOf(data.get("JMLHSERVICES")) + Double.valueOf(data.get("JMLHPAJAK"));
                        
                        pokok = pokok + jmhpajak;

                        cnt = new Cell(new Chunk("" + rupiah.format(jmhpajak) , fontContentSmall));//6

                        cnt.setVerticalAlignment(Element.ALIGN_MIDDLE);

                        cnt.setHorizontalAlignment(Element.ALIGN_RIGHT);

                        content.addCell(cnt);

                        cnt = new Cell(new Chunk("" + rupiah.format(Double.valueOf(""+data.get("DENDA"))), fontContentSmall));//7

                        cnt.setVerticalAlignment(Element.ALIGN_MIDDLE);

                        cnt.setHorizontalAlignment(Element.ALIGN_RIGHT);

                        content.addCell(cnt);
                        
                        denda = denda + Double.valueOf(""+data.get("DENDA"));

                        cnt = new Cell(new Chunk("" + rupiah.format(Double.valueOf(""+data.get("JUMLAHBAYAR"))), fontContentSmall)); //8
                        
                        total = total + Double.valueOf(""+data.get("JUMLAHBAYAR"));

                        cnt.setVerticalAlignment(Element.ALIGN_MIDDLE);

                        cnt.setHorizontalAlignment(Element.ALIGN_RIGHT);

                        content.addCell(cnt);
                        
                        String keterangan = "";
                        if(!String.valueOf(data.get("KETERANGAN")).equals("null")){
                            keterangan = String.valueOf(data.get("KETERANGAN"));
                        }
                        
                        cnt = new Cell(new Chunk("" + keterangan, fontContentSmall)); //8

                        cnt.setVerticalAlignment(Element.ALIGN_MIDDLE);

                        cnt.setHorizontalAlignment(Element.ALIGN_LEFT);

                        content.addCell(cnt);

//                        cnt = new Cell(new Chunk("" + paymentPhr.getStatus(), fontContentSmall)); //9
//
//                        cnt.setVerticalAlignment(Element.ALIGN_MIDDLE);
//
//                        cnt.setHorizontalAlignment(Element.ALIGN_CENTER);
//
//                        content.addCell(cnt);

                    } catch (Exception exc1) {
                        System.out.println(exc1);
                    }
                }

                //-------------
//                Cell cnt = new Cell(new Chunk("TOTAL                :         Rp. " + FRMHandler.userFormatStringDecimal(total) + " ", fontHeader));
//
//                cnt.setColspan(9);
//
//                cnt.setBackgroundColor(bgColor);
//
//                cnt.setVerticalAlignment(Element.ALIGN_MIDDLE);
//
//                cnt.setHorizontalAlignment(Element.ALIGN_LEFT);
//
//                content.addCell(cnt);
                Cell cnt = new Cell(new Chunk("", fontContentSmall));//1

                cnt.setVerticalAlignment(Element.ALIGN_MIDDLE);

                cnt.setHorizontalAlignment(Element.ALIGN_CENTER);

                content.addCell(cnt);
                
                cnt = new Cell(new Chunk("", fontContentSmall));//1

                cnt.setVerticalAlignment(Element.ALIGN_MIDDLE);

                cnt.setHorizontalAlignment(Element.ALIGN_CENTER);

                content.addCell(cnt);

                String sts = "";

                cnt = new Cell(new Chunk("", fontContentSmall));//2

                cnt.setVerticalAlignment(Element.ALIGN_MIDDLE);

                cnt.setHorizontalAlignment(Element.ALIGN_LEFT);

                content.addCell(cnt);
                
                cnt = new Cell(new Chunk("", fontContentSmall));//2

                cnt.setVerticalAlignment(Element.ALIGN_MIDDLE);

                cnt.setHorizontalAlignment(Element.ALIGN_LEFT);

                content.addCell(cnt);
                
                cnt = new Cell(new Chunk("", fontContentSmall));//2

                cnt.setVerticalAlignment(Element.ALIGN_MIDDLE);

                cnt.setHorizontalAlignment(Element.ALIGN_LEFT);

                content.addCell(cnt);
                
                cnt = new Cell(new Chunk("", fontContentSmall));//2

                cnt.setVerticalAlignment(Element.ALIGN_MIDDLE);

                cnt.setHorizontalAlignment(Element.ALIGN_LEFT);

                content.addCell(cnt);
                

                cnt = new Cell(new Chunk("", fontContentSmall));//3

                cnt.setVerticalAlignment(Element.ALIGN_MIDDLE);

                cnt.setHorizontalAlignment(Element.ALIGN_LEFT);

                content.addCell(cnt);

                cnt = new Cell(new Chunk("TOTAL", fontContentSmall));//4

                cnt.setVerticalAlignment(Element.ALIGN_MIDDLE);

                cnt.setHorizontalAlignment(Element.ALIGN_LEFT);

                content.addCell(cnt);

                cnt = new Cell(new Chunk("" + rupiah.format(pokok), fontContentSmall));//5

                cnt.setVerticalAlignment(Element.ALIGN_MIDDLE);

                cnt.setHorizontalAlignment(Element.ALIGN_RIGHT);

                content.addCell(cnt);

                cnt = new Cell(new Chunk("" +rupiah.format(denda), fontContentSmall));//7

                cnt.setVerticalAlignment(Element.ALIGN_MIDDLE);

                cnt.setHorizontalAlignment(Element.ALIGN_RIGHT);

                content.addCell(cnt);
                
                cnt = new Cell(new Chunk("" + rupiah.format(total), fontContentSmall)); //8

                cnt.setVerticalAlignment(Element.ALIGN_MIDDLE);

                cnt.setHorizontalAlignment(Element.ALIGN_RIGHT);
                
                content.addCell(cnt);
                
                cnt = new Cell(new Chunk("", fontContentSmall));//3

                cnt.setVerticalAlignment(Element.ALIGN_MIDDLE);

                cnt.setHorizontalAlignment(Element.ALIGN_LEFT);

                content.addCell(cnt);


//                cnt = new Cell(new Chunk("", fontContentSmall)); //9
//
//                cnt.setVerticalAlignment(Element.ALIGN_MIDDLE);
//
//                cnt.setHorizontalAlignment(Element.ALIGN_CENTER);
//
//                content.addCell(cnt);

            }

            return content;

        } catch (Exception e) {

            System.out.println(e.toString());

        }

        return null;

    }

    public static Table getHeader() throws Exception {

        int contentWith[] = {2, 10, 8, 15, 15, 8, 4, 4, 10, 10,10,10};

        Table content = new Table(12);

        content.setWidth(100);

        content.setWidths(contentWith);

        content.setAlignment(0);

        content.setBorderWidth(0);

        content.setCellpadding(0);

        content.setCellspacing(1);

//        Cell cnt = new Cell(new Chunk("NO", fontContentSmall));
//
//        cnt.setBackgroundColor(bgColor);
//
//        cnt.setVerticalAlignment(Element.ALIGN_MIDDLE);
//
//        cnt.setHorizontalAlignment(Element.ALIGN_CENTER);
//
//        content.addCell(cnt);

//        cnt = new Cell(new Chunk("SSPD", fontContentSmall));
//
//        cnt.setBackgroundColor(bgColor);
//
//        cnt.setVerticalAlignment(Element.ALIGN_MIDDLE);
//
//        cnt.setHorizontalAlignment(Element.ALIGN_CENTER);
//
//        content.addCell(cnt);

        Cell cnt = new Cell(new Chunk("NO", fontContentSmall));

        cnt.setBackgroundColor(bgColor);

        cnt.setVerticalAlignment(Element.ALIGN_MIDDLE);

        cnt.setHorizontalAlignment(Element.ALIGN_CENTER);

        content.addCell(cnt);
        
        cnt = new Cell(new Chunk("TANGGAL BAYAR", fontContentSmall));

        cnt.setBackgroundColor(bgColor);

        cnt.setVerticalAlignment(Element.ALIGN_MIDDLE);

        cnt.setHorizontalAlignment(Element.ALIGN_CENTER);

        content.addCell(cnt);
        
        cnt = new Cell(new Chunk("NO TAGIHAN", fontContentSmall));

        cnt.setBackgroundColor(bgColor);

        cnt.setVerticalAlignment(Element.ALIGN_MIDDLE);

        cnt.setHorizontalAlignment(Element.ALIGN_CENTER);

        content.addCell(cnt);
        
        cnt = new Cell(new Chunk("NAMA WP", fontContentSmall));

        cnt.setBackgroundColor(bgColor);

        cnt.setVerticalAlignment(Element.ALIGN_MIDDLE);

        cnt.setHorizontalAlignment(Element.ALIGN_CENTER);

        content.addCell(cnt);
        
        cnt = new Cell(new Chunk("JENIS USAHA", fontContentSmall));

        cnt.setBackgroundColor(bgColor);

        cnt.setVerticalAlignment(Element.ALIGN_MIDDLE);

        cnt.setHorizontalAlignment(Element.ALIGN_CENTER);

        content.addCell(cnt);
        
        cnt = new Cell(new Chunk("NPWPD", fontContentSmall));

        cnt.setBackgroundColor(bgColor);

        cnt.setVerticalAlignment(Element.ALIGN_MIDDLE);

        cnt.setHorizontalAlignment(Element.ALIGN_CENTER);

        content.addCell(cnt);

        cnt = new Cell(new Chunk("BULAN", fontContentSmall));

        cnt.setBackgroundColor(bgColor);

        cnt.setVerticalAlignment(Element.ALIGN_MIDDLE);

        cnt.setHorizontalAlignment(Element.ALIGN_CENTER);

        content.addCell(cnt);

        cnt = new Cell(new Chunk("TAHUN", fontContentSmall));

        cnt.setBackgroundColor(bgColor);

        cnt.setVerticalAlignment(Element.ALIGN_MIDDLE);

        cnt.setHorizontalAlignment(Element.ALIGN_CENTER);

        content.addCell(cnt);

        cnt = new Cell(new Chunk("POKOK", fontContentSmall));

        cnt.setBackgroundColor(bgColor);

        cnt.setVerticalAlignment(Element.ALIGN_MIDDLE);

        cnt.setHorizontalAlignment(Element.ALIGN_CENTER);

        content.addCell(cnt);

        cnt = new Cell(new Chunk("DENDA", fontContentSmall));

        cnt.setBackgroundColor(bgColor);

        cnt.setVerticalAlignment(Element.ALIGN_MIDDLE);

        cnt.setHorizontalAlignment(Element.ALIGN_CENTER);

        content.addCell(cnt);
        
        cnt = new Cell(new Chunk("TOTAL BAYAR", fontContentSmall));

        cnt.setBackgroundColor(bgColor);

        cnt.setVerticalAlignment(Element.ALIGN_MIDDLE);

        cnt.setHorizontalAlignment(Element.ALIGN_CENTER);

        content.addCell(cnt);
        
        cnt = new Cell(new Chunk("KET", fontContentSmall));

        cnt.setBackgroundColor(bgColor);

        cnt.setVerticalAlignment(Element.ALIGN_MIDDLE);

        cnt.setHorizontalAlignment(Element.ALIGN_CENTER);

        content.addCell(cnt);

        return content;

    }
    
    public static Table getfooter() {

        /* start creating content */
        try {

            int contentWith[] = {60, 20};

            Table content = new Table(2);

            content.setWidth(100);

            content.setWidths(contentWith);

            content.setAlignment(0);

            content.setBorderWidth(0);

            content.setCellpadding(0);

            content.setCellspacing(1);

            Cell cnt = new Cell(new Chunk("", fontContentSmall));//3
            
            cnt.setBorderColor(new Color(255, 255, 255));

            cnt.setVerticalAlignment(Element.ALIGN_MIDDLE);

            cnt.setHorizontalAlignment(Element.ALIGN_LEFT);

            content.addCell(cnt);

            cnt = new Cell(new Chunk("Bangli  :", fontContentSmall));//3
            
            cnt.setBorderColor(new Color(255, 255, 255));

            cnt.setVerticalAlignment(Element.ALIGN_MIDDLE);

            cnt.setHorizontalAlignment(Element.ALIGN_LEFT);

            content.addCell(cnt);
            
            cnt = new Cell(new Chunk("", fontContentSmall));//3
            
            cnt.setBorderColor(new Color(255, 255, 255));

            cnt.setVerticalAlignment(Element.ALIGN_MIDDLE);

            cnt.setHorizontalAlignment(Element.ALIGN_LEFT);

            content.addCell(cnt);

            cnt = new Cell(new Chunk("Bangli  :", fontContentSmall));//3
            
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
