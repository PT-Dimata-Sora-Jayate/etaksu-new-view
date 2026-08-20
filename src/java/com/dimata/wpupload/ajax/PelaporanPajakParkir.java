/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.dimata.wpupload.ajax;

import com.dimata.qdep.form.FRMQueryString;
import com.dimata.util.Command;
import com.dimata.wpupload.entity.parkir.PstTarifParkir;
import com.dimata.wpupload.entity.parkir.TarifParkir;
import com.dimata.wpupload.form.esptpd.FrmESPTPD;
import com.dimata.wpupload.form.parkir.CtrlTarifParkir;
import com.dimata.wpupload.form.parkir.FrmTarifParkir;
import java.io.IOException;
import java.io.PrintWriter;
import java.text.SimpleDateFormat;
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
public class PelaporanPajakParkir extends HttpServlet {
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
        //GET REQUEST
	int iCommand = FRMQueryString.requestCommand(request);
        String action = FRMQueryString.requestString(request,"action");
        Long userId = FRMQueryString.requestLong(request, "userid");
        
        String pattern = "yyyy-MM-dd";
        SimpleDateFormat dateFormat = new SimpleDateFormat(pattern);
        
        if(iCommand == Command.LOAD){
            JSONObject Jrespon = new JSONObject();
            String dataHtml = "";
            String respon = "";
            if(action.equals("gettarif")){
                String massa = FRMQueryString.requestString(request,FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_MASA_PAJAK]);
                String tahun = FRMQueryString.requestString(request,FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_TAHUN_PAJAK]);
                try {
                    String wrGetTarif = "YEAR(`"+PstTarifParkir.fieldNames[PstTarifParkir.FLD_TGL_BERLAKU]+"`) <= '"+tahun+"' ";
                           wrGetTarif += " AND MONTH(`"+PstTarifParkir.fieldNames[PstTarifParkir.FLD_TGL_BERLAKU]+"`) <= '"+massa+"'";
                    String order = PstTarifParkir.fieldNames[PstTarifParkir.FLD_TGL_BERLAKU]+" DESC";
                    Vector getTarif = PstTarifParkir.list(0, 1, wrGetTarif, order);
                    dataHtml = "0";
                    if(getTarif.size()>0){
                        TarifParkir entpar = (TarifParkir) getTarif.get(0);
                        dataHtml = ""+entpar.getTarif();
                    }
                } catch (Exception e) {
                    dataHtml = e.getMessage();
                    respon = "error";
                }
                
                try {
                    Jrespon.put("datahtml", dataHtml);
                    Jrespon.put("respon", respon);
                } catch (Exception e) {
                }

                response.getWriter().print(Jrespon);
            }else if(action.equals("modalTarifPark")){
                String showModal = "";
                
                try {
                    long oidEdit = FRMQueryString.requestLong(request,"oidEdit");
                    TarifParkir entParkir = new TarifParkir();
                    
                    if(oidEdit!=0){
                        entParkir = PstTarifParkir.fetchExc(oidEdit);
                    }
                    String date = dateFormat.format(entParkir.getTglBerlaku());
                    
                    showModal   +=""
                    +   "<div class=\"row\">\n" +
                            "<div class=\"col-xl-12\">\n" +
                                "<div class=\"card-body\">\n" +
                                    "<div class=\"form-row\">\n" +
                                        "<div class=\"col-md-6\">\n" +
                                            "<div class=\"form-group\">\n" +
                                                "<label class=\"control-label\">Tarif</label>\n" +
                                                "<input type=\"hidden\" value='"+entParkir.getOID()+"' id='"+FrmTarifParkir.fieldNames[FrmTarifParkir.FRM_FIELD_ID_TARIF]+"' name='"+FrmTarifParkir.fieldNames[FrmTarifParkir.FRM_FIELD_ID_TARIF]+"' class=\"form-control form-control-sm searchPayment ui-autocomplete-input\" > \n" +
                                                "<input TYPE='TEXT' id='"+FrmTarifParkir.fieldNames[FrmTarifParkir.FRM_FIELD_TARIF]+"'  NAME='"+FrmTarifParkir.fieldNames[FrmTarifParkir.FRM_FIELD_TARIF]+"' class='form-control' VALUE='"+entParkir.getTarif()+"'> \n" +
                                            "</div>\n" +
                                        "</div>\n" +
                                        "<div class=\"col-md-6\">\n" +
                                            "<div class=\"form-group\">\n" +
                                                "<label class=\"control-label\">Massa Berlaku</label>\n" +
                                                "<input TYPE='date' id='"+FrmTarifParkir.fieldNames[FrmTarifParkir.FRM_FIELD_TGL_BERLAKU]+"'  NAME='"+FrmTarifParkir.fieldNames[FrmTarifParkir.FRM_FIELD_TGL_BERLAKU]+"' class='form-control' VALUE='"+date+"'> \n" +
                                            "</div>\n" +
                                        "</div>\n" +
                                    "</div>\n" +
                                "</div>\n" +
                            "</div>\n" +
                        "</div>";
                    
                    dataHtml = showModal;
                    respon = "success";
                } catch (Exception e) {
                    dataHtml = e.getMessage();
                    respon = "error";
                }
                
                try {
                    Jrespon.put("datahtml", dataHtml);
                    Jrespon.put("respon", respon);
                } catch (Exception e) {
                }
                
                response.getWriter().print(Jrespon);
            }
        }else if (iCommand == Command.SAVE) {
            JSONObject Jrespon = new JSONObject();
            String dataHtml = "";
            String respon = "";
            String url = request.getContextPath();
            
            if(action.equals("addedit")){
                try {
                    CtrlTarifParkir ctrlTarifParkir = new CtrlTarifParkir(request);
                    String massaBerlaku = FRMQueryString.requestString(request, FrmTarifParkir.fieldNames[FrmTarifParkir.FRM_FIELD_TGL_BERLAKU]);
                    long DataOid = FRMQueryString.requestLong(request, "DataOid");
                    
                    TarifParkir entChk = new TarifParkir();
                    Vector datachk = new Vector();
                    
                    if(DataOid != 0){entChk = PstTarifParkir.fetchExc(DataOid);}
                    String wrCheck = PstTarifParkir.fieldNames[PstTarifParkir.FLD_TGL_BERLAKU]+" >= '"+massaBerlaku+"'";
                    if(DataOid!=0){
                        wrCheck += " AND "+PstTarifParkir.fieldNames[PstTarifParkir.FLD_ID_TARIF]+" != '"+DataOid+"'";
                    }
                    datachk = PstTarifParkir.list(0, 5, wrCheck, "");
                        
                    if(datachk.size() == 0){
                        ctrlTarifParkir.action(Command.SAVE, DataOid,userId,url);
                        String status = DataOid == 0 ? "Menambah" : "Mengubah";
                        if (ctrlTarifParkir.getoid() !=0 ) {
                            dataHtml = "Berhasil "+status+" Kabupaten";
                            respon = ""+Command.INSERT_SUCCES;
                        }else{
                            dataHtml = "Gagal "+status+" Kabupaten";
                            respon = "0";
                        }
                    }else{
                        dataHtml ="Data Sudah Ada";
                        respon = "error";
                    }
                } catch (Exception e) {
                    dataHtml = e.getMessage();
                    respon = "error";
                }
            }
            try {
                Jrespon.put("datahtml", dataHtml);
                Jrespon.put("respon", respon);
            } catch (Exception e) {
            }

            response.getWriter().print(Jrespon);
        }else if (iCommand == Command.DELETE) {
            JSONObject Jrespon = new JSONObject();
            String dataHtml = "";
            String respon = "";
            String url = request.getContextPath();
            if(action.equals("delTarif")){
                try {
                    CtrlTarifParkir ctrlTarifParkir = new CtrlTarifParkir(request);
                    long DataOid = FRMQueryString.requestLong(request, "DataOid");

                    ctrlTarifParkir.action(Command.DELETE, DataOid,userId,url);
                    if (ctrlTarifParkir.getoid() !=0 ) {
                        dataHtml = "Berhasil Hapus Tarif";
                        respon = ""+Command.DELETE_SUCCES;
                    }else{
                        dataHtml = "gagal Hapus Tarif";
                        respon = "error";
                    }
                } catch (Exception e) {
                    dataHtml = e.getMessage();
                    respon = "error";
                }
            }
            
            try {
                    Jrespon.put("datahtml", dataHtml);
                    Jrespon.put("respon", respon);
                } catch (Exception e) {
                }
                
                response.getWriter().print(Jrespon);
        }
    }
    
    //table laporan piutang
    public JSONObject listTarif (HttpServletRequest request, HttpServletResponse response,String user){
        JSONObject result = new JSONObject();
        
        String[] cols = {   
                            ""+PstTarifParkir.fieldNames[PstTarifParkir.FLD_TARIF]+"", 
                            ""+PstTarifParkir.fieldNames[PstTarifParkir.FLD_TGL_BERLAKU]+""
                        };
      
        int amount = 10;
        int start = 0;
        int col = 0;
        String dir = "asc";
        String order = "";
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
            whereClause +=" AND ("+PstTarifParkir.fieldNames[PstTarifParkir.FLD_TARIF]+" like '%"+this.searchTerm+"%'";
            whereClause +=" or `"+PstTarifParkir.fieldNames[PstTarifParkir.FLD_TGL_BERLAKU]+"` like '%"+this.searchTerm+"%'";
            whereClause += ")";
        }
        
        int total = -1;
        Vector listTarif = PstTarifParkir.list(0, 0, whereClause, "");
        total =listTarif.size();
        
        try {
            result = getTarif(total, request,user,whereClause);
        } catch(Exception ex){
            System.out.println(ex);
        }
       
       return result;
    }
    public JSONObject getTarif(int total, HttpServletRequest request,String user, String whereClause) throws JSONException{
        int totalAfterFilter = total;
        JSONObject result = new JSONObject();
        JSONArray array = new JSONArray();
        String order ="";
        
        if (this.colOrder>=0){
            order += ""+colName+" "+dir+"";
        }
        order = PstTarifParkir.fieldNames[PstTarifParkir.FLD_TGL_BERLAKU]+" DESC";
      
        Vector listTarif = PstTarifParkir.list(start, amount, whereClause, order);
        
        for (int i =0 ; i<=listTarif.size()-1;i++){
            TarifParkir entParkir = (TarifParkir) listTarif.get(i);
            JSONArray ja = new JSONArray();
            
            ja.put(entParkir.getTarif());
            ja.put(entParkir.getTglBerlaku());
            String Button ="<button style=\"margin-left: 0px\" type=\"button\" value='"+entParkir.getOID()+"' class=\"btn btn-warning btnTbhTarif\" id=\"btnTbhTarif\">Edit</button>&nbsp;&nbsp;&nbsp;"
                        + "<button style=\"margin-left: 0px\" type=\"button\" value='"+entParkir.getOID()+"' class=\"btn btn-danger btnDelTarif\" id=\"btnDelTarif\">Delete</button>";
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
                
                result = listTarif(request, response,user);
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
