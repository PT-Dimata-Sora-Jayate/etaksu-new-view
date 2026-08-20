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

public class PstPaymentAbtAll extends DBHandler implements I_DBInterface, I_DBType, I_PersintentExc, I_Language {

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

    public PstPaymentAbtAll() {
    }

    public PstPaymentAbtAll(int i) throws DBException {
        super(new PstPaymentAbtAll());
    }

    public PstPaymentAbtAll(String sOid) throws DBException {
        super(new PstPaymentAbtAll(0));
        if (!locate(sOid)) {
            throw new DBException(this, DBException.RECORD_NOT_FOUND);
        } else {
            return;
        }
    }

    public PstPaymentAbtAll(long lOid) throws DBException {
        super(new PstPaymentAbtAll(0));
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
        return new PstPaymentAbt().getClass().getName();
    }

    public static PaymentAbt fetchExc(long oid) throws DBException {
        try {
            PaymentAbt entPaymentAbt = new PaymentAbt();
            PstPaymentAbt pstPaymentAbt = new PstPaymentAbt(oid);
            entPaymentAbt.setOID(oid);
            entPaymentAbt.setNpwpd(pstPaymentAbt.getString(FLD_NPWD));
            entPaymentAbt.setMasaPajak(pstPaymentAbt.getString(FLD_MASAPAJAK));
            entPaymentAbt.setTahunPajak(pstPaymentAbt.getString(FLD_TAHUNPAJAK));
            entPaymentAbt.setJumlahBayar(pstPaymentAbt.getdouble(FLD_JUMLAHBAYAR));
            entPaymentAbt.setNama(pstPaymentAbt.getString(FLD_NAMA));
            entPaymentAbt.setBiayaAdministrasi(pstPaymentAbt.getdouble(FLD_BIAYAADMINISTRASI));
            entPaymentAbt.setTanggal(pstPaymentAbt.getDate(FLD_TANGGAL));
            entPaymentAbt.setIdPayment(pstPaymentAbt.getString(FLD_IDPAYMENT));
            entPaymentAbt.setStatus(pstPaymentAbt.getString(FLD_STATUS));
            
            entPaymentAbt.setDenda(pstPaymentAbt.getdouble(FLD_DENDA));
            entPaymentAbt.setPokok(pstPaymentAbt.getdouble(FLD_POKOK));
            entPaymentAbt.setTglRekam(pstPaymentAbt.getDate(FLD_TGL_REKAM));
            entPaymentAbt.setIdRekam(pstPaymentAbt.getString(FLD_ID_REKAM));
            entPaymentAbt.setIdKey(pstPaymentAbt.getString(FLD_ID_KEY));
            
            return entPaymentAbt;
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstPaymentAbt(0), DBException.UNKNOWN);
        }
    }

    public long fetchExc(Entity entity) throws Exception {
        PaymentAbt entPaymentAbt = fetchExc(entity.getOID());
        entity = (Entity) entPaymentAbt;
        return entPaymentAbt.getOID();
    }

    public static synchronized long updateExc(PaymentAbt entPaymentAbt) throws DBException {
        try {
            if (entPaymentAbt.getOID() != 0) {
                PstPaymentAbtAll pstPaymentAbt = new PstPaymentAbtAll(entPaymentAbt.getOID());
                //pstPaymentAbt.setString(FLD_NOSSPD, entPaymentAbt.getNoSspd());
                pstPaymentAbt.setString(FLD_NPWD, entPaymentAbt.getNpwpd());
                pstPaymentAbt.setString(FLD_MASAPAJAK, entPaymentAbt.getMasaPajak());
                pstPaymentAbt.setString(FLD_TAHUNPAJAK, entPaymentAbt.getTahunPajak());
                pstPaymentAbt.setDouble(FLD_JUMLAHBAYAR, entPaymentAbt.getJumlahBayar());
                pstPaymentAbt.setString(FLD_NAMA, entPaymentAbt.getNama());
                pstPaymentAbt.setDouble(FLD_BIAYAADMINISTRASI, entPaymentAbt.getBiayaAdministrasi());
                pstPaymentAbt.setDate(FLD_TANGGAL, entPaymentAbt.getTanggal());
                pstPaymentAbt.setString(FLD_IDPAYMENT, entPaymentAbt.getIdPayment());
                pstPaymentAbt.setString(FLD_STATUS, entPaymentAbt.getStatus());
                
                pstPaymentAbt.setDouble(FLD_POKOK, entPaymentAbt.getPokok());
                pstPaymentAbt.setDouble(FLD_DENDA, entPaymentAbt.getDenda());
                pstPaymentAbt.setString(FLD_ID_REKAM, entPaymentAbt.getIdRekam());
                pstPaymentAbt.setDate(FLD_TGL_REKAM, entPaymentAbt.getTglRekam());
                pstPaymentAbt.setString(FLD_ID_KEY, entPaymentAbt.getIdKey());
                
                pstPaymentAbt.update();
                return entPaymentAbt.getOID();
            }
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstPaymentAbtAll(0), DBException.UNKNOWN);
        }
        return 0;
    }

    public long updateExc(Entity entity) throws Exception {
        return updateExc((PaymentAbt) entity);
    }

    public static synchronized long deleteExc(long oid) throws DBException {
        try {
            PstPaymentAbtAll pstPaymentAbt = new PstPaymentAbtAll(oid);
            pstPaymentAbt.delete();
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstPaymentAbtAll(0), DBException.UNKNOWN);
        }
        return oid;
    }

    public long deleteExc(Entity entity) throws Exception {
        if (entity == null) {
            throw new DBException(this, DBException.RECORD_NOT_FOUND);
        }
        return deleteExc(entity.getOID());
    }

    public static synchronized long insertExc(PaymentAbt entPaymentAbt) throws DBException {
        try {
            PstPaymentAbtAll pstPaymentAbt = new PstPaymentAbtAll(0);
            //pstPaymentAbt.setString(FLD_NOSSPD, entPaymentAbt.getNoSspd());
            pstPaymentAbt.setString(FLD_NPWD, entPaymentAbt.getNpwpd());
            pstPaymentAbt.setString(FLD_MASAPAJAK, entPaymentAbt.getMasaPajak());
            pstPaymentAbt.setString(FLD_TAHUNPAJAK, entPaymentAbt.getTahunPajak());
            pstPaymentAbt.setDouble(FLD_JUMLAHBAYAR, entPaymentAbt.getJumlahBayar());
            pstPaymentAbt.setString(FLD_NAMA, entPaymentAbt.getNama());
            pstPaymentAbt.setDouble(FLD_BIAYAADMINISTRASI, entPaymentAbt.getBiayaAdministrasi());
            pstPaymentAbt.setDate(FLD_TANGGAL, entPaymentAbt.getTanggal());
            pstPaymentAbt.setString(FLD_IDPAYMENT, entPaymentAbt.getIdPayment());
            pstPaymentAbt.setString(FLD_STATUS, entPaymentAbt.getStatus());
            
            //pstPaymentAbt.setString(FLD_BULAN, entPaymentAbt.getBulan());
            
            pstPaymentAbt.setDouble(FLD_POKOK, entPaymentAbt.getPokok());
            pstPaymentAbt.setDouble(FLD_DENDA, entPaymentAbt.getDenda());
            pstPaymentAbt.setString(FLD_ID_REKAM, entPaymentAbt.getIdRekam());
            pstPaymentAbt.setDate(FLD_TGL_REKAM, entPaymentAbt.getTglRekam());
            pstPaymentAbt.setString(FLD_ID_KEY, entPaymentAbt.getIdKey());
            pstPaymentAbt.insert();
            entPaymentAbt.setOID(pstPaymentAbt.getlong(FLD_PAYMENTID));
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstPaymentAbtAll(0), DBException.UNKNOWN);
        }
        return entPaymentAbt.getOID();
    }

    public long insertExc(Entity entity) throws Exception {
        return insertExc((PaymentAbt) entity);
    }

    public static void resultToObject(ResultSet rs, PaymentAbt entPaymentAbt) {
        try {
            entPaymentAbt.setOID(rs.getLong(PstPaymentAbtAll.fieldNames[PstPaymentAbtAll.FLD_PAYMENTID]));
            entPaymentAbt.setNpwpd(rs.getString(PstPaymentAbtAll.fieldNames[PstPaymentAbtAll.FLD_NPWD]));
            entPaymentAbt.setMasaPajak(rs.getString(PstPaymentAbtAll.fieldNames[PstPaymentAbtAll.FLD_MASAPAJAK]));
            entPaymentAbt.setTahunPajak(rs.getString(PstPaymentAbtAll.fieldNames[PstPaymentAbtAll.FLD_TAHUNPAJAK]));
            entPaymentAbt.setJumlahBayar(rs.getDouble(PstPaymentAbtAll.fieldNames[PstPaymentAbtAll.FLD_JUMLAHBAYAR]));
            entPaymentAbt.setNama(rs.getString(PstPaymentAbtAll.fieldNames[PstPaymentAbtAll.FLD_NAMA]));
            entPaymentAbt.setBiayaAdministrasi(rs.getDouble(PstPaymentAbtAll.fieldNames[PstPaymentAbtAll.FLD_BIAYAADMINISTRASI]));
            entPaymentAbt.setTanggal(rs.getDate(PstPaymentAbtAll.fieldNames[PstPaymentAbtAll.FLD_TANGGAL]));
            entPaymentAbt.setIdPayment(rs.getString(PstPaymentAbtAll.fieldNames[PstPaymentAbtAll.FLD_IDPAYMENT]));
            entPaymentAbt.setStatus(rs.getString(PstPaymentAbtAll.fieldNames[PstPaymentAbtAll.FLD_STATUS]));
            
            //entPaymentAbt.setBulan(rs.getString(PstPaymentAbtAll.fieldNames[PstPaymentAbtAll.FLD_BULAN]));
            entPaymentAbt.setPokok(rs.getDouble(PstPaymentAbtAll.fieldNames[PstPaymentAbtAll.FLD_POKOK]));
            entPaymentAbt.setDenda(rs.getDouble(PstPaymentAbtAll.fieldNames[PstPaymentAbtAll.FLD_DENDA]));
            entPaymentAbt.setTglRekam(rs.getDate(PstPaymentAbtAll.fieldNames[PstPaymentAbtAll.FLD_TGL_REKAM]));
            entPaymentAbt.setIdRekam(rs.getString(PstPaymentAbtAll.fieldNames[PstPaymentAbtAll.FLD_ID_REKAM]));
            entPaymentAbt.setIdKey(rs.getString(PstPaymentAbtAll.fieldNames[PstPaymentAbtAll.FLD_ID_KEY]));
            
        } catch (Exception e) {
        }
    }
    
    
    public static void resultToObjectJoin(ResultSet rs, PaymentAbt entPaymentAbt) {
        try {
            entPaymentAbt.setOID(rs.getLong(PstPaymentAbtAll.fieldNames[PstPaymentAbtAll.FLD_PAYMENTID]));
            entPaymentAbt.setNpwpd(rs.getString(PstPaymentAbtAll.fieldNames[PstPaymentAbtAll.FLD_NPWD]));
            entPaymentAbt.setMasaPajak(rs.getString(PstPaymentAbtAll.fieldNames[PstPaymentAbtAll.FLD_MASAPAJAK]));
            entPaymentAbt.setTahunPajak(rs.getString(PstPaymentAbtAll.fieldNames[PstPaymentAbtAll.FLD_TAHUNPAJAK]));
            entPaymentAbt.setJumlahBayar(rs.getDouble(PstPaymentAbtAll.fieldNames[PstPaymentAbtAll.FLD_JUMLAHBAYAR]));
            entPaymentAbt.setNama(rs.getString(PstPaymentAbtAll.fieldNames[PstPaymentAbtAll.FLD_NAMA]));
            entPaymentAbt.setBiayaAdministrasi(rs.getDouble(PstPaymentAbtAll.fieldNames[PstPaymentAbtAll.FLD_BIAYAADMINISTRASI]));
            entPaymentAbt.setTanggal(rs.getDate(PstPaymentAbtAll.fieldNames[PstPaymentAbtAll.FLD_TANGGAL]));
            entPaymentAbt.setIdPayment(rs.getString(PstPaymentAbtAll.fieldNames[PstPaymentAbtAll.FLD_IDPAYMENT]));
            entPaymentAbt.setStatus(rs.getString(PstPaymentAbtAll.fieldNames[PstPaymentAbtAll.FLD_STATUS]));
            
            //entPaymentAbt.setBulan(rs.getString(PstPaymentAbtAll.fieldNames[PstPaymentAbtAll.FLD_BULAN]));
            entPaymentAbt.setPokok(rs.getDouble(PstPaymentAbtAll.fieldNames[PstPaymentAbtAll.FLD_POKOK]));
            entPaymentAbt.setDenda(rs.getDouble(PstPaymentAbtAll.fieldNames[PstPaymentAbtAll.FLD_DENDA]));
            entPaymentAbt.setTglRekam(rs.getDate(PstPaymentAbtAll.fieldNames[PstPaymentAbtAll.FLD_TGL_REKAM]));
            entPaymentAbt.setIdRekam(rs.getString(PstPaymentAbtAll.fieldNames[PstPaymentAbtAll.FLD_ID_REKAM]));
            entPaymentAbt.setIdKey(rs.getString(PstPaymentAbtAll.fieldNames[PstPaymentAbtAll.FLD_ID_KEY]));
            entPaymentAbt.setAlamat(rs.getString("ALAMAT"));
        } catch (Exception e) {
        }
    }
    
    
    public static void resultToObjectHarian(ResultSet rs, PaymentAbt entPaymentAbt) {
        try {
            entPaymentAbt.setJumlahBayar(rs.getDouble(PstPaymentAbtAll.fieldNames[PstPaymentAbtAll.FLD_JUMLAHBAYAR]));
            entPaymentAbt.setTanggal(rs.getDate(PstPaymentAbtAll.fieldNames[PstPaymentAbtAll.FLD_TANGGAL]));
            entPaymentAbt.setPokok(rs.getDouble(PstPaymentAbtAll.fieldNames[PstPaymentAbtAll.FLD_POKOK]));
            entPaymentAbt.setDenda(rs.getDouble(PstPaymentAbtAll.fieldNames[PstPaymentAbtAll.FLD_DENDA]));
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
                PaymentAbt entPaymentAbt = new PaymentAbt();
                resultToObject(rs, entPaymentAbt);
                lists.add(entPaymentAbt);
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
                PaymentAbt entPaymentAbt = new PaymentAbt();
                resultToObjectHarian(rs, entPaymentAbt);
                lists.add(entPaymentAbt);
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
                PaymentAbt entPaymentAbt = new PaymentAbt();
                resultToObjectJoin(rs, entPaymentAbt);
                lists.add(entPaymentAbt);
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
                PaymentAbt entPaymentAbt = new PaymentAbt();
                entPaymentAbt.setNpwpd(rs.getString("NPWPD"));
                entPaymentAbt.setPokok(rs.getDouble("POKOK"));
                entPaymentAbt.setDenda(rs.getDouble("DENDA"));
                entPaymentAbt.setJumlahBayar(rs.getDouble("JUMLAH"));
                lists.add(entPaymentAbt);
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

    public static boolean checkOID(long entPaymentAbtId) {
        DBResultSet dbrs = null;
        boolean result = false;
        try {
            String sql = "SELECT * FROM " + TBL_PAYMENTPHR + " WHERE "
                    + PstPaymentAbtAll.fieldNames[PstPaymentAbtAll.FLD_PAYMENTID] + " = " + entPaymentAbtId;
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
            String sql = "SELECT COUNT(" + PstPaymentAbtAll.fieldNames[PstPaymentAbtAll.FLD_PAYMENTID] + ") FROM " + TBL_PAYMENTPHR;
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
                    PaymentAbt entPaymentAbt = (PaymentAbt) list.get(ls);
                    if (oid == entPaymentAbt.getOID()) {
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
