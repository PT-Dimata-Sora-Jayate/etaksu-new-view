package com.dimata.harisma.entity.masterdata;

import java.sql.*;
import com.dimata.util.lang.I_Language;
import com.dimata.qdep.db.*;
import com.dimata.qdep.entity.*;
import com.dimata.util.Command;
import java.util.Vector;
import org.json.JSONArray;
import org.json.JSONObject;

public class PstHrBanjar extends DBHandler implements I_DBInterface, I_DBType, I_PersintentExc, I_Language {

    public static final String TBL_HR_BANJAR = "hr_banjar";
    public static final int FLD_ID_BANJAR = 0;
    public static final int FLD_KD_BANJAR = 1;
    public static final int FLD_NAMA_BANJAR = 2;
    public static final int FLD_ID_KELURAHAN = 3;

    public static String[] fieldNames = {
        "ID_BANJAR",
        "KD_BANJAR",
        "NAMA_BANJAR",
        "ID_KELURAHAN"
    };

    public static int[] fieldTypes = {
        TYPE_LONG + TYPE_PK + TYPE_ID,
        TYPE_STRING,
        TYPE_STRING,
        TYPE_LONG
    };

    public PstHrBanjar() {
    }

    public PstHrBanjar(int i) throws DBException {
        super(new PstHrBanjar());
    }

    public PstHrBanjar(String sOid) throws DBException {
        super(new PstHrBanjar(0));
        if (!locate(sOid)) {
            throw new DBException(this, DBException.RECORD_NOT_FOUND);
        } else {
            return;
        }
    }

    public PstHrBanjar(long lOid) throws DBException {
        super(new PstHrBanjar(0));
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
        return TBL_HR_BANJAR;
    }

    public String[] getFieldNames() {
        return fieldNames;
    }

    public int[] getFieldTypes() {
        return fieldTypes;
    }

    public String getPersistentName() {
        return new PstHrBanjar().getClass().getName();
    }

    public static HrBanjar fetchExc(long oid) throws DBException {
        try {
            HrBanjar entHrBanjar = new HrBanjar();
            PstHrBanjar pstHrBanjar = new PstHrBanjar(oid);
            entHrBanjar.setOID(oid);
            entHrBanjar.setKdBanjar(pstHrBanjar.getString(FLD_KD_BANJAR));
            entHrBanjar.setNamaBanjar(pstHrBanjar.getString(FLD_NAMA_BANJAR));
            entHrBanjar.setIdKelurahan(pstHrBanjar.getlong(FLD_ID_KELURAHAN));
            return entHrBanjar;
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstHrBanjar(0), DBException.UNKNOWN);
        }
    }

    public long fetchExc(Entity entity) throws Exception {
        HrBanjar entHrBanjar = fetchExc(entity.getOID());
        entity = (Entity) entHrBanjar;
        return entHrBanjar.getOID();
    }

    public static synchronized long updateExc(HrBanjar entHrBanjar) throws DBException {
        try {
            if (entHrBanjar.getOID() != 0) {
                PstHrBanjar pstHrBanjar = new PstHrBanjar(entHrBanjar.getOID());
                pstHrBanjar.setString(FLD_KD_BANJAR, entHrBanjar.getKdBanjar());
                pstHrBanjar.setString(FLD_NAMA_BANJAR, entHrBanjar.getNamaBanjar());
                pstHrBanjar.setLong(FLD_ID_KELURAHAN, entHrBanjar.getIdKelurahan());
                pstHrBanjar.update();
                return entHrBanjar.getOID();
            }
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstHrBanjar(0), DBException.UNKNOWN);
        }
        return 0;
    }

    public long updateExc(Entity entity) throws Exception {
        return updateExc((HrBanjar) entity);
    }

    public static synchronized long deleteExc(long oid) throws DBException {
        try {
            PstHrBanjar pstHrBanjar = new PstHrBanjar(oid);
            pstHrBanjar.delete();
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstHrBanjar(0), DBException.UNKNOWN);
        }
        return oid;
    }

    public long deleteExc(Entity entity) throws Exception {
        if (entity == null) {
            throw new DBException(this, DBException.RECORD_NOT_FOUND);
        }
        return deleteExc(entity.getOID());
    }

    public static synchronized long insertExc(HrBanjar entHrBanjar) throws DBException {
        try {
            PstHrBanjar pstHrBanjar = new PstHrBanjar(0);
            pstHrBanjar.setString(FLD_KD_BANJAR, entHrBanjar.getKdBanjar());
            pstHrBanjar.setString(FLD_NAMA_BANJAR, entHrBanjar.getNamaBanjar());
            pstHrBanjar.setLong(FLD_ID_KELURAHAN, entHrBanjar.getIdKelurahan());
            pstHrBanjar.insert();
            entHrBanjar.setOID(pstHrBanjar.getlong(FLD_ID_BANJAR));
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstHrBanjar(0), DBException.UNKNOWN);
        }
        return entHrBanjar.getOID();
    }

    public long insertExc(Entity entity) throws Exception {
        return insertExc((HrBanjar) entity);
    }

    public static void resultToObject(ResultSet rs, HrBanjar entHrBanjar) {
        try {
            entHrBanjar.setOID(rs.getLong(PstHrBanjar.fieldNames[PstHrBanjar.FLD_ID_BANJAR]));
            entHrBanjar.setKdBanjar(rs.getString(PstHrBanjar.fieldNames[PstHrBanjar.FLD_KD_BANJAR]));
            entHrBanjar.setNamaBanjar(rs.getString(PstHrBanjar.fieldNames[PstHrBanjar.FLD_NAMA_BANJAR]));
            entHrBanjar.setIdKelurahan(rs.getLong(PstHrBanjar.fieldNames[PstHrBanjar.FLD_ID_KELURAHAN]));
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
            String sql = "SELECT * FROM " + TBL_HR_BANJAR;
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
                HrBanjar entHrBanjar = new HrBanjar();
                resultToObject(rs, entHrBanjar);
                lists.add(entHrBanjar);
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

    public static boolean checkOID(long entHrBanjarId) {
        DBResultSet dbrs = null;
        boolean result = false;
        try {
            String sql = "SELECT * FROM " + TBL_HR_BANJAR + " WHERE "
                    + PstHrBanjar.fieldNames[PstHrBanjar.FLD_ID_BANJAR] + " = " + entHrBanjarId;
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
            String sql = "SELECT COUNT(" + PstHrBanjar.fieldNames[PstHrBanjar.FLD_ID_BANJAR] + ") FROM " + TBL_HR_BANJAR;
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
                    HrBanjar entHrBanjar = (HrBanjar) list.get(ls);
                    if (oid == entHrBanjar.getOID()) {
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
        JSONArray lists = new JSONArray();
        DBResultSet dbrs = null;
        try {
            String sql = ""+
                    "SELECT\n" +
                    "banjar.`KD_BANJAR`,\n" +
                    "banjar.`NAMA_BANJAR`,\n" +
                    "kel.`NAMA_KELURAHAN`,\n" +
                    "kec.`NAMA_KECAM`,\n" +
                    "kab.`NAMA_KAB`,\n" +
                    "banjar.`ID_BANJAR`,\n" +
                    "kel.`ID_KELURAHAN`,\n" +
                    "kec.`ID_KECAM`,\n" +
                    "kab.`ID_KAB`"+
                    "FROM\n" +
                    "`hr_banjar` banjar\n" +
                    "INNER JOIN `hr_kelurahan` kel\n" +
                    " ON kel.`ID_KELURAHAN` = `banjar`.`ID_KELURAHAN`\n" +
                    "INNER JOIN `hr_kecamatan` kec\n" +
                    " ON kec.`ID_KECAM` = kel.`ID_KECAM`\n" +
                    "INNER JOIN `hr_kabupaten` kab\n" +
                    " ON kab.`ID_KAB` = kec.`ID_KAB`";
            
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
                data.put("KD_BANJAR", rs.getString(1));
                data.put("NAMA_BANJAR", rs.getString(2));
                data.put("NAMA_KEL", rs.getString(3));
                data.put("NAMA_KEC", rs.getString(4));
                data.put("NAMA_KAB", rs.getString(5));
                data.put("ID_BANJAR", rs.getString(6));
                data.put("ID_KEL", rs.getString(7));
                data.put("ID_KEC", rs.getString(8));
                data.put("ID_KAB", rs.getString(9));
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
    
    public static int getKode(int limitStart, int recordToGet, String whereClause, String order) {
        int kode = 0;
        DBResultSet dbrs = null;
        try {
            String sql = ""+
                    "SELECT\n" +
                    "banjar.`KD_BANJAR`\n" +
                    "FROM `hr_banjar` banjar\n";
            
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
                kode = rs.getInt(1);
            }
            rs.close();
            return kode;
        } catch (Exception e) {
            System.out.println(e);
        } finally {
            DBResultSet.close(dbrs);
        }
        return kode;
    }
}
