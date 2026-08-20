/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.dimata.wpupload.ajax;

import com.dimata.common.entity.system.PstSystemProperty;
import com.dimata.common.entity.system.SystemProperty;
import com.dimata.dtaxintegration.entity.payment.PaymentPhr;
import com.dimata.dtaxintegration.entity.payment.PaymentPhrforOpenPhr;
import com.dimata.dtaxintegration.entity.payment.PstPaymentPhrforOpenPhr;
import com.dimata.gui.jsp.ControlCombo;
import com.dimata.gui.jsp.ControlLine;
import com.dimata.gui.jsp.ControlList;
import com.dimata.qdep.form.FRMMessage;
import com.dimata.qdep.form.FRMQueryString;
import com.dimata.saras.entity.admin.AppUser;
import com.dimata.saras.entity.admin.PstAppUser;
import com.dimata.util.Command;
import com.dimata.util.Formater;
import com.dimata.webclient.AppSetting;
import com.dimata.wpupload.email.Email;
import com.dimata.wpupload.email.PstEmail;
import com.dimata.wpupload.email.emailconf;
import com.dimata.wpupload.entity.compareesptpd.CompareEsptpd;
import com.dimata.wpupload.entity.compareesptpd.PstCompareEsptpd;
import com.dimata.wpupload.entity.esptpd.ESPTPD;
import com.dimata.wpupload.entity.esptpd.PstESPTPD;
import static com.dimata.wpupload.entity.esptpd.PstESPTPD.TBL_ESPTPD;
import com.dimata.wpupload.entity.esptpd.PstViewNpwpd;
import com.dimata.wpupload.entity.wpnamabadan.NamaBadan;
import com.dimata.wpupload.entity.wpuser.PstAppUserWP;
import com.dimata.wpupload.entity.esptpd.ViewAllSimpatda;
import com.dimata.wpupload.entity.esptpd.PstViewAllSimpatda;
import com.dimata.wpupload.entity.esptpd.PstViewBelumBayar;
import com.dimata.wpupload.entity.esptpd.PstViewDenda;
import com.dimata.wpupload.entity.esptpd.PstHitungPiutang;
import com.dimata.wpupload.entity.esptpd.PstViewJenisKetetapan;
import com.dimata.wpupload.entity.esptpd.PstViewPembayaran;
import com.dimata.wpupload.entity.esptpd.ViewPembayaranSimpatda;
import com.dimata.wpupload.entity.esptpd.PstViewPembayaranSimpatda;
import com.dimata.wpupload.entity.esptpd.PstViewSudahBayar;
import com.dimata.wpupload.entity.esptpd.ViewBelumBayar;
import com.dimata.wpupload.entity.esptpd.ViewDenda;
import com.dimata.wpupload.entity.esptpd.ViewJenisKetetapan;
import com.dimata.wpupload.entity.esptpd.ViewNpwpd;
import com.dimata.wpupload.entity.esptpd.ViewPembayaran;
import com.dimata.wpupload.entity.esptpd.ViewSudahBayar;
import com.dimata.wpupload.entity.esptpd.hitungDenda;
import com.dimata.wpupload.entity.esptpd.updateDenda;
import com.dimata.wpupload.entity.history.History;
import com.dimata.wpupload.entity.history.PstHistory;
import com.dimata.wpupload.entity.piutang.Piutang;
import com.dimata.wpupload.entity.wpnamabadan.PstNamaBadan;
import com.dimata.wpupload.entity.wpnamabadan.PstSubjenisusaha;
import com.dimata.wpupload.entity.wpnamabadan.Subjenisusaha;
import com.dimata.wpupload.form.esptpd.CtrlESPTPD;
import com.dimata.wpupload.form.esptpd.FrmESPTPD;
import com.dimata.wpupload.form.wpnamabadan.FrmNamaBadan;
import com.dimata.wpupload.logoffice.log_office;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Calendar;
import java.util.Date;
import java.util.Vector;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/**
 *
 * @author Ardiadi 7agustus2019)
 */
public class oldPelaporanPajakHandler extends HttpServlet {
    
    private String searchTerm;
    private String colName;
    private int colOrder;
    private String dir;
    private int start;
    private int amount;
    private updateDenda updatedenda;
    private SystemProperty  systemProperty;
    
    private String[] indoMonth = {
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
	    "Desember"
	};

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
	    throws ServletException, IOException {
	response.setContentType("text/html;charset=UTF-8");
	
	
	//GET REQUEST
	int iCommand = FRMQueryString.requestCommand(request);
        
        
        
	String masaPajak = FRMQueryString.requestString(request, FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_MASA_PAJAK]);
	String tahunPajak = FRMQueryString.requestString(request, FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_TAHUN_PAJAK]);
        String npwpdpelapor = FRMQueryString.requestString(request, FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_NPWPD]);
	String npwpdId = FRMQueryString.requestString(request, "user");
        String kodeId = FRMQueryString.requestString(request, "kodeId");
        String bulan = FRMQueryString.requestString(request, "bulanwp");
        String dtpiutang = request.getParameter("dtpiutang");
        String typein = FRMQueryString.requestString(request, "FRM_DIFF_IN");
        String user = FRMQueryString.requestString(request,"username");
        String userid = FRMQueryString.requestString(request,"userid");
        String kategoriblmbayar = FRMQueryString.requestString(request,"kategori");
        
        
	int comparePeriod = 0;
        
        // start 201900523 - dedy
        if(iCommand == Command.LIST && !kodeId.equals(null)){
            try {
                Vector listESPTPD = PstESPTPD.list(0, 0, "KODE_ID_ESPTPD='"+kodeId+"'", "");
                if(listESPTPD.size()>0){
                    try{
                        ESPTPD entSPTPD = (ESPTPD)listESPTPD.get(0);
                        entSPTPD.setOID(Long.valueOf(kodeId));
                        entSPTPD.setStatusDoc(1);
                        long oid = PstESPTPD.updateStatusDoc(entSPTPD);
                        
                    }catch(Exception ec){
                        
                    }
                }
            } catch (Exception exc) {
            }
            
        }
        // end 201900523 - dedy
        else if(iCommand == 2321){//cek massa pajak
            JSONObject result = new JSONObject();
            result = cekmasapajak(request, response, Long.parseLong(kodeId),bulan,kategoriblmbayar);
            response.getWriter().print(result);
        }else if(iCommand == Command.UPDATE_DENDA){//update denda
            JSONObject result = new JSONObject();
            result = updatedendaauto(request, response, user, userid);
            response.getWriter().print(result);
        }else if(iCommand == Command.AUTO_COMPLETE){//search npwpd
            JSONObject result = new JSONObject();
            String npwpd = request.getParameter("npwpddata");
            result = listViewNpwpd(request,response,npwpdconvert(npwpd));
            response.getWriter().print(result);
        }
        else if(iCommand == 1223){//tampil jenis ketetapan
            JSONObject result = new JSONObject();
            String level = request.getParameter("level");
            result = listJenisKetetapan(request, response,level);
            response.getWriter().print(result);
        }else if(iCommand == 1224){//mengambil jumlah piutang
            JSONObject result = new JSONObject();
            result = listPiuatng(request, response,dtpiutang);
            response.getWriter().print(result);
        }else if(iCommand == 1225){//membuat form pada official
            JSONObject result = new JSONObject();
            JSONArray array = new JSONArray();JSONArray array2 = new JSONArray();
            JSONObject resultfnhs = new JSONObject();
            String pattern = "#.##";
            DecimalFormat decimalFormat = new DecimalFormat(pattern);
            
            
            int massaangsur = Integer.parseInt(request.getParameter("mssaangsur"));
            int massaangsurbln = massaangsur;
            int jmlhangsur = Integer.valueOf(request.getParameter("jmlhangsur"));
            int tahunnow = Integer.valueOf(request.getParameter("tahunnow"));
            
            double totpiutang = (Double.valueOf(request.getParameter("totpiutang"))/jmlhangsur);
            String beforeutang = decimalFormat.format(totpiutang);
            String strArray[] = beforeutang.split(",");
            String afterutang = "";
            for(int i=0; i < strArray.length; i++){
                afterutang += strArray[i];
            }
            
            String frm = "";
            String ket = "angsuran pada bulan ";
            
            
            for(int k = 1;k <= jmlhangsur;k++){
                frm +="<div class='control-group' >";
                frm +="<label class='control-label' for='"+FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_FRMANGSUR] +""+k+"'>Angsuran "+k+"</label>";
                frm +="<div class='controls'>";
                if(massaangsur>=12){
                    massaangsur = 0;
                    ket +=""+indoMonth[11]+",";
                    massaangsurbln = 0; 
                    frm +="<input value='"+tahunnow+"' type='hidden' id='FRM_TAHUN_ANGSUR"+k+"' name='FRM_TAHUN_ANGSUR"+k+"' class='span4' >";
                    frm +="<input value='12' type='hidden' id='FRM_BULAN_ANGSUR"+k+"' name='FRM_BULAN_ANGSUR"+k+"' class='span4' >";
                    tahunnow = tahunnow+1;
                }else{
                    if(massaangsurbln>=12){
                        frm +="<input value='"+tahunnow+"' type='hidden' id='FRM_TAHUN_ANGSUR"+k+"' name='FRM_TAHUN_ANGSUR"+k+"' class='span4' >";
                        frm +="<input value='"+massaangsurbln+"' type='hidden' id='FRM_BULAN_ANGSUR"+k+"' name='FRM_BULAN_ANGSUR"+k+"' class='span4' >";
                        massaangsurbln = 0;
                        if (massaangsurbln==12) {
                            ket +=""+indoMonth[0]+",";
                        }else if(massaangsurbln==0){
                            ket +=""+indoMonth[11]+",";
                        }else{
                            ket +=""+indoMonth[massaangsurbln]+",";
                        }
                        tahunnow = tahunnow+1;
                    }else{
                        String bln = "";
                        int btsbln = massaangsurbln;
                        ket +=""+indoMonth[massaangsurbln-1]+",";
                        if(btsbln<10){
                            bln = "0"+btsbln;
                        }else{
                            bln = ""+btsbln;
                        }
                        frm +="<input value='"+tahunnow+"' type='hidden' id='FRM_TAHUN_ANGSUR"+k+"' name='FRM_TAHUN_ANGSUR"+k+"' class='span4' >";
                        frm +="<input value='"+bln+"' type='hidden' id='FRM_BULAN_ANGSUR"+k+"' name='FRM_BULAN_ANGSUR"+k+"' class='span4' >";
                    }
                }
                frm +="<input value='"+afterutang+"' type='text' id='"+FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_FRMANGSUR]+""+k+"' name='"+ FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_FRMANGSUR]+""+k+"' class='span4' >";
                frm +="</div>";
                frm +="</div>";
                massaangsurbln++;
            }
            array2.put(ket);
            
//            for(int i = 1;i<=jmlhangsur;i++){
//                
//                frm +="<div class='control-group' >";
//                frm +="<label class='control-label' for='"+FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_FRMANGSUR] +""+i+"'>Angsuran "+i+"</label>";
//                frm +="<div class='controls'>";
//                frm +="<input value='' type='text' id='FRM_BULAN_ANGSUR' name='FRM_BULAN_ANGSUR"+i+"' class='span4' >";
//                frm +="<input value='"+df.format(totpiutang)+"' type='text' id='"+FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_FRMANGSUR] +"' name='"+ FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_FRMANGSUR]+""+i+"' class='span4' >";
//                frm +="</div>";
//                frm +="</div>";
//            }
            array.put(frm);
            
            try {
                result.put("frmdata",array);
                result.put("keterangan",array2);
            } catch (JSONException ex) {
                Logger.getLogger(PelaporanPajakHandler.class.getName()).log(Level.SEVERE, null, ex);
            }
            response.getWriter().print(result);
        }else if(iCommand == 1226){
            String pattern = "###,###.###";
            DecimalFormat decimalFormat = new DecimalFormat(pattern);
            String data = request.getParameter("jlhansur");
            int jlhansur = Integer.parseInt(request.getParameter("ansuran"))-1;
            double jlmhpiutang = Double.parseDouble(request.getParameter("totpiutang"));
            
            String strArray[] = data.split(",");
            double balance = 0;
            for(int i = 0;i<=jlhansur;i++){
                balance = balance + Double.parseDouble(strArray[i]);
            }
            response.getWriter().print(decimalFormat.format(balance-jlmhpiutang));
        }
        
        if(!masaPajak.equals("") && !masaPajak.equals(null)){
            if(Integer.parseInt(masaPajak) >= 10){
                masaPajak = masaPajak;
                comparePeriod = Integer.parseInt(tahunPajak+""+masaPajak);
            }else{
                comparePeriod = Integer.parseInt(tahunPajak+"0"+Integer.parseInt(masaPajak));
                masaPajak = "0"+Integer.parseInt(masaPajak);
            }
        }else{
            masaPajak = "1";
        }
	
	int currentPeriod = Integer.parseInt(Formater.formatDate(new Date(), "yyyyMM"));
	
	HttpSession session = request.getSession();
	String approot = FRMQueryString.requestString(request, "approot");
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
	    "Desember"
	};
	
	String masaPajakDisplay = indoMonth[Integer.parseInt(masaPajak)-1];
	String msgString = "";
	int iErrCode = FRMMessage.NONE;
	
	//GET CURRENT MONTH
	Calendar cal = Calendar.getInstance();
	cal.setTime(new Date());
	int month = cal.get(Calendar.MONTH);
	
	
	//GET CURRENT YEAR
	int currentYearCheck = Calendar.getInstance().get(Calendar.YEAR);
	
	CtrlESPTPD ctrlESPTPD = new CtrlESPTPD(request);
        PelaporanPajakHandler pelaporan = new PelaporanPajakHandler();
	ControlLine ctrLine = new ControlLine();
        ESPTPD listprint = new ESPTPD();
        
         if (typein.equals("01")) {
            int angsuran = Integer.parseInt(FRMQueryString.requestString(request, "JUMLAM_ANGSURAN"));
            long id_badan = Long.parseLong(request.getParameter("FRM_FIELD_ID_NAMA_BADAN"));
//            iErrCode = ctrlESPTPD.action(Command.EDIT, 0, request,0,id_badan,0,user,userid);
            
            for(int i = 1;i<=angsuran;i++){
                try {
                    iErrCode = pelaporan.generateOid(request, response, iCommand, i, ctrlESPTPD,user,userid,listprint);
                } catch (JSONException ex) {
                    Logger.getLogger(PelaporanPajakHandler.class.getName()).log(Level.SEVERE, null, ex);
                }
            }
            
        }else{
            try {
                iErrCode = pelaporan.generateOid(request, response, iCommand, 0, ctrlESPTPD,user,userid,listprint);
                msgString = ctrlESPTPD.getMessage();//get message
                if (msgString.equals("SUCCESS") && typein.equals("02") ) {
                    String Eemail = request.getParameter("REQUEST_FRM_EMAIL");
                    String targetemail = request.getParameter("FRM_EMAIL");
                    String id_badan = request.getParameter("FRM_FIELD_ID_NAMA_BADAN");
                    String kategori = "0";
                    try {
                        SendeMail(targetemail, Eemail,npwpdpelapor,id_badan,kategori,"1","");
                    } catch (JSONException ex) {
                        Logger.getLogger(PelaporanPajakHandler.class.getName()).log(Level.SEVERE, null, ex);
                    }
                }
            } catch (JSONException ex) {
                Logger.getLogger(PelaporanPajakHandler.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
	FrmESPTPD frmESPTPD = ctrlESPTPD.getForm();
	
	ESPTPD esptpd = ctrlESPTPD.getESPTPD();
	
        msgString = ctrlESPTPD.getMessage();//get message
	
	String returnData ="";
        
        JSONObject result = new JSONObject();
        
        
        
        
	if(iCommand == Command.SAVE && npwpdId != null){
                if(comparePeriod < currentPeriod){
                    if(msgString.equals("EXIST")){
                        returnData+=""
                                + "<h3 class='alert alert-error'><i class='icon icon-warning-sign'></i> Gagal Menyimpan Laporan Pajak</h3>"
                                + "<p>"
                                + "Laporan pajak anda dengan masa pajak bulan <b>"+masaPajakDisplay+"</b> dan tahun pajak <b>"+tahunPajak+"</b> sudah ada, mohon cek kembali laporan pajak anda<br><br>"
                                + "Daftar laporan pajak anda dapat dilihat pada halaman <b><a href='"+approot+"/wpupload/wp-listlaporan.jsp'>Daftar Pelaporan Pajak</a></b>"
                                + "</p>"
                                + "<input type='hidden' name='messageString' value='"+msgString+"' id='msgString'>"
                                + "<input type='hidden' name='npwpdpajaklapor' value='"+npwpdpelapor+"' id='npwpdpajaklapor'>"
                                + "<input type='hidden' name='masapajaklapor' value='"+masaPajak+"' id='masapajaklapor'>"
                                + "<input type='hidden' name='rootpro' value='"+approot+"' id='rootpro'>"
                                + "<input type='hidden' name='tahunpajaklapor' value='"+tahunPajak+"' id='tahunpajaklapor'>"
                                + "<input type='hidden' name='dataoid' value='0' id='dataoid'>";
                    }else{
                        returnData += "<h3 class='alert alert-success'><i class='icon icon-ok'></i> Berhasil Menyimpan Laporan Pajak</h3>"
                                + "<p>"
                                + "Laporan pajak anda dengan masa pajak bulan <b>"+masaPajakDisplay+"</b> dan tahun pajak <b>"+tahunPajak+"</b> berhasil disimpan<br><br>"
                                + "Daftar laporan pajak anda dapat dilihat pada halaman <b><a href='"+approot+"/wpupload/wp-listlaporan.jsp'>Daftar Pelaporan Pajak</a></b>"
                                + "</p>"
                                + "<br><br>"
                                + "<input type='hidden' name='messageString' value='"+msgString+"' id='msgString'>"
                                + "<input type='hidden' name='npwpdpajaklapor' value='"+npwpdpelapor+"' id='npwpdpajaklapor'>"
                                + "<input type='hidden' name='masapajaklapor' value='"+masaPajak+"' id='masapajaklapor'>"
                                + "<input type='hidden' name='rootpro' value='"+approot+"' id='rootpro'>"
                                + "<input type='hidden' name='tahunpajaklapor' value='"+tahunPajak+"' id='tahunpajaklapor'>"
                                + "<input type='hidden' name='dataoid' value='"+listprint.geteOid()+"' id='dataoid'>";
                        
                        String Eemail = request.getParameter("REQUEST_FRM_EMAIL");
                        String targetemail = request.getParameter("FRM_EMAIL");
                        String id_badan = request.getParameter("FRM_FIELD_ID_NAMA_BADAN");
                        String kategori = "0";
                        if (typein.equals("04")) {
                            try {
                                SendeMail(targetemail, Eemail,npwpdpelapor,id_badan,kategori,"1","");
                            } catch (JSONException ex) {
                                Logger.getLogger(PelaporanPajakHandler.class.getName()).log(Level.SEVERE, null, ex);
                            }
                        }
                        
                    }
                }else{
                    returnData+=""
                            + "<h3 class='alert alert-error'><i class='icon icon-warning-sign'></i> Gagal Menyimpan Laporan Pajak</h3>"
                            + "<p>"
                            + "Tidak bisa menyimpan laporan pajak anda pada periode berjalan dan periode kedepan<br>"
                            + "Periode berjalan saat ini adalah <b>"+indoMonth[month]+" "+currentYearCheck+"</b>"
                            + "</p>"+
                            "<input type='hidden' name='messageString' value='notok' id='msgString'>"
                            + "<input type='hidden' name='npwpdpajaklapor' value='"+npwpdpelapor+"' id='npwpdpajaklapor'>"
                            + "<input type='hidden' name='masapajaklapor' value='"+masaPajak+"' id='masapajaklapor'>"
                            + "<input type='hidden' name='tahunpajaklapor' value='"+tahunPajak+"' id='tahunpajaklapor'>"
                            + "<input type='hidden' name='rootpro' value='"+approot+"' id='rootpro'>";
                }
                
            try {
                result.put("respon",returnData);
                result.put("dataoid",listprint.geteOid());
                
                
            } catch (JSONException ex) {
                Logger.getLogger(PelaporanPajakHandler.class.getName()).log(Level.SEVERE, null, ex);
            }
            response.getWriter().print(result);
                
	}else if(iCommand == Command.NONE && npwpdId != null){
	    Vector listNamaBadan = new Vector(1,1);
	    Vector listESPTPD = new Vector (1,1);
            Vector listCompareESPTPD = new Vector(1,1);
            
	    ESPTPD getEsptpd = new ESPTPD();
	    NamaBadan namaBadan = new NamaBadan();
            CompareEsptpd compareEsptpd = new CompareEsptpd();
            double jumlahService=0;
            

	    listNamaBadan = PstNamaBadan.listJoin(0, 0, 
		    "viewUser."+PstAppUserWP.fieldNames[PstAppUserWP.FLD_USER_ID]+"='"+ npwpdId+"'", "");

	    //listESPTPD = PstESPTPD.listJoin(0, 0, 
		   // "viewUser."+PstAppUserWP.fieldNames[PstAppUserWP.FLD_USER_ID]+"='"+ npwpdId+"' "
		    //+ "AND sptpd."+PstESPTPD.fieldNames[PstESPTPD.FLD_MASA_PAJAK]+"='"+masaPajak+"' "
		    //+ "AND sptpd."+PstESPTPD.fieldNames[PstESPTPD.FLD_TAHUN_PAJAK]+"='"+tahunPajak+"'", "");
            listCompareESPTPD = PstCompareEsptpd.listJoin(0, 0, "viewUser."+PstAppUserWP.fieldNames[PstAppUserWP.FLD_USER_ID]+"='"+npwpdId+"' and sptpd."+PstESPTPD.fieldNames[PstESPTPD.FLD_MASA_PAJAK]+"='"+masaPajak+"' and sptpd."+PstESPTPD.fieldNames[PstESPTPD.FLD_TAHUN_PAJAK]+"='"+tahunPajak+"'","","","0","0");
	
	    if(listNamaBadan.size() != 0){
		namaBadan = (NamaBadan) listNamaBadan.get(0);
	    }

	    //if(listESPTPD.size() != 0){
		//esptpd = (ESPTPD) listESPTPD.get(0);
	    //}
            if (listCompareESPTPD.size()!=0){
                compareEsptpd = (CompareEsptpd) listCompareESPTPD.get(0);
                
                //add opie-eyek tambahan kolom untuk input service tax
                if(compareEsptpd.getCompareEServiceTax()!=0){
                    jumlahService = compareEsptpd.getCompareEServiceTax() * compareEsptpd.getCompareETarif();
                }else{
                    jumlahService=0;
                }
            }
	    
	    returnData+=
	    
	    "<div class='row'>"
		+ "<div class='100%' style='margin-left:25px;'>"
		    + "<div class='widget'>"
			+ "<div class='widget-header'>"
			    + "<i class='icon icon-info-sign'></i> "
			    + "<h3>INFORMASI NAMA BADAN</h3>"
			+ " </div>"
			+ "<div class='widget-content'>"
			    + "<div class='form-horizontal'>"
				+ "<div class='control-group'>"
				    + "<label class='control-label' for='"+FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_NPWPD]+"'>No NPWPD</label>"
				    + "<div class='controls'>"
					+ "<input type='text' id='"+FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_NPWPD]+"' name='"+FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_NPWPD]+"' class='span4' value='"+namaBadan.getNbNPWPD()+"' readonly='readonly'>"
				    + "</div>"
				+ "</div>"
				+ "<div class='control-group'>"
				    + "<label class='control-label' for='"+FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_NAMA]+"'>Nama Wajib Pajak</label>"
				    + "<div class='controls'>"
					+ "<input type='text' id='"+FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_NAMA]+"' name='"+FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_NAMA]+"' class='span4' value='"+namaBadan.getNbNama()+"' readonly='readonly'>"
				    + "</div>"
				+ "</div>"
				+ "<div class='control-group'>"
				    + "<label class='control-label' for='"+FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_NAMA_BADAN]+"'>Nama Badan</label>"
				    + "<div class='controls'>"
					+ "<input type='text' id='"+FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_NAMA_BADAN]+"' name='"+FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_NAMA_BADAN]+"' class='span4' value='"+namaBadan.getNbNamaBadan()+"' readonly='readonly'>"
				    + "</div>"
				+ "</div>"
				+ "<div class='control-group'>"
				    + "<label class='control-label' for='"+FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_ALAMAT]+"'>Alamat</label>"
				    + "<div class='controls'>"
					+ "<input type='text' id='"+FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_ALAMAT]+"' name='"+FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_ALAMAT]+"' class='span4' value='"+namaBadan.getNbAlamat()+"' readonly='readonly'>"
				    + "</div>"
				+ "</div>"
				+ "<div class='control-group'>"
				    + "<label class='control-label' for='"+FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_KELURAHAN]+"'>Kelurahan</label>"
				    + "<div class='controls'>"
					+ "<input type='text' id='"+FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_KELURAHAN]+"' name='"+FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_KELURAHAN]+"' class='span4'  value='"+namaBadan.getNbKelurahan()+"' readonly='readonly'>"
				    + "</div>"
				+ "</div>"
				+ "<div class='control-group'>"
				    + "<label class='control-label' for='"+FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_KECAMATAN]+"'>Kecamatan</label>"
				    + "<div class='controls'>"
					+ "<input type='text' id='"+FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_KECAMATAN]+"' name='"+FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_KECAMATAN]+"' class='span4' value='"+namaBadan.getNbKecamatan()+"' readonly='readonly'>"
				    + "</div>"
				+ "</div>"
				+ "<div class='control-group'>"
				    + "<label class='control-label' for='"+FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_KABUPATEN]+"'>Kabupaten</label>"
				    + "<div class='controls'>"
					+ "<input type='text' id='"+ FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_KABUPATEN]+"' name='"+FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_KABUPATEN]+"' class='span4' value='"+namaBadan.getNbKabupaten()+"' readonly='readonly'>"
				    + "</div>"
				+ "</div>"
				+ "<div class='control-group'>"
				    + "<label class='control-label' for='"+FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_TGL_REKAM]+"'>Tanggal Rekam</label>"
				    + "<div class='controls'>"
					+ "<input type='text' id='"+FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_TGL_REKAM]+"' name='"+ FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_TGL_REKAM] +"' class='span4' value='"+Formater.formatDate(compareEsptpd.getCompareETglRekam(), "yyyy-MM-dd")+"' readonly='readonly'>"
				    + "</div>"
				+ "</div>"
				+ "<div class='control-group'>"
				    + "<label class='control-label' for='"+ FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_ID_REKAM] +"'>User ID Rekam</label>"
				    + "<div class='controls'>"
					+ "<input type='text' id='"+FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_ID_REKAM]+"' name='"+FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_ID_REKAM]+"' class='span4' value='"+compareEsptpd.getCompareEIdRekam()+"' readonly='readonly'>"
				    + "</div>"
				+ "</div>"
			    + "</div>"
			+ "</div>"
		    + "</div>"
		    + "<div class='widget'>"
			+ "<div class='widget-header'>"
			    + "<i class='icon icon-info-sign'></i>"
			    + "<h3>INFORMASI PENTING</h3>"
			+ "</div>"
			+ "<div class='widget-content'>"
			    + "<div class='form-horizontal'>"
				+ "<div class='control-group'>"
				    + "<label class='control-label' for='"+FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_KODE_JENIS_USAHA]+"'>Pajak</label>"
				    + "<div class='controls'>"
					+ "<input type='text' id='"+FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_KODE_JENIS_USAHA]+"' name='"+FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_KODE_JENIS_USAHA]+"' class='span1' readonly='readonly' value='"+compareEsptpd.getCompareEKodePajak()+"'> &nbsp; "
					+ "<input type='text' id='"+FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_JENIS_USAHA]+"' name='"+FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_JENIS_USAHA]+"' class='span3' readonly='readonly' value='"+namaBadan.getNbJenisUsaha()+"'>"
				    + "</div>"
				+ "</div>" 
				+ "<div class='control-group'>"
				    + "<label class='control-label' for='"+FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_KODE_JENIS_WP]+"'>Rekening</label>"
				    + "<div class='controls'>"
					+ "<input type='text' id='"+FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_KODE_JENIS_WP]+"' name='"+FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_KODE_JENIS_WP]+"' class='span1' readonly='readonly' value='"+compareEsptpd.getCompareENoRekening()+"'> &nbsp; "
					+ "<input type='text' id='"+FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_SUBJENIS_WP]+"' name='"+FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_SUBJENIS_WP]+"' class='span3' readonly='readonly' value='"+compareEsptpd.getCompareENoSubrekening()+"'>"
				    + "</div>"
				+ "</div>"
				+ "<div class='control-group'>"
				    + "<label class='control-label' for='"+FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_KD_LOKASI]+"'>Sub Lokasi</label>"
				    + "<div class='controls'>"
					+ "<input type='text' id='"+FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_KD_LOKASI]+"' name='"+FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_KD_LOKASI]+"' class='span1' value='"+compareEsptpd.getCompareEKodeLokasi()+"' > &nbsp; "
					+ "<input type='text' id='sublokasi' name='sublokasi' class='span3'>"
				    + "</div>"
				+ "</div>"
			    + "</div>"
			+ "</div>"
		    + "</div>"
		    +"</div>"
		+ "<div class='100%' style='margin-left:25px;'>"
		    + "<div class='widget'>"
			+ "<div class='widget-header'>"
			    + "<i class='icon icon-reorder'></i>" 
			    + "<h3>PELAPORAN PAJAK</h3>"
			+ "</div>"
			+ "<div class='widget-content'>"
			    + "<div class='form-horizontal'>"
				+ "<input type='hidden' name='"+FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_NPWPD]+"' value='"+compareEsptpd.getCompareENpwpd()+"'>"
				+ "<input type='hidden' name='command' value='"+Command.SAVE+"'>"
				+ "<input type='hidden' name='"+FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_NIP_REKAM]+"' value='"+compareEsptpd.getCompareENIPRekam()+"'>"
				+ "<input type='hidden' name='"+FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_NIP_UBAH]+"' value='"+namaBadan.getNbNip()+"'>"
				+ "<input type='hidden' name='"+FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_ID_REKAM]+"' value='"+compareEsptpd.getCompareEIdRekam()+"'>"
				+ "<input type='hidden' name='"+FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_ID_UBAH]+"' value='"+namaBadan.getNbUserId()+"'>"   
				+ "<input type='hidden' name='"+FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_KODE_PAJAK]+"' value='"+compareEsptpd.getCompareEKodePajak()+"'>"
				+ "<input type='hidden' name='"+FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_NO_REKENING]+"' value='"+compareEsptpd.getCompareENoRekening()+"'>"
				+ "<input type='hidden' name='"+FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_NO_SUBREKENING]+"' value='"+compareEsptpd.getCompareENoSubrekening()+"'>"
				+ "<input type='hidden' name='"+FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_KODE_LOKASI]+"' id='"+FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_KODE_LOKASI]+"' value='"+compareEsptpd.getCompareEKodeLokasi()+"'>"
				+ "<input type='hidden' name='approot' value='11."+approot+"'>"
				+ "<div class='control-group'>"
				    + "<label class='control-label' for='"+FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_NO_SPTPD]+"'>No PTPD</label>"
				    + "<div class='controls'>"
					+ "<input type='text' id='"+FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_NO_SPTPD]+"' name='"+FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_NO_SPTPD]+"' class='span4' disabled='true' value='"+compareEsptpd.getCompareENoSPTPD()+"'>"
				    + "</div>"
				+ "</div>"

				+ "<div class='control-group' id='target-1'>"

				    + "<label class='control-label' for='"+FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_MASA_PAJAK]+"'>Masa Pajak</label>"
				    + "<div class='controls'>";
					    
					    String monthDisplay = "";
					    if(Integer.parseInt(masaPajak)<10){
						monthDisplay="0"+Integer.parseInt(masaPajak);
					    }else{
						monthDisplay=""+Integer.parseInt(masaPajak);
					    }


					    Vector month_key = new Vector(1,1);
					    Vector month_value = new Vector(1,1);
					    
					    for(int i=0;i<12;i++){
						
						int getDisplayKey = i+1;
						if(Integer.parseInt(masaPajak) == getDisplayKey){
						    if(getDisplayKey<10){
							month_key.add("0"+getDisplayKey);
						    }else{
							month_key.add(""+getDisplayKey);
						    }
						    month_value.add(""+indoMonth[i]);
						}
					    }
					    returnData+=ControlCombo.drawBootsratap(FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_MASA_PAJAK], null, monthDisplay, month_key, month_value, "required='required' readonly", "span4");
				    returnData+=
				    "</div>"
				+ "</div> "

				+ "<div class='control-group' id='target-2'>"

				    + "<label class='control-label' for='"+FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_TAHUN_PAJAK]+"'>Tahun</label>"
				    + "<div class='controls'>";
					    int currentYear = Integer.parseInt(tahunPajak);
					    Vector years_key = new Vector(1,1);
					    Vector years_value = new Vector(1,1);
					    for(int i=currentYear-5;i<=currentYear;i++){
						if(currentYear == i){
						years_key.add(""+i);
						years_value.add(""+i);
						}
					    }
					    
					    returnData+=ControlCombo.drawBootsratap(FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_TAHUN_PAJAK], null, String.valueOf(currentYear), years_key, years_value, "required='required' readonly", "span4");
				    returnData+=""
				    + "</div>"
				+ "</div>"

				+ "<div class='control-group' id='target-3'>"

				    + "<label class='control-label' for='jatuh_tempo'>Tanggal Jatuh Tempo</label>"
				    + "<div class='controls'>"
					+ "<input type='text' id='jatuh_tempo' name='jatuh_tempo' class='span4' readonly='readonly' required='required'>"
				    + "</div>"
				+ "</div>"

				+ "<div class='control-group' id='target-4'>"

				    + "<label class='control-label' for='"+FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_JUMLAM_OMZET]+"'>Jumlah Omset</label>"
				    + "<div class='controls'>"
					+ "<input type='text' id='"+FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_JUMLAM_OMZET]+"' name='"+FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_JUMLAM_OMZET]+"' class='span4 calPajak inputform'  value='"+compareEsptpd.getCompareEJumlahOmzet()+"'>"
				    + "</div>"
				+ "</div>"
                                            
                                //update opie-eyek tambah jumlah service
                               + "<div class='control-group' id='target-5'>"
				    + "<label class='control-label' for='"+FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_JUMLAM_SERVICE]+"'>Jumlah Service</label>"
				    + "<div class='controls'>"
					+ "<input type='text' id='"+FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_JUMLAM_SERVICE]+"' name='"+FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_JUMLAM_SERVICE]+"' class='span4 calPajak inputform'  value='"+Formater.formatNumber(jumlahService, "###.###")+"'>"
				    + "</div>"
				+ "</div>"

				+ "<div class='control-group' id='target-6'>"

				    + "<label class='control-label' for='"+FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_TARIF]+"'>Tarif</label>"
				    + "<div class='controls'>"
					+ "<input type='text' id='"+FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_TARIF]+"' name='"+FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_TARIF]+"' class='span4 calPajak' required='required' value='"+compareEsptpd.getCompareETarif()+"' readonly='readonly'>"
				    + "</div>"
				+ "</div> "

				+ "<div class='control-group' id='target-7'>"

				    + "<label class='control-label' for='"+FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_JUMLAH_PAJAK]+"'>Jumlah Pajak</label>"
				    + "<div class='controls'>"
					+ "<input type='text' id='"+FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_JUMLAH_PAJAK]+"' name='"+FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_JUMLAH_PAJAK]+"' class='span4 calPajak' required='required' value='"+Formater.formatNumber(compareEsptpd.getCompareEJumlahPajak(), "###.###")+"' readonly='readonly'>"
				    + "</div>"
				+ "</div>"

				+ "<div class='control-group' id='target-8'>"

				    + "<label class='control-label' for='"+FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_SERVICE_TAX]+"'>Service Tax</label>"
				    + "<div class='controls'>"
					+ "<input type='text' id='"+FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_SERVICE_TAX]+"' name='"+FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_SERVICE_TAX]+"' class='span4 calPajak' required='required' value='"+Formater.formatNumber(compareEsptpd.getCompareEServiceTax(), "###.###")+"' readonly='readonly' >"
				    + "</div>"
				+ "</div>"

				+ "<div class='control-group' id='target-9'>"

				    + "<label class='control-label' for='"+FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_HARUS_DIBAYAR]+"'>Harus Dibayar</label>"
				    + "<div class='controls'>"
					+ "<input type='text' id='"+FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_HARUS_DIBAYAR]+"' name='"+FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_HARUS_DIBAYAR]+"' class='span4' required='required' value='"+Formater.formatNumber(compareEsptpd.getCompareEHarusBayar(), "###.###")+"' readonly='readonly'>"
				    + "</div>"
				+ "</div>"

				+ "<div class='control-group' id='target-10'>"

				    + "<label class='control-label' for='"+FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_KETERANGAN]+"'>Keterangan</label>"
				    + "<div class='controls'>"
					+ "<textarea id='"+FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_KETERANGAN]+"' name='"+FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_KETERANGAN]+"' class='span4 inputform' >"+compareEsptpd.getCompareEKeterangan()+"</textarea>"
				    + "</div>"
				+ "</div>"
				

			    + "</div>"
			+ "</div>"

		   + "</div>"

		+ "</div>"

	    + "</div>";
	}else if(iCommand == Command.SHOWTYPBAYAR && npwpdId != null){
            int typbayar = FRMQueryString.requesttypelaor(request);
            if(typbayar == 0){
                returnData = ""; 
           }else if(typbayar == 1){
            }else if(typbayar == 2){
            }
        }else if(iCommand == 1345){
            ESPTPD ubahlapor = new ESPTPD();
            Vector listlapor = PstESPTPD.list(0,0,"`KODE_ID_ESPTPD`="+userid+"","");
            ubahlapor= (ESPTPD) listlapor.get(0);
            
            ViewBelumBayar viewBelumBayar = new ViewBelumBayar();
            Vector listnama = PstViewBelumBayar.listJoin(0,0,"`KODE_ID_ESPTPD`="+userid+"","");
            viewBelumBayar= (ViewBelumBayar) listnama.get(0);
            
            String pattern = "###,###.###";
            DecimalFormat decimalFormat = new DecimalFormat(pattern);
        
            String form = "";
            form +="<div class='form-horizontal'> "
                    + "<div class='control-group'> \n" +
"                                        <label class='control-label' FOR='"+FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_NPWPD]+"' >NPWPD</label> \n" +
"                                        <div class='controls'> \n" +
"                                            <input TYPE='hidden' id='getOid' NAME='getOid' class='span4' VALUE='"+userid+"'> \n" +
"                                            <input TYPE='hidden' id='badanid' NAME='badanid' class='span4' VALUE='"+viewBelumBayar.getID_BADAN()+"'> \n" +
"                                            <input TYPE='TEXT' id='"+FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_NPWPD]+"'  NAME='"+FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_NPWPD]+"' class='span4' VALUE='"+ubahlapor.getENPWPD()+"' required='required' readonly> \n" +
"                                        </div> \n" +
"                                    </div>\n" +
"                                      <div class='control-group'> \n" +
"                                        <label class='control-label' FOR='nama' >Nama</label> \n" +
"                                        <div class='controls'> \n" +
"                                            <input TYPE='TEXT' id='nama'  NAME='nama' class='span4' VALUE='"+viewBelumBayar.getNama()+"' required='required' readonly> \n" +
"                                        </div> \n" +
"                                    </div>\n" +
"                                      <div class='control-group'> \n" +
"                                        <label class='control-label' FOR='"+FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_MASA_PAJAK]+"' >Bulan</label> \n" +
"                                        <div class='controls'> \n" ;

                                            Vector month_key = new Vector(1,1);
                                            Vector month_value = new Vector(1,1);
                                            for(int i=0;i<12;i++){
                                                int getDisplayKey = i+1;
                                                if(getDisplayKey<10){
                                                    month_key.add("0"+getDisplayKey);
                                                }else{
                                                    month_key.add(""+getDisplayKey);
                                                }
                                                month_value.add(""+indoMonth[i]);
                                            }
                                            
                                            form += ControlCombo.drawBootsratap(FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_MASA_PAJAK],"", ubahlapor.getEMasaPajak(), month_key, month_value, "", "massa_pajak span4");
form +="                                        </div> \n" +
"                                    </div>\n" +
"                                      <div class='control-group'> \n" +
"                                        <label class='control-label' FOR='"+FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_TAHUN_PAJAK]+"' >Tahun</label> \n" +
"                                        <div class='controls'> \n";
                                            
                                            int currentYear =  cal.get(Calendar.YEAR);
                                            Vector years_key = new Vector(1,1);
                                            Vector years_value = new Vector(1,1);
                                            for(int i=currentYear-5;i<=currentYear;i++){
                                                years_key.add(""+i);
                                                years_value.add(""+i);
                                            }
                                            form += ControlCombo.drawBootsratap(FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_TAHUN_PAJAK],"", ubahlapor.getETahunPajak(), years_key, years_value, "required='required'", "span4 period");
form +="                                        </div> \n" +
"                                    </div>"+
"                                   <div class='control-group'> \n" +
"                                        <label class='control-label' FOR='"+FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_JUMLAH_PAJAK]+"' >Pajak</label> \n" +
"                                        <div class='controls'> \n" +
"                                            <input TYPE='TEXT' id='"+FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_JUMLAH_PAJAK]+"'  NAME='"+FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_JUMLAH_PAJAK]+"' class='span4' VALUE='"+decimalFormat.format(viewBelumBayar.getJUMLAH_PAJAK())+"' required='required' readonly> \n" +
"                                        </div> \n" +
"                                    </div>\n"+
"                                   <div class='control-group'> \n" +
"                                        <label class='control-label' FOR='"+FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_DENDA]+"' >Denda</label> \n" +
"                                        <div class='controls'> \n" +
"                                            <input TYPE='TEXT' id='"+FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_DENDA]+"'  NAME='"+FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_DENDA]+"' class='span4' VALUE='"+decimalFormat.format(viewBelumBayar.getDENDA())+"' required='required' readonly> \n" +
"                                        </div> \n" +
"                                    </div>\n"+
"                                   <div class='control-group'> \n" +
"                                        <label class='control-label' FOR='"+FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_HARUS_DIBAYAR]+"' >Total Bayar</label> \n" +
"                                        <div class='controls'> \n" +
"                                            <input TYPE='TEXT' id='"+FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_HARUS_DIBAYAR]+"'  NAME='"+FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_HARUS_DIBAYAR]+"' class='span4' VALUE='"+decimalFormat.format(viewBelumBayar.getHARUS_DIBAYAR())+"' required='required' readonly> \n" +
"                                        </div> \n" +
"                                    </div>\n" 
                    + "</div>";
            
            response.getWriter().print(form);
        }else if(iCommand == 1346){
            String msgstring = "";
            
            String idesptpd = FRMQueryString.requestString(request, "kodeoid");
            String masaPajakup = FRMQueryString.requestString(request, FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_MASA_PAJAK]);
            String tahunPajakup = FRMQueryString.requestString(request, FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_TAHUN_PAJAK]);
            
            msgString = updatelapor(idesptpd, masaPajakup, tahunPajakup, user, userid);
            response.getWriter().print(msgString);
        }
//	response.getWriter().print(returnData);
        
        
    }
        //cek denda
    public JSONObject cekmasapajak (HttpServletRequest request, HttpServletResponse response,long id_badan,String massa,String kategory){
        JSONObject result = new JSONObject();
        try {
            String msgString = "";
            CompareEsptpd compareEsptpd = new CompareEsptpd();
            Vector listCompareESPTPD = PstCompareEsptpd.listJoinDenda(0, 0,"`ID_NAMA_BADAN` = "+id_badan+" AND `MASA_PAJAK` = "+massa+"","",kategory,"0","0","0","0","0");
            if (listCompareESPTPD.size()>0) {
                msgString = "1";
            }
            result.put("msgString", msgString);
        } catch (JSONException ex) {
            try {
                Logger.getLogger(PelaporanPajakHandler.class.getName()).log(Level.SEVERE, null, ex);
                result.put("error", "404");
            } catch (JSONException ex1) {
                Logger.getLogger(PelaporanPajakHandler.class.getName()).log(Level.SEVERE, null, ex1);
            }
        }
        return result;
    }
    //cek denda
    public JSONObject cekdenda (HttpServletRequest request, HttpServletResponse response,long userid,double denda){
        hitungDenda enthitungDenda = new hitungDenda();
        JSONObject result = new JSONObject();
        
        String status = "";
        
        try {
            
            Vector listViewDenda = PstViewDenda.selectupdate(start, amount,"`KODE_ID_ESPTPD` = "+userid+" ","");
            enthitungDenda = (hitungDenda) listViewDenda.get(0);
            if (enthitungDenda.getDENDA() == denda) {
                status = "SUCCES";
                
            }
            result.put("cekstatus","SUCCES");
            
        } catch (JSONException ex) {
            Logger.getLogger(PelaporanPajakHandler.class.getName()).log(Level.SEVERE, null, ex);
            System.out.println(ex);
        }
        
        return result;
        
    }
    //update denta auto
    public JSONObject updatedendaauto (HttpServletRequest request, HttpServletResponse response,String user,String userid){
        Email email = new Email();
        JSONObject result = new JSONObject();
        hitungDenda enthitungDenda = new hitungDenda();
        hitungDenda sendmsg = new hitungDenda();
        JSONObject cekstatus = new JSONObject();
        JSONArray array = new JSONArray();
        String whereClause = "";
        String order ="";
        String status = "";
        String massage = "";
        String massagegagal = "";
        String stupdate = "";
        int gagal = 0;
        int berhasil = 0;
        String error = "";
        String cekst = "";
        //format decimal

        String pattern = "###,###.###";
        DecimalFormat decimalFormat = new DecimalFormat(pattern);

        DecimalFormat df = new DecimalFormat("#.##");
        try {
            Vector listViewDenda = PstViewDenda.selectupdate(0, 0,whereClause,order);
            
            for (int i =0 ; i<=listViewDenda.size()-1;i++){
                enthitungDenda = (hitungDenda) listViewDenda.get(i);
                JSONArray ja = new JSONArray();
                //d hrsbayar = enthitungDenda.getJUMLAH_PAJAK();
                double bayar_denda = denda(enthitungDenda.getMASA_PAJAK(), enthitungDenda.getTAHUN_PAJAK(), enthitungDenda.getJUMLAH_PAJAK(),enthitungDenda.getSERVICES());
                double besar_denda = denda_perbln(enthitungDenda.getMASA_PAJAK(), enthitungDenda.getTAHUN_PAJAK());
                double harus_bayar = Double.parseDouble(df.format(keselu_denda(enthitungDenda.getMASA_PAJAK(), enthitungDenda.getTAHUN_PAJAK(), enthitungDenda.getJUMLAH_PAJAK(),enthitungDenda.getSERVICES())));

                stupdate = updatedenda(String.valueOf(enthitungDenda.getKODE_ID_ESPTPD()),bayar_denda,harus_bayar,user,userid);
                
                //cek update
                cekstatus = cekdenda(request, response, enthitungDenda.getKODE_ID_ESPTPD(), bayar_denda);
                
                cekst = String.valueOf(cekstatus.get("cekstatus"));
                if (cekst.equals("SUCCES")) {
                    berhasil++;
                    massagegagal += "Npwpd : "+enthitungDenda.getNPWPD()+" |No Tagihan : "+enthitungDenda.getKODE_ID_ESPTPD()+" | Masa Pajak : "+indoMonth[enthitungDenda.getMASA_PAJAK()-1]+" "+enthitungDenda.getTAHUN_PAJAK()+" | Jumlah Pajak Rp."+decimalFormat.format(enthitungDenda.getJUMLAH_PAJAK()+enthitungDenda.getSERVICES())+" | Denda Rp."+decimalFormat.format(enthitungDenda.getDENDA())+" | Total Bayar Rp."+decimalFormat.format(enthitungDenda.getHARUS_DIBAYAR())+" | Status : Berhasil \n \n \n";
                }else{ 
                    gagal++;
                    massagegagal += "Npwpd : "+enthitungDenda.getNPWPD()+" |No Tagihan : "+enthitungDenda.getKODE_ID_ESPTPD()+" | Masa Pajak : "+indoMonth[enthitungDenda.getMASA_PAJAK()-1]+" "+enthitungDenda.getTAHUN_PAJAK()+" | Jumlah Pajak Rp."+decimalFormat.format(enthitungDenda.getJUMLAH_PAJAK()+enthitungDenda.getSERVICES())+" | Denda Rp."+decimalFormat.format(enthitungDenda.getDENDA())+" | Total Bayar Rp."+decimalFormat.format(enthitungDenda.getHARUS_DIBAYAR())+" | Status : Gagal Update Denda Sebesar "+decimalFormat.format(bayar_denda)+" \n \n \n";
                }
                Vector sendmsgemail = PstViewDenda.selectupdate(0, 0,"`KODE_ID_ESPTPD` = "+enthitungDenda.getKODE_ID_ESPTPD()+"",order);
                sendmsg = (hitungDenda) sendmsgemail.get(0);
                
                massage += "Npwpd : "+sendmsg.getNPWPD()+" |No Tagihan : "+sendmsg.getKODE_ID_ESPTPD()+" | Masa Pajak : "+indoMonth[sendmsg.getMASA_PAJAK()-1]+" "+sendmsg.getTAHUN_PAJAK()+" | Jumlah Pajak Rp."+decimalFormat.format(sendmsg.getJUMLAH_PAJAK()+sendmsg.getSERVICES())+" | Denda Rp."+decimalFormat.format(sendmsg.getDENDA())+" | Total Bayar Rp."+decimalFormat.format(sendmsg.getHARUS_DIBAYAR())+" | Status : Sukses \n \n \n";
            }
//            stupdate = "SUCCES";
//            cekst = "SUCCES";
            if (stupdate.equals("SUCCES") && gagal<=0) {
                status = "SUCCES";
            }
        } catch (Exception ex) {
            error = String.valueOf(ex);
            System.out.println(ex);
        }
        
        if(status.equals("SUCCES") && cekst.equals("SUCCES")){
            try {
                SendeMail("wirasubawa18@gmail.com", "update","0","0","0",massage,"");
            } catch (JSONException ex) {
                Logger.getLogger(PelaporanPajakHandler.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
        
        try {
            result.put("failedcout", massagegagal);
            result.put("error", error);
            result.put("behasil", berhasil);
            result.put("gagal", gagal);
            result.put("status", status);
        } catch (JSONException ex) {
            Logger.getLogger(PelaporanPajakHandler.class.getName()).log(Level.SEVERE, null, ex);
        }
        
        return result;
    }
    //generate kode id npwpd
    synchronized public int generateOid(HttpServletRequest request,HttpServletResponse respon,int cmd,int angsuran,CtrlESPTPD ctrlESPTPD,String user,String userid,ESPTPD getdataOid) throws JSONException{
        Vector listgetOid = new Vector();//PstESPTPD.getOid(start, amount,getdataOid);
        double totalPiutang = 0;
        int length = 0;
        int err = 0;
        long oid = 0;
        
        if(listgetOid.size()==0){
           oid = 10000001;
           //err = ctrlESPTPD.action(cmd, 0, request,0,0,oid,user,userid);
           getdataOid.seteOid(oid);
        }else{
            for (int i =0 ; i<=listgetOid.size()-1;i++){
                getdataOid = (ESPTPD) listgetOid.get(i);
                oid = getdataOid.geteOid()+1;
//                err = ctrlESPTPD.action(cmd, 0, request,angsuran,0,oid,user,userid);
                getdataOid.seteOid(oid);
            }
        }
        return err;
    }
        
    //convert npwpd
    public String npwpdconvert(String datanpwpd){
        String datanpwpd1 ="";
        String index ="";

        //memisah data menjadi array
        String strArray[] = datanpwpd.split("");
        for(int i=0; i < strArray.length; i++){
            if (strArray[i].equals(".")) {
                index +=i+",";
            }else{
                datanpwpd1 +=strArray[i];
            }
        }

        //menambah format titik
        String npwpdsearch = "";
        String stradd[] = datanpwpd1.split("");
        for(int i=0; i < stradd.length; i++){
            if (i == 1) {
                npwpdsearch += stradd[i]+".";
            }else if (i == 2) {
                npwpdsearch += stradd[i]+".";
            }else if (i == 8) {
                npwpdsearch += stradd[i]+".";
            }else if (i == 10) {
                npwpdsearch += stradd[i]+".";
            }else{
                npwpdsearch += stradd[i];
            }
        }
        return npwpdsearch;
    }
    //mengambil jumlah piutang dan jmlh angsuran
    public JSONObject listPiuatng (HttpServletRequest request, HttpServletResponse response,String dtpiutang ){
        JSONObject result = new JSONObject();
       
        String[] cols = {""+PstHitungPiutang.fieldNames[PstHitungPiutang.FLD_MASA_PAJAK]+""};
                         
        int amount = 10;
        int start = 0;
        int col = 0;
        String dir = "asc";
        String sStart = request.getParameter("iDisplayStart");
        String sAmount = request.getParameter("iDisplayLength");
        String sCol = request.getParameter("iSortCol_0");
        String sdir = request.getParameter("sSortDir_0");
        
        if (sStart != null) {
            start = Integer.parseInt(sStart);
            if (start < 0) {
                start = 0;
            }
        }
        if (sAmount != null) {
            amount = Integer.parseInt(sAmount);
            if (amount < 10) {
                amount = 10;
            }
        }
        if (sCol != null) {
            col = Integer.parseInt(sCol);
            if (col < 0)
                col = 0;
        }
        if (sdir != null) {
            if (!sdir.equals("asc"))
            dir = "desc";
        }
        
        String whereClause = "";
        
      
        int total = -1;
        Vector listJenisKetetapan = PstHitungPiutang.listJoin(0,0, whereClause, "",dtpiutang);
        total =listJenisKetetapan.size();
        String colName = cols[col];
        this.amount = amount;
        this.searchTerm = request.getParameter("sSearch");
        this.colName = colName;
        this.dir = dir;
        this.start = start;
        this.colOrder = col;
        
        try {
            result = getDataPiutang(total, request,response,dtpiutang);
        } catch(Exception ex){
            System.out.println(ex);
        }
       
       return result;
    }
    public JSONObject getDataPiutang(int total, HttpServletRequest request,HttpServletResponse respon,String dtpiutang) throws JSONException{
        int totalAfterFilter = total;
        JSONObject result = new JSONObject();
        JSONArray array = new JSONArray();
        String approot = request.getParameter("approot");
        ViewPembayaran dataPiutang = new ViewPembayaran();
        String order ="";
        String datanpwpd = "";
        
        //format decimal
      
        String pattern = "###,###.###";
        DecimalFormat decimalFormat = new DecimalFormat(pattern);

        String whereClause = "";  
        
        if (this.colOrder>=0){
            order += ""+PstViewPembayaran.TBL_VIEW_E_SPTPD+"."+colName+" "+dir+"";
        }
        
        Vector listDataPiutang = PstHitungPiutang.listJoin(start, amount,whereClause,order,dtpiutang);
        double totalPiutang = 0;
        JSONArray ja = new JSONArray();
        DecimalFormat df = new DecimalFormat("#.##");
        
        for (int i =0 ; i<=listDataPiutang.size()-1;i++){
            dataPiutang= (ViewPembayaran) listDataPiutang.get(i);
            
            
           // int bln_angsuran = jmlh_angsuran(Integer.parseInt(dataPiutang.getMASA_PAJAK()),Integer.parseInt(dataPiutang.getTAHUN_PAJAK()));
            
            totalPiutang=totalPiutang+dataPiutang.getHARUS_DIBAYAR();//keselu_denda(Integer.parseInt(dataPiutang.getMASA_PAJAK()),Integer.parseInt(dataPiutang.getTAHUN_PAJAK()),dataPiutang.getJUMLAH_PAJAK())));//jmh piutang
            
        }
        ja.put(decimalFormat.format(totalPiutang));
        
        array.put(ja);
        
        totalAfterFilter = total;
        
        try {
            result.put("jmldenda", array);
        } catch (Exception e) {

        }
        return result;
    }
    
    //tampil Jenis Ketetapan
    public JSONObject listJenisKetetapan (HttpServletRequest request, HttpServletResponse response,String level){
        JSONObject result = new JSONObject();
       
        String[] cols = {""+PstViewJenisKetetapan.fieldNames[PstViewJenisKetetapan.FLD_JENIS_KETETAPAN]+""};
      
        int amount = 10;
        int start = 0;
        int col = 0;
        String dir = "asc";
        String sStart = request.getParameter("iDisplayStart");
        String sAmount = request.getParameter("iDisplayLength");
        String sCol = request.getParameter("iSortCol_0");
        String sdir = request.getParameter("sSortDir_0");
        
        if (sStart != null) {
            start = Integer.parseInt(sStart);
            if (start < 0) {
                start = 0;
            }
        }
        if (sAmount != null) {
            amount = Integer.parseInt(sAmount);
            if (amount < 10) {
                amount = 10;
            }
        }
        if (sCol != null) {
            col = Integer.parseInt(sCol);
            if (col < 0)
                col = 0;
        }
        if (sdir != null) {
            if (!sdir.equals("asc"))
            dir = "desc";
        }
        
        String whereClause = "";
        
      
        int total = -1;
        Vector listJenisKetetapan = PstViewJenisKetetapan.listJoin(0,0, whereClause, "",level);
        total =listJenisKetetapan.size();
        String colName = cols[col];
        this.amount = amount;
        this.searchTerm = request.getParameter("sSearch");
        this.colName = colName;
        this.dir = dir;
        this.start = start;
        this.colOrder = col;
        
        try {
            result = getDataViewJenisKetetapan(total, request,response,level);
        } catch(Exception ex){
            System.out.println(ex);
        }
       
       return result;
    }
    public JSONObject getDataViewJenisKetetapan(int total, HttpServletRequest request,HttpServletResponse respon,String level) throws JSONException{
        int totalAfterFilter = total;
        JSONObject result = new JSONObject();
        JSONArray array = new JSONArray();
        String approot = request.getParameter("approot");
        ViewJenisKetetapan viewJenisKetetapan = new ViewJenisKetetapan();
        String order ="";
        String datanpwpd = "";
        
        //format decimal
      
        String pattern = "###,###.###";
        DecimalFormat decimalFormat = new DecimalFormat(pattern);

        String whereClause = "";  
        
        if (this.colOrder>=0){
            order += ""+PstViewPembayaran.TBL_VIEW_E_SPTPD+"."+colName+" "+dir+"";
        }
        
        Vector listViewJenisKetetapan = PstViewJenisKetetapan.listJoin(start, amount,whereClause,order,level);
        
        for (int i =0 ; i<=listViewJenisKetetapan.size()-1;i++){
            viewJenisKetetapan= (ViewJenisKetetapan) listViewJenisKetetapan.get(i);
            JSONArray ja = new JSONArray();
            ja.put("<option id='ketepanname' value='"+viewJenisKetetapan.getId_ketetapan()+"'>"+viewJenisKetetapan.getKetetapan()+"</option>");
            array.put(ja);
        }
        
        totalAfterFilter = total;
        
        try {
            result.put("aaData", array);
        } catch (Exception e) {

        }
        return result;
    }
    
    //tampil hasil npwpd
    public JSONObject listViewNpwpd (HttpServletRequest request, HttpServletResponse response, String npwpd){
        JSONObject result = new JSONObject();
       
        String[] cols = {""+PstViewNpwpd.fieldNames[PstViewPembayaran.FLD_NPWPD]+""};
      
        int amount = 10;
        int start = 0;
        int col = 0;
        String dir = "asc";
        String sStart = request.getParameter("iDisplayStart");
        String sAmount = request.getParameter("iDisplayLength");
        String sCol = request.getParameter("iSortCol_0");
        String sdir = request.getParameter("sSortDir_0");
        
        if (sStart != null) {
            start = Integer.parseInt(sStart);
            if (start < 0) {
                start = 0;
            }
        }
        if (sAmount != null) {
            amount = Integer.parseInt(sAmount);
            if (amount < 10) {
                amount = 10;
            }
        }
        if (sCol != null) {
            col = Integer.parseInt(sCol);
            if (col < 0)
                col = 0;
        }
        if (sdir != null) {
            if (!sdir.equals("asc"))
            dir = "desc";
        }
        
        String whereClause = "`NPWPD` LIKE '%"+npwpd+"%' LIMIT 10";
        
      
        int total = -1;
        Vector listViewNpwpd = PstViewNpwpd.listJoin(0,0, whereClause, "");
        total =listViewNpwpd.size();
        String colName = cols[col];
        this.amount = amount;
        this.searchTerm = request.getParameter("sSearch");
        this.colName = colName;
        this.dir = dir;
        this.start = start;
        this.colOrder = col;
        
        try {
            result = getDataViewNpwpd(total, request,response,npwpd);
        } catch(Exception ex){
            System.out.println(ex);
        }
       
       return result;
    }
    public JSONObject getDataViewNpwpd(int total, HttpServletRequest request,HttpServletResponse respon,String npwpd) throws JSONException{
        int totalAfterFilter = total;
        JSONObject result = new JSONObject();
        JSONArray array = new JSONArray();
        String approot = request.getParameter("approot");
        ViewNpwpd viewNpwpd = new ViewNpwpd();
        String order ="";
        String datanpwpd = "";
        
        //format decimal
      
        String pattern = "###,###.###";
        DecimalFormat decimalFormat = new DecimalFormat(pattern);

        String whereClause = "`NPWPD` LIKE '%"+npwpd+"%' LIMIT 10";
        
        if (this.colOrder>=0){
            //order += ""+PstViewPembayaran.TBL_VIEW_E_SPTPD+"."+colName+" "+dir+"";
        }
        
        Vector listViewNpwpd = PstViewNpwpd.listJoin(start, amount,whereClause,order);
        
        for (int i =0 ; i<=listViewNpwpd.size()-1;i++){
            viewNpwpd = (ViewNpwpd) listViewNpwpd.get(i);
            JSONArray ja = new JSONArray();
            ja.put("<button class='no-npwpd' data-id='"+viewNpwpd.getNpwpd()+"'>"+viewNpwpd.getNpwpd()+"</button>");
            array.put(ja);
        }
        
        totalAfterFilter = total;
        
        try {
            result.put("aaData", array);
        } catch (Exception e) {

        }
        return result;
    }
    
    
    //hitung jumlah denda
    public double denda(int tempo_bl,int tempo_th,double jmhlpajak,double services){
        DecimalFormat df = new DecimalFormat("#.##");
        double persen_den = denda_perbln(tempo_bl, tempo_th)/100;
        double jml_denda = persen_den * (jmhlpajak+services) ;
        double tot_den = Double.valueOf(df.format(jml_denda));
        return tot_den;
    }
    //hitung yang harus di bayar
    public double keselu_denda(int tempo_bl,int tempo_th,double jmhlpajak,double services){
        double persen_den = denda_perbln(tempo_bl, tempo_th)/100;
        double jml_denda = ( persen_den * (jmhlpajak+services) )+ (jmhlpajak+services);
        return jml_denda;
    }
    //hitung jmlh denda setiap bulan 2%
    public String keselu_denda_per(int jmhangsuran,double harus_byr,double services){
        double persen_den = 0.02;
        
        String data ="";
        for(int i = 1;i<=jmhangsuran;i++){
            double jmlh_bayartmp = ( persen_den * (harus_byr+services) )+ (harus_byr+services);
            persen_den = persen_den + 0.02;
            data += jmlh_bayartmp;
        }
        return data;
    }
    //hitung jmlh angsuran
    public int jmlh_angsuran(int tempo_bulan,int bts_tahun){
        int bts_bulan = tempo_bulan;
        int tahun = 12;
        int persenDenda = 2;
        int tglBatasDenda = Integer.parseInt(systemProperty.getValue());

        Calendar cal = Calendar.getInstance();
        cal.setTime(new Date());
        int nowDate = cal.get(Calendar.DATE);
        int currentYear = cal.get(Calendar.YEAR);
        int month = cal.get(Calendar.MONTH);

        int nowMonth = month+1;

        int totTahun = (currentYear - bts_tahun)*tahun;
        //alert(totTahun);
        int totBulan = (totTahun - bts_bulan) + nowMonth;

        if(nowDate < tglBatasDenda){
            totBulan=totBulan-1;
        }
        return totBulan;
    }
   
    //hitung besar denda
    public double denda_perbln(int tempo_bulan,int bts_tahun){
        int bts_bulan = tempo_bulan;
        int tahun = 12;
        int persenDenda = 2;
        
        Vector listViewSysProp = PstSystemProperty.list(0, 0, "`SYSPROP_ID`=504404721012714166", ""); 
        systemProperty = (SystemProperty) listViewSysProp.get(0);
    
        int tglBatasDenda = Integer.parseInt(systemProperty.getValue());

        Calendar cal = Calendar.getInstance();
        cal.setTime(new Date());
        int nowDate = cal.get(Calendar.DATE);
        int currentYear = cal.get(Calendar.YEAR);
        int month = cal.get(Calendar.MONTH);

        int nowMonth = month+1;

        int totTahun = (currentYear - bts_tahun)*tahun;
        //alert(totTahun);
        int totBulan = (totTahun - bts_bulan) + nowMonth;
        
        if(nowDate < tglBatasDenda){
            totBulan=totBulan-1;
        }
        int totPersenDenda = totBulan*2; 
        //alert(totPersenDenda);
        //maksimal denda 48%
        
        String min = String.valueOf(totPersenDenda);
        String[] dendas = min.split("");
        
        if(currentYear<=bts_tahun){
            if (nowMonth<=tempo_bulan) {
                totPersenDenda = 0;
            }else if (nowMonth<=tempo_bulan || currentYear<bts_tahun) {
                totPersenDenda = 0;
            }
        }
        
        if (totPersenDenda>=48){totPersenDenda = 48;}
        return totPersenDenda;
    }
    public void fecx_denda(){
    
    }
    //update denda
    public String updatedenda(String kodeIdup,double denda,double hrs_bayar,String user,String userid){
        String msgstatus = "";
        try {
            Vector listESPTPD = PstESPTPD.list(0, 0, "KODE_ID_ESPTPD='"+kodeIdup+"'", "");
            if(listESPTPD.size()>0){
                try{
                    ESPTPD updateDenda = (ESPTPD)listESPTPD.get(0);
                    updateDenda.setOID(Long.valueOf(kodeIdup));
                    updateDenda.setEDenda(denda);
                    updateDenda.setEHarusBayar(hrs_bayar);
                    updateDenda.setStatusDoc(1);
                    long oid = PstESPTPD.updatedenda(updateDenda,user,userid);
                    if(oid==0){
                        msgstatus = "SUCCES";
                    }
                }catch(Exception ec){
                }
            }
        } catch (Exception exc) {
            System.out.println(exc);
        }
        return msgstatus;
    }
    
    public String updatelapor(String kodeIdup,String masapajak,String tahun,String user,String userid){
        String msgstatus = "";
        try {
            Vector listESPTPD = PstESPTPD.list(0, 0, "KODE_ID_ESPTPD='"+kodeIdup+"'", "");
            if(listESPTPD.size()>0){
                try{
                    ESPTPD updateDenda = (ESPTPD)listESPTPD.get(0);
                    updateDenda.setOID(Long.valueOf(kodeIdup));
                    updateDenda.setEMasaPajak(masapajak);
                    updateDenda.setETahunPajak(tahun);
                    long oid = PstESPTPD.updatemasapajak(updateDenda,user,userid);
                    if(oid==0){
                        msgstatus ="SUCCES";
                        
                        String ditail = "Masa Pajak : "+masapajak+" | Tahun Pajak : "+tahun+" ";
                        String urlaction = "http://localhost:8080/dTaxintegration/PelaporanPajakHandler?command=1346&kodeoid="+kodeIdup+"&username="+user+"&userid="+userid+"";
                        log_office logSysHistory = new log_office();
                        logSysHistory.updatetLog( Long.parseLong(kodeIdup) , ditail, TBL_ESPTPD, user, urlaction, Long.parseLong(userid));
                    }
                }catch(Exception ec){
                }
            }
        } catch (Exception ex) {
             System.out.println(ex);
        }
        return msgstatus;
    }
    
    public String drawList(Vector objectClass, String approot) {
        //2
        ControlList ctrlist = new ControlList();
        
        ctrlist.addHeader("NPWPD","10%");
        ctrlist.addHeader("Masa Pajak", "10%");
        ctrlist.addHeader("Tahun Pajak", "10%");
        ctrlist.addHeader("Jumlah Omset", "10%");
        ctrlist.addHeader("Tarif", "10%");
	ctrlist.addHeader("Jumlah Pajak","10%");
	ctrlist.addHeader("Service Tax","10%");
        ctrlist.addHeader("Denda","10%");
	ctrlist.addHeader("Pengurangan","10%");
	ctrlist.addHeader("Harus Diabayar","10%");
	ctrlist.addHeader("Keterangan","10%");
	
        ctrlist.setLinkSufix("");
        Vector lstData = ctrlist.getData();
        Vector lstLinkData = ctrlist.getLinkData();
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
	    "Desember"
	};
	Calendar cal = Calendar.getInstance();
	cal.setTime(new Date());
	int month = cal.get(Calendar.MONTH);
        //membuat link menuju ke edit
        //ctrlist.setLinkPrefix("javascript:cmdEdit('");
        //ctrlist.setLinkSufix("')");
        ctrlist.reset();
        
        int index = -1;
        DecimalFormat numberFormat = (DecimalFormat) DecimalFormat.getCurrencyInstance();
	DecimalFormatSymbols numberFormatSymbol = new DecimalFormatSymbols();
	
	numberFormatSymbol.setCurrencySymbol("Rp. ");
	numberFormatSymbol.setMonetaryDecimalSeparator('.');
	numberFormatSymbol.setGroupingSeparator(',');
	
	numberFormat.setDecimalFormatSymbols(numberFormatSymbol);
        Vector rowx = new Vector(1,1);
        for(int i = 0; i < objectClass.size(); i++) {
            ESPTPD esptpd = (ESPTPD) objectClass.get(i);
            
            rowx = new Vector(1,1);
	    rowx.add(""+esptpd.getENPWPD());
            
	    rowx.add(""+indoMonth[Integer.parseInt(esptpd.getEMasaPajak())-1]);
            rowx.add(""+esptpd.getETahunPajak());
	    rowx.add(""+numberFormat.format(Double.parseDouble(esptpd.getEJumlahOmzet())));
	    rowx.add(""+esptpd.getETarif());
	    rowx.add(""+numberFormat.format(esptpd.getEJumlahPajak()));
	    rowx.add(""+numberFormat.format(esptpd.getEServiceTax()));
	    rowx.add(""+numberFormat.format(esptpd.getEDenda()));
	    rowx.add(""+numberFormat.format(esptpd.getEPengurangan()));
	    rowx.add(""+numberFormat.format(esptpd.getEHarusBayar()));
	    rowx.add(""+esptpd.getEKeterangan());
            
	    lstData.add(rowx);
        }
        
        
        return ctrlist.drawBootstrapStrip();
    }
    
    public String drawListOnline(Vector objectClass, String approot) {
        //2
        ControlList ctrlist = new ControlList();
        
        ctrlist.addHeader("NPWPD","10%");
        ctrlist.addHeader("Tanggal", "10%");
        ctrlist.addHeader("Masa Pajak", "10%");
        ctrlist.addHeader("Tahun Pajak", "10%");
        ctrlist.addHeader("Pokok", "10%");
	ctrlist.addHeader("Denda","10%");
	ctrlist.addHeader("Jumlah","10%");
	
        ctrlist.setLinkSufix("");
        Vector lstData = ctrlist.getData();
        Vector lstLinkData = ctrlist.getLinkData();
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
	    "Desember"
	};
	Calendar cal = Calendar.getInstance();
	cal.setTime(new Date());
	int month = cal.get(Calendar.MONTH);
        //membuat link menuju ke edit
        //ctrlist.setLinkPrefix("javascript:cmdEdit('");
        //ctrlist.setLinkSufix("')");
        ctrlist.reset();
        
        int index = -1;
        DecimalFormat numberFormat = (DecimalFormat) DecimalFormat.getCurrencyInstance();
	DecimalFormatSymbols numberFormatSymbol = new DecimalFormatSymbols();
	
	numberFormatSymbol.setCurrencySymbol("Rp. ");
	numberFormatSymbol.setMonetaryDecimalSeparator('.');
	numberFormatSymbol.setGroupingSeparator(',');
	
	numberFormat.setDecimalFormatSymbols(numberFormatSymbol);
        Vector rowx = new Vector(1,1);
        for(int i = 0; i < objectClass.size(); i++) {
            PaymentPhr paymentPhr = (PaymentPhr) objectClass.get(i);
            
            rowx = new Vector(1,1);
	    rowx.add(""+paymentPhr.getNpwpd());
            rowx.add(""+paymentPhr.getTanggal());
	    rowx.add(""+indoMonth[Integer.parseInt(paymentPhr.getMasaPajak())-1]);
            rowx.add(""+paymentPhr.getTahunPajak());
	    rowx.add(""+numberFormat.format(paymentPhr.getPokok()));
	    rowx.add(""+numberFormat.format(paymentPhr.getDenda()));
	    rowx.add(""+numberFormat.format(paymentPhr.getJumlahBayar()));
            
	    lstData.add(rowx);
        }
        
        
        return ctrlist.drawBootstrapStrip();
    }
    
    public String drawListCompare(Vector objectClass, String approot) {
        //2
        ControlList ctrlist = new ControlList();
        
        ctrlist.addHeader("NPWPD","10%");
        ctrlist.addHeader("Masa Pajak", "10%");
        ctrlist.addHeader("Tahun Pajak", "10%");
        ctrlist.addHeader("Jumlah Omset", "10%");
        ctrlist.addHeader("Tarif", "10%");
	ctrlist.addHeader("Jumlah Pajak","10%");
	ctrlist.addHeader("Service Tax","10%");
        ctrlist.addHeader("Denda","10%");
	ctrlist.addHeader("Pengurangan","10%");
	ctrlist.addHeader("Harus Diabayar","10%");
	ctrlist.addHeader("Keterangan","10%");
	ctrlist.addHeader("Aksi","10%");
	
        ctrlist.setLinkSufix("");
        Vector lstData = ctrlist.getData();
        Vector lstLinkData = ctrlist.getLinkData();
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
	    "Desember"
	};
	Calendar cal = Calendar.getInstance();
	cal.setTime(new Date());
	int month = cal.get(Calendar.MONTH);
        //membuat link menuju ke edit
        //ctrlist.setLinkPrefix("javascript:cmdEdit('");
        //ctrlist.setLinkSufix("')");
        ctrlist.reset();
        
        int index = -1;
        DecimalFormat numberFormat = (DecimalFormat) DecimalFormat.getCurrencyInstance();
	DecimalFormatSymbols numberFormatSymbol = new DecimalFormatSymbols();
	
	numberFormatSymbol.setCurrencySymbol("Rp. ");
	numberFormatSymbol.setMonetaryDecimalSeparator('.');
	numberFormatSymbol.setGroupingSeparator(',');
	
	numberFormat.setDecimalFormatSymbols(numberFormatSymbol);
        Vector rowx = new Vector(1,1);
        for(int i = 0; i < objectClass.size(); i++) {
            CompareEsptpd compareEsptpd = (CompareEsptpd) objectClass.get(i);
            
            rowx = new Vector(1,1);
	    rowx.add(""+compareEsptpd.getCompareENpwpd());
            
	    rowx.add(""+indoMonth[Integer.parseInt(compareEsptpd.getCompareEMasaPajak())-1]);
            rowx.add(""+compareEsptpd.getCompareETahunPajak());
	    rowx.add(""+numberFormat.format(Double.parseDouble(compareEsptpd.getCompareEJumlahOmzet())));
	    rowx.add(""+compareEsptpd.getCompareETarif());
	    rowx.add(""+numberFormat.format(compareEsptpd.getCompareEJumlahPajak()));
	    rowx.add(""+numberFormat.format(compareEsptpd.getCompareEServiceTax()));
	    rowx.add(""+numberFormat.format(compareEsptpd.getCompareEDenda()));
	    rowx.add(""+numberFormat.format(compareEsptpd.getCompareEPengurangan()));
	    rowx.add(""+numberFormat.format(compareEsptpd.getCompareEHarusBayar()));
            rowx.add("Status");
	    rowx.add(""+compareEsptpd.getCompareEKeterangan());
	    String datalampiran= "<div class=\"dropdown\">\n" 
                    + "<button class=\"btn btn-success dropdown-toggle\" type=\"button\" id=\"menu1\" data-toggle=\"dropdown\">Action\n" 
                    + "</button>\n" 
                    + "<ul class=\"dropdown-menu \" role=\"menu\" aria-labelledby=\"menu1\" style=\"position: absolute;top:-10%;margin-left:-200%\">\n"
                    + "<li class='editLaporan' data-masa-pajak='"+compareEsptpd.getCompareEMasaPajak()+"'"
                    + "data-tahun-pajak='"+compareEsptpd.getCompareETahunPajak()+"' "
                    + "data-npwpd='"+compareEsptpd.getCompareENpwpd()+"' "
                    + "data-approot='"+approot+"'"
                    + "role=\"presentation\"><a role=\"menuitem\" tabindex=\"-1\" href=\"#\">"
                    + "<i class=\"icon icon-pencil\"></i> Edit</a></li>\n" 
                    + "<li class=\"divider\"></li>\n" 
                    + "<li class='printLaporan' data-masa-pajak='"+compareEsptpd.getCompareEMasaPajak()+"'"
                    + "data-tahun-pajak='"+compareEsptpd.getCompareETahunPajak()+"' "
                    + "data-npwpd='"+compareEsptpd.getCompareENpwpd()+"' "
                    + "data-approot='"+approot+"'"
                    + "data-lampiran='1'"
                    + "role=\"presentation\"><a role=\"menuitem\" tabindex=\"-1\" href=\"#\">"
                    + "<i class=\"icon icon-print\"></i> Cetak Lampiran 1</a></li>\n" ;
                            
                    if(AppSetting.LAMPIRAN_PRINT==AppSetting.DISPENDA_GIANYAR){
                        datalampiran=datalampiran
                    + "<li class='printLaporan' data-masa-pajak='"+compareEsptpd.getCompareEMasaPajak()+"'"
                    + "data-tahun-pajak='"+compareEsptpd.getCompareETahunPajak()+"' "
                    + "data-npwpd='"+compareEsptpd.getCompareENpwpd()+"' "
                    + "data-approot='"+approot+"'"
                    + "data-lampiran='2'"
                    + "role=\"presentation\"><a role=\"menuitem\" tabindex=\"-1\" href=\"#\">"
                    + "<i class=\"icon icon-print\"></i> Cetak Lampiran 2</a></li>\n" 

                    + "<li class='printLaporan' data-masa-pajak='"+compareEsptpd.getCompareEMasaPajak()+"'"
                    + "data-tahun-pajak='"+compareEsptpd.getCompareETahunPajak()+"' "
                    + "data-npwpd='"+compareEsptpd.getCompareENpwpd()+"' "
                    + "data-approot='"+approot+"'"
                    + "data-lampiran='3'"
                    + "role=\"presentation\"><a role=\"menuitem\" tabindex=\"-1\" href=\"#\">"
                    + "<i class=\"icon icon-print\"></i> Cetak Lampiran 3</a></li>\n" 
                    + "<li class='printLaporan' data-masa-pajak='"+compareEsptpd.getCompareEMasaPajak()+"'"
                    + "data-tahun-pajak='"+compareEsptpd.getCompareETahunPajak()+"' "
                    + "data-npwpd='"+compareEsptpd.getCompareENpwpd()+"' "
                    + "data-approot='"+approot+"'"
                    + "data-lampiran='4'"
                    + "role=\"presentation\"><a role=\"menuitem\" tabindex=\"-1\" href=\"#\">"
                    + "<i class=\"icon icon-print\"></i> Cetak Lampiran 4</a></li>\n" 
                    + "<li class='printLaporan' data-masa-pajak='"+compareEsptpd.getCompareEMasaPajak()+"'"
                    + "data-tahun-pajak='"+compareEsptpd.getCompareETahunPajak()+"' "
                    + "data-npwpd='"+compareEsptpd.getCompareENpwpd()+"' "
                    + "data-approot='"+approot+"'"
                    + "data-lampiran='5'"
                    + "role=\"presentation\"><a role=\"menuitem\" tabindex=\"-1\" href=\"#\">"
                    + "<i class=\"icon icon-print\"></i> Cetak Lampiran 5</a></li>\n" 
                    + "<li class='printLaporan' data-masa-pajak='"+compareEsptpd.getCompareEMasaPajak()+"'"
                    + "data-tahun-pajak='"+compareEsptpd.getCompareETahunPajak()+"' "
                    + "data-npwpd='"+compareEsptpd.getCompareENpwpd()+"' "
                    + "data-approot='"+approot+"'"
                    + "data-lampiran='6'"
                    + "role=\"presentation\"><a role=\"menuitem\" tabindex=\"-1\" href=\"#\">"
                    + "<i class=\"icon icon-print\"></i> Cetak Lampiran 6</a></li>\n" 
                    + "<li class='printLaporan' data-masa-pajak='"+compareEsptpd.getCompareEMasaPajak()+"'"
                    + "data-tahun-pajak='"+compareEsptpd.getCompareETahunPajak()+"' "
                    + "data-npwpd='"+compareEsptpd.getCompareENpwpd()+"' "
                    + "data-approot='"+approot+"'"
                    + "data-lampiran='7'"
                    + "role=\"presentation\"><a role=\"menuitem\" tabindex=\"-1\" href=\"#\">"
                    + "<i class=\"icon icon-print\"></i> Cetak Lampiran 7</a></li>\n" 

                    + "</ul>\n" 
                                    + "</div>";
                    } 
            rowx.add(""+datalampiran);
	    lstData.add(rowx);
        }
        
        
        return ctrlist.drawBootstrapStrip();
    }
    
    public JSONObject listCompareESPTPD (HttpServletRequest request, HttpServletResponse response,String user,String kategori,String tglawal,String tglakhir,String massap,String tahunp,String typecari){
        JSONObject result = new JSONObject();
       
        String[] cols = {""+PstCompareEsptpd.fieldNames[PstCompareEsptpd.FLD_NPWPD]+"", 
                         ""+PstCompareEsptpd.fieldNames[PstCompareEsptpd.FLD_NAMA_USAHA]+"", 
                         ""+PstCompareEsptpd.fieldNames[PstCompareEsptpd.FLD_MASA_PAJAK]+"", 
                         ""+PstCompareEsptpd.fieldNames[PstCompareEsptpd.FLD_TAHUN_PAJAK]+"",
                         ""+PstCompareEsptpd.fieldNames[PstCompareEsptpd.FLD_JUMLAH_PAJAK]+"",
                         ""+PstCompareEsptpd.fieldNames[PstCompareEsptpd.FLD_DENDA]+"",
                         ""+PstCompareEsptpd.fieldNames[PstCompareEsptpd.FLD_HARUS_DIBAYAR]+""};
    
        
        int amount = 10;
        int start = 0;
        int col = 0;
        String dir = "asc";
        String sStart = request.getParameter("iDisplayStart");
        String sAmount = request.getParameter("iDisplayLength");
        String sCol = request.getParameter("iSortCol_0");
        String sdir = request.getParameter("sSortDir_0");
        
        if (sStart != null) {
            start = Integer.parseInt(sStart);
            if (start < 0) {
                start = 0;
            }
        }
        if (sAmount != null) {
            amount = Integer.parseInt(sAmount);
            if (amount < 10) {
                amount = 10;
            }
        }
        if (sCol != null) {
            col = Integer.parseInt(sCol);
            if (col < 0)
                col = 0;
        }
        if (sdir != null) {
            if (!sdir.equals("asc"))
            dir = "desc";
        }
        String whereClause = "view_simpatda_belum_bayar."+PstAppUserWP.fieldNames[PstAppUserWP.FLD_NPWPD]+"='"+user+"'";
        
        //Vector listCompareESPTPD = PstCompareEsptpd.listJoin(0, 0, whereClause, "",kategori,tglawal,tglakhir);
        
        Vector listCompareESPTPD = PstCompareEsptpd.listJoinDenda(0, 0,whereClause, "",kategori,tglawal,tglakhir,massap,tahunp,typecari);
        
        int total = -1;
        total =listCompareESPTPD.size();
        String colName = cols[col];
        this.amount = amount;
        this.searchTerm = request.getParameter("sSearch");
        this.colName = colName;
        this.dir = dir;
        this.start = start;
        this.colOrder = col;
        
        try {
            result = getDataCompareESPTPD(total, request,user,kategori,tglawal,tglakhir,massap,tahunp,typecari);
        } catch(Exception ex){
            System.out.println(ex);
        }
       
       return result;
    }
    
    public JSONObject getDataCompareESPTPD(int total, HttpServletRequest request,String user,String kategori,String tglawal,String tglakhir,String massap,String tahunp,String typecari) throws JSONException{
        
        int totalAfterFilter = total;
        JSONObject result = new JSONObject();
        JSONArray array = new JSONArray();
        String approot = request.getParameter("approot");
        CompareEsptpd compareEsptpd = new CompareEsptpd();
        String order ="";
        
        //format decimal
      
        String pattern = "###,###.###";
        DecimalFormat decimalFormat = new DecimalFormat(pattern);

        
        
        String whereClause = "view_simpatda_belum_bayar."+PstAppUserWP.fieldNames[PstAppUserWP.FLD_NPWPD]+"='"+user+"'";
        
        if (this.searchTerm == null){
            whereClause += "";                  
        }else{
            whereClause +=" and(";
            whereClause +=" view_e_sptpd."+PstCompareEsptpd.fieldNames[PstCompareEsptpd.FLD_NPWPD]+" like '%"+this.searchTerm+"%'";
            whereClause +=" or view_simpatda_belum_bayar."+PstCompareEsptpd.fieldNames[PstCompareEsptpd.FLD_NPWPD]+" like '%"+this.searchTerm+"%'";
            whereClause +=" or "+PstCompareEsptpd.fieldNames[PstCompareEsptpd.FLD_MASA_PAJAK]+" like '%"+this.searchTerm+"%'";
            whereClause +=" or "+PstCompareEsptpd.fieldNames[PstCompareEsptpd.FLD_TAHUN_PAJAK]+" like '%"+this.searchTerm+"%'";
            whereClause +=" or "+PstCompareEsptpd.fieldNames[PstCompareEsptpd.FLD_JUMLAH_PAJAK]+" like '%"+this.searchTerm+"%'";
            whereClause +=" or "+PstCompareEsptpd.fieldNames[PstCompareEsptpd.FLD_DENDA]+" like '%"+this.searchTerm+"%'";
            whereClause +=" or "+PstCompareEsptpd.fieldNames[PstCompareEsptpd.FLD_HARUS_DIBAYAR]+" like '%"+this.searchTerm+"%'";
            whereClause += ")";
        }
        
        if (this.colOrder>=0){
            order += "view_simpatda_belum_bayar."+colName+" "+dir+"";
        }
        
        //Vector listCompareESPTPD = PstCompareEsptpd.listJoin(start, amount,whereClause,order,kategori,tglawal,tglakhir);
        Vector listCompareESPTPD = PstCompareEsptpd.listJoinDenda(start, amount,whereClause,order,kategori,tglawal,tglakhir,massap,tahunp,typecari);
        String button= new String();
        int count=0;
        for (int i =0 ; i<=listCompareESPTPD.size()-1;i++){
            compareEsptpd = (CompareEsptpd) listCompareESPTPD.get(i);
            JSONArray ja = new JSONArray();
            count = count+1;
            double besar_denda = denda_perbln(Integer.valueOf(compareEsptpd.getCompareEMasaPajak()),  Integer.valueOf(compareEsptpd.getCompareETahunPajak()));
            button ="";
//            if(AppSetting.TYPE_APP_BACKOFFICE==AppSetting.APP_PHRH){
//                 ja.put(""+compareEsptpd.getKodeId());
//            }else{
//                 ja.put(""+count);
//            }
            ja.put(compareEsptpd.getCompareENpwpd());
            ja.put(compareEsptpd.getCompareENamaUsaha());
            ja.put(indoMonth[Integer.parseInt(compareEsptpd.getCompareEMasaPajak())-1]);
            ja.put(compareEsptpd.getCompareETahunPajak());
//            ja.put("Rp. "+decimalFormat.format(Double.parseDouble(compareEsptpd.getCompareEJumlahOmzet())));
//            ja.put(compareEsptpd.getCompareETarif());
            ja.put("Rp. "+decimalFormat.format(compareEsptpd.getCompareEJumlahPajak()+compareEsptpd.getCompareEServiceTax()));
//            ja.put("Rp. "+decimalFormat.format(compareEsptpd.getCompareEServiceTax()));
            ja.put("Rp. "+decimalFormat.format(compareEsptpd.getCompareEDenda())+" ("+Math.round(besar_denda)+"%)");
//            ja.put("Rp. "+decimalFormat.format(compareEsptpd.getCompareEPengurangan()));
            ja.put("Rp. "+decimalFormat.format(compareEsptpd.getCompareEHarusBayar()));
            
            //ja.put("<a target=\"_blank\" href='"+approot+"/wpupload/document/"+compareEsptpd.getCompareENpwpd()+"/"+compareEsptpd.getNamaDocumentUpload()+"'>"+compareEsptpd.getNamaDocumentUpload()+"</a>");
            
//            String id = "";
//            if(AppSetting.TYPE_APP_BACKOFFICE == AppSetting.APP_PHRH){
//                id = Long.toString(compareEsptpd.getKodeId());
//            }else{
//                id = compareEsptpd.getCompareENpwpd().replace(".", "");
//            }
//            
//            boolean transferDataBank = PstESPTPD.getCountHistory(id, compareEsptpd.getCompareETahunPajak(),compareEsptpd.getCompareEMasaPajak());
//            if(transferDataBank){
//                ja.put("Data Sudah di Bank");
//            }else{
//                ja.put("Dalam Proses");
//            }
            
            //if(compareEsptpd.getCompareEDenda()==0){
            button += "<div class=\"dropdown\">\n" 
                    + "<button class=\"btn btn-success dropdown-toggle printLaporan\" type=\"button\" id=\"menu1\" data-toggle=\"dropdown\""
                    + "data-masa-pajak='"+compareEsptpd.getCompareEMasaPajak()+"'"
                    + "data-tahun-pajak='"+compareEsptpd.getCompareETahunPajak()+"' "
                    + "data-npwpd='"+compareEsptpd.getCompareENpwpd()+"' "
                    + "data-idbadan='"+compareEsptpd.getKodeId()+"' "
                    + "data-kategori='"+kategori+"' "
                    + "data-approot='"+approot+"'"
                    + "data-lampiran='1'"
                    + "role=\"presentation\""
                    + ">Print\n" 
                    + "</button>\n" ;
//                    + "<ul class=\"dropdown-menu \" role=\"menu\" aria-labelledby=\"menu1\" style=\"position: absolute;top:-10%;margin-left:-200%\">\n"
//                    + "<li class='editLaporan' data-masa-pajak='"+compareEsptpd.getCompareEMasaPajak()+"'"
//                    + "data-tahun-pajak='"+compareEsptpd.getCompareETahunPajak()+"' "
//                    + "data-npwpd='"+compareEsptpd.getCompareENpwpd()+"' "
//                    + "data-approot='"+approot+"'"
//                    + "role=\"presentation\"><a role=\"menuitem\" tabindex=\"-1\" style='cursor:pointer'>"
//                    + "<i class=\"icon icon-pencil\"></i> Edit</a></li>\n" 
//                        
//                    + "<li class='uploadDocument' data-masa-pajak='"+compareEsptpd.getCompareEMasaPajak()+"'"
//                    + "data-tahun-pajak='"+compareEsptpd.getCompareETahunPajak()+"' "
//                    + "data-npwpd='"+compareEsptpd.getCompareENpwpd()+"' "
//                    + "data-approot='"+approot+"'"
//                    + "role=\"presentation\"><a role=\"menuitem\" tabindex=\"-1\" style='cursor:pointer'>"
//                    + "<i class=\"icon icon-upload\"></i> Upload Document</a></li>\n" 
//                    + "<li class=\"divider\"></li>\n" 
                    
//                    + "<li class='printLaporan' data-masa-pajak='"+compareEsptpd.getCompareEMasaPajak()+"'"
//                    + "data-tahun-pajak='"+compareEsptpd.getCompareETahunPajak()+"' "
//                    + "data-npwpd='"+compareEsptpd.getCompareENpwpd()+"' "
//                    + "data-idbadan='"+compareEsptpd.getKodeId()+"' "
//                    + "data-kategori='"+kategori+"' "
//                    + "data-approot='"+approot+"'"
//                    + "data-lampiran='1'"
//                    + "role=\"presentation\"><a role=\"menuitem\" tabindex=\"-1\" style='cursor:pointer'>"
//                    + "<i class=\"icon icon-print\"></i> Cetak Lampiran 1</a></li>\n" ;
            //}
            
            
            if(AppSetting.LAMPIRAN_PRINT==AppSetting.DISPENDA_GIANYAR){
                button=button
                    + "<li class='printLaporan' data-masa-pajak='"+compareEsptpd.getCompareEMasaPajak()+"'"
                    + "data-tahun-pajak='"+compareEsptpd.getCompareETahunPajak()+"' "
                    + "data-npwpd='"+compareEsptpd.getCompareENpwpd()+"' "
                    + "data-approot='"+approot+"'"
                    + "data-lampiran='2'"
                    + "role=\"presentation\"><a role=\"menuitem\" tabindex=\"-1\" style='cursor:pointer'>"
                    + "<i class=\"icon icon-print\"></i> Cetak Lampiran 2</a></li>\n" 
                    + "<li class='printLaporan' data-masa-pajak='"+compareEsptpd.getCompareEMasaPajak()+"'"
                    + "data-tahun-pajak='"+compareEsptpd.getCompareETahunPajak()+"' "
                    + "data-npwpd='"+compareEsptpd.getCompareENpwpd()+"' "
                    + "data-approot='"+approot+"'"
                    + "data-lampiran='3'"
                    + "role=\"presentation\"><a role=\"menuitem\" tabindex=\"-1\" style='cursor:pointer'>"
                    + "<i class=\"icon icon-print\"></i> Cetak Lampiran 3</a></li>\n" 
                    + "<li class='printLaporan' data-masa-pajak='"+compareEsptpd.getCompareEMasaPajak()+"'"
                    + "data-tahun-pajak='"+compareEsptpd.getCompareETahunPajak()+"' "
                    + "data-npwpd='"+compareEsptpd.getCompareENpwpd()+"' "
                    + "data-approot='"+approot+"'"
                    + "data-lampiran='4'"
                    + "role=\"presentation\"><a role=\"menuitem\" tabindex=\"-1\" style='cursor:pointer'>"
                    + "<i class=\"icon icon-print\"></i> Cetak Lampiran 4</a></li>\n" 
                    + "<li class='printLaporan' data-masa-pajak='"+compareEsptpd.getCompareEMasaPajak()+"'"
                    + "data-tahun-pajak='"+compareEsptpd.getCompareETahunPajak()+"' "
                    + "data-npwpd='"+compareEsptpd.getCompareENpwpd()+"' "
                    + "data-approot='"+approot+"'"
                    + "data-lampiran='5'"
                    + "role=\"presentation\"><a role=\"menuitem\" tabindex=\"-1\" style='cursor:pointer'>"
                    + "<i class=\"icon icon-print\"></i> Cetak Lampiran 5</a></li>\n" 
                    + "<li class='printLaporan' data-masa-pajak='"+compareEsptpd.getCompareEMasaPajak()+"'"
                    + "data-tahun-pajak='"+compareEsptpd.getCompareETahunPajak()+"' "
                    + "data-npwpd='"+compareEsptpd.getCompareENpwpd()+"' "
                    + "data-approot='"+approot+"'"
                    + "data-lampiran='6'"
                    + "role=\"presentation\"><a role=\"menuitem\" tabindex=\"-1\" style='cursor:pointer'>"
                    + "<i class=\"icon icon-print\"></i> Cetak Lampiran 6</a></li>\n" 
                    + "<li class='printLaporan' data-masa-pajak='"+compareEsptpd.getCompareEMasaPajak()+"'"
                    + "data-tahun-pajak='"+compareEsptpd.getCompareETahunPajak()+"' "
                    + "data-npwpd='"+compareEsptpd.getCompareENpwpd()+"' "
                    + "data-approot='"+approot+"'"
                    + "data-lampiran='7'"
                    + "role=\"presentation\"><a role=\"menuitem\" tabindex=\"-1\" style='cursor:pointer'>"
                    + "<i class=\"icon icon-print\"></i> Cetak Lampiran 7</a></li>\n" 
                    + "</ul>\n" 
                    + "</div>";
            }
            ja.put(button);
            array.put(ja);
         
        }
        
        totalAfterFilter = total;
        
        try {
            result.put("iTotalRecords", total);
            result.put("iTotalDisplayRecords", totalAfterFilter);
            result.put("aaData", array);
        } catch (Exception e) {
            System.out.print(e);
        }
        
        return result;
    }
    
    public JSONObject listViewAllSimpatda (HttpServletRequest request, HttpServletResponse response,String user,String kategori,String tglawal,String tglakhir,String massap,String tahunp,String typecari){
        JSONObject result = new JSONObject();
       
        String[] cols = {""+PstViewSudahBayar.fieldNames[PstViewSudahBayar.FLD_KODE_ID_ESPTPD]+"", 
                        ""+PstViewSudahBayar.fieldNames[PstViewSudahBayar.FLD_NPWPD]+"", 
                        ""+PstViewSudahBayar.fieldNames[PstViewSudahBayar.FLD_NAMA_BADAN]+"", 
                        ""+PstViewSudahBayar.fieldNames[PstViewSudahBayar.FLD_MASA_PAJAK]+"", 
                        ""+PstViewSudahBayar.fieldNames[PstViewSudahBayar.FLD_TAHUN_PAJAK]+"", 
                        ""+PstViewSudahBayar.fieldNames[PstViewSudahBayar.FLD_JUMLAH_PAJAK]+"",
                        ""+PstViewSudahBayar.fieldNames[PstViewSudahBayar.FLD_DENDA]+"",
                        ""+PstViewSudahBayar.fieldNames[PstViewSudahBayar.FLD_HARUS_DIBAYAR]+"",
                         "ACTION"};
      
        int amount = 10;
        int start = 0;
        int col = 0;
        String dir = "desc";
        String sStart = request.getParameter("iDisplayStart");
        String sAmount = request.getParameter("iDisplayLength");
        String sCol = request.getParameter("iSortCol_1");
        String sdir = request.getParameter("sSortDir_1");
        
        if (sStart != null) {
            start = Integer.parseInt(sStart);
            if (start < 0) {
                start = 0;
            }
        }
        if (sAmount != null) {
            amount = Integer.parseInt(sAmount);
            if (amount < 10) {
                amount = 10;
            }
        }
        if (sCol != null) {
            col = Integer.parseInt(sCol);
            if (col < 0)
                col = 0;
        }
        if (sdir != null) {
            if (!sdir.equals("asc"))
            dir = "desc";
        }
        
        String whereClause = "";
        
        if(user.equals("0")){
            whereClause = "";
        }else{
            //whereClause = ""+PstAppUserWP.TBL_APPUSERWP+"."+PstAppUserWP.fieldNames[PstAppUserWP.FLD_USER_ID]+"='"+user+"'";
        }
      
        int total = -1;
        Vector listViewAllSimpatda = PstViewAllSimpatda.listJoin(0,0, whereClause,"",user,kategori,tglawal,tglakhir,massap,tahunp,typecari);
        total =listViewAllSimpatda.size();
        String colName = cols[col];
        this.amount = amount;
        this.searchTerm = request.getParameter("sSearch");
        this.colName = colName;
        this.dir = dir;
        this.start = start;
        this.colOrder = col;
        
        try {
            result = getDataViewAllSimpatda(total, request,user,kategori,tglawal,tglakhir,massap,tahunp,typecari);
        } catch(Exception ex){
            System.out.println(ex);
        }
       
       return result;
    }
    
    public JSONObject getDataViewAllSimpatda(int total, HttpServletRequest request,String user,String kategori,String tglawal,String tglakhir,String massap,String tahunp,String typecari) throws JSONException{
        
        int totalAfterFilter = total;
        JSONObject result = new JSONObject();
        JSONArray array = new JSONArray();
        String approot = request.getParameter("approot");
        ViewAllSimpatda viewAllSimpatda = new ViewAllSimpatda();
        String order ="";
        
        //format decimal
      
        String pattern = "###,###.###";
        DecimalFormat decimalFormat = new DecimalFormat(pattern);

        String whereClause = "";
        
        if(user.equals("0")){
            whereClause = "";
            if (this.searchTerm == null){
                whereClause += "";                  
            }else{
                whereClause +=" ("+PstViewAllSimpatda.TBL_VIEW_ALL_SIMPATDA+"."+PstViewAllSimpatda.fieldNames[PstViewAllSimpatda.FLD_MASA_PAJAK]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstViewAllSimpatda.TBL_VIEW_ALL_SIMPATDA+"."+PstViewAllSimpatda.fieldNames[PstViewAllSimpatda.FLD_TAHUN_PAJAK]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstViewAllSimpatda.TBL_VIEW_ALL_SIMPATDA+"."+PstViewAllSimpatda.fieldNames[PstViewAllSimpatda.FLD_NAMA_BADAN]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstViewAllSimpatda.TBL_VIEW_ALL_SIMPATDA+"."+PstViewAllSimpatda.fieldNames[PstViewAllSimpatda.FLD_NPWPD]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstViewAllSimpatda.TBL_VIEW_ALL_SIMPATDA+"."+PstViewAllSimpatda.fieldNames[PstViewAllSimpatda.FLD_DENDA]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstViewAllSimpatda.TBL_VIEW_ALL_SIMPATDA+"."+PstViewAllSimpatda.fieldNames[PstViewAllSimpatda.FLD_JUMLAH_PAJAK]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstViewAllSimpatda.TBL_VIEW_ALL_SIMPATDA+"."+PstViewAllSimpatda.fieldNames[PstViewAllSimpatda.FLD_HARUS_DIBAYAR]+" like '%"+this.searchTerm+"%'";
                whereClause += ")";
            }
        }else{
            //whereClause = ""+PstAppUserWP.TBL_APPUSERWP+"."+PstAppUserWP.fieldNames[PstAppUserWP.FLD_USER_ID]+"='"+user+"'";
            
            if (this.searchTerm == null){
                whereClause += "";                  
            }else{
                whereClause +=" ("+PstViewAllSimpatda.fieldNames[PstViewAllSimpatda.FLD_MASA_PAJAK]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstViewAllSimpatda.fieldNames[PstViewAllSimpatda.FLD_TAHUN_PAJAK]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or view_nama_badan."+PstViewAllSimpatda.fieldNames[PstViewAllSimpatda.FLD_NAMA_BADAN]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or view_e_sptpd."+PstViewAllSimpatda.fieldNames[PstViewAllSimpatda.FLD_NPWPD]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstViewAllSimpatda.fieldNames[PstViewAllSimpatda.FLD_DENDA]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstViewAllSimpatda.fieldNames[PstViewAllSimpatda.FLD_JUMLAH_PAJAK]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstViewAllSimpatda.fieldNames[PstViewAllSimpatda.FLD_HARUS_DIBAYAR]+" like '%"+this.searchTerm+"%'";
                whereClause += ")";
            }
        }
        
        
        
        if (this.colOrder>=0){
            //order += ""+PstViewAllSimpatda.TBL_VIEW_ALL_SIMPATDA+"."+colName+" "+dir+"";
            //order += "tgl_input DESC";
        } else {
            
        }
        
        Vector listViewAllSimpatda = PstViewAllSimpatda.listJoin(start, amount,whereClause,order,user,kategori,tglawal,tglakhir,massap,tahunp,typecari);
        
        for (int i =0 ; i<=listViewAllSimpatda.size()-1;i++){
            viewAllSimpatda = (ViewAllSimpatda) listViewAllSimpatda.get(i);
            JSONArray ja = new JSONArray();
            
            try{
                
            ja.put(viewAllSimpatda.getId());
            ja.put(viewAllSimpatda.getNpwpd());
                if(Integer.parseInt(viewAllSimpatda.getMasaPajak())==0){
                    viewAllSimpatda.setMasaPajak("0");
                }
            ja.put(viewAllSimpatda.getNama());
            ja.put(indoMonth[Integer.parseInt(viewAllSimpatda.getMasaPajak())-1]);
            ja.put(viewAllSimpatda.getTahunPajak());
            ja.put("Rp. "+decimalFormat.format(viewAllSimpatda.getJumlah()+viewAllSimpatda.getService()));
            ja.put("Rp. "+decimalFormat.format(viewAllSimpatda.getDenda()));
            ja.put("Rp. "+decimalFormat.format(viewAllSimpatda.getJumlahbayar()));
            
          //  boolean isEsptpd = PstESPTPD.checkESPTDEXIST("NPWPD='"+viewAllSimpatda.getNpwpd()+" and MASA_PAJAK='"+indoMonth[Integer.parseInt(viewAllSimpatda.getMasaPajak())-1]+"' and TAHUN_PAJAK='"+viewAllSimpatda.getTahunPajak()+"'");
//            if(viewAllSimpatda.getStatusDoc() == 0){
//                ja.put("Menunggu Persetujuan Penetapan");
//            }else{
//                ja.put("Ditetapkan");
//            }
            String button = "<div class=\"dropdown\">\n" 
                    + "<button class=\"btn btn-success dropdown-toggle printLaporan\" type=\"button\" id=\"menu1\" data-toggle=\"dropdown\""
                    + "data-masa-pajak='"+viewAllSimpatda.getMasaPajak()+"'"
                    + "data-tahun-pajak='"+viewAllSimpatda.getTahunPajak()+"' "
                    + "data-npwpd='"+viewAllSimpatda.getNpwpd()+"' "
                    + "data-idbadan='"+viewAllSimpatda.getId()+"' "
                    + "data-kategori='"+kategori+"' "
                    + "data-approot='"+approot+"'"
                    + "data-lampiran='1'"
                    + "role=\"presentation\""
                    + ">Print\n" 
                    + "</button>\n" ;
//                    + "<ul class=\"dropdown-menu \" role=\"menu\" aria-labelledby=\"menu1\" style=\"position: absolute;top:-10%;margin-left:-200%\">\n"
//                    + "<li class='printLaporan' data-masa-pajak='"+viewAllSimpatda.getMasaPajak()+"'"
//                    + "data-tahun-pajak='"+viewAllSimpatda.getTahunPajak()+"' "
//                    + "data-npwpd='"+viewAllSimpatda.getNpwpd()+"' "
//                    + "data-idbadan='"+viewAllSimpatda.getId()+"' "
//                    + "data-kategori='"+kategori+"' "
//                    + "data-approot='"+approot+"'"
//                    + "data-lampiran='1'"
//                    + "role=\"presentation\"><a role=\"menuitem\" tabindex=\"-1\" style='cursor:pointer'>"
//                    + "<i class=\"icon icon-print\"></i> Cetak Lampiran 1</a></li>\n" ;
            
            String check = "";
            if(viewAllSimpatda.getStatusDoc()!=1){
                check = "<button class=\"btn btn-success btnapprove\" type=\"button\"  value=\"'"+viewAllSimpatda.getKodeId()+"'\">Tetapkan</button>\n";
            }
            
            if(user.equals("0")){
                ja.put(""+check);
            }else{
                ja.put(""+button);
            }
            array.put(ja);
            }catch(Exception ex){
                System.out.print(ex);   
            }
        
        }
        
        totalAfterFilter = total;
        
        try {
            result.put("iTotalRecords", total);
            result.put("iTotalDisplayRecords", totalAfterFilter);
            result.put("aaData", array);
        } catch (Exception e) {
            System.out.print(e);
        }
        
        return result;
    }
    
    public JSONObject listViewPembayaranSimpatda (HttpServletRequest request, HttpServletResponse response,String user,String kategori,String tglawal,String tglakhir){
        JSONObject result = new JSONObject();
       
        String[] cols = {""+PstViewPembayaranSimpatda.fieldNames[PstViewPembayaranSimpatda.FLD_NPWPD]+"", 
                         ""+PstViewPembayaranSimpatda.fieldNames[PstViewPembayaranSimpatda.FLD_NAMA_USAHA]+"", 
                         ""+PstViewPembayaranSimpatda.fieldNames[PstViewPembayaranSimpatda.FLD_MASA_PAJAK]+"", 
                         ""+PstViewPembayaranSimpatda.fieldNames[PstViewPembayaranSimpatda.FLD_TAHUN_PAJAK]+"", 
                         ""+PstViewPembayaranSimpatda.fieldNames[PstViewPembayaranSimpatda.FLD_JUMLAH_PAJAK]+"",
                         ""+PstViewPembayaranSimpatda.fieldNames[PstViewPembayaranSimpatda.FLD_DENDA]+"",
                         ""+PstViewPembayaranSimpatda.fieldNames[PstViewPembayaranSimpatda.FLD_HARUS_BAYAR]+""};
      
        int amount = 10;
        int start = 0;
        int col = 0;
        String dir = "asc";
        String sStart = request.getParameter("iDisplayStart");
        String sAmount = request.getParameter("iDisplayLength");
        String sCol = request.getParameter("iSortCol_0");
        String sdir = request.getParameter("sSortDir_0");
        
        if (sStart != null) {
            start = Integer.parseInt(sStart);
            if (start < 0) {
                start = 0;
            }
        }
        if (sAmount != null) {
            amount = Integer.parseInt(sAmount);
            if (amount < 10) {
                amount = 10;
            }
        }
        if (sCol != null) {
            col = Integer.parseInt(sCol);
            if (col < 0)
                col = 0;
        }
        if (sdir != null) {
            if (!sdir.equals("asc"))
            dir = "desc";
        }
        
        String whereClause = "";
        
        if(user.equals("0")){
            whereClause = "";
        }else{
            //whereClause = ""+PstAppUserWP.TBL_APPUSERWP+"."+PstAppUserWP.fieldNames[PstAppUserWP.FLD_USER_ID]+"='"+user+"'";
        }
      
        int total = -1;
        Vector listViewPembayaranSimpatda = PstViewPembayaranSimpatda.listJoin(0,0, whereClause, "",user,kategori,tglawal,tglakhir);
        total =listViewPembayaranSimpatda.size();
        String colName = cols[col];
        this.amount = amount;
        this.searchTerm = request.getParameter("sSearch");
        this.colName = colName;
        this.dir = dir;
        this.start = start;
        this.colOrder = col;
        
        try {
            result = getDataViewPembayaranSimpatda(total, request,user,kategori,tglawal,tglakhir);
        } catch(Exception ex){
            System.out.println(ex);
        }
       
       return result;
    }
    
    public JSONObject getDataViewPembayaranSimpatda(int total, HttpServletRequest request,String user,String kategori,String tglawal,String tglakhir) throws JSONException{
        
        int totalAfterFilter = total;
        JSONObject result = new JSONObject();
        JSONArray array = new JSONArray();
        String approot = request.getParameter("approot");
        ViewPembayaranSimpatda viewPembayaranSimpatda = new ViewPembayaranSimpatda();
        String order ="";
        
        //format decimal
      
        String pattern = "###,###.###";
        DecimalFormat decimalFormat = new DecimalFormat(pattern);

        String whereClause = "";
        
        if(user.equals("0")){
            whereClause = "";
        }else{
            
        }
        
        if(user.equals("0")){
            whereClause = "";
            if (this.searchTerm == null){
                whereClause += "";                  
            }else{
                whereClause +=" ("+PstViewPembayaranSimpatda.TBL_VIEW_PEMBAYARAN_SIMPATDA+"."+PstViewPembayaranSimpatda.fieldNames[PstViewPembayaranSimpatda.FLD_NPWPD]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstViewPembayaranSimpatda.TBL_VIEW_PEMBAYARAN_SIMPATDA+"."+PstViewPembayaranSimpatda.fieldNames[PstViewPembayaranSimpatda.FLD_NAMA_USAHA]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstViewPembayaranSimpatda.TBL_VIEW_PEMBAYARAN_SIMPATDA+"."+PstViewPembayaranSimpatda.fieldNames[PstViewPembayaranSimpatda.FLD_MASA_PAJAK]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstViewPembayaranSimpatda.TBL_VIEW_PEMBAYARAN_SIMPATDA+"."+PstViewPembayaranSimpatda.fieldNames[PstViewPembayaranSimpatda.FLD_TAHUN_PAJAK]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstViewPembayaranSimpatda.TBL_VIEW_PEMBAYARAN_SIMPATDA+"."+PstViewPembayaranSimpatda.fieldNames[PstViewPembayaranSimpatda.FLD_JUMLAH_PAJAK]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstViewPembayaranSimpatda.TBL_VIEW_PEMBAYARAN_SIMPATDA+"."+PstViewPembayaranSimpatda.fieldNames[PstViewPembayaranSimpatda.FLD_DENDA]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstViewPembayaranSimpatda.TBL_VIEW_PEMBAYARAN_SIMPATDA+"."+PstViewPembayaranSimpatda.fieldNames[PstViewPembayaranSimpatda.FLD_HARUS_BAYAR]+" like '%"+this.searchTerm+"%'";
                whereClause += ")";
            }
        }else{
            //whereClause = ""+PstAppUserWP.TBL_APPUSERWP+"."+PstAppUserWP.fieldNames[PstAppUserWP.FLD_USER_ID]+"='"+user+"'";
            
            if (this.searchTerm == null){
                whereClause += "";                  
            }else{
                whereClause +="(view_e_sptpd."+PstViewPembayaranSimpatda.fieldNames[PstViewPembayaranSimpatda.FLD_NPWPD]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or view_nama_badan."+PstViewPembayaranSimpatda.fieldNames[PstViewPembayaranSimpatda.FLD_NAMA_USAHA]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstViewPembayaranSimpatda.fieldNames[PstViewPembayaranSimpatda.FLD_MASA_PAJAK]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstViewPembayaranSimpatda.fieldNames[PstViewPembayaranSimpatda.FLD_TAHUN_PAJAK]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstViewPembayaranSimpatda.fieldNames[PstViewPembayaranSimpatda.FLD_JUMLAH_PAJAK]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or view_e_sptpd."+PstViewPembayaranSimpatda.fieldNames[PstViewPembayaranSimpatda.FLD_DENDA]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstViewPembayaranSimpatda.fieldNames[PstViewPembayaranSimpatda.FLD_HARUS_BAYAR]+" like '%"+this.searchTerm+"%'";
                whereClause += ")";
            }
        }
        
        if (this.colOrder>=0){
            //order += ""+PstViewPembayaranSimpatda.TBL_VIEW_PEMBAYARAN_SIMPATDA+"."+colName+" "+dir+"";
        }
        
        Vector listViewPembayaranSimpatda = PstViewPembayaranSimpatda.listJoin(start, amount,whereClause,order,user,kategori,tglawal,tglakhir);
        
        for (int i =0 ; i<=listViewPembayaranSimpatda.size()-1;i++){
            viewPembayaranSimpatda = (ViewPembayaranSimpatda) listViewPembayaranSimpatda.get(i);
            JSONArray ja = new JSONArray();
            
            double besar_denda = denda_perbln(Integer.valueOf(viewPembayaranSimpatda.getMasaPajak()),  Integer.valueOf(viewPembayaranSimpatda.getTahunPajak()));
            
            ja.put(viewPembayaranSimpatda.getNpwpd());
            ja.put(viewPembayaranSimpatda.getNamaUsaha());
            ja.put(indoMonth[Integer.parseInt(viewPembayaranSimpatda.getMasaPajak())-1]);
            ja.put(viewPembayaranSimpatda.getTahunPajak());
            ja.put("Rp. "+decimalFormat.format(viewPembayaranSimpatda.getTotalPajak()+viewPembayaranSimpatda.getServiceTax()));
            ja.put("Rp. "+decimalFormat.format(viewPembayaranSimpatda.getDenda())+"("+Math.round(besar_denda)+"%)");
            ja.put("Rp. "+decimalFormat.format(viewPembayaranSimpatda.getHarusBayar()));
            array.put(ja);
        }
        
        totalAfterFilter = total;
        
        try {
            result.put("iTotalRecords", total);
            result.put("iTotalDisplayRecords", totalAfterFilter);
            result.put("aaData", array);
        } catch (Exception e) {
            System.out.print(e);
        }
        
        return result;
    }
    //list table pembayaran
    public JSONObject listViewPembayaran (HttpServletRequest request, HttpServletResponse response,String user,String kategori,String tglawal,String tglakhir){
        JSONObject result = new JSONObject();
       
        String[] cols = {""+PstViewPembayaran.fieldNames[PstViewPembayaran.FLD_NPWPD]+"", 
                        ""+PstViewPembayaran.fieldNames[PstViewPembayaran.FLD_NAMA_BADAN]+"", 
                        ""+PstViewPembayaran.fieldNames[PstViewPembayaran.FLD_MASA_PAJAK]+"", 
                        ""+PstViewPembayaran.fieldNames[PstViewPembayaran.FLD_TAHUN_PAJAK]+"", 
                        ""+PstViewPembayaran.fieldNames[PstViewPembayaran.FLD_JUMLAH_PAJAK]+"",
                        ""+PstViewPembayaran.fieldNames[PstViewPembayaran.FLD_DENDA]+"",
                        ""+PstViewPembayaran.fieldNames[PstViewPembayaran.FLD_HARUS_DIBAYAR]+""};
      
        int amount = 10;
        int start = 0;
        int col = 0;
        String dir = "asc";
        String sStart = request.getParameter("iDisplayStart");
        String sAmount = request.getParameter("iDisplayLength");
        String sCol = request.getParameter("iSortCol_0");
        String sdir = request.getParameter("sSortDir_0");
        
        if (sStart != null) {
            start = Integer.parseInt(sStart);
            if (start < 0) {
                start = 0;
            }
        }
        if (sAmount != null) {
            amount = Integer.parseInt(sAmount);
            if (amount < 10) {
                amount = 10;
            }
        }
        if (sCol != null) {
            col = Integer.parseInt(sCol);
            if (col < 0)
                col = 0;
        }
        if (sdir != null) {
            if (!sdir.equals("asc"))
            dir = "desc";
        }
        
        String whereClause = "";
        
        if(user.equals("0")){
            whereClause = "";
        }else{
            whereClause = ""+PstAppUserWP.TBL_APPUSERWP+"."+PstAppUserWP.fieldNames[PstAppUserWP.FLD_USER_ID]+"='"+user+"'";
        }
      
        int total = -1;
        Vector listViewPembayaran = PstViewPembayaran.listJoin(0,0, whereClause, "",kategori,tglawal,tglakhir);
        total =listViewPembayaran.size();
        String colName = cols[col];
        this.amount = amount;
        this.searchTerm = request.getParameter("sSearch");
        this.colName = colName;
        this.dir = dir;
        this.start = start;
        this.colOrder = col;
        
        try {
            result = getDataViewPembayaran(total, request,user,kategori,tglawal,tglakhir);
        } catch(Exception ex){
            System.out.println(ex);
        }
       
       return result;
    }
    public JSONObject getDataViewPembayaran(int total, HttpServletRequest request,String user,String kategori,String tglawal,String tglakhir) throws JSONException{
        int totalAfterFilter = total;
        JSONObject result = new JSONObject();
        JSONArray array = new JSONArray();
        String approot = request.getParameter("approot");
        ViewPembayaran viewPembayaran = new ViewPembayaran();
        String order ="";
        
        //format decimal
      
        String pattern = "###,###.###";
        DecimalFormat decimalFormat = new DecimalFormat(pattern);

        String whereClause = "";
        
        if(user.equals("0")){
            whereClause = "";
        }else{
            
        }
        
        if(user.equals("0")){
            whereClause = "";
            if (this.searchTerm == null){
                whereClause += "";                  
            }else{
                whereClause +=" ("+PstViewPembayaran.TBL_VIEW_E_SPTPD+"."+PstViewPembayaran.fieldNames[PstViewPembayaran.FLD_NPWPD]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstViewPembayaran.TBL_VIEW_SIMPAN_E_SPTPD+"."+PstViewPembayaran.fieldNames[PstViewPembayaran.FLD_NAMA_BADAN]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstViewPembayaran.TBL_VIEW_E_SPTPD+"."+PstViewPembayaran.fieldNames[PstViewPembayaran.FLD_MASA_PAJAK]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstViewPembayaran.TBL_VIEW_E_SPTPD+"."+PstViewPembayaran.fieldNames[PstViewPembayaran.FLD_TAHUN_PAJAK]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstViewPembayaran.TBL_VIEW_E_SPTPD+"."+PstViewPembayaran.fieldNames[PstViewPembayaran.FLD_JUMLAH_PAJAK]+" like '%"+this.searchTerm+"%'";
                whereClause += ")";
            }
        }else{
            whereClause = ""+PstAppUserWP.TBL_APPUSERWP+"."+PstAppUserWP.fieldNames[PstAppUserWP.FLD_USER_ID]+"='"+user+"'";
            
            if (this.searchTerm == null){
                whereClause += "";                  
            }else{
                whereClause +=" and(";
                whereClause +=" "+PstViewPembayaran.TBL_VIEW_E_SPTPD+"."+PstViewPembayaran.fieldNames[PstViewPembayaran.FLD_NPWPD]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstViewPembayaran.TBL_VIEW_SIMPAN_E_SPTPD+"."+PstViewPembayaran.fieldNames[PstViewPembayaran.FLD_NAMA_BADAN]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstViewPembayaran.TBL_VIEW_E_SPTPD+"."+PstViewPembayaran.fieldNames[PstViewPembayaran.FLD_MASA_PAJAK]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstViewPembayaran.TBL_VIEW_E_SPTPD+"."+PstViewPembayaran.fieldNames[PstViewPembayaran.FLD_TAHUN_PAJAK]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstViewPembayaran.TBL_VIEW_E_SPTPD+"."+PstViewPembayaran.fieldNames[PstViewPembayaran.FLD_JUMLAH_PAJAK]+" like '%"+this.searchTerm+"%'";
                whereClause += ")";
            }
        }
        
        if (this.colOrder>=0){
            order += ""+PstViewPembayaran.TBL_VIEW_E_SPTPD+"."+colName+" "+dir+"";
        }
        
        Vector listViewPembayaran = PstViewPembayaran.listJoin(start, amount,whereClause,order,kategori,tglawal,tglakhir);
        
        for (int i =0 ; i<=listViewPembayaran.size()-1;i++){
            viewPembayaran = (ViewPembayaran) listViewPembayaran.get(i);
            JSONArray ja = new JSONArray();
            double bayar_denda = denda(Integer.parseInt(viewPembayaran.getMASA_PAJAK()),Integer.parseInt(viewPembayaran.getTAHUN_PAJAK()),viewPembayaran.getJUMLAH_PAJAK(),viewPembayaran.getSERVICES());
            double besar_denda = denda_perbln(Integer.valueOf(viewPembayaran.getMASA_PAJAK()),  Integer.valueOf(viewPembayaran.getTAHUN_PAJAK()));
            
            ja.put(viewPembayaran.getNPWPD());
            ja.put(viewPembayaran.getNama());
            ja.put(indoMonth[Integer.parseInt(viewPembayaran.getMASA_PAJAK())-1]);
            ja.put(viewPembayaran.getTAHUN_PAJAK());
            ja.put("Rp. "+decimalFormat.format(Integer.valueOf((int)viewPembayaran.getJUMLAH_PAJAK())));//decimalFormat.format(Integer.valueOf(viewDenda.getTagihan_pajak())));
            ja.put("Rp. "+decimalFormat.format(viewPembayaran.getDENDA())+" ("+Math.round(besar_denda)+"%)");
            ja.put("Rp. "+decimalFormat.format(viewPembayaran.getHARUS_DIBAYAR()));//keselu_denda(Integer.valueOf(viewDenda.getBulan()), Integer.valueOf(viewDenda.getTahun()), Integer.valueOf(viewDenda.getTagihan_pajak()))));
            array.put(ja);
        }
        
        totalAfterFilter = total;
        
        try {
            result.put("iTotalRecords", total);
            result.put("iTotalDisplayRecords", totalAfterFilter);
            result.put("aaData", array);
        } catch (Exception e) {
            System.out.print(e);
        }
        
        return result;
    }
    
    //list table sudah bayar
    public JSONObject listViewSudahBayar (HttpServletRequest request, HttpServletResponse response,String user,String kategori,String tglawal,String tglakhir,String massap,String tahunp,String typecari,String jnsusaha){
        JSONObject result = new JSONObject();
       
        String[] cols = {"NO",
                        "Tanggal Pembayaran", 
                        "Nama Badan", 
                        ""+PstViewSudahBayar.fieldNames[PstViewSudahBayar.FLD_NPWPD]+"", 
                        ""+PstViewSudahBayar.fieldNames[PstViewSudahBayar.FLD_MASA_PAJAK]+"", 
                        ""+PstViewSudahBayar.fieldNames[PstViewSudahBayar.FLD_TAHUN_PAJAK]+"",
                        "Pokok",
                        ""+PstViewSudahBayar.fieldNames[PstViewSudahBayar.FLD_DENDA]+"",
                        ""+PstViewSudahBayar.fieldNames[PstViewSudahBayar.FLD_HARUS_DIBAYAR]+"",
                        "Keterangan",
                        "Action"};
      
        int amount = 10;
        int start = 0;
        int col = 0;
        String dir = "asc";
        String sStart = request.getParameter("iDisplayStart");
        String sAmount = request.getParameter("iDisplayLength");
        String sCol = request.getParameter("iSortCol_0");
        String sdir = request.getParameter("sSortDir_0");
        
        if (sStart != null) {
            start = Integer.parseInt(sStart);
            if (start < 0) {
                start = 0;
            }
        }
        if (sAmount != null) {
            amount = Integer.parseInt(sAmount);
            if (amount < 10) {
                amount = 10;
            }
        }
        if (sCol != null) {
            col = Integer.parseInt(sCol);
            if (col < 0)
                col = 0;
        }
        if (sdir != null) {
            if (!sdir.equals("asc"))
            dir = "desc";
        }
        
        String whereClause = "";
        
        if(user.equals("0")){
            whereClause = "";
        }else{
            whereClause = ""+PstAppUserWP.TBL_APPUSERWP+"."+PstAppUserWP.fieldNames[PstAppUserWP.FLD_USER_ID]+"='"+user+"'";
        }
        
        String findjsnusaha = "";
        if(jnsusaha.equals("00")){
        }else{
            findjsnusaha = " AND `view_e_sptpd`.`KODE_PAJAK` = "+jnsusaha+"";
        }
        
        String searchwhere = "";
        if(typecari.equals("1324")){
            searchwhere = " AND view_e_sptpd.`TGL_INPUT` BETWEEN '"+tglawal+"' AND '"+tglakhir+"' "+findjsnusaha+"";
        }else if(typecari.equals("1325")){
            searchwhere = " AND `MASA_PAJAK` = '"+massap+"' AND `TAHUN_PAJAK` = '"+tahunp+"' "+findjsnusaha+"";
        }else if (typecari.equals("1326")) {
            searchwhere = " AND `MASA_PAJAK` = '"+massap+"' AND `TAHUN_PAJAK` = '"+tahunp+"' AND view_e_sptpd.`TGL_INPUT` BETWEEN '"+tglawal+"' AND '"+tglakhir+"' "+findjsnusaha+"";    
        }else{
            searchwhere = findjsnusaha;
        }
        
        int total = -1;
        Vector listViewSudahBayar = PstViewSudahBayar.listJoin(0,0, whereClause, "",kategori,searchwhere);
        total =listViewSudahBayar.size();
        String colName = cols[col];
        this.amount = amount;
        this.searchTerm = request.getParameter("sSearch");
        this.colName = colName;
        this.dir = dir;
        this.start = start;
        this.colOrder = col;
        
        try {
            result = getDataViewSudahBayar(total, request,user,kategori,tglawal,tglakhir,massap,tahunp,typecari,jnsusaha);
        } catch(Exception ex){
            System.out.println(ex);
        }
       
       return result;
    }
    public JSONObject getDataViewSudahBayar(int total, HttpServletRequest request,String user,String kategori,String tglawal,String tglakhir,String massap,String tahunp,String typecari,String jnsusaha) throws JSONException{
        int totalAfterFilter = total;
        JSONObject result = new JSONObject();
        JSONArray array = new JSONArray();
        String approot = request.getParameter("approot");
        ViewSudahBayar viewSudahBayar = new ViewSudahBayar();
        String order ="";
        
        //format decimal
      
        String pattern = "###,###.###";
        DecimalFormat decimalFormat = new DecimalFormat(pattern);

        String whereClause = "";
        
        if(user.equals("0")){
            whereClause = "";
        }else{
            
        }
        
        if(user.equals("0")){
            whereClause = "";
            if (this.searchTerm == null){
                whereClause += "";                  
            }else{
                whereClause +=" ("+PstViewSudahBayar.TBL_VIEW_E_SPTPD+"."+PstViewSudahBayar.fieldNames[PstViewSudahBayar.FLD_NPWPD]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstViewSudahBayar.TBL_VIEW_SIMPAN_E_SPTPD+"."+PstViewSudahBayar.fieldNames[PstViewSudahBayar.FLD_NAMA_BADAN]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstViewSudahBayar.TBL_VIEW_E_SPTPD+"."+PstViewSudahBayar.fieldNames[PstViewSudahBayar.FLD_MASA_PAJAK]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstViewSudahBayar.TBL_VIEW_E_SPTPD+"."+PstViewSudahBayar.fieldNames[PstViewSudahBayar.FLD_TAHUN_PAJAK]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstViewSudahBayar.TBL_VIEW_E_SPTPD+"."+PstViewSudahBayar.fieldNames[PstViewSudahBayar.FLD_JUMLAH_PAJAK]+" like '%"+this.searchTerm+"%'";
                whereClause += ")";
            }
        }else{
            whereClause = ""+PstAppUserWP.TBL_APPUSERWP+"."+PstAppUserWP.fieldNames[PstAppUserWP.FLD_USER_ID]+"='"+user+"'";
            
            if (this.searchTerm == null){
                whereClause += "";                  
            }else{
                whereClause +=" and(";
                whereClause +=" "+PstViewSudahBayar.TBL_VIEW_E_SPTPD+"."+PstViewSudahBayar.fieldNames[PstViewSudahBayar.FLD_NPWPD]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstViewSudahBayar.TBL_VIEW_SIMPAN_E_SPTPD+"."+PstViewSudahBayar.fieldNames[PstViewSudahBayar.FLD_NAMA_BADAN]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstViewSudahBayar.TBL_VIEW_E_SPTPD+"."+PstViewSudahBayar.fieldNames[PstViewSudahBayar.FLD_MASA_PAJAK]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstViewSudahBayar.TBL_VIEW_E_SPTPD+"."+PstViewSudahBayar.fieldNames[PstViewSudahBayar.FLD_TAHUN_PAJAK]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstViewSudahBayar.TBL_VIEW_E_SPTPD+"."+PstViewSudahBayar.fieldNames[PstViewSudahBayar.FLD_JUMLAH_PAJAK]+" like '%"+this.searchTerm+"%'";
                whereClause += ")";
            }
        }
        
        if (this.colOrder>=0){
            order += ""+PstViewSudahBayar.TBL_VIEW_E_SPTPD+"."+PstViewSudahBayar.fieldNames[PstViewSudahBayar.FLD_KODE_ID_ESPTPD]+" "+dir+"";
        }
        
        String findjsnusaha = "";
        if(jnsusaha.equals("00")){
        }else{
            findjsnusaha = " AND `view_e_sptpd`.`KODE_PAJAK` = "+jnsusaha+"";
        }
        
        String searchwhere = "";
        if(typecari.equals("1324")){
            searchwhere = " AND view_e_sptpd.`TGL_INPUT` BETWEEN '"+tglawal+"' AND '"+tglakhir+"' "+findjsnusaha+"";
        }else if(typecari.equals("1325")){
            searchwhere = " AND `MASA_PAJAK` = '"+massap+"' AND `TAHUN_PAJAK` = '"+tahunp+"' "+findjsnusaha+"";
        }else if (typecari.equals("1326")) {
            searchwhere = " AND `MASA_PAJAK` = '"+massap+"' AND `TAHUN_PAJAK` = '"+tahunp+"' AND view_e_sptpd.`TGL_INPUT` BETWEEN '"+tglawal+"' AND '"+tglakhir+"' "+findjsnusaha+"";    
        }else{
            searchwhere = findjsnusaha;
        }
        
        Vector listViewSudahBayar = PstViewSudahBayar.listJoin(start, amount,whereClause,order,kategori,searchwhere);
        String button= new String();
        int jumlah = 0;
        for (int i =0 ; i<=listViewSudahBayar.size()-1;i++){
            jumlah = jumlah + 1;
            button ="";
            viewSudahBayar = (ViewSudahBayar) listViewSudahBayar.get(i);
            JSONArray ja = new JSONArray();
            //double bayar_denda = denda(Integer.valueOf(viewSudahBayar.getMASA_PAJAK()),Integer.valueOf(viewSudahBayar.getTAHUN_PAJAK()),viewSudahBayar.getJUMLAH_PAJAK());
            double besar_denda = Math.round(denda_perbln(Integer.valueOf(viewSudahBayar.getMASA_PAJAK()),  Integer.valueOf(viewSudahBayar.getTAHUN_PAJAK())));
            
            ja.put(jumlah);
            ja.put(viewSudahBayar.getTGL_TX());
            //get nama badan
            Vector listNamaBadan = PstNamaBadan.list(0,0, "`NPWPD` = '"+viewSudahBayar.getNPWPD()+"' AND "+PstNamaBadan.fieldNames[PstNamaBadan.FLD_BADAN_ID]+" = "+viewSudahBayar.getID_NAMA_BADAN()+"", "");
            NamaBadan namabadan = (NamaBadan)listNamaBadan.get(0);
            ja.put(namabadan.getNbNamaBadan());
            
            //get jenis usaha
            Vector listsubjeniss = PstSubjenisusaha.list(0, 0,PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_NOMOR]+"="+viewSudahBayar.getKODE_PAJAK()+"", "");
            Subjenisusaha subenisUsaha = (Subjenisusaha)listsubjeniss.get(0);
            ja.put(subenisUsaha.getNama());
            
            ja.put(viewSudahBayar.getNPWPD());
            ja.put(indoMonth[Integer.parseInt(viewSudahBayar.getMASA_PAJAK())-1]);
            ja.put(viewSudahBayar.getTAHUN_PAJAK());
            ja.put("Rp. "+decimalFormat.format(viewSudahBayar.getJUMLAH_PAJAK()+viewSudahBayar.getSERVICE()));//decimalFormat.format(Integer.valueOf(viewDenda.getTagihan_pajak())));
            ja.put("Rp. "+decimalFormat.format(viewSudahBayar.getDENDA())+" ");//("+Math.round(besar_denda)+"%)");
            ja.put("Rp. "+decimalFormat.format(viewSudahBayar.getHARUS_DIBAYAR()));//keselu_denda(Integer.valueOf(viewDenda.getBulan()), Integer.valueOf(viewDenda.getTahun()), Integer.valueOf(viewDenda.getTagihan_pajak()))));
            ja.put(viewSudahBayar.getKET());
            button = "<div class=\"dropdown\">\n" 
                    + "<button class=\"btn btn-success dropdown-toggle printLaporan\" type=\"button\" id=\"menu1\" data-toggle=\"dropdown\""
                    + "data-masa-pajak='"+viewSudahBayar.getMASA_PAJAK()+"'"
                    + "data-tahun-pajak='"+viewSudahBayar.getTAHUN_PAJAK()+"' "
                    + "data-npwpd='"+viewSudahBayar.getNPWPD()+"' "
                    + "data-idbadan='"+viewSudahBayar.getKODE_ID_ESPTPD()+"' "
                    + "data-kategori='"+kategori+"' "
                    + "data-approot='/dTaxintegration'"
                    + "data-lampiran='1'"
                    + "role=\"presentation\">Print\n" 
                    + "</button>\n" ;
//                    + "<ul class=\"dropdown-menu \" role=\"menu\" aria-labelledby=\"menu1\" style=\"position: absolute;top:-10%;margin-left:-200%\">\n"
//                    + "<li class='printLaporan' data-masa-pajak='"+viewSudahBayar.getMASA_PAJAK()+"'"
//                    + "data-tahun-pajak='"+viewSudahBayar.getTAHUN_PAJAK()+"' "
//                    + "data-npwpd='"+viewSudahBayar.getNPWPD()+"' "
//                    + "data-idbadan='"+viewSudahBayar.getKODE_ID_ESPTPD()+"' "
//                    + "data-kategori='"+kategori+"' "
//                    + "data-approot='/dTaxintegration'"
//                    + "data-lampiran='1'"
//                    + "role=\"presentation\"><a role=\"menuitem\" tabindex=\"-1\" style='cursor:pointer'>"
//                    + "<i class=\"icon icon-print\"></i> Cetak Lampiran 1</a></li></div>" ;
            ja.put(button);
            array.put(ja);
        }
        
        totalAfterFilter = total;
        
        try {
            result.put("iTotalRecords", total);
            result.put("iTotalDisplayRecords", totalAfterFilter);
            result.put("aaData", array);
        } catch (Exception e) {
            System.out.print(e);
        }
        
        return result;
    }
    
    //list table belum bayar
    public JSONObject listViewBlmBayar (HttpServletRequest request, HttpServletResponse response,String user,String kategori,String tglawal,String tglAkhir,String massap,String tahunp,String typecari,String jnsusaha){
        JSONObject result = new JSONObject();
       
        String[] cols = {""+PstViewBelumBayar.fieldNames[PstViewBelumBayar.FLD_NPWPD]+"", 
                        ""+PstViewBelumBayar.fieldNames[PstViewBelumBayar.FLD_nama]+"",
                        ""+PstViewBelumBayar.fieldNames[PstViewBelumBayar.FLD_KODE_PAJAK]+"",
                        ""+PstViewBelumBayar.fieldNames[PstViewBelumBayar.FLD_MASA_PAJAK]+"", 
                        ""+PstViewBelumBayar.fieldNames[PstViewBelumBayar.FLD_TAHUN_PAJAK]+"", 
                        ""+PstViewBelumBayar.fieldNames[PstViewBelumBayar.FLD_JUMLAH_PAJAK]+"",
                        ""+PstViewBelumBayar.fieldNames[PstViewBelumBayar.FLD_DENDA]+"",
                        ""+PstViewBelumBayar.fieldNames[PstViewBelumBayar.FLD_HARUS_DIBAYAR]+"",
                        "Aksi"};
      
        int amount = 10;
        int start = 0;
        int col = 0;
        String dir = "asc";
        String sStart = request.getParameter("iDisplayStart");
        String sAmount = request.getParameter("iDisplayLength");
        String sCol = request.getParameter("iSortCol_0");
        String sdir = request.getParameter("sSortDir_0");
        
        if (sStart != null) {
            start = Integer.parseInt(sStart);
            if (start < 0) {
                start = 0;
            }
        }
        if (sAmount != null) {
            amount = Integer.parseInt(sAmount);
            if (amount < 10) {
                amount = 10;
            }
        }
        if (sCol != null) {
            col = Integer.parseInt(sCol);
            if (col < 0)
                col = 0;
        }
        if (sdir != null) {
            if (!sdir.equals("asc"))
            dir = "desc";
        }
        
        String whereClause = "";
        
        if(user.equals("0")){
            whereClause = "";
        }else{
            whereClause = ""+PstAppUserWP.TBL_APPUSERWP+"."+PstAppUserWP.fieldNames[PstAppUserWP.FLD_USER_ID]+"='"+user+"'";
        }
        
        String findjsnusaha = "";
        if(jnsusaha.equals("00")){
        }else{
            findjsnusaha = " AND `view_e_sptpd`.`KODE_PAJAK` = "+jnsusaha+"";
        }
        
        String searchwhere ="";
        if(typecari.equals("1324")){
            searchwhere = " AND view_e_sptpd.`TGL_INPUT` BETWEEN '"+tglawal+"' AND '"+tglAkhir+"' "+findjsnusaha;
        }else if(typecari.equals("1325")){
            searchwhere = " AND `MASA_PAJAK` = '"+massap+"' AND `TAHUN_PAJAK` = '"+tahunp+"' "+findjsnusaha;
        }else if (typecari.equals("1326")) {
            searchwhere = " AND `MASA_PAJAK` = '"+massap+"' AND `TAHUN_PAJAK` = '"+tahunp+"' AND view_e_sptpd.`TGL_INPUT` BETWEEN '"+tglawal+"' AND '"+tglAkhir+"' "+findjsnusaha;    
        }else{
            searchwhere = findjsnusaha;
        }
      
        int total = -1;
        Vector listViewBelumBayar = PstViewBelumBayar.listJoinNamaBadan(0,0, whereClause, "",kategori,searchwhere);
        total =listViewBelumBayar.size();
        String colName = cols[col];
        this.amount = amount;
        this.searchTerm = request.getParameter("sSearch");
        this.colName = colName;
        this.dir = dir;
        this.start = start;
        this.colOrder = col;
        
        try {
            result = getDataViewBelumBayar(total, request,user,kategori,tglawal,tglAkhir,massap,tahunp,typecari,jnsusaha);
        } catch(Exception ex){
            System.out.println(ex);
        }
       
       return result;
    }
    public JSONObject getDataViewBelumBayar(int total, HttpServletRequest request,String user,String kategori,String tglawal,String tglAkhir,String massap,String tahunp,String typecari,String jnsusaha) throws JSONException{
        
        int totalAfterFilter = total;
        JSONObject result = new JSONObject();
        JSONArray array = new JSONArray();
        String approot = request.getParameter("approot");
        ViewBelumBayar viewBelumBayar = new ViewBelumBayar();
        String order ="";
        
        //format decimal
      
        String pattern = "###,###.###";
        DecimalFormat decimalFormat = new DecimalFormat(pattern);

        String whereClause = "";
        
        if(user.equals("0")){
            whereClause = "";
        }else{
            
        }
        
        if(user.equals("0")){
            whereClause = "";
            if (this.searchTerm == null){
                whereClause += "";                  
            }else{
                whereClause +=" ("+PstViewBelumBayar.TBL_VIEW_E_SPTPD+"."+PstViewBelumBayar.fieldNames[PstViewBelumBayar.FLD_NPWPD]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstViewBelumBayar.TBL_VIEW_SIMPAN_E_SPTPD+"."+PstViewBelumBayar.fieldNames[PstViewBelumBayar.FLD_nama]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstViewBelumBayar.TBL_VIEW_E_SPTPD+"."+PstViewBelumBayar.fieldNames[PstViewBelumBayar.FLD_MASA_PAJAK]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstViewBelumBayar.TBL_VIEW_E_SPTPD+"."+PstViewBelumBayar.fieldNames[PstViewBelumBayar.FLD_TAHUN_PAJAK]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstViewBelumBayar.TBL_VIEW_E_SPTPD+"."+PstViewBelumBayar.fieldNames[PstViewBelumBayar.FLD_JUMLAH_PAJAK]+" like '%"+this.searchTerm+"%'";
                whereClause += ")";
            }
        }else{
            whereClause = ""+PstAppUserWP.TBL_APPUSERWP+"."+PstAppUserWP.fieldNames[PstAppUserWP.FLD_USER_ID]+"='"+user+"'";
            
            if (this.searchTerm == null){
                whereClause += "";                  
            }else{
                whereClause +=" and(";
                whereClause +=" "+PstViewBelumBayar.TBL_VIEW_E_SPTPD+"."+PstViewBelumBayar.fieldNames[PstViewBelumBayar.FLD_NPWPD]+" like '%"+this.searchTerm+"%'";
                whereClause +=" "+PstViewBelumBayar.TBL_VIEW_SIMPAN_E_SPTPD+"."+PstViewBelumBayar.fieldNames[PstViewBelumBayar.FLD_nama]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstViewBelumBayar.TBL_VIEW_E_SPTPD+"."+PstViewBelumBayar.fieldNames[PstViewBelumBayar.FLD_MASA_PAJAK]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstViewBelumBayar.TBL_VIEW_E_SPTPD+"."+PstViewBelumBayar.fieldNames[PstViewBelumBayar.FLD_TAHUN_PAJAK]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstViewBelumBayar.TBL_VIEW_E_SPTPD+"."+PstViewBelumBayar.fieldNames[PstViewBelumBayar.FLD_JUMLAH_PAJAK]+" like '%"+this.searchTerm+"%'";
                whereClause += ")";
            }
        }
        
        if (this.colOrder>=0){
            order += ""+PstViewBelumBayar.TBL_VIEW_E_SPTPD+"."+colName+" "+dir+"";
        }
        
        String findjsnusaha = "";
        if(jnsusaha.equals("00")){
        }else{
            findjsnusaha = " AND `view_e_sptpd`.`KODE_PAJAK` = "+jnsusaha+"";
        }
        
        String searchwhere ="";
        if(typecari.equals("1324")){
            searchwhere = " AND view_e_sptpd.`TGL_INPUT` BETWEEN '"+tglawal+"' AND '"+tglAkhir+"' "+findjsnusaha;
        }else if(typecari.equals("1325")){
            searchwhere = " AND `MASA_PAJAK` = '"+massap+"' AND `TAHUN_PAJAK` = '"+tahunp+"' "+findjsnusaha;
        }else if (typecari.equals("1326")) {
            searchwhere = " AND `MASA_PAJAK` = '"+massap+"' AND `TAHUN_PAJAK` = '"+tahunp+"' AND view_e_sptpd.`TGL_INPUT` BETWEEN '"+tglawal+"' AND '"+tglAkhir+"' "+findjsnusaha;    
        }else{
            searchwhere = findjsnusaha;
        }
        
        Vector listViewBelumBayar = PstViewBelumBayar.listJoinNamaBadan(start, amount,whereClause,order,kategori,searchwhere);
        String button= new String();
        
        for (int i =0 ; i<=listViewBelumBayar.size()-1;i++){
            button ="";
            viewBelumBayar = (ViewBelumBayar) listViewBelumBayar.get(i);
            JSONArray ja = new JSONArray();
            //int bayar_denda = Math.round(denda(Integer.valueOf(viewBelumBayar.getMASA_PAJAK()),Integer.valueOf(viewBelumBayar.getTAHUN_PAJAK()),(int)viewBelumBayar.getJUMLAH_PAJAK()));
            double besar_denda = denda_perbln(Integer.valueOf(viewBelumBayar.getMASA_PAJAK()),  Integer.valueOf(viewBelumBayar.getTAHUN_PAJAK()));
            
            ja.put(viewBelumBayar.getNPWPD());
            ja.put(viewBelumBayar.getNama());
            
            //get jenis usaha
            Vector listsubjeniss = PstSubjenisusaha.list(0, 0,PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_NOMOR]+"="+viewBelumBayar.getKODE_PAJAK()+"", "");
            Subjenisusaha subenisUsaha = (Subjenisusaha)listsubjeniss.get(0);
            ja.put(subenisUsaha.getNama());
                    
            ja.put(indoMonth[Integer.parseInt(viewBelumBayar.getMASA_PAJAK())-1]);
            ja.put(viewBelumBayar.getTAHUN_PAJAK());
            ja.put("Rp. "+decimalFormat.format(viewBelumBayar.getJUMLAH_PAJAK()+viewBelumBayar.getSERVICE()));//decimalFormat.format(Integer.valueOf(viewDenda.getTagihan_pajak())));
            ja.put("Rp. "+decimalFormat.format(viewBelumBayar.getDENDA())+" ("+Math.round(besar_denda)+"%)");
            ja.put("Rp. "+decimalFormat.format(viewBelumBayar.getHARUS_DIBAYAR()));//keselu_denda(Integer.valueOf(viewDenda.getBulan()), Integer.valueOf(viewDenda.getTahun()), Integer.valueOf(viewDenda.getTagihan_pajak()))));
            button += "<div class=\"dropdown\">\n" 
                    + "<button class=\"btn btn-success dropdown-toggle printLaporan\" type=\"button\" id=\"menu1\" data-toggle=\"dropdown\""
                    + "data-masa-pajak='"+viewBelumBayar.getMASA_PAJAK()+"' "
                    + "data-tahun-pajak='"+viewBelumBayar.getTAHUN_PAJAK()+"' "
                    + "data-npwpd='"+viewBelumBayar.getNPWPD()+"' "
                    + "data-idbadan='"+viewBelumBayar.getKODE_ID_ESPTPD()+"' "
                    + "data-kategori='"+kategori+"' "
                    + "data-approot='/dTaxintegration'"
                    + "data-lampiran='1'"
                    + "role=\"presentation\">Print\n" 
                    + "</button>\n" ;
            button += "<button type='button' class='btn btn-warning btneditpelaporan' value='" + viewBelumBayar.getKODE_ID_ESPTPD() + "' style=\"right:10px\" ><i class='fa fa-pencil'></i> Edit</button>";
//                    + "<ul class=\"dropdown-menu \" role=\"menu\" aria-labelledby=\"menu1\" style=\"position: absolute;top:-10%;margin-left:-200%\">\n"
//                    + "<li class='editLaporan' data-masa-pajak='"+compareEsptpd.getCompareEMasaPajak()+"'"
//                    + "data-tahun-pajak='"+compareEsptpd.getCompareETahunPajak()+"' "
//                    + "data-npwpd='"+compareEsptpd.getCompareENpwpd()+"' "
//                    + "data-approot='"+approot+"'"
//                    + "role=\"presentation\"><a role=\"menuitem\" tabindex=\"-1\" style='cursor:pointer'>"
//                    + "<i class=\"icon icon-pencil\"></i> Edit</a></li>\n" 
//                        
//                    + "<li class='uploadDocument' data-masa-pajak='"+compareEsptpd.getCompareEMasaPajak()+"'"
//                    + "data-tahun-pajak='"+compareEsptpd.getCompareETahunPajak()+"' "
//                    + "data-npwpd='"+compareEsptpd.getCompareENpwpd()+"' "
//                    + "data-approot='"+approot+"'"
//                    + "role=\"presentation\"><a role=\"menuitem\" tabindex=\"-1\" style='cursor:pointer'>"
//                    + "<i class=\"icon icon-upload\"></i> Upload Document</a></li>\n" 
//                    + "<li class=\"divider\"></li>\n" 
                    
//                    + "<li class='printLaporan' data-masa-pajak='"+viewBelumBayar.getMASA_PAJAK()+"'"
//                    + "data-tahun-pajak='"+viewBelumBayar.getTAHUN_PAJAK()+"' "
//                    + "data-npwpd='"+viewBelumBayar.getNPWPD()+"' "
//                    + "data-idbadan='"+viewBelumBayar.getKODE_ID_ESPTPD()+"' "
//                    + "data-kategori='"+kategori+"' "
//                    + "data-approot='/dTaxintegration'"
//                    + "data-lampiran='1'"
//                    + "role=\"presentation\"><a role=\"menuitem\" tabindex=\"-1\" style='cursor:pointer'>"
//                    + "<i class=\"icon icon-print\"></i> Cetak Lampiran 1</a></li>\n" ;
            //}
            
            
//            if(AppSetting.LAMPIRAN_PRINT==AppSetting.DISPENDA_GIANYAR){
//                button=button
//                    + "<li class='printLaporan' data-masa-pajak='"+compareEsptpd.getCompareEMasaPajak()+"'"
//                    + "data-tahun-pajak='"+compareEsptpd.getCompareETahunPajak()+"' "
//                    + "data-npwpd='"+compareEsptpd.getCompareENpwpd()+"' "
//                    + "data-approot='"+approot+"'"
//                    + "data-lampiran='2'"
//                    + "role=\"presentation\"><a role=\"menuitem\" tabindex=\"-1\" style='cursor:pointer'>"
//                    + "<i class=\"icon icon-print\"></i> Cetak Lampiran 2</a></li>\n" 
//                    + "<li class='printLaporan' data-masa-pajak='"+compareEsptpd.getCompareEMasaPajak()+"'"
//                    + "data-tahun-pajak='"+compareEsptpd.getCompareETahunPajak()+"' "
//                    + "data-npwpd='"+compareEsptpd.getCompareENpwpd()+"' "
//                    + "data-approot='"+approot+"'"
//                    + "data-lampiran='3'"
//                    + "role=\"presentation\"><a role=\"menuitem\" tabindex=\"-1\" style='cursor:pointer'>"
//                    + "<i class=\"icon icon-print\"></i> Cetak Lampiran 3</a></li>\n" 
//                    + "<li class='printLaporan' data-masa-pajak='"+compareEsptpd.getCompareEMasaPajak()+"'"
//                    + "data-tahun-pajak='"+compareEsptpd.getCompareETahunPajak()+"' "
//                    + "data-npwpd='"+compareEsptpd.getCompareENpwpd()+"' "
//                    + "data-approot='"+approot+"'"
//                    + "data-lampiran='4'"
//                    + "role=\"presentation\"><a role=\"menuitem\" tabindex=\"-1\" style='cursor:pointer'>"
//                    + "<i class=\"icon icon-print\"></i> Cetak Lampiran 4</a></li>\n" 
//                    + "<li class='printLaporan' data-masa-pajak='"+compareEsptpd.getCompareEMasaPajak()+"'"
//                    + "data-tahun-pajak='"+compareEsptpd.getCompareETahunPajak()+"' "
//                    + "data-npwpd='"+compareEsptpd.getCompareENpwpd()+"' "
//                    + "data-approot='"+approot+"'"
//                    + "data-lampiran='5'"
//                    + "role=\"presentation\"><a role=\"menuitem\" tabindex=\"-1\" style='cursor:pointer'>"
//                    + "<i class=\"icon icon-print\"></i> Cetak Lampiran 5</a></li>\n" 
//                    + "<li class='printLaporan' data-masa-pajak='"+compareEsptpd.getCompareEMasaPajak()+"'"
//                    + "data-tahun-pajak='"+compareEsptpd.getCompareETahunPajak()+"' "
//                    + "data-npwpd='"+compareEsptpd.getCompareENpwpd()+"' "
//                    + "data-approot='"+approot+"'"
//                    + "data-lampiran='6'"
//                    + "role=\"presentation\"><a role=\"menuitem\" tabindex=\"-1\" style='cursor:pointer'>"
//                    + "<i class=\"icon icon-print\"></i> Cetak Lampiran 6</a></li>\n" 
//                    + "<li class='printLaporan' data-masa-pajak='"+compareEsptpd.getCompareEMasaPajak()+"'"
//                    + "data-tahun-pajak='"+compareEsptpd.getCompareETahunPajak()+"' "
//                    + "data-npwpd='"+compareEsptpd.getCompareENpwpd()+"' "
//                    + "data-approot='"+approot+"'"
//                    + "data-lampiran='7'"
//                    + "role=\"presentation\"><a role=\"menuitem\" tabindex=\"-1\" style='cursor:pointer'>"
//                    + "<i class=\"icon icon-print\"></i> Cetak Lampiran 7</a></li>\n" 
//                    + "</ul>\n" 
//                    + "</div>";
//            }
            ja.put(button);
            array.put(ja);
        }
        
        totalAfterFilter = total;
        
        try {
            result.put("iTotalRecords", total);
            result.put("iTotalDisplayRecords", totalAfterFilter);
            result.put("aaData", array);
        } catch (Exception e) {

        }
        
        return result;
    }
      
    //list table denda
    public JSONObject listViewDenda (HttpServletRequest request, HttpServletResponse response,String user){
        JSONObject result = new JSONObject();
       
        String[] cols = {""+PstViewDenda.fieldNames[PstViewDenda.FLD_NPWPD]+"", 
                        ""+PstViewDenda.fieldNames[PstViewDenda.FLD_bulan]+"", 
                        ""+PstViewDenda.fieldNames[PstViewDenda.FLD_tahun]+"", 
                        ""+PstViewDenda.fieldNames[PstViewDenda.FLD_TAGIHAN_PAJAK]+"",
                        ""+PstViewDenda.fieldNames[PstViewDenda.FLD_DENDA]+"",
                        ""+PstViewDenda.fieldNames[PstViewDenda.FLD_HARUS_DIBAYAR]+""};
      
        int amount = 10;
        int start = 0;
        int col = 0;
        String dir = "asc";
        String sStart = request.getParameter("iDisplayStart");
        String sAmount = request.getParameter("iDisplayLength");
        String sCol = request.getParameter("iSortCol_0");
        String sdir = request.getParameter("sSortDir_0");
        
        if (sStart != null) {
            start = Integer.parseInt(sStart);
            if (start < 0) {
                start = 0;
            }
        }
        if (sAmount != null) {
            amount = Integer.parseInt(sAmount);
            if (amount < 10) {
                amount = 10;
            }
        }
        if (sCol != null) {
            col = Integer.parseInt(sCol);
            if (col < 0)
                col = 0;
        }
        if (sdir != null) {
            if (!sdir.equals("asc"))
            dir = "desc";
        }
        
        String whereClause = "";
        
        if(user.equals("0")){
            whereClause = "";
        }else{
            whereClause = ""+PstAppUserWP.TBL_APPUSERWP+"."+PstAppUserWP.fieldNames[PstAppUserWP.FLD_USER_ID]+"='"+user+"'";
        }
      
        int total = -1;
        Vector listViewDenda = PstViewDenda.listJoin(0,0, whereClause, "");
        total =listViewDenda.size();
        String colName = cols[col];
        this.amount = amount;
        this.searchTerm = request.getParameter("sSearch");
        this.colName = colName;
        this.dir = dir;
        this.start = start;
        this.colOrder = col;
        
        try {
            result = getDataViewDenda(total, request,user);
        } catch(Exception ex){
            System.out.println(ex);
        }
       
       return result;
    }
    public JSONObject getDataViewDenda(int total, HttpServletRequest request,String user) throws JSONException{
        
        int totalAfterFilter = total;
        JSONObject result = new JSONObject();
        JSONArray array = new JSONArray();
        String approot = request.getParameter("approot");
        ViewDenda viewDenda = new ViewDenda();
        String order ="";
        
        //format decimal
      
        String pattern = "###,###.###";
        DecimalFormat decimalFormat = new DecimalFormat(pattern);

        String whereClause = "";
        
        if(user.equals("0")){
            whereClause = "";
        }else{
            
        }
        
        if(user.equals("0")){
            whereClause = "";
            if (this.searchTerm == null){
                whereClause += "";                  
            }else{
                whereClause +=" ("+PstViewDenda.TBL_VIEW_SIMPATDA_BELUM_BAYAR+"."+PstViewDenda.fieldNames[PstViewDenda.FLD_NPWPD]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstViewDenda.TBL_VIEW_SIMPATDA_BELUM_BAYAR+"."+PstViewDenda.fieldNames[PstViewDenda.FLD_bulan]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstViewDenda.TBL_VIEW_SIMPATDA_BELUM_BAYAR+"."+PstViewDenda.fieldNames[PstViewDenda.FLD_tahun]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstViewDenda.TBL_VIEW_SIMPATDA_BELUM_BAYAR+"."+PstViewDenda.fieldNames[PstViewDenda.FLD_TAGIHAN_PAJAK]+" like '%"+this.searchTerm+"%'";
                whereClause += ")";
            }
        }else{
            whereClause = ""+PstAppUserWP.TBL_APPUSERWP+"."+PstAppUserWP.fieldNames[PstAppUserWP.FLD_USER_ID]+"='"+user+"'";
            
            if (this.searchTerm == null){
                whereClause += "";                  
            }else{
                whereClause +=" and(";
                whereClause +=" "+PstViewDenda.TBL_VIEW_SIMPATDA_BELUM_BAYAR+"."+PstViewDenda.fieldNames[PstViewDenda.FLD_NPWPD]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstViewDenda.TBL_VIEW_SIMPATDA_BELUM_BAYAR+"."+PstViewDenda.fieldNames[PstViewDenda.FLD_bulan]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstViewDenda.TBL_VIEW_SIMPATDA_BELUM_BAYAR+"."+PstViewDenda.fieldNames[PstViewDenda.FLD_tahun]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstViewDenda.TBL_VIEW_SIMPATDA_BELUM_BAYAR+"."+PstViewDenda.fieldNames[PstViewDenda.FLD_TAGIHAN_PAJAK]+" like '%"+this.searchTerm+"%'";
                whereClause += ")";
            }
        }
        
        if (this.colOrder>=0){
            order += ""+PstViewDenda.TBL_VIEW_SIMPATDA_BELUM_BAYAR+"."+colName+" "+dir+"";
        }
        
        Vector listViewDenda = PstViewDenda.listJoin(start, amount,whereClause,order);
        
        for (int i =0 ; i<=listViewDenda.size()-1;i++){
            viewDenda = (ViewDenda) listViewDenda.get(i);
            JSONArray ja = new JSONArray();
            //double bayar_denda = denda(Integer.valueOf(viewDenda.getBulan()), Integer.valueOf(viewDenda.getTahun()),viewDenda.getTagihan_pajak());
            double besar_denda = Math.round(denda_perbln(Integer.valueOf(viewDenda.getBulan()),  Integer.valueOf(viewDenda.getTahun())));
            
            ja.put(viewDenda.getNpwpd());
            ja.put(indoMonth[viewDenda.getBulan()-1]);
            ja.put(viewDenda.getTahun());
            ja.put("Rp. "+decimalFormat.format(viewDenda.getTagihan_pajak()));//decimalFormat.format(Integer.valueOf(viewDenda.getTagihan_pajak())));
            ja.put("Rp. "+decimalFormat.format(viewDenda.getTagihan_denda())+" ("+Math.round(besar_denda)+"%)");
            ja.put("Rp. "+decimalFormat.format(viewDenda.getJumlah()));//keselu_denda(Integer.valueOf(viewDenda.getBulan()), Integer.valueOf(viewDenda.getTahun()), Integer.valueOf(viewDenda.getTagihan_pajak()))));
            array.put(ja);
        }
        
        totalAfterFilter = total;
        
        try {
            result.put("iTotalRecords", total);
            result.put("iTotalDisplayRecords", totalAfterFilter);
            result.put("aaData", array);
        } catch (Exception e) {

        }
        
        return result;
    }
    //table laporan piutang
    public JSONObject listViewPiutang (HttpServletRequest request, HttpServletResponse response,String user,String date_fd){
        JSONObject result = new JSONObject();
       
        String[] cols = {""+PstViewPembayaran.fieldNames[PstViewPembayaran.FLD_NPWPD]+"", 
                        ""+PstViewPembayaran.fieldNames[PstViewPembayaran.FLD_NAMA_BADAN]+"", 
                        "Jenis Usaha", 
                        "Potensi", 
                        "Realisai",
                        "Piutang"};
      
        int amount = 10;
        int start = 0;
        int col = 0;
        String dir = "asc";
        String sStart = request.getParameter("iDisplayStart");
        String sAmount = request.getParameter("iDisplayLength");
        String sCol = request.getParameter("iSortCol_0");
        String sdir = request.getParameter("sSortDir_0");
        
        if (sStart != null) {
            start = Integer.parseInt(sStart);
            if (start < 0) {
                start = 0;
            }
        }
        if (sAmount != null) {
            amount = Integer.parseInt(sAmount);
            if (amount < 10) {
                amount = 10;
            }
        }
        if (sCol != null) {
            col = Integer.parseInt(sCol);
            if (col < 0)
                col = 0;
        }
        if (sdir != null) {
            if (!sdir.equals("asc"))
            dir = "desc";
        }
        
        String whereClause = "";
        
        if(user.equals("0")){
            whereClause = "";
        }else{
            whereClause = ""+PstAppUserWP.TBL_APPUSERWP+"."+PstAppUserWP.fieldNames[PstAppUserWP.FLD_USER_ID]+"='"+user+"'";
        }
      
        int total = -1;
        Vector listViewPembayaran = PstViewPembayaran.listJoinPiutang(0,0, whereClause, "");
        total =listViewPembayaran.size();
        String colName = cols[col];
        this.amount = amount;
        this.searchTerm = request.getParameter("sSearch");
        this.colName = colName;
        this.dir = dir;
        this.start = start;
        this.colOrder = col;
        
        try {
            result = getDataViewPiutang(total, request,user,date_fd);
        } catch(Exception ex){
            System.out.println(ex);
        }
       
       return result;
    }
    public JSONObject getDataViewPiutang(int total, HttpServletRequest request,String user,String date_fd) throws JSONException{
        int totalAfterFilter = total;
        JSONObject result = new JSONObject();
        JSONArray array = new JSONArray();
        String approot = request.getParameter("approot");
        Piutang piutang = new Piutang();
        String order ="";
        
        //format decimal
      
        String pattern = "###,###.###";
        DecimalFormat rupiah = new DecimalFormat(pattern);

        String whereClause = "";
        
        if(user.equals("0")){
            whereClause = "";
        }else{
            
        }
        
        if(user.equals("0")){
            whereClause = "";
            if (this.searchTerm == null){
                whereClause += "";                  
            }else{
                whereClause +=" ("+PstViewPembayaran.TBL_VIEW_E_SPTPD+"."+PstViewPembayaran.fieldNames[PstViewPembayaran.FLD_NPWPD]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstViewPembayaran.fieldNames[PstViewPembayaran.FLD_NAMA_BADAN]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstViewPembayaran.fieldNames[PstViewPembayaran.FLD_JENISA_USAHA]+" like '%"+this.searchTerm+"%'";
                whereClause += ")";
            }
        }else{
            whereClause = ""+PstAppUserWP.TBL_APPUSERWP+"."+PstAppUserWP.fieldNames[PstAppUserWP.FLD_USER_ID]+"='"+user+"'";
            
            if (this.searchTerm == null){
                whereClause += "";                  
            }else{
                 whereClause +="and (`view_e_sptpd`."+PstViewPembayaran.TBL_VIEW_E_SPTPD+"."+PstViewPembayaran.fieldNames[PstViewPembayaran.FLD_NPWPD]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstViewPembayaran.TBL_VIEW_SIMPAN_E_SPTPD+"."+PstViewPembayaran.fieldNames[PstViewPembayaran.FLD_NAMA_BADAN]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstViewPembayaran.TBL_VIEW_E_SPTPD+"."+PstViewPembayaran.fieldNames[PstViewPembayaran.FLD_JENISA_USAHA]+" like '%"+this.searchTerm+"%'";
                whereClause += ")";
            }
        }
        
        if (this.colOrder>=0){
            order += ""+PstViewPembayaran.TBL_VIEW_E_SPTPD+"."+colName+" "+dir+"";
        }
        
        Vector listViewPiutang = PstViewPembayaran.listJoinPiutang(start, amount,whereClause,order);
        
        for (int i =0 ; i<=listViewPiutang.size()-1;i++){
            piutang = (Piutang) listViewPiutang.get(i);
            JSONArray ja = new JSONArray();
           
            ja.put(piutang.getNpwpd());
            ja.put(piutang.getNamausaha());
            
            //get jenis usaha
            Vector listsubjeniss = PstSubjenisusaha.list(0, 0,PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_NOMOR]+"="+piutang.getJenisusaha()+"", "");
            Subjenisusaha subenisUsaha = (Subjenisusaha)listsubjeniss.get(0);
            
            //get denda
            double blm_bayar = 0;
            Vector listViewDenda = PstViewDenda.listJoin(0, 0,"id_badan ="+piutang.getId_nama_badan()+" AND waktu <= '"+date_fd+"'","");
            for (int d =0 ; d<=listViewDenda.size()-1;d++){
                ViewDenda entViewDenda = (ViewDenda)listViewDenda.get(d);
                blm_bayar = blm_bayar + entViewDenda.getJumlah();
            }
            
            //get sudah bayar
            double sdh_bayar = 0;
            Vector listViewSudahBayar = PstViewSudahBayar.getsudahbayar(0, 0, "`view_e_sptpd`.`ID_NAMA_BADAN` = "+piutang.getId_nama_badan()+" AND `TGL_TX` <='"+date_fd+"' ", order);
            for (int s =0 ; s<=listViewSudahBayar.size()-1;s++){
                ViewSudahBayar entViewSudahBayar = (ViewSudahBayar)listViewSudahBayar.get(s);
                sdh_bayar = sdh_bayar + entViewSudahBayar.getHARUS_DIBAYAR();
            }
            
            double potensi = blm_bayar + sdh_bayar;
            double realisasi = potensi - sdh_bayar;
            ja.put(subenisUsaha.getNama());
            ja.put("Rp."+rupiah.format(potensi));
            ja.put("Rp. "+rupiah.format(sdh_bayar));//decimalFormat.format(Integer.valueOf(viewDenda.getTagihan_pajak())));
            ja.put("Rp. "+rupiah.format(realisasi));
            array.put(ja);
        }
        
        totalAfterFilter = total;
        
        try {
            result.put("iTotalRecords", total);
            result.put("iTotalDisplayRecords", totalAfterFilter);
            result.put("aaData", array);
        } catch (Exception e) {

        }
        
        return result;
    }
    
    //table laporan piutang jsn usaha
    public JSONObject listViewPiutangJns (HttpServletRequest request, HttpServletResponse response,String user,String date_fd){
        JSONObject result = new JSONObject();
       
        String[] cols = {"Jenis Usaha", 
                        "Potensi", 
                        "Realisai",
                        "Piutang"};
      
        int amount = 10;
        int start = 0;
        int col = 0;
        String dir = "asc";
        String sStart = request.getParameter("iDisplayStart");
        String sAmount = request.getParameter("iDisplayLength");
        String sCol = request.getParameter("iSortCol_0");
        String sdir = request.getParameter("sSortDir_0");
        
        if (sStart != null) {
            start = Integer.parseInt(sStart);
            if (start < 0) {
                start = 0;
            }
        }
        if (sAmount != null) {
            amount = Integer.parseInt(sAmount);
            if (amount < 10) {
                amount = 10;
            }
        }
        if (sCol != null) {
            col = Integer.parseInt(sCol);
            if (col < 0)
                col = 0;
        }
        if (sdir != null) {
            if (!sdir.equals("asc"))
            dir = "desc";
        }
        
        String whereClause = "";
        
        if(user.equals("0")){
            whereClause = "";
        }else{
            //whereClause = ""+PstAppUserWP.TBL_APPUSERWP+"."+PstAppUserWP.fieldNames[PstAppUserWP.FLD_USER_ID]+"='"+user+"'";
        }
      
        int total = -1;
        Vector listViewPembayaran = PstSubjenisusaha.listPiutangjsnbadan(0,0, whereClause, "");
        total =listViewPembayaran.size();
        String colName = cols[col];
        this.amount = amount;
        this.searchTerm = request.getParameter("sSearch");
        this.colName = colName;
        this.dir = dir;
        this.start = start;
        this.colOrder = col;
        
        try {
            result = getDataViewPiutangJns(total, request,user,date_fd);
        } catch(Exception ex){
            System.out.println(ex);
        }
       
       return result;
    }
    public JSONObject getDataViewPiutangJns(int total, HttpServletRequest request,String user,String date_fd) throws JSONException{
        int totalAfterFilter = total;
        JSONObject result = new JSONObject();
        JSONArray array = new JSONArray();
        String approot = request.getParameter("approot");
        Subjenisusaha entSubjenisusaha = new Subjenisusaha();
        String order ="";
        
        //format decimal
      
        String pattern = "###,###.###";
        DecimalFormat rupiah = new DecimalFormat(pattern);

        String whereClause = "";
        
        if(user.equals("0")){
            whereClause = "";
        }else{
            
        }
        
        if(user.equals("0")){
            whereClause = "";
            if (this.searchTerm == null){
                whereClause += "";                  
            }else{
                whereClause +=" ("+PstSubjenisusaha.TBL_SUBJENISUSAHA+"."+PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_NOMOR]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstSubjenisusaha.TBL_SUBJENISUSAHA+"."+PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_KD1]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstSubjenisusaha.TBL_SUBJENISUSAHA+"."+PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_KD2]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstSubjenisusaha.TBL_SUBJENISUSAHA+"."+PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_NAMA]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstSubjenisusaha.TBL_SUBJENISUSAHA+"."+PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_TARIF]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstSubjenisusaha.TBL_SUBJENISUSAHA+"."+PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_REKENING]+" like '%"+this.searchTerm+"%'";
                whereClause += ")";
            }
        }else{
            whereClause = ""+PstAppUserWP.TBL_APPUSERWP+"."+PstAppUserWP.fieldNames[PstAppUserWP.FLD_USER_ID]+"='"+user+"'";
            
            if (this.searchTerm == null){
                whereClause += "";                  
            }else{
                 whereClause +=" AND ("+PstSubjenisusaha.TBL_SUBJENISUSAHA+"."+PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_NOMOR]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstSubjenisusaha.TBL_SUBJENISUSAHA+"."+PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_KD1]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstSubjenisusaha.TBL_SUBJENISUSAHA+"."+PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_KD2]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstSubjenisusaha.TBL_SUBJENISUSAHA+"."+PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_NAMA]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstSubjenisusaha.TBL_SUBJENISUSAHA+"."+PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_TARIF]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstSubjenisusaha.TBL_SUBJENISUSAHA+"."+PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_REKENING]+" like '%"+this.searchTerm+"%'";
                whereClause += ")";
            }
        }
        
        if (this.colOrder>=0){
            order += ""+PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_NOMOR]+"";
        }
        
        Vector listViewPiutang = PstSubjenisusaha.listPiutangjsnbadan(start, amount,whereClause,order);
        
        for (int i =0 ; i<=listViewPiutang.size()-1;i++){
            entSubjenisusaha = (Subjenisusaha) listViewPiutang.get(i);
            JSONArray ja = new JSONArray();
            
            //get jenis usaha
            Vector listsubjeniss = PstSubjenisusaha.list(0, 0,PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_NOMOR]+"="+entSubjenisusaha.getNomor()+"", "");
            Subjenisusaha subenisUsaha = (Subjenisusaha)listsubjeniss.get(0);
            
            //get denda
            double blm_bayar = 0;
            Vector listViewDenda = PstViewDenda.listJoin(0, 0,"jenis_usaha = "+entSubjenisusaha.getNomor()+" AND waktu <= '"+date_fd+"'","");
            for (int d =0 ; d<=listViewDenda.size()-1;d++){
                ViewDenda entViewDenda = (ViewDenda)listViewDenda.get(d);
                blm_bayar = blm_bayar + entViewDenda.getJumlah();
            }
            
            
            
            //get sudah bayar
            double sdh_bayar = 0;
            Vector listViewSudahBayar = PstViewSudahBayar.getsudahbayar(0, 0, "`view_e_sptpd`.`KODE_PAJAK`="+entSubjenisusaha.getNomor()+" AND `TGL_TX` <='"+date_fd+"' ", "");
            for (int s =0 ; s<=listViewSudahBayar.size()-1;s++){
                ViewSudahBayar entViewSudahBayar = (ViewSudahBayar)listViewSudahBayar.get(s);
                sdh_bayar = sdh_bayar + entViewSudahBayar.getHARUS_DIBAYAR();
            }
            
            double potensi = blm_bayar + sdh_bayar;
            double realisasi = potensi - sdh_bayar;
            ja.put(subenisUsaha.getNama());
            ja.put("Rp."+rupiah.format(potensi));
            ja.put("Rp. "+rupiah.format(sdh_bayar));//decimalFormat.format(Integer.valueOf(viewDenda.getTagihan_pajak())));
            ja.put("Rp. "+rupiah.format(realisasi));
            array.put(ja);
        }
        
        totalAfterFilter = total;
        
        try {
            result.put("iTotalRecords", total);
            result.put("iTotalDisplayRecords", totalAfterFilter);
            result.put("aaData", array);
        } catch (Exception e) {

        }
        
        return result;
    }
    
    //table laporan denda
    public JSONObject listViewLaporanDenda (HttpServletRequest request, HttpServletResponse response,String user,String date_fd){
        JSONObject result = new JSONObject();
       
        String[] cols = {""+PstViewPembayaran.fieldNames[PstViewPembayaran.FLD_NPWPD]+"", 
                        ""+PstViewPembayaran.fieldNames[PstViewPembayaran.FLD_NAMA_BADAN]+"", 
                        "Jenis Usaha", 
                        "Potensi", 
                        "Realisai",
                        "Piutang"};
      
        int amount = 10;
        int start = 0;
        int col = 0;
        String dir = "asc";
        String sStart = request.getParameter("iDisplayStart");
        String sAmount = request.getParameter("iDisplayLength");
        String sCol = request.getParameter("iSortCol_0");
        String sdir = request.getParameter("sSortDir_0");
        
        if (sStart != null) {
            start = Integer.parseInt(sStart);
            if (start < 0) {
                start = 0;
            }
        }
        if (sAmount != null) {
            amount = Integer.parseInt(sAmount);
            if (amount < 10) {
                amount = 10;
            }
        }
        if (sCol != null) {
            col = Integer.parseInt(sCol);
            if (col < 0)
                col = 0;
        }
        if (sdir != null) {
            if (!sdir.equals("asc"))
            dir = "desc";
        }
        
        String whereClause = "";
        
        if(user.equals("0")){
            whereClause = "";
        }else{
            whereClause = ""+PstAppUserWP.TBL_APPUSERWP+"."+PstAppUserWP.fieldNames[PstAppUserWP.FLD_USER_ID]+"='"+user+"'";
        }
      
        int total = -1;
        Vector listViewPembayaran = PstViewPembayaran.listJoinPiutang(0,0, whereClause, "");
        total =listViewPembayaran.size();
        String colName = cols[col];
        this.amount = amount;
        this.searchTerm = request.getParameter("sSearch");
        this.colName = colName;
        this.dir = dir;
        this.start = start;
        this.colOrder = col;
        
        try {
            result = getDataViewLaporanDenda(total, request,user,date_fd);
        } catch(Exception ex){
            System.out.println(ex);
        }
       
       return result;
    }
    public JSONObject getDataViewLaporanDenda(int total, HttpServletRequest request,String user,String date_fd) throws JSONException{
        int totalAfterFilter = total;
        JSONObject result = new JSONObject();
        JSONArray array = new JSONArray();
        String approot = request.getParameter("approot");
        Piutang piutang = new Piutang();
        String order ="";
        
        //format decimal
      
        String pattern = "###,###.###";
        DecimalFormat rupiah = new DecimalFormat(pattern);

        String whereClause = "";
        
        if(user.equals("0")){
            whereClause = "";
        }else{
            
        }
        
        if(user.equals("0")){
            whereClause = "";
            if (this.searchTerm == null){
                whereClause += "";                  
            }else{
                whereClause +=" ("+PstViewPembayaran.TBL_VIEW_E_SPTPD+"."+PstViewPembayaran.fieldNames[PstViewPembayaran.FLD_NPWPD]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstViewPembayaran.fieldNames[PstViewPembayaran.FLD_NAMA_BADAN]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstViewPembayaran.fieldNames[PstViewPembayaran.FLD_JENISA_USAHA]+" like '%"+this.searchTerm+"%'";
                whereClause += ")";
            }
        }else{
            whereClause = ""+PstAppUserWP.TBL_APPUSERWP+"."+PstAppUserWP.fieldNames[PstAppUserWP.FLD_USER_ID]+"='"+user+"'";
            
            if (this.searchTerm == null){
                whereClause += "";                  
            }else{
                 whereClause +="and (`view_e_sptpd`."+PstViewPembayaran.TBL_VIEW_E_SPTPD+"."+PstViewPembayaran.fieldNames[PstViewPembayaran.FLD_NPWPD]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstViewPembayaran.TBL_VIEW_SIMPAN_E_SPTPD+"."+PstViewPembayaran.fieldNames[PstViewPembayaran.FLD_NAMA_BADAN]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstViewPembayaran.TBL_VIEW_E_SPTPD+"."+PstViewPembayaran.fieldNames[PstViewPembayaran.FLD_JENISA_USAHA]+" like '%"+this.searchTerm+"%'";
                whereClause += ")";
            }
        }
        
        if (this.colOrder>=0){
            order += ""+PstViewPembayaran.TBL_VIEW_E_SPTPD+"."+colName+" "+dir+"";
        }
        
        Vector listViewPiutang = PstViewPembayaran.listJoinPiutang(start, amount,whereClause,order);
        
        for (int i =0 ; i<=listViewPiutang.size()-1;i++){
            piutang = (Piutang) listViewPiutang.get(i);
            JSONArray ja = new JSONArray();
           
            ja.put(piutang.getNpwpd());
            ja.put(piutang.getNamausaha());
            
            //get nama usaha
            Vector listsubjeniss = PstSubjenisusaha.list(0, 0,PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_NOMOR]+"="+piutang.getJenisusaha()+"", "");
            Subjenisusaha subenisUsaha = (Subjenisusaha)listsubjeniss.get(0);
            
            //get denda
            double blm_bayar = 0;
            Vector listViewDenda = PstViewDenda.listJoin(0, 0,"id_badan ="+piutang.getId_nama_badan()+" AND waktu <= '"+date_fd+"'","");
            for (int d =0 ; d<=listViewDenda.size()-1;d++){
                ViewDenda entViewDenda = (ViewDenda)listViewDenda.get(d);
                blm_bayar = blm_bayar + entViewDenda.getTagihan_denda();
            }
            
            //get sudah bayar
            double sdh_bayar = 0;
            Vector listViewSudahBayar = PstViewSudahBayar.getsudahbayar(0, 0, "`view_e_sptpd`.`ID_NAMA_BADAN` = "+piutang.getId_nama_badan()+" AND `TGL_TX` <='"+date_fd+"' ", "");
            for (int s =0 ; s<=listViewSudahBayar.size()-1;s++){
                ViewSudahBayar entViewSudahBayar = (ViewSudahBayar)listViewSudahBayar.get(s);
                sdh_bayar = sdh_bayar + entViewSudahBayar.getDENDA();
            }
            
            double potensi = blm_bayar + sdh_bayar;
            double realisasi = potensi - sdh_bayar;
            ja.put(subenisUsaha.getNama());
            ja.put("Rp. "+rupiah.format(potensi));
            ja.put("Rp. "+rupiah.format(sdh_bayar));//decimalFormat.format(Integer.valueOf(viewDenda.getTagihan_pajak())));
            ja.put("Rp. "+rupiah.format(realisasi));
            array.put(ja);
        }
        
        totalAfterFilter = total;
        
        try {
            result.put("iTotalRecords", total);
            result.put("iTotalDisplayRecords", totalAfterFilter);
            result.put("aaData", array);
        } catch (Exception e) {

        }
        
        return result;
    }
    
    //table laporan denda jsn usaha
    public JSONObject listViewDendaJns (HttpServletRequest request, HttpServletResponse response,String user,String date_fd){
        JSONObject result = new JSONObject();
       
        String[] cols = {"Jenis Usaha", 
                        "Potensi", 
                        "Realisai",
                        "Piutang"};
      
        int amount = 10;
        int start = 0;
        int col = 0;
        String dir = "asc";
        String sStart = request.getParameter("iDisplayStart");
        String sAmount = request.getParameter("iDisplayLength");
        String sCol = request.getParameter("iSortCol_0");
        String sdir = request.getParameter("sSortDir_0");
        
        if (sStart != null) {
            start = Integer.parseInt(sStart);
            if (start < 0) {
                start = 0;
            }
        }
        if (sAmount != null) {
            amount = Integer.parseInt(sAmount);
            if (amount < 10) {
                amount = 10;
            }
        }
        if (sCol != null) {
            col = Integer.parseInt(sCol);
            if (col < 0)
                col = 0;
        }
        if (sdir != null) {
            if (!sdir.equals("asc"))
            dir = "desc";
        }
        
        String whereClause = "";
        
        if(user.equals("0")){
            whereClause = "";
        }else{
            //whereClause = ""+PstAppUserWP.TBL_APPUSERWP+"."+PstAppUserWP.fieldNames[PstAppUserWP.FLD_USER_ID]+"='"+user+"'";
        }
      
        int total = -1;
        Vector listViewPembayaran = PstSubjenisusaha.listPiutangjsnbadan(0,0, whereClause, "");
        total =listViewPembayaran.size();
        String colName = cols[col];
        this.amount = amount;
        this.searchTerm = request.getParameter("sSearch");
        this.colName = colName;
        this.dir = dir;
        this.start = start;
        this.colOrder = col;
        
        try {
            result = getDataViewDendaJns(total, request,user,date_fd);
        } catch(Exception ex){
            System.out.println(ex);
        }
       
       return result;
    }
    public JSONObject getDataViewDendaJns(int total, HttpServletRequest request,String user,String date_fd) throws JSONException{
        int totalAfterFilter = total;
        JSONObject result = new JSONObject();
        JSONArray array = new JSONArray();
        String approot = request.getParameter("approot");
        Subjenisusaha entSubjenisusaha = new Subjenisusaha();
        String order ="";
        
        //format decimal
      
        String pattern = "###,###.###";
        DecimalFormat rupiah = new DecimalFormat(pattern);

        String whereClause = "";
        
        if(user.equals("0")){
            whereClause = "";
        }else{
            
        }
        
        if(user.equals("0")){
            whereClause = "";
            if (this.searchTerm == null){
                whereClause += "";                  
            }else{
                whereClause +=" ("+PstSubjenisusaha.TBL_SUBJENISUSAHA+"."+PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_NOMOR]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstSubjenisusaha.TBL_SUBJENISUSAHA+"."+PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_KD1]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstSubjenisusaha.TBL_SUBJENISUSAHA+"."+PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_KD2]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstSubjenisusaha.TBL_SUBJENISUSAHA+"."+PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_NAMA]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstSubjenisusaha.TBL_SUBJENISUSAHA+"."+PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_TARIF]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstSubjenisusaha.TBL_SUBJENISUSAHA+"."+PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_REKENING]+" like '%"+this.searchTerm+"%'";
                whereClause += ")";
            }
        }else{
            whereClause = ""+PstAppUserWP.TBL_APPUSERWP+"."+PstAppUserWP.fieldNames[PstAppUserWP.FLD_USER_ID]+"='"+user+"'";
            
            if (this.searchTerm == null){
                whereClause += "";                  
            }else{
                 whereClause +=" AND ("+PstSubjenisusaha.TBL_SUBJENISUSAHA+"."+PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_NOMOR]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstSubjenisusaha.TBL_SUBJENISUSAHA+"."+PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_KD1]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstSubjenisusaha.TBL_SUBJENISUSAHA+"."+PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_KD2]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstSubjenisusaha.TBL_SUBJENISUSAHA+"."+PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_NAMA]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstSubjenisusaha.TBL_SUBJENISUSAHA+"."+PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_TARIF]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstSubjenisusaha.TBL_SUBJENISUSAHA+"."+PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_REKENING]+" like '%"+this.searchTerm+"%'";
                whereClause += ")";
            }
        }
        
        if (this.colOrder>=0){
            order += ""+PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_NOMOR]+"";
        }
        
        Vector listViewPiutang = PstSubjenisusaha.listPiutangjsnbadan(start, amount,whereClause,order);
        
        for (int i =0 ; i<=listViewPiutang.size()-1;i++){
            entSubjenisusaha = (Subjenisusaha) listViewPiutang.get(i);
            JSONArray ja = new JSONArray();
            
            //get jenis usaha
            Vector listsubjeniss = PstSubjenisusaha.list(0, 0,PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_NOMOR]+"="+entSubjenisusaha.getNomor()+"", "");
            Subjenisusaha subenisUsaha = (Subjenisusaha)listsubjeniss.get(0);
            
            //get denda
            double blm_bayar = 0;
            Vector listViewDenda = PstViewDenda.listJoin(0, 0,"jenis_usaha = "+entSubjenisusaha.getNomor()+" AND waktu <= '"+date_fd+"'","");
            for (int d =0 ; d<=listViewDenda.size()-1;d++){
                ViewDenda entViewDenda = (ViewDenda)listViewDenda.get(d);
                blm_bayar = blm_bayar + entViewDenda.getTagihan_denda();
            }
            
            //get sudah bayar
            double sdh_bayar = 0;
            Vector listViewSudahBayar = PstViewSudahBayar.getsudahbayar(0, 0, "`view_e_sptpd`.`KODE_PAJAK`="+entSubjenisusaha.getNomor()+" AND `TGL_TX` <='"+date_fd+"' ", "");
            for (int s =0 ; s<=listViewSudahBayar.size()-1;s++){
                ViewSudahBayar entViewSudahBayar = (ViewSudahBayar)listViewSudahBayar.get(s);
                sdh_bayar = sdh_bayar + entViewSudahBayar.getDENDA();
            }
            
            double potensi = blm_bayar + sdh_bayar;
            double realisasi = potensi - sdh_bayar;
            ja.put(subenisUsaha.getNama());
            ja.put("Rp."+rupiah.format(potensi));
            ja.put("Rp. "+rupiah.format(sdh_bayar));//decimalFormat.format(Integer.valueOf(viewDenda.getTagihan_pajak())));
            ja.put("Rp. "+rupiah.format(realisasi));
            array.put(ja);
        }
        
        totalAfterFilter = total;
        
        try {
            result.put("iTotalRecords", total);
            result.put("iTotalDisplayRecords", totalAfterFilter);
            result.put("aaData", array);
        } catch (Exception e) {

        }
        
        return result;
    }
    
    //table history
    public JSONObject listViewHistory (HttpServletRequest request, HttpServletResponse response,String user,String userid){
        JSONObject result = new JSONObject();
       
        String[] cols = {""+PstHistory.fieldNames[PstHistory.FLD_LOG_LOGIN_NAME]+"", 
                        ""+PstHistory.fieldNames[PstHistory.FLD_LOG_USER_ACTION]+"", 
                        ""+PstHistory.fieldNames[PstHistory.FLD_LOG_DOCUMENT_ID]+"", 
                        ""+PstHistory.fieldNames[PstHistory.FLD_LOG_OPEN_URL]+"", 
                        ""+PstHistory.fieldNames[PstHistory.FLD_LOG_UPDATE_DATE]+"",
                        ""+PstHistory.fieldNames[PstHistory.FLD_LOG_DETAIL]+""};
      
        int amount = 10;
        int start = 0;
        int col = 0;
        String dir = "asc";
        String sStart = request.getParameter("iDisplayStart");
        String sAmount = request.getParameter("iDisplayLength");
        String sCol = request.getParameter("iSortCol_0");
        String sdir = request.getParameter("sSortDir_0");
        
        if (sStart != null) {
            start = Integer.parseInt(sStart);
            if (start < 0) {
                start = 0;
            }
        }
        if (sAmount != null) {
            amount = Integer.parseInt(sAmount);
            if (amount < 10) {
                amount = 10;
            }
        }
        if (sCol != null) {
            col = Integer.parseInt(sCol);
            if (col < 0)
                col = 0;
        }
        if (sdir != null) {
            if (!sdir.equals("asc"))
            dir = "desc";
        }
        
        String whereClause = "";
        
        if(user.equals("0")){
            whereClause = "";
        }else{
            whereClause = ""+PstAppUserWP.TBL_APPUSERWP+"."+PstAppUserWP.fieldNames[PstAppUserWP.FLD_USER_ID]+"='"+user+"'";
        }
      
        int total = -1;
        Vector listViewHistory = PstHistory.list(0, 0, whereClause, "");
        total =listViewHistory.size();
        String colName = cols[col];
        this.amount = amount;
        this.searchTerm = request.getParameter("sSearch");
        this.colName = colName;
        this.dir = dir;
        this.start = start;
        this.colOrder = col;
        
        try {
            result = getDataViewHistory(total, request,user,userid);
        } catch(Exception ex){
            System.out.println(ex);
        }
       
       return result;
    }
    public JSONObject getDataViewHistory(int total, HttpServletRequest request,String user,String userid) throws JSONException{
        int totalAfterFilter = total;
        JSONObject result = new JSONObject();
        JSONArray array = new JSONArray();
        String approot = request.getParameter("approot");
        History history = new History();
        String order ="";
        
        //format decimal
      
        String pattern = "###,###.###";
        DecimalFormat rupiah = new DecimalFormat(pattern);

        String whereClause = "";
        
        if(user.equals("0")){
            whereClause = "";
        }else{
            
        }
        
        if(user.equals("0")){
            whereClause = "";
            if (this.searchTerm == null){
                whereClause += "";                  
            }else{
                whereClause +=" ("+PstHistory.fieldNames[PstHistory.FLD_LOG_LOGIN_NAME]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstHistory.fieldNames[PstHistory.FLD_LOG_USER_ACTION]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstHistory.fieldNames[PstHistory.FLD_LOG_DOCUMENT_ID]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstHistory.fieldNames[PstHistory.FLD_LOG_UPDATE_DATE]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstHistory.fieldNames[PstHistory.FLD_LOG_UPDATE_DATE]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstHistory.fieldNames[PstHistory.FLD_LOG_DETAIL]+" like '%"+this.searchTerm+"%'";
                whereClause += ")";
            }
        }else{
            whereClause = ""+PstAppUserWP.TBL_APPUSERWP+"."+PstAppUserWP.fieldNames[PstAppUserWP.FLD_USER_ID]+"='"+user+"'";
            
            if (this.searchTerm == null){
                whereClause += "";                  
            }else{
                whereClause +=" AND ("+PstHistory.fieldNames[PstHistory.FLD_LOG_LOGIN_NAME]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstHistory.fieldNames[PstHistory.FLD_LOG_USER_ACTION]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstHistory.fieldNames[PstHistory.FLD_LOG_DOCUMENT_ID]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstHistory.fieldNames[PstHistory.FLD_LOG_UPDATE_DATE]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstHistory.fieldNames[PstHistory.FLD_LOG_UPDATE_DATE]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstHistory.fieldNames[PstHistory.FLD_LOG_DETAIL]+" like '%"+this.searchTerm+"%'";
                 whereClause += ")";
            }
        }
        
        if (this.colOrder>=0){
            order += ""+PstViewPembayaran.TBL_VIEW_E_SPTPD+"."+colName+" "+dir+"";
        }
        
        Vector listViewHistory = PstHistory.list(start, amount, whereClause, "");
        
        for (int i =0 ; i<=listViewHistory.size()-1;i++){
            history = (History) listViewHistory.get(i);
            JSONArray ja = new JSONArray();
            
            AppUser appUser = new AppUser();
            Vector namaadmin = PstAppUser.listPartObj(0, 0, "`USER_ID`="+userid+"", "");
            appUser = (AppUser) namaadmin.get(0);
                
            ja.put(appUser.getFullName());
            ja.put(history.getLOG_USER_ACTION());
            ja.put(history.getLOG_DOCUMENT_ID());
            ja.put(history.getLOG_OPEN_URL());
            ja.put(history.getLOG_UPDATE_DATE());
            ja.put(history.getLOG_DETAIL());
            array.put(ja);
        }
        
        totalAfterFilter = total;
        
        try {
            result.put("iTotalRecords", total);
            result.put("iTotalDisplayRecords", totalAfterFilter);
            result.put("aaData", array);
        } catch (Exception e) {

        }
        
        return result;
    }
    
    //email get
    public void SendeMail(String requestemail,String Eemail,String npwpd,String id_badan,String kategori,String msgpriv,String subjects) throws JSONException{
        emailconf viewemail = new emailconf();
        Email email = new Email();
        Vector listEmail = PstEmail.listJoin(start, amount,"","");
        if (Eemail.equals("true")) {
            for (int i =0 ; i<=listEmail.size()-1;i++){
                viewemail = (emailconf) listEmail.get(i);
                email.SendEmail(viewemail.getEmail(), viewemail.getEmailPss(), requestemail,npwpd,id_badan,kategori,msgpriv,"PEMBERITAHUAN");
            }
        }else if(Eemail.equals("update")){
            viewemail = (emailconf) listEmail.get(0);
            email.SendEmail(viewemail.getEmail(), viewemail.getEmailPss(), requestemail,npwpd,id_badan,kategori,msgpriv,"PEMBERITAHUAN UPDATE DENDA");
        }else if(Eemail.equals("msgphr")){
            viewemail = (emailconf) listEmail.get(0);
            email.SendEmail(viewemail.getEmail(), viewemail.getEmailPss(), requestemail,npwpd,id_badan,kategori,msgpriv,subjects);
        }
    }
    
    //table all tagihan
    public JSONObject listAlltagihan(HttpServletRequest request, HttpServletResponse response,String user){
        JSONObject result = new JSONObject();
       
        String[] cols = {""+PstESPTPD.fieldNames[PstESPTPD.FLD_NPWPD]+"", 
                        "Tagihan", 
                        ""+PstESPTPD.fieldNames[PstESPTPD.FLD_ID_NAMA_BADAN]+"", 
                        ""+PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_PAJAK]+"", 
                        ""+PstESPTPD.fieldNames[PstESPTPD.FLD_MASA_PAJAK]+"",
                        ""+PstESPTPD.fieldNames[PstESPTPD.FLD_TAHUN_PAJAK]+"",
                        ""+PstESPTPD.fieldNames[PstESPTPD.FLD_JUMLAH_PAJAK]+"",
                        ""+PstESPTPD.fieldNames[PstESPTPD.FLD_DENDA]+"",
                        ""+PstESPTPD.fieldNames[PstESPTPD.FLD_HARUS_DIBAYAR]+"",
                        "Total Bayar",
                        "Status"};
      
        int amount = 10;
        int start = 0;
        int col = 0;
        String dir = "asc";
        String sStart = request.getParameter("iDisplayStart");
        String sAmount = request.getParameter("iDisplayLength");
        String sCol = request.getParameter("iSortCol_0");
        String sdir = request.getParameter("sSortDir_0");
        
        if (sStart != null) {
            start = Integer.parseInt(sStart);
            if (start < 0) {
                start = 0;
            }
        }
        if (sAmount != null) {
            amount = Integer.parseInt(sAmount);
            if (amount < 10) {
                amount = 10;
            }
        }
        if (sCol != null) {
            col = Integer.parseInt(sCol);
            if (col < 0)
                col = 0;
        }
        if (sdir != null) {
            if (!sdir.equals("asc"))
            dir = "desc";
        }
        
       String whereClause ="";
       if(user.equals("0")){
            whereClause = "";
            if (this.searchTerm == null){
                whereClause += "";                  
            }else{
                whereClause +=" ("+PstESPTPD.fieldNames[PstESPTPD.FLD_NPWPD]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_PAJAK]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstESPTPD.fieldNames[PstESPTPD.FLD_MASA_PAJAK]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstESPTPD.fieldNames[PstESPTPD.FLD_TAHUN_PAJAK]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstESPTPD.fieldNames[PstESPTPD.FLD_JUMLAH_PAJAK]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstESPTPD.fieldNames[PstESPTPD.FLD_DENDA]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstESPTPD.fieldNames[PstESPTPD.FLD_HARUS_DIBAYAR]+" like '%"+this.searchTerm+"%'";
                whereClause += ")";
            }
        }else{
            whereClause = ""+PstAppUserWP.TBL_APPUSERWP+"."+PstAppUserWP.fieldNames[PstAppUserWP.FLD_USER_ID]+"='"+user+"'";
            
            if (this.searchTerm == null){
                whereClause += "";                  
            }else{
                whereClause +=" AND ("+PstESPTPD.fieldNames[PstESPTPD.FLD_NPWPD]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_PAJAK]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstESPTPD.fieldNames[PstESPTPD.FLD_MASA_PAJAK]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstESPTPD.fieldNames[PstESPTPD.FLD_TAHUN_PAJAK]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstESPTPD.fieldNames[PstESPTPD.FLD_JUMLAH_PAJAK]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstESPTPD.fieldNames[PstESPTPD.FLD_DENDA]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstESPTPD.fieldNames[PstESPTPD.FLD_HARUS_DIBAYAR]+" like '%"+this.searchTerm+"%'";
                whereClause += ")";
            }
        }
        
//        if(user.equals("0")){
//            whereClause = "";
//        }else{
//            whereClause = ""+PstAppUserWP.TBL_APPUSERWP+"."+PstAppUserWP.fieldNames[PstAppUserWP.FLD_USER_ID]+"='"+user+"'";
//        }
      
        int total = -1;
        Vector listAlltagihan = PstESPTPD.list(0, 0, whereClause, "");
        total =listAlltagihan.size();
        String colName = cols[col];
        this.amount = amount;
        this.searchTerm = request.getParameter("sSearch");
        this.colName = colName;
        this.dir = dir;
        this.start = start;
        this.colOrder = col;
        
        try {
            result = getAlltagihan(total, request,user);
        } catch(Exception ex){
            System.out.println(ex);
        }
       
       return result;
    }
    public JSONObject getAlltagihan(int total, HttpServletRequest request,String user) throws JSONException{
        int totalAfterFilter = total;
        JSONObject result = new JSONObject();
        JSONArray array = new JSONArray();
        String approot = request.getParameter("approot");
        ESPTPD entEsptpd = new ESPTPD();
        String order ="";
        
        //format decimal
      
        String pattern = "###,###.###";
        DecimalFormat rupiah = new DecimalFormat(pattern);

        String whereClause = "";
        
        if(user.equals("0")){
            whereClause = "";
        }else{
            
        }
        
        if(user.equals("0")){
            whereClause = "";
            if (this.searchTerm == null){
                whereClause += "";                  
            }else{
                whereClause +=" ("+PstESPTPD.fieldNames[PstESPTPD.FLD_NPWPD]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_PAJAK]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstESPTPD.fieldNames[PstESPTPD.FLD_MASA_PAJAK]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstESPTPD.fieldNames[PstESPTPD.FLD_TAHUN_PAJAK]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstESPTPD.fieldNames[PstESPTPD.FLD_JUMLAH_PAJAK]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstESPTPD.fieldNames[PstESPTPD.FLD_DENDA]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstESPTPD.fieldNames[PstESPTPD.FLD_HARUS_DIBAYAR]+" like '%"+this.searchTerm+"%'";
                whereClause += ")";
            }
        }else{
            whereClause = ""+PstAppUserWP.TBL_APPUSERWP+"."+PstAppUserWP.fieldNames[PstAppUserWP.FLD_USER_ID]+"='"+user+"'";
            
            if (this.searchTerm == null){
                whereClause += "";                  
            }else{
                whereClause +=" AND ("+PstESPTPD.fieldNames[PstESPTPD.FLD_NPWPD]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_PAJAK]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstESPTPD.fieldNames[PstESPTPD.FLD_MASA_PAJAK]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstESPTPD.fieldNames[PstESPTPD.FLD_TAHUN_PAJAK]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstESPTPD.fieldNames[PstESPTPD.FLD_JUMLAH_PAJAK]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstESPTPD.fieldNames[PstESPTPD.FLD_DENDA]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstESPTPD.fieldNames[PstESPTPD.FLD_HARUS_DIBAYAR]+" like '%"+this.searchTerm+"%'";
                whereClause += ")";
            }
        }
        
        if (this.colOrder>=0){
            order += ""+PstESPTPD.TBL_ESPTPD+"."+colName+" "+dir+"";
        }
        
        Vector listAlltagihan = PstESPTPD.list(start, amount, whereClause, "");
        
        for (int i =0 ; i<=listAlltagihan.size()-1;i++){
            entEsptpd = (ESPTPD) listAlltagihan.get(i);
            JSONArray ja = new JSONArray();
                
            ja.put(entEsptpd.getENPWPD());
            ja.put(entEsptpd.geteOid());
            
            //get nama badan
            Vector listNamaBadan = PstNamaBadan.list(0,0, "`NPWPD` = '"+entEsptpd.getENPWPD()+"' AND "+PstNamaBadan.fieldNames[PstNamaBadan.FLD_BADAN_ID]+" = "+entEsptpd.getIdNamaBadan()+"", "");
            if(listNamaBadan.size() > 0 ){
                NamaBadan namabadan = (NamaBadan)listNamaBadan.get(0);
                ja.put(namabadan.getNbNamaBadan());
            }else{
                ja.put("Data Tidak Relevan");
            }
            //get jenis usaha
            Vector listsubjeniss = PstSubjenisusaha.list(0, 0,PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_NOMOR]+"="+entEsptpd.getEKodePajak()+"", "");
            if(listsubjeniss.size() > 0 ){
                Subjenisusaha subenisUsaha = (Subjenisusaha)listsubjeniss.get(0);
                ja.put(subenisUsaha.getNama());
            }else{
                ja.put("Data Tidak Relevan");
            }
            
            ja.put(indoMonth[Integer.parseInt(entEsptpd.getEMasaPajak())-1]);
            ja.put(entEsptpd.getETahunPajak());
            ja.put("Rp."+rupiah.format(entEsptpd.getEJumlahPajak()));
            ja.put("Rp."+rupiah.format(entEsptpd.getEDenda()));
            ja.put("Rp."+rupiah.format(entEsptpd.getEHarusBayar()));
            
            //get total bayar and Status
            Vector listDataSdhBayar = PstPaymentPhrforOpenPhr.list(0, 0, PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_NOID]+"="+entEsptpd.geteOid()+"", "");
            if (listDataSdhBayar.size() > 0) {
                PaymentPhrforOpenPhr entPaymentPhrforOpenPhr = (PaymentPhrforOpenPhr)listDataSdhBayar.get(0);
                ja.put("Rp."+rupiah.format(entPaymentPhrforOpenPhr.getTagihan()));
                if(entPaymentPhrforOpenPhr.getStatusBayar()==0){
                    ja.put("Sudah Bayar");
                }else if (entPaymentPhrforOpenPhr.getStatusBayar()==1){
                    ja.put("Riversal");
                }
            }else{
                ja.put("0");
                ja.put("Belum Bayar");
            }
            array.put(ja);
        }
        
        totalAfterFilter = total;
        
        try {
            result.put("iTotalRecords", total);
            result.put("iTotalDisplayRecords", totalAfterFilter);
            result.put("aaData", array);
        } catch (Exception e) {

        }
        
        return result;
    }
    
    //table allpembayaran
//    public JSONObject listAllpembayaran(HttpServletRequest request, HttpServletResponse response,String user){
//        JSONObject result = new JSONObject();
//       
//        String[] cols = {"No", 
//                        ""+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_IDBANK]+"", 
//                        ""+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_NPWPD]+"", 
//                        ""+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_NAMA]+"", 
//                        ""+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_TGLTRANSAKSI]+"",
//                        ""+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_BULAN]+"",
//                        ""+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_TAHUN]+"",
//                        ""+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_TAGIHAN]+"",
//                        "Status"};
//      
//        int amount = 10;
//        int start = 0;
//        int col = 0;
//        String dir = "asc";
//        String sStart = request.getParameter("iDisplayStart");
//        String sAmount = request.getParameter("iDisplayLength");
//        String sCol = request.getParameter("iSortCol_0");
//        String sdir = request.getParameter("sSortDir_0");
//        
//        if (sStart != null) {
//            start = Integer.parseInt(sStart);
//            if (start < 0) {
//                start = 0;
//            }
//        }
//        if (sAmount != null) {
//            amount = Integer.parseInt(sAmount);
//            if (amount < 10) {
//                amount = 10;
//            }
//        }
//        if (sCol != null) {
//            col = Integer.parseInt(sCol);
//            if (col < 0)
//                col = 0;
//        }
//        if (sdir != null) {
//            if (!sdir.equals("asc"))
//            dir = "desc";
//        }
//        
//       String whereClause ="";
//       if(user.equals("0")){
//            whereClause = "";
//            if (this.searchTerm == null){
//                whereClause += "";                  
//            }else{
//                whereClause +=" ("+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_IDBANK]+" like '%"+this.searchTerm+"%'";
//                whereClause +=" or "+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_NPWPD]+" like '%"+this.searchTerm+"%'";
//                whereClause +=" or "+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_NAMA]+" like '%"+this.searchTerm+"%'";
//                whereClause +=" or "+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_TGLTRANSAKSI]+" like '%"+this.searchTerm+"%'";
//                whereClause +=" or "+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_BULAN]+" like '%"+this.searchTerm+"%'";
//                whereClause +=" or "+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_TAHUN]+" like '%"+this.searchTerm+"%'";
//                whereClause +=" or "+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_TAGIHAN]+" like '%"+this.searchTerm+"%'";
//                 whereClause +=" or "+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_STATUSBAYAR]+" like '%"+this.searchTerm+"%'";
//                whereClause += ")";
//            }
//        }else{
//            whereClause = ""+PstAppUserWP.TBL_APPUSERWP+"."+PstAppUserWP.fieldNames[PstAppUserWP.FLD_USER_ID]+"='"+user+"'";
//            
//            if (this.searchTerm == null){
//                whereClause += "";                  
//            }else{
//               whereClause +=" AND ("+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_IDBANK]+" like '%"+this.searchTerm+"%'";
//                whereClause +=" or "+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_NPWPD]+" like '%"+this.searchTerm+"%'";
//                whereClause +=" or "+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_NAMA]+" like '%"+this.searchTerm+"%'";
//                whereClause +=" or "+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_TGLTRANSAKSI]+" like '%"+this.searchTerm+"%'";
//                whereClause +=" or "+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_BULAN]+" like '%"+this.searchTerm+"%'";
//                whereClause +=" or "+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_TAHUN]+" like '%"+this.searchTerm+"%'";
//                whereClause +=" or "+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_TAGIHAN]+" like '%"+this.searchTerm+"%'";
//                 whereClause +=" or "+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_STATUSBAYAR]+" like '%"+this.searchTerm+"%'";
//                whereClause += ")";
//            }
//        }   
//        
////        if(user.equals("0")){
////            whereClause = "";
////        }else{
////            whereClause = ""+PstAppUserWP.TBL_APPUSERWP+"."+PstAppUserWP.fieldNames[PstAppUserWP.FLD_USER_ID]+"='"+user+"'";
////        }
//      
//        int total = -1;
//        Vector listPembayaranall = PstPaymentPhrforOpenPhr.listJoinNamaBadan(0, 0, whereClause, "","");
//        total =listPembayaranall.size();
//        String colName = cols[col];
//        this.amount = amount;
//        this.searchTerm = request.getParameter("sSearch");
//        this.colName = colName;
//        this.dir = dir;
//        this.start = start;
//        this.colOrder = col;
//        
//        try {
//            result = getAllpembayaran(total, request,user);
//        } catch(Exception ex){
//            System.out.println(ex);
//        }
//       
//       return result;
//    }
//    public JSONObject getAllpembayaran(int total, HttpServletRequest request,String user) throws JSONException{
//        int totalAfterFilter = total;
//        JSONObject result = new JSONObject();
//        JSONArray array = new JSONArray();
//        String approot = request.getParameter("approot");
//        PaymentPhrforOpenPhr entPaymentPhrforOpenPhr = new PaymentPhrforOpenPhr();
//        String order ="";
//        
//        //format decimal
//      
//        String pattern = "###,###.###";
//        DecimalFormat rupiah = new DecimalFormat(pattern);
//
//        String whereClause = "";
//        
//        if(user.equals("0")){
//            whereClause = "";
//        }else{
//            
//        }
//        
//       if(user.equals("0")){
//            whereClause = "";
//            if (this.searchTerm == null){
//                whereClause += "";                  
//            }else{
//                whereClause +=" ("+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_IDBANK]+" like '%"+this.searchTerm+"%'";
//                whereClause +=" or "+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_NPWPD]+" like '%"+this.searchTerm+"%'";
//                whereClause +=" or "+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_NAMA]+" like '%"+this.searchTerm+"%'";
//                whereClause +=" or "+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_TGLTRANSAKSI]+" like '%"+this.searchTerm+"%'";
//                whereClause +=" or "+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_BULAN]+" like '%"+this.searchTerm+"%'";
//                whereClause +=" or "+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_TAHUN]+" like '%"+this.searchTerm+"%'";
//                whereClause +=" or "+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_TAGIHAN]+" like '%"+this.searchTerm+"%'";
//                 whereClause +=" or "+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_STATUSBAYAR]+" like '%"+this.searchTerm+"%'";
//                whereClause += ")";
//            }
//        }else{
//            whereClause = ""+PstAppUserWP.TBL_APPUSERWP+"."+PstAppUserWP.fieldNames[PstAppUserWP.FLD_USER_ID]+"='"+user+"'";
//            
//            if (this.searchTerm == null){
//                whereClause += "";                  
//            }else{
//               whereClause +=" AND ("+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_IDBANK]+" like '%"+this.searchTerm+"%'";
//                whereClause +=" or "+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_NPWPD]+" like '%"+this.searchTerm+"%'";
//                whereClause +=" or "+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_NAMA]+" like '%"+this.searchTerm+"%'";
//                whereClause +=" or "+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_TGLTRANSAKSI]+" like '%"+this.searchTerm+"%'";
//                whereClause +=" or "+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_BULAN]+" like '%"+this.searchTerm+"%'";
//                whereClause +=" or "+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_TAHUN]+" like '%"+this.searchTerm+"%'";
//                whereClause +=" or "+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_TAGIHAN]+" like '%"+this.searchTerm+"%'";
//                 whereClause +=" or "+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_STATUSBAYAR]+" like '%"+this.searchTerm+"%'";
//                whereClause += ")";
//            }
//        }       
//        
//        if (this.colOrder>=0){
//            order += ""+PstESPTPD.TBL_ESPTPD+"."+colName+" "+dir+"";
//        }
//        
//        Vector listPembayaranall = PstPaymentPhrforOpenPhr.listJoinNamaBadan(start, amount, whereClause, "","");
//        
//        for (int i =0 ; i<=listPembayaranall.size()-1;i++){
//            entPaymentPhrforOpenPhr = (PaymentPhrforOpenPhr) listPembayaranall.get(i);
//            JSONArray ja = new JSONArray();
//                
//            ja.put(i+1);
//            ja.put(entPaymentPhrforOpenPhr.getIdBank());
//            ja.put(entPaymentPhrforOpenPhr.getNpwpd());
//            ja.put(entPaymentPhrforOpenPhr.getNama());
//            ja.put(entPaymentPhrforOpenPhr.getTglTransaksi());
//            ja.put(indoMonth[Integer.parseInt(entPaymentPhrforOpenPhr.getBulan())-1]);
//            ja.put(entPaymentPhrforOpenPhr.getTahun());
//            ja.put("Rp."+rupiah.format(entPaymentPhrforOpenPhr.getTagihan()));
//            ja.put(entPaymentPhrforOpenPhr.getStatusBayar());
//            array.put(ja);
//        }
//        
//        totalAfterFilter = total;
//        
//        try {
//            result.put("iTotalRecords", total);
//            result.put("iTotalDisplayRecords", totalAfterFilter);
//            result.put("aaData", array);
//        } catch (Exception e) {
//
//        }
//        
//        return result;
//    }
    @Override 
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
	    throws ServletException, IOException {
        int iCommand = Integer.parseInt(request.getParameter("command"));
        if (iCommand==Command.LOAD){
            int table = Integer.parseInt(request.getParameter("table"));
            if (table==1){
                //loadEcompareSptPd
                JSONObject result = new JSONObject();
                String user = request.getParameter("user");
                String kategory = request.getParameter("kategory");
                String tglawal = request.getParameter("tglawal");
                String tglakhir = request.getParameter("tglakhir");
                String massap = request.getParameter("massap");
                String tahunp = request.getParameter("tahunp");
                String typecari = request.getParameter("typesearch");
                
                result = listCompareESPTPD(request, response,user,kategory,tglawal,tglakhir,massap,tahunp,typecari);
                response.setContentType("application/json");
                response.setHeader("Cache-Control", "no-store");
                PrintWriter out = response.getWriter();
                out.print(result);
            }else if (table==2){
                //load View All Simpatda
                JSONObject result = new JSONObject();
                String user = request.getParameter("user");
                String kategory = request.getParameter("kategory");
                String tglawal = request.getParameter("tglawal");
                String tglakhir = request.getParameter("tglakhir");
                String massap = request.getParameter("massap");
                String tahunp = request.getParameter("tahunp");
                String typecari = request.getParameter("typesearch");
                
                result = listViewAllSimpatda(request, response,user,kategory,tglawal,tglakhir,massap,tahunp,typecari);
                response.setContentType("application/json");
                response.setHeader("Cache-Control", "no-store");
                PrintWriter out = response.getWriter();
                out.print(result);
               
            }else if (table==3){
                //load View Pembayaran Simpatda
                JSONObject result = new JSONObject();
                String user = request.getParameter("user");
                String kategory = request.getParameter("kategory");
                String tglawal = request.getParameter("tglawal");
                String tglakhir = request.getParameter("tglakhir");
                
                result = listViewPembayaranSimpatda(request, response,user,kategory,tglawal,tglakhir);
                response.setContentType("application/json");
                response.setHeader("Cache-Control", "no-store");
                PrintWriter out = response.getWriter();
                out.print(result);
            }else if (table==4){
                //load View hitung denda
                JSONObject result = new JSONObject();
                String user = request.getParameter("user");
                result = listViewDenda(request, response,user);
                response.setContentType("application/json");
                response.setHeader("Cache-Control", "no-store");
                PrintWriter out = response.getWriter();
                out.print(result);
            }else if (table==5){
                //load View belum bayar
                JSONObject result = new JSONObject();
                String user = request.getParameter("user");
                String kategory = request.getParameter("kategory");
                String tglawal = request.getParameter("tglawal");
                String tglakhir = request.getParameter("tglakhir");
                String massap = request.getParameter("massap");
                String tahunp = request.getParameter("tahunp");
                String typecari = request.getParameter("typesearch");
                String jnsusaha = request.getParameter("jnsusaha");
                
                result = listViewBlmBayar(request, response, user, kategory, tglawal, tglakhir,massap,tahunp,typecari,jnsusaha);
                response.setContentType("application/json");
                response.setHeader("Cache-Control", "no-store");
                PrintWriter out = response.getWriter();
                out.print(result);
            }else if (table==6){
                //load View sudah bayar
                JSONObject result = new JSONObject();
                String user = request.getParameter("user");
                String kategory = request.getParameter("kategory");
                String tglawal = request.getParameter("tglawal");
                String tglakhir = request.getParameter("tglakhir");
                String massap = request.getParameter("massap");
                String tahunp = request.getParameter("tahunp");
                String typecari = request.getParameter("typesearch");
                String jnsusaha = request.getParameter("jnsusaha");
                
                result = listViewSudahBayar(request, response,user,kategory,tglawal,tglakhir,massap,tahunp,typecari,jnsusaha);
                response.setContentType("application/json");
                response.setHeader("Cache-Control", "no-store");
                PrintWriter out = response.getWriter();
                out.print(result);
            }else if (table==7){
                //load View pembayaran
                JSONObject result = new JSONObject();
                String user = request.getParameter("user");
                String kategory = request.getParameter("kategory");
                String tglawal = request.getParameter("tglawal");
                String tglakhir = request.getParameter("tglakhir");
                
                result = listViewPembayaran(request, response,user,kategory,tglawal,tglakhir);
                response.setContentType("application/json");
                response.setHeader("Cache-Control", "no-store");
                PrintWriter out = response.getWriter();
                out.print(result);
            }else if (table==8){
                //load View piutang
                JSONObject result = new JSONObject();
                String user = request.getParameter("user");
                String date_fd = request.getParameter("date");
                
                result = listViewPiutang(request, response,user,date_fd);
                response.setContentType("application/json");
                response.setHeader("Cache-Control", "no-store");
                PrintWriter out = response.getWriter();
                out.print(result);
            }else if (table==9){
                //load denda total
                JSONObject result = new JSONObject();
                String user = request.getParameter("user");
                String date_fd = request.getParameter("date");
                
                result = listViewLaporanDenda(request, response,user,date_fd);
                response.setContentType("application/json");
                response.setHeader("Cache-Control", "no-store");
                PrintWriter out = response.getWriter();
                out.print(result);
            }else if (table==10){
                //load history
                JSONObject result = new JSONObject();
                String user = request.getParameter("user");
                String userid = FRMQueryString.requestString(request,"userid");
                
                result = listViewHistory(request, response,user,userid);
                response.setContentType("application/json");
                response.setHeader("Cache-Control", "no-store");
                PrintWriter out = response.getWriter();
                out.print(result);
            }else if (table==11){
                //load history
                JSONObject result = new JSONObject();
                String user = request.getParameter("user");
                String date_fd = request.getParameter("date");
                
                result = listViewPiutangJns(request, response,user,date_fd);
                response.setContentType("application/json");
                response.setHeader("Cache-Control", "no-store");
                PrintWriter out = response.getWriter();
                out.print(result);
            }else if (table==12){
                //load history
                JSONObject result = new JSONObject();
                String user = request.getParameter("user");
                String date_fd = request.getParameter("date");
                
                result = listViewDendaJns(request, response,user,date_fd);
                response.setContentType("application/json");
                response.setHeader("Cache-Control", "no-store");
                PrintWriter out = response.getWriter();
                out.print(result);
            }else if (table==13){
                //load history
                JSONObject result = new JSONObject();
                String user = request.getParameter("user");
                
                result = listAlltagihan(request, response,user);
                response.setContentType("application/json");
                response.setHeader("Cache-Control", "no-store");
                PrintWriter out = response.getWriter();
                out.print(result);
            }else if (table==14){
                //load history
//                JSONObject result = new JSONObject();
//                String user = request.getParameter("user");
//                
//                result = listAllpembayaran(request, response,user);
//                response.setContentType("application/json");
//                response.setHeader("Cache-Control", "no-store");
//                PrintWriter out = response.getWriter();
//                out.print(result);
            }
        }else{
            processRequest(request, response);
        }
	
    }

    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
	    throws ServletException, IOException {
	processRequest(request, response);
    }

   
    @Override
    public String getServletInfo() {
	return "Short description";
    }// </editor-fold>
}
