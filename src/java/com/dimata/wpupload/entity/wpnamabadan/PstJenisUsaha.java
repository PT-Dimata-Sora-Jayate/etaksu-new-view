/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.dimata.wpupload.entity.wpnamabadan;

import com.dimata.qdep.db.DBException;
import com.dimata.qdep.db.DBHandler;
import com.dimata.qdep.db.DBResultSet;
import com.dimata.qdep.db.I_DBInterface;
import com.dimata.qdep.db.I_DBType;
import static com.dimata.qdep.db.I_DBType.TYPE_INT;
import static com.dimata.qdep.db.I_DBType.TYPE_LONG;
import static com.dimata.qdep.db.I_DBType.TYPE_STRING;
import com.dimata.qdep.entity.Entity;
import com.dimata.qdep.entity.I_PersintentExc;
import com.dimata.util.Command;
import com.dimata.util.lang.I_Language;
import java.sql.ResultSet;
import java.util.Vector;
import org.json.JSONArray;
import org.json.JSONObject;

/**
 *
 * @author Ardiadi
 */
public class PstJenisUsaha extends DBHandler implements I_DBInterface, I_DBType, I_PersintentExc, I_Language {

    public static final String TBL_JENIS_USAHA = "tb_jenis";
    public static final int FLD_NOMER = 0;
    public static final int FLD_KODE= 1;
    public static final int FLD_NAMA = 2;
    public static final int FLD_JENIS_PAJAK_ID = 3;
    public static final int FLD_REKENING = 4;
    

    public static String[] fieldNames = {
        "nomor",
        "kode",
        "nama",
        "JENIS_PAJAK_ID",
        "REKENING"
    };

    public static int[] fieldTypes = {
        TYPE_LONG + TYPE_PK ,
        TYPE_STRING,
        TYPE_STRING,
        TYPE_LONG,
        TYPE_STRING
    };

    public PstJenisUsaha() {
    }

    public PstJenisUsaha(int i) throws DBException {
        super(new PstJenisUsaha());
    }

    public PstJenisUsaha(String sOid) throws DBException {
        super(new PstJenisUsaha(0));
        if (!locate(sOid)) {
            throw new DBException(this, DBException.RECORD_NOT_FOUND);
        } else {
            return;
        }
    }

    public PstJenisUsaha(long lOid) throws DBException {
        super(new PstJenisUsaha(0));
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
        return TBL_JENIS_USAHA;
    }

    public String[] getFieldNames() {
        return fieldNames;
    }

    public int[] getFieldTypes() {
        return fieldTypes;
    }

    public String getPersistentName() {
        return new PstNamaBadan().getClass().getName();
    }

    public static JenisUsaha fetchExc(long oid) throws DBException {
        try {
            JenisUsaha entJenisUsaha = new JenisUsaha();
            PstJenisUsaha pstJenisUsaha = new PstJenisUsaha(oid);
            entJenisUsaha.setNomer(pstJenisUsaha.getInt(FLD_NOMER));
            entJenisUsaha.setKode(pstJenisUsaha.getString(FLD_KODE));
            entJenisUsaha.setNama(pstJenisUsaha.getString(FLD_NAMA));
            entJenisUsaha.setJenis_pajak_id(pstJenisUsaha.getlong(FLD_JENIS_PAJAK_ID));
            entJenisUsaha.setRekenig(pstJenisUsaha.getString(FLD_REKENING));
            entJenisUsaha.setOID(oid);
            return entJenisUsaha;
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstJenisUsaha(0), DBException.UNKNOWN);
        }
    }

    public long fetchExc(Entity entity) throws Exception {
        JenisUsaha entJenisUsaha = fetchExc(entity.getOID());
        entity = (Entity) entJenisUsaha;
        return entJenisUsaha.getOID();
    }

    public static synchronized long updateExc(JenisUsaha entJenisUsaha) throws DBException {
        try {
            if (entJenisUsaha.getOID() != 0) {
                PstJenisUsaha pstJenisUsaha = new PstJenisUsaha(entJenisUsaha.getOID());
                pstJenisUsaha.setInt(FLD_NOMER, entJenisUsaha.getNomer());
                pstJenisUsaha.setString(FLD_KODE, entJenisUsaha.getKode());
                pstJenisUsaha.setString(FLD_NAMA, entJenisUsaha.getNama());
                pstJenisUsaha.setLong(FLD_JENIS_PAJAK_ID, entJenisUsaha.getJenis_pajak_id());
                pstJenisUsaha.setString(FLD_REKENING, entJenisUsaha.getRekenig());
                pstJenisUsaha.update();
                
                return entJenisUsaha.getOID();
            }
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstJenisUsaha(0), DBException.UNKNOWN);
        }
        return 0;
    }

    public long updateExc(Entity entity) throws Exception {
        return updateExc((JenisUsaha) entity);
    }

    public static synchronized long deleteExc(long oid) throws DBException {
        try {
            PstJenisUsaha pstjJenisUsaha = new PstJenisUsaha(oid);
            pstjJenisUsaha.delete();
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstJenisUsaha(0), DBException.UNKNOWN);
        }
        return oid;
    }

    public long deleteExc(Entity entity) throws Exception {
        if (entity == null) {
            throw new DBException(this, DBException.RECORD_NOT_FOUND);
        }
        return deleteExc(entity.getOID());
    }
        public static synchronized long insertExc(JenisUsaha entJenisUsaha) throws DBException {
        try {
            PstJenisUsaha pstJenisUsaha = new PstJenisUsaha(0);
           
            pstJenisUsaha.setInt(FLD_NOMER, entJenisUsaha.getNomer());
            pstJenisUsaha.setString(FLD_KODE, entJenisUsaha.getKode());
            pstJenisUsaha.setString(FLD_NAMA, entJenisUsaha.getNama());
            pstJenisUsaha.setLong(FLD_JENIS_PAJAK_ID, entJenisUsaha.getJenis_pajak_id());
            pstJenisUsaha.setString(FLD_REKENING, entJenisUsaha.getRekenig());
            
            pstJenisUsaha.insert();
            entJenisUsaha.setOID(pstJenisUsaha.getlong(FLD_NOMER));
            
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstNamaBadan(0), DBException.UNKNOWN);
        }
        return entJenisUsaha.getOID();
    }
    

    public long insertExc(Entity entity) throws Exception {
        return insertExc((JenisUsaha) entity);
    }

    public static void resultToObject(ResultSet rs, JenisUsaha entjJenisUsaha) {
        try {
            entjJenisUsaha.setNomer(rs.getInt(PstJenisUsaha.fieldNames[PstJenisUsaha.FLD_NOMER]));
            entjJenisUsaha.setKode(rs.getString(PstJenisUsaha.fieldNames[PstJenisUsaha.FLD_KODE]));
            entjJenisUsaha.setNama(rs.getString(PstJenisUsaha.fieldNames[PstJenisUsaha.FLD_NAMA]));
            entjJenisUsaha.setJenis_pajak_id(rs.getLong(PstJenisUsaha.fieldNames[PstJenisUsaha.FLD_JENIS_PAJAK_ID]));
            entjJenisUsaha.setRekenig(rs.getString(PstJenisUsaha.fieldNames[PstJenisUsaha.FLD_REKENING]));
        } catch (Exception e) {
        }
    }

    public static void resultToObjectJoin(ResultSet rs, JenisUsaha entjJenisUsaha) {
        try {
            entjJenisUsaha.setNomer(rs.getInt(PstJenisUsaha.fieldNames[PstJenisUsaha.FLD_NOMER]));
            entjJenisUsaha.setKode(rs.getString(PstJenisUsaha.fieldNames[PstJenisUsaha.FLD_KODE]));
            entjJenisUsaha.setNama(rs.getString(PstJenisUsaha.fieldNames[PstJenisUsaha.FLD_NAMA]));
            entjJenisUsaha.setOID(rs.getLong(PstJenisUsaha.fieldNames[PstJenisUsaha.FLD_NOMER]));

        } catch (Exception e) {
        }
    }
    
    public static void setoidin(ResultSet rs, JenisUsaha entjJenisUsaha) {
        try {
            entjJenisUsaha.setOID(rs.getLong(PstJenisUsaha.fieldNames[PstJenisUsaha.FLD_NOMER]));
        } catch (Exception e) {
        }
    }
    
    public static void resultToObjectJoinSpt(ResultSet rs,JenisUsaha entjJenisUsaha) {
        try {
            entjJenisUsaha.setNomer(rs.getInt(PstJenisUsaha.fieldNames[PstJenisUsaha.FLD_NOMER]));
            entjJenisUsaha.setKode(rs.getString(PstJenisUsaha.fieldNames[PstJenisUsaha.FLD_KODE]));
            entjJenisUsaha.setNama(rs.getString(PstJenisUsaha.fieldNames[PstJenisUsaha.FLD_NAMA]));
            entjJenisUsaha.setOID(rs.getLong(PstJenisUsaha.fieldNames[PstJenisUsaha.FLD_NOMER]));
        } catch (Exception e) {
        }
    }

    public static Vector listAll() {
        return list(0, 500, "", "");
    }

    /**
     * menganbil data jenis usaha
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
            String sql = "SELECT * FROM " + TBL_JENIS_USAHA;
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
                JenisUsaha entjJenisUsaha = new JenisUsaha();
                resultToObject(rs, entjJenisUsaha);
                lists.add(entjJenisUsaha);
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
    
     public static Vector selectOidin(JenisUsaha entjJenisUsaha) {
        Vector lists = new Vector();
        DBResultSet dbrs = null;
        try {
            String sql = "SELECT `BADAN_ID` FROM `view_nama_badan` ORDER BY `BADAN_ID` DESC LIMIT 1";
           
            dbrs = DBHandler.execQueryResult(sql);
            ResultSet rs = dbrs.getResultSet();
            while (rs.next()) {
                setoidin(rs, entjJenisUsaha);
                lists.add(entjJenisUsaha);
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
    
    public static Vector listJoin(int limitStart, int recordToGet, String whereClause, String order) {
        Vector lists = new Vector();
        DBResultSet dbrs = null;
        try {
            String sql = "";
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
                JenisUsaha entjJenisUsaha = new JenisUsaha();
                resultToObjectJoin(rs, entjJenisUsaha);
                lists.add(entjJenisUsaha);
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

    public static Vector listJoinSpt(int limitStart, int recordToGet, String whereClause, String order) {
        Vector lists = new Vector();
        DBResultSet dbrs = null;
        try {
            String sql = "";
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
                JenisUsaha entjJenisUsaha = new JenisUsaha();
                resultToObjectJoinSpt(rs, entjJenisUsaha);
                lists.add(entjJenisUsaha);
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

    public static boolean checkOID(long entjJenisUsaha) {
        DBResultSet dbrs = null;
        boolean result = false;
        try {
            String sql = "SELECT * FROM " + TBL_JENIS_USAHA + " WHERE "
                    + PstNamaBadan.fieldNames[PstNamaBadan.FLD_NPWPD] + " = " + entjJenisUsaha;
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
            String sql = "SELECT COUNT(" + PstNamaBadan.fieldNames[PstNamaBadan.FLD_NPWPD] + ") FROM " + TBL_JENIS_USAHA;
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
                    NamaBadan entNamaBadan = (NamaBadan) list.get(ls);
                    if (oid == entNamaBadan.getOID()) {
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
        } else if (start == (vectSize - recordToGet)) {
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
        return cmd;
    }
    
    public static JSONArray listJoinPajak(int limitStart, int recordToGet, String whereClause, String order) {
        JSONArray data = new JSONArray();
        DBResultSet dbrs = null;
        try {
            String sql = ""+
                        "SELECT\n" +
                        "  jenis.`kode`,\n" +
                        "  jenis.`nama`,\n" +
                        "  IFNULL(pjk.`NAMA`,''),\n" +
                        "  IFNULL(jenis.`REKENING`,''),\n" +
                        "  jenis.`nomor`"+
                        "FROM\n" +
                        "  `tb_jenis` jenis\n" +
                        "  LEFT JOIN `jenis_pajak` pjk\n" +
                        "    ON `jenis`.`JENIS_PAJAK_ID` = pjk.`OID_JENIS`";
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
                list.put("KODE", rs.getString(1));
                list.put("NAMA", rs.getString(2));
                list.put("NAMAPAJAK", rs.getString(3));
                list.put("REKENING", rs.getString(4));
                list.put("OID", rs.getString(5));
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
    
    public static int getOidLast() {
        int Oid = 0;
        DBResultSet dbrs = null;
        try {
            String sql = ""+
                    "SELECT\n" +
                    "`nomor`\n" +
                    "FROM \n" +
                    "`tb_jenis`\n" +
                    "ORDER BY `nomor` DESC\n" +
                    "LIMIT 1";

            dbrs = DBHandler.execQueryResult(sql);
            ResultSet rs = dbrs.getResultSet();
            while (rs.next()) {
                Oid = rs.getInt(1);
            }
            return Oid;
        } catch (Exception e) {
            System.out.println(e);
        } finally {
            DBResultSet.close(dbrs);
        }
        return Oid;
    }
}
