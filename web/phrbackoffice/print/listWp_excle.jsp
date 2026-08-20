<%@page import="com.dimata.webclient.AppSetting"%>
<%@page import="com.dimata.dtaxintegration.entity.payment.PstPaymentPhrforOpenPhr"%>
<%@page import="com.dimata.dtaxintegration.entity.payment.PaymentPhrforOpenPhr"%>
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


<%!//proses yang akan ditampilkan
    public String drawHeader(String kecamatan) {
        String data = "";
        try {
                data +="<br>"+
                "<table width='100%'>"+
                    "<tr>"+
                        "<td colspan='15'><h2>"+AppSetting.REPORT_INSTANSI+"</h2></td>"+
                    "</tr>"+
                    "<tr>"+
                        "<td colspan='15'><h4>"+AppSetting.REPORT_DINAS+"</h2></td>"+
                    "</tr>"+
                    "<tr>"+
                        "<td colspan='15'>"+AppSetting.REPORT_INSTANSI_ALAMAT+"</td>"+
                    "</tr>"+
                    "<tr>"+
                        "<td></td>"+
                    "</tr>"+
                "</table>";
        } catch (Exception e) {
        }
        
        return data;
    }
    public String drawDataListWp(HttpServletRequest request) {
        String jnsPajak = FRMQueryString.requestString(request, "schJenisPajak");
        String tahun = FRMQueryString.requestString(request, "schtahun");
        long schkabupaten = FRMQueryString.requestLong(request, "schkabupaten");
        long schkecamatan = FRMQueryString.requestLong(request, "schkecamatan");
        long schkelurahan = FRMQueryString.requestLong(request, "schkelurahan");
        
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
	    "Desember"};

        ControlList ctrlist = new ControlList();

        ctrlist.setAreaWidth("100%");
        ctrlist.setListStyle("listgen");
        ctrlist.setTitleStyle("tableheader");
        ctrlist.setCellStyle("cellStyle");
        ctrlist.setHeaderStyle("tableheader");
        ctrlist.setBorder(1);
        
        ctrlist.addHeader("NO", "200px");
        ctrlist.addHeader("NPWPD", "200px");
        ctrlist.addHeader("PAJAK", "200px");
        //ctrlist.addHeader("KODE PAJAK", "200px");
        ctrlist.addHeader("NAMA", "200px");
        ctrlist.addHeader("NAMA USAHA", "200px");
        ctrlist.addHeader("ALAMAT", "200px");
        ctrlist.addHeader("ALAMAT USAHA", "200px");
        //ctrlist.addHeader("EMAIL", "200px");
        //ctrlist.addHeader("NO.TELEPON", "200px");
        ctrlist.addHeader("KABUPATEN", "200px");
        //ctrlist.addHeader("KODE KABUPATEN", "200px");
        ctrlist.addHeader("KECAMATAN", "200px");//10
       // ctrlist.addHeader("KODE KECAMATAN", "200px");
        ctrlist.addHeader("KELURAHAN", "200px");
        //ctrlist.addHeader("KODE KELURAHAN", "200px");
        ctrlist.addHeader("BANJAR", "200px");
        //ctrlist.addHeader("KODE BANJAR", "200px");
        //ctrlist.addHeader("NO IJIN", "200px");
        ctrlist.addHeader("JENIS USAHA", "200px");
        //ctrlist.addHeader("KODE JENIS USAHAH", "200px");
        ctrlist.addHeader("TARIF", "200px");
        ctrlist.addHeader("STATUS USAHA", "200px");//20
        //ctrlist.addHeader("KODE STATUS", "200px");
        ctrlist.addHeader("TANGGAL DAFTAR", "200px");
        ctrlist.addHeader("TMT", "200px");

        ctrlist.setLinkSufix("");//
        Vector lstData = ctrlist.getData();
        ctrlist.reset();
        Vector rowx = new Vector(1, 1);

        
        String wrClause = "";
        wrClause += " `"+PstNamaBadan.TBL_NAMABADAN+"`.`"+PstNamaBadan.fieldNames[PstNamaBadan.FLD_PARENT_ID]+"` != 0 ";
        if(schkabupaten != 0){
            wrClause += " AND `"+PstNamaBadan.TBL_NAMABADAN+"`.`"+PstNamaBadan.fieldNames[PstNamaBadan.FLD_KABUPATEN]+"` = '"+schkabupaten+"'";
        }
        if(schkecamatan != 0){
            wrClause += " AND `"+PstNamaBadan.TBL_NAMABADAN+"`.`"+PstNamaBadan.fieldNames[PstNamaBadan.FLD_KECAMATAN]+"` = '"+schkecamatan+"'";
        }
        if(schkelurahan != 0){
            wrClause += " AND `"+PstNamaBadan.TBL_NAMABADAN+"`.`"+PstNamaBadan.fieldNames[PstNamaBadan.FLD_KELURAHAN]+"` = '"+schkelurahan+"'";
        }

        if(!jnsPajak.equals("0")){
            wrClause +=" AND `"+PstNamaBadan.TBL_NAMABADAN+"`.`"+PstNamaBadan.fieldNames[PstNamaBadan.FLD_KODE_JENIS_WP]+"` = "+jnsPajak+"";
        }
        if(!tahun.equals("0")){
            wrClause +=" AND YEAR(`"+PstNamaBadan.TBL_NAMABADAN+"`.`"+PstNamaBadan.fieldNames[PstNamaBadan.FLD_CREATE_DATA]+"`) = '"+tahun+"'";
        }
        //must
        wrClause += " GROUP BY `"+PstNamaBadan.TBL_NAMABADAN+"`.`"+PstNamaBadan.fieldNames[PstNamaBadan.FLD_BADAN_ID]+"` ";

        Vector dataVector = PstNamaBadan.listPrinWp(0, 0, ""+wrClause, "`"+PstNamaBadan.TBL_NAMABADAN+"`.`"+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NPWPD]+"` DESC");
        if(dataVector.size()>0){
            int no = 1;
            for (int i = 0; i < dataVector.size(); i++) {
                HashMap<String,String> dataHash = (HashMap) dataVector.get(i);
                    rowx = new Vector(1, 1);
                    
                    rowx.add(""+no);
                    rowx.add(""+dataHash.get("NPWPD"));
                    rowx.add(""+dataHash.get("JENISPAJAK"));
                    //rowx.add(""+dataHash.get("KODE_JENIS_WP"));
                    rowx.add(""+dataHash.get("NAMA"));
                    rowx.add(""+dataHash.get("NAMA_BADAN"));
                    rowx.add(""+dataHash.get("ALAMAT"));
                    rowx.add(""+dataHash.get("ALAMAT_USAHA"));
                    //rowx.add(""+dataHash.get("EMAIL"));
                    //rowx.add(""+dataHash.get("NOTLP"));
                    rowx.add(""+dataHash.get("NAMA_KAB"));
                    //rowx.add("'"+dataHash.get("KDKAB")+"'");
                    rowx.add(""+dataHash.get("KEC"));//10
                    //rowx.add("'"+dataHash.get("KDKEC")+"'");
                    rowx.add(""+dataHash.get("KEL"));
                    //rowx.add("'"+dataHash.get("KDKEL")+"'");
                    rowx.add(""+dataHash.get("BANJAR"));
                    //rowx.add(""+dataHash.get("KDBANJAR")+"");
                    //rowx.add(""+dataHash.get("NO_IJIN"));
                    rowx.add(""+dataHash.get("JENISUSAHA"));
                    //rowx.add(""+dataHash.get("KDJNSUSAHA"));
                    rowx.add(""+dataHash.get("TARIF"));
                    rowx.add(""+dataHash.get("STATUS"));//20
                    //rowx.add(""+dataHash.get("KDSTATUS"));
                    rowx.add(""+dataHash.get("CREATEDATE"));
                    rowx.add(""+dataHash.get("TMT"));
                    no++;
                    lstData.add(rowx);
            }
        }
        return ctrlist.draw();
    }
%>
<%@ page contentType="application/x-msexcel" %>
<html>
    <head>
        <meta charset="UTF-8">
        <title>Report</title>
    </head>
    <body class="skin-blue">
        <%
        //String wrKecamatan = "";
        //if(!kecamatan.equals("0")){
        //    wrKecamatan += ""+PstKecamatan.fieldNames[PstKecamatan.FLD_KD_KECAMATAN]+"='"+kecamatan+"'";
        //}
//        Vector listKecamatan = PstKecamatan.list(0, 0, ""+wrKecamatan, "");
//        if(listKecamatan.size()>0){
//            for (int i = 0; i < listKecamatan.size(); i++) {
//                Kecamatan entKecamatan = (Kecamatan) listKecamatan.get(i);
        %>
            <%=drawHeader("")%>
            <%=drawDataListWp(request) %>
        <%
//            }  
//        }
        %>
    </body>
</html>

<%response.setHeader("Content-Disposition","attachment;filename=List Wajib Pajak.xls"); %>