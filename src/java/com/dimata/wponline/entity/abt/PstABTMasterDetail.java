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
import com.dimata.qdep.entity.I_PersintentExc;
import com.dimata.util.lang.I_Language;
import com.dimata.qdep.entity.Entity;
import com.dimata.util.Command;
import java.sql.ResultSet;
import java.util.Vector;

/**
 *
 * @author ESC
 */
public class PstABTMasterDetail extends DBHandler implements I_DBInterface, I_DBType, I_PersintentExc, I_Language {

    public static final String TBL_ABT_MASTER_DETAIL = "abt_master_detail";
    public static final int FLD_ABT_DETAIL_ID = 0;
    public static final int FLD_ABT_MAIN_ID = 1;
    public static final int FLD_ABT_TARIF = 2;
    public static final int FLD_USAHA_ID = 3;

    public static String[] fieldNames = {
        "ABT_DETAIL_ID",
        "ABT_MAIN_ID",
        "ABT_TARIF",
        "USAHA_ID"
    };

    public static int[] fieldTypes = {
        TYPE_LONG + TYPE_PK + TYPE_ID,
        TYPE_LONG,
        TYPE_INT,
        TYPE_LONG
    };

    public PstABTMasterDetail() {
    }

    public PstABTMasterDetail(int i) throws DBException {
        super(new PstABTMasterDetail());
    }

    public PstABTMasterDetail(String sOid) throws DBException {
        super(new PstABTMasterDetail(0));
        if (!locate(sOid)) {
            throw new DBException(this, DBException.RECORD_NOT_FOUND);
        } else {
            return;
        }
    }

    public PstABTMasterDetail(long lOid) throws DBException {
        super(new PstABTMasterDetail(0));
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
        return TBL_ABT_MASTER_DETAIL;
    }

    public String[] getFieldNames() {
        return fieldNames;
    }

    public int[] getFieldTypes() {
        return fieldTypes;
    }

    public String getPersistentName() {
        return new PstABTMasterDetail().getClass().getName();
    }

    public static ABTMasterDetail fetchExc(long oid) throws DBException {
        try {
            ABTMasterDetail entABTMasterDetail = new ABTMasterDetail();
            PstABTMasterDetail pstABTMasterDetail = new PstABTMasterDetail(oid);
            entABTMasterDetail.setOID(oid);
            entABTMasterDetail.setAbtMainId(pstABTMasterDetail.getLong(FLD_ABT_MAIN_ID));
            entABTMasterDetail.setAbtTarif(pstABTMasterDetail.getInt(FLD_ABT_TARIF));
            entABTMasterDetail.setUsahaId(pstABTMasterDetail.getLong(FLD_USAHA_ID));
            return entABTMasterDetail;
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstABTMasterDetail(0), DBException.UNKNOWN);
        }
    }

    public long fetchExc(Entity entity) throws Exception {
        ABTMasterDetail entABTMasterDetail = fetchExc(entity.getOID());
        entity = (Entity) entABTMasterDetail;
        return entABTMasterDetail.getOID();
    }

    public static synchronized long updateExc(ABTMasterDetail entABTMasterDetail) throws DBException {
        try {
            if (entABTMasterDetail.getOID() != 0) {
                PstABTMasterDetail pstABTMasterDetail = new PstABTMasterDetail(entABTMasterDetail.getOID());
                pstABTMasterDetail.setLong(FLD_ABT_MAIN_ID, entABTMasterDetail.getAbtMainId());
                pstABTMasterDetail.setInt(FLD_ABT_TARIF, entABTMasterDetail.getAbtTarif());
                pstABTMasterDetail.setLong(FLD_USAHA_ID, entABTMasterDetail.getUsahaId());
                pstABTMasterDetail.update();
                return entABTMasterDetail.getOID();
            }
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstABTMasterDetail(0), DBException.UNKNOWN);
        }
        return 0;
    }
    
    //update only Tarif
     public static synchronized long updateTarif(ABTMasterDetail entABTMasterDetail) throws DBException {
        try {
            if (entABTMasterDetail.getOID() != 0) {
                PstABTMasterDetail pstABTMasterDetail = new PstABTMasterDetail(entABTMasterDetail.getOID());
                pstABTMasterDetail.setInt(FLD_ABT_TARIF, entABTMasterDetail.getAbtTarif());
                pstABTMasterDetail.update();
                return entABTMasterDetail.getOID();
            }
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstABTMasterDetail(0), DBException.UNKNOWN);
        }
        return 0;
    }

    public long updateExc(Entity entity) throws Exception {
        return updateExc((ABTMasterDetail) entity);
    }

    public static synchronized long deleteExc(long oid) throws DBException {
        try {
            PstABTMasterDetail pstABTMasterDetail = new PstABTMasterDetail(oid);
            pstABTMasterDetail.delete();
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstABTMasterDetail(0), DBException.UNKNOWN);
        }
        return oid;
    }
    
    //selete tarif where abt_main_id
    public static synchronized long deleteTarif(long oid) throws DBException {
        String sql = "";
        try {
            sql = "DELETE FROM "+PstABTMasterDetail.TBL_ABT_MASTER_DETAIL+" "
                    + "WHERE "
                    + ""+PstABTMasterDetail.fieldNames[PstABTMasterDetail.FLD_ABT_MAIN_ID]+" = "+oid+"";
            DBHandler.execUpdate(sql);
        }catch (Exception e) {
            throw new DBException(new PstAbtMasterMain(0), DBException.UNKNOWN);
        }
        return oid;
    }
    
    public long deleteExc(Entity entity) throws Exception {
        if (entity == null) {
            throw new DBException(this, DBException.RECORD_NOT_FOUND);
        }
        return deleteExc(entity.getOID());
    }

    public static synchronized long insertExc(ABTMasterDetail entABTMasterDetail) throws DBException {
        try {
            PstABTMasterDetail pstABTMasterDetail = new PstABTMasterDetail(0);
            pstABTMasterDetail.setLong(FLD_ABT_MAIN_ID, entABTMasterDetail.getAbtMainId());
            pstABTMasterDetail.setInt(FLD_ABT_TARIF, entABTMasterDetail.getAbtTarif());
            pstABTMasterDetail.setLong(FLD_USAHA_ID, entABTMasterDetail.getUsahaId());
            pstABTMasterDetail.insert();
            entABTMasterDetail.setOID(pstABTMasterDetail.getLong(FLD_ABT_DETAIL_ID));
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstABTMasterDetail(0), DBException.UNKNOWN);
        }
        return entABTMasterDetail.getOID();
    }
    
    //insert tarif 0 contum
    public static synchronized long insertTarif(ABTMasterDetail entABTMasterDetail) throws DBException {
        try {
            PstABTMasterDetail pstABTMasterDetail = new PstABTMasterDetail(0);
            pstABTMasterDetail.setLong(FLD_ABT_MAIN_ID, entABTMasterDetail.getAbtMainId());
            pstABTMasterDetail.setInt(FLD_ABT_TARIF, entABTMasterDetail.getAbtTarif());
            pstABTMasterDetail.setLong(FLD_USAHA_ID, entABTMasterDetail.getUsahaId());
            pstABTMasterDetail.insert();
            entABTMasterDetail.setOID(pstABTMasterDetail.getLong(FLD_ABT_DETAIL_ID));
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstABTMasterDetail(0), DBException.UNKNOWN);
        }
        return entABTMasterDetail.getOID();
    }

    public long insertExc(Entity entity) throws Exception {
        return insertExc((ABTMasterDetail) entity);
    }

    public static void resultToObject(ResultSet rs, ABTMasterDetail entABTMasterDetail) {
        try {
            entABTMasterDetail.setOID(rs.getLong(PstABTMasterDetail.fieldNames[PstABTMasterDetail.FLD_ABT_DETAIL_ID]));
            entABTMasterDetail.setAbtMainId(rs.getLong(PstABTMasterDetail.fieldNames[PstABTMasterDetail.FLD_ABT_MAIN_ID]));
            entABTMasterDetail.setAbtTarif(rs.getInt(PstABTMasterDetail.fieldNames[PstABTMasterDetail.FLD_ABT_TARIF]));
            entABTMasterDetail.setUsahaId(rs.getLong(PstABTMasterDetail.fieldNames[PstABTMasterDetail.FLD_USAHA_ID]));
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
            String sql = "SELECT * FROM " + TBL_ABT_MASTER_DETAIL;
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
                ABTMasterDetail entABTMasterDetail = new ABTMasterDetail();
                resultToObject(rs, entABTMasterDetail);
                lists.add(entABTMasterDetail);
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

    public static boolean checkOID(long entABTMasterDetailId) {
        DBResultSet dbrs = null;
        boolean result = false;
        try {
            String sql = "SELECT * FROM " + TBL_ABT_MASTER_DETAIL + " WHERE "
                    + PstABTMasterDetail.fieldNames[PstABTMasterDetail.FLD_ABT_DETAIL_ID] + " = " + entABTMasterDetailId;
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
            String sql = "SELECT COUNT(" + PstABTMasterDetail.fieldNames[PstABTMasterDetail.FLD_ABT_DETAIL_ID] + ") FROM " + TBL_ABT_MASTER_DETAIL;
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
                    ABTMasterDetail entABTMasterDetail = (ABTMasterDetail) list.get(ls);
                    if (oid == entABTMasterDetail.getOID()) {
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
