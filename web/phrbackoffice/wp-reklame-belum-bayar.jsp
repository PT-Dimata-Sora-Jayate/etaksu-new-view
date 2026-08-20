<%@page import="com.dimata.wpupload.form.esptpd.FrmReklameSkpdDetail"%>
<%@page import="com.dimata.wpupload.entity.reklame.ReklameKategori"%>
<%@page import="com.dimata.wpupload.entity.reklame.PstReklameKategori"%>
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
    rek1 = "active";
    rekChild1 = "show";
%>
<!DOCTYPE html>
<html lang="en">
    <head>
        <meta charset="utf-8" />
        <meta http-equiv="X-UA-Compatible" content="IE=edge" />
        <meta name="viewport" content="width=device-width, initial-scale=1, shrink-to-fit=no" />
        <meta name="description" content="" />
        <meta name="author" content="" />
        <title>Laporan Reklame | <%=appName%></title>
        <link href="<%=approot%>/imgcompany/tabanan.png" rel="shortcut icon" />
        <link href="css/styles.css" rel="stylesheet" />
        <link href="https://cdn.datatables.net/1.10.20/css/dataTables.bootstrap4.min.css" rel="stylesheet" crossorigin="anonymous" />
        
    </head>
    <%
        String laporanNotifReklame = PstSystemProperty.getValueByName("DOC_PEMBERITAHUAN_REKLAME");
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
        for(int i=currentYear-limitYearFind;i<=currentYear+4;i++){
            years_key.add(""+i);
            years_value.add(""+i);
        }
        
        Date current = new Date();
        SimpleDateFormat frmt = new SimpleDateFormat("yyyy-MM-dd");
        String date = frmt.format(current);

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
        
        //jenis Rek
        Vector idjnskatKey = new Vector(1,1);
        Vector idjnsValue = new Vector(1,1);
        idjnskatKey.add("0");
        idjnsValue.add("Tampil Semua");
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
                        <h1 class="mt-2">LAPORAN REKLAME BELUM BAYAR</h1>
                        <div class="card mb-4 mt-4">
                            <div class="card-header">
                                <i class="fas fa-table mr-1"></i>
                                List Laporan Reklame Belum Bayar
                            </div>
                            <form name="FRM_SEARCH" id="FRM_SEARCH" method="POST">
                                <div class="col-lg-10" id="menuSearch">
                                    <div class="row">
                                        <div class="col-sm-3" style="display: none">
                                            <div class="input-group mt-4">
                                                <span  class="input-group-text">Status Tagihan</span >
                                                <select id="statusTagihan" style="float: left" name="statusTagihan" class="form-control searchData">
                                                    <option value="0">--  Tampil Semua   --</option>
                                                    <option value="1" selected="">--  Belum Bayar   --</option>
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
                                                <select id="schDocType" style="float: left" name="schDocType" class="form-control searchData">
                                                    <option value="">--select--</option>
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
                                        <div class="col-sm-3" style="display: none">
                                            <div class="input-group mt-4">
                                                <span  class="input-group-text">Jenis Usaha</span>
                                                <%=ControlCombo.draw("schJenisUsaha","-","", subjns_key, subjns_val, "style='float: left'", "form-control searchData")%>
                                            </div>
                                        </div>
                                        <div class="col-sm-3">
                                            <div class="input-group mt-4">
                                                <span  class="input-group-text">Kategori Reklame</span >
                                                <%= ControlCombo.draw(FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_ID_KATEGORI], null,"",idkat_key, idkat_value, "required='required' onchange='searchChangeKategoriRek()'", "form-control searchData") %>
                                            </div>
                                        </div>
                                        <div class="col-sm-3 jnsRek" style="display: none">
                                            <div class="input-group mt-4">
                                                <span  class="input-group-text">Jenis Reklame</span >
                                                <%= ControlCombo.draw(FrmReklameSkpdDetail.fieldNames[FrmReklameSkpdDetail.FRM_FIELD_REK_JENIS_ID], null,"",idjnskatKey, idjnsValue, "required='required'", "form-control searchData") %>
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
                                <%if(userSession.checkPrivG1G2ObjCommand(AppObjInfo.G1_I_TAKSU_INSTANSI,AppObjInfo.G2_INSTANSI_REKLAME,AppObjInfo.OBJ_IN_REKLAME_BLM, AppObjInfo.COMMAND_PRINT)){%>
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
                                    <table class="table table-bordered" style="font-size:  14px" id="tbReklameBlmBayar" width="100%" cellspacing="0">
                                        <thead>
                                            <tr>
                                                <th>NPWPD</th>
                                                <th>No.Tagihan</th>
                                                <th>No.Wajip Pajak</th>
                                                <th>Status</th>
                                                <th>Type Lapor</th>
                                                <th>Nama Badan</th>
                                                <th>Lama</th>
                                                <th>Isi Reklame</th>
                                                <th>Akhir Massa Pajak</th>
                                                <th>TGL Bayar</th>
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

        <!--add or edit-->
        <div id="add-edit-modal" tabindex="-1" class="modal fade">
            <div class="modal-dialog modal-xl">
                <div class="modal-content">
                    <div class="modal-header">
                        <h4 class="modal-title">Detail Tagihan</h4>
                        <button type="button" class="close" data-dismiss="modal" aria-hidden="true">&times;</button>
                    </div>
                    <form id="<%= FrmESPTPD.FRM_NAME_ESPTPD%>" enctype="multipart/form-data">
                        <input type="hidden" name="FRM_FIELD_DATA_FOR" id="generaldatafor">
                        <input type="hidden" name="command" value="<%= Command.SAVE %>">       
                        <div class="modal-body">
                            <div class="row">
                                <div class="col-md-12">
                                    <div class="box-body addAbtPdam" style="padding: 20px;">
                                        <div class="widget-content detailRekMain">

                                        </div>
                                        <div class="widget-content" >
                                            <div class="tabbable" style="width: 100%;">
                                                <div class="table-responsive">
                                                    <div class="container">
                                                        <table  style="width: 100%;" class="example table table-striped table-bordered table-hover display" id="detailTagihan" >
                                                            <thead>
                                                                <tr>
                                                                    <th>NPWPD</th>
                                                                    <th>No Tagihan</th>
                                                                    <th>Type Lapor</th>
                                                                    <th>Nama Badan</th>
                                                                    <th>Jumlah Pajak</th>
                                                                    <th>Tanggal Bayar</th>
                                                                    <th>Status</th>
                                                                </tr>
                                                            </thead>
                                                        </table>
                                                    </div>
                                                </div>
                                            </div>
                                        </div>
                                    </div>
                                </div>
                            </div>
                        </div>
                        <div class="modal-footer">
                            <button type="button" data-dismiss="modal" class="btn btn-danger">Tutup</button>
                        </div>
                    </form>
                </div>
            </div>
        </div>

        <!-- modal untuk report -->
        <div id="reportSPT"  class="modal fade modal-lg-report modals" tabindex="-2">
            <div class="modal-dialog modal-xl">
                <div class="modal-content">

                    <div class="modal-header">
                        <button type="button" class="close" data-dismiss="modal" aria-hidden="true">&times;</button>
                        <h4 class="modal-title"></h4>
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
        
        <!--modal loading-->
        <div id="modal-loading" class="modal" style="background-color: transparent;box-shadow: none;border: none;display: none">
            <center>
                <img width="300px" src="../images/loading01.gif">
            </center>
        </div>
        
        <!-- modal untuk report -->
        <div id="mdlNoPemberitauan"  class="modal fade modal-lg-report modals" tabindex="-2">
            <div class="modal-dialog modal-lg">
                <div class="modal-content">
                    <div class="modal-header">
                        <h4 class="modal-title">No Pemberitahuan</h4>
                        <button type="button" class="close" data-dismiss="modal" aria-hidden="true">&times;</button>
                    </div>
                    <div class="modal-body" >
                        <form name="FRM_NO_NOTIF" id="FRM_NO_NOTIF" method="POST">
                            <input type="hidden" name="oidTagihan" id="oidTagihan" value="">   
                            <div class="col-md-12">
                                <div class="form-row">
                                    <div class="col-md-3">
                                        <div class="form-group">
                                            <b>Nomer</b>
                                        </div>
                                    </div>
                                    <div class="col-md-8">
                                        <div class="form-group">
                                            <input type="text" name="noNotif" id="noNotif" class="form-control" value="">   
                                        </div>
                                    </div>       
                                </div>
                            </div>
                        </form>
                    </div>
                    <div class="modal-footer">
                        <button type="button" data-dismiss="modal" class="btn btn-danger">Tutup</button>
                        <button type="button" class="btn btn-success" id="pringManual">Print</button>
                    </div>
                </div>
            </div>
        </div>
        
        <!-- modal untuk report -->
        <div id="mdlNoPemberitauanEmail"  class="modal fade modal-lg-report modals" tabindex="-2">
            <div class="modal-dialog modal-lg">
                <div class="modal-content">
                    <div class="modal-header">
                        <h4 class="modal-title">No Pemberitahuan</h4>
                        <button type="button" class="close" data-dismiss="modal" aria-hidden="true">&times;</button>
                    </div>
                    <div class="modal-body" >
                        <form name="FRM_NO_NOTIF" id="FRM_NO_NOTIF" method="POST">
                            <input type="hidden" name="oidTagihan" id="oidTagihan" value="">   
                            <input type="hidden" name="email" id="email" value="">   
                            <div class="col-md-12">
                                <div class="form-row">
                                    <div class="col-md-3">
                                        <div class="form-group">
                                            <b>Nomer</b>
                                        </div>
                                    </div>
                                    <div class="col-md-8">
                                        <div class="form-group">
                                            <input type="text" name="noNotif" id="noNotif" class="form-control" value="">   
                                        </div>
                                    </div>       
                                </div>
                            </div>
                        </form>
                    </div>
                    <div class="modal-footer">
                        <button type="button" data-dismiss="modal" class="btn btn-danger">Tutup</button>
                        <button type="button" class="btn btn-success" id="pringManualEmail">Kirim</button>
                    </div>
                </div>
            </div>
        </div>
        
        <!--add or edit-->
        <div id="mdleditrek" class="modal fade mdleditrek">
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
                                    <div class="box-body addedit_system frm_edt_rek">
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
                                <input type="button" value="Simpan" id="btnsimpaneditlaporan" class="btn btn-success">
                                <button type="button" data-dismiss="modal" class="btn btn-danger">Tutup</button>
                            </div>
                        </div>
                    </form>
                </div>
            </div>
        </div>       
                        
        <!-- modal untuk report -->
        <div id="mdlPrintSelect"  class="modal fade modal-lg-report modals" tabindex="-2">
            <div class="modal-dialog">
                <div class="modal-content">
                    <div class="modal-header">
                        <h4 class="modal-title">Pilih Dokumen</h4>
                        <button type="button" class="close" data-dismiss="modal" aria-hidden="true">&times;</button>
                    </div>
                    <div class="modal-body" >
                        <form name="FRM_CHOOSE_DOC" id="FRM_CHOOSE_DOC" method="POST">
                            <input type="hidden" name="dataprint" id="dataPrint" value="">   
                            <div id="formChooseDoc">
                            </div>
                        </form>
                    </div>
                    <div class="modal-footer">
                        <button type="button" data-dismiss="modal" class="btn btn-danger">Tutup</button>
                        <button type="button" class="btn btn-success" id="PrintReklame">Print</button>
                    </div>
                </div>
            </div>
        </div>
        
        <!-- modal untuk edit detail reklame -->
        <div id="mdleditdetail"  class="modal fade modal-lg-report modals" tabindex="-2">
            <div class="modal-dialog">
                <div class="modal-content">
                    <div class="modal-header">
                        <h4 class="modal-title">Edit Detail</h4>
                        <button type="button" class="close btnclosemdleddetail" data-dismiss="modal" aria-hidden="true">&times;</button>
                    </div>
                    <div class="modal-body" >
                        <form name="FRM_EDT_DETAIL_REK" id="FRM_EDT_DETAIL_REK" method="POST"> 
                            <div id="frmeditdetail">
                            </div>
                        </form>
                    </div>
                    <div class="modal-footer">
                        <button type="button" data-dismiss="modal" class="btn btn-danger btnclosemdleddetail">Tutup</button>
                        <button type="button" class="btn btn-success btnsaveedtdetail" id="btnsaveedtdetail">Save</button>
                    </div>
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
                $("#FRM_DATE_FIRST").val("<%=date%>");
                $("#FRM_DATE_LAST").val("<%=date%>");

                function privilage(){
                    //privilage save,edit delete
                    <%if(userSession.checkPrivG1G2ObjCommand(AppObjInfo.G1_I_TAKSU_INSTANSI,AppObjInfo.G2_INSTANSI_REKLAME,AppObjInfo.OBJ_IN_REKLAME_BLM, AppObjInfo.COMMAND_PRINT) != true){%> 
                        $("#tbReklameBlmBayar #print").remove();
                    <%}%> 
                    <%if(userSession.checkPrivG1G2ObjCommand(AppObjInfo.G1_I_TAKSU_INSTANSI,AppObjInfo.G2_INSTANSI_REKLAME,AppObjInfo.OBJ_IN_REKLAME_BLM, AppObjInfo.COMMAND_UPDATE) != true){%> 
                        $("#tbReklameBlmBayar .btneditpelaporan").remove();
                    <%}%> 
                    <%if(userSession.checkPrivG1G2ObjCommand(AppObjInfo.G1_I_TAKSU_INSTANSI,AppObjInfo.G2_INSTANSI_REKLAME,AppObjInfo.OBJ_IN_REKLAME_BLM, AppObjInfo.COMMAND_DELETE) != true){%> 
                        $("#tbReklameBlmBayar .btnHapusLaporan").remove();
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

                tbReklameBlmBayar();
                function tbReklameBlmBayar(){
                    var dataSearch = $("#FRM_SEARCH").serialize();
                    $('#tbReklameBlmBayar').dataTable({
                        "destroy"           : true,
                        "bJQueryUI"         : true,
                        "sPaginationType"   : "full_numbers",
                        "iDisplayLength"    :10,
                        "bProcessing"       : false,
                        "bServerSide"       : true,
                        "searching"         : false,

                        "sAjaxSource"       : "<%= approot%>/listReklameAjax?command=<%= Command.LOAD%>&table=3&"+dataSearch,
                        "aoColumns"         :   
                                                [
                                                    {"sWidth" : "2%","bSearchable" : true, "bVisible" : true, "asSorting" : [ "desc" ] },
                                                    {"sWidth" : "2%","bSortable" : true },
                                                    {"sWidth" : "2%","bSortable" : true },
                                                    {"sWidth" : "2%","bSortable" : true },
                                                    {"sWidth" : "2%","bSortable" : true },
                                                    {"sWidth" : "2%","bSortable" : true },//5
                                                    {"sWidth" : "2%","bSortable" : true },
                                                    {"sWidth" : "2%","bSortable" : true },
                                                    {"sWidth" : "2%","bSortable" : true },
                                                    {"sWidth" : "2%","bSortable" : true},
                                                    {"sWidth" : "5%","bSortable" : false}
                                                ],
                        "initComplete": function(settings, json) {
                            //
                        },
                        "fnDrawCallback": function( oSettings ) {
                            printSptLampiran();
                            $('.dropdown-toggle').dropdown();
                            privilage();
                            detailTagihanMdl();
                            printPemberitauan();
                            printPemberitahuanEmail();
                            delTagihan();
                            editlapor();
                        }

                    });
                    $('#tbReklameBlmBayar').on( 'processing.dt', function ( e, settings, processing ) {
                        if(processing){
                            $('#tbReklameBlmBayar').hide();
                            $('#conLoading').show();
                        }else{
                            $('#tbReklameBlmBayar').show();
                            $('#conLoading').hide();
                        }
                    }).dataTable();
                }
                function detailTagihan(dataSkpdMain){
                    var dataSearch = "dataSkpdMain="+dataSkpdMain
                    $('#add-edit-modal #detailTagihan').dataTable({
                        "destroy": true,
                        "bJQueryUI" : true,
                        "sPaginationType" : "full_numbers",
                        "iDisplayLength":10,
                        "bProcessing" : false,
                        "bServerSide" : true,

                        "sAjaxSource" : "<%= approot%>/listReklameAjax?command=<%= Command.LOAD%>&table=2&"+dataSearch,
                        "aoColumns" :   [{"sWidth" : "2%","bSearchable" : true, "bVisible" : true, "asSorting" : [ "desc" ] },
                                        {"sWidth" : "2%","bSortable" : true },
                                        {"sWidth" : "2%","bSortable" : true },
                                        {"sWidth" : "8%","bSortable" : true },
                                        {"sWidth" : "8%","bSortable" : true },
                                        {"sWidth" : "8%","bSortable" : true },
                                        {"sWidth" : "3%","bSortable" : true }
                                        ],
                        "initComplete": function(settings, json) {
                            //printSptLampiran();
                        },
                        "fnDrawCallback": function( oSettings ) {
                            printSptLampiran();
                            $('.dropdown-toggle').dropdown();
                            privilage();
                        }

                    });
                    $('#tbReklameBlmBayar').on( 'processing.dt', function ( e, settings, processing ) {
                        if(processing){
                            $('#tbReklameBlmBayar').hide();
                            $('#conLoading').show();
                        }else{
                            $('#tbReklameBlmBayar').show();
                            $('#conLoading').hide();
                        }
                    }).dataTable();
                }

                $("#btnsimpanlaporan").click(function (){
                    cekmasa();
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
                            $.ajax({
                            type	    : "POST",
                            url             : "<%= approot %>/PelaporanPajakHandler?command=1346&kodeoid="+oidup+"&username=<%=userName%>&userid=<%=userId%>",
                            data	    : $("#<%= FrmESPTPD.FRM_NAME_ESPTPD %>").serialize(),
                            cache	    : false,
                            success         : function(data){
                                console.log(data);
                                if(data=='SUCCES'){
                                    swal("Berhasil Di Ubah", "", "success");
                                }else{
                                    swal("Gagal Di Ubah", "", "error");
                                }
                            },
                            error : function(data){
                                    alert(data);
                            }
                            }).done(function(){
                                 $('#add-edit-modal').modal("hide");
                                 searchdata();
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
                tampilketetapan("<%=AppSetting.TYPE_REPORT_REKLAME %>");
                $("#schJenisPajak").change(function (){
                    var jenisPajak = $(this).val();
                    tampilketetapan(jenisPajak);
                    chgPajak(jenisPajak);
                    abtJenis(jenisPajak);
                });

                //change menu search
                $(".searchData").change(function (){
                    tbReklameBlmBayar();
                });
                $(".btncari").click(function (){
                    tbReklameBlmBayar();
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

                //============================== function ==============================
                //show jenis pajak
                jenisPajak();
                function jenisPajak(){
                    $.ajax({
                        type        : "POST",
                        url         : "<%= approot %>/PelaporanPajakHandler?command=9832",
                        data        : {"default" : "<%=AppSetting.TYPE_REPORT_REKLAME%>"},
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
                tampilketetapan(""+<%=AppSetting.TYPE_REPORT_REKLAME %>);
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
                $("#drpdnStatusReklame").show();
                viewDropdownStatusReklame();
                function chgPajak(jenisPajak){
                    $("#abtDropdown").hide();
                    $("#drpdnStatusReklame").hide();
                    if(jenisPajak == <%=AppSetting.TYPE_REPORT_ABT %>){
                        $("#abtDropdown").show();
                    }else if(jenisPajak == <%=AppSetting.TYPE_REPORT_REKLAME %>){
    //                    $("#drpdnStatusReklame").show();
    //                    viewDropdownStatusReklame();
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
                        dataType: 'json',
                        success    : function(data){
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
                        formChooseDoc(parameter,id_badan);
                    });
                }
                function formChooseDoc(parameter,idTgh){
                    $("#mdlPrintSelect").modal({backdrop: 'static', keyboard: false});
                    $("#mdlPrintSelect #dataPrint").val(""+parameter);
                    $("#mdlPrintSelect").modal("show");
                    var dataSend = "command=<%=Command.LOAD%>&action=chooseDoc&idTgh="+idTgh;
                    $.ajax({
                        type        : "POST",
                        url         : "<%= approot %>/listReklameAjax?"+dataSend,
                        cache       : false,
                        dataType    : 'json',
                        success     : function(data){
                            $("#mdlPrintSelect #formChooseDoc").html(""+data.modal);
                        }
                    });
                }
                $("#mdlPrintSelect #PrintReklame").click(function(){
                    var parameter = $("#mdlPrintSelect #dataprint").val();
                    var oidDoc = "";
                    $('#chklaporanDoc:checked').each(function() {
                        oidDoc += $(this).val()+",";
                    });
                    oidDoc += "0";
                    <%if(printLocationType.equals("0")){%>
                        $('#reportSPT').modal({show:true});
                        $('iframe').attr({"src":'<%= approot %>/<%=folder%>/autoprint.jsp?param='+parameter+'&dataOidDoc='+oidDoc+''});
                    <%}else if(printLocationType.equals("1")){%>
                         window.open('<%= approot %>/<%=folder%>/autoprint_newtab.jsp?param='+parameter+'&dataOidDoc='+oidDoc+'');
                    <%}else{%>alert("System Prop Not Found");<%}%>
                });

                function detailTagihanMdl(){
                    $("#tbReklameBlmBayar .detailTagihan").click(function (){
                        $('#add-edit-modal').modal("show");
                        var dataSkpdMain = $(this).val();
                        detailTagihan(dataSkpdMain);
                        detailDekMain(dataSkpdMain);
                    });
                }

                function detailDekMain(oidmainrek){
                    var dataSend = "command=<%=Command.LOAD%>&action=detailSkpd&oidSkpdMain="+oidmainrek;
                    $.ajax({
                        type        : "POST",
                        url         : "<%= approot %>/listReklameAjax?"+dataSend,
                        cache	: false,
                        dataType    : 'json',
                        success     : function(data){
                            $("#add-edit-modal .detailRekMain").html(""+data.htmldata);
                        }
                    });
                }

                function printPemberitauan(){
                    $('.printPemberitahuan').click(function(){
                        var oidLaporan = $(this).data("oid").toString();
                        $("#mdlNoPemberitauan").modal({show:true});
                        $("#mdlNoPemberitauan #oidTagihan").val(""+oidLaporan);
                        $("#mdlNoPemberitauan #noNotif").val("");
                    });
                    //printManual();
                }
                
                //function printManual(){
                    $("#pringManual").click(function (){
                        var noNotif = $("#mdlNoPemberitauan #noNotif").val();
                        if(noNotif != ""){
                            $('#mdlNoPemberitauan').modal("hide");
                            var oidLaporan = $("#mdlNoPemberitauan #oidTagihan").val();
                            var parameter = oidLaporan+',<%=laporanNotifReklame%>';
                            <%if(printLocationType.equals("0")){%>
                                $('#reportSPT').modal({show:true});
                            $('iframe').attr({"src":'<%= approot %>/<%=folder%>/print/print_notif_reklame.jsp?param='+parameter+'&noNotif='+noNotif+''}); //wp-rpt-spt11.jsp?param='+parameter+''});
                            <%}else if(printLocationType.equals("1")){%>
                                 window.open('<%= approot %>/<%=folder%>/print/print_notif_reklame_newtab.jsp?param='+parameter+'&noNotif='+noNotif+'');
                            <%}else{%>alert("System Prop Not Found");<%}%>
                        }else{
                            swal("Nomer Masih Kosong", "", "error");
                        }
                    });
                //}
                
                function printPemberitahuanEmail(){
                    $('.printPemberitahuanEmail').click(function(){
                        var oidLaporan = $(this).data("oid").toString();
                        var email = $(this).data("email");
                        $("#mdlNoPemberitauanEmail").modal({show:true});
                        $("#mdlNoPemberitauanEmail #oidTagihan").val(""+oidLaporan);
                        $("#mdlNoPemberitauanEmail #email").val(""+email);
                        $("#mdlNoPemberitauanEmail #noNotif").val("");
                    });
                    notifEmail();
                }

                function notifEmail(){
                    $("#pringManualEmail").click(function (){
                        $("#mdlNoPemberitauanEmail").modal("hide");
                        var email = $("#mdlNoPemberitauanEmail #email").val();
                        var idTagihan = $("#mdlNoPemberitauanEmail #oidTagihan").val();
                        var noNotif = $("#mdlNoPemberitauanEmail #noNotif").val();
                        swal({
                        title: "Apakah Benar",
                        text: "Anda Ingin Mengirim Surat Pemberitahuan Melalui Email?",
                        icon: "info",
                        buttons: true,
                        dangerMode: true,
                        })
                        .then((willsendEmail) => {
                            if (willsendEmail) {
                                if(email != "-" && email != ""){
                                    $("#modal-loading").modal({backdrop: 'static', keyboard: false});
                                    $("#modal-loading").modal("show");
                                    $.ajax({
                                        type	    : "POST",
                                        url         : "<%= approot %>/belumBayarAjax",
                                        data        : 
                                                        {
                                                            "command"   : "1347",
                                                            "userid"    : "<%=userId%>",
                                                            "sendTo"    : email,
                                                            "param"     : ""+idTagihan+",<%=laporanNotifReklame%>,"+noNotif
                                                        },
                                        cache	    : false,
                                        dataType    : 'json',
                                        success     : function(data){
                                            $("#modal-loading").modal("hide");
                                            swal(""+data.respon);
                                        },
                                        error : function(data){
                                                alert(data);
                                        }
                                    }).done(function(){
                                    });
                                }else{
                                    swal("Email Tidak Terdaftar");
                                }
                            } else {
                                swal("Batal Mengirim");
                            }
                        });
                    });
                }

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
                                        tbReklameBlmBayar();
                                    },
                                    error : function(data){
                                        swal(""+data, "", "success");
                                    }
                                }).done(function(){
                                    l
                                });
                            } else {
                                swal("Batal Menghapus data");
                            }
                        });
                    });
                }
                //untuk search kelurahan /desa
                changeKecamatan();
//                prosesChangeKec();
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
                        dataType: 'json',
                        success    : function(data){
                            $("#FRM_SEARCH #<%=FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_KEL_ID]%>").html(""+data.dataHtml);
                        }
                    });
                }
                
                function editlapor(){
                    $(".btneditpelaporan").click(function(){
                        var rekmain = $(this).val();
                        //alert(data);
                        $.ajax({
                            type	    : "POST",
                            url             : "<%= approot %>/belumBayarAjax?command=1348&rekmain="+rekmain+"",
                            cache	    : false,
                            success         : function(data){
                                $("#mdleditrek .addedit_system").html(data);
                                $("#mdleditrek .modal-title").html("Edit Tagihan");
                            },
                            error : function(data){
                                    alert(data);
                            }
                       }).done(function(){
                            $("#mdleditrek").modal({backdrop: 'static', keyboard: false});
                            $('#mdleditrek').modal("show");
                        });
                    });
                }
                
                
                //show mdl edit reklame
                function editlapor(){
                    $(".btneditpelaporan").click(function(){
                        var rekmain = $(this).val();
                        var dataSend = "command=<%=Command.LOAD%>&action=edittagihan&rekmain="+rekmain;
                        //alert(data);
                        $.ajax({
                            type	    : "POST",
                            url             : "<%= approot %>/listReklameAjax?"+dataSend,
                            cache	    : false,
                            success         : function(data){
                                $("#mdleditrek .addedit_system").html(data);
                                $("#mdleditrek .modal-title").html("Edit Tagihan");
                                changeKecamatan();
                                detailRekEdit(rekmain);
                                countTglIjinCustom();
                            },
                            error : function(data){
                                    alert(data);
                            }
                       }).done(function(){
                            $("#mdleditrek").modal({backdrop: 'static', keyboard: false});
                            $('#mdleditrek').modal("show");
                        });
                    });
                }
                function detailRekEdit(rekmain){
                    var dataSend = "command=<%=Command.LOAD%>&action=listdetailrekedit&rekmain="+rekmain;
                    $.ajax({
                        type	    : "POST",
                        url         : "<%= approot %>/listReklameAjax?"+dataSend,
                        cache	    : false,
                        success     : function(data){
                            $("#mdleditrek #divDetailRekEdit").html(data);
                            mdleditDetail();
                        },
                        error : function(data){
                                alert(data);
                        }
                    }).done(function(){
                    });
                }
                function mdleditDetail(){
                    $("#mdleditrek .btnEditRek").click(function (){
                        var oidDetail = $(this).val();
                        var oidrekmain = $("#<%=FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_SKPD_MAIN_ID]%>").val();
                        
                        $("#mdleditdetail").modal({backdrop: 'static', keyboard: false});
                        $('#mdleditdetail').modal("show");
                        $('#mdleditrek').modal("hide");
                        
                        var dataSend = "command=<%=Command.LOAD%>&action=formeditdetail&rekdetailid="+oidDetail+"&rekmain="+oidrekmain;
                        $.ajax({
                            type	: "POST",
                            url         : "<%= approot %>/listReklameAjax?"+dataSend,
                            cache	: false,
                            success     : function(data){
                                $("#mdleditdetail #frmeditdetail").html(data);
                                changeKecamatan();
                            },
                            error : function(data){
                                    alert(data);
                            }
                        }).done(function(){
                        });
                    });
                }
                $("#mdleditdetail .btnclosemdleddetail").click(function (){
                    var rekmain = $("#idskpdmainedt").val();
                    detailRekEdit(rekmain);
                    
                    $("#mdleditrek").modal({backdrop: 'static', keyboard: false});
                    $('#mdleditrek').modal("show");
                });
                $("#mdleditdetail #btnsaveedtdetail").click(function (){
                    var rekdetailid = $("#idskpddetailedt").val();
                    var rekmain = $("#idskpdmainedt").val();
                    swal({
                        title: "Apakah Benar ?",
                        text: "Anda Ingin Mengubah Data",
                        icon: "info",
                        buttons: true,
                        dangerMode: true,
                    })
                    .then((willDelete) => {
                        if (willDelete) {
                            var dataSend = "command=<%=Command.SAVE%>&action=saveeditdetail&rekdetailid="+rekdetailid+"&userid=<%=userId%>";
                            $.ajax({
                                type        : "POST",
                                url         : "<%= approot %>/listReklameAjax?"+dataSend,
                                data        : $("#FRM_EDT_DETAIL_REK").serializeArray(),
                                cache       : false,
                                dataType    : 'json',
                                success     : function(data){
                                    $("#mdleditrek").modal({backdrop: 'static', keyboard: false});
                                    $('#mdleditrek').modal("show");
                                    detailRekEdit(rekmain);
                                    swal(""+data.respon, "", "success");
                                },
                                error : function(data){
                                        alert(data);
                                }
                            }).done(function(){
                                $('#mdleditdetail').modal("hide");
                            });
                        } else {
                            swal("Batal Mengubah Data");
                        }
                    });
                });
                //untuk search kelurahan /desa
                function changeKecamatan(){
                    $("#FRM_EDT_DETAIL_REK #<%=FrmReklameSkpdDetail.fieldNames[FrmReklameSkpdDetail.FRM_FIELD_ID_KEC_DETAIL]%>").change(function (){
                        prosesChangeKec();
                    });
                }
                function prosesChangeKec(){
                    var idKecamatan = $("#FRM_EDT_DETAIL_REK #<%=FrmReklameSkpdDetail.fieldNames[FrmReklameSkpdDetail.FRM_FIELD_ID_KEC_DETAIL]%>").val();
                    $.ajax({
                        type        : "POST",
                        url         : "<%= approot %>/PelaporanPajakReklame?command=1353&kdKecamatan="+idKecamatan,
                        cache       : false,
                        dataType    : 'json',
                        success     : function(data){
                            $("#FRM_EDT_DETAIL_REK #<%=FrmReklameSkpdDetail.fieldNames[FrmReklameSkpdDetail.FRM_FIELD_ID_KEL_DETAIL]%>").html(""+data.dataHtml);
                        }
                    });
                }
                
                //simpan edit laporan rek
                $("#btnsimpaneditlaporan").click(function (){
                    swal({
                        title       : "Apakah Benar ?",
                        text        : "Anda Ingin Mengubah Tagihan",
                        icon        : "info",
                        buttons     : true,
                        dangerMode  : true,
                    }).then((willDelete) => {
                        if (willDelete) {
                            var data = "command=<%=Command.SAVE%>&action=edirreklamemain&userid=<%=userId%>";
                            $.ajax({
                                type        : "POST",
                                url         : "<%= approot %>/listReklameAjax?"+data,
                                data        : $("#mdleditrek #<%=FrmESPTPD.FRM_NAME_ESPTPD%>").serializeArray(),
                                cache       : false,
                                dataType    : 'json',
                                success     : function(data){
                                    if(data.status == '0'){
                                        swal(""+data.htmldata, "", "success");
                                        $('#mdleditrek').modal("hide");
                                        tblaporanReklame();
                                    }else{
                                        swal(""+data.htmldata, "", "error");
                                    }
                                }
                            });    
                        } else {
                            swal("Batal Mengubah data");
                        }
                    });
                });
                
                
                $("#printdata").click(function (){
                    var schRamdom = $('#FRM_SEARCH #multisearch').val();
                    var dataSearch = $("#FRM_SEARCH").serialize();
                    window.open('<%= approot %>/<%=folder%>/print/print_paper/print_reklame_belum_bayar.jsp?'+dataSearch+'&DataTabelSch='+schRamdom);
                });
                
                //untuk search kelurahan /desa
                changeKecamatan();
                //prosesChangeKec();
                function changeKecamatan(){
                    $("#FRM_SEARCH #<%=FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_KEC_ID]%>").change(function (){
                        searchChangeKec();
                    });
                }
                
                function searchChangeKec(){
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
                
                $("#FRM_SEARCH #<%=FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_ID_KATEGORI]%>").change(function(){
                    var idKategori = $("#FRM_SEARCH #<%=FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_ID_KATEGORI]%>").val();
                    if(idKategori == 0){
                        $("#FRM_SEARCH .jnsRek").hide();
                        $("#FRM_SEARCH #<%=FrmReklameSkpdDetail.fieldNames[FrmReklameSkpdDetail.FRM_FIELD_REK_JENIS_ID]%>").html("<option value='0'>--- Tampil Semua ---</option>");
                    }else{
                        $("#FRM_SEARCH .jnsRek").show();
                        $.ajax({
                            type        : "POST",
                            url         : "<%= approot %>/PelaporanPajakReklame?command=1357&idKategori="+idKategori,
                            cache       : false,
                            dataType    : 'json',
                            success     : function(data){
                                $("#FRM_SEARCH #<%=FrmReklameSkpdDetail.fieldNames[FrmReklameSkpdDetail.FRM_FIELD_REK_JENIS_ID]%>").html(""+data.dataHtml);
                            }
                        });
                    }
                });
                
                function countTglIjinCustom(){
                    $("#mdleditrek #<%=FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_TANGGAL_MULAI_IJIN] %>").change(function (){
                        var nStrategis = $("#<%=FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_NILAI_STRATEGIS] %>").val();
                        var jmlDurasi = $("#<%=FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_DURASI] %>").val();
                        var oidPeriode = $("#<%=FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_REK_PERIODE_ID] %>").val();
                        var startDate = $("#<%=FrmESPTPD.FRM_NAME_ESPTPD%> #<%=FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_TANGGAL_MULAI_IJIN] %>").val();
                        if(oidPeriode != "0"){
                            $.ajax({
                                type        : "POST",
                                url         : "<%= approot %>/PelaporanPajakReklame?command=1352&jmlDurasi="+jmlDurasi+"&oidPeriode="+oidPeriode+"&startDate="+startDate,
                                cache       : false,
                                dataType: 'json',
                                success    : function(data){
                                    $("#<%=FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_TANGGAL_SELESAI_IJIN] %>").val(""+data.dateEnd);
                                }
                            });
                        }
                    });
                }
                
            });

            function cmdPrintPdf(){
                var dataSearch = $("#FRM_SEARCH").serialize();
                var myWindow = window.open("<%=approot%>/servlet/com.dimata.wpupload.print.report_phr_pdf_tagihan_all?"+dataSearch,"",'scrollbars=yes,status=yes,width=750,height=600,resizable=yes');
                if (window.focus) 
                 {
                   myWindow.focus();
                 }
            }
            function cmdPrintExcel(){
                var schRamdom = $('#FRM_SEARCH #multisearch').val();
                var dataSearch = $("#FRM_SEARCH").serialize();
                var myWindow = window.open("print/reklame_report_ketetapan_blm.jsp?"+dataSearch+'&DataTabelSch='+schRamdom,"",'scrollbars=yes,status=yes,width=750,height=600,resizable=yes');
                if (window.focus) 
                 {
                   myWindow.focus();
                 }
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
                            type	    : "POST",
                            url             : "<%= approot %>/PelaporanPajakHandler?command=<%=Command.SAVE_TANGGAL%>&modul=<%=Command.MOD_TANGGAL_TERIMA%>&DataOid="+DataOid+"&username=<%=userName%>&userid=<%=userId%>" ,
                            data	    : $("#changeTanggalTerima").serialize(),
                            cache	    : false,
                            success         : function(data){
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
