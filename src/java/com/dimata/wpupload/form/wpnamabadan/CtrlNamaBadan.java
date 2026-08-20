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
import com.dimata.webclient.AppSetting;
import com.dimata.wpupload.entity.wpnamabadan.NamaBadan;
import com.dimata.wpupload.entity.wpnamabadan.PstNamaBadan;
import com.dimata.wpupload.entity.wpnamabadan.PstViewUser;
import com.dimata.wpupload.entity.wpnamabadan.ViewUser;
import com.dimata.wpupload.logoffice.log_office;
import javax.servlet.http.HttpServletRequest;

/**
 *
 * @author Ardiadi
 */
public class CtrlNamaBadan extends Control implements I_Language {

    public static int RSLT_OK = 0;
    public static int RSLT_UNKNOWN_ERROR = 1;
    public static int RSLT_EST_CODE_EXIST = 2;
    public static int RSLT_FORM_INCOMPLETE = 3;
    public static String[][] resultText = {
        {"Berhasil", "Tidak dapat diproses", "NoPerkiraan sudah ada", "Data tidak lengkap"},
        {"Succes", "Can not process", "Estimation code exist", "Data incomplete"}
    };
    private int start;
    private long ReturnOid = 0;
    private String msgString;
    private NamaBadan entNamaBadan;
    private PstNamaBadan pstNamaBadan;
    private FrmNamaBadan frmNamaBadan;
    int language = LANGUAGE_DEFAULT;

    public CtrlNamaBadan(HttpServletRequest request) {
        msgString = "";
        entNamaBadan = new NamaBadan();
        try {
            pstNamaBadan = new PstNamaBadan(0);
        } catch (Exception e) {;
        }
        frmNamaBadan = new FrmNamaBadan(request, entNamaBadan);
    }

    private String getSystemMessage(int msgCode) {
        switch (msgCode) {
            case I_DBExceptionInfo.MULTIPLE_ID:
                this.frmNamaBadan.addError(frmNamaBadan.FRM_FIELD_BADAN_ID, resultText[language][RSLT_EST_CODE_EXIST]);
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

    public NamaBadan getNamaBadan() {
        return entNamaBadan;
    }

    public FrmNamaBadan getForm() {
        return frmNamaBadan;
    }

    public String getMessage() {
        return msgString;
    }

    public int getStart() {
        return start;
    }
    
    public long getOid() {
        return ReturnOid;
    }
    /**
     * untuk melakukan insert data induk sebagai data pemilik usaha dan juga data perusahaan
     * jika oidNamaBadan berisi data akan update dan jika kosong akan insert
     * @param cmd -> jenis perintah aksi
     * @param oidNamaBadan -> patokan data yang akan di ubah
     * @param username -> nama user yang login
     * @param userid -> user id yang login
     * @param typein -> 1.WajipPajak = data induk sebagi pemilik usaha 2.NamaBadan = data anak sebagai data usaha
     * @param typeInser -> newdata agar bisa menambah data anak
     * @param parentid -> oid induk data wo
     * @return 
     */
    public int action(int cmd, long oidNamaBadan, String username, String userid, String typein,String typeInser,long parentid) {
        msgString = "";
        int excCode = I_DBExceptionInfo.NO_EXCEPTION;
        int rsCode = RSLT_OK;
        
        switch (cmd) {
            case Command.ADD:
                break;

            case Command.SAVE:
                if (oidNamaBadan != 0) {
                    try {
                        entNamaBadan = PstNamaBadan.fetchExc(oidNamaBadan);
                    } catch (Exception exc) {
                    }
                }
                
                if (typeInser.equals("newdata") && oidNamaBadan == 0) {
                    entNamaBadan.setOID(0);
                }
                
                //set jenis usaha pada usaha jenis pajak reklame
                frmNamaBadan.requestEntityObject(entNamaBadan);
//                if(entNamaBadan.getNbKDJenisWP().equals(""+AppSetting.TYPE_REPORT_REKLAME)){
//                    entNamaBadan.setNbJenisUsaha("404");
//                    entNamaBadan.setNbKDJenisUsaha("404");
//                }

                if (frmNamaBadan.errorSize() > 0) {
                    msgString = FRMMessage.getMsg(FRMMessage.MSG_INCOMPLATE);
                    return RSLT_FORM_INCOMPLETE;
                }

                if (entNamaBadan.getOID() == 0) {
                    try {
                        long oid = pstNamaBadan.insertExc(this.entNamaBadan, username, userid, typein,parentid);
                        if (oid != 0) {
                            ReturnOid = oid;
                        }
                        if (typein.equals("WajipPajak")) {
                            ViewUser entViewUser = new ViewUser();
                            entViewUser.setVuPassword("123456");
                            PstViewUser.insertExc(entNamaBadan, entViewUser);
                        }

                        NamaBadan oidNamaBada = new NamaBadan();
                        pstNamaBadan.selectOidin(oidNamaBada);
                        String ditail = "";
                        String urlaction = "";

                        if (typein.equals("WajipPajak")) {
                            urlaction = "http://localhost:8080/dTaxintegration/badanId=0&username=" + username + "&userid=" + userid + "&typein='newwp'";
                            ditail = "npwpd : " + entNamaBadan.getNbNPWPD() + " | nik : " + entNamaBadan.getNoIdentitas() + " | nama wajip pajak : " + entNamaBadan.getNbNama()
                                    + " | telepon : " + entNamaBadan.getnNoTelepon() + " | alamat : " + entNamaBadan.getNbAlamat() + " | kabupaten : " + entNamaBadan.getNbKabupaten()
                                    + " | kecamatan : " + entNamaBadan.getNbKecamatan() + " | kelurahan : " + entNamaBadan.getNbKelurahan() + "|status="+ entNamaBadan.getRegStatus();
                        } else {
                            urlaction = "http://localhost:8080/dTaxintegration/badanId=0&username=" + username + "&userid=" + userid + "&typein=''";
                            ditail = "npwpd : " + entNamaBadan.getNbNPWPD() + " | nama wajip pajak : " + entNamaBadan.getNbNama() + " | nama badan : " + entNamaBadan.getNbNamaBadan()
                                    + " email : " + entNamaBadan.getNemail() + " | telepon : " + entNamaBadan.getnNoTelepon() + " | alamat : " + entNamaBadan.getNbAlamat() + " | kabupaten : " + entNamaBadan.getNbKabupaten()
                                    + " | kecamatan : " + entNamaBadan.getNbKecamatan() + " | kelurahan : " + entNamaBadan.getNbKelurahan() + " | tahun daftar : " + entNamaBadan.getTahunDaftar() + ""
                                    + " | ni ijin : " + entNamaBadan.getNoIjin() + " | tahun beroperasi : " + entNamaBadan.getTahunBeroperasi() + " | jenis usaha : " + entNamaBadan.getNbJenisUsaha() + ""
                                    + " | tarif : " + entNamaBadan.getNbTarif() + " | status usaha : " + entNamaBadan.getStatusUsaha() + " | keterangan : " + entNamaBadan.getKeterangan() + "|status="+ entNamaBadan.getRegStatus();
                        }

                        log_office logSysHistory = new log_office();
                        logSysHistory.insertLog(oidNamaBada.getOID(), ditail, "view_nama_badan", username, urlaction, Long.parseLong(userid));

                        msgString = "" + Command.INSERT_SUCCES;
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
                        ViewUser entViewUser = new ViewUser();
                        long oid = pstNamaBadan.updateExc(this.entNamaBadan,typein);

                        String ditail = "";
                        String urlaction = "";

                        if (typein.equals("WajipPajak")) {
                            urlaction = "http://localhost:8080/dTaxintegration/badanId=" + entNamaBadan.getOID() + "&username=" + username + "&userid=" + userid + "&typein='newwp'";
                            ditail = "npwpd : " + entNamaBadan.getNbNPWPD() + " | nik : " + entNamaBadan.getNoIdentitas() + " | nama wajip pajak : " + entNamaBadan.getNbNama()
                                    + " | telepon : " + entNamaBadan.getnNoTelepon() + " | alamat : " + entNamaBadan.getNbAlamat() + " | kabupaten : " + entNamaBadan.getNbKabupaten()
                                    + " | kecamatan : " + entNamaBadan.getNbKecamatan() + " | kelurahan : " + entNamaBadan.getNbKelurahan() + "|status="+ entNamaBadan.getRegStatus();
                        } else {
                            urlaction = "http://localhost:8080/dTaxintegration/badanId=" + entNamaBadan.getOID() + "&username=" + username + "&userid=" + userid + "&typein=''";
                            ditail = "npwpd : " + entNamaBadan.getNbNPWPD() + " | nama wajip pajak : " + entNamaBadan.getNbNama() + " | nama badan : " + entNamaBadan.getNbNamaBadan()
                                    + " email : " + entNamaBadan.getNemail() + " | telepon : " + entNamaBadan.getnNoTelepon() + " | alamat : " + entNamaBadan.getNbAlamat() + " | kabupaten : " + entNamaBadan.getNbKabupaten()
                                    + " | kecamatan : " + entNamaBadan.getNbKecamatan() + " | kelurahan : " + entNamaBadan.getNbKelurahan() + " | tahun daftar : " + entNamaBadan.getTahunDaftar() + ""
                                    + " | ni ijin : " + entNamaBadan.getNoIjin() + " | tahun beroperasi : " + entNamaBadan.getTahunBeroperasi() + " | jenis usaha : " + entNamaBadan.getNbJenisUsaha() + ""
                                    + " | tarif : " + entNamaBadan.getNbTarif() + " | status usaha : " + entNamaBadan.getStatusUsaha() + " | keterangan : " + entNamaBadan.getKeterangan() + "|status="+ entNamaBadan.getRegStatus();
                        }

                        log_office logSysHistory = new log_office();
                        logSysHistory.updatetLog(entNamaBadan.getOID(), ditail, "view_nama_badan", username, urlaction, Long.parseLong(userid));
                        msgString = "" + Command.UPDATE_SUCCES;
                    } catch (DBException dbexc) {
                        excCode = dbexc.getErrorCode();
                        msgString = getSystemMessage(excCode);
                    } catch (Exception exc) {
                        msgString = getSystemMessage(I_DBExceptionInfo.UNKNOWN);
                    }

                }
                break;

            case Command.EDIT:
                if (oidNamaBadan != 0) {
                    try {
                        entNamaBadan = PstNamaBadan.fetchExc(oidNamaBadan);
                    } catch (DBException dbexc) {
                        excCode = dbexc.getErrorCode();
                        msgString = getSystemMessage(excCode);
                    } catch (Exception exc) {
                        msgString = getSystemMessage(I_DBExceptionInfo.UNKNOWN);
                    }
                }
                break;

            case Command.ASK:
                if (oidNamaBadan != 0) {
                    try {
                        entNamaBadan = PstNamaBadan.fetchExc(oidNamaBadan);
                    } catch (DBException dbexc) {
                        excCode = dbexc.getErrorCode();
                        msgString = getSystemMessage(excCode);
                    } catch (Exception exc) {
                        msgString = getSystemMessage(I_DBExceptionInfo.UNKNOWN);
                    }
                }
                break;

            case Command.DELETE:
                if (oidNamaBadan != 0) {
                    try {
                        long oid = PstNamaBadan.deleteExc(oidNamaBadan);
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
