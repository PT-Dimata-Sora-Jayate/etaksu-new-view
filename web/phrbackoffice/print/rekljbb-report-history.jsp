<%@page import="org.apache.http.HttpRequest"%>
<%@page import="com.dimata.iklan.entity.jbbReturn.PstJbbRetun"%>
<%@page import="com.dimata.wpupload.entity.reklame.Reklamepermohonan"%>
<%@page import="com.dimata.wpupload.entity.reklame.PstReklameKategori"%>
<%@page import="com.dimata.wpupload.entity.reklame.ReklameKategori"%>
<%@page import="com.dimata.wpupload.entity.reklame.PstReklamepermohonan"%>
<%@page import="com.dimata.wpupload.entity.ketetapan.PstJenisKetetapan"%>
<%@page import="com.dimata.wpupload.entity.esptpd.PstReklameSkpdDetail"%>
<%@page import="com.dimata.wpupload.form.esptpd.FrmReklameSkpdMain"%>
<%@page import="com.dimata.common.entity.system.PstSystemProperty"%>
<%@page import="com.dimata.wpupload.entity.esptpd.PstReklame_jbb"%>
<%@page import="com.dimata.dtaxintegration.entity.payment.PstPaymentPhrforOpenPhr"%>
<%@page import="com.dimata.wpupload.entity.esptpd.PstESPTPD"%>
<%@page import="com.dimata.wpupload.entity.esptpd.PstReklameSkpdMain"%>
<%@page import="com.dimata.webclient.AppSetting"%>
<%@page import="com.dimata.wpupload.entity.esptpd.PstESPTPD"%>
<%@page import="com.dimata.dtaxintegration.entity.payment.PaymentPhrforOpenPhr"%>
<%@page import="com.dimata.wpupload.entity.esptpd.ESPTPD"%>
<%@page import="com.dimata.wpupload.entity.wpnamabadan.Subjenisusaha"%>
<%@page import="com.dimata.wpupload.entity.wpnamabadan.PstSubjenisusaha"%>
<%@page import="java.text.DecimalFormat"%>
<%@page import="com.dimata.wpupload.entity.wpnamabadan.NamaBadan"%>
<%@page import="com.dimata.wpupload.entity.wpnamabadan.PstNamaBadan"%>
<%@page import="com.dimata.wpupload.entity.esptpd.ViewSudahBayar"%>
<%@page import="com.dimata.wpupload.entity.esptpd.PstViewSudahBayar"%>
<%@page import="com.dimata.dtaxintegration.entity.payment.PaymentPbb"%>
<%@page import="com.dimata.dtaxintegration.entity.payment.PstPaymentPbb"%>
<%@page import="java.text.SimpleDateFormat"%>
<%@page import="com.dimata.dtaxintegration.session.DTaxIntegrationMonitor"%>
<%@page import="com.dimata.dtaxintegration.entity.payment.PaymentPhr"%>
<%@page import="com.dimata.dtaxintegration.entity.payment.PstPaymentPhr"%>
<%@page import="com.dimata.dtaxintegration.entity.inquery.Payment"%>
<%@page import="com.dimata.webclient.EchoLaporanPaymentDetail"%>
<%@page import="com.dimata.dtaxintegration.entity.laporan.LaporanPayment"%>
<%@page import="com.dimata.util.Formater"%>
<%@page import="java.util.Date"%>
<%@page import="com.dimata.dtaxintegration.entity.inquery.Simpatda"%>
<%@page import="com.dimata.dtaxintegration.session.SessSimpatda"%>
<%@page import="com.dimata.dtaxintegration.session.SrcReport"%>
<%@page import="com.dimata.qdep.form.FRMHandler"%>
<%@page import="com.dimata.gui.jsp.ControlDate"%>
<%@page import="com.dimata.gui.jsp.ControlCombo"%>
<%@page import="com.dimata.util.Command"%>
<%@page import="com.dimata.gui.jsp.ControlLine"%>
<%@page import="com.dimata.qdep.form.FRMMessage"%>
<%@page import="com.dimata.qdep.form.FRMQueryString"%>
<%@page import="com.dimata.gui.jsp.ControlList"%>
<%@page import="java.util.Vector"%>
<!DOCTYPE html>
<%@ include file = "../../main/javainit.jsp" %>
<% //int  appObjCode = AppObjInfo.composeObjCode(AppObjInfo.G1_LOGIN, AppObjInfo.G2_LOGIN, AppObjInfo.OBJ_LOGIN_LOGIN); %>
<%//@ include file = "../../main/checkuser.jsp" %>
<%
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
%>

<%!//proses yang akan ditampilkan

    public String reportJbb(int iCommand, ArrayList objectClass, long gradeId, HttpServletRequest request) {
        ControlList ctrlist = new ControlList();

        String tahun = FRMQueryString.requestString(request,"schTahun");
        String typeSearch = FRMQueryString.requestString(request,"typeSearch");
        String statusTagihan = FRMQueryString.requestString(request,"statusTagihan");

        String blnBulan = FRMQueryString.requestString(request,"schBulanBln");
        String blnTahun = FRMQueryString.requestString(request,"schTahunBln");

        String tglawal = FRMQueryString.requestString(request,"schDateFrom");
        String tglakhir = FRMQueryString.requestString(request,"schDateTo");

        ctrlist.setAreaWidth("100%");
        ctrlist.setListStyle("listgen");
        ctrlist.setTitleStyle("tableheader");
        ctrlist.setCellStyle("cellStyle");
        ctrlist.setHeaderStyle("tableheader");
        ctrlist.setBorder(1);
        
        ctrlist.addHeader("No", "200px");
        ctrlist.addHeader("No.SKPD", "200px");
        ctrlist.addHeader("NO.REGISTER", "10px");
        ctrlist.addHeader("NAMA WAJIP PAJAK", "200px");
        ctrlist.addHeader("NAMA PEMOHON", "200px");
        ctrlist.addHeader("ISI REKLAME", "200px");
        ctrlist.addHeader("LOKASI PEMASANGAN", "800px");
        ctrlist.addHeader("TANGGAL PROSES", "200px");
        ctrlist.addHeader("AWAL MASSA PAJAK", "200px");
        ctrlist.addHeader("AKHIR MASSA PAJAK", "200px");

        ctrlist.addHeader("JUMLAH PAJAK", "200px");
        ctrlist.addHeader("TOTAL JBB", "200px");
        ctrlist.addHeader("TANGGAL PROSES", "200px");
        ctrlist.addHeader("AWAL MASSA PAJAK", "800px");
        ctrlist.addHeader("AKHIR MASSA PAJAK", "200px");
        ctrlist.addHeader("JUMLAH PAJAK", "200px");
        ctrlist.addHeader("KETERANGAN", "200px");
        
        if (iCommand != Command.EDIT) {
            ctrlist.setLinkRow(0);
        }
        
        ctrlist.setLinkSufix("");
        Vector lstData = ctrlist.getData();
        Formater fm = new Formater();
        ctrlist.reset();

        int index = -1;
        int count=0;
        Vector rowx = new Vector(1, 1);
        double totalSetor =0.0;
        double totalTarik = 0.0;
        double totalSaldo = 0.0;
        double totalpjk = 0.0;
        double totalJbbLama = 0.0;
        
        String format = PstSystemProperty.getValueByName("FORMAT_RUPAIAH");
        DecimalFormat rupiah = new DecimalFormat(format);
        
        double pajak = 0;
        double jbb = 0;
        double pajak_perpanjang = 0;
        for (int i = 0; i < objectClass.size(); i++) {
            HashMap<String,String> data = (HashMap) objectClass.get(i);

            String stsRek = "";
            try {
                stsRek = PstReklameSkpdMain.getStsRek(data.get("NOPAJAK"), data.get("BADANID"));      
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
             
            if(!stsRek.equals("(PENGEMBALIAN)")){
                count=count+1;
                rowx = new Vector(1, 1);

                rowx.add(""+count);
                rowx.add(""+data.get("NOPAJAK"));
                rowx.add(""+data.get("NOREGISTER"));
                rowx.add(""+data.get("NAMAUSAHA"));
                rowx.add(""+data.get("NAMAPEMOHON"));
                rowx.add(""+data.get("REKISI"));
                rowx.add(""+tbLokasiPemasangan(Long.valueOf(data.get("SKPDMAINID"))));
                rowx.add(""+data.get("REGDATE"));
                rowx.add(""+data.get("AKHIRIJIN"));
                rowx.add(""+data.get("SELESAIIJIN"));

                rowx.add(""+FRMHandler.FormatRupiah(Double.valueOf(data.get("JMLHPJK"))));
                rowx.add(""+FRMHandler.FormatRupiah(Double.valueOf(data.get("SETOR"))));
                    
                pajak += Double.valueOf(data.get("JMLHPJK"));
                jbb += Double.valueOf(data.get("SETOR"));

                //perpanjang
                ArrayList <HashMap> dataJbbPerpanjang = new ArrayList<HashMap>();
                String jmlh = "";
                String tglProses = "";
                String Awal = "";
                String Akhir = "";
                String KetPer = "";
                
                String order = "rekMain.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_TANGGAL_MULAI_IJIN]+"` asc";
                String WrPerpanjang = "";
                WrPerpanjang += " YEAR(`rekMain`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_REG_DATE]+"`)='"+tahun+"'\n";
                WrPerpanjang += " AND rekMain."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_NOMER_PAJAK]+"="+data.get("NOPAJAK")+"\n";
                WrPerpanjang += " AND rekMain."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_BADAN_ID]+"="+data.get("BADANID")+"\n";
                WrPerpanjang += " AND rekMain."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_JENIS_PERMOHONAN]+"=2\n";

                //per hari
                if(!tglawal.equals("0") && !tglakhir.equals("0") && typeSearch.equals("1")){
                    if(statusTagihan.equals("1")){//belum bayar
                        WrPerpanjang += " AND `rekMain`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_TANGGAL_SELESAI_IJIN]+"` BETWEEN '"+tglawal+"' AND '"+tglakhir+" 23:59:59' \n";
                    }else if(statusTagihan.equals("2")){//sudah bayar
                        WrPerpanjang += " And `payment`.`"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_TGLTRANSAKSI]+"` BETWEEN '"+tglawal+"' AND '"+tglakhir+" 23:59:59' \n"; 
                    }else{
                        WrPerpanjang += " AND `rekMain`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_REG_DATE]+"` BETWEEN '"+tglawal+"' AND '"+tglakhir+" 23:59:59' \n";
                    }
                }

                //pertahun
                if(tahun != "" && typeSearch.equals("3")){
                    if(statusTagihan.equals("1")){
                        WrPerpanjang += " And YEAR(`rekMain`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_TANGGAL_SELESAI_IJIN]+"`)='"+tahun+"'\n";
                    }else if(statusTagihan.equals("2")){
                        WrPerpanjang += " And YEAR(`payment`.`"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_TGLTRANSAKSI]+"`)='"+tahun+"'\n";
                    }else{
                        WrPerpanjang += " And YEAR(`rekMain`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_REG_DATE]+"`)='"+tahun+"'\n";
                    }
                }

                //per bulan
                if(blnBulan != "" && blnTahun != "" && typeSearch.equals("2")){
                    if(statusTagihan.equals("1")){
                        WrPerpanjang += " And (MONTH(`rekMain`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_TANGGAL_SELESAI_IJIN]+"`) = '"+blnBulan+"'";
                        WrPerpanjang += " And YEAR(`rekMain`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_TANGGAL_SELESAI_IJIN]+"`)='"+blnTahun+"')\n";
                    }else if(statusTagihan.equals("2")){
                        WrPerpanjang += " And (MONTH(`payment`.`"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_TGLTRANSAKSI]+"`) = '"+blnBulan+"'";
                        WrPerpanjang += " And YEAR(`payment`.`"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_TGLTRANSAKSI]+"`)='"+blnTahun+"')\n";
                    }else{
                        WrPerpanjang += " And (MONTH(`rekMain`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_REG_DATE]+"`) = '"+blnBulan+"'";
                        WrPerpanjang += " And YEAR(`rekMain`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_REG_DATE]+"`)='"+blnTahun+"')\n";
                    }
                }



                dataJbbPerpanjang = PstReklame_jbb.listJbbJoin(0, 0, WrPerpanjang, order);
                for (int a = 0; a < dataJbbPerpanjang.size(); a++) {
                    HashMap<String,String> dataPanjang = (HashMap) dataJbbPerpanjang.get(a);
                    if(!dataPanjang.get("STATUSREK").equals("3")){
                        pajak_perpanjang += Double.valueOf(dataPanjang.get("JMLHPJK"));
                        jmlh += "<div>"+FRMHandler.FormatRupiah(Double.valueOf(dataPanjang.get("JMLHPJK")))+"</div>";
                        tglProses +="<div>"+dataPanjang.get("REGDATE")+"</div>";
                        Awal +="<div>"+dataPanjang.get("AKHIRIJIN")+"</div>";
                        Akhir +="<div>"+dataPanjang.get("SELESAIIJIN")+"</div>";
                        KetPer +="<div>"+dataPanjang.get("PERMOHONAN")+"</div>";
                    } 
                }

                rowx.add(""+tglProses);
                rowx.add(""+Awal);
                rowx.add(""+Akhir);
                rowx.add(""+jmlh);
                rowx.add(""+KetPer);

                lstData.add(rowx);
            }
        }
        rowx = new Vector(1, 1);

        rowx.add("");
        rowx.add("");
        rowx.add("");
        rowx.add("");
        rowx.add("");
        rowx.add("");
        rowx.add("");
        rowx.add("");
        rowx.add("");
        rowx.add("TOTAL");
        rowx.add(""+FRMHandler.FormatRupiah(pajak));
        rowx.add(""+FRMHandler.FormatRupiah(jbb));
        rowx.add("");
        rowx.add("");
        rowx.add("");
        rowx.add(""+FRMHandler.FormatRupiah(pajak_perpanjang));
        rowx.add("");

        lstData.add(rowx);
        
        return ctrlist.draw();
    }

    //for skpd reklame tbale rincian
    public String tbSkpdReklame(long oidMain){
        String dataTb = "";
        String wrGetJenisReklame = PstReklameSkpdDetail.fieldNames[PstReklameSkpdDetail.FLD_SKPD_MAIN_ID]+"="+oidMain+"";
        Vector getJenisReklame = PstReklameSkpdDetail.listJoinReklameJenis(0, 0, wrGetJenisReklame, "");
        if(getJenisReklame.size()>0){
            int p = 1;
            for (int i = 0; i < getJenisReklame.size(); i++) {
                HashMap dataReklame = (HashMap) getJenisReklame.get(i);
                dataTb +="<div>P"+p+") "+dataReklame.get(PstReklameSkpdDetail.fieldNames[PstReklameSkpdDetail.FLD_PANJANG])+" x "
                       + ""+dataReklame.get(PstReklameSkpdDetail.fieldNames[PstReklameSkpdDetail.FLD_LEBAR])+" x "
                       + ""+dataReklame.get(PstReklameSkpdDetail.fieldNames[PstReklameSkpdDetail.FLD_SISI])+" x "
                       + ""+dataReklame.get(PstReklameSkpdDetail.fieldNames[PstReklameSkpdDetail.FLD_JUMLAH])+"</div>";
                p++;
            }
        }
        return dataTb;
    }

    //for skpd reklame tbale rincian
    public String tbLokasiPemasangan(long oidMain){
        String dataTb = "";
        String wrGetJenisReklame = PstReklameSkpdDetail.fieldNames[PstReklameSkpdDetail.FLD_SKPD_MAIN_ID]+"="+oidMain+"";
        Vector getJenisReklame = PstReklameSkpdDetail.listJoinReklameJenis(0, 0, wrGetJenisReklame, "");
        if(getJenisReklame.size()>0){
            int p = 1;
            for (int i = 0; i < getJenisReklame.size(); i++) {
                HashMap dataReklame = (HashMap) getJenisReklame.get(i);
                dataTb +="<div>P"+p+")"+dataReklame.get("LOKASI_REK")+"</div>";
                p++;
            }
        }
        return dataTb;
    }
    //for skpd reklame tbale rincian
    public String tbKec(long oidMain){
        String dataTb = "";
        String wrGetJenisReklame = PstReklameSkpdDetail.fieldNames[PstReklameSkpdDetail.FLD_SKPD_MAIN_ID]+"="+oidMain+"";
        Vector getJenisReklame = PstReklameSkpdDetail.listJoinReklameJenis(0, 0, wrGetJenisReklame, "");
        if(getJenisReklame.size()>0){
            int p = 1;
            for (int i = 0; i < getJenisReklame.size(); i++) {
                HashMap dataReklame = (HashMap) getJenisReklame.get(i);
                dataTb +="<div>P"+p+")"+dataReklame.get("KEC")+"</div>";
                p++;
            }
        }
        return dataTb;
    }
    //for skpd reklame tbale rincian
    public String tbKel(long oidMain){
        String dataTb = "";
        String wrGetJenisReklame = PstReklameSkpdDetail.fieldNames[PstReklameSkpdDetail.FLD_SKPD_MAIN_ID]+"="+oidMain+"";
        Vector getJenisReklame = PstReklameSkpdDetail.listJoinReklameJenis(0, 0, wrGetJenisReklame, "");
        if(getJenisReklame.size()>0){
            int p = 1;
            for (int i = 0; i < getJenisReklame.size(); i++) {
                HashMap dataReklame = (HashMap) getJenisReklame.get(i);
                dataTb +="<div>P"+p+")"+dataReklame.get("KEL")+"</div>";
                p++;
            }
        }
        return dataTb;
    }

%>

<% 
    String tglawal = FRMQueryString.requestString(request,"schDateFrom");
    String tglakhir = FRMQueryString.requestString(request,"schDateTo");
    String jenisPajak = FRMQueryString.requestString(request,"schJenisPajak");
    String jenisDokumen = FRMQueryString.requestString(request,"schDocType");
    String abtJenis = FRMQueryString.requestString(request,"schAbtJenis");
    String statusRek = "1";//FRMQueryString.requestString(request,"schStatusRek");
    String jenisUsaha = FRMQueryString.requestString(request,"schJenisUsaha");
    String blnBulan = FRMQueryString.requestString(request,"schBulanBln");
    String blnTahun = FRMQueryString.requestString(request,"schTahunBln");
    String tahun = FRMQueryString.requestString(request,"schTahun");
    String typeBayar = FRMQueryString.requestString(request,"schJenisPembayaraan");
    String jthBulan = FRMQueryString.requestString(request,"schJthBulan");
    String jthTahun = FRMQueryString.requestString(request,"schJthTahun");
    String statusTagihan = FRMQueryString.requestString(request,"statusTagihan");
    String noPajak = FRMQueryString.requestString(request,"noPajak");
    int kecamatan = FRMQueryString.requestInt(request,FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_KEC_ID]);
    int kelurahan = FRMQueryString.requestInt(request,FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_KEL_ID]);
    Long kategoriRek = FRMQueryString.requestLong(request,FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_ID_KATEGORI]);
    String searchTerm = FRMQueryString.requestString(request,"DataTabelSch");

    String typeSearch = FRMQueryString.requestString(request,"typeSearch");
    
    String reklameKat = "";
    if(kategoriRek !=0){
        ReklameKategori entrek = PstReklameKategori.fetchExc(kategoriRek);
        reklameKat =" "+entrek.getNama();
    }
    
    String status = "";
    if(!statusRek.equals("")){
        Reklamepermohonan entpermo = PstReklamepermohonan.fetchExc(Long.valueOf(statusRek));
        status = " "+entpermo.getJenis_permohonan();
    }
    /* get record to display */
    String whereClause =" 1=1 ";

    String WeCategory = " "+whereClause;
    
    if(statusRek != "" && statusRek.equals("3") ){//&& jenisPajak.equals(""+AppSetting.TYPE_REPORT_REKLAME)) {
       WeCategory += " AND rekMain."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_STATUS]+"="+statusRek+"\n";
    }else if(statusRek != ""){// && jenisPajak.equals(""+AppSetting.TYPE_REPORT_REKLAME)){
        if(statusRek.equals("4")){
            WeCategory += " AND "+PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_ID_ESPTPD]+" NOT IN (SELECT "+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_NOID]+" FROM "+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+")\n";
        }else{
            WeCategory += " And rekMain."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_JENIS_PERMOHONAN]+"="+statusRek+"\n";
            WeCategory += " AND rekMain."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_STATUS]+"!=3\n";
        } 
    }
    WeCategory += " AND rekMain."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_SKPDKB_KD_PARENT]+" = 0\n";
    
    if(!noPajak.equals("") && !noPajak.equals("0")){
        WeCategory += " AND rekMain."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_NOMER_PAJAK]+" = '"+noPajak+"'\n";
    }
    
    String order = "rekMain.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_REG_DATE]+"` asc";
    
    ArrayList <HashMap> dataJbb = new ArrayList<HashMap>();
    dataJbb = PstReklame_jbb.listJbbJoin(0, 0, WeCategory, order);
    
%>
<%@ page contentType="application/x-msexcel" %>
<%
    int col = 17;
    int height = 20;
    String titleRepost = "";
    
    if(jenisDokumen.equals("21")){
        titleRepost = "KETETAPAN KURANG BAYAR";
    }else{
        titleRepost = "KETETAPAN";
    }
    String firstTitle = "REPORT "+titleRepost+" REKLAME JABONG";
%>
<html>
    <head>
        <meta charset="UTF-8">
        <title>Report</title>
        <%response.setHeader("Content-Disposition","attachment;filename=Laporan JBB Baru.xls"); %>
    </head>
    <body class="skin-blue">
        <table width="100%" cellspacing="0" cellpadding="3">
            <tr align="left" valign="top">
                <td height="<%=height%>" colspan="<%=col%>" valign="middle" class="command">
                    <center><b><strong>KABUPATEN TABANAN</strong> </b></center>
                </td>
            </tr>
            <tr align="left" valign="top">
                <td height="<%=height%>" colspan="<%=col%>" class="command">
                    <b>
                        <strong>
                            <center>NAMA NAMA PEMILIK JAMINAN BIAYA BONGKAR </center>
                        </strong>
                    </b>
                </td>
            </tr>
            
            <tr align="left" valign="top">
                <td height="<%=height%>" colspan="<%=col%>" class="command">
                    <b>
                        <strong>
                            <center>TAHUN <%=tahun%></center>
                        </strong>
                    </b>
                </td>
            </tr>
            <tr align="left" valign="top">
                <td height="<%=height%>" colspan="<%=col%>" class="command">
                </td>
            </tr>
        </table>
        <table width="100%" cellspacing="0" cellpadding="3" border="1">
            <tr align="left" valign="top">
                <td height="<%=height%>" colspan="12" class="command"><center>PAJAK REKLAME</center></td>
                <td height="<%=height%>" colspan="5" class="command"><center>STATAUS REKLAME</center></td>
            </tr>
        </table>
         <%=reportJbb(0, dataJbb, 0, request)%>
         
         <%
        String namakabib = PstSystemProperty.getValueByName("NAMA_KEPALA_BIDANG");
        String nipkabib = PstSystemProperty.getValueByName("NIP_KEPALA_BIDANG");
        int colFooter = 14;
         %>
        <br>
        <table width="100%" cellspacing="0" cellpadding="3">
            <tr align="left" valign="top">
                <td colspan="<%=colFooter%>" valign="middle" class="command">
                </td>
                <td colspan="3" valign="middle" class="command">
                    <center><b><strong>KEPALA BIDANG PAJAK DAERAH LAINNYA, DANA TRANSFER</strong> </b></center>
                </td>
            </tr>
            <tr align="left" valign="top">
                <td colspan="<%=colFooter%>" valign="middle" class="command">
                </td>
                <td colspan="3" valign="middle" class="command">
                    <center><b><strong>DAN PENERIMAAN LAIN-LAIN</strong> </b></center>
                </td>
            </tr>
            <tr align="left" valign="top">
                <td height="50" colspan="<%=colFooter%>" valign="middle" class="command">
                </td>
                <td height="50" colspan="3" valign="middle" class="command">
                </td>
            </tr>
            <tr align="left" valign="top">
                <td colspan="<%=colFooter%>" valign="middle" class="command">
                </td>
                <td colspan="3" valign="middle" class="command">
                    <center><b><strong><div style='text-decoration: underline'><%=namakabib%></div></strong> </b></center>
                </td>
            </tr>
            <tr align="left" valign="top">
                <td colspan="<%=colFooter%>" valign="middle" class="command">
                </td>
                <td colspan="3" valign="middle" class="command">
                    <center><b ><strong>Pembina</strong> </b></center>
                </td>
            </tr>
            <tr align="left" valign="top">
                <td colspan="<%=colFooter%>" valign="middle" class="command">
                </td>
                <td colspan="3" valign="middle" class="command">
                    <center><b><strong>NIP.<%=nipkabib%></strong> </b></center>
                </td>
            </tr>
        </table>
    </body>
</html>
<%response.setHeader("Content-Disposition","attachment;filename=Laporan JBB Reklame Ketetapan.xls"); %>