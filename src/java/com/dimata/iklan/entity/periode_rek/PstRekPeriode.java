package com.dimata.iklan.entity.periode_rek;


import java.sql.*;
import com.dimata.util.lang.I_Language;
import com.dimata.qdep.db.*;
import com.dimata.qdep.entity.*;
import com.dimata.util.Command;
import java.util.Vector;

public class PstRekPeriode extends DBHandler implements I_DBInterface, I_DBType, I_PersintentExc, I_Language {

    public static final String TBL_REK_PERIODE = "reklame_periode";
    public static final int FLD_REK_PERIODE_ID = 0;
    public static final int FLD_KODE_REK_PERIODE = 1;
    public static final int FLD_NAME_REK_PERIODE = 2;
    public static final int FLD_CREATE_DATE = 3;
    public static final int FLD_EDIT_DATE = 4;
    public static final int FLD_QTY_PERIODE = 5;

    public static String[] fieldNames = {
        "REK_PERIODE_ID",
        "KODE_REK_PERIODE",
        "NAME_REK_PERIODE",
        "CREATE_DATE",
        "EDIT_DATE",
        "QTY_PERIODE"
    };

    public static int[] fieldTypes = {
        TYPE_LONG + TYPE_PK + TYPE_ID,
        TYPE_STRING,
        TYPE_STRING,
        TYPE_DATE,
        TYPE_DATE,
        TYPE_INT
    };

    public PstRekPeriode() {
    }

    public PstRekPeriode(int i) throws DBException {
        super(new PstRekPeriode());
    }

    public PstRekPeriode(String sOid) throws DBException {
        super(new PstRekPeriode(0));
        if (!locate(sOid)) {
            throw new DBException(this, DBException.RECORD_NOT_FOUND);
        } else {
            return;
        }
    }

    public PstRekPeriode(long lOid) throws DBException {
        super(new PstRekPeriode(0));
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
        return TBL_REK_PERIODE;
    }

    public String[] getFieldNames() {
        return fieldNames;
    }

    public int[] getFieldTypes() {
        return fieldTypes;
    }

    public String getPersistentName() {
        return new PstRekPeriode().getClass().getName();
    }

    public static RekPeriode fetchExc(long oid) throws DBException {
        try {
            RekPeriode entRekPeriode = new RekPeriode();
            PstRekPeriode pstRekPeriode = new PstRekPeriode(oid);
            entRekPeriode.setOID(oid);
            entRekPeriode.setKode_rek_periode(pstRekPeriode.getString(FLD_KODE_REK_PERIODE));
            entRekPeriode.setName_rek_periode(pstRekPeriode.getString(FLD_NAME_REK_PERIODE));
            entRekPeriode.setCreate_date(pstRekPeriode.getDate(FLD_CREATE_DATE));
            entRekPeriode.setEdit_date(pstRekPeriode.getDate(FLD_EDIT_DATE));
            entRekPeriode.setQty_periode(pstRekPeriode.getInt(FLD_QTY_PERIODE));
            return entRekPeriode;
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstRekPeriode(0), DBException.UNKNOWN);
        }
    }

    public long fetchExc(Entity entity) throws Exception {
        RekPeriode entRekPeriode = fetchExc(entity.getOID());
        entity = (Entity) entRekPeriode;
        return entRekPeriode.getOID();
    }

    public static synchronized long updateExc(RekPeriode entRekPeriode) throws DBException {
        try {
            if (entRekPeriode.getOID() != 0) {
                PstRekPeriode pstRekPeriode = new PstRekPeriode(entRekPeriode.getOID());
                pstRekPeriode.setString(FLD_KODE_REK_PERIODE, entRekPeriode.getKode_rek_periode());
                pstRekPeriode.setString(FLD_NAME_REK_PERIODE, entRekPeriode.getName_rek_periode());
                pstRekPeriode.setDate(FLD_CREATE_DATE, entRekPeriode.getCreate_date());
                pstRekPeriode.setDate(FLD_EDIT_DATE, entRekPeriode.getEdit_date());
                pstRekPeriode.update();
                return entRekPeriode.getOID();
            }
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstRekPeriode(0), DBException.UNKNOWN);
        }
        return 0;
    }
    
    //update periode
    public static synchronized long updatePeriode(RekPeriode entRekPeriode) throws DBException {
        try {
            if (entRekPeriode.getOID() != 0) {
                PstRekPeriode pstRekPeriode = new PstRekPeriode(entRekPeriode.getOID());
                pstRekPeriode.setString(FLD_KODE_REK_PERIODE, entRekPeriode.getKode_rek_periode());
                pstRekPeriode.setString(FLD_NAME_REK_PERIODE, entRekPeriode.getName_rek_periode());
                pstRekPeriode.setDate(FLD_EDIT_DATE, entRekPeriode.getEdit_date());
                pstRekPeriode.setInt(FLD_QTY_PERIODE, entRekPeriode.getQty_periode());
                pstRekPeriode.update();
                return entRekPeriode.getOID();
            }
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstRekPeriode(0), DBException.UNKNOWN);
        }
        return 0;
    }

    public long updateExc(Entity entity) throws Exception {
        return updateExc((RekPeriode) entity);
    }

    public static synchronized long deleteExc(long oid) throws DBException {
        try {
            PstRekPeriode pstRekPeriode = new PstRekPeriode(oid);
            pstRekPeriode.delete();
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstRekPeriode(0), DBException.UNKNOWN);
        }
        return oid;
    }

    public long deleteExc(Entity entity) throws Exception {
        if (entity == null) {
            throw new DBException(this, DBException.RECORD_NOT_FOUND);
        }
        return deleteExc(entity.getOID());
    }

    public static synchronized long insertExc(RekPeriode entRekPeriode) throws DBException {
        try {
            PstRekPeriode pstRekPeriode = new PstRekPeriode(0);
            pstRekPeriode.setString(FLD_KODE_REK_PERIODE, entRekPeriode.getKode_rek_periode());
            pstRekPeriode.setString(FLD_NAME_REK_PERIODE, entRekPeriode.getName_rek_periode());
            pstRekPeriode.setDate(FLD_CREATE_DATE, entRekPeriode.getCreate_date());
            pstRekPeriode.setDate(FLD_EDIT_DATE, entRekPeriode.getEdit_date());
            pstRekPeriode.insert();
            entRekPeriode.setOID(pstRekPeriode.getLong(FLD_REK_PERIODE_ID));
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstRekPeriode(0), DBException.UNKNOWN);
        }
        return entRekPeriode.getOID();
    }
    //add periode
    public static synchronized long inserperiode(RekPeriode entRekPeriode) throws DBException {
        try {
            PstRekPeriode pstRekPeriode = new PstRekPeriode(0);
            pstRekPeriode.setString(FLD_KODE_REK_PERIODE, entRekPeriode.getKode_rek_periode());
            pstRekPeriode.setString(FLD_NAME_REK_PERIODE, entRekPeriode.getName_rek_periode());
            pstRekPeriode.setDate(FLD_CREATE_DATE, entRekPeriode.getCreate_date());
            pstRekPeriode.setDate(FLD_EDIT_DATE, entRekPeriode.getEdit_date());
            pstRekPeriode.setInt(FLD_QTY_PERIODE, entRekPeriode.getQty_periode());
            pstRekPeriode.insert();
            entRekPeriode.setOID(pstRekPeriode.getlong(FLD_REK_PERIODE_ID));
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstRekPeriode(0), DBException.UNKNOWN);
        }
        return entRekPeriode.getOID();
    }
    
    public long insertExc(Entity entity) throws Exception {
        return insertExc((RekPeriode) entity);
    }

    public static void resultToObject(ResultSet rs, RekPeriode entRekPeriode) {
        try {
            entRekPeriode.setOID(rs.getLong(PstRekPeriode.fieldNames[PstRekPeriode.FLD_REK_PERIODE_ID]));
            entRekPeriode.setKode_rek_periode(rs.getString(PstRekPeriode.fieldNames[PstRekPeriode.FLD_KODE_REK_PERIODE]));
            entRekPeriode.setName_rek_periode(rs.getString(PstRekPeriode.fieldNames[PstRekPeriode.FLD_NAME_REK_PERIODE]));
            entRekPeriode.setCreate_date(rs.getDate(PstRekPeriode.fieldNames[PstRekPeriode.FLD_CREATE_DATE]));
            entRekPeriode.setEdit_date(rs.getDate(PstRekPeriode.fieldNames[PstRekPeriode.FLD_EDIT_DATE]));
            entRekPeriode.setQty_periode(rs.getInt(PstRekPeriode.fieldNames[PstRekPeriode.FLD_QTY_PERIODE]));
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
            String sql = "SELECT * FROM " + TBL_REK_PERIODE;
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
                RekPeriode entRekPeriode = new RekPeriode();
                resultToObject(rs, entRekPeriode);
                lists.add(entRekPeriode);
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

    public static boolean checkOID(long entRekPeriodeId) {
        DBResultSet dbrs = null;
        boolean result = false;
        try {
            String sql = "SELECT * FROM " + TBL_REK_PERIODE + " WHERE "
                    + PstRekPeriode.fieldNames[PstRekPeriode.FLD_REK_PERIODE_ID] + " = " + entRekPeriodeId;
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
            String sql = "SELECT COUNT(" + PstRekPeriode.fieldNames[PstRekPeriode.FLD_REK_PERIODE_ID] + ") FROM " + TBL_REK_PERIODE;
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
                    RekPeriode entRekPeriode = (RekPeriode) list.get(ls);
                    if (oid == entRekPeriode.getOID()) {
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
