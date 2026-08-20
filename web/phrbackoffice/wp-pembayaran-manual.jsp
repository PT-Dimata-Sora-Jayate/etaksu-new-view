<%@page import="com.dimata.wpupload.ajax.PelaporanPajakHandler"%>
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
        <title>Pembayaran Manual | <%=appName%></title>
        <link href="<%=approot%>/imgcompany/tabanan.png" rel="shortcut icon" />
        <link href="css/styles.css" rel="stylesheet" />
        <link href="css/dashboard/dataTables.bootstrap4.min.css" rel="stylesheet" crossorigin="anonymous" />
        <style type="text/css">
            #dataList li{
                background-color: #fff;
                height: 45px;
                line-height: 40px;
                box-shadow: 1px 10px 12px #888888;
            }
            #dataList li button{
                width: 100%;
                background-color: transparent;
                border: none;
                text-align: left;
            }
            #dataList li:hover{
                background-color: #d4d4d4;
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
                        <h1 class="mt-2">PEMBAYARAN MANUAL</h1>
                        <div class="card mb-4 mt-4">
                            <div class="card-header">
                                <i class="fas fa-table mr-1"></i>
                                Form Pembayaran Manual
                            </div>
                            <div class="formManualPay">
                                
                            </div>
                            <center><img style="display: none" id="conLoadingfrm" src="../images/loading01.gif"></center>
                            <div class="card-footer formManualPayFooter float-end">
                                
                            </div>
                        </div>
                    </div>
                </main>
                <%@include file="../footer.jsp" %>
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
                    <form name="FRM_SEARCH" id="FRM_SEARCH" method="POST">
                        <div class="col-lg-10" id="menuSearch">
                            <div class="row">
                                <div class="col-sm-5">
                                    <div class="input-group mt-4">
                                        <span  class="input-group-text">Jenis Pajak</span >
                                        <select id="schJenisPajak" style="float: left" name="schJenisPajak" class="form-control searchData">
                                        </select>
                                    </div>
                                </div>
                                <div class="col-sm-5 divNoWp" style="display: none">
                                    <div class="input-group mt-4">
                                        <span  class="input-group-text">No. Wajip Pajak</span >
                                        <input type="text" name="noWpData" id="noWpData" class="form-control" autocomplete="off">
                                        <button type="button" id="searchNoWp" class="btn btn-success searchData" >Cari</button>
                                    </div>
                                </div>
                                <div class="col-sm-5 divNoTgh" style="display: none">
                                    <div class="input-group mt-4">
                                        <span  class="input-group-text">No. Tagihan</span >
                                        <input type="text" name="noTagihan" id="noTagihan" class="form-control" autocomplete="off">
                                        <button type="button" id="searchNoTgh" class="btn btn-success searchData" >Cari</button>
                                    </div>
                                </div>
                            </div>
                        </div>
                    </form>
                    <hr>
                    <div class="modal-body" >
                        <div class="table-responsive">
                            <table class="table table-bordered" style="font-size:  14px" id="tblisttagihan" width="100%" cellspacing="0">
                                <thead>
                                    <tr>
                                        <th>NPWPD</th>
                                        <th>NO TAGIHAN</th>
                                        <th>NAMA BADAN</th>
                                        <th>JENIS PAJAK</th>
                                        <th>TIPE LAPORAN</th>
                                        <th>BULAN</th>
                                        <th>TAHUN</th>
                                        <th>JUMLAH PAJAK</th>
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
                
                //modal manual pay
                formBayar();
                function formBayar(){
                    $.ajax({
                        type	    : "POST",
                        url	    : "<%= approot %>/sudahBayarAjax?command=<%=Command.SHOW_MODAL %>&typeModal=1632",
                        cache	    : false,
                        success     : function(data){
                            $(".formManualPay").html(""+data);
                            showMdlTagihan();
                        }
                    });
                }

                //cari tagihan keyup #resultPayment 
                $(".formManualPay").on("keyup",".searchPayment",function (){
                    autoComplete();
                });
                function autoComplete(){
                    var dataTagigan = $("#searchPayment").val();
                    $("#oidTagigan").val("");
                    $("#contentManualPay").html("");
                    var data = "command=1612&dataPayment="+dataTagigan+"&pajak='0'&jnsUserPjk=<%=jnsPjk%>";
                    $.ajax({
                        type	    : "POST",
                        url	    : "<%= approot %>/sudahBayarAjax?"+data+"",
                        cache	    : false,
                        success    : function(data){
                            $("#dataList").html(""+data);
                        }
                    });
                }

                //click result auto complite
                 $(".formManualPay").on("click","#getDataPaymnet",function (){
                    $("#dataList").html("");
                    var oidPayment = $(this).val();
                    var oidPaymentNpwpd = $(this).data("npwpd");
                    var tahun = $(this).data("tahun");
                    var massa = $(this).data("masa");

                    var displayMasa = "";
                    if(massa >=10){
                        displayMasa = massa;
                    }else{
                        displayMasa = "0"+massa;
                    }
                    $("#oidTagigan").val(oidPayment);
                    $("#searchPayment").val(oidPaymentNpwpd);
                    $("#<%=FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_TAHUN_PAJAK]%>_FIND").val(tahun);
                    $("#<%=FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_MASA_PAJAK]%>_FIND").val(""+displayMasa);
                    cariTagihan();
                });

                //btn cari tagihan  
                $(".formManualPay").on("click","#btnCariTagihan",function (){
                    $("#dataList").html("");
                    cariTagihan();
                });
                function cariTagihan(){
                    $('#conLoadingfrm').show();
                    var oidPaymentNpwpd = $("#searchPayment").val();
                    var oidPayment = $("#oidTagigan").val();
                    var tahun = $("#<%=FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_TAHUN_PAJAK]%>_FIND").val();
                    var masa = $("#<%=FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_MASA_PAJAK]%>_FIND").val();
        //            alert(masa +","+tahun);
                    $.ajax({
                        type	    : "POST",
                        url	    : "<%= approot %>/sudahBayarAjax?command=<%=Command.SHOW_MODAL %>&typeModal=<%=Command.MOD_CONTENT_MANUAL_PAY %>&oidPayment="+oidPayment+"&oidPaymentNpwpd="+oidPaymentNpwpd+"&tahun="+tahun+"&masa="+masa+"&btnhide=hide",
                        cache	    : false,
                        dataType    : 'json',
                        success     : function(data){
                            $('#conLoadingfrm').hide();
                            $("#contentManualPay").html(""+data.modal);
                            $(".formManualPayFooter").html(""+data.modalFooter);
                            <% if(userSession.checkPrivG1G2ObjCommand(AppObjInfo.G1_I_TAKSU,AppObjInfo.G2_PAY_MANUAL,AppObjInfo.OBJ_PAY_MANUAL, AppObjInfo.COMMAND_SUBMIT) != true){ %>
                                    $("#btnTambahBayar").hide();
                            <%}%>
                            $(".tamggalBayar").val(""+tmt());
                        }
                    });
                }

                //btn cari tagihan  
                $(".formManualPay").on("click",".btnDelTagihanDiBank",function (){
                    var oidTagihan = $(this).val();
                    var jenisPajak = $(this).data("jenis");
                    var tagihan = parseInt($("#tagihan").val());
                    alert(tagihan);
                    swal({
                        title       : "Pemberitahuan",
                        text        : "Apakah Anda Ingin Menghapus Tagihan Ini Di Bank ?",
                        icon        : "info",
                        buttons     : true,
                        dangerMode  : true,
                    }).then((willSave) => {
                        if (willSave){
                            $("#contentManualPay").html("<center>Mohon Tunggu.....</center>");
                            $.ajax({
                                type	    : "POST",
                                url	    : "<%= approot %>/sudahBayarAjax?command=<%=Command.DELETE %>&typeDel=<%=Command.DELETE_TO_BANK%>&oidTagihan="+oidTagihan+"&jenisPajak="+jenisPajak,
                                cache	    : false,
                                success    : function(data){
                                    if(data=='00'){
                                        swal({
                                            icon: "success",
                                            text: "Berhasil Menghapus Data",
                                          });
                                    }else{
                                        swal({
                                            icon: "error",
                                            text: "Gagal Menghapus Data",
                                          });
                                    }
                                },error : function(data){
                                }
                                }).done(function(){
                                    $("#btnCariTagihan").click();
                                });
                        }else{
                            swal({
                                icon: "info",
                                text: "Batal Menghapus Tagihan",
                              });
                        }
                    });     
                });

                //tagihan keyup 
                $(".formManualPay").on("keyup","#tagihan",function (){
                    var tagigan = parseInt($("#tagihan").val());
                    var tagiganReal = parseInt($("#tagihanHide").val());
                    var balance = tagiganReal;
                    if($("#tagihan").val() != ""){
                        balance = tagiganReal - tagigan;
                    }
                    $("#tagihanNb").val(balance);
                });

                //tambah bayar
                $(".formManualPayFooter").on("click","#btnTambahBayar",function (){
                    tbhBayar();
                });
                $(".formManualPay").on("click","#btnTambahBayar",function (){
                    tbhBayar();
                });
                function tbhBayar(){
                    var tagihan = parseInt($("#tagihan").val());
                    var tagiganReal = parseInt($("#tagihanHide").val());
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
                            $("#modal-loading").modal({backdrop: 'static', keyboard: false});
                            $("#modal-loading").modal("show");
                            $.ajax({
                                type	    : "POST",
                                url	    : "<%= approot %>/sudahBayarAjax?command=<%=Command.SAVE %>&typeSave=<%=Command.ADD_PAYMENT%>",
                                data        : {
                                                "typeBayar" : typeBayar,
                                                "tagihan" : tagihan,
                                                "noTagihan" : oidTagigan,
                                                "tanggalTransaksi" : transaksiDate,
                                                "jenisPajak" : jenisPajak
                                              },
                                cache	    : false,
                                dataType    : 'json',
                                success    : function(data){
                                    if(data.status == 0){
                                        $("#modal-loading").modal("hide");
                                        swal({
                                            icon: "success",
                                            text: ""+data.respon,
                                        });
                                        $(".modalTbhBayar").modal("hide");
                                        $("#dataList").html("");
                                        $(".formManualPayFooter").html("");
                                        formBayar();
                                        $("#btndetailsearch").click();
                                    }else{
                                        swal({
                                            icon: "error",
                                            text: ""+data.respon,
                                          });
                                    }
                                },error : function(data){
                                }
                                }).done(function(){
                                    tbsudahbayarabt();
                                });
                        }else{
                            swal({
                                icon: "info",
                                text: "Batal Menambah Pembayaran",
                              });
                        }
                    });
                    }else{
                        swal({
                            icon: "info",
                            text: "Jumlah Tagihan Belum Sama",
                        });
                    }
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

                function showMdlTagihan(){
                    $("#btndetailsearch").click(function (){
                        $("#mdlListTagihan .divNoWp").hide();
                        $("#mdlListTagihan .divNoTgh").hide();
                        $("#mdlListTagihan #noWpData").val("");
                        $("#mdlListTagihan #noWpTgh").val("");
                        
                        $("#mdlListTagihan").modal("show");
                        $("#oidTagigan").val("");
                        $("#contentManualPay").html("");
                        
                        jenisPajak();
                        tblisttagihan();
                        
                        var tmpNowp = $("#tmpNoPajkfield").val();
                        if(tmpNowp != 0){
                            $("#noWpData").val(tmpNowp);
                            tblisttagihan();
                        }
                    });
                }
                
                //tablee
                function tblisttagihan(){
                    var dataSearch = $("#FRM_SEARCH").serialize()+"&jnsUserPjk=<%=jnsPjk%>";
                    $('#tblisttagihan').dataTable({
                        "destroy"           : true,
                        "bJQueryUI"         : true,
                        "sPaginationType"   : "full_numbers",
                        "iDisplayLength"    : 10,
                        "bProcessing"       : false,
                        "bServerSide"       : true,

                        "sAjaxSource"       : "<%= approot%>/belumBayarAjax?command=<%= Command.LOAD%>&table=6&user=<%=userId%>&"+dataSearch,
                        "aoColumns"         :   
                                            [
                                                {"sWidth" : "1%","bSearchable" : true, "bVisible" : true, "asSorting" : [ "desc" ] },
                                                {"sWidth" : "1%","bSortable" : true },//1
                                                {"sWidth" : "10%","bSortable" : true },//1
                                                {"sWidth" : "1%","bSortable" : true },//2
                                                {"sWidth" : "1%","bSortable" : true },//1
                                                {"sWidth" : "1%","bSortable" : true },//2
                                                {"sWidth" : "2%","bSortable" : true },//3
                                                {"sWidth" : "2%","bSortable" : true },//3
                                                {"sWidth" : "1%","bSortable" : true }//4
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
                        var tmpJnsPjk = $("#schJenisPajak").val();
                        var noPajak = $("#noWpData").val();
                        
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
                        $("#<%=FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_TAHUN_PAJAK]%>_FIND").val(tahun);
                        $("#<%=FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_MASA_PAJAK]%>_FIND").val(""+displayMasa);
                        cariTagihan();
                        $("#mdlListTagihan").modal("hide");
                        
                        $("#tmpJnsPajakfield").val(""+tmpJnsPjk);
                        $("#tmpNoPajkfield").val(""+noPajak);
                    });
                }
                //============================== function ==============================
                //show jenis pajak
                function jenisPajak(){
                    var tmpPjk = $("#tmpJnsPajakfield").val();
                    var data = "tmpJnsPjk="+tmpPjk;
                    
                    if(tmpPjk!=0){
                         loadPjk(tmpPjk);
                    }
                    $.ajax({
                        type        : "POST",
                        url         : "<%= approot %>/PelaporanPajakHandler?command=<%=PelaporanPajakHandler.DROP_DOWN_JNS_PJK%>&usrJnsPjk=<%=jnsPjk%>&"+data,
                        cache       : false,
                        dataType    : 'json',
                        success     : function(data){
                            var ketetapan = data.aaData;
                            var datas = ketetapan.toString();
                            var dataketetapan = datas.replace(/,/g, '');
                            $("#schJenisPajak").html("<option value=''>--select--</option>"+dataketetapan);
                        }
                    });
                }
                
                $("#mdlListTagihan #schJenisPajak").change(function (){
                    tblisttagihan();
                    var jnsPajak = $(this).val();
                    loadPjk(jnsPajak);
                });
                
                function loadPjk(jnsPajak){
                    $("#mdlListTagihan .divNoWp").hide();
                    $("#mdlListTagihan .divNoTgh").hide();
                    if(jnsPajak == '<%=AppSetting.TYPE_REPORT_REKLAME %>'){
                        $("#mdlListTagihan #noWpData").val("");
                        $("#mdlListTagihan .divNoWp").show();
                    }else{
                        $("#mdlListTagihan #noWpTgh").val("");
                        $("#mdlListTagihan .divNoTgh").show();
                    }
                }
                
                $("#mdlListTagihan #searchNoWp").click(function (){
                    tblisttagihan();
                });
                $("#mdlListTagihan #searchNoTgh").click(function (){
                    tblisttagihan();
                });
            });
            
            function cmdPrintPdf(){
                var dataSearch = $("#FRM_SEARCH").serialize();
                var myWindow = window.open("<%=approot%>/servlet/com.dimata.wpupload.print.abt_report_sudahbayar_pdf?"+dataSearch,"",'scrollbars=yes,status=yes,width=750,height=600,resizable=yes');
                if (window.focus) 
                 {
                   myWindow.focus();
                 }
            }
            function cmdPrintExcel(){
                var dataSearch = $("#FRM_SEARCH").serialize();
                var myWindow = window.open("print/abt_report_sudahbayar_excel.jsp?"+dataSearch,"",'scrollbars=yes,status=yes,width=750,height=600,resizable=yes');
                if (window.focus) 
                 {
                   myWindow.focus();
                 }
            }
        </script>
    </body>
</html>
