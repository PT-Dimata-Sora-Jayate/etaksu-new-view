/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.dimata.wpupload.ajax;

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
import com.dimata.util.Command;
import com.dimata.wponline.entity.abt.ABTJenis;
import com.dimata.wponline.entity.abt.PstABTJenis;
import com.dimata.wpupload.entity.wpnamabadan.JenisUsaha;
import com.dimata.wpupload.entity.wpnamabadan.NamaBadan;
import com.dimata.wpupload.entity.wpnamabadan.PstJenisUsaha;
import com.dimata.wpupload.entity.wpnamabadan.PstNamaBadan;
import com.dimata.wpupload.entity.wpnamabadan.PstSubjenisusaha;
import com.dimata.wpupload.entity.wpnamabadan.Subjenisusaha;
import com.dimata.wpupload.form.wpnamabadan.CtrlNamaBadan;
import com.dimata.wpupload.form.wpnamabadan.FrmNamaBadan;
import com.dimata.wpupload.form.wpnamabadan.FrmSubjenisusaha;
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
//8 oktober 2019 like bangli 
public class NamaBadanChildAjax_old2 extends HttpServlet {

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
            HttpSession session = request.getSession();
            String approot = FRMQueryString.requestString(request, "approot");
            String user = FRMQueryString.requestString(request,"username");
            String userid = FRMQueryString.requestString(request,"userid");
            String typein = FRMQueryString.requestString(request,"typein");
            JSONObject msgaction = new JSONObject();
            
            String msgString = "";
            int iErrCode = FRMMessage.NONE;
        
            CtrlNamaBadan ctrlNamaBadan = new CtrlNamaBadan(request);
            ControlLine ctrLine = new ControlLine();
            if(iCommand == Command.SAVE || iCommand == Command.EDIT){
                //iErrCode = ctrlNamaBadan.action(iCommand, badanId,user,userid,typein);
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
            
            String returnData ="";
            //show sub usaha
            if(iCommand == 98){
                JSONObject result = new JSONObject();
                String kode = FRMQueryString.requestString(request,"datasub");
                String gettarif = FRMQueryString.requestString(request,"gettarif");
                
                result = subjenisusaha(kode,gettarif);
                response.getWriter().print(result);
            }      
            
            if(iCommand == Command.NONE || iCommand == Command.EDIT){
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
                
                NamaBadan namaBadanWP = new NamaBadan();
                NamaBadan namaBadanUsaha = new NamaBadan();
                Kelurahan kel = new Kelurahan();
                Kecamatan kec = new Kecamatan();
                Kabupaten kab = new Kabupaten();
                
                Vector subjns_key = new Vector(1,1);
                Vector subjns_val = new Vector(1,1);
                
                String data = "0";
                String usaha = "0";
                String tarif = "0.0";
                if (namaBadan.getNbJenisUsaha()!=""){
                    Vector listsubjenis = PstSubjenisusaha.list(0, 0, PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_NOMOR]+"="+namaBadan.getNbJenisUsaha()+"", "");
                    Subjenisusaha subenisUsaha1 = (Subjenisusaha)listsubjenis.get(0);
                    data = String.valueOf(subenisUsaha1.getNomor());
                    usaha = String.valueOf(subenisUsaha1.getKd1());
                    tarif = String.valueOf(subenisUsaha1.getTarif());
                    
                    Vector listsubjenis2 = PstSubjenisusaha.list(0, 0, PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_KD1]+"="+subenisUsaha1.getKd1()+"", "");
                    for (int i = 0; i<listsubjenis2.size();i++){
                        Subjenisusaha subenisUsaha2 = (Subjenisusaha)listsubjenis2.get(i);
                        subjns_key.add(""+subenisUsaha2.getNomor());
                        subjns_val.add(""+subenisUsaha2.getNama());
                    }
                    
                }else{
                    Vector listsubjenis1 = PstSubjenisusaha.list(0, 0,"", "");
                    for (int i = 0; i<listsubjenis1.size();i++){
                    Subjenisusaha subenisUsaha = (Subjenisusaha)listsubjenis1.get(i);
                    subjns_key.add(""+subenisUsaha.getNomor());
                    subjns_val.add(""+subenisUsaha.getNama());
                    }
                }
                
                
                
                try{
                        namaBadanWP = PstNamaBadan.fetchExc(this.oidParent);
                        namaBadanUsaha = PstNamaBadan.fetchExc(badanId);
                } catch(Exception ec) {
                    
                }
                
               /* try{
                    if(!namaBadanWP.getNbKelurahan().equals(null) && !namaBadanWP.getNbKelurahan().equals("")){
                        kel = PstKelurahan.fetchExc(Long.valueOf(namaBadanWP.getNbKelurahan()));
                    }
                    
                    if(!namaBadanWP.getNbKecamatan().equals(null) && !namaBadanWP.getNbKecamatan().equals("")){
                        kec = PstKecamatan.fetchExc(Long.valueOf(namaBadanWP.getNbKecamatan()));
                    }
                    
                    if(!namaBadanWP.getNbKabupaten().equals(null) && !namaBadanWP.getNbKabupaten().equals("")){
                        kab = PstKabupaten.fetchExc(Long.valueOf(namaBadanWP.getNbKabupaten()));
                    }
                } catch(Exception ec) {
                    
                }*/
               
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
                

                returnData = "<div class=\"row\">"
                            + "<div class=\"span6\">"
                                + "<div class=\"form-horizontal\">" +
                                    "<div class=\"control-group\">" +
                                        "<label class=\"control-label\" for=\""+ FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_NPWPD] +"_WP\">No NPWPD</label>" +
                                        "<div class=\"controls\">" +
                                            "<input type=\"hidden\" id=\""+ FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_BADAN_ID] +"\" name=\""+ FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_BADAN_ID] +"\" class=\"span4\" value=\""+ badanId+"\">" +
                                            "<input type=\"hidden\" id=\""+ FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_PARENT_ID] +"\" name=\""+ FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_PARENT_ID] +"\" class=\"span4\" value=\""+ this.oidParent +"\">" +
                                            "<input type=\"text\" id=\""+ FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_NPWPD] +"_WP\" name=\""+ FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_NPWPD] +"_WP\" class=\"span4\" value=\""+ namaBadanWP.getNbNPWPD() +"\" readonly=\"readonly\">" +
                                        "</div>" +
                                    "</div> <!-- /control-group-NPWPD -->" +
                                    "<div class=\"control-group\">" +
                                        "<label class=\"control-label\" for=\""+ FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_NAMA] +"_WP\">Nama Wajib Pajak1</label>" +
                                        "<div class=\"controls\">" +
                                            "<input type=\"text\" id=\""+ FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_NAMA] +"_WP\" name=\""+ FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_NAMA] +"\" class=\"span4\" value=\""+ namaBadanWP.getNbNama() +"\" readonly=\"readonly\">" +
                                        "</div>" +
                                    "</div> <!-- /control-group-nama-wajib-pajak -->" +
                                    "<div class=\"control-group\">" +
                                        "<label class=\"control-label\" for=\""+ FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_NAMA_BADAN] +"\">Nama Badan</label>" +
                                        "<div class=\"controls\">" +
                                            "<input type=\"text\" id=\""+ FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_NAMA_BADAN] +"\" name=\""+ FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_NAMA_BADAN] +"\" class=\"span4\" value=\""+ namaBadanUsaha.getNbNamaBadan()+"\" >" +
                                        "</div>" +
                                    "</div> <!-- /control-group-nama-wajib-pajak -->" +
                                    "<div class=\"control-group\">" +
                                        "<label class=\"control-label\" for=\""+ FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_EMAIL] +"\">Email</label>" +
                                        "<div class=\"controls\">" +
                                            "<input type=\"text\" id=\""+ FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_EMAIL] +"\" name=\""+ FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_EMAIL] +"\" class=\"span4\" value=\""+ namaBadanUsaha.getNemail()+"\" >" +
                                        "</div>" +
                                    "</div> <!-- /control-group-nama-wajib-pajak -->" +
                                    "<div class=\"control-group\">" +
                                        "<label class=\"control-label\" for=\""+ FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_NO_TELEPON] +"\">No. Telepon/HP</label>" +
                                        "<div class=\"controls\">" +
                                            "<input type=\"text\" id=\""+ FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_NO_TELEPON] +"\" name=\""+ FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_NO_TELEPON] +"\" class=\"span4\" value=\""+ namaBadanUsaha.getnNoTelepon()+"\" >" +
                                        "</div>" +
                                    "</div> <!-- /control-group-nama-wajib-pajak -->" +
                                    "<div class=\"control-group\">" +
                                        "<label class=\"control-label\" for=\""+ FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_ALAMAT_USAHA] +"\">Alamat</label>" +
                                        "<div class=\"controls\">" +
                                            "<input type=\"text\" id=\""+ FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_ALAMAT_USAHA] +"\" name=\""+ FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_ALAMAT_USAHA] +"\" class=\"span4\" value=\""+ namaBadanUsaha.getNbAlamatUsaha() +"\" >" +
                                        "</div>" +
                                    "</div> <!-- /control-group-nama-wajib-pajak -->" +
                                    "<div class=\"control-group\">" +
                                        "<label class=\"control-label\" for=\""+ FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_KABUPATEN] +"\">Kabupaten</label>" +
                                        "<div class=\"controls\">" +
                                            ControlCombo.draw(FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_KABUPATEN],"", namaBadan.getNbKabupaten() , kab_key, kab_val, "", "form-control") +
                                        "</div>" +
                                    "</div> <!-- /control-group-alamat -->" +
                                    "<div class=\"control-group\">" +
                                        "<label class=\"control-label\" for=\""+ FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_KECAMATAN] +"\">Kecamatan</label>" +
                                        "<div class=\"controls ctrl_kec\">" +
                                            ControlCombo.draw(FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_KECAMATAN],"", namaBadan.getNbKecamatan(), kec_key, kec_val, "", "form-control") +
                                        "</div>" +
                                    "</div> <!-- /control-group-alamat -->" +
                                    "<div class=\"control-group\">" +
                                        "<label class=\"control-label\" for=\""+ FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_KELURAHAN] +"\">Kelurahan</label>" +
                                        "<div class=\"controls ctrl_kel\">" +
                                            ControlCombo.draw(FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_KELURAHAN],"", namaBadan.getNbKelurahan(), kel_key, kel_val, "", "form-control") +
                                        "</div>" +
                                    "</div> <!-- /control-group-alamat -->" +
                                "</div>"
                            + "</div>"
                            + "<div class=\"span6\">"
                                + "<div class=\"form-horizontal\">" +
                                    "<div class=\"control-group\">" +
                                        "<label class=\"control-label\" for=\""+ FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_NPWPD] +"\">No. NPWPD</label>" +
                                        "<div class=\"controls\">" +
                                            "<input type=\"text\" id=\""+ FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_NPWPD] +"\" name=\""+ FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_NPWPD] +"\" class=\"span4\" value=\""+ noNpwpd +"\">" +
                                        "</div>" +
                                    "</div> <!-- /control-group-NPWPD -->" +
                                    //"<div class=\"control-group\">" +
                                    //    "<label class=\"control-label\" for=\""+ FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_TAHUN_DAFTAR] +"\">Tahun Daftar</label>" +
                                    //    "<div class=\"controls\">" +
                                    //        "<input type=\"text\" id=\""+ FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_TAHUN_DAFTAR] +"\" name=\""+ FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_TAHUN_DAFTAR] +"\" class=\"span4\" value=\""+ namaBadanUsaha.getTahunDaftar() +"\">" +
                                    //    "</div>" +
                                    //"</div> <!-- /control-group-NPWPD -->" +
                                    "<div class=\"control-group\">" +
                                        "<label class=\"control-label\" for=\""+ FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_NO_IJIN] +"\">No. Ijin</label>" +
                                        "<div class=\"controls\">" +
                                            "<input type=\"text\" id=\""+ FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_NO_IJIN] +"\" name=\""+ FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_NO_IJIN] +"\" class=\"span4\" value=\""+ namaBadanUsaha.getNoIjin() +"\">" +
                                        "</div>" +
                                    "</div> <!-- /control-group-NPWPD -->" +
                                    "<div class=\"control-group\">" +
                                        "<label class=\"control-label\" for=\""+ FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_TAHUN_BEROPERASI] +"\">Tahun Beroperasi</label>" +
                                        "<div class=\"controls\">" +
                                            "<input type=\"text\" id=\""+ FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_TAHUN_BEROPERASI] +"\" name=\""+ FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_TAHUN_BEROPERASI] +"\" class=\"span4\" value=\""+ namaBadanUsaha.getTahunBeroperasi() +"\">" +
                                        "</div>" +
                                    "</div> <!-- /control-group-NPWPD -->" +
                                    "<div class=\"control-group\">" +
                                        "<label class=\"control-label\" for=\""+ FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_JENIS_USAHA] +"\">Jenis Usaha</label>" +
                                        "<div class=\"controls\">" +
                                            ControlCombo.draw(FrmSubjenisusaha.fieldNames[FrmSubjenisusaha.FRM_FIELD_NAMA],"", usaha, jns_key, jns_val, "onchange='jenisusaha()'", "form-control") +
                                            //"<select onchange='subjenisusaha()' style='display:none' id='"+FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_JENIS_USAHA]+"' name='"+FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_JENIS_USAHA]+"'>"
                                            //+ "</select>"+
                                            
                                            ControlCombo.draw(FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_JENIS_USAHA],"",data, subjns_key, subjns_val, "onchange='subjenisusaha()'", "form-control") +
                                        "</div>" +
                                    "</div> <!-- /control-group-NPWPD -->" +
                                    "<div class=\"control-group\">" +
                                        "<label class=\"control-label\" for=\""+ FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_TARIF] +"\">Tarif</label>" +
                                        "<div class=\"controls\">" +
                                            "<input type=\"text\" readonly='readonly' id=\""+ FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_TARIF] +"\" name=\""+ FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_TARIF] +"\" value='"+tarif+"' >" +
                                        "</div>" +
                                    "</div> <!-- /control-group-NPWPD -->" +
                                    "<div class=\"control-group\">" +
                                        "<label class=\"control-label\" for=\""+ FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_ABT_JENIS] +"\">ABT</label>" +
                                        "<div class=\"controls\">" +
                                            ControlCombo.draw(FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_ABT_JENIS],"", ""+(namaBadanUsaha.getAbtJenisId()!=0 ? namaBadanUsaha.getAbtJenisId() : 0), abtjenis_key, abtjenis_val, "", "form-control") +
                                        "</div>" +
                                    "</div> <!-- /control-group-NPWPD -->" +
                                    "<div class=\"control-group\">" +
                                        "<label class=\"control-label\" for=\""+ FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_STATUS_USAHA] +"\">Status Usaha</label>" +
                                        "<div class=\"controls\">" +
                                            ControlCombo.draw(FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_STATUS_USAHA], "" , String.valueOf(namaBadanUsaha.getStatusUsaha()), status_usaha_key, status_usaha_val, "", "form-control") +
                                        "</div>" +
                                    "</div> <!-- /control-group-NPWPD -->" +
                                    "<div class=\"control-group\">" +
                                        "<label class=\"control-label\" for=\""+ FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_KETERANGAN] +"\">Keterangan</label>" +
                                        "<div class=\"controls\">" +
                                            "<textarea id=\""+ FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_KETERANGAN] +"\" name=\""+ FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_KETERANGAN] +"\" class=\"span4\" >"+namaBadanUsaha.getKeterangan()+"</textarea>" +
                                        "</div>" +
                                    "</div> <!-- /control-group-NPWPD -->" +
                                    
                                "</div>"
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
    }
    public JSONObject subjenisusaha(String kode,String gettarif){
        String data  ="";
        JSONObject result = new JSONObject();
        JSONArray array = new JSONArray();
        JSONArray ja = new JSONArray();
        
        if (gettarif.equals("true")) {
            Vector listsubjenis = PstSubjenisusaha.list(0, 0, PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_NOMOR]+"="+kode+"", "");
            Subjenisusaha subenisUsaha = (Subjenisusaha)listsubjenis.get(0);
            data = ""+subenisUsaha.getTarif();
            ja.put(data);
            array.put(ja);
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
    
    public JSONObject listWP(HttpServletRequest request, HttpServletResponse response,String user){
        JSONObject result = new JSONObject();

        String[] cols = {""+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NPWPD]+"", 
                         ""+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NAMA_BADAN]+"", 
                         ""+PstNamaBadan.fieldNames[PstNamaBadan.FLD_EMAIL]+"", 
                         ""+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NO_TLP]+"", 
                         ""+PstNamaBadan.fieldNames[PstNamaBadan.FLD_ALAMAT]+"", 
                         ""+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NO_IJIN]+"",
                         ""+PstNamaBadan.fieldNames[PstNamaBadan.FLD_JENIS_USAHA]+"",
                         ""+PstNamaBadan.fieldNames[PstNamaBadan.FLD_STATUS_USAHA]+"",
                         ""+PstNamaBadan.fieldNames[PstNamaBadan.FLD_KETERANGAN]+"",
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
                whereClause +=" or "+PstNamaBadan.TBL_NAMABADAN+"."+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NAMA_BADAN]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstNamaBadan.TBL_NAMABADAN+"."+PstNamaBadan.fieldNames[PstNamaBadan.FLD_ALAMAT]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstNamaBadan.TBL_NAMABADAN+"."+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NO_IJIN]+" like '%"+this.searchTerm+"%'";
                whereClause += ")";
            }
        }else{
            whereClause = ""+PstNamaBadan.TBL_NAMABADAN+"."+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NPWPD]+"='"+user+"'";

            if (this.searchTerm == null){
                whereClause += "";                  
            }else{
                whereClause +=" and(";
                whereClause +=""+PstNamaBadan.TBL_NAMABADAN+"."+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NPWPD]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstNamaBadan.TBL_NAMABADAN+"."+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NAMA_BADAN]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstNamaBadan.TBL_NAMABADAN+"."+PstNamaBadan.fieldNames[PstNamaBadan.FLD_ALAMAT]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstNamaBadan.TBL_NAMABADAN+"."+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NO_IJIN]+" like '%"+this.searchTerm+"%'";
                whereClause += ")";
            }
        }

        int total = -1;
        Vector listNamaBadan = PstNamaBadan.list(0,0, whereClause+" and "+PstNamaBadan.fieldNames[PstNamaBadan.FLD_PARENT_ID]+"="+ this.oidParent, "");
        total = listNamaBadan.size();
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
                whereClause +=" or "+PstNamaBadan.TBL_NAMABADAN+"."+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NAMA_BADAN]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstNamaBadan.TBL_NAMABADAN+"."+PstNamaBadan.fieldNames[PstNamaBadan.FLD_ALAMAT]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstNamaBadan.TBL_NAMABADAN+"."+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NO_IJIN]+" like '%"+this.searchTerm+"%'";
                whereClause += ")";
            }
        }else{
            whereClause = ""+PstNamaBadan.TBL_NAMABADAN+"."+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NPWPD]+"='"+user+"'";

            if (this.searchTerm == null){
                whereClause += "";                  
            }else{
                whereClause +=" and(";
                whereClause +=""+PstNamaBadan.TBL_NAMABADAN+"."+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NPWPD]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstNamaBadan.TBL_NAMABADAN+"."+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NAMA_BADAN]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstNamaBadan.TBL_NAMABADAN+"."+PstNamaBadan.fieldNames[PstNamaBadan.FLD_ALAMAT]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstNamaBadan.TBL_NAMABADAN+"."+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NO_IJIN]+" like '%"+this.searchTerm+"%'";
                whereClause += ")";
            }
        }



        if (this.colOrder>=0){
            order += ""+PstNamaBadan.TBL_NAMABADAN+"."+colName+" "+dir+"";
        }

        Vector listNamaBadan = PstNamaBadan.list(start, amount,whereClause+" and "+PstNamaBadan.fieldNames[PstNamaBadan.FLD_PARENT_ID]+"="+ this.oidParent,order);

        for (int i =0 ; i<=listNamaBadan.size()-1;i++){
            namaBadan = (NamaBadan) listNamaBadan.get(i);
            JSONArray ja = new JSONArray();

            try{
            ja.put(namaBadan.getNbNPWPD());
            ja.put(namaBadan.getNbNamaBadan());
            ja.put(namaBadan.getNemail());
            ja.put(namaBadan.getnNoTelepon());
            ja.put(namaBadan.getNbAlamatUsaha());
            ja.put(namaBadan.getNoIjin());
            
            Vector listsubjeniss = PstSubjenisusaha.list(0, 0,PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_NOMOR]+"="+namaBadan.getNbJenisUsaha()+"", "");
            Subjenisusaha subenisUsaha = (Subjenisusaha)listsubjeniss.get(0);
            ja.put(subenisUsaha.getNama());
            
//            if(namaBadan.getNbJenisUsaha().equals("101")){
//                ja.put("Hotel");
//            }
//            if(namaBadan.getNbJenisUsaha().equals("102")){
//                ja.put("Restaurant");
//            }
//            if(namaBadan.getNbJenisUsaha().equals("103")){
//                ja.put("Rumah Makan");
//            }
//            
            if(namaBadan.getStatusUsaha() == 0){
                ja.put("Aktif");
            } else {
                ja.put("Tidak Aktif");
            }
            
            ja.put(namaBadan.getKeterangan());

          //  boolean isEsptpd = PstESPTPD.checkESPTDEXIST("NPWPD='"+viewAllSimpatda.getNpwpd()+" and MASA_PAJAK='"+indoMonth[Integer.parseInt(viewAllSimpatda.getMasaPajak())-1]+"' and TAHUN_PAJAK='"+viewAllSimpatda.getTahunPajak()+"'");
            /*if(namaBadan.getStatusUsaha() == 0){
                ja.put("Aktif");
            }else{
                ja.put("Tidak Aktif");
            }*/

            String check = "<button class='btn btn-danger btnUbahBadan2' data-oid=\""+namaBadan.getOID()+"\" data-id=\""+ this.oidParent +"\" value=\""+ namaBadan.getOID() +"\"> Ubah</button>";//<div class='btn btn-danger btnUbahBadan' data-oid=\""+namaBadan.getOID()+"\" data-id=\""+ this.oidParent +"\" value=\""+ namaBadan.getOID() +"\" type='button'> Ubah</div>";//<button style=\"height:25px;margin-top: 5px\" class=\"btn btn-info btnUbahBadan\" value=\""+namaBadan.getOID()+"\" >Ubah</button>"; //"<input class=\"check\" type=\"checkbox\" id=\"status_"+i+"\" name=\"status_"+i+"\" value=\"'"+namaBadan.getOID()+"'\" size=\"10\">";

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
        this.oidParent = FRMQueryString.requestLong(request, "oidParent");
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
