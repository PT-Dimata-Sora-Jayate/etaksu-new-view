/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.dimata.wponline.form.abt;

import com.dimata.qdep.db.DBException;
import com.dimata.qdep.form.Control;
import com.dimata.qdep.form.FRMMessage;
import com.dimata.qdep.system.I_DBExceptionInfo;
import com.dimata.util.Command;
import com.dimata.util.lang.I_Language;
import com.dimata.wponline.entity.abt.ABTMasterDetail;
import com.dimata.wponline.entity.abt.PstABTMasterDetail;
import javax.servlet.http.HttpServletRequest;

/**
 *
 * @author ESC
 */
public class CtrlABTMasterDetail extends Control implements I_Language {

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
    private ABTMasterDetail entABTMasterDetail;
    private PstABTMasterDetail pstABTMasterDetail;
    private FrmABTMasterDetail frmABTMasterDetail;
    int language = LANGUAGE_DEFAULT;

    public CtrlABTMasterDetail(HttpServletRequest request) {
        msgString = "";
        entABTMasterDetail = new ABTMasterDetail();
        try {
            pstABTMasterDetail = new PstABTMasterDetail(0);
        } catch (Exception e) {;
        }
        frmABTMasterDetail = new FrmABTMasterDetail(request, entABTMasterDetail);
    }

    private String getSystemMessage(int msgCode) {
        switch (msgCode) {
            case I_DBExceptionInfo.MULTIPLE_ID:
                this.frmABTMasterDetail.addError(frmABTMasterDetail.FRM_FIELD_ABT_DETAIL_ID, resultText[language][RSLT_EST_CODE_EXIST]);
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

    public ABTMasterDetail getABTMasterDetail() {
        return entABTMasterDetail;
    }

    public FrmABTMasterDetail getForm() {
        return frmABTMasterDetail;
    }

    public String getMessage() {
        return msgString;
    }

    public int getStart() {
        return start;
    }

    public int action(int cmd, long oidABTMasterDetail) {
        msgString = "";
        int excCode = I_DBExceptionInfo.NO_EXCEPTION;
        int rsCode = RSLT_OK;
        switch (cmd) {
            case Command.ADD:
                break;

            case Command.SAVE:
                if (oidABTMasterDetail != 0) {
                    try {
                        entABTMasterDetail = PstABTMasterDetail.fetchExc(oidABTMasterDetail);
                    } catch (Exception exc) {
                    }
                }

                frmABTMasterDetail.requestEntityObject(entABTMasterDetail);

                if (frmABTMasterDetail.errorSize() > 0) {
                    msgString = FRMMessage.getMsg(FRMMessage.MSG_INCOMPLATE);
                    return RSLT_FORM_INCOMPLETE;
                }

                if (entABTMasterDetail.getOID() == 0) {
                    try {
                        long oid = pstABTMasterDetail.insertExc(this.entABTMasterDetail);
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
                        long oid = pstABTMasterDetail.updateExc(this.entABTMasterDetail);
                    } catch (DBException dbexc) {
                        excCode = dbexc.getErrorCode();
                        msgString = getSystemMessage(excCode);
                    } catch (Exception exc) {
                        msgString = getSystemMessage(I_DBExceptionInfo.UNKNOWN);
                    }

                }
                break;

            case Command.EDIT:
                if (oidABTMasterDetail != 0) {
                    try {
                        entABTMasterDetail = PstABTMasterDetail.fetchExc(oidABTMasterDetail);
                    } catch (DBException dbexc) {
                        excCode = dbexc.getErrorCode();
                        msgString = getSystemMessage(excCode);
                    } catch (Exception exc) {
                        msgString = getSystemMessage(I_DBExceptionInfo.UNKNOWN);
                    }
                }
                break;

            case Command.ASK:
                if (oidABTMasterDetail != 0) {
                    try {
                        entABTMasterDetail = PstABTMasterDetail.fetchExc(oidABTMasterDetail);
                    } catch (DBException dbexc) {
                        excCode = dbexc.getErrorCode();
                        msgString = getSystemMessage(excCode);
                    } catch (Exception exc) {
                        msgString = getSystemMessage(I_DBExceptionInfo.UNKNOWN);
                    }
                }
                break;

            case Command.DELETE:
                if (oidABTMasterDetail != 0) {
                    try {
                        long oid = PstABTMasterDetail.deleteExc(oidABTMasterDetail);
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
