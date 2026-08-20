<%@page import="com.dimata.common.entity.system.PstSystemProperty"%>
<%@page import="com.dimata.wpupload.entity.esptpd.PstESPTPD"%>
<%@page import="com.dimata.dtaxintegration.form.payment.FrmPaymentPhr"%>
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
    phrChild = "show";
%>
<!DOCTYPE html>
<html lang="en">
    <head>
        <meta charset="utf-8" />
        <meta http-equiv="X-UA-Compatible" content="IE=edge" />
        <meta name="viewport" content="width=device-width, initial-scale=1, shrink-to-fit=no" />
        <meta name="description" content="" />
        <meta name="author" content="" />
        <title>Laporan PHR | <%=appName%></title>
        <link href="<%=approot%>/imgcompany/tabanan.png" rel="shortcut icon" />
        <link href="css/styles.css" rel="stylesheet" />
        <link href="css/dashboard/dataTables.bootstrap4.min.css" rel="stylesheet" crossorigin="anonymous" />
        <style type="text/css">
            #dataList li{
                background-color: #cccccc;
                height: 30px;
                line-height: 30px;
            }
            #dataList li button{
                width: 100%;
                background-color: transparent;
                border: none;
            }
            #dataList li:hover{
                background-color: #ffffff;
            }
        </style>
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
                        <h1 class="mt-2">SUDAH BAYAR PHR</h1>
                        <div class="card mb-4 mt-4">
                            <div class="card-header">
                                <i class="fas fa-table mr-1"></i>
                                List Sudah Bayar PHR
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
                                                <select id="schDocType" style="float: left" name="schDocType" class="form-control searchData">
                                                    <option value="">--select--</option>
                                                </select>
                                            </div>
                                        </div>
                                        <div class="col-sm-3">
                                            <div class="input-group mt-4">
                                                <span  class="input-group-text">Jenis Bayar</span >
                                                <select id="schJenisPembayaraan" style="float: left" name="schJenisPembayaraan" class="form-control searchData">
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
                                <%if(userSession.checkPrivG1G2ObjCommand(AppObjInfo.G1_I_TAKSU_INSTANSI,AppObjInfo.G2_INSTANSI_PHR,AppObjInfo.OBJ_IN_PHR_SDH, AppObjInfo.COMMAND_PRINT)){%> 
                                <div style="float: right;margin-right: 10px">
                                    <button  onclick="javascript:cmdPrintExcel()" type="button" class="btn btn-outline-secondary btn-sm pull-left">To Excel</button>
                                </div>
                                <div style="float: right;margin-right: 10px">
                                    <button onclick="javascript:cmdPrintPdf()" type="button" class="btn btn-outline-secondary btn-sm pull-left">Print Pdf</button>  
                                </div>
                                <%}%>
<!--                                <div style="float: right;margin-right: 10px">
                                    <button  type="button" value="0" class="btn btn-outline-secondary btn-sm  btnTbhBayar" id="btnTbhBayar">Tambah</button>
                                </div>-->
                            </div>
                            <div class="card-body">
                                <div class="table-responsive">
                                    <table class="table table-bordered" style="font-size:  14px" id="tbsudahbayarphr" width="100%" cellspacing="0">
                                        <thead>
                                            <tr>
                                                <th>NPWPD</th>
                                                <th>TANGGAL BAYAR</th>
                                                <th>NO. TAGIHN</th>
                                                <th>JENIS LAPOR</th>
                                                <th>NAMA BADAN</th>
                                                <th>JENIS USAHA</th>
                                                <th>BULAN</th>
                                                <th>TAHUN</th>
                                                <th>PAJAK</th>
                                                <th>JENIS BAYAR</th>
                                                <th>POKOK</th>
                                                <th>DENDA</th>
                                                <th>TOTAL BAYAR</th>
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
        
        <!-- modal untuk report -->
        <div id="reportSPT"  class="modal fade modal-lg-report modals" tabindex="-1">
            <div class="modal-dialog modal-xl">
                <div class="modal-content">

                    <div class="modal-header">
                        <h4 class="modal-title"></h4>
                        <button type="button" class="close" data-dismiss="modal" aria-hidden="true">&times;</button>
                    </div>
                    <div class="modal-body" >
                         <div id="map">
                            <iframe id="iniiframe" style="zoom:0.60" width="99.6%" height="920" frameborder="0"></iframe>
                         </div>
                    </div>
                    <div class="modal-footer">
                        <button type="button" data-dismiss="modal" class="btn btn-danger">Tutup</button>
                    </div>
                </div>
            </div>
        </div>

        <!--modal tambah bayar-->
        <div id="add-edit-modal modalTbhBayar" class="modal fade modalTbhBayar">
            <div class="modal-dialog modal-xl">
                <div class="modal-content">
                    <div class="modal-header">
                        <h4 class="modal-title">Tambah Pembayaran</h4>
                        <button type="button" class="close" data-dismiss="modal" aria-hidden="true">&times;</button>
                    </div>
                    <form id="<%=  FrmPaymentPhr.FRM_NAME_PAYMENTPHR %>" enctype="multipart/form-data">
                        <input type="hidden" name="FRM_FIELD_DATA_FOR" id="generaldatafor">
                        <input type="hidden" name="command" value="<%= Command.SAVE %>">       
                        <div class="modal-body addedit_system formManualPay">
<!--                            <div class="row">
                                <div class="col-md-12">
                                    <div class="box-body addedit_system formManualPay">
                                    </div>
                                </div>
                            </div>-->
                        </div>
                        <div class="modal-footer formManualPayFooter">
                            <!--<button type="button" data-dismiss="modal" class="btn btn-danger">Tutup</button>-->
                        </div>
                    </form>
                </div>
            </div>
        </div>
                        <!--add or edit-->
        <div id="add-edit-modal" class="modal fade" style="display: none">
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
                            <input type="button" value="Simpan" id="btnsimpanlaporan" class="btn btn-success">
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
                jenisPajak();
                //hitung denda
                $(".addedit_system_edit_laporan").on("keyup",".calPajak",function (){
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
                    //mustPaid = ((parseFloat(sumPajak) + parseFloat(serviceTax)) + parseFloat(denda)).toFixed(2);//awalnya isi math.round white denda
                    mustPaid = ((parseFloat(sumPajak) + parseFloat(serviceTax))).toFixed(2);//awalnya isi math.round whiteout denda

                    //console.log(parseFloat(sumPajak)+","+parseFloat(serviceTax)+","+parseFloat(denda));
                    //alert(serviceTax+" "+sumPajak+" "+mustPaid+" "+denda);
                    //alert(denda); 11,355,356
                    var serviceTaxview =Math.floor(parseFloat(serviceTax));
                    $("#<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_SERVICE_TAX] %>").val(serviceTaxview.toLocaleString());//alert(serviceTax);

                    var services = Math.floor(parseFloat(jumlahService));
                    $("#<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_JUMLAM_SERVICE] %>").val(services.toLocaleString());//alert(serviceTax);

                    var sumPajakview = Math.floor( parseFloat(sumPajak));
                    $("#<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_JUMLAH_PAJAK] %>").val(sumPajakview.toLocaleString());

                    var mustPaidview = Math.floor( parseFloat(mustPaid));
                    $("#<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_HARUS_DIBAYAR] %>").val(mustPaidview.toLocaleString());

                    var dendaview = 0;
                    //alert(jenisPajak);
                    if(jenisPajak != <%=AppSetting.TYPE_REPORT_REKLAME%> && jenisPajak != <%=AppSetting.TYPE_REPORT_ABT %>){
                        dendaview = Math.floor( parseFloat(denda));
                    }
                    $("#<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_DENDA] %>").val(dendaview.toLocaleString());

                    var omset = Math.floor(parseFloat(omset));
                    $("#<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_JUMLAM_OMZET] %>").val(omset.toLocaleString());
                });

                //==============================end show jenis pajak===========================
                $("#FRM_DATE_FIRST").val("<%=date%>");
                $("#FRM_DATE_LAST").val("<%=date%>");


                var tglawal = $("#FRM_DATE_FIRST").val();
                var tglakhir = $("#FRM_DATE_LAST").val();

                function privilage(){
                    //privilage save,edit delete
                    <%if(userSession.checkPrivG1G2ObjCommand(AppObjInfo.G1_I_TAKSU_INSTANSI,AppObjInfo.G2_INSTANSI_PHR,AppObjInfo.OBJ_IN_PHR_SDH, AppObjInfo.COMMAND_PRINT) != true){%> 
                    $("#tbsudahbayarphr #print").remove();<%}%> 
                    <%if(userSession.checkPrivG1G2ObjCommand(AppObjInfo.G1_I_TAKSU_INSTANSI,AppObjInfo.G2_INSTANSI_PHR,AppObjInfo.OBJ_IN_PHR_SDH, AppObjInfo.COMMAND_UPDATE) != true){%> 
                    $("#tbsudahbayarphr .btneditpelaporan").remove();<%}%> 
                }
                
                //btn cari
                $(".btncari").click(function (){
                    tbsudahbayarphr();
                });
                
                tbsudahbayarphr();
                function tbsudahbayarphr(){
                    var dataSearch = $("#FRM_SEARCH").serialize();
                    $('#tbsudahbayarphr').dataTable({
                        "destroy"           : true,
                        "bJQueryUI"         : true,
                        "sPaginationType"   : "full_numbers",
                        "iDisplayLength"    :10,
                        "bProcessing"       : false,
                        "bServerSide"       : true,
                        "searching"         : false,
                        "sAjaxSource"       : "<%= approot%>/sudahBayarAjax?command=<%= Command.LOAD%>&table=5&user=0&"+dataSearch,
                        "aoColumns"         :   
                                            [
                                                {"sWidth" : "2%","bSearchable" : true, "bVisible" : true, "asSorting" : [ "desc" ] },
                                                {"sWidth" : "2%","bSortable" : true },//1
                                                {"sWidth" : "2%","bSortable" : true },//1
                                                {"sWidth" : "2%","bSortable" : true },//1
                                                {"sWidth" : "2%","bSortable" : true },//1
                                                {"sWidth" : "2%","bSortable" : true },//2
                                                {"sWidth" : "2%","bSortable" : true },//3
                                                {"sWidth" : "2%","bSortable" : true },//4
                                                {"sWidth" : "3%","bSortable" : true ,sClass: "alignRight"},//5
                                                {"sWidth" : "3%","bSortable" : true ,sClass: "alignRight"},
                                                {"sWidth" : "3%","bSortable" : true ,sClass: "alignRight"},
                                                {"sWidth" : "3%","bSortable" : true },
                                                {"sWidth" : "3%","bSortable" : true },
                                                {"sWidth" : "10%","bSortable" : false}
                                            ],
                        "initComplete": function(settings, json) {
                            //printSptLampiran();
                        },
                        "fnDrawCallback": function( oSettings ) {
                            printSptLampiran();
                            privilage();
                        } 
                    });
                    $('#tbsudahbayarphr').on( 'processing.dt', function ( e, settings, processing ) {
                        if(processing){
                            $('#tbsudahbayarphr').hide();
                            $('#conLoading').show();
                        }else{
                            $('#tbsudahbayarphr').show();
                            $('#conLoading').hide();
                        }
                    }).dataTable();
                }

                 $("#tbsudahbayarphr").on("click",".btneditpelaporan",function(){
                    var data = $(this).val();
                    //alert(data);
                    $.ajax({
                        type	    : "POST",
                        url             : "<%= approot %>/sudahBayarAjax?command=1345&userid="+data+"",
                        cache	    : false,
                        success         : function(data){
                            $(".addedit_system_edit_laporan").html(data);
                            $(".modal-title").html("Edit Laporan");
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
                        $('#add-edit-modal').modal("show");
                    });
                    $('#add-edit-modal').modal("show");
                });

                //    =====================end cout jumlah pajak abt=============================
                $(".addedit_system_edit_laporan").on("focusout",".totalvolume",function (){
                    var totalVal = $(this).val();
                    var oidBadan = $("#oid_badan").val();
                    $.ajax({
                        type        : "POST",
                        url         : "<%= approot %>/sudahBayarAjax?command=<%=Command.POST%>&dataproses=coutvolume&totalVal="+totalVal+"&oidbadan="+oidBadan+"",
                        cache       : false,
                        dataType    : 'json',
                        success     : function(data){
                            //$("#abt_table_data").html(""+data.datatable);
                            $(".jmlpajak").val(""+data.jmlpajak);
                            $(".hrsbayar").val(""+data.jmlpajak);
                            }
                    });
                });

                //modal manual pay
                $("#btnTbhBayar").click(function (){
                    $(".modalTbhBayar").modal("show");
                    $.ajax({
                        type	    : "POST",
                        url	    : "<%= approot %>/sudahBayarAjax?command=<%=Command.SHOW_MODAL %>&typeModal=<%=Command.MOD_MANUAL_PAY %>",
                        cache	    : false,
                        success     : function(data){
                            $(".formManualPay").html(""+data);
                        }
                    });
                });

                //cari tagihan keyup #resultPayment 
                $(".formManualPay").on("keyup",".searchPayment",function (){
                    autoComplete();
                });
                function autoComplete(){
                    var dataTagigan = $("#searchPayment").val();
                    $("#oidTagigan").val("");
                    $("#contentManualPay").html("");
                    var data = "command=<%=Command.AUTO_COMPLETE %>&dataPayment="+dataTagigan+"&pajak='<%=AppSetting.TYPE_REPORT_PHR %>'";
                    $.ajax({
                        type	    : "POST",
                        url	    : "<%= approot %>/sudahBayarAjax?"+data+"",
                        cache	    : false,
                        success    : function(data){
                            $("#dataList").html(""+data);
                        }
                    });
                }

                //click result auto complite
                 $(".formManualPay").on("click","#getDataPaymnet",function (){
                    $("#dataList").html("");
                    var oidPayment = $(this).val();
                    var oidPaymentNpwpd = $(this).data("npwpd");
                    var tahun = $(this).data("tahun");
                    var massa = $(this).data("masa");

                    var displayMasa = "";
                    if(massa >=10){
                        displayMasa = massa;
                    }else{
                        displayMasa = "0"+massa;
                    }
                    $("#oidTagigan").val(oidPayment);
                    $("#searchPayment").val(oidPaymentNpwpd);
                    $("#<%=FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_TAHUN_PAJAK]%>_FIND").val(tahun);
                    $("#<%=FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_MASA_PAJAK]%>_FIND").val(""+displayMasa);
                    cariTagihan();
                });

                //btn cari tagihan  
                $(".formManualPay").on("click","#btnCariTagihan",function (){
                    cariTagihan();
                });
                function cariTagihan(){
                    $("#contentManualPay").html("<center>Mohon Tunggu.....</center>");
                    var oidPaymentNpwpd = $("#searchPayment").val();
                    var oidPayment = $("#oidTagigan").val();
                    var tahun = $("#<%=FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_TAHUN_PAJAK]%>_FIND").val();
                    var masa = $("#<%=FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_MASA_PAJAK]%>_FIND").val();
        //            alert(masa +","+tahun);
                    $.ajax({
                        type	    : "POST",
                        url	    : "<%= approot %>/sudahBayarAjax?command=<%=Command.SHOW_MODAL %>&typeModal=<%=Command.MOD_CONTENT_MANUAL_PAY %>&oidPayment="+oidPayment+"&oidPaymentNpwpd="+oidPaymentNpwpd+"&tahun="+tahun+"&masa="+masa,
                        cache	    : false,
                        dataType    : 'json',
                        success     : function(data){
                            $("#contentManualPay").html(""+data.modal);
                            $(".formManualPayFooter").html(""+data.modalFooter);
                            $("#tamggalBayar").val(tmt());
                        }
                    });
                }

                //btn cari tagihan  
                $(".formManualPay").on("click",".btnDelTagihanDiBank",function (){
                    var oidTagihan = $(this).val();
                    var jenisPajak = $(this).data("jenis");
                    var tagihan = parseInt($("#tagihan").val());
                    alert(tagihan);
                    swal({
                        title       : "Pemberitahuan",
                        text        : "Apakah Anda Ingin Menghapus Tagihan Ini Di Bank ?",
                        icon        : "info",
                        buttons     : true,
                        dangerMode  : true,
                    }).then((willSave) => {
                        if (willSave){
                            $("#contentManualPay").html("<center>Mohon Tunggu.....</center>");
                            $.ajax({
                                type	    : "POST",
                                url	    : "<%= approot %>/sudahBayarAjax?command=<%=Command.DELETE %>&typeDel=<%=Command.DELETE_TO_BANK%>&oidTagihan="+oidTagihan+"&jenisPajak="+jenisPajak,
                                cache	    : false,
                                success    : function(data){
                                    if(data=='00'){
                                        swal({
                                            icon: "success",
                                            text: "Berhasil Menghapus Data",
                                          });
                                    }else{
                                        swal({
                                            icon: "error",
                                            text: "Gagal Menghapus Data",
                                          });
                                    }
                                },error : function(data){
                                }
                                }).done(function(){
                                    $("#btnCariTagihan").click();
                                });
                        }else{
                            swal({
                                icon: "info",
                                text: "Batal Menghapus Tagihan",
                              });
                        }
                    });     
                });

                //tagihan keyup 
                $(".formManualPay").on("keyup","#tagihan",function (){
                    var tagigan = parseInt($("#tagihan").val());
                    var tagiganReal = parseInt($("#tagihanHide").val());
                    var balance = tagiganReal;
                    if($("#tagihan").val() != ""){
                        balance = tagiganReal - tagigan;
                    }
                    $("#tagihanNb").val(balance);
                });

                //tambah bayar
                $(".formManualPayFooter").on("click","#btnTambahBayar",function (){
                    tbhBayar();
                });
                $(".formManualPay").on("click","#btnTambahBayar",function (){
                    tbhBayar();
                });
                function tbhBayar(){
                    var tagihan = parseInt($("#tagihan").val());
                    var tagiganReal = parseInt($("#tagihanHide").val());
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
                            $("#modal-loading").modal({backdrop: 'static', keyboard: false});
                            $("#modal-loading").modal("show");
                            $.ajax({
                                type	    : "POST",
                                url	    : "<%= approot %>/sudahBayarAjax?command=<%=Command.SAVE %>&typeSave=<%=Command.ADD_PAYMENT%>",
                                data        : {
                                                "typeBayar" : typeBayar,
                                                "tagihan" : tagihan,
                                                "noTagihan" : oidTagigan,
                                                "tanggalTransaksi" : transaksiDate,
                                                "jenisPajak" : jenisPajak
                                              },
                                cache	    : false,
                                dataType    : 'json',
                                success    : function(data){
                                    if(data.status == 0){
                                        $("#modal-loading").modal("hide");
                                        swal({
                                            icon: "success",
                                            text: ""+data.respon,
                                          });
                                          $(".modalTbhBayar").modal("hide");
                                    }else{
                                        swal({
                                            icon: "error",
                                            text: ""+data.respon,
                                          });
                                    }
                                },error : function(data){
                                }
                                }).done(function(){
                                    tbsudahbayarphr();
                                });
                        }else{
                            swal({
                                icon: "info",
                                text: "Batal Menambah Pembayaran",
                              });
                        }
                    });
                    }else{
                        swal({
                            icon: "info",
                            text: "Jumlah Tagihan Belum Sama",
                        });
                    }
                }

                //edit laporan
                $("#btnsimpanlaporan").click(function (){
                    cekmasa();
                    //remove coma
                    var jenisWp = $("#jenisWp").val();
                    if(jenisWp != <%=AppSetting.TYPE_REPORT_ABT %>){
                        $("#<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_JUMLAM_OMZET] %>").val($("#<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_JUMLAM_OMZET] %>").val().replace(/,/g, ''));
                    }

                    $("#<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_JUMLAM_SERVICE] %>").val($("#<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_JUMLAM_SERVICE] %>").val().replace(/,/g, ''));
                    $("#<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_JUMLAH_PAJAK] %>").val($("#<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_JUMLAH_PAJAK] %>").val().replace(/,/g, ''));
                    $("#<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_SERVICE_TAX] %>").val($("#<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_SERVICE_TAX] %>").val().replace(/,/g, ''));
                    $("#<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_DENDA] %>").val($("#<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_DENDA] %>").val().replace(/,/g, ''));
                    $("#<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_HARUS_DIBAYAR] %>").val($("#<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_HARUS_DIBAYAR] %>").val().replace(/,/g, ''));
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
                            data	    : $("#<%= FrmESPTPD.FRM_NAME_ESPTPD %>").serialize(),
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
                                 $('#add-edit-modal').modal("hide");
                                 tbsudahbayarphr();
                            });
                        } else {
                          swal("Batal Mengubah data");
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
                });

                //change menu search
                $(".searchData").change(function (){
                    tbsudahbayarphr();
                });


                //========================== function ==============================
                //show jenis pajak
                jenisPajak();
                function jenisPajak(){
                    $.ajax({
                        type	    : "POST",
                        url	    : "<%= approot %>/PelaporanPajakHandler?command=9832",
                        cache	    : false,
                        dataType: 'json',
                        success    : function(data){
                            var ketetapan = data.aaData;
                            var datas = ketetapan.toString();
                            var dataketetapan = datas.replace(/,/g, '');
                            $("#schJenisPajak").html("<option value=''>--select--</option>"+dataketetapan);
                        }
                    });
                }

                //Jenis Dokumen
                tampilketetapan(""+<%=AppSetting.TYPE_REPORT_PHR %>);
                function tampilketetapan(oidJenisPajak){
                    $.ajax({
                        type	    : "POST",
                        url	    : "<%= approot %>/PelaporanPajakHandler?command=1223&level=4&pajak="+oidJenisPajak,
                        cache	    : false,
                        dataType: 'json',
                        success    : function(data){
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
                        type	    : "POST",
                        url	    : "<%= approot %>/PelaporanPajakHandler?command=<%=Command.ABT_JENIS_D_DOWN%>&abtJenis="+oidJenisPajak,
                        cache	    : false,
                        dataType: 'json',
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

                //cek masa laporan
                function cekmasa(){
                    var badan_id = $("#badanid").val();
                    var massa = $(".massa_pajak").val();
                    console.log(massa);
                    var kategori = $("#kategory_lapor").val();
                        $.ajax({
                        type	    : "POST",
                        url             : "<%= approot %>/PelaporanPajakHandler?command=2321&kodeId="+badan_id+"&bulanwp="+massa+"&kategori="+kategori+"",
                        cache	    : false,
                        dataType: 'json',
                        success         : function(data){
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

                function tmt(){
                    var tmtDate = "";
                    var d = new Date();
                    var date = d.getDate();
                    var bulan = d.getMonth();
                    var tahun = d.getFullYear();

                    var bulann = "";
                    var hari = "";
                    var bulan = parseInt(bulan)+1;
                    if(bulan<10){
                        bulann = "0"+bulan;
                    }else{
                        bulann = bulan;
                    }
                    if(date<10){
                        hari = "0"+date;
                    }else{
                        hari = date;
                    }

                    tmtDate = ""+tahun+"-"+bulann+"-"+hari;

        //            alert(tmtDate);
                    return tmtDate;
                }
                function printSptLampiran(){
                    $('.printLaporan').click(function(){
                        var masaPajak = $(this).data("masaPajak").toString();   
                        var npwpd = $(this).data("npwpd");
                        var tahunPajak = $(this).data("tahunPajak").toString();
                        var lampiran = $(this).data("lampiran").toString();
                        var id_badan = $(this).val();
                        var kategori = $(this).data("kategori").toString();

                        var parameter = npwpd + ' ' + masaPajak + ' ' + tahunPajak + ' ' + lampiran + ' ' + id_badan + ' <%=AppSetting.PRINT_SSPD%> 0';
                        <%if(printLocationType.equals("0")){%>
                            $('#map').toggle();
                            $('iframe').attr({"src":'<%= approot %>/<%=folder%>/autoprint.jsp?param='+parameter+''}); //wp-rpt-spt11.jsp?param='+parameter+''});
                            $('#reportSPT').modal({show:true});
                            $('#map').toggle();
                            $("#reportSPT .modal-title").html("Print Laporan");
                        <%}else if(printLocationType.equals("1")){%>
                             window.open('<%= approot %>/<%=folder%>/autoprint_newtab.jsp?param='+parameter+'');
                        <%}else{%>alert("System Prop Not Found");<%}%>
                    });

                }
            });
            function cmdPrintPdf(){
                var randomSearch = $('.dataTables_filter input').val();
                var dataSearch = $("#FRM_SEARCH").serialize();
                var myWindow = window.open("<%=approot%>/servlet/com.dimata.wpupload.print.phr_report_sudahbayar_pdf?"+dataSearch+"&randomsearch="+randomSearch,"",'scrollbars=yes,status=yes,width=750,height=600,resizable=yes');
                if (window.focus) 
                 {
                   myWindow.focus();
                 }
            }
            function cmdPrintExcel(){
                var randomSearch = $('.dataTables_filter input').val();
                var dataSearch = $("#FRM_SEARCH").serialize();
                var myWindow = window.open("print/phr_report_sudahbayar_excel.jsp?"+dataSearch+"&randomsearch="+randomSearch,"",'scrollbars=yes,status=yes,width=750,height=600,resizable=yes');
                if (window.focus) 
                 {
                   myWindow.focus();
                 }
            }
        </script>
    </body>
</html>
