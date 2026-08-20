package com.dimata.iklan.form.periode_rek;

import javax.servlet.http.*;
import com.dimata.util.*;
import com.dimata.util.lang.*;
import com.dimata.qdep.system.*;
import com.dimata.qdep.form.*;
import com.dimata.qdep.db.*;
import com.dimata.harisma.entity.masterdata.*;
import com.dimata.iklan.entity.periode_rek.PstRekPeriode;
import com.dimata.iklan.entity.periode_rek.RekPeriode;
import com.dimata.webclient.AppSetting;
import com.dimata.wpupload.entity.esptpd.PstMapping_pajak;
import com.dimata.wpupload.logoffice.log_office;

/*
Description : Controll RekPeriode
Date : Mon Sep 02 2019
Author : madeWira
 */
public class CtrlRekPeriode extends Control implements I_Language {

    public static int RSLT_OK = 0;
    public static int RSLT_UNKNOWN_ERROR = 1;
    public static int RSLT_EST_CODE_EXIST = 2;
    public static int RSLT_FORM_INCOMPLETE = 3;
    public static String[][] resultText = {
        {"Berhasil", "Tidak dapat diproses", "NoPerkiraan sudah ada", "Data tidak lengkap"},
        {"Succes", "Can not process", "Estimation code exist", "Data incomplete"}
    };
    private int start;
    private long Rsoid;
    private String msgString;
    private RekPeriode entRekPeriode;
    private PstRekPeriode pstRekPeriode;
    private FrmRekPeriode frmRekPeriode;
    int language = LANGUAGE_DEFAULT;

    public CtrlRekPeriode(HttpServletRequest request) {
        msgString = "";
        entRekPeriode = new RekPeriode();
        try {
            pstRekPeriode = new PstRekPeriode(0);
        } catch (Exception e) {;
        }
        frmRekPeriode = new FrmRekPeriode(request, entRekPeriode);
    }

    private String getSystemMessage(int msgCode) {
        switch (msgCode) {
            case I_DBExceptionInfo.MULTIPLE_ID:
                this.frmRekPeriode.addError(frmRekPeriode.FRM_FIELD_KODE_REK_PERIODE, resultText[language][RSLT_EST_CODE_EXIST]);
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

    public RekPeriode getRekPeriode() {
        return entRekPeriode;
    }

    public FrmRekPeriode getForm() {
        return frmRekPeriode;
    }

    public String getMessage() {
        return msgString;
    }

    public int getStart() {
        return start;
    }
    
     public long getresaction() {
        return Rsoid;
    }

    public int action(int cmd, long oidRekPeriode,long userid,String url) {
        msgString = "";
        int excCode = I_DBExceptionInfo.NO_EXCEPTION;
        int rsCode = RSLT_OK;
        switch (cmd) {
            case Command.ADD:
                break;

            case Command.SAVE:
                if (oidRekPeriode != 0) {
                    try {
                        entRekPeriode = PstRekPeriode.fetchExc(oidRekPeriode);
                    } catch (Exception exc) {
                    }
                }

                frmRekPeriode.requestEntityObject(entRekPeriode);

                if (frmRekPeriode.errorSize() > 0) {
                    msgString = FRMMessage.getMsg(FRMMessage.MSG_INCOMPLATE);
                    return RSLT_FORM_INCOMPLETE;
                }

                if (entRekPeriode.getOID() == 0) {
                    try {
                        long oid = pstRekPeriode.insertExc(this.entRekPeriode);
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
                        long oid = pstRekPeriode.updateExc(this.entRekPeriode);
                    } catch (DBException dbexc) {
                        excCode = dbexc.getErrorCode();
                        msgString = getSystemMessage(excCode);
                    } catch (Exception exc) {
                        msgString = getSystemMessage(I_DBExceptionInfo.UNKNOWN);
                    }

                }
                break;

            case Command.EDIT:
                if (oidRekPeriode != 0) {
                    try {
                        entRekPeriode = PstRekPeriode.fetchExc(oidRekPeriode);
                    } catch (DBException dbexc) {
                        excCode = dbexc.getErrorCode();
                        msgString = getSystemMessage(excCode);
                    } catch (Exception exc) {
                        msgString = getSystemMessage(I_DBExceptionInfo.UNKNOWN);
                    }
                }
                break;

            case Command.ASK:
                if (oidRekPeriode != 0) {
                    try {
                        entRekPeriode = PstRekPeriode.fetchExc(oidRekPeriode);
                    } catch (DBException dbexc) {
                        excCode = dbexc.getErrorCode();
                        msgString = getSystemMessage(excCode);
                    } catch (Exception exc) {
                        msgString = getSystemMessage(I_DBExceptionInfo.UNKNOWN);
                    }
                }
                break;

            case Command.DELETE:
                if (oidRekPeriode != 0) {
                    try {
                        entRekPeriode = pstRekPeriode.fetchExc(oidRekPeriode);
                        long oid = PstRekPeriode.deleteExc(oidRekPeriode);
                        
                        //log
                        log_office logSysHistory = new log_office();
                        String ditail = "Name : "+entRekPeriode.getName_rek_periode()+" | Kode : "+entRekPeriode.getKode_rek_periode()+"";
                        String urlaction = url+""+AppSetting.MASTER_FOLDER+"/master_data/reklame-periode.jsp";
                        logSysHistory.deleteLog(entRekPeriode.getOID(), ditail, PstRekPeriode.TBL_REK_PERIODE , "", urlaction, userid);
                        if (oid != 0) {
                            msgString = FRMMessage.getMessage(FRMMessage.MSG_DELETED);
                            excCode = RSLT_OK;
                            Rsoid = oid;
                        } else {
                            msgString = FRMMessage.getMessage(FRMMessage.ERR_DELETED);
                            excCode = RSLT_FORM_INCOMPLETE;
                            Rsoid = oid;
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
