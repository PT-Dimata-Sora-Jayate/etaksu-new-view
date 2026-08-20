/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.dimata.wpupload.ajax.masterData;

import com.dimata.abt_pdam.entity.jenisPajak.JenisPajak;
import com.dimata.abt_pdam.entity.jenisPajak.PstJenisPajak;
import com.dimata.gui.jsp.ControlCombo;
import com.dimata.qdep.db.DBException;
import com.dimata.qdep.form.FRMQueryString;
import com.dimata.util.Command;
import com.dimata.util.logAction;
import com.dimata.webclient.AppSetting;
import com.dimata.wpupload.entity.esptpd.Mapping_pajak;
import com.dimata.wpupload.entity.esptpd.PstESPTPD;
import com.dimata.wpupload.entity.esptpd.PstMapping_pajak;
import com.dimata.wpupload.entity.ketetapan.JenisKetetapan;
import com.dimata.wpupload.entity.ketetapan.PstJenisKetetapan;
import com.dimata.wpupload.form.esptpd.CtrlMapping_pajak;
import com.dimata.wpupload.form.esptpd.FrmMapping_pajak;
import com.dimata.wpupload.form.ketetapan.CtrlJenisKetetapan;
import com.dimata.wpupload.form.ketetapan.FrmJenisKetetapan;
import com.dimata.wpupload.logoffice.log_office;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Vector;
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
public class jenisKetetapan extends HttpServlet {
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
        String action = FRMQueryString.requestString(request, "action");
        Long userId = FRMQueryString.requestLong(request, "userid");
        String url = request.getContextPath();
        logAction loAction = new logAction();
        
        if(iCommand == Command.LIST){
            JSONObject Jrespon = new JSONObject();
            String msgStatus = "";
            String dataHtml = "";
            
            if(action.equals("modalform")){
                try {
                    JenisKetetapan entKetetapan = new JenisKetetapan();
                    Long dataID = FRMQueryString.requestLong(request, "dataId");
                    String edt = FRMQueryString.requestString(request, "edt");
                    String readonly = "";
                    
                    if(edt.equals("true")){
                        String wrKetetapan = PstJenisKetetapan.fieldNames[PstJenisKetetapan.FLD_JENIS_KETETAPAN_ID]+"="+dataID;
                        Vector dtKetetapan = PstJenisKetetapan.list(0, 0, wrKetetapan, "");
                        if (dtKetetapan.size()>0) {
                            entKetetapan = (JenisKetetapan) dtKetetapan.get(0);
                        }
                    }
                    readonly = "readonly";
                    
                    
                    String modal = "";
                    modal   +=""
                    +   "<div class=\"row\">\n" +
                            "<div class=\"col-xl-12\">\n" +
                                "<div class=\"card-body\">\n" +
                                    "<div class=\"form-row\">\n" +
                                        "<div class=\"col-md-6\">\n" +
                                            "<div class=\"form-group\">\n" +
                                                "<label class=\"control-label\">Jenis Ketetapan</label>\n" +
                                                "<input type=\"hidden\" value='"+entKetetapan.getOID()+"' id='"+FrmJenisKetetapan.fieldNames[FrmJenisKetetapan.FRM_FIELD_JENIS_KETETAPAN_ID]+"' name='"+FrmJenisKetetapan.fieldNames[FrmJenisKetetapan.FRM_FIELD_JENIS_KETETAPAN_ID]+"' class=\"form-control form-control-sm searchPayment ui-autocomplete-input\" > \n" +
                                                "<input type=\"TEXT\" value='"+entKetetapan.getJenisKetetapanName()+"' id='"+FrmJenisKetetapan.fieldNames[FrmJenisKetetapan.FRM_FIELD_JENIS_KETETAPAN_NAME]+"' autocomplete=\"off\" name='"+FrmJenisKetetapan.fieldNames[FrmJenisKetetapan.FRM_FIELD_JENIS_KETETAPAN_NAME]+"' class=\"form-control searchPayment ui-autocomplete-input\" > \n" +
                                            "</div>\n" +
                                        "</div>\n" +
                                        "<div class=\"col-md-6\">\n" +
                                            "<div class=\"form-group\">\n" +
                                                "<label class=\"control-label\">Kode Ketetapan</label>\n" +
                                                "<input type=\"TEXT\" value='"+entKetetapan.getJenisKetetapanKode()+"' id='"+FrmJenisKetetapan.fieldNames[FrmJenisKetetapan.FRM_FIELD_JENIS_KETETAPAN_KODE]+"' autocomplete=\"off\" name='"+FrmJenisKetetapan.fieldNames[FrmJenisKetetapan.FRM_FIELD_JENIS_KETETAPAN_KODE]+"' class=\"form-control searchPayment ui-autocomplete-input\"> \n" +
                                            "</div>\n" +
                                        "</div>\n" +
                                    "</div>\n" +
                                    "<div class=\"form-row\">\n" +
                                        "<div class=\"col-md-12\">\n" +
                                            "<div class=\"form-group\">\n" +
                                                "<label class=\"control-label\">Deskripsi</label>\n" +
                                                "<textarea type=\"TEXT\" id='"+FrmJenisKetetapan.fieldNames[FrmJenisKetetapan.FRM_FIELD_DESKRIPSI]+"' autocomplete=\"off\" name='"+FrmJenisKetetapan.fieldNames[FrmJenisKetetapan.FRM_FIELD_DESKRIPSI]+"' class=\"form-control searchPayment ui-autocomplete-input\">"+entKetetapan.getDeskripsi()+"</textarea>\n" +
                                            "</div>\n" +
                                        "</div>\n" +
                                    "</div>\n" +
                                "</div>\n" +
                            "</div>\n" +
                        "</div>";
                    dataHtml = modal;
                    msgStatus = "success";
                } catch (Exception e) {
                    dataHtml = ""+e.getMessage();
                    msgStatus = "error";
                }
            }else if(action.equals("modalformmap")){
                try {
                    Mapping_pajak entMap = new Mapping_pajak();
                    Long dataID = FRMQueryString.requestLong(request, "dataId");
                    String readonly = "";
                    
                    String wrmap = PstMapping_pajak.fieldNames[PstMapping_pajak.FLD_MAPPING_ID]+"="+dataID;
                    Vector dtmap = PstMapping_pajak.list(0, 0, wrmap, "");
                    if (dtmap.size()>0) {
                        entMap = (Mapping_pajak) dtmap.get(0);
                    }
                    readonly = "readonly";
                    
                    //list pajak
                    Vector JnsPjk_key = new Vector(1,1);
                    Vector JnsPjk_val = new Vector(1,1);
                    Vector listJenisPajak = PstJenisPajak.list(0, 0,"","");
                    JenisPajak entJenisPajak =  new JenisPajak();
                    for (int i =0 ; i<=listJenisPajak.size()-1;i++){
                        entJenisPajak = (JenisPajak) listJenisPajak.get(i);
                        JnsPjk_key.add(""+entJenisPajak.getOID());
                        JnsPjk_val.add(""+entJenisPajak.getNama());
                    }
                    
                     //list Ketetapan
                    Vector ket_key = new Vector(1,1);
                    Vector key_val = new Vector(1,1);
                    Vector listKet = PstJenisKetetapan.list(0, 0,"","");
                    JenisKetetapan entKet =  new JenisKetetapan();
                    for (int i =0 ; i<=listKet.size()-1;i++){
                        entKet = (JenisKetetapan) listKet.get(i);
                        ket_key.add(""+entKet.getOID());
                        key_val.add(""+entKet.getJenisKetetapanName());
                    }
                    
                    String modal = "";
                    modal   +=""
                    +   "<div class=\"row\">\n" +
                            "<div class=\"col-md-6\">\n" +
                                "<div class=\"form-group\">\n" +
                                    "<label class=\"control-label\">Jenis Pajak</label>\n" +
                                    "<input type=\"hidden\" value='"+entMap.getOID()+"' id='"+FrmMapping_pajak.fieldNames[FrmMapping_pajak.FRM_FIELD_MAPPING_ID]+"' name='"+FrmMapping_pajak.fieldNames[FrmMapping_pajak.FRM_FIELD_MAPPING_ID]+"' class=\"form-control form-control-sm searchPayment ui-autocomplete-input\" > \n" +
                                    ControlCombo.draw(FrmMapping_pajak.fieldNames[FrmMapping_pajak.FRM_FIELD_PAJAK_ID],"", String.valueOf(entMap.getPajak_id()), JnsPjk_key, JnsPjk_val, "", "form-control ") +
                                "</div>\n" +
                            "</div>\n" +
                            "<div class=\"col-md-6\">\n" +
                                "<div class=\"form-group\">\n" +
                                    "<label class=\"control-label\">Kode Ketetapan</label>\n" +
                                    ControlCombo.draw(FrmMapping_pajak.fieldNames[FrmMapping_pajak.FRM_FIELD_KETETAPAN_ID],"", String.valueOf(entMap.getPajak_id()), ket_key, key_val, "", "form-control") +
                                "</div>\n" +
                            "</div>\n" +
                        "</div>";
                    dataHtml = modal;
                    msgStatus = "success";
                } catch (Exception e) {
                    dataHtml = ""+e.getMessage();
                    msgStatus = "error";
                }
            }else if(action.equals("addnewdata")){
                CtrlJenisKetetapan ctrlKet = new CtrlJenisKetetapan(request);
                long dataEdit = FRMQueryString.requestLong(request, FrmJenisKetetapan.fieldNames[FrmJenisKetetapan.FRM_FIELD_JENIS_KETETAPAN_ID]);
                try {
                    Vector chekNo = new Vector();
                    if(dataEdit == 0){
                        String kdKete = FRMQueryString.requestString(request, FrmJenisKetetapan.fieldNames[FrmJenisKetetapan.FRM_FIELD_JENIS_KETETAPAN_KODE]);
                        String nmKete = FRMQueryString.requestString(request, FrmJenisKetetapan.fieldNames[FrmJenisKetetapan.FRM_FIELD_DESKRIPSI]);
                        
                        String wrCheck = PstJenisKetetapan.fieldNames[PstJenisKetetapan.FLD_JENIS_KETETAPAN_NAME]+"='"+nmKete+"'";
                               wrCheck+= " OR "+PstJenisKetetapan.fieldNames[PstJenisKetetapan.FLD_JENIS_KETETAPAN_KODE]+"='"+(kdKete == null ? kdKete : "" )+"'";
                               wrCheck+= " AND "+PstJenisKetetapan.fieldNames[PstJenisKetetapan.FLD_JENIS_KETETAPAN_ID]+" !="+dataEdit;
                               wrCheck+= " AND "+PstJenisKetetapan.fieldNames[PstJenisKetetapan.FLD_JENIS_KETETAPAN_KODE]+" !=  ''";
                        chekNo = PstJenisKetetapan.list(0, 5, wrCheck, "");
                    }
                    if(chekNo.size() == 0){
                        ctrlKet.action(Command.SAVE, dataEdit,userId,url);
                        String status = dataEdit == 0 ? "Menambah" : "Mengubah";
                        if(ctrlKet.getoid() != 0){
                            dataHtml = "Berhasil "+status+" Jenis Ketetapan";
                            msgStatus = "success";
                        }else{
                            dataHtml = "Gagal "+status+" Jenis Ketetapan";
                            msgStatus = "error";
                        }
                    }else{
                        dataHtml = "Nama Atau Kode Ketetapan Sudah Ada";
                        msgStatus = "error";
                    }
                } catch (Exception e) {
                    dataHtml = e.getMessage();
                    msgStatus = "error";
                }
            }else if(action.equals("addnewdataket")){
                CtrlMapping_pajak ctrlmap = new CtrlMapping_pajak(request);
                long dataEdit = FRMQueryString.requestLong(request, FrmMapping_pajak.fieldNames[FrmMapping_pajak.FRM_FIELD_MAPPING_ID]);
                try {
                    Vector chekMap = new Vector();
                    if(dataEdit == 0 && dataEdit == 0){
                        String pajak = FRMQueryString.requestString(request, FrmMapping_pajak.fieldNames[FrmMapping_pajak.FRM_FIELD_PAJAK_ID]);
                        String ketetapan = FRMQueryString.requestString(request, FrmMapping_pajak.fieldNames[FrmMapping_pajak.FRM_FIELD_KETETAPAN_ID]);
                        
                        String wrCheck = PstMapping_pajak.fieldNames[PstMapping_pajak.FLD_PAJAK_ID]+"='"+pajak+"'";
                               wrCheck+= " AND "+PstMapping_pajak.fieldNames[PstMapping_pajak.FLD_KETETAPAN_ID]+"='"+ketetapan+"'";
                               wrCheck+= " AND "+PstMapping_pajak.fieldNames[PstMapping_pajak.FLD_MAPPING_ID]+" !="+dataEdit;
                        chekMap = PstMapping_pajak.list(0, 5, wrCheck, "");
                    }
                    if(chekMap.size() == 0){
                        ctrlmap.action(Command.SAVE, dataEdit,userId,url);
                        String status = dataEdit == 0 ? "Menambah" : "Mengubah";
                        if(ctrlmap.getoid() != 0){
                            dataHtml = "Berhasil "+status+" Mapping Ketetapan";
                            msgStatus = "success";
                        }else{
                            dataHtml = "Gagal "+status+" Mapping Ketetapan";
                            msgStatus = "error";
                        }
                    }else{
                        dataHtml = "Mapping Ketetapan Sudah Ada";
                        msgStatus = "error";
                    }
                } catch (Exception e) {
                    dataHtml = e.getMessage();
                    msgStatus = "error";
                }
            }else if(action.equals("deldata")){
                long dataDel = FRMQueryString.requestLong(request, "dataDel");
                try {
                    JenisKetetapan entKet = new JenisKetetapan();
                    Vector dataWpVec = new Vector();
                    if(dataDel!=0){
                        entKet = PstJenisKetetapan.fetchExc(dataDel);
                        String dataWp = PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_LAPORAN]+"="+entKet.getOID();
                        dataWpVec = PstESPTPD.list(0, 5, dataWp, "");
                    }
                    
                    if(dataWpVec.size()==0){
                        entKet = PstJenisKetetapan.fetchExc(dataDel);
                        long oidDel = PstJenisKetetapan.deleteExc(dataDel);

                        if(oidDel != 0){
                            dataHtml = "Berhasil Menghapus Jenis Ketetapan";
                            msgStatus = "success";
                            
                            //log
                            String urlaction = url+""+AppSetting.MASTER_FOLDER+"/master_data/jenis-ketetapan.jsp";
                            loAction.logAction(urlaction, oidDel, entKet.getData(entKet), userId, PstJenisKetetapan.TBL_JENIS_KETETAPAN, 3);
                        }else{
                            dataHtml = "Gagal Menghapus Jenis Ketetapan";
                            msgStatus = "error";
                        }
                    }else{
                        dataHtml = "Gagal Menghapus Jenis Ketetapan Sudah Di Gunakan";
                        msgStatus = "error";
                    }
                } catch (DBException e) {
                    dataHtml = e.getMessage();
                    msgStatus = "error";
                }
            }else if(action.equals("deldataket")){
                long dataDel = FRMQueryString.requestLong(request, "dataDel");
                try {
                    Mapping_pajak entmap = new Mapping_pajak();
                    Vector dataWpVec = new Vector();
                    if(dataDel!=0){
                        entmap = PstMapping_pajak.fetchExc(dataDel);
                        String dataWp = PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_LAPORAN]+"="+entmap.getKetetapan_id();
                               dataWp+= " AND "+PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_PAJAK]+"="+entmap.getPajak_id();
                        dataWpVec = PstESPTPD.list(0, 5, dataWp, "");
                    }
                    
                    if(dataWpVec.size()==0){
                        long oidDel = PstMapping_pajak.deleteExc(dataDel);
                        if(oidDel != 0){
                            dataHtml = "Berhasil Menghapus Jenis Ketetapan";
                            msgStatus = "success";
                            
                            //log
                            String urlaction = url+""+AppSetting.MASTER_FOLDER+"/master_data/mapping-ketetapan.jsp";
                            loAction.logAction(urlaction, oidDel, entmap.getData(entmap), userId, PstMapping_pajak.TBL_MAPPING_PAJAK, 3);
                        }else{
                            dataHtml = "Gagal Menghapus Jenis Ketetapan";
                            msgStatus = "error";
                        }
                    }else{
                        dataHtml = "Gagal Menghapus Jenis Ketetapan Sudah Di Gunakan";
                        msgStatus = "error";
                    }
                } catch (DBException e) {
                    dataHtml = e.getMessage();
                    msgStatus = "error";
                }
            }
            try {
                Jrespon.put("htmldata", dataHtml);
                Jrespon.put("status", msgStatus);
            } catch (JSONException e) {
            }
            response.getWriter().print(Jrespon);
        }
    }
    
    
    /**
     * list master jenis ketetapan
     * @param request
     * @param response
     * @param user
     * @return 
     */
    public JSONObject listJnsKetetapan(HttpServletRequest request, HttpServletResponse response,String user){
        JSONObject result = new JSONObject();
        
        String[] cols = {
                            PstJenisKetetapan.fieldNames[PstJenisKetetapan.FLD_JENIS_KETETAPAN_NAME],
                            PstJenisKetetapan.fieldNames[PstJenisKetetapan.FLD_JENIS_KETETAPAN_KODE],
                            PstJenisKetetapan.fieldNames[PstJenisKetetapan.FLD_DESKRIPSI]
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
        
        
        String whereClause =" 1=1 ";
        
        if (this.searchTerm == null){       
            whereClause += "";
        }else{
            whereClause +=" AND ("+PstJenisKetetapan.fieldNames[PstJenisKetetapan.FLD_JENIS_KETETAPAN_NAME]+" like '%"+this.searchTerm+"%'";
            whereClause +=" or "+PstJenisKetetapan.fieldNames[PstJenisKetetapan.FLD_JENIS_KETETAPAN_KODE]+" like '%"+this.searchTerm+"%'";
            whereClause +=" or "+PstJenisKetetapan.fieldNames[PstJenisKetetapan.FLD_DESKRIPSI]+" like '%"+this.searchTerm+"%'";
            whereClause += ")";
        }
        
        int total = -1;
        Vector jenisKetetapan = PstJenisKetetapan.list(0, 0, whereClause, "");
        total = jenisKetetapan.size();
        
        try {
             result = getJnsKetetapan(total, request,whereClause);
        } catch(Exception ex){
            System.out.println(ex);
        }
       
       return result;
    }
    
    /**
     * get data jenis ketetapan
     * @param total
     * @param request
     * @param whereClause
     * @return
     * @throws JSONException 
     */
    public JSONObject getJnsKetetapan(int total, HttpServletRequest request,String whereClause) throws JSONException{
        int totalAfterFilter = total;
        JSONObject result = new JSONObject();
        JSONArray data = new JSONArray();
        String order = "";
        
        if (this.colOrder>=0){
            order += ""+colName+" "+dir+"";
        }
        
        Vector jenisKetetapan = PstJenisKetetapan.list(start, amount, whereClause, order);
        
        for (int i =0 ; i<=jenisKetetapan.size()-1;i++){
            JenisKetetapan entJnsKet = (JenisKetetapan) jenisKetetapan.get(i);
            JSONArray ja = new JSONArray();
            String button = "";
            
            ja.put(""+entJnsKet.getJenisKetetapanName());
            ja.put(""+entJnsKet.getJenisKetetapanKode());
            ja.put(""+ManageDesc(entJnsKet.getDeskripsi()));
            button += "<button  type='button' id='btnTambahInstansi' class='btn btn-warning btn-sm btnTambahInstansi'"
                    + " value='"+entJnsKet.getOID()+ "'>Edit</button>";
            button += "<button style=\"margin-left:10px;\"  id='btndel' type='button' class='btn btn-danger btn-sm btndel'"
                    + " value='"+entJnsKet.getOID()+ "'>Hapus</button>";
            ja.put(button);
            data.put(ja);
        }
        
        totalAfterFilter = total;
        
        try {
            result.put("iTotalRecords", total);
            result.put("iTotalDisplayRecords", totalAfterFilter);
            result.put("aaData", data);
        } catch (Exception e) {

        }
        
        return result;
    }
    
    //table all ketetapan 
    public JSONObject listMapPajak(HttpServletRequest request, HttpServletResponse response,String user){
        JSONObject result = new JSONObject();
        String pajak = FRMQueryString.requestString(request, "schJenisPajak");
        String ketetapan = FRMQueryString.requestString(request, "schDocType");
        
        String[] cols = {
                            PstJenisPajak.fieldNames[PstJenisPajak.FLD_NAMA],
                            PstJenisKetetapan.fieldNames[PstJenisKetetapan.FLD_JENIS_KETETAPAN_NAME]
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
        
        
        String whereClause =" 1=1 ";
        
        if (this.searchTerm == null){       
            whereClause += "";
        }else{
            whereClause +=" AND ("+PstJenisPajak.fieldNames[PstJenisPajak.FLD_NAMA]+" like '%"+this.searchTerm+"%'";
            whereClause +=" or "+PstJenisKetetapan.fieldNames[PstJenisKetetapan.FLD_JENIS_KETETAPAN_NAME]+" like '%"+this.searchTerm+"%'";
            whereClause += ")";
        }
        
        if(!pajak.equals("")){
            whereClause +=" AND "+PstMapping_pajak.fieldNames[PstMapping_pajak.FLD_PAJAK_ID]+" = '"+pajak+"'";
        }if(!ketetapan.equals("")){
            whereClause +=" AND "+PstMapping_pajak.fieldNames[PstMapping_pajak.FLD_KETETAPAN_ID]+" = '"+ketetapan+"'";
        }
        
        int total = -1;
        JSONArray mapKetetapan = PstMapping_pajak.listJoin(0, 0, whereClause, "");
        total = mapKetetapan.length();
        
        try {
             result = getMapPajak(total, request,whereClause);
        } catch(Exception ex){
            System.out.println(ex);
        }
       
       return result;
    }
    public JSONObject getMapPajak(int total, HttpServletRequest request,String whereClause) throws JSONException{
        int totalAfterFilter = total;
        JSONObject result = new JSONObject();
        JSONArray data = new JSONArray();
        String order = "";
        
        if (this.colOrder>=0){
            order += ""+colName+" "+dir+"";
        }
        
        JSONArray mapKetetapan = PstMapping_pajak.listJoin(start, amount, whereClause, order);
        
        for (int i =0 ; i<=mapKetetapan.length()-1;i++){
            JSONObject list = (JSONObject) mapKetetapan.get(i);
            JSONArray ja = new JSONArray();
            String button = "";
            
            ja.put(""+list.getString("NAMA"));
            ja.put(""+list.getString("KETETAPAN"));
            button += "<button  type='button' id='btnTambahMap' class='btn btn-warning btn-sm btnTambahMap'"
                    + " value='"+list.getString("ID")+ "'>Edit</button>";
            button += "<button style=\"margin-left:10px;\"  type='button' id='btndel' class='btn btn-danger btn-sm btndel'"
                    + " value='"+list.getString("ID")+ "'>Hapus</button>";
            ja.put(button);
            data.put(ja);
        }
        
        totalAfterFilter = total;
        
        try {
            result.put("iTotalRecords", total);
            result.put("iTotalDisplayRecords", totalAfterFilter);
            result.put("aaData", data);
        } catch (Exception e) {

        }
        
        return result;
    }
    
    public String ManageDesc(String getDesc){
        String display = "";
        String descData = getDesc == null ? "" : getDesc;
        String[] desc = descData.split("");
        if(desc.length>35){
            for (int j = 0; j < 37; j++) {
                display += desc[j];
            }
            display +=".....";
        }else{
            for (int j = 0; j < desc.length; j++) {
                display += desc[j];
            }
        }
        return display;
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
        processRequest(request, response);
        int iCommand = Integer.parseInt(request.getParameter("command"));
        if (iCommand==Command.LOAD){
            int table = Integer.parseInt(request.getParameter("table"));
            if (table==1){
                JSONObject result = new JSONObject();
                String user = request.getParameter("user");
                
                result = listJnsKetetapan(request, response,user);
                response.setContentType("application/json");
                response.setHeader("Cache-Control", "no-store");
                PrintWriter out = response.getWriter();
                out.print(result);
            }else if (table==2){
                JSONObject result = new JSONObject();
                String user = request.getParameter("user");
                
                result = listMapPajak(request, response,user);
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
