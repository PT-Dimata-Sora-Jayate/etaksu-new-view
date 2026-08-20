/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.dimata.wpupload.form.wpnamabadan;

import com.dimata.qdep.db.DBException;
import com.dimata.qdep.form.Control;
import com.dimata.qdep.form.FRMMessage;
import com.dimata.qdep.system.I_DBExceptionInfo;
import com.dimata.util.Command;
import com.dimata.util.lang.I_Language;
import com.dimata.util.logAction;
import com.dimata.webclient.AppSetting;
import com.dimata.wpupload.entity.wpnamabadan.JenisUsaha;
import com.dimata.wpupload.entity.wpnamabadan.PstJenisUsaha;
import com.dimata.wpupload.logoffice.log_office;
import javax.servlet.http.HttpServletRequest;

/**
 *
 *
 */
public class CtrlJenisUsaha extends Control implements I_Language {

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
    private JenisUsaha entJenisUsaha;
    private JenisUsaha oldEntJenisUsaha;
    private PstJenisUsaha pstJenisUsaha;
    private FrmJenisUsaha frmJenisUsaha;
    int language = LANGUAGE_DEFAULT;

    public CtrlJenisUsaha(HttpServletRequest request) {
        msgString = "";
        entJenisUsaha = new JenisUsaha();
        try {
            pstJenisUsaha = new PstJenisUsaha(0);
        } catch (Exception e) {;
        }
        frmJenisUsaha = new FrmJenisUsaha(request, entJenisUsaha);
    }

    private String getSystemMessage(int msgCode) {
        switch (msgCode) {
            case I_DBExceptionInfo.MULTIPLE_ID:
                this.frmJenisUsaha.addError(frmJenisUsaha.FRM_FIELD_KODE, resultText[language][RSLT_EST_CODE_EXIST]);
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

    public JenisUsaha getJenisUsaha() {
        return entJenisUsaha;
    }

    public FrmJenisUsaha getForm() {
        return frmJenisUsaha;
    }

    public String getMessage() {
        return msgString;
    }

    public int getStart() {
        return start;
    }

    public int action(int cmd, long oidJenisUsaha,long userId,String url) {
        msgString = "";
        int excCode = I_DBExceptionInfo.NO_EXCEPTION;
        int rsCode = RSLT_OK;
        logAction loAction = new logAction();
        switch (cmd) {
            case Command.ADD:
                break;

            case Command.SAVE:
                if (oidJenisUsaha != 0) {
                    try {
                        entJenisUsaha = pstJenisUsaha.fetchExc(oidJenisUsaha);
                        oldEntJenisUsaha = pstJenisUsaha.fetchExc(oidJenisUsaha);;
                    } catch (Exception exc) {
                    }
                }

                frmJenisUsaha.requestEntityObject(entJenisUsaha);

                if (frmJenisUsaha.errorSize() > 0) {
                    msgString = FRMMessage.getMsg(FRMMessage.MSG_INCOMPLATE);
                    return RSLT_FORM_INCOMPLETE;
                }

                if (entJenisUsaha.getNomer()== 0) {
                    try {
                        entJenisUsaha.setNomer(PstJenisUsaha.getOidLast()+1);
                        long oid = pstJenisUsaha.insertExc(this.entJenisUsaha);
                        getoid = entJenisUsaha.getNomer();
                        
                        //log
                        String urlaction = url+""+AppSetting.MASTER_FOLDER+"/master_data/jenis_usaha.jsp";
                        loAction.logAction(urlaction, oid, entJenisUsaha.getData(entJenisUsaha), userId, PstJenisUsaha.TBL_JENIS_USAHA, 1);
                        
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
                        long oid = pstJenisUsaha.updateExc(this.entJenisUsaha);
                        getoid = oid;
                        //log
                        String urlaction = url+""+AppSetting.MASTER_FOLDER+"/master_data/jenis_usaha.jsp";
                        loAction.logAction(urlaction, oid, "FROM |"+entJenisUsaha.getData(entJenisUsaha)+"| TO |"+oldEntJenisUsaha.getData(oldEntJenisUsaha), userId, PstJenisUsaha.TBL_JENIS_USAHA, 2);
                        
                    } catch (DBException dbexc) {
                        excCode = dbexc.getErrorCode();
                        msgString = getSystemMessage(excCode);
                    } catch (Exception exc) {
                        msgString = getSystemMessage(I_DBExceptionInfo.UNKNOWN);
                    }

                }
                break;

            case Command.EDIT:
                if (oidJenisUsaha != 0) {
                    try {
                        entJenisUsaha = pstJenisUsaha.fetchExc(oidJenisUsaha);
                    } catch (DBException dbexc) {
                        excCode = dbexc.getErrorCode();
                        msgString = getSystemMessage(excCode);
                    } catch (Exception exc) {
                        msgString = getSystemMessage(I_DBExceptionInfo.UNKNOWN);
                    }
                }
                break;

            case Command.ASK:
                if (oidJenisUsaha != 0) {
                    try {
                        entJenisUsaha = pstJenisUsaha.fetchExc(oidJenisUsaha);
                    } catch (DBException dbexc) {
                        excCode = dbexc.getErrorCode();
                        msgString = getSystemMessage(excCode);
                    } catch (Exception exc) {
                        msgString = getSystemMessage(I_DBExceptionInfo.UNKNOWN);
                    }
                }
                break;

            case Command.DELETE:
                if (oidJenisUsaha != 0) {
                    try {
                        long oid = pstJenisUsaha.deleteExc(oidJenisUsaha);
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
