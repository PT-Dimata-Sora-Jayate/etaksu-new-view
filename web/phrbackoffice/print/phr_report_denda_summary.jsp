<%@page import="com.dimata.webclient.AppSetting"%>
<%@page import="com.dimata.wpupload.entity.esptpd.PstReklameSkpdMain"%>
<%@page import="com.dimata.wpupload.entity.esptpd.PstESPTPD"%>
<%@page import="com.dimata.wpupload.entity.esptpd.ESPTPD"%>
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

        ControlList ctrlist = new ControlList();

        ctrlist.setAreaWidth("100%");
        ctrlist.setListStyle("listgen");
        ctrlist.setTitleStyle("tableheader");
        ctrlist.setCellStyle("cellStyle");
        ctrlist.setHeaderStyle("tableheader");
        ctrlist.setBorder(1);
        
        ctrlist.addHeader("No", "200px");
        ctrlist.addHeader("NPWPD", "200px");
        ctrlist.addHeader("NAMA WP", "200px");
        ctrlist.addHeader("KETETAPAN", "200px");
        ctrlist.addHeader("PAJAK", "200px");
        ctrlist.addHeader("REALISASI", "200px");
        ctrlist.addHeader("TUNGGAKAN", "200px");
        
        if (iCommand != Command.EDIT) {
            ctrlist.setLinkRow(0);
        }
        
        ctrlist.setLinkSufix("");
        Vector lstData = ctrlist.getData();
        ctrlist.reset();

        int index = -1;
        int count=0;
        Vector rowx = new Vector(1, 1);

        double vol =0.0;
        double total =0.0;
        double realisasi = 0.0;
        double piutang = 0.0;
        
        
        for (int i = 0; i < objectClass.size(); i++) {
            HashMap<String,String> data = (HashMap) objectClass.get(i);
            
            total += Double.valueOf(""+data.get("TAGIHAN"));
            realisasi += Double.valueOf(""+data.get("JMLHBAYAR"));
            piutang += Double.valueOf(""+data.get("PIUTANG"));

            count=count+1;
            rowx = new Vector(1, 1);
            
            rowx.add(""+count);//1
            rowx.add(""+data.get("NPWPD"));//2
            rowx.add(""+data.get("NAMABADAN"));//2
            rowx.add(""+data.get("NMPAJAK"));//3
            rowx.add(""+FRMHandler.userFormatStringDecimal(Double.valueOf(""+data.get("TAGIHAN"))));//4
            rowx.add(""+FRMHandler.userFormatStringDecimal(Double.valueOf(""+data.get("JMLHBAYAR"))));//4
            rowx.add(""+FRMHandler.userFormatStringDecimal(Double.valueOf(""+data.get("PIUTANG"))));//4

            lstData.add(rowx);
        }
        rowx = new Vector(1, 1);
        
        rowx.add("");//1
        rowx.add("");//2
        rowx.add("");//3
        rowx.add("<b>Total</b>");//9
        rowx.add(""+FRMHandler.userFormatStringDecimal(total));//6
        rowx.add(""+FRMHandler.userFormatStringDecimal(realisasi));//7
        rowx.add(""+FRMHandler.userFormatStringDecimal(piutang));//8
        
        lstData.add(rowx);
        
        
        return ctrlist.draw();
    }
%>

<% 
    String tglawal = FRMQueryString.requestString(request,"schDateFrom");
    String tglakhir = FRMQueryString.requestString(request,"schDateTo");
    String jenisPajak = FRMQueryString.requestString(request,"schJenisPajak");
    String[] jenisDokumens = request.getParameterValues("schDocType");
    String abtJenis = FRMQueryString.requestString(request,"schAbtJenis");
    String statusRek = FRMQueryString.requestString(request,"schStatusRek");
    String jenisUsaha = FRMQueryString.requestString(request,"schJenisUsaha");
    String blnBulan = FRMQueryString.requestString(request,"schBulanBln");
    String blnTahun = FRMQueryString.requestString(request,"schTahunBln");
    String tahun = FRMQueryString.requestString(request,"schTahun");
    String jthBulan = FRMQueryString.requestString(request,"schJthBulan");
    String jthTahun = FRMQueryString.requestString(request,"schJthTahun");
    String searchRangeThAwal = FRMQueryString.requestString(request,"searchRangeThAwal");
    String searchRangeThAkhir = FRMQueryString.requestString(request,"searchRangeThAkhir");
        
    String typeSearch = FRMQueryString.requestString(request,"typeSearch");
    String randomSearch = FRMQueryString.requestString(request,"randomsearch");
    String baseOn = FRMQueryString.requestString(request,"baseOn");
    String multiSearch = FRMQueryString.requestString(request,"multisearch");
    /*data table payment*/
    
    String whereClause =" ";
    
    String perHari = "";
    if(!tglawal.equals("0") && !tglakhir.equals("0") && typeSearch.equals("1")){
        if(baseOn.equals("0")){
            perHari += " AND tgh.`MASA_PAJAK` BETWEEN MONTH('"+tglawal+"') AND MONTH('"+tglakhir+"') \n"; 
            perHari += " AND tgh.`TAHUN_PAJAK` BETWEEN YEAR('"+tglawal+"') AND YEAR('"+tglakhir+"') "; 
        }else{
            perHari += " AND tgh.`TGL_INPUT` BETWEEN '"+tglawal+"' AND '"+tglakhir+" 23:59:59' ";
        }
    }
    
    if (randomSearch == null){
        whereClause += perHari;              
    }else{
        whereClause +=" AND (nm."+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NPWPD]+" like '%"+randomSearch+"%'";
        whereClause +=" or nm."+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NAMA_BADAN]+" like '%"+randomSearch+"%'";
        whereClause +=" or nm."+PstNamaBadan.fieldNames[PstNamaBadan.FLD_KODE_JENIS_WP]+" like '%"+randomSearch+"%'";
        whereClause += ")";
        whereClause += perHari; 
    }
    
    String whereClause2 ="1=1 GROUP BY BADAN_ID";
    String WeCategory = " "+whereClause;
    WeCategory +=" And tgh."+PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_PAJAK]+"="+AppSetting.TYPE_REPORT_PHR;
//        if(jenisPajak != ""){
//           WeCategory +=" And "+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_PAJAK]+"="+jenisPajak;
//        }
    if(jenisDokumens != null){
        String doc = "";
        for (int i = 0; i < jenisDokumens.length; i++) {
            if(i == jenisDokumens.length-1){
                doc +=jenisDokumens[i];
            }else{
                doc +=jenisDokumens[i]+",";
            }

        }
        WeCategory +=" And tgh."+PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_LAPORAN]+" IN ("+doc+") ";
    }if(abtJenis != "") {
       WeCategory += " And nm."+PstNamaBadan.fieldNames[PstNamaBadan.FLD_ABT_JENIS_ID]+"="+abtJenis;
    }
//        if(statusRek != "" && statusRek.equals("3") && jenisPajak.equals(""+AppSetting.TYPE_REPORT_REKLAME)) {
//           WeCategory += " AND "+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_STATUS]+"="+statusRek+"";
//        }else if(statusRek != "" && jenisPajak.equals(""+AppSetting.TYPE_REPORT_REKLAME)){
//            WeCategory += " And "+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_JENIS_PERMOHONAN]+"="+statusRek+"";
//            WeCategory += " AND "+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_STATUS]+"!=3";
//        }
    if(jenisUsaha != ""){
        WeCategory += " And nm."+PstNamaBadan.fieldNames[PstNamaBadan.FLD_KODE_JENIS_USAHA]+"="+jenisUsaha;
    }if(blnBulan != "" && blnTahun != "" && typeSearch.equals("2")){
        if(baseOn.equals("0")){
            WeCategory += " And (tgh."+PstESPTPD.fieldNames[PstESPTPD.FLD_MASA_PAJAK]+"='"+blnBulan+"'";
            WeCategory += " And tgh."+PstESPTPD.fieldNames[PstESPTPD.FLD_TAHUN_PAJAK]+"='"+blnTahun+"')"; 
        }else{
            WeCategory += " And (MONTH(tgh."+PstESPTPD.fieldNames[PstESPTPD.FLD_TGL_INPUT]+") = '"+blnBulan+"'";
            WeCategory += " And YEAR(tgh."+PstESPTPD.fieldNames[PstESPTPD.FLD_TGL_INPUT]+") = '"+blnTahun+"')";
        }
    }if(tahun != "" && typeSearch.equals("3")){
        if(baseOn.equals("0")){
            WeCategory += " And (tgh."+PstESPTPD.fieldNames[PstESPTPD.FLD_TAHUN_PAJAK]+"='"+tahun+"')"; 
        }else{
            WeCategory += " And YEAR(tgh."+PstESPTPD.fieldNames[PstESPTPD.FLD_TGL_INPUT]+") = '"+tahun+"'";
        }
    }if(searchRangeThAwal != "" && searchRangeThAkhir != "" && typeSearch.equals("5")){
        if(baseOn.equals("0")){
            WeCategory += " And tgh."+PstESPTPD.fieldNames[PstESPTPD.FLD_TAHUN_PAJAK]+" BETWEEN '"+searchRangeThAwal+"' AND '"+searchRangeThAkhir+"' ";
        }else{
            WeCategory += " And YEAR(tgh."+PstESPTPD.fieldNames[PstESPTPD.FLD_TGL_INPUT]+") BETWEEN '"+searchRangeThAwal+"' AND '"+searchRangeThAkhir+"' ";
        }
    }
    String wrJthTempo = typeSearch+","+jthBulan+","+jthTahun;
//    WeCategory += " GROUP BY BADAN_ID";
    String order = "NPWPD ASC";
    Vector listPiutangSummary = PstViewBelumBayar.listDendaBadan(0,0, whereClause2,WeCategory, order,wrJthTempo);
    
%>
<%@ page contentType="application/x-msexcel" %>
<%
    int col = 7;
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
                            <center>REPORT DENDA HARIAN PHR <%=tglawal%> S/D <%=tglakhir%></center>
                        </strong>
                    </b>
                </td>
                <%}else if(typeSearch.equals("2")){%>
                <td height="<%=height%>" valign="middle" colspan="<%=col%>" class="command">
                    <b>
                        <strong>
                            <center>REPORT DENDA BULANAN PHR <%=indoMonth[Integer.valueOf(blnBulan)-1]%> TAHUN <%=blnTahun%></center>
                        </strong>
                    </b>
                </td>
                <%}else if(typeSearch.equals("3")){%>
                <td height="<%=height%>" valign="middle" colspan="<%=col%>" class="command">
                    <b>
                        <strong>
                            <center>REPORT DENDA TAHUNAN PHR <%=tahun %></center>
                        </strong>
                    </b>
                </td>
                <%}else if(typeSearch.equals("4")){%>
                <td height="<%=height%>" valign="middle" colspan="<%=col%>" class="command">
                    <b>
                        <strong>
                            <center>REPORT DENDA JATUH TEMPO PHR BULAN <%=indoMonth[Integer.valueOf(blnBulan)-1]%> TAHUN <%=blnTahun%></center>
                        </strong>
                    </b>
                </td>
                <%}else if(typeSearch.equals("5")){%>
                <td height="<%=height%>" valign="middle" colspan="<%=col%>" class="command">
                    <b>
                        <strong>
                            <center>REPORT DENDA JATUH TEMPO PHR TAHUN <%=searchRangeThAwal%> SAMPAI <%=searchRangeThAkhir%></center>
                        </strong>
                    </b>
                </td>
                <%}else{%>
                <td height="<%=height%>" valign="middle" colspan="<%=col%>" class="command">
                    <b>
                        <strong>
                            <center>REPORT DENDA PHR</center>
                        </strong>
                    </b>
                </td>
                <%}%>
            </tr>
        </table>
         <%=drawListDataPaymentPBBDispenda(0, listPiutangSummary, 0)%>
    </body>
</html>
<%response.setHeader("Content-Disposition","attachment;filename=Laporan Denda PHR.xls"); %>