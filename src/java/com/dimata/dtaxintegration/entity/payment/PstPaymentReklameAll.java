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

public class PstPaymentReklameAll extends DBHandler implements I_DBInterface, I_DBType, I_PersintentExc, I_Language {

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

    public PstPaymentReklameAll() {
    }

    public PstPaymentReklameAll(int i) throws DBException {
        super(new PstPaymentReklameAll());
    }

    public PstPaymentReklameAll(String sOid) throws DBException {
        super(new PstPaymentReklameAll(0));
        if (!locate(sOid)) {
            throw new DBException(this, DBException.RECORD_NOT_FOUND);
        } else {
            return;
        }
    }

    public PstPaymentReklameAll(long lOid) throws DBException {
        super(new PstPaymentReklameAll(0));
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
        return new PstPaymentReklame().getClass().getName();
    }

    public static PaymentReklame fetchExc(long oid) throws DBException {
        try {
            PaymentReklame entPaymentReklame = new PaymentReklame();
            PstPaymentReklame pstPaymentReklame = new PstPaymentReklame(oid);
            entPaymentReklame.setOID(oid);
            entPaymentReklame.setNpwpd(pstPaymentReklame.getString(FLD_NPWD));
            entPaymentReklame.setMasaPajak(pstPaymentReklame.getString(FLD_MASAPAJAK));
            entPaymentReklame.setTahunPajak(pstPaymentReklame.getString(FLD_TAHUNPAJAK));
            entPaymentReklame.setJumlahBayar(pstPaymentReklame.getdouble(FLD_JUMLAHBAYAR));
            entPaymentReklame.setNama(pstPaymentReklame.getString(FLD_NAMA));
            entPaymentReklame.setBiayaAdministrasi(pstPaymentReklame.getdouble(FLD_BIAYAADMINISTRASI));
            entPaymentReklame.setTanggal(pstPaymentReklame.getDate(FLD_TANGGAL));
            entPaymentReklame.setIdPayment(pstPaymentReklame.getString(FLD_IDPAYMENT));
            entPaymentReklame.setStatus(pstPaymentReklame.getString(FLD_STATUS));
            
            entPaymentReklame.setDenda(pstPaymentReklame.getdouble(FLD_DENDA));
            entPaymentReklame.setPokok(pstPaymentReklame.getdouble(FLD_POKOK));
            entPaymentReklame.setTglRekam(pstPaymentReklame.getDate(FLD_TGL_REKAM));
            entPaymentReklame.setIdRekam(pstPaymentReklame.getString(FLD_ID_REKAM));
            entPaymentReklame.setIdKey(pstPaymentReklame.getString(FLD_ID_KEY));
            
            return entPaymentReklame;
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstPaymentReklame(0), DBException.UNKNOWN);
        }
    }

    public long fetchExc(Entity entity) throws Exception {
        PaymentReklame entPaymentReklame = fetchExc(entity.getOID());
        entity = (Entity) entPaymentReklame;
        return entPaymentReklame.getOID();
    }

    public static synchronized long updateExc(PaymentReklame entPaymentReklame) throws DBException {
        try {
            if (entPaymentReklame.getOID() != 0) {
                PstPaymentReklameAll pstPaymentReklame = new PstPaymentReklameAll(entPaymentReklame.getOID());
                //pstPaymentReklame.setString(FLD_NOSSPD, entPaymentReklame.getNoSspd());
                pstPaymentReklame.setString(FLD_NPWD, entPaymentReklame.getNpwpd());
                pstPaymentReklame.setString(FLD_MASAPAJAK, entPaymentReklame.getMasaPajak());
                pstPaymentReklame.setString(FLD_TAHUNPAJAK, entPaymentReklame.getTahunPajak());
                pstPaymentReklame.setDouble(FLD_JUMLAHBAYAR, entPaymentReklame.getJumlahBayar());
                pstPaymentReklame.setString(FLD_NAMA, entPaymentReklame.getNama());
                pstPaymentReklame.setDouble(FLD_BIAYAADMINISTRASI, entPaymentReklame.getBiayaAdministrasi());
                pstPaymentReklame.setDate(FLD_TANGGAL, entPaymentReklame.getTanggal());
                pstPaymentReklame.setString(FLD_IDPAYMENT, entPaymentReklame.getIdPayment());
                pstPaymentReklame.setString(FLD_STATUS, entPaymentReklame.getStatus());
                
                pstPaymentReklame.setDouble(FLD_POKOK, entPaymentReklame.getPokok());
                pstPaymentReklame.setDouble(FLD_DENDA, entPaymentReklame.getDenda());
                pstPaymentReklame.setString(FLD_ID_REKAM, entPaymentReklame.getIdRekam());
                pstPaymentReklame.setDate(FLD_TGL_REKAM, entPaymentReklame.getTglRekam());
                pstPaymentReklame.setString(FLD_ID_KEY, entPaymentReklame.getIdKey());
                
                pstPaymentReklame.update();
                return entPaymentReklame.getOID();
            }
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstPaymentReklameAll(0), DBException.UNKNOWN);
        }
        return 0;
    }

    public long updateExc(Entity entity) throws Exception {
        return updateExc((PaymentReklame) entity);
    }

    public static synchronized long deleteExc(long oid) throws DBException {
        try {
            PstPaymentReklameAll pstPaymentReklame = new PstPaymentReklameAll(oid);
            pstPaymentReklame.delete();
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstPaymentReklameAll(0), DBException.UNKNOWN);
        }
        return oid;
    }

    public long deleteExc(Entity entity) throws Exception {
        if (entity == null) {
            throw new DBException(this, DBException.RECORD_NOT_FOUND);
        }
        return deleteExc(entity.getOID());
    }

    public static synchronized long insertExc(PaymentReklame entPaymentReklame) throws DBException {
        try {
            PstPaymentReklameAll pstPaymentReklame = new PstPaymentReklameAll(0);
            //pstPaymentReklame.setString(FLD_NOSSPD, entPaymentReklame.getNoSspd());
            pstPaymentReklame.setString(FLD_NPWD, entPaymentReklame.getNpwpd());
            pstPaymentReklame.setString(FLD_MASAPAJAK, entPaymentReklame.getMasaPajak());
            pstPaymentReklame.setString(FLD_TAHUNPAJAK, entPaymentReklame.getTahunPajak());
            pstPaymentReklame.setDouble(FLD_JUMLAHBAYAR, entPaymentReklame.getJumlahBayar());
            pstPaymentReklame.setString(FLD_NAMA, entPaymentReklame.getNama());
            pstPaymentReklame.setDouble(FLD_BIAYAADMINISTRASI, entPaymentReklame.getBiayaAdministrasi());
            pstPaymentReklame.setDate(FLD_TANGGAL, entPaymentReklame.getTanggal());
            pstPaymentReklame.setString(FLD_IDPAYMENT, entPaymentReklame.getIdPayment());
            pstPaymentReklame.setString(FLD_STATUS, entPaymentReklame.getStatus());
            
            //pstPaymentReklame.setString(FLD_BULAN, entPaymentReklame.getBulan());
            
            pstPaymentReklame.setDouble(FLD_POKOK, entPaymentReklame.getPokok());
            pstPaymentReklame.setDouble(FLD_DENDA, entPaymentReklame.getDenda());
            pstPaymentReklame.setString(FLD_ID_REKAM, entPaymentReklame.getIdRekam());
            pstPaymentReklame.setDate(FLD_TGL_REKAM, entPaymentReklame.getTglRekam());
            pstPaymentReklame.setString(FLD_ID_KEY, entPaymentReklame.getIdKey());
            pstPaymentReklame.insert();
            entPaymentReklame.setOID(pstPaymentReklame.getlong(FLD_PAYMENTID));
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstPaymentReklameAll(0), DBException.UNKNOWN);
        }
        return entPaymentReklame.getOID();
    }

    public long insertExc(Entity entity) throws Exception {
        return insertExc((PaymentReklame) entity);
    }

    public static void resultToObject(ResultSet rs, PaymentReklame entPaymentReklame) {
        try {
            entPaymentReklame.setOID(rs.getLong(PstPaymentReklameAll.fieldNames[PstPaymentReklameAll.FLD_PAYMENTID]));
            entPaymentReklame.setNpwpd(rs.getString(PstPaymentReklameAll.fieldNames[PstPaymentReklameAll.FLD_NPWD]));
            entPaymentReklame.setMasaPajak(rs.getString(PstPaymentReklameAll.fieldNames[PstPaymentReklameAll.FLD_MASAPAJAK]));
            entPaymentReklame.setTahunPajak(rs.getString(PstPaymentReklameAll.fieldNames[PstPaymentReklameAll.FLD_TAHUNPAJAK]));
            entPaymentReklame.setJumlahBayar(rs.getDouble(PstPaymentReklameAll.fieldNames[PstPaymentReklameAll.FLD_JUMLAHBAYAR]));
            entPaymentReklame.setNama(rs.getString(PstPaymentReklameAll.fieldNames[PstPaymentReklameAll.FLD_NAMA]));
            entPaymentReklame.setBiayaAdministrasi(rs.getDouble(PstPaymentReklameAll.fieldNames[PstPaymentReklameAll.FLD_BIAYAADMINISTRASI]));
            entPaymentReklame.setTanggal(rs.getDate(PstPaymentReklameAll.fieldNames[PstPaymentReklameAll.FLD_TANGGAL]));
            entPaymentReklame.setIdPayment(rs.getString(PstPaymentReklameAll.fieldNames[PstPaymentReklameAll.FLD_IDPAYMENT]));
            entPaymentReklame.setStatus(rs.getString(PstPaymentReklameAll.fieldNames[PstPaymentReklameAll.FLD_STATUS]));
            
            //entPaymentReklame.setBulan(rs.getString(PstPaymentReklameAll.fieldNames[PstPaymentReklameAll.FLD_BULAN]));
            entPaymentReklame.setPokok(rs.getDouble(PstPaymentReklameAll.fieldNames[PstPaymentReklameAll.FLD_POKOK]));
            entPaymentReklame.setDenda(rs.getDouble(PstPaymentReklameAll.fieldNames[PstPaymentReklameAll.FLD_DENDA]));
            entPaymentReklame.setTglRekam(rs.getDate(PstPaymentReklameAll.fieldNames[PstPaymentReklameAll.FLD_TGL_REKAM]));
            entPaymentReklame.setIdRekam(rs.getString(PstPaymentReklameAll.fieldNames[PstPaymentReklameAll.FLD_ID_REKAM]));
            entPaymentReklame.setIdKey(rs.getString(PstPaymentReklameAll.fieldNames[PstPaymentReklameAll.FLD_ID_KEY]));
            
        } catch (Exception e) {
        }
    }
    
    
    public static void resultToObjectJoin(ResultSet rs, PaymentReklame entPaymentReklame) {
        try {
            entPaymentReklame.setOID(rs.getLong(PstPaymentReklameAll.fieldNames[PstPaymentReklameAll.FLD_PAYMENTID]));
            entPaymentReklame.setNpwpd(rs.getString(PstPaymentReklameAll.fieldNames[PstPaymentReklameAll.FLD_NPWD]));
            entPaymentReklame.setMasaPajak(rs.getString(PstPaymentReklameAll.fieldNames[PstPaymentReklameAll.FLD_MASAPAJAK]));
            entPaymentReklame.setTahunPajak(rs.getString(PstPaymentReklameAll.fieldNames[PstPaymentReklameAll.FLD_TAHUNPAJAK]));
            entPaymentReklame.setJumlahBayar(rs.getDouble(PstPaymentReklameAll.fieldNames[PstPaymentReklameAll.FLD_JUMLAHBAYAR]));
            entPaymentReklame.setNama(rs.getString(PstPaymentReklameAll.fieldNames[PstPaymentReklameAll.FLD_NAMA]));
            entPaymentReklame.setBiayaAdministrasi(rs.getDouble(PstPaymentReklameAll.fieldNames[PstPaymentReklameAll.FLD_BIAYAADMINISTRASI]));
            entPaymentReklame.setTanggal(rs.getDate(PstPaymentReklameAll.fieldNames[PstPaymentReklameAll.FLD_TANGGAL]));
            entPaymentReklame.setIdPayment(rs.getString(PstPaymentReklameAll.fieldNames[PstPaymentReklameAll.FLD_IDPAYMENT]));
            entPaymentReklame.setStatus(rs.getString(PstPaymentReklameAll.fieldNames[PstPaymentReklameAll.FLD_STATUS]));
            
            //entPaymentReklame.setBulan(rs.getString(PstPaymentReklameAll.fieldNames[PstPaymentReklameAll.FLD_BULAN]));
            entPaymentReklame.setPokok(rs.getDouble(PstPaymentReklameAll.fieldNames[PstPaymentReklameAll.FLD_POKOK]));
            entPaymentReklame.setDenda(rs.getDouble(PstPaymentReklameAll.fieldNames[PstPaymentReklameAll.FLD_DENDA]));
            entPaymentReklame.setTglRekam(rs.getDate(PstPaymentReklameAll.fieldNames[PstPaymentReklameAll.FLD_TGL_REKAM]));
            entPaymentReklame.setIdRekam(rs.getString(PstPaymentReklameAll.fieldNames[PstPaymentReklameAll.FLD_ID_REKAM]));
            entPaymentReklame.setIdKey(rs.getString(PstPaymentReklameAll.fieldNames[PstPaymentReklameAll.FLD_ID_KEY]));
            entPaymentReklame.setAlamat(rs.getString("ALAMAT"));
        } catch (Exception e) {
        }
    }
    
    
    public static void resultToObjectHarian(ResultSet rs, PaymentReklame entPaymentReklame) {
        try {
            entPaymentReklame.setJumlahBayar(rs.getDouble(PstPaymentReklameAll.fieldNames[PstPaymentReklameAll.FLD_JUMLAHBAYAR]));
            entPaymentReklame.setTanggal(rs.getDate(PstPaymentReklameAll.fieldNames[PstPaymentReklameAll.FLD_TANGGAL]));
            entPaymentReklame.setPokok(rs.getDouble(PstPaymentReklameAll.fieldNames[PstPaymentReklameAll.FLD_POKOK]));
            entPaymentReklame.setDenda(rs.getDouble(PstPaymentReklameAll.fieldNames[PstPaymentReklameAll.FLD_DENDA]));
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
                PaymentReklame entPaymentReklame = new PaymentReklame();
                resultToObject(rs, entPaymentReklame);
                lists.add(entPaymentReklame);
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
                PaymentReklame entPaymentReklame = new PaymentReklame();
                resultToObjectHarian(rs, entPaymentReklame);
                lists.add(entPaymentReklame);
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
                PaymentReklame entPaymentReklame = new PaymentReklame();
                resultToObjectJoin(rs, entPaymentReklame);
                lists.add(entPaymentReklame);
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
                PaymentReklame entPaymentReklame = new PaymentReklame();
                entPaymentReklame.setNpwpd(rs.getString("NPWPD"));
                entPaymentReklame.setPokok(rs.getDouble("POKOK"));
                entPaymentReklame.setDenda(rs.getDouble("DENDA"));
                entPaymentReklame.setJumlahBayar(rs.getDouble("JUMLAH"));
                lists.add(entPaymentReklame);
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

    public static boolean checkOID(long entPaymentReklameId) {
        DBResultSet dbrs = null;
        boolean result = false;
        try {
            String sql = "SELECT * FROM " + TBL_PAYMENTPHR + " WHERE "
                    + PstPaymentReklameAll.fieldNames[PstPaymentReklameAll.FLD_PAYMENTID] + " = " + entPaymentReklameId;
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
            String sql = "SELECT COUNT(" + PstPaymentReklameAll.fieldNames[PstPaymentReklameAll.FLD_PAYMENTID] + ") FROM " + TBL_PAYMENTPHR;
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
                    PaymentReklame entPaymentReklame = (PaymentReklame) list.get(ls);
                    if (oid == entPaymentReklame.getOID()) {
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
