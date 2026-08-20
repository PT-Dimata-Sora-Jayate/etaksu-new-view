package com.dimata.wpupload.entity.esptpd;


import java.sql.*;
import com.dimata.util.lang.I_Language;
import com.dimata.qdep.db.*;
import com.dimata.qdep.entity.*;
import com.dimata.util.Command;
import java.util.Vector;
import org.json.JSONArray;
import org.json.JSONObject;

public class PstMapping_pajak extends DBHandler implements I_DBInterface, I_DBType, I_PersintentExc, I_Language {

    public static final String TBL_MAPPING_PAJAK = "mapping_pajak";
    public static final int FLD_MAPPING_ID = 0;
    public static final int FLD_PAJAK_ID = 1;
    public static final int FLD_KETETAPAN_ID = 2;

    public static String[] fieldNames = {
        "MAPPING_ID",
        "PAJAK_ID",
        "KETETAPAN_ID"
    };

    public static int[] fieldTypes = {
        TYPE_LONG + TYPE_PK + TYPE_ID,
        TYPE_LONG,
        TYPE_LONG
    };

    public PstMapping_pajak() {
    }

    public PstMapping_pajak(int i) throws DBException {
        super(new PstMapping_pajak());
    }

    public PstMapping_pajak(String sOid) throws DBException {
        super(new PstMapping_pajak(0));
        if (!locate(sOid)) {
            throw new DBException(this, DBException.RECORD_NOT_FOUND);
        } else {
            return;
        }
    }

    public PstMapping_pajak(long lOid) throws DBException {
        super(new PstMapping_pajak(0));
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
        return TBL_MAPPING_PAJAK;
    }

    public String[] getFieldNames() {
        return fieldNames;
    }

    public int[] getFieldTypes() {
        return fieldTypes;
    }

    public String getPersistentName() {
        return new PstMapping_pajak().getClass().getName();
    }

    public static Mapping_pajak fetchExc(long oid) throws DBException {
        try {
            Mapping_pajak entMapping_pajak = new Mapping_pajak();
            PstMapping_pajak pstMapping_pajak = new PstMapping_pajak(oid);
            entMapping_pajak.setOID(oid);
            entMapping_pajak.setPajak_id(pstMapping_pajak.getlong(FLD_PAJAK_ID));
            entMapping_pajak.setKetetapan_id(pstMapping_pajak.getlong(FLD_KETETAPAN_ID));
            return entMapping_pajak;
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstMapping_pajak(0), DBException.UNKNOWN);
        }
    }

    public long fetchExc(Entity entity) throws Exception {
        Mapping_pajak entMapping_pajak = fetchExc(entity.getOID());
        entity = (Entity) entMapping_pajak;
        return entMapping_pajak.getOID();
    }

    public static synchronized long updateExc(Mapping_pajak entMapping_pajak) throws DBException {
        try {
            if (entMapping_pajak.getOID() != 0) {
                PstMapping_pajak pstMapping_pajak = new PstMapping_pajak(entMapping_pajak.getOID());
                pstMapping_pajak.setLong(FLD_PAJAK_ID, entMapping_pajak.getPajak_id());
                pstMapping_pajak.setLong(FLD_KETETAPAN_ID, entMapping_pajak.getKetetapan_id());
                pstMapping_pajak.update();
                return entMapping_pajak.getOID();
            }
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstMapping_pajak(0), DBException.UNKNOWN);
        }
        return 0;
    }

    public long updateExc(Entity entity) throws Exception {
        return updateExc((Mapping_pajak) entity);
    }

    public static synchronized long deleteExc(long oid) throws DBException {
        try {
            PstMapping_pajak pstMapping_pajak = new PstMapping_pajak(oid);
            pstMapping_pajak.delete();
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstMapping_pajak(0), DBException.UNKNOWN);
        }
        return oid;
    }

    public long deleteExc(Entity entity) throws Exception {
        if (entity == null) {
            throw new DBException(this, DBException.RECORD_NOT_FOUND);
        }
        return deleteExc(entity.getOID());
    }

    public static synchronized long insertExc(Mapping_pajak entMapping_pajak) throws DBException {
        try {
            PstMapping_pajak pstMapping_pajak = new PstMapping_pajak(0);
            pstMapping_pajak.setLong(FLD_PAJAK_ID, entMapping_pajak.getPajak_id());
            pstMapping_pajak.setLong(FLD_KETETAPAN_ID, entMapping_pajak.getKetetapan_id());
            pstMapping_pajak.insert();
            entMapping_pajak.setOID(pstMapping_pajak.getlong(FLD_MAPPING_ID));
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstMapping_pajak(0), DBException.UNKNOWN);
        }
        return entMapping_pajak.getOID();
    }

    public long insertExc(Entity entity) throws Exception {
        return insertExc((Mapping_pajak) entity);
    }

    public static void resultToObject(ResultSet rs, Mapping_pajak entMapping_pajak) {
        try {
            entMapping_pajak.setOID(rs.getLong(PstMapping_pajak.fieldNames[PstMapping_pajak.FLD_MAPPING_ID]));
            entMapping_pajak.setPajak_id(rs.getLong(PstMapping_pajak.fieldNames[PstMapping_pajak.FLD_PAJAK_ID]));
            entMapping_pajak.setKetetapan_id(rs.getLong(PstMapping_pajak.fieldNames[PstMapping_pajak.FLD_KETETAPAN_ID]));
        } catch (Exception e) {
        }
    }

    public static Vector listAll() {
        return list(0, 500, "", "");
    }

    /**
     * mlist mapping ketetapan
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
            String sql = "SELECT * FROM " + TBL_MAPPING_PAJAK;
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
                Mapping_pajak entMapping_pajak = new Mapping_pajak();
                resultToObject(rs, entMapping_pajak);
                lists.add(entMapping_pajak);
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

    public static boolean checkOID(long entMapping_pajakId) {
        DBResultSet dbrs = null;
        boolean result = false;
        try {
            String sql = "SELECT * FROM " + TBL_MAPPING_PAJAK + " WHERE "
                    + PstMapping_pajak.fieldNames[PstMapping_pajak.FLD_MAPPING_ID] + " = " + entMapping_pajakId;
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
            String sql = "SELECT COUNT(" + PstMapping_pajak.fieldNames[PstMapping_pajak.FLD_MAPPING_ID] + ") FROM " + TBL_MAPPING_PAJAK;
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
                    Mapping_pajak entMapping_pajak = (Mapping_pajak) list.get(ls);
                    if (oid == entMapping_pajak.getOID()) {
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
    
    public static JSONArray listJoin(int limitStart, int recordToGet, String whereClause, String order) {
        JSONArray data = new JSONArray();
        DBResultSet dbrs = null;
        try {
            String sql = ""+
                    "SELECT\n" +
                    "map.`MAPPING_ID`,\n" +
                    "pjk.`NAMA`,\n" +
                    "ktp.`JENIS_KETETAPAN_NAME`,\n" +
                    "ktp.JENIS_KETETAPAN_ID\n"+
                    "FROM\n" +
                    "`mapping_pajak` map\n" +
                    "INNER JOIN `jenis_pajak` pjk\n" +
                    " ON map.`PAJAK_ID` = pjk.`OID_JENIS`\n" +
                    "INNER JOIN `jenis_ketetapan` ktp\n" +
                    " ON map.`KETETAPAN_ID` = ktp.`JENIS_KETETAPAN_ID`";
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
                JSONObject list = new JSONObject();
                list.put("ID", rs.getString(1));
                list.put("NAMA", rs.getString(2));
                list.put("KETETAPAN", rs.getString(3));
                list.put("ID_KETETAPAN", rs.getString(4));
                data.put(list);
            }
            rs.close();
            return data;
        } catch (Exception e) {
            System.out.println(e);
        } finally {
            DBResultSet.close(dbrs);
        }
        return new JSONArray();
    }
}
