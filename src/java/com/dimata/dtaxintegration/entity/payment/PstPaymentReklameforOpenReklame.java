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

public class PstPaymentReklameforOpenReklame extends DBHandler implements I_DBInterface, I_DBType, I_PersintentExc, I_Language {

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

    public PstPaymentReklameforOpenReklame() {
    }

    public PstPaymentReklameforOpenReklame(int i) throws DBException {
        super(new PstPaymentReklameforOpenReklame());
    }

    public PstPaymentReklameforOpenReklame(String sOid) throws DBException {
        super(new PstPaymentReklameforOpenReklame(0));
        if (!locate(sOid)) {
            throw new DBException(this, DBException.RECORD_NOT_FOUND);
        } else {
            return;
        }
    }

    public PstPaymentReklameforOpenReklame(long lOid) throws DBException {
        super(new PstPaymentReklameforOpenReklame(0));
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
        return new PstPaymentReklameforOpenReklame().getClass().getName();
    }

    public static PaymentReklameforOpenReklame fetchExc(long oid) throws DBException {
        try {
            PaymentReklameforOpenReklame entPaymentReklameforOpenReklame = new PaymentReklameforOpenReklame();
            PstPaymentReklameforOpenReklame pstPaymentReklameforOpenReklame = new PstPaymentReklameforOpenReklame(oid);
            entPaymentReklameforOpenReklame.setOID(oid);
            entPaymentReklameforOpenReklame.setIdBank(pstPaymentReklameforOpenReklame.getString(FLD_IDBANK));
            entPaymentReklameforOpenReklame.setInstansi(pstPaymentReklameforOpenReklame.getString(FLD_INSTANSI));
            entPaymentReklameforOpenReklame.setNoId(pstPaymentReklameforOpenReklame.getString(FLD_NOID));
            entPaymentReklameforOpenReklame.setNama(pstPaymentReklameforOpenReklame.getString(FLD_NAMA));
            entPaymentReklameforOpenReklame.setTagihan(pstPaymentReklameforOpenReklame.getdouble(FLD_TAGIHAN));
            entPaymentReklameforOpenReklame.setKetTagihan(pstPaymentReklameforOpenReklame.getString(FLD_KETTAGIHAN));
            entPaymentReklameforOpenReklame.setTagihanLain(pstPaymentReklameforOpenReklame.getdouble(FLD_TAGIHANLAIN));
            entPaymentReklameforOpenReklame.setBiayaAdm(pstPaymentReklameforOpenReklame.getdouble(FLD_BIAYAADM));
            entPaymentReklameforOpenReklame.setAlamat(pstPaymentReklameforOpenReklame.getString(FLD_ALAMAT));
            entPaymentReklameforOpenReklame.setBulan(pstPaymentReklameforOpenReklame.getString(FLD_BULAN));
            entPaymentReklameforOpenReklame.setTahun(pstPaymentReklameforOpenReklame.getString(FLD_TAHUN));
            entPaymentReklameforOpenReklame.setPokok(pstPaymentReklameforOpenReklame.getdouble(FLD_POKOK));
            entPaymentReklameforOpenReklame.setDenda(pstPaymentReklameforOpenReklame.getdouble(FLD_DENDA));
            entPaymentReklameforOpenReklame.setKeterangan(pstPaymentReklameforOpenReklame.getString(FLD_KETERANGAN));
            entPaymentReklameforOpenReklame.setNpwpd(pstPaymentReklameforOpenReklame.getString(FLD_NPWPD));
            entPaymentReklameforOpenReklame.setTanggalAwal(pstPaymentReklameforOpenReklame.getDate(FLD_TANGGALAWAL));
            entPaymentReklameforOpenReklame.setTanggalAkhir(pstPaymentReklameforOpenReklame.getDate(FLD_TANGGALAKHIR));
            entPaymentReklameforOpenReklame.setValEntry(pstPaymentReklameforOpenReklame.getdouble(FLD_VALENTRY));
            entPaymentReklameforOpenReklame.setTglTransaksi(pstPaymentReklameforOpenReklame.getDate(FLD_TGLTRANSAKSI));
            entPaymentReklameforOpenReklame.setStatusBayar(pstPaymentReklameforOpenReklame.getInt(FLD_STATUSBAYAR));
            entPaymentReklameforOpenReklame.setKdCab(pstPaymentReklameforOpenReklame.getString(FLD_KDCAB));
            entPaymentReklameforOpenReklame.setKdUser(pstPaymentReklameforOpenReklame.getString(FLD_KDUSER));
            entPaymentReklameforOpenReklame.setStatusReversal(pstPaymentReklameforOpenReklame.getInt(FLD_STATUSREVERSAL));
            return entPaymentReklameforOpenReklame;
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstPaymentReklameforOpenReklame(0), DBException.UNKNOWN);
        }
    }

    public long fetchExc(Entity entity) throws Exception {
        PaymentReklameforOpenReklame entPaymentReklameforOpenReklame = fetchExc(entity.getOID());
        entity = (Entity) entPaymentReklameforOpenReklame;
        return entPaymentReklameforOpenReklame.getOID();
    }

    public static synchronized long updateExc(PaymentReklameforOpenReklame entPaymentReklameforOpenReklame) throws DBException {
        try {
            if (entPaymentReklameforOpenReklame.getOID() != 0) {
                PstPaymentReklameforOpenReklame pstPaymentReklameforOpenReklame = new PstPaymentReklameforOpenReklame(entPaymentReklameforOpenReklame.getOID());
                pstPaymentReklameforOpenReklame.setString(FLD_IDBANK, entPaymentReklameforOpenReklame.getIdBank());
                pstPaymentReklameforOpenReklame.setString(FLD_INSTANSI, entPaymentReklameforOpenReklame.getInstansi());
                pstPaymentReklameforOpenReklame.setString(FLD_NOID, entPaymentReklameforOpenReklame.getNoId());
                pstPaymentReklameforOpenReklame.setString(FLD_NAMA, entPaymentReklameforOpenReklame.getNama());
                pstPaymentReklameforOpenReklame.setDouble(FLD_TAGIHAN, entPaymentReklameforOpenReklame.getTagihan());
                pstPaymentReklameforOpenReklame.setString(FLD_KETTAGIHAN, entPaymentReklameforOpenReklame.getKetTagihan());
                pstPaymentReklameforOpenReklame.setDouble(FLD_TAGIHANLAIN, entPaymentReklameforOpenReklame.getTagihanLain());
                pstPaymentReklameforOpenReklame.setDouble(FLD_BIAYAADM, entPaymentReklameforOpenReklame.getBiayaAdm());
                pstPaymentReklameforOpenReklame.setString(FLD_ALAMAT, entPaymentReklameforOpenReklame.getAlamat());
                pstPaymentReklameforOpenReklame.setString(FLD_BULAN, entPaymentReklameforOpenReklame.getBulan());
                pstPaymentReklameforOpenReklame.setString(FLD_TAHUN, entPaymentReklameforOpenReklame.getTahun());
                pstPaymentReklameforOpenReklame.setDouble(FLD_POKOK, entPaymentReklameforOpenReklame.getPokok());
                pstPaymentReklameforOpenReklame.setDouble(FLD_DENDA, entPaymentReklameforOpenReklame.getDenda());
                pstPaymentReklameforOpenReklame.setString(FLD_KETERANGAN, entPaymentReklameforOpenReklame.getKeterangan());
                pstPaymentReklameforOpenReklame.setString(FLD_NPWPD, entPaymentReklameforOpenReklame.getNpwpd());
                pstPaymentReklameforOpenReklame.setDate(FLD_TANGGALAWAL, entPaymentReklameforOpenReklame.getTanggalAwal());
                pstPaymentReklameforOpenReklame.setDate(FLD_TANGGALAKHIR, entPaymentReklameforOpenReklame.getTanggalAkhir());
                pstPaymentReklameforOpenReklame.setDouble(FLD_VALENTRY, entPaymentReklameforOpenReklame.getValEntry());
                pstPaymentReklameforOpenReklame.setDate(FLD_TGLTRANSAKSI, entPaymentReklameforOpenReklame.getTglTransaksi());
                pstPaymentReklameforOpenReklame.setInt(FLD_STATUSBAYAR, entPaymentReklameforOpenReklame.getStatusBayar());
                pstPaymentReklameforOpenReklame.setString(FLD_KDCAB, entPaymentReklameforOpenReklame.getKdCab());
                pstPaymentReklameforOpenReklame.setString(FLD_KDUSER, entPaymentReklameforOpenReklame.getKdUser());
                pstPaymentReklameforOpenReklame.setInt(FLD_STATUSREVERSAL, entPaymentReklameforOpenReklame.getStatusReversal());
                pstPaymentReklameforOpenReklame.update();
                return entPaymentReklameforOpenReklame.getOID();
            }
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstPaymentReklameforOpenReklame(0), DBException.UNKNOWN);
        }
        return 0;
    }

    public long updateExc(Entity entity) throws Exception {
        return updateExc((PaymentReklameforOpenReklame) entity);
    }

    public static synchronized long deleteExc(long oid) throws DBException {
        try {
            PstPaymentReklameforOpenReklame pstPaymentReklameforOpenReklame = new PstPaymentReklameforOpenReklame(oid);
            pstPaymentReklameforOpenReklame.delete();
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstPaymentReklameforOpenReklame(0), DBException.UNKNOWN);
        }
        return oid;
    }

    public long deleteExc(Entity entity) throws Exception {
        if (entity == null) {
            throw new DBException(this, DBException.RECORD_NOT_FOUND);
        }
        return deleteExc(entity.getOID());
    }

    public static synchronized long insertExc(PaymentReklameforOpenReklame entPaymentReklameforOpenReklame) throws DBException {
        try {
            PstPaymentReklameforOpenReklame pstPaymentReklameforOpenReklame = new PstPaymentReklameforOpenReklame(0);
            pstPaymentReklameforOpenReklame.setString(FLD_IDBANK, entPaymentReklameforOpenReklame.getIdBank());
            pstPaymentReklameforOpenReklame.setString(FLD_INSTANSI, entPaymentReklameforOpenReklame.getInstansi());
            pstPaymentReklameforOpenReklame.setString(FLD_NOID, entPaymentReklameforOpenReklame.getNoId());
            pstPaymentReklameforOpenReklame.setString(FLD_NAMA, entPaymentReklameforOpenReklame.getNama());
            pstPaymentReklameforOpenReklame.setDouble(FLD_TAGIHAN, entPaymentReklameforOpenReklame.getTagihan());
            pstPaymentReklameforOpenReklame.setString(FLD_KETTAGIHAN, entPaymentReklameforOpenReklame.getKetTagihan());
            pstPaymentReklameforOpenReklame.setDouble(FLD_TAGIHANLAIN, entPaymentReklameforOpenReklame.getTagihanLain());
            pstPaymentReklameforOpenReklame.setDouble(FLD_BIAYAADM, entPaymentReklameforOpenReklame.getBiayaAdm());
            pstPaymentReklameforOpenReklame.setString(FLD_ALAMAT, entPaymentReklameforOpenReklame.getAlamat());
            pstPaymentReklameforOpenReklame.setString(FLD_BULAN, entPaymentReklameforOpenReklame.getBulan());
            pstPaymentReklameforOpenReklame.setString(FLD_TAHUN, entPaymentReklameforOpenReklame.getTahun());
            pstPaymentReklameforOpenReklame.setDouble(FLD_POKOK, entPaymentReklameforOpenReklame.getPokok());
            pstPaymentReklameforOpenReklame.setDouble(FLD_DENDA, entPaymentReklameforOpenReklame.getDenda());
            pstPaymentReklameforOpenReklame.setString(FLD_KETERANGAN, entPaymentReklameforOpenReklame.getKeterangan());
            pstPaymentReklameforOpenReklame.setString(FLD_NPWPD, entPaymentReklameforOpenReklame.getNpwpd());
            pstPaymentReklameforOpenReklame.setDate(FLD_TANGGALAWAL, entPaymentReklameforOpenReklame.getTanggalAwal());
            pstPaymentReklameforOpenReklame.setDate(FLD_TANGGALAKHIR, entPaymentReklameforOpenReklame.getTanggalAkhir());
            pstPaymentReklameforOpenReklame.setDouble(FLD_VALENTRY, entPaymentReklameforOpenReklame.getValEntry());
            pstPaymentReklameforOpenReklame.setDate(FLD_TGLTRANSAKSI, entPaymentReklameforOpenReklame.getTglTransaksi());
            pstPaymentReklameforOpenReklame.setInt(FLD_STATUSBAYAR, entPaymentReklameforOpenReklame.getStatusBayar());
            pstPaymentReklameforOpenReklame.setString(FLD_KDCAB, entPaymentReklameforOpenReklame.getKdCab());
            pstPaymentReklameforOpenReklame.setString(FLD_KDUSER, entPaymentReklameforOpenReklame.getKdUser());
            pstPaymentReklameforOpenReklame.setInt(FLD_STATUSREVERSAL, entPaymentReklameforOpenReklame.getStatusReversal());
            pstPaymentReklameforOpenReklame.insert();
            entPaymentReklameforOpenReklame.setOID(pstPaymentReklameforOpenReklame.getlong(FLD_PEMBAYARANID));
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstPaymentReklameforOpenReklame(0), DBException.UNKNOWN);
        }
        return entPaymentReklameforOpenReklame.getOID();
    }

    public long insertExc(Entity entity) throws Exception {
        return insertExc((PaymentReklameforOpenReklame) entity);
    }

    public static void resultToObject(ResultSet rs, PaymentReklameforOpenReklame entPaymentReklameforOpenReklame) {
        try {
            entPaymentReklameforOpenReklame.setOID(rs.getLong(PstPaymentReklameforOpenReklame.fieldNames[PstPaymentReklameforOpenReklame.FLD_PEMBAYARANID]));
            entPaymentReklameforOpenReklame.setIdBank(rs.getString(PstPaymentReklameforOpenReklame.fieldNames[PstPaymentReklameforOpenReklame.FLD_IDBANK]));
            entPaymentReklameforOpenReklame.setInstansi(rs.getString(PstPaymentReklameforOpenReklame.fieldNames[PstPaymentReklameforOpenReklame.FLD_INSTANSI]));
            entPaymentReklameforOpenReklame.setNoId(rs.getString(PstPaymentReklameforOpenReklame.fieldNames[PstPaymentReklameforOpenReklame.FLD_NOID]));
            entPaymentReklameforOpenReklame.setNama(rs.getString(PstPaymentReklameforOpenReklame.fieldNames[PstPaymentReklameforOpenReklame.FLD_NAMA]));
            entPaymentReklameforOpenReklame.setTagihan(rs.getDouble(PstPaymentReklameforOpenReklame.fieldNames[PstPaymentReklameforOpenReklame.FLD_TAGIHAN]));
            entPaymentReklameforOpenReklame.setKetTagihan(rs.getString(PstPaymentReklameforOpenReklame.fieldNames[PstPaymentReklameforOpenReklame.FLD_KETTAGIHAN]));
            entPaymentReklameforOpenReklame.setTagihanLain(rs.getDouble(PstPaymentReklameforOpenReklame.fieldNames[PstPaymentReklameforOpenReklame.FLD_TAGIHANLAIN]));
            entPaymentReklameforOpenReklame.setBiayaAdm(rs.getDouble(PstPaymentReklameforOpenReklame.fieldNames[PstPaymentReklameforOpenReklame.FLD_BIAYAADM]));
            entPaymentReklameforOpenReklame.setAlamat(rs.getString(PstPaymentReklameforOpenReklame.fieldNames[PstPaymentReklameforOpenReklame.FLD_ALAMAT]));
            entPaymentReklameforOpenReklame.setBulan(rs.getString(PstPaymentReklameforOpenReklame.fieldNames[PstPaymentReklameforOpenReklame.FLD_BULAN]));
            entPaymentReklameforOpenReklame.setTahun(rs.getString(PstPaymentReklameforOpenReklame.fieldNames[PstPaymentReklameforOpenReklame.FLD_TAHUN]));
            entPaymentReklameforOpenReklame.setPokok(rs.getDouble(PstPaymentReklameforOpenReklame.fieldNames[PstPaymentReklameforOpenReklame.FLD_POKOK]));
            entPaymentReklameforOpenReklame.setDenda(rs.getDouble(PstPaymentReklameforOpenReklame.fieldNames[PstPaymentReklameforOpenReklame.FLD_DENDA]));
            //entPaymentReklameforOpenReklame.setKeterangan(rs.getString(PstPaymentReklameforOpenReklame.fieldNames[PstPaymentReklameforOpenReklame.FLD_KETERANGAN]));
            entPaymentReklameforOpenReklame.setNpwpd(rs.getString(PstPaymentReklameforOpenReklame.fieldNames[PstPaymentReklameforOpenReklame.FLD_NPWPD]));
            entPaymentReklameforOpenReklame.setTanggalAwal(rs.getDate(PstPaymentReklameforOpenReklame.fieldNames[PstPaymentReklameforOpenReklame.FLD_TANGGALAWAL]));
            //entPaymentReklameforOpenReklame.setTanggalAkhir(rs.getDate(PstPaymentReklameforOpenReklame.fieldNames[PstPaymentReklameforOpenReklame.FLD_TANGGALAKHIR]));
            entPaymentReklameforOpenReklame.setValEntry(rs.getDouble(PstPaymentReklameforOpenReklame.fieldNames[PstPaymentReklameforOpenReklame.FLD_VALENTRY]));
            entPaymentReklameforOpenReklame.setTglTransaksi(rs.getDate(PstPaymentReklameforOpenReklame.fieldNames[PstPaymentReklameforOpenReklame.FLD_TGLTRANSAKSI]));
            entPaymentReklameforOpenReklame.setStatusBayar(rs.getInt(PstPaymentReklameforOpenReklame.fieldNames[PstPaymentReklameforOpenReklame.FLD_STATUSBAYAR]));
            entPaymentReklameforOpenReklame.setKdCab(rs.getString(PstPaymentReklameforOpenReklame.fieldNames[PstPaymentReklameforOpenReklame.FLD_KDCAB]));
            entPaymentReklameforOpenReklame.setKdUser(rs.getString(PstPaymentReklameforOpenReklame.fieldNames[PstPaymentReklameforOpenReklame.FLD_KDUSER]));
            entPaymentReklameforOpenReklame.setStatusReversal(rs.getInt(PstPaymentReklameforOpenReklame.fieldNames[PstPaymentReklameforOpenReklame.FLD_STATUSREVERSAL]));
            entPaymentReklameforOpenReklame.setBadanId(rs.getInt(PstESPTPD.fieldNames[PstESPTPD.FLD_ID_NAMA_BADAN]));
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
                PaymentReklameforOpenReklame entPaymentReklameforOpenReklame = new PaymentReklameforOpenReklame();
                resultToObject(rs, entPaymentReklameforOpenReklame);
                lists.add(entPaymentReklameforOpenReklame);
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
                PaymentReklameforOpenReklame entPaymentReklameforOpenReklame = new PaymentReklameforOpenReklame();
                resultToObject(rs, entPaymentReklameforOpenReklame);
                lists.add(entPaymentReklameforOpenReklame);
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

    public static boolean checkOID(long entPaymentReklameforOpenReklameId) {
        DBResultSet dbrs = null;
        boolean result = false;
        try {
            String sql = "SELECT * FROM " + TBL_PAYMENTPHRFOROPENPHR + " WHERE "
                    + PstPaymentReklameforOpenReklame.fieldNames[PstPaymentReklameforOpenReklame.FLD_PEMBAYARANID] + " = " + entPaymentReklameforOpenReklameId;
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
            String sql = "SELECT COUNT(" + PstPaymentReklameforOpenReklame.fieldNames[PstPaymentReklameforOpenReklame.FLD_PEMBAYARANID] + ") FROM " + TBL_PAYMENTPHRFOROPENPHR;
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
                    PaymentReklameforOpenReklame entPaymentReklameforOpenReklame = (PaymentReklameforOpenReklame) list.get(ls);
                    if (oid == entPaymentReklameforOpenReklame.getOID()) {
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
                PaymentReklame entPaymentPhr = new PaymentReklame();
                entPaymentPhr.setJumlahBayar(rs.getDouble(PstPaymentReklameforOpenReklame.fieldNames[PstPaymentReklameforOpenReklame.FLD_TAGIHAN]));
                entPaymentPhr.setTanggal(rs.getDate(PstPaymentReklameforOpenReklame.fieldNames[PstPaymentReklameforOpenReklame.FLD_TGLTRANSAKSI]));
                entPaymentPhr.setPokok(rs.getDouble(PstPaymentReklameforOpenReklame.fieldNames[PstPaymentReklameforOpenReklame.FLD_POKOK]));
                entPaymentPhr.setDenda(rs.getDouble(PstPaymentReklameforOpenReklame.fieldNames[PstPaymentReklameforOpenReklame.FLD_DENDA]));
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
                PaymentReklame entPaymentPhr = new PaymentReklame();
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
