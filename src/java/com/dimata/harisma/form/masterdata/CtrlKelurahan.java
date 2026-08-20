/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.dimata.harisma.form.masterdata;

/**
 *
 * @author Wiweka
 */
import com.dimata.qdep.db.DBException;
import com.dimata.qdep.form.Control;
import com.dimata.qdep.form.FRMMessage;
import com.dimata.qdep.system.I_DBExceptionInfo;
import com.dimata.harisma.entity.masterdata.Kelurahan;
import com.dimata.harisma.entity.masterdata.PstKelurahan;
import com.dimata.util.Command;
import com.dimata.util.lang.I_Language;
import com.dimata.wpupload.logoffice.log_office;
import java.util.Vector;
import javax.servlet.http.HttpServletRequest;

public class CtrlKelurahan extends Control implements I_Language {

    public static int RSLT_OK = 0;
    public static int RSLT_UNKNOWN_ERROR = 1;
    public static int RSLT_EST_CODE_EXIST = 2;
    public static int RSLT_FORM_INCOMPLETE = 3;

    public static String[][] resultText = {
        {"Berhasil", "Tidak dapat diproses", "Kode status pegawai sudah ada ...", "Data tidak lengkap"},
        {"Succes", "Can not process", "Code already exist ...", "Data incomplete"}
    };

    private int start;
    private long DataOid;
    private String msgString;
    private Kelurahan kelurahan;
    private PstKelurahan pstKelurahan;
    private FrmKelurahan frmKelurahan;
    int language = LANGUAGE_DEFAULT;

    public CtrlKelurahan(HttpServletRequest request) {
        msgString = "";
        kelurahan = new Kelurahan();
        try {
            pstKelurahan = new PstKelurahan(0);
        } catch (Exception e) {;
        }
        frmKelurahan = new FrmKelurahan(request, kelurahan);
    }

    private String getSystemMessage(int msgCode) {
        switch (msgCode) {
            case I_DBExceptionInfo.MULTIPLE_ID:
                this.frmKelurahan.addError(frmKelurahan.FRM_FIELD_KD_KELURAHAN, resultText[language][RSLT_EST_CODE_EXIST]);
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

    public Kelurahan getKelurahan() {
        return kelurahan;
    }

    public FrmKelurahan getForm() {
        return frmKelurahan;
    }

    public String getMessage() {
        return msgString;
    }

    public int getStart() {
        return start;
    }

    public long getDataOid() {
        return DataOid;
    }

    public int action(int cmd, long oidKelurahan, String DataHistory) {
        msgString = "";
        int excCode = I_DBExceptionInfo.NO_EXCEPTION;
        int rsCode = RSLT_OK;
        String DtUser[] = DataHistory.split(",");//get user action
        switch (cmd) {
            case Command.ADD:
                break;

            case Command.SAVE:
                if (oidKelurahan != 0) {
                    try {
                        kelurahan = PstKelurahan.fetchExc(oidKelurahan);
                    } catch (Exception exc) {
                    }
                }

                frmKelurahan.requestEntityObject(kelurahan);

                if (frmKelurahan.errorSize() > 0) {
                    msgString = FRMMessage.getMsg(FRMMessage.MSG_INCOMPLATE);
                    return RSLT_FORM_INCOMPLETE;
                }

                //chek kode kelurahan
                String WhKel = PstKelurahan.fieldNames[PstKelurahan.FLD_KD_KELURAHAN] + "="+kelurahan.getKdKelurahan()+"";
                       WhKel+= " AND "+PstKelurahan.fieldNames[PstKelurahan.FLD_NM_KELURAHAN] + "='"+kelurahan.getNmKelurahan()+"'";
                       if(oidKelurahan!=0){
                            WhKel+= " AND "+PstKelurahan.fieldNames[PstKelurahan.FLD_ID_KELURAHAN] + "!="+oidKelurahan+"";
                       }
                Vector checkKec = PstKelurahan.list(0, 0, WhKel, "");
                if (checkKec.size() > 0) {
                    msgString = FRMMessage.getMsg(FRMMessage.MSG_DATA_EXISTS);
                    return RSLT_EST_CODE_EXIST;
                }

                if (kelurahan.getOID() == 0) {
                    long oid = 0;
                    try {
                        oid = pstKelurahan.insertExc(this.kelurahan);
                    } catch (DBException dbexc) {
                        excCode = dbexc.getErrorCode();
                        msgString = getSystemMessage(excCode);
                        return getControlMsgId(excCode);
                    } catch (Exception exc) {
                        msgString = getSystemMessage(I_DBExceptionInfo.UNKNOWN);
                        return getControlMsgId(I_DBExceptionInfo.UNKNOWN);
                    }

                    //log user
                    String ditail = "Kode kelurahan : " + kelurahan.getKdKelurahan() + " |Nama kelurahan : " + kelurahan.getNmKelurahan() + " | kelurahan: " + kelurahan.getIdKecamatan() + "";
                    String urlaction = "http://localhost:8081/pdam/WilayahAjax?DataOid=" + kelurahan.getOID() + "&command=" + Command.INSERT_SUCCES + "&modul=" + Command.MOD_KELURAHAN + "&DataHistory=" + DataHistory;
                    log_office logSysHistory = new log_office();
                    logSysHistory.insertLog(oid, ditail, PstKelurahan.TBL_HR_KELURAHAN, DtUser[0], urlaction, Long.parseLong(DtUser[1]));

                    msgString = FRMMessage.getMessage(FRMMessage.MSG_SAVED);
                    DataOid = oid;
                } else {
                    long oid = 0;
                    Kelurahan oldKelurahan = new Kelurahan();
                    try {
                        oldKelurahan = pstKelurahan.fetchExc(kelurahan.getOID());
                        oid = pstKelurahan.updateExc(this.kelurahan);
                    } catch (DBException dbexc) {
                        excCode = dbexc.getErrorCode();
                        msgString = getSystemMessage(excCode);
                    } catch (Exception exc) {
                        msgString = getSystemMessage(I_DBExceptionInfo.UNKNOWN);
                    }

                    //log user
                    String ditail = "Kode kelurahan : " + oldKelurahan.getKdKelurahan() + " |Nama kelurahan : " + oldKelurahan.getNmKelurahan() + " | kelurahan: " + oldKelurahan.getIdKecamatan() + "";
                    ditail += "To Kode kelurahan : " + kelurahan.getKdKelurahan() + " |Nama kelurahan : " + kelurahan.getNmKelurahan() + " | kelurahan: " + kelurahan.getIdKecamatan() + "";
                    String urlaction = "http://localhost:8081/pdam/WilayahAjax?DataOid=" + kelurahan.getOID() + "&command=" + Command.UPDATE_SUCCES + "&modul=" + Command.MOD_KELURAHAN + "&DataHistory=" + DataHistory;
                    log_office logSysHistory = new log_office();
                    logSysHistory.updatetLog(oid, ditail, PstKelurahan.TBL_HR_KELURAHAN, DtUser[0], urlaction, Long.parseLong(DtUser[1]));

                    msgString = FRMMessage.getMessage(FRMMessage.MSG_UPDATED);
                    DataOid = oid;
                }
                break;

            case Command.EDIT:
                if (oidKelurahan != 0) {
                    try {
                        kelurahan = PstKelurahan.fetchExc(oidKelurahan);
                    } catch (DBException dbexc) {
                        excCode = dbexc.getErrorCode();
                        msgString = getSystemMessage(excCode);
                    } catch (Exception exc) {
                        msgString = getSystemMessage(I_DBExceptionInfo.UNKNOWN);
                    }
                }
                break;

            case Command.ASK:
                if (oidKelurahan != 0) {
                    try {
                        kelurahan = PstKelurahan.fetchExc(oidKelurahan);
                    } catch (DBException dbexc) {
                        excCode = dbexc.getErrorCode();
                        msgString = getSystemMessage(excCode);
                    } catch (Exception exc) {
                        msgString = getSystemMessage(I_DBExceptionInfo.UNKNOWN);
                    }
                }
                break;

            case Command.DELETE:
                if (oidKelurahan != 0) {
                    long oid = 0;
                    try {
                        oid = PstKelurahan.deleteExc(oidKelurahan);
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

                    //log user
                    String ditail = "Kode kelurahan : " + kelurahan.getKdKelurahan() + " |Nama kelurahan : " + kelurahan.getNmKelurahan() + " | kelurahan: " + kelurahan.getIdKecamatan() + "";
                    String urlaction = "http://localhost:8081/pdam/WilayahAjax?DataOid=" + kelurahan.getOID() + "&command=" + Command.DELETE_SUCCES + "&modul=" + Command.MOD_KELURAHAN + "&DataHistory=" + DataHistory;
                    log_office logSysHistory = new log_office();
                    logSysHistory.deleteLog(oid, ditail, PstKelurahan.TBL_HR_KELURAHAN, DtUser[0], urlaction, Long.parseLong(DtUser[1]));

                    DataOid = oid;
                }
                break;

            default:

        }
        return rsCode;
    }
}
