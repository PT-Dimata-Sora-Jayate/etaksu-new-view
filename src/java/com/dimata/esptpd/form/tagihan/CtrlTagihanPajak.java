package com.dimata.esptpd.form.tagihan;


import javax.servlet.http.*;
import com.dimata.util.*;
import com.dimata.util.lang.*;
import com.dimata.qdep.system.*;
import com.dimata.qdep.form.*;
import com.dimata.qdep.db.*;
import com.dimata.harisma.entity.masterdata.*;
import com.dimata.esptpd.entity.tagihan.PstTagihanPajak;
import com.dimata.esptpd.entity.tagihan.TagihanPajak;

/*
Description : Controll TagihanPajak
Date : Wed Jul 15 2020
Author : 2017132
 */
public class CtrlTagihanPajak extends Control implements I_Language {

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
    private TagihanPajak entTagihanPajak;
    private PstTagihanPajak pstTagihanPajak;
    private FrmTagihanPajak frmTagihanPajak;
    int language = LANGUAGE_DEFAULT;

    public CtrlTagihanPajak(HttpServletRequest request) {
        msgString = "";
        entTagihanPajak = new TagihanPajak();
        try {
            pstTagihanPajak = new PstTagihanPajak(0);
        } catch (Exception e) {;
        }
        frmTagihanPajak = new FrmTagihanPajak(request, entTagihanPajak);
    }

    private String getSystemMessage(int msgCode) {
        switch (msgCode) {
            case I_DBExceptionInfo.MULTIPLE_ID:
                this.frmTagihanPajak.addError(frmTagihanPajak.FRM_FIELD_NO, resultText[language][RSLT_EST_CODE_EXIST]);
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

    public TagihanPajak getTagihanPajak() {
        return entTagihanPajak;
    }

    public FrmTagihanPajak getForm() {
        return frmTagihanPajak;
    }

    public String getMessage() {
        return msgString;
    }

    public int getStart() {
        return start;
    }

    public int action(int cmd, long oidTagihanPajak) {
        msgString = "";
        int excCode = I_DBExceptionInfo.NO_EXCEPTION;
        int rsCode = RSLT_OK;
        switch (cmd) {
            case Command.ADD:
                break;

            case Command.SAVE:
                if (oidTagihanPajak != 0) {
                    try {
                        entTagihanPajak = PstTagihanPajak.fetchExc(oidTagihanPajak);
                    } catch (Exception exc) {
                    }
                }

                frmTagihanPajak.requestEntityObject(entTagihanPajak);

                if (frmTagihanPajak.errorSize() > 0) {
                    msgString = FRMMessage.getMsg(FRMMessage.MSG_INCOMPLATE);
                    return RSLT_FORM_INCOMPLETE;
                }

                if (entTagihanPajak.getOID() == 0) {
                    try {
                        long oid = pstTagihanPajak.insertExc(this.entTagihanPajak);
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
                        long oid = pstTagihanPajak.updateExc(this.entTagihanPajak);
                    } catch (DBException dbexc) {
                        excCode = dbexc.getErrorCode();
                        msgString = getSystemMessage(excCode);
                    } catch (Exception exc) {
                        msgString = getSystemMessage(I_DBExceptionInfo.UNKNOWN);
                    }

                }
                break;

            case Command.EDIT:
                if (oidTagihanPajak != 0) {
                    try {
                        entTagihanPajak = PstTagihanPajak.fetchExc(oidTagihanPajak);
                    } catch (DBException dbexc) {
                        excCode = dbexc.getErrorCode();
                        msgString = getSystemMessage(excCode);
                    } catch (Exception exc) {
                        msgString = getSystemMessage(I_DBExceptionInfo.UNKNOWN);
                    }
                }
                break;

            case Command.ASK:
                if (oidTagihanPajak != 0) {
                    try {
                        entTagihanPajak = PstTagihanPajak.fetchExc(oidTagihanPajak);
                    } catch (DBException dbexc) {
                        excCode = dbexc.getErrorCode();
                        msgString = getSystemMessage(excCode);
                    } catch (Exception exc) {
                        msgString = getSystemMessage(I_DBExceptionInfo.UNKNOWN);
                    }
                }
                break;

            case Command.DELETE:
                if (oidTagihanPajak != 0) {
                    try {
                        long oid = PstTagihanPajak.deleteExc(oidTagihanPajak);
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
