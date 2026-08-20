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
<!DOCTYPE html>
<html lang="en">
    <head>
        <meta charset="utf-8" />
        <meta http-equiv="X-UA-Compatible" content="IE=edge" />
        <meta name="viewport" content="width=device-width, initial-scale=1, shrink-to-fit=no" />
        <meta name="description" content="" />
        <meta name="author" content="" />
        <title>Pengembalian JBB | <%=appName%></title>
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
                        <h1 class="mt-2">PENGEMBALIAN JBB</h1>
                        <div class="card mb-4 mt-4">
                            <div class="card-header">
                                <i class="fas fa-table mr-1"></i>
                                Form Pengembalian Jbb
                            </div>
                            <form name="FRM_JBB_PENGEMBALI" id="FRM_JBB_PENGEMBALI" method="POST">
                                <div class="formPengembalian">

                                </div>
                                <center><img style="display: none" id="conLoadingfrm" src="../images/loading01.gif"></center>
                                <div class="card-footer formPengembaliFooter float-end">

                                </div>
                            </form>
                        </div>
                    </div>
                </main>
                <%@include file="../footer.jsp" %>
            </div>
        </div>
        
        <!-- modal untuk report -->
        <div id="mdlListPengem"  class="modal fade modal-lg-report modals" tabindex="-1">
            <div class="modal-dialog modal-xl">
                <div class="modal-content">

                    <div class="modal-header">
                        <h4 class="modal-title">List Jbb Turun</h4>
                        <button type="button" class="close" data-dismiss="modal" aria-hidden="true">&times;</button>
                    </div>
                    <form name="FRM_SEARCH" id="FRM_SEARCH" method="POST">
                        <div class="col-lg-10" id="menuSearch">
                            <div class="row">
                                <div class="col-sm-5">
                                    <div class="input-group mt-4">
                                        <span  class="input-group-text">No. Wajip Pajak</span >
                                        <input type="text" name="noPajak" id="noPajak" class="form-control" autocomplete="off">
                                        <button type="button" id="searchNoWp" class="btn btn-success searchData" >Cari</button>
                                    </div>
                                </div>
                            </div>
                        </div>
                    </form>
                    <hr>
                    <div class="modal-body" >
                        <div class="table-responsive">
                            <table class="table table-bordered" style="font-size:  14px" id="tbpengenbali" width="100%" cellspacing="0">
                                <thead>
                                    <tr>
                                        <th>NPWPD</th>
                                        <th>NO.WAJIP PAJAK</th>
                                        <th>NAMA BADAN</th>
                                        <th>TIPE LAPORAN</th>
                                        <th>ISI REKLAME</th>
                                        <th>TANGGAL SETOR</th>
                                        <th>JUMLAH JBB</th>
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
               
                formpengembalian();
                function formpengembalian(){
                    var data = "command=<%=Command.LOAD %>&action=formpengembalianjbb";
                    $.ajax({
                        type	    : "POST",
                        url	    : "<%= approot %>/listReklameAjax?"+data,
                        cache	    : false,
                        success     : function(data){
                            $(".formPengembalian").html(""+data);
                            showMdlPengem();
                        }
                    });
                }

                //cari tagihan keyup #resultPayment 
                $(".formPengembalian").on("keyup",".searchpengambilan",function (){
                    $(".formPengembaliFooter").html("");
                    autoComplete();
                });
                function autoComplete(){
                    var datasearch = $("#searchpengambilan").val();
                    $("#oidTagigan").val("");
                    $("#contentManualPay").html("");
                    var data = "command=<%=Command.LOAD %>&action=autocompletejbb&datasearch="+datasearch;
                    $.ajax({
                        type	    : "POST",
                        url	    : "<%= approot %>/listReklameAjax?"+data+"",
                        cache	    : false,
                        success    : function(data){
                            $("#dataList").html(""+data);
                        }
                    });
                }

                //click result auto complite
                 $(".formPengembalian").on("click","#listdatapengem",function (){
                    $("#dataList").html("");
                    var noWp = $(this).data("nowp");
                    var jbbid = $(this).data("jbbid");
                    var skpdTurun = $(this).data("skpdturun");
                    var rekMain = $(this).val();
                    
                    $("#oidrekmain").val(rekMain);
                    $("#jbbid").val(jbbid);
                    $("#searchpengambilan").val(noWp);
                    $("#skpdTurun").val(skpdTurun);
                    $("#skpdNew").val(rekMain);
                    carijbbpengem();
                });

                //btn cari tagihan  
                $(".formManualPay").on("click","#btnCariTagihan",function (){
                    $("#dataList").html("");
                    carijbbpengem();
                });
                function carijbbpengem(){
                    $('#conLoadingfrm').show();
                    var rekMain = $("#oidrekmain").val();
                    
                    var data = "&action=modalpengembalian&rekmaindata="+rekMain;
                    $.ajax({
                        type	    : "POST",
                        url	    : "<%= approot %>/listReklameAjax?command=<%=Command.LOAD%>"+data,
                        cache	    : false,
                        dataType    : 'json',
                        success     : function(data){
                            $('#conLoadingfrm').hide();
                            $("#contentReturn").html(""+data.modal);
                            $(".formPengembaliFooter").html(""+data.modalFooter);
                            <% if(userSession.checkPrivG1G2ObjCommand(AppObjInfo.G1_I_TAKSU,AppObjInfo.G2_PENGENBALIAN_JBB,AppObjInfo.OBJ_PENGENBALIAN_JBB, AppObjInfo.COMMAND_SUBMIT) != true){ %>
                                    $(".formPengembaliFooter  #btnTambahBayar").hide();
                            <%}%>
                            $('#conLoadingfrm').hide();
                        }
                    });
                }



                //tambah bayar
                $(".formPengembaliFooter").on("click","#btnTambahBayar",function (){
                    tbhBayar();
                });
                $(".formManualPay").on("click","#btnTambahBayar",function (){
                    tbhBayar();
                });
                function tbhBayar(){
                    var tagihan = parseInt($("#jumlahjbb").val());
                    var tagiganReal = parseInt($("#jumlahjbbkembali").val());
                    if(tagihan == tagiganReal){
                        swal({
                        title       : "Pemberitahuan",
                        text        : "Apakah JBB Ini Benar Di Tarik ?",
                        icon        : "info",
                        buttons     : true,
                        dangerMode  : true,
                    }).then((willSave) => {
                        if (willSave){
                            $("#modal-loading").modal({backdrop: 'static', keyboard: false});
                            $("#modal-loading").modal("show");
                            var data = "command=<%=Command.SAVE %>&action=jbbreturn&userid=<%=userId%>";
                            $.ajax({
                                type	    : "POST",
                                url	    : "<%= approot %>/listReklameAjax?"+data,
                                data        : $("#FRM_JBB_PENGEMBALI").serialize(),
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
                                        formpengembalian();
                                        $(".formPengembaliFooter").html("");
                                        //formBayar();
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
                                text: "Batal Menarik Jbb",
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

                function showMdlPengem(){
                    $("#btndetailsearch").click(function (){
                        $("#dataList").html("");
                        $("#mdlListPengem #noWpData").val("");
                        
                        $("#mdlListPengem").modal({backdrop: 'static', keyboard: false});
                        $("#mdlListPengem").modal("show");
                        $("#oidTagigan").val("");
                        $("#contentManualPay").html("");
                        $(".formPengembaliFooter").html("");
                        tbpengenbali();
                        
                        var tmpNowp = $("#tmpNoPajkfield").val();
                        if(tmpNowp != 0){
                            $("#noWpData").val(tmpNowp);
                            tbpengenbali();
                        }
                    });
                }
                
                //tablee
                function tbpengenbali(){
                    var dataSearch = $("#FRM_SEARCH").serialize();
                    $('#tbpengenbali').dataTable({
                        "destroy"           : true,
                        "bJQueryUI"         : true,
                        "sPaginationType"   : "full_numbers",
                        "iDisplayLength"    : 10,
                        "bProcessing"       : false,
                        "bServerSide"       : true,

                        "sAjaxSource"       : "<%= approot%>/jbbAjax?command=<%= Command.LOAD%>&table=6&user=<%=userId%>&"+dataSearch,
                        "aoColumns"         :   
                                            [
                                                {"sWidth" : "1%","bSearchable" : true, "bVisible" : true, "asSorting" : [ "desc" ] },
                                                {"sWidth" : "1%","bSortable" : true },
                                                {"sWidth" : "10%","bSortable" : true },
                                                {"sWidth" : "1%","bSortable" : true },
                                                {"sWidth" : "1%","bSortable" : true },
                                                {"sWidth" : "1%","bSortable" : true },
                                                {"sWidth" : "1%","bSortable" : true },
                                                {"sWidth" : "2%","bSortable" : true }
                                            ],
                        "initComplete": function(settings, json) {
                        },
                        "fnDrawCallback": function( oSettings ) {
                            checked();
                        }
                    });
                    $('#tbpengenbali').on( 'processing.dt', function ( e, settings, processing ) {
                        if(processing){
                            $('#tbpengenbali').hide();
                            $('#mdlListPengem #conLoading').show();
                        }else{
                            $('#tbpengenbali').show();
                            $('#mdlListPengem #conLoading').hide();
                        }
                    }).dataTable();
                }
                
                function checked(){
                    $(".btnCheck").click(function (){
                        var oidRekMain = $(this).val();
                        var nowp = $(this).data("nowp");
                        var jbbid = $(this).data("jbbid");
                        var skpdTurun = $(this).data("skpdturun");
                        
                        $("#oidrekmain").val(oidRekMain);
                        $("#searchpengambilan").val(nowp);
                        $("#jbbid").val(jbbid);
                        $("#skpdTurun").val(skpdTurun);
                        $("#skpdNew").val(oidRekMain);
                        
                        carijbbpengem();
                        $("#mdlListPengem").modal("hide");
                    });
                }
                //============================== function ==============================
                $("#mdlListPengem #searchNoWp").click(function (){
                    tbpengenbali();
                });
                
            });
        </script>
    </body>
</html>
