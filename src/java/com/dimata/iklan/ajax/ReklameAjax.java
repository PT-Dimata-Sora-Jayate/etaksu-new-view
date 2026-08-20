/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.dimata.iklan.ajax;

import com.dimata.abt_pdam.ajax.AbtAjax;
import com.dimata.cmd_response;
import com.dimata.common.entity.system.SystemProperty;
import com.dimata.gui.jsp.ControlCombo;
import com.dimata.iklan.entity.iklan_master_detail.IklanMasterDetail;
import com.dimata.iklan.entity.iklan_master_detail.PstIklanMasterDetail;
import com.dimata.iklan.entity.iklan_master_main.IklanMasterMain;
import com.dimata.iklan.entity.iklan_master_main.PstIklanMasterMain;
import com.dimata.iklan.entity.jenis_rek.PstRekJenis;
import com.dimata.iklan.entity.jenis_rek.RekJenis;
import com.dimata.iklan.entity.periode_rek.PstRekPeriode;
import com.dimata.iklan.entity.periode_rek.RekPeriode;
import com.dimata.iklan.form.iklan_master_detail.CtrlIklanMasterDetail;
import com.dimata.iklan.form.iklan_master_detail.FrmIklanMasterDetail;
import com.dimata.iklan.form.iklan_master_main.CtrlIklanMasterMain;
import com.dimata.iklan.form.iklan_master_main.FrmIklanMasterMain;
import com.dimata.iklan.form.jenis_rek.CtrlRekJenis;
import com.dimata.iklan.form.jenis_rek.FrmRekJenis;
import com.dimata.iklan.form.periode_rek.CtrlRekPeriode;
import com.dimata.iklan.form.periode_rek.FrmRekPeriode;
import com.dimata.posbo.entity.masterdata.PstUnit;
import com.dimata.posbo.entity.masterdata.Unit;
import com.dimata.posbo.form.masterdata.CtrlUnit;
import com.dimata.posbo.form.masterdata.FrmUnit;
import com.dimata.qdep.db.DBException;
import com.dimata.qdep.form.FRMQueryString;
import com.dimata.util.Command;
import com.dimata.webclient.AppSetting;
import com.dimata.wpupload.entity.esptpd.PstMapping_pajak;
import com.dimata.wpupload.entity.esptpd.updateDenda;
import com.dimata.wpupload.entity.reklame.PstReklameKategori;
import com.dimata.wpupload.entity.reklame.PstReklame_master_main_periode;
import com.dimata.wpupload.entity.reklame.ReklameKategori;
import com.dimata.wpupload.entity.reklame.Reklame_master_main_periode;
import com.dimata.wpupload.form.reklame.CtrlReklameKategori;
import com.dimata.wpupload.form.reklame.CtrlReklame_master_main_periode;
import com.dimata.wpupload.form.reklame.FrmReklameKategori;
import com.dimata.wpupload.logoffice.log_office;
import java.io.IOException;
import java.io.PrintWriter;
import java.text.DateFormat;
import java.text.DecimalFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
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
public class ReklameAjax extends HttpServlet {
    private String searchTerm;
    private String colName;
    private int colOrder;
    private String dir;
    private int start;
    private int amount;
    private updateDenda updatedenda;
    private SystemProperty  systemProperty;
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
        long userId = FRMQueryString.requestLong(request,"userid");
        String url = request.getContextPath();
        
        PrintWriter out = response.getWriter();
        
        //========================================================submit cmd=======================================================================
        if(iCommand == Command.SUBMIT){//action submit like show from 
            String type = FRMQueryString.requestString(request,"type_form");//get respon from 
            
            //=======================show form periode=========================
            if(type.equals("formperiode")){
                String oidperiode = FRMQueryString.requestString(request,"oidperiode");//get oid periode
                RekPeriode entRekPeriode = new RekPeriode();
            
                if (Long.valueOf(oidperiode) != 0) {
                    Vector getdateperiode = PstRekPeriode.list(0, 0, PstRekPeriode.fieldNames[PstRekPeriode.FLD_REK_PERIODE_ID]+"="+Long.valueOf(oidperiode), "");
                    if (getdateperiode.size() >0) {
                        entRekPeriode = (RekPeriode) getdateperiode.get(0);
                    }
                }
                String dataHtml = "";
                
                dataHtml = "<div class=\"row\">"
                            + "<div class=\"col-xl-12\">"
                                + "<div class=\"card-body\">" +
                                    "<div class=\"form-row\">" +
                                        "<div class=\"col-md-4\">\n" +
                                            "<div class=\"form-group\">"+
                                                "<label class=\"control-label\">Nama Periode</label>" +
                                                "<input type='hidden' id='"+FrmRekPeriode.fieldNames[FrmRekPeriode.FRM_FIELD_REK_PERIODE_ID]+"' name='"+FrmRekPeriode.fieldNames[FrmRekPeriode.FRM_FIELD_REK_PERIODE_ID]+"' class=\"span4\" value='"+entRekPeriode.getOID()+"'>\n"+
                                                "<input type=\"text\" id='"+FrmRekPeriode.fieldNames[FrmRekPeriode.FRM_FIELD_NAME_REK_PERIODE]+"' name='"+FrmRekPeriode.fieldNames[FrmRekPeriode.FRM_FIELD_NAME_REK_PERIODE]+"' class=\"form-control\" value='"+entRekPeriode.getName_rek_periode()+"'>\n" +
                                            "</div>"+
                                        "</div>"+
                                        "<div class=\"col-md-4\">\n" +
                                            "<div class=\"form-group\">"+
                                                "<label class=\"control-label\" >Kode Periode</label>" +
                                                "<input type=\"text\"  id='"+FrmRekPeriode.fieldNames[FrmRekPeriode.FRM_FIELD_KODE_REK_PERIODE]+"' name='"+FrmRekPeriode.fieldNames[FrmRekPeriode.FRM_FIELD_KODE_REK_PERIODE]+"' class=\"form-control\" value='"+entRekPeriode.getKode_rek_periode()+"'>\n" +
                                            "</div>"+
                                        "</div>"+
                                        "<div class=\"col-md-4\">\n" +
                                            "<div class=\"form-group\">"+
                                                "<label class=\"control-label\" >Jumlah Hari</label>" +
                                                "<input type=\"text\"  id='"+FrmRekPeriode.fieldNames[FrmRekPeriode.FRM_FIELD_QTY_PERIODE]+"' name='"+FrmRekPeriode.fieldNames[FrmRekPeriode.FRM_FIELD_QTY_PERIODE]+"' class=\"form-control\" value='"+entRekPeriode.getQty_periode()+"'>\n" +
                                            "</div>"+
                                        "</div>"+
                                    "</div>";
                dataHtml +=    "</div>"
                            +"</div>"
                        + "</div>";
                out.print(dataHtml);
            }
            //=======================end show form periode=========================
            
            //=======================show form jenis===============================
            else if(type.equals("formjenis")){
                RekJenis entRekJenis = new RekJenis();
                String oidjenis = FRMQueryString.requestString(request,"oidjenis");//get oid periode
            
                if (Long.valueOf(oidjenis) != 0) {
                    Vector getdatejenis = PstRekJenis.list(0, 0, PstRekJenis.fieldNames[PstRekJenis.FLD_REK_JENIS_ID]+"="+Long.valueOf(oidjenis), "");
                    if (getdatejenis.size() >0) {
                        entRekJenis = (RekJenis) getdatejenis.get(0);
                    }
                }
                
                //dropdown kategori
                Vector kat_key = new Vector(1,1);
                Vector kat_val = new Vector(1,1);
                kat_key.add("");
                kat_val.add("--pilih--");
                Vector listKay= PstReklameKategori.list(0, 0,"", "");
                for (int i = 0; i<listKay.size();i++){
                    ReklameKategori entKategori = (ReklameKategori)listKay.get(i);
                    kat_key.add(""+entKategori.getOID());
                    kat_val.add(""+entKategori.getNama());
                }
                
                String dataHtml = "";
                dataHtml = "<div class=\"row\">"
                            + "<div class=\"col-xl-12\">"
                                + "<div class=\"card-body\">" +
                                    "<div class=\"form-row\">" +
                                        "<div class=\"col-md-6\">\n" +
                                            "<div class=\"form-group\">"+
                                                "<label class=\"control-label\">Jenis Reklame</label>" +
                                                "<input type=\"hidden\" id='"+FrmRekJenis.fieldNames[FrmRekJenis.FRM_FIELD_REK_JENIS_ID]+"' name='"+FrmRekJenis.fieldNames[FrmRekJenis.FRM_FIELD_REK_JENIS_ID]+"' class=\"form-control\" value='"+entRekJenis.getOID()+"'>\n"+
                                                "<input type=\"text\" id='"+FrmRekJenis.fieldNames[FrmRekJenis.FRM_FIELD_NAMA_REK_JENIS]+"' name='"+FrmRekJenis.fieldNames[FrmRekJenis.FRM_FIELD_NAMA_REK_JENIS]+"' class=\"form-control\" value='"+entRekJenis.getNama_rek_jenis()+"'>\n" +
                                            "</div>"+
                                        "</div>"+
                                        "<div class=\"col-md-6\">\n" +
                                            "<div class=\"form-group\">"+
                                                "<label class=\"control-label\" >Kode Reklame</label>" +
                                                "<input type=\"text\"  id='"+FrmRekJenis.fieldNames[FrmRekJenis.FRM_FIELD_KODE_REK_JENIS]+"' name='"+FrmRekJenis.fieldNames[FrmRekJenis.FRM_FIELD_KODE_REK_JENIS]+"' class=\"form-control\" value='"+entRekJenis.getKode_rek_jenis()+"'>\n" +
                                            "</div>"+
                                        "</div>"+
                                    "</div>"+
                                "</div>"
                            +"</div>"
                            + "<div class=\"col-xl-12\">"
                                + "<div class=\"card-body\">" +
                                    "<div class=\"form-row\">" +
                                        "<div class=\"col-md-6\">\n" +
                                            "<div class=\"form-group\">"+
                                                "<label class=\"control-label\" >Tarif Reklame ( % )</label>" +
                                                "<input type=\"text\" id='"+FrmRekJenis.fieldNames[FrmRekJenis.FRM_FIELD_TARIF_REK_JENIS]+"' name='"+FrmRekJenis.fieldNames[FrmRekJenis.FRM_FIELD_TARIF_REK_JENIS]+"' class=\"form-control\" value='"+entRekJenis.getTarif_rek_jenis()+"'>\n" +
                                            "</div>"+
                                        "</div>"+
                                        "<div class=\"col-md-6\">\n" +
                                            "<div class=\"form-group\">"+
                                                "<label class=\"control-label\" >Kategori</label>" +
                                                ControlCombo.draw(FrmRekJenis.fieldNames[FrmRekJenis.FRM_FIELD_ID_KATEGORI],null, ""+entRekJenis.getId_kategori(), kat_key, kat_val, "id='"+FrmRekJenis.fieldNames[FrmRekJenis.FRM_FIELD_ID_KATEGORI]+"'", "form-control")+
                                            "</div>"+
                                        "</div>"+
                                    "</div>"+
                                "</div>"
                            +"</div>"
                        + "</div>";
                out.print(dataHtml);
            }
            //=======================end show form jenis=========================
            
            //=======================show form satuan iklan===============================
            else if(type.equals("formsatuan")){
                Unit entUnit = new Unit();
                String oidunit = FRMQueryString.requestString(request,"oidunit");//get oid periode
            
                if (Long.valueOf(oidunit) != 0) {
                    Vector getSatuan = PstUnit.list(0, 0, PstUnit.fieldNames[PstUnit.FLD_UNIT_ID]+"="+Long.valueOf(oidunit), "");
                    if (getSatuan.size() >0) {
                        entUnit = (Unit) getSatuan.get(0);
                    }
                }
                String datahtml = "";
                
                datahtml = "<div class=\"row\">"
                            + "<div class=\"col-xl-12\">"
                                + "<div class=\"card-body\">" +
                                    "<div class=\"form-row\">" +
                                        "<div class=\"col-md-6\">\n" +
                                            "<div class=\"form-group\">"+
                                                "<label class=\"control-label\">Nama Satuan</label>" +
                                                "<input type=\"hidden\" id='"+FrmUnit.fieldNames[FrmUnit.FRM_FIELD_UNIT_ID]+"' name='"+FrmUnit.fieldNames[FrmUnit.FRM_FIELD_UNIT_ID]+"' value='"+entUnit.getOID()+"'>"+
                                                "<input type=\"text\" id='"+FrmUnit.fieldNames[FrmUnit.FRM_FIELD_NAME]+"' name='"+FrmUnit.fieldNames[FrmUnit.FRM_FIELD_NAME]+"' class=\"form-control\" value='"+entUnit.getName()+"'>\n" +
                                            "</div>"+
                                        "</div>"+
                                        "<div class=\"col-md-6\">\n" +
                                            "<div class=\"form-group\">"+
                                                "<label class=\"control-label\" >Kode Reklame</label>" +
                                                "<input type=\"text\" id='"+FrmUnit.fieldNames[FrmUnit.FRM_FIELD_CODE]+"' name='"+FrmUnit.fieldNames[FrmUnit.FRM_FIELD_CODE]+"' class=\"form-control\" value='"+entUnit.getCode()+"'>\n" +
                                            "</div>"+
                                        "</div>"+
                                    "</div>";
                datahtml +=    "</div>"
                            +"</div>"
                        + "</div>";
                
                out.print(datahtml);
            }
            //=======================end show satuan iklan=========================
            
            //=======================show form_master_main===============================
            else if(type.equals("form_master_main")){
                IklanMasterMain entIklanMasterMain = new IklanMasterMain();
                String oidMasterMain = FRMQueryString.requestString(request,"oidMasterMain");//get oid periode
                String oidMasterMainPeriode = FRMQueryString.requestString(request,"oidMasterMainPeriode");//get oid periode
                SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");  
                
                //dropdown lokasi
                String dropdown_lokasi = "";
                Vector lokasi_key = new Vector(1,1);
                Vector lokasi_val = new Vector(1,1);
                lokasi_key.add("");
                lokasi_val.add("--pilih--");
                lokasi_key.add("1");
                lokasi_val.add("Strategis");
                lokasi_key.add("2");
                lokasi_val.add("Tidak Strategis");
                dropdown_lokasi = ControlCombo.draw(FrmIklanMasterMain.fieldNames[FrmIklanMasterMain.FRM_FIELD_REK_LOKASI_ID],null, "", lokasi_key, lokasi_val, "id='"+FrmIklanMasterMain.fieldNames[FrmIklanMasterMain.FRM_FIELD_REK_LOKASI_ID]+"'", "form-control")+"";
                
                //dropdown jenis iklan
                String dropdown_jenis = "";
                Vector jnsrek_key = new Vector(1,1);
                Vector jnsrek_val = new Vector(1,1);
                jnsrek_key.add("");
                jnsrek_val.add("--pilih--");
                Vector listJenis= PstRekJenis.list(0, 0,"", "");
                for (int i = 0; i<listJenis.size();i++){
                    RekJenis enRekJenis = (RekJenis)listJenis.get(i);
                    jnsrek_key.add(""+enRekJenis.getOID());
                    jnsrek_val.add(""+enRekJenis.getNama_rek_jenis());
                }
                dropdown_jenis = ControlCombo.draw(FrmIklanMasterMain.fieldNames[FrmIklanMasterMain.FRM_FIELD_REK_JENIS_ID],null, "", jnsrek_key, jnsrek_val, "id='"+FrmIklanMasterMain.fieldNames[FrmIklanMasterMain.FRM_FIELD_REK_JENIS_ID]+"'", "form-control")+"";
                    
            
                if (Long.valueOf(oidMasterMain) != 0) {
                    Vector getdatoidMasterMain = PstIklanMasterMain.list(0, 0, PstIklanMasterMain.fieldNames[PstIklanMasterMain.FLD_REK_MAIN_ID]+"="+Long.valueOf(oidMasterMain), "");
                    if (getdatoidMasterMain.size() >0) {
                        entIklanMasterMain = (IklanMasterMain) getdatoidMasterMain.get(0);
                    }
                    dropdown_jenis = ControlCombo.draw(FrmIklanMasterMain.fieldNames[FrmIklanMasterMain.FRM_FIELD_REK_JENIS_ID],null, ""+entIklanMasterMain.getRek_jenis_id(), jnsrek_key, jnsrek_val, "", "form-control")+"";
                    dropdown_lokasi = ControlCombo.draw(FrmIklanMasterMain.fieldNames[FrmIklanMasterMain.FRM_FIELD_REK_LOKASI_ID],null, ""+entIklanMasterMain.getRek_lokasi(), lokasi_key, lokasi_val, "id='"+FrmIklanMasterMain.fieldNames[FrmIklanMasterMain.FRM_FIELD_REK_LOKASI_ID]+"'", "form-control")+"";
                }else{
                    Date date = new Date();  
                    entIklanMasterMain.setStart_date(date);
                    entIklanMasterMain.setEnd_date(date);
                }
                
//                String dataHtml = ""
//                        + "<input type=\"hidden\" name='"+FrmIklanMasterMain.fieldNames[FrmIklanMasterMain.FRM_FIELD_REK_MAIN_ID]+"' id='"+FrmIklanMasterMain.fieldNames[FrmIklanMasterMain.FRM_FIELD_REK_MAIN_ID]+"' value='"+entIklanMasterMain.getOID()+"'>"
//                        + "<input type=\"hidden\" name='"+FrmIklanMasterMain.fieldNames[FrmIklanMasterMain.FRM_FIELD_REK_JENIS_ID]+"_HIDDEN' id='"+FrmIklanMasterMain.fieldNames[FrmIklanMasterMain.FRM_FIELD_REK_JENIS_ID]+"_HIDDEN' value='"+entIklanMasterMain.getRek_jenis_id()+"'>"
//                        + "<input type=\"hidden\" name='"+FrmIklanMasterMain.fieldNames[FrmIklanMasterMain.FRM_FIELD_OID_MAIN_PERIODE]+"' id='"+FrmIklanMasterMain.fieldNames[FrmIklanMasterMain.FRM_FIELD_OID_MAIN_PERIODE]+"' value='"+oidMasterMainPeriode+"'>"
//                        + "Jenis Reklame \n" + dropdown_jenis +"&nbsp;&nbsp;&nbsp;&nbsp;\n" +
//"                            Lokasi\n" +dropdown_lokasi+
//"                            &nbsp;&nbsp;&nbsp;&nbsp;\n" +
//"                            Masa Berlaku\n" +
//"                            <input type=\"date\" id='"+FrmIklanMasterMain.fieldNames[FrmIklanMasterMain.FRM_FIELD_START_DATE]+"' name='"+FrmIklanMasterMain.fieldNames[FrmIklanMasterMain.FRM_FIELD_START_DATE]+"' value='"+entIklanMasterMain.getStart_date()+"'>&nbsp;&nbsp;s/d&nbsp;&nbsp;\n" +
//"                            <input type=\"date\" id='"+FrmIklanMasterMain.fieldNames[FrmIklanMasterMain.FRM_FIELD_END_DATE]+"' name='"+FrmIklanMasterMain.fieldNames[FrmIklanMasterMain.FRM_FIELD_END_DATE]+"' value='"+entIklanMasterMain.getEnd_date()+"'>"
//                        + "";
                String dataHtml = ""+
                            "<div class=\"col-lg-12\" id=\"menuSearch\">\n" +
"                                    <div class=\"row\">\n" +
"                                        <div class=\"col-sm-3\">\n" +
"                                            <div class=\"input-group mt-4\">\n" +
"                                                <span  class=\"input-group-text\">Jenis Reklame</span >\n" 
                                                 + "<input type=\"hidden\" name='"+FrmIklanMasterMain.fieldNames[FrmIklanMasterMain.FRM_FIELD_REK_MAIN_ID]+"' id='"+FrmIklanMasterMain.fieldNames[FrmIklanMasterMain.FRM_FIELD_REK_MAIN_ID]+"' value='"+entIklanMasterMain.getOID()+"'>"
                                                 + "<input type=\"hidden\" name='"+FrmIklanMasterMain.fieldNames[FrmIklanMasterMain.FRM_FIELD_REK_JENIS_ID]+"_HIDDEN' id='"+FrmIklanMasterMain.fieldNames[FrmIklanMasterMain.FRM_FIELD_REK_JENIS_ID]+"_HIDDEN' value='"+entIklanMasterMain.getRek_jenis_id()+"'>"
                                                 +"<input type=\"hidden\" name='"+FrmIklanMasterMain.fieldNames[FrmIklanMasterMain.FRM_FIELD_OID_MAIN_PERIODE]+"' id='"+FrmIklanMasterMain.fieldNames[FrmIklanMasterMain.FRM_FIELD_OID_MAIN_PERIODE]+"' value='"+oidMasterMainPeriode+"'>"+
                                                 dropdown_jenis +
"                                            </div>\n" +
"                                        </div>\n" +
"                                        <div class=\"col-sm-3\">\n" +
"                                            <div class=\"input-group mt-4\">\n" +
"                                                <span  class=\"input-group-text\">Lokasi</span >\n" +
                                                 dropdown_lokasi+
"                                            </div>\n" +
"                                        </div>\n" +
"                                        <div class=\"col-sm-6\">\n" +
"                                            <div class=\"input-group mt-4\">\n" +
"                                               <span  class=\"input-group-text\">Masa Berlaku</span >\n" +
                                                "<input type=\"date\" class=\"form-control\" id='"+FrmIklanMasterMain.fieldNames[FrmIklanMasterMain.FRM_FIELD_START_DATE]+"' name='"+FrmIklanMasterMain.fieldNames[FrmIklanMasterMain.FRM_FIELD_START_DATE]+"' value='"+formatter.format(entIklanMasterMain.getStart_date())+"'>\n" +
                                                "<input type=\"date\" class=\"form-control\" id='"+FrmIklanMasterMain.fieldNames[FrmIklanMasterMain.FRM_FIELD_END_DATE]+"' name='"+FrmIklanMasterMain.fieldNames[FrmIklanMasterMain.FRM_FIELD_END_DATE]+"' value='"+formatter.format(entIklanMasterMain.getEnd_date())+"'>"+
                                            "</div>\n" +
"                                        </div>\n" +
"                                    </div>\n" +
"                                </div>";
                out.print(dataHtml);
            }
            //=======================end form_master_main=========================
            
            //=======================show form satuan iklan===============================
            else if(type.equals("formMasterDetail")){
                IklanMasterDetail entIklanMasterDetail = new IklanMasterDetail();
                String oidMasterDetail = FRMQueryString.requestString(request,"oidMasterDetail");//get oid periode
                String oidJenis = FRMQueryString.requestString(request,"oidJenis");//get oid Jenis
                String oidMasterMain = FRMQueryString.requestString(request,"oidMasterMain");//get oid main
                
                //drop down periode pemasangan
                String drpw_periode = "";
                Vector periode_key = new Vector(1,1);
                Vector periode_val = new Vector(1,1);
                periode_key.add("");
                periode_val.add("--pilih--");
                Vector listPeriode = PstRekPeriode.list(0, 0,"", "");
                for (int i = 0; i<listPeriode.size();i++){
                    RekPeriode entRekPeriode = (RekPeriode)listPeriode.get(i);
                    periode_key.add(""+entRekPeriode.getOID());
                    periode_val.add(""+entRekPeriode.getName_rek_periode());
                }
                drpw_periode = ControlCombo.draw(FrmIklanMasterDetail.fieldNames[FrmIklanMasterDetail.FRM_FIELD_PERIODE_ID],null, "", periode_key, periode_val, "id='"+FrmIklanMasterDetail.fieldNames[FrmIklanMasterDetail.FRM_FIELD_PERIODE_ID]+"'", "form-control")+"";
                 
                //drop down Satuan periode
                String drpw_satuan = "";
                Vector satuan_key = new Vector(1,1);
                Vector satuan_val = new Vector(1,1);
                satuan_key.add("");
                satuan_val.add("--pilih--");
                Vector listSatuan = PstUnit.list(0, 0,"", "");
                for (int i = 0; i<listSatuan.size();i++){
                    Unit entuUnit = (Unit)listSatuan.get(i);
                    satuan_key.add(""+entuUnit.getOID());
                    satuan_val.add(""+entuUnit.getName());
                }
                drpw_satuan = ControlCombo.draw(FrmIklanMasterDetail.fieldNames[FrmIklanMasterDetail.FRM_FIELD_SATUAN_ID],null, "", satuan_key, satuan_val, "id='"+FrmIklanMasterDetail.fieldNames[FrmIklanMasterDetail.FRM_FIELD_SATUAN_ID]+"'", "form-control")+"";
                 
                //get tarif
                RekJenis entRekJenis = new RekJenis();
                Vector getTarif = PstRekJenis.list(0, 0, PstRekJenis.fieldNames[PstRekJenis.FLD_REK_JENIS_ID]+"="+oidJenis, "");
                if (getTarif.size()>0) {
                    entRekJenis = (RekJenis) getTarif.get(0);
                }
                
                //edit function
                if (Long.valueOf(oidMasterDetail) != 0) {
                    Vector getMasterDetail = PstIklanMasterDetail.list(0, 0, PstIklanMasterDetail.fieldNames[PstIklanMasterDetail.FLD_REK_DETAIL_ID]+"="+Long.valueOf(oidMasterDetail), "");
                    if (getMasterDetail.size() >0) {
                        entIklanMasterDetail = (IklanMasterDetail) getMasterDetail.get(0);
                    }
                    drpw_periode = ControlCombo.draw(FrmIklanMasterDetail.fieldNames[FrmIklanMasterDetail.FRM_FIELD_PERIODE_ID],null,""+entIklanMasterDetail.getPeriode_id(), periode_key, periode_val, "id='"+FrmIklanMasterDetail.fieldNames[FrmIklanMasterDetail.FRM_FIELD_PERIODE_ID]+"'", "form-control")+"";
                    drpw_satuan = ControlCombo.draw(FrmIklanMasterDetail.fieldNames[FrmIklanMasterDetail.FRM_FIELD_SATUAN_ID],null,""+entIklanMasterDetail.getSatuan_id(), satuan_key, satuan_val, "id='"+FrmIklanMasterDetail.fieldNames[FrmIklanMasterDetail.FRM_FIELD_SATUAN_ID]+"'", "form-control")+"";
                }
                String datahtml ="";
//                        + "<input type=\"hidden\" id='"+FrmIklanMasterDetail.fieldNames[FrmIklanMasterDetail.FRM_FIELD_REK_DETAIL_ID]+"' name='"+FrmIklanMasterDetail.fieldNames[FrmIklanMasterDetail.FRM_FIELD_REK_DETAIL_ID]+"' class=\"span4\" value='"+oidMasterDetail+"'>\n" 
//                        + "<input type=\"hidden\" id='"+FrmIklanMasterDetail.fieldNames[FrmIklanMasterDetail.FRM_FIELD_REK_MAIN_ID]+"' name='"+FrmIklanMasterDetail.fieldNames[FrmIklanMasterDetail.FRM_FIELD_REK_MAIN_ID]+"' class=\"span4\" value='"+oidMasterMain+"'>\n" 
//                        + "<div class=\"control-group\" style=\"margin-left: 25px;\">\n" +
//"                                    <label class=\"control-label\" for=\"\">Periode Pemasangan</label>\n" +
//"                                    <div class=\"controls\">\n" +
//                                        drpw_periode
//                                    +"</div>\n" +
//"                                </div>\n" +
//"                                <div class=\"control-group\" style=\"margin-left: 25px;\">\n" +
//"                                    <label class=\"control-label\" for=\"\">Satuan Reklame</label>\n" +
//"                                    <div class=\"controls\">\n" +
//                                        drpw_satuan
//                                    +"</div>\n" +
//"                                </div>\n" +
////"                                <div class=\"control-group\" style=\"margin-left: 25px;\">\n" +
////"                                    <label class=\"control-label\" for=\"\">Nilai Strategis</label>\n" +
////"                                    <div class=\"controls\">\n" +
////"                                        <input type=\"text\" id='"+FrmIklanMasterDetail.fieldNames[FrmIklanMasterDetail.FRM_FIELD_NILAI_STRATEGIS]+"' name='"+FrmIklanMasterDetail.fieldNames[FrmIklanMasterDetail.FRM_FIELD_NILAI_STRATEGIS]+"' class=\"span4\" value='"+entIklanMasterDetail.getNilai_strategis()+"' onkeyup=\"hitungjmlhpajak()\">\n" +
////"                                    </div>\n" +
////"                                </div>\n" +
////"                                <div class=\"control-group\" style=\"margin-left: 25px;\">\n" +
////"                                    <label class=\"control-label\" for=\"\">NJOP</label>\n" +
////"                                    <div class=\"controls\">\n" +
////"                                        <input type=\"text\" id='"+FrmIklanMasterDetail.fieldNames[FrmIklanMasterDetail.FRM_FIELD_NJOP]+"' name='"+FrmIklanMasterDetail.fieldNames[FrmIklanMasterDetail.FRM_FIELD_NJOP]+"' class=\"span4\" value='"+entIklanMasterDetail.getNjop()+"' onkeyup=\"hitungjmlhpajak()\">\n" +
////"                                    </div>\n" +
////"                                </div>\n" +
////"                                <div class=\"control-group\" style=\"margin-left: 25px;\">\n" +
////"                                    <label class=\"control-label\" for=\"\">Nilai Sewa</label>\n" +
////"                                    <div class=\"controls\">\n" +
////"                                        <input type=\"text\" id='"+FrmIklanMasterDetail.fieldNames[FrmIklanMasterDetail.FRM_FIELD_NILAI_SEWA]+"' name='"+FrmIklanMasterDetail.fieldNames[FrmIklanMasterDetail.FRM_FIELD_NILAI_SEWA]+"' class=\"span4\" value='"+entIklanMasterDetail.getNilai_sewa()+"' readonly=\"readonly\">\n" +
////"                                    </div>\n" +
////"                                </div>\n" +
//"                                <div class=\"control-group\" style=\"margin-left: 25px;\">\n" +
//"                                    <label class=\"control-label\" for=\"\">Tarif</label>\n" +
//"                                    <div class=\"controls\">\n" +
//"                                        <input type=\"text\" id='"+FrmIklanMasterDetail.fieldNames[FrmIklanMasterDetail.FRM_FIELD_TARIF]+"' name='"+FrmIklanMasterDetail.fieldNames[FrmIklanMasterDetail.FRM_FIELD_TARIF]+"' class=\"span4\" value='"+entRekJenis.getTarif_rek_jenis()+"' readonly=\"readonly\">%\n" +
//"                                    </div>\n" +
//"                                </div>\n" +
//"                                <div class=\"control-group\" style=\"margin-left: 25px;\">\n" +
//"                                    <label class=\"control-label\" for=\"\">Jumlah Pajak</label>\n" +
//"                                    <div class=\"controls\">\n" +
//"                                    </div>\n" +
//"                                </div>"
//                        + "";
                    datahtml =""+
                            "<div class=\"col-lg-12\" id=\"menuSearch\">\n" +
                                "<div class=\"row\">\n" +
                                    "<div class=\"col-sm-5\">\n" +
                                        "<div class=\"row\">\n" +
                                            "<div class=\"input-group mt-4\">\n" +
                                                "<label class=\"col-sm-6\">Periode Pemasangan</label>\n" +
                                                "<input type=\"hidden\" id='"+FrmIklanMasterDetail.fieldNames[FrmIklanMasterDetail.FRM_FIELD_REK_DETAIL_ID]+"' name='"+FrmIklanMasterDetail.fieldNames[FrmIklanMasterDetail.FRM_FIELD_REK_DETAIL_ID]+"' class=\"span4\" value='"+oidMasterDetail+"'>\n" 
                                                +"<input type=\"hidden\" id='"+FrmIklanMasterDetail.fieldNames[FrmIklanMasterDetail.FRM_FIELD_REK_MAIN_ID]+"' name='"+FrmIklanMasterDetail.fieldNames[FrmIklanMasterDetail.FRM_FIELD_REK_MAIN_ID]+"' class=\"span4\" value='"+oidMasterMain+"'>\n"+ 
                                                 drpw_periode+
                                            "</div>\n" +
                                        "</div>"+
                                        "<div class=\"row\">\n" +
                                            "<div class=\"input-group mt-4\">\n" +
                                                "<span class=\"col-sm-6\">Tarif</span >\n" +
                                                "<input type=\"text\" id='"+FrmIklanMasterDetail.fieldNames[FrmIklanMasterDetail.FRM_FIELD_TARIF]+"' name='"+FrmIklanMasterDetail.fieldNames[FrmIklanMasterDetail.FRM_FIELD_TARIF]+"' class=\"form-control\" value='"+entRekJenis.getTarif_rek_jenis()+"' readonly=\"readonly\">%\n" +
                                            "</div>\n" +
                                        "</div>"+
                                    "</div>\n" +
                                    "<div class=\"col-sm-1\">\n" +
                                    "</div>"+
                                    "<div class=\"col-sm-5\">\n" +
                                        "<div class=\"row\">\n" +
                                            "<div class=\"input-group mt-4\">\n" +
                                                "<span  class=\"col-sm-6\">Satuan Reklame</span >\n" +
                                                drpw_satuan+
                                            "</div>\n" +
                                        "</div>"+
                                        "<div class=\"row\">\n" +
                                            "<div class=\"input-group mt-4\">\n" +
                                                "<span  class=\"col-sm-6\">Jumalah Pajak</span >\n" +
                                                "<input type=\"text\" id='"+FrmIklanMasterDetail.fieldNames[FrmIklanMasterDetail.FRM_FIELD_JUMLAH_PAJAK]+"' name='"+FrmIklanMasterDetail.fieldNames[FrmIklanMasterDetail.FRM_FIELD_JUMLAH_PAJAK]+"' class=\"form-control\" value='"+entIklanMasterDetail.getJumlahPajak()+"' >\n" +
                                            "</div>\n" +
                                        "</div>"+
                                    "</div>\n" +
                                "</div>\n" +
                            "</div>";
                out.print(datahtml);
            }
            //=======================end show satuan iklan=========================
            //=======================show kategori iklan=========================
            else if(type.equals("formKat")){
                String oidKat = FRMQueryString.requestString(request,"oidKat");//get oid periode
                ReklameKategori entKategori = new ReklameKategori();
            
                if (Long.valueOf(oidKat) != 0) {
                    Vector getKatRek = PstReklameKategori.list(0, 0, PstReklameKategori.fieldNames[PstReklameKategori.FLD_ID_KATEGORI]+"="+Long.valueOf(oidKat), "");
                    if (getKatRek.size() >0) {
                        entKategori = (ReklameKategori) getKatRek.get(0);
                    }
                }
                String dataHtml = "";
                
                dataHtml = "<div class=\"row\">"
                            + "<div class=\"col-xl-12\">"
                                + "<div class=\"card-body\">" +
                                    "<div class=\"form-row\">" +
                                        "<div class=\"col-md-6\">\n" +
                                            "<div class=\"form-group\">"+
                                                "<label class=\"control-label\">Nama Kategori</label>" +
                                                "<input type='hidden' id='"+FrmReklameKategori.fieldNames[FrmReklameKategori.FRM_FIELD_ID_KATEGORI]+"' name='"+FrmReklameKategori.fieldNames[FrmReklameKategori.FRM_FIELD_ID_KATEGORI]+"' class=\"span4\" value='"+entKategori.getOID()+"'>\n"+
                                                "<input type=\"text\" id='"+FrmReklameKategori.fieldNames[FrmReklameKategori.FRM_FIELD_NAMA]+"' name='"+FrmReklameKategori.fieldNames[FrmReklameKategori.FRM_FIELD_NAMA]+"' class=\"form-control\" value='"+entKategori.getNama()+"'>\n" +
                                            "</div>"+
                                        "</div>"+
                                        "<div class=\"col-md-6\">\n" +
                                            "<div class=\"form-group\">"+
                                                "<label class=\"control-label\" >Keterangan</label>" +
                                                "<textarea  id='"+FrmReklameKategori.fieldNames[FrmReklameKategori.FRM_FIELD_KETERANGAN]+"' name='"+FrmReklameKategori.fieldNames[FrmReklameKategori.FRM_FIELD_KETERANGAN]+"' class=\"form-control\" value='"+entKategori.getKeterangan()+"'></textarea>\n" +
                                            "</div>"+
                                        "</div>"+
                                    "</div>";
                dataHtml +=    "</div>"
                            +"</div>"
                        + "</div>";
                out.print(dataHtml);
            }
            
        }
        //=======================================================END submit cmd====================================================================================== 
        
        //======================================================================cmd save=========================================================================
         if(iCommand == Command.SAVE){
            String type_save = FRMQueryString.requestString(request,"type_save");//get type save
            
            //massage
            JSONObject msgdata = new JSONObject();
            JSONArray data = new JSONArray();
            JSONArray msgs = new JSONArray();
            JSONArray Moidmain = new JSONArray();

            String msg = "";
            String status = "";
            String MoidMain = "";
            
            //=======================save edit periode=========================
            if(type_save.equals("saveperiode")){
                long oidperiode = FRMQueryString.requestLong(request,"oidperiode");//get oid periode
                PstRekPeriode pstRekPeriode = new PstRekPeriode();
                RekPeriode entRekPeriode = new RekPeriode();
                try {
                    //set date
                    DateFormat df = new SimpleDateFormat("dd-MM-yy HH:mm:ss");
                    Date dateobj = new Date();
                    //set value
                    entRekPeriode.setKode_rek_periode(FRMQueryString.requestString(request,FrmRekPeriode.fieldNames[FrmRekPeriode.FRM_FIELD_KODE_REK_PERIODE]));
                    entRekPeriode.setName_rek_periode(FRMQueryString.requestString(request,FrmRekPeriode.fieldNames[FrmRekPeriode.FRM_FIELD_NAME_REK_PERIODE]));
                    entRekPeriode.setCreate_date(dateobj);
                    entRekPeriode.setEdit_date(dateobj);
                    entRekPeriode.setQty_periode(Integer.valueOf(FRMQueryString.requestString(request,FrmRekPeriode.fieldNames[FrmRekPeriode.FRM_FIELD_QTY_PERIODE])));
                    
                    //log 
                    log_office logSysHistory = new log_office();
                    String ditail = "Name : "+entRekPeriode.getName_rek_periode()+" | Kode : "+entRekPeriode.getKode_rek_periode()+"";
                    String urlaction = url+""+AppSetting.MASTER_FOLDER+"/master_data/reklame-periode.jsp";
                    
                    //insert periode
                    long oidres = 0;
                    String wrChk = ""+PstRekPeriode.fieldNames[PstRekPeriode.FLD_NAME_REK_PERIODE]+"='"+entRekPeriode.getName_rek_periode()+"'";
                    wrChk += " AND "+PstRekPeriode.fieldNames[PstRekPeriode.FLD_KODE_REK_PERIODE]+"='"+entRekPeriode.getKode_rek_periode()+"'";
                    if(oidperiode != 0){
                        wrChk += " AND "+PstRekPeriode.fieldNames[PstRekPeriode.FLD_REK_PERIODE_ID]+"!="+oidperiode;
                    }
                    Vector chkData = PstRekPeriode.list(0, 0, wrChk, "");
                    if(chkData.size() ==  0){
                        if (Long.valueOf(oidperiode) != 0){
                            entRekPeriode.setOID(Long.valueOf(oidperiode));
                            try {
                                oidres = pstRekPeriode.updatePeriode(entRekPeriode);
                                if(oidres != 0){
                                    logSysHistory.updatetLog(oidres, ditail, PstRekPeriode.TBL_REK_PERIODE , "", urlaction, userId);
                                }else{
                                    msg = "Gagal Mengubah Data";
                                    status = ""+cmd_response.FAILED;
                                }
                            } catch (DBException ex) {
                                Logger.getLogger(ReklameAjax.class.getName()).log(Level.SEVERE, null, ex);
                            }
                        }else{
                            try {
                                oidres = pstRekPeriode.inserperiode(entRekPeriode);
                                if(oidres != 0){
                                    logSysHistory.insertLog(oidres, ditail, PstRekPeriode.TBL_REK_PERIODE , "", urlaction, userId);
                                }else{
                                    msg = "Gagal Menambah Data";
                                    status = ""+cmd_response.FAILED;
                                }
                            } catch (DBException ex) {
                                Logger.getLogger(ReklameAjax.class.getName()).log(Level.SEVERE, null, ex);
                            }
                        }

                        if (oidres != 0) {
                            msg = "";
                            status = ""+cmd_response.SUCCES;
                        }
                    }else{
                        msg = "Data Sudah Ada";
                        status = ""+cmd_response.FAILED;
                    }

                } catch (Exception e) {
                    msg = e.getMessage();
                    status = ""+cmd_response.FAILED;
                }
                

                try {
                    msgdata.put("msg", msg);
                    msgdata.put("status",status);
                } catch (JSONException ex) {
                    Logger.getLogger(AbtAjax.class.getName()).log(Level.SEVERE, null, ex);
                }
                out.print(msgdata);
            }
            //=======================end save edit periode=========================
            
            //=======================save edit jenis reklame=========================
            if(type_save.equals("savejenis")){
                long oidjenis = FRMQueryString.requestLong(request,"oidjenis");//get oid periode
                RekJenis entRekJenis = new RekJenis();
                PstRekJenis pstRekJenis = new PstRekJenis();
                //set date
                DateFormat df = new SimpleDateFormat("dd-MM-yy HH:mm:ss");
                Date dateobj = new Date();
                //set value
                entRekJenis.setNama_rek_jenis(FRMQueryString.requestString(request,FrmRekJenis.fieldNames[FrmRekJenis.FRM_FIELD_NAMA_REK_JENIS]));
                entRekJenis.setKode_rek_jenis(FRMQueryString.requestString(request,FrmRekJenis.fieldNames[FrmRekJenis.FRM_FIELD_KODE_REK_JENIS]));
                entRekJenis.setTarif_rek_jenis(Integer.valueOf(FRMQueryString.requestString(request,FrmRekJenis.fieldNames[FrmRekJenis.FRM_FIELD_TARIF_REK_JENIS])));
                entRekJenis.setCreate_date(dateobj);
                entRekJenis.setEdit_date(dateobj);
                entRekJenis.setId_kategori(Long.valueOf(FRMQueryString.requestString(request,FrmRekJenis.fieldNames[FrmRekJenis.FRM_FIELD_ID_KATEGORI])));
                
                //log 
                log_office logSysHistory = new log_office();
                String ditail = "Name : "+entRekJenis.getNama_rek_jenis()+" | Kode : "+entRekJenis.getNama_rek_jenis()+"";
                String urlaction = url+""+AppSetting.MASTER_FOLDER+"/master_data/reklame-jenis.jsp";
                
                //insert periode
                long oidres = 0;
                String wrChk = ""+PstRekJenis.fieldNames[PstRekJenis.FLD_NAMA_REK_JENIS]+"='"+entRekJenis.getNama_rek_jenis()+"'";
                wrChk += " AND "+PstRekJenis.fieldNames[PstRekJenis.FLD_KODE_REK_JENIS]+"='"+entRekJenis.getKode_rek_jenis()+"'";
                if(oidjenis != 0){
                    wrChk += " AND "+PstRekJenis.fieldNames[PstRekJenis.FLD_REK_JENIS_ID]+"!="+oidjenis;
                }
                Vector chkData = PstRekJenis.list(0, 0, wrChk, "");
                if(chkData.size() ==  0){
                    if (Long.valueOf(oidjenis) != 0){
                        entRekJenis.setOID(Long.valueOf(oidjenis));
                        try {
                            oidres = pstRekJenis.updateJenis(entRekJenis);
                            if(oidres != 0){
                                logSysHistory.updatetLog(oidres, ditail, PstRekJenis.TBL_REK_JENIS , "", urlaction, userId);
                            }else{
                                msg = "Gagal Menambah Data";
                                status = ""+cmd_response.FAILED;
                                data.put(status);
                                msgs.put(msg);
                            }
                        } catch (DBException ex) {
                            Logger.getLogger(ReklameAjax.class.getName()).log(Level.SEVERE, null, ex);
                        }
                    }else{
                        try {
                            oidres = pstRekJenis.insertExc(entRekJenis);
                            if(oidres != 0){
                                logSysHistory.insertLog(oidres, ditail, PstRekJenis.TBL_REK_JENIS , "", urlaction, userId);
                            }else{
                                msg = "Gagal Mengubah Data";
                                status = ""+cmd_response.FAILED;
                                data.put(status);
                                msgs.put(msg);
                            }
                        } catch (DBException ex) {
                            Logger.getLogger(ReklameAjax.class.getName()).log(Level.SEVERE, null, ex);
                        }
                    }
                    
                    if (oidres != 0) {
                        msg = "";
                        status = ""+cmd_response.SUCCES;
                        data.put(status);
                        msgs.put(msg);
                    }
                }else{
                    msg = "Data Sudah Ada";
                    status = ""+cmd_response.FAILED;
                    data.put(status);
                    msgs.put(msg);
                }
                
                try {
                    msgdata.put("msg", msg);
                    msgdata.put("status",status);
                } catch (JSONException ex) {
                    Logger.getLogger(AbtAjax.class.getName()).log(Level.SEVERE, null, ex);
                }
                out.print(msgdata);
            }
            //=======================end  edit jenis reklame=========================
            
             //=======================save edit satuan reklame=========================
            if(type_save.equals("savesatuan")){
                long oidsatuan = FRMQueryString.requestLong(request,"oidsatuan");//get oid periode
                CtrlUnit ctrlUnit = new CtrlUnit(request);
                String nama = FRMQueryString.requestString(request,FrmUnit.fieldNames[FrmUnit.FRM_FIELD_NAME]);
                String kode = FRMQueryString.requestString(request,FrmUnit.fieldNames[FrmUnit.FRM_FIELD_CODE]);
                
                String wrChk = ""+PstUnit.fieldNames[PstUnit.FLD_NAME]+"='"+nama+"'";
                wrChk += " AND "+PstUnit.fieldNames[PstUnit.FLD_CODE]+"='"+kode+"'";
                if(oidsatuan != 0){
                    wrChk += " AND "+PstUnit.fieldNames[PstUnit.FLD_UNIT_ID]+"!="+oidsatuan;
                }
                Vector chkData = PstUnit.list(0, 0, wrChk, "");
                if(chkData.size() ==  0){
                    ctrlUnit.action(Command.SAVE, Long.valueOf(oidsatuan),userId,url);
                    if (ctrlUnit.getRes() != 0) {
                        msg = "";
                        status = ""+cmd_response.SUCCES;
                    }else{
                        msg = "Gagal Update";
                        status = ""+cmd_response.FAILED;
                    }
                }else{
                    msg = "Data Sudah Ada";
                    status = ""+cmd_response.FAILED;
                }
                try {
                    msgdata.put("msg", msg);
                    msgdata.put("status",status);
                } catch (JSONException ex) {
                    Logger.getLogger(AbtAjax.class.getName()).log(Level.SEVERE, null, ex);
                }
                out.print(msgdata);
            }
            //=======================end  edit satuan reklame========================= 
            
            //=======================save edit saveMain reklame=========================
            if(type_save.equals("saveMain")){
                String oidmain = FRMQueryString.requestString(request,"oidmain");//get oid mastermain
                CtrlIklanMasterMain ctrlIklanMasterMain = new CtrlIklanMasterMain(request);
                //validate same data 
                if(validate_main(request) !=0 ){
                    msg = "Data Sudah Ada";
                    status = ""+cmd_response.DATA_EXIST;
                    data.put(status);
                    msgs.put(msg);
                }else{
                    long oidjenis = ctrlIklanMasterMain.action(Command.SAVE, Long.valueOf(oidmain),request);

                    if (ctrlIklanMasterMain.getRes() != 0) {
                        msg = "Berhasil Menambah";
                        MoidMain = ""+ctrlIklanMasterMain.getRes();
                        status = ""+cmd_response.SUCCES;

                        Moidmain.put(MoidMain);
                        data.put(status);
                        msgs.put(msg);
                    }else{
                        msg = "Gagal Update";
                        status = ""+cmd_response.FAILED;
                        data.put(status);
                        msgs.put(msg);
                    }
                }

                try {
                    msgdata.put("oidResSave",Moidmain);
                    msgdata.put("msg", msg);
                    msgdata.put("status",status);
                } catch (JSONException ex) {
                    Logger.getLogger(AbtAjax.class.getName()).log(Level.SEVERE, null, ex);
                }
                out.print(msgdata);
            }
            //=======================end  edit saveMain reklame========================= 
            
            //=======================save edit saveDetail reklame=========================
            if(type_save.equals("saveDetail")){
                String oidMain = FRMQueryString.requestString(request,"oidMain");//get oid detail
                String oiDetail = FRMQueryString.requestString(request,"oiDetail");//get oid detail 
                String oidPeriod = FRMQueryString.requestString(request,FrmIklanMasterDetail.fieldNames[FrmIklanMasterDetail.FRM_FIELD_PERIODE_ID]);//get oid period 
                try {
                    CtrlIklanMasterDetail ctrlIklanMasterDetail = new CtrlIklanMasterDetail(request);
                    if(validate_detail(oidPeriod,oidMain) != cmd_response.DATA_EXIST || Long.valueOf(oiDetail) !=0 ){
                        long oidjenis = ctrlIklanMasterDetail.action(Command.SAVE, Long.valueOf(oiDetail));

                        if (ctrlIklanMasterDetail.getRes() != 0) {
                            msg = "";
                            MoidMain = ""+ctrlIklanMasterDetail.getRes();
                            status = ""+cmd_response.SUCCES;

                            Moidmain.put(MoidMain);
                            data.put(status);
                            msgs.put(msg);
                        }else{
                            msg = "Gagal Update";
                            status = ""+cmd_response.FAILED;
                            data.put(status);
                            msgs.put(msg);
                        }
                    }else{
                        msg = "Periode Tersebut Sudah Ada";
                        status = ""+cmd_response.DATA_EXIST;
                        data.put(status);
                        msgs.put(msg);
                    }
                } catch (Exception e) {
                    msg = e.getMessage();
                    status = ""+cmd_response.FAILED;
                }
                try {
                    msgdata.put("oidMain",Moidmain);
                    msgdata.put("msg", msg);
                    msgdata.put("status",status);
                } catch (JSONException ex) {
                    Logger.getLogger(AbtAjax.class.getName()).log(Level.SEVERE, null, ex);
                }
                out.print(msgdata);
            }
            //=======================end  edit saveDetail reklame=========================
            
            //=======================save edit saveMasterMAinPeriode reklame=========================
            else if(type_save.equals("saveMasterMainPeriode")){
                CtrlReklame_master_main_periode ctrlReklame_master_main_periode = new CtrlReklame_master_main_periode(request);
                long oidjenis = ctrlReklame_master_main_periode.action(Command.SAVE, 0);

                if (ctrlReklame_master_main_periode.getRes() != 0) {
                    msg = "Berhasil Menambah Data,success";
                    MoidMain = ""+ctrlReklame_master_main_periode.getRes();
                    status = ""+cmd_response.SUCCES;

                    Moidmain.put(MoidMain);
                    data.put(status);
                    msgs.put(msg);
                }else{
                    msg = "Gagal Menambah Data,error";
                    status = ""+cmd_response.FAILED;
                    data.put(status);
                    msgs.put(msg);
                }
                try {
                    msgdata.put("massage", msg);
                    msgdata.put("status",status);
                } catch (JSONException ex) {
                    Logger.getLogger(AbtAjax.class.getName()).log(Level.SEVERE, null, ex);
                }
                out.print(msgdata);
            }
            
            //=======================edit save Kategori reklame=========================
            if(type_save.equals("savekat")){
                long oidkat = FRMQueryString.requestLong(request,"oidkat");//get oid periode
                CtrlReklameKategori ctrlReklameKategori = new CtrlReklameKategori(request);
                String nama = FRMQueryString.requestString(request,FrmReklameKategori.fieldNames[FrmReklameKategori.FRM_FIELD_NAMA]);
                
                String wrChk = ""+PstReklameKategori.fieldNames[PstReklameKategori.FLD_NAMA]+"='"+nama+"'";
                if(oidkat != 0){
                    wrChk += " AND "+PstReklameKategori.fieldNames[PstReklameKategori.FLD_ID_KATEGORI]+"!="+oidkat;
                }
                Vector chkData = PstReklameKategori.list(0, 0, wrChk, "");
                if(chkData.size() ==  0){
                    ctrlReklameKategori.action(Command.SAVE, Long.valueOf(oidkat),userId,url);
                    if (ctrlReklameKategori.getRes() != 0) {
                        msg = "";
                        status = ""+cmd_response.SUCCES;
                    }else{
                        msg = "Gagal Update";
                        status = ""+cmd_response.FAILED;
                    }
                }else{
                    msg = "Data Sudah Ada";
                    status = ""+cmd_response.FAILED;
                }
                try {
                    msgdata.put("msg", msg);
                    msgdata.put("status",status);
                } catch (JSONException ex) {
                    Logger.getLogger(AbtAjax.class.getName()).log(Level.SEVERE, null, ex);
                }
                out.print(msgdata);
            }
         }
         //====================================================================end cmd save============================================================================= 

        //======================================================================cmd delete=========================================================================
        else if(iCommand == Command.DELETE ){
            String type_delete = FRMQueryString.requestString(request,"type_delete");//get type save
            
            //massage
            JSONObject msgdata = new JSONObject();
            JSONArray data = new JSONArray();
            JSONArray msgs = new JSONArray();

            String msg = "";
            String status = "";
             
            //===================DELETE PERIODE=====================
            if(type_delete.equals("delperiode")){
                String oidperiode = FRMQueryString.requestString(request,"oidperiode");//get oid periode
                CtrlRekPeriode ctrlRekPeriode = new CtrlRekPeriode(request);
                long oid = ctrlRekPeriode.action(Command.DELETE, Long.valueOf(oidperiode),userId,url);
                if (ctrlRekPeriode.getresaction() != 0) {
                    msg = "";
                    status = ""+cmd_response.SUCCES;
                    data.put(status);
                    msgs.put(msg);
                }else{
                    msg = "Gagal Update";
                    status = ""+cmd_response.FAILED;
                    data.put(status);
                    msgs.put(msg);
                }

                try {
                    msgdata.put("msg", msg);
                    msgdata.put("status",status);
                } catch (JSONException ex) {
                    Logger.getLogger(AbtAjax.class.getName()).log(Level.SEVERE, null, ex);
                }
                out.print(msgdata);
            }
            //===================END DELETE PERIODE IKLAN=====================
            //===================DELETE JENIS IKLAN===========================
            else if(type_delete.equals("deljenis")){
                String oidJenis = FRMQueryString.requestString(request,"oidJenis");//get oid periode
                CtrlRekJenis ctrlRekJenis = new CtrlRekJenis(request);
                long oid = ctrlRekJenis.action(Command.DELETE, Long.valueOf(oidJenis),userId,url);
                if (ctrlRekJenis.getresaction() != 0) {
                    msg = "";
                    status = ""+cmd_response.SUCCES;
                    data.put(status);
                    msgs.put(msg);
                }else{
                    msg = "Gagal Update";
                    status = ""+cmd_response.FAILED;
                    data.put(status);
                    msgs.put(msg);
                }

                try {
                    msgdata.put("msg", msg);
                    msgdata.put("status",status);
                } catch (JSONException ex) {
                    Logger.getLogger(AbtAjax.class.getName()).log(Level.SEVERE, null, ex);
                }
                out.print(msgdata);
            }
            //===================END DELETE JENIS IKLAN=====================
            
            //===================DELETE JENIS IKLAN===========================
            else if(type_delete.equals("delsatuan")){
                String oidsatuan = FRMQueryString.requestString(request,"oidsatuan");//get oid periode
                CtrlUnit ctrlUnit = new CtrlUnit(request);
                long oid = ctrlUnit.action(Command.DELETE, Long.valueOf(oidsatuan),userId,url);
                if (ctrlUnit.getRes() != 0) {
                    msg = "";
                    status = ""+cmd_response.SUCCES;
                    data.put(status);
                    msgs.put(msg);
                }else{
                    msg = "Gagal Update";
                    status = ""+cmd_response.FAILED;
                    data.put(status);
                    msgs.put(msg);
                }

                try {
                    msgdata.put("msg", msg);
                    msgdata.put("status",status);
                } catch (JSONException ex) {
                    Logger.getLogger(AbtAjax.class.getName()).log(Level.SEVERE, null, ex);
                }
                out.print(msgdata);
            }
            //===================END DELETE JENIS IKLAN=====================
            //===================DELETE MASTERMAIN===========================
            else if(type_delete.equals("delMain")){
                String oidMain = FRMQueryString.requestString(request,"oidMain");//get oid periode
                CtrlIklanMasterMain ctrlIklanMasterMain = new CtrlIklanMasterMain(request);
                long oid = ctrlIklanMasterMain.action(Command.DELETE, Long.valueOf(oidMain),request);
                if (ctrlIklanMasterMain.getRes() != 0) {
                    String whereClause = PstIklanMasterDetail.fieldNames[PstIklanMasterDetail.FLD_REK_MAIN_ID]+"="+ctrlIklanMasterMain.getRes();
                    long oidDetail = 0;
                    try {
                        oidDetail = PstIklanMasterDetail.deleteMainId(whereClause);
                    } catch (DBException ex) {
                        Logger.getLogger(ReklameAjax.class.getName()).log(Level.SEVERE, null, ex);
                    }
                    if(oidDetail != 0){
                        msg = "";
                        status = ""+cmd_response.SUCCES;
                        data.put(status);
                        msgs.put(msg);
                    }else{
                        msg = "Gagal Delete Detail";
                        status = ""+cmd_response.FAILED;
                        data.put(status);
                        msgs.put(msg);
                    }
                }else{
                    msg = "Gagal Delete Main";
                    status = ""+cmd_response.FAILED;
                    data.put(status);
                    msgs.put(msg);
                }

                try {
                    msgdata.put("msg", msg);
                    msgdata.put("status",status);
                } catch (JSONException ex) {
                    Logger.getLogger(AbtAjax.class.getName()).log(Level.SEVERE, null, ex);
                }
                out.print(msgdata);
            }
            //===================END DELETE MASTERMAIN ===================== 
            //===================DELETE MASTERDETAIL===========================
            else if(type_delete.equals("delDetail")){
                String oidDetail = FRMQueryString.requestString(request,"oidDetail");//get oid periode
                CtrlIklanMasterDetail ctrlIklanMasterDetail = new CtrlIklanMasterDetail(request);
                long oid = ctrlIklanMasterDetail.action(Command.DELETE, Long.valueOf(oidDetail));
                if (ctrlIklanMasterDetail.getRes() != 0) {
                    msg = "";
                    status = ""+cmd_response.SUCCES;
                    data.put(status);
                    msgs.put(msg);
                }else{
                    msg = "Gagal Delete Main";
                    status = ""+cmd_response.FAILED;
                    data.put(status);
                    msgs.put(msg);
                }

                try {
                    msgdata.put("msg", msg);
                    msgdata.put("status",status);
                } catch (JSONException ex) {
                    Logger.getLogger(AbtAjax.class.getName()).log(Level.SEVERE, null, ex);
                }
                out.print(msgdata);
            }
            //===================END DELETE MASTERDETAIL ===================== 
            //===================DELETE MASTERMAINPERIODE===========================
            else if(type_delete.equals("delMasterMainPeriode")){
                String oidMasterMianPeriode = FRMQueryString.requestString(request,"oidMasterMianPeriode");//get oid periode
                CtrlReklame_master_main_periode ctrlReklame_master_main_periode = new CtrlReklame_master_main_periode(request);
                long oid = ctrlReklame_master_main_periode.action(Command.DELETE, Long.valueOf(oidMasterMianPeriode));
                if (ctrlReklame_master_main_periode.getRes() != 0) {
                    try {
                        String wrGetCountMAsterMain = PstIklanMasterMain.fieldNames[PstIklanMasterMain.FLD_OID_MAIN_PERIODE]+"="+ctrlReklame_master_main_periode.getRes()+"";
                        Vector getCountDataMain = PstIklanMasterMain.list(0, 0, wrGetCountMAsterMain, "");
                        if(getCountDataMain.size()>0){
                            for (int i = 0; i < getCountDataMain.size(); i++) {
                                IklanMasterMain entIklanMasterMain = (IklanMasterMain)getCountDataMain.get(i);
                                
                                String wrDeleteMAsterMain = PstIklanMasterMain.fieldNames[PstIklanMasterMain.FLD_REK_MAIN_ID]+"="+entIklanMasterMain.getOID()+"";
                                Long oidMasterDetail = PstIklanMasterMain.deleteMainId(wrDeleteMAsterMain);
                                String whereClause = PstIklanMasterDetail.fieldNames[PstIklanMasterDetail.FLD_REK_MAIN_ID]+"="+entIklanMasterMain.getOID();
                                long oidDetail = 0;
                                try {
                                    oidDetail = PstIklanMasterDetail.deleteMainId(whereClause);
                                } catch (DBException ex) {
                                    Logger.getLogger(ReklameAjax.class.getName()).log(Level.SEVERE, null, ex);
                                }
                            }   
                        }
                    } catch (DBException ex) {
                        msg = ex.getMessage()+",error";
                        status = ""+cmd_response.FAILED;
                        data.put(status);
                        msgs.put(msg);
                        Logger.getLogger(ReklameAjax.class.getName()).log(Level.SEVERE, null, ex);
                    }
                     msg = "Berhasil Menghapus Data,success";
                    status = ""+cmd_response.SUCCES;
                    data.put(status);
                    msgs.put(msg);
                }else{
                     msg = "Gagal Menambah Data,error";
                    status = ""+cmd_response.FAILED;
                    data.put(status);
                    msgs.put(msg);
                }

                try {
                    msgdata.put("massage", msg);
                    msgdata.put("status",status);
                } catch (JSONException ex) {
                    Logger.getLogger(AbtAjax.class.getName()).log(Level.SEVERE, null, ex);
                }
                out.print(msgdata);
            }
            //===================END DELETE MASTERMAINPERIODE ===================== 
            
            //===================DELETE JENIS IKLAN===========================
            else if(type_delete.equals("delkat")){
                String oidKat = FRMQueryString.requestString(request,"oidKat");//get oid periode
                CtrlReklameKategori ctrlReklameKategori = new CtrlReklameKategori(request);
                long oid = ctrlReklameKategori.action(Command.DELETE, Long.valueOf(oidKat),userId,url);
                if (ctrlReklameKategori.getRes() != 0) {
                    msg = "";
                    status = ""+cmd_response.SUCCES;
                    data.put(status);
                    msgs.put(msg);
                }else{
                    msg = "Gagal Update";
                    status = ""+cmd_response.FAILED;
                    data.put(status);
                    msgs.put(msg);
                }

                try {
                    msgdata.put("msg", msg);
                    msgdata.put("status",status);
                } catch (JSONException ex) {
                    Logger.getLogger(AbtAjax.class.getName()).log(Level.SEVERE, null, ex);
                }
                out.print(msgdata);
            }
            //===================END DELETE JENIS IKLAN=====================
        }
        //======================================================================END cmd delete=========================================================================  
    
    }
    //==================================================validate detail before save===============================================================================
    public static int validate_detail(String oidPeriod,String oidMain){
        int responVali = 0;
        //find same data
        String whereClause = PstIklanMasterDetail.fieldNames[PstIklanMasterDetail.FLD_PERIODE_ID]+"="+oidPeriod+" AND "
                + PstIklanMasterDetail.fieldNames[PstIklanMasterDetail.FLD_REK_MAIN_ID]+"="+oidMain;
        Vector getPeriod = PstIklanMasterDetail.list(0, 0, whereClause, "");
        if (getPeriod.size() > 0) {
            responVali = cmd_response.DATA_EXIST;
        }
        
        return responVali;
    }
    //==============================================end validate detail before save===============================================================================
    //==================================================validate main before save=================================================================================
    public static int validate_main(HttpServletRequest request){
        int responVali = 0;
        
        String oidMasterMainPeriode = FRMQueryString.requestString(request,FrmIklanMasterMain.fieldNames[FrmIklanMasterMain.FRM_FIELD_OID_MAIN_PERIODE]);
        String rekJenis = FRMQueryString.requestString(request,FrmIklanMasterMain.fieldNames[FrmIklanMasterMain.FRM_FIELD_REK_JENIS_ID]);
        String lokasi = FRMQueryString.requestString(request,FrmIklanMasterMain.fieldNames[FrmIklanMasterMain.FRM_FIELD_REK_LOKASI_ID]);
        
        String wrclause = ""+PstIklanMasterMain.fieldNames[PstIklanMasterMain.FLD_OID_MAIN_PERIODE]+"="+oidMasterMainPeriode;
        wrclause += " AND "+PstIklanMasterMain.fieldNames[PstIklanMasterMain.FLD_REK_JENIS_ID]+"="+rekJenis;
        wrclause += " AND "+PstIklanMasterMain.fieldNames[PstIklanMasterMain.FLD_REK_LOKASI_ID]+"="+lokasi;
        Vector getDetailVal = PstIklanMasterMain.list(0, 0, wrclause, "");
        for (int i = 0; i < getDetailVal.size(); i++) {
            responVali ++;
        }
        return responVali;
    }
    //==================================================end validate main before save=============================================================================
    
    //==============================================================periode reklame list=====================================================================
    public JSONObject listperiode(HttpServletRequest request, HttpServletResponse response){
        JSONObject result = new JSONObject();
       
        String[] cols = {""+PstRekPeriode.fieldNames[PstRekPeriode.FLD_KODE_REK_PERIODE]+"", 
                        ""+PstRekPeriode.fieldNames[PstRekPeriode.FLD_NAME_REK_PERIODE]+"", 
                        ""+PstRekPeriode.fieldNames[PstRekPeriode.FLD_QTY_PERIODE]+"", 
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
        
        String colName = cols[col];
        this.amount = amount;
        this.searchTerm = request.getParameter("sSearch");
        this.colName = colName;
        this.dir = dir;
        this.start = start;
        this.colOrder = col;
        
       String whereClause ="";
       
        whereClause = "";
        if (this.searchTerm == null){
            whereClause += "";                  
        }else{ 
            whereClause +=" ("+PstRekPeriode.fieldNames[PstRekPeriode.FLD_KODE_REK_PERIODE]+" like '%"+this.searchTerm+"%'";
            whereClause +=" or "+PstRekPeriode.fieldNames[PstRekPeriode.FLD_NAME_REK_PERIODE]+" like '%"+this.searchTerm+"%'";
            whereClause +=" or "+PstRekPeriode.fieldNames[PstRekPeriode.FLD_QTY_PERIODE]+" like '%"+this.searchTerm+"%'";
            whereClause += ")";
        }
      
        int total = -1;
        Vector listlistAbtPdam = PstRekPeriode.list(0, 0, whereClause, "");
        total =listlistAbtPdam.size();
        
        try {
            result = getlistperiode(total, request,whereClause);
        } catch(Exception ex){
            System.out.println(ex);
        }
       
       return result;
    }
    public JSONObject getlistperiode(int total, HttpServletRequest request,String whereClause) throws JSONException{
        int totalAfterFilter = total;
        JSONObject result = new JSONObject();
        JSONArray array = new JSONArray();
        String approot = request.getParameter("approot");
        RekPeriode entRekPeriode = new RekPeriode();
        String order ="";
        
        if (this.colOrder>=0){
            order += ""+PstRekPeriode.TBL_REK_PERIODE+"."+colName+" "+dir+"";
        }
        
        Vector listperiode = PstRekPeriode.list(start, amount, whereClause, order);
        
        for (int i =0 ; i<=listperiode.size()-1;i++){
            entRekPeriode = (RekPeriode) listperiode.get(i);
            JSONArray ja = new JSONArray();
            
            ja.put(entRekPeriode.getName_rek_periode());
            ja.put(entRekPeriode.getKode_rek_periode());
            ja.put(entRekPeriode.getQty_periode());
            ja.put("<button type=\"button\" id='btn_periode_reklame' class=\"btn btn-warning btn_periode_reklame\" value='"+entRekPeriode.getOID()+"' >Edit</button> &nbsp&nbsp "
                    + "<button type=\"button\" id='btn_del_per_reklame' class=\"btn btn-danger btn_del_per_reklame\" value='"+entRekPeriode.getOID()+"'>Delete</button>");
                    
            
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
    //================================================================END periode reklame list============================================================================

    //==============================================================jenis reklame list=====================================================================
    public JSONObject listjenis(HttpServletRequest request, HttpServletResponse response){
        JSONObject result = new JSONObject();
       
        String[] cols = {
                            "rekjns."+PstRekJenis.fieldNames[PstRekJenis.FLD_NAMA_REK_JENIS]+"", 
                            "rekkat."+PstReklameKategori.fieldNames[PstReklameKategori.FLD_NAMA]+"", 
                            "rekjns."+PstRekJenis.fieldNames[PstRekJenis.FLD_KODE_REK_JENIS]+"", 
                            "rekjns."+PstRekJenis.fieldNames[PstRekJenis.FLD_TARIF_REK_JENIS]+""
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
        
        String whereClause ="";
       
        if (this.searchTerm == null){
            whereClause += "";                  
        }else{
            whereClause +=" (rekjns."+PstRekJenis.fieldNames[PstRekJenis.FLD_NAMA_REK_JENIS]+" like '%"+this.searchTerm+"%'";
            whereClause +=" or rekjns."+PstRekJenis.fieldNames[PstRekJenis.FLD_KODE_REK_JENIS]+" like '%"+this.searchTerm+"%'";
            whereClause +=" or rekjns."+PstRekJenis.fieldNames[PstRekJenis.FLD_TARIF_REK_JENIS]+" like '%"+this.searchTerm+"%'";
            whereClause +=" or rekkat."+PstReklameKategori.fieldNames[PstReklameKategori.FLD_NAMA]+" like '%"+this.searchTerm+"%'";
            whereClause += ")";
        } 
      
        int total = -1;
        JSONArray listjenis = PstRekJenis.listJoin(0, 0, whereClause, "");
        total =listjenis.length();
        
        
        try {
            result = getlistjenis(total, request, whereClause);
        } catch(Exception ex){
            System.out.println(ex);
        }
       
       return result;
    }
    public JSONObject getlistjenis(int total, HttpServletRequest request,String whereClause) throws JSONException{
        int totalAfterFilter = total;
        JSONObject result = new JSONObject();
        JSONArray array = new JSONArray();
        String approot = request.getParameter("approot");
        JSONObject data = new JSONObject();
        String order ="";
        
        if (this.colOrder>=0){
            order += ""+PstRekJenis.TBL_REK_JENIS+"."+colName+" "+dir+"";
        }
        
        JSONArray listJenis = PstRekJenis.listJoin(0, 0, whereClause, "");
        
        for (int i =0 ; i<listJenis.length();i++){
            data = (JSONObject) listJenis.get(i);
            JSONArray ja = new JSONArray();
            
            ja.put(data.get("NAMAREK"));
            ja.put(data.get("KATEGORI"));
            ja.put(data.get("KODEREK"));
            ja.put(data.get("TARIF")+"%");
            ja.put("<button type=\"button\" id='btn_jenis_reklame' class=\"btn btn-warning btn_jenis_reklame\" value='"+data.get("OID")+"' >Edit</button> &nbsp&nbsp "
                    + "<button type=\"button\" id='btn_del_jenis_rek' class=\"btn btn-danger btn_del_jenis_rek\" value='"+data.get("OID")+"'>Delete</button>");
                    
            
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
    //================================================================END jenis reklame list============================================================================
    
    //==============================================================listsatuan reklame list=====================================================================
    public JSONObject listsatuan(HttpServletRequest request, HttpServletResponse response,String user){
        JSONObject result = new JSONObject();
       
        String[] cols = {""+PstUnit.fieldNames[PstUnit.FLD_CODE]+"", 
                        ""+PstUnit.fieldNames[PstUnit.FLD_NAME]+"",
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
        
       String whereClause ="";
       
       if(user.equals("0")){
            whereClause = "";
            if (this.searchTerm == null){
                whereClause += "";                  
            }else{
                whereClause +=" ("+PstUnit.fieldNames[PstUnit.FLD_CODE]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstUnit.fieldNames[PstUnit.FLD_NAME]+" like '%"+this.searchTerm+"%'";
                whereClause += ")";
            }
        }else{
            //whereClause = ""+PstAbtdate.TBL_ABTDATE+"."+PstAbtdate.fieldNames[PstAbtdate.FLD_USER_ID]+"='"+user+"'";
            
            if (this.searchTerm == null){
                whereClause += "";                  
            }else{
                whereClause +="AND ("+PstUnit.fieldNames[PstUnit.FLD_CODE]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstUnit.fieldNames[PstUnit.FLD_NAME]+" like '%"+this.searchTerm+"%'";
                whereClause += ")";
            }
        }   
      
        int total = -1;
        Vector listSatuan = PstUnit.list(0, 0, whereClause, "");
        total =listSatuan.size();
        String colName = cols[col];
        this.amount = amount;
        this.searchTerm = request.getParameter("sSearch");
        this.colName = colName;
        this.dir = dir;
        this.start = start;
        this.colOrder = col;
        
        try {
            result = getlistsatuan(total, request,user);
        } catch(Exception ex){
            System.out.println(ex);
        }
       
       return result;
    }
    public JSONObject getlistsatuan(int total, HttpServletRequest request,String user) throws JSONException{
        int totalAfterFilter = total;
        JSONObject result = new JSONObject();
        JSONArray array = new JSONArray();
        String approot = request.getParameter("approot");
        Unit entuUnit = new Unit();
        String order ="";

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
                 whereClause +=" ("+PstUnit.fieldNames[PstUnit.FLD_CODE]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstUnit.fieldNames[PstUnit.FLD_NAME]+" like '%"+this.searchTerm+"%'";
                whereClause += ")";
            }
        }else{
            //whereClause = ""+PstAbtdate.TBL_ABTDATE+"."+PstAbtdate.fieldNames[PstAbtdate.FLD_USER_ID]+"='"+user+"'";
            
            if (this.searchTerm == null){
                whereClause += "";                  
            }else{
                 whereClause +=" AND ("+PstUnit.fieldNames[PstUnit.FLD_CODE]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstUnit.fieldNames[PstUnit.FLD_NAME]+" like '%"+this.searchTerm+"%'";
                whereClause += ")";
            }
        }     
        
        if (this.colOrder>=0){
            order += ""+PstUnit.TBL_P2_UNIT+"."+colName+" "+dir+"";
        }
        
        Vector listSatuan = PstUnit.list(start, amount, whereClause, order);
        
        for (int i =0 ; i<=listSatuan.size()-1;i++){
            entuUnit = (Unit) listSatuan.get(i);
            JSONArray ja = new JSONArray();
            
            ja.put(entuUnit.getCode());
            ja.put(entuUnit.getName());
            ja.put("<button type=\"button\" id='btn_satuan_reklame' class=\"btn btn-warning btn_satuan_reklame\" value='"+entuUnit.getOID()+"' >Edit</button> &nbsp&nbsp "
                    + "<button type=\"button\" id='btn_del_satuan_rek' class=\"btn btn-danger btn_del_satuan_rek\" value='"+entuUnit.getOID()+"'>Delete</button>");
                    
            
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
    //================================================================END satuan reklame list============================================================================
    
    //==============================================================listmastermain reklame list=====================================================================
    public JSONObject listmastermain(HttpServletRequest request, HttpServletResponse response,String user){
        JSONObject result = new JSONObject();
        String oidMasterMainPeriode = FRMQueryString.requestString(request,"oidMasterMainPeriode");
        String schRekLokasi = FRMQueryString.requestString(request,"schRekLokasi");
        String schJenisRek = FRMQueryString.requestString(request,"schJenisRek");
       
        String[] cols = {""+PstIklanMasterMain.fieldNames[PstIklanMasterMain.FLD_REK_JENIS_ID]+"", 
                        ""+PstIklanMasterMain.fieldNames[PstIklanMasterMain.FLD_REK_LOKASI_ID]+"",
                        ""+PstIklanMasterMain.fieldNames[PstIklanMasterMain.FLD_START_DATE]+"",
                        ""+PstIklanMasterMain.fieldNames[PstIklanMasterMain.FLD_END_DATE]+"",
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
        
       String whereClause ="";
       
       if(user.equals("0")){
            whereClause = "";
            if (this.searchTerm == null){
                whereClause += "";                  
            }else{
                whereClause +=" ("+PstIklanMasterMain.fieldNames[PstIklanMasterMain.FLD_REK_JENIS_ID]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstIklanMasterMain.fieldNames[PstIklanMasterMain.FLD_REK_LOKASI_ID]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstIklanMasterMain.fieldNames[PstIklanMasterMain.FLD_START_DATE]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstIklanMasterMain.fieldNames[PstIklanMasterMain.FLD_END_DATE]+" like '%"+this.searchTerm+"%'";
                whereClause += ")";
            }
        }else{
            //whereClause = ""+PstAbtdate.TBL_ABTDATE+"."+PstAbtdate.fieldNames[PstAbtdate.FLD_USER_ID]+"='"+user+"'"; 
            
            if (this.searchTerm == null){
                whereClause += "";                  
            }else{
                whereClause +=" AND ("+PstIklanMasterMain.fieldNames[PstIklanMasterMain.FLD_REK_JENIS_ID]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstIklanMasterMain.fieldNames[PstIklanMasterMain.FLD_REK_LOKASI_ID]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstIklanMasterMain.fieldNames[PstIklanMasterMain.FLD_START_DATE]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstIklanMasterMain.fieldNames[PstIklanMasterMain.FLD_END_DATE]+" like '%"+this.searchTerm+"%'";
                whereClause += ")";
            }
        }   
       
        if(!oidMasterMainPeriode.equals("") || !oidMasterMainPeriode.equals("0")){
            whereClause += " AND "+PstIklanMasterMain.fieldNames[PstIklanMasterMain.FLD_OID_MAIN_PERIODE]+"="+oidMasterMainPeriode+"";
        }
        if(!schRekLokasi.equals("")){
            whereClause += " AND "+PstIklanMasterMain.fieldNames[PstIklanMasterMain.FLD_REK_LOKASI_ID]+"="+schRekLokasi+"";
        }
        if(!schJenisRek.equals("")){
            whereClause += " AND "+PstIklanMasterMain.fieldNames[PstIklanMasterMain.FLD_REK_JENIS_ID]+"="+schJenisRek+"";
        }
      
        int total = -1;
        Vector listmastermain = PstIklanMasterMain.list(0, 0, whereClause, "");
        total =listmastermain.size();
        String colName = cols[col];
        this.amount = amount;
        this.searchTerm = request.getParameter("sSearch");
        this.colName = colName;
        this.dir = dir;
        this.start = start;
        this.colOrder = col;
        
        try {
            result = getlistmastermain(total, request,user,whereClause);
        } catch(Exception ex){
            System.out.println(ex);
        }
       
       return result;
    }
    public JSONObject getlistmastermain(int total, HttpServletRequest request,String user,String whereClause) throws JSONException{
        int totalAfterFilter = total;
        JSONObject result = new JSONObject();
        JSONArray array = new JSONArray();
        String approot = request.getParameter("approot");
        IklanMasterMain entikIklanMasterMain = new IklanMasterMain();
        String order ="";
        
        if (this.colOrder>=0){
            order += ""+PstIklanMasterMain.TBL_IKLAN_MASTER_MAIN+"."+colName+" "+dir+"";
        }
        
        Vector listmastermain = PstIklanMasterMain.list(start, amount, whereClause, order);
        
        for (int i =0 ; i<=listmastermain.size()-1;i++){
            entikIklanMasterMain = (IklanMasterMain) listmastermain.get(i);
            JSONArray ja = new JSONArray();
            
            //get nama jenis reklame
            Vector getnamereklame = PstRekJenis.list(0, 0, PstRekJenis.fieldNames[PstRekJenis.FLD_REK_JENIS_ID]+"="+entikIklanMasterMain.getRek_jenis_id(), "");
            if (getnamereklame.size()>0) {
                RekJenis entRekJenis = (RekJenis) getnamereklame.get(0);
                ja.put(""+entRekJenis.getNama_rek_jenis());
            }else{
                ja.put("Data Tidak Relevan");
            }
            //get jenis lokasi
            if (entikIklanMasterMain.getRek_lokasi() == 1) {
                ja.put("Strategis");
            }else if(entikIklanMasterMain.getRek_lokasi() == 2){
                ja.put("Tidak Strategis");
            }else{
                ja.put("Data Tidak Relevan");
            }
            ja.put(entikIklanMasterMain.getStart_date());
            ja.put(entikIklanMasterMain.getEnd_date());
            ja.put("<button type=\"button\" class=\"btn btn-warning btn_add_new_maindetail\" value='"+entikIklanMasterMain.getOID()+"' >Edit</button> &nbsp&nbsp "
                    + "<button type=\"button\" class=\"btn btn-danger btn_del_mastermain_rek\" value='"+entikIklanMasterMain.getOID()+"'>Delete</button>");
                    
            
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
    //================================================================END listmastermain reklame list============================================================================
    
        //==============================================================listmastermain reklame list=====================================================================
    public JSONObject listmasterdetail(HttpServletRequest request, HttpServletResponse response,String user,String oidmastermain){
        JSONObject result = new JSONObject();
       
        String[] cols = {""+PstIklanMasterDetail.fieldNames[PstIklanMasterDetail.FLD_PERIODE_ID]+"", 
                        ""+PstIklanMasterDetail.fieldNames[PstIklanMasterDetail.FLD_SATUAN_ID]+"",
                        ""+PstIklanMasterDetail.fieldNames[PstIklanMasterDetail.FLD_NILAI_STRATEGIS]+"",
                        ""+PstIklanMasterDetail.fieldNames[PstIklanMasterDetail.FLD_NJOP]+"",
                        ""+PstIklanMasterDetail.fieldNames[PstIklanMasterDetail.FLD_NILAI_SEWA]+"",
                        ""+PstIklanMasterDetail.fieldNames[PstIklanMasterDetail.FLD_TARIF]+"",
                        ""+PstIklanMasterDetail.fieldNames[PstIklanMasterDetail.FLD_JUMLAH_PAJAK]+"",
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
        
       String whereClause ="";
       
       
       if(user.equals("0")){
            whereClause = "";
            if (this.searchTerm == null){
                whereClause += "";                  
            }else{
                whereClause +=" ("+PstIklanMasterDetail.fieldNames[PstIklanMasterDetail.FLD_PERIODE_ID]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstIklanMasterDetail.fieldNames[PstIklanMasterDetail.FLD_SATUAN_ID]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstIklanMasterDetail.fieldNames[PstIklanMasterDetail.FLD_NILAI_STRATEGIS]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstIklanMasterDetail.fieldNames[PstIklanMasterDetail.FLD_NJOP]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstIklanMasterDetail.fieldNames[PstIklanMasterDetail.FLD_NILAI_SEWA]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstIklanMasterDetail.fieldNames[PstIklanMasterDetail.FLD_TARIF]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstIklanMasterDetail.fieldNames[PstIklanMasterDetail.FLD_JUMLAH_PAJAK]+" like '%"+this.searchTerm+"%'";
                whereClause += ")";
            }
        }else{
            //whereClause = ""+PstAbtdate.TBL_ABTDATE+"."+PstAbtdate.fieldNames[PstAbtdate.FLD_USER_ID]+"='"+user+"'"; 
            
            if (this.searchTerm == null){
                whereClause += "";                  
            }else{
                whereClause +=" AND ("+PstIklanMasterDetail.fieldNames[PstIklanMasterDetail.FLD_PERIODE_ID]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstIklanMasterDetail.fieldNames[PstIklanMasterDetail.FLD_SATUAN_ID]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstIklanMasterDetail.fieldNames[PstIklanMasterDetail.FLD_NILAI_STRATEGIS]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstIklanMasterDetail.fieldNames[PstIklanMasterDetail.FLD_NJOP]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstIklanMasterDetail.fieldNames[PstIklanMasterDetail.FLD_NILAI_SEWA]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstIklanMasterDetail.fieldNames[PstIklanMasterDetail.FLD_TARIF]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstIklanMasterDetail.fieldNames[PstIklanMasterDetail.FLD_JUMLAH_PAJAK]+" like '%"+this.searchTerm+"%'";
                whereClause += ")";
            }
        }   
       
        whereClause += " AND " +PstIklanMasterDetail.fieldNames[PstIklanMasterDetail.FLD_REK_MAIN_ID]+"="+oidmastermain+" ";
       
        int total = -1;
        Vector listmasterdetail = PstIklanMasterDetail.list(0, 0, whereClause, "");
        total =listmasterdetail.size();
        String colName = cols[col];
        this.amount = amount;
        this.searchTerm = request.getParameter("sSearch");
        this.colName = colName;
        this.dir = dir;
        this.start = start;
        this.colOrder = col;
        
        try {
            result = getlistmasterdetail(total, request,user,oidmastermain);
        } catch(Exception ex){
            System.out.println(ex);
        }
       
       return result;
    }
    public JSONObject getlistmasterdetail(int total, HttpServletRequest request,String user,String oidmastermain) throws JSONException{
        int totalAfterFilter = total;
        JSONObject result = new JSONObject();
        JSONArray array = new JSONArray();
        String approot = request.getParameter("approot");
        IklanMasterDetail entIklanMasterDetail = new IklanMasterDetail();
        String order ="";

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
             whereClause +=" ("+PstIklanMasterDetail.fieldNames[PstIklanMasterDetail.FLD_PERIODE_ID]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstIklanMasterDetail.fieldNames[PstIklanMasterDetail.FLD_SATUAN_ID]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstIklanMasterDetail.fieldNames[PstIklanMasterDetail.FLD_NILAI_STRATEGIS]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstIklanMasterDetail.fieldNames[PstIklanMasterDetail.FLD_NJOP]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstIklanMasterDetail.fieldNames[PstIklanMasterDetail.FLD_NILAI_SEWA]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstIklanMasterDetail.fieldNames[PstIklanMasterDetail.FLD_TARIF]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstIklanMasterDetail.fieldNames[PstIklanMasterDetail.FLD_JUMLAH_PAJAK]+" like '%"+this.searchTerm+"%'";
                whereClause += ")";
            }
        }else{
            //whereClause = ""+PstAbtdate.TBL_ABTDATE+"."+PstAbtdate.fieldNames[PstAbtdate.FLD_USER_ID]+"='"+user+"'"; 
            
            if (this.searchTerm == null){
                whereClause += "";                  
            }else{
                whereClause +=" AND ("+PstIklanMasterDetail.fieldNames[PstIklanMasterDetail.FLD_PERIODE_ID]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstIklanMasterDetail.fieldNames[PstIklanMasterDetail.FLD_SATUAN_ID]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstIklanMasterDetail.fieldNames[PstIklanMasterDetail.FLD_NILAI_STRATEGIS]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstIklanMasterDetail.fieldNames[PstIklanMasterDetail.FLD_NJOP]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstIklanMasterDetail.fieldNames[PstIklanMasterDetail.FLD_NILAI_SEWA]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstIklanMasterDetail.fieldNames[PstIklanMasterDetail.FLD_TARIF]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstIklanMasterDetail.fieldNames[PstIklanMasterDetail.FLD_JUMLAH_PAJAK]+" like '%"+this.searchTerm+"%'";
                whereClause += ")";
            }
        }     
       
       whereClause += " AND " +PstIklanMasterDetail.fieldNames[PstIklanMasterDetail.FLD_REK_MAIN_ID]+"="+oidmastermain+" ";
        
        if (this.colOrder>=0){
            order += ""+PstIklanMasterDetail.TBL_IKLAN_MASTER_DETAIL+"."+colName+" "+dir+"";
        }
        
        Vector listmasterdetail = PstIklanMasterDetail.list(start, amount, whereClause, order);
        
        for (int i =0 ; i<=listmasterdetail.size()-1;i++){
            entIklanMasterDetail = (IklanMasterDetail) listmasterdetail.get(i);
            JSONArray ja = new JSONArray();
            
            //get periode name
            Vector getPeriodName = PstRekPeriode.list(0, 0, PstRekPeriode.fieldNames[PstRekPeriode.FLD_REK_PERIODE_ID]+"="+entIklanMasterDetail.getPeriode_id(), "");
            if(getPeriodName.size()>0){
                RekPeriode enPeriode = (RekPeriode) getPeriodName.get(0);
                ja.put(enPeriode.getName_rek_periode());
            }else{
                ja.put("Data Tidak Relevan");
            }
            
            //rupiah format
            String patterns = "###,###.###";
            DecimalFormat rupiah = new DecimalFormat(patterns);
            
            //get satuan name
            Vector getSatuanName = PstUnit.list(0, 0, PstUnit.fieldNames[PstUnit.FLD_UNIT_ID]+"="+entIklanMasterDetail.getSatuan_id(), "");
            if(getSatuanName.size()>0){
                Unit entUnit = (Unit) getSatuanName.get(0);
                ja.put(entUnit.getName());
            }else{
                ja.put("Data Tidak Relevan");
            }
            
//            ja.put("Rp."+rupiah.format(entIklanMasterDetail.getNilai_strategis()));
//            ja.put("Rp."+rupiah.format(entIklanMasterDetail.getNjop()));
//            ja.put("Rp."+rupiah.format(entIklanMasterDetail.getNilai_sewa()));
            ja.put(entIklanMasterDetail.getTarif()+"%");
            ja.put("Rp."+rupiah.format(entIklanMasterDetail.getJumlahPajak()));
            ja.put("<button type=\"button\" id='btn_tbhnilai_maindetail' class=\"btn btn-warning btn_tbhnilai_maindetail diss_edt_deta\" value='"+entIklanMasterDetail.getOID()+"' >Edit</button> &nbsp&nbsp "
                    + "<button type=\"button\" id='btn_del_masterdetail_rek' class=\"btn btn-danger btn_del_masterdetail_rek diss_del_deta\" value='"+entIklanMasterDetail.getOID()+"'>Delete</button>");
                    
            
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
    //================================================================END listmastermain reklame list============================================================================
    
    //==============================================================listmastermain periode reklame list=====================================================================
    public JSONObject listMasterMainPeriode(HttpServletRequest request, HttpServletResponse response,String user){
        JSONObject result = new JSONObject();
       
        String[] cols = {""+PstReklame_master_main_periode.fieldNames[PstReklame_master_main_periode.FLD_NAMA_PERIODE]+"", 
                        ""+PstReklame_master_main_periode.fieldNames[PstReklame_master_main_periode.FLD_CREATE_DATE]+"",
                        "Action"};
      
        int amount = 10;
        int start = 0;
        int col = 0;
        String dir = "desc";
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
            if (!sdir.equals("desc")){
                dir = "desc";
            }else{
                dir = "asc";
            }
        }
        
       String whereClause ="";
       
       if(user.equals("0")){
            whereClause = "";
            if (this.searchTerm == null){
                whereClause += "";                  
            }else{
                whereClause +=" ("+PstReklame_master_main_periode.fieldNames[PstReklame_master_main_periode.FLD_NAMA_PERIODE]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstReklame_master_main_periode.fieldNames[PstReklame_master_main_periode.FLD_CREATE_DATE]+" like '%"+this.searchTerm+"%'";
                whereClause += ")";
            }
        }else{
            //whereClause = ""+PstAbtdate.TBL_ABTDATE+"."+PstAbtdate.fieldNames[PstAbtdate.FLD_USER_ID]+"='"+user+"'"; 
            
            if (this.searchTerm == null){
                whereClause += "";                  
            }else{
                whereClause +=" AND ("+PstReklame_master_main_periode.fieldNames[PstReklame_master_main_periode.FLD_NAMA_PERIODE]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstReklame_master_main_periode.fieldNames[PstReklame_master_main_periode.FLD_CREATE_DATE]+" like '%"+this.searchTerm+"%'";
                whereClause += ")";
            }
        }   
      
        int total = -1;
        Vector listmastermain = PstReklame_master_main_periode.list(0, 0, whereClause, "");
        total =listmastermain.size();
        String colName = cols[col];
        this.amount = amount;
        this.searchTerm = request.getParameter("sSearch");
        this.colName = colName;
        this.dir = dir;
        this.start = start;
        this.colOrder = col;
        
        try {
            result = getListMasterMainPeriode(total, request,user,whereClause);
        } catch(Exception ex){
            System.out.println(ex);
        }
       
       return result;
    }
    public JSONObject getListMasterMainPeriode(int total, HttpServletRequest request,String user,String wrClause) throws JSONException{
        int totalAfterFilter = total;
        JSONObject result = new JSONObject();
        JSONArray array = new JSONArray();
        String approot = request.getParameter("approot");
        Reklame_master_main_periode entReklame_master_main_periode = new Reklame_master_main_periode();
        String order ="";

        String whereClause = "";
        
        if(user.equals("0")){
            whereClause = "";
        }else{
            
        }
        
        if (this.colOrder>=0){
            order += ""+PstReklame_master_main_periode.TBL_REKLAME_MASTER_MAIN_PERIODE+"."+colName+" "+dir+"";
        }
        
        Vector listmasterMainPeriode = PstReklame_master_main_periode.list(start, amount, wrClause, order);
        
        for (int i =0 ; i<=listmasterMainPeriode.size()-1;i++){
            entReklame_master_main_periode = (Reklame_master_main_periode) listmasterMainPeriode.get(i);
            JSONArray ja = new JSONArray();
            
            String wrCountData = ""+PstIklanMasterMain.fieldNames[PstIklanMasterMain.FLD_OID_MAIN_PERIODE]+"="+entReklame_master_main_periode.getOID();
            int data = PstIklanMasterMain.countDataMain(0, 0, wrCountData, "");
            
            ja.put(entReklame_master_main_periode.getNama_periode());
            ja.put(entReklame_master_main_periode.getCreate_date());
            if(data>0){
                ja.put("<button type=\"button\" id='btnAddNewMainPeriode' class=\"btn btn-warning btnAddNewMainPeriode\" value='"+entReklame_master_main_periode.getOID()+"' >Edit Tarif</button> &nbsp&nbsp "
                    + "<button type=\"button\" id='btnDelNewMainPeriode' class=\"btn btn-danger btnDelNewMainPeriode\" value='"+entReklame_master_main_periode.getOID()+"'>Delete</button>");
            }else{
                ja.put("<button type=\"button\" id='btnAddNewMainPeriode' class=\"btn btn-success btnAddNewMainPeriode\" value='"+entReklame_master_main_periode.getOID()+"' >Tambah Tarif</button> &nbsp&nbsp "
                    + "<button type=\"button\" id='btnDelNewMainPeriode' class=\"btn btn-danger btnDelNewMainPeriode\" value='"+entReklame_master_main_periode.getOID()+"'>Delete</button>");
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
    //================================================================END listmastermain periode reklame list============================================================================
    
    //==============================================================kategori reklame list=====================================================================
    public JSONObject listkategori(HttpServletRequest request, HttpServletResponse response,String user){
        JSONObject result = new JSONObject();
       
        String[] cols = {""+PstReklameKategori.fieldNames[PstReklameKategori.FLD_NAMA]+"", 
                        ""+PstReklameKategori.fieldNames[PstReklameKategori.FLD_KETERANGAN]+""};
      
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
        
       String whereClause ="";
       
        whereClause = "";
        if (this.searchTerm == null){
            whereClause += "";                  
        }else{
            whereClause +=" ("+PstReklameKategori.fieldNames[PstReklameKategori.FLD_NAMA]+" like '%"+this.searchTerm+"%'";
            whereClause +=" or "+PstReklameKategori.fieldNames[PstReklameKategori.FLD_KETERANGAN]+" like '%"+this.searchTerm+"%'";
            whereClause += ")";
        }
      
        int total = -1;
        Vector listKat = PstReklameKategori.list(0, 0, whereClause, "");
        total =listKat.size();
        
        try {
            result = getlistkategori(total, request,whereClause);
        } catch(Exception ex){
            System.out.println(ex);
        }
       
       return result;
    }
    public JSONObject getlistkategori(int total, HttpServletRequest request,String whereClause) throws JSONException{
        int totalAfterFilter = total;
        JSONObject result = new JSONObject();
        JSONArray array = new JSONArray();
        String approot = request.getParameter("approot");
        ReklameKategori entKategori = new ReklameKategori();
        String order ="";
        
        if (this.colOrder>=0){
            order += ""+colName+" "+dir+"";
        }
        
        Vector listKat = PstReklameKategori.list(start, amount, whereClause, order);
        
        for (int i =0 ; i<=listKat.size()-1;i++){
            entKategori = (ReklameKategori) listKat.get(i);
            JSONArray ja = new JSONArray();
            
            ja.put(entKategori.getNama());
            ja.put(entKategori.getKeterangan());
            ja.put("<button type=\"button\" id='btn_kat_reklame' class=\"btn btn-warning btn_kat_reklame\" value='"+entKategori.getOID()+"' >Edit</button> &nbsp&nbsp "
                    + "<button type=\"button\" id='btn_del_kat_rek' class=\"btn btn-danger btn_del_kat_rek\" value='"+entKategori.getOID()+"'>Delete</button>");
                    
            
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
    //================================================================END kategori reklame list=======================================================================
    @Override 
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        int iCommand = Integer.parseInt(request.getParameter("command"));
        if (iCommand==Command.LOAD){
            int table = Integer.parseInt(request.getParameter("table"));
            if (table==1){
                //table rekalme periode
                JSONObject result = new JSONObject();
                
                result = listperiode(request, response);
                response.setContentType("application/json");
                response.setHeader("Cache-Control", "no-store");
                PrintWriter out = response.getWriter();
                out.print(result);
            }else if (table==2){
                //table rekalme periode
                JSONObject result = new JSONObject();
                
                result = listjenis(request, response);
                response.setContentType("application/json");
                response.setHeader("Cache-Control", "no-store");
                PrintWriter out = response.getWriter();
                out.print(result);
            }else if (table==3){
                //table satuan periode
                JSONObject result = new JSONObject();
                String user = request.getParameter("user");
                
                result = listsatuan(request, response,user);
                response.setContentType("application/json");
                response.setHeader("Cache-Control", "no-store");
                PrintWriter out = response.getWriter();
                out.print(result);
            }else if (table==4){
                //table master main
                JSONObject result = new JSONObject();
                String user = request.getParameter("user");
                
                result = listmastermain(request, response,user);
                response.setContentType("application/json");
                response.setHeader("Cache-Control", "no-store");
                PrintWriter out = response.getWriter();
                out.print(result);
            }else if (table==5){
                //table master detail
                JSONObject result = new JSONObject();
                String user = request.getParameter("user");
                String oidmastermain = request.getParameter("oidmastermain");
                
                result = listmasterdetail(request, response,user,oidmastermain);
                response.setContentType("application/json");
                response.setHeader("Cache-Control", "no-store");
                PrintWriter out = response.getWriter();
                out.print(result);
            }else if (table==6){
                //table master detail
                JSONObject result = new JSONObject();
                String user = request.getParameter("user");
                
                result = listMasterMainPeriode(request, response,user);
                response.setContentType("application/json");
                response.setHeader("Cache-Control", "no-store");
                PrintWriter out = response.getWriter();
                out.print(result);
            }else if (table==7){
                //table master detail
                JSONObject result = new JSONObject();
                String user = request.getParameter("user");
                
                result = listkategori(request, response,user);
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

