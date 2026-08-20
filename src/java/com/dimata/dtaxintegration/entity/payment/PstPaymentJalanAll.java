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

public class PstPaymentJalanAll extends DBHandler implements I_DBInterface, I_DBType, I_PersintentExc, I_Language {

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

    public PstPaymentJalanAll() {
    }

    public PstPaymentJalanAll(int i) throws DBException {
        super(new PstPaymentJalanAll());
    }

    public PstPaymentJalanAll(String sOid) throws DBException {
        super(new PstPaymentJalanAll(0));
        if (!locate(sOid)) {
            throw new DBException(this, DBException.RECORD_NOT_FOUND);
        } else {
            return;
        }
    }

    public PstPaymentJalanAll(long lOid) throws DBException {
        super(new PstPaymentJalanAll(0));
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
        return new PstPaymentJalan().getClass().getName();
    }

    public static PaymentJalan fetchExc(long oid) throws DBException {
        try {
            PaymentJalan entPaymentJalan = new PaymentJalan();
            PstPaymentJalan pstPaymentJalan = new PstPaymentJalan(oid);
            entPaymentJalan.setOID(oid);
            entPaymentJalan.setNpwpd(pstPaymentJalan.getString(FLD_NPWD));
            entPaymentJalan.setMasaPajak(pstPaymentJalan.getString(FLD_MASAPAJAK));
            entPaymentJalan.setTahunPajak(pstPaymentJalan.getString(FLD_TAHUNPAJAK));
            entPaymentJalan.setJumlahBayar(pstPaymentJalan.getdouble(FLD_JUMLAHBAYAR));
            entPaymentJalan.setNama(pstPaymentJalan.getString(FLD_NAMA));
            entPaymentJalan.setBiayaAdministrasi(pstPaymentJalan.getdouble(FLD_BIAYAADMINISTRASI));
            entPaymentJalan.setTanggal(pstPaymentJalan.getDate(FLD_TANGGAL));
            entPaymentJalan.setIdPayment(pstPaymentJalan.getString(FLD_IDPAYMENT));
            entPaymentJalan.setStatus(pstPaymentJalan.getString(FLD_STATUS));
            
            entPaymentJalan.setDenda(pstPaymentJalan.getdouble(FLD_DENDA));
            entPaymentJalan.setPokok(pstPaymentJalan.getdouble(FLD_POKOK));
            entPaymentJalan.setTglRekam(pstPaymentJalan.getDate(FLD_TGL_REKAM));
            entPaymentJalan.setIdRekam(pstPaymentJalan.getString(FLD_ID_REKAM));
            entPaymentJalan.setIdKey(pstPaymentJalan.getString(FLD_ID_KEY));
            
            return entPaymentJalan;
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstPaymentJalan(0), DBException.UNKNOWN);
        }
    }

    public long fetchExc(Entity entity) throws Exception {
        PaymentJalan entPaymentJalan = fetchExc(entity.getOID());
        entity = (Entity) entPaymentJalan;
        return entPaymentJalan.getOID();
    }

    public static synchronized long updateExc(PaymentJalan entPaymentJalan) throws DBException {
        try {
            if (entPaymentJalan.getOID() != 0) {
                PstPaymentJalanAll pstPaymentJalan = new PstPaymentJalanAll(entPaymentJalan.getOID());
                //pstPaymentJalan.setString(FLD_NOSSPD, entPaymentJalan.getNoSspd());
                pstPaymentJalan.setString(FLD_NPWD, entPaymentJalan.getNpwpd());
                pstPaymentJalan.setString(FLD_MASAPAJAK, entPaymentJalan.getMasaPajak());
                pstPaymentJalan.setString(FLD_TAHUNPAJAK, entPaymentJalan.getTahunPajak());
                pstPaymentJalan.setDouble(FLD_JUMLAHBAYAR, entPaymentJalan.getJumlahBayar());
                pstPaymentJalan.setString(FLD_NAMA, entPaymentJalan.getNama());
                pstPaymentJalan.setDouble(FLD_BIAYAADMINISTRASI, entPaymentJalan.getBiayaAdministrasi());
                pstPaymentJalan.setDate(FLD_TANGGAL, entPaymentJalan.getTanggal());
                pstPaymentJalan.setString(FLD_IDPAYMENT, entPaymentJalan.getIdPayment());
                pstPaymentJalan.setString(FLD_STATUS, entPaymentJalan.getStatus());
                
                pstPaymentJalan.setDouble(FLD_POKOK, entPaymentJalan.getPokok());
                pstPaymentJalan.setDouble(FLD_DENDA, entPaymentJalan.getDenda());
                pstPaymentJalan.setString(FLD_ID_REKAM, entPaymentJalan.getIdRekam());
                pstPaymentJalan.setDate(FLD_TGL_REKAM, entPaymentJalan.getTglRekam());
                pstPaymentJalan.setString(FLD_ID_KEY, entPaymentJalan.getIdKey());
                
                pstPaymentJalan.update();
                return entPaymentJalan.getOID();
            }
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstPaymentJalanAll(0), DBException.UNKNOWN);
        }
        return 0;
    }

    public long updateExc(Entity entity) throws Exception {
        return updateExc((PaymentJalan) entity);
    }

    public static synchronized long deleteExc(long oid) throws DBException {
        try {
            PstPaymentJalanAll pstPaymentJalan = new PstPaymentJalanAll(oid);
            pstPaymentJalan.delete();
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstPaymentJalanAll(0), DBException.UNKNOWN);
        }
        return oid;
    }

    public long deleteExc(Entity entity) throws Exception {
        if (entity == null) {
            throw new DBException(this, DBException.RECORD_NOT_FOUND);
        }
        return deleteExc(entity.getOID());
    }

    public static synchronized long insertExc(PaymentJalan entPaymentJalan) throws DBException {
        try {
            PstPaymentJalanAll pstPaymentJalan = new PstPaymentJalanAll(0);
            //pstPaymentJalan.setString(FLD_NOSSPD, entPaymentJalan.getNoSspd());
            pstPaymentJalan.setString(FLD_NPWD, entPaymentJalan.getNpwpd());
            pstPaymentJalan.setString(FLD_MASAPAJAK, entPaymentJalan.getMasaPajak());
            pstPaymentJalan.setString(FLD_TAHUNPAJAK, entPaymentJalan.getTahunPajak());
            pstPaymentJalan.setDouble(FLD_JUMLAHBAYAR, entPaymentJalan.getJumlahBayar());
            pstPaymentJalan.setString(FLD_NAMA, entPaymentJalan.getNama());
            pstPaymentJalan.setDouble(FLD_BIAYAADMINISTRASI, entPaymentJalan.getBiayaAdministrasi());
            pstPaymentJalan.setDate(FLD_TANGGAL, entPaymentJalan.getTanggal());
            pstPaymentJalan.setString(FLD_IDPAYMENT, entPaymentJalan.getIdPayment());
            pstPaymentJalan.setString(FLD_STATUS, entPaymentJalan.getStatus());
            
            //pstPaymentJalan.setString(FLD_BULAN, entPaymentJalan.getBulan());
            
            pstPaymentJalan.setDouble(FLD_POKOK, entPaymentJalan.getPokok());
            pstPaymentJalan.setDouble(FLD_DENDA, entPaymentJalan.getDenda());
            pstPaymentJalan.setString(FLD_ID_REKAM, entPaymentJalan.getIdRekam());
            pstPaymentJalan.setDate(FLD_TGL_REKAM, entPaymentJalan.getTglRekam());
            pstPaymentJalan.setString(FLD_ID_KEY, entPaymentJalan.getIdKey());
            pstPaymentJalan.insert();
            entPaymentJalan.setOID(pstPaymentJalan.getlong(FLD_PAYMENTID));
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstPaymentJalanAll(0), DBException.UNKNOWN);
        }
        return entPaymentJalan.getOID();
    }

    public long insertExc(Entity entity) throws Exception {
        return insertExc((PaymentJalan) entity);
    }

    public static void resultToObject(ResultSet rs, PaymentJalan entPaymentJalan) {
        try {
            entPaymentJalan.setOID(rs.getLong(PstPaymentJalanAll.fieldNames[PstPaymentJalanAll.FLD_PAYMENTID]));
            entPaymentJalan.setNpwpd(rs.getString(PstPaymentJalanAll.fieldNames[PstPaymentJalanAll.FLD_NPWD]));
            entPaymentJalan.setMasaPajak(rs.getString(PstPaymentJalanAll.fieldNames[PstPaymentJalanAll.FLD_MASAPAJAK]));
            entPaymentJalan.setTahunPajak(rs.getString(PstPaymentJalanAll.fieldNames[PstPaymentJalanAll.FLD_TAHUNPAJAK]));
            entPaymentJalan.setJumlahBayar(rs.getDouble(PstPaymentJalanAll.fieldNames[PstPaymentJalanAll.FLD_JUMLAHBAYAR]));
            entPaymentJalan.setNama(rs.getString(PstPaymentJalanAll.fieldNames[PstPaymentJalanAll.FLD_NAMA]));
            entPaymentJalan.setBiayaAdministrasi(rs.getDouble(PstPaymentJalanAll.fieldNames[PstPaymentJalanAll.FLD_BIAYAADMINISTRASI]));
            entPaymentJalan.setTanggal(rs.getDate(PstPaymentJalanAll.fieldNames[PstPaymentJalanAll.FLD_TANGGAL]));
            entPaymentJalan.setIdPayment(rs.getString(PstPaymentJalanAll.fieldNames[PstPaymentJalanAll.FLD_IDPAYMENT]));
            entPaymentJalan.setStatus(rs.getString(PstPaymentJalanAll.fieldNames[PstPaymentJalanAll.FLD_STATUS]));
            
            //entPaymentJalan.setBulan(rs.getString(PstPaymentJalanAll.fieldNames[PstPaymentJalanAll.FLD_BULAN]));
            entPaymentJalan.setPokok(rs.getDouble(PstPaymentJalanAll.fieldNames[PstPaymentJalanAll.FLD_POKOK]));
            entPaymentJalan.setDenda(rs.getDouble(PstPaymentJalanAll.fieldNames[PstPaymentJalanAll.FLD_DENDA]));
            entPaymentJalan.setTglRekam(rs.getDate(PstPaymentJalanAll.fieldNames[PstPaymentJalanAll.FLD_TGL_REKAM]));
            entPaymentJalan.setIdRekam(rs.getString(PstPaymentJalanAll.fieldNames[PstPaymentJalanAll.FLD_ID_REKAM]));
            entPaymentJalan.setIdKey(rs.getString(PstPaymentJalanAll.fieldNames[PstPaymentJalanAll.FLD_ID_KEY]));
            
        } catch (Exception e) {
        }
    }
    
    
    public static void resultToObjectJoin(ResultSet rs, PaymentJalan entPaymentJalan) {
        try {
            entPaymentJalan.setOID(rs.getLong(PstPaymentJalanAll.fieldNames[PstPaymentJalanAll.FLD_PAYMENTID]));
            entPaymentJalan.setNpwpd(rs.getString(PstPaymentJalanAll.fieldNames[PstPaymentJalanAll.FLD_NPWD]));
            entPaymentJalan.setMasaPajak(rs.getString(PstPaymentJalanAll.fieldNames[PstPaymentJalanAll.FLD_MASAPAJAK]));
            entPaymentJalan.setTahunPajak(rs.getString(PstPaymentJalanAll.fieldNames[PstPaymentJalanAll.FLD_TAHUNPAJAK]));
            entPaymentJalan.setJumlahBayar(rs.getDouble(PstPaymentJalanAll.fieldNames[PstPaymentJalanAll.FLD_JUMLAHBAYAR]));
            entPaymentJalan.setNama(rs.getString(PstPaymentJalanAll.fieldNames[PstPaymentJalanAll.FLD_NAMA]));
            entPaymentJalan.setBiayaAdministrasi(rs.getDouble(PstPaymentJalanAll.fieldNames[PstPaymentJalanAll.FLD_BIAYAADMINISTRASI]));
            entPaymentJalan.setTanggal(rs.getDate(PstPaymentJalanAll.fieldNames[PstPaymentJalanAll.FLD_TANGGAL]));
            entPaymentJalan.setIdPayment(rs.getString(PstPaymentJalanAll.fieldNames[PstPaymentJalanAll.FLD_IDPAYMENT]));
            entPaymentJalan.setStatus(rs.getString(PstPaymentJalanAll.fieldNames[PstPaymentJalanAll.FLD_STATUS]));
            
            //entPaymentJalan.setBulan(rs.getString(PstPaymentJalanAll.fieldNames[PstPaymentJalanAll.FLD_BULAN]));
            entPaymentJalan.setPokok(rs.getDouble(PstPaymentJalanAll.fieldNames[PstPaymentJalanAll.FLD_POKOK]));
            entPaymentJalan.setDenda(rs.getDouble(PstPaymentJalanAll.fieldNames[PstPaymentJalanAll.FLD_DENDA]));
            entPaymentJalan.setTglRekam(rs.getDate(PstPaymentJalanAll.fieldNames[PstPaymentJalanAll.FLD_TGL_REKAM]));
            entPaymentJalan.setIdRekam(rs.getString(PstPaymentJalanAll.fieldNames[PstPaymentJalanAll.FLD_ID_REKAM]));
            entPaymentJalan.setIdKey(rs.getString(PstPaymentJalanAll.fieldNames[PstPaymentJalanAll.FLD_ID_KEY]));
            entPaymentJalan.setAlamat(rs.getString("ALAMAT"));
        } catch (Exception e) {
        }
    }
    
    
    public static void resultToObjectHarian(ResultSet rs, PaymentJalan entPaymentJalan) {
        try {
            entPaymentJalan.setJumlahBayar(rs.getDouble(PstPaymentJalanAll.fieldNames[PstPaymentJalanAll.FLD_JUMLAHBAYAR]));
            entPaymentJalan.setTanggal(rs.getDate(PstPaymentJalanAll.fieldNames[PstPaymentJalanAll.FLD_TANGGAL]));
            entPaymentJalan.setPokok(rs.getDouble(PstPaymentJalanAll.fieldNames[PstPaymentJalanAll.FLD_POKOK]));
            entPaymentJalan.setDenda(rs.getDouble(PstPaymentJalanAll.fieldNames[PstPaymentJalanAll.FLD_DENDA]));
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
                PaymentJalan entPaymentJalan = new PaymentJalan();
                resultToObject(rs, entPaymentJalan);
                lists.add(entPaymentJalan);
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
                PaymentJalan entPaymentJalan = new PaymentJalan();
                resultToObjectHarian(rs, entPaymentJalan);
                lists.add(entPaymentJalan);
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
                PaymentJalan entPaymentJalan = new PaymentJalan();
                resultToObjectJoin(rs, entPaymentJalan);
                lists.add(entPaymentJalan);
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
                PaymentJalan entPaymentJalan = new PaymentJalan();
                entPaymentJalan.setNpwpd(rs.getString("NPWPD"));
                entPaymentJalan.setPokok(rs.getDouble("POKOK"));
                entPaymentJalan.setDenda(rs.getDouble("DENDA"));
                entPaymentJalan.setJumlahBayar(rs.getDouble("JUMLAH"));
                lists.add(entPaymentJalan);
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

    public static boolean checkOID(long entPaymentJalanId) {
        DBResultSet dbrs = null;
        boolean result = false;
        try {
            String sql = "SELECT * FROM " + TBL_PAYMENTPHR + " WHERE "
                    + PstPaymentJalanAll.fieldNames[PstPaymentJalanAll.FLD_PAYMENTID] + " = " + entPaymentJalanId;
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
            String sql = "SELECT COUNT(" + PstPaymentJalanAll.fieldNames[PstPaymentJalanAll.FLD_PAYMENTID] + ") FROM " + TBL_PAYMENTPHR;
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
                    PaymentJalan entPaymentJalan = (PaymentJalan) list.get(ls);
                    if (oid == entPaymentJalan.getOID()) {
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
