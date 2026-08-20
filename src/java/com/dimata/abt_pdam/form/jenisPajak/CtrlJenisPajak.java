package com.dimata.abt_pdam.form.jenisPajak;


import com.dimata.abt_pdam.entity.jenisPajak.JenisPajak;
import com.dimata.abt_pdam.entity.jenisPajak.PstJenisPajak;
import javax.servlet.http.*;
import com.dimata.util.*;
import com.dimata.util.lang.*;
import com.dimata.qdep.system.*;
import com.dimata.qdep.form.*;
import com.dimata.qdep.db.*;
import com.dimata.harisma.entity.masterdata.*;
import com.dimata.webclient.AppSetting;
import com.dimata.wpupload.logoffice.log_office;

/*
Description : Controll JenisPajak
Date : Thu Aug 29 2019
Author : madeW
 */
public class CtrlJenisPajak extends Control implements I_Language {

    public static int RSLT_OK = 0;
    public static int RSLT_UNKNOWN_ERROR = 1;
    public static int RSLT_EST_CODE_EXIST = 2;
    public static int RSLT_FORM_INCOMPLETE = 3;
    public static String[][] resultText = {
        {"Berhasil", "Tidak dapat diproses", "NoPerkiraan sudah ada", "Data tidak lengkap"},
        {"Succes", "Can not process", "Estimation code exist", "Data incomplete"}
    };
    private int start;
    private long getoid;
    private String msgString;
    private JenisPajak entJenisPajak;
    private PstJenisPajak pstJenisPajak;
    private FrmJenisPajak frmJenisPajak;
    int language = LANGUAGE_DEFAULT;

    public CtrlJenisPajak(HttpServletRequest request) {
        msgString = "";
        entJenisPajak = new JenisPajak();
        try {
            pstJenisPajak = new PstJenisPajak(0);
        } catch (Exception e) {;
        }
        frmJenisPajak = new FrmJenisPajak(request, entJenisPajak);
    }

    private String getSystemMessage(int msgCode) {
        switch (msgCode) {
            case I_DBExceptionInfo.MULTIPLE_ID:
                this.frmJenisPajak.addError(frmJenisPajak.FRM_FIELD_OID_JENIS, resultText[language][RSLT_EST_CODE_EXIST]);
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
    
    public long getoid() {
        return getoid;
    }

    public void setLanguage(int language) {
        this.language = language;
    }

    public JenisPajak getJenisPajak() {
        return entJenisPajak;
    }

    public FrmJenisPajak getForm() {
        return frmJenisPajak;
    }

    public String getMessage() {
        return msgString;
    }

    public int getStart() {
        return start;
    }

    public int action(int cmd, long oidJenisPajak, long userid,String url) {
        msgString = "";
        int excCode = I_DBExceptionInfo.NO_EXCEPTION;
        int rsCode = RSLT_OK;
        switch (cmd) {
            case Command.ADD:
                break;

            case Command.SAVE:
                if (oidJenisPajak != 0) {
                    try {
                        entJenisPajak = PstJenisPajak.fetchExc(oidJenisPajak);
                    } catch (Exception exc) {
                    }
                }

                frmJenisPajak.requestEntityObject(entJenisPajak);

                if (frmJenisPajak.errorSize() > 0) {
                    msgString = FRMMessage.getMsg(FRMMessage.MSG_INCOMPLATE);
                    return RSLT_FORM_INCOMPLETE;
                }

                if (entJenisPajak.getOID() == 0) {
                    try {
                        //set oid di tambah 1 karena oid costum
                        entJenisPajak.setOid_jenis(pstJenisPajak.stGetLastOid()+1);
                        long oid = pstJenisPajak.insertExc(this.entJenisPajak);
                        getoid = oid;
                        
                        //log
                        String ditail = "Instansi : "+entJenisPajak.getNama()+"";
                        String urlaction = url+""+AppSetting.MASTER_FOLDER+"/wp-home.jsp";
                        log_office logSysHistory = new log_office();
                        logSysHistory.insertLog(oid, ditail, pstJenisPajak.TBL_JENIS_PAJAK , "", urlaction, userid);
                            
                    } catch (DBException dbexc) {
                        excCode = dbexc.getErrorCode();
                        msgString = getSystemMessage(excCode);
                        return getControlMsgId(excCode);
                    } catch (Exception exc) {
                        msgString = getSystemMessage(I_DBExceptionInfo.UNKNOWN);
                        return getControlMsgId(I_DBExceptionInfo.UNKNOWN);
                    }

                } else {
                    try {
                        long oid = pstJenisPajak.updateExc(this.entJenisPajak);
                        getoid = oid;
                        
                        //log
                        String ditail = "Instansi : "+entJenisPajak.getNama()+"";
                        String urlaction = url+""+AppSetting.MASTER_FOLDER+"/wp-home.jsp";
                        log_office logSysHistory = new log_office();
                        logSysHistory.updatetLog(oid, ditail, pstJenisPajak.TBL_JENIS_PAJAK , "", urlaction, userid);
                        
                    } catch (DBException dbexc) {
                        excCode = dbexc.getErrorCode();
                        msgString = getSystemMessage(excCode);
                    } catch (Exception exc) {
                        msgString = getSystemMessage(I_DBExceptionInfo.UNKNOWN);
                    }

                }
                break;

            case Command.EDIT:
                if (oidJenisPajak != 0) {
                    try {
                        entJenisPajak = PstJenisPajak.fetchExc(oidJenisPajak);
                    } catch (DBException dbexc) {
                        excCode = dbexc.getErrorCode();
                        msgString = getSystemMessage(excCode);
                    } catch (Exception exc) {
                        msgString = getSystemMessage(I_DBExceptionInfo.UNKNOWN);
                    }
                }
                break;

            case Command.ASK:
                if (oidJenisPajak != 0) {
                    try {
                        entJenisPajak = PstJenisPajak.fetchExc(oidJenisPajak);
                    } catch (DBException dbexc) {
                        excCode = dbexc.getErrorCode();
                        msgString = getSystemMessage(excCode);
                    } catch (Exception exc) {
                        msgString = getSystemMessage(I_DBExceptionInfo.UNKNOWN);
                    }
                }
                break;

            case Command.DELETE:
                if (oidJenisPajak != 0) {
                    try {
                        long oid = PstJenisPajak.deleteExc(oidJenisPajak);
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
                }
                break;

            default:

        }
        return rsCode;
    }
}
