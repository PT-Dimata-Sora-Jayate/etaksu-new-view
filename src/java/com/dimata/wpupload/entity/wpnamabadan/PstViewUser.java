/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.dimata.wpupload.entity.wpnamabadan;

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
import com.dimata.wpupload.entity.esptpd.PstESPTPD;
import com.dimata.wpupload.entity.wpuser.PstAppUserWP;
import com.dimata.wpupload.logoffice.log_office;
import java.sql.ResultSet;
import java.util.Date;
import java.util.Vector;

/**
 *
 * @author Ardiadi
 */
public class PstViewUser extends DBHandler implements I_DBInterface, I_DBType, I_PersintentExc, I_Language {

    public static final String TBL_VIEW_USER = "view_user";
    public static final int FLD_USERID = 0;
    public static final int FLD_USER_NAMA = 1;
    public static final int FLD_PASSWORD = 2;
    public static final int FLD_CREATE_DATE = 3;
    public static final int FLD_LAST_LOGIN = 4;
    public static final int FLD_NIP = 5;
    public static final int FLD_KD_JABATAN = 6;
    public static final int FLD_NPWPD = 7;
    public static final int FLD_KD_JENIS_USAHA = 8;
    public static final int FLD_KD_JENIS_WP = 9;
    public static final int FLD_KD_SUBJENIS_WP = 10;
    public static final int FLD_KD_LOKASI = 11;
    public static final int FLD_KD_SUBLOKASI = 12;
    public static final int FLD_NO_TELP = 13;
    public static final int FLD_NAMA_BADAN = 14;
    public static final int FLD_STATUS = 15;
    

    public static String[] fieldNames = {
        "USERID",
        "USER_NAMA",
        "PASSWORD",
        "CREATE_DATE",
        "LAST_LOGIN",
        "NIP",
        "KD_JABATAN",
        "NPWPD",
        "KD_JENIS_USAHA",
        "KD_JENIS_WP",
        "KD_SUBJENIS_WP",
        "KD_LOKASI",
        "KD_SUBLOKASI",
        "NO_TELP",
        "NAMA_BADAN",
        "STATUS"
    };

    public static int[] fieldTypes = {
        TYPE_STRING,
        TYPE_STRING,
        TYPE_STRING,
        TYPE_DATE,
        TYPE_DATE,
        TYPE_STRING,
        TYPE_STRING,
        TYPE_STRING,
        TYPE_STRING,
        TYPE_STRING,
        TYPE_STRING,
        TYPE_STRING,
        TYPE_STRING,
        TYPE_STRING,
        TYPE_STRING,
        TYPE_INT
    };

    public PstViewUser() {
    }

    public PstViewUser(int i) throws DBException {
        super(new PstViewUser());
    }

    public PstViewUser(String sOid) throws DBException {
        super(new PstViewUser(0));
        if (!locate(sOid)) {
            throw new DBException(this, DBException.RECORD_NOT_FOUND);
        } else {
            return;
        }
    }

    public PstViewUser(long lOid) throws DBException {
        super(new PstViewUser(0));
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
        return TBL_VIEW_USER;
    }

    public String[] getFieldNames() {
        return fieldNames;
    }

    public int[] getFieldTypes() {
        return fieldTypes;
    }

    public String getPersistentName() {
        return new PstViewUser().getClass().getName();
    }

    public static ViewUser fetchExc(long oid) throws DBException {
        try {
            ViewUser entViewUser = new ViewUser();
            PstViewUser pstNamaBadan = new PstViewUser(oid);
//            entNamaBadan.setNbNPWPD(pstNamaBadan.getString(FLD_NPWPD));
//            entNamaBadan.setNbNama(pstNamaBadan.getString(FLD_NAMA));
//            entNamaBadan.setNbAlamat(pstNamaBadan.getString(FLD_ALAMAT));
//            entNamaBadan.setNbRT(pstNamaBadan.getString(FLD_RT));
//            entNamaBadan.setNbRW(pstNamaBadan.getString(FLD_RW));
//            entNamaBadan.setNbKelurahan(pstNamaBadan.getString(FLD_KELURAHAN));
//            entNamaBadan.setNbKecamatan(pstNamaBadan.getString(FLD_KECAMATAN));
//            entNamaBadan.setNbKabupaten(pstNamaBadan.getString(FLD_KABUPATEN));
//            entNamaBadan.setNbNamaBadan(pstNamaBadan.getString(FLD_NAMA_BADAN));
//            entNamaBadan.setNbJenisUsaha(pstNamaBadan.getString(FLD_JENIS_USAHA));
//            entNamaBadan.setNbAlamatUsaha(pstNamaBadan.getString(FLD_ALAMAT_USAHA));
//            entNamaBadan.setNbKDJenisUsaha(pstNamaBadan.getString(FLD_KODE_JENIS_USAHA));
//            entNamaBadan.setNbKDJenisWP(pstNamaBadan.getString(FLD_KODE_JENIS_WP));
//            entNamaBadan.setNbSubjenisWP(pstNamaBadan.getString(FLD_SUBJENIS_WP));
//            entNamaBadan.setNbKDLokasi(pstNamaBadan.getString(FLD_KD_LOKASI));
//            entNamaBadan.setNbTarif(pstNamaBadan.getdouble(FLD_TARIF));
//            entNamaBadan.setnNoTelepon(pstNamaBadan.getString(FLD_NO_TLP));
//            entNamaBadan.setParentId(pstNamaBadan.getlong(FLD_PARENT_ID));
//            entNamaBadan.setTahunDaftar(pstNamaBadan.getString(FLD_TAHUN_DAFTAR));
//            entNamaBadan.setNoIjin(pstNamaBadan.getString(FLD_NO_IJIN));
//            entNamaBadan.setTahunBeroperasi(pstNamaBadan.getString(FLD_TAHUN_BEROPERASI));
//            entNamaBadan.setStatusUsaha(pstNamaBadan.getInt(FLD_STATUS_USAHA));
//            entNamaBadan.setKeterangan(pstNamaBadan.getString(FLD_KETERANGAN));
//            entNamaBadan.setNoIdentitas(pstNamaBadan.getString(FLD_NO_IDENTITAS));
//            entNamaBadan.setNemail(pstNamaBadan.getString(FLD_EMAIL));
//            entNamaBadan.setOID(oid);
            return entViewUser;
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstViewUser(0), DBException.UNKNOWN);
        }
    }

    public long fetchExc(Entity entity) throws Exception {
        ViewUser entViewUser = fetchExc(entity.getOID());
        entity = (Entity) entViewUser;
        return entViewUser.getOID();
    }

    public static synchronized long updateExc(NamaBadan entNamaBadan,ViewUser entViewUser) throws DBException {
        try {
            PstViewUser pstViewUser = new PstViewUser(0);
            
            pstViewUser.setString(FLD_USERID, entNamaBadan.getNbNPWPD());
            pstViewUser.setString(FLD_USER_NAMA, entNamaBadan.getNbNPWPD());
            pstViewUser.setString(FLD_PASSWORD, entViewUser.getVuPassword());
            pstViewUser.setDate(FLD_CREATE_DATE, new Date());
            pstViewUser.setDate(FLD_LAST_LOGIN, new Date());
            pstViewUser.setString(FLD_NIP, entNamaBadan.getNbNip());
            pstViewUser.setString(FLD_KD_JABATAN, entViewUser.getVuKdJabatan());
            pstViewUser.setString(FLD_NPWPD, entNamaBadan.getNbNPWPD());
            pstViewUser.setString(FLD_KD_JENIS_USAHA, entViewUser.getVukdJenisUsaha());
            pstViewUser.setString(FLD_KD_JENIS_WP, entViewUser.getVuKodeJenisWp());
            pstViewUser.setString(FLD_KD_SUBJENIS_WP, entViewUser.getVukdSubJeniswp());
            pstViewUser.setString(FLD_KD_LOKASI, entViewUser.getVuKdLokasi());
            pstViewUser.setString(FLD_KD_SUBLOKASI, entViewUser.getVuSublokasi());
            pstViewUser.setString(FLD_NO_TELP, entViewUser.getVuNoTelp());
            pstViewUser.setString(FLD_NAMA_BADAN, entViewUser.getVuNamaBadan());
            pstViewUser.setDouble(FLD_STATUS, entViewUser.getVuStatus());
            
            pstViewUser.update();
            
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstViewUser(0), DBException.UNKNOWN);
        }
        return 0;
    }

    public long updateExc(Entity entity) throws Exception {
        return updateExc((NamaBadan) entity);
    }

    public static synchronized long deleteExc(long oid) throws DBException {
        try {
            PstViewUser pstNamaBadan = new PstViewUser(oid);
            pstNamaBadan.delete();
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstViewUser(0), DBException.UNKNOWN);
        }
        return oid;
    }

    public long deleteExc(Entity entity) throws Exception {
        if (entity == null) {
            throw new DBException(this, DBException.RECORD_NOT_FOUND);
        }
        return deleteExc(entity.getOID());
    }
    /**
     * untuk insert untuk username dan pass 
     * @param entNamaBadan
     * @param entViewUser
     * @return
     * @throws DBException 
     */
    public static synchronized long insertExc(NamaBadan entNamaBadan,ViewUser entViewUser) throws DBException {
        try {
                PstViewUser pstViewUser = new PstViewUser(0);
                
                pstViewUser.setString(FLD_USERID, entNamaBadan.getNbNPWPD());
                pstViewUser.setString(FLD_USER_NAMA, entNamaBadan.getNbNPWPD());
                pstViewUser.setString(FLD_PASSWORD, entViewUser.getVuPassword());
                pstViewUser.setDate(FLD_CREATE_DATE, new Date());
                pstViewUser.setDate(FLD_LAST_LOGIN, new Date());
                pstViewUser.setString(FLD_NIP, entNamaBadan.getNbNip());
                pstViewUser.setString(FLD_KD_JABATAN, entViewUser.getVuKdJabatan());
                pstViewUser.setString(FLD_NPWPD, entNamaBadan.getNbNPWPD());
                pstViewUser.setString(FLD_KD_JENIS_USAHA, entViewUser.getVukdJenisUsaha());
                pstViewUser.setString(FLD_KD_JENIS_WP, entViewUser.getVuKodeJenisWp());
                pstViewUser.setString(FLD_KD_SUBJENIS_WP, entViewUser.getVukdSubJeniswp());
                pstViewUser.setString(FLD_KD_LOKASI, entViewUser.getVuKdLokasi());
                pstViewUser.setString(FLD_KD_SUBLOKASI, entViewUser.getVuSublokasi());
                pstViewUser.setString(FLD_NO_TELP, entViewUser.getVuNoTelp());
                pstViewUser.setString(FLD_NAMA_BADAN, entViewUser.getVuNamaBadan());
                pstViewUser.setDouble(FLD_STATUS, entViewUser.getVuStatus());
                
                pstViewUser.insert();
            
            
            //entViewUser.setOID(pstViewUser.getString(FLD_USERID));
            
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstViewUser(0), DBException.UNKNOWN);
        }
        return entNamaBadan.getOID();
    }
    

    public long insertExc(Entity entity) throws Exception {
        return insertExc((NamaBadan) entity);
    }

    public static void resultToObject(ResultSet rs, NamaBadan entNamaBadan) {
//        try {
//            entNamaBadan.setOID(rs.getLong(PstViewUser.fieldNames[PstViewUser.FLD_BADAN_ID]));
//            entNamaBadan.setNbNPWPD(rs.getString(PstViewUser.fieldNames[PstViewUser.FLD_NPWPD]));
//            entNamaBadan.setNbNama(rs.getString(PstViewUser.fieldNames[PstViewUser.FLD_NAMA]));
//            entNamaBadan.setNbAlamat(rs.getString(PstViewUser.fieldNames[PstViewUser.FLD_ALAMAT]));
//            entNamaBadan.setNbRT(rs.getString(PstViewUser.fieldNames[PstViewUser.FLD_RT]));
//            entNamaBadan.setNbRW(rs.getString(PstViewUser.fieldNames[PstViewUser.FLD_RW]));
//            entNamaBadan.setNbKelurahan(rs.getString(PstViewUser.fieldNames[PstViewUser.FLD_KELURAHAN]));
//            entNamaBadan.setNbKecamatan(rs.getString(PstViewUser.fieldNames[PstViewUser.FLD_KECAMATAN]));
//            entNamaBadan.setNbKabupaten(rs.getString(PstViewUser.fieldNames[PstViewUser.FLD_KABUPATEN]));
//            entNamaBadan.setNbNamaBadan(rs.getString(PstViewUser.fieldNames[PstViewUser.FLD_NAMA_BADAN]));
//            entNamaBadan.setNbJenisUsaha(rs.getString(PstViewUser.fieldNames[PstViewUser.FLD_JENIS_USAHA]));
//            entNamaBadan.setNbAlamatUsaha(rs.getString(PstViewUser.fieldNames[PstViewUser.FLD_ALAMAT_USAHA]));
//            entNamaBadan.setNbKDJenisUsaha(rs.getString(PstViewUser.fieldNames[PstViewUser.FLD_KODE_JENIS_USAHA]));
//            entNamaBadan.setNbKDJenisWP(rs.getString(PstViewUser.fieldNames[PstViewUser.FLD_KODE_JENIS_WP]));
//            entNamaBadan.setNbSubjenisWP(rs.getString(PstViewUser.fieldNames[PstViewUser.FLD_SUBJENIS_WP]));
//            entNamaBadan.setNbKDLokasi(rs.getString(PstViewUser.fieldNames[PstViewUser.FLD_KD_LOKASI]));
//            entNamaBadan.setNbTarif(rs.getDouble(PstViewUser.fieldNames[PstViewUser.FLD_TARIF]));
//            entNamaBadan.setnNoTelepon(rs.getString(PstViewUser.fieldNames[PstViewUser.FLD_NO_TLP]));
//            entNamaBadan.setParentId(rs.getLong(PstViewUser.fieldNames[PstViewUser.FLD_PARENT_ID]));
//            entNamaBadan.setTahunDaftar(rs.getString(PstViewUser.fieldNames[PstViewUser.FLD_TAHUN_DAFTAR]));
//            entNamaBadan.setNoIjin(rs.getString(PstViewUser.fieldNames[PstViewUser.FLD_NO_IJIN]));
//            entNamaBadan.setTahunBeroperasi(rs.getString(PstViewUser.fieldNames[PstViewUser.FLD_TAHUN_BEROPERASI]));
//            entNamaBadan.setStatusUsaha(rs.getInt(PstViewUser.fieldNames[PstViewUser.FLD_STATUS_USAHA]));
//            entNamaBadan.setKeterangan(rs.getString(PstViewUser.fieldNames[PstViewUser.FLD_KETERANGAN]));
//            entNamaBadan.setNoIdentitas(rs.getString(PstViewUser.fieldNames[PstViewUser.FLD_NO_IDENTITAS]));
//            entNamaBadan.setNemail(rs.getString(PstViewUser.fieldNames[PstViewUser.FLD_EMAIL]));
//        } catch (Exception e) {
//        }
    }

    public static void resultToObjectJoin(ResultSet rs, NamaBadan entNamaBadan) {
//        try {
//            entNamaBadan.setNbNPWPD(rs.getString(PstViewUser.fieldNames[PstViewUser.FLD_NPWPD]));
//            entNamaBadan.setNbNama(rs.getString(PstViewUser.fieldNames[PstViewUser.FLD_NAMA]));
//            entNamaBadan.setNbAlamat(rs.getString(PstViewUser.fieldNames[PstViewUser.FLD_ALAMAT]));
//            entNamaBadan.setNbKelurahan(rs.getString(PstViewUser.fieldNames[PstViewUser.FLD_KELURAHAN]));
//            entNamaBadan.setNbKecamatan(rs.getString(PstViewUser.fieldNames[PstViewUser.FLD_KECAMATAN]));
//            entNamaBadan.setNbKabupaten(rs.getString(PstViewUser.fieldNames[PstViewUser.FLD_KABUPATEN]));
//            entNamaBadan.setNbNamaBadan(rs.getString(PstViewUser.fieldNames[PstViewUser.FLD_NAMA_BADAN]));
//            entNamaBadan.setNbTarif(rs.getDouble(PstViewUser.fieldNames[PstViewUser.FLD_TARIF]));
//            entNamaBadan.setNbKDJenisUsaha(rs.getString(PstViewUser.fieldNames[PstViewUser.FLD_KODE_JENIS_USAHA]));
//            entNamaBadan.setNbJenisUsaha(rs.getString(PstViewUser.fieldNames[PstViewUser.FLD_JENIS_USAHA]));
//            entNamaBadan.setNbKDJenisWP(rs.getString(PstViewUser.fieldNames[PstViewUser.FLD_KODE_JENIS_WP]));
//            entNamaBadan.setNbSubjenisWP(rs.getString(PstViewUser.fieldNames[PstViewUser.FLD_SUBJENIS_WP]));
//            entNamaBadan.setNbUserId(rs.getString(PstAppUserWP.fieldNames[PstAppUserWP.FLD_USER_ID]));
//            entNamaBadan.setNbNip(rs.getString(PstAppUserWP.fieldNames[PstAppUserWP.FLD_NIP]));
//            entNamaBadan.setnUserName(rs.getString(PstAppUserWP.fieldNames[PstAppUserWP.FLD_USER_NAMA]));
//            entNamaBadan.setNoSubRekening(rs.getString("NO_SUBREKENING"));
//            entNamaBadan.setNamaJenisWP(rs.getString("JENIS_WP"));
//            entNamaBadan.setKdLokasi(rs.getString("KODE_LOKASI"));
//            entNamaBadan.setNemail(rs.getString("EMAIL"));
//            entNamaBadan.setOID(rs.getLong(PstViewUser.fieldNames[PstViewUser.FLD_BADAN_ID]));
//
//        } catch (Exception e) {
//        }
    }
    
    public static void setoidin(ResultSet rs, NamaBadan entNamaBadan) {
        try {
            entNamaBadan.setOID(rs.getLong(PstViewUser.fieldNames[PstViewUser.FLD_USERID]));
        } catch (Exception e) {
        }
    }
    
    public static void resultToObjectJoinSpt(ResultSet rs, NamaBadan entNamaBadan) {
//        try {
//            entNamaBadan.setNbNPWPD(rs.getString(PstViewUser.fieldNames[PstViewUser.FLD_NPWPD]));
//            entNamaBadan.setNbNama(rs.getString(PstViewUser.fieldNames[PstViewUser.FLD_NAMA]));
//            entNamaBadan.setNbAlamat(rs.getString(PstViewUser.fieldNames[PstViewUser.FLD_ALAMAT]));
//            entNamaBadan.setNbKelurahan(rs.getString(PstViewUser.fieldNames[PstViewUser.FLD_KELURAHAN]));
//            entNamaBadan.setNbKecamatan(rs.getString(PstViewUser.fieldNames[PstViewUser.FLD_KECAMATAN]));
//            entNamaBadan.setNbKabupaten(rs.getString(PstViewUser.fieldNames[PstViewUser.FLD_KABUPATEN]));
//            entNamaBadan.setNbNamaBadan(rs.getString(PstViewUser.fieldNames[PstViewUser.FLD_NAMA_BADAN]));
//            entNamaBadan.setNbTarif(rs.getDouble(PstViewUser.fieldNames[PstViewUser.FLD_TARIF]));
//            entNamaBadan.setNbKDJenisUsaha(rs.getString(PstViewUser.fieldNames[PstViewUser.FLD_KODE_JENIS_USAHA]));
//            entNamaBadan.setNbJenisUsaha(rs.getString(PstViewUser.fieldNames[PstViewUser.FLD_JENIS_USAHA]));
//            entNamaBadan.setNbKDJenisWP(rs.getString(PstViewUser.fieldNames[PstViewUser.FLD_KODE_JENIS_WP]));
//            entNamaBadan.setNbSubjenisWP(rs.getString(PstViewUser.fieldNames[PstViewUser.FLD_SUBJENIS_WP]));
//            entNamaBadan.setNbUserId(rs.getString(PstAppUserWP.fieldNames[PstAppUserWP.FLD_USER_ID]));
//            entNamaBadan.setNbNip(rs.getString(PstAppUserWP.fieldNames[PstAppUserWP.FLD_NIP]));
//            entNamaBadan.setnUserName(rs.getString(PstAppUserWP.fieldNames[PstAppUserWP.FLD_USER_NAMA]));
//            entNamaBadan.setnNoTelepon(rs.getString(PstViewUser.fieldNames[PstViewUser.FLD_NO_TLP]));
//        } catch (Exception e) {
//        }
    }

    public static Vector listAll() {
        return list(0, 500, "", "");
    }

    public static Vector list(int limitStart, int recordToGet, String whereClause, String order) {
        Vector lists = new Vector();
        DBResultSet dbrs = null;
        try {
            String sql = "SELECT * FROM " + TBL_VIEW_USER;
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
                NamaBadan entNamaBadan = new NamaBadan();
                resultToObject(rs, entNamaBadan);
                lists.add(entNamaBadan);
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
    
     public static Vector selectOidin(NamaBadan entNamaBada) {
        Vector lists = new Vector();
        DBResultSet dbrs = null;
        try {
            String sql = "SELECT `BADAN_ID` FROM `view_nama_badan` ORDER BY `BADAN_ID` DESC LIMIT 1";
           
            dbrs = DBHandler.execQueryResult(sql);
            ResultSet rs = dbrs.getResultSet();
            while (rs.next()) {
                setoidin(rs, entNamaBada);
                lists.add(entNamaBada);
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
//        try {
//            String sql = "SELECT namaBadan." + fieldNames[FLD_NPWPD] + ", "
//                    + "namaBadan." + fieldNames[FLD_NAMA] + ", "
//                    + "namaBadan." + fieldNames[FLD_NAMA_BADAN] + ", "
//                    + "namaBadan." + fieldNames[FLD_ALAMAT] + ", "
//                    + "namaBadan." + fieldNames[FLD_KELURAHAN] + ", "
//                    + "namaBadan." + fieldNames[FLD_KECAMATAN] + ", "
//                    + "namaBadan." + fieldNames[FLD_KABUPATEN] + ","
//                    + "namaBadan." + fieldNames[FLD_JENIS_USAHA] + ", "
//                    + "namaBadan." + fieldNames[FLD_SUBJENIS_WP] + ", "
//                    + "namaBadan." + fieldNames[FLD_KODE_JENIS_USAHA] + ", "
//                    + "namaBadan." + fieldNames[FLD_KODE_JENIS_WP] + ", "
//                    + "namaBadan." + fieldNames[FLD_TARIF] + ", "
//                    + "namaBadan." + fieldNames[FLD_BADAN_ID] + ", "
//                    +  PstAppUserWP.fieldNames[PstAppUserWP.FLD_USER_ID] + ", "
//                    +  PstAppUserWP.fieldNames[PstAppUserWP.FLD_NIP] + ", "
//                    + "namaBadan."+PstAppUserWP.fieldNames[PstAppUserWP.FLD_USER_NAMA] + ", "
//                    + "namaBadan.NO_SUBREKENING, "
//                    + "namaBadan.JENIS_WP, "
//                    + "namaBadan.KODE_LOKASI ,"
//                    + "namaBadan.EMAIL "
//                    + "FROM " + PstAppUserWP.TBL_APPUSERWP + " viewUser "
//                    + "INNER JOIN " + TBL_NAMABADAN + " namaBadan "
//                    + "ON viewUser." + PstAppUserWP.fieldNames[PstAppUserWP.FLD_NPWPD] + "=namaBadan." + fieldNames[FLD_NPWPD];
//            if (whereClause != null && whereClause.length() > 0) {
//                sql = sql + " WHERE " + whereClause;
//            }
//            if (order != null && order.length() > 0) {
//                sql = sql + " ORDER BY " + order;
//            }
//            if (limitStart == 0 && recordToGet == 0) {
//                sql = sql + "";
//            } else {
//                sql = sql + " LIMIT " + limitStart + "," + recordToGet;
//            }
//
//            dbrs = DBHandler.execQueryResult(sql);
//            ResultSet rs = dbrs.getResultSet();
//            while (rs.next()) {
//                NamaBadan entNamaBadan = new NamaBadan();
//                resultToObjectJoin(rs, entNamaBadan);
//                lists.add(entNamaBadan);
//            }
//            rs.close();
//            return lists;
//        } catch (Exception e) {
//            System.out.println(e);
//        } finally {
//            DBResultSet.close(dbrs);
//        }
        return new Vector();
    }

    public static Vector listJoinSpt(int limitStart, int recordToGet, String whereClause, String order) {
        Vector lists = new Vector();
        DBResultSet dbrs = null;
//        try {
//            String sql = "SELECT namaBadan." + fieldNames[FLD_NPWPD] + ", "
//                    + "namaBadan." + fieldNames[FLD_NAMA] + ", "
//                    + "namaBadan." + fieldNames[FLD_NAMA_BADAN] + ", "
//                    + "namaBadan." + fieldNames[FLD_ALAMAT] + ", "
//                    + "namaBadan." + fieldNames[FLD_KELURAHAN] + ", "
//                    + "namaBadan." + fieldNames[FLD_KECAMATAN] + ", "
//                    + "namaBadan." + fieldNames[FLD_KABUPATEN] + ","
//                    + "namaBadan." + fieldNames[FLD_JENIS_USAHA] + ", "
//                    + "namaBadan." + fieldNames[FLD_SUBJENIS_WP] + ", "
//                    + "namaBadan." + fieldNames[FLD_KODE_JENIS_USAHA] + ", "
//                    + "namaBadan." + fieldNames[FLD_KODE_JENIS_WP] + ", "
//                    + "namaBadan." + fieldNames[FLD_TARIF] + ", "
//                    + "namaBadan." + fieldNames[FLD_NO_TLP] + ", "
//                    + "viewUser." + PstAppUserWP.fieldNames[PstAppUserWP.FLD_USER_ID] + ", "
//                    + "viewUser." + PstAppUserWP.fieldNames[PstAppUserWP.FLD_NIP] + ", "
//                    + "viewUser." + PstAppUserWP.fieldNames[PstAppUserWP.FLD_USER_NAMA] + " "
//                    + "FROM " + PstAppUserWP.TBL_APPUSERWP + " viewUser "
//                    + "INNER JOIN " + TBL_NAMABADAN + " namaBadan "
//                    + "ON viewUser." + PstAppUserWP.fieldNames[PstAppUserWP.FLD_NPWPD] + "=namaBadan." + fieldNames[FLD_NPWPD];
//            if (whereClause != null && whereClause.length() > 0) {
//                sql = sql + " WHERE " + whereClause;
//            }
//            if (order != null && order.length() > 0) {
//                sql = sql + " ORDER BY " + order;
//            }
//            if (limitStart == 0 && recordToGet == 0) {
//                sql = sql + "";
//            } else {
//                sql = sql + " LIMIT " + limitStart + "," + recordToGet;
//            }
//
//            dbrs = DBHandler.execQueryResult(sql);
//            ResultSet rs = dbrs.getResultSet();
//            while (rs.next()) {
//                NamaBadan entNamaBadan = new NamaBadan();
//                resultToObjectJoinSpt(rs, entNamaBadan);
//                lists.add(entNamaBadan);
//            }
//            rs.close();
//            return lists;
//        } catch (Exception e) {
//            System.out.println(e);
//        } finally {
//            DBResultSet.close(dbrs);
//        }
        return new Vector();
    }

    public static boolean checkOID(long entNamaBadanId) {
        DBResultSet dbrs = null;
        boolean result = false;
        try {
            String sql = "SELECT * FROM " + TBL_VIEW_USER + " WHERE "
                    + PstViewUser.fieldNames[PstViewUser.FLD_NPWPD] + " = " + entNamaBadanId;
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
            String sql = "SELECT COUNT(" + PstViewUser.fieldNames[PstViewUser.FLD_NPWPD] + ") FROM " + TBL_VIEW_USER;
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

    public static int findLimitStart(long oid, int recordToGet, String whereClause, String orderClause) {
        int size = getCount(whereClause);
        int start = 0;
        boolean found = false;
        for (int i = 0; (i < size) && !found; i = i + recordToGet) {
            Vector list = list(i, recordToGet, whereClause, orderClause);
            start = i;
            if (list.size() > 0) {
                for (int ls = 0; ls < list.size(); ls++) {
                    NamaBadan entNamaBadan = (NamaBadan) list.get(ls);
                    if (oid == entNamaBadan.getOID()) {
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
        } else if (start == (vectSize - recordToGet)) {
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
        return cmd;
    }
    
    /**
     * menghapus data user
     * @param npwpd -> npwpd wp yang di hapus
     * @return 
     */
    public static int deleteUser(String npwpd) {
        int status = 0;
        DBResultSet dbrs = null;
        try {
            String sql = "DELETE FROM `"+TBL_VIEW_USER+"` WHERE `"+fieldNames[FLD_USERID]+"` = '"+npwpd+"'";
            DBHandler.execUpdate(sql);
            status = 1;
            return status;
        } catch (Exception e) {
            System.out.println(e);
        } finally {
            DBResultSet.close(dbrs);
        }
        return status;
    }
}
