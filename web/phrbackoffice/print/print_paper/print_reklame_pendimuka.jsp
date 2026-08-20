<%@page import="com.dimata.wpupload.entity.namaKabid.PstNamaKabid"%>
<%@page import="com.dimata.wpupload.entity.namaKabid.NamaKabid"%>
<%@page import="com.dimata.wpupload.entity.ketetapan.PstJenisKetetapan"%>
<%@page import="com.dimata.wpupload.entity.reklame.PstReklamepermohonan"%>
<%@page import="java.text.SimpleDateFormat"%>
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
    <%!
        public long countDay(String start,Date end){
           long days = 0;
           SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd");

           try {
               Date dateparse = format.parse(start);
               long diff = end.getTime() - dateparse.getTime();
               days = diff / (24 * 60 * 60 * 1000);
           } catch (Exception e) {
           }
           return days;
       }
    %>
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
        String jthBulan = FRMQueryString.requestString(request,"schJthBulan");
        String jthTahun = FRMQueryString.requestString(request,"schJthTahun");
        String statusTagihan = FRMQueryString.requestString(request,"statusTagihan");
        String noPajak = FRMQueryString.requestString(request,"noPajak");
        Long kategoriRek = FRMQueryString.requestLong(request,FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_ID_KATEGORI]);
        String kecamatan = FRMQueryString.requestString(request,FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_KEC_ID]);
        String kelurahan = FRMQueryString.requestString(request,FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_KEL_ID]);
        String searchTerm = FRMQueryString.requestString(request,"multisearch");

        String typeSearch = FRMQueryString.requestString(request,"typeSearch");

        String whereClause = " 1=1 ";
        if (searchTerm == null){
            whereClause +="";
        }else{
            whereClause +=" AND ("+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_NPWPD]+" like '%"+searchTerm+"%'";
            whereClause +=" or "+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_NOMER_PAJAK]+" like '%"+searchTerm+"%'";
            whereClause +=" or "+PstReklamepermohonan.TBL_REKLAMEPERMOHONAN+"."+PstReklamepermohonan.fieldNames[PstReklamepermohonan.FLD_JENIS_PERMOHONAN]+" like '%"+searchTerm+"%'";
            whereClause +=" or "+PstJenisKetetapan.TBL_JENIS_KETETAPAN+"."+PstJenisKetetapan.fieldNames[PstJenisKetetapan.FLD_JENIS_KETETAPAN_NAME]+" like '%"+searchTerm+"%'";
            whereClause +=" or "+PstNamaBadan.TBL_NAMABADAN+"."+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NAMA_BADAN]+" like '%"+searchTerm+"%'";
            whereClause +=" or "+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_REKLAME_ISI]+" like '%"+searchTerm+"%'";
            whereClause +=" or "+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_TANGGAL_MULAI_IJIN]+" like '%"+searchTerm+"%'";
            whereClause +=" or "+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_TANGGAL_SELESAI_IJIN]+" like '%"+searchTerm+"%'";
            whereClause +=" or `"+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"`.`"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_TGLTRANSAKSI]+"` like '%"+searchTerm+"%'";
            whereClause += ")\n";
        }
        
        if(!tglawal.equals("0") && !tglakhir.equals("0") && typeSearch.equals("1")){
            if(statusTagihan.equals("1")){
                whereClause += " AND `"+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_REG_DATE]+"` BETWEEN '"+tglawal+"' AND '"+tglakhir+" 23:59:59' \n";
            }else if(statusTagihan.equals("2")){
                whereClause += " And `"+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"`.`"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_TGLTRANSAKSI]+"` BETWEEN '"+tglawal+"' AND '"+tglakhir+" 23:59:59' \n"; 
            }else{
                whereClause += " And `"+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_REG_DATE]+"` BETWEEN '"+tglawal+"' AND '"+tglakhir+" 23:59:59' \n"; 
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
                WeCategory += " And (MONTH(`"+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_REG_DATE]+"`) = '"+blnBulan+"'";
                WeCategory += " And YEAR(`"+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_REG_DATE]+"`)='"+blnTahun+"')\n";
            }else if(statusTagihan.equals("2")){
                WeCategory += " And (MONTH(`"+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"`.`"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_TGLTRANSAKSI]+"`) = '"+blnBulan+"'";
                WeCategory += " And YEAR(`"+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"`.`"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_TGLTRANSAKSI]+"`)='"+blnTahun+"')\n";
            }else{
                WeCategory += " And (MONTH(`"+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_REG_DATE]+"`) = '"+blnBulan+"'";
                WeCategory += " And YEAR(`"+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_REG_DATE]+"`)='"+blnTahun+"')\n";
            }
        }
        //pertahun
        if(tahun != "" && typeSearch.equals("3")){
            if(statusTagihan.equals("1")){
                WeCategory += " And YEAR(`"+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_REG_DATE]+"`)='"+tahun+"'\n";
            }else if(statusTagihan.equals("2")){
                WeCategory += " And YEAR(`"+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"`.`"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_TGLTRANSAKSI]+"`)='"+tahun+"'\n";
            }else{
                WeCategory += " And YEAR(`"+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_REG_DATE]+"`)="+tahun+"\n";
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
        //kategori rek
        if(kategoriRek != 0){
            WeCategory += " AND "+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_ID_KATEGORI]+"="+kategoriRek+"\n";
        }
        
        WeCategory += " AND "+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_STATUS]+" != 3 \n";
        
        String wrJthTempo = typeSearch+","+jthBulan+","+jthTahun;
        String ordeBy = " `"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_NOMER_REGISTER]+"` ASC";
        Vector listAlltagihan = new Vector();
        listAlltagihan = PstESPTPD.listTghRekPendimuka2(0, 0, WeCategory, ordeBy,wrJthTempo);
        
        double totalPajak = 0;
        double totalDenda = 0;
        double totalJbb = 0;
        
        int no = 1;
        
        int tahunget = 0;
         if(Integer.parseInt(tahun) != 0){
             tahunget = Integer.parseInt(tahun);
         }else{
             tahun = blnTahun;
         }
        
        String[] Header = {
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
            "UKURAN",
            "AWAL MASSA PAJAK",
            "AKHIR MASSA PAJAK",
            "TANGGAL PROSES",
            "TOTAL PAJAK",
            "PER AKHIR TAHUN "+tahun+"",
            "KESELURUHAN HARI SEWA",
            "JUMLAH HARI SEWA PER TANGGAL",
            
            "NILAI PER HARI SEWA (Rp)",
            "JMLH PENERIMAAN/ PENDAPATAN ( Rp.) PER",
            "BEBAN PENDAPATAN/ PENERIMAAN DIMUKA"
        };
        
        String[] HeaderAs = {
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
            "UKURAN",
            "AWAL MASSA",
            "AKHIR MASSA",
            "TANGGAL PROSES",
            "TOTAL PAJAK",
            "PER AKHIR",
            "KESELURUHAN HARI",
            "JUMLAH HARI",
            
            "NILAI PER",
            "JMLH PENERIMAAN",
            "BEBAN"
        };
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
                        <td><%=Header[0]%></td>
                        <td><%=Header[1]%></td>
                        <td><%=Header[2]%></td>
                        <td><%=Header[3]%></td>
                        <td><%=Header[4]%></td>
                        <td><%=Header[5]%></td>
                        <td><%=Header[6]%></td>
                        <td><%=Header[7]%></td>
                        <td><%=Header[8]%></td>
                        <td><%=Header[9]%></td>

                        
                        <td><%=Header[10]%></td>
                        <td><%=Header[11]%></td>
                        <td><%=Header[12]%></td>
                        <td><%=Header[13]%></td>
                        <td><%=Header[14]%></td>
                        <td><%=Header[15]%></td>
                        <td><%=Header[16]%></td>
                        <td><%=Header[17]%></td>
                        <td><%=Header[18]%></td>
                        <td><%=Header[19]%></td>
                        
                        <td><%=Header[20]%></td>
                        <td><%=Header[21]%></td>
                        <td><%=Header[22]%></td>
                    </tr>
                    <%
                    JSONArray dataArr = new JSONArray();
                    SimpleDateFormat dateformat = new SimpleDateFormat("dd/MM/yyyy");
                    Date lastDayOfMonth = new Date();
                    Formater formater = new Formater();
                    
                    double jmlhPenerimaan = 0;
                    double bebanPendapatan = 0;
                    
                    try {  
                        String lastyear = "01/12/"+tahun;
                        Date jthTempo = dateformat.parse(lastyear);
                        Calendar calendar = Calendar.getInstance();  
                        calendar.setTime(jthTempo);  
                        calendar.add(Calendar.MONTH, 1);  
                        calendar.set(Calendar.DAY_OF_MONTH, 1);  
                        calendar.add(Calendar.DATE, -1);  
                        lastDayOfMonth = calendar.getTime(); 
                    } catch (Exception e) {
                    }
                    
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

//                        HashMap<String,String> getsptpd = new HashMap<String,String>();
//                        if(!rekMainData.get("SKPDKBPARENT").equals("0")){
//                            String wrGetSptpd = " rekmain.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_KODE_SKPD]+"` = "+Long.valueOf(rekMainData.get("SKPDKBPARENT"))+"";
//                            Vector vecGetsptpd = PstESPTPD.getRekMain(0, 0, wrGetSptpd, "", "");
//                            if(vecGetsptpd.size()>0){
//                                for (int z = 0; z < vecGetsptpd.size(); z++) {
//                                    getsptpd = (HashMap) vecGetsptpd.get(z);
//                                }
//                            }
//                            pajak = Double.valueOf(rekMainData.get("PAJAK")) - Double.valueOf(getsptpd.get("PAJAK"));
//                            denda = Double.valueOf(rekMainData.get("DENDA"));
//                        }


                        totalPajak += pajak;
                        totalDenda += denda;
                        totalJbb += jbb;
                        
                        //hitung selisih hari
                        long selisihHari = countDay(""+data.get("MULAI_IJIN"), lastDayOfMonth);
                        int selisihHari1 = 0;
                        if(selisihHari > 0){
                            if(selisihHari > Integer.valueOf(""+data.get("JMLHHARI"))){
                                selisihHari1 = Integer.valueOf(""+data.get("JMLHHARI"));
                            }else{
                                selisihHari1 = Integer.valueOf(""+selisihHari);
                            }
                        }

                        //jumlah hari sewa double
                        double jmlhHariSewa = pajak/Double.valueOf(""+data.get("JMLHHARI"));
                        //jumlah pendapatan
                        double pendapat = jmlhHariSewa*selisihHari1;
                        //bebean pendapatan dimuka
                        double penDimuka = pajak - pendapat;
                    %>
                    
                    <tr>
                        <td><%=no%></td>
                        <td><%=data.get("NPWPD")%></td>
                        <td><%=data.get("NOSKPD")%></td>
                        <td><%=data.get("NOREGISTER")%></td>
                        <td><%=data.get("NAMABADAN")%></td>
                        <td><%=data.get("TYPELAPORANNAMA")%></td>
                        <td><%=data.get("ALAMATUSAHA")%></td>
                        <td><%=entMain.getReklame_isi()%></td>
                        <td><%=tbLokasiPemasangan(Long.valueOf(data.get("REKMAINSKPD")))%></td>
                        <td><%=tbKec(Long.valueOf(data.get("REKMAINSKPD")))%></td>

                        <td><%=tbKel(Long.valueOf(data.get("REKMAINSKPD")))%></td>
                        <td><%=data.get("REKKAT")%></td>
                        <td><%=tbSkpdReklame(Long.valueOf(data.get("REKMAINSKPD")))%></td>
                        <td><%=data.get("MULAI_IJIN")%></td>
                        <td><%=data.get("AKHIR_IJIN")%></td>
                        <td><%=data.get("TGLTRANSAKSI")%></td>
                        <td><%=FRMHandler.FormatRupiah(Math.round(pajak))%></td>
                        <td><%=dateformat.format(lastDayOfMonth)%></td>
                        <td><%=data.get("JMLHHARI")%></td>
                        <td><%=selisihHari1%></td>
                    <%
                        bebanPendapatan += penDimuka;
                        jmlhPenerimaan += pendapat;
                    %>
                        <td><%=formater.formatNumberWithDecimal(jmlhHariSewa)%></td>
                        <td><%=formater.formatNumberWithDecimal(pendapat)%></td>
                        <td><%=formater.formatNumberWithDecimal(penDimuka)%></td> 
<!--                        <td><%//FRMHandler.FormatRupiah(Math.round(pendapat))%></td>
                        <td><%//FRMHandler.FormatRupiah(Math.round(penDimuka))%></td>-->
                    </tr>
                    <%
                        dataObj.put(""+HeaderAs[0],""+no);
                        dataObj.put(""+HeaderAs[1],""+data.get("NPWPD"));
                        dataObj.put(""+HeaderAs[2],""+data.get("NOSKPD"));
                        dataObj.put(""+HeaderAs[3],""+data.get("NOREGISTER"));
                        dataObj.put(""+HeaderAs[4],""+data.get("NAMABADAN"));
                        dataObj.put(""+HeaderAs[5],""+data.get("TYPELAPORANNAMA"));
                        dataObj.put(""+HeaderAs[6],""+data.get("ALAMATUSAHA"));
                        dataObj.put(""+HeaderAs[7],""+entMain.getReklame_isi());
                        dataObj.put(""+HeaderAs[8],""+tbLokasiPemasangan(Long.valueOf(data.get("REKMAINSKPD"))));
                        dataObj.put(""+HeaderAs[9],""+tbKec(Long.valueOf(data.get("REKMAINSKPD"))));
                        
                        dataObj.put(""+HeaderAs[10],""+tbKel(Long.valueOf(data.get("REKMAINSKPD"))));
                        dataObj.put(""+HeaderAs[11],""+data.get("REKKAT"));
                        dataObj.put(""+HeaderAs[12],""+tbSkpdReklame(Long.valueOf(data.get("REKMAINSKPD"))));
                        dataObj.put(""+HeaderAs[13],""+data.get("MULAI_IJIN"));
                        dataObj.put(""+HeaderAs[14],""+data.get("AKHIR_IJIN"));
                        dataObj.put(""+HeaderAs[15],""+data.get("TGLTRANSAKSI"));
                        dataObj.put(""+HeaderAs[16],""+FRMHandler.FormatRupiah(Math.round(pajak)));
                        dataObj.put(""+HeaderAs[17],""+dateformat.format(lastDayOfMonth));
                        dataObj.put(""+HeaderAs[18],""+data.get("JMLHHARI"));
                        dataObj.put(""+HeaderAs[19],""+selisihHari1);
                        
                        //dataObj.put(""+HeaderAs[20],""+FRMHandler.FormatRupiah(Math.round(jmlhHariSewa)));
                        dataObj.put(""+HeaderAs[20],""+formater.formatNumberWithDecimal(jmlhHariSewa));
                        dataObj.put(""+HeaderAs[21],""+formater.formatNumberWithDecimal(pendapat));
                        dataObj.put(""+HeaderAs[22],""+formater.formatNumberWithDecimal(penDimuka));
//                        dataObj.put(""+HeaderAs[21],""+FRMHandler.FormatRupiah(Math.round(pendapat)));
//                        dataObj.put(""+HeaderAs[22],""+FRMHandler.FormatRupiah(Math.round(penDimuka)));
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
                        <td></td>
                        <td><b>TOTAL</b></td>
                        <td><%=FRMHandler.FormatRupiah(Math.round(totalPajak))%></td>
                        <td></td>
                        <td></td>
                        <td></td>
                        
                        <td></td>
                        <td><%=FRMHandler.FormatRupiah(Math.round(jmlhPenerimaan))%></td>
                        <td><%=FRMHandler.FormatRupiah(Math.round(bebanPendapatan))%></td>
                    </tr>
                    <%
                        JSONObject dataObj = new JSONObject();
                        dataObj.put(""+HeaderAs[0],"");
                        dataObj.put(""+HeaderAs[1],"");
                        dataObj.put(""+HeaderAs[2],"");
                        dataObj.put(""+HeaderAs[3],"");
                        dataObj.put(""+HeaderAs[4],"");
                        dataObj.put(""+HeaderAs[5],"");
                        dataObj.put(""+HeaderAs[6],"");
                        dataObj.put(""+HeaderAs[7],"");
                        dataObj.put(""+HeaderAs[8],"");
                        dataObj.put(""+HeaderAs[9],"");
                        
                        dataObj.put(""+HeaderAs[10],"");
                        dataObj.put(""+HeaderAs[11],"");
                        dataObj.put(""+HeaderAs[12],"");
                        dataObj.put(""+HeaderAs[13],"");
                        dataObj.put(""+HeaderAs[14],"");
                        dataObj.put(""+HeaderAs[15],"TOTAL");
                        dataObj.put(""+HeaderAs[16],""+FRMHandler.FormatRupiah(Math.round(totalPajak)));
                        dataObj.put(""+HeaderAs[17],"");
                        dataObj.put(""+HeaderAs[18],"");
                        dataObj.put(""+HeaderAs[19],"");
                        
                        dataObj.put(""+HeaderAs[20],"");
                        dataObj.put(""+HeaderAs[21],""+FRMHandler.FormatRupiah(Math.round(jmlhPenerimaan)));
                        dataObj.put(""+HeaderAs[22],""+FRMHandler.FormatRupiah(Math.round(bebanPendapatan)));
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
            header.push({field:'<%=HeaderAs[i]%>',displayName:'<%=Header[i]%>'});
        <%            
            }
        %>
            
        <%if(typeSearch.equals("1")){%>
            var header2 = "REPORT PENDAPATAN DITERIMA DIMUKA PAJAK REKLAME HARI <%=tglawal%> S/D <%=tglakhir%>";
        <%}else if(typeSearch.equals("2")){%>
            var header2 = "REPORT PENDAPATAN DITERIMA DIMUKA PAJAK REKLAME BULAN <%=indoMonth[Integer.valueOf(blnBulan)-1]%> TAHUN <%=blnTahun%>";
        <%}else if(typeSearch.equals("3")){%>
            var header2 = "REPORT PENDAPATAN DITERIMA DIMUKA PAJAK REKLAME TAHUN <%=tahun%>";
        <%}%>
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
                gridStyle: 'border: 1px solid #000;font-size:10px;line-height: 11px;',
                header: '<center><div><%=AppSetting.NAMA_KABUPATEN%></div><div>'+header2+'</div></center>'
            });
        });
        $(".btnclose").click(function (){
            window.close();
        });
    </script> 
</html>
