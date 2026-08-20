<%@page import="com.dimata.harisma.form.masterdata.FrmHrBanjar"%>
<%@page import="com.dimata.harisma.form.masterdata.FrmKelurahan"%>
<%@page import="com.dimata.harisma.form.masterdata.FrmKecamatan"%>
<%@page import="com.dimata.harisma.form.masterdata.FrmKabupaten"%>
<%@page import="com.dimata.harisma.form.masterdata.FrmDocType"%>
<%@page import="com.dimata.wpupload.form.kategoriUsaha.FrmKategori"%>
<%@page import="com.dimata.wpupload.form.wpnamabadan.FrmJenisUsaha"%>
<%@page import="com.dimata.wpupload.form.ketetapan.FrmJenisKetetapan"%>
<%@page import="com.dimata.system.entity.system.SystemProperty"%>
<%@page import="java.text.DateFormat"%>
<%@page import="com.dimata.common.entity.system.PstSystemProperty"%>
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

<%@ include file ="../../main/javainit.jsp" %>
<%@ include file = "../../main/checkuser.jsp" %>
<%@include file="../menu/menuactive.jsp" %>
<%
    master = "active";
%>
<!DOCTYPE html>
<html lang="en">
    <head>
        <meta charset="utf-8" />
        <meta http-equiv="X-UA-Compatible" content="IE=edge" />
        <meta name="viewport" content="width=device-width, initial-scale=1, shrink-to-fit=no" />
        <meta name="description" content="" />
        <meta name="author" content="" />
        <title>Banjar | <%=appName%></title>
        <link href="<%=approot%>/imgcompany/tabanan.png" rel="shortcut icon" />
        <link href="../css/styles.css" rel="stylesheet" />
        <link href="https://cdn.datatables.net/1.10.20/css/dataTables.bootstrap4.min.css" rel="stylesheet" crossorigin="anonymous" />
    </head>
    <body class="sb-nav-fixed">
        <nav class="sb-topnav navbar navbar-expand navbar-dark" style="background-color: #00ba8b">
            <%@include file="../menu/menutop.jsp" %>
        </nav>
        <div id="layoutSidenav">
            <div id="layoutSidenav_nav">
                <nav class="sb-sidenav accordion sb-sidenav-dark" id="sidenavAccordion">
                    <%@include file="../menu/menuleft.jsp" %>
                </nav>
            </div>
            <div id="layoutSidenav_content">
                <main>
                    <div class="container-fluid">
                        <h1 class="mt-2">LIST BANJAR</h1>
                        <div class="card mb-4 mt-4">
                            <div class="card-header">
                                <i class="fas fa-table mr-1"></i>
                                List Banjar
                            </div>
                            <form name="FRM_SEARCH" id="FRM_SEARCH" method="POST">
                                <div class="col-lg-12" id="menuSearch">
                                    <div class="row">
                                        <div class="col-sm-2">
                                            <div class="input-group mt-3">
                                                <span  class="input-group-text">Kabupaten</span >
                                                <select id="schKabupaten" style="float: left"  name="schKabupaten" class="form-control searchData" >
                                                </select>
                                            </div>
                                        </div>
                                        <div class="col-sm-2">
                                            <div class="input-group mt-3">
                                                <span  class="input-group-text">Kecamatan</span >
                                                <select id="schkecamatan" style="float: left"  name="schkecamatan" class="form-control searchData" >
                                                    <option value=''>--select--</option>
                                                </select>
                                            </div>
                                        </div>
                                        <div class="col-sm-2">
                                            <div class="input-group mt-3">
                                                <span  class="input-group-text">Kelurahan</span >
                                                <select id="schKelurahan" style="float: left"  name="schKelurahan" class="form-control searchData" >
                                                    <option value=''>--select--</option>
                                                </select>
                                            </div>
                                        </div>
                                        <div class="col-sm-6 mt-4">
                                            <%if(userSession.checkPrivG1G2ObjCommand(AppObjInfo.G1_I_TAKSU,AppObjInfo.G2_MASTER_DATA,AppObjInfo.OBJ_MASTER_DATA, AppObjInfo.COMMAND_SUBMIT)){%> 
                                            <div style="float: right;margin-right: 10px">
                                                <button type="button" value="0" class="btn btn-outline-secondary btn-xl  btntbhbanjar" id="btntbhbanjar">Tambah</button>
                                            </div>
                                            <%}%>
                                        </div>
                                    </div>
                                </div>
                            </form>
                            <div class="col-lg-12 mt-4" id="menuprint">
                            </div>
                            <div class="card-body">
                                <div class="table-responsive">
                                    <table class="table table-bordered" id="tblistbanjar" width="100%" cellspacing="0">
                                        <thead>
                                            <tr>
                                                <th>KODE BANJAR</th>
                                                <th>NAMA BANJAR</th>
                                                <th>KELURAHAN</th>
                                                <th>KECAMATAN</th>
                                                <th>KABUPATEN</th>
                                                <th>ACTION</th>
                                            </tr>
                                        </thead>
                                    </table>
                                    <center><img style="display: none" id="conLoading" src="../../images/loading01.gif"></center>
                                </div>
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
        <!--add or edit-->
        <div id="add-edit-modal" class="modal fade MdAddEdit">
            <div class="modal-dialog modal-xl">
                <div class="modal-content">
                    <div class="modal-header">
                        <h4 class="modal-title">Tambah Baru</h4>
                        <button type="button" class="close" data-dismiss="modal" aria-hidden="true">&times;</button>
                    </div>
                    <form id="<%=FrmHrBanjar.FRM_NAME_HR_BANJAR %>" enctype="multipart/form-data">
                        <input type="hidden" name="FRM_FIELD_DATA_FOR" id="generaldatafor">
                        <input type="hidden" name="command" value="<%= Command.SAVE %>">       
                        <div class="modal-body">
                            <div class="row">
                                <div class="col-md-12">
                                    <div class="box-body addedit_system">
<!--                                        <div class="row">
                                            <div class="col-xl-12">
                                                <div class="card-body">
                                                    <div class="form-row">
                                                        <div class="col-md-6">
                                                            <div class="form-group">
                                                                <label class="control-label">Nama Instansi</label>
                                                                <input type="TEXT" id="searchPayment" autocomplete="off" name="" class="form-control form-control-sm searchPayment ui-autocomplete-input" value=""> 
                                                            </div>
                                                        </div>
                                                        <div class="col-md-6">
                                                            <div class="form-group">
                                                                <label class="control-label">Kode Instansi</label>
                                                                <input type="TEXT" id="searchPayment" autocomplete="off" name="" class="form-control form-control-sm searchPayment ui-autocomplete-input" value=""> 
                                                            </div>
                                                        </div>
                                                    </div>
                                                    <div class="form-row">
                                                        <div class="col-md-6">
                                                            <div class="form-group">
                                                                <label class="control-label">Nomer Instansi</label>
                                                                <input type="TEXT" id="searchPayment" autocomplete="off" name="" class="form-control form-control-sm searchPayment ui-autocomplete-input" value=""> 
                                                            </div>
                                                        </div>
                                                        <div class="col-md-6">
                                                            <div class="form-group">
                                                                <label class="control-label">Rekening Instansi</label>
                                                                <input type="TEXT" id="searchPayment" autocomplete="off" name="" class="form-control form-control-sm searchPayment ui-autocomplete-input" value=""> 
                                                            </div>
                                                        </div>
                                                    </div>
                                                </div>
                                            </div>
                                        </div>-->
                                    </div>
                                </div>
                            </div>
                            <div class="modal-footer">
                                <input type="button" value="Simpan" id="btnaddbanjar" class="btn btn-success">
                                <button type="button" data-dismiss="modal" class="btn btn-danger">Tutup</button>
                            </div>
                        </div>
                    </form>
                </div>
            </div>
        </div>
        
        <script src="<%=rootLoc%>js/dashboard/jquery.min.js"></script>
        <script src="<%=rootLoc%>js/dashboard/bootstrap.bundle.min.js" crossorigin="anonymous"></script>
        <script src="<%=rootLoc%>js/scripts.js"></script>
        <script src="<%=rootLoc%>js/dashboard/jquery.dataTables.min.js" crossorigin="anonymous"></script>
        <script src="<%=rootLoc%>js/dashboard/dataTables.bootstrap4.min.js" crossorigin="anonymous"></script>
        <script src="<%=rootLoc%>assets/demo/datatables-demo.js"></script>
        <script src="<%=rootLoc%>js/dashboard/all.min.js" crossorigin="anonymous"></script>
        <script src="../../styles/sweetalert.js"></script>
        <script src="../../styles/mask.js"></script>
        <script type="text/javascript">
            $(document).ready(function(){
                <%
                    String Dthistory = userName+","+userId;
                %>
                //show modal add or edit
                function btntbhbanjar(){
                    $(".btntbhbanjar").click(function(){
                       $('#add-edit-modal').modal({backdrop: 'static', keyboard: false});  
                       $('#add-edit-modal').modal("show");
                       var DataOid = $(this).val();
                       var data = "?command=<%=Command.SHOW_MODAL %>&OidBanjar="+DataOid+"&modul=8004";
                       $.ajax({
                           type	    : "POST",
                           url      : "<%= approot %>/WilayahAjax"+data,
                           data	    : $("#<%=FrmHrBanjar.FRM_NAME_HR_BANJAR%>").serialize(),
                           cache    : false,
                           success  : function(data){
                               $(".addedit_system").html(data);
                               if(DataOid != 0){
                                   $(".modal-title").html("Edit Kelurahan");
                               }
                               drpKab();
                               drpKec();
                               if(DataOid == 0){
                                    drpKel();
                               }
                           },
                           error : function(data){
                                   alert(data);
                           }
                      }).done(function(){
                           $('#add-edit-modal').modal("show");
                       });
                   });
                }

                //action save and edit
                $("#btnaddbanjar").click(function(){
                    var DataOid = $("#<%=FrmHrBanjar.fieldNames[FrmHrBanjar.FRM_FIELD_ID_BANJAR]%>").val();
                    var alert = "Menambah";
                    if(DataOid != 0){
                        alert = "Mengubah";
                    }
                    swal({
                        title       : "Notice",
                        text        : "Apakah Ingin "+alert+" Data ?",
                        icon        : "info",
                        buttons     : true,
                        dangerMode  : true,
                    }).then((willSave) => {
                        if (willSave) {
                            var datas = "?command=<%=Command.SAVE %>&modul=8004&userId=<%=userId%>";
                            $.ajax({
                                type	    : "POST",
                                url         : "<%= approot %>/WilayahAjax"+datas,
                                data	    : $("#<%= FrmHrBanjar.FRM_NAME_HR_BANJAR %>").serialize(),
                                cache	    : false,
                                dataType    : 'json',
                                success     : function(data){
                                    if(data.status == '<%=Command.INSERT_SUCCES%>'){
                                        swal(""+data.massage, "", "success");
                                        $('#add-edit-modal').modal("hide");
                                    }else{
                                        swal(""+data.massage, "", "error");
                                    }
                                },
                                error : function(data){
                                        alert(data);
                                }
                            }).done(function(){
                                tblistbanjar();
                            });
                        } else {
                            swal("Batal "+alert+" Data");
                        }
                    });
                });

                //action delete
                function btndelBanjar(){
                    $(".btndelBanjar").click(function (){
                         swal({
                            title       : "Notice",
                            text        : "Apakah Ingin Menghapus Data ?",
                            icon        : "info",
                            buttons     : true,
                            dangerMode  : true,
                            })
                        .then((willSave) => {
                            if (willSave) {
                                var DataOid = $(this).val();
                                var data = "?oidbanjar="+DataOid+"&command=<%=Command.DELETE %>&modul=8004&userId=<%=userId%>";
                                $.ajax({
                                    type	: "POST",
                                    url         : "<%= approot %>/WilayahAjax"+data,
                                    cache	: false,
                                    dataType    : 'json',
                                    success     : function(data){
                                        if(data.status == '<%=Command.DELETE_SUCCES %>'){
                                            swal(""+data.massage, "", "success");
                                        }else{
                                            swal(""+data.massage, "", "error");
                                        }
                                    },
                                    error : function(data){
                                            alert(data);
                                    }
                                }).done(function(){
                                    tblistbanjar();
                                });
                             } else {
                                swal("Batal Menghapus Data");
                            }
                        });
                    });
                }

                //list table
                tblistbanjar();
                function tblistbanjar(){
                    var data = $('#FRM_SEARCH').serialize();
                    $('#tblistbanjar').dataTable({
                        "destroy"           : true,
                        "bJQueryUI"         : true,
                        "sPaginationType"   : "full_numbers",
                        "iDisplayLength"    :10,
                        "bProcessing"       : false,
                        "bServerSide"       : true,

                        "sAjaxSource"       : "<%= approot%>/WilayahAjax?command=<%= Command.LOAD%>&table=4&"+data,
                        "aoColumns"         :   
                                                [
                                                    {"sWidth" : "10%","bSearchable" : true, "bVisible" : true, "asSorting" : [ "desc" ] },
                                                    {"sWidth" : "10%","bSortable" : true },//1
                                                    {"sWidth" : "10%","bSortable" : true },//2
                                                    {"sWidth" : "10%","bSortable" : true },//3
                                                    {"sWidth" : "10%","bSortable" : true },//3
                                                    {"sWidth" : "10%","bSortable" : true }
                                                ],
                        "initComplete": function(settings, json) {
                        },
                        "fnDrawCallback": function( oSettings ) {
                            btntbhbanjar();
                            btndelBanjar();
                            privilage();
                        } 

                    });
                    $('#tblistbanjar').on( 'processing.dt', function ( e, settings, processing ) {
                        if(processing){
                            $('#tblistbanjar').hide();
                            $('#conLoading').show();
                        }else{
                            $('#tblistbanjar').show();
                            $('#conLoading').hide();
                        }
                    }).dataTable();
                }
                //privilage save,edit delete
                function privilage(){
                    <%if(userSession.checkPrivG1G2ObjCommand(AppObjInfo.G1_I_TAKSU,AppObjInfo.G2_MASTER_DATA,AppObjInfo.OBJ_MASTER_DATA, AppObjInfo.COMMAND_SUBMIT) != true){%> 
                    $("#tblistbanjar #btntbhbanjar").remove();
                    $("#tblistbanjar #btndelBanjar").remove();
                    <%}%> 
                }
                $("#schKabupaten").change(function (){
                    kecamatan();
                    kelurahan();
                });
                $("#schkecamatan").change(function (){
                    kelurahan();
                });
                
                function kecamatan(){
                    var kab = $("#schKabupaten").val();
                    var data = "action=drpKecamatan&kdkab="+kab;
                    $.ajax({
                        type        : "POST",
                        url         : "<%= approot %>/WilayahAjax?command=<%=Command.LIST %>&"+data,
                        cache       : false,
                        dataType    : 'json',
                        success     : function(data){
                            $("#schkecamatan").html("<option value=''>--select--</option>"+data.htmldata);
                        }
                    });
                }
                
                function kelurahan(){
                    var kab = $("#schKabupaten").val();
                    var kec = $("#schkecamatan").val();
                    var data = "action=schKelurahan&kdkab="+kab+"&kdkec="+kec;
                    $.ajax({
                        type        : "POST",
                        url         : "<%= approot %>/WilayahAjax?command=<%=Command.LIST %>&"+data,
                        cache       : false,
                        dataType    : 'json',
                        success     : function(data){
                            $("#schKelurahan").html("<option value=''>--select--</option>"+data.htmldata);
                        }
                    });
                }
                
                provinsi();
                function provinsi(){
                    var data = "action=drpKabupaten";
                    $.ajax({
                        type        : "POST",
                        url         : "<%= approot %>/WilayahAjax?command=<%=Command.LIST %>&"+data,
                        cache       : false,
                        dataType    : 'json',
                        success     : function(data){
                            $("#schKabupaten").html("<option value=''>--select--</option>"+data.htmldata);
                        }
                    });
                }
                
                //untuk form add/edit
                function drpKab(){
                    $("#ADD_KABUPATEN").change(function (){
                        addkecamatan();
                        //kelurahan();
                    });
                }
                function addkecamatan(){
                    var kab = $("#ADD_KABUPATEN").val();
                    var data = "action=drpKecamatan&kdkab="+kab;
                    $.ajax({
                        type        : "POST",
                        url         : "<%= approot %>/WilayahAjax?command=<%=Command.LIST %>&"+data,
                        cache       : false,
                        dataType    : 'json',
                        success     : function(data){
                            $("#ADD_KECAMATAN").html("<option value=''>--select--</option>"+data.htmldata);
                        }
                    });
                }
                function drpKec(){
                    $("#ADD_KECAMATAN").change(function (){
                        addkelurahan();
                    });
                }
                function addkelurahan(){
                    var kab = $("#ADD_KABUPATEN").val();
                    var kec = $("#ADD_KECAMATAN").val();
                    var data = "action=schKelurahan&kdkab="+kab+"&kdkec="+kec;
                    $.ajax({
                        type        : "POST",
                        url         : "<%= approot %>/WilayahAjax?command=<%=Command.LIST %>&"+data,
                        cache       : false,
                        dataType    : 'json',
                        success     : function(data){
                            $("#<%=FrmHrBanjar.fieldNames[FrmHrBanjar.FRM_FIELD_ID_KELURAHAN]%>").html("<option value=''>--select--</option>"+data.htmldata);
                        }
                    });
                }
                function drpKel(){
                    $("#<%=FrmHrBanjar.fieldNames[FrmHrBanjar.FRM_FIELD_ID_KELURAHAN]%>").change(function (){
                        kodeKelurahan();
                    });
                }
                function kodeKelurahan(){
                    var kel = $("#<%=FrmHrBanjar.fieldNames[FrmHrBanjar.FRM_FIELD_ID_KELURAHAN]%>").val();
                    var data = "action=getkodebanjar";
                    $.ajax({
                        type        : "POST",
                        url         : "<%= approot %>/WilayahAjax?command=<%=Command.LIST %>&"+data,
                        data        : $("#<%=FrmHrBanjar.FRM_NAME_HR_BANJAR%>").serialize(),
                        cache       : false,
                        dataType    : 'json',
                        success     : function(data){
                            $("#<%=FrmHrBanjar.fieldNames[FrmHrBanjar.FRM_FIELD_KD_BANJAR]%>").val(""+data.htmldata);
                        }
                    });
                }
                //change menu search
                $(".searchData").change(function (){
                    tblistbanjar();
                });
            });
        </script>
    </body>
</html>
