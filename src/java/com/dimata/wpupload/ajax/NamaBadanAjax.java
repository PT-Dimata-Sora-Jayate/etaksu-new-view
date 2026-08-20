/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.dimata.wpupload.ajax;

import com.dimata.abt_pdam.entity.jenisPajak.JenisPajak;
import com.dimata.abt_pdam.entity.jenisPajak.PstJenisPajak;
import com.dimata.gui.jsp.ControlCombo;
import com.dimata.gui.jsp.ControlLine;
import com.dimata.harisma.entity.masterdata.Kabupaten;
import com.dimata.harisma.entity.masterdata.Kecamatan;
import com.dimata.harisma.entity.masterdata.Kelurahan;
import com.dimata.harisma.entity.masterdata.PstKabupaten;
import com.dimata.harisma.entity.masterdata.PstKecamatan;
import com.dimata.harisma.entity.masterdata.PstKelurahan;
import com.dimata.qdep.form.FRMMessage;
import com.dimata.qdep.form.FRMQueryString;
import com.dimata.common.entity.system.PstSystemProperty;
import com.dimata.common.entity.system.SystemProperty;
import com.dimata.harisma.entity.masterdata.HrBanjar;
import com.dimata.harisma.entity.masterdata.PstHrBanjar;
import com.dimata.qdep.db.DBException;
import com.dimata.util.Command;
import com.dimata.wpupload.entity.esptpd.PstViewNpwpd;
import com.dimata.wpupload.entity.esptpd.ViewNpwpd;
import com.dimata.wpupload.entity.wpnamabadan.NamaBadan;
import com.dimata.wpupload.entity.wpnamabadan.PstNamaBadan;
import com.dimata.wpupload.form.wpnamabadan.CtrlNamaBadan;
import com.dimata.wpupload.form.wpnamabadan.FrmNamaBadan;
import com.dimata.wpupload.logoffice.log_office;
import java.io.IOException;
import java.io.PrintWriter;
import java.text.DecimalFormat;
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
public class NamaBadanAjax extends HttpServlet {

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
        
            int iCommand = FRMQueryString.requestCommand(request);
            long badanId = FRMQueryString.requestLong(request, "badanId");
            long oidChild = FRMQueryString.requestLong(request, "oidChild");
            long kabId = FRMQueryString.requestLong(request, "kabId");
            long kecId = FRMQueryString.requestLong(request, "kecId");
            HttpSession session = request.getSession();
            String approot = FRMQueryString.requestString(request, "approot");
            String user = FRMQueryString.requestString(request,"username");
            String userid = FRMQueryString.requestString(request,"userid");
            String typein = FRMQueryString.requestString(request,"typein");
            JSONObject msgaction = new JSONObject();
            /*
            if(iCommand == Command.SAVE && badanId != 0){
                iCommand = Command.EDIT;
            }
            */
            
            //massage action status
            JSONObject Omassage = new JSONObject();
            JSONArray Amassage = new JSONArray();
            JSONArray Arespon = new JSONArray();
            
            String msgString = "";
            int iErrCode = FRMMessage.NONE;
        
            CtrlNamaBadan ctrlNamaBadan = new CtrlNamaBadan(request);
            ControlLine ctrLine = new ControlLine();
            
            if (iCommand == Command.SAVE) {
                //save parent
                try {
                iErrCode = ctrlNamaBadan.action(iCommand, badanId,user,userid,"WajipPajak","newdata",0);
                    //save child
                    if(iCommand == Command.SAVE || iCommand == Command.EDIT){
                        iErrCode = ctrlNamaBadan.action(iCommand, oidChild,user,userid,"NamaBadan","newdata",ctrlNamaBadan.getOid());
                        try {
                            msgaction.put("msgaction", ctrlNamaBadan.getMessage());
                        } catch (JSONException ex) {
                            Logger.getLogger(NamaBadanAjax.class.getName()).log(Level.SEVERE, null, ex);
                            msgaction.put("msgaction", ex);
                        }
                    }
                } catch (Exception ex) {
                    try {
                        Logger.getLogger(NamaBadanAjax.class.getName()).log(Level.SEVERE, null, ex);
                        msgaction.put("msgaction", ex);
                    } catch (JSONException ex1) {
                        Logger.getLogger(NamaBadanAjax.class.getName()).log(Level.SEVERE, null, ex1);
                    }
                }
                response.getWriter().print(msgaction);
            }
            
            FrmNamaBadan frmNamaBadan = ctrlNamaBadan.getForm();
            
            NamaBadan namaBadan = ctrlNamaBadan.getNamaBadan();
            msgString = ctrlNamaBadan.getMessage();
            
            String returnData ="";
            
            //CHANGE REG STATUS 
            if(iCommand == Command.CHANGE_REG_STATUS){
                NamaBadan namaBadanWP = new NamaBadan();
                NamaBadan namaBadanUsaha = new NamaBadan();
                String regStatusVal = FRMQueryString.requestString(request,"regStatusVal");
                String DRegStatus[] = regStatusVal.split(",");
                String Dthistory = FRMQueryString.requestString(request,"Dthistory");
                String userAction[] = Dthistory.split(",");
                 
                try {
                    //get oid child on parent
                    namaBadanWP = PstNamaBadan.fetchExc(Long.valueOf(DRegStatus[0]));
                    //update child
                    namaBadanWP.setRegStatus(Integer.valueOf(DRegStatus[1]));
                    PstNamaBadan.updateExcRegStatus(namaBadanWP,Long.valueOf(DRegStatus[0]));
                    //get naba badan where parent id
                    Vector getNamaBadan = PstNamaBadan.list(0, 0, PstNamaBadan.fieldNames[PstNamaBadan.FLD_PARENT_ID]+"="+namaBadanWP.getParentId(), "");
                    if(getNamaBadan.size()>0){
                        namaBadanUsaha = (NamaBadan) getNamaBadan.get(0);
                    }
                    //update parent
                    namaBadanUsaha.setRegStatus(Integer.valueOf(DRegStatus[1]));
                    PstNamaBadan.updateExcRegStatus(namaBadanUsaha,namaBadanUsaha.getParentId());
                    
                        String ditail = "";
                        String urlaction = "";

                        urlaction = "http://localhost:8080//NamaBadanAjax?command="+Command.CHANGE_REG_STATUS+"";
                        ditail = "Npwpd="+namaBadanWP.getNbNPWPD()+" | old_status="+namaBadanWP.getRegStatus()+"|new_status=1";
                        log_office logSysHistory = new log_office();
                        logSysHistory.updatetLog(namaBadanWP.getOID(), ditail, "view_nama_badan", userAction[0], urlaction, Long.parseLong(userAction[1]));
                    
                    Amassage.put(Command.UPDATE_SUCCES);
                    Arespon.put("Berhasil Di Ubah");
                } catch (DBException ex) {
                    Logger.getLogger(NamaBadanAjax.class.getName()).log(Level.SEVERE, null, ex);
                    Amassage.put(String.valueOf(ex));
                }
                
                //set error and data
                try {
                    Omassage.put("Status", Amassage);
                    Omassage.put("Respon", Arespon);
                } catch (JSONException ex) {
                    Logger.getLogger(NamaBadanAjax.class.getName()).log(Level.SEVERE, null, ex);
                }
                
                response.getWriter().print(Omassage);
            }
            //END CHANGE REG STATUS
            
            //create npwpd
            if(iCommand == Command.CREATE_NPWPD){
                String ValKec = FRMQueryString.requestString(request, "kdKec");
                ValKec = (ValKec.equals("0") ? "01" : ValKec);//when value 0 to 01
                String ValKel = FRMQueryString.requestString(request, "kdKel");
                ValKel = (ValKel.equals("0") ? "01" : ValKel);//when value 0 to 01
                String ValTypeLapor = FRMQueryString.requestString(request, "typeLapor");
                
                if (!ValKec.equals("0") && !ValKel.equals("0") && !ValTypeLapor.equals("0")) {
                    //GET formula npwpd on table system propert 
                    String WcFormula = PstSystemProperty.fieldNames[PstSystemProperty.FLD_SYSPROP_ID]+"=504404729028284944";
                    Vector getFormula = PstSystemProperty.list(0, 0, WcFormula, ""); 
                    if (getFormula.size()>0) {
                        SystemProperty entSystemProperty = (SystemProperty) getFormula.get(0);
                        
                        //get nomor npwpd
                        String WrNomer = " "+PstJenisPajak.fieldNames[PstJenisPajak.FLD_OID_JENIS]+"="+ValTypeLapor+" ";
                        Vector nomerNpwpd = PstJenisPajak.list(0, 0, WrNomer, "");
                        JenisPajak entJenisPajak = new JenisPajak();
                        if(nomerNpwpd.size()>0) {
                            entJenisPajak = (JenisPajak) nomerNpwpd.get(0);
                        }

                        String formula = entSystemProperty.getValue();//"${TYPEPAJAK}.${SERIAL}.${KECAMATAN}.${KELURAHAN}";
                        //get serial from npwpd WHERE `NPWPD` LIKE '1%'
                        String serial = "";
                        String npwpd = "0";
                        String Orderby = PstNamaBadan.fieldNames[PstNamaBadan.FLD_NPWPD]+" DESC LIMIT 1";
                        String WhereClause = PstNamaBadan.fieldNames[PstNamaBadan.FLD_NPWPD]+" LIKE '"+entJenisPajak.getNomor()+"%'";
                        Vector getSerial = PstNamaBadan.list(0, 0, WhereClause, Orderby);
                        if (getSerial.size()>0) {
                            NamaBadan entNamaBadan = (NamaBadan) getSerial.get(0);
                            npwpd = entNamaBadan.getNbNPWPD();
                        }
                        try {
                            formula = formula.replace("${TYPEPAJAK}", entJenisPajak.getNomor());
                            formula = formula.replace("${SERIAL}", SplitSerial(GetSerial(npwpd)));
                            Kecamatan entKecamatan = PstKecamatan.fetchExc(Long.valueOf(ValKec));
                            formula = formula.replace("${KECAMATAN}", entKecamatan.getKdKecamatan());
                            Kelurahan entKelurahan = PstKelurahan.fetchExc(Long.valueOf(ValKel));
                            formula = formula.replace("${KELURAHAN}", entKelurahan.getKdKelurahan());
                        }catch(DBException e){
                            formula = e.getMessage();
                        }

                        response.getWriter().print(formula);//ValTypeLapor+"."+SplitSerial(GetSerial(npwpd))+"."+ValKec+"."+ValKel);
                    }else{
                        response.getWriter().print("formula not found");
                    }
                }
            }
            
            if(iCommand == 89){
                JSONObject result = new JSONObject();
                String npwpd = request.getParameter("npwpddata");
                    try {
                        result = npwpdchek(0, request, response, npwpd);
                    } catch (JSONException ex) {
                        Logger.getLogger(NamaBadanAjax.class.getName()).log(Level.SEVERE, null, ex);
                    }
                response.getWriter().print(result);
            }
                     
            if(iCommand == 99){
                if(kabId != 0){
                    long kecIdSel = 0;
                    Vector kec_key = new Vector(1,1);
                    Vector kec_val = new Vector(1,1);
                    kec_key.add("0");
                    kec_val.add("-- Pilih --");
                    Vector listKec = PstKecamatan.list(0, 0, PstKecamatan.fieldNames[PstKecamatan.FLD_ID_KABUPATEN]+"='"+kabId+"'", "");
                    for (int i = 0; i<listKec.size();i++){
                        Kecamatan kecamatan = (Kecamatan)listKec.get(i);
                        kec_key.add(""+kecamatan.getOID());
                        kec_val.add(""+kecamatan.getNmKecamatan());
                        if(listKec.size() == 1){
                            kecIdSel = kecamatan.getOID();
                        }
                    }
                    
                    returnData = ControlCombo.draw(FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_KECAMATAN],null, ""+kecIdSel, kec_key, kec_val, "onchange='createNpwpd()'", "form-control");
                    response.getWriter().println(returnData);
                }
                if(kecId != 0){
                    long kelIdSel = 0;
                    Vector kel_key = new Vector(1,1);
                    Vector kel_val = new Vector(1,1);
                    kel_key.add("0");
                    kel_val.add("-- Pilih --");
                    Vector listKel = PstKelurahan.list(0, 0, PstKelurahan.fieldNames[PstKelurahan.FLD_ID_KECAMATAN]+"='"+kecId+"'", "");
                    for (int i = 0; i<listKel.size();i++){
                        Kelurahan kelurahan = (Kelurahan)listKel.get(i);
                        kel_key.add(""+kelurahan.getOID());
                        kel_val.add(""+kelurahan.getNmKelurahan());
                        
                        if(listKel.size() == 1){
                            kelIdSel = kelurahan.getOID();
                        }
                    }
                    returnData = ControlCombo.draw(FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_KELURAHAN],null, ""+kelIdSel, kel_key, kel_val, "onchange='createNpwpd()'", "form-control");
                    response.getWriter().println(returnData);
                }
            }
            
            if(iCommand == 109){
                long kelIdString = FRMQueryString.requestLong(request, "kelIdBanjar");
                Vector ban_key = new Vector(1,1);
                Vector ban_val = new Vector(1,1);
                ban_key.add("0");
                ban_val.add("-- Pilih --");
                String wrData = ""+PstHrBanjar.fieldNames[PstHrBanjar.FLD_ID_KELURAHAN]+"="+kelIdString+"";
                Vector listBan = PstHrBanjar.list(0, 0, wrData, "");
                for (int i = 0; i<listBan.size();i++){
                    HrBanjar entBanjar = (HrBanjar)listBan.get(i);
                    ban_key.add(""+entBanjar.getOID());
                    ban_val.add(""+entBanjar.getNamaBanjar());
                }
                
                returnData = ControlCombo.draw(FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_BANJAR],null, ""+ban_key, ban_key, ban_val, "", "form-control ctrl_banjar");
                response.getWriter().println(returnData);
            
            }
            
            if(iCommand == Command.NONE || iCommand == Command.EDIT){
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
                Vector listKec = PstKecamatan.list(0, 0, "", "");
                for (int i = 0; i<listKec.size();i++){
                    Kecamatan kecamatan = (Kecamatan)listKec.get(i);
                    kec_key.add(""+kecamatan.getOID());
                    kec_val.add(""+kecamatan.getNmKecamatan());
                }

                Vector kel_key = new Vector(1,1);
                Vector kel_val = new Vector(1,1);
                kel_key.add("0");
                kel_val.add("-- Pilih --");
                Vector listKel = PstKelurahan.list(0, 0, "", "");
                for (int i = 0; i<listKel.size();i++){
                    Kelurahan kelurahan = (Kelurahan)listKel.get(i);
                    kel_key.add(""+kelurahan.getOID());
                    kel_val.add(""+kelurahan.getNmKelurahan());
                }
                
                namaBadan = new NamaBadan();
                
                try{
                    namaBadan = PstNamaBadan.fetchExc(badanId);
                } catch(Exception ec) {
                    
                }

                returnData = "<div class=\"form-horizontal\">" +
                                    "<div class=\"control-group\">" +
                                        "<label class=\"control-label\" for=\""+ FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_NPWPD] +"\">No NPWPD</label>" +
                                        "<div class=\"controls\">" +
                                            "<input type=\"hidden\" id=\"getOid\" name=\"getOid\" class=\"span4\" value=\""+ namaBadan.getOID() +"\">" +
                                            "<input type=\"text\" id=\""+ FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_NPWPD] +"\" name=\""+ FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_NPWPD] +"\" class=\"span4\" value=\""+ namaBadan.getNbNPWPD() +"\" onfocusout='validasinpwpd()' >" +
                                        "</div>" +
                                    "</div> <!-- /control-group-NPWPD -->" +
                                    "<div class=\"control-group\">" +
                                        "<label class=\"control-label\" for=\""+ FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_NO_IDENTITAS] +"\">NIK</label>" +
                                        "<div class=\"controls\">" +
                                            "<input type=\"text\"  id=\""+ FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_NO_IDENTITAS] +"\" name=\""+ FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_NO_IDENTITAS] +"\" onkeypress=\"return wajibAngka(event)\" class=\"span4\" value=\""+ namaBadan.getNoIdentitas() +"\">" +
                                        "</div>" +
                                    "</div> <!-- /control-group-NPWPD -->" +
                                    "<div class=\"control-group\">" +
                                        "<label class=\"control-label\" for=\""+ FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_NAMA] +"\">Nama Wajib Pajak</label>" +
                                        "<div class=\"controls\">" +
                                            "<input type=\"text\" id=\""+ FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_NAMA] +"\" name=\""+ FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_NAMA] +"\" class=\"span4\" value=\""+ namaBadan.getNbNama() +"\" >" +
                                        "</div>" +
                                    "</div> <!-- /control-group-nama-wajib-pajak -->" +
                                    "<div class=\"control-group\">" +
                                        "<label class=\"control-label\" for=\""+ FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_NO_TELEPON] +"\">No. Telepon</label>" +
                                        "<div class=\"controls\">" +
                                            "<input type=\"text\" id=\""+ FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_NO_TELEPON] +"\" name=\""+ FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_NO_TELEPON] +"\" onkeypress=\"return wajibAngka(event)\" class=\"span4\" value=\""+ namaBadan.getnNoTelepon() +"\" >" +
                                        "</div>" +
                                    "</div> <!-- /control-group-nama-badan -->" +
                                    "<div class=\"control-group\">" +
                                        "<label class=\"control-label\" for=\""+ FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_ALAMAT] +"\">Alamat</label>" +
                                        "<div class=\"controls\">" +
                                            "<input type=\"text\" id=\""+ FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_ALAMAT] +"\" name=\""+ FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_ALAMAT] +"\" class=\"span4\" value=\""+ namaBadan.getNbAlamat() +"\" >" +
                                        "</div>" +
                                    "</div> <!-- /control-group-alamat -->" +
                                    "<div class=\"control-group\">" +
                                        "<label class=\"control-label\" for=\""+ FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_KABUPATEN] +"\">Kabupaten</label>" +
                                        "<div class=\"controls\">" +
                                            ControlCombo.draw(FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_KABUPATEN],null, ""+namaBadan.getNbKabupaten(), kab_key, kab_val, "", "form-control") +
                                        "</div>" +
                                    "</div> <!-- /control-group-alamat -->" +
                                    "<div class=\"control-group\">" +
                                        "<label class=\"control-label\" for=\""+ FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_KECAMATAN] +"\">Kecamatan</label>" +
                                        "<div class=\"controls ctrl_kec\">" +
                                            ControlCombo.draw(FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_KECAMATAN],null, ""+namaBadan.getNbKecamatan(), kec_key, kec_val, "", "form-control") +
                                        "</div>" +
                                    "</div> <!-- /control-group-alamat -->" +
                                    "<div class=\"control-group\">" +
                                        "<label class=\"control-label\" for=\""+ FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_KELURAHAN] +"\">Kelurahan</label>" +
                                        "<div class=\"controls ctrl_kel\">" +
                                            ControlCombo.draw(FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_KELURAHAN],null, ""+namaBadan.getNbKelurahan(), kel_key, kel_val, "", "form-control") +
                                        "</div>" +
                                    "</div> <!-- /control-group-alamat -->" +
                                "</div>";
                response.getWriter().println(returnData);
            }
    }
    //get serial npwpd on table nama badan
    public String GetSerial(String DataNpwpd){
        String Serial = "0";
        if(!DataNpwpd.equals("0")){
            String npwpd = DataNpwpd;
            //cngange poin tu coma
            String convertNpwpd = "";
            String strConvert[] = npwpd.split("");
            for (int i = 0; i <strConvert.length; i++) {
                if (strConvert[i].equals(".")) {
                    convertNpwpd +=","; 
                }else{
                    convertNpwpd += strConvert[i];
                }
            }
            //get serial in npwpd
            String StrSerial[] = convertNpwpd.split(",");
            Serial = StrSerial[1];
        }
        return Serial;
    }
    //get serial nummer Ex : 00000132 to 132
    public String SplitSerial(String NoSerial){
        String SplitNoSerial = "0";
        boolean found = false;
        String strArray[] = String.valueOf(NoSerial).split("");
        for (int i = 1; i <strArray.length; i++) {
            if (!"0".equals(strArray[i]) || found == true) {
                SplitNoSerial += strArray[i];
                found = true;
            }
        }
        return CoutSerial(Long.valueOf(SplitNoSerial));
    }
    //incraase the amounth serial npwpd and give zero nummber 
    //Ex : 123 after increase 124 and put zero number 00000124
    public String CoutSerial(long Serial){
        int LongSerial = 7;
        long NoSerial = Serial+1;
        //cout leng No
        String strArray[] = String.valueOf(NoSerial).split("");
        LongSerial = LongSerial - (strArray.length-1);
        
        String npwpd = "";
        for (int i = 1; i <=LongSerial; i++) {
            npwpd += "0";
        }
        npwpd +=""+NoSerial;
        return npwpd;
    }
    
     //falidasi npwpd
    public JSONObject npwpdchek(int total, HttpServletRequest request,HttpServletResponse respon,String npwpd) throws JSONException{
        JSONObject result = new JSONObject();
        JSONArray array = new JSONArray();
        ViewNpwpd viewNpwpd = new ViewNpwpd();
        String order ="";
        

        String whereClause = "`NPWPD` = '"+npwpd+"' AND `PARENT_ID` = 0";
        Vector listViewNpwpd = PstViewNpwpd.listJoin(start, amount,whereClause,order);
        if(listViewNpwpd.size() == 1){
            array.put("already");
        }
        
        try {
            result.put("validate", array);
        } catch (Exception e) {

        }
        return result;
    }
    
    public JSONObject listWP(HttpServletRequest request, HttpServletResponse response,String user){
        JSONObject result = new JSONObject();

        String[] cols = {""+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NPWPD]+"", 
                         ""+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NAMA]+"", 
                         ""+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NO_TLP]+"", 
                         ""+PstNamaBadan.fieldNames[PstNamaBadan.FLD_ALAMAT]+"", 
                         ""+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NO_IJIN]+"",
                         "JUMLAH_USAHA",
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

        String whereClause = "";

        if(user.equals("0")){
            whereClause = "";
            if (this.searchTerm == null){
                whereClause += "";                  
            }else{
                whereClause +=" ("+PstNamaBadan.TBL_NAMABADAN+"."+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NPWPD]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstNamaBadan.TBL_NAMABADAN+"."+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NAMA]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstNamaBadan.TBL_NAMABADAN+"."+PstNamaBadan.fieldNames[PstNamaBadan.FLD_ALAMAT]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstNamaBadan.TBL_NAMABADAN+"."+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NO_IJIN]+" like '%"+this.searchTerm+"%'";
                whereClause += ") and "+PstNamaBadan.fieldNames[PstNamaBadan.FLD_PARENT_ID]+"='0'";
            }
        }else{
            whereClause = ""+PstNamaBadan.TBL_NAMABADAN+"."+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NPWPD]+"='"+user+"'";

            if (this.searchTerm == null){
                whereClause += "";                  
            }else{
                whereClause +=" and(";
                whereClause +=""+PstNamaBadan.TBL_NAMABADAN+"."+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NPWPD]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstNamaBadan.TBL_NAMABADAN+"."+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NAMA]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstNamaBadan.TBL_NAMABADAN+"."+PstNamaBadan.fieldNames[PstNamaBadan.FLD_ALAMAT]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstNamaBadan.TBL_NAMABADAN+"."+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NO_IJIN]+" like '%"+this.searchTerm+"%'";
                whereClause += ") and "+PstNamaBadan.fieldNames[PstNamaBadan.FLD_PARENT_ID]+"='0'";
            }
        }

        int total = -1;
        Vector listNamaBadan = PstNamaBadan.list(0,0, whereClause, "");
        total =listNamaBadan.size();
        String colName = cols[col];
        this.amount = amount;
        this.searchTerm = request.getParameter("sSearch");
        this.colName = colName;
        this.dir = dir;
        this.start = start;
        this.colOrder = col;

        try {
            result = getDataNamaBadan(total, request,user);
        } catch(Exception ex){
            System.out.println(ex);
        }

       return result;
    }

    public JSONObject getDataNamaBadan(int total, HttpServletRequest request,String user) throws JSONException{

        int totalAfterFilter = total;
        JSONObject result = new JSONObject();
        JSONArray array = new JSONArray();
        String approot = request.getParameter("approot");
        NamaBadan namaBadan = new NamaBadan();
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
                whereClause +=" ("+PstNamaBadan.TBL_NAMABADAN+"."+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NPWPD]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstNamaBadan.TBL_NAMABADAN+"."+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NAMA]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstNamaBadan.TBL_NAMABADAN+"."+PstNamaBadan.fieldNames[PstNamaBadan.FLD_ALAMAT]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstNamaBadan.TBL_NAMABADAN+"."+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NO_IJIN]+" like '%"+this.searchTerm+"%'";
                whereClause += ") and "+PstNamaBadan.fieldNames[PstNamaBadan.FLD_PARENT_ID]+"='0'";
            }
        }else{
            whereClause = ""+PstNamaBadan.TBL_NAMABADAN+"."+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NPWPD]+"='"+user+"'";

            if (this.searchTerm == null){
                whereClause += "";                  
            }else{
                whereClause +=" and(";
                whereClause +=""+PstNamaBadan.TBL_NAMABADAN+"."+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NPWPD]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstNamaBadan.TBL_NAMABADAN+"."+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NAMA]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstNamaBadan.TBL_NAMABADAN+"."+PstNamaBadan.fieldNames[PstNamaBadan.FLD_ALAMAT]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstNamaBadan.TBL_NAMABADAN+"."+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NO_IJIN]+" like '%"+this.searchTerm+"%'";
                whereClause += ") and "+PstNamaBadan.fieldNames[PstNamaBadan.FLD_PARENT_ID]+"='0'";
            }
        }



        if (this.colOrder>=0){
            order += ""+PstNamaBadan.TBL_NAMABADAN+"."+colName+" "+dir+"";
        }

        Vector listNamaBadan = PstNamaBadan.list(start, amount,whereClause+" and "+PstNamaBadan.fieldNames[PstNamaBadan.FLD_PARENT_ID]+"='0'",order);

        for (int i =0 ; i<=listNamaBadan.size()-1;i++){
            namaBadan = (NamaBadan) listNamaBadan.get(i);
            JSONArray ja = new JSONArray();
            
            int totUsaha = PstNamaBadan.getCount(PstNamaBadan.fieldNames[PstNamaBadan.FLD_PARENT_ID]+"='"+namaBadan.getOID()+"'");
            
            try{
                ja.put(namaBadan.getNbNPWPD());
                ja.put(namaBadan.getNbNama());
                ja.put(namaBadan.getnNoTelepon());
                ja.put(namaBadan.getNbAlamat());
                ja.put(namaBadan.getNoIjin());

                if(totUsaha != 0){
                    ja.put("<button style=\"height:25px;\" class=\"btn btn-warning btnListUsaha\" value=\""+namaBadan.getOID()+"\" >"+totUsaha+" Usaha</button><br>"+
                            "<button style=\"height:25px;margin-top: 5px\" class=\"btn btn-success btnTambahUsaha\" value=\""+namaBadan.getOID()+"\" >Tambah</button>");
                }else{
                    ja.put("<button style=\"height:25px;\" class=\"btn btn-warning btnTambahUsaha\" value=\""+namaBadan.getOID()+"\" >Tambah</button><br>Belum Ada Usaha");
                }
                    //System.out.println(namaBadan.getOID());
              //  boolean isEsptpd = PstESPTPD.checkESPTDEXIST("NPWPD='"+viewAllSimpatda.getNpwpd()+" and MASA_PAJAK='"+indoMonth[Integer.parseInt(viewAllSimpatda.getMasaPajak())-1]+"' and TAHUN_PAJAK='"+viewAllSimpatda.getTahunPajak()+"'");
                /*if(namaBadan.getStatusUsaha() == 0){
                    ja.put("Aktif");
                }else{
                    ja.put("Tidak Aktif");
                }*/

                String check = //"<div class='btn btn-danger' type='button'><input type='checkbox' name='btnDelWP' class='btnDelWP' value='"+namaBadan.getOID()+"'> Delete</div><br>" +
                        "<button style=\"height:25px;margin-top: 5px\" class=\"btn btn-info btnUbahWP\" value=\""+namaBadan.getOID()+"\" >Ubah</button>";

                ja.put(""+check);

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
            if (iCommand==Command.LOAD){
                int table = Integer.parseInt(request.getParameter("table"));
                if (table==1){
                    //loadEcompareSptPd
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
