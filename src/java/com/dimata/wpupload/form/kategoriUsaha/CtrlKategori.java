package com.dimata.wpupload.form.kategoriUsaha;


import javax.servlet.http.*;
import com.dimata.util.*;
import com.dimata.util.lang.*;
import com.dimata.qdep.system.*;
import com.dimata.qdep.form.*;
import com.dimata.qdep.db.*;
import com.dimata.webclient.AppSetting;
import com.dimata.wpupload.entity.kategoriUsaha.Kategori;
import com.dimata.wpupload.entity.kategoriUsaha.PstKategori;
import com.dimata.wpupload.logoffice.log_office;

/*
Description : Controll Kategori
Date : Fri Nov 22 2019
Author : 2017.132
 */
public class CtrlKategori extends Control implements I_Language {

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
    private Kategori entKategori;
    private Kategori oldEntKategori;
    private PstKategori pstKategori;
    private FrmKategori frmKategori;
    int language = LANGUAGE_DEFAULT;

    public CtrlKategori(HttpServletRequest request) {
        msgString = "";
        entKategori = new Kategori();
        try {
            pstKategori = new PstKategori(0);
        } catch (Exception e) {;
        }
        frmKategori = new FrmKategori(request, entKategori);
    }

    private String getSystemMessage(int msgCode) {
        switch (msgCode) {
            case I_DBExceptionInfo.MULTIPLE_ID:
                this.frmKategori.addError(frmKategori.FRM_FIELD_KATEGORI_ID, resultText[language][RSLT_EST_CODE_EXIST]);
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

    public Kategori getKategori() {
        return entKategori;
    }

    public FrmKategori getForm() {
        return frmKategori;
    }

    public String getMessage() {
        return msgString;
    }

    public int getStart() {
        return start;
    }

    public int action(int cmd, long oidKategori,long userId, String url) {
        msgString = "";
        int excCode = I_DBExceptionInfo.NO_EXCEPTION;
        int rsCode = RSLT_OK;
        logAction loAction = new logAction();
        switch (cmd) {
            case Command.ADD:
                break;

            case Command.SAVE:
                if (oidKategori != 0) {
                    try {
                        entKategori = PstKategori.fetchExc(oidKategori);
                        oldEntKategori = PstKategori.fetchExc(oidKategori);
                    } catch (Exception exc) {
                    }
                }

                frmKategori.requestEntityObject(entKategori);

                if (frmKategori.errorSize() > 0) {
                    msgString = FRMMessage.getMsg(FRMMessage.MSG_INCOMPLATE);
                    return RSLT_FORM_INCOMPLETE;
                }

                if (entKategori.getOID() == 0) {
                    try {
                        long oid = pstKategori.insertExc(this.entKategori);
                        getoid = entKategori.getOID();
                        
                        //log
                        String urlaction = url+""+AppSetting.MASTER_FOLDER+"/master_data/kategori_usaha.jsp";
                        loAction.logAction(urlaction, oid, entKategori.getData(entKategori), userId, PstKategori.TBL_KATEGORI, 1);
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
                        long oid = pstKategori.updateExc(this.entKategori);
                        getoid = entKategori.getOID();
                        
                        //log
                        String urlaction = url+""+AppSetting.MASTER_FOLDER+"/master_data/kategori_usaha.jsp";
                        loAction.logAction(urlaction, oid, "FROM "+oldEntKategori.getData(oldEntKategori)+" TO "+entKategori.getData(entKategori), userId, PstKategori.TBL_KATEGORI, 2);
                    } catch (DBException dbexc) {
                        excCode = dbexc.getErrorCode();
                        msgString = getSystemMessage(excCode);
                    } catch (Exception exc) {
                        msgString = getSystemMessage(I_DBExceptionInfo.UNKNOWN);
                    }

                }
                break;

            case Command.EDIT:
                if (oidKategori != 0) {
                    try {
                        entKategori = PstKategori.fetchExc(oidKategori);
                    } catch (DBException dbexc) {
                        excCode = dbexc.getErrorCode();
                        msgString = getSystemMessage(excCode);
                    } catch (Exception exc) {
                        msgString = getSystemMessage(I_DBExceptionInfo.UNKNOWN);
                    }
                }
                break;

            case Command.ASK:
                if (oidKategori != 0) {
                    try {
                        entKategori = PstKategori.fetchExc(oidKategori);
                    } catch (DBException dbexc) {
                        excCode = dbexc.getErrorCode();
                        msgString = getSystemMessage(excCode);
                    } catch (Exception exc) {
                        msgString = getSystemMessage(I_DBExceptionInfo.UNKNOWN);
                    }
                }
                break;

            case Command.DELETE:
                if (oidKategori != 0) {
                    try {
                        long oid = PstKategori.deleteExc(oidKategori);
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
