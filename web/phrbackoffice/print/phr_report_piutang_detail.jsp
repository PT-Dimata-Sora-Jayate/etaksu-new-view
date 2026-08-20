<%@page import="com.dimata.dtaxintegration.entity.payment.PstPaymentPhrforPhrH"%>
<%@page import="com.dimata.wponline.entity.abt.PstABTJenis"%>
<%@page import="com.dimata.wpupload.entity.esptpd.PstViewJenisKetetapan"%>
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
        
        ctrlist.addHeader("No", "200px");//1
        ctrlist.addHeader("NPWPD", "200px");//1
        ctrlist.addHeader("NO KETETAPAN", "200px");//1
        ctrlist.addHeader("TANGGAL", "200px");//2
        ctrlist.addHeader("NAMA WP", "200px");//2
        ctrlist.addHeader("JENIS USAHA", "200px");
        ctrlist.addHeader("TYPE LAPORAN", "200px");
        ctrlist.addHeader("BULAN", "200px");//5
        ctrlist.addHeader("TAHUN", "200px");//6
        ctrlist.addHeader("PAJAK", "200px");//7
        ctrlist.addHeader("REALISASI", "200px");//9
        ctrlist.addHeader("PIUTANG", "200px");//9
        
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
            
            double piutangwp = Double.valueOf(""+data.get("HARUSBAYAR")) -  Double.valueOf(""+data.get("JUMLAHBAYAR"));
            vol += Double.valueOf(""+data.get("OMZET"));
            total += Double.valueOf(""+data.get("HARUSBAYAR"));
            realisasi += Double.valueOf(""+data.get("JUMLAHBAYAR"));
            piutang += piutangwp;

            count=count+1;
            rowx = new Vector(1, 1);
            
            rowx.add(""+count);//1
            rowx.add(""+data.get("NPWPD"));//2
            rowx.add(""+data.get("NOSKPD"));//2
            rowx.add(""+data.get("TGLINPUT"));//3
            rowx.add(""+data.get("NAMABADAN"));//4
            rowx.add(""+data.get("JENISUSAHA"));//4
            rowx.add(""+data.get("TYPELAPORANNAMA"));//4
            rowx.add(""+indoMonth[Integer.parseInt(data.get("MASAPAJAK"))-1]);//4
            rowx.add(""+data.get("TAHUNPAJAK"));//4
            rowx.add(""+FRMHandler.userFormatStringDecimal(Double.valueOf(""+data.get("HARUSBAYAR"))));//4
            rowx.add(""+FRMHandler.userFormatStringDecimal(Double.valueOf(""+data.get("JUMLAHBAYAR"))));//4
            rowx.add(""+FRMHandler.userFormatStringDecimal(piutang));//4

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
        rowx.add("");//7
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
    Vector Listblmbayar = new Vector();
    String whereClause = " 1=1 ";
    
    String perHari = "";
    if(!tglawal.equals("0") && !tglakhir.equals("0") && typeSearch.equals("1")){
        if(baseOn.equals("0")){
            perHari += " AND "+PstESPTPD.TBL_ESPTPD+".`MASA_PAJAK` BETWEEN MONTH('"+tglawal+"') AND MONTH('"+tglakhir+"') \n"; 
            perHari += " AND "+PstESPTPD.TBL_ESPTPD+".`TAHUN_PAJAK` BETWEEN YEAR('"+tglawal+"') AND YEAR('"+tglakhir+"') "; 
        }else{
            perHari += " AND "+PstESPTPD.TBL_ESPTPD+".`TGL_INPUT` BETWEEN '"+tglawal+"' AND '"+tglakhir+" 23:59:59' ";
        }
    }
    
    if (multiSearch == null || multiSearch == ""){
        whereClause += perHari;               
    }else{
        whereClause +=" AND ("+PstViewBelumBayar.TBL_VIEW_E_SPTPD+"."+PstViewBelumBayar.fieldNames[PstViewBelumBayar.FLD_NPWPD]+" like '%"+multiSearch+"%'";
        whereClause +=" or `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_NO_SKPD]+"` like '%"+multiSearch+"%'";
        whereClause +=" or `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_TGL_INPUT]+"` like '%"+multiSearch+"%'";
        whereClause +=" or `"+PstSubjenisusaha.TBL_SUBJENISUSAHA+"`.`"+PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_NAMA]+"` like '%"+multiSearch+"%'";
        whereClause +=" or `"+PstNamaBadan.TBL_NAMABADAN+"`.`"+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NAMA_BADAN]+"` like '%"+multiSearch+"%'";
        whereClause +=" or "+PstViewJenisKetetapan.TBL_JENIS_KETETAPAN+"."+PstViewJenisKetetapan.fieldNames[PstViewJenisKetetapan.FLD_JENIS_KETETAPAN]+" like '%"+multiSearch+"%'";
        whereClause +=" or jabt."+PstABTJenis.fieldNames[PstABTJenis.FLD_ABT_JENIS_NAMA]+" like '%"+multiSearch+"%'";
        whereClause +=" or `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_MASA_PAJAK]+"` like '%"+multiSearch+"%'";
        whereClause +=" or `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_TAHUN_PAJAK]+"` like '%"+multiSearch+"%'";
        whereClause +=" or `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_JUMLAH_OMZET]+"` like '%"+multiSearch+"%'";
        whereClause +=" or `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_HARUS_DIBAYAR]+"` like '%"+multiSearch+"%'";
        whereClause +=" or bayar."+PstPaymentPhrforPhrH.fieldNames[PstPaymentPhrforPhrH.FLD_TAGIHAN]+" like '%"+multiSearch+"%'";
        whereClause +=" or `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_HARUS_DIBAYAR]+"` like '%"+multiSearch+"%'";
        whereClause += ")";
        
        whereClause += perHari;     
    }
    
    if(!tglawal.equals("0") && !tglakhir.equals("0") && typeSearch.equals("1")){
        whereClause += " And "+PstESPTPD.TBL_ESPTPD+".`TGL_INPUT` BETWEEN '"+tglawal+"' AND '"+tglakhir+" 23:59:59' "; 
    }
//    whereClause += " AND bayar.`NO_ID` IS NULL";
    String WeCategory = " "+whereClause;
    WeCategory +=" And "+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_PAJAK]+"="+AppSetting.TYPE_REPORT_PHR;
    //if(jenisPajak != ""){
    //   WeCategory +=" And "+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_PAJAK]+"="+jenisPajak;
    //}
    if(jenisDokumens != null){
        String doc = "";
        for (int i = 0; i < jenisDokumens.length; i++) {
            if(i == jenisDokumens.length-1){
                doc +=jenisDokumens[i];
            }else{
                doc +=jenisDokumens[i]+",";
            }

        }
        WeCategory +=" And "+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_LAPORAN]+" IN ("+doc+") ";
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
        if(baseOn.equals("0")){
            WeCategory += " And ("+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_MASA_PAJAK]+"='"+blnBulan+"'";
            WeCategory += " And "+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_TAHUN_PAJAK]+"='"+blnTahun+"')"; 
        }else{
            WeCategory += " And (MONTH("+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_TGL_INPUT]+") = '"+blnBulan+"'";
            WeCategory += " And YEAR("+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_TGL_INPUT]+") = '"+blnTahun+"')";
        }
    }if(tahun != "" && typeSearch.equals("3")){
        if(baseOn.equals("0")){
            WeCategory += " And ("+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_TAHUN_PAJAK]+"='"+tahun+"')"; 
        }else{
            WeCategory += " And YEAR("+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_TGL_INPUT]+") = '"+tahun+"'";
        }
    }if(searchRangeThAwal != "" && searchRangeThAkhir != "" && typeSearch.equals("5")){
        if(baseOn.equals("0")){
            WeCategory += " And "+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_TAHUN_PAJAK]+" BETWEEN '"+searchRangeThAwal+"' AND '"+searchRangeThAkhir+"' ";
        }else{
            WeCategory += " And YEAR("+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_TGL_INPUT]+") BETWEEN '"+searchRangeThAwal+"' AND '"+searchRangeThAkhir+"' ";
        }
        
    }
    WeCategory += " And "+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_HARUS_DIBAYAR]+" != 0";
    String wrJthTempo = typeSearch+","+jthBulan+","+jthTahun;
    String order = " NPWPD ASC";
    Listblmbayar = PstViewBelumBayar.listPiutang(0, 0,WeCategory,order,wrJthTempo);
    
%>
<%@ page contentType="application/x-msexcel" %>
<%
    int col = 12;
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
                            <center>REPORT PIUTANG HARIAN PHR <%=tglawal%> S/D <%=tglakhir%></center>
                        </strong>
                    </b>
                </td>
                <%}else if(typeSearch.equals("2")){%>
                <td height="<%=height%>" valign="middle" colspan="<%=col%>" class="command">
                    <b>
                        <strong>
                            <center>REPORT PIUTANG BULANAN PHR <%=indoMonth[Integer.valueOf(blnBulan)-1]%> TAHUN <%=blnTahun%></center>
                        </strong>
                    </b>
                </td>
                <%}else if(typeSearch.equals("3")){%>
                <td height="<%=height%>" valign="middle" colspan="<%=col%>" class="command">
                    <b>
                        <strong>
                            <center>REPORT PIUTANG TAHUNAN PHR <%=tahun %></center>
                        </strong>
                    </b>
                </td>
                <%}else if(typeSearch.equals("4")){%>
                <td height="<%=height%>" valign="middle" colspan="<%=col%>" class="command">
                    <b>
                        <strong>
                            <center>REPORT PIUTANG JATUH TEMPO PHR BULAN <%=indoMonth[Integer.valueOf(blnBulan)-1]%> TAHUN <%=blnTahun%></center>
                        </strong>
                    </b>
                </td>
                <%}else if(typeSearch.equals("5")){%>
                <td height="<%=height%>" valign="middle" colspan="<%=col%>" class="command">
                    <b>
                        <strong>
                            <center>REPORT PIUTANG JATUH TEMPO PHR TAHUN <%=searchRangeThAwal%> SAMPAI <%=searchRangeThAkhir%></center>
                        </strong>
                    </b>
                </td>
                <%}else{%>
                <td height="<%=height%>" valign="middle" colspan="<%=col%>" class="command">
                    <b>
                        <strong>
                            <center>REPORT PIUTANG PHR</center>
                        </strong>
                    </b>
                </td>
                <%}%>
            </tr>
        </table>
         <%=drawListDataPaymentPBBDispenda(0, Listblmbayar, 0)%>
    </body>
</html>
<%response.setHeader("Content-Disposition","attachment;filename=Laporan Piutang PHR.xls"); %>