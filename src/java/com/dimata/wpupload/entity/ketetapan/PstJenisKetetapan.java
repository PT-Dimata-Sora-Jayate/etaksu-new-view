package com.dimata.wpupload.entity.ketetapan;


import java.sql.*;
import com.dimata.util.lang.I_Language;
import com.dimata.qdep.db.*;
import com.dimata.qdep.entity.*;
import com.dimata.util.Command;
import java.util.Vector;

public class PstJenisKetetapan extends DBHandler implements I_DBInterface, I_DBType, I_PersintentExc, I_Language {

    public static final String TBL_JENIS_KETETAPAN = "jenis_ketetapan";
    public static final int FLD_JENIS_KETETAPAN_ID = 0;
    public static final int FLD_JENIS_KETETAPAN_KODE = 1;
    public static final int FLD_JENIS_KETETAPAN_NAME = 2;
    public static final int FLD_DESKRIPSI = 3;

    public static String[] fieldNames = {
        "JENIS_KETETAPAN_ID",
        "JENIS_KETETAPAN_KODE",
        "JENIS_KETETAPAN_NAME",
        "DESKRIPSI"
    };

    public static int[] fieldTypes = {
        TYPE_LONG + TYPE_PK + TYPE_ID,
        TYPE_STRING,
        TYPE_STRING,
        TYPE_STRING
    };

    public PstJenisKetetapan() {
    }

    public PstJenisKetetapan(int i) throws DBException {
        super(new PstJenisKetetapan());
    }

    public PstJenisKetetapan(String sOid) throws DBException {
        super(new PstJenisKetetapan(0));
        if (!locate(sOid)) {
            throw new DBException(this, DBException.RECORD_NOT_FOUND);
        } else {
            return;
        }
    }

    public PstJenisKetetapan(long lOid) throws DBException {
        super(new PstJenisKetetapan(0));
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
        return TBL_JENIS_KETETAPAN;
    }

    public String[] getFieldNames() {
        return fieldNames;
    }

    public int[] getFieldTypes() {
        return fieldTypes;
    }

    public String getPersistentName() {
        return new PstJenisKetetapan().getClass().getName();
    }
    
    /**
     * get data ketetapan by oid
     * @param oid
     * @return
     * @throws DBException 
     */
    public static JenisKetetapan fetchExc(long oid) throws DBException {
        try {
            JenisKetetapan entJenisKetetapan = new JenisKetetapan();
            PstJenisKetetapan pstJenisKetetapan = new PstJenisKetetapan(oid);
            entJenisKetetapan.setOID(oid);
            entJenisKetetapan.setJenisKetetapanKode(pstJenisKetetapan.getString(FLD_JENIS_KETETAPAN_KODE));
            entJenisKetetapan.setJenisKetetapanName(pstJenisKetetapan.getString(FLD_JENIS_KETETAPAN_NAME));
            entJenisKetetapan.setDeskripsi(pstJenisKetetapan.getString(FLD_DESKRIPSI));
            return entJenisKetetapan;
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstJenisKetetapan(0), DBException.UNKNOWN);
        }
    }

    public long fetchExc(Entity entity) throws Exception {
        JenisKetetapan entJenisKetetapan = fetchExc(entity.getOID());
        entity = (Entity) entJenisKetetapan;
        return entJenisKetetapan.getOID();
    }

    public static synchronized long updateExc(JenisKetetapan entJenisKetetapan) throws DBException {
        try {
            if (entJenisKetetapan.getOID() != 0) {
                PstJenisKetetapan pstJenisKetetapan = new PstJenisKetetapan(entJenisKetetapan.getOID());
                pstJenisKetetapan.setString(FLD_JENIS_KETETAPAN_KODE, entJenisKetetapan.getJenisKetetapanKode());
                pstJenisKetetapan.setString(FLD_JENIS_KETETAPAN_NAME, entJenisKetetapan.getJenisKetetapanName());
                pstJenisKetetapan.setString(FLD_DESKRIPSI, entJenisKetetapan.getDeskripsi());
                pstJenisKetetapan.update();
                return entJenisKetetapan.getOID();
            }
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstJenisKetetapan(0), DBException.UNKNOWN);
        }
        return 0;
    }

    public long updateExc(Entity entity) throws Exception {
        return updateExc((JenisKetetapan) entity);
    }

    public static synchronized long deleteExc(long oid) throws DBException {
        try {
            PstJenisKetetapan pstJenisKetetapan = new PstJenisKetetapan(oid);
            pstJenisKetetapan.delete();
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstJenisKetetapan(0), DBException.UNKNOWN);
        }
        return oid;
    }

    public long deleteExc(Entity entity) throws Exception {
        if (entity == null) {
            throw new DBException(this, DBException.RECORD_NOT_FOUND);
        }
        return deleteExc(entity.getOID());
    }

    public static synchronized long insertExc(JenisKetetapan entJenisKetetapan) throws DBException {
        try {
            PstJenisKetetapan pstJenisKetetapan = new PstJenisKetetapan(0);
            pstJenisKetetapan.setString(FLD_JENIS_KETETAPAN_KODE, entJenisKetetapan.getJenisKetetapanKode());
            pstJenisKetetapan.setString(FLD_JENIS_KETETAPAN_NAME, entJenisKetetapan.getJenisKetetapanName());
            pstJenisKetetapan.setString(FLD_DESKRIPSI, entJenisKetetapan.getDeskripsi());
            pstJenisKetetapan.insert();
            entJenisKetetapan.setOID(pstJenisKetetapan.getlong(FLD_JENIS_KETETAPAN_ID));
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstJenisKetetapan(0), DBException.UNKNOWN);
        }
        return entJenisKetetapan.getOID();
    }

    public long insertExc(Entity entity) throws Exception {
        return insertExc((JenisKetetapan) entity);
    }

    public static void resultToObject(ResultSet rs, JenisKetetapan entJenisKetetapan) {
        try {
            entJenisKetetapan.setOID(rs.getLong(PstJenisKetetapan.fieldNames[PstJenisKetetapan.FLD_JENIS_KETETAPAN_ID]));
            entJenisKetetapan.setJenisKetetapanKode(rs.getString(PstJenisKetetapan.fieldNames[PstJenisKetetapan.FLD_JENIS_KETETAPAN_KODE]));
            entJenisKetetapan.setJenisKetetapanName(rs.getString(PstJenisKetetapan.fieldNames[PstJenisKetetapan.FLD_JENIS_KETETAPAN_NAME]));
            entJenisKetetapan.setDeskripsi(rs.getString(PstJenisKetetapan.fieldNames[PstJenisKetetapan.FLD_DESKRIPSI]));
        } catch (Exception e) {
        }
    }

    public static Vector listAll() {
        return list(0, 500, "", "");
    }

    /**
     * list jenis ketetapan
     * @param limitStart
     * @param recordToGet
     * @param whereClause
     * @param order
     * @return 
     */
    public static Vector list(int limitStart, int recordToGet, String whereClause, String order) {
        Vector lists = new Vector();
        DBResultSet dbrs = null;
        try {
            String sql = "SELECT * FROM " + TBL_JENIS_KETETAPAN;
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
                JenisKetetapan entJenisKetetapan = new JenisKetetapan();
                resultToObject(rs, entJenisKetetapan);
                lists.add(entJenisKetetapan);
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

    public static boolean checkOID(long entJenisKetetapanId) {
        DBResultSet dbrs = null;
        boolean result = false;
        try {
            String sql = "SELECT * FROM " + TBL_JENIS_KETETAPAN + " WHERE "
                    + PstJenisKetetapan.fieldNames[PstJenisKetetapan.FLD_JENIS_KETETAPAN_ID] + " = " + entJenisKetetapanId;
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
            String sql = "SELECT COUNT(" + PstJenisKetetapan.fieldNames[PstJenisKetetapan.FLD_JENIS_KETETAPAN_ID] + ") FROM " + TBL_JENIS_KETETAPAN;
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
                    JenisKetetapan entJenisKetetapan = (JenisKetetapan) list.get(ls);
                    if (oid == entJenisKetetapan.getOID()) {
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
