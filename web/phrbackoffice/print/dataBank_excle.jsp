<%-- 
    Document   : report_pbb_excel
    Created on : Jul 7, 2015, 2:43:30 PM
    Author     : dimata005
--%>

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
    public String drawDataBankAbt(String periode,String idBadan,String jenisPajak) {
        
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
        
        if(jenisPajak.equals(""+AppSetting.TYPE_REPORT_ABT)){
            ctrlist.addHeader("No", "200px");//1
            ctrlist.addHeader("BULAN", "200px");//2
            ctrlist.addHeader("VOLUME", "200px");//3
            ctrlist.addHeader("KETERANGAN", "200px");//4
            ctrlist.addHeader("PAJAK", "200px");//5
            ctrlist.addHeader("BAYAR", "200px");//6
            ctrlist.addHeader("SISA", "200px");//7
        }else{
            ctrlist.addHeader("No", "200px");//1
            ctrlist.addHeader("BULAN", "200px");//2
            //ctrlist.addHeader("VOLUME", "200px");//3
            ctrlist.addHeader("KETERANGAN", "200px");//4
            ctrlist.addHeader("PAJAK", "200px");//5
            ctrlist.addHeader("BAYAR", "200px");//6
            ctrlist.addHeader("SISA", "200px");//7
        }
        ctrlist.setLinkSufix("");//
        Vector lstData = ctrlist.getData();
        Vector lstLinkData = ctrlist.getLinkData();
        ctrlist.reset();
        Vector rowx = new Vector(1, 1);
        
        double jumlahPajak = 0.0;
        double jumlahBayar = 0.0;
        double jumlahSisa = 0.0;
        double jumlahVolume = 0.0;

        if(jenisPajak.equals(""+AppSetting.TYPE_REPORT_ABT)){
            for (int i = 1; i <=12; i++) {
                rowx = new Vector(1, 1);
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
                rowx.add(""+i);//1
                rowx.add(""+indoMonth[i]);//2

                double omset = (entEsptpd.getEJumlahOmzet().equals("")) ? 0 : Double.valueOf(entEsptpd.getEJumlahOmzet());
                jumlahVolume += omset;
                rowx.add(""+entEsptpd.getEJumlahOmzet());//3

                String ketLapor = "";
                if(dataTagihan.size()>0){
                    ketLapor = "SKPD Periode "+indoMonth[i]+" "+periode+"("+entEsptpd.getETglInput()+")";
                }
                String ketBayar = "";
                if(dataSdhBayar.size()>0){
                    ketBayar = ",Pembayaran Periode "+indoMonth[i]+" "+periode+"("+entPaymentPhrforOpenPhr.getTglTransaksi()+")";
                }
                rowx.add(""+ketLapor+""+ketBayar);//4

                jumlahPajak+=entEsptpd.getEHarusBayar();
                rowx.add(""+FRMHandler.userFormatStringDecimal(entEsptpd.getEHarusBayar()));//5

                jumlahBayar +=bayar;
                rowx.add(""+FRMHandler.userFormatStringDecimal(bayar));//6

                jumlahSisa +=sisa;
                rowx.add(""+FRMHandler.userFormatStringDecimal(sisa));//7
                lstData.add(rowx);
            }
            rowx = new Vector(1, 1);

            rowx.add("");//1
            rowx.add("TOTAL");//2
            rowx.add(""+jumlahVolume);//3
            rowx.add("");//4
            rowx.add(""+FRMHandler.userFormatStringDecimal(jumlahPajak));//5
            rowx.add(""+FRMHandler.userFormatStringDecimal(jumlahBayar));//6
            rowx.add(""+FRMHandler.userFormatStringDecimal(jumlahSisa));//7
        }else{
            for (int i = 1; i <=12; i++) {
                rowx = new Vector(1, 1);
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

                rowx.add(""+i);//1
                rowx.add(""+indoMonth[i]);//2

//                double omset = (entEsptpd.getEJumlahOmzet().equals("")) ? 0 : Double.valueOf(entEsptpd.getEJumlahOmzet());
//                jumlahVolume += omset;
//                rowx.add(""+entEsptpd.getEJumlahOmzet());//3

                String ketLapor = "";
                if(dataTagihan.size()>0){
                    ketLapor = "SKPD Periode "+indoMonth[i]+" "+periode+"("+entEsptpd.getETglInput()+")";
                }
                String ketBayar = "";
                if(dataSdhBayar.size()>0){
                    ketBayar = ",Pembayaran Periode "+indoMonth[i]+" "+periode+"("+entPaymentPhrforOpenPhr.getTglTransaksi()+")";
                }
                rowx.add(""+ketLapor+""+ketBayar);//4

                jumlahPajak+=entEsptpd.getEHarusBayar();
                rowx.add(""+FRMHandler.userFormatStringDecimal(entEsptpd.getEHarusBayar()));//5

                jumlahBayar +=bayar;
                rowx.add(""+FRMHandler.userFormatStringDecimal(bayar));//6

                jumlahSisa +=sisa;
                rowx.add(""+FRMHandler.userFormatStringDecimal(sisa));//7
                lstData.add(rowx);
            }
            rowx = new Vector(1, 1);

            rowx.add("");//1
            rowx.add("TOTAL");//2
//            rowx.add(""+jumlahVolume);//3
            rowx.add("");//4
            rowx.add(""+FRMHandler.userFormatStringDecimal(jumlahPajak));//5
            rowx.add(""+FRMHandler.userFormatStringDecimal(jumlahBayar));//6
            rowx.add(""+FRMHandler.userFormatStringDecimal(jumlahSisa));//7
        }
        lstData.add(rowx);
        
        
        return ctrlist.draw();
    }
%>

<% 
    //proses yang tidak akan ditampilkan hanya diserver side
    String idBadan = FRMQueryString.requestString(request, "idBadan");
    String periode = FRMQueryString.requestString(request, "periode");
    String jenisPajak = FRMQueryString.requestString(request, "jenisPajak");
%>
<%@ page contentType="application/x-msexcel" %>
<html>
    <head>
        <meta charset="UTF-8">
        <title>Report</title>
    </head>
    <body class="skin-blue">
        <%=drawNamaBadan(periode, idBadan, jenisPajak) %>
         <%=drawDataBankAbt(periode, idBadan, jenisPajak)%>
    </body>
</html>
