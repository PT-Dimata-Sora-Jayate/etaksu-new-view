/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.dimata.wpupload.ajax;

import com.dimata.abt_pdam.entity.jenisPajak.PstJenisPajak;
import com.dimata.common.entity.email.PstSettingEmail;
import com.dimata.common.entity.email.SettingEmail;
import com.dimata.common.entity.location.Kabupaten;
import com.dimata.common.entity.location.PstKabupaten;
import com.dimata.common.entity.system.PstSystemProperty;
import com.dimata.dtaxintegration.entity.inquery.InqueryProses;
import com.dimata.dtaxintegration.entity.tagihan.TagihanDelete;
import com.dimata.dtaxintegration.session.DTaxIntegrationMonitor;
import com.dimata.gui.jsp.ControlCombo;
import com.dimata.harisma.entity.masterdata.DocMasterTemplate;
import com.dimata.harisma.entity.masterdata.PstDocMasterTemplate;
import com.dimata.iklan.entity.jenis_rek.PstRekJenis;
import com.dimata.qdep.db.DBException;
import com.dimata.qdep.form.FRMQueryString;
import com.dimata.util.Command;
import com.dimata.webclient.AppSetting;
import com.dimata.webclient.EchoLaporanPayment;
import com.dimata.webclient.EchoTagihanDeleteById;
import com.dimata.webclient.EchoTest;
import com.dimata.wponline.entity.abt.ABTMasterDetail;
import com.dimata.wponline.entity.abt.AbtMasterMain;
import com.dimata.wponline.entity.abt.PstABTMasterDetail;
import com.dimata.wponline.entity.abt.PstAbtMasterMain;
import com.dimata.wpupload.email.Email;
import com.dimata.wpupload.entity.angsuran.PstMappingAngsuran;
import com.dimata.wpupload.entity.esptpd.ESPTPD;
import com.dimata.wpupload.entity.esptpd.PstESPTPD;
import static com.dimata.wpupload.entity.esptpd.PstESPTPD.TBL_ESPTPD;
import com.dimata.wpupload.entity.esptpd.PstReklameSkpdDetail;
import com.dimata.wpupload.entity.esptpd.PstReklameSkpdMain;
import com.dimata.wpupload.entity.esptpd.PstReklame_jbb;
import com.dimata.wpupload.entity.esptpd.PstViewBelumBayar;
import com.dimata.wpupload.entity.esptpd.PstViewJenisKetetapan;
import com.dimata.wpupload.entity.esptpd.PstViewSudahBayar;
import com.dimata.wpupload.entity.esptpd.ReklameSkpdMain;
import com.dimata.wpupload.entity.esptpd.Reklame_jbb;
import com.dimata.wpupload.entity.esptpd.ViewJenisKetetapan;
import com.dimata.wpupload.entity.ketetapan.PstJenisKetetapan;
import com.dimata.wpupload.entity.parkir.PstTarifParkir;
import com.dimata.wpupload.entity.parkir.TarifParkir;
import com.dimata.wpupload.entity.reklame.PstReklamedenda;
import com.dimata.wpupload.entity.reklame.Reklamedenda;
import com.dimata.wpupload.entity.wpnamabadan.NamaBadan;
import com.dimata.wpupload.entity.wpnamabadan.PstNamaBadan;
import com.dimata.wpupload.entity.wpnamabadan.PstSubjenisusaha;
import com.dimata.wpupload.form.esptpd.FrmESPTPD;
import com.dimata.wpupload.logoffice.log_office;
import java.io.IOException;
import java.io.PrintWriter;
import java.text.DateFormat;
import java.text.DecimalFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Vector;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/**
 *
 * @author Asus
 */
public class belumBayarAjax extends HttpServlet {
    
    private String searchTerm;
    private String colName;
    private int colOrder;
    private String dir;
    private int start;
    private int amount;
    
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
    /**
     * Processes requests for both HTTP <code>GET</code> and <code>POST</code>
     * methods.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        
        //GET REQUEST
	int iCommand = FRMQueryString.requestCommand(request);
        String userid = FRMQueryString.requestString(request,"userid");
        String msgString = "";
        String user = FRMQueryString.requestString(request,"username");
        int action = FRMQueryString.requestInt(request,"action");
        int delType = FRMQueryString.requestInt(request,"delType");
        
        //GET CURRENT MONTH
	Calendar cal = Calendar.getInstance();
        
        if(action == 1){
            JSONObject objRespon = new JSONObject();
            String respon = "";
            String status = "1";
            if(iCommand == Command.DELETE && delType == 1){
                Long oidTagihan = FRMQueryString.requestLong(request, "oidTagihan");
                
                String wrEsptpd = PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_ID_ESPTPD]+"="+oidTagihan;
                Vector getEsptpd = PstESPTPD.list(0, 0, wrEsptpd, "");
                if(getEsptpd.size()>0){
                    ESPTPD entEsptpd = (ESPTPD) getEsptpd.get(0);
                    if(entEsptpd.getTypePajak() != AppSetting.TYPE_REPORT_REKLAME){
                        //del from view_e_sptpd
                        String wrTagihan = PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_ID_ESPTPD]+"="+oidTagihan+"";
                        long delTagihan = PstESPTPD.delTagihan(wrTagihan);
                        if(delTagihan>0){
                            //delete data di bank
                            String UPLOAD_BANK = PstSystemProperty.getValueByName("UPLOAD_ON_BANK");
                            if(UPLOAD_BANK.equals("1")){
                                if(chekTagihanDiBank(String.valueOf(oidTagihan), String.valueOf(entEsptpd.getTypePajak())).equals("00")){//chep apakah ada dibank atau tidak
                                    //delete tagihan di bank
                                    DeleteTagihanDiBank(String.valueOf(oidTagihan), String.valueOf(entEsptpd.getTypePajak()));
                                }
                            }
                            //delete pada mapping jika ada
                            String delMapping = ""+PstMappingAngsuran.fieldNames[PstMappingAngsuran.FLD_ID_SPTPD]+"="+oidTagihan;
                            PstMappingAngsuran.delByIdChild(0, 0, delMapping, "");
                            
                            respon = "Berhasil Hapus Tagihan";
                            status = "0";
                        }
                    }else{//jika reklame
                        try {
                            //get from reklame_master_main
                            String wrSkpdMain = PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_KODE_SKPD]+"="+oidTagihan;
                            Vector skpdMain = PstReklameSkpdMain.list(0, 0, wrSkpdMain, "");
                            if(skpdMain.size()>0){
                                ReklameSkpdMain entReklameSkpdMain = (ReklameSkpdMain)skpdMain.get(0);
                                
                                //del from reklame_skpd_main
                                long stSkpdMain = PstReklameSkpdMain.deleteExc(entReklameSkpdMain.getOID());
                                //delete data di bank
                                String UPLOAD_BANK = PstSystemProperty.getValueByName("UPLOAD_ON_BANK");
                                if(UPLOAD_BANK.equals("1")){
                                    if(chekTagihanDiBank(String.valueOf(oidTagihan), String.valueOf(entEsptpd.getTypePajak())).equals("00")){//chep apakah ada dibank atau tidak
                                        //delete tagihan di bank
                                        DeleteTagihanDiBank(String.valueOf(oidTagihan), String.valueOf(entEsptpd.getTypePajak()));
                                    }
                                }
                                
                                if(stSkpdMain > 0){
                                    //del from reklame_skpd_detail
                                    PstReklameSkpdDetail.delBySkpdMainId(entReklameSkpdMain.getOID());
                                    //delete data di bank
                                    if(UPLOAD_BANK.equals("1")){
                                        if(chekTagihanDiBank(String.valueOf(entReklameSkpdMain.getOID()), String.valueOf(entEsptpd.getTypePajak())).equals("00")){//chep apakah ada dibank atau tidak
                                            //delete tagihan di bank
                                            DeleteTagihanDiBank(String.valueOf(entReklameSkpdMain.getOID()), String.valueOf(entEsptpd.getTypePajak()));
                                        }
                                    }
                                    
                                    //get from reklame_jbb
                                    String wrJbbRek = PstReklame_jbb.fieldNames[PstReklame_jbb.FLD_SKPD_MAIN_ID]+"="+entReklameSkpdMain.getOID();
                                    Reklame_jbb entReklame_jbb = new Reklame_jbb();
                                    Vector getJbb = PstReklame_jbb.list(0, 0, wrJbbRek, "");
                                    //del from reklame_jbb
                                    if(getJbb.size()>0){
                                        entReklame_jbb = (Reklame_jbb) getJbb.get(0);
                                        PstReklame_jbb.deleteExc(entReklame_jbb.getOID());
                                        //delete data di bank
                                        if(UPLOAD_BANK.equals("1")){
                                            if(chekTagihanDiBank(String.valueOf(entReklame_jbb.getKode_skpd()), String.valueOf(entEsptpd.getTypePajak())).equals("00")){//chep apakah ada dibank atau tidak
                                                //delete tagihan di bank
                                                DeleteTagihanDiBank(String.valueOf(entReklame_jbb.getKode_skpd()), String.valueOf(entEsptpd.getTypePajak()));
                                            }
                                        }
                                    }
                                    
                                    //get from reklame_denda
                                    String wrDenda = PstReklamedenda.fieldNames[PstReklamedenda.FLD_SKPD_MAIN_ID]+"="+entReklameSkpdMain.getOID();
                                    Reklamedenda entReklamedenda =  new Reklamedenda();
                                    Vector getDenda = PstReklamedenda.list(0, 0, wrDenda, "");
                                    //del from reklame_denda
                                    if(getDenda.size()>0){
                                        entReklamedenda = (Reklamedenda) getDenda.get(0);
                                        PstReklamedenda.deleteExc(entReklamedenda.getOID());
                                        //delete data di bank
                                        if(UPLOAD_BANK.equals("1")){
                                            if(chekTagihanDiBank(String.valueOf(entReklamedenda.getKode_skpd()), String.valueOf(entEsptpd.getTypePajak())).equals("00")){//chep apakah ada dibank atau tidak
                                                //delete tagihan di bank
                                                DeleteTagihanDiBank(String.valueOf(entReklamedenda.getKode_skpd()), String.valueOf(entEsptpd.getTypePajak()));
                                            }
                                        }
                                    }
                                    
                                    //del from view_e_sptpd
                                    String wrTagihan = PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_ID_ESPTPD]+" IN ("+entReklameSkpdMain.getKode_skpd()+","+entReklame_jbb.getKode_skpd()+","+entReklamedenda.getKode_skpd()+")";
                                    long delTagihan = PstESPTPD.delTagihan(wrTagihan);
                                    if(delTagihan>0){
                                        respon = "Berhasil Hapus Tagihan";
                                        status = "0";
                                    }
                                }
                            }
                        }catch (DBException ex) {
                            respon = ex.getMessage();
                        }
                    }
                }
                
                try {
                    objRespon.put("respon", respon);
                    objRespon.put("ststus", status);
                } catch (JSONException ex) {
                    Logger.getLogger(belumBayarAjax.class.getName()).log(Level.SEVERE, null, ex);
                }
                response.getWriter().print(objRespon);
            }
        }
        
        if(iCommand == 1345){
            ESPTPD ubahlapor = new ESPTPD();
            Vector listlapor = PstESPTPD.list(0,0,"`KODE_ID_ESPTPD`="+userid+"","");
            if(listlapor.size()>0){
                ubahlapor= (ESPTPD) listlapor.get(0);
            }
            
            //ViewBelumBayar viewBelumBayar = new ViewBelumBayar();
//            Vector listnama = PstViewBelumBayar.listJoin(0,0,"`KODE_ID_ESPTPD`="+userid+"","");
//            if(listnama.size()>0){
//                viewBelumBayar= (ViewBelumBayar) listnama.get(0);
//            }
            //get tarif
            NamaBadan entNamaBadan = new NamaBadan();
            Vector getTarif = PstNamaBadan.list(0, 0, PstNamaBadan.fieldNames[PstNamaBadan.FLD_BADAN_ID]+"="+ubahlapor.getIdNamaBadan(), "");
            if (getTarif.size()>0) {
                entNamaBadan = (NamaBadan) getTarif.get(0);
            }
            
            String pattern = "###,###.###";
            DecimalFormat decimalFormat = new DecimalFormat(pattern);
        
            //omset
            double jmlhOmset = 0;
            if(entNamaBadan.getNbKDJenisWP().equals("4")){
                jmlhOmset = ubahlapor.getEHarusBayar();
            }else{
                jmlhOmset = Double.valueOf(ubahlapor.getEJumlahOmzet());
            }
            //services
            double dataServices = 0;
            double services = 0;
            if(ubahlapor.getEServiceTax()!=0){
                dataServices = (ubahlapor.getEServiceTax()/entNamaBadan.getNbTarif())*100;
                services = (dataServices == Double.NaN) ?  0 : dataServices;
            }
            
            //change title omset
            String titleOmset = "Jumlah Omset";
            String readOnly = "";
            if(entNamaBadan.getNbKDJenisWP().equals(""+AppSetting.TYPE_REPORT_ABT)){
                titleOmset = "Total Volume";
                readOnly = "readonly";
            }
            
            //proses tanggal input 
            String tglInput = "";
            SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");  
            tglInput = formatter.format(ubahlapor.getETglInput());
            
            //gettarif
            String tarif = "";
            if(entNamaBadan.getNbKDJenisWP().equals(""+AppSetting.TYPE_REPORT_PARKIR)){
                int massa = Integer.valueOf(""+ubahlapor.getEMasaPajak());
                int tahun = Integer.valueOf(""+ubahlapor.getETahunPajak());
                try {
                    String wrGetTarif = "YEAR(`"+PstTarifParkir.fieldNames[PstTarifParkir.FLD_TGL_BERLAKU]+"`) <= '"+tahun+"' ";
                           wrGetTarif += " AND MONTH(`"+PstTarifParkir.fieldNames[PstTarifParkir.FLD_TGL_BERLAKU]+"`) <= '"+massa+"'";
                    String order = PstTarifParkir.fieldNames[PstTarifParkir.FLD_TGL_BERLAKU]+" DESC";
                    Vector getTarifParkir = PstTarifParkir.list(0, 1, wrGetTarif, order);
                    tarif = "0";
                    if(getTarifParkir.size()>0){
                        TarifParkir entpar = (TarifParkir) getTarifParkir.get(0);
                        tarif = ""+entpar.getTarif();
                    }
                } catch (Exception e) {
                    tarif = "0";
                }
            }else{
                tarif = ""+entNamaBadan.getNbTarif();
            }
            
            String form = "";
            form =  "<div class=\"row\">"+
                        "<div class=\"col-xl-12\">"+
                            "<div class=\"card-body\">"+
                                "<div class=\"form-row\">";
            form +=                 "<div class=\"col-md-6\">\n" +
                                        "<div class=\"form-group\">"+
                                            "<label class=\"control-label\">NPWPD</label>" +
                                            "<input TYPE='hidden' id='jenisWp' NAME='jenisWp' class='span4' VALUE='"+entNamaBadan.getNbKDJenisWP()+"'> \n" +
                                            "<input TYPE='hidden' id='getOid' NAME='getOid' class='span4' VALUE='"+userid+"'> \n" +
                                            "<input TYPE='hidden' id='badanid' NAME='badanid' class='span4' VALUE='"+entNamaBadan.getOID()+"'> \n" +
                                            "<input TYPE='hidden' id='oid_badan' NAME='oid_badan' class='span4' VALUE='"+entNamaBadan.getOID()+"'> \n" +        
                                            "<input TYPE='TEXT' id='"+FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_NPWPD]+"'  NAME='"+FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_NPWPD]+"' class='form-control form-control-sm' VALUE='"+ubahlapor.getENPWPD()+"' required='required' readonly> \n" +
                                        "</div>"+
                                    "</div>";
            form +=                 "<div class=\"col-md-6\">\n" +
                                        "<div class=\"form-group\">"+
                                            "<label class=\"control-label\" >Nama</label>" +
                                            "<input TYPE='TEXT' id='nama'  NAME='nama' class='form-control form-control-sm' VALUE='"+entNamaBadan.getNbNamaBadan()+"' required='required' readonly> \n" +
                                        "</div>"+
                                    "</div>"+
                                "</div>"+
                                 "<div class=\"form-row\">" ;
            form +=                 "<div class=\"col-md-6\">\n" +
                                        "<div class=\"form-group\">"+
                                            "<label class=\"control-label\" >Tahun</label>";
                                            int currentYear =  cal.get(Calendar.YEAR);
                                            Vector years_key = new Vector(1,1);
                                            Vector years_value = new Vector(1,1);
                                            for(int i=currentYear-5;i<=currentYear;i++){
                                                years_key.add(""+i);
                                                years_value.add(""+i);
                                            }
            form +=                         ControlCombo.drawBootsratap("edt_"+FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_TAHUN_PAJAK] ,"", ubahlapor.getETahunPajak(), years_key, years_value, "required='required'", "form-control form-control-sm period");
            form +=                     "</div>"+
                                    "</div>";
            form +=                 "<div class=\"col-md-6\">\n" +
                                        "<div class=\"form-group\">"+
                                            "<label class=\"control-label\" >Bulan</label>";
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
            form +=                         ControlCombo.drawBootsratap("edt_"+FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_MASA_PAJAK],"", ""+ubahlapor.getEMasaPajak(), month_key, month_value, "", "massa_pajak form-control form-control-sm period");
            form +=                     "</div>"+
                                    "</div>"+
                                "</div>"+
                                "<div class=\"form-row\">";
            form +=                 "<div class=\"col-md-6\">\n" +
                                        "<div class=\"form-group\">"+
                                            "<label class=\"control-label\">Tanggal Input</label>" +
                                            "<input type=\"date\" value='"+tglInput+"' id='"+FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_TGL_INPUT]+"' name='"+FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_TGL_INPUT]+"' class=\"form-control form-control-sm\" required=\"required\">\n" +
                                        "</div>"+
                                    "</div>";
            form +=                 "<div class=\"col-md-6\">\n" +
                                        "<div class=\"form-group\">"+
                                            "<label class=\"control-label\" >"+titleOmset+"</label>";
            if(entNamaBadan.getNbKDJenisWP().equals(""+AppSetting.TYPE_REPORT_ABT)){
            form +="                        <input TYPE='TEXT' id='"+FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_JUMLAM_OMZET]+"_ABT'  NAME='"+FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_JUMLAM_OMZET]+"_ABT' class='form-control form-control-sm totalvolume' VALUE='"+decimalFormat.format(jmlhOmset)+"' required='required'> \n";
            }else{
            form +="                        <input TYPE='TEXT' id='"+FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_JUMLAM_OMZET]+"'  NAME='"+FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_JUMLAM_OMZET]+"' class='form-control form-control-sm calPajak' VALUE='"+decimalFormat.format(jmlhOmset)+"' required='required'> \n";
            }                        
            form +=                     "</div>"+
                                    "</div>"+
                                "</div>";
            if(entNamaBadan.getNbKDJenisWP().equals(""+AppSetting.TYPE_REPORT_ABT)){
            form +=             "<div class=\"form-row\">"+
                                    "<div class=\"col-md-12\">\n" +
                                        "<div class=\"form-group detailabt\">";
            form +=                         countAbt(jmlhOmset, entNamaBadan.getOID());
            form +=                     "</div>"+
                                    "</div>"+
                                "</div>";
            }
            form +=             "<div class=\"form-row\">"+
                                    "<div class=\"col-md-6\">\n" +
                                        "<div class=\"form-group\">"+
                                            "<label class=\"control-label\">Jumlah Service</label>" +
                                            "<input TYPE='TEXT' id='"+FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_JUMLAM_SERVICE]+"'  NAME='IN_"+FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_JUMLAM_SERVICE]+"' class='form-control form-control-sm calPajak' VALUE='"+decimalFormat.format(services)+"' required='required' "+readOnly+"> \n" +
                                        "</div>"+
                                    "</div>";
            form +=                 "<div class=\"col-md-6\">\n" +
                                        "<div class=\"form-group\">"+
                                            "<label class=\"control-label\" >Tarif(%)</label>" +
                                            "<input TYPE='TEXT' id='"+FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_TARIF]+"'  NAME='"+FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_TARIF]+"' class='form-control form-control-sm' VALUE='"+tarif+"' required='required' readonly> \n" +
                                        "</div>"+
                                    "</div>"+
                                "</div>"+
                                "<div class=\"form-row\">";
            form +=                 "<div class=\"col-md-6\">\n" +
                                        "<div class=\"form-group\">"+
                                            "<label class=\"control-label\">Jumlah Pajak</label>" +
                                            "<input TYPE='TEXT' id='"+FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_JUMLAH_PAJAK]+"'  NAME='"+FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_JUMLAH_PAJAK]+"' class='form-control form-control-sm jmlpajak' VALUE='"+decimalFormat.format(ubahlapor.getEJumlahPajak())+"' required='required' readonly> \n" +
                                        "</div>"+
                                    "</div>";
            form +=                 "<div class=\"col-md-6\">\n" +
                                        "<div class=\"form-group\">"+
                                            "<label class=\"control-label\" >Services Tax</label>" +
                                            "<input TYPE='TEXT' id='"+FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_SERVICE_TAX]+"'  NAME='"+FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_SERVICE_TAX]+"' class='form-control form-control-sm' VALUE='"+decimalFormat.format(ubahlapor.getEServiceTax())+"' required='required' readonly> \n" +
                                        "</div>"+
                                    "</div>"+
                                "</div>"+
                                "<div class=\"form-row\">";
            form +=                 "<div class=\"col-md-6\">\n" +
                                        "<div class=\"form-group\">"+
                                            "<label class=\"control-label\">Denda(<b><span id='n_denda' name=\"n_denda\"></span>%</b>)</label>" +
                                            "<input TYPE='TEXT' id='"+FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_DENDA]+"'  NAME='"+FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_DENDA]+"' class='form-control form-control-sm' VALUE='"+decimalFormat.format(ubahlapor.getEDenda())+"' required='required' readonly> \n" +
                                        "</div>"+
                                    "</div>";
            form +=                 "<div class=\"col-md-6\">\n" +
                                        "<div class=\"form-group\">"+
                                            "<label class=\"control-label\" >Total Bayar</label>" +
                                            "<input TYPE='TEXT' id='"+FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_HARUS_DIBAYAR]+"'  NAME='"+FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_HARUS_DIBAYAR]+"' class='form-control form-control-sm hrsbayar' VALUE='"+decimalFormat.format(ubahlapor.getEHarusBayar())+"' required='required' readonly> \n" +
                                        "</div>"+
                                    "</div>"+
                                "</div>"+
                            "</div>"+
                        "</div>"+
                    "</div>";
            
            response.getWriter().print(form);
        }else if(iCommand == 1346){
            String msgstring = "";
            ESPTPD entEsptpd = new ESPTPD();
            //deleye tagihan di bank
            TagihanDelete tagihanDelete = new TagihanDelete();
            EchoTagihanDeleteById echoTagihanDeleteById = new EchoTagihanDeleteById();
            DTaxIntegrationMonitor dTax = new DTaxIntegrationMonitor();
            String respon = "00";
            
            try {
                String jenisWp = FRMQueryString.requestString(request, "jenisWp");

                entEsptpd.setOID(Long.valueOf(FRMQueryString.requestString(request, "kodeoid")));
                entEsptpd.setEMasaPajak(FRMQueryString.requestString(request, "edt_"+FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_MASA_PAJAK]));
                entEsptpd.setETahunPajak(FRMQueryString.requestString(request, "edt_"+FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_TAHUN_PAJAK]));

                DateFormat format1 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
                //get time now
                SimpleDateFormat formatter = new SimpleDateFormat("HH:mm:ss");  
                Date date = new Date();
                //get date
                String  date_input = FRMQueryString.requestString(request,"FRM_FIELD_E_TGL_INPUT")+" "+formatter.format(date);
                Date tanggalinput = format1.parse(date_input);
                entEsptpd.setETglInput(tanggalinput);

                if(jenisWp.equals(""+AppSetting.TYPE_REPORT_ABT)){
                    entEsptpd.setEJumlahOmzet(FRMQueryString.requestString(request, FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_JUMLAM_OMZET]+"_ABT"));
                }else{
                    entEsptpd.setEJumlahOmzet(FRMQueryString.requestString(request, FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_JUMLAM_OMZET]));
                }

                entEsptpd.setEServiceTax(Double.valueOf(FRMQueryString.requestString(request, FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_SERVICE_TAX])));
                entEsptpd.setEJumlahPajak(Double.valueOf(FRMQueryString.requestString(request, FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_JUMLAH_PAJAK])));
                entEsptpd.setEDenda(Double.valueOf(FRMQueryString.requestString(request, FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_DENDA])));
                entEsptpd.setEHarusBayar(Double.valueOf(FRMQueryString.requestString(request, FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_HARUS_DIBAYAR])));

                String idesptpd = FRMQueryString.requestString(request, "kodeoid");
                String masaPajakup = FRMQueryString.requestString(request, FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_MASA_PAJAK]);
                String tahunPajakup = FRMQueryString.requestString(request, FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_TAHUN_PAJAK]);
                //chek koneksi ke bank
                EchoTest echo = new EchoTest();

                respon = echo.chekKoneksiKeBank();
                //update on aplikasi
                msgString = updatelapor(entEsptpd, user, userid);
                //delete di bank
                if(respon.equals("00") && msgString.equals("SUCCES")){
                    if(jenisWp.equals(""+AppSetting.TYPE_REPORT_REKLAME)){
                        tagihanDelete.setsUser(AppSetting.USERNAME_REKLAME);
                        tagihanDelete.setsPassword(AppSetting.PWD_REKLAME);
                        tagihanDelete.setsInstansi(AppSetting.INSTANSI_REKLAME);
                    }else if(jenisWp.equals(""+AppSetting.TYPE_REPORT_ABT)){
                        tagihanDelete.setsUser(AppSetting.USERNAME_ABT);
                        tagihanDelete.setsPassword(AppSetting.PWD_ABT);
                        tagihanDelete.setsInstansi(AppSetting.INSTANSI_ABT);
                    }else if(jenisWp.equals(""+AppSetting.TYPE_REPORT_PENERANGAN_JALAN)){
                        tagihanDelete.setsUser(AppSetting.USERNAME_JALAN);
                        tagihanDelete.setsPassword(AppSetting.PWD_JALAN);
                        tagihanDelete.setsInstansi(AppSetting.INSTANSI_JALAN);
                    }else if(jenisWp.equals(""+AppSetting.TYPE_REPORT_PARKIR)){
                        tagihanDelete.setsUser(AppSetting.USERNAME_PARKIR);
                        tagihanDelete.setsPassword(AppSetting.PWD_PARKIR);
                        tagihanDelete.setsInstansi(AppSetting.INSTANSI_PARKIR);
                    }
                    tagihanDelete.setsNoId(""+entEsptpd.getOID());
                    echoTagihanDeleteById.action(tagihanDelete);
    
                    //insert to bank
                    if(jenisWp.equals(""+AppSetting.TYPE_REPORT_REKLAME)){
                        dTax.prosesSimpatdaReklameByid(""+entEsptpd.getOID());
                    }else if(jenisWp.equals(""+AppSetting.TYPE_REPORT_ABT)){
                        dTax.prosesSimpatdaAbtByid(""+entEsptpd.getOID());
                    }else if(jenisWp.equals(""+AppSetting.TYPE_REPORT_PENERANGAN_JALAN)){
                        dTax.prosesSimpatdaJalanById(""+entEsptpd.getOID());
                    }else if(jenisWp.equals(""+AppSetting.TYPE_REPORT_PARKIR)){
                        dTax.prosesSimpatdaParkirById(""+entEsptpd.getOID());
                    }
                }
            } catch (ParseException ex) {
                Logger.getLogger(PelaporanPajakHandler.class.getName()).log(Level.SEVERE, null, ex);
            }
            response.getWriter().print(msgString+""+respon);
        }else if(iCommand == 1347){
            JSONObject objRespon = new JSONObject();
            String respon = "";
            String status = "1";
            try {
                String tujuanEmail = FRMQueryString.requestString(request, "sendTo");
                String param = FRMQueryString.requestString(request, "param");
                String noNotif = FRMQueryString.requestString(request, "noNotif");
                String tglterbit = FRMQueryString.requestString(request, "tglterbit");
                Email email = new Email();
                String idEmail = PstSystemProperty.getValueByName("EMAIL_NOTIFIKASI");
                SettingEmail entEmail = PstSettingEmail.fetch(Long.valueOf(idEmail));
                String massageNotif = notifReklame(param,tglterbit);
                if(!massageNotif.equals("1")){
                    String e_ststus = email.notifReklame(massageNotif, entEmail.getHost(), entEmail.getEmailName(), entEmail.getPassword(), tujuanEmail, entEmail.getEmailName(), "PEMBERITAHUAN", "", entEmail.getPort(), "1");
                    if(e_ststus.equals("0")){
                        respon = "Berhasil Mengirim Peberitahuan";
                        status = "0";
                    }else{
                        respon = e_ststus;
                        status = "1";
                    }
                }else{
                    respon = "Gagal Membuat Pemberitahuan";
                    status = "1";
                }
                
            } catch (Exception e) {
                respon = e.getMessage();
                status = "1";
            }
            try {
                objRespon.put("respon", respon);
                objRespon.put("ststus", status);
            } catch (JSONException ex) {
                System.out.println(ex.getMessage());
            }
            response.getWriter().print(objRespon);
        }
    }
    
//    update laporan
    public synchronized String updatelapor(ESPTPD entEsptpd,String user,String userid){
        String msgstatus = "";
        try {
            Vector listESPTPD = PstESPTPD.list(0, 0, "KODE_ID_ESPTPD='"+entEsptpd.getOID()+"'", "");
            if(listESPTPD.size()>0){
                try{
                    ESPTPD updateDenda = (ESPTPD)listESPTPD.get(0);
                    updateDenda.setOID(entEsptpd.getOID());
                    updateDenda.setEMasaPajak(entEsptpd.getEMasaPajak());
                    updateDenda.setETahunPajak(entEsptpd.getETahunPajak());
                    updateDenda.setEJumlahOmzet(entEsptpd.getEJumlahOmzet());
                    updateDenda.seteJumlahService(entEsptpd.getEServiceTax());
                    updateDenda.setEJumlahPajak(entEsptpd.getEJumlahPajak());
                    updateDenda.setEDenda(entEsptpd.getEDenda());
                    updateDenda.setEHarusBayar(entEsptpd.getEHarusBayar());
                    long oid = PstESPTPD.updatemasapajak(updateDenda,user,userid);
                    if(oid==0){
                        msgstatus ="SUCCES";
                        
                        String ditail = "Masa Pajak : "+entEsptpd.getEMasaPajak()+" | Tahun Pajak : "+entEsptpd.getETahunPajak()+" | Jumlah Omset="+entEsptpd.getEJumlahOmzet()+" | Jumlah Services="+entEsptpd.geteJumlahService();
                        String urlaction = "http://localhost:8080/dTaxintegration/PelaporanPajakHandler?command=1346&kodeoid="+entEsptpd.getOID()+"&username="+user+"&userid="+userid+"";
                        log_office logSysHistory = new log_office();
                        logSysHistory.updatetLog( entEsptpd.getOID(), ditail, TBL_ESPTPD, user, urlaction, Long.parseLong(userid));
                    }
                }catch(Exception ec){
                }
            }
        } catch (Exception ex) {
             System.out.println(ex);
        }
        return msgstatus;
    }
    
    //list table belum bayar
    public JSONObject listViewBlmBayar (HttpServletRequest request, HttpServletResponse response,String user){
        String tglawal = FRMQueryString.requestString(request,"schDateFrom");
        String tglakhir = FRMQueryString.requestString(request,"schDateTo");
        String jenisPajak = FRMQueryString.requestString(request,"schJenisPajak");
        String jenisDokumen = FRMQueryString.requestString(request,"schDocType");
        String abtJenis = FRMQueryString.requestString(request,"schAbtJenis");
        String statusRek = FRMQueryString.requestString(request,"schStatusRek");
        String jenisUsaha = FRMQueryString.requestString(request,"schJenisUsaha");
        String blnBulan = FRMQueryString.requestString(request,"schBulanBln");
        String blnTahun = FRMQueryString.requestString(request,"schTahunBln");
        String tahun = FRMQueryString.requestString(request,"schTahun");
        String jthBulan = FRMQueryString.requestString(request,"schJthBulan");
        String jthTahun = FRMQueryString.requestString(request,"schJthTahun");
        
        String typeSearch = FRMQueryString.requestString(request,"typeSearch");
        
        JSONObject result = new JSONObject();
        String[] cols = {""+PstESPTPD.fieldNames[PstESPTPD.FLD_NPWPD]+"", 
                        ""+PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_ID_ESPTPD]+"",
                        ""+PstViewJenisKetetapan.fieldNames[PstViewJenisKetetapan.FLD_JENIS_KETETAPAN]+"",
                        ""+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NAMA_BADAN]+"",
                        ""+PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_NAMA]+"", 
                        ""+PstJenisPajak.fieldNames[PstJenisPajak.FLD_KODE]+"", 
                        ""+PstESPTPD.fieldNames[PstESPTPD.FLD_MASA_PAJAK]+"",
                        ""+PstESPTPD.fieldNames[PstESPTPD.FLD_TAHUN_PAJAK]+"",
                        ""+PstESPTPD.fieldNames[PstESPTPD.FLD_JUMLAH_PAJAK]+"",
                        ""+PstESPTPD.fieldNames[PstESPTPD.FLD_DENDA]+"",
                        ""+PstESPTPD.fieldNames[PstESPTPD.FLD_HARUS_DIBAYAR]+"",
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
        String colName = cols[col];
        this.amount = amount;
        this.searchTerm = request.getParameter("sSearch");
        this.colName = colName;
        this.dir = dir;
        this.start = start;
        this.colOrder = col;
        
        String whereClause = "";
        
        if (this.searchTerm == null){
            if(!tglawal.equals("0") && !tglakhir.equals("0") && typeSearch.equals("1")){
                whereClause += " "+PstESPTPD.TBL_ESPTPD+".`TGL_INPUT` BETWEEN '"+tglawal+"' AND '"+tglakhir+" 23:59:59' "; 
            }                 
        }else{
            whereClause += "";
            whereClause +=" ("+PstViewBelumBayar.TBL_VIEW_E_SPTPD+"."+PstViewBelumBayar.fieldNames[PstViewBelumBayar.FLD_NPWPD]+" like '%"+this.searchTerm+"%'";
            //whereClause +=" or "+PstViewBelumBayar.TBL_VIEW_SIMPAN_E_SPTPD+"."+PstViewBelumBayar.fieldNames[PstViewBelumBayar.FLD_nama]+" like '%"+this.searchTerm+"%'";
            whereClause +=" or "+PstNamaBadan.TBL_NAMABADAN+"."+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NAMA_BADAN]+" like '%"+this.searchTerm+"%'";
            whereClause +=" or "+PstViewBelumBayar.TBL_VIEW_E_SPTPD+"."+PstViewBelumBayar.fieldNames[PstViewBelumBayar.FLD_MASA_PAJAK]+" like '%"+this.searchTerm+"%'";
            whereClause +=" or "+PstViewBelumBayar.TBL_VIEW_E_SPTPD+"."+PstViewBelumBayar.fieldNames[PstViewBelumBayar.FLD_TAHUN_PAJAK]+" like '%"+this.searchTerm+"%'";
            whereClause +=" or "+PstViewBelumBayar.TBL_VIEW_E_SPTPD+"."+PstViewBelumBayar.fieldNames[PstViewBelumBayar.FLD_JUMLAH_PAJAK]+" like '%"+this.searchTerm+"%'";
            whereClause +=" or "+PstViewBelumBayar.TBL_VIEW_E_SPTPD+"."+PstViewBelumBayar.fieldNames[PstViewBelumBayar.FLD_KODE_ID_ESPTPD]+" like '%"+this.searchTerm+"%'";
            whereClause += ")";
            if(!tglawal.equals("0") && !tglakhir.equals("0") && typeSearch.equals("1")){
                whereClause += " And "+PstESPTPD.TBL_ESPTPD+".`TGL_INPUT` BETWEEN '"+tglawal+"' AND '"+tglakhir+" 23:59:59' "; 
            }
        }
        
        whereClause += " AND `KODE_ID_ESPTPD` NOT IN(SELECT `NO_ID` FROM `integrasi_pembayaran_phr_bank`) ";
        
        String WeCategory = " "+whereClause;
        if(jenisPajak != ""){
           WeCategory +=" And "+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_PAJAK]+"="+jenisPajak;
        }if(jenisDokumen != ""){
            WeCategory +=" And "+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_LAPORAN]+"="+jenisDokumen;
        }if(abtJenis != "") {
           WeCategory += " And "+PstNamaBadan.TBL_NAMABADAN+"."+PstNamaBadan.fieldNames[PstNamaBadan.FLD_ABT_JENIS_ID]+"="+abtJenis;
        }if(statusRek != "" && statusRek.equals("3") && jenisPajak.equals(""+AppSetting.TYPE_REPORT_REKLAME)) {
           WeCategory += " AND "+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_STATUS]+"="+statusRek+"";
        }else if(statusRek != "" && jenisPajak.equals(""+AppSetting.TYPE_REPORT_REKLAME)){
            WeCategory += " And "+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_JENIS_PERMOHONAN]+"="+statusRek+"";
             WeCategory += " AND "+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_STATUS]+"!=3";
        }if(jenisUsaha != ""){
            WeCategory += " And "+PstNamaBadan.TBL_NAMABADAN+"."+PstNamaBadan.fieldNames[PstNamaBadan.FLD_KODE_JENIS_USAHA]+"="+jenisUsaha;
        }if(blnBulan != "" && blnTahun != "" && typeSearch.equals("2")){
            WeCategory += " And ("+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_MASA_PAJAK]+"='"+blnBulan+"'";
            WeCategory += " And "+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_TAHUN_PAJAK]+"='"+blnTahun+"')";
        }if(tahun != "" && typeSearch.equals("3")){
            WeCategory += " And "+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_TAHUN_PAJAK]+"="+tahun;
        }
        String wrJthTempo = typeSearch+","+jthBulan+","+jthTahun;
        int total = -1;
        Vector listViewBelumBayar = PstViewBelumBayar.listAllBelumBayar(0,0, WeCategory, "",wrJthTempo);
        total =listViewBelumBayar.size();

        try {
            result = getDataViewBelumBayar(total, request,user ,WeCategory);
        } catch(Exception ex){
            System.out.println(ex);
        }
       
       return result;
    }
    public JSONObject getDataViewBelumBayar(int total, HttpServletRequest request,String user,String whereClause) throws JSONException{
        
        int totalAfterFilter = total;
        JSONObject result = new JSONObject();
        JSONArray array = new JSONArray();
        String approot = request.getParameter("approot");
        String jthBulan = FRMQueryString.requestString(request,"schJthBulan");
        String jthTahun = FRMQueryString.requestString(request,"schJthTahun");
        String typeSearch = FRMQueryString.requestString(request,"typeSearch");
        String order ="";
        
        //format decimal
      
        String pattern = "###,###.###";
        DecimalFormat rupiah = new DecimalFormat(pattern);

        if (this.colOrder>=0){
            order += ""+colName+" "+dir+"";
        }
      
        String wrJthTempo = typeSearch+","+jthBulan+","+jthTahun;
        Vector listViewBelumBayar = PstViewBelumBayar.listAllBelumBayar(start, amount,whereClause,order,wrJthTempo);
        String button= new String();
        
        for (int i =0 ; i<=listViewBelumBayar.size()-1;i++){
            HashMap<String,String> data = (HashMap) listViewBelumBayar.get(i);
            
            button ="";
            JSONArray ja = new JSONArray();
            
            ja.put(data.get("NPWPD"));
            String statusRek = "";
            if(data.get("TYPEPAJAK").equals(""+AppSetting.TYPE_REPORT_REKLAME) && data.get("STATUSREK").equals("3")){
                statusRek = " ( Turun ) ";
            }else if(data.get("TYPEPAJAK").equals(""+AppSetting.TYPE_REPORT_REKLAME)){
                statusRek = " ( "+data.get("JNSPERMOHONANREK")+" ) ";
            }
            
            ja.put(data.get("KODEESPTPD")+" "+statusRek+"");
            ja.put(data.get("TYPELAPORANNAMA"));
            ja.put(data.get("NAMABADAN"));
            
            ja.put(data.get("JENISUSAHA"));
            ja.put(data.get("JENISPAJAK"));
            
            ja.put(indoMonth[Integer.parseInt(data.get("MASAPAJAK"))-1]);
            ja.put(data.get("TAHUNPAJAK"));
            double jmlhPajak = Double.valueOf(data.get("JMLHSERVICES")) + Double.valueOf(data.get("JMLHPAJAK"));
            ja.put("Rp. "+rupiah.format(jmlhPajak));
            ja.put("Rp."+rupiah.format(Double.valueOf(""+data.get("DENDA"))));
            ja.put("Rp."+rupiah.format(Double.valueOf(""+data.get("HARUSBAYAR")))+"");
            
//            String kategori = (data.get("TYPELAPORAN").equals("") || data.get("TYPELAPORAN").equals(null) ? data.get("TYPELAPORAN") : "0");
            button += "<div class=\"dropdown print\" id='print' style=\"float: left\">\n" +
            "<button class=\"btn btn-success dropdown-toggle\" type=\"button\" id=\"menu1\" data-toggle=\"dropdown\" style=\"right:10px;font-size:10px\" data-kategori=\"404\" data-approot=\"/dTaxintegration\" data-lampiran=\"1\" role=\"presentation\">Print\n" +
            "</button>\n"
            + "<ul class=\"dropdown-menu \" role=\"menu\" aria-labelledby=\"menu1\" style=\"position: absolute;top:-10%;margin-left:-200%\">\n";  
                Vector getKetetapan = PstViewJenisKetetapan.listKetetapan(0, 0, PstViewJenisKetetapan.fieldNames[PstViewJenisKetetapan.FLD_JENIS_KETETAPAN_ID]+"="+data.get("TYPELAPORAN"), "");
                
                String massa = "";
                String tahun = "";
                String npwpd = "";
                String kodeEsptpd ="";
                String noSptpd = "";
                if (getKetetapan.size()>0) {
                    for (int k = 0; k <=getKetetapan.size()-1; k++) {
                        ViewJenisKetetapan enJenisKetetapan = (ViewJenisKetetapan) getKetetapan.get(k);
                        if(data.get("TYPEPAJAK").equals(""+AppSetting.TYPE_REPORT_REKLAME)){
                            String wrDataPrint = "`"+PstReklame_jbb.TBL_REKLAME_JBB+"`.`"+PstReklame_jbb.fieldNames[PstReklame_jbb.FLD_KODE_SKPD]+"` = "+data.get("KODEESPTPD")+" OR "
                                    + "`"+PstReklamedenda.TBL_REKLAMEDENDA+"`.`"+PstReklamedenda.fieldNames[PstReklamedenda.FLD_KODE_SKPD]+"` = "+data.get("KODEESPTPD")+" ";
                            Vector getDataPrint = PstESPTPD.listAllKetetapan(0, 0, wrDataPrint, "","");
                            if(getDataPrint.size()>0){
                                for (int a =0 ; a<=getDataPrint.size()-1;a++){
                                    HashMap<String,String> dataPrint = (HashMap) getDataPrint.get(a);
                                    massa = dataPrint.get("MASAPAJAK");
                                    tahun = dataPrint.get("TAHUNPAJAK");
                                    npwpd = dataPrint.get("NPWPD");
                                    kodeEsptpd = dataPrint.get("KODEESPTPD");
                                    noSptpd = dataPrint.get("NOSPTPD");
                                }
                            }else{
                                massa = data.get("MASAPAJAK");
                                tahun = data.get("TAHUNPAJAK");
                                npwpd = data.get("NPWPD");
                                kodeEsptpd = data.get("KODEESPTPD");
                                noSptpd = data.get("NOSPTPD");
                            }
                        }else{
                            massa = data.get("MASAPAJAK");
                            tahun = data.get("TAHUNPAJAK");
                            npwpd = data.get("NPWPD");
                            kodeEsptpd = data.get("KODEESPTPD");
                            noSptpd = data.get("NOSPTPD");
                        }
                        button +=  "" +
                         "        <li class=\"printLaporan\" "
                                + "data-masa-pajak='"+massa+"'"
                                + "data-tahun-pajak='"+tahun+"'"
                                + "data-npwpd='"+npwpd+"'"
                                + "data-idbadan='"+kodeEsptpd+"' "
                                + "data-kategori='"+data.get("TYPELAPORAN")+"' "
                                + "data-approot='/dTaxintegration'"
                                + "data-lampiran='1'"
                                + ">\n" +
                        "            <a role=\"menuitem\" tabindex=\"-1\" style=\"cursor:pointer\">\n" +
                        "                <i class=\"icon icon-print printLaporan\" data-oid='"+noSptpd+"'></i> Cetak "+enJenisKetetapan.getKetetapan()+"</a>\n" +
                        "        </li>\n";
                        if(data.get("TYPEPAJAK").equals(""+AppSetting.TYPE_REPORT_REKLAME)){
                            button +=  "" +
                            "        <li class = 'printPemberitahuan' "+
                            "        data-oid='"+kodeEsptpd+"' >"+
                            "            <a role=\"menuitem\" tabindex=\"-1\" style=\"cursor:pointer\">\n" +
                            "                <i class=\"icon icon-print\"></i> Pemberitahuan</a>\n" +
                            "        </li>\n" ;
                            button +=  "" +
                            "        <li class = 'printPemberitahuanEmail' "+
                            "        data-email='"+data.get("EMAIL")+"'"+
                            "        data-oid='"+kodeEsptpd+"' >"+
                            "            <a role=\"menuitem\" tabindex=\"-1\" style=\"cursor:pointer\">\n" +
                            "                <i class=\"icon icon-print\"></i>Pemberitahuan Email</a>\n" +
                            "        </li>\n" ;
                        }
                    }
                }else{
                    button +=  "" +
                    "        <li>"+
                    "            <a role=\"menuitem\" tabindex=\"-1\" style=\"cursor:pointer\">\n" +
                    "                <i class=\"icon icon-print\"></i>Id Ketetapan Tidak Sesuai</a>\n" +
                    "        </li>\n" ;
                }
            button += "</ul></div>" ;
            button += "<button type='button' class='btn btn-warning btneditpelaporan' value='"+data.get("KODEESPTPD")+ "' style=\"right:10px;font-size:10px;margin-left:5px;\" ><i class='fa fa-pencil'></i> Edit</button>";
            button += "<button data-jenis='"+data.get("TYPEPAJAK")+"' type='button' class='btn btn-danger btnHapusLaporan' value='"+data.get("KODEESPTPD")+ "' style='right:10px;font-size:10px;margin-left:5px;' ><i class='fa fa-trash'>Hapus</i></button>";
            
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
    
    //list table belum bayar
    public JSONObject listBelumBayarAbt (HttpServletRequest request, HttpServletResponse response,String user){
        String tglawal = FRMQueryString.requestString(request,"schDateFrom");
        String tglakhir = FRMQueryString.requestString(request,"schDateTo");
        String jenisPajak = FRMQueryString.requestString(request,"schJenisPajak");
        String jenisDokumen = FRMQueryString.requestString(request,"schDocType");
        String abtJenis = FRMQueryString.requestString(request,"schAbtJenis");
        String statusRek = FRMQueryString.requestString(request,"schStatusRek");
        String jenisUsaha = FRMQueryString.requestString(request,"schJenisUsaha");
        String blnBulan = FRMQueryString.requestString(request,"schBulanBln");
        String blnTahun = FRMQueryString.requestString(request,"schTahunBln");
        String tahun = FRMQueryString.requestString(request,"schTahun");
        String jthBulan = FRMQueryString.requestString(request,"schJthBulan");
        String jthTahun = FRMQueryString.requestString(request,"schJthTahun");
        
        String typeSearch = FRMQueryString.requestString(request,"typeSearch");
        
        JSONObject result = new JSONObject();
        String[] cols = {""+PstESPTPD.fieldNames[PstESPTPD.FLD_NPWPD]+"", 
                        ""+PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_ID_ESPTPD]+"",
                        ""+PstViewJenisKetetapan.fieldNames[PstViewJenisKetetapan.FLD_JENIS_KETETAPAN]+"",
                        ""+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NAMA_BADAN]+"",
                        ""+PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_NAMA]+"", 
                        ""+PstJenisPajak.fieldNames[PstJenisPajak.FLD_KODE]+"", 
                        ""+PstESPTPD.fieldNames[PstESPTPD.FLD_MASA_PAJAK]+"",
                        ""+PstESPTPD.fieldNames[PstESPTPD.FLD_TAHUN_PAJAK]+"",
                        ""+PstESPTPD.fieldNames[PstESPTPD.FLD_JUMLAH_PAJAK]+"",
                        ""+PstESPTPD.fieldNames[PstESPTPD.FLD_DENDA]+"",
                        ""+PstESPTPD.fieldNames[PstESPTPD.FLD_HARUS_DIBAYAR]+"",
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
        String colName = cols[col];
        this.amount = amount;
        this.searchTerm = request.getParameter("sSearch");
        this.colName = colName;
        this.dir = dir;
        this.start = start;
        this.colOrder = col;
        
        //get kd tagihan sdh bayar
        String kdSdhBayar = gOidSdhBayar(""+AppSetting.TYPE_REPORT_ABT, tglawal, tglakhir, tahun, typeSearch, jthBulan, jthTahun);
        
        String whereClause = "";
        
        if (this.searchTerm == null){
            if(!tglawal.equals("0") && !tglakhir.equals("0") && typeSearch.equals("1")){
                whereClause += " "+PstESPTPD.TBL_ESPTPD+".`TGL_INPUT` BETWEEN '"+tglawal+"' AND '"+tglakhir+" 23:59:59' \n"; 
            }                 
        }else{
            whereClause += "";
            whereClause +=" ("+PstViewBelumBayar.TBL_VIEW_E_SPTPD+"."+PstViewBelumBayar.fieldNames[PstViewBelumBayar.FLD_NPWPD]+" like '%"+this.searchTerm+"%'\n"; 
            whereClause +=" or "+PstViewBelumBayar.TBL_VIEW_E_SPTPD+"."+PstViewBelumBayar.fieldNames[PstViewBelumBayar.FLD_KODE_ID_ESPTPD]+" like '%"+this.searchTerm+"%'\n";
            whereClause +=" or "+PstJenisKetetapan.TBL_JENIS_KETETAPAN+"."+PstJenisKetetapan.fieldNames[PstJenisKetetapan.FLD_JENIS_KETETAPAN_NAME]+" like '%"+this.searchTerm+"%'\n"; 
            whereClause +=" or "+PstNamaBadan.TBL_NAMABADAN+"."+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NAMA_BADAN]+" like '%"+this.searchTerm+"%'\n"; 
            whereClause +=" or "+PstJenisPajak.TBL_JENIS_PAJAK+"."+PstJenisPajak.fieldNames[PstJenisPajak.FLD_NAMA]+" like '%"+this.searchTerm+"%'\n"; 
            whereClause +=" or "+PstViewBelumBayar.TBL_VIEW_E_SPTPD+"."+PstViewBelumBayar.fieldNames[PstViewBelumBayar.FLD_MASA_PAJAK]+" like '%"+this.searchTerm+"%'\n"; 
            whereClause +=" or "+PstViewBelumBayar.TBL_VIEW_E_SPTPD+"."+PstViewBelumBayar.fieldNames[PstViewBelumBayar.FLD_TAHUN_PAJAK]+" like '%"+this.searchTerm+"%'\n"; 
            whereClause +=" or "+PstViewBelumBayar.TBL_VIEW_E_SPTPD+"."+PstViewBelumBayar.fieldNames[PstViewBelumBayar.FLD_JUMLAH_PAJAK]+" like '%"+this.searchTerm+"%'\n"; 
            whereClause +=" or "+PstViewBelumBayar.TBL_VIEW_E_SPTPD+"."+PstViewBelumBayar.fieldNames[PstViewBelumBayar.FLD_DENDA]+" like '%"+this.searchTerm+"%'\n";
            whereClause += ")";
            if(!tglawal.equals("0") && !tglakhir.equals("0") && typeSearch.equals("1")){
                whereClause += " And "+PstESPTPD.TBL_ESPTPD+".`TGL_INPUT` BETWEEN '"+tglawal+"' AND '"+tglakhir+" 23:59:59' \n"; 
            }
        }
        
        whereClause += " AND view_e_sptpd.`KODE_ID_ESPTPD` NOT IN \n" +
        "("+kdSdhBayar+")\n";
        
        String WeCategory = " "+whereClause;
        WeCategory +=" And "+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_PAJAK]+"="+AppSetting.TYPE_REPORT_ABT+"\n";
//        if(jenisPajak != ""){
//           WeCategory +=" And "+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_PAJAK]+"="+jenisPajak;
//        }
        if(jenisDokumen != ""){
            WeCategory +=" And "+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_LAPORAN]+"="+jenisDokumen+"\n";
        }if(abtJenis != "") {
           WeCategory += " And "+PstNamaBadan.TBL_NAMABADAN+"."+PstNamaBadan.fieldNames[PstNamaBadan.FLD_ABT_JENIS_ID]+"="+abtJenis+"\n";
        }if(statusRek != "" && statusRek.equals("3") && jenisPajak.equals(""+AppSetting.TYPE_REPORT_REKLAME)) {
           WeCategory += " AND "+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_STATUS]+"="+statusRek+"\n";
        }else if(statusRek != "" && jenisPajak.equals(""+AppSetting.TYPE_REPORT_REKLAME)){
            WeCategory += " And "+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_JENIS_PERMOHONAN]+"="+statusRek+"\n";
             WeCategory += " AND "+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_STATUS]+"!=3\n";
        }if(jenisUsaha != ""){
            WeCategory += " And "+PstNamaBadan.TBL_NAMABADAN+"."+PstNamaBadan.fieldNames[PstNamaBadan.FLD_KODE_JENIS_USAHA]+"="+jenisUsaha+"\n";
        }if(blnBulan != "" && blnTahun != "" && typeSearch.equals("2")){
            WeCategory += " And ("+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_MASA_PAJAK]+"='"+blnBulan+"'\n";
            WeCategory += " And "+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_TAHUN_PAJAK]+"='"+blnTahun+"')\n";
        }if(tahun != "" && typeSearch.equals("3")){
            WeCategory += " And "+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_TAHUN_PAJAK]+"="+tahun+"\n";
        }
        //WeCategory += " And "+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_HARUS_DIBAYAR]+" != 0\n";
        String wrJthTempo = typeSearch+","+jthBulan+","+jthTahun;
        int total = -1;
        Vector listViewBelumBayar = PstViewBelumBayar.listAllBelumBayar(0,0, WeCategory, "",wrJthTempo);
        total =listViewBelumBayar.size();

        try {
            result = getBelumBayarAbt(total, request,user ,WeCategory);
        } catch(Exception ex){
            System.out.println(ex);
        }
       
       return result;
    }
    public JSONObject getBelumBayarAbt(int total, HttpServletRequest request,String user,String whereClause) throws JSONException{
        
        int totalAfterFilter = total;
        JSONObject result = new JSONObject();
        JSONArray array = new JSONArray();
        String approot = request.getParameter("approot");
        String jthBulan = FRMQueryString.requestString(request,"schJthBulan");
        String jthTahun = FRMQueryString.requestString(request,"schJthTahun");
        String typeSearch = FRMQueryString.requestString(request,"typeSearch");
        String order ="";
        
        //format decimal
      
        String pattern = "###,###.###";
        DecimalFormat rupiah = new DecimalFormat(pattern);

        if (this.colOrder>=0){
            order += ""+colName+" "+dir+"";
        }
        
        String btnStlye = "style=\"width: 90%;margin: 0 0 5px 6px;\"";
        
        String wrJthTempo = typeSearch+","+jthBulan+","+jthTahun;
        Vector listViewBelumBayar = PstViewBelumBayar.listAllBelumBayar(start, amount,whereClause,order,wrJthTempo);
        String button= new String();
        
        for (int i =0 ; i<=listViewBelumBayar.size()-1;i++){
            HashMap<String,String> data = (HashMap) listViewBelumBayar.get(i);
            
            button ="";
            JSONArray ja = new JSONArray();
            
            ja.put(data.get("NPWPD"));
            String statusRek = "";
            if(data.get("TYPEPAJAK").equals(""+AppSetting.TYPE_REPORT_REKLAME) && data.get("STATUSREK").equals("3")){
                statusRek = " ( Turun ) ";
            }else if(data.get("TYPEPAJAK").equals(""+AppSetting.TYPE_REPORT_REKLAME)){
                statusRek = " ( "+data.get("JNSPERMOHONANREK")+" ) ";
            }
            
            ja.put(data.get("KODEESPTPD")+" "+statusRek+"");
            ja.put(data.get("TYPELAPORANNAMA"));
            ja.put(data.get("NAMABADAN"));
            
            ja.put(data.get("JENISUSAHA"));
            ja.put(data.get("JENISPAJAK"));
            
            ja.put(indoMonth[Integer.parseInt(data.get("MASAPAJAK"))-1]);
            ja.put(data.get("TAHUNPAJAK"));
            double jmlhPajak = Double.valueOf(data.get("JMLHSERVICES")) + Double.valueOf(data.get("JMLHPAJAK"));
            ja.put("Rp. "+rupiah.format(jmlhPajak));
            ja.put("Rp."+rupiah.format(Double.valueOf(""+data.get("DENDA"))));
            ja.put("Rp."+rupiah.format(Double.valueOf(""+data.get("HARUSBAYAR")))+"");
            
//            String kategori = (data.get("TYPELAPORAN").equals("") || data.get("TYPELAPORAN").equals(null) ? data.get("TYPELAPORAN") : "0");
            button += "<div class=\"dropdown print\" id='print' style=\"float: left\">\n" +
            "<button class=\"btn btn-success btn-sm dropdown-toggle\" type=\"button\" id=\"menu1\" data-toggle=\"dropdown\" style=\"right:10px;\" data-kategori=\"404\" data-approot=\"/dTaxintegration\" data-lampiran=\"1\" role=\"presentation\">Print\n" +
            "</button>\n"
            + "<ul class=\"dropdown-menu \" role=\"menu\" aria-labelledby=\"menu1\" style='position: absolute;margin-left:-288%;margin-top: -50%;'>\n";  
                Vector getKetetapan = PstViewJenisKetetapan.listKetetapan(0, 0, PstViewJenisKetetapan.fieldNames[PstViewJenisKetetapan.FLD_JENIS_KETETAPAN_ID]+"="+data.get("TYPELAPORAN"), "");
                
                String massa = "";
                String tahun = "";
                String npwpd = "";
                String kodeEsptpd ="";
                String noSptpd = "";
                if (getKetetapan.size()>0) {
                    for (int k = 0; k <=getKetetapan.size()-1; k++) {
                        ViewJenisKetetapan enJenisKetetapan = (ViewJenisKetetapan) getKetetapan.get(k);
                        if(data.get("TYPEPAJAK").equals(""+AppSetting.TYPE_REPORT_REKLAME)){
                            String wrDataPrint = "`"+PstReklame_jbb.TBL_REKLAME_JBB+"`.`"+PstReklame_jbb.fieldNames[PstReklame_jbb.FLD_KODE_SKPD]+"` = "+data.get("KODEESPTPD")+" OR "
                                    + "`"+PstReklamedenda.TBL_REKLAMEDENDA+"`.`"+PstReklamedenda.fieldNames[PstReklamedenda.FLD_KODE_SKPD]+"` = "+data.get("KODEESPTPD")+" ";
                            Vector getDataPrint = PstESPTPD.listAllKetetapan(0, 0, wrDataPrint, "","");
                            if(getDataPrint.size()>0){
                                for (int a =0 ; a<=getDataPrint.size()-1;a++){
                                    HashMap<String,String> dataPrint = (HashMap) getDataPrint.get(a);
                                    massa = dataPrint.get("MASAPAJAK");
                                    tahun = dataPrint.get("TAHUNPAJAK");
                                    npwpd = dataPrint.get("NPWPD");
                                    kodeEsptpd = dataPrint.get("KODEESPTPD");
                                    noSptpd = dataPrint.get("NOSPTPD");
                                }
                            }else{
                                massa = data.get("MASAPAJAK");
                                tahun = data.get("TAHUNPAJAK");
                                npwpd = data.get("NPWPD");
                                kodeEsptpd = data.get("KODEESPTPD");
                                noSptpd = data.get("NOSPTPD");
                            }
                        }else{
                            massa = data.get("MASAPAJAK");
                            tahun = data.get("TAHUNPAJAK");
                            npwpd = data.get("NPWPD");
                            kodeEsptpd = data.get("KODEESPTPD");
                            noSptpd = data.get("NOSPTPD");
                        }
                        button +=  "" +
                         "        <li class=\"printLaporan\" "
                                + "data-masa-pajak='"+massa+"'"
                                + "data-tahun-pajak='"+tahun+"'"
                                + "data-npwpd='"+npwpd+"'"
                                + "data-idbadan='"+kodeEsptpd+"' "
                                + "data-kategori='"+data.get("TYPELAPORAN")+"' "
                                + "data-approot='/dTaxintegration'"
                                + "data-lampiran='1'"
                                + ">\n" +
                        "            <a role=\"menuitem\" tabindex=\"-1\" style='cursor:pointer;border:none;width:100%' class='btn btn-outline-success btn-sm' >\n" +
                        "                <i class=\"icon icon-print printLaporan\" data-oid='"+noSptpd+"'></i> Cetak "+enJenisKetetapan.getKetetapan()+"</a>\n" +
                        "        </li>\n";
                        if(data.get("TYPEPAJAK").equals(""+AppSetting.TYPE_REPORT_REKLAME)){
                            button +=  "" +
                            "        <li class = 'printPemberitahuan' "+
                            "        data-oid='"+kodeEsptpd+"' >"+
                            "            <a role=\"menuitem\" tabindex=\"-1\" style=\"cursor:pointer\">\n" +
                            "                <i class=\"icon icon-print\"></i> Pemberitahuan</a>\n" +
                            "        </li>\n" ;
                            button +=  "" +
                            "        <li class = 'printPemberitahuanEmail' "+
                            "        data-email='"+data.get("EMAIL")+"'"+
                            "        data-oid='"+kodeEsptpd+"' >"+
                            "            <a role=\"menuitem\" tabindex=\"-1\" style=\"cursor:pointer\">\n" +
                            "                <i class=\"icon icon-print\"></i>Pemberitahuan Email</a>\n" +
                            "        </li>\n" ;
                        }
                    }
                }else{
                    button +=  "" +
                    "        <li>"+
                    "            <a role=\"menuitem\" tabindex=\"-1\" style=\"cursor:pointer\">\n" +
                    "                <i class=\"icon icon-print\"></i>Id Ketetapan Tidak Sesuai</a>\n" +
                    "        </li>\n" ;
                }
            button += "</ul></div>" ;
            
            button += 
                    "<div class=\"dropdown\" style=\"float: left;margin-left: 2px;\">\n" +
                        "<button class=\"btn btn-primary btn-sm dropdown-toggle\" type=\"button\" id=\"menu1\" data-toggle=\"dropdown\" data-masa-pajak=\"\" data-tahun-pajak=\"\" data-npwpd=\"\" data-idbadan=\"\" data-kategori=\"404\" data-approot=\"/dTaxintegration\" data-lampiran=\"1\" role=\"presentation\">\n" +
                            "Action"+
                        "</button>\n"+
                        "<ul class=\"dropdown-menu \" role=\"menu\" aria-labelledby=\"menu1\" style=\"position: absolute;margin-top: -50%;margin-left: -288%;\">\n";
            
            button +=       "<li>"+
                                "<button "+btnStlye+" type='button' class='btn btn-warning btn-sm btneditpelaporan' value='"+data.get("KODEESPTPD")+ "' style='margin-left:10px;' >Edit</button>"+
                            "</li>\n" ;
            
            button +=       "<li>"+
                                "<button "+btnStlye+" data-jenis='"+data.get("TYPEPAJAK")+"' type='button' class='btn btn-danger btn-sm btnHapusLaporan' value='"+data.get("KODEESPTPD")+ "' style='margin-left:10px;' >Hapus</button>"+
                            "</li>\n" ;
            
            button +=   "</ul>"+
                    "</div>" ;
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
    
    //list table belum bayar
    public JSONObject listBelumBayarParkir(HttpServletRequest request, HttpServletResponse response,String user){
        String tglawal = FRMQueryString.requestString(request,"schDateFrom");
        String tglakhir = FRMQueryString.requestString(request,"schDateTo");
        String jenisPajak = FRMQueryString.requestString(request,"schJenisPajak");
        String jenisDokumen = FRMQueryString.requestString(request,"schDocType");
        String abtJenis = FRMQueryString.requestString(request,"schAbtJenis");
        String statusRek = FRMQueryString.requestString(request,"schStatusRek");
        String jenisUsaha = FRMQueryString.requestString(request,"schJenisUsaha");
        String blnBulan = FRMQueryString.requestString(request,"schBulanBln");
        String blnTahun = FRMQueryString.requestString(request,"schTahunBln");
        String tahun = FRMQueryString.requestString(request,"schTahun");
        String jthBulan = FRMQueryString.requestString(request,"schJthBulan");
        String jthTahun = FRMQueryString.requestString(request,"schJthTahun");
        
        String typeSearch = FRMQueryString.requestString(request,"typeSearch");
        
        JSONObject result = new JSONObject();
        String[] cols = {""+PstESPTPD.fieldNames[PstESPTPD.FLD_NPWPD]+"", 
                        ""+PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_ID_ESPTPD]+"",
                        ""+PstViewJenisKetetapan.fieldNames[PstViewJenisKetetapan.FLD_JENIS_KETETAPAN]+"",
                        ""+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NAMA_BADAN]+"",
                        ""+PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_NAMA]+"", 
                        ""+PstJenisPajak.fieldNames[PstJenisPajak.FLD_KODE]+"", 
                        ""+PstESPTPD.fieldNames[PstESPTPD.FLD_MASA_PAJAK]+"",
                        ""+PstESPTPD.fieldNames[PstESPTPD.FLD_TAHUN_PAJAK]+"",
                        ""+PstESPTPD.fieldNames[PstESPTPD.FLD_JUMLAH_PAJAK]+"",
                        ""+PstESPTPD.fieldNames[PstESPTPD.FLD_DENDA]+"",
                        ""+PstESPTPD.fieldNames[PstESPTPD.FLD_HARUS_DIBAYAR]+"",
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
        String colName = cols[col];
        this.amount = amount;
        this.searchTerm = request.getParameter("sSearch");
        this.colName = colName;
        this.dir = dir;
        this.start = start;
        this.colOrder = col;
        
        //get kd tagihan sdh bayar
        String kdSdhBayar = gOidSdhBayar(""+AppSetting.TYPE_REPORT_PARKIR, tglawal, tglakhir, tahun, typeSearch, jthBulan, jthTahun);
        
        String whereClause = "";
        
        if (this.searchTerm == null){
            if(!tglawal.equals("0") && !tglakhir.equals("0") && typeSearch.equals("1")){
                whereClause += " "+PstESPTPD.TBL_ESPTPD+".`TGL_INPUT` BETWEEN '"+tglawal+"' AND '"+tglakhir+" 23:59:59' "; 
            }                 
        }else{
            whereClause += "";
            whereClause +=" ("+PstViewBelumBayar.TBL_VIEW_E_SPTPD+"."+PstViewBelumBayar.fieldNames[PstViewBelumBayar.FLD_NPWPD]+" like '%"+this.searchTerm+"%'";
            //whereClause +=" or "+PstViewBelumBayar.TBL_VIEW_SIMPAN_E_SPTPD+"."+PstViewBelumBayar.fieldNames[PstViewBelumBayar.FLD_nama]+" like '%"+this.searchTerm+"%'";
            whereClause +=" or "+PstNamaBadan.TBL_NAMABADAN+"."+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NAMA_BADAN]+" like '%"+this.searchTerm+"%'";
            whereClause +=" or "+PstViewBelumBayar.TBL_VIEW_E_SPTPD+"."+PstViewBelumBayar.fieldNames[PstViewBelumBayar.FLD_MASA_PAJAK]+" like '%"+this.searchTerm+"%'";
            whereClause +=" or "+PstViewBelumBayar.TBL_VIEW_E_SPTPD+"."+PstViewBelumBayar.fieldNames[PstViewBelumBayar.FLD_TAHUN_PAJAK]+" like '%"+this.searchTerm+"%'";
            whereClause +=" or "+PstViewBelumBayar.TBL_VIEW_E_SPTPD+"."+PstViewBelumBayar.fieldNames[PstViewBelumBayar.FLD_JUMLAH_PAJAK]+" like '%"+this.searchTerm+"%'";
            whereClause +=" or "+PstViewBelumBayar.TBL_VIEW_E_SPTPD+"."+PstViewBelumBayar.fieldNames[PstViewBelumBayar.FLD_KODE_ID_ESPTPD]+" like '%"+this.searchTerm+"%'";
            whereClause += ")";
            if(!tglawal.equals("0") && !tglakhir.equals("0") && typeSearch.equals("1")){
                whereClause += " And "+PstESPTPD.TBL_ESPTPD+".`TGL_INPUT` BETWEEN '"+tglawal+"' AND '"+tglakhir+" 23:59:59' "; 
            }
        }
        
        whereClause += " AND view_e_sptpd.`KODE_ID_ESPTPD` NOT IN \n" +
        "("+kdSdhBayar+")\n";
        
        String WeCategory = " "+whereClause;
        WeCategory +=" And "+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_PAJAK]+"="+AppSetting.TYPE_REPORT_PARKIR;
//        if(jenisPajak != ""){
//           WeCategory +=" And "+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_PAJAK]+"="+jenisPajak;
//        }
        if(jenisDokumen != ""){
            WeCategory +=" And "+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_LAPORAN]+"="+jenisDokumen;
        }if(abtJenis != "") {
           WeCategory += " And "+PstNamaBadan.TBL_NAMABADAN+"."+PstNamaBadan.fieldNames[PstNamaBadan.FLD_ABT_JENIS_ID]+"="+abtJenis;
        }if(statusRek != "" && statusRek.equals("3") && jenisPajak.equals(""+AppSetting.TYPE_REPORT_REKLAME)) {
           WeCategory += " AND "+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_STATUS]+"="+statusRek+"";
        }else if(statusRek != "" && jenisPajak.equals(""+AppSetting.TYPE_REPORT_REKLAME)){
            WeCategory += " And "+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_JENIS_PERMOHONAN]+"="+statusRek+"";
             WeCategory += " AND "+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_STATUS]+"!=3";
        }if(jenisUsaha != ""){
            WeCategory += " And "+PstNamaBadan.TBL_NAMABADAN+"."+PstNamaBadan.fieldNames[PstNamaBadan.FLD_KODE_JENIS_USAHA]+"="+jenisUsaha;
        }if(blnBulan != "" && blnTahun != "" && typeSearch.equals("2")){
            WeCategory += " And ("+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_MASA_PAJAK]+"='"+blnBulan+"'";
            WeCategory += " And "+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_TAHUN_PAJAK]+"='"+blnTahun+"')";
        }if(tahun != "" && typeSearch.equals("3")){
            WeCategory += " And "+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_TAHUN_PAJAK]+"="+tahun;
        }
        //WeCategory += " And "+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_HARUS_DIBAYAR]+" != 0";
        String wrJthTempo = typeSearch+","+jthBulan+","+jthTahun;
        int total = -1;
        Vector listViewBelumBayar = PstViewBelumBayar.listAllBelumBayar(0,0, WeCategory, "",wrJthTempo);
        total =listViewBelumBayar.size();

        try {
            result = getBelumBayarParkir(total, request,user ,WeCategory);
        } catch(Exception ex){
            System.out.println(ex);
        }
       
       return result;
    }
    public JSONObject getBelumBayarParkir(int total, HttpServletRequest request,String user,String whereClause) throws JSONException{
        
        int totalAfterFilter = total;
        JSONObject result = new JSONObject();
        JSONArray array = new JSONArray();
        String approot = request.getParameter("approot");
        String jthBulan = FRMQueryString.requestString(request,"schJthBulan");
        String jthTahun = FRMQueryString.requestString(request,"schJthTahun");
        String typeSearch = FRMQueryString.requestString(request,"typeSearch");
        String order ="";
        
        //format decimal
      
        String pattern = "###,###.###";
        DecimalFormat rupiah = new DecimalFormat(pattern);

        if (this.colOrder>=0){
            order += ""+colName+" "+dir+"";
        }
        
        String btnStlye = "style=\"width: 90%;margin: 0 0 5px 6px;\"";
      
        String wrJthTempo = typeSearch+","+jthBulan+","+jthTahun;
        Vector listViewBelumBayar = PstViewBelumBayar.listAllBelumBayar(start, amount,whereClause,order,wrJthTempo);
        String button= new String();
        
        for (int i =0 ; i<=listViewBelumBayar.size()-1;i++){
            HashMap<String,String> data = (HashMap) listViewBelumBayar.get(i);
            
            button ="";
            JSONArray ja = new JSONArray();
            
            ja.put(data.get("NPWPD"));
            String statusRek = "";
            if(data.get("TYPEPAJAK").equals(""+AppSetting.TYPE_REPORT_REKLAME) && data.get("STATUSREK").equals("3")){
                statusRek = " ( Turun ) ";
            }else if(data.get("TYPEPAJAK").equals(""+AppSetting.TYPE_REPORT_REKLAME)){
                statusRek = " ( "+data.get("JNSPERMOHONANREK")+" ) ";
            }
            
            ja.put(data.get("KODEESPTPD")+" "+statusRek+"");
            ja.put(data.get("TYPELAPORANNAMA"));
            ja.put(data.get("NAMABADAN"));
            
            ja.put(data.get("JENISUSAHA"));
            ja.put(data.get("JENISPAJAK"));
            
            ja.put(indoMonth[Integer.parseInt(data.get("MASAPAJAK"))-1]);
            ja.put(data.get("TAHUNPAJAK"));
            double jmlhPajak = Double.valueOf(data.get("JMLHSERVICES")) + Double.valueOf(data.get("JMLHPAJAK"));
            ja.put("Rp. "+rupiah.format(jmlhPajak));
            ja.put("Rp."+rupiah.format(Double.valueOf(""+data.get("DENDA"))));
            ja.put("Rp."+rupiah.format(Double.valueOf(""+data.get("HARUSBAYAR")))+"");
            
//            String kategori = (data.get("TYPELAPORAN").equals("") || data.get("TYPELAPORAN").equals(null) ? data.get("TYPELAPORAN") : "0");
            button += "<div class=\"dropdown print\" id='print' style=\"float: left\">\n" +
            "<button class=\"btn btn-success btn-sm dropdown-toggle\" type=\"button\" id=\"menu1\" data-toggle=\"dropdown\" style=\"right:10px;\" data-kategori=\"404\" data-approot=\"/dTaxintegration\" data-lampiran=\"1\" role=\"presentation\">Print\n" +
            "</button>\n"
            + "<ul class=\"dropdown-menu \" role=\"menu\" aria-labelledby=\"menu1\" style='position: absolute;margin-left:-288%;margin-top: -50%;'>\n";  
                Vector getKetetapan = PstViewJenisKetetapan.listKetetapan(0, 0, PstViewJenisKetetapan.fieldNames[PstViewJenisKetetapan.FLD_JENIS_KETETAPAN_ID]+"="+data.get("TYPELAPORAN"), "");
                
                String massa = "";
                String tahun = "";
                String npwpd = "";
                String kodeEsptpd ="";
                String noSptpd = "";
                if (getKetetapan.size()>0) {
                    for (int k = 0; k <=getKetetapan.size()-1; k++) {
                        ViewJenisKetetapan enJenisKetetapan = (ViewJenisKetetapan) getKetetapan.get(k);
                        if(data.get("TYPEPAJAK").equals(""+AppSetting.TYPE_REPORT_REKLAME)){
                            String wrDataPrint = "`"+PstReklame_jbb.TBL_REKLAME_JBB+"`.`"+PstReklame_jbb.fieldNames[PstReklame_jbb.FLD_KODE_SKPD]+"` = "+data.get("KODEESPTPD")+" OR "
                                    + "`"+PstReklamedenda.TBL_REKLAMEDENDA+"`.`"+PstReklamedenda.fieldNames[PstReklamedenda.FLD_KODE_SKPD]+"` = "+data.get("KODEESPTPD")+" ";
                            Vector getDataPrint = PstESPTPD.listAllKetetapan(0, 0, wrDataPrint, "","");
                            if(getDataPrint.size()>0){
                                for (int a =0 ; a<=getDataPrint.size()-1;a++){
                                    HashMap<String,String> dataPrint = (HashMap) getDataPrint.get(a);
                                    massa = dataPrint.get("MASAPAJAK");
                                    tahun = dataPrint.get("TAHUNPAJAK");
                                    npwpd = dataPrint.get("NPWPD");
                                    kodeEsptpd = dataPrint.get("KODEESPTPD");
                                    noSptpd = dataPrint.get("NOSPTPD");
                                }
                            }else{
                                massa = data.get("MASAPAJAK");
                                tahun = data.get("TAHUNPAJAK");
                                npwpd = data.get("NPWPD");
                                kodeEsptpd = data.get("KODEESPTPD");
                                noSptpd = data.get("NOSPTPD");
                            }
                        }else{
                            massa = data.get("MASAPAJAK");
                            tahun = data.get("TAHUNPAJAK");
                            npwpd = data.get("NPWPD");
                            kodeEsptpd = data.get("KODEESPTPD");
                            noSptpd = data.get("NOSPTPD");
                        }
                        button +=  "" +
                         "        <li class=\"printLaporan\" "
                                + "data-masa-pajak='"+massa+"'"
                                + "data-tahun-pajak='"+tahun+"'"
                                + "data-npwpd='"+npwpd+"'"
                                + "data-idbadan='"+kodeEsptpd+"' "
                                + "data-kategori='"+data.get("TYPELAPORAN")+"' "
                                + "data-approot='/dTaxintegration'"
                                + "data-lampiran='1'"
                                + ">\n" +
                        "            <a role=\"menuitem\" tabindex=\"-1\" style='cursor:pointer;border:none;width:100%' class='btn btn-outline-success btn-sm' >\n" +
                        "                <i class=\"icon icon-print printLaporan\" data-oid='"+noSptpd+"'></i> Cetak "+enJenisKetetapan.getKetetapan()+"</a>\n" +
                        "        </li>\n";
                        if(data.get("TYPEPAJAK").equals(""+AppSetting.TYPE_REPORT_REKLAME)){
                            button +=  "" +
                            "        <li class = 'printPemberitahuan' "+
                            "        data-oid='"+kodeEsptpd+"' >"+
                            "            <a role=\"menuitem\" tabindex=\"-1\" style=\"cursor:pointer\">\n" +
                            "                <i class=\"icon icon-print\"></i> Pemberitahuan</a>\n" +
                            "        </li>\n" ;
                            button +=  "" +
                            "        <li class = 'printPemberitahuanEmail' "+
                            "        data-email='"+data.get("EMAIL")+"'"+
                            "        data-oid='"+kodeEsptpd+"' >"+
                            "            <a role=\"menuitem\" tabindex=\"-1\" style=\"cursor:pointer\">\n" +
                            "                <i class=\"icon icon-print\"></i>Pemberitahuan Email</a>\n" +
                            "        </li>\n" ;
                        }
                    }
                }else{
                    button +=  "" +
                    "        <li>"+
                    "            <a role=\"menuitem\" tabindex=\"-1\" style=\"cursor:pointer\">\n" +
                    "                <i class=\"icon icon-print\"></i>Id Ketetapan Tidak Sesuai</a>\n" +
                    "        </li>\n" ;
                }
            button += "</ul></div>" ;
            
            button += 
                    "<div class=\"dropdown\" style=\"float: left;margin-left: 2px;\">\n" +
                        "<button class=\"btn btn-primary btn-sm dropdown-toggle\" type=\"button\" id=\"menu1\" data-toggle=\"dropdown\" data-masa-pajak=\"\" data-tahun-pajak=\"\" data-npwpd=\"\" data-idbadan=\"\" data-kategori=\"404\" data-approot=\"/dTaxintegration\" data-lampiran=\"1\" role=\"presentation\">\n" +
                            "Action"+
                        "</button>\n"+
                        "<ul class=\"dropdown-menu \" role=\"menu\" aria-labelledby=\"menu1\" style=\"position: absolute;margin-top: -50%;margin-left: -288%;\">\n";
            
            button +=       "<li>"+
                                "<button "+btnStlye+" type='button' class='btn btn-warning btn-sm btneditpelaporan' value='"+data.get("KODEESPTPD")+ "' style='margin-left:10px;' >Edit</button>"+
                            "</li>\n" ;
            
            button +=       "<li>"+
                                "<button "+btnStlye+" data-jenis='"+data.get("TYPEPAJAK")+"' type='button' class='btn btn-danger btn-sm btnHapusLaporan' value='"+data.get("KODEESPTPD")+ "' style='margin-left:10px;' >Hapus</button>"+
                            "</li>\n" ;
            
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
    
    //list table belum bayar
    public JSONObject listBelumBayarJalan(HttpServletRequest request, HttpServletResponse response,String user){
        String tglawal = FRMQueryString.requestString(request,"schDateFrom");
        String tglakhir = FRMQueryString.requestString(request,"schDateTo");
        String jenisPajak = FRMQueryString.requestString(request,"schJenisPajak");
        String jenisDokumen = FRMQueryString.requestString(request,"schDocType");
        String abtJenis = FRMQueryString.requestString(request,"schAbtJenis");
        String statusRek = FRMQueryString.requestString(request,"schStatusRek");
        String jenisUsaha = FRMQueryString.requestString(request,"schJenisUsaha");
        String blnBulan = FRMQueryString.requestString(request,"schBulanBln");
        String blnTahun = FRMQueryString.requestString(request,"schTahunBln");
        String tahun = FRMQueryString.requestString(request,"schTahun");
        String jthBulan = FRMQueryString.requestString(request,"schJthBulan");
        String jthTahun = FRMQueryString.requestString(request,"schJthTahun");
        
        String typeSearch = FRMQueryString.requestString(request,"typeSearch");
        
        JSONObject result = new JSONObject();
        String[] cols = {""+PstESPTPD.fieldNames[PstESPTPD.FLD_NPWPD]+"", 
                        ""+PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_ID_ESPTPD]+"",
                        ""+PstViewJenisKetetapan.fieldNames[PstViewJenisKetetapan.FLD_JENIS_KETETAPAN]+"",
                        ""+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NAMA_BADAN]+"",
                        ""+PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_NAMA]+"", 
                        ""+PstJenisPajak.fieldNames[PstJenisPajak.FLD_KODE]+"", 
                        ""+PstESPTPD.fieldNames[PstESPTPD.FLD_MASA_PAJAK]+"",
                        ""+PstESPTPD.fieldNames[PstESPTPD.FLD_TAHUN_PAJAK]+"",
                        ""+PstESPTPD.fieldNames[PstESPTPD.FLD_JUMLAH_PAJAK]+"",
                        ""+PstESPTPD.fieldNames[PstESPTPD.FLD_DENDA]+"",
                        ""+PstESPTPD.fieldNames[PstESPTPD.FLD_HARUS_DIBAYAR]+"",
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
        String colName = cols[col];
        this.amount = amount;
        this.searchTerm = request.getParameter("sSearch");
        this.colName = colName;
        this.dir = dir;
        this.start = start;
        this.colOrder = col;
        
        //get kd tagihan sdh bayar
        String kdSdhBayar = gOidSdhBayar(""+AppSetting.TYPE_REPORT_PENERANGAN_JALAN, tglawal, tglakhir, tahun, typeSearch, jthBulan, jthTahun);
        
        String whereClause = "";
        
        if (this.searchTerm == null){
            if(!tglawal.equals("0") && !tglakhir.equals("0") && typeSearch.equals("1")){
                whereClause += " "+PstESPTPD.TBL_ESPTPD+".`TGL_INPUT` BETWEEN '"+tglawal+"' AND '"+tglakhir+" 23:59:59' "; 
            }                 
        }else{
            whereClause += "";
            whereClause +=" ("+PstViewBelumBayar.TBL_VIEW_E_SPTPD+"."+PstViewBelumBayar.fieldNames[PstViewBelumBayar.FLD_NPWPD]+" like '%"+this.searchTerm+"%'";
            //whereClause +=" or "+PstViewBelumBayar.TBL_VIEW_SIMPAN_E_SPTPD+"."+PstViewBelumBayar.fieldNames[PstViewBelumBayar.FLD_nama]+" like '%"+this.searchTerm+"%'";
            whereClause +=" or "+PstNamaBadan.TBL_NAMABADAN+"."+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NAMA_BADAN]+" like '%"+this.searchTerm+"%'";
            whereClause +=" or "+PstViewBelumBayar.TBL_VIEW_E_SPTPD+"."+PstViewBelumBayar.fieldNames[PstViewBelumBayar.FLD_MASA_PAJAK]+" like '%"+this.searchTerm+"%'";
            whereClause +=" or "+PstViewBelumBayar.TBL_VIEW_E_SPTPD+"."+PstViewBelumBayar.fieldNames[PstViewBelumBayar.FLD_TAHUN_PAJAK]+" like '%"+this.searchTerm+"%'";
            whereClause +=" or "+PstViewBelumBayar.TBL_VIEW_E_SPTPD+"."+PstViewBelumBayar.fieldNames[PstViewBelumBayar.FLD_JUMLAH_PAJAK]+" like '%"+this.searchTerm+"%'";
            whereClause +=" or "+PstViewBelumBayar.TBL_VIEW_E_SPTPD+"."+PstViewBelumBayar.fieldNames[PstViewBelumBayar.FLD_KODE_ID_ESPTPD]+" like '%"+this.searchTerm+"%'";
            whereClause += ")";
            if(!tglawal.equals("0") && !tglakhir.equals("0") && typeSearch.equals("1")){
                whereClause += " And "+PstESPTPD.TBL_ESPTPD+".`TGL_INPUT` BETWEEN '"+tglawal+"' AND '"+tglakhir+" 23:59:59' "; 
            }
        }
        
        whereClause += " AND view_e_sptpd.`KODE_ID_ESPTPD` NOT IN \n" +
        "("+kdSdhBayar+")\n";
        
        String WeCategory = " "+whereClause;
        WeCategory +=" And "+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_PAJAK]+"="+AppSetting.TYPE_REPORT_PENERANGAN_JALAN;
//        if(jenisPajak != ""){
//           WeCategory +=" And "+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_PAJAK]+"="+jenisPajak;
//        }
        if(jenisDokumen != ""){
            WeCategory +=" And "+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_LAPORAN]+"="+jenisDokumen;
        }if(abtJenis != "") {
           WeCategory += " And "+PstNamaBadan.TBL_NAMABADAN+"."+PstNamaBadan.fieldNames[PstNamaBadan.FLD_ABT_JENIS_ID]+"="+abtJenis;
        }if(statusRek != "" && statusRek.equals("3") && jenisPajak.equals(""+AppSetting.TYPE_REPORT_REKLAME)) {
           WeCategory += " AND "+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_STATUS]+"="+statusRek+"";
        }else if(statusRek != "" && jenisPajak.equals(""+AppSetting.TYPE_REPORT_REKLAME)){
            WeCategory += " And "+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_JENIS_PERMOHONAN]+"="+statusRek+"";
             WeCategory += " AND "+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_STATUS]+"!=3";
        }if(jenisUsaha != ""){
            WeCategory += " And "+PstNamaBadan.TBL_NAMABADAN+"."+PstNamaBadan.fieldNames[PstNamaBadan.FLD_KODE_JENIS_USAHA]+"="+jenisUsaha;
        }if(blnBulan != "" && blnTahun != "" && typeSearch.equals("2")){
            WeCategory += " And ("+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_MASA_PAJAK]+"='"+blnBulan+"'";
            WeCategory += " And "+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_TAHUN_PAJAK]+"='"+blnTahun+"')";
        }if(tahun != "" && typeSearch.equals("3")){
            WeCategory += " And "+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_TAHUN_PAJAK]+"="+tahun;
        }
        //WeCategory += " And "+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_HARUS_DIBAYAR]+" != 0";
        String wrJthTempo = typeSearch+","+jthBulan+","+jthTahun;
        int total = -1;
        Vector listViewBelumBayar = PstViewBelumBayar.listAllBelumBayar(0,0, WeCategory, "",wrJthTempo);
        total =listViewBelumBayar.size();

        try {
            result = getBelumBayarJalan(total, request,user ,WeCategory);
        } catch(Exception ex){
            System.out.println(ex);
        }
       
       return result;
    }
    public JSONObject getBelumBayarJalan(int total, HttpServletRequest request,String user,String whereClause) throws JSONException{
        
        int totalAfterFilter = total;
        JSONObject result = new JSONObject();
        JSONArray array = new JSONArray();
        String approot = request.getParameter("approot");
        String jthBulan = FRMQueryString.requestString(request,"schJthBulan");
        String jthTahun = FRMQueryString.requestString(request,"schJthTahun");
        String typeSearch = FRMQueryString.requestString(request,"typeSearch");
        String order ="";
        
        //format decimal
      
        String pattern = "###,###.###";
        DecimalFormat rupiah = new DecimalFormat(pattern);

        if (this.colOrder>=0){
            order += ""+colName+" "+dir+"";
        }
      
        String btnStlye = "style=\"width: 90%;margin: 0 0 5px 6px;\"";
        
        String wrJthTempo = typeSearch+","+jthBulan+","+jthTahun;
        Vector listViewBelumBayar = PstViewBelumBayar.listAllBelumBayar(start, amount,whereClause,order,wrJthTempo);
        String button= new String();
        
        for (int i =0 ; i<=listViewBelumBayar.size()-1;i++){
            HashMap<String,String> data = (HashMap) listViewBelumBayar.get(i);
            
            button ="";
            JSONArray ja = new JSONArray();
            
            ja.put(data.get("NPWPD"));
            String statusRek = "";
            if(data.get("TYPEPAJAK").equals(""+AppSetting.TYPE_REPORT_REKLAME) && data.get("STATUSREK").equals("3")){
                statusRek = " ( Turun ) ";
            }else if(data.get("TYPEPAJAK").equals(""+AppSetting.TYPE_REPORT_REKLAME)){
                statusRek = " ( "+data.get("JNSPERMOHONANREK")+" ) ";
            }
            
            ja.put(data.get("KODEESPTPD")+" "+statusRek+"");
            ja.put(data.get("TYPELAPORANNAMA"));
            ja.put(data.get("NAMABADAN"));
            
            ja.put(data.get("JENISUSAHA"));
            ja.put(data.get("JENISPAJAK"));
            
            ja.put(indoMonth[Integer.parseInt(data.get("MASAPAJAK"))-1]);
            ja.put(data.get("TAHUNPAJAK"));
            double jmlhPajak = Double.valueOf(data.get("JMLHSERVICES")) + Double.valueOf(data.get("JMLHPAJAK"));
            ja.put("Rp. "+rupiah.format(jmlhPajak));
            ja.put("Rp."+rupiah.format(Double.valueOf(""+data.get("DENDA"))));
            ja.put("Rp."+rupiah.format(Double.valueOf(""+data.get("HARUSBAYAR")))+"");
            
//            String kategori = (data.get("TYPELAPORAN").equals("") || data.get("TYPELAPORAN").equals(null) ? data.get("TYPELAPORAN") : "0");
            button += "<div class=\"dropdown print\" id='print' style=\"float: left\">\n" +
            "<button class=\"btn btn-success btn-sm dropdown-toggle\" type=\"button\" id=\"menu1\" data-toggle=\"dropdown\" style=\"right:10px;\" data-kategori=\"404\" data-approot=\"/dTaxintegration\" data-lampiran=\"1\" role=\"presentation\">Print\n" +
            "</button>\n"
            + "<ul class=\"dropdown-menu \" role=\"menu\" aria-labelledby=\"menu1\" style='position: absolute;margin-left:-288%;margin-top: -50%;'>\n";  
                Vector getKetetapan = PstViewJenisKetetapan.listKetetapan(0, 0, PstViewJenisKetetapan.fieldNames[PstViewJenisKetetapan.FLD_JENIS_KETETAPAN_ID]+"="+data.get("TYPELAPORAN"), "");
                
                String massa = "";
                String tahun = "";
                String npwpd = "";
                String kodeEsptpd ="";
                String noSptpd = "";
                if (getKetetapan.size()>0) {
                    for (int k = 0; k <=getKetetapan.size()-1; k++) {
                        ViewJenisKetetapan enJenisKetetapan = (ViewJenisKetetapan) getKetetapan.get(k);
                        if(data.get("TYPEPAJAK").equals(""+AppSetting.TYPE_REPORT_REKLAME)){
                            String wrDataPrint = "`"+PstReklame_jbb.TBL_REKLAME_JBB+"`.`"+PstReklame_jbb.fieldNames[PstReklame_jbb.FLD_KODE_SKPD]+"` = "+data.get("KODEESPTPD")+" OR "
                                    + "`"+PstReklamedenda.TBL_REKLAMEDENDA+"`.`"+PstReklamedenda.fieldNames[PstReklamedenda.FLD_KODE_SKPD]+"` = "+data.get("KODEESPTPD")+" ";
                            Vector getDataPrint = PstESPTPD.listAllKetetapan(0, 0, wrDataPrint, "","");
                            if(getDataPrint.size()>0){
                                for (int a =0 ; a<=getDataPrint.size()-1;a++){
                                    HashMap<String,String> dataPrint = (HashMap) getDataPrint.get(a);
                                    massa = dataPrint.get("MASAPAJAK");
                                    tahun = dataPrint.get("TAHUNPAJAK");
                                    npwpd = dataPrint.get("NPWPD");
                                    kodeEsptpd = dataPrint.get("KODEESPTPD");
                                    noSptpd = dataPrint.get("NOSPTPD");
                                }
                            }else{
                                massa = data.get("MASAPAJAK");
                                tahun = data.get("TAHUNPAJAK");
                                npwpd = data.get("NPWPD");
                                kodeEsptpd = data.get("KODEESPTPD");
                                noSptpd = data.get("NOSPTPD");
                            }
                        }else{
                            massa = data.get("MASAPAJAK");
                            tahun = data.get("TAHUNPAJAK");
                            npwpd = data.get("NPWPD");
                            kodeEsptpd = data.get("KODEESPTPD");
                            noSptpd = data.get("NOSPTPD");
                        }
                        button +=  "" +
                         "        <li class=\"printLaporan\" "
                                + "data-masa-pajak='"+massa+"'"
                                + "data-tahun-pajak='"+tahun+"'"
                                + "data-npwpd='"+npwpd+"'"
                                + "data-idbadan='"+kodeEsptpd+"' "
                                + "data-kategori='"+data.get("TYPELAPORAN")+"' "
                                + "data-approot='/dTaxintegration'"
                                + "data-lampiran='1'"
                                + ">\n" +
                        "            <a role=\"menuitem\" tabindex=\"-1\" style='cursor:pointer;border:none;width:100%' class='btn btn-outline-success btn-sm' >\n" +
                        "                <i class=\"icon icon-print printLaporan\" data-oid='"+noSptpd+"'></i> Cetak "+enJenisKetetapan.getKetetapan()+"</a>\n" +
                        "        </li>\n";
                        if(data.get("TYPEPAJAK").equals(""+AppSetting.TYPE_REPORT_REKLAME)){
                            button +=  "" +
                            "        <li class = 'printPemberitahuan' "+
                            "        data-oid='"+kodeEsptpd+"' >"+
                            "            <a role=\"menuitem\" tabindex=\"-1\" style=\"cursor:pointer\">\n" +
                            "                <i class=\"icon icon-print\"></i> Pemberitahuan</a>\n" +
                            "        </li>\n" ;
                            button +=  "" +
                            "        <li class = 'printPemberitahuanEmail' "+
                            "        data-email='"+data.get("EMAIL")+"'"+
                            "        data-oid='"+kodeEsptpd+"' >"+
                            "            <a role=\"menuitem\" tabindex=\"-1\" style=\"cursor:pointer\">\n" +
                            "                <i class=\"icon icon-print\"></i>Pemberitahuan Email</a>\n" +
                            "        </li>\n" ;
                        }
                    }
                }else{
                    button +=  "" +
                    "        <li>"+
                    "            <a role=\"menuitem\" tabindex=\"-1\" style=\"cursor:pointer\">\n" +
                    "                <i class=\"icon icon-print\"></i>Id Ketetapan Tidak Sesuai</a>\n" +
                    "        </li>\n" ;
                }
            button += "</ul></div>" ;
            
            button += 
                    "<div class=\"dropdown\" style=\"float: left;margin-left: 2px;\">\n" +
                        "<button class=\"btn btn-primary btn-sm dropdown-toggle\" type=\"button\" id=\"menu1\" data-toggle=\"dropdown\" data-masa-pajak=\"\" data-tahun-pajak=\"\" data-npwpd=\"\" data-idbadan=\"\" data-kategori=\"404\" data-approot=\"/dTaxintegration\" data-lampiran=\"1\" role=\"presentation\">\n" +
                            "Action"+
                        "</button>\n"+
                        "<ul class=\"dropdown-menu \" role=\"menu\" aria-labelledby=\"menu1\" style=\"position: absolute;margin-top: -50%;margin-left: -288%;\">\n";
            
            button +=       "<li>"+
                                "<button "+btnStlye+" data-jenis='"+data.get("TYPEPAJAK")+"' type='button' class='btn btn-danger btn-sm btnHapusLaporan' value='"+data.get("KODEESPTPD")+ "' style='margin-left:10px;' >Hapus</button>"+
                            "</li>\n" ;
            
            button +=       "<li>"+
                                "<button "+btnStlye+" type='button' class='btn btn-warning btn-sm btneditpelaporan' value='"+data.get("KODEESPTPD")+ "' style='margin-left:10px;' >Edit</button>"+
                            "</li>\n" ;
            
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
    
    //list table belum bayar
    public JSONObject listBelumBayarPhr(HttpServletRequest request, HttpServletResponse response,String user){
        String tglawal = FRMQueryString.requestString(request,"schDateFrom");
        String tglakhir = FRMQueryString.requestString(request,"schDateTo");
        String jenisPajak = FRMQueryString.requestString(request,"schJenisPajak");
        String jenisDokumen = FRMQueryString.requestString(request,"schDocType");
        String abtJenis = FRMQueryString.requestString(request,"schAbtJenis");
        String statusRek = FRMQueryString.requestString(request,"schStatusRek");
        String jenisUsaha = FRMQueryString.requestString(request,"schJenisUsaha");
        String blnBulan = FRMQueryString.requestString(request,"schBulanBln");
        String blnTahun = FRMQueryString.requestString(request,"schTahunBln");
        String tahun = FRMQueryString.requestString(request,"schTahun");
        String jthBulan = FRMQueryString.requestString(request,"schJthBulan");
        String jthTahun = FRMQueryString.requestString(request,"schJthTahun");
        
        String typeSearch = FRMQueryString.requestString(request,"typeSearch");
        String baseOn = FRMQueryString.requestString(request,"baseOn");
        String multisearch = FRMQueryString.requestString(request,"multisearch");
        
        JSONObject result = new JSONObject();
        String[] cols = {""+PstESPTPD.fieldNames[PstESPTPD.FLD_NPWPD]+"", 
                        ""+PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_ID_ESPTPD]+"",
                        ""+PstViewJenisKetetapan.fieldNames[PstViewJenisKetetapan.FLD_JENIS_KETETAPAN]+"",
                        ""+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NAMA_BADAN]+"",
                        ""+PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_NAMA]+"", 
                        ""+PstJenisPajak.fieldNames[PstJenisPajak.FLD_KODE]+"", 
                        ""+PstESPTPD.fieldNames[PstESPTPD.FLD_MASA_PAJAK]+"",
                        ""+PstESPTPD.fieldNames[PstESPTPD.FLD_TAHUN_PAJAK]+"",
                        ""+PstESPTPD.fieldNames[PstESPTPD.FLD_JUMLAH_PAJAK]+"",
                        ""+PstESPTPD.fieldNames[PstESPTPD.FLD_DENDA]+"",
                        ""+PstESPTPD.fieldNames[PstESPTPD.FLD_HARUS_DIBAYAR]+"",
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
        String colName = cols[col];
        this.amount = amount;
        this.searchTerm = multisearch;//request.getParameter("sSearch");
        this.colName = colName;
        this.dir = dir;
        this.start = start;
        this.colOrder = col;
        
        //get kd tagihan sdh bayar
        String kdSdhBayar = gOidSdhBayar(""+AppSetting.TYPE_REPORT_PHR, tglawal, tglakhir, tahun, typeSearch, jthBulan, jthTahun);
        
        String whereClause = " 1 = 1";
        
        String perHari = "";
        if(!tglawal.equals("0") && !tglakhir.equals("0") && typeSearch.equals("1")){
            if(baseOn.equals("0")){
                perHari += " AND "+PstESPTPD.TBL_ESPTPD+".`MASA_PAJAK` BETWEEN MONTH('"+tglawal+"') AND MONTH('"+tglakhir+"') \n"; 
                perHari += " AND "+PstESPTPD.TBL_ESPTPD+".`TAHUN_PAJAK` BETWEEN YEAR('"+tglawal+"') AND YEAR('"+tglakhir+"') "; 
            }else{
                perHari += " AND "+PstESPTPD.TBL_ESPTPD+".`TGL_INPUT` BETWEEN '"+tglawal+"' AND '"+tglakhir+" 23:59:59' ";
            }
        }
        
        if (this.searchTerm == null){
            whereClause += perHari;          
        }else{
            whereClause += "";
            whereClause +=" AND ("+PstViewBelumBayar.TBL_VIEW_E_SPTPD+"."+PstViewBelumBayar.fieldNames[PstViewBelumBayar.FLD_NPWPD]+" like '%"+this.searchTerm+"%'";
            //whereClause +=" or "+PstViewBelumBayar.TBL_VIEW_SIMPAN_E_SPTPD+"."+PstViewBelumBayar.fieldNames[PstViewBelumBayar.FLD_nama]+" like '%"+this.searchTerm+"%'";
            whereClause +=" or "+PstNamaBadan.TBL_NAMABADAN+"."+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NAMA_BADAN]+" like '%"+this.searchTerm+"%'";
            whereClause +=" or "+PstViewBelumBayar.TBL_VIEW_E_SPTPD+"."+PstViewBelumBayar.fieldNames[PstViewBelumBayar.FLD_MASA_PAJAK]+" like '%"+this.searchTerm+"%'";
            whereClause +=" or "+PstViewBelumBayar.TBL_VIEW_E_SPTPD+"."+PstViewBelumBayar.fieldNames[PstViewBelumBayar.FLD_TAHUN_PAJAK]+" like '%"+this.searchTerm+"%'";
            whereClause +=" or "+PstViewBelumBayar.TBL_VIEW_E_SPTPD+"."+PstViewBelumBayar.fieldNames[PstViewBelumBayar.FLD_JUMLAH_PAJAK]+" like '%"+this.searchTerm+"%'";
            whereClause +=" or "+PstViewBelumBayar.TBL_VIEW_E_SPTPD+"."+PstViewBelumBayar.fieldNames[PstViewBelumBayar.FLD_KODE_ID_ESPTPD]+" like '%"+this.searchTerm+"%'";
            whereClause += ")";
            whereClause += perHari; 
            
        }
        
        whereClause += " AND view_e_sptpd.`KODE_ID_ESPTPD` NOT IN \n" +
        "("+kdSdhBayar+")\n";
        
        String WeCategory = " "+whereClause;
        WeCategory +=" And "+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_PAJAK]+"="+AppSetting.TYPE_REPORT_PHR;
//        if(jenisPajak != ""){
//           WeCategory +=" And "+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_PAJAK]+"="+jenisPajak;
//        }
        if(jenisDokumen != ""){
            WeCategory +=" And "+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_LAPORAN]+"="+jenisDokumen;
        }if(abtJenis != "") {
           WeCategory += " And "+PstNamaBadan.TBL_NAMABADAN+"."+PstNamaBadan.fieldNames[PstNamaBadan.FLD_ABT_JENIS_ID]+"="+abtJenis;
        }if(statusRek != "" && statusRek.equals("3") && jenisPajak.equals(""+AppSetting.TYPE_REPORT_REKLAME)) {
           WeCategory += " AND "+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_STATUS]+"="+statusRek+"";
        }else if(statusRek != "" && jenisPajak.equals(""+AppSetting.TYPE_REPORT_REKLAME)){
            WeCategory += " And "+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_JENIS_PERMOHONAN]+"="+statusRek+"";
             WeCategory += " AND "+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_STATUS]+"!=3";
        }if(jenisUsaha != ""){
            WeCategory += " And "+PstNamaBadan.TBL_NAMABADAN+"."+PstNamaBadan.fieldNames[PstNamaBadan.FLD_KODE_JENIS_USAHA]+"="+jenisUsaha;
        }if(blnBulan != "" && blnTahun != "" && typeSearch.equals("2")){
            if(baseOn.equals("0")){
                WeCategory += " And ("+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_MASA_PAJAK]+"='"+blnBulan+"'";
                WeCategory += " And "+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_TAHUN_PAJAK]+"='"+blnTahun+"')"; 
            }else{
                WeCategory += " And (MONTH("+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_TGL_INPUT]+") = '"+blnBulan+"'";
                WeCategory += " And YEAR("+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_TGL_INPUT]+") = '"+blnTahun+"')";
            }
        }if(tahun != "" && typeSearch.equals("3")){
            if(baseOn.equals("0")){
                WeCategory += " And ("+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_TAHUN_PAJAK]+"='"+tahun+"')"; 
            }else{
                WeCategory += " And YEAR("+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_TGL_INPUT]+") = '"+tahun+"'";
            }
        }
        //WeCategory += " And "+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_HARUS_DIBAYAR]+" != 0";
        String wrJthTempo = typeSearch+","+jthBulan+","+jthTahun;
        int total = -1;
        Vector listViewBelumBayar = PstViewBelumBayar.listAllBelumBayar(0,0, WeCategory, "",wrJthTempo);
        total =listViewBelumBayar.size();

        try {
            result = getBelumBayarPhr(total, request,user ,WeCategory);
        } catch(Exception ex){
            System.out.println(ex);
        }
       
       return result;
    }
    public JSONObject getBelumBayarPhr(int total, HttpServletRequest request,String user,String whereClause) throws JSONException{
        
        int totalAfterFilter = total;
        JSONObject result = new JSONObject();
        JSONArray array = new JSONArray();
        String approot = request.getParameter("approot");
        String jthBulan = FRMQueryString.requestString(request,"schJthBulan");
        String jthTahun = FRMQueryString.requestString(request,"schJthTahun");
        String typeSearch = FRMQueryString.requestString(request,"typeSearch");
        String order ="";
        
        //format decimal
      
        String pattern = "###,###.###";
        DecimalFormat rupiah = new DecimalFormat(pattern);

        if (this.colOrder>=0){
            order += ""+colName+" "+dir+"";
        }
      
        String btnStlye = "style=\"width: 90%;margin: 0 0 5px 6px;\"";
        
        String wrJthTempo = typeSearch+","+jthBulan+","+jthTahun;
        Vector listViewBelumBayar = PstViewBelumBayar.listAllBelumBayar(start, amount,whereClause,order,wrJthTempo);
        String button= new String();
        
        for (int i =0 ; i<=listViewBelumBayar.size()-1;i++){
            HashMap<String,String> data = (HashMap) listViewBelumBayar.get(i);
            
            button ="";
            JSONArray ja = new JSONArray();
            
            ja.put(data.get("NPWPD"));
            String statusRek = "";
            if(data.get("TYPEPAJAK").equals(""+AppSetting.TYPE_REPORT_REKLAME) && data.get("STATUSREK").equals("3")){
                statusRek = " ( Turun ) ";
            }else if(data.get("TYPEPAJAK").equals(""+AppSetting.TYPE_REPORT_REKLAME)){
                statusRek = " ( "+data.get("JNSPERMOHONANREK")+" ) ";
            }
            
            ja.put(data.get("KODEESPTPD")+" "+statusRek+"");
            ja.put(data.get("TYPELAPORANNAMA"));
            ja.put(data.get("NAMABADAN"));
            
            ja.put(data.get("JENISUSAHA"));
            ja.put(data.get("JENISPAJAK"));
            
            ja.put(indoMonth[Integer.parseInt(data.get("MASAPAJAK"))-1]);
            ja.put(data.get("TAHUNPAJAK"));
            double jmlhPajak = Double.valueOf(data.get("JMLHSERVICES")) + Double.valueOf(data.get("JMLHPAJAK"));
            ja.put("Rp. "+rupiah.format(jmlhPajak));
            ja.put("Rp."+rupiah.format(Double.valueOf(""+data.get("DENDA"))));
            ja.put("Rp."+rupiah.format(Double.valueOf(""+data.get("HARUSBAYAR")))+"");
            
//            String kategori = (data.get("TYPELAPORAN").equals("") || data.get("TYPELAPORAN").equals(null) ? data.get("TYPELAPORAN") : "0");
            button += "<div class=\"dropdown print\" id='print' style=\"float: left\">\n" +
            "<button class=\"btn btn-success btn-sm dropdown-toggle\" type=\"button\" id=\"menu1\" data-toggle=\"dropdown\" style=\"right:10px;\" data-kategori=\"404\" data-approot=\"/dTaxintegration\" data-lampiran=\"1\" role=\"presentation\">Print\n" +
            "</button>\n"
            + "<ul class=\"dropdown-menu \" role=\"menu\" aria-labelledby=\"menu1\" style='position: absolute;margin-left:-288%;margin-top: -50%;'>\n";  
                //Vector getKetetapan = PstViewJenisKetetapan.listKetetapan(0, 0, PstViewJenisKetetapan.fieldNames[PstViewJenisKetetapan.FLD_JENIS_KETETAPAN_ID]+"="+data.get("TYPELAPORAN"), "");
                
                String massa = "";
                String tahun = "";
                String npwpd = "";
                String kodeEsptpd ="";
                String noSptpd = "";
                //if (getKetetapan.size()>0) {
                    //for (int k = 0; k <=getKetetapan.size()-1; k++) {
                        //ViewJenisKetetapan enJenisKetetapan = (ViewJenisKetetapan) getKetetapan.get(k);
//                        if(data.get("TYPEPAJAK").equals(""+AppSetting.TYPE_REPORT_REKLAME)){
//                            String wrDataPrint = "`"+PstReklame_jbb.TBL_REKLAME_JBB+"`.`"+PstReklame_jbb.fieldNames[PstReklame_jbb.FLD_KODE_SKPD]+"` = "+data.get("KODEESPTPD")+" OR "
//                                    + "`"+PstReklamedenda.TBL_REKLAMEDENDA+"`.`"+PstReklamedenda.fieldNames[PstReklamedenda.FLD_KODE_SKPD]+"` = "+data.get("KODEESPTPD")+" ";
//                            Vector getDataPrint = PstESPTPD.listAllKetetapan(0, 0, wrDataPrint, "","");
//                            if(getDataPrint.size()>0){
//                                for (int a =0 ; a<=getDataPrint.size()-1;a++){
//                                    HashMap<String,String> dataPrint = (HashMap) getDataPrint.get(a);
//                                    massa = dataPrint.get("MASAPAJAK");
//                                    tahun = dataPrint.get("TAHUNPAJAK");
//                                    npwpd = dataPrint.get("NPWPD");
//                                    kodeEsptpd = dataPrint.get("KODEESPTPD");
//                                    noSptpd = dataPrint.get("NOSPTPD");
//                                }
//                            }else{
//                                massa = data.get("MASAPAJAK");
//                                tahun = data.get("TAHUNPAJAK");
//                                npwpd = data.get("NPWPD");
//                                kodeEsptpd = data.get("KODEESPTPD");
//                                noSptpd = data.get("NOSPTPD");
//                            }
//                        }else{
                            massa = data.get("MASAPAJAK");
                            tahun = data.get("TAHUNPAJAK");
                            npwpd = data.get("NPWPD");
                            kodeEsptpd = data.get("KODEESPTPD");
                            noSptpd = data.get("NOSPTPD");
                        //}
                        button +=  "" +
                         "        <li class=\"printLaporan\" "
                                + "data-masa-pajak='"+massa+"'"
                                + "data-tahun-pajak='"+tahun+"'"
                                + "data-npwpd='"+npwpd+"'"
                                + "data-idbadan='"+kodeEsptpd+"' "
                                + "data-kategori='"+data.get("TYPELAPORAN")+"' "
                                + "data-approot='/dTaxintegration'"
                                + "data-lampiran='1'"
                                + ">\n" +
                        "            <a role=\"menuitem\" tabindex=\"-1\" style='cursor:pointer;border:none;width:100%' class='btn btn-outline-success btn-sm' >\n" +
                        "                <i class=\"icon icon-print printLaporan\" data-oid='"+noSptpd+"'></i> Cetak "+data.get("TYPELAPORANNAMA")+"</a>\n" +
                        "        </li>\n";
//                        if(data.get("TYPEPAJAK").equals(""+AppSetting.TYPE_REPORT_REKLAME)){
//                            button +=  "" +
//                            "        <li class = 'printPemberitahuan' "+
//                            "        data-oid='"+kodeEsptpd+"' >"+
//                            "            <a role=\"menuitem\" tabindex=\"-1\" style=\"cursor:pointer\">\n" +
//                            "                <i class=\"icon icon-print\"></i> Pemberitahuan</a>\n" +
//                            "        </li>\n" ;
//                            button +=  "" +
//                            "        <li class = 'printPemberitahuanEmail' "+
//                            "        data-email='"+data.get("EMAIL")+"'"+
//                            "        data-oid='"+kodeEsptpd+"' >"+
//                            "            <a role=\"menuitem\" tabindex=\"-1\" style=\"cursor:pointer\">\n" +
//                            "                <i class=\"icon icon-print\"></i>Pemberitahuan Email</a>\n" +
//                            "        </li>\n" ;
//                        }
                    //}
//                }else{
//                    button +=  "" +
//                    "        <li>"+
//                    "            <a role=\"menuitem\" tabindex=\"-1\" style=\"cursor:pointer\">\n" +
//                    "                <i class=\"icon icon-print\"></i>Id Ketetapan Tidak Sesuai</a>\n" +
//                    "        </li>\n" ;
//                }
            button += "</ul></div>" ;
            
            button += 
                    "<div class=\"dropdown\" style=\"float: left;margin-left: 2px;\">\n" +
                        "<button class=\"btn btn-primary btn-sm dropdown-toggle\" type=\"button\" id=\"menu1\" data-toggle=\"dropdown\" data-masa-pajak=\"\" data-tahun-pajak=\"\" data-npwpd=\"\" data-idbadan=\"\" data-kategori=\"404\" data-approot=\"/dTaxintegration\" data-lampiran=\"1\" role=\"presentation\">\n" +
                            "Action"+
                        "</button>\n"+
                        "<ul class=\"dropdown-menu \" role=\"menu\" aria-labelledby=\"menu1\" style=\"position: absolute;margin-top: -50%;margin-left: -288%;\">\n";
            
            button +=       "<li>"+
                                "<button "+btnStlye+" type='button' class='btn btn-warning btn-sm btneditpelaporan' value='"+data.get("KODEESPTPD")+ "' style='margin-left:10px;' >Edit</button>"+
                            "</li>\n" ;
            
            button +=       "<li>"+
                                "<button "+btnStlye+" data-jenis='"+data.get("TYPEPAJAK")+"' type='button' class='btn btn-danger btn-sm btnHapusLaporan' value='"+data.get("KODEESPTPD")+ "' style='margin-left:10px;' >Hapus</button>"+
                            "</li>\n" ;
            
            button +=   "</ul>"+
                    "</div>" ;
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
    
    //chek tagihan ke bank
    public synchronized String chekTagihanDiBank(String noTagihan,String jenisPajak){
        System.out.println("No.Tagihan : "+noTagihan+" & Jenis Pajak : "+jenisPajak);
        String res ="";
        InqueryProses inqueryProses = new InqueryProses();
        if(jenisPajak.equals(""+AppSetting.TYPE_REPORT_REKLAME)){
            inqueryProses.setsUser(AppSetting.USERNAME_REKLAME);
            inqueryProses.setsPassword(AppSetting.PWD_REKLAME);
            inqueryProses.setsInstansi(AppSetting.INSTANSI_REKLAME);
        }else if(jenisPajak.equals(""+AppSetting.TYPE_REPORT_ABT)){
            inqueryProses.setsUser(AppSetting.USERNAME_ABT);
            inqueryProses.setsPassword(AppSetting.PWD_ABT);
            inqueryProses.setsInstansi(AppSetting.INSTANSI_ABT);
        }else if(jenisPajak.equals(""+AppSetting.TYPE_REPORT_PENERANGAN_JALAN)){
            inqueryProses.setsUser(AppSetting.USERNAME_JALAN);
            inqueryProses.setsPassword(AppSetting.PWD_JALAN);
            inqueryProses.setsInstansi(AppSetting.INSTANSI_JALAN);
        }else if(jenisPajak.equals(""+AppSetting.TYPE_REPORT_PARKIR)){
            inqueryProses.setsUser(AppSetting.USERNAME_PARKIR);
            inqueryProses.setsPassword(AppSetting.PWD_PARKIR);
            inqueryProses.setsInstansi(AppSetting.INSTANSI_PARKIR);
        }
        inqueryProses.setsNoId(noTagihan);
        inqueryProses.setsNoInvoice("");
        EchoLaporanPayment echoLaporanPayment = new EchoLaporanPayment();
        System.out.println(inqueryProses);
        res = echoLaporanPayment.chekTaggihan(inqueryProses);
        return res;
    }
    public synchronized String DeleteTagihanDiBank(String noTagihan,String jenisPajak){
        String res ="";
        TagihanDelete inqueryProses = new TagihanDelete();
        if(jenisPajak.equals(""+AppSetting.TYPE_REPORT_REKLAME)){
            inqueryProses.setsUser(AppSetting.USERNAME_REKLAME);
            inqueryProses.setsPassword(AppSetting.PWD_REKLAME);
            inqueryProses.setsInstansi(AppSetting.INSTANSI_REKLAME);
        }else if(jenisPajak.equals(""+AppSetting.TYPE_REPORT_ABT)){
            inqueryProses.setsUser(AppSetting.USERNAME_ABT);
            inqueryProses.setsPassword(AppSetting.PWD_ABT);
            inqueryProses.setsInstansi(AppSetting.INSTANSI_ABT);
        }else if(jenisPajak.equals(""+AppSetting.TYPE_REPORT_PENERANGAN_JALAN)){
            inqueryProses.setsUser(AppSetting.USERNAME_JALAN);
            inqueryProses.setsPassword(AppSetting.PWD_JALAN);
            inqueryProses.setsInstansi(AppSetting.INSTANSI_JALAN);
        }else if(jenisPajak.equals(""+AppSetting.TYPE_REPORT_PARKIR)){
            inqueryProses.setsUser(AppSetting.USERNAME_PARKIR);
            inqueryProses.setsPassword(AppSetting.PWD_PARKIR);
            inqueryProses.setsInstansi(AppSetting.INSTANSI_PARKIR);
        }
        inqueryProses.setsNoId(noTagihan);
        EchoTagihanDeleteById echoTagihanDeleteById = new EchoTagihanDeleteById();
        res = echoTagihanDeleteById.action(inqueryProses);
        return res;
    }
    
    public String notifReklame(String param,String tglterbit){
        String dokumen = "";
        try {
            String formatNomer = PstSystemProperty.getValueByName("FORMAT_NO_REKLAME_NOTIF");
    
            String[] indoMonth = {
            "",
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

            String[] paramSplit = param.split(",");

            //date now
            Calendar cal = Calendar.getInstance();
            int currentDate = cal.get(Calendar.DATE);
            int currentmonth =  cal.get(Calendar.MONTH);
            int currentYear =  cal.get(Calendar.YEAR);//Calendar.getInstance().get(Calendar.YEAR);
            int nowYear = currentYear;
            int nowMonth = currentmonth+1;
            int nowDate = currentDate;
            String dateNow = nowDate+" - "+nowMonth+" - "+nowYear;
            
            //sysprop
            String namakabib = PstSystemProperty.getValueByName("NAMA_KEPALA_BIDANG");
            String nipkabib = PstSystemProperty.getValueByName("NIP_KEPALA_BIDANG");

            //get laporan skpd reklame
            String wrGetLaporan = " "+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_KODE_SKPD]+"="+paramSplit[0];
            Vector getLaporan = PstReklameSkpdMain.list(0, 0, wrGetLaporan, "");
            ReklameSkpdMain entReklameSkpdMain = new ReklameSkpdMain();
            if(getLaporan.size()>0){
                entReklameSkpdMain = (ReklameSkpdMain) getLaporan.get(0);
            }
            //nomer dokumen
            String nomerDoc = "";
            nomerDoc = formatNomer;
            nomerDoc = nomerDoc.replace("${NOREG}", ""+paramSplit[2]);
            //tanggal akhir ijin
            String expiredDate = ""+entReklameSkpdMain.getTanggal_selesai_ijin();
            String[] expiredDateSplit = expiredDate.split("-");
            String finalExpiredDate = expiredDateSplit[2]+" - "+expiredDateSplit[1]+" - "+expiredDateSplit[0];

            //get pemilik
            String getNamaPemilik = ""+PstNamaBadan.fieldNames[PstNamaBadan.FLD_BADAN_ID]+"="+entReklameSkpdMain.getBadan_id();
            Vector getPemilik = PstNamaBadan.list(0, 0, getNamaPemilik, "");
            NamaBadan entBadan = new NamaBadan();
            if(getPemilik.size()>0){
                entBadan = (NamaBadan) getPemilik.get(0);
            }

            //get kabupaten
            Kabupaten entKabupaten = PstKabupaten.fetchExc(Long.valueOf(entBadan.getNbKabupaten()));
            
            String Document = "";
            String wrGetReport = ""+PstDocMasterTemplate.fieldNames[PstDocMasterTemplate.FLD_DOC_MASTER_ID]+"="+paramSplit[1];
            Vector getDoc = PstDocMasterTemplate.list(0, 0, wrGetReport, "");
            if (getDoc.size()>0) {
                DocMasterTemplate entDocMasterTemplate = (DocMasterTemplate) getDoc.get(0);
                Document += entDocMasterTemplate.getText_template();
            }

            //replace to documnet  
            Document = Document.replace("${NOMER-DOC}",""+nomerDoc); 
            Document = Document.replace("${DATE-NOW}",""+tglterbit); 
            Document = Document.replace("${NOMER-KETETAPAN}",""+entReklameSkpdMain.getNomer_pajak()); 
            Document = Document.replace("${JATUH-TEMPO}",""+finalExpiredDate); 
            Document = Document.replace("${NAMA-PEMILIK}",""+entBadan.getNbNama()); 
            Document = Document.replace("${ALAMAT-PEMILIK}",""+entBadan.getNbAlamat());
            Document = Document.replace("${KOTA}",""+entKabupaten.getNmKabupaten());
            Document = Document.replace("${DATA-REKLAME}",""+tbSkpdReklame(entReklameSkpdMain.getOID(),entReklameSkpdMain));
            Document = Document.replace("${NAMA-KEPALA-BIDANG}", "" + namakabib);
            Document = Document.replace("${NIP-KEPALA-BIDANG}", "" + nipkabib);
            
            if(!paramSplit[1].equals("0")){
                dokumen = Document;
            }else{
                dokumen = "1";        
            }
        } catch (Exception e) {
            dokumen = "1"; 
        }
        
        return dokumen;
    }
    //for skpd reklame tbale rincian
    public String tbSkpdReklame(long oidMain,ReklameSkpdMain entReklameSkpdMain){
        String pattern = "###,###.###";
        DecimalFormat rupiah = new DecimalFormat(pattern);
        String dataTb = "";
        String wrGetJenisReklame = PstReklameSkpdDetail.fieldNames[PstReklameSkpdDetail.FLD_SKPD_MAIN_ID]+"="+oidMain+"";
        Vector getJenisReklame = PstReklameSkpdDetail.listJoinReklameJenis(0, 0, wrGetJenisReklame, "");
        if(getJenisReklame.size()>0){
            dataTb +="<table border='0' style='margin-left: 18%'>";
            for (int i = 0; i < getJenisReklame.size(); i++) {
                HashMap dataReklame = (HashMap) getJenisReklame.get(i);
                String ukuran =dataReklame.get(PstReklameSkpdDetail.fieldNames[PstReklameSkpdDetail.FLD_PANJANG])+" x "
                       + ""+dataReklame.get(PstReklameSkpdDetail.fieldNames[PstReklameSkpdDetail.FLD_LEBAR])+"m x "
                       + ""+dataReklame.get(PstReklameSkpdDetail.fieldNames[PstReklameSkpdDetail.FLD_SISI])+" x "
                       + ""+dataReklame.get(PstReklameSkpdDetail.fieldNames[PstReklameSkpdDetail.FLD_JUMLAH])+" x ";
                
                        dataTb +="<tr>"
                                    +"<td>Jenis</td>"
                                    +"<td>:</td>"
                                    +"<td>"+dataReklame.get(PstRekJenis.fieldNames[PstRekJenis.FLD_NAMA_REK_JENIS])+"</td>"
                             + "</tr>";
                        dataTb +="<tr>"
                                    +"<td>Ukuran</td>"
                                    +"<td>:</td>"
                                    +"<td>"+ukuran+"</td>"
                             + "</tr>";
                        dataTb +="<tr>"
                                    +"<td>Bunyi</td>"
                                    +"<td>:</td>"
                                    +"<td>"+entReklameSkpdMain.getReklame_isi()+"</td>"
                             + "</tr>";
                        dataTb +="<tr>"
                                    +"<td>Lokasi</td>"
                                    +"<td>:</td>"
                                    +"<td>"+entReklameSkpdMain.getLokasi()+"</td>"
                             + "</tr>";
                        dataTb +="<tr>"
                                    +"<td>Nilai Pajak</td>"
                                    +"<td>:</td>"
                                    +"<td>Rp."+rupiah.format(Double.valueOf(""+dataReklame.get(PstReklameSkpdDetail.fieldNames[PstReklameSkpdDetail.FLD_NILAI_PAJAK])))+"</td>"
                             + "</tr>";
                        dataTb +="<tr>"
                                    +"<td colspan='3'><br></td>"
                             + "</tr>";
                        
            }
            dataTb +="</table>";
        }
        return dataTb;
    }
    
    /**
     * list tagihan belum bayar untuk pembayaran manual
     * @param request
     * @param response
     * @param user
     * @return 
     */
    public JSONObject listTagihan(HttpServletRequest request, HttpServletResponse response,String user){
        String tglawal = FRMQueryString.requestString(request,"schDateFrom");
        String tglakhir = FRMQueryString.requestString(request,"schDateTo");
        String jenisPajak = FRMQueryString.requestString(request,"schJenisPajak");
        String jenisDokumen = FRMQueryString.requestString(request,"schDocType");
        String abtJenis = FRMQueryString.requestString(request,"schAbtJenis");
        String statusRek = FRMQueryString.requestString(request,"schStatusRek");
        String jenisUsaha = FRMQueryString.requestString(request,"schJenisUsaha");
        String blnBulan = FRMQueryString.requestString(request,"schBulanBln");
        String blnTahun = FRMQueryString.requestString(request,"schTahunBln");
        String tahun = FRMQueryString.requestString(request,"schTahun");
        String jthBulan = FRMQueryString.requestString(request,"schJthBulan");
        String jthTahun = FRMQueryString.requestString(request,"schJthTahun");
        long jnsUserPjk = FRMQueryString.requestLong(request, "jnsUserPjk");
        
        String typeSearch = FRMQueryString.requestString(request,"typeSearch");
        String badanId = FRMQueryString.requestString(request,"badanId");
        String noWpData = FRMQueryString.requestString(request,"noWpData");
        String noWpTgh = FRMQueryString.requestString(request,"noTagihan");
        
        JSONObject result = new JSONObject();
        String[] cols = {
                            ""+PstESPTPD.fieldNames[PstESPTPD.FLD_NPWPD]+"", 
                            ""+PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_ID_ESPTPD]+"",
                            ""+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NAMA_BADAN]+"",
                            ""+PstJenisPajak.fieldNames[PstJenisPajak.FLD_NAMA]+"",
                            ""+PstViewJenisKetetapan.fieldNames[PstViewJenisKetetapan.FLD_JENIS_KETETAPAN]+"",
                            ""+PstESPTPD.fieldNames[PstESPTPD.FLD_MASA_PAJAK]+"",
                            ""+PstESPTPD.fieldNames[PstESPTPD.FLD_TAHUN_PAJAK]+"",
                            ""+PstESPTPD.fieldNames[PstESPTPD.FLD_JUMLAH_PAJAK]+""
                        };
      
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
        String colName = cols[col];
        this.amount = amount;
        this.searchTerm = request.getParameter("sSearch");
        this.colName = colName;
        this.dir = dir;
        this.start = start;
        this.colOrder = col;
        
        //get kd tagihan sdh bayar
        String kdSdhBayar = gOidSdhBayar("", tglawal, tglakhir, tahun, typeSearch, jthBulan, jthTahun);
        
        String whereClause = "";
        
        if (this.searchTerm == null){
            if(!tglawal.equals("0") && !tglakhir.equals("0") && typeSearch.equals("1")){
                whereClause += " "+PstESPTPD.TBL_ESPTPD+".`TGL_INPUT` BETWEEN '"+tglawal+"' AND '"+tglakhir+" 23:59:59' "; 
            }                 
        }else{
            whereClause += "";
            whereClause +=" ("+PstViewBelumBayar.TBL_VIEW_E_SPTPD+"."+PstViewBelumBayar.fieldNames[PstViewBelumBayar.FLD_NPWPD]+" like '%"+this.searchTerm+"%'";
            whereClause +=" or `"+PstJenisPajak.TBL_JENIS_PAJAK+"`.`"+PstJenisPajak.fieldNames[PstJenisPajak.FLD_NAMA]+"` like '%"+this.searchTerm+"%'";
            whereClause +=" or "+PstNamaBadan.TBL_NAMABADAN+"."+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NAMA_BADAN]+" like '%"+this.searchTerm+"%'";
            whereClause +=" or "+PstViewBelumBayar.TBL_VIEW_E_SPTPD+"."+PstViewBelumBayar.fieldNames[PstViewBelumBayar.FLD_MASA_PAJAK]+" like '%"+this.searchTerm+"%'";
            whereClause +=" or "+PstViewBelumBayar.TBL_VIEW_E_SPTPD+"."+PstViewBelumBayar.fieldNames[PstViewBelumBayar.FLD_TAHUN_PAJAK]+" like '%"+this.searchTerm+"%'";
            whereClause +=" or "+PstViewBelumBayar.TBL_VIEW_E_SPTPD+"."+PstViewBelumBayar.fieldNames[PstViewBelumBayar.FLD_JUMLAH_PAJAK]+" like '%"+this.searchTerm+"%'";
            whereClause +=" or "+PstViewBelumBayar.TBL_VIEW_E_SPTPD+"."+PstViewBelumBayar.fieldNames[PstViewBelumBayar.FLD_KODE_ID_ESPTPD]+" like '%"+this.searchTerm+"%'";
            whereClause += ")";
            if(!tglawal.equals("0") && !tglakhir.equals("0") && typeSearch.equals("1")){
                whereClause += " And "+PstESPTPD.TBL_ESPTPD+".`TGL_INPUT` BETWEEN '"+tglawal+"' AND '"+tglakhir+" 23:59:59' "; 
            }
        }
        
        whereClause += " AND view_e_sptpd.`KODE_ID_ESPTPD` NOT IN \n" +
        "("+kdSdhBayar+")\n";
        String WeCategory = " "+whereClause;
        
        try {
            if(jnsUserPjk != 0){
                WeCategory +=" And "+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_PAJAK]+"="+jnsUserPjk;
            }
            if(jenisPajak != ""){
                WeCategory +=" And "+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_PAJAK]+"="+jenisPajak;
                
                if(jenisPajak.equals(""+AppSetting.TYPE_REPORT_REKLAME) && !noWpData.equals("")){
                    String wrDataTgh = ""+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_NOMER_PAJAK]+"="+noWpData;
                    wrDataTgh += " AND "+PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_ID_ESPTPD]+" NOT IN ("+kdSdhBayar+")";
                    JSONArray dataWp = PstReklameSkpdMain.getNoTghByNoWp(0, 0, wrDataTgh, "");
                    String kodeSkpd = "";
                    if(dataWp.length()>0){
                        for (int i = 0; i < dataWp.length(); i++) {
                            JSONObject data =  (JSONObject) dataWp.get(i);
                            kodeSkpd +=data.getString("KODESPTPD")+",";
                        }
                    }
                    kodeSkpd += "0";
                    WeCategory +=" And "+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_ID_ESPTPD]+" IN ("+kodeSkpd+")";
                }
                if(!noWpTgh.equals("")){
                    WeCategory +=" And "+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_ID_ESPTPD]+"="+noWpTgh;
                }
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        if(jenisDokumen != ""){
            WeCategory +=" And "+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_LAPORAN]+"="+jenisDokumen;
        }if(abtJenis != "") {
           WeCategory += " And "+PstNamaBadan.TBL_NAMABADAN+"."+PstNamaBadan.fieldNames[PstNamaBadan.FLD_ABT_JENIS_ID]+"="+abtJenis;
        }if(statusRek != "" && statusRek.equals("3") && jenisPajak.equals(""+AppSetting.TYPE_REPORT_REKLAME)) {
           WeCategory += " AND "+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_STATUS]+"="+statusRek+"";
        }else if(statusRek != "" && jenisPajak.equals(""+AppSetting.TYPE_REPORT_REKLAME)){
            WeCategory += " And "+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_JENIS_PERMOHONAN]+"="+statusRek+"";
             WeCategory += " AND "+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_STATUS]+"!=3";
        }if(jenisUsaha != ""){
            WeCategory += " And "+PstNamaBadan.TBL_NAMABADAN+"."+PstNamaBadan.fieldNames[PstNamaBadan.FLD_KODE_JENIS_USAHA]+"="+jenisUsaha;
        }if(blnBulan != "" && blnTahun != "" && typeSearch.equals("2")){
            WeCategory += " And ("+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_MASA_PAJAK]+"='"+blnBulan+"'";
            WeCategory += " And "+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_TAHUN_PAJAK]+"='"+blnTahun+"')";
        }if(tahun != "" && typeSearch.equals("3")){
            WeCategory += " And "+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_TAHUN_PAJAK]+"="+tahun;
        }if(!badanId.equals("0") && !badanId.equals("")){
            WeCategory += " And "+PstNamaBadan.TBL_NAMABADAN+"."+PstNamaBadan.fieldNames[PstNamaBadan.FLD_BADAN_ID]+"="+badanId;
        }
        WeCategory += " And "+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_HARUS_DIBAYAR]+" != 0";
        String wrJthTempo = "";//typeSearch+","+jthBulan+","+jthTahun;
        int total = -1;
        Vector listViewBelumBayar = PstViewBelumBayar.listAllBelumBayar(0,10, WeCategory, "",wrJthTempo);
        total =listViewBelumBayar.size();

        try {
            result = getTagihanAll(total, request,user ,WeCategory);
        } catch(Exception ex){
            System.out.println(ex);
        }
       
       return result;
    }
    public JSONObject getTagihanAll(int total, HttpServletRequest request,String user,String whereClause) throws JSONException{
        
        int totalAfterFilter = total;
        JSONObject result = new JSONObject();
        JSONArray array = new JSONArray();
        String approot = request.getParameter("approot");
        String jthBulan = FRMQueryString.requestString(request,"schJthBulan");
        String jthTahun = FRMQueryString.requestString(request,"schJthTahun");
        String typeSearch = FRMQueryString.requestString(request,"typeSearch");
        String viewangsuran = FRMQueryString.requestString(request,"viewangsuran");
        String order ="";
        
        //format decimal
      
        String pattern = "###,###.###";
        DecimalFormat rupiah = new DecimalFormat(pattern);

        if (this.colOrder>=0){
            order += ""+colName+" "+dir+"";
        }
      
        String wrJthTempo = "";//typeSearch+","+jthBulan+","+jthTahun;
        Vector listViewBelumBayar = PstViewBelumBayar.listAllBelumBayar(0, 10,whereClause,order,wrJthTempo);
        String button= new String();
        
        for (int i =0 ; i<=listViewBelumBayar.size()-1;i++){
            HashMap<String,String> data = (HashMap) listViewBelumBayar.get(i);
            
            button ="";
            JSONArray ja = new JSONArray();
            
            ja.put(data.get("NPWPD"));
            ja.put(data.get("KODEESPTPD"));
            ja.put(data.get("NAMABADAN"));
            ja.put(data.get("JENISPAJAK"));
            ja.put(data.get("TYPELAPORANNAMA"));
            
            ja.put(indoMonth[Integer.parseInt(data.get("MASAPAJAK"))-1]);
            ja.put(data.get("TAHUNPAJAK"));
            double jmlhPajak = Double.valueOf(data.get("HARUSBAYAR"));
            ja.put("Rp. "+rupiah.format(jmlhPajak));
            
            String textBtn = "<i class=\"fas fa-check\"></i>";
            if(viewangsuran.equals("true")){
                textBtn = "Pilih";
            }
            button += "<button data-jenis='"+data.get("TYPEPAJAK")+"' type='button' class='btn btn-warning btn-sm btnCheck'"
                    + " data-masa='"+Integer.valueOf(data.get("MASAPAJAK"))+"'"
                    + " data-tahun='"+data.get("TAHUNPAJAK")+"'"
                    + " data-npwpd='"+data.get("NPWPD")+"'"
                    + " value='"+data.get("KODEESPTPD")+ "'>"+textBtn+"</button>";
            
            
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
    
    /**
     * mencari id tagihan yang sudah bayar
     * @param pajak
     * @param tglawal
     * @param tglakhir
     * @param tahun
     * @param typeSearch
     * @param jthBulan
     * @param jthTahun
     * @return 
     */
    public String gOidSdhBayar(String pajak,String tglawal,String tglakhir,String tahun,String typeSearch,String jthBulan,String jthTahun){
        String kdtagihan = "";
        String wrJthTempo = "";
        String whereClause = " 1=1 ";
        if(!tglawal.equals("0") && !tglakhir.equals("0") && typeSearch.equals("1")){
            whereClause += " AND "+PstESPTPD.TBL_ESPTPD+".`TGL_INPUT` BETWEEN '"+tglawal+"' AND '"+tglakhir+" 23:59:59' "; 
        }if(tahun != "" && typeSearch.equals("3")){
            whereClause += " And "+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_TAHUN_PAJAK]+"="+tahun;
        }if(pajak != ""){
            whereClause +=" And "+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_PAJAK]+"="+pajak;
        }if(!typeSearch.equals("") && !jthBulan.equals("") && !jthTahun.equals("")){
            wrJthTempo = typeSearch+","+jthBulan+","+jthTahun;
        }
        Vector gSdhBayar = PstViewSudahBayar.listAllSudahBayar(0, 0, whereClause, "", wrJthTempo);
        if (gSdhBayar.size()>0) {
            for (int i = 0; i <=gSdhBayar.size()-1; i++) {
                HashMap<String,String> data = (HashMap) gSdhBayar.get(i);
                if(i == gSdhBayar.size()-1){
                    kdtagihan +=data.get("KODEESPTPD")+"";
                }else{
                    kdtagihan +=data.get("KODEESPTPD")+",";
                }
            }
        }else{
            kdtagihan += "0";
        }
        return kdtagihan;
    }
    
    public String countAbt(double abtVal, long badanId){
        String dataHtml = "";
        
        String data = "";
        NamaBadan entBadan = new NamaBadan();
        AbtMasterMain entAbtMasterMain = new AbtMasterMain();
        ABTMasterDetail entABTMasterDetail = new ABTMasterDetail();
        double valtmp = 0.0;
        String patterns = "###,###.###";
        DecimalFormat rupiah = new DecimalFormat(patterns);
        double total = 0.0;
        double pajak = 0.0;
            
        data+="<table border=\"1\" width='100%'>"+
                "<tr>\n" +
                    "<td>Range</td>\n" +
                    "<td>Volume</td>\n" +
                    "<td>Tarif</td>\n" +
                    "<td>NPAT</td>\n" +
                "</tr>\n";
        Vector listgetabtjenis = PstNamaBadan.list(0, 0, PstNamaBadan.fieldNames[PstNamaBadan.FLD_BADAN_ID]+"="+badanId+"", "");
        if (listgetabtjenis.size() > 0) {
            entBadan = (NamaBadan) listgetabtjenis.get(0);
            //get range
            Vector listtypeabt = PstAbtMasterMain.list(0, 0, PstAbtMasterMain.fieldNames[PstAbtMasterMain.FLD_ABT_JANGKAUAN]+"="+entBadan.getAbtJenisId()+"", "");
            for (int i =0 ; i<=listtypeabt.size()-1;i++){
                entAbtMasterMain = (AbtMasterMain) listtypeabt.get(i);
                //get tarif
                Vector listtarif = PstABTMasterDetail.list(0, 0, PstABTMasterDetail.fieldNames[PstABTMasterDetail.FLD_ABT_MAIN_ID]+"="+entAbtMasterMain.getOID()+" AND "+PstABTMasterDetail.fieldNames[PstABTMasterDetail.FLD_USAHA_ID]+"="+entBadan.getNbJenisUsaha()+"", "");
                entABTMasterDetail = (ABTMasterDetail) listtarif.get(0);
                //50 <= 600, 500 <= 600:100, 1000 <= 600
                if(entAbtMasterMain.getRANGE_END() <= abtVal){
                    if(entAbtMasterMain.getRANGE_END() != 0){
        data += "<tr>"+
                    "<td>"+entAbtMasterMain.getRANGE_START()+"s/d"+entAbtMasterMain.getRANGE_END()+"</td>"+
                    "<td>"+(entAbtMasterMain.getRANGE_END()-valtmp)+"</td>"+
                    "<td>"+entABTMasterDetail.getAbtTarif()+"</td>"+"<td>"+rupiah.format(((entAbtMasterMain.getRANGE_END()-valtmp)*entABTMasterDetail.getAbtTarif()))+"</td>"+
                "</tr>";
                                
                        total += ((entAbtMasterMain.getRANGE_END()-valtmp)*entABTMasterDetail.getAbtTarif());
                        valtmp = entAbtMasterMain.getRANGE_END();
                    }else {
                        if((abtVal-valtmp) == 0){
                            break;
                        }else{
        data +="<tr>"+
                    "<td> > "+entAbtMasterMain.getRANGE_START()+"</td>"+
                    "<td>"+(abtVal-valtmp)+"</td>"+
                    "<td>"+entABTMasterDetail.getAbtTarif()+"</td>"+
                    "<td>"+rupiah.format(((abtVal-valtmp)*entABTMasterDetail.getAbtTarif()))+"</td>"+
               "</tr>";
                            total += ((abtVal-valtmp)*entABTMasterDetail.getAbtTarif());
                            break;
                        }
                    }
                } else {
                    if((abtVal-valtmp) == 0){
                        break;
                    }else{
        data += "<tr>"+
                    "<td>"+entAbtMasterMain.getRANGE_START()+"s/d"+entAbtMasterMain.getRANGE_END()+"</td>"+
                    "<td>"+(abtVal-valtmp)+"</td>"+
                    "<td>"+entABTMasterDetail.getAbtTarif()+"</td>"+
                    "<td>"+rupiah.format(((abtVal-valtmp)*entABTMasterDetail.getAbtTarif()))+"</td>"+
                "</tr>";
                        total += ((abtVal-valtmp)*entABTMasterDetail.getAbtTarif());
                        break;
                    }
                }
                        
            }
        }else{

        }
                data +="\n" +
                "<tr>\n" +
                    "<td colspan=\"3\">Total</td>\n" +
                    "<td colspan=\"\">"+rupiah.format(total)+"</td>\n" +
                    "</tr>\n"+
                "</table>";
                
                pajak = (total*20)/100;
        dataHtml = data;
        return dataHtml;
    }
    
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        int iCommand = Integer.parseInt(request.getParameter("command"));
        if (iCommand==Command.LOAD){
            int table = Integer.parseInt(request.getParameter("table"));
            if (table==2){
                JSONObject result = new JSONObject();
                String user = request.getParameter("user");
                
                result = listBelumBayarAbt(request, response, user);
                response.setContentType("application/json");
                response.setHeader("Cache-Control", "no-store");
                PrintWriter out = response.getWriter();
                out.print(result);
            }else if (table==3){
                JSONObject result = new JSONObject();
                String user = request.getParameter("user");
                
                result = listBelumBayarParkir(request, response, user);
                response.setContentType("application/json");
                response.setHeader("Cache-Control", "no-store");
                PrintWriter out = response.getWriter();
                out.print(result);
            }else if (table==4){
                JSONObject result = new JSONObject();
                String user = request.getParameter("user");
                
                result = listBelumBayarJalan(request, response, user);
                response.setContentType("application/json");
                response.setHeader("Cache-Control", "no-store");
                PrintWriter out = response.getWriter();
                out.print(result);
            }else if (table==5){
                JSONObject result = new JSONObject();
                String user = request.getParameter("user");
                
                result = listViewBlmBayar(request, response, user);
                response.setContentType("application/json");
                response.setHeader("Cache-Control", "no-store");
                PrintWriter out = response.getWriter();
                out.print(result);
            }else if (table==6){
                //di gunakan pada modul pembayaran manual
                JSONObject result = new JSONObject();
                String user = request.getParameter("user");
                
                result = listTagihan(request, response, user);
                response.setContentType("application/json");
                response.setHeader("Cache-Control", "no-store");
                PrintWriter out = response.getWriter();
                out.print(result);
            }else if (table==7){
                JSONObject result = new JSONObject();
                String user = request.getParameter("user");
                
                result = listBelumBayarPhr(request, response, user);
                response.setContentType("application/json");
                response.setHeader("Cache-Control", "no-store");
                PrintWriter out = response.getWriter();
                out.print(result);
            }
        }
    }

    /**
     * Handles the HTTP <code>POST</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    /**
     * Returns a short description of the servlet.
     *
     * @return a String containing servlet description
     */
    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}
