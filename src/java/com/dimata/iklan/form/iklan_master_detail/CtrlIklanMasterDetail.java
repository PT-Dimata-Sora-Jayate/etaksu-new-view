package com.dimata.iklan.form.iklan_master_detail;


import javax.servlet.http.*;
import com.dimata.util.*;
import com.dimata.util.lang.*;
import com.dimata.qdep.system.*;
import com.dimata.qdep.form.*;
import com.dimata.qdep.db.*;
import com.dimata.harisma.entity.masterdata.*;
import com.dimata.iklan.entity.iklan_master_detail.IklanMasterDetail;
import com.dimata.iklan.entity.iklan_master_detail.PstIklanMasterDetail;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;

/*
Description : Controll IklanMasterDetail
Date : Tue Sep 03 2019
Author : madewira
 */
public class CtrlIklanMasterDetail extends Control implements I_Language {

    public static int RSLT_OK = 0;
    public long Resoid;
    public static int RSLT_UNKNOWN_ERROR = 1;
    public static int RSLT_EST_CODE_EXIST = 2;
    public static int RSLT_FORM_INCOMPLETE = 3;
    public static String[][] resultText = {
        {"Berhasil", "Tidak dapat diproses", "NoPerkiraan sudah ada", "Data tidak lengkap"},
        {"Succes", "Can not process", "Estimation code exist", "Data incomplete"}
    };
    private int start;
    private String msgString;
    private IklanMasterDetail entIklanMasterDetail;
    private PstIklanMasterDetail pstIklanMasterDetail;
    private FrmIklanMasterDetail frmIklanMasterDetail;
    int language = LANGUAGE_DEFAULT;

    public CtrlIklanMasterDetail(HttpServletRequest request) {
        msgString = "";
        entIklanMasterDetail = new IklanMasterDetail();
        try {
            pstIklanMasterDetail = new PstIklanMasterDetail(0);
        } catch (Exception e) {;
        }
        frmIklanMasterDetail = new FrmIklanMasterDetail(request, entIklanMasterDetail);
    }

    private String getSystemMessage(int msgCode) {
        switch (msgCode) {
            case I_DBExceptionInfo.MULTIPLE_ID:
                this.frmIklanMasterDetail.addError(frmIklanMasterDetail.FRM_FIELD_REK_DETAIL_ID, resultText[language][RSLT_EST_CODE_EXIST]);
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

    public IklanMasterDetail getIklanMasterDetail() {
        return entIklanMasterDetail;
    }

    public FrmIklanMasterDetail getForm() {
        return frmIklanMasterDetail;
    }

    public String getMessage() {
        return msgString;
    }

    public int getStart() {
        return start;
    }
    
    public long getRes(){
        return Resoid;
    }

    public int action(int cmd, long oidIklanMasterDetail) {
        msgString = "";
        int excCode = I_DBExceptionInfo.NO_EXCEPTION;
        int rsCode = RSLT_OK;
        switch (cmd) {
            case Command.ADD:
                break;

            case Command.SAVE:
                if (oidIklanMasterDetail != 0) {
                    try {
                        entIklanMasterDetail = PstIklanMasterDetail.fetchExc(oidIklanMasterDetail);
                    } catch (Exception exc) {
                    }
                }
                if (oidIklanMasterDetail != 0) {
                    entIklanMasterDetail.setOID(oidIklanMasterDetail);
                }

                frmIklanMasterDetail.requestEntityObject(entIklanMasterDetail);

                if (frmIklanMasterDetail.errorSize() > 0) {
                    msgString = FRMMessage.getMsg(FRMMessage.MSG_INCOMPLATE);
                    return RSLT_FORM_INCOMPLETE;
                }

                if (entIklanMasterDetail.getOID() == 0) {
                    long oid = 0;
                    try {
                        oid = pstIklanMasterDetail.insertExc(this.entIklanMasterDetail);
                    } catch (DBException dbexc) {
                        excCode = dbexc.getErrorCode();
                        msgString = getSystemMessage(excCode);
                        return getControlMsgId(excCode);
                    } catch (Exception exc) {
                        msgString = getSystemMessage(I_DBExceptionInfo.UNKNOWN);
                        return getControlMsgId(I_DBExceptionInfo.UNKNOWN);
                    }
                    Resoid = oid;
                } else {
                    long oid = 0;
                    try {
                        oid = pstIklanMasterDetail.updateExc(this.entIklanMasterDetail);
                    } catch (DBException dbexc) {
                        excCode = dbexc.getErrorCode();
                        msgString = getSystemMessage(excCode);
                    } catch (Exception exc) {
                        msgString = getSystemMessage(I_DBExceptionInfo.UNKNOWN);
                    }
                    Resoid = oid;
                }
                break;

            case Command.EDIT:
                if (oidIklanMasterDetail != 0) {
                    try {
                        entIklanMasterDetail = PstIklanMasterDetail.fetchExc(oidIklanMasterDetail);
                    } catch (DBException dbexc) {
                        excCode = dbexc.getErrorCode();
                        msgString = getSystemMessage(excCode);
                    } catch (Exception exc) {
                        msgString = getSystemMessage(I_DBExceptionInfo.UNKNOWN);
                    }
                }
                break;

            case Command.ASK:
                if (oidIklanMasterDetail != 0) {
                    try {
                        entIklanMasterDetail = PstIklanMasterDetail.fetchExc(oidIklanMasterDetail);
                    } catch (DBException dbexc) {
                        excCode = dbexc.getErrorCode();
                        msgString = getSystemMessage(excCode);
                    } catch (Exception exc) {
                        msgString = getSystemMessage(I_DBExceptionInfo.UNKNOWN);
                    }
                }
                break;

            case Command.DELETE:
                if (oidIklanMasterDetail != 0) {
                    long oid = 0;
                    try {
                        oid = PstIklanMasterDetail.deleteExc(oidIklanMasterDetail);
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
                    Resoid = oid;
                }
                break;

            default:

        }
        return rsCode;
    }
}
