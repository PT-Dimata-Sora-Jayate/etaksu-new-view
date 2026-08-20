/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

import com.dimata.common.db.DBException;
import com.dimata.gui.jsp.ControlCheckBox;
import com.dimata.gui.jsp.ControlCombo;
import com.dimata.qdep.form.FRMMessage;
import com.dimata.qdep.form.FRMQueryString;
import com.dimata.saras.entity.admin.AppGroup;
import com.dimata.saras.entity.admin.AppUser;
import com.dimata.saras.entity.admin.PstAppGroup;
import com.dimata.saras.entity.admin.PstAppUser;
import com.dimata.saras.entity.admin.PstUserGroup;
import com.dimata.saras.form.admin.CtrlAppUser;
import com.dimata.saras.form.admin.FrmAppUser;
import com.dimata.saras.session.admin.SessAppUser;
import com.dimata.util.Command;
import java.io.IOException;
import java.io.PrintWriter;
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
public class UserListAjax extends HttpServlet {

    //using search on list table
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
        int iCommand = FRMQueryString.requestCommand(request);//get action
        int modul = FRMQueryString.requestInt(request, "modul");//action modul
        String DataHistory = FRMQueryString.requestString(request, "DataHistory");//action user
        PrintWriter out = response.getWriter();
        
         //massage staus respon
        JSONObject Obmassage = new JSONObject();
        JSONArray JsStatus = new JSONArray();
        JSONArray JsRespon = new JSONArray();
        
        //action save or edit
        if (iCommand == Command.SAVE) {
            long DataOid = FRMQueryString.requestLong(request, "DataOid");
            if (modul == Command.MOD_USER) {
                CtrlAppUser ctrlAppUser = new CtrlAppUser(request);
                try {
                    ctrlAppUser.action(iCommand, DataOid, request,DataHistory);
                    if (ctrlAppUser.getDataOid() !=0 ) {
                        JsRespon.put(ctrlAppUser.getMessage());
                        JsStatus.put(Command.INSERT_SUCCES);
                    }else{
                        JsRespon.put(ctrlAppUser.getMessage());
                        JsStatus.put(0);
                    }
                } catch (DBException ex) {
                    Logger.getLogger(UserListAjax.class.getName()).log(Level.SEVERE, null, ex);
                }
                
                try {
                    Obmassage.put("massage", JsRespon);
                    Obmassage.put("status", JsStatus);
                } catch (JSONException ex) {
                    Logger.getLogger(UserListAjax.class.getName()).log(Level.SEVERE, null, ex);
                }
            }
            out.print(Obmassage);
        }
        
        //show modal
        if (iCommand == Command.SHOW_MODAL) {
            String showModal = "";
            long DataOid = FRMQueryString.requestLong(request, "DataOid");
            
            if(modul == Command.MOD_USER){
                //action edit
                int excCode = FRMMessage.NONE;
                CtrlAppUser ctrlAppUser = new CtrlAppUser(request);
                String WRuser = PstAppUser.fieldNames[PstAppUser.FLD_USER_ID]+"="+DataOid;
                AppUser entapAppUser = new AppUser();
                try {
                    excCode = ctrlAppUser.action(Command.EDIT, DataOid, request, "");
                } catch (DBException ex) {
                    Logger.getLogger(UserListAjax.class.getName()).log(Level.SEVERE, null, ex);
                }
                entapAppUser = ctrlAppUser.getAppUser();
                
                
                showModal = "<div class='form-horizontal'> \n" +
"                                    <div class='control-group'> \n" +
"                                        <label class='control-label' FOR='"+FrmAppUser.fieldNames[FrmAppUser.FRM_LOGIN_ID]+"' >Id Pemakai</label> \n" +
"                                        <div class='controls'> \n" +
"                                            <input TYPE='hidden' id='"+FrmAppUser.fieldNames[FrmAppUser.FRM_FIELD_USER_ID]+"' NAME='"+FrmAppUser.fieldNames[FrmAppUser.FRM_FIELD_USER_ID]+"' class='span4' VALUE='"+DataOid+"'> \n" +
"                                            <input TYPE='TEXT' id='"+FrmAppUser.fieldNames[FrmAppUser.FRM_LOGIN_ID]+"'  NAME='"+FrmAppUser.fieldNames[FrmAppUser.FRM_LOGIN_ID]+"' class='span4' VALUE='"+entapAppUser.getLoginId()+"'> \n" +
"                                        </div> \n" +
"                                    </div>\n" +
"                                     <div class='control-group'> \n" +
"                                        <label class='control-label' FOR='"+FrmAppUser.fieldNames[FrmAppUser.FRM_PASSWORD]+"' >Password</label> \n" +
"                                        <div class='controls'> \n" +
"                                            <input TYPE='password' id='"+FrmAppUser.fieldNames[FrmAppUser.FRM_PASSWORD]+"'  NAME='"+FrmAppUser.fieldNames[FrmAppUser.FRM_PASSWORD]+"' class='span4' VALUE='"+entapAppUser.getPassword()+"'> \n" +
"                                        </div> \n" +
"                                    </div>\n" +
"                                     <div class='control-group'> \n" +
"                                        <label class='control-label' FOR='"+FrmAppUser.fieldNames[FrmAppUser.FRM_CFRM_PASSWORD]+"' >Konfirmasi Pasword</label> \n" +
"                                        <div class='controls'> \n" +
"                                            <input TYPE='password' id='"+FrmAppUser.fieldNames[FrmAppUser.FRM_CFRM_PASSWORD]+"'  NAME='"+FrmAppUser.fieldNames[FrmAppUser.FRM_CFRM_PASSWORD]+"' class='span4' VALUE='"+entapAppUser.getPassword()+"'> \n" +
"                                        </div> \n" +
"                                    </div>\n" +
"                                    <div class='control-group'> \n" +
"                                        <label class='control-label' FOR='"+FrmAppUser.fieldNames[FrmAppUser.FRM_FULL_NAME]+"' >Nama Lengkap</label> \n" +
"                                        <div class='controls'> \n" +
"                                            <input TYPE='TEXT' id='"+FrmAppUser.fieldNames[FrmAppUser.FRM_FULL_NAME]+"'  NAME='"+FrmAppUser.fieldNames[FrmAppUser.FRM_FULL_NAME]+"' class='span4' VALUE='"+entapAppUser.getFullName()+"'> \n" +
"                                        </div> \n" +
"                                    </div>\n" +
"                                    <div class='control-group'> \n" +
"                                        <label class='control-label' FOR='"+FrmAppUser.fieldNames[FrmAppUser.FRM_EMAIL]+"' >Email</label> \n" +
"                                        <div class='controls'> \n" +
"                                            <input TYPE='TEXT' id='"+FrmAppUser.fieldNames[FrmAppUser.FRM_EMAIL]+"'  NAME='"+FrmAppUser.fieldNames[FrmAppUser.FRM_EMAIL]+"' class='span4' VALUE='"+entapAppUser.getEmail()+"'> \n" +
"                                        </div> \n" +
"                                    </div>\n" +
"                                     <div class='control-group'> \n" +
"                                        <label class='control-label' FOR='"+FrmAppUser.fieldNames[FrmAppUser.FRM_DESCRIPTION]+"' >Keterangan</label> \n" +
"                                        <div class='controls'> \n" +
"                                           <textarea name='"+FrmAppUser.fieldNames[FrmAppUser.FRM_DESCRIPTION]+"' cols=\"48\" rows=\"3\" class=\"formElemen\">"+entapAppUser.getDescription()+"</textarea>" +
"                                        </div> \n" +
"                                    </div>\n" +
"                                    <div class='control-group'> \n" +
"                                        <label class='control-label' FOR='"+FrmAppUser.fieldNames[FrmAppUser.FRM_USER_STATUS]+"' >Status Pemakai</label> \n" +
"                                        <div class='controls'> \n";
                                            ControlCombo cmbox = new ControlCombo();
                                            Vector sts = AppUser.getStatusTxts();
                                            Vector stsVals = AppUser.getStatusVals();
                                        
showModal +=                                cmbox.draw(FrmAppUser.fieldNames[FrmAppUser.FRM_USER_STATUS] ,"formElemen",
                                            null, Integer.toString(entapAppUser.getUserStatus()), stsVals, sts);
showModal +="                           </div> \n" +
"                                    </div>\n" +
"                                    <div class='control-group'> \n" +
"                                        <label class='control-label' FOR='"+FrmAppUser.fieldNames[FrmAppUser.FRM_USER_GROUP_NEW]+"' >Grup Pemakai</label> \n" +
"                                        <div class='controls'> \n";
                                            ControlCombo cmbox1 = new ControlCombo();
                                            Vector sts1 = PstAppUser.listUserGroupNewTypeKey();
                                            Vector stsVals1 = PstAppUser.listUserGroupTypeValue();
showModal +=                                cmbox1.draw(FrmAppUser.fieldNames[FrmAppUser.FRM_USER_GROUP_NEW] ,"formElemen",null, Integer.toString(entapAppUser.getUserGroupNew()), stsVals1, sts1);            
showModal +="                            </div> \n" +
"                                    </div>\n" +
"                                    <div class='control-group'> \n" +
"                                        <label class='control-label' FOR='"+FrmAppUser.fieldNames[FrmAppUser.FRM_USER_GROUP]+"' >Group Assigned</label> \n" +
"                                        <div class='controls'> \n";
showModal +=                                ctrCheckBox(DataOid);
showModal +="                            </div> \n" +
"                                    </div>\n" +
"                                 </div>";
            }
            out.print(showModal);
        }
        //end show modal

    }
    
    public String ctrCheckBox(long userID)
    {
            ControlCheckBox chkBx=new ControlCheckBox();
            chkBx.setCellSpace("0");
            chkBx.setCellStyle("");
            chkBx.setWidth(3);
            chkBx.setTableAlign("left");
            chkBx.setCellWidth("0%");

            try
                    {
                Vector checkValues = new Vector(1,1);
                Vector checkCaptions = new Vector(1,1);
                Vector allGroups = PstAppGroup.list(0, 0, "", "");

                if(allGroups!=null)
                            {
                    int maxV = allGroups.size();
                    for(int i=0; i< maxV; i++)
                                    {
                        AppGroup appGroup = (AppGroup) allGroups.get(i);
                        checkValues.add(Long.toString(appGroup.getOID()));
                        checkCaptions.add(appGroup.getGroupName());
                    }
                }

                Vector checkeds = new Vector(1,1);
                        PstUserGroup pstUg = new PstUserGroup(0);
                Vector groups = SessAppUser.getUserGroup(userID);

                if(groups!=null)
                            {
                    int maxV = groups.size();
                    for(int i=0; i< maxV; i++)
                                    {
                        AppGroup appGroup = (AppGroup) groups.get(i);
                        checkeds.add(Long.toString(appGroup.getOID()));
                    }
                }

                chkBx.setTableWidth("100%");

                String fldName = FrmAppUser.fieldNames[FrmAppUser.FRM_USER_GROUP];
                return chkBx.draw(fldName,checkValues,checkCaptions,checkeds);

            } catch (Exception exc){
                return "No group assigned";
            }

    }
    
    //load User
    public JSONObject listUser(HttpServletRequest request, HttpServletResponse response,String user){
        JSONObject result = new JSONObject();

        String[] cols = {""+PstAppUser.fieldNames[PstAppUser.FLD_USER_ID]+"",
                         ""+PstAppUser.fieldNames[PstAppUser.FLD_FULL_NAME]+"",
                         ""+PstAppUser.fieldNames[PstAppUser.FLD_USER_STATUS]+"",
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
                whereClause +=" ("+PstAppUser.fieldNames[PstAppUser.FLD_LOGIN_ID]+" like '%"+this.searchTerm+"%'";
                whereClause +=" OR "+PstAppUser.fieldNames[PstAppUser.FLD_FULL_NAME]+" like '%"+this.searchTerm+"%'";
                whereClause +=" OR "+PstAppUser.fieldNames[PstAppUser.FLD_USER_STATUS]+" like '%"+this.searchTerm+"%'";
                whereClause += ")";
            }
        }else{
            if (this.searchTerm == null){
                whereClause += "";                  
            }else{
                whereClause +=" AND ("+PstAppUser.fieldNames[PstAppUser.FLD_LOGIN_ID]+" like '%"+this.searchTerm+"%'";
                whereClause +=" OR "+PstAppUser.fieldNames[PstAppUser.FLD_FULL_NAME]+" like '%"+this.searchTerm+"%'";
                whereClause +=" OR "+PstAppUser.fieldNames[PstAppUser.FLD_USER_STATUS]+" like '%"+this.searchTerm+"%'";
                whereClause += ")";

            }
        }

        int total = -1;
        Vector listUser = PstAppUser.listPartObj(0,0, whereClause,"");
        total = listUser.size();
        String colName = cols[col];
        this.amount = amount;
        this.searchTerm = request.getParameter("sSearch");
        this.colName = colName;
        this.dir = dir;
        this.start = start;
        this.colOrder = col;

        try {
            result = getEmployee(total, request,user);
        } catch(Exception ex){
            System.out.println(ex);
        }

       return result;
    }

    public JSONObject getEmployee(int total, HttpServletRequest request,String user){

        int totalAfterFilter = total;
        JSONObject result = new JSONObject();
        JSONArray array = new JSONArray();
        String approot = request.getParameter("approot");
        AppUser entAppUser = new AppUser();
        String order ="";

        String whereClause = "";

                if(user.equals("0")){
            whereClause = "";
            if (this.searchTerm == null){
                whereClause += "";                  
            }else{
                whereClause +=" ("+PstAppUser.fieldNames[PstAppUser.FLD_LOGIN_ID]+" like '%"+this.searchTerm+"%'";
                whereClause +=" OR "+PstAppUser.fieldNames[PstAppUser.FLD_FULL_NAME]+" like '%"+this.searchTerm+"%'";
                whereClause +=" OR "+PstAppUser.fieldNames[PstAppUser.FLD_USER_STATUS]+" like '%"+this.searchTerm+"%'";
                whereClause += ")";
            }
        }else{
            if (this.searchTerm == null){
                whereClause += "";                  
            }else{
                whereClause +=" AND ("+PstAppUser.fieldNames[PstAppUser.FLD_LOGIN_ID]+" like '%"+this.searchTerm+"%'";
                whereClause +=" OR "+PstAppUser.fieldNames[PstAppUser.FLD_FULL_NAME]+" like '%"+this.searchTerm+"%'";
                whereClause +=" OR "+PstAppUser.fieldNames[PstAppUser.FLD_USER_STATUS]+" like '%"+this.searchTerm+"%'";
                whereClause += ")";

            }
        }

        if (this.colOrder>=0){
            order += ""+PstAppUser.TBL_APP_USER+"."+colName+" "+dir+"";
        }

        Vector listUser = PstAppUser.listPartObj(start, amount,whereClause,order);

        for (int i =0 ; i<=listUser.size()-1;i++){
            entAppUser = (AppUser) listUser.get(i);
            JSONArray ja = new JSONArray();

            try{
                ja.put(entAppUser.getLoginId());
                ja.put(entAppUser.getFullName());
                ja.put(AppUser.getStatusTxt(entAppUser.getUserStatus()));
                
                String Button ="<button style=\"margin-left: 0px\" type=\"button\" value='"+entAppUser.getOID()+"' class=\"btn btn-warning pull-left btnTbhUser\" id=\"btnTbhUser\">Edit</button>";
                       //Button += "<button style=\"margin-left: 0px\" type=\"button\" value='"+entAppUser.getOID()+"' class=\"btn btn-danger pull-left btnDelUser\" id=\"btnDelUser\">Delete</button>";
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
    //end load User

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
                //load department
                JSONObject result = new JSONObject();
                String user = request.getParameter("user");
                result = listUser(request, response,user);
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
