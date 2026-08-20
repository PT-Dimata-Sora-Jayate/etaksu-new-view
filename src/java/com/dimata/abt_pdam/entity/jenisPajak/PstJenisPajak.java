package com.dimata.abt_pdam.entity.jenisPajak;


import java.sql.*;
import com.dimata.util.lang.I_Language;
import com.dimata.qdep.db.*;
import com.dimata.qdep.entity.*;
import com.dimata.util.Command;
import java.util.Vector;

public class PstJenisPajak extends DBHandler implements I_DBInterface, I_DBType, I_PersintentExc, I_Language {

    public static final String TBL_JENIS_PAJAK = "jenis_pajak";
    public static final int FLD_OID_JENIS = 0;
    public static final int FLD_KODE = 1;
    public static final int FLD_NAMA = 2;
    public static final int FLD_NOMER = 3;
    public static final int FLD_NO_REK = 4;

    public static String[] fieldNames = {
        "OID_JENIS",
        "KODE",
        "NAMA",
        "NOMER",
        "REKENING"
    };

    public static int[] fieldTypes = {
        TYPE_LONG + TYPE_PK ,
        TYPE_STRING,
        TYPE_STRING,
        TYPE_STRING,
        TYPE_STRING
    };

    public PstJenisPajak() {
    }

    public PstJenisPajak(int i) throws DBException {
        super(new PstJenisPajak());
    }

    public PstJenisPajak(String sOid) throws DBException {
        super(new PstJenisPajak(0));
        if (!locate(sOid)) {
            throw new DBException(this, DBException.RECORD_NOT_FOUND);
        } else {
            return;
        }
    }

    public PstJenisPajak(long lOid) throws DBException {
        super(new PstJenisPajak(0));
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
        return TBL_JENIS_PAJAK;
    }

    public String[] getFieldNames() {
        return fieldNames;
    }

    public int[] getFieldTypes() {
        return fieldTypes;
    }

    public String getPersistentName() {
        return new PstJenisPajak().getClass().getName();
    }
    /**
     * mencari jenis pajak
     * @param oid
     * @return
     * @throws DBException 
     */
    public static JenisPajak fetchExc(long oid) throws DBException {
        try {
            JenisPajak entJenisPajak = new JenisPajak();
            PstJenisPajak pstJenisPajak = new PstJenisPajak(oid);
            entJenisPajak.setOID(oid);
            entJenisPajak.setKode(pstJenisPajak.getString(FLD_KODE));
            entJenisPajak.setNama(pstJenisPajak.getString(FLD_NAMA));
            entJenisPajak.setNomor(pstJenisPajak.getString(FLD_NOMER));
            entJenisPajak.setNoRek(pstJenisPajak.getString(FLD_NO_REK));
            return entJenisPajak;
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstJenisPajak(0), DBException.UNKNOWN);
        }
    }

    public long fetchExc(Entity entity) throws Exception {
        JenisPajak entJenisPajak = fetchExc(entity.getOID());
        entity = (Entity) entJenisPajak;
        return entJenisPajak.getOID();
    }

    public static synchronized long updateExc(JenisPajak entJenisPajak) throws DBException {
        try {
            if (entJenisPajak.getOID() != 0) {
                PstJenisPajak pstJenisPajak = new PstJenisPajak(entJenisPajak.getOID());
                pstJenisPajak.setString(FLD_KODE, entJenisPajak.getKode());
                pstJenisPajak.setString(FLD_NAMA, entJenisPajak.getNama());
                pstJenisPajak.setString(FLD_NOMER, entJenisPajak.getNomor());
                pstJenisPajak.setString(FLD_NO_REK, entJenisPajak.getNoRek());
                pstJenisPajak.update();
                return entJenisPajak.getOID();
            }
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstJenisPajak(0), DBException.UNKNOWN);
        }
        return 0;
    }

    public long updateExc(Entity entity) throws Exception {
        return updateExc((JenisPajak) entity);
    }

    public static synchronized long deleteExc(long oid) throws DBException {
        try {
            PstJenisPajak pstJenisPajak = new PstJenisPajak(oid);
            pstJenisPajak.delete();
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstJenisPajak(0), DBException.UNKNOWN);
        }
        return oid;
    }

    public long deleteExc(Entity entity) throws Exception {
        if (entity == null) {
            throw new DBException(this, DBException.RECORD_NOT_FOUND);
        }
        return deleteExc(entity.getOID());
    }

    public static synchronized long insertExc(JenisPajak entJenisPajak) throws DBException {
        try {
            PstJenisPajak pstJenisPajak = new PstJenisPajak(0);
            pstJenisPajak.setLong(FLD_OID_JENIS, entJenisPajak.getOid_jenis());
            pstJenisPajak.setString(FLD_KODE, entJenisPajak.getKode());
            pstJenisPajak.setString(FLD_NAMA, entJenisPajak.getNama());
            pstJenisPajak.setString(FLD_NOMER, entJenisPajak.getNomor());
            pstJenisPajak.setString(FLD_NO_REK, entJenisPajak.getNoRek());
            pstJenisPajak.insert();
            entJenisPajak.setOID(pstJenisPajak.getlong(FLD_OID_JENIS));
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstJenisPajak(0), DBException.UNKNOWN);
        }
        return entJenisPajak.getOID();
    }

    public long insertExc(Entity entity) throws Exception {
        return insertExc((JenisPajak) entity);
    }

    public static void resultToObject(ResultSet rs, JenisPajak entJenisPajak) {
        try {
            entJenisPajak.setOID(rs.getLong(PstJenisPajak.fieldNames[PstJenisPajak.FLD_OID_JENIS]));
            entJenisPajak.setKode(rs.getString(PstJenisPajak.fieldNames[PstJenisPajak.FLD_KODE]));
            entJenisPajak.setNama(rs.getString(PstJenisPajak.fieldNames[PstJenisPajak.FLD_NAMA]));
            entJenisPajak.setNomor(rs.getString(PstJenisPajak.fieldNames[PstJenisPajak.FLD_NOMER]));
            entJenisPajak.setNoRek(rs.getString(PstJenisPajak.fieldNames[PstJenisPajak.FLD_NO_REK]));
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
            String sql = "SELECT * FROM " + TBL_JENIS_PAJAK;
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
                JenisPajak entJenisPajak = new JenisPajak();
                resultToObject(rs, entJenisPajak);
                lists.add(entJenisPajak);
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

    public static boolean checkOID(long entJenisPajakId) {
        DBResultSet dbrs = null;
        boolean result = false;
        try {
            String sql = "SELECT * FROM " + TBL_JENIS_PAJAK + " WHERE "
                    + PstJenisPajak.fieldNames[PstJenisPajak.FLD_OID_JENIS] + " = " + entJenisPajakId;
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
            String sql = "SELECT COUNT(" + PstJenisPajak.fieldNames[PstJenisPajak.FLD_OID_JENIS] + ") FROM " + TBL_JENIS_PAJAK;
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
                    JenisPajak entJenisPajak = (JenisPajak) list.get(ls);
                    if (oid == entJenisPajak.getOID()) {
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
    
    public long stGetLastOid(){
        long oid = 0;
        DBResultSet dbrs = null;
        try {
            String sql = ""+
                        "SELECT\n" +
                        "`OID_JENIS`\n" +
                        "FROM\n" +
                        "`jenis_pajak`\n" +
                        "ORDER BY `OID_JENIS` DESC LIMIT 1";
            dbrs = DBHandler.execQueryResult(sql);
            ResultSet rs = dbrs.getResultSet();
            while (rs.next()) {
                oid = rs.getInt(1);
            }
            rs.close();
        } catch (Exception e) {
            System.out.println("err : " + e.toString());
        } finally {
            DBResultSet.close(dbrs);
            return oid;
        }
    }
}
