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
import static com.dimata.dtaxintegration.entity.payment.PstPaymentReklameforReklameH.TBL_PAYMENTPHRFORPHRH;
import static com.dimata.dtaxintegration.entity.payment.PstPaymentReklameforReklameH.resultToObject;
import java.sql.*;
import com.dimata.util.lang.I_Language;
import com.dimata.qdep.db.*;
import com.dimata.qdep.entity.*;
import com.dimata.util.Command;
import java.util.Vector;

public class PstPaymentJalanforJalanH extends DBHandler implements I_DBInterface, I_DBType, I_PersintentExc, I_Language {

    public static final String TBL_PAYMENTPHRFORPHRH = "integrasi_pembayaran_phr_bank";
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
    public static final int FLD_NPWPD = 14;
    public static final int FLD_VALENTRY = 15;
    public static final int FLD_TGLTRANSAKSI = 16;
    public static final int FLD_STATUSBAYAR = 17;
    public static final int FLD_KDCAB = 18;
    public static final int FLD_KDUSER = 19;
    public static final int FLD_STATUSREVERSAL = 20;
    
    public static final int FLD_BIAYA_ADMIN_PAJAK = 21;
    public static final int FLD_JENIS_USAHA = 22;
    public static final int FLD_JATUH_TEMPO = 23;
    public static final int FLD_WAKTU = 24;
    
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
        "NPWPD",
        "VAL_ENTRI_1_TAGIHAN_LAIN",
        "TGL_TX",
        "STS_BAYAR",
        "KD_CAB",
        "KD_USER",
        "STS_REVERSAL",
        
        "BIAYA_ADMIN_PAJAK",
        "JENIS_USAHA",
        "JATUH_TEMPO",
        "WAKTU"
    };

    public static int[] fieldTypes = {
        TYPE_LONG + TYPE_PK + TYPE_ID,//PEMBAYARAN_ID
        TYPE_STRING,//ID_BANK
        TYPE_STRING,//INSTANSI
        TYPE_STRING,//NO_ID
        TYPE_STRING,//NAMA
        TYPE_FLOAT,//TAGIHAN
        TYPE_STRING,//KET_TAGIHAN
        TYPE_FLOAT,//TAGIHAN_LAIN
        TYPE_FLOAT,//BIAYA_ADM
        TYPE_STRING,//ALAMAT
        TYPE_STRING,//BULAN
        TYPE_STRING,//TAHUN
        TYPE_FLOAT,//POKOK
        TYPE_FLOAT,//DENDA
        TYPE_STRING,//NPWPD
        TYPE_FLOAT,//VAL_ENTRI_1_TAGIHAN_LAIN
        TYPE_DATE,//TGL_TX
        TYPE_INT,//STS_BAYAR
        TYPE_STRING,//KD_CAB
        TYPE_STRING,//KD_USER
        TYPE_INT,//STS_REVERSAL
        TYPE_FLOAT,
        TYPE_STRING,
        TYPE_DATE,
        TYPE_DATE
    };

    public PstPaymentJalanforJalanH() {
    }

    public PstPaymentJalanforJalanH(int i) throws DBException {
        super(new PstPaymentJalanforJalanH());
    }

    public PstPaymentJalanforJalanH(String sOid) throws DBException {
        super(new PstPaymentJalanforJalanH(0));
        if (!locate(sOid)) {
            throw new DBException(this, DBException.RECORD_NOT_FOUND);
        } else {
            return;
        }
    }

    public PstPaymentJalanforJalanH(long lOid) throws DBException {
        super(new PstPaymentJalanforJalanH(0));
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
        return TBL_PAYMENTPHRFORPHRH;
    }

    public String[] getFieldNames() {
        return fieldNames;
    }

    public int[] getFieldTypes() {
        return fieldTypes;
    }

    public String getPersistentName() {
        return new PstPaymentJalanforJalanH().getClass().getName();
    }

    public static PaymentJalanforJalanH fetchExc(long oid) throws DBException {
        try {
            PaymentJalanforJalanH entPaymentJalanforJalanH = new PaymentJalanforJalanH();
            PstPaymentJalanforJalanH pstPaymentJalanforJalanH = new PstPaymentJalanforJalanH(oid);
            entPaymentJalanforJalanH.setOID(oid);
            entPaymentJalanforJalanH.setIdBank(pstPaymentJalanforJalanH.getString(FLD_IDBANK));
            entPaymentJalanforJalanH.setInstansi(pstPaymentJalanforJalanH.getString(FLD_INSTANSI));
            entPaymentJalanforJalanH.setNoId(pstPaymentJalanforJalanH.getString(FLD_NOID));
            entPaymentJalanforJalanH.setNama(pstPaymentJalanforJalanH.getString(FLD_NAMA));
            entPaymentJalanforJalanH.setTagihan(pstPaymentJalanforJalanH.getdouble(FLD_TAGIHAN));
            entPaymentJalanforJalanH.setKetTagihan(pstPaymentJalanforJalanH.getString(FLD_KETTAGIHAN));
            entPaymentJalanforJalanH.setTagihanLain(pstPaymentJalanforJalanH.getdouble(FLD_TAGIHANLAIN));
            entPaymentJalanforJalanH.setBiayaAdm(pstPaymentJalanforJalanH.getdouble(FLD_BIAYAADM));
            entPaymentJalanforJalanH.setAlamat(pstPaymentJalanforJalanH.getString(FLD_ALAMAT));
            entPaymentJalanforJalanH.setBulan(pstPaymentJalanforJalanH.getString(FLD_BULAN));
            entPaymentJalanforJalanH.setTahun(pstPaymentJalanforJalanH.getString(FLD_TAHUN));
            entPaymentJalanforJalanH.setPokok(pstPaymentJalanforJalanH.getdouble(FLD_POKOK));
            entPaymentJalanforJalanH.setDenda(pstPaymentJalanforJalanH.getdouble(FLD_DENDA));
            entPaymentJalanforJalanH.setNpwpd(pstPaymentJalanforJalanH.getString(FLD_NPWPD));
            entPaymentJalanforJalanH.setValEntry(pstPaymentJalanforJalanH.getdouble(FLD_VALENTRY));
            entPaymentJalanforJalanH.setTglTransaksi(pstPaymentJalanforJalanH.getDate(FLD_TGLTRANSAKSI));
            entPaymentJalanforJalanH.setStatusBayar(pstPaymentJalanforJalanH.getInt(FLD_STATUSBAYAR));
            entPaymentJalanforJalanH.setKdCab(pstPaymentJalanforJalanH.getString(FLD_KDCAB));
            entPaymentJalanforJalanH.setKdUser(pstPaymentJalanforJalanH.getString(FLD_KDUSER));
            entPaymentJalanforJalanH.setStatusReversal(pstPaymentJalanforJalanH.getInt(FLD_STATUSREVERSAL));
            
            entPaymentJalanforJalanH.setTagihanAdmin(pstPaymentJalanforJalanH.getdouble(FLD_BIAYA_ADMIN_PAJAK));
            entPaymentJalanforJalanH.setTglJatuhTemp(pstPaymentJalanforJalanH.getDate(FLD_JATUH_TEMPO));
            entPaymentJalanforJalanH.setWaktu(pstPaymentJalanforJalanH.getDate(FLD_WAKTU));
            
            return entPaymentJalanforJalanH;
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstPaymentJalanforJalanH(0), DBException.UNKNOWN);
        }
    }

    public long fetchExc(Entity entity) throws Exception {
        PaymentJalanforJalanH entPaymentJalanforJalanH = fetchExc(entity.getOID());
        entity = (Entity) entPaymentJalanforJalanH;
        return entPaymentJalanforJalanH.getOID();
    }

    public static synchronized long updateExc(PaymentJalanforJalanH entPaymentJalanforJalanH) throws DBException {
        try {
            if (entPaymentJalanforJalanH.getOID() != 0) {
                PstPaymentJalanforJalanH pstPaymentJalanforJalanH = new PstPaymentJalanforJalanH(entPaymentJalanforJalanH.getOID());
                pstPaymentJalanforJalanH.setString(FLD_IDBANK, entPaymentJalanforJalanH.getIdBank());
                pstPaymentJalanforJalanH.setString(FLD_INSTANSI, entPaymentJalanforJalanH.getInstansi());
                pstPaymentJalanforJalanH.setString(FLD_NOID, entPaymentJalanforJalanH.getNoId());
                pstPaymentJalanforJalanH.setString(FLD_NAMA, entPaymentJalanforJalanH.getNama());
                pstPaymentJalanforJalanH.setDouble(FLD_TAGIHAN, entPaymentJalanforJalanH.getTagihan());
                pstPaymentJalanforJalanH.setString(FLD_KETTAGIHAN, entPaymentJalanforJalanH.getKetTagihan());
                pstPaymentJalanforJalanH.setDouble(FLD_TAGIHANLAIN, entPaymentJalanforJalanH.getTagihanLain());
                pstPaymentJalanforJalanH.setDouble(FLD_BIAYAADM, entPaymentJalanforJalanH.getBiayaAdm());
                pstPaymentJalanforJalanH.setString(FLD_ALAMAT, entPaymentJalanforJalanH.getAlamat());
                pstPaymentJalanforJalanH.setString(FLD_BULAN, entPaymentJalanforJalanH.getBulan());
                pstPaymentJalanforJalanH.setString(FLD_TAHUN, entPaymentJalanforJalanH.getTahun());
                pstPaymentJalanforJalanH.setDouble(FLD_POKOK, entPaymentJalanforJalanH.getPokok());
                pstPaymentJalanforJalanH.setDouble(FLD_DENDA, entPaymentJalanforJalanH.getDenda());
                pstPaymentJalanforJalanH.setString(FLD_NPWPD, entPaymentJalanforJalanH.getNpwpd());
                pstPaymentJalanforJalanH.setDouble(FLD_VALENTRY, entPaymentJalanforJalanH.getValEntry());
                pstPaymentJalanforJalanH.setDate(FLD_TGLTRANSAKSI, entPaymentJalanforJalanH.getTglTransaksi());
                pstPaymentJalanforJalanH.setInt(FLD_STATUSBAYAR, entPaymentJalanforJalanH.getStatusBayar());
                pstPaymentJalanforJalanH.setString(FLD_KDCAB, entPaymentJalanforJalanH.getKdCab());
                pstPaymentJalanforJalanH.setString(FLD_KDUSER, entPaymentJalanforJalanH.getKdUser());
                pstPaymentJalanforJalanH.setInt(FLD_STATUSREVERSAL, entPaymentJalanforJalanH.getStatusReversal());
                
                pstPaymentJalanforJalanH.setDouble(FLD_BIAYA_ADMIN_PAJAK ,entPaymentJalanforJalanH.getTagihanAdmin());
                pstPaymentJalanforJalanH.setDate(FLD_JATUH_TEMPO ,entPaymentJalanforJalanH.getTglJatuhTemp());
                pstPaymentJalanforJalanH.setDate(FLD_WAKTU ,entPaymentJalanforJalanH.getWaktu());
                
                pstPaymentJalanforJalanH.update();
                return entPaymentJalanforJalanH.getOID();
            }
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstPaymentJalanforJalanH(0), DBException.UNKNOWN);
        }
        return 0;
    }

    public long updateExc(Entity entity) throws Exception {
        return updateExc((PaymentJalanforJalanH) entity);
    }

    public static synchronized long deleteExc(long oid) throws DBException {
        try {
            PstPaymentJalanforJalanH pstPaymentJalanforJalanH = new PstPaymentJalanforJalanH(oid);
            pstPaymentJalanforJalanH.delete();
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstPaymentJalanforJalanH(0), DBException.UNKNOWN);
        }
        return oid;
    }

    public long deleteExc(Entity entity) throws Exception {
        if (entity == null) {
            throw new DBException(this, DBException.RECORD_NOT_FOUND);
        }
        return deleteExc(entity.getOID());
    }

    public static synchronized long insertExc(PaymentJalanforJalanH entPaymentJalanforJalanH) throws DBException {
        try {
            PstPaymentJalanforJalanH pstPaymentJalanforJalanH = new PstPaymentJalanforJalanH(0);
            pstPaymentJalanforJalanH.setString(FLD_IDBANK, entPaymentJalanforJalanH.getIdBank());
            pstPaymentJalanforJalanH.setString(FLD_INSTANSI, entPaymentJalanforJalanH.getInstansi());
            pstPaymentJalanforJalanH.setString(FLD_NOID, entPaymentJalanforJalanH.getNoId());
            pstPaymentJalanforJalanH.setString(FLD_NAMA, entPaymentJalanforJalanH.getNama());
            pstPaymentJalanforJalanH.setDouble(FLD_TAGIHAN, entPaymentJalanforJalanH.getTagihan());
            pstPaymentJalanforJalanH.setString(FLD_KETTAGIHAN, entPaymentJalanforJalanH.getKetTagihan());
            pstPaymentJalanforJalanH.setDouble(FLD_TAGIHANLAIN, entPaymentJalanforJalanH.getTagihanLain());
            pstPaymentJalanforJalanH.setDouble(FLD_BIAYAADM, entPaymentJalanforJalanH.getBiayaAdm());
            pstPaymentJalanforJalanH.setString(FLD_ALAMAT, entPaymentJalanforJalanH.getAlamat());
            pstPaymentJalanforJalanH.setString(FLD_BULAN, entPaymentJalanforJalanH.getBulan());
            pstPaymentJalanforJalanH.setString(FLD_TAHUN, entPaymentJalanforJalanH.getTahun());
            pstPaymentJalanforJalanH.setDouble(FLD_POKOK, entPaymentJalanforJalanH.getPokok());
            pstPaymentJalanforJalanH.setDouble(FLD_DENDA, entPaymentJalanforJalanH.getDenda());
            pstPaymentJalanforJalanH.setString(FLD_NPWPD, entPaymentJalanforJalanH.getNpwpd());
            pstPaymentJalanforJalanH.setDouble(FLD_VALENTRY, entPaymentJalanforJalanH.getValEntry());
            pstPaymentJalanforJalanH.setDate(FLD_TGLTRANSAKSI, entPaymentJalanforJalanH.getTglTransaksi());
            pstPaymentJalanforJalanH.setInt(FLD_STATUSBAYAR, entPaymentJalanforJalanH.getStatusBayar());
            pstPaymentJalanforJalanH.setString(FLD_KDCAB, entPaymentJalanforJalanH.getKdCab());
            pstPaymentJalanforJalanH.setString(FLD_KDUSER, entPaymentJalanforJalanH.getKdUser());
            pstPaymentJalanforJalanH.setInt(FLD_STATUSREVERSAL, entPaymentJalanforJalanH.getStatusReversal());
            
            pstPaymentJalanforJalanH.setDouble(FLD_BIAYA_ADMIN_PAJAK ,entPaymentJalanforJalanH.getTagihanAdmin());
            pstPaymentJalanforJalanH.setDate(FLD_JATUH_TEMPO ,entPaymentJalanforJalanH.getTglJatuhTemp());
            pstPaymentJalanforJalanH.setDate(FLD_WAKTU ,entPaymentJalanforJalanH.getWaktu());
            pstPaymentJalanforJalanH.setString(FLD_JENIS_USAHA ,entPaymentJalanforJalanH.getJenis_usaha());
            
            pstPaymentJalanforJalanH.insert();
            
            entPaymentJalanforJalanH.setOID(pstPaymentJalanforJalanH.getlong(FLD_PEMBAYARANID));
            
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstPaymentJalanforJalanH(0), DBException.UNKNOWN);
        }
        return entPaymentJalanforJalanH.getOID();
    }

    public long insertExc(Entity entity) throws Exception {
        return insertExc((PaymentJalanforJalanH) entity);
    }

    public static void resultToObject(ResultSet rs, PaymentJalanforJalanH entPaymentJalanforJalanH) {
        try {
            entPaymentJalanforJalanH.setOID(rs.getLong(PstPaymentJalanforJalanH.fieldNames[PstPaymentJalanforJalanH.FLD_PEMBAYARANID]));
            entPaymentJalanforJalanH.setIdBank(rs.getString(PstPaymentJalanforJalanH.fieldNames[PstPaymentJalanforJalanH.FLD_IDBANK]));
            entPaymentJalanforJalanH.setInstansi(rs.getString(PstPaymentJalanforJalanH.fieldNames[PstPaymentJalanforJalanH.FLD_INSTANSI]));
            entPaymentJalanforJalanH.setNoId(rs.getString(PstPaymentJalanforJalanH.fieldNames[PstPaymentJalanforJalanH.FLD_NOID]));
            entPaymentJalanforJalanH.setNama(rs.getString(PstPaymentJalanforJalanH.fieldNames[PstPaymentJalanforJalanH.FLD_NAMA]));
            entPaymentJalanforJalanH.setTagihan(rs.getDouble(PstPaymentJalanforJalanH.fieldNames[PstPaymentJalanforJalanH.FLD_TAGIHAN]));
            entPaymentJalanforJalanH.setKetTagihan(rs.getString(PstPaymentJalanforJalanH.fieldNames[PstPaymentJalanforJalanH.FLD_KETTAGIHAN]));
            entPaymentJalanforJalanH.setTagihanLain(rs.getDouble(PstPaymentJalanforJalanH.fieldNames[PstPaymentJalanforJalanH.FLD_TAGIHANLAIN]));
            entPaymentJalanforJalanH.setBiayaAdm(rs.getDouble(PstPaymentJalanforJalanH.fieldNames[PstPaymentJalanforJalanH.FLD_BIAYAADM]));
            entPaymentJalanforJalanH.setAlamat(rs.getString(PstPaymentJalanforJalanH.fieldNames[PstPaymentJalanforJalanH.FLD_ALAMAT]));
            entPaymentJalanforJalanH.setBulan(rs.getString(PstPaymentJalanforJalanH.fieldNames[PstPaymentJalanforJalanH.FLD_BULAN]));
            entPaymentJalanforJalanH.setTahun(rs.getString(PstPaymentJalanforJalanH.fieldNames[PstPaymentJalanforJalanH.FLD_TAHUN]));
            entPaymentJalanforJalanH.setPokok(rs.getDouble(PstPaymentJalanforJalanH.fieldNames[PstPaymentJalanforJalanH.FLD_POKOK]));
            entPaymentJalanforJalanH.setDenda(rs.getDouble(PstPaymentJalanforJalanH.fieldNames[PstPaymentJalanforJalanH.FLD_DENDA]));
            entPaymentJalanforJalanH.setNpwpd(rs.getString(PstPaymentJalanforJalanH.fieldNames[PstPaymentJalanforJalanH.FLD_NPWPD]));
            entPaymentJalanforJalanH.setValEntry(rs.getDouble(PstPaymentJalanforJalanH.fieldNames[PstPaymentJalanforJalanH.FLD_VALENTRY]));
            entPaymentJalanforJalanH.setTglTransaksi(rs.getDate(PstPaymentJalanforJalanH.fieldNames[PstPaymentJalanforJalanH.FLD_TGLTRANSAKSI]));
            entPaymentJalanforJalanH.setStatusBayar(rs.getInt(PstPaymentJalanforJalanH.fieldNames[PstPaymentJalanforJalanH.FLD_STATUSBAYAR]));
            entPaymentJalanforJalanH.setKdCab(rs.getString(PstPaymentJalanforJalanH.fieldNames[PstPaymentJalanforJalanH.FLD_KDCAB]));
            entPaymentJalanforJalanH.setKdUser(rs.getString(PstPaymentJalanforJalanH.fieldNames[PstPaymentJalanforJalanH.FLD_KDUSER]));
            entPaymentJalanforJalanH.setStatusReversal(rs.getInt(PstPaymentJalanforJalanH.fieldNames[PstPaymentJalanforJalanH.FLD_STATUSREVERSAL]));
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
            String sql = "SELECT * FROM " + TBL_PAYMENTPHRFORPHRH;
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
                PaymentJalanforJalanH entPaymentJalanforJalanH = new PaymentJalanforJalanH();
                resultToObject(rs, entPaymentJalanforJalanH);
                lists.add(entPaymentJalanforJalanH);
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

    public static boolean checkOID(long entPaymentJalanforJalanHId) {
        DBResultSet dbrs = null;
        boolean result = false;
        try {
            String sql = "SELECT * FROM " + TBL_PAYMENTPHRFORPHRH + " WHERE "
                    + PstPaymentJalanforJalanH.fieldNames[PstPaymentJalanforJalanH.FLD_PEMBAYARANID] + " = " + entPaymentJalanforJalanHId;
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
            String sql = "SELECT COUNT(" + PstPaymentJalanforJalanH.fieldNames[PstPaymentJalanforJalanH.FLD_PEMBAYARANID] + ") FROM " + TBL_PAYMENTPHRFORPHRH;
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
                    PaymentJalanforJalanH entPaymentJalanforJalanH = (PaymentJalanforJalanH) list.get(ls);
                    if (oid == entPaymentJalanforJalanH.getOID()) {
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
            String sql = "SELECT * FROM " + TBL_PAYMENTPHRFORPHRH;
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
                    + fieldNames[FLD_TGLTRANSAKSI]+" FROM " + TBL_PAYMENTPHRFORPHRH;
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
                entPaymentPhr.setJumlahBayar(rs.getDouble(PstPaymentJalanforJalanH.fieldNames[PstPaymentJalanforJalanH.FLD_TAGIHAN]));
                entPaymentPhr.setTanggal(rs.getDate(PstPaymentJalanforJalanH.fieldNames[PstPaymentJalanforJalanH.FLD_TGLTRANSAKSI]));
                entPaymentPhr.setPokok(rs.getDouble(PstPaymentJalanforJalanH.fieldNames[PstPaymentJalanforJalanH.FLD_POKOK]));
                entPaymentPhr.setDenda(rs.getDouble(PstPaymentJalanforJalanH.fieldNames[PstPaymentJalanforJalanH.FLD_DENDA]));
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
            String sql = " SELECT SUBSTR(NPWPD, 1, 1) NPWPD, SUM(POKOK) POKOK, SUM(DENDA) DENDA, SUM(TAGIHAN) JUMLAH FROM "+TBL_PAYMENTPHRFORPHRH;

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
    
    
   public static String noBuktiAkhir(String whereClause) {
        DBResultSet dbrs = null;
        String noBuktiAkhir = "";
        try {
            String sql = "SELECT " + PstPaymentJalanforJalanH.fieldNames[PstPaymentJalanforJalanH.FLD_IDBANK] + " FROM " + TBL_PAYMENTPHRFORPHRH;
            if (whereClause != null && whereClause.length() > 0) {
                sql = sql + " WHERE " + whereClause;
            }
            dbrs = DBHandler.execQueryResult(sql);
            ResultSet rs = dbrs.getResultSet();
            while (rs.next()) {
                noBuktiAkhir = rs.getString(1);
            }
            rs.close();
            return noBuktiAkhir;
        } catch (Exception e) {
            return noBuktiAkhir;
        } finally {
            DBResultSet.close(dbrs);
        }
    }
    //check payment
     public static Vector checkPayment(String whereClause) {
        Vector lists = new Vector();
        DBResultSet dbrs = null;
        try {
            String sql = "SELECT * FROM " + TBL_PAYMENTPHRFORPHRH;
            if (whereClause != null && whereClause.length() > 0) {
                sql = sql + " WHERE " + whereClause;
            } 
            dbrs = DBHandler.execQueryResult(sql);
            ResultSet rs = dbrs.getResultSet();
            while (rs.next()) {
                PaymentJalanforJalanH entPaymentJalanforJalanH = new PaymentJalanforJalanH();
                resultToObject(rs, entPaymentJalanforJalanH);
                lists.add(entPaymentJalanforJalanH);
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
