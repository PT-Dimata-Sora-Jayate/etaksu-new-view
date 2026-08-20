<%@page import="com.dimata.wpupload.entity.namaKabid.PstNamaKabid"%>
<%@page import="com.dimata.wpupload.entity.namaKabid.NamaKabid"%>
<%@page import="com.dimata.wpupload.entity.reklame.PstReklameKategoriLokasi"%>
<%@page import="com.dimata.wpupload.entity.reklame.ReklameKategoriLokasi"%>
<%@page import="com.dimata.wpupload.entity.parkir.TarifParkir"%>
<%@page import="com.dimata.wpupload.entity.parkir.PstTarifParkir"%>
<%@page import="java.text.SimpleDateFormat"%>
<%@page import="com.dimata.wpupload.entity.reklame.Reklamedenda"%>
<%@page import="com.dimata.wpupload.entity.reklame.PstReklamedenda"%>
<%@page import="com.dimata.wpupload.entity.esptpd.PstReklame_jbb"%>
<%@page import="com.dimata.wpupload.entity.esptpd.Reklame_jbb"%>
<%@page import="com.dimata.iklan.entity.periode_rek.PstRekPeriode"%>
<%@page import="com.dimata.iklan.entity.periode_rek.RekPeriode"%>
<%@page import="com.dimata.iklan.entity.jenis_rek.PstRekJenis"%>
<%@page import="com.dimata.wpupload.entity.esptpd.PstReklameSkpdDetail"%>
<%@page import="com.dimata.wpupload.entity.esptpd.PstReklameSkpdMain"%>
<%@page import="com.dimata.wpupload.entity.esptpd.ReklameSkpdMain"%>
<%@page import="java.util.HashMap"%>
<%@page import="com.dimata.dtaxintegration.entity.payment.PaymentPhrforOpenPhr"%>
<%@page import="com.dimata.dtaxintegration.entity.payment.PstPaymentPhrforOpenPhr"%>
<%@page import="com.dimata.abt_pdam.entity.jenisPajak.JenisPajak"%>
<%@page import="com.dimata.wpupload.entity.wpnamabadan.JenisUsaha"%>
<%@page import="com.dimata.abt_pdam.entity.jenisPajak.PstJenisPajak"%>
<%@page import="com.dimata.wpupload.entity.mapingLaporan.Mappinglaporan"%>
<%@page import="com.dimata.wpupload.entity.mapingLaporan.PstMappinglaporan"%>
<%@page import="com.dimata.wponline.entity.abt.PstABTMasterDetail"%>
<%@page import="com.dimata.wponline.entity.abt.PstAbtMasterMain"%>
<%@page import="com.dimata.wponline.entity.abt.ABTMasterDetail"%>
<%@page import="com.dimata.wponline.entity.abt.AbtMasterMain"%>
<%@page import="com.dimata.harisma.entity.masterdata.DocMasterTemplate"%>
<%@page import="com.dimata.harisma.entity.masterdata.PstDocMasterTemplate"%>
<%@page import="com.dimata.wpupload.entity.wpnamabadan.Subjenisusaha"%>
<%@page import="com.dimata.wpupload.entity.wpnamabadan.PstSubjenisusaha"%>
<%@page import="com.dimata.wpupload.entity.wpnamabadan.PstJenisUsaha"%>
<%@page import="com.dimata.common.entity.system.PstSystemProperty"%>
<%@page import="com.dimata.common.entity.system.SystemProperty"%>
<%@page import="com.dimata.webclient.AppSetting"%>
<%@page import="com.dimata.wpupload.entity.compareesptpd.CompareEsptpd"%>
<%@page import="com.dimata.wpupload.entity.compareesptpd.PstCompareEsptpd"%>
<%@page import="java.text.DecimalFormatSymbols"%>
<%@page import="java.text.DecimalFormat"%>
<%@page import="com.dimata.qdep.form.FRMQueryString"%>
<%@page import="com.dimata.gui.jsp.ControlCombo"%>
<%@page import="java.util.Calendar"%>
<%@page import="com.dimata.util.Command"%>
<%@page import="com.dimata.util.Formater"%>
<%@page import="java.util.Date"%>
<%@page import="com.dimata.wpupload.form.esptpd.FrmESPTPD"%>
<%@page import="com.dimata.wpupload.form.wpnamabadan.FrmNamaBadan"%>
<%@page import="com.dimata.wpupload.entity.esptpd.PstESPTPD"%>
<%@page import="com.dimata.wpupload.entity.wpuser.PstAppUserWP"%>
<%@page import="com.dimata.wpupload.entity.wpnamabadan.PstNamaBadan"%>
<%@page import="com.dimata.wpupload.entity.wpnamabadan.NamaBadan"%>
<%@page import="com.dimata.wpupload.entity.esptpd.ESPTPD"%>
<%@page import="java.util.Vector"%>
<%@page import="org.apache.commons.lang.StringEscapeUtils"%>


<%@ include file = "../main/javainit.jsp" %>
<%    String[] indoMonth = {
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
        
    //sysprop
    
    String param = FRMQueryString.requestString(request, "param");
    String[] paramSplit = param.split(" ");
    String npwpd = paramSplit[0];

    if (paramSplit[1].length() < 2) {
        paramSplit[1] = "0" + paramSplit[1];
    }

    String pattern = "###,###.###";
    DecimalFormat rpformat = new DecimalFormat(pattern);

    Vector listNamaBadan = new Vector(1, 1);
    Vector listWajipPajak = new Vector(1, 1);
    //Vector listESPTPD = new Vector (1,1);
    Vector listCompareESPTPD = new Vector(1, 1);
    Vector listDataPembayaran = new Vector(1, 1);

    ESPTPD esptpd = new ESPTPD();
    NamaBadan namaBadan = new NamaBadan();
    NamaBadan namaWajipPajak = new NamaBadan();
    CompareEsptpd compareEsptpd = new CompareEsptpd();

    npwpd = (npwpd != "" ? npwpd : "");
    String whereclause = "";
    if (!npwpd.equals("")) {
        whereclause = "`view_e_sptpd`.NPWPD = '" + npwpd + "' AND `KODE_ID_ESPTPD` = " + paramSplit[4] + " ";
    } else {
        whereclause = "`KODE_ID_ESPTPD` = " + paramSplit[4] + " ";
    }

    String idUser = "";
    if (npwpd.equals("")) {
        listNamaBadan = PstNamaBadan.listJoinSpt(0, 0, " namaBadan." + PstNamaBadan.fieldNames[PstNamaBadan.FLD_PARENT_ID] + "<>0", "");
        listWajipPajak = PstNamaBadan.listJoinSpt(0, 0, " namaBadan." + PstNamaBadan.fieldNames[PstNamaBadan.FLD_PARENT_ID] + "=0", "");
        //listCompareESPTPD = PstCompareEsptpd.listJoin(0, 0, whereclause, "" ,paramSplit[5],"0","0");
        listCompareESPTPD = PstESPTPD.list(0, 0, whereclause, "");
        //listCompareESPTPD = PstCompareEsptpd.listJoin(0, 0, "viewUser."+PstAppUserWP.fieldNames[PstAppUserWP.FLD_USER_ID]+"='"+userIdWP+"' and sptpd."+PstESPTPD.fieldNames[PstESPTPD.FLD_MASA_PAJAK]+"='"+paramSplit[1]+"' and sptpd."+PstESPTPD.fieldNames[PstESPTPD.FLD_TAHUN_PAJAK]+"='"+paramSplit[2]+"'", "");

    } else {
        listNamaBadan = PstNamaBadan.listJoinSpt(0, 0,
                "viewUser." + PstAppUserWP.fieldNames[PstAppUserWP.FLD_USER_ID] + "='" + npwpd + "' And namaBadan." + PstNamaBadan.fieldNames[PstNamaBadan.FLD_PARENT_ID] + "<>0", "");
        listWajipPajak = PstNamaBadan.listJoinSpt(0, 0,
                "viewUser." + PstAppUserWP.fieldNames[PstAppUserWP.FLD_USER_ID] + "='" + npwpd + "' And namaBadan." + PstNamaBadan.fieldNames[PstNamaBadan.FLD_PARENT_ID] + "=0", "");
        //listCompareESPTPD = PstCompareEsptpd.listJoin(0, 0, whereclause, "" ,paramSplit[5],"0","0");
        listCompareESPTPD = PstESPTPD.list(0, 0, whereclause, "");
        //listCompareESPTPD = PstCompareEsptpd.listJoin(0, 0, "viewUser."+PstAppUserWP.fieldNames[PstAppUserWP.FLD_USER_ID]+"='"+userIdWP+"' and sptpd."+PstESPTPD.fieldNames[PstESPTPD.FLD_MASA_PAJAK]+"='"+paramSplit[1]+"' and sptpd."+PstESPTPD.fieldNames[PstESPTPD.FLD_TAHUN_PAJAK]+"='"+paramSplit[2]+"'", "");
    }

    if (listNamaBadan.size() != 0) {
        namaBadan = (NamaBadan) listNamaBadan.get(0);
    }
    if (listWajipPajak.size() != 0) {
        namaWajipPajak = (NamaBadan) listWajipPajak.get(0);
    }

    ESPTPD entEsptpd = new ESPTPD();
    PaymentPhrforOpenPhr entPaymentPhrforOpenPhr = new PaymentPhrforOpenPhr();
    if (listCompareESPTPD.size() != 0) {
        entEsptpd = (ESPTPD) listCompareESPTPD.get(0);
        listDataPembayaran = PstPaymentPhrforOpenPhr.list(0, 0, PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_NOID] + "=" + entEsptpd.geteOid(), "");
        if (listDataPembayaran.size() > 0) {
            entPaymentPhrforOpenPhr = (PaymentPhrforOpenPhr) listDataPembayaran.get(0);
        }
    }

    //get all piutang
    String wrGetTagihan = " " + PstESPTPD.fieldNames[PstESPTPD.FLD_NPWPD] + "='" + namaBadan.getNbNPWPD() + "' AND ";
//           wrGetTagihan += PstESPTPD.fieldNames[PstESPTPD.FLD_TAHUN_PAJAK]+"='"+entEsptpd.getETahunPajak()+"'";
    wrGetTagihan += PstESPTPD.fieldNames[PstESPTPD.FLD_MASA_PAJAK] + " BETWEEN '01' and '" + entEsptpd.getEMasaPajak() + "'";
    Vector dataTagihanAll = PstESPTPD.getTagihanByYear(wrGetTagihan);
    double allTagihan = 0;
    if (dataTagihanAll.size() > 0 && entEsptpd.getTypePajak() != AppSetting.TYPE_REPORT_REKLAME) {
        for (int i = 0; i < dataTagihanAll.size(); i++) {
            HashMap<String, String> dataTagigan = (HashMap) dataTagihanAll.get(i);
            double services = Double.valueOf(dataTagigan.get("service"));
            double realServices = (services / Double.valueOf(namaBadan.getNbTarif())) * 100;
            allTagihan += realServices + Double.valueOf(dataTagigan.get("tagihan"));
        }
    }

    //getNo Ketetapan
    String NoKetetapan = "";
    if (entEsptpd.getTypeLaporan() == AppSetting.TYPE_LAPORAN_SPTPD || entEsptpd.getTypeLaporan() == AppSetting.TYPE_LAPORAN_SPTPDN) {
        NoKetetapan = "" + entEsptpd.geteOid();
    } else if (entEsptpd.getTypeLaporan() == AppSetting.TYPE_LAPORAN_SKPD || entEsptpd.getTypeLaporan() == AppSetting.TYPE_LAPORAN_SKPDN) {
        NoKetetapan = "" + entEsptpd.geteOid();//geteNoSktpd();
    }

    //get jenis usaha
    String DjenisUsaha = "";
    String WrJenisUsaha = PstJenisUsaha.fieldNames[PstJenisUsaha.FLD_NOMER] + "=" + namaBadan.getNbJenisUsaha();
    Vector getJnsUsaha = PstSubjenisusaha.list(0, 0, WrJenisUsaha, "");
    Subjenisusaha entSubjenisusaha = new Subjenisusaha();
    if (getJnsUsaha.size() > 0) {
        entSubjenisusaha = (Subjenisusaha) getJnsUsaha.get(0);
        DjenisUsaha = entSubjenisusaha.getNama();
    } else {
        DjenisUsaha = "Data Tidak Relevan";
    }

    //String jenis usaha
    String JenisPajakLaporan = "";
    if (entEsptpd.getTypePajak() == AppSetting.TYPE_REPORT_PHR) {
        Vector getJenisPajak = PstJenisUsaha.list(0, 0, PstJenisUsaha.fieldNames[PstJenisUsaha.FLD_NOMER] + "=" + entSubjenisusaha.getKd1(), "");
        if (getJenisPajak.size() > 0) {
            JenisUsaha entjJenisUsaha = (JenisUsaha) getJenisPajak.get(0);
            JenisPajakLaporan = entjJenisUsaha.getNama();
        }
    } else {
        Vector getJenisPajak = PstJenisPajak.list(0, 0, PstJenisPajak.fieldNames[PstJenisPajak.FLD_OID_JENIS] + "=" + entEsptpd.getTypePajak(), "");
        if (getJenisPajak.size() > 0) {
            JenisPajak entJenisPajak = (JenisPajak) getJenisPajak.get(0);
            JenisPajakLaporan = entJenisPajak.getNama();
        }
    }

    String namaWajibPajak = namaBadan.getNbNama();
    int jmlNama = namaWajibPajak.length();
    if (jmlNama > 52) {
        namaWajibPajak = namaWajibPajak.substring(0, 51);
    } else if (jmlNama < 52) {
        int selisih = 52 - jmlNama;
        for (int i = 1; i <= selisih; i++) {
            namaWajibPajak = namaWajibPajak + " ";
        }
    }

    String alamatWajibPajak = namaBadan.getNbAlamat();
    int jmlAlamat = alamatWajibPajak.length();
    if (jmlAlamat > 52) {
        alamatWajibPajak = alamatWajibPajak.substring(0, 51);
    } else if (jmlAlamat < 52) {
        int selisih = 52 - jmlAlamat;
        for (int i = 1; i <= selisih; i++) {
            alamatWajibPajak = alamatWajibPajak + " ";
        }
    }

    //char jenisPajak = npwpd.charAt(0);
    String masaPajak = paramSplit[1];
    String tahunPajak = paramSplit[2];
    String noTelepon = namaBadan.getnNoTelepon();
    int lampiran = Integer.parseInt(paramSplit[3]);

    int jmlNoTelepon = noTelepon.length();
    if (jmlNoTelepon < 11) {
        int selisih = 11 - jmlNoTelepon;
        for (int i = 1; i <= selisih; i++) {
            noTelepon = noTelepon + " ";
        }
    }

    String titletgld = entEsptpd.getEMasaPajak();//compareEsptpd.getCompareEMasaPajak();
    String[] titletgl1 = titletgld.split("");
    String chek = titletgl1[0];
    int blntit = 0;
    if (chek.equals("0")) {
        blntit = Integer.valueOf(titletgl1[1]);
    } else {
        blntit = Integer.valueOf(titletgld);
    }

    //date now
    Calendar cal = Calendar.getInstance();
    int currentDate = cal.get(Calendar.DATE);
    int currentmonth = cal.get(Calendar.MONTH);
    int currentYear = cal.get(Calendar.YEAR);//Calendar.getInstance().get(Calendar.YEAR);
    int nowYear = currentYear;
    int nowMonth = currentmonth + 1;
    int nowDate = currentDate;
    String DateNowYear = nowDate + " " + indoMonth[nowMonth] + "";
    String NowYear = "" + nowYear;
    //get old piutang
    PstESPTPD pstESPTPD = new PstESPTPD();
    double piutangold = 0;
    double Realisai = pstESPTPD.PembayaranTbpiutang(entEsptpd.getETahunPajak(), "", "", 0, namaBadan.getOID(), String.valueOf(nowMonth), "40");
    double potensi = pstESPTPD.DataRealisaiPiutang(entEsptpd.getETahunPajak(), "", "", 0, namaBadan.getOID(), String.valueOf(nowMonth), "40");
    double piutang = potensi - Realisai;

    NamaKabid namaKabid = new NamaKabid();
    String wrKabib = "`TANGGAL_BERLAKU` < '"+entEsptpd.getETglInput()+"'";
    Vector namaKabib = PstNamaKabid.list(0, 0, wrKabib, " `TANGGAL_BERLAKU` DESC LIMIT 1");
    for (int i = 0; i < namaKabib.size(); i++) {
        namaKabid = (NamaKabid) namaKabib.get(i);
    }
    String namakabib = namaKabid.getNama_kabid();//PstSystemProperty.getValueByName("NAMA_KEPALA_BIDANG");
    String nipkabib = namaKabid.getNip();//PstSystemProperty.getValueByName("NIP_KEPALA_BIDANG");

%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
    <head>
        <title>Print Ketetapan | <%=appName%></title>
        <link href="<%=approot%>/imgcompany/tabanan.png" rel="shortcut icon" />
        <link href="../styles/wpupload/css/bootstrap.min.css" rel="stylesheet">
        <link href="../styles/wpupload/css/bootstrap-responsive.min.css" rel="stylesheet">
        <link href="../styles/wpupload/css/font-google.css" rel="stylesheet">
        <link href="../styles/wpupload/css/font-awesome.css" rel="stylesheet">
        <link href="../styles/wpupload/css/style.css" rel="stylesheet">
        <script type="text/javascript" src="../styles/jquery.js"></script> 
        <script type="text/javascript" src="../styles/jQuery.print.js"></script> 
        <script src="https://cdnjs.cloudflare.com/ajax/libs/jspdf/0.9.0rc1/jspdf.min.js"></script>
        <script src="https://cdnjs.cloudflare.com/ajax/libs/html2canvas/0.4.1/html2canvas.min.js"></script>
        <script src="https://cdnjs.cloudflare.com/ajax/libs/html2canvas/1.4.1/html2canvas.min.js"></script>
        <script src="https://cdnjs.cloudflare.com/ajax/libs/jspdf/2.5.1/jspdf.umd.min.js"></script>

        <style>
            body{
                font-size:12px;	
            }
            .squarelabel{
                float:left;
                height:20px;
                line-height:20px;
            }
            .square{
                float:left;
                width:20px;
                height:20px;
                border: thin solid grey;
                margin-left:20px;
                text-align: center;
            }

            .square2{
                float:left;
                width:20px;
                height:20px;
                border: thin solid grey;
                text-align: center;
            }
            .square3{
                float:left;
                width:20px;
                height:20px;
                border: thin solid grey;
                border-left:none;
                text-align: center;
            }
            .square4{
                float:left;
                width:20px;
                height:20px;
                border: thin solid grey;
                margin-left:20px;
                text-align: center;
            }
            .square5{
                float:left;
                width:20px;
                height:20px;
                border: thin solid grey;
                border-top:none;
                text-align: center;

            }
            .square6{
                float:left;
                width:20px;
                height:20px;
                border: thin solid grey;
                border-left:none;
                border-top:none;
                text-align: center;
            }
            .square7{
                float:left;
                width:20px;
                height:20px;
                border: thin solid grey;
                text-align:center;
                line-height:20px;
            }
            .square8{
                float:left;
                width:200px;
                height:20px;
                border: thin solid grey;
                border-left:none;
                text-align:right;
                line-height:20px;
                padding-right: 10px;
            }
            .square9{
                float:left;
                width:20px;
                height:20px;
                border-bottom: thin solid grey;
                margin-left:20px;
                text-align: center;
            }
            .square10{
                float:left;
                width:20px;
                height:20px;
                border-bottom: thin solid grey;
                text-align: center;
            }
            .space{
                margin-left:10px;
            }
            .space2{
                margin-left:20px;
            }
            .transform{
                /*transform: rotate(90deg);*/
                margin-top: 10px;
            }
            .tablereport {
                width:20cm;
                margin: 0 auto; /* Pusatkan elemen jika diperlukan */
                padding: 10px; /* Hindari konten terlalu rapat */
                box-sizing: border-box; /* Tambahkan ini agar padding tidak memengaruhi lebar */
            }
            .tablereport table{
                margin-left:20px;
            }
            @media print{
                .conbtn {display:none;}
            }
            @media print {
                html, body {
                    border: 1px solid white;
                    height: 99%;
                    page-break-after: avoid;
                    page-break-before: avoid;
                }
            }
        </style>
    </head>
    <%
        String patternAbt = "#.##";
        DecimalFormat totValfrmt = new DecimalFormat(patternAbt);
        String omset = (entEsptpd.getEJumlahOmzet().equals("") ? "0" : entEsptpd.getEJumlahOmzet());
        double partotalVal = Double.valueOf(totValfrmt.format(Double.valueOf(omset)));// Double.valueOf(paramSplit[6])));
    %>
    <%!    //untuk abt
        public String DrawTabel(double partotalVal, NamaBadan namaBadan) {
            double total = 0.0;
            double tPajakTerutang = 0.0;
            double pajak = 0.0;
            double valtmp = 0.0;
            String data = " ";
            NamaBadan entBadan = new NamaBadan();
            AbtMasterMain entAbtMasterMain = new AbtMasterMain();
            ABTMasterDetail entABTMasterDetail = new ABTMasterDetail();

            String patterns = "###,###.###";
            DecimalFormat rupiah = new DecimalFormat(patterns);
            data += "<center>\n"
                    + "                                                    <table border=\"1\" width='90%'>"
                    + "                                                       <tr>\n"
                    + "                                                           <td><center>Volume</center></td>\n"
                    + "                                                           <td><center>Harga<br>Dasar Air<br>(M3)</center></td>\n"
                    + "                                                           <td><center>NPAT</center></td>\n"
                    + "                                                           <td><center>Tarif</center></td>\n"
                    + "                                                           <td><center>Pajak Terutang (Rp.)</center></td>"
                    + "                                                           <td><center>Keterangan</center></td>"
                    + "                                                    </tr>"
                    + "                                                    <tr>"
                    + "                                                           <td><center>1</center></td>\n"
                    + "                                                           <td><center>2</center></td>\n"
                    + "                                                           <td><center>3 (1x2)</center></td>\n"
                    + "                                                           <td><center>4</center></td>\n"
                    + "                                                           <td><center>5 (3x4)</center></td>"
                    + "                                                           <td><center>6</center></td>"
                    + "                                                    </tr>\n";
            //get tarif abt on system prop
            SystemProperty systemProperty = new SystemProperty();
            Vector listViewSysProp = PstSystemProperty.list(0, 0, "`SYSPROP_ID`=" + AppSetting.TARIF_ABT + "", "");
            systemProperty = (SystemProperty) listViewSysProp.get(0);

            Vector listgetabtjenis = PstNamaBadan.list(0, 0, PstNamaBadan.fieldNames[PstNamaBadan.FLD_BADAN_ID] + "=" + namaBadan.getOID() + "", "");
            if (listgetabtjenis.size() > 0) {
                entBadan = (NamaBadan) listgetabtjenis.get(0);
                //get range
                Vector listtypeabt = PstAbtMasterMain.list(0, 0, PstAbtMasterMain.fieldNames[PstAbtMasterMain.FLD_ABT_JANGKAUAN] + "=" + entBadan.getAbtJenisId() + "", "");
                for (int i = 0; i <= listtypeabt.size() - 1; i++) {
                    entAbtMasterMain = (AbtMasterMain) listtypeabt.get(i);
                    //get tarif
                    Vector listtarif = PstABTMasterDetail.list(0, 0, PstABTMasterDetail.fieldNames[PstABTMasterDetail.FLD_ABT_MAIN_ID] + "=" + entAbtMasterMain.getOID() + " AND " + PstABTMasterDetail.fieldNames[PstABTMasterDetail.FLD_USAHA_ID] + "=" + entBadan.getNbJenisUsaha() + "", "");
                    entABTMasterDetail = (ABTMasterDetail) listtarif.get(0);
                    //50 <= 600, 500 <= 600:100, 1000 <= 600
                    if (entAbtMasterMain.getRANGE_END() <= partotalVal) {
                        if (entAbtMasterMain.getRANGE_END() != 0) {
                            double Npat = (entAbtMasterMain.getRANGE_END() - valtmp) * entABTMasterDetail.getAbtTarif();
                            data += "<tr>"
                                    + "<td>" + (entAbtMasterMain.getRANGE_END() - valtmp) + "</td>"
                                    + "<td>" + entABTMasterDetail.getAbtTarif() + "</td>"
                                    + "<td>" + rupiah.format(Npat) + "</td>"
                                    + "<td>" + systemProperty.getValue() + "%</td>"
                                    + "<td>" + rupiah.format((Npat * Double.valueOf(systemProperty.getValue())) / 100) + "</td>"
                                    + "<td>-</td>"
                                    + "</tr>";

                            total += ((entAbtMasterMain.getRANGE_END() - valtmp) * entABTMasterDetail.getAbtTarif());
                            tPajakTerutang += (Npat * Double.valueOf(systemProperty.getValue())) / 100;
                            valtmp = entAbtMasterMain.getRANGE_END();
                        } else {
                            if ((partotalVal - valtmp) == 0) {
                                break;
                            } else {
                                double Npat = ((partotalVal - valtmp) * entABTMasterDetail.getAbtTarif());
                                data += "<tr>"
                                        + "<td> > " + (partotalVal - valtmp) + "</td>"
                                        + "<td>" + entABTMasterDetail.getAbtTarif() + "</td>"
                                        + "<td>" + rupiah.format(Npat) + "</td>"
                                        + "<td>" + systemProperty.getValue() + "%</td>"
                                        + "<td>" + rupiah.format((Npat * Double.valueOf(systemProperty.getValue())) / 100) + "</td>"
                                        + "<td>-</td>"
                                        + "</tr>";
                                total += ((partotalVal - valtmp) * entABTMasterDetail.getAbtTarif());
                                tPajakTerutang += (Npat * Double.valueOf(systemProperty.getValue())) / 100;
                                break;
                            }
                        }
                    } else {
                        if ((partotalVal - valtmp) == 0) {
                            break;
                        } else {
                            double Npat = ((partotalVal - valtmp) * entABTMasterDetail.getAbtTarif());
                            data += "<tr>"
                                    + "<td>" + (partotalVal - valtmp) + "</td>"
                                    + "<td>" + entABTMasterDetail.getAbtTarif() + "</td>"
                                    + "<td>" + rupiah.format(Npat) + "</td>"
                                    + "<td>" + systemProperty.getValue() + "%</td>"
                                    + "<td>" + rupiah.format((Npat * Double.valueOf(systemProperty.getValue())) / 100) + "</td>"
                                    + "<td>-</td>"
                                    + "</tr>";
                            total += ((partotalVal - valtmp) * entABTMasterDetail.getAbtTarif());
                            tPajakTerutang += (Npat * Double.valueOf(systemProperty.getValue())) / 100;
                            break;
                        }
                    }
                }
            } else {

            }
            data += "\n"
                    + "                                                    <tr>\n"
                    + "<td colspan=\"\"></td>\n"
                    + "                                                       <td colspan=\"\"></td>\n"
                    + "                                                       <td colspan=\"\">Jumlah Ketetapan Pokok Pajak</td>\n"
                    + "<td colspan=\"\"></td>\n"
                    + "<td colspan=\"\">" + rupiah.format(tPajakTerutang) + "</td>\n"
                    + "<td colspan=\"\"></td>\n"
                    + "                                                    </tr>\n"
                    + "                                                    <tr>\n"
                    + "<td colspan=\"\"></td>\n"
                    + "                                                       <td colspan=\"\"></td>\n"
                    + "                                                       <td colspan=\"\">Jumlah Ketetapan Pokok Pajak</td>\n"
                    + "<td colspan=\"\">a. Bunga</td>\n"
                    + "<td colspan=\"\"></td>\n"
                    + "<td colspan=\"\"></td>\n"
                    + "                                                    </tr>\n"
                    + "                                                    <tr>\n"
                    + "<td colspan=\"\"></td>\n"
                    + "                                                       <td colspan=\"\"></td>\n"
                    + "                                                       <td colspan=\"\"></td>\n"
                    + "<td colspan=\"\">b. Kenaikan</td>\n"
                    + "<td colspan=\"\"></td>\n"
                    + "<td colspan=\"\"></td>\n"
                    + "                                                    </tr>\n"
                    + "                                                    <tr>\n"
                    + "<td colspan=\"\"></td>\n"
                    + "                                                       <td colspan=\"\"></td>\n"
                    + "                                                       <td colspan=\"\">Jumlah Keseluruhan</td>\n"
                    + "<td colspan=\"\"></td>\n"
                    + "<td colspan=\"\">" + rupiah.format(tPajakTerutang) + "</td>\n"
                    + "<td colspan=\"\"></td>\n"
                    + "                                                    </tr>\n"
                    + "                                                    <tr>\n";
            int Terbilang = (int) tPajakTerutang;
            data += "<td colspan='2'><center>Dengan huruf</center></td>\n"
                    + "                                                       <td colspan='4'>  " + terbilang(Terbilang) + "rupiah</td>\n"
                    + "                                                    </tr>\n"
                    + "                                                    </table>\n"
                    + "                                                </center>";

            //pajak = (total*20)/100;
            return data;
        }

        public static String terbilang(int value) {
            String terbilang = "";
            if (value < 12) {
                terbilang = " " + bilang(value);
            } else if (value < 20) {
                terbilang = terbilang(value - 10) + " Belas ";
            } else if (value < 100) {
                terbilang = terbilang(value / 10) + " Puluh " + terbilang(value % 10);
            } else if (value < 200) {
                terbilang = " Seratus " + terbilang(value - 100);
            } else if (value < 1000) {
                terbilang = terbilang(value / 100) + " Ratus " + terbilang(value % 100);
            } else if (value < 2000) {
                terbilang = " seribu " + terbilang(value - 1000);
            } else if (value < 1000000) {
                terbilang = terbilang(value / 1000) + " Ribu " + terbilang(value % 1000);
            } else if (value < 1000000000) {
                terbilang = terbilang(value / 1000000) + " Juta " + terbilang(value % 1000000);
            } else {
                terbilang = terbilang(value / 1000000000) + " Milyar " + terbilang(value % 1000000000);
            }
            return terbilang;
        }

        static String bilang(int value) {
            String bilang = "";
            switch (value) {
                case 0:
                    bilang = "";
                    break;
                case 1:
                    bilang = "Satu";
                    break;
                case 2:
                    bilang = "Dua";
                    break;
                case 3:
                    bilang = "Tiga";
                    break;
                case 4:
                    bilang = "Empat";
                    break;
                case 5:
                    bilang = "Lima";
                    break;
                case 6:
                    bilang = "Enam";
                    break;
                case 7:
                    bilang = "Tujuh";
                    break;
                case 8:
                    bilang = "Delapan";
                    break;
                case 9:
                    bilang = "Sembilan";
                    break;
                case 10:
                    bilang = "Sepuluh";
                    break;
                case 11:
                    bilang = "Sebelas";
                    break;
                default:
                    bilang = "Tidak terdefinisi";
            }
            return bilang;
        }
        String[] bulan = {
            "",
            "JAN",
            "FEB",
            "MAR",
            "APR",
            "MEI",
            "JUN",
            "JUL",
            "AGT",
            "SEPT",
            "OTK",
            "NOP",
            "DES"
        };

        public String rowPeriode(int masaPajak) {
            String row = "";
            row += "<table border='1' cellpadding='1' cellspacing='1' style='border-collapse:collapse; margin-left:-18px; width:98%'>"
                    + "<tbody>"
                    + "<tr>";

            for (int i = 1; i <= 12; i++) {
                if (i == masaPajak) {
                    row += "<td style='background-image: linear-gradient(to bottom left,  transparent calc(50% - 1px), black, transparent calc(50% + 1px)),linear-gradient(to bottom right,  transparent calc(50% - 1px), black, transparent calc(50% + 1px))'>" + bulan[i] + "</td>";
                } else {
                    row += "<td>" + bulan[i] + "</td>";
                }
            }
            row += "</tr>"
                    + "</tbody>"
                    + "</table>";
            return row;
        }

        public String rowTahun(String Tahun) {
            String row = "";
            row += "<table border='1' cellpadding='1' cellspacing='1' style='border-collapse:collapse; width:100%'>"
                    + "<tbody>"
                    + "<tr>";

            String[] tahunSplit = Tahun.split("");
            for (int i = 1; i <= tahunSplit.length - 1; i++) {
                row += "<td>" + tahunSplit[i] + "</td>";
            }
            row += "</tr>"
                    + "</tbody>"
                    + "</table>";
            return row;
        }

        //for skpd reklame tbale rincian
        public String tbSkpdReklame(long oidMain) {
            String pattern = PstSystemProperty.getValueByName("FORMAT_RUPAIAH_REKLAME");
            DecimalFormat rupiah = new DecimalFormat(pattern);
            String dataTb = "";
            String wrGetJenisReklame = PstReklameSkpdDetail.fieldNames[PstReklameSkpdDetail.FLD_SKPD_MAIN_ID] + "=" + oidMain + "";
            Vector getJenisReklame = PstReklameSkpdDetail.listJoinReklameJenis(0, 0, wrGetJenisReklame, "");
            if (getJenisReklame.size() > 0) {
                for (int i = 0; i < getJenisReklame.size(); i++) {
                    HashMap dataReklame = (HashMap) getJenisReklame.get(i);
                    dataTb += "<div>" + dataReklame.get(PstReklameSkpdDetail.fieldNames[PstReklameSkpdDetail.FLD_PANJANG]) + " x "
                            + "" + dataReklame.get(PstReklameSkpdDetail.fieldNames[PstReklameSkpdDetail.FLD_LEBAR]) + "m x "
                            + "" + dataReklame.get(PstReklameSkpdDetail.fieldNames[PstReklameSkpdDetail.FLD_SISI]) + " x "
                            + "" + dataReklame.get(PstReklameSkpdDetail.fieldNames[PstReklameSkpdDetail.FLD_JUMLAH]) + " x "
                            + "Rp. " + rupiah.format(Double.valueOf("" + dataReklame.get(PstReklameSkpdDetail.fieldNames[PstReklameSkpdDetail.FLD_NILAI_PAJAK]))) + "</div>";

                }
            }
            return dataTb;
        }
         
        //for skpd reklame tbale rincian
        public String tbSkpdReklameLokasi(long oidMain) {
            String pattern = PstSystemProperty.getValueByName("FORMAT_RUPAIAH_REKLAME");
            DecimalFormat rupiah = new DecimalFormat(pattern);
            String dataTb = "";
            String wrGetJenisReklame = PstReklameSkpdDetail.fieldNames[PstReklameSkpdDetail.FLD_SKPD_MAIN_ID] + "=" + oidMain + "";
            Vector getJenisReklame = PstReklameSkpdDetail.listJoinReklameJenis(0, 0, wrGetJenisReklame, "");
            if (getJenisReklame.size() > 0) {
                int p = 1;
                for (int i = 0; i < getJenisReklame.size(); i++) {
                    HashMap dataReklame = (HashMap) getJenisReklame.get(i);
                    dataTb += "<div>P"+p+") "+dataReklame.get("LOKASI_REK")+"</div>";
                    p++;
                }
            }
            return dataTb;
        }

        public String tbSkpdJbbReklame(long oidMain) {
            String pattern = PstSystemProperty.getValueByName("FORMAT_RUPAIAH_REKLAME");
            DecimalFormat rupiah = new DecimalFormat(pattern);
            String dataTb = "<table>";
            try {
                ReklameSkpdMain entReklameSkpdMain = PstReklameSkpdMain.fetchExc(oidMain);
                RekPeriode entPeriode = PstRekPeriode.fetchExc(entReklameSkpdMain.getRek_periode_id());
                String wrGetJenisReklame = PstReklameSkpdDetail.fieldNames[PstReklameSkpdDetail.FLD_SKPD_MAIN_ID] + "=" + oidMain + "";
                Vector getJenisReklame = PstReklameSkpdDetail.listJoinReklameJenis(0, 0, wrGetJenisReklame, "");

                String dateMulai = formatDate("date", parseDate("datetime", "" + entReklameSkpdMain.getTanggal_mulai_ijin()));
                String dateAkhir = formatDate("date", parseDate("datetime", "" + entReklameSkpdMain.getTanggal_selesai_ijin()));

                if (getJenisReklame.size() > 0) {
                    int no = 1;
                    for (int i = 0; i < getJenisReklame.size(); i++) {
                        HashMap dataReklame = (HashMap) getJenisReklame.get(i);
                        dataTb += "<tr><td style='vertical-align:top'> " + no + " )</td><td><div>Jaminan biaya bongkar reklame papan dengan " + dataReklame.get(PstRekJenis.fieldNames[PstRekJenis.FLD_NAMA_REK_JENIS]) + "</div>"
                                + "<div>Ukuran     : " + dataReklame.get(PstReklameSkpdDetail.fieldNames[PstReklameSkpdDetail.FLD_PANJANG]) + " x "
                                + "" + dataReklame.get(PstReklameSkpdDetail.fieldNames[PstReklameSkpdDetail.FLD_LEBAR]) + "m x "
                                + "" + dataReklame.get(PstReklameSkpdDetail.fieldNames[PstReklameSkpdDetail.FLD_SISI]) + " x "
                                + "" + dataReklame.get(PstReklameSkpdDetail.fieldNames[PstReklameSkpdDetail.FLD_JUMLAH]) + "</div>"
                                + "<div>Bunyi   : " + entReklameSkpdMain.getReklame_isi() + "</div>"
                                + "<div>Lamanya : " + entReklameSkpdMain.getDurasi() + " " + entPeriode.getName_rek_periode() + "</div>"
                                + "<div>TMT     : " + dateMulai + " sampai " + dateAkhir + "</div>"
                                + "<div>Lokasi   : "+dataReklame.get("LOKASI_REK")+"</div></td></tr>";
                        no++;
                    }
                }
            } catch (Exception e) {
                dataTb += e.getMessage();
            }

            dataTb += "</table>";
            return dataTb;
        }

        public String tbSkpdDendaReklame(long oidMain) {
            String pattern = PstSystemProperty.getValueByName("FORMAT_RUPAIAH_REKLAME");
            DecimalFormat rupiah = new DecimalFormat(pattern);
            String dataTb = "";
            double jumlahBayar = 0.0;
            try {
                dataTb = "<table>";
                ReklameSkpdMain entReklameSkpdMain = PstReklameSkpdMain.fetchExc(oidMain);
                RekPeriode entPeriode = PstRekPeriode.fetchExc(entReklameSkpdMain.getRek_periode_id());
                String wrGetJenisReklame = PstReklameSkpdDetail.fieldNames[PstReklameSkpdDetail.FLD_SKPD_MAIN_ID] + "=" + oidMain + "";
                Vector getJenisReklame = PstReklameSkpdDetail.listJoinReklameJenis(0, 0, wrGetJenisReklame, "");
                if (getJenisReklame.size() > 0) {
                    int no = 1;
                    for (int i = 0; i < getJenisReklame.size(); i++) {
                        HashMap dataReklame = (HashMap) getJenisReklame.get(i);
                        jumlahBayar += Double.valueOf("" + dataReklame.get(PstReklameSkpdDetail.fieldNames[PstReklameSkpdDetail.FLD_TOTAL]));
                        dataTb += "<tr><td style='vertical-align:top'> " + no + " )</td><td>"
                                + "<div>Ukuran     : " + dataReklame.get(PstReklameSkpdDetail.fieldNames[PstReklameSkpdDetail.FLD_PANJANG]) + " x "
                                + "" + dataReklame.get(PstReklameSkpdDetail.fieldNames[PstReklameSkpdDetail.FLD_LEBAR]) + "m x "
                                + "" + dataReklame.get(PstReklameSkpdDetail.fieldNames[PstReklameSkpdDetail.FLD_SISI]) + " x "
                                + "" + dataReklame.get(PstReklameSkpdDetail.fieldNames[PstReklameSkpdDetail.FLD_JUMLAH]) + "</div>"
                                + "<div>Bunyi   : " + entReklameSkpdMain.getReklame_isi() + "</div>"
                                + "<div>Lokasi   : "+dataReklame.get("LOKASI_REK")+"</div></td></tr>";
                        no++;
                    }
                }

                String dateMulai = formatDate("date", parseDate("datetime", "" + entReklameSkpdMain.getTanggal_mulai_ijin()));
                String dateAkhir = formatDate("date", parseDate("datetime", "" + entReklameSkpdMain.getTanggal_selesai_ijin()));

                dataTb += "</table>";
                dataTb += "<br><div>Lamanya : " + entReklameSkpdMain.getDurasi() + " " + entPeriode.getName_rek_periode() + "</div>"
                        + "<div>TMT     : " + dateMulai + " sampai " + dateAkhir + "</div>"
                        + "<div>${besarDendaSkpdRek}% X Rp." + rupiah.format(jumlahBayar) + " X " + entReklameSkpdMain.getDurasi() + " " + entPeriode.getName_rek_periode() + "</div>";
            } catch (Exception e) {
                dataTb += e.getMessage();
            }

            return dataTb;
        }

        public String rincianBayarSkpdkb(String kodeskpd) {
            String pattern = PstSystemProperty.getValueByName("FORMAT_RUPAIAH_REKLAME");
            DecimalFormat rupiah = new DecimalFormat(pattern);
            String data = "";

            String wrGetSkpd = PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_KODE_SKPD] + "=" + kodeskpd + "";
            Vector dataSkpd = PstReklameSkpdMain.list(0, 0, wrGetSkpd, "");
            if (dataSkpd.size() > 0) {
                ReklameSkpdMain entReklameSkpdMain = (ReklameSkpdMain) dataSkpd.get(0);
                data += "<div>" + rupiah.format(PstReklameSkpdMain.listGetJumlahBayar(String.valueOf(entReklameSkpdMain.getSkpdkb_kd_parent()))) + "</div>";
            }

            data += "<div>" + rupiah.format(PstReklameSkpdMain.listGetJumlahBayar(kodeskpd)) + "</div>";
            return data;
        }

        public String jumlahJbbSkpdkb(String kodeskpd) {
            String pattern = PstSystemProperty.getValueByName("FORMAT_RUPAIAH_REKLAME");
            DecimalFormat rupiah = new DecimalFormat(pattern);
            String data = "";

            String wrGetSkpd = PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_KODE_SKPD] + "=" + kodeskpd + "";
            Vector dataSkpd = PstReklameSkpdMain.list(0, 0, wrGetSkpd, "");
            ReklameSkpdMain entReklameSkpdMain = new ReklameSkpdMain();
            if (dataSkpd.size() > 0) {
                entReklameSkpdMain = (ReklameSkpdMain) dataSkpd.get(0);
                data += "<div>" + rupiah.format(PstReklame_jbb.listBySkpdMain("" + entReklameSkpdMain.getSkpdkb_kd_parent())) + "</div>";
            }
            Double jbbSeharusnya = PstReklame_jbb.listBySkpdMain("" + entReklameSkpdMain.getSkpdkb_kd_parent()) + PstReklame_jbb.listBySkpdMain(kodeskpd);
            data += "<div>" + rupiah.format(jbbSeharusnya) + "</div>";
            return data;
        }

        public String jumlahDendaSkpdkb(String kodeskpd) {
            String pattern = PstSystemProperty.getValueByName("FORMAT_RUPAIAH_REKLAME");
            DecimalFormat rupiah = new DecimalFormat(pattern);
            String data = "";

            String wrGetSkpd = PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_KODE_SKPD] + "=" + kodeskpd + "";
            Vector dataSkpd = PstReklameSkpdMain.list(0, 0, wrGetSkpd, "");
            double seharusnya = 0;
            if (dataSkpd.size() > 0) {
                ReklameSkpdMain entReklameSkpdMain = (ReklameSkpdMain) dataSkpd.get(0);
                data += "<div>" + rupiah.format(PstReklamedenda.listBySkpdMain("" + entReklameSkpdMain.getSkpdkb_kd_parent())) + "</div>";
                seharusnya = PstReklamedenda.listBySkpdMain("" + entReklameSkpdMain.getSkpdkb_kd_parent()) + PstReklamedenda.listBySkpdMain(kodeskpd);
            }

            data += "<div>" + rupiah.format(seharusnya) + "</div>";
            return data;
        }

        public double jumlahDendaSkpdkb1(String kodeskpd) {
            double dendakb = 0;
            String pattern = PstSystemProperty.getValueByName("FORMAT_RUPAIAH_REKLAME");
            DecimalFormat rupiah = new DecimalFormat(pattern);
            String data = "";

            String wrGetSkpd = PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_KODE_SKPD] + "=" + kodeskpd + "";
            Vector dataSkpd = PstReklameSkpdMain.list(0, 0, wrGetSkpd, "");
            if (dataSkpd.size() > 0) {
                ReklameSkpdMain entReklameSkpdMain = (ReklameSkpdMain) dataSkpd.get(0);
                data += "<div>" + rupiah.format(PstReklamedenda.listBySkpdMain("" + entReklameSkpdMain.getSkpdkb_kd_parent())) + "</div>";

                dendakb = PstReklamedenda.listBySkpdMain(kodeskpd);// - PstReklamedenda.listBySkpdMain(""+entReklameSkpdMain.getSkpdkb_kd_parent());
            }
            return dendakb;
        }

        public double bayarJbbSkpdkb(String kodeskpd) {
            String pattern = PstSystemProperty.getValueByName("FORMAT_RUPAIAH_REKLAME");
            DecimalFormat rupiah = new DecimalFormat(pattern);
            double data = 0.0;

            data += PstReklame_jbb.listBySkpdMain(kodeskpd);

    //        String wrGetSkpd = PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_KODE_SKPD]+"="+kodeskpd+"";
    //        Vector dataSkpd = PstReklameSkpdMain.list(0, 0, wrGetSkpd, "");
    //        if(dataSkpd.size()>0){
    //            ReklameSkpdMain entReklameSkpdMain = (ReklameSkpdMain) dataSkpd.get(0);
    //            data -= PstReklame_jbb.listBySkpdMain(""+entReklameSkpdMain.getSkpdkb_kd_parent());
    //        }
            return data;
        }

        public String getKodeSkpdRek(String noSptpd) {
            String kodeSkp = "";
            try {
                ESPTPD entEsptpd = new ESPTPD();
                String whereClause = PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_ID_ESPTPD] + "=" + noSptpd;
                Vector getKodeSkpd = PstESPTPD.list(0, 0, whereClause, "");
                if (getKodeSkpd.size() > 0) {
                    entEsptpd = (ESPTPD) getKodeSkpd.get(0);
                    kodeSkp = entEsptpd.geteNoSktpd();
                }
            } catch (Exception e) {
                kodeSkp = e.getMessage();
            }
            return kodeSkp;
        }

        public Date parseDate(String type, String date) {
            Date dtretrn = new Date();
            //format
            SimpleDateFormat dttime = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss");
            SimpleDateFormat dt = new SimpleDateFormat("yyyy-MM-dd");
            try {
                if (type.equals("date")) {
                    dtretrn = dt.parse(date);
                } else if (type.equals("datetime")) {
                    dtretrn = dttime.parse(date);
                }
            } catch (Exception e) {
            }
            return dtretrn;
        }

        public String formatDate(String type, Date date) {
            String dtretrn = "";
            //format
            SimpleDateFormat dttime = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss");
            SimpleDateFormat dt = new SimpleDateFormat("yyyy-MM-dd");
            try {
                if (type.equals("date")) {
                    dtretrn = dt.format(date);
                } else if (type.equals("datetime")) {
                    dtretrn = dttime.format(date);
                }
            } catch (Exception e) {
            }
            return dtretrn;
        }
    %>
    <body  style="background-color: #fff">
        <center>
            <div class="container conbtn" style="height: 50px;margin: 10px;width: 18cm">
                <div style="float: right;margin-top: 10px">
                    <button style="float: right" class="btn btn-danger btnclose" type="button">Tutup</button>
                    <button style="float: right;margin-right: 5px" class="btn btn-warning btnprintpdf" type="button">Cetak PDF</button>
                    <button style="float: right;margin-right: 5px" class="btn btn-success btnprint" type="button">Cetak</button>
                </div>
            </div>
        </center>
        <div class="container tablereport" id="tablereport" style="background-color: #fff" >
            <div class="row" style="background-color: #fff">
                <!--set to doc-->
                <%
                    //sysprop
                    String rekJbb = PstSystemProperty.getValueByName("REK_JBB_REKLAME");

                    //get document
                    int type_laporan = 0;
                    if (paramSplit[5].equals("" + AppSetting.PRINT_SSPD)) {
                        type_laporan = 6;//entEsptpd.getTypeLaporan();//compareEsptpd.getTypeLaporan();
                    } else {
                        type_laporan = entEsptpd.getTypeLaporan();//compareEsptpd.getTypeLaporan();
                    }
                    
                    String dataOidDoc = FRMQueryString.requestString(request, "dataOidDoc");
                    int type_pajak = entEsptpd.getTypePajak();//compareEsptpd.getTypePajak();
                    String id_Doc = "0";
                    String Document = "";
                    Mappinglaporan entMappinglaporan = new Mappinglaporan();
                    String whereClause = PstMappinglaporan.fieldNames[PstMappinglaporan.FLD_OID_PAJAK] + "=" + type_pajak + " AND "
                            + PstMappinglaporan.fieldNames[PstMappinglaporan.FLD_OID_KETETAPAN] + "=" + type_laporan + "";
                    if(!dataOidDoc.equals("")){
                        whereClause +=" AND "+PstMappinglaporan.fieldNames[PstMappinglaporan.FLD_OID_LAPORAN]+" IN("+dataOidDoc+")";
                    }
                    Vector getDocument = PstMappinglaporan.list(0, 0, whereClause, "");
                    String docNew = PstSystemProperty.getValueByName("TEMPLATE_SKPD_NEW");
                    Vector getDoc = new Vector();
                    if (getDocument.size() > 0) {
                        for (int i = 0; i < getDocument.size(); i++) {
                            entMappinglaporan = (Mappinglaporan) getDocument.get(i);
                            id_Doc = String.valueOf(entMappinglaporan.getOid_laporan());
                            //get document
                            if (docNew.equals("0")){
                                getDoc = PstDocMasterTemplate.list(0, 0, PstDocMasterTemplate.fieldNames[PstDocMasterTemplate.FLD_DOC_MASTER_ID] + "= 504404732194809933", "");
                            }else {
                                getDoc = PstDocMasterTemplate.list(0, 0, PstDocMasterTemplate.fieldNames[PstDocMasterTemplate.FLD_DOC_MASTER_ID] + "=" + id_Doc, "");
                            }

                            if (getDoc.size() > 0) {
                                DocMasterTemplate entDocMasterTemplate = (DocMasterTemplate) getDoc.get(0);
                                Document += entDocMasterTemplate.getText_template();
                            }
                        }

                    }

                    //batas ahir
                    String displayMasaPajaks = "";
                    String tahunPajaks = "";
                    int periMassa = 0;
                    if (blntit > 11) {
                        periMassa = 1;
                        displayMasaPajaks = indoMonth[1];
                        tahunPajaks = String.valueOf(Integer.valueOf(entEsptpd.getETahunPajak()) + 1);
                    } else {
                        periMassa = blntit + 1;
                        displayMasaPajaks = indoMonth[blntit + 1];
                        tahunPajaks = entEsptpd.getETahunPajak();
                    }

                    SystemProperty systemProperty1 = new SystemProperty();
                    Vector listViewSysProp1 = PstSystemProperty.list(0, 0, "`SYSPROP_ID`=" + AppSetting.TGL_UPDATE_DENDA + "", "");
                    systemProperty1 = (SystemProperty) listViewSysProp1.get(0);
                    String tgldata = systemProperty1.getValue();
                    int tgl = Integer.parseInt(tgldata);

                    String jthTempo = "";
                    String[] tglJatuhtempo = String.valueOf(entEsptpd.getJatuh_tempo()).split("-");
                    if (entEsptpd.getJatuh_tempo() != null) {
                        jthTempo = "" + tglJatuhtempo[2] + " " + indoMonth[Integer.valueOf(tglJatuhtempo[1])] + " " + tglJatuhtempo[0];//(tgl-1)+" "+displayMasaPajaks+" "+tahunPajaks;
                    }
                    //get volume
                    String volumeAbt = FRMQueryString.requestString(request, "jmlhVolume");
                    //untuk skpd
                    double JmlhHutang = entEsptpd.getEHarusBayar();
                    int Terbilang = (int) JmlhHutang;
                    //date input skpd
                    String DateInput = "";
                    String YearInput = "";

                    String splitDataDate = "" + entEsptpd.getETglInput();
                    String[] dataDateInput = splitDataDate.split("-");

                    DateInput = dataDateInput[2] + " " + indoMonth[Integer.valueOf(dataDateInput[1])] + "";
                    YearInput = "" + dataDateInput[0];

                    //get noWpReklame
                    double totalRincianRek = 0.0;
                    int jumlahReklame = 0;
                    String noWpReklame = "0";
                    String jenisReklame = "";
                    String jmlhByrSkpdRek = "";
                    Date tgldiproses = new Date();
                    HashMap dataReklame = new HashMap();
                    String wrClauseSkpdMainReklame = PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_KODE_SKPD] + "=" + entEsptpd.geteOid() + "";
                    Vector getDataNoWpReklame = PstReklameSkpdMain.list(0, 0, wrClauseSkpdMainReklame, "");
                    ReklameSkpdMain entReklameSkpdMain = new ReklameSkpdMain();
                    RekPeriode entPeriode = new RekPeriode();
                    if (getDataNoWpReklame.size() > 0) {
                        entReklameSkpdMain = (ReklameSkpdMain) getDataNoWpReklame.get(0);
                        //get perode reklame
                        entPeriode = PstRekPeriode.fetchExc(entReklameSkpdMain.getRek_periode_id());
                        noWpReklame = "" + entReklameSkpdMain.getNomer_pajak();
                        tgldiproses = entReklameSkpdMain.getReg_date();
                        //get jenis reklame
                        String wrGetJenisReklame = PstReklameSkpdDetail.fieldNames[PstReklameSkpdDetail.FLD_SKPD_MAIN_ID] + "=" + entReklameSkpdMain.getOID() + "";
                        Vector getJenisReklame = PstReklameSkpdDetail.listJoinReklameJenis(0, 0, wrGetJenisReklame, "");
                        if (getJenisReklame.size() > 0) {
                            for (int i = 0; i < getJenisReklame.size(); i++) {
                                dataReklame = (HashMap) getJenisReklame.get(i);
                                jumlahReklame = jumlahReklame + Integer.valueOf("" + dataReklame.get(PstReklameSkpdDetail.fieldNames[PstReklameSkpdDetail.FLD_JUMLAH]));
                                jenisReklame += dataReklame.get(PstRekJenis.fieldNames[PstRekJenis.FLD_NAMA_REK_JENIS])+",";
                                jmlhByrSkpdRek += "<div>" + rpformat.format(Double.valueOf("" + dataReklame.get(PstReklameSkpdDetail.fieldNames[PstReklameSkpdDetail.FLD_TOTAL]))) + "</div>";
                                totalRincianRek += Double.valueOf("" + dataReklame.get(PstReklameSkpdDetail.fieldNames[PstReklameSkpdDetail.FLD_TOTAL]));
                            }
                        }
                    } else {
                        String wrGetByChild = "(tbjbb.`KODE_SKPD` = " + entEsptpd.geteOid() + " OR tbdenda.`KODE_SKPD_DENDA` = " + entEsptpd.geteOid() + ")";
                        Vector getByChildSkpd = PstReklameSkpdMain.getByChildSkpd(0, 0, wrGetByChild, "");
                        if (getByChildSkpd.size() > 0) {
                            entReklameSkpdMain = (ReklameSkpdMain) getByChildSkpd.get(0);
                        }
                    }
                    //get jbb reklame
                    String wrGetJbb = PstReklame_jbb.fieldNames[PstReklame_jbb.FLD_SKPD_MAIN_ID] + "=" + entReklameSkpdMain.getOID() + "";
                    Reklame_jbb entReklame_jbb = new Reklame_jbb();
                    Vector getJbb = PstReklame_jbb.list(0, 0, wrGetJbb, "");
                    if (getJbb.size() > 0) {
                        entReklame_jbb = (Reklame_jbb) getJbb.get(0);
                    }

                    //gte denda reklame
                    String wrGetDenda = PstReklamedenda.fieldNames[PstReklamedenda.FLD_SKPD_MAIN_ID] + "=" + entReklameSkpdMain.getOID() + "";
                    Reklamedenda entReklamedenda = new Reklamedenda();
                    Vector getdendaRek = PstReklamedenda.list(0, 0, wrGetDenda, "");
                    if (getdendaRek.size() > 0) {
                        entReklamedenda = (Reklamedenda) getdendaRek.get(0);
                    }

                    //get tanggal daftar reklame
                    ReklameSkpdMain entTglDaftarRek = new ReklameSkpdMain();
                    if(entReklameSkpdMain.getJenis_permohonan()== 1){//jika status baru
                        entTglDaftarRek.setReg_date(entReklameSkpdMain.getReg_date());
                    }else{
                        String wrTglDaftar = "`" + PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_BADAN_ID] + "` = " + entReklameSkpdMain.getBadan_id() + "";
                        wrTglDaftar += " AND `" + PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_NOMER_PAJAK] + "` = " + entReklameSkpdMain.getNomer_pajak() + "";
                        wrTglDaftar += " AND `" + PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_JENIS_PERMOHONAN] + "` = 1";
                        Vector TglDaftar = PstReklameSkpdMain.list(0, 0, wrTglDaftar, "");
                        if (TglDaftar.size() > 0) {
                            entTglDaftarRek = (ReklameSkpdMain) TglDaftar.get(0);
                        }
                    }

                    //get tarif reklame
                    String tarifParkir = "";
                    if (namaBadan.getNbKDJenisWP().equals("" + AppSetting.TYPE_REPORT_PARKIR)) {
                        int massa = Integer.valueOf("" + entEsptpd.getEMasaPajak());
                        int tahun = Integer.valueOf("" + entEsptpd.getETahunPajak());
                        try {
                            String wrGetTarif = "YEAR(`" + PstTarifParkir.fieldNames[PstTarifParkir.FLD_TGL_BERLAKU] + "`) <= '" + tahun + "' ";
                            wrGetTarif += " AND MONTH(`" + PstTarifParkir.fieldNames[PstTarifParkir.FLD_TGL_BERLAKU] + "`) <= '" + massa + "'";
                            String order = PstTarifParkir.fieldNames[PstTarifParkir.FLD_TGL_BERLAKU] + " DESC";
                            Vector getTarif = PstTarifParkir.list(0, 1, wrGetTarif, order);
                            tarifParkir = "0";
                            if (getTarif.size() > 0) {
                                TarifParkir entpar = (TarifParkir) getTarif.get(0);
                                tarifParkir = "" + entpar.getTarif();
                            }
                        } catch (Exception e) {
                            tarifParkir = "0";
                        }
                    }
                    
                    //get kat lokasi reklame
                    ReklameKategoriLokasi rekLoc = new ReklameKategoriLokasi();
                    if(entReklameSkpdMain.getNilai_strategis()!=0){
                        rekLoc = PstReklameKategoriLokasi.fetchExc(entReklameSkpdMain.getNilai_strategis());
                    }
                    
                    //header surat
                    Document = Document.replace("${NAMA_INSTANSI}", AppSetting.REPORT_INSTANSI);
                    Document = Document.replace("${SUB_JUDUL_2}", AppSetting.REPORT_SUB_2_REKLAME);
                    Document = Document.replace("${ALAMAT_INSTANSI}", AppSetting.REPORT_INSTANSI_ALAMAT);
                    
                    String namaPemohon = namaBadan.getNbNama();
                    if(namaBadan.getNbKDJenisWP().equals(""+AppSetting.TYPE_REPORT_REKLAME)){
                        if(entReklameSkpdMain.getNamaPemohon() != null){
                            namaPemohon = entReklameSkpdMain.getNamaPemohon();
                        }
                    }
                    
                    //replace to documnet
                    Document = Document.replace("${npwpd}", String.valueOf(namaBadan.getNbNPWPD()));
                    Document = Document.replace("${NamaWp}", String.valueOf(namaPemohon));
                    Document = Document.replace("${JenisUsaha}", String.valueOf(DjenisUsaha));
                    Document = Document.replace("${MothNowTax}", String.valueOf(indoMonth[blntit]));
                    Document = Document.replace("${YearsPeriode}", String.valueOf(entEsptpd.getETahunPajak()));
                    Document = Document.replace("${NoSptpd}", String.valueOf(entEsptpd.geteOid()));
                    Document = Document.replace("${StartPeriode}", String.valueOf(indoMonth[1]));
                    Document = Document.replace("${NowPeriode}", String.valueOf(indoMonth[nowMonth]));
                    Document = Document.replace("${EndPeriode}", String.valueOf(indoMonth[blntit]));
                    //Document = Document.replace("${Tarif}",String.valueOf(namaBadan.getNbTarif()));
                    Document = Document.replace("${Tarif}", tarifParkir);
                    Document = Document.replace("${RealisasiNow}", String.valueOf(rpformat.format((entEsptpd.getEJumlahPajak() + entEsptpd.getEServiceTax()) / Double.valueOf(namaBadan.getNbTarif()) * 100)));
                    Document = Document.replace("${PiutangNow}", String.valueOf(rpformat.format(entEsptpd.getEHarusBayar())));
                    Document = Document.replace("${denda}", String.valueOf(rpformat.format(entEsptpd.getEDenda())));
                    Document = Document.replace("${Piutang}", String.valueOf(rpformat.format(piutang)));
                    Document = Document.replace("${Realisasi}", String.valueOf(rpformat.format(Realisai)));
                    Document = Document.replace("${NowDate}", String.valueOf(DateNowYear));
                    Document = Document.replace("${alamatNb}", String.valueOf(namaBadan.getNbAlamatUsaha()));
                    Document = Document.replace("${NamaNb}", String.valueOf(namaBadan.getNbNamaBadan()));
                    Document = Document.replace("${totalVolume}", String.valueOf(partotalVal));//paramSplit[6]));
                    Document = Document.replace("${tableAbt}", DrawTabel(partotalVal, namaBadan));
                    Document = Document.replace("${keteranganNb}", String.valueOf(namaBadan.getKeterangan()));
                    Document = Document.replace("${KD2JenisUsaha}", String.valueOf(entSubjenisusaha.getKd2()));
                    String kode = "";
                    if (entSubjenisusaha.getKd1().equals("7")) {
                        kode = entSubjenisusaha.getKd2();
                    } else {
                        kode = entSubjenisusaha.getKd1() + "" + entSubjenisusaha.getKd2();
                    }
                    Document = Document.replace("${kdfulljenisusaha}", kode);
                    Document = Document.replace("${tglJatuhTempo}", String.valueOf(jthTempo));
                    Document = Document.replace("${NoSkpd}", String.valueOf(entEsptpd.geteNoSktpd()));
                    Document = Document.replace("${jumlah}", String.valueOf(rpformat.format(JmlhHutang)));//untuk skpd 	
                    Document = Document.replace("${terbilang}", terbilang(Terbilang));//untuk skpd
                    Document = Document.replace("${noRekeneing}", String.valueOf(entSubjenisusaha.getRekening()));//untuk skpd
                    Document = Document.replace("${jenispajak}", String.valueOf(JenisPajakLaporan));//untuk skpd
                    Document = Document.replace("${periodeAwal}", String.valueOf(rowPeriode(blntit)));//untuk sspd
                    Document = Document.replace("${btsPeriode}", String.valueOf(rowPeriode(periMassa)));//untuk sspd
                    Document = Document.replace("${tahunAwal}", String.valueOf(rowTahun(entEsptpd.getETahunPajak())));//untuk sspd
                    Document = Document.replace("${btsTahun}", String.valueOf(rowTahun(tahunPajaks)));//untuk sspd
                    Document = Document.replace("${wordBtsBulan}", displayMasaPajaks);//untuk sspd
                    Document = Document.replace("${wordbtsTahun}", tahunPajaks);//untuk sspd
                    Document = Document.replace("${noKetetapan}", NoKetetapan);//untuk sspd
                    Document = Document.replace("${tglKetetapan}", String.valueOf(entPaymentPhrforOpenPhr.getTglTransaksi()));//untuk sspd
                    Document = Document.replace("${AllPiutang}", String.valueOf(rpformat.format(allTagihan)));//untuk sspd
                    Document = Document.replace("${nowYear}", NowYear);//untuk sspd 
                    Document = Document.replace("${NoSptpdKode}", entEsptpd.getENoSPTPD());//untuk sspd
                    Document = Document.replace("${DateInput}", DateInput);//untuk sspd 
                    Document = Document.replace("${YearInput}", YearInput);//untuk sspd 

                    //for reklame   	 
                    Document = Document.replace("${noWpReklame}", noWpReklame);
                    Document = Document.replace("${tglDaftarWp}", "" + Formater.formatDate2(""+entTglDaftarRek.getReg_date(), "yyyy-mm-dd", "dd-mm-yyyy"));
                    Document = Document.replace("${isiReklame}", "" + entReklameSkpdMain.getReklame_isi());
                    Document = Document.replace("${teleponNb}", "" + namaBadan.getnNoTelepon());
                    Document = Document.replace("${jenisReklame}", "" + jenisReklame);
                    Document = Document.replace("${lokasiPemasangan}", "" + tbSkpdReklameLokasi(entReklameSkpdMain.getOID()));
                    Document = Document.replace("${kelasJalan}", "" + rekLoc.getNamaLokasi());
                    Document = Document.replace("${lamaPemasangan}", "" + entReklameSkpdMain.getDurasi());
                    Document = Document.replace("${durasi}", "" + entPeriode.getName_rek_periode());
                    Document = Document.replace("${jumlahReklame}", "" + jumlahReklame);
                    Document = Document.replace("${awalMasang}", "" + Formater.formatDate2(""+entReklameSkpdMain.getTanggal_mulai_ijin(), "yyyy-mm-dd", "dd-mm-yyyy"));
                    Document = Document.replace("${akhirMasang}", "" + Formater.formatDate2(""+entReklameSkpdMain.getTanggal_selesai_ijin(), "yyyy-mm-dd", "dd-mm-yyyy"));
                    Document = Document.replace("${rincianSkpdReklame}", "" + tbSkpdReklame(entReklameSkpdMain.getOID()));
                    Document = Document.replace("${jmlhRincianRek}", "" + jmlhByrSkpdRek);
                    Document = Document.replace("${totalRincianRek}", "" + rpformat.format(Double.valueOf(totalRincianRek)));
                    Document = Document.replace("${rincianSkpdRekTerbilang}", "" + terbilang((int) totalRincianRek));
                    Document = Document.replace("${alamatWp}", String.valueOf(namaBadan.getNbAlamatUsaha()));
                    Document = Document.replace("${rincianJbbSkpdRek}", tbSkpdJbbReklame(entReklameSkpdMain.getOID()));
                    Document = Document.replace("${jbb}", rpformat.format(Double.valueOf(entReklame_jbb.getJbb_setor())));
                    Document = Document.replace("${jumlahSkpdJbbRek}", rpformat.format(Double.valueOf(entReklame_jbb.getJbb_setor())));
                    Document = Document.replace("${terbilangJbbSkpdRek}", "" + terbilang((int) entReklame_jbb.getJbb_setor()));
                    Document = Document.replace("${jmlhRincianSkpdkbRek}", "" + rincianBayarSkpdkb(String.valueOf(entEsptpd.geteOid())));
                    Document = Document.replace("${totalSkpdkbRincianRek}", "" + String.valueOf(rpformat.format(JmlhHutang)));
                    Document = Document.replace("${rincianSkpdkbRekTerbilang}", "" + terbilang(Terbilang));
                    Document = Document.replace("${jumlahJbbSkpdkbRek}", "" + jumlahJbbSkpdkb(String.valueOf(entEsptpd.geteOid())));
                    Document = Document.replace("${jumlahSkpdkbJbbRek}", "" + rpformat.format(bayarJbbSkpdkb(String.valueOf(entEsptpd.geteOid()))));
                    Document = Document.replace("${jbbSkpdkbTerima}", "" + rpformat.format(bayarJbbSkpdkb(String.valueOf(entEsptpd.geteOid()))));
                    Document = Document.replace("${jbbSkpdkbTerimaTerbilang}", "" + terbilang((int) bayarJbbSkpdkb(String.valueOf(entEsptpd.geteOid()))));
                    Document = Document.replace("${dendaSkpdReklame}", "" + String.valueOf(rpformat.format(entReklamedenda.getJumlah_denda())));
                    Document = Document.replace("${dendaSkpdkbReklame}", "" + String.valueOf(rpformat.format(entReklamedenda.getJumlah_denda())));
                    Document = Document.replace("${dendaSkpdReklameTerbilang}", "" + terbilang((int) entReklamedenda.getJumlah_denda()));
                    Document = Document.replace("${dendaSkpdkbReklameTerbilang}", "" + terbilang((int) entReklamedenda.getJumlah_denda()));
                    Document = Document.replace("${kodeBayarDendaSkpd}", "" + String.valueOf(entReklamedenda.getKode_skpd()));
                    Document = Document.replace("${kodeBayarDendaSkpdkb}", "" + String.valueOf(entReklamedenda.getKode_skpd()));
                    Document = Document.replace("${kodeBayarJbbSkpd}", "" + String.valueOf(entReklame_jbb.getKode_skpd()));
                    Document = Document.replace("${kodeBayarJbbSkpdkb}", "" + String.valueOf(entReklame_jbb.getKode_skpd()));
                    Document = Document.replace("${rincianDendaSkpdRek}", tbSkpdDendaReklame(entReklameSkpdMain.getOID()));
                    Document = Document.replace("${besarDendaSkpdRek}", "" + entReklamedenda.getBesar_denda());
                    Document = Document.replace("${jumlahDendaSkpdRek}", "" + rpformat.format(entReklamedenda.getJumlah_denda()));
                    Document = Document.replace("${jumlahDendaSkpdkbRek}", "" + jumlahDendaSkpdkb(String.valueOf(entEsptpd.geteOid())));
                    Document = Document.replace("${totalDendaSkpdRek}", "" + rpformat.format(entReklamedenda.getJumlah_denda()));
                    Document = Document.replace("${totalDendaSkpdkbRek}", "" + rpformat.format(jumlahDendaSkpdkb1(String.valueOf(entEsptpd.geteOid()))));
                    Document = Document.replace("${NoSkpdRek}", "" + entEsptpd.geteNoSktpd());
                    Document = Document.replace("${NoSkpdDenda}", "" + getKodeSkpdRek("" + entReklamedenda.getKode_skpd()));
                    Document = Document.replace("${NoSkpdJbb}", "" + getKodeSkpdRek("" + entReklame_jbb.getKode_skpd()));
                    Document = Document.replace("${jabatan}", "" + namaBadan.getJabatan());
                    Document = Document.replace("${REK_JBB_REKLAME}", "" + rekJbb);
                    if(entReklameSkpdMain.getStatus()== AppSetting.JNS_PERMOHONAN_TURUN){
                        Document = Document.replace("${TanggalDiproses}", "-");
                    }else{
                        Document = Document.replace("${TanggalDiproses}", Formater.formatDate2(""+tgldiproses, "yyyy-mm-dd", "dd-mm-yyyy"));
                    }   

                    //footer
                    Document = Document.replace("${NAMA-KEPALA-BIDANG}", "" + namakabib);
                    Document = Document.replace("${NIP-KEPALA-BIDANG}", "" + nipkabib);
                %>

                <%if (!id_Doc.equals("0")) {%> 
                <%=Document%> 
                <%} else {%>
                Laporan tidak ditemukan
                <%}%>
            </div>
            <br/> 
            <br/>
            <br/>
        </div>
</body>
<script>
    $(document).ready(function () {
        $('.btnprint').click(function () {
            //$('.tablereport').show().printElement();
            window.print();
        });
        var specialElementHandlers = {
            '#editor': function (element, renderer) {
                return true;
            }
        };
$('.btnprintpdf').click(function () {
    var tableElement = document.getElementById("tablereport");

    html2canvas(tableElement, {
        scale: 2, // Tingkatkan resolusi untuk hasil yang lebih tajam
        useCORS: true // Pastikan CORS diaktifkan jika ada elemen eksternal
    }).then(function (canvas) {
        var imgData = canvas.toDataURL("image/jpeg", 1.0);
        var pdf = new jsPDF('p', 'mm', 'a4');
        var imgWidth = 210; // Lebar halaman PDF dalam mm (A4)
        var pageHeight = 297; // Tinggi halaman PDF dalam mm (A4)
        var imgHeight = (canvas.height * imgWidth) / canvas.width; // Tinggi gambar berdasarkan proporsi
        var heightLeft = imgHeight;

        var position = 0;

        // Tambahkan gambar ke halaman PDF
        pdf.addImage(imgData, 'JPEG', 0, position, imgWidth, imgHeight);
        heightLeft -= pageHeight;

        // Jika konten lebih dari satu halaman
        while (heightLeft > 0) {
            position -= pageHeight; // Pindah ke halaman berikutnya
            pdf.addPage();
            pdf.addImage(imgData, 'JPEG', 0, position, imgWidth, imgHeight);
            heightLeft -= pageHeight;
        }

        // Simpan file PDF
        pdf.save('<%=namaBadan.getNbNPWPD()%>(<%=indoMonth[blntit]%>-<%=entEsptpd.getETahunPajak()%>).pdf');
    }).catch(function (error) {
        console.error("Error saat membuat PDF:", error);
    });
});
        $(".btnclose").click(function (){
            window.close();
        });
    });
</script> 
<!--<button style="float: right" class="btn btn-success btnprint" type="button">Cetak</button>-->
</html>
