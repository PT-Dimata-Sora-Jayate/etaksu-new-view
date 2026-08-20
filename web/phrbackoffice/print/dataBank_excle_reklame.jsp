<%-- 
    Document   : report_pbb_excel
    Created on : Jul 7, 2015, 2:43:30 PM
    Author     : dimata005
--%>

<%@page import="java.text.DecimalFormatSymbols"%>
<%@page import="com.dimata.wpupload.entity.reklame.Reklamepermohonan"%>
<%@page import="com.dimata.wpupload.entity.reklame.PstReklamepermohonan"%>
<%@page import="org.json.JSONObject"%>
<%@page import="org.json.JSONArray"%>
<%@page import="com.dimata.wpupload.entity.angsuran.PstMappingAngsuran"%>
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
    public String drawNamaBadan(String periode,String idBadan,String jenisPajak) {
        String data = "";
        try {
            NamaBadan entNamaBadan = PstNamaBadan.fetchExc(Long.valueOf(idBadan));
            Subjenisusaha entSubjenisusaha = PstSubjenisusaha.fetchExc(Long.valueOf(entNamaBadan.getNbJenisUsaha()));
            if(jenisPajak.equals(""+AppSetting.TYPE_REPORT_ABT)){
                data +="<table width='100%'>"+
                    "<tr>"+
                        "<td colspan='7'><center>"+AppSetting.REPORT_INSTANSI+"</center></td>"+
                    "</tr>"+
                    "<tr>"+
                        "<td colspan='7'><center>"+AppSetting.REPORT_DINAS+"</center></td>"+
                    "</tr>"+
                    "<tr>"+
                        "<td colspan='7'><center>"+AppSetting.REPORT_INSTANSI_ALAMAT+"</center></td>"+
                    "</tr>"+
                    "<tr>"+
                        "<td colspan='7'><center>Data Bank</center></td>"+
                    "</tr>"+
                    "<tr>"+
                        "<td colspan='7'><center>Periode "+periode+"</center></td>"+
                    "</tr>"+
                    "<tr>"+
                        "<td>NPWPD</td>"+
                        "<td> : "+entNamaBadan.getNbNPWPD()+"</td>"+
                        "<td></td>"+
                        "<td></td>"+
                        "<td></td>"+
                        "<td>Usaha</td>"+
                        "<td> : "+entSubjenisusaha.getNama()+"</td>"+
                    "</tr>"+
                    "<tr>"+
                        "<td>Nama</td>"+
                        "<td> : "+entNamaBadan.getNbNamaBadan()+"</td>"+
                        "<td></td>"+
                        "<td></td>"+
                        "<td></td>"+
                        "<td>Alamat</td>"+
                        "<td> : "+entNamaBadan.getNbAlamatUsaha()+"</td>"+
                    "</tr>"+
                "</table>";
            }else{
                data +="<table width='100%'>"+
                    "<tr>"+
                        "<td colspan='6'><center>"+AppSetting.REPORT_INSTANSI+"</center></td>"+
                    "</tr>"+
                    "<tr>"+
                        "<td colspan='6'><center>"+AppSetting.REPORT_DINAS+"</center></td>"+
                    "</tr>"+
                    "<tr>"+
                        "<td colspan='6'><center>"+AppSetting.REPORT_INSTANSI_ALAMAT+"</center></td>"+
                    "</tr>"+
                    "<tr>"+
                        "<td colspan='6'><center>Data Bank</center></td>"+
                    "</tr>"+
                    "<tr>"+
                        "<td colspan='6'><center>Periode "+periode+"</center></td>"+
                    "</tr>"+
                    "<tr>"+
                        "<td>NPWPD</td>"+
                        "<td> : "+entNamaBadan.getNbNPWPD()+"</td>"+
                        "<td></td>"+
                        "<td></td>"+
                        "<td>Usaha</td>"+
                        "<td> : "+entSubjenisusaha.getNama()+"</td>"+
                    "</tr>"+
                    "<tr>"+
                        "<td>Nama</td>"+
                        "<td> : "+entNamaBadan.getNbNamaBadan()+"</td>"+
                        "<td></td>"+
                        "<td></td>"+
                        "<td>Alamat</td>"+
                        "<td> : "+entNamaBadan.getNbAlamatUsaha()+"</td>"+
                    "</tr>"+
                "</table>";
            }
        } catch (Exception e) {
        }
        
        return data;
    }
    public String drawDataBankReklame(String periode,String idBadan,String jenisPajak,int nowprek) {
        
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
        
        ctrlist.addHeader("NO.", "200px");//1
        ctrlist.addHeader("JENIS LAPORAN", "200px");//2
        ctrlist.addHeader("NO.WP", "200px");//4
        ctrlist.addHeader("STATUS", "200px");//5
        ctrlist.addHeader("AWAL MASSA PAJAK", "200px");//6
        ctrlist.addHeader("AKHIR MASSA PAJAK", "200px");//7
        ctrlist.addHeader("PAJAK", "200px");//7
        ctrlist.addHeader("DENDA", "200px");//7
        ctrlist.addHeader("JBB", "200px");//7
        
        ctrlist.setLinkSufix("");//
        Vector lstData = ctrlist.getData();
        Vector lstLinkData = ctrlist.getLinkData();
        ctrlist.reset();
        Vector rowx = new Vector(1, 1);
        
        double jumlahPajak = 0.0;
        double jmlhDenda = 0.0;
        double jmlhJbb = 0.0;
        
        String patterns = "###,###.###";
        DecimalFormat rupiah = new DecimalFormat(patterns);
        String tbDataBank = "";
        
        try {
            String wrClause = " BADAN_ID = "+idBadan;
            if(nowprek!=0){
                wrClause += " AND NOMER_PAJAK = "+nowprek;
            }
            if(!periode.equals("0")){
            wrClause += " AND YEAR(TANGGAL_MULAI_IJIN) = "+periode;
            }
            JSONObject data = PstESPTPD.getDataBankRek(0, 0, wrClause, " NOMER_PAJAK,TANGGAL_MULAI_IJIN ASC ");
            int no = 1;
            JSONArray dataArry = (JSONArray) data.getJSONArray("data");
            if(dataArry.length() >0 ){
                for (int i = 0; i < dataArry.length(); i++) {
                    rowx = new Vector(1, 1);
                    JSONObject list = (JSONObject) dataArry.get(i);
                    String Status = "";
                    String dtStatus = ""+list.getString("STATUS");
                    if(dtStatus.equals("3")){
                        Status = "TURUN";
                    }else{
                        String wrcalusePermo = " "+PstReklamepermohonan.fieldNames[PstReklamepermohonan.FLD_ID_PERMOHONAN]+"="+list.getString("JNSPERMO");
                        Vector jsnPemo = PstReklamepermohonan.list(0, 0, wrcalusePermo, "");
                        if(jsnPemo.size()>0){
                            for (int j = 0; j < jsnPemo.size(); j++) {
                                Reklamepermohonan entReklamepermohonan = (Reklamepermohonan) jsnPemo.get(j);
                                Status = entReklamepermohonan.getJenis_permohonan();
                            }
                        }
                    }

                    //get jenis ketetapan
                    String wrGetKetetap = "";
                    String nameKete = "";
                    JSONObject dataKetetap = PstESPTPD.getJnsKetetapan(0, 0, wrGetKetetap, "");
                    JSONArray dataArryKetetap = (JSONArray) dataKetetap.getJSONArray("data");
                    if(dataArryKetetap.length() >0 ){
                        JSONObject listKetetap = (JSONObject) dataArryKetetap.get(0);
                        nameKete = listKetetap.getString("JNSKTP");
                    }

                    rowx.add(""+no);
                    rowx.add(""+nameKete);
                    rowx.add(""+list.getString("NOPAJAK"));
                    rowx.add(""+Status);
                    rowx.add(""+list.getString("TGLMULAI"));
                    rowx.add(""+list.getString("TGLSELESAI"));
                    rowx.add(""+FRMHandler.FormatRupiah(Double.valueOf(list.getString("PAJAK"))));
                    rowx.add(""+FRMHandler.FormatRupiah(Double.valueOf(list.getString("DENDA"))));
                    rowx.add(""+FRMHandler.FormatRupiah(Double.valueOf(list.getString("JBB"))));
                    
                    jumlahPajak += Double.valueOf(list.getString("PAJAK"));
                    jmlhDenda += Double.valueOf(list.getString("DENDA"));
                    jmlhJbb += Double.valueOf(list.getString("JBB"));

                    no++;
                    lstData.add(rowx);
                }
            }
        } catch (Exception e) {
        }
        

            
        rowx = new Vector(1, 1);

        rowx.add("");
        rowx.add("");
        rowx.add("");
        rowx.add("");
        rowx.add("");
        rowx.add("TOTAL");//2
        rowx.add(""+FRMHandler.FormatRupiah(Math.round(jumlahPajak)));//5
        rowx.add(""+FRMHandler.FormatRupiah(Math.round(jmlhDenda)));//6
        rowx.add(""+FRMHandler.FormatRupiah(Math.round(jmlhJbb)));//7
        

        lstData.add(rowx);
        
        
        return ctrlist.draw();
    }
%>

<% 
    //proses yang tidak akan ditampilkan hanya diserver side
    String idBadan = FRMQueryString.requestString(request, "idBadan");
    String periode = FRMQueryString.requestString(request, "periode");
    String jenisPajak = FRMQueryString.requestString(request, "jenisPajak");
    int nowprek = FRMQueryString.requestInt(request,"NoWp");
%>
<%@ page contentType="application/x-msexcel" %>
<html>
    <head>
        <meta charset="UTF-8">
        <title>Report</title>
    </head>
    <body class="skin-blue">
        <%=drawNamaBadan(periode, idBadan, jenisPajak) %>
         <%=drawDataBankReklame(periode, idBadan, jenisPajak,nowprek)%>
    </body>
</html>
