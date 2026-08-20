<%@page import="com.dimata.iklan.entity.jenis_rek.RekJenis"%>
<%@page import="com.dimata.iklan.entity.jenis_rek.PstRekJenis"%>
<%@page import="com.dimata.iklan.form.iklan_master_detail.FrmIklanMasterDetail"%>
<%@page import="com.dimata.posbo.form.masterdata.FrmUnit"%>
<%@page import="com.dimata.iklan.form.jenis_rek.FrmRekJenis"%>
<%@page import="com.dimata.iklan.form.periode_rek.FrmRekPeriode"%>
<%@page import="com.dimata.cmd_response"%>
<%@page import="com.dimata.iklan.form.iklan_master_main.FrmIklanMasterMain"%>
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
        <title>Tarif Reklame - <%=appName%></title>
        <link href="<%=approot%>/imgcompany/tabanan.png" rel="shortcut icon" />
        <link href="../css/styles.css" rel="stylesheet" />
        <link href="https://cdn.datatables.net/1.10.20/css/dataTables.bootstrap4.min.css" rel="stylesheet" crossorigin="anonymous" />
    </head>
    <%
        Vector rek_key = new Vector(1,1);
        Vector rek_val = new Vector(1,1);
        Vector lisReklame = PstRekJenis.list(0, 0,"", "");
        rek_key.add("");
        rek_val.add("-- Semua --");
        for (int i = 0; i<lisReklame.size();i++){
            RekJenis entJenis = (RekJenis)lisReklame.get(i);
            rek_key.add(""+entJenis.getOID());
            rek_val.add(""+entJenis.getNama_rek_jenis());
        }
        
        Vector lokasi_key = new Vector(1,1);
        Vector lokasi_val = new Vector(1,1);
        lokasi_key.add("1");
        lokasi_val.add("Strategis");
        lokasi_key.add("2");
        lokasi_val.add("Tidak Strategis");
    %>
    <body class="sb-nav-fixed">
        <nav class="sb-topnav navbar navbar-expand navbar-dark" style="background-color: #00ba8b">
            <%@include file="../menu/menutop.jsp" %>
        </nav>
        <div id="layoutSidenav" class="main">
            <div id="layoutSidenav_nav">
                <nav class="sb-sidenav accordion sb-sidenav-dark" id="sidenavAccordion">
                    <%@include file="../menu/menuleft.jsp" %>
                </nav>
            </div>
            <div id="layoutSidenav_content">
                <main>
                    <div class="container-fluid">
                        <h1 class="mt-2">TARIF REKLAME</h1>
                        <div class="card mb-4 mt-4">
                            <div class="card-header">
                                <i class="fas fa-table mr-1"></i>
                                List Tarif Reklame
                            </div>
                            <form name="FRM_SEARCH" id="FRM_SEARCH" method="POST">
                                <!--untuk menu pencarian-->
                            </form>
                            <div class="col-lg-12 mt-4" id="menuprint">
                                <%if(userSession.checkPrivG1G2ObjCommand(AppObjInfo.G1_I_TAKSU,AppObjInfo.G2_MASTER_DATA,AppObjInfo.OBJ_MASTER_DATA, AppObjInfo.COMMAND_SUBMIT)){%>
                                <div style="float: right;margin-right: 10px">
                                    <button type="button" value="0" class="btn btn-outline-secondary btn-xl  btn_add_new_maindetail" id="btnAddNewMainDetailPeriode">Tambah</button>
                                </div>
                                <%}%>
                            </div>
                            <div class="card-body">
                                <div class="table-responsive">
                                    <table class="table table-bordered" id="masterMainPeriode" width="100%" cellspacing="0">
                                        <thead>
                                            <tr>
                                                <th>PERIODE TARIF</th>
                                                <th>TANGGAL TERBUAT</th>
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
        <div id="modalTarifReklame" class="modal fade">
            <div class="modal-dialog modal-xl">
                <div class="modal-content">
                    <div class="modal-header">
                        <input type="hidden" id="modalTarifReklamePeriode" name="modalTarifReklamePeriode">
                        <%if(userSession.checkPrivG1G2ObjCommand(AppObjInfo.G1_I_TAKSU,AppObjInfo.G2_MASTER_DATA,AppObjInfo.OBJ_MASTER_DATA, AppObjInfo.COMMAND_SUBMIT)){%>
                        <h4 class="modal-title">Tambah Tarif Reklame</h4>
                        <button type="button" class="close" data-dismiss="modal" aria-hidden="true">&times;</button>
                        <%}%>
                    </div>   
                    <div class="modal-body">
                        <div class="mb-4">
                            <form name="FRM_SEARCH" id="FRM_SEARCH" method="POST">
                                <div class="col-lg-12" id="menuSearch">
                                    <div class="row">
                                        <div class="col-sm-3">
                                            <div class="input-group mt-4">
                                                <span  class="input-group-text">Lokasi</span >
                                                <%=ControlCombo.draw("schRekLokasi","-","", lokasi_key, lokasi_val, "style='float: left'", "form-control searchData")%>
                                            </div>
                                        </div>
                                        <div class="col-sm-3">
                                            <div class="input-group mt-4">
                                                <span  class="input-group-text">Jenis Reklame</span >
                                                <%=ControlCombo.draw("schJenisRek","-","", rek_key, rek_val, "style='float: left'", "form-control searchData")%>
                                            </div>
                                        </div>
                                        <div class="col-sm-6 mt-4">
                                            <div style="float: right;margin-right: 10px">
                                                <button style="margin-left: 10px" type="button" value="0" class="btn btn-outline-secondary btn-xl btn_add_new_maindetail" id="btn_add_new_maindetail" >Tambah</button>
                                            </div>
                                        </div>
                                    </div>
                                </div>
                            </form>
                        </div>
                        <div class="table-responsive mt-4">
                            <table  class="table table-bordered" id="mastermain" width='100%'>
                                <thead>
                                    <tr>
                                        <th>Jenis Reklame</th>
                                        <th>Lokasi</th>
                                        <th>Periode Awal</th>
                                        <th>Periode Akhir</th>
                                        <th>Action</th>
                                    </tr>
                                </thead>
                            </table>
                        </div>
                    </div>
                    <div class="modal-footer">
    <!--                    <input type="button" value="Simpan" id="btnsimpankatusaha" class="btn btn-success">-->
                        <button type="button" data-dismiss="modal" class="btn btn-danger">Tutup</button>
                    </div>
                </div>
            </div>
        </div>

        <!--=====================================================================add new data main and master====================================================================-->
        <!--add or edit-->
        <div id="add-edit-modal" class="modal fade">
            <div class="modal-dialog modal-xl">
                <div class="modal-content">
                    <div class="modal-header">
                        <h4 class="modal-title">Tambah Jenis Usaha</h4>
                        <button type="button" class="close" data-dismiss="modal" aria-hidden="true">&times;</button>
                    </div>   
                        <div class="modal-body">
                            <div class="row">
                                <div class="col-md-12">
                                    <div class="box-body addAbtPdam" style="padding: 20px;">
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
        <!--=========================================================================================================================================-->
        <!--===============================================================modal periode reklame=====================================================================-->
        <!--modal reklame periode-->
        <div id="modal_rek_periode" class="modal fade">
            <div class="modal-dialog modal-xl">
                <div class="modal-content">
                    <div class="modal-header">
                        <h4 class="modal-title">Periode Reklame</h4>
                        <button type="button" class="close" data-dismiss="modal" aria-hidden="true">&times;</button>
                    </div>   
                        <div class="modal-body">
                            <div class="row">
                                <div class="col-md-12">
                                    <div class="box-body addAbtPdam" style="padding: 20px;">
                                        <!--table-->
                                        <div class="widget-content" >
                                            <div class="tabbable" style="width: 100%;">
                                                <div class="table-responsive" style="overflow-x: auto;">
                                                    <div class="container">
                                                         <%if(userSession.checkPrivG1G2ObjCommand(AppObjInfo.G1_I_TAKSU,AppObjInfo.G2_MASTER_DATA,AppObjInfo.OBJ_MASTER_DATA, AppObjInfo.COMMAND_SUBMIT)){%>
                                                        <div>
                                                            <button value="0" class="btn btn-success pull-left btn_periode_reklame">Tambah Periode</button>
                                                        </div><br><br>
                                                        <%}%>
                                                        <table  class="example table table-bordered display" id="periode_rek">
                                                            <thead>
                                                                <tr>
                                                                    <th>PERIODE NAME</th>
                                                                    <th>KODE PERIODE</th>
                                                                    <th>QTY PERIODE</th>
                                                                    <th>Action</th>
                                                                </tr>
                                                            </thead>
                                                        </table>
                                                    </div>
                                                </div>
                                            </div>
                                        </div>
                                        <!--table-->
                                    </div>
                                </div>
                            </div>
                        </div>
                        <div class="modal-footer">
        <!--                    <input type="button" value="Simpan" id="btnsimpankatusaha" class="btn btn-success">-->
                            <button type="button" data-dismiss="modal" class="btn btn-danger">Tutup</button>
                        </div>
                </div>
            </div>
        </div>
        <!--modal add or edit-->
        <div id="modal_add_edit_periode" class="modal fade">
            <div class="modal-dialog modal-xl">
                <div class="modal-content">
                    <div class="modal-header">
                        <h4 class="modal-title">Tambah Jenis Usaha</h4>
                        <button type="button" class="close" data-dismiss="modal" aria-hidden="true">&times;</button>
                    </div>   
                    <div class="modal-body">
                        <div class="row">
                            <div class="col-md-12">
                                <div class="box-body addAbtPdam form_periode" >
                                    <form name="<%=FrmRekPeriode.FRM_NAME_REK_PERIODE%>" id="<%=FrmRekPeriode.FRM_NAME_REK_PERIODE%>" method="post">

                                    </form>
                                </div>
                            </div>
                        </div>
                    </div>
                    <div class="modal-footer">
                        <input type="button" value="Simpan" id="btnsimpankatusaha" class="btn btn-success">
                        <button type="button" class="btn btn-danger add_edit_periode">Tutup</button>
                    </div>
                </div>
            </div>
        </div>
        <!--========================================================end modal periode=================================================================================-->

        <!--===============================================================modal jenis reklame=====================================================================-->
        <!--modal reklame periode-->
        <div id="modal_rek_jenis" class="modal fade">
            <div class="modal-dialog modal-xl">
                <div class="modal-content">
                    <div class="modal-header">
                        <h4 class="modal-title">Jenis Reklame</h4>
                        <button type="button" class="close" data-dismiss="modal" aria-hidden="true">&times;</button>
                    </div>   
                        <div class="modal-body">
                            <div class="row">
                                <div class="col-md-12">
                                    <div class="box-body addAbtPdam" style="padding: 20px;">
                                        <!--table-->
                                        <div class="widget-content" >
                                            <div class="tabbable" style="width: 100%;">
                                                <div class="table-responsive" style="overflow-x: auto;">
                                                    <div class="container">
                                                        <%if(userSession.checkPrivG1G2ObjCommand(AppObjInfo.G1_I_TAKSU,AppObjInfo.G2_MASTER_DATA,AppObjInfo.OBJ_MASTER_DATA, AppObjInfo.COMMAND_SUBMIT)){%>
                                                        <div>
                                                            <button value="0" class="btn btn-success pull-left btn_jenis_reklame">Tambah Jenis</button>
                                                        </div><br><br>
                                                        <%}%>
                                                        <table  class="example table table-bordered display" id="jenis_rek">
                                                            <thead>
                                                                <tr>
                                                                    <th>JENIS REKLAME</th>
                                                                    <th>KODE REKLAME</th>
                                                                    <th>TARIF</th>
                                                                    <th>Action</th>
                                                                </tr>
                                                            </thead>
                                                        </table>
                                                    </div>
                                                </div>
                                            </div>
                                        </div>
                                        <!--table-->
                                    </div>
                                </div>
                            </div>
                        </div>
                        <div class="modal-footer">
        <!--                    <input type="button" value="Simpan" id="btnsimpankatusaha" class="btn btn-success">-->
                            <button type="button" data-dismiss="modal" class="btn btn-danger">Tutup</button>
                        </div>
                </div>
            </div>
        </div>
        <!--modal add or edit-->
        <div id="modal_add_edit_jenis" class="modal fade">
            <div class="modal-dialog modal-xl">
                <div class="modal-content">
                    <div class="modal-header">
                        <h4 class="modal-title">Tambah Jenis Usaha</h4>
                        <button type="button" class="close" data-dismiss="modal" aria-hidden="true">&times;</button>
                    </div>   
                    <div class="modal-body">
                        <div class="row">
                            <div class="col-md-12">
                                <div class="box-body addAbtPdam form_periode" >
                                    <form name="<%=FrmRekJenis.FRM_NAME_REK_JENIS %>" id="<%=FrmRekJenis.FRM_NAME_REK_JENIS%>" method="post">

                                    </form>
                                </div>
                            </div>
                        </div>
                    </div>
                    <div class="modal-footer">
                        <input type="button" value="Simpan" id="btn_save_edt_jenis" class="btn btn-success">
                        <button type="button" class="btn btn-danger add_edit_jenis">Tutup</button>
                    </div>
                </div>
            </div>
        </div>
        <!--===========================================================end modal jenis reklame==============================================================================-->

        <!--===============================================================modal Satuan reklame=====================================================================-->
        <!--modal Satuan periode-->
        <div id="modal_rek_satuan" class="modal fade">
            <div class="modal-dialog modal-xl">
                <div class="modal-content">
                    <div class="modal-header">
                        <h4 class="modal-title">Satuan Reklame</h4>
                        <button type="button" class="close" data-dismiss="modal" aria-hidden="true">&times;</button>
                    </div>   
                        <div class="modal-body">
                            <div class="row">
                                <div class="col-md-12">
                                    <div class="box-body addAbtPdam" style="padding: 20px;">
                                        <!--table-->
                                        <div class="widget-content" >
                                            <div class="tabbable" style="width: 100%;">
                                                <div class="table-responsive" style="overflow-x: auto;">
                                                    <div class="container">
                                                        <%if(userSession.checkPrivG1G2ObjCommand(AppObjInfo.G1_I_TAKSU,AppObjInfo.G2_MASTER_DATA,AppObjInfo.OBJ_MASTER_DATA, AppObjInfo.COMMAND_SUBMIT)){%>
                                                        <div>
                                                            <button value="0" class="btn btn-success pull-left btn_satuan_reklame">Tambah Satuan</button>
                                                        </div><br><br>
                                                        <%}%>
                                                        <table  class="example table table-bordered display" id="satuan_rek">
                                                            <thead>
                                                                <tr>
                                                                    <th>Code Satuan</th>
                                                                    <th>Satuan</th>
                                                                    <th>Action</th>
                                                                </tr>
                                                            </thead>
                                                        </table>
                                                    </div>
                                                </div>
                                            </div>
                                        </div>
                                        <!--table-->
                                    </div>
                                </div>
                            </div>
                        </div>
                        <div class="modal-footer">
        <!--                    <input type="button" value="Simpan" id="btnsimpankatusaha" class="btn btn-success">-->
                            <button type="button" data-dismiss="modal" class="btn btn-danger">Tutup</button>
                        </div>
                </div>
            </div>
        </div>
        <!--modal add or edit-->
        <div id="modal_add_edit_satuan" class="modal fade">
            <div class="modal-dialog modal-xl">
                <div class="modal-content">
                    <div class="modal-header">
                        <h4 class="modal-title">Tambah Jenis Usaha</h4>
                        <button type="button" class="close" data-dismiss="modal" aria-hidden="true">&times;</button>
                    </div>   
                    <div class="modal-body">
                        <div class="row">
                            <div class="col-md-12">
                                <div class="box-body addAbtPdam form_periode" >
                                    <form name="<%=FrmUnit.FRM_NAME_UNIT%>" id="<%=FrmUnit.FRM_NAME_UNIT%>" method="post">

                                    </form>
                                </div>
                            </div>
                        </div>
                    </div>
                    <div class="modal-footer">
                        <input type="button" value="Simpan" id="btn_save_edt_satuan" class="btn btn-success">
                        <button type="button" class="btn btn-danger add_edit_satuan">Tutup</button>
                    </div>
                </div>
            </div>
        </div>
        <!--===========================================================end modal Satuan reklame==============================================================================-->

        <!--===============================================================modal reklame main=====================================================================-->
        <!--modal Satuan periode-->
        <div id="modal_rek_maindetail" class="modal fade">
            <div class="modal-dialog modal-xl">
                <div class="modal-content">
                    <div class="modal-header">
                        <h4 class="modal-title">Tambah Tarif Per-Jenis Reklame</h4>
                        <button type="button" class="close" data-dismiss="modal" aria-hidden="true">&times;</button>
                    </div>   
                        <div class="modal-body">                    
                            <div >
                                <form method="post" id="<%=FrmIklanMasterMain.FRM_NAME_IKLAN_MASTER_MAIN %>" name="<%=FrmIklanMasterMain.FRM_NAME_IKLAN_MASTER_MAIN %>">

                                </form>
                            </div>
                            <div id="be_main_save">
                                <div class="col-lg-4" id="menuSearch">
                                    <div class="row">
                                        <div class="col-sm-3">
                                            <div class="input-group mt-4">
                                                <%if(userSession.checkPrivG1G2ObjCommand(AppObjInfo.G1_I_TAKSU,AppObjInfo.G2_MASTER_DATA,AppObjInfo.OBJ_MASTER_DATA, AppObjInfo.COMMAND_SUBMIT)){%>
                                                <button value="0" class="btn btn-success btn_new_maindetail">Save</button>
                                                <%}%>
                                            </div>
                                        </div>
                                        <div class="col-sm-3">
                                            <div class="input-group mt-4">
                                                <button value="0" class="btn btn-danger btn_cnl_maindetail">Cancle</button>
                                            </div>
                                        </div>
                                    </div>
                                </div>
                            </div>
                            <div id="af_main_save">
                                <div class="col-lg-4" id="menuSearch">
                                    <div class="row">
                                        <div class="col-sm-3">
                                            <div class="input-group mt-4">
                                                <%if(userSession.checkPrivG1G2ObjCommand(AppObjInfo.G1_I_TAKSU,AppObjInfo.G2_MASTER_DATA,AppObjInfo.OBJ_MASTER_DATA, AppObjInfo.COMMAND_SUBMIT)){%>
                                                <button value="0" class="btn btn-warning btn_edt_maindetail">Edit</button>
                                                <%}%>
                                            </div>
                                        </div>
                                        <div class="col-sm-3">
                                            <div class="input-group mt-4">
                                                <%if(userSession.checkPrivG1G2ObjCommand(AppObjInfo.G1_I_TAKSU,AppObjInfo.G2_MASTER_DATA,AppObjInfo.OBJ_MASTER_DATA, AppObjInfo.COMMAND_SUBMIT)){%>
                                                <button value="0" id="btn_del_mastermain_rek"  class="btn btn-danger btn_del_mastermain_rek">Delete</button>
                                                <%}%>
                                            </div>
                                        </div>
                                        <div class="col-sm-6">
                                            <div class="input-group mt-4">
                                                <%if(userSession.checkPrivG1G2ObjCommand(AppObjInfo.G1_I_TAKSU,AppObjInfo.G2_MASTER_DATA,AppObjInfo.OBJ_MASTER_DATA, AppObjInfo.COMMAND_SUBMIT)){%>
                                                <button value="0" class="btn btn-success btn_tbhnilai_maindetail">Tambah Nilai Sewa</button>
                                                <%}%>
                                            </div>
                                        </div>
                                    </div>
                                </div>
                            </div><br><br>
                            <div class="table-responsive" style="overflow-x: auto;">
                                <table  class="example table table-bordered display" width='100%' id="masterdetail">
                                    <thead>
                                        <tr>
                                            <th>Periode Pemasangan</th>
                                            <th>Satuan Reklame</th>
                                            <!--<th>Nilai Strategis</th>-->
                                            <!--<th>NJOP</th>-->
                                            <!--<th>Nilai Sewa</th>-->
                                            <th>Tarif</th>
                                            <th>Jumlah Pajak</th>
                                            <th>Action</th>
                                        </tr>
                                    </thead>
                                </table>          
                            </div>
                        </div>
                        <div class="modal-footer">
        <!--                    <input type="button" value="Simpan" id="btnsimpankatusaha" class="btn btn-success">-->
                            <button type="button" data-dismiss="modal" class="btn btn-danger clodeRekMainDetail">Tutup</button>
                        </div>
                </div>
            </div>
        </div>
        <!--modal add or edit-->
        <div id="modal_add_edit_maindetail" class="modal fade">
            <div class="modal-dialog modal-xl">
                <div class="modal-content">
                    <div class="modal-header">
                        <h4 class="modal-title">Tambah Jenis Usaha</h4>
                        <button type="button" class="close" data-dismiss="modal" aria-hidden="true">&times;</button>
                    </div>   
                    <div class="modal-body">
                        <div class="row">
                            <div class="col-md-12">
                                <div class="box-body addAbtPdam form_periode" >
                                    <form name="" id="" method="post">

                                    </form>
                                </div>
                            </div>
                        </div>
                    </div>
                    <div class="modal-footer">
                        <input type="button" value="Simpan" id="btn_save_edt_maindetail" class="btn btn-success">
                        <button type="button" class="btn btn-danger add_edit_maindetail">Tutup</button>
                    </div>
                </div>
            </div>
        </div>
        <!--===========================================================end modal reklame main==============================================================================-->

        <!--===========================================================modal reklame detail==============================================================================-->
        <!--modal add or edit-->
        <div id="modal_add_edit_detail" class="modal fade">
            <div class="modal-dialog modal-xl">
                <div class="modal-content">
                    <div class="modal-header">
                        <h4 class="modal-title">Tambah Jenis Usaha</h4>
                        <button type="button" class="close" data-dismiss="modal" aria-hidden="true">&times;</button>
                    </div>   
                    <div class="modal-body">
                        <div class="row">
                            <div class="col-md-12">
                                <div class="box-body addAbtPdam form_periode" >
                                    <form name="<%=FrmIklanMasterDetail.FRM_NAME_IKLAN_MASTER_DETAIL %>" id="<%=FrmIklanMasterDetail.FRM_NAME_IKLAN_MASTER_DETAIL %>" method="post">

                                    </form>
                                </div>
                            </div>
                        </div>
                    </div>
                    <div class="modal-footer">
                        <input type="button" value="Simpan" id="btn_save_edt_detail" class="btn btn-success">
                        <button type="button" class="btn btn-danger add_edit_detail">Tutup</button>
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
                //=======================ACTION PERIODE REKLAME==============
                btnsimpankatusaha();//add and edit periode
                $(".modal_periode").click(function (){//how main modal periode
                    $("#modal_rek_periode").modal("show");
                    periode_rek();
                });
                //===================END ACTION PERIODE REKLAME==============

                //======================ACTION JENIS REKLAME=================
                $(".modal_jenis").click(function (){//show main modal jenis
                    $("#modal_rek_jenis").modal("show");
                    jenis_rek();
                });
                add_edit_jenis();//close mdl add edit and show main modal
                btn_save_edt_jenis();//save or edit jenis
                //======================END ACTION JENIS REKLAME=============

                //=====================action satuan reklame ================
                $(".modal_satuan").click(function (){//show main modal satuan
                   $("#modal_rek_satuan").modal("show");
                   satuan_rek();//==table list
                });
                btn_satuan_reklame();//hide main modal and show add/edit modal
                btn_save_edt_satuan();//save satuan iklan
                //=================end action satuan reklame ================

                //=================maater main periode ======================
                masterMainPeriode();//tabel list master main periode
                //=============end mater main periode ======================
                //
                //=================action master main=========================
                //mastermain();//==table list
                btn_new_maindetail();//add new data iklan master main parent
                add_edit_detail();//close modal master detail,show modal master detail
                btn_cnl_maindetail();//cancle to update
                //=================end action master main=====================

                //=================action master detail=========================
                btn_save_edt_detail();//save ditail data
                btnAddNewMainDetailPeriode();//add data
                $(".main").on("click",".btnAddNewMainPeriode",function (){
                    var oidMasterMainPeriode = $(this).val();
                    $('#modalTarifReklame').modal({backdrop: 'static', keyboard: false});
                    $("#modalTarifReklame").modal("show");
                    $("#modalTarifReklamePeriode").val(oidMasterMainPeriode);
                    mastermain(oidMasterMainPeriode);//==table list
                    schTbMasterMain();
                });
                $("#modal_rek_maindetail").on('click','.clodeRekMainDetail',function (){
                    $("#modalTarifReklame").modal("show");
                    var oidMasterMainPeriode = $("#<%=FrmIklanMasterMain.fieldNames[FrmIklanMasterMain.FRM_FIELD_OID_MAIN_PERIODE]%>").val();
                     mastermain(oidMasterMainPeriode);//==table list
                });
                //=================end action master detail=========================
            });

            //function search tb mastermain
            function schTbMasterMain(){
                $(".searchData").change(function (){
                    var oid = $("#modalTarifReklamePeriode").val();
                    mastermain(oid);
                });
            }

            //========================================= master main periode ==========================================
            
            function privilage_masterMainPeriode(){
                <%if(userSession.checkPrivG1G2ObjCommand(AppObjInfo.G1_I_TAKSU,AppObjInfo.G2_MASTER_DATA,AppObjInfo.OBJ_MASTER_DATA, AppObjInfo.COMMAND_SUBMIT) != true){%> 
                $("#masterMainPeriode #btnAddNewMainPeriode").remove();
                $("#masterMainPeriode #btnDelNewMainPeriode").remove();
                <%}%> 
            }
            function masterMainPeriode(){//==table list
                $('#masterMainPeriode').dataTable({
                    "destroy": true,
                    "bJQueryUI" : true,
                    "sPaginationType" : "full_numbers",
                    "iDisplayLength":10,
                    "bProcessing" : true,
                    "bServerSide" : true,

                    "sAjaxSource" : "<%= approot%>/ReklameAjax?command=<%= Command.LOAD%>&table=6&user=0",
                    "aoColumns" :   [{"sWidth" : "10%","bSearchable" : true, "bVisible" : true, "asSorting" : [ "desc" ] },
                                    {"sWidth" : "10%","bSortable" : true },//1
                                    {"sWidth" : "10%","bSortable" : false }
                                    ],
                            "initComplete": function(settings, json) {
                            },
                            "fnDrawCallback": function( oSettings ) {
                                btnDelNewMainPeriode();//delete
                                privilage_masterMainPeriode();
                            } 

                });
            }

            function btnAddNewMainDetailPeriode(){
                $("#btnAddNewMainDetailPeriode").click(function (){
                    $.ajax({
                            type	: "POST",
                            url         : "<%= approot %>/ReklameAjax?command=<%= Command.SAVE %>&type_save=saveMasterMainPeriode",
                            dataType    : 'json',
                            cache	: false,
                            success     : function(data){
                                var massage = data.massage;
                                var massageSplit = massage.split(",");
                                if(data.status ==  <%=cmd_response.SUCCES %>){
        //                            swal(massageSplit[0], {icon: massageSplit[1]});
                                     swal({
                                        title: ""+massageSplit[0],
                                        text: "Data Ditambahkan 1 Periode!",
                                        icon: ""+massageSplit[1],
                                        button: "Oke",
                                      }).then((willDelete) => {
                                    if (willDelete) {
                                    }});
                                    masterMainPeriode();
                                }else if(data.status ==  <%=cmd_response.FAILED %>){
                                    swal(massageSplit[0], {icon: massageSplit[1]});
                                }
                            },
                            error : function(data){
                            }
                       }).done(function(){
        //                    masterMainPeriode();
                       });
                });
            }

            function btnDelNewMainPeriode(){
                $(".btnDelNewMainPeriode").click(function(){
                    var oidMasterMianPeriode = $(this).val();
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
                            $.ajax({
                               type	    : "POST",
                               url         : "<%= approot %>/ReklameAjax?command=<%= Command.DELETE %>&type_delete=delMasterMainPeriode&oidMasterMianPeriode="+oidMasterMianPeriode+"",
                               data        : $("#<%=FrmRekPeriode.FRM_NAME_REK_PERIODE%>").serialize(),
                               dataType    : 'json',
                               cache	    : false,
                               success     : function(data){
                                   var massage = data.massage;
                                   var massageSplit = massage.split(",");
                                   if(data.status ==  <%=cmd_response.SUCCES %>){
                                       swal(massageSplit[0], {icon: massageSplit[1]});
                                   }else{
                                       swal(massageSplit[0], {icon: massageSplit[1]});
                                   }
                               },
                               error : function(data){
                               }
                          }).done(function(){
                                masterMainPeriode();
                          });
                        } else {
                          swal("Batal Menghapus");
                        }
                      });
                });
            }
            //======================================end master main periode ==========================================
            //
            //=====all validate input=====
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
            //=============================

            //=======alert function========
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
            //===========================


            //=========================================================action periode reklame==============================================================
            function periode_rek(){//==table list
                $('#periode_rek').dataTable({
                    "destroy"           : true,
                    "bJQueryUI"         : true,
                    "sPaginationType"   : "full_numbers",
                    "iDisplayLength"    :10,
                    "bProcessing"       : true,
                    "bServerSide"       : true,

                    "sAjaxSource"       : "<%= approot%>/ReklameAjax?command=<%= Command.LOAD%>&table=1&user=0",
                    "aoColumns"         :   
                                        [
                                            {"sWidth" : "10%","bSearchable" : true, "bVisible" : true, "asSorting" : [ "desc" ] },
                                            {"sWidth" : "10%","bSortable" : true },//1
                                            {"sWidth" : "10%","bSortable" : true },
                                            {"sWidth" : "10%","bSortable" : true }
                                        ],
                    "initComplete": function(settings, json) {
                    },
                    "fnDrawCallback": function( oSettings ) {
                        add_edit_periode();//clode add_edit and show main periode
                        btn_del_per_reklame();//==delete periode
                        btn_periode_reklame();//show form edit or add
                        privilage_periode_rek();
                    } 

                });
            }
            //privilage
            function privilage_periode_rek(){
                <%if(userSession.checkPrivG1G2ObjCommand(AppObjInfo.G1_I_TAKSU,AppObjInfo.G2_MASTER_DATA,AppObjInfo.OBJ_MASTER_DATA, AppObjInfo.COMMAND_SUBMIT) != true){
                %> $("#periode_rek .btn_periode_reklame").remove();<%}%> 
                <%if(userSession.checkPrivG1G2ObjCommand(AppObjInfo.G1_I_TAKSU,AppObjInfo.G2_MASTER_DATA,AppObjInfo.OBJ_MASTER_DATA, AppObjInfo.COMMAND_SUBMIT) != true){
                %> $("#periode_rek .btn_del_per_reklame").remove();<%}%> 
            }
            function add_edit_periode(){//==clode add_edit and show main periode
                $(".add_edit_periode").click(function (){
                    $("#modal_add_edit_periode").modal("hide");
                    $("#modal_rek_periode").modal("show");
                });
            }
            function btn_periode_reklame(){//==show form edit or add
                $(".btn_periode_reklame").click(function (){
                   var oidperiode = $(this).val();
                    $.ajax({
                        type	    : "POST",
                        url             : "<%= approot %>/ReklameAjax?command=<%= Command.SUBMIT%>&type_form=formperiode&oidperiode="+oidperiode+"",
                        cache	    : false,
                        success         : function(data){
                            $("#modal_add_edit_periode").modal("show");
                            $("#<%=FrmRekPeriode.FRM_NAME_REK_PERIODE %>").html(data);
                            $("#modal_rek_periode").modal("hide");
                        },
                        error : function(data){
                        }
                   }).done(function(){
                   });
                });
            }
            function btnsimpankatusaha(){//==add and edit periode
                $("#btnsimpankatusaha").click(function (){
                    var per_name = $("#<%=FrmRekPeriode.fieldNames[FrmRekPeriode.FRM_FIELD_NAME_REK_PERIODE] %>");
                    var per_kode = $("#<%=FrmRekPeriode.fieldNames[FrmRekPeriode.FRM_FIELD_KODE_REK_PERIODE] %>");
                    var data_vali = [per_name,per_kode];
                    if(validate(data_vali) == 0){
                        var oidperiode = $("#<%=FrmRekPeriode.fieldNames[FrmRekPeriode.FRM_FIELD_REK_PERIODE_ID]%>").val();
                        //alert(oidperiode);
                        $.ajax({
                            type	    : "POST",
                            url         : "<%= approot %>/ReklameAjax?command=<%= Command.SAVE %>&type_save=saveperiode&oidperiode="+oidperiode+"",
                            data        : $("#<%=FrmRekPeriode.FRM_NAME_REK_PERIODE%>").serialize(),
                            dataType    : 'json',
                            cache	    : false,
                            success     : function(data){
                                if(data.status ==  <%=cmd_response.SUCCES %>){
                                    if(oidperiode != 0){
                                        sweetAlert("Berhasil Edit Data",1);
                                    }else{
                                        sweetAlert("Berhasil Menambah Data",1);
                                    }
                                    $("#modal_add_edit_periode").modal("hide");
                                    $("#modal_rek_periode").modal("show");
                                    periode_rek();
                                }else{
                                    if(oidperiode != 0){
                                        sweetAlert("Gagal Edit Data",4);
                                    }else{
                                        sweetAlert("Gagal Menambah Data",4);
                                    }
                                }
                            },
                            error : function(data){
                            }
                       }).done(function(){
                       });
                   }else{
                        sweetAlert("Harap Lengkapi Data",3);
                   }
                });
            }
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
                            $.ajax({
                               type	    : "POST",
                               url         : "<%= approot %>/ReklameAjax?command=<%= Command.DELETE %>&type_delete=delperiode&oidperiode="+oidperiode+"",
                               data        : $("#<%=FrmRekPeriode.FRM_NAME_REK_PERIODE%>").serialize(),
                               dataType    : 'json',
                               cache	    : false,
                               success     : function(data){
                                   if(data.status ==  <%=cmd_response.SUCCES %>){
                                       sweetAlert("Berhasil Hapus Data",1);
                                       periode_rek();
                                       $("#modal_add_edit_periode").modal("hide");
                                       $("#modal_rek_periode").modal("show");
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
            //==============================================END action periode reklam=========================================================================

            //=========================================================action jenis reklame==============================================================
            function jenis_rek(){//==table list
                $('#jenis_rek').dataTable({
                    "destroy": true,
                    "bJQueryUI" : true,
                    "sPaginationType" : "full_numbers",
                    "iDisplayLength":10,
                    "bProcessing" : true,
                    "bServerSide" : true,

                    "sAjaxSource" : "<%= approot%>/ReklameAjax?command=<%= Command.LOAD%>&table=2&user=0",
                    "aoColumns" :   [{"sWidth" : "10%","bSearchable" : true, "bVisible" : true, "asSorting" : [ "desc" ] },
                                    {"sWidth" : "10%","bSortable" : true },//1
                                    {"sWidth" : "10%","bSortable" : true },
                                    {"sWidth" : "10%","bSortable" : true }
                                    ],
                            "initComplete": function(settings, json) {
                            },
                            "fnDrawCallback": function( oSettings ) {
                                btn_jenis_reklame();//modal add and edit
                                btn_del_jenis_rek();//delete jenis iklan
                                privilage_jenis_rek()();
                            } 

                });
            }
            //privilage
            function privilage_jenis_rek(){
                <%if(userSession.checkPrivG1G2ObjCommand(AppObjInfo.G1_I_TAKSU,AppObjInfo.G2_MASTER_DATA,AppObjInfo.OBJ_MASTER_DATA, AppObjInfo.COMMAND_SUBMIT) != true){
                %> $("#jenis_rek .btn_jenis_reklame").remove();<%}%> 
                <%if(userSession.checkPrivG1G2ObjCommand(AppObjInfo.G1_I_TAKSU,AppObjInfo.G2_MASTER_DATA,AppObjInfo.OBJ_MASTER_DATA, AppObjInfo.COMMAND_SUBMIT) != true){
                %> $("#jenis_rek .btn_del_jenis_rek").remove();<%}%> 
            }
            function btn_jenis_reklame(){//modal add and edit
                $(".btn_jenis_reklame").click(function (){
                    $("#modal_rek_jenis").modal("hide");
                    $("#modal_add_edit_jenis").modal("show");
                });
            }
            function add_edit_jenis(){//close mdl add edit and show main modal
                $(".add_edit_jenis").click(function (){
                    $("#modal_rek_jenis").modal("show");
                    $("#modal_add_edit_jenis").modal("hide");
                });
            }
            function btn_jenis_reklame(){//modal add and edit
                $(".btn_jenis_reklame").click(function (){
                    var oidjenis = $(this).val();
                    $.ajax({
                        type	    : "POST",
                        url             : "<%= approot %>/ReklameAjax?command=<%= Command.SUBMIT%>&type_form=formjenis&oidjenis="+oidjenis+"",
                        cache	    : false,
                        success         : function(data){
                            $("#modal_add_edit_jenis").modal("show");
                            $("#<%=FrmRekJenis.FRM_NAME_REK_JENIS %>").html(data);
                            $("#modal_rek_jenis").modal("hide");
                        },
                        error : function(data){
                        }
                   }).done(function(){
                   });
                });
            }
            function btn_save_edt_jenis(){//save or edit jenis
                $("#btn_save_edt_jenis").click(function (){
                    var jns_rek = $("#<%=FrmRekJenis.fieldNames[FrmRekJenis.FRM_FIELD_KODE_REK_JENIS] %>");
                    var kd_rek = $("#<%=FrmRekJenis.fieldNames[FrmRekJenis.FRM_FIELD_KODE_REK_JENIS] %>");
                    var trf_rek = $("#<%=FrmRekJenis.fieldNames[FrmRekJenis.FRM_FIELD_TARIF_REK_JENIS] %>");
                    var data_vali = [jns_rek,kd_rek,trf_rek];
                    if(validate(data_vali) == 0){
                        var oidJenis = $("#<%=FrmRekJenis.fieldNames[FrmRekJenis.FRM_FIELD_REK_JENIS_ID]%>").val();
                        //alert(oidperiode);
                        $.ajax({
                            type	    : "POST",
                            url         : "<%= approot %>/ReklameAjax?command=<%= Command.SAVE %>&type_save=savejenis&oidjenis="+oidJenis+"",
                            data        : $("#<%=FrmRekJenis.FRM_NAME_REK_JENIS%>").serialize(),
                            dataType    : 'json',
                            cache	    : false,
                            success     : function(data){
                                if(data.status ==  <%=cmd_response.SUCCES %>){
                                    if(oidJenis != 0){
                                        sweetAlert("Berhasil Edit Data",1);
                                    }else{
                                        sweetAlert("Berhasil Menambah Data",1);
                                    }
                                    $("#modal_add_edit_jenis").modal("hide");
                                    $("#modal_rek_jenis").modal("show");
                                    jenis_rek();
                                }else{
                                    if(oidJenis != 0){
                                        sweetAlert("Gagal Edit Data",4);
                                    }else{
                                        sweetAlert("Gagal Menambah Data",4);
                                    }
                                }
                            },
                            error : function(data){
                            }
                       }).done(function(){
                       });
                    }else{
                        sweetAlert("Harap Isi Semua Data",3);
                    }
                });
            }
            function btn_del_jenis_rek(){//delete jenis iklan
                $(".btn_del_jenis_rek").click(function (){
                    swal({
                        title: "Apakah Ingin Menghapus Data ?",
                        text: "",
                        icon: "warning",
                        buttons: true,
                        dangerMode: true,
                      })
                      .then((willDelete) => {
                        if (willDelete) {
                            var oidJenis = $(this).val();
                             $.ajax({
                                type	    : "POST",
                                url         : "<%= approot %>/ReklameAjax?command=<%= Command.DELETE %>&type_delete=deljenis&oidJenis="+oidJenis+"",
                                data        : $("#<%=FrmRekJenis.FRM_NAME_REK_JENIS%>").serialize(),
                                dataType    : 'json',
                                cache	    : false,
                                success     : function(data){
                                    if(data.status ==  <%=cmd_response.SUCCES %>){
                                        sweetAlert("Berhasil Hapus Data",1);
                                        jenis_rek();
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
            //=========================================================end action jenis reklame==============================================================

            //=========================================================action Satuan reklame==================================================================
            function satuan_rek(){//==table list
                $('#satuan_rek').dataTable({
                    "destroy": true,
                    "bJQueryUI" : true,
                    "sPaginationType" : "full_numbers",
                    "iDisplayLength":10,
                    "bProcessing" : true,
                    "bServerSide" : true,

                    "sAjaxSource" : "<%= approot%>/ReklameAjax?command=<%= Command.LOAD%>&table=3&user=0",
                    "aoColumns" :   [{"sWidth" : "10%","bSearchable" : true, "bVisible" : true, "asSorting" : [ "desc" ] },
                                    {"sWidth" : "10%","bSortable" : true },//1
                                    {"sWidth" : "10%","bSortable" : true }
                                    ],
                            "initComplete": function(settings, json) {
                                btn_satuan_reklame();//show add/edit form
                                add_edit_satuan();//hide  mdl edit/add and show main modal
                                btn_del_satuan_rek();//delete satuan reklame
                            },
                            "fnDrawCallback": function( oSettings ) {
                                privilage_satuan_rek();
                            } 

                });
            }
            //privilage
            function privilage_satuan_rek(){
                <%if(userSession.checkPrivG1G2ObjCommand(AppObjInfo.G1_I_TAKSU,AppObjInfo.G2_MASTER_DATA,AppObjInfo.OBJ_MASTER_DATA, AppObjInfo.COMMAND_SUBMIT) != true){
                %> $("#satuan_rek .btn_satuan_reklame").remove();<%}%> 
                <%if(userSession.checkPrivG1G2ObjCommand(AppObjInfo.G1_I_TAKSU,AppObjInfo.G2_MASTER_DATA,AppObjInfo.OBJ_MASTER_DATA, AppObjInfo.COMMAND_SUBMIT) != true){
                %> $("#satuan_rek .btn_del_satuan_rek").remove();<%}%> 
            }
            function btn_satuan_reklame(){//hide main modal and show add/edit modal 
                $(".btn_satuan_reklame").click(function (){
                    var oidunit = $(this).val();
                    $.ajax({
                        type	    : "POST",
                        url             : "<%= approot %>/ReklameAjax?command=<%= Command.SUBMIT%>&type_form=formsatuan&oidunit="+oidunit+"",
                        cache	    : false,
                        success         : function(data){
                            $("#modal_rek_satuan").modal("hide");
                            $("#modal_add_edit_satuan").modal("show");
                            $("#<%=FrmUnit.FRM_NAME_UNIT %>").html(data);
                        },
                        error : function(data){
                        }
                   }).done(function(){
                   });
                });
            }
            function btn_save_edt_satuan(){//save satuan iklan
                $("#btn_save_edt_satuan").click(function (){
                    var kd_unit = $("#<%=FrmUnit.fieldNames[FrmUnit.FRM_FIELD_CODE] %>");
                    var nm_unit = $("#<%=FrmUnit.fieldNames[FrmUnit.FRM_FIELD_NAME] %>");
                    var data_vali = [kd_unit,nm_unit];
                    if(validate(data_vali) == 0){
                        var oidsatuan = $("#<%=FrmUnit.fieldNames[FrmUnit.FRM_FIELD_UNIT_ID]%>").val();
                        //alert(oidperiode);
                        $.ajax({
                            type	    : "POST",
                            url         : "<%= approot %>/ReklameAjax?command=<%= Command.SAVE %>&type_save=savesatuan&oidsatuan="+oidsatuan+"",
                            data        : $("#<%=FrmUnit.FRM_NAME_UNIT%>").serialize(),
                            dataType    : 'json',
                            cache	    : false,
                            success     : function(data){
                                if(data.status ==  <%=cmd_response.SUCCES %>){
                                    if(oidsatuan != 0){
                                        sweetAlert("Berhasil Edit Data",1);
                                    }else{
                                        sweetAlert("Berhasil Menambah Data",1);
                                    }
                                    $("#modal_add_edit_satuan").modal("hide");
                                    $("#modal_rek_satuan").modal("show");
                                    satuan_rek();
                                }else{
                                    if(oidsatuan != 0){
                                        sweetAlert("Gagal Edit Data",4);
                                    }else{
                                        sweetAlert("Gagal Menambah Data",4);
                                    }
                                }
                            },
                            error : function(data){
                            }
                       }).done(function(){
                       });
                    }else{
                        sweetAlert("Harap Isi Semua Data",3);
                    }
                });
            }
            function btn_del_satuan_rek(){//delete satuan reklame
                $(".btn_del_satuan_rek").click(function (){
                    swal({
                        title: "Apakah Ingin Menghapus Data ?",
                        text: "",
                        icon: "warning",
                        buttons: true,
                        dangerMode: true,
                      })
                      .then((willDelete) => {
                        if (willDelete) {
                            var oidsatuan = $(this).val();
                             $.ajax({
                                type	    : "POST",
                                url         : "<%= approot %>/ReklameAjax?command=<%= Command.DELETE %>&type_delete=delsatuan&oidsatuan="+oidsatuan+"",
                                data        : $("#<%=FrmUnit.FRM_NAME_UNIT %>").serialize(),
                                dataType    : 'json',
                                cache	    : false,
                                success     : function(data){
                                    if(data.status ==  <%=cmd_response.SUCCES %>){
                                        swal("Berhasil Hapus Data", {
                                            icon: "success",
                                        });
                                    }else{
                                         swal("Gagal Hapus Data", {
                                            icon: "error",
                                        });
                                    }
                                },
                                error : function(data){
                                }
                           }).done(function(){
                                satuan_rek();
                           });
                        } else {
                          swal("Batal Menghapus");
                        }
                    });
                });
            }
            function add_edit_satuan(){//hide  mdl edit/add and show main modal
                $(".add_edit_satuan").click(function (){
                    $("#modal_rek_satuan").modal("show");
                    $("#modal_add_edit_satuan").modal("hide");
                });
            }
            //=========================================================end action Satuan reklame==============================================================

            //==========================================================master main iklan ==================================================================== 
            function mastermain(oidMasterMainPeriode){//==table list
                var dataSearch = $("#modalTarifReklame #FRM_SEARCH").serialize();
                $('#mastermain').dataTable({
                    "destroy": true,
                    "bJQueryUI" : true,
                    "sPaginationType" : "full_numbers",
                    "iDisplayLength":10,
                    "bProcessing" : true,
                    "bServerSide" : true,

                    "sAjaxSource" : "<%= approot%>/ReklameAjax?command=<%= Command.LOAD%>&table=4&user=0&oidMasterMainPeriode="+oidMasterMainPeriode+"&"+dataSearch,
                    "aoColumns" :   [{"sWidth" : "10%","bSearchable" : true, "bVisible" : true, "asSorting" : [ "desc" ] },
                                    {"sWidth" : "10%","bSortable" : true },//1
                                    {"sWidth" : "10%","bSortable" : true },
                                    {"sWidth" : "10%","bSortable" : true },
                                    {"sWidth" : "10%","bSortable" : false }
                                    ],
                            "initComplete": function(settings, json) {
                                 btn_edt_maindetail();//====edit master main;
                            },
                            "fnDrawCallback": function( oSettings ) {
                                btn_add_new_maindetail();//show modal maindetai;
                                btn_del_mastermain_rek();//del master main;
                                privilage_mastermaine();
                            } 

                });
            }
            //privilage
            function privilage_mastermaine(){
                <%if(userSession.checkPrivG1G2ObjCommand(AppObjInfo.G1_I_TAKSU,AppObjInfo.G2_MASTER_DATA,AppObjInfo.OBJ_MASTER_DATA, AppObjInfo.COMMAND_SUBMIT) != true){
                %> $("#mastermain .btn_add_new_maindetail").remove();<%}%> 
                <%if(userSession.checkPrivG1G2ObjCommand(AppObjInfo.G1_I_TAKSU,AppObjInfo.G2_MASTER_DATA,AppObjInfo.OBJ_MASTER_DATA, AppObjInfo.COMMAND_SUBMIT) != true){
                %> $("#mastermain .btn_del_mastermain_rek").remove();<%}%> 
            }

            function show_form_main(oidMasterMain,oidMasterMainPeriode){
                $.ajax({
                    type	    : "POST",
                    url             : "<%= approot %>/ReklameAjax?command=<%= Command.SUBMIT%>&type_form=form_master_main&oidMasterMain="+oidMasterMain+"&oidMasterMainPeriode="+oidMasterMainPeriode,
                    cache	    : false,
                    success         : function(data){
                        $('#modal_rek_maindetail').modal({backdrop: 'static', keyboard: false});  
                        $("#modal_rek_maindetail").modal("show");
                        $("#<%=FrmIklanMasterMain.FRM_NAME_IKLAN_MASTER_MAIN %>").html(data);
                        if($("#<%=FrmIklanMasterMain.fieldNames[FrmIklanMasterMain.FRM_FIELD_REK_MAIN_ID]%>").val() != 0){
                            $("#btn_del_mastermain_rek").val(oidMasterMain);
                            $("#be_main_save").hide();
                            $("#af_main_save").show();
                            disabled();
                            mastermain();//==table list
                            masterdetail(oidMasterMain);//==table list
                        }else{
                            $("#be_main_save").show();
                            $("#af_main_save").hide();
                            masterdetail(oidMasterMain);//==table list

                        }
                    },
                    error : function(data){
                    }
               }).done(function(){
               });
            }
            function disabled_btn_detai(){//disabled btn edit del detail 
                $(".diss_edt_deta").attr('disabled', true); 
                $(".diss_del_deta").attr('disabled', true); 
            }
            function disabled(){//disabel after save 
                $("#<%=FrmIklanMasterMain.fieldNames[FrmIklanMasterMain.FRM_FIELD_REK_JENIS_ID]%>").attr('readonly', true); 
                $("#<%=FrmIklanMasterMain.fieldNames[FrmIklanMasterMain.FRM_FIELD_REK_LOKASI_ID]%>").attr('readonly', true); 
                $("#<%=FrmIklanMasterMain.fieldNames[FrmIklanMasterMain.FRM_FIELD_START_DATE]%>").attr('readonly', true); 
                $("#<%=FrmIklanMasterMain.fieldNames[FrmIklanMasterMain.FRM_FIELD_END_DATE]%>").attr('readonly', true); 
            }
            function undisabled(){//undisabel after save 
                $("#<%=FrmIklanMasterMain.fieldNames[FrmIklanMasterMain.FRM_FIELD_REK_JENIS_ID]%>").removeAttr('readonly');
                $("#<%=FrmIklanMasterMain.fieldNames[FrmIklanMasterMain.FRM_FIELD_REK_LOKASI_ID]%>").removeAttr('readonly');
                $("#<%=FrmIklanMasterMain.fieldNames[FrmIklanMasterMain.FRM_FIELD_START_DATE]%>").removeAttr('readonly');
                $("#<%=FrmIklanMasterMain.fieldNames[FrmIklanMasterMain.FRM_FIELD_END_DATE]%>").removeAttr('readonly');
            }
            function btn_new_maindetail(){//add new data iklan master main parent
                $(".btn_new_maindetail").click(function (){
                    var jns_rek = $("#<%=FrmIklanMasterMain.fieldNames[FrmIklanMasterMain.FRM_FIELD_REK_JENIS_ID]%>");
                    var loc_rek = $("#<%=FrmIklanMasterMain.fieldNames[FrmIklanMasterMain.FRM_FIELD_REK_LOKASI_ID]%>");
                    var start_rek = $("#<%=FrmIklanMasterMain.fieldNames[FrmIklanMasterMain.FRM_FIELD_START_DATE]%>");
                    var end_rek = $("#<%=FrmIklanMasterMain.fieldNames[FrmIklanMasterMain.FRM_FIELD_END_DATE]%>");
                    var dataval = [jns_rek,loc_rek,start_rek,end_rek];
                    if(validate(dataval) == 0){
                        var oidmain = $("#<%=FrmIklanMasterMain.fieldNames[FrmIklanMasterMain.FRM_FIELD_REK_MAIN_ID]%>").val();
                        $.ajax({
                            type	    : "POST",
                            url         : "<%= approot %>/ReklameAjax?command=<%= Command.SAVE %>&type_save=saveMain&oidmain="+oidmain+"",
                            data        : $("#<%=FrmIklanMasterMain.FRM_NAME_IKLAN_MASTER_MAIN %>").serialize(),
                            dataType    : 'json',
                            cache	    : false,
                            success     : function(data){
                                if(data.status ==  <%=cmd_response.SUCCES %>){
                                    if(oidmain != 0){
                                        swal("Berhasil Edit Data", {
                                            icon: "success",
                                        });
                                    }else{
                                        swal("Berhasil Menambah Data", {
                                            icon: "success",
                                        });
                                    }
                                    var oidMasterMainPeriode = $("#<%=FrmIklanMasterMain.fieldNames[FrmIklanMasterMain.FRM_FIELD_OID_MAIN_PERIODE]%>").val();
                                    show_form_main(data.oidResSave,oidMasterMainPeriode);
                                }else{
                                    if(oidmain != 0){
                                        if (data.status ==  <%=cmd_response.DATA_EXIST %>) {
                                            sweetAlert("Data Sudah Anda",2);
                                        }else{
                                            sweetAlert("Gagal Menambah Data",4);
                                        }
                                    }else{
                                        if (data.status ==  <%=cmd_response.DATA_EXIST %>) {
                                            sweetAlert("Data Sudah Anda",2);
                                        }else{
                                            sweetAlert("Gagal Menambah Data",4);
                                        }
                                    }
                                }
                            },
                            error : function(data){
                            }
                       }).done(function(){
                       });
                    }else{
                        swal("Harap Isi Semua Data", {
                            icon: "error",
                        });
                    }
                });
            }
            function btn_edt_maindetail(){//====edit master main
                $(".btn_edt_maindetail").click(function (){
                    $("#be_main_save").show();
                    $("#af_main_save").hide();
                    disabled_btn_detai();//disabled btn edit del detail 
                    undisabled();
                });
            }
            function btn_add_new_maindetail(){//show modal maindetai 
                 $(".btn_add_new_maindetail").click(function (){
                    $("#modalTarifReklame").modal("hide");
                    var oidMasterMain = $(this).val();
                    var oidMasterMainPeriode = $("#modalTarifReklamePeriode").val();
                    show_form_main(oidMasterMain,oidMasterMainPeriode);
                });
            }
            function btn_del_mastermain_rek(){//del master main
                $(".btn_del_mastermain_rek").click(function (){
                     swal({
                        title: "Apakah Ingin Menghapus Data ?",
                        text: "",
                        icon: "warning",
                        buttons: true,
                        dangerMode: true,
                      })
                      .then((willDelete) => {
                        if (willDelete) {
                            var oidMain = $(this).val();
                             $.ajax({
                                type	    : "POST",
                                url         : "<%= approot %>/ReklameAjax?command=<%= Command.DELETE %>&type_delete=delMain&oidMain="+oidMain+"",
                                data        : $("#<%=FrmUnit.FRM_NAME_UNIT %>").serialize(),
                                dataType    : 'json',
                                cache	    : false,
                                success     : function(data){
                                    if(data.status ==  <%=cmd_response.SUCCES %>){
                                        swal("Berhasil Hapus Data", {
                                            icon: "success",
                                        });
                                        $("#modal_rek_maindetail").modal("hide");
                                    }else{
                                         swal("Gagal Hapus Data", {
                                            icon: "error",
                                        });
                                    }
                                },
                                error : function(data){
                                }
                           }).done(function(){
                                var oidmain = $("#modalTarifReklamePeriode").val();
                                mastermain(oidmain);
                           });
                        } else {
                          swal("Batal Menghapus");
                        }
                    });
                });
            }
            function btn_tbhnilai_maindetail(){//show modal master detail 
                $(".btn_tbhnilai_maindetail").click(function (){
                    var oidMasterDetail = $(this).val();
                    var oidJenis = $("#<%=FrmIklanMasterMain.fieldNames[FrmIklanMasterMain.FRM_FIELD_REK_JENIS_ID]%>_HIDDEN").val();
                    var oidMasterMain = $("#<%=FrmIklanMasterMain.fieldNames[FrmIklanMasterMain.FRM_FIELD_REK_MAIN_ID]%>").val();
                    $.ajax({
                        type	    : "POST",
                        url             : "<%= approot %>/ReklameAjax?command=<%= Command.SUBMIT%>&type_form=formMasterDetail&oidMasterDetail="+oidMasterDetail+"&oidJenis="+oidJenis+"&oidMasterMain="+oidMasterMain+"",
                        cache	    : false,
                        success         : function(data){
                            $("#modal_rek_maindetail").modal("hide");//modal master main
                            $('#modal_add_edit_detail').modal({backdrop: 'static', keyboard: false});  
                            $("#modal_add_edit_detail").modal("show");//modal master detail
                            $("#<%=FrmIklanMasterDetail.FRM_NAME_IKLAN_MASTER_DETAIL %>").html(data);
                        },
                        error : function(data){
                        }
                   }).done(function(){
                   });
                });
                //btn_save_edt_detail();
            }
            function add_edit_detail(){//close modal master detail,show modal master detail
                $(".add_edit_detail").click(function (){
                    $("#modal_rek_maindetail").modal("show");//modal master main
                    $("#modal_add_edit_detail").modal("hide");//modal master detail
                });
            }
            function btn_cnl_maindetail(){//cancle to update
                $(".btn_cnl_maindetail").click(function (){
                    var oidMasterMain = $("#<%=FrmIklanMasterMain.fieldNames[FrmIklanMasterMain.FRM_FIELD_REK_MAIN_ID] %>").val();
                    var oidMasterMainPeriode = $("#<%=FrmIklanMasterMain.fieldNames[FrmIklanMasterMain.FRM_FIELD_OID_MAIN_PERIODE]%>").val();
                    show_form_main(oidMasterMain,oidMasterMainPeriode);
                });
            }
            //=======================================================end master main iklan======================================================================

            //=======================================================action master detail========================================================================
            //
            function masterdetail(oidmastermain){//==table list
                $('#masterdetail').dataTable({
                    "destroy": true,
                    "bJQueryUI" : true,
                    "sPaginationType" : "full_numbers",
                    "iDisplayLength":10,
                    "bProcessing" : true,
                    "bServerSide" : true,

                    "sAjaxSource" : "<%= approot%>/ReklameAjax?command=<%= Command.LOAD%>&table=5&user=0&oidmastermain="+oidmastermain,
                    "aoColumns" :   [{"sWidth" : "10%","bSearchable" : true, "bVisible" : true, "asSorting" : [ "desc" ] },
                                    {"sWidth" : "10%","bSortable" : true },//1
        //                            {"sWidth" : "10%","bSortable" : true },
        //                            {"sWidth" : "10%","bSortable" : true },
        //                            {"sWidth" : "10%","bSortable" : true },
                                    {"sWidth" : "10%","bSortable" : true },
                                    {"sWidth" : "10%","bSortable" : true },
                                    {"sWidth" : "10%","bSortable" : false }
                                    ],
                            "initComplete": function(settings, json) {
                            },
                            "fnDrawCallback": function( oSettings ) {
                               btn_tbhnilai_maindetail();//show modal master detail 
                               btn_del_masterdetail_rek();//delete detail
                               privilage_masterdetail();
                            } 

                });
            }
             //privilage
            function privilage_masterdetail(){
                <%if(userSession.checkPrivG1G2ObjCommand(AppObjInfo.G1_I_TAKSU,AppObjInfo.G2_MASTER_DATA,AppObjInfo.OBJ_MASTER_DATA, AppObjInfo.COMMAND_SUBMIT) != true){
                %> $("#masterdetail .btn_add_new_maindetail").remove();<%}%> 
                <%if(userSession.checkPrivG1G2ObjCommand(AppObjInfo.G1_I_TAKSU,AppObjInfo.G2_MASTER_DATA,AppObjInfo.OBJ_MASTER_DATA, AppObjInfo.COMMAND_SUBMIT) != true){
                %> $("#masterdetail .diss_del_deta").remove();<%}%> 
            }
            function hitungjmlhpajak(){//cout jumlah pajak
                var nilaiStrategis = parseInt($("#<%=FrmIklanMasterDetail.fieldNames[FrmIklanMasterDetail.FRM_FIELD_NILAI_STRATEGIS]%>").val());
                var Njop = parseInt($("#<%=FrmIklanMasterDetail.fieldNames[FrmIklanMasterDetail.FRM_FIELD_NJOP]%>").val());
                var Tarif = parseInt($("#<%=FrmIklanMasterDetail.fieldNames[FrmIklanMasterDetail.FRM_FIELD_TARIF]%>").val());

                var nilaiSewa = nilaiStrategis + Njop;
                var jumlahPajak = (nilaiSewa*Tarif)/100;

                $("#<%=FrmIklanMasterDetail.fieldNames[FrmIklanMasterDetail.FRM_FIELD_NILAI_SEWA]%>").val(nilaiSewa);
                $("#<%=FrmIklanMasterDetail.fieldNames[FrmIklanMasterDetail.FRM_FIELD_JUMLAH_PAJAK]%>").val(jumlahPajak);
            }
            function btn_save_edt_detail(){//save ditail data
                $("#modal_add_edit_detail #btn_save_edt_detail").click(function (){
                    var period = $("#<%=FrmIklanMasterDetail.fieldNames[FrmIklanMasterDetail.FRM_FIELD_PERIODE_ID]%>");
                    var satuan = $("#<%=FrmIklanMasterDetail.fieldNames[FrmIklanMasterDetail.FRM_FIELD_SATUAN_ID]%>");
        //            var Nstrategis = $("#<%=FrmIklanMasterDetail.fieldNames[FrmIklanMasterDetail.FRM_FIELD_NILAI_STRATEGIS]%>");
        //            var NJOP = $("#<%=FrmIklanMasterDetail.fieldNames[FrmIklanMasterDetail.FRM_FIELD_NJOP]%>");

                    var Dvalidate = [period,satuan];
                    if(validate(Dvalidate) == 0){
                        var oidMain = $("#<%=FrmIklanMasterDetail.fieldNames[FrmIklanMasterDetail.FRM_FIELD_REK_MAIN_ID]%>").val();
                        var oiDetail = $("#<%=FrmIklanMasterDetail.fieldNames[FrmIklanMasterDetail.FRM_FIELD_REK_DETAIL_ID]%>").val();
                         $.ajax({
                            type	    : "POST",
                            url             : "<%= approot %>/ReklameAjax?command=<%= Command.SAVE %>&type_save=saveDetail&oiDetail="+oiDetail+"&oidMain="+oidMain+"",
                            data            : $("#<%=FrmIklanMasterDetail.FRM_NAME_IKLAN_MASTER_DETAIL %>").serialize(),
                            dataType        : 'json',
                            cache	    : false,
                            success         : function(data){
                                if(data.status ==  <%=cmd_response.SUCCES %>){
                                    if(oiDetail != 0){
                                        sweetAlert("Berhasil Edit Data",1);
                                    }else{
                                        sweetAlert("Berhasil Menambah Data",1);
                                    }
                                    $("#modal_rek_maindetail").modal("show");//modal master main
                                    $("#modal_add_edit_detail").modal("hide");//modal master detail
                                    masterdetail(oidMain);
                                }else if(data.status ==  <%=cmd_response.DATA_EXIST %>){
                                    sweetAlert("Periode Sudah Ada",2);
                                }else{
                                    if(oiDetail != 0){
                                        sweetAlert("Gagal Edit Data",4);
                                    }else{
                                        sweetAlert("Gagal Menambah Data",4);
                                    }
                                }
                            },
                            error : function(data){
                            }
                       }).done(function(){
                       });
                    }else{
                        sweetAlert("Harap Isi Semua Data",3);
                    }
                });
            }
            function btn_del_masterdetail_rek(){//delete detail
                $(".btn_del_masterdetail_rek").click(function (){
                     swal({
                        title: "Apakah Ingin Menghapus Data ?",
                        text: "",
                        icon: "warning",
                        buttons: true,
                        dangerMode: true,
                      })
                      .then((willDelete) => {
                        if (willDelete) {
                            var oidDetail = $(this).val();
                            var oidMain = $("#<%=FrmIklanMasterDetail.fieldNames[FrmIklanMasterDetail.FRM_FIELD_REK_MAIN_ID]%>").val();
                             $.ajax({
                                type	    : "POST",
                                url         : "<%= approot %>/ReklameAjax?command=<%= Command.DELETE %>&type_delete=delDetail&oidDetail="+oidDetail+"",
                                dataType    : 'json',
                                cache	    : false,
                                success     : function(data){
                                    if(data.status ==  <%=cmd_response.SUCCES %>){
                                        sweetAlert("Berhasil Hapus Data",1);
                                    }else{
                                        sweetAlert("Gagal Hapus Data",4);
                                    }
                                },
                                error : function(data){
                                }
                           }).done(function(){
                                masterdetail(oidMain);
                           });
                        } else {
                          swal("Batal Menghapus");
                        }
                    });
                });
            }
             //===================================================end action master detail========================================================================
        </script>
    </body>
</html>
