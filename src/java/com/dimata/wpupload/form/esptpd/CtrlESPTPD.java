/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.dimata.wpupload.form.esptpd;

import com.dimata.common.entity.system.PstSystemProperty;
import com.dimata.qdep.db.DBException;
import com.dimata.qdep.db.OIDFactory;
import com.dimata.qdep.form.Control;
import com.dimata.qdep.form.FRMMessage;
import com.dimata.qdep.form.FRMQueryString;
import com.dimata.qdep.system.I_DBExceptionInfo;
import com.dimata.util.Command;
import com.dimata.util.Formater;
import com.dimata.util.lang.I_Language;
import com.dimata.wpupload.entity.angsuran.MappingAngsuran;
import com.dimata.wpupload.entity.angsuran.PstMappingAngsuran;
import com.dimata.wpupload.entity.esptpd.ESPTPD;
import com.dimata.wpupload.entity.esptpd.PstESPTPD;
import com.dimata.wpupload.logoffice.log_office;
import java.util.Date;
import javax.servlet.http.HttpServletRequest;

/**
 *
 * @author Ardiadi
 */
public class CtrlESPTPD extends Control implements I_Language {
    public static int RSLT_OK = 0;
    public static int RSLT_UNKNOWN_ERROR = 1;
    public static int RSLT_EST_CODE_EXIST = 2;
    public static int RSLT_FORM_INCOMPLETE = 3;
    public static String[][] resultText = {
	{"Berhasil", "Tidak dapat diproses", "NoPerkiraan sudah ada", "Data tidak lengkap"},
	{"Succes", "Can not process", "Estimation code exist", "Data incomplete"}
    };
    private int start;
    private long actionRespon;
    private String msgString;
    private ESPTPD entESPTPD;
    private PstESPTPD pstESPTPD;
    private FrmESPTPD frmESPTPD;
    int language = LANGUAGE_DEFAULT;

    public CtrlESPTPD(HttpServletRequest request) {
	msgString = "";
	entESPTPD = new ESPTPD();
	try {
	    pstESPTPD = new PstESPTPD(0);
	} catch (Exception e) {;
	}
	frmESPTPD = new FrmESPTPD(request, entESPTPD);
    }

    private String getSystemMessage(int msgCode) {
	switch (msgCode) {
	    case I_DBExceptionInfo.MULTIPLE_ID:
		this.frmESPTPD.addError(frmESPTPD.FRM_FIELD_E_NPWPD, resultText[language][RSLT_EST_CODE_EXIST]);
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

    public ESPTPD getESPTPD() {
	return entESPTPD;
    }

    public FrmESPTPD getForm() {
	return frmESPTPD;
    }

    public String getMessage() {
	return msgString;
    }

    public int getStart() {
	return start;
    }
    
    public long getStatus() {
	return actionRespon;
    }

    /**
     * menambah tagihan pada db
     * @param cmd -> aksi CRUD
     * @param oidESPTPD -> oid tagihan, terisi saat edit
     * @param request
     * @param jmlhangsur -> jumlah angsuran
     * @param id_badan -> id badan child
     * @param geneoid -> oid tagihan
     * @param username
     * @param userid
     * @param noSkpd -> no skpd
     * @return 
     */
    public int action(int cmd, long oidESPTPD, HttpServletRequest request,int jmlhangsur,long id_badan,long geneoid,String username,String userid,String noSkpd) {
	msgString = "";
	int excCode = I_DBExceptionInfo.NO_EXCEPTION;
	int rsCode = RSLT_OK;
	switch (cmd) {
	    case Command.ADD:
	    break;

	    case Command.SAVE:
		if (oidESPTPD != 0) {
		    try {
			entESPTPD = PstESPTPD.fetchExc(oidESPTPD);
		    } catch (Exception exc) {
		    }
		}

		frmESPTPD.requestEntityObject(entESPTPD,jmlhangsur,request,geneoid,noSkpd);//

		if (frmESPTPD.errorSize() > 0) {
		    msgString = FRMMessage.getMsg(FRMMessage.MSG_INCOMPLATE);
		    return RSLT_FORM_INCOMPLETE;
		}

		if (entESPTPD.getOID() == 0) {
		    try {
			String getSecondCommand = FRMQueryString.requestString(request, "secondCommand");
			Date currentDate = new Date();
			//String noSPTPD = String.valueOf(OIDFactory.generateOID());
			//String noSSPD = String.valueOf(OIDFactory.generateOID());
                        if(entESPTPD.getTypeLaporan() != 1){
                            //entESPTPD.setETglInput(Formater.reFormatDate(currentDate, "yyyy-MM-dd HH:mm:ss"));
                        }else{
                            //update status doc if skpdkb
                            String wherClause = "`"+PstESPTPD.fieldNames[PstESPTPD.FLD_MASA_PAJAK]+"` = '"+entESPTPD.getEMasaPajak()+"' "
                                    + "and `"+PstESPTPD.fieldNames[PstESPTPD.FLD_TAHUN_PAJAK]+"`= '"+entESPTPD.getETahunPajak()+"' "
                                    + "and `"+PstESPTPD.fieldNames[PstESPTPD.FLD_NPWPD]+"` = '"+entESPTPD.getENPWPD()+"' "
                                    + "and `"+PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_PAJAK]+"` = '"+entESPTPD.getTypePajak()+"'";
                                    if(pstESPTPD.checkDatatagihan(wherClause)){
                                        pstESPTPD.upStatusDocSkpdkb(wherClause);
                                    }
                        }
                        entESPTPD.setETglUbah(Formater.reFormatDate(currentDate, "yyyy-MM-dd HH:mm:ss"));
			//entESPTPD.setENoSPTPD(noSPTPD);
			//entESPTPD.setENoSSPD(noSSPD);
                        
			
                        int existData = 0;
                        if (jmlhangsur!=0) {
                            existData = 0;
                        }else{
                            existData = PstESPTPD.checkExistData(0, 0,"`view_e_sptpd`."+
				PstESPTPD.fieldNames[PstESPTPD.FLD_NPWPD]+"='"+entESPTPD.getENPWPD()+"' "
				+ "AND `view_e_sptpd`."+PstESPTPD.fieldNames[PstESPTPD.FLD_TAHUN_PAJAK]+"='"+entESPTPD.getETahunPajak()+"' "
				+ "AND `view_e_sptpd`."+PstESPTPD.fieldNames[PstESPTPD.FLD_MASA_PAJAK]+"='"+entESPTPD.getEMasaPajak()+"'"
				+ "AND `view_e_sptpd`."+PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_PAJAK]+"='"+entESPTPD.getEKodePajak()+"'"
                                + "AND `view_e_sptpd`."+PstESPTPD.fieldNames[PstESPTPD.FLD_ID_NAMA_BADAN]+"= '"+entESPTPD.getIdNamaBadan()+"'"
                                + "AND `view_e_sptpd`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_LAPORAN]+"` = "+entESPTPD.getTypeLaporan()+""
                                + " AND `view_e_sptpd`."+PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_PAJAK]+" = "+entESPTPD.getTypePajak()+"","");
                        }
                        actionRespon = 0;
			if(existData==0){
                           
			    actionRespon = pstESPTPD.insertExc(this.entESPTPD,jmlhangsur);//
                            if(jmlhangsur!=0){//memasukan angsuran ke tb_mapping_angsuran
                                Long idParentTgh = FRMQueryString.requestLong(request, "ID_TGH_ANGSUR_PARENT");
                                MappingAngsuran entasur = new MappingAngsuran();
                                entasur.setIdSptpd(entESPTPD.geteOid());
                                entasur.setIdParent(idParentTgh);
                                PstMappingAngsuran.insertExc(entasur);
                            }
			    msgString = "SUCCESS";
                            
                            String ditail = "Denda : "+entESPTPD.getEDenda()+" |Harus Bayar : "+entESPTPD.getEHarusBayar()+" ";
                            String urlaction = "http://localhost:8080/dTaxintegration/phrbackoffice/wp-hitungdenda.jsp&command=80&username="+username+"&userid="+userid+"";
                            log_office logSysHistory = new log_office();
                            logSysHistory.insertLog(geneoid, ditail, "view_e_sptpd" , username, urlaction, Long.parseLong(userid));
			}else{
			    if(getSecondCommand.length() == 0){
				msgString = "EXIST";
			    }else{
				actionRespon = pstESPTPD.updateExcCustom(this.entESPTPD);
			    }
			    
			}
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
			long oid = pstESPTPD.updateExc(this.entESPTPD);
		    } catch (DBException dbexc) {
			excCode = dbexc.getErrorCode();
			msgString = getSystemMessage(excCode);
		    } catch (Exception exc) {
			msgString = getSystemMessage(I_DBExceptionInfo.UNKNOWN);
		    }
		}
	    break;

	    case Command.EDIT:
		if (oidESPTPD != 0) {
		    try {
			entESPTPD = PstESPTPD.fetchExc(oidESPTPD);
		    } catch (DBException dbexc) {
			excCode = dbexc.getErrorCode();
			msgString = getSystemMessage(excCode);
		    } catch (Exception exc) {
			msgString = getSystemMessage(I_DBExceptionInfo.UNKNOWN);
		    }
		}else{
                    try {
			long oid = pstESPTPD.updateangsuran(this.entESPTPD,id_badan);
		    } catch (DBException dbexc) {
			excCode = dbexc.getErrorCode();
			msgString = getSystemMessage(excCode);
		    } catch (Exception exc) {
			msgString = getSystemMessage(I_DBExceptionInfo.UNKNOWN);
		    }
                }
	    break;

	    case Command.ASK:
		if (oidESPTPD != 0) {
		    try {
			entESPTPD = PstESPTPD.fetchExc(oidESPTPD);
		    } catch (DBException dbexc) {
			excCode = dbexc.getErrorCode();
			msgString = getSystemMessage(excCode);
		    } catch (Exception exc) {
			msgString = getSystemMessage(I_DBExceptionInfo.UNKNOWN);
		    }
		}
	    break;

	    case Command.DELETE:
		if (oidESPTPD != 0) {
		    try {
			long oid = PstESPTPD.deleteExc(oidESPTPD);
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
    
    /**
     * Insert Tagihan untuk Reklame
     * @param cmd -> aksi CRUD
     * @param oidESPTPD -> -> oid tagihan, terisi saat edit
     * @param request
     * @param jmlhangsur -> jumlah Angsur
     * @param id_badan -> ID nama badan anak
     * @param geneoid -> kode is sptpd
     * @param username -> user name yang login
     * @param userid -> user id yang login
     * @param noSkpd -> no sptpd
     * @return 
     */
    public int actionForReklame(int cmd, long oidESPTPD, HttpServletRequest request,int jmlhangsur,long id_badan,long geneoid,String username,String userid,String noSkpd) {
	msgString = "";
	int excCode = I_DBExceptionInfo.NO_EXCEPTION;
	int rsCode = RSLT_OK;
	switch (cmd) {
	    case Command.ADD:
	    break;

	    case Command.SAVE:
		if (oidESPTPD != 0) {
		    try {
			entESPTPD = PstESPTPD.fetchExc(oidESPTPD);
		    } catch (Exception exc) {
		    }
		}

		frmESPTPD.requestEntityObject(entESPTPD,jmlhangsur,request,geneoid,noSkpd);//

		if (frmESPTPD.errorSize() > 0) {
		    msgString = FRMMessage.getMsg(FRMMessage.MSG_INCOMPLATE);
		    return RSLT_FORM_INCOMPLETE;
		}

		if (entESPTPD.getOID() == 0) {
		    try {
			String getSecondCommand = FRMQueryString.requestString(request, "secondCommand");
			Date currentDate = new Date();
			//String noSPTPD = String.valueOf(OIDFactory.generateOID());
			//String noSSPD = String.valueOf(OIDFactory.generateOID());
                        if(entESPTPD.getTypeLaporan() != 1){
                            //entESPTPD.setETglInput(Formater.reFormatDate(currentDate, "yyyy-MM-dd HH:mm:ss"));
                        }else{
                            //update status doc fi skpdkb
                            String wherClause = "`"+PstESPTPD.fieldNames[PstESPTPD.FLD_MASA_PAJAK]+"` = '"+entESPTPD.getEMasaPajak()+"' "
                                    + "and `"+PstESPTPD.fieldNames[PstESPTPD.FLD_TAHUN_PAJAK]+"`= '"+entESPTPD.getETahunPajak()+"' "
                                    + "and `"+PstESPTPD.fieldNames[PstESPTPD.FLD_NPWPD]+"` = '"+entESPTPD.getENPWPD()+"' "
                                    + "and `"+PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_PAJAK]+"` = '"+entESPTPD.getTypePajak()+"'";
                                    if(pstESPTPD.checkDatatagihan(wherClause)){
                                       // pstESPTPD.upStatusDocSkpdkb(wherClause);
                                    }
                        }
                        entESPTPD.setETglUbah(Formater.reFormatDate(currentDate, "yyyy-MM-dd HH:mm:ss"));
                        entESPTPD.setTanggal_terima(Formater.reFormatDate(currentDate, "yyyy-MM-dd HH:mm:ss"));
			//entESPTPD.setENoSPTPD(noSPTPD);
			//entESPTPD.setENoSSPD(noSSPD);
                        
			
                        int existData = 0;
                        if (jmlhangsur!=0) {
                            existData = 0;
                        }else{
                        
                        }
                        actionRespon = 0;
                           
                        actionRespon = pstESPTPD.insertExc(this.entESPTPD,jmlhangsur);//
                        msgString = "SUCCESS";

                        String ditail = "Denda : "+entESPTPD.getEDenda()+" |Harus Bayar : "+entESPTPD.getEHarusBayar()+" ";
                        String urlaction = "http://localhost:8080/dTaxintegration/phrbackoffice/wp-hitungdenda.jsp&command=80&username="+username+"&userid="+userid+"";
                        log_office logSysHistory = new log_office();
                        logSysHistory.insertLog(geneoid, ditail, "view_e_sptpd" , username, urlaction, Long.parseLong(userid));
			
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
			long oid = pstESPTPD.updateExc(this.entESPTPD);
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
    
    /**
     * insert tagiha jbb
     * @param cmd
     * @param oidESPTPD
     * @param request
     * @param jmlhangsur
     * @param id_badan
     * @param geneoid
     * @param username
     * @param userid
     * @param noSkpd
     * @return 
     */
    public int actionForReklameJbb(int cmd, long oidESPTPD, HttpServletRequest request,int jmlhangsur,long id_badan,long geneoid,String username,String userid,String noSkpd) {
	msgString = "";
	int excCode = I_DBExceptionInfo.NO_EXCEPTION;
	int rsCode = RSLT_OK;
	switch (cmd) {
	    case Command.ADD:
	    break;

	    case Command.SAVE:
		if (oidESPTPD != 0) {
		    try {
			entESPTPD = PstESPTPD.fetchExc(oidESPTPD);
		    } catch (Exception exc) {
		    }
		}

		frmESPTPD.requestEntityObjectJbb(entESPTPD,jmlhangsur,request,geneoid,noSkpd);//

		if (frmESPTPD.errorSize() > 0) {
		    msgString = FRMMessage.getMsg(FRMMessage.MSG_INCOMPLATE);
		    return RSLT_FORM_INCOMPLETE;
		}

		if (entESPTPD.getOID() == 0) {
		    try {
			String getSecondCommand = FRMQueryString.requestString(request, "secondCommand");
			Date currentDate = new Date();
                        if(entESPTPD.getTypeLaporan() != 1){
                            //entESPTPD.setETglInput(Formater.reFormatDate(currentDate, "yyyy-MM-dd HH:mm:ss"));
                        }else{
                            //update status doc fi skpdkb
                            String wherClause = "`"+PstESPTPD.fieldNames[PstESPTPD.FLD_MASA_PAJAK]+"` = '"+entESPTPD.getEMasaPajak()+"' "
                                    + "and `"+PstESPTPD.fieldNames[PstESPTPD.FLD_TAHUN_PAJAK]+"`= '"+entESPTPD.getETahunPajak()+"' "
                                    + "and `"+PstESPTPD.fieldNames[PstESPTPD.FLD_NPWPD]+"` = '"+entESPTPD.getENPWPD()+"' "
                                    + "and `"+PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_PAJAK]+"` = '"+entESPTPD.getTypePajak()+"'";
                                    if(pstESPTPD.checkDatatagihan(wherClause)){
                                    }
                        }
                        entESPTPD.setETglUbah(Formater.reFormatDate(currentDate, "yyyy-MM-dd HH:mm:ss"));
                        entESPTPD.setTanggal_terima(Formater.reFormatDate(currentDate, "yyyy-MM-dd HH:mm:ss"));
                        
                        int existData = 0;
                        if (jmlhangsur!=0) {
                            existData = 0;
                        }else{
                        
                        }
                        
                        actionRespon = 0;
                        actionRespon = pstESPTPD.insertExc(this.entESPTPD,jmlhangsur);//
                        msgString = "SUCCESS";
                        String ditail = "Denda : "+entESPTPD.getEDenda()+" |Harus Bayar : "+entESPTPD.getEHarusBayar()+" ";
                        String urlaction = "http://localhost:8080/dTaxintegration/phrbackoffice/wp-hitungdenda.jsp&command=80&username="+username+"&userid="+userid+"";
                        log_office logSysHistory = new log_office();
                        logSysHistory.insertLog(geneoid, ditail, "view_e_sptpd" , username, urlaction, Long.parseLong(userid));
			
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
			long oid = pstESPTPD.updateExc(this.entESPTPD);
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
    
    /**
     * menambah tagihan denda pada reklame
     * @param cmd
     * @param oidESPTPD
     * @param request
     * @param jmlhangsur
     * @param id_badan
     * @param geneoid
     * @param username
     * @param userid
     * @param noSkpd
     * @return 
     */
    public int actionForReklameDenda(int cmd, long oidESPTPD, HttpServletRequest request,int jmlhangsur,long id_badan,long geneoid,String username,String userid,String noSkpd) {
	msgString = "";
	int excCode = I_DBExceptionInfo.NO_EXCEPTION;
	int rsCode = RSLT_OK;
	switch (cmd) {
	    case Command.ADD:
	    break;

	    case Command.SAVE:
		if (oidESPTPD != 0) {
		    try {
			entESPTPD = PstESPTPD.fetchExc(oidESPTPD);
		    } catch (Exception exc) {
		    }
		}

		frmESPTPD.requestEntityObjectDenda(entESPTPD,jmlhangsur,request,geneoid,noSkpd);//

		if (frmESPTPD.errorSize() > 0) {
		    msgString = FRMMessage.getMsg(FRMMessage.MSG_INCOMPLATE);
		    return RSLT_FORM_INCOMPLETE;
		}

		if (entESPTPD.getOID() == 0) {
		    try {
			String getSecondCommand = FRMQueryString.requestString(request, "secondCommand");
			Date currentDate = new Date();
                        if(entESPTPD.getTypeLaporan() != 1){
                            //entESPTPD.setETglInput(Formater.reFormatDate(currentDate, "yyyy-MM-dd HH:mm:ss"));
                        }else{
                            //update status doc fi skpdkb
                            String wherClause = "`"+PstESPTPD.fieldNames[PstESPTPD.FLD_MASA_PAJAK]+"` = '"+entESPTPD.getEMasaPajak()+"' "
                                    + "and `"+PstESPTPD.fieldNames[PstESPTPD.FLD_TAHUN_PAJAK]+"`= '"+entESPTPD.getETahunPajak()+"' "
                                    + "and `"+PstESPTPD.fieldNames[PstESPTPD.FLD_NPWPD]+"` = '"+entESPTPD.getENPWPD()+"' "
                                    + "and `"+PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_PAJAK]+"` = '"+entESPTPD.getTypePajak()+"'";
                                    if(pstESPTPD.checkDatatagihan(wherClause)){
                                    }
                        }
                        entESPTPD.setETglUbah(Formater.reFormatDate(currentDate, "yyyy-MM-dd HH:mm:ss"));
                        entESPTPD.setTanggal_terima(Formater.reFormatDate(currentDate, "yyyy-MM-dd HH:mm:ss"));
                        
                        int existData = 0;
                        if (jmlhangsur!=0) {
                            existData = 0;
                        }else{
                        
                        }
                        
                        actionRespon = 0;
                        entESPTPD.setEHarusBayar(entESPTPD.getEDenda());
                        actionRespon = pstESPTPD.insertExc(this.entESPTPD,jmlhangsur);//
                        msgString = "SUCCESS";
                        String ditail = "Denda : "+entESPTPD.getEDenda()+" |Harus Bayar : "+entESPTPD.getEHarusBayar()+" ";
                        String urlaction = "http://localhost:8080/dTaxintegration/phrbackoffice/wp-hitungdenda.jsp&command=80&username="+username+"&userid="+userid+"";
                        log_office logSysHistory = new log_office();
                        logSysHistory.insertLog(geneoid, ditail, "view_e_sptpd" , username, urlaction, Long.parseLong(userid));
			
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
			long oid = pstESPTPD.updateExc(this.entESPTPD);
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
