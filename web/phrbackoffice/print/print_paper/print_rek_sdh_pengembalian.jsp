<%@page import="com.dimata.wpupload.entity.namaKabid.PstNamaKabid"%>
<%@page import="com.dimata.wpupload.entity.namaKabid.NamaKabid"%>
<%@page import="com.dimata.iklan.entity.jbbReturn.PstJbbRetun"%>
<%@page import="com.dimata.wpupload.entity.esptpd.PstReklame_jbb"%>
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
        <title>Print Ketetapan | <%=appName%></title>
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
        String statusRek = FRMQueryString.requestString(request,"schStatusRek");
        String jenisUsaha = FRMQueryString.requestString(request,"schJenisUsaha");
        String blnBulan = FRMQueryString.requestString(request,"schBulanBln");
        String blnTahun = FRMQueryString.requestString(request,"schTahunBln");
        String tahun = FRMQueryString.requestString(request,"schTahun");
        String typeBayar = FRMQueryString.requestString(request,"schJenisPembayaraan");
        String jthBulan = FRMQueryString.requestString(request,"schJthBulan");
        String jthTahun = FRMQueryString.requestString(request,"schJthTahun");
        String statusTagihan = FRMQueryString.requestString(request,"statusTagihan");
        String noPajak = FRMQueryString.requestString(request,"noPajak");
        int kecamatan = FRMQueryString.requestInt(request,FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_KEC_ID]);
        int kelurahan = FRMQueryString.requestInt(request,FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_KEL_ID]);
        Long kategoriRek = FRMQueryString.requestLong(request,FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_ID_KATEGORI]);
        String searchTerm = FRMQueryString.requestString(request,"DataTabelSch");

        String typeSearch = FRMQueryString.requestString(request,"typeSearch");

        String reklameKat = "";
        if(kategoriRek !=0){
            ReklameKategori entrek = PstReklameKategori.fetchExc(kategoriRek);
            reklameKat =" "+entrek.getNama();
        }

        String status = "";
        if(!statusRek.equals("")){
            Reklamepermohonan entpermo = PstReklamepermohonan.fetchExc(Long.valueOf(statusRek));
            status = " "+entpermo.getJenis_permohonan();
        }
        /* get record to display */
        String whereClause =" 1=1 ";
        if (searchTerm == null){       
            whereClause += "";
        }else{
            whereClause +=" AND (tagihan."+PstESPTPD.fieldNames[PstESPTPD.FLD_NPWPD]+" like '%"+searchTerm+"%'";
            whereClause +=" or namabadan."+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NAMA_BADAN]+" like '%"+searchTerm+"%'";
            whereClause +=" or rekMain."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_NOMER_PAJAK]+" like '%"+searchTerm+"%'";
            whereClause +=" or ketetapan."+PstJenisKetetapan.fieldNames[PstJenisKetetapan.FLD_JENIS_KETETAPAN_NAME]+" like '%"+searchTerm+"%'";
            whereClause +=" or rekPermo."+PstReklamepermohonan.fieldNames[PstReklamepermohonan.FLD_JENIS_PERMOHONAN]+" like '%"+searchTerm+"%'";
            whereClause +=" or rekMain."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_REKLAME_ISI]+" like '%"+searchTerm+"%'";
            whereClause += ")";
        }

        //per hari
        if(!tglawal.equals("0") && !tglakhir.equals("0") && typeSearch.equals("1")){
            if(statusTagihan.equals("1")){
                whereClause += " And `jbbreturn`.`"+PstJbbRetun.fieldNames[PstJbbRetun.FLD_TGL_TARIK]+"` BETWEEN '"+tglawal+"' AND '"+tglakhir+" 23:59:59' ";
                //whereClause += " And `rekmain2`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_REG_DATE]+"` BETWEEN '"+tglawal+"' AND '"+tglakhir+" 23:59:59' "; 
            }else if(statusTagihan.equals("2")){
                whereClause += " And `payment`.`"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_TGLTRANSAKSI]+"` BETWEEN '"+tglawal+"' AND '"+tglakhir+" 23:59:59' \n"; 
            }else{
                whereClause += " And `rekMain`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_REG_DATE]+"` BETWEEN '"+tglawal+"' AND '"+tglakhir+" 23:59:59' "; 
            }
        }

        String WeCategory = " "+whereClause;
        if(jenisPajak != ""){
           WeCategory +=" And "+PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_PAJAK]+"="+jenisPajak;
        }
        if(jenisDokumen != ""){
            WeCategory +=" And "+PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_LAPORAN]+"="+jenisDokumen;
        }
        if(abtJenis != "") {
           WeCategory += " And "+PstNamaBadan.fieldNames[PstNamaBadan.FLD_ABT_JENIS_ID]+"="+abtJenis;
        }
        if(jenisUsaha != ""){
            WeCategory += " And "+PstNamaBadan.fieldNames[PstNamaBadan.FLD_KODE_JENIS_USAHA]+"="+jenisUsaha;
        }
        if(jenisUsaha != ""){
            WeCategory += " And "+PstNamaBadan.fieldNames[PstNamaBadan.FLD_KODE_JENIS_USAHA]+"="+jenisUsaha;
        }
        //kategori rek
        if(kategoriRek != 0){
            WeCategory += " AND rekMain."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_ID_KATEGORI]+"="+kategoriRek+"\n";
        }
        //per bulan
        if(blnBulan != "" && blnTahun != "" && typeSearch.equals("2")){
            if(statusTagihan.equals("1")){//belum bayar
                WeCategory += " And (MONTH(`jbbreturn`.`"+PstJbbRetun.fieldNames[PstJbbRetun.FLD_TGL_TARIK]+"`) = '"+blnBulan+"'";
                WeCategory += " And YEAR(`jbbreturn`.`"+PstJbbRetun.fieldNames[PstJbbRetun.FLD_TGL_TARIK]+"`) ='"+blnTahun+"')\n";
//                WeCategory += " And (MONTH(`rekmain2`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_REG_DATE]+"`) = '"+blnBulan+"'";
//                WeCategory += " And YEAR(`rekmain2`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_REG_DATE]+"`)='"+blnTahun+"')\n";
            }else if(statusTagihan.equals("2")){//sudah bayar
                WeCategory += " And (MONTH(`rekMain`.`"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_TGLTRANSAKSI]+"`) = '"+blnBulan+"'";
                WeCategory += " And YEAR(`rekMain`.`"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_TGLTRANSAKSI]+"`)='"+blnTahun+"')\n";
            }else{// all
                WeCategory += " And (MONTH(`rekMain`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_REG_DATE]+"`) = '"+blnBulan+"'";
                WeCategory += " And YEAR(`rekMain`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_REG_DATE]+"`)='"+blnTahun+"')\n";
            }
        }
        //pertahun
        if(tahun != "" && typeSearch.equals("3")){
            if(statusTagihan.equals("1")){
                WeCategory += " And YEAR(`jbbreturn`.`"+PstJbbRetun.fieldNames[PstJbbRetun.FLD_TGL_TARIK]+"`) = "+tahun;
                //WeCategory += " And YEAR(`rekmain2`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_REG_DATE]+"`) = "+tahun;
            }else if(statusTagihan.equals("2")){
                WeCategory += " And YEAR(`payment`.`"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_TGLTRANSAKSI]+"`)='"+tahun+"'\n";
            }else{
                WeCategory += " And YEAR(`rekMain`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_REG_DATE]+"`) = "+tahun;
            }
        }
        //jatuh tempo
        if(jthTahun != "" && jthBulan != "" && typeSearch.equals("4")){
            WeCategory += " And MONTH(`rekMain`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_TANGGAL_SELESAI_IJIN]+"`) = "+jthBulan;
            WeCategory += " And YEAR(`rekMain`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_TANGGAL_SELESAI_IJIN]+"`) = "+jthTahun;
        }
        if(statusRek != "" && statusRek.equals("3") ){//&& jenisPajak.equals(""+AppSetting.TYPE_REPORT_REKLAME)) {
           WeCategory += " AND rekMain."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_STATUS]+"="+statusRek+"\n";
        }else if(statusRek != ""){// && jenisPajak.equals(""+AppSetting.TYPE_REPORT_REKLAME)){
            if(statusRek.equals("4")){
                WeCategory += " AND "+PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_ID_ESPTPD]+" NOT IN (SELECT "+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_NOID]+" FROM "+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+")\n";
            }else{
                WeCategory += " And rekMain."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_JENIS_PERMOHONAN]+"="+statusRek+"\n";
                WeCategory += " AND rekMain."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_STATUS]+"!=3\n";
            }
        }
        //mencari berdasrkan no pajak
        if(!noPajak.equals("")){
            WeCategory += " AND rekMain."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_NOMER_PAJAK]+"="+noPajak+"\n";
        }
        //mencari kecamatan
        if(kecamatan != 0){
            WeCategory += " AND rekdetail."+PstReklameSkpdDetail.fieldNames[PstReklameSkpdDetail.FLD_ID_KEC]+"="+kecamatan+"\n";
        }
        //mencari kecamatan
        if(kelurahan != 0){
            WeCategory += " AND rekdetail."+PstReklameSkpdDetail.fieldNames[PstReklameSkpdDetail.FLD_ID_KEL]+"="+kelurahan+"\n";
        }

        WeCategory += "   AND `rekMain`.`STATUS` = "+AppSetting.JNS_PERMOHONAN_TURUN+"\n";
        WeCategory += " AND `rekMain`.`SKPD_MAIN_ID` IN (SELECT `ID_SKPD_TURUN` FROM `reklame_jbb_return` )\n";

        String order = "rekMain.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_NOMER_REGISTER]+"` asc";
        ArrayList <HashMap> dataJbb = new ArrayList<HashMap>();
        dataJbb = PstReklame_jbb.listJbbSdhPengenbalian(0, 0, WeCategory, ""+order);
        
        double totalPajak = 0;
        double totalDenda = 0;
        double totalJbb = 0;
        
        String[] HeaderNormal = {
            "No ",
            "NPWPD",
            "NO WAJIB PAJAK",
            "NAMA WP",
            "TIPE LAPORAN",
            "ALAMAT USAHA",
            "ISI REKLAME",
            "LOKASI PEMASANGAN",
            "KECAMATAN",
            "KELURAHAN",
            
            "JENIS REKLAME",
            "UKURAN",
            "AWAL MASSA PAJAK",
            "AKHIR MASSA PAJAK",
            "TANGGAL PROSES",
            "JUMLAH PAJAK JBB",
            "TANGGAL SETOR JBB",
            "TOTAL SETOR JBB",
            "TANGGAL TARIK JBB",
            "TOTAL TARIK JBB",
            
            "SALDO JBB",
        };
        
        String[] HeaderTurun = {
            "No ",
            "NPWPD",
            "NO WAJIB PAJAK",
            "NAMA WP",
            "TIPE LAPORAN",
            "ALAMAT USAHA",
            "ISI REKLAME",
            "LOKASI PEMASANGAN",
            "KECAMATAN",
            "KELURAHAN",
            
            "JENIS REKLAME",
            "UKURAN",
            "AWAL MASSA PAJAK",
            "AKHIR MASSA PAJAK",
            "TANGGAL PROSES",
            "JUMLAH PAJAK JBB",
            "TANGGAL SETOR JBB",
            "TOTAL SETOR JBB",
            "TANGGAL TARIK JBB",
            "TOTAL TARIK JBB",
            
            "SALDO JBB",
        };
        
        String[] Header = HeaderNormal;
        if(statusRek.equals("3")){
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
                        <td>NO.WAJIB PAJAK</td>
                        <td>NAMA WP</td>
                        <td>TIPE LAPORAN</td>
                        <td>ALAMAT USAHA</td>
                        <td>ISI REKLAME</td>
                        <td>LOKASI PEMASANGAN</td>
                        <td>KECAMATAN</td>
                        <td>KELURAHAN</td>
                        
                        <td>JENIS REKLAME</td>
                        <td>UKURAN</td>
                        <td>AWAL MASSA PAJAK</td>
                        <td>AKHIR MASSA PAJAK</td>
                        <td>TANGGAL PROSES</td>
                        <td>JUMLAH PAJAK JBB</td>
                        <td>TANGGAL SETOR JBB</td>
                        <td>TOTAL SETOR JBB</td>
                        <td>TANGGAL TARIK JBB</td>
                        
                        <td>TOTAL TARIK JBB</td>
                        <td>SALDOJBB</td>
                    </tr>
                    <%
                    JSONArray dataArr = new JSONArray();
                    double totalSetor =0.0;
                    double totalTarik = 0.0;
                    double totalSaldo = 0.0;
                    double totalpjk =0.0;
        
                    int no = 1;
        
                    for (int i = 0; i < dataJbb.size(); i++) {
                        HashMap<String,String> data = (HashMap) dataJbb.get(i);
                        JSONObject dataObj = new JSONObject();
                    
                        double pajak = 0;
                        
                        String setor = "0";
                        String tarik = "0";
                        String tglSetor = "";
                        String tglTarik = "";
                        String skpdMain = "0";
                        String awalIjin = "-";
                        String akhirIjin = "-";
                        String Noreg = "0";
                        String skpdParent = data.get("SKPDPARENT");
                        boolean chek = true;
                        while (chek) { 
                            String WrGetOld = " rekMain."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_NOMER_PAJAK]+"="+data.get("NOPAJAK");
                            WrGetOld += " AND rekMain."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_SKPD_MAIN_ID]+"="+skpdParent;//baru
                            ArrayList <HashMap> getOldData = PstReklame_jbb.listJbbJoin(0, 0, WrGetOld, "");
                            if(getOldData.size()>0){
                                HashMap<String,String> dataOld = (HashMap) getOldData.get(0);
                                setor = ""+dataOld.get("SETOR");
                                tglSetor = ""+dataOld.get("TGLSETOR");
                                tglTarik = ""+dataOld.get("TGLTARIK");
                                skpdMain = ""+dataOld.get("SKPDMAINID");
                                tarik = ""+dataOld.get("TARIK");
                                awalIjin = ""+dataOld.get("AKHIRIJIN");
                                akhirIjin = ""+dataOld.get("SELESAIIJIN");
                                skpdParent = ""+dataOld.get("SKPDPARENT");
                                Noreg = ""+dataOld.get("NOREGISTER");
                                pajak = Double.valueOf(""+dataOld.get("JMLHPJK"));
                                if(String.valueOf(dataOld.get("JNSPERMO")).equals("1")){
                                    skpdParent = skpdMain;
                                    chek = false;
                                }
                            }else{
                                chek = false;
                            }
                        }
                        totalpjk += Math.round(pajak);
                        double saldo = Double.valueOf(""+setor) - Double.valueOf(""+data.get("JMLHTARIKJBB"));
                    %>
                    
                    <tr>
                        <td><%=no%></td>
                        <td><%=data.get("NPWPD")%></td>
                        <td><%=data.get("NOPAJAK")%></td>
                        <td><%=data.get("NAMAUSAHA")%></td>
                        <td><%=data.get("KETETAPANNAME")%></td>
                        <td><%=data.get("ALAMATUSAHA")%></td>
                        <td><%=data.get("REKLMAEISI")%></td>
                        <td><%=tbLokasiPemasangan(Long.valueOf(data.get("SKPDMAINID")))%></td>
                        <td><%=tbKec(Long.valueOf(data.get("SKPDMAINID")))%></td>
                        <td><%=tbKel(Long.valueOf(data.get("SKPDMAINID")))%></td>
                        
                        <td><%=data.get("KATEGORIREK")%></td>
                        <td><%=tbSkpdReklame(Long.valueOf(data.get("SKPDMAINID")))%></td>
                        <td><%=awalIjin%></td>
                        <td><%=akhirIjin%></td>
                        <td><%=data.get("TGLPROSES")%></td>
                        <td><%=FRMHandler.userFormatStringDecimal(pajak)%></td>
                        <td><%=tglSetor%></td>
                        <td><%=FRMHandler.userFormatStringDecimal(Double.valueOf(""+setor))%></td>
                        <td><%=data.get("TGLTARIKJBB")%></td>
                        <td><%=FRMHandler.userFormatStringDecimal(Double.valueOf(""+data.get("JMLHTARIKJBB")))%></td>
                        <td><%=FRMHandler.userFormatStringDecimal(saldo)%></td>
                    </tr>
                    <%
                        totalSaldo += saldo;
                        totalTarik += Double.valueOf(""+data.get("JMLHTARIKJBB"));
                        totalSetor += Double.valueOf(""+setor);
                        
                        dataObj.put(""+Header[0],""+no);
                        dataObj.put(""+Header[1],""+data.get("NPWPD"));
                        dataObj.put(""+Header[2],""+data.get("NOPAJAK"));
                        dataObj.put(""+Header[3],""+data.get("NAMAUSAHA"));
                        dataObj.put(""+Header[4],""+data.get("KETETAPANNAME"));
                        dataObj.put(""+Header[5],""+data.get("ALAMATUSAHA"));
                        dataObj.put(""+Header[6],""+data.get("REKLMAEISI"));
                        dataObj.put(""+Header[7],""+tbLokasiPemasangan(Long.valueOf(data.get("SKPDMAINID"))));
                        dataObj.put(""+Header[8],""+tbKec(Long.valueOf(data.get("SKPDMAINID"))));
                        dataObj.put(""+Header[9],""+tbKel(Long.valueOf(data.get("SKPDMAINID"))));
                        
                        dataObj.put(""+Header[10],""+data.get("KATEGORIREK"));
                        dataObj.put(""+Header[11],""+tbSkpdReklame(Long.valueOf(data.get("SKPDMAINID"))));
                        dataObj.put(""+Header[12],""+awalIjin);
                        dataObj.put(""+Header[13],""+akhirIjin);
                        dataObj.put(""+Header[14],""+data.get("TGLPROSES"));
                        dataObj.put(""+Header[15],""+FRMHandler.userFormatStringDecimal(pajak));
                        dataObj.put(""+Header[16],""+tglSetor);
                        dataObj.put(""+Header[17],""+FRMHandler.userFormatStringDecimal(Double.valueOf(""+setor)));
                        dataObj.put(""+Header[18],""+data.get("TGLTARIKJBB"));
                        dataObj.put(""+Header[19],""+FRMHandler.userFormatStringDecimal(Double.valueOf(""+data.get("JMLHTARIKJBB"))));
                        
                        dataObj.put(""+Header[20],""+FRMHandler.userFormatStringDecimal(saldo));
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
                        <td></td>
                        <td></td>
                        <td><b>TOTAL</b></td>
                        <td><%=FRMHandler.userFormatStringDecimal(Math.round(totalpjk))%></td>
                        <td></td>
                        <td><%=FRMHandler.userFormatStringDecimal(Math.round(totalSetor))%></td>
                        <td></td>
                        <td><%=FRMHandler.userFormatStringDecimal(Math.round(totalTarik))%></td>
                        
                        <td><%=FRMHandler.userFormatStringDecimal(Math.round(totalSaldo))%></td>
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
                        dataObj.put(""+Header[12],"");
                        dataObj.put(""+Header[13],"");
                        dataObj.put(""+Header[14],"TOTAL");
                        dataObj.put(""+Header[15],""+FRMHandler.userFormatStringDecimal(Math.round(totalpjk)));
                        dataObj.put(""+Header[16],"");
                        dataObj.put(""+Header[17],""+FRMHandler.userFormatStringDecimal(Math.round(totalSetor)));
                        dataObj.put(""+Header[18],"");
                        dataObj.put(""+Header[19],""+FRMHandler.userFormatStringDecimal(Math.round(totalTarik)));
                        dataObj.put(""+Header[20],""+FRMHandler.userFormatStringDecimal(Math.round(totalSaldo)));
                        dataArr.put(dataObj);
                    %>
                </table>
            </center>
        </div>
        <br>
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

            if(jenisDokumen.equals("21")){
                titleRepost = "KURANG BAYAR";
            }
            String title = "";
            String firstTitle = "REPORT SUDAH MELAKUKAN PENARIKAN JBB "+titleRepost;
            if(typeSearch.equals("1")){
                title = firstTitle+""+reklameKat+""+status+" HARIAN "+tglawal+" SAMPAI "+tglakhir;
            }else if(typeSearch.equals("2")){
                title = firstTitle+""+reklameKat+""+status+" BULAN "+indoMonth[Integer.valueOf(blnBulan)-1]+" TAHUN "+blnTahun+"";
            }else if(typeSearch.equals("3")){
                title = firstTitle+""+reklameKat+""+status+" TAHUN "+tahun+"";
            }else{
                title = firstTitle+""+reklameKat+""+status+"";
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
