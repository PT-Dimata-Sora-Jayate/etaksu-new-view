<%-- 
    Document   : report_piutangbadan_excel
    Created on : Jul 7, 2015, 2:43:30 PM
    Author     : dimata005
--%>

<%@page import="org.json.JSONObject"%>
<%@page import="com.dimata.wpupload.entity.esptpd.PstESPTPD"%>
<%@page import="com.dimata.wpupload.entity.esptpd.PstESPTPD"%>
<%@page import="com.dimata.wpupload.entity.wpnamabadan.Subjenisusaha"%>
<%@page import="com.dimata.wpupload.entity.wpnamabadan.PstSubjenisusaha"%>
<%@page import="com.dimata.wpupload.entity.esptpd.ViewDenda"%>
<%@page import="com.dimata.wpupload.entity.esptpd.PstViewDenda"%>
<%@page import="com.dimata.wpupload.entity.piutang.Piutang"%>
<%@page import="com.dimata.wpupload.entity.esptpd.PstViewPembayaran"%>
<%@page import="java.text.DecimalFormat"%>
<%@page import="com.dimata.wpupload.entity.wpnamabadan.NamaBadan"%>
<%@page import="com.dimata.wpupload.entity.wpnamabadan.PstNamaBadan"%>
<%@page import="com.dimata.wpupload.entity.esptpd.ViewSudahBayar"%>
<%@page import="com.dimata.wpupload.entity.esptpd.PstViewSudahBayar"%>
<%-- 
    Document   : payment_pbb
    Created on : May 19, 2015, 7:05:00 PM
    Author     : dimata005
--%>
<%@page import="com.dimata.dtaxintegration.entity.payment.PaymentPbb"%>
<%@page import="com.dimata.dtaxintegration.entity.payment.PstPaymentPbb"%>
<%-- 
    Document   : payment_phr
    Created on : May 19, 2015, 7:00:57 PM
    Author     : dimata005
--%>

<%@page import="java.text.SimpleDateFormat"%>
<%@page import="com.dimata.dtaxintegration.session.DTaxIntegrationMonitor"%>
<%@page import="com.dimata.dtaxintegration.entity.payment.PaymentPhr"%>
<%@page import="com.dimata.dtaxintegration.entity.payment.PstPaymentPhr"%>
<%@page import="com.dimata.dtaxintegration.entity.inquery.Payment"%>
<%@page import="com.dimata.webclient.EchoLaporanPaymentDetail"%>
<%@page import="com.dimata.dtaxintegration.entity.laporan.LaporanPayment"%>
<%-- 
    Document   : report_bbm_summary
    Created on : May 1, 2015, 10:06:28 AM
    Author     : dimata005
--%>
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

    public String drawListDataPaymentPBBDispenda(List objectClass) {

        ControlList ctrlist = new ControlList();

        ctrlist.setAreaWidth("100%");
        ctrlist.setListStyle("listgen");
        ctrlist.setTitleStyle("tableheader");
        ctrlist.setCellStyle("cellStyle");
        ctrlist.setHeaderStyle("tableheader");
        ctrlist.setBorder(1);
        
        ctrlist.addHeader("No", "200px");//1
        ctrlist.addHeader("NPWPD", "200px");//2
        ctrlist.addHeader("Nama Usaha", "200px");//1
        ctrlist.addHeader("Jenis Usaha", "200px");//3
        ctrlist.addHeader("Potensi", "200px");//4
        ctrlist.addHeader("Realisasi", "200px");//5
        ctrlist.addHeader("Piutang", "200px");//6
        
        ctrlist.setLinkSufix("");
        Vector lstData = ctrlist.getData();
        ctrlist.reset();

        int index = -1;
        int count=0;
        Vector rowx = new Vector(1, 1);
        double jmlpotensi = 0.0;
        double jmlrealisasi = 0.0;
        double jmlpiutang = 0.0;
        
        
        try {
            for (int i = 0; i < objectClass.size(); i++) {
                JSONObject dataPelaporan = (JSONObject) objectClass.get(i);
                count=count+1;
                rowx = new Vector(1, 1);

                jmlpotensi = jmlpotensi + Double.valueOf(""+dataPelaporan.get("potensi"));
                jmlrealisasi = jmlrealisasi + Double.valueOf(""+dataPelaporan.get("realisasi"));
                jmlpiutang = jmlpiutang + Double.valueOf(""+dataPelaporan.get("piutang"));

                rowx.add(""+count);//1
                rowx.add(""+dataPelaporan.get("npwpd"));//2
                rowx.add(""+dataPelaporan.get("nama"));//3
                rowx.add(""+dataPelaporan.get("namajnsusaha"));//4
                rowx.add(""+ FRMHandler.userFormatStringDecimal(Double.valueOf(""+dataPelaporan.get("potensi"))));//5
                rowx.add(""+ FRMHandler.userFormatStringDecimal(Double.valueOf(""+dataPelaporan.get("realisasi"))));//6
                rowx.add(""+ FRMHandler.userFormatStringDecimal(Double.valueOf(""+dataPelaporan.get("piutang"))));//7

                lstData.add(rowx);
            }
        } catch (Exception e) {
            rowx.add(""+e.getMessage());
            rowx.add("");
            rowx.add("");
            rowx.add("");
            rowx.add("");
            rowx.add("");
        }
        rowx = new Vector(1, 1);
        
        rowx.add("");//1
        rowx.add("");//2
        rowx.add("");//3
        rowx.add("<b>Total</b>");//4
        rowx.add(""+FRMHandler.userFormatStringDecimal(jmlpotensi));//5
        rowx.add(""+FRMHandler.userFormatStringDecimal(jmlrealisasi));//6
        rowx.add(""+FRMHandler.userFormatStringDecimal(jmlpiutang));//7
        
        lstData.add(rowx);
        
        
        return ctrlist.draw();
    }
%>

<% 
    //proses yang tidak akan ditampilkan hanya diserver side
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
    String shortBy = FRMQueryString.requestString(request,"searchpiutang");
    
    String whereClause = "";
    if(!tglawal.equals("0") && !tglakhir.equals("0") && typeSearch.equals("1")){
        whereClause += " And `TGL_INPUT` BETWEEN '"+tglawal+"' AND '"+tglakhir+" 23:59:59' "; 
    }
    
    String WeCategory = " "+whereClause;
    if(jenisPajak != ""){
       WeCategory +=" And `view_all_simpatda`.`TYPE_PAJAK` ="+jenisPajak;
    }if(jenisDokumen != ""){
        WeCategory +=" And view_all_simpatda.TYPE_LAPORAN ="+jenisDokumen;
    }if(abtJenis != "") {
       WeCategory += " And view_all_simpatda.ABT_JENIS ="+abtJenis;
    }if(jenisUsaha != ""){
        WeCategory += " And view_all_simpatda.KODE_PAJAK ="+jenisUsaha;
    }if(blnBulan != "" && blnTahun != "" && typeSearch.equals("2")){
        WeCategory += " And ( view_all_simpatda.MASA_PAJAK ='"+blnBulan+"'";
        WeCategory += " And view_all_simpatda.TAHUN_PAJAK ='"+blnTahun+"')";
    }if(tahun != "" && typeSearch.equals("3")){
        WeCategory += " And view_all_simpatda.TAHUN_PAJAK = "+tahun;
    }

    //group by
    String order = "";
    order = "GROUP BY `view_all_simpatda`.`BADAN_ID`";  
    List <JSONObject> dataTagihan = new AbstractList<JSONObject>() {
        @Override
        public JSONObject get(int index) {
            throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
        }

        @Override
        public int size() {
            throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
        }
    };
    dataTagihan = PstViewPembayaran.getAllPajakTagihanDenda(0, 0, WeCategory, order, "");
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
                            REPORT PIUTANG PERBADAN USAHA TAGIHAN HARIAN <%=tglawal%> S/D <%=tglakhir%>
                            </strong>
                        </b>
                    </td>
                    <%}else if(typeSearch.equals("2")){%>
                    <td height="14" valign="middle" colspan="3" class="command">
                        <b>
                            <strong>
                                REPORT PIUTANG PERBADAN USAHA BULANAN <%=indoMonth[Integer.valueOf(blnBulan)-1]%> TAHUN <%=blnTahun%>
                            </strong>
                        </b>
                    </td>
                    <%}else if(typeSearch.equals("3")){%>
                    <td height="14" valign="middle" colspan="3" class="command">
                        <b>
                            <strong>
                                REPORT PIUTANG PERBADAN USAHA TAGIHAN TAHUNAN <%=tahun %>
                            </strong>
                        </b>
                    </td>
                    <%}else if(typeSearch.equals("4")){%>
                    <td height="14" valign="middle" colspan="3" class="command">
                        <b>
                            <strong>
                                REPORT PIUTANG PERBADAN USAHA TAGIHAN JATUH TEMPO BULAN <%=indoMonth[Integer.valueOf(blnBulan)-1]%> TAHUN <%=blnTahun%>
                            </strong>
                        </b>
                    </td>
                    <%}else{%>
                    <td height="14" valign="middle" colspan="3" class="command">
                        <b>
                            <strong>
                                REPORT PIUTANG PERBADAN USAHA GLOBAL
                            </strong>
                        </b>
                    </td>
                    <%}%>
                </tr>
        </table>
         <%=drawListDataPaymentPBBDispenda(dataTagihan)%>
    </body>
</html>
