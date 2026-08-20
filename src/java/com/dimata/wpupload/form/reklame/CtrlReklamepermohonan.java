package com.dimata.wpupload.form.reklame;


import javax.servlet.http.*;
import com.dimata.util.*;
import com.dimata.util.lang.*;
import com.dimata.qdep.system.*;
import com.dimata.qdep.form.*;
import com.dimata.qdep.db.*;
import com.dimata.harisma.entity.masterdata.*;
import com.dimata.wpupload.entity.reklame.PstReklamepermohonan;
import com.dimata.wpupload.entity.reklame.Reklamepermohonan;

/*
Description : Controll Reklamepermohonan
Date : Fri Mar 27 2020
Author : 2017132
 */
public class CtrlReklamepermohonan extends Control implements I_Language {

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
    private Reklamepermohonan entReklamepermohonan;
    private PstReklamepermohonan pstReklamepermohonan;
    private FrmReklamepermohonan frmReklamepermohonan;
    int language = LANGUAGE_DEFAULT;

    public CtrlReklamepermohonan(HttpServletRequest request) {
        msgString = "";
        entReklamepermohonan = new Reklamepermohonan();
        try {
            pstReklamepermohonan = new PstReklamepermohonan(0);
        } catch (Exception e) {;
        }
        frmReklamepermohonan = new FrmReklamepermohonan(request, entReklamepermohonan);
    }

    private String getSystemMessage(int msgCode) {
        switch (msgCode) {
            case I_DBExceptionInfo.MULTIPLE_ID:
                this.frmReklamepermohonan.addError(frmReklamepermohonan.FRM_FIELD_ID_PERMOHONAN, resultText[language][RSLT_EST_CODE_EXIST]);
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

    public Reklamepermohonan getReklamepermohonan() {
        return entReklamepermohonan;
    }

    public FrmReklamepermohonan getForm() {
        return frmReklamepermohonan;
    }

    public String getMessage() {
        return msgString;
    }

    public int getStart() {
        return start;
    }

    public int action(int cmd, long oidReklamepermohonan) {
        msgString = "";
        int excCode = I_DBExceptionInfo.NO_EXCEPTION;
        int rsCode = RSLT_OK;
        switch (cmd) {
            case Command.ADD:
                break;

            case Command.SAVE:
                if (oidReklamepermohonan != 0) {
                    try {
                        entReklamepermohonan = PstReklamepermohonan.fetchExc(oidReklamepermohonan);
                    } catch (Exception exc) {
                    }
                }

                frmReklamepermohonan.requestEntityObject(entReklamepermohonan);

                if (frmReklamepermohonan.errorSize() > 0) {
                    msgString = FRMMessage.getMsg(FRMMessage.MSG_INCOMPLATE);
                    return RSLT_FORM_INCOMPLETE;
                }

                if (entReklamepermohonan.getOID() == 0) {
                    try {
                        long oid = pstReklamepermohonan.insertExc(this.entReklamepermohonan);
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
                        long oid = pstReklamepermohonan.updateExc(this.entReklamepermohonan);
                    } catch (DBException dbexc) {
                        excCode = dbexc.getErrorCode();
                        msgString = getSystemMessage(excCode);
                    } catch (Exception exc) {
                        msgString = getSystemMessage(I_DBExceptionInfo.UNKNOWN);
                    }

                }
                break;

            case Command.EDIT:
                if (oidReklamepermohonan != 0) {
                    try {
                        entReklamepermohonan = PstReklamepermohonan.fetchExc(oidReklamepermohonan);
                    } catch (DBException dbexc) {
                        excCode = dbexc.getErrorCode();
                        msgString = getSystemMessage(excCode);
                    } catch (Exception exc) {
                        msgString = getSystemMessage(I_DBExceptionInfo.UNKNOWN);
                    }
                }
                break;

            case Command.ASK:
                if (oidReklamepermohonan != 0) {
                    try {
                        entReklamepermohonan = PstReklamepermohonan.fetchExc(oidReklamepermohonan);
                    } catch (DBException dbexc) {
                        excCode = dbexc.getErrorCode();
                        msgString = getSystemMessage(excCode);
                    } catch (Exception exc) {
                        msgString = getSystemMessage(I_DBExceptionInfo.UNKNOWN);
                    }
                }
                break;

            case Command.DELETE:
                if (oidReklamepermohonan != 0) {
                    try {
                        long oid = PstReklamepermohonan.deleteExc(oidReklamepermohonan);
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
