package com.dimata.wpupload.form.wpnamabadan;

import com.dimata.util.*;
import com.dimata.util.lang.*;
import com.dimata.qdep.system.*;
import com.dimata.qdep.form.*;
import com.dimata.qdep.db.*;
import com.dimata.harisma.entity.masterdata.*;
import com.dimata.webclient.AppSetting;
import com.dimata.wpupload.entity.wpnamabadan.PstSubjenisusaha;
import com.dimata.wpupload.entity.wpnamabadan.Subjenisusaha;
import com.dimata.wpupload.form.wpnamabadan.FrmSubjenisusaha;
import com.dimata.wpupload.logoffice.log_office;
import javax.servlet.http.HttpServletRequest;

/*
Description : Controll Subjenisusaha
Date : Wed Jul 03 2019
Author : made wira
 */
public class CtrlSubjenisusaha extends Control implements I_Language {

    public static int RSLT_OK = 0;
    public static int RSLT_UNKNOWN_ERROR = 1;
    public static int RSLT_EST_CODE_EXIST = 2;
    public static int RSLT_FORM_INCOMPLETE = 3;
    public static String[][] resultText = {
        {"Berhasil", "Tidak dapat diproses", "NoPerkiraan sudah ada", "Data tidak lengkap"},
        {"Succes", "Can not process", "Estimation code exist", "Data incomplete"}
    };
    private int start;
    private long getoid;
    private String msgString;
    private Subjenisusaha entSubjenisusaha;
    private Subjenisusaha oldEntSubjenisusaha;
    private PstSubjenisusaha pstSubjenisusaha;
    private FrmSubjenisusaha frmSubjenisusaha;
    int language = LANGUAGE_DEFAULT;

    public CtrlSubjenisusaha(HttpServletRequest request) {
        msgString = "";
        entSubjenisusaha = new Subjenisusaha();
        try {
            pstSubjenisusaha = new PstSubjenisusaha(0);
        } catch (Exception e) {;
        }
        frmSubjenisusaha = new FrmSubjenisusaha(request, entSubjenisusaha);
    }

    private String getSystemMessage(int msgCode) {
        switch (msgCode) {
            case I_DBExceptionInfo.MULTIPLE_ID:
                this.frmSubjenisusaha.addError(frmSubjenisusaha.FRM_FIELD_NOMOR, resultText[language][RSLT_EST_CODE_EXIST]);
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
    public long getoid() {
        return getoid;
    }
    
    public int getLanguage() {
        return language;
    }

    public void setLanguage(int language) {
        this.language = language;
    }

    public Subjenisusaha getSubjenisusaha() {
        return entSubjenisusaha;
    }

    public FrmSubjenisusaha getForm() {
        return frmSubjenisusaha;
    }

    public String getMessage() {
        return msgString;
    }

    public int getStart() {
        return start;
    }

    public int action(int cmd, long oidSubjenisusaha,long userId, String url) {
        msgString = "";
        int excCode = I_DBExceptionInfo.NO_EXCEPTION;
        int rsCode = RSLT_OK;
        logAction loAction = new logAction();
        switch (cmd) {
            case Command.ADD:
                break;

            case Command.SAVE:
                if (oidSubjenisusaha != 0) {
                    try {
                        entSubjenisusaha = PstSubjenisusaha.fetchExc(oidSubjenisusaha);
                        oldEntSubjenisusaha = PstSubjenisusaha.fetchExc(oidSubjenisusaha);
                    } catch (Exception exc) {
                    }
                }

                frmSubjenisusaha.requestEntityObject(entSubjenisusaha);

                if (frmSubjenisusaha.errorSize() > 0) {
                    msgString = FRMMessage.getMsg(FRMMessage.MSG_INCOMPLATE);
                    return RSLT_FORM_INCOMPLETE;
                }

                if (entSubjenisusaha.getOID() == 0) {
                    try {
                        long oid = pstSubjenisusaha.insertExc(this.entSubjenisusaha);
                        getoid = entSubjenisusaha.getOID();
                        
                        //log
                        String urlaction = url+""+AppSetting.MASTER_FOLDER+"/master_data/sub_jenis_usaha.jsp";
                        loAction.logAction(urlaction, oid, entSubjenisusaha.getData(entSubjenisusaha), userId, PstSubjenisusaha.TBL_SUBJENISUSAHA, 1);
                    } catch (DBException dbexc) {
                        excCode = dbexc.getErrorCode();
                        msgString = getSystemMessage(excCode);
                        return getControlMsgId(excCode);
                    } catch (Exception exc) {
                        msgString = getSystemMessage(I_DBExceptionInfo.UNKNOWN);
                        return getControlMsgId(I_DBExceptionInfo.UNKNOWN);
                    }
                    msgString = "0";
                } else {
                    try {
                        long oid = pstSubjenisusaha.updateExc(this.entSubjenisusaha);
                        getoid = entSubjenisusaha.getOID();
                        
                        //log
                        String urlaction = url+""+AppSetting.MASTER_FOLDER+"/master_data/sub_jenis_usaha.jsp";
                        loAction.logAction(urlaction, oid, "FROM "+oldEntSubjenisusaha.getData(oldEntSubjenisusaha)+" TO "+entSubjenisusaha.getData(entSubjenisusaha), userId, PstSubjenisusaha.TBL_SUBJENISUSAHA, 2);
                    } catch (DBException dbexc) {
                        excCode = dbexc.getErrorCode();
                        msgString = getSystemMessage(excCode);
                    } catch (Exception exc) {
                        msgString = getSystemMessage(I_DBExceptionInfo.UNKNOWN);
                    }
                    msgString = "0";
                }
                break;

            case Command.EDIT:
                if (oidSubjenisusaha != 0) {
                    try {
                        entSubjenisusaha = PstSubjenisusaha.fetchExc(oidSubjenisusaha);
                    } catch (DBException dbexc) {
                        excCode = dbexc.getErrorCode();
                        msgString = getSystemMessage(excCode);
                    } catch (Exception exc) {
                        msgString = getSystemMessage(I_DBExceptionInfo.UNKNOWN);
                    }
                }
                break;

            case Command.ASK:
                if (oidSubjenisusaha != 0) {
                    try {
                        entSubjenisusaha = PstSubjenisusaha.fetchExc(oidSubjenisusaha);
                    } catch (DBException dbexc) {
                        excCode = dbexc.getErrorCode();
                        msgString = getSystemMessage(excCode);
                    } catch (Exception exc) {
                        msgString = getSystemMessage(I_DBExceptionInfo.UNKNOWN);
                    }
                }
                break;

            case Command.DELETE:
                if (oidSubjenisusaha != 0) {
                    try {
                        long oid = PstSubjenisusaha.deleteExc(oidSubjenisusaha);
                        if (oid != 0) {
                            msgString = "0";//FRMMessage.getMessage(FRMMessage.MSG_DELETED);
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
