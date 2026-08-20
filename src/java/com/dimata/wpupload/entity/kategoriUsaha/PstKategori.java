package com.dimata.wpupload.entity.kategoriUsaha;


import java.sql.*;
import com.dimata.util.lang.I_Language;
import com.dimata.qdep.db.*;
import com.dimata.qdep.entity.*;
import com.dimata.util.Command;
import java.util.Vector;

public class PstKategori extends DBHandler implements I_DBInterface, I_DBType, I_PersintentExc, I_Language {

    public static final String TBL_KATEGORI = "tb_kategori";
    public static final int FLD_KATEGORI_ID = 0;
    public static final int FLD_KODE = 1;
    public static final int FLD_NAME = 2;

    public static String[] fieldNames = {
        "KATEGORI_ID",
        "KODE",
        "NAME"
    };

    public static int[] fieldTypes = {
        TYPE_LONG + TYPE_PK + TYPE_ID,
        TYPE_STRING,
        TYPE_STRING
    };

    public PstKategori() {
    }

    public PstKategori(int i) throws DBException {
        super(new PstKategori());
    }

    public PstKategori(String sOid) throws DBException {
        super(new PstKategori(0));
        if (!locate(sOid)) {
            throw new DBException(this, DBException.RECORD_NOT_FOUND);
        } else {
            return;
        }
    }

    public PstKategori(long lOid) throws DBException {
        super(new PstKategori(0));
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
        return TBL_KATEGORI;
    }

    public String[] getFieldNames() {
        return fieldNames;
    }

    public int[] getFieldTypes() {
        return fieldTypes;
    }

    public String getPersistentName() {
        return new PstKategori().getClass().getName();
    }

    public static Kategori fetchExc(long oid) throws DBException {
        try {
            Kategori entKategori = new Kategori();
            PstKategori pstKategori = new PstKategori(oid);
            entKategori.setOID(oid);
            entKategori.setKode(pstKategori.getString(FLD_KODE));
            entKategori.setName(pstKategori.getString(FLD_NAME));
            return entKategori;
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstKategori(0), DBException.UNKNOWN);
        }
    }

    public long fetchExc(Entity entity) throws Exception {
        Kategori entKategori = fetchExc(entity.getOID());
        entity = (Entity) entKategori;
        return entKategori.getOID();
    }

    public static synchronized long updateExc(Kategori entKategori) throws DBException {
        try {
            if (entKategori.getOID() != 0) {
                PstKategori pstKategori = new PstKategori(entKategori.getOID());
                pstKategori.setString(FLD_KODE, entKategori.getKode());
                pstKategori.setString(FLD_NAME, entKategori.getName());
                pstKategori.update();
                return entKategori.getOID();
            }
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstKategori(0), DBException.UNKNOWN);
        }
        return 0;
    }

    public long updateExc(Entity entity) throws Exception {
        return updateExc((Kategori) entity);
    }

    public static synchronized long deleteExc(long oid) throws DBException {
        try {
            PstKategori pstKategori = new PstKategori(oid);
            pstKategori.delete();
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstKategori(0), DBException.UNKNOWN);
        }
        return oid;
    }

    public long deleteExc(Entity entity) throws Exception {
        if (entity == null) {
            throw new DBException(this, DBException.RECORD_NOT_FOUND);
        }
        return deleteExc(entity.getOID());
    }

    public static synchronized long insertExc(Kategori entKategori) throws DBException {
        try {
            PstKategori pstKategori = new PstKategori(0);
            pstKategori.setString(FLD_KODE, entKategori.getKode());
            pstKategori.setString(FLD_NAME, entKategori.getName());
            pstKategori.insert();
            entKategori.setOID(pstKategori.getlong(FLD_KATEGORI_ID));
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstKategori(0), DBException.UNKNOWN);
        }
        return entKategori.getOID();
    }

    public long insertExc(Entity entity) throws Exception {
        return insertExc((Kategori) entity);
    }

    public static void resultToObject(ResultSet rs, Kategori entKategori) {
        try {
            entKategori.setOID(rs.getLong(PstKategori.fieldNames[PstKategori.FLD_KATEGORI_ID]));
            entKategori.setKode(rs.getString(PstKategori.fieldNames[PstKategori.FLD_KODE]));
            entKategori.setName(rs.getString(PstKategori.fieldNames[PstKategori.FLD_NAME]));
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
            String sql = "SELECT * FROM " + TBL_KATEGORI;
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
                Kategori entKategori = new Kategori();
                resultToObject(rs, entKategori);
                lists.add(entKategori);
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

    public static boolean checkOID(long entKategoriId) {
        DBResultSet dbrs = null;
        boolean result = false;
        try {
            String sql = "SELECT * FROM " + TBL_KATEGORI + " WHERE "
                    + PstKategori.fieldNames[PstKategori.FLD_KATEGORI_ID] + " = " + entKategoriId;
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
            String sql = "SELECT COUNT(" + PstKategori.fieldNames[PstKategori.FLD_KATEGORI_ID] + ") FROM " + TBL_KATEGORI;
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
                    Kategori entKategori = (Kategori) list.get(ls);
                    if (oid == entKategori.getOID()) {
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
