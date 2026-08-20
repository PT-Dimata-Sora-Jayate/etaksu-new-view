/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.dimata.wpupload.ajax.masterData;

import com.dimata.abt_pdam.entity.jenisPajak.JenisPajak;
import com.dimata.abt_pdam.entity.jenisPajak.PstJenisPajak;
import com.dimata.abt_pdam.form.jenisPajak.CtrlJenisPajak;
import com.dimata.abt_pdam.form.jenisPajak.FrmJenisPajak;
import com.dimata.qdep.db.DBException;
import com.dimata.qdep.form.FRMQueryString;
import com.dimata.util.Command;
import com.dimata.webclient.AppSetting;
import com.dimata.wpupload.entity.wpnamabadan.PstNamaBadan;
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
public class jenisPajak extends HttpServlet {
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
        
        if(iCommand == Command.LIST){
            JSONObject Jrespon = new JSONObject();
            String msgStatus = "";
            String dataHtml = "";
            
            if(action.equals("modalform")){
                try {
                    JenisPajak entpjk = new JenisPajak();
                    Long dataID = FRMQueryString.requestLong(request, "dataId");
                    String readonly = "";
                    if(dataID!=0){
                        entpjk = PstJenisPajak.fetchExc(dataID);
                        readonly = "readonly";
                    }
                    
                    String modal = "";
                    modal   +=""
                    +   "<div class=\"row\">\n" +
                            "<div class=\"col-xl-12\">\n" +
                                "<div class=\"card-body\">\n" +
                                    "<div class=\"form-row\">\n" +
                                        "<div class=\"col-md-6\">\n" +
                                            "<div class=\"form-group\">\n" +
                                                "<label class=\"control-label\">Nama Instansi</label>\n" +
                                                "<input type=\"hidden\" value='"+entpjk.getOID()+"' id='"+FrmJenisPajak.fieldNames[FrmJenisPajak.FRM_FIELD_OID_JENIS]+"' name='"+FrmJenisPajak.fieldNames[FrmJenisPajak.FRM_FIELD_OID_JENIS]+"' class=\"form-control searchPayment ui-autocomplete-input\" > \n" +
                                                "<input type=\"TEXT\" value='"+entpjk.getNama()+"' id='"+FrmJenisPajak.fieldNames[FrmJenisPajak.FRM_FIELD_NAMA]+"' autocomplete=\"off\" name='"+FrmJenisPajak.fieldNames[FrmJenisPajak.FRM_FIELD_NAMA]+"' class=\"form-control searchPayment ui-autocomplete-input\" > \n" +
                                            "</div>\n" +
                                        "</div>\n" +
                                        "<div class=\"col-md-6\">\n" +
                                            "<div class=\"form-group\">\n" +
                                                "<label class=\"control-label\">Kode Instansi</label>\n" +
                                                "<input type=\"TEXT\" value='"+entpjk.getKode()+"' id='"+FrmJenisPajak.fieldNames[FrmJenisPajak.FRM_FIELD_KODE]+"' autocomplete=\"off\" name='"+FrmJenisPajak.fieldNames[FrmJenisPajak.FRM_FIELD_KODE]+"' class=\"form-control searchPayment ui-autocomplete-input\"> \n" +
                                            "</div>\n" +
                                        "</div>\n" +
                                    "</div>\n" +
                                    "<div class=\"form-row\">\n" +
                                        "<div class=\"col-md-6\">\n" +
                                            "<div class=\"form-group\">\n" +
                                                "<label class=\"control-label\">Nomer Instansi</label>\n" +
                                                "<input type=\"TEXT\" value='"+entpjk.getNomor()+"' id='"+FrmJenisPajak.fieldNames[FrmJenisPajak.FRM_FIELD_NOMER]+"' autocomplete=\"off\" name='"+FrmJenisPajak.fieldNames[FrmJenisPajak.FRM_FIELD_NOMER]+"' class=\"form-control searchPayment ui-autocomplete-input\" "+readonly+"> \n" +
                                            "</div>\n" +
                                        "</div>\n" +
                                        "<div class=\"col-md-6\">\n" +
                                            "<div class=\"form-group\">\n" +
                                                "<label class=\"control-label\">Rekening Instansi</label>\n" +
                                                "<input type=\"TEXT\" value='"+entpjk.getNoRek()+"' id='"+FrmJenisPajak.fieldNames[FrmJenisPajak.FRM_FIELD_NO_REK]+"' autocomplete=\"off\" name='"+FrmJenisPajak.fieldNames[FrmJenisPajak.FRM_FIELD_NO_REK]+"' class=\"form-control searchPayment ui-autocomplete-input\" > \n" +
                                            "</div>\n" +
                                        "</div>\n" +
                                    "</div>\n" +
                                "</div>\n" +
                            "</div>\n" +
                        "</div>";
                    dataHtml = modal;
                    msgStatus = "success";
                } catch (DBException e) {
                    dataHtml = ""+e.getMessage();
                    msgStatus = "error";
                }
            }else if(action.equals("addnewdata")){
                CtrlJenisPajak ctrlJenisPajak = new CtrlJenisPajak(request);
                long dataEdit = FRMQueryString.requestLong(request, FrmJenisPajak.fieldNames[FrmJenisPajak.FRM_FIELD_OID_JENIS]);
                try {
                    Vector chekNo = new Vector();
                    if(dataEdit == 0 && dataEdit == 0){
                        String nomerInstansi = FRMQueryString.requestString(request, FrmJenisPajak.fieldNames[FrmJenisPajak.FRM_FIELD_NOMER]);
                        String kodeInstansi = FRMQueryString.requestString(request, FrmJenisPajak.fieldNames[FrmJenisPajak.FRM_FIELD_KODE]);
                        String namaInstansi = FRMQueryString.requestString(request, FrmJenisPajak.fieldNames[FrmJenisPajak.FRM_FIELD_NAMA]);
                        
                        String wrCheck = PstJenisPajak.fieldNames[PstJenisPajak.FLD_NOMER]+"="+nomerInstansi;
                               wrCheck+= " OR "+PstJenisPajak.fieldNames[PstJenisPajak.FLD_KODE]+"='"+kodeInstansi+"'";
                               wrCheck+= " OR "+PstJenisPajak.fieldNames[PstJenisPajak.FLD_NAMA]+"='"+namaInstansi+"'";
                        chekNo = PstJenisPajak.list(0, 5, wrCheck, "");
                    }
                    if(chekNo.size() == 0){
                        ctrlJenisPajak.action(Command.SAVE, dataEdit,userId,url);
                        String status = dataEdit == 0 ? "Menambah" : "Mengubah";
                        if(ctrlJenisPajak.getoid() != 0){
                            dataHtml = "Berhasil "+status+" Jenis Instansi";
                            msgStatus = "success";
                        }else{
                            dataHtml = "Gagal "+status+" Jenis Instansi";
                            msgStatus = "error";
                        }
                    }else{
                        dataHtml = "Nama,Nomer Atau Kode Isntansi Sudah Ada";
                        msgStatus = "error";
                    }
                } catch (Exception e) {
                    dataHtml = e.getMessage();
                    msgStatus = "error";
                }
            }else if(action.equals("deldata")){
                long dataDel = FRMQueryString.requestLong(request, "dataDel");
                try {
                    JenisPajak entpjk = new JenisPajak();
                    Vector dataWpVec = new Vector();
                    if(dataDel!=0){
                        entpjk = PstJenisPajak.fetchExc(dataDel);
                        String dataWp = PstNamaBadan.fieldNames[PstNamaBadan.FLD_KODE_JENIS_WP]+"="+entpjk.getNomor();
                        dataWpVec = PstNamaBadan.list(0, 5, dataWp, "");
                    }
                    
                    if(dataWpVec.size()==0){
                        if(dataDel!=0){
                            //log
                            String ditail = "Instansi : "+entpjk.getNama()+"";
                            String urlaction = url+""+AppSetting.MASTER_FOLDER+"/wp-home.jsp";
                            log_office logSysHistory = new log_office();
                            logSysHistory.deleteLog(entpjk.getOID(), ditail, PstJenisPajak.TBL_JENIS_PAJAK , "", urlaction, userId);
                        }

                        long oidDel = PstJenisPajak.deleteExc(dataDel);

                        if(oidDel != 0){
                            dataHtml = "Berhasil Menghapus Jenis Instansi";
                            msgStatus = "success";
                        }else{
                            dataHtml = "Gagal Menghapus Jenis Instansi";
                            msgStatus = "error";
                        }
                    }else{
                        dataHtml = "Gagal Menghapus Jenis Instansi Sudah Di Gunakan";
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
    
    //table all ketetapan 
    public JSONObject listJnsPajak(HttpServletRequest request, HttpServletResponse response,String user){
        JSONObject result = new JSONObject();
        
        String[] cols = {
                            PstJenisPajak.fieldNames[PstJenisPajak.FLD_NAMA],
                            PstJenisPajak.fieldNames[PstJenisPajak.FLD_KODE],
                            PstJenisPajak.fieldNames[PstJenisPajak.FLD_NOMER],
                            PstJenisPajak.fieldNames[PstJenisPajak.FLD_NO_REK]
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
            whereClause +=" or "+PstJenisPajak.fieldNames[PstJenisPajak.FLD_KODE]+" like '%"+this.searchTerm+"%'";
            whereClause +=" or "+PstJenisPajak.fieldNames[PstJenisPajak.FLD_NOMER]+" like '%"+this.searchTerm+"%'";
            whereClause +=" or "+PstJenisPajak.fieldNames[PstJenisPajak.FLD_NO_REK]+" like '%"+this.searchTerm+"%'";
            whereClause += ")";
        }
        
        int total = -1;
        Vector jenisPajak = PstJenisPajak.list(0, 0, whereClause, "");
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
        
        Vector jenisPajak = PstJenisPajak.list(start, amount, whereClause, order);
        
        for (int i =0 ; i<=jenisPajak.size()-1;i++){
            JenisPajak entPajak = (JenisPajak) jenisPajak.get(i);
            JSONArray ja = new JSONArray();
            String button = "";
            
            ja.put(""+entPajak.getNama());
            ja.put(""+entPajak.getKode());
            ja.put(""+entPajak.getNomor());
            ja.put(""+entPajak.getNoRek());
            button += "<button  type='button' id = 'btnTambahInstansi' class='btn btn-warning btn-sm btnTambahInstansi'"
                    + " value='"+entPajak.getOID()+ "'>Edit</button>";
            button += "<button style=\"margin-left:10px;\"  type='button' id='btndel' class='btn btn-danger btn-sm btndel'"
                    + " value='"+entPajak.getOID()+ "'>Hapus</button>";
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
                
                result = listJnsPajak(request, response,user);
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

