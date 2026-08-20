<%-- 
    Document   : report_pbb_excel
    Created on : Jul 7, 2015, 2:43:30 PM
    Author     : dimata005
--%>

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
	    "Desember"};
%>
<%!//proses yang akan ditampilkan

    public String drawListDataPaymentPBBDispenda(int iCommand, Vector objectClass, long gradeId) {
        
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
	    "Desember"};

        ControlList ctrlist = new ControlList();

        ctrlist.setAreaWidth("100%");
        ctrlist.setListStyle("listgen");
        ctrlist.setTitleStyle("tableheader");
        ctrlist.setCellStyle("cellStyle");
        ctrlist.setHeaderStyle("tableheader");
        ctrlist.setBorder(1);
        
        ctrlist.addHeader("No", "200px");//1
        ctrlist.addHeader("NPWPD", "200px");//2
        ctrlist.addHeader("NO TAGIHAN", "200px");//3
        ctrlist.addHeader("TANGGAL BAYAR", "200px");//4
        ctrlist.addHeader("NAMA BADAN", "200px");//5
        ctrlist.addHeader("JENIS USAHA", "200px");//5
        ctrlist.addHeader("BULAN", "200px");//6
        ctrlist.addHeader("TAHUN", "200px");//7
        ctrlist.addHeader("PAJAK", "200px");//8
        ctrlist.addHeader("DENDA", "200px");//9
        ctrlist.addHeader("TOTAL HARUS BAYAR", "200px");//10
        ctrlist.addHeader("TOTAL BAYAR", "200px");//11
        ctrlist.addHeader("STATUS", "200px");//12
        
        if (iCommand != Command.EDIT) {
            ctrlist.setLinkRow(0);
        }
        
        ctrlist.setLinkSufix("");
        Vector lstData = ctrlist.getData();
        ctrlist.reset();

        int index = -1;
        int count=0;
        Vector rowx = new Vector(1, 1);
        double total=0.0;
        double pokok = 0.0;
        double denda = 0.0;
        double total_bayar = 0.0;
        
        
        for (int i = 0; i < objectClass.size(); i++) {
            HashMap<String,String> data = (HashMap) objectClass.get(i);

            total = total + Double.valueOf(data.get("hrsbayar"));
            count=count+1;
            rowx = new Vector(1, 1);
            
            rowx.add(""+count);//1
            rowx.add(""+data.get("npwpd"));//2
            rowx.add(""+data.get("kodesptpd"));//3
            rowx.add(""+data.get("tglbayar"));//4
            rowx.add(""+data.get("namabadan"));
            rowx.add(""+data.get("jenisusaha"));//6

            rowx.add(""+indoMonth[Integer.parseInt(data.get("bulan"))-1]);//7
            rowx.add(""+data.get("tahun"));//8
            double jmhpajak = Double.valueOf(data.get("jmlhpajak")) + Double.valueOf(data.get("services"));
            pokok = pokok + jmhpajak;
            rowx.add(""+ FRMHandler.userFormatStringDecimal(jmhpajak));//9
            rowx.add(""+ FRMHandler.userFormatStringDecimal(Double.valueOf(data.get("denda"))));//10
            denda =  denda + Double.valueOf(data.get("denda"));
            rowx.add(""+ FRMHandler.userFormatStringDecimal(Double.valueOf(data.get("hrsbayar"))));//11

            //get total bayar and Status
            Vector listDataSdhBayar = PstPaymentPhrforOpenPhr.list(0, 0, PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_NOID]+"="+data.get("KODEESPTPD")+"", "");
            if (listDataSdhBayar.size() > 0) {
                PaymentPhrforOpenPhr entPaymentPhrforOpenPhr = (PaymentPhrforOpenPhr)listDataSdhBayar.get(0);
                rowx.add(FRMHandler.userFormatStringDecimal(Double.valueOf(data.get("JMLHBAYAR"))));//12
                if(entPaymentPhrforOpenPhr.getStatusReversal()==0){
                    rowx.add("Sudah Bayar");//12
                }else if (entPaymentPhrforOpenPhr.getStatusReversal()==1){
                    rowx.add("Riversal");//12
                }
                total_bayar = total_bayar + entPaymentPhrforOpenPhr.getTagihan();
            }else{
                rowx.add("0");//12
                rowx.add("Belum Bayar");//12
            }
            
            lstData.add(rowx);
        }
        rowx = new Vector(1, 1);
        
        rowx.add("");//1
        rowx.add("");//2
        rowx.add("");//3
        rowx.add("");//4
        rowx.add("");//5
        rowx.add("");//6
        rowx.add("");//7
        rowx.add("<b>Total</b>");//8
        rowx.add(""+FRMHandler.userFormatStringDecimal(pokok));//9
        rowx.add(""+FRMHandler.userFormatStringDecimal(denda));//10
        rowx.add(""+FRMHandler.userFormatStringDecimal(total));//11
        rowx.add(""+FRMHandler.userFormatStringDecimal(total_bayar));//12
        rowx.add("");//13
        
        lstData.add(rowx);
        
        
        return ctrlist.draw();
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

    String typeSearch = FRMQueryString.requestString(request,"typeSearch");
    
    String whereClause = " 1=1 ";
    if(!tglawal.equals("0") && !tglakhir.equals("0") && typeSearch.equals("1")){
        whereClause += " AND VESD.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_TGL_INPUT]+"` BETWEEN '"+tglawal+"' AND '"+tglakhir+" 23:59:59' "; 
    }
    String WeCategory = " "+whereClause;
    if(jenisPajak != ""){
       WeCategory +=" And "+PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_PAJAK]+"="+jenisPajak;
    }if(jenisDokumen != ""){
        WeCategory +=" And "+PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_LAPORAN]+"="+jenisDokumen;
    }if(abtJenis != "") {
       WeCategory += " And "+PstNamaBadan.fieldNames[PstNamaBadan.FLD_ABT_JENIS_ID]+"="+abtJenis;
    }if(statusRek != "" && statusRek.equals("3") && jenisPajak.equals(""+AppSetting.TYPE_REPORT_REKLAME)) {
       WeCategory += " AND "+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_STATUS]+"="+statusRek+"";
    }else if(statusRek != "" && jenisPajak.equals(""+AppSetting.TYPE_REPORT_REKLAME)){
        WeCategory += " And "+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_JENIS_PERMOHONAN]+"="+statusRek+"";
         WeCategory += " AND "+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_STATUS]+"!=3";
    }if(jenisUsaha != ""){
        WeCategory += " And "+PstNamaBadan.fieldNames[PstNamaBadan.FLD_KODE_JENIS_USAHA]+"="+jenisUsaha;
    }if(jenisUsaha != ""){
        WeCategory += " And "+PstNamaBadan.fieldNames[PstNamaBadan.FLD_KODE_JENIS_USAHA]+"="+jenisUsaha;
    }if(blnBulan != "" && blnTahun != "" && typeSearch.equals("2")){
        WeCategory += " And ("+PstESPTPD.fieldNames[PstESPTPD.FLD_MASA_PAJAK]+"='"+blnBulan+"'";
        WeCategory += " And "+PstESPTPD.fieldNames[PstESPTPD.FLD_TAHUN_PAJAK]+"='"+blnTahun+"')";
    }if(tahun != "" && typeSearch.equals("3")){
        WeCategory += " And "+PstESPTPD.fieldNames[PstESPTPD.FLD_TAHUN_PAJAK]+"="+tahun;
    }  
    WeCategory += " And VESD."+PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_ID_ESPTPD]+" NOT IN ( SELECT `"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_NOID]+"` FROM `"+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"`)";
    String wrJthTempo = typeSearch+","+jthBulan+","+jthTahun;
    Vector listAlltagihan = new Vector();
    listAlltagihan = PstESPTPD.listJoinNamaBadan(0, 0, WeCategory, "",wrJthTempo);
    
%>
<%@ page contentType="application/x-msexcel" %>
<html>
    <head>
        <meta charset="UTF-8">
        <title>Report</title>
    </head>
    <body class="skin-blue">
        <table width="100%" cellspacing="0" cellpadding="3">
                <tr align="left" valign="top">
                    <%if(typeSearch.equals("1")){%>
                    <td height="14" valign="middle" colspan="3" class="command">
                        <b>
                            <strong>
                            REPORT TAGIHAN HARIAN <%=tglawal%> S/D <%=tglakhir%>
                            </strong>
                        </b>
                    </td>
                    <%}else if(typeSearch.equals("2")){%>
                    <td height="14" valign="middle" colspan="3" class="command">
                        <b>
                            <strong>
                                REPORT TAGIHAN BULANAN <%=indoMonth[Integer.valueOf(blnBulan)-1]%> TAHUN <%=blnTahun%>
                            </strong>
                        </b>
                    </td>
                    <%}else if(typeSearch.equals("3")){%>
                    <td height="14" valign="middle" colspan="3" class="command">
                        <b>
                            <strong>
                                REPORT TAGIHAN TAHUNAN <%=tahun %>
                            </strong>
                        </b>
                    </td>
                    <%}else if(typeSearch.equals("4")){%>
                    <td height="14" valign="middle" colspan="3" class="command">
                        <b>
                            <strong>
                                REPORT TAGIHAN JATUH TEMPO BULAN <%=indoMonth[Integer.valueOf(blnBulan)-1]%> TAHUN <%=blnTahun%>
                            </strong>
                        </b>
                    </td>
                    <%}%>
                </tr>
        </table>
         <%=drawListDataPaymentPBBDispenda(0, listAlltagihan, 0)%>
    </body>
</html>
