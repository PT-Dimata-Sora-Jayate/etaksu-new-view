package com.dimata.wpupload.form.reklame;

import javax.servlet.http.*;
import com.dimata.util.*;
import com.dimata.util.lang.*;
import com.dimata.qdep.system.*;
import com.dimata.qdep.form.*;
import com.dimata.qdep.db.*;
import com.dimata.harisma.entity.masterdata.*;
import com.dimata.wpupload.entity.reklame.NoDocPeringatan;
import com.dimata.wpupload.entity.reklame.PstNoDocPeringatan;

/*
Description : Controll NoDocPeringatan
Date : Mon Mar 01 2021
Author : 2017-132
 */
public class CtrlNoDocPeringatan extends Control implements I_Language {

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
    private NoDocPeringatan entNoDocPeringatan;
    private PstNoDocPeringatan pstNoDocPeringatan;
    private FrmNoDocPeringatan frmNoDocPeringatan;
    int language = LANGUAGE_DEFAULT;

    public CtrlNoDocPeringatan(HttpServletRequest request) {
        msgString = "";
        entNoDocPeringatan = new NoDocPeringatan();
        try {
            pstNoDocPeringatan = new PstNoDocPeringatan(0);
        } catch (Exception e) {;
        }
        frmNoDocPeringatan = new FrmNoDocPeringatan(request, entNoDocPeringatan);
    }

    private String getSystemMessage(int msgCode) {
        switch (msgCode) {
            case I_DBExceptionInfo.MULTIPLE_ID:
                this.frmNoDocPeringatan.addError(frmNoDocPeringatan.FRM_FIELD_ID_PERINGATAN, resultText[language][RSLT_EST_CODE_EXIST]);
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

    public NoDocPeringatan getNoDocPeringatan() {
        return entNoDocPeringatan;
    }

    public FrmNoDocPeringatan getForm() {
        return frmNoDocPeringatan;
    }

    public String getMessage() {
        return msgString;
    }

    public int getStart() {
        return start;
    }

    public int action(int cmd, long oidNoDocPeringatan) {
        msgString = "";
        int excCode = I_DBExceptionInfo.NO_EXCEPTION;
        int rsCode = RSLT_OK;
        switch (cmd) {
            case Command.ADD:
                break;

            case Command.SAVE:
                if (oidNoDocPeringatan != 0) {
                    try {
                        entNoDocPeringatan = PstNoDocPeringatan.fetchExc(oidNoDocPeringatan);
                    } catch (Exception exc) {
                    }
                }

                frmNoDocPeringatan.requestEntityObject(entNoDocPeringatan);

                if (frmNoDocPeringatan.errorSize() > 0) {
                    msgString = FRMMessage.getMsg(FRMMessage.MSG_INCOMPLATE);
                    return RSLT_FORM_INCOMPLETE;
                }

                if (entNoDocPeringatan.getOID() == 0) {
                    try {
                        long oid = pstNoDocPeringatan.insertExc(this.entNoDocPeringatan);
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
                        long oid = pstNoDocPeringatan.updateExc(this.entNoDocPeringatan);
                    } catch (DBException dbexc) {
                        excCode = dbexc.getErrorCode();
                        msgString = getSystemMessage(excCode);
                    } catch (Exception exc) {
                        msgString = getSystemMessage(I_DBExceptionInfo.UNKNOWN);
                    }

                }
                break;

            case Command.EDIT:
                if (oidNoDocPeringatan != 0) {
                    try {
                        entNoDocPeringatan = PstNoDocPeringatan.fetchExc(oidNoDocPeringatan);
                    } catch (DBException dbexc) {
                        excCode = dbexc.getErrorCode();
                        msgString = getSystemMessage(excCode);
                    } catch (Exception exc) {
                        msgString = getSystemMessage(I_DBExceptionInfo.UNKNOWN);
                    }
                }
                break;

            case Command.ASK:
                if (oidNoDocPeringatan != 0) {
                    try {
                        entNoDocPeringatan = PstNoDocPeringatan.fetchExc(oidNoDocPeringatan);
                    } catch (DBException dbexc) {
                        excCode = dbexc.getErrorCode();
                        msgString = getSystemMessage(excCode);
                    } catch (Exception exc) {
                        msgString = getSystemMessage(I_DBExceptionInfo.UNKNOWN);
                    }
                }
                break;

            case Command.DELETE:
                if (oidNoDocPeringatan != 0) {
                    try {
                        long oid = PstNoDocPeringatan.deleteExc(oidNoDocPeringatan);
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
