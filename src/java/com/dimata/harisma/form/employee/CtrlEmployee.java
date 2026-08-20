/* 
 * Ctrl Name  		:  CtrlEmployee.java 
 * Created on 	:  [date] [time] AM/PM 
 * 
 * @author  		: karya 
 * @version  		: 01 
 */
/**
 * *****************************************************************
 * Class Description : [project description ... ] Imput Parameters : [input
 * parameter ...] Output : [output ...] 
 *******************************************************************
 */
package com.dimata.harisma.form.employee;
/* java package */

import com.dimata.common.entity.contact.ContactList;
import com.dimata.common.entity.contact.PstContactList;
import com.dimata.harisma.entity.admin.AppUser;
import com.dimata.harisma.entity.admin.PstAppUser;
import java.util.Date;
import javax.servlet.*;
import javax.servlet.http.*;
/* dimata package */
import com.dimata.util.*;
import com.dimata.util.lang.*;
/* qdep package */
import com.dimata.qdep.system.*;
import com.dimata.qdep.form.*;
import com.dimata.qdep.db.*;
/* project package */
//import com.dimata.harisma.db.*;
import com.dimata.harisma.entity.employee.*;
import com.dimata.harisma.entity.locker.*;
import com.dimata.harisma.form.locker.*;
import com.dimata.harisma.entity.attendance.*;
import com.dimata.harisma.entity.log.I_LogHistory;
import com.dimata.harisma.entity.log.LogSysHistory;
import com.dimata.harisma.entity.log.PstLogSysHistory;
import com.dimata.harisma.entity.masterdata.Company;
import com.dimata.harisma.entity.masterdata.Department;
import com.dimata.harisma.entity.masterdata.Division;
import com.dimata.harisma.entity.masterdata.EmpCategory;
import com.dimata.harisma.entity.masterdata.GradeLevel;
import com.dimata.harisma.entity.masterdata.Level;
import com.dimata.harisma.entity.masterdata.LockerLocation;
import com.dimata.harisma.entity.masterdata.Marital;
import com.dimata.harisma.entity.masterdata.Position;
import com.dimata.harisma.entity.masterdata.PstCompany;
import com.dimata.harisma.entity.masterdata.PstDepartment;
import com.dimata.harisma.entity.masterdata.PstDivision;
import com.dimata.harisma.entity.masterdata.PstEmpCategory;
import com.dimata.harisma.entity.masterdata.PstGradeLevel;
import com.dimata.harisma.entity.masterdata.PstLevel;
import com.dimata.harisma.entity.masterdata.PstLockerLocation;
import com.dimata.harisma.entity.masterdata.PstMarital;
import com.dimata.harisma.entity.masterdata.PstPosition;
import com.dimata.harisma.entity.masterdata.PstRace;
import com.dimata.harisma.entity.masterdata.PstReligion;
import com.dimata.harisma.entity.masterdata.PstResignedReason;
import com.dimata.harisma.entity.masterdata.PstSection;
import com.dimata.harisma.entity.masterdata.Race;
import com.dimata.harisma.entity.masterdata.Religion;
import com.dimata.harisma.entity.masterdata.ResignedReason;
import com.dimata.harisma.entity.masterdata.Section;
import com.dimata.harisma.session.employee.SessEmployee;
import com.dimata.harisma.session.leave.SessLeaveClosing;
import com.dimata.qdep.entity.Entity;
import com.dimata.system.entity.system.PstSystemProperty;
import com.dimata.wpupload.logoffice.log_office;
import java.sql.*;
import java.util.Vector;
import org.apache.jasper.tagplugins.jstl.core.Catch;

public class CtrlEmployee extends Control implements I_Language {

    public static int RSLT_OK = 0;
    public static int RSLT_UNKNOWN_ERROR = 1;
    public static int RSLT_EST_CODE_EXIST = 2;
    public static int RSLT_FORM_INCOMPLETE = 3;
    public static int RSLT_EMPLYEE_NUM_EXIST = 4;
    public static String[][] resultText = {
        {"Berhasil", "Tidak dapat diproses", "NoPerkiraan sudah ada", "Data tidak lengkap", " employee number sudah ada"},
        {"Succes", "Can not process", "Estimation code exist", "Data incomplete", "Employee number exist"}};
    private int start;
    private long DataOid;
    private String msgString;
    private Employee employee;
    private PstEmployee pstEmployee;
    private FrmEmployee frmEmployee;
    //locker;
    private Locker locker;
    private PstLocker pstLocker;
    private FrmLocker frmLocker;
    //mutation
    private FrmEmployeeMutation frmEmployeeMutation;
    
    int language = LANGUAGE_DEFAULT;

    public CtrlEmployee(HttpServletRequest request) {
        msgString = "";
        employee = new Employee();
        locker = new Locker();
        try {
            pstEmployee = new PstEmployee(0);
            pstLocker = new PstLocker(0);
        } catch (Exception e) {
            ;
        }

        frmEmployee = new FrmEmployee(request, employee);

        frmLocker = new FrmLocker(request, locker);
    }

    private String getSystemMessage(int msgCode) {
        switch (msgCode) {
            case I_DBExceptionInfo.MULTIPLE_ID:
                this.frmEmployee.addError(frmEmployee.FRM_FIELD_EMPLOYEE_ID, resultText[language][RSLT_EST_CODE_EXIST]);
                return resultText[language][RSLT_EST_CODE_EXIST];
            default:
                return resultText[language][RSLT_UNKNOWN_ERROR];
        }
    }

    private int getControlMsgId(int msgCode) {
        switch (msgCode) {
            case I_DBExceptionInfo.MULTIPLE_ID:
                return RSLT_EST_CODE_EXIST;
            default:
                return RSLT_UNKNOWN_ERROR;
        }
    }

    public int getLanguage() {
        return language;
    }

    public void setLanguage(int language) {
        this.language = language;
    }

    public Employee getEmployee() {
        return employee;
    }

    public FrmEmployee getForm() {
        return frmEmployee;
    }

    public Locker getLocker() {
        return locker;
    }

    public FrmLocker getFormLocker() {
        return frmLocker;
    }
    
    public FrmEmployeeMutation getFormMutation() {
        return frmEmployeeMutation;
    }

    public String getMessage() {
        return msgString;
    }

    public int getStart() {
        return start;
    }
    
    public long getDataOid(){
        return DataOid;
    }

    public int action(int cmd, long oidEmployee, HttpServletRequest request, String loginName, long userId) {

        String MachineFnSpot = "";

        try {
            MachineFnSpot = PstSystemProperty.getValueByName("MACHINE_FN_SPOT");
        } catch (Exception e) {
            MachineFnSpot = "";
            System.out.println("Exception " + e.toString());
        }

        msgString = "";
        String tmpBarcodeNumber = "";
        String tmpFullName = "";
        int excCode = I_DBExceptionInfo.NO_EXCEPTION;
        int rsCode = RSLT_OK;
        /* Prepare data (configurasi log system) */
        int sysLog = Integer.parseInt(String.valueOf(PstSystemProperty.getPropertyLongbyName("SET_USER_ACTIVITY_LOG")));
        String logField = "";
        String logPrev = "";
        String logCurr = "";
        Date nowDate = new Date();
        AppUser appUser = new AppUser();
        Employee emp = new Employee();
        try {
            appUser = PstAppUser.fetch(userId);
            emp = PstEmployee.fetchExc(appUser.getEmployeeId());
        } catch(Exception e){
            System.out.println("Get AppUser: userId: "+e.toString());
        }
        /* End Prepare data (configurasi log system) */
        switch (cmd) {
            case Command.ADD:
                break;

            case Command.SAVE:
                if(oidEmployee != 0){
                    try{
                            employee = PstEmployee.fetchExc(oidEmployee);
                    }catch(Exception exc){
                    }
                }

            frmEmployee.requestEntityObject(employee,request);
            if(frmEmployee.errorSize()>0) {
                    msgString = FRMMessage.getMsg(FRMMessage.MSG_INCOMPLATE);
                    return RSLT_FORM_INCOMPLETE ;
            }

            if(employee.getOID()==0){
                long oid = 0;
                try{
                        oid = pstEmployee.insertExc(this.employee);
                }catch(DBException dbexc){
                        excCode = dbexc.getErrorCode();
                        msgString = getSystemMessage(excCode);
                        return getControlMsgId(excCode);
                }catch (Exception exc){
                        msgString = getSystemMessage(I_DBExceptionInfo.UNKNOWN);
                        return getControlMsgId(I_DBExceptionInfo.UNKNOWN);
                }
                                 
                 //log history
                String ditail = "Payroll Number "+employee.getEmployeeNum()+" | Full Name "+employee.getFullName()+" | Address "+employee.getAddress()+" | Postal Code "+employee.getPostalCode()+" |"
                        + " Phone "+employee.getPhone()+" | Handphone "+employee.getHandphone()+" | Gender "+employee.getSex()+" | Place of Birth "+employee.getBirthPlace()+" | "
                        + "Date of Birth "+employee.getBirthPlace()+" | Religion "+employee.getReligionId()+" | Marital Status "+employee.getMaritalId()+" | Blood Type "+employee.getBloodType()+" | "
                        + "Department "+employee.getDepartmentId()+" | Employee Category "+employee.getEmpCategoryId()+ "| Position "+employee.getPositionId()+" | Commencing Date "+employee.getCommencingDate()+" "
                        + "| Resigned "+employee.getResigned()+"| Resigned Date "+employee.getResignedDate()+"";
                String urlaction = "http://localhost:8081/pdam/EmployeeAjax?DataOid="+employee.getOID()+"&command="+Command.INSERT_SUCCES+"&modul="+Command.MOD_EMPLOYEE+"&DataHistory="+loginName+","+userId;
                log_office logSysHistory = new log_office();
                logSysHistory.insertLog(oid, ditail, PstEmployee.TBL_HR_EMPLOYEE  ,loginName, urlaction, userId);
                
                msgString = FRMMessage.getMessage(FRMMessage.MSG_SAVED);
                DataOid = oid;
            }else {
                long oid = 0;
                Employee oldEmployee = new Employee();
                try {
                    oldEmployee = pstEmployee.fetchExc(employee.getOID());
                    oid = pstEmployee.updateExc(this.employee);
                } catch (DBException dbexc) {
                    excCode = dbexc.getErrorCode();
                    msgString = getSystemMessage(excCode);
                } catch (Exception exc) {
                    msgString = getSystemMessage(I_DBExceptionInfo.UNKNOWN);
                }
                
                //log history
                String ditail = "Payroll Number "+employee.getEmployeeNum()+" | Full Name "+employee.getFullName()+" | Address "+employee.getAddress()+" | Postal Code "+employee.getPostalCode()+" |"
                        + " Phone "+employee.getPhone()+" | Handphone "+employee.getHandphone()+" | Gender "+employee.getSex()+" | Place of Birth "+employee.getBirthPlace()+" | "
                        + "Date of Birth "+employee.getBirthPlace()+" | Religion "+employee.getReligionId()+" | Marital Status "+employee.getMaritalId()+" | Blood Type "+employee.getBloodType()+" | "
                        + "Department "+employee.getDepartmentId()+" | Employee Category "+employee.getEmpCategoryId()+ "| Position "+employee.getPositionId()+" | Commencing Date "+employee.getCommencingDate()+" "
                        + "| Resigned "+employee.getResigned()+"| Resigned Date "+employee.getResignedDate()+"";
                ditail += "To Payroll Number "+oldEmployee.getEmployeeNum()+" | Full Name "+oldEmployee.getFullName()+" | Address "+oldEmployee.getAddress()+" | Postal Code "+oldEmployee.getPostalCode()+" |"
                        + " Phone "+oldEmployee.getPhone()+" | Handphone "+oldEmployee.getHandphone()+" | Gender "+oldEmployee.getSex()+" | Place of Birth "+oldEmployee.getBirthPlace()+" | "
                        + "Date of Birth "+oldEmployee.getBirthPlace()+" | Religion "+oldEmployee.getReligionId()+" | Marital Status "+oldEmployee.getMaritalId()+" | Blood Type "+oldEmployee.getBloodType()+" | "
                        + "Department "+oldEmployee.getDepartmentId()+" | Employee Category "+oldEmployee.getEmpCategoryId()+ "| Position "+oldEmployee.getPositionId()+" | Commencing Date "+oldEmployee.getCommencingDate()+" "
                        + "| Resigned "+oldEmployee.getResigned()+"| Resigned Date "+oldEmployee.getResignedDate()+"";
                String urlaction = "http://localhost:8081/pdam/EmployeeAjax?DataOid="+employee.getOID()+"&command="+Command.UPDATE_SUCCES+"&modul="+Command.MOD_EMPLOYEE+"&DataHistory="+loginName+","+userId;
                log_office logSysHistory = new log_office();
                logSysHistory.updatetLog(oid, ditail, PstEmployee.TBL_HR_EMPLOYEE ,loginName, urlaction, userId);
                
                msgString = FRMMessage.getMessage(FRMMessage.MSG_UPDATED);
                DataOid = oid;
            }
            break;

            case Command.EDIT:
                if (oidEmployee != 0) {
                    try {
                        employee = PstEmployee.fetchExc(oidEmployee);
                        if (employee.getLockerId() != 0) {
                            locker = PstLocker.fetchExc(employee.getLockerId());
                        }
                    } catch (DBException dbexc) {
                        excCode = dbexc.getErrorCode();
                        msgString = getSystemMessage(excCode);
                    } catch (Exception exc) {
                        msgString = getSystemMessage(I_DBExceptionInfo.UNKNOWN);
                    }
                }
                break;

            case Command.ASK:
                if (oidEmployee != 0) {
                    try {
                        employee = PstEmployee.fetchExc(oidEmployee);
                        if (employee.getLockerId() != 0) {
                            locker = PstLocker.fetchExc(employee.getLockerId());
                        }
                    } catch (DBException dbexc) {
                        excCode = dbexc.getErrorCode();
                        msgString = getSystemMessage(excCode);
                    } catch (Exception exc) {
                        msgString = getSystemMessage(I_DBExceptionInfo.UNKNOWN);
                    }
                }
                break;

            case Command.DELETE:
                long oid = 0;
                if (oidEmployee != 0){
                    try {
                        
                        employee = pstEmployee.fetchExc(oidEmployee);
                        oid = PstEmployee.deleteExc(oidEmployee);
                        if (oid != 0) {
                            msgString = FRMMessage.getMessage(FRMMessage.MSG_DELETED);
                            excCode = RSLT_OK;
                        } else {
                            msgString = FRMMessage.getMessage(FRMMessage.ERR_DELETED);
                            excCode = RSLT_FORM_INCOMPLETE;
                        }
                    } catch (DBException dbexc) {
                        excCode = dbexc.getErrorCode();
                        msgString = getSystemMessage(excCode);
                    } catch (Exception exc) {
                        msgString = getSystemMessage(I_DBExceptionInfo.UNKNOWN);
                    }
                    
                    //log history
                    String ditail = "Payroll Number "+employee.getEmployeeNum()+" | Full Name "+employee.getFullName()+" | Address "+employee.getAddress()+" | Postal Code "+employee.getPostalCode()+" |"
                            + " Phone "+employee.getPhone()+" | Handphone "+employee.getHandphone()+" | Gender "+employee.getSex()+" | Place of Birth "+employee.getBirthPlace()+" | "
                            + "Date of Birth "+employee.getBirthPlace()+" | Religion "+employee.getReligionId()+" | Marital Status "+employee.getMaritalId()+" | Blood Type "+employee.getBloodType()+" | "
                            + "Department "+employee.getDepartmentId()+" | Employee Category "+employee.getEmpCategoryId()+ "| Position "+employee.getPositionId()+" | Commencing Date "+employee.getCommencingDate()+" "
                            + "| Resigned "+employee.getResigned()+"| Resigned Date "+employee.getResignedDate()+"";
                    String urlaction = "http://localhost:8081/pdam/EmployeeAjax?DataOid="+employee.getOID()+"&command="+Command.DELETE_SUCCES+"&modul="+Command.MOD_EMPLOYEE+"&DataHistory="+loginName+","+userId;
                    log_office logSysHistory = new log_office();
                    logSysHistory.deleteLog(oid, ditail, PstEmployee.TBL_HR_EMPLOYEE ,loginName, urlaction, userId);
                
                    
                    DataOid = oid;
                }
                break;

            default:

        }
        return rsCode;
    }
}
