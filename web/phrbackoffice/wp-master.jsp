<%@page import="com.dimata.wpupload.ajax.PelaporanPajakHandler"%>
<%@page import="org.json.JSONObject"%>
<%@page import="org.json.JSONArray"%>
<%@page import="com.dimata.common.entity.system.PstSystemProperty"%>
<%@page import="com.dimata.common.entity.system.SystemProperty"%>
<%@page import="com.dimata.saras.entity.admin.AppObjInfo"%>
<%@page import="com.dimata.wpupload.entity.esptpd.PstESPTPD"%>
<%@page import="com.dimata.wpupload.entity.esptpd.ESPTPD"%>
<%@page import="com.dimata.webclient.AppSetting"%>
<%@page import="com.dimata.qdep.form.FRMQueryString"%>
<%@page import="com.dimata.gui.jsp.ControlCombo"%>
<%@page import="java.util.Calendar"%>
<%@page import="com.dimata.util.Command"%>
<%@page import="com.dimata.util.Formater"%>
<%@page import="java.util.Date"%>
<%@page import="com.dimata.wpupload.form.esptpd.FrmESPTPD"%>
<%@page import="com.dimata.wpupload.form.wpnamabadan.FrmNamaBadan"%>
<%@page import="com.dimata.wpupload.form.wpnamabadan.FrmSubjenisusaha"%>
<%@page import="com.dimata.wpupload.entity.wpuser.PstAppUserWP"%>
<%@page import="com.dimata.wpupload.entity.wpnamabadan.PstNamaBadan"%>
<%@page import="com.dimata.wpupload.entity.wpnamabadan.NamaBadan"%>
<%@page import="java.util.Vector"%>
<%@page import="com.dimata.saras.entity.admin.PstAppUser"%>
<!--kadek-->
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
        <title>Data Wajip Pajak | <%=appName%></title>
        <link href="<%=approot%>/imgcompany/tabanan.png" rel="shortcut icon" />
        <link href="css/styles.css" rel="stylesheet" />
        <link href="https://cdn.datatables.net/1.10.20/css/dataTables.bootstrap4.min.css" rel="stylesheet" crossorigin="anonymous" />
        
    </head>
    <%
        int iCommand = FRMQueryString.requestCommand(request);
        String msgaction = FRMQueryString.requestString(request, "msgaction");    
        String actionmsg = FRMQueryString.requestString(request, "actionmsg");    
        String submitrespon = FRMQueryString.requestString(request, "submitrespon");    
        String masaPajakRespon = FRMQueryString.requestString(request, "masapajaklapor");
        String tahunPajakRespon = FRMQueryString.requestString(request, "tahunpajaklapor");
        String npwpdRespon = FRMQueryString.requestString(request, "npwpdpajaklapor");
        String messageStringRespon = FRMQueryString.requestString(request, "messageStringRespon");
        String noNpwpd = FRMQueryString.requestString(request, ""+FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_NPWPD]);
        long badanId = FRMQueryString.requestLong(request, "badanId");
        Vector listNamaBadan = new Vector(1,1);
        Vector listESPTPD = new Vector (1,1);

        ESPTPD esptpd = new ESPTPD();
        NamaBadan namaBadan = new NamaBadan();

        listNamaBadan = PstNamaBadan.listJoin(0, 0, 
                "viewUser."+PstAppUserWP.fieldNames[PstAppUserWP.FLD_USER_ID]+"='"+ noNpwpd +"'", "");

        listESPTPD = PstESPTPD.listJoin(0, 0, 
                "viewUser."+PstAppUserWP.fieldNames[PstAppUserWP.FLD_USER_ID]+"='"+ noNpwpd +"'", "");

        if(listNamaBadan.size() != 0){
            namaBadan = (NamaBadan) listNamaBadan.get(0);
        }

        if(listESPTPD.size() != 0){
            esptpd = (ESPTPD) listESPTPD.get(0);
        }

        boolean submitResponUpload=false;
        if(submitrespon.equals("ok")){
            submitResponUpload=true;
        }

        Calendar cal = Calendar.getInstance();
        cal.setTime(new Date());
        int month = cal.get(Calendar.MONTH);
        String monthDisplay = "";
        int currentYear =  cal.get(Calendar.YEAR);//Calendar.getInstance().get(Calendar.YEAR);
        if(month==0){
            monthDisplay=""+12;
            month=12;
            currentYear=currentYear-1;
        }else{
            if(month<10){
                monthDisplay="0"+month;
            }else{
                monthDisplay=""+month;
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
        
        SystemProperty systemProperty = new SystemProperty();
        Vector listViewSysProp = PstSystemProperty.list(0, 0, "`SYSPROP_ID`=504404721178747099", ""); 
        systemProperty = (SystemProperty) listViewSysProp.get(0);
        
        String Dthistory = userName+","+userId;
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
                        <h1 class="mt-4">Data Wajib Pajak</h1>
                        <br>
                        <div class="card mb-4">
                            <div class="card-header">
                                <i class="fas fa-table mr-1"></i>
                                Data Wajib Pajak
                            </div>
                            <form name="FRM_SEARCH" id="FRM_SEARCH" method="POST">
                                <div class="col-lg-9" id="menuSearch">
                                    <div class="row">
                                        <div class="col-sm-3">
                                            <div class="input-group mt-4">
                                                <span  class="input-group-text">Jenis Pajak</span >
                                                <select id="schJenisPajak" style="float: left"  name="schJenisPajak" class="form-control searchData" >
                                                </select>
                                            </div>
                                        </div>
                                        <div class="col-sm-3">
                                            <div class="input-group mt-4">
                                                <span  class="input-group-text">Tahun Daftar</span >
                                                <select id="schtahun" style="float: left"  name="schtahun" class="form-control searchData" >
                                                </select>
                                            </div>
                                        </div>
                                    </div>
                                    <div class="row">
                                        <div class="col-sm-3">
                                            <div class="input-group mt-4">
                                                <span  class="input-group-text">Kabupaten</span >
                                                <select id="schkabupaten" style="float: left"  name="schkabupaten" class="form-control searchData" >
                                                </select>
                                            </div>
                                        </div>
                                        <div class="col-sm-3">
                                            <div class="input-group mt-4">
                                                <span  class="input-group-text">Kecamatan</span >
                                                <select id="schkecamatan" style="float: left"  name="schkecamatan" class="form-control searchData" >
                                                </select>
                                            </div>
                                        </div>
                                        <div class="col-sm-3">
                                            <div class="input-group mt-4">
                                                <span  class="input-group-text">Kelurahan</span >
                                                <select id="schkelurahan" style="float: left"  name="schkelurahan" class="form-control searchData" >
                                                </select>
                                            </div>
                                        </div>
                                    </div>
                                </div>
                            </form>
                            <hr>
                            <div class="col-lg-12" id="menuprint">
                                <% if(userSession.checkPrivG1G2ObjCommand(AppObjInfo.G1_I_TAKSU,AppObjInfo.G2_DATA_WAJIB_PAJAK,AppObjInfo.OBJ_WAJIP_PAJAK, AppObjInfo.COMMAND_SUBMIT)){ %>
                                <div>
                                    <div style="float: right;margin-right:10px">
                                        
                                            <!--use modal-->
                                            <button style="" type="button" value="0" class="btn btn-outline-secondary btn-sm pull-left btnUbahBadan2" >Tambah Wajib Pajak</button>
                                            <!--
                                            <a href="tambah-wp-new.jsp">
                                                <button style="" type="button" value="0" class="btn btn-outline-secondary btn-sm pull-left" >Tambah Wajib Pajak</button> id="btnTambahWP">
                                            </a>-->
                                    </div>
                                </div>
                                <%}%>
                                <% if(userSession.checkPrivG1G2ObjCommand(AppObjInfo.G1_I_TAKSU,AppObjInfo.G2_DATA_WAJIB_PAJAK,AppObjInfo.OBJ_WAJIP_PAJAK, AppObjInfo.COMMAND_PRINT)){ %>
                                <div style="float: right;margin-right: 10px">
                                    <button style="" type="button" value="0" class="btn btn-outline-secondary btn-sm pull-left printExcle" >Export Excel</button> <!--id="btnTambahWP">-->
                                </div>
                                <div style="float: right;margin-right: 10px">
                                    <button style="" type="button" value="0" class="btn btn-outline-secondary btn-sm pull-left printPdf" >Print Pdf</button> <!--id="btnTambahWP">-->
                                </div>
                                <div style="float: right;margin-right: 10px">
                                    <button style="margin-left: 10px;display: none" type="button" value="0" class="btn btn-sm btn-outline-secondary printSemuaDataKepemilikan">Print Semua Data Kepemilikan</button>
                                </div>
                                <%}%>
                            </div>
                            <div class="card-body">
                                <div class="table-responsive">
                                    <table class="table table-bordered" style="font-size:  14px" id="tabledatalist" width="100%" cellspacing="0">
                                        <thead>
                                            <tr>
                                                <th>NPWPD</th>
                                                <th>NAMA USAHA</th>
                                                <th>ALAMAT</th>
                                                <th>JENIS USAHA</th>
                                                <th>JENIS PAJAK</th>
                                                <th>STATUS</th>
                                                <th>AKSI</th>
                                            </tr>
                                        </thead>
                                    </table>
                                </div>
                            </div>
                            <center><img style="display: none" id="conLoading" src="../images/loading01.gif"></center>
                        </div>
                    </div>
                </main>
                <%@include file="../footer.jsp" %>
            </div>
        </div>
        <div id="add-edit-modal" class="modal fade">
            <div class="modal-dialog modal-xl">
                <div class="modal-content">
                    <div class="modal-header">
                        <button type="button" class="close" data-dismiss="modal" aria-hidden="true">&times;</button>
                        <h4 class="modal-title">Tambah Wajib Pajak</h4>
                    </div>
                    <form id="<%= FrmNamaBadan.FRM_NAME_NAMABADAN %>" enctype="multipart/form-data">
                        <input type="hidden" name="FRM_FIELD_DATA_FOR" id="generaldatafor">
                        <input type="hidden" name="command" value="<%= Command.SAVE %>">      
<!--                        <div class="modal-body" class="box-body addedit_wp">
                        </div>-->
                        <div class="modal-footer">
                            <input type="button" value="Simpan" id="btnSimpanWP" class="btn btn-success">
                            <button type="button" data-dismiss="modal" class="btn btn-danger">Tutup</button>
                        </div>
                    </form>
                </div>
            </div>
        </div>
        
        <!-- modal untuk report -->
        <div id="reportSPT"  class="modal fade modals" tabindex="-1" style="width: 100%">
            <div class="modal-dialog modal-xl">
                <div class="modal-content">
                    <div class="modal-header">
                        <button type="button" class="close" data-dismiss="modal" aria-hidden="true">&times;</button>
                        <h4 class="modal-title"></h4>
                    </div>
                    <div class="modal-body" >
                        <iframe id="iniiframe" style="zoom:0.60" width="99.6%" height="920" frameborder="0"></iframe>
                    </div>
                    <div class="modal-footer">
                        <button type="button" data-dismiss="modal" class="btn btn-danger">Tutup</button>
                    </div>
                </div>
            </div>
        </div>

        <div id="add-edit-modal2" class="modal fade">
            <div class="modal-dialog modal-xl">
                <div class="modal-content">
                    <div class="modal-header">
                        <h4 class="modal-title" id="title-addedt">Tambah Usaha</h4>
                        <button type="button" class="close" data-dismiss="modal" aria-hidden="true">&times;</button>
                    </div>
                    <form id="<%= FrmNamaBadan.FRM_NAME_NAMABADAN %>_2" enctype="multipart/form-data">
                        <input type="hidden" name="FRM_FIELD_DATA_FOR" id="generaldatafor">
                        <input type="hidden" name="command" value="<%= Command.SAVE %>">
                        <div class="modal-body">
                            <div class="box-body addedit_usaha">

                            </div>
                        </div>
                        <div class="modal-footer addeditWp">
                            <input type="button" value="Simpan" id="btnSimpanUsaha" class="btn btn-success">
                            <button type="button" data-dismiss="modal" class="btn btn-danger">Tutup</button>
                        </div>
                    </form>
                </div>
            </div>
        </div>

        <div id="list-modal" class="modal fade" style="width: 90%;left: 0;margin-left: 5%;">
            <div class="modal-dialog">
                <div class="modal-content">
                    <div class="modal-header">
                        <button type="button" class="close" data-dismiss="modal" aria-hidden="true">&times;</button>
                        <h4 class="modal-title">Daftar Usaha</h4>
                    </div>
        <!--            <form id="FRM_LIST_USAHA" enctype="multipart/form-data">-->
                        <input type="hidden" name="FRM_FIELD_DATA_FOR" id="generaldatafor">
                        <div class="modal-body">
                            <div class="row">
                                <div class="col-md-12">
                                    <div class="box-body list_usaha">

                                    </div>
                                </div>
                            </div>
                        </div>
                        <div class="modal-footer">
                            <!--<input type="button" value="Tambah" id="btnTambahUsaha" class="btn btn-success">-->
                            <button type="button" data-dismiss="modal" class="btn btn-danger">Tutup</button>
                        </div>
        <!--	    </form>-->
                </div>
            </div>
        </div>

        <div id="loadSystem" class="modal fade" tabindex="-1">
            <div class="modal-dialog">
                <div class="modal-content">
                    <div class="modal-header">
                        <button type="button" class="close" data-dismiss="modal" aria-hidden="true">&times;</button>
                        <h4 class="modal-title">Mohon Menunggu</h4>
                    </div>
                    <div class="modal-body">
                        <div id="loadSystem"></div>
                    </div>
                    <div class="modal-footer">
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
        <script src="../styles/sweetalert.js"></script>
        <script src="../styles/mask.js"></script>
        <script type="text/javascript">
            <%if(actionmsg.equals("true")){%>
                swal("", "Berhasil <%=msgaction%> Data", "success")
                .then((value) => {
                    location.href="wp-master.jsp";
                });
            <%}else if(actionmsg.equals("false")){%>
                swal("", "Gagal", "error")
                .then((value) => {
                    location.href="wp-master.jsp";
                });
            <%}%>
            //falidasi npwpd
            $(".addedit_wp").on("keyup","#<%=FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_NPWPD]%>",function(){
                $("#<%=FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_NPWPD]%>").mask('<%=systemProperty.getValue()%>');
            });
            //falidasi nik
            $(".addedit_wp").on("keyup","#<%=FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_NO_IDENTITAS]%>",function(){
                $("#<%=FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_NO_IDENTITAS]%>").mask('0000000000000000');
            });

            //change reg status
            function validasinpwpd(){
                var npwpdno = $("#<%=FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_NPWPD]%>").val();
                var oid = $("#getOid").val();
                if(oid == 0){
                    $.ajax({
                        type	    : "POST",
                        url             : "<%= approot %>/NamaBadanAjax?command=89",
                        data	    :   {
                                          "npwpddata" : npwpdno
                                        },
                        cache	    : false,
                        dataType: 'json',
                        success    : function(data){
                            var validate = data.validate;
                            if(validate == "already"){
                                swal("","NPWPD Sudah Terdaftar","info");
                                $("#btnSimpanWP").attr('disabled', true);
                                return false;
                            }else{
                                $("#btnSimpanWP").attr('disabled', false);
                            }
                        }
                    });
                }
            }

            function jenisPajak(){
                //$(".divjenisusaha").hide();
                $("#<%=FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_KODE_JENIS_WP]%>").change(function (){
                     $(".divjenisusaha").hide();
                     $("#<%=FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_TARIF] %>").attr("readonly","readonly");
                    var jenisPajak = $("#<%=FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_KODE_JENIS_WP]%>").val();
                    if(jenisPajak==<%=AppSetting.TYPE_REPORT_PHR%> || jenisPajak==<%=AppSetting.TYPE_REPORT_ABT %> || jenisPajak==<%=AppSetting.TYPE_REPORT_PENERANGAN_JALAN%> || jenisPajak==<%=AppSetting.TYPE_REPORT_PARKIR %>){
                        $(".divjenisusaha").show();
                    }else{
                        if(jenisPajak==<%=AppSetting.TYPE_REPORT_REKLAME%>){
                            $(".divjenisusaha").show();
                            $("#<%=FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_TARIF] %>").attr('readonly', true); 
                        }else{
                            $("#<%=FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_TARIF] %>").removeAttr("readonly");
                            $("#FRM_FIELD_TARIF").val("0.0");
                        }
                    }
                });
            }

            //change jenis usaha
            function jenisusaha(){
                var data = $("#<%=FrmSubjenisusaha.fieldNames[FrmSubjenisusaha.FRM_FIELD_NAMA]%>").val();
                if(data == 0){
                    $("#<%=FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_JENIS_USAHA]%>").hide();
                }
                $("#<%=FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_JENIS_USAHA]%>").show();
                $.ajax({
                    type	    : "POST",
                    url	    : "<%= approot %>/NamaBadanChildAjax?command=98",
                    data	    :   {
                                        "datasub" : data
                                    },
                    cache	    : false,
                    dataType    : 'json',
                    success     : function(dataAjax){
                        var subusaha = dataAjax.iTotalRecords;
                        if(data == 8){
                            $("#<%=FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_JENIS_USAHA]%>").html(""+subusaha);
                            subjenisusaha();
                        }else{
                           $("#<%=FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_JENIS_USAHA]%>").html("<option value='0'>-- Pilih --</option>"+subusaha);
                        }
                    },
                    error : function(data){
                            alert(data);
                    }
               }).done(function(){
                    //changeKel();
                });
            }

            //chage sub usaha
            function subjenisusaha(){
                var data  = $("#<%=FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_JENIS_USAHA]%>").val();
                var oidParent = $("#<%= FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_BADAN_ID] %>").val();
                var typeLapor = $("#<%=FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_KODE_JENIS_WP]%>").val();
                $.ajax({
                    type	    : "POST",
                    url	    : "<%= approot %>/NamaBadanChildAjax?command=98",
                    data	    :   {
                                        "datasub" : data,
                                        "gettarif" : "true",
                                        "badanId" : oidParent,
                                        "typeLapor" : typeLapor
                                    },
                    cache	    : false,
                    dataType    : 'json',
                    success     : function(data){
                        var tarif = data.iTotalRecords;
                        $("#<%=FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_TARIF]%>").val(""+tarif+".0");
                    },
                    error : function(data){
                            alert(data);
                    }
               }).done(function(){
                    //changeKel();
                });

            }
            
            //cretae npwpd
            function createNpwpd(){
                $("#<%=FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_JABATAN]%>").attr('readonly', true); 
                $("#<%=FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_ABT_JENIS]%>").attr('readonly', true);
                var typeLapor = $("#<%=FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_KODE_JENIS_WP]%>").val();
                var kdKec = $("#<%=FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_KECAMATAN]%>").val();
                var kdKel = $("#<%=FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_KELURAHAN]%>").val();

                var oidParent = $("#<%= FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_BADAN_ID] %>").val();
                var oidChild = $("#<%=FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_PARENT_ID]%>").val();

        //        alert(typeLapor);
                if(typeLapor == <%=AppSetting.TYPE_REPORT_ABT%> ){
                    $(".divabttipe").show();
                    $("#<%=FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_ABT_JENIS]%>").removeAttr("readonly");
                    $(".divabttipe").show();
                    $(".divjabatan").hide();
                }else if(typeLapor == <%=AppSetting.TYPE_REPORT_REKLAME%> ){
                    $(".inJabatan").show();
                    $("#<%=FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_JABATAN]%>").removeAttr("readonly");
                    $(".divabttipe").hide();
                    $(".divjabatan").show();
                }else if(typeLapor == <%=AppSetting.TYPE_REPORT_PHR %> ){
                    $(".divjabatan").hide();
                    $(".divabttipe").hide();
                }else if(typeLapor == <%=AppSetting.TYPE_REPORT_PARKIR %> ){
                    $(".divjabatan").hide();
                    $(".divabttipe").hide();
                }else{
                    $(".divabttipe").hide();
                    $(".inJabatan").hide();
                }

                //alert(typeLapor+","+kdKec+","+kdKel);
                if(oidParent == 0 || oidChild == 0){
                    $.ajax({
                          type	    : "POST",
                          url	    : "<%= approot %>/NamaBadanAjax?command=<%=Command.CREATE_NPWPD%>",
                          data	    : {"typeLapor":typeLapor,
                                           "kdKec":kdKec,
                                           "kdKel":kdKel
                                        },
                          cache	    : false,
                          success    : function(data){
                              $("#<%=FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_NPWPD]%>").val(data);
                          },
                          error : function(data){
                                  alert(data);
                          }
                     }).done(function(){
                     });
                }
            }

            $(document).ready(function(){
                loadTableUsaha();
                var approot = $("#approot").val();
                var command = $("#command").val();

                var oid = null;

                function privilage(){
                    //privilage save,edit delete
                    <%if(userSession.checkPrivG1G2ObjCommand(AppObjInfo.G1_I_TAKSU,AppObjInfo.G2_DATA_WAJIB_PAJAK,AppObjInfo.OBJ_WAJIP_PAJAK, AppObjInfo.COMMAND_PRINT) != true){
                    %> $("#tabledatalist #menu1").remove();<%
                        }if(userSession.checkPrivG1G2ObjCommand(AppObjInfo.G1_I_TAKSU,AppObjInfo.G2_DATA_WAJIB_PAJAK,AppObjInfo.OBJ_WAJIP_PAJAK, AppObjInfo.COMMAND_DELETE) != true){
                    %> $("#tabledatalist .btnUbahBadan2").remove();<%
                        }if(userSession.checkPrivG1G2ObjCommand(AppObjInfo.G1_I_TAKSU,AppObjInfo.G2_DATA_WAJIB_PAJAK,AppObjInfo.OBJ_WAJIP_PAJAK, AppObjInfo.COMMAND_UPDATE) != true){
                    %> $("#tabledatalist .deleteWp").remove();<%}%>
                }

                //change reg status
                function changeRegStatus(){
                    $(".<%=FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_REG_STATUS]%>").change(function (){
                    var regStatusVal = $(this).val();
                        swal({
                            title: "Pemberitahuan",
                            text: "Apakah Anda Yakin Merubah Status ?",
                            icon: "info",
                            buttons: true,
                              dangerMode: true,
                        })
                        .then((willSave) => {
                            if (willSave){
                                    $.ajax({
                                        type	    : "POST",
                                        url             : "<%= approot %>/NamaBadanAjax?command=<%=Command.CHANGE_REG_STATUS%>&Dthistory=<%=Dthistory%>",
                                        data	    :   {
                                                          "regStatusVal" : regStatusVal
                                                        },
                                        cache	    : false,
                                        dataType: 'json',
                                        success    : function(data){
                                            if(data.Status == '<%=Command.UPDATE_SUCCES %>'){
                                                location.href="wp-master.jsp?actionmsg='true'&msgaction='"+data.Respon+"'";
                                            }else{
                                                alert(data.Status);
                                                location.href="wp-master.jsp?actionmsg='false'";
                                            }
                                        }
                                    });
                                }else{
                                swal("Merubah Status Di Batalkan");
                            }
                        })
                    });
                }

                //MODAL OPTIONS SETTING
                $("#reportSystem").modal({
                    backdrop : "static",
                    keyboard : false,
                    show : false
                });

                function loadTable2(){
                    $('#tabledata2').dataTable({
                        "destroy": true,
                        "bJQueryUI" : true,
                        "sPaginationType" : "full_numbers",
                        "iDisplayLength": 10,
                        "bProcessing" : true,
                        "bServerSide" : true,

                        "sAjaxSource" : "<%= approot%>/NamaBadanAjax?command=<%= Command.LOAD%>&table=1&user=0",
                        "aoColumns" :   [{"bSearchable" : true, "bVisible" : true, "asSorting" : [ "asc" ] },
                                        {"sWidth" : "25%","bSortable" : true },//1
                                        {"sWidth" : "10%","bSortable" : true },//2
                                        {"sWidth" : "35%","bSortable" : true },//3
                                        {"sWidth" : "10%","bSortable" : true },//4
                                        {"sWidth" : "10%","bSortable" : true },//5
                                        {"sWidth" : "10%","bSortable" : false}//6
                                        ],
                                "initComplete": function(settings, json) {
                                },
                                "fnDrawCallback": function( oSettings ) {
                                    listUsaha();
                                    tambahUsaha();
                                    ubahWP();
                                }  
                    });
                } 

                function loadTableUsaha(){
                    oid = 0;
                    var data = $("#FRM_SEARCH").serialize()+"&jnsUserPjk=<%=jnsPjk%>";
                    $('#tabledatalist').dataTable({
                        "destroy"       : true,
                        "bJQueryUI"     : true,
                        "iDisplayLength": 10,
                        "bServerSide"   : true,
                        "bAutoWidth"    : false,
                        "sAjaxSource"   : "<%= approot%>/NamaBadanChildAjax?command=<%= Command.LOAD%>&table=1&user=<%=userId%>&oidParent="+oid+"&"+data,
                        "aoColumns"     :   
                                        [
                                            {"bSearchable" : true, "sWidth" : "2%", "bVisible" : true, "asSorting" : [ "asc" ] },
                                            {"sWidth" : "10%","bSortable" : true },//1
                                            {"sWidth" : "10%","bSortable" : true },//2
                                            {"sWidth" : "10%","bSortable" : true },//3
                                            {"sWidth" : "2%","bSortable" : true },//4
                                            {"sWidth" : "2%","bSortable" : true },//5
                                            {"sWidth" : "10%","bSortable" : true }//6
                                        ],
                                "initComplete": function(settings, json) {
                                },
                                "fnDrawCallback": function( oSettings ) {
                                    ubahUsaha();
                                    changeRegStatus();
                                    PrintSk();
                                    hapusWp();
                                    privilage();
                                }  
                    });
                    $('#tabledatalist').on( 'processing.dt', function ( e, settings, processing ) {
                        if(processing){
                            $('#tabledatalist').hide();
                            $('#conLoading').show();
                        }else{
                            $('#tabledatalist').show();
                            $('#conLoading').hide();
                        }
                    }).dataTable();
                } 

                function PrintSk(){
                    $('.PrintSk').click(function(){
                        var OidBadan = $(this).val(); 
                        var TypePajak = $(this).data("typepajak");
                        var TypeSk = $(this).data('typesk');
                        
                        
                        $('#reportSPT').modal({show:true});
                        $('#map').toggle();
                        var parameter = OidBadan + ' ' + TypePajak + ' ' + TypeSk;
                        $('#map').toggle();
                        $('iframe').attr({"src":'<%= approot %>/<%=folder%>/PrintNamaBadan.jsp?param='+parameter+''});

                        $('#map').toggle();
                    });
                }

                //GET PERIOD DUE DATE ON LOAD
                function loadTempo(){
                    var masaPajak = parseInt($("#<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_MASA_PAJAK] %>").val());
                    var tahunPajak = parseInt($("#<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_TAHUN_PAJAK] %>").val());
                    var months = ["Januari", "Februari", "Maret", "April", "Mei", "Juni", "Juli", "Agustus","September","Oktober", "November", "Desember"];
                    var displayMasaPajak = "";
                    //alert(masaPajak+" - "+tahunPajak)
                    if(masaPajak > 11){
                        displayMasaPajak = months[0];
                        tahunPajak = tahunPajak+1;
                    }else{
                        displayMasaPajak = months[masaPajak];
                        tahunPajak = tahunPajak;
                    }
                    $("#jatuh_tempo").val("15 "+ displayMasaPajak + " "+tahunPajak);

                    $("#<%= FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_NPWPD] %>").focus();
                }
                loadTempo();


                //GET PERIOD DUE DATE ON MASA PAJAK OR TAHUN CHANGED
                $(".period").change(function(){
                    loadTempo();
                })

                $(".inputform").on('keydown', function(event) {
                    if (event.which == 13 ) {
                       if(this.name=="<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_JUMLAM_OMZET] %>"){
                          // alert("1");
                           $("#<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_JUMLAM_SERVICE] %>").focus();

                       }else if(this.name=="<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_JUMLAM_SERVICE] %>"){
                           //alert("2");
                           $("#<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_KETERANGAN] %>").focus();

                       }else if(this.name=="<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_KETERANGAN] %>"){
                          // alert("3");
                            $("#btnSimpan").focus();
                       }
                    }
                });

                //CALCULATION AMOUNT OF PAJAK
                $(".calPajak").on('keyup', function(event) {
                    var sumPajak = 0;
                    var mustPaid = 0;
                    var omset = parseFloat($("#<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_JUMLAM_OMZET] %>").val());
                    var tarif = parseFloat($("#<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_TARIF] %>").val());
                    var serviceTax = parseFloat($("#<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_SERVICE_TAX] %>").val());
                    var jumlahService = parseFloat($("#<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_JUMLAM_SERVICE] %>").val());

                    //alert("omser "+omset);
                    if(isNaN(omset)){
                        omset=0
                    }

                    if(isNaN(jumlahService)){
                        jumlahService=0;
                        serviceTax=0;
                    }else{
                        serviceTax=Math.round((jumlahService*tarif)/100);
                    }

                    sumPajak = Math.round((omset*tarif)/100);

                    /*if(isNaN(serviceTax)){
                        serviceTax=0;
                    }else{
                        jumlahService=Math.round((serviceTax*tarif));
                    }*/

                    mustPaid = Math.round(sumPajak+serviceTax);

                    $("#<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_SERVICE_TAX] %>").val(serviceTax);
                    $("#<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_JUMLAH_PAJAK] %>").val(sumPajak);
                    $("#<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_HARUS_DIBAYAR] %>").val(mustPaid);
                });


                //DUPLICATE VALUE OF KODE LOKASI AND RELOCATE TO ANOTHER FIELD
                $("#<%= FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_KD_LOKASI] %>").keyup(function(){
                   var valueGet = $(this).val();
                   $("#<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_KODE_LOKASI] %>").val(valueGet);
                });


                function resetForm(){
                    $("#<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_KODE_LOKASI] %>").val("");
                    $("#<%= FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_KD_LOKASI] %>").val("");
                    $("#sublokasi").val("");
                    $("#<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_MASA_PAJAK] %>").val("<%= monthDisplay %>");
                    $("#<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_TAHUN_PAJAK] %>").val("<%= currentYear %>");
                    loadTempo();
                    $("#<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_JUMLAM_OMZET] %>").val("");
                    $("#<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_JUMLAH_PAJAK] %>").val("");
                    $("#<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_SERVICE_TAX] %>").val("");
                    $("#<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_HARUS_DIBAYAR] %>").val("");
                    $("#<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_KETERANGAN] %>").val("");

                }

                $("#simpanBadan").click(function(){
                    var datadibayar=$("#<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_HARUS_DIBAYAR] %>").val();
                    if (confirm('Total pajak yang harus di laporkan : Rp.'+datadibayar+' ?')) {  
                        var error = false;

                        if(error == false){
                            //alert(noWP);
                            $("#simpanBadan").attr({"value":"Mohon Tunggu...","disabled":true});
                            $.ajax({
                                  type	    : "POST",
                                  url	    : "<%= approot %>/NamaBadanAjax",
                                  data	    : $("#frm_namabadan").serialize(),
                                  cache	    : false,
                                  success    : function(data){
                                      $("#simpanBadan").removeAttr("disabled").attr({"value":"Simpan"});
                                  },
                                  error : function(data){
                                          alert(data);
                                  }
                             }).done(function(){
                                 var msgString = $("#msgString").val();
                                 if(msgString != "EXIST"){
                                    resetForm(); 
                                }
                             });
                        }
                    }  
                    return false;
                });

                //SAVE DATA
                $("#btnSimpan").click(function(){
                    //buatkan konfirmasi apakah data sudah benar
                    var dataomzet = parseFloat($("#<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_JUMLAM_OMZET] %>").val());
                    var dataservice = parseFloat($("#FRM_FIELD_E_JUMLAM_SERVICE").val());
                    var dataketerangan = $("#FRM_FIELD_E_KETERANGAN").val();
                    var noWP = $("#<%= FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_NPWPD] %>").val();
                    var fileupload = $("#fileupload").val();
                    alert("dataomzet "+dataomzet);
                    if(isNaN(dataomzet)){
                        alert("dataomzet 1"+dataomzet);
                        alert("Nilai data omzet belum di input, silahkan input terlebih dahulu");
                        $("#<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_JUMLAM_OMZET] %>").focus();
                        return false;
                    }
                    if(isNaN(dataservice)){
                            alert("Nilai data service belum di input, silahkan input terlebih dahulu");
                            $("#FRM_FIELD_E_JUMLAM_SERVICE").focus();
                            return false; 
                    }
                    if(dataketerangan==""){
                        alert("Keterangan belum di isi, silahkan isi terlebih dahulu");
                        $("#<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_KETERANGAN] %>").focus();
                        return false;
                    }


                    var datadibayar=$("#<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_HARUS_DIBAYAR] %>").val();
                    if (confirm('Total pajak yang harus di laporkan : Rp.'+datadibayar+' ?')) {  
                        var error = false
                        var masaPajak = $("#<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_MASA_PAJAK] %>").val();
                        var tahunPajak = $("#<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_TAHUN_PAJAK] %>").val();
                        var comparePeriod = tahunPajak+""+masaPajak;
                        var currentPeriod = <%= Formater.formatDate(new Date(),"yyyyMM") %>;

                        if(currentPeriod <= comparePeriod){
                            error = true;
                            var getErrorMessage = $("#errorMessage").html();
                            $("#reportMessage").html(getErrorMessage).show();
                            $("#reportSystem").modal("show");
                        }
                        if(error == false){
                            //alert(noWP);
                            $("#btnSimpan").attr({"value":"Mohon Tunggu...","disabled":true});
                            $.ajax({
                                  type	    : "POST",
                                  url	    : "<%= approot %>/PelaporanPajakHandler?user="+noWP,
                                  data	    : $("#FRM_NAME_ESPTPD").serialize(),
                                  cache	    : false,
                                  success    : function(data){
                                      $("#btnSimpan").removeAttr("disabled").attr({"value":"Simpan"});
                                      $("#reportMessage").html(data).show();
                                      $("#loadSystem").modal("show");
                                      $("#frm_upload_document").append(data);
                                      $('#frm_upload_document').submit();
                                      //$("#reportSystem").modal("show");
                                  },
                                  error : function(data){
                                          alert(data);
                                  }
                             }).done(function(){
                                 var msgString = $("#msgString").val();
                                 if(msgString != "EXIST"){
                                    resetForm(); 
                                }
                             });
                        }
                    }  
                    return false;
                });

                $(".showhide").click(function(){
                    var caret = $(this).find(".icon-caret-down").length;
                    if(caret > 0){
                        $(this).html("<i class='icon icon-caret-right' style='margin-left:0px;'></i>");
                    }else{
                        $(this).html("<i class='icon icon-caret-down' style='margin-left:0px;'></i>");
                    }
                    $(this).parents(".widget").find(".showhidecontent").slideToggle();
                });
                var width = $(window).width();
                if(width < 768){
                    $(".showhidecontent").hide();
                    $(".showhide").html("<i class='icon icon-caret-right' style='margin:0px;'></i>");
                    $("#pelaporanpajak").parent().find(".showhide").html("<i class='icon icon-caret-down' style='margin:0px;'></i>");
                    $("#pelaporanpajak").show();
                }

                loadTable2();

                function listUsaha(){
                    //alert("ok");
                    $('.btnListUsaha').click(function(){
                        //alert("masuk bang");
                        oid = $(this).val();
                       // alert(""+oid);
                        command = $("#command").val();

                        $.ajax({
                            type	    : "POST",
                            url	    : "<%= approot %>/NamaBadanChildAjax?command=<%=Command.LIST%>&oidParent="+oid,
                            data	    : "",
                            cache	    : false,
                            success    : function(data){
                                //alert("SUKSES : "+data);
                                $(".list_usaha").html(data);
                            },
                            error : function(data){
                                    alert(data);
                            }
                       }).done(function(){
                            $('#list-modal').modal({show:true});
                            loadTableUsaha();

                        });
                    });
                }

                function tambahUsaha(){
                    //alert("ok");
                    $('.btnTambahUsaha').click(function(){
                        //alert("masuk bang");
                        oid = $(this).val();
                       // a         lert(""+oid);
                        command = $("").val();

                        $.ajax({
                            type	    : "POST",
                            url	    : "<%= approot %>/NamaBadanChildAjax?command="+command+"&oidParent="+oid,
                            data	    : "",
                            cache	    : false,
                            success    : function(data){
                                //alert("SUKSES : "+data);
                                $(".addedit_usaha").html(data);
                                $("#FRM_FIELD_JENIS_USAHA").hide();
                            },
                            error : function(data){
                                    alert(data);
                            }
                       }).done(function(){
                            $("#title-addedt").html("Tambah Badan");
                            $("#add-edit-modal2").modal({backdrop: 'static', keyboard: false});
                            $('#add-edit-modal2').modal({show:true});
                            changeKec();
                            simpanUsaha();
                        });
                    });
                }
                
                function ubahUsaha(){
                    $('.btnUbahBadan2').click(function (){
                        $(".addeditWp").show();
                        tmt();
                        oid = $(this).val();
                        var oidparent = $(".btnUbahBadan2").attr("data-oid");
                        var dataAcvtion = $(this).attr("data-action");
                        command = $("#command").val();
                        $.ajax({
                            type        : "POST",
                            url         : "<%= approot %>/NamaBadanChildAjax?badanId="+oid+"&command=<%=Command.EDIT%>&oidParent="+oid+"",
                            data	: $("#<%= FrmNamaBadan.FRM_NAME_NAMABADAN %>_2").serialize(),
                            cache       : false,
                            success     : function(data){
                                //alert("SUKSES : "+data);
                                $(".addedit_usaha").html(data);
                                $(".divjabatan").hide();
                                $(".divabttipe").hide();
                                if(dataAcvtion=='detail'){
                                    disabledFrom();
                                }
                                var jenisPajak = $("#<%=FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_KODE_JENIS_WP]%>").val();
                                if(jenisPajak==<%=AppSetting.TYPE_REPORT_PHR%> || jenisPajak==<%=AppSetting.TYPE_REPORT_ABT %> || jenisPajak==<%=AppSetting.TYPE_REPORT_PENERANGAN_JALAN%> || jenisPajak==<%=AppSetting.TYPE_REPORT_PARKIR %>){
                                    $("#divjenisusaha").show();
                                }else{
                                    if(jenisPajak==<%=AppSetting.TYPE_REPORT_REKLAME%>){
                                        $(".divjenisusaha").show();
                                        $(".divjabatan").show();
                                        $("#<%=FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_TARIF] %>").attr('readonly', true); 
                                    }else{
                                        $("#<%=FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_TARIF] %>").removeAttr("readonly");
                                        $("#FRM_FIELD_TARIF").val("0.0");
                                    }
                                }
                                 if(jenisPajak == <%=AppSetting.TYPE_REPORT_ABT%>){
                                    $(".divAbt").show();
                                }else{
                                    $(".divAbt").hide();
                                }
                                var oidParent = $("#<%= FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_BADAN_ID] %>").val();

                                if(oidParent==0){
                                   $("#<%=FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_TMT] %>").val(tmt());
                                   $("#<%=FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_CREATE_DATE] %>").val(dateNow());
                                }
                            },
                            error : function(data){
                                    alert(data);
                            }
                       }).done(function(){
                            if(dataAcvtion=='detail'){
                                $("#title-addedt").html("Detail Wajip Pajak");
                            }else if(oid!=0){
                                $("#title-addedt").html("Edit Wajip Pajak");
                                changeKel();
                                changeKec();
                                changekelu();
                            }else{
                                $("#title-addedt").html("Tambah Wajip Pajak");
                            }
                            $("#list-modal").modal("hide");
                            $("#add-edit-modal2").modal({backdrop: 'static', keyboard: false});
                            $('#add-edit-modal2').modal({show:true});
                            changeKec();
                            simpanUsaha();
                            jenisPajak();
                        });

                    });
                }

                function tmt(){
                    var tmtDate = "";
                    var d = new Date();
                    var bulan = d.getMonth();
                    var tahun = d.getFullYear();

                    if((bulan+1)>11){
                        tmtDate = ""+(parseInt(tahun)+1)+"-01-01";
                    }else{
                        var bulann = "";
                        var bulan = parseInt(bulan)+2;
                        if(bulan<11){
                            bulann = "0"+bulan;
                        }else{
                            bulann = bulan;
                        }
                        tmtDate = ""+tahun+"-"+bulann+"-01";
                    }
        //            alert(tmtDate);
                    return tmtDate;
                }
                function dateNow(){
                    var tmtDate = "";
                    var d = new Date();
                    var bulan = d.getMonth();
                    var tahun = d.getFullYear();

                    if((bulan+1)>11){
                        tmtDate = ""+(parseInt(tahun)+1)+"-01-01";
                    }else{
                        var bulann = "";
                        var bulan = parseInt(bulan)+1;
                        if(bulan<11){
                            bulann = "0"+bulan;
                        }else{
                            bulann = bulan;
                        }
                        tmtDate = ""+tahun+"-"+bulann+"-01";
                    }
        //            alert(tmtDate);
                    return tmtDate;
                }

                function disabledFrom(){
                    $("#<%=FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_KODE_JENIS_WP]%>").attr("disabled","disabled");
                    $("#<%=FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_NAMA]%>_WP").attr("disabled","disabled");
                    $("#<%=FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_NAMA_BADAN]%>").attr("disabled","disabled");
                    $("#<%=FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_EMAIL]%>").attr("disabled","disabled");
                    $("#<%=FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_NO_TELEPON]%>").attr("disabled","disabled");
                    $("#<%=FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_ALAMAT]%>").attr("disabled","disabled");
                    $("#<%=FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_ALAMAT_USAHA]%>").attr("disabled","disabled");
                    $("#<%=FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_KABUPATEN]%>").attr("disabled","disabled");
                    $("#<%=FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_KECAMATAN]%>").attr("disabled","disabled");
                    $("#<%=FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_KELURAHAN]%>").attr("disabled","disabled");
                    $("#<%=FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_NO_IJIN] %>").attr("disabled","disabled");
                    $("#<%=FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_TAHUN_BEROPERASI]%>").attr("disabled","disabled");
                    $("#<%=FrmSubjenisusaha.fieldNames[FrmSubjenisusaha.FRM_FIELD_NAMA]%>").attr("disabled","disabled");
                    $("#<%=FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_JENIS_USAHA]%>").attr("disabled","disabled");
                    $("#<%=FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_ABT_JENIS]%>").attr("disabled","disabled");
                    $("#<%=FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_STATUS_USAHA]%>").attr("disabled","disabled");
                    $("#<%=FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_KETERANGAN]%>").attr("disabled","disabled");
                    $(".<%=FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_REG_STATUS]%>").attr("disabled","disabled");
                    $(".addeditWp").hide();
                }

                function simpanUsaha(){
                    $('#btnSimpanUsaha').click(function(){
                        var jenisPajak = $("#<%=FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_KODE_JENIS_WP]%>").val();
                        if($("#FRM_FIELD_KODE_JENIS_WP").val()=="0"){
                            //alert("Nama Badan Masih Kosong");
                            swal("", "Jenis Pajak Masih Kosong", "info");
                        }else if($("#FRM_FIELD_NAMA_BADAN").val()==""){
                            //alert("Nama Badan Masih Kosong");
                            swal("", "Nama Badan Masih Kosong", "info");
                        }else if($("#FRM_FIELD_EMAIL").val()==""){
                            //alert("Email Masih Kosong");
                            swal("", "Email Masih Kosong", "info");
                        }else if($("#FRM_FIELD_NO_TELEPON").val()==""){
                            //alert("No Telepon Masih Kosong");
                            swal("", "No Telepon Masih Kosong", "info");
                        }else if($("#FRM_FIELD_ALAMAT_USAHA").val()==""){
                            //alert("Alamat Usaha Masih Kosong");
                            swal("", "Alamat Usaha Masih Kosong", "info");
                        }else if($("#FRM_FIELD_KABUPATEN").val()=="0"){
                            //alert("Kabupaten Masih Kosong");
                            swal("", "Kabupaten Masih Kosong", "info");
                        }else if($("#FRM_FIELD_KECAMATAN").val()=="0"){
                            //alert("Kecamatan Masih Kosong");
                            swal("", "Kecamatan Masih Kosong", "info");
                        }else if($("#FRM_FIELD_KELURAHAN").val()=="0"){
                            //alert("Kelurahan Masih Kosong");
                            swal("", "Kelurahan Masih Kosong", "info");
                        }else if($("#FRM_FIELD_TAHUN_DAFTAR").val()==""){
                            //alert("Tahun Daftar Masih Kosong");
                            swal("", "Tahun Daftar Masih Kosong", "info");
                        }else if($("#FRM_FIELD_NO_IJIN").val()==""){
                            //alert("No Ijin Masih Kosong");
                            swal("", "No Ijin Masih Kosong", "info");
                        }else if($("#FRM_FIELD_TAHUN_BEROPERASI").val()==""){
                            //alert("Tahun Beroprasi Masih Kosong");
                            swal("", "Tahun Beroprasi Masih Kosong", "info");
                        }else if($("#FRM_FIELD_JENIS_USAHA").val()=="0" && jenisPajak == "<%=AppSetting.TYPE_REPORT_PHR%>"){
                            //alert("Jenis Usaha Masih Kosong");
                            swal("", "Jenis Usaha Masih Kosong", "info");
                        }else if($("#FRM_FIELD_NAMA").val()=="0"){
                            //alert("Sub Jenis Usaha Masih Kosong");
                            swal("", "Sub Jenis Usaha Masih Kosong", "info");
                        }else if($("#FRM_FIELD_TARIF").val()==""){
                            //alert("Tarif Masih Kosong");
                            swal("", "Tarif Masih Kosong", "info");
                        }else if($("#FRM_FIELD_NAMA_USAHA").val()=="0"){
                            //alert("Tarif Masih Kosong");
                            swal("", "Jenis Usaha Masih Kosong", "info");
                        }else if($("#FRM_FIELD_JENIS_USAHA").val()=="0"){
                            //alert("Tarif Masih Kosong");
                            swal("", "Sub Jenis Usaha Masih Kosong", "info");
                        }else{
                            swal({
                                title: "Pemberitahuan",
                                text: "Apakah Anda Ingin Menyimpan Data ?",
                                icon: "info",
                                buttons: true,
                                  dangerMode: true,
                            })
                            .then((willSave) => {
                                if (willSave){
                                    //alert("ok");
                                    var oidParent = $("#<%= FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_BADAN_ID] %>").val();
                                    var oidChild = $("#<%=FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_PARENT_ID]%>").val();
                                    $.ajax({
                                        type	    : "POST",
                                        url	    : "<%= approot %>/NamaBadanAjax?badanId="+oidParent+"&oidChild="+oidChild+"&username=<%=userName%>&userid=<%=userId%>&typein='newwp'",//"<%// approot %>/NamaBadanChildAjax?badanId="+oid+"&username=<%//userName%>&userid=<%//userId%>&typein='wp'",
                                        data	    : $("#<%= FrmNamaBadan.FRM_NAME_NAMABADAN %>_2").serialize(),
                                        cache	    : false,
                                        dataType: 'json',
                                        success    : function(data){
                                            if(data.msgaction == '<%=Command.INSERT_SUCCES%>'){
                                                location.href="wp-master.jsp?actionmsg='true'&msgaction='Menambah'";
                                                $("#add-edit-modal2").modal("hide");
                                            }else if(data.msgaction == '<%=Command.UPDATE_SUCCES %>'){
                                                location.href="wp-master.jsp?actionmsg='true'&msgaction='Mengubah'";
                                                $("#add-edit-modal2").modal("hide");
                                            }else{
                                                swal(data.msgaction);
                                                //location.href="wp-master.jsp?actionmsg='false'";
                                            }
                                        },
                                        error : function(data){
                                                alert(data);
                                        }
                                   }).done(function(){
                                    }); 
                                }else{
                                    swal("Simpan Data Di Batalkan");
                                }
                            })
                        }
                    });
                }

                $('#btnTambahWP').click(function(){
                    command = $("#command").val();

                    $.ajax({
                        type	    : "POST",
                        url	    : "<%= approot %>/NamaBadanAjax?command="+command+"&username=<%=userName%>&userid=<%=userId%>",
                        data	    : "",
                        cache	    : false,
                        success    : function(data){
                            //alert("SUKSES : "+data);
                            $(".addedit_wp").html(data);
                        },
                        error : function(data){
                                alert(data);
                        }
                   }).done(function(){
                        $('#add-edit-modal').modal({show:true});
                        changeKec();
                        simpanWP();
                    });
                });

                function ubahWP(){
                    $(".btnUbahWP").click(function(){
                        //alert("mantap");
                        oid = $(this).val();
                        //alert(oid);

                        $.ajax({
                            type	    : "POST",
                            url	    : "<%= approot %>/NamaBadanAjax?badanId="+oid+"&command=<%=Command.EDIT%>",
                            data	    : $("#<%= FrmNamaBadan.FRM_NAME_NAMABADAN %>").serialize(),
                            cache	    : false,
                            success    : function(data){
                                $(".addedit_wp").html(data);
                            },
                            error : function(data){
                                    alert(data);
                            }
                       }).done(function(){
                            $('#add-edit-modal').modal("show");
                            $("#<%=FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_NPWPD]%>").attr('readonly', true);
                            changeKec();
                            simpanWP();
                            //$("#add-edit-modal").modal("hide");
                            //loadTable2();
                        });
                    });
                }

                function simpanWP(){
                    $('#btnSimpanWP').click(function(){
                        var npwpdno = $("#<%=FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_NPWPD]%>").val();
                        var oid = $("#getOid").val();
                        if(oid == 0){
                            $.ajax({
                                type	    : "POST",
                                url             : "<%= approot %>/NamaBadanAjax?command=89",
                                data	    :   {
                                                  "npwpddata" : npwpdno
                                                },
                                cache	    : false,
                                dataType: 'json',
                                success    : function(data){
                                    var validate = data.validate;
                                    if(validate == "already"){
                                        swal("","NPWPD Sudah Terdaftar","info");
                                        $("#btnSimpanWP").attr('disabled', true);
                                        return false;
                                    }else{
                                        $("#btnSimpanWP").attr('disabled', false);
                                        prosessimpan();
                                    }
                                }
                            });
                        }else{
                            prosessimpan();
                        }
                    });
                }
                function prosessimpan(){
                    //alert("ok");
                    var length = $("#<%=FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_NO_IDENTITAS]%>").val().length;

                    if($("#FRM_FIELD_NPWPD").val() == ""){
                        //alert("NPWPD Masih Kosong");
                        swal("", "NPWPD Masih Kosong", "info");
                        return false;
                    }else if( length != 16 ){
                        swal("","NIK harus 16 digit","info");
                        return false;
                    }else if($("#FRM_FIELD_NO_IDENTITAS").val() == ""){
                        //alert("NIK Masih Kosong");
                        swal("", "NIK Masih Kosong", "info");
                        return false;
                    }else if($("#FRM_FIELD_NAMA").val() == ""){
                        //alert("Nama Wajib Pajak Masih Kosong");
                        swal("", "Nama Wajib Pajak Masih Kosong", "info");
                        return false;
                    }else if($("#FRM_FIELD_NO_TELEPON").val() == ""){
                        //alert("No Telepon Masih Kosong");
                        swal("", "No Telepon Masih Kosong", "info");
                        return false;
                    }else if($("#FRM_FIELD_ALAMAT").val() == ""){
                        //alert("Alamat Masih Kosong");
                        swal("", "Alamat Masih Kosong", "info");
                        return false;
                    }else if($("#FRM_FIELD_KABUPATEN").val() == "0"){
                        //alert("Kabupaten Masih Kosong");
                        swal("", "Kabupaten Masih Kosong", "info");
                        return false;
                    }else if($("#FRM_FIELD_KECAMATAN").val() == "0"){
                        //alert("Kecamatan Masih Kosong");
                        swal("", "Kecamatan Masih Kosong", "info");
                        return false;
                    }else if($("#FRM_FIELD_KELURAHAN").val() == "0"){
                        //alert("Kelurahan Masih Kosong");
                        swal("", "Kelurahan Masih Kosong", "info");
                        return false;
                    }else{
                        oid = $("#getOid").val();
                        $.ajax({
                            type	    : "POST",
                            url	    : "<%= approot %>/NamaBadanAjax?badanId="+oid+"&username=<%=userName%>&userid=<%=userId%>&typein='newwp'",
                            data	    : $("#<%= FrmNamaBadan.FRM_NAME_NAMABADAN %>").serialize(),
                            cache	    : false,
                            dataType   : 'json',
                            success    : function(data){
                                if(data.msgaction == '<%=Command.INSERT_SUCCES%>'){
                                    location.href="wp-master.jsp?actionmsg='true'&msgaction='Menambah'";
                                }else if(data.msgaction == '<%=Command.UPDATE_SUCCES %>'){
                                    location.href="wp-master.jsp?actionmsg='true'&msgaction='Mengubah'";
                                }else{
                                    location.href="wp-master.jsp?actionmsg='false'";
                                }
                            },
                            error : function(data){
                                    alert(data);
                            }
                       }).done(function(){
                            //$('#add-edit-modal').modal({show:false});
                            $("#add-edit-modal").modal("hide");
                            loadTable2();
                        });
                    }
                }

                function changeKec(){
                    $('#<%= FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_KABUPATEN]%>').change(function(){
                        var kabId = $("#<%= FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_KABUPATEN] %>").val();
                       // alert(kabId);

                        $.ajax({
                            type	    : "POST",
                            url	    : "<%= approot %>/NamaBadanAjax?kabId="+kabId+"&command=99",
                            data	    : "",
                            cache	    : false,
                            success    : function(data){
                                $(".ctrl_kec").html(data);
                            },
                            error : function(data){
                                    alert(data);
                            }
                       }).done(function(){
                            changeKel();
                        });

                    });
                }

                function changeKel(){
                    $('#<%= FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_KECAMATAN]%>').change(function(){
                    var kecId = $("#<%= FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_KECAMATAN] %>").val();
                   // alert(kecId);

                    $.ajax({
                        type	    : "POST",
                        url	    : "<%= approot %>/NamaBadanAjax?kecId="+kecId+"&command=99",
                        data	    : "",
                        cache	    : false,
                        success    : function(data){
                            $(".ctrl_kel").html(data);
                            changekelu();
                        },
                        error : function(data){
                                alert(data);
                        }
                   }).done(function(){
                    });

                });
                }

                function changekelu(){
                    $('#<%= FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_KELURAHAN]%>').change(function(){
                        var kecId = $("#<%= FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_KECAMATAN] %>").val();
                        var kelId = $("#<%= FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_KELURAHAN] %>").val();
            //            alert();
            //              alert(kecId +","+ kelId);

                        $.ajax({
                            type	    : "POST",
                            url	    : "<%= approot %>/NamaBadanAjax?kecIdBanjar="+kecId+"&kelIdBanjar="+kelId+"&command=109",
                            data	    : "",
                            cache	    : false,
                            success    : function(data){
                                $(".ctrl_banjar").html(data);
                            },
                            error : function(data){
                                    alert(data);
                            }
                       }).done(function(){
                        });

                    });
                }

                //dropdown jenis Pajak dwJenisPajak
                jenisPajak();
                function jenisPajak(){
                    $.ajax({
                        type        : "POST",
                        url         : "<%= approot %>/PelaporanPajakHandler?command=<%=PelaporanPajakHandler.DROP_DOWN_JNS_PJK%>&usrJnsPjk=<%=jnsPjk%>",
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
                
                dwTahun();
                function dwTahun(){
                    $.ajax({
                        type	    : "POST",
                        url	    : "<%= approot %>/NamaBadanChildAjax?command=<%=Command.SHOW_DROP_DOWN%>&typeDropDown=103",
                        data	    : "",
                        cache	    : false,
                        success    : function(data){
                            $("#schtahun").html(data);
                        },
                        error : function(data){
                                alert(data);
                        }
                    }).done(function(){
                    });
                }
                kabupaten();
                function kabupaten(){
                    $.ajax({
                        type	    : "POST",
                        url	    : "<%= approot %>/NamaBadanChildAjax?command=<%=Command.SHOW_DROP_DOWN%>&typeDropDown=kabupaten",
                        data	    : "",
                        cache	    : false,
                        success    : function(data){
                            $("#schkabupaten").html(data);
                        },
                        error : function(data){
                                alert(data);
                        }
                    }).done(function(){
                    });
                }
                
                //list kecamatan
                $("#schkabupaten").change(function (){
                    kecamatan();
                });
                kecamatan();
                function kecamatan(){
                    var datasend = "command=<%=Command.SHOW_DROP_DOWN%>&typeDropDown=kecamatan";
                    $.ajax({
                        type	    : "POST",
                        url	    : "<%= approot %>/NamaBadanChildAjax?"+datasend,
                        data	    : $("#FRM_SEARCH").serialize(),
                        cache	    : false,
                        success    : function(data){
                            $("#schkecamatan").html(data);
                            kelurahan();
                        },
                        error : function(data){
                                alert(data);
                        }
                    }).done(function(){
                    });
                }
                
                //list kelurahan
                $("#schkecamatan").change(function (){
                    kelurahan();
                });
                kelurahan();
                function kelurahan(){
                    var datasend = "command=<%=Command.SHOW_DROP_DOWN%>&typeDropDown=kelurahan";
                    $.ajax({
                        type	    : "POST",
                        url	    : "<%= approot %>/NamaBadanChildAjax?"+datasend,
                        data	    : $("#FRM_SEARCH").serialize(),
                        cache	    : false,
                        success    : function(data){
                            $("#schkelurahan").html(data);
                        },
                        error : function(data){
                                alert(data);
                        }
                    }).done(function(){
                    });
                }
                
                
                $("#menuSearch").on("change",".searchData",function(){
                    var idPajak = $("#schJenisPajak").val();
                    loadTableUsaha();
                    $(".printSemuaDataKepemilikan").hide();
                    if(idPajak == <%=AppSetting.TYPE_REPORT_REKLAME%> ){
                        $(".printSemuaDataKepemilikan").show();
                    }
                });
                
                $("#menuprint").on("click",".printExcle",function(){
                    var data = $("#FRM_SEARCH").serialize();

                    var myWindow = window.open("print/listWp_excle.jsp?"+data, "MsgWindow", "toolbar=no, scrollbars=yes, resizable=yes, top=50, left=500, width=500, height=500");
                    if (window.focus) 
                     {
                       myWindow.focus();
                     }
                });
                $("#menuprint").on("click",".printPdf",function(){
                    var data = $("#FRM_SEARCH").serialize();
                    
                    var myWindow = window.open("<%=approot%>/printListWp?"+data,"",'scrollbars=yes,status=yes,width=750,height=600,resizable=yes');
                    if (window.focus) 
                     {
                       myWindow.focus();
                     }
                });
                
                 $("#menuprint").on("click",".printSemuaDataKepemilikan",function (){
                    var myWindow = window.open("print/dataKepemilikanReklame.jsp?", "MsgWindow", "toolbar=no, scrollbars=yes, resizable=yes, top=50, left=500, width=500, height=500");
                    if (window.focus) 
                     {
                       myWindow.focus();
                     }
                });

                function hapusWp(){
                    $(".deleteWp").click(function (){
                         swal({
                                title: "Pemberitahuan",
                                text: "Apakah Anda Ingin Menghapus Data ?",
                                icon: "info",
                                buttons: true,
                                  dangerMode: true,
                            })
                            .then((willSave) => {
                            if (willSave){
                                var oidWp = $(this).val();
                                var npwpd = $(this).data("npwpd");
                                $.ajax({
                                    type        : "POST",
                                    url         : "<%= approot %>/NamaBadanChildAjax?command=<%=Command.DELETE %>&action=1",
                                    data        : {
                                                    "oidWp"     : oidWp,
                                                    "npwpd"     : npwpd,
                                                    "user"      : "<%=userName%>",
                                                    "userid"    : "<%=userId%>"
                                                  },
                                    cache       : false,
                                    dataType    : 'json',
                                    success     : function(data){
                                        if(data.status != 1){
                                            loadTableUsaha();
                                        }
                                        swal("", data.respon, "info");
                                    },
                                    error : function(data){
                                            alert(data);
                                    }
                                }).done(function(){
                                });
                            }else{
                                swal("Hapus Data Di Batalkan");
                            }
                        })
                    });
                }
            });
            function wajibAngka(evt) {
                var charCode = (evt.which) ? evt.which : event.keyCode
                if (charCode > 31 && (charCode < 48 || charCode > 57))
                return false;
            }
        </script>      
    </body>
</html>
