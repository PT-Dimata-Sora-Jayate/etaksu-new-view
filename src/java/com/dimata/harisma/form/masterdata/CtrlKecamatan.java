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
import com.dimata.harisma.entity.masterdata.Kecamatan;
import com.dimata.harisma.entity.masterdata.PstKecamatan;
import com.dimata.util.Command;
import com.dimata.util.lang.I_Language;
import com.dimata.wpupload.logoffice.log_office;
import java.util.Vector;
import javax.servlet.http.HttpServletRequest;

public class CtrlKecamatan extends Control implements I_Language {

    public static int RSLT_OK = 0;
    public static int RSLT_UNKNOWN_ERROR = 1;
    public static int RSLT_EST_CODE_EXIST = 2;
    public static int RSLT_FORM_INCOMPLETE = 3;

    public static String[][] resultText = {
        {"Berhasil", "Tidak dapat diproses", "Kode status pegawai sudah ada ...", "Data tidak lengkap"},
        {"Succes", "Can not process", "Code already exist ...", "Data incomplete"}
    };

    private int start;
    private long dataOid;
    private String msgString;
    private Kecamatan kecamatan;
    private PstKecamatan pstKecamatan;
    private FrmKecamatan frmKecamatan;
    int language = LANGUAGE_DEFAULT;

    public CtrlKecamatan(HttpServletRequest request) {
        msgString = "";
        kecamatan = new Kecamatan();
        try {
            pstKecamatan = new PstKecamatan(0);
        } catch (Exception e) {;
        }
        frmKecamatan = new FrmKecamatan(request, kecamatan);
    }

    private String getSystemMessage(int msgCode) {
        switch (msgCode) {
            case I_DBExceptionInfo.MULTIPLE_ID:
                this.frmKecamatan.addError(frmKecamatan.FRM_FIELD_KD_KECAMATAN, resultText[language][RSLT_EST_CODE_EXIST]);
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

    public Kecamatan getKecamatan() {
        return kecamatan;
    }

    public FrmKecamatan getForm() {
        return frmKecamatan;
    }

    public String getMessage() {
        return msgString;
    }

    public int getStart() {
        return start;
    }

    public long getDataOid() {
        return dataOid;
    }

    public int action(int cmd, long oidKecamatan, String DataHistory) {
        msgString = "";
        int excCode = I_DBExceptionInfo.NO_EXCEPTION;
        int rsCode = RSLT_OK;
        String DtUser[] = DataHistory.split(",");//get user action
        switch (cmd) {
            case Command.ADD:
                break;

            case Command.SAVE:
                if (oidKecamatan != 0) {
                    try {
                        kecamatan = PstKecamatan.fetchExc(oidKecamatan);
                    } catch (Exception exc) {
                    }
                }

                frmKecamatan.requestEntityObject(kecamatan);

                if (frmKecamatan.errorSize() > 0) {
                    msgString = FRMMessage.getMsg(FRMMessage.MSG_INCOMPLATE);
                    return RSLT_FORM_INCOMPLETE;
                }

                if (kecamatan.getOID() == 0) {
                    long oid = 0;
                    try {
                        oid = pstKecamatan.insertExc(this.kecamatan);
                    } catch (DBException dbexc) {
                        excCode = dbexc.getErrorCode();
                        msgString = getSystemMessage(excCode);
                        return getControlMsgId(excCode);
                    } catch (Exception exc) {
                        msgString = getSystemMessage(I_DBExceptionInfo.UNKNOWN);
                        return getControlMsgId(I_DBExceptionInfo.UNKNOWN);
                    }

                    //log user
                    String ditail = "Kode Kecamatan : " + kecamatan.getKdKecamatan() + " |Nama Kecamatan : " + kecamatan.getNmKecamatan() + " | kabupaten: " + kecamatan.getIdKabupaten() + "";
                    String urlaction = "http://localhost:8081/pdam/WilayahAjax?DataOid=" + kecamatan.getOID() + "&command=" + Command.INSERT_SUCCES + "&modul=" + Command.MOD_KECAMATAN + "&DataHistory=" + DataHistory;
                    log_office logSysHistory = new log_office();
                    logSysHistory.insertLog(oid, ditail, pstKecamatan.TBL_HR_KECAMATAN, DtUser[0], urlaction, Long.parseLong(DtUser[1]));

                    msgString = FRMMessage.getMsg(FRMMessage.MSG_SAVED);
                    dataOid = oid;
                } else {
                    long oid = 0;
                    Kecamatan oldKecamatan = new Kecamatan();
                    try {
                        oldKecamatan = pstKecamatan.fetchExc(kecamatan.getOID());
                        oid = pstKecamatan.updateExc(this.kecamatan);
                    } catch (DBException dbexc) {
                        excCode = dbexc.getErrorCode();
                        msgString = getSystemMessage(excCode);
                    } catch (Exception exc) {
                        msgString = getSystemMessage(I_DBExceptionInfo.UNKNOWN);
                    }

                    //log user
                    String ditail = "Kode Kecamatan : " + oldKecamatan.getKdKecamatan() + " |Nama Kecamatan : " + oldKecamatan.getNmKecamatan() + " | Provinsi: " + oldKecamatan.getIdKabupaten() + "";
                    ditail = "To Kode Kecamatan : " + kecamatan.getKdKecamatan() + " |Nama Kecamatan : " + kecamatan.getNmKecamatan() + " | kabupaten: " + kecamatan.getIdKabupaten() + "";
                    String urlaction = "http://localhost:8081/pdam/WilayahAjax?DataOid=" + kecamatan.getOID() + "&command=" + Command.UPDATE + "&modul=" + Command.MOD_KECAMATAN + "&DataHistory=" + DataHistory;
                    log_office logSysHistory = new log_office();
                    logSysHistory.updatetLog(oid, ditail, pstKecamatan.TBL_HR_KECAMATAN, DtUser[0], urlaction, Long.parseLong(DtUser[1]));

                    msgString = FRMMessage.getMsg(FRMMessage.MSG_UPDATED);
                    dataOid = oid;
                }
                break;

            case Command.EDIT:
                if (oidKecamatan != 0) {
                    try {
                        kecamatan = PstKecamatan.fetchExc(oidKecamatan);
                    } catch (DBException dbexc) {
                        excCode = dbexc.getErrorCode();
                        msgString = getSystemMessage(excCode);
                    } catch (Exception exc) {
                        msgString = getSystemMessage(I_DBExceptionInfo.UNKNOWN);
                    }
                }
                break;

            case Command.ASK:
                if (oidKecamatan != 0) {
                    try {
                        kecamatan = PstKecamatan.fetchExc(oidKecamatan);
                    } catch (DBException dbexc) {
                        excCode = dbexc.getErrorCode();
                        msgString = getSystemMessage(excCode);
                    } catch (Exception exc) {
                        msgString = getSystemMessage(I_DBExceptionInfo.UNKNOWN);
                    }
                }
                break;

            case Command.DELETE:
                if (oidKecamatan != 0) {
                    long oid = 0;
                    Kecamatan oldKecamatan = new Kecamatan();
                    try {
                        oldKecamatan = pstKecamatan.fetchExc(oidKecamatan);
                        oid = PstKecamatan.deleteExc(oidKecamatan);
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
                    String ditail = "Kode Kecamatan : " + oldKecamatan.getKdKecamatan() + " |Nama Kecamatan : " + oldKecamatan.getNmKecamatan() + " | kabupaten: " + oldKecamatan.getIdKabupaten() + "";
                    String urlaction = "http://localhost:8081/pdam/WilayahAjax?DataOid=" + kecamatan.getOID() + "&command=" + Command.DELETE + "&modul=" + Command.MOD_KECAMATAN + "&DataHistory=" + DataHistory;
                    log_office logSysHistory = new log_office();
                    logSysHistory.deleteLog(oid, ditail, pstKecamatan.TBL_HR_KECAMATAN, DtUser[0], urlaction, Long.parseLong(DtUser[1]));

                    dataOid = oid;
                }
                break;

            default:

        }
        return rsCode;
    }
}
