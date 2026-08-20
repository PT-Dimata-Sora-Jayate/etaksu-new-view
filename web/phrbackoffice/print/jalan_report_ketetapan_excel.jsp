<%-- 
    Document   : report_pbb_excel
    Created on : Jul 7, 2015, 2:43:30 PM
    Author     : dimata005
--%>

<%@page import="com.dimata.wpupload.entity.esptpd.PstViewJenisKetetapan"%>
<%@page import="com.dimata.wpupload.entity.esptpd.PstReklameSkpdDetail"%>
<%@page import="com.dimata.common.entity.system.PstSystemProperty"%>
<%@page import="com.dimata.wpupload.entity.esptpd.ReklameSkpdMain"%>
<%@page import="com.dimata.wpupload.form.esptpd.FrmReklameSkpdMain"%>
<%@page import="com.dimata.wpupload.entity.esptpd.PstReklameSkpdMain"%>
<%@page import="com.dimata.wpupload.entity.esptpd.PstReklameSkpdMain"%>
<%@page import="com.dimata.webclient.AppSetting"%>
<%@page import="com.dimata.dtaxintegration.entity.payment.PaymentPhrforOpenPhr"%>
<%@page import="com.dimata.dtaxintegration.entity.payment.PstPaymentPhrforOpenPhr"%>
<%@page import="com.dimata.wpupload.entity.esptpd.ESPTPD"%>
<%@page import="com.dimata.wpupload.entity.esptpd.PstESPTPD"%>
<%@page import="com.dimata.wpupload.entity.wpnamabadan.Subjenisusaha"%>
<%@page import="com.dimata.wpupload.entity.wpnamabadan.PstSubjenisusaha"%>
<%@page import="com.dimata.wpupload.entity.esptpd.ViewBelumBayar"%>
<%@page import="com.dimata.wpupload.entity.esptpd.PstViewBelumBayar"%>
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

    public String drawListDataPaymentPBBDispenda(int iCommand, Vector objectClass, long gradeId) {
        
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

            
        //format decimal
        String format = PstSystemProperty.getValueByName("FORMAT_RUPAIAH_REKLAME");
        DecimalFormat rupiah = new DecimalFormat(format);

        ControlList ctrlist = new ControlList();

        ctrlist.setAreaWidth("100%");
        ctrlist.setListStyle("listgen");
        ctrlist.setTitleStyle("tableheader");
        ctrlist.setCellStyle("cellStyle");
        ctrlist.setHeaderStyle("tableheader");
        ctrlist.setBorder(1);
        
        ctrlist.addHeader("NPWPD", "200px");
        ctrlist.addHeader("NO.TAGIHAN", "200px");
        ctrlist.addHeader("JENIS TAGIHAN", "200px");
        ctrlist.addHeader("TANGGAL BAYAR", "200px");
        ctrlist.addHeader("NAMA BADAN", "200px");
        ctrlist.addHeader("JENIS USAHA", "200px");
        ctrlist.addHeader("BULAN", "200px");
        ctrlist.addHeader("TAHUN", "200px");
        ctrlist.addHeader("PAJAK", "200px");
        ctrlist.addHeader("DENDA", "200px");
        ctrlist.addHeader("HARUS BAYAR", "200px");
        ctrlist.addHeader("TOTAL BAYAY", "200px");
        
        if (iCommand != Command.EDIT) {
            ctrlist.setLinkRow(0);
        }
        
        ctrlist.setLinkSufix("");
        Vector lstData = ctrlist.getData();
        ctrlist.reset();

        Vector rowx = new Vector(1, 1);
        double totalPajak = 0;
        double totalDenda = 0;
        double totalharusbayar = 0;
        double totalBayar = 0;
        
        
        for (int i = 0; i < objectClass.size(); i++) {
            HashMap<String,String> data = (HashMap) objectClass.get(i);
            
            rowx = new Vector(1, 1);
            
            rowx.add(""+data.get("NPWPD"));
            rowx.add(""+data.get("KODEESPTPD"));
            rowx.add(""+data.get("TYPELAPORANNAMA"));
            rowx.add(""+data.get("TGLTRANSAKSI"));
            rowx.add(""+data.get("NAMABADAN"));
            rowx.add(""+data.get("JNSUSAHA"));
            rowx.add(""+indoMonth[Integer.parseInt(data.get("MASAPAJAK"))-1]);
            rowx.add(""+data.get("TAHUNPAJAK"));
            double jumlahPajak = Double.valueOf(""+data.get("JMLHPAJAK")) + Double.valueOf(""+data.get("SERVICESTAX"));
            rowx.add(""+FRMHandler.userFormatStringDecimal(jumlahPajak));
            rowx.add(""+FRMHandler.userFormatStringDecimal(Double.valueOf(""+data.get("DENDA"))));
            rowx.add(""+FRMHandler.userFormatStringDecimal(Double.valueOf(""+data.get("HARUSBAYAR"))));
            rowx.add(""+FRMHandler.userFormatStringDecimal(Double.valueOf(""+data.get("JMLHBAYAR"))));
            
            totalPajak += jumlahPajak;
            totalDenda += Double.valueOf(""+data.get("DENDA"));
            totalharusbayar += Double.valueOf(""+data.get("HARUSBAYAR"));
            totalBayar += Double.valueOf(""+data.get("JMLHBAYAR"));
            lstData.add(rowx);
        }
        rowx = new Vector(1, 1);
        
        rowx.add("");//1
        rowx.add("");//2
        rowx.add("");//3
        rowx.add("");//4
        rowx.add("");//5
        rowx.add("");//6
        rowx.add("");//6
        rowx.add("<b>Total</b>");//9
        rowx.add(""+FRMHandler.userFormatStringDecimal(totalPajak));//10
        rowx.add(""+FRMHandler.userFormatStringDecimal(totalDenda));//11
        rowx.add(""+FRMHandler.userFormatStringDecimal(totalharusbayar));//12
        rowx.add(""+FRMHandler.userFormatStringDecimal(totalBayar));//12
        
        lstData.add(rowx);
        
        
        return ctrlist.draw();
    }

    //for skpd reklame tbale rincian
    public String tbSkpdReklame(long oidMain){
        String dataTb = "";
        String wrGetJenisReklame = PstReklameSkpdDetail.fieldNames[PstReklameSkpdDetail.FLD_SKPD_MAIN_ID]+"="+oidMain+"";
        Vector getJenisReklame = PstReklameSkpdDetail.listJoinReklameJenis(0, 0, wrGetJenisReklame, "");
        if(getJenisReklame.size()>0){
            for (int i = 0; i < getJenisReklame.size(); i++) {
                HashMap dataReklame = (HashMap) getJenisReklame.get(i);
                dataTb +="<div>"+dataReklame.get(PstReklameSkpdDetail.fieldNames[PstReklameSkpdDetail.FLD_PANJANG])+" x "
                       + ""+dataReklame.get(PstReklameSkpdDetail.fieldNames[PstReklameSkpdDetail.FLD_LEBAR])+" x "
                       + ""+dataReklame.get(PstReklameSkpdDetail.fieldNames[PstReklameSkpdDetail.FLD_SISI])+" x "
                       + ""+dataReklame.get(PstReklameSkpdDetail.fieldNames[PstReklameSkpdDetail.FLD_JUMLAH])+" </div>";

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
    String statusRek = FRMQueryString.requestString(request,"schStatusRek");
    String jenisUsaha = FRMQueryString.requestString(request,"schJenisUsaha");
    String blnBulan = FRMQueryString.requestString(request,"schBulanBln");
    String blnTahun = FRMQueryString.requestString(request,"schTahunBln");
    String tahun = FRMQueryString.requestString(request,"schTahun");
    String jthBulan = FRMQueryString.requestString(request,"schJthBulan");
    String jthTahun = FRMQueryString.requestString(request,"schJthTahun");
    String statusTagihan = FRMQueryString.requestString(request,"statusTagihan");
    String noPajak = FRMQueryString.requestString(request,"noPajak");
    String kecamatan = FRMQueryString.requestString(request,FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_KEC_ID]);
    String kelurahan = FRMQueryString.requestString(request,FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_KEL_ID]);
    
    String typeSearch = FRMQueryString.requestString(request,"typeSearch");
    String randomSearch = FRMQueryString.requestString(request,"randomsearch");
    
    String whereClause = " 1=1 ";
    if (randomSearch == null){
        if(!tglawal.equals("0") && !tglakhir.equals("0") && typeSearch.equals("1")){
            whereClause += " AND view_e_sptpd.`TGL_INPUT` BETWEEN '"+tglawal+"' AND '"+tglakhir+" 23:59:59' "; 
        }            
    }else{
        whereClause +=" AND ("+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_NPWPD]+" like '%"+randomSearch+"%'";
        whereClause +=" or "+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_ID_ESPTPD]+" like '%"+randomSearch+"%'";
        whereClause +=" or "+PstNamaBadan.TBL_NAMABADAN+"."+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NAMA_BADAN]+" like '%"+randomSearch+"%'";
        whereClause +=" or "+PstViewJenisKetetapan.TBL_JENIS_KETETAPAN+"."+PstViewJenisKetetapan.fieldNames[PstViewJenisKetetapan.FLD_JENIS_KETETAPAN]+" like '%"+randomSearch+"%'";
        whereClause +=" or "+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_MASA_PAJAK]+" like '%"+randomSearch+"%'";
        whereClause +=" or "+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_TAHUN_PAJAK]+" like '%"+randomSearch+"%'";
        whereClause +=" or "+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_JUMLAH_PAJAK]+" like '%"+randomSearch+"%'";
        whereClause +=" or "+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_DENDA]+" like '%"+randomSearch+"%'";
        whereClause +=" or "+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_HARUS_DIBAYAR]+" like '%"+randomSearch+"%'";
        whereClause +=" or "+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"."+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_TGLTRANSAKSI]+" like '%"+randomSearch+"%'";
        whereClause += ")";

        if(!tglawal.equals("0") && !tglakhir.equals("0") && typeSearch.equals("1")){
            whereClause += " And view_e_sptpd.`TGL_INPUT` BETWEEN '"+tglawal+"' AND '"+tglakhir+" 23:59:59' "; 
        }
    }
    
    if(!tglawal.equals("0") && !tglakhir.equals("0") && typeSearch.equals("1")){
        if(statusTagihan.equals("1")){
            whereClause += " AND`"+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_TANGGAL_SELESAI_IJIN]+"` BETWEEN '"+tglawal+"' AND '"+tglakhir+" 23:59:59' \n";
        }else if(statusTagihan.equals("2")){
            whereClause += " And `"+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"`.`"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_TGLTRANSAKSI]+"` BETWEEN '"+tglawal+"' AND '"+tglakhir+" 23:59:59' \n"; 
        }else{
            whereClause += " And view_e_sptpd.`TGL_INPUT` BETWEEN '"+tglawal+"' AND '"+tglakhir+" 23:59:59' \n"; 
        }
    }
       
    String WeCategory = " "+whereClause;
    WeCategory +=" And "+PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_PAJAK]+"="+AppSetting.TYPE_REPORT_PENERANGAN_JALAN;
    //if(jenisPajak != ""){
    //   WeCategory +=" And "+PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_PAJAK]+"="+jenisPajak+"\n";
    //}
    if(jenisDokumen != ""){
        WeCategory +=" And "+PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_LAPORAN]+"="+jenisDokumen+"\n";
    }if(abtJenis != "") {
       //WeCategory += " And "+PstNamaBadan.fieldNames[PstNamaBadan.FLD_ABT_JENIS_ID]+"="+abtJenis+"\n";
    }if(statusRek != "" && statusRek.equals("3") ){//&& jenisPajak.equals(""+AppSetting.TYPE_REPORT_REKLAME)) {
       WeCategory += " AND "+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_STATUS]+"="+statusRek+"\n";
    }else if(statusRek != ""){// && jenisPajak.equals(""+AppSetting.TYPE_REPORT_REKLAME)){
        if(statusRek.equals("4")){
            WeCategory  += " AND "+PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_ID_ESPTPD]+" "
                        + "NOT IN (SELECT "+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_NOID]+" "
                        + "FROM "+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+")\n";
        }else{
            WeCategory += " And "+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_JENIS_PERMOHONAN]+"="+statusRek+"\n";
            WeCategory += " AND "+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_STATUS]+"!=3\n";
        }
    }
    //jenis usaha
    if(jenisUsaha != ""){
        WeCategory += " And "+PstNamaBadan.fieldNames[PstNamaBadan.FLD_KODE_JENIS_USAHA]+"="+jenisUsaha+"\n";
    }
    //per bulan
    if(blnBulan != "" && blnTahun != "" && typeSearch.equals("2")){
        if(statusTagihan.equals("1")){
            //WeCategory += " And (MONTH(`"+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_TANGGAL_SELESAI_IJIN]+"`) = '"+blnBulan+"'";
            //WeCategory += " And YEAR(`"+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_TANGGAL_SELESAI_IJIN]+"`)='"+blnTahun+"')\n";
        }else if(statusTagihan.equals("2")){
            WeCategory += " And (MONTH(`"+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"`.`"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_TGLTRANSAKSI]+"`) = '"+blnBulan+"'";
            WeCategory += " And YEAR(`"+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"`.`"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_TGLTRANSAKSI]+"`)='"+blnTahun+"')\n";
        }else{
            WeCategory += " And (MONTH(`"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_TGL_INPUT]+"`) = '"+blnBulan+"'";
            WeCategory += " And YEAR(`"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_TGL_INPUT]+"`)='"+blnTahun+"')\n";
        }
    }
    //pertahun
    if(tahun != "" && typeSearch.equals("3")){
        if(statusTagihan.equals("1")){
            //WeCategory += " And YEAR(`"+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_TANGGAL_SELESAI_IJIN]+"`)='"+tahun+"'\n";
        }else if(statusTagihan.equals("2")){
            WeCategory += " And YEAR(`"+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"`.`"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_TGLTRANSAKSI]+"`)='"+tahun+"'\n";
        }else{
            WeCategory += " And "+PstESPTPD.fieldNames[PstESPTPD.FLD_TAHUN_PAJAK]+"="+tahun+"\n";
        }
    }
    //mencari hanya reklame
//    WeCategory += " And "+PstNamaBadan.fieldNames[PstNamaBadan.FLD_KODE_JENIS_WP]+"="+AppSetting.TYPE_REPORT_REKLAME+"\n";
//    WeCategory += " And "+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_PAJAK]+"="+AppSetting.TYPE_REPORT_REKLAME+"\n";
    //mencari berdasarkan status tagihan blm bayar /sedah bayar
    if(statusTagihan.equals("2")){
        WeCategory  += " AND `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_ID_ESPTPD]+"` "
                    + "IN ( SELECT `"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_NOID]+"` "
                    + "FROM `"+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"`)\n";
    }else if(statusTagihan.equals("1")){
        WeCategory  += " AND `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_ID_ESPTPD]+"` "
                    + "NOT IN ( SELECT `"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_NOID]+"` "
                    + "FROM `"+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"`)\n";
    }
    //mencari berdasrkan no pajak
    if(!noPajak.equals("")){
        WeCategory += " AND "+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_NOMER_PAJAK]+"="+noPajak+"\n";
    }
    //mencari kecamatan
    if(!kecamatan.equals("")){
        WeCategory += " AND "+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_KEC_ID]+"="+kecamatan+"\n";
    }
    //mencari kecamatan
    if(!kelurahan.equals("")){
        WeCategory += " AND "+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_KEL_ID]+"="+kelurahan+"\n";
    }
    //untuk mencari tagihan yang tidak mempunyai skpdkb
//    WeCategory  += " AND `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_ID_ESPTPD]+"` "
//                + "NOT IN (SELECT `"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_SKPDKB_KD_PARENT]+"` "
//                + "FROM `"+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"`)";
    
    String wrJthTempo = typeSearch+","+jthBulan+","+jthTahun;
    String ordeBy = "`"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_ID_ESPTPD]+"` DESC";
    Vector listAlltagihan = new Vector();
    listAlltagihan = PstESPTPD.listAllKetetapan(0, 0, WeCategory, ordeBy,wrJthTempo);
    
%>
<%@ page contentType="application/vnd.ms-excel" pageEncoding="ISO-8859-1" %>
<%
    int col = 13;
    int height = 20;
%>
<html>
    <head>
        <meta charset="UTF-8">
        <title>Report</title>
    </head>
    <body class="skin-blue">
        <table width="100%" cellspacing="0" cellpadding="3">
            <tr>
                <td height="<%=height%>" valign="middle" colspan="<%=col%>" class="command">
                    <b>
                        <strong>
                            <center><%=AppSetting.REPORT_INSTANSI%></center>
                        </strong>
                    </b>
                </td>
            </tr>
            <tr>
                <td height="<%=height%>" valign="middle" colspan="<%=col%>" class="command">
                    <b>
                        <strong>
                            <center><%=AppSetting.REPORT_DINAS%></center>
                        </strong>
                    </b>
                </td>
            </tr>
            <tr>
                <td height="<%=height%>" valign="middle" colspan="<%=col%>" class="command">
                    <b>
                        <strong>
                            <center><%=AppSetting.REPORT_INSTANSI_ALAMAT%></center>
                        </strong>
                    </b>
                </td>
            </tr>
            <tr>
                <td height="<%=height%>" valign="middle" colspan="<%=col%>" class="command">
                </td>
            </tr>
            
            <tr align="left" valign="top">
                <%if(typeSearch.equals("1")){%>
                <td height="<%=height%>" valign="middle" colspan="<%=col%>" class="command">
                    <b>
                        <strong>
                            <center>REPORT KETETAPAN HARIAN PENERANGAN JALAN <%=tglawal%> S/D <%=tglakhir%></center>
                        </strong>
                    </b>
                </td>
                <%}else if(typeSearch.equals("2")){%>
                <td height="<%=height%>" valign="middle" colspan="<%=col%>" class="command">
                    <b>
                        <strong>
                            <center>REPORT KETETAPAN BULANAN PENERANGAN JALAN <%=indoMonth[Integer.valueOf(blnBulan)-1]%> TAHUN <%=blnTahun%></center>
                        </strong>
                    </b>
                </td>
                <%}else if(typeSearch.equals("3")){%>
                <td height="<%=height%>" valign="middle" colspan="<%=col%>" class="command">
                    <b>
                        <strong>
                            <center>REPORT KETETAPAN TAHUNAN PENERANGAN JALAN <%=tahun %></center>
                        </strong>
                    </b>
                </td>
                <%}else if(typeSearch.equals("4")){%>
                <td height="<%=height%>" valign="middle" colspan="<%=col%>" class="command">
                    <b>
                        <strong>
                            <center>REPORT KETETAPAN JATUH TEMPO BULAN PENERANGAN JALAN <%=indoMonth[Integer.valueOf(blnBulan)-1]%> TAHUN <%=blnTahun%></center>
                        </strong>
                    </b>
                </td>
                <%}else {%>
                    <td height="<%=height%>" valign="middle" colspan="<%=col%>" class="command">
                        <b>
                            <strong>
                                <center>REPORT KETETAPAN PENERANGAN JALAN</center>
                            </strong>
                        </b>
                    </td>
                <%}%>
            </tr>
        </table>
         <%=drawListDataPaymentPBBDispenda(0, listAlltagihan, 0)%>
    </body>
</html>
<%response.setHeader("Content-Disposition","attachment;filename=Laporan Penerangan Jalan Ketetapan.xls"); %>