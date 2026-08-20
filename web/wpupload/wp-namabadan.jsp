<%@page import="com.dimata.harisma.entity.masterdata.PstKelurahan"%>
<%@page import="com.dimata.harisma.entity.masterdata.PstKabupaten"%>
<%@page import="com.dimata.harisma.entity.masterdata.PstKecamatan"%>
<%@page import="com.dimata.harisma.entity.masterdata.Kecamatan"%>
<%@page import="com.dimata.harisma.entity.masterdata.Kelurahan"%>
<%@page import="com.dimata.harisma.entity.masterdata.Kabupaten"%>
<%@page import="com.dimata.common.entity.system.SystemProperty"%>
<%@page import="com.dimata.common.entity.system.PstSystemProperty"%>
<%@page import="com.dimata.webclient.AppSetting"%>
<%@page import="com.dimata.qdep.form.FRMQueryString"%>
<%@page import="com.dimata.gui.jsp.ControlCombo"%>
<%@page import="java.util.Calendar"%>
<%@page import="com.dimata.util.Command"%>
<%@page import="com.dimata.util.Formater"%>
<%@page import="java.util.Date"%>
<%@page import="com.dimata.wpupload.form.esptpd.FrmESPTPD"%>
<%@page import="com.dimata.wpupload.form.wpnamabadan.FrmNamaBadan"%>
<%@page import="com.dimata.wpupload.entity.esptpd.PstESPTPD"%>
<%@page import="com.dimata.wpupload.entity.wpuser.PstAppUserWP"%>
<%@page import="com.dimata.wpupload.entity.wpnamabadan.PstNamaBadan"%>
<%@page import="com.dimata.wpupload.entity.wpnamabadan.NamaBadan"%>
<%@page import="com.dimata.wpupload.entity.esptpd.ESPTPD"%>
<%@page import="java.util.Vector"%>
<%@include file="../main/javainit-wp.jsp" %>
<!DOCTYPE html>
<html lang="en">
<%
    String submitrespon = FRMQueryString.requestString(request, "submitrespon");    
    String masaPajakRespon = FRMQueryString.requestString(request, "masapajaklapor");
    String tahunPajakRespon = FRMQueryString.requestString(request, "tahunpajaklapor");
    String npwpdRespon = FRMQueryString.requestString(request, "npwpdpajaklapor");
    String messageStringRespon = FRMQueryString.requestString(request, "messageStringRespon");
    long oidBadanSel = FRMQueryString.requestLong(request, "id_badan");
    Vector listNamaBadan = new Vector(1,1);
    Vector listESPTPD = new Vector (1,1);
    
    Vector bdkab = new Vector (1,1);
    Vector bdkel = new Vector (1,1);
    Vector bdkec = new Vector (1,1);
    
    
    ESPTPD esptpd = new ESPTPD();
    NamaBadan namaBadan = new NamaBadan();
    NamaBadan listBadan = new NamaBadan();
    
    Kabupaten kabupaten = new Kabupaten();
    Kelurahan kelurahan = new Kelurahan();
    Kecamatan kecamatan = new Kecamatan();
    
    /*listNamaBadan = PstNamaBadan.listJoin(0, 0, 
	    "viewUser."+PstAppUserWP.fieldNames[PstAppUserWP.FLD_USER_ID]+"='"+ userIdWP +"'", "");*/
    listNamaBadan = PstNamaBadan.listJoin(0, 0, 
	    "viewUser."+PstAppUserWP.fieldNames[PstAppUserWP.FLD_USER_ID]+"='"+ userIdWP +"' and "+PstNamaBadan.fieldNames[PstNamaBadan.FLD_PARENT_ID]+" != '0'", "");
    
    listESPTPD = PstESPTPD.listJoin(0, 0, 
	    "viewUser."+PstAppUserWP.fieldNames[PstAppUserWP.FLD_USER_ID]+"='"+ userIdWP +"'", "");
    
    Vector badan_key = new Vector(1,1);
    Vector badan_val = new Vector(1,1); 
    badan_key.add("0");
    badan_val.add("-- Pilih --");
    
    if(listNamaBadan.size() != 0){
        for (int i = 0; i<listNamaBadan.size();i++){
            listBadan = (NamaBadan) listNamaBadan.get(i);
            badan_key.add(""+listBadan.getOID());
            badan_val.add(""+listBadan.getNbNamaBadan());
        }
    }
    
    Vector badanSelected = PstNamaBadan.list(0, 0, PstNamaBadan.fieldNames[PstNamaBadan.FLD_BADAN_ID]+"='"+oidBadanSel+"'", "");
    if(badanSelected.size() != 0){
        for (int i = 0; i<badanSelected.size();i++){
            namaBadan = (NamaBadan) badanSelected.get(0);
        }
    }
    //get kelurahan
    bdkel = PstKelurahan.list(0, 0, "`ID_KELURAHAN` = "+namaBadan.getNbKelurahan()+"", "");
    if(bdkel.size() != 0){
        for (int i = 0; i<bdkel.size();i++){
            kelurahan = (Kelurahan) bdkel.get(0);
        }
    }
    //get kecamatan 
    bdkec = PstKecamatan.list(0, 0, "`ID_KECAM` = "+namaBadan.getNbKecamatan()+"", "");
    if(bdkec.size() != 0){
        for (int i = 0; i<bdkec.size();i++){
            kecamatan = (Kecamatan) bdkec.get(0);
        }
    }
    //get kabupaten
    bdkab = PstKabupaten.list(0, 0, "`ID_KAB` = "+namaBadan.getNbKabupaten()+"", "");
    if(bdkab.size() != 0){
        for (int i = 0; i<bdkab.size();i++){
            kabupaten = (Kabupaten) bdkab.get(0);
        }
    }
    
    if(listESPTPD.size() != 0){
	esptpd = (ESPTPD) listESPTPD.get(0);
    }
    
    boolean submitResponUpload=false;
    if(submitrespon.equals("ok")){
        submitResponUpload=true;
    }
%>
  
<head>
    <meta charset="utf-8">
    <title>Pelaporan Pajak - Wajib Pajak</title>
    
    <meta name="viewport" content="width=device-width, initial-scale=1.0, maximum-scale=1.0, user-scalable=no">
    <meta name="apple-mobile-web-app-capable" content="yes">    
    <link href="../styles/wpupload/img/favicon.ico" rel="shortcut icon" />
    <link href="../styles/wpupload/css/bootstrap.min.css" rel="stylesheet">
    <link href="../styles/wpupload/css/bootstrap-responsive.min.css" rel="stylesheet">
    
    <!--<link href="http://fonts.googleapis.com/css?family=Open+Sans:400italic,600italic,400,600" rel="stylesheet">-->
    <link href="../styles/wpupload/css/font-awesome.css" rel="stylesheet">
    
    <link href="../styles/wpupload/css/style.css" rel="stylesheet">
    <style type="text/css">
        .widget{
            float:left;
            width:100%;
        }
        input, select, textarea{
            width:auto;
        }
        .container{
            width:95%;
        }
        .span6{
            width:48%;
            margin-left:1%;
        }
        .widget-content{
            padding: 20px 5px;
        }
    </style>
    
    <!-- Le HTML5 shim, for IE6-8 support of HTML5 elements -->
    <!--[if lt IE 9]>
      <script src="http://html5shim.googlecode.com/svn/trunk/html5.js"></script>
    <![endif]-->
  </head>

<body>

<div class="navbar navbar-fixed-top">
	<div class="navbar-inner">
		<%@include file="wp-fixtop.jsp" %>
	</div> <!-- /navbar-inner -->
	
</div> <!-- /navbar -->
    
<div class="subnavbar">

	<div class="subnavbar-inner">
	
		<div class="container">

			<%
			    String activeHome = "";
			    String activeNamaBadan="active";
			    String activeList="";
                            String activeNamaBadanPanduan="";
                            String activePembayaran="";
			%>
			<%@include file="wp-navbar.jsp" %>

		</div> <!-- /container -->
	
	</div> <!-- /subnavbar-inner -->

</div> <!-- /subnavbar -->
    
    
<div class="main">
	
	<div class="main-inner">

	    <div class="container">
	
	      <div class="row">	      	
	      	<div class="span6">
	      		
	      		<div class="widget">
			    <div class="widget-header">
                                <button type="button" class="btn btn-sm btn-default showhide" style="margin-left:5px;"><i class="icon icon-caret-down" style="margin-left:0px;"></i></button>
				<!--i class="icon icon-info-sign"></i--> 
				<h3>INFORMASI NAMA BADAN</h3>
			    </div>
	      			<div class="widget-content showhidecontent">
                                    <form  class="form-horizontal" name="frm_info" id="frm_info" method="post">
					<input type="hidden" name="command" value="<%= Command.SEARCH %>">
                                        <input type="hidden" name="id_badan" value=""<%= oidBadanSel%>">
					<input type="hidden" name="approot" value="<%= approot %>">
                                        <div class="form-horizontal">
                                            <div class="control-group">
                                                <label class="control-label" >Pilih Badan</label>
                                                <div class="controls">
                                                    <%= ControlCombo.draw("list_badan",null, ""+oidBadanSel, badan_key, badan_val, "onchange='javascript:cmdBadanSel()'", "span4") %>
                                                </div>
                                            </div> <!-- /control-group-NPWPD -->
                                            <hr>
                                            <div class="control-group">

                                                <label class="control-label" for="<%= FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_NPWPD] %>">No NPWPD</label>
                                                <div class="controls">
                                                    <input type="text" id="<%= FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_NPWPD] %>" name="<%= FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_NPWPD] %>" class="span4" value="<%= namaBadan.getNbNPWPD() %>" readonly="readonly">
                                                </div>
                                            </div> <!-- /control-group-NPWPD -->

                                            <div class="control-group">

                                                <label class="control-label" for="<%= FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_NAMA] %>">Nama Wajib Pajak</label>
                                                <div class="controls">
                                                    <input type="text" id="<%= FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_NAMA] %>" name="<%= FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_NAMA] %>" class="span4" value="<%= namaBadan.getNbNama()%>" readonly="readonly">
                                                </div>
                                            </div> <!-- /control-group-nama-wajib-pajak -->

                                            <div class="control-group">

                                                <label class="control-label" for="<%= FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_NAMA_BADAN] %>">Nama Badan</label>
                                                <div class="controls">
                                                    <input type="text" id="<%= FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_NAMA_BADAN] %>" name="<%= FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_NAMA_BADAN] %>" class="span4" value="<%= namaBadan.getNbNamaBadan()%>" readonly="readonly">
                                                </div>
                                            </div> <!-- /control-group-nama-badan -->

                                            <div class="control-group">

                                                <label class="control-label" for="<%= FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_ALAMAT] %>">Alamat</label>
                                                <div class="controls">
                                                    <input type="text" id="<%= FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_ALAMAT] %>" name="<%= FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_ALAMAT] %>" class="span4" value="<%= namaBadan.getNbAlamat()%>" readonly="readonly">
                                                </div>
                                            </div> <!-- /control-group-alamat -->

                                            <div class="control-group">

                                                <label class="control-label" for="<%= FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_KELURAHAN] %>">Kelurahan</label>
                                                <div class="controls">
                                                    <input type="text" id="<%= FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_KELURAHAN] %>" name="<%= FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_KELURAHAN] %>" class="span4"  value="<%= kelurahan.getNmKelurahan() %>" readonly="readonly">
                                                </div>
                                            </div> <!-- /control-group-kelurahan -->

                                            <div class="control-group">

                                                <label class="control-label" for="<%= FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_KECAMATAN] %>">Kecamatan</label>
                                                <div class="controls">
                                                    <input type="text" id="<%= FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_KECAMATAN] %>" name="<%= FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_KECAMATAN] %>" class="span4" value="<%= kecamatan.getNmKecamatan() %>" readonly="readonly">
                                                </div>
                                            </div> <!-- /control-group-kecamatan -->

                                            <div class="control-group">

                                                <label class="control-label" for="<%= FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_KABUPATEN] %>">Kabupaten</label>
                                                <div class="controls">
                                                    <input type="text" id="<%= FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_KABUPATEN] %>" name="<%= FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_KABUPATEN] %>" class="span4" value="<%= kabupaten.getNmKabupaten() %>" readonly="readonly">
                                                </div>
                                            </div> <!-- /control-group-kabupaten -->

                                            <!--<div class="control-group">
                                                <label class="control-label" for="<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_TGL_REKAM] %>">Tanggal</label>
                                                <div class="controls">
                                                    <input type="text" id="<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_TGL_REKAM] %>" name="<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_TGL_REKAM] %>" class="span4" value="<%= Formater.formatDate(new Date(), "yyyy-MM-dd")%>" readonly="readonly">
                                                </div>
                                            </div> <!-- /control-group-tgl rekam -->

                                            <!--<div class="control-group">

                                                <label class="control-label" for="<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_ID_REKAM] %>">User ID Rekam</label>
                                                <div class="controls">
                                                    <input type="text" id="<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_ID_REKAM] %>" name="<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_ID_REKAM] %>" class="span4" value="<%= namaBadan.getNbUserId()%>" readonly="readonly">
                                                </div>
                                            </div> <!-- /control-group-tgl rekam -->
                                        </div>
                                    </form>
                                </div> <!-- /widget-content -->
		      		
	      		</div> <!-- /widget -->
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
      		</div> <!-- /span6 -->
		
		<div class="span6">
	      		
	      		<div class="widget">
			    <div class="widget-header">
                                <button type="button" class="btn btn-sm btn-default showhide" style="margin-left:5px;"><i class="icon icon-caret-down" style="margin-left:0px;"></i></button>
				<!--i class="icon icon-reorder"></i--> 
				<h3>PELAPORAN PAJAK</h3>
			    </div>
                            <div class="widget-content showhidecontent" id="pelaporanpajak" style="">
				    <form  class="form-horizontal" id="<%= FrmESPTPD.FRM_NAME_ESPTPD %>" method="post">
					<input type="hidden" name="<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_NPWPD] %>" value="<%= namaBadan.getNbNPWPD() %>">
					<input type="hidden" name="command" value="<%= Command.SAVE %>">
                                        <input type="hidden" name="FRM_EMAIL" value="<%= namaBadan.getNemail() %>">
                                        <input type="hidden" name="REQUEST_FRM_EMAIL" value="true">
                                        <input type="hidden" name="FRM_DIFF_IN" id="FRM_DIFF_IN" value="04">
					<input type="hidden" name="<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_NIP_REKAM] %>" value="<%= oidBadanSel %>">
                                        <input type="hidden" name="<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_ID_NAMA_BADAN] %>" value="<%= oidBadanSel %>">
					<input type="hidden" name="<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_NIP_UBAH] %>" value="<%= namaBadan.getNbNip() %>">
					<input type="hidden" name="<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_ID_REKAM] %>" value="<%= namaBadan.getNbUserId() %>">
					<input type="hidden" name="<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_ID_UBAH] %>" value="<%= namaBadan.getNbUserId() %>">   
					<input type="hidden" name="<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_KODE_PAJAK] %>" value="<%= namaBadan.getNbJenisUsaha()%>">
					<input type="hidden" name="<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_NO_REKENING] %>" value="<%= namaBadan.getNbKDJenisWP()%>">
					<input type="hidden" name="<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_NO_SUBREKENING] %>" value="<%= namaBadan.getNoSubRekening()%>">
					<input type="hidden" name="<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_KODE_LOKASI] %>" id="<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_KODE_LOKASI] %>" value="<%=namaBadan.getKdLokasi()%>">
                                        <input type="hidden" name="<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_TYPE_PAJAK] %>" value="<%=AppSetting.TYPE_REPORT_PHR %>">
                                        <input type="hidden" name="<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_TYPE_LAPORAN] %>" value="<%=AppSetting.TYPE_LAPORAN_SPTPD %>">
					<input type="hidden" name="approot" value="<%= approot %>">
					<div class="control-group">

					    <label class="control-label" for="<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_NO_SPTPD] %>">No SPTPD</label>
					    <div class="controls">
						<input type="text" id="<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_NO_SPTPD] %>" name="<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_NO_SPTPD] %>" class="span4" required="required" disabled="true" placeholder="Otomatis">
					    </div>
					</div> <!-- /control-group-NPWPD -->
					    
					<div class="control-group">

					    <label class="control-label" for="<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_MASA_PAJAK] %>">Masa Pajak</label>
					    <div class="controls" id="target-1">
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
						%>
						<%= ControlCombo.drawBootsratap(FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_MASA_PAJAK], null, monthDisplay, month_key, month_value, "required='required'", "span4 period") %>
					    </div>
					</div> <!-- /control-group-masa-pajak -->
					
					<div class="control-group" id="target-2">

					    <label class="control-label" for="<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_TAHUN_PAJAK] %>">Tahun</label>
					    <div class="controls">
						<%
						    Vector years_key = new Vector(1,1);
						    Vector years_value = new Vector(1,1);
						    for(int i=currentYear-5;i<=currentYear;i++){
							years_key.add(""+i);
							years_value.add(""+i);
						    }
						%>
						<%= ControlCombo.drawBootsratap(FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_TAHUN_PAJAK], null, String.valueOf(currentYear), years_key, years_value, "required='required'", "span4 period") %>
					    </div>
					</div> <!-- /control-group-tahun-pajak -->
					
					<div class="control-group" id="target-3">

					    <label class="control-label" for="<%= "jatuh_tempo" %>">Tanggal Jatuh Tempo</label>
					    <div class="controls">
						<input type="text" id="<%= "jatuh_tempo" %>" name="<%= "jatuh_tempo" %>" class="span4" readonly="readonly" required="required">
					    </div>
					</div> <!-- /control-group-jatuh-tempo -->
					
					<div class="control-group" id="target-4">
					    <label class="control-label" for="<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_JUMLAM_OMZET] %>">Jumlah Omset</label>
					    <div class="controls">
                                                <input type="text" id="<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_JUMLAM_OMZET] %>" name="<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_JUMLAM_OMZET] %>" class="span4 calPajak inputform" >
					    </div>
					</div> <!-- /control-group-jumlah-omzet -->
                                        <!-- jumlah service -->
                                        <div class="control-group" id="target-5">
					    <label class="control-label" for="<%=FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_JUMLAM_SERVICE] %>">Jumlah Service</label>
					    <div class="controls">
						<input type="text" id="<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_JUMLAM_SERVICE] %>" name="<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_JUMLAM_SERVICE] %>" class="span4 calPajak fromatservice inputform" >
					    </div>
					</div>
					<div class="control-group" id="target-6">

					    <label class="control-label" for="<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_TARIF] %>">Tarif (%)</label>
					    <div class="controls">
						<input type="text" id="<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_TARIF] %>" name="<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_TARIF] %>" class="span4 calPajak" required="required" value="<%= namaBadan.getNbTarif() %>" readonly="readonly">
					    </div>
					</div> <!-- /control-group-tarif -->
                                        
					<div class="control-group" id="target-7">

					    <label class="control-label" for="<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_JUMLAH_PAJAK] %>">Jumlah Pajak</label>
					    <div class="controls">
						<input type="text" id="<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_JUMLAH_PAJAK] %>" name="<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_JUMLAH_PAJAK] %>" class="span4 calPajak" required="required" value="0" readonly='readonly'>
					    </div>
					</div> <!-- /control-group-jumlah-pajak -->
					
					<div class="control-group" id="target-8">

					    <label class="control-label" for="<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_SERVICE_TAX] %>">Service Tax</label>
					    <div class="controls">
						<input type="text" id="<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_SERVICE_TAX] %>" name="<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_SERVICE_TAX] %>" class="span4 calPajak" required="required" value="0" readonly="readonly">
					    </div>
					</div> <!-- /control-group-tgl rekam -->
                                        
                                        <div class="control-group" id="target-9">
                                            <label class="control-label" for="<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_DENDA] %>">Denda (<b><span id="n_denda" name="n_denda"></span>%</b>)</label>
					    <div class="controls">
						<input type="text" id="<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_DENDA] %>" name="<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_DENDA] %>" class="span4" required="required" readonly='readonly'>
					    </div>
                                        </div>
					
					<div class="control-group" id="target-10">

					    <label class="control-label" for="<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_HARUS_DIBAYAR] %>">Harus Dibayar</label>
					    <div class="controls">
						<input type="text" id="<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_HARUS_DIBAYAR] %>" name="<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_HARUS_DIBAYAR] %>" class="span4" required="required" readonly='readonly'>
					    </div>
					</div> <!-- /control-group-tgl rekam -->
					
					<div class="control-group" id="target-11">
					    <label class="control-label" for="<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_KETERANGAN] %>">Keterangan</label>
					    <div class="controls">
						<textarea id="<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_KETERANGAN] %>" name="<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_KETERANGAN] %>" class="span4 inputform"  ></textarea>
					    </div>
                                        </div>
				    </form>
                                            
                                    <form id="frm_upload_document" class="form-horizontal" method = "post" action="<%=approot%>/UploadDocumentWp?jenis_ass='user'" enctype = "multipart/form-data">    
					<div class="control-group" id="target-11">
                                            <label class="control-label" for="<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_KETERANGAN] %>">Upload Dokument <br>(pdf, jpg, jpeg, xls, xlsx) </label>
					    <div class="controls">
						<input type = "file" name = "file" size = "50" id="fileupload" />
					    </div>
                                        </div>
                                    </form>       
                                    
                                    <div class="control-group" id="target-11">
                                        <div class="controls" style="margin-right: 10px">
						<input type="button" value="Simpan" class="btn btn-success pull-right" id="btnSimpan">
					    </div>
					</div> <!-- /control-grou-keterangan -->
		      		</div> <!-- /widget-content -->
		      		
	      		</div> <!-- /widget -->
	      		
      		</div> <!-- /span6 -->
	      </div> <!-- /row -->
	    </div> <!-- /container -->
	</div> <!-- /main-inner -->
</div> <!-- /main -->
<div class="footer">
	
	<div class="footer-inner">
		
		<div class="container">
			
		    <%@include file="wp-footer.jsp" %>
    		
		</div> <!-- /container -->
		
	</div> <!-- /footer-inner -->
	
</div> <!-- /footer -->
    

<!-- Le javascript
================================================== -->
<!-- Placed at the end of the document so the pages load faster -->
<script src="../styles/wpupload/js/jquery-1.7.2.min.js"></script>
<script src="../styles/sweetalert.js"></script>
<script src="../styles/wpupload/js/bootstrap.js"></script>
<!--get batas denda--> 
<% 
    SystemProperty systemProperty = new SystemProperty();
    Vector listViewSysProp = PstSystemProperty.list(0, 0, "`SYSPROP_ID`=504404721012714166", ""); 
    systemProperty = (SystemProperty) listViewSysProp.get(0);
%>
<script type="text/javascript">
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
            for(var i = 1;i<=monthnow;i++){
                if(monthnow<10){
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
        if(valmonth<10){
            $("#<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_MASA_PAJAK]%>").val("0"+valmonth);
        }else{
            $("#<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_MASA_PAJAK]%>").val(valmonth);
        }
    }
    //$("#<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_TARIF] %>").val("10.0");
    function cmdBadanSel(){
        
        var oidSelBadan = document.getElementById("list_badan").value;
        //alert(oidSelBadan);

        document.frm_info.command.val="<%=Command.SEARCH%>";
        
        document.frm_info.id_badan.value=oidSelBadan;

        document.frm_info.action="wp-namabadan.jsp";

        document.frm_info.submit();

    }
    
    $(document).ready(function(){
	//cange nama badan
//        $("#list_badan").change(function (){
//            $("#pelaporanpajak").show();
//        });
        
	//MODAL OPTIONS SETTING
	$("#reportSystem").modal({
	    backdrop : "static",
	    keyboard : false,
	    show : false
	});
         
	//GET PERIOD DUE DATE ON LOAD
	function loadTempo(){
	    var masaPajak = parseInt($("#<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_MASA_PAJAK] %>").val());
	    var tahunPajak = parseInt($("#<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_TAHUN_PAJAK] %>").val());
	    var months = ["Januari", "Februari", "Maret", "April", "Mei", "Juni", "Juli", "Agustus","September","Oktober", "November", "Desember"];
	    var displayMasaPajak = "";
            //alert(masaPajak+" - "+tahunPajak)
            
            var tahun = 12;
            var persenDenda = 2;
            var tglBatasDenda = <%=systemProperty.getValue()%>;
            var totTahun = (<%=nowYear%>-tahunPajak)*tahun;
            //alert(totTahun);
            var totBulan = (totTahun-masaPajak)+<%=nowMonth%>;
                        
            if(Number(<%=nowDate%>) < Number(tglBatasDenda)){
                totBulan=totBulan-1;
            }
            var totPersenDenda = totBulan*2; 
            //alert(totPersenDenda);
            
	    if(masaPajak > 11){
		displayMasaPajak = months[0];
		tahunPajak = tahunPajak+1;
	    }else{
		displayMasaPajak = months[masaPajak];
		tahunPajak = tahunPajak;
	    }
            
	    $("#jatuh_tempo").val("<%= Integer.valueOf(systemProperty.getValue())-1 %> "+ displayMasaPajak + " "+tahunPajak);
            $("#n_denda").html(totPersenDenda);
            $("#<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_JUMLAM_OMZET] %>").focus();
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
        
	//CALCULATION AMOUNT OF PAJAK focusout 
        //fromat nuber rupiah
        $(".calPajak").on('focusout', function(event) {
            var omset = parseFloat($("#<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_JUMLAM_OMZET] %>").val().replace(/,/g, ''));
            if(isNaN(omset)){
                
            }else{
                var dataomset = omset.toLocaleString();
                $("#<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_JUMLAM_OMZET] %>").val(dataomset);
            }
        });
        
        $(".fromatservice").on('focusout', function(event) {
            var services = parseFloat($(<%=FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_JUMLAM_SERVICE] %>).val().replace(/,/g, ''));
            if(isNaN(services)){
                
            }else{
                var dataservices = services.toLocaleString();
                $(<%=FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_JUMLAM_SERVICE] %>).val(dataservices);
            } 
        });
        
	$(".calPajak").on('keyup', function(event) {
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
                serviceTax=((jumlahService*tarif)/100).toFixed(2);//awalnya isi math.round
            }
            
            if(isNaN(nDenda)){
                nDenda=0;
                //alert(nDenda);
            }
            
	    sumPajak = ((omset*tarif)/100).toFixed(2);//awalnya isi math.round
            
            /*if(isNaN(serviceTax)){
                serviceTax=0;
            }else{
                jumlahService=Math.round((serviceTax*tarif));
            }*/
            denda = (((parseFloat(sumPajak) + parseFloat(serviceTax))*nDenda)/100).toFixed(2);//awalnya isi math.round
            
	    mustPaid = ((parseFloat(sumPajak) + parseFloat(serviceTax)) + parseFloat(denda)).toFixed(2);//awalnya isi math.round
            
            //console.log(parseFloat(sumPajak)+","+parseFloat(serviceTax)+","+parseFloat(denda));
            //alert(serviceTax+" "+sumPajak+" "+mustPaid+" "+denda);
            //alert(denda);
            
            var serviceTaxview = parseFloat(serviceTax);
	    $("#<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_SERVICE_TAX] %>").val(serviceTaxview.toLocaleString());//alert(serviceTax);
            
            var sumPajakview = parseFloat(sumPajak);
	    $("#<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_JUMLAH_PAJAK] %>").val(sumPajakview.toLocaleString());
            
            var mustPaidview = parseFloat(mustPaid);
	    $("#<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_HARUS_DIBAYAR] %>").val(mustPaidview.toLocaleString());
            
            var dendaview = parseFloat(denda);
            $("#<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_DENDA] %>").val(dendaview.toLocaleString());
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
	
	//SAVE DATA
	$("#btnSimpan").click(function(){
            //buatkan konfirmasi apakah data sudah benar
            var dataomzet = parseFloat($("#<%= FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_JUMLAM_OMZET] %>").val());
            var dataservice = parseFloat($("#FRM_FIELD_E_JUMLAM_SERVICE").val());
            var dataketerangan = $("#FRM_FIELD_E_KETERANGAN").val();
            var fileupload = $("#fileupload").val();
            //alert("dataomzet "+dataomzet);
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

                if(currentPeriod <= comparePeriod){
                    error = true;
                    var getErrorMessage = $("#errorMessage").html();
                    $("#reportMessage").html(getErrorMessage).show();
                    $("#reportSystem").modal("show");
                }
                if(error == false){
                    $("#btnSimpan").attr({"value":"Mohon Tunggu...","disabled":true});
                    
                    $("#TOTAL_PIUTANG").val($("#FRM_FIELD_E_JUMLAM_OMZET").val().replace(/,/g, ''));
                    $("#FRM_FIELD_E_JUMLAM_OMZET").val($("#FRM_FIELD_E_JUMLAM_OMZET").val().replace(/,/g, ''));
                    $("#FRM_FIELD_E_JUMLAM_SERVICE").val($("#FRM_FIELD_E_JUMLAM_SERVICE").val().replace(/,/g, ''));
                    $("#FRM_FIELD_E_JUMLAH_PAJAK").val($("#FRM_FIELD_E_JUMLAH_PAJAK").val().replace(/,/g, ''));
                    $("#FRM_FIELD_E_SERVICE_TAX").val($("#FRM_FIELD_E_SERVICE_TAX").val().replace(/,/g, ''));
                    $("#FRM_FIELD_E_HARUS_DIBAYAR").val($("#FRM_FIELD_E_HARUS_DIBAYAR").val().replace(/,/g, ''));
                                    
                    $.ajax({
                          type	    : "POST",
                          url	    : "<%= approot %>/PelaporanPajakHandler?user=<%= userIdWP%>",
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
            }else {
                swal("Simpan Data Di Batalkan");
                }
            });  
	    return false;
	});
        $("#reportMessage").html(data).show();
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
    });
</script>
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
		<button type="button" class="close" data-dismiss="modal" aria-hidden="true">&times;</button>
		<h4 class="modal-title">INFORMASI</h4>
	    </div>
	    <div class="modal-body">
		<div id="reportMessage"></div>
                <%if(submitrespon.equals("ok") && !messageStringRespon.equals("EXIST")){%>
                    <h3 class='alert alert-success'><i class='icon icon-ok'></i> Berhasil Menyimpan Laporan Pajak</h3><p>
                    Laporan pajak anda dengan masa pajak bulan <b><%=masaPajakRespon%></b> dan tahun pajak <b><%=tahunPajakRespon%></b> berhasil disimpan<br><br>
                    Daftar laporan pajak anda dapat dilihat pada halaman <b><a href="<%=approot%>/wpupload/wp-listlaporan.jsp">Daftar Pelaporan Pajak</a></b>
                <%}else if (submitrespon.equals("ok") && messageStringRespon.equals("EXIST")) {%>
                    <h3 class='alert alert-error'><i class='icon icon-warning-sign'></i> Gagal Menyimpan Laporan Pajak</h3>
		    <p>
			Laporan pajak anda dengan masa pajak bulan  <b><%=masaPajakRespon%></b> dan tahun pajak <b><%=tahunPajakRespon%></b> sudah ada, mohon cek kembali laporan pajak anda<br><br>
			Daftar laporan pajak anda dapat dilihat pada halaman <b><a href="<%=approot%>/wpupload/wp-listlaporan.jsp">Daftar Pelaporan Pajak</a></b>
		    </p>
		    <input type='hidden' name='messageString' value='"+msgString+"' id='msgString'>
                <%}else{%>
                    <h3 class='alert alert-error'><i class='icon icon-warning-sign'></i> Gagal Menyimpan Laporan Pajak</h3>
                    <p>
                        Tidak bisa menyimpan laporan pajak anda pada periode berjalan dan periode kedepan<br>
                    </p>
                <%}%>
	    </div>
	    <div class="modal-footer">
		<button type="button" data-dismiss="modal" class="btn btn-danger">Tutup</button>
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
            
<script>
    <%if(submitResponUpload){%>
         $("#reportSystem").modal("show");
    <%}%>
</script>
<script src="../styles/wpupload/js/base.js"></script>

  </body>
</html>
