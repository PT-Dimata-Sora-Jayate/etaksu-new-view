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
        <title>Kabupaten/Kota | <%=appName%></title>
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
                        <h1 class="mt-2">KABUPATEN / KOTA</h1>
                        <div class="card mb-4 mt-4">
                            <div class="card-header">
                                <i class="fas fa-table mr-1"></i>
                                List Kabupaten / Kota
                            </div>
                            <form name="FRM_SEARCH" id="FRM_SEARCH" method="POST">
                                <div class="col-lg-12" id="menuSearch">
                                    <div class="row">
                                        <div class="col-sm-3">
                                            <div class="input-group mt-4">
                                                <span  class="input-group-text">Provinsi</span >
                                                <select id="schprovinsi" style="float: left"  name="schprovinsi" class="form-control searchData" >
                                                </select>
                                            </div>
                                        </div>
                                        <div class="col-sm-9 mt-4">
                                            <%if(userSession.checkPrivG1G2ObjCommand(AppObjInfo.G1_I_TAKSU,AppObjInfo.G2_MASTER_DATA,AppObjInfo.OBJ_MASTER_DATA, AppObjInfo.COMMAND_SUBMIT)){%> 
                                            <div style="float: right;margin-right: 10px">
                                                <button type="button" value="0" class="btn btn-outline-secondary btn-xl  btnTbhKabupaten" id="btnTbhKabupaten">Tambah</button>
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
                                    <table class="table table-bordered" id="tbKabupaten" width="100%" cellspacing="0">
                                        <thead>
                                            <tr>
                                                <th>KODE KABUPATEN</th>
                                                <th>KABUPATEN</th>
                                                <th>PROVINSI</th>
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
                    <form id="<%= FrmKabupaten.FRM_NAME_KABUPATEN %>" enctype="multipart/form-data">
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
                                <input type="button" value="Simpan" id="btnActionKab" class="btn btn-success">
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
                function btnTbhKabupaten(){
                    $(".btnTbhKabupaten").click(function(){
                       $('#add-edit-modal').modal({backdrop: 'static', keyboard: false});  
                       $('#add-edit-modal').modal("show");
                       var DataOid = $(this).val();
                       $.ajax({
                           type	    : "POST",
                           url      : "<%= approot %>/WilayahAjax?command=<%=Command.SHOW_MODAL %>&DataOid="+DataOid+"&modul=<%=Command.MOD_KABUPATEN%>" ,
                           data	    : $("#<%= FrmKabupaten.FRM_NAME_KABUPATEN %>").serialize(),
                           cache    : false,
                           success  : function(data){
                               $(".addedit_system").html(data);
                               if(DataOid != 0){
                                   $(".modal-title").html("Edit Kabupaten");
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
                $("#btnActionKab").click(function(){
                    var DataOid = $("#<%=FrmKabupaten.fieldNames[FrmKabupaten.FRM_FIELD_ID_KABUPATEN]%>").val();
                    
                    var msgChek = "Menambah";
                    if(DataOid!=0){
                        msgChek = "Mengubah";
                    }
                    swal({
                            title       : "Apakah Benar ?",
                            text        : "Anda Ingin "+msgChek+" Data?",
                            icon        : "info",
                            buttons     : true,
                            dangerMode  : true,
                            })
                        .then((willSave) => {
                            if (willSave) {
                                
                                $.ajax({
                                    type	: "POST",
                                    url         : "<%= approot %>/WilayahAjax?DataOid="+DataOid+"&command=<%=Command.SAVE %>&modul=<%=Command.MOD_KABUPATEN%>&DataHistory=<%=Dthistory%>" ,
                                    data	: $("#<%= FrmKabupaten.FRM_NAME_KABUPATEN %>").serialize(),
                                    cache	: false,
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
                                    tbKabupaten();
                                });
                            } else {
                                swal("Batal "+msgChek+" Data");
                            }
                        });
                });

                //action delete
                function btnDelKab(){
                    $(".btnDelKab").click(function (){
                         swal({
                            title       : "Apakah Benar ?",
                            text        : "Anda Menghapus Data Ini ?",
                            icon        : "info",
                            buttons     : true,
                            dangerMode  : true,
                            })
                        .then((willSave) => {
                            if (willSave) {
                                var DataOid = $(this).val();
                                $.ajax({
                                    type	: "POST",
                                    url         : "<%= approot %>/WilayahAjax?DataOid="+DataOid+"&command=<%=Command.DELETE %>&modul=<%=Command.MOD_KABUPATEN%>&DataHistory=<%=Dthistory%>" ,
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
                                    tbKabupaten();
                                });
                             } else {
                                swal("Batal Menghapus Data");
                            }
                        });
                    });
                }
                
                
                //privilage save,edit delete
                function privilage(){
                    <%if(userSession.checkPrivG1G2ObjCommand(AppObjInfo.G1_I_TAKSU,AppObjInfo.G2_MASTER_DATA,AppObjInfo.OBJ_MASTER_DATA, AppObjInfo.COMMAND_SUBMIT) != true){%> 
                    $("#tbKabupaten #btnTbhKabupaten").remove();
                    $("#tbKabupaten #btnDelKab").remove();
                    <%}%> 
                }

                //list table
                tbKabupaten();
                function tbKabupaten(){
                    var data = $("#FRM_SEARCH").serialize();
                    $('#tbKabupaten').dataTable({
                        "destroy"           : true,
                        "bJQueryUI"         : true,
                        "sPaginationType"   : "full_numbers",
                        "iDisplayLength"    :10,
                        "bServerSide"       : true,

                        "sAjaxSource"       : "<%= approot%>/WilayahAjax?command=<%= Command.LOAD%>&table=1&user=0&"+data,
                        "aoColumns"         :   
                                            [
                                            {"sWidth" : "10%","bSearchable" : true, "bVisible" : true, "asSorting" : [ "desc" ] },
                                            {"sWidth" : "10%","bSortable" : true },//1
                                            {"sWidth" : "10%","bSortable" : true },//2
                                            {"sWidth" : "10%","bSortable" : false }//3
                                        ],
                        "initComplete": function(settings, json) {
                        },
                        "fnDrawCallback": function( oSettings ) {
                            btnTbhKabupaten();
                            btnDelKab();
                            privilage();
                        } 

                    });
                    $('#tbKabupaten').on( 'processing.dt', function ( e, settings, processing ) {
                        if(processing){
                            $('#tbKabupaten').hide();
                            $('#conLoading').show();
                        }else{
                            $('#tbKabupaten').show();
                            $('#conLoading').hide();
                        }
                    }).dataTable();
                }
                
                provinsi();
                function provinsi(){
                    var data = "action=drpProvinsi";
                    $.ajax({
                        type        : "POST",
                        url         : "<%= approot %>/WilayahAjax?command=<%=Command.LIST %>&"+data,
                        cache       : false,
                        dataType    : 'json',
                        success     : function(data){
                            $("#schprovinsi").html("<option value=''>--select--</option>"+data.htmldata);
                        }
                    });
                }
                //change menu search
                $(".searchData").change(function (){
                    tbKabupaten();
                });
            });
        </script>
    </body>
</html>
