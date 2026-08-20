<%@page import="com.dimata.wpupload.form.esptpd.FrmReklame_jbb"%>
<%@page import="com.dimata.wpupload.form.esptpd.FrmReklameSkpdMain"%>
<%@page import="com.dimata.common.entity.system.PstSystemProperty"%>
<%@page import="com.dimata.wpupload.entity.esptpd.PstESPTPD"%>
<%@page import="com.dimata.dtaxintegration.form.payment.FrmPaymentPhr"%>
<%@page import="com.dimata.wponline.form.abt.FrmABTJenis"%>
<%@page import="com.dimata.wpupload.entity.wpnamabadan.Subjenisusaha"%>
<%@page import="com.dimata.wpupload.entity.wpnamabadan.PstSubjenisusaha"%>
<%@page import="com.dimata.saras.entity.admin.AppObjInfo"%>
<%@page import="com.dimata.gui.jsp.ControlCombo"%>
<%@page import="java.text.SimpleDateFormat"%>
<%@page import="com.dimata.webclient.AppSetting"%>
<%@page import="com.dimata.qdep.form.FRMQueryString"%>
<%@page import="com.dimata.util.Command"%>
<%@page import="com.dimata.wpupload.form.wpnamabadan.FrmNamaBadan"%>
<%@page import="com.dimata.wpupload.form.esptpd.FrmESPTPD"%>
<%@page import="com.dimata.wpupload.entity.wpuser.PstAppUserWP"%>
<%@page import="java.util.Date"%>
<%@page import="java.util.Calendar"%>
<%@page import="com.dimata.gui.jsp.ControlList"%>
<%@page import="java.util.Vector"%>

<%@page import="com.dimata.saras.entity.admin.PstAppUser"%>

<%@ include file = "../main/javainit.jsp" %>
<%@ include file = "../main/checkuser.jsp" %>
<%@include file="menu/menuactive.jsp" %>
<%
    pembayaran = "active";
    pembayaranChild = "show";
%>
<!DOCTYPE html>
<html lang="en">
    <head>
        <meta charset="utf-8" />
        <meta http-equiv="X-UA-Compatible" content="IE=edge" />
        <meta name="viewport" content="width=device-width, initial-scale=1, shrink-to-fit=no" />
        <meta name="description" content="" />
        <meta name="author" content="" />
        <title>Dashboard - SB Admin</title>
        <link href="<%=approot%>/imgcompany/tabanan.png" rel="shortcut icon" />
        <link href="css/styles.css" rel="stylesheet" />
        <link href="css/dashboard/dataTables.bootstrap4.min.css" rel="stylesheet" crossorigin="anonymous" />
        <style type="text/css">
            #dataList li{
                background-color: #cccccc;
                height: 30px;
                line-height: 30px;
            }
            #dataList li button{
                width: 100%;
                background-color: transparent;
                border: none;
            }
            #dataList li:hover{
                background-color: #ffffff;
            }
        </style>
    </head>
    <%
        String submitrespon = FRMQueryString.requestString(request, "submitrespon");    
        String masaPajakRespon = FRMQueryString.requestString(request, "masapajaklapor");
        String tahunPajakRespon = FRMQueryString.requestString(request, "tahunpajaklapor");
        String npwpdRespon = FRMQueryString.requestString(request, "npwpdpajaklapor");
        String messageStringRespon = FRMQueryString.requestString(request, "messageStringRespon");
        boolean submitResponUpload=false;
        if(submitrespon.equals("ok")){
            submitResponUpload=true;
        }

        String data = "0";
        Vector subjns_key = new Vector(1,1);
        Vector subjns_val = new Vector(1,1);
        Vector listsubjenis2 = PstSubjenisusaha.list(0, 0,"", "");
        subjns_key.add("");
        subjns_val.add("-- Pilih --");
        for (int i = 0; i<listsubjenis2.size();i++){
            Subjenisusaha subenisUsaha2 = (Subjenisusaha)listsubjenis2.get(i);
            subjns_key.add(""+subenisUsaha2.getNomor());
            subjns_val.add(""+subenisUsaha2.getNama());
        }
        
        Calendar cal = Calendar.getInstance();
        cal.setTime(new Date());
        int month = cal.get(Calendar.MONTH);
        String monthDisplay = "";
        int currentYear =  cal.get(Calendar.YEAR);//Calendar.getInstance().get(Calendar.YEAR);
        int nowYear = currentYear;
        int nowMonth = month+1;
        int nowDate = cal.get(Calendar.DATE);
        if(nowMonth==0){
            monthDisplay=""+12;
            month=12;
            currentYear=currentYear-1;
        }else{
            if(nowMonth<10){
                monthDisplay="0"+nowMonth;
            }else{
                monthDisplay=""+nowMonth;
            }
        }

        Vector month_key = new Vector(1,1);
        Vector month_value = new Vector(1,1);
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
        for(int i=0;i<12;i++){
            int getDisplayKey = i+1;
            if(getDisplayKey<10){
                month_key.add("0"+getDisplayKey);
            }else{
                month_key.add(""+getDisplayKey);
            }
            month_value.add(""+indoMonth[i]);
        }

        Date current = new Date();
        SimpleDateFormat frmt = new SimpleDateFormat("yyyy-MM-dd");

        String date = frmt.format(current);

        int limitYearFind = Integer.valueOf(PstSystemProperty.getValueByName("LIMIT_FIND_BY_YEAR"));
        Vector years_key = new Vector(1,1);
        Vector years_value = new Vector(1,1);
        for(int i=currentYear-limitYearFind;i<=currentYear;i++){
            years_key.add(""+i);
            years_value.add(""+i);
        }
    %>   
    <body class="sb-nav-fixed">
        <nav class="sb-topnav navbar navbar-expand navbar-dark" style="background-color: #00ba8b">
            <%@include file="menu/menutop.jsp" %>
        </nav>
        <div id="layoutSidenav">
            <div id="layoutSidenav_nav">
                <nav class="sb-sidenav accordion sb-sidenav-dark" id="sidenavAccordion">
                    <%@include file="menu/menuleft.jsp" %>
                </nav>
            </div>
            <div id="layoutSidenav_content">
                <main>
                    <div class="container-fluid">
                        <h1 class="mt-2">PEMBAYARAN MANUAL JBB</h1>
                        <div class="card mb-4 mt-4">
                            <div class="card-header">
                                <i class="fas fa-table mr-1"></i>
                                Form Pembayaran Manual Jbb
                            </div>
                            <form id="<%=FrmReklame_jbb.FRM_NAME_REKLAME_JBB%>" name="<%=FrmReklame_jbb.FRM_NAME_REKLAME_JBB%>">
                                <div class="formPembayaranJbb">

                                </div>
                            </form>
                            <center><img style="display: none" id="conLoadingfrm" src="../images/loading01.gif"></center>
                            <div class="card-footer formManualPayFooter float-end">
                                <input type="button" style="float: right;display:none" value="Simpan" id="btnTambahBayar" class="btn btn-success btnTambahBayar">
                            </div>
                        </div>
                    </div>
                </main>
                <footer class="py-4 bg-light mt-auto">
                    <div class="container-fluid">
                        <div class="d-flex align-items-center justify-content-between small">
                            <div class="text-muted">&copy; 2015 DISPENDA.</div>
                            <div>
                                <a href="#">Privacy Policy</a>
                                &middot;
                                <a href="#">Terms &amp; Conditions</a>
                            </div>
                        </div>
                    </div>
                </footer>
            </div>
        </div>
        
        <!-- modal untuk report -->
        <div id="mdlListTagihan"  class="modal fade modal-lg-report modals" tabindex="-1">
            <div class="modal-dialog modal-xl">
                <div class="modal-content">

                    <div class="modal-header">
                        <h4 class="modal-title">List Tagihan</h4>
                        <button type="button" class="close" data-dismiss="modal" aria-hidden="true">&times;</button>
                    </div>
                    <div class="modal-body" >
                        <div class="table-responsive">
                            <table class="table table-bordered" id="tblisttagihan" width="100%" cellspacing="0">
                                <thead>
                                    <tr>
                                        <th>NPWPD</th>
                                        <th>NO TAGIHAN</th>
                                        <th>NO WP</th>
                                        <th>NAMA PEMOHON</th>
                                        <th>JENIS PAJAK</th>
                                        <th>KETETAPAN</th>
                                        <th>MASSA PAJAK</th>
                                        <th>AKSI</th>
                                    </tr>
                                </thead>
                            </table>
                            <center><img style="display: none" id="conLoading" src="../images/loading01.gif"></center>  
                        </div>
                    </div>
                    <div class="modal-footer">
                        <button type="button" data-dismiss="modal" class="btn btn-danger">Tutup</button>
                    </div>
                </div>
            </div>
        </div>
        
        <!--modal loading-->
        <div id="modal-loading" class="modal" style="background-color: transparent;box-shadow: none;border: none;display: none">
            <center>
                <img width="250px" style="margin-top: 18%" src="../images/loading01.gif">
            </center>
        </div>
        
        <script src="js/dashboard/jquery.min.js"></script>
        <script src="js/dashboard/bootstrap.bundle.min.js" crossorigin="anonymous"></script>
        <script src="js/scripts.js"></script>
        <script src="js/dashboard/jquery.dataTables.min.js" crossorigin="anonymous"></script>
        <script src="js/dashboard/dataTables.bootstrap4.min.js" crossorigin="anonymous"></script>
        <script src="assets/demo/datatables-demo.js"></script>
        <script src="js/dashboard/all.min.js" crossorigin="anonymous"></script>
        <script src="../styles/sweetalert.js"></script>
        <script src="../styles/mask.js"></script>
        <script type="text/javascript">
            $(document).ready(function(){
                
                //change jenis pajak
                $("#schJenisPajak").change(function (){
                    var jenisPajak = $(this).val();
                    tampilketetapan(jenisPajak);
                    chgPajak(jenisPajak);
                });

                //change menu search
                viewDropdownStatusReklame();
                $(".searchData").change(function (){
                    tabelListJbb();
                });

                $(".btncari").click(function (){
                    tabelListJbb();
                });

                $("#statusTagihan").change(function (){
                        var select = $(this).val();
                        if(select == "1"){
                            $("#decPerHari").html("( Dicari Dari Tanggal Jatuh Tempo )");
                            $("#decPerBulan").html("( Dicari Dari Bulan Dan Tahun Jatuh Tempo )");
                            $("#decPerTahun").html("( Dicari Dari Tahun Jatuh Tempo )");
                            $("#decJthTempo").html("( Dicari Dari Bulan Jatuh Tempo )");
                        }else if(select == "2"){
                            $("#decPerHari").html("( Dicari Dari Tanggal Bayar )");
                            $("#decPerBulan").html("( Dicari Dari Bulan Dan Tahun Bayar )");
                            $("#decPerTahun").html("( Dicari Dari Tahun Bayar )");
                            $("#decJthTempo").html("( Dicari Dari Bulan Jatuh Tempo )");
                        }else{
                            $("#decPerHari").html("( Dicari Dari Tanggal Pelaporan )");
                            $("#decPerBulan").html("( Dicari Dari Bulan Dan Tahun Pelaporan )");
                            $("#decPerTahun").html("( Dicari Dari Tahun Pelaporan )");
                            $("#decJthTempo").html("( Dicari Dari Bulan Jatuh Tempo )");
                        }
                    });
                
                modalFormBayar();
                function modalFormBayar(){
                    $('#modalTbhBayar').modal({backdrop: 'static', keyboard: false});
                    $("#modalTbhBayar").modal("show");
                    var dataSend = "action=frmCariTagihan&command=<%=Command.LOAD%>";
                    $("#<%= FrmReklame_jbb.FRM_NAME_REKLAME_JBB%> #btnTambahBayar").hide();
                    $.ajax({
                        type        : "POST",
                        url         : "<%= approot %>/jbbAjax?"+dataSend,
                        cache       : false,
                        dataType    : 'json',
                        success     : function(data){
                            $(".formPembayaranJbb").html(""+data.htmldata);
                            findByKodebayar();
                            showMdlTagihan();
                        }
                    });
                }
                
                function showMdlTagihan(){
                    $("#btndetailsearch").click(function (){
                        $("#mdlListTagihan").modal("show");
                        $("#oidTagigan").val("");
                        $("#contentManualPay").html("");
                        tblisttagihan();
                    });
                }

                //========================== function ==============================
                //modal tarik jbb
                function mdlTarikJbb(){
                    $("#tabelListJbb .btnTarikJbb").click(function(){
                        $('#mdlTArikJbb').modal({backdrop: 'static', keyboard: false});  
                        $("#mdlTArikJbb").modal("show");
                        var oidJbb = $(this).val();
                        var dataSend = "command=<%=Command.LOAD%>&action=formTarikJbb&oidJbb="+oidJbb;
                        $.ajax({
                            type        : "POST",
                            url         : "<%= approot %>/jbbAjax?"+dataSend,
                            cache	: false,
                            dataType    : 'json',
                            success     : function(data){
                                $("#mdlTArikJbb .formTarikJbb").html(""+data.htmldata);
                                addRealInput("#<%=FrmReklame_jbb.fieldNames[FrmReklame_jbb.FRM_FIELD_JBB_TARIK]%>_VIEW","#<%=FrmReklame_jbb.fieldNames[FrmReklame_jbb.FRM_FIELD_JBB_TARIK]%>");
                            }
                        });
                    });
                }
                //show jenis pajak
                jenisPajak();
                function jenisPajak(){
                    $.ajax({
                        type	    : "POST",
                        url	    : "<%= approot %>/PelaporanPajakHandler?command=9832",
                        cache	    : false,
                        dataType    : 'json',
                        success     : function(data){
                            var ketetapan = data.aaData;
                            var datas = ketetapan.toString();
                            var dataketetapan = datas.replace(/,/g, '');
                            $("#schJenisPajak").html("<option value=''>--select--</option>"+dataketetapan);
                        }
                    });
                }

                //Jenis Dokumen
                function tampilketetapan(oidJenisPajak){
                    $.ajax({
                        type	    : "POST",
                        url	    : "<%= approot %>/PelaporanPajakHandler?command=1223&level=4&pajak="+oidJenisPajak,
                        cache	    : false,
                        dataType    : 'json',
                        success     : function(data){
                            var ketetapan = data.aaData;
                            var datas = ketetapan.toString();
                            var dataketetapan = datas.replace(/,/g, '');
                            $("#schDocType").html("<option value=''>--select--</option>"+dataketetapan);
                        }
                    });
                }

                //Status Reklame
                function viewDropdownStatusReklame(){
                    $.ajax({
                        type	    : "POST",
                        url	    : "<%= approot %>/ketetapanAjax?command=1000",
                        cache	    : false,
                        dataType: 'json',
                        success    : function(data){
                            var ketetapan = data.aaData;
                            var datas = ketetapan.toString();
                            var dataketetapan = datas.replace(/,/g, '');
                            $("#schStatusRek").html("<option value=''>--select--</option>"+dataketetapan);

                        }
                    });
                }

                //change jenis pajak
                $("#drpdnStatusReklame").show();
                tampilketetapan("<%=AppSetting.TYPE_REPORT_REKLAME %>");
                function chgPajak(jenisPajak){
                    $("#abtDropdown").hide();
                    $("#drpdnStatusReklame").hide();
                    if(jenisPajak == <%=AppSetting.TYPE_REPORT_ABT %>){
                        $("#abtDropdown").show();
                    }else if(jenisPajak == <%=AppSetting.TYPE_REPORT_REKLAME %>){
                        $("#drpdnStatusReklame").show();
                        viewDropdownStatusReklame();
                    }
                    tampilketetapan(jenisPajak);
                    abtJenis(jenisPajak);
                }


                //jenis abt
                function abtJenis(oidJenisPajak){
                    $.ajax({
                        type	    : "POST",
                        url	    : "<%= approot %>/PelaporanPajakHandler?command=<%=Command.ABT_JENIS_D_DOWN%>&abtJenis="+oidJenisPajak,
                        cache	    : false,
                        dataType    : 'json',
                        success    : function(data){
                            var ketetapan = data.aaData;
                            var datas = ketetapan.toString();
                            var dataketetapan = datas.replace(/,/g, '');
                            $("#schAbtJenis").html("<option value=''>--select--</option>"+dataketetapan);
                        }
                    });
                }

                //jenis pembayaran
                tampilJenisPembayaran();
                function tampilJenisPembayaran(){
                    $.ajax({
                        type	    : "POST",
                        url	    : "<%= approot %>/sudahBayarAjax?command=<%=Command.SHOW_DROP_DOWN%>&dwType=<%=Command.DW_TYPE_BAYAR %>",
                        cache	    : false,
                        success    : function(data){
                            $("#schJenisPembayaraan").html(""+data);
                        }
                    });
                }

                function printSptLampiran(){
                    $('.printLaporan').click(function(){
                        var masaPajak = $(this).data("masaPajak").toString();   
                        var npwpd = $(this).data("npwpd");
                        var tahunPajak = $(this).data("tahunPajak").toString();
                        var lampiran = $(this).data("lampiran").toString();
                        var id_badan = $(this).val();
                        var kategori = $(this).data("kategori").toString();

                        var parameter = npwpd + ' ' + masaPajak + ' ' + tahunPajak + ' ' + lampiran + ' ' + id_badan + ' <%=AppSetting.PRINT_SSPD%> 0';
                        $('#map').toggle();
                        $('#reportSPT').on('show', function () {

                            /*$('.modal-lg-report').css('max-width','1366px');
                            $('.modal-lg-report').css('width','98%');
                            $('.modals').css('left','21.5%');*/
                            $('#map').toggle();
                            $('#reportSPT').css('top','40%');
        //                    $('#reportSPT').css('width','99%');
                            $('#reportSPT').css('left','20%');
                            $('iframe').attr({"src":'<%= approot %>/phrbackoffice/autoprint.jsp?param='+parameter+''});//wp-rpt-spt22.jsp?param='+parameter+''});

                        });
                        $('#reportSPT').modal({show:true});
                        $('#map').toggle();
                    });
                }

                //format rupiah
                function addRealInput(elementview,element){
                    $(elementview).keyup(function (){
                        var number = $(elementview).val().replace(/,/g, '');
                        var data = "&action=formatRupiah&jumlahTarik="+number;
                        $.ajax({
                            type	: "POST",
                            url         : "<%= approot %>/jbbAjax?command=<%=Command.LOAD%>"+data,
                            cache	: false,
                            dataType    : 'json',
                            success     : function(data){
                                $(element).val(number);
                                $(elementview).val(data.htmldata);
                            }
                        });
                    });
                }
                //cari tagihan keyup #resultPayment 
                function findByKodebayar(){
                    $(".searchPayment").keyup(function (){
                        var dataTagigan = $("#searchPayment").val();
                        $("#oidTagigan").val("");
                        $("#contentManualPay").html("");
                        var data = "action=findTagihanJbb&command=<%=Command.LOAD%>&dataPayment="+dataTagigan;
                        $.ajax({
                            type        : "POST",
                            url         : "<%= approot %>/jbbAjax?"+data,
                            cache	: false,
                            dataType    : 'json',
                            success     : function(data){
                                $("#dataList").html(""+data.htmldata);
                                autoComplete();
                                $(".btnTambahBayar").hide();
                            }
                        });
                    });
                }
                //klik auto complete
                function autoComplete(){
                    $(".getDataPaymnet").click(function (){
                       $("#dataList").html("");
                       $("#conLoadingfrm").show();
                       var oidPayment = $(this).val();
                       var oidPaymentNpwpd = $(this).data("npwpd");
                       var tahun = $(this).data("tahun");
                       var massa = $(this).data("masa");

                       var displayMasa = "";
                       if(massa >= 10){
                           displayMasa = massa;
                       }else{
                           displayMasa = "0"+massa;
                       }
                       $(".formPembayaranJbb #oidTagigan").val(oidPayment);
                       $(".formPembayaranJbb #searchPayment").val(oidPaymentNpwpd);
                       $(".formPembayaranJbb #<%=FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_TAHUN_PAJAK]%>").val(tahun);
                       $(".formPembayaranJbb #<%=FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_MASA_PAJAK]%>").val(displayMasa);
                       findTagihanJbb();
                    });
                }

                //paymnet manual
                manualPayment();
                function manualPayment(){
                    $(".formManualPayFooter #btnTambahBayar").click(function (){
                        var tagihan = parseInt($("#tagihan").val().replace(/,/g, ''));
                        var tagiganReal = parseInt($("#tagihanHide").val().replace(/,/g, ''));
                        var typeBayar = $("#typeBayar").val();
                        var oidTagigan = $("#oidTagigan").val();
                        var transaksiDate = $("#tamggalBayar").val();
                        var jenisPajak = $(this).data("jenis");
                        if(tagihan == tagiganReal){
                            swal({
                            title: "Pemberitahuan",
                            text: "Apakah Anda Ingin Menambah Tagihan Ini Di Bank ?",
                            icon: "info",
                            buttons: true,
                            dangerMode: true,
                            }).then((willSave) => {
                                if (willSave){
                                    $("#modal-loading").modal("show");
                                    $.ajax({
                                        type	: "POST",
                                        url         : "<%= approot %>/sudahBayarAjax?command=<%=Command.SAVE %>&typeSave=<%=Command.ADD_PAYMENT%>",
                                        data        : {
                                                        "typeBayar"         : typeBayar,
                                                        "tagihan"           : tagihan,
                                                        "noTagihan"         : oidTagigan,
                                                        "tanggalTransaksi"  : transaksiDate,
                                                        "jenisPajak"        : jenisPajak
                                                      },
                                        cache       : false,
                                        dataType    : 'json',
                                        success     : function(data){
                                            if(data.status == 0){
                                                $("#contentManualPay").html("");
                                                $("#btnTambahBayar").hide();
                                                swal({
                                                    icon: "success",
                                                    text: ""+data.respon,
                                                  });
                                                $("#modalTbhBayar").modal("hide");
                                                $("#searchPayment").val("");
                                                $("#modal-loading").modal("hide");
                                            }else{
                                                swal({
                                                    icon: "error",
                                                    text: ""+data.respon,
                                                  });
                                            }
                                        },error : function(data){
                                        }
                                        }).done(function(){
                                            
                                        });
                                }else{
                                    swal({icon: "info",text: "Batal Menambah Pembayaran"});
                                }
                            });
                        }else{
                            swal({
                                icon: "info",
                                text: "Jumlah Tagihan Belum Sama",
                            });
                        }
                    });
                }
                
                //tablee
                function tblisttagihan(){
                    var dataSearch = $("#FRM_SEARCH").serialize();
                    $('#tblisttagihan').dataTable({
                        "destroy"           : true,
                        "bJQueryUI"         : true,
                        "sPaginationType"   : "full_numbers",
                        "iDisplayLength"    : 10,
                        "bProcessing"       : false,
                        "bServerSide"       : true,

                        "sAjaxSource"       : "<%= approot%>/jbbAjax?command=<%= Command.LOAD%>&table=4&user=<%=userId%>&"+dataSearch,
                        "aoColumns"         :   
                                            [
                                                {"sWidth" : "1%","bSearchable" : true, "bVisible" : true, "asSorting" : [ "desc" ] },
                                                {"sWidth" : "1%","bSortable" : true },//1
                                                {"sWidth" : "1%","bSortable" : true },//1
                                                {"sWidth" : "5%","bSortable" : true },//2
                                                {"sWidth" : "1%","bSortable" : true },//1
                                                {"sWidth" : "1%","bSortable" : true },//2
                                                {"sWidth" : "1%","bSortable" : true },//3
                                                {"sWidth" : "1%","bSortable" : false }//4
                                            ],
                        "initComplete": function(settings, json) {
                        },
                        "fnDrawCallback": function( oSettings ) {
                            checked();
                        }
                    });
                    $('#tblisttagihan').on( 'processing.dt', function ( e, settings, processing ) {
                        if(processing){
                            $('#tblisttagihan').hide();
                            $('#mdlListTagihan #conLoading').show();
                        }else{
                            $('#tblisttagihan').show();
                            $('#mdlListTagihan #conLoading').hide();
                        }
                    }).dataTable();
                }
                
                function checked(){
                    $(".btnCheck").click(function (){
                        $("#dataList").html("");
                        var oidPayment = $(this).val();
                        var oidPaymentNpwpd = $(this).data("npwpd");
                        var tahun = ""+$(this).data("tahun");
                        var massa = ""+$(this).data("masa");
                        var displayMasa = "";
                        if(parseInt(massa) >9){
                            displayMasa = massa;
                        }else{
                            displayMasa = "0"+massa;
                        }
                        $("#oidTagigan").val(oidPayment);
                        $("#searchPayment").val(oidPaymentNpwpd);
                        $("#<%=FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_TAHUN_PAJAK]%>").val(tahun);
                        $("#<%=FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_MASA_PAJAK]%>").val(""+displayMasa);
                        findTagihanJbb();
                        manualPayment();
                        $("#mdlListTagihan").modal("hide");
                    });
                }
                
                //btn cari tagihan  
                function findTagihanJbb(){
                    $("#contentManualPay").html("<center>Mohon Tunggu.....</center>");
                    var data = "action=formmanualpayment&command=<%=Command.LOAD%>";
                    $.ajax({
                        type	    : "POST",
                        url         : "<%= approot %>/jbbAjax?"+data,
                        data        : $("#<%= FrmReklame_jbb.FRM_NAME_REKLAME_JBB%>").serialize(),
                        cache	    : false,
                        dataType    : 'json',
                        success     : function(data){
                            $("#contentManualPay").html(""+data.htmldata);
                            addRealInput("#<%= FrmReklame_jbb.FRM_NAME_REKLAME_JBB%> #tagihan","#<%= FrmReklame_jbb.FRM_NAME_REKLAME_JBB%> #tagihanHide");
                            if(data.staus == '0'){
                                $("#<%= FrmReklame_jbb.FRM_NAME_REKLAME_JBB%> #btnTambahBayar").show();
                            }
                            $(".btnTambahBayar").show();
                            $("#conLoadingfrm").hide();
                        }
                    });
                }
        
                //untuk search kelurahan /desa
                changeKecamatan();
                prosesChangeKec();
                function changeKecamatan(){
                    $("#FRM_SEARCH #<%=FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_KEC_ID]%>").change(function (){
                        prosesChangeKec();
                    });
                }
                function prosesChangeKec(){
                    var idKecamatan = $("#FRM_SEARCH #<%=FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_KEC_ID]%>").val();
                    $.ajax({
                        type        : "POST",
                        url         : "<%= approot %>/PelaporanPajakReklame?command=1353&kdKecamatan="+idKecamatan,
                        cache       : false,
                        dataType: 'json',
                        success    : function(data){
                            $("#FRM_SEARCH #<%=FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_KEL_ID]%>").html(""+data.dataHtml);
                        }
                    });
                }
            });

            function cmdPrintPdf(){
                var dataSearch = $("#FRM_SEARCH").serialize();
                var myWindow = window.open("<%=approot%>/servlet/com.dimata.wpupload.print.report_jbb_pdf_tagihan?"+dataSearch,"",'scrollbars=yes,status=yes,width=750,height=600,resizable=yes');
                if (window.focus) 
                 {
                   myWindow.focus();
                 }
            }
            function cmdPrintExcel(){
                var dataSearch = $("#FRM_SEARCH").serialize();
                var myWindow = window.open("print/report_jbb_pdf_excel.jsp?"+dataSearch,"",'scrollbars=yes,status=yes,width=750,height=600,resizable=yes');
                if (window.focus) 
                 {
                   myWindow.focus();
                 }
            }
        </script>
    </body>
</html>
