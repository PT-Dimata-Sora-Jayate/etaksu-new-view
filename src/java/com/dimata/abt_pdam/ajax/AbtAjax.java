/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.dimata.abt_pdam.ajax;

import com.dimata.cmd_response;
import com.dimata.common.entity.system.SystemProperty;
import com.dimata.gui.jsp.ControlCombo;
import com.dimata.qdep.db.DBException;
import com.dimata.qdep.form.FRMQueryString;
import com.dimata.util.Command;
import com.dimata.wponline.entity.abt.ABTJenis;
import com.dimata.wponline.entity.abt.ABTMasterDetail;
import com.dimata.wponline.entity.abt.AbtMasterMain;
import com.dimata.wponline.entity.abt.PstABTJenis;
import com.dimata.wponline.entity.abt.PstABTMasterDetail;
import com.dimata.wponline.entity.abt.PstAbtMasterMain;
import com.dimata.wponline.form.abt.CtrlAbtMasterMain;
import com.dimata.wponline.form.abt.FrmABTMasterDetail;
import com.dimata.wponline.form.abt.FrmAbtMasterMain;
import com.dimata.wpupload.entity.esptpd.updateDenda;
import com.dimata.wpupload.entity.kategoriUsaha.Kategori;
import com.dimata.wpupload.entity.kategoriUsaha.PstKategori;
import com.dimata.wpupload.entity.wpnamabadan.PstSubjenisusaha;
import com.dimata.wpupload.entity.wpnamabadan.Subjenisusaha;
import com.dimata.wpupload.form.esptpd.FrmESPTPD;

import java.io.IOException;
import java.io.PrintWriter;
import java.text.DateFormat;
import java.text.DecimalFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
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
 * @author made wira s
 */
public class AbtAjax extends HttpServlet {
    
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
        
        if(iCommand == Command.SUBMIT){//action submit like show from 
            
             String type = FRMQueryString.requestString(request,"type");
             String oidAbtPdam = FRMQueryString.requestString(request,"oidAbtPdam");
             String parentoid = FRMQueryString.requestString(request,"parentoid");
             String jangkauan = FRMQueryString.requestString(request,"jangkauan");
             String type_show_form = FRMQueryString.requestString(request,"typefrom");
             SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd"); 
             
             int typefrom = (type_show_form == "") ? 0:Integer.valueOf(type_show_form);
            
            if (type.equals("addAbtpdam")) {
                AbtMasterMain entAbtMasterMain1 = new AbtMasterMain();
                AbtMasterMain getDate = new AbtMasterMain();
                AbtMasterMain entAbtMasterMain = new AbtMasterMain();
                //set drop down jangkauan 
                Vector jng_key = new Vector(1,1);
                Vector jng_val = new Vector(1,1);
                jng_key.add("99");
                jng_val.add("--pilih--");
                Vector listsubjenis= PstABTJenis.list(0, 0,"", "");
                for (int i = 0; i<listsubjenis.size();i++){
                    ABTJenis entABTJenis = (ABTJenis)listsubjenis.get(i);
                    jng_key.add(""+entABTJenis.getOID());
                    jng_val.add(""+entABTJenis.getAbtJenisNama());
                }

                String whereClause = "";
                String dropdown = "";

                //werclause
                if(typefrom == cmd_response.ADD_DATA_SAME){//validasi dropdown jangkau sudah ada di tanggal yg berbeda
                    whereClause = PstAbtMasterMain.fieldNames[PstAbtMasterMain.FLD_ABT_ID]+"="+oidAbtPdam+" ";
                    dropdown = ControlCombo.draw(FrmAbtMasterMain.fieldNames[FrmAbtMasterMain.FRM_FIELD_ABT_JANGKAUAN],"", "", jng_key, jng_val, "", "form-control")+"";
                }else{
                    whereClause = PstAbtMasterMain.fieldNames[PstAbtMasterMain.FLD_ABT_ID]+"="+oidAbtPdam+" and "+PstAbtMasterMain.fieldNames[PstAbtMasterMain.FLD_ABT_JANGKAUAN]+"="+jangkauan+" ";
                    dropdown = ControlCombo.draw(FrmAbtMasterMain.fieldNames[FrmAbtMasterMain.FRM_FIELD_ABT_JANGKAUAN],"", ""+entAbtMasterMain.getABT_JANGKAUAN() , jng_key, jng_val, "", "form-control")+"";
                }
            
                if(Long.valueOf(oidAbtPdam) != 0){
                    Vector listlistAbtPdam = PstAbtMasterMain.list(0, 0, whereClause, "");
                    if(listlistAbtPdam.size() > 0){
                        getDate = (AbtMasterMain) listlistAbtPdam.get(0);
                        entAbtMasterMain1 = (AbtMasterMain) listlistAbtPdam.get(0);
//                        Vector getDateData = PstAbtMasterMain.list(0, 0, PstAbtMasterMain.fieldNames[PstAbtMasterMain.FLD_ABT_ID]+"="+entAbtMasterMain1.getpARENT_ABT(), "");
//                        if(getDateData.size()>0){
//                            getDate = (AbtMasterMain) getDateData.get(0);
//                        }
                    }
                }else{
                    Date date = new Date();  
                    getDate.setSTART_DATE(date);
                    getDate.setEND_DATE(date);
                }
                //dropdown saat menambah data dalam 1 periode yg sama
                if(typefrom == cmd_response.ADD_DATA_SAME){
                    Vector listjangkauan = PstAbtMasterMain.listjangkauan(0, 0, PstAbtMasterMain.fieldNames[PstAbtMasterMain.FLD_START_DATE]+" like '%"+entAbtMasterMain1.getSTART_DATE()+"%' and "+PstAbtMasterMain.fieldNames[PstAbtMasterMain.FLD_END_DATE]+" like '%"+entAbtMasterMain1.getEND_DATE()+"%'","","GROUP BY "+PstAbtMasterMain.fieldNames[PstAbtMasterMain.FLD_ABT_JANGKAUAN]);
                    if (listjangkauan.size() >0) {
                        String data = "";
                        for (int a =0 ; a<=listjangkauan.size()-1;a++){
                            entAbtMasterMain = (AbtMasterMain) listjangkauan.get(a);
                            if(a < listjangkauan.size()-1){//jika a lebih kecil dari size data
                                data += entAbtMasterMain.getABT_JANGKAUAN()+",";
                            }else{
                                data += entAbtMasterMain.getABT_JANGKAUAN();
                            }
                        }
                        String wherecla = " "+PstABTJenis.fieldNames[PstABTJenis.FLD_ABT_JENIS_ID]+" NOT IN("+data+")";
                        jng_key = new Vector(1,1);
                        jng_val = new Vector(1,1);
                        Vector listsubjenis1 = PstABTJenis.list(0, 0,wherecla, "");
                        for (int i = 0; i<listsubjenis1.size();i++){
                            ABTJenis entABTJenis = (ABTJenis)listsubjenis1.get(i);
                            jng_key.add(""+entABTJenis.getOID());
                            jng_val.add(""+entABTJenis.getAbtJenisNama());
                        }
                    dropdown = ControlCombo.draw(FrmAbtMasterMain.fieldNames[FrmAbtMasterMain.FRM_FIELD_ABT_JANGKAUAN],"", "", jng_key, jng_val, "", "form-control")+"";
                    }
                }else{
                    dropdown = ControlCombo.draw(FrmAbtMasterMain.fieldNames[FrmAbtMasterMain.FRM_FIELD_ABT_JANGKAUAN],"", ""+entAbtMasterMain1.getABT_JANGKAUAN() , jng_key, jng_val, "", "form-control")+"";
                }
                String btndelete = "<button type=\"button\" id='btndeletechild' class=\"btn btn-danger btndeletechild\" data-jangkau='"+entAbtMasterMain.getABT_JANGKAUAN()+"'  value='"+entAbtMasterMain1.getOID()+"'>Delete</button>";
//                String data = ""+btndelete
//                        + "<table>\n" +
//                        "<input type=\"hidden\" name='"+FrmAbtMasterMain.fieldNames[FrmAbtMasterMain.FRM_FIELD_ABT_ID]+"' id='edt_date' value='"+entAbtMasterMain1.getOID()+"'>\n" +            
//                        "<input type=\"hidden\" name='edt_jangkau' id='edt_jangkau' value='"+entAbtMasterMain1.getABT_JANGKAUAN()+"'>\n" + 
//                        "<input type=\"hidden\" name='edt_jangkau' id='parentOid' value='"+parentoid+"'>\n" +   
//                        "<input type=\"hidden\" name='before_startdate' id='before_startdate' value='"+getDate.getSTART_DATE()+"'>\n" +        
//                        "<input type=\"hidden\" name='before_enddate' id='before_enddate' value='"+getDate.getEND_DATE()+"'>\n" +    
//                        "<input type=\"hidden\" name='change_input' id='change_input' value='123'>\n" +    
//"                                        <tr>\n" +
//"                                            <td>Jangkauan</td>\n" +
//"                                            <td>\n"+
//                                                dropdown
//                                            + "</td>\n" +
//"                                        </tr>\n" +
//"                                        <tr>\n" +
//"                                            <td>massa berlaku</td>\n" +
//"                                            <td>&nbsp;&nbsp;<input type=\"date\" class ='form-control' name='"+FrmAbtMasterMain.fieldNames[FrmAbtMasterMain.FRM_FIELD_START_DATE]+"' id='"+FrmAbtMasterMain.fieldNames[FrmAbtMasterMain.FRM_FIELD_START_DATE]+"' value='"+getDate.getSTART_DATE()+"'>   s/d   <input type=\"date\" class ='form-control'  name='"+FrmAbtMasterMain.fieldNames[FrmAbtMasterMain.FRM_FIELD_END_DATE]+"' id='"+FrmAbtMasterMain.fieldNames[FrmAbtMasterMain.FRM_FIELD_END_DATE]+"' value='"+getDate.getEND_DATE()+"'></td>\n" +
//"                                        </tr>\n" +
//"                                        <tr>\n" +
//"                                            <td colspan=\"2\">"
//                        + "<div style=\"display: none\" id='con_btn_remove'><button type=\"button\" class='btn btn-success' id='remove_disabled_abtpdam'>Update Tanggal</button></div>"
//                        + "<div  style=\"display: none\" id='con_btn_update'><button type=\"button\" class='btn btn-success' id='saveupdate_abtpdam'>Save</button>&nbsp;&nbsp;<button type=\"button\" class='btn btn-warning' id='cancleupdate_abtpdam'>Cancle</button></div>"
//                        + "<br/><button type=\"button\" class='btn btn-success' id='add_date_abtpdam'>Save</button>"
//                        + "</td>\n" +
//"                                        </tr>\n" +
//"                                </table>\n";
                
                String data = "<div class=\"row\">"
                            + "<div class=\"col-xl-12\">"
                                + "<div class=\"card-body\">" +
                                    "<div class=\"form-row\">" +
                                         "<div class=\"col-md-12\">\n" +
                                            "<div class=\"form-group\">"+
                                            btndelete+
                                            "</div>"+
                                        "</div>"+
                                    "</div>"+
                                    "<div class=\"form-row\">" +
                                        "<div class=\"col-md-6\">\n" +
                                            "<div class=\"form-group\">"+
                                                "<label class=\"control-label\">Jangkauan</label>" +
                                                "<input type=\"hidden\" name='"+FrmAbtMasterMain.fieldNames[FrmAbtMasterMain.FRM_FIELD_ABT_ID]+"' id='edt_date' value='"+entAbtMasterMain1.getOID()+"'>\n" +            
                                                "<input type=\"hidden\" name='edt_jangkau' id='edt_jangkau' value='"+entAbtMasterMain1.getABT_JANGKAUAN()+"'>\n" + 
                                                "<input type=\"hidden\" name='edt_jangkau' id='parentOid' value='"+parentoid+"'>\n" +   
                                                "<input type=\"hidden\" name='before_startdate' id='before_startdate' value='"+getDate.getSTART_DATE()+"'>\n" +        
                                                "<input type=\"hidden\" name='before_enddate' id='before_enddate' value='"+getDate.getEND_DATE()+"'>\n" +    
                                                "<input type=\"hidden\" name='change_input' id='change_input' value='123'>\n" +  
                                                dropdown+
                                            "</div>"+
                                        "</div>"+
                                        "<div class=\"col-md-6\">\n" +
                                            "<div class=\"form-group\">"+
                                                "<label class=\"control-label\" >Cretae Date</label>" +
                                                "<div class=\"form-row\">"+
                                                    "<div class=\"col-md-12\">\n" +
                                                        "<input type=\"date\" class ='form-control' name='"+FrmAbtMasterMain.fieldNames[FrmAbtMasterMain.FRM_FIELD_START_DATE]+"' id='"+FrmAbtMasterMain.fieldNames[FrmAbtMasterMain.FRM_FIELD_START_DATE]+"' value='"+formatter.format(getDate.getSTART_DATE())+"'>"+
                                                    "</div>"+
                                                    "<div class=\"col-md-6\" style='display: none;'>\n" +
                                                        "<input type=\"date\" class ='form-control'  name='"+FrmAbtMasterMain.fieldNames[FrmAbtMasterMain.FRM_FIELD_END_DATE]+"' id='"+FrmAbtMasterMain.fieldNames[FrmAbtMasterMain.FRM_FIELD_END_DATE]+"' value='"+formatter.format(getDate.getEND_DATE())+"'>"+
                                                    "</div>"+
                                                "</div>"+
                                            "</div>"+
                                        "</div>"+
                                    "</div>"+
                                     "<div class=\"form-row\">" +
                                         "<div class=\"col-md-12\">\n" +
                                            "<div class=\"form-group\">"+
                                                "<div style=\"display: none\" id='con_btn_remove'><button type=\"button\" class='btn btn-success' id='remove_disabled_abtpdam'>Update Tanggal</button></div>"
                                                + "<div  style=\"display: none\" id='con_btn_update'><button type=\"button\" class='btn btn-success' id='saveupdate_abtpdam'>Save</button>&nbsp;&nbsp;<button type=\"button\" class='btn btn-warning' id='cancleupdate_abtpdam'>Cancle</button></div>"
                                                + "<br/><button type=\"button\" class='btn btn-success' id='add_date_abtpdam'>Save</button>"+
                                            "</div>"+
                                        "</div>"+
                                    "</div>";
                data +=         "</div>"
                            +"</div>"
                        + "</div>";
                response.getWriter().print(data);
            }else if(type.equals("addfromabtpdam")){
                AbtMasterMain entAbtMasterMain = new AbtMasterMain();
                Subjenisusaha entSubjenisusaha = new Subjenisusaha();
//                JenisUsaha enJenisUsaha = new JenisUsaha();
                Kategori entKategori = new Kategori();
                ABTMasterDetail enABTMasterDetail = new ABTMasterDetail();
                
                String oiddate = FRMQueryString.requestString(request,"date");
                String type_jangkauan = FRMQueryString.requestString(request,"jangkau");
                String oid_edit_tarif = FRMQueryString.requestString(request,"oidtarif");
                String oid_edit_date = FRMQueryString.requestString(request,"oiddates");
                String table = "";
                
                //get date
                Vector listgetdate = PstAbtMasterMain.list(0, 0, PstAbtMasterMain.fieldNames[PstAbtMasterMain.FLD_ABT_ID]+"="+oiddate+"", "");
                if(listgetdate.size() > 0){
                    entAbtMasterMain = (AbtMasterMain) listgetdate.get(0);
                    
                    //header
                    table += "<table border=\"1\">\n" +
"                                        <tr>\n" +
"                                            <td colspan=\"2\"><center>Kelompok Wajib Pajak</center></td>\n" +
"                                            <td colspan='50'><center>Di Dalam Jangkauan PDAM</center></td>\n" +
"                                        </tr>"
                                         + "<tr>\n" +
"                                            <td colspan=\"2\"></td>\n";
                    //get range data untuk header
                    Vector listgetrange1 = PstAbtMasterMain.list(0, 0, PstAbtMasterMain.fieldNames[PstAbtMasterMain.FLD_START_DATE]+" like '%"+entAbtMasterMain.getSTART_DATE()+"%' and "+PstAbtMasterMain.fieldNames[PstAbtMasterMain.FLD_END_DATE]+" like '%"+entAbtMasterMain.getEND_DATE()+"%' and "+PstAbtMasterMain.fieldNames[PstAbtMasterMain.FLD_ABT_JANGKAUAN]+"="+type_jangkauan+" and "+PstAbtMasterMain.fieldNames[PstAbtMasterMain.FLD_PARENT_ABT]+"<>0", "");
                    if (listgetrange1.size() > 0) {
                        for (int d =0 ; d<=listgetrange1.size()-1;d++){
                            entAbtMasterMain = (AbtMasterMain) listgetrange1.get(d);
                                if(oid_edit_date.equals("") || oid_edit_date == null){
                                    table += "<td><button value='"+entAbtMasterMain.getOID()+"' style='width: 100%;border: none' class='btn btn-outline-secondary btn_edt_date css_edt_range'>"+entAbtMasterMain.getRANGE_START()+" s/d "+entAbtMasterMain.getRANGE_END()+"</button></td>";
                                }else{
                                    if(entAbtMasterMain.getOID() == Long.parseLong(oid_edit_date)){
                                        table += "<td>"+
                                                    "<form name='"+FrmAbtMasterMain.FRM_NAME_ABT_MASTER_MAIN+"' id='"+FrmAbtMasterMain.FRM_NAME_ABT_MASTER_MAIN+"_1' >\n" +
                                                        "<div class=\"form-row\">" +
                                                            "<div class=\"col-md-3\">\n" +
                                                                    "<input type=\"hidden\" id='"+FrmAbtMasterMain.fieldNames[FrmAbtMasterMain.FRM_FIELD_ABT_ID]+"' name='"+FrmAbtMasterMain.fieldNames[FrmAbtMasterMain.FRM_FIELD_ABT_ID]+"' value='"+entAbtMasterMain.getOID()+"'>\n" +
                                                                    "<input type=\"text\" class='form-control' name='"+FrmAbtMasterMain.fieldNames[FrmAbtMasterMain.FRM_FIELD_RANGE_START]+"' id='"+FrmAbtMasterMain.fieldNames[FrmAbtMasterMain.FRM_FIELD_RANGE_START]+"' value='"+entAbtMasterMain.getRANGE_START()+"'>"+
                                                            "</div>"+
                                                            "<div class=\"col-md-1\">\n" +
                                                                "s/d"+
                                                            "</div>"+
                                                            "<div class=\"col-md-3\">\n" +
                                                                    "<input type=\"text\" class='form-control' name='"+FrmAbtMasterMain.fieldNames[FrmAbtMasterMain.FRM_FIELD_RANGE_END]+"' id='"+FrmAbtMasterMain.fieldNames[FrmAbtMasterMain.FRM_FIELD_RANGE_END]+"' value='"+entAbtMasterMain.getRANGE_END()+"'> "+
                                                            "</div>"+
                                                            "<div class=\"col-md-1\">\n" +
                                                                "<button type='button' class='btn btm-sm btn-success' id='btn_save_date'>Save</button>" +
                                                            "</div>"+
                                                        "</div>"+
"                                                   </form>"
                                                + "</td>";
                                    }else{
                                        table += "<td><button value='"+entAbtMasterMain.getOID()+"' class='btn btn-outline-secondary btn_edt_date css_edt_range'>"+entAbtMasterMain.getRANGE_START()+" s/d "+entAbtMasterMain.getRANGE_END()+"</button></td>";
                                    }
                                }
                                
                        }
                    }
                    table += "</tr>\n";//penutup range
                    
                    //get jenis usaha
                    Vector listgetusaha = PstKategori.list(0, 0, "", "");
                    if (listgetusaha.size() > 0) {

                        for (int a =0 ; a<=listgetusaha.size()-1;a++){
                            entKategori = (Kategori) listgetusaha.get(a);
                            //jenis usaha
                            table += "<tr>\n" +
"                                            <td colspan=\"2\">\n" +
"                                               <center>"+entKategori.getName()+"</center>\n" +
"                                            </td>"
                                    + "</tr>\n";
                            //get kategori usaha  
                            Vector listgetkategoriusaha = PstSubjenisusaha.list(0, 0, PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_KATEGORI_ID]+"="+entKategori.getOID(), "");
                            if(listgetkategoriusaha.size() >0){
                                for (int b =0 ; b<=listgetkategoriusaha.size()-1;b++){
                                    entSubjenisusaha = (Subjenisusaha) listgetkategoriusaha.get(b);
                                    //sub jenis usaha
                                    table +="<tr>\n"
                                            + "<td>&nbsp;&nbsp;</td>\n" +
"                                            <td> &nbsp;&nbsp;" +
"                                                "+entSubjenisusaha.getNama()+"\n" +
"                                            </td>\n";
                                    //get range data
                                    Vector listgetrange = PstAbtMasterMain.list(0, 0, PstAbtMasterMain.fieldNames[PstAbtMasterMain.FLD_START_DATE]+" like '%"+entAbtMasterMain.getSTART_DATE()+"%' and "+PstAbtMasterMain.fieldNames[PstAbtMasterMain.FLD_END_DATE]+" like '%"+entAbtMasterMain.getEND_DATE()+"%' and "+PstAbtMasterMain.fieldNames[PstAbtMasterMain.FLD_ABT_JANGKAUAN]+"="+type_jangkauan+"", "");
                                    if (listgetrange.size() > 0) {
                                        for (int c =0 ; c<=listgetrange.size()-1;c++){
                                            entAbtMasterMain = (AbtMasterMain) listgetrange.get(c);
                                            
                                            //get tarif sql
                                            Vector listgettarif = PstABTMasterDetail.list(0, 0, PstABTMasterDetail.fieldNames[PstABTMasterDetail.FLD_ABT_MAIN_ID]+"="+entAbtMasterMain.getOID()+" and "+PstABTMasterDetail.fieldNames[PstABTMasterDetail.FLD_USAHA_ID]+"="+entSubjenisusaha.getNomor()+"", "");
                                            
                                            //get tarif
                                            if (listgettarif.size() > 0) {
                                                enABTMasterDetail = (ABTMasterDetail) listgettarif.get(0);
                                                //jika oid tarif kosong
                                                if(oid_edit_tarif.equals("") || oid_edit_tarif == null){
                                                     table +="<td>"
                                                        + "<button value='"+enABTMasterDetail.getOID()+"' style='width: 100%;border: none' class='btn btn-outline-secondary btn_edit_tarif css_tarif'>"+enABTMasterDetail.getAbtTarif()+"/m3</button>" +
        "                                            </td>";
                                                }else
                                                    if(enABTMasterDetail.getOID() == Long.parseLong(oid_edit_tarif)){//jika oid sama berubah menjadi form
                                                        table += "<td>"+
                                                                    "<form name='"+FrmABTMasterDetail.FRM_NAME_ABT_MASTER_DETAIL+"' method='post' id='"+FrmABTMasterDetail.FRM_NAME_ABT_MASTER_DETAIL+"'>\n" +
                                                                        "<div class=\"form-row\">" +
                                                                            "<div class=\"col-md-9\">\n" +
                                                                                "<input type=\"hidden\" id='"+FrmABTMasterDetail.fieldNames[FrmABTMasterDetail.FRM_FIELD_ABT_DETAIL_ID]+"' name='"+FrmABTMasterDetail.fieldNames[FrmABTMasterDetail.FRM_FIELD_ABT_DETAIL_ID]+"' value='"+enABTMasterDetail.getOID()+"'>\n" +
                                                                                "<input type=\"hidden\" id='"+FrmABTMasterDetail.fieldNames[FrmABTMasterDetail.FRM_FIELD_ABT_MAIN_ID]+"' name='"+FrmABTMasterDetail.fieldNames[FrmABTMasterDetail.FRM_FIELD_ABT_MAIN_ID]+"' value='"+enABTMasterDetail.getAbtMainId()+"'>\n" +
                                                                                "<input type=\"hidden\" id='"+FrmABTMasterDetail.fieldNames[FrmABTMasterDetail.FRM_FIELD_USAHA_ID]+"' name='"+FrmABTMasterDetail.fieldNames[FrmABTMasterDetail.FRM_FIELD_USAHA_ID]+"' value='"+enABTMasterDetail.getUsahaId()+"'>\n" +
                                                                                "<input type=\"text\" class=\"form-control\" name='"+FrmABTMasterDetail.fieldNames[FrmABTMasterDetail.FRM_FIELD_ABT_TARIF]+"' id='"+FrmABTMasterDetail.fieldNames[FrmABTMasterDetail.FRM_FIELD_ABT_TARIF]+"' value='"+enABTMasterDetail.getAbtTarif()+"'>\n" +
                                                                            "</div>"+
                                                                            "<div class=\"col-md-2\">\n" +
                                                                                "/m3"+
                                                                            "</div>"+
                                                                        "</div>"+
        "                                                           </form>"+
                                                                "</td>";
                                                    }else{//jika tidak
                                                        table +="<td>"
                                                         + "<button value='"+enABTMasterDetail.getOID()+"' style='width: 100%;border: none' class='btn btn-outline-secondary btn_edit_tarif css_tarif'>"+enABTMasterDetail.getAbtTarif()+"/m3</button>" +
        "                                               </td>";
                                                    }
                                                }
                                            }
                                    }else{
                                        table += "<td>Data Tidak Relevan</td>";
                                    }
                                    table += "</tr>";
                                }
                            }
                        }
                    }
                }
                table += "</table>";
                response.getWriter().print(table);
            }
        }else if(iCommand == Command.DELETE){
            //respon delete date
            JSONObject msgdata = new JSONObject();
            JSONArray data = new JSONArray();
            JSONArray msgs = new JSONArray();
            JSONArray oid_date = new JSONArray();
            JSONArray oid_jangkau = new JSONArray();
        
            String msg = "";
            String status = "";
            String oiddate = "";
            String oidjangkau = "";
            
            String type_del = FRMQueryString.requestString(request,"type_del");//type delete child or parent 
            String oid_parent = FRMQueryString.requestString(request,"oidparentdel");//type delete child or parent 
            String jangkauan = FRMQueryString.requestString(request,"jangkauan");//jangkauan
            
            if(type_del.equals("parent")){
                long resparent = 0;
                try {
                    //delete parent
                    resparent = PstAbtMasterMain.deleteExc(Long.valueOf(oid_parent));
                } catch (DBException ex) {
                    Logger.getLogger(AbtAjax.class.getName()).log(Level.SEVERE, null, ex);
                }
                if(resparent != 0){
                    //delete tarif
                    long restarif = 1;
                    Vector oiddeltarif = PstAbtMasterMain.list(0, 0, PstAbtMasterMain.fieldNames[PstAbtMasterMain.FLD_PARENT_ABT]+"="+resparent, "");//get abtmain id for del tarif
                    if (oiddeltarif.size() >0 ) {
                        AbtMasterMain entAbtMasterMain = new AbtMasterMain();
                        for (int i = 0; i <= oiddeltarif.size()-1; i++) {
                            entAbtMasterMain = (AbtMasterMain) oiddeltarif.get(i);
                            try {
                                restarif = PstABTMasterDetail.deleteTarif(entAbtMasterMain.getOID());
                            } catch (DBException ex) {
                                Logger.getLogger(AbtAjax.class.getName()).log(Level.SEVERE, null, ex);
                            }
                            if (restarif == 0) {
                                msg = "Gagal delete parent";
                                status = ""+cmd_response.FAILED;
                                break;
                            }
                        }
                    }
                    if(restarif!=0){
                        long child = 0;
                        //del child
                        String whereClause = PstAbtMasterMain.fieldNames[PstAbtMasterMain.FLD_PARENT_ABT]+" = "+Long.valueOf(oid_parent);
                        try {
                            child = PstAbtMasterMain.deleteChild(whereClause);
                        } catch (DBException ex) {
                            Logger.getLogger(AbtAjax.class.getName()).log(Level.SEVERE, null, ex);
                        }
                        if (child != 0) {
                            msg = "";
                            status = ""+cmd_response.SUCCES;
                        }else{
                            msg = "Gagal delete child";
                            status = ""+cmd_response.FAILED;
                        }
                    }
                }else{
                    msg = "Gagal delete parent";
                    status = ""+cmd_response.FAILED;
                }
                
                //respon
                try {
                    msgdata.put("msg", msg);
                    msgdata.put("status",status);

                } catch (JSONException ex) {
                    Logger.getLogger(AbtAjax.class.getName()).log(Level.SEVERE, null, ex);
                }
                response.getWriter().print(msgdata);
                
            }else if(type_del.equals("child")){
                AbtMasterMain entAbtMasterMain = new AbtMasterMain();
                Vector getparent = PstAbtMasterMain.list(0, 0, PstAbtMasterMain.fieldNames[PstAbtMasterMain.FLD_ABT_ID]+"="+oid_parent, "");//get oid parent
                if(getparent.size() > 0){
                    entAbtMasterMain = (AbtMasterMain) getparent.get(0);
                    //delete tarif
                   long restarif = 0;
                   Vector oiddeltarif = PstAbtMasterMain.list(0, 0, PstAbtMasterMain.fieldNames[PstAbtMasterMain.FLD_PARENT_ABT]+"="+entAbtMasterMain.getpARENT_ABT()+" and "+PstAbtMasterMain.fieldNames[PstAbtMasterMain.FLD_ABT_JANGKAUAN]+"="+jangkauan, "");//get abtmain id for del tarif
                   if (oiddeltarif.size() >0 ) {
                       for (int i = 0; i <= oiddeltarif.size()-1; i++) {
                           entAbtMasterMain = (AbtMasterMain) oiddeltarif.get(i);
                           try {
                               restarif = PstABTMasterDetail.deleteTarif(entAbtMasterMain.getOID());
                           } catch (DBException ex) {
                               Logger.getLogger(AbtAjax.class.getName()).log(Level.SEVERE, null, ex);
                           }
                       }
                    }else{
                        msg = "Gagal Delete Tarif";
                        status = ""+cmd_response.FAILED;
                    }
                   if (restarif != 0) {
                       long child = 0;
                       String whereClause1 = PstAbtMasterMain.fieldNames[PstAbtMasterMain.FLD_PARENT_ABT]+" = "+entAbtMasterMain.getpARENT_ABT()+""
                                            + " AND "
                                            + ""+PstAbtMasterMain.fieldNames[PstAbtMasterMain.FLD_ABT_JANGKAUAN]+" = "+jangkauan;
                       //del child
                       try {
                           child = PstAbtMasterMain.deleteChild(whereClause1);
                       } catch (DBException ex) {
                           Logger.getLogger(AbtAjax.class.getName()).log(Level.SEVERE, null, ex);
                       }
                       if (child != 0) {
                           msg = "";
                           status = ""+cmd_response.SUCCES;
                       }else{
                           msg = "Gagal delete child";
                           status = ""+cmd_response.FAILED;
                       }
                   }
                }else{
                    msg = "Gagal get parent";
                    status = ""+cmd_response.FAILED;
                }
                
                //respon
                try {
                    msgdata.put("msg", msg);
                    msgdata.put("status",status);

                } catch (JSONException ex) {
                    Logger.getLogger(AbtAjax.class.getName()).log(Level.SEVERE, null, ex);
                }
                response.getWriter().print(msgdata);
            }
        
        }else if(iCommand == Command.SAVE){
            
            String type = FRMQueryString.requestString(request,"type");
            String oidAbtPdam = FRMQueryString.requestString(request,"oidAbtPdam");
            String jangkauan = FRMQueryString.requestString(request,FrmAbtMasterMain.fieldNames[FrmAbtMasterMain.FRM_FIELD_ABT_JANGKAUAN]);
            
            if(type.equals("savenewabtpdam")){//inser parent and child and tarif
                Subjenisusaha enSubjenisusaha = new Subjenisusaha();
                AbtMasterMain entAbtMasterMain = new AbtMasterMain();
                ABTMasterDetail enABTMasterDetail = new ABTMasterDetail();
                PstABTMasterDetail pstABTMasterDetail = new PstABTMasterDetail();
                String parentdata = FRMQueryString.requestString(request,"parentdata");
                String typeinput = FRMQueryString.requestString(request,"typeinput");
                String samedate = FRMQueryString.requestString(request,"samedate");//jika dalam 1 perode ada 2 jangkauan 
                JSONObject msgdata = new JSONObject();
                
                String oid_parent_exist = FRMQueryString.requestString(request,FrmAbtMasterMain.fieldNames[FrmAbtMasterMain.FRM_FIELD_ABT_ID]);
                    
                    long oids = 0;
                    //insert child and tarif
                    if(parentdata.equals("0") || typeinput.equals("1")){
                        //get parent id
                        AbtMasterMain enAbtMasterMain = new AbtMasterMain();
                        Vector listjangkauan = PstAbtMasterMain.list(0, 0, PstAbtMasterMain.fieldNames[PstAbtMasterMain.FLD_ABT_ID]+"="+oidAbtPdam, "");
                        if (listjangkauan.size()>0) {
                            enAbtMasterMain = (AbtMasterMain) listjangkauan.get(0);
                            
                            //insert child
                            oids = insertabtchild(request, response, "0",0);
                            if(samedate.equals("1")){
                                entAbtMasterMain.setpARENT_ABT(Long.valueOf(oidAbtPdam));
                            }else{
                                entAbtMasterMain.setpARENT_ABT(enAbtMasterMain.getpARENT_ABT());
                            }
                            entAbtMasterMain.setOID(oids);

                            try {//update child kolom parent
                                PstAbtMasterMain.updateparent(entAbtMasterMain);
                            } catch (DBException ex) {
                                Logger.getLogger(AbtAjax.class.getName()).log(Level.SEVERE, null, ex);
                            }

                             //insert tarif
                            if (oids != 0) {
                                //get kategori usaha  
                                Vector listgetkategoriusaha = PstSubjenisusaha.list(0, 0, "", "");
                                for (int i =0 ; i<=listgetkategoriusaha.size()-1;i++){
                                    enSubjenisusaha = (Subjenisusaha) listgetkategoriusaha.get(i);

                                    enABTMasterDetail.setAbtMainId(oids);
                                    enABTMasterDetail.setAbtTarif(0);
                                    enABTMasterDetail.setUsahaId(enSubjenisusaha.getNomor());

                                    try {
                                        pstABTMasterDetail.insertTarif(enABTMasterDetail);
                                    } catch (DBException ex) {
                                        Logger.getLogger(AbtAjax.class.getName()).log(Level.SEVERE, null, ex);
                                    }
                                }
                            }
                        }else{
                        }
                    }else{//insert parent , child and tarif
                        //validasi periode date
                        long oid_validate = validate_date2(request,Long.valueOf(0),Long.valueOf(oidAbtPdam),Long.valueOf(jangkauan),jangkauan);
                        if(oid_validate != cmd_response.DATA_EXIST){
                            
                            long oid = insertabt(request, response, oidAbtPdam,1);//inset paren

                            oids = insertabtchild(request, response, oidAbtPdam,0);//insert child
                            entAbtMasterMain.setOID(oids);
                            entAbtMasterMain.setpARENT_ABT(oid);

                            //update child paren
                            try {
                                PstAbtMasterMain.updateparent(entAbtMasterMain);
                            } catch (DBException ex) {
                                Logger.getLogger(AbtAjax.class.getName()).log(Level.SEVERE, null, ex);
                            }

                            //insert tarif
                            if (oid != 0) {
                                //get kategori usaha  
                                Vector listgetkategoriusaha = PstSubjenisusaha.list(0, 0, "", "");
                                for (int i =0 ; i<=listgetkategoriusaha.size()-1;i++){
                                    enSubjenisusaha = (Subjenisusaha) listgetkategoriusaha.get(i);

                                    enABTMasterDetail.setAbtMainId(oids);
                                    enABTMasterDetail.setAbtTarif(0);
                                    enABTMasterDetail.setUsahaId(enSubjenisusaha.getNomor());

                                    try {
                                        pstABTMasterDetail.insertTarif(enABTMasterDetail);
                                    } catch (DBException ex) {
                                        Logger.getLogger(AbtAjax.class.getName()).log(Level.SEVERE, null, ex);
                                    }
                                }
                            }
                        }else{
                            try {
                                msgdata.put("status",cmd_response.DATA_EXIST);
                            } catch (JSONException ex) {
                                Logger.getLogger(AbtAjax.class.getName()).log(Level.SEVERE, null, ex);
                            }
                            response.getWriter().print(msgdata);
                        }
                    }
            }else if(type.equals("edit_tarif")){
                //get oidterif and tarif
                String oidtarif = FRMQueryString.requestString(request,FrmABTMasterDetail.fieldNames[FrmABTMasterDetail.FRM_FIELD_ABT_DETAIL_ID]);
                String Tarif = FRMQueryString.requestString(request,FrmABTMasterDetail.fieldNames[FrmABTMasterDetail.FRM_FIELD_ABT_TARIF]);
                
                ABTMasterDetail enABTMasterDetail = new ABTMasterDetail();
                enABTMasterDetail.setOID(Long.valueOf(oidtarif));
                enABTMasterDetail.setAbtTarif(Integer.valueOf(Tarif));
                
                JSONObject msgdata = new JSONObject();
                JSONArray data = new JSONArray();
                JSONArray msgs = new JSONArray();
                
                String msg = "";
                String status = "";
                
                PstABTMasterDetail pstABTMasterDetail = new PstABTMasterDetail();
                long oid_tarif = 0;
                try {
                    oid_tarif = pstABTMasterDetail.updateTarif(enABTMasterDetail);//update tarif
                } catch (DBException ex) {
                    Logger.getLogger(AbtAjax.class.getName()).log(Level.SEVERE, null, ex);
                }
                
                if (oid_tarif != 0) {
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


                response.getWriter().print(msgdata);
            }else if(type.equals("edit_date")){
                //get oidterif and tarif
                String oidrange = FRMQueryString.requestString(request,FrmAbtMasterMain.fieldNames[FrmAbtMasterMain.FRM_FIELD_ABT_ID]);
                String Start_range = FRMQueryString.requestString(request,FrmAbtMasterMain.fieldNames[FrmAbtMasterMain.FRM_FIELD_RANGE_START]);
                String End_range = FRMQueryString.requestString(request,FrmAbtMasterMain.fieldNames[FrmAbtMasterMain.FRM_FIELD_RANGE_END]);
                
                AbtMasterMain entAbtMasterMain = new AbtMasterMain();
                entAbtMasterMain.setOID(Long.parseLong(oidrange));
                entAbtMasterMain.setRANGE_START(Integer.valueOf(Start_range));
                entAbtMasterMain.setRANGE_END(Integer.valueOf(End_range));
                
                JSONObject msgdata = new JSONObject();
                JSONArray data = new JSONArray();
                JSONArray msgs = new JSONArray();
                
                String msg = "";
                String status = "";
                
                PstAbtMasterMain pstAbtMasterMain = new PstAbtMasterMain();
                long oid_range = 0;
                try {
                    oid_range = pstAbtMasterMain.updaterange(entAbtMasterMain);
                } catch (DBException ex) {
                    Logger.getLogger(AbtAjax.class.getName()).log(Level.SEVERE, null, ex);
                }
                
                if (oid_range != 0) {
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


                response.getWriter().print(msgdata);
            }else if(type.equals("update_date")){
                DateFormat format = new SimpleDateFormat("yyyy-MM-dd");
                //get oidterif and tarif
                String oidrange = FRMQueryString.requestString(request,FrmAbtMasterMain.fieldNames[FrmAbtMasterMain.FRM_FIELD_ABT_ID]);
                //old
                String oldStatr_date = FRMQueryString.requestString(request,"before_startdate");
                String oldEnd_date = FRMQueryString.requestString(request,"before_enddate");
                //new
                String Statr_date = FRMQueryString.requestString(request,FrmAbtMasterMain.fieldNames[FrmAbtMasterMain.FRM_FIELD_START_DATE]);
                String End_date = FRMQueryString.requestString(request,FrmAbtMasterMain.fieldNames[FrmAbtMasterMain.FRM_FIELD_END_DATE]);
                String jangkauan_oid = FRMQueryString.requestString(request,"jangkauan_oid");
                String jangkauan_oid_old = FRMQueryString.requestString(request,"edt_jangkau");
                //parent oid 
                String parentOid = FRMQueryString.requestString(request,"parentOid");
                
                AbtMasterMain entAbtMasterMain = new AbtMasterMain();
                entAbtMasterMain.setOID(Long.parseLong(oidrange));
                entAbtMasterMain.setpARENT_ABT(Long.parseLong(parentOid));
                
                //set set
                try {
                    Date dtStart = format.parse(Statr_date);
                    entAbtMasterMain.setSTART_DATE(dtStart);
                    Date dtEnd = format.parse(End_date);
                    entAbtMasterMain.setEND_DATE(dtEnd);
                    entAbtMasterMain.setABT_JANGKAUAN(Long.valueOf(jangkauan_oid));
                } catch (ParseException ex) {
                    Logger.getLogger(AbtAjax.class.getName()).log(Level.SEVERE, null, ex);
                }
                
                
                JSONObject msgdata = new JSONObject();
                JSONArray data = new JSONArray();
                JSONArray msgs = new JSONArray();
                
                String msg = "";
                String status = "";
                
                PstAbtMasterMain pstAbtMasterMain = new PstAbtMasterMain();
                long oid_range = 0;
                //validate type jangkauan
                long oid_res = validate_date2(request, Long.valueOf(parentOid), Long.valueOf(oidrange),Long.valueOf(jangkauan),jangkauan_oid_old);
                if(oid_res != cmd_response.DATA_EXIST){/// || Long.valueOf(oidrange) != 0){
                    long oid_parent = 0;
                    try {
                        oid_parent = pstAbtMasterMain.updatedateParent(entAbtMasterMain);
                        oid_range = pstAbtMasterMain.updatedateChild(entAbtMasterMain,jangkauan_oid_old);
                    } catch (DBException ex) {
                        Logger.getLogger(AbtAjax.class.getName()).log(Level.SEVERE, null, ex);
                    }

                    if (oid_range != cmd_response.FAILED) {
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
                }else{
                    status = ""+cmd_response.DATA_EXIST;
                }
                try {
                        msgdata.put("msg", msg);
                        msgdata.put("status",status);

                    } catch (JSONException ex) {
                        Logger.getLogger(AbtAjax.class.getName()).log(Level.SEVERE, null, ex);
                    }
                response.getWriter().print(msgdata);
            }
        }
    }
    //validate date insert
    public int validate_date(HttpServletRequest request ,Long parentOid,Long oid_date,Long oid_jangkauan){
        //get date
        DateFormat format = new SimpleDateFormat("yyyy-MM-dd");
        String startdatein = FRMQueryString.requestString(request,FrmAbtMasterMain.fieldNames[FrmAbtMasterMain.FRM_FIELD_START_DATE]);
        String enddatein = FRMQueryString.requestString(request,FrmAbtMasterMain.fieldNames[FrmAbtMasterMain.FRM_FIELD_END_DATE]);
        Date dtStart = null,dtEnd = null;
        
        try {
            dtStart = format.parse(startdatein);
            dtEnd = format.parse(enddatein);
        } catch (ParseException ex) {
           Logger.getLogger(AbtAjax.class.getName()).log(Level.SEVERE, null, ex);
        }
        //parse todate
        SimpleDateFormat simpledateformat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        String startdate =  simpledateformat.format(dtStart);
        String enddate = simpledateformat.format(dtEnd);
        
        String whereAnd = "";
        whereAnd = PstAbtMasterMain.fieldNames[PstAbtMasterMain.FLD_ABT_ID]+"<>"+parentOid+" ";//AND "
//                +PstAbtMasterMain.fieldNames[PstAbtMasterMain.FLD_PARENT_ABT]+"<>"+oid_date;
//        Vector listlistAbtPdam2 = PstAbtMasterMain.listgroupby(0, 0, whereAnd, "");//memilih data selain data yg di update
        
        String whereClause2 = 
                " GROUP BY "+PstAbtMasterMain.fieldNames[PstAbtMasterMain.FLD_PARENT_ABT]+"";
        
        String whereClause1 = ""
                + "(("+PstAbtMasterMain.fieldNames[PstAbtMasterMain.FLD_START_DATE]+" <= '"+startdate+"') \n" +
                "AND\n" +
                "("+PstAbtMasterMain.fieldNames[PstAbtMasterMain.FLD_END_DATE]+" >= '"+enddate+"')) AND "+whereAnd;
        
        Vector listlistAbtPdam1 = PstAbtMasterMain.listgroupby(0, 0, whereClause1+" "+whereClause2, "");//jika tanggal ada dalam enddate and start date
        if(listlistAbtPdam1.size() >0){
            AbtMasterMain entAbtMasterMain = new AbtMasterMain();
            for (int i = 0; i <= listlistAbtPdam1.size()-1; i++) {
                entAbtMasterMain = (AbtMasterMain) listlistAbtPdam1.get(i);
                if (entAbtMasterMain.getABT_JANGKAUAN() == oid_jangkauan) {
                    return cmd_response.DATA_EXIST;
                }
            }
        }else{
            String whereClause = ""
                    + "("+PstAbtMasterMain.fieldNames[PstAbtMasterMain.FLD_START_DATE]+" BETWEEN '"+startdate+"' AND '"+enddate+"') \n" +
                    "OR\n" +
                    "("+PstAbtMasterMain.fieldNames[PstAbtMasterMain.FLD_END_DATE]+" BETWEEN '"+startdate+"' AND '"+enddate+"') "+whereAnd;


            Vector listlistAbtPdam = PstAbtMasterMain.listgroupby(0, 0, whereClause+" "+whereClause2, "");//jika tanggal berada di antara start date atau and date
            if(listlistAbtPdam.size() >0){
                AbtMasterMain entAbtMasterMain = new AbtMasterMain();
                for (int i = 0; i <= listlistAbtPdam.size()-1; i++) {
                    entAbtMasterMain = (AbtMasterMain) listlistAbtPdam.get(i);
                    if (entAbtMasterMain.getABT_JANGKAUAN() == oid_jangkauan) {
                        return cmd_response.DATA_EXIST;
                    }
                }
            }
        }
        return 0;
    }
    public int validate_date2(HttpServletRequest request ,Long parentOid,Long oid_date,Long oid_jangkauan,String old_jangkau){
        //get date
        long oidJangkautrue = (oid_jangkauan == Long.valueOf(old_jangkau)) ? Long.valueOf(old_jangkau) : oid_jangkauan;
        DateFormat format = new SimpleDateFormat("yyyy-MM-dd");
        String startdatein = FRMQueryString.requestString(request,FrmAbtMasterMain.fieldNames[FrmAbtMasterMain.FRM_FIELD_START_DATE]);
        String enddatein = FRMQueryString.requestString(request,FrmAbtMasterMain.fieldNames[FrmAbtMasterMain.FRM_FIELD_END_DATE]);
        Date dtStart = null,dtEnd = null;
        
        try {
            dtStart = format.parse(startdatein);
            dtEnd = format.parse(enddatein);
        } catch (ParseException ex) {
           Logger.getLogger(AbtAjax.class.getName()).log(Level.SEVERE, null, ex);
        }
        //parse todate
        SimpleDateFormat simpledateformat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        String startdate =  simpledateformat.format(dtStart);
        String enddate = simpledateformat.format(dtEnd);
        
        String WrParentId = ")";
        if(parentOid != 0){
            WrParentId = " AND "+PstAbtMasterMain.fieldNames[PstAbtMasterMain.FLD_PARENT_ABT]+" != "+parentOid+")";
        }
        
        String whereAnd = "";
        whereAnd = "("+PstAbtMasterMain.fieldNames[PstAbtMasterMain.FLD_ABT_JANGKAUAN]+" = "+oidJangkautrue+""+WrParentId;//AND "
//                +PstAbtMasterMain.fieldNames[PstAbtMasterMain.FLD_PARENT_ABT]+"<>"+oid_date; AND (`ABT_JANGKAUAN` = 0 AND `PARENT_ABT` != 504404732584229660)
//        Vector listlistAbtPdam2 = PstAbtMasterMain.listgroupby(0, 0, whereAnd, "");//memilih data selain data yg di update
        
        String whereClause2 = 
                " GROUP BY "+PstAbtMasterMain.fieldNames[PstAbtMasterMain.FLD_PARENT_ABT]+"";
        
        String whereClause1 = ""
                + "((("+PstAbtMasterMain.fieldNames[PstAbtMasterMain.FLD_START_DATE]+" BETWEEN '"+startdate+"' AND '"+enddate+"' ) \n" +
                "OR\n" +
                "("+PstAbtMasterMain.fieldNames[PstAbtMasterMain.FLD_END_DATE]+" BETWEEN '"+startdate+"' AND '"+enddate+"' ))"
                + "OR (("+PstAbtMasterMain.fieldNames[PstAbtMasterMain.FLD_START_DATE]+" <='"+startdate+"') AND "
                + "("+PstAbtMasterMain.fieldNames[PstAbtMasterMain.FLD_END_DATE]+" >='"+enddate+"'))) AND "+whereAnd;
        
        Vector listlistAbtPdam1 = PstAbtMasterMain.listgroupby(0, 0, whereClause1+" "+whereClause2, "");//jika tanggal ada dalam enddate and start date
        if(listlistAbtPdam1.size() >0){
            AbtMasterMain entAbtMasterMain = new AbtMasterMain();
            for (int i = 0; i <= listlistAbtPdam1.size()-1; i++) {
                entAbtMasterMain = (AbtMasterMain) listlistAbtPdam1.get(i);
                if (entAbtMasterMain.getABT_JANGKAUAN() == oid_jangkauan) {
                    return cmd_response.DATA_EXIST;
                }
            }
        }else{
            String whereClause = ""
                    + "("+PstAbtMasterMain.fieldNames[PstAbtMasterMain.FLD_START_DATE]+" BETWEEN '"+startdate+"' AND '"+enddate+"') \n" +
                    "OR\n" +
                    "("+PstAbtMasterMain.fieldNames[PstAbtMasterMain.FLD_END_DATE]+" BETWEEN '"+startdate+"' AND '"+enddate+"') "+whereAnd;


            Vector listlistAbtPdam = PstAbtMasterMain.listgroupby(0, 0, whereClause+" "+whereClause2, "");//jika tanggal berada di antara start date atau and date
            if(listlistAbtPdam.size() >0){
                AbtMasterMain entAbtMasterMain = new AbtMasterMain();
                for (int i = 0; i <= listlistAbtPdam.size()-1; i++) {
                    entAbtMasterMain = (AbtMasterMain) listlistAbtPdam.get(i);
                    if (entAbtMasterMain.getABT_JANGKAUAN() == oid_jangkauan) {
                        return cmd_response.DATA_EXIST;
                    }
                }
            }
        }
        return 0;
    }
    //inset abtpdam parent and child
    public long insertabt(HttpServletRequest request,HttpServletResponse response, String oidAbtPdam,int typerespon){
        JSONObject msgdata = new JSONObject();
        JSONArray data = new JSONArray();
        JSONArray msgs = new JSONArray();
        JSONArray oid_date = new JSONArray();
        JSONArray oid_jangkau = new JSONArray();
        
        AbtMasterMain enAbtMasterMain = new AbtMasterMain();
        CtrlAbtMasterMain ctrlAbtMasterMain = new CtrlAbtMasterMain(request);
       
        //respon_inser date
        String msg = "";
        String status = "";
        String oiddate = "";
        String oidjangkau = "";
            
        String jangkau = FRMQueryString.requestString(request,FrmAbtMasterMain.fieldNames[FrmAbtMasterMain.FRM_FIELD_ABT_JANGKAUAN]);


        ctrlAbtMasterMain.action(Command.SAVE, Long.parseLong(oidAbtPdam),request,typerespon);

//        if(typerespon == 1){
//            if (ctrlAbtMasterMain.getMessage().equals("")) {
//                 Vector listlistAbtPdam = PstAbtMasterMain.list(0, 0, PstAbtMasterMain.fieldNames[PstAbtMasterMain.FLD_ABT_ID]+"="+ctrlAbtMasterMain.getoidabtmain()+" and "+PstAbtMasterMain.fieldNames[PstAbtMasterMain.FLD_ABT_JANGKAUAN]+"="+jangkau, "");
//                if(listlistAbtPdam.size() > 0){
//                    enAbtMasterMain = (AbtMasterMain) listlistAbtPdam.get(0);
//                }
//                msg = "";
//                status = ""+cmd_response.SUCCES;
//                oiddate = ""+enAbtMasterMain.getOID();
//                oidjangkau = ""+enAbtMasterMain.getABT_JANGKAUAN();
//                oid_date.put(oiddate);
//                oid_jangkau.put(oidjangkau);
//                data.put(status);
//                msgs.put(msg);
//            }else{
//                msg = ctrlAbtMasterMain.getMessage();
//                status = ""+cmd_response.FAILED;
//                data.put(status);
//                msgs.put(msg);
//            }
//
//            try {
//                msgdata.put("dateoid", oid_date);
//                msgdata.put("oidjangkau", oid_jangkau);
//                msgdata.put("msg", msg);
//                msgdata.put("status",status);
//
//            } catch (JSONException ex) {
//                Logger.getLogger(AbtAjax.class.getName()).log(Level.SEVERE, null, ex);
//            }
//
//
//            try {
//                    response.getWriter().print(msgdata);
//            } catch (IOException ex) {
//                Logger.getLogger(AbtAjax.class.getName()).log(Level.SEVERE, null, ex);
//            }
//        }
        
        return ctrlAbtMasterMain.getoidabtmain();
    }
    //inset abtpdam only insert child
    public long insertabtchild(HttpServletRequest request,HttpServletResponse response, String oidAbtPdam,int typerespon){
        JSONObject msgdata = new JSONObject();
        JSONArray data = new JSONArray();
        JSONArray msgs = new JSONArray();
        JSONArray oid_date = new JSONArray();
        JSONArray oid_jangkau = new JSONArray();
        
        AbtMasterMain enAbtMasterMain = new AbtMasterMain();
        CtrlAbtMasterMain ctrlAbtMasterMain = new CtrlAbtMasterMain(request);
        
        
        
        //respon_inser date
        String msg = "";
        String status = "";
        String oiddate = "";
        String oidjangkau = "";
            
        String jangkau = FRMQueryString.requestString(request,FrmAbtMasterMain.fieldNames[FrmAbtMasterMain.FRM_FIELD_ABT_JANGKAUAN]);


        ctrlAbtMasterMain.action(Command.SAVE, Long.parseLong(oidAbtPdam),request,typerespon);

        if(typerespon == 0){
            if (ctrlAbtMasterMain.getMessage().equals("")) {
                 Vector listlistAbtPdam = PstAbtMasterMain.list(0, 0, PstAbtMasterMain.fieldNames[PstAbtMasterMain.FLD_ABT_ID]+"="+ctrlAbtMasterMain.getoidabtmain()+" and "+PstAbtMasterMain.fieldNames[PstAbtMasterMain.FLD_ABT_JANGKAUAN]+"="+jangkau, "");
                if(listlistAbtPdam.size() > 0){
                    enAbtMasterMain = (AbtMasterMain) listlistAbtPdam.get(0);
                }
                msg = "";
                status = ""+cmd_response.SUCCES;
                oiddate = ""+enAbtMasterMain.getOID();
                oidjangkau = ""+enAbtMasterMain.getABT_JANGKAUAN();
                oid_date.put(oiddate);
                oid_jangkau.put(oidjangkau);
                data.put(status);
                msgs.put(msg);
            }else{
                msg = ctrlAbtMasterMain.getMessage();
                status = ""+cmd_response.FAILED;
                data.put(status);
                msgs.put(msg);
            }

            try {
                msgdata.put("dateoid", oid_date);
                msgdata.put("oidjangkau", oid_jangkau);
                msgdata.put("msg", msg);
                msgdata.put("status",status);

            } catch (JSONException ex) {
                Logger.getLogger(AbtAjax.class.getName()).log(Level.SEVERE, null, ex);
            }

            try {
                    response.getWriter().print(msgdata);
            } catch (IOException ex) {
                Logger.getLogger(AbtAjax.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
        
        return ctrlAbtMasterMain.getoidabtmain();
    }
    //table listAbtPdam
    public JSONObject listAbtPdam(HttpServletRequest request, HttpServletResponse response,String user){
        JSONObject result = new JSONObject();
       
        String[] cols = {"No", 
                        ""+PstAbtMasterMain.fieldNames[PstAbtMasterMain.FLD_START_DATE]+"", 
                        ""+PstAbtMasterMain.fieldNames[PstAbtMasterMain.FLD_END_DATE]+"", };
      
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
       String whereClause2 = "GROUP BY "+PstAbtMasterMain.fieldNames[PstAbtMasterMain.FLD_START_DATE]+"";
       
       if(user.equals("0")){
            whereClause = "";
            if (this.searchTerm == null){
                whereClause += "";                  
            }else{
                whereClause +=" ("+PstAbtMasterMain.fieldNames[PstAbtMasterMain.FLD_START_DATE]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstAbtMasterMain.fieldNames[PstAbtMasterMain.FLD_END_DATE]+" like '%"+this.searchTerm+"%'";
                whereClause += ")";
            }
        }else{
            //whereClause = ""+PstAbtdate.TBL_ABTDATE+"."+PstAbtdate.fieldNames[PstAbtdate.FLD_USER_ID]+"='"+user+"'";
            
            if (this.searchTerm == null){
                whereClause += "";                  
            }else{
               whereClause +=" AND ("+PstAbtMasterMain.fieldNames[PstAbtMasterMain.FLD_START_DATE]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstAbtMasterMain.fieldNames[PstAbtMasterMain.FLD_END_DATE]+" like '%"+this.searchTerm+"%'";
                whereClause += ")";
            }
        }   
        
//        if(user.equals("0")){
//            whereClause = "";
//        }else{
//            whereClause = ""+PstAppUserWP.TBL_APPUSERWP+"."+PstAppUserWP.fieldNames[PstAppUserWP.FLD_USER_ID]+"='"+user+"'";
//        }
      
        int total = -1;
        Vector listlistAbtPdam = PstAbtMasterMain.listgroupby(0, 0, whereClause+" "+whereClause2, "");
        total =listlistAbtPdam.size();
        String colName = cols[col];
        this.amount = amount;
        this.searchTerm = request.getParameter("sSearch");
        this.colName = colName;
        this.dir = dir;
        this.start = start;
        this.colOrder = col;
        
        try {
            result = getlistAbtPdam(total, request,user);
        } catch(Exception ex){
            System.out.println(ex);
        }
       
       return result;
    }
    public JSONObject getlistAbtPdam(int total, HttpServletRequest request,String user) throws JSONException{
        int totalAfterFilter = total;
        JSONObject result = new JSONObject();
        JSONArray array = new JSONArray();
        String approot = request.getParameter("approot");
        AbtMasterMain entAbtMasterMain = new AbtMasterMain();
        String order ="";
        
        //format decimal
      
        String pattern = "###,###.###";
        DecimalFormat rupiah = new DecimalFormat(pattern);

        String whereClause = "";
        String whereClause2 = "";//GROUP BY "+PstAbtMasterMain.fieldNames[PstAbtMasterMain.FLD_START_DATE]+"";
        
        if(user.equals("0")){
            whereClause = "";
        }else{
            
        }
        
       if(user.equals("0")){
            whereClause = "";
            if (this.searchTerm == null){
                whereClause += "";                  
            }else{
                whereClause +=" ("+PstAbtMasterMain.fieldNames[PstAbtMasterMain.FLD_START_DATE]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstAbtMasterMain.fieldNames[PstAbtMasterMain.FLD_END_DATE]+" like '%"+this.searchTerm+"%'";
                whereClause += ")";
            }
        }else{
            //whereClause = ""+PstAppUserWP.TBL_APPUSERWP+"."+PstAppUserWP.fieldNames[PstAppUserWP.FLD_USER_ID]+"='"+user+"'";
            
            if (this.searchTerm == null){
                whereClause += "";                  
            }else{
               whereClause +=" AND ("+PstAbtMasterMain.fieldNames[PstAbtMasterMain.FLD_START_DATE]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstAbtMasterMain.fieldNames[PstAbtMasterMain.FLD_END_DATE]+" like '%"+this.searchTerm+"%'";
                whereClause += ")";
            }
        }      
        
        if (this.colOrder>=0){
            order += ""+PstAbtMasterMain.TBL_ABT_MASTER_MAIN+"."+colName+" "+dir+"";
        }
        
        Vector listlistAbtPdam = PstAbtMasterMain.listgroupby(start, amount, whereClause+" and "+PstAbtMasterMain.fieldNames[PstAbtMasterMain.FLD_PARENT_ABT]+"=0 "+whereClause2, ""+PstAbtMasterMain.fieldNames[PstAbtMasterMain.FLD_START_DATE]+" DESC");
        
        for (int i =0 ; i<=listlistAbtPdam.size()-1;i++){
            entAbtMasterMain = (AbtMasterMain) listlistAbtPdam.get(i);
            JSONArray ja = new JSONArray();
            
            ja.put(entAbtMasterMain.getSTART_DATE());
            //ja.put(entAbtMasterMain.getEND_DATE());
            
            String Button = "";
            Vector listjangkauan = PstAbtMasterMain.listjangkauan(0, 0, PstAbtMasterMain.fieldNames[PstAbtMasterMain.FLD_PARENT_ABT]+" <> 0 and "+PstAbtMasterMain.fieldNames[PstAbtMasterMain.FLD_PARENT_ABT]+" = "+entAbtMasterMain.getOID(),"","GROUP BY "+PstAbtMasterMain.fieldNames[PstAbtMasterMain.FLD_ABT_JANGKAUAN]);
                if (listjangkauan.size() >0) {
                    Button = "";
                    
                    //btn tambah data dlm 1 periode yg sama 
                    String btn_tbh = "<button type=\"button\" id='btnAbtPdamSame' class=\"btn btn-primary btnAbtPdamSame\" data-toggle=\"modal\" data-target=\"#add_project\" data-action='"+cmd_response.ADD_DATA_SAME+"' value='"+entAbtMasterMain.getOID()+"'>Tambah Data</button>&nbsp&nbsp&nbsp";
                    Vector listchekjenis = PstABTJenis.list(0, 0,"", "");
                    if (listjangkauan.size() < listchekjenis.size()) {//jika sudah sampai batas jenis
                        Button += btn_tbh;
                    }
                    
                    for (int a =0 ; a<=listjangkauan.size()-1;a++){
                        AbtMasterMain entAbtMasterMain_1 = (AbtMasterMain) listjangkauan.get(a);
                        //get nama abt_jenis
                        String wherecla = " "+PstABTJenis.fieldNames[PstABTJenis.FLD_ABT_JENIS_ID]+"="+entAbtMasterMain_1.getABT_JANGKAUAN();
                        Vector listsubjenis1 = PstABTJenis.list(0, 0,wherecla, "");
                        if(listsubjenis1.size() >0){
                            ABTJenis entABTJenis = (ABTJenis)listsubjenis1.get(0);
                            Button += "<button type=\"button\" id='oidKota' class=\"btn btn-warning btnAbtPdam\" data-toggle=\"modal\" data-target=\"#add_project\" value='"+entAbtMasterMain_1.getOID()+","+entAbtMasterMain.getOID()+"' data-jangkauan='"+entAbtMasterMain_1.getABT_JANGKAUAN()+"'>"
                            +entABTJenis.getAbtJenisNama()+ "</button>&nbsp&nbsp&nbsp";
                        }else{//jika data tidak valid
                            Button += "<button>Data Tidak Relevan</button>";
                        }
                    }
                    Button += "<button type=\"button\" id='btndeleteparent' class=\"btn btn-danger btndeleteparent\"  value='"+entAbtMasterMain.getOID()+"'>Delete</button>&nbsp&nbsp&nbsp";
                }else{//jika Belum memiliki data
                        Button += "<button type=\"button\" id='oidKota' class=\"btn btn-primary btnAbtPdamSame\" data-toggle=\"modal\" data-target=\"#add_project\" data-action='"+cmd_response.ADD_DATA_SAME+"' value='"+entAbtMasterMain.getOID()+"'>Tambah Data</button>&nbsp&nbsp&nbsp";
                        Button += "<button type=\"button\" id='btndeleteparent' class=\"btn btn-danger btndeleteparent\"  value='"+entAbtMasterMain.getOID()+"'>Delete</button>&nbsp&nbsp&nbsp";
                }
            ja.put(Button);
                    
            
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
                
                result = listAbtPdam(request, response,user);
                response.setContentType("application/json");
                response.setHeader("Cache-Control", "no-store");
                PrintWriter out = response.getWriter();
                out.print(result);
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
