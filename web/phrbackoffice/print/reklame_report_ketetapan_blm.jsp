<%@page import="com.dimata.wpupload.entity.namaKabid.PstNamaKabid"%>
<%@page import="com.dimata.wpupload.entity.namaKabid.NamaKabid"%>
<%@page import="com.dimata.iklan.entity.jenis_rek.PstRekJenis"%>
<%@page import="com.dimata.wpupload.form.esptpd.FrmReklameSkpdDetail"%>
<%@page import="com.dimata.wpupload.entity.ketetapan.PstJenisKetetapan"%>
<%@page import="org.json.JSONObject"%>
<%@page import="org.json.JSONArray"%>
<%@page import="com.dimata.wpupload.entity.reklame.PstReklamepermohonan"%>
<%@page import="com.dimata.wpupload.entity.reklame.Reklamepermohonan"%>
<%@page import="com.dimata.wpupload.entity.reklame.PstReklameKategori"%>
<%@page import="com.dimata.wpupload.entity.reklame.ReklameKategori"%>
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

    public String drawListDataPaymentPBBDispenda(int iCommand, Vector objectClass, HttpServletRequest request) {
        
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
        String statusRek = FRMQueryString.requestString(request,"schStatusRek");
        String kecamatan = FRMQueryString.requestString(request,FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_KEC_ID]);
        String kelurahan = FRMQueryString.requestString(request,FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_KEL_ID]);
        Long jenisRek = FRMQueryString.requestLong(request,FrmReklameSkpdDetail.fieldNames[FrmReklameSkpdDetail.FRM_FIELD_REK_JENIS_ID]);
        Long kategoriRek = FRMQueryString.requestLong(request,FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_ID_KATEGORI]);

        ControlList ctrlist = new ControlList();

        ctrlist.setAreaWidth("100%");
        ctrlist.setListStyle("listgen");
        ctrlist.setTitleStyle("tableheader");
        ctrlist.setCellStyle("cellStyle");
        ctrlist.setHeaderStyle("tableheader");
        ctrlist.setBorder(1);
        
        ctrlist.addHeader("NO.", "200px");
        ctrlist.addHeader("NPWPD", "200px");
        ctrlist.addHeader("NO.SKPD", "200px");
        ctrlist.addHeader("NO.REGISTER", "10px");
        ctrlist.addHeader("NAMA WP", "200px");
        ctrlist.addHeader("TIPE LAPORAN", "200px");
        ctrlist.addHeader("ALAMAT", "200px");
        ctrlist.addHeader("ISI REKLAME", "200px");
        ctrlist.addHeader("LOKASI REKLAME", "200px");
        ctrlist.addHeader("KECAMATAN", "200px");
        ctrlist.addHeader("KELURAHAN", "200px");
        ctrlist.addHeader("JENIS REKLAME", "200px");
        ctrlist.addHeader("STATUS", "200px");
        ctrlist.addHeader("UKURAN", "200px");
        ctrlist.addHeader("AWAL MASSA PAJAK", "200px");
        ctrlist.addHeader("AKHIR MASSA PAJAK", "200px");
        ctrlist.addHeader("TANGGAL PROSES", "200px");
        if(statusRek.equals("3")){
            ctrlist.addHeader("TOTAL PAJAK", "200px");
            ctrlist.addHeader("JBB", "200px");
        }else{
            ctrlist.addHeader("TOTAL PAJAK", "200px");
            ctrlist.addHeader("DENDA", "200px");
        }
        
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
        int no = 1;
        int jumlahRek = 0;
        
        for (int i = 0; i < objectClass.size(); i++) {
            HashMap<String,String> data = (HashMap) objectClass.get(i);
            double pajak = 0;
            double denda = 0;
            double jbb = 0;

            ReklameSkpdMain entMain = new ReklameSkpdMain();
            try {
                entMain = PstReklameSkpdMain.fetchExc(Long.valueOf(data.get("REKMAINSKPD")));
            
                if(statusRek.equals("3")){
                    String wrgetData = "";
                    wrgetData += "`main`.`JENIS_PERMOHONAN` = 1";
                    wrgetData += " AND `main`.`STATUS` = 0";
                    wrgetData += " AND `main`.`NOMER_PAJAK` = "+data.get("NOMERPAJAK");

                    JSONArray dataMain = new JSONArray();
                    dataMain = PstReklameSkpdMain.getTagihanNew(0, 0, wrgetData, "");
                    if(dataMain.length()>0){
                        JSONObject list = (JSONObject) dataMain.get(0);
                        pajak = Double.valueOf(""+list.get("PAJAK"));
                        denda = Double.valueOf(""+list.get("DENDA"));
                        jbb = Double.valueOf(""+list.get("JBB"));
                    }        
                }else{
                    HashMap<String,String> rekMainData = new HashMap<String,String>();
                    String wrRekMain = " rekmain.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_SKPD_MAIN_ID]+"` = "+Long.valueOf(data.get("REKMAINSKPD"))+"";
                    Vector RekMain = PstESPTPD.getRekMain(0, 0, wrRekMain, "", "");
                    if(RekMain.size()>0){
                        for (int z = 0; z < RekMain.size(); z++) {
                            rekMainData = (HashMap) RekMain.get(z);
                        }
                        if(!rekMainData.get("STATUS").equals("3")){
                            pajak = Double.valueOf(rekMainData.get("PAJAK"));
                            denda = Double.valueOf(rekMainData.get("DENDA"));
                            jbb = Double.valueOf(rekMainData.get("JBB"));
                        }
                    }

//                    HashMap<String,String> getsptpd = new HashMap<String,String>();
//                    if(!rekMainData.get("SKPDKBPARENT").equals("0")){
//                        String wrGetSptpd = " rekmain.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_KODE_SKPD]+"` = "+Long.valueOf(rekMainData.get("SKPDKBPARENT"))+"";
//                        Vector vecGetsptpd = PstESPTPD.getRekMain(0, 0, wrGetSptpd, "", "");
//                        if(vecGetsptpd.size()>0){
//                            for (int z = 0; z < vecGetsptpd.size(); z++) {
//                                getsptpd = (HashMap) vecGetsptpd.get(z);
//                            }
//                        }
//                        pajak = Double.valueOf(rekMainData.get("PAJAK")) - Double.valueOf(getsptpd.get("PAJAK"));
//                        denda = Double.valueOf(rekMainData.get("DENDA"));
//                    }
                }

            } catch (Exception e) {
            }

            //totalPajak += pajak;
            totalDenda += denda;
            totalJbb += jbb;
            rowx = new Vector(1, 1);

            String statusRekview = "";
            if(data.get("TYPEPAJAK").equals(""+AppSetting.TYPE_REPORT_REKLAME) && data.get("STATUSREK").equals("3")){
                statusRekview = "TURUN";
            }else if(data.get("TYPEPAJAK").equals(""+AppSetting.TYPE_REPORT_REKLAME)){
                statusRekview = ""+data.get("JNSPERMOHONANREK")+"";
            }
                        
            String keterangan = "";
            if(data.get("KET") != null){
                keterangan = "/"+data.get("KET");
            }

            //create lokasi, kecamatan, kelurahan ukuran total pajak
            String dataLokasi = "";
            String dataKec = "";
            String dataKel = "";
            String dataUkuran = "";
            double jmlhPajak = 0;
            String dataJenisRek = "";
            String wrGetJenisReklame = PstReklameSkpdDetail.fieldNames[PstReklameSkpdDetail.FLD_SKPD_MAIN_ID]+"="+Long.valueOf(data.get("REKMAINSKPD"))+"";
            //mencari kecamatan
            if(!kecamatan.equals("") && !kecamatan.equals("0")){
                wrGetJenisReklame += " AND "+PstReklameSkpdDetail.fieldNames[PstReklameSkpdDetail.FLD_ID_KEC]+"="+kecamatan+"\n";
            }
            //mencari kelurahan
            if(!kelurahan.equals("") && !kelurahan.equals("0")){
                wrGetJenisReklame += " AND "+PstReklameSkpdDetail.fieldNames[PstReklameSkpdDetail.FLD_ID_KEL]+"="+kelurahan+"\n";
            }
            //mencari Jenis reklame 
            if(kategoriRek !=0){
                wrGetJenisReklame += " AND "+PstRekJenis.TBL_REK_JENIS+"."+PstRekJenis.fieldNames[PstRekJenis.FLD_ID_KATEGORI]+"="+kategoriRek+"\n";
            }
            //mencari Jenis reklame
            if(kategoriRek !=0 && jenisRek != 0){
                wrGetJenisReklame += " AND "+PstReklameSkpdDetail.TBL_REKLAME_SKPD_DETAIL+"."+PstReklameSkpdDetail.fieldNames[PstReklameSkpdDetail.FLD_REK_JENIS_ID]+"="+jenisRek+"\n";
            }
            Vector getJenisReklame = PstReklameSkpdDetail.listJoinReklameJenis(0, 0, wrGetJenisReklame, "");
            if(getJenisReklame.size()>0){
                int p = 1;
                for (int k = 0; k < getJenisReklame.size(); k++) {
                    HashMap dataReklame = (HashMap) getJenisReklame.get(k);
                    dataLokasi +="<div>P"+p+")"+dataReklame.get("LOKASI_REK")+"</div>";
                    dataKec +="<div>P"+p+")"+dataReklame.get("KEC")+"</div>";
                    dataKel +="<div>P"+p+")"+dataReklame.get("KEL")+"</div>";
                    dataUkuran +="<div>P"+p+") "+dataReklame.get(PstReklameSkpdDetail.fieldNames[PstReklameSkpdDetail.FLD_PANJANG])+" x "
                        + ""+dataReklame.get(PstReklameSkpdDetail.fieldNames[PstReklameSkpdDetail.FLD_LEBAR])+" x "
                        + ""+dataReklame.get(PstReklameSkpdDetail.fieldNames[PstReklameSkpdDetail.FLD_SISI])+" x "
                        + ""+dataReklame.get(PstReklameSkpdDetail.fieldNames[PstReklameSkpdDetail.FLD_JUMLAH])+"</div>";
                        jmlhPajak += Double.valueOf(""+dataReklame.get("TOTAL"));
                        jumlahRek += Integer.valueOf(""+dataReklame.get(PstReklameSkpdDetail.fieldNames[PstReklameSkpdDetail.FLD_JUMLAH]));
                    dataJenisRek +="<div><b>P"+p+")</b> "+dataReklame.get(""+PstRekJenis.fieldNames[PstRekJenis.FLD_NAMA_REK_JENIS])+"</div>";
                    p++;
                }
            }
            if(data.get("TYPELAPORAN").equals(""+AppSetting.TYPE_LAPORAN_SKPDKB)){
                jmlhPajak = pajak;//Double.valueOf(""+data.get("JMLHBAYAR"));
            }
            totalPajak += jmlhPajak;
            
            rowx.add(""+no);
            rowx.add(""+data.get("NPWPD"));
            rowx.add(""+data.get("NOSKPD"));
            rowx.add(""+data.get("NOREGISTER")+""+keterangan);
            rowx.add(""+data.get("NAMABADAN"));
            rowx.add(""+data.get("TYPELAPORANNAMA"));
            rowx.add(""+data.get("ALAMATUSAHA"));
            rowx.add(""+entMain.getReklame_isi());
            //rowx.add(""+tbLokasiPemasangan(Long.valueOf(data.get("REKMAINSKPD"))));
            rowx.add(""+dataLokasi);
            //rowx.add(""+tbKec(Long.valueOf(data.get("REKMAINSKPD"))));
            rowx.add(""+dataKec);
            //rowx.add(""+tbKel(Long.valueOf(data.get("REKMAINSKPD"))));
            rowx.add(""+dataKel);
            //rowx.add(""+data.get("KATREK"));
            rowx.add(""+dataJenisRek);
            rowx.add(""+statusRekview);
            //rowx.add(""+tbSkpdReklame(Long.valueOf(data.get("REKMAINSKPD"))));
            rowx.add(""+dataUkuran);
            rowx.add(""+data.get("MULAI_IJIN"));
            rowx.add(""+data.get("AKHIR_IJIN"));
            rowx.add(""+data.get("TGLTRANSAKSI"));
            if(statusRek.equals("3")){
                //rowx.add(""+FRMHandler.FormatRupiah(Math.round(pajak)));
                rowx.add(""+FRMHandler.FormatRupiah(Math.round(jmlhPajak)));
                rowx.add(""+FRMHandler.FormatRupiah(Math.round(jbb)));
            }else{
                //rowx.add(""+FRMHandler.FormatRupiah(Math.round(pajak)));
                rowx.add(""+FRMHandler.FormatRupiah(Math.round(jmlhPajak)));
                rowx.add(""+FRMHandler.FormatRupiah(Math.round(denda)));
            }
            
            
            lstData.add(rowx);
            no++;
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
        rowx.add("");//9
        rowx.add("");//10
        rowx.add("");//11
        rowx.add("");//12
        rowx.add("<b>JUMLAH REKLAME</b>");//11
        rowx.add("<b>"+jumlahRek+"</b>");//12
        rowx.add("");//13
        rowx.add("");//13
        rowx.add("<b>Total</b>");//13
        if(statusRek.equals("3")){
            rowx.add(""+FRMHandler.FormatRupiah(Math.round(totalPajak)));//10
            rowx.add(""+FRMHandler.FormatRupiah(Math.round(totalJbb)));//11
        }else{
            rowx.add(""+FRMHandler.FormatRupiah(Math.round(totalPajak)));//10
            rowx.add(""+FRMHandler.FormatRupiah(Math.round(totalDenda)));//11
        }
        
        lstData.add(rowx);
        
        
        return ctrlist.draw();
    }

    //for skpd reklame tbale rincian
    public String tbSkpdReklame(long oidMain){
        String dataTb = "";
        String wrGetJenisReklame = PstReklameSkpdDetail.fieldNames[PstReklameSkpdDetail.FLD_SKPD_MAIN_ID]+"="+oidMain+"";
        Vector getJenisReklame = PstReklameSkpdDetail.listJoinReklameJenis(0, 0, wrGetJenisReklame, "");
        if(getJenisReklame.size()>0){
            int p = 1;
            String spasi = "";
            for (int i = 0; i < getJenisReklame.size(); i++) {
                HashMap dataReklame = (HashMap) getJenisReklame.get(i);
                dataTb +=spasi+"<b>P"+p+")</b> "+dataReklame.get(PstReklameSkpdDetail.fieldNames[PstReklameSkpdDetail.FLD_PANJANG])+" x "
                       + ""+dataReklame.get(PstReklameSkpdDetail.fieldNames[PstReklameSkpdDetail.FLD_LEBAR])+" x "
                       + ""+dataReklame.get(PstReklameSkpdDetail.fieldNames[PstReklameSkpdDetail.FLD_SISI])+" x "
                       + ""+dataReklame.get(PstReklameSkpdDetail.fieldNames[PstReklameSkpdDetail.FLD_JUMLAH])+"";
                p++;
                spasi = "  ";
            }
        }
        return dataTb;
    }

    //for skpd reklame tbale rincian
    public String tbLokasiPemasangan(long oidMain){
        String dataTb = "";
        String wrGetJenisReklame = PstReklameSkpdDetail.fieldNames[PstReklameSkpdDetail.FLD_SKPD_MAIN_ID]+"="+oidMain+"";
        Vector getJenisReklame = PstReklameSkpdDetail.listJoinReklameJenis(0, 0, wrGetJenisReklame, "");
        if(getJenisReklame.size()>0){
            int p = 1;
            String spasi = "";
            for (int i = 0; i < getJenisReklame.size(); i++) {
                HashMap dataReklame = (HashMap) getJenisReklame.get(i);
                dataTb +=spasi+"<b>P"+p+")</b>"+dataReklame.get("LOKASI_REK")+"";
                p++;
                spasi = "  ";
            }
        }
        return dataTb;
    }
    //for skpd reklame tbale rincian
    public String tbKec(long oidMain){
        String dataTb = "";
        String wrGetJenisReklame = PstReklameSkpdDetail.fieldNames[PstReklameSkpdDetail.FLD_SKPD_MAIN_ID]+"="+oidMain+"";
        Vector getJenisReklame = PstReklameSkpdDetail.listJoinReklameJenis(0, 0, wrGetJenisReklame, "");
        if(getJenisReklame.size()>0){
            int p = 1;
            String spasi = "";
            for (int i = 0; i < getJenisReklame.size(); i++) {
                HashMap dataReklame = (HashMap) getJenisReklame.get(i);
                dataTb +=spasi+"<b>P"+p+")</b>"+dataReklame.get("KEC")+"";
                p++;
                spasi = "  ";
            }
        }
        return dataTb;
    }
    //for skpd reklame tbale rincian
    public String tbKel(long oidMain){
        String dataTb = "";
        String wrGetJenisReklame = PstReklameSkpdDetail.fieldNames[PstReklameSkpdDetail.FLD_SKPD_MAIN_ID]+"="+oidMain+"";
        Vector getJenisReklame = PstReklameSkpdDetail.listJoinReklameJenis(0, 0, wrGetJenisReklame, "");
        if(getJenisReklame.size()>0){
            int p = 1;
            String spasi = "";
            for (int i = 0; i < getJenisReklame.size(); i++) {
                HashMap dataReklame = (HashMap) getJenisReklame.get(i);
                dataTb +=spasi+"<b>P"+p+")</b>"+dataReklame.get("KEL")+"";
                p++;
                spasi = "  ";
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
    int statusRek = FRMQueryString.requestInt(request,"schStatusRek");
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
    Long kategoriRek = FRMQueryString.requestLong(request,FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_ID_KATEGORI]);
    String searchTerm = FRMQueryString.requestString(request,"DataTabelSch");
    Long jenisRek = FRMQueryString.requestLong(request,FrmReklameSkpdDetail.fieldNames[FrmReklameSkpdDetail.FRM_FIELD_REK_JENIS_ID]);
    
    String typeSearch = FRMQueryString.requestString(request,"typeSearch");

    
    String reklameKat = "";
    if(kategoriRek !=0){
        ReklameKategori entrek = PstReklameKategori.fetchExc(kategoriRek);
        reklameKat =" "+entrek.getNama();
    }
    String status = "";
    if(statusRek != 0){
        Reklamepermohonan entpermo = PstReklamepermohonan.fetchExc(Long.valueOf(statusRek));
        status = " "+entpermo.getJenis_permohonan();
    }
    
    String whereClause = " 1=1 ";
    if (searchTerm.equals("")){
            whereClause +="";
    }else{
        whereClause +=" AND ("+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_NPWPD]+" like '%"+searchTerm+"%'";
        whereClause +=" or "+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_ID_ESPTPD]+" like '%"+searchTerm+"%'";
        whereClause +=" or "+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_NOMER_PAJAK]+" like '%"+searchTerm+"%'";
        whereClause +=" or "+PstReklamepermohonan.TBL_REKLAMEPERMOHONAN+"."+PstReklamepermohonan.fieldNames[PstReklamepermohonan.FLD_JENIS_PERMOHONAN]+" like '%"+searchTerm+"%'";
        whereClause +=" or "+PstJenisKetetapan.TBL_JENIS_KETETAPAN+"."+PstJenisKetetapan.fieldNames[PstJenisKetetapan.FLD_JENIS_KETETAPAN_NAME]+" like '%"+searchTerm+"%'";
        whereClause +=" or "+PstNamaBadan.TBL_NAMABADAN+"."+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NAMA_BADAN]+" like '%"+searchTerm+"%'";
        whereClause +=" or "+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_REKLAME_ISI]+" like '%"+searchTerm+"%'";
        whereClause +=" or "+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_TANGGAL_SELESAI_IJIN]+" like '%"+searchTerm+"%'";
        whereClause += ")\n";
    }
    
    if(!tglawal.equals("0") && !tglakhir.equals("0") && typeSearch.equals("1")){
        if(statusRek == AppSetting.JNS_PERMOHONAN_BELUM){
            whereClause += " AND`"+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_TANGGAL_SELESAI_IJIN]+"` BETWEEN '"+tglawal+"' AND '"+tglakhir+" 23:59:59' \n";
        }else{
            if(statusTagihan.equals("1")){
                whereClause += " AND`"+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_REG_DATE]+"` BETWEEN '"+tglawal+"' AND '"+tglakhir+" 23:59:59' \n";
//                whereClause += " And view_e_sptpd.`TGL_INPUT` BETWEEN '"+tglawal+"' AND '"+tglakhir+" 23:59:59' \n"; 
            }else if(statusTagihan.equals("2")){
                whereClause += " And `"+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"`.`"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_TGLTRANSAKSI]+"` BETWEEN '"+tglawal+"' AND '"+tglakhir+" 23:59:59' \n"; 
            }else{
                whereClause += " And view_e_sptpd.`TGL_INPUT` BETWEEN '"+tglawal+"' AND '"+tglakhir+" 23:59:59' \n"; 
            }
        }
    }
       
    String WeCategory = " "+whereClause;
    if(jenisPajak != ""){
       WeCategory +=" And "+PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_PAJAK]+"="+jenisPajak+"\n";
    }if(jenisDokumen != ""){
        WeCategory +=" And "+PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_LAPORAN]+"="+jenisDokumen+"\n";
    }if(abtJenis != "") {
       WeCategory += " And "+PstNamaBadan.fieldNames[PstNamaBadan.FLD_ABT_JENIS_ID]+"="+abtJenis+"\n";
    }if(statusRek != 0 && statusRek == AppSetting.JNS_PERMOHONAN_TURUN){//&& jenisPajak.equals(""+AppSetting.TYPE_REPORT_REKLAME)) {
       WeCategory += " AND "+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_STATUS]+"="+statusRek+"\n";
    }else if(statusRek != 0){// && jenisPajak.equals(""+AppSetting.TYPE_REPORT_REKLAME)){
        if(statusRek == AppSetting.JNS_PERMOHONAN_BELUM){
            WeCategory  += " AND "+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_SKPD_MAIN_ID]+" "
                        + "NOT IN (SELECT rekchild."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_ID_SKPD_PARENT]+" \n"
                        + "FROM "+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+" rekchild \n"
                        + "WHERE rekchild."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_NOMER_PAJAK]+" = "
                        + ""+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_NOMER_PAJAK]+")\n";
            WeCategory  += " AND "+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_STATUS]+" != "+AppSetting.JNS_PERMOHONAN_TURUN+"\n";
        }else{
            WeCategory += " And "+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_JENIS_PERMOHONAN]+"="+statusRek+"\n";
            WeCategory += " AND "+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_STATUS]+"!=3\n";
        }
    }else{
        WeCategory += " AND "+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_STATUS]+"!=3\n";
    }
    
    //jenis usaha
    if(jenisUsaha != ""){
        WeCategory += " And "+PstNamaBadan.fieldNames[PstNamaBadan.FLD_KODE_JENIS_USAHA]+"="+jenisUsaha+"\n";
    }
    //per bulan
    if(blnBulan != "" && blnTahun != "" && typeSearch.equals("2")){
        if(statusRek == AppSetting.JNS_PERMOHONAN_BELUM){
                WeCategory += " And (MONTH(`"+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_TANGGAL_SELESAI_IJIN]+"`) = '"+blnBulan+"'";
                WeCategory += " And YEAR(`"+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_TANGGAL_SELESAI_IJIN]+"`)='"+blnTahun+"')\n";
        }else{
            if(statusTagihan.equals("1")){
                WeCategory += " And (MONTH(`"+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_REG_DATE]+"`) = '"+blnBulan+"'";
                WeCategory += " And YEAR(`"+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_REG_DATE]+"`)='"+blnTahun+"')\n";

//                WeCategory += " And (MONTH(`"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_TGL_INPUT]+"`) = '"+blnBulan+"'";
//                WeCategory += " And YEAR(`"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_TGL_INPUT]+"`)='"+blnTahun+"')\n";
            }else if(statusTagihan.equals("2")){
                WeCategory += " And (MONTH(`"+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"`.`"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_TGLTRANSAKSI]+"`) = '"+blnBulan+"'";
                WeCategory += " And YEAR(`"+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"`.`"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_TGLTRANSAKSI]+"`)='"+blnTahun+"')\n";
            }else{
                WeCategory += " And (MONTH(`"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_TGL_INPUT]+"`) = '"+blnBulan+"'";
                WeCategory += " And YEAR(`"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_TGL_INPUT]+"`)='"+blnTahun+"')\n";
            }
        }
    }
    //pertahun
    if(tahun != "" && typeSearch.equals("3")){
        if(statusRek == AppSetting.JNS_PERMOHONAN_BELUM){
            WeCategory += " And YEAR(`"+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_TANGGAL_SELESAI_IJIN]+"`)='"+tahun+"'\n";
        }else{
            if(statusTagihan.equals("1")){
                WeCategory += " And YEAR(`"+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_REG_DATE]+"`)='"+tahun+"'\n";
                //WeCategory += " And "+PstESPTPD.fieldNames[PstESPTPD.FLD_TAHUN_PAJAK]+"="+tahun+"\n";
            }else if(statusTagihan.equals("2")){
                WeCategory += " And YEAR(`"+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"`.`"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_TGLTRANSAKSI]+"`)='"+tahun+"'\n";
            }else{
                WeCategory += " And "+PstESPTPD.fieldNames[PstESPTPD.FLD_TAHUN_PAJAK]+"="+tahun+"\n";
            }
        }
    }
    //mencari hanya reklame
    WeCategory += " And "+PstNamaBadan.fieldNames[PstNamaBadan.FLD_KODE_JENIS_WP]+"="+AppSetting.TYPE_REPORT_REKLAME+"\n";
    WeCategory += " And "+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_PAJAK]+"="+AppSetting.TYPE_REPORT_REKLAME+"\n";
    //mencari berdasarkan status tagihan blm bayar /sedah bayar
//    if(statusTagihan.equals("2")){
//        WeCategory  += " AND `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_ID_ESPTPD]+"` "
//                    + "IN ( SELECT `"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_NOID]+"` "
//                    + "FROM `"+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"`)\n";
//    }else if(statusTagihan.equals("1")){
//        WeCategory  += " AND `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_ID_ESPTPD]+"` "
//                    + "NOT IN ( SELECT `"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_NOID]+"` "
//                    + "FROM `"+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"`)\n";
//    }

    //mencari berdasrkan no pajak
    if(!noPajak.equals("")){
        WeCategory += " AND "+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_NOMER_PAJAK]+"="+noPajak+"\n";
    }
    //mencari kecamatan
    if(!kecamatan.equals("") && !kecamatan.equals("0")){
        WeCategory += " AND rekdetail."+PstReklameSkpdDetail.fieldNames[PstReklameSkpdDetail.FLD_ID_KEC]+"="+kecamatan+"\n";
    }
    //mencari kecamatan
    if(!kelurahan.equals("") && !kelurahan.equals("0")){
        WeCategory += " AND rekdetail."+PstReklameSkpdDetail.fieldNames[PstReklameSkpdDetail.FLD_ID_KEL]+"="+kelurahan+"\n";
    }
    //kategori rek
    if(kategoriRek != 0){
        WeCategory += " AND "+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_ID_KATEGORI]+"="+kategoriRek+"\n";
    }
    //jenis reklame
    if(kategoriRek !=0 && jenisRek != 0){
        WeCategory += " AND rekdetail."+PstReklameSkpdDetail.fieldNames[PstReklameSkpdDetail.FLD_REK_JENIS_ID]+"="+jenisRek+"\n";
    }
    //untuk mencari tagihan yang tidak mempunyai skpdkb
//    WeCategory  += " AND `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_ID_ESPTPD]+"` "
//                + "NOT IN (SELECT `"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_SKPDKB_KD_PARENT]+"` "
//                + "FROM `"+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"`)";
    
    String wrJthTempo = typeSearch+","+jthBulan+","+jthTahun;
    //String ordeBy = " `"+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_NOMER_REGISTER]+"` ASC";
    String ordeBy = " `"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_NOMER_REGISTER]+"` ASC";
    Vector listAlltagihan = new Vector();
    listAlltagihan = PstESPTPD.listTagihanRekBlmBayar(0, 0, WeCategory, ordeBy,wrJthTempo);
    
%>
<%@ page contentType="application/vnd.ms-excel" pageEncoding="ISO-8859-1" %>
<%
    int col = 18;
    int height = 20;
    String titleRepost = "";
    
    if(jenisDokumen.equals("1")){
        titleRepost = "PIUTANG KURANG BAYAR";
    }else{
        titleRepost = "PIUTANG";
    }
%>
<html>
    <head>
        <meta charset="UTF-8">
        <title>Report</title>
    </head>
    <body class="skin-blue">
        <table width="100%" cellspacing="0" cellpadding="3">
                <tr align="left" valign="top">
                    <td height="<%=height%>" colspan="<%=col%>" valign="middle"  class="command">
                        <b><center><strong>KABUPATEN TABANAN</strong></center></b>
                    </td>
                </tr>
                <tr align="left" valign="top">
                    <%if(typeSearch.equals("1")){%>
                    <td height="<%=height%>" colspan="<%=col%>" valign="middle"  class="command">
                        <b>
                            <strong>
                                <center>REPORT <%=titleRepost%> PAJAK REKLAME<%=reklameKat%><%=status%> HARIAN <%=tglawal%> S/D <%=tglakhir%></center>
                            </strong>
                        </b>
                    </td>
                    <%}else if(typeSearch.equals("2")){%>
                    <td height="<%=height%>" colspan="<%=col%>" valign="middle"  class="command">
                        <b>
                            <strong>
                                <center>REPORT <%=titleRepost%> PAJAK REKLAME<%=reklameKat%><%=status%> BULAN <%=indoMonth[Integer.valueOf(blnBulan)-1]%> TAHUN <%=blnTahun%></center>
                            </strong>
                        </b>
                    </td>
                    <%}else if(typeSearch.equals("3")){%>
                    <td height="<%=height%>" colspan="<%=col%>" valign="middle"  class="command">
                        <b>
                            <strong>
                                <center>REPORT <%=titleRepost%> PAJAK REKLAME<%=reklameKat%><%=status%> TAHUN <%=tahun %></center>
                            </strong>
                        </b>
                    </td>
                    <%}else if(typeSearch.equals("4")){%>
                    <td height="<%=height%>" colspan="<%=col%>" valign="middle"  class="command">
                        <b>
                            <strong>
                                <center>REPORT <%=titleRepost%> PAJAK REKLAME<%=reklameKat%><%=status%> JATUH TEMPO BULAN <%=indoMonth[Integer.valueOf(blnBulan)-1]%> TAHUN <%=blnTahun%></center>
                            </strong>
                        </b>
                    </td>
                    <%}else{%>
                    <td height="<%=height%>" colspan="<%=col%>" valign="middle"  class="command">
                        <b>
                            <strong>
                                <center>REPORT <%=titleRepost%> PAJAK REKLAME<%=reklameKat%><%=status%> </center>
                            </strong>
                        </b>
                    </td>
                    <%}%>
                </tr>
        </table>
         <%=drawListDataPaymentPBBDispenda(0, listAlltagihan, request)%>
         
         <%
        NamaKabid namaKabid = new NamaKabid();
        Formater formats = new Formater();
        String wrKabib = "`TANGGAL_BERLAKU` < '"+formats.formatDate(new Date(), "yyyy-MM-dd")+"'";
        Vector namaKabib = PstNamaKabid.list(0, 0, wrKabib, " `TANGGAL_BERLAKU` DESC LIMIT 1");
        for (int i = 0; i < namaKabib.size(); i++) {
            namaKabid = (NamaKabid) namaKabib.get(i);
        }
        String namakabib = namaKabid.getNama_kabid();//PstSystemProperty.getValueByName("NAMA_KEPALA_BIDANG");
        String nipkabib = namaKabid.getNip();//PstSystemProperty.getValueByName("NIP_KEPALA_BIDANG");
         %>
        <br>
        <table width="100%" cellspacing="0" cellpadding="3">
            <tr align="left" valign="top">
                <td colspan="15" valign="middle" class="command">
                </td>
                <td colspan="3" valign="middle" class="command">
                    <center><b><strong>KEPALA BIDANG PAJAK DAERAH LAINNYA, DANA TRANSFER</strong> </b></center>
                </td>
            </tr>
            <tr align="left" valign="top">
                <td colspan="15" valign="middle" class="command">
                </td>
                <td colspan="3" valign="middle" class="command">
                    <center><b><strong>DAN PENERIMAAN LAIN-LAIN</strong> </b></center>
                </td>
            </tr>
            <tr align="left" valign="top">
                <td height="50" colspan="15" valign="middle" class="command">
                </td>
                <td height="50" colspan="3" valign="middle" class="command">
                </td>
            </tr>
            <tr align="left" valign="top">
                <td colspan="15" valign="middle" class="command">
                </td>
                <td colspan="3" valign="middle" class="command">
                    <center><b><strong><div style='text-decoration: underline'><%=namakabib%></div></strong> </b></center>
                </td>
            </tr>
            <tr align="left" valign="top">
                <td colspan="15" valign="middle" class="command">
                </td>
                <td colspan="3" valign="middle" class="command">
                    <center><b ><strong>Pembina</strong> </b></center>
                </td>
            </tr>
            <tr align="left" valign="top">
                <td colspan="15" valign="middle" class="command">
                </td>
                <td colspan="3" valign="middle" class="command">
                    <center><b><strong>NIP.<%=nipkabib%></strong> </b></center>
                </td>
            </tr>
        </table>
    </body>
</html>

<%response.setHeader("Content-Disposition","attachment;filename=Laporan Reklame Belum Bayar.xls"); %>