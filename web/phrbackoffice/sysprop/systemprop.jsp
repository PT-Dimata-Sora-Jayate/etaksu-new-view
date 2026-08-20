<%@page import="com.dimata.common.form.system.FrmSystemProperty"%>
<%@page import="com.dimata.abt_pdam.form.jenisPajak.FrmJenisPajak"%>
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
    psysprop = "active";
    msysprop = "show";
%>
<!DOCTYPE html>
<html lang="en">
    <head>
        <meta charset="utf-8" />
        <meta http-equiv="X-UA-Compatible" content="IE=edge" />
        <meta name="viewport" content="width=device-width, initial-scale=1, shrink-to-fit=no" />
        <meta name="description" content="" />
        <meta name="author" content="" />
        <title>Sistem Property | <%=appName%></title>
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
                        <h1 class="mt-2">SYSTEM PROPERTY</h1>
                        <div class="card mb-4 mt-4">
                            <div class="card-header">
                                <i class="fas fa-table mr-1"></i>
                                List Sistem Property
                            </div>
                            <form name="FRM_SEARCH" id="FRM_SEARCH" method="POST">
                                <!--untuk menu pencarian-->
                            </form>
                            <div class="col-lg-12 mt-4" id="menuprint">
                                <div style="float: right;margin-right: 10px">
                                    <% if(userSession.checkPrivG1G2ObjCommand(AppObjInfo.G1_I_TAKSU,AppObjInfo.G2_SISTEM_DATA,AppObjInfo.OBJ_SYSTEM_PROPERT, AppObjInfo.COMMAND_SUBMIT)){ %>
                                    <button type="button" value="0" class="btn btn-outline-secondary btn-xl  btntambah" id="btntambah">Tambah</button>
                                    <%}%>
                                </div>
                            </div>
                            <div class="card-body">
                                <div class="table-responsive">
                                    <table class="table table-bordered" style="font-size: 14px" id="tysysprop" width="100%" cellspacing="0">
                                        <thead>
                                            <tr>
                                                <th>NAME</th>
                                                <th>VALUE</th>
                                                <th>VALUE TYPE</th>
                                                <th>GROUP</th>
                                                <th>NOTE</th>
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
                    <form id="<%=FrmSystemProperty.FRM_SYSPROP%>" enctype="multipart/form-data">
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
                $(".btntambah").click(function (){
                    $(".MdAddEdit").modal({backdrop: 'static', keyboard: false});  
                    $(".MdAddEdit").modal("show");
                    var dataId = $(this).val();
                    var data = "systemid="+dataId+"&userid=<%=userId%>";
                    $.ajax({
                        type	    : "POST",
                        url         : "<%= approot %>/SystemProp?command=<%=Command.ADD %>&"+data,
                        data	    : $("#<%= FrmSystemProperty.FRM_SYSPROP%>").serialize(),
                        cache	    : false,
                        success     : function(data){
                            $(".addedit_system").html(""+data);
                            $(".modal-title").html("Tambah System Property");
                            if(dataId!=0){
                                $(".modal-title").html("Edit System Property");
                            }
                        },
                        error       : function(data){
                            alert(data);
                        }
                    }).done(function(){
                    });
                });
                
                $("#btnAddNew").click(function (){
                    var oidsystem = $("#<%=FrmSystemProperty.fieldNames[FrmSystemProperty.FRM_ID_SYSPROP]%>").val();
                    if($("#<%=FrmSystemProperty.fieldNames[FrmSystemProperty.FRM_NAME]%>").val() == ""){
                        swal("Name Sysprop Masih Kosong", "", "info");
                    }else if($("#<%=FrmSystemProperty.fieldNames[FrmSystemProperty.FRM_VALUE]%>").val() == ""){
                        swal("Value Property Masih Kosong", "", "info");
                    }else{
                        var data = "action=addnewdata&userid=<%=userId%>";
                        var msgChek = "Anda Ingin Menambah Data";

                        var idEdit = $("#FRM_FIELD_OID_JENIS").val();
                        if(idEdit!=0){
                            msgChek = "Anda Ingin Mengubah Data";
                        }

                        swal({
                        title       : "Apakah Benar ?",
                        text        : msgChek,
                        icon        : "info",
                        buttons     : true,
                        dangerMode  : true,
                        })
                        .then((willDelete) => {
                            if (willDelete) {
                                $.ajax({
                                    type	    : "POST",
                                    url             : "<%= approot %>/SystemProp?systemid="+oidsystem+"&command=<%=Command.SAVE %>",
                                    data	    : $("#<%= FrmSystemProperty.FRM_SYSPROP %>").serialize(),
                                    cache	    : false,
                                    dataType        : 'json',
                                    success         : function(data){
                                        swal({
                                            icon: ""+data.status,
                                            text: ""+data.htmldata
                                        });
                                        if(data.status == 'success'){
                                            $(".MdAddEdit").modal("hide");
                                        }
                                    },
                                    error       : function(data){
                                        alert(data);
                                    }
                                }).done(function(){
                                    tysysprop();
                                });
                            } else {
                                swal("Batal");
                            }
                        });
                    }
                });

                function privilage(){
                    //privilage save,edit delete
                    <%if(userSession.checkPrivG1G2ObjCommand(AppObjInfo.G1_I_TAKSU,AppObjInfo.G2_SISTEM_DATA,AppObjInfo.OBJ_SYSTEM_PROPERT, AppObjInfo.COMMAND_UPDATE) != true){%> 
                        $("#tysysprop #btntambah").remove();
                    <%}%> 
                }

                tysysprop();
                function tysysprop(){
                    $('#tysysprop').dataTable({
                        "destroy"           : true,
                        "bJQueryUI"         : true,
                        "sPaginationType"   : "full_numbers",
                        "iDisplayLength"    :10,
                        "bServerSide"       : true,

                        "sAjaxSource"       : "<%= approot%>/SystemProp?command=<%= Command.LOAD%>&table=1&user=0",
                        "aoColumns"         :   
                                            [
                                                {"sWidth" : "1%","bSearchable" : true, "bVisible" : true, "asSorting" : [ "desc" ] },
                                                {"sWidth" : "5%","bSortable" : true },//1
                                                {"sWidth" : "1%","bSortable" : true },//2
                                                {"sWidth" : "1%","bSortable" : true },//3
                                                {"sWidth" : "6%","bSortable" : true },//4
                                                {"sWidth" : "1%","bSortable" : true }
                                            ],
                        "initComplete": function(settings, json) {
                        },
                        "fnDrawCallback": function( oSettings ) {
                            editBtn();
                            privilage();
                        } 

                    });
                    $('#tysysprop').on( 'processing.dt', function ( e, settings, processing ) {
                        if(processing){
                            $('#tysysprop').hide();
                            $('#conLoading').show();
                        }else{
                            $('#tysysprop').show();
                            $('#conLoading').hide();
                        }
                    }).dataTable();
                }
                
                function editBtn(){
                    $(".btntambah").click(function (){
                        $(".MdAddEdit").modal({backdrop: 'static', keyboard: false});
                        $(".MdAddEdit").modal("show");
                        var dataId = $(this).val();
                        var data = "systemid="+dataId+"&userid=<%=userId%>";
                        $.ajax({
                            type	    : "POST",
                            url             : "<%= approot %>/SystemProp?command=<%=Command.ADD %>&"+data,
                            data	    : $("#<%= FrmNamaBadan.FRM_NAME_NAMABADAN %>").serialize(),
                            cache	    : false,
                            success         : function(data){
                                $(".addedit_system").html(""+data);
                                $(".modal-title").html("Tambah System Property");
                                if(dataId!=0){
                                    $(".modal-title").html("Edit System Property");
                                }
                            },
                            error       : function(data){
                                alert(data);
                            }
                        }).done(function(){
                        });
                    });
                }
                
                function delInstansi(){
                    $(".btndel").click(function (){
                        swal({
                        title       : "Apakah Benar ?",
                        text        : "Anda Ingin Menghapus Data",
                        icon        : "info",
                        buttons     : true,
                        dangerMode  : true,
                        })
                        .then((willDelete) => {
                            if (willDelete) {
                                var dataDel = $(this).val();
                                var data = "action=deldata&dataDel="+dataDel+"&userid=<%=userId%>";
                                $.ajax({
                                    type	: "POST",
                                    url         : "<%= approot %>/jenisPajak?command=<%= Command.LIST%>&"+data+"",
                                    cache	: false,
                                    dataType    : 'json',
                                    success     : function(data){
                                        swal({
                                            icon: ""+data.status,
                                            text: ""+data.htmldata
                                        });
                                        if(data.status == 'success'){
                                            $(".MdAddEdit").modal("hide");
                                        }
                                    },
                                    error       : function(data){
                                        alert(data);
                                    }
                                }).done(function(){
                                    tysysprop();
                                });
                            } else {
                                swal("Batal Menghapus data");
                            }
                        });
                    });
                }
            });
        </script>
    </body>
</html>
