package com.dimata.wponline.form.abt;

import javax.servlet.http.*;
import com.dimata.util.*;
import com.dimata.util.lang.*;
import com.dimata.qdep.system.*;
import com.dimata.qdep.form.*;
import com.dimata.qdep.db.*;
import com.dimata.harisma.entity.masterdata.*;
import com.dimata.wponline.entity.abt.AbtMasterMain;
import com.dimata.wponline.entity.abt.PstAbtMasterMain;

/*
Description : Controll AbtMasterMain
Date : Wed Aug 07 2019
Author : made Wira
 */
public class CtrlAbtMasterMain extends Control implements I_Language {

    public static int RSLT_OK = 0;
    public static int RSLT_UNKNOWN_ERROR = 1;
    public static int RSLT_EST_CODE_EXIST = 2;
    public static int RSLT_FORM_INCOMPLETE = 3;
    public static String[][] resultText = {
        {"Berhasil", "Tidak dapat diproses", "NoPerkiraan sudah ada", "Data tidak lengkap"},
        {"Succes", "Can not process", "Estimation code exist", "Data incomplete"}
    };
    private int start;
    private long oidabtmain;
    private String msgString;
    private AbtMasterMain entAbtMasterMain;
    private PstAbtMasterMain pstAbtMasterMain;
    private FrmAbtMasterMain frmAbtMasterMain;
    int language = LANGUAGE_DEFAULT;

    public CtrlAbtMasterMain(HttpServletRequest request) {
        msgString = "";
        entAbtMasterMain = new AbtMasterMain();
        try {
            pstAbtMasterMain = new PstAbtMasterMain(0);
        } catch (Exception e) {;
        }
        frmAbtMasterMain = new FrmAbtMasterMain(request, entAbtMasterMain);
    }

    private String getSystemMessage(int msgCode) {
        switch (msgCode) {
            case I_DBExceptionInfo.MULTIPLE_ID:
                this.frmAbtMasterMain.addError(frmAbtMasterMain.FRM_FIELD_ABT_ID, resultText[language][RSLT_EST_CODE_EXIST]);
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

    public AbtMasterMain getAbtMasterMain() {
        return entAbtMasterMain;
    }

    public FrmAbtMasterMain getForm() {
        return frmAbtMasterMain;
    }

    public String getMessage() {
        return msgString;
    }

    public int getStart() {
        return start;
    }

    public long getoidabtmain() {
        return oidabtmain;
    }

    public int action(int cmd, long oidAbtMasterMain, HttpServletRequest request,int typeres) {
        msgString = "";
        int excCode = I_DBExceptionInfo.NO_EXCEPTION;
        int rsCode = RSLT_OK;
        switch (cmd) {
            case Command.ADD:
                break;

            case Command.SAVE:
                if (oidAbtMasterMain != 0) {
                    try {
                        entAbtMasterMain = PstAbtMasterMain.fetchExc(oidAbtMasterMain);
                    } catch (Exception exc) {
                    }
                }

                frmAbtMasterMain.requestEntityObject(entAbtMasterMain, request);
                entAbtMasterMain.setEND_DATE(entAbtMasterMain.getSTART_DATE());
                //set start and end range
                if(typeres == 1){entAbtMasterMain.setABT_JANGKAUAN(99);}
                entAbtMasterMain.setRANGE_START(0);
                entAbtMasterMain.setRANGE_END(0);
                entAbtMasterMain.setpARENT_ABT(0);

                if (frmAbtMasterMain.errorSize() > 0) {
                    msgString = FRMMessage.getMsg(FRMMessage.MSG_INCOMPLATE);
                    return RSLT_FORM_INCOMPLETE;
                }

                if (entAbtMasterMain.getOID() == 0) {
                    try {
                        oidabtmain = pstAbtMasterMain.insertExc(this.entAbtMasterMain);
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
                        long oid = pstAbtMasterMain.updateExc(this.entAbtMasterMain);
                    } catch (DBException dbexc) {
                        excCode = dbexc.getErrorCode();
                        msgString = getSystemMessage(excCode);
                    } catch (Exception exc) {
                        msgString = getSystemMessage(I_DBExceptionInfo.UNKNOWN);
                    }

                }
                break;

            case Command.EDIT:
                if (oidAbtMasterMain != 0) {
                    try {
                        entAbtMasterMain = PstAbtMasterMain.fetchExc(oidAbtMasterMain);
                    } catch (DBException dbexc) {
                        excCode = dbexc.getErrorCode();
                        msgString = getSystemMessage(excCode);
                    } catch (Exception exc) {
                        msgString = getSystemMessage(I_DBExceptionInfo.UNKNOWN);
                    }
                }
                break;

            case Command.ASK:
                if (oidAbtMasterMain != 0) {
                    try {
                        entAbtMasterMain = PstAbtMasterMain.fetchExc(oidAbtMasterMain);
                    } catch (DBException dbexc) {
                        excCode = dbexc.getErrorCode();
                        msgString = getSystemMessage(excCode);
                    } catch (Exception exc) {
                        msgString = getSystemMessage(I_DBExceptionInfo.UNKNOWN);
                    }
                }
                break;

            case Command.DELETE:
                if (oidAbtMasterMain != 0) {
                    try {
                        long oid = PstAbtMasterMain.deleteExc(oidAbtMasterMain);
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
