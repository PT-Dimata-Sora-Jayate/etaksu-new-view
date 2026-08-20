package com.dimata.wpupload.form.esptpd;


import javax.servlet.http.*;
import com.dimata.util.*;
import com.dimata.util.lang.*;
import com.dimata.qdep.system.*;
import com.dimata.qdep.form.*;
import com.dimata.qdep.db.*;
import com.dimata.harisma.entity.masterdata.*;
import com.dimata.wpupload.entity.esptpd.PstReklameSkpdDetail;
import com.dimata.wpupload.entity.esptpd.PstReklameSkpdMain;
import com.dimata.wpupload.entity.esptpd.ReklameSkpdDetail;
import com.dimata.wpupload.logoffice.log_office;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;

/*
Description : Controll ReklameSkpdDetail
Date : Fri Sep 06 2019
Author : madeWira
 */
public class CtrlReklameSkpdDetail extends Control implements I_Language {

    public static int RSLT_OK = 0;
    public static int RSLT_UNKNOWN_ERROR = 1;
    public static int RSLT_EST_CODE_EXIST = 2;
    public static int RSLT_FORM_INCOMPLETE = 3;
    public static String[][] resultText = {
        {"Berhasil", "Tidak dapat diproses", "NoPerkiraan sudah ada", "Data tidak lengkap"},
        {"Succes", "Can not process", "Estimation code exist", "Data incomplete"}
    };
    private int start;
    private long OidDetail;
    private String msgString;
    private ReklameSkpdDetail entReklameSkpdDetail;
    private PstReklameSkpdDetail pstReklameSkpdDetail;
    private FrmReklameSkpdDetail frmReklameSkpdDetail;
    int language = LANGUAGE_DEFAULT;

    public CtrlReklameSkpdDetail(HttpServletRequest request) {
        msgString = "";
        entReklameSkpdDetail = new ReklameSkpdDetail();
        try {
            pstReklameSkpdDetail = new PstReklameSkpdDetail(0);
        } catch (Exception e) {;
        }
        frmReklameSkpdDetail = new FrmReklameSkpdDetail(request, entReklameSkpdDetail);
    }

    private String getSystemMessage(int msgCode) {
        switch (msgCode) {
            case I_DBExceptionInfo.MULTIPLE_ID:
                this.frmReklameSkpdDetail.addError(frmReklameSkpdDetail.FRM_FIELD_SKPD_DETAIL_ID, resultText[language][RSLT_EST_CODE_EXIST]);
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

    public ReklameSkpdDetail getReklameSkpdDetail() {
        return entReklameSkpdDetail;
    }

    public FrmReklameSkpdDetail getForm() {
        return frmReklameSkpdDetail;
    }

    public String getMessage() {
        return msgString;
    }

    public int getStart() {
        return start;
    }
    
    public long getOidDetail(){
        return OidDetail;
    }

    /**
     * melakukan penambhan data detail reklame
     * @param cmd
     * @param oidReklameSkpdDetail
     * @param ActUSer
     * @return 
     */
    public int action(int cmd, long oidReklameSkpdDetail, String ActUSer) {
        msgString = "";
        int excCode = I_DBExceptionInfo.NO_EXCEPTION;
        int rsCode = RSLT_OK;
        String DtUser[] = ActUSer.split(",");//get user action
        switch (cmd) {
            case Command.ADD:
                break;

            case Command.SAVE:
                if (oidReklameSkpdDetail != 0) {
                    try {
                        entReklameSkpdDetail = PstReklameSkpdDetail.fetchExc(oidReklameSkpdDetail);
                    } catch (Exception exc) {
                    }
                }

                //set date
                DateFormat df = new SimpleDateFormat("dd-MM-yy HH:mm:ss");
                Date dateobj = new Date();
                frmReklameSkpdDetail.requestEntityObject(entReklameSkpdDetail);
                entReklameSkpdDetail.setReg_date(dateobj);
                entReklameSkpdDetail.setEdit_date(dateobj);
                
                if (frmReklameSkpdDetail.errorSize() > 0) {
                    msgString = FRMMessage.getMsg(FRMMessage.MSG_INCOMPLATE);
                    return RSLT_FORM_INCOMPLETE;
                }

                if (entReklameSkpdDetail.getOID() == 0) {
                    long oid = 0;
                    try {
                        oid = pstReklameSkpdDetail.insertExc(this.entReklameSkpdDetail);
                    } catch (DBException dbexc) {
                        excCode = dbexc.getErrorCode();
                        msgString = getSystemMessage(excCode);
                        return getControlMsgId(excCode);
                    } catch (Exception exc) {
                        msgString = getSystemMessage(I_DBExceptionInfo.UNKNOWN);
                        return getControlMsgId(I_DBExceptionInfo.UNKNOWN);
                    }
                    OidDetail = oid;
                     //log history
                    String ditail = "skpd main id="+entReklameSkpdDetail.getSkpd_main_id()+"||Jenis Reklame="+entReklameSkpdDetail.getRek_jenis_id()+"||P.rek="+entReklameSkpdDetail.getPanjang()+""
                            + "L.Rek="+entReklameSkpdDetail.getLebar()+"||S.Rek="+entReklameSkpdDetail.getSisi()+"||J.Rek="+entReklameSkpdDetail.getJumlah()+"||Total Bayar="+entReklameSkpdDetail.getTotal()+"";
                    String urlaction = "http://localhost:8081/pdam//PelaporanPajakHandler?command=1047&ActUSer="+ActUSer+"";
                    log_office logSysHistory = new log_office();
                    logSysHistory.insertLog(oid, ditail, PstReklameSkpdDetail.TBL_REKLAME_SKPD_DETAIL , DtUser[0], urlaction, Long.parseLong(DtUser[1]));
                    
                } else {
                    try {
                        long oid = pstReklameSkpdDetail.updateExc(this.entReklameSkpdDetail);
                    } catch (DBException dbexc) {
                        excCode = dbexc.getErrorCode();
                        msgString = getSystemMessage(excCode);
                    } catch (Exception exc) {
                        msgString = getSystemMessage(I_DBExceptionInfo.UNKNOWN);
                    }

                }
                break;

            case Command.EDIT:
                if (oidReklameSkpdDetail != 0) {
                    try {
                        entReklameSkpdDetail = PstReklameSkpdDetail.fetchExc(oidReklameSkpdDetail);
                    } catch (DBException dbexc) {
                        excCode = dbexc.getErrorCode();
                        msgString = getSystemMessage(excCode);
                    } catch (Exception exc) {
                        msgString = getSystemMessage(I_DBExceptionInfo.UNKNOWN);
                    }
                }
                break;

            case Command.ASK:
                if (oidReklameSkpdDetail != 0) {
                    try {
                        entReklameSkpdDetail = PstReklameSkpdDetail.fetchExc(oidReklameSkpdDetail);
                    } catch (DBException dbexc) {
                        excCode = dbexc.getErrorCode();
                        msgString = getSystemMessage(excCode);
                    } catch (Exception exc) {
                        msgString = getSystemMessage(I_DBExceptionInfo.UNKNOWN);
                    }
                }
                break;

            case Command.DELETE:
                if (oidReklameSkpdDetail != 0) {
                    try {
                        long oid = PstReklameSkpdDetail.deleteExc(oidReklameSkpdDetail);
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
