<%@page import="com.dimata.wponline.form.abt.FrmABTMasterDetail"%>
<%@page import="com.dimata.cmd_response"%>
<%@page import="com.dimata.wponline.form.abt.FrmAbtMasterMain"%>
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
                        <h1 class="mt-2">TARIF AIR BAWAH TANAH</h1>
                        <div class="card mb-4 mt-4">
                            <div class="card-header">
                                <i class="fas fa-table mr-1"></i>
                                List Tarif Air Bawah Tanah
                            </div>
                            <form name="FRM_SEARCH" id="FRM_SEARCH" method="POST">
                                <!--untuk menu pencarian-->
                            </form>
                            <div class="col-lg-12 mt-4" id="menuprint">
                                <%if(userSession.checkPrivG1G2ObjCommand(AppObjInfo.G1_I_TAKSU,AppObjInfo.G2_MASTER_DATA,AppObjInfo.OBJ_MASTER_DATA, AppObjInfo.COMMAND_SUBMIT)){%>
                                <div style="float: right;margin-right: 10px">
                                    <button type="button" value="0,0" class="btn btn-outline-secondary btn-xl btnAbtPdam" id="btnAbtPdam">Tambah</button>
                                </div>
                                <%}%>
                            </div>
                            <div class="card-body">
                                <div class="table-responsive">
                                    <table class="table table-bordered" id="tbtarifabt" width="100%" cellspacing="0">
                                        <thead>
                                            <tr>
                                                <th>CREATE DATE</th>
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
        <div id="add-edit-modal" class="modal fade">
            <div class="modal-dialog modal-xl">
                <div class="modal-content">
                    <div class="modal-header">
                        <h4 class="modal-title">Tambah Tarif</h4>
                        <button type="button" class="close" data-dismiss="modal" aria-hidden="true">&times;</button>
                    </div>   
                        <div class="modal-body">
                            <div class="row">
                                <div class="col-md-12">
                                    <div class="box-body addAbtPdam" style="padding: 20px;">
                                        <form name="<%=FrmAbtMasterMain.FRM_NAME_ABT_MASTER_MAIN%>" id="<%=FrmAbtMasterMain.FRM_NAME_ABT_MASTER_MAIN%>">
                                        </form>
                                        <div id="oidate">
                                        </div>
                                        <div id="notif_edit"></div>
                                        <div id="table_abt"></div>
                                    </div>
                                </div>
                            </div>
                        </div>
                        <div class="modal-footer">
        <!--                    <input type="button" value="Simpan" id="btnsimpankatusaha" class="btn btn-success">
                            <button type="button" data-dismiss="modal" class="btn btn-danger">Tutup</button>-->
                        </div>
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
                
                //privilage save,edit delete
                function privilagetbtarifabt(){
                    <%if(userSession.checkPrivG1G2ObjCommand(AppObjInfo.G1_I_TAKSU,AppObjInfo.G2_MASTER_DATA,AppObjInfo.OBJ_MASTER_DATA, AppObjInfo.COMMAND_SUBMIT) != true){%>
                    $("#tbtarifabt #btndeleteparent").remove();
                    $("#tbtarifabt #btnAbtPdamSame").remove();
                    <%}%> 
                }
                
                tbtarifabt();
                function tbtarifabt(){
                    $('#tbtarifabt').dataTable({
                        "destroy"           : true,
                        "bJQueryUI"         : true,
                        "sPaginationType"   : "full_numbers",
                        "iDisplayLength"    :10,
                        "bServerSide"       : true,

                        "sAjaxSource"       : "<%= approot%>/AbtAjax?command=<%= Command.LOAD%>&table=1&user=0",
                        "aoColumns"         :   
                                            [
                                                {"sWidth" : "10%","bSearchable" : true, "bVisible" : true, "asSorting" : [ "desc" ] },
                                                //{"sWidth" : "10%","bSortable" : true },//1
                                                {"sWidth" : "10%","bSortable" : true }
                                            ],
                                "initComplete": function(settings, json) {
                                    mdlAbtpdam();
                                    add_same_data();
                                    deleteparent();
                                    privilagetbtarifabt();
                                },

                    });
                    $('#tbtarifabt').on( 'processing.dt', function ( e, settings, processing ) {
                        if(processing){
                            $('#tbtarifabt').hide();
                            $('#conLoading').show();
                        }else{
                            $('#tbtarifabt').show();
                            $('#conLoading').hide();
                        }
                    }).dataTable();
                }
                
                //privilage save,edit delete
                function privilage(){
                    <%if(userSession.checkPrivG1G2ObjCommand(AppObjInfo.G1_I_TAKSU,AppObjInfo.G2_MASTER_DATA,AppObjInfo.OBJ_MASTER_DATA, AppObjInfo.COMMAND_PRINT)){
                    %> $("#tabledata1 .editjsnusaha").remove();<%}%> 
                    <%if(userSession.checkPrivG1G2ObjCommand(AppObjInfo.G1_I_TAKSU,AppObjInfo.G2_MASTER_DATA,AppObjInfo.OBJ_MASTER_DATA, AppObjInfo.COMMAND_PRINT)){
                    %> $("#tabledata1 .btndeleteparent").remove();<%}%> 
                    <%if(userSession.checkPrivG1G2ObjCommand(AppObjInfo.G1_I_TAKSU,AppObjInfo.G2_MASTER_DATA,AppObjInfo.OBJ_MASTER_DATA, AppObjInfo.COMMAND_PRINT)){
                    %> $("#tabledata1 .btnAbtPdamSame").remove();<%}%> 
                }
                
                function mdlAbtpdam(){
                    $(".btnAbtPdam").click(function(){
                        var oidAbtPdam = $(this).val();
                        var oidparen = oidAbtPdam.split(',');

                        var jangkauan = $(this).data("jangkauan");
                        action_mdl_addedit(oidparen[1],jangkauan,oidparen[0]);
                    });
                }
                
                //add data yg sama beda jangkauan
                function add_same_data(){
                    $(".btnAbtPdamSame").click(function (){
                        var oidAbtPdam = $(this).val();
                        $('#add-edit-modal').modal({backdrop: 'static', keyboard: false});  
                        $('#add-edit-modal').modal("show");
                        $.ajax({
                            type	    : "POST",
                            url             : "<%= approot %>/AbtAjax?usahaid=&command=<%=Command.SUBMIT%>&type=addAbtpdam&typefrom=<%=cmd_response.ADD_DATA_SAME%>&oidAbtPdam="+oidAbtPdam+"",
                            cache	    : false,
                            success         : function(data){
                                $("#<%=FrmAbtMasterMain.FRM_NAME_ABT_MASTER_MAIN%>").html(data);
                                disabled_input();
                                $("#<%=FrmAbtMasterMain.fieldNames[FrmAbtMasterMain.FRM_FIELD_ABT_JANGKAUAN]%>").removeAttr('readonly');
                                $("#table_abt").html("");
                                save_abtdate();
                                $("#add_date_abtpdam").attr("data-idparent", "0");
                                $("#add_date_abtpdam").attr("data-samedate", "1");
                                $(".btndeletechild").hide();
                            },
                            error : function(data){
                                    alert(data);
                            }
                       }).done(function(){
                        });
                    });
                }
                function privilageModalEdt(){
                    $("#<%=FrmAbtMasterMain.FRM_NAME_ABT_MASTER_MAIN%> #btndeletechild").remove();
                    $("#<%=FrmAbtMasterMain.FRM_NAME_ABT_MASTER_MAIN%> #remove_disabled_abtpdam").remove();
                    $("#<%=FrmAbtMasterMain.FRM_NAME_ABT_MASTER_MAIN%> #add_date_abtpdam").remove();
                }
                
                //function show modal or add
                function action_mdl_addedit(oidAbtPdam,jangkauan,oidchild){
                    $('#add-edit-modal').modal({backdrop: 'static', keyboard: false});  
                    $('#add-edit-modal').modal("show");
                        $.ajax({
                            type	    : "POST",
                            url             : "<%= approot %>/AbtAjax?usahaid=&command=<%=Command.SUBMIT%>&type=addAbtpdam&oidAbtPdam="+oidchild+"&parentoid="+oidAbtPdam+"&jangkauan="+jangkauan,
                            cache	    : false,
                            success         : function(data){
                                $("#<%=FrmAbtMasterMain.FRM_NAME_ABT_MASTER_MAIN%>").html(data);
                                $(".modal-title").html("Tambah Tarif");
                                $("#table_abt").html("");
                                deletechild();
                                if(oidAbtPdam != 0){
                                    $(".modal-title").html("Edit Tarif");
                                    disabled_input();
                                    $("#add_date_abtpdam").html("Tambah");
                                    $("#add_date_abtpdam").attr("data-idparent", "0");
                                    $(".btndeletechild").show();
                                    $("#con_btn_remove").show();
                                    frm_add_abtpdam("","",jangkauan,oidAbtPdam);
                                }else{$("#add_date_abtpdam").attr("data-idparent", "1"); $(".btndeletechild").hide();}
                                save_abtdate();
                                will_update_date();
                                cancle_update();
                                update_date_abt();
                                privilage_action_mdl_addedit();
                                
                                <%if(userSession.checkPrivG1G2ObjCommand(AppObjInfo.G1_I_TAKSU,AppObjInfo.G2_MASTER_DATA,AppObjInfo.OBJ_MASTER_DATA, AppObjInfo.COMMAND_SUBMIT) != true){%>
                                privilageModalEdt();
                                <%}%>
                            },
                            error : function(data){
                                    alert(data);
                            }
                       }).done(function(){
                        });
                }
                 //privilage save,edit delete 
                function privilage_action_mdl_addedit(){
                    <%if(userSession.checkPrivG1G2ObjCommand(AppObjInfo.G1_I_TAKSU,AppObjInfo.G2_MASTER_DATA,AppObjInfo.OBJ_MASTER_DATA, AppObjInfo.COMMAND_SUBMIT) != true){%>
                    %> $("#add-edit-modal #remove_disabled_abtpdam").remove();<%}%> 
                    <%if(userSession.checkPrivG1G2ObjCommand(AppObjInfo.G1_I_TAKSU,AppObjInfo.G2_MASTER_DATA,AppObjInfo.OBJ_MASTER_DATA, AppObjInfo.COMMAND_SUBMIT) != true){%>
                    %> $("#add-edit-modal .btndeletechild").remove();<%}%> 
                    <%if(userSession.checkPrivG1G2ObjCommand(AppObjInfo.G1_I_TAKSU,AppObjInfo.G2_MASTER_DATA,AppObjInfo.OBJ_MASTER_DATA, AppObjInfo.COMMAND_SUBMIT) != true){%>
                    %> 
                        $("#add-edit-modal #add_date_abtpdam").remove();
                        $("#add-edit-modal #btn_save_date").remove();
                    <%}%> 
                }

                //disabled from input date
                function disabled_input(){
                    $("#<%=FrmAbtMasterMain.fieldNames[FrmAbtMasterMain.FRM_FIELD_ABT_JANGKAUAN]%>").attr('readonly', true); 
                    $("#<%=FrmAbtMasterMain.fieldNames[FrmAbtMasterMain.FRM_FIELD_START_DATE]%>").attr('readonly', true); 
                    $("#<%=FrmAbtMasterMain.fieldNames[FrmAbtMasterMain.FRM_FIELD_END_DATE]%>").attr('readonly', true); 
                }
                //remove will update date 
                function will_update_date(){
                    $("#remove_disabled_abtpdam").click(function (){
                        $("#<%=FrmAbtMasterMain.fieldNames[FrmAbtMasterMain.FRM_FIELD_ABT_JANGKAUAN]%>").removeAttr('readonly');
                        $("#<%=FrmAbtMasterMain.fieldNames[FrmAbtMasterMain.FRM_FIELD_START_DATE]%>").removeAttr('readonly');
                        $("#<%=FrmAbtMasterMain.fieldNames[FrmAbtMasterMain.FRM_FIELD_END_DATE]%>").removeAttr('readonly');
                        $("#con_btn_remove").hide();
                        $("#con_btn_update").show();
                        $("#add_date_abtpdam").prop('disabled', true);
                        $(".btn_edt_date").prop('disabled', true);
                        $(".btn_edit_tarif").prop('disabled', true);
                    });
                }
                //cancel update date
                function cancle_update(){
                    $("#cancleupdate_abtpdam").click(function (){
                        //set defaul from update
                        var oid = $("#edt_date").val();
                        var oidParent = $("#parentOid").val();
                        //alert(oid);
                        var jangkauan_oid = $("#edt_jangkau").val();
                        action_mdl_addedit(oidParent,jangkauan_oid,oid);
                        //disable and undisable
                        disabled_input();
                        $("#con_btn_remove").show();
                        $("#con_btn_update").hide();
                        $("#add_date_abtpdam").removeProp('disabled');
                        $(".btn_edt_date").removeProp("disabled");
                        $(".btn_edit_tarif").removeProp("disabled");
                    });
                }
                
                //tbh AbtPdam 
                function save_abtdate(){
                    $("#add_date_abtpdam").click(function (){
                        $("#modalloading").modal({backdrop: 'static',keyboard: false});
                        var paren = $(this).data("idparent");
                        var typeinput = $("#change_input").val();
                        var oidAbtPdam = $("#edt_date").val();
                        var samedate = $(this).data("samedate");
                        console.log($("#<%=FrmAbtMasterMain.FRM_NAME_ABT_MASTER_MAIN%>").serialize());
                        //$("#<%=FrmAbtMasterMain.fieldNames[FrmAbtMasterMain.FRM_FIELD_ABT_JANGKAUAN]%>").val($("#edt_jangkau").val());
                        $.ajax({
                            type: 'POST',
                            url: "<%= approot %>/AbtAjax?command=<%=Command.SAVE%>&oidAbtPdam="+oidAbtPdam+"&type=savenewabtpdam&parentdata="+paren+"&samedate="+samedate+"&typeinput="+typeinput,
                            data : $("#<%=FrmAbtMasterMain.FRM_NAME_ABT_MASTER_MAIN %>").serialize(),
                            cache	    : false,
                            dataType: 'json',
                            success: function(data) {
                                if(data.status ==  <%=cmd_response.SUCCES%>){
                                    swal("Berhasil Tambah Data", "", "success");
                                    $("#edt_date").val(""+data.dateoid);
                                    $("#edt_jangkau").val(""+data.oidjangkau);
                                    $("#add_date_abtpdam").html("Tambah");
                                    $("#add_date_abtpdam").attr("data-idparent", "0");
                                    $("#change_input").val("1");
                                    disabled_input();
                                    tbtarifabt();
                                    after_action_date("","");
                                }else if(data.status == <%=cmd_response.DATA_EXIST%>){
                                    swal("Data Sudah Ada", "", "info");
                                }
                            },error: function (data) {

                            }
                        }).done(function (){
                            $("#modalloading").modal("hide");
                        });
                    });
                }
                function after_action_date(oidtarif,oiddate){
                    var date = $("#edt_date").val();
                    var jangkau = $("#edt_jangkau").val();
                    frm_add_abtpdam(oidtarif,oiddate,jangkau,date);
                }
                
                function frm_add_abtpdam(oidtarif,oiddate,jangkau,date){
                    //alert(oiddate);
                     $("#table_abt").html("<center><img id='conLoading' src='../../images/loading01.gif'></center>");
                    $.ajax({
                        type	    : "POST",
                        url         : "<%= approot %>/AbtAjax?usahaid=&command=<%=Command.SUBMIT%>&type=addfromabtpdam&oidtarif="+oidtarif+"&oiddates="+oiddate+"&jangkau="+jangkau+"&date="+date,
                        cache	    : false,
                        success         : function(data){
                            $("#table_abt").html(data);
                            $(".modal-title").html("Tambah Tarif");
                            //add_new_range_abt();
                            //save and edit abt
                            edit_tarif();
                            edit_date();
                            save_date();
                            <%if(userSession.checkPrivG1G2ObjCommand(AppObjInfo.G1_I_TAKSU,AppObjInfo.G2_MASTER_DATA,AppObjInfo.OBJ_MASTER_DATA, AppObjInfo.COMMAND_PRINT)){%>
                            save_tarif();
                            <%}%>
                            add_trif();
                        },
                        error : function(data){
                                alert(data);
                        }
                   }).done(function(){
                    });
                }
                function edit_tarif(){
                    $(".btn_edit_tarif").click(function (){
                        <%if(userSession.checkPrivG1G2ObjCommand(AppObjInfo.G1_I_TAKSU,AppObjInfo.G2_MASTER_DATA,AppObjInfo.OBJ_MASTER_DATA, AppObjInfo.COMMAND_SUBMIT)){%>
                        var oidtarif = $(this).val();
                        after_action_date(oidtarif,"")
                        <%}%>
                    });
                }
                function edit_date(){
                    $(".btn_edt_date").click(function (){
                        <%if(userSession.checkPrivG1G2ObjCommand(AppObjInfo.G1_I_TAKSU,AppObjInfo.G2_MASTER_DATA,AppObjInfo.OBJ_MASTER_DATA, AppObjInfo.COMMAND_SUBMIT)){%>
                        var oiddate = $(this).val();
                        after_action_date("",oiddate);
                        <%}%>
                    });
                }
                
                function save_date(){
                    $("#btn_save_date").click(function (){
                        swal({
                            title: "Apakah Benar Ingin Mengubah Data ?",
                            text: "",
                            icon: "warning",
                            buttons: true,
                            dangerMode: true,
                          })
                          .then((willDelete) => {
                            if (willDelete) {
                              //console.log($("#<%=FrmAbtMasterMain.FRM_NAME_ABT_MASTER_MAIN%>_1").serialize());
                                $.ajax({
                                    type    : 'POST',
                                    url     : "<%= approot %>/AbtAjax?command=<%=Command.SAVE%>&type=edit_date",
                                    data    : $("#<%=FrmAbtMasterMain.FRM_NAME_ABT_MASTER_MAIN%>_1").serialize(),
                                    cache   : false,
                                    dataType: 'json',
                                    success: function(data) {
                                        if(data.status ==  <%=cmd_response.SUCCES %>){
                                            $("#notif_edit").show();
                                            $("#notif_edit").html("Berhasil Di Ubah");

                                        }else{
                                            $("#notif_edit").html("Gagal Di Ubah");
                                        }
                                    },error: function (data) {

                                    }
                                }).done(function (){
                                    setTimeout(function () {
                                        $("#notif_edit").hide();
                                    }, 10000);
                                    after_action_date("","");
                                });
                            } else {
                              swal("Batal Di Ubah");
                            }
                          });
                    });
                }
                
                function save_tarif(){
                    $("#<%=FrmABTMasterDetail.fieldNames[FrmABTMasterDetail.FRM_FIELD_ABT_TARIF]%>").focusout(function (){
                        swal({
                            title: "Apakah Benar Ingin Mengubah Data ?",
                            text: "",
                            icon: "warning",
                            buttons: true,
                            dangerMode: true,
                          })
                          .then((willDelete) => {
                            if (willDelete) {
                                //console.log($("#<%=FrmABTMasterDetail.FRM_NAME_ABT_MASTER_DETAIL%>").serialize());
                                 $.ajax({
                                    type    : 'POST',
                                    url     : "<%= approot %>/AbtAjax?command=<%=Command.SAVE%>&type=edit_tarif",
                                    data    : $("#<%=FrmABTMasterDetail.FRM_NAME_ABT_MASTER_DETAIL%>").serialize(),
                                    cache   : false,
                                    dataType: 'json',
                                    success: function(data) {
                                        if(data.status ==  <%=cmd_response.SUCCES %>){
                                            $("#notif_edit").show();
                                            $("#notif_edit").html("Berhasil Di Ubah");
                                            swal("Berhasil Di Ubah", "", "success");
                                        }else{
                                            $("#notif_edit").html("Gagal Di Ubah");
                                        }
                                    },error: function (data) {

                                    }
                                }).done(function (){
                                    setTimeout(function () {
                                        $("#notif_edit").hide();
                                    }, 10000);
                                    after_action_date("","");
                                });
                            } else {
                              swal("Batal Di Ubah");
                            }
                          });
                    });
                }
                
                //add tambah tarif
                function add_trif(){
                    $("#add_atarif").click(function (){
                        alert();
                    });
                }
                
                //update date
                function update_date_abt(){
                    $("#saveupdate_abtpdam").click(function (){
                        console.log($("#<%=FrmAbtMasterMain.FRM_NAME_ABT_MASTER_MAIN%>").serialize());
                        var oid = $("#edt_date").val();
                        var parentOid = $("#parentOid").val();
                        var jangkauan_oid = $("#<%=FrmAbtMasterMain.fieldNames[FrmAbtMasterMain.FRM_FIELD_ABT_JANGKAUAN]%>").val();
                        $.ajax({
                            type    : 'POST',
                            url     : "<%= approot %>/AbtAjax?command=<%=Command.SAVE%>&type=update_date&jangkauan_oid="+jangkauan_oid+"&parentOid="+parentOid,
                            data    : $("#<%=FrmAbtMasterMain.FRM_NAME_ABT_MASTER_MAIN%>").serialize(),
                            cache   : false,
                            dataType: 'json',
                            success: function(data) {
                                if(data.status ==  <%=cmd_response.SUCCES %>){
                                    $("#notif_edit").show();
                                    swal("Berhasil Di Ubah", "", "success");
                                    action_mdl_addedit(oid,jangkauan_oid,oid);
                                    tbtarifabt();
                                }else if(data.status ==  <%=cmd_response.DATA_EXIST %>){
                                    alert("Jangkauan Sudah Terpaik Di Tanggal Yang Berbeda");
                                }else{
                                    $("#notif_edit").html("Gagal Di Ubah");
                                }
                            },error: function (data) {

                            }
                        }).done(function (){
                            setTimeout(function () {
                                $("#notif_edit").hide();
                            }, 10000);

                        });
                    });
                }
                
                //delete parent
                function deleteparent(){
                    $(".btndeleteparent").click(function (){
                        var oidparentdel = $(this).val();
                        //alert(oidparentdel);
                        swal({
                            title: "Apakah Anda Ingin Menghapus Data?",
                            text: "",
                            icon: "warning",
                            buttons: true,
                            dangerMode: true,
                          })
                          .then((willDelete) => {
                            if (willDelete) {
                                $.ajax({
                                    type    : 'POST',
                                    url     : "<%= approot %>/AbtAjax?command=<%=Command.DELETE%>&type_del=parent&oidparentdel="+oidparentdel,
                                    data    : $("#<%=FrmAbtMasterMain.FRM_NAME_ABT_MASTER_MAIN%>").serialize(),
                                    cache   : false,
                                    dataType: 'json',
                                    success: function(data) {
                                        if(data.status ==  <%=cmd_response.SUCCES %>){
                                            swal("Berhasil Menghapus Data", {
                                                icon: "success",
                                              });
                                            tbtarifabt();
                                        }else{
                                            swal("Gagal Menghapus Data", {
                                                icon: "error",
                                            });
                                        }
                                    },error: function (data) {

                                    }
                                }).done(function (){
                                });
                            } else {
                              swal("Menghapus Data Di Batalkan");
                            }
                        });
                    });
                }
                
                //delete child and tarif
                function deletechild(){
                    $(".btndeletechild").click(function (){
                        var oidjangkau = $("#edt_jangkau").val();
                        var oidparent = $(this).val();
                        swal({
                            title: "Apakah Anda Ingin Menghapus Data?",
                            text: "",
                            icon: "warning",
                            buttons: true,
                            dangerMode: true,
                          })
                          .then((willDelete) => {
                            if (willDelete) {
                                $.ajax({
                                    type    : 'POST',
                                    url     : "<%= approot %>/AbtAjax?command=<%=Command.DELETE%>&type_del=child&oidparentdel="+oidparent+"&jangkauan="+oidjangkau,
                                    data    : $("#<%=FrmAbtMasterMain.FRM_NAME_ABT_MASTER_MAIN%>").serialize(),
                                    cache   : false,
                                    dataType: 'json',
                                    success: function(data) {
                                        if(data.status ==  <%=cmd_response.SUCCES %>){
                                            swal("Berhasil Menghapus Data", {
                                                icon: "success",
                                              });
                                            $('#add-edit-modal').modal("hide");
                                            tbtarifabt();
                                        }else{
                                            swal("Gagal Menghapus Data", {
                                                icon: "error",
                                            });
                                        }
                                    },error: function (data) {

                                    }
                                }).done(function (){
                                });
                            } else {
                              swal("Menghapus Data Di Batalkan");
                            }
                        });
                    });
                }
            });
        </script>
    </body>
</html>
