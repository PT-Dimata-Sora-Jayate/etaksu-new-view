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
import java.util.Vector;

public class PstPaymentAbtforAbtH extends DBHandler implements I_DBInterface, I_DBType, I_PersintentExc, I_Language {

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
    
    public static final int FLD_TYPE_BAYAR = 25;
    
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
        "WAKTU",
        "TYPE_BAYAR"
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
        TYPE_DATE,
        TYPE_STRING
    };

    public PstPaymentAbtforAbtH() {
    }

    public PstPaymentAbtforAbtH(int i) throws DBException {
        super(new PstPaymentAbtforAbtH());
    }

    public PstPaymentAbtforAbtH(String sOid) throws DBException {
        super(new PstPaymentAbtforAbtH(0));
        if (!locate(sOid)) {
            throw new DBException(this, DBException.RECORD_NOT_FOUND);
        } else {
            return;
        }
    }

    public PstPaymentAbtforAbtH(long lOid) throws DBException {
        super(new PstPaymentAbtforAbtH(0));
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
        return new PstPaymentAbtforAbtH().getClass().getName();
    }

    public static PaymentAbtforAbtH fetchExc(long oid) throws DBException {
        try {
            PaymentAbtforAbtH entPaymentAbtforAbtH = new PaymentAbtforAbtH();
            PstPaymentAbtforAbtH pstPaymentAbtforAbtH = new PstPaymentAbtforAbtH(oid);
            entPaymentAbtforAbtH.setOID(oid);
            entPaymentAbtforAbtH.setIdBank(pstPaymentAbtforAbtH.getString(FLD_IDBANK));
            entPaymentAbtforAbtH.setInstansi(pstPaymentAbtforAbtH.getString(FLD_INSTANSI));
            entPaymentAbtforAbtH.setNoId(pstPaymentAbtforAbtH.getString(FLD_NOID));
            entPaymentAbtforAbtH.setNama(pstPaymentAbtforAbtH.getString(FLD_NAMA));
            entPaymentAbtforAbtH.setTagihan(pstPaymentAbtforAbtH.getdouble(FLD_TAGIHAN));
            entPaymentAbtforAbtH.setKetTagihan(pstPaymentAbtforAbtH.getString(FLD_KETTAGIHAN));
            entPaymentAbtforAbtH.setTagihanLain(pstPaymentAbtforAbtH.getdouble(FLD_TAGIHANLAIN));
            entPaymentAbtforAbtH.setBiayaAdm(pstPaymentAbtforAbtH.getdouble(FLD_BIAYAADM));
            entPaymentAbtforAbtH.setAlamat(pstPaymentAbtforAbtH.getString(FLD_ALAMAT));
            entPaymentAbtforAbtH.setBulan(pstPaymentAbtforAbtH.getString(FLD_BULAN));
            entPaymentAbtforAbtH.setTahun(pstPaymentAbtforAbtH.getString(FLD_TAHUN));
            entPaymentAbtforAbtH.setPokok(pstPaymentAbtforAbtH.getdouble(FLD_POKOK));
            entPaymentAbtforAbtH.setDenda(pstPaymentAbtforAbtH.getdouble(FLD_DENDA));
            entPaymentAbtforAbtH.setNpwpd(pstPaymentAbtforAbtH.getString(FLD_NPWPD));
            entPaymentAbtforAbtH.setValEntry(pstPaymentAbtforAbtH.getdouble(FLD_VALENTRY));
            entPaymentAbtforAbtH.setTglTransaksi(pstPaymentAbtforAbtH.getDate(FLD_TGLTRANSAKSI));
            entPaymentAbtforAbtH.setStatusBayar(pstPaymentAbtforAbtH.getInt(FLD_STATUSBAYAR));
            entPaymentAbtforAbtH.setKdCab(pstPaymentAbtforAbtH.getString(FLD_KDCAB));
            entPaymentAbtforAbtH.setKdUser(pstPaymentAbtforAbtH.getString(FLD_KDUSER));
            entPaymentAbtforAbtH.setStatusReversal(pstPaymentAbtforAbtH.getInt(FLD_STATUSREVERSAL));
            
            entPaymentAbtforAbtH.setTagihanAdmin(pstPaymentAbtforAbtH.getdouble(FLD_BIAYA_ADMIN_PAJAK));
            entPaymentAbtforAbtH.setTglJatuhTemp(pstPaymentAbtforAbtH.getDate(FLD_JATUH_TEMPO));
            entPaymentAbtforAbtH.setWaktu(pstPaymentAbtforAbtH.getDate(FLD_WAKTU));
            
            return entPaymentAbtforAbtH;
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstPaymentAbtforAbtH(0), DBException.UNKNOWN);
        }
    }

    public long fetchExc(Entity entity) throws Exception {
        PaymentAbtforAbtH entPaymentAbtforAbtH = fetchExc(entity.getOID());
        entity = (Entity) entPaymentAbtforAbtH;
        return entPaymentAbtforAbtH.getOID();
    }

    public static synchronized long updateExc(PaymentAbtforAbtH entPaymentAbtforAbtH) throws DBException {
        try {
            if (entPaymentAbtforAbtH.getOID() != 0) {
                PstPaymentAbtforAbtH pstPaymentAbtforAbtH = new PstPaymentAbtforAbtH(entPaymentAbtforAbtH.getOID());
                pstPaymentAbtforAbtH.setString(FLD_IDBANK, entPaymentAbtforAbtH.getIdBank());
                pstPaymentAbtforAbtH.setString(FLD_INSTANSI, entPaymentAbtforAbtH.getInstansi());
                pstPaymentAbtforAbtH.setString(FLD_NOID, entPaymentAbtforAbtH.getNoId());
                pstPaymentAbtforAbtH.setString(FLD_NAMA, entPaymentAbtforAbtH.getNama());
                pstPaymentAbtforAbtH.setDouble(FLD_TAGIHAN, entPaymentAbtforAbtH.getTagihan());
                pstPaymentAbtforAbtH.setString(FLD_KETTAGIHAN, entPaymentAbtforAbtH.getKetTagihan());
                pstPaymentAbtforAbtH.setDouble(FLD_TAGIHANLAIN, entPaymentAbtforAbtH.getTagihanLain());
                pstPaymentAbtforAbtH.setDouble(FLD_BIAYAADM, entPaymentAbtforAbtH.getBiayaAdm());
                pstPaymentAbtforAbtH.setString(FLD_ALAMAT, entPaymentAbtforAbtH.getAlamat());
                pstPaymentAbtforAbtH.setString(FLD_BULAN, entPaymentAbtforAbtH.getBulan());
                pstPaymentAbtforAbtH.setString(FLD_TAHUN, entPaymentAbtforAbtH.getTahun());
                pstPaymentAbtforAbtH.setDouble(FLD_POKOK, entPaymentAbtforAbtH.getPokok());
                pstPaymentAbtforAbtH.setDouble(FLD_DENDA, entPaymentAbtforAbtH.getDenda());
                pstPaymentAbtforAbtH.setString(FLD_NPWPD, entPaymentAbtforAbtH.getNpwpd());
                pstPaymentAbtforAbtH.setDouble(FLD_VALENTRY, entPaymentAbtforAbtH.getValEntry());
                pstPaymentAbtforAbtH.setDate(FLD_TGLTRANSAKSI, entPaymentAbtforAbtH.getTglTransaksi());
                pstPaymentAbtforAbtH.setInt(FLD_STATUSBAYAR, entPaymentAbtforAbtH.getStatusBayar());
                pstPaymentAbtforAbtH.setString(FLD_KDCAB, entPaymentAbtforAbtH.getKdCab());
                pstPaymentAbtforAbtH.setString(FLD_KDUSER, entPaymentAbtforAbtH.getKdUser());
                pstPaymentAbtforAbtH.setInt(FLD_STATUSREVERSAL, entPaymentAbtforAbtH.getStatusReversal());
                
                pstPaymentAbtforAbtH.setDouble(FLD_BIAYA_ADMIN_PAJAK ,entPaymentAbtforAbtH.getTagihanAdmin());
                pstPaymentAbtforAbtH.setDate(FLD_JATUH_TEMPO ,entPaymentAbtforAbtH.getTglJatuhTemp());
                pstPaymentAbtforAbtH.setDate(FLD_WAKTU ,entPaymentAbtforAbtH.getWaktu());
                pstPaymentAbtforAbtH.setString(FLD_JENIS_USAHA, entPaymentAbtforAbtH.getJenis_usaha());
                
                pstPaymentAbtforAbtH.update();
                return entPaymentAbtforAbtH.getOID();
            }
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstPaymentAbtforAbtH(0), DBException.UNKNOWN);
        }
        return 0;
    }

    public long updateExc(Entity entity) throws Exception {
        return updateExc((PaymentAbtforAbtH) entity);
    }

    public static synchronized long deleteExc(long oid) throws DBException {
        try {
            PstPaymentAbtforAbtH pstPaymentAbtforAbtH = new PstPaymentAbtforAbtH(oid);
            pstPaymentAbtforAbtH.delete();
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstPaymentAbtforAbtH(0), DBException.UNKNOWN);
        }
        return oid;
    }

    public long deleteExc(Entity entity) throws Exception {
        if (entity == null) {
            throw new DBException(this, DBException.RECORD_NOT_FOUND);
        }
        return deleteExc(entity.getOID());
    }

    public static synchronized long insertExc(PaymentAbtforAbtH entPaymentAbtforAbtH) throws DBException {
        try {
            PstPaymentAbtforAbtH pstPaymentAbtforAbtH = new PstPaymentAbtforAbtH(0);
            pstPaymentAbtforAbtH.setString(FLD_IDBANK, entPaymentAbtforAbtH.getIdBank());
            pstPaymentAbtforAbtH.setString(FLD_INSTANSI, entPaymentAbtforAbtH.getInstansi());
            pstPaymentAbtforAbtH.setString(FLD_NOID, entPaymentAbtforAbtH.getNoId());
            pstPaymentAbtforAbtH.setString(FLD_NAMA, entPaymentAbtforAbtH.getNama());
            pstPaymentAbtforAbtH.setDouble(FLD_TAGIHAN, entPaymentAbtforAbtH.getTagihan());
            pstPaymentAbtforAbtH.setString(FLD_KETTAGIHAN, entPaymentAbtforAbtH.getKetTagihan());
            pstPaymentAbtforAbtH.setDouble(FLD_TAGIHANLAIN, entPaymentAbtforAbtH.getTagihanLain());
            pstPaymentAbtforAbtH.setDouble(FLD_BIAYAADM, entPaymentAbtforAbtH.getBiayaAdm());
            pstPaymentAbtforAbtH.setString(FLD_ALAMAT, entPaymentAbtforAbtH.getAlamat());
            pstPaymentAbtforAbtH.setString(FLD_BULAN, entPaymentAbtforAbtH.getBulan());
            pstPaymentAbtforAbtH.setString(FLD_TAHUN, entPaymentAbtforAbtH.getTahun());
            pstPaymentAbtforAbtH.setDouble(FLD_POKOK, entPaymentAbtforAbtH.getPokok());
            pstPaymentAbtforAbtH.setDouble(FLD_DENDA, entPaymentAbtforAbtH.getDenda());
            pstPaymentAbtforAbtH.setString(FLD_NPWPD, entPaymentAbtforAbtH.getNpwpd());
            pstPaymentAbtforAbtH.setDouble(FLD_VALENTRY, entPaymentAbtforAbtH.getValEntry());
            pstPaymentAbtforAbtH.setDate(FLD_TGLTRANSAKSI, entPaymentAbtforAbtH.getTglTransaksi());
            pstPaymentAbtforAbtH.setInt(FLD_STATUSBAYAR, entPaymentAbtforAbtH.getStatusBayar());
            pstPaymentAbtforAbtH.setString(FLD_KDCAB, entPaymentAbtforAbtH.getKdCab());
            pstPaymentAbtforAbtH.setString(FLD_KDUSER, entPaymentAbtforAbtH.getKdUser());
            pstPaymentAbtforAbtH.setInt(FLD_STATUSREVERSAL, entPaymentAbtforAbtH.getStatusReversal());
            
            pstPaymentAbtforAbtH.setDouble(FLD_BIAYA_ADMIN_PAJAK ,entPaymentAbtforAbtH.getTagihanAdmin());
            pstPaymentAbtforAbtH.setDate(FLD_JATUH_TEMPO ,entPaymentAbtforAbtH.getTglJatuhTemp());
            pstPaymentAbtforAbtH.setDate(FLD_WAKTU ,entPaymentAbtforAbtH.getWaktu());
            pstPaymentAbtforAbtH.setString(FLD_JENIS_USAHA, entPaymentAbtforAbtH.getJenis_usaha());
            
            pstPaymentAbtforAbtH.insert();
            
            entPaymentAbtforAbtH.setOID(pstPaymentAbtforAbtH.getlong(FLD_PEMBAYARANID));
            
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstPaymentAbtforAbtH(0), DBException.UNKNOWN);
        }
        return entPaymentAbtforAbtH.getOID();
    }
    
    /***
     * manambah pembayaran secara manual
     * @param entPaymentAbtforAbtH
     * @return
     * @throws DBException 
     */
    public static synchronized long insertExcManualPay(PaymentAbtforAbtH entPaymentAbtforAbtH) throws DBException {
        try {
            PstPaymentAbtforAbtH pstPaymentAbtforAbtH = new PstPaymentAbtforAbtH(0);
            pstPaymentAbtforAbtH.setString(FLD_IDBANK, entPaymentAbtforAbtH.getIdBank());
            pstPaymentAbtforAbtH.setString(FLD_INSTANSI, entPaymentAbtforAbtH.getInstansi());
            pstPaymentAbtforAbtH.setString(FLD_NOID, entPaymentAbtforAbtH.getNoId());
            pstPaymentAbtforAbtH.setString(FLD_NAMA, entPaymentAbtforAbtH.getNama());
            pstPaymentAbtforAbtH.setDouble(FLD_TAGIHAN, entPaymentAbtforAbtH.getTagihan());
            pstPaymentAbtforAbtH.setString(FLD_KETTAGIHAN, entPaymentAbtforAbtH.getKetTagihan());
            pstPaymentAbtforAbtH.setDouble(FLD_TAGIHANLAIN, entPaymentAbtforAbtH.getTagihanLain());
            pstPaymentAbtforAbtH.setDouble(FLD_BIAYAADM, entPaymentAbtforAbtH.getBiayaAdm());
            pstPaymentAbtforAbtH.setString(FLD_ALAMAT, entPaymentAbtforAbtH.getAlamat());
            pstPaymentAbtforAbtH.setString(FLD_BULAN, entPaymentAbtforAbtH.getBulan());
            pstPaymentAbtforAbtH.setString(FLD_TAHUN, entPaymentAbtforAbtH.getTahun());
            pstPaymentAbtforAbtH.setDouble(FLD_POKOK, entPaymentAbtforAbtH.getPokok());
            pstPaymentAbtforAbtH.setDouble(FLD_DENDA, entPaymentAbtforAbtH.getDenda());
            pstPaymentAbtforAbtH.setString(FLD_NPWPD, entPaymentAbtforAbtH.getNpwpd());
            pstPaymentAbtforAbtH.setDouble(FLD_VALENTRY, entPaymentAbtforAbtH.getValEntry());
            pstPaymentAbtforAbtH.setDate(FLD_TGLTRANSAKSI, entPaymentAbtforAbtH.getTglTransaksi());
            pstPaymentAbtforAbtH.setInt(FLD_STATUSBAYAR, entPaymentAbtforAbtH.getStatusBayar());
            pstPaymentAbtforAbtH.setString(FLD_KDCAB, entPaymentAbtforAbtH.getKdCab());
            pstPaymentAbtforAbtH.setString(FLD_KDUSER, entPaymentAbtforAbtH.getKdUser());
            pstPaymentAbtforAbtH.setInt(FLD_STATUSREVERSAL, entPaymentAbtforAbtH.getStatusReversal());
            
            pstPaymentAbtforAbtH.setDouble(FLD_BIAYA_ADMIN_PAJAK ,entPaymentAbtforAbtH.getTagihanAdmin());
            pstPaymentAbtforAbtH.setDate(FLD_JATUH_TEMPO ,entPaymentAbtforAbtH.getTglJatuhTemp());
            pstPaymentAbtforAbtH.setDate(FLD_WAKTU ,entPaymentAbtforAbtH.getWaktu());
            pstPaymentAbtforAbtH.setString(FLD_JENIS_USAHA, entPaymentAbtforAbtH.getJenis_usaha());
            
            pstPaymentAbtforAbtH.setString(FLD_TYPE_BAYAR, entPaymentAbtforAbtH.getType_Bayar());
            pstPaymentAbtforAbtH.insert();
            
            entPaymentAbtforAbtH.setOID(pstPaymentAbtforAbtH.getlong(FLD_PEMBAYARANID));
            
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstPaymentAbtforAbtH(0), DBException.UNKNOWN);
        }
        return entPaymentAbtforAbtH.getOID();
    }
    
    public long insertExc(Entity entity) throws Exception {
        return insertExc((PaymentAbtforAbtH) entity);
    }

    public static void resultToObject(ResultSet rs, PaymentAbtforAbtH entPaymentAbtforAbtH) {
        try {
            entPaymentAbtforAbtH.setOID(rs.getLong(PstPaymentAbtforAbtH.fieldNames[PstPaymentAbtforAbtH.FLD_PEMBAYARANID]));
            entPaymentAbtforAbtH.setIdBank(rs.getString(PstPaymentAbtforAbtH.fieldNames[PstPaymentAbtforAbtH.FLD_IDBANK]));
            entPaymentAbtforAbtH.setInstansi(rs.getString(PstPaymentAbtforAbtH.fieldNames[PstPaymentAbtforAbtH.FLD_INSTANSI]));
            entPaymentAbtforAbtH.setNoId(rs.getString(PstPaymentAbtforAbtH.fieldNames[PstPaymentAbtforAbtH.FLD_NOID]));
            entPaymentAbtforAbtH.setNama(rs.getString(PstPaymentAbtforAbtH.fieldNames[PstPaymentAbtforAbtH.FLD_NAMA]));
            entPaymentAbtforAbtH.setTagihan(rs.getDouble(PstPaymentAbtforAbtH.fieldNames[PstPaymentAbtforAbtH.FLD_TAGIHAN]));
            entPaymentAbtforAbtH.setKetTagihan(rs.getString(PstPaymentAbtforAbtH.fieldNames[PstPaymentAbtforAbtH.FLD_KETTAGIHAN]));
            entPaymentAbtforAbtH.setTagihanLain(rs.getDouble(PstPaymentAbtforAbtH.fieldNames[PstPaymentAbtforAbtH.FLD_TAGIHANLAIN]));
            entPaymentAbtforAbtH.setBiayaAdm(rs.getDouble(PstPaymentAbtforAbtH.fieldNames[PstPaymentAbtforAbtH.FLD_BIAYAADM]));
            entPaymentAbtforAbtH.setAlamat(rs.getString(PstPaymentAbtforAbtH.fieldNames[PstPaymentAbtforAbtH.FLD_ALAMAT]));
            entPaymentAbtforAbtH.setBulan(rs.getString(PstPaymentAbtforAbtH.fieldNames[PstPaymentAbtforAbtH.FLD_BULAN]));
            entPaymentAbtforAbtH.setTahun(rs.getString(PstPaymentAbtforAbtH.fieldNames[PstPaymentAbtforAbtH.FLD_TAHUN]));
            entPaymentAbtforAbtH.setPokok(rs.getDouble(PstPaymentAbtforAbtH.fieldNames[PstPaymentAbtforAbtH.FLD_POKOK]));
            entPaymentAbtforAbtH.setDenda(rs.getDouble(PstPaymentAbtforAbtH.fieldNames[PstPaymentAbtforAbtH.FLD_DENDA]));
            entPaymentAbtforAbtH.setNpwpd(rs.getString(PstPaymentAbtforAbtH.fieldNames[PstPaymentAbtforAbtH.FLD_NPWPD]));
            entPaymentAbtforAbtH.setValEntry(rs.getDouble(PstPaymentAbtforAbtH.fieldNames[PstPaymentAbtforAbtH.FLD_VALENTRY]));
            entPaymentAbtforAbtH.setTglTransaksi(rs.getDate(PstPaymentAbtforAbtH.fieldNames[PstPaymentAbtforAbtH.FLD_TGLTRANSAKSI]));
            entPaymentAbtforAbtH.setStatusBayar(rs.getInt(PstPaymentAbtforAbtH.fieldNames[PstPaymentAbtforAbtH.FLD_STATUSBAYAR]));
            entPaymentAbtforAbtH.setKdCab(rs.getString(PstPaymentAbtforAbtH.fieldNames[PstPaymentAbtforAbtH.FLD_KDCAB]));
            entPaymentAbtforAbtH.setKdUser(rs.getString(PstPaymentAbtforAbtH.fieldNames[PstPaymentAbtforAbtH.FLD_KDUSER]));
            entPaymentAbtforAbtH.setStatusReversal(rs.getInt(PstPaymentAbtforAbtH.fieldNames[PstPaymentAbtforAbtH.FLD_STATUSREVERSAL]));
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
                PaymentAbtforAbtH entPaymentAbtforAbtH = new PaymentAbtforAbtH();
                resultToObject(rs, entPaymentAbtforAbtH);
                lists.add(entPaymentAbtforAbtH);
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

    public static boolean checkOID(long entPaymentAbtforAbtHId) {
        DBResultSet dbrs = null;
        boolean result = false;
        try {
            String sql = "SELECT * FROM " + TBL_PAYMENTPHRFORPHRH + " WHERE "
                    + PstPaymentAbtforAbtH.fieldNames[PstPaymentAbtforAbtH.FLD_PEMBAYARANID] + " = " + entPaymentAbtforAbtHId;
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
            String sql = "SELECT COUNT(" + PstPaymentAbtforAbtH.fieldNames[PstPaymentAbtforAbtH.FLD_PEMBAYARANID] + ") FROM " + TBL_PAYMENTPHRFORPHRH;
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
                    PaymentAbtforAbtH entPaymentAbtforAbtH = (PaymentAbtforAbtH) list.get(ls);
                    if (oid == entPaymentAbtforAbtH.getOID()) {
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
                entPaymentPhr.setJumlahBayar(rs.getDouble(PstPaymentAbtforAbtH.fieldNames[PstPaymentAbtforAbtH.FLD_TAGIHAN]));
                entPaymentPhr.setTanggal(rs.getDate(PstPaymentAbtforAbtH.fieldNames[PstPaymentAbtforAbtH.FLD_TGLTRANSAKSI]));
                entPaymentPhr.setPokok(rs.getDouble(PstPaymentAbtforAbtH.fieldNames[PstPaymentAbtforAbtH.FLD_POKOK]));
                entPaymentPhr.setDenda(rs.getDouble(PstPaymentAbtforAbtH.fieldNames[PstPaymentAbtforAbtH.FLD_DENDA]));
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
            String sql = "SELECT " + PstPaymentAbtforAbtH.fieldNames[PstPaymentAbtforAbtH.FLD_IDBANK] + " FROM " + TBL_PAYMENTPHRFORPHRH;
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
                PaymentAbtforAbtH entPaymentAbtforAbtH = new PaymentAbtforAbtH();
                resultToObject(rs, entPaymentAbtforAbtH);
                lists.add(entPaymentAbtforAbtH);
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
