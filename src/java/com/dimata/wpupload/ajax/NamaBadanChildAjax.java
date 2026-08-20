/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.dimata.wpupload.ajax;

import com.dimata.abt_pdam.entity.jenisPajak.JenisPajak;
import com.dimata.abt_pdam.entity.jenisPajak.PstJenisPajak;
import com.dimata.common.entity.system.PstSystemProperty;
import com.dimata.gui.jsp.ControlCombo;
import com.dimata.gui.jsp.ControlLine;
import com.dimata.harisma.entity.masterdata.Kabupaten;
import com.dimata.harisma.entity.masterdata.Kecamatan;
import com.dimata.harisma.entity.masterdata.Kelurahan;
import com.dimata.harisma.entity.masterdata.PstKabupaten;
import com.dimata.harisma.entity.masterdata.PstKecamatan;
import com.dimata.harisma.entity.masterdata.PstKelurahan;
import com.dimata.qdep.db.DBException;
import com.dimata.qdep.form.FRMMessage;
import com.dimata.qdep.form.FRMQueryString;
import com.dimata.util.Command;
import com.dimata.webclient.AppSetting;
import com.dimata.wponline.entity.abt.ABTJenis;
import com.dimata.wponline.entity.abt.PstABTJenis;
import com.dimata.wpupload.entity.banjar.Banjar;
import com.dimata.wpupload.entity.banjar.PstBanjar;
import com.dimata.wpupload.entity.esptpd.PstESPTPD;
import com.dimata.wpupload.entity.wpnamabadan.JenisUsaha;
import com.dimata.wpupload.entity.wpnamabadan.NamaBadan;
import com.dimata.wpupload.entity.wpnamabadan.PstJenisUsaha;
import com.dimata.wpupload.entity.wpnamabadan.PstNamaBadan;
import com.dimata.wpupload.entity.wpnamabadan.PstSubjenisusaha;
import com.dimata.wpupload.entity.wpnamabadan.PstViewUser;
import com.dimata.wpupload.entity.wpnamabadan.Subjenisusaha;
import com.dimata.wpupload.form.wpnamabadan.CtrlNamaBadan;
import com.dimata.wpupload.form.wpnamabadan.FrmNamaBadan;
import com.dimata.wpupload.form.wpnamabadan.FrmSubjenisusaha;
import com.dimata.wpupload.logoffice.log_office;
import java.io.IOException;
import java.io.PrintWriter;
import java.text.Format;
import java.text.ParseException;
import java.text.SimpleDateFormat;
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
 * @author ESC
 */
//8 oktober 2019 like bangli 
public class NamaBadanChildAjax extends HttpServlet {

    private String searchTerm;
    private String colName;
    private int colOrder;
    private String dir;
    private int start;
    private int amount;
    
    private long oidParent = 0;
    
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
        
            int iCommand = FRMQueryString.requestCommand(request);
            long badanId = FRMQueryString.requestLong(request, "badanId");
            long kabId = FRMQueryString.requestLong(request, "kabId");
            long kecId = FRMQueryString.requestLong(request, "kecId");
            this.oidParent = FRMQueryString.requestLong(request, "oidParent");
            String typeLapor = FRMQueryString.requestString(request, "typeLapor");
            HttpSession session = request.getSession();
            String approot = FRMQueryString.requestString(request, "approot");
            String user = FRMQueryString.requestString(request,"username");
            String userid = FRMQueryString.requestString(request,"userid");
            String typein = FRMQueryString.requestString(request,"typein");
            JSONObject msgaction = new JSONObject();
            
            int action = FRMQueryString.requestInt(request,"action");
            
            String msgString = "";
            int iErrCode = FRMMessage.NONE;
        
            CtrlNamaBadan ctrlNamaBadan = new CtrlNamaBadan(request);
            ControlLine ctrLine = new ControlLine();
            if(iCommand == Command.SAVE || iCommand == Command.EDIT){
                iErrCode = ctrlNamaBadan.action(iCommand, badanId,user,userid,"NamaBadan","newdata",ctrlNamaBadan.getOid());
                try {
                    msgaction.put("msgaction", ctrlNamaBadan.getMessage());
                } catch (JSONException ex) {
                    Logger.getLogger(NamaBadanAjax.class.getName()).log(Level.SEVERE, null, ex);
                }
                if (iCommand == Command.SAVE) {
                    response.getWriter().print(msgaction);
                }
            }
                
            FrmNamaBadan frmNamaBadan = ctrlNamaBadan.getForm();
            
            NamaBadan namaBadan = ctrlNamaBadan.getNamaBadan();
            msgString = ctrlNamaBadan.getMessage();
            
            if(action == 1){
                PrintWriter out = response.getWriter();
                //massage staus respon
                JSONObject Obmassage = new JSONObject();
                String JsStatus = "";
                String JsRespon = "";
                if(iCommand == Command.DELETE){
                    try {
                        long oidWp = FRMQueryString.requestLong(request, "oidWp");
                        String npwpd = FRMQueryString.requestString(request,"npwpd");

                        //chek apakah mempunyai tagihan atau tidak
                        String wrLaporan = " "+PstESPTPD.fieldNames[PstESPTPD.FLD_NPWPD]+"='"+npwpd+"'";
                        Vector countTagigan = PstESPTPD.list(0, 0, wrLaporan, "");
                        if(countTagigan.size() >0){
                            JsStatus = "Badan Ini Tidak Bisa Di Hapus Karena Sudah Memiliki Tagihan";
                            JsRespon = "1";
                        }else{
                            NamaBadan entBadan = PstNamaBadan.fetchExc(oidWp);
                            long statsus = PstNamaBadan.deleteWp(oidWp);
                            PstViewUser.deleteUser(npwpd);
                            if(statsus != 0){
                                JsStatus = "Berhasil Menghapus Data Wajip Pajak";
                                JsRespon = "o";

                                String urlaction = "http://localhost:8080/E-TAXU-new/"+AppSetting.MASTER_FOLDER+"/wp-master.jsp";
                                String ditail = "npwpd : " + entBadan.getNbNPWPD() + " | nama wajip pajak : " + entBadan.getNbNama() + " | nama badan : " + entBadan.getNbNamaBadan()
                                        + " email : " + entBadan.getNemail() + " | telepon : " + entBadan.getnNoTelepon() + " | alamat : " + entBadan.getNbAlamat() + " | kabupaten : " + entBadan.getNbKabupaten()
                                        + " | kecamatan : " + entBadan.getNbKecamatan() + " | kelurahan : " + entBadan.getNbKelurahan() + " | tahun daftar : " + entBadan.getTahunDaftar() + ""
                                        + " | ni ijin : " + entBadan.getNoIjin() + " | tahun beroperasi : " + entBadan.getTahunBeroperasi() + " | jenis usaha : " + entBadan.getNbJenisUsaha() + ""
                                        + " | tarif : " + entBadan.getNbTarif() + " | status usaha : " + entBadan.getStatusUsaha() + " | keterangan : " + entBadan.getKeterangan() + "|status="+ entBadan.getRegStatus();

                                log_office logSysHistory = new log_office();
                                logSysHistory.deleteLog(oidWp, ditail, "view_nama_badan", user, urlaction, Long.parseLong(userid));
                            }else{
                                JsStatus = "Gagal Menghapus Data Wajip Pajak";
                                JsRespon = "1";
                            }
                        }
                    } catch (Exception e) {
                        JsStatus = "Error 400: Bad Request";
                        JsRespon = "1";
                    }
                    
                    try {
                        Obmassage.put("respon", JsStatus);
                        Obmassage.put("status", JsRespon);
                    } catch (JSONException ex) {
                        System.out.println(ex.getMessage());
                    }
                    out.print(Obmassage);
                }
            }
            
            String returnData ="";
            //show sub usaha
            if(iCommand == 98){
                JSONObject result = new JSONObject();
                String kode = FRMQueryString.requestString(request,"datasub");
                String gettarif = FRMQueryString.requestString(request,"gettarif");
                result = subjenisusaha(kode,gettarif,badanId,typeLapor);
                response.getWriter().print(result);
            }      
            
            if(iCommand == Command.NONE || iCommand == Command.EDIT){
                
                NamaBadan namaBadanWP = new NamaBadan();
                NamaBadan namaBadanUsaha = new NamaBadan();
                Kelurahan kel = new Kelurahan();
                Kecamatan kec = new Kecamatan();
                Kabupaten kab = new Kabupaten();
                String wrKabupaten = "";
                String wrKecamatan = "";
                String wrKelurahan = "";
                String wrBanjar = "";
                try{
                        namaBadanWP = PstNamaBadan.fetchExc(this.oidParent);
                        //get naba badan where parent id
                        Vector getNamaBadan = PstNamaBadan.list(0, 0, PstNamaBadan.fieldNames[PstNamaBadan.FLD_PARENT_ID]+"="+namaBadanWP.getOID(), "");
                        if(getNamaBadan.size()>0){
                            namaBadanUsaha = (NamaBadan) getNamaBadan.get(0);
//                            wrKabupaten = ""+PstKabupaten.fieldNames[PstKabupaten.FLD_ID_KABUPATEN]+"='"+namaBadanUsaha.getNbKabupaten()+"'";
                            wrKecamatan = ""+PstKecamatan.fieldNames[PstKecamatan.FLD_ID_KABUPATEN]+"="+namaBadanUsaha.getNbKabupaten()+"";
                        }
                        //namaBadanUsaha = PstNamaBadan.fetchExc(badanId);
                } catch(Exception ec) {
                    
                }
                
                Vector jns_key = new Vector(1,1);
                Vector jns_val = new Vector(1,1);
                jns_key.add("0");
                jns_val.add("-- Pilih --");
                Vector listjenis = PstJenisUsaha.list(0, 0, "", "");
                for (int i = 0; i<listjenis.size();i++){
                    JenisUsaha jenisUsaha = (JenisUsaha)listjenis.get(i);
                    jns_key.add(""+jenisUsaha.getNomer());
                    jns_val.add(""+jenisUsaha.getNama());
                }
                
                Vector kab_key = new Vector(1,1);
                Vector kab_val = new Vector(1,1);
                kab_key.add("0");
                kab_val.add("-- Pilih --");
                Vector listKab = PstKabupaten.list(0, 0, "", "");
                for (int i = 0; i<listKab.size();i++){
                    Kabupaten kabupaten = (Kabupaten)listKab.get(i);
                    kab_key.add(""+kabupaten.getOID());
                    kab_val.add(""+kabupaten.getNmKabupaten());
                }

                Vector kec_key = new Vector(1,1);
                Vector kec_val = new Vector(1,1);
                kec_key.add("0");
                kec_val.add("-- Pilih --");
                if(!wrKecamatan.equals("")){
                    Vector listKec = PstKecamatan.list(0, 0, ""+wrKecamatan, "");
                    for (int i = 0; i<listKec.size();i++){
                        Kecamatan kecamatan = (Kecamatan)listKec.get(i);
                        kec_key.add(""+kecamatan.getOID());
                        kec_val.add(""+kecamatan.getNmKecamatan());
                    }
                }

                Vector kel_key = new Vector(1,1);
                Vector kel_val = new Vector(1,1);
                kel_key.add("0");
                kel_val.add("-- Pilih --");
                if(!namaBadanUsaha.getNbKecamatan().equals("")){
                    wrKelurahan = ""+PstKelurahan.fieldNames[PstKelurahan.FLD_ID_KECAMATAN]+"="+namaBadanUsaha.getNbKecamatan()+"";
                    Vector listKel = PstKelurahan.list(0, 0, ""+wrKelurahan, "");
                    for (int i = 0; i<listKel.size();i++){
                        Kelurahan kelurahan = (Kelurahan)listKel.get(i);
                        kel_key.add(""+kelurahan.getOID());
                        kel_val.add(""+kelurahan.getNmKelurahan());
                    }
                }
                //banjar
                Vector ban_key = new Vector(1,1);
                Vector ban_val = new Vector(1,1);
                ban_key.add("0");
                ban_val.add("-- Pilih --");
                if(!namaBadanUsaha.getNbKelurahan().equals("") && !namaBadanUsaha.getNbKecamatan().equals("")){
                    String wrBanjars = ""+PstBanjar.fieldNames[PstBanjar.FLD_KD_KEL]+"="+namaBadanUsaha.getNbKelurahan()+" AND "
                        +PstBanjar.fieldNames[PstBanjar.FLD_KD_KEC]+"="+namaBadanUsaha.getNbKecamatan();
                    Vector listBan = PstBanjar.list(0, 0, ""+wrBanjars, "");
                    for (int i = 0; i<listBan.size();i++){
                        Banjar entBanjar = (Banjar)listBan.get(i);
                        ban_key.add(""+entBanjar.getOID());
                        ban_val.add(""+entBanjar.getNama_banjar());
                    }
                }
                
                
                
                Vector jens_usaha_key = new Vector(1,1);
                Vector jens_usaha_val = new Vector(1,1);
                jens_usaha_key.add("0");
                jens_usaha_val.add("-- Pilih --");
                jens_usaha_key.add("101");
                jens_usaha_val.add("Hotel");
                jens_usaha_key.add("102");
                jens_usaha_val.add("Restaurant");
                jens_usaha_key.add("103");
                jens_usaha_val.add("Rumah Makan");
                
                Vector status_usaha_key = new Vector(1,1);
                Vector status_usaha_val = new Vector(1,1);
                status_usaha_key.add("0");
                status_usaha_val.add("Aktif");
                status_usaha_key.add("1");
                status_usaha_val.add("Tidak Aktif");
                
                Vector subjns_key = new Vector(1,1);
                Vector subjns_val = new Vector(1,1);
                subjns_key.add("0");
                subjns_val.add("-- Pilih --");
                           
                
                
                //get jenis usaha
                                String data = "0";
                String usaha = "0";
                String tarif = "0.0";
                if (namaBadanWP.getNbJenisUsaha()!=""){
                    Vector listsubjenis = PstSubjenisusaha.list(0, 0, PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_NOMOR]+"="+namaBadanUsaha.getNbJenisUsaha()+"", "");
                    if(listsubjenis.size()>0){
                        Subjenisusaha subenisUsaha1 = (Subjenisusaha)listsubjenis.get(0);
                        data = String.valueOf(subenisUsaha1.getNomor());
                        usaha = String.valueOf(subenisUsaha1.getKd1());
                        if(namaBadanWP.getNbKDJenisWP().equals(""+AppSetting.TYPE_REPORT_PARKIR)){
                            tarif = "10";
                        }else if(namaBadanWP.getNbKDJenisWP().equals(""+AppSetting.TYPE_REPORT_PENERANGAN_JALAN)){
                            tarif = "8";
                        }else{
                            tarif = String.valueOf(subenisUsaha1.getTarif());
                        }

                        Vector listsubjenis2 = PstSubjenisusaha.list(0, 0, PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_KD1]+"="+subenisUsaha1.getKd1()+"", "");
                        for (int i = 0; i<listsubjenis2.size();i++){
                            Subjenisusaha subenisUsaha2 = (Subjenisusaha)listsubjenis2.get(i);
                            subjns_key.add(""+subenisUsaha2.getNomor());
                            subjns_val.add(""+subenisUsaha2.getNama());
                        }
                    }
                }else{
                    Vector listsubjenis1 = PstSubjenisusaha.list(0, 0,"", "");
                    for (int i = 0; i<listsubjenis1.size();i++){
                    Subjenisusaha subenisUsaha = (Subjenisusaha)listsubjenis1.get(i);
                    subjns_key.add(""+subenisUsaha.getNomor());
                    subjns_val.add(""+subenisUsaha.getNama());
                    }
                }
               
               String noNpwpd = "";
               if(!namaBadanUsaha.getNbNPWPD().equals("") && !namaBadanUsaha.getNbNPWPD().equals(null)){
                   noNpwpd = namaBadanUsaha.getNbNPWPD();
               } else {
                   noNpwpd = namaBadanWP.getNbNPWPD();
               }
               
               double Tarif = 0;
               if(namaBadanUsaha.getNbTarif() != 0){
                   Tarif = namaBadanUsaha.getNbTarif();
               } else {
                   Tarif = 10;
               }
                
                ABTJenis abtJenis = new ABTJenis();
                Vector abtjenis_key = new Vector(1,1);
                Vector abtjenis_val = new Vector(1,1);     
                Vector listabtjenis = PstABTJenis.list(0, 0, "", "");
                for (int i = 0; i<listabtjenis.size();i++){
                    abtJenis = (ABTJenis)listabtjenis.get(i);
                    abtjenis_key.add(""+abtJenis.getOID());
                    abtjenis_val.add(""+abtJenis.getAbtJenisNama());
                }
                
                //jenis pajak 
                Vector JnsPjk_key = new Vector(1,1);
                Vector JnsPjk_val = new Vector(1,1);
                JnsPjk_val.add("--- Pilih ---");
                JnsPjk_key.add("0");
                Vector GetJenisPajak = PstJenisPajak.list(0, 0, "", "");
                for (int i = 0; i <GetJenisPajak.size(); i++) {
                    JenisPajak entJenisPajak = (JenisPajak) GetJenisPajak.get(i);
                    JnsPjk_key.add(""+entJenisPajak.getOID());
                    JnsPjk_val.add(""+entJenisPajak.getNama());
                }
                
                //register status
                Vector reg_status_key = new Vector(1,1);
                Vector reg_status_val = new Vector(1,1);
                reg_status_val.add("Draft");
                reg_status_key.add("0");
                reg_status_val.add("Final");
                reg_status_key.add("1");
                
                //set tmt date
                String tmtDate = "";
                String tmtBefore = namaBadan.getTmt();
                if(tmtBefore==null){
                    tmtDate = "";
                }else{
                    SimpleDateFormat before = new SimpleDateFormat("yyyy-MM-dd");
                    Format after = new SimpleDateFormat("dd-MM-yyyy");
                    try {
                        Date dateBefore = before.parse(tmtBefore);
                        tmtDate = after.format(dateBefore);
                    } catch (ParseException ex) {
                        Logger.getLogger(NamaBadanChildAjax.class.getName()).log(Level.SEVERE, null, ex);
                    }
                }
                
                String display = "readonly";
                String jabatanVal = "";
                if(namaBadan.getNbKDJenisWP().equals(""+AppSetting.TYPE_REPORT_REKLAME)){
                    display = "";
                    jabatanVal = "value=\""+ namaBadanUsaha.getJabatan()+"\"";
                }
                
                returnData = "<div class=\"row\">"
                            + "<div class=\"col-xl-12\">"
                                + "<div class=\"card-body\">" +
                                    "<div class=\"form-row\">" +
                                        "<div class=\"col-md-6\">\n" +
                                            "<div class=\"form-group\">"+
                                                "<label class=\"control-label\">Jenis Pajak</label>" +
                                                ControlCombo.draw(FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_KODE_JENIS_WP],"", namaBadan.getNbKDJenisWP(), JnsPjk_key, JnsPjk_val, "onchange='createNpwpd()'", "form-control form-control-sm "+FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_KODE_JENIS_WP]+"") +
                                            "</div>"+
                        
                                            "<div class=\"form-group\">"+
                                                "<label class=\"control-label\">Nama Pemilik / Penanggung Jawab</label>" +
                                                "<input type=\"hidden\" id=\""+ FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_BADAN_ID] +"\" name=\""+ FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_BADAN_ID] +"\" class=\"span4\" value=\""+this.oidParent+"\">" +
                                                "<input type=\"hidden\" id=\""+ FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_PARENT_ID] +"\" name=\""+ FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_PARENT_ID] +"\" class=\"span4\" value=\""+ namaBadanUsaha.getOID() +"\">" +
                                                "<input type=\"text\" id=\""+ FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_NAMA] +"_WP\" name=\""+ FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_NAMA] +"\" class=\"form-control form-control-sm\" value=\""+ namaBadanWP.getNbNama() +"\" >" +// readonly=\"readonly\">" +
                                            "</div>"+
                        
                                            "<div class=\"form-group divjabatan\">"+
                                                "<label class=\"control-label\" >Jabatan</label>" +
                                                "<input type=\"text\" id=\""+ FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_JABATAN] +"\" name=\""+ FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_JABATAN] +"\" class=\"form-control form-control-sm\" "+jabatanVal+" "+display+">" +
                                            "</div>"+
                                            
                                             "<div class=\"form-group\">"+
                                                "<label class=\"control-label\" >Nama Wajib Pajak</label>" +
                                                "<input type=\"text\" id=\""+ FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_NAMA_BADAN] +"\" name=\""+ FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_NAMA_BADAN] +"\" class=\"form-control form-control-sm\" value=\""+ namaBadanUsaha.getNbNamaBadan()+"\" >" +
                                            "</div>"+
                        
                                            "<div class=\"form-group\">"+
                                                "<label class=\"control-label\" >Email</label>" +
                                                "<input type=\"text\" id=\""+ FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_EMAIL] +"\" name=\""+ FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_EMAIL] +"\" class=\"form-control form-control-sm\" value=\""+ namaBadanUsaha.getNemail()+"\" >" +
                                            "</div>"+
                        
                                            "<div class=\"form-group\">"+
                                                "<label class=\"control-label\" >No.Telepon/Hp</label>" +
                                                "<input type=\"text\" id=\""+ FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_NO_TELEPON] +"\" name=\""+ FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_NO_TELEPON] +"\" class=\"form-control form-control-sm\" value=\""+ namaBadanUsaha.getnNoTelepon()+"\" >" +
                                            "</div>"+
                        
                                            "<div class=\"form-group\">"+
                                                "<label class=\"control-label\" >Alamat Wp</label>" +
                                                "<input type=\"text\" id=\""+ FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_ALAMAT] +"\" name=\""+ FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_ALAMAT] +"\" class=\"form-control form-control-sm\" value=\""+ namaBadanWP.getNbAlamat()+"\" >" +
                                            "</div>"+
                        
                                            "<div class=\"form-group\">"+
                                                "<label class=\"control-label\" >Alamat Usaha</label>" +
                                                "<input type=\"text\" id=\""+ FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_ALAMAT_USAHA] +"\" name=\""+ FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_ALAMAT_USAHA] +"\" class=\"form-control form-control-sm\" value=\""+ namaBadanUsaha.getNbAlamatUsaha() +"\" >" +
                                            "</div>"+
                                            
                                             "<div class=\"form-group\">"+
                                                "<label class=\"control-label\" >Kabupaten</label>" +
                                                ControlCombo.draw(FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_KABUPATEN],"", namaBadanUsaha.getNbKabupaten() , kab_key, kab_val, "onchange='createNpwpd()'", "form-control form-control-sm") +
                                            "</div>"+
                        
                                            "<div class=\"form-group\">"+
                                                "<label class=\"control-label\" >Kecamatan</label>" +
                                                "<text class='ctrl_kec'>"+
                                                    ControlCombo.draw(FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_KECAMATAN],"", namaBadan.getNbKecamatan(), kec_key, kec_val, "onchange='createNpwpd()'", "form-control form-control-sm") +
                                                "</text>"+
                                            "</div>"+
                        
                                            "<div class=\"form-group\">"+
                                                "<label class=\"control-label\" >Kelurahan</label>" +
                                                "<text class='ctrl_kel'>"+
                                                    ControlCombo.draw(FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_KELURAHAN],"", namaBadan.getNbKelurahan(), kel_key, kel_val, "onchange='createNpwpd()'", "form-control form-control-sm") +
                                                "</text>"+
                                            "</div>"+
                        
                                            "<div class=\"form-group\">"+
                                                "<label class=\"control-label\" >Banjar</label>" +
                                                "<text class='ctrl_banjar'>"+
                                                    ControlCombo.draw(FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_BANJAR],"", namaBadan.getBanjar(), ban_key, ban_val, "", "form-control form-control-sm ctrl_banjar") +
                                                "</text>"+
                                            "</div>"+
                                        "</div>"+
                                        "<div class=\"col-md-6\">\n" +
                                            "<div class=\"form-group\">"+
                                                "<label class=\"control-label\" >No. NPWPD</label>" +
                                                "<input type=\"text\" readonly='readonly' id=\""+ FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_NPWPD] +"\" name=\""+ FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_NPWPD] +"\" class=\"form-control form-control-sm\" value=\""+ noNpwpd +"\">" +
                                            "</div>"+
                        
                                            "<div class=\"form-group\">"+
                                                "<label class=\"control-label\" >No. Ijin</label>" +
                                                "<input type=\"text\" id=\""+ FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_NO_IJIN] +"\" name=\""+ FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_NO_IJIN] +"\" class=\"form-control form-control-sm\" value=\""+ namaBadanWP.getNoIjin() +"\">" +
                                            "</div>"+
                                            "<div class=\"form-group\">"+
                                                "<label class=\"control-label\" >Tahun Beroprasi</label>" +
                                                "<input type=\"text\" id=\""+ FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_TAHUN_BEROPERASI] +"\" name=\""+ FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_TAHUN_BEROPERASI] +"\" class=\"form-control form-control-sm\" value=\""+ namaBadanUsaha.getTahunBeroperasi() +"\">" +
                                            "</div>"+
                        
                                            "<div class=\"form-group\">"+
                                                "<label class=\"control-label\" >Jenis Usaha</label>" +
                                                "<div class=\"form-row\">"+
                                                    "<div class=\"col-md-6\">\n" +
                                                        ControlCombo.draw(FrmSubjenisusaha.fieldNames[FrmSubjenisusaha.FRM_FIELD_NAMA],"", usaha, jns_key, jns_val, "onchange='jenisusaha()'", "form-control form-control-sm") +
                                                    "</div>"+
                                                    "<div class=\"col-md-6\">\n" +
                                                        ControlCombo.draw(FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_JENIS_USAHA],"",data, subjns_key, subjns_val, "onchange='subjenisusaha()'", "form-control form-control-sm") +
                                                    "</div>"+
                                                "</div>"+
                                            "</div>"+
                        
                                            "<div class=\"form-group\">"+
                                                "<label class=\"control-label\" >Tarif</label>" +
                                                "<input type='text' class='form-control form-control-sm' id='"+ FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_TARIF] +"' name='"+ FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_TARIF] +"' value='"+tarif+"' readonly='readonly'>" +
                                            "</div>"+
                                            
                                            "<div class=\"form-group divabttipe\">"+
                                                "<label class=\"control-label\" >ABT Tipe</label>" +
                                                ControlCombo.draw(FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_ABT_JENIS],"", ""+(namaBadanUsaha.getAbtJenisId()!=0 ? namaBadanUsaha.getAbtJenisId() : 0), abtjenis_key, abtjenis_val, "", "form-control form-control-sm") +
                                            "</div>"+
                        
                                            "<div class=\"form-group\">"+
                                                "<label class=\"control-label\" >Status Usaha</label>" +
                                                ControlCombo.draw(FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_STATUS_USAHA], "" , String.valueOf(namaBadanUsaha.getStatusUsaha()), status_usaha_key, status_usaha_val, "", "form-control form-control-sm") +
                                            "</div>"+
                        
                                            "<div class=\"form-group\">"+
                                                "<label class=\"control-label\" >Register Status</label>" +
                                                ControlCombo.draw(FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_REG_STATUS], "" , String.valueOf(namaBadanUsaha.getRegStatus()), reg_status_key, reg_status_val, "", "form-control form-control-sm "+FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_REG_STATUS]+"") +
                                            "</div>"+
                        
                                            "<div class=\"form-group\">"+
                                                "<label class=\"control-label\" >Tanggal Input</label>" +
                                                "<input type=\"date\" class='form-control form-control-sm' id=\""+FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_CREATE_DATE]+"\" name=\""+FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_CREATE_DATE] +"\" value='"+namaBadan.getCreateDate()+"' >" +
                                            "</div>"+
                                            
                                            "<div class=\"form-group\">"+
                                                "<label class=\"control-label\" >Tmt</label>" +
                                                "<input type=\"date\" class='form-control form-control-sm' id=\""+FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_TMT]+"\" name=\""+FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_TMT] +"\" value='"+namaBadan.getTmt()+"' >" +
                                            "</div>"+
                        
                                            "<div class=\"form-group\">"+
                                                "<label class=\"control-label\" >Keterangan</label>" +
                                                "<textarea id=\""+ FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_KETERANGAN] +"\" name=\""+ FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_KETERANGAN] +"\" class=\"form-control form-control-sm\" >"+namaBadanUsaha.getKeterangan()+"</textarea>" +
                                            "</div>"+
                                        "</div>"+
                                    "</div>";
                returnData +=    "</div>"
                            +"</div>"
                        + "</div>";
                response.getWriter().println(returnData);
            }
            
            if(iCommand == Command.LIST){
                
                returnData = ""+
"                                <div class=\"tabbable\" style=\"width: 100%;margin-left: 60px;\">\n" +
"                                    <div class=\"table-responsive\">\n" +
"                                        <table  class=\"example table table-striped table-bordered table-hover display\" id=\"tabledatalist\">\n" +
"                                            <thead>\n" +
"                                                <tr>\n" +
"                                                    <th>" +
                                                        "<input type=\"hidden\" id=\"getOid\" name=\"getOid\" class=\"span4\" value=\""+ this.oidParent +"\">" +
                                                        "NPWPD" +
                                                    "</th>\n"  +
"                                                    <th>Nama Usaha</th>\n" +
"                                                    <th>Email</th>\n" +
"                                                    <th>No. Telepon</th>\n" +
"                                                    <th>Alamat</th>\n" +
"                                                    <th>No. Ijin</th>\n" +
"                                                    <th>Jenis Usaha</th>\n" +
"                                                    <th>Status</th>\n" +
"                                                    <th>Keterangan</th>\n" +
"                                                    <th><input class=\"check\" type=\"checkbox\" id=\"status_all\" name=\"status_all\" value=\"\" size=\"20\">&nbsp;Aksi</th>\n" +
"                                                </tr>\n" +
"                                            </thead>\n" +
"                                        </table>\n" +
"                                    </div>\n" +
"                                </div>\n";
                
                response.getWriter().println(returnData);
            }
            
            if(iCommand == Command.SHOW_DROP_DOWN){
                String typeDropDown = FRMQueryString.requestString(request, "typeDropDown");
                String dropDown = "";
                if(typeDropDown.equals("101")){
                    //sysprope
                    String wrClauseJnsPajak = "";
                    String enablePhr = PstSystemProperty.getValueByName("ENABLE_PHR");
                    if(enablePhr.equals("1")){
                        wrClauseJnsPajak +=""+PstJenisPajak.fieldNames[PstJenisPajak.FLD_OID_JENIS]+" NOT IN("+AppSetting.TYPE_REPORT_PHR+")";
                    }
                    Vector JnsPjk_key = new Vector(1,1);
                    Vector JnsPjk_val = new Vector(1,1);
                    JnsPjk_val.add("Semua");
                    JnsPjk_key.add("0");
                    Vector GetJenisPajak = PstJenisPajak.list(0, 0, wrClauseJnsPajak, "");
                    for (int i = 0; i <GetJenisPajak.size(); i++) {
                        JenisPajak entJenisPajak = (JenisPajak) GetJenisPajak.get(i);
                        JnsPjk_key.add(""+entJenisPajak.getOID());
                        JnsPjk_val.add(""+entJenisPajak.getNama());
                    }
                    dropDown += ControlCombo.draw("srcJenisPajak","", namaBadan.getNbKDJenisWP(), JnsPjk_key, JnsPjk_val, "onchange='createNpwpd()' style='float: left;'", "form-control searchData");
                }else if(typeDropDown.equals("102")){
                    Vector kec_key = new Vector(1,1);
                    Vector kec_val = new Vector(1,1);
                    kec_key.add("0");
                    kec_val.add("-- Semua --");
                    Vector listKec = PstKecamatan.list(0, 0, "", "");
                    for (int i = 0; i<listKec.size();i++){
                        Kecamatan kecamatan = (Kecamatan)listKec.get(i);
                        kec_key.add(""+kecamatan.getOID());
                        kec_val.add(""+kecamatan.getNmKecamatan());
                    }
                    dropDown += ControlCombo.draw("srcKecamatan","", namaBadan.getNbKDJenisWP(), kec_key, kec_val, "onchange='createNpwpd()' style='float: left;'", "form-control searchData");
                }else if(typeDropDown.equals("103")){
                    int year = Calendar.getInstance().get(Calendar.YEAR);
                    int yearLimit = year - 5;
                    dropDown +="<option value='0'>--select--</option>";
                    for (int i = 2008; i<=year;i++){
                        dropDown +="<option value='"+i+"'>"+i+"</option>";
                    }
                }else if(typeDropDown.equals("kabupaten")){
                    Vector listKab = PstKabupaten.list(0, 0, "", "");
                    dropDown +="<option value='0'>--select--</option>";
                    for (int i = 0; i<listKab.size();i++){
                        Kabupaten kabupaten = (Kabupaten)listKab.get(i);
                        dropDown +="<option value='"+kabupaten.getOID()+"'>"+kabupaten.getNmKabupaten()+"</option>";
                    }
                }else if(typeDropDown.equals("kecamatan")){
                    long kabupaten = FRMQueryString.requestLong(request, "schkabupaten");
                    dropDown +="<option value='0'>--select--</option>";
                    if(kabupaten!=0){
                        String wrKecamatan = PstKecamatan.fieldNames[PstKecamatan.FLD_ID_KABUPATEN]+"="+kabupaten;
                        Vector listKec = PstKecamatan.list(0, 0, ""+wrKecamatan, "");
                        for (int i = 0; i<listKec.size();i++){
                            Kecamatan kecamatan = (Kecamatan)listKec.get(i);
                            dropDown +="<option value='"+kecamatan.getOID()+"'>"+kecamatan.getNmKecamatan()+"</option>";
                        }
                    }
                }else if(typeDropDown.equals("kelurahan")){
                    long kabupaten = FRMQueryString.requestLong(request, "schkecamatan");
                    dropDown +="<option value='0'>--select--</option>";
                    if(kabupaten!=0){
                        String wrKelurahan = ""+PstKelurahan.fieldNames[PstKelurahan.FLD_ID_KECAMATAN]+"="+kabupaten;
                        Vector listKel = PstKelurahan.list(0, 0, ""+wrKelurahan, "");
                        for (int i = 0; i<listKel.size();i++){
                            Kelurahan kelurahan = (Kelurahan)listKel.get(i);
                            dropDown +="<option value='"+kelurahan.getOID()+"'>"+kelurahan.getNmKelurahan()+"</option>";
                        }
                    }
                }
                response.getWriter().println(dropDown);
            }
    }
    public JSONObject subjenisusaha(String kode,String gettarif,long badanId,String typeLapor){
        String data  ="";
        JSONObject result = new JSONObject();
        JSONArray array = new JSONArray();
        JSONArray ja = new JSONArray();
        
        if (gettarif.equals("true")) {
            try {
                Vector listsubjenis = PstSubjenisusaha.list(0, 0, PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_NOMOR]+"="+kode+"", "");
                Subjenisusaha subenisUsaha = (Subjenisusaha)listsubjenis.get(0);
                data = ""+subenisUsaha.getTarif();
                
                NamaBadan namaBadanWP = new NamaBadan();
                if(badanId!=0){
                    namaBadanWP = PstNamaBadan.fetchExc(badanId);
                }
                
                if(namaBadanWP.getNbKDJenisWP().equals(""+AppSetting.TYPE_REPORT_PARKIR) || typeLapor.equals(""+AppSetting.TYPE_REPORT_PARKIR) || namaBadanWP.getNbKDJenisWP().equals(""+AppSetting.TYPE_REPORT_ABT) || typeLapor.equals(""+AppSetting.TYPE_REPORT_ABT)){
                    ja.put("10");
                }else if(namaBadanWP.getNbKDJenisWP().equals(""+AppSetting.TYPE_REPORT_PENERANGAN_JALAN) || typeLapor.equals(""+AppSetting.TYPE_REPORT_PENERANGAN_JALAN) ){
                    ja.put("8");
                }else{
                    ja.put(data);
                }
                array.put(ja);
            } catch (DBException ex) {
                Logger.getLogger(NamaBadanChildAjax.class.getName()).log(Level.SEVERE, null, ex);
            }
        }else{
            Vector listsubjenis = PstSubjenisusaha.list(0, 0, PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_KD1]+"="+kode+"", "");
            for (int i = 0; i<listsubjenis.size();i++){
                Subjenisusaha subenisUsaha = (Subjenisusaha)listsubjenis.get(i);
                data += "<option data-id='"+subenisUsaha.getTarif()+"' value='"+subenisUsaha.getNomor()+"'>"+subenisUsaha.getNama()+"</option>";
            }
            ja.put(data);
            array.put(ja);
        }
        
        try {
            result.put("iTotalRecords", array);
        } catch (JSONException ex) {
            Logger.getLogger(NamaBadanChildAjax.class.getName()).log(Level.SEVERE, null, ex);
        }
        
        return result;
    }
    
    /**
     * mengambil jumlah data user pada db
     * @param request
     * @param response
     * @param user -> get oid user yang login
     * @return 
     */
    public JSONObject listWP(HttpServletRequest request, HttpServletResponse response,String user){
        JSONObject result = new JSONObject();
        long jnsPajak = FRMQueryString.requestLong(request, "schJenisPajak");
        long tahun = FRMQueryString.requestLong(request, "schtahun");
        long schkabupaten = FRMQueryString.requestLong(request, "schkabupaten");
        long schkecamatan = FRMQueryString.requestLong(request, "schkecamatan");
        long schkelurahan = FRMQueryString.requestLong(request, "schkelurahan");
        long jnsUserPjk = FRMQueryString.requestLong(request, "jnsUserPjk");
        
        
        String namabadanas = "nmbadan";

        String[] cols = {
                            ""+namabadanas+"."+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NPWPD]+"", 
                            ""+namabadanas+"."+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NAMA_BADAN]+"",
                            ""+namabadanas+"."+PstNamaBadan.fieldNames[PstNamaBadan.FLD_ALAMAT]+"", 
                            ""+PstNamaBadan.fieldNames[PstNamaBadan.FLD_JENIS_USAHA]+"",
                            ""+PstNamaBadan.fieldNames[PstNamaBadan.FLD_KODE_JENIS_WP]+"",
                            ""+namabadanas+"."+PstNamaBadan.fieldNames[PstNamaBadan.FLD_STATUS_USAHA]+""
                        };

        int amount = 10;
        int start = 0;
        int col = 0;
        String dir = "asc";
        String sStart = request.getParameter("iDisplayStart");
        String sAmount = request.getParameter("iDisplayLength");
        String sCol = request.getParameter("iSortCol_0");
        String sdir = request.getParameter("sSortDir_0");
        this.searchTerm = request.getParameter("sSearch");
        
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
        this.colName = colName;
        this.dir = dir;
        this.start = start;
        this.colOrder = col;

        String whereClause = "";

        if (this.searchTerm == null){
            whereClause += " "+PstNamaBadan.fieldNames[PstNamaBadan.FLD_PARENT_ID]+"!= 0";                 
        }else{
            whereClause +=" ("+namabadanas+"."+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NPWPD]+" like '%"+this.searchTerm+"%'";
            whereClause +=" or "+namabadanas+"."+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NAMA_BADAN]+" like '%"+this.searchTerm+"%'";
            whereClause +=" or "+namabadanas+"."+PstNamaBadan.fieldNames[PstNamaBadan.FLD_ALAMAT]+" like '%"+this.searchTerm+"%'";
            whereClause +=" or jnsush."+PstJenisUsaha.fieldNames[PstJenisUsaha.FLD_NAMA]+" like '%"+this.searchTerm+"%'";
            whereClause +=" or pjk."+PstJenisPajak.fieldNames[PstJenisPajak.FLD_NAMA]+" like '%"+this.searchTerm+"%'";
            whereClause += ")";
            whereClause += " and "+PstNamaBadan.fieldNames[PstNamaBadan.FLD_PARENT_ID]+"!= 0";
        }
        
        String wrSearch = "";
        if(jnsPajak != 0){
            wrSearch +=" AND pjk."+PstJenisPajak.fieldNames[PstJenisPajak.FLD_OID_JENIS]+"="+jnsPajak+"";
        }
        if(tahun != 0){
            wrSearch +=" AND YEAR("+namabadanas+"."+PstNamaBadan.fieldNames[PstNamaBadan.FLD_CREATE_DATA]+")='"+tahun+"'";
        }
        if(schkabupaten !=0){
            wrSearch +=" AND "+namabadanas+"."+PstNamaBadan.fieldNames[PstNamaBadan.FLD_KABUPATEN]+"="+schkabupaten+"";
        }
        if(schkecamatan != 0){
            wrSearch +=" AND "+namabadanas+"."+PstNamaBadan.fieldNames[PstNamaBadan.FLD_KECAMATAN]+"="+schkecamatan+"";
        }
        if(schkelurahan != 0){
            wrSearch +=" AND "+namabadanas+"."+PstNamaBadan.fieldNames[PstNamaBadan.FLD_KELURAHAN]+"="+schkelurahan+"";
        }
        if(jnsUserPjk != 0){
            wrSearch +=" AND pjk."+PstJenisPajak.fieldNames[PstJenisPajak.FLD_OID_JENIS]+"="+jnsUserPjk+"";
        }
        
        whereClause +=" "+wrSearch;
        
        int total = -1;
        JSONArray listNamaBadan = PstNamaBadan.listNamaBadan(0,0, whereClause,"");//+ this.oidParent, "");
        total = listNamaBadan.length();

        try {
            result = getDataNamaBadan(total, request,user,whereClause);
        } catch(Exception ex){
            System.out.println(ex);
        }

       return result;
    }

    /**
     * mengambil data pada wp db
     * @param total -> jumlah data wp
     * @param request
     * @param user -> oid user yang login
     * @param whereClause
     * @return
     * @throws JSONException 
     */
    public JSONObject getDataNamaBadan(int total, HttpServletRequest request,String user,String whereClause) throws JSONException{

        int totalAfterFilter = total;
        JSONObject result = new JSONObject();
        JSONArray array = new JSONArray();
        String approot = request.getParameter("approot");
        NamaBadan namaBadan = new NamaBadan();
        String order ="";

        if (this.colOrder>=0){
            order += ""+colName+" "+dir+"";
        }

        JSONArray listNamaBadan = PstNamaBadan.listNamaBadan(start, amount,whereClause,order);//+ this.oidParent,order);
        
        for (int i = 0 ; i<listNamaBadan.length();i++){
            JSONObject data = (JSONObject) listNamaBadan.get(i);
            JSONArray ja = new JSONArray();

            try{
            ja.put(""+data.get("NPWPD"));
            ja.put(""+data.get("NAMABADAN"));
            ja.put(""+data.get("ALAMATUSAHA"));
            ja.put(""+data.get("JENISUSAHA"));
            ja.put(""+data.get("JENISPAJAK"));
            
            if(Integer.parseInt(""+data.get("STATUSUSAHA")) == 0){
                ja.put("Aktif");
            } else {
                ja.put("Tidak Aktif");
            }
            

          //  boolean isEsptpd = PstESPTPD.checkESPTDEXIST("NPWPD='"+viewAllSimpatda.getNpwpd()+" and MASA_PAJAK='"+indoMonth[Integer.parseInt(viewAllSimpatda.getMasaPajak())-1]+"' and TAHUN_PAJAK='"+viewAllSimpatda.getTahunPajak()+"'");
            /*if(namaBadan.getStatusUsaha() == 0){
                ja.put("Aktif");
            }else{
                ja.put("Tidak Aktif");
            }*/
            
            //register status
//            Vector reg_status_key = new Vector(1,1);
//            Vector reg_status_val = new Vector(1,1);
//            reg_status_val.add("Draft");
//            reg_status_key.add(namaBadan.getOID()+",0");
//            reg_status_val.add("Final");
//            reg_status_key.add(namaBadan.getOID()+",1");
            String BtnPrint = "";
            
            String check = "";
            check = "<button style='margin-left:10px;' class='btn btn-warning btnUbahBadan2 btn-sm' data-oid=\""+data.getString("PARENTID")+"\" data-id=\""+ this.oidParent +"\" data-action='edit' value=\""+data.getString("PARENTID")+"\"> Ubah</button>";//<div class='btn btn-danger btnUbahBadan' data-oid=\""+namaBadan.getOID()+"\" data-id=\""+ this.oidParent +"\" value=\""+ namaBadan.getOID() +"\" type='button'> Ubah</div>";//<button style=\"height:25px;margin-top: 5px\" class=\"btn btn-info btnUbahBadan\" value=\""+namaBadan.getOID()+"\" >Ubah</button>"; //"<input class=\"check\" type=\"checkbox\" id=\"status_"+i+"\" name=\"status_"+i+"\" value=\"'"+namaBadan.getOID()+"'\" size=\"10\">";
            
            String Detail = "<button class='btn btn-danger btnUbahBadan2' data-oid=\""+data.getString("PARENTID")+"\" data-id=\""+ this.oidParent +"\" data-action='detail' value=\""+data.getString("PARENTID")+"\"> Detail</button>";
            String ConBtnPrint = "<div class=\"dropdown\" style=\"float: left\">\n" +
                    "<button class='btn btn-success dropdown-toggle btn-sm' type=\"button\" id=\"menu1\" data-toggle=\"dropdown\" data-masa-pajak=\"\" data-tahun-pajak=\"\" data-npwpd=\"\" data-idbadan=\"\" data-kategori=\"404\" data-approot=\"/dTaxintegration\" data-lampiran=\"1\" role=\"presentation\">\n" +
                    "Print"+
                    "</button>\n"
                    +"<ul class=\"dropdown-menu \" role=\"menu\" aria-labelledby=\"menu1\" style=\"position: absolute;margin-top:-75%;margin-left:-350%\">\n";
//                    if (namaBadan.getNbKDJenisWP().equals(AppSetting.TYPE_REPORT_ABT)) {
//                        BtnPrint += ConBtnPrint+ "<li class='BtnPengukuhanAbt'>\n" +
//                        "               <a role=\"menuitem\" tabindex=\"-1\" style=\"cursor:pointer\">\n" +
//                        "               <button class=\"icon icon-print btnprint PrintSk\" data-typepajak='"+namaBadan.getNbKDJenisWP()+"' data-typesk='"+AppSetting.SK_PENGUKUHAN+"' value='"+namaBadan.getOID()+"'>Cetak Pengukuhan ABT</button></a>\n" +
//                        "           </li>\n";
//                        BtnPrint += "</ul></div>" ;
////                    }else   if (GetJenisPajak(namaBadan.getNbNPWPD()) == AppSetting.TYPE_REPORT_PARKIR) {
                    BtnPrint +=ConBtnPrint;
                    if (!data.getString("KODEPAJAK").equals(""+AppSetting.TYPE_REPORT_REKLAME+"")) {
                        BtnPrint +="<li class='BtnPengukuhanParkir'>\n" +
                                        "<a role=\"menuitem\" tabindex=\"-1\" style=\"cursor:pointer\">\n" +
                                        "<button class=\"icon icon-print btn btn-outline-success btn-sm btnprint PrintSk\" data-typepajak='"+data.getString("KODEPAJAK")+"' data-typesk='"+AppSetting.SK_PENGUKUHAN+"' value='"+data.getString("OIDBADAN")+"' style='border: none;'>Cetak Pengukuhan</button></a>\n" +
                                    "</li>\n";
                        if (!data.getString("KODEPAJAK").equals(""+AppSetting.TYPE_REPORT_ABT+"")) {
                            BtnPrint +="<li class='BtnPenunjukanParkir'>\n" +
                                            "<a role=\"menuitem\" tabindex=\"-1\" style=\"cursor:pointer\">\n" +
                                                "<button class=\"icon icon-print btn btn-outline-success btn-sm btnprint PrintSk\" data-typepajak='"+data.getString("KODEPAJAK")+"' data-typesk='"+AppSetting.SK_PENUNJUKAN+"' value='"+data.getString("OIDBADAN")+"' style='border: none;'>Cetak Penunjukan</button>"+
                                            "</a>\n" +
                                        "</li>\n";
                        }
                    }
                    BtnPrint +="<li class='BtnPengukuhanParkir'>\n" +
                                    "<a role=\"menuitem\" tabindex=\"-1\" style=\"cursor:pointer\">\n" +
                                        "<button class=\"icon icon-print btn btn-outline-success btn-sm btnprint PrintSk\" data-typepajak='"+data.getString("KODEPAJAK")+"' data-typesk='"+AppSetting.KARTU_PENGENALAN+"' value='"+data.getString("OIDBADAN")+"' style='border: none;'>Kartu Pengenalan</button>"+
                                    "</a>\n" +
                                "</li>\n";
                    BtnPrint += "</ul></div>" ;
                    
                    
            String btnDelete = "";
            btnDelete = "<button style='margin-left:10px;' class=\"btn btn-danger deleteWp btn-sm\" data-npwpd='"+data.getString("NPWPD")+"' value='"+data.getString("PARENTID")+"'>Hapus</button>";
            
            
            if(namaBadan.getRegStatus() == 1){
                ja.put("Final"+Detail+""+BtnPrint+""+btnDelete);
            }else{
                ja.put(""+check+""+BtnPrint+""+btnDelete);
            }
            array.put(ja);
            }catch(Exception ex){

        }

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
    
    public int GetJenisPajak(String Npwpd){
        int JnsPajak = 0;
        String JnsPajakTmp[] = Npwpd.split("");
        JnsPajak = Integer.valueOf(JnsPajakTmp[1]);
        
        return JnsPajak;
    }
    // <editor-fold defaultstate="collapsed" desc="HttpServlet methods. Click on the + sign on the left to edit the code.">
    
    /**
     * Handles the HTTP <code>GET</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        int iCommand = Integer.parseInt(request.getParameter("command"));
        this.oidParent = FRMQueryString.requestLong(request, "oidParent");
        if (iCommand==Command.LOAD){
            int table = Integer.parseInt(request.getParameter("table"));
            if (table==1){
                JSONObject result = new JSONObject();
                String user = request.getParameter("user");
                result = listWP(request, response,user);
                response.setContentType("application/json");
                response.setHeader("Cache-Control", "no-store");
                PrintWriter out = response.getWriter();
                out.print(result);
            }
        }else{
            processRequest(request, response);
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
