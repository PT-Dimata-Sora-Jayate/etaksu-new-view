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

<%@ include file = "../main/javainit.jsp" %>
<%@ include file = "../main/checkuser.jsp" %>
<%@include file="menu/menuactive.jsp" %>
<%
    abt = "active";
    abtChild = "show";
%>
<!DOCTYPE html>
<html lang="en">
    <head>
        <meta charset="utf-8" />
        <meta http-equiv="X-UA-Compatible" content="IE=edge" />
        <meta name="viewport" content="width=device-width, initial-scale=1, shrink-to-fit=no" />
        <meta name="description" content="" />
        <meta name="author" content="" />
        <title>Laporan Abt | <%=appName%></title>
        <link href="<%=approot%>/imgcompany/tabanan.png" rel="shortcut icon" />
        <link href="css/styles.css" rel="stylesheet" />
        <link href="https://cdn.datatables.net/1.10.20/css/dataTables.bootstrap4.min.css" rel="stylesheet" crossorigin="anonymous" />
        
    </head>
    <%
        Calendar cal = Calendar.getInstance();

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

        //bulan
        String monthDisplay = "";
        int month = cal.get(Calendar.MONTH) + 1;
        if(month==0){
            monthDisplay=""+12;
            month=12;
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

        //tahun
        int limitYearFind = Integer.valueOf(PstSystemProperty.getValueByName("LIMIT_FIND_BY_YEAR"));
        int currentYear =  cal.get(Calendar.YEAR);
        Vector years_key = new Vector(1,1);
        Vector years_value = new Vector(1,1);
        for(int i=currentYear-limitYearFind;i<=currentYear;i++){
            years_key.add(""+i);
            years_value.add(""+i);
        }
        
        Date current = new Date();
        SimpleDateFormat frmt = new SimpleDateFormat("yyyy-MM-dd");
        String date = frmt.format(current);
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
                        <h1 class="mt-2">KETETAPAN ABT</h1>
                        <div class="card mb-4 mt-4">
                            <div class="card-header">
                                <i class="fas fa-table mr-1"></i>
                                List Ketetapan ABT
                            </div>
                            <form name="FRM_SEARCH" id="FRM_SEARCH" method="POST">
                                <div class="col-lg-10" id="menuSearch">
                                    <div class="row">
                                        <div class="col-sm-3">
                                            <div class="input-group mt-4">
                                                <span  class="input-group-text">Sorting</span >
                                                <select id="typeSearch" style="float: left" name="typeSearch" class="form-control searchData">
                                                    <option value="0">--  Tampil Semua   --</option>
                                                    <option value="1" selected>--  Per Hari   --</option>
                                                    <option value="2">--  Per Bulan  --</option>
                                                    <option value="3">--  Per Tahun  --</option>
                                                    <option value="4">--  Jatuh Tempo  --</option>
                                                </select>
                                            </div>
                                        </div>
<!--                                        <div class="col-sm-4">
                                            <div class="form-group input-group-sm d-flex  mt-4 mb-0">
                                                <label class="col-sm-6">Jenis Pajak</label>
                                                <select id="schJenisPajak" style="float: left"  name="schJenisPajak" class="form-control searchData" >
                                                </select>
                                            </div>
                                        </div>-->
                                        <div class="col-sm-3">
                                            <div class="input-group mt-4">
                                                <span  class="input-group-text">Abt Jenis</span >
                                                <select id="schAbtJenis" style="float: left" name="schAbtJenis" class="form-control searchData">
                                                    <option value="">--select--</option>
                                                </select>
                                            </div>
                                        </div>
                                        <div class="col-sm-3">
                                            <div class="input-group mt-4">
                                                <span  class="input-group-text">Tipe Laporan</span >
                                                <select id="schDocType" style="float: left" name="schDocType" class="form-control searchData">
                                                    <option value="">--select--</option>
                                                </select>
                                            </div>
                                        </div>
                                    </div>
                                    <div class="row">
                                        <div class="col-sm-3">
                                            <div class="input-group mt-4">
                                                <span  class="input-group-text">Jenis Usaha</span>
                                                <%=ControlCombo.draw("schJenisUsaha","-","", subjns_key, subjns_val, "style='float: left'", "form-control searchData")%>
                                            </div>
                                        </div>
                                        <div class="col-sm-6" id="searchPerHari">
                                            <div class="input-group mt-4" >
                                                <% String tooltipHari = "data-bs-toggle='tooltip' data-bs-placement='top' title='Dicari Dari Tanggal Lapor Pajak'"; %>
                                                <span  class="input-group-text" <%=tooltipHari%> >Dari Hari</span>
                                                <input type="date" id = "FRM_DATE_FIRST" class="form-control searchData" name="schDateFrom" <%=tooltipHari%>>
                                                <input type="date" id = "FRM_DATE_LAST" class="form-control searchData" name="schDateTo"<%=tooltipHari%>>
                                            </div>
                                        </div>
                                        <div class="col-sm-6" id="searchPerBulan" style="display: none">
                                            <div class="input-group mt-4" >
                                                <% String tooltipBulan = "data-bs-toggle='tooltip' data-bs-placement='top' title='Dicari Dari Masa Dan Tahun Pajak'"; %>
                                                <span  class="input-group-text" <%=tooltipBulan%> >Bulan</span>
                                                <%= ControlCombo.tahun("schBulanBln", null,monthDisplay, month_key, month_value, "  style='float: left;'"+tooltipBulan+"", "form-control searchData") %>
                                                <%=ControlCombo.tahun("schTahunBln", null, String.valueOf(currentYear), years_key, years_value, "style='float: left;'"+tooltipBulan+"", "form-control searchData") %>
                                            </div>
                                        </div>
                                        <div class="col-sm-3" id="searchPerTahun" style="display: none">
                                            <div class="input-group mt-4" >
                                                <% String tooltipTahun = "data-bs-toggle='tooltip' data-bs-placement='top' title='Dicari Dari Tanggal Lapor Pajak'"; %>
                                                <span  class="input-group-text" <%=tooltipTahun%> >Tahun</span>
                                                <%=ControlCombo.tahun("schTahun", null, String.valueOf(currentYear), years_key, years_value, "style='float: left;'"+tooltipTahun+"", "form-control searchData") %>
                                            </div>
                                        </div>
                                        <div class="col-sm-6" id="searchJthTempo" style="display: none">
                                            <div class="input-group mt-4" >
                                                <% String tooltipjthTempo = "data-bs-toggle='tooltip' data-bs-placement='top' title='Dicari Dari Jatuh Tempo Pajak'"; %>
                                                <span  class="input-group-text" <%=tooltipjthTempo%> >Bulan</span>
                                                <%= ControlCombo.tahun("schJthBulan", null,monthDisplay, month_key, month_value, "  style='float: left;'"+tooltipjthTempo+"", "form-control searchData") %>
                                                <%=ControlCombo.tahun("schJthTahun", null, String.valueOf(currentYear), years_key, years_value, "style='float: left;'"+tooltipjthTempo+"", "form-control searchData") %>
                                            </div>
                                        </div>
                                    </div>
                                </div>
                            </form>
                            <hr>
                            <div class="col-lg-12" id="menuprint">
                                <%if(userSession.checkPrivG1G2ObjCommand(AppObjInfo.G1_I_TAKSU_INSTANSI,AppObjInfo.G2_INSTANSI_ABT,AppObjInfo.OBJ_IN_ABT_KETETAPAN, AppObjInfo.COMMAND_PRINT)){%>
                                <div style="float: right;margin-right: 10px">
                                    <button  onclick="javascript:cmdPrintExcel()" type="button" class="btn btn-outline-secondary btn-sm pull-left">To Excel</button>
                                </div>
                                <div style="float: right;margin-right: 10px">
                                    <button onclick="javascript:cmdPrintPdf()" type="button" class="btn btn-outline-secondary btn-sm pull-left">Print Pdf</button>  
                                </div>
                                <%}%>
                            </div>
                            <div class="card-body">
                                <div class="table-responsive">
                                    <table class="table table-bordered" style="font-size:  14px" id="tbketetapanabt" width="100%" cellspacing="0">
                                        <thead>
                                            <tr>
                                                <th>NPWPD</th>
                                                <th>No Tagihan</th>
                                                <th>Jenis Tagihan</th>
                                                <th>Tanggal Bayar</th>
                                                <th>Nama Badan</th>
                                                <th>Jenis Usaha</th>
                                                <th>BULAN</th>
                                                <th>TAHUN</th>
                                                <th>Pajak</th>
                                                <th>Denda</th>
                                                <th>Total Harus Bayar</th>
                                                <th>Total Bayar</th>
                                                <!--<th>Status</th>-->
                                                <th>Action</th>
                                            </tr>
                                        </thead>
                                    </table>
                                    <center><img style="display: none" id="conLoading" src="../images/loading01.gif"></center>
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
        
                            <!-- modal untuk report -->
        <div id="reportSPT"  class="modal fade modal-lg-report modals" tabindex="-1">
            <div class="modal-dialog modal-xl">
                <div class="modal-content">

                    <div class="modal-header">
                        <button type="button" class="close" data-dismiss="modal" aria-hidden="true">&times;</button>
                        <h4 class="modal-title"></h4>
                    </div>
                    <div class="modal-body" >
                         <!--<div id="map" style="display:none;">-->
                            <iframe id="iniiframe" style="zoom:0.60" width="99.6%" height="920" frameborder="0"></iframe>
                         <!--</div>-->
                    </div>
                    <div class="modal-footer">
                        <button type="button" data-dismiss="modal" class="btn btn-danger">Tutup</button>
                    </div>
                </div>
            </div>
        </div>

        <!--add or edit-->
        <div id="add-edit-modal" class="modal fade MdAddEdit">
            <div class="modal-dialog modal-xl">
                <div class="modal-content">
                    <div class="modal-header">
                        <h4 class="modal-title">Add Tanggal Terima</h4>
                        <button type="button" class="close" data-dismiss="modal" aria-hidden="true">&times;</button>
                    </div>
                    <form id="<%=FrmESPTPD.FRM_NAME_ESPTPD%>" enctype="multipart/form-data">
                        <input type="hidden" name="FRM_FIELD_DATA_FOR" id="generaldatafor">
                        <input type="hidden" name="command" value="<%= Command.SAVE %>">       
                        <div class="modal-body">
                            <div class="row">
                                <div class="col-md-12">
                                    <div class="box-body addedit_system">
        <!--                                 <div class='form-horizontal'> 
                                            <div class='control-group'> 
                                                <label class='control-label' FOR='FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_NPWPD]' >Kode Kabupaten</label> 
                                                <div class='controls'> 
                                                    <input TYPE='hidden' id='getOid' NAME='getOid' class='span4' VALUE='namaBadan.getOID()'> 
                                                    <input TYPE='TEXT' id='FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_NPWPD]'  NAME='FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_NPWPD]' class='span4' VALUE='amaBadan.getNbNPWPD()'> 
                                                </div> 
                                            </div>
                                             <div class='control-group'> 
                                                <label class='control-label' FOR='FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_NPWPD]' >Nama Kabupaten</label> 
                                                <div class='controls'> 
                                                    <input TYPE='hidden' id='getOid' NAME='getOid' class='span4' VALUE='namaBadan.getOID()'> 
                                                    <input TYPE='TEXT' id='FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_NPWPD]'  NAME='FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_NPWPD]' class='span4' VALUE='amaBadan.getNbNPWPD()'> 
                                                </div> 
                                            </div>
                                        </div>-->
                                    </div>
                                </div>
                            </div>
                            <div class="modal-footer">
                                <input type="button" value="Simpan" id="btnsimpanlaporan" class="btn btn-success">
                                <button type="button" data-dismiss="modal" class="btn btn-danger">Tutup</button>
                            </div>
                        </div>
                    </form>
                </div>
            </div>
        </div>
                        
        <!--edit laporan sudah bayar-->
        <div id="add-edit-modal-sdh" class="modal fade" style="display: none">
            <div class="modal-dialog modal-xl">
                <div class="modal-content">
                    <div class="modal-header">
                        <h4 class="modal-title">Tambah Jenis Usaha</h4>
                        <button type="button" class="close" data-dismiss="modal" aria-hidden="true">&times;</button>
                    </div>
                    <form id="<%= FrmESPTPD.FRM_NAME_ESPTPD%>" enctype="multipart/form-data">
                        <input type="hidden" name="FRM_FIELD_DATA_FOR" id="generaldatafor">
                        <input type="hidden" name="command" value="<%= Command.SAVE %>">       
                        <div class="modal-body">
                            <div class="row">
                                <div class="col-md-12">
                                    <div class="box-body addedit_system_edit_laporan">
                                    </div>
                                </div>
                            </div>
                        </div>
                        <div class="modal-footer">
                            <input type="button" value="Simpan" id="btnsimpanlaporansdh" class="btn btn-success">
                            <button type="button" data-dismiss="modal" class="btn btn-danger">Tutup</button>
                        </div>
                    </form>
                </div>
            </div>
        </div>
         
        <!--modal loading-->
        <div id="modal-loading" class="modal" style="background-color: transparent;box-shadow: none;border: none;display: none">
            <center>
                <img width="300px" src="../images/loading01.gif">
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
                $("#FRM_DATE_FIRST").val("<%=date%>");
                $("#FRM_DATE_LAST").val("<%=date%>");

                function privilage(){
                    //privilage save,edit delete
                    <%if(userSession.checkPrivG1G2ObjCommand(AppObjInfo.G1_I_TAKSU_INSTANSI,AppObjInfo.G2_INSTANSI_ABT,AppObjInfo.OBJ_IN_ABT_KETETAPAN, AppObjInfo.COMMAND_PRINT) != true){%> 
                        $("#tbketetapanabt #print").remove();
                    <%}%> 
                    <%if(userSession.checkPrivG1G2ObjCommand(AppObjInfo.G1_I_TAKSU_INSTANSI,AppObjInfo.G2_INSTANSI_ABT,AppObjInfo.OBJ_IN_ABT_KETETAPAN, AppObjInfo.COMMAND_UPDATE) != true){%> 
                        $("#tbketetapanabt .btneditpelaporanblm").remove();
                    <%}%> 
                    <%if(userSession.checkPrivG1G2ObjCommand(AppObjInfo.G1_I_TAKSU_INSTANSI,AppObjInfo.G2_INSTANSI_ABT,AppObjInfo.OBJ_IN_ABT_KETETAPAN, AppObjInfo.COMMAND_DELETE) != true){%> 
                        $("#tbketetapanabt .btnHapusLaporan").remove();
                    <%}%> 
                }

                //search data
                $("#wheresearch").change(function (){
                    var whereshearch = $("#wheresearch").val();
                    if(whereshearch == "1324"){
                        $("#wheretgl").show();
                        $("#wheremassap").hide();
                        searchdata();
                    }else if(whereshearch == "1325"){
                        $("#wheremassap").show();
                        $("#wheretgl").hide();
                        searchdata();
                    }else if(whereshearch == "1326"){
                        $("#wheremassap").show();
                        $("#wheretgl").show();
                        searchdata();
                    }else{
                        $("#wheretgl").hide();
                        $("#wheremassap").hide();
                        searchdata();
                    }
                });

                tbketetapanabt();
                function tbketetapanabt(){
                    var dataSearch = $("#FRM_SEARCH").serialize();
                    $('#tbketetapanabt').dataTable({
                        "destroy"           : true,
                        "bJQueryUI"         : true,
                        "sPaginationType"   : "full_numbers",
                        "iDisplayLength"    :10,
                        "bProcessing"       : false,
                        "bServerSide"       : true,

                        "sAjaxSource"       : "<%= approot%>/ketetapanAjax?command=<%= Command.LOAD%>&table=1&user=0&"+dataSearch,
                        "aoColumns"         :   
                                            [
                                                {"sWidth" : "10%","bSearchable" : true, "bVisible" : true, "asSorting" : [ "desc" ] },
                                                {"sWidth" : "10%","bSortable" : true },//1
                                                {"sWidth" : "4%","bSortable" : true },//2
                                                {"sWidth" : "8%","bSortable" : true },//2
                                                {"sWidth" : "10%","bSortable" : true },//2
                                                {"sWidth" : "8%","bSortable" : true },//3
                                                {"sWidth" : "5%","bSortable" : true },//4
                                                {"sWidth" : "5%","bSortable" : true },//5
                                                {"sWidth" : "10%","bSortable" : true },//6
                                                {"sWidth" : "10%","bSortable" : true ,"sClass": "right"},
                                                {"sWidth" : "10%","bSortable" : true },
                                                {"sWidth" : "10%","bSortable" : true },
                                                {"sWidth" : "5%","bSortable" : true }
                                            ],
                        "initComplete"      : function(settings, json) {
//                            printSptLampiran();
                        },
                        "fnDrawCallback"    : function( oSettings ) {
                            editlapor();
                            printSptLampiran();
                            btnAddtglTerima();
                            $('.dropdown-toggle').dropdown();
                            privilage();
                            delTagihan();
                            totalVolumeAbt();
                        }

                    });
                    $('#tbketetapanabt').on( 'processing.dt', function ( e, settings, processing ) {
                        if(processing){
                            $('#tbketetapanabt').hide();
                            $('#conLoading').show();
                        }else{
                            $('#tbketetapanabt').show();
                            $('#conLoading').hide();
                        }
                    }).dataTable();
                }

                $("#btnsimpanlaporan").click(function (){
                    cekmasa();
                    //remove coma
                    var jenisWp = $("#jenisWp").val();
                    if(jenisWp != <%=AppSetting.TYPE_REPORT_ABT %>){
                        $("#add-edit-modal #<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_JUMLAM_OMZET] %>").val($("#<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_JUMLAM_OMZET] %>").val().replace(/,/g, ''));
                    }else{
                        $("#add-edit-modal #<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_JUMLAM_OMZET] %>_ABT").val($("#<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_JUMLAM_OMZET] %>_ABT").val().replace(/,/g, ''));
                    }

                    $("#add-edit-modal #<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_JUMLAM_SERVICE] %>").val($("#<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_JUMLAM_SERVICE] %>").val().replace(/,/g, ''));
                    $("#add-edit-modal #<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_JUMLAH_PAJAK] %>").val($("#<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_JUMLAH_PAJAK] %>").val().replace(/,/g, ''));
                    $("#add-edit-modal #<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_SERVICE_TAX] %>").val($("#<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_SERVICE_TAX] %>").val().replace(/,/g, ''));
                    $("#add-edit-modal #<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_DENDA] %>").val($("#<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_DENDA] %>").val().replace(/,/g, ''));
                    $("#add-edit-modal #<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_HARUS_DIBAYAR] %>").val($("#<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_HARUS_DIBAYAR] %>").val().replace(/,/g, ''));
                    var oidup = $("#getOid").val();
                    swal({
                        title: "Apakah Benar ?",
                        text: "Anda Ingin Mengubah Tagihan",
                        icon: "info",
                        buttons: true,
                        dangerMode: true,
                    })
                    .then((willDelete) => {
                        if (willDelete) {
                            $("#modal-loading").modal({backdrop: 'static', keyboard: false});
                            $("#modal-loading").modal("show");
                            $.ajax({
                            type	    : "POST",
                            url         : "<%= approot %>/PelaporanPajakHandler?command=1346&kodeoid="+oidup+"&username=<%=userName%>&userid=<%=userId%>",
                            data	    : $("#add-edit-modal #<%= FrmESPTPD.FRM_NAME_ESPTPD %>").serialize(),
                            cache	    : false,
                            success     : function(data){
                                console.log(data);
                                if(data=='SUCCES00'){
                                    swal("Tagihan Berhasil Di Ubah", "", "success");
                                }else if(data=='SUCCES01'){
                                    swal("Gagal Merubah Tagihan Bank", "", "error");
                                }else{
                                    swal("Tagihan Gagal Di Ubah", "", "error");
                                }
                                $("#modal-loading").modal("hide");
                                tbketetapanabt();
                            },
                            error : function(data){
                                    alert(data);
                            }
                            }).done(function(){
                                 $('#add-edit-modal').modal("hide");
                                 searchdata();
                            });
                        } else {
                          swal("Batal Mengubah Tagihan");
                        }
                    });
                });

                //untuk search sorting
                $("#typeSearch").change(function (){
                    var search = $(this).val();

                    if(search == 1){
                        //hari
                        $("#searchPerHari").show();
                        $("#searchPerBulan").hide();
                        $("#searchPerTahun").hide();
                        $("#searchJthTempo").hide();
                    }else if(search == 2){
                        //bulan
                        $("#searchPerHari").hide();
                        $("#searchPerBulan").show();
                        $("#searchPerTahun").hide();
                        $("#searchJthTempo").hide();
                    }else if(search == 3){
                        //tahun
                        $("#searchPerHari").hide();
                        $("#searchPerBulan").hide();
                        $("#searchPerTahun").show();
                        $("#searchJthTempo").hide();
                    }else if(search == 4){
                        //tahun
                        $("#searchPerHari").hide();
                        $("#searchPerBulan").hide();
                        $("#searchPerTahun").hide();
                        $("#searchJthTempo").show();
                    }else{
                        $("#searchPerHari").hide();
                        $("#searchPerBulan").hide();
                        $("#searchPerTahun").hide();
                        $("#searchJthTempo").hide();
                    }
                });

                //change jenis pajak
                $("#schJenisPajak").change(function (){
                    var jenisPajak = $(this).val();
                    tampilketetapan(jenisPajak);
                    chgPajak(jenisPajak);
                    abtJenis(jenisPajak);
                });

                //change menu search
                $(".searchData").change(function (){
                    tbketetapanabt();
                });


                //============================== function ==============================
                //show jenis pajak
                jenisPajak();
                function jenisPajak(){
                    $.ajax({
                        type        : "POST",
                        url         : "<%= approot %>/PelaporanPajakHandler?command=9832",
                        cache	: false,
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
                tampilketetapan(""+<%=AppSetting.TYPE_REPORT_ABT%>);
                function tampilketetapan(oidJenisPajak){
                    $.ajax({
                        type        : "POST",
                        url         : "<%= approot %>/PelaporanPajakHandler?command=1223&level=4&pajak="+oidJenisPajak,
                        cache       : false,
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
                        type        : "POST",
                        url         : "<%= approot %>/ketetapanAjax?command=1000",
                        cache	: false,
                        dataType    : 'json',
                        success     : function(data){
                            var ketetapan = data.aaData;
                            var datas = ketetapan.toString();
                            var dataketetapan = datas.replace(/,/g, '');
                            $("#schStatusRek").html("<option value=''>--select--</option>"+dataketetapan);

                        }
                    });
                }

                //change jenis pajak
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
                abtJenis(""+<%=AppSetting.TYPE_REPORT_ABT %>);
                function abtJenis(oidJenisPajak){
                    $.ajax({
                        type        : "POST",
                        url         : "<%= approot %>/PelaporanPajakHandler?command=<%=Command.ABT_JENIS_D_DOWN%>&abtJenis="+oidJenisPajak,
                        cache	: false,
                        dataType    : 'json',
                        success     : function(data){
                            var ketetapan = data.aaData;
                            var datas = ketetapan.toString();
                            var dataketetapan = datas.replace(/,/g, '');
                            $("#schAbtJenis").html("<option value=''>--select--</option>"+dataketetapan);
                        }
                    });
                }

                function printSptLampiran(){
                    $('.printLaporan').click(function(){
                        var masaPajak = $(this).data("masapajak").toString();   
                        var npwpd = $(this).data("npwpd").toString();   
                        var tahunPajak = $(this).data("tahunPajak").toString();
                        var lampiran = $(this).data("lampiran").toString();
                        var id_badan = $(this).data("idbadan").toString();
                        var kategori = $(this).data("kategori").toString();
                        var typepajak = $(this).data("typepajak").toString();
                        var parameter = npwpd + ' ' + masaPajak + ' ' + tahunPajak + ' ' + lampiran + ' '+ id_badan + ' ' +kategori+ ' 0'+' '+typepajak;
                        <%if(printLocationType.equals("0")){%>
                            $('#reportSPT').modal({show:true});
                            $('iframe').attr({"src":'<%= approot %>/<%=folder%>/autoprint.jsp?param='+parameter+''});
                        <%}else if(printLocationType.equals("1")){%>
                             window.open('<%= approot %>/<%=folder%>/autoprint_newtab.jsp?param='+parameter+'');
                        <%}else{%>alert("System Prop Not Found");<%}%>
                    });
                }

                function editlapor(){
                    $(".btneditpelaporanblm").click(function(){
                        var data = $(this).val();
                        //alert(data);
                        $.ajax({
                            type	    : "POST",
                            url             : "<%= approot %>/belumBayarAjax?command=1345&userid="+data+"",
                            cache	    : false,
                            success         : function(data){
                                $(".addedit_system").html(data);
                                $(".modal-title").html("Edit Tagihan");
                                coutDenda();
                                totalVolumeAbt();
                                getdenda();
                                changeTahun();
                                //ptcbulan();
                                detailabt();
                            },
                            error : function(data){
                                    alert(data);
                            }
                       }).done(function(){
                            $("#add-edit-modal").modal({backdrop: 'static', keyboard: false});
                            $('#add-edit-modal').modal("show");
                        });
                    });
                }
                
                //edit laporan untuk sudah bayar
                 $("#tbketetapanabt").on("click",".btneditpelaporan",function(){
                    var data = $(this).val();
                    //alert(data);
                    $.ajax({
                        type	    : "POST",
                        url             : "<%= approot %>/sudahBayarAjax?command=1345&userid="+data+"",
                        cache	    : false,
                        success         : function(data){
                            $(".addedit_system_edit_laporan").html(data);
                            $(".modal-title").html("Edit Laporan");
                            detailabt();
                            //coutDenda();
                            //totalVolumeAbt();
                            //getdenda();
                            //changeTahun();
                            //ptcbulan();
                            //coutDenda();
                        },
                        error : function(data){
                            //alert(data);
                        }
                   }).done(function(){
                        $('#add-edit-modal-sdh').modal("show");
                    });
                    $('#add-edit-modal-sdh').modal("show");
                });
                
                function totalVolumeAbt(){
                    $(".totalvolume").keyup(function (){
                        var totalVal = $(".totalvolume").val().replace(/,/g, '');
                        var oidBadan = $("#oid_badan").val();
                        $.ajax({
                            type        : "POST",
                            url         : "<%= approot %>/PelaporanPajakHandler?command=<%=Command.POST%>&dataproses=coutvolume&totalVal="+totalVal+"&oidbadan="+oidBadan+"",
                            cache       : false,
                            dataType: 'json',
                            success    : function(data){
                                //$("#abt_table_data").html(""+data.datatable);
                                $(".jmlpajak").val(""+data.jmlpajak);
                                $(".hrsbayar").val(""+data.jmlpajak);
                                //alert();
                            }
                        });
                    });
                }
                
                //check denda
                function getdenda(){
                    $(".period").change(function(){
                        loadTempo();
                    });
                }
                
                //validate denta 
                function changeTahun(){
                    $("#edt_<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_TAHUN_PAJAK]%>").change(function (){
                        //ptcbulan();
                    });
                }
                
                //hitung denda
                function coutDenda(){
                    $(".calPajak").on('keyup', function(event) {
                    //alert("ok");
                        var sumPajak = 0;
                        var mustPaid = 0;
                        var denda = 0;
                        var jenisPajak = $("#jenisWp").val();
                        var omset = parseFloat($("#<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_JUMLAM_OMZET] %>").val().replace(/,/g, ''));

                        //alert(omset);
                        var dataTarif = parseFloat($("#<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_TARIF] %>").val());
                        var tarif = 1;
                        if(dataTarif != 0){
                            tarif = dataTarif;
                        }
                        var serviceTax = parseFloat($("#<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_SERVICE_TAX] %>").val());
                        var jumlahService = parseFloat($("#<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_JUMLAM_SERVICE] %>").val().replace(/,/g, ''));
                        //alert(serviceTax);
                        var nDenda = parseFloat($("#n_denda").html());
                        //alert(omset);
                        //alert(nDenda);

                        //alert("omser "+omset);
                        if(isNaN(omset)){
                            //alert("omset: 0");
                            omset=0;
                        }
                        //alert(omset);

                        if(isNaN(jumlahService)){
                            jumlahService=0;
                            serviceTax=0;
                        }else{
                            if(dataTarif != 0){
                                serviceTax=((jumlahService*tarif)/100).toFixed(2);//awalnya isi math.round
                            }else{
                                serviceTax=jumlahService;
                            }

                        }

                        if(isNaN(nDenda)){
                            nDenda=0;
                            //alert(nDenda);
                        }

                        if(dataTarif != 0){
                                sumPajak = ((omset*tarif)/100).toFixed(2);//awalnya isi math.round
                        }else{
                            sumPajak = omset;
                        }

                        /*if(isNaN(serviceTax)){
                            serviceTax=0;
                        }else{
                            jumlahService=Math.round((serviceTax*tarif));
                        }*/

                        denda = (((parseFloat(sumPajak) + parseFloat(serviceTax))*nDenda)/100).toFixed(2);//awalnya isi math.round
        //                mustPaid = ((parseFloat(sumPajak) + parseFloat(serviceTax)) + parseFloat(denda)).toFixed(2);//awalnya isi math.round white denda
                        mustPaid = ((parseFloat(sumPajak) + parseFloat(serviceTax))).toFixed(2);//awalnya isi math.round whiteout denda

                        //console.log(parseFloat(sumPajak)+","+parseFloat(serviceTax)+","+parseFloat(denda));
                        //alert(serviceTax+" "+sumPajak+" "+mustPaid+" "+denda);
                        //alert(denda); 11,355,356
                        var serviceTaxview =Math.floor(parseFloat(serviceTax));
                        $("#<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_SERVICE_TAX] %>").val(formatNumber(serviceTaxview));//serviceTaxview.toLocaleString());//alert(serviceTax);

                        var services = Math.floor(parseFloat(jumlahService));
                        $("#<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_JUMLAM_SERVICE] %>").val(formatNumber(services));//services.toLocaleString());//alert(serviceTax);

                        var sumPajakview = Math.floor( parseFloat(sumPajak));
                        $("#<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_JUMLAH_PAJAK] %>").val(formatNumber(sumPajakview));//sumPajakview.toLocaleString());

                        var mustPaidview = Math.floor( parseFloat(mustPaid));
                        $("#<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_HARUS_DIBAYAR] %>").val(formatNumber(mustPaidview));//mustPaidview.toLocaleString());

                        var dendaview = 0;
        //                alert(jenisPajak);
                        if(jenisPajak != <%=AppSetting.TYPE_REPORT_REKLAME%> && jenisPajak != <%=AppSetting.TYPE_REPORT_ABT %>){
                            dendaview = Math.floor( parseFloat(denda));
                        }
                        $("#<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_DENDA] %>").val(formatNumber(dendaview));//dendaview.toLocaleString());

                        var omset = Math.floor(parseFloat(omset));
                        $("#<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_JUMLAM_OMZET] %>").val(formatNumber(omset));//omset.toLocaleString());
                    });
                }
                
                function detailabt(){
                    $("#<%=FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_JUMLAM_OMZET]%>_ABT").focusout(function (){
                        var totalVal = $(this).val();
                        var oidBadan = $("#badanid").val();
                        $.ajax({
                            type        : "POST",
                            url         : "<%= approot %>/PelaporanPajakHandler?command=<%=Command.POST%>&dataproses=coutvolume&totalVal="+totalVal+"&oidbadan="+oidBadan+"",
                            cache       : false,
                            dataType    : 'json',
                            success     : function(data){
                                $(".detailabt").html(""+data.datatable);
                            }
                        });
                    });
                }
                
                function cekmasa(){
                    var badan_id = $("#badanid").val();
                    var massa = $(".massa_pajak").val();
                    console.log(massa);
                    var kategori = $("#kategory_lapor").val();
                        $.ajax({
                        type	: "POST",
                        url         : "<%= approot %>/PelaporanPajakHandler?command=2321&kodeId="+badan_id+"&bulanwp="+massa+"&kategori="+kategori+"",
                        cache	: false,
                        dataType    : 'json',
                        success     : function(data){
                            console.log(data);
                            if(data.msgString=='1'){
                                swal("Massa Pajak Sudah Terdaftar", "", "info");
                                return false();
                            }else if(data.error=='404'){
                                swal("Tidak Dapat Di Proses", "", "error");
                                return false();
                            }
                        },
                        error : function(data){
                                alert(data);
                        }
                        }).done(function(){
                    });
                }
                
                //edit laporan
                $("#btnsimpanlaporansdh").click(function (){
                    cekmasa();
                    //remove coma
                    var jenisWp = $("#add-edit-modal-sdh #jenisWp").val();
                    if(jenisWp != <%=AppSetting.TYPE_REPORT_ABT %>){
                        $("#add-edit-modal-sdh #<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_JUMLAM_OMZET] %>").val($("#<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_JUMLAM_OMZET] %>").val().replace(/,/g, ''));
                    }

                    $("#add-edit-modal-sdh #<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_JUMLAM_SERVICE] %>").val($("#<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_JUMLAM_SERVICE] %>").val().replace(/,/g, ''));
                    $("#add-edit-modal-sdh #<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_JUMLAH_PAJAK] %>").val($("#<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_JUMLAH_PAJAK] %>").val().replace(/,/g, ''));
                    $("#add-edit-modal-sdh #<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_SERVICE_TAX] %>").val($("#<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_SERVICE_TAX] %>").val().replace(/,/g, ''));
                    $("#add-edit-modal-sdh #<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_DENDA] %>").val($("#<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_DENDA] %>").val().replace(/,/g, ''));
                    $("#add-edit-modal-sdh #<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_HARUS_DIBAYAR] %>").val($("#<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_HARUS_DIBAYAR] %>").val().replace(/,/g, ''));
                    var oidup = $("#getOid").val();
                    swal({
                        title: "Apakah Benar ?",
                        text: "Anda Ingin Mengubah Data",
                        icon: "info",
                        buttons: true,
                        dangerMode: true,
                    })
                    .then((willDelete) => {
                        if (willDelete) {
                            $("#modal-loading").modal({backdrop: 'static', keyboard: false});
                            $("#modal-loading").modal("show");
                            $.ajax({
                            type	    : "POST",
                            url             : "<%= approot %>/sudahBayarAjax?command=1346&kodeoid="+oidup+"&username=<%=userName%>&userid=<%=userId%>",
                            data	    : $("#add-edit-modal-sdh #<%= FrmESPTPD.FRM_NAME_ESPTPD %>").serialize(),
                            cache	    : false,
                            success         : function(data){
                                console.log(data);
                                if(data=='<%=Command.UPDATE_SUCCES%>'){
                                    swal("Berhasil Di Ubah", "", "success");
                                }else{
                                    swal("Gagal Di Ubah", "", "error");
                                }
                                $("#modal-loading").modal("hide");
                            },
                            error : function(data){
                                    alert(data);
                            }
                            }).done(function(){
                                 $('#add-edit-modal-sdh').modal("hide");
                                 tbketetapanabt();
                            });
                        } else {
                          swal("Batal Mengubah data");
                        }
                    });
                });
                function delTagihan(){
                    $(".btnHapusLaporan").click(function(){
                        swal({
                        title: "Apakah Benar ?",
                        text: "Anda Ingin Menghapus Tagihan",
                        icon: "info",
                        buttons: true,
                        dangerMode: true,
                        })
                        .then((willDelete) => {
                            if (willDelete) {
                                $("#modal-loading").modal({backdrop: 'static', keyboard: false});
                                $("#modal-loading").modal("show");
                                var oidTagihan = $(this).val();
                                $.ajax({
                                    type            : "POST",
                                    url             : "<%= approot %>/belumBayarAjax?command=<%=Command.DELETE%>&action=1&delType=1&oidTagihan="+oidTagihan,
                                    cache           : false,
                                    dataType        : 'json',
                                    success         : function(data){
                                        swal(""+data.respon, "", "success");
                                        $("#modal-loading").modal("hide");
                                        tbketetapanabt();
                                    },
                                    error : function(data){
                                        swal(""+data, "", "success");
                                    }
                                }).done(function(){
                                    tbketetapanabt();
                                });
                            } else {
                                swal("Batal Menghapus data");
                            }
                        });
                    });
                }
                
                function totalVolumeAbt(){
                    $(".totalvolume").keyup(function (){
                        var totalVal = $(".totalvolume").val().replace(/,/g, '');
                        var oidBadan = $("#oid_badan").val();
                        $.ajax({
                            type        : "POST",
                            url         : "<%= approot %>/PelaporanPajakHandler?command=<%=Command.POST%>&dataproses=coutvolume&totalVal="+totalVal+"&oidbadan="+oidBadan+"",
                            cache       : false,
                            dataType: 'json',
                            success    : function(data){
                                //$("#abt_table_data").html(""+data.datatable);
                                $(".jmlpajak").val(""+data.jmlpajak);
                                $(".hrsbayar").val(""+data.jmlpajak);
                                //alert();
                            }
                        });
                    });
                }
                
            });

            function cmdPrintPdf(){
                var dataSearch = $("#FRM_SEARCH").serialize();
                var schRamdom = $('.dataTables_filter input').val();
                var myWindow = window.open("<%=approot%>/servlet/com.dimata.wpupload.print.abt_report_ketetapan_pdf?"+dataSearch+"&DataTabelSch="+schRamdom,"",'scrollbars=yes,status=yes,width=750,height=600,resizable=yes');
                if (window.focus) 
                 {
                   myWindow.focus();
                 }
            }
            function cmdPrintExcel(){
                var dataSearch = $("#FRM_SEARCH").serialize();
                var schRamdom = $('.dataTables_filter input').val();
                var myWindow = window.open("print/abt_report_ketetapan_excel.jsp?"+dataSearch+"&DataTabelSch="+schRamdom,"",'scrollbars=yes,status=yes,width=750,height=600,resizable=yes');
                if (window.focus) 
                 {
                   myWindow.focus();
                 }
            }

            //show modal add or edit tanggal terima
            function btnAddtglTerima(){
                $(".btnAddtglTerima").click(function(){
                   $('#add-edit-modal').modal("show");
                   var DataOid = $(this).val();
                   $.ajax({
                       type	    : "POST",
                       url      : "<%= approot %>/PelaporanPajakHandler?command=<%=Command.SHOW_MODAL%>&modul=<%=Command.MOD_TANGGAL_TERIMA%>&DataOid="+DataOid+" " ,
                       data	    : $("#changeTanggalTerima").serialize(),
                       cache    : false,
                       success  : function(data){
                           $(".addedit_system").html(data);
                           changeTglTerima();
                           addTanggalTerima();
                       },
                       error : function(data){
                               alert(data);
                       }
                  }).done(function(){
                       $('#add-edit-modal').modal("show");
                   });
               });
            }

            //menambah 30 hari saat tanggal terima di ubah
            function changeTglTerima(){
                $("#<%=FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_TANGGAL_TERIMA]%>").change(function (){
                    var dataStart = $("#<%=FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_TANGGAL_TERIMA]%>").val();
                    <%
                        String dataSyspro = PstSystemProperty.getValueByName("TIME_TAX");//sysprop 30 hari
                    %>
                    var date = new Date(dataStart); 
                    date.setDate(date.getDate() + <%=dataSyspro%>);//di tambah 30 hari
                    var createDate = "";
                    //membuat format yyyy-MM-dd
                    if(date.getMonth()<=9){
                        createDate = date.getFullYear()+"-0"+(date.getMonth()+1)+"-"+date.getDate();
                    }else{
                        createDate = date.getFullYear()+"-"+(date.getMonth()+1)+"-"+date.getDate();
                    }
                    //alert(createDate);
                    $("#<%=FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_JATUH_TEMPO]%>").val(createDate);
                });
            }

            //fungsi untuk simpan tanggal terima
            function addTanggalTerima(){
                $("#btnActionTanggalTerima").click(function (){
                    var dataStart = $("#<%=FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_TANGGAL_TERIMA]%>").val();
                    var DataOid = $("#oidPembayaran").val();
                    if(dataStart != ""){
                        $.ajax({
                            type	: "POST",
                            url     : "<%= approot %>/PelaporanPajakHandler?command=<%=Command.SAVE_TANGGAL%>&modul=<%=Command.MOD_TANGGAL_TERIMA%>&DataOid="+DataOid+"&username=<%=userName%>&userid=<%=userId%>" ,
                            data	: $("#changeTanggalTerima").serialize(),
                            cache	: false,
                            success : function(data){
                                if(data == <%=Command.SAVE%>){
                                    swal("Berhasil Di Simpan", "", "success");
                                }else{
                                    swal("Gagal Di Simpan", "", "error");
                                }
                            },
                            error : function(data){
                                    alert(data);
                            }
                       }).done(function(){
                            $('#add-edit-modal').modal("hide");
                        });
                    }else{
                        swal("Tanggal Masih Kosong", "", "error");
                    }
                });
            }
        </script>
    </body>
</html>
