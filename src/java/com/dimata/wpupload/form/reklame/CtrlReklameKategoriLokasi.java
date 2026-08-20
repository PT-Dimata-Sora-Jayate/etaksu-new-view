package com.dimata.wpupload.form.reklame;

import javax.servlet.http.*;
import com.dimata.util.*;
import com.dimata.util.lang.*;
import com.dimata.qdep.system.*;
import com.dimata.qdep.form.*;
import com.dimata.qdep.db.*;
import com.dimata.wpupload.entity.reklame.PstReklameKategoriLokasi;
import com.dimata.wpupload.entity.reklame.ReklameKategoriLokasi;

/*
Description : Controll ReklameKategoriLokasi
Date : Sat Mar 06 2021
Author : 2017-132
 */
public class CtrlReklameKategoriLokasi extends Control implements I_Language {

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
    private ReklameKategoriLokasi entReklameKategoriLokasi;
    private PstReklameKategoriLokasi pstReklameKategoriLokasi;
    private FrmReklameKategoriLokasi frmReklameKategoriLokasi;
    int language = LANGUAGE_DEFAULT;

    public CtrlReklameKategoriLokasi(HttpServletRequest request) {
        msgString = "";
        entReklameKategoriLokasi = new ReklameKategoriLokasi();
        try {
            pstReklameKategoriLokasi = new PstReklameKategoriLokasi(0);
        } catch (Exception e) {;
        }
        frmReklameKategoriLokasi = new FrmReklameKategoriLokasi(request, entReklameKategoriLokasi);
    }

    private String getSystemMessage(int msgCode) {
        switch (msgCode) {
            case I_DBExceptionInfo.MULTIPLE_ID:
                this.frmReklameKategoriLokasi.addError(frmReklameKategoriLokasi.FRM_FIELD_ID_LOKASI, resultText[language][RSLT_EST_CODE_EXIST]);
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

    public ReklameKategoriLokasi getReklameKategoriLokasi() {
        return entReklameKategoriLokasi;
    }

    public FrmReklameKategoriLokasi getForm() {
        return frmReklameKategoriLokasi;
    }

    public String getMessage() {
        return msgString;
    }

    public int getStart() {
        return start;
    }

    public int action(int cmd, long oidReklameKategoriLokasi) {
        msgString = "";
        int excCode = I_DBExceptionInfo.NO_EXCEPTION;
        int rsCode = RSLT_OK;
        switch (cmd) {
            case Command.ADD:
                break;

            case Command.SAVE:
                if (oidReklameKategoriLokasi != 0) {
                    try {
                        entReklameKategoriLokasi = PstReklameKategoriLokasi.fetchExc(oidReklameKategoriLokasi);
                    } catch (Exception exc) {
                    }
                }

                frmReklameKategoriLokasi.requestEntityObject(entReklameKategoriLokasi);

                if (frmReklameKategoriLokasi.errorSize() > 0) {
                    msgString = FRMMessage.getMsg(FRMMessage.MSG_INCOMPLATE);
                    return RSLT_FORM_INCOMPLETE;
                }

                if (entReklameKategoriLokasi.getOID() == 0) {
                    try {
                        long oid = pstReklameKategoriLokasi.insertExc(this.entReklameKategoriLokasi);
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
                        long oid = pstReklameKategoriLokasi.updateExc(this.entReklameKategoriLokasi);
                    } catch (DBException dbexc) {
                        excCode = dbexc.getErrorCode();
                        msgString = getSystemMessage(excCode);
                    } catch (Exception exc) {
                        msgString = getSystemMessage(I_DBExceptionInfo.UNKNOWN);
                    }

                }
                break;

            case Command.EDIT:
                if (oidReklameKategoriLokasi != 0) {
                    try {
                        entReklameKategoriLokasi = PstReklameKategoriLokasi.fetchExc(oidReklameKategoriLokasi);
                    } catch (DBException dbexc) {
                        excCode = dbexc.getErrorCode();
                        msgString = getSystemMessage(excCode);
                    } catch (Exception exc) {
                        msgString = getSystemMessage(I_DBExceptionInfo.UNKNOWN);
                    }
                }
                break;

            case Command.ASK:
                if (oidReklameKategoriLokasi != 0) {
                    try {
                        entReklameKategoriLokasi = PstReklameKategoriLokasi.fetchExc(oidReklameKategoriLokasi);
                    } catch (DBException dbexc) {
                        excCode = dbexc.getErrorCode();
                        msgString = getSystemMessage(excCode);
                    } catch (Exception exc) {
                        msgString = getSystemMessage(I_DBExceptionInfo.UNKNOWN);
                    }
                }
                break;

            case Command.DELETE:
                if (oidReklameKategoriLokasi != 0) {
                    try {
                        long oid = PstReklameKategoriLokasi.deleteExc(oidReklameKategoriLokasi);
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
