package com.dimata.iklan.entity.jenis_rek;


import java.sql.*;
import com.dimata.util.lang.I_Language;
import com.dimata.qdep.db.*;
import com.dimata.qdep.entity.*;
import com.dimata.util.Command;
import java.util.Vector;
import org.json.JSONArray;
import org.json.JSONObject;

public class PstRekJenis extends DBHandler implements I_DBInterface, I_DBType, I_PersintentExc, I_Language {

    public static final String TBL_REK_JENIS = "reklame_jenis";
    public static final int FLD_REK_JENIS_ID = 0;
    public static final int FLD_KODE_REK_JENIS = 1;
    public static final int FLD_NAMA_REK_JENIS = 2;
    public static final int FLD_TARIF_REK_JENIS = 3;
    public static final int FLD_CREATE_DATE = 4;
    public static final int FLD_EDIT_DATE = 5;
    public static final int FLD_ID_KATEGORI = 6;

    public static String[] fieldNames = {
        "REK_JENIS_ID",
        "KODE_REK_JENIS",
        "NAMA_REK_JENIS",
        "TARIF_REK_JENIS",
        "CREATE_DATE",
        "EDIT_DATE",
        "ID_KATEGORI"
    };

    public static int[] fieldTypes = {
        TYPE_LONG + TYPE_PK + TYPE_ID,
        TYPE_STRING,
        TYPE_STRING,
        TYPE_INT,
        TYPE_DATE,
        TYPE_DATE,
        TYPE_LONG
    };

    public PstRekJenis() {
    }

    public PstRekJenis(int i) throws DBException {
        super(new PstRekJenis());
    }

    public PstRekJenis(String sOid) throws DBException {
        super(new PstRekJenis(0));
        if (!locate(sOid)) {
            throw new DBException(this, DBException.RECORD_NOT_FOUND);
        } else {
            return;
        }
    }

    public PstRekJenis(long lOid) throws DBException {
        super(new PstRekJenis(0));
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
        return TBL_REK_JENIS;
    }

    public String[] getFieldNames() {
        return fieldNames;
    }

    public int[] getFieldTypes() {
        return fieldTypes;
    }

    public String getPersistentName() {
        return new PstRekJenis().getClass().getName();
    }

    /**
     * get data jenis pajak berdasarkan oid
     * @param oid
     * @return
     * @throws DBException 
     */
    public static RekJenis fetchExc(long oid) throws DBException {
        try {
            RekJenis entRekJenis = new RekJenis();
            PstRekJenis pstRekJenis = new PstRekJenis(oid);
            entRekJenis.setOID(oid);
            entRekJenis.setKode_rek_jenis(pstRekJenis.getString(FLD_KODE_REK_JENIS));
            entRekJenis.setNama_rek_jenis(pstRekJenis.getString(FLD_NAMA_REK_JENIS));
            entRekJenis.setTarif_rek_jenis(pstRekJenis.getInt(FLD_TARIF_REK_JENIS));
            entRekJenis.setCreate_date(pstRekJenis.getDate(FLD_CREATE_DATE));
            entRekJenis.setEdit_date(pstRekJenis.getDate(FLD_EDIT_DATE));
            entRekJenis.setId_kategori(pstRekJenis.getlong(FLD_ID_KATEGORI));
            return entRekJenis;
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstRekJenis(0), DBException.UNKNOWN);
        }
    }

    public long fetchExc(Entity entity) throws Exception {
        RekJenis entRekJenis = fetchExc(entity.getOID());
        entity = (Entity) entRekJenis;
        return entRekJenis.getOID();
    }

    public static synchronized long updateExc(RekJenis entRekJenis) throws DBException {
        try {
            if (entRekJenis.getOID() != 0) {
                PstRekJenis pstRekJenis = new PstRekJenis(entRekJenis.getOID());
                pstRekJenis.setString(FLD_KODE_REK_JENIS, entRekJenis.getKode_rek_jenis());
                pstRekJenis.setString(FLD_NAMA_REK_JENIS, entRekJenis.getNama_rek_jenis());
                pstRekJenis.setInt(FLD_TARIF_REK_JENIS, entRekJenis.getTarif_rek_jenis());
                pstRekJenis.setDate(FLD_CREATE_DATE, entRekJenis.getCreate_date());
                pstRekJenis.setDate(FLD_EDIT_DATE, entRekJenis.getEdit_date());
                pstRekJenis.setLong(FLD_EDIT_DATE,entRekJenis.getId_kategori());
                pstRekJenis.update();
                return entRekJenis.getOID();
            }
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstRekJenis(0), DBException.UNKNOWN);
        }
        return 0;
    }
    
    //update jenis entRekJenis
     public static synchronized long updateJenis(RekJenis entRekJenis) throws DBException {
        try {
            if (entRekJenis.getOID() != 0) {
                PstRekJenis pstRekJenis = new PstRekJenis(entRekJenis.getOID());
                pstRekJenis.setString(FLD_KODE_REK_JENIS, entRekJenis.getKode_rek_jenis());
                pstRekJenis.setString(FLD_NAMA_REK_JENIS, entRekJenis.getNama_rek_jenis());
                pstRekJenis.setInt(FLD_TARIF_REK_JENIS, entRekJenis.getTarif_rek_jenis());
                pstRekJenis.setDate(FLD_EDIT_DATE, entRekJenis.getEdit_date());
                pstRekJenis.setLong(FLD_ID_KATEGORI,entRekJenis.getId_kategori());
                pstRekJenis.update();
                return entRekJenis.getOID();
            }
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstRekJenis(0), DBException.UNKNOWN);
        }
        return 0;
    }

    public long updateExc(Entity entity) throws Exception {
        return updateExc((RekJenis) entity);
    }

    public static synchronized long deleteExc(long oid) throws DBException {
        try {
            PstRekJenis pstRekJenis = new PstRekJenis(oid);
            pstRekJenis.delete();
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstRekJenis(0), DBException.UNKNOWN);
        }
        return oid;
    }

    public long deleteExc(Entity entity) throws Exception {
        if (entity == null) {
            throw new DBException(this, DBException.RECORD_NOT_FOUND);
        }
        return deleteExc(entity.getOID());
    }

    public static synchronized long insertExc(RekJenis entRekJenis) throws DBException {
        try {
            PstRekJenis pstRekJenis = new PstRekJenis(0);
            pstRekJenis.setString(FLD_KODE_REK_JENIS, entRekJenis.getKode_rek_jenis());
            pstRekJenis.setString(FLD_NAMA_REK_JENIS, entRekJenis.getNama_rek_jenis());
            pstRekJenis.setInt(FLD_TARIF_REK_JENIS, entRekJenis.getTarif_rek_jenis());
            pstRekJenis.setDate(FLD_CREATE_DATE, entRekJenis.getCreate_date());
            pstRekJenis.setDate(FLD_EDIT_DATE, entRekJenis.getEdit_date());
            pstRekJenis.setLong(FLD_EDIT_DATE,entRekJenis.getId_kategori());
            pstRekJenis.insert();
            entRekJenis.setOID(pstRekJenis.getlong(FLD_REK_JENIS_ID));
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstRekJenis(0), DBException.UNKNOWN);
        }
        return entRekJenis.getOID();
    }

    public long insertExc(Entity entity) throws Exception {
        return insertExc((RekJenis) entity);
    }

    public static void resultToObject(ResultSet rs, RekJenis entRekJenis) {
        try {
            entRekJenis.setOID(rs.getLong(PstRekJenis.fieldNames[PstRekJenis.FLD_REK_JENIS_ID]));
            entRekJenis.setKode_rek_jenis(rs.getString(PstRekJenis.fieldNames[PstRekJenis.FLD_KODE_REK_JENIS]));
            entRekJenis.setNama_rek_jenis(rs.getString(PstRekJenis.fieldNames[PstRekJenis.FLD_NAMA_REK_JENIS]));
            entRekJenis.setTarif_rek_jenis(rs.getInt(PstRekJenis.fieldNames[PstRekJenis.FLD_TARIF_REK_JENIS]));
            entRekJenis.setCreate_date(rs.getDate(PstRekJenis.fieldNames[PstRekJenis.FLD_CREATE_DATE]));
            entRekJenis.setEdit_date(rs.getDate(PstRekJenis.fieldNames[PstRekJenis.FLD_EDIT_DATE]));
            entRekJenis.setId_kategori(rs.getLong(PstRekJenis.fieldNames[PstRekJenis.FLD_ID_KATEGORI]));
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
            String sql = "SELECT * FROM " + TBL_REK_JENIS;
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
                RekJenis entRekJenis = new RekJenis();
                resultToObject(rs, entRekJenis);
                lists.add(entRekJenis);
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
    
    public static JSONArray listJoin(int limitStart, int recordToGet, String whereClause, String order) {
        JSONArray lists = new JSONArray();
        DBResultSet dbrs = null;
        try {
            String sql = ""+
                        "select\n" +
                        "rekjns.`REK_JENIS_ID`,\n" +
                        "rekjns.`KODE_REK_JENIS`,\n" +
                        "rekjns.`NAMA_REK_JENIS`,\n" +
                        "rekjns.`TARIF_REK_JENIS`,\n" +
                        "rekjns.`CREATE_DATE`,\n" +
                        "rekjns.`EDIT_DATE`,\n" +
                        "rekkat.`NAMA`\n" +
                        "from\n" +
                        "`reklame_jenis` rekjns\n" +
                        "inner join `reklame_kategori` rekkat\n" +
                        " on `rekkat`.`ID_KATEGORI` = `rekjns`.`ID_KATEGORI`";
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
                data.put("OID", rs.getString(1));
                data.put("KODEREK", rs.getString(2));
                data.put("NAMAREK", rs.getString(3));
                data.put("TARIF", rs.getString(4));
                data.put("CREATEDATE", rs.getString(5));
                data.put("EDITDATE", rs.getString(6));
                data.put("KATEGORI", rs.getString(7));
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
    
    //========================get data jenis where periode=======================
    public static Vector getPeriode(long oidJenis,String nStrategis) {
        Vector lists = new Vector();
        DBResultSet dbrs = null;
        try {
            String sql = ""
                    + "SELECT "
                    + PstRekJenis.TBL_REK_JENIS+"."+PstRekJenis.fieldNames[PstRekJenis.FLD_REK_JENIS_ID] +","//`reklame_jenis`.`REK_JENIS_ID`,"
                    + PstRekJenis.TBL_REK_JENIS+"."+PstRekJenis.fieldNames[PstRekJenis.FLD_NAMA_REK_JENIS] +","//"`reklame_jenis`.`NAMA_REK_JENIS`,"
                    + PstRekJenis.TBL_REK_JENIS+"."+PstRekJenis.fieldNames[PstRekJenis.FLD_KODE_REK_JENIS] +","//"`reklame_jenis`.`KODE_REK_JENIS`,"
                    + PstRekJenis.TBL_REK_JENIS+"."+PstRekJenis.fieldNames[PstRekJenis.FLD_TARIF_REK_JENIS] +","//"`reklame_jenis`.`TARIF_REK_JENIS`,"
                    + PstRekJenis.TBL_REK_JENIS+"."+PstRekJenis.fieldNames[PstRekJenis.FLD_CREATE_DATE] +","//"`reklame_jenis`.`CREATE_DATE`,"
                    + PstRekJenis.TBL_REK_JENIS+"."+PstRekJenis.fieldNames[PstRekJenis.FLD_EDIT_DATE] +" "//"`reklame_jenis`.`EDIT_DATE` "
                    + "FROM `reklame_master_detail` " +
                    "INNER JOIN `reklame_master_main`" +
                    "ON `reklame_master_detail`.`REK_MAIN_ID` = `reklame_master_main`.`REK_MAIN_ID`" +
                    "INNER JOIN `reklame_jenis`" +
                    "ON `reklame_jenis`.`REK_JENIS_ID` = `reklame_master_main`.`REK_JENIS_ID`" +
                    "WHERE `reklame_master_detail`.`PERIODE_ID` = "+oidJenis+
                    " AND `reklame_master_main`.`REK_LOKASI_ID` = "+nStrategis
                    + "  GROUP BY `reklame_jenis`.`REK_JENIS_ID`";
            dbrs = DBHandler.execQueryResult(sql);
            ResultSet rs = dbrs.getResultSet();
            while (rs.next()) {
                RekJenis entRekJenis = new RekJenis();
                resultToObject(rs, entRekJenis);
                lists.add(entRekJenis);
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
    //====================end get data jenis where periode=======================

    public static boolean checkOID(long entRekJenisId) {
        DBResultSet dbrs = null;
        boolean result = false;
        try {
            String sql = "SELECT * FROM " + TBL_REK_JENIS + " WHERE "
                    + PstRekJenis.fieldNames[PstRekJenis.FLD_REK_JENIS_ID] + " = " + entRekJenisId;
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
            String sql = "SELECT COUNT(" + PstRekJenis.fieldNames[PstRekJenis.FLD_REK_JENIS_ID] + ") FROM " + TBL_REK_JENIS;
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
                    RekJenis entRekJenis = (RekJenis) list.get(ls);
                    if (oid == entRekJenis.getOID()) {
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
