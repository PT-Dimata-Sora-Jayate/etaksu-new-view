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
import static com.dimata.dtaxintegration.entity.payment.PstPaymentAbtforAbtH.TBL_PAYMENTPHRFORPHRH;
import static com.dimata.dtaxintegration.entity.payment.PstPaymentAbtforAbtH.resultToObject;
import java.sql.*;
import com.dimata.util.lang.I_Language;
import com.dimata.qdep.db.*;
import com.dimata.qdep.entity.*;
import com.dimata.util.Command;
import java.util.Vector;

public class PstPaymentParkirforParkirH extends DBHandler implements I_DBInterface, I_DBType, I_PersintentExc, I_Language {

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

    public PstPaymentParkirforParkirH() {
    }

    public PstPaymentParkirforParkirH(int i) throws DBException {
        super(new PstPaymentParkirforParkirH());
    }

    public PstPaymentParkirforParkirH(String sOid) throws DBException {
        super(new PstPaymentParkirforParkirH(0));
        if (!locate(sOid)) {
            throw new DBException(this, DBException.RECORD_NOT_FOUND);
        } else {
            return;
        }
    }

    public PstPaymentParkirforParkirH(long lOid) throws DBException {
        super(new PstPaymentParkirforParkirH(0));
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
        return new PstPaymentParkirforParkirH().getClass().getName();
    }

    public static PaymentParkirforParkirH fetchExc(long oid) throws DBException {
        try {
            PaymentParkirforParkirH entPaymentParkirforParkirH = new PaymentParkirforParkirH();
            PstPaymentParkirforParkirH pstPaymentParkirforParkirH = new PstPaymentParkirforParkirH(oid);
            entPaymentParkirforParkirH.setOID(oid);
            entPaymentParkirforParkirH.setIdBank(pstPaymentParkirforParkirH.getString(FLD_IDBANK));
            entPaymentParkirforParkirH.setInstansi(pstPaymentParkirforParkirH.getString(FLD_INSTANSI));
            entPaymentParkirforParkirH.setNoId(pstPaymentParkirforParkirH.getString(FLD_NOID));
            entPaymentParkirforParkirH.setNama(pstPaymentParkirforParkirH.getString(FLD_NAMA));
            entPaymentParkirforParkirH.setTagihan(pstPaymentParkirforParkirH.getdouble(FLD_TAGIHAN));
            entPaymentParkirforParkirH.setKetTagihan(pstPaymentParkirforParkirH.getString(FLD_KETTAGIHAN));
            entPaymentParkirforParkirH.setTagihanLain(pstPaymentParkirforParkirH.getdouble(FLD_TAGIHANLAIN));
            entPaymentParkirforParkirH.setBiayaAdm(pstPaymentParkirforParkirH.getdouble(FLD_BIAYAADM));
            entPaymentParkirforParkirH.setAlamat(pstPaymentParkirforParkirH.getString(FLD_ALAMAT));
            entPaymentParkirforParkirH.setBulan(pstPaymentParkirforParkirH.getString(FLD_BULAN));
            entPaymentParkirforParkirH.setTahun(pstPaymentParkirforParkirH.getString(FLD_TAHUN));
            entPaymentParkirforParkirH.setPokok(pstPaymentParkirforParkirH.getdouble(FLD_POKOK));
            entPaymentParkirforParkirH.setDenda(pstPaymentParkirforParkirH.getdouble(FLD_DENDA));
            entPaymentParkirforParkirH.setNpwpd(pstPaymentParkirforParkirH.getString(FLD_NPWPD));
            entPaymentParkirforParkirH.setValEntry(pstPaymentParkirforParkirH.getdouble(FLD_VALENTRY));
            entPaymentParkirforParkirH.setTglTransaksi(pstPaymentParkirforParkirH.getDate(FLD_TGLTRANSAKSI));
            entPaymentParkirforParkirH.setStatusBayar(pstPaymentParkirforParkirH.getInt(FLD_STATUSBAYAR));
            entPaymentParkirforParkirH.setKdCab(pstPaymentParkirforParkirH.getString(FLD_KDCAB));
            entPaymentParkirforParkirH.setKdUser(pstPaymentParkirforParkirH.getString(FLD_KDUSER));
            entPaymentParkirforParkirH.setStatusReversal(pstPaymentParkirforParkirH.getInt(FLD_STATUSREVERSAL));
            
            entPaymentParkirforParkirH.setTagihanAdmin(pstPaymentParkirforParkirH.getdouble(FLD_BIAYA_ADMIN_PAJAK));
            entPaymentParkirforParkirH.setTglJatuhTemp(pstPaymentParkirforParkirH.getDate(FLD_JATUH_TEMPO));
            entPaymentParkirforParkirH.setWaktu(pstPaymentParkirforParkirH.getDate(FLD_WAKTU));
            
            return entPaymentParkirforParkirH;
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstPaymentParkirforParkirH(0), DBException.UNKNOWN);
        }
    }

    public long fetchExc(Entity entity) throws Exception {
        PaymentParkirforParkirH entPaymentParkirforParkirH = fetchExc(entity.getOID());
        entity = (Entity) entPaymentParkirforParkirH;
        return entPaymentParkirforParkirH.getOID();
    }

    public static synchronized long updateExc(PaymentParkirforParkirH entPaymentParkirforParkirH) throws DBException {
        try {
            if (entPaymentParkirforParkirH.getOID() != 0) {
                PstPaymentParkirforParkirH pstPaymentParkirforParkirH = new PstPaymentParkirforParkirH(entPaymentParkirforParkirH.getOID());
                pstPaymentParkirforParkirH.setString(FLD_IDBANK, entPaymentParkirforParkirH.getIdBank());
                pstPaymentParkirforParkirH.setString(FLD_INSTANSI, entPaymentParkirforParkirH.getInstansi());
                pstPaymentParkirforParkirH.setString(FLD_NOID, entPaymentParkirforParkirH.getNoId());
                pstPaymentParkirforParkirH.setString(FLD_NAMA, entPaymentParkirforParkirH.getNama());
                pstPaymentParkirforParkirH.setDouble(FLD_TAGIHAN, entPaymentParkirforParkirH.getTagihan());
                pstPaymentParkirforParkirH.setString(FLD_KETTAGIHAN, entPaymentParkirforParkirH.getKetTagihan());
                pstPaymentParkirforParkirH.setDouble(FLD_TAGIHANLAIN, entPaymentParkirforParkirH.getTagihanLain());
                pstPaymentParkirforParkirH.setDouble(FLD_BIAYAADM, entPaymentParkirforParkirH.getBiayaAdm());
                pstPaymentParkirforParkirH.setString(FLD_ALAMAT, entPaymentParkirforParkirH.getAlamat());
                pstPaymentParkirforParkirH.setString(FLD_BULAN, entPaymentParkirforParkirH.getBulan());
                pstPaymentParkirforParkirH.setString(FLD_TAHUN, entPaymentParkirforParkirH.getTahun());
                pstPaymentParkirforParkirH.setDouble(FLD_POKOK, entPaymentParkirforParkirH.getPokok());
                pstPaymentParkirforParkirH.setDouble(FLD_DENDA, entPaymentParkirforParkirH.getDenda());
                pstPaymentParkirforParkirH.setString(FLD_NPWPD, entPaymentParkirforParkirH.getNpwpd());
                pstPaymentParkirforParkirH.setDouble(FLD_VALENTRY, entPaymentParkirforParkirH.getValEntry());
                pstPaymentParkirforParkirH.setDate(FLD_TGLTRANSAKSI, entPaymentParkirforParkirH.getTglTransaksi());
                pstPaymentParkirforParkirH.setInt(FLD_STATUSBAYAR, entPaymentParkirforParkirH.getStatusBayar());
                pstPaymentParkirforParkirH.setString(FLD_KDCAB, entPaymentParkirforParkirH.getKdCab());
                pstPaymentParkirforParkirH.setString(FLD_KDUSER, entPaymentParkirforParkirH.getKdUser());
                pstPaymentParkirforParkirH.setInt(FLD_STATUSREVERSAL, entPaymentParkirforParkirH.getStatusReversal());
                
                pstPaymentParkirforParkirH.setDouble(FLD_BIAYA_ADMIN_PAJAK ,entPaymentParkirforParkirH.getTagihanAdmin());
                pstPaymentParkirforParkirH.setDate(FLD_JATUH_TEMPO ,entPaymentParkirforParkirH.getTglJatuhTemp());
                pstPaymentParkirforParkirH.setDate(FLD_WAKTU ,entPaymentParkirforParkirH.getWaktu());
                
                pstPaymentParkirforParkirH.update();
                return entPaymentParkirforParkirH.getOID();
            }
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstPaymentParkirforParkirH(0), DBException.UNKNOWN);
        }
        return 0;
    }

    public long updateExc(Entity entity) throws Exception {
        return updateExc((PaymentParkirforParkirH) entity);
    }

    public static synchronized long deleteExc(long oid) throws DBException {
        try {
            PstPaymentParkirforParkirH pstPaymentParkirforParkirH = new PstPaymentParkirforParkirH(oid);
            pstPaymentParkirforParkirH.delete();
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstPaymentParkirforParkirH(0), DBException.UNKNOWN);
        }
        return oid;
    }

    public long deleteExc(Entity entity) throws Exception {
        if (entity == null) {
            throw new DBException(this, DBException.RECORD_NOT_FOUND);
        }
        return deleteExc(entity.getOID());
    }

    public static synchronized long insertExc(PaymentParkirforParkirH entPaymentParkirforParkirH) throws DBException {
        try {
            PstPaymentParkirforParkirH pstPaymentParkirforParkirH = new PstPaymentParkirforParkirH(0);
            pstPaymentParkirforParkirH.setString(FLD_IDBANK, entPaymentParkirforParkirH.getIdBank());
            pstPaymentParkirforParkirH.setString(FLD_INSTANSI, entPaymentParkirforParkirH.getInstansi());
            pstPaymentParkirforParkirH.setString(FLD_NOID, entPaymentParkirforParkirH.getNoId());
            pstPaymentParkirforParkirH.setString(FLD_NAMA, entPaymentParkirforParkirH.getNama());
            pstPaymentParkirforParkirH.setDouble(FLD_TAGIHAN, entPaymentParkirforParkirH.getTagihan());
            pstPaymentParkirforParkirH.setString(FLD_KETTAGIHAN, entPaymentParkirforParkirH.getKetTagihan());
            pstPaymentParkirforParkirH.setDouble(FLD_TAGIHANLAIN, entPaymentParkirforParkirH.getTagihanLain());
            pstPaymentParkirforParkirH.setDouble(FLD_BIAYAADM, entPaymentParkirforParkirH.getBiayaAdm());
            pstPaymentParkirforParkirH.setString(FLD_ALAMAT, entPaymentParkirforParkirH.getAlamat());
            pstPaymentParkirforParkirH.setString(FLD_BULAN, entPaymentParkirforParkirH.getBulan());
            pstPaymentParkirforParkirH.setString(FLD_TAHUN, entPaymentParkirforParkirH.getTahun());
            pstPaymentParkirforParkirH.setDouble(FLD_POKOK, entPaymentParkirforParkirH.getPokok());
            pstPaymentParkirforParkirH.setDouble(FLD_DENDA, entPaymentParkirforParkirH.getDenda());
            pstPaymentParkirforParkirH.setString(FLD_NPWPD, entPaymentParkirforParkirH.getNpwpd());
            pstPaymentParkirforParkirH.setDouble(FLD_VALENTRY, entPaymentParkirforParkirH.getValEntry());
            pstPaymentParkirforParkirH.setDate(FLD_TGLTRANSAKSI, entPaymentParkirforParkirH.getTglTransaksi());
            pstPaymentParkirforParkirH.setInt(FLD_STATUSBAYAR, entPaymentParkirforParkirH.getStatusBayar());
            pstPaymentParkirforParkirH.setString(FLD_KDCAB, entPaymentParkirforParkirH.getKdCab());
            pstPaymentParkirforParkirH.setString(FLD_KDUSER, entPaymentParkirforParkirH.getKdUser());
            pstPaymentParkirforParkirH.setInt(FLD_STATUSREVERSAL, entPaymentParkirforParkirH.getStatusReversal());
            
            pstPaymentParkirforParkirH.setDouble(FLD_BIAYA_ADMIN_PAJAK ,entPaymentParkirforParkirH.getTagihanAdmin());
            pstPaymentParkirforParkirH.setDate(FLD_JATUH_TEMPO ,entPaymentParkirforParkirH.getTglJatuhTemp());
            pstPaymentParkirforParkirH.setDate(FLD_WAKTU ,entPaymentParkirforParkirH.getWaktu());
            pstPaymentParkirforParkirH.setString(FLD_JENIS_USAHA, entPaymentParkirforParkirH.getJenis_usaha());
            
            pstPaymentParkirforParkirH.insert();
            
            entPaymentParkirforParkirH.setOID(pstPaymentParkirforParkirH.getlong(FLD_PEMBAYARANID));
            
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstPaymentParkirforParkirH(0), DBException.UNKNOWN);
        }
        return entPaymentParkirforParkirH.getOID();
    }

    public long insertExc(Entity entity) throws Exception {
        return insertExc((PaymentParkirforParkirH) entity);
    }

    public static void resultToObject(ResultSet rs, PaymentParkirforParkirH entPaymentParkirforParkirH) {
        try {
            entPaymentParkirforParkirH.setOID(rs.getLong(PstPaymentParkirforParkirH.fieldNames[PstPaymentParkirforParkirH.FLD_PEMBAYARANID]));
            entPaymentParkirforParkirH.setIdBank(rs.getString(PstPaymentParkirforParkirH.fieldNames[PstPaymentParkirforParkirH.FLD_IDBANK]));
            entPaymentParkirforParkirH.setInstansi(rs.getString(PstPaymentParkirforParkirH.fieldNames[PstPaymentParkirforParkirH.FLD_INSTANSI]));
            entPaymentParkirforParkirH.setNoId(rs.getString(PstPaymentParkirforParkirH.fieldNames[PstPaymentParkirforParkirH.FLD_NOID]));
            entPaymentParkirforParkirH.setNama(rs.getString(PstPaymentParkirforParkirH.fieldNames[PstPaymentParkirforParkirH.FLD_NAMA]));
            entPaymentParkirforParkirH.setTagihan(rs.getDouble(PstPaymentParkirforParkirH.fieldNames[PstPaymentParkirforParkirH.FLD_TAGIHAN]));
            entPaymentParkirforParkirH.setKetTagihan(rs.getString(PstPaymentParkirforParkirH.fieldNames[PstPaymentParkirforParkirH.FLD_KETTAGIHAN]));
            entPaymentParkirforParkirH.setTagihanLain(rs.getDouble(PstPaymentParkirforParkirH.fieldNames[PstPaymentParkirforParkirH.FLD_TAGIHANLAIN]));
            entPaymentParkirforParkirH.setBiayaAdm(rs.getDouble(PstPaymentParkirforParkirH.fieldNames[PstPaymentParkirforParkirH.FLD_BIAYAADM]));
            entPaymentParkirforParkirH.setAlamat(rs.getString(PstPaymentParkirforParkirH.fieldNames[PstPaymentParkirforParkirH.FLD_ALAMAT]));
            entPaymentParkirforParkirH.setBulan(rs.getString(PstPaymentParkirforParkirH.fieldNames[PstPaymentParkirforParkirH.FLD_BULAN]));
            entPaymentParkirforParkirH.setTahun(rs.getString(PstPaymentParkirforParkirH.fieldNames[PstPaymentParkirforParkirH.FLD_TAHUN]));
            entPaymentParkirforParkirH.setPokok(rs.getDouble(PstPaymentParkirforParkirH.fieldNames[PstPaymentParkirforParkirH.FLD_POKOK]));
            entPaymentParkirforParkirH.setDenda(rs.getDouble(PstPaymentParkirforParkirH.fieldNames[PstPaymentParkirforParkirH.FLD_DENDA]));
            entPaymentParkirforParkirH.setNpwpd(rs.getString(PstPaymentParkirforParkirH.fieldNames[PstPaymentParkirforParkirH.FLD_NPWPD]));
            entPaymentParkirforParkirH.setValEntry(rs.getDouble(PstPaymentParkirforParkirH.fieldNames[PstPaymentParkirforParkirH.FLD_VALENTRY]));
            entPaymentParkirforParkirH.setTglTransaksi(rs.getDate(PstPaymentParkirforParkirH.fieldNames[PstPaymentParkirforParkirH.FLD_TGLTRANSAKSI]));
            entPaymentParkirforParkirH.setStatusBayar(rs.getInt(PstPaymentParkirforParkirH.fieldNames[PstPaymentParkirforParkirH.FLD_STATUSBAYAR]));
            entPaymentParkirforParkirH.setKdCab(rs.getString(PstPaymentParkirforParkirH.fieldNames[PstPaymentParkirforParkirH.FLD_KDCAB]));
            entPaymentParkirforParkirH.setKdUser(rs.getString(PstPaymentParkirforParkirH.fieldNames[PstPaymentParkirforParkirH.FLD_KDUSER]));
            entPaymentParkirforParkirH.setStatusReversal(rs.getInt(PstPaymentParkirforParkirH.fieldNames[PstPaymentParkirforParkirH.FLD_STATUSREVERSAL]));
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
                PaymentParkirforParkirH entPaymentParkirforParkirH = new PaymentParkirforParkirH();
                resultToObject(rs, entPaymentParkirforParkirH);
                lists.add(entPaymentParkirforParkirH);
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

    public static boolean checkOID(long entPaymentParkirforParkirHId) {
        DBResultSet dbrs = null;
        boolean result = false;
        try {
            String sql = "SELECT * FROM " + TBL_PAYMENTPHRFORPHRH + " WHERE "
                    + PstPaymentParkirforParkirH.fieldNames[PstPaymentParkirforParkirH.FLD_PEMBAYARANID] + " = " + entPaymentParkirforParkirHId;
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
            String sql = "SELECT COUNT(" + PstPaymentParkirforParkirH.fieldNames[PstPaymentParkirforParkirH.FLD_PEMBAYARANID] + ") FROM " + TBL_PAYMENTPHRFORPHRH;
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
                    PaymentParkirforParkirH entPaymentParkirforParkirH = (PaymentParkirforParkirH) list.get(ls);
                    if (oid == entPaymentParkirforParkirH.getOID()) {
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
                entPaymentPhr.setJumlahBayar(rs.getDouble(PstPaymentParkirforParkirH.fieldNames[PstPaymentParkirforParkirH.FLD_TAGIHAN]));
                entPaymentPhr.setTanggal(rs.getDate(PstPaymentParkirforParkirH.fieldNames[PstPaymentParkirforParkirH.FLD_TGLTRANSAKSI]));
                entPaymentPhr.setPokok(rs.getDouble(PstPaymentParkirforParkirH.fieldNames[PstPaymentParkirforParkirH.FLD_POKOK]));
                entPaymentPhr.setDenda(rs.getDouble(PstPaymentParkirforParkirH.fieldNames[PstPaymentParkirforParkirH.FLD_DENDA]));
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
            String sql = "SELECT " + PstPaymentParkirforParkirH.fieldNames[PstPaymentParkirforParkirH.FLD_IDBANK] + " FROM " + TBL_PAYMENTPHRFORPHRH;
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
                PaymentParkirforParkirH entParkirforParkirH = new PaymentParkirforParkirH();
                resultToObject(rs, entParkirforParkirH);
                lists.add(entParkirforParkirH);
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
