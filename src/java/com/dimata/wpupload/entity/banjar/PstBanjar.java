package com.dimata.wpupload.entity.banjar;

import java.sql.*;
import com.dimata.util.lang.I_Language;
import com.dimata.qdep.db.*;
import com.dimata.qdep.entity.*;
import com.dimata.util.Command;
import java.util.Vector;

 public class PstBanjar extends DBHandler implements I_DBInterface, I_DBType, I_PersintentExc, I_Language {

    public static final String TBL_BANJAR = "tb_br";
    public static final int FLD_ID_BANJAR = 0;
    public static final int FLD_KD_KEC = 1;
    public static final int FLD_KD_KEL = 2;
    public static final int FLD_KD_BR = 3;
    public static final int FLD_NAMA_BANJAR = 4;

    public static String[] fieldNames = {
        "ID_BANJAR",
        "KD_KEC",
        "KD_KEL",
        "KD_BR",
        "NAMA_BANJAR"
    };

    public static int[] fieldTypes = {
        TYPE_LONG + TYPE_PK + TYPE_ID,
        TYPE_STRING,
        TYPE_STRING,
        TYPE_STRING,
        TYPE_STRING
    };

    public PstBanjar() {
    }

    public PstBanjar(int i) throws DBException {
        super(new PstBanjar());
    }

    public PstBanjar(String sOid) throws DBException {
        super(new PstBanjar(0));
        if (!locate(sOid)) {
            throw new DBException(this, DBException.RECORD_NOT_FOUND);
        } else {
            return;
        }
    }

    public PstBanjar(long lOid) throws DBException {
        super(new PstBanjar(0));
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
        return TBL_BANJAR;
    }

    public String[] getFieldNames() {
        return fieldNames;
    }

    public int[] getFieldTypes() {
        return fieldTypes;
    }

    public String getPersistentName() {
        return new PstBanjar().getClass().getName();
    }

    public static Banjar fetchExc(long oid) throws DBException {
        try {
            Banjar entBanjar = new Banjar();
            PstBanjar pstBanjar = new PstBanjar(oid);
            entBanjar.setOID(oid);
            entBanjar.setKd_kec(pstBanjar.getString(FLD_KD_KEC));
            entBanjar.setKd_kel(pstBanjar.getString(FLD_KD_KEL));
            entBanjar.setKd_br(pstBanjar.getString(FLD_KD_BR));
            entBanjar.setNama_banjar(pstBanjar.getString(FLD_NAMA_BANJAR));
            return entBanjar;
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstBanjar(0), DBException.UNKNOWN);
        }
    }

    public long fetchExc(Entity entity) throws Exception {
        Banjar entBanjar = fetchExc(entity.getOID());
        entity = (Entity) entBanjar;
        return entBanjar.getOID();
    }

    public static synchronized long updateExc(Banjar entBanjar) throws DBException {
        try {
            if (entBanjar.getOID() != 0) {
                PstBanjar pstBanjar = new PstBanjar(entBanjar.getOID());
                pstBanjar.setString(FLD_KD_KEC, entBanjar.getKd_kec());
                pstBanjar.setString(FLD_KD_KEL, entBanjar.getKd_kel());
                pstBanjar.setString(FLD_KD_BR, entBanjar.getKd_br());
                pstBanjar.setString(FLD_NAMA_BANJAR, entBanjar.getNama_banjar());
                pstBanjar.update();
                return entBanjar.getOID();
            }
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstBanjar(0), DBException.UNKNOWN);
        }
        return 0;
    }

    public long updateExc(Entity entity) throws Exception {
        return updateExc((Banjar) entity);
    }

    public static synchronized long deleteExc(long oid) throws DBException {
        try {
            PstBanjar pstBanjar = new PstBanjar(oid);
            pstBanjar.delete();
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstBanjar(0), DBException.UNKNOWN);
        }
        return oid;
    }

    public long deleteExc(Entity entity) throws Exception {
        if (entity == null) {
            throw new DBException(this, DBException.RECORD_NOT_FOUND);
        }
        return deleteExc(entity.getOID());
    }

    public static synchronized long insertExc(Banjar entBanjar) throws DBException {
        try {
            PstBanjar pstBanjar = new PstBanjar(0);
            pstBanjar.setString(FLD_KD_KEC, entBanjar.getKd_kec());
            pstBanjar.setString(FLD_KD_KEL, entBanjar.getKd_kel());
            pstBanjar.setString(FLD_KD_BR, entBanjar.getKd_br());
            pstBanjar.setString(FLD_NAMA_BANJAR, entBanjar.getNama_banjar());
            pstBanjar.insert();
            entBanjar.setOID(pstBanjar.getLong(FLD_ID_BANJAR));
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstBanjar(0), DBException.UNKNOWN);
        }
        return entBanjar.getOID();
    }

    public long insertExc(Entity entity) throws Exception {
        return insertExc((Banjar) entity);
    }

    public static void resultToObject(ResultSet rs, Banjar entBanjar) {
        try {
            entBanjar.setOID(rs.getLong(PstBanjar.fieldNames[PstBanjar.FLD_ID_BANJAR]));
            entBanjar.setKd_kec(rs.getString(PstBanjar.fieldNames[PstBanjar.FLD_KD_KEC]));
            entBanjar.setKd_kel(rs.getString(PstBanjar.fieldNames[PstBanjar.FLD_KD_KEL]));
            entBanjar.setKd_br(rs.getString(PstBanjar.fieldNames[PstBanjar.FLD_KD_BR]));
            entBanjar.setNama_banjar(rs.getString(PstBanjar.fieldNames[PstBanjar.FLD_NAMA_BANJAR]));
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
            String sql = "SELECT * FROM " + TBL_BANJAR;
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
                Banjar entBanjar = new Banjar();
                resultToObject(rs, entBanjar);
                lists.add(entBanjar);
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

    public static boolean checkOID(long entBanjarId) {
        DBResultSet dbrs = null;
        boolean result = false;
        try {
            String sql = "SELECT * FROM " + TBL_BANJAR + " WHERE "
                    + PstBanjar.fieldNames[PstBanjar.FLD_ID_BANJAR] + " = " + entBanjarId;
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
            String sql = "SELECT COUNT(" + PstBanjar.fieldNames[PstBanjar.FLD_ID_BANJAR] + ") FROM " + TBL_BANJAR;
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
                    Banjar entBanjar = (Banjar) list.get(ls);
                    if (oid == entBanjar.getOID()) {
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
