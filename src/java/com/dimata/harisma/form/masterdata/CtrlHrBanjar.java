package com.dimata.harisma.form.masterdata;


import javax.servlet.http.*;
import com.dimata.util.*;
import com.dimata.util.lang.*;
import com.dimata.qdep.system.*;
import com.dimata.qdep.form.*;
import com.dimata.qdep.db.*;
import com.dimata.harisma.entity.masterdata.*;

/*
Description : Controll HrBanjar
Date : Thu Mar 18 2021
Author : 2017-132
 */
public class CtrlHrBanjar extends Control implements I_Language {

    public static int RSLT_OK = 0;
    public static int RSLT_UNKNOWN_ERROR = 1;
    public static int RSLT_EST_CODE_EXIST = 2;
    public static int RSLT_FORM_INCOMPLETE = 3;
    public static String[][] resultText = {
        {"Berhasil", "Tidak dapat diproses", "NoPerkiraan sudah ada", "Data tidak lengkap"},
        {"Succes", "Can not process", "Estimation code exist", "Data incomplete"}
    };
    private int start;
    private long oid;
    private String msgString;
    private HrBanjar entHrBanjar;
    private PstHrBanjar pstHrBanjar;
    private FrmHrBanjar frmHrBanjar;
    int language = LANGUAGE_DEFAULT;

    public CtrlHrBanjar(HttpServletRequest request) {
        msgString = "";
        entHrBanjar = new HrBanjar();
        try {
            pstHrBanjar = new PstHrBanjar(0);
        } catch (Exception e) {;
        }
        frmHrBanjar = new FrmHrBanjar(request, entHrBanjar);
    }

    private String getSystemMessage(int msgCode) {
        switch (msgCode) {
            case I_DBExceptionInfo.MULTIPLE_ID:
                this.frmHrBanjar.addError(frmHrBanjar.FRM_FIELD_ID_BANJAR, resultText[language][RSLT_EST_CODE_EXIST]);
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

    public HrBanjar getHrBanjar() {
        return entHrBanjar;
    }

    public FrmHrBanjar getForm() {
        return frmHrBanjar;
    }

    public String getMessage() {
        return msgString;
    }

    public int getStart() {
        return start;
    }
    
    public long getoid() {
        return oid;
    }

    public int action(int cmd, long oidHrBanjar) {
        msgString = "";
        int excCode = I_DBExceptionInfo.NO_EXCEPTION;
        int rsCode = RSLT_OK;
        switch (cmd) {
            case Command.ADD:
                break;

            case Command.SAVE:
                if (oidHrBanjar != 0) {
                    try {
                        entHrBanjar = PstHrBanjar.fetchExc(oidHrBanjar);
                    } catch (Exception exc) {
                    }
                }

                frmHrBanjar.requestEntityObject(entHrBanjar);

                if (frmHrBanjar.errorSize() > 0) {
                    msgString = FRMMessage.getMsg(FRMMessage.MSG_INCOMPLATE);
                    return RSLT_FORM_INCOMPLETE;
                }

                if (entHrBanjar.getOID() == 0) {
                    try {
                        long oid = pstHrBanjar.insertExc(this.entHrBanjar);
                        this.oid = oid;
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
                        long oid = pstHrBanjar.updateExc(this.entHrBanjar);
                        this.oid = oid;
                    } catch (DBException dbexc) {
                        excCode = dbexc.getErrorCode();
                        msgString = getSystemMessage(excCode);
                    } catch (Exception exc) {
                        msgString = getSystemMessage(I_DBExceptionInfo.UNKNOWN);
                    }

                }
                break;

            case Command.EDIT:
                if (oidHrBanjar != 0) {
                    try {
                        entHrBanjar = PstHrBanjar.fetchExc(oidHrBanjar);
                    } catch (DBException dbexc) {
                        excCode = dbexc.getErrorCode();
                        msgString = getSystemMessage(excCode);
                    } catch (Exception exc) {
                        msgString = getSystemMessage(I_DBExceptionInfo.UNKNOWN);
                    }
                }
                break;

            case Command.ASK:
                if (oidHrBanjar != 0) {
                    try {
                        entHrBanjar = PstHrBanjar.fetchExc(oidHrBanjar);
                    } catch (DBException dbexc) {
                        excCode = dbexc.getErrorCode();
                        msgString = getSystemMessage(excCode);
                    } catch (Exception exc) {
                        msgString = getSystemMessage(I_DBExceptionInfo.UNKNOWN);
                    }
                }
                break;

            case Command.DELETE:
                if (oidHrBanjar != 0) {
                    try {
                        long oid = PstHrBanjar.deleteExc(oidHrBanjar);
                        this.oid = oid;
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
