/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.dimata.dtaxintegration.entity.payment;

/**
 *
 * @author DPPKA Klungkung
 */

import java.sql.*;
import com.dimata.util.lang.I_Language;
import com.dimata.qdep.db.*;
import com.dimata.qdep.entity.*;
import com.dimata.util.Command;
import java.util.Vector;

public class PstPaymentParkirAll extends DBHandler implements I_DBInterface, I_DBType, I_PersintentExc, I_Language {

    public static final String TBL_PAYMENTPHR = "PEMBAYARAN_SIMPATDA_BANK_ALL";
    public static final int FLD_PAYMENTID = 0;
    public static final int FLD_NPWD = 1;
    public static final int FLD_MASAPAJAK = 2;
    public static final int FLD_TAHUNPAJAK = 3;
    public static final int FLD_JUMLAHBAYAR = 4;
    public static final int FLD_NAMA = 5;
    public static final int FLD_BIAYAADMINISTRASI = 6;
    public static final int FLD_TANGGAL = 7;
    public static final int FLD_IDPAYMENT = 8;
    public static final int FLD_STATUS = 9;
    public static final int FLD_POKOK = 10;
    public static final int FLD_DENDA = 11;
    public static final int FLD_TGL_REKAM = 12;
    public static final int FLD_ID_REKAM = 13;
    public static final int FLD_ID_KEY = 14;
    public static String[] fieldNames = {
        "ID_PHR",
        "NPWPD",
        "MASA_PAJAK",
        "TAHUN_PAJAK",
        "JUMLAH",
        "NAMA_PENYETOR",
        "BIAYA_ADMINISTRASI",
        "TGL_SSPD",
        "ID_PAYMENT_BANK",
        "STATUS_REVERSAL",
        "POKOK",
        "DENDA",
        "TGL_REKAM",
        "ID_REKAM",
        "ID_KEY"
    };
    public static int[] fieldTypes = {
        TYPE_LONG + TYPE_PK + TYPE_ID,
        TYPE_STRING,
        TYPE_STRING,
        TYPE_STRING,
        TYPE_FLOAT,
        TYPE_STRING,
        TYPE_FLOAT,
        TYPE_DATE,
        TYPE_STRING,
        TYPE_STRING,
        TYPE_FLOAT,
        TYPE_FLOAT,
        TYPE_DATE,
        TYPE_STRING,
        TYPE_STRING
    };

    public PstPaymentParkirAll() {
    }

    public PstPaymentParkirAll(int i) throws DBException {
        super(new PstPaymentParkirAll());
    }

    public PstPaymentParkirAll(String sOid) throws DBException {
        super(new PstPaymentParkirAll(0));
        if (!locate(sOid)) {
            throw new DBException(this, DBException.RECORD_NOT_FOUND);
        } else {
            return;
        }
    }

    public PstPaymentParkirAll(long lOid) throws DBException {
        super(new PstPaymentParkirAll(0));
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
        return TBL_PAYMENTPHR;
    }

    public String[] getFieldNames() {
        return fieldNames;
    }

    public int[] getFieldTypes() {
        return fieldTypes;
    }

    public String getPersistentName() {
        return new PstPaymentParkir().getClass().getName();
    }

    public static PaymentParkir fetchExc(long oid) throws DBException {
        try {
            PaymentParkir entPaymentParkir = new PaymentParkir();
            PstPaymentParkir pstPaymentParkir = new PstPaymentParkir(oid);
            entPaymentParkir.setOID(oid);
            entPaymentParkir.setNpwpd(pstPaymentParkir.getString(FLD_NPWD));
            entPaymentParkir.setMasaPajak(pstPaymentParkir.getString(FLD_MASAPAJAK));
            entPaymentParkir.setTahunPajak(pstPaymentParkir.getString(FLD_TAHUNPAJAK));
            entPaymentParkir.setJumlahBayar(pstPaymentParkir.getdouble(FLD_JUMLAHBAYAR));
            entPaymentParkir.setNama(pstPaymentParkir.getString(FLD_NAMA));
            entPaymentParkir.setBiayaAdministrasi(pstPaymentParkir.getdouble(FLD_BIAYAADMINISTRASI));
            entPaymentParkir.setTanggal(pstPaymentParkir.getDate(FLD_TANGGAL));
            entPaymentParkir.setIdPayment(pstPaymentParkir.getString(FLD_IDPAYMENT));
            entPaymentParkir.setStatus(pstPaymentParkir.getString(FLD_STATUS));
            
            entPaymentParkir.setDenda(pstPaymentParkir.getdouble(FLD_DENDA));
            entPaymentParkir.setPokok(pstPaymentParkir.getdouble(FLD_POKOK));
            entPaymentParkir.setTglRekam(pstPaymentParkir.getDate(FLD_TGL_REKAM));
            entPaymentParkir.setIdRekam(pstPaymentParkir.getString(FLD_ID_REKAM));
            entPaymentParkir.setIdKey(pstPaymentParkir.getString(FLD_ID_KEY));
            
            return entPaymentParkir;
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstPaymentParkir(0), DBException.UNKNOWN);
        }
    }

    public long fetchExc(Entity entity) throws Exception {
        PaymentParkir entPaymentParkir = fetchExc(entity.getOID());
        entity = (Entity) entPaymentParkir;
        return entPaymentParkir.getOID();
    }

    public static synchronized long updateExc(PaymentParkir entPaymentParkir) throws DBException {
        try {
            if (entPaymentParkir.getOID() != 0) {
                PstPaymentParkirAll pstPaymentParkir = new PstPaymentParkirAll(entPaymentParkir.getOID());
                //pstPaymentParkir.setString(FLD_NOSSPD, entPaymentParkir.getNoSspd());
                pstPaymentParkir.setString(FLD_NPWD, entPaymentParkir.getNpwpd());
                pstPaymentParkir.setString(FLD_MASAPAJAK, entPaymentParkir.getMasaPajak());
                pstPaymentParkir.setString(FLD_TAHUNPAJAK, entPaymentParkir.getTahunPajak());
                pstPaymentParkir.setDouble(FLD_JUMLAHBAYAR, entPaymentParkir.getJumlahBayar());
                pstPaymentParkir.setString(FLD_NAMA, entPaymentParkir.getNama());
                pstPaymentParkir.setDouble(FLD_BIAYAADMINISTRASI, entPaymentParkir.getBiayaAdministrasi());
                pstPaymentParkir.setDate(FLD_TANGGAL, entPaymentParkir.getTanggal());
                pstPaymentParkir.setString(FLD_IDPAYMENT, entPaymentParkir.getIdPayment());
                pstPaymentParkir.setString(FLD_STATUS, entPaymentParkir.getStatus());
                
                pstPaymentParkir.setDouble(FLD_POKOK, entPaymentParkir.getPokok());
                pstPaymentParkir.setDouble(FLD_DENDA, entPaymentParkir.getDenda());
                pstPaymentParkir.setString(FLD_ID_REKAM, entPaymentParkir.getIdRekam());
                pstPaymentParkir.setDate(FLD_TGL_REKAM, entPaymentParkir.getTglRekam());
                pstPaymentParkir.setString(FLD_ID_KEY, entPaymentParkir.getIdKey());
                
                pstPaymentParkir.update();
                return entPaymentParkir.getOID();
            }
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstPaymentParkirAll(0), DBException.UNKNOWN);
        }
        return 0;
    }

    public long updateExc(Entity entity) throws Exception {
        return updateExc((PaymentParkir) entity);
    }

    public static synchronized long deleteExc(long oid) throws DBException {
        try {
            PstPaymentParkirAll pstPaymentParkir = new PstPaymentParkirAll(oid);
            pstPaymentParkir.delete();
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstPaymentParkirAll(0), DBException.UNKNOWN);
        }
        return oid;
    }

    public long deleteExc(Entity entity) throws Exception {
        if (entity == null) {
            throw new DBException(this, DBException.RECORD_NOT_FOUND);
        }
        return deleteExc(entity.getOID());
    }

    public static synchronized long insertExc(PaymentParkir entPaymentParkir) throws DBException {
        try {
            PstPaymentParkirAll pstPaymentParkir = new PstPaymentParkirAll(0);
            //pstPaymentParkir.setString(FLD_NOSSPD, entPaymentParkir.getNoSspd());
            pstPaymentParkir.setString(FLD_NPWD, entPaymentParkir.getNpwpd());
            pstPaymentParkir.setString(FLD_MASAPAJAK, entPaymentParkir.getMasaPajak());
            pstPaymentParkir.setString(FLD_TAHUNPAJAK, entPaymentParkir.getTahunPajak());
            pstPaymentParkir.setDouble(FLD_JUMLAHBAYAR, entPaymentParkir.getJumlahBayar());
            pstPaymentParkir.setString(FLD_NAMA, entPaymentParkir.getNama());
            pstPaymentParkir.setDouble(FLD_BIAYAADMINISTRASI, entPaymentParkir.getBiayaAdministrasi());
            pstPaymentParkir.setDate(FLD_TANGGAL, entPaymentParkir.getTanggal());
            pstPaymentParkir.setString(FLD_IDPAYMENT, entPaymentParkir.getIdPayment());
            pstPaymentParkir.setString(FLD_STATUS, entPaymentParkir.getStatus());
            
            //pstPaymentParkir.setString(FLD_BULAN, entPaymentParkir.getBulan());
            
            pstPaymentParkir.setDouble(FLD_POKOK, entPaymentParkir.getPokok());
            pstPaymentParkir.setDouble(FLD_DENDA, entPaymentParkir.getDenda());
            pstPaymentParkir.setString(FLD_ID_REKAM, entPaymentParkir.getIdRekam());
            pstPaymentParkir.setDate(FLD_TGL_REKAM, entPaymentParkir.getTglRekam());
            pstPaymentParkir.setString(FLD_ID_KEY, entPaymentParkir.getIdKey());
            pstPaymentParkir.insert();
            entPaymentParkir.setOID(pstPaymentParkir.getlong(FLD_PAYMENTID));
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstPaymentParkirAll(0), DBException.UNKNOWN);
        }
        return entPaymentParkir.getOID();
    }

    public long insertExc(Entity entity) throws Exception {
        return insertExc((PaymentParkir) entity);
    }

    public static void resultToObject(ResultSet rs, PaymentParkir entPaymentParkir) {
        try {
            entPaymentParkir.setOID(rs.getLong(PstPaymentParkirAll.fieldNames[PstPaymentParkirAll.FLD_PAYMENTID]));
            entPaymentParkir.setNpwpd(rs.getString(PstPaymentParkirAll.fieldNames[PstPaymentParkirAll.FLD_NPWD]));
            entPaymentParkir.setMasaPajak(rs.getString(PstPaymentParkirAll.fieldNames[PstPaymentParkirAll.FLD_MASAPAJAK]));
            entPaymentParkir.setTahunPajak(rs.getString(PstPaymentParkirAll.fieldNames[PstPaymentParkirAll.FLD_TAHUNPAJAK]));
            entPaymentParkir.setJumlahBayar(rs.getDouble(PstPaymentParkirAll.fieldNames[PstPaymentParkirAll.FLD_JUMLAHBAYAR]));
            entPaymentParkir.setNama(rs.getString(PstPaymentParkirAll.fieldNames[PstPaymentParkirAll.FLD_NAMA]));
            entPaymentParkir.setBiayaAdministrasi(rs.getDouble(PstPaymentParkirAll.fieldNames[PstPaymentParkirAll.FLD_BIAYAADMINISTRASI]));
            entPaymentParkir.setTanggal(rs.getDate(PstPaymentParkirAll.fieldNames[PstPaymentParkirAll.FLD_TANGGAL]));
            entPaymentParkir.setIdPayment(rs.getString(PstPaymentParkirAll.fieldNames[PstPaymentParkirAll.FLD_IDPAYMENT]));
            entPaymentParkir.setStatus(rs.getString(PstPaymentParkirAll.fieldNames[PstPaymentParkirAll.FLD_STATUS]));
            
            //entPaymentParkir.setBulan(rs.getString(PstPaymentParkirAll.fieldNames[PstPaymentParkirAll.FLD_BULAN]));
            entPaymentParkir.setPokok(rs.getDouble(PstPaymentParkirAll.fieldNames[PstPaymentParkirAll.FLD_POKOK]));
            entPaymentParkir.setDenda(rs.getDouble(PstPaymentParkirAll.fieldNames[PstPaymentParkirAll.FLD_DENDA]));
            entPaymentParkir.setTglRekam(rs.getDate(PstPaymentParkirAll.fieldNames[PstPaymentParkirAll.FLD_TGL_REKAM]));
            entPaymentParkir.setIdRekam(rs.getString(PstPaymentParkirAll.fieldNames[PstPaymentParkirAll.FLD_ID_REKAM]));
            entPaymentParkir.setIdKey(rs.getString(PstPaymentParkirAll.fieldNames[PstPaymentParkirAll.FLD_ID_KEY]));
            
        } catch (Exception e) {
        }
    }
    
    
    public static void resultToObjectJoin(ResultSet rs, PaymentParkir entPaymentParkir) {
        try {
            entPaymentParkir.setOID(rs.getLong(PstPaymentParkirAll.fieldNames[PstPaymentParkirAll.FLD_PAYMENTID]));
            entPaymentParkir.setNpwpd(rs.getString(PstPaymentParkirAll.fieldNames[PstPaymentParkirAll.FLD_NPWD]));
            entPaymentParkir.setMasaPajak(rs.getString(PstPaymentParkirAll.fieldNames[PstPaymentParkirAll.FLD_MASAPAJAK]));
            entPaymentParkir.setTahunPajak(rs.getString(PstPaymentParkirAll.fieldNames[PstPaymentParkirAll.FLD_TAHUNPAJAK]));
            entPaymentParkir.setJumlahBayar(rs.getDouble(PstPaymentParkirAll.fieldNames[PstPaymentParkirAll.FLD_JUMLAHBAYAR]));
            entPaymentParkir.setNama(rs.getString(PstPaymentParkirAll.fieldNames[PstPaymentParkirAll.FLD_NAMA]));
            entPaymentParkir.setBiayaAdministrasi(rs.getDouble(PstPaymentParkirAll.fieldNames[PstPaymentParkirAll.FLD_BIAYAADMINISTRASI]));
            entPaymentParkir.setTanggal(rs.getDate(PstPaymentParkirAll.fieldNames[PstPaymentParkirAll.FLD_TANGGAL]));
            entPaymentParkir.setIdPayment(rs.getString(PstPaymentParkirAll.fieldNames[PstPaymentParkirAll.FLD_IDPAYMENT]));
            entPaymentParkir.setStatus(rs.getString(PstPaymentParkirAll.fieldNames[PstPaymentParkirAll.FLD_STATUS]));
            
            //entPaymentParkir.setBulan(rs.getString(PstPaymentParkirAll.fieldNames[PstPaymentParkirAll.FLD_BULAN]));
            entPaymentParkir.setPokok(rs.getDouble(PstPaymentParkirAll.fieldNames[PstPaymentParkirAll.FLD_POKOK]));
            entPaymentParkir.setDenda(rs.getDouble(PstPaymentParkirAll.fieldNames[PstPaymentParkirAll.FLD_DENDA]));
            entPaymentParkir.setTglRekam(rs.getDate(PstPaymentParkirAll.fieldNames[PstPaymentParkirAll.FLD_TGL_REKAM]));
            entPaymentParkir.setIdRekam(rs.getString(PstPaymentParkirAll.fieldNames[PstPaymentParkirAll.FLD_ID_REKAM]));
            entPaymentParkir.setIdKey(rs.getString(PstPaymentParkirAll.fieldNames[PstPaymentParkirAll.FLD_ID_KEY]));
            entPaymentParkir.setAlamat(rs.getString("ALAMAT"));
        } catch (Exception e) {
        }
    }
    
    
    public static void resultToObjectHarian(ResultSet rs, PaymentParkir entPaymentParkir) {
        try {
            entPaymentParkir.setJumlahBayar(rs.getDouble(PstPaymentParkirAll.fieldNames[PstPaymentParkirAll.FLD_JUMLAHBAYAR]));
            entPaymentParkir.setTanggal(rs.getDate(PstPaymentParkirAll.fieldNames[PstPaymentParkirAll.FLD_TANGGAL]));
            entPaymentParkir.setPokok(rs.getDouble(PstPaymentParkirAll.fieldNames[PstPaymentParkirAll.FLD_POKOK]));
            entPaymentParkir.setDenda(rs.getDouble(PstPaymentParkirAll.fieldNames[PstPaymentParkirAll.FLD_DENDA]));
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
            String sql = "SELECT * FROM " + TBL_PAYMENTPHR;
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
                PaymentParkir entPaymentParkir = new PaymentParkir();
                resultToObject(rs, entPaymentParkir);
                lists.add(entPaymentParkir);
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
                    + "SUM("+fieldNames[FLD_JUMLAHBAYAR]+") "+fieldNames[FLD_JUMLAHBAYAR]+", "
                    + fieldNames[FLD_TANGGAL]+" FROM " + TBL_PAYMENTPHR;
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
                PaymentParkir entPaymentParkir = new PaymentParkir();
                resultToObjectHarian(rs, entPaymentParkir);
                lists.add(entPaymentParkir);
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
    
     public static Vector listInnerJoin(int limitStart, int recordToGet, String whereClause, String order) {
        Vector lists = new Vector();
        DBResultSet dbrs = null;
        try {
            String sql = " SELECT DISTINCT psb.*, vs.ALAMAT FROM " + TBL_PAYMENTPHR+" psb "+
                         " INNER JOIN VIEW_ALL_SIMPATDA vs ON psb.NPWPD = vs.ID and psb.MASA_PAJAK = vs.MASA_PAJAK ";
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
                PaymentParkir entPaymentParkir = new PaymentParkir();
                resultToObjectJoin(rs, entPaymentParkir);
                lists.add(entPaymentParkir);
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
            String sql = " SELECT SUBSTR(NPWPD, 0, 1) NPWPD, SUM(POKOK) POKOK, SUM(DENDA) DENDA, SUM(JUMLAH) JUMLAH FROM "+TBL_PAYMENTPHR;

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
                PaymentParkir entPaymentParkir = new PaymentParkir();
                entPaymentParkir.setNpwpd(rs.getString("NPWPD"));
                entPaymentParkir.setPokok(rs.getDouble("POKOK"));
                entPaymentParkir.setDenda(rs.getDouble("DENDA"));
                entPaymentParkir.setJumlahBayar(rs.getDouble("JUMLAH"));
                lists.add(entPaymentParkir);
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

    public static boolean checkOID(long entPaymentParkirId) {
        DBResultSet dbrs = null;
        boolean result = false;
        try {
            String sql = "SELECT * FROM " + TBL_PAYMENTPHR + " WHERE "
                    + PstPaymentParkirAll.fieldNames[PstPaymentParkirAll.FLD_PAYMENTID] + " = " + entPaymentParkirId;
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
            String sql = "SELECT COUNT(" + PstPaymentParkirAll.fieldNames[PstPaymentParkirAll.FLD_PAYMENTID] + ") FROM " + TBL_PAYMENTPHR;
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
                    PaymentParkir entPaymentParkir = (PaymentParkir) list.get(ls);
                    if (oid == entPaymentParkir.getOID()) {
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
}
