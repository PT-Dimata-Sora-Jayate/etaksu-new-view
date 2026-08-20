package com.dimata.wpupload.entity.reklame;


import java.sql.*;
import com.dimata.util.lang.I_Language;
import com.dimata.qdep.db.*;
import com.dimata.qdep.entity.*;
import com.dimata.util.Command;
import java.util.Vector;

public class PstReklamepermohonan extends DBHandler implements I_DBInterface, I_DBType, I_PersintentExc, I_Language {

    public static final String TBL_REKLAMEPERMOHONAN = "reklame_permohonan";
    public static final int FLD_ID_PERMOHONAN = 0;
    public static final int FLD_JENIS_PERMOHONAN = 1;

    public static String[] fieldNames = {
        "ID_PERMOHONAN",
        "JENIS_PERMOHONAN"
    };

    public static int[] fieldTypes = {
        TYPE_LONG + TYPE_PK + TYPE_ID,
        TYPE_STRING
    };

    public PstReklamepermohonan() {
    }

    public PstReklamepermohonan(int i) throws DBException {
        super(new PstReklamepermohonan());
    }

    public PstReklamepermohonan(String sOid) throws DBException {
        super(new PstReklamepermohonan(0));
        if (!locate(sOid)) {
            throw new DBException(this, DBException.RECORD_NOT_FOUND);
        } else {
            return;
        }
    }

    public PstReklamepermohonan(long lOid) throws DBException {
        super(new PstReklamepermohonan(0));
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
        return TBL_REKLAMEPERMOHONAN;
    }

    public String[] getFieldNames() {
        return fieldNames;
    }

    public int[] getFieldTypes() {
        return fieldTypes;
    }

    public String getPersistentName() {
        return new PstReklamepermohonan().getClass().getName();
    }

    public static Reklamepermohonan fetchExc(long oid) throws DBException {
        try {
            Reklamepermohonan entReklamepermohonan = new Reklamepermohonan();
            PstReklamepermohonan pstReklamepermohonan = new PstReklamepermohonan(oid);
            entReklamepermohonan.setOID(oid);
            entReklamepermohonan.setJenis_permohonan(pstReklamepermohonan.getString(FLD_JENIS_PERMOHONAN));
            return entReklamepermohonan;
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstReklamepermohonan(0), DBException.UNKNOWN);
        }
    }

    public long fetchExc(Entity entity) throws Exception {
        Reklamepermohonan entReklamepermohonan = fetchExc(entity.getOID());
        entity = (Entity) entReklamepermohonan;
        return entReklamepermohonan.getOID();
    }

    public static synchronized long updateExc(Reklamepermohonan entReklamepermohonan) throws DBException {
        try {
            if (entReklamepermohonan.getOID() != 0) {
                PstReklamepermohonan pstReklamepermohonan = new PstReklamepermohonan(entReklamepermohonan.getOID());
                pstReklamepermohonan.setString(FLD_JENIS_PERMOHONAN, entReklamepermohonan.getJenis_permohonan());
                pstReklamepermohonan.update();
                return entReklamepermohonan.getOID();
            }
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstReklamepermohonan(0), DBException.UNKNOWN);
        }
        return 0;
    }

    public long updateExc(Entity entity) throws Exception {
        return updateExc((Reklamepermohonan) entity);
    }

    public static synchronized long deleteExc(long oid) throws DBException {
        try {
            PstReklamepermohonan pstReklamepermohonan = new PstReklamepermohonan(oid);
            pstReklamepermohonan.delete();
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstReklamepermohonan(0), DBException.UNKNOWN);
        }
        return oid;
    }

    public long deleteExc(Entity entity) throws Exception {
        if (entity == null) {
            throw new DBException(this, DBException.RECORD_NOT_FOUND);
        }
        return deleteExc(entity.getOID());
    }

    public static synchronized long insertExc(Reklamepermohonan entReklamepermohonan) throws DBException {
        try {
            PstReklamepermohonan pstReklamepermohonan = new PstReklamepermohonan(0);
            pstReklamepermohonan.setString(FLD_JENIS_PERMOHONAN, entReklamepermohonan.getJenis_permohonan());
            pstReklamepermohonan.insert();
            entReklamepermohonan.setOID(pstReklamepermohonan.getLong(FLD_ID_PERMOHONAN));
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstReklamepermohonan(0), DBException.UNKNOWN);
        }
        return entReklamepermohonan.getOID();
    }

    public long insertExc(Entity entity) throws Exception {
        return insertExc((Reklamepermohonan) entity);
    }

    public static void resultToObject(ResultSet rs, Reklamepermohonan entReklamepermohonan) {
        try {
            entReklamepermohonan.setOID(rs.getLong(PstReklamepermohonan.fieldNames[PstReklamepermohonan.FLD_ID_PERMOHONAN]));
            entReklamepermohonan.setJenis_permohonan(rs.getString(PstReklamepermohonan.fieldNames[PstReklamepermohonan.FLD_JENIS_PERMOHONAN]));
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
            String sql = "SELECT * FROM " + TBL_REKLAMEPERMOHONAN;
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
                Reklamepermohonan entReklamepermohonan = new Reklamepermohonan();
                resultToObject(rs, entReklamepermohonan);
                lists.add(entReklamepermohonan);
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

    public static boolean checkOID(long entReklamepermohonanId) {
        DBResultSet dbrs = null;
        boolean result = false;
        try {
            String sql = "SELECT * FROM " + TBL_REKLAMEPERMOHONAN + " WHERE "
                    + PstReklamepermohonan.fieldNames[PstReklamepermohonan.FLD_ID_PERMOHONAN] + " = " + entReklamepermohonanId;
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
            String sql = "SELECT COUNT(" + PstReklamepermohonan.fieldNames[PstReklamepermohonan.FLD_ID_PERMOHONAN] + ") FROM " + TBL_REKLAMEPERMOHONAN;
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
                    Reklamepermohonan entReklamepermohonan = (Reklamepermohonan) list.get(ls);
                    if (oid == entReklamepermohonan.getOID()) {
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
