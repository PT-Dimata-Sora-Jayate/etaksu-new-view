package com.dimata.wpupload.form.esptpd;


import javax.servlet.http.*;
import com.dimata.util.*;
import com.dimata.util.lang.*;
import com.dimata.qdep.system.*;
import com.dimata.qdep.form.*;
import com.dimata.qdep.db.*;
import com.dimata.harisma.entity.masterdata.*;
import com.dimata.webclient.AppSetting;
import com.dimata.wpupload.entity.esptpd.Mapping_pajak;
import com.dimata.wpupload.entity.esptpd.PstMapping_pajak;
import com.dimata.wpupload.logoffice.log_office;

/*
Description : Controll Mapping_pajak
Date : Mon Oct 07 2019
Author : made WiraS
 */
public class CtrlMapping_pajak extends Control implements I_Language {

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
    private Mapping_pajak entMapping_pajak;
    private Mapping_pajak oldentMapping_pajak;
    private PstMapping_pajak pstMapping_pajak;
    private FrmMapping_pajak frmMapping_pajak;
    int language = LANGUAGE_DEFAULT;
    logAction loAction = new logAction();

    public CtrlMapping_pajak(HttpServletRequest request) {
        msgString = "";
        entMapping_pajak = new Mapping_pajak();
        try {
            pstMapping_pajak = new PstMapping_pajak(0);
        } catch (Exception e) {;
        }
        frmMapping_pajak = new FrmMapping_pajak(request, entMapping_pajak);
    }

    private String getSystemMessage(int msgCode) {
        switch (msgCode) {
            case I_DBExceptionInfo.MULTIPLE_ID:
                this.frmMapping_pajak.addError(frmMapping_pajak.FRM_FIELD_MAPPING_ID, resultText[language][RSLT_EST_CODE_EXIST]);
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

    public long getoid() {
        return getoid;
    }
        
    public int getLanguage() {
        return language;
    }

    public void setLanguage(int language) {
        this.language = language;
    }

    public Mapping_pajak getMapping_pajak() {
        return entMapping_pajak;
    }

    public FrmMapping_pajak getForm() {
        return frmMapping_pajak;
    }

    public String getMessage() {
        return msgString;
    }

    public int getStart() {
        return start;
    }

    public int action(int cmd, long oidMapping_pajak,long userid,String url) {
        msgString = "";
        int excCode = I_DBExceptionInfo.NO_EXCEPTION;
        int rsCode = RSLT_OK;
        switch (cmd) {
            case Command.ADD:
                break;

            case Command.SAVE:
                if (oidMapping_pajak != 0) {
                    try {
                        entMapping_pajak = PstMapping_pajak.fetchExc(oidMapping_pajak);
                        oldentMapping_pajak = PstMapping_pajak.fetchExc(oidMapping_pajak);
                    } catch (Exception exc) {
                    }
                }

                frmMapping_pajak.requestEntityObject(entMapping_pajak);

                if (frmMapping_pajak.errorSize() > 0) {
                    msgString = FRMMessage.getMsg(FRMMessage.MSG_INCOMPLATE);
                    return RSLT_FORM_INCOMPLETE;
                }

                if (entMapping_pajak.getOID() == 0) {
                    try {
                        long oid = pstMapping_pajak.insertExc(this.entMapping_pajak);
                        getoid = oid;
                        
                        //log
                        String urlaction = url+""+AppSetting.MASTER_FOLDER+"/master_data/mapping-ketetapan.jsp";
                        loAction.logAction(urlaction, oid, entMapping_pajak.getData(entMapping_pajak), userid, PstMapping_pajak.TBL_MAPPING_PAJAK, 1);
                        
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
                        long oid = pstMapping_pajak.updateExc(this.entMapping_pajak);
                        getoid = oid;
                        
                        //log
                        String urlaction = url+""+AppSetting.MASTER_FOLDER+"/master_data/mapping-ketetapan.jsp";
                        String data = "From "+oldentMapping_pajak.getData(oldentMapping_pajak)+" To "+entMapping_pajak.getData(entMapping_pajak);
                        loAction.logAction(urlaction, oid, data, userid, PstMapping_pajak.TBL_MAPPING_PAJAK, 2);
                        
                    } catch (DBException dbexc) {
                        excCode = dbexc.getErrorCode();
                        msgString = getSystemMessage(excCode);
                    } catch (Exception exc) {
                        msgString = getSystemMessage(I_DBExceptionInfo.UNKNOWN);
                    }

                }
                break;

            case Command.EDIT:
                if (oidMapping_pajak != 0) {
                    try {
                        entMapping_pajak = PstMapping_pajak.fetchExc(oidMapping_pajak);
                    } catch (DBException dbexc) {
                        excCode = dbexc.getErrorCode();
                        msgString = getSystemMessage(excCode);
                    } catch (Exception exc) {
                        msgString = getSystemMessage(I_DBExceptionInfo.UNKNOWN);
                    }
                }
                break;

            case Command.ASK:
                if (oidMapping_pajak != 0) {
                    try {
                        entMapping_pajak = PstMapping_pajak.fetchExc(oidMapping_pajak);
                    } catch (DBException dbexc) {
                        excCode = dbexc.getErrorCode();
                        msgString = getSystemMessage(excCode);
                    } catch (Exception exc) {
                        msgString = getSystemMessage(I_DBExceptionInfo.UNKNOWN);
                    }
                }
                break;

            case Command.DELETE:
                if (oidMapping_pajak != 0) {
                    try {
                        long oid = PstMapping_pajak.deleteExc(oidMapping_pajak);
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
