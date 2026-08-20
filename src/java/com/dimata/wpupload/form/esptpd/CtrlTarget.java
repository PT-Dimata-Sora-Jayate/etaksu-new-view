package com.dimata.wpupload.form.esptpd;


import javax.servlet.http.*;
import com.dimata.util.*;
import com.dimata.util.lang.*;
import com.dimata.qdep.system.*;
import com.dimata.qdep.form.*;
import com.dimata.qdep.db.*;
import com.dimata.harisma.entity.masterdata.*;
import com.dimata.wpupload.entity.esptpd.PstTarget;
import com.dimata.wpupload.entity.esptpd.Target;
import com.dimata.wpupload.logoffice.log_office;
import java.util.Vector;

/*
Description : Controll Target
Date : Wed Dec 04 2019
Author : 2017132
 */
public class CtrlTarget extends Control implements I_Language {

    public static int RSLT_OK = 0;
    public static int RSLT_UNKNOWN_ERROR = 1;
    public static int RSLT_EST_CODE_EXIST = 2;
    public static int RSLT_FORM_INCOMPLETE = 3;
    public static String[][] resultText = {
        {"Berhasil", "Tidak dapat diproses", "NoPerkiraan sudah ada", "Data tidak lengkap"},
        {"Succes", "Can not process", "Estimation code exist", "Data incomplete"}
    };
    private int start;
    private String msgString;
    private Target entTarget;
    private PstTarget pstTarget;
    private FrmTarget frmTarget;
    private long dataOid;
    int language = LANGUAGE_DEFAULT;

    public CtrlTarget(HttpServletRequest request) {
        msgString = "";
        entTarget = new Target();
        try {
            pstTarget = new PstTarget(0);
        } catch (Exception e) {;
        }
        frmTarget = new FrmTarget(request, entTarget);
    }

    private String getSystemMessage(int msgCode) {
        switch (msgCode) {
            case I_DBExceptionInfo.MULTIPLE_ID:
                this.frmTarget.addError(frmTarget.FRM_FIELD_TARGET_ID, resultText[language][RSLT_EST_CODE_EXIST]);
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

    public Target getTarget() {
        return entTarget;
    }

    public FrmTarget getForm() {
        return frmTarget;
    }

    public String getMessage() {
        return msgString;
    }

    public int getStart() {
        return start;
    }
    public long  getDataOid(){ return dataOid; }

    public int action(int cmd, long oidTarget,String DataHistory) {
        msgString = "";
        int excCode = I_DBExceptionInfo.NO_EXCEPTION;
        int rsCode = RSLT_OK;
        String DtUser[] = DataHistory.split(",");//get user action
        switch (cmd) {
            case Command.ADD:
                break;

            case Command.SAVE:
                if (oidTarget != 0) {
                    try {
                        entTarget = PstTarget.fetchExc(oidTarget);
                    } catch (Exception exc) {
                    }
                }

                frmTarget.requestEntityObject(entTarget);

                if (frmTarget.errorSize() > 0) {
                    msgString = FRMMessage.getMsg(FRMMessage.MSG_INCOMPLATE);
                    return RSLT_FORM_INCOMPLETE;
                }
                
                 //chack kode kecamatan
                String WhTarget = pstTarget.fieldNames[pstTarget.FLD_JENIS_PAJAK]+"="+entTarget.getJenis_pajak()+" AND "
                            + ""+pstTarget.fieldNames[pstTarget.FLD_JENIS_USAHA]+"="+entTarget.getJenis_usaha()+" AND "
                            + ""+pstTarget.fieldNames[pstTarget.FLD_TAHUN_PAJAK]+"="+entTarget.getTahun_pajak()+" AND "
                            + ""+pstTarget.fieldNames[pstTarget.FLD_MASA_PAJAK]+"="+entTarget.getMasa_pajak()+"";
                             
                if (entTarget.getOID() != 0) {
                    WhTarget += " AND "+pstTarget.fieldNames[pstTarget.FLD_TARGET_ID]+"<>"+oidTarget;
                }
                Vector checkKec = pstTarget.listJoin(0, 0, WhTarget, "");
                if (checkKec.size()>0) {
                    msgString = FRMMessage.getMsg(FRMMessage.MSG_DATA_EXIST_BASE);
                    return RSLT_EST_CODE_EXIST ;
                }

                if (entTarget.getOID() == 0) {
                    long oid = 0;
                    try {
                        oid = pstTarget.insertExc(this.entTarget);
                    } catch (DBException dbexc) {
                        excCode = dbexc.getErrorCode();
                        msgString = getSystemMessage(excCode);
                        return getControlMsgId(excCode);
                    } catch (Exception exc) {
                        msgString = getSystemMessage(I_DBExceptionInfo.UNKNOWN);
                        return getControlMsgId(I_DBExceptionInfo.UNKNOWN);
                    }
                    //log user
                    String ditail = "Jenis Pajak="+entTarget.getJenis_pajak()+"|Jenis Usaha"+entTarget.getJenis_usaha()+"|Masa="+entTarget.getMasa_pajak()+"Tahun="+entTarget.getTahun_pajak()+"|Target="+entTarget.getTarget();
                    String urlaction = "http://localhost:8081/pdam//TargetAjax?DataOid=\"+DataOid+\"&command="+Command.SAVE+"&modul="+Command.MOD_TARGET+"&DataHistory="+DataHistory;
                    log_office logSysHistory = new log_office();
                    logSysHistory.insertLog(oid, ditail, pstTarget.TBL_TARGET , DtUser[0], urlaction, Long.parseLong(DtUser[1]));

                    msgString = FRMMessage.getMsg(FRMMessage.MSG_SAVED);
                    dataOid = oid;

                } else {
                    long oid = 0; 
                    Target oldTarget = new Target();
                    try {
                        oldTarget = pstTarget.fetchExc(this.entTarget.getOID());
                        oid = pstTarget.updateExc(this.entTarget);
                    } catch (DBException dbexc) {
                        excCode = dbexc.getErrorCode();
                        msgString = getSystemMessage(excCode);
                    } catch (Exception exc) {
                        msgString = getSystemMessage(I_DBExceptionInfo.UNKNOWN);
                    }
                    
                     //log user
                    String ditail = "Jenis Pajak="+oldTarget.getJenis_pajak()+"|Jenis Usaha"+oldTarget.getJenis_usaha()+"|Masa="+oldTarget.getMasa_pajak()+"Tahun="+oldTarget.getTahun_pajak()+"|Target="+oldTarget.getTarget();
                    ditail += "To Jenis Pajak="+entTarget.getJenis_pajak()+"|Jenis Usaha"+entTarget.getJenis_usaha()+"|Masa="+entTarget.getMasa_pajak()+"Tahun="+entTarget.getTahun_pajak()+"|Target="+entTarget.getTarget();
                    String urlaction = "http://localhost:8081/pdam//TargetAjax?DataOid=\"+DataOid+\"&command="+Command.UPDATE+"&modul="+Command.MOD_TARGET+"&DataHistory="+DataHistory;
                    log_office logSysHistory = new log_office();
                    logSysHistory.updatetLog(oid, ditail, pstTarget.TBL_TARGET , DtUser[0], urlaction, Long.parseLong(DtUser[1]));

                    msgString = FRMMessage.getMsg(FRMMessage.MSG_UPDATED);
                    dataOid = oid;

                }
                break;

            case Command.EDIT:
                if (oidTarget != 0) {
                    try {
                        entTarget = PstTarget.fetchExc(oidTarget);
                    } catch (DBException dbexc) {
                        excCode = dbexc.getErrorCode();
                        msgString = getSystemMessage(excCode);
                    } catch (Exception exc) {
                        msgString = getSystemMessage(I_DBExceptionInfo.UNKNOWN);
                    }
                }
                break;

            case Command.ASK:
                if (oidTarget != 0) {
                    try {
                        entTarget = PstTarget.fetchExc(oidTarget);
                    } catch (DBException dbexc) {
                        excCode = dbexc.getErrorCode();
                        msgString = getSystemMessage(excCode);
                    } catch (Exception exc) {
                        msgString = getSystemMessage(I_DBExceptionInfo.UNKNOWN);
                    }
                }
                break;

            case Command.DELETE:
                if (oidTarget != 0) {
                    long oid = 0;
                    Target oldTarget = new Target();
                    try {
                        oldTarget = PstTarget.fetchExc(oidTarget);
                        oid = PstTarget.deleteExc(oidTarget);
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
                    //log user
                    String ditail = "Jenis Pajak="+oldTarget.getJenis_pajak()+"|Jenis Usaha"+oldTarget.getJenis_usaha()+"|Masa="+oldTarget.getMasa_pajak()+"Tahun="+oldTarget.getTahun_pajak()+"|Target="+oldTarget.getTarget();
                    String urlaction = "http://localhost:8081/pdam//TargetAjax?DataOid=\"+DataOid+\"&command="+Command.DELETE+"&modul="+Command.MOD_TARGET+"&DataHistory="+DataHistory;
                    log_office logSysHistory = new log_office();
                    logSysHistory.deleteLog(oid, ditail, pstTarget.TBL_TARGET , DtUser[0], urlaction, Long.parseLong(DtUser[1]));

                    msgString = FRMMessage.getMsg(FRMMessage.MSG_DELETED);
                    dataOid = oid;
                }
                break;

            default:

        }
        return rsCode;
    }
}
