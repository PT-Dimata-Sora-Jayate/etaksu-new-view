package com.dimata.wpupload.form.reklame;


import javax.servlet.http.*;
import com.dimata.util.*;
import com.dimata.util.lang.*;
import com.dimata.qdep.system.*;
import com.dimata.qdep.form.*;
import com.dimata.qdep.db.*;
import com.dimata.harisma.entity.masterdata.*;
import com.dimata.posbo.entity.masterdata.PstUnit;
import com.dimata.webclient.AppSetting;
import com.dimata.wpupload.entity.reklame.PstReklameKategori;
import com.dimata.wpupload.entity.reklame.ReklameKategori;
import com.dimata.wpupload.logoffice.log_office;

/*
Description : Controll ReklameKategori
Date : Fri Jan 29 2021
Author : 2017-132
 */
public class CtrlReklameKategori extends Control implements I_Language {

    public static int RSLT_OK = 0;
    public static int RSLT_UNKNOWN_ERROR = 1;
    public static int RSLT_EST_CODE_EXIST = 2;
    public static int RSLT_FORM_INCOMPLETE = 3;
    public static String[][] resultText = {
        {"Berhasil", "Tidak dapat diproses", "NoPerkiraan sudah ada", "Data tidak lengkap"},
        {"Succes", "Can not process", "Estimation code exist", "Data incomplete"}
    };
    private int start;
    private long oidres;
    private String msgString;
    private ReklameKategori entReklameKategori;
    private PstReklameKategori pstReklameKategori;
    private FrmReklameKategori frmReklameKategori;
    int language = LANGUAGE_DEFAULT;

    public CtrlReklameKategori(HttpServletRequest request) {
        msgString = "";
        entReklameKategori = new ReklameKategori();
        try {
            pstReklameKategori = new PstReklameKategori(0);
        } catch (Exception e) {;
        }
        frmReklameKategori = new FrmReklameKategori(request, entReklameKategori);
    }

    private String getSystemMessage(int msgCode) {
        switch (msgCode) {
            case I_DBExceptionInfo.MULTIPLE_ID:
                this.frmReklameKategori.addError(frmReklameKategori.FRM_FIELD_ID_KATEGORI, resultText[language][RSLT_EST_CODE_EXIST]);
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
    
    public long getRes() {
        return oidres;
    }

    public int getLanguage() {
        return language;
    }

    public void setLanguage(int language) {
        this.language = language;
    }

    public ReklameKategori getReklameKategori() {
        return entReklameKategori;
    }

    public FrmReklameKategori getForm() {
        return frmReklameKategori;
    }

    public String getMessage() {
        return msgString;
    }

    public int getStart() {
        return start;
    }

    public int action(int cmd, long oidReklameKategori,long userId,String url) {
        msgString = "";
        int excCode = I_DBExceptionInfo.NO_EXCEPTION;
        int rsCode = RSLT_OK;
        switch (cmd) {
            case Command.ADD:
                break;

            case Command.SAVE:
                if (oidReklameKategori != 0) {
                    try {
                        entReklameKategori = PstReklameKategori.fetchExc(oidReklameKategori);
                    } catch (Exception exc) {
                    }
                }

                frmReklameKategori.requestEntityObject(entReklameKategori);

                if (frmReklameKategori.errorSize() > 0) {
                    msgString = FRMMessage.getMsg(FRMMessage.MSG_INCOMPLATE);
                    return RSLT_FORM_INCOMPLETE;
                }

                if (entReklameKategori.getOID() == 0) {
                    try {
                        long oid = pstReklameKategori.insertExc(this.entReklameKategori);
                        oidres = oid;
                         //log 
                        log_office logSysHistory = new log_office();
                        String ditail = "Name : "+entReklameKategori.getNama()+" | Keterangan : "+entReklameKategori.getKeterangan()+"";
                        String urlaction = url+""+AppSetting.MASTER_FOLDER+"/master_data/reklame_kategori.jsp";
                        logSysHistory.insertLog(oid, ditail, PstReklameKategori.TBL_REKLAME_KATEGORI , "", urlaction, userId);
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
                        long oid = pstReklameKategori.updateExc(this.entReklameKategori);oidres = oid;
                        oidres = oid;
                         //log 
                        log_office logSysHistory = new log_office();
                        String ditail = "Name : "+entReklameKategori.getNama()+" | Keterangan : "+entReklameKategori.getKeterangan()+"";
                        String urlaction = url+""+AppSetting.MASTER_FOLDER+"/master_data/reklame_kategori.jsp";
                        logSysHistory.updatetLog(oid, ditail, PstReklameKategori.TBL_REKLAME_KATEGORI , "", urlaction, userId);
                    } catch (DBException dbexc) {
                        excCode = dbexc.getErrorCode();
                        msgString = getSystemMessage(excCode);
                    } catch (Exception exc) {
                        msgString = getSystemMessage(I_DBExceptionInfo.UNKNOWN);
                    }

                }
                break;

            case Command.EDIT:
                if (oidReklameKategori != 0) {
                    try {
                        entReklameKategori = PstReklameKategori.fetchExc(oidReklameKategori);
                    } catch (DBException dbexc) {
                        excCode = dbexc.getErrorCode();
                        msgString = getSystemMessage(excCode);
                    } catch (Exception exc) {
                        msgString = getSystemMessage(I_DBExceptionInfo.UNKNOWN);
                    }
                }
                break;

            case Command.ASK:
                if (oidReklameKategori != 0) {
                    try {
                        entReklameKategori = PstReklameKategori.fetchExc(oidReklameKategori);
                    } catch (DBException dbexc) {
                        excCode = dbexc.getErrorCode();
                        msgString = getSystemMessage(excCode);
                    } catch (Exception exc) {
                        msgString = getSystemMessage(I_DBExceptionInfo.UNKNOWN);
                    }
                }
                break;

            case Command.DELETE:
                if (oidReklameKategori != 0) {
                    try {
                        long oid = PstReklameKategori.deleteExc(oidReklameKategori);
                        if (oid != 0) {
                            msgString = FRMMessage.getMessage(FRMMessage.MSG_DELETED);
                            excCode = RSLT_OK;
                            
                            oidres = oid;
                             //log 
                            log_office logSysHistory = new log_office();
                            String ditail = "Name : "+entReklameKategori.getNama()+" | Keterangan : "+entReklameKategori.getKeterangan()+"";
                            String urlaction = url+""+AppSetting.MASTER_FOLDER+"/master_data/reklame_kategori.jsp";
                            logSysHistory.deleteLog(oid, ditail, PstReklameKategori.TBL_REKLAME_KATEGORI , "", urlaction, userId);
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
