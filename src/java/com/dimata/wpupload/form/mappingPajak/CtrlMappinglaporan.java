package com.dimata.wpupload.form.mappingPajak;


import javax.servlet.http.*;
import com.dimata.util.*;
import com.dimata.util.lang.*;
import com.dimata.qdep.system.*;
import com.dimata.qdep.form.*;
import com.dimata.qdep.db.*;
import com.dimata.harisma.entity.masterdata.*;
import com.dimata.webclient.AppSetting;
import com.dimata.wpupload.entity.mapingLaporan.Mappinglaporan;
import com.dimata.wpupload.entity.mapingLaporan.PstMappinglaporan;
import com.dimata.wpupload.logoffice.log_office;

/*
Description : Controll Mappinglaporan
Date : Thu Oct 31 2019
Author : made_wiras
 */
public class CtrlMappinglaporan extends Control implements I_Language {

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
    private Mappinglaporan entMappinglaporan;
    private PstMappinglaporan pstMappinglaporan;
    private FrmMappinglaporan frmMappinglaporan;
    int language = LANGUAGE_DEFAULT;

    public CtrlMappinglaporan(HttpServletRequest request) {
        msgString = "";
        entMappinglaporan = new Mappinglaporan();
        try {
            pstMappinglaporan = new PstMappinglaporan(0);
        } catch (Exception e) {;
        }
        frmMappinglaporan = new FrmMappinglaporan(request, entMappinglaporan);
    }

    private String getSystemMessage(int msgCode) {
        switch (msgCode) {
            case I_DBExceptionInfo.MULTIPLE_ID:
                this.frmMappinglaporan.addError(frmMappinglaporan.FRM_FIELD_MAPPING_OID_LAPORAN, resultText[language][RSLT_EST_CODE_EXIST]);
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

    public Mappinglaporan getMappinglaporan() {
        return entMappinglaporan;
    }

    public FrmMappinglaporan getForm() {
        return frmMappinglaporan;
    }

    public String getMessage() {
        return msgString;
    }

    public int getStart() {
        return start;
    }

    public int action(int cmd, long oidMappinglaporan,long userid,String url) {
        msgString = "";
        int excCode = I_DBExceptionInfo.NO_EXCEPTION;
        int rsCode = RSLT_OK;
        switch (cmd) {
            case Command.ADD:
                break;

            case Command.SAVE:
                if (oidMappinglaporan != 0) {
                    try {
                        entMappinglaporan = PstMappinglaporan.fetchExc(oidMappinglaporan);
                    } catch (Exception exc) {
                    }
                }

                frmMappinglaporan.requestEntityObject(entMappinglaporan);

                if (frmMappinglaporan.errorSize() > 0) {
                    msgString = FRMMessage.getMsg(FRMMessage.MSG_INCOMPLATE);
                    return RSLT_FORM_INCOMPLETE;
                }

                if (entMappinglaporan.getOID() == 0) {
                    try {
                        long oid = pstMappinglaporan.insertExc(this.entMappinglaporan);
                        getoid = oid;
                        //log
                        String ditail = "Pajak : "+entMappinglaporan.getOid_pajak()+" | Ketetapan "+entMappinglaporan.getOid_ketetapan()+" | dokumen "+entMappinglaporan.getOid_ketetapan()+"";
                        String urlaction = url+""+AppSetting.MASTER_FOLDER+"/master_data/doc-map-pajak.jsp";
                        log_office logSysHistory = new log_office();
                        logSysHistory.insertLog(oid, ditail, PstMappinglaporan.TBL_MAPPINGLAPORAN , "", urlaction, userid);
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
                        long oid = pstMappinglaporan.updateExc(this.entMappinglaporan);
                        getoid = oid;
                        //log
                        String ditail = "Pajak : "+entMappinglaporan.getOid_pajak()+" | Ketetapan "+entMappinglaporan.getOid_ketetapan()+" | dokumen "+entMappinglaporan.getOid_ketetapan()+"";
                        String urlaction = url+""+AppSetting.MASTER_FOLDER+"/master_data/doc-map-pajak.jsp";
                        log_office logSysHistory = new log_office();
                        logSysHistory.updatetLog(oid, ditail, PstMappinglaporan.TBL_MAPPINGLAPORAN , "", urlaction, userid);
                    } catch (DBException dbexc) {
                        excCode = dbexc.getErrorCode();
                        msgString = getSystemMessage(excCode);
                    } catch (Exception exc) {
                        msgString = getSystemMessage(I_DBExceptionInfo.UNKNOWN);
                    }

                }
                break;

            case Command.EDIT:
                if (oidMappinglaporan != 0) {
                    try {
                        entMappinglaporan = PstMappinglaporan.fetchExc(oidMappinglaporan);
                    } catch (DBException dbexc) {
                        excCode = dbexc.getErrorCode();
                        msgString = getSystemMessage(excCode);
                    } catch (Exception exc) {
                        msgString = getSystemMessage(I_DBExceptionInfo.UNKNOWN);
                    }
                }
                break;

            case Command.ASK:
                if (oidMappinglaporan != 0) {
                    try {
                        entMappinglaporan = PstMappinglaporan.fetchExc(oidMappinglaporan);
                    } catch (DBException dbexc) {
                        excCode = dbexc.getErrorCode();
                        msgString = getSystemMessage(excCode);
                    } catch (Exception exc) {
                        msgString = getSystemMessage(I_DBExceptionInfo.UNKNOWN);
                    }
                }
                break;

            case Command.DELETE:
                if (oidMappinglaporan != 0) {
                    try {
                        long oid = PstMappinglaporan.deleteExc(oidMappinglaporan);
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
