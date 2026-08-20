package com.dimata.wpupload.entity.reklame;

import java.sql.*;
import com.dimata.util.lang.I_Language;
import com.dimata.qdep.db.*;
import com.dimata.qdep.entity.*;
import com.dimata.util.Command;
import java.util.Vector;

public class PstReklameKategoriLokasi extends DBHandler implements I_DBInterface, I_DBType, I_PersintentExc, I_Language {

    public static final String TBL_REKLAME_KATEGORI_LOKASI = "reklame_kategori_lokasi";
    public static final int FLD_ID_LOKASI = 0;
    public static final int FLD_NAMA_LOKASI = 1;
    public static final int FLD_KETERANGAN = 2;

    public static String[] fieldNames = {
        "ID_LOKASI",
        "NAMA_LOKASI",
        "KETERANGAN"
    };

    public static int[] fieldTypes = {
        TYPE_LONG + TYPE_PK + TYPE_ID,
        TYPE_STRING,
        TYPE_STRING
    };

    public PstReklameKategoriLokasi() {
    }

    public PstReklameKategoriLokasi(int i) throws DBException {
        super(new PstReklameKategoriLokasi());
    }

    public PstReklameKategoriLokasi(String sOid) throws DBException {
        super(new PstReklameKategoriLokasi(0));
        if (!locate(sOid)) {
            throw new DBException(this, DBException.RECORD_NOT_FOUND);
        } else {
            return;
        }
    }

    public PstReklameKategoriLokasi(long lOid) throws DBException {
        super(new PstReklameKategoriLokasi(0));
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
        return TBL_REKLAME_KATEGORI_LOKASI;
    }

    public String[] getFieldNames() {
        return fieldNames;
    }

    public int[] getFieldTypes() {
        return fieldTypes;
    }

    public String getPersistentName() {
        return new PstReklameKategoriLokasi().getClass().getName();
    }

    public static ReklameKategoriLokasi fetchExc(long oid) throws DBException {
        try {
            ReklameKategoriLokasi entReklameKategoriLokasi = new ReklameKategoriLokasi();
            PstReklameKategoriLokasi pstReklameKategoriLokasi = new PstReklameKategoriLokasi(oid);
            entReklameKategoriLokasi.setOID(oid);
            entReklameKategoriLokasi.setNamaLokasi(pstReklameKategoriLokasi.getString(FLD_NAMA_LOKASI));
            entReklameKategoriLokasi.setKeterangan(pstReklameKategoriLokasi.getString(FLD_KETERANGAN));
            return entReklameKategoriLokasi;
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstReklameKategoriLokasi(0), DBException.UNKNOWN);
        }
    }

    public long fetchExc(Entity entity) throws Exception {
        ReklameKategoriLokasi entReklameKategoriLokasi = fetchExc(entity.getOID());
        entity = (Entity) entReklameKategoriLokasi;
        return entReklameKategoriLokasi.getOID();
    }

    public static synchronized long updateExc(ReklameKategoriLokasi entReklameKategoriLokasi) throws DBException {
        try {
            if (entReklameKategoriLokasi.getOID() != 0) {
                PstReklameKategoriLokasi pstReklameKategoriLokasi = new PstReklameKategoriLokasi(entReklameKategoriLokasi.getOID());
                pstReklameKategoriLokasi.setString(FLD_NAMA_LOKASI, entReklameKategoriLokasi.getNamaLokasi());
                pstReklameKategoriLokasi.setString(FLD_KETERANGAN, entReklameKategoriLokasi.getKeterangan());
                pstReklameKategoriLokasi.update();
                return entReklameKategoriLokasi.getOID();
            }
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstReklameKategoriLokasi(0), DBException.UNKNOWN);
        }
        return 0;
    }

    public long updateExc(Entity entity) throws Exception {
        return updateExc((ReklameKategoriLokasi) entity);
    }

    public static synchronized long deleteExc(long oid) throws DBException {
        try {
            PstReklameKategoriLokasi pstReklameKategoriLokasi = new PstReklameKategoriLokasi(oid);
            pstReklameKategoriLokasi.delete();
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstReklameKategoriLokasi(0), DBException.UNKNOWN);
        }
        return oid;
    }

    public long deleteExc(Entity entity) throws Exception {
        if (entity == null) {
            throw new DBException(this, DBException.RECORD_NOT_FOUND);
        }
        return deleteExc(entity.getOID());
    }

    public static synchronized long insertExc(ReklameKategoriLokasi entReklameKategoriLokasi) throws DBException {
        try {
            PstReklameKategoriLokasi pstReklameKategoriLokasi = new PstReklameKategoriLokasi(0);
            pstReklameKategoriLokasi.setString(FLD_NAMA_LOKASI, entReklameKategoriLokasi.getNamaLokasi());
            pstReklameKategoriLokasi.setString(FLD_KETERANGAN, entReklameKategoriLokasi.getKeterangan());
            pstReklameKategoriLokasi.insert();
            entReklameKategoriLokasi.setOID(pstReklameKategoriLokasi.getLong(FLD_ID_LOKASI));
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstReklameKategoriLokasi(0), DBException.UNKNOWN);
        }
        return entReklameKategoriLokasi.getOID();
    }

    public long insertExc(Entity entity) throws Exception {
        return insertExc((ReklameKategoriLokasi) entity);
    }

    public static void resultToObject(ResultSet rs, ReklameKategoriLokasi entReklameKategoriLokasi) {
        try {
            entReklameKategoriLokasi.setOID(rs.getLong(PstReklameKategoriLokasi.fieldNames[PstReklameKategoriLokasi.FLD_ID_LOKASI]));
            entReklameKategoriLokasi.setNamaLokasi(rs.getString(PstReklameKategoriLokasi.fieldNames[PstReklameKategoriLokasi.FLD_NAMA_LOKASI]));
            entReklameKategoriLokasi.setKeterangan(rs.getString(PstReklameKategoriLokasi.fieldNames[PstReklameKategoriLokasi.FLD_KETERANGAN]));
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
            String sql = "SELECT * FROM " + TBL_REKLAME_KATEGORI_LOKASI;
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
                ReklameKategoriLokasi entReklameKategoriLokasi = new ReklameKategoriLokasi();
                resultToObject(rs, entReklameKategoriLokasi);
                lists.add(entReklameKategoriLokasi);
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

    public static boolean checkOID(long entReklameKategoriLokasiId) {
        DBResultSet dbrs = null;
        boolean result = false;
        try {
            String sql = "SELECT * FROM " + TBL_REKLAME_KATEGORI_LOKASI + " WHERE "
                    + PstReklameKategoriLokasi.fieldNames[PstReklameKategoriLokasi.FLD_ID_LOKASI] + " = " + entReklameKategoriLokasiId;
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
            String sql = "SELECT COUNT(" + PstReklameKategoriLokasi.fieldNames[PstReklameKategoriLokasi.FLD_ID_LOKASI] + ") FROM " + TBL_REKLAME_KATEGORI_LOKASI;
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
                    ReklameKategoriLokasi entReklameKategoriLokasi = (ReklameKategoriLokasi) list.get(ls);
                    if (oid == entReklameKategoriLokasi.getOID()) {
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
