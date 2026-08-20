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

public class PstPaymentParkirforOpenParkir extends DBHandler implements I_DBInterface, I_DBType, I_PersintentExc, I_Language {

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

    public PstPaymentParkirforOpenParkir() {
    }

    public PstPaymentParkirforOpenParkir(int i) throws DBException {
        super(new PstPaymentParkirforOpenParkir());
    }

    public PstPaymentParkirforOpenParkir(String sOid) throws DBException {
        super(new PstPaymentParkirforOpenParkir(0));
        if (!locate(sOid)) {
            throw new DBException(this, DBException.RECORD_NOT_FOUND);
        } else {
            return;
        }
    }

    public PstPaymentParkirforOpenParkir(long lOid) throws DBException {
        super(new PstPaymentParkirforOpenParkir(0));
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
        return new PstPaymentParkirforOpenParkir().getClass().getName();
    }

    public static PaymentParkirforOpenParkir fetchExc(long oid) throws DBException {
        try {
            PaymentParkirforOpenParkir entPaymentParkirforOpenParkir = new PaymentParkirforOpenParkir();
            PstPaymentParkirforOpenParkir pstPaymentParkirforOpenParkir = new PstPaymentParkirforOpenParkir(oid);
            entPaymentParkirforOpenParkir.setOID(oid);
            entPaymentParkirforOpenParkir.setIdBank(pstPaymentParkirforOpenParkir.getString(FLD_IDBANK));
            entPaymentParkirforOpenParkir.setInstansi(pstPaymentParkirforOpenParkir.getString(FLD_INSTANSI));
            entPaymentParkirforOpenParkir.setNoId(pstPaymentParkirforOpenParkir.getString(FLD_NOID));
            entPaymentParkirforOpenParkir.setNama(pstPaymentParkirforOpenParkir.getString(FLD_NAMA));
            entPaymentParkirforOpenParkir.setTagihan(pstPaymentParkirforOpenParkir.getdouble(FLD_TAGIHAN));
            entPaymentParkirforOpenParkir.setKetTagihan(pstPaymentParkirforOpenParkir.getString(FLD_KETTAGIHAN));
            entPaymentParkirforOpenParkir.setTagihanLain(pstPaymentParkirforOpenParkir.getdouble(FLD_TAGIHANLAIN));
            entPaymentParkirforOpenParkir.setBiayaAdm(pstPaymentParkirforOpenParkir.getdouble(FLD_BIAYAADM));
            entPaymentParkirforOpenParkir.setAlamat(pstPaymentParkirforOpenParkir.getString(FLD_ALAMAT));
            entPaymentParkirforOpenParkir.setBulan(pstPaymentParkirforOpenParkir.getString(FLD_BULAN));
            entPaymentParkirforOpenParkir.setTahun(pstPaymentParkirforOpenParkir.getString(FLD_TAHUN));
            entPaymentParkirforOpenParkir.setPokok(pstPaymentParkirforOpenParkir.getdouble(FLD_POKOK));
            entPaymentParkirforOpenParkir.setDenda(pstPaymentParkirforOpenParkir.getdouble(FLD_DENDA));
            entPaymentParkirforOpenParkir.setKeterangan(pstPaymentParkirforOpenParkir.getString(FLD_KETERANGAN));
            entPaymentParkirforOpenParkir.setNpwpd(pstPaymentParkirforOpenParkir.getString(FLD_NPWPD));
            entPaymentParkirforOpenParkir.setTanggalAwal(pstPaymentParkirforOpenParkir.getDate(FLD_TANGGALAWAL));
            entPaymentParkirforOpenParkir.setTanggalAkhir(pstPaymentParkirforOpenParkir.getDate(FLD_TANGGALAKHIR));
            entPaymentParkirforOpenParkir.setValEntry(pstPaymentParkirforOpenParkir.getdouble(FLD_VALENTRY));
            entPaymentParkirforOpenParkir.setTglTransaksi(pstPaymentParkirforOpenParkir.getDate(FLD_TGLTRANSAKSI));
            entPaymentParkirforOpenParkir.setStatusBayar(pstPaymentParkirforOpenParkir.getInt(FLD_STATUSBAYAR));
            entPaymentParkirforOpenParkir.setKdCab(pstPaymentParkirforOpenParkir.getString(FLD_KDCAB));
            entPaymentParkirforOpenParkir.setKdUser(pstPaymentParkirforOpenParkir.getString(FLD_KDUSER));
            entPaymentParkirforOpenParkir.setStatusReversal(pstPaymentParkirforOpenParkir.getInt(FLD_STATUSREVERSAL));
            return entPaymentParkirforOpenParkir;
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstPaymentParkirforOpenParkir(0), DBException.UNKNOWN);
        }
    }

    public long fetchExc(Entity entity) throws Exception {
        PaymentParkirforOpenParkir entPaymentParkirforOpenParkir = fetchExc(entity.getOID());
        entity = (Entity) entPaymentParkirforOpenParkir;
        return entPaymentParkirforOpenParkir.getOID();
    }

    public static synchronized long updateExc(PaymentParkirforOpenParkir entPaymentParkirforOpenParkir) throws DBException {
        try {
            if (entPaymentParkirforOpenParkir.getOID() != 0) {
                PstPaymentParkirforOpenParkir pstPaymentParkirforOpenParkir = new PstPaymentParkirforOpenParkir(entPaymentParkirforOpenParkir.getOID());
                pstPaymentParkirforOpenParkir.setString(FLD_IDBANK, entPaymentParkirforOpenParkir.getIdBank());
                pstPaymentParkirforOpenParkir.setString(FLD_INSTANSI, entPaymentParkirforOpenParkir.getInstansi());
                pstPaymentParkirforOpenParkir.setString(FLD_NOID, entPaymentParkirforOpenParkir.getNoId());
                pstPaymentParkirforOpenParkir.setString(FLD_NAMA, entPaymentParkirforOpenParkir.getNama());
                pstPaymentParkirforOpenParkir.setDouble(FLD_TAGIHAN, entPaymentParkirforOpenParkir.getTagihan());
                pstPaymentParkirforOpenParkir.setString(FLD_KETTAGIHAN, entPaymentParkirforOpenParkir.getKetTagihan());
                pstPaymentParkirforOpenParkir.setDouble(FLD_TAGIHANLAIN, entPaymentParkirforOpenParkir.getTagihanLain());
                pstPaymentParkirforOpenParkir.setDouble(FLD_BIAYAADM, entPaymentParkirforOpenParkir.getBiayaAdm());
                pstPaymentParkirforOpenParkir.setString(FLD_ALAMAT, entPaymentParkirforOpenParkir.getAlamat());
                pstPaymentParkirforOpenParkir.setString(FLD_BULAN, entPaymentParkirforOpenParkir.getBulan());
                pstPaymentParkirforOpenParkir.setString(FLD_TAHUN, entPaymentParkirforOpenParkir.getTahun());
                pstPaymentParkirforOpenParkir.setDouble(FLD_POKOK, entPaymentParkirforOpenParkir.getPokok());
                pstPaymentParkirforOpenParkir.setDouble(FLD_DENDA, entPaymentParkirforOpenParkir.getDenda());
                pstPaymentParkirforOpenParkir.setString(FLD_KETERANGAN, entPaymentParkirforOpenParkir.getKeterangan());
                pstPaymentParkirforOpenParkir.setString(FLD_NPWPD, entPaymentParkirforOpenParkir.getNpwpd());
                pstPaymentParkirforOpenParkir.setDate(FLD_TANGGALAWAL, entPaymentParkirforOpenParkir.getTanggalAwal());
                pstPaymentParkirforOpenParkir.setDate(FLD_TANGGALAKHIR, entPaymentParkirforOpenParkir.getTanggalAkhir());
                pstPaymentParkirforOpenParkir.setDouble(FLD_VALENTRY, entPaymentParkirforOpenParkir.getValEntry());
                pstPaymentParkirforOpenParkir.setDate(FLD_TGLTRANSAKSI, entPaymentParkirforOpenParkir.getTglTransaksi());
                pstPaymentParkirforOpenParkir.setInt(FLD_STATUSBAYAR, entPaymentParkirforOpenParkir.getStatusBayar());
                pstPaymentParkirforOpenParkir.setString(FLD_KDCAB, entPaymentParkirforOpenParkir.getKdCab());
                pstPaymentParkirforOpenParkir.setString(FLD_KDUSER, entPaymentParkirforOpenParkir.getKdUser());
                pstPaymentParkirforOpenParkir.setInt(FLD_STATUSREVERSAL, entPaymentParkirforOpenParkir.getStatusReversal());
                pstPaymentParkirforOpenParkir.update();
                return entPaymentParkirforOpenParkir.getOID();
            }
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstPaymentParkirforOpenParkir(0), DBException.UNKNOWN);
        }
        return 0;
    }

    public long updateExc(Entity entity) throws Exception {
        return updateExc((PaymentParkirforOpenParkir) entity);
    }

    public static synchronized long deleteExc(long oid) throws DBException {
        try {
            PstPaymentParkirforOpenParkir pstPaymentParkirforOpenParkir = new PstPaymentParkirforOpenParkir(oid);
            pstPaymentParkirforOpenParkir.delete();
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstPaymentParkirforOpenParkir(0), DBException.UNKNOWN);
        }
        return oid;
    }

    public long deleteExc(Entity entity) throws Exception {
        if (entity == null) {
            throw new DBException(this, DBException.RECORD_NOT_FOUND);
        }
        return deleteExc(entity.getOID());
    }

    public static synchronized long insertExc(PaymentParkirforOpenParkir entPaymentParkirforOpenParkir) throws DBException {
        try {
            PstPaymentParkirforOpenParkir pstPaymentParkirforOpenParkir = new PstPaymentParkirforOpenParkir(0);
            pstPaymentParkirforOpenParkir.setString(FLD_IDBANK, entPaymentParkirforOpenParkir.getIdBank());
            pstPaymentParkirforOpenParkir.setString(FLD_INSTANSI, entPaymentParkirforOpenParkir.getInstansi());
            pstPaymentParkirforOpenParkir.setString(FLD_NOID, entPaymentParkirforOpenParkir.getNoId());
            pstPaymentParkirforOpenParkir.setString(FLD_NAMA, entPaymentParkirforOpenParkir.getNama());
            pstPaymentParkirforOpenParkir.setDouble(FLD_TAGIHAN, entPaymentParkirforOpenParkir.getTagihan());
            pstPaymentParkirforOpenParkir.setString(FLD_KETTAGIHAN, entPaymentParkirforOpenParkir.getKetTagihan());
            pstPaymentParkirforOpenParkir.setDouble(FLD_TAGIHANLAIN, entPaymentParkirforOpenParkir.getTagihanLain());
            pstPaymentParkirforOpenParkir.setDouble(FLD_BIAYAADM, entPaymentParkirforOpenParkir.getBiayaAdm());
            pstPaymentParkirforOpenParkir.setString(FLD_ALAMAT, entPaymentParkirforOpenParkir.getAlamat());
            pstPaymentParkirforOpenParkir.setString(FLD_BULAN, entPaymentParkirforOpenParkir.getBulan());
            pstPaymentParkirforOpenParkir.setString(FLD_TAHUN, entPaymentParkirforOpenParkir.getTahun());
            pstPaymentParkirforOpenParkir.setDouble(FLD_POKOK, entPaymentParkirforOpenParkir.getPokok());
            pstPaymentParkirforOpenParkir.setDouble(FLD_DENDA, entPaymentParkirforOpenParkir.getDenda());
            pstPaymentParkirforOpenParkir.setString(FLD_KETERANGAN, entPaymentParkirforOpenParkir.getKeterangan());
            pstPaymentParkirforOpenParkir.setString(FLD_NPWPD, entPaymentParkirforOpenParkir.getNpwpd());
            pstPaymentParkirforOpenParkir.setDate(FLD_TANGGALAWAL, entPaymentParkirforOpenParkir.getTanggalAwal());
            pstPaymentParkirforOpenParkir.setDate(FLD_TANGGALAKHIR, entPaymentParkirforOpenParkir.getTanggalAkhir());
            pstPaymentParkirforOpenParkir.setDouble(FLD_VALENTRY, entPaymentParkirforOpenParkir.getValEntry());
            pstPaymentParkirforOpenParkir.setDate(FLD_TGLTRANSAKSI, entPaymentParkirforOpenParkir.getTglTransaksi());
            pstPaymentParkirforOpenParkir.setInt(FLD_STATUSBAYAR, entPaymentParkirforOpenParkir.getStatusBayar());
            pstPaymentParkirforOpenParkir.setString(FLD_KDCAB, entPaymentParkirforOpenParkir.getKdCab());
            pstPaymentParkirforOpenParkir.setString(FLD_KDUSER, entPaymentParkirforOpenParkir.getKdUser());
            pstPaymentParkirforOpenParkir.setInt(FLD_STATUSREVERSAL, entPaymentParkirforOpenParkir.getStatusReversal());
            pstPaymentParkirforOpenParkir.insert();
            entPaymentParkirforOpenParkir.setOID(pstPaymentParkirforOpenParkir.getlong(FLD_PEMBAYARANID));
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstPaymentParkirforOpenParkir(0), DBException.UNKNOWN);
        }
        return entPaymentParkirforOpenParkir.getOID();
    }

    public long insertExc(Entity entity) throws Exception {
        return insertExc((PaymentParkirforOpenParkir) entity);
    }

    public static void resultToObject(ResultSet rs, PaymentParkirforOpenParkir entPaymentParkirforOpenParkir) {
        try {
            entPaymentParkirforOpenParkir.setOID(rs.getLong(PstPaymentParkirforOpenParkir.fieldNames[PstPaymentParkirforOpenParkir.FLD_PEMBAYARANID]));
            entPaymentParkirforOpenParkir.setIdBank(rs.getString(PstPaymentParkirforOpenParkir.fieldNames[PstPaymentParkirforOpenParkir.FLD_IDBANK]));
            entPaymentParkirforOpenParkir.setInstansi(rs.getString(PstPaymentParkirforOpenParkir.fieldNames[PstPaymentParkirforOpenParkir.FLD_INSTANSI]));
            entPaymentParkirforOpenParkir.setNoId(rs.getString(PstPaymentParkirforOpenParkir.fieldNames[PstPaymentParkirforOpenParkir.FLD_NOID]));
            entPaymentParkirforOpenParkir.setNama(rs.getString(PstPaymentParkirforOpenParkir.fieldNames[PstPaymentParkirforOpenParkir.FLD_NAMA]));
            entPaymentParkirforOpenParkir.setTagihan(rs.getDouble(PstPaymentParkirforOpenParkir.fieldNames[PstPaymentParkirforOpenParkir.FLD_TAGIHAN]));
            entPaymentParkirforOpenParkir.setKetTagihan(rs.getString(PstPaymentParkirforOpenParkir.fieldNames[PstPaymentParkirforOpenParkir.FLD_KETTAGIHAN]));
            entPaymentParkirforOpenParkir.setTagihanLain(rs.getDouble(PstPaymentParkirforOpenParkir.fieldNames[PstPaymentParkirforOpenParkir.FLD_TAGIHANLAIN]));
            entPaymentParkirforOpenParkir.setBiayaAdm(rs.getDouble(PstPaymentParkirforOpenParkir.fieldNames[PstPaymentParkirforOpenParkir.FLD_BIAYAADM]));
            entPaymentParkirforOpenParkir.setAlamat(rs.getString(PstPaymentParkirforOpenParkir.fieldNames[PstPaymentParkirforOpenParkir.FLD_ALAMAT]));
            entPaymentParkirforOpenParkir.setBulan(rs.getString(PstPaymentParkirforOpenParkir.fieldNames[PstPaymentParkirforOpenParkir.FLD_BULAN]));
            entPaymentParkirforOpenParkir.setTahun(rs.getString(PstPaymentParkirforOpenParkir.fieldNames[PstPaymentParkirforOpenParkir.FLD_TAHUN]));
            entPaymentParkirforOpenParkir.setPokok(rs.getDouble(PstPaymentParkirforOpenParkir.fieldNames[PstPaymentParkirforOpenParkir.FLD_POKOK]));
            entPaymentParkirforOpenParkir.setDenda(rs.getDouble(PstPaymentParkirforOpenParkir.fieldNames[PstPaymentParkirforOpenParkir.FLD_DENDA]));
            //entPaymentParkirforOpenParkir.setKeterangan(rs.getString(PstPaymentParkirforOpenParkir.fieldNames[PstPaymentParkirforOpenParkir.FLD_KETERANGAN]));
            entPaymentParkirforOpenParkir.setNpwpd(rs.getString(PstPaymentParkirforOpenParkir.fieldNames[PstPaymentParkirforOpenParkir.FLD_NPWPD]));
            entPaymentParkirforOpenParkir.setTanggalAwal(rs.getDate(PstPaymentParkirforOpenParkir.fieldNames[PstPaymentParkirforOpenParkir.FLD_TANGGALAWAL]));
            //entPaymentParkirforOpenParkir.setTanggalAkhir(rs.getDate(PstPaymentParkirforOpenParkir.fieldNames[PstPaymentParkirforOpenParkir.FLD_TANGGALAKHIR]));
            entPaymentParkirforOpenParkir.setValEntry(rs.getDouble(PstPaymentParkirforOpenParkir.fieldNames[PstPaymentParkirforOpenParkir.FLD_VALENTRY]));
            entPaymentParkirforOpenParkir.setTglTransaksi(rs.getDate(PstPaymentParkirforOpenParkir.fieldNames[PstPaymentParkirforOpenParkir.FLD_TGLTRANSAKSI]));
            entPaymentParkirforOpenParkir.setStatusBayar(rs.getInt(PstPaymentParkirforOpenParkir.fieldNames[PstPaymentParkirforOpenParkir.FLD_STATUSBAYAR]));
            entPaymentParkirforOpenParkir.setKdCab(rs.getString(PstPaymentParkirforOpenParkir.fieldNames[PstPaymentParkirforOpenParkir.FLD_KDCAB]));
            entPaymentParkirforOpenParkir.setKdUser(rs.getString(PstPaymentParkirforOpenParkir.fieldNames[PstPaymentParkirforOpenParkir.FLD_KDUSER]));
            entPaymentParkirforOpenParkir.setStatusReversal(rs.getInt(PstPaymentParkirforOpenParkir.fieldNames[PstPaymentParkirforOpenParkir.FLD_STATUSREVERSAL]));
            entPaymentParkirforOpenParkir.setBadanId(rs.getInt(PstESPTPD.fieldNames[PstESPTPD.FLD_ID_NAMA_BADAN]));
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
                PaymentParkirforOpenParkir entPaymentParkirforOpenParkir = new PaymentParkirforOpenParkir();
                resultToObject(rs, entPaymentParkirforOpenParkir);
                lists.add(entPaymentParkirforOpenParkir);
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
                PaymentParkirforOpenParkir entPaymentParkirforOpenParkir = new PaymentParkirforOpenParkir();
                resultToObject(rs, entPaymentParkirforOpenParkir);
                lists.add(entPaymentParkirforOpenParkir);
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

    public static boolean checkOID(long entPaymentParkirforOpenParkirId) {
        DBResultSet dbrs = null;
        boolean result = false;
        try {
            String sql = "SELECT * FROM " + TBL_PAYMENTPHRFOROPENPHR + " WHERE "
                    + PstPaymentParkirforOpenParkir.fieldNames[PstPaymentParkirforOpenParkir.FLD_PEMBAYARANID] + " = " + entPaymentParkirforOpenParkirId;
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
            String sql = "SELECT COUNT(" + PstPaymentParkirforOpenParkir.fieldNames[PstPaymentParkirforOpenParkir.FLD_PEMBAYARANID] + ") FROM " + TBL_PAYMENTPHRFOROPENPHR;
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
                    PaymentParkirforOpenParkir entPaymentParkirforOpenParkir = (PaymentParkirforOpenParkir) list.get(ls);
                    if (oid == entPaymentParkirforOpenParkir.getOID()) {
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
                PaymentParkir entPaymentPhr = new PaymentParkir();
                entPaymentPhr.setJumlahBayar(rs.getDouble(PstPaymentParkirforOpenParkir.fieldNames[PstPaymentParkirforOpenParkir.FLD_TAGIHAN]));
                entPaymentPhr.setTanggal(rs.getDate(PstPaymentParkirforOpenParkir.fieldNames[PstPaymentParkirforOpenParkir.FLD_TGLTRANSAKSI]));
                entPaymentPhr.setPokok(rs.getDouble(PstPaymentParkirforOpenParkir.fieldNames[PstPaymentParkirforOpenParkir.FLD_POKOK]));
                entPaymentPhr.setDenda(rs.getDouble(PstPaymentParkirforOpenParkir.fieldNames[PstPaymentParkirforOpenParkir.FLD_DENDA]));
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
                PaymentParkir entPaymentPhr = new PaymentParkir();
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
