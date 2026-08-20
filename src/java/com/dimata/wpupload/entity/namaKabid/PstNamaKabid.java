package com.dimata.wpupload.entity.namaKabid;


import java.sql.*;
import com.dimata.util.lang.I_Language;
import com.dimata.qdep.db.*;
import com.dimata.qdep.entity.*;
import com.dimata.util.Command;
import java.util.Vector;

public class PstNamaKabid extends DBHandler implements I_DBInterface, I_DBType, I_PersintentExc, I_Language {

    public static final String TBL_NAMA_KABID = "its_kabid";
    public static final int FLD_ID_KABID = 0;
    public static final int FLD_NAMA_KABID = 1;
    public static final int FLD_NIP = 2;
    public static final int FLD_TANGGAL_BERLAKU = 3;

    public static String[] fieldNames = {
        "ID_KABID",
        "NAMA_KABID",
        "NIP",
        "TANGGAL_BERLAKU"
    };

    public static int[] fieldTypes = {
        TYPE_LONG + TYPE_PK + TYPE_ID,
        TYPE_STRING,
        TYPE_STRING,
        TYPE_DATE
    };

    public PstNamaKabid() {
    }

    public PstNamaKabid(int i) throws DBException {
        super(new PstNamaKabid());
    }

    public PstNamaKabid(String sOid) throws DBException {
        super(new PstNamaKabid(0));
        if (!locate(sOid)) {
            throw new DBException(this, DBException.RECORD_NOT_FOUND);
        } else {
            return;
        }
    }

    public PstNamaKabid(long lOid) throws DBException {
        super(new PstNamaKabid(0));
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
        return TBL_NAMA_KABID;
    }

    public String[] getFieldNames() {
        return fieldNames;
    }

    public int[] getFieldTypes() {
        return fieldTypes;
    }

    public String getPersistentName() {
        return new PstNamaKabid().getClass().getName();
    }

    public static NamaKabid fetchExc(long oid) throws DBException {
        try {
            NamaKabid entNamaKabid = new NamaKabid();
            PstNamaKabid pstNamaKabid = new PstNamaKabid(oid);
            entNamaKabid.setOID(oid);
            entNamaKabid.setNama_kabid(pstNamaKabid.getString(FLD_NAMA_KABID));
            entNamaKabid.setNip(pstNamaKabid.getString(FLD_NIP));
            entNamaKabid.setTanggal_berlaku(pstNamaKabid.getDate(FLD_TANGGAL_BERLAKU));
            return entNamaKabid;
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstNamaKabid(0), DBException.UNKNOWN);
        }
    }

    public long fetchExc(Entity entity) throws Exception {
        NamaKabid entNamaKabid = fetchExc(entity.getOID());
        entity = (Entity) entNamaKabid;
        return entNamaKabid.getOID();
    }

    public static synchronized long updateExc(NamaKabid entNamaKabid) throws DBException {
        try {
            if (entNamaKabid.getOID() != 0) {
                PstNamaKabid pstNamaKabid = new PstNamaKabid(entNamaKabid.getOID());
                pstNamaKabid.setString(FLD_NAMA_KABID, entNamaKabid.getNama_kabid());
                pstNamaKabid.setString(FLD_NIP, entNamaKabid.getNip());
                pstNamaKabid.setDate(FLD_TANGGAL_BERLAKU, entNamaKabid.getTanggal_berlaku());
                pstNamaKabid.update();
                return entNamaKabid.getOID();
            }
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstNamaKabid(0), DBException.UNKNOWN);
        }
        return 0;
    }

    public long updateExc(Entity entity) throws Exception {
        return updateExc((NamaKabid) entity);
    }

    public static synchronized long deleteExc(long oid) throws DBException {
        try {
            PstNamaKabid pstNamaKabid = new PstNamaKabid(oid);
            pstNamaKabid.delete();
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstNamaKabid(0), DBException.UNKNOWN);
        }
        return oid;
    }

    public long deleteExc(Entity entity) throws Exception {
        if (entity == null) {
            throw new DBException(this, DBException.RECORD_NOT_FOUND);
        }
        return deleteExc(entity.getOID());
    }

    public static synchronized long insertExc(NamaKabid entNamaKabid) throws DBException {
        try {
            PstNamaKabid pstNamaKabid = new PstNamaKabid(0);
            pstNamaKabid.setString(FLD_NAMA_KABID, entNamaKabid.getNama_kabid());
            pstNamaKabid.setString(FLD_NIP, entNamaKabid.getNip());
            pstNamaKabid.setDate(FLD_TANGGAL_BERLAKU, entNamaKabid.getTanggal_berlaku());
            pstNamaKabid.insert();
            entNamaKabid.setOID(pstNamaKabid.getlong(FLD_ID_KABID));
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstNamaKabid(0), DBException.UNKNOWN);
        }
        return entNamaKabid.getOID();
    }

    public long insertExc(Entity entity) throws Exception {
        return insertExc((NamaKabid) entity);
    }

    public static void resultToObject(ResultSet rs, NamaKabid entNamaKabid) {
        try {
            entNamaKabid.setOID(rs.getLong(PstNamaKabid.fieldNames[PstNamaKabid.FLD_ID_KABID]));
            entNamaKabid.setNama_kabid(rs.getString(PstNamaKabid.fieldNames[PstNamaKabid.FLD_NAMA_KABID]));
            entNamaKabid.setNip(rs.getString(PstNamaKabid.fieldNames[PstNamaKabid.FLD_NIP]));
            entNamaKabid.setTanggal_berlaku(rs.getDate(PstNamaKabid.fieldNames[PstNamaKabid.FLD_TANGGAL_BERLAKU]));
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
            String sql = "SELECT * FROM " + TBL_NAMA_KABID;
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
                NamaKabid entNamaKabid = new NamaKabid();
                resultToObject(rs, entNamaKabid);
                lists.add(entNamaKabid);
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

    public static boolean checkOID(long entNamaKabidId) {
        DBResultSet dbrs = null;
        boolean result = false;
        try {
            String sql = "SELECT * FROM " + TBL_NAMA_KABID + " WHERE "
                    + PstNamaKabid.fieldNames[PstNamaKabid.FLD_ID_KABID] + " = " + entNamaKabidId;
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
            String sql = "SELECT COUNT(" + PstNamaKabid.fieldNames[PstNamaKabid.FLD_ID_KABID] + ") FROM " + TBL_NAMA_KABID;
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
                    NamaKabid entNamaKabid = (NamaKabid) list.get(ls);
                    if (oid == entNamaKabid.getOID()) {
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
