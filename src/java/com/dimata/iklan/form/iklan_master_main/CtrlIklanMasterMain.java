package com.dimata.iklan.form.iklan_master_main;


import javax.servlet.http.*;
import com.dimata.util.*;
import com.dimata.util.lang.*;
import com.dimata.qdep.system.*;
import com.dimata.qdep.form.*;
import com.dimata.qdep.db.*;
import com.dimata.harisma.entity.masterdata.*;
import com.dimata.iklan.entity.iklan_master_main.IklanMasterMain;
import com.dimata.iklan.entity.iklan_master_main.PstIklanMasterMain;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;

/*
Description : Controll IklanMasterMain
Date : Tue Sep 03 2019
Author : madewira
 */
public class CtrlIklanMasterMain extends Control implements I_Language {

    public static int RSLT_OK = 0;
    public static int RSLT_UNKNOWN_ERROR = 1;
    public static int RSLT_EST_CODE_EXIST = 2;
    public static int RSLT_FORM_INCOMPLETE = 3;
    public static String[][] resultText = {
        {"Berhasil", "Tidak dapat diproses", "NoPerkiraan sudah ada", "Data tidak lengkap"},
        {"Succes", "Can not process", "Estimation code exist", "Data incomplete"}
    };
    private int start;
    private long oidRes;
    private String msgString;
    private IklanMasterMain entIklanMasterMain;
    private PstIklanMasterMain pstIklanMasterMain;
    private FrmIklanMasterMain frmIklanMasterMain;
    int language = LANGUAGE_DEFAULT;

    public CtrlIklanMasterMain(HttpServletRequest request) {
        msgString = "";
        entIklanMasterMain = new IklanMasterMain();
        try {
            pstIklanMasterMain = new PstIklanMasterMain(0);
        } catch (Exception e) {;
        }
        frmIklanMasterMain = new FrmIklanMasterMain(request, entIklanMasterMain);
    }

    private String getSystemMessage(int msgCode) {
        switch (msgCode) {
            case I_DBExceptionInfo.MULTIPLE_ID:
                this.frmIklanMasterMain.addError(frmIklanMasterMain.FRM_FIELD_REK_MAIN_ID, resultText[language][RSLT_EST_CODE_EXIST]);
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

    public IklanMasterMain getIklanMasterMain() {
        return entIklanMasterMain;
    }

    public FrmIklanMasterMain getForm() {
        return frmIklanMasterMain;
    }

    public String getMessage() {
        return msgString;
    }

    public int getStart() {
        return start;
    }
    
    public long getRes() {
        return oidRes;
    }

    public int action(int cmd, long oidIklanMasterMain,HttpServletRequest request) {
        msgString = "";
        int excCode = I_DBExceptionInfo.NO_EXCEPTION;
        int rsCode = RSLT_OK;
        switch (cmd) {
            case Command.ADD:
                break;

            case Command.SAVE:
                if (oidIklanMasterMain != 0) {
                    try {
                        entIklanMasterMain = PstIklanMasterMain.fetchExc(oidIklanMasterMain);
                        entIklanMasterMain.setOID(oidIklanMasterMain);
                    } catch (Exception exc) {
                    }
                }
                if (oidIklanMasterMain != 0) {
                    entIklanMasterMain.setOID(oidIklanMasterMain);
                }
                //set date
                DateFormat df = new SimpleDateFormat("dd-MM-yy HH:mm:ss");
                Date dateobj = new Date();

                frmIklanMasterMain.requestEntityObject1(entIklanMasterMain,request);
                entIklanMasterMain.setReg_date(dateobj);
                entIklanMasterMain.setEdit_date(dateobj);

                if (frmIklanMasterMain.errorSize() > 0) {
                    msgString = FRMMessage.getMsg(FRMMessage.MSG_INCOMPLATE);
                    return RSLT_FORM_INCOMPLETE;
                }

                if (entIklanMasterMain.getOID() == 0) {
                    long oid = 0;
                    try {
                        oid = pstIklanMasterMain.insertExc(this.entIklanMasterMain);
                    } catch (DBException dbexc) {
                        excCode = dbexc.getErrorCode();
                        msgString = getSystemMessage(excCode);
                        return getControlMsgId(excCode);
                    } catch (Exception exc) {
                        msgString = getSystemMessage(I_DBExceptionInfo.UNKNOWN);
                        return getControlMsgId(I_DBExceptionInfo.UNKNOWN);
                    }
                    oidRes = oid;
                } else {
                    long oid = 0;
                    try {
                        oid = pstIklanMasterMain.updateExcs(this.entIklanMasterMain);
                    } catch (DBException dbexc) {
                        excCode = dbexc.getErrorCode();
                        msgString = getSystemMessage(excCode);
                    } catch (Exception exc) {
                        msgString = getSystemMessage(I_DBExceptionInfo.UNKNOWN);
                    }
                    oidRes = oid;
                }
                break;

            case Command.EDIT:
                if (oidIklanMasterMain != 0) {
                    try {
                        entIklanMasterMain = PstIklanMasterMain.fetchExc(oidIklanMasterMain);
                    } catch (DBException dbexc) {
                        excCode = dbexc.getErrorCode();
                        msgString = getSystemMessage(excCode);
                    } catch (Exception exc) {
                        msgString = getSystemMessage(I_DBExceptionInfo.UNKNOWN);
                    }
                }
                break;

            case Command.ASK:
                if (oidIklanMasterMain != 0) {
                    try {
                        entIklanMasterMain = PstIklanMasterMain.fetchExc(oidIklanMasterMain);
                    } catch (DBException dbexc) {
                        excCode = dbexc.getErrorCode();
                        msgString = getSystemMessage(excCode);
                    } catch (Exception exc) {
                        msgString = getSystemMessage(I_DBExceptionInfo.UNKNOWN);
                    }
                }
                break;

            case Command.DELETE:
                if (oidIklanMasterMain != 0) {
                    long oid = 0;
                    try {
                        oid = PstIklanMasterMain.deleteExc(oidIklanMasterMain);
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
                    oidRes = oid;
                }
                break;

            default:

        }
        return rsCode;
    }
}
