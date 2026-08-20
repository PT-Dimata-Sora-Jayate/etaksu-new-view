<%@page import="com.dimata.wpupload.entity.reklame.PstReklameKategori"%>
<%@page import="com.dimata.wpupload.entity.reklame.ReklameKategori"%>
<%@page import="com.dimata.wpupload.entity.reklame.Reklamepermohonan"%>
<%@page import="com.dimata.wpupload.entity.reklame.PstReklamepermohonan"%>
<%@page import="com.dimata.wpupload.entity.wpnamabadan.Subjenisusaha"%>
<%@page import="com.dimata.wpupload.entity.wpnamabadan.PstSubjenisusaha"%>
<%@page import="com.dimata.wpupload.entity.wpnamabadan.PstJenisUsaha"%>
<%@page import="com.dimata.abt_pdam.entity.abtKode.Abtkode"%>
<%@page import="com.dimata.abt_pdam.entity.abtKode.PstAbtkode"%>
<%@page import="com.dimata.cmd_response"%>
<%@page import="com.dimata.wpupload.entity.esptpd.PstReklameSkpdMain"%>
<%@page import="com.dimata.wpupload.form.esptpd.FrmReklame_jbb"%>
<%@page import="com.dimata.wpupload.form.esptpd.FrmReklameSkpdDetail"%>
<%@page import="com.dimata.iklan.entity.jenis_rek.RekJenis"%>
<%@page import="com.dimata.iklan.entity.jenis_rek.PstRekJenis"%>
<%@page import="com.dimata.wpupload.form.esptpd.FrmReklameSkpdMain"%>
<%@page import="com.dimata.iklan.entity.periode_rek.RekPeriode"%>
<%@page import="com.dimata.iklan.entity.periode_rek.PstRekPeriode"%>
<%@page import="com.dimata.abt_pdam.entity.jenisPajak.JenisPajak"%>
<%@page import="com.dimata.abt_pdam.entity.jenisPajak.PstJenisPajak"%>
<%@page import="com.dimata.harisma.entity.masterdata.PstKabupaten"%>
<%@page import="com.dimata.harisma.entity.masterdata.PstKecamatan"%>
<%@page import="com.dimata.harisma.entity.masterdata.PstKelurahan"%>
<%@page import="com.dimata.harisma.entity.masterdata.Kecamatan"%>
<%@page import="com.dimata.harisma.entity.masterdata.Kelurahan"%>
<%@page import="com.dimata.harisma.entity.masterdata.Kabupaten"%>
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
<%@page import="com.dimata.wpupload.entity.wpuser.PstAppUserWP"%>
<%@page import="com.dimata.wpupload.entity.wpnamabadan.PstNamaBadan"%>
<%@page import="com.dimata.wpupload.entity.wpnamabadan.NamaBadan"%>
<%@page import="java.util.Vector"%>
<%@page import="java.text.SimpleDateFormat"%>
<%@page import="com.dimata.saras.entity.admin.PstAppUser"%>

<%@ include file = "../main/javainit.jsp" %>
<%@ include file = "../main/checkuser.jsp" %>
<%@include file="menu/menuactive.jsp" %>
<%
    pelaporan = "active";
    pelaporanChil = "show";
%>
<!DOCTYPE html>
<html lang="en">
    <head>
        <meta charset="utf-8" />
        <meta http-equiv="X-UA-Compatible" content="IE=edge" />
        <meta name="viewport" content="width=device-width, initial-scale=1, shrink-to-fit=no" />
        <meta name="description" content="" />
        <meta name="author" content="" />
        <title>Pelaporan Pajak | <%=appName%></title>
        <link href="<%=approot%>/imgcompany/tabanan.png" rel="shortcut icon" />
        <link href="css/styles.css" rel="stylesheet" />
        <link href="https://cdn.datatables.net/1.10.20/css/dataTables.bootstrap4.min.css" rel="stylesheet" crossorigin="anonymous" />
        <style type="text/css">
            #dataAutoWp li{
                background-color: #fff;
                height: 45px;
                line-height: 40px;
                box-shadow: 1px 10px 12px #888888;
            }
            #dataAutoWp li button{
                width: 100%;
                background-color: transparent;
                border: none;
                text-align: left;
            }
            #dataAutoWp li:hover{
                background-color: #d4d4d4;
            }
            #dataAutoWp{
                border-bottom-right-radius: 10px;
                border-bottom-left-radius: 10px;
            }
        </style>
    </head>
    <%
        SystemProperty systemProperty = new SystemProperty();
        Vector listViewSysProp = PstSystemProperty.list(0, 0, "`SYSPROP_ID`=504404721012714166", ""); 
        systemProperty = (SystemProperty) listViewSysProp.get(0);
    
        String submitrespon = FRMQueryString.requestString(request, "submitrespon");    
        String masaPajakRespon = FRMQueryString.requestString(request, "masapajaklapor");
        String tahunPajakRespon = FRMQueryString.requestString(request, "tahunpajaklapor");
        String npwpdRespon = FRMQueryString.requestString(request, "npwpdpajaklapor");
        String messageStringRespon = FRMQueryString.requestString(request, "messageStringRespon");
        long oidBadanSel = FRMQueryString.requestLong(request, "id_badan");
        int jenisPajak = FRMQueryString.requestInt(request, "jenispajak");
        String noNpwpd = FRMQueryString.requestString(request, "search");
        String dataid = FRMQueryString.requestString(request, "dataId");
        String vlmabt = FRMQueryString.requestString(request, "jmlhVolume");
        String jmlhVolume = (vlmabt == "" ? "0" : vlmabt);

        //sysprope
        String enablePhr = PstSystemProperty.getValueByName("ENABLE_PHR");

        Vector listNamaBadan = new Vector(1,1);
        Vector listESPTPD = new Vector (1,1);
        Vector badanSelected = new Vector (1,1);

        Vector bdkab = new Vector (1,1);
        Vector bdkel = new Vector (1,1);
        Vector bdkec = new Vector (1,1);

        Vector badan_key = new Vector(1,1);
        Vector badan_val = new Vector(1,1); 

        ESPTPD esptpd = new ESPTPD();
        NamaBadan namaBadan = new NamaBadan();
        NamaBadan listBadan = new NamaBadan();

        Kabupaten kabupaten = new Kabupaten();
        Kelurahan kelurahan = new Kelurahan();
        Kecamatan kecamatan = new Kecamatan();
        Subjenisusaha entSubjenisusaha = new Subjenisusaha();

        /*listNamaBadan = PstNamaBadan.listJoin(0, 0, 
                "viewUser."+PstAppUserWP.fieldNames[PstAppUserWP.FLD_USER_ID]+"='"+ noNpwpd +"'", "");*/
        if(!noNpwpd.equals("") && !noNpwpd.equals(null)){
            listNamaBadan = PstNamaBadan.listJoin(0, 0, 
                      PstAppUserWP.fieldNames[PstAppUserWP.FLD_USER_ID]+"='"+ noNpwpd +"' and "+PstNamaBadan.fieldNames[PstNamaBadan.FLD_PARENT_ID]+" != '0'", "");

            listESPTPD = PstESPTPD.listJoin(0, 0, 
                    "viewUser."+PstAppUserWP.fieldNames[PstAppUserWP.FLD_USER_ID]+"='"+ noNpwpd +"'", "");

            badan_key.add("0");
            badan_val.add("-- Pilih --");

            if(listNamaBadan.size() != 0){
                for (int i = 0; i<listNamaBadan.size();i++){
                    listBadan = (NamaBadan) listNamaBadan.get(i);
                    badan_key.add(""+listBadan.getOID());
                    badan_val.add(""+listBadan.getNbNamaBadan());
                }
            }

            badanSelected = PstNamaBadan.list(0, 0, PstNamaBadan.fieldNames[PstNamaBadan.FLD_BADAN_ID]+"='"+oidBadanSel+"'", "");
            if(badanSelected.size() != 0){
                for (int i = 0; i<badanSelected.size();i++){
                    namaBadan = (NamaBadan) badanSelected.get(0);
                }
            }

            //get kabupaten
            if(!namaBadan.getNbKabupaten().equals("")){
                bdkab = PstKabupaten.list(0, 0, "`ID_KAB` = "+namaBadan.getNbKabupaten()+"", "");
                if(bdkab.size() != 0){
                    for (int i = 0; i<bdkab.size();i++){
                        kabupaten = (Kabupaten) bdkab.get(0);
                    }
                }
            }

            //get kecamatan 
            if(!namaBadan.getNbKecamatan().equals("") && !namaBadan.getNbKabupaten().equals("")){
                String wrKecamatan = "`"+PstKecamatan.fieldNames[PstKecamatan.FLD_ID_KECAMATAN]+"` = "+namaBadan.getNbKecamatan()+""
                        + " AND `"+PstKecamatan.fieldNames[PstKecamatan.FLD_ID_KABUPATEN]+"` = "+namaBadan.getNbKabupaten()+"";
                bdkec = PstKecamatan.list(0, 0, wrKecamatan, "");
                if(bdkec.size() != 0){
                    for (int i = 0; i<bdkec.size();i++){
                        kecamatan = (Kecamatan) bdkec.get(0);
                    }
                }
            }

            //get kelurahan
            if(!namaBadan.getNbKelurahan().equals("") && kecamatan.getOID() != 0){
                String wrKelurahan = ""+PstKelurahan.fieldNames[PstKelurahan.FLD_ID_KELURAHAN]+"="+namaBadan.getNbKelurahan()+""
                        + " AND "+PstKelurahan.fieldNames[PstKelurahan.FLD_ID_KECAMATAN]+"="+kecamatan.getOID()+"";
                bdkel = PstKelurahan.list(0, 0, wrKelurahan, "");
                if(bdkel.size() != 0){
                    for (int i = 0; i<bdkel.size();i++){
                        kelurahan = (Kelurahan) bdkel.get(0);
                    }
                }
            }


            //get tarif
            if(!namaBadan.getNbKDJenisUsaha().equals("")){
                String wrClauseGetTarif = PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_NOMOR]+"="+namaBadan.getNbKDJenisUsaha();
                Vector getTarif = PstSubjenisusaha.list(0, 0, wrClauseGetTarif, "");
                if(getTarif.size() != 0){
                    for (int i = 0; i<getTarif.size();i++){
                        entSubjenisusaha = (Subjenisusaha) getTarif.get(0);
                    }
                }
            }

            if(listESPTPD.size() != 0){
                esptpd = (ESPTPD) listESPTPD.get(0);
            }
        }

        boolean submitResponUpload=false;
        if(submitrespon.equals("ok")){
            submitResponUpload=true;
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
                        <h1 class="mt-4">Lapor Pajak</h1>
                        <br>
                        <div class="row">
                            <div class="col-xl-6">
                                <div class="card mb-4">
                                    <div class="card-header">
                                        <i class="fas fa-info mr-1"></i>
                                        INFORMASI BADAN
                                    </div>
                                    <form  class="form-horizontal" name="frm_info" id="frm_info" method="post" action="<%=approot%>/<%=folder%>/wp-namabadan.jsp" >
					<input type="hidden" name="command" value="<%= Command.SEARCH %>">
                                        <input type="hidden" name="id_badan" id="oid_badan" value="<%= oidBadanSel%>">
                                        <input type="hidden" name="jenispajak" value="<%= jenisPajak%>">
                                        <input type="hidden" name="wpjenis" value="<%= namaBadan.getNbKDJenisWP()%>">
                                        <input type="hidden" name="nonpwpd" value="<%= noNpwpd %>">
					<input type="hidden" name="approot" value="<%= approot %>">
                                        <div class="form-horizontal" id="informasi-badan">
                                            <div class="card-body">
                                                <div class="mb-12 row">
                                                    <div class="col-sm-3">
                                                        Cari
                                                    </div>
                                                    <div class="col-sm-8">
                                                        <input type="text" id="search" name="search" class="form-control form-control-sm" autocomplete="off" value="<%=noNpwpd%>" placeholder="Masukan NPWPD" onkeyup="ceknpwpd()">
                                                    </div>
                                                    <div class="col-sm-1">
                                                        <input type="button" value="Cari" class="btn btn-success btn-sm pull-right" onclick="javascript:cmdSearch()">
                                                     </div>
                                                    <div class="npwpd-dropdown" style="z-index: 1000;position: absolute;width: 67%;left: 22%;top: 17%;">
                                                        <ul id="dataAutoWp" style="list-style:none;">
                                                            
                                                        </ul>
                                                    </div>
                                                </div> 
                                                <div class="mb-12 row mt-4">
                                                    <div class="col-sm-3">
                                                        Pilih Badan
                                                    </div>
                                                    <div class="col-sm-8">
                                                        <%= ControlCombo.draw("list_badan",null, ""+oidBadanSel, badan_key, badan_val, "onchange='javascript:cmdBadanSel()'", "form-control form-control-sm") %>
                                                    </div>
                                                </div>  
                                            </div>
                                            <hr>
                                            <div class="card-body">
                                                <div class="mb-12 row">
                                                    <div class="col-sm-3">
                                                        No NPWPD
                                                    </div>
                                                    <div class="col-sm-8">
                                                        <input type="text" id="<%= FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_NPWPD] %>" name="<%= FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_NPWPD] %>" class="form-control form-control-sm" value="<%= namaBadan.getNbNPWPD() %>" readonly="readonly">
                                                    </div>
                                                </div> 
                                                <div class="mb-12 row mt-4">
                                                    <div class="col-sm-3">
                                                        Nama Wajib Pajak
                                                    </div>
                                                    <div class="col-sm-8">
                                                        <input type="text" id="<%= FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_NAMA] %>" name="<%= FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_NAMA] %>" class="form-control form-control-sm" value="<%= namaBadan.getNbNama()%>" readonly="readonly">
                                                    </div>
                                                </div>  
                                                <div class="mb-12 row mt-4">
                                                    <div class="col-sm-3">
                                                        Nama Badan
                                                    </div>
                                                    <div class="col-sm-8">
                                                        <input type="text" id="<%= FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_NAMA_BADAN] %>" name="<%= FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_NAMA_BADAN] %>" class="form-control form-control-sm" value="<%= namaBadan.getNbNamaBadan()%>" readonly="readonly">
                                                    </div>
                                                </div> 
                                                <div class="mb-12 row mt-4">
                                                    <div class="col-sm-3">
                                                        Alamat
                                                    </div>
                                                    <div class="col-sm-8">
                                                        <input type="text" id="<%= FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_ALAMAT] %>" name="<%= FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_ALAMAT] %>" class="form-control form-control-sm" value="<%= namaBadan.getNbAlamatUsaha()%>" readonly="readonly">
                                                    </div>
                                                </div> 
                                                <div class="mb-12 row mt-4">
                                                    <div class="col-sm-3">
                                                        Kelurahan
                                                    </div>
                                                    <div class="col-sm-8">
                                                        <input type="text" id="<%= FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_KELURAHAN] %>" name="<%= FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_KELURAHAN] %>" class="form-control form-control-sm"  value="<%= kelurahan.getNmKelurahan() %>" readonly="readonly">
                                                    </div>
                                                </div> 
                                                <div class="mb-12 row mt-4">
                                                    <div class="col-sm-3">
                                                        Kecamatan
                                                    </div>
                                                    <div class="col-sm-8">
                                                        <input type="text" id="<%= FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_KECAMATAN] %>" name="<%= FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_KECAMATAN] %>" class="form-control form-control-sm" value="<%= kecamatan.getNmKecamatan() %>" readonly="readonly">
                                                    </div>
                                                </div>
                                                <div class="mb-12 row mt-4">
                                                    <div class="col-sm-3">
                                                        Kabupaten
                                                    </div>
                                                    <div class="col-sm-8">
                                                        <input type="text" id="<%= FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_KABUPATEN] %>" name="<%= FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_KABUPATEN] %>" class="form-control form-control-sm" value="<%= kabupaten.getNmKabupaten() %>" readonly="readonly">
                                                    </div>
                                                </div>
                                            </div>
                                        </div>
                                    </form>
                                                
                                    <%if(AppSetting.TYPE_APP_BACKOFFICE!=AppSetting.APP_PHRH){%>
                                    <div class="widget">
                                        <div class="widget-header">
                                            <button type="button" class="btn btn-sm btn-default showhide" style="margin-left:5px;"><i class="icon icon-caret-down" style="margin-left:0px;"></i></button>
                                            <!--i class="icon icon-info-sign"></i-->
                                            <h3>INFORMASI PENTING</h3>
                                        </div>
                                        <div class="widget-content showhidecontent">
                                            <div class="form-horizontal">
                                                <div class="control-group">
                                                    <label class="control-label" for="<%= FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_KODE_JENIS_USAHA] %>">Pajak</label>
                                                    <div class="controls">
                                                        <input type="text" id="<%= FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_KODE_JENIS_USAHA] %>" name="<%= FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_KODE_JENIS_USAHA] %>" class="span1" readonly="readonly" value="<%= namaBadan.getNbKDJenisUsaha() %>"> &nbsp; 
                                                        <input type="text" id="<%= FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_JENIS_USAHA] %>" name="<%= FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_JENIS_USAHA] %>" class="span3" readonly="readonly" value="<%= namaBadan.getNbJenisUsaha()%>">
                                                    </div>
                                                </div> <!-- /control-group-pajak -->

                                                <div class="control-group">

                                                    <label class="control-label" for="<%= FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_KODE_JENIS_WP] %>">Rekening</label>
                                                    <div class="controls">
                                                        <input type="text" id="<%= FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_KODE_JENIS_WP] %>" name="<%= FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_KODE_JENIS_WP] %>" class="span1" readonly="readonly" value="<%= namaBadan.getNbKDJenisWP()%>"> &nbsp; 
                                                        <input type="text" id="<%= FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_SUBJENIS_WP] %>" name="<%= FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_SUBJENIS_WP] %>" class="span3" readonly="readonly" value="<%= namaBadan.getNamaJenisWP()%>">
                                                    </div>
                                                </div> <!-- /control-group-Rekening -->

                                                <div class="control-group">
                                                    <label class="control-label" for="<%= FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_KD_LOKASI] %>">Sub Rekening</label>
                                                    <div class="controls">
                                                        <input type="text" id="<%= FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_KD_LOKASI] %>" name="<%= FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_KD_LOKASI] %>" class="span1" readonly="readonly" value="<%= namaBadan.getNoSubRekening()%>"> &nbsp; 
                                                        <input type="text" id="<%= "sublokasi" %>" name="<%= "sublokasi" %>" class="span3" readonly="readonly" value="<%= namaBadan.getNbSubjenisWP()%>">
                                                    </div>
                                                </div> <!-- /control-group-Rekening -->
                                                <div class="control-group">
                                                    <label class="control-label">Lokasi</label>
                                                    <div class="controls">
                                                        <input type="text" id="xx" class="span1" readonly="readonly" value="<%=namaBadan.getKdLokasi()%>">&nbsp; 
                                                    </div>
                                                </div> <!-- /control-group-Rekening -->
                                            </div>
                                        </div> <!-- /widget-content -->
                                    </div> <!-- /widget -->
                                    <%}%>
                                </div>
                            </div>
                                
                            <div class="col-xl-6">
                                <div class="card mb-4">
                                    <div class="card-header">
                                        <i class="fas fa-chart-bar mr-1"></i>
                                        PELAPORAN PAJAK
                                    </div>
                                    <div class="card-body showhidecontent" id="pelaporanpajak">
                                        <form  class="form-horizontal" id="<%= FrmESPTPD.FRM_NAME_ESPTPD %>" name="<%= FrmESPTPD.FRM_NAME_ESPTPD %>"method="post">
                                            <div class="mb-12 row">
                                                <div class="col-sm-3">
                                                    Jenis Pajak
                                                </div>
                                                <div class="col-sm-8">
                                                    <%
                                                        Vector jenis_keys = new Vector(1,1);
                                                        Vector jenis_vals = new Vector(1,1);
                                                        jenis_keys.add("0");
                                                        jenis_vals.add("--- Pilih ---");
                                                        String wrClauseJnsPajak = " 1=1 ";
                                                        if(enablePhr.equals("1")){
                                                            wrClauseJnsPajak +=" AND "+PstJenisPajak.fieldNames[PstJenisPajak.FLD_OID_JENIS]+" NOT IN("+AppSetting.TYPE_REPORT_PHR+")";
                                                        }
                                                        if(!namaBadan.getNbKDJenisWP().equals("")){
                                                            wrClauseJnsPajak +=" AND "+PstJenisPajak.fieldNames[PstJenisPajak.FLD_OID_JENIS]+" = "+namaBadan.getNbKDJenisWP()+"";
                                                        }
                                                        Vector jenis = PstJenisPajak.list(0, 0, wrClauseJnsPajak, "");
                                                        for(int i=0; i<=jenis.size()-1 ;i++){
                                                            JenisPajak entJenisPajak = (JenisPajak) jenis.get(i);
                                                            jenis_keys.add(""+entJenisPajak.getOID());
                                                            jenis_vals.add(""+entJenisPajak.getNama());
                                                        }
                                                    %>
                                                    <%=ControlCombo.drawBootsratap("tp-pajak",null,String.valueOf(jenisPajak), jenis_keys, jenis_vals, "onchange='javascript:cmdJenisPajak()'", "form-control form-control-sm period") %>
                                                </div>
                                            </div> 

                                            <div class="mb-12 row">
                                                <div class="col-sm-3">
                                                    Type Laporan
                                                </div>
                                                <div class="col-sm-8">
                                                    <input type="hidden" id="cmdtypelaporan" name="cmdtypelaporan" value="<%= Command.SHOWTYPBAYAR%>">
                                                    <select id="tp-pembayaran"  name="<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_TYPE_LAPORAN] %>" class="form-control form-control-sm" onchange="showfrom()">
                                                    <option value="">--select--</option>
                                                    </select>
                                                </div>
                                            </div>

                                                <!--===============container iklan================-->
                                            <div id="container_iklan" style="display: none">
                                                <hr>
                                                    <!--================================from main==========================================-->
                                                    <!--<form name="<%=FrmReklameSkpdMain.FRM_NAME_REKLAME_SKPD_MAIN %>" id="<%=FrmReklameSkpdMain.FRM_NAME_REKLAME_SKPD_MAIN %>" method="post">-->
                                                    <input type="hidden" id="<%=FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_SKPD_MAIN_ID]%>" name="<%=FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_SKPD_MAIN_ID]%>" class="form-control form-control-sm" value="0" required="required">
                                                    <input type="hidden" id="<%=FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_KODE_SKPD]%>" name="<%=FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_KODE_SKPD]%>" class="form-control form-control-sm" value="0" required="required">
                                                    <input type="hidden" id="<%=FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_BADAN_ID]%>" name="<%=FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_BADAN_ID]%>" class="form-control form-control-sm" value="0" required="required">
                                                    <!--=====NO SPTPD====-->
                                                    <div class="mb-12 row">
                                                        <div class="col-sm-3">
                                                            No
                                                        </div>
                                                        <div class="col-sm-8">
                                                            <input type="text" id="<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_NO_SPTPD] %>" name="<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_NO_SPTPD] %>" class="form-control form-control-sm" required="required" disabled="true" placeholder="Otomatis">
                                                        </div>
                                                    </div> 

                                                    <!--=========JENIS PERMOHONAN========-->
                                                    <%
                                                        Vector penetapan_key = new Vector(1,1);
                                                        Vector penetapan_value = new Vector(1,1);
                                                        penetapan_value.add("--- pilih ---");
                                                        penetapan_key.add("");
                                                        Vector jnsPermohonan = PstReklamepermohonan.list(0, 0, "", "");
                                                        for (int i = 0; i < jnsPermohonan.size(); i++) {
                                                            Reklamepermohonan entReklamepermohonan = (Reklamepermohonan) jnsPermohonan.get(i);
                                                            penetapan_value.add(""+entReklamepermohonan.getJenis_permohonan());
                                                            penetapan_key.add(""+entReklamepermohonan.getOID());
                                                        }
                                                    %>
                                                    <div class="mb-12 row mt-4">
                                                        <div class="col-sm-3">
                                                            Jenis Permohonan
                                                        </div>
                                                        <div class="col-sm-8">
                                                            <%= ControlCombo.drawBootsratap(FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_JENIS_PERMOHONAN], null,"", penetapan_key, penetapan_value, "onchange='jsnPermohonan()' required='required'", "form-control form-control-sm period") %>
                                                        </div>
                                                    </div> 

                                                        <!--container Perpanjangan-->
                                                    <div id="ConPerpanjang" style="display: none;">
                                                        <!--=========Find kode skpd=======-->
                                                        <div class="mb-12 row mt-4">
                                                            <div class="col-sm-3">
                                                                Cari Kode SKPD
                                                            </div>
                                                            <div class="col-sm-6">
                                                                <input value="" type="text" id="frmKodeSkpd" name="frmKodeSkpd" class="form-control form-control-sm" required="required">
                                                            </div>
                                                            <div class="col-sm-2">
                                                                <input type="button" value="Cari Kode" class="btn btn-success pull-right btn-sm" id="btnFindKdSkpd">
                                                            </div>
                                                        </div> 

                                                        <!--=========end isi reklame=======-->
                                                        <input type="hidden" id="oidMMain" name="oidMMain">
                                                        <input type="hidden" id="kdSkpd">
                                                        <input type="hidden" name="NStrategis" id="NStrategis">
                                                        <div id="formPerpanjang"></div>
                                                        <div id="tbResultFindKode"></div>
                                                        <div id="btnPerpanjang" style="display: none;">
                                                            <% if(userSession.checkPrivG1G2ObjCommand(AppObjInfo.G1_I_TAKSU,AppObjInfo.G2_PAJAK,AppObjInfo.OBJ_PELAPORANPAJAK, AppObjInfo.COMMAND_SUBMIT)){ %>
                                                            <input type="button" value="Save" class="btn btn-success pull-right" id="btnPerpanjangDetail">
                                                            <%}%>
                                                        </div>
                                                    </div>

                                                    <div id="ConTurun" style="display: none;"><!--container Turun For reklame-->
                                                        <!--=========Find kode skpd=======-->
                                                        <div class="mb-12 row mt-4">
                                                            <div class="col-sm-3">
                                                                Cari Kode SKPD
                                                            </div>
                                                            <div class="col-sm-6">
                                                                <input value="0" type="text" id="frmKodeSkpdToTurun" name="frmKodeSkpdToTurun" class="form-control form-control-sm" required="required">
                                                            </div>
                                                            <div class="col-sm-3">
                                                                <input type="button" value="Cari Kode" class="btn btn-success pull-right btn-sm" id="btnFindKdSkpdToTurun">
                                                            </div>
                                                        </div>
                                                        <hr>
                                                        <!--=========end isi reklame=======-->
                                                        <input type="hidden" id="oidMMainTurun" name="oidMMainTurun">
                                                        <input type="hidden" id="kdSkpdTurun">
                                                        <input type="hidden" name="NStrategisTurun" id="NStrategisTurun">
                                                        <div id="formTurun" style="width: 100%;">

                                                        </div>
                                                    </div><!--end container Turun For reklame-->

                                                    
                                                    <div id="ConBaru" style="display: none;"><!--container jenis permohonan baru-->
                                                        <!--=========isi reklame=======-->
                                                        <%
                                                            Vector katRek_key = new Vector(1,1);
                                                            Vector katrek_val = new Vector(1,1);
                                                            katRek_key.add("");
                                                            katrek_val.add("--- pilih ---");
                                                            Vector getKatReklame = PstReklameKategori.list(0, 0, "", "");
                                                            for (int i = 0; i <getKatReklame.size(); i++) {
                                                                ReklameKategori entKategori = (ReklameKategori) getKatReklame.get(i);  
                                                                katRek_key.add(""+entKategori.getOID());
                                                                katrek_val.add(""+entKategori.getNama());
                                                            }
                                                        %>
                                                        <hr>
                                                        <div class="mb-12 row mt-4">
                                                            <div class="col-sm-3">
                                                                Kategori Reklame
                                                            </div>
                                                            <div class="col-sm-8">
                                                                <%= ControlCombo.drawBootsratap(FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_ID_KATEGORI], null,"", katRek_key, katrek_val, "required='required'", "form-control form-control-sm "+FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_ID_KATEGORI]+"") %>
                                                            </div>
                                                        </div> 
                                                        <!--=========Nama Pemohon reklame=======-->
                                                        <div class="mb-12 row mt-2">
                                                            <div class="col-sm-3">
                                                                Nama Pemohon
                                                            </div>
                                                            <div class="col-sm-8">
                                                                <input type="text" id="<%=FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_NAMA_PEMOHON]%>" name="<%=FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_NAMA_PEMOHON]%>" class="form-control form-control-sm" required="required">
                                                            </div>
                                                        </div> 
                                                        <!--=========Nama Pemohon reklame=======-->
                                                        <div class="mb-12 row mt-4">
                                                            <div class="col-sm-3">
                                                                Alamat Pemohon
                                                            </div>
                                                            <div class="col-sm-8">
                                                                <input type="text" id="<%=FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_ALAMAT_PEMOHON]%>" name="<%=FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_ALAMAT_PEMOHON]%>" class="form-control form-control-sm" required="required">
                                                            </div>
                                                        </div> 
                                                        <!--=========isi reklame=======-->
                                                        <div class="mb-12 row mt-4">
                                                            <div class="col-sm-3">
                                                                Isi Reklame
                                                            </div>
                                                            <div class="col-sm-8">
                                                                <input type="text" id="<%=FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_REKLAME_ISI]%>" name="<%=FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_REKLAME_ISI]%>" class="form-control form-control-sm" required="required">
                                                            </div>
                                                        </div> 
                                                        <!--=======lokasi iklan========-->
<!--                                                        <div class="mb-12 row mt-4">
                                                            <div class="col-sm-3">
                                                                Lokasi
                                                            </div>
                                                            <div class="col-sm-8">
                                                                <input type="text" id="<%=FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_LOKASI]%>" name="<%=FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_LOKASI]%>" class="form-control form-control-sm" required="required">
                                                            </div>
                                                        </div> -->
                                                        <!--=========kecamatan========-->
                                                        <%
                                                            Vector kec_key = new Vector(1,1);
                                                            Vector kec_value = new Vector(1,1);
                                                            penetapan_key.add("");
                                                            penetapan_value.add("--- pilih ---");
                                                            String wrKecamatan = "ID_KAB = 1";
                                                            Vector getKecamatan = PstKecamatan.list(0, 0, wrKecamatan, PstKecamatan.fieldNames[PstKecamatan.FLD_NM_KECAMATAN]+" ASC");
                                                            for (int i = 0; i <=getKecamatan.size()-1; i++) {
                                                                Kecamatan entKecamatan = (Kecamatan) getKecamatan.get(i);  
                                                                kec_key.add(""+entKecamatan.getOID());
                                                                kec_value.add(""+entKecamatan.getNmKecamatan());
                                                            }
                                                        %>
<!--                                                        <div class="mb-12 row mt-4">
                                                            <div class="col-sm-3">
                                                                Kecamatan
                                                            </div>
                                                            <div class="col-sm-8">
                                                                <%= ControlCombo.drawBootsratap(FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_KEC_ID], null,"", kec_key, kec_value, "required='required'", "form-control form-control-sm period") %>
                                                            </div>
                                                        </div> -->

                                                        <%
                                                            Vector kel_key = new Vector(1,1);
                                                            Vector kel_value = new Vector(1,1);
                                                            kel_key.add("");
                                                            kel_value.add("--- pilih ---");
                                                        %>
<!--                                                        <div class="mb-12 row mt-2">
                                                            <div class="col-sm-3">
                                                                Kelurahan/Desa
                                                            </div>
                                                            <div class="col-sm-8">
                                                                <%= ControlCombo.drawBootsratap(FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_KEL_ID], null,"",kel_key, kel_value, "required='required'", "form-control form-control-sm period") %>
                                                            </div>
                                                        </div> -->

                                                        <!--=========Kelas Jalan========-->
                                                        <%
                                                            Vector kls_jalan_key = new Vector(1,1);
                                                            Vector kls_jalan_value = new Vector(1,1);
                                                            kls_jalan_key.add("");
                                                            kls_jalan_value.add("--- pilih ---");
                                                            kls_jalan_key.add("1");
                                                            kls_jalan_value.add("Kelas Utama");
                                                        %>
                                                        <!--<div class="control-group">
                                                            <label class="control-label" for="<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_NO_SPTPD] %>">Kelas Jalan</font></label>
                                                            <div class="controls">
                                                                <% //ControlCombo.drawBootsratap(FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_TAHUN_PAJAK], null,"", kls_jalan_key, kls_jalan_value, "required='required'", "form-control form-control-sm period") %>
                                                            </div>
                                                        </div>-->
                                                        <!--=========end Kelas Jalan========-->
                                                        <!--=========Nilai Strategis========-->
                                                        <%
                                                            Vector nStrategis_key = new Vector(1,1);
                                                            Vector nStrategis_value = new Vector(1,1);
                                                            nStrategis_key.add("");
                                                            nStrategis_value.add("--- pilih ---");
                                                            for (int i = 0; i <=1; i++) {
                                                                nStrategis_key.add(""+PstReklameSkpdMain.nStrategiskey[i]);   
                                                                nStrategis_value.add(""+PstReklameSkpdMain.nStrategisVal[i]);
                                                            }
                                                        %>
                                                        <div class="mb-12 row mt-4">
                                                            <div class="col-sm-3">
                                                                Nilai Strategis
                                                            </div>
                                                            <div class="col-sm-8">
                                                                <%= ControlCombo.drawBootsratap(FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_NILAI_STRATEGIS], null,"", nStrategis_key, nStrategis_value, "required='required'", "form-control form-control-sm period") %>
                                                            </div>
                                                        </div> 

                                                        <!--===========durasi=========-->
                                                        <%
                                                            Vector periode_key = new Vector(1,1);
                                                            Vector periode_value = new Vector(1,1);
                                                            periode_key.add("0");
                                                            periode_value.add("--- pilih ---");
                                                            Vector getPeriod = PstRekPeriode.list(0, 0, "", "");
                                                            for (int i = 0; i <=getPeriod.size()-1; i++) {
                                                                RekPeriode entRekPeriode = (RekPeriode) getPeriod.get(i);  
                                                                periode_key.add(""+entRekPeriode.getOID());
                                                                periode_value.add(""+entRekPeriode.getName_rek_periode());
                                                            }
                                                        %>
                                                        <div class="mb-12 row mt-2">
                                                            <div class="col-sm-3">
                                                                Durasi
                                                            </div>
                                                            <div class="col-sm-4">
                                                                <input value="0" onkeyup="cout_tlg_ijin()" type="text" id="<%= FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_DURASI] %>" name="<%= FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_DURASI] %>" class="form-control form-control-sm" required="required">
                                                            </div>
                                                            <div class="col-sm-4">
                                                                <%= ControlCombo.drawBootsratap(FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_REK_PERIODE_ID], null,"", periode_key, periode_value, "onchange='cout_tlg_ijin()' id='"+FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_REK_PERIODE_ID]+"' required='required'", "form-control form-control-sm period") %>
                                                            </div>
                                                        </div> 

                                                        <!--========masa berlaku ijin untuk main=======-->
                                                        <div class="mb-12 row mt-2">
                                                            <div class="col-sm-3">
                                                                Massa Pajak
                                                            </div>
                                                            <div class="col-sm-4">
                                                                <input type="date" id="<%= FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_TANGGAL_MULAI_IJIN] %>" name="<%= FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_TANGGAL_MULAI_IJIN] %>" class="form-control form-control-sm" required="required">
                                                            </div>
                                                            <small>s/d</small>
                                                            <div class="col-sm-4">
                                                                <input type="date" id="<%= FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_TANGGAL_SELESAI_IJIN] %>" name="<%= FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_TANGGAL_SELESAI_IJIN] %>" class="form-control form-control-sm" required="required" readonly="readonly">
                                                            </div>
                                                        </div> 

                                                        <!--========Pasang dudluan sebelum melapor=======-->
                                                        <div class="mb-12 row mt-4">
                                                            <div class="col-sm-3">
                                                                Tanggal Proses
                                                            </div>
<!--                                                            <div class="col-sm-1">
                                                                <input type="checkbox" id="useTglPasang" name="useTglPasang" class="form-control form-control-sm" >
                                                            </div>-->
                                                            <div class="col-sm-8">
                                                                <input type="date" id="<%= FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_TGL_PASANG_REK] %>" name="<%= FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_TGL_PASANG_REK] %>" class="form-control form-control-sm" required="required">
                                                            </div>
                                                        </div> 
                                                            
                                                        <!--=========isi reklame=======-->
                                                        <div class="mb-12 row mt-4">
                                                            <div class="col-sm-3">
                                                                No.Wajip Pajak
                                                            </div>
                                                            <div class="col-sm-8">
                                                                <input type="text" id="<%=FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_NOMER_PAJAK]%>" name="<%=FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_NOMER_PAJAK]%>" class="form-control form-control-sm" required="required">
                                                            </div>
                                                        </div> 
                                                            
                                                        <!--=========isi reklame=======-->
                                                        <div class="mb-12 row mt-4">
                                                            <div class="col-sm-3">
                                                                Nomer Register
                                                            </div>
                                                            <div class="col-sm-8">
                                                                <input type="text" id="<%=FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_NOMER_REGISTER]%>" name="<%=FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_NOMER_REGISTER]%>" class="form-control form-control-sm" required="required">
                                                            </div>
                                                        </div> 

                                                        <!--button save  //main-->
                                                        <div class="mb-12 row mt-4">
                                                            <div class="col-sm-9">
                                                            </div>
                                                            <div class="col-sm-2">
                                                                <% if(userSession.checkPrivG1G2ObjCommand(AppObjInfo.G1_I_TAKSU,AppObjInfo.G2_PAJAK,AppObjInfo.OBJ_PELAPORANPAJAK, AppObjInfo.COMMAND_SUBMIT)){ %>
                                                                <input type="hidden" class="skpdReklameNew" id="skpdReklameNew">
                                                                <input type="button" value="Tambah Reklame" class="btn btn-success pull-right btn-sm" id="btnSimpanMainIklan">
                                                                <%}%>
                                                            </div>
                                                        </div> 
                                                    <hr>
                                                    <!--================================end from main==========================================-->

                                                    <!--================================from Detail==============================================-->
                                                    <!--<form>-->
                                                    <div id="formMasterDetail">
                                                        <input type="hidden" name="<%=FrmReklameSkpdDetail.fieldNames[FrmReklameSkpdDetail.FRM_FIELD_SKPD_MAIN_ID] %>" id="<%=FrmReklameSkpdDetail.fieldNames[FrmReklameSkpdDetail.FRM_FIELD_SKPD_MAIN_ID]%>_id" value="0"/>
                                                        <!--===========jenis Iklan=========-->
                                                        <%
                                                            Vector jsn_iklan_key = new Vector(1,1);
                                                            Vector jsn_iklan_value = new Vector(1,1);
                                                            jsn_iklan_key.add("");
                                                            jsn_iklan_value.add("--- pilih ---");
                                                            Vector getJnsIkaln = PstRekJenis.list(0, 0, "", "");
                                                            for (int i = 0; i <=getJnsIkaln.size()-1; i++) {
                                                                RekJenis entRekJenis = (RekJenis) getJnsIkaln.get(i);  
                                                                jsn_iklan_key.add(""+entRekJenis.getOID());
                                                                jsn_iklan_value.add(""+entRekJenis.getNama_rek_jenis());
                                                            }
                                                        %>
                                                        <div class="mb-12 row mt-4">
                                                            <div class="col-sm-3">
                                                                Jenis Reklame
                                                            </div>
                                                            <div class="col-sm-8">
                                                                <input type="hidden" id="pajakIklan" value="0"/>
                                                                <%= ControlCombo.drawBootsratap(FrmReklameSkpdDetail.fieldNames[FrmReklameSkpdDetail.FRM_FIELD_REK_JENIS_ID], null,"", jsn_iklan_key, jsn_iklan_value, "onchange='getTarifIklan()'id='"+FrmReklameSkpdDetail.fieldNames[FrmReklameSkpdDetail.FRM_FIELD_REK_JENIS_ID]+"'onc required='required' ", "form-control form-control-sm period") %>
                                                            </div>
                                                        </div>

                                                        <!--=========Panjang Reklame=======-->
                                                        <div class="mb-12 row">
                                                            <div class="col-sm-3" style="font-size: 13px">
                                                                Panjang Reklame(m2)
                                                            </div>
                                                            <div class="col-sm-8">
                                                                <input type="text" id="<%= FrmReklameSkpdDetail.fieldNames[FrmReklameSkpdDetail.FRM_FIELD_PANJANG] %>" name="<%= FrmReklameSkpdDetail.fieldNames[FrmReklameSkpdDetail.FRM_FIELD_PANJANG] %>" class="form-control form-control-sm" required="required" autocomplete="off">
                                                            </div>
                                                        </div> 

                                                        <!--=========lebar Reklame=======-->
                                                        <div class="mb-12 row mt-4">
                                                            <div class="col-sm-3" style="font-size: 13px">
                                                                Lebar Reklame(m2)
                                                            </div>
                                                            <div class="col-sm-8">
                                                                <input type="text" id="<%= FrmReklameSkpdDetail.fieldNames[FrmReklameSkpdDetail.FRM_FIELD_LEBAR]  %>" name="<%= FrmReklameSkpdDetail.fieldNames[FrmReklameSkpdDetail.FRM_FIELD_LEBAR]  %>" class="form-control form-control-sm" required="required" autocomplete="off">
                                                            </div>
                                                        </div> 

                                                        <!--=========Sisi Reklame=======-->
                                                        <div class="mb-12 row mt-4">
                                                            <div class="col-sm-3" style="font-size: 13px">
                                                                Sisi Reklame
                                                            </div>
                                                            <div class="col-sm-8">
                                                                <input type="text" id="<%= FrmReklameSkpdDetail.fieldNames[FrmReklameSkpdDetail.FRM_FIELD_SISI] %>" name="<%= FrmReklameSkpdDetail.fieldNames[FrmReklameSkpdDetail.FRM_FIELD_SISI] %>" class="form-control form-control-sm" required="required" autocomplete="off">
                                                            </div>
                                                        </div> 

                                                        <!--=========Jumlah Reklame=======-->
                                                        <div class="mb-12 row mt-4">
                                                            <div class="col-sm-3" style="font-size: 13px">
                                                                Jumlah Reklame
                                                            </div>
                                                            <div class="col-sm-8">
                                                                <input type="text" id="<%= FrmReklameSkpdDetail.fieldNames[FrmReklameSkpdDetail.FRM_FIELD_JUMLAH] %>" name="<%= FrmReklameSkpdDetail.fieldNames[FrmReklameSkpdDetail.FRM_FIELD_JUMLAH] %>" class="form-control form-control-sm" required="required" autocomplete="off">
                                                            </div>
                                                        </div> 

                                                        <!--=========Tarif Reklame=======-->
                                                        <div class="mb-12 row mt-4" style="display: none">
                                                            <div class="col-sm-3" style="font-size: 13px">
                                                                Tarif Reklame(%)
                                                            </div>
                                                            <div class="col-sm-8">
                                                            <input type="text" id="<%=FrmReklameSkpdDetail.fieldNames[FrmReklameSkpdDetail.FRM_FIELD_TARIF] %>" name="<%=FrmReklameSkpdDetail.fieldNames[FrmReklameSkpdDetail.FRM_FIELD_TARIF] %>" class="form-control form-control-sm" required="required" readonly="readonly">
                                                            </div>
                                                        </div>

                                                        <!--=========Nilai Pajak Reklame=======-->
                                                        <div class="mb-12 row mt-4">
                                                            <div class="col-sm-3">
                                                                Nilai Pajak Reklame
                                                            </div>
                                                            <div class="col-sm-8">
                                                                <input type="hidden" value="0" id="<%=FrmReklameSkpdDetail.fieldNames[FrmReklameSkpdDetail.FRM_FIELD_NILAI_PAJAK]%>" name="<%=FrmReklameSkpdDetail.fieldNames[FrmReklameSkpdDetail.FRM_FIELD_NILAI_PAJAK]%>" class="form-control form-control-sm" required="required" readonly="readonly">
                                                                <input type="text" value="0" id="<%=FrmReklameSkpdDetail.fieldNames[FrmReklameSkpdDetail.FRM_FIELD_NILAI_PAJAK]%>_VIEW" name="<%=FrmReklameSkpdDetail.fieldNames[FrmReklameSkpdDetail.FRM_FIELD_NILAI_PAJAK]%>_VIEW" class="form-control form-control-sm" required="required" readonly="readonly">
                                                            </div>
                                                        </div> 

                                                        <!--=========Total Bayar=======-->
                                                        <div class="mb-12 row mt-4">
                                                            <div class="col-sm-3">
                                                                Total Bayar
                                                            </div>
                                                            <div class="col-sm-8">
                                                                <input type="hidden" value="0" id="<%=FrmReklameSkpdDetail.fieldNames[FrmReklameSkpdDetail.FRM_FIELD_TOTAL]%>" name="<%=FrmReklameSkpdDetail.fieldNames[FrmReklameSkpdDetail.FRM_FIELD_TOTAL]%>" class="form-control form-control-sm" required="required" readonly="readonly">
                                                                <input type="text" value="0" id="<%=FrmReklameSkpdDetail.fieldNames[FrmReklameSkpdDetail.FRM_FIELD_TOTAL]%>_VIEW" name="<%=FrmReklameSkpdDetail.fieldNames[FrmReklameSkpdDetail.FRM_FIELD_TOTAL]%>_VIEW" class="form-control form-control-sm" required="required" readonly="readonly">
                                                            </div>
                                                        </div> 
                                                            
                                                        <div class="mb-12 row mt-4">
                                                            <div class="col-sm-3">
                                                                Lokasi Reklame
                                                            </div>
                                                            <div class="col-sm-8">
                                                                <input type="text" value="" id="<%=FrmReklameSkpdDetail.fieldNames[FrmReklameSkpdDetail.FRM_FIELD_LOKASI_PEMASANGAN_DETAIL]%>" name="<%=FrmReklameSkpdDetail.fieldNames[FrmReklameSkpdDetail.FRM_FIELD_LOKASI_PEMASANGAN_DETAIL]%>" class="form-control form-control-sm" required="required">
                                                            </div>
                                                        </div> 
                                                            
                                                        <div class="mb-12 row mt-4">
                                                            <div class="col-sm-3">
                                                                Kecamatan
                                                            </div>
                                                            <div class="col-sm-8">
                                                                <%= ControlCombo.drawBootsratap(FrmReklameSkpdDetail.fieldNames[FrmReklameSkpdDetail.FRM_FIELD_ID_KEC_DETAIL], null,"", kec_key, kec_value, "required='required'", "form-control form-control-sm period") %>
                                                            </div>
                                                        </div> 
                                                            
                                                        <div class="mb-12 row mt-1">
                                                            <div class="col-sm-3">
                                                                Kelurahan/Desa
                                                            </div>
                                                            <div class="col-sm-8">
                                                                <%= ControlCombo.drawBootsratap(FrmReklameSkpdDetail.fieldNames[FrmReklameSkpdDetail.FRM_FIELD_ID_KEL_DETAIL], null,"",kel_key, kel_value, "required='required'", "form-control form-control-sm period") %>
                                                            </div>
                                                        </div> 
                                                         

                                                        <!--button save  //detail-->
                                                        <div class="mb-12 row mt-4">
                                                            <div class="col-sm-9">
                                                            </div>
                                                            <div class="col-sm-2">
                                                                <% if(userSession.checkPrivG1G2ObjCommand(AppObjInfo.G1_I_TAKSU,AppObjInfo.G2_PAJAK,AppObjInfo.OBJ_PELAPORANPAJAK, AppObjInfo.COMMAND_SUBMIT)){ %>
                                                                <input type="button" value="Tambah Reklame" class="btn btn-success btn-sm" id="btnSimpanDetail">
                                                                <%}%>
                                                            </div>
                                                        </div> 
                                                        <!-- endbutton save  //detail-->
                                                    </div>

                                                    <div id="tableDetail" style="display: none;">
                                                        <table border="1" width="100%">
                                                            <tr>
                                                                <td><center>Rincian</center></td>
                                                                <td><center>Jumlah(Rp)</center></td>
                                                                <td style="display: none"><center>Action</center></td>
                                                            </tr>
                                                            <tr>
                                                                <td>
                                                                    <center><table>
                                                                        <tr>
                                                                            <td style="float: left">s</td>
                                                                            <td>s</td>
                                                                        </tr>
                                                                    </table></center>
                                                                </td>
                                                                <td></td>
                                                                <td><center><button class="btn btn-danger" value="">Delete</button></center></td>
                                                            </tr>

                                                            <tr>
                                                                <td><center>Jumlah</center></td>
                                                                <td></td>
                                                                <td></td>
                                                            </tr>
                                                        </table>
                                                    </div>
                                                    <!--</form>-->
                                                    <!--================================end from Detail==========================================-->

                                                    <hr>
                                                    <!--=========================from JBB======================-->
                                                    <div class="mb-12 row mt-4">
                                                        <div class="col-sm-3">
                                                            Biaya JBB (25%)
                                                        </div>
                                                        <div class="col-sm-8">
                                                            <input type="hidden" value="0"  id="<%= FrmReklame_jbb.fieldNames[FrmReklame_jbb.FRM_FIELD_JBB_SETOR]  %>" name="<%= FrmReklame_jbb.fieldNames[FrmReklame_jbb.FRM_FIELD_JBB_SETOR]  %>" class="form-control form-control-sm" required="required" readonly="readonly">
                                                            <input type="text" value="0"  id="<%= FrmReklame_jbb.fieldNames[FrmReklame_jbb.FRM_FIELD_JBB_SETOR]%>_VIEW" name="<%= FrmReklame_jbb.fieldNames[FrmReklame_jbb.FRM_FIELD_JBB_SETOR] %>_VIEW" class="form-control form-control-sm" required="required" readonly="readonly">
                                                        </div>
                                                    </div> 
                                                    <!--button save  //jbb-->
                                                    <div class="mb-12 row mt-4">
                                                            <div class="col-sm-8"></div>
                                                            <% if(userSession.checkPrivG1G2ObjCommand(AppObjInfo.G1_I_TAKSU,AppObjInfo.G2_PAJAK,AppObjInfo.OBJ_PELAPORANPAJAK, AppObjInfo.COMMAND_SUBMIT)){ %>
                                                            <div class="col-sm-2">
                                                                <input type="button" value="Batal" style="margin-left: 20px;"  class="btn btn-danger pull-right delSimpanMain" id="delSimpanMain">
                                                            </div>
                                                            <div class="col-sm-2">
                                                                <input type="button" value="Save" class="btn btn-success pull-right" id="btnSimpanJbb">
                                                            </div>
                                                            <%}%>
                                                        </div>
                                                    <div class="controls-group" style="margin-right: 10px;margin-bottom: 10%;">
                                                        <div class="controls">

                                                        </div>
                                                    </div>
                                                        <!-- end button save  //main-->
                                                    <!--=====================end from JBB======================-->
                                                </div><!--container jenis permohonan baru-->
                                            </div>
                                            <!--================ form kspdkb =================-->
                                            <div id="containerIklanKurangBayar" style="display: none">
                                                <hr>
                                                <div class="mb-12 row mt-4">
                                                    <div class="col-sm-3">
                                                        Cari Kode SKPD
                                                    </div>
                                                    <div class="col-sm-6">
                                                        <input value="0" type="text" id="frmKodeSkpdKb" name="frmKodeSkpdKb" class="form-control form-control-sm" required="required">
                                                    </div>
                                                    <div class="col-sm-2"> 
                                                        <input type="button" value="Cari Kode" class="btn btn-success pull-right" id="btnFindKdSkpdKb">
                                                    </div>
                                                </div>
                                                <input type="hidden" id="oidMMainSkpdkb" name="oidMMainTurun">
                                                <input type="hidden" id="kdSkpdkb">
                                                <input type="hidden" name="NStrategisTurun" id="NStrategisSkpdkb">
                                            </div>
                                            <hr>
                                            <div id="detaikSkpdkbReklame" style="display: none">
                                                <div style="margin-left: 60px">
                                                     <div>Lamanya :  1 Hari</div>
                                                     <div>TMT     :  2020-04-04 Sampai 2020-04-05</div>
                                                     <div>Lokasi  :  Jl.imambonjol</div>
                                                     <div>Bunyi   :  kubik itu datar</div>
                                                     <div>Status   :  -</div>
                                                </div>
                                                <br>
                                                <div>
                                                    <div>Tagihan Dengan Tarif Sebelumnya</div>
                                                    <div>
                                                        <table width="100%" border="1">
                                                           <tbody>
                                                            <tr>
                                                               <td><center>No</center></td>
                                                               <td width="70%"><center>Rincian</center></td>
                                                               <td><center>Jumlah</center></td>
                                                            </tr>
                                                            <tr>
                                                               <td><center>1</center></td>
                                                               <td width="70%">2 x 1m x 1 x 1 x 13,562</td>
                                                               <td><center>27,124</center></td>
                                                            </tr>
                                                            <tr>         
                                                                <td colspan="2"><center>Jumlah</center></td>         
                                                                <td><center>27,124</center></td>        
                                                            </tr>
                                                            </tbody>
                                                        </table>
                                                    </div>
                                                </div>
                                                <br>
                                                <div>
                                                    <div>Tagihan Dengan Tarif Sekarang</div>
                                                    <div>
                                                        <table width="100%" border="1">
                                                           <tbody>
                                                            <tr>
                                                               <td><center>No</center></td>
                                                               <td width="70%"><center>Rincian</center></td>
                                                               <td><center>Jumlah</center></td>
                                                            </tr>
                                                            <tr>
                                                               <td><center>1</center></td>
                                                               <td width="70%">2 x 1m x 1 x 1 x 13,562</td>
                                                               <td><center>27,124</center></td>
                                                            </tr>
                                                            <tr>         
                                                                <td colspan="2"><center>Jumlah</center></td>         
                                                                <td><center>27,124</center></td>        
                                                            </tr>
                                                            </tbody>
                                                        </table>
                                                    </div>
                                                </div>
                                                <div>

                                                </div>
                                            </div>
                                            <!--================ form kspdkb =================-->
                                            <!--===============end container iklan================-->


                                            <div id="con_except_iklan" style="display: none">
                                                <div id="form-pelaporan" style="display: none">
                                                    <input type="hidden" name="REQUEST_FRM_EMAIL" id="REQUEST_FRM_EMAIL" value="true">
                                                    <input type="hidden" name="FRM_DIFF_IN" id="FRM_DIFF_IN" value="0">
                                                    <input type="hidden" name="ID_TGH_ANGSUR_PARENT" id="ID_TGH_ANGSUR_PARENT">
                                                    <input type="hidden" name="FRM_EMAIL" value="<%= namaBadan.getNemail() %>">
                                                    <input type="hidden" id ="<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_NPWPD] %>" name="<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_NPWPD] %>" value="<%= namaBadan.getNbNPWPD() %>">
                                                    <input type="hidden" name="command" value="<%= Command.SAVE %>">
                                                    <input type="hidden" name="<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_NIP_REKAM] %>" value="<%= oidBadanSel %>">
                                                    <input type="hidden" id ="<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_ID_NAMA_BADAN] %>" name="<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_ID_NAMA_BADAN] %>" value="<%= oidBadanSel %>">
                                                    <input type="hidden" name="<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_NIP_UBAH] %>" value="<%= namaBadan.getNbNip() %>">
                                                    <input type="hidden" name="<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_ID_REKAM] %>" value="<%= namaBadan.getNbUserId() %>">
                                                    <input type="hidden" name="<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_ID_UBAH] %>" value="<%= namaBadan.getNbUserId() %>">   
                                                    <input type="hidden" name="<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_KODE_PAJAK] %>" value="<%= namaBadan.getNbJenisUsaha()%>">
                                                    <input type="hidden" name="<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_NO_REKENING] %>" value="<%= namaBadan.getNbKDJenisWP()%>">
                                                    <input type="hidden" name="<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_NO_SUBREKENING] %>" value="<%= namaBadan.getNoSubRekening()%>">
                                                    <input type="hidden" name="<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_KODE_LOKASI] %>" id="<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_KODE_LOKASI] %>" value="<%=namaBadan.getKdLokasi()%>">
                                                    <input type="hidden" name="approot" value="<%= approot %>">
                                                    <!--type abt-->
                                                    <div class="mb-12 row mt-4 abtKode">
                                                        <div class="col-sm-3">
                                                            Kode Abt<font id="jenisketetapans"></font>
                                                        </div>
                                                        <div class="col-sm-8">
                                                            <%
                                                            Vector kdabt_key = new Vector(1,1);
                                                            Vector kdabt_val = new Vector(1,1);
                                                            Vector getAbtKode = PstAbtkode.list(0, 0, "", ""+PstAbtkode.fieldNames[PstAbtkode.FLD_ABT_KODE]+" DESC");
                                                            for(int i=0;i<=getAbtKode.size()-1;i++){
                                                               Abtkode entAbtkode = (Abtkode) getAbtKode.get(i);
                                                               kdabt_key.add(""+entAbtkode.getOID());
                                                               kdabt_val.add(""+entAbtkode.getAbt_kode());
                                                            }
                                                        %>
                                                        <%= ControlCombo.drawBootsratap(FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_OID_ABT_KODE], null, "", kdabt_key, kdabt_val, "required='required'", "form-control form-control-sm period") %>
                                                        </div>
                                                    </div><!--end type abt-->

                                                    <div class="mb-12 row mt-4">
                                                        <div class="col-sm-3">
                                                            No<font id="jenisketetapans"></font>
                                                        </div>
                                                        <div class="col-sm-8">
                                                            <input type="text" id="<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_NO_SPTPD] %>" name="<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_NO_SPTPD] %>" class="form-control form-control-sm" required="required" disabled="true" placeholder="Otomatis">
                                                        </div>
                                                    </div> 

                                                        <div class="mb-12 row mt-4" id="divtotalpiutang">
                                                        <div class="col-sm-3">
                                                            Total Piutang
                                                        </div>
                                                        <div class="col-sm-8 input-group mb-3">
                                                            <input type="text" id="<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_TOTAL_PIUTANG] %>" name="<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_TOTAL_PIUTANG] %>" class="form-control form-control-sm" required="required" disabled="true" placeholder="Otomatis">
                                                            <button class="btn btn btn-warning btn-sm" type="button" id='btndetailsearch'><i class="fas fa-search"></i></button>
                                                        </div>
                                                    </div> 

                                                    <%
                                                        Calendar cal = Calendar.getInstance();
                                                        cal.setTime(new Date());
                                                        int month = cal.get(Calendar.MONTH);
                                                        String monthDisplay = "";
                                                        int currentYear =  cal.get(Calendar.YEAR);//Calendar.getInstance().get(Calendar.YEAR);
                                                        int nowYear = currentYear;
                                                        int nowMonth = month+1;
                                                        int nowDate = cal.get(Calendar.DATE);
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
                                                    %>
                                                    <div class="mb-12 row mt-4">
                                                        <div class="col-sm-3">
                                                            Tahun
                                                        </div>
                                                        <div class="col-sm-8">
                                                            <%
                                                                int displayYear = 0;
                                                                if(month==1){
                                                                    displayYear = currentYear-1;
                                                                }else{
                                                                    displayYear = currentYear;
                                                                }
                                                                Vector years_key = new Vector(1,1);
                                                                Vector years_value = new Vector(1,1);
                                                                for(int i=currentYear-5;i<=currentYear;i++){
                                                                    years_key.add(""+i);
                                                                    years_value.add(""+i);
                                                                }
                                                            %>
                                                            <%= ControlCombo.drawBootsratap(FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_TAHUN_PAJAK], null, String.valueOf(displayYear), years_key, years_value, "required='required'", "form-control form-control-sm period") %>
                                                        </div>
                                                    </div><!-- /control-group-tahun-pajak -->

                                                    <div class="mb-12 row">
                                                        <div class="col-sm-3">
                                                            Masa Pajak
                                                        </div>
                                                        <div class="col-sm-8" id="target-1">
                                                             <select id="<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_MASA_PAJAK]%>" required="required" name="<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_MASA_PAJAK]%>" class="form-control form-control-sm period">

                                                            </select>
                                                        </div>
                                                    </div> <!-- /control-group-masa-pajak -->

                                                    <div class="mb-12 row mt-4 divJatuhtempo">
                                                        <div class="col-sm-3">
                                                            Tanggal Jatuh Tempo<label class="control-label" for="<%= "jatuh_tempo" %>"></label>
                                                        </div>
                                                        <div class="col-sm-8">
                                                            <input type="hidden" id="<%= "jatuh_tempo" %>" name="<%= "jatuh_tempo" %>" class="form-control form-control-sm">
                                                            <input type="text" id="<%= "jatuh_tempo_view" %>" name="<%= "jatuh_tempo_view" %>" class="form-control form-control-sm" readonly="readonly" required="required">
                                                        </div>
                                                    </div> <!-- /control-group-jatuh-tempo -->

                                                    <div class="mb-12 row mt-4" id="target-3">
                                                        <div class="col-sm-3">
                                                            Tanggal Input
                                                        </div>
                                                        <div class="col-sm-8">
                                                            <input type="date" id="<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_TGL_INPUT] %>" class="form-control form-control-sm <%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_TGL_INPUT] %>" name="<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_TGL_INPUT] %>"  required="required">
                                                        </div>
                                                    </div><!-- /control-group-jatuh-tempo -->

                                                    <!--tanggal input untuk skpdkb-->
        <!--                                            <div class="divTanggalInpu" style="display: none">
                                                        <div class="control-group" id="target-3">

                                                            <label class="control-label" for="<%= "jatuh_tempo" %>">Tanggal Terbit</label>
                                                            <div class="controls">
                                                                <input type="date" id="<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_TGL_INPUT] %>" name="<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_TGL_INPUT] %>" class="form-control form-control-sm" required="required">
                                                            </div>
                                                        </div>  /control-group-jatuh-tempo 
                                                        tanggal input untuk skpdkb
                                                        input nama pengirim untuk skpdkb
                                                        <div class="control-group" id="target-3">

                                                            <label class="control-label" for="<%= "jatuh_tempo" %>">Nama Pengirim</label>
                                                            <div class="controls">
                                                                <input type="text" id="<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_NAMA_PENGIRIM] %>" name="<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_NAMA_PENGIRIM] %>" class="form-control form-control-sm" required="required">
                                                            </div>
                                                        </div> 
                                                    </div>-->
                                                    <div class="mb-12 row mt-4" id="frmangsuran" style="display: none;">
                                                        <div class="col-sm-3">
                                                            Jumlah Angsuran
                                                        </div>
                                                        <div class="col-sm-8">
                                                            <input type="text" id="<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_JUMLAM_ANGSURAN] %>" name="<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_JUMLAM_ANGSURAN] %>" class="form-control form-control-sm" >
                                                        </div>
                                                    </div><!-- /control-group-jumlah-angsuran -->
                                                    <div id="angsuranfrm"></div>

                                                    <div class="mb-12 row mt-4" id="frmbalance" style="display: none">
                                                        <div class="col-sm-3">
                                                            Balance
                                                        </div>
                                                        <div class="col-sm-6">
                                                            <input type="text" id="FRM_BALANCE_VAL" name="FRM_BALANCE_VAL" class="form-control form-control-sm">
                                                        </div>
                                                        <div class="col-sm-2">
                                                            <input id="hitung-balance" type="button" value="Hitung" class="btn btn-success btn-sm">
                                                        </div>
                                                    </div> 
                                                    <!--==============================================end hide untuk type official==============================================-->

                                                    <div style="display: none" id="hide_menu_sptpd"> 
                                                        <div class="mb-12 row mt-4" id="target-4">
                                                            <div class="col-sm-3">
                                                                Jumlah Omset
                                                            </div>
                                                            <div class="col-sm-8">
                                                                <input type="text" id="<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_JUMLAM_OMZET] %>" name="<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_JUMLAM_OMZET] %>" class="form-control form-control-sm calPajak" value="0" >
                                                            </div>
                                                        </div><!-- /control-group-jumlah-omzet -->

                                                        <div class="mb-12 row mt-4" id="target-5">
                                                            <div class="col-sm-3">
                                                                Jumlah Service
                                                            </div>
                                                            <div class="col-sm-8">
                                                                <input type="text" id="<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_JUMLAM_SERVICE] %>" name="<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_JUMLAM_SERVICE] %>" class="form-control form-control-sm calPajak inputform fromatservice" value="0">
                                                            </div>
                                                        </div> <!-- jumlah service -->

                                                        <div class="mb-12 row mt-4" id="target-6">
                                                            <div class="col-sm-3">
                                                                Tarif (%)
                                                            </div>
                                                            <div class="col-sm-8">
                                                                <input type="text" id="<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_TARIF] %>" name="<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_TARIF] %>" class="form-control form-control-sm calPajak" required="required" value="<%=namaBadan.getNbTarif()%>" readonly="readonly"> <!--entSubjenisusaha.getTarif()-->
                                                            </div>
                                                        </div><!-- /control-group-tarif -->

                                                        <div class="mb-12 row mt-4" id="target-7">
                                                            <div class="col-sm-3">
                                                                Jumlah Pajak
                                                            </div>
                                                            <div class="col-sm-8">
                                                                <input type="text" id="<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_JUMLAH_PAJAK] %>" name="<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_JUMLAH_PAJAK] %>" class="form-control form-control-sm calPajak" required="required" value="0" readonly='readonly'>
                                                            </div>
                                                        </div><!-- /control-group-jumlah-pajak -->

                                                        <div class="mb-12 row mt-4" id="target-8">
                                                            <div class="col-sm-3">
                                                                Service Tax
                                                            </div>
                                                            <div class="col-sm-8">
                                                                <input type="text" id="<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_SERVICE_TAX] %>" name="<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_SERVICE_TAX] %>" class="form-control form-control-sm calPajak" required="required" value="0" readonly="readonly">
                                                            </div>
                                                        </div><!-- /control-group-tgl rekam -->

                                                        <div class="mb-12 row mt-4" id="target-9" style="display: none">
                                                            <div class="col-sm-3">
                                                                Denda(<b><span id="n_denda" name="n_denda"></span>%</b>)
                                                            </div>
                                                            <div class="col-sm-8">
                                                                <input type="text" id="<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_DENDA] %>" name="<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_DENDA] %>" class="form-control form-control-sm" required="required" readonly='readonly'>
                                                            </div>
                                                        </div> 

                                                        <div class="mb-12 row mt-4" id="target-10">
                                                            <div class="col-sm-3">
                                                                Harus Dibayar
                                                            </div>
                                                            <div class="col-sm-8">
                                                                <input type="text" id="<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_HARUS_DIBAYAR] %>" name="<%=FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_HARUS_DIBAYAR] %>" class="form-control form-control-sm" value="0" required="required" readonly='readonly'>
                                                            </div>
                                                        </div><!-- /control-group-tgl rekam -->
                                                    </div>
                                                    <!--==============================================end hide untuk type official==============================================-->

                                                    <!--==================================================hide from abt===================================================-->
                                                    <div style="display: none" id="hidemenuform"> <!--hide untuk type official-->
                                                        <div class="mb-12 row mt-4">
                                                            <div class="col-sm-3">
                                                                Total Volume
                                                            </div>
                                                            <div class="col-sm-8">
                                                                <input type="text" id="<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_JUMLAM_OMZET]%>_ABT" name="<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_JUMLAM_OMZET] %>_ABT" class="form-control form-control-sm inputform totalvolume" >
                                                            </div>  
                                                        </div><!-- /control-group-jumlah-omzet -->
                                                        <div id="abt_table_data" style="padding: 30px;"></div>

                                                        <div class="mb-12 row mt-4"id="target-5" style="display: none">
                                                            <div class="col-sm-3">
                                                                Jumlah Service
                                                            </div>
                                                            <div class="col-sm-8">
                                                                <input type="text" id="<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_JUMLAM_SERVICE] %>_ABT" name="<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_JUMLAM_SERVICE] %>_ABT" value="0" class="form-control form-control-sm calPajak inputform fromatservice" >
                                                            </div>
                                                        </div><!-- jumlah service -->

                                                        <div class="mb-12 row mt-4" id="target-6">
                                                            <div class="col-sm-3">
                                                                Tarif (%)
                                                            </div>
                                                            <div class="col-sm-8">
                                                                <input type="text"  id="<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_TARIF] %>_ABT" name="<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_TARIF] %>_ABT" class="form-control form-control-sm calPajak" required="required" value="20" readonly="readonly">
                                                            </div>
                                                        </div><!-- /control-group-tarif -->

                                                        <div class="mb-12 row mt-4" id="target-7">
                                                            <div class="col-sm-3">
                                                                Jumlah Pajak
                                                            </div>
                                                            <div class="col-sm-8">
                                                                <input type="text" id="<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_JUMLAH_PAJAK] %>_ABT" name="<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_JUMLAH_PAJAK] %>_ABT" class="form-control form-control-sm calPajak jmlpajak" required="required" value="0" readonly='readonly'>
                                                            </div>
                                                        </div><!-- /control-group-jumlah-pajak -->

                                                        <div class="mb-12 row mt-4" id="target-8" style="display: none">
                                                            <div class="col-sm-3">
                                                                Service Tax
                                                            </div>
                                                            <div class="col-sm-8">
                                                                <input type="text" id="<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_SERVICE_TAX] %>_ABT" name="<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_SERVICE_TAX] %>_ABT" class="form-control form-control-sm calPajak" required="required" value="0" readonly="readonly">
                                                            </div>
                                                        </div><!-- /control-group-tgl rekam -->

                                                        <div class="mb-12 row mt-4" id="target-9" style="display: none">
                                                            <div class="col-sm-3">
                                                                Denda (<b><span id="n_denda" name="n_denda"></span>%</b>)
                                                            </div>
                                                            <div class="col-sm-8">
                                                                <input type="text" id="<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_DENDA] %>_ABT" name="<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_DENDA] %>_ABT" class="form-control form-control-sm" required="required" readonly='readonly'>
                                                            </div>
                                                        </div> 

                                                        <div class="mb-12 row mt-4" id="target-10">
                                                            <div class="col-sm-3">
                                                                Harus Dibayar
                                                            </div>
                                                            <div class="col-sm-8">
                                                                <input  type="text" id="<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_HARUS_DIBAYAR] %>_ABT" name="<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_HARUS_DIBAYAR]%>_ABT" class="form-control form-control-sm hrsbayar" required="required" readonly="readonly">
                                                            </div>
                                                        </div><!-- /control-group-tgl rekam -->
                                                    </div>
                                                    <!--==================================================end hide from abt===================================================-->

                                                    <div class="mb-12 row mt-4" id="target-11">
                                                        <div class="col-sm-3">
                                                            Keterangan
                                                        </div>
                                                        <div class="col-sm-8">
                                                            <textarea id="<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_KETERANGAN] %>" name="<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_KETERANGAN] %>" class="form-control form-control-sm inputform"  ></textarea>
                                                        </div>
                                                    </div> 
                                                </div>
                                            </div>
                                        </form>
                                                        
                                        <div id="actionfileupload">
                                            <form id="frm_upload_document" class="form-horizontal" action="<%=approot%>/UploadDocumentWp?jenis_ass='office'&badanid=<%=oidBadanSel%>" method = "post" enctype = "multipart/form-data">    
                                                <div class="mb-12 row mt-4" id="target-11">
                                                    <div class="col-sm-3">
                                                        Upload Dokument <br>(pdf, jpg, jpeg, xls, xlsx)
                                                    </div>
                                                    <div class="col-sm-8">
                                                        <input class="form-control" type = "file" name = "file" size = "50" id="fileupload" />
                                                    </div>
                                                </div> 
                                            </form>       

                                            <div class="mb-12 row mt-4" id="target-11">
                                                <div class="col-sm-9">
                                                </div>
                                                <% if(userSession.checkPrivG1G2ObjCommand(AppObjInfo.G1_I_TAKSU,AppObjInfo.G2_PAJAK,AppObjInfo.OBJ_PELAPORANPAJAK, AppObjInfo.COMMAND_SUBMIT)){ %>
                                                <div class="col-sm-2">
                                                    &nbsp;<input type="button" value="Simpan" class="btn btn-success pull-right" id="btnSimpan">
                                                </div>
                                                <%}%>
                                            </div> <!-- /control-grou-keterangan -->
                                        </div>
                                    </div>
                                </div>
                            </div>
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

        <div id="errorMessage" style="display:none;">
            <h3 class='alert alert-error'><i class='icon icon-warning-sign'></i> Gagal Menyimpan Laporan Pajak</h3>
            <p>
                Tidak bisa menyimpan laporan pajak anda pada periode berjalan dan periode kedepan<br>
                Periode berjalan saat ini adalah <b><%= indoMonth[month-1] %> <%= currentYear %></b>
            </p>
        </div>
        <div id="reportSystem" class="modal fade" tabindex="-1">
            <div class="modal-dialog">
                <div class="modal-content">
                    <div class="modal-header">
                        <h4 class="modal-title">INFORMASI</h4>
                        <button type="button" class="close" data-dismiss="modal" aria-hidden="true">&times;</button>
                    </div>
                    <div class="modal-body">
                        <div id="reportMessage"></div>
                        <%if(submitrespon.equals("ok") && !messageStringRespon.equals("EXIST")){%>
                            <h3 class='alert alert-success'><i class='icon icon-ok'></i> Berhasil Menyimpan Laporan Pajak</h3><p>
                            Laporan pajak anda dengan masa pajak bulan <b><%=masaPajakRespon%></b> dan tahun pajak <b><%=tahunPajakRespon%></b> berhasil disimpan<br><br>
                            Daftar laporan pajak anda dapat dilihat pada halaman <b><a href="<%=approot%>/wpupload/wp-listlaporan.jsp">Daftar Pelaporan Pajak</a></b>
                        <%}else if (submitrespon.equals("ok") && messageStringRespon.equals("EXIST")) {%>
                            <h3 class='alert alert-danger'><i class='icon icon-warning-sign'></i> Gagal Menyimpan Laporan Pajak</h3>
                            <p>
                                Laporan pajak anda dengan masa pajak bulan  <b><%=masaPajakRespon%></b> dan tahun pajak <b><%=tahunPajakRespon%></b> sudah ada, mohon cek kembali laporan pajak anda<br><br>
                                Daftar laporan pajak anda dapat dilihat pada halaman <b><a href="<%=approot%>/wpupload/wp-listlaporan.jsp">Daftar Pelaporan Pajak</a></b>
                            </p>
                            <input type='hidden' name='messageString' value='"+msgString+"' id='msgString'>
                        <%}else{%>
                            <h3 class='alert alert-danger'><i class='icon icon-warning-sign'></i> Gagal Menyimpan Laporan Pajak</h3>
                            <p>
                                Tidak bisa menyimpan laporan pajak anda pada periode berjalan dan periode kedepan<br>
                            </p>
                        <%}%>
                    </div>
                    <div class="modal-footer">
                        <button type="button" data-dismiss="modal" class="btn btn-danger clearurl">Tutup</button>
                    </div>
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
        <!-- modal untuk report -->
        <div id="reportSPT"  class="modal fade modal-lg-report modals" tabindex="-1">
            <div class="modal-dialog modal-xl">
                <div class="modal-content">

                    <div class="modal-header">
                        <button type="button" class="close" data-dismiss="modal" aria-hidden="true">&times;</button>
                        <h4 class="modal-title"></h4>
                    </div>
                    <div class="modal-body" >
                         <div id="map" style="display:none;">
                            <iframe id="iniiframe" style="zoom:0.60" width="99.6%" height="910" frameborder="0"></iframe>
                         </div>
                    </div>
                    <div class="modal-footer">
                        <button type="button" data-dismiss="modal" class="btn btn-danger">Tutup</button>
                    </div>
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
                         <div id="map" style="display:none;">
                            <iframe id="iniiframe" style="zoom:0.60" width="99.6%" height="920" frameborder="0"></iframe>
                         </div>
                    </div>
                    <div class="modal-footer">
                        <button type="button" data-dismiss="modal" class="btn btn-danger">Tutup</button>
                    </div>
                </div>
            </div>
        </div>
        
        <!-- modal untuk report -->
        <div id="mdlListTagihan"  class="modal fade modal-lg-report modals" tabindex="-1">
            <div class="modal-dialog modal-xl">
                <div class="modal-content">

                    <div class="modal-header">
                        <h4 class="modal-title">List Tagihan</h4>
                        <button type="button" class="close" data-dismiss="modal" aria-hidden="true">&times;</button>
                    </div>
                    <div class="modal-body" >
                        <div class="table-responsive">
                            <table class="table table-bordered" style="font-size:  14px" id="tblisttagihan" width="100%" cellspacing="0">
                                <thead>
                                    <tr>
                                        <th>NPWPD</th>
                                        <th>NO TAGIHAN</th>
                                        <th>NAMA BADAN</th>
                                        <th>JENIS PAJAK</th>
                                        <th>BULAN</th>
                                        <th>TAHUN</th>
                                        <th>JUMLAH PAJAK</th>
                                        <th>AKSI</th>
                                    </tr>
                                </thead>
                            </table>
                            <center><img style="display: none" id="conLoading" src="../images/loading01.gif"></center>  
                        </div>
                    </div>
                    <div class="modal-footer">
                        <button type="button" data-dismiss="modal" class="btn btn-danger">Tutup</button>
                    </div>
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
                        <button type="button" data-dismiss="modal" class="btn btn-danger" id="closeChooseDoc">Tutup</button>
                        <button type="button" class="btn btn-success" id="PrintReklame">Print</button>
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
            $('input').attr('autocomplete','off');
            <%
                String Dthistory = userName+","+userId;
            %>
            //====================delete row==============================
            function deleteRow(ss){
               ss.closest("tr").remove();
            }
            //================end delete row==============================
            //====================update Detail===========================
            function btnPerpanjangDetail(){
                $("#btnPerpanjangDetail").click(function (){
                    var jsnPermohonan = $("#<%=FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_JENIS_PERMOHONAN] %>").val();
                    var notif = "Perpanjang";
                    if(jsnPermohonan == "<%=AppSetting.JNS_PERMOHONAN_TURUN%>"){
                        notif = "Turunkan";
                    }
                    swal({
                        title: "Pemberitahuan",
                        text: "Apakah Anda Ingin "+notif+" Tagihan Ini ?",
                        icon: "info",
                        buttons: true,
                          dangerMode: true,
                    }).then((willSave) => {
                        if (willSave){
                            $("#modal-loading").modal("show");
                            var array = [];
                            var headers = [];
                            var data = [];
                            var dataDetail = "";
                            $('#dataDetail th').each(function(index, item) {
                                headers[index] = $(item).html();
                            });
                            $('#dataDetail tr').has('td').each(function() {
                                var arrayItem = {};
                                $('td', $(this)).each(function(index, item) {
                                    arrayItem[headers[index]] = $(item).html();
                                });
                                array.push(arrayItem);
                            }); 
                            var i;
                            var oidMaster = "";
                            for (i = 0; i < array.length; i++) {
                              oidMaster += array[i]['NO']+",";
                            }
                            //console.log($("#<%=FrmESPTPD.FRM_NAME_ESPTPD %>").serialize());
                            var badanId = $("#oid_badan").val();
                            var oidMain = $("#oidMMain").val();
                            var datapost = "oidMMainSkpdkb="+oidMain+"&dataSave="+oidMaster+"&oid_badan="+badanId+"&ActUSer=<%=Dthistory%>";
                            var jenisPajak = $("#tp-pajak").val();
                            $.ajax({
                                type	: "POST",
                                url         : "<%= approot %>/PelaporanPajakReklame?command=1441&"+datapost,
                                data        : $("#<%=FrmESPTPD.FRM_NAME_ESPTPD %>").serialize(),
                                dataType    : 'json',
                                cache       : false,
                                success     : function(data){
                                    if(data.Status == <%=cmd_response.FAILED%>){
                                        sweetAlert(""+data.dataHtml,4);
                                        console.log(data.error);
                                    }else{
                                        swal({title: ""+data.dataHtml,
                                            text: "",
                                            icon: "success",
                                            button: "Ok",
                                          })
                                          .then((value) => {
                                                location.href = "wp-namabadan.jsp?submitrespon=ok&dataId="+data.noSptpd+"&search=<%=noNpwpd%>&id_badan=<%=oidBadanSel%>&jenispajak="+jenisPajak;
                                          });
                                    }
                                    $("#modal-loading").modal("hide");
                                },
                                error : function(data){
                                }
                           }).done(function(){
                           });
                        }else{
                            swal("Proses Di Batalkan");
                        }
                    }); 
                });
            }
            //
            //====================find kode skpd================================
            function btnFindKdSkpd(){//find kode skpd
                $("#btnFindKdSkpd").click(function (){
                    var KdSkpd = $("#frmKodeSkpd").val();
                    var badanId = $("#oid_badan").val();
                    if(KdSkpd != "0" || KdSkpd != null){
                         $.ajax({
                            type	    : "POST",
                            url         : "<%= approot %>/PelaporanPajakReklame?command=1133&KdSkpd="+KdSkpd+"&oid_badan="+badanId,
                            dataType    : 'json',
                            cache	    : false,
                            success     : function(data){
                                var message = ""+data.message;
                                var messageSplit = message.split(",");
                                if(data.status == <%=cmd_response.SUCCES%>){
                                    $("#oidMMain").val(""+data.OidMasterMain);
                                    $("#kdSkpd").val(KdSkpd);
                                    $("#NStrategis").val(data.NStrategis);
                                    showFormPerpanjang();
                                    //hide result table skpd
                                    $("#tbResultFindKode").html("");
                                    $("#btnPerpanjang").hide();
                                    $("#formPerpanjang").show();
                                    $("#btnPerpanjangDetail").show();
                                    swal(messageSplit[0], {icon: messageSplit[1]});
                                }else if(data.status == <%=cmd_response.FAILED %>){
                                    if(data.aksi == '1'){
                                        swal(messageSplit[0], {icon: messageSplit[1]});
                                    }else{
                                        swal({
                                            title       : ""+messageSplit[0],
                                            text        : "Apakah Ingin Melanjutkan ?",
                                            icon        : "info",
                                            buttons     : true,
                                            dangerMode  : true
                                        })
                                        .then((willSave) => {
                                            if (willSave){
                                                $("#oidMMain").val(""+data.OidMasterMain);
                                                $("#kdSkpd").val(KdSkpd);
                                                $("#NStrategis").val(data.NStrategis);
                                                showFormPerpanjang();
                                                //hide result table skpd
                                                $("#tbResultFindKode").html("");
                                                $("#btnPerpanjang").hide();
                                                $("#formPerpanjang").show();
                                                $("#btnPerpanjangDetail").show();
                                                swal('Chek tagihan tersebut pada list ketetapan', {icon: "info"});
                                            }else{
                                                swal("Proses Di Batalkan");
                                                $("#btnPerpanjangDetail").hide();
                                                $("#formPerpanjang").hide();
                                                $("#tbResultFindKode").html("");
                                            }
                                        });  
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
            //=================end find kode skpd=============================== 
            //====================find kode skpd make skpdkb ================================
            function btnFindKdSkpdkb(){//find kode skpd
                $("#btnFindKdSkpdKb").click(function (){
                    var KdSkpd = $("#frmKodeSkpdKb").val();
                    var badanId = $("#oid_badan").val();
                    $("#formTurun").show();
                    if(KdSkpd != "0" || KdSkpd != null){
                        $("#modal-loading").modal({backdrop: 'static', keyboard: false});
                        $("#modal-loading").modal("show");
                         $.ajax({
                            type	: "POST",
                            url         : "<%= approot %>/PelaporanPajakReklame?command=1135&KdSkpd="+KdSkpd+"&oid_badan="+badanId,
                            dataType    : 'json',
                            cache	: false,
                            success     : function(data){
                                var message = ""+data.message;
                                var messageSplit = message.split(",");
                                if(data.status == <%=cmd_response.SUCCES%>){
                                    $("#oidMMainSkpdkb").val(""+data.OidMasterMain);
                                    $("#kdSkpdkb").val(KdSkpd);
                                    $("#NStrategisSkpdkb").val(data.NStrategis);
                                    $("#detaikSkpdkbReklame").show();
                                    detailSkpdkbOld(""+data.OidMasterMain);
                                }else if(data.status == <%=cmd_response.FAILED %>){
                                    $("#detaikSkpdkbReklame").hide();
                                    swal(messageSplit[0], {icon: messageSplit[1]});
                                }
                                $("#modal-loading").modal("hide");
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
            function detailSkpdkbOld(oidMainSkpdkb){//menampilkan tarif lama
                var KdSkpd = $("#frmKodeSkpdKb").val();
                var badanId = $("#oid_badan").val();
                $.ajax({
                    type	: "POST",
                    url         : "<%= approot %>/PelaporanPajakReklame?command=1350&skpdMainTurun="+oidMainSkpdkb+"&KdSkpd="+KdSkpd+"&badanId="+badanId,
                    dataType    : 'json',
                    cache	    : false,
                    success     : function(data){
                        var message = ""+data.message;
                        var messageSplit = message.split(",");
                        if(data.status == <%=cmd_response.SUCCES%>){
                            $("#detaikSkpdkbReklame").html(""+data.dataRespon);
                            createSkpdkb();
                        }else if(data.status == <%=cmd_response.FAILED %>){
                            $("#detaikSkpdkbReklame").hide();
                        }
                        swal(messageSplit[0], {icon: messageSplit[1]});
                    },
                    error : function(data){
                    }
               }).done(function(){
               });
            }
            function createSkpdkb(){
                $("#btnCreateSkpdkb").click(function (){
                    swal({
                        title: "Pemberitahuan",
                        text: "Apakah Anda Ingin Membuat SKPDKB ?",
                        icon: "info",
                        buttons: true,
                          dangerMode: true,
                    })
                    .then((willSave) => {
                        if (willSave){
                            var badanId = $("#oid_badan").val();
                            var oidMMainSkpdkb = $("#oidMMainSkpdkb").val();
                            var jbbSkpd = $("#Jmlh_Bayar_reklame_jbbSkpd").val();
                            $("#modal-loading").modal({backdrop: 'static', keyboard: false});
                            $("#modal-loading").modal("show");
                            $.ajax({
                                type	    : "POST",
                                url         : "<%= approot %>/PelaporanPajakReklame?command=1351&oid_badan="+badanId+"&ActUSer=<%=Dthistory%>&oidMMainSkpdkb="+oidMMainSkpdkb+"&jbbSkpd="+jbbSkpd,
                                data        : $("#<%=FrmESPTPD.FRM_NAME_ESPTPD %>").serialize(),
                                dataType    : 'json',
                                cache	    : false,
                                success     : function(data){
                                    if(data.Status == <%=cmd_response.FAILED%>){
                                        sweetAlert("Gagal Perpanjang",4);
                                        console.log(data.error);
                                    }else{
                                        swal({title: "Berhasil Membuat SKPDKB",
                                            text: "",
                                            icon: "success",
                                            button: "Ok",
                                          })
                                          .then((value) => {
                                                location.href = "wp-namabadan.jsp?submitrespon=ok&dataId="+data.noSptpd+"&search=<%=noNpwpd%>&id_badan=<%=oidBadanSel%>";
                                          });
                                    }
                                    $("#modal-loading").modal("hide");
                                },
                                error : function(data){
                                }
                           }).done(function(){
                           });
                        }else{
                            swal("Proses Di Batalkan");
                        }
                    });  
                });
            }
            //=================end find kode skpd make skpdkb ===============================
            //====================find kode skpd turun================================
            function btnFindKdSkpdToTurun(){//find kode skpd
                $("#btnFindKdSkpdToTurun").click(function (){
                    var KdSkpd = $("#frmKodeSkpdToTurun").val();
                    var badanId = $("#oid_badan").val();
                    $("#formTurun").show();
                    if(KdSkpd != "0" || KdSkpd != null){
                         $.ajax({
                            type	    : "POST",
                            url         : "<%= approot %>/PelaporanPajakReklame?command=1134&KdSkpd="+KdSkpd+"&oid_badan="+badanId,
                            dataType    : 'json',
                            cache	    : false,
                            success     : function(data){
                                var message = ""+data.message;
                                var messageSplit = message.split(",");
                                if(data.status == <%=cmd_response.SUCCES%>){
                                    $("#oidMMainTurun").val(""+data.OidMasterMain);
                                    $("#kdSkpdTurun").val(KdSkpd);
                                    $("#NStrategisTurun").val(data.NStrategis);
                                    detaiReklameTurun(""+data.OidMasterMain);
                                    skpdReklameToTurun();//reklame to turun
                                }else if(data.status == <%=cmd_response.FAILED %>){
                                    $("#formTurun").hide();
                                }
                                swal(messageSplit[0], {icon: messageSplit[1]});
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
            //=================end find kode skpd turun===============================
            ////====================find kode skpd turun================================
            function btnFindKdSkpdToTurun(){//find kode skpd
                $("#btnFindKdSkpdToTurun").click(function (){
                    var KdSkpd = $("#frmKodeSkpdToTurun").val();
                    var badanId = $("#oid_badan").val();
                    $("#formTurun").show();
                    if(KdSkpd != "0" || KdSkpd != null){
                         $.ajax({
                            type	    : "POST",
                            url         : "<%= approot %>/PelaporanPajakReklame?command=1134&KdSkpd="+KdSkpd+"&oid_badan="+badanId,
                            dataType    : 'json',
                            cache	    : false,
                            success     : function(data){
                                var message = ""+data.message;
                                var messageSplit = message.split(",");
                                if(data.status == <%=cmd_response.SUCCES%>){
                                    $("#oidMMainTurun").val(""+data.OidMasterMain);
                                    $("#kdSkpdTurun").val(KdSkpd);
                                    $("#NStrategisTurun").val(data.NStrategis);
                                    detaiReklameTurun(""+data.OidMasterMain);
                                    skpdReklameToTurun();//reklame to turun
                                }else if(data.status == <%=cmd_response.FAILED %>){
                                    $("#formTurun").hide();
                                }
                                swal(messageSplit[0], {icon: messageSplit[1]});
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
            //=================end find kode skpd Normal=============================== 
            $("#formTurun").on('click','#btnToTurun',function (){
                swal({
                        title: "Pemberitahuan",
                        text: "Apakah Anda Ingin Menurunkan Tagihan Ini ?",
                        icon: "info",
                        buttons: true,
                          dangerMode: true,
                    })
                        .then((willSave) => {
                            if (willSave){
                                    var skpdMainoid = $("#oidMMainTurun").val();
                                    $.ajax({
                                        type	: "POST",
                                        url         : "<%= approot %>/PelaporanPajakReklame?command=1348&skpdMainoid="+skpdMainoid+"",
                                        dataType    : 'json',
                                        cache	: false,
                                        success     : function(data){
                                            var message = ""+data.message;
                                            var messageSplit = message.split(",");
                                            if(data.status == <%=cmd_response.SUCCES%>){
                                                 swal({title: ""+messageSplit[0],
                                                    text: "",
                                                    icon: ""+ messageSplit[1],
                                                    button: "Ok",
                                                  })
                                                  .then((value) => {
                                                        location.href = "wp-namabadan.jsp";
                                                  });
                                            }else if(data.status == <%=cmd_response.FAILED %>){
                                                swal(messageSplit[0], {icon: messageSplit[1]});
                                            }

                                        },
                                        error : function(data){
                                        }
                                   }).done(function(){
                                   });
                                }else{
                                    swal("Proses Di Batalkan");
                                }
                });  
            });
            $("#formTurun").on('click','#btnToNormal',function (){
                var skpdMainoid = $("#oidMMainTurun").val();
                $.ajax({
                    type	: "POST",
                    url         : "<%= approot %>/PelaporanPajakReklame?command=1349&skpdMainoid="+skpdMainoid+"",
                    dataType    : 'json',
                    cache	: false,
                    success     : function(data){
                        var message = ""+data.message;
                        var messageSplit = message.split(",");
                        if(data.status == <%=cmd_response.SUCCES%>){
                             swal({title: ""+messageSplit[0],
                                text: "",
                                icon: ""+ messageSplit[1],
                                button: "Ok",
                              })
                              .then((value) => {
                                    location.href = "wp-namabadan.jsp";
                              });
                        }else if(data.status == <%=cmd_response.FAILED %>){
                            swal(messageSplit[0], {icon: messageSplit[1]});
                        }

                    },
                    error : function(data){
                    }
               }).done(function(){
               });
            });

            function detaiReklameTurun(oidMainTurun){
                $.ajax({
                    type	: "POST",
                    url         : "<%= approot %>/PelaporanPajakReklame?command=1347&skpdMainTurun="+oidMainTurun+"",
                    dataType    : 'json',
                    cache	    : false,
                    success     : function(data){
                        var message = ""+data.message;
                        var messageSplit = message.split(",");
                        if(data.status == <%=cmd_response.SUCCES%>){
                            $("#formTurun").html(""+data.dataRespon);
                        }else if(data.status == <%=cmd_response.FAILED %>){
                            $("#formTurun").hide();
                        }
                        swal(messageSplit[0], {icon: messageSplit[1]});
                    },
                    error : function(data){
                    }
               }).done(function(){
               });
            }

            //===================type permohonan reklame==========================
            function jsnPermohonan(){
                var jsnPermohonan = $("#<%=FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_JENIS_PERMOHONAN] %>").val();
                if(jsnPermohonan == 1){
                    $("#ConBaru").show();
                    $("#ConPerpanjang").hide();
                    $("#ConTurun").hide();

                    changeTglIjin();
                    changeKecamatan();
                    changeKecamatanDetail();
                    prosesChangeKec();
                    getNoreg();
                }else if(jsnPermohonan ==2){
                    $("#ConBaru").hide();
                    $("#ConPerpanjang").show();
                    $("#ConTurun").hide();
                    $("#frmKodeSkpd").focus();
                }else if(jsnPermohonan == 3){
                    $("#ConBaru").hide();
                    $("#ConPerpanjang").show();
                    $("#ConTurun").hide();
                    $("#frmKodeSkpd").focus();
                    
//                    $("#ConBaru").hide();
//                    $("#ConPerpanjang").hide();
//                    $("#ConTurun").show();
                }else{
                    $("#ConBaru").hide();
                    $("#ConPerpanjang").hide();
                    $("#ConTurun").hide();
                }
            }
            
            function getNoreg(){
                $.ajax({
                    type        : "POST",
                    url         : "<%= approot %>/PelaporanPajakReklame?command=1354",
                    cache       : false,
                    dataType    : 'json',
                    success     : function(data){
                        $("#<%=FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_NOMER_REGISTER]%>").val(""+data.dataHtml);
                    }
                });
            }
            
            $(".<%=FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_ID_KATEGORI]%>").change(function (){
                var idKat = $(this).val();
                $.ajax({
                    type        : "POST",
                    url         : "<%= approot %>/PelaporanPajakReklame?command=1355&idkategori="+idKat,
                    cache       : false,
                    dataType    : 'json',
                    success     : function(data){
                        $("#<%=FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_NOMER_PAJAK]%>").val(""+data.dataHtml);
                    }
                });
            });
            
            //==================== tabggal ijin reklame ========================
            function changeTglIjin(){
                var dateNow = "";
                var nowDate = new Date();
                var date = nowDate.getDate();
                var bulan = nowDate.getMonth();
                var tahun = nowDate.getFullYear();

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
                dateNow = ""+tahun+"-"+bulann+"-"+hari;
                $("#<%=FrmESPTPD.FRM_NAME_ESPTPD%> #<%=FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_TANGGAL_MULAI_IJIN] %>").val(dateNow);
                $("#<%=FrmESPTPD.FRM_NAME_ESPTPD%> #<%=FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_TANGGAL_SELESAI_IJIN] %>").val(dateNow);
                $("#<%=FrmESPTPD.FRM_NAME_ESPTPD%> #<%=FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_TANGGAL_MULAI_IJIN] %>").change(function(){
                    countTglIjinCustom();
                });
            }
            //===============  change kecamatan to show kelurahan/desa =============
            function changeKecamatan(){
                $("#<%=FrmESPTPD.FRM_NAME_ESPTPD%> #<%=FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_KEC_ID]%>").change(function (){
                    prosesChangeKec();
                });
            }
            function changeKecamatanDetail(){
                $("#<%=FrmESPTPD.FRM_NAME_ESPTPD%> #<%=FrmReklameSkpdDetail.fieldNames[FrmReklameSkpdDetail.FRM_FIELD_ID_KEC_DETAIL]%>").change(function (){
                    prosesChangeKecDetail();
                });
            }
            function prosesChangeKec(){
                var idKecamatan = $("#<%=FrmESPTPD.FRM_NAME_ESPTPD%> #<%=FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_KEC_ID]%>").val();
                $.ajax({
                    type        : "POST",
                    url         : "<%= approot %>/PelaporanPajakReklame?command=1353&kdKecamatan="+idKecamatan,
                    cache       : false,
                    dataType: 'json',
                    success    : function(data){
                        $("#<%=FrmESPTPD.FRM_NAME_ESPTPD %> #<%=FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_KEL_ID]%>").html(""+data.dataHtml);
                    }
                });
            }
            function prosesChangeKecDetail(){
                var idKecamatan = $("#<%=FrmESPTPD.FRM_NAME_ESPTPD%> #<%=FrmReklameSkpdDetail.fieldNames[FrmReklameSkpdDetail.FRM_FIELD_ID_KEC_DETAIL]%>").val();
                $.ajax({
                    type        : "POST",
                    url         : "<%= approot %>/PelaporanPajakReklame?command=1353&kdKecamatan="+idKecamatan,
                    cache       : false,
                    dataType: 'json',
                    success    : function(data){
                        $("#<%=FrmESPTPD.FRM_NAME_ESPTPD %> #<%=FrmReklameSkpdDetail.fieldNames[FrmReklameSkpdDetail.FRM_FIELD_ID_KEL_DETAIL]%>").html(""+data.dataHtml);
                    }
                });
            }

            //====================save jbb and refres all web===================
            function btnSimpanJbb(){//save jbb and refres 
                $("#btnSimpanJbb").click(function (){  
                    var skpdRek = $("#skpdReklameNew").val();
                    swal({
                        title: "Pemberitahuan",
                        text: "Apakah Anda Ingin Menyimpan Data ?",
                        icon: "info",
                        buttons: true,
                          dangerMode: true,
                    }).then((willSave) => {
                            if (willSave){
                                $("#modal-loading").modal({backdrop: 'static', keyboard: false});
                                $("#modal-loading").modal("show");
                                var jenisPajak = $("#tp-pajak").val();
                                $.ajax({
                                    type        : "POST",
                                    url         : "<%= approot %>/PelaporanPajakReklame?command=1050&ActUSer=<%=Dthistory %>",
                                    data        : $("#<%=FrmESPTPD.FRM_NAME_ESPTPD %>").serialize(),
                                    dataType    : 'json',
                                    cache       : false,
                                    success     : function(data){
                                        if(data.status ==  <%=cmd_response.SUCCES %>){
                //                            if(oidMasterMain != 0){
                //                                sweetAlert("Berhasil Edit Data",1);
                //                            }else{

                                               swal({title: "Berhasil Menambah Data",
                                                text: "",
                                                icon: "success",
                                                button: "Ok",
                                              })
                                              .then((value) => {
                                                    location.href = "wp-namabadan.jsp?submitrespon=ok&dataId="+data.kodeSptpd+"&search=<%=noNpwpd%>&id_badan=<%=oidBadanSel%>&jenispajak="+jenisPajak;
                                              });
                                            //}
                                        }else{
                //                            if(oidMasterMain != 0){
                //                                sweetAlert("Gagal Edit Data",4);
                //                            }else{
                                                sweetAlert("Gagal Menambah Data",4);
                                           // }
                                        }
                                        $("#modal-loading").modal("hide");
                                    },error : function(data){
                                    }
                                }).done(function(){
                                });
                        }else{
                            swal("Simpan Data Di Batalkan");
                        }
                    });     
               });
            }
            //================end save jbb and refres all web===================

            //=====disabled form input detail=========
            function formdetaildis(typedis){
                var jsnReklame = $("#<%=FrmReklameSkpdDetail.fieldNames[FrmReklameSkpdDetail.FRM_FIELD_REK_JENIS_ID] %>");
                var panjang = $("#<%=FrmReklameSkpdDetail.fieldNames[FrmReklameSkpdDetail.FRM_FIELD_PANJANG] %>");
                var lebar = $("#<%=FrmReklameSkpdDetail.fieldNames[FrmReklameSkpdDetail.FRM_FIELD_LEBAR] %>");
                var sisi = $("#<%=FrmReklameSkpdDetail.fieldNames[FrmReklameSkpdDetail.FRM_FIELD_SISI] %>");
                var jumlah = $("#<%=FrmReklameSkpdDetail.fieldNames[FrmReklameSkpdDetail.FRM_FIELD_JUMLAH] %>");
                var data_vali = [jsnReklame,panjang,lebar,sisi,jumlah];
                if(typedis == 1){
                    disaValidate(data_vali);
                }else{
                    undisaValidate(data_vali);
                }

            }
            //=====end====================
            //=====all validate input=====
            function validate(data_in){
                for(var i = 0 ;i<=data_in.length-1;i++){
                    if(data_in[i].val() == '' || data_in[i].val() == null || data_in[i].val() == 0){
                        data_in[i].focus();
                        return 1;
                    }
                }
                return 0;
            }
            //=============================
            //=====disabled validate input=====
            function disaValidate(data_in){
                for(var i = 0 ;i<=data_in.length-1;i++){
                    data_in[i].attr('readonly', true);
                }
            }
            //=============================
            //=====undisabled validate input=====
            function undisaValidate(data_in){
                for(var i = 0 ;i<=data_in.length-1;i++){
                    data_in[i].removeAttr('readonly');
                }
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
        //=========================Show Table Detail===========================
            function showTableDetail(typeShow,oidMasterMain){
                $("#tableDetail").html("<center>Loading....</center>");
                $("#tableDetail").show();
                var useTglPasang = $("#FRM_NAME_ESPTPD #useTglPasang:checked").val();
                var oidPeriode = $("#FRM_NAME_ESPTPD #<%=FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_REK_PERIODE_ID] %>").val();
                var durasi = $("#FRM_NAME_ESPTPD #<%=FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_DURASI] %>").val();
                $.ajax({
                    type	: "POST",
                    url         : "<%= approot %>/PelaporanPajakReklame",
                    data        :   {
                                        "useTglPasang"  :   ""+useTglPasang,
                                        "oidMasterMain" :   ""+oidMasterMain,
                                        "oidTypeShow"   :   ""+typeShow,
                                        "command"       :   "1049",
                                        "oidPeriode"    :   ""+oidPeriode,
                                        "durasi"        :   ""+durasi
                                    },
                    dataType    : 'json',
                    cache	: false,
                    success     : function(data){
                        $("#tableDetail").html(""+data.TblDetail);
                        delDetailNewRek();
                    },
                    error : function(data){
                    }
               }).done(function(){
               });
            }
            //delete detail reklame baru
            function delDetailNewRek(){
                $("#tableDetail .btnDeleteDetailRek").click(function (){
                    swal({
                        title: "Pemberitahuan",
                        text: "Apakah Anda Ingin Menghapus Data ?",
                        icon: "info",
                        buttons: true,
                        dangerMode: true,
                        }).then((willSave) => {
                        if (willSave) {
                            
                            $("#modal-loading").modal({backdrop: 'static', keyboard: false});
                            $("#modal-loading").modal("show");
                            
                            var detailOid = $(this).val();
                            var data = "command=1356&detailOid="+detailOid+"&userId";
                            $.ajax({
                                type        : "POST",
                                url         : "<%= approot %>/PelaporanPajakReklame?"+data,
                                dataType    : 'json',
                                cache       : false,
                                success     : function(data){
                                    sweetAlert(data.dataHtml,data.status);
                                    $("#modal-loading").modal("hide");
                                    var oidMasterMain = $("#<%=FrmReklameSkpdDetail.fieldNames[FrmReklameSkpdDetail.FRM_FIELD_SKPD_MAIN_ID] %>_id").val();
                                    showTableDetail("-",oidMasterMain);
                                    coutJmlJbb();
                                },
                                error : function(data){
                                }
                           }).done(function(){
                           });
                        } else {
                            swal("Simpan Data Di Batalkan");
                        }
                    });
                });
            }
            function showFormPerpanjang (){
                var oidMMain = $("#oidMMain").val();
                var jnspermo = $("#<%=FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_JENIS_PERMOHONAN]%>").val();
                var data = "jnspermohonan="+jnspermo+"&oidMMain="+oidMMain;
                $.ajax({
                    type	: "POST",
                    url         : "<%= approot %>/PelaporanPajakReklame?command=1344&"+data,
                    dataType    : 'json',
                    cache	: false,
                    success     : function(data){
                        $("#formPerpanjang").html(""+data.TblDetail);
                        cout_tlg_ijin_update();
                    },
                    error : function(data){
                    }
               }).done(function(){
               });
            }
            function TbPerpanjang(){
                var oidMasterMain = $("#oidMMain").val();
                var KdSkpd = $("#kdSkpd").val();
                var jnspermo = $("#<%=FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_JENIS_PERMOHONAN]%>").val();

                var Durasi = $("#UPDATE_<%=FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_DURASI] %>");
                var Periode = $("#UPDATE_<%=FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_REK_PERIODE_ID] %>");
                var data_vali = [Durasi,Periode];
                console.log($("#<%=FrmESPTPD.FRM_NAME_ESPTPD %>").serialize());
                
                var data = "oidMasterMain="+oidMasterMain+"&oidTypeShow=none&KdSkpd="+KdSkpd+"&jenispermo="+jnspermo;
                if(validate(data_vali) == 0){
                    $.ajax({
                        type	    : "POST",
                        url         : "<%= approot %>/PelaporanPajakReklame?command=1049&"+data,
                        data        : $("#<%=FrmESPTPD.FRM_NAME_ESPTPD %>").serialize(),
                        dataType    : 'json',
                        cache	    : false,
                        success     : function(data){
                            $("#btnPerpanjang").show();
                            $("#tbResultFindKode").html(""+data.TblDetail);
                        },
                        error : function(data){
                        }
                   }).done(function(){
                   });
               }else{
                    sweetAlert("Harap Lengkapi Data",3);
               }
            }
            
            function tglProsesPerpanjang(){
                $("#UPDATE_<%=FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_REG_DATE]%>").change(function (){
                    TbPerpanjang();
                });
            }
        //======================end Show Table Detail============================
        //=========================get jumlah Jbb============================
            function coutJmlJbb(){
                var oidMasterMain = $("#<%=FrmReklameSkpdDetail.fieldNames[FrmReklameSkpdDetail.FRM_FIELD_SKPD_MAIN_ID] %>").val();
                $.ajax({
                    type	    : "POST",
                    url         : "<%= approot %>/PelaporanPajakReklame?command=1048&oidMasterMain="+oidMasterMain,
                    dataType    : 'json',
                    cache	    : false,
                    success     : function(data){
                        $("#<%=FrmReklame_jbb.fieldNames[FrmReklame_jbb.FRM_FIELD_JBB_SETOR] %>").val(data.JmlJbb);
                        $("#<%=FrmReklame_jbb.fieldNames[FrmReklame_jbb.FRM_FIELD_JBB_SETOR] %>_VIEW").val(data.JmlJbbformat);
                    },
                    error : function(data){
                    }
               }).done(function(){
               });
            }
        //======================end get jumlah Jbb============================
        //=======================reset form detail============================
            function reserFormDetail(){
                $("#<%=FrmReklameSkpdDetail.fieldNames[FrmReklameSkpdDetail.FRM_FIELD_REK_JENIS_ID] %>").val("");
                $("#<%=FrmReklameSkpdDetail.fieldNames[FrmReklameSkpdDetail.FRM_FIELD_PANJANG] %>").val("");
                $("#<%=FrmReklameSkpdDetail.fieldNames[FrmReklameSkpdDetail.FRM_FIELD_LEBAR] %>").val("");
                $("#<%=FrmReklameSkpdDetail.fieldNames[FrmReklameSkpdDetail.FRM_FIELD_SISI] %>").val("");
                $("#<%=FrmReklameSkpdDetail.fieldNames[FrmReklameSkpdDetail.FRM_FIELD_JUMLAH] %>").val("");
                //add
                $("#<%=FrmReklameSkpdDetail.fieldNames[FrmReklameSkpdDetail.FRM_FIELD_NILAI_PAJAK] %>").val("");
                $("#<%=FrmReklameSkpdDetail.fieldNames[FrmReklameSkpdDetail.FRM_FIELD_NILAI_PAJAK]%>_VIEW").val("");
                $("#<%=FrmReklameSkpdDetail.fieldNames[FrmReklameSkpdDetail.FRM_FIELD_TOTAL] %>").val("");
                $("#<%=FrmReklameSkpdDetail.fieldNames[FrmReklameSkpdDetail.FRM_FIELD_TOTAL]%>_VIEW").val("");
                
                $("#<%=FrmReklameSkpdDetail.fieldNames[FrmReklameSkpdDetail.FRM_FIELD_LOKASI_PEMASANGAN_DETAIL] %>").val("");
                changeKecamatanDetail();
            }
        //===================end reset form detail============================
        //=========================save master Detail iklan===========================
            function btnShoeFromDetail(){//show from master detail
                $("#btnShoeFromDetail").click(function (){
                    reserFormDetail();
                    $("#formMasterDetail").show();
                    $("#formShowTable").hide();
                    $("#tableDetail").hide();
                });
            }
            //reklame baru
            function btnSimpanDetail(){//save master detail iklan
                $("#btnSimpanDetail").click(function (){  
                    var jsnReklame = $("#<%=FrmReklameSkpdDetail.fieldNames[FrmReklameSkpdDetail.FRM_FIELD_REK_JENIS_ID] %>");
                    var panjang = $("#<%=FrmReklameSkpdDetail.fieldNames[FrmReklameSkpdDetail.FRM_FIELD_PANJANG] %>");
                    var lebar = $("#<%=FrmReklameSkpdDetail.fieldNames[FrmReklameSkpdDetail.FRM_FIELD_LEBAR] %>");
                    var sisi = $("#<%=FrmReklameSkpdDetail.fieldNames[FrmReklameSkpdDetail.FRM_FIELD_SISI] %>");
                    var jumlah = $("#<%=FrmReklameSkpdDetail.fieldNames[FrmReklameSkpdDetail.FRM_FIELD_JUMLAH] %>");
                    var lokasi = $("#<%=FrmReklameSkpdDetail.fieldNames[FrmReklameSkpdDetail.FRM_FIELD_LOKASI_PEMASANGAN_DETAIL] %>");
                    var idkec = $("#formMasterDetail #<%=FrmReklameSkpdDetail.fieldNames[FrmReklameSkpdDetail.FRM_FIELD_ID_KEC_DETAIL] %>");
                    var idkel = $("#formMasterDetail #<%=FrmReklameSkpdDetail.fieldNames[FrmReklameSkpdDetail.FRM_FIELD_ID_KEL_DETAIL] %>");
                    var data_vali = [jsnReklame,panjang,lebar,sisi,jumlah,lokasi,idkec,idkel];
                    if(validate(data_vali) == 0){
                        swal({
                          title: "Pemberitahuan",
                          text: "Apakah Anda Ingin Menyimpan Data ?",
                          icon: "info",
                          buttons: true,
                          dangerMode: true,
                        }).then((willSave) => {
                            if (willSave) {
                                $("#modal-loading").modal({backdrop: 'static', keyboard: false});
                                $("#modal-loading").modal("show");
                                $.ajax({
                                    type	    : "POST",
                                    url         : "<%= approot %>/PelaporanPajakReklame?command=1047&ActUSer=<%=Dthistory%>",
                                    data        : $("#<%=FrmESPTPD.FRM_NAME_ESPTPD %>").serialize(),
                                    dataType    : 'json',
                                    cache	    : false,
                                    success     : function(data){
                                        if(data.status ==  <%=cmd_response.SUCCES %>){
                //                            if(oidMasterMain != 0){
                //                                sweetAlert("Berhasil Edit Data",1);
                //                            }else{
                                                sweetAlert("Berhasil Menambah Data",1);
                                                var oidMasterMain = $("#<%=FrmReklameSkpdDetail.fieldNames[FrmReklameSkpdDetail.FRM_FIELD_SKPD_MAIN_ID] %>_id").val();
                                                showTableDetail("-",oidMasterMain);
    //                                            $("#formMasterDetail").hide();
                                                $("#formShowTable").show();
                                                $("#btnSimpanJbb").removeAttr("disabled");
                                                coutJmlJbb();
                                                reserFormDetail();
                                                prosesChangeKecDetail();
                                            //}
                                        }else{
                //                            if(oidMasterMain != 0){
                //                                sweetAlert("Gagal Edit Data",4);
                //                            }else{
                                                sweetAlert("Gagal Menambah Data",4);
                                           // }
                                        }
                                        $("#modal-loading").modal("hide");
                                    },
                                    error : function(data){
                                    }
                               }).done(function(){
                               });
                            } else {
                                swal("Simpan Data Di Batalkan");
                            }
                        });
                    }else{
                        sweetAlert("Harap Lengkapi Data Pelaporan",3);
                    }
                });
            }
        //=====================end save master Detail iklan============================
        //=========================save master main iklan============================
            function btnSimpanMainIklan(){//save master main iklan
                $("#btnSimpanMainIklan").click(function (){
                    var permohonan = $("#<%=FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_JENIS_PERMOHONAN] %>");
                    var isiRek = $("#<%=FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_REKLAME_ISI] %>");
                    //var lokasi = $("#<%=FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_LOKASI] %>");
                    //var kecamatan = $("#<%=FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_KEC_ID] %>");
                    //var kelurahan = $("#<%=FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_KEL_ID] %>");
                    var nStrategis = $("#<%=FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_NILAI_STRATEGIS] %>");
                    var durasi = $("#<%=FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_DURASI] %>");
                    var periode = $("#<%=FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_REK_PERIODE_ID] %>");
                    var startDate = $("#<%=FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_TANGGAL_MULAI_IJIN] %>");
//                  var checkBox = $("#useTglPasang");
                    var tglPasang = $("#<%=FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_TGL_PASANG_REK] %>");
                    var noreg = $("#<%=FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_NOMER_REGISTER] %>");
                    var kategori = $("#<%=FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_ID_KATEGORI] %>");
                    var noWp = $("#<%=FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_NOMER_PAJAK] %>");
                    var namaPemo = $("#<%=FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_NAMA_PEMOHON] %>");
                    var alamatPemo = $("#<%=FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_ALAMAT_PEMOHON] %>");
                    var data_vali = [permohonan,isiRek,nStrategis,durasi,periode,startDate,tglPasang,noreg,kategori,noWp,namaPemo,alamatPemo];
                    if(validate(data_vali) == 0){
                        swal({
                        title: "Pemberitahuan",
                        text: "Apakah Anda Ingin Menyimpan Data ?",
                        icon: "info",
                        buttons: true,
                        dangerMode: true,
                        })
                        .then((willSave) => {
                        if (willSave) {
                            $("#modal-loading").modal({backdrop: 'static', keyboard: false});
                            $("#modal-loading").modal("show");
                            var oidMasterMain = $("#<%=FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_SKPD_MAIN_ID]%>").val();
                            $("#<%=FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_BADAN_ID]%>").val($("#oid_badan").val());
                           //alert(oidperiode);
                           //console.log($("#<%=FrmESPTPD.FRM_NAME_ESPTPD%>").serialize());
                           $.ajax({
                               type	    : "POST",
                               url         : "<%= approot %>/PelaporanPajakReklame?command=1046&oidMasterMain="+oidMasterMain+"&Dthistory=<%=Dthistory%>",
                               data        : $("#<%=FrmESPTPD.FRM_NAME_ESPTPD %>").serialize(),
                               dataType    : 'json',
                               cache	    : false,
                               success     : function(data){
                                   if(data.status ==  <%=cmd_response.SUCCES %>){
                                       if(oidMasterMain != 0){
                                           sweetAlert("Berhasil Edit Data",1);
                                       }else{
                                           sweetAlert("Berhasil Menambah Data",1);
                                           disaValidate(data_vali);
                                           $("#useTglPasang").attr('disabled', true);
                                           $("#btnSimpanMainIklan").hide();
                                           $("#btnSimpanDetail").removeAttr("disabled");
                                           $(".delSimpanMain").removeAttr("disabled");
                                       }
                                       $("#skpdReklameNew").val(data.KodeSkpd);
                                       formdetaildis("");
                                       $("#<%=FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_KODE_SKPD]%>").val(data.KodeSkpd);
                                       $("#<%=FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_SKPD_MAIN_ID]%>").val(data.oidMMain);
                                       $("#<%=FrmReklameSkpdDetail.fieldNames[FrmReklameSkpdDetail.FRM_FIELD_SKPD_MAIN_ID] %>_id").val(data.oidMMain);
                                       prosesChangeKecDetail();
                                   }else{
                                       sweetAlert(""+data.respon,4);
                                   }
                                   $("#modal-loading").modal("hide");
                               },
                               error : function(data){
                               }
                          }).done(function(){
                          });
                        } else {
                            swal("Simpan Data Di Batalkan");
                          }
                        });
                    }else{
                        sweetAlert("Harap Lengkapi Data",3);
                   }
                });
            }
            //=====================end save master main iklan===========================
            //=========================calcle master main iklan=========================
            function delSimpanMain(){//cancle master main iklan(delet master)
                $(".delSimpanMain").click(function (){
                    swal({
                    title: "Apakah Anda Ingin Membatalkan Membuat Ketetapan ?",
                    text: "",
                    icon: "info",
                    buttons: true,
                    dangerMode: true,
                    })
                    .then((willSave) => {
                    if (willSave) {
                        var oidMasterMain = $("#<%=FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_SKPD_MAIN_ID]%>").val();
                       //alert(oidperiode);
                       //console.log($("#<%=FrmESPTPD.FRM_NAME_ESPTPD%>").serialize());
                       $.ajax({
                           type	    : "POST",
                           url         : "<%= approot %>/PelaporanPajakReklame?command=1503&oidMasterMain="+oidMasterMain+"&ActUSer=<%=Dthistory%>",
                           dataType    : 'json',
                           cache	    : false,
                           success     : function(data){
                               if(data.status ==  <%=cmd_response.SUCCES %>){
                                         swal({title: "Berhasil Membatalkan Membuat Ketetapan",
                                    text: "",
                                    icon: "success",
                                    button: "Ok",
                                  })
                                  .then((value) => {
                                    $("#frm_info").submit();
        //                                location.href = "wp-namabadan.jsp?search=<%=noNpwpd%>";
                                  });
                                   }else{
                                   sweetAlert("Gagal Membatalkan Membuat Ketetapan",4);
                               }
                           },
                           error : function(data){
                           }
                      }).done(function(){
                      });
                    } else {
                        swal("Proses Di lanjutkan");
                      }
                    });
                });
            }
            //==================  end calcle master main iklan  ========================

            //==================  cout tanggal ijin reklame  ===========================
            function cout_tlg_ijin_update(){//saat perpanjang
                var jmlDurasi = $("#UPDATE_<%=FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_DURASI] %>").val();
                var oidPeriode = $("#UPDATE_<%=FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_REK_PERIODE_ID] %>").val();
                var oidMain = $("#oidMMain").val();
                $.ajax({
                    type        : "POST",
                    url         : "<%= approot %>/PelaporanPajakReklame?command=1621&jmlDurasi="+jmlDurasi+"&oidPeriode="+oidPeriode,
                    data        : {"oidMain" : oidMain},
                    cache       : false,
                    dataType: 'json',
                    success    : function(data){
        //                $("#<%=FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_TANGGAL_MULAI_IJIN] %>").val(""+data.dateStart);
        //                $("#<%=FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_TANGGAL_SELESAI_IJIN] %>").val(""+data.dateEnd);
                        $("#UPDATE_<%=FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_TANGGAL_MULAI_IJIN] %>").val(""+data.dateStart);
                        $("#UPDATE_<%=FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_TANGGAL_SELESAI_IJIN] %>").val(""+data.dateEnd);
                        //alert(data.dateStart+"   ,   "+data.dateEnd);
                        TbPerpanjang();
                        tglProsesPerpanjang();
                    }
                });
            }
            function cout_tlg_ijin(){
                var nStrategis = $("#<%=FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_NILAI_STRATEGIS] %>").val();
                var jmlDurasi = $("#<%=FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_DURASI] %>").val();
                var oidPeriode = $("#<%=FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_REK_PERIODE_ID] %>").val();
                if(oidPeriode != "0"){
                    $.ajax({
                        type        : "POST",
                        url         : "<%= approot %>/PelaporanPajakReklame?command=1621&jmlDurasi="+jmlDurasi+"&oidPeriode="+oidPeriode,
                        cache       : false,
                        dataType: 'json',
                        success    : function(data){
                            $("#<%=FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_TANGGAL_MULAI_IJIN] %>").val(""+data.dateStart);
                            $("#<%=FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_TANGGAL_SELESAI_IJIN] %>").val(""+data.dateEnd);
                            $("#UPDATE_<%=FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_TANGGAL_MULAI_IJIN] %>").val(""+data.dateStart);
                            $("#UPDATE_<%=FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_TANGGAL_SELESAI_IJIN] %>").val(""+data.dateEnd);
                            //alert(data.dateStart+"   ,   "+data.dateEnd);
                            validate_drp_jenis(oidPeriode,nStrategis);
                        }
                    });
                }
            }
            function countTglIjinCustom(){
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
                            validate_drp_jenis(oidPeriode,nStrategis);
                        }
                    });
                }
            }
            //===================   end cout tanggal ijin reklame  =====================

            //============================ validate jns reklame ========================
            function validate_drp_jenis(oid_periode,oid_lokasi){
                if(oid_periode != "0"){
                    $.ajax({
                        type        : "POST",
                        url         : "<%= approot %>/PelaporanPajakHandler?command=1910&oid_periode="+oid_periode+"&nStrategis="+oid_lokasi,
                        cache       : false,
                        dataType    : 'json',
                        success     : function(data){
                            $("#<%=FrmReklameSkpdDetail.fieldNames[FrmReklameSkpdDetail.FRM_FIELD_REK_JENIS_ID] %>").html(""+data.dDropdown);
                            //alert(""+data.dDropdown);
                        }
                    });
                }
            }
        //==========================end validate jns reklame============================
        //
        ////CALCULATION AMOUNT OF PAJAK focusout 
            //fromat nuber rupiah
            function formatNumber(num) {
                return num.toString().replace(/(\d)(?=(\d{3})+(?!\d))/g, '$1,')
            }
        //
        //===============================get tafif and pajak============================ 
            function getTarifIklan(){
                var durasi = parseInt($("#<%=FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_DURASI] %>").val());
                var oidIklan = $("#<%=FrmReklameSkpdDetail.fieldNames[FrmReklameSkpdDetail.FRM_FIELD_REK_JENIS_ID] %>").val();
                var oidPeriode = $("#<%=FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_REK_PERIODE_ID]%>").val();
                var oidnStrategis = $("#<%=FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_NILAI_STRATEGIS]%>").val();
                $.ajax({
                    type        : "POST",
                    url         : "<%= approot %>/PelaporanPajakReklame",//?command=1622&oidIklan="+oidIklan+"&oidPeriode="+oidPeriode+"&oidnStrategis="+oidnStrategis,
                    data        : { "durasi"        : durasi,
                                    "command"       : "1622",
                                    "oidIklan"      : oidIklan,
                                    "oidPeriode"    : oidPeriode,
                                    "oidnStrategis" : oidnStrategis
                                  },
                    cache       : false,
                    dataType    : 'json',
                    success     : function(data){
                        $("#pajakIklan").val(""+data.tarifIklan);
                        $("#<%=FrmReklameSkpdDetail.fieldNames[FrmReklameSkpdDetail.FRM_FIELD_TARIF] %>").val(""+data.tarifIklan);
                        $("#<%=FrmReklameSkpdDetail.fieldNames[FrmReklameSkpdDetail.FRM_FIELD_NILAI_PAJAK] %>").val(""+(durasi * parseFloat(data.pajakIklan)));
                        $("#<%=FrmReklameSkpdDetail.fieldNames[FrmReklameSkpdDetail.FRM_FIELD_NILAI_PAJAK] %>_VIEW").val(""+formatNumber(durasi * parseFloat(data.pajakIklan)));
                        //alert(data.dateStart+"   ,   "+data.dateEnd); 
                    }
                }).done(function(){
                    cout_jumlah_all();
                });
            }
        //===========================end get tafif and pajak============================
        //    =========================cout jumlah pajak=============================
            $("#<%=FrmReklameSkpdDetail.fieldNames[FrmReklameSkpdDetail.FRM_FIELD_PANJANG] %>").focusout(function (){
                cout_jumlah_all()
            });
            $("#<%=FrmReklameSkpdDetail.fieldNames[FrmReklameSkpdDetail.FRM_FIELD_LEBAR] %>").focusout(function (){
                cout_jumlah_all()
            });
            $("#<%=FrmReklameSkpdDetail.fieldNames[FrmReklameSkpdDetail.FRM_FIELD_SISI] %>").focusout(function (){
                cout_jumlah_all()
            });
            $("#<%=FrmReklameSkpdDetail.fieldNames[FrmReklameSkpdDetail.FRM_FIELD_JUMLAH] %>").focusout(function (){
                cout_jumlah_all()
            });
            function cout_jumlah_all(){
                //var durasi = $("#<%=FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_DURASI] %>").val();
                var pajakIklan = parseFloat($("#<%=FrmReklameSkpdDetail.fieldNames[FrmReklameSkpdDetail.FRM_FIELD_NILAI_PAJAK] %>").val());
                var panjang = parseFloat($("#<%=FrmReklameSkpdDetail.fieldNames[FrmReklameSkpdDetail.FRM_FIELD_PANJANG] %>").val());
                var lebar = parseFloat($("#<%=FrmReklameSkpdDetail.fieldNames[FrmReklameSkpdDetail.FRM_FIELD_LEBAR] %>").val());
                var sisi = parseInt($("#<%=FrmReklameSkpdDetail.fieldNames[FrmReklameSkpdDetail.FRM_FIELD_SISI] %>").val());
                var jumlah = parseInt($("#<%=FrmReklameSkpdDetail.fieldNames[FrmReklameSkpdDetail.FRM_FIELD_JUMLAH] %>").val());

                var jumlahBayar = (nullHandler(panjang)*nullHandler(lebar)*nullHandler(sisi)*nullHandler(jumlah)*nullHandler(pajakIklan)); 
                //update pembulatan keatas
                var roundBayar = Math.ceil(jumlahBayar);
                //var roundBayar = Math.floor(jumlahBayar);
                var jumlah = $("#<%=FrmReklameSkpdDetail.fieldNames[FrmReklameSkpdDetail.FRM_FIELD_TOTAL] %>").val(roundBayar);
                $("#<%=FrmReklameSkpdDetail.fieldNames[FrmReklameSkpdDetail.FRM_FIELD_TOTAL] %>_VIEW").val(formatNumber(roundBayar));
            }
            //=====================end cout jumlah pajak=============================
            function nullHandler(data){
                if(data == "" || data == null || isNaN(data)){
                    return 0;
                }
                return data;
            }

            $(".totalvolume").focusout(function (){
                var totalVal = $(".totalvolume").val();
                var oidBadan = $("#oid_badan").val();
                var tglInput = $("#<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_TGL_INPUT]%>").val();
                var data = "command=<%=Command.POST%>&dataproses=coutvolume&totalVal="+totalVal+"&oidbadan="+oidBadan+"&tglinput="+tglInput+"";
                $.ajax({
                    type        : "POST",
                    url         : "<%= approot %>/PelaporanPajakHandler?"+data,
                    cache       : false,
                    dataType: 'json',
                    success    : function(data){
                        $("#abt_table_data").html(""+data.datatable);
                        $(".jmlpajak").val(""+data.jmlpajak);
                        $(".hrsbayar").val(""+data.jmlpajak);
                        //alert();
                    }
                });
            });
            //------------------------------------------------------------------------------------------------------------------------------
            //protect masa pajak
            ptcbulan();
            $("#<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_TAHUN_PAJAK]%>").change(function (){
                ptcbulan();
            });
            function ptcbulan(){
                var tahun = $("#<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_TAHUN_PAJAK]%>").val();
                var months = ["","Januari", "Februari", "Maret", "April", "Mei", "Juni", "Juli", "Agustus","September","Oktober", "November", "Desember"];
                var valueoption = 0;
                var val = [];
                var showoption = [];

                if (tahun < <%=nowYear%>) {
                    for(var i = 1;i<=12;i++){
                        if(i < 10){
                            showoption[i] = "<option value='0"+i+"'>"+months[i]+"</option>";
                        }else{
                            showoption[i] = "<option value='"+i+"'>"+months[i]+"</option>";
                        }
                    }
                }else{
                    var monthnow = <%= nowMonth %> -1;
                    for(var i = 1;i<=12;i++){ //for(var i = 1;i<=monthnow;i++){
                        if(i <10){
                            showoption[i] = "<option value='0"+i+"'>"+months[i]+"</option>";
                        }else{
                            showoption[i] = "<option value='"+i+"'>"+months[i]+"</option>";
                        }
                    }
                }
                var datas = showoption.toString();
                //console.log(datas);
                var dataketetapan = datas.replace(/,/g, '');
                $("#<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_MASA_PAJAK]%>").html(dataketetapan);
                var valmonth = <%= nowMonth %> -1;
                if(valmonth == 0){
                    valmonth = 12;
                }
                if(valmonth<10){
                    $("#<%=FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_MASA_PAJAK]%>").val("0"+valmonth);
                }else{
                    $("#<%=FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_MASA_PAJAK]%>").val(valmonth);
                }
            }
            //balance
            $("#hitung-balance").click(function(){
                var btsagsuran = $("#<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_JUMLAM_ANGSURAN] %>").val();
                var total = "";
                var totphutang = $("#TOTAL_PIUTANG").val().replace(/,/g, '');
                //console.log(btsagsuran);
                if(btsagsuran == ""){
                    alert("Isis Angsuran Terlebih Dahulu");
                    $("#<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_JUMLAM_ANGSURAN] %>").focus();
                }else{
                    var i;
                    for(i = 1;i<=btsagsuran;i++){
                        if($("#JUMLAM_ANGSURAN"+i).val() == ""){
                            total += "0,";
                            $("#JUMLAM_ANGSURAN"+i).val("0");
                        }else{
                            total += $("#JUMLAM_ANGSURAN"+i).val().replace(/,/g, '')+",";
                        }
                    }
                    //console.log(total);
                    $.ajax({
                        type        : "POST",
                        url         : "<%= approot %>/PelaporanPajakHandler?command=1226",
                        data        :{"jlhansur" : total,
                                      "ansuran" : btsagsuran,
                                      "totpiutang" : totphutang
                                    },
                        cache       : false,
                        success    : function(data){
                            $("#FRM_BALANCE_VAL").val(data);
                        }
                    });
                }
            });
            //jumlah angsuran angsuranfrm
            $("#<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_JUMLAM_ANGSURAN] %>").focusout(function(){
                $("#frmbalance").show();
                var btsbulan = parseInt($("#FRM_FIELD_E_MASA_PAJAK").val());
                var btsagsuran = parseInt($(this).val());
                var totphutang = $("#TOTAL_PIUTANG").val().replace(/,/g, '');
                var tahun = $("#FRM_FIELD_E_TAHUN_PAJAK").val();
                $.ajax({
                    type        : "POST",
                    url         : "<%= approot %>/PelaporanPajakHandler?command=1225",
                    data        :
                                {"mssaangsur" : btsbulan,
                                  "jmlhangsur" : btsagsuran,
                                  "totpiutang" : totphutang,
                                  "tahunnow" : tahun
                                },
                    cache       : false,
                    dataType: 'json',
                    success    : function(data){
                        var frmangsuran = data.frmdata;
                        var frmket = data.keterangan;
                        $("#angsuranfrm").html(""+frmangsuran);
                        $("#FRM_FIELD_E_KETERANGAN").val(""+frmket);
                    }
                });
            });
            //mengambil jumlah piutang
            function jmlhpiutang(){
                var idTagihan = $("#ID_TGH_ANGSUR_PARENT").val();
                //alert(data);
                $.ajax({
                    type        : "POST",
                    url         : "<%= approot %>/PelaporanPajakHandler?command=1224",
                    data        :{ "dtpiutang" : idTagihan},
                    cache       : false,
                    dataType: 'json',
                    success    : function(data){
                        var ketetapan = data.jmldenda;
                        if(ketetapan=="0"){
                            swal("", "Usaha Ini Tidak Memiliki Piutang", "info");
                            $("#btnSimpan").attr("disabled",true);
                        }
                        $("#<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_TOTAL_PIUTANG] %>").val(ketetapan);
                    }
                });
            };
            //change nama badan and disable tp-pembayaran
            $("#tp-pembayaran").attr('disabled',true);
            var data = $("#list_badan").val();
            var data2 = $("#tp-pajak").val();

            if(data == null || data == 0){
                   $("#tp-pajak").attr('disabled',true);
               }else{
                   $("#tp-pajak").attr('disabled',false);
               }

               if(data2 == null || data2 == 0){
                   $("#tp-pembayaran").attr('disabled',true);
               }else{
                   $("#tp-pembayaran").attr('disabled',false);
               }

            //memilih ketetapan
            $("#tp-pembayaran").change(function(){//on('change','.ketepanname',function (){
                ketetapanchg();
                $("#btnSimpan").attr("disabled",false);
                $("#detaikSkpdkbReklame").hide();
            });
            $("#pelaporanpajak #actionfileupload").hide();
            function ketetapanchg(){
                $("#<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_JUMLAM_OMZET] %>").removeAttr("readOnly");
                $("#<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_JUMLAM_SERVICE] %>").removeAttr("readOnly");
                $("#<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_DENDA] %>").removeAttr("readOnly");
                $("#<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_JUMLAM_OMZET]%>_ABT").removeAttr("readOnly");
                $("#<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_HARUS_DIBAYAR] %>_ABT").removeAttr("readOnly");
                $(".abtKode").hide();
                var data = "";
                var jenis = $("#tp-pajak").val();
                var ketetapan = $("#tp-pembayaran").val();
                if(ketetapan == 4){
                    $("#<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_JUMLAM_OMZET] %>").val("0");
                    $("#<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_JUMLAM_OMZET] %>").attr("readOnly",true);
                    $("#<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_JUMLAM_SERVICE] %>").val(0);
                    $("#<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_JUMLAM_SERVICE] %>").attr("readOnly",true);
                    $("#<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_DENDA] %>").val(0);
                    $("#<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_DENDA] %>").attr("readOnly",true);
                    $("#<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_JUMLAM_OMZET]%>_ABT").val(0);
                    $("#<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_JUMLAM_OMZET]%>_ABT").attr("readOnly",true);
                }
                $("#<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_HARUS_DIBAYAR] %>_ABT").val(0);
                $("#<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_HARUS_DIBAYAR] %>_ABT").attr("readonly",true);
                $("#container_iklan").hide();
                $("#divtotalpiutang").hide();
                //alert(ketetapan);
                if(jenis == <%=AppSetting.TYPE_REPORT_PHR %>){//PHR
                    //.$("#hidemenuform").hide();
                    $("#con_except_iklan").show();
                    $(".divJatuhtempo").show();
                    $(".divTanggalInpu").hide();
                    $("#actionfileupload").show();
                    if(ketetapan == <%=AppSetting.TYPE_LAPORAN_SPTPD %>){
                        data = "SPTPD";
                        $("#frmbalance").hide();
                        $("#FRM_DIFF_IN").val("02");
                        $("#angsuranfrm").hide();
                        $("#frmangsuran").hide();
                        $("#frm-totalpiutang").hide();
                        $("#hide_menu_sptpd").show();
                        $("#form-pelaporan").show();
                    }else if(ketetapan == <%=AppSetting.TYPE_LAPORAN_SKPDKB %>){
                        data = "SKPDKB";
                        $("#frmbalance").hide();
                        $("#FRM_DIFF_IN").val("03");
                        $("#angsuranfrm").hide();
                        $("#frmangsuran").hide();
                        $("#frm-totalpiutang").hide();
                        $("#hide_menu_sptpd").show();
                        $("#form-pelaporan").show();
                        $(".divJatuhtempo").hide();
                        $(".divTanggalInpu").show();
                        $("#jatuh_tempo").val("00/00/0000");
                    }else if(ketetapan == <%=AppSetting.TYPE_LAPORAN_STPD %>){
                        data = "OFFICIAL";
                        $("#FRM_DIFF_IN").val("01");
                        $("#frmbalance").show();
                        $("#angsuranfrm").show();
                        $("#frm-totalpiutang").show();
                        $("#hide_menu_sptpd").hide();
                        $("#frm-jlhangsuran").show();
                        $("#form-pelaporan").show();
                        $("#frmangsuran").show();
                        $("#divtotalpiutang").show();
                    }else if(ketetapan == <%=AppSetting.TYPE_LAPORAN_SPTPDN %>){
                        data = "SPTPN";
                        $("#frmbalance").hide();
                        $("#FRM_DIFF_IN").val("02");
                        $("#angsuranfrm").hide();
                        $("#frmangsuran").hide();
                        $("#frm-totalpiutang").hide();
                        $("#hide_menu_sptpd").show();
                        $("#form-pelaporan").show();
                    }else{
                        $("#frmbalance").hide();
                        $("#FRM_DIFF_IN").val("02");
                        $("#angsuranfrm").hide();
                        $("#frmangsuran").hide();
                        $("#frm-totalpiutang").hide();
                        $("#hide_menu_sptpd").show();
                        $("#form-pelaporan").show();
                    }
                } else if(jenis == <%=AppSetting.TYPE_REPORT_ABT %>){//ABT
                    $("#con_except_iklan").show();
                    $(".abtKode").show();
                    $("#actionfileupload").show();
                    if(ketetapan == <%=AppSetting.TYPE_LAPORAN_SKPD %>){
                        $("#frmbalance").hide();
                        $("#FRM_DIFF_IN").val("02");
                        $("#angsuranfrm").hide();
                        $("#frmangsuran").hide();
                        $("#frm-totalpiutang").hide();
                        $("#hidemenuform").show();
                        $("#form-pelaporan").show();
                    }else if(ketetapan == <%=AppSetting.TYPE_LAPORAN_SKPDN %>){
                       $("#frmbalance").hide();
                        $("#FRM_DIFF_IN").val("02");
                        $("#angsuranfrm").hide();
                        $("#frmangsuran").hide();
                        $("#frm-totalpiutang").hide();
                        $("#hidemenuform").show();
                        $("#form-pelaporan").show();
                    }else if(ketetapan == <%=AppSetting.TYPE_LAPORAN_STPD %>){
                        $("#FRM_DIFF_IN").val("01");
                        $("#frmbalance").show();
                        $("#angsuranfrm").show();
                        $("#frm-totalpiutang").show();
                        $("#hide_menu_sptpd").hide();
                        $("#frm-jlhangsuran").show();
                        $("#form-pelaporan").show();
                        $("#frmangsuran").show();
                        $("#divtotalpiutang").show();
                    }else{
                        $("#frmbalance").hide();
                        $("#FRM_DIFF_IN").val("02");
                        $("#angsuranfrm").hide();
                        $("#frmangsuran").hide();
                        $("#frm-totalpiutang").hide();
                        $("#hidemenuform").show();
                        $("#form-pelaporan").show();
                    }
                }else if(jenis == <%=AppSetting.TYPE_REPORT_PARKIR %>){//PARKIR
                    $("#con_except_iklan").show();
                    $("#actionfileupload").show();
                    if(ketetapan == <%=AppSetting.TYPE_LAPORAN_SPTPD %>){
                        data = "SPTPD";
                        $("#frmbalance").hide();
                        $("#FRM_DIFF_IN").val("02");
                        $("#angsuranfrm").hide();
                        $("#frmangsuran").hide();
                        $("#frm-totalpiutang").hide();
                        $("#hide_menu_sptpd").show();
                        $("#form-pelaporan").show();
                    }else if(ketetapan == <%=AppSetting.TYPE_LAPORAN_STPD %>){
                        data = "STPD";
                        $("#FRM_DIFF_IN").val("01");
                        $("#frmbalance").show();
                        $("#angsuranfrm").show();
                        $("#frm-totalpiutang").show();
                        $("#hide_menu_sptpd").hide();
                        $("#frm-jlhangsuran").show();
                        $("#form-pelaporan").show();
                        $("#frmangsuran").show();
                        $("#divtotalpiutang").show();
                    }else{
                        $("#frmbalance").hide();
                        $("#FRM_DIFF_IN").val("02");
                        $("#angsuranfrm").hide();
                        $("#frmangsuran").hide();
                        $("#frm-totalpiutang").hide();
                        $("#hide_menu_sptpd").show();
                        $("#form-pelaporan").show();
                    }
                    tarifParkir();
                }else if(jenis == <%=AppSetting.TYPE_REPORT_REKLAME %>){//REKLAME
                    $("#con_except_iklan").hide();
                    $("#container_iklan").hide();
                    $("#FRM_FIELD_JENIS_PERMOHONAN").val("");
                    jsnPermohonan();
                    if(ketetapan == <%=AppSetting.TYPE_LAPORAN_SPTPD %>){
                        data = "SPTPD";
                        $("#ConBaru").hide();
                        $("#ConPerpanjang").hide();
                        $("#ConTurun").hide();
                    }else if(ketetapan == <%=AppSetting.TYPE_LAPORAN_SKPD %>){
                        $("#con_except_iklan").hide();
                        $("#container_iklan").show();
                        $("#containerIklanKurangBayar").hide();

                        $("#frmbalance").hide();
                        $("#FRM_DIFF_IN").val("02");
                        $("#angsuranfrm").hide();
                        $("#frmangsuran").hide();
                        $("#frm-totalpiutang").hide();
                        $("#hide_menu_sptpd").show();
                        $("#form-pelaporan").show();
                    }else if(ketetapan == <%=AppSetting.TYPE_LAPORAN_SKPDKB %>){
                        $("#con_except_iklan").hide();
                        $("#container_iklan").hide();
                        $("#containerIklanKurangBayar").show();
                    }else if(ketetapan == <%=AppSetting.TYPE_LAPORAN_STPD %>){
                        data = "STPD";
                        $("#con_except_iklan").show();
                        $("#actionfileupload").show();
                        
                        $("#FRM_DIFF_IN").val("01");
                        $("#frmbalance").show();
                        $("#angsuranfrm").show();
                        $("#frm-totalpiutang").show();
                        $("#hide_menu_sptpd").hide();
                        $("#frm-jlhangsuran").show();
                        $("#form-pelaporan").show();
                        $("#frmangsuran").show();
                        $("#divtotalpiutang").show();
                    }else{
                        $("#con_except_iklan").hide();
                        $("#container_iklan").show();
                        $("#containerIklanKurangBayar").hide();

                        $("#frmbalance").hide();
                        $("#FRM_DIFF_IN").val("02");
                        $("#angsuranfrm").hide();
                        $("#frmangsuran").hide();
                        $("#frm-totalpiutang").hide();
                        $("#hide_menu_sptpd").show();
                        $("#form-pelaporan").show();
                    }
                }else if(jenis == <%=AppSetting.TYPE_REPORT_PENERANGAN_JALAN %>){//PENERANGAN JALAN
                    $("#con_except_iklan").show();
                    $("#actionfileupload").show();
                    $(".abtKode").hide();
                    if(ketetapan == <%=AppSetting.TYPE_LAPORAN_SPTPD %>){
                        data = "SPTPD";
                        $("#frmbalance").hide();
                        $("#FRM_DIFF_IN").val("02");
                        $("#angsuranfrm").hide();
                        $("#frmangsuran").hide();
                        $("#frm-totalpiutang").hide();
                        $("#hide_menu_sptpd").show();
                        $("#form-pelaporan").show();
                    }else if(ketetapan == <%=AppSetting.TYPE_LAPORAN_STPD %>){
                        data = "STPD";
                        $("#FRM_DIFF_IN").val("01");
                        $("#frmbalance").show();
                        $("#angsuranfrm").show();
                        $("#frm-totalpiutang").show();
                        $("#hide_menu_sptpd").hide();
                        $("#frm-jlhangsuran").show();
                        $("#form-pelaporan").show();
                        $("#frmangsuran").show();
                        $("#divtotalpiutang").show();
                    }else if(ketetapan == <%=AppSetting.TYPE_LAPORAN_SPTPDN %>){
                        data = "SPTPD";
                        $("#frmbalance").hide();
                        $("#FRM_DIFF_IN").val("02");
                        $("#angsuranfrm").hide();
                        $("#frmangsuran").hide();
                        $("#frm-totalpiutang").hide();
                        $("#hide_menu_sptpd").show();
                        $("#form-pelaporan").show();
                    }else{
                        $("#frmbalance").hide();
                        $("#FRM_DIFF_IN").val("02");
                        $("#angsuranfrm").hide();
                        $("#frmangsuran").hide();
                        $("#frm-totalpiutang").hide();
                        $("#hide_menu_sptpd").show();
                        $("#form-pelaporan").show();
                    }
                }
                $("#jenisketetapans").html(data);
            }
            function tarifParkir(){
                $.ajax({
                    type        : "POST",
                    url         : "<%= approot %>/PelaporanPajakParkir?command=<%=Command.LOAD %>&action=gettarif",
                    data        : $("#<%= FrmESPTPD.FRM_NAME_ESPTPD %>").serialize(),
                    cache	: false,
                    dataType    : 'json',
                    success     : function(data){
                        $("#FRM_FIELD_E_TARIF").val(""+data.datahtml);
                    }
                });
            }
            
            //tampil ketetapan
            tampilketetapan()
            function tampilketetapan(){
                var jenis = $("#tp-pajak").val();

                $.ajax({
                    type	    : "POST",
                    url	    : "<%= approot %>/PelaporanPajakHandler?command=1223&level="+jenis+"&pajak="+jenis,
                    cache	    : false,
                    dataType: 'json',
                    success    : function(data){
                        var ketetapan = data.aaData;
                        var datas = ketetapan.toString();
                        var dataketetapan = datas.replace(/,/g, '');
                        //alert(datanpwpd);
                        $("#tp-pembayaran").html("<option value='hide'>--select--</option>"+dataketetapan);

                    }
                });
            }
            //npwpd auto  find
            function ceknpwpd(){
                var npwpdno = $("#search").val();
                if(npwpdno == ""){
                    $(".npwpd-dropdown").hide();
                }else{
                    $.ajax({
                        type	    : "POST",
                        url	    : "<%= approot %>/PelaporanPajakHandler?command=<%=Command.AUTO_COMPLETE%>&userJnsPjk=<%=jnsPjk%>",
                        data	    :   {
                                          "npwpddata" : npwpdno
                                        },
                        cache	    : false,
                        dataType: 'json',
                        success    : function(data){
                            var npwpd = data.aaData;
                            var datas = npwpd.toString();
                            var datanpwpd = datas.replace(/,/g, '');
                            $(".npwpd-dropdown #dataAutoWp").html(""+datanpwpd);
                            $(".npwpd-dropdown").show();

                        }
                    });
                }
            }

            $(".npwpd-dropdown").on('click','.no-npwpd',function (){
                var $this = $(this);
                var npwpddata = $this.data("id");
                $("#search").val(npwpddata);
                 $(".npwpd-dropdown").hide();
            });
            ///---------------------------------------------------------------------
            function showfrom(){
                var command = $("#cmdtypelaporan").val();
                var typelaporan = $("#tp-pembayaran").val();
                $.ajax({
                      type	    : "POST",
                      url	    : "<%= approot %>/PelaporanPajakHandler",
                      data	    :   {
                                        command : command,
                                        typelaporan : typelaporan
                                        },
                      cache	    : false,
                      success    : function(data){
                         // alert(data);
                      }
                });
            }
            function cmdSearch(){

                document.frm_info.command.value="<%=Command.SEARCH%>";

                document.frm_info.action="wp-namabadan.jsp";

                document.frm_info.submit();

            }

            function cmdBadanSel(){

                var oidSelBadan = document.getElementById("list_badan").value;

                document.frm_info.id_badan.value=oidSelBadan;

                document.frm_info.action="wp-namabadan.jsp";

                document.frm_info.submit();

            }

            function cmdJenisPajak(){        
                var jenis_pajak = document.getElementById("tp-pajak").value;
                var oidSelBadan = document.getElementById("list_badan").value;

                document.frm_info.jenispajak.value=jenis_pajak;

                document.frm_info.id_badan.value=oidSelBadan;

                document.frm_info.action="wp-namabadan.jsp";

                document.frm_info.submit();

            }

        //    $("#search").focusout(function (){
        //        var npwpd = document.getElementById("search").value;
        //        cmdnpwpwd(npwpd);
        //    });
            function cmdnpwpwd(npwpd){
                document.frm_info.search.value=npwpd;

                document.frm_info.action="wp-namabadan.jsp";

                document.frm_info.submit();

            }

            function cmd(npwpd){
                document.frm_info.search.value=npwpd;

                document.frm_info.action="wp-namabadan.jsp";

                document.frm_info.submit();

            }

            $(document).ready(function(){
                formdetaildis(1);
                btnSimpanMainIklan();//save master main iklan
                btnSimpanDetail();//save master detail iklan
                btnShoeFromDetail();//show from master detail
                btnSimpanJbb();//save jbb and refres  
                btnFindKdSkpd();//find kode skpd
                btnFindKdSkpdkb();//find kode skpd make tkpdkb
                btnFindKdSkpdToTurun();//edit skpd reklame to turun
                btnPerpanjangDetail();//save update detail
                delSimpanMain();//del master main 

                $("#btnSimpanDetail").attr("disabled", "disabled");
                $(".delSimpanMain").attr("disabled", "disabled");
                $("#btnSimpanJbb").attr("disabled", "disabled");
                //
                //MODAL OPTIONS SETTING
                $("#reportSystem").modal({
                    backdrop : "static",
                    keyboard : false,
                    show : false
                });

                privilage();
                function privilage(){
                    //privilage save,edit delete
                    <%if(userSession.checkPrivG1G2ObjCommand(AppObjInfo.G1_I_TAKSU,AppObjInfo.G2_PAJAK,AppObjInfo.OBJ_PELAPORANPAJAK, AppObjInfo.COMMAND_SUBMIT) != true){
                    %> $("#<%=FrmESPTPD.FRM_NAME_ESPTPD%> #btnSimpan").remove();<%}%>
                }

                //GET PERIOD DUE DATE ON LOAD
                function loadTempo(){
                    //alert("ok");
                    var masaPajak = parseInt($("#<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_MASA_PAJAK] %>").val());
                    var tahunPajak = parseInt($("#<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_TAHUN_PAJAK] %>").val());
                    var abtKode = $("#<%=FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_OID_ABT_KODE] %>").val();
                    var months = ["Januari", "Februari", "Maret", "April", "Mei", "Juni", "Juli", "Agustus","September","Oktober", "November", "Desember"];
                    var displayMasaPajak = "";

                    var tahun = 12;
                    var persenDenda = 2;
                    var tglBatasDenda = <%=systemProperty.getValue()%>
                    var totTahun = (<%=nowYear%>-tahunPajak)*tahun;
                    //alert(totTahun);
                    var totBulan = (totTahun-masaPajak)+<%=nowMonth%>;

                    if(Number(<%=nowDate%>) < Number(tglBatasDenda)){
                        totBulan=totBulan-1;
                    }
                    var totPersenDenda = totBulan*2; 
                    //alert(totPersenDenda);

                    //get date now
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
                    }
                    if(date<10){
                        hari = "0"+date;
                    }
                    tmtDate = ""+tahun+"-"+bulann+"-"+hari;

                    if(masaPajak > 11){
                        if(abtKode == 1){

                        }else{
                            masaPajak = 0;
                            displayMasaPajak = months[0];
                            tahunPajak = tahunPajak+1;
                        }
                    }else{
                        if(abtKode == 1){

                        }else{
                            displayMasaPajak = months[masaPajak]; //months[masaPajak];
                            tahunPajak = tahunPajak;
                        }
                    }

        //            alert(masaPajak);

                    //maksimal besar denda 48%
                    if(totPersenDenda>=48){
                        totPersenDenda = 48;
                    }

                    if(abtKode == '1'){
                         //$("#jatuh_tempo_view").val("<%//Integer.valueOf(systemProperty.getValue())-1 %> "+ displayMasaPajak + " "+tahunPajak);
                        $("#jatuh_tempo_view").val(""+""+new Date(tahun,parseInt(masaPajak),0).getDate()+" "+ months[parseInt(masaPajak-1)] + " "+tahun); //$("#jatuh_tempo_view").val(""+new Date(tahunPajak,masaPajak+1,0).getDate()+" "+ displayMasaPajak + " "+tahunPajak);
                        //$("#jatuh_tempo").val("<%//Integer.valueOf(systemProperty.getValue())-1 %>/"+(masaPajak+1) + "/"+tahunPajak);
                        $("#jatuh_tempo").val(""+new Date(tahun,parseInt(masaPajak),0).getDate()+"/"+(parseInt(masaPajak)) + "/"+tahun); //$("#jatuh_tempo").val(""+new Date(tahunPajak,masaPajak+1,0).getDate()+"/"+(masaPajak+1) + "/"+tahunPajak);      
                    }else{
                        //$("#jatuh_tempo_view").val("<%//Integer.valueOf(systemProperty.getValue())-1 %> "+ displayMasaPajak + " "+tahunPajak);
                        $("#jatuh_tempo_view").val(""+new Date(tahunPajak,masaPajak+1,0).getDate()+" "+ displayMasaPajak + " "+tahunPajak); //$("#jatuh_tempo_view").val(""+new Date(tahunPajak,masaPajak+1,0).getDate()+" "+ displayMasaPajak + " "+tahunPajak);
                        //$("#jatuh_tempo").val("<%//Integer.valueOf(systemProperty.getValue())-1 %>/"+(masaPajak+1) + "/"+tahunPajak);
                        $("#jatuh_tempo").val(""+new Date(tahunPajak,masaPajak+1,0).getDate()+"/"+(masaPajak+1) + "/"+tahunPajak); //$("#jatuh_tempo").val(""+new Date(tahunPajak,masaPajak+1,0).getDate()+"/"+(masaPajak+1) + "/"+tahunPajak);

                    }

                    $("#n_denda").html(totPersenDenda);
                    $("#<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_JUMLAM_OMZET] %>").focus();
                }
                loadTempo();


                //GET PERIOD DUE DATE ON MASA PAJAK OR TAHUN CHANGED
                $(".period").change(function(){
                    loadTempo();
                    
                    var pajak = $("#tp-pajak").val();
                    if(pajak == <%=AppSetting.TYPE_REPORT_PARKIR %>){
                        tarifParkir();
                    }
                    countPajak();
                });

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



                $(".calPajak").on('focusout', function(event) {
                    var omset = parseFloat($("#<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_JUMLAM_OMZET]%>").val().replace(/,/g, ''));
                    if(isNaN(omset)){

                    }else{
                        var dataomset = formatNumber(omset);//omset.toLocaleString('en-IN');
                        $("#<%=FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_JUMLAM_OMZET]%>").val(dataomset);
                    }
                    //alert();
                });

                $(".fromatservice").on('focusout', function(event) {
                    var services = parseFloat($(<%=FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_JUMLAM_SERVICE] %>).val().replace(/,/g, ''));
                    if(isNaN(services)){

                    }else{
                        var dataservices = formatNumber(services);//services.toLocaleString('en-IN');
                        $(<%=FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_JUMLAM_SERVICE] %>).val(dataservices);
                    } 
                });
                $(".calPajak1").on('keyup', function(event) {
                    var sumPajak = 0;
                    var mustPaid = 0;
                    var omset = parseFloat($("#<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_JUMLAM_OMZET] %>").val().replace(/,/g, ''));
                    var tarif = parseFloat($("#<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_TARIF] %>").val().replace(/,/g, ''));
                    var serviceTax = parseFloat($("#<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_SERVICE_TAX] %>").val().replace(/,/g, ''));
                    var jumlahService = parseFloat($("#<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_JUMLAM_SERVICE] %>").val().replace(/,/g, ''));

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
                $(".calPajak").on('keyup', function(event) {
                    countPajak();
                });
                function countPajak(){
                    //alert("ok");
                    var sumPajak = 0;
                    var mustPaid = 0;
                    var denda = 0;
                    var omset = parseFloat($("#<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_JUMLAM_OMZET] %>").val().replace(/,/g, ''));

                    //alert(omset);
                    var tarif = parseFloat($("#<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_TARIF] %>").val());
                    var serviceTax = parseFloat($("#<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_SERVICE_TAX] %>").val());
                    var jumlahService = parseFloat($("#<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_JUMLAM_SERVICE] %>").val().replace(/,/g, ''));
                    //alert("bebsa");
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
                        serviceTax=((jumlahService*tarif)/100).toFixed(0);//awalnya isi math.round
                    }

                    if(isNaN(nDenda)){
                        nDenda=0;
                        //alert(nDenda);
                    }

                    sumPajak = ((omset*tarif)/100).toFixed(0);//awalnya isi math.round

                    /*if(isNaN(serviceTax)){
                        serviceTax=0;
                    }else{
                        jumlahService=Math.round((serviceTax*tarif));
                    }*/

                    denda = (((parseFloat(sumPajak) + parseFloat(serviceTax))*nDenda)/100).toFixed(0);//awalnya isi math.round
                    //mustPaid = ((parseFloat(sumPajak) + parseFloat(serviceTax)) + parseFloat(denda)).toFixed(2);//besrta denda
                    mustPaid = (parseFloat(sumPajak) + parseFloat(serviceTax)).toFixed(0);//besrta denda

                    //console.log(parseFloat(sumPajak)+","+parseFloat(serviceTax)+","+parseFloat(denda));
                    //alert(serviceTax+" "+sumPajak+" "+mustPaid+" "+denda);
                    //alert(denda);

                    var serviceTaxview = parseFloat(serviceTax);
                    $("#<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_SERVICE_TAX] %>").val(formatNumber(serviceTaxview));//serviceTaxview.toLocaleString('en-IN'));//alert(serviceTax);

                    var sumPajakview = parseFloat(sumPajak);
                    $("#<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_JUMLAH_PAJAK] %>").val(formatNumber(sumPajakview));//sumPajakview.toLocaleString('en-IN'));

                    var mustPaidview = parseFloat(mustPaid);
                    $("#<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_HARUS_DIBAYAR] %>").val(formatNumber(mustPaidview));//mustPaidview.toLocaleString('en-IN'));

                    var dendaview = parseFloat(denda);
                    $("#<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_DENDA] %>").val(formatNumber(dendaview));//dendaview.toLocaleString('en-IN'));
                }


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

                //SAVE DATA
                $("#btnSimpan").click(function(){
                    //console.log($("#FRM_NAME_ESPTPD").serialize());
                    //buatkan konfirmasi apakah data sudah benar
                    var dataomzet = parseFloat($("#<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_JUMLAM_OMZET] %>").val());
                    var dataservice = parseFloat($("#FRM_FIELD_E_JUMLAM_SERVICE").val());
                    var dataketerangan = $("#FRM_FIELD_E_KETERANGAN").val();
                    var fileupload = $("#fileupload").val();
                    //alert("dataomzet "+dataomzet);
                    var typein = $("#FRM_DIFF_IN").val();
                    var typePajak = $("#tp-pajak").val();
                    if(typePajak == 2){
                        dataomzet = 0;
                        dataservice = 0;
                        var abtKode = $("#<%=FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_OID_ABT_KODE] %>").val();
                        if(abtKode=='0'){
                            //alert("dataomzet 1"+dataomzet);
                            alert("Kode Abt Masih Kosong");
                            $("#<%=FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_OID_ABT_KODE] %>").focus();
                            return false;
                        }
                    }
                    if(typein == "02"){
                        if(isNaN(dataomzet)){
                            //alert("dataomzet 1"+dataomzet);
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
                    }


                    var datadibayar=$("#<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_HARUS_DIBAYAR] %>").val();
                    swal({
                      title: "Pemberitahuan",
                      text: "Apakah Anda Ingin Menyimpan Data ?",
                      icon: "info",
                      buttons: true,
                      dangerMode: true,
                    })
                    .then((willSave) => {
                      if (willSave) {
                        var error = false
                        var masaPajak = $("#<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_MASA_PAJAK] %>").val();
                        var tahunPajak = $("#<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_TAHUN_PAJAK] %>").val();
                        var comparePeriod = tahunPajak+""+masaPajak;
                        var currentPeriod = <%= Formater.formatDate(new Date(),"yyyyMM") %>;
                        var jmlhangsur = parseInt($("#JUMLAM_ANGSURAN").val);

                        //cek masa pajak harus sebelum bulan ini
        //                if(currentPeriod <= comparePeriod){
        //                    error = true;
        //                    var getErrorMessage = $("#errorMessage").html();
        //                    $("#reportMessage").html(getErrorMessage).show();
        //                    $("#reportSystem").modal("show");
        //                }
                        if(error == false){
                            $("#btnSimpan").attr({"value":"Mohon Tunggu...","disabled":true});
                            //menghilangkan koma
                            for(i = 1;i<=jmlhangsur;i++){
                                $("#JUMLAM_ANGSURAN"+i).val($("#JUMLAM_ANGSURAN"+i).val().replace(/,/g, ''));
                            }
                            $("#TOTAL_PIUTANG").val($("#FRM_FIELD_E_JUMLAM_OMZET").val().replace(/,/g, ''));
                            $("#FRM_FIELD_E_JUMLAM_OMZET").val($("#FRM_FIELD_E_JUMLAM_OMZET").val().replace(/,/g, ''));
                            $("#FRM_FIELD_E_JUMLAM_SERVICE").val($("#FRM_FIELD_E_JUMLAM_SERVICE").val().replace(/,/g, ''));
                            $("#FRM_FIELD_E_JUMLAH_PAJAK").val($("#FRM_FIELD_E_JUMLAH_PAJAK").val().replace(/,/g, ''));
                            $("#FRM_FIELD_E_SERVICE_TAX").val($("#FRM_FIELD_E_SERVICE_TAX").val().replace(/,/g, ''));
                            $("#FRM_FIELD_E_HARUS_DIBAYAR").val($("#FRM_FIELD_E_HARUS_DIBAYAR").val().replace(/,/g, ''));

                            //for abt  
                            $("#FRM_FIELD_E_JUMLAM_OMZET_ABT").val($("#FRM_FIELD_E_JUMLAM_OMZET_ABT").val().replace(/,/g, ''));
                            $("#FRM_FIELD_E_JUMLAH_PAJAK_ABT").val($("#FRM_FIELD_E_JUMLAH_PAJAK_ABT").val().replace(/,/g, ''));
                            $("#FRM_FIELD_E_HARUS_DIBAYAR_ABT").val($("#FRM_FIELD_E_HARUS_DIBAYAR_ABT").val().replace(/,/g, ''));

                            //alert($("#FRM_FIELD_E_JUMLAM_OMZET").val());
                            $.ajax({
                                  type	    : "POST",
                                  url	    : "<%= approot %>/PelaporanPajakHandler?user=<%= noNpwpd%>&username=<%=userName%>&userid=<%=userId%>&command=<%=Command.SAVE%>",
                                  data	    : $("#FRM_NAME_ESPTPD").serialize(),
                                  cache	    : false,
                                  dataType: 'json',
                                  success    : function(data){
                                      $("#btnSimpan").removeAttr("disabled").attr({"value":"Simpan"});
                                      $("#reportMessage").html(data.respon);
                                      $("#loadSystem").modal("show");
                                      $("#frm_upload_document").append(data.respon);
                                      $('#frm_upload_document').submit();
                                      //printSptLampiran();
                                      //$("#reportSystem").modal("show");
                                      $('#frm_upload_document').attr('action', "<%=approot%>/UploadDocumentWp?jenis_ass='office'&oid="+data.dataoid);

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
                    } else {
                        swal("Simpan Data Di Batalkan");
                      }
                    });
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
                $(".clearurl").click(function (){
                    //location.href="wp-namabadan.jsp?id_badan=<%=oidBadanSel%>&search=<%=noNpwpd%>";
                    location.href="wp-namabadan.jsp";
                });


                <%
                if(submitResponUpload){
                    ESPTPD listprint = new ESPTPD();
                    if(Long.parseLong(dataid)!=0){
                        Vector listget = PstESPTPD.list(0,0,"`KODE_ID_ESPTPD`="+dataid+"","");
                        listprint= (ESPTPD) listget.get(0);
                %>      printSptLampiran('<%=listprint.getENPWPD()%>','<%=listprint.getEMasaPajak() %>','<%=listprint.getETahunPajak() %>','<%=dataid %>','<%=listprint.getTypeLaporan() %>','<%=jmlhVolume%>'); 
                <%
                    }else{
                %>
                        $("#reportSystem").modal({backdrop: 'static',keyboard: false});
                        $("#reportSystem").modal("show");
                <%
                    }
                %>
                <%}%>

                function printSptLampiran(npwpd,masaPajak,tahunPajak,id_badan,kategori,jmlhVolume){
                    var lampiran = "1";

                    var parameter = npwpd + ' ' + masaPajak + ' ' + tahunPajak + ' ' + lampiran + ' '+ id_badan + ' ' +kategori +' ' + jmlhVolume;
//                    $('#map').toggle();
//                    $('#map').toggle();
//                    $('iframe').attr({"src":'<%= approot %>/<%=folder%>/autoprint.jsp?param='+parameter+''});
//                    $('#reportSPT').modal({show:true});
//                    $('#map').toggle();
                    <%
                    if(jenisPajak == AppSetting.TYPE_REPORT_REKLAME){
                    %>
                        formChooseDoc(parameter,id_badan);
                    <%
                    }else{%>
                        window.open('<%= approot %>/<%=folder%>/autoprint_newtab.jsp?param='+parameter+'&dataOidDoc=');
                        $("#reportSystem").modal({backdrop: 'static',keyboard: false});
                        $("#reportSystem").modal("show");
                    <%}
                    %>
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
                 $("#mdlPrintSelect #closeChooseDoc").click(function(){
                    $("#reportSystem").modal({backdrop: 'static',keyboard: false});
                    $("#reportSystem").modal("show");
                });
                
                

                //get tanggal now
                dateInput();
                function dateInput(){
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
                    $(".<%=FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_TGL_INPUT]%>").val(tmtDate);
                }
                $(".<%=FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_TGL_INPUT]%>").change(function (){
                    var abtKode = $("#<%=FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_OID_ABT_KODE] %>").val();
                    var dateInput = $(".<%=FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_TGL_INPUT]%>").val();
                    var dateInputSplit = dateInput.split("-");
                    var months = ["Januari", "Februari", "Maret", "April", "Mei", "Juni", "Juli", "Agustus","September","Oktober", "November", "Desember"];
                    if(abtKode == 1){
                        $("#jatuh_tempo_view").val(""+""+new Date(dateInputSplit[0],parseInt(dateInputSplit[1]),0).getDate()+" "+ months[parseInt(dateInputSplit[1]-1)] + " "+dateInputSplit[0]); //$("#jatuh_tempo_view").val(""+new Date(tahunPajak,masaPajak+1,0).getDate()+" "+ displayMasaPajak + " "+tahunPajak);
                        $("#jatuh_tempo").val(""+new Date(dateInputSplit[0],parseInt(dateInputSplit[1]),0).getDate()+"/"+(parseInt(dateInputSplit[1])) + "/"+dateInputSplit[0]); //$("     
                    }
                });
                
                //untuk check box change tanggal pasang reklame
                $("#FRM_NAME_ESPTPD #<%= FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_TGL_PASANG_REK] %>").val("<%=date%>");
                $("#FRM_NAME_ESPTPD #useTglPasang").change(function (){
//                    var checkBox = $(this);
//                    if($("#FRM_NAME_ESPTPD #useTglPasang").is(':checked')){
//                        $("#FRM_NAME_ESPTPD #<%= FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_TGL_PASANG_REK] %>").show();
//                    }else{
//                        $("#FRM_NAME_ESPTPD #<%= FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_TGL_PASANG_REK] %>").hide();
//                    }
                });
                
                $("#btndetailsearch").click(function (){
                    $("#mdlListTagihan").modal("show");
                    tblisttagihan();
                });
                //tablee
                function tblisttagihan(){
                    var badanId = $("#oid_badan").val();
                    $('#tblisttagihan').dataTable({
                        "destroy"           : true,
                        "bJQueryUI"         : true,
                        "sPaginationType"   : "full_numbers",
                        "iDisplayLength"    : 10,
                        "bProcessing"       : false,
                        "bServerSide"       : true,

                        "sAjaxSource"       : "<%= approot%>/belumBayarAjax?command=<%= Command.LOAD%>&table=6&user=<%=userId%>&badanId="+badanId+"&viewangsuran=true",
                        "aoColumns"         :   
                                            [
                                                {"sWidth" : "1%","bSearchable" : true, "bVisible" : true, "asSorting" : [ "desc" ] },
                                                {"sWidth" : "1%","bSortable" : true },//1
                                                {"sWidth" : "10%","bSortable" : true },//1
                                                {"sWidth" : "1%","bSortable" : true },//2
                                                {"sWidth" : "1%","bSortable" : true },//1
                                                {"sWidth" : "1%","bSortable" : true },//2
                                                {"sWidth" : "2%","bSortable" : true },//3
                                                {"sWidth" : "1%","bSortable" : true }//4
                                            ],
                        "initComplete": function(settings, json) {
                        },
                        "fnDrawCallback": function( oSettings ) {
                            checked();
                        }
                    });
                    $('#tblisttagihan').on( 'processing.dt', function ( e, settings, processing ) {
                        if(processing){
                            $('#tblisttagihan').hide();
                            $('#mdlListTagihan #conLoading').show();
                        }else{
                            $('#tblisttagihan').show();
                            $('#mdlListTagihan #conLoading').hide();
                        }
                    }).dataTable();
                }
                
                function checked(){
                    $(".btnCheck").click(function (){
                        $("#dataList").html("");
                        var oidPayment = $(this).val();
                        $("#ID_TGH_ANGSUR_PARENT").val(""+oidPayment);
                        jmlhpiutang();
                        $("#mdlListTagihan").modal("hide");
                    });
                }
            });
        </script>
    </body>
</html>
