/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.dimata.wpupload.ajax;

import com.dimata.gui.jsp.ControlCombo;
import com.dimata.harisma.entity.masterdata.Kabupaten;
import com.dimata.harisma.entity.masterdata.Kecamatan;
import com.dimata.harisma.entity.masterdata.Kelurahan;
import com.dimata.harisma.entity.masterdata.Provinsi;
import com.dimata.harisma.entity.masterdata.PstHrBanjar;
import com.dimata.harisma.entity.masterdata.PstKabupaten;
import com.dimata.harisma.entity.masterdata.PstKecamatan;
import com.dimata.harisma.entity.masterdata.PstKelurahan;
import com.dimata.harisma.entity.masterdata.PstProvinsi;
import com.dimata.harisma.form.masterdata.CtrlHrBanjar;
import com.dimata.harisma.form.masterdata.CtrlKabupaten;
import com.dimata.harisma.form.masterdata.CtrlKecamatan;
import com.dimata.harisma.form.masterdata.CtrlKelurahan;
import com.dimata.harisma.form.masterdata.FrmHrBanjar;
import com.dimata.harisma.form.masterdata.FrmKabupaten;
import com.dimata.harisma.form.masterdata.FrmKecamatan;
import com.dimata.harisma.form.masterdata.FrmKelurahan;
import com.dimata.qdep.form.FRMQueryString;
import com.dimata.util.Command;
import com.dimata.webclient.AppSetting;
import com.dimata.wpupload.logoffice.log_office;
import java.io.IOException;
import java.io.PrintWriter;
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
 * @author made Wira
 */
//15 10 2019
public class WilayahAjax extends HttpServlet {
    
    //using search on list table
    
    private String searchTerm;
    private String colName;
    private int colOrder;
    private String dir;
    private int start;
    private int amount;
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
        int iCommand = FRMQueryString.requestCommand(request);//get action
        String action = FRMQueryString.requestString(request, "action");
        Long userId = FRMQueryString.requestLong(request, "userid");
        String url = request.getContextPath();
        
        PrintWriter out = response.getWriter();
        
        //massage staus respon
        JSONObject Obmassage = new JSONObject();
        JSONArray JsStatus = new JSONArray();
        JSONArray JsRespon = new JSONArray();
        String massage = "";
        CtrlKabupaten ctrlKabupaten = new CtrlKabupaten(request);
        CtrlKecamatan ctrlKecamatan = new CtrlKecamatan(request);
        CtrlKelurahan ctrlKelurahan = new CtrlKelurahan(request);
        int modul = FRMQueryString.requestInt(request, "modul");//action modul
        String DataHistory = FRMQueryString.requestString(request, "DataHistory");//action modul
        
        if (iCommand == Command.SAVE || iCommand == Command.EDIT) {
            long DataOid = FRMQueryString.requestLong(request, "DataOid");
            if (modul == Command.MOD_KABUPATEN) {//for modul kabupaten
                try {
                    String nama = FRMQueryString.requestString(request, FrmKabupaten.fieldNames[FrmKabupaten.FRM_FIELD_NM_KABUPATEN]);
                    String provinsi = FRMQueryString.requestString(request, FrmKabupaten.fieldNames[FrmKabupaten.FRM_FIELD_ID_PROPINSI]);
                    Kabupaten entChk = new Kabupaten();
                    Vector datachk = new Vector();
                    
                    if(DataOid != 0){entChk = PstKabupaten.fetchExc(DataOid);}
                    String wrCheck = PstKabupaten.fieldNames[PstKabupaten.FLD_NM_KABUPATEN]+"='"+nama+"'";
                           wrCheck+= " AND "+PstKabupaten.fieldNames[PstKabupaten.FLD_ID_PROPINSI]+"='"+provinsi+"'";
                           wrCheck+= " AND "+PstKabupaten.fieldNames[PstKabupaten.FLD_ID_KABUPATEN]+" !="+entChk.getOID();
                    datachk = PstKabupaten.list(0, 5, wrCheck, "");
                        
                    if(datachk.size() == 0){
                        ctrlKabupaten.action(Command.SAVE, DataOid, DataHistory);
                        String status = DataOid == 0 ? "Menambah" : "Mengubah";
                        if (ctrlKabupaten.getDataOid() !=0 ) {
                            JsRespon.put("Berhasil "+status+" Kabupaten");
                            JsStatus.put(Command.INSERT_SUCCES);
                        }else{
                            JsRespon.put("Gagal "+status+" Kabupaten");
                            JsStatus.put(0);
                        }
                    }else{
                        JsRespon.put("Data Sudah Ada");
                        JsStatus.put(0);
                    }
                } catch (Exception e) {
                    JsRespon.put(""+e.getMessage());
                    JsStatus.put(0);
                }
            }else if(modul == Command.MOD_KECAMATAN){//for modul kecamatan
                try {
                    String nama = FRMQueryString.requestString(request, FrmKecamatan.fieldNames[FrmKecamatan.FRM_FIELD_NM_KECAMATAN]);
                    String Kabu = FRMQueryString.requestString(request, FrmKecamatan.fieldNames[FrmKecamatan.FRM_FIELD_ID_KABUPATEN]);
                    Kecamatan entChk = new Kecamatan();
                    Vector datachk = new Vector();
                    
                    if(DataOid != 0){entChk = PstKecamatan.fetchExc(DataOid);}
                    String wrCheck = PstKecamatan.fieldNames[PstKecamatan.FLD_NM_KECAMATAN]+"='"+nama+"'";
                           wrCheck+= " AND "+PstKecamatan.fieldNames[PstKecamatan.FLD_ID_KABUPATEN]+"='"+Kabu+"'";
                           wrCheck+= " AND "+PstKecamatan.fieldNames[PstKecamatan.FLD_ID_KECAMATAN]+" !="+entChk.getOID();
                    datachk = PstKecamatan.list(0, 5, wrCheck, "");
                        
                    if(datachk.size() == 0){
                        ctrlKecamatan.action(Command.SAVE, DataOid, DataHistory);
                        String status = DataOid == 0 ? "Menambah" : "Mengubah";
                        if (ctrlKecamatan.getDataOid() !=0 ) {
                            JsRespon.put("Berhasil "+status+" Kecamatan");
                            JsStatus.put(Command.INSERT_SUCCES);
                        }else{
                            JsRespon.put("Gagal "+status+" Kecamatan");
                            JsStatus.put(0);
                        }
                    }else{
                        JsRespon.put("Data Sudah Ada");
                        JsStatus.put(0);
                    }
                } catch (Exception e) {
                    JsRespon.put(""+e.getMessage());
                    JsStatus.put(0);
                }
            }else if(modul == Command.MOD_KELURAHAN){//for modul kelurahan
                try {
                    ctrlKelurahan.action(Command.SAVE, DataOid, DataHistory);
                    String status = DataOid == 0 ? "Menambah" : "Mengubah";
                    if (ctrlKelurahan.getDataOid() !=0 ) {
                        JsRespon.put("Berhasil "+status+" Kelurahan");
                        JsStatus.put(Command.INSERT_SUCCES);
                    }else{
                        JsRespon.put("Gagal "+status+" Kelurahan");
                        JsStatus.put(0);
                    }
                    
                } catch (Exception e) {
                    JsRespon.put(""+e.getMessage());
                    JsStatus.put(0);
                }
            }else if(modul == 8004){
                try {
                    CtrlHrBanjar ctrlHrBanjar = new CtrlHrBanjar(request);
                    long idBanjar = FRMQueryString.requestLong(request, FrmHrBanjar.fieldNames[FrmHrBanjar.FRM_FIELD_ID_BANJAR]);
                    String kodeBanjar = FRMQueryString.requestString(request, FrmHrBanjar.fieldNames[FrmHrBanjar.FRM_FIELD_KD_BANJAR]);
                    String namaBanjar = FRMQueryString.requestString(request, FrmHrBanjar.fieldNames[FrmHrBanjar.FRM_FIELD_NAMA_BANJAR]);
                    
                    ctrlHrBanjar.action(Command.SAVE, idBanjar);
                    String status = idBanjar == 0 ? "Menambah" : "Mengubah";
                    if (ctrlHrBanjar.getoid() !=0 ) {
                        JsRespon.put("Berhasil "+status+" Banjar");
                        JsStatus.put(Command.INSERT_SUCCES);
                        
                        String ditail = "KOde Banjar : "+kodeBanjar+" | Nama Banjar : "+namaBanjar;
                        String urlaction = url+""+AppSetting.MASTER_FOLDER+"/master_data/master-banjar.jsp";
                        log_office logSysHistory = new log_office();
                        if(idBanjar !=0){
                            logSysHistory.updatetLog(ctrlHrBanjar.getoid(), ditail, PstHrBanjar.TBL_HR_BANJAR , "", urlaction, userId);
                        }else{
                            logSysHistory.insertLog(ctrlHrBanjar.getoid(), ditail, PstHrBanjar.TBL_HR_BANJAR , "", urlaction, userId);
                        }
                    }else{
                        JsRespon.put("Gagal "+status+" Banjar");
                        JsStatus.put(0);
                    }
                    
                } catch (Exception e) {
                    JsRespon.put(""+e.getMessage());
                    JsStatus.put(0);
                }
            }else{
                JsRespon.put("ACTION NOT FOUND");
                JsStatus.put(0);
            }
            
            try {
                Obmassage.put("massage", JsRespon);
                Obmassage.put("status", JsStatus);
            } catch (JSONException ex) {
                Logger.getLogger(WilayahAjax.class.getName()).log(Level.SEVERE, null, ex);
            }
            out.print(Obmassage);
        }
        
        //delete action
        if (iCommand == Command.DELETE) {
            long DataOid = FRMQueryString.requestLong(request, "DataOid");
            if (modul == Command.MOD_KABUPATEN) {//for modul kabupaten
                ctrlKabupaten.action(iCommand, DataOid ,DataHistory);
                if (ctrlKabupaten.getDataOid() !=0 ) {
                    JsRespon.put(ctrlKabupaten.getMessage());
                    JsStatus.put(Command.DELETE_SUCCES);
                }else{
                    JsRespon.put(ctrlKabupaten.getMessage());
                    JsStatus.put(0);
                }

                try {
                    Obmassage.put("massage", JsRespon);
                    Obmassage.put("status", JsStatus);
                } catch (JSONException ex) {
                    Logger.getLogger(WilayahAjax.class.getName()).log(Level.SEVERE, null, ex);
                }
            }else if(modul == Command.MOD_KECAMATAN){//for modul kecamatan
                ctrlKecamatan.action(iCommand, DataOid, DataHistory);
                if (ctrlKecamatan.getDataOid() !=0 ) {
                    JsRespon.put(ctrlKecamatan.getMessage());
                    JsStatus.put(Command.DELETE_SUCCES);
                }else{
                    JsRespon.put(ctrlKecamatan.getMessage());
                    JsStatus.put(0);
                }

                try {
                    Obmassage.put("massage", JsRespon);
                    Obmassage.put("status", JsStatus);
                } catch (JSONException ex) {
                    Logger.getLogger(WilayahAjax.class.getName()).log(Level.SEVERE, null, ex);
                }
            }else if(modul == Command.MOD_KELURAHAN){//for modul kelurahan
                CtrlHrBanjar ctrlHrBanjar = new CtrlHrBanjar(request);
                ctrlHrBanjar.action(modul, 0);
                
                if (ctrlKelurahan.getDataOid() !=0 ) {
                    JsRespon.put(ctrlKelurahan.getMessage());
                    JsStatus.put(Command.DELETE_SUCCES);
                    
                    String kode = FRMQueryString.requestString(request, FrmHrBanjar.fieldNames[FrmHrBanjar.FRM_FIELD_KD_BANJAR]);
                    String nama = FRMQueryString.requestString(request, FrmHrBanjar.fieldNames[FrmHrBanjar.FRM_FIELD_NAMA_BANJAR]);
                    String ditail = "Kode Banjar : " + kode + " |Nama Banjar : " + nama + "";
                    String urlaction = url+""+AppSetting.MASTER_FOLDER+"/master_data/master-banjar.jsp";
                    log_office logSysHistory = new log_office();
                    logSysHistory.insertLog(ctrlHrBanjar.getoid(), ditail, PstHrBanjar.TBL_HR_BANJAR, "", urlaction, userId);
                    
                }else{
                    JsRespon.put(ctrlKelurahan.getMessage());
                    JsStatus.put(0);
                }

                try {
                    Obmassage.put("massage", JsRespon);
                    Obmassage.put("status", JsStatus);
                } catch (JSONException ex) {
                    Logger.getLogger(WilayahAjax.class.getName()).log(Level.SEVERE, null, ex);
                }
            }else if(modul == 8004){//for modul banjar
                long oidBnajar = FRMQueryString.requestLong(request,"oidbanjar");
                String kodeBanjar = FRMQueryString.requestString(request, FrmHrBanjar.fieldNames[FrmHrBanjar.FRM_FIELD_KD_BANJAR]);
                String namaBanjar = FRMQueryString.requestString(request, FrmHrBanjar.fieldNames[FrmHrBanjar.FRM_FIELD_NAMA_BANJAR]);
                
                CtrlHrBanjar ctrlHrBanjar = new CtrlHrBanjar(request);
                ctrlHrBanjar.action(Command.DELETE, oidBnajar);
                if (ctrlHrBanjar.getoid()!=0 ) {
                    JsRespon.put(ctrlHrBanjar.getMessage());
                    JsStatus.put(Command.DELETE_SUCCES);
                    
                    String ditail = "KOde Banjar : "+kodeBanjar+" | Nama Banjar : "+namaBanjar;
                    String urlaction = url+""+AppSetting.MASTER_FOLDER+"/master_data/master-banjar.jsp";
                    log_office logSysHistory = new log_office();
                    logSysHistory.deleteLog(ctrlHrBanjar.getoid(), ditail, PstHrBanjar.TBL_HR_BANJAR , "", urlaction, userId);
                }else{
                    JsRespon.put(ctrlHrBanjar.getMessage());
                    JsStatus.put(0);
                }

                try {
                    Obmassage.put("massage", JsRespon);
                    Obmassage.put("status", JsStatus);
                } catch (JSONException ex) {
                    Logger.getLogger(WilayahAjax.class.getName()).log(Level.SEVERE, null, ex);
                }
            }
            
            out.print(Obmassage);
        }
        
        //show modal
        if(iCommand == Command.SHOW_MODAL ){
            String showModal = "";
            long DataOid = FRMQueryString.requestLong(request, "DataOid");
            
            if (modul == Command.MOD_KABUPATEN) {//for modul kabupaten
                //get provinsi data
                Vector Prop_val = new Vector(1,1);
                Vector Prop_key = new Vector(1,1);
                Prop_val.add("--- Pilih ---");
                Prop_key.add("0");
                Vector getProvinsi = PstProvinsi.list(0, 0, "", "");
                for (int i = 0; i <getProvinsi.size(); i++) {
                    Provinsi entProvinsi = (Provinsi) getProvinsi.get(i);
                    Prop_key.add(""+entProvinsi.getOID());
                    Prop_val.add(""+entProvinsi.getNmProvinsi());
                }

                //if action edit
                Kabupaten entkaKabupaten = new Kabupaten();
                if(DataOid != 0){
                    PstKabupaten pstKabupaten = new PstKabupaten();
                    String WhereKab = PstKabupaten.fieldNames[PstKabupaten.FLD_ID_KABUPATEN]+"="+DataOid;
                    Vector getKabupaten = pstKabupaten.list(0, 0, WhereKab, "");
                    if (getKabupaten.size()>0) {
                        entkaKabupaten = (Kabupaten) getKabupaten.get(0);
                    }
                }
                showModal   +=""
                    +   "<div class=\"row\">\n" +
                            "<div class=\"col-xl-12\">\n" +
                                "<div class=\"card-body\">\n" +
                                    "<div class=\"form-row\">\n" +
                                        "<div class=\"col-md-4\">\n" +
                                            "<div class=\"form-group\">\n" +
                                                "<label class=\"control-label\">Kode Kabupaten</label>\n" +
                                                "<input type=\"hidden\" value='"+entkaKabupaten.getOID()+"' id='"+FrmKabupaten.fieldNames[FrmKabupaten.FRM_FIELD_ID_KABUPATEN]+"' name='"+FrmKabupaten.fieldNames[FrmKabupaten.FRM_FIELD_ID_KABUPATEN]+"' class=\"form-control form-control-sm searchPayment ui-autocomplete-input\" > \n" +
                                                "<input TYPE='TEXT' id='"+FrmKabupaten.fieldNames[FrmKabupaten.FRM_FIELD_KD_KABUPATEN]+"'  NAME='"+FrmKabupaten.fieldNames[FrmKabupaten.FRM_FIELD_KD_KABUPATEN]+"' class='form-control' VALUE='"+entkaKabupaten.getKdKabupaten()+"'> \n" +
                                            "</div>\n" +
                                        "</div>\n" +
                                        "<div class=\"col-md-4\">\n" +
                                            "<div class=\"form-group\">\n" +
                                                "<label class=\"control-label\">Nama Kabupaten</label>\n" +
                                                "<input TYPE='TEXT' id='"+FrmKabupaten.fieldNames[FrmKabupaten.FRM_FIELD_NM_KABUPATEN]+"'  NAME='"+FrmKabupaten.fieldNames[FrmKabupaten.FRM_FIELD_NM_KABUPATEN]+"' class='form-control' VALUE='"+entkaKabupaten.getNmKabupaten()+"'> \n" +
                                            "</div>\n" +
                                        "</div>\n" +
                                        "<div class=\"col-md-4\">\n" +
                                            "<div class=\"form-group\">\n" +
                                                "<label class=\"control-label\">Provinsi</label>\n" +
                                                ControlCombo.draw(FrmKabupaten.fieldNames[FrmKabupaten.FRM_FIELD_ID_PROPINSI],"",""+entkaKabupaten.getIdPropinsi() , Prop_key, Prop_val, "", "form-control")+
                                            "</div>\n" +
                                        "</div>\n" +
                                    "</div>\n" +
                                "</div>\n" +
                            "</div>\n" +
                        "</div>";
            }else if(modul == Command.MOD_KECAMATAN){//for modul kecamatan
                //get Kabupaten data
                Vector Kab_val = new Vector(1,1);
                Vector Kab_key = new Vector(1,1);
                Kab_val.add("--- Pilih ---");
                Kab_key.add("0");
                Vector getKabupaten = PstKabupaten.list(0, 0, "", "");
                for (int i = 0; i <getKabupaten.size(); i++) {
                    Kabupaten entkaKabupaten = (Kabupaten) getKabupaten.get(i);
                    Kab_key.add(""+entkaKabupaten.getOID());
                    Kab_val.add(""+entkaKabupaten.getNmKabupaten());
                }
                
                //if action edit
                Kecamatan entKecamatan = new Kecamatan();
                if(DataOid != 0){
                    PstKecamatan pstKecamatan = new PstKecamatan();
                    String WhereKec = PstKecamatan.fieldNames[PstKecamatan.FLD_ID_KECAMATAN]+"="+DataOid;
                    Vector getKecamatan = pstKecamatan.list(0, 0, WhereKec, "");
                    if (getKabupaten.size()>0) {
                        entKecamatan = (Kecamatan) getKecamatan.get(0);
                    }
                }
                
                showModal   +=""
                    +   "<div class=\"row\">\n" +
                            "<div class=\"col-xl-12\">\n" +
                                "<div class=\"card-body\">\n" +
                                    "<div class=\"form-row\">\n" +
                                        "<div class=\"col-md-4\">\n" +
                                            "<div class=\"form-group\">\n" +
                                                "<label class=\"control-label\">Kode Kecamatan</label>\n" +
                                                "<input TYPE='hidden' id='"+FrmKecamatan.fieldNames[FrmKecamatan.FRM_FIELD_ID_KECAMATAN]+"' NAME='"+FrmKecamatan.fieldNames[FrmKecamatan.FRM_FIELD_ID_KECAMATAN]+"' class='span4' VALUE='"+entKecamatan.getOID()+"'> \n" +
                                                "<input TYPE='TEXT' id='"+FrmKecamatan.fieldNames[FrmKecamatan.FRM_FIELD_KD_KECAMATAN]+"'  NAME='"+FrmKecamatan.fieldNames[FrmKecamatan.FRM_FIELD_KD_KECAMATAN]+"' class='form-control' VALUE='"+entKecamatan.getKdKecamatan()+"'> \n" +
                                            "</div>\n" +
                                        "</div>\n" +
                                        "<div class=\"col-md-4\">\n" +
                                            "<div class=\"form-group\">\n" +
                                                "<label class=\"control-label\">Nama Kecamatan</label>\n" +
                                                "<input TYPE='TEXT' id='"+FrmKecamatan.fieldNames[FrmKecamatan.FRM_FIELD_NM_KECAMATAN]+"'  NAME='"+FrmKecamatan.fieldNames[FrmKecamatan.FRM_FIELD_NM_KECAMATAN]+"' class='form-control' VALUE='"+entKecamatan.getNmKecamatan()+"'> \n" +
                                            "</div>\n" +
                                        "</div>\n" +
                                        "<div class=\"col-md-4\">\n" +
                                            "<div class=\"form-group\">\n" +
                                                "<label class=\"control-label\">Kabupaten</label>\n" +
                                                ControlCombo.draw(FrmKecamatan.fieldNames[FrmKecamatan.FRM_FIELD_ID_KABUPATEN],"",""+entKecamatan.getIdKabupaten(), Kab_key, Kab_val, "", "form-control")+
                                            "</div>\n" +
                                        "</div>\n" +
                                    "</div>\n" +
                                "</div>\n" +
                            "</div>\n" +
                        "</div>";
            }else if(modul == Command.MOD_KELURAHAN){//for modul kelurahan
                 //get Kabupaten data
                Vector Kec_val = new Vector(1,1);
                Vector Kec_key = new Vector(1,1);
                Kec_val.add("--- Pilih ---");
                Kec_key.add("0");
                String orderBy = PstKecamatan.fieldNames[PstKecamatan.FLD_NM_KECAMATAN]+" ASC";
                Vector getKecamatan = PstKecamatan.list(0, 0, "", orderBy);
                for (int i = 0; i <getKecamatan.size(); i++) {
                    Kecamatan entKecamatan = (Kecamatan) getKecamatan.get(i);
                    Kec_key.add(""+entKecamatan.getOID());
                    Kec_val.add(""+entKecamatan.getNmKecamatan());
                }
                
                //if action edit
                Kelurahan entKelurahan = new Kelurahan();
                if(DataOid != 0){
                    PstKelurahan pstKelurahan = new PstKelurahan();
                    String WhereKel = PstKelurahan.fieldNames[PstKelurahan.FLD_ID_KELURAHAN]+"="+DataOid;
                    Vector getKelurahan = pstKelurahan.list(0, 0, WhereKel, "");
                    if (getKelurahan.size()>0) {
                        entKelurahan = (Kelurahan) getKelurahan.get(0);
                    }
                }
                
//                showModal = "<div class='form-horizontal'> \n" +
//"                                    <div class='control-group'> \n" +
//"                                        <label class='control-label' FOR='"+FrmKelurahan.fieldNames[FrmKelurahan.FRM_FIELD_KD_KELURAHAN]+"' >Kode Kelurahan</label> \n" +
//"                                        <div class='controls'> \n" +
//"                                            <input TYPE='hidden' id='"+FrmKelurahan.fieldNames[FrmKelurahan.FRM_FIELD_ID_KELURAHAN]+"' NAME='"+FrmKelurahan.fieldNames[FrmKelurahan.FRM_FIELD_ID_KELURAHAN]+"' class='span4' VALUE='"+entKelurahan.getOID()+"'> \n" +
//"                                            <input TYPE='TEXT' id='"+FrmKelurahan.fieldNames[FrmKelurahan.FRM_FIELD_KD_KELURAHAN]+"'  NAME='"+FrmKelurahan.fieldNames[FrmKelurahan.FRM_FIELD_KD_KELURAHAN]+"' class='span4' VALUE='"+entKelurahan.getKdKelurahan()+"'> \n" +
//"                                        </div> \n" +
//"                                    </div>\n" +
//"                                     <div class='control-group'> \n" +
//"                                        <label class='control-label' FOR='"+FrmKelurahan.fieldNames[FrmKelurahan.FRM_FIELD_NM_KELURAHAN]+"' >Nama Kelurahan</label> \n" +
//"                                        <div class='controls'> \n" +
//"                                            <input TYPE='TEXT' id='"+FrmKelurahan.fieldNames[FrmKelurahan.FRM_FIELD_NM_KELURAHAN]+"'  NAME='"+FrmKelurahan.fieldNames[FrmKelurahan.FRM_FIELD_NM_KELURAHAN]+"' class='span4' VALUE='"+entKelurahan.getNmKelurahan()+"'> \n" +
//"                                        </div> \n" +
//"                                    </div>\n" +
//"                                     <div class='control-group'> \n" +
//"                                        <label class='control-label' FOR='"+FrmKelurahan.fieldNames[FrmKelurahan.FRM_FIELD_ID_KECAMATAN]+"' >Kecamatan</label> \n" +
//"                                        <div class='controls'> \n" +
//                                               ControlCombo.draw(FrmKelurahan.fieldNames[FrmKelurahan.FRM_FIELD_ID_KECAMATAN],"",""+entKelurahan.getIdKecamatan(), Kec_key, Kec_val, "", "form-control")+
//"                                        </div> \n" +
//"                                    </div>\n" +
//"                                 </div>";
                showModal   +=""
                    +   "<div class=\"row\">\n" +
                            "<div class=\"col-xl-12\">\n" +
                                "<div class=\"card-body\">\n" +
                                    "<div class=\"form-row\">\n" +
                                        "<div class=\"col-md-4\">\n" +
                                            "<div class=\"form-group\">\n" +
                                                "<label class=\"control-label\">Kode Kelurahan</label>\n" +
                                                "<input TYPE='hidden' id='"+FrmKelurahan.fieldNames[FrmKelurahan.FRM_FIELD_ID_KELURAHAN]+"' NAME='"+FrmKelurahan.fieldNames[FrmKelurahan.FRM_FIELD_ID_KELURAHAN]+"' class='form-control' VALUE='"+entKelurahan.getOID()+"'> \n" +
                                                "<input TYPE='TEXT' id='"+FrmKelurahan.fieldNames[FrmKelurahan.FRM_FIELD_KD_KELURAHAN]+"'  NAME='"+FrmKelurahan.fieldNames[FrmKelurahan.FRM_FIELD_KD_KELURAHAN]+"' class='form-control' VALUE='"+entKelurahan.getKdKelurahan()+"'> \n" +
                                            "</div>\n" +
                                        "</div>\n" +
                                        "<div class=\"col-md-4\">\n" +
                                            "<div class=\"form-group\">\n" +
                                                "<label class=\"control-label\">Nama Kelurahan</label>\n" +
                                                "<input TYPE='TEXT' id='"+FrmKelurahan.fieldNames[FrmKelurahan.FRM_FIELD_NM_KELURAHAN]+"'  NAME='"+FrmKelurahan.fieldNames[FrmKelurahan.FRM_FIELD_NM_KELURAHAN]+"' class='form-control' VALUE='"+entKelurahan.getNmKelurahan()+"'> \n" +
                                            "</div>\n" +
                                        "</div>\n" +
                                        "<div class=\"col-md-4\">\n" +
                                            "<div class=\"form-group\">\n" +
                                                "<label class=\"control-label\">Kecamatan</label>\n" +
                                                ControlCombo.draw(FrmKelurahan.fieldNames[FrmKelurahan.FRM_FIELD_ID_KECAMATAN],"",""+entKelurahan.getIdKecamatan(), Kec_key, Kec_val, "", "form-control")+
                                            "</div>\n" +
                                        "</div>\n" +
                                    "</div>\n" +
                                "</div>\n" +
                            "</div>\n" +
                        "</div>";
            }else if(modul == 8004){//for modul banjar
                long OidBanjar = FRMQueryString.requestLong(request, "OidBanjar");
                
                try {
                    JSONObject data = new JSONObject();
                    String getData = PstHrBanjar.fieldNames[PstHrBanjar.FLD_ID_BANJAR]+"="+OidBanjar;
                    JSONArray list = PstHrBanjar.listJoin(0, 0, getData, "");
                    if(list.length()>0){
                        data = (JSONObject) list.get(0);
                    }
                     //get Kabupaten data
                    Vector kab_val = new Vector(1,1);
                    Vector kab_key = new Vector(1,1);
                    kab_val.add("--- Pilih ---");
                    kab_key.add("0");
                    Vector getKab = PstKabupaten.list(0, 0, "", "");
                    for (int i = 0; i <getKab.size(); i++) {
                        Kabupaten entkaKabupaten = (Kabupaten) getKab.get(i);
                        kab_key.add(""+entkaKabupaten.getOID());
                        kab_val.add(""+entkaKabupaten.getNmKabupaten());
                    }
                    
                    Vector Kec_val = new Vector(1,1);
                    Vector Kec_key = new Vector(1,1);
                    Kec_val.add("--- Pilih ---");
                    Kec_key.add("0");
                    
                    Vector Kel_val = new Vector(1,1);
                    Vector Kel_key = new Vector(1,1);
                    Kel_val.add("--- Pilih ---");
                    Kel_key.add("0");
                    
                    if(OidBanjar !=0){
                        String getKec = PstKecamatan.fieldNames[PstKecamatan.FLD_ID_KABUPATEN]+"="+data.getString("ID_KAB");
                        Vector keca = PstKecamatan.list(0, 0,getKec,"");
                        for (int i =0 ; i<keca.size();i++){
                            Kecamatan entKecamatan = (Kecamatan) keca.get(i);
                            Kec_key.add(""+entKecamatan.getOID());
                            Kec_val.add(""+entKecamatan.getNmKecamatan());
                        }
                        
                        Kel_val.add("--- Pilih ---");
                        Kel_key.add("0");
                        String getKel = PstKelurahan.fieldNames[PstKelurahan.FLD_ID_KECAMATAN]+"="+data.getString("ID_KEC");
                        Vector geyKel = PstKelurahan.list(0, 0, getKel, "");
                        for (int i = 0; i <geyKel.size(); i++) {
                            Kelurahan entkKelurahan = (Kelurahan) geyKel.get(i);
                            Kel_key.add(""+entkKelurahan.getOID());
                            Kel_val.add(""+entkKelurahan.getNmKelurahan());
                        }
                    }
                    Vector list_val = new Vector(1,1);
                    Vector list_key = new Vector(1,1);
                    list_val.add("--- Pilih ---");
                    list_key.add("0");

                    showModal   +=""
                        +   "<div class=\"row\">\n" +
                                "<div class=\"col-xl-12\">\n" +
                                    "<div class=\"card-body\">\n" +
                                        "<div class=\"form-row\">\n" +
                                            "<div class=\"col-md-4\">\n" +
                                                "<div class=\"form-group\">\n" +
                                                    "<label class=\"control-label\">Kabupaten</label>\n" +
                                                    ControlCombo.draw("ADD_KABUPATEN","",""+(OidBanjar != 0 ? data.getString("ID_KAB") : ""), kab_key, kab_val, "", "form-control")+
                                                "</div>\n" +
                                            "</div>\n" +
                                            "<div class=\"col-md-4\">\n" +
                                                "<div class=\"form-group\">\n" +
                                                    "<label class=\"control-label\">Kecamatan</label>\n" +
                                                    ControlCombo.draw("ADD_KECAMATAN","",""+(OidBanjar != 0 ? data.getString("ID_KEC") : ""), Kec_key, Kec_val, "", "form-control")+
                                                "</div>\n" +
                                            "</div>\n" +
                                            "<div class=\"col-md-4\">\n" +
                                                "<div class=\"form-group\">\n" +
                                                    "<label class=\"control-label\">Kelurahan</label>\n" +
                                                    ControlCombo.draw(FrmHrBanjar.fieldNames[FrmHrBanjar.FRM_FIELD_ID_KELURAHAN],"",""+""+(OidBanjar != 0 ? data.getString("ID_KEL") : ""), Kel_key, Kel_val, "", "form-control")+
                                                "</div>\n" +
                                            "</div>\n" +
                                        "</div>\n" +
                                        "<div class=\"form-row\">\n" +
                                            "<div class=\"col-md-4\">\n" +
                                                "<div class=\"form-group\">\n" +
                                                    "<label class=\"control-label\">Kode Banjar</label>\n" +
                                                    "<input TYPE='hidden' id='"+FrmHrBanjar.fieldNames[FrmHrBanjar.FRM_FIELD_ID_BANJAR]+"' NAME='"+FrmHrBanjar.fieldNames[FrmHrBanjar.FRM_FIELD_ID_BANJAR]+"' class='form-control' VALUE='"+(OidBanjar != 0 ? data.getString("ID_BANJAR") : "")+"'> \n" +
                                                    "<input TYPE='TEXT' id='"+FrmHrBanjar.fieldNames[FrmHrBanjar.FRM_FIELD_KD_BANJAR]+"'  NAME='"+FrmHrBanjar.fieldNames[FrmHrBanjar.FRM_FIELD_KD_BANJAR]+"' class='form-control' VALUE='"+(OidBanjar != 0 ? data.getString("KD_BANJAR") : "")+"' readonly> \n" +
                                                "</div>\n" +
                                            "</div>\n" +
                                            "<div class=\"col-md-4\">\n" +
                                                "<div class=\"form-group\">\n" +
                                                    "<label class=\"control-label\">Nama Banjar</label>\n" +
                                                    "<input TYPE='TEXT' id='"+FrmHrBanjar.fieldNames[FrmHrBanjar.FRM_FIELD_NAMA_BANJAR]+"'  NAME='"+FrmHrBanjar.fieldNames[FrmHrBanjar.FRM_FIELD_NAMA_BANJAR]+"' class='form-control' VALUE='"+(OidBanjar != 0 ? data.getString("NAMA_BANJAR") : "")+"'> \n" +
                                                "</div>\n" +
                                            "</div>\n" +
                                        "</div>\n" +
                                    "</div>\n" +
                                "</div>\n" +
                            "</div>";
                } catch (Exception e) {
                    showModal = e.getMessage();
                }
                
            }
            out.print(showModal);
        }
        
        if(iCommand == Command.LIST){
            JSONObject Jrespon = new JSONObject();
            String msgStatus = "";
            String dataHtml = "";
            if(action.equals("drpProvinsi")){
                String data = "";
                try {
                    String orderby = ""+PstProvinsi.fieldNames[PstProvinsi.FLD_NM_PROVINSI]+" ASC";
                    Vector provinsi = PstProvinsi.list(0, 0,"",orderby);
                    for (int i =0 ; i<provinsi.size();i++){
                        Provinsi list = (Provinsi) provinsi.get(i);
                        data += "<option value='"+list.getOID()+"'>"+list.getNmProvinsi()+"</option>";
                    }
                    
                    dataHtml = data;
                    msgStatus = "success";
                } catch (Exception e) {
                    dataHtml = ""+e.getMessage();
                    msgStatus = "error";
                }
            }else if(action.equals("drpKabupaten")){
                String data = "";
                try {
                    String orderby = ""+PstKabupaten.fieldNames[PstKabupaten.FLD_NM_KABUPATEN]+" ASC";
                    Vector kabu = PstKabupaten.list(0, 0,"",orderby);
                    for (int i =0 ; i<kabu.size();i++){
                        Kabupaten list = (Kabupaten) kabu.get(i);
                        data += "<option value='"+list.getOID()+"'>"+list.getNmKabupaten()+"</option>";
                    }
                    
                    dataHtml = data;
                    msgStatus = "success";
                } catch (Exception e) {
                    dataHtml = ""+e.getMessage();
                    msgStatus = "error";
                }
            }else if(action.equals("drpKecamatan")){
                Long kdkab = FRMQueryString.requestLong(request, "kdkab");
                String wrData = "";
                if(kdkab!=0){
                    wrData = PstKecamatan.fieldNames[PstKecamatan.FLD_ID_KABUPATEN]+"="+kdkab;
                }
                String data = "";
                try {
                    String orderby = ""+PstKecamatan.fieldNames[PstKecamatan.FLD_NM_KECAMATAN]+" ASC";
                    Vector keca = PstKecamatan.list(0, 0,wrData,orderby);
                    for (int i =0 ; i<keca.size();i++){
                        Kecamatan list = (Kecamatan) keca.get(i);
                        data += "<option value='"+list.getOID()+"'>"+list.getNmKecamatan()+"</option>";
                    }
                    
                    dataHtml = data;
                    msgStatus = "success";
                } catch (Exception e) {
                    dataHtml = ""+e.getMessage();
                    msgStatus = "error";
                }
            }else if(action.equals("schKelurahan")){
                Long kdkab = FRMQueryString.requestLong(request, "kdkab");
                Long kdKec = FRMQueryString.requestLong(request, "kdkec");
                String wrData = " 1=1 ";
                if(kdKec!=0){
                    wrData +=" AND "+PstKelurahan.TBL_HR_KELURAHAN+"."+PstKelurahan.fieldNames[PstKelurahan.FLD_ID_KECAMATAN]+" = '"+kdKec+"'";
                }
                if(kdkab!=0){
                    wrData +=" AND "+PstKecamatan.TBL_HR_KECAMATAN+"."+PstKecamatan.fieldNames[PstKecamatan.FLD_ID_KABUPATEN]+" = '"+kdkab+"'";
                }
                String data = "";
                try {
                    String orderby = ""+PstKelurahan.fieldNames[PstKelurahan.FLD_KD_KELURAHAN]+" ASC";
                    Vector kel = PstKelurahan.listJoinCtm(0, 0,wrData,orderby);
                    for (int i =0 ; i<kel.size();i++){
                        Kelurahan list = (Kelurahan) kel.get(i);
                        data += "<option value='"+list.getOID()+"'>"+list.getNmKelurahan()+"</option>";
                    }
                    
                    dataHtml = data;
                    msgStatus = "success";
                } catch (Exception e) {
                    dataHtml = ""+e.getMessage();
                    msgStatus = "error";
                }
            }else if(action.equals("getkodebanjar")){
                Long idKelurahan = FRMQueryString.requestLong(request, FrmHrBanjar.fieldNames[FrmHrBanjar.FRM_FIELD_ID_KELURAHAN]);
                
                String wrClause = "banjar.`"+PstHrBanjar.fieldNames[PstHrBanjar.FLD_ID_KELURAHAN]+"` = "+idKelurahan;
                String order = ""+PstHrBanjar.fieldNames[PstHrBanjar.FLD_ID_BANJAR]+" DESC";
                int Kode = PstHrBanjar.getKode(0, 1, wrClause, order);
                String[] data = String.valueOf(Kode).split("");
                if(data.length <3){
                    dataHtml = "0"+(Kode+1);
                }else{
                    dataHtml = ""+(Kode+1);
                }
            }else{
                dataHtml = "ACTION NOT'T FOUND";
                msgStatus = "error";
            }
            
            try {
                Jrespon.put("htmldata", dataHtml);
                Jrespon.put("status", msgStatus);
            } catch (JSONException e) {
            }
            response.getWriter().print(Jrespon);
        }
    }
   
    
    //load kabupaten
    public JSONObject listKabupaten(HttpServletRequest request, HttpServletResponse response,String user){
        JSONObject result = new JSONObject();
        long schprovinsi = FRMQueryString.requestLong(request, "schprovinsi");
                
        String[] cols = {
                            ""+PstKabupaten.fieldNames[PstKabupaten.FLD_KD_KABUPATEN]+"", 
                            ""+PstKabupaten.fieldNames[PstKabupaten.FLD_NM_KABUPATEN]+"", 
                            ""+PstKabupaten.fieldNames[PstKabupaten.FLD_ID_PROPINSI]+""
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

        String whereClause = "";
        
        if (this.searchTerm == null){
            whereClause += "";                  
        }else{
            whereClause +=" ("+PstKabupaten.fieldNames[PstKabupaten.FLD_KD_KABUPATEN]+" like '%"+this.searchTerm+"%'";
            whereClause +=" OR "+PstKabupaten.fieldNames[PstKabupaten.FLD_NM_KABUPATEN]+" like '%"+this.searchTerm+"%'";
            whereClause +=" OR "+PstKabupaten.fieldNames[PstKabupaten.FLD_ID_PROPINSI]+" like '%"+this.searchTerm+"%'";
            whereClause += ")";
        }
        
        if(schprovinsi != 0){
            whereClause +=" AND "+PstKabupaten.fieldNames[PstKabupaten.FLD_ID_PROPINSI]+" = '"+schprovinsi+"'";
        }

        int total = -1;
        Vector listKab = PstKabupaten.list(0,0, whereClause,"");
        total = listKab.size();
        String colName = cols[col];
        this.amount = amount;
        this.searchTerm = request.getParameter("sSearch");
        this.colName = colName;
        this.dir = dir;
        this.start = start;
        this.colOrder = col;

        try {
            result = getDataKab(total, request,whereClause);
        } catch(Exception ex){
            System.out.println(ex);
        }

       return result;
    }

    public JSONObject getDataKab(int total, HttpServletRequest request,String whereClause) throws JSONException{

        int totalAfterFilter = total;
        JSONObject result = new JSONObject();
        JSONArray array = new JSONArray();
        String approot = request.getParameter("approot");
        Kabupaten entKabupaten = new Kabupaten();
        String order ="";

        if (this.colOrder>=0){
            order += ""+PstKabupaten.TBL_HR_KABUPATEN+"."+colName+" "+dir+"";
        }

        Vector listKab = PstKabupaten.list(start, amount,whereClause,order);

        for (int i =0 ; i<=listKab.size()-1;i++){
            entKabupaten = (Kabupaten) listKab.get(i);
            JSONArray ja = new JSONArray();

            try{
                ja.put(entKabupaten.getKdKabupaten());
                ja.put(entKabupaten.getNmKabupaten());
                
                //get provindi
                String WhereProp = PstProvinsi.fieldNames[PstProvinsi.FLD_ID_PROVINSI]+"="+entKabupaten.getIdPropinsi();
                Vector getProp = PstProvinsi.list(0, 0, WhereProp, "");
                if (getProp.size()>0) {
                    Provinsi enProvinsi = (Provinsi) getProp.get(0);
                    ja.put(enProvinsi.getNmProvinsi());
                }else{
                    ja.put("Data Tidak Relevan");
                }
                
                String Button = "<button style=\"margin-left: 0px\" type=\"button\" value='"+entKabupaten.getOID()+"' class=\"btn btn-warning pull-left btnTbhKabupaten\" id=\"btnTbhKabupaten\">Edit</button>&nbsp;&nbsp;"+
                                "<button style=\"margin-left: 0px\" type=\"button\" value='"+entKabupaten.getOID()+"' class=\"btn btn-danger pull-left btnDelKab\" id=\"btnDelKab\">Delete</button>";
                ja.put(Button);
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
    //end load kabupaten
    
    //load kecamatan
    public JSONObject listkecamatan(HttpServletRequest request, HttpServletResponse response,String user){
        JSONObject result = new JSONObject();
        long schKabupaten = FRMQueryString.requestLong(request, "schKabupaten");

        String[] cols = {
                            ""+PstKecamatan.fieldNames[PstKecamatan.FLD_ID_KECAMATAN]+"", 
                            ""+PstKecamatan.fieldNames[PstKecamatan.FLD_NM_KECAMATAN]+"", 
                            ""+PstKecamatan.fieldNames[PstKecamatan.FLD_ID_KABUPATEN]+""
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

        String whereClause = "";
        
        if (this.searchTerm == null){
            whereClause += "";                  
        }else{
            whereClause +=" ("+PstKecamatan.fieldNames[PstKecamatan.FLD_ID_KECAMATAN]+" like '%"+this.searchTerm+"%'";
            whereClause +=" OR "+PstKecamatan.fieldNames[PstKecamatan.FLD_NM_KECAMATAN]+" like '%"+this.searchTerm+"%'";
            whereClause +=" OR "+PstKecamatan.fieldNames[PstKecamatan.FLD_ID_KABUPATEN]+" like '%"+this.searchTerm+"%'";
            whereClause += ")";
        }
        
        if(schKabupaten!=0){
            whereClause +=" AND "+PstKecamatan.fieldNames[PstKecamatan.FLD_ID_KABUPATEN]+" = "+schKabupaten+"";
        }
        
        int total = -1;
        Vector listKec = PstKecamatan.list(0,0, whereClause,"");
        total = listKec.size();

        try {
            result = getDataKec(total, request,whereClause);
        } catch(Exception ex){
            System.out.println(ex);
        }

       return result;
    }

    public JSONObject getDataKec(int total, HttpServletRequest request,String whereClause) throws JSONException{

        int totalAfterFilter = total;
        JSONObject result = new JSONObject();
        JSONArray array = new JSONArray();
        String approot = request.getParameter("approot");
        Kecamatan entKecamatan = new Kecamatan();
        String order ="";

        if (this.colOrder>=0){
            order += ""+PstKecamatan.TBL_HR_KECAMATAN+"."+colName+" "+dir+"";
        }

        Vector listKec = PstKecamatan.list(start, amount,whereClause,order);

        for (int i =0 ; i<=listKec.size()-1;i++){
            entKecamatan = (Kecamatan) listKec.get(i);
            JSONArray ja = new JSONArray();

            try{
                ja.put(entKecamatan.getKdKecamatan());
                ja.put(entKecamatan.getNmKecamatan());
                
                //get provindi
                String WhereKab = PstKabupaten.fieldNames[PstKabupaten.FLD_ID_KABUPATEN]+"="+entKecamatan.getIdKabupaten();
                Vector getKab = PstKabupaten.list(0, 0, WhereKab, "");
                if (getKab.size()>0) {
                    Kabupaten entKabupaten = (Kabupaten) getKab.get(0);
                    ja.put(entKabupaten.getNmKabupaten());
                }else{
                    ja.put("Data Tidak Relevan");
                }
                
                String Button = "<button style=\"margin-left: 0px\" type=\"button\" value='"+entKecamatan.getOID()+"' class=\"btn btn-warning pull-left btnTbhKecamatan\" id=\"btnTbhKecamatan\">Edit</button>"+
                                "&nbsp;&nbsp;<button style=\"margin-left: 0px\" type=\"button\" value='"+entKecamatan.getOID()+"' class=\"btn btn-danger pull-left btnDelKec\" id=\"btnDelKec\">Delete</button>";
                ja.put(Button);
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
    //end load kecamatan
    
    //load kelurahan
    public JSONObject listkelurahan(HttpServletRequest request, HttpServletResponse response,String user){
        JSONObject result = new JSONObject();
        long kabupaten = FRMQueryString.requestLong(request, "schKabupaten");
        long kecamatan = FRMQueryString.requestLong(request, "schkecamatan");

        String[] cols = {""+PstKelurahan.fieldNames[PstKelurahan.FLD_KD_KELURAHAN]+"", 
                         ""+PstKelurahan.fieldNames[PstKelurahan.FLD_NM_KELURAHAN]+"", 
                         ""+PstKelurahan.fieldNames[PstKelurahan.FLD_ID_KECAMATAN]+"", 
                         "ACTION"};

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

        whereClause = "";
        if (this.searchTerm == null){
            whereClause += "";                  
        }else{
            whereClause +=" ("+PstKelurahan.TBL_HR_KELURAHAN+"."+PstKelurahan.fieldNames[PstKelurahan.FLD_KD_KELURAHAN]+" like '%"+this.searchTerm+"%'";
            whereClause +=" OR "+PstKelurahan.TBL_HR_KELURAHAN+"."+PstKelurahan.fieldNames[PstKelurahan.FLD_NM_KELURAHAN]+" like '%"+this.searchTerm+"%'";
            whereClause +=" OR "+PstKelurahan.TBL_HR_KELURAHAN+"."+PstKelurahan.fieldNames[PstKelurahan.FLD_ID_KECAMATAN]+" like '%"+this.searchTerm+"%'";
            whereClause += ")";
        }
        
        if(kecamatan!=0){
            whereClause +=" AND "+PstKelurahan.TBL_HR_KELURAHAN+"."+PstKelurahan.fieldNames[PstKelurahan.FLD_ID_KECAMATAN]+" = '"+kecamatan+"'";
        }
        
        if(kabupaten!=0){
            whereClause +=" AND "+PstKecamatan.TBL_HR_KECAMATAN+"."+PstKecamatan.fieldNames[PstKecamatan.FLD_ID_KABUPATEN]+" = '"+kabupaten+"'";
        }

        int total = -1;
        Vector listKel = PstKelurahan.listJoinCtm(0,0, whereClause,"");
        total = listKel.size();

        try {
            result = getDataKel(total, request,whereClause);
        } catch(Exception ex){
            System.out.println(ex);
        }

       return result;
    }

    public JSONObject getDataKel(int total, HttpServletRequest request,String whereClause) throws JSONException{

        int totalAfterFilter = total;
        JSONObject result = new JSONObject();
        JSONArray array = new JSONArray();
        String approot = request.getParameter("approot");
        Kelurahan entKelurahan = new Kelurahan();
        String order ="";

        if (this.colOrder>=0){
            order += ""+PstKelurahan.TBL_HR_KELURAHAN+"."+colName+" "+dir+"";
        }

        Vector listKel = PstKelurahan.listJoinCtm(start, amount,whereClause,order);

        for (int i =0 ; i<=listKel.size()-1;i++){
            entKelurahan = (Kelurahan) listKel.get(i);
            JSONArray ja = new JSONArray();

            try{
                ja.put(entKelurahan.getKdKelurahan());
                ja.put(entKelurahan.getNmKelurahan());
                ja.put(entKelurahan.getNmKecamatan());
                
                String Button ="<button style=\"margin-right: 10px\" type=\"button\" value='"+entKelurahan.getOID()+"' class=\"btn btn-warning pull-left btnTbhKelurahan\" id=\"btnTbhKelurahan\">Edit</button>"
                        + "<button style=\"margin-left: 0px\" type=\"button\" value='"+entKelurahan.getOID()+"' class=\"btn btn-danger pull-left btnDelKel\" id=\"btnDelKel\">Delete</button>";
                ja.put(Button);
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
    
    public JSONObject listbanjar(HttpServletRequest request, HttpServletResponse response,String user){
        JSONObject result = new JSONObject();
        long kabupaten = FRMQueryString.requestLong(request, "schKabupaten");
        long kecamatan = FRMQueryString.requestLong(request, "schkecamatan");
        long keluarahan = FRMQueryString.requestLong(request, "schKelurahan");

        String[] cols = {
                            "banjar."+PstHrBanjar.fieldNames[PstHrBanjar.FLD_KD_BANJAR]+"", 
                            "banjar."+PstHrBanjar.fieldNames[PstHrBanjar.FLD_NAMA_BANJAR]+"", 
                            "kel."+PstKelurahan.fieldNames[PstKelurahan.FLD_NM_KELURAHAN]+"", 
                            "kec."+PstKecamatan.fieldNames[PstKecamatan.FLD_NM_KECAMATAN]+"",
                            "kab."+PstKabupaten.fieldNames[PstKabupaten.FLD_NM_KABUPATEN]+""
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
        
        String whereClause = "";

        whereClause = "";
        if (this.searchTerm == null){
            whereClause += "";                  
        }else{
            whereClause +=" (banjar."+PstHrBanjar.fieldNames[PstHrBanjar.FLD_KD_BANJAR]+" like '%"+this.searchTerm+"%'";
            whereClause +=" OR banjar."+PstHrBanjar.fieldNames[PstHrBanjar.FLD_NAMA_BANJAR]+" like '%"+this.searchTerm+"%'";
            whereClause +=" OR kel."+PstKelurahan.fieldNames[PstKelurahan.FLD_NM_KELURAHAN]+" like '%"+this.searchTerm+"%'";
            whereClause +=" OR kec."+PstKecamatan.fieldNames[PstKecamatan.FLD_NM_KECAMATAN]+" like '%"+this.searchTerm+"%'";
            whereClause +=" OR kab."+PstKabupaten.fieldNames[PstKabupaten.FLD_NM_KABUPATEN]+" like '%"+this.searchTerm+"%'";
            whereClause += ")";
        }
        
        if(kecamatan!=0){
            whereClause +=" AND kec."+PstKecamatan.fieldNames[PstKecamatan.FLD_ID_KECAMATAN]+" = '"+kecamatan+"'";
        }
        if(kabupaten!=0){
            whereClause +=" AND kab."+PstKabupaten.fieldNames[PstKabupaten.FLD_ID_KABUPATEN]+" = '"+kabupaten+"'";
        }
        if(keluarahan!=0){
            whereClause +=" AND kel."+PstKelurahan.fieldNames[PstKelurahan.FLD_ID_KELURAHAN]+" = '"+keluarahan+"'";
        }

        int total = -1;
        JSONArray listBanjar = PstHrBanjar.listJoin(0,0, whereClause,"");
        total = listBanjar.length();

        try {
            result = getbanjar(total, request,whereClause);
        } catch(Exception ex){
            System.out.println(ex);
        }

       return result;
    }

    public JSONObject getbanjar(int total, HttpServletRequest request,String whereClause) throws JSONException{

        int totalAfterFilter = total;
        JSONObject result = new JSONObject();
        JSONArray array = new JSONArray();
        String approot = request.getParameter("approot");
        JSONObject data = new JSONObject();
        String order ="";

        if (this.colOrder>=0){
            order += colName+" "+dir+"";
        }

        JSONArray listBanjar = PstHrBanjar.listJoin(start, amount,whereClause,order);

        for (int i =0 ; i<=listBanjar.length()-1;i++){
            data = (JSONObject) listBanjar.get(i);
            JSONArray ja = new JSONArray();

            try{
                ja.put(data.getString("KD_BANJAR"));
                ja.put(data.getString("NAMA_BANJAR"));
                ja.put(data.getString("NAMA_KEL"));
                ja.put(data.getString("NAMA_KEC"));
                ja.put(data.getString("NAMA_KAB"));
                
                String Button ="<button style=\"margin-right: 10px\" type=\"button\" value='"+data.getString("ID_BANJAR")+"' class=\"btn btn-warning pull-left btntbhbanjar\" id=\"btntbhbanjar\">Edit</button>"
                        + "<button style=\"margin-left: 0px\" type=\"button\" value='"+data.getString("ID_BANJAR")+"' class=\"btn btn-danger pull-left btndelBanjar\" id=\"btndelBanjar\">Delete</button>";
                ja.put(Button);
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
    //end load kelurahan
    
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
        processRequest(request, response);
        int iCommand = Integer.parseInt(request.getParameter("command"));
        if (iCommand==Command.LOAD){
            int table = Integer.parseInt(request.getParameter("table"));
            if (table == 1){
                //load kabupaten
                JSONObject result = new JSONObject();
                String user = request.getParameter("user");
                result = listKabupaten(request, response,user);
                response.setContentType("application/json");
                response.setHeader("Cache-Control", "no-store");
                PrintWriter out = response.getWriter();
                out.print(result);
            }else if (table == 2){
                //load kecamatan
                JSONObject result = new JSONObject();
                String user = request.getParameter("user");
                result = listkecamatan(request, response,user);
                response.setContentType("application/json");
                response.setHeader("Cache-Control", "no-store");
                PrintWriter out = response.getWriter();
                out.print(result);
            }else if (table == 3){
                //load kelurahan
                JSONObject result = new JSONObject();
                String user = request.getParameter("user");
                result = listkelurahan(request, response,user);
                response.setContentType("application/json");
                response.setHeader("Cache-Control", "no-store");
                PrintWriter out = response.getWriter();
                out.print(result);
            }else if (table == 4){
                //load kelurahan
                JSONObject result = new JSONObject();
                String user = request.getParameter("user");
                result = listbanjar(request, response,user);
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
