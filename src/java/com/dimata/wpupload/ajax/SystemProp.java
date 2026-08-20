/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.dimata.wpupload.ajax;

import com.dimata.common.entity.system.PstSystemProperty;
import com.dimata.common.entity.system.SystemProperty;
import com.dimata.common.form.system.CtrlSystemProperty;
import com.dimata.common.form.system.FrmSystemProperty;
import com.dimata.qdep.form.FRMMessage;
import com.dimata.qdep.form.FRMQueryString;
import com.dimata.util.Command;
import com.dimata.wpupload.entity.esptpd.updateDenda;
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
 * @author Ardiadi
 */
public class SystemProp extends HttpServlet {
    
    private String searchTerm;
    private String colName;
    private int colOrder;
    private String dir;
    private int start;
    private int amount;

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
	    throws ServletException, IOException {
	response.setContentType("text/html;charset=UTF-8");
	
	
	//GET REQUEST
	int iCommand = FRMQueryString.requestCommand(request);
        
        String systemid = FRMQueryString.requestString(request,"systemid");
        
        if (iCommand == Command.ADD) {
            SystemProperty systemProperty = new SystemProperty();
            String readOnly = "";
            
            if(systemid.equals("") || systemid.equals("0")){
                systemProperty.setValueType("STRING");
                systemProperty.setGroup("E-TAKSU");
                systemProperty.setDisplayType("0");
            }else{
                Vector listViewSysProp = PstSystemProperty.list(0, 0, "`SYSPROP_ID` = "+systemid+"", "");
                systemProperty = (SystemProperty) listViewSysProp.get(0);
                readOnly = "readonly='readonly'";
            }
            
            String returns = "";
            returns   +=""+
                        "<div class=\"row\">\n" +
                            "<div class=\"col-xl-12\">\n" +
                                "<div class=\"card-body\">\n" +
                                    "<div class=\"form-row\">\n" +
                                        "<div class=\"col-md-6\">\n" +
                                            "<div class=\"form-group\">\n" +
                                                "<label class=\"control-label\">Nama</label>\n" +
                                                "<input type='hidden' id='"+FrmSystemProperty.fieldNames[FrmSystemProperty.FRM_ID_SYSPROP]+"'  name='"+FrmSystemProperty.fieldNames[FrmSystemProperty.FRM_ID_SYSPROP]+"' class='form-control' value='"+systemProperty.getOID()+"'> \n" +
                                                "<input type='text' id='"+FrmSystemProperty.fieldNames[FrmSystemProperty.FRM_NAME]+"'  name='"+FrmSystemProperty.fieldNames[FrmSystemProperty.FRM_NAME]+"' class='form-control' value='"+systemProperty.getName()+"' "+readOnly+"> \n" +
                                            "</div>\n" +
                                        "</div>\n" +
                                        "<div class=\"col-md-6\">\n" +
                                            "<div class=\"form-group\">\n" +
                                                "<label class=\"control-label\">Value</label>\n" +
                                                "<input type='text' id='"+FrmSystemProperty.fieldNames[FrmSystemProperty.FRM_VALUE]+"'  name='"+FrmSystemProperty.fieldNames[FrmSystemProperty.FRM_VALUE]+"' class='form-control' value='"+systemProperty.getValue()+"' > \n" +
                                            "</div>\n" +
                                        "</div>\n" +
                                    "</div>\n" +
                                    "<div class=\"form-row\">\n" +
                                        "<div class=\"col-md-6\">\n" +
                                            "<div class=\"form-group\">\n" +
                                                "<label class=\"control-label\">Value Type</label>\n" +
                                                "<input type='text' id='"+FrmSystemProperty.fieldNames[FrmSystemProperty.FRM_VALTYPE]+"'  name='"+FrmSystemProperty.fieldNames[FrmSystemProperty.FRM_VALTYPE]+"' class='form-control' value='"+systemProperty.getValueType()+"' readonly=\"readonly\"> \n" +
                                            "</div>\n" +
                                        "</div>\n" +
                                        "<div class=\"col-md-6\">\n" +
                                            "<div class=\"form-group\">\n" +
                                                "<label class=\"control-label\">Group Type</label>\n" +
                                                "<input type='text' id='"+FrmSystemProperty.fieldNames[FrmSystemProperty.FRM_GROUP]+"'  name='"+FrmSystemProperty.fieldNames[FrmSystemProperty.FRM_GROUP]+"' class='form-control' value='"+systemProperty.getGroup()+"' readonly=\"readonly\"> \n" +
                                            "</div>\n" +
                                        "</div>\n" +
                                    "</div>\n" +
                                    "<div class=\"form-row\">\n" +
                                        "<div class=\"col-md-12\">\n" +
                                            "<div class=\"form-group\">\n" +
                                                "<label class=\"control-label\">Note</label>\n" +
                                                "<textarea id='"+FrmSystemProperty.fieldNames[FrmSystemProperty.FRM_NOTE]+"'  name='"+FrmSystemProperty.fieldNames[FrmSystemProperty.FRM_NOTE]+"' class='form-control' >"+systemProperty.getNote()+"</textarea> \n" +
                                            "</div>\n" +
                                        "</div>\n" +
                                    "</div>\n" +
                                "</div>\n" +
                            "</div>\n" +
                        "</div>";
            
            response.getWriter().println(returns);
        }
        if(iCommand == Command.SAVE){
            JSONObject Jrespon = new JSONObject();
            String msgStatus = "";
            String dataHtml = "";
            
            try {
                String name = FRMQueryString.requestString(request, FrmSystemProperty.fieldNames[FrmSystemProperty.FRM_NAME]);
                String wrClause = PstSystemProperty.fieldNames[PstSystemProperty.FLD_NAME]+"= '"+name+"'";
                       wrClause+= " AND "+PstSystemProperty.fieldNames[PstSystemProperty.FLD_SYSPROP_ID]+"!="+systemid;
                Vector chek = PstSystemProperty.list(0, 0, wrClause, "");
                int iErrCode = FRMMessage.NONE;

                if(chek.size()==0){
                    CtrlSystemProperty ctrlSystemProperty = new CtrlSystemProperty(request);
                    ctrlSystemProperty.action(iCommand, Long.parseLong(systemid), request);
                    if(ctrlSystemProperty.getoid() !=0){
                        dataHtml = "Berhasil Menambah Sysprop";
                        msgStatus = "success";
                    }else{
                        dataHtml = "Gagal Menambah Sysprop";
                        msgStatus = "error";
                    }
                    
                    iErrCode = ctrlSystemProperty.getMsgCode();
                }else{
                    dataHtml = "Name Sysprop Sudah Ada";
                    msgStatus = "error";
                }
            } catch (Exception e) {
                dataHtml = e.getMessage();
                msgStatus = "error";
            }
            
            try {
                Jrespon.put("htmldata", dataHtml);
                Jrespon.put("status", msgStatus);
            } catch (JSONException e) {
            }
            response.getWriter().println(Jrespon);
        }
    }
    
    //table system prop
    public JSONObject listViewSysprop (HttpServletRequest request, HttpServletResponse response,String user){
        JSONObject result = new JSONObject();
       
        String[] cols = {""+PstSystemProperty.fieldNames[PstSystemProperty.FLD_NAME]+"", 
                        ""+PstSystemProperty.fieldNames[PstSystemProperty.FLD_VALUE]+"", 
                        ""+PstSystemProperty.fieldNames[PstSystemProperty.FLD_VALTYPE]+"", 
                        ""+PstSystemProperty.fieldNames[PstSystemProperty.FLD_GROUP]+"",
                        ""+PstSystemProperty.fieldNames[PstSystemProperty.FLD_NOTE]+"",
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
        
        String whereClause = " 1=1 ";
        
        if (this.searchTerm == null){
            whereClause += "";                  
        }else{
            whereClause +=" AND ("+PstSystemProperty.fieldNames[PstSystemProperty.FLD_NAME]+" like '%"+this.searchTerm+"%'";
            whereClause +=" or "+PstSystemProperty.fieldNames[PstSystemProperty.FLD_VALUE]+" like '%"+this.searchTerm+"%'";
            whereClause +=" or "+PstSystemProperty.fieldNames[PstSystemProperty.FLD_VALTYPE]+" like '%"+this.searchTerm+"%'";
            whereClause +=" or "+PstSystemProperty.fieldNames[PstSystemProperty.FLD_DISTYPE]+" like '%"+this.searchTerm+"%'";
            whereClause +=" or "+PstSystemProperty.fieldNames[PstSystemProperty.FLD_GROUP]+" like '%"+this.searchTerm+"%'";
            whereClause +=" or "+PstSystemProperty.fieldNames[PstSystemProperty.FLD_NOTE]+" like '%"+this.searchTerm+"%'";
            whereClause += ")";
        }
      
        int total = -1;
        Vector listViewSysProp = PstSystemProperty.list(0, 0, whereClause, "");
        total =listViewSysProp.size();
        
        try {
            result = getDataViewSysprop(total, request,user,whereClause);
        } catch(Exception ex){
            System.out.println(ex);
        }
       
       return result;
    }
    public JSONObject getDataViewSysprop (int total, HttpServletRequest request,String user, String whereClause) throws JSONException{
        int totalAfterFilter = total;
        JSONObject result = new JSONObject();
        JSONArray array = new JSONArray();
        SystemProperty systemProperty = new SystemProperty();
        String order ="";
        
        if (this.colOrder>=0){
            order += ""+PstSystemProperty.TBL_SYSPROP+"."+colName+" "+dir+"";
        }
        
        Vector listViewSysProp = PstSystemProperty.list(start, amount, whereClause, order);
        
        for (int i =0 ; i<=listViewSysProp.size()-1;i++){
            systemProperty = (SystemProperty) listViewSysProp.get(i);
            JSONArray ja = new JSONArray();
           
            ja.put(systemProperty.getName());
            ja.put(systemProperty.getValue());
            ja.put(systemProperty.getValueType());
            ja.put(systemProperty.getGroup());
            ja.put(systemProperty.getNote());
            ja.put("<button id = 'btntambah' class=\"btn btn-warning btn-sm btntambah\" value='"+systemProperty.getOID()+"'>Ubah</button>");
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
                //load system prop
                JSONObject result = new JSONObject();
                String user = request.getParameter("user");
                
                result = listViewSysprop(request, response,user);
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
