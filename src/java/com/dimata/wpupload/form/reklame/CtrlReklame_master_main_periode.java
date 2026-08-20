package com.dimata.wpupload.form.reklame;


import javax.servlet.http.*;
import com.dimata.util.*;
import com.dimata.util.lang.*;
import com.dimata.qdep.system.*;
import com.dimata.qdep.form.*;
import com.dimata.qdep.db.*;
import com.dimata.harisma.entity.masterdata.*;
import com.dimata.wpupload.entity.reklame.PstReklame_master_main_periode;
import com.dimata.wpupload.entity.reklame.Reklame_master_main_periode;
import java.util.Vector;

/*
Description : Controll Reklame_master_main_periode
Date : Fri Apr 03 2020
Author : 2017132
 */
public class CtrlReklame_master_main_periode extends Control implements I_Language {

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
    private long oidRes;
    private Reklame_master_main_periode entReklame_master_main_periode;
    private PstReklame_master_main_periode pstReklame_master_main_periode;
    private FrmReklame_master_main_periode frmReklame_master_main_periode;
    int language = LANGUAGE_DEFAULT;

    public CtrlReklame_master_main_periode(HttpServletRequest request) {
        msgString = "";
        entReklame_master_main_periode = new Reklame_master_main_periode();
        try {
            pstReklame_master_main_periode = new PstReklame_master_main_periode(0);
        } catch (Exception e) {;
        }
        frmReklame_master_main_periode = new FrmReklame_master_main_periode(request, entReklame_master_main_periode);
    }

    private String getSystemMessage(int msgCode) {
        switch (msgCode) {
            case I_DBExceptionInfo.MULTIPLE_ID:
                this.frmReklame_master_main_periode.addError(frmReklame_master_main_periode.FRM_FIELD_OID_MAIN_PERIODE, resultText[language][RSLT_EST_CODE_EXIST]);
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

    public Reklame_master_main_periode getReklame_master_main_periode() {
        return entReklame_master_main_periode;
    }

    public FrmReklame_master_main_periode getForm() {
        return frmReklame_master_main_periode;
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

    public int action(int cmd, long oidReklame_master_main_periode) {
        msgString = "";
        int excCode = I_DBExceptionInfo.NO_EXCEPTION;
        int rsCode = RSLT_OK;
        switch (cmd) {
            case Command.ADD:
                break;

            case Command.SAVE:
                if (oidReklame_master_main_periode != 0) {
                    try {
                        entReklame_master_main_periode = PstReklame_master_main_periode.fetchExc(oidReklame_master_main_periode);
                    } catch (Exception exc) {
                    }
                }

                frmReklame_master_main_periode.requestEntityObject(entReklame_master_main_periode);

                if (frmReklame_master_main_periode.errorSize() > 0) {
                    msgString = FRMMessage.getMsg(FRMMessage.MSG_INCOMPLATE);
                    return RSLT_FORM_INCOMPLETE;
                }
                
                String orderBy = PstReklame_master_main_periode.fieldNames[PstReklame_master_main_periode.FLD_COUNT]+" DESC LIMIT 1";
                Vector getDescDataPeriode = PstReklame_master_main_periode.list(0, 0, "", orderBy);
                if(getDescDataPeriode.size()>0){
                    Reklame_master_main_periode entReklame_master_main_periodes = (Reklame_master_main_periode) getDescDataPeriode.get(0);
                    long count = entReklame_master_main_periodes.getCount() + 1;
                    entReklame_master_main_periode.setNama_periode("Periode "+count);
                    entReklame_master_main_periode.setCount(count);
                }

                if (entReklame_master_main_periode.getOID() == 0) {
                    long oid = 0;
                    try {
                        oid = pstReklame_master_main_periode.insertExc(this.entReklame_master_main_periode);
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
                    try {
                        long oid = pstReklame_master_main_periode.updateExc(this.entReklame_master_main_periode);
                    } catch (DBException dbexc) {
                        excCode = dbexc.getErrorCode();
                        msgString = getSystemMessage(excCode);
                    } catch (Exception exc) {
                        msgString = getSystemMessage(I_DBExceptionInfo.UNKNOWN);
                    }

                }
                break;

            case Command.EDIT:
                if (oidReklame_master_main_periode != 0) {
                    try {
                        entReklame_master_main_periode = PstReklame_master_main_periode.fetchExc(oidReklame_master_main_periode);
                    } catch (DBException dbexc) {
                        excCode = dbexc.getErrorCode();
                        msgString = getSystemMessage(excCode);
                    } catch (Exception exc) {
                        msgString = getSystemMessage(I_DBExceptionInfo.UNKNOWN);
                    }
                }
                break;

            case Command.ASK:
                if (oidReklame_master_main_periode != 0) {
                    try {
                        entReklame_master_main_periode = PstReklame_master_main_periode.fetchExc(oidReklame_master_main_periode);
                    } catch (DBException dbexc) {
                        excCode = dbexc.getErrorCode();
                        msgString = getSystemMessage(excCode);
                    } catch (Exception exc) {
                        msgString = getSystemMessage(I_DBExceptionInfo.UNKNOWN);
                    }
                }
                break;

            case Command.DELETE:
                if (oidReklame_master_main_periode != 0) {
                    long oid = 0;
                    try {
                        oid = PstReklame_master_main_periode.deleteExc(oidReklame_master_main_periode);
                        if (oid != 0) {
                            msgString = FRMMessage.getMessage(FRMMessage.MSG_DELETED);
                            excCode = RSLT_OK;
                        } else {
                            msgString = FRMMessage.getMessage(FRMMessage.ERR_DELETED);
                            excCode = RSLT_FORM_INCOMPLETE;
                        }
                        oidRes = oid;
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
