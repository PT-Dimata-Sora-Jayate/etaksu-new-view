<%-- 
    Document   : report_pbb_excel
    Created on : Jul 7, 2015, 2:43:30 PM
    Author     : 2017-132
--%>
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
        ctrlist.addHeader("Tanggal Bayar", "200px");//2
        ctrlist.addHeader("No Tagihan", "200px");//2
        ctrlist.addHeader("Nama Usaha", "200px");//3
        ctrlist.addHeader("Jenis Usaha", "200px");//3
        ctrlist.addHeader("NPWPD", "200px");//4
        ctrlist.addHeader("Masa Pajak", "200px");//5
        ctrlist.addHeader("Tahun Pajak", "200px");//6
        ctrlist.addHeader("Pokok", "200px");//7
        ctrlist.addHeader("Denda", "200px");//7
        ctrlist.addHeader("JUMLAH_BAYAR", "200px");//9
        ctrlist.addHeader("Keterangan", "200px");//10
        
        if (iCommand != Command.EDIT) {
            ctrlist.setLinkRow(0);
        }
        
        ctrlist.setLinkSufix("");
        Vector lstData = ctrlist.getData();
        Vector lstLinkData = ctrlist.getLinkData();
        ctrlist.reset();

        int index = -1;
        int count=0;
        Vector rowx = new Vector(1, 1);
        double total=0.0;
        double pokok = 0.0;
        double denda = 0.0;
        
        
        for (int i = 0; i < objectClass.size(); i++) {
            HashMap<String,String> data = (HashMap) objectClass.get(i);

            count=count+1;
            rowx = new Vector(1, 1);
            
            rowx.add(""+count);//1
            rowx.add(""+data.get("TANGGAlBAYAR"));//2
            rowx.add(""+data.get("KODEESPTPD"));//3
            rowx.add(""+data.get("NAMABADAN"));//4
            rowx.add(""+data.get("JENISUSAHA"));//5
            
            rowx.add(""+data.get("NPWPD"));//4
            rowx.add(""+indoMonth[Integer.parseInt(data.get("MASAPAJAK"))-1]);//6
            rowx.add(""+ data.get("TAHUNPAJAK"));

            double jmhpajak = Double.valueOf(data.get("JMLHSERVICES")) + Double.valueOf(data.get("JMLHPAJAK"));
            pokok = pokok + jmhpajak;
            rowx.add(""+ FRMHandler.userFormatStringDecimal(jmhpajak));
            rowx.add(""+ FRMHandler.userFormatStringDecimal(Double.valueOf(""+data.get("DENDA"))));
            denda = denda + Double.valueOf(""+data.get("DENDA"));
            rowx.add(""+ FRMHandler.userFormatStringDecimal(Double.valueOf(""+data.get("JUMLAHBAYAR"))));
            total = total + Double.valueOf(""+data.get("JUMLAHBAYAR"));
            rowx.add(""+ data.get("KETERANGAN"));
            
            lstData.add(rowx);
        }
        rowx = new Vector(1, 1);
        
        rowx.add("");//1
        rowx.add("");//2
        rowx.add("");//3
        rowx.add("");//4
        rowx.add("");//5
        rowx.add("");//5
        rowx.add("<b>Total</b>");//6
        rowx.add(""+FRMHandler.userFormatStringDecimal(pokok));//7
        rowx.add(""+FRMHandler.userFormatStringDecimal(denda));//8
        rowx.add(""+FRMHandler.userFormatStringDecimal(total));//9
        rowx.add("");//10
        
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
    String typeBayar = FRMQueryString.requestString(request,"schJenisPembayaraan");
    String jthBulan = FRMQueryString.requestString(request,"schJthBulan");
    String jthTahun = FRMQueryString.requestString(request,"schJthTahun");

    String typeSearch = FRMQueryString.requestString(request,"typeSearch");

    /* get record to display */
    String whereClause = " 1=1 ";
    if(!tglawal.equals("0") && !tglakhir.equals("0") && typeSearch.equals("1")){
        whereClause += " AND "+PstESPTPD.TBL_ESPTPD+".`TGL_INPUT` BETWEEN '"+tglawal+"' AND '"+tglakhir+" 23:59:59' "; 
    }   
    String WeCategory = " "+whereClause;
    if(jenisPajak != ""){
       WeCategory +=" And "+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_PAJAK]+"="+jenisPajak;
    }if(jenisDokumen != ""){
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
        WeCategory += " And ("+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_MASA_PAJAK]+"='"+blnBulan+"'";
        WeCategory += " And "+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_TAHUN_PAJAK]+"='"+blnTahun+"')";
    }if(tahun != "" && typeSearch.equals("3")){
        WeCategory += " And "+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_TAHUN_PAJAK]+"="+tahun;
    }if(typeBayar != "" ){
        WeCategory += " And "+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"."+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_TYPE_BAYAR]+"='"+typeBayar+"'";
    }

    WeCategory += "  AND `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_STATUS_DOC]+"` <> 2";
    /*data table payment*/
    String wrJthTempo = typeSearch+","+jthBulan+","+jthTahun;
    Vector Listsudahbayar = new Vector();
    Listsudahbayar = PstViewSudahBayar.listAllSudahBayar(0, 0,WeCategory,"",wrJthTempo);
    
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
                            REPORT SUDAH BAYAR HARIAN <%=tglawal%> S/D <%=tglakhir%>
                            </strong>
                        </b>
                    </td>
                    <%}else if(typeSearch.equals("2")){%>
                    <td height="14" valign="middle" colspan="3" class="command">
                        <b>
                            <strong>
                                REPORT SUDAH BAYAR BULANAN <%=indoMonth[Integer.valueOf(blnBulan)-1]%> TAHUN <%=blnTahun%>
                            </strong>
                        </b>
                    </td>
                    <%}else if(typeSearch.equals("3")){%>
                    <td height="14" valign="middle" colspan="3" class="command">
                        <b>
                            <strong>
                                REPORT SUDAH BAYAR TAHUNAN <%=tahun %>
                            </strong>
                        </b>
                    </td>
                    <%}else if(typeSearch.equals("4")){%>
                    <td height="14" valign="middle" colspan="3" class="command">
                        <b>
                            <strong>
                                REPORT SUDAH BAYAR JATUH TEMPO BULAN <%=indoMonth[Integer.valueOf(blnBulan)-1]%> TAHUN <%=blnTahun%>
                            </strong>
                        </b>
                    </td>
                    <%}%>
                </tr>
        </table>
         <%=drawListDataPaymentPBBDispenda(0, Listsudahbayar, 0)%>
    </body>
</html>
