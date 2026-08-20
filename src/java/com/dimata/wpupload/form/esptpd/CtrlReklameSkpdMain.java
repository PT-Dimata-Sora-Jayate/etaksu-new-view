package com.dimata.wpupload.form.esptpd;


import javax.servlet.http.*;
import com.dimata.util.*;
import com.dimata.util.lang.*;
import com.dimata.qdep.system.*;
import com.dimata.qdep.form.*;
import com.dimata.qdep.db.*;
import com.dimata.harisma.entity.masterdata.*;
import com.dimata.wpupload.entity.esptpd.PstReklameSkpdMain;
import com.dimata.wpupload.entity.esptpd.ReklameSkpdMain;
import com.dimata.wpupload.logoffice.log_office;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Vector;

/*
Description : Controll ReklameSkpdMain
Date : Fri Sep 06 2019
Author : madewira
 */
public class CtrlReklameSkpdMain extends Control implements I_Language {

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
    private ReklameSkpdMain entReklameSkpdMain;
    private PstReklameSkpdMain pstReklameSkpdMain;
    private FrmReklameSkpdMain frmReklameSkpdMain;
    int language = LANGUAGE_DEFAULT;

    public CtrlReklameSkpdMain(HttpServletRequest request) {
        msgString = "";
        entReklameSkpdMain = new ReklameSkpdMain();
        try {
            pstReklameSkpdMain = new PstReklameSkpdMain(0);
        } catch (Exception e) {;
        }
        frmReklameSkpdMain = new FrmReklameSkpdMain(request, entReklameSkpdMain);
    }

    private String getSystemMessage(int msgCode) {
        switch (msgCode) {
            case I_DBExceptionInfo.MULTIPLE_ID:
                this.frmReklameSkpdMain.addError(frmReklameSkpdMain.FRM_FIELD_SKPD_MAIN_ID, resultText[language][RSLT_EST_CODE_EXIST]);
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

    public ReklameSkpdMain getReklameSkpdMain() {
        return entReklameSkpdMain;
    }

    public FrmReklameSkpdMain getForm() {
        return frmReklameSkpdMain;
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
    
    public int action(int cmd, long oidReklameSkpdMain,long kodeSkpd,HttpServletRequest request,String ActUSer) {
        msgString = "";
        int excCode = I_DBExceptionInfo.NO_EXCEPTION;
        int rsCode = RSLT_OK;
        String DtUser[] = ActUSer.split(",");//get user action
        switch (cmd) {
            case Command.ADD:
                break;

            case Command.SAVE:
                if (oidReklameSkpdMain != 0) {
                    try {
                        entReklameSkpdMain = PstReklameSkpdMain.fetchExc(oidReklameSkpdMain);
                    } catch (Exception exc) {
                    }
                }

                frmReklameSkpdMain.requestEntityObject(entReklameSkpdMain,request);
                
                //generate nomer pajak
                int noWp = FRMQueryString.requestInt(request,FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_NOMER_PAJAK]);
                if(noWp !=0){
                    entReklameSkpdMain.setNomer_pajak(noWp);
                }else{
                    ReklameSkpdMain reeEntReklameSkpdMain = new ReklameSkpdMain();
                    String wrNomerPajak = PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_NOMER_PAJAK]+" DESC LIMIT 1";
                    Vector nomerPajak = PstReklameSkpdMain.list(0, 0, "", wrNomerPajak);
                    if(nomerPajak.size()>0 && entReklameSkpdMain.getJenis_permohonan() != 2){
                        reeEntReklameSkpdMain = (ReklameSkpdMain) nomerPajak.get(0);
                        long serialNoPajak = reeEntReklameSkpdMain.getNomer_pajak() + 1;
                        entReklameSkpdMain.setNomer_pajak(serialNoPajak);
                    }else{
                        entReklameSkpdMain.setNomer_pajak(1);
                    }
                }
                
                if (frmReklameSkpdMain.errorSize() > 0) {
                    msgString = FRMMessage.getMsg(FRMMessage.MSG_INCOMPLATE);
                    return RSLT_FORM_INCOMPLETE;
                }

                if (entReklameSkpdMain.getOID() == 0) {
                    entReklameSkpdMain.setKode_skpd(kodeSkpd);
                    long oid = 0;
                    try {
                        oid = pstReklameSkpdMain.insertExc(this.entReklameSkpdMain);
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
                    String ditail = "Jenis Permohonan="+entReklameSkpdMain.getJenis_permohonan()+"||Nilai Strategis="+entReklameSkpdMain.getNilai_strategis()+"||Durasi="+entReklameSkpdMain.getDurasi()+"-"+entReklameSkpdMain.getRek_periode_id()+"||"
                            + "Tanggal Ijin "+entReklameSkpdMain.getTanggal_mulai_ijin()+"-"+entReklameSkpdMain.getTanggal_selesai_ijin();
                    String urlaction = "http://localhost:8081/pdam/PelaporanPajakHandler?command=1046&oidMasterMain=oidMasterMain&Dthistory="+ActUSer+"";
                    log_office logSysHistory = new log_office();
                    logSysHistory.insertLog(oid, ditail, PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN , DtUser[0], urlaction, Long.parseLong(DtUser[1]));
                    
                } else {
                    try {
                        long oid = pstReklameSkpdMain.updateExc(this.entReklameSkpdMain);
                    } catch (DBException dbexc) {
                        excCode = dbexc.getErrorCode();
                        msgString = getSystemMessage(excCode);
                    } catch (Exception exc) {
                        msgString = getSystemMessage(I_DBExceptionInfo.UNKNOWN);
                    }

                }
                break;

            case Command.EDIT:
                if (oidReklameSkpdMain != 0) {
                    try {
                        entReklameSkpdMain = PstReklameSkpdMain.fetchExc(oidReklameSkpdMain);
                    } catch (DBException dbexc) {
                        excCode = dbexc.getErrorCode();
                        msgString = getSystemMessage(excCode);
                    } catch (Exception exc) {
                        msgString = getSystemMessage(I_DBExceptionInfo.UNKNOWN);
                    }
                }
                break;

            case Command.ASK:
                if (oidReklameSkpdMain != 0) {
                    try {
                        entReklameSkpdMain = PstReklameSkpdMain.fetchExc(oidReklameSkpdMain);
                    } catch (DBException dbexc) {
                        excCode = dbexc.getErrorCode();
                        msgString = getSystemMessage(excCode);
                    } catch (Exception exc) {
                        msgString = getSystemMessage(I_DBExceptionInfo.UNKNOWN);
                    }
                }
                break;

            case Command.DELETE:
                if (oidReklameSkpdMain != 0) {
                    long oid = 0;
                    try {
                        entReklameSkpdMain = pstReklameSkpdMain.fetchExc(oidReklameSkpdMain);
                        oid = PstReklameSkpdMain.deleteExc(oidReklameSkpdMain);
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
                    OidDetail = oid;
                    
                    if (oid != 0) {
                         //log history
                        String ditail = "Jenis Permohonan="+entReklameSkpdMain.getJenis_permohonan()+"||Nilai Strategis="+entReklameSkpdMain.getNilai_strategis()+"||Durasi="+entReklameSkpdMain.getDurasi()+"-"+entReklameSkpdMain.getRek_periode_id()+"||"
                                + "Tanggal Ijin "+entReklameSkpdMain.getTanggal_mulai_ijin()+"-"+entReklameSkpdMain.getTanggal_selesai_ijin();
                        String urlaction = "http://localhost:8081/pdam/PelaporanPajakHandler?command=1046&oidMasterMain=oidMasterMain&Dthistory="+ActUSer+"";
                        log_office logSysHistory = new log_office();
                        logSysHistory.deleteLog(oid, ditail, PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN , DtUser[0], urlaction, Long.parseLong(DtUser[1]));
                    }
                   
                }
                break;

            default:

        }
        return rsCode;
    }
}
