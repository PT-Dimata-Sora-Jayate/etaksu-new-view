package com.dimata.wpupload.form.parkir;


import javax.servlet.http.*;
import com.dimata.util.*;
import com.dimata.util.lang.*;
import com.dimata.qdep.system.*;
import com.dimata.qdep.form.*;
import com.dimata.qdep.db.*;
import com.dimata.harisma.entity.masterdata.*;
import com.dimata.webclient.AppSetting;
import com.dimata.wpupload.entity.parkir.PstTarifParkir;
import com.dimata.wpupload.entity.parkir.TarifParkir;
import com.dimata.wpupload.logoffice.log_office;

/*
Description : Controll TarifParkir
Date : Mon Jan 25 2021
Author : 2017-132
 */
public class CtrlTarifParkir extends Control implements I_Language {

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
    private TarifParkir entTarifParkir;
    private PstTarifParkir pstTarifParkir;
    private FrmTarifParkir frmTarifParkir;
    int language = LANGUAGE_DEFAULT;

    public CtrlTarifParkir(HttpServletRequest request) {
        msgString = "";
        entTarifParkir = new TarifParkir();
        try {
            pstTarifParkir = new PstTarifParkir(0);
        } catch (Exception e) {;
        }
        frmTarifParkir = new FrmTarifParkir(request, entTarifParkir);
    }

    private String getSystemMessage(int msgCode) {
        switch (msgCode) {
            case I_DBExceptionInfo.MULTIPLE_ID:
                this.frmTarifParkir.addError(frmTarifParkir.FRM_FIELD_ID_TARIF, resultText[language][RSLT_EST_CODE_EXIST]);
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

    public TarifParkir getTarifParkir() {
        return entTarifParkir;
    }

    public FrmTarifParkir getForm() {
        return frmTarifParkir;
    }

    public String getMessage() {
        return msgString;
    }

    public int getStart() {
        return start;
    }

    public int action(int cmd, long oidTarifParkir,long userId,String url) {
        msgString = "";
        int excCode = I_DBExceptionInfo.NO_EXCEPTION;
        int rsCode = RSLT_OK;
        switch (cmd) {
            case Command.ADD:
                break;

            case Command.SAVE:
                if (oidTarifParkir != 0) {
                    try {
                        entTarifParkir = PstTarifParkir.fetchExc(oidTarifParkir);
                    } catch (Exception exc) {
                    }
                }

                frmTarifParkir.requestEntityObject(entTarifParkir);

                if (frmTarifParkir.errorSize() > 0) {
                    msgString = FRMMessage.getMsg(FRMMessage.MSG_INCOMPLATE);
                    return RSLT_FORM_INCOMPLETE;
                }

                if (entTarifParkir.getOID() == 0) {
                    try {
                        long oid = pstTarifParkir.insertExc(this.entTarifParkir);
                        getoid = oid;
                        //log
                        String ditail = "Tarif : "+entTarifParkir.getTarif()+" | Tgl Berlaku : "+entTarifParkir.getTglBerlaku()+"";
                        String urlaction = url+""+AppSetting.MASTER_FOLDER+"/master_data/parkir-tarif.jsp";
                        log_office logSysHistory = new log_office();
                        logSysHistory.insertLog(oid, ditail, PstTarifParkir.TBL_TARIF_PARKIR , "", urlaction, userId);
                        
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
                        long oid = pstTarifParkir.updateExc(this.entTarifParkir);
                        getoid = oid;
                        //log
                        String ditail = "Tarif : "+entTarifParkir.getTarif()+" | Tgl Berlaku : "+entTarifParkir.getTglBerlaku()+"";
                        String urlaction = url+""+AppSetting.MASTER_FOLDER+"/master_data/parkir-tarif.jsp";
                        log_office logSysHistory = new log_office();
                        logSysHistory.updatetLog(oid, ditail, PstTarifParkir.TBL_TARIF_PARKIR , "", urlaction, userId);
                        
                    } catch (DBException dbexc) {
                        excCode = dbexc.getErrorCode();
                        msgString = getSystemMessage(excCode);
                    } catch (Exception exc) {
                        msgString = getSystemMessage(I_DBExceptionInfo.UNKNOWN);
                    }

                }
                break;

            case Command.EDIT:
                if (oidTarifParkir != 0) {
                    try {
                        entTarifParkir = PstTarifParkir.fetchExc(oidTarifParkir);
                    } catch (DBException dbexc) {
                        excCode = dbexc.getErrorCode();
                        msgString = getSystemMessage(excCode);
                    } catch (Exception exc) {
                        msgString = getSystemMessage(I_DBExceptionInfo.UNKNOWN);
                    }
                }
                break;

            case Command.ASK:
                if (oidTarifParkir != 0) {
                    try {
                        entTarifParkir = PstTarifParkir.fetchExc(oidTarifParkir);
                    } catch (DBException dbexc) {
                        excCode = dbexc.getErrorCode();
                        msgString = getSystemMessage(excCode);
                    } catch (Exception exc) {
                        msgString = getSystemMessage(I_DBExceptionInfo.UNKNOWN);
                    }
                }
                break;

            case Command.DELETE:
                if (oidTarifParkir != 0) {
                    try {
                        long oid = PstTarifParkir.deleteExc(oidTarifParkir);
                        getoid = oid;
                        //log
                        String ditail = "Tarif : "+entTarifParkir.getTarif()+" | Tgl Berlaku : "+entTarifParkir.getTglBerlaku()+"";
                        String urlaction = url+""+AppSetting.MASTER_FOLDER+"/master_data/parkir-tarif.jsp";
                        log_office logSysHistory = new log_office();
                        logSysHistory.deleteLog(oid, ditail, PstTarifParkir.TBL_TARIF_PARKIR , "", urlaction, userId);
                        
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
