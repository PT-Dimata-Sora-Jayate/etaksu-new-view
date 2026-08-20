package com.dimata.abt_pdam.entity.abtKode;


import java.sql.*;
import com.dimata.util.lang.I_Language;
import com.dimata.qdep.db.*;
import com.dimata.qdep.entity.*;
import com.dimata.util.Command;
import java.util.Vector;

public class PstAbtkode extends DBHandler implements I_DBInterface, I_DBType, I_PersintentExc, I_Language {

    public static final String TBL_ABTKODE = "abt_kode";
    public static final int FLD_OID_ABT_KODE = 0;
    public static final int FLD_ABT_KODE = 1;
    public static final int FLD_NAME_ABT_KODE = 2;

    public static String[] fieldNames = {
        "OID_ABT_KODE",
        "ABT_KODE",
        "NAME_ABT_KODE"
    };

    public static int[] fieldTypes = {
        TYPE_LONG + TYPE_PK + TYPE_ID,
        TYPE_STRING,
        TYPE_STRING
    };

    public PstAbtkode() {
    }

    public PstAbtkode(int i) throws DBException {
        super(new PstAbtkode());
    }

    public PstAbtkode(String sOid) throws DBException {
        super(new PstAbtkode(0));
        if (!locate(sOid)) {
            throw new DBException(this, DBException.RECORD_NOT_FOUND);
        } else {
            return;
        }
    }

    public PstAbtkode(long lOid) throws DBException {
        super(new PstAbtkode(0));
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
        return TBL_ABTKODE;
    }

    public String[] getFieldNames() {
        return fieldNames;
    }

    public int[] getFieldTypes() {
        return fieldTypes;
    }

    public String getPersistentName() {
        return new PstAbtkode().getClass().getName();
    }

    public static Abtkode fetchExc(long oid) throws DBException {
        try {
            Abtkode entAbtkode = new Abtkode();
            PstAbtkode pstAbtkode = new PstAbtkode(oid);
            entAbtkode.setOID(oid);
            entAbtkode.setAbt_kode(pstAbtkode.getString(FLD_ABT_KODE));
            entAbtkode.setName_abt_kode(pstAbtkode.getString(FLD_NAME_ABT_KODE));
            return entAbtkode;
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstAbtkode(0), DBException.UNKNOWN);
        }
    }

    public long fetchExc(Entity entity) throws Exception {
        Abtkode entAbtkode = fetchExc(entity.getOID());
        entity = (Entity) entAbtkode;
        return entAbtkode.getOID();
    }

    public static synchronized long updateExc(Abtkode entAbtkode) throws DBException {
        try {
            if (entAbtkode.getOID() != 0) {
                PstAbtkode pstAbtkode = new PstAbtkode(entAbtkode.getOID());
                pstAbtkode.setString(FLD_ABT_KODE, entAbtkode.getAbt_kode());
                pstAbtkode.setString(FLD_NAME_ABT_KODE, entAbtkode.getName_abt_kode());
                pstAbtkode.update();
                return entAbtkode.getOID();
            }
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstAbtkode(0), DBException.UNKNOWN);
        }
        return 0;
    }

    public long updateExc(Entity entity) throws Exception {
        return updateExc((Abtkode) entity);
    }

    public static synchronized long deleteExc(long oid) throws DBException {
        try {
            PstAbtkode pstAbtkode = new PstAbtkode(oid);
            pstAbtkode.delete();
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstAbtkode(0), DBException.UNKNOWN);
        }
        return oid;
    }

    public long deleteExc(Entity entity) throws Exception {
        if (entity == null) {
            throw new DBException(this, DBException.RECORD_NOT_FOUND);
        }
        return deleteExc(entity.getOID());
    }

    public static synchronized long insertExc(Abtkode entAbtkode) throws DBException {
        try {
            PstAbtkode pstAbtkode = new PstAbtkode(0);
            pstAbtkode.setString(FLD_ABT_KODE, entAbtkode.getAbt_kode());
            pstAbtkode.setString(FLD_NAME_ABT_KODE, entAbtkode.getName_abt_kode());
            pstAbtkode.insert();
            entAbtkode.setOID(pstAbtkode.getLong(FLD_OID_ABT_KODE));
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstAbtkode(0), DBException.UNKNOWN);
        }
        return entAbtkode.getOID();
    }

    public long insertExc(Entity entity) throws Exception {
        return insertExc((Abtkode) entity);
    }

    public static void resultToObject(ResultSet rs, Abtkode entAbtkode) {
        try {
            entAbtkode.setOID(rs.getLong(PstAbtkode.fieldNames[PstAbtkode.FLD_OID_ABT_KODE]));
            entAbtkode.setAbt_kode(rs.getString(PstAbtkode.fieldNames[PstAbtkode.FLD_ABT_KODE]));
            entAbtkode.setName_abt_kode(rs.getString(PstAbtkode.fieldNames[PstAbtkode.FLD_NAME_ABT_KODE]));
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
            String sql = "SELECT * FROM " + TBL_ABTKODE;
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
                Abtkode entAbtkode = new Abtkode();
                resultToObject(rs, entAbtkode);
                lists.add(entAbtkode);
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

    public static boolean checkOID(long entAbtkodeId) {
        DBResultSet dbrs = null;
        boolean result = false;
        try {
            String sql = "SELECT * FROM " + TBL_ABTKODE + " WHERE "
                    + PstAbtkode.fieldNames[PstAbtkode.FLD_OID_ABT_KODE] + " = " + entAbtkodeId;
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
            String sql = "SELECT COUNT(" + PstAbtkode.fieldNames[PstAbtkode.FLD_OID_ABT_KODE] + ") FROM " + TBL_ABTKODE;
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
                    Abtkode entAbtkode = (Abtkode) list.get(ls);
                    if (oid == entAbtkode.getOID()) {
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
