
<%@page import="com.dimata.wpupload.entity.esptpd.PstESPTPD"%>
<%@page import="com.dimata.wpupload.entity.esptpd.ESPTPD"%>
<%@page import="com.dimata.iklan.entity.jenis_rek.PstRekJenis"%>
<%@page import="java.util.HashMap"%>
<%@page import="com.dimata.wpupload.entity.esptpd.PstReklameSkpdDetail"%>
<%@page import="java.text.DecimalFormat"%>
<%@page import="com.dimata.common.entity.location.Kabupaten"%>
<%@page import="com.dimata.common.entity.location.PstKabupaten"%>
<%@page import="com.dimata.wpupload.entity.wpnamabadan.NamaBadan"%>
<%@page import="com.dimata.wpupload.entity.wpnamabadan.PstNamaBadan"%>
<%@page import="java.util.Calendar"%>
<%@page import="com.dimata.common.entity.system.PstSystemProperty"%>
<%@page import="com.dimata.wpupload.entity.esptpd.ReklameSkpdMain"%>
<%@page import="com.dimata.wpupload.entity.esptpd.PstReklameSkpdMain"%>
<%@page import="com.dimata.harisma.entity.masterdata.DocMasterTemplate"%>
<%@page import="com.dimata.harisma.entity.masterdata.PstDocMasterTemplate"%>
<%@page import="java.util.Vector"%>
<%@page import="java.util.Vector"%>
<%@page import="com.dimata.qdep.form.FRMQueryString"%>
<%@include file="../../main/javainit-wp.jsp" %>
<%
    String formatNomer = PstSystemProperty.getValueByName("FORMAT_NO_REKLAME_NOTIF");
    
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
        
    String param = FRMQueryString.requestString(request, "param");
    String noNotif = FRMQueryString.requestString(request, "noNotif");
    String[] paramSplit = param.split(",");
    
    //date now
    Calendar cal = Calendar.getInstance();
    int currentDate = cal.get(Calendar.DATE);
    int currentmonth =  cal.get(Calendar.MONTH);
    int currentYear =  cal.get(Calendar.YEAR);//Calendar.getInstance().get(Calendar.YEAR);
    int nowYear = currentYear;
    int nowMonth = currentmonth+1;
    int nowDate = currentDate;
    String dateNow = nowDate+" - "+nowMonth+" - "+nowYear;
   
    //get laporan skpd reklame
    String wrGetLaporan = " "+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_KODE_SKPD]+"="+paramSplit[0];
    Vector getLaporan = PstReklameSkpdMain.list(0, 0, wrGetLaporan, "");
    ReklameSkpdMain entReklameSkpdMain = new ReklameSkpdMain();
    if(getLaporan.size()>0){
        entReklameSkpdMain = (ReklameSkpdMain) getLaporan.get(0);
    }
    //nomer dokumen
    String nomerDoc = "";
    nomerDoc = formatNomer;
    nomerDoc = nomerDoc.replace("${NOREG}", noNotif);//""+entReklameSkpdMain.getNomer_register());
    //tanggal akhir ijin
    String expiredDate = ""+entReklameSkpdMain.getTanggal_selesai_ijin();
    String[] expiredDateSplit = expiredDate.split("-");
    String finalExpiredDate = expiredDateSplit[2]+" - "+expiredDateSplit[1]+" - "+expiredDateSplit[0];
    
    //get pemilik
    String getNamaPemilik = ""+PstNamaBadan.fieldNames[PstNamaBadan.FLD_BADAN_ID]+"="+entReklameSkpdMain.getBadan_id();
    Vector getPemilik = PstNamaBadan.list(0, 0, getNamaPemilik, "");
    NamaBadan entBadan = new NamaBadan();
    if(getPemilik.size()>0){
        entBadan = (NamaBadan) getPemilik.get(0);
    }
    
    //get kabupaten
    Kabupaten entKabupaten = PstKabupaten.fetchExc(Long.valueOf(entBadan.getNbKabupaten()));
%>
<%!
    //for skpd reklame tbale rincian
    public String tbSkpdReklame(long oidMain,ReklameSkpdMain entReklameSkpdMain){
        String dataTb = "";
        try {
            String pattern = "###,###.###";
            DecimalFormat rupiah = new DecimalFormat(pattern);
            String wrGetJenisReklame = PstReklameSkpdDetail.fieldNames[PstReklameSkpdDetail.FLD_SKPD_MAIN_ID]+"="+oidMain+"";
            Vector getJenisReklame = PstReklameSkpdDetail.listJoinReklameJenis(0, 0, wrGetJenisReklame, "");
            if(getJenisReklame.size()>0){
                dataTb +="<table border='0' style='margin-left: 18%'>";
                String  ukuran = "";
                String jnsRek = "";
                for (int i = 0; i < getJenisReklame.size(); i++) {
                    HashMap dataReklame = (HashMap) getJenisReklame.get(i);
                    ukuran += dataReklame.get(PstReklameSkpdDetail.fieldNames[PstReklameSkpdDetail.FLD_PANJANG])+" x "
                       + ""+dataReklame.get(PstReklameSkpdDetail.fieldNames[PstReklameSkpdDetail.FLD_LEBAR])+"m x "
                       + ""+dataReklame.get(PstReklameSkpdDetail.fieldNames[PstReklameSkpdDetail.FLD_SISI])+" x "
                       + ""+dataReklame.get(PstReklameSkpdDetail.fieldNames[PstReklameSkpdDetail.FLD_JUMLAH])+" x ,";
                    jnsRek += dataReklame.get(PstRekJenis.fieldNames[PstRekJenis.FLD_NAMA_REK_JENIS]) +",";
                }
                dataTb +="<tr>"
                            +"<td>Jenis</td>"
                            +"<td>:</td>"
                            +"<td>"+jnsRek+"</td>"
                     + "</tr>";
                dataTb +="<tr>"
                            +"<td>Ukuran</td>"
                            +"<td>:</td>"
                            +"<td>"+ukuran+"</td>"
                     + "</tr>";
                dataTb +="<tr>"
                            +"<td>Bunyi</td>"
                            +"<td>:</td>"
                            +"<td>"+entReklameSkpdMain.getReklame_isi()+"</td>"
                     + "</tr>";
                dataTb +="<tr>"
                            +"<td>Lokasi</td>"
                            +"<td>:</td>"
                            +"<td>"+entReklameSkpdMain.getLokasi()+"</td>"
                     + "</tr>";
                String wrGetPajak = ""+PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_ID_ESPTPD]+" = "+entReklameSkpdMain.getKode_skpd();
                Vector data = PstESPTPD.list(0, 0, wrGetPajak, "");
                ESPTPD entEsptpd =  new ESPTPD();
                if(data.size()>0){
                    entEsptpd = (ESPTPD) data.get(0);
                }
                dataTb +="<tr>"
                            +"<td>Nilai Pajak</td>"
                            +"<td>:</td>"
                            +"<td>Rp."+rupiah.format(Double.valueOf(""+entEsptpd.getEHarusBayar()))+"</td>"
                     + "</tr>";
                dataTb +="<tr>"
                            +"<td colspan='3'><br></td>"
                     + "</tr>";

                dataTb +="</table>";
            }
        } catch (Exception e) {
            dataTb = e.getMessage();
        }
    return dataTb;
    }
%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
    <title>Report SPT 1</title>
    <link href="../../styles/wpupload/css/bootstrap.min.css" rel="stylesheet">
    <link href="../../styles/wpupload/css/bootstrap-responsive.min.css" rel="stylesheet">
    <link href="../../styles/wpupload/css/font-google.css" rel="stylesheet">
    <link href="../../styles/wpupload/css/font-awesome.css" rel="stylesheet">
    <link href="../../styles/wpupload/css/style.css" rel="stylesheet">
    <script type="text/javascript" src="../../styles/jquery.js"></script> 
    <script type="text/javascript" src="../../styles/jQuery.print.js"></script> 
    <script src="https://cdnjs.cloudflare.com/ajax/libs/jspdf/0.9.0rc1/jspdf.min.js"></script>
    <script src="https://cdnjs.cloudflare.com/ajax/libs/html2canvas/0.4.1/html2canvas.min.js"></script>
        
    <style>
        @media print{
            .btnprint {display:none;}
            .btnprintpdf {display:none;}
        }
    </style>
</head>
    <body class="tablereport" id="tablereport" style="background-color: #fff">
        <div id="contenHide" style="float: left;width: 92%;">
            <button style="float: right" class="btn btn-danger btnprintpdf" type="button">Cetak PDF</button>
            <button style="float: right;margin-right: 5px" class="btn btn-success btnprint" type="button">Cetak</button>
        </div>
        <div class="container" style="margin-left: 3%;background-color: #fff;float: left;" >
            <div class="row" style="background-color: #fff">
                    <!--set to doc-->
                    <%
                        String Document = "";
                        String wrGetReport = ""+PstDocMasterTemplate.fieldNames[PstDocMasterTemplate.FLD_DOC_MASTER_ID]+"="+paramSplit[1];
                        Vector getDoc = PstDocMasterTemplate.list(0, 0, wrGetReport, "");
                        if (getDoc.size()>0) {
                            DocMasterTemplate entDocMasterTemplate = (DocMasterTemplate) getDoc.get(0);
                            Document += entDocMasterTemplate.getText_template();
                        }
                        
                        //replace to documnet  
                        Document = Document.replace("${NOMER-DOC}",""+nomerDoc); 
                        Document = Document.replace("${DATE-NOW}",""+dateNow); 
                        Document = Document.replace("${NOMER-KETETAPAN}",""+entReklameSkpdMain.getNomer_pajak()); 
                        Document = Document.replace("${JATUH-TEMPO}",""+finalExpiredDate); 
                        Document = Document.replace("${NAMA-PEMILIK}",""+entBadan.getNbNama()); 
                        Document = Document.replace("${ALAMAT-PEMILIK}",""+entBadan.getNbAlamat());
                        Document = Document.replace("${KOTA}",""+entKabupaten.getNmKabupaten());
                        Document = Document.replace("${DATA-REKLAME}",""+tbSkpdReklame(entReklameSkpdMain.getOID(),entReklameSkpdMain));
                    %>
                    
                    <%if(!paramSplit[1].equals("0")){%> 
                        <%=Document%> 
                    <%}else {//if(compareEsptpd.getTypeLaporan() == 0){ %>    
                        <center>Laporan Tidak Di Temukan</center>
                    <%}%>
        </div>
    </div>
    </body>
     <script>
        $(document).ready(function(){
            $('.btnprint').click(function(){
                 //$('.tablereport').show().printElement();
                 window.print();
             });
            var specialElementHandlers = {
                    '#editor': function (element, renderer) {
                    return true;
                }
            };
            $('.btnprintpdf').click(function(){
                $("#contenHide").hide();
                var w = document.getElementById("tablereport").offsetWidth;
                var h = document.getElementById("tablereport").offsetWidth;
                html2canvas($('#tablereport'), {
                  dpi: 800, // Set to 300 DPI
                  scale: 3, // Adjusts your resolution
                  onrendered: function(canvas) {
                    var img = canvas.toDataURL("image/jpeg", 1);
                    var doc = new jsPDF('p', 'mm');
                    doc.addImage(img, 'JPEG', 0, 0, -120, 0);
                    doc.save('PEMBERITAUAN-<%=entReklameSkpdMain.getNomer_pajak()%>.pdf');
                  }
                });
                $("#contenHide").show(20);
             });
        });
        </script> 
        <!--<button style="float: right" class="btn btn-success btnprint" type="button">Cetak</button>-->
</html>
