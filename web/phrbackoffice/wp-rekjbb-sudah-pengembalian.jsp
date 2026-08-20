<%@page import="com.dimata.wpupload.entity.reklame.ReklameKategori"%>
<%@page import="com.dimata.wpupload.entity.reklame.PstReklameKategori"%>
<%@page import="com.dimata.wpupload.form.esptpd.FrmReklame_jbb"%>
<%@page import="com.dimata.wpupload.form.esptpd.FrmReklameSkpdMain"%>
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
    rek = "active";
    rekChild = "show";
    rek2 = "active";
    rekChild2 = "show";
%>
<!DOCTYPE html>
<html lang="en">
    <head>
        <meta charset="utf-8" />
        <meta http-equiv="X-UA-Compatible" content="IE=edge" />
        <meta name="viewport" content="width=device-width, initial-scale=1, shrink-to-fit=no" />
        <meta name="description" content="" />
        <meta name="author" content="" />
        <title>Laporan Jbb | <%=appName%></title>
        <link href="<%=approot%>/imgcompany/tabanan.png" rel="shortcut icon" />
        <link href="css/styles.css" rel="stylesheet" />
        <link href="https://cdn.datatables.net/1.10.20/css/dataTables.bootstrap4.min.css" rel="stylesheet" crossorigin="anonymous" />
        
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

        Vector kec_key = new Vector(1,1);
        Vector kec_value = new Vector(1,1);
        String wrKecamatan = "ID_KAB = 1";
        Vector getKecamatan = PstKecamatan.list(0, 0, wrKecamatan, "");
        kec_key.add("");
        kec_value.add("-- Semua --");
        for (int i = 0; i <=getKecamatan.size()-1; i++) {
            Kecamatan entKecamatan = (Kecamatan) getKecamatan.get(i);  
            kec_key.add(""+entKecamatan.getOID());
            kec_value.add(""+entKecamatan.getNmKecamatan()+"");
        }
        Vector kel_key = new Vector(1,1);
        Vector kel_value = new Vector(1,1);
        kel_key.add("");
        kel_value.add("--- Semua ---");
         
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
        //kategori rek
        Vector idkat_key = new Vector(1,1);
        Vector idkat_value = new Vector(1,1);
        Vector idKate = PstReklameKategori.list(0, 0, "", "");
        idkat_key.add("0");
        idkat_value.add("Tampil Semua");
        for (int i = 0; i < idKate.size(); i++) {
            ReklameKategori entKat = (ReklameKategori)idKate.get(i);
            idkat_key.add(""+entKat.getOID());
            idkat_value.add(""+entKat.getNama());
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
                        <h1 class="mt-2">LAPORAN SUDAH MELAKUKAN PENGEMBALIAN JBB</h1>
                        <div class="card mb-4 mt-4">
                            <div class="card-header">
                                <i class="fas fa-table mr-1"></i>
                                List Laporan Sudah Melakukan Pengembalian Jbb
                            </div>
                            <form name="FRM_SEARCH" id="FRM_SEARCH" method="POST">
                                <div class="col-lg-10" id="menuSearch">
                                    <div class="row">
                                        <div class="col-sm-3" style="display: none">
                                            <div class="input-group mt-4">
                                                <span  class="input-group-text">Status Tagihan</span >
                                                <select id="statusTagihan" style="float: left" name="statusTagihan" class="form-control searchData">
                                                    <option value="0" >--  Tampil Semua   --</option>
                                                    <option value="1"selected>--  Belum Bayar   --</option>
                                                    <option value="2">--  Sudah Bayar  --</option>
                                                </select>
                                            </div>
                                        </div>
                                        <div class="col-sm-3">
                                            <div class="input-group mt-4">
                                                <span  class="input-group-text">Sorting</span >
                                                <select id="typeSearch" style="float: left" name="typeSearch" class="form-control searchData">
                                                    <option value="0">--  Tampil Semua   --</option>
                                                    <option value="1" selected>--  Per Hari   --</option>
                                                    <option value="2">--  Per Bulan  --</option>
                                                    <option value="3">--  Per Tahun  --</option>
                                                    <!--<option value="4">--  Jatuh Tempo  --</option>-->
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
                                        <div class="col-sm-3" style="display: none">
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
                                                <select id="schDocType_st" style="float: left" name="schDocType" class="form-control searchData">
                                                    <option value="">--select--</option>
                                                    <option value="19">--SKPDJBB--</option>
                                                    <option value="21">--SKPDJBBKB--</option>
                                                </select>
                                            </div>
                                        </div>
                                        <div class="col-sm-3">
                                            <div class="input-group mt-4">
                                                <span  class="input-group-text">Status Reklame</span >
                                                <select id="schStatusRek" style="float: left" name="schStatusRek" class="form-control searchData">
                                                    <option value="">--select--</option>
                                                </select>
                                            </div>
                                        </div>
                                    </div>
                                    <div class="row">
<!--                                        <div class="col-sm-3">
                                            <div class="input-group mt-4">
                                                <span  class="input-group-text">Jenis Usaha</span>
                                                <%=ControlCombo.draw("schJenisUsaha","-","", subjns_key, subjns_val, "style='float: left'", "form-control searchData")%>
                                            </div>
                                        </div>-->
                                        <div class="col-sm-3">
                                            <div class="input-group mt-4">
                                                <span  class="input-group-text">Kategori Reklame</span >
                                                <%= ControlCombo.draw(FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_ID_KATEGORI], null,"",idkat_key, idkat_value, "required='required' ", "form-control searchData") %>
                                            </div>
                                        </div>
                                        <div class="col-sm-3">
                                            <div class="input-group mt-4">
                                                <span  class="input-group-text">Kecamatan</span>
                                                <%= ControlCombo.draw(FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_KEC_ID], null,"", kec_key, kec_value, "required='required' ", "form-control searchData") %>
                                            </div>
                                        </div>
                                        <div class="col-sm-3">
                                            <div class="input-group mt-4">
                                                <span  class="input-group-text">Kelurahan</span>
                                                <%= ControlCombo.draw(FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_KEL_ID], null,"",kel_key, kel_value, "required='required' ", "form-control searchData") %>
                                            </div>
                                        </div>
                                    </div>
                                    <div class="row">
                                        <div class="col-sm-3">
                                            <div class="input-group mt-4">
                                                <span  class="input-group-text">NO.Pajak</span>
                                                <input type="text" class="form-control" id="noPajak" name="noPajak">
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
                                    <div class="row">
                                        <div class="col-sm-9">
                                            <div class="input-group mt-4">
                                                <span  class="input-group-text">Search</span>
                                                <input type="text" class="form-control" id="multisearch" name="multisearch">
                                                <input class="btn btn-success btncari" value="cari" style="width: 100px" type="button">
                                            </div>
                                        </div>
                                    </div>
                                </div>
                            </form>
                            <hr>
                            <div class="col-lg-12" id="menuprint">
                                <%if(userSession.checkPrivG1G2ObjCommand(AppObjInfo.G1_I_TAKSU_INSTANSI,AppObjInfo.G2_INSTANSI_REKLAME,AppObjInfo.OBJ_IN_JBB_SDH_PENGEM, AppObjInfo.COMMAND_PRINT)){%>
                                <div style="float: right;margin-right: 10px">
                                    <button  id="printdata" type="button" class="btn btn-outline-secondary btn-sm pull-left">Print Laporan</button>
                                    <button  onclick="javascript:cmdPrintExcel()" type="button" class="btn btn-outline-secondary btn-sm pull-left">Export Excel</button>
                                </div>
<!--                                <div style="float: right;margin-right: 10px">
                                    <button onclick="javascript:cmdPrintPdf()" type="button" class="btn btn-outline-secondary btn-sm pull-left">Print Pdf</button>  
                                </div>-->
                                <%}%>
                            </div>
                            <div class="card-body">
                                <div class="table-responsive">
                                    <table class="table table-bordered" style="font-size:  14px" id="tabelListJbbblmpengembali" width="100%" cellspacing="0">
                                        <thead>
                                            <tr>
                                                <th>NPWPD</th>
                                                <th>Nama Badan</th>
                                                <th>NO.Wp</th>
                                                <th>Type Lapor</th>
                                                <th>Isi Reklame</th>
                                                <th>Mulai Ijin</th>
                                                <th>Akhir Ijin</th>
                                                <th>Tanggal Setor Jbb</th>
                                                <th>Total Setor Jbb</th>
                                                <th>Tanggal Tarik Jbb</th>
                                                <th>Total Tarik Jbb</th>
                                                <th>Saldo Jbb</th>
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
                <%@include file="../footer.jsp" %>
            </div>
        </div>
        
        <!--modal loading-->
        <div id="modal-loading" class="modal" style="background-color: transparent;box-shadow: none;border: none;display: none">
            <center>
                <img width="300px" src="../images/loading01.gif">
            </center>
        </div>
        
        <!--add or edit-->
        <div id="mdleditjbb" class="modal fade mdleditjbb">
            <div class="modal-dialog modal-xl">
                <div class="modal-content">
                    <div class="modal-header">
                        <h4 class="modal-title">Add Tanggal Terima</h4>
                        <button type="button" class="close" data-dismiss="modal" aria-hidden="true">&times;</button>
                    </div>
                    <form id="<%=FrmReklame_jbb.FRM_NAME_REKLAME_JBB%>" enctype="multipart/form-data">
                        <input type="hidden" name="FRM_FIELD_DATA_FOR" id="generaldatafor">
                        <input type="hidden" name="command" value="<%= Command.SAVE %>">       
                        <div class="modal-body">
                            <div class="row">
                                <div class="col-md-12">
                                    <div class="box-body addedit_system">
                                    </div>
                                </div>
                            </div>
                            <div class="modal-footer">
                                <input type="button" value="Simpan" id="btnubahjbb" class="btn btn-success">
                                <button type="button" data-dismiss="modal" class="btn btn-danger">Tutup</button>
                            </div>
                        </div>
                    </form>
                </div>
            </div>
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
                //==============================end show jenis pajak===========================
                $("#FRM_DATE_FIRST").val("<%=date%>");
                $("#FRM_DATE_LAST").val("<%=date%>");


                var tglawal = $("#FRM_DATE_FIRST").val();
                var tglakhir = $("#FRM_DATE_LAST").val();

                function privilage(){
                    //privilage save,edit delete
                    <%if(userSession.checkPrivG1G2ObjCommand(AppObjInfo.G1_I_TAKSU_INSTANSI,AppObjInfo.G2_INSTANSI_REKLAME,AppObjInfo.OBJ_IN_JBB_SDH_PENGEM, AppObjInfo.COMMAND_PRINT) != true){%>
                        $("#tabelListJbbblmpengembali #print").remove();
                    <%}%> 
                }

                tabelListJbbblmpengembali();
                function tabelListJbbblmpengembali(){
                    var dataSearch = $("#FRM_SEARCH").serialize();
                    $('#tabelListJbbblmpengembali').dataTable({
                        "destroy"           : true,
                        "bJQueryUI"         : true,
                        "sPaginationType"   : "full_numbers",
                        "iDisplayLength"    :10,
                        "bProcessing"       : false,
                        "bServerSide"       : true,
                        "searching"         : false,

                        "sAjaxSource"       : "<%= approot%>/jbbAjax?command=<%= Command.LOAD%>&table=7&user=0&"+dataSearch,
                        "aoColumns"         :   
                                                [
                                                    {"sWidth" : "1%","bSearchable" : true, "bVisible" : true, "asSorting" : [ "desc" ] },//1
                                                    {"sWidth" : "1%","bSortable" : true },//2
                                                    {"sWidth" : "5%","bSortable" : true },//3
                                                    {"sWidth" : "1%","bSortable" : true },//4
                                                    {"sWidth" : "1%","bSortable" : true },//5
                                                    {"sWidth" : "1%","bSortable" : true },//5
                                                    {"sWidth" : "4%","bSortable" : true },//6
                                                    {"sWidth" : "4%","bSortable" : true },//7
                                                    {"sWidth" : "4%","bSortable" : true },//8
                                                    {"sWidth" : "4%","bSortable" : true },//8
                                                    {"sWidth" : "4%","bSortable" : true },//8
                                                    {"sWidth" : "4%","bSortable" : true },//8
                                                    {"sWidth" : "4%","bSortable" : true }//9
                                                ],
                        "initComplete": function(settings, json) {
                        },
                        "fnDrawCallback": function( oSettings ) {
                            privilage();
                            mdlTarikJbb();
                            actTarikJbb();
                            printlaporan();
                            delReturn();
                            editjbb();
                        } 
                    });
                    $('#tabelListJbbblmpengembali').on( 'processing.dt', function ( e, settings, processing ) {
                        if(processing){
                            $('#tabelListJbbblmpengembali').hide();
                            $('#conLoading').show();
                        }else{
                            $('#tabelListJbbblmpengembali').show();
                            $('#conLoading').hide();
                        }
                    }).dataTable();
                }

                //tarik jbb
                function actTarikJbb(){
                    $("#actBtnTarikJbb").click(function (){
                        var dataSend = $("#<%=FrmReklame_jbb.FRM_NAME_REKLAME_JBB%>").serialize();
                        var data = "command=<%=Command.SAVE%>&action=tarikJbb&";
                        swal({
                            title: "Pemberitahuan",
                            text: "Apakah Anda Ingin Tarik Jbb ?",
                            icon: "info",
                            buttons: true,
                            dangerMode: true,
                            }).then((willSave) => {
                                if (willSave){
                                    $.ajax({
                                        type        : "POST",
                                        url         : "<%= approot %>/jbbAjax?"+data+""+dataSend,
                                        cache	: false,
                                        dataType    : 'json',
                                        success     : function(data){
                                            if(data.status == "0"){
                                                $("#mdlTArikJbb").modal("hide");
                                                swal("", ""+data.respon, "success");
                                                tabelListJbbblmpengembali();
                                            }else{
                                                swal("", ""+data.respon, "info");
                                            }
                                        }
                                    }).done(function(){
                                        tabelListJbbblmpengembali();
                                    });
                                }else{
                                    swal({icon: "info",text: "Batal Menarik Jbb"});
                                }
                            });
                    });
                }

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
                });

                //change menu search
                viewDropdownStatusReklame();
                $(".searchData").change(function (){
                    tabelListJbbblmpengembali();
                });

                $(".btncari").click(function (){
                    tabelListJbbblmpengembali();
                });

                $("#statusTagihan").change(function (){
                        var select = $(this).val();
                        if(select == "1"){
                            $("#decPerHari").html("( Dicari Dari Tanggal Jatuh Tempo )");
                            $("#decPerBulan").html("( Dicari Dari Bulan Dan Tahun Jatuh Tempo )");
                            $("#decPerTahun").html("( Dicari Dari Tahun Jatuh Tempo )");
                            $("#decJthTempo").html("( Dicari Dari Bulan Jatuh Tempo )");
                        }else if(select == "2"){
                            $("#decPerHari").html("( Dicari Dari Tanggal Bayar )");
                            $("#decPerBulan").html("( Dicari Dari Bulan Dan Tahun Bayar )");
                            $("#decPerTahun").html("( Dicari Dari Tahun Bayar )");
                            $("#decJthTempo").html("( Dicari Dari Bulan Jatuh Tempo )");
                        }else{
                            $("#decPerHari").html("( Dicari Dari Tanggal Pelaporan )");
                            $("#decPerBulan").html("( Dicari Dari Bulan Dan Tahun Pelaporan )");
                            $("#decPerTahun").html("( Dicari Dari Tahun Pelaporan )");
                            $("#decJthTempo").html("( Dicari Dari Bulan Jatuh Tempo )");
                        }
                    });

                $("#FRM_SEARCH #btnTbhBayar").click(function(){
                    $('#modalTbhBayar').modal({backdrop: 'static', keyboard: false});
                    $("#modalTbhBayar").modal("show");
                    var dataSend = "action=frmCariTagihan&command=<%=Command.LOAD%>";
                    $("#<%= FrmReklame_jbb.FRM_NAME_REKLAME_JBB%> #btnTambahBayar").hide();
                    $.ajax({
                        type        : "POST",
                        url         : "<%= approot %>/jbbAjax?"+dataSend,
                        cache       : false,
                        dataType    : 'json',
                        success     : function(data){
                            $("#modalTbhBayar .formPembayaranJbb").html(""+data.htmldata);
                            findByKodebayar();
                        }
                    });

                });

                //========================== function ==============================
                //modal tarik jbb
                function mdlTarikJbb(){
                    $("#tabelListJbbblmpengembali .btnTarikJbb").click(function(){
                        $('#mdlTArikJbb').modal({backdrop: 'static', keyboard: false});  
                        $("#mdlTArikJbb").modal("show");
                        var oidJbb = $(this).val();
                        var dataSend = "command=<%=Command.LOAD%>&action=formTarikJbb&oidJbb="+oidJbb;
                        $.ajax({
                            type        : "POST",
                            url         : "<%= approot %>/jbbAjax?"+dataSend,
                            cache	: false,
                            dataType    : 'json',
                            success     : function(data){
                                $("#mdlTArikJbb .formTarikJbb").html(""+data.htmldata);
                                addRealInput("#<%=FrmReklame_jbb.fieldNames[FrmReklame_jbb.FRM_FIELD_JBB_TARIK]%>_VIEW","#<%=FrmReklame_jbb.fieldNames[FrmReklame_jbb.FRM_FIELD_JBB_TARIK]%>");
                            }
                        });
                    });
                }
                //show jenis pajak
                jenisPajak();
                function jenisPajak(){
                    $.ajax({
                        type	    : "POST",
                        url	    : "<%= approot %>/PelaporanPajakHandler?command=9832",
                        cache	    : false,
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
                function tampilketetapan(oidJenisPajak){
                    $.ajax({
                        type	    : "POST",
                        url	    : "<%= approot %>/PelaporanPajakHandler?command=1223&level=4&pajak="+oidJenisPajak,
                        cache	    : false,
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
                        type	    : "POST",
                        url	    : "<%= approot %>/ketetapanAjax?command=1000",
                        cache	    : false,
                        dataType: 'json',
                        success    : function(data){
                            var ketetapan = data.aaData;
                            var datas = ketetapan.toString();
                            var dataketetapan = datas.replace(/,/g, '');
                            $("#schStatusRek").html("<option value=''>--select--</option>"+dataketetapan);

                        }
                    });
                }

                //change jenis pajak
                $("#drpdnStatusReklame").show();
                tampilketetapan("<%=AppSetting.TYPE_REPORT_REKLAME %>");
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
                function abtJenis(oidJenisPajak){
                    $.ajax({
                        type	    : "POST",
                        url	    : "<%= approot %>/PelaporanPajakHandler?command=<%=Command.ABT_JENIS_D_DOWN%>&abtJenis="+oidJenisPajak,
                        cache	    : false,
                        dataType    : 'json',
                        success    : function(data){
                            var ketetapan = data.aaData;
                            var datas = ketetapan.toString();
                            var dataketetapan = datas.replace(/,/g, '');
                            $("#schAbtJenis").html("<option value=''>--select--</option>"+dataketetapan);
                        }
                    });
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

                //format rupiah
                function addRealInput(elementview,element){
                    $(elementview).keyup(function (){
                        var number = $(elementview).val().replace(/,/g, '');
                        var data = "&action=formatRupiah&jumlahTarik="+number;
                        $.ajax({
                            type	: "POST",
                            url         : "<%= approot %>/jbbAjax?command=<%=Command.LOAD%>"+data,
                            cache	: false,
                            dataType    : 'json',
                            success     : function(data){
                                $(element).val(number);
                                $(elementview).val(data.htmldata);
                            }
                        });
                    });
                }
                //cari tagihan keyup #resultPayment 
                function findByKodebayar(){
                    $(".searchPayment").keyup(function (){
                        var dataTagigan = $("#searchPayment").val();
                        $("#oidTagigan").val("");
                        $("#contentManualPay").html("");
                        var data = "action=findTagihanJbb&command=<%=Command.LOAD%>&dataPayment="+dataTagigan;
                        $.ajax({
                            type        : "POST",
                            url         : "<%= approot %>/jbbAjax?"+data,
                            cache	: false,
                            dataType    : 'json',
                            success     : function(data){
                                $("#dataList").html(""+data.htmldata);
                                autoComplete();
                            }
                        });
                    });
                }
                //klik auto complete
                function autoComplete(){
                    $(".getDataPaymnet").click(function (){
                       $("#dataList").html("");
                       var oidPayment = $(this).val();
                       var oidPaymentNpwpd = $(this).data("npwpd");
                       var tahun = $(this).data("tahun");
                       var massa = $(this).data("masa");

                       var displayMasa = "";
                       if(massa >= 10){
                           displayMasa = massa;
                       }else{
                           displayMasa = "0"+massa;
                       }

                       $("#<%= FrmReklame_jbb.FRM_NAME_REKLAME_JBB%> #oidTagigan").val(oidPayment);
                       $("#<%= FrmReklame_jbb.FRM_NAME_REKLAME_JBB%> #searchPayment").val(oidPaymentNpwpd);
                       $("#<%= FrmReklame_jbb.FRM_NAME_REKLAME_JBB%> #<%=FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_TAHUN_PAJAK]%>").val(tahun);
                       $("#<%= FrmReklame_jbb.FRM_NAME_REKLAME_JBB%> #<%=FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_MASA_PAJAK]%>").val(displayMasa);
                       findTagihanJbb();
                       manualPayment();
                    });
                }

                //paymnet manual
                function manualPayment(){
                    $("#modalTbhBayar #btnTambahBayar").click(function (){
                        var tagihan = parseInt($("#tagihan").val().replace(/,/g, ''));
                        var tagiganReal = parseInt($("#tagihanHide").val().replace(/,/g, ''));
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
                                    $.ajax({
                                        type	: "POST",
                                        url         : "<%= approot %>/sudahBayarAjax?command=<%=Command.SAVE %>&typeSave=<%=Command.ADD_PAYMENT%>",
                                        data        : {
                                                        "typeBayar"         : typeBayar,
                                                        "tagihan"           : tagihan,
                                                        "noTagihan"         : oidTagigan,
                                                        "tanggalTransaksi"  : transaksiDate,
                                                        "jenisPajak"        : jenisPajak
                                                      },
                                        cache       : false,
                                        dataType    : 'json',
                                        success     : function(data){
                                            if(data.status == 0){
                                                swal({
                                                    icon: "success",
                                                    text: ""+data.respon,
                                                  });
                                                $("#modalTbhBayar").modal("hide");
                                                tabelListJbbblmpengembali();
                                            }else{
                                                swal({
                                                    icon: "error",
                                                    text: ""+data.respon,
                                                  });
                                            }
                                        },error : function(data){
                                        }
                                        }).done(function(){
                                            loadTable6();
                                        });
                                }else{
                                    swal({icon: "info",text: "Batal Menambah Pembayaran"});
                                }
                            });
                        }else{
                            swal({
                                icon: "info",
                                text: "Jumlah Tagihan Belum Sama",
                            });
                        }
                    });
                }

                //btn cari tagihan  
                function findTagihanJbb(){
                    $("#contentManualPay").html("<center>Mohon Tunggu.....</center>");
                    var data = "action=formmanualpayment&command=<%=Command.LOAD%>";
                    $.ajax({
                        type	    : "POST",
                        url             : "<%= approot %>/jbbAjax?"+data,
                        data            : $("#modalTbhBayar #<%= FrmReklame_jbb.FRM_NAME_REKLAME_JBB%>").serialize(),
                        cache	    : false,
                        dataType        : 'json',
                        success         : function(data){
                            $("#contentManualPay").html(""+data.htmldata);
                            addRealInput("#<%= FrmReklame_jbb.FRM_NAME_REKLAME_JBB%> #tagihan","#<%= FrmReklame_jbb.FRM_NAME_REKLAME_JBB%> #tagihanHide");
                            if(data.staus == '0'){
                                $("#<%= FrmReklame_jbb.FRM_NAME_REKLAME_JBB%> #btnTambahBayar").show();
                            }
                        }
                    });
                }

                //untuk search kelurahan /desa
                changeKecamatan();
                //prosesChangeKec();
                function changeKecamatan(){
                    $("#FRM_SEARCH #<%=FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_KEC_ID]%>").change(function (){
                        prosesChangeKec();
                    });
                }
                function prosesChangeKec(){
                    var idKecamatan = $("#FRM_SEARCH #<%=FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_KEC_ID]%>").val();
                    $.ajax({
                        type        : "POST",
                        url         : "<%= approot %>/PelaporanPajakReklame?command=1353&kdKecamatan="+idKecamatan,
                        cache       : false,
                        dataType    : 'json',
                        success     : function(data){
                            $("#FRM_SEARCH #<%=FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_KEL_ID]%>").html(""+data.dataHtml);
                        }
                    });
                }
                function printlaporan(){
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
                function delReturn(){
                    $(".btnHapusReturn").click(function (){
                        swal({
                        title: "Apakah Benar ?",
                        text: "Anda Ingin Menghapus Penarikan",
                        icon: "info",
                        buttons: true,
                        dangerMode: true,
                        })
                        .then((willDelete) => {
                            if (willDelete) {
                                $("#modal-loading").modal({backdrop: 'static', keyboard: false});
                                $("#modal-loading").modal("show");
                                
                                var dataDel = $(this).val();
                                var data = "command=<%=Command.DELETE%>&action=delReturnJbb&jbbid="+dataDel;
                                $.ajax({
                                    type            : "POST",
                                    url             : "<%= approot %>/jbbAjax?"+data,
                                    cache           : false,
                                    dataType        : 'json',
                                    success         : function(data){
                                        swal(""+data.respon, "", ""+data.status);
                                        $("#modal-loading").modal("hide");
                                    },
                                    error : function(data){
                                        swal(""+data, "", "success");
                                    }
                                }).done(function(){
                                    tabelListJbbblmpengembali();
                                });
                            } else {
                                swal("Batal Menghapus Penarikan");
                            }
                        });
                    });
                }
                function editjbb(){
                    $("#btneditjbb").click(function (){
                        $("#mdleditjbb .modal-title").html("Edit JBB");
                        var oidData = $(this).val();
                        var data = "?command=<%=Command.LOAD%>&action=editreturnjbb&rekmaindata="+oidData;
                        $.ajax({
                            type        : "POST",
                            url         : "<%= approot %>/jbbAjax"+data,
                            cache       : false,
                            dataType    : 'json',
                            success     : function(data){
                                $("#mdleditjbb .addedit_system").html(""+data.datahtml);
                                $("#mdleditjbb").modal({backdrop: 'static', keyboard: false});
                                $('#mdleditjbb').modal("show");
                            }
                        });
                    });
                }
                $("#btnubahjbb").click(function (){
                    swal({
                        title       : "Apakah Benar ?",
                        text        : "Anda Ingin Mengubah Penarikan Jbb",
                        icon        : "info",
                        buttons     : true,
                        dangerMode  : true,
                    }).then((willDelete) => {
                        if (willDelete) {
                            $("#modal-loading").modal({backdrop: 'static', keyboard: false});
                            $("#modal-loading").modal("show");

                            var dataDel = $(this).val();
                            var data = "command=<%=Command.SAVE%>&action=editjbbreturn&userid=<%=userId%>";
                            $.ajax({
                                type            : "POST",
                                url             : "<%= approot %>/jbbAjax?"+data,
                                data            : $("#<%=FrmReklame_jbb.FRM_NAME_REKLAME_JBB%>").serialize(),
                                cache           : false,
                                dataType        : 'json',
                                success         : function(data){
                                    swal(""+data.respon, "", ""+data.status);
                                    $("#modal-loading").modal("hide");
                                    if(data.status == "success"){
                                        $('#mdleditjbb').modal("hide");
                                    }
                                },
                                error : function(data){
                                    swal(""+data, "", "success");
                                }
                            }).done(function(){
                                tabelListJbbblmpengembali();
                            });
                        } else {
                            swal("Batal Mengubah Penarikan Jbb");
                        }
                    });
                });
                
                //print
                $("#printdata").click(function (){
                    var dataSearch = $("#FRM_SEARCH").serialize();
                    var schRamdom = $('#FRM_SEARCH #multisearch').val();
                    window.open('<%= approot %>/<%=folder%>/print/print_paper/print_rek_sdh_pengembalian.jsp?'+dataSearch+'&DataTabelSch='+schRamdom);
                });
            });

            function cmdPrintPdf(){
                var dataSearch = $("#FRM_SEARCH").serialize();
                var myWindow = window.open("<%=approot%>/servlet/com.dimata.wpupload.print.report_jbb_pdf_tagihan?"+dataSearch,"",'scrollbars=yes,status=yes,width=750,height=600,resizable=yes');
                if (window.focus) 
                 {
                   myWindow.focus();
                 }
            }
            function cmdPrintExcel(){
                var schRamdom = $('#FRM_SEARCH #multisearch').val();
                var dataSearch = $("#FRM_SEARCH").serialize();
                var myWindow = window.open("print/rekljbb-report-sdh-pengembali.jsp?"+dataSearch+"&DataTabelSch="+schRamdom,"",'scrollbars=yes,status=yes,width=750,height=600,resizable=yes');
                if (window.focus) 
                 {
                   myWindow.focus();
                 }
            }
        </script>
    </body>
</html>