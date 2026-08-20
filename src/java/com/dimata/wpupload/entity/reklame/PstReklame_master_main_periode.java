package com.dimata.wpupload.entity.reklame;


import java.sql.*;
import com.dimata.util.lang.I_Language;
import com.dimata.qdep.db.*;
import com.dimata.qdep.entity.*;
import com.dimata.util.Command;
import java.util.Vector;

public class PstReklame_master_main_periode extends DBHandler implements I_DBInterface, I_DBType, I_PersintentExc, I_Language {

    public static final String TBL_REKLAME_MASTER_MAIN_PERIODE = "reklame_master_main_periode";
    public static final int FLD_OID_MAIN_PERIODE = 0;
    public static final int FLD_NAMA_PERIODE = 1;
    public static final int FLD_CREATE_DATE = 2;
    public static final int FLD_COUNT = 3;

    public static String[] fieldNames = {
        "OID_MAIN_PERIODE",
        "NAMA_PERIODE",
        "CREATE_DATE",
        "COUNT"
    };

    public static int[] fieldTypes = {
        TYPE_LONG + TYPE_PK + TYPE_ID,
        TYPE_STRING,
        TYPE_DATE,
        TYPE_LONG
    };

    public PstReklame_master_main_periode() {
    }

    public PstReklame_master_main_periode(int i) throws DBException {
        super(new PstReklame_master_main_periode());
    }

    public PstReklame_master_main_periode(String sOid) throws DBException {
        super(new PstReklame_master_main_periode(0));
        if (!locate(sOid)) {
            throw new DBException(this, DBException.RECORD_NOT_FOUND);
        } else {
            return;
        }
    }

    public PstReklame_master_main_periode(long lOid) throws DBException {
        super(new PstReklame_master_main_periode(0));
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
        return TBL_REKLAME_MASTER_MAIN_PERIODE;
    }

    public String[] getFieldNames() {
        return fieldNames;
    }

    public int[] getFieldTypes() {
        return fieldTypes;
    }

    public String getPersistentName() {
        return new PstReklame_master_main_periode().getClass().getName();
    }

    public static Reklame_master_main_periode fetchExc(long oid) throws DBException {
        try {
            Reklame_master_main_periode entReklame_master_main_periode = new Reklame_master_main_periode();
            PstReklame_master_main_periode pstReklame_master_main_periode = new PstReklame_master_main_periode(oid);
            entReklame_master_main_periode.setOID(oid);
            entReklame_master_main_periode.setNama_periode(pstReklame_master_main_periode.getString(FLD_NAMA_PERIODE));
            entReklame_master_main_periode.setCreate_date(pstReklame_master_main_periode.getDate(FLD_CREATE_DATE));
            return entReklame_master_main_periode;
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstReklame_master_main_periode(0), DBException.UNKNOWN);
        }
    }

    public long fetchExc(Entity entity) throws Exception {
        Reklame_master_main_periode entReklame_master_main_periode = fetchExc(entity.getOID());
        entity = (Entity) entReklame_master_main_periode;
        return entReklame_master_main_periode.getOID();
    }

    public static synchronized long updateExc(Reklame_master_main_periode entReklame_master_main_periode) throws DBException {
        try {
            if (entReklame_master_main_periode.getOID() != 0) {
                PstReklame_master_main_periode pstReklame_master_main_periode = new PstReklame_master_main_periode(entReklame_master_main_periode.getOID());
                pstReklame_master_main_periode.setString(FLD_NAMA_PERIODE, entReklame_master_main_periode.getNama_periode());
                pstReklame_master_main_periode.setDate(FLD_CREATE_DATE, entReklame_master_main_periode.getCreate_date());
                pstReklame_master_main_periode.update();
                return entReklame_master_main_periode.getOID();
            }
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstReklame_master_main_periode(0), DBException.UNKNOWN);
        }
        return 0;
    }

    public long updateExc(Entity entity) throws Exception {
        return updateExc((Reklame_master_main_periode) entity);
    }

    public static synchronized long deleteExc(long oid) throws DBException {
        try {
            PstReklame_master_main_periode pstReklame_master_main_periode = new PstReklame_master_main_periode(oid);
            pstReklame_master_main_periode.delete();
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstReklame_master_main_periode(0), DBException.UNKNOWN);
        }
        return oid;
    }

    public long deleteExc(Entity entity) throws Exception {
        if (entity == null) {
            throw new DBException(this, DBException.RECORD_NOT_FOUND);
        }
        return deleteExc(entity.getOID());
    }

    public static synchronized long insertExc(Reklame_master_main_periode entReklame_master_main_periode) throws DBException {
        try {
            PstReklame_master_main_periode pstReklame_master_main_periode = new PstReklame_master_main_periode(0);
            pstReklame_master_main_periode.setString(FLD_NAMA_PERIODE, entReklame_master_main_periode.getNama_periode());
            pstReklame_master_main_periode.setDate(FLD_CREATE_DATE, entReklame_master_main_periode.getCreate_date());
            pstReklame_master_main_periode.setLong(FLD_COUNT, entReklame_master_main_periode.getCount());
            pstReklame_master_main_periode.insert();
            entReklame_master_main_periode.setOID(pstReklame_master_main_periode.getlong(FLD_OID_MAIN_PERIODE));
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstReklame_master_main_periode(0), DBException.UNKNOWN);
        }
        return entReklame_master_main_periode.getOID();
    }

    public long insertExc(Entity entity) throws Exception {
        return insertExc((Reklame_master_main_periode) entity);
    }

    public static void resultToObject(ResultSet rs, Reklame_master_main_periode entReklame_master_main_periode) {
        try {
            entReklame_master_main_periode.setOID(rs.getLong(PstReklame_master_main_periode.fieldNames[PstReklame_master_main_periode.FLD_OID_MAIN_PERIODE]));
            entReklame_master_main_periode.setNama_periode(rs.getString(PstReklame_master_main_periode.fieldNames[PstReklame_master_main_periode.FLD_NAMA_PERIODE]));
            entReklame_master_main_periode.setCreate_date(rs.getDate(PstReklame_master_main_periode.fieldNames[PstReklame_master_main_periode.FLD_CREATE_DATE]));
            entReklame_master_main_periode.setCount(rs.getLong(PstReklame_master_main_periode.fieldNames[PstReklame_master_main_periode.FLD_COUNT]));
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
            String sql = "SELECT * FROM " + TBL_REKLAME_MASTER_MAIN_PERIODE;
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
                Reklame_master_main_periode entReklame_master_main_periode = new Reklame_master_main_periode();
                resultToObject(rs, entReklame_master_main_periode);
                lists.add(entReklame_master_main_periode);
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

    public static boolean checkOID(long entReklame_master_main_periodeId) {
        DBResultSet dbrs = null;
        boolean result = false;
        try {
            String sql = "SELECT * FROM " + TBL_REKLAME_MASTER_MAIN_PERIODE + " WHERE "
                    + PstReklame_master_main_periode.fieldNames[PstReklame_master_main_periode.FLD_OID_MAIN_PERIODE] + " = " + entReklame_master_main_periodeId;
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
            String sql = "SELECT COUNT(" + PstReklame_master_main_periode.fieldNames[PstReklame_master_main_periode.FLD_OID_MAIN_PERIODE] + ") FROM " + TBL_REKLAME_MASTER_MAIN_PERIODE;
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
                    Reklame_master_main_periode entReklame_master_main_periode = (Reklame_master_main_periode) list.get(ls);
                    if (oid == entReklame_master_main_periode.getOID()) {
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
