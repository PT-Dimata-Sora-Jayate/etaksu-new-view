<%@page import="com.dimata.wpupload.entity.namaKabid.PstNamaKabid"%>
<%@page import="com.dimata.wpupload.entity.namaKabid.NamaKabid"%>
<%@page import="com.dimata.wpupload.form.esptpd.FrmReklameSkpdDetail"%>
<%@page import="com.dimata.iklan.entity.jenis_rek.PstRekJenis"%>
<%@page import="com.dimata.wpupload.entity.reklame.Reklamepermohonan"%>
<%@page import="com.dimata.wpupload.entity.ketetapan.PstJenisKetetapan"%>
<%@page import="com.dimata.wpupload.entity.reklame.PstReklamepermohonan"%>
<%@page import="com.dimata.wpupload.entity.reklame.PstReklameKategori"%>
<%@page import="com.dimata.wpupload.entity.reklame.ReklameKategori"%>
<%@page import="org.json.JSONObject"%>
<%@page import="org.json.JSONArray"%>
<%@page import="com.dimata.wpupload.entity.esptpd.PstReklameSkpdDetail"%>
<%@page import="com.dimata.wpupload.entity.esptpd.ReklameSkpdMain"%>
<%@page import="com.dimata.webclient.AppSetting"%>
<%@page import="com.dimata.wpupload.entity.wpnamabadan.PstNamaBadan"%>
<%@page import="com.dimata.wpupload.entity.esptpd.PstESPTPD"%>
<%@page import="com.dimata.dtaxintegration.entity.payment.PstPaymentPhrforOpenPhr"%>
<%@page import="com.dimata.wpupload.entity.esptpd.PstReklameSkpdMain"%>
<%@page import="com.dimata.wpupload.form.esptpd.FrmReklameSkpdMain"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
    <head>
        <%@ include file = "../../../main/javainit.jsp" %>
        <title>Print Belum Bayar | <%=appName%></title>
        <link href="<%=approot%>/imgcompany/tabanan.png" rel="shortcut icon">
        <link href="../../../styles/wpupload/css/bootstrap.min.css" rel="stylesheet">
        <link href="../../../styles/wpupload/css/bootstrap-responsive.min.css" rel="stylesheet">
        <link href="../../../styles/wpupload/css/font-google.css" rel="stylesheet">
        <link href="../../../styles/wpupload/css/font-awesome.css" rel="stylesheet">
        <link href="../../../styles/wpupload/css/style.css" rel="stylesheet">
        <link href="https://printjs-4de6.kxcdn.com/print.min.css" rel="stylesheet">
        <script type="text/javascript" src="../../../styles/jquery.js"></script> 
        <script type="text/javascript" src="../../../styles/jQuery.print.js"></script> 
        <script type="text/javascript" src="../../../styles/printJs/printJS.js"></script> 
        <!--<script type="text/javascript" src="https://printjs-4de6.kxcdn.com/print.min.js"></script>--> 
        <script src="https://cdnjs.cloudflare.com/ajax/libs/jspdf/0.9.0rc1/jspdf.min.js"></script>
        <script src="https://cdnjs.cloudflare.com/ajax/libs/html2canvas/0.4.1/html2canvas.min.js"></script>
    </head>
    <style>
        @media print{
            .container {display:none;}
        }
        table tr td{
            line-height: 10px;
            font-size: 10px;
        }
        #printarea{
            margin: 0 20px 0 20px;
        }
    </style>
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
        
        NamaKabid namaKabid = new NamaKabid();
        Formater format = new Formater();
        String wrKabib = "`TANGGAL_BERLAKU` < '"+format.formatDate(new Date(), "yyyy-MM-dd")+"'";
        Vector namaKabib = PstNamaKabid.list(0, 0, wrKabib, " `TANGGAL_BERLAKU` DESC LIMIT 1");
        for (int i = 0; i < namaKabib.size(); i++) {
            namaKabid = (NamaKabid) namaKabib.get(i);
        }
        String namakabib = namaKabid.getNama_kabid();//PstSystemProperty.getValueByName("NAMA_KEPALA_BIDANG");
        String nipkabib = namaKabid.getNip();//PstSystemProperty.getValueByName("NIP_KEPALA_BIDANG");
        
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
//                    whereClause += " And view_e_sptpd.`TGL_INPUT` BETWEEN '"+tglawal+"' AND '"+tglakhir+" 23:59:59' \n"; 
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

//                    WeCategory += " And (MONTH(`"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_TGL_INPUT]+"`) = '"+blnBulan+"'";
//                    WeCategory += " And YEAR(`"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_TGL_INPUT]+"`)='"+blnTahun+"')\n";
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
//                    WeCategory += " And "+PstESPTPD.fieldNames[PstESPTPD.FLD_TAHUN_PAJAK]+"="+tahun+"\n";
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
//        if(statusTagihan.equals("2")){
//            WeCategory  += " AND `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_ID_ESPTPD]+"` "
//                        + "IN ( SELECT `"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_NOID]+"` "
//                        + "FROM `"+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"`)\n";
//        }else if(statusTagihan.equals("1")){
//            WeCategory  += " AND `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_ID_ESPTPD]+"` "
//                        + "NOT IN ( SELECT `"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_NOID]+"` "
//                        + "FROM `"+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"`)\n";
//        }
        
        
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
        
        double totalPajak = 0;
        double totalDenda = 0;
        double totalJbb = 0;
        int jumlahRek = 0;
        
        int no = 1;
        
        String[] HeaderNormal = {
            "No ",
            "NPWPD",
            "NO SKPD",
            "NO REGISTER",
            "NAMA WP",
            "TIPE LAPORAN",
            "ALAMAT",
            "ISI REKLAME",
            "LOKASI PEMASANGAN",
            "KECAMATAN",
            
            "KELURAHAN",
            "JENIS REKLAME",
            "STATUS",
            "UKURAN",
            "AWAL MASSA PAJAK",
            "AKHIR MASSA PAJAK",
            "TANGGAL PROSES",
            "TOTAL PAJAK",
            "DENDA"
        };
        
        String[] HeaderTurun = {
            "No ",
            "NPWPD",
            "NO SKPD",
            "NO REGISTER",
            "NAMA WP",
            "TIPE LAPORAN",
            "ALAMAT",
            "ISI REKLAME",
            "LOKASI PEMASANGAN",
            "KECAMATAN",
            
            "KELURAHAN",
            "JENIS REKLAME",
            "STATUS",
            "UKURAN",
            "AWAL MASSA PAJAK",
            "AKHIR MASSA PAJAK",
            "TANGGAL PROSES",
            "TOTAL PAJAK",
            "JBB"
        };
        
        String[] Header = HeaderNormal;
        if(statusRek == 3){
            Header = HeaderTurun;
        }
    %>
    <%!
        //for skpd reklame tbale rincian
        public String tbSkpdReklame(long oidMain){
            String dataTb = "";
            String wrGetJenisReklame = PstReklameSkpdDetail.fieldNames[PstReklameSkpdDetail.FLD_SKPD_MAIN_ID]+"="+oidMain+"";
            Vector getJenisReklame = PstReklameSkpdDetail.listJoinReklameJenis(0, 0, wrGetJenisReklame, "");
            if(getJenisReklame.size()>0){
                int p = 1;
                for (int i = 0; i < getJenisReklame.size(); i++) {
                    HashMap dataReklame = (HashMap) getJenisReklame.get(i);
                    dataTb +="<div>P"+p+") "+dataReklame.get(PstReklameSkpdDetail.fieldNames[PstReklameSkpdDetail.FLD_PANJANG])+" x "
                           + ""+dataReklame.get(PstReklameSkpdDetail.fieldNames[PstReklameSkpdDetail.FLD_LEBAR])+" x "
                           + ""+dataReklame.get(PstReklameSkpdDetail.fieldNames[PstReklameSkpdDetail.FLD_SISI])+" x "
                           + ""+dataReklame.get(PstReklameSkpdDetail.fieldNames[PstReklameSkpdDetail.FLD_JUMLAH])+"</div>";
                    p++;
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
                for (int i = 0; i < getJenisReklame.size(); i++) {
                    HashMap dataReklame = (HashMap) getJenisReklame.get(i);
                    dataTb +="<div>P"+p+")"+dataReklame.get("LOKASI_REK")+"</div>";
                    p++;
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
                for (int i = 0; i < getJenisReklame.size(); i++) {
                    HashMap dataReklame = (HashMap) getJenisReklame.get(i);
                    dataTb +="<div>P"+p+")"+dataReklame.get("KEC")+"</div>";
                    p++;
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
                for (int i = 0; i < getJenisReklame.size(); i++) {
                    HashMap dataReklame = (HashMap) getJenisReklame.get(i);
                    dataTb +="<div>P"+p+")"+dataReklame.get("KEL")+"</div>";
                    p++;
                }
            }
            return dataTb;
        }
    %>
    <body style="background-color: #fff">
        <center>
            <div class="container" style="height: 50px;margin: 10px;width: 18cm">
                <div style="float: right;margin-top: 10px">
                    <button style="margin-right: 1px" class="btn btn-success btnprint" type="button">Print</button>
                    <button style="margin-right: 1px" class="btn btn-danger btnclose" type="button">Tutup</button>
                </div>
            </div>
        </center>
        <div id="printarea">
            <center>
                <table border="1" width="100%">
                    <tr>
                        <td>No.</td>
                        <td>NPWPD</td>
                        <td>NO.SKPD</td>
                        <td>NO.REGISTER</td>
                        <td>NAMA WP</td>
                        <td>TIPE LAPORAN</td>
                        <td>ALAMAT</td>
                        <td>ISI REKLAME</td>
                        <td>LOKASI PEMASANGAN</td>
                        <td>KECAMATAN</td>

                        <td>KELURAHAN</td>
                        <td>JENIS REKLAME</td>
                        <td>STATUS</td>
                        <td>UKURAN</td>
                        <td>AWAL MASSA PAJAK</td>
                        <td>AKHIR MASSA PAJAK</td>
                        <td>TANGGAL PROSES</td>
                        <%if(statusRek == 3){%>
                        <td>TOTAL PAJAK</td>
                        <td>JBB</td>
                        <%}else{%>
                        <td>TOTAL PAJAK</td>
                        <td>DENDA</td>
                        <%}%>
                    </tr>
                    <%
                    JSONArray dataArr = new JSONArray();
                    for (int i = 0; i < listAlltagihan.size(); i++) {
                        HashMap<String,String> data = (HashMap) listAlltagihan.get(i);
                        JSONObject dataObj = new JSONObject();
                    
                        double pajak = 0;
                        double denda = 0;
                        double jbb = 0;

                        ReklameSkpdMain entMain = new ReklameSkpdMain();
                        try {
                            entMain = PstReklameSkpdMain.fetchExc(Long.valueOf(data.get("REKMAINSKPD")));
                        } catch (Exception e) {
                        }
                        
                        if(statusRek == 3){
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

//                            HashMap<String,String> getsptpd = new HashMap<String,String>();
//                            if(!rekMainData.get("SKPDKBPARENT").equals("0")){
//                                String wrGetSptpd = " rekmain.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_KODE_SKPD]+"` = "+Long.valueOf(rekMainData.get("SKPDKBPARENT"))+"";
//                                Vector vecGetsptpd = PstESPTPD.getRekMain(0, 0, wrGetSptpd, "", "");
//                                if(vecGetsptpd.size()>0){
//                                    for (int z = 0; z < vecGetsptpd.size(); z++) {
//                                        getsptpd = (HashMap) vecGetsptpd.get(z);
//                                    }
//                                }
//                                pajak = Double.valueOf(rekMainData.get("PAJAK")) - Double.valueOf(getsptpd.get("PAJAK"));
//                                denda = Double.valueOf(rekMainData.get("DENDA"));
//                            }
                        }


                        //totalPajak += pajak;
                        totalDenda += denda;
                        totalJbb += jbb;
                        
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
                                dataJenisRek +="<div>P"+p+")"+dataReklame.get(""+PstRekJenis.fieldNames[PstRekJenis.FLD_NAMA_REK_JENIS])+"</div>";
                                p++;
                            }
                        }
                        if(data.get("TYPELAPORAN").equals(""+AppSetting.TYPE_LAPORAN_SKPDKB)){
                            jmlhPajak = pajak;//Double.valueOf(""+data.get("JMLHBAYAR"));
                        }
                        totalPajak += jmlhPajak;
                    %>
                    
                    <tr>
                        <td><%=no%></td>
                        <td><%=data.get("NPWPD")%></td>
                        <td><%=data.get("NOSKPD")%></td>
                        <td><%=data.get("NOREGISTER")%><%=keterangan%></td>
                        <td><%=data.get("NAMABADAN")%></td>
                        <td><%=data.get("TYPELAPORANNAMA")%></td>
                        <td><%=data.get("ALAMATUSAHA")%></td>
                        <td><%=entMain.getReklame_isi()%></td>
                        <!--<td><%//tbLokasiPemasangan(Long.valueOf(data.get("REKMAINSKPD")))%></td>-->
                        <td><%=dataLokasi%></td>
                        <!--<td><%//tbKec(Long.valueOf(data.get("REKMAINSKPD")))%></td>-->
                        <td><%=dataKec%></td>

                        <!--<td><%//tbKel(Long.valueOf(data.get("REKMAINSKPD")))%></td>-->
                        <td><%=dataKel%></td>
                        <!--<td><%//data.get("KATREK")%></td>--> 
                        <td><%=dataJenisRek%></td>
                        <td><%=statusRekview%></td>
                        <!--<td><%//tbSkpdReklame(Long.valueOf(data.get("REKMAINSKPD")))%></td>-->
                        <td><%=dataUkuran%></td>
                        <td><%=data.get("MULAI_IJIN")%></td>
                        <td><%=data.get("AKHIR_IJIN")%></td>
                        <td><%=data.get("TGLTRANSAKSI")%></td>
                        <%if(statusRek == 3){%>
                            <!--<td><%//FRMHandler.FormatRupiah(Math.round(pajak))%></td>-->
                            <td><%=FRMHandler.FormatRupiah(Math.round(jmlhPajak))%></td>
                            <td><%=FRMHandler.FormatRupiah(Math.round(jbb))%></td>
                        <%}else{%>
                            <!--<td><%//FRMHandler.FormatRupiah(Math.round(pajak))%></td>-->
                            <td><%=FRMHandler.FormatRupiah(Math.round(jmlhPajak))%></td>
                            <td><%=FRMHandler.FormatRupiah(Math.round(denda))%></td>
                        <%}%>
                    </tr>
                    <%
                        dataObj.put(""+Header[0],""+no);
                        dataObj.put(""+Header[1],""+data.get("NPWPD"));
                        dataObj.put(""+Header[2],""+data.get("NOSKPD"));
                        dataObj.put(""+Header[3],""+data.get("NOREGISTER"));
                        dataObj.put(""+Header[4],""+data.get("NAMABADAN"));
                        dataObj.put(""+Header[5],""+data.get("TYPELAPORANNAMA"));
                        dataObj.put(""+Header[6],""+data.get("ALAMATUSAHA"));
                        dataObj.put(""+Header[7],""+entMain.getReklame_isi());
                        //dataObj.put(""+Header[8],""+tbLokasiPemasangan(Long.valueOf(data.get("REKMAINSKPD"))));
                        dataObj.put(""+Header[8],""+dataLokasi);
                        //dataObj.put(""+Header[9],""+tbKec(Long.valueOf(data.get("REKMAINSKPD"))));
                        dataObj.put(""+Header[9],""+dataKec);
                        
                        //dataObj.put(""+Header[10],""+tbKel(Long.valueOf(data.get("REKMAINSKPD"))));
                        dataObj.put(""+Header[10],""+dataKel);
                        //dataObj.put(""+Header[11],""+data.get("KATREK"));
                        dataObj.put(""+Header[11],""+dataJenisRek);
                        dataObj.put(""+Header[12],""+statusRekview);
                        //dataObj.put(""+Header[13],""+tbSkpdReklame(Long.valueOf(data.get("REKMAINSKPD"))));
                        dataObj.put(""+Header[13],""+dataUkuran);
                        dataObj.put(""+Header[14],""+data.get("MULAI_IJIN"));
                        dataObj.put(""+Header[15],""+data.get("AKHIR_IJIN"));
                        dataObj.put(""+Header[16],""+data.get("TGLTRANSAKSI"));
                        if(statusRek == 3){
                            //dataObj.put(""+Header[17],""+FRMHandler.FormatRupiah(Math.round(pajak)));
                            dataObj.put(""+Header[17],""+FRMHandler.FormatRupiah(Math.round(jmlhPajak)));
                            dataObj.put(""+Header[18],""+FRMHandler.FormatRupiah(Math.round(jbb)));
                        }else{
                            //dataObj.put(""+Header[17],""+FRMHandler.FormatRupiah(Math.round(pajak)));
                            dataObj.put(""+Header[17],""+FRMHandler.FormatRupiah(Math.round(jmlhPajak)));
                            dataObj.put(""+Header[18],""+FRMHandler.FormatRupiah(Math.round(denda)));
                        }
                        dataArr.put(dataObj);
                        
                        no++;
                    }
                    
                    %>
                    <tr>
                        <td></td>
                        <td></td>
                        <td></td>
                        <td></td>
                        <td></td>
                        <td></td>
                        <td></td>
                        <td></td>
                        <td></td>
                        <td></td>
                        
                        <td></td>
                        <td></td>
                        <td>JUMLAH REKLAME</td>
                        <td><%=jumlahRek%></td>
                        <td></td>
                        <td></td>
                        <td><b>TOTAL</b></td>
                        <%if(statusRek == 3){%>
                        <td><%=FRMHandler.FormatRupiah(Math.round(totalPajak))%></td>
                        <td><%=FRMHandler.FormatRupiah(Math.round(totalJbb))%></td>
                        <%}else{%>
                        <td><%=FRMHandler.FormatRupiah(Math.round(totalPajak))%></td>
                        <td><%=FRMHandler.FormatRupiah(Math.round(totalDenda))%></td>
                        <%}%>
                    </tr>
                    <%
                        JSONObject dataObj = new JSONObject();
                        dataObj.put(""+Header[0],"");
                        dataObj.put(""+Header[1],"");
                        dataObj.put(""+Header[2],"");
                        dataObj.put(""+Header[3],"");
                        dataObj.put(""+Header[4],"");
                        dataObj.put(""+Header[5],"");
                        dataObj.put(""+Header[6],"");
                        dataObj.put(""+Header[7],"");
                        dataObj.put(""+Header[8],"");
                        dataObj.put(""+Header[9],"");
                        
                        dataObj.put(""+Header[10],"");
                        dataObj.put(""+Header[11],"");
                        dataObj.put(""+Header[12],"JUMLAH REKLAME");
                        dataObj.put(""+Header[13],""+jumlahRek);
                        dataObj.put(""+Header[14],"");
                        dataObj.put(""+Header[15],"");
                        dataObj.put(""+Header[16],"TOTAL");
                        if(statusRek == 3){
                        dataObj.put(""+Header[17],""+FRMHandler.FormatRupiah(Math.round(totalPajak)));
                        dataObj.put(""+Header[18],""+FRMHandler.FormatRupiah(Math.round(totalJbb)));
                        }else{
                        dataObj.put(""+Header[17],""+FRMHandler.FormatRupiah(Math.round(totalPajak)));
                        dataObj.put(""+Header[18],""+FRMHandler.FormatRupiah(Math.round(totalDenda)));
                        }
                        dataArr.put(dataObj);
                    %>
                </table>
            </center>
        </div>
    </body>
    <script>
        var header = [];
        var someJSONdata = <%=dataArr%>;
        <% 
            for (int i = 0; i < Header.length; i++) {
        %>
            header.push("<%=Header[i]%>");
        <%            
            }
        %>
        <%
            String titleRepost = "";

            if(jenisDokumen.equals("1")){
                titleRepost = "PIUTANG KURANG BAYAR";
            }else{
                titleRepost = "PIUTANG";
            }
            
            String title = "";
            if(typeSearch.equals("1")){
                title = "REPORT "+titleRepost+" PAJAK REKLAME"+reklameKat+""+status+" HARIAN "+tglawal+" SAMPAI "+tglakhir;
            }else if(typeSearch.equals("2")){
                title = "REPORT "+titleRepost+" PAJAK REKLAME"+reklameKat+""+status+" BULAN "+indoMonth[Integer.valueOf(blnBulan)-1]+" TAHUN "+blnTahun+"";
            }else if(typeSearch.equals("3")){
                title = "REPORT "+titleRepost+" PAJAK REKLAME"+reklameKat+""+status+" TAHUN "+tahun+"";
            }else{
                title = "REPORT "+titleRepost+" PAJAK REKLAME"+reklameKat+""+status;
            }
        %>
        var header2 = "<%=title%>";
        var costumeFooter = "   <div style='float: right;margin-top:50px;page-break-after: always'>\n\
                                    <center>\n\
                                        <div>KEPALA BIDANG PAJAK DAERAH LAINNYA, DANA TRANSFER</div>\n\
                                        <div>DAN PENERIMAAN LAIN-LAIN</div>\n\
                                        <div style='margin-top:80px;text-decoration: underline;'><b><%=namakabib%></b></div>\n\
                                        <div>Pembina</div>\n\
                                        <div>NIP.<%=nipkabib%></div>\n\
                                    </center>\n\
                                </div>";
        $(".btnprint").click(function (){
            printJS({
                printable: someJSONdata,
                properties: header,
                type: 'json',
                gridHeaderStyle: 'color: #000;  border: 1px solid #000;font-size:10px',
                gridStyle: 'border: 1px solid #000;font-size:12px;line-height: 11px;',
                header: '<center><div><%=AppSetting.NAMA_KABUPATEN%></div><div>'+header2+'</div></center>'
            });
        });
        $(".btnclose").click(function (){
            window.close();
        });
    </script> 
</html>
