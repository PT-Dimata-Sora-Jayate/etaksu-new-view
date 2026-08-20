/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.dimata.wpupload.ajax.masterData;

import com.dimata.qdep.db.DBException;
import com.dimata.qdep.form.FRMQueryString;
import com.dimata.util.Command;
import com.dimata.util.Formater;
import com.dimata.wpupload.entity.namaKabid.NamaKabid;
import com.dimata.wpupload.entity.namaKabid.PstNamaKabid;
import com.dimata.wpupload.form.namaKabid.CtrlNamaKabid;
import com.dimata.wpupload.form.namaKabid.FrmNamaKabid;
import com.dimata.wpupload.logoffice.log_office;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Date;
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
public class namaKabidAjax extends HttpServlet {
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
        log_office logSysHistory = new log_office();
        String url = request.getContextPath();
        
        if(iCommand == Command.LIST){
            JSONObject Jrespon = new JSONObject();
            String msgStatus = "";
            String dataHtml = "";
            String dataForm = "";
            
            if(action.equals("modalform")){
                try {
                    NamaKabid entNamaKabid = new NamaKabid();
                    Long dataID = FRMQueryString.requestLong(request, "dataId");
                    int validasi = FRMQueryString.requestInt(request, "validasi");
                    if(dataID!=0){
                        entNamaKabid = PstNamaKabid.fetchExc(dataID);
                    }
                    if(validasi == 1){
                        FrmNamaKabid frmNamaKabid = new FrmNamaKabid();
                        frmNamaKabid.requestEntityObject(entNamaKabid);
                        entNamaKabid.ValidasiForm(entNamaKabid);
                    }
                    dataHtml = formInput(entNamaKabid);
                    msgStatus = "success";
                } catch (DBException e) {
                    dataHtml = ""+e.getMessage();
                    msgStatus = "error";
                }
            }else if(action.equals("addnewdata")){
                NamaKabid entNamaKabid = new NamaKabid();
                CtrlNamaKabid ctrlNamaKabid = new CtrlNamaKabid(request);
                long dataEdit = FRMQueryString.requestLong(request, FrmNamaKabid.fieldNames[FrmNamaKabid.FRM_FIELD_ID_KABID]);
                
                try {
                    FrmNamaKabid frmNamaKabid = new FrmNamaKabid();
                    frmNamaKabid = new FrmNamaKabid(request, entNamaKabid);
                    frmNamaKabid.requestEntityObject(entNamaKabid);
                    entNamaKabid.ValidasiForm(entNamaKabid);
                    
                    if(!entNamaKabid.isValidasiError()){
                        int statusAct = ctrlNamaKabid.action(Command.SAVE, dataEdit,request);
                        String status = dataEdit == 0 ? "Menambah" : "Mengubah";
                        if(statusAct == 0){
                            dataHtml = "Berhasil "+status+" Nama Kabid";
                            msgStatus = "success";
                            String detail = "Nama :"+entNamaKabid.getNama_kabid()+" | NIP :"+entNamaKabid.getNip()+" | Tgl Berlaku : "+entNamaKabid.getTanggal_berlaku();
                            if(dataEdit !=0 ){
                                logSysHistory.updatetLog(ctrlNamaKabid.getOid(), detail, PstNamaKabid.TBL_NAMA_KABID , "", "phrbackoffice/master_data/nama-kabid.jsp", userId);
                            }else{
                                logSysHistory.insertLog(ctrlNamaKabid.getOid(), detail, PstNamaKabid.TBL_NAMA_KABID , "", "phrbackoffice/master_data/nama-kabid.jsp", userId);
                            }
                        }else{
                            dataHtml = "Gagal "+status+" Nama Kabid";
                            msgStatus = "error";
                        }
                    }else{
                        dataHtml = "Gagal Form Tidak Lengkap";
                        msgStatus = "error";
                    }
                    dataForm = formInput(entNamaKabid);
                } catch (Exception e) {
                    dataHtml = e.getMessage();
                    msgStatus = "error";
                }
            }else if(action.equals("deldata")){
                long dataDel = FRMQueryString.requestLong(request, "dataDel");
                try {
                    NamaKabid entNamaKabid = new NamaKabid();
                    entNamaKabid = PstNamaKabid.fetchExc(dataDel);
                    long oidDel = PstNamaKabid.deleteExc(dataDel);
                    if(oidDel != 0){
                        dataHtml = "Berhasil Menghapus Nama Kabid";
                        msgStatus = "success";
                        
                        String detail = "Nama :"+entNamaKabid.getNama_kabid()+" | NIP :"+entNamaKabid.getNip()+" | Tgl Berlaku : "+entNamaKabid.getTanggal_berlaku();
                        logSysHistory.deleteLog(dataDel, detail, PstNamaKabid.TBL_NAMA_KABID , "", "phrbackoffice/master_data/nama-kabid.jsp", userId);
                    }else{
                        dataHtml = "Gagal Menghapus Nama Kabid";
                        msgStatus = "error";
                    }
                } catch (DBException e) {
                    dataHtml = e.getMessage();
                    msgStatus = "error";
                }
            }
            try {
                Jrespon.put("htmldata", dataHtml);
                Jrespon.put("fromload", dataForm);
                Jrespon.put("status", msgStatus);
            } catch (JSONException e) {
            }
            response.getWriter().print(Jrespon);
        }
    }
    
    //table all ketetapan 
    public JSONObject listNamaKabid(HttpServletRequest request, HttpServletResponse response,String user){
        JSONObject result = new JSONObject();
        
        String[] cols = {
                            PstNamaKabid.fieldNames[PstNamaKabid.FLD_NAMA_KABID],
                            PstNamaKabid.fieldNames[PstNamaKabid.FLD_NIP],
                            PstNamaKabid.fieldNames[PstNamaKabid.FLD_TANGGAL_BERLAKU]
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
            whereClause +=" AND ("+PstNamaKabid.fieldNames[PstNamaKabid.FLD_NAMA_KABID]+" like '%"+this.searchTerm+"%'";
            whereClause +=" OR "+PstNamaKabid.fieldNames[PstNamaKabid.FLD_NIP]+" like '%"+this.searchTerm+"%'";
            whereClause +=" OR "+PstNamaKabid.fieldNames[PstNamaKabid.FLD_TANGGAL_BERLAKU]+" like '%"+this.searchTerm+"%'";
            whereClause += ")";
        }
        
        int total = -1; 
        Vector jenisPajak = PstNamaKabid.list(0, 0, whereClause, "");
        total = jenisPajak.size();
        
        try {
             result = getJnsPajak(total, request,whereClause);
        } catch(Exception ex){
            System.out.println(ex);
        }
       
       return result;
    }
    public JSONObject getJnsPajak(int total, HttpServletRequest request,String whereClause) throws JSONException{
        int totalAfterFilter = total;
        JSONObject result = new JSONObject();
        JSONArray data = new JSONArray();
        String order = "";
        
        if (this.colOrder>=0){
            order += ""+colName+" "+dir+"";
        }
        
        Vector namaKabid = PstNamaKabid.list(start, amount, whereClause, order);
        
        for (int i =0 ; i<=namaKabid.size()-1;i++){
            NamaKabid entNamaKabid = (NamaKabid) namaKabid.get(i);
            JSONArray ja = new JSONArray();
            String button = "";
            
            ja.put(""+entNamaKabid.getNama_kabid());
            ja.put(""+entNamaKabid.getNip());
            ja.put(""+entNamaKabid.getTanggal_berlaku());
            button += "<button  type='button' id = 'btnTbhKabid' class='btn btn-warning btn-sm btnTbhKabid'"
                    + " value='"+entNamaKabid.getOID()+ "'>Edit</button>";
            button += "<button style=\"margin-left:10px;\"  type='button' id='btndel' class='btn btn-danger btn-sm btndel'"
                    + " value='"+entNamaKabid.getOID()+ "'>Hapus</button>";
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
    
    public String formInput(NamaKabid entNamaKabid){
        String date = "";
        Date nowDate = new Date();
        date = Formater.formatDate(nowDate, "yyyy-MM-dd");
        
        if(entNamaKabid.getOID() != 0){
            date = Formater.formatDate(entNamaKabid.getTanggal_berlaku(), "yyyy-MM-dd");
        }
        
        String form = "";
        form   +=""
                    +   "<div class=\"row\">\n" +
                            "<div class=\"col-xl-12\">\n" +
                                "<div class=\"card-body\">\n" +
                                    "<div class=\"form-row\">\n" +
                                        "<div class=\"col-md-4\">\n" +
                                            "<div class=\"form-group\">\n" +
                                                "<label class=\"control-label\">Nama Kabid</label>\n" +
                                                "<input type=\"hidden\" value='"+entNamaKabid.getOID()+"' id='"+FrmNamaKabid.fieldNames[FrmNamaKabid.FRM_FIELD_ID_KABID]+"' name='"+FrmNamaKabid.fieldNames[FrmNamaKabid.FRM_FIELD_ID_KABID]+"' class=\"form-control searchPayment ui-autocomplete-input\" > \n" +
                                                "<input type=\"TEXT\" value='"+entNamaKabid.getNama_kabid()+"' id='"+FrmNamaKabid.fieldNames[FrmNamaKabid.FRM_FIELD_NAMA_KABID]+"' autocomplete=\"off\" name='"+FrmNamaKabid.fieldNames[FrmNamaKabid.FRM_FIELD_NAMA_KABID]+"' class=\"form-control searchPayment ui-autocomplete-input\" > \n" +
                                                "<i style='color: red;'>"+entNamaKabid.getValidNamaKabid()+"</i>"+ 
                                            "</div>\n" +
                                        "</div>\n" +
                                        "<div class=\"col-md-4\">\n" +
                                            "<div class=\"form-group\">\n" +
                                                "<label class=\"control-label\">NIP Kabid</label>\n" +
                                                "<input type=\"TEXT\" value='"+entNamaKabid.getNip()+"' id='"+FrmNamaKabid.fieldNames[FrmNamaKabid.FRM_FIELD_NIP]+"' autocomplete=\"off\" name='"+FrmNamaKabid.fieldNames[FrmNamaKabid.FRM_FIELD_NIP]+"' class=\"form-control searchPayment ui-autocomplete-input\"> \n" +
                                                "<i style='color: red;'>"+entNamaKabid.getValidNip()+"</i>"+ 
                                            "</div>\n" +
                                        "</div>\n" +
                                        "<div class=\"col-md-4\">\n" +
                                            "<div class=\"form-group\">\n" +
                                                "<label class=\"control-label\">Tanggal Berlaku</label>\n" +
                                                "<input type=\"date\" value='"+date+"' id='"+FrmNamaKabid.fieldNames[FrmNamaKabid.FRM_FIELD_TANGGAL_BERLAKU]+"' autocomplete=\"off\" name='"+FrmNamaKabid.fieldNames[FrmNamaKabid.FRM_FIELD_TANGGAL_BERLAKU]+"' class=\"form-control searchPayment ui-autocomplete-input\"> \n" +
                                                "<i style='color: red;'>"+entNamaKabid.getValidTglBerlaku()+"</i>"+ 
                                            "</div>\n" +
                                        "</div>\n" +
                                    "</div>\n" +
                                "</div>\n" +
                            "</div>\n" +
                        "</div>";
        return form;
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
                
                result = listNamaKabid(request, response,user);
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
