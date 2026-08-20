/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.dimata.wponline.entity.abt;

import com.dimata.qdep.db.DBException;
import com.dimata.qdep.db.DBHandler;
import com.dimata.qdep.db.DBResultSet;
import com.dimata.qdep.db.I_DBInterface;
import com.dimata.qdep.db.I_DBType;
import com.dimata.qdep.entity.Entity;
import com.dimata.qdep.entity.I_PersintentExc;
import com.dimata.util.lang.I_Language;
import java.sql.ResultSet;
import java.util.Vector;

/**
 *
 * @author ESC
 */
public class PstABTJenis extends DBHandler implements I_DBInterface, I_DBType, I_PersintentExc, I_Language {

    public static final String TBL_ABT_JENIS = "abt_jenis";
    public static final int FLD_ABT_JENIS_ID = 0;
    public static final int FLD_ABT_JENIS_KD = 1;
    public static final int FLD_ABT_JENIS_NAMA = 2;

    public static String[] fieldNames = {
        "ABT_JENIS_ID",
        "ABT_JENIS_KD",
        "ABT_JENIS_NAMA"
    };

    public static int[] fieldTypes = {
        TYPE_LONG + TYPE_PK + TYPE_ID,
        TYPE_STRING,
        TYPE_STRING
    };

    public PstABTJenis() {
    }

    public PstABTJenis(int i) throws DBException {
        super(new PstABTJenis());
    }

    public PstABTJenis(String sOid) throws DBException {
        super(new PstABTJenis(0));
        if (!locate(sOid)) {
            throw new DBException(this, DBException.RECORD_NOT_FOUND);
        } else {
            return;
        }
    }

    public PstABTJenis(long lOid) throws DBException {
        super(new PstABTJenis(0));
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
        return TBL_ABT_JENIS;
    }

    public String[] getFieldNames() {
        return fieldNames;
    }

    public int[] getFieldTypes() {
        return fieldTypes;
    }

    public String getPersistentName() {
        return new PstABTJenis().getClass().getName();
    }

    public static ABTJenis fetchExc(long oid) throws DBException {
        try {
            ABTJenis entABTJenis = new ABTJenis();
            PstABTJenis pstABTJenis = new PstABTJenis(oid);
            entABTJenis.setOID(oid);
            entABTJenis.setAbtJenisKd(pstABTJenis.getString(FLD_ABT_JENIS_KD));
            entABTJenis.setAbtJenisNama(pstABTJenis.getString(FLD_ABT_JENIS_NAMA));
            return entABTJenis;
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstABTJenis(0), DBException.UNKNOWN);
        }
    }

    public long fetchExc(Entity entity) throws Exception {
        ABTJenis entABTJenis = fetchExc(entity.getOID());
        entity = (Entity) entABTJenis;
        return entABTJenis.getOID();
    }

    public static synchronized long updateExc(ABTJenis entABTJenis) throws DBException {
        try {
            if (entABTJenis.getOID() != 0) {
                PstABTJenis pstABTJenis = new PstABTJenis(entABTJenis.getOID());
                pstABTJenis.setString(FLD_ABT_JENIS_KD, entABTJenis.getAbtJenisKd());
                pstABTJenis.setString(FLD_ABT_JENIS_NAMA, entABTJenis.getAbtJenisNama());
                pstABTJenis.update();
                return entABTJenis.getOID();
            }
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstABTJenis(0), DBException.UNKNOWN);
        }
        return 0;
    }

    public long updateExc(Entity entity) throws Exception {
        return updateExc((ABTJenis) entity);
    }

    public static synchronized long deleteExc(long oid) throws DBException {
        try {
            PstABTJenis pstABTJenis = new PstABTJenis(oid);
            pstABTJenis.delete();
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstABTJenis(0), DBException.UNKNOWN);
        }
        return oid;
    }

    public long deleteExc(Entity entity) throws Exception {
        if (entity == null) {
            throw new DBException(this, DBException.RECORD_NOT_FOUND);
        }
        return deleteExc(entity.getOID());
    }

    public static synchronized long insertExc(ABTJenis entABTJenis) throws DBException {
        try {
            PstABTJenis pstABTJenis = new PstABTJenis(0);
            pstABTJenis.setString(FLD_ABT_JENIS_KD, entABTJenis.getAbtJenisKd());
            pstABTJenis.setString(FLD_ABT_JENIS_NAMA, entABTJenis.getAbtJenisNama());
            pstABTJenis.insert();
            entABTJenis.setOID(pstABTJenis.getLong(FLD_ABT_JENIS_ID));
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstABTJenis(0), DBException.UNKNOWN);
        }
        return entABTJenis.getOID();
    }

    public long insertExc(Entity entity) throws Exception {
        return insertExc((ABTJenis) entity);
    }

    public static void resultToObject(ResultSet rs, ABTJenis entABTJenis) {
        try {
            entABTJenis.setOID(rs.getLong(PstABTJenis.fieldNames[PstABTJenis.FLD_ABT_JENIS_ID]));
            entABTJenis.setAbtJenisKd(rs.getString(PstABTJenis.fieldNames[PstABTJenis.FLD_ABT_JENIS_KD]));
            entABTJenis.setAbtJenisNama(rs.getString(PstABTJenis.fieldNames[PstABTJenis.FLD_ABT_JENIS_NAMA]));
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
            String sql = "SELECT * FROM " + TBL_ABT_JENIS;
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
                ABTJenis entABTJenis = new ABTJenis();
                resultToObject(rs, entABTJenis);
                lists.add(entABTJenis);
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

    public static boolean checkOID(long entABTJenisId) {
        DBResultSet dbrs = null;
        boolean result = false;
        try {
            String sql = "SELECT * FROM " + TBL_ABT_JENIS + " WHERE "
                    + PstABTJenis.fieldNames[PstABTJenis.FLD_ABT_JENIS_ID] + " = " + entABTJenisId;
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
            String sql = "SELECT COUNT(" + PstABTJenis.fieldNames[PstABTJenis.FLD_ABT_JENIS_ID] + ") FROM " + TBL_ABT_JENIS;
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
                    ABTJenis entABTJenis = (ABTJenis) list.get(ls);
                    if (oid == entABTJenis.getOID()) {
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
}
