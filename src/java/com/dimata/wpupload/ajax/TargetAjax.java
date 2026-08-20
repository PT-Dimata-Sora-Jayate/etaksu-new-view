/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.dimata.wpupload.ajax;

import com.dimata.abt_pdam.entity.jenisPajak.JenisPajak;
import com.dimata.abt_pdam.entity.jenisPajak.PstJenisPajak;
import com.dimata.gui.jsp.ControlCombo;
import com.dimata.harisma.form.masterdata.CtrlKecamatan;
import com.dimata.qdep.form.FRMQueryString;
import com.dimata.util.Command;
import com.dimata.wpupload.entity.esptpd.PstTarget;
import com.dimata.wpupload.entity.esptpd.Target;
import com.dimata.wpupload.entity.wpnamabadan.JenisUsaha;
import com.dimata.wpupload.entity.wpnamabadan.PstJenisUsaha;
import com.dimata.wpupload.form.esptpd.CtrlTarget;
import com.dimata.wpupload.form.esptpd.FrmTarget;
import java.io.IOException;
import java.io.PrintWriter;
import static java.lang.Long.getLong;
import java.text.DateFormat;
import java.text.DecimalFormat;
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
import static javax.swing.UIManager.getString;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/**
 *
 * @author made Wira
 */
//15 10 2019
public class TargetAjax extends HttpServlet {
    
    //using search on list table
    
    private String searchTerm;
    private String colName;
    private int colOrder;
    private String dir;
    private int start;
    private int amount;
    
    String pattern = "###,###.###";
    DecimalFormat decimalFormat = new DecimalFormat(pattern);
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
        
        PrintWriter out = response.getWriter();
        
        
        
        //massage staus respon
        JSONObject Obmassage = new JSONObject();
        JSONArray JsStatus = new JSONArray();
        JSONArray JsRespon = new JSONArray();
        String massage = "";
        CtrlTarget ctrlTarget = new CtrlTarget(request);
        CtrlKecamatan ctrlKecamatan = new CtrlKecamatan(request);
        int modul = FRMQueryString.requestInt(request, "modul");//action modul
        String DataHistory = FRMQueryString.requestString(request, "DataHistory");//action modul 
        
        
        if(iCommand == Command.CHANGE_DROP_DOWN){
            long DataOid = FRMQueryString.requestLong(request, "DataOid");
            long JnsPajak = FRMQueryString.requestLong(request, "JenisPajak");
             //if action edit
            Target entTarget = new Target();
            if(DataOid != 0){
                String WhereKab = PstTarget.fieldNames[PstTarget.FLD_TARGET_ID]+"="+DataOid;
                Vector getTarget = PstTarget.list(0, 0, WhereKab, "");
                if (getTarget.size()>0) {
                    entTarget = (Target) getTarget.get(0);
                }
            }
            Obmassage = drawDropDown(entTarget, JnsPajak,"","");
            out.print(Obmassage);
        }
        
        if(iCommand == Command.CHANGE_DROP_DOWN+1){
            long DataOid = FRMQueryString.requestLong(request, "DataOid");
            long JnsPajak = FRMQueryString.requestLong(request, "JenisPajak");
             //if action edit
            Target entTarget = new Target();
            if(DataOid != 0){
                String WhereKab = PstTarget.fieldNames[PstTarget.FLD_TARGET_ID]+"="+DataOid;
                Vector getTarget = PstTarget.list(0, 0, WhereKab, "");
                if (getTarget.size()>0) {
                    entTarget = (Target) getTarget.get(0);
                }
            }
            Obmassage = drawDropDown(entTarget, JnsPajak,"_SRCH","searchData");
            out.print(Obmassage);
        }
        
        if (iCommand == Command.SAVE || iCommand == Command.EDIT) {
            long DataOid = FRMQueryString.requestLong(request, "DataOid");
            String Bulan = FRMQueryString.requestString(request, ""+FrmTarget.fieldNames[FrmTarget.FRM_FIELD_MASA_PAJAK]);
            if (modul == Command.MOD_TARGET) {//for modul kabupaten
                if(Bulan.equals("0") && DataOid==0){
                    try {
                        long oid = 0;
                        for (int i = 1; i <= 12; i++) {
                            Target entTarget = new Target();
                            PstTarget pstTarget = new PstTarget();
                            entTarget.setTarget_id(FRMQueryString.requestLong(request, ""+FrmTarget.fieldNames[FrmTarget.FRM_FIELD_TARGET_ID]));
                            entTarget.setJenis_pajak(FRMQueryString.requestLong(request, ""+FrmTarget.fieldNames[FrmTarget.FRM_FIELD_JENIS_PAJAK]));
                            entTarget.setJenis_usaha(FRMQueryString.requestLong(request, ""+FrmTarget.fieldNames[FrmTarget.FRM_FIELD_JENIS_USAHA]));
                            entTarget.setTahun_pajak(FRMQueryString.requestString(request, ""+FrmTarget.fieldNames[FrmTarget.FRM_FIELD_TAHUN_PAJAK]));
                            entTarget.setTarget(FRMQueryString.requestFloat(request, ""+FrmTarget.fieldNames[FrmTarget.FRM_FIELD_TARGET]));
                             //set date
                            DateFormat df = new SimpleDateFormat("dd-MM-yy HH:mm:ss");
                            Date dateobj = new Date();
                            entTarget.setReg_date(dateobj);
                            //set month
                            String month = ""+i;
                            if(i<10){
                                month = "0"+i;
                            }
                            entTarget.setMasa_pajak(month);
                            oid = pstTarget.insertExcAuto12Month(entTarget);
                        }
                        if (oid !=0 ) {
                            JsRespon.put(ctrlTarget.getMessage());
                            JsStatus.put(Command.INSERT_SUCCES);
                        }else{
                            JsRespon.put(ctrlTarget.getMessage());
                            JsStatus.put(0);
                        }
                    } catch (Exception exception) {
                        JsRespon.put(exception.getMessage());
                        JsStatus.put(0);
                    }
                    
                }else{
                    ctrlTarget.action(Command.SAVE, DataOid, DataHistory);
                    if (ctrlTarget.getDataOid() !=0 ) {
                        JsRespon.put(ctrlTarget.getMessage());
                        JsStatus.put(Command.INSERT_SUCCES);
                    }else{
                        JsRespon.put(ctrlTarget.getMessage());
                        JsStatus.put(0);
                    }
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
        
        //delete action
        if (iCommand == Command.DELETE) {
            long DataOid = FRMQueryString.requestLong(request, "DataOid");
            if(modul == Command.MOD_TARGET){//for modul kecamatan
                ctrlTarget.action(iCommand, DataOid, DataHistory);
                if (ctrlTarget.getDataOid() !=0 ) {
                    JsRespon.put(ctrlTarget.getMessage());
                    JsStatus.put(Command.DELETE_SUCCES);
                }else{
                    JsRespon.put(ctrlTarget.getMessage());
                    JsStatus.put(0);
                }

                try {
                    Obmassage.put("massage", JsRespon);
                    Obmassage.put("status", JsStatus);
                } catch (JSONException ex) {
                    System.out.println("com.dimata.wpupload.ajax.TargetAjax.processRequest()");
                    System.out.println(""+ex);
                }
            }
            
            out.print(Obmassage);
        }
        
        //show modal
        if(iCommand == Command.SHOW_MODAL ){
            String showModal = "";
            long DataOid = FRMQueryString.requestLong(request, "DataOid");
            
            if (modul == Command.MOD_TARGET) {//for modul kabupaten
                //get JenisPajak
                Vector Jpajak_val = new Vector(1,1);
                Vector  Jpajak_key = new Vector(1,1);
                Jpajak_val.add("--- Pilih ---");
                Jpajak_key.add("0");
                Vector getJenisPajak = PstJenisPajak.list(0, 0, "", "");
                for (int i = 0; i <getJenisPajak.size(); i++) {
                    JenisPajak enJenisPajak = (JenisPajak) getJenisPajak.get(i);
                    Jpajak_key.add(""+enJenisPajak.getOID());
                    Jpajak_val.add(""+enJenisPajak.getNama());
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
                
                month_value.add("--- all moth ---");
                month_key.add("0");
                for(int i=0;i<12;i++){
                    int getDisplayKey = i+1;
                    if(getDisplayKey<10){
                        month_key.add("0"+getDisplayKey);
                    }else{
                        month_key.add(""+getDisplayKey);
                    }
                    month_value.add(""+indoMonth[i]);
                }
                
                //years
                Vector tahun_val = new Vector(1,1);
                Vector  tahun_key = new Vector(1,1);
                tahun_val.add("--- Pilih ---");
                tahun_key.add("0");
                Calendar cal = Calendar.getInstance();
                int currentYear =  cal.get(Calendar.YEAR);
                int x = currentYear - 2;
                int y = currentYear + 2;
                for (int i = x; i <= y; i++) {
                    tahun_val.add(""+i);
                    tahun_key.add(""+i);
                }
                
                //if action edit
                Target entTarget = new Target();
                if(DataOid != 0){
                    String WhereKab = PstTarget.fieldNames[PstTarget.FLD_TARGET_ID]+"="+DataOid;
                    Vector getTarget = PstTarget.list(0, 0, WhereKab, "");
                    if (getTarget.size()>0) {
                        entTarget = (Target) getTarget.get(0);
                    }
                }
                String Jumlah = decimalFormat.format(entTarget.getTarget());

                showModal = "<div class='form-horizontal'> \n" +
"                                    <div class='control-group'> \n" +
"                                        <label class='control-label' FOR='' >Jenis Pajak</label> \n" +
"                                        <div class='controls'> \n" +
"                                            <input TYPE='hidden' id='"+FrmTarget.fieldNames[FrmTarget.FRM_FIELD_TARGET_ID]+"' NAME='"+FrmTarget.fieldNames[FrmTarget.FRM_FIELD_TARGET_ID]+"' class='span4' VALUE='"+entTarget.getOID()+"'> \n";
showModal +=  ControlCombo.draw(FrmTarget.fieldNames[FrmTarget.FRM_FIELD_JENIS_PAJAK],"",""+entTarget.getJenis_pajak(), Jpajak_key, Jpajak_val, "", "form-control");
showModal +="                                </div> \n" +
"                                    </div>\n" +
"                                     <div class='control-group jenisUsaha' style='display:none'> \n" +
"                                        <label class='control-label' FOR='' >Jenis Usaha</label> \n" +
"                                        <div class='controls drawDropDown'> \n" ;
showModal +="                            </div> \n" +
"                                    </div>\n" +
"                                    <div class='control-group'> \n" +
"                                        <label class='control-label' FOR='' >Masa Pajak</label> \n" +
"                                        <div class='controls'> \n" ;
showModal +=  ControlCombo.draw(FrmTarget.fieldNames[FrmTarget.FRM_FIELD_MASA_PAJAK],"",""+entTarget.getMasa_pajak(), month_key, month_value, "", "form-control");
showModal +="                        </div> \n" +
"                                    </div>\n" +
"                                     <div class='control-group'> \n" +
"                                        <label class='control-label' FOR='' >Tahun Pajak</label> \n" +
"                                        <div class='controls'> \n" ;
showModal +=  ControlCombo.draw(FrmTarget.fieldNames[FrmTarget.FRM_FIELD_TAHUN_PAJAK],"",""+entTarget.getTahun_pajak(), tahun_key, tahun_val, "", "form-control");
showModal += "                           </div> \n" +
"                                    </div>\n" +
"                                     <div class='control-group'> \n" +
"                                        <label class='control-label' FOR='' >Target</label> \n" +
"                                        <div class='controls'> \n" +
"                                            <input TYPE='hidden' id='"+FrmTarget.fieldNames[FrmTarget.FRM_FIELD_TARGET]+"'  NAME='"+FrmTarget.fieldNames[FrmTarget.FRM_FIELD_TARGET]+"' class='span4' VALUE='"+entTarget.getTarget()+"'> \n" +
"                                            <input TYPE='TEXT' id='targetTemp'  NAME='targetTemp' class='span4' VALUE='"+Jumlah+"'> \n" +
"                                        </div> \n" +
"                                    </div>\n" +
"                                 </div>";          
            }
            out.print(showModal);
        }
        //end show modal
    }
    //draw dropdown
    public JSONObject drawDropDown(Target entTarget,long JenisPajak,String type,String function){
        JSONArray ja = new JSONArray();
        JSONArray array = new JSONArray();
        JSONObject result = new JSONObject();
        
        try {
            //get jenis usaha
            Vector Jusaha_val = new Vector(1,1);
            Vector  Jusaha_key = new Vector(1,1);
            Jusaha_val.add("--- Pilih ---");
            Jusaha_key.add("0");
            Vector getJenisUsaha = PstJenisUsaha.list(0, 0, PstJenisUsaha.fieldNames[PstJenisUsaha.FLD_JENIS_PAJAK_ID]+"="+JenisPajak, "");
            for (int i = 0; i <getJenisUsaha.size(); i++) {
                JenisUsaha entjJenisUsaha = (JenisUsaha) getJenisUsaha.get(i);
                Jusaha_key.add(""+entjJenisUsaha.getNomer());
                Jusaha_val.add(""+entjJenisUsaha.getNama());
            }
            String drawDrp =  ControlCombo.draw(FrmTarget.fieldNames[FrmTarget.FRM_FIELD_JENIS_USAHA]+""+type,"",""+entTarget.getJenis_usaha(), Jusaha_key, Jusaha_val, "style='float: left;'", "form-control "+function);
            ja.put(drawDrp);
            array.put(ja);
            
            result.put("drawDropDwn", array);
        } catch (JSONException ex) {
            System.out.println("com.dimata.wpupload.ajax.TargetAjax.drawDropDown()");
            System.out.println(""+ex);
        }
        return result;
    }
    
    //load kabupaten
    public JSONObject listTarget(HttpServletRequest request, HttpServletResponse response,String user){
        String DataSearch = FRMQueryString.requestString(request, "DataSearch");
        String WrClauserSearch = "";
        if(DataSearch !=""){
            String[] ArrDataSearch = DataSearch.split(",");
            if(!ArrDataSearch[0].equals("0")){
                WrClauserSearch += " AND "+PstJenisPajak.fieldNames[PstJenisPajak.FLD_OID_JENIS]+" = "+ArrDataSearch[0];
            }
            if(!ArrDataSearch[1].equals("0")){
                WrClauserSearch += " AND "+PstTarget.fieldNames[PstTarget.FLD_JENIS_USAHA]+" = "+ArrDataSearch[1];
            }
            if(!ArrDataSearch[2].equals("0")){
                 WrClauserSearch += " AND "+PstTarget.fieldNames[PstTarget.FLD_MASA_PAJAK]+" = "+ArrDataSearch[2];
            }
            if(!ArrDataSearch[3].equals("0")){
                 WrClauserSearch += " AND "+PstTarget.fieldNames[PstTarget.FLD_TAHUN_PAJAK]+" = "+ArrDataSearch[3];
            }
        }
        
        JSONObject result = new JSONObject();

        String[] cols = {""+PstJenisPajak.fieldNames[PstJenisPajak.FLD_NAMA]+"", 
                         ""+PstJenisUsaha.fieldNames[PstJenisUsaha.FLD_NAMA]+"", 
                         ""+PstTarget.fieldNames[PstTarget.FLD_MASA_PAJAK]+"", 
                         ""+PstTarget.fieldNames[PstTarget.FLD_TAHUN_PAJAK]+"", 
                         ""+PstTarget.fieldNames[PstTarget.FLD_TARGET]+"", 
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
                whereClause +=" ("+PstJenisPajak.TBL_JENIS_PAJAK+"."+PstJenisPajak.fieldNames[PstJenisPajak.FLD_NAMA]+" like '%"+this.searchTerm+"%'";
                whereClause +=" OR "+PstJenisUsaha.TBL_JENIS_USAHA+"."+PstJenisUsaha.fieldNames[PstJenisUsaha.FLD_NAMA]+" like '%"+this.searchTerm+"%'";
                whereClause +=" OR "+PstTarget.TBL_TARGET+"."+PstTarget.fieldNames[PstTarget.FLD_MASA_PAJAK]+" like '%"+this.searchTerm+"%'";
                whereClause +=" OR "+PstTarget.TBL_TARGET+"."+PstTarget.fieldNames[PstTarget.FLD_TAHUN_PAJAK]+" like '%"+this.searchTerm+"%'";
                whereClause +=" OR "+PstTarget.TBL_TARGET+"."+PstTarget.fieldNames[PstTarget.FLD_TARGET]+" like '%"+this.searchTerm+"%'";
                whereClause += ")";
            }
        }else{
            if (this.searchTerm == null){
                whereClause += "";                  
            }else{
                whereClause +=" AND ("+PstJenisPajak.TBL_JENIS_PAJAK+"."+PstJenisPajak.fieldNames[PstJenisPajak.FLD_NAMA]+" like '%"+this.searchTerm+"%'";
                whereClause +=" OR "+PstJenisUsaha.TBL_JENIS_USAHA+"."+PstJenisUsaha.fieldNames[PstJenisUsaha.FLD_NAMA]+" like '%"+this.searchTerm+"%'";
                whereClause +=" OR "+PstTarget.TBL_TARGET+"."+PstTarget.fieldNames[PstTarget.FLD_MASA_PAJAK]+" like '%"+this.searchTerm+"%'";
                whereClause +=" OR "+PstTarget.TBL_TARGET+"."+PstTarget.fieldNames[PstTarget.FLD_TAHUN_PAJAK]+" like '%"+this.searchTerm+"%'";
                whereClause +=" OR "+PstTarget.TBL_TARGET+"."+PstTarget.fieldNames[PstTarget.FLD_TARGET]+" like '%"+this.searchTerm+"%'";
                whereClause += ")";

            }
        }

        int total = -1;
        Vector listTarget = PstTarget.listJoin(0,0, whereClause+" "+WrClauserSearch,"");
        total = listTarget.size();
        String colName = cols[col];
        this.amount = amount;
        this.searchTerm = request.getParameter("sSearch");
        this.colName = colName;
        this.dir = dir;
        this.start = start;
        this.colOrder = col;

        try {
            result = getTarget(total, request,user);
        } catch(Exception ex){
            System.out.println(ex);
        }

       return result;
    }

    public JSONObject getTarget(int total, HttpServletRequest request,String user) throws JSONException{
        String DataSearch = FRMQueryString.requestString(request, "DataSearch");
        String WrClauserSearch = "";
        if(DataSearch !=""){
            String[] ArrDataSearch = DataSearch.split(",");
            if(!ArrDataSearch[0].equals("0")){
                WrClauserSearch += " AND "+PstJenisPajak.fieldNames[PstJenisPajak.FLD_OID_JENIS]+" = "+ArrDataSearch[0];
            }
            if(!ArrDataSearch[1].equals("0")){
                 WrClauserSearch += " AND "+PstTarget.fieldNames[PstTarget.FLD_JENIS_USAHA]+" = "+ArrDataSearch[1];
            }
            if(!ArrDataSearch[2].equals("0")){
                 WrClauserSearch += " AND "+PstTarget.fieldNames[PstTarget.FLD_MASA_PAJAK]+" = "+ArrDataSearch[2];
            }
            if(!ArrDataSearch[3].equals("0")){
                 WrClauserSearch += " AND "+PstTarget.fieldNames[PstTarget.FLD_TAHUN_PAJAK]+" = "+ArrDataSearch[3];
            }
        }
        
        int totalAfterFilter = total;
        JSONObject result = new JSONObject();
        JSONArray array = new JSONArray();
        String approot = request.getParameter("approot");
        Target entTarget = new Target();
        String order ="";

        String whereClause = "";
        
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

        if(user.equals("0")){
            whereClause = "";
            if (this.searchTerm == null){
                whereClause += "";                  
            }else{
                whereClause +=" ("+PstJenisPajak.TBL_JENIS_PAJAK+"."+PstJenisPajak.fieldNames[PstJenisPajak.FLD_NAMA]+" like '%"+this.searchTerm+"%'";
                whereClause +=" OR "+PstJenisUsaha.TBL_JENIS_USAHA+"."+PstJenisUsaha.fieldNames[PstJenisUsaha.FLD_NAMA]+" like '%"+this.searchTerm+"%'";
                whereClause +=" OR "+PstTarget.TBL_TARGET+"."+PstTarget.fieldNames[PstTarget.FLD_MASA_PAJAK]+" like '%"+this.searchTerm+"%'";
                whereClause +=" OR "+PstTarget.TBL_TARGET+"."+PstTarget.fieldNames[PstTarget.FLD_TAHUN_PAJAK]+" like '%"+this.searchTerm+"%'";
                whereClause +=" OR "+PstTarget.TBL_TARGET+"."+PstTarget.fieldNames[PstTarget.FLD_TARGET]+" like '%"+this.searchTerm+"%'";
                whereClause += ")";
            }
        }else{
            if (this.searchTerm == null){
                whereClause += "";                  
            }else{
                whereClause +=" AND ("+PstJenisPajak.TBL_JENIS_PAJAK+"."+PstJenisPajak.fieldNames[PstJenisPajak.FLD_NAMA]+" like '%"+this.searchTerm+"%'";
                whereClause +=" OR "+PstJenisUsaha.TBL_JENIS_USAHA+"."+PstJenisUsaha.fieldNames[PstJenisUsaha.FLD_NAMA]+" like '%"+this.searchTerm+"%'";
                whereClause +=" OR "+PstTarget.TBL_TARGET+"."+PstTarget.fieldNames[PstTarget.FLD_MASA_PAJAK]+" like '%"+this.searchTerm+"%'";
                whereClause +=" OR "+PstTarget.TBL_TARGET+"."+PstTarget.fieldNames[PstTarget.FLD_TAHUN_PAJAK]+" like '%"+this.searchTerm+"%'";
                whereClause +=" OR "+PstTarget.TBL_TARGET+"."+PstTarget.fieldNames[PstTarget.FLD_TARGET]+" like '%"+this.searchTerm+"%'";
                whereClause += ")";

            }
        }



        if (this.colOrder==0){
            order += ""+PstJenisPajak.TBL_JENIS_PAJAK+"."+colName+" "+dir+"";
        }else if (this.colOrder==1){
            order += ""+PstJenisUsaha.TBL_JENIS_USAHA+"."+colName+" "+dir+"";
        }else if (this.colOrder>=2){
            order += ""+PstTarget.TBL_TARGET+"."+colName+" "+dir+"";
        }

        Vector listTargert = PstTarget.listJoin(start, amount,whereClause+" "+WrClauserSearch,order);

        for (int i =0 ; i<=listTargert.size()-1;i++){
            Vector tmp = (Vector) listTargert.get(i);
            entTarget = (Target) tmp.get(0);
            JenisPajak entJenisPajak = (JenisPajak) tmp.get(1);
            JenisUsaha entJenisUsaha = (JenisUsaha) tmp.get(2);
            JSONArray ja = new JSONArray();

            try{
                ja.put(entJenisPajak.getNama());
                if(entJenisUsaha.getNama().equals("")){
                    ja.put("-");
                }else{
                    ja.put(entJenisUsaha.getNama());
                }
                ja.put(indoMonth[Integer.valueOf(entTarget.getMasa_pajak())]);
                ja.put(entTarget.getTahun_pajak());
                ja.put(decimalFormat.format(entTarget.getTarget()));
               
                
                String Button ="<button style=\"margin-left: 0px\" type=\"button\" value='"+entTarget.getOID() +"' class=\"btn btn-warning pull-left btnTbhTarget\" id=\"btnTbhTarget\">Edit</button>"
                        + "<button style=\"margin-left: 0px\" type=\"button\" value='"+entTarget.getOID()+"' class=\"btn btn-danger pull-left btnDelTarget\" id=\"btnDelTarget\">Delete</button>";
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
                result = listTarget(request, response,user);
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

    private double getFloat(String fieldName) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

}
