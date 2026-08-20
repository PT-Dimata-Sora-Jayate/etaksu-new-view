package com.dimata.wpupload.form.namaKabid;


import javax.servlet.http.*;
import com.dimata.util.*;
import com.dimata.util.lang.*;
import com.dimata.qdep.system.*;
import com.dimata.qdep.form.*;
import com.dimata.qdep.db.*;
import com.dimata.harisma.entity.masterdata.*;
import com.dimata.wpupload.entity.namaKabid.NamaKabid;
import com.dimata.wpupload.entity.namaKabid.PstNamaKabid;

/*
Description : Controll NamaKabid
Date : Tue Nov 02 2021
Author : 2017-132
 */
public class CtrlNamaKabid extends Control implements I_Language {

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
    private NamaKabid entNamaKabid;
    private PstNamaKabid pstNamaKabid;
    private FrmNamaKabid frmNamaKabid;
    private long oid;
    int language = LANGUAGE_DEFAULT;

    public CtrlNamaKabid(HttpServletRequest request) {
        msgString = "";
        entNamaKabid = new NamaKabid();
        try {
            pstNamaKabid = new PstNamaKabid(0);
        } catch (Exception e) {;
        }
        frmNamaKabid = new FrmNamaKabid(request, entNamaKabid);
    }

    private String getSystemMessage(int msgCode) {
        switch (msgCode) {
            case I_DBExceptionInfo.MULTIPLE_ID:
                this.frmNamaKabid.addError(frmNamaKabid.FRM_FIELD_ID_KABID, resultText[language][RSLT_EST_CODE_EXIST]);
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

    public NamaKabid getNamaKabid() {
        return entNamaKabid;
    }

    public FrmNamaKabid getForm() {
        return frmNamaKabid;
    }

    public String getMessage() {
        return msgString;
    }

    public int getStart() {
        return start;
    }
    
    public long getOid() {
        return oid;
    }

    public int action(int cmd, long oidNamaKabid, HttpServletRequest request) {
        msgString = "";
        int excCode = I_DBExceptionInfo.NO_EXCEPTION;
        int rsCode = RSLT_OK;
        switch (cmd) {
            case Command.ADD:
                break;

            case Command.SAVE:
                if (oidNamaKabid != 0) {
                    try {
                        entNamaKabid = PstNamaKabid.fetchExc(oidNamaKabid);
                    } catch (Exception exc) {
                    }
                }

                frmNamaKabid.requestEntityObject(entNamaKabid);

                if (frmNamaKabid.errorSize() > 0) {
                    msgString = FRMMessage.getMsg(FRMMessage.MSG_INCOMPLATE);
                    return RSLT_FORM_INCOMPLETE;
                }

                if (entNamaKabid.getOID() == 0) {
                    try {
                        oid = pstNamaKabid.insertExc(this.entNamaKabid);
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
                        oid = pstNamaKabid.updateExc(this.entNamaKabid);
                    } catch (DBException dbexc) {
                        excCode = dbexc.getErrorCode();
                        msgString = getSystemMessage(excCode);
                    } catch (Exception exc) {
                        msgString = getSystemMessage(I_DBExceptionInfo.UNKNOWN);
                    }

                }
                break;

            case Command.EDIT:
                if (oidNamaKabid != 0) {
                    try {
                        entNamaKabid = PstNamaKabid.fetchExc(oidNamaKabid);
                    } catch (DBException dbexc) {
                        excCode = dbexc.getErrorCode();
                        msgString = getSystemMessage(excCode);
                    } catch (Exception exc) {
                        msgString = getSystemMessage(I_DBExceptionInfo.UNKNOWN);
                    }
                }
                break;

            case Command.ASK:
                if (oidNamaKabid != 0) {
                    try {
                        entNamaKabid = PstNamaKabid.fetchExc(oidNamaKabid);
                    } catch (DBException dbexc) {
                        excCode = dbexc.getErrorCode();
                        msgString = getSystemMessage(excCode);
                    } catch (Exception exc) {
                        msgString = getSystemMessage(I_DBExceptionInfo.UNKNOWN);
                    }
                }
                break;

            case Command.DELETE:
                if (oidNamaKabid != 0) {
                    try {
                        long oid = PstNamaKabid.deleteExc(oidNamaKabid);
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
