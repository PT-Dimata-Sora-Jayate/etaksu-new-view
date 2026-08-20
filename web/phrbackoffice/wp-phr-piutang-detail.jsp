<%@page import="com.dimata.webclient.EchoTest"%>
<%@page import="com.dimata.common.entity.system.PstSystemProperty"%>
<%@page import="com.dimata.common.entity.system.SystemProperty"%>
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
    phr = "active";
    phr1 = "active";
    phrChild = "show";
    phrChild1 = "show";
%>
<!DOCTYPE html>
<html lang="en">
    <head>
        <meta charset="utf-8" />
        <meta http-equiv="X-UA-Compatible" content="IE=edge" />
        <meta name="viewport" content="width=device-width, initial-scale=1, shrink-to-fit=no" />
        <meta name="description" content="" />
        <meta name="author" content="" />
        <title>Laporan Piutang PHR | <%=appName%></title>
        <link href="<%=approot%>/imgcompany/tabanan.png" rel="shortcut icon" />
        <link href="css/styles.css" rel="stylesheet" />
        <link href="css/dashboard/dataTables.bootstrap4.min.css" rel="stylesheet" crossorigin="anonymous" />
        
    </head>
    <% 
        SystemProperty systemProperty = new SystemProperty();
        Vector listViewSysProp = PstSystemProperty.list(0, 0, "`SYSPROP_ID`=504404721012714166", ""); 
        String laporanNotifReklame = PstSystemProperty.getValueByName("DOC_PEMBERITAHUAN_REKLAME");
        systemProperty = (SystemProperty) listViewSysProp.get(0);

        Calendar cal = Calendar.getInstance();
        cal.setTime(new Date());
        int month = cal.get(Calendar.MONTH);
        String monthDisplay = "";
        int currentYear =  cal.get(Calendar.YEAR);//Calendar.getInstance().get(Calendar.YEAR);
        int nowYear = currentYear;
        int nowMonth = month+1;
        int nowDate = cal.get(Calendar.DATE);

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

        Date current = new Date();
        SimpleDateFormat frmt = new SimpleDateFormat("yyyy-MM-dd");
        String date = frmt.format(current);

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
                        <h1 class="mt-2">PIUTANG PHR DETAIL</h1>
                        <div class="card mb-4 mt-4">
                            <div class="card-header">
                                <i class="fas fa-table mr-1"></i>
                                List Piutang PHR Detail
                            </div>
                            <form name="FRM_SEARCH" id="FRM_SEARCH" method="POST">
                                <div class="col-lg-10" id="menuSearch">
                                    <div class="row">
                                        <div class="col-sm-3">
                                            <div class="input-group mt-4">
                                                <span  class="input-group-text">Berdasarkan</span >
                                                <select id="baseOn" style="float: left" name="baseOn" class="form-control searchData">
                                                    <option value="0"selected>--  Massa Pajak   --</option>
                                                    <option value="1" >--  Ketetapan   --</option>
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
                                                    <option value="4">--  Jatuh Tempo  --</option>
                                                    <option value="5">--  Range Tahun  --</option>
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
                                                <select id="schDocType" multiple="multiple" style="float: left" name="schDocType" class="form-control searchData">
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
                                        <div class="col-sm-6" id="searchRangeTahun" style="display: none">
                                            <div class="input-group mt-4" >
                                                <% String tooltipRangeTahun = "data-bs-toggle='tooltip' data-bs-placement='top' title='Dicari Dari Masa Dan Tahun Pajak'"; %>
                                                <span  class="input-group-text" <%=tooltipBulan%> >Tahun</span>
                                                <%=ControlCombo.tahun("searchRangeThAwal", null,String.valueOf(currentYear), years_key, years_value, "  style='float: left;'"+tooltipRangeTahun+"", "form-control searchData") %>
                                                <%=ControlCombo.tahun("searchRangeThAkhir", null, String.valueOf(currentYear), years_key, years_value, "style='float: left;'"+tooltipRangeTahun+"", "form-control searchData") %>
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
                                <%if(userSession.checkPrivG1G2ObjCommand(AppObjInfo.G1_I_TAKSU_INSTANSI,AppObjInfo.G2_INSTANSI_PHR,AppObjInfo.OBJ_IN_PHR_PIUTANG_DET, AppObjInfo.COMMAND_PRINT)){%>
                                <div style="float: right;margin-right: 10px">
                                    <button  onclick="javascript:cmdPrintExcel()" type="button" class="btn btn-outline-secondary btn-sm pull-left">To Excel</button>
                                </div>
<!--                                <div style="float: right;margin-right: 10px">
                                    <button onclick="javascript:cmdPrintPdf()" type="button" class="btn btn-outline-secondary btn-sm pull-left">Print Pdf</button>  
                                </div>-->
                                <%}%>
                            </div>
                            <div class="card-body">
                                <div class="table-responsive">
                                    <table class="table table-bordered" id="tbpiutangdetailphr" width="100%" cellspacing="0">
                                        <thead>
                                            <tr>
                                                <th>NPWPD</th>
                                                <th>NO KETETAPAN</th>
                                                <th>TANGGAL</th>
                                                <th>NAMA WP</th>
                                                <th>JENIS USAHA</th>
                                                <th>TYPE LAPOR</th>
                                                <th>BULAN</th>
                                                <th>TAHUN</th>
                                                <th>PAJAK</th>
                                                <th>REALISASI</th>
                                                <th>PIUTANG</th>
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
                    <form id="changeTanggalTerima" enctype="multipart/form-data">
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
                                <input type="button" value="Simpan" id="btnActionTanggalTerima" class="btn btn-success">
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
        <!-- Include the default stylesheet -->
        <link rel="stylesheet" type="text/css" href="js/multiSelect/multiSelect.css">
        <!-- Include plugin -->
        <script src="js/multiSelect/multiSelect.js"></script>
        
        <script type="text/javascript">
            $(document).ready(function(){
                //==============================end show jenis pajak===========================
                $("#FRM_DATE_FIRST").val("<%=date%>");
                $("#FRM_DATE_LAST").val("<%=date%>");

                //change menu search
                $(".searchData").change(function (){
                    tbpiutangdetailphr();
                });
                
                $(".btncari").click(function (){
                    tbpiutangdetailphr();
                });

                $("#FRM_FIND_DATE_TO").change(function(){
                    tbpiutangdetailphr();
                });
                $("#FRM_FIND_DATE_FROM").change(function(){
                    tbpiutangdetailphr();
                });

                $("#FRM_FIND_DATE_BDNUSAHA").change(function(){
                    tbpiutangdetailphr();
                });

                //change jenis pajak
                $("#schJenisPajak").change(function (){
                    var jenisPajak = $(this).val();
                    tampilketetapan(jenisPajak);
                    chgPajak(jenisPajak);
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
                        $("#searchRangeTahun").hide();
                    }else if(search == 2){
                        //bulan
                        $("#searchPerHari").hide();
                        $("#searchPerBulan").show();
                        $("#searchPerTahun").hide();
                        $("#searchJthTempo").hide();
                        $("#searchRangeTahun").hide();
                    }else if(search == 3){
                        //tahun
                        $("#searchPerHari").hide();
                        $("#searchPerBulan").hide();
                        $("#searchPerTahun").show();
                        $("#searchJthTempo").hide();
                        $("#searchRangeTahun").hide();
                    }else if(search == 4){
                        //tahun
                        $("#searchPerHari").hide();
                        $("#searchPerBulan").hide();
                        $("#searchPerTahun").hide();
                        $("#searchJthTempo").show();
                        $("#searchRangeTahun").hide();
                    }else if(search == 5){
                        $("#searchPerHari").hide();
                        $("#searchPerBulan").hide();
                        $("#searchPerTahun").hide();
                        $("#searchJthTempo").hide();
                        $("#searchRangeTahun").show();
                    }else{
                        $("#searchPerHari").hide();
                        $("#searchPerBulan").hide();
                        $("#searchPerTahun").hide();
                        $("#searchJthTempo").hide();
                        $("#searchRangeTahun").hide();
                    }
                });
                //==============================end show jenis pajak===========================
                $("#FRM_DATE_FIRST").val("<%=date%>");
                $("#FRM_DATE_LAST").val("<%=date%>");
                //change jenis pajak
                $("#schJenisPajak").change(function (){
                    var jenisPajak = $(this).val();
                    tampilketetapan(jenisPajak);
                    chgPajak(jenisPajak);
                });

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
                abtJenis(""+<%=AppSetting.TYPE_REPORT_ABT%>);
                function abtJenis(oidJenisPajak){
                    $.ajax({
                        type        : "POST",
                        url         : "<%= approot %>/PelaporanPajakHandler?command=<%=Command.ABT_JENIS_D_DOWN%>&abtJenis="+oidJenisPajak,
                        cache       : false,
                        dataType    : 'json',
                        success     : function(data){
                            var ketetapan = data.aaData;
                            var datas = ketetapan.toString();
                            var dataketetapan = datas.replace(/,/g, '');
                            $("#schAbtJenis").html("<option value=''>--select--</option>"+dataketetapan);
                        }
                    });
                }

                //Jenis Dokumen
                tampilketetapan(""+<%=AppSetting.TYPE_REPORT_PHR %>);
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
                            $('#schDocType').multipleSelect();
                        }
                    });
                }
                
                tbpiutangdetailphr();
                function tbpiutangdetailphr(){
                    var dataSearch = $("#FRM_SEARCH").serialize();
                    $('#tbpiutangdetailphr').dataTable({
                        "destroy"           : true,
                        "bJQueryUI"         : true,
                        "sPaginationType"   : "full_numbers",
                        "iDisplayLength"    :10,
                        "bServerSide"       : true,
                        "searching"         : false,
                        "sAjaxSource"       : "<%= approot%>/laporanPiutangAjax?command=<%= Command.LOAD%>&table=13&user=0&"+dataSearch,
                        "aoColumns"         :   
                                            [
                                                {"sWidth" : "2%","bSearchable" : false, "bVisible" : true,"bSortable" : true  },
                                                {"sWidth" : "2%","bSortable" : true },
                                                {"sWidth" : "2%","bSortable" : true },
                                                {"sWidth" : "2%","bSortable" : true },
                                                {"sWidth" : "2%","bSortable" : true },
                                                {"sWidth" : "2%","bSortable" : true },
                                                {"sWidth" : "2%","bSortable" : true },
                                                {"sWidth" : "2%","bSortable" : true },
                                                {"sWidth" : "2%","bSortable" : true },
                                                {"sWidth" : "2%","bSortable" : true },
                                                {"sWidth" : "2%","bSortable" : true }
                                            ]
                    });
                }

                $('#tbpiutangdetailphr').on( 'processing.dt', function ( e, settings, processing ) {
                        if(processing){
                            $('#tbpiutangdetailphr').hide();
                            $('#conLoading').show();
                        }else{
                            $('#tbpiutangdetailphr').show();
                            $('#conLoading').hide();
                        }
                }).dataTable();

            });
            function cmdPrintPdf(){
                var dataSearch = $("#FRM_SEARCH").serialize();
                var myWindow = window.open("<%=approot%>/servlet/com.dimata.wpupload.print.report_phr_pdf_piutangbadan?"+dataSearch,"",'scrollbars=yes,status=yes,width=750,height=600,resizable=yes');
                if (window.focus) 
                 {
                   myWindow.focus();
                 }
            }
            function cmdPrintExcel(){
                var randomSearch = $('.dataTables_filter input').val();
                var dataSearch = $("#FRM_SEARCH").serialize();
                var myWindow = window.open("print/phr_report_piutang_detail.jsp?"+dataSearch+"&randomsearch="+randomSearch,"",'scrollbars=yes,status=yes,width=750,height=600,resizable=yes');
                if (window.focus) 
                 {
                   myWindow.focus();
                 }
            }

            //========================== function ==============================
            //show jenis pajak
            function jenisPajak(){
                $.ajax({
                    type	: "POST",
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
        </script>
    </body>
</html>
