package com.dimata.iklan.entity.jbbReturn;

import java.sql.*;
import com.dimata.util.lang.I_Language;
import com.dimata.qdep.db.*;
import com.dimata.qdep.entity.*;
import com.dimata.util.Command;
import java.util.Vector;

public class PstJbbRetun extends DBHandler implements I_DBInterface, I_DBType, I_PersintentExc, I_Language {

    public static final String TBL_JBB_RETUN = "reklame_jbb_return";
    public static final int FLD_ID_JBB_RETURN = 0;
    public static final int FLD_ID_SKPD = 1;
    public static final int FLD_ID_SKPD_TURUN = 2;
    public static final int FLD_TGL_TARIK = 3;
    public static final int FLD_JMLH_TARIK = 4;

    public static String[] fieldNames = {
        "ID_JBB_RETURN",
        "ID_SKPD",
        "ID_SKPD_TURUN",
        "TGL_TARIK",
        "JMLH_TARIK"
    };

    public static int[] fieldTypes = {
        TYPE_LONG + TYPE_PK + TYPE_ID,
        TYPE_LONG,
        TYPE_LONG,
        TYPE_DATE,
        TYPE_FLOAT
    };

    public PstJbbRetun() {
    }

    public PstJbbRetun(int i) throws DBException {
        super(new PstJbbRetun());
    }

    public PstJbbRetun(String sOid) throws DBException {
        super(new PstJbbRetun(0));
        if (!locate(sOid)) {
            throw new DBException(this, DBException.RECORD_NOT_FOUND);
        } else {
            return;
        }
    }

    public PstJbbRetun(long lOid) throws DBException {
        super(new PstJbbRetun(0));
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
        return TBL_JBB_RETUN;
    }

    public String[] getFieldNames() {
        return fieldNames;
    }

    public int[] getFieldTypes() {
        return fieldTypes;
    }

    public String getPersistentName() {
        return new PstJbbRetun().getClass().getName();
    }

    public static JbbRetun fetchExc(long oid) throws DBException {
        try {
            JbbRetun entJbbRetun = new JbbRetun();
            PstJbbRetun pstJbbRetun = new PstJbbRetun(oid);
            entJbbRetun.setOID(oid);
            entJbbRetun.setIdSkpd(pstJbbRetun.getLong(FLD_ID_SKPD));
            entJbbRetun.setIdSkpdTurun(pstJbbRetun.getLong(FLD_ID_SKPD_TURUN));
            entJbbRetun.setTglTarik(pstJbbRetun.getDate(FLD_TGL_TARIK));
            entJbbRetun.setJmlhTarik(pstJbbRetun.getdouble(FLD_JMLH_TARIK));
            return entJbbRetun;
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstJbbRetun(0), DBException.UNKNOWN);
        }
    }

    public long fetchExc(Entity entity) throws Exception {
        JbbRetun entJbbRetun = fetchExc(entity.getOID());
        entity = (Entity) entJbbRetun;
        return entJbbRetun.getOID();
    }

    public static synchronized long updateExc(JbbRetun entJbbRetun) throws DBException {
        try {
            if (entJbbRetun.getOID() != 0) {
                PstJbbRetun pstJbbRetun = new PstJbbRetun(entJbbRetun.getOID());
                pstJbbRetun.setLong(FLD_ID_SKPD, entJbbRetun.getIdSkpd());
                pstJbbRetun.setLong(FLD_ID_SKPD_TURUN, entJbbRetun.getIdSkpdTurun());
                pstJbbRetun.setDate(FLD_TGL_TARIK, entJbbRetun.getTglTarik());
                pstJbbRetun.setDouble(FLD_JMLH_TARIK, entJbbRetun.getJmlhTarik());
                pstJbbRetun.update();
                return entJbbRetun.getOID();
            }
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstJbbRetun(0), DBException.UNKNOWN);
        }
        return 0;
    }

    public long updateExc(Entity entity) throws Exception {
        return updateExc((JbbRetun) entity);
    }

    public static synchronized long deleteExc(long oid) throws DBException {
        try {
            PstJbbRetun pstJbbRetun = new PstJbbRetun(oid);
            pstJbbRetun.delete();
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstJbbRetun(0), DBException.UNKNOWN);
        }
        return oid;
    }

    public long deleteExc(Entity entity) throws Exception {
        if (entity == null) {
            throw new DBException(this, DBException.RECORD_NOT_FOUND);
        }
        return deleteExc(entity.getOID());
    }

    /**
     * menambah pengembalian jbb
     * @param entJbbRetun
     * @return
     * @throws DBException 
     */
    public static synchronized long insertExc(JbbRetun entJbbRetun) throws DBException {
        try {
            PstJbbRetun pstJbbRetun = new PstJbbRetun(0);
            pstJbbRetun.setLong(FLD_ID_SKPD, entJbbRetun.getIdSkpd());
            pstJbbRetun.setLong(FLD_ID_SKPD_TURUN, entJbbRetun.getIdSkpdTurun());
            pstJbbRetun.setDate(FLD_TGL_TARIK, entJbbRetun.getTglTarik());
            pstJbbRetun.setDouble(FLD_JMLH_TARIK, entJbbRetun.getJmlhTarik());
            pstJbbRetun.insert();
            entJbbRetun.setOID(pstJbbRetun.getlong(FLD_ID_JBB_RETURN));
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstJbbRetun(0), DBException.UNKNOWN);
        }
        return entJbbRetun.getOID();
    }

    public long insertExc(Entity entity) throws Exception {
        return insertExc((JbbRetun) entity);
    }

    public static void resultToObject(ResultSet rs, JbbRetun entJbbRetun) {
        try {
            entJbbRetun.setOID(rs.getLong(PstJbbRetun.fieldNames[PstJbbRetun.FLD_ID_JBB_RETURN]));
            entJbbRetun.setIdSkpd(rs.getLong(PstJbbRetun.fieldNames[PstJbbRetun.FLD_ID_SKPD]));
            entJbbRetun.setIdSkpdTurun(rs.getLong(PstJbbRetun.fieldNames[PstJbbRetun.FLD_ID_SKPD_TURUN]));
            entJbbRetun.setTglTarik(rs.getDate(PstJbbRetun.fieldNames[PstJbbRetun.FLD_TGL_TARIK]));
            entJbbRetun.setJmlhTarik(rs.getDouble(PstJbbRetun.fieldNames[PstJbbRetun.FLD_JMLH_TARIK]));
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
            String sql = "SELECT * FROM " + TBL_JBB_RETUN;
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
                JbbRetun entJbbRetun = new JbbRetun();
                resultToObject(rs, entJbbRetun);
                lists.add(entJbbRetun);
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

    public static boolean checkOID(long entJbbRetunId) {
        DBResultSet dbrs = null;
        boolean result = false;
        try {
            String sql = "SELECT * FROM " + TBL_JBB_RETUN + " WHERE "
                    + PstJbbRetun.fieldNames[PstJbbRetun.FLD_ID_JBB_RETURN] + " = " + entJbbRetunId;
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
            String sql = "SELECT COUNT(" + PstJbbRetun.fieldNames[PstJbbRetun.FLD_ID_JBB_RETURN] + ") FROM " + TBL_JBB_RETUN;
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
                    JbbRetun entJbbRetun = (JbbRetun) list.get(ls);
                    if (oid == entJbbRetun.getOID()) {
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
