<%@page import="com.dimata.wpupload.form.wpnamabadan.FrmSubjenisusaha"%>
<%@page import="com.dimata.wpupload.form.esptpd.FrmMapping_pajak"%>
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
        <title>Sub Jenis Usaha | <%=appName%></title>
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
                        <h1 class="mt-2">SUB JENIS USAHA</h1>
                        <div class="card mb-4 mt-4">
                            <div class="card-header">
                                <i class="fas fa-table mr-1"></i>
                                List Sub Jenis Usaha
                            </div>
                            <form name="FRM_SEARCH" id="FRM_SEARCH" method="POST">
                                <div class="col-lg-12" id="menuSearch">
                                    <div class="row">
                                        <div class="col-sm-3">
                                            <div class="input-group mt-4">
                                                <span  class="input-group-text">Jenis Usaha</span >
                                                <select id="schJenis" style="float: left"  name="schJenis" class="form-control searchData" >
                                                </select>
                                            </div>
                                        </div>
                                        <div class="col-sm-3">
                                            <div class="input-group mt-4">
                                                <span  class="input-group-text">Kategori Usaha</span >
                                                <select id="schKatUsaha" style="float: left"  name="schKatUsaha" class="form-control searchData" >
                                                </select>
                                            </div>
                                        </div>
                                        <div class="col-sm-6 mt-4">
                                            <%if(userSession.checkPrivG1G2ObjCommand(AppObjInfo.G1_I_TAKSU,AppObjInfo.G2_MASTER_DATA,AppObjInfo.OBJ_MASTER_DATA, AppObjInfo.COMMAND_SUBMIT)){%> 
                                            <div style="float: right;margin-right: 10px">
                                                <button type="button" value="0" class="btn btn-outline-secondary btn-xl  btntbhkatUsaha" id="btntbhkatUsaha">Tambah</button>
                                            </div>
                                            <%}%>
                                        </div>
                                    </div>
                                </div>
                            </form>
                            <div class="col-lg-12 mt-4" id="menuprint">
                                <!--untuk button print-->
                            </div>
                            <div class="card-body">
                                <div class="table-responsive">
                                    <table class="table table-bordered" id="tbsubjenisusha" width="100%" cellspacing="0">
                                        <thead>
                                            <tr>
                                                <th>KATEGORI USAHA</th>
                                                <th>JENIS USAHA</th>
                                                <th>TARIF</th>
                                                <th>REKENING</th>
                                                <th>Kategori</th>
                                                <th>Action</th>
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
                    <form id="<%=FrmSubjenisusaha.FRM_NAME_SUBJENISUSAHA %>" enctype="multipart/form-data">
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
                                <input type="button" value="Simpan" id="btnAddNew" class="btn btn-success">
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
                function loadall(){
                    $('#add-edit-modal').modal("hide");
                    tbsubjenisusha();
                }
                
                //privilage save,edit delete
                function privilage(){
                    <%if(userSession.checkPrivG1G2ObjCommand(AppObjInfo.G1_I_TAKSU,AppObjInfo.G2_MASTER_DATA,AppObjInfo.OBJ_MASTER_DATA, AppObjInfo.COMMAND_SUBMIT) != true){%> 
                    $("#tbsubjenisusha #btntbhkatUsaha").remove();
                    $("#tbsubjenisusha #btndelete").remove();
                    <%}%> 
                }

                tbsubjenisusha();
                function tbsubjenisusha(){
                    var data = $("#FRM_SEARCH").serialize();
                    $('#tbsubjenisusha').dataTable({
                        "destroy"           : true,
                        "bJQueryUI"         : true,
                        "sPaginationType"   : "full_numbers",
                        "iDisplayLength"    :10,
                        "bServerSide"       : true,
                        "sAjaxSource"       : "<%= approot%>/JenisUsahaAjax?command=<%= Command.LOAD%>&table=1&user=0&"+data,
                        "aoColumns"         :   
                                            [   
                                                {"sWidth" : "10%","bSearchable" : true, "bVisible" : true, "asSorting" : [ "desc" ] },
                                                {"sWidth" : "10%","bSortable" : true },//1
                                                {"sWidth" : "10%","bSortable" : true },//2
                                                {"sWidth" : "10%","bSortable" : true },//3
                                                {"sWidth" : "10%","bSortable" : true },
                                                {"sWidth" : "10%","bSortable" : true }
                                            ],
                        "initComplete": function(settings, json) {
                        },
                        "fnDrawCallback": function( oSettings ) {
                           ubahjnsusaha();
                           addData();
                           deletedata();
                           privilage();
                        } 
                    });
                    $('#tbsubjenisusha').on( 'processing.dt', function ( e, settings, processing ) {
                        if(processing){
                            $('#tbsubjenisusha').hide();
                            $('#conLoading').show();
                        }else{
                            $('#tbsubjenisusha').show();
                            $('#conLoading').hide();
                        }
                    }).dataTable();
                }

                $("#btntambahjsnusaha").click(function(){
                    $('#add-edit-modal').modal("show");
                    $.ajax({
                        type	    : "POST",
                        url             : "<%= approot %>/JenisUsahaAjax?usahaid=&command=<%=Command.ADD %>",
                        data	    : $("#<%= FrmSubjenisusaha.FRM_NAME_SUBJENISUSAHA %>").serialize(),
                        cache	    : false,
                        success         : function(data){
                            $(".addedit_system").html(data);
                            $(".modal-title").html("Tambah Jenis Usaha");
                        },
                        error : function(data){
                                alert(data);
                        }
                   }).done(function(){
                        $('#add-edit-modal').modal("show");
                    });
                });

                function ubahjnsusaha(){
                    $(".btntbhkatUsaha").click(function(){
                        oid = $(this).val();
                        $('#add-edit-modal').modal("show");
                        var data = "&usahaid="+oid+"&action=formSubUsaha";
                        $.ajax({
                            type	    : "POST",
                            url             : "<%= approot %>/JenisUsahaAjax?command=<%=Command.ADD %>"+data,
                            dataType        : 'json',
                            cache	    : false,
                            success         : function(data){
                                $(".addedit_system").html(""+data.htmldata);
                                $(".modal-title").html("Edit Jenis Usaha");
                            },
                            error : function(data){
                                    alert(data);
                            }
                       }).done(function(){
                            $('#add-edit-modal').modal("show");
                        });
                    });
                }

                function addData(){
                    $("#btnAddNew").click(function (){
                        var oidsystem = $("#<%=FrmSubjenisusaha.fieldNames[FrmSubjenisusaha.FRM_FIELD_NOMOR]%>").val();
                        var data = "usahaid="+oidsystem+"&action=savesubjenis&userid=<%=userId%>";
                        var msgChek = "Anda Ingin Menambah Data ?";
                    
                        var idEdit = $("#<%=FrmMapping_pajak.fieldNames[FrmMapping_pajak.FRM_FIELD_MAPPING_ID]%>").val();
                        if(idEdit!=0){
                            msgChek = "Anda Ingin Mengubah Data ?";
                        }
                        
                        if($("#<%=FrmSubjenisusaha.fieldNames[FrmSubjenisusaha.FRM_FIELD_KD1]%>").val() == "0"){
                            swal("Jenis Usaha Masih Kosong", "", "info");
                        }else if($("#<%=FrmSubjenisusaha.fieldNames[FrmSubjenisusaha.FRM_FIELD_NAMA]%>").val() == ""){
                            swal("Kategori Usaha Masih Kosong", "", "info");
                        }else if($("#<%=FrmSubjenisusaha.fieldNames[FrmSubjenisusaha.FRM_FIELD_TARIF]%>").val() == ""){
                            swal("Tarif Masih Kosong", "", "info");
                        }else if($("#<%=FrmSubjenisusaha.fieldNames[FrmSubjenisusaha.FRM_FIELD_REKENING]%>").val() == ""){
                            swal("Rekening Masih Kosong", "", "info");
                        }else{
                            swal({
                            title       : "Pemberitahuan",
                            text        : ""+msgChek,
                            icon        : "info",
                            buttons     : true,
                            dangerMode  : true,
                            })
                            .then((willSave) => {
                              if (willSave) {
                                  $.ajax({
                                        type	    : "POST",
                                        url         : "<%= approot %>/JenisUsahaAjax?command=<%=Command.SAVE %>&"+data,
                                        data	    : $("#<%= FrmSubjenisusaha.FRM_NAME_SUBJENISUSAHA %>").serialize(),
                                        cache	    : false,
                                        dataType    : 'json',
                                        success     : function(data){
                                            swal({
                                                icon: ""+data.status,
                                                text: ""+data.htmldata
                                            });
                                            if(data.status == 'success'){
                                                $(".MdAddEdit").modal("hide");
                                                tbsubjenisusha();
                                            }
                                        },
                                        error : function(data){
                                                alert(data);
                                        }
                                   }).done(function(){

                                   });
                                } else {
                                    swal("Simpan Data Di Batalkan");
                                }
                              });
                        }
                    });
                }

                function deletedata(){
                    $(".btndelete").click(function (){
                        oid = $(this).val();
                        var data = "dataDel="+oid+"&action=delsubusaha&userid=<%=userId%>";
                        swal({
                            title: "Pemberitahuan",
                            text: "Apakah Anda Ingin Menghapus Data ?",
                            icon: "info",
                            buttons: true,
                            dangerMode: true,
                            })
                            .then((willSave) => {
                              if (willSave) {
                                  $.ajax({
                                        type	    : "POST",
                                        url         : "<%= approot %>/JenisUsahaAjax?command=<%=Command.DELETE %>&"+data,
                                        cache	    : false,
                                        dataType    : 'json',
                                        success     : function(data){
                                            swal({
                                                icon: ""+data.status,
                                                text: ""+data.htmldata
                                            });
                                            if(data.status == 'success'){
                                                tbsubjenisusha();
                                            }
                                        },
                                        error : function(data){
                                                alert(data);
                                        }
                                   }).done(function(){

                                   });
                                } else {
                                    swal("Hapus Data Di Batalkan");
                                }
                              });
                    });
                }
                
                jenisUsaha();
                function jenisUsaha(){
                    var data = "action=drpJnsUsaha"
                    $.ajax({
                        type        : "POST",
                        url         : "<%= approot %>/JenisUsahaAjax?command=<%=Command.LIST %>&"+data,
                        cache       : false,
                        dataType    : 'json',
                        success     : function(data){
                            var ketetapan = data.aaData;
                            var datas = ketetapan.toString();
                            var dataketetapan = datas.replace(/,/g, '');
                            $("#schJenis").html("<option value=''>--select--</option>"+dataketetapan);
                        }
                    });
                }
                
                katUsaha();
                function katUsaha(){
                    var data = "action=drpKategori"
                    $.ajax({
                        type        : "POST",
                        url         : "<%= approot %>/JenisUsahaAjax?command=<%=Command.LIST %>&"+data,
                        cache       : false,
                        dataType    : 'json',
                        success     : function(data){
                            var ketetapan = data.aaData;
                            var datas = ketetapan.toString();
                            var dataketetapan = datas.replace(/,/g, '');
                            $("#schKatUsaha").html("<option value=''>--select--</option>"+dataketetapan);
                        }
                    });
                }
                $(".searchData").change(function (){    
                    tbsubjenisusha();
                });
            });
        </script>
    </body>
</html>
