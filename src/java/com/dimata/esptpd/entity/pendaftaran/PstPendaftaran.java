package com.dimata.esptpd.entity.pendaftaran;

import java.sql.*;
import com.dimata.util.lang.I_Language;
import com.dimata.qdep.db.*;
import com.dimata.qdep.entity.*;
import com.dimata.eSptpd.entity.pendaftaran.Pendaftaran;
import com.dimata.util.Command;
import java.util.HashMap;
import java.util.Vector;

public class PstPendaftaran extends DBHandler implements I_DBInterface, I_DBType, I_PersintentExc, I_Language {

    public static final String TBL_PENDAFTARAN = "tb_pendaftaran";
    public static final int FLD_NOMOR = 0;
    public static final int FLD_NPWPD = 1;
    public static final int FLD_NAMA_USAHA = 2;
    public static final int FLD_MEREK_USAHA = 3;
    public static final int FLD_KD_KAB_USAHA = 4;
    public static final int FLD_KD_KEC_USAHA = 5;
    public static final int FLD_KD_KEL_USAHA = 6;
    public static final int FLD_KD_BR_USAHA = 7;
    public static final int FLD_ALAMAT_USAHA = 8;
    public static final int FLD_TLP_USAHA = 9;
    public static final int FLD_KODE_POS_USAHA = 10;
    public static final int FLD_BIDANG_USAHA = 11;
    public static final int FLD_NAMA_PEMILIK = 12;
    public static final int FLD_JABATAN = 13;
    public static final int FLD_ALAMAT = 14;
    public static final int FLD_TLP_PEMILIK = 15;
    public static final int FLD_TMT = 16;
    public static final int FLD_TGL_DAFTAR = 17;
    public static final int FLD_JML_KAMAR = 18;
    public static final int FLD_HRG_KAMAR = 19;
    public static final int FLD_JML_MEJA = 20;
    public static final int FLD_JML_KURSI = 21;
    public static final int FLD_HARGA_PORSI = 22;
    public static final int FLD_RATA2_SEWA = 23;
    public static final int FLD_PENJUALAN = 24;
    public static final int FLD_STATUS = 25;
    public static final int FLD_TGL = 26;
    public static final int FLD_PASSWORD = 27;

    public static String[] fieldNames = {
        "nomor",
        "npwpd",
        "nama_usaha",
        "merek_usaha",
        "kd_kab_usaha",
        "kd_kec_usaha",
        "kd_kel_usaha",
        "kd_br_usaha",
        "alamat_usaha",
        "tlp_usaha",
        "kode_pos_usaha",
        "bidang_usaha",
        "nama_pemilik",
        "jabatan",
        "alamat",
        "tlp_pemilik",
        "tmt",
        "tgl_daftar",
        "jml_kamar",
        "hrg_kamar",
        "jml_meja",
        "jml_kursi",
        "harga_porsi",
        "rata2_sewa",
        "penjualan",
        "status",
        "tgl",
        "password"
    };

    public static int[] fieldTypes = {
        TYPE_LONG + TYPE_PK + TYPE_ID,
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
        TYPE_STRING,
        TYPE_STRING,
        TYPE_STRING,
        TYPE_STRING,
        TYPE_STRING,
        TYPE_DATE,
        TYPE_DATE,
        TYPE_INT,
        TYPE_INT,
        TYPE_INT,
        TYPE_INT,
        TYPE_FLOAT,
        TYPE_FLOAT,
        TYPE_FLOAT,
        TYPE_STRING,
        TYPE_DATE,
        TYPE_STRING
    };

    public PstPendaftaran() {
    }

    public PstPendaftaran(int i) throws DBException {
        super(new PstPendaftaran());
    }

    public PstPendaftaran(String sOid) throws DBException {
        super(new PstPendaftaran(0));
        if (!locate(sOid)) {
            throw new DBException(this, DBException.RECORD_NOT_FOUND);
        } else {
            return;
        }
    }

    public PstPendaftaran(long lOid) throws DBException {
        super(new PstPendaftaran(0));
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
        return TBL_PENDAFTARAN;
    }

    public String[] getFieldNames() {
        return fieldNames;
    }

    public int[] getFieldTypes() {
        return fieldTypes;
    }

    public String getPersistentName() {
        return new PstPendaftaran().getClass().getName();
    }
    
    public static Pendaftaran getByLoginIDAndPassword(String loginID, String password, String noTelp) {
        if ((loginID == null) || (loginID.length() < 1) || (password == null) || (password.length() < 1)) {
            return null;
        }

        try {

            String whereClause = " " + fieldNames[FLD_NPWPD] + "='" + loginID.trim() + "' AND "
                    + fieldNames[FLD_PASSWORD] + "='" + password.trim() + "'";

            Vector appUsers = listLogin(0, 0, whereClause, "");

            if ((appUsers == null) || (appUsers.size() != 1)) {
                return new Pendaftaran();
            }

            return (Pendaftaran) appUsers.get(0);

        } catch (Exception e) {
            System.out.println("getByLoginIDAndPassword " + e);
            return null;
        }
    }

    public static Pendaftaran fetchExc(long oid) throws DBException {
        try {
            Pendaftaran entPendaftaran = new Pendaftaran();
            PstPendaftaran pstPendaftaran = new PstPendaftaran(oid);
            entPendaftaran.setOID(oid);
            entPendaftaran.setNpwpd(pstPendaftaran.getString(FLD_NPWPD));
            entPendaftaran.setNama_usaha(pstPendaftaran.getString(FLD_NAMA_USAHA));
            entPendaftaran.setMerek_usaha(pstPendaftaran.getString(FLD_MEREK_USAHA));
            entPendaftaran.setKd_kab_usaha(pstPendaftaran.getString(FLD_KD_KAB_USAHA));
            entPendaftaran.setKd_kec_usaha(pstPendaftaran.getString(FLD_KD_KEC_USAHA));
            entPendaftaran.setKd_kel_usaha(pstPendaftaran.getString(FLD_KD_KEL_USAHA));
            entPendaftaran.setKd_br_usaha(pstPendaftaran.getString(FLD_KD_BR_USAHA));
            entPendaftaran.setAlamat_usaha(pstPendaftaran.getString(FLD_ALAMAT_USAHA));
            entPendaftaran.setTlp_usaha(pstPendaftaran.getString(FLD_TLP_USAHA));
            entPendaftaran.setKode_pos_usaha(pstPendaftaran.getString(FLD_KODE_POS_USAHA));
            entPendaftaran.setBidang_usaha(pstPendaftaran.getString(FLD_BIDANG_USAHA));
            entPendaftaran.setNama_pemilik(pstPendaftaran.getString(FLD_NAMA_PEMILIK));
            entPendaftaran.setJabatan(pstPendaftaran.getString(FLD_JABATAN));
            entPendaftaran.setAlamat(pstPendaftaran.getString(FLD_ALAMAT));
            entPendaftaran.setTlp_pemilik(pstPendaftaran.getString(FLD_TLP_PEMILIK));
            entPendaftaran.setTmt(pstPendaftaran.getDate(FLD_TMT));
            entPendaftaran.setTgl_daftar(pstPendaftaran.getDate(FLD_TGL_DAFTAR));
            entPendaftaran.setJml_kamar(pstPendaftaran.getInt(FLD_JML_KAMAR));
            entPendaftaran.setHrg_kamar(pstPendaftaran.getInt(FLD_HRG_KAMAR));
            entPendaftaran.setJml_meja(pstPendaftaran.getInt(FLD_JML_MEJA));
            entPendaftaran.setJml_kursi(pstPendaftaran.getInt(FLD_JML_KURSI));
            entPendaftaran.setHarga_porsi(pstPendaftaran.getdouble(FLD_HARGA_PORSI));
            entPendaftaran.setRata2_sewa(pstPendaftaran.getdouble(FLD_RATA2_SEWA));
            entPendaftaran.setPenjualan(pstPendaftaran.getdouble(FLD_PENJUALAN));
            entPendaftaran.setStatus(pstPendaftaran.getString(FLD_STATUS));
            entPendaftaran.setTgl(pstPendaftaran.getDate(FLD_TGL));
            entPendaftaran.setPassword(pstPendaftaran.getString(FLD_PASSWORD));
            return entPendaftaran;
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstPendaftaran(0), DBException.UNKNOWN);
        }
    }

    public long fetchExc(Entity entity) throws Exception {
        Pendaftaran entPendaftaran = fetchExc(entity.getOID());
        entity = (Entity) entPendaftaran;
        return entPendaftaran.getOID();
    }

    public static synchronized long updateExc(Pendaftaran entPendaftaran) throws DBException {
        try {
            if (entPendaftaran.getOID() != 0) {
                PstPendaftaran pstPendaftaran = new PstPendaftaran(entPendaftaran.getOID());
                pstPendaftaran.setString(FLD_NPWPD, entPendaftaran.getNpwpd());
                pstPendaftaran.setString(FLD_NAMA_USAHA, entPendaftaran.getNama_usaha());
                pstPendaftaran.setString(FLD_MEREK_USAHA, entPendaftaran.getMerek_usaha());
                pstPendaftaran.setString(FLD_KD_KAB_USAHA, entPendaftaran.getKd_kab_usaha());
                pstPendaftaran.setString(FLD_KD_KEC_USAHA, entPendaftaran.getKd_kec_usaha());
                pstPendaftaran.setString(FLD_KD_KEL_USAHA, entPendaftaran.getKd_kel_usaha());
                pstPendaftaran.setString(FLD_KD_BR_USAHA, entPendaftaran.getKd_br_usaha());
                pstPendaftaran.setString(FLD_ALAMAT_USAHA, entPendaftaran.getAlamat_usaha());
                pstPendaftaran.setString(FLD_TLP_USAHA, entPendaftaran.getTlp_usaha());
                pstPendaftaran.setString(FLD_KODE_POS_USAHA, entPendaftaran.getKode_pos_usaha());
                pstPendaftaran.setString(FLD_BIDANG_USAHA, entPendaftaran.getBidang_usaha());
                pstPendaftaran.setString(FLD_NAMA_PEMILIK, entPendaftaran.getNama_pemilik());
                pstPendaftaran.setString(FLD_JABATAN, entPendaftaran.getJabatan());
                pstPendaftaran.setString(FLD_ALAMAT, entPendaftaran.getAlamat());
                pstPendaftaran.setString(FLD_TLP_PEMILIK, entPendaftaran.getTlp_pemilik());
                pstPendaftaran.setDate(FLD_TMT, entPendaftaran.getTmt());
                pstPendaftaran.setDate(FLD_TGL_DAFTAR, entPendaftaran.getTgl_daftar());
                pstPendaftaran.setInt(FLD_JML_KAMAR, entPendaftaran.getJml_kamar());
                pstPendaftaran.setInt(FLD_HRG_KAMAR, entPendaftaran.getHrg_kamar());
                pstPendaftaran.setInt(FLD_JML_MEJA, entPendaftaran.getJml_meja());
                pstPendaftaran.setInt(FLD_JML_KURSI, entPendaftaran.getJml_kursi());
                pstPendaftaran.setDouble(FLD_HARGA_PORSI, entPendaftaran.getHarga_porsi());
                pstPendaftaran.setDouble(FLD_RATA2_SEWA, entPendaftaran.getRata2_sewa());
                pstPendaftaran.setDouble(FLD_PENJUALAN, entPendaftaran.getPenjualan());
                pstPendaftaran.setString(FLD_STATUS, entPendaftaran.getStatus());
                pstPendaftaran.setDate(FLD_TGL, entPendaftaran.getTgl());
                pstPendaftaran.setString(FLD_PASSWORD, entPendaftaran.getPassword());
                pstPendaftaran.update();
                return entPendaftaran.getOID();
            }
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstPendaftaran(0), DBException.UNKNOWN);
        }
        return 0;
    }

    public long updateExc(Entity entity) throws Exception {
        return updateExc((Pendaftaran) entity);
    }

    public static synchronized long deleteExc(long oid) throws DBException {
        try {
            PstPendaftaran pstPendaftaran = new PstPendaftaran(oid);
            pstPendaftaran.delete();
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstPendaftaran(0), DBException.UNKNOWN);
        }
        return oid;
    }

    public long deleteExc(Entity entity) throws Exception {
        if (entity == null) {
            throw new DBException(this, DBException.RECORD_NOT_FOUND);
        }
        return deleteExc(entity.getOID());
    }

    public static synchronized long insertExc(Pendaftaran entPendaftaran) throws DBException {
        try {
            PstPendaftaran pstPendaftaran = new PstPendaftaran(0);
            pstPendaftaran.setString(FLD_NPWPD, entPendaftaran.getNpwpd());
            pstPendaftaran.setString(FLD_NAMA_USAHA, entPendaftaran.getNama_usaha());
            pstPendaftaran.setString(FLD_MEREK_USAHA, entPendaftaran.getMerek_usaha());
            pstPendaftaran.setString(FLD_KD_KAB_USAHA, entPendaftaran.getKd_kab_usaha());
            pstPendaftaran.setString(FLD_KD_KEC_USAHA, entPendaftaran.getKd_kec_usaha());
            pstPendaftaran.setString(FLD_KD_KEL_USAHA, entPendaftaran.getKd_kel_usaha());
            pstPendaftaran.setString(FLD_KD_BR_USAHA, entPendaftaran.getKd_br_usaha());
            pstPendaftaran.setString(FLD_ALAMAT_USAHA, entPendaftaran.getAlamat_usaha());
            pstPendaftaran.setString(FLD_TLP_USAHA, entPendaftaran.getTlp_usaha());
            pstPendaftaran.setString(FLD_KODE_POS_USAHA, entPendaftaran.getKode_pos_usaha());
            pstPendaftaran.setString(FLD_BIDANG_USAHA, entPendaftaran.getBidang_usaha());
            pstPendaftaran.setString(FLD_NAMA_PEMILIK, entPendaftaran.getNama_pemilik());
            pstPendaftaran.setString(FLD_JABATAN, entPendaftaran.getJabatan());
            pstPendaftaran.setString(FLD_ALAMAT, entPendaftaran.getAlamat());
            pstPendaftaran.setString(FLD_TLP_PEMILIK, entPendaftaran.getTlp_pemilik());
            pstPendaftaran.setDate(FLD_TMT, entPendaftaran.getTmt());
            pstPendaftaran.setDate(FLD_TGL_DAFTAR, entPendaftaran.getTgl_daftar());
            pstPendaftaran.setInt(FLD_JML_KAMAR, entPendaftaran.getJml_kamar());
            pstPendaftaran.setInt(FLD_HRG_KAMAR, entPendaftaran.getHrg_kamar());
            pstPendaftaran.setInt(FLD_JML_MEJA, entPendaftaran.getJml_meja());
            pstPendaftaran.setInt(FLD_JML_KURSI, entPendaftaran.getJml_kursi());
            pstPendaftaran.setDouble(FLD_HARGA_PORSI, entPendaftaran.getHarga_porsi());
            pstPendaftaran.setDouble(FLD_RATA2_SEWA, entPendaftaran.getRata2_sewa());
            pstPendaftaran.setDouble(FLD_PENJUALAN, entPendaftaran.getPenjualan());
            pstPendaftaran.setString(FLD_STATUS, entPendaftaran.getStatus());
            pstPendaftaran.setDate(FLD_TGL, entPendaftaran.getTgl());
            pstPendaftaran.setString(FLD_PASSWORD, entPendaftaran.getPassword());
            pstPendaftaran.insert();
            entPendaftaran.setOID(pstPendaftaran.getLong(FLD_NOMOR));
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstPendaftaran(0), DBException.UNKNOWN);
        }
        return entPendaftaran.getOID();
    }

    public long insertExc(Entity entity) throws Exception {
        return insertExc((Pendaftaran) entity);
    }

    public static void resultToObject(ResultSet rs, Pendaftaran entPendaftaran) {
        try {
            entPendaftaran.setOID(rs.getLong(PstPendaftaran.fieldNames[PstPendaftaran.FLD_NOMOR]));
            entPendaftaran.setNpwpd(rs.getString(PstPendaftaran.fieldNames[PstPendaftaran.FLD_NPWPD]));
            entPendaftaran.setNama_usaha(rs.getString(PstPendaftaran.fieldNames[PstPendaftaran.FLD_NAMA_USAHA]));
            entPendaftaran.setMerek_usaha(rs.getString(PstPendaftaran.fieldNames[PstPendaftaran.FLD_MEREK_USAHA]));
            entPendaftaran.setKd_kab_usaha(rs.getString(PstPendaftaran.fieldNames[PstPendaftaran.FLD_KD_KAB_USAHA]));
            entPendaftaran.setKd_kec_usaha(rs.getString(PstPendaftaran.fieldNames[PstPendaftaran.FLD_KD_KEC_USAHA]));
            entPendaftaran.setKd_kel_usaha(rs.getString(PstPendaftaran.fieldNames[PstPendaftaran.FLD_KD_KEL_USAHA]));
            entPendaftaran.setKd_br_usaha(rs.getString(PstPendaftaran.fieldNames[PstPendaftaran.FLD_KD_BR_USAHA]));
            entPendaftaran.setAlamat_usaha(rs.getString(PstPendaftaran.fieldNames[PstPendaftaran.FLD_ALAMAT_USAHA]));
            entPendaftaran.setTlp_usaha(rs.getString(PstPendaftaran.fieldNames[PstPendaftaran.FLD_TLP_USAHA]));
            entPendaftaran.setKode_pos_usaha(rs.getString(PstPendaftaran.fieldNames[PstPendaftaran.FLD_KODE_POS_USAHA]));
            entPendaftaran.setBidang_usaha(rs.getString(PstPendaftaran.fieldNames[PstPendaftaran.FLD_BIDANG_USAHA]));
            entPendaftaran.setNama_pemilik(rs.getString(PstPendaftaran.fieldNames[PstPendaftaran.FLD_NAMA_PEMILIK]));
            entPendaftaran.setJabatan(rs.getString(PstPendaftaran.fieldNames[PstPendaftaran.FLD_JABATAN]));
            entPendaftaran.setAlamat(rs.getString(PstPendaftaran.fieldNames[PstPendaftaran.FLD_ALAMAT]));
            entPendaftaran.setTlp_pemilik(rs.getString(PstPendaftaran.fieldNames[PstPendaftaran.FLD_TLP_PEMILIK]));
            entPendaftaran.setTmt(rs.getDate(PstPendaftaran.fieldNames[PstPendaftaran.FLD_TMT]));
            entPendaftaran.setTgl_daftar(rs.getDate(PstPendaftaran.fieldNames[PstPendaftaran.FLD_TGL_DAFTAR]));
            entPendaftaran.setJml_kamar(rs.getInt(PstPendaftaran.fieldNames[PstPendaftaran.FLD_JML_KAMAR]));
            entPendaftaran.setHrg_kamar(rs.getInt(PstPendaftaran.fieldNames[PstPendaftaran.FLD_HRG_KAMAR]));
            entPendaftaran.setJml_meja(rs.getInt(PstPendaftaran.fieldNames[PstPendaftaran.FLD_JML_MEJA]));
            entPendaftaran.setJml_kursi(rs.getInt(PstPendaftaran.fieldNames[PstPendaftaran.FLD_JML_KURSI]));
            entPendaftaran.setHarga_porsi(rs.getDouble(PstPendaftaran.fieldNames[PstPendaftaran.FLD_HARGA_PORSI]));
            entPendaftaran.setRata2_sewa(rs.getDouble(PstPendaftaran.fieldNames[PstPendaftaran.FLD_RATA2_SEWA]));
            entPendaftaran.setPenjualan(rs.getDouble(PstPendaftaran.fieldNames[PstPendaftaran.FLD_PENJUALAN]));
            entPendaftaran.setStatus(rs.getString(PstPendaftaran.fieldNames[PstPendaftaran.FLD_STATUS]));
            entPendaftaran.setTgl(rs.getDate(PstPendaftaran.fieldNames[PstPendaftaran.FLD_TGL]));
            entPendaftaran.setPassword(rs.getString(PstPendaftaran.fieldNames[PstPendaftaran.FLD_PASSWORD]));
        } catch (Exception e) {
        }
    }

    public static Vector listAll() {
        return list(0, 500, "", "");
    }

    public static Vector list(int limitStart, int recordToGet, String whereClause, String order) {
        Vector lists = new Vector();
        DBResultSet dbrs = null;
        try {
            String sql = "SELECT * FROM " + TBL_PENDAFTARAN;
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
                Pendaftaran entPendaftaran = new Pendaftaran();
                resultToObject(rs, entPendaftaran);
                lists.add(entPendaftaran);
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
    
    public static Vector listLogin(int limitStart, int recordToGet, String whereClause, String order) {
        Vector lists = new Vector();
        DBResultSet dbrs = null;
        try {
            String sql = "SELECT * FROM dtaxintegration_tabanan.nama_badan ";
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
                Pendaftaran entPendaftaran = new Pendaftaran();
                entPendaftaran.setNpwpd(rs.getString("NPWPD"));
                lists.add(entPendaftaran);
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
     
    public static Vector listViewNamaBadan(int limitStart, int recordToGet, String whereClause, String order) {
        Vector lists = new Vector();
        DBResultSet dbrs = null;
        try {
            String sql = "SELECT*FROM `dtaxintegration_tabanan`.`nama_badan`";
                            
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
                HashMap <String,String> DataList = new HashMap<String,String>();
                DataList.put("tarif", rs.getString("TARIF"));
                lists.add(DataList);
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

    public static boolean checkOID(long entPendaftaranId) {
        DBResultSet dbrs = null;
        boolean result = false;
        try {
            String sql = "SELECT * FROM " + TBL_PENDAFTARAN + " WHERE "
                    + PstPendaftaran.fieldNames[PstPendaftaran.FLD_NOMOR] + " = " + entPendaftaranId;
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
            String sql = "SELECT COUNT(" + PstPendaftaran.fieldNames[PstPendaftaran.FLD_NOMOR] + ") FROM " + TBL_PENDAFTARAN;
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
                    Pendaftaran entPendaftaran = (Pendaftaran) list.get(ls);
                    if (oid == entPendaftaran.getOID()) {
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
    
    public static int updateNewPasswordPhrH(String userId, String currentPass, String newPass) throws DBException {
        DBResultSet dbrs = null;
        int result=1;
        try {
            String sql = "UPDATE " + TBL_PENDAFTARAN + " SET " +
                    fieldNames[FLD_PASSWORD] + " = '" + newPass +"'"+
                    " WHERE " +fieldNames[FLD_NPWPD] +" = '" + userId+"'";
            int Result = DBHandler.execUpdate(sql);
            
            //cek apakah password usudah berganti
            String whereNewPass = fieldNames[FLD_NPWPD] +" = '" + userId+"' AND "+fieldNames[FLD_PASSWORD]+" = '"+newPass+"'";
            result = getCount(whereNewPass);
            
        } catch (Exception e) {
            result = 0;
        } finally {
            DBResultSet.close(dbrs);
        }
        return result;
    }
}
