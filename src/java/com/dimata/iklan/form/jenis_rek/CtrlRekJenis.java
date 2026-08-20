package com.dimata.iklan.form.jenis_rek;


import javax.servlet.http.*;
import com.dimata.util.*;
import com.dimata.util.lang.*;
import com.dimata.qdep.system.*;
import com.dimata.qdep.form.*;
import com.dimata.qdep.db.*;
import com.dimata.harisma.entity.masterdata.*;
import com.dimata.iklan.entity.jenis_rek.PstRekJenis;
import com.dimata.iklan.entity.jenis_rek.RekJenis;
import com.dimata.webclient.AppSetting;
import com.dimata.wpupload.entity.esptpd.PstMapping_pajak;
import com.dimata.wpupload.logoffice.log_office;

/*
Description : Controll RekJenis
Date : Mon Sep 02 2019
Author : madeWira
 */
public class CtrlRekJenis extends Control implements I_Language {

    public static int RSLT_OK = 0;
    public static int RSLT_UNKNOWN_ERROR = 1;
    public static int RSLT_EST_CODE_EXIST = 2;
    public static int RSLT_FORM_INCOMPLETE = 3;
    public static String[][] resultText = {
        {"Berhasil", "Tidak dapat diproses", "NoPerkiraan sudah ada", "Data tidak lengkap"},
        {"Succes", "Can not process", "Estimation code exist", "Data incomplete"}
    };
    private int start;
    private long resoid;
    private String msgString;
    private RekJenis entRekJenis;
    private PstRekJenis pstRekJenis;
    private FrmRekJenis frmRekJenis;
    int language = LANGUAGE_DEFAULT;

    public CtrlRekJenis(HttpServletRequest request) {
        msgString = "";
        entRekJenis = new RekJenis();
        try {
            pstRekJenis = new PstRekJenis(0);
        } catch (Exception e) {;
        }
        frmRekJenis = new FrmRekJenis(request, entRekJenis);
    }

    private String getSystemMessage(int msgCode) {
        switch (msgCode) {
            case I_DBExceptionInfo.MULTIPLE_ID:
                this.frmRekJenis.addError(frmRekJenis.FRM_FIELD_REK_JENIS_ID, resultText[language][RSLT_EST_CODE_EXIST]);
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

    public RekJenis getRekJenis() {
        return entRekJenis;
    }

    public FrmRekJenis getForm() {
        return frmRekJenis;
    }

    public String getMessage() {
        return msgString;
    }

    public int getStart() {
        return start;
    }
    
    public long getresaction(){
        return resoid;
    }

    public int action(int cmd, long oidRekJenis,long userid,String url) {
        msgString = "";
        int excCode = I_DBExceptionInfo.NO_EXCEPTION;
        int rsCode = RSLT_OK;
        switch (cmd) {
            case Command.ADD:
                break;

            case Command.SAVE:
                if (oidRekJenis != 0) {
                    try {
                        entRekJenis = PstRekJenis.fetchExc(oidRekJenis);
                    } catch (Exception exc) {
                    }
                }

                frmRekJenis.requestEntityObject(entRekJenis);

                if (frmRekJenis.errorSize() > 0) {
                    msgString = FRMMessage.getMsg(FRMMessage.MSG_INCOMPLATE);
                    return RSLT_FORM_INCOMPLETE;
                }

                if (entRekJenis.getOID() == 0) {
                    try {
                        long oid = pstRekJenis.insertExc(this.entRekJenis);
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
                        long oid = pstRekJenis.updateExc(this.entRekJenis);
                    } catch (DBException dbexc) {
                        excCode = dbexc.getErrorCode();
                        msgString = getSystemMessage(excCode);
                    } catch (Exception exc) {
                        msgString = getSystemMessage(I_DBExceptionInfo.UNKNOWN);
                    }

                }
                break;

            case Command.EDIT:
                if (oidRekJenis != 0) {
                    try {
                        entRekJenis = PstRekJenis.fetchExc(oidRekJenis);
                    } catch (DBException dbexc) {
                        excCode = dbexc.getErrorCode();
                        msgString = getSystemMessage(excCode);
                    } catch (Exception exc) {
                        msgString = getSystemMessage(I_DBExceptionInfo.UNKNOWN);
                    }
                }
                break;

            case Command.ASK:
                if (oidRekJenis != 0) {
                    try {
                        entRekJenis = PstRekJenis.fetchExc(oidRekJenis);
                    } catch (DBException dbexc) {
                        excCode = dbexc.getErrorCode();
                        msgString = getSystemMessage(excCode);
                    } catch (Exception exc) {
                        msgString = getSystemMessage(I_DBExceptionInfo.UNKNOWN);
                    }
                }
                break;

            case Command.DELETE:
                if (oidRekJenis != 0) {
                    try {
                        RekJenis entJenis = pstRekJenis.fetchExc(oidRekJenis);
                        long oid = PstRekJenis.deleteExc(oidRekJenis);
                        //log
                        log_office logSysHistory = new log_office();
                        String ditail = "Name : "+entJenis.getNama_rek_jenis()+" | Kode : "+entJenis.getKode_rek_jenis()+"";
                        String urlaction = url+""+AppSetting.MASTER_FOLDER+"/master_data/reklame-periode.jsp";
                        logSysHistory.deleteLog(entJenis.getOID(), ditail, PstRekJenis.TBL_REK_JENIS , "", urlaction, userid);
                        if (oid != 0) {
                            msgString = FRMMessage.getMessage(FRMMessage.MSG_DELETED);
                            excCode = RSLT_OK;
                            resoid = oid;
                        } else {
                            msgString = FRMMessage.getMessage(FRMMessage.ERR_DELETED);
                            excCode = RSLT_FORM_INCOMPLETE;
                            resoid = oid;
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
