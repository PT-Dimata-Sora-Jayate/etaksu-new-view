<%-- 
    Document   : report_pbb_excel
    Created on : Jul 7, 2015, 2:43:30 PM
    Author     : dimata005
--%>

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
        ctrlist.addHeader("NAMA WAJIP PAJAK", "200px");
        ctrlist.addHeader("TIPE LAPORAN", "200px");
        ctrlist.addHeader("ALAMAT", "200px");
        ctrlist.addHeader("ISI REKLAME", "200px");
        ctrlist.addHeader("LOKASI", "200px");
        ctrlist.addHeader("JENIS REKLAME", "200px");
        ctrlist.addHeader("UKURAN", "200px");
        ctrlist.addHeader("AKHIR IJIN", "200px");
        ctrlist.addHeader("TOTAL PAJAK", "200px");
        ctrlist.addHeader("DENDA", "200px");
        ctrlist.addHeader("JBB", "200px");
        ctrlist.addHeader("NO WP/Tanggal Proses", "200px");
        
        if (iCommand != Command.EDIT) {
            ctrlist.setLinkRow(0);
        }
        
        ctrlist.setLinkSufix("");
        Vector lstData = ctrlist.getData();
        ctrlist.reset();

        Vector rowx = new Vector(1, 1);
        double totalPajak = 0;
        double totalDenda = 0;
        double totalJbb = 0;
        
        
        for (int i = 0; i < objectClass.size(); i++) {
            HashMap<String,String> data = (HashMap) objectClass.get(i);
            double pajak = 0;
            double denda = 0;
            double jbb = 0;

            ReklameSkpdMain entMain = new ReklameSkpdMain();
            try {
                entMain = PstReklameSkpdMain.fetchExc(Long.valueOf(data.get("REKMAINSKPD")));
            } catch (Exception e) {
            }
            
            HashMap<String,String> rekMainData = new HashMap<String,String>();
            String wrRekMain = " rekmain.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_SKPD_MAIN_ID]+"` = "+Long.valueOf(data.get("REKMAINSKPD"))+"";
            Vector RekMain = PstESPTPD.getRekMain(0, 0, wrRekMain, "", "");
            if(RekMain.size()>0){
                for (int z = 0; z < RekMain.size(); z++) {
                    rekMainData = (HashMap) RekMain.get(z);
                }
                pajak = Double.valueOf(rekMainData.get("PAJAK"));
                denda = Double.valueOf(rekMainData.get("DENDA"));
                jbb = Double.valueOf(rekMainData.get("JBB"));
            }
            
            HashMap<String,String> getsptpd = new HashMap<String,String>();
            if(!rekMainData.get("SKPDKBPARENT").equals("0")){
                String wrGetSptpd = " rekmain.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_KODE_SKPD]+"` = "+Long.valueOf(rekMainData.get("SKPDKBPARENT"))+"";
                Vector vecGetsptpd = PstESPTPD.getRekMain(0, 0, wrGetSptpd, "", "");
                if(vecGetsptpd.size()>0){
                    for (int z = 0; z < vecGetsptpd.size(); z++) {
                        getsptpd = (HashMap) vecGetsptpd.get(z);
                    }
                }
                pajak = Double.valueOf(rekMainData.get("PAJAK")) - Double.valueOf(getsptpd.get("PAJAK"));
                denda = Double.valueOf(rekMainData.get("DENDA")) - Double.valueOf(getsptpd.get("DENDA"));
            }
            

            totalPajak += pajak;
            totalDenda += denda;
            totalJbb += jbb;
            rowx = new Vector(1, 1);
            
            rowx.add(""+data.get("NPWPD"));
            rowx.add(""+data.get("NAMABADAN"));
            rowx.add(""+data.get("TYPELAPORANNAMA"));
            rowx.add(""+data.get("ALAMATUSAHA"));
            rowx.add(""+entMain.getReklame_isi());
            rowx.add(""+entMain.getLokasi());
            rowx.add(""+rekMainData.get("REKJENIS"));
            rowx.add(""+tbSkpdReklame(Long.valueOf(data.get("REKMAINSKPD"))));
            rowx.add(""+data.get("AKHIR_IJIN"));
            rowx.add(""+FRMHandler.userFormatStringDecimal(pajak));
            rowx.add(""+FRMHandler.userFormatStringDecimal(denda));
            rowx.add(""+FRMHandler.userFormatStringDecimal(jbb));
            rowx.add(""+data.get("NOMERPAJAK")+"/"+data.get("TGLTRANSAKSI"));
            
            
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
        rowx.add("");//8
        rowx.add("<b>Total</b>");//9
        rowx.add(""+FRMHandler.userFormatStringDecimal(totalPajak));//10
        rowx.add(""+FRMHandler.userFormatStringDecimal(totalDenda));//11
        rowx.add(""+FRMHandler.userFormatStringDecimal(totalJbb));//12
        rowx.add("");//13
        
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
    
    String whereClause = " 1=1 ";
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
    if(jenisPajak != ""){
       WeCategory +=" And "+PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_PAJAK]+"="+jenisPajak+"\n";
    }if(jenisDokumen != ""){
        WeCategory +=" And "+PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_LAPORAN]+"="+jenisDokumen+"\n";
    }if(abtJenis != "") {
       WeCategory += " And "+PstNamaBadan.fieldNames[PstNamaBadan.FLD_ABT_JENIS_ID]+"="+abtJenis+"\n";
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
            WeCategory += " And (MONTH(`"+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_TANGGAL_SELESAI_IJIN]+"`) = '"+blnBulan+"'";
            WeCategory += " And YEAR(`"+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_TANGGAL_SELESAI_IJIN]+"`)='"+blnTahun+"')\n";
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
            WeCategory += " And YEAR(`"+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_TANGGAL_SELESAI_IJIN]+"`)='"+tahun+"'\n";
        }else if(statusTagihan.equals("2")){
            WeCategory += " And YEAR(`"+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"`.`"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_TGLTRANSAKSI]+"`)='"+tahun+"'\n";
        }else{
            WeCategory += " And "+PstESPTPD.fieldNames[PstESPTPD.FLD_TAHUN_PAJAK]+"="+tahun+"\n";
        }
    }
    //mencari hanya reklame
    WeCategory += " And "+PstNamaBadan.fieldNames[PstNamaBadan.FLD_KODE_JENIS_WP]+"="+AppSetting.TYPE_REPORT_REKLAME+"\n";
    WeCategory += " And "+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_PAJAK]+"="+AppSetting.TYPE_REPORT_REKLAME+"\n";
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
    String ordeBy = " `"+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_NOMER_PAJAK]+"` ASC";
    Vector listAlltagihan = new Vector();
    listAlltagihan = PstESPTPD.listAllTagihanRek(0, 0, WeCategory, ordeBy,wrJthTempo);
    
%>
<%@ page contentType="application/vnd.ms-excel" pageEncoding="ISO-8859-1" %>
<html>
    <head>
        <meta charset="UTF-8">
        <title>Report</title>
    </head>
    <body class="skin-blue">
        <table width="100%" cellspacing="0" cellpadding="3">
                <tr align="left" valign="top">
                    <%if(statusTagihan.equals("0")){%>
                    <td height="14" valign="middle" colspan="3" class="command">
                        <b>
                            <strong>
                            TAGIHAN PAJAK REKLAME BILLBOARD
                            </strong>
                        </b>
                    </td>
                    <%}else if(statusTagihan.equals("1")){%>
                    <td height="14" valign="middle" colspan="3" class="command">
                        <b>
                            <strong>
                            PIUTANG PAJAK REKLAME BILLBOARD
                            </strong>
                        </b>
                    </td>
                    <%}else if(statusTagihan.equals("2")){%>
                    <td height="14" valign="middle" colspan="3" class="command">
                        <b>
                            <strong>
                            REKAPITULASI DAN REALISASI PAJAK REKLAME BILLBOARD
                            </strong>
                        </b>
                    </td>
                    <%}%>
                </tr>
                <tr align="left" valign="top">
                    <td height="14" valign="middle" colspan="3" class="command">
                        <b><strong>DI KABUPATEN TABANAN</strong> </b>
                    </td>
                </tr>
                <tr align="left" valign="top">
                    <%if(typeSearch.equals("1")){%>
                    <td height="14" valign="middle" colspan="3" class="command">
                        <b>
                            <strong>
                            REPORT KETETAPAN HARIAN <%=tglawal%> S/D <%=tglakhir%>
                            </strong>
                        </b>
                    </td>
                    <%}else if(typeSearch.equals("2")){%>
                    <td height="14" valign="middle" colspan="3" class="command">
                        <b>
                            <strong>
                                REPORT KETETAPAN BULANAN <%=indoMonth[Integer.valueOf(blnBulan)-1]%> TAHUN <%=blnTahun%>
                            </strong>
                        </b>
                    </td>
                    <%}else if(typeSearch.equals("3")){%>
                    <td height="14" valign="middle" colspan="3" class="command">
                        <b>
                            <strong>
                                REPORT KETETAPAN TAHUNAN <%=tahun %>
                            </strong>
                        </b>
                    </td>
                    <%}else if(typeSearch.equals("4")){%>
                    <td height="14" valign="middle" colspan="3" class="command">
                        <b>
                            <strong>
                                REPORT KETETAPAN JATUH TEMPO BULAN <%=indoMonth[Integer.valueOf(blnBulan)-1]%> TAHUN <%=blnTahun%>
                            </strong>
                        </b>
                    </td>
                    <%}%>
                </tr>
        </table>
         <%=drawListDataPaymentPBBDispenda(0, listAlltagihan, 0)%>
    </body>
</html>
