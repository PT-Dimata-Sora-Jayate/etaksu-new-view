/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.dimata.harisma.entity.masterdata;

/**
 *
 * @author Wiweka
 */

/* package java */
import java.io.*;
import java.sql.*;
import java.util.*;
import java.util.Date;

/* package qdep */
import com.dimata.util.lang.I_Language;
import com.dimata.qdep.db.*;
import com.dimata.qdep.entity.*;
import com.dimata.util.*;

public class PstKelurahan extends DBHandler implements I_DBInterface, I_DBType, I_PersintentExc, I_Language {

    public static final String TBL_HR_KELURAHAN = "hr_kelurahan";
    public static final String TBL_HR_KECAMATAN = "hr_kecamatan";
    public static final String TBL_HR_KABUPATEN = "hr_kabupaten";
    public static final String TBL_HR_PROPINSI = "hr_propinsi";
    public static final String TBL_HR_NEGARA = "hr_negara";
    
    public static final int FLD_ID_KELURAHAN = 0;
    public static final int FLD_KD_KELURAHAN = 1;
    public static final int FLD_NM_KELURAHAN = 2;
   // public static final int FLD_ID_NEGARA = 3;
    //public static final int FLD_ID_PROPINSI = 4;
    public static final int FLD_ID_KECAMATAN = 3;
    public static final String[] fieldNames = {
        "ID_KELURAHAN",
        "KD_KELURAHAN",
        "NAMA_KELURAHAN",
        //"ID_NEG",
        //"ID_PROP",
        "ID_KECAM"
    };
    public static final int[] fieldTypes = {
        TYPE_LONG + TYPE_PK + TYPE_ID,
        TYPE_STRING,
        TYPE_STRING,
        //TYPE_LONG,
        //TYPE_LONG,
        TYPE_LONG
    };

    public PstKelurahan() {
    }

    public PstKelurahan(int i) throws DBException {
        super(new PstKelurahan());
    }

    public PstKelurahan(String sOid) throws DBException {
        super(new PstKelurahan(0));
        if (!locate(sOid)) {
            throw new DBException(this, DBException.RECORD_NOT_FOUND);
        } else {
            return;
        }
    }

    public PstKelurahan(long lOid) throws DBException {
        super(new PstKelurahan(0));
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
        return TBL_HR_KELURAHAN;
    }

    public String[] getFieldNames() {
        return fieldNames;
    }

    public int[] getFieldTypes() {
        return fieldTypes;
    }

    public String getPersistentName() {
        return new PstKelurahan().getClass().getName();
    }

    public long fetchExc(Entity ent) throws Exception {
        Kelurahan kelurahan = fetchExc(ent.getOID());
        ent = (Entity) kelurahan;
        return kelurahan.getOID();
    }

    public long insertExc(Entity ent) throws Exception {
        return insertExc((Kelurahan) ent);
    }

    public long updateExc(Entity ent) throws Exception {
        return updateExc((Kelurahan) ent);
    }

    public long deleteExc(Entity ent) throws Exception {
        if (ent == null) {
            throw new DBException(this, DBException.RECORD_NOT_FOUND);
        }
        return deleteExc(ent.getOID());
    }

    public static Kelurahan fetchExc(long oid) throws DBException {
        try {
            Kelurahan kelurahan = new Kelurahan();
            PstKelurahan pstKelurahan = new PstKelurahan(oid);
            kelurahan.setOID(oid);

            kelurahan.setKdKelurahan(pstKelurahan.getString(FLD_KD_KELURAHAN));
            kelurahan.setNmKelurahan(pstKelurahan.getString(FLD_NM_KELURAHAN));
            //kelurahan.setIdNegara(pstKelurahan.getlong(FLD_ID_NEGARA));
            //kelurahan.setIdPropinsi(pstKelurahan.getlong(FLD_ID_PROPINSI));
            kelurahan.setIdKecamatan(pstKelurahan.getlong(FLD_ID_KECAMATAN));
            //Provinsi prov = PstProvinsi.fetchExc(kecupaten.getIdPropinsi());
            Kecamatan kec = PstKecamatan.fetchExc(kelurahan.getIdKecamatan());
            kelurahan.setIdPropinsi(kec.getIdPropinsi());
            Provinsi prov = PstProvinsi.fetchExc(kec.getIdPropinsi());
            kec.setIdNegara(prov.getIdNegara());
            kelurahan.setIdNegara(kec.getIdNegara());



            return kelurahan;
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstKelurahan(0), DBException.UNKNOWN);
        }
    }

    public static long insertExc(Kelurahan kelurahan) throws DBException {
        try {
            PstKelurahan pstKelurahan = new PstKelurahan(0);

            pstKelurahan.setString(FLD_KD_KELURAHAN, kelurahan.getKdKelurahan());
            pstKelurahan.setString(FLD_NM_KELURAHAN, kelurahan.getNmKelurahan());
            //pstKelurahan.setLong(FLD_ID_NEGARA, kelurahan.getIdNegara());
            //pstKelurahan.setLong(FLD_ID_PROPINSI, kelurahan.getIdPropinsi());
            pstKelurahan.setLong(FLD_ID_KECAMATAN, kelurahan.getIdKecamatan());

            pstKelurahan.insert();
            kelurahan.setOID(pstKelurahan.getlong(FLD_ID_KELURAHAN));
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstKelurahan(0), DBException.UNKNOWN);
        }
        return kelurahan.getOID();
    }

    public static long updateExc(Kelurahan kelurahan) throws DBException {
        try {
            if (kelurahan.getOID() != 0) {
                PstKelurahan pstKelurahan = new PstKelurahan(kelurahan.getOID());

                pstKelurahan.setString(FLD_KD_KELURAHAN, kelurahan.getKdKelurahan());
                pstKelurahan.setString(FLD_NM_KELURAHAN, kelurahan.getNmKelurahan());
                //pstKelurahan.setLong(FLD_ID_NEGARA, kelurahan.getIdNegara());
                //pstKelurahan.setLong(FLD_ID_PROPINSI, kelurahan.getIdPropinsi());
                pstKelurahan.setLong(FLD_ID_KECAMATAN, kelurahan.getIdKecamatan());

                pstKelurahan.update();
                return kelurahan.getOID();

            }
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstKelurahan(0), DBException.UNKNOWN);
        }
        return 0;
    }

    public static long deleteExc(long oid) throws DBException {
        try {
            PstKelurahan pstKelurahan = new PstKelurahan(oid);
            pstKelurahan.delete();
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstKelurahan(0), DBException.UNKNOWN);
        }
        return oid;
    }

    public static Vector listAll() {
        return list(0, 500, "", "");
    }

    public static Vector list(int limitStart, int recordToGet, String whereClause, String order) {
        Vector lists = new Vector();
        DBResultSet dbrs = null;
        try {
            String sql = "SELECT * FROM " + TBL_HR_KELURAHAN;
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
                Kelurahan kelurahan = new Kelurahan();
                resultToObject(rs, kelurahan);
                lists.add(kelurahan);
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
    
    //inner join hr_kelurahan ke hr_kecamatan made_wira 1710219
    public static Vector listJoinCtm(int limitStart, int recordToGet, String whereClause, String order) {
        Vector lists = new Vector();
        DBResultSet dbrs = null;
        try {
            String sql = "SELECT " +
                        PstKelurahan.TBL_HR_KELURAHAN+"."+PstKelurahan.fieldNames[PstKelurahan.FLD_ID_KELURAHAN]+","+//`ID_KELURAHAN`,\n" +
                        PstKelurahan.TBL_HR_KELURAHAN+"."+PstKelurahan.fieldNames[PstKelurahan.FLD_KD_KELURAHAN]+","+//"`hr_kelurahan`.`KD_KELURAHAN`,\n" +
                        PstKelurahan.TBL_HR_KELURAHAN+"."+PstKelurahan.fieldNames[PstKelurahan.FLD_NM_KELURAHAN]+","+//"  `hr_kelurahan`.`NAMA_KELURAHAN`,\n" +
                        PstKelurahan.TBL_HR_KELURAHAN+"."+PstKelurahan.fieldNames[PstKelurahan.FLD_ID_KECAMATAN]+","+//"  `hr_kelurahan`.`ID_KECAM`,\n" +
                        PstKecamatan.TBL_HR_KECAMATAN+"."+PstKecamatan.fieldNames[PstKecamatan.FLD_NM_KECAMATAN]+" "+//"  `hr_kecamatan`.`NAMA_KECAM`\n" +
                        "FROM\n" +
                        PstKelurahan.TBL_HR_KELURAHAN+
                        " INNER JOIN \n" +
                        PstKecamatan.TBL_HR_KECAMATAN+
                        " ON\n" +
                        PstKelurahan.TBL_HR_KELURAHAN+"."+PstKelurahan.fieldNames[PstKelurahan.FLD_ID_KECAMATAN]+" = "+PstKecamatan.TBL_HR_KECAMATAN+"."+PstKecamatan.fieldNames[PstKecamatan.FLD_ID_KECAMATAN]+"";//"  `hr_kelurahan`.`ID_KECAM` = `hr_kecamatan`.`ID_KECAM`";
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
                Kelurahan kelurahan = new Kelurahan();
                resultToObjectJoin(rs, kelurahan);
                lists.add(kelurahan);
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

    private static void resultToObject(ResultSet rs, Kelurahan kelurahan) {
        try {
            kelurahan.setOID(rs.getLong(PstKelurahan.fieldNames[PstKelurahan.FLD_ID_KELURAHAN]));
            kelurahan.setKdKelurahan(rs.getString(PstKelurahan.fieldNames[PstKelurahan.FLD_KD_KELURAHAN]));
            kelurahan.setNmKelurahan(rs.getString(PstKelurahan.fieldNames[PstKelurahan.FLD_NM_KELURAHAN]));
            //kelurahan.setIdNegara(rs.getLong(PstKelurahan.fieldNames[PstKelurahan.FLD_ID_NEGARA]));
            //kelurahan.setIdPropinsi(rs.getLong(PstKelurahan.fieldNames[PstKelurahan.FLD_ID_PROPINSI]));
            kelurahan.setIdKecamatan(rs.getLong(PstKelurahan.fieldNames[PstKelurahan.FLD_ID_KECAMATAN]));
            
        } catch (Exception e) {
        }
    }
    
    //inner join hr_kelurahan ke hr_kecamatan made_wira 1710219
    private static void resultToObjectJoin(ResultSet rs, Kelurahan kelurahan) {
        try {
            kelurahan.setOID(rs.getLong(PstKelurahan.fieldNames[PstKelurahan.FLD_ID_KELURAHAN]));
            kelurahan.setKdKelurahan(rs.getString(PstKelurahan.fieldNames[PstKelurahan.FLD_KD_KELURAHAN]));
            kelurahan.setNmKelurahan(rs.getString(PstKelurahan.fieldNames[PstKelurahan.FLD_NM_KELURAHAN]));
            //kelurahan.setIdNegara(rs.getLong(PstKelurahan.fieldNames[PstKelurahan.FLD_ID_NEGARA]));
            //kelurahan.setIdPropinsi(rs.getLong(PstKelurahan.fieldNames[PstKelurahan.FLD_ID_PROPINSI]));
            kelurahan.setIdKecamatan(rs.getLong(PstKelurahan.fieldNames[PstKelurahan.FLD_ID_KECAMATAN]));
            kelurahan.setNmKecamatan(rs.getString(PstKecamatan.fieldNames[PstKecamatan.FLD_NM_KECAMATAN]));
            
        } catch (Exception e) {
        }
    }

    public static boolean checkOID(long idKelurahan) {
        DBResultSet dbrs = null;
        boolean result = false;
        try {
            String sql = "SELECT * FROM " + TBL_HR_KELURAHAN + " WHERE "
                    + PstKelurahan.fieldNames[PstKelurahan.FLD_ID_KELURAHAN] + " = " + idKelurahan;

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

        }
        return result;
    }
    
    public static String getKelurahan(long idkelurahan){
            DBResultSet dbrs = null;
            String kelName = "";
            try{
                    String sql = "SELECT "+ PstKelurahan.fieldNames[PstKelurahan.FLD_NM_KELURAHAN] +" FROM " + TBL_HR_KELURAHAN + " WHERE " +
                                            PstKelurahan.fieldNames[PstKelurahan.FLD_ID_KELURAHAN] + " = " + idkelurahan;

                    dbrs = DBHandler.execQueryResult(sql);
                    ResultSet rs = dbrs.getResultSet();

                    while(rs.next()) { 
                        kelName = rs.getString(PstKelurahan.fieldNames[PstKelurahan.FLD_NM_KELURAHAN]);
                    }
                    rs.close();
            }catch(Exception e){
                    System.out.println("err : "+e.toString());
            }finally{
                    DBResultSet.close(dbrs);

            }
    return kelName;
    }

    public static int getCount(String whereClause) {
        DBResultSet dbrs = null;
        try {
            String sql = "SELECT COUNT(" + PstKelurahan.fieldNames[PstKelurahan.FLD_ID_KELURAHAN] + ") FROM " + TBL_HR_KELURAHAN;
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


    /* This method used to find current datainduk */
    public static int findLimitStart(long oid, int recordToGet, String whereClause, String order) {
        //String order = "";
        int size = getCount(whereClause);
        int start = 0;
        boolean found = false;
        for (int i = 0; (i < size) && !found; i = i + recordToGet) {
            Vector list = list(i, recordToGet, whereClause, order);
            start = i;
            if (list.size() > 0) {
                for (int ls = 0; ls < list.size(); ls++) {
                    Kelurahan kelurahan = (Kelurahan) list.get(ls);
                    if (oid == kelurahan.getOID()) {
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

    public static Hashtable getListKelurahan() {
        Hashtable lists = new Hashtable();
        DBResultSet dbrs = null;
        try {
            String sql = "SELECT * FROM " + TBL_HR_KELURAHAN;

            dbrs = DBHandler.execQueryResult(sql);
            ResultSet rs = dbrs.getResultSet();
            while (rs.next()) {
                Kelurahan pnsKelurahan = new Kelurahan();
                resultToObject(rs, pnsKelurahan);
                lists.put(pnsKelurahan.getNmKelurahan().toUpperCase(), pnsKelurahan);
            }
            rs.close();
            return lists;

        } catch (Exception e) {
            System.out.println(e);
        } finally {
            DBResultSet.close(dbrs);
        }
        return new Hashtable();
    }

    public static int findLimitCommand(int start, int recordToGet, int vectSize) {
        int cmd = Command.LIST;
        int mdl = vectSize % recordToGet;
        vectSize = vectSize + mdl;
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

    public static Vector listJoinKel(int limitStart, int recordToGet, String whereClause, String order) {
        Vector lists = new Vector();
        DBResultSet dbrs = null;
        try {
            String sql = "SELECT * FROM " + TBL_HR_KELURAHAN + " kel "
                    + " INNER JOIN " + TBL_HR_KECAMATAN + " kec "
                    + " ON kel." + PstKelurahan.fieldNames[PstKelurahan.FLD_ID_KECAMATAN]
                    + " = kec." + PstKecamatan.fieldNames[PstKecamatan.FLD_ID_KECAMATAN]
                    + " INNER JOIN " + TBL_HR_KABUPATEN + " kab "
                    + " ON kab." + PstKecamatan.fieldNames[PstKecamatan.FLD_ID_KABUPATEN]
                    + " = kec." + PstKabupaten.fieldNames[PstKabupaten.FLD_ID_KABUPATEN]
                    + " INNER JOIN " + TBL_HR_PROPINSI + " p "
                    + " ON kab." + PstKabupaten.fieldNames[PstKabupaten.FLD_ID_PROPINSI]
                    + " = p." + PstProvinsi.fieldNames[PstProvinsi.FLD_ID_PROVINSI]
                    + " INNER JOIN " + TBL_HR_NEGARA + " n "
                    + " ON p." + PstProvinsi.fieldNames[PstProvinsi.FLD_ID_NEGARA]
                    + " = n." + PstNegara.fieldNames[PstNegara.FLD_ID_NEGARA];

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
                Kelurahan kelurahan = new Kelurahan();
                resultToObject(rs, kelurahan);
                lists.add(kelurahan);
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

