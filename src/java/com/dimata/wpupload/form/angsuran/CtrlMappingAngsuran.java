package com.dimata.wpupload.form.angsuran;


import javax.servlet.http.*;
import com.dimata.util.*;
import com.dimata.util.lang.*;
import com.dimata.qdep.system.*;
import com.dimata.qdep.form.*;
import com.dimata.qdep.db.*;
import com.dimata.harisma.entity.masterdata.*;
import com.dimata.wpupload.entity.angsuran.MappingAngsuran;
import com.dimata.wpupload.entity.angsuran.PstMappingAngsuran;

/*
Description : Controll MappingAngsuran
Date : Wed Dec 30 2020
Author : 2017-132
 */
public class CtrlMappingAngsuran extends Control implements I_Language {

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
    private MappingAngsuran entMappingAngsuran;
    private PstMappingAngsuran pstMappingAngsuran;
    private FrmMappingAngsuran frmMappingAngsuran;
    int language = LANGUAGE_DEFAULT;

    public CtrlMappingAngsuran(HttpServletRequest request) {
        msgString = "";
        entMappingAngsuran = new MappingAngsuran();
        try {
            pstMappingAngsuran = new PstMappingAngsuran(0);
        } catch (Exception e) {;
        }
        frmMappingAngsuran = new FrmMappingAngsuran(request, entMappingAngsuran);
    }

    private String getSystemMessage(int msgCode) {
        switch (msgCode) {
            case I_DBExceptionInfo.MULTIPLE_ID:
                this.frmMappingAngsuran.addError(frmMappingAngsuran.FRM_FIELD_ID_ANGSUR, resultText[language][RSLT_EST_CODE_EXIST]);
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

    public MappingAngsuran getMappingAngsuran() {
        return entMappingAngsuran;
    }

    public FrmMappingAngsuran getForm() {
        return frmMappingAngsuran;
    }

    public String getMessage() {
        return msgString;
    }

    public int getStart() {
        return start;
    }

    public int action(int cmd, long oidMappingAngsuran) {
        msgString = "";
        int excCode = I_DBExceptionInfo.NO_EXCEPTION;
        int rsCode = RSLT_OK;
        switch (cmd) {
            case Command.ADD:
                break;

            case Command.SAVE:
                if (oidMappingAngsuran != 0) {
                    try {
                        entMappingAngsuran = PstMappingAngsuran.fetchExc(oidMappingAngsuran);
                    } catch (Exception exc) {
                    }
                }

                frmMappingAngsuran.requestEntityObject(entMappingAngsuran);

                if (frmMappingAngsuran.errorSize() > 0) {
                    msgString = FRMMessage.getMsg(FRMMessage.MSG_INCOMPLATE);
                    return RSLT_FORM_INCOMPLETE;
                }

                if (entMappingAngsuran.getOID() == 0) {
                    try {
                        long oid = pstMappingAngsuran.insertExc(this.entMappingAngsuran);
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
                        long oid = pstMappingAngsuran.updateExc(this.entMappingAngsuran);
                    } catch (DBException dbexc) {
                        excCode = dbexc.getErrorCode();
                        msgString = getSystemMessage(excCode);
                    } catch (Exception exc) {
                        msgString = getSystemMessage(I_DBExceptionInfo.UNKNOWN);
                    }

                }
                break;

            case Command.EDIT:
                if (oidMappingAngsuran != 0) {
                    try {
                        entMappingAngsuran = PstMappingAngsuran.fetchExc(oidMappingAngsuran);
                    } catch (DBException dbexc) {
                        excCode = dbexc.getErrorCode();
                        msgString = getSystemMessage(excCode);
                    } catch (Exception exc) {
                        msgString = getSystemMessage(I_DBExceptionInfo.UNKNOWN);
                    }
                }
                break;

            case Command.ASK:
                if (oidMappingAngsuran != 0) {
                    try {
                        entMappingAngsuran = PstMappingAngsuran.fetchExc(oidMappingAngsuran);
                    } catch (DBException dbexc) {
                        excCode = dbexc.getErrorCode();
                        msgString = getSystemMessage(excCode);
                    } catch (Exception exc) {
                        msgString = getSystemMessage(I_DBExceptionInfo.UNKNOWN);
                    }
                }
                break;

            case Command.DELETE:
                if (oidMappingAngsuran != 0) {
                    try {
                        long oid = PstMappingAngsuran.deleteExc(oidMappingAngsuran);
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
