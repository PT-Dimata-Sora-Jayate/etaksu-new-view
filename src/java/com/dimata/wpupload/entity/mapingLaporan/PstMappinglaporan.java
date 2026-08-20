package com.dimata.wpupload.entity.mapingLaporan;


import java.sql.*;
import com.dimata.util.lang.I_Language;
import com.dimata.qdep.db.*;
import com.dimata.qdep.entity.*;
import com.dimata.util.Command;
import java.util.Vector;
import org.json.JSONArray;
import org.json.JSONObject;

public class PstMappinglaporan extends DBHandler implements I_DBInterface, I_DBType, I_PersintentExc, I_Language {

    public static final String TBL_MAPPINGLAPORAN = "mapping_laporan";
    public static final int FLD_MAPPING_OID_LAPORAN = 0;
    public static final int FLD_OID_PAJAK = 1;
    public static final int FLD_OID_KETETAPAN = 2;
    public static final int FLD_OID_LAPORAN = 3;
    public static final int FLD_ID_KETETAPAN = 4;

    public static String[] fieldNames = {
        "MAPPING_OID_LAPORAN",
        "OID_PAJAK",
        "OID_KETETAPAN",
        "OID_LAPORAN",
        "ID_KETETAPAN"
    };

    public static int[] fieldTypes = {
        TYPE_LONG + TYPE_PK + TYPE_ID,
        TYPE_LONG,
        TYPE_LONG,
        TYPE_LONG,
        TYPE_LONG
    };

    public PstMappinglaporan() {
    }

    public PstMappinglaporan(int i) throws DBException {
        super(new PstMappinglaporan());
    }

    public PstMappinglaporan(String sOid) throws DBException {
        super(new PstMappinglaporan(0));
        if (!locate(sOid)) {
            throw new DBException(this, DBException.RECORD_NOT_FOUND);
        } else {
            return;
        }
    }

    public PstMappinglaporan(long lOid) throws DBException {
        super(new PstMappinglaporan(0));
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
        return TBL_MAPPINGLAPORAN;
    }

    public String[] getFieldNames() {
        return fieldNames;
    }

    public int[] getFieldTypes() {
        return fieldTypes;
    }

    public String getPersistentName() {
        return new PstMappinglaporan().getClass().getName();
    }

    public static Mappinglaporan fetchExc(long oid) throws DBException {
        try {
            Mappinglaporan entMappinglaporan = new Mappinglaporan();
            PstMappinglaporan pstMappinglaporan = new PstMappinglaporan(oid);
            entMappinglaporan.setOID(oid);
            entMappinglaporan.setOid_pajak(pstMappinglaporan.getlong(FLD_OID_PAJAK));
            entMappinglaporan.setOid_ketetapan(pstMappinglaporan.getlong(FLD_OID_KETETAPAN));
            entMappinglaporan.setOid_laporan(pstMappinglaporan.getlong(FLD_OID_LAPORAN));
            return entMappinglaporan;
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstMappinglaporan(0), DBException.UNKNOWN);
        }
    }

    public long fetchExc(Entity entity) throws Exception {
        Mappinglaporan entMappinglaporan = fetchExc(entity.getOID());
        entity = (Entity) entMappinglaporan;
        return entMappinglaporan.getOID();
    }

    public static synchronized long updateExc(Mappinglaporan entMappinglaporan) throws DBException {
        try {
            if (entMappinglaporan.getOID() != 0) {
                PstMappinglaporan pstMappinglaporan = new PstMappinglaporan(entMappinglaporan.getOID());
                pstMappinglaporan.setLong(FLD_OID_PAJAK, entMappinglaporan.getOid_pajak());
                pstMappinglaporan.setLong(FLD_OID_KETETAPAN, entMappinglaporan.getOid_ketetapan());
                pstMappinglaporan.setLong(FLD_OID_LAPORAN, entMappinglaporan.getOid_laporan());
                pstMappinglaporan.update();
                return entMappinglaporan.getOID();
            }
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstMappinglaporan(0), DBException.UNKNOWN);
        }
        return 0;
    }

    public long updateExc(Entity entity) throws Exception {
        return updateExc((Mappinglaporan) entity);
    }

    public static synchronized long deleteExc(long oid) throws DBException {
        try {
            PstMappinglaporan pstMappinglaporan = new PstMappinglaporan(oid);
            pstMappinglaporan.delete();
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstMappinglaporan(0), DBException.UNKNOWN);
        }
        return oid;
    }

    public long deleteExc(Entity entity) throws Exception {
        if (entity == null) {
            throw new DBException(this, DBException.RECORD_NOT_FOUND);
        }
        return deleteExc(entity.getOID());
    }

    public static synchronized long insertExc(Mappinglaporan entMappinglaporan) throws DBException {
        try {
            PstMappinglaporan pstMappinglaporan = new PstMappinglaporan(0);
            pstMappinglaporan.setLong(FLD_OID_PAJAK, entMappinglaporan.getOid_pajak());
            pstMappinglaporan.setLong(FLD_OID_KETETAPAN, entMappinglaporan.getOid_ketetapan());
            pstMappinglaporan.setLong(FLD_OID_LAPORAN, entMappinglaporan.getOid_laporan());
            pstMappinglaporan.insert();
            entMappinglaporan.setOID(pstMappinglaporan.getlong(FLD_MAPPING_OID_LAPORAN));
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstMappinglaporan(0), DBException.UNKNOWN);
        }
        return entMappinglaporan.getOID();
    }

    public long insertExc(Entity entity) throws Exception {
        return insertExc((Mappinglaporan) entity);
    }

    public static void resultToObject(ResultSet rs, Mappinglaporan entMappinglaporan) {
        try {
            entMappinglaporan.setOID(rs.getLong(PstMappinglaporan.fieldNames[PstMappinglaporan.FLD_MAPPING_OID_LAPORAN]));
            entMappinglaporan.setOid_pajak(rs.getLong(PstMappinglaporan.fieldNames[PstMappinglaporan.FLD_OID_PAJAK]));
            entMappinglaporan.setOid_ketetapan(rs.getLong(PstMappinglaporan.fieldNames[PstMappinglaporan.FLD_OID_KETETAPAN]));
            entMappinglaporan.setOid_laporan(rs.getLong(PstMappinglaporan.fieldNames[PstMappinglaporan.FLD_OID_LAPORAN]));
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
            String sql = "SELECT * FROM " + TBL_MAPPINGLAPORAN;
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
                Mappinglaporan entMappinglaporan = new Mappinglaporan();
                resultToObject(rs, entMappinglaporan);
                lists.add(entMappinglaporan);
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

    public static boolean checkOID(long entMappinglaporanId) {
        DBResultSet dbrs = null;
        boolean result = false;
        try {
            String sql = "SELECT * FROM " + TBL_MAPPINGLAPORAN + " WHERE "
                    + PstMappinglaporan.fieldNames[PstMappinglaporan.FLD_MAPPING_OID_LAPORAN] + " = " + entMappinglaporanId;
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
            String sql = "SELECT COUNT(" + PstMappinglaporan.fieldNames[PstMappinglaporan.FLD_MAPPING_OID_LAPORAN] + ") FROM " + TBL_MAPPINGLAPORAN;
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
                    Mappinglaporan entMappinglaporan = (Mappinglaporan) list.get(ls);
                    if (oid == entMappinglaporan.getOID()) {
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
                        "select\n" +
                        "mapdoc.`MAPPING_OID_LAPORAN`,\n" +
                        "pjk.`NAMA`,\n" +
                        "kete.`JENIS_KETETAPAN_NAME`,\n" +
                        "docmas.`DOC_TITLE`,\n" +
                        "mapdoc.`OID_LAPORAN`\n" +
                        "from\n" +
                        "`mapping_laporan` mapdoc \n" +
                        "inner join `jenis_pajak` pjk\n" +
                        " on pjk.`OID_JENIS` = mapdoc.`OID_PAJAK`\n" +
                        "inner join `jenis_ketetapan` kete\n" +
                        " on mapdoc.`OID_KETETAPAN` = kete.`JENIS_KETETAPAN_ID`\n" +
                        "inner join `hr_doc_master` docmas\n" +
                        " on mapdoc.`OID_LAPORAN` = docmas.`DOC_MASTER_ID`";
            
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
                data.put("MAP_OID", rs.getString(1));
                data.put("NAMA_PAJAK", rs.getString(2));
                data.put("JNS_KETETAPAN", rs.getString(3));
                data.put("DOC_NAME", rs.getString(4));
                data.put("OID_LAPORAN", rs.getString(5));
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
    
        public static JSONArray getPaymentPrice(int limitStart, int recordToGet, String whereClause, String order) {
        JSONArray lists = new JSONArray();
        DBResultSet dbrs = null;
        try {
            String sql = ""+
                        "select\n" +
                        "KODE_SKPD_PARENT,\n" +
                        "KODE_SKPD,\n" +
                        "TYPE_LAPOR,\n" +
                        "DOC_TITLE,\n" +
                        "HARUS_DIBAYAR,\n" +
                        "OID_LAPORAN\n" +
                        "from (\n" +
                        "select\n" +
                        "main.`KODE_SKPD` as KODE_SKPD_PARENT,\n" +
                        "main.`KODE_SKPD` as KODE_SKPD,\n" +
                        "tgh.`TYPE_LAPORAN` as TYPE_LAPOR,\n" +
                        "docmas.`DOC_TITLE`,\n" +
                        "tgh.`HARUS_DIBAYAR`,\n" +
                        "mlap.`OID_LAPORAN`\n" +
                        "from `reklame_skpd_main` main \n" +
                        "inner join `view_e_sptpd` tgh\n" +
                        " on tgh.`KODE_ID_ESPTPD` = main.`KODE_SKPD`\n" +
                        "inner join `mapping_laporan` mlap\n" +
                        " on mlap.`ID_KETETAPAN` = tgh.`TYPE_LAPORAN`\n" +
                        "INNER JOIN `hr_doc_master` docmas\n" +
                        " ON docmas.`DOC_MASTER_ID` = mlap.`OID_LAPORAN`\n" +
                        " \n" +
                        "union\n" +
                        "\n" +
                        "select\n" +
                        "denda.`KODE_SKPD_DENDA` as KODE_SKPD_PARENT,\n" +
                        "main.`KODE_SKPD` as KODE_SKPD,\n" +
                        "tgh.`TYPE_LAPORAN` AS TYPE_LAPOR,\n" +
                        "docmas.`DOC_TITLE`,\n" +
                        "tgh.`HARUS_DIBAYAR`,\n" +
                        "mlap.`OID_LAPORAN`\n" +
                        "from `reklame_denda` denda\n" +
                        "inner join `reklame_skpd_main` main\n" +
                        " on main.`SKPD_MAIN_ID` = denda.`SKPD_MAIN_ID`\n" +
                        "INNER JOIN `view_e_sptpd` tgh\n" +
                        " ON denda.`KODE_SKPD_DENDA` = tgh.`KODE_ID_ESPTPD`\n" +
                        "INNER JOIN `mapping_laporan` mlap\n" +
                        " ON mlap.`ID_KETETAPAN` = tgh.`TYPE_LAPORAN`\n" +
                        "INNER JOIN `hr_doc_master` docmas\n" +
                        " ON docmas.`DOC_MASTER_ID` = mlap.`OID_LAPORAN`\n" +
                        "\n" +
                        "UNION\n" +
                        "\n" +
                        "SELECT\n" +
                        "jbb.`KODE_SKPD` AS KODE_SKPD_PARENT,\n" +
                        "main.`KODE_SKPD` AS KODE_SKPD,\n" +
                        "tgh.`TYPE_LAPORAN` AS TYPE_LAPOR,\n" +
                        "docmas.`DOC_TITLE`,\n" +
                        "tgh.`HARUS_DIBAYAR`,\n" +
                        "mlap.`OID_LAPORAN`\n" +
                        "FROM `reklame_jbb` jbb\n" +
                        "INNER JOIN `reklame_skpd_main` main\n" +
                        " ON main.`SKPD_MAIN_ID` = jbb.`SKPD_MAIN_ID`\n" +
                        "INNER JOIN `view_e_sptpd` tgh\n" +
                        " ON jbb.`KODE_SKPD` = tgh.`KODE_ID_ESPTPD`\n" +
                        "INNER JOIN `mapping_laporan` mlap\n" +
                        " ON mlap.`ID_KETETAPAN` = tgh.`TYPE_LAPORAN` \n" +
                        "inner join `hr_doc_master` docmas\n" +
                        " on docmas.`DOC_MASTER_ID` = mlap.`OID_LAPORAN`\n" +
                        " \n" +
                        " )view_e_sptpd";
            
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
                data.put("KODE_SKPD_PARENT", rs.getString(1));
                data.put("KODE_SKPD", rs.getString(2));
                data.put("TYPE_LAPOR", rs.getString(3));
                data.put("DOC_TITLE", rs.getString(4));
                data.put("HARUS_DIBAYAR", rs.getString(5));
                data.put("OID_LAPORAN", rs.getString(6));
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
