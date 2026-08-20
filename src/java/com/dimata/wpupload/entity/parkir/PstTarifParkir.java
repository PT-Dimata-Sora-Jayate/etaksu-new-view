package com.dimata.wpupload.entity.parkir;


import java.sql.*;
import com.dimata.util.lang.I_Language;
import com.dimata.qdep.db.*;
import com.dimata.qdep.entity.*;
import com.dimata.util.Command;
import java.util.Vector;

public class PstTarifParkir extends DBHandler implements I_DBInterface, I_DBType, I_PersintentExc, I_Language {

    public static final String TBL_TARIF_PARKIR = "tarif_parkir";
    public static final int FLD_ID_TARIF = 0;
    public static final int FLD_TARIF = 1;
    public static final int FLD_TGL_BERLAKU = 2;

    public static String[] fieldNames = {
        "ID_TARIF",
        "TARIF",
        "TGL_BERLAKU"
    };

    public static int[] fieldTypes = {
        TYPE_LONG + TYPE_PK + TYPE_ID,
        TYPE_FLOAT,
        TYPE_DATE
    };

    public PstTarifParkir() {
    }

    public PstTarifParkir(int i) throws DBException {
        super(new PstTarifParkir());
    }

    public PstTarifParkir(String sOid) throws DBException {
        super(new PstTarifParkir(0));
        if (!locate(sOid)) {
            throw new DBException(this, DBException.RECORD_NOT_FOUND);
        } else {
            return;
        }
    }

    public PstTarifParkir(long lOid) throws DBException {
        super(new PstTarifParkir(0));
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
        return TBL_TARIF_PARKIR;
    }

    public String[] getFieldNames() {
        return fieldNames;
    }

    public int[] getFieldTypes() {
        return fieldTypes;
    }

    public String getPersistentName() {
        return new PstTarifParkir().getClass().getName();
    }

    public static TarifParkir fetchExc(long oid) throws DBException {
        try {
            TarifParkir entTarifParkir = new TarifParkir();
            PstTarifParkir pstTarifParkir = new PstTarifParkir(oid);
            entTarifParkir.setOID(oid);
            entTarifParkir.setTarif(pstTarifParkir.getdouble(FLD_TARIF));
            entTarifParkir.setTglBerlaku(pstTarifParkir.getDate(FLD_TGL_BERLAKU));
            return entTarifParkir;
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstTarifParkir(0), DBException.UNKNOWN);
        }
    }

    public long fetchExc(Entity entity) throws Exception {
        TarifParkir entTarifParkir = fetchExc(entity.getOID());
        entity = (Entity) entTarifParkir;
        return entTarifParkir.getOID();
    }

    public static synchronized long updateExc(TarifParkir entTarifParkir) throws DBException {
        try {
            if (entTarifParkir.getOID() != 0) {
                PstTarifParkir pstTarifParkir = new PstTarifParkir(entTarifParkir.getOID());
                pstTarifParkir.setDouble(FLD_TARIF, entTarifParkir.getTarif());
                pstTarifParkir.setDate(FLD_TGL_BERLAKU, entTarifParkir.getTglBerlaku());
                pstTarifParkir.update();
                return entTarifParkir.getOID();
            }
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstTarifParkir(0), DBException.UNKNOWN);
        }
        return 0;
    }

    public long updateExc(Entity entity) throws Exception {
        return updateExc((TarifParkir) entity);
    }

    public static synchronized long deleteExc(long oid) throws DBException {
        try {
            PstTarifParkir pstTarifParkir = new PstTarifParkir(oid);
            pstTarifParkir.delete();
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstTarifParkir(0), DBException.UNKNOWN);
        }
        return oid;
    }

    public long deleteExc(Entity entity) throws Exception {
        if (entity == null) {
            throw new DBException(this, DBException.RECORD_NOT_FOUND);
        }
        return deleteExc(entity.getOID());
    }

    public static synchronized long insertExc(TarifParkir entTarifParkir) throws DBException {
        try {
            PstTarifParkir pstTarifParkir = new PstTarifParkir(0);
            pstTarifParkir.setDouble(FLD_TARIF, entTarifParkir.getTarif());
            pstTarifParkir.setDate(FLD_TGL_BERLAKU, entTarifParkir.getTglBerlaku());
            pstTarifParkir.insert();
            entTarifParkir.setOID(pstTarifParkir.getlong(FLD_ID_TARIF));
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstTarifParkir(0), DBException.UNKNOWN);
        }
        return entTarifParkir.getOID();
    }

    public long insertExc(Entity entity) throws Exception {
        return insertExc((TarifParkir) entity);
    }

    public static void resultToObject(ResultSet rs, TarifParkir entTarifParkir) {
        try {
            entTarifParkir.setOID(rs.getLong(PstTarifParkir.fieldNames[PstTarifParkir.FLD_ID_TARIF]));
            entTarifParkir.setTarif(rs.getDouble(PstTarifParkir.fieldNames[PstTarifParkir.FLD_TARIF]));
            entTarifParkir.setTglBerlaku(rs.getDate(PstTarifParkir.fieldNames[PstTarifParkir.FLD_TGL_BERLAKU]));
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
            String sql = "SELECT * FROM " + TBL_TARIF_PARKIR;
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
                TarifParkir entTarifParkir = new TarifParkir();
                resultToObject(rs, entTarifParkir);
                lists.add(entTarifParkir);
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

    public static boolean checkOID(long entTarifParkirId) {
        DBResultSet dbrs = null;
        boolean result = false;
        try {
            String sql = "SELECT * FROM " + TBL_TARIF_PARKIR + " WHERE "
                    + PstTarifParkir.fieldNames[PstTarifParkir.FLD_ID_TARIF] + " = " + entTarifParkirId;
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
            String sql = "SELECT COUNT(" + PstTarifParkir.fieldNames[PstTarifParkir.FLD_ID_TARIF] + ") FROM " + TBL_TARIF_PARKIR;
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
                    TarifParkir entTarifParkir = (TarifParkir) list.get(ls);
                    if (oid == entTarifParkir.getOID()) {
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
