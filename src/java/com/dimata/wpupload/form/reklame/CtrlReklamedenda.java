package com.dimata.wpupload.form.reklame;


import javax.servlet.http.*;
import com.dimata.util.*;
import com.dimata.util.lang.*;
import com.dimata.qdep.system.*;
import com.dimata.qdep.form.*;
import com.dimata.qdep.db.*;
import com.dimata.harisma.entity.masterdata.*;
import com.dimata.wpupload.entity.reklame.PstReklamedenda;
import com.dimata.wpupload.entity.reklame.Reklamedenda;

/*
Description : Controll Reklamedenda
Date : Mon Apr 13 2020
Author : 2017132
 */
public class CtrlReklamedenda extends Control implements I_Language {

    public static int RSLT_OK = 0;
    public static int RSLT_UNKNOWN_ERROR = 1;
    public static int RSLT_EST_CODE_EXIST = 2;
    public static int RSLT_FORM_INCOMPLETE = 3;
    public static String[][] resultText = {
        {"Berhasil", "Tidak dapat diproses", "NoPerkiraan sudah ada", "Data tidak lengkap"},
        {"Succes", "Can not process", "Estimation code exist", "Data incomplete"}
    };
    private int start;
    private long respon;
    private String msgString;
    private Reklamedenda entReklamedenda;
    private PstReklamedenda pstReklamedenda;
    private FrmReklamedenda frmReklamedenda;
    int language = LANGUAGE_DEFAULT;

    public CtrlReklamedenda(HttpServletRequest request) {
        msgString = "";
        entReklamedenda = new Reklamedenda();
        try {
            pstReklamedenda = new PstReklamedenda(0);
        } catch (Exception e) {;
        }
        frmReklamedenda = new FrmReklamedenda(request, entReklamedenda);
    }

    private String getSystemMessage(int msgCode) {
        switch (msgCode) {
            case I_DBExceptionInfo.MULTIPLE_ID:
                this.frmReklamedenda.addError(frmReklamedenda.FRM_FIELD_DENDA_ID, resultText[language][RSLT_EST_CODE_EXIST]);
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

    public Reklamedenda getReklamedenda() {
        return entReklamedenda;
    }

    public FrmReklamedenda getForm() {
        return frmReklamedenda;
    }

    public String getMessage() {
        return msgString;
    }

    public int getStart() {
        return start;
    }
    
    public long getRespon() {
        return respon;
    }

    /**
     * menambah denda reklame
     * @param cmd
     * @param oidReklamedenda
     * @return 
     */
    public int action(int cmd, long oidReklamedenda) {
        msgString = "";
        int excCode = I_DBExceptionInfo.NO_EXCEPTION;
        int rsCode = RSLT_OK;
        switch (cmd) {
            case Command.ADD:
                break;

            case Command.SAVE:
                if (oidReklamedenda != 0) {
                    try {
                        entReklamedenda = PstReklamedenda.fetchExc(oidReklamedenda);
                    } catch (Exception exc) {
                    }
                }

                frmReklamedenda.requestEntityObject(entReklamedenda);

                if (frmReklamedenda.errorSize() > 0) {
                    msgString = FRMMessage.getMsg(FRMMessage.MSG_INCOMPLATE);
                    return RSLT_FORM_INCOMPLETE;
                }

                if (entReklamedenda.getOID() == 0) {
                    try {
                        long oid = pstReklamedenda.insertExc(this.entReklamedenda);
                        respon = oid;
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
                        long oid = pstReklamedenda.updateExc(this.entReklamedenda);
                        respon = oid;
                    } catch (DBException dbexc) {
                        excCode = dbexc.getErrorCode();
                        msgString = getSystemMessage(excCode);
                    } catch (Exception exc) {
                        msgString = getSystemMessage(I_DBExceptionInfo.UNKNOWN);
                    }

                }
                break;

            case Command.EDIT:
                if (oidReklamedenda != 0) {
                    try {
                        entReklamedenda = PstReklamedenda.fetchExc(oidReklamedenda);
                    } catch (DBException dbexc) {
                        excCode = dbexc.getErrorCode();
                        msgString = getSystemMessage(excCode);
                    } catch (Exception exc) {
                        msgString = getSystemMessage(I_DBExceptionInfo.UNKNOWN);
                    }
                }
                break;

            case Command.ASK:
                if (oidReklamedenda != 0) {
                    try {
                        entReklamedenda = PstReklamedenda.fetchExc(oidReklamedenda);
                    } catch (DBException dbexc) {
                        excCode = dbexc.getErrorCode();
                        msgString = getSystemMessage(excCode);
                    } catch (Exception exc) {
                        msgString = getSystemMessage(I_DBExceptionInfo.UNKNOWN);
                    }
                }
                break;

            case Command.DELETE:
                if (oidReklamedenda != 0) {
                    try {
                        long oid = PstReklamedenda.deleteExc(oidReklamedenda);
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
