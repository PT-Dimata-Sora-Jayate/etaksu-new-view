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

public class PstPaymentAbtforOpenAbt extends DBHandler implements I_DBInterface, I_DBType, I_PersintentExc, I_Language {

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

    public PstPaymentAbtforOpenAbt() {
    }

    public PstPaymentAbtforOpenAbt(int i) throws DBException {
        super(new PstPaymentAbtforOpenAbt());
    }

    public PstPaymentAbtforOpenAbt(String sOid) throws DBException {
        super(new PstPaymentAbtforOpenAbt(0));
        if (!locate(sOid)) {
            throw new DBException(this, DBException.RECORD_NOT_FOUND);
        } else {
            return;
        }
    }

    public PstPaymentAbtforOpenAbt(long lOid) throws DBException {
        super(new PstPaymentAbtforOpenAbt(0));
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
        return new PstPaymentAbtforOpenAbt().getClass().getName();
    }

    public static PaymentAbtforOpenAbt fetchExc(long oid) throws DBException {
        try {
            PaymentAbtforOpenAbt entPaymentAbtforOpenAbt = new PaymentAbtforOpenAbt();
            PstPaymentAbtforOpenAbt pstPaymentAbtforOpenAbt = new PstPaymentAbtforOpenAbt(oid);
            entPaymentAbtforOpenAbt.setOID(oid);
            entPaymentAbtforOpenAbt.setIdBank(pstPaymentAbtforOpenAbt.getString(FLD_IDBANK));
            entPaymentAbtforOpenAbt.setInstansi(pstPaymentAbtforOpenAbt.getString(FLD_INSTANSI));
            entPaymentAbtforOpenAbt.setNoId(pstPaymentAbtforOpenAbt.getString(FLD_NOID));
            entPaymentAbtforOpenAbt.setNama(pstPaymentAbtforOpenAbt.getString(FLD_NAMA));
            entPaymentAbtforOpenAbt.setTagihan(pstPaymentAbtforOpenAbt.getdouble(FLD_TAGIHAN));
            entPaymentAbtforOpenAbt.setKetTagihan(pstPaymentAbtforOpenAbt.getString(FLD_KETTAGIHAN));
            entPaymentAbtforOpenAbt.setTagihanLain(pstPaymentAbtforOpenAbt.getdouble(FLD_TAGIHANLAIN));
            entPaymentAbtforOpenAbt.setBiayaAdm(pstPaymentAbtforOpenAbt.getdouble(FLD_BIAYAADM));
            entPaymentAbtforOpenAbt.setAlamat(pstPaymentAbtforOpenAbt.getString(FLD_ALAMAT));
            entPaymentAbtforOpenAbt.setBulan(pstPaymentAbtforOpenAbt.getString(FLD_BULAN));
            entPaymentAbtforOpenAbt.setTahun(pstPaymentAbtforOpenAbt.getString(FLD_TAHUN));
            entPaymentAbtforOpenAbt.setPokok(pstPaymentAbtforOpenAbt.getdouble(FLD_POKOK));
            entPaymentAbtforOpenAbt.setDenda(pstPaymentAbtforOpenAbt.getdouble(FLD_DENDA));
            entPaymentAbtforOpenAbt.setKeterangan(pstPaymentAbtforOpenAbt.getString(FLD_KETERANGAN));
            entPaymentAbtforOpenAbt.setNpwpd(pstPaymentAbtforOpenAbt.getString(FLD_NPWPD));
            entPaymentAbtforOpenAbt.setTanggalAwal(pstPaymentAbtforOpenAbt.getDate(FLD_TANGGALAWAL));
            entPaymentAbtforOpenAbt.setTanggalAkhir(pstPaymentAbtforOpenAbt.getDate(FLD_TANGGALAKHIR));
            entPaymentAbtforOpenAbt.setValEntry(pstPaymentAbtforOpenAbt.getdouble(FLD_VALENTRY));
            entPaymentAbtforOpenAbt.setTglTransaksi(pstPaymentAbtforOpenAbt.getDate(FLD_TGLTRANSAKSI));
            entPaymentAbtforOpenAbt.setStatusBayar(pstPaymentAbtforOpenAbt.getInt(FLD_STATUSBAYAR));
            entPaymentAbtforOpenAbt.setKdCab(pstPaymentAbtforOpenAbt.getString(FLD_KDCAB));
            entPaymentAbtforOpenAbt.setKdUser(pstPaymentAbtforOpenAbt.getString(FLD_KDUSER));
            entPaymentAbtforOpenAbt.setStatusReversal(pstPaymentAbtforOpenAbt.getInt(FLD_STATUSREVERSAL));
            return entPaymentAbtforOpenAbt;
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstPaymentAbtforOpenAbt(0), DBException.UNKNOWN);
        }
    }

    public long fetchExc(Entity entity) throws Exception {
        PaymentAbtforOpenAbt entPaymentAbtforOpenAbt = fetchExc(entity.getOID());
        entity = (Entity) entPaymentAbtforOpenAbt;
        return entPaymentAbtforOpenAbt.getOID();
    }

    public static synchronized long updateExc(PaymentAbtforOpenAbt entPaymentAbtforOpenAbt) throws DBException {
        try {
            if (entPaymentAbtforOpenAbt.getOID() != 0) {
                PstPaymentAbtforOpenAbt pstPaymentAbtforOpenAbt = new PstPaymentAbtforOpenAbt(entPaymentAbtforOpenAbt.getOID());
                pstPaymentAbtforOpenAbt.setString(FLD_IDBANK, entPaymentAbtforOpenAbt.getIdBank());
                pstPaymentAbtforOpenAbt.setString(FLD_INSTANSI, entPaymentAbtforOpenAbt.getInstansi());
                pstPaymentAbtforOpenAbt.setString(FLD_NOID, entPaymentAbtforOpenAbt.getNoId());
                pstPaymentAbtforOpenAbt.setString(FLD_NAMA, entPaymentAbtforOpenAbt.getNama());
                pstPaymentAbtforOpenAbt.setDouble(FLD_TAGIHAN, entPaymentAbtforOpenAbt.getTagihan());
                pstPaymentAbtforOpenAbt.setString(FLD_KETTAGIHAN, entPaymentAbtforOpenAbt.getKetTagihan());
                pstPaymentAbtforOpenAbt.setDouble(FLD_TAGIHANLAIN, entPaymentAbtforOpenAbt.getTagihanLain());
                pstPaymentAbtforOpenAbt.setDouble(FLD_BIAYAADM, entPaymentAbtforOpenAbt.getBiayaAdm());
                pstPaymentAbtforOpenAbt.setString(FLD_ALAMAT, entPaymentAbtforOpenAbt.getAlamat());
                pstPaymentAbtforOpenAbt.setString(FLD_BULAN, entPaymentAbtforOpenAbt.getBulan());
                pstPaymentAbtforOpenAbt.setString(FLD_TAHUN, entPaymentAbtforOpenAbt.getTahun());
                pstPaymentAbtforOpenAbt.setDouble(FLD_POKOK, entPaymentAbtforOpenAbt.getPokok());
                pstPaymentAbtforOpenAbt.setDouble(FLD_DENDA, entPaymentAbtforOpenAbt.getDenda());
                pstPaymentAbtforOpenAbt.setString(FLD_KETERANGAN, entPaymentAbtforOpenAbt.getKeterangan());
                pstPaymentAbtforOpenAbt.setString(FLD_NPWPD, entPaymentAbtforOpenAbt.getNpwpd());
                pstPaymentAbtforOpenAbt.setDate(FLD_TANGGALAWAL, entPaymentAbtforOpenAbt.getTanggalAwal());
                pstPaymentAbtforOpenAbt.setDate(FLD_TANGGALAKHIR, entPaymentAbtforOpenAbt.getTanggalAkhir());
                pstPaymentAbtforOpenAbt.setDouble(FLD_VALENTRY, entPaymentAbtforOpenAbt.getValEntry());
                pstPaymentAbtforOpenAbt.setDate(FLD_TGLTRANSAKSI, entPaymentAbtforOpenAbt.getTglTransaksi());
                pstPaymentAbtforOpenAbt.setInt(FLD_STATUSBAYAR, entPaymentAbtforOpenAbt.getStatusBayar());
                pstPaymentAbtforOpenAbt.setString(FLD_KDCAB, entPaymentAbtforOpenAbt.getKdCab());
                pstPaymentAbtforOpenAbt.setString(FLD_KDUSER, entPaymentAbtforOpenAbt.getKdUser());
                pstPaymentAbtforOpenAbt.setInt(FLD_STATUSREVERSAL, entPaymentAbtforOpenAbt.getStatusReversal());
                pstPaymentAbtforOpenAbt.update();
                return entPaymentAbtforOpenAbt.getOID();
            }
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstPaymentAbtforOpenAbt(0), DBException.UNKNOWN);
        }
        return 0;
    }

    public long updateExc(Entity entity) throws Exception {
        return updateExc((PaymentAbtforOpenAbt) entity);
    }

    public static synchronized long deleteExc(long oid) throws DBException {
        try {
            PstPaymentAbtforOpenAbt pstPaymentAbtforOpenAbt = new PstPaymentAbtforOpenAbt(oid);
            pstPaymentAbtforOpenAbt.delete();
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstPaymentAbtforOpenAbt(0), DBException.UNKNOWN);
        }
        return oid;
    }

    public long deleteExc(Entity entity) throws Exception {
        if (entity == null) {
            throw new DBException(this, DBException.RECORD_NOT_FOUND);
        }
        return deleteExc(entity.getOID());
    }

    public static synchronized long insertExc(PaymentAbtforOpenAbt entPaymentAbtforOpenAbt) throws DBException {
        try {
            PstPaymentAbtforOpenAbt pstPaymentAbtforOpenAbt = new PstPaymentAbtforOpenAbt(0);
            pstPaymentAbtforOpenAbt.setString(FLD_IDBANK, entPaymentAbtforOpenAbt.getIdBank());
            pstPaymentAbtforOpenAbt.setString(FLD_INSTANSI, entPaymentAbtforOpenAbt.getInstansi());
            pstPaymentAbtforOpenAbt.setString(FLD_NOID, entPaymentAbtforOpenAbt.getNoId());
            pstPaymentAbtforOpenAbt.setString(FLD_NAMA, entPaymentAbtforOpenAbt.getNama());
            pstPaymentAbtforOpenAbt.setDouble(FLD_TAGIHAN, entPaymentAbtforOpenAbt.getTagihan());
            pstPaymentAbtforOpenAbt.setString(FLD_KETTAGIHAN, entPaymentAbtforOpenAbt.getKetTagihan());
            pstPaymentAbtforOpenAbt.setDouble(FLD_TAGIHANLAIN, entPaymentAbtforOpenAbt.getTagihanLain());
            pstPaymentAbtforOpenAbt.setDouble(FLD_BIAYAADM, entPaymentAbtforOpenAbt.getBiayaAdm());
            pstPaymentAbtforOpenAbt.setString(FLD_ALAMAT, entPaymentAbtforOpenAbt.getAlamat());
            pstPaymentAbtforOpenAbt.setString(FLD_BULAN, entPaymentAbtforOpenAbt.getBulan());
            pstPaymentAbtforOpenAbt.setString(FLD_TAHUN, entPaymentAbtforOpenAbt.getTahun());
            pstPaymentAbtforOpenAbt.setDouble(FLD_POKOK, entPaymentAbtforOpenAbt.getPokok());
            pstPaymentAbtforOpenAbt.setDouble(FLD_DENDA, entPaymentAbtforOpenAbt.getDenda());
            pstPaymentAbtforOpenAbt.setString(FLD_KETERANGAN, entPaymentAbtforOpenAbt.getKeterangan());
            pstPaymentAbtforOpenAbt.setString(FLD_NPWPD, entPaymentAbtforOpenAbt.getNpwpd());
            pstPaymentAbtforOpenAbt.setDate(FLD_TANGGALAWAL, entPaymentAbtforOpenAbt.getTanggalAwal());
            pstPaymentAbtforOpenAbt.setDate(FLD_TANGGALAKHIR, entPaymentAbtforOpenAbt.getTanggalAkhir());
            pstPaymentAbtforOpenAbt.setDouble(FLD_VALENTRY, entPaymentAbtforOpenAbt.getValEntry());
            pstPaymentAbtforOpenAbt.setDate(FLD_TGLTRANSAKSI, entPaymentAbtforOpenAbt.getTglTransaksi());
            pstPaymentAbtforOpenAbt.setInt(FLD_STATUSBAYAR, entPaymentAbtforOpenAbt.getStatusBayar());
            pstPaymentAbtforOpenAbt.setString(FLD_KDCAB, entPaymentAbtforOpenAbt.getKdCab());
            pstPaymentAbtforOpenAbt.setString(FLD_KDUSER, entPaymentAbtforOpenAbt.getKdUser());
            pstPaymentAbtforOpenAbt.setInt(FLD_STATUSREVERSAL, entPaymentAbtforOpenAbt.getStatusReversal());
            pstPaymentAbtforOpenAbt.insert();
            entPaymentAbtforOpenAbt.setOID(pstPaymentAbtforOpenAbt.getlong(FLD_PEMBAYARANID));
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstPaymentAbtforOpenAbt(0), DBException.UNKNOWN);
        }
        return entPaymentAbtforOpenAbt.getOID();
    }

    public long insertExc(Entity entity) throws Exception {
        return insertExc((PaymentAbtforOpenAbt) entity);
    }

    public static void resultToObject(ResultSet rs, PaymentAbtforOpenAbt entPaymentAbtforOpenAbt) {
        try {
            entPaymentAbtforOpenAbt.setOID(rs.getLong(PstPaymentAbtforOpenAbt.fieldNames[PstPaymentAbtforOpenAbt.FLD_PEMBAYARANID]));
            entPaymentAbtforOpenAbt.setIdBank(rs.getString(PstPaymentAbtforOpenAbt.fieldNames[PstPaymentAbtforOpenAbt.FLD_IDBANK]));
            entPaymentAbtforOpenAbt.setInstansi(rs.getString(PstPaymentAbtforOpenAbt.fieldNames[PstPaymentAbtforOpenAbt.FLD_INSTANSI]));
            entPaymentAbtforOpenAbt.setNoId(rs.getString(PstPaymentAbtforOpenAbt.fieldNames[PstPaymentAbtforOpenAbt.FLD_NOID]));
            entPaymentAbtforOpenAbt.setNama(rs.getString(PstPaymentAbtforOpenAbt.fieldNames[PstPaymentAbtforOpenAbt.FLD_NAMA]));
            entPaymentAbtforOpenAbt.setTagihan(rs.getDouble(PstPaymentAbtforOpenAbt.fieldNames[PstPaymentAbtforOpenAbt.FLD_TAGIHAN]));
            entPaymentAbtforOpenAbt.setKetTagihan(rs.getString(PstPaymentAbtforOpenAbt.fieldNames[PstPaymentAbtforOpenAbt.FLD_KETTAGIHAN]));
            entPaymentAbtforOpenAbt.setTagihanLain(rs.getDouble(PstPaymentAbtforOpenAbt.fieldNames[PstPaymentAbtforOpenAbt.FLD_TAGIHANLAIN]));
            entPaymentAbtforOpenAbt.setBiayaAdm(rs.getDouble(PstPaymentAbtforOpenAbt.fieldNames[PstPaymentAbtforOpenAbt.FLD_BIAYAADM]));
            entPaymentAbtforOpenAbt.setAlamat(rs.getString(PstPaymentAbtforOpenAbt.fieldNames[PstPaymentAbtforOpenAbt.FLD_ALAMAT]));
            entPaymentAbtforOpenAbt.setBulan(rs.getString(PstPaymentAbtforOpenAbt.fieldNames[PstPaymentAbtforOpenAbt.FLD_BULAN]));
            entPaymentAbtforOpenAbt.setTahun(rs.getString(PstPaymentAbtforOpenAbt.fieldNames[PstPaymentAbtforOpenAbt.FLD_TAHUN]));
            entPaymentAbtforOpenAbt.setPokok(rs.getDouble(PstPaymentAbtforOpenAbt.fieldNames[PstPaymentAbtforOpenAbt.FLD_POKOK]));
            entPaymentAbtforOpenAbt.setDenda(rs.getDouble(PstPaymentAbtforOpenAbt.fieldNames[PstPaymentAbtforOpenAbt.FLD_DENDA]));
            //entPaymentAbtforOpenAbt.setKeterangan(rs.getString(PstPaymentAbtforOpenAbt.fieldNames[PstPaymentAbtforOpenAbt.FLD_KETERANGAN]));
            entPaymentAbtforOpenAbt.setNpwpd(rs.getString(PstPaymentAbtforOpenAbt.fieldNames[PstPaymentAbtforOpenAbt.FLD_NPWPD]));
            entPaymentAbtforOpenAbt.setTanggalAwal(rs.getDate(PstPaymentAbtforOpenAbt.fieldNames[PstPaymentAbtforOpenAbt.FLD_TANGGALAWAL]));
            //entPaymentAbtforOpenAbt.setTanggalAkhir(rs.getDate(PstPaymentAbtforOpenAbt.fieldNames[PstPaymentAbtforOpenAbt.FLD_TANGGALAKHIR]));
            entPaymentAbtforOpenAbt.setValEntry(rs.getDouble(PstPaymentAbtforOpenAbt.fieldNames[PstPaymentAbtforOpenAbt.FLD_VALENTRY]));
            entPaymentAbtforOpenAbt.setTglTransaksi(rs.getDate(PstPaymentAbtforOpenAbt.fieldNames[PstPaymentAbtforOpenAbt.FLD_TGLTRANSAKSI]));
            entPaymentAbtforOpenAbt.setStatusBayar(rs.getInt(PstPaymentAbtforOpenAbt.fieldNames[PstPaymentAbtforOpenAbt.FLD_STATUSBAYAR]));
            entPaymentAbtforOpenAbt.setKdCab(rs.getString(PstPaymentAbtforOpenAbt.fieldNames[PstPaymentAbtforOpenAbt.FLD_KDCAB]));
            entPaymentAbtforOpenAbt.setKdUser(rs.getString(PstPaymentAbtforOpenAbt.fieldNames[PstPaymentAbtforOpenAbt.FLD_KDUSER]));
            entPaymentAbtforOpenAbt.setStatusReversal(rs.getInt(PstPaymentAbtforOpenAbt.fieldNames[PstPaymentAbtforOpenAbt.FLD_STATUSREVERSAL]));
            entPaymentAbtforOpenAbt.setBadanId(rs.getInt(PstESPTPD.fieldNames[PstESPTPD.FLD_ID_NAMA_BADAN]));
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
                PaymentAbtforOpenAbt entPaymentAbtforOpenAbt = new PaymentAbtforOpenAbt();
                resultToObject(rs, entPaymentAbtforOpenAbt);
                lists.add(entPaymentAbtforOpenAbt);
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
                PaymentAbtforOpenAbt entPaymentAbtforOpenAbt = new PaymentAbtforOpenAbt();
                resultToObject(rs, entPaymentAbtforOpenAbt);
                lists.add(entPaymentAbtforOpenAbt);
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

    public static boolean checkOID(long entPaymentAbtforOpenAbtId) {
        DBResultSet dbrs = null;
        boolean result = false;
        try {
            String sql = "SELECT * FROM " + TBL_PAYMENTPHRFOROPENPHR + " WHERE "
                    + PstPaymentAbtforOpenAbt.fieldNames[PstPaymentAbtforOpenAbt.FLD_PEMBAYARANID] + " = " + entPaymentAbtforOpenAbtId;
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
            String sql = "SELECT COUNT(" + PstPaymentAbtforOpenAbt.fieldNames[PstPaymentAbtforOpenAbt.FLD_PEMBAYARANID] + ") FROM " + TBL_PAYMENTPHRFOROPENPHR;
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
                    PaymentAbtforOpenAbt entPaymentAbtforOpenAbt = (PaymentAbtforOpenAbt) list.get(ls);
                    if (oid == entPaymentAbtforOpenAbt.getOID()) {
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
                PaymentPhr entPaymentPhr = new PaymentPhr();
                entPaymentPhr.setJumlahBayar(rs.getDouble(PstPaymentAbtforOpenAbt.fieldNames[PstPaymentAbtforOpenAbt.FLD_TAGIHAN]));
                entPaymentPhr.setTanggal(rs.getDate(PstPaymentAbtforOpenAbt.fieldNames[PstPaymentAbtforOpenAbt.FLD_TGLTRANSAKSI]));
                entPaymentPhr.setPokok(rs.getDouble(PstPaymentAbtforOpenAbt.fieldNames[PstPaymentAbtforOpenAbt.FLD_POKOK]));
                entPaymentPhr.setDenda(rs.getDouble(PstPaymentAbtforOpenAbt.fieldNames[PstPaymentAbtforOpenAbt.FLD_DENDA]));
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
                PaymentPhr entPaymentPhr = new PaymentPhr();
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
    public static boolean checkPayment(String idPayment) {
        boolean checkHistory = true;
        DBResultSet dbrs = null;
        String sql = "";
        try {

            sql = "SELECT * FROM " + TBL_PAYMENTPHRFOROPENPHR
                    + " WHERE "
                    + PstPaymentAbtforOpenAbt.fieldNames[PstPaymentAbtforOpenAbt.FLD_PEMBAYARANID] + "='" + idPayment + "'";

            dbrs = DBHandler.execQueryResult(sql);
            ResultSet rs = dbrs.getResultSet();

            while (rs.next()) {
                checkHistory = false;
            }

            rs.close();
            return checkHistory;
        } catch (Exception e) {
            System.out.println("Exc in getListAP >>> " + e.toString());
        } finally {
            DBResultSet.close(dbrs);
        }

        return checkHistory;
    }
}
