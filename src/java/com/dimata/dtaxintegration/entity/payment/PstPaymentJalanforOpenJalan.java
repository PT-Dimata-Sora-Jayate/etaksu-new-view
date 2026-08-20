/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.dimata.dtaxintegration.entity.payment;

/**
 *
 * @author dimata005
 */
import java.sql.*;
import com.dimata.util.lang.I_Language;
import com.dimata.qdep.db.*;
import com.dimata.qdep.entity.*;
import com.dimata.util.Command;
import com.dimata.wpupload.entity.esptpd.PstESPTPD;
import java.util.Vector;

public class PstPaymentJalanforOpenJalan extends DBHandler implements I_DBInterface, I_DBType, I_PersintentExc, I_Language {

    public static final String TBL_PAYMENTPHRFOROPENPHR = "integrasi_pembayaran_phr_bank";
    public static final int FLD_PEMBAYARANID = 0;
    public static final int FLD_IDBANK = 1;
    public static final int FLD_INSTANSI = 2;
    public static final int FLD_NOID = 3;
    public static final int FLD_NAMA = 4;
    public static final int FLD_TAGIHAN = 5;
    public static final int FLD_KETTAGIHAN = 6;
    public static final int FLD_TAGIHANLAIN = 7;
    public static final int FLD_BIAYAADM = 8;
    public static final int FLD_ALAMAT = 9;
    public static final int FLD_BULAN = 10;
    public static final int FLD_TAHUN = 11;
    public static final int FLD_POKOK = 12;
    public static final int FLD_DENDA = 13;
    public static final int FLD_KETERANGAN = 14;
    public static final int FLD_NPWPD = 15;
    public static final int FLD_TANGGALAWAL = 16;
    public static final int FLD_TANGGALAKHIR = 17;
    public static final int FLD_VALENTRY = 18;
    public static final int FLD_TGLTRANSAKSI = 19;
    public static final int FLD_STATUSBAYAR = 20;
    public static final int FLD_KDCAB = 21;
    public static final int FLD_KDUSER = 22;
    public static final int FLD_STATUSREVERSAL = 23;

    public static String[] fieldNames = {
        "PEMBAYARAN_ID",
        "ID_BANK",
        "INSTANSI",
        "NO_ID",
        "NAMA",
        "TAGIHAN",
        "KET_TAGIHAN",
        "TAGIHAN_LAIN",
        "BIAYA_ADM",
        "ALAMAT",
        "BULAN",
        "TAHUN",
        "POKOK",
        "DENDA",
        "KETERANGAN",
        "NPWPD",
        "TANGGAL_AWAL",
        "TANGGAL_AKHIR",
        "VAL_ENTRI_1_TAGIHAN_LAIN",
        "TGL_TX",
        "STS_BAYAR",
        "KD_CAB",
        "KD_USER",
        "STS_REVERSAL"
    };

    public static int[] fieldTypes = {
        TYPE_LONG + TYPE_PK + TYPE_ID,
        TYPE_STRING,
        TYPE_STRING,
        TYPE_STRING,
        TYPE_STRING,
        TYPE_FLOAT,
        TYPE_STRING,
        TYPE_FLOAT,
        TYPE_FLOAT,
        TYPE_STRING,
        TYPE_STRING,
        TYPE_STRING,
        TYPE_FLOAT,
        TYPE_FLOAT,
        TYPE_STRING,
        TYPE_STRING,
        TYPE_DATE,
        TYPE_DATE,
        TYPE_STRING,
        TYPE_DATE,
        TYPE_INT,
        TYPE_STRING,
        TYPE_STRING,
        TYPE_INT
    };

    public PstPaymentJalanforOpenJalan() {
    }

    public PstPaymentJalanforOpenJalan(int i) throws DBException {
        super(new PstPaymentJalanforOpenJalan());
    }

    public PstPaymentJalanforOpenJalan(String sOid) throws DBException {
        super(new PstPaymentJalanforOpenJalan(0));
        if (!locate(sOid)) {
            throw new DBException(this, DBException.RECORD_NOT_FOUND);
        } else {
            return;
        }
    }

    public PstPaymentJalanforOpenJalan(long lOid) throws DBException {
        super(new PstPaymentJalanforOpenJalan(0));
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
        return TBL_PAYMENTPHRFOROPENPHR;
    }

    public String[] getFieldNames() {
        return fieldNames;
    }

    public int[] getFieldTypes() {
        return fieldTypes;
    }

    public String getPersistentName() {
        return new PstPaymentJalanforOpenJalan().getClass().getName();
    }

    public static PaymentJalanforOpenJalan fetchExc(long oid) throws DBException {
        try {
            PaymentJalanforOpenJalan entPaymentJalanforOpenJalan = new PaymentJalanforOpenJalan();
            PstPaymentJalanforOpenJalan pstPaymentJalanforOpenJalan = new PstPaymentJalanforOpenJalan(oid);
            entPaymentJalanforOpenJalan.setOID(oid);
            entPaymentJalanforOpenJalan.setIdBank(pstPaymentJalanforOpenJalan.getString(FLD_IDBANK));
            entPaymentJalanforOpenJalan.setInstansi(pstPaymentJalanforOpenJalan.getString(FLD_INSTANSI));
            entPaymentJalanforOpenJalan.setNoId(pstPaymentJalanforOpenJalan.getString(FLD_NOID));
            entPaymentJalanforOpenJalan.setNama(pstPaymentJalanforOpenJalan.getString(FLD_NAMA));
            entPaymentJalanforOpenJalan.setTagihan(pstPaymentJalanforOpenJalan.getdouble(FLD_TAGIHAN));
            entPaymentJalanforOpenJalan.setKetTagihan(pstPaymentJalanforOpenJalan.getString(FLD_KETTAGIHAN));
            entPaymentJalanforOpenJalan.setTagihanLain(pstPaymentJalanforOpenJalan.getdouble(FLD_TAGIHANLAIN));
            entPaymentJalanforOpenJalan.setBiayaAdm(pstPaymentJalanforOpenJalan.getdouble(FLD_BIAYAADM));
            entPaymentJalanforOpenJalan.setAlamat(pstPaymentJalanforOpenJalan.getString(FLD_ALAMAT));
            entPaymentJalanforOpenJalan.setBulan(pstPaymentJalanforOpenJalan.getString(FLD_BULAN));
            entPaymentJalanforOpenJalan.setTahun(pstPaymentJalanforOpenJalan.getString(FLD_TAHUN));
            entPaymentJalanforOpenJalan.setPokok(pstPaymentJalanforOpenJalan.getdouble(FLD_POKOK));
            entPaymentJalanforOpenJalan.setDenda(pstPaymentJalanforOpenJalan.getdouble(FLD_DENDA));
            entPaymentJalanforOpenJalan.setKeterangan(pstPaymentJalanforOpenJalan.getString(FLD_KETERANGAN));
            entPaymentJalanforOpenJalan.setNpwpd(pstPaymentJalanforOpenJalan.getString(FLD_NPWPD));
            entPaymentJalanforOpenJalan.setTanggalAwal(pstPaymentJalanforOpenJalan.getDate(FLD_TANGGALAWAL));
            entPaymentJalanforOpenJalan.setTanggalAkhir(pstPaymentJalanforOpenJalan.getDate(FLD_TANGGALAKHIR));
            entPaymentJalanforOpenJalan.setValEntry(pstPaymentJalanforOpenJalan.getdouble(FLD_VALENTRY));
            entPaymentJalanforOpenJalan.setTglTransaksi(pstPaymentJalanforOpenJalan.getDate(FLD_TGLTRANSAKSI));
            entPaymentJalanforOpenJalan.setStatusBayar(pstPaymentJalanforOpenJalan.getInt(FLD_STATUSBAYAR));
            entPaymentJalanforOpenJalan.setKdCab(pstPaymentJalanforOpenJalan.getString(FLD_KDCAB));
            entPaymentJalanforOpenJalan.setKdUser(pstPaymentJalanforOpenJalan.getString(FLD_KDUSER));
            entPaymentJalanforOpenJalan.setStatusReversal(pstPaymentJalanforOpenJalan.getInt(FLD_STATUSREVERSAL));
            return entPaymentJalanforOpenJalan;
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstPaymentJalanforOpenJalan(0), DBException.UNKNOWN);
        }
    }

    public long fetchExc(Entity entity) throws Exception {
        PaymentJalanforOpenJalan entPaymentJalanforOpenJalan = fetchExc(entity.getOID());
        entity = (Entity) entPaymentJalanforOpenJalan;
        return entPaymentJalanforOpenJalan.getOID();
    }

    public static synchronized long updateExc(PaymentJalanforOpenJalan entPaymentJalanforOpenJalan) throws DBException {
        try {
            if (entPaymentJalanforOpenJalan.getOID() != 0) {
                PstPaymentJalanforOpenJalan pstPaymentJalanforOpenJalan = new PstPaymentJalanforOpenJalan(entPaymentJalanforOpenJalan.getOID());
                pstPaymentJalanforOpenJalan.setString(FLD_IDBANK, entPaymentJalanforOpenJalan.getIdBank());
                pstPaymentJalanforOpenJalan.setString(FLD_INSTANSI, entPaymentJalanforOpenJalan.getInstansi());
                pstPaymentJalanforOpenJalan.setString(FLD_NOID, entPaymentJalanforOpenJalan.getNoId());
                pstPaymentJalanforOpenJalan.setString(FLD_NAMA, entPaymentJalanforOpenJalan.getNama());
                pstPaymentJalanforOpenJalan.setDouble(FLD_TAGIHAN, entPaymentJalanforOpenJalan.getTagihan());
                pstPaymentJalanforOpenJalan.setString(FLD_KETTAGIHAN, entPaymentJalanforOpenJalan.getKetTagihan());
                pstPaymentJalanforOpenJalan.setDouble(FLD_TAGIHANLAIN, entPaymentJalanforOpenJalan.getTagihanLain());
                pstPaymentJalanforOpenJalan.setDouble(FLD_BIAYAADM, entPaymentJalanforOpenJalan.getBiayaAdm());
                pstPaymentJalanforOpenJalan.setString(FLD_ALAMAT, entPaymentJalanforOpenJalan.getAlamat());
                pstPaymentJalanforOpenJalan.setString(FLD_BULAN, entPaymentJalanforOpenJalan.getBulan());
                pstPaymentJalanforOpenJalan.setString(FLD_TAHUN, entPaymentJalanforOpenJalan.getTahun());
                pstPaymentJalanforOpenJalan.setDouble(FLD_POKOK, entPaymentJalanforOpenJalan.getPokok());
                pstPaymentJalanforOpenJalan.setDouble(FLD_DENDA, entPaymentJalanforOpenJalan.getDenda());
                pstPaymentJalanforOpenJalan.setString(FLD_KETERANGAN, entPaymentJalanforOpenJalan.getKeterangan());
                pstPaymentJalanforOpenJalan.setString(FLD_NPWPD, entPaymentJalanforOpenJalan.getNpwpd());
                pstPaymentJalanforOpenJalan.setDate(FLD_TANGGALAWAL, entPaymentJalanforOpenJalan.getTanggalAwal());
                pstPaymentJalanforOpenJalan.setDate(FLD_TANGGALAKHIR, entPaymentJalanforOpenJalan.getTanggalAkhir());
                pstPaymentJalanforOpenJalan.setDouble(FLD_VALENTRY, entPaymentJalanforOpenJalan.getValEntry());
                pstPaymentJalanforOpenJalan.setDate(FLD_TGLTRANSAKSI, entPaymentJalanforOpenJalan.getTglTransaksi());
                pstPaymentJalanforOpenJalan.setInt(FLD_STATUSBAYAR, entPaymentJalanforOpenJalan.getStatusBayar());
                pstPaymentJalanforOpenJalan.setString(FLD_KDCAB, entPaymentJalanforOpenJalan.getKdCab());
                pstPaymentJalanforOpenJalan.setString(FLD_KDUSER, entPaymentJalanforOpenJalan.getKdUser());
                pstPaymentJalanforOpenJalan.setInt(FLD_STATUSREVERSAL, entPaymentJalanforOpenJalan.getStatusReversal());
                pstPaymentJalanforOpenJalan.update();
                return entPaymentJalanforOpenJalan.getOID();
            }
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstPaymentJalanforOpenJalan(0), DBException.UNKNOWN);
        }
        return 0;
    }

    public long updateExc(Entity entity) throws Exception {
        return updateExc((PaymentJalanforOpenJalan) entity);
    }

    public static synchronized long deleteExc(long oid) throws DBException {
        try {
            PstPaymentJalanforOpenJalan pstPaymentJalanforOpenJalan = new PstPaymentJalanforOpenJalan(oid);
            pstPaymentJalanforOpenJalan.delete();
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstPaymentJalanforOpenJalan(0), DBException.UNKNOWN);
        }
        return oid;
    }

    public long deleteExc(Entity entity) throws Exception {
        if (entity == null) {
            throw new DBException(this, DBException.RECORD_NOT_FOUND);
        }
        return deleteExc(entity.getOID());
    }

    public static synchronized long insertExc(PaymentJalanforOpenJalan entPaymentJalanforOpenJalan) throws DBException {
        try {
            PstPaymentJalanforOpenJalan pstPaymentJalanforOpenJalan = new PstPaymentJalanforOpenJalan(0);
            pstPaymentJalanforOpenJalan.setString(FLD_IDBANK, entPaymentJalanforOpenJalan.getIdBank());
            pstPaymentJalanforOpenJalan.setString(FLD_INSTANSI, entPaymentJalanforOpenJalan.getInstansi());
            pstPaymentJalanforOpenJalan.setString(FLD_NOID, entPaymentJalanforOpenJalan.getNoId());
            pstPaymentJalanforOpenJalan.setString(FLD_NAMA, entPaymentJalanforOpenJalan.getNama());
            pstPaymentJalanforOpenJalan.setDouble(FLD_TAGIHAN, entPaymentJalanforOpenJalan.getTagihan());
            pstPaymentJalanforOpenJalan.setString(FLD_KETTAGIHAN, entPaymentJalanforOpenJalan.getKetTagihan());
            pstPaymentJalanforOpenJalan.setDouble(FLD_TAGIHANLAIN, entPaymentJalanforOpenJalan.getTagihanLain());
            pstPaymentJalanforOpenJalan.setDouble(FLD_BIAYAADM, entPaymentJalanforOpenJalan.getBiayaAdm());
            pstPaymentJalanforOpenJalan.setString(FLD_ALAMAT, entPaymentJalanforOpenJalan.getAlamat());
            pstPaymentJalanforOpenJalan.setString(FLD_BULAN, entPaymentJalanforOpenJalan.getBulan());
            pstPaymentJalanforOpenJalan.setString(FLD_TAHUN, entPaymentJalanforOpenJalan.getTahun());
            pstPaymentJalanforOpenJalan.setDouble(FLD_POKOK, entPaymentJalanforOpenJalan.getPokok());
            pstPaymentJalanforOpenJalan.setDouble(FLD_DENDA, entPaymentJalanforOpenJalan.getDenda());
            pstPaymentJalanforOpenJalan.setString(FLD_KETERANGAN, entPaymentJalanforOpenJalan.getKeterangan());
            pstPaymentJalanforOpenJalan.setString(FLD_NPWPD, entPaymentJalanforOpenJalan.getNpwpd());
            pstPaymentJalanforOpenJalan.setDate(FLD_TANGGALAWAL, entPaymentJalanforOpenJalan.getTanggalAwal());
            pstPaymentJalanforOpenJalan.setDate(FLD_TANGGALAKHIR, entPaymentJalanforOpenJalan.getTanggalAkhir());
            pstPaymentJalanforOpenJalan.setDouble(FLD_VALENTRY, entPaymentJalanforOpenJalan.getValEntry());
            pstPaymentJalanforOpenJalan.setDate(FLD_TGLTRANSAKSI, entPaymentJalanforOpenJalan.getTglTransaksi());
            pstPaymentJalanforOpenJalan.setInt(FLD_STATUSBAYAR, entPaymentJalanforOpenJalan.getStatusBayar());
            pstPaymentJalanforOpenJalan.setString(FLD_KDCAB, entPaymentJalanforOpenJalan.getKdCab());
            pstPaymentJalanforOpenJalan.setString(FLD_KDUSER, entPaymentJalanforOpenJalan.getKdUser());
            pstPaymentJalanforOpenJalan.setInt(FLD_STATUSREVERSAL, entPaymentJalanforOpenJalan.getStatusReversal());
            pstPaymentJalanforOpenJalan.insert();
            entPaymentJalanforOpenJalan.setOID(pstPaymentJalanforOpenJalan.getlong(FLD_PEMBAYARANID));
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstPaymentJalanforOpenJalan(0), DBException.UNKNOWN);
        }
        return entPaymentJalanforOpenJalan.getOID();
    }

    public long insertExc(Entity entity) throws Exception {
        return insertExc((PaymentJalanforOpenJalan) entity);
    }

    public static void resultToObject(ResultSet rs, PaymentJalanforOpenJalan entPaymentJalanforOpenJalan) {
        try {
            entPaymentJalanforOpenJalan.setOID(rs.getLong(PstPaymentJalanforOpenJalan.fieldNames[PstPaymentJalanforOpenJalan.FLD_PEMBAYARANID]));
            entPaymentJalanforOpenJalan.setIdBank(rs.getString(PstPaymentJalanforOpenJalan.fieldNames[PstPaymentJalanforOpenJalan.FLD_IDBANK]));
            entPaymentJalanforOpenJalan.setInstansi(rs.getString(PstPaymentJalanforOpenJalan.fieldNames[PstPaymentJalanforOpenJalan.FLD_INSTANSI]));
            entPaymentJalanforOpenJalan.setNoId(rs.getString(PstPaymentJalanforOpenJalan.fieldNames[PstPaymentJalanforOpenJalan.FLD_NOID]));
            entPaymentJalanforOpenJalan.setNama(rs.getString(PstPaymentJalanforOpenJalan.fieldNames[PstPaymentJalanforOpenJalan.FLD_NAMA]));
            entPaymentJalanforOpenJalan.setTagihan(rs.getDouble(PstPaymentJalanforOpenJalan.fieldNames[PstPaymentJalanforOpenJalan.FLD_TAGIHAN]));
            entPaymentJalanforOpenJalan.setKetTagihan(rs.getString(PstPaymentJalanforOpenJalan.fieldNames[PstPaymentJalanforOpenJalan.FLD_KETTAGIHAN]));
            entPaymentJalanforOpenJalan.setTagihanLain(rs.getDouble(PstPaymentJalanforOpenJalan.fieldNames[PstPaymentJalanforOpenJalan.FLD_TAGIHANLAIN]));
            entPaymentJalanforOpenJalan.setBiayaAdm(rs.getDouble(PstPaymentJalanforOpenJalan.fieldNames[PstPaymentJalanforOpenJalan.FLD_BIAYAADM]));
            entPaymentJalanforOpenJalan.setAlamat(rs.getString(PstPaymentJalanforOpenJalan.fieldNames[PstPaymentJalanforOpenJalan.FLD_ALAMAT]));
            entPaymentJalanforOpenJalan.setBulan(rs.getString(PstPaymentJalanforOpenJalan.fieldNames[PstPaymentJalanforOpenJalan.FLD_BULAN]));
            entPaymentJalanforOpenJalan.setTahun(rs.getString(PstPaymentJalanforOpenJalan.fieldNames[PstPaymentJalanforOpenJalan.FLD_TAHUN]));
            entPaymentJalanforOpenJalan.setPokok(rs.getDouble(PstPaymentJalanforOpenJalan.fieldNames[PstPaymentJalanforOpenJalan.FLD_POKOK]));
            entPaymentJalanforOpenJalan.setDenda(rs.getDouble(PstPaymentJalanforOpenJalan.fieldNames[PstPaymentJalanforOpenJalan.FLD_DENDA]));
            //entPaymentJalanforOpenJalan.setKeterangan(rs.getString(PstPaymentJalanforOpenJalan.fieldNames[PstPaymentJalanforOpenJalan.FLD_KETERANGAN]));
            entPaymentJalanforOpenJalan.setNpwpd(rs.getString(PstPaymentJalanforOpenJalan.fieldNames[PstPaymentJalanforOpenJalan.FLD_NPWPD]));
            entPaymentJalanforOpenJalan.setTanggalAwal(rs.getDate(PstPaymentJalanforOpenJalan.fieldNames[PstPaymentJalanforOpenJalan.FLD_TANGGALAWAL]));
            //entPaymentJalanforOpenJalan.setTanggalAkhir(rs.getDate(PstPaymentJalanforOpenJalan.fieldNames[PstPaymentJalanforOpenJalan.FLD_TANGGALAKHIR]));
            entPaymentJalanforOpenJalan.setValEntry(rs.getDouble(PstPaymentJalanforOpenJalan.fieldNames[PstPaymentJalanforOpenJalan.FLD_VALENTRY]));
            entPaymentJalanforOpenJalan.setTglTransaksi(rs.getDate(PstPaymentJalanforOpenJalan.fieldNames[PstPaymentJalanforOpenJalan.FLD_TGLTRANSAKSI]));
            entPaymentJalanforOpenJalan.setStatusBayar(rs.getInt(PstPaymentJalanforOpenJalan.fieldNames[PstPaymentJalanforOpenJalan.FLD_STATUSBAYAR]));
            entPaymentJalanforOpenJalan.setKdCab(rs.getString(PstPaymentJalanforOpenJalan.fieldNames[PstPaymentJalanforOpenJalan.FLD_KDCAB]));
            entPaymentJalanforOpenJalan.setKdUser(rs.getString(PstPaymentJalanforOpenJalan.fieldNames[PstPaymentJalanforOpenJalan.FLD_KDUSER]));
            entPaymentJalanforOpenJalan.setStatusReversal(rs.getInt(PstPaymentJalanforOpenJalan.fieldNames[PstPaymentJalanforOpenJalan.FLD_STATUSREVERSAL]));
            entPaymentJalanforOpenJalan.setBadanId(rs.getInt(PstESPTPD.fieldNames[PstESPTPD.FLD_ID_NAMA_BADAN]));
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
            String sql = "SELECT * FROM " + TBL_PAYMENTPHRFOROPENPHR;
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
                PaymentJalanforOpenJalan entPaymentJalanforOpenJalan = new PaymentJalanforOpenJalan();
                resultToObject(rs, entPaymentJalanforOpenJalan);
                lists.add(entPaymentJalanforOpenJalan);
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
    
    public static Vector listJoinNamaBadan(int limitStart, int recordToGet, String whereClause, String order) {
        Vector lists = new Vector();
        DBResultSet dbrs = null;
        try {
            String sql = "SELECT*FROM `integrasi_pembayaran_phr_bank` " +
                        "INNER JOIN `view_e_sptpd` " +
                        "ON `NO_ID` = `KODE_ID_ESPTPD`";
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
                PaymentJalanforOpenJalan entPaymentJalanforOpenJalan = new PaymentJalanforOpenJalan();
                resultToObject(rs, entPaymentJalanforOpenJalan);
                lists.add(entPaymentJalanforOpenJalan);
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

    public static boolean checkOID(long entPaymentJalanforOpenJalanId) {
        DBResultSet dbrs = null;
        boolean result = false;
        try {
            String sql = "SELECT * FROM " + TBL_PAYMENTPHRFOROPENPHR + " WHERE "
                    + PstPaymentJalanforOpenJalan.fieldNames[PstPaymentJalanforOpenJalan.FLD_PEMBAYARANID] + " = " + entPaymentJalanforOpenJalanId;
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
            String sql = "SELECT COUNT(" + PstPaymentJalanforOpenJalan.fieldNames[PstPaymentJalanforOpenJalan.FLD_PEMBAYARANID] + ") FROM " + TBL_PAYMENTPHRFOROPENPHR;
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
                    PaymentJalanforOpenJalan entPaymentJalanforOpenJalan = (PaymentJalanforOpenJalan) list.get(ls);
                    if (oid == entPaymentJalanforOpenJalan.getOID()) {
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
    
    
    public static Vector list2(int limitStart, int recordToGet, String whereClause, String order) {
        Vector lists = new Vector();
        DBResultSet dbrs = null;
        try {
            String sql = "SELECT * FROM " + TBL_PAYMENTPHRFOROPENPHR;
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
                PaymentPhr entPaymentPhr = new PaymentPhr();
                entPaymentPhr.setNpwpd(rs.getString("NPWPD"));
                entPaymentPhr.setMasaPajak(rs.getString("BULAN"));
                entPaymentPhr.setTahunPajak(rs.getString("TAHUN"));
                entPaymentPhr.setJumlahBayar(rs.getDouble("TAGIHAN"));
                entPaymentPhr.setNama(rs.getString("NAMA"));
                entPaymentPhr.setBiayaAdministrasi(rs.getDouble("BIAYA_ADM"));
                entPaymentPhr.setTanggal(rs.getDate("TGL_TX"));
                entPaymentPhr.setIdPayment(rs.getString("ID_BANK"));
                entPaymentPhr.setStatus(rs.getString("STS_REVERSAL"));
                entPaymentPhr.setPokok(rs.getDouble("POKOK"));
                entPaymentPhr.setDenda(rs.getDouble("DENDA"));
                lists.add(entPaymentPhr);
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
    
    
    public static Vector listSum(int limitStart, int recordToGet, String whereClause, String order, String groupBy) {
        Vector lists = new Vector();
        DBResultSet dbrs = null;
        try {
            String sql = "SELECT SUM("+fieldNames[FLD_POKOK]+") "+fieldNames[FLD_POKOK]+", "
                    + "SUM("+fieldNames[FLD_DENDA]+") "+fieldNames[FLD_DENDA]+", "
                    + "SUM("+fieldNames[FLD_TAGIHAN]+") "+fieldNames[FLD_TAGIHAN]+", "
                    + fieldNames[FLD_TGLTRANSAKSI]+" FROM " + TBL_PAYMENTPHRFOROPENPHR;
            if (whereClause != null && whereClause.length() > 0) {
                sql = sql + " WHERE " + whereClause;
            }
            
            if(groupBy != null && groupBy.length() > 0){
                sql = sql + " GROUP BY "+ groupBy;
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
                PaymentJalan entPaymentPhr = new PaymentJalan();
                entPaymentPhr.setJumlahBayar(rs.getDouble(PstPaymentJalanforOpenJalan.fieldNames[PstPaymentJalanforOpenJalan.FLD_TAGIHAN]));
                entPaymentPhr.setTanggal(rs.getDate(PstPaymentJalanforOpenJalan.fieldNames[PstPaymentJalanforOpenJalan.FLD_TGLTRANSAKSI]));
                entPaymentPhr.setPokok(rs.getDouble(PstPaymentJalanforOpenJalan.fieldNames[PstPaymentJalanforOpenJalan.FLD_POKOK]));
                entPaymentPhr.setDenda(rs.getDouble(PstPaymentJalanforOpenJalan.fieldNames[PstPaymentJalanforOpenJalan.FLD_DENDA]));
                lists.add(entPaymentPhr);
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
    
    public static Vector listSum(int limitStart, int recordToGet, String whereClause, String order) {
        Vector lists = new Vector();
        DBResultSet dbrs = null;
        try {
            //String sql = "SELECT * FROM " + TBL_PAYMENTPHR;
            String sql = " SELECT SUBSTR(NPWPD, 1, 1) NPWPD, SUM(POKOK) POKOK, SUM(DENDA) DENDA, SUM(TAGIHAN) JUMLAH FROM "+TBL_PAYMENTPHRFOROPENPHR;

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
                PaymentJalan entPaymentPhr = new PaymentJalan();
                entPaymentPhr.setNpwpd(rs.getString("NPWPD"));
                entPaymentPhr.setPokok(rs.getDouble("POKOK"));
                entPaymentPhr.setDenda(rs.getDouble("DENDA"));
                entPaymentPhr.setJumlahBayar(rs.getDouble("JUMLAH"));
                lists.add(entPaymentPhr);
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
    
}
