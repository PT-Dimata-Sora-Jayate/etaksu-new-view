/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.dimata.wpupload.ajax;

import com.dimata.gui.jsp.ControlCombo;
import com.dimata.harisma.entity.attendance.AttendanceConfigAnantara;
import com.dimata.harisma.entity.attendance.I_Atendance;
import com.dimata.harisma.entity.employee.Employee;
import com.dimata.harisma.entity.employee.PstEmployee;
import com.dimata.harisma.entity.masterdata.Department;
import com.dimata.harisma.entity.masterdata.EmpCategory;
import com.dimata.harisma.entity.masterdata.Marital;
import com.dimata.harisma.entity.masterdata.Position;
import com.dimata.harisma.entity.masterdata.PstDepartment;
import com.dimata.harisma.entity.masterdata.PstEmpCategory;
import com.dimata.harisma.entity.masterdata.PstMarital;
import com.dimata.harisma.entity.masterdata.PstPosition;
import com.dimata.harisma.entity.masterdata.PstReligion;
import com.dimata.harisma.entity.masterdata.Religion;
import com.dimata.harisma.form.employee.CtrlEmployee;
import com.dimata.harisma.form.employee.FrmEmployee;
import com.dimata.harisma.form.masterdata.CtrlDepartment;
import com.dimata.harisma.form.masterdata.CtrlPosition;
import com.dimata.harisma.form.masterdata.FrmDepartment;
import com.dimata.harisma.form.masterdata.FrmPosition;
import com.dimata.qdep.form.FRMQueryString;
import com.dimata.util.Command;
import java.io.IOException;
import java.io.PrintWriter;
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
public class EmployeeAjax  extends HttpServlet {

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
        
        PrintWriter out = response.getWriter();
        //massage staus respon
        JSONObject Obmassage = new JSONObject();
        JSONArray JsStatus = new JSONArray();
        JSONArray JsRespon = new JSONArray();
        
        CtrlPosition ctrlPosition = new CtrlPosition(request);
        CtrlDepartment ctrlDepartment = new CtrlDepartment(request);
        CtrlEmployee ctrlEmployee = new CtrlEmployee(request);
        I_Atendance attdConfig = new AttendanceConfigAnantara();
        
        int iCommand = FRMQueryString.requestCommand(request);//get action
        int modul = FRMQueryString.requestInt(request, "modul");//action modul
        String DataHistory = FRMQueryString.requestString(request, "DataHistory");//action modul
        
        //action save or edit
        if (iCommand == Command.SAVE) {
            long DataOid = FRMQueryString.requestLong(request, "DataOid");
            if (modul == Command.MOD_POSITION) {
                ctrlPosition.action(iCommand, DataOid,attdConfig, DataHistory);
                if (ctrlPosition.getDataOid() !=0 ) {
                    JsRespon.put(ctrlPosition.getMessage());
                    JsStatus.put(Command.INSERT_SUCCES);
                }else{
                    JsRespon.put(ctrlPosition.getMessage());
                    JsStatus.put(0);
                }

                try {
                    Obmassage.put("massage", JsRespon);
                    Obmassage.put("status", JsStatus);
                } catch (JSONException ex) {
                    Logger.getLogger(WilayahAjax.class.getName()).log(Level.SEVERE, null, ex);
                }
                ctrlDepartment.action(iCommand, DataOid, DataHistory);
                if (ctrlDepartment.getDataOid() !=0 ) {
                    JsRespon.put(ctrlDepartment.getMessage());
                    JsStatus.put(Command.INSERT_SUCCES);
                }else{
                    JsRespon.put(ctrlDepartment.getMessage());
                    JsStatus.put(0);
                }

                try {
                    Obmassage.put("massage", JsRespon);
                    Obmassage.put("status", JsStatus);
                } catch (JSONException ex) {
                    Logger.getLogger(WilayahAjax.class.getName()).log(Level.SEVERE, null, ex);
                }
            }else if (modul == Command.MOD_EMPLOYEE) {
                String Dtuser[] = DataHistory.split(",");
                ctrlEmployee.action(iCommand, DataOid, request, Dtuser[0], Long.valueOf(Dtuser[1]));
                if (ctrlEmployee.getDataOid() !=0 ) {
                    JsRespon.put(ctrlEmployee.getMessage());
                    JsStatus.put(Command.INSERT_SUCCES);
                }else{
                    JsRespon.put(ctrlEmployee.getMessage());
                    JsStatus.put(0);
                }

                try {
                    Obmassage.put("massage", JsRespon);
                    Obmassage.put("status", JsStatus);
                } catch (JSONException ex) {
                    Logger.getLogger(EmployeeAjax.class.getName()).log(Level.SEVERE, null, ex);
                }
            }
            out.print(Obmassage);
        }
        
        if (iCommand == Command.DELETE) {
            long DataOid = FRMQueryString.requestLong(request, "DataOid");
            if (modul == Command.MOD_POSITION) {
                ctrlPosition.action(iCommand, DataOid,attdConfig, DataHistory);
                if (ctrlPosition.getDataOid() !=0 ) {
                    JsRespon.put(ctrlPosition.getMessage());
                    JsStatus.put(Command.DELETE_SUCCES);
                }else{
                    JsRespon.put(ctrlPosition.getMessage());
                    JsStatus.put(0);
                }

                try {
                    Obmassage.put("massage", JsRespon);
                    Obmassage.put("status", JsStatus);
                } catch (JSONException ex) {
                    Logger.getLogger(WilayahAjax.class.getName()).log(Level.SEVERE, null, ex);
                }
            }else if (modul == Command.MOD_DEPARTMENT) {
                ctrlDepartment.action(iCommand, DataOid,DataHistory);
                if (ctrlDepartment.getDataOid() !=0 ) {
                    JsRespon.put(ctrlDepartment.getMessage());
                    JsStatus.put(Command.DELETE_SUCCES);
                }else{
                    JsRespon.put(ctrlDepartment.getMessage());
                    JsStatus.put(0);
                }

                try {
                    Obmassage.put("massage", JsRespon);
                    Obmassage.put("status", JsStatus);
                } catch (JSONException ex) {
                    Logger.getLogger(WilayahAjax.class.getName()).log(Level.SEVERE, null, ex);
                }
            }else if (modul == Command.MOD_EMPLOYEE) {
                String Dtuser[] = DataHistory.split(",");
                ctrlEmployee.action(iCommand, DataOid, request, Dtuser[0], Long.valueOf(Dtuser[1]));
                if (ctrlEmployee.getDataOid() !=0 ) {
                    JsRespon.put(ctrlEmployee.getMessage());
                    JsStatus.put(Command.DELETE_SUCCES);
                }else{
                    JsRespon.put(ctrlEmployee.getMessage());
                    JsStatus.put(0);
                }

                try {
                    Obmassage.put("massage", JsRespon);
                    Obmassage.put("status", JsStatus);
                } catch (JSONException ex) {
                    Logger.getLogger(EmployeeAjax.class.getName()).log(Level.SEVERE, null, ex);
                }
            }
            
            out.print(Obmassage);
        }
        
        //show modal
        if (iCommand == Command.SHOW_MODAL) {
            String showModal = "";
            long DataOid = FRMQueryString.requestLong(request, "DataOid");
            
            if(modul == Command.MOD_POSITION){
                //action edit
                String WrPosition = PstPosition.fieldNames[PstPosition.FLD_POSITION_ID]+"="+DataOid;
                Position entPosition = new Position();
                Vector getDataposition = PstPosition.list(0, 0, WrPosition, "");
                if (getDataposition.size()>0) {
                    entPosition = (Position) getDataposition.get(0);
                }
                
                
                showModal = "      <div class='form-horizontal'> \n" +
"                                    <div class='control-group'> \n" +
"                                        <label class='control-label' FOR='"+FrmPosition.fieldNames[FrmPosition.FRM_FIELD_POSITION]+"' >Position</label> \n" +
"                                        <div class='controls'> \n" +
"                                            <input TYPE='hidden' id='"+FrmPosition.fieldNames[FrmPosition.FRM_FIELD_POSITION_ID]+"' NAME='"+FrmPosition.fieldNames[FrmPosition.FRM_FIELD_POSITION_ID]+"' class='span4' VALUE='"+entPosition.getOID()+"'> \n" +
"                                            <input TYPE='TEXT' id='"+FrmPosition.fieldNames[FrmPosition.FRM_FIELD_POSITION]+"'  NAME='"+FrmPosition.fieldNames[FrmPosition.FRM_FIELD_POSITION]+"' class='span4' VALUE='"+entPosition.getPosition()+"'> \n" +
"                                        </div> \n" +
"                                    </div>\n" +
"                                     <div class='control-group'> \n" +
"                                        <label class='control-label' FOR='FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_NPWPD]' >Description</label> \n" +
"                                        <div class='controls'> \n" +
"                                            <textarea name='"+FrmPosition.fieldNames[FrmPosition.FRM_FIELD_DESCRIPTION]+"' class='"+FrmPosition.fieldNames[FrmPosition.FRM_FIELD_DESCRIPTION]+"' rows=\"2\" cols=\"45\">"+entPosition.getDescription()+"</textarea>\n" +
"                                        </div> \n" +
"                                    </div>\n" +
"                                 </div>";
            }else if (modul == Command.MOD_DEPARTMENT) {
                 //action edit
                String WrDepart = PstDepartment.fieldNames[PstDepartment.FLD_DEPARTMENT_ID]+"="+DataOid;
                Department entDepartment = new Department();
                Vector getDataDepart = PstDepartment.listCstm(0, 0, WrDepart, "");
                if (getDataDepart.size()>0) {
                    entDepartment = (Department) getDataDepart.get(0);
                }
                showModal = "     <div class='form-horizontal'> \n" +
"                                    <div class='control-group'> \n" +
"                                        <label class='control-label' FOR='"+FrmDepartment.fieldNames[FrmDepartment.FRM_FIELD_DEPARTMENT]+"' >Department</label> \n" +
"                                        <div class='controls'> \n" +
"                                            <input TYPE='hidden' id='"+FrmDepartment.fieldNames[FrmDepartment.FRM_FIELD_DEPARTMENT_ID]+"' NAME='"+FrmDepartment.fieldNames[FrmDepartment.FRM_FIELD_DEPARTMENT_ID]+"' class='span4' VALUE='"+entDepartment.getOID()+"'> \n" +
"                                            <input TYPE='TEXT' id='"+FrmDepartment.fieldNames[FrmDepartment.FRM_FIELD_DEPARTMENT]+"'  NAME='"+FrmDepartment.fieldNames[FrmDepartment.FRM_FIELD_DEPARTMENT]+"' class='span4' VALUE='"+entDepartment.getDepartment()+"'> \n" +
"                                        </div> \n" +
"                                    </div>\n" +
"                                     <div class='control-group'> \n" +
"                                        <label class='control-label' FOR='"+FrmDepartment.fieldNames[FrmDepartment.FRM_FIELD_DESCRIPTION]+"' >Description</label> \n" +
"                                        <div class='controls'> \n" +
"                                            <textarea name='"+FrmDepartment.fieldNames[FrmDepartment.FRM_FIELD_DESCRIPTION]+"' class='"+FrmDepartment.fieldNames[FrmDepartment.FRM_FIELD_DESCRIPTION]+"' rows=\"2\" cols=\"45\">"+entDepartment.getDescription()+"</textarea>\n" +
"                                        </div> \n" +
"                                    </div>\n" +
"                                 </div>";
            }else if (modul == Command.MOD_EMPLOYEE) {
                FrmEmployee frmEmployee = ctrlEmployee.getForm();
                Employee entEmployee = new Employee();
                Department entDepartment = new Department();
                Position entPosition = new Position();
                Marital entMarital = new Marital();
                EmpCategory entEmpcategory = new EmpCategory();
                
                //edit ection
                String WrEmployee = PstEmployee.fieldNames[PstEmployee.FLD_EMPLOYEE_ID]+"="+DataOid;
                Vector getDataEmploye = PstEmployee.listJoin(0, 0, WrEmployee, "");
                if(getDataEmploye.size()>0){
                    Vector temp = (Vector)getDataEmploye.get(0);
                    entEmployee = (Employee) temp.get(0);
                    entDepartment = (Department) temp.get(1);
                    entPosition = (Position) temp.get(2);
                    entEmpcategory = (EmpCategory) temp.get(3);
                }
                
                //get date now
                Date current = new Date();
                SimpleDateFormat frmt = new SimpleDateFormat("yyyy-MM-dd");
                String date = frmt.format(current);
                
                //gender
                String genderId = "";
                for(int i=0;i<PstEmployee.sexValue.length;i++){
                String str = "";
                if(entEmployee.getSex()==PstEmployee.sexValue[i]){str = "checked";}
                genderId += "<input type='radio' name='"+FrmEmployee.fieldNames[FrmEmployee.FRM_FIELD_SEX]+"' value='"+PstEmployee.sexValue[i]+"' "+str+">&nbsp;&nbsp;"+PstEmployee.sexKey[i]+"&nbsp;&nbsp;";
                }
                
                //religion
                String ReligionIn= "";
                Vector relKey = new Vector(1,1);

                Vector relValue = new Vector(1,1);
                Vector listReligion = PstReligion.listAll();
                for(int i=0; i<listReligion.size();i++){
                Religion religion = (Religion)listReligion.get(i);
                    relKey.add(religion.getReligion());
                    relValue.add(""+religion.getOID());
                }
                ReligionIn = ""+(ControlCombo.draw(FrmEmployee.fieldNames[FrmEmployee.FRM_FIELD_RELIGION_ID],"formElemen",null,""+entEmployee.getReligionId(),relValue,relKey));
                
                //material
                String MaterialIn = "";
                Vector marKey = new Vector(1,1);
                Vector marValue = new Vector(1,1);
                Vector listMarital = PstMarital.listAll();
                for(int i=0; i<listMarital.size();i++){
                Marital marital = (Marital)listMarital.get(i);
                        marKey.add(marital.getMaritalStatus()+ " - "+marital.getNumOfChildren());
                        marValue.add(""+marital.getOID());
                 }													

                MaterialIn = (ControlCombo.draw(FrmEmployee.fieldNames[FrmEmployee.FRM_FIELD_MARITAL_ID],"formElemen",null,""+entEmployee.getMaritalId(),marValue,marKey));
              
                //department
                String department = "";
                Vector dept_value = new Vector(1,1);
                Vector dept_key = new Vector(1,1);      
                Vector listDept = PstDepartment.listAllCstm();       
                for (int i = 0; i < listDept.size(); i++) {
                        Department dept = (Department) listDept.get(i);
                        dept_key.add(dept.getDepartment());
                        dept_value.add(String.valueOf(dept.getOID()));
                }
                department = ControlCombo.draw(FrmEmployee.fieldNames[FrmEmployee.FRM_FIELD_DEPARTMENT_ID],"formElemen",null, ""+entEmployee.getDepartmentId(), dept_value, dept_key);
                
                //employee category
                String emplCatIn = "";
                Vector ctg_value = new Vector(1,1);
                Vector ctg_key = new Vector(1,1);    
                Vector listCtg = PstEmpCategory.listAll();     
                for (int i = 0; i < listCtg.size(); i++) {
                        EmpCategory ctg = (EmpCategory) listCtg.get(i);
                        ctg_key.add(ctg.getEmpCategory());
                        ctg_value.add(String.valueOf(ctg.getOID()));
                }
               emplCatIn = ControlCombo.draw(FrmEmployee.fieldNames[FrmEmployee.FRM_FIELD_EMP_CATEGORY_ID],"formElemen", null, ""+entEmployee.getEmpCategoryId(), ctg_value, ctg_key); 

               //position
               String positionIn = "";
               Vector pos_value = new Vector(1,1);
                Vector pos_key = new Vector(1,1);     
                Vector listPos = PstPosition.listAll();    
                for (int i = 0; i < listPos.size(); i++) {
                        Position pos = (Position) listPos.get(i);
                        pos_key.add(pos.getPosition());
                        pos_value.add(String.valueOf(pos.getOID()));
                }
                positionIn = ControlCombo.draw(FrmEmployee.fieldNames[FrmEmployee.FRM_FIELD_POSITION_ID],"formElemen",null, ""+entEmployee.getPositionId(), pos_value, pos_key);
                
                //Resigned
                String resignedIn = "";
                for(int i=0;i<PstEmployee.resignValue.length;i++){
                    String strRes = "";
                    if(entEmployee.getResigned()==PstEmployee.resignValue[i]){
                        strRes = "checked";
                    }
                resignedIn += "<input type='radio' name='"+frmEmployee.fieldNames[FrmEmployee.FRM_FIELD_RESIGNED]+"' value='"+PstEmployee.resignValue[i]+" '"+strRes+">&nbsp;"+PstEmployee.resignKey[i]+"&nbsp;&nbsp;";
                }
                
                showModal = "<div class=\"span7\">*) entry required</div>\n" +
"                                <div>\n" +
"                                    <div class=\"span6\">\n" +
"                                        <div class='form-horizontal'> \n" +
"                                           <div class='control-group'> \n" +
"                                               <label class='control-label' FOR='"+FrmEmployee.fieldNames[FrmEmployee.FRM_FIELD_EMPLOYEE_NUM]+"' >Payroll Number *</label> \n" +
"                                               <div class='controls'> \n" +
"                                                   <input TYPE='hidden' id='"+FrmEmployee.fieldNames[FrmEmployee.FRM_FIELD_EMPLOYEE_ID]+"' NAME='"+FrmEmployee.fieldNames[FrmEmployee.FRM_FIELD_EMPLOYEE_ID]+"' class='span4' VALUE='"+entEmployee.getOID()+"'> \n" +
"                                                   <input TYPE='TEXT' id='"+FrmEmployee.fieldNames[FrmEmployee.FRM_FIELD_EMPLOYEE_NUM]+"'  NAME='"+FrmEmployee.fieldNames[FrmEmployee.FRM_FIELD_EMPLOYEE_NUM]+"' class='span4' VALUE='"+entEmployee.getEmployeeNum()+"'>\n" +
"                                               </div> \n" +
"                                           </div>\n" +
"                                            <div class='control-group'> \n" +
"                                               <label class='control-label' FOR='"+FrmEmployee.fieldNames[FrmEmployee.FRM_FIELD_FULL_NAME]+"' >Full Name *</label> \n" +
"                                               <div class='controls'> \n" +
"                                                   <input TYPE='TEXT' id='"+FrmEmployee.fieldNames[FrmEmployee.FRM_FIELD_FULL_NAME]+"'  NAME='"+FrmEmployee.fieldNames[FrmEmployee.FRM_FIELD_FULL_NAME]+"' class='span4' VALUE='"+entEmployee.getFullName()+"'>\n" +
"                                               </div> \n" +
"                                           </div>\n" +
"                                            <div class='control-group'> \n" +
"                                               <label class='control-label' FOR='"+FrmEmployee.fieldNames[FrmEmployee.FRM_FIELD_ADDRESS]+"' >Address *</label> \n" +
"                                               <div class='controls'> \n" +
"                                                   <input TYPE='TEXT' id='"+FrmEmployee.fieldNames[FrmEmployee.FRM_FIELD_ADDRESS]+"'  NAME='"+FrmEmployee.fieldNames[FrmEmployee.FRM_FIELD_ADDRESS]+"' class='span4' VALUE='"+entEmployee.getAddress()+"'>\n" +
"                                               </div> \n" +
"                                           </div>\n" +
"                                            <div class='control-group'> \n" +
"                                               <label class='control-label' FOR='"+FrmEmployee.fieldNames[FrmEmployee.FRM_FIELD_POSTAL_CODE]+"' >Postal Code</label> \n" +
"                                               <div class='controls'> \n" +
"                                                   <input TYPE='TEXT' id='"+FrmEmployee.fieldNames[FrmEmployee.FRM_FIELD_POSTAL_CODE]+"'  NAME='"+FrmEmployee.fieldNames[FrmEmployee.FRM_FIELD_POSTAL_CODE]+"' class='span4' VALUE='"+entEmployee.getPostalCode()+"'> \n" +
"                                               </div> \n" +
"                                           </div>\n" +
"                                            <div class='control-group'> \n" +
"                                               <label class='control-label' FOR='"+FrmEmployee.fieldNames[FrmEmployee.FRM_FIELD_PHONE]+"' >Phone</label> \n" +
"                                               <div class='controls'> \n" +
"                                                   <input TYPE='TEXT' id='"+FrmEmployee.fieldNames[FrmEmployee.FRM_FIELD_PHONE]+"'  NAME='"+FrmEmployee.fieldNames[FrmEmployee.FRM_FIELD_PHONE]+"' class='span4' VALUE='"+entEmployee.getPhone()+"'> \n" +
"                                               </div> \n" +
"                                           </div>\n" +
"                                            <div class='control-group'> \n" +
"                                               <label class='control-label' FOR='"+FrmEmployee.fieldNames[FrmEmployee.FRM_FIELD_HANDPHONE]+"' >Handphone</label> \n" +
"                                               <div class='controls'> \n" +
"                                                   <input TYPE='TEXT' id='"+FrmEmployee.fieldNames[FrmEmployee.FRM_FIELD_HANDPHONE]+"'  NAME='"+FrmEmployee.fieldNames[FrmEmployee.FRM_FIELD_HANDPHONE]+"' class='span4' VALUE='"+entEmployee.getHandphone()+"'> \n" +
"                                               </div> \n" +
"                                           </div>\n" +
"                                            <div class='control-group'> \n" +
"                                               <label class='control-label' FOR='"+FrmEmployee.fieldNames[FrmEmployee.FRM_FIELD_SEX]+"' >Gender *</label> \n" +
"                                               <div class='controls'> \n" +
                                                    genderId+""+frmEmployee.getErrorMsg(FrmEmployee.FRM_FIELD_SEX)+
"                                               </div> \n" +
"                                           </div>\n" +
"                                            <div class='control-group'> \n" +
"                                               <label class='control-label' FOR='"+FrmEmployee.fieldNames[FrmEmployee.FRM_FIELD_BIRTH_PLACE]+"' >Place of Birth *</label> \n" +
"                                               <div class='controls'> \n" +
"                                                   <input TYPE='TEXT' id='"+FrmEmployee.fieldNames[FrmEmployee.FRM_FIELD_BIRTH_PLACE]+"'  NAME='"+FrmEmployee.fieldNames[FrmEmployee.FRM_FIELD_BIRTH_PLACE]+"' class='span4' VALUE='"+entEmployee.getBirthPlace()+"'> \n" +
"                                               </div> \n" +
"                                           </div>\n" +
"                                       </div>  \n" +
"                                    </div>   \n" +
"                                    <div class=\"span6\">\n" +
"                                        <div class='form-horizontal'> \n" +
"                                            <div class='control-group'> \n" +
"                                               <label class='control-label' FOR='"+FrmEmployee.fieldNames[FrmEmployee.FRM_FIELD_BIRTH_DATE]+"' >Date of Birth *</label> \n" +
"                                               <div class='controls'> \n" +
"                                                   <input TYPE='date' id='"+FrmEmployee.fieldNames[FrmEmployee.FRM_FIELD_BIRTH_DATE]+"'  NAME='"+FrmEmployee.fieldNames[FrmEmployee.FRM_FIELD_BIRTH_DATE]+"' class='span4' VALUE='"+entEmployee.getBirthDate()+"'> \n" +
"                                               </div> \n" +
"                                           </div>\n" +
"                                            <div class='control-group'> \n" +
"                                               <label class='control-label' FOR='"+FrmEmployee.fieldNames[FrmEmployee.FRM_FIELD_RELIGION_ID]+"' >Religion *</label> \n" +
"                                               <div class='controls'> \n" +ReligionIn+""+frmEmployee.getErrorMsg(FrmEmployee.FRM_FIELD_SEX)+
"                                               </div> \n" +
"                                           </div>\n" +
"                                            <div class='control-group'> \n" +
"                                               <label class='control-label' FOR='"+FrmEmployee.fieldNames[FrmEmployee.FRM_FIELD_MARITAL_ID]+"' >Marital Status *</label> \n" +
"                                               <div class='controls'> \n" +MaterialIn+""+frmEmployee.getErrorMsg(FrmEmployee.FRM_FIELD_MARITAL_ID)+
"                                               </div> \n" +
"                                           </div>\n" +
"                                             <div class='control-group'> \n" +
"                                                 <label class='control-label' FOR='"+FrmEmployee.fieldNames[FrmEmployee.FRM_FIELD_BLOOD_TYPE]+"' >Blood Type</label> \n" +
"                                               <div class='controls'> \n" 
                                                    +ControlCombo.draw(FrmEmployee.fieldNames[FrmEmployee.FRM_FIELD_BLOOD_TYPE],"formElemen",null,""+entEmployee.getBloodType(),PstEmployee.getBlood(),PstEmployee.getBlood())+
"                                               </div> \n" +
"                                           </div>\n" +
"                                            <div class='control-group'> \n" +
"                                                 <label class='control-label' FOR='"+FrmEmployee.fieldNames[FrmEmployee.FRM_FIELD_DEPARTMENT_ID]+"' >Department *</label> \n" +
"                                               <div class='controls'> \n" 
                                                    +department+""+frmEmployee.getErrorMsg(FrmEmployee.FRM_FIELD_DEPARTMENT_ID)+
"                                               </div> \n" +
"                                           </div>\n" +
"                                            <div class='control-group'> \n" +
"                                                 <label class='control-label' FOR='"+FrmEmployee.fieldNames[FrmEmployee.FRM_FIELD_EMP_CATEGORY_ID]+"' >Employee Category *</label> \n" +
"                                               <div class='controls'> \n" +emplCatIn+""+frmEmployee.getErrorMsg(FrmEmployee.FRM_FIELD_EMP_CATEGORY_ID)+
"                                               </div> \n" +
"                                           </div>\n" +
"                                            <div class='control-group'> \n" +
"                                                 <label class='control-label' FOR='"+FrmEmployee.fieldNames[FrmEmployee.FRM_FIELD_POSITION_ID]+"' >Position *</label> \n" +
"                                               <div class='controls'> \n" +positionIn +""+frmEmployee.getErrorMsg(FrmEmployee.FRM_FIELD_POSITION_ID)+
"                                               </div> \n" +
"                                           </div>\n" +
"                                            <div class='control-group'> \n" +
"                                                 <label class='control-label' FOR='"+FrmEmployee.fieldNames[FrmEmployee.FRM_FIELD_COMMENCING_DATE]+"' >Commencing Date *</label> \n" +
"                                               <div class='controls'> \n" +
"                                                   <input TYPE='date' id='"+FrmEmployee.fieldNames[FrmEmployee.FRM_FIELD_COMMENCING_DATE]+"'  NAME='"+FrmEmployee.fieldNames[FrmEmployee.FRM_FIELD_COMMENCING_DATE]+"' class='span4' VALUE='"+entEmployee.getCommencingDate()+"'> \n" +
"                                               </div> \n" +
"                                           </div>\n" +
"                                            <br>\n" +
"                                            <div class='control-group'> \n" +
"                                                 <label class='control-label' FOR='"+FrmEmployee.fieldNames[FrmEmployee.FRM_FIELD_RESIGNED]+"' >Resigned</label> \n" +
"                                               <div class='controls'> \n" +resignedIn+
"                                               </div> \n" +
"                                           </div>\n" +
"                                            <div class='control-group'> \n" +
"                                                 <label class='control-label' FOR='"+FrmEmployee.fieldNames[FrmEmployee.FRM_FIELD_RESIGNED_DATE]+"' >Resigned Date</label> \n" +
"                                               <div class='controls'> \n" +
"                                                   <input TYPE='date' id='"+FrmEmployee.fieldNames[FrmEmployee.FRM_FIELD_RESIGNED_DATE]+"'  NAME='"+FrmEmployee.fieldNames[FrmEmployee.FRM_FIELD_RESIGNED_DATE]+"' class='span4' VALUE='"+entEmployee.getResignedDate()+"'> \n" +
"                                               </div> \n" +
"                                           </div>\n" +
"                                         </div> \n" +
"                                    </div>\n" +
"                                </div>";
            }
            out.print(showModal);
        }
        //end show modal
        
    }
    
    //load department
    public JSONObject listDepartment(HttpServletRequest request, HttpServletResponse response,String user){
        JSONObject result = new JSONObject();

        String[] cols = {""+PstDepartment.fieldNames[PstDepartment.FLD_DEPARTMENT]+"", 
                         ""+PstDepartment.fieldNames[PstDepartment.FLD_DESCRIPTION]+"", 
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
                whereClause +=" ("+PstDepartment.fieldNames[PstDepartment.FLD_DEPARTMENT]+" like '%"+this.searchTerm+"%'";
                whereClause +=" OR "+PstDepartment.fieldNames[PstDepartment.FLD_DESCRIPTION]+" like '%"+this.searchTerm+"%'";
                whereClause += ")";
            }
        }else{
            if (this.searchTerm == null){
                whereClause += "";                  
            }else{
                whereClause +=" AND ("+PstDepartment.fieldNames[PstDepartment.FLD_DEPARTMENT]+" like '%"+this.searchTerm+"%'";
                whereClause +=" OR "+PstDepartment.fieldNames[PstDepartment.FLD_DESCRIPTION]+" like '%"+this.searchTerm+"%'";
                whereClause += ")";

            }
        }

        int total = -1;
        Vector listDepartment = PstDepartment.listCstm(0,0, whereClause,"");
        total = listDepartment.size();
        String colName = cols[col];
        this.amount = amount;
        this.searchTerm = request.getParameter("sSearch");
        this.colName = colName;
        this.dir = dir;
        this.start = start;
        this.colOrder = col;

        try {
            result = getDataDepartment(total, request,user);
        } catch(Exception ex){
            System.out.println(ex);
        }

       return result;
    }

    public JSONObject getDataDepartment(int total, HttpServletRequest request,String user) throws JSONException{

        int totalAfterFilter = total;
        JSONObject result = new JSONObject();
        JSONArray array = new JSONArray();
        String approot = request.getParameter("approot");
        Department entDepartment = new Department();
        String order ="";

        String whereClause = "";

        if(user.equals("0")){
            whereClause = "";
            if (this.searchTerm == null){
                whereClause += "";                  
            }else{
                whereClause +=" ("+PstDepartment.fieldNames[PstDepartment.FLD_DEPARTMENT]+" like '%"+this.searchTerm+"%'";
                whereClause +=" OR "+PstDepartment.fieldNames[PstDepartment.FLD_DESCRIPTION]+" like '%"+this.searchTerm+"%'";
                whereClause += ")";
            }
        }else{
            if (this.searchTerm == null){
                whereClause += "";                  
            }else{
                whereClause +=" AND ("+PstDepartment.fieldNames[PstDepartment.FLD_DEPARTMENT]+" like '%"+this.searchTerm+"%'";
                whereClause +=" OR "+PstDepartment.fieldNames[PstDepartment.FLD_DESCRIPTION]+" like '%"+this.searchTerm+"%'";
                whereClause += ")";

            }
        }



        if (this.colOrder>=0){
            order += ""+PstDepartment.TBL_HR_DEPARTMENT+"."+colName+" "+dir+"";
        }

        Vector listDepartment = PstDepartment.listCstm(start, amount,whereClause,order);

        for (int i =0 ; i<=listDepartment.size()-1;i++){
            entDepartment = (Department) listDepartment.get(i);
            JSONArray ja = new JSONArray();

            try{
                ja.put(entDepartment.getDepartment());
                ja.put(entDepartment.getDescription());
                
                String Button ="<button style=\"margin-left: 0px\" type=\"button\" value='"+entDepartment.getOID()+"' class=\"btn btn-warning pull-left btnTbhDepartment\" id=\"btnTbhDepartment\">Edit</button>"
                        + "<button style=\"margin-left: 0px\" type=\"button\" value='"+entDepartment.getOID()+"' class=\"btn btn-danger pull-left btnDelDepart\" id=\"btnDelDepart\">Delete</button>";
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
    //end load department
    
    //load position
    public JSONObject listPosition(HttpServletRequest request, HttpServletResponse response,String user){
        JSONObject result = new JSONObject();

        String[] cols = {""+PstPosition.fieldNames[PstPosition.FLD_POSITION]+"", 
                         ""+PstPosition.fieldNames[PstPosition.FLD_DESCRIPTION]+"", 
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
                whereClause +=" ("+PstPosition.fieldNames[PstPosition.FLD_POSITION]+" like '%"+this.searchTerm+"%'";
                whereClause +=" OR "+PstPosition.fieldNames[PstPosition.FLD_DESCRIPTION]+" like '%"+this.searchTerm+"%'";
                whereClause += ")";
            }
        }else{
            if (this.searchTerm == null){
                whereClause += "";                  
            }else{
                whereClause +=" AND ("+PstPosition.fieldNames[PstPosition.FLD_POSITION]+" like '%"+this.searchTerm+"%'";
                whereClause +=" OR "+PstPosition.fieldNames[PstPosition.FLD_DESCRIPTION]+" like '%"+this.searchTerm+"%'";
                whereClause += ")";

            }
        }

        int total = -1;
        Vector listPosition = PstPosition.list(0,0, whereClause,"");
        total = listPosition.size();
        String colName = cols[col];
        this.amount = amount;
        this.searchTerm = request.getParameter("sSearch");
        this.colName = colName;
        this.dir = dir;
        this.start = start;
        this.colOrder = col;

        try {
            result = getDataPosition(total, request,user);
        } catch(Exception ex){
            System.out.println(ex);
        }

       return result;
    }

    public JSONObject getDataPosition(int total, HttpServletRequest request,String user) throws JSONException{

        int totalAfterFilter = total;
        JSONObject result = new JSONObject();
        JSONArray array = new JSONArray();
        String approot = request.getParameter("approot");
        Position entPosition = new Position();
        String order ="";

        String whereClause = "";

        if(user.equals("0")){
            whereClause = "";
            if (this.searchTerm == null){
                whereClause += "";                  
            }else{
                whereClause +=" ("+PstPosition.fieldNames[PstPosition.FLD_POSITION]+" like '%"+this.searchTerm+"%'";
                whereClause +=" OR "+PstPosition.fieldNames[PstPosition.FLD_DESCRIPTION]+" like '%"+this.searchTerm+"%'";
                whereClause += ")";
            }
        }else{
            if (this.searchTerm == null){
                whereClause += "";                  
            }else{
                whereClause +=" AND ("+PstPosition.fieldNames[PstPosition.FLD_POSITION]+" like '%"+this.searchTerm+"%'";
                whereClause +=" OR "+PstPosition.fieldNames[PstPosition.FLD_DESCRIPTION]+" like '%"+this.searchTerm+"%'";
                whereClause += ")";

            }
        }

        if (this.colOrder>=0){
            order += ""+PstPosition.TBL_HR_POSITION+"."+colName+" "+dir+"";
        }

        Vector listPosition = PstPosition.list(start, amount,whereClause,order);

        for (int i =0 ; i<=listPosition.size()-1;i++){
            entPosition = (Position) listPosition.get(i);
            JSONArray ja = new JSONArray();

            try{
                ja.put(entPosition.getPosition());
                ja.put(entPosition.getDescription());
                
                String Button ="<button style=\"margin-left: 0px\" type=\"button\" value='"+entPosition.getOID()+"' class=\"btn btn-warning pull-left btnTbhPosition\" id=\"btnTbhPosition\">Edit</button>"
                        + "<button style=\"margin-left: 0px\" type=\"button\" value='"+entPosition.getOID()+"' class=\"btn btn-danger pull-left btnDelPos\" id=\"btnDelPos\">Delete</button>";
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
    //end load position
    
    //load position
    public JSONObject listEmployee(HttpServletRequest request, HttpServletResponse response,String user){
        JSONObject result = new JSONObject();

        String[] cols = {""+PstEmployee.fieldNames[PstEmployee.FLD_EMPLOYEE_NUM]+"", 
                         ""+PstEmployee.fieldNames[PstEmployee.FLD_FULL_NAME]+"", 
                         ""+PstEmployee.fieldNames[PstEmployee.FLD_ADDRESS]+"", 
                         ""+PstEmployee.fieldNames[PstEmployee.FLD_SEX]+"", 
                         ""+PstEmployee.fieldNames[PstEmployee.FLD_DEPARTMENT_ID]+"", 
                         ""+PstEmployee.fieldNames[PstEmployee.FLD_POSITION_ID]+"", 
                         ""+PstEmployee.fieldNames[PstEmployee.FLD_EMP_CATEGORY_ID]+"", 
                         ""+PstEmployee.fieldNames[PstEmployee.FLD_RESIGNED]+"", 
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
                whereClause +=" (EMP."+PstEmployee.fieldNames[PstEmployee.FLD_EMPLOYEE_NUM]+" like '%"+this.searchTerm+"%'";
                whereClause +=" OR "+PstEmployee.fieldNames[PstEmployee.FLD_FULL_NAME]+" like '%"+this.searchTerm+"%'";
                whereClause +=" OR EMP."+PstEmployee.fieldNames[PstEmployee.FLD_ADDRESS]+" like '%"+this.searchTerm+"%'";
                whereClause +=" OR "+PstEmployee.fieldNames[PstEmployee.FLD_SEX]+" like '%"+this.searchTerm+"%'";
                whereClause +=" OR DEP."+PstEmployee.fieldNames[PstEmployee.FLD_DEPARTMENT_ID]+" like '%"+this.searchTerm+"%'";
                whereClause +=" OR POS."+PstEmployee.fieldNames[PstEmployee.FLD_POSITION_ID]+" like '%"+this.searchTerm+"%'";
                whereClause +=" OR CAT."+PstEmployee.fieldNames[PstEmployee.FLD_EMP_CATEGORY_ID]+" like '%"+this.searchTerm+"%'";
                whereClause +=" OR "+PstEmployee.fieldNames[PstEmployee.FLD_RESIGNED]+" like '%"+this.searchTerm+"%'";
                whereClause += ")";
            }
        }else{
            if (this.searchTerm == null){
                whereClause += "";                  
            }else{
                whereClause +=" AND (EMP."+PstEmployee.fieldNames[PstEmployee.FLD_EMPLOYEE_NUM]+" like '%"+this.searchTerm+"%'";
                whereClause +=" OR "+PstEmployee.fieldNames[PstEmployee.FLD_FULL_NAME]+" like '%"+this.searchTerm+"%'";
                whereClause +=" OR EMP."+PstEmployee.fieldNames[PstEmployee.FLD_ADDRESS]+" like '%"+this.searchTerm+"%'";
                whereClause +=" OR "+PstEmployee.fieldNames[PstEmployee.FLD_SEX]+" like '%"+this.searchTerm+"%'";
                whereClause +=" OR DEP."+PstEmployee.fieldNames[PstEmployee.FLD_DEPARTMENT_ID]+" like '%"+this.searchTerm+"%'";
                whereClause +=" OR POS."+PstEmployee.fieldNames[PstEmployee.FLD_POSITION_ID]+" like '%"+this.searchTerm+"%'";
                whereClause +=" OR CAT."+PstEmployee.fieldNames[PstEmployee.FLD_EMP_CATEGORY_ID]+" like '%"+this.searchTerm+"%'";
                whereClause +=" OR "+PstEmployee.fieldNames[PstEmployee.FLD_RESIGNED]+" like '%"+this.searchTerm+"%'";
                whereClause += ")";

            }
        }

        int total = -1;
        Vector listEmployee = PstEmployee.listJoin(0,0, whereClause,"");
        total = listEmployee.size();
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

    public JSONObject getEmployee(int total, HttpServletRequest request,String user) throws JSONException{

        int totalAfterFilter = total;
        JSONObject result = new JSONObject();
        JSONArray array = new JSONArray();
        String approot = request.getParameter("approot");
        Employee entEmployee = new Employee();
        Department department = new Department();
        Position position = new Position();
        Marital marital = new Marital();
        EmpCategory empcategory = new EmpCategory();
        String order ="";

        String whereClause = "";

                if(user.equals("0")){
            whereClause = "";
            if (this.searchTerm == null){
                whereClause += "";                  
            }else{
                whereClause +=" (EMP."+PstEmployee.fieldNames[PstEmployee.FLD_EMPLOYEE_NUM]+" like '%"+this.searchTerm+"%'";
                whereClause +=" OR "+PstEmployee.fieldNames[PstEmployee.FLD_FULL_NAME]+" like '%"+this.searchTerm+"%'";
                whereClause +=" OR EMP."+PstEmployee.fieldNames[PstEmployee.FLD_ADDRESS]+" like '%"+this.searchTerm+"%'";
                whereClause +=" OR "+PstEmployee.fieldNames[PstEmployee.FLD_SEX]+" like '%"+this.searchTerm+"%'";
                whereClause +=" OR DEP."+PstEmployee.fieldNames[PstEmployee.FLD_DEPARTMENT_ID]+" like '%"+this.searchTerm+"%'";
                whereClause +=" OR POS."+PstEmployee.fieldNames[PstEmployee.FLD_POSITION_ID]+" like '%"+this.searchTerm+"%'";
                whereClause +=" OR CAT."+PstEmployee.fieldNames[PstEmployee.FLD_EMP_CATEGORY_ID]+" like '%"+this.searchTerm+"%'";
                whereClause +=" OR "+PstEmployee.fieldNames[PstEmployee.FLD_RESIGNED]+" like '%"+this.searchTerm+"%'";
                whereClause += ")";
            }
        }else{
            if (this.searchTerm == null){
                whereClause += "";                  
            }else{
                whereClause +=" AND (EMP."+PstEmployee.fieldNames[PstEmployee.FLD_EMPLOYEE_NUM]+" like '%"+this.searchTerm+"%'";
                whereClause +=" OR "+PstEmployee.fieldNames[PstEmployee.FLD_FULL_NAME]+" like '%"+this.searchTerm+"%'";
                whereClause +=" OR EMP."+PstEmployee.fieldNames[PstEmployee.FLD_ADDRESS]+" like '%"+this.searchTerm+"%'";
                whereClause +=" OR "+PstEmployee.fieldNames[PstEmployee.FLD_SEX]+" like '%"+this.searchTerm+"%'";
                whereClause +=" OR DEP."+PstEmployee.fieldNames[PstEmployee.FLD_DEPARTMENT_ID]+" like '%"+this.searchTerm+"%'";
                whereClause +=" OR POS."+PstEmployee.fieldNames[PstEmployee.FLD_POSITION_ID]+" like '%"+this.searchTerm+"%'";
                whereClause +=" OR CAT."+PstEmployee.fieldNames[PstEmployee.FLD_EMP_CATEGORY_ID]+" like '%"+this.searchTerm+"%'";
                whereClause +=" OR "+PstEmployee.fieldNames[PstEmployee.FLD_RESIGNED]+" like '%"+this.searchTerm+"%'";
                whereClause += ")";

            }
        }

        if (this.colOrder>=0){
            order += "EMP."+colName+" "+dir+"";
        }

        Vector listEmployee = PstEmployee.listJoin(start, amount,whereClause,order);

        for (int i =0 ; i<=listEmployee.size()-1;i++){
            Vector temp = (Vector)listEmployee.get(i);
            entEmployee = (Employee) temp.get(0);
            department = (Department) temp.get(1);
            position = (Position) temp.get(2);
            empcategory = (EmpCategory) temp.get(3);
            JSONArray ja = new JSONArray();

            try{
                ja.put(entEmployee.getEmployeeNum());
                ja.put(entEmployee.getFullName());
                ja.put(entEmployee.getAddress());
                ja.put(PstEmployee.sexKey[entEmployee.getSex()]);
                ja.put(department.getDepartment());//entEmployee.getDepartmentId());
                ja.put(position.getPosition());//entEmployee.getPositionId());
                ja.put(empcategory.getEmpCategory());//entEmployee.getEmpCategoryId());
                
                String sts = "Available";
                if(entEmployee.getResigned()==1){
                        sts = "<i><b>Resigned<b></i>";
                }
                
                ja.put(sts);
                String Button ="<button style=\"margin-left: 0px\" type=\"button\" value='"+entEmployee.getOID()+"' class=\"btn btn-warning pull-left btnTbhEmployee\" id=\"btnTbhEmployee\">Edit</button>"
                        + "<button style=\"margin-left: 0px\" type=\"button\" value='"+entEmployee.getOID()+"' class=\"btn btn-danger pull-left btnDelEmpl\" id=\"btnDelEmpl\">Delete</button>";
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
    //end load position
    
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
                result = listPosition(request, response,user);
                response.setContentType("application/json");
                response.setHeader("Cache-Control", "no-store");
                PrintWriter out = response.getWriter();
                out.print(result);
            }else if (table == 2){
                //load department
                JSONObject result = new JSONObject();
                String user = request.getParameter("user");
                result = listDepartment(request, response,user);
                response.setContentType("application/json");
                response.setHeader("Cache-Control", "no-store");
                PrintWriter out = response.getWriter();
                out.print(result);
            }else if (table == 3){
                //load department
                JSONObject result = new JSONObject();
                String user = request.getParameter("user");
                result = listEmployee(request, response,user);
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
