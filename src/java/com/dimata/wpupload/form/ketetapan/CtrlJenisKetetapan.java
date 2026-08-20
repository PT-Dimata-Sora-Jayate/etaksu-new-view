package com.dimata.wpupload.form.ketetapan;


import javax.servlet.http.*;
import com.dimata.util.*;
import com.dimata.util.lang.*;
import com.dimata.qdep.system.*;
import com.dimata.qdep.form.*;
import com.dimata.qdep.db.*;
import com.dimata.harisma.entity.masterdata.*;
import com.dimata.webclient.AppSetting;
import com.dimata.wpupload.entity.ketetapan.JenisKetetapan;
import com.dimata.wpupload.entity.ketetapan.PstJenisKetetapan;
import com.dimata.wpupload.logoffice.log_office;

/*
Description : Controll JenisKetetapan
Date : Mon Jan 04 2021
Author : 2017-132
 */
public class CtrlJenisKetetapan extends Control implements I_Language {

    public static int RSLT_OK = 0;
    public static int RSLT_UNKNOWN_ERROR = 1;
    public static int RSLT_EST_CODE_EXIST = 2;
    public static int RSLT_FORM_INCOMPLETE = 3;
    public static String[][] resultText = {
        {"Berhasil", "Tidak dapat diproses", "NoPerkiraan sudah ada", "Data tidak lengkap"},
        {"Succes", "Can not process", "Estimation code exist", "Data incomplete"}
    };
    
    private long getoid;
    private int start;
    private String msgString;
    private JenisKetetapan entJenisKetetapan;
    private JenisKetetapan oldentJenisKetetapan;
    private PstJenisKetetapan pstJenisKetetapan;
    private FrmJenisKetetapan frmJenisKetetapan;
    int language = LANGUAGE_DEFAULT;
    logAction loAction = new logAction();

    public CtrlJenisKetetapan(HttpServletRequest request) {
        msgString = "";
        entJenisKetetapan = new JenisKetetapan();
        try {
            pstJenisKetetapan = new PstJenisKetetapan(0);
        } catch (Exception e) {;
        }
        frmJenisKetetapan = new FrmJenisKetetapan(request, entJenisKetetapan);
    }

    private String getSystemMessage(int msgCode) {
        switch (msgCode) {
            case I_DBExceptionInfo.MULTIPLE_ID:
                this.frmJenisKetetapan.addError(frmJenisKetetapan.FRM_FIELD_JENIS_KETETAPAN_ID, resultText[language][RSLT_EST_CODE_EXIST]);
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

    public JenisKetetapan getJenisKetetapan() {
        return entJenisKetetapan;
    }

    public FrmJenisKetetapan getForm() {
        return frmJenisKetetapan;
    }

    public String getMessage() {
        return msgString;
    }

    public int getStart() {
        return start;
    }

    public int action(int cmd, long oidJenisKetetapan,long userid,String url) {
        msgString = "";
        int excCode = I_DBExceptionInfo.NO_EXCEPTION;
        int rsCode = RSLT_OK;
        switch (cmd) {
            case Command.ADD:
                break;

            case Command.SAVE:
                if (oidJenisKetetapan != 0) {
                    try {
                        entJenisKetetapan = PstJenisKetetapan.fetchExc(oidJenisKetetapan);
                        oldentJenisKetetapan = PstJenisKetetapan.fetchExc(oidJenisKetetapan);;
                    } catch (Exception exc) {
                    }
                }

                frmJenisKetetapan.requestEntityObject(entJenisKetetapan);

                if (frmJenisKetetapan.errorSize() > 0) {
                    msgString = FRMMessage.getMsg(FRMMessage.MSG_INCOMPLATE);
                    return RSLT_FORM_INCOMPLETE;
                }

                if (entJenisKetetapan.getOID() == 0) {
                    try {
                        long oid = pstJenisKetetapan.insertExc(this.entJenisKetetapan);
                        getoid = oid;
                        
                        //log
                        String urlaction = url+""+AppSetting.MASTER_FOLDER+"/master_data/jenis-ketetapan.jsp";
                        loAction.logAction(urlaction, oid, entJenisKetetapan.getData(entJenisKetetapan), userid, PstJenisKetetapan.TBL_JENIS_KETETAPAN, 1);
                        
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
                        long oid = pstJenisKetetapan.updateExc(this.entJenisKetetapan);
                        getoid = oid;
                        
                        //log
                        String urlaction = url+""+AppSetting.MASTER_FOLDER+"/master_data/jenis-ketetapan.jsp";
                        String data = "from "+oldentJenisKetetapan.getData(oldentJenisKetetapan)+" To "+entJenisKetetapan.getData(entJenisKetetapan);
                        loAction.logAction(urlaction, oid, data, userid, PstJenisKetetapan.TBL_JENIS_KETETAPAN, 2);
                        
                    } catch (DBException dbexc) {
                        excCode = dbexc.getErrorCode();
                        msgString = getSystemMessage(excCode);
                    } catch (Exception exc) {
                        msgString = getSystemMessage(I_DBExceptionInfo.UNKNOWN);
                    }

                }
                break;

            case Command.EDIT:
                if (oidJenisKetetapan != 0) {
                    try {
                        entJenisKetetapan = PstJenisKetetapan.fetchExc(oidJenisKetetapan);
                    } catch (DBException dbexc) {
                        excCode = dbexc.getErrorCode();
                        msgString = getSystemMessage(excCode);
                    } catch (Exception exc) {
                        msgString = getSystemMessage(I_DBExceptionInfo.UNKNOWN);
                    }
                }
                break;

            case Command.ASK:
                if (oidJenisKetetapan != 0) {
                    try {
                        entJenisKetetapan = PstJenisKetetapan.fetchExc(oidJenisKetetapan);
                    } catch (DBException dbexc) {
                        excCode = dbexc.getErrorCode();
                        msgString = getSystemMessage(excCode);
                    } catch (Exception exc) {
                        msgString = getSystemMessage(I_DBExceptionInfo.UNKNOWN);
                    }
                }
                break;

            case Command.DELETE:
                if (oidJenisKetetapan != 0) {
                    try {
                        long oid = PstJenisKetetapan.deleteExc(oidJenisKetetapan);
                        if (oid != 0) {
                            msgString = FRMMessage.getMessage(FRMMessage.MSG_DELETED);
                            excCode = RSLT_OK;
                            
                            //log
                            String urlaction = url+""+AppSetting.MASTER_FOLDER+"/master_data/jenis-ketetapan.jsp";
                            loAction.logAction(urlaction, oid, entJenisKetetapan.getData(entJenisKetetapan), userid, PstJenisKetetapan.TBL_JENIS_KETETAPAN, 3);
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
