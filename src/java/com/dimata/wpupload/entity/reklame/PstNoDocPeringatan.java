package com.dimata.wpupload.entity.reklame;


import java.sql.*;
import com.dimata.util.lang.I_Language;
import com.dimata.qdep.db.*;
import com.dimata.qdep.entity.*;
import com.dimata.util.Command;
import java.util.Vector;
import org.json.JSONArray;
import org.json.JSONObject;

public class PstNoDocPeringatan extends DBHandler implements I_DBInterface, I_DBType, I_PersintentExc, I_Language {

    public static final String TBL_NO_DOC_PERINGATAN = "no_doc_peringatan";
    public static final int FLD_ID_PERINGATAN = 0;
    public static final int FLD_ID_NOTIF = 1;
    public static final int FLD_NO = 2;
    public static final int FLD_TANGGAL = 3;

    public static String[] fieldNames = {
        "ID_PERINGATAN",
        "ID_NOTIF",
        "NO",
        "TANGGAL"
    };

    public static int[] fieldTypes = {
        TYPE_LONG + TYPE_PK + TYPE_ID,
        TYPE_LONG,
        TYPE_INT,
        TYPE_DATE
    };

    public PstNoDocPeringatan() {
    }

    public PstNoDocPeringatan(int i) throws DBException {
        super(new PstNoDocPeringatan());
    }

    public PstNoDocPeringatan(String sOid) throws DBException {
        super(new PstNoDocPeringatan(0));
        if (!locate(sOid)) {
            throw new DBException(this, DBException.RECORD_NOT_FOUND);
        } else {
            return;
        }
    }

    public PstNoDocPeringatan(long lOid) throws DBException {
        super(new PstNoDocPeringatan(0));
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
        return TBL_NO_DOC_PERINGATAN;
    }

    public String[] getFieldNames() {
        return fieldNames;
    }

    public int[] getFieldTypes() {
        return fieldTypes;
    }

    public String getPersistentName() {
        return new PstNoDocPeringatan().getClass().getName();
    }

    public static NoDocPeringatan fetchExc(long oid) throws DBException {
        try {
            NoDocPeringatan entNoDocPeringatan = new NoDocPeringatan();
            PstNoDocPeringatan pstNoDocPeringatan = new PstNoDocPeringatan(oid);
            entNoDocPeringatan.setOID(oid);
            entNoDocPeringatan.setIdNotif(pstNoDocPeringatan.getLong(FLD_ID_NOTIF));
            entNoDocPeringatan.setNo(pstNoDocPeringatan.getInt(FLD_NO));
            entNoDocPeringatan.setTanggal(pstNoDocPeringatan.getDate(FLD_TANGGAL));
            return entNoDocPeringatan;
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstNoDocPeringatan(0), DBException.UNKNOWN);
        }
    }

    public long fetchExc(Entity entity) throws Exception {
        NoDocPeringatan entNoDocPeringatan = fetchExc(entity.getOID());
        entity = (Entity) entNoDocPeringatan;
        return entNoDocPeringatan.getOID();
    }

    public static synchronized long updateExc(NoDocPeringatan entNoDocPeringatan) throws DBException {
        try {
            if (entNoDocPeringatan.getOID() != 0) {
                PstNoDocPeringatan pstNoDocPeringatan = new PstNoDocPeringatan(entNoDocPeringatan.getOID());
                pstNoDocPeringatan.setLong(FLD_ID_NOTIF, entNoDocPeringatan.getIdNotif());
                pstNoDocPeringatan.setInt(FLD_NO, entNoDocPeringatan.getNo());
                pstNoDocPeringatan.setDate(FLD_TANGGAL, entNoDocPeringatan.getTanggal());
                pstNoDocPeringatan.update();
                return entNoDocPeringatan.getOID();
            }
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstNoDocPeringatan(0), DBException.UNKNOWN);
        }
        return 0;
    }

    public long updateExc(Entity entity) throws Exception {
        return updateExc((NoDocPeringatan) entity);
    }

    public static synchronized long deleteExc(long oid) throws DBException {
        try {
            PstNoDocPeringatan pstNoDocPeringatan = new PstNoDocPeringatan(oid);
            pstNoDocPeringatan.delete();
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstNoDocPeringatan(0), DBException.UNKNOWN);
        }
        return oid;
    }

    public long deleteExc(Entity entity) throws Exception {
        if (entity == null) {
            throw new DBException(this, DBException.RECORD_NOT_FOUND);
        }
        return deleteExc(entity.getOID());
    }

    public static synchronized long insertExc(NoDocPeringatan entNoDocPeringatan) throws DBException {
        try {
            PstNoDocPeringatan pstNoDocPeringatan = new PstNoDocPeringatan(0);
            pstNoDocPeringatan.setLong(FLD_ID_NOTIF, entNoDocPeringatan.getIdNotif());
            pstNoDocPeringatan.setInt(FLD_NO, entNoDocPeringatan.getNo());
            pstNoDocPeringatan.setDate(FLD_TANGGAL, entNoDocPeringatan.getTanggal());
            pstNoDocPeringatan.insert();
            entNoDocPeringatan.setOID(pstNoDocPeringatan.getLong(FLD_ID_PERINGATAN));
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstNoDocPeringatan(0), DBException.UNKNOWN);
        }
        return entNoDocPeringatan.getOID();
    }

    public long insertExc(Entity entity) throws Exception {
        return insertExc((NoDocPeringatan) entity);
    }

    public static void resultToObject(ResultSet rs, NoDocPeringatan entNoDocPeringatan) {
        try {
            entNoDocPeringatan.setOID(rs.getLong(PstNoDocPeringatan.fieldNames[PstNoDocPeringatan.FLD_ID_PERINGATAN]));
            entNoDocPeringatan.setIdNotif(rs.getLong(PstNoDocPeringatan.fieldNames[PstNoDocPeringatan.FLD_ID_NOTIF]));
            entNoDocPeringatan.setNo(rs.getInt(PstNoDocPeringatan.fieldNames[PstNoDocPeringatan.FLD_NO]));
            entNoDocPeringatan.setTanggal(rs.getDate(PstNoDocPeringatan.fieldNames[PstNoDocPeringatan.FLD_TANGGAL]));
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
            String sql = "SELECT * FROM " + TBL_NO_DOC_PERINGATAN;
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
                NoDocPeringatan entNoDocPeringatan = new NoDocPeringatan();
                resultToObject(rs, entNoDocPeringatan);
                lists.add(entNoDocPeringatan);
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

    public static boolean checkOID(long entNoDocPeringatanId) {
        DBResultSet dbrs = null;
        boolean result = false;
        try {
            String sql = "SELECT * FROM " + TBL_NO_DOC_PERINGATAN + " WHERE "
                    + PstNoDocPeringatan.fieldNames[PstNoDocPeringatan.FLD_ID_PERINGATAN] + " = " + entNoDocPeringatanId;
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
            String sql = "SELECT COUNT(" + PstNoDocPeringatan.fieldNames[PstNoDocPeringatan.FLD_ID_PERINGATAN] + ") FROM " + TBL_NO_DOC_PERINGATAN;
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
                    NoDocPeringatan entNoDocPeringatan = (NoDocPeringatan) list.get(ls);
                    if (oid == entNoDocPeringatan.getOID()) {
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
    
    public static JSONArray listJoinNotif(int limitStart, int recordToGet, String whereClause, String order) {
        JSONArray lists = new JSONArray();
        DBResultSet dbrs = null;
        try {
            String sql = ""+
                    "SELECT\n" +
                    "peringat.`NO`,\n" +
                    "peringat.`TANGGAL`,\n" +
                    "notif.ID_NOTIF\n"+
                    "FROM\n" +
                    "`no_doc_pemberitahuan` notif\n" +
                    "INNER JOIN `no_doc_peringatan` peringat\n" +
                    " ON notif.`ID_NOTIF` = `peringat`.`ID_NOTIF`";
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
                JSONObject data = new JSONObject();
                data.put("NO", rs.getString(1));
                data.put("TANGGAL", rs.getString(2));
                data.put("IDNOTIF", rs.getString(3));
                lists.put(data);
            }
            rs.close();
            return lists;
        } catch (Exception e) {
            System.out.println(e);
        } finally {
            DBResultSet.close(dbrs);
        }
        return new JSONArray();
    }
}
