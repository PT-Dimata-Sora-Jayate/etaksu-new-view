/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.dimata.wpupload.entity.webServices;

import com.dimata.common.entity.logger.LogSysHistory;
import com.dimata.dtaxintegration.entity.loghistory.PstLogHistoryTransaksi;
import com.dimata.qdep.db.DBException;
import com.dimata.qdep.db.DBHandler;
import com.dimata.qdep.db.DBResultSet;
import com.dimata.qdep.db.I_DBInterface;
import com.dimata.qdep.db.I_DBType;
import com.dimata.qdep.entity.Entity;
import com.dimata.qdep.entity.I_PersintentExc;
import com.dimata.util.Command;
import com.dimata.util.lang.I_Language;
import com.dimata.webclient.AppSetting;
import com.dimata.wpupload.entity.esptpd.PstViewSudahBayar;
import com.dimata.wpupload.entity.wpnamabadan.PstNamaBadan;
import com.dimata.wpupload.entity.wpuser.PstAppUserWP;
import com.dimata.wpupload.form.esptpd.FrmESPTPD;
import com.dimata.wpupload.logoffice.log_office;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.text.SimpleDateFormat;
import java.util.Vector;

/**
 *
 * @author Ardiadi
 */
public class PstESPTPD extends DBHandler implements I_DBInterface, I_DBType, I_PersintentExc, I_Language {

    public static final String TBL_ESPTPD = "view_e_sptpd_api";//"view_e_sptpd";
    public static final String TBL_INTERGRASI = "integrasi_pembayaran_phr_bank_api";
    public static final int FLD_NPWPD = 0;
    public static final int FLD_TGL_INPUT = 1;
    public static final int FLD_MASA_PAJAK = 2;
    public static final int FLD_TAHUN_PAJAK = 3;
    public static final int FLD_TGL_REKAM = 4;
    public static final int FLD_NIP_REKAM = 5;
    public static final int FLD_ID_REKAM = 6;
    public static final int FLD_TGL_UBAH = 7;
    public static final int FLD_NIP_UBAH = 8;
    public static final int FLD_ID_UBAH = 9;
    public static final int FLD_JUMLAH_OMZET = 10;
    public static final int FLD_TARIF = 11;
    public static final int FLD_JUMLAH_PAJAK = 12;
    public static final int FLD_SERVICE_TAX = 13;
    public static final int FLD_DENDA = 14;
    public static final int FLD_PENGURANGAN = 15;
    public static final int FLD_HARUS_DIBAYAR = 16;
    public static final int FLD_KETERANGAN = 17;
    public static final int FLD_KODE_PAJAK = 18;
    public static final int FLD_NO_REKENING = 19;
    public static final int FLD_NO_SUBREKENING = 20;
    public static final int FLD_KODE_LOKASI = 21;
    public static final int FLD_NO_SPTPD = 22;
    public static final int FLD_NO_SSPD = 23;
    public static final int FLD_STATUS_LAPOR = 24;
    public static final int FLD_STATUS_DOC =25;
    public static final int FLD_ID_NAMA_BADAN =26;
    public static final int FLD_TYPE_LAPORAN =27;
    //KODE_ID_ESPTPD
    public static final int FLD_KODE_ID_ESPTPD =28;
    public static final int FLD_JATUH_TEMPO =29;
    public static final int FLD_TYPE_PAJAK =30;
    //add 311019 2017.132
    public static final int FLD_NO_SKPD = 31;
    public static final int FLD_OID_ABT_KODE =32;
    
    public static String[] fieldNames = {
        "NPWPD",//1
        "TGL_INPUT",//2
        "MASA_PAJAK",//3
        "TAHUN_PAJAK",//4
        "TGL_REKAM",//5
        "NIP_REKAM",//6
        "ID_REKAM",//7
        "TGL_UBAH",//8
        "NIP_UBAH",//9
        "ID_UBAH",//10
        "JUMLAH_OMZET",//11
        "TARIF",//12
        "JUMLAH_PAJAK",//13
        "SERVICE_TAX",//14
        "DENDA",//15
        "PENGURANGAN",//16
        "HARUS_DIBAYAR",//17
        "KETERANGAN",//18
        "KODE_PAJAK",//19
        "NO_REKENING",//20
        "NO_SUBREKENING",//21
        "KODE_LOKASI",//22
        "NO_SPTPD",//23
        "NO_SSPD",//24
        "STATUS_LAPOR",//25
        "STATUS_DOC",//26
        "ID_NAMA_BADAN",//27
        "TYPE_LAPORAN",//28
        //
        "KODE_ID_ESPTPD",//29
        "JATUH_TEMPO",//30
        "TYPE_PAJAK",//31
        //add 311019 2017.132
        "NO_SKPD",//32
        "OID_ABT_KODE"//33
    };

    public static int[] fieldTypes = {
        TYPE_STRING,
        TYPE_DATE,
        TYPE_STRING,
        TYPE_STRING,
        TYPE_DATE,
        TYPE_STRING,
        TYPE_STRING,
        TYPE_DATE,
        TYPE_STRING,
        TYPE_STRING,
        TYPE_STRING,
        TYPE_FLOAT,
        TYPE_FLOAT,
        TYPE_FLOAT,
        TYPE_FLOAT,
        TYPE_FLOAT,
        TYPE_FLOAT,
        TYPE_STRING,
        TYPE_STRING,
        TYPE_STRING,
        TYPE_STRING,
        TYPE_STRING,
        TYPE_STRING,
        TYPE_STRING,
        TYPE_INT,
        TYPE_INT,
        TYPE_LONG,
        TYPE_INT,
        //
        TYPE_INT,
        TYPE_DATE,
        TYPE_INT,
        //add 311019 2017.132
        TYPE_STRING,
        TYPE_LONG
    };

    public PstESPTPD() {
    }

    public PstESPTPD(int i) throws DBException {
        super(new PstESPTPD());
    }

    public PstESPTPD(String sOid) throws DBException {
        super(new PstESPTPD(0));
        if (!locate(sOid)) {
            throw new DBException(this, DBException.RECORD_NOT_FOUND);
        } else {
            return;
        }
    }

    public PstESPTPD(long lOid) throws DBException {
        super(new PstESPTPD(0));
        String sOid = "0";
        try {
            sOid = String.valueOf(lOid);
        } catch (Exception e) {
            throw new DBException(this, DBException.RECORD_NOT_FOUND);
        }
        if (!locate(sOid)) {
            throw new DBException(this, DBException.RECORD_NOT_FOUND);
        } else {
            return;
        }
    }

    public int getFieldSize() {
        return fieldNames.length;
    }

    public String getTableName() {
        return TBL_ESPTPD;
    }

    public String[] getFieldNames() {
        return fieldNames;
    }

    public int[] getFieldTypes() {
        return fieldTypes;
    }

    public String getPersistentName() {
        return new PstESPTPD().getClass().getName();
    }

    public static ESPTPD fetchExc(long oid) throws DBException {
        try {
            ESPTPD entESPTPD = new ESPTPD();
            PstESPTPD pstESPTPD = new PstESPTPD(oid);
            entESPTPD.setENPWPD(pstESPTPD.getString(FLD_NPWPD));
            entESPTPD.setETglInput(pstESPTPD.getDate(FLD_TGL_INPUT));
            entESPTPD.setEMasaPajak(pstESPTPD.getString(FLD_MASA_PAJAK));
            entESPTPD.setETahunPajak(pstESPTPD.getString(FLD_TAHUN_PAJAK));
            entESPTPD.setETglRekam(pstESPTPD.getDate(FLD_TGL_REKAM));
            entESPTPD.setENIPRekam(pstESPTPD.getString(FLD_NIP_REKAM));
            entESPTPD.setEIdRekam(pstESPTPD.getString(FLD_ID_REKAM));
            entESPTPD.setETglUbah(pstESPTPD.getDate(FLD_TGL_UBAH));
            entESPTPD.setENIPUbah(pstESPTPD.getString(FLD_NIP_UBAH));
            entESPTPD.setEIDUbah(pstESPTPD.getString(FLD_ID_UBAH));
            entESPTPD.setEJumlahOmzet(pstESPTPD.getString(FLD_JUMLAH_OMZET));
            entESPTPD.setETarif(pstESPTPD.getdouble(FLD_TARIF));
            entESPTPD.setEJumlahPajak(pstESPTPD.getdouble(FLD_JUMLAH_PAJAK));
            entESPTPD.setEServiceTax(pstESPTPD.getdouble(FLD_SERVICE_TAX));
            entESPTPD.setEDenda(pstESPTPD.getdouble(FLD_DENDA));
            entESPTPD.setEPengurangan(pstESPTPD.getdouble(FLD_PENGURANGAN));
            entESPTPD.setEHarusBayar(pstESPTPD.getdouble(FLD_HARUS_DIBAYAR));
            entESPTPD.setEKeterangan(pstESPTPD.getString(FLD_KETERANGAN));
            entESPTPD.setEKodePajak(pstESPTPD.getString(FLD_KODE_PAJAK));
            entESPTPD.setENoRekening(pstESPTPD.getString(FLD_NO_REKENING));
            entESPTPD.setENoSubrekening(pstESPTPD.getString(FLD_NO_SUBREKENING));
            entESPTPD.setEKodeLokasi(pstESPTPD.getString(FLD_KODE_LOKASI));
            entESPTPD.setENoSPTPD(pstESPTPD.getString(FLD_NO_SPTPD));
            entESPTPD.setENoSSPD(pstESPTPD.getString(FLD_NO_SSPD));
            entESPTPD.setStatusDoc(pstESPTPD.getInt(FLD_STATUS_DOC));
            entESPTPD.setStatusLapor(pstESPTPD.getInt(FLD_STATUS_LAPOR));
            entESPTPD.setIdNamaBadan(pstESPTPD.getLong(FLD_ID_NAMA_BADAN));
            entESPTPD.setTypeLaporan(pstESPTPD.getInt(FLD_TYPE_LAPORAN));
            return entESPTPD;
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstESPTPD(0), DBException.UNKNOWN);
        }
    }

    public long fetchExc(Entity entity) throws Exception {
        ESPTPD entESPTPD = fetchExc(entity.getOID());
        entity = (Entity) entESPTPD;
        return entESPTPD.getOID();
    }
    public static synchronized long updateangsuran(ESPTPD entESPTPD,long id_badan) throws DBException {
        DBResultSet dbrs = null;
        int result=1;
        try {
            String sql = "UPDATE "
                    + "`view_e_sptpd` "
                    + "INNER JOIN `view_simpatda_belum_bayar` "
                    + "SET `STATUS_DOC` = 2 "
                    + "WHERE `ID_NAMA_BADAN` = "+id_badan+" "
                    + "AND `view_simpatda_belum_bayar`.`kode_id` = `view_e_sptpd`.`KODE_ID_ESPTPD`";
            int Result = DBHandler.execUpdate(sql);
            
        } catch (Exception e) {
            result = 0;
        } finally {
            DBResultSet.close(dbrs);
        }
        return result;
    }
        
    public static synchronized long updateExc(ESPTPD entESPTPD) throws DBException {
        try {
            if (entESPTPD.getOID() != 0) {
                PstESPTPD pstESPTPD = new PstESPTPD(entESPTPD.getOID());
                //pstESPTPD.setDate(FLD_TGL_INPUT, entESPTPD.getETglInput());
                //pstESPTPD.setString(FLD_MASA_PAJAK, entESPTPD.getEMasaPajak());
                //pstESPTPD.setString(FLD_TAHUN_PAJAK, entESPTPD.getETahunPajak());
                //pstESPTPD.setDate(FLD_TGL_REKAM, entESPTPD.getETglRekam());
                //pstESPTPD.setString(FLD_NIP_REKAM, entESPTPD.getENIPRekam());
                //pstESPTPD.setString(FLD_ID_REKAM, entESPTPD.getEIdRekam());
                pstESPTPD.setDate(FLD_TGL_UBAH, entESPTPD.getETglUbah());
                pstESPTPD.setString(FLD_NIP_UBAH, entESPTPD.getENIPUbah());
                pstESPTPD.setString(FLD_ID_UBAH, entESPTPD.getEIDUbah());
                pstESPTPD.setString(FLD_JUMLAH_OMZET, entESPTPD.getEJumlahOmzet());
                pstESPTPD.setDouble(FLD_TARIF, entESPTPD.getETarif());
                pstESPTPD.setDouble(FLD_JUMLAH_PAJAK, entESPTPD.getEJumlahPajak());
                pstESPTPD.setDouble(FLD_SERVICE_TAX, entESPTPD.getEServiceTax());
                pstESPTPD.setDouble(FLD_DENDA, entESPTPD.getEDenda());
                pstESPTPD.setDouble(FLD_PENGURANGAN, entESPTPD.getEPengurangan());
                pstESPTPD.setDouble(FLD_HARUS_DIBAYAR, entESPTPD.getEHarusBayar());
                pstESPTPD.setString(FLD_KETERANGAN, entESPTPD.getEKeterangan());
                pstESPTPD.setString(FLD_KODE_PAJAK, entESPTPD.getEKodePajak());
                pstESPTPD.setString(FLD_NO_REKENING, entESPTPD.getENoRekening());
                pstESPTPD.setString(FLD_NO_SUBREKENING, entESPTPD.getENoSubrekening());
                pstESPTPD.setString(FLD_KODE_LOKASI, entESPTPD.getEKodeLokasi());
                pstESPTPD.setString(FLD_NO_SPTPD, entESPTPD.getENoSPTPD());
                pstESPTPD.setString(FLD_NO_SSPD, entESPTPD.getENoSSPD());
                pstESPTPD.setInt(FLD_STATUS_DOC, entESPTPD.getStatusDoc());
                pstESPTPD.setInt(FLD_STATUS_LAPOR, entESPTPD.getStatusLapor());
                pstESPTPD.setLong(FLD_ID_NAMA_BADAN, entESPTPD.getIdNamaBadan());
                pstESPTPD.update();
                return entESPTPD.getOID();
            }
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstESPTPD(0), DBException.UNKNOWN);
        }
        return 0;
    }

    public static synchronized long updateExcCustom(ESPTPD entESPTPD) throws DBException {
        Connection connection = null;
        Statement statement = null;
        try {
            if (entESPTPD.getENPWPD().length() != 0) {

                connection = getConnection();
                statement = getStatement(connection);
                SimpleDateFormat simpledateformat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
                String SqlUpdate = ""
                        + "UPDATE " + TBL_ESPTPD + " SET "
                        + fieldNames[FLD_TGL_UBAH] + " = TO_DATE('" + simpledateformat.format(entESPTPD.getETglUbah()) + "', 'YYYY-MM-DD HH24:MI:SS'), "
                        + fieldNames[FLD_NIP_UBAH] + " = '" + entESPTPD.getENIPUbah() + "', "
                        + fieldNames[FLD_ID_UBAH] + " = '" + entESPTPD.getEIDUbah() + "', "
                        + fieldNames[FLD_JUMLAH_OMZET] + " = '" + entESPTPD.getEJumlahOmzet() + "', "
                        + fieldNames[FLD_TARIF] + " = '" + entESPTPD.getETarif() + "', "
                        + fieldNames[FLD_JUMLAH_PAJAK] + " = '" + entESPTPD.getEJumlahPajak() + "', "
                        + fieldNames[FLD_SERVICE_TAX] + " = '" + entESPTPD.getEServiceTax() + "', "
                        + fieldNames[FLD_HARUS_DIBAYAR] + " = '" + entESPTPD.getEHarusBayar() + "', "
                        + fieldNames[FLD_KETERANGAN] + " = '" + entESPTPD.getEKeterangan() + "', "
                        + fieldNames[FLD_KODE_PAJAK] + " = '" + entESPTPD.getEKodePajak() + "', "
                        + fieldNames[FLD_NO_REKENING] + " = '" + entESPTPD.getENoRekening() + "', "
                        + fieldNames[FLD_NO_SUBREKENING] + "= '" + entESPTPD.getENoSubrekening() + "', "
                        + fieldNames[FLD_KODE_LOKASI] + "= '" + entESPTPD.getEKodeLokasi() + "' "
                        + "WHERE " + fieldNames[FLD_NPWPD] + "= '" + entESPTPD.getENPWPD() + "' "
                        + "AND " + fieldNames[FLD_MASA_PAJAK] + "= '" + entESPTPD.getEMasaPajak() + "' "
                        + "AND " + fieldNames[FLD_TAHUN_PAJAK] + "= '" + entESPTPD.getETahunPajak() + "'";
                statement.executeUpdate(SqlUpdate);
            }
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstESPTPD(0), DBException.UNKNOWN);
        }
        return 0;
    }
    public static synchronized long updateStatusDoc(ESPTPD entESPTPD) throws DBException {
        Connection connection = null;
        Statement statement = null;
        try {
            if (entESPTPD.getENPWPD().length() != 0) {

                connection = getConnection();
                statement = getStatement(connection);
                SimpleDateFormat simpledateformat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
                String SqlUpdate = ""
                        + "UPDATE " + TBL_ESPTPD + " SET "
                        + fieldNames[FLD_STATUS_DOC] + "='"+entESPTPD.getStatusDoc()+"'"
                        + " WHERE " + fieldNames[FLD_NPWPD] + "= '" + entESPTPD.getENPWPD() + "' "
                        + "AND " + fieldNames[FLD_MASA_PAJAK] + "= '" + entESPTPD.getEMasaPajak() + "' "
                        + "AND " + fieldNames[FLD_TAHUN_PAJAK] + "= '" + entESPTPD.getETahunPajak() + "'"
                        + "AND KODE_ID_ESPTPD= '" + entESPTPD.getOID() + "'";
                statement.executeUpdate(SqlUpdate);
            }
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstESPTPD(0), DBException.UNKNOWN);
        }finally {
            DBHandler.closeConnection(connection);
        }
        return 0;
    }
    
    public static long updatedenda(ESPTPD entESPTPD,String user,String userid) throws DBException {
        DBResultSet dbrs = null;
        try {
            if (entESPTPD.getENPWPD().length() != 0) {
//                Connection connection = null;
//                Statement statement = null;
//                connection = getConnection();
//                statement = getStatement(connection);
                SimpleDateFormat simpledateformat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
                String SqlUpdate = "";
                SqlUpdate = ""
                        + "UPDATE view_e_sptpd SET "
                        + fieldNames[FLD_DENDA] + "= "+entESPTPD.getEDenda()+","
                        + fieldNames[FLD_HARUS_DIBAYAR] + "= "+entESPTPD.getEHarusBayar()+" "
                        + " WHERE " 
                        + "KODE_ID_ESPTPD= "+entESPTPD.getOID()+" ";

                try {
                    DBHandler.execUpdate(SqlUpdate);

                } catch (Exception e) {

                }
                String ditail = "Denda : "+entESPTPD.getEDenda()+" |Harus Bayar : "+entESPTPD.getEHarusBayar()+" ";
                String urlaction = "http://localhost:8080/dTaxintegration/phrbackoffice/wp-hitungdenda.jsp&command=80&username="+user+"&userid="+userid+"";
                log_office logSysHistory = new log_office();
                logSysHistory.updatetLog( entESPTPD.getOID() , ditail, TBL_ESPTPD, user, urlaction, Long.parseLong(userid));
                
//                statement.close();
//                connection.close();
            }
        } catch (Exception e) {
            System.out.println("Exc in getListAP >>> " + e.toString());
        } finally {
            DBResultSet.close(dbrs);
        }
        return 0;
    }
    
    //update masa pajak
    public static synchronized long updatemasapajak(ESPTPD entESPTPD,String user,String userid) throws DBException {
        Connection connection = null;
        Statement statement = null;
        try {
            if (entESPTPD.getENPWPD().length() != 0) {
                connection = getConnection();
                statement = getStatement(connection);
                SimpleDateFormat simpledateformat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
                String SqlUpdate = ""
                        + "UPDATE view_e_sptpd SET "
                        + fieldNames[FLD_MASA_PAJAK] + "= '"+entESPTPD.getEMasaPajak()+"',"
                        + fieldNames[FLD_TAHUN_PAJAK] + "= '"+entESPTPD.getETahunPajak()+"' "
                        + " WHERE " 
                        + "KODE_ID_ESPTPD= "+entESPTPD.getOID()+" ";
                statement.executeUpdate(SqlUpdate);
            }
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstESPTPD(0), DBException.UNKNOWN);
        }finally {
            DBHandler.closeConnection(connection);
        }
        return 0;
    }
    
    public long updateExc(Entity entity) throws Exception {
        return updateExc((ESPTPD) entity);
    }

    public static synchronized long deleteExc(long oid) throws DBException {
        try {
            PstESPTPD pstESPTPD = new PstESPTPD(oid);
            pstESPTPD.delete();
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstESPTPD(0), DBException.UNKNOWN);
        }
        return oid;
    }

    public long deleteExc(Entity entity) throws Exception {
        if (entity == null) {
            throw new DBException(this, DBException.RECORD_NOT_FOUND);
        }
        return deleteExc(entity.getOID());
    }

    public static synchronized long insertExc(ESPTPD entESPTPD,int jmlhangsur) throws DBException {
        try {
            PstESPTPD pstESPTPD = new PstESPTPD(0);
            pstESPTPD.setLong(FLD_KODE_ID_ESPTPD, entESPTPD.geteOid());
            pstESPTPD.setString(FLD_NPWPD, entESPTPD.getENPWPD());
            pstESPTPD.setDate(FLD_TGL_INPUT, entESPTPD.getETglInput());
            pstESPTPD.setString(FLD_MASA_PAJAK, entESPTPD.getEMasaPajak());
            pstESPTPD.setString(FLD_TAHUN_PAJAK, entESPTPD.getETahunPajak());
            pstESPTPD.setDate(FLD_TGL_REKAM, entESPTPD.getETglRekam());
            pstESPTPD.setString(FLD_NIP_REKAM, entESPTPD.getENIPRekam());
            pstESPTPD.setString(FLD_ID_REKAM, entESPTPD.getEIdRekam());
            pstESPTPD.setDate(FLD_TGL_UBAH, entESPTPD.getETglUbah());
            pstESPTPD.setString(FLD_NIP_UBAH, entESPTPD.getENIPUbah());
            pstESPTPD.setString(FLD_ID_UBAH, entESPTPD.getEIDUbah());
            pstESPTPD.setString(FLD_JUMLAH_OMZET, entESPTPD.getEJumlahOmzet());//hilangkan koma
            pstESPTPD.setDouble(FLD_TARIF, entESPTPD.getETarif());
            pstESPTPD.setDouble(FLD_JUMLAH_PAJAK, entESPTPD.getEJumlahPajak());
            pstESPTPD.setDouble(FLD_SERVICE_TAX, entESPTPD.getEServiceTax());
            pstESPTPD.setDouble(FLD_DENDA, entESPTPD.getEDenda());
            pstESPTPD.setDouble(FLD_PENGURANGAN, entESPTPD.getEPengurangan());
            pstESPTPD.setDouble(FLD_HARUS_DIBAYAR, entESPTPD.getEHarusBayar());
            pstESPTPD.setString(FLD_KETERANGAN, entESPTPD.getEKeterangan());
            pstESPTPD.setString(FLD_KODE_PAJAK, entESPTPD.getEKodePajak());
            pstESPTPD.setString(FLD_NO_REKENING, entESPTPD.getENoRekening());
            pstESPTPD.setString(FLD_NO_SUBREKENING, entESPTPD.getENoSubrekening());
            pstESPTPD.setString(FLD_KODE_LOKASI, entESPTPD.getEKodeLokasi());
            pstESPTPD.setString(FLD_NO_SPTPD, entESPTPD.getENoSPTPD());
            pstESPTPD.setString(FLD_NO_SSPD, entESPTPD.getENoSSPD());
            pstESPTPD.setInt(FLD_STATUS_DOC, entESPTPD.getStatusDoc());
            pstESPTPD.setInt(FLD_STATUS_LAPOR, entESPTPD.getStatusLapor());
            pstESPTPD.setLong(FLD_ID_NAMA_BADAN, entESPTPD.getIdNamaBadan());
            pstESPTPD.setInt(FLD_TYPE_LAPORAN, entESPTPD.getTypeLaporan());
            pstESPTPD.setDate(FLD_JATUH_TEMPO, entESPTPD.getJatuh_tempo());
            pstESPTPD.setInt(FLD_TYPE_PAJAK, entESPTPD.getTypePajak());
            pstESPTPD.setString(FLD_NO_SKPD, entESPTPD.geteNoSktpd());
            pstESPTPD.setInt(FLD_OID_ABT_KODE, entESPTPD.geteKodeAbt());
            pstESPTPD.insert();
            if (jmlhangsur!=0) {
                entESPTPD.setOID(0);
            }else{
                entESPTPD.setOID(123);
            }
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstESPTPD(0), DBException.UNKNOWN);
        }
        return entESPTPD.getOID();
    }

    public long insertExc(Entity entity) throws Exception {
        return insertExc((ESPTPD) entity);
    }

    public static void resultToObject(ResultSet rs, ESPTPD entESPTPD) {
        try {
            entESPTPD.setENPWPD(rs.getString(PstESPTPD.fieldNames[PstESPTPD.FLD_NPWPD]));
            entESPTPD.setETglInput(rs.getDate(PstESPTPD.fieldNames[PstESPTPD.FLD_TGL_INPUT]));
            entESPTPD.setEMasaPajak(rs.getString(PstESPTPD.fieldNames[PstESPTPD.FLD_MASA_PAJAK]));
            entESPTPD.setETahunPajak(rs.getString(PstESPTPD.fieldNames[PstESPTPD.FLD_TAHUN_PAJAK]));
            entESPTPD.setETglRekam(rs.getDate(PstESPTPD.fieldNames[PstESPTPD.FLD_TGL_REKAM]));
            entESPTPD.setENIPRekam(rs.getString(PstESPTPD.fieldNames[PstESPTPD.FLD_NIP_REKAM]));
            entESPTPD.setEIdRekam(rs.getString(PstESPTPD.fieldNames[PstESPTPD.FLD_ID_REKAM]));
            entESPTPD.setETglUbah(rs.getDate(PstESPTPD.fieldNames[PstESPTPD.FLD_TGL_UBAH]));
            entESPTPD.setENIPUbah(rs.getString(PstESPTPD.fieldNames[PstESPTPD.FLD_NIP_UBAH]));
            entESPTPD.setEIDUbah(rs.getString(PstESPTPD.fieldNames[PstESPTPD.FLD_ID_UBAH]));
            entESPTPD.setEJumlahOmzet(rs.getString(PstESPTPD.fieldNames[PstESPTPD.FLD_JUMLAH_OMZET]));
            entESPTPD.setETarif(rs.getDouble(PstESPTPD.fieldNames[PstESPTPD.FLD_TARIF]));
            entESPTPD.setEJumlahPajak(rs.getDouble(PstESPTPD.fieldNames[PstESPTPD.FLD_JUMLAH_PAJAK]));
            entESPTPD.setEServiceTax(rs.getDouble(PstESPTPD.fieldNames[PstESPTPD.FLD_SERVICE_TAX]));
            entESPTPD.setEDenda(rs.getDouble(PstESPTPD.fieldNames[PstESPTPD.FLD_DENDA]));
            entESPTPD.setEPengurangan(rs.getDouble(PstESPTPD.fieldNames[PstESPTPD.FLD_PENGURANGAN]));
            entESPTPD.setEHarusBayar(rs.getDouble(PstESPTPD.fieldNames[PstESPTPD.FLD_HARUS_DIBAYAR]));
            entESPTPD.setEKeterangan(rs.getString(PstESPTPD.fieldNames[PstESPTPD.FLD_KETERANGAN]));
            entESPTPD.setEKodePajak(rs.getString(PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_PAJAK]));
            entESPTPD.setENoRekening(rs.getString(PstESPTPD.fieldNames[PstESPTPD.FLD_NO_REKENING]));
            entESPTPD.setENoSubrekening(rs.getString(PstESPTPD.fieldNames[PstESPTPD.FLD_NO_SUBREKENING]));
            entESPTPD.setEKodeLokasi(rs.getString(PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_LOKASI]));
            entESPTPD.setENoSPTPD(rs.getString(PstESPTPD.fieldNames[PstESPTPD.FLD_NO_SPTPD]));
            entESPTPD.setENoSSPD(rs.getString(PstESPTPD.fieldNames[PstESPTPD.FLD_NO_SSPD]));
            entESPTPD.setStatusDoc(rs.getInt(PstESPTPD.fieldNames[PstESPTPD.FLD_STATUS_DOC]));
            entESPTPD.setStatusLapor(rs.getInt(PstESPTPD.fieldNames[PstESPTPD.FLD_STATUS_LAPOR]));
            entESPTPD.setIdNamaBadan(rs.getLong(PstESPTPD.fieldNames[PstESPTPD.FLD_ID_NAMA_BADAN]));
            entESPTPD.setTypeLaporan(rs.getInt(PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_LAPORAN]));
            entESPTPD.seteOid(rs.getInt(PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_ID_ESPTPD]));
            entESPTPD.setTypePajak(rs.getInt(PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_PAJAK]));
        } catch (Exception e) {
        }
    }
     public static void resultToObjectOid(ResultSet rs, ESPTPD entESPTPD) {
        try {

            entESPTPD.seteOid(rs.getLong(PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_ID_ESPTPD]));
        } catch (Exception e) {
        }
    }
    public static void resultToObjectNoSkpd(ResultSet rs, ESPTPD entESPTPD) {
        try {
            entESPTPD.seteNoSktpd(rs.getString(PstESPTPD.fieldNames[PstESPTPD.FLD_NO_SKPD]));
            entESPTPD.seteOid(rs.getLong(PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_ID_ESPTPD]));
        } catch (Exception e) {
        }
    }
    public static void resultToObjectJoin(ResultSet rs, ESPTPD entESPTPD) {
        try {

            entESPTPD.setEMasaPajak(rs.getString(PstESPTPD.fieldNames[PstESPTPD.FLD_MASA_PAJAK]));
            entESPTPD.setETahunPajak(rs.getString(PstESPTPD.fieldNames[PstESPTPD.FLD_TAHUN_PAJAK]));
            entESPTPD.setETglRekam(rs.getDate(PstESPTPD.fieldNames[PstESPTPD.FLD_TGL_REKAM]));
            entESPTPD.setEIdRekam(rs.getString(PstESPTPD.fieldNames[PstESPTPD.FLD_ID_REKAM]));
            entESPTPD.setEJumlahOmzet(rs.getString(PstESPTPD.fieldNames[PstESPTPD.FLD_JUMLAH_OMZET]));
            entESPTPD.setETarif(rs.getDouble(PstESPTPD.fieldNames[PstESPTPD.FLD_TARIF]));
            entESPTPD.setEJumlahPajak(rs.getDouble(PstESPTPD.fieldNames[PstESPTPD.FLD_JUMLAH_PAJAK]));
            entESPTPD.setEServiceTax(rs.getDouble(PstESPTPD.fieldNames[PstESPTPD.FLD_SERVICE_TAX]));
            entESPTPD.setEHarusBayar(rs.getDouble(PstESPTPD.fieldNames[PstESPTPD.FLD_HARUS_DIBAYAR]));
            entESPTPD.setENoRekening(rs.getString(PstESPTPD.fieldNames[PstESPTPD.FLD_NO_REKENING]));
            entESPTPD.setEKodeLokasi(rs.getString(PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_LOKASI]));
            entESPTPD.setENoSPTPD(rs.getString(PstESPTPD.fieldNames[PstESPTPD.FLD_NO_SPTPD]));
            entESPTPD.setEKeterangan(rs.getString(PstESPTPD.fieldNames[PstESPTPD.FLD_KETERANGAN]));
            entESPTPD.setENPWPD(rs.getString(PstESPTPD.fieldNames[PstESPTPD.FLD_NPWPD]));
            entESPTPD.setENIPRekam(rs.getString(PstESPTPD.fieldNames[PstESPTPD.FLD_NIP_REKAM]));
            entESPTPD.setEIdRekam(rs.getString(PstESPTPD.fieldNames[PstESPTPD.FLD_ID_REKAM]));
            entESPTPD.setEKodePajak(rs.getString(PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_PAJAK]));
            entESPTPD.setENoSubrekening(rs.getString(PstESPTPD.fieldNames[PstESPTPD.FLD_NO_SUBREKENING]));
        } catch (Exception e) {
        }
    }
    
    public static void resultPembayaran(ResultSet rs, ESPTPD entESPTPD) {
        try {
            entESPTPD.setEHarusBayar(rs.getDouble(PstViewSudahBayar.fieldNames[PstViewSudahBayar.FLD_TAGIHAN]));
            entESPTPD.setENPWPD(rs.getString(PstNamaBadan.fieldNames[PstNamaBadan.FLD_NPWPD]));
            entESPTPD.setNamaBadan(rs.getString(PstNamaBadan.fieldNames[PstNamaBadan.FLD_NAMA_BADAN]));
        } catch (Exception e) {
        }
    }
    public static void resultDataRealisai(ResultSet rs, ESPTPD entESPTPD) {
        try {
            entESPTPD.setIdNamaBadan(rs.getLong(PstESPTPD.fieldNames[PstESPTPD.FLD_ID_NAMA_BADAN]));
        } catch (Exception e) {
        }
    }

    public static Vector listAll() {
        return list(0, 500, "", "");
    }
    
    //sudah bayar
    public static double PembayaranTbpiutang(String Periode,String Jenis,String Kategori,long oidJenis,long oidBadan,String Bulan,String WhClause) {
        Vector lists = new Vector();
        DBResultSet dbrs = null;
        double result = 0;
        String WcPeriode = Periode+"-01-01";
        String Wcjenis = "";
        String Wckategori = "";
        String WcOidJenis = "";
        String WcIdbadan = "";
         String WhClauseTime = "";
        if(WhClause.equals("20")){
            WhClauseTime = "(`integrasi_pembayaran_phr_bank`.`TGL_TX` between '"+WcPeriode+"' and now())";
        }else if(WhClause.equals("30")){
            WhClauseTime = "`integrasi_pembayaran_phr_bank`.`TGL_TX` like '%"+Periode+"-"+Bulan+"%'";
        }else if(WhClause.equals("40")){
            WhClauseTime = "(`integrasi_pembayaran_phr_bank`.`TGL_TX` between '"+WcPeriode+"' and '"+Periode+"-"+Bulan+"-31')";
        }
        if(Jenis != ""){
            Wcjenis = " AND `tb_usaha`.`kd1` ="+Jenis;
        }
        if(Kategori != ""){
            Wckategori = " AND `view_e_sptpd`.`TYPE_PAJAK`="+Kategori;
        }
        if(oidJenis != 0){
            WcOidJenis = "AND `view_e_sptpd`.`KODE_PAJAK` ="+oidJenis;
        }
        if(oidBadan!=0){
            WcIdbadan = " AND `view_nama_badan`.`BADAN_ID`="+oidBadan;
        }
        try {
            String sql = ""
                    + "SELECT "
                    + "SUM(`TAGIHAN`) AS HarusBayar " +
//                    "`view_nama_badan`.`NPWPD`,\n" +
//                    "`view_nama_badan`.`NAMA_BADAN`,\n" +
//                    "`integrasi_pembayaran_phr_bank`.`TAGIHAN` \n" +
                    "FROM \n" +
                    "`view_e_sptpd`\n" +
                    "INNER JOIN\n" +
                    "`integrasi_pembayaran_phr_bank`\n" +
                    "ON \n" +
                    "`view_e_sptpd`.`KODE_ID_ESPTPD` = `integrasi_pembayaran_phr_bank`.`NO_ID`\n" +
                    "INNER JOIN\n" +
                    "`tb_usaha`\n" +
                    "ON\n" +
                    "`tb_usaha`.`nomor` = `view_e_sptpd`.`KODE_PAJAK`\n" +
                    "INNER JOIN\n" +
                    "`view_nama_badan`\n" +
                    "ON\n" +
                    "`view_e_sptpd`.`ID_NAMA_BADAN`=`view_nama_badan`.`BADAN_ID`\n" +
                    "WHERE\n" +
                    WhClauseTime+" "+Wcjenis+" "+Wckategori+" "+WcOidJenis+" "+WcIdbadan;
            dbrs = DBHandler.execQueryResult(sql);
            ResultSet rs = dbrs.getResultSet();
            while (rs.next()) {
//                ESPTPD entESPTPD = new ESPTPD();
//                resultPembayaran(rs, entESPTPD);
//                lists.add(entESPTPD);
                result = rs.getDouble("HarusBayar");
            }
            rs.close();
            dbrs.closeConnection();
            //return lists;
        } catch (Exception e) {
            System.out.println(e);
        } finally {
            DBResultSet.close(dbrs);
        }
        return result;
    }
    
    //realisasi
    public static double DataRealisaiPiutang(String Periode,String Jenis,String Kategori,long oidJenis,long oidBadan,String Bulan,String WhClause) {
        Vector lists = new Vector();
        DBResultSet dbrs = null;
        double result = 0;
        String WcPeriode = Periode+"-01-01";
        String Wcjenis = "";
        String Wckategori = "";
        String WcOidJenis = "";
        String WcIdbadan = "";
        String WhClauseTime = "";
        if(WhClause.equals("20")){
            WhClauseTime = "(`TGL_INPUT` between '"+WcPeriode+"' and now())";
        }else if(WhClause.equals("30")){
            WhClauseTime = "`TGL_INPUT` like '%"+Periode+"-"+Bulan+"%'";
        }else if(WhClause.equals("40")){
            WhClauseTime = "(`TGL_INPUT` between '"+WcPeriode+"' and '"+Periode+"-"+Bulan+"-31')";
        }
        
        if(Jenis != ""){
            Wcjenis = " AND `tb_usaha`.`kd1` ="+Jenis;
        }
        if(Kategori != ""){
            Wckategori = " AND `view_e_sptpd`.`TYPE_PAJAK`="+Kategori;
        }
        if(oidJenis != 0){
            WcOidJenis = "AND `view_e_sptpd`.`KODE_PAJAK` ="+oidJenis;
        }
        if(oidBadan!=0){
            WcIdbadan = " AND `view_nama_badan`.`BADAN_ID`="+oidBadan;
        }
        try {
            String sql = ""
                    + "SELECT "+
//                    + "`view_nama_badan`.`NPWPD`,\n" +
//                    "`view_nama_badan`.`NAMA_BADAN`,\n" +
                    "SUM(`view_e_sptpd`.`HARUS_DIBAYAR`) AS HarusBayar " +
                    "FROM \n" +
                    "`view_e_sptpd`\n" +
                    "INNER JOIN\n" +
                    "`tb_usaha`\n" +
                    "ON\n" +
                    "`tb_usaha`.`nomor` = `view_e_sptpd`.`KODE_PAJAK`\n" +
                    "INNER JOIN\n" +
                    "`view_nama_badan`\n" +
                    "ON\n" +
                    "`view_e_sptpd`.`ID_NAMA_BADAN`=`view_nama_badan`.`BADAN_ID`\n" +
                    "WHERE\n" +
                    WhClauseTime+" "+ ""+Wcjenis+" "+Wckategori+" "+WcOidJenis+" "+WcIdbadan;
            dbrs = DBHandler.execQueryResult(sql);
            ResultSet rs = dbrs.getResultSet();
            while (rs.next()) {
//                ESPTPD entESPTPD = new ESPTPD();
//                resultDataRealisai(rs, entESPTPD);
//                lists.add(entESPTPD);
                result = rs.getDouble("HarusBayar");
            }
            rs.close();
            dbrs.closeConnection();
            //return lists;
        } catch (Exception e) {
            System.out.println(e);
        } finally {
            DBResultSet.close(dbrs);
        }
        return result;
    }
    
    //datarealisai
    public static Vector DataRealisai(String Periode,String Jenis,String Kategori,long oidJenis,long oidBadan) {
        Vector lists = new Vector();
        DBResultSet dbrs = null;
        double result = 0;
        String WcPeriode = Periode+"-01-01";
        String Wcjenis = "";
        String Wckategori = "";
        String WcOidJenis = "";
        String WcIdbadan = "";
        if(Jenis != ""){
            Wcjenis = " AND `tb_usaha`.`kd1` ="+Jenis;
        }
        if(Kategori != ""){
            Wckategori = " AND `view_e_sptpd`.`TYPE_PAJAK`="+Kategori;
        }
        if(oidJenis != 0){
            WcOidJenis = "AND `view_e_sptpd`.`KODE_PAJAK` ="+oidJenis;
        }
        if(oidBadan!=0){
            WcIdbadan = " AND `view_nama_badan`.`BADAN_ID`="+oidBadan;
        }
        try {
            String sql = ""
                    + "SELECT "
//                    + "`view_nama_badan`.`NPWPD`,\n" +
//                    "`view_nama_badan`.`NAMA_BADAN`,\n" +
//                    "`view_e_sptpd`.`HARUS_DIBAYAR`"
                    + "DISTINCT (`"+PstESPTPD.TBL_ESPTPD+"`.`ID_NAMA_BADAN`)" +
                    "FROM \n" +
                    "`"+PstESPTPD.TBL_ESPTPD+"`\n" +
                    "INNER JOIN\n" +
                    "`tb_usaha`\n" +
                    "ON\n" +
                    "`tb_usaha`.`nomor` = `"+PstESPTPD.TBL_ESPTPD+"`.`KODE_PAJAK`\n" +
                    "INNER JOIN\n" +
                    "`view_nama_badan`\n" +
                    "ON\n" +
                    "`"+PstESPTPD.TBL_ESPTPD+"`.`ID_NAMA_BADAN`=`view_nama_badan`.`BADAN_ID`\n" +
                    "WHERE\n" +
                    "(`"+PstESPTPD.TBL_ESPTPD+"`.`TGL_INPUT` BETWEEN '"+WcPeriode+"' AND NOW()) "+ ""+Wcjenis+" "+Wckategori+" "+WcOidJenis+" "+WcIdbadan;
            dbrs = DBHandler.execQueryResult(sql);
            ResultSet rs = dbrs.getResultSet();
            while (rs.next()) {
                ESPTPD entESPTPD = new ESPTPD();
                resultDataRealisai(rs, entESPTPD);
                lists.add(entESPTPD);
            }
            rs.close();
            dbrs.closeConnection();
            return lists;
        } catch (Exception e) {
            System.out.println(e);
        } finally {
            DBResultSet.close(dbrs);
        }
        return new Vector();
    }
    
    //list join to Tb nama_badan for get abt jenis
    public static Vector listJoinNamaBadan(int limitStart, int recordToGet, String whereClause, String order) {
        Vector lists = new Vector();
        DBResultSet dbrs = null;
        try {
            String sql =    "SELECT * FROM "+PstESPTPD.TBL_ESPTPD+" "+
                            "INNER JOIN " +
                            " " +PstNamaBadan.TBL_NAMABADAN+" "+
                            "ON " +
                            " "+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_ID_NAMA_BADAN]+" = "+
                            ""+PstNamaBadan.TBL_NAMABADAN+"."+PstNamaBadan.fieldNames[PstNamaBadan.FLD_BADAN_ID]+"";
            if (whereClause != null && whereClause.length() > 0) {
                sql = sql + " WHERE " + whereClause;
            }
            if (order != null && order.length() > 0) {
                sql = sql + " ORDER BY " + order;
            }
            if (limitStart == 0 && recordToGet == 0) {
                sql = sql + "";
            } else {
                sql = sql + " LIMIT " + limitStart + "," + recordToGet;
            }
            dbrs = DBHandler.execQueryResult(sql);
            ResultSet rs = dbrs.getResultSet();
            while (rs.next()) {
                ESPTPD entESPTPD = new ESPTPD();
                resultToObject(rs, entESPTPD);
                lists.add(entESPTPD);
            }
            rs.close();
            dbrs.closeConnection();
            return lists;
        } catch (Exception e) {
            System.out.println(e);
        } finally {
            DBResultSet.close(dbrs);
        }
        return new Vector();
    }
    
    public static Vector list(int limitStart, int recordToGet, String whereClause, String order) {
        Vector lists = new Vector();
        DBResultSet dbrs = null;
        try {
            String sql = "SELECT * FROM " + TBL_ESPTPD;
            if (whereClause != null && whereClause.length() > 0) {
                sql = sql + " WHERE " + whereClause;
            }
            if (order != null && order.length() > 0) {
                sql = sql + " ORDER BY " + order;
            }
            if (limitStart == 0 && recordToGet == 0) {
                sql = sql + "";
            } else {
                sql = sql + " LIMIT " + limitStart + "," + recordToGet;
            }
            dbrs = DBHandler.execQueryResult(sql);
            ResultSet rs = dbrs.getResultSet();
            while (rs.next()) {
                ESPTPD entESPTPD = new ESPTPD();
                resultToObject(rs, entESPTPD);
                lists.add(entESPTPD);
            }
            rs.close();
            dbrs.closeConnection();
            return lists;
        } catch (Exception e) {
            System.out.println(e);
        } finally {
            DBResultSet.close(dbrs);
        }
        return new Vector();
    }
    
    public static Vector getOid(int limitStart, int recordToGet,ESPTPD entESPTPD) {
        Vector lists = new Vector();
        DBResultSet dbrs = null;
        try {
            String sql = "SELECT "
                    + "`"+PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_ID_ESPTPD]+"`"
                    + "FROM `"+PstESPTPD.TBL_ESPTPD+"` "
                    + "ORDER BY `KODE_ID_ESPTPD` DESC LIMIT 1";
            dbrs = DBHandler.execQueryResult(sql);
            ResultSet rs = dbrs.getResultSet();
            while (rs.next()) {
                resultToObjectOid(rs, entESPTPD);
                lists.add(entESPTPD);
            }
            rs.close();
            return lists;
        } catch (Exception e) {
            System.out.println(e);
        } finally {
            DBResultSet.close(dbrs);
        }
        return new Vector();
    }
    
    public static Vector getNoSkpd(int limitStart, int recordToGet,ESPTPD entESPTPD) {
        Vector lists = new Vector();
        DBResultSet dbrs = null;
        try {
            String sql = "SELECT\n" +
                        "`"+PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_ID_ESPTPD]+"`,\n" +
                        "`"+PstESPTPD.fieldNames[PstESPTPD.FLD_NO_SKPD]+"`\n" +
                        "FROM \n" +
                        "`"+PstESPTPD.TBL_ESPTPD+"`\n" +
                        "WHERE\n" +
                        "`"+PstESPTPD.fieldNames[PstESPTPD.FLD_NO_SKPD]+"` <> \"\" "+
                        "AND `"+PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_PAJAK]+"` = "+AppSetting.TYPE_REPORT_ABT+" " +
                        "ORDER BY \n" +
                        "`"+PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_ID_ESPTPD]+"` DESC LIMIT 1";
            dbrs = DBHandler.execQueryResult(sql);
            ResultSet rs = dbrs.getResultSet();
            while (rs.next()) {
                resultToObjectNoSkpd(rs, entESPTPD);
                lists.add(entESPTPD);
            }
            rs.close();
            return lists;
        } catch (Exception e) {
            System.out.println(e);
        } finally {
            DBResultSet.close(dbrs);
        }
        return new Vector();
    }

    public static Vector listJoin(int limitStart, int recordToGet, String whereClause, String order) {
        Vector lists = new Vector();
        DBResultSet dbrs = null;
        try {
            String sql = "SELECT sptpd." + fieldNames[FLD_TGL_REKAM] + ","
                    + "sptpd." + fieldNames[FLD_ID_REKAM] + ","
                    + "sptpd." + fieldNames[FLD_NO_SPTPD] + ","
                    + "sptpd." + fieldNames[FLD_MASA_PAJAK] + ", "
                    + "sptpd." + fieldNames[FLD_TAHUN_PAJAK] + ","
                    + "sptpd." + fieldNames[FLD_JUMLAH_OMZET] + ", "
                    + "sptpd." + fieldNames[FLD_TARIF] + ","
                    + "sptpd." + fieldNames[FLD_JUMLAH_PAJAK] + ","
                    + "sptpd." + fieldNames[FLD_SERVICE_TAX] + ","
                    + "sptpd." + fieldNames[FLD_HARUS_DIBAYAR] + ","
                    + "sptpd." + fieldNames[FLD_NO_REKENING] + ","
                    + "sptpd." + fieldNames[FLD_KODE_LOKASI] + ","
                    + "sptpd." + fieldNames[FLD_KETERANGAN] + ","
                    + "sptpd." + fieldNames[FLD_NPWPD] + ", "
                    + "sptpd." + fieldNames[FLD_NIP_REKAM] + ", "
                    + "sptpd." + fieldNames[FLD_KODE_PAJAK] + ", "
                    + "sptpd." + fieldNames[FLD_KODE_LOKASI] + ","
                    + "sptpd." + fieldNames[FLD_NO_SUBREKENING] + " "
                    + "FROM " + PstAppUserWP.TBL_APPUSERWP + " viewUser "
                    + "INNER JOIN " + TBL_ESPTPD + " sptpd "
                    + "ON viewUser." + PstAppUserWP.fieldNames[PstAppUserWP.FLD_NPWPD] + "=sptpd." + fieldNames[FLD_NPWPD];
            if (whereClause != null && whereClause.length() > 0) {
                sql = sql + " WHERE " + whereClause;
            }
            if (order != null && order.length() > 0) {
                sql = sql + " ORDER BY " + order;
            }
            if (limitStart == 0 && recordToGet == 0) {
                sql = sql + "";
            } else {
                sql = sql + " LIMIT " + limitStart + "," + recordToGet;
            }
            dbrs = DBHandler.execQueryResult(sql);
            ResultSet rs = dbrs.getResultSet();
            while (rs.next()) {
                ESPTPD entESPTPD = new ESPTPD();
                resultToObjectJoin(rs, entESPTPD);
                lists.add(entESPTPD);
            }
            rs.close();
            return lists;
        } catch (Exception e) {
            System.out.println(e);
        } finally {
            DBResultSet.close(dbrs);
        }
        return new Vector();
    }

    public static int checkExistData(int limitStart, int recordToGet, String whereClause, String order) {
        int countExistData = 0;
        DBResultSet dbrs = null;
        try {
            String sql = "SELECT COUNT(*) AS JUMLAH_DATA FROM view_all_simpatda "
                    + "INNER JOIN `"+PstESPTPD.TBL_ESPTPD+"` ON `"+PstESPTPD.TBL_ESPTPD+"`.`KODE_ID_ESPTPD` = `view_all_simpatda`.`KODE_ID`";// + TBL_ESPTPD;
            if (whereClause != null && whereClause.length() > 0) {
                sql = sql + " WHERE " + whereClause;
            }
            if (order != null && order.length() > 0) {
                sql = sql + " ORDER BY " + order;
            }
            if (limitStart == 0 && recordToGet == 0) {
                sql = sql + "";
            } else {
                sql = sql + " LIMIT " + limitStart + "," + recordToGet;
            }
            dbrs = DBHandler.execQueryResult(sql);
            ResultSet rs = dbrs.getResultSet();
            while (rs.next()) {
                countExistData = rs.getInt("JUMLAH_DATA");
            }
            rs.close();
            return countExistData;
        } catch (Exception e) {
            System.out.println(e);
        } finally {
            DBResultSet.close(dbrs);
        }
        return countExistData;
    }
    
    //All data pelaporan
     public double getJumlah(long typePajak,long jenisUsaha,String Periode,String Bulan,String WhClause) {
        DBResultSet dbrs = null;
        double result = 0;
        String DtPeriode = Periode+"-01-01"; 
        String whereClause = "";
        String WctypePajak = "";
        String WhClauseTime = "";
        if(WhClause.equals("20")){
            WhClauseTime = "(`TGL_INPUT` between '"+DtPeriode+"' and now())";
        }else if(WhClause.equals("30")){
            WhClauseTime = "`TGL_INPUT` like '%"+Periode+"-"+Bulan+"%'";
        }
        if(jenisUsaha != 0){
            whereClause = "and `tb_usaha`.`kd1` = "+jenisUsaha+"";
        }
        if(typePajak != 0){
            
            WctypePajak=" and `"+PstESPTPD.TBL_ESPTPD+"`.`TYPE_PAJAK`="+typePajak;
        }
        try {
            String sql = "select sum(`HARUS_DIBAYAR`) AS JmlhBayar from `"+PstESPTPD.TBL_ESPTPD+"` \n" +
                        "inner join \n" +
                        "`tb_usaha`\n" +
                        "on `nomor` = `KODE_PAJAK`\n" +
                        "where "+
                    WhClauseTime + " "+whereClause+" "+WctypePajak;
            dbrs = DBHandler.execQueryResult(sql);
            ResultSet rs = dbrs.getResultSet();
            while (rs.next()) {
                result = rs.getDouble("JmlhBayar");
            }
            rs.close();
        } catch (Exception e) {
            System.out.println("err : " + e.toString());
        } finally {
            DBResultSet.close(dbrs);
            return result;
        }
    }
     
     //data Sudah bayar
     public double getSdhBayar(long typePajak,long jenisUsaha,String Periode,String Bulan,String WhClause) {
        DBResultSet dbrs = null;
        double result = 0;
        String DtPeriode = Periode+"-01-01"; 
        String whereClause = "";
        String WcTypPajak = "";
        String WhClauseTime = "";
        if(WhClause.equals("20")){
            WhClauseTime = "(`"+TBL_INTERGRASI+"`.`TGL_TX` between '"+DtPeriode+"' and now())";
        }else if(WhClause.equals("30")){
            WhClauseTime = "`"+TBL_INTERGRASI+"`.`TGL_TX` like '%"+Periode+"-"+Bulan+"%'";
        }
        if(jenisUsaha != 0){
            whereClause = "and `tb_usaha`.`kd1` = "+jenisUsaha+"";
        }
        if(typePajak !=0){
            WcTypPajak =" AND `"+PstESPTPD.TBL_ESPTPD+"`.`TYPE_PAJAK`= "+typePajak+" ";
        }
        try {
            String sql = "SELECT SUM(`"+TBL_INTERGRASI+"`.`TAGIHAN`) AS JmlhBayar FROM \n" +
                        "`"+PstESPTPD.TBL_ESPTPD+"` \n" +
                        "INNER JOIN \n" +
                        "`tb_usaha`\n" +
                        "ON `nomor` = `KODE_PAJAK`\n" +
                        "INNER JOIN\n" +
                        "`"+TBL_INTERGRASI+"`\n" +
                        "ON `NO_ID` = `KODE_ID_ESPTPD`\n" +
                        "WHERE\n" +
                        "`"+PstESPTPD.TBL_ESPTPD+"`.`STATUS_DOC` <> 2\n" +
                        "AND "+WhClauseTime+" " +whereClause+ " "+WcTypPajak;
            dbrs = DBHandler.execQueryResult(sql);
            ResultSet rs = dbrs.getResultSet();
            while (rs.next()) {
                result = rs.getDouble("JmlhBayar");
            }
            rs.close();
        } catch (Exception e) {
            System.out.println("err : " + e.toString());
        } finally {
            DBResultSet.close(dbrs);
            return result;
        }
    }
    
    public static boolean checkOID(long entESPTPDId) {
        DBResultSet dbrs = null;
        boolean result = false;
        try {
            String sql = "SELECT * FROM " + TBL_ESPTPD + " WHERE "
                    + PstESPTPD.fieldNames[PstESPTPD.FLD_NPWPD] + " = " + entESPTPDId;
            dbrs = DBHandler.execQueryResult(sql);
            ResultSet rs = dbrs.getResultSet();
            while (rs.next()) {
                result = true;
            }
            rs.close();
        } catch (Exception e) {
            System.out.println("err : " + e.toString());
        } finally {
            DBResultSet.close(dbrs);
            return result;
        }
    }

    public static int getCount(String whereClause) {
        DBResultSet dbrs = null;
        try {
            String sql = "SELECT COUNT(" + PstESPTPD.fieldNames[PstESPTPD.FLD_NPWPD] + ") FROM " + TBL_ESPTPD;
            if (whereClause != null && whereClause.length() > 0) {
                sql = sql + " WHERE " + whereClause;
            }
            dbrs = DBHandler.execQueryResult(sql);
            ResultSet rs = dbrs.getResultSet();
            int count = 0;
            while (rs.next()) {
                count = rs.getInt(1);
            }
            rs.close();
            return count;
        } catch (Exception e) {
            return 0;
        } finally {
            DBResultSet.close(dbrs);
        }
    }
    //select * from log_history_transaksi where id='10000091001201' and tahun='2017' and bulan='01';
     public static boolean getCountHistory(String id, String tahun, String bulan) {
        DBResultSet dbrs = null;
        boolean count = false;
        try {
            String sql = "SELECT (ID) FROM " + PstLogHistoryTransaksi.TBL_LOGHISTORYTRANSAKSI;
            sql = sql + " WHERE ID='"+id+"' AND TAHUN='"+tahun+"' AND BULAN='"+bulan+"'";
            dbrs = DBHandler.execQueryResult(sql);
            ResultSet rs = dbrs.getResultSet();

            while (rs.next()) {
               return count = true;
            }
            rs.close();
            return count;
        } catch (Exception e) {
            return count;
        } finally {
            DBResultSet.close(dbrs);
        }
    }
    
    public static int findLimitStart(long oid, int recordToGet, String whereClause, String orderClause) {
        int size = getCount(whereClause);
        int start = 0;
        boolean found = false;
        for (int i = 0; (i < size) && !found; i = i + recordToGet) {
            Vector list = list(i, recordToGet, whereClause, orderClause);
            start = i;
            if (list.size() > 0) {
                for (int ls = 0; ls < list.size(); ls++) {
                    ESPTPD entESPTPD = (ESPTPD) list.get(ls);
                    if (oid == entESPTPD.getOID()) {
                        found = true;
                    }
                }
            }
        }
        if ((start >= size) && (size > 0)) {
            start = start - recordToGet;
        }
        return start;
    }

    public static int findLimitCommand(int start, int recordToGet, int vectSize) {
        int cmd = Command.LIST;
        int mdl = vectSize % recordToGet;
        vectSize = vectSize + (recordToGet - mdl);
        if (start == 0) {
            cmd = Command.FIRST;
        } else {
            if (start == (vectSize - recordToGet)) {
            cmd = Command.LAST;
        } else {
            start = start + recordToGet;
            if (start <= (vectSize - recordToGet)) {
                cmd = Command.NEXT;
                System.out.println("next.......................");
            } else {
                start = start - recordToGet;
                if (start > 0) {
                    cmd = Command.PREV;
                    System.out.println("prev.......................");
                }
            }
        }
        }
        return cmd;
    }
    
     public static long updateDataEsptpd(String tahun, String masaPajak, String npwpd, String namaFile) throws DBException {
        long hasil = 0;
        try {
            if(!tahun.equals("") && !masaPajak.equals("") && !npwpd.equals("") && !namaFile.equals("")){
                String sql ="UPDATE "+TBL_ESPTPD+" SET FILE_DOKUMENT_UPLOAD='"+namaFile+"' WHERE NPWPD='"+npwpd+"' AND MASA_PAJAK='"+masaPajak+"' AND TAHUN_PAJAK='"+tahun+"'";
                int result = execUpdate(sql);
}
        }
        catch(Exception e) {
        }
        return hasil;
    }
     
    public static boolean checkESPTDEXIST(String entESPTPDId) {
        DBResultSet dbrs = null;
        boolean result = false;
        try {
            String sql = "SELECT * FROM " + TBL_ESPTPD + " WHERE "+entESPTPDId;
            dbrs = DBHandler.execQueryResult(sql);
            ResultSet rs = dbrs.getResultSet();
            while (rs.next()) {
                result = true;
            }
            rs.close();
        } catch (Exception e) {
            System.out.println("err : " + e.toString());
        } finally {
            DBResultSet.close(dbrs);
            return result;
        }
    } 
}
