<%@page import="com.dimata.cmd_response"%>
<%@page import="com.dimata.iklan.form.periode_rek.FrmRekPeriode"%>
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
        <title>Dashboard - SB Admin</title>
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
                        <h1 class="mt-2">PERIODE REKLAME</h1>
                        <div class="card mb-4 mt-4">
                            <div class="card-header">
                                <i class="fas fa-table mr-1"></i>
                                List Periode Reklame
                            </div>
                            <form name="FRM_SEARCH" id="FRM_SEARCH" method="POST">
                                <!--untuk menu pencarian-->
                            </form>
                            <div class="col-lg-12 mt-4" id="menuprint">
                                <%if(userSession.checkPrivG1G2ObjCommand(AppObjInfo.G1_I_TAKSU,AppObjInfo.G2_MASTER_DATA,AppObjInfo.OBJ_MASTER_DATA, AppObjInfo.COMMAND_SUBMIT)){%> 
                                <div style="float: right;margin-right: 10px">
                                    <button type="button" value="0" class="btn btn-outline-secondary btn-xl btn_periode_reklame" id="btn_periode_reklame">Tambah</button>
                                </div>
                                <%}%>
                            </div>
                            <div class="card-body">
                                <div class="table-responsive">
                                    <table class="table table-bordered" id="tbperioderek" width="100%" cellspacing="0">
                                        <thead>
                                            <tr>
                                                <th>PERIODE</th>
                                                <th>KODE</th>
                                                <th>JUMLAH HARI</th>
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
                    <form id="<%=FrmRekPeriode.FRM_NAME_REK_PERIODE%>" enctype="multipart/form-data">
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
                function privilagePeriode(){
                    <%if(userSession.checkPrivG1G2ObjCommand(AppObjInfo.G1_I_TAKSU,AppObjInfo.G2_MASTER_DATA,AppObjInfo.OBJ_MASTER_DATA, AppObjInfo.COMMAND_SUBMIT) != true){%>
                    $('#tbperioderek #btn_del_per_reklame').remove();
                    $('#tbperioderek #btn_periode_reklame').remove();
                    <%}%>
                }
                tbperioderek();
                function tbperioderek(){//==table list
                    $('#tbperioderek').dataTable({
                        "destroy"           : true,
                        "bJQueryUI"         : true,
                        "sPaginationType"   : "full_numbers",
                        "iDisplayLength"    :10,
                        "bServerSide"       : true,

                        "sAjaxSource"       : "<%= approot%>/ReklameAjax?command=<%= Command.LOAD%>&table=1&user=0",
                        "aoColumns"         :   
                                            [
                                                {"sWidth" : "10%","bSearchable" : true, "bVisible" : true, "asSorting" : [ "desc" ] },
                                                {"sWidth" : "10%","bSortable" : true },//1
                                                {"sWidth" : "10%","bSortable" : true },
                                                {"sWidth" : "10%","bSortable" : false }
                                            ],
                        "initComplete": function(settings, json) {
                        },
                        "fnDrawCallback": function( oSettings ) {
                            modalPeriod();
                            btn_del_per_reklame();
                            privilagePeriode();
                        } 
                    });
                    $('#tbperioderek').on( 'processing.dt', function ( e, settings, processing ) {
                        if(processing){
                            $('#tbperioderek').hide();
                            $('#conLoading').show();
                        }else{
                            $('#tbperioderek').show();
                            $('#conLoading').hide();
                        }
                    }).dataTable();
                }
                
                function modalPeriod(){
                    $(".btn_periode_reklame").click(function (){
                       var oidperiode = $(this).val();
                        $.ajax({
                            type	    : "POST",
                            url         : "<%= approot %>/ReklameAjax?command=<%= Command.SUBMIT%>&type_form=formperiode&oidperiode="+oidperiode+"",
                            cache	    : false,
                            success     : function(data){
                                $('#add-edit-modal').modal({backdrop: 'static', keyboard: false});  
                                $("#add-edit-modal").modal("show");
                                $(".addedit_system").html(data);
                            },
                            error : function(data){
                            }
                       }).done(function(){
                       });
                    });
                }
                
                $("#btnAddNew").click(function (){
                    var oidperiode = $("#<%=FrmRekPeriode.fieldNames[FrmRekPeriode.FRM_FIELD_REK_PERIODE_ID]%>").val();
                    var aksi = "Menambah";
                    if(oidperiode != 0){
                        aksi ="Mengubah";
                    }
                    swal({
                        title: "Apakah Ingin "+aksi+" Data ?",
                        text: "",
                        icon: "warning",
                        buttons: true,
                        dangerMode: true,
                    })
                    .then((willDelete) => {
                        if (willDelete) {
                            var per_name = $("#<%=FrmRekPeriode.fieldNames[FrmRekPeriode.FRM_FIELD_NAME_REK_PERIODE] %>");
                            var per_kode = $("#<%=FrmRekPeriode.fieldNames[FrmRekPeriode.FRM_FIELD_KODE_REK_PERIODE] %>");
                            var data_vali = [per_name,per_kode];
                            
                            if(validate(data_vali) == 0){
                                var param = "&type_save=saveperiode&oidperiode="+oidperiode+"&userid=<%=userId %>";
                                $.ajax({
                                    type	    : "POST",
                                    url         : "<%= approot %>/ReklameAjax?command=<%= Command.SAVE %>"+param,
                                    data        : $("#<%=FrmRekPeriode.FRM_NAME_REK_PERIODE%>").serialize(),
                                    dataType    : 'json',
                                    cache	    : false,
                                    success     : function(data){
                                        if(data.status ==  <%=cmd_response.SUCCES %>){
                                            sweetAlert("Berhasil "+aksi+" Data",1);
                                            $("#add-edit-modal").modal("hide");
                                            tbperioderek();
                                        }else{
                                            sweetAlert(""+data.msg,4);
                                        }
                                    },
                                    error : function(data){
                                    }
                               }).done(function(){
                               });
                           }else{
                                sweetAlert("Harap Lengkapi Data",3);
                           }
                        } else {
                            swal("Batal "+aksi+"");
                        }
                    });
                    
                });
                
                
                function btn_del_per_reklame(){//==delete periode
                    $(".btn_del_per_reklame").click(function (){
                        swal({
                            title: "Apakah Ingin Menghapus Data ?",
                            text: "",
                            icon: "warning",
                            buttons: true,
                            dangerMode: true,
                          })
                          .then((willDelete) => {
                            if (willDelete) {
                                var oidperiode = $(this).val();
                                var param = "&type_delete=delperiode&oidperiode="+oidperiode+"&userid=<%=userId %>";
                                $.ajax({
                                   type	    : "POST",
                                   url         : "<%= approot %>/ReklameAjax?command=<%= Command.DELETE %>"+param,
                                   data        : $("#<%=FrmRekPeriode.FRM_NAME_REK_PERIODE%>").serialize(),
                                   dataType    : 'json',
                                   cache	    : false,
                                   success     : function(data){
                                       if(data.status ==  <%=cmd_response.SUCCES %>){
                                           sweetAlert("Berhasil Hapus Data",1);
                                           $("#modal_add_edit_periode").modal("hide");
                                           $("#modal_rek_periode").modal("show");
                                           tbperioderek();
                                       }else{
                                           sweetAlert("Gagal Hapus Data",4);
                                       }
                                   },
                                   error : function(data){
                                   }
                              }).done(function(){
                              });
                            } else {
                              swal("Batal Menghapus");
                            }
                          });
                    });
                }
                
                //falidate
                function validate(data_in){
                    for(var i = 0 ;i<=data_in.length-1;i++){
                        if(data_in[i].val() == '' || data_in[i].val() == null){
                            data_in[i].focus();
                            return 1;
                            break;
                        }
                    }
                    return 0;
                }
                
                function sweetAlert(respon,icon){
                    var Icon = "";
                    if(icon == 1){
                        Icon = "success";
                    }else if(icon == 2){
                        Icon = "info";
                    }else if(icon == 3){
                        Icon = "warning";
                    }else if(icon == 4){
                        Icon = "error";
                    }
                    swal(respon, {
                        icon: Icon,
                    });
                }
                
            });
        </script>
    </body>
</html>
