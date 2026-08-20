package com.dimata.wpupload.entity.typeBayar;


import java.sql.*;
import com.dimata.util.lang.I_Language;
import com.dimata.qdep.db.*;
import com.dimata.qdep.entity.*;
import com.dimata.util.Command;
import java.util.Vector;

public class PstTypebayar extends DBHandler implements I_DBInterface, I_DBType, I_PersintentExc, I_Language {

    public static final String TBL_TYPEBAYAR = "type_bayar";
    public static final int FLD_TYPE_ID = 0;
    public static final int FLD_NAMA = 1;

    public static String[] fieldNames = {
        "TYPE_ID",
        "NAMA"
    };

    public static int[] fieldTypes = {
        TYPE_LONG + TYPE_PK + TYPE_ID,
        TYPE_STRING
    };

    public PstTypebayar() {
    }

    public PstTypebayar(int i) throws DBException {
        super(new PstTypebayar());
    }

    public PstTypebayar(String sOid) throws DBException {
        super(new PstTypebayar(0));
        if (!locate(sOid)) {
            throw new DBException(this, DBException.RECORD_NOT_FOUND);
        } else {
            return;
        }
    }

    public PstTypebayar(long lOid) throws DBException {
        super(new PstTypebayar(0));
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
        return TBL_TYPEBAYAR;
    }

    public String[] getFieldNames() {
        return fieldNames;
    }

    public int[] getFieldTypes() {
        return fieldTypes;
    }

    public String getPersistentName() {
        return new PstTypebayar().getClass().getName();
    }

    public static Typebayar fetchExc(long oid) throws DBException {
        try {
            Typebayar entTypebayar = new Typebayar();
            PstTypebayar pstTypebayar = new PstTypebayar(oid);
            entTypebayar.setOID(oid);
            entTypebayar.setNama(pstTypebayar.getString(FLD_NAMA));
            return entTypebayar;
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstTypebayar(0), DBException.UNKNOWN);
        }
    }

    public long fetchExc(Entity entity) throws Exception {
        Typebayar entTypebayar = fetchExc(entity.getOID());
        entity = (Entity) entTypebayar;
        return entTypebayar.getOID();
    }

    public static synchronized long updateExc(Typebayar entTypebayar) throws DBException {
        try {
            if (entTypebayar.getOID() != 0) {
                PstTypebayar pstTypebayar = new PstTypebayar(entTypebayar.getOID());
                pstTypebayar.setString(FLD_NAMA, entTypebayar.getNama());
                pstTypebayar.update();
                return entTypebayar.getOID();
            }
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstTypebayar(0), DBException.UNKNOWN);
        }
        return 0;
    }

    public long updateExc(Entity entity) throws Exception {
        return updateExc((Typebayar) entity);
    }

    public static synchronized long deleteExc(long oid) throws DBException {
        try {
            PstTypebayar pstTypebayar = new PstTypebayar(oid);
            pstTypebayar.delete();
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstTypebayar(0), DBException.UNKNOWN);
        }
        return oid;
    }

    public long deleteExc(Entity entity) throws Exception {
        if (entity == null) {
            throw new DBException(this, DBException.RECORD_NOT_FOUND);
        }
        return deleteExc(entity.getOID());
    }

    public static synchronized long insertExc(Typebayar entTypebayar) throws DBException {
        try {
            PstTypebayar pstTypebayar = new PstTypebayar(0);
            pstTypebayar.setString(FLD_NAMA, entTypebayar.getNama());
            pstTypebayar.insert();
            entTypebayar.setOID(pstTypebayar.getLong(FLD_TYPE_ID));
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstTypebayar(0), DBException.UNKNOWN);
        }
        return entTypebayar.getOID();
    }

    public long insertExc(Entity entity) throws Exception {
        return insertExc((Typebayar) entity);
    }

    public static void resultToObject(ResultSet rs, Typebayar entTypebayar) {
        try {
            entTypebayar.setOID(rs.getLong(PstTypebayar.fieldNames[PstTypebayar.FLD_TYPE_ID]));
            entTypebayar.setNama(rs.getString(PstTypebayar.fieldNames[PstTypebayar.FLD_NAMA]));
        } catch (Exception e) {
        }
    }

    public static Vector listAll() {
        return list(0, 500, "", "");
    }

    /***
     * list semua tipe pembayaran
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
            String sql = "SELECT * FROM " + TBL_TYPEBAYAR;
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
                Typebayar entTypebayar = new Typebayar();
                resultToObject(rs, entTypebayar);
                lists.add(entTypebayar);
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

    public static boolean checkOID(long entTypebayarId) {
        DBResultSet dbrs = null;
        boolean result = false;
        try {
            String sql = "SELECT * FROM " + TBL_TYPEBAYAR + " WHERE "
                    + PstTypebayar.fieldNames[PstTypebayar.FLD_TYPE_ID] + " = " + entTypebayarId;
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
            String sql = "SELECT COUNT(" + PstTypebayar.fieldNames[PstTypebayar.FLD_TYPE_ID] + ") FROM " + TBL_TYPEBAYAR;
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
                    Typebayar entTypebayar = (Typebayar) list.get(ls);
                    if (oid == entTypebayar.getOID()) {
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
