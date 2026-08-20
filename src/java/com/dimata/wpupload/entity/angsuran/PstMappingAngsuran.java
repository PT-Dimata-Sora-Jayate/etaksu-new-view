package com.dimata.wpupload.entity.angsuran;


import java.sql.*;
import com.dimata.util.lang.I_Language;
import com.dimata.qdep.db.*;
import com.dimata.qdep.entity.*;
import com.dimata.util.Command;
import java.util.Vector;
import org.json.JSONArray;
import org.json.JSONObject;

public class PstMappingAngsuran extends DBHandler implements I_DBInterface, I_DBType, I_PersintentExc, I_Language {

    public static final String TBL_MAPPING_ANGSURAN = "mapping_angsuran";
    public static final int FLD_ID_ANGSUR = 0;
    public static final int FLD_ID_SPTPD = 1;
    public static final int FLD_ID_PARENT = 2;

    public static String[] fieldNames = {
        "ID_ANGSUR",
        "ID_SPTPD",
        "ID_PARENT"
    };

    public static int[] fieldTypes = {
        TYPE_LONG + TYPE_PK + TYPE_ID,
        TYPE_LONG,
        TYPE_LONG
    };

    public PstMappingAngsuran() {
    }

    public PstMappingAngsuran(int i) throws DBException {
        super(new PstMappingAngsuran());
    }

    public PstMappingAngsuran(String sOid) throws DBException {
        super(new PstMappingAngsuran(0));
        if (!locate(sOid)) {
            throw new DBException(this, DBException.RECORD_NOT_FOUND);
        } else {
            return;
        }
    }

    public PstMappingAngsuran(long lOid) throws DBException {
        super(new PstMappingAngsuran(0));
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
        return TBL_MAPPING_ANGSURAN;
    }

    public String[] getFieldNames() {
        return fieldNames;
    }

    public int[] getFieldTypes() {
        return fieldTypes;
    }

    public String getPersistentName() {
        return new PstMappingAngsuran().getClass().getName();
    }

    public static MappingAngsuran fetchExc(long oid) throws DBException {
        try {
            MappingAngsuran entMappingAngsuran = new MappingAngsuran();
            PstMappingAngsuran pstMappingAngsuran = new PstMappingAngsuran(oid);
            entMappingAngsuran.setOID(oid);
            entMappingAngsuran.setIdSptpd(pstMappingAngsuran.getLong(FLD_ID_SPTPD));
            entMappingAngsuran.setIdParent(pstMappingAngsuran.getLong(FLD_ID_PARENT));
            return entMappingAngsuran;
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstMappingAngsuran(0), DBException.UNKNOWN);
        }
    }

    public long fetchExc(Entity entity) throws Exception {
        MappingAngsuran entMappingAngsuran = fetchExc(entity.getOID());
        entity = (Entity) entMappingAngsuran;
        return entMappingAngsuran.getOID();
    }

    public static synchronized long updateExc(MappingAngsuran entMappingAngsuran) throws DBException {
        try {
            if (entMappingAngsuran.getOID() != 0) {
                PstMappingAngsuran pstMappingAngsuran = new PstMappingAngsuran(entMappingAngsuran.getOID());
                pstMappingAngsuran.setLong(FLD_ID_SPTPD, entMappingAngsuran.getIdSptpd());
                pstMappingAngsuran.setLong(FLD_ID_PARENT, entMappingAngsuran.getIdParent());
                pstMappingAngsuran.update();
                return entMappingAngsuran.getOID();
            }
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstMappingAngsuran(0), DBException.UNKNOWN);
        }
        return 0;
    }

    public long updateExc(Entity entity) throws Exception {
        return updateExc((MappingAngsuran) entity);
    }

    public static synchronized long deleteExc(long oid) throws DBException {
        try {
            PstMappingAngsuran pstMappingAngsuran = new PstMappingAngsuran(oid);
            pstMappingAngsuran.delete();
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstMappingAngsuran(0), DBException.UNKNOWN);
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
     * insert untuk mapping angsuran
     * @param entMappingAngsuran
     * @return
     * @throws DBException 
     */
    public static synchronized long insertExc(MappingAngsuran entMappingAngsuran) throws DBException {
        try {
            PstMappingAngsuran pstMappingAngsuran = new PstMappingAngsuran(0);
            pstMappingAngsuran.setLong(FLD_ID_SPTPD, entMappingAngsuran.getIdSptpd());
            pstMappingAngsuran.setLong(FLD_ID_PARENT, entMappingAngsuran.getIdParent());
            pstMappingAngsuran.insert();
            entMappingAngsuran.setOID(pstMappingAngsuran.getLong(FLD_ID_ANGSUR));
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstMappingAngsuran(0), DBException.UNKNOWN);
        }
        return entMappingAngsuran.getOID();
    }

    public long insertExc(Entity entity) throws Exception {
        return insertExc((MappingAngsuran) entity);
    }

    public static void resultToObject(ResultSet rs, MappingAngsuran entMappingAngsuran) {
        try {
            entMappingAngsuran.setOID(rs.getLong(PstMappingAngsuran.fieldNames[PstMappingAngsuran.FLD_ID_ANGSUR]));
            entMappingAngsuran.setIdSptpd(rs.getLong(PstMappingAngsuran.fieldNames[PstMappingAngsuran.FLD_ID_SPTPD]));
            entMappingAngsuran.setIdParent(rs.getLong(PstMappingAngsuran.fieldNames[PstMappingAngsuran.FLD_ID_PARENT]));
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
            String sql = "SELECT * FROM " + TBL_MAPPING_ANGSURAN;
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
                MappingAngsuran entMappingAngsuran = new MappingAngsuran();
                resultToObject(rs, entMappingAngsuran);
                lists.add(entMappingAngsuran);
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

    public static boolean checkOID(long entMappingAngsuranId) {
        DBResultSet dbrs = null;
        boolean result = false;
        try {
            String sql = "SELECT * FROM " + TBL_MAPPING_ANGSURAN + " WHERE "
                    + PstMappingAngsuran.fieldNames[PstMappingAngsuran.FLD_ID_ANGSUR] + " = " + entMappingAngsuranId;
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
            String sql = "SELECT COUNT(" + PstMappingAngsuran.fieldNames[PstMappingAngsuran.FLD_ID_ANGSUR] + ") FROM " + TBL_MAPPING_ANGSURAN;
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
                    MappingAngsuran entMappingAngsuran = (MappingAngsuran) list.get(ls);
                    if (oid == entMappingAngsuran.getOID()) {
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
    
    //mencari tagihan angsuran sudah bayar
    public static JSONArray angSdhbayar(int limitStart, int recordToGet, String whereClause, String order){
        JSONArray lists = new JSONArray();
        DBResultSet dbrs = null;
        try {
            String sql = ""+
                    "SELECT\n" +
                    "DATE(byr.`TGL_TX`),\n" +
                    "byr.`TAGIHAN`\n" +
                    "FROM \n" +
                    "`mapping_angsuran` angsur\n" +
                    "INNER JOIN `view_e_sptpd` tgh\n" +
                    " ON tgh.`KODE_ID_ESPTPD` = angsur.`ID_SPTPD`\n" +
                    "INNER JOIN `integrasi_pembayaran_phr_bank` byr\n" +
                    " ON byr.`NO_ID` = angsur.`ID_SPTPD`";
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
                data.put("TGLBAYAR",rs.getString(1));
                data.put("JMLHBAYAR",rs.getString(2));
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
    
    public static long delByIdChild(int limitStart, int recordToGet, String whereClause, String order) {
        long oid = 0;
        DBResultSet dbrs = null;
        try {
            String sql = ""+
                    "DELETE\n" +
                    "FROM\n" +
                    "  `tbpdamtabanan`.`mapping_angsuran`\n";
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
            DBHandler.execUpdate(sql);
            oid = 1;
            return oid;
        } catch (Exception e) {
            System.out.println(e);
        } finally {
            DBResultSet.close(dbrs);
        }
        return oid;
    }
}
