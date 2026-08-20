package com.dimata.wpupload.form.esptpd;


import javax.servlet.http.*;
import com.dimata.util.*;
import com.dimata.util.lang.*;
import com.dimata.qdep.system.*;
import com.dimata.qdep.form.*;
import com.dimata.qdep.db.*;
import com.dimata.harisma.entity.masterdata.*;
import com.dimata.wpupload.entity.esptpd.PstReklameSkpdDetail;
import com.dimata.wpupload.entity.esptpd.PstReklame_jbb;
import com.dimata.wpupload.entity.esptpd.Reklame_jbb;
import com.dimata.wpupload.logoffice.log_office;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;

/*
Description : Controll Reklame_jbb
Date : Fri Sep 06 2019
Author : madeWira
 */
public class CtrlReklame_jbb extends Control implements I_Language {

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
    private Reklame_jbb entReklame_jbb;
    private PstReklame_jbb pstReklame_jbb;
    private FrmReklame_jbb frmReklame_jbb;
    int language = LANGUAGE_DEFAULT;

    public CtrlReklame_jbb(HttpServletRequest request) {
        msgString = "";
        entReklame_jbb = new Reklame_jbb();
        try {
            pstReklame_jbb = new PstReklame_jbb(0);
        } catch (Exception e) {;
        }
        frmReklame_jbb = new FrmReklame_jbb(request, entReklame_jbb);
    }

    private String getSystemMessage(int msgCode) {
        switch (msgCode) {
            case I_DBExceptionInfo.MULTIPLE_ID:
                this.frmReklame_jbb.addError(frmReklame_jbb.FRM_FIELD_JBB_ID, resultText[language][RSLT_EST_CODE_EXIST]);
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

    public Reklame_jbb getReklame_jbb() {
        return entReklame_jbb;
    }

    public FrmReklame_jbb getForm() {
        return frmReklame_jbb;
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

    /**
     * menmabah data jbb untuk reklame
     * @param cmd
     * @param oidReklame_jbb
     * @param ActUSer
     * @return 
     */
    public int action(int cmd, long oidReklame_jbb, String ActUSer) {
        msgString = "";
        int excCode = I_DBExceptionInfo.NO_EXCEPTION;
        int rsCode = RSLT_OK;
        String DtUser[] = ActUSer.split(",");//get user action
        switch (cmd) {
            case Command.ADD:
                break;

            case Command.SAVE:
                if (oidReklame_jbb != 0) {
                    try {
                        entReklame_jbb = PstReklame_jbb.fetchExc(oidReklame_jbb);
                    } catch (Exception exc) {
                    }
                }

                frmReklame_jbb.requestEntityObject(entReklame_jbb);

                if (frmReklame_jbb.errorSize() > 0) {
                    msgString = FRMMessage.getMsg(FRMMessage.MSG_INCOMPLATE);
                    return RSLT_FORM_INCOMPLETE;
                }

                if (entReklame_jbb.getOID() == 0) {
                    //set date
                    DateFormat df = new SimpleDateFormat("dd-MM-yy HH:mm:ss");
                    Date dateobj = new Date();
                    entReklame_jbb.setJbb_tgl_setor(dateobj);
                    long oid = 0;
                    try {
                        oid = pstReklame_jbb.insertExc(this.entReklame_jbb);
                    } catch (DBException dbexc) {
                        excCode = dbexc.getErrorCode();
                        msgString = getSystemMessage(excCode);
                        return getControlMsgId(excCode);
                    } catch (Exception exc) {
                        msgString = getSystemMessage(I_DBExceptionInfo.UNKNOWN);
                        return getControlMsgId(I_DBExceptionInfo.UNKNOWN);
                    }
                    oidRes = oid;
                    
                     //log history
                    String ditail = "Jumlah Jbb="+entReklame_jbb.getJbb_setor()+"||skpd main id="+entReklame_jbb.getSkpd_main_id()+"";
                    String urlaction = "http://localhost:8081/pdam/PelaporanPajakHandler?command=1050&ActUSer="+ActUSer+"";
                    log_office logSysHistory = new log_office();
                    logSysHistory.insertLog(oid, ditail, PstReklame_jbb.TBL_REKLAME_JBB , DtUser[0], urlaction, Long.parseLong(DtUser[1]));
                    
                } else {
                    try {
                        long oid = pstReklame_jbb.updateExc(this.entReklame_jbb);
                    } catch (DBException dbexc) {
                        excCode = dbexc.getErrorCode();
                        msgString = getSystemMessage(excCode);
                    } catch (Exception exc) {
                        msgString = getSystemMessage(I_DBExceptionInfo.UNKNOWN);
                    }

                }
                break;

            case Command.EDIT:
                if (oidReklame_jbb != 0) {
                    try {
                        entReklame_jbb = PstReklame_jbb.fetchExc(oidReklame_jbb);
                    } catch (DBException dbexc) {
                        excCode = dbexc.getErrorCode();
                        msgString = getSystemMessage(excCode);
                    } catch (Exception exc) {
                        msgString = getSystemMessage(I_DBExceptionInfo.UNKNOWN);
                    }
                }
                break;

            case Command.ASK:
                if (oidReklame_jbb != 0) {
                    try {
                        entReklame_jbb = PstReklame_jbb.fetchExc(oidReklame_jbb);
                    } catch (DBException dbexc) {
                        excCode = dbexc.getErrorCode();
                        msgString = getSystemMessage(excCode);
                    } catch (Exception exc) {
                        msgString = getSystemMessage(I_DBExceptionInfo.UNKNOWN);
                    }
                }
                break;

            case Command.DELETE:
                if (oidReklame_jbb != 0) {
                    try {
                        long oid = PstReklame_jbb.deleteExc(oidReklame_jbb);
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
