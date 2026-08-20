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

import com.dimata.dtaxintegration.entity.payment.PaymentPhrforOpenPhr;
import com.dimata.dtaxintegration.entity.payment.PstPaymentPhrforOpenPhr;
import com.dimata.qdep.form.FRMQueryString;
import com.lowagie.text.Element;
import com.lowagie.text.DocumentException;
import com.lowagie.text.Table;
import com.lowagie.text.Chunk;
import com.lowagie.text.PageSize;
import com.lowagie.text.Document;
import com.lowagie.text.Cell;
import com.dimata.util.Formater;
import com.dimata.webclient.AppSetting;
import com.dimata.wpupload.entity.angsuran.PstMappingAngsuran;
import com.dimata.wpupload.entity.esptpd.ESPTPD;
import com.dimata.wpupload.entity.esptpd.PstESPTPD;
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

public class printDataBank  extends HttpServlet {
    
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
        
        String idBadan = FRMQueryString.requestString(request, "idBadan");
        String periode = FRMQueryString.requestString(request, "periode");
        String jenisPajak = FRMQueryString.requestString(request, "jenisPajak");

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
        document.addTitle("Data Bank");

        ByteArrayOutputStream baos = new ByteArrayOutputStream();

        //System.out.println("masuk--0");
        try {

            // step2.2: creating an instance of the writer
            PdfWriter writer = PdfWriter.getInstance(document, baos);

            // step 3.1: adding some metadata to the document
            document.addSubject("This is a subject.");

            document.addSubject("This is a subject two.");

            document.open();

            //System.out.println("masuk--2");
            document.add(getTitleHeader());
            document.add(getHr());
            document.add(getTitle(periode,idBadan,jenisPajak));
            
            if(jenisPajak.equals(""+AppSetting.TYPE_REPORT_ABT)){
                document.add(getContentAbt(writer, document, listPaymentReklame,periode,idBadan,jenisPajak));
            }else{
                document.add(getContent(writer, document, listPaymentReklame,periode,idBadan,jenisPajak));
            }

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
    
    public static Table getHr() {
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
    
    public static Table getContent(PdfWriter writer, Document document, Vector result,String periode,String idBadan,String jenisPajak) {
        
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
        
        try {

            Table content = getHeader();
            
            double jumlahPajak = 0.0;
            double jumlahBayar = 0.0;
            double jumlahSisa = 0.0;

            int count = 0;
            double total = 0.0;

            for (int i = 1; i <= 12; i++) {
                //manage bulan
                String bulan = "";
                if(i<10){
                    bulan = "0"+i;
                }else{
                    bulan = ""+i;
                }
                //get tagihan
                ESPTPD entEsptpd = new ESPTPD();
                String wrTagigan = PstESPTPD.fieldNames[PstESPTPD.FLD_ID_NAMA_BADAN]+"= "+idBadan+""
                        + " AND "+PstESPTPD.fieldNames[PstESPTPD.FLD_MASA_PAJAK]+"='"+bulan+"' "
                        + " AND "+PstESPTPD.fieldNames[PstESPTPD.FLD_STATUS_DOC]+" != 3"
                        + " AND "+PstESPTPD.fieldNames[PstESPTPD.FLD_TAHUN_PAJAK]+"='"+periode+"'";
                Vector dataTagihan = PstESPTPD.list(0, 0, wrTagigan, "");
                if(dataTagihan.size()>0){
                    entEsptpd = (ESPTPD) dataTagihan.get(0);
                }
                //get tagihan sudah bayar
                PaymentPhrforOpenPhr entPaymentPhrforOpenPhr = new PaymentPhrforOpenPhr();
                String wrTagihanSdhBAyar = ""+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_NOID]+"="+entEsptpd.geteOid();
                Vector dataSdhBayar = PstPaymentPhrforOpenPhr.list(0, 0, wrTagihanSdhBAyar, "");
                String tglBayar = "";

                double sisa = entEsptpd.getEHarusBayar();
                double bayar = 0;

                if(dataSdhBayar.size()>0){
                    entPaymentPhrforOpenPhr = (PaymentPhrforOpenPhr) dataSdhBayar.get(0);

                    //cegah tanggal bayar null
                    if(tglBayar.equals("null")){
                        tglBayar = "";
                    }else{
                        tglBayar = ""+entPaymentPhrforOpenPhr.getTglTransaksi();
                    }
                    sisa -= entPaymentPhrforOpenPhr.getTagihan();
                    bayar = entPaymentPhrforOpenPhr.getTagihan();
                }else{
                    String wrAngsuran = ""+PstMappingAngsuran.fieldNames[PstMappingAngsuran.FLD_ID_PARENT]+"="+entEsptpd.geteOid();
                    try {
                        JSONArray list = PstMappingAngsuran.angSdhbayar(0, 0, wrAngsuran, "");
                        if(list.length()>0){
                            for (int j = 0; j < list.length(); j++) {
                                JSONObject data = (JSONObject)  list.get(j);
                                sisa -= Double.valueOf(""+data.getString("JMLHBAYAR"));
                                bayar +=  Double.valueOf(""+data.getString("JMLHBAYAR"));
                                if(j == list.length()-1){
                                    tglBayar +=""+data.getString("TGLBAYAR");
                                }else{
                                    tglBayar +=""+data.getString("TGLBAYAR")+",";
                                }
                            }
                        }
                    } catch (Exception e) {
                    }
                }
                try {
                    count = count + 1;
                    Cell cnt = new Cell(new Chunk("" + (count), fontContentSmall));//1
                    cnt.setVerticalAlignment(Element.ALIGN_MIDDLE);
                    cnt.setHorizontalAlignment(Element.ALIGN_CENTER);
                    content.addCell(cnt);

                    String sts = "";
                    cnt = new Cell(new Chunk(""+indoMonth[i], fontContentSmall));//2
                    cnt.setVerticalAlignment(Element.ALIGN_MIDDLE);
                    cnt.setHorizontalAlignment(Element.ALIGN_LEFT);
                    content.addCell(cnt);

                    String ketLapor = "";
                    if(dataTagihan.size()>0){
                        ketLapor = "SKPD Periode "+indoMonth[i]+" "+periode+"("+entEsptpd.getETglInput()+")";
                    }
                    String ketBayar = "";
                    if(dataSdhBayar.size()>0){
                        ketBayar = ",Pembayaran Periode "+indoMonth[i]+" "+periode+"("+entPaymentPhrforOpenPhr.getTglTransaksi()+")";
                    }

                    cnt = new Cell(new Chunk(""+ketLapor+""+ketBayar, fontContentSmall));//3
                    cnt.setVerticalAlignment(Element.ALIGN_MIDDLE);
                    cnt.setHorizontalAlignment(Element.ALIGN_LEFT);
                    content.addCell(cnt);

                    jumlahPajak+=entEsptpd.getEHarusBayar();
                    cnt = new Cell(new Chunk(""+Formater.formatNumber(entEsptpd.getEHarusBayar(), "#,###"), fontContentSmall));//4
                    cnt.setVerticalAlignment(Element.ALIGN_MIDDLE);
                    cnt.setHorizontalAlignment(Element.ALIGN_RIGHT);
                    content.addCell(cnt);

                    jumlahBayar +=bayar;
                    cnt = new Cell(new Chunk(""+Formater.formatNumber(bayar, "#,###"), fontContentSmall));//5
                    cnt.setVerticalAlignment(Element.ALIGN_MIDDLE);
                    cnt.setHorizontalAlignment(Element.ALIGN_RIGHT);
                    content.addCell(cnt);

                    jumlahSisa +=sisa;
                    cnt = new Cell(new Chunk(""+Formater.formatNumber(sisa, "#,###"), fontContentSmall));//5
                    cnt.setVerticalAlignment(Element.ALIGN_MIDDLE);
                    cnt.setHorizontalAlignment(Element.ALIGN_RIGHT);
                    content.addCell(cnt);

                } catch (Exception exc1) {
                    System.out.println(exc1);
                }
            }
                
            Cell cnt = new Cell(new Chunk("", fontContentSmall));//1

            cnt.setVerticalAlignment(Element.ALIGN_MIDDLE);

            cnt.setHorizontalAlignment(Element.ALIGN_CENTER);

            content.addCell(cnt);

            String sts = "";

            cnt = new Cell(new Chunk("", fontContentSmall));//3

            cnt.setVerticalAlignment(Element.ALIGN_MIDDLE);

            cnt.setHorizontalAlignment(Element.ALIGN_LEFT);

            content.addCell(cnt);

            cnt = new Cell(new Chunk(" TOTAL ", fontContentSmall));//4

            cnt.setVerticalAlignment(Element.ALIGN_MIDDLE);

            cnt.setHorizontalAlignment(Element.ALIGN_LEFT);

            content.addCell(cnt);

            cnt = new Cell(new Chunk("" + Formater.formatNumber(jumlahPajak, "#,###"), fontContentSmall));//5

            cnt.setVerticalAlignment(Element.ALIGN_MIDDLE);

            cnt.setHorizontalAlignment(Element.ALIGN_RIGHT);

            content.addCell(cnt);

            cnt = new Cell(new Chunk("" + Formater.formatNumber(jumlahBayar, "#,###"), fontContentSmall));//5

            cnt.setVerticalAlignment(Element.ALIGN_MIDDLE);

            cnt.setHorizontalAlignment(Element.ALIGN_RIGHT);

            content.addCell(cnt);

            cnt = new Cell(new Chunk("" + Formater.formatNumber(jumlahSisa, "#,###"), fontContentSmall));//5

            cnt.setVerticalAlignment(Element.ALIGN_MIDDLE);

            cnt.setHorizontalAlignment(Element.ALIGN_RIGHT);

            content.addCell(cnt);

            return content;

        } catch (Exception e) {

            System.out.println(e.toString());

        }

        return null;

    }
    
    public static Table getContentAbt(PdfWriter writer, Document document, Vector result,String periode,String idBadan,String jenisPajak) {
        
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
        
        try {

            Table content = getHeaderAbt();
            
            double jumlahPajak = 0.0;
            double jumlahBayar = 0.0;
            double jumlahSisa = 0.0;
            double jumlahVolume = 0.0;

            int count = 0;
            double total = 0.0;
                for (int i = 1; i <= 12; i++) {
                    //manage bulan
                    String bulan = "";
                    if(i<10){
                        bulan = "0"+i;
                    }else{
                        bulan = ""+i;
                    }
                    //get tagihan
                    ESPTPD entEsptpd = new ESPTPD();
                    String wrTagigan = PstESPTPD.fieldNames[PstESPTPD.FLD_ID_NAMA_BADAN]+"= "+idBadan+""
                            + " AND "+PstESPTPD.fieldNames[PstESPTPD.FLD_MASA_PAJAK]+"='"+bulan+"' "
                            + " AND "+PstESPTPD.fieldNames[PstESPTPD.FLD_STATUS_DOC]+" != 3"
                            + " AND "+PstESPTPD.fieldNames[PstESPTPD.FLD_TAHUN_PAJAK]+"='"+periode+"'";
                    Vector dataTagihan = PstESPTPD.list(0, 0, wrTagigan, "");
                    if(dataTagihan.size()>0){
                        entEsptpd = (ESPTPD) dataTagihan.get(0);
                    }

                    //get tagihan sudah bayar
                    PaymentPhrforOpenPhr entPaymentPhrforOpenPhr = new PaymentPhrforOpenPhr();
                    String wrTagihanSdhBAyar = ""+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_NOID]+"="+entEsptpd.geteOid();
                    Vector dataSdhBayar = PstPaymentPhrforOpenPhr.list(0, 0, wrTagihanSdhBAyar, "");
                    String tglBayar = "";
                    
                    double sisa = entEsptpd.getEHarusBayar();
                    double bayar = 0;
                    
                    if(dataSdhBayar.size()>0){
                        entPaymentPhrforOpenPhr = (PaymentPhrforOpenPhr) dataSdhBayar.get(0);

                        //cegah tanggal bayar null
                        if(tglBayar.equals("null")){
                            tglBayar = "";
                        }else{
                            tglBayar = ""+entPaymentPhrforOpenPhr.getTglTransaksi();
                        }
                        sisa -= entPaymentPhrforOpenPhr.getTagihan();
                        bayar = entPaymentPhrforOpenPhr.getTagihan();
                    }else{
                        String wrAngsuran = ""+PstMappingAngsuran.fieldNames[PstMappingAngsuran.FLD_ID_PARENT]+"="+entEsptpd.geteOid();
                        try {
                            JSONArray list = PstMappingAngsuran.angSdhbayar(0, 0, wrAngsuran, "");
                            if(list.length()>0){
                                for (int j = 0; j < list.length(); j++) {
                                    JSONObject data = (JSONObject)  list.get(j);
                                    sisa -= Double.valueOf(""+data.getString("JMLHBAYAR"));
                                    bayar +=  Double.valueOf(""+data.getString("JMLHBAYAR"));
                                    if(j == list.length()-1){
                                        tglBayar +=""+data.getString("TGLBAYAR");
                                    }else{
                                        tglBayar +=""+data.getString("TGLBAYAR")+",";
                                    }
                                }
                            }
                        } catch (Exception e) {
                        }
                    }

                    try {


                        count = count + 1;

                        Cell cnt = new Cell(new Chunk("" + (count), fontContentSmall));//1

                        cnt.setVerticalAlignment(Element.ALIGN_MIDDLE);

                        cnt.setHorizontalAlignment(Element.ALIGN_CENTER);

                        content.addCell(cnt);

                        String sts = "";

                        cnt = new Cell(new Chunk(""+indoMonth[i], fontContentSmall));//2

                        cnt.setVerticalAlignment(Element.ALIGN_MIDDLE);

                        cnt.setHorizontalAlignment(Element.ALIGN_LEFT);

                        content.addCell(cnt);
                        
                        double omset = (entEsptpd.getEJumlahOmzet().equals("")) ? 0 : Double.valueOf(entEsptpd.getEJumlahOmzet());
                        jumlahVolume += omset;
                        cnt = new Cell(new Chunk(""+entEsptpd.getEJumlahOmzet(), fontContentSmall));//3

                        cnt.setVerticalAlignment(Element.ALIGN_MIDDLE);

                        cnt.setHorizontalAlignment(Element.ALIGN_CENTER);

                        content.addCell(cnt);

                        String ketLapor = "";
                        if(dataTagihan.size()>0){
                            ketLapor = "SKPD Periode "+indoMonth[i]+" "+periode+"("+entEsptpd.getETglInput()+")";
                        }
                        String ketBayar = "";
                        if(dataSdhBayar.size()>0){
                            ketBayar = ",Pembayaran Periode "+indoMonth[i]+" "+periode+"("+entPaymentPhrforOpenPhr.getTglTransaksi()+")";
                        }

                        cnt = new Cell(new Chunk(""+ketLapor+""+ketBayar, fontContentSmall));//3

                        cnt.setVerticalAlignment(Element.ALIGN_MIDDLE);

                        cnt.setHorizontalAlignment(Element.ALIGN_LEFT);

                        content.addCell(cnt);
                        
                        jumlahPajak += entEsptpd.getEHarusBayar();
                        cnt = new Cell(new Chunk(""+Formater.formatNumber(entEsptpd.getEHarusBayar(), "#,###"), fontContentSmall));//4

                        cnt.setVerticalAlignment(Element.ALIGN_MIDDLE);

                        cnt.setHorizontalAlignment(Element.ALIGN_RIGHT);

                        content.addCell(cnt);
                        
                        jumlahBayar += bayar;
                        cnt = new Cell(new Chunk(""+Formater.formatNumber(bayar, "#,###"), fontContentSmall));//5

                        cnt.setVerticalAlignment(Element.ALIGN_MIDDLE);

                        cnt.setHorizontalAlignment(Element.ALIGN_RIGHT);

                        content.addCell(cnt);
                        
                        jumlahSisa +=sisa;
                        cnt = new Cell(new Chunk(""+Formater.formatNumber(sisa, "#,###"), fontContentSmall));//5

                        cnt.setVerticalAlignment(Element.ALIGN_MIDDLE);

                        cnt.setHorizontalAlignment(Element.ALIGN_RIGHT);

                        content.addCell(cnt);

                    } catch (Exception exc1) {
                        System.out.println(exc1);
                    }
                }   

                //-------------
//                Cell cnt = new Cell(new Chunk("TOTAL                :         Rp. " + FRMHandler.userFormatStringDecimal(total) + " ", fontHeader));
//
//                cnt.setColspan(6);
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

                String sts = "";

                cnt = new Cell(new Chunk(" TOTAL ", fontContentSmall));//4

                cnt.setVerticalAlignment(Element.ALIGN_MIDDLE);

                cnt.setHorizontalAlignment(Element.ALIGN_LEFT);

                content.addCell(cnt);
                
                cnt = new Cell(new Chunk(""+jumlahVolume, fontContentSmall));//3

                cnt.setVerticalAlignment(Element.ALIGN_MIDDLE);

                cnt.setHorizontalAlignment(Element.ALIGN_CENTER);

                content.addCell(cnt);

                cnt = new Cell(new Chunk("", fontContentSmall));//5

                cnt.setVerticalAlignment(Element.ALIGN_MIDDLE);

                cnt.setHorizontalAlignment(Element.ALIGN_RIGHT);

                content.addCell(cnt);

                cnt = new Cell(new Chunk("" + Formater.formatNumber(jumlahPajak, "#,###"), fontContentSmall));//5

                cnt.setVerticalAlignment(Element.ALIGN_MIDDLE);

                cnt.setHorizontalAlignment(Element.ALIGN_RIGHT);

                content.addCell(cnt);
                
                cnt = new Cell(new Chunk("" + Formater.formatNumber(jumlahBayar, "#,###"), fontContentSmall));//5

                cnt.setVerticalAlignment(Element.ALIGN_MIDDLE);

                cnt.setHorizontalAlignment(Element.ALIGN_RIGHT);

                content.addCell(cnt);
                
                cnt = new Cell(new Chunk("" + Formater.formatNumber(jumlahSisa, "#,###"), fontContentSmall));//5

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

        int contentWith[] = {2,8,20,10,10,10};
        Table content = new Table(6);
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

        cnt = new Cell(new Chunk("BULAN", fontContentSmall));
        cnt.setBackgroundColor(bgColor);
        cnt.setVerticalAlignment(Element.ALIGN_MIDDLE);
        cnt.setHorizontalAlignment(Element.ALIGN_CENTER);
        content.addCell(cnt);

        cnt = new Cell(new Chunk("KETERANGAN", fontContentSmall));
        cnt.setBackgroundColor(bgColor);
        cnt.setVerticalAlignment(Element.ALIGN_MIDDLE);
        cnt.setHorizontalAlignment(Element.ALIGN_CENTER);
        content.addCell(cnt);

        cnt = new Cell(new Chunk("PAJAK", fontContentSmall));
        cnt.setBackgroundColor(bgColor);
        cnt.setVerticalAlignment(Element.ALIGN_MIDDLE);
        cnt.setHorizontalAlignment(Element.ALIGN_CENTER);
        content.addCell(cnt);

        cnt = new Cell(new Chunk("JUMLAH BAYAR", fontContentSmall));
        cnt.setBackgroundColor(bgColor);
        cnt.setVerticalAlignment(Element.ALIGN_MIDDLE);
        cnt.setHorizontalAlignment(Element.ALIGN_CENTER);
        content.addCell(cnt);
        
        cnt = new Cell(new Chunk("SISA", fontContentSmall));
        cnt.setBackgroundColor(bgColor);
        cnt.setVerticalAlignment(Element.ALIGN_MIDDLE);
        cnt.setHorizontalAlignment(Element.ALIGN_CENTER);
        content.addCell(cnt);

        return content;

    }
    
    public static Table getHeaderAbt() throws Exception {

        int contentWith[] = {2,10,10,20,10,10,10};

        Table content = new Table(7);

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

        cnt = new Cell(new Chunk("BULAN", fontContentSmall));

        cnt.setBackgroundColor(bgColor);

        cnt.setVerticalAlignment(Element.ALIGN_MIDDLE);

        cnt.setHorizontalAlignment(Element.ALIGN_CENTER);

        content.addCell(cnt);

        cnt = new Cell(new Chunk("VOLUME", fontContentSmall));

        cnt.setBackgroundColor(bgColor);

        cnt.setVerticalAlignment(Element.ALIGN_MIDDLE);

        cnt.setHorizontalAlignment(Element.ALIGN_CENTER);

        content.addCell(cnt);
        
        cnt = new Cell(new Chunk("KETERANGAN", fontContentSmall));

        cnt.setBackgroundColor(bgColor);

        cnt.setVerticalAlignment(Element.ALIGN_MIDDLE);

        cnt.setHorizontalAlignment(Element.ALIGN_CENTER);

        content.addCell(cnt);

        cnt = new Cell(new Chunk("PAJAK", fontContentSmall));

        cnt.setBackgroundColor(bgColor);

        cnt.setVerticalAlignment(Element.ALIGN_MIDDLE);

        cnt.setHorizontalAlignment(Element.ALIGN_CENTER);

        content.addCell(cnt);

        cnt = new Cell(new Chunk("JUMLAH BAYAR", fontContentSmall));

        cnt.setBackgroundColor(bgColor);

        cnt.setVerticalAlignment(Element.ALIGN_MIDDLE);

        cnt.setHorizontalAlignment(Element.ALIGN_CENTER);

        content.addCell(cnt);
        
        
        cnt = new Cell(new Chunk("SISA", fontContentSmall));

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
