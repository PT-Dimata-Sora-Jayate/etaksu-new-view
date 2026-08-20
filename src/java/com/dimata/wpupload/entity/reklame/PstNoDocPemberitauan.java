package com.dimata.wpupload.entity.reklame;


import java.sql.*;
import com.dimata.util.lang.I_Language;
import com.dimata.qdep.db.*;
import com.dimata.qdep.entity.*;
import com.dimata.util.Command;
import java.util.Vector;

public class PstNoDocPemberitauan extends DBHandler implements I_DBInterface, I_DBType, I_PersintentExc, I_Language {

    public static final String TBL_NO_DOC_PEMBERITAUAN = "no_doc_pemberitahuan";
    public static final int FLD_ID_NOTIF = 0;
    public static final int FLD_ID_SKPD_MAIN = 1;
    public static final int FLD_NO = 2;
    public static final int FLD_TANGGAL = 3;
    public static final int FLD_NOTIF = 4; 
  
    public static String[] fieldNames = {
        "ID_NOTIF",
        "ID_SKPD_MAIN",
        "NO",
        "TANGGAL",
        "NOTIF"
    };

    public static int[] fieldTypes = {
        TYPE_LONG + TYPE_PK + TYPE_ID,
        TYPE_LONG,
        TYPE_INT,
        TYPE_DATE,
        TYPE_INT
    };

    public PstNoDocPemberitauan() {
    }

    public PstNoDocPemberitauan(int i) throws DBException {
        super(new PstNoDocPemberitauan());
    }

    public PstNoDocPemberitauan(String sOid) throws DBException {
        super(new PstNoDocPemberitauan(0));
        if (!locate(sOid)) {
            throw new DBException(this, DBException.RECORD_NOT_FOUND);
        } else {
            return;
        }
    }

    public PstNoDocPemberitauan(long lOid) throws DBException {
        super(new PstNoDocPemberitauan(0));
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
        return TBL_NO_DOC_PEMBERITAUAN;
    }

    public String[] getFieldNames() {
        return fieldNames;
    }

    public int[] getFieldTypes() {
        return fieldTypes;
    }

    public String getPersistentName() {
        return new PstNoDocPemberitauan().getClass().getName();
    }

    public static NoDocPemberitauan fetchExc(long oid) throws DBException {
        try {
            NoDocPemberitauan entNoDocPemberitauan = new NoDocPemberitauan();
            PstNoDocPemberitauan pstNoDocPemberitauan = new PstNoDocPemberitauan(oid);
            entNoDocPemberitauan.setOID(oid);
            entNoDocPemberitauan.setIdSkpdMain(pstNoDocPemberitauan.getLong(FLD_ID_SKPD_MAIN));
            entNoDocPemberitauan.setNo(pstNoDocPemberitauan.getInt(FLD_NO));
            entNoDocPemberitauan.setTanggal(pstNoDocPemberitauan.getDate(FLD_TANGGAL));
            return entNoDocPemberitauan;
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstNoDocPemberitauan(0), DBException.UNKNOWN);
        }
    }

    public long fetchExc(Entity entity) throws Exception {
        NoDocPemberitauan entNoDocPemberitauan = fetchExc(entity.getOID());
        entity = (Entity) entNoDocPemberitauan;
        return entNoDocPemberitauan.getOID();
    }

    public static synchronized long updateExc(NoDocPemberitauan entNoDocPemberitauan) throws DBException {
        try {
            if (entNoDocPemberitauan.getOID() != 0) {
                PstNoDocPemberitauan pstNoDocPemberitauan = new PstNoDocPemberitauan(entNoDocPemberitauan.getOID());
                pstNoDocPemberitauan.setLong(FLD_ID_SKPD_MAIN, entNoDocPemberitauan.getIdSkpdMain());
                pstNoDocPemberitauan.setInt(FLD_NO, entNoDocPemberitauan.getNo());
                pstNoDocPemberitauan.setDate(FLD_TANGGAL, entNoDocPemberitauan.getTanggal());
                pstNoDocPemberitauan.setInt(FLD_NOTIF, entNoDocPemberitauan.getNotif());
                pstNoDocPemberitauan.update();
                return entNoDocPemberitauan.getOID();
            }
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstNoDocPemberitauan(0), DBException.UNKNOWN);
        }
        return 0;
    }

    public long updateExc(Entity entity) throws Exception {
        return updateExc((NoDocPemberitauan) entity);
    }

    public static synchronized long deleteExc(long oid) throws DBException {
        try {
            PstNoDocPemberitauan pstNoDocPemberitauan = new PstNoDocPemberitauan(oid);
            pstNoDocPemberitauan.delete();
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstNoDocPemberitauan(0), DBException.UNKNOWN);
        }
        return oid;
    }

    public long deleteExc(Entity entity) throws Exception {
        if (entity == null) {
            throw new DBException(this, DBException.RECORD_NOT_FOUND);
        }
        return deleteExc(entity.getOID());
    }

    public static synchronized long insertExc(NoDocPemberitauan entNoDocPemberitauan) throws DBException {
        try {
            PstNoDocPemberitauan pstNoDocPemberitauan = new PstNoDocPemberitauan(0);
            pstNoDocPemberitauan.setLong(FLD_ID_SKPD_MAIN, entNoDocPemberitauan.getIdSkpdMain());
            pstNoDocPemberitauan.setInt(FLD_NO, entNoDocPemberitauan.getNo());
            pstNoDocPemberitauan.setDate(FLD_TANGGAL, entNoDocPemberitauan.getTanggal());
            pstNoDocPemberitauan.setInt(FLD_NOTIF, entNoDocPemberitauan.getNotif()); 
            pstNoDocPemberitauan.insert();
            entNoDocPemberitauan.setOID(pstNoDocPemberitauan.getlong(FLD_ID_NOTIF));
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstNoDocPemberitauan(0), DBException.UNKNOWN);
        }
        return entNoDocPemberitauan.getOID();
    }

    public long insertExc(Entity entity) throws Exception {
        return insertExc((NoDocPemberitauan) entity);
    }

    public static void resultToObject(ResultSet rs, NoDocPemberitauan entNoDocPemberitauan) {
        try {
            entNoDocPemberitauan.setOID(rs.getLong(PstNoDocPemberitauan.fieldNames[PstNoDocPemberitauan.FLD_ID_NOTIF]));
            entNoDocPemberitauan.setIdSkpdMain(rs.getLong(PstNoDocPemberitauan.fieldNames[PstNoDocPemberitauan.FLD_ID_SKPD_MAIN]));
            entNoDocPemberitauan.setNo(rs.getInt(PstNoDocPemberitauan.fieldNames[PstNoDocPemberitauan.FLD_NO]));
            entNoDocPemberitauan.setTanggal(rs.getDate(PstNoDocPemberitauan.fieldNames[PstNoDocPemberitauan.FLD_TANGGAL]));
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
            String sql = "SELECT * FROM " + TBL_NO_DOC_PEMBERITAUAN;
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
                NoDocPemberitauan entNoDocPemberitauan = new NoDocPemberitauan();
                resultToObject(rs, entNoDocPemberitauan);
                lists.add(entNoDocPemberitauan);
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

    public static boolean checkOID(long entNoDocPemberitauanId) {
        DBResultSet dbrs = null;
        boolean result = false;
        try {
            String sql = "SELECT * FROM " + TBL_NO_DOC_PEMBERITAUAN + " WHERE "
                    + PstNoDocPemberitauan.fieldNames[PstNoDocPemberitauan.FLD_ID_NOTIF] + " = " + entNoDocPemberitauanId;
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
            String sql = "SELECT COUNT(" + PstNoDocPemberitauan.fieldNames[PstNoDocPemberitauan.FLD_ID_NOTIF] + ") FROM " + TBL_NO_DOC_PEMBERITAUAN;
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
                    NoDocPemberitauan entNoDocPemberitauan = (NoDocPemberitauan) list.get(ls);
                    if (oid == entNoDocPemberitauan.getOID()) {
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
