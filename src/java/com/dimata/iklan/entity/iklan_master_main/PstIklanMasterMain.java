package com.dimata.iklan.entity.iklan_master_main;


import java.sql.*;
import com.dimata.util.lang.I_Language;
import com.dimata.qdep.db.*;
import com.dimata.qdep.entity.*;
import com.dimata.util.Command;
import java.util.Vector;

public class PstIklanMasterMain extends DBHandler implements I_DBInterface, I_DBType, I_PersintentExc, I_Language {

    public static final String TBL_IKLAN_MASTER_MAIN = "reklame_master_main";
    public static final int FLD_REK_MAIN_ID = 0;
    public static final int FLD_REK_JENIS_ID = 1;
    public static final int FLD_REK_LOKASI_ID = 2;
    public static final int FLD_START_DATE = 3;
    public static final int FLD_END_DATE = 4;
    public static final int FLD_REG_DATE = 5;
    public static final int FLD_EDIT_DATE = 6;
    public static final int FLD_OID_MAIN_PERIODE = 7;//03-04-2020 2017231

    public static String[] fieldNames = {
        "REK_MAIN_ID",
        "REK_JENIS_ID",
        "REK_LOKASI_ID",
        "START_DATE",
        "END_DATE",
        "REG_DATE",
        "EDIT_DATE",
        "OID_MAIN_PERIODE"//03-04-2020 2017231
    };

    public static int[] fieldTypes = {
        TYPE_LONG + TYPE_PK + TYPE_ID,
        TYPE_LONG,
        TYPE_LONG,
        TYPE_DATE,
        TYPE_DATE,
        TYPE_DATE,
        TYPE_DATE,
        TYPE_LONG,
    };

    public PstIklanMasterMain() {
    }

    public PstIklanMasterMain(int i) throws DBException {
        super(new PstIklanMasterMain());
    }

    public PstIklanMasterMain(String sOid) throws DBException {
        super(new PstIklanMasterMain(0));
        if (!locate(sOid)) {
            throw new DBException(this, DBException.RECORD_NOT_FOUND);
        } else {
            return;
        }
    }

    public PstIklanMasterMain(long lOid) throws DBException {
        super(new PstIklanMasterMain(0));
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
        return TBL_IKLAN_MASTER_MAIN;
    }

    public String[] getFieldNames() {
        return fieldNames;
    }

    public int[] getFieldTypes() {
        return fieldTypes;
    }

    public String getPersistentName() {
        return new PstIklanMasterMain().getClass().getName();
    }

    public static IklanMasterMain fetchExc(long oid) throws DBException {
        try {
            IklanMasterMain entIklanMasterMain = new IklanMasterMain();
            PstIklanMasterMain pstIklanMasterMain = new PstIklanMasterMain(oid);
            entIklanMasterMain.setOID(oid);
            entIklanMasterMain.setRek_jenis_id(pstIklanMasterMain.getLong(FLD_REK_JENIS_ID));
            entIklanMasterMain.setRek_lokasi(pstIklanMasterMain.getLong(FLD_REK_LOKASI_ID));
            entIklanMasterMain.setStart_date(pstIklanMasterMain.getDate(FLD_START_DATE));
            entIklanMasterMain.setEnd_date(pstIklanMasterMain.getDate(FLD_END_DATE));
            entIklanMasterMain.setReg_date(pstIklanMasterMain.getDate(FLD_REG_DATE));
            entIklanMasterMain.setEdit_date(pstIklanMasterMain.getDate(FLD_EDIT_DATE));
            entIklanMasterMain.setOid_main_periode(pstIklanMasterMain.getlong(FLD_OID_MAIN_PERIODE));
            return entIklanMasterMain;
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstIklanMasterMain(0), DBException.UNKNOWN);
        }
    }

    public long fetchExc(Entity entity) throws Exception {
        IklanMasterMain entIklanMasterMain = fetchExc(entity.getOID());
        entity = (Entity) entIklanMasterMain;
        return entIklanMasterMain.getOID();
    }

    public static synchronized long updateExc(IklanMasterMain entIklanMasterMain) throws DBException {
        try {
            if (entIklanMasterMain.getOID() != 0) {
                PstIklanMasterMain pstIklanMasterMain = new PstIklanMasterMain(entIklanMasterMain.getOID());
                pstIklanMasterMain.setLong(FLD_REK_JENIS_ID, entIklanMasterMain.getRek_jenis_id());
                pstIklanMasterMain.setLong(FLD_REK_LOKASI_ID, entIklanMasterMain.getRek_lokasi());
                pstIklanMasterMain.setDate(FLD_START_DATE, entIklanMasterMain.getStart_date());
                pstIklanMasterMain.setDate(FLD_END_DATE, entIklanMasterMain.getEnd_date());
                pstIklanMasterMain.setDate(FLD_REG_DATE, entIklanMasterMain.getReg_date());
                pstIklanMasterMain.setDate(FLD_EDIT_DATE, entIklanMasterMain.getEdit_date());
                pstIklanMasterMain.update();
                return entIklanMasterMain.getOID();
            }
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstIklanMasterMain(0), DBException.UNKNOWN);
        }
        return 0;
    }
    
    //update kecuali reg_date
        public static synchronized long updateExcs(IklanMasterMain entIklanMasterMain) throws DBException {
        try {
            if (entIklanMasterMain.getOID() != 0) {
                PstIklanMasterMain pstIklanMasterMain = new PstIklanMasterMain(entIklanMasterMain.getOID());
                pstIklanMasterMain.setLong(FLD_REK_JENIS_ID, entIklanMasterMain.getRek_jenis_id());
                pstIklanMasterMain.setLong(FLD_REK_LOKASI_ID, entIklanMasterMain.getRek_lokasi());
                pstIklanMasterMain.setDate(FLD_START_DATE, entIklanMasterMain.getStart_date());
                pstIklanMasterMain.setDate(FLD_END_DATE, entIklanMasterMain.getEnd_date());
                pstIklanMasterMain.setDate(FLD_EDIT_DATE, entIklanMasterMain.getEdit_date());
                pstIklanMasterMain.update();
                return entIklanMasterMain.getOID();
            }
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstIklanMasterMain(0), DBException.UNKNOWN);
        }
        return 0;
    }

    public long updateExc(Entity entity) throws Exception {
        return updateExc((IklanMasterMain) entity);
    }

    public static synchronized long deleteExc(long oid) throws DBException {
        try {
            PstIklanMasterMain pstIklanMasterMain = new PstIklanMasterMain(oid);
            pstIklanMasterMain.delete();
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstIklanMasterMain(0), DBException.UNKNOWN);
        }
        return oid;
    }

    public long deleteExc(Entity entity) throws Exception {
        if (entity == null) {
            throw new DBException(this, DBException.RECORD_NOT_FOUND);
        }
        return deleteExc(entity.getOID());
    }

    public static synchronized long insertExc(IklanMasterMain entIklanMasterMain) throws DBException {
        try {
            PstIklanMasterMain pstIklanMasterMain = new PstIklanMasterMain(0);
            pstIklanMasterMain.setLong(FLD_REK_JENIS_ID, entIklanMasterMain.getRek_jenis_id());
            pstIklanMasterMain.setLong(FLD_REK_LOKASI_ID, entIklanMasterMain.getRek_lokasi());
            pstIklanMasterMain.setDate(FLD_START_DATE, entIklanMasterMain.getStart_date());
            pstIklanMasterMain.setDate(FLD_END_DATE, entIklanMasterMain.getEnd_date());
            pstIklanMasterMain.setDate(FLD_REG_DATE, entIklanMasterMain.getReg_date());
            pstIklanMasterMain.setDate(FLD_EDIT_DATE, entIklanMasterMain.getEdit_date());
            pstIklanMasterMain.setLong(FLD_OID_MAIN_PERIODE, entIklanMasterMain.getOid_main_periode());
            pstIklanMasterMain.insert();
            entIklanMasterMain.setOID(pstIklanMasterMain.getlong(FLD_REK_MAIN_ID));
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstIklanMasterMain(0), DBException.UNKNOWN);
        }
        return entIklanMasterMain.getOID();
    }

    public long insertExc(Entity entity) throws Exception {
        return insertExc((IklanMasterMain) entity);
    }

    public static void resultToObject(ResultSet rs, IklanMasterMain entIklanMasterMain) {
        try {
            entIklanMasterMain.setOID(rs.getLong(PstIklanMasterMain.fieldNames[PstIklanMasterMain.FLD_REK_MAIN_ID]));
            entIklanMasterMain.setRek_jenis_id(rs.getLong(PstIklanMasterMain.fieldNames[PstIklanMasterMain.FLD_REK_JENIS_ID]));
            entIklanMasterMain.setRek_lokasi(rs.getLong(PstIklanMasterMain.fieldNames[PstIklanMasterMain.FLD_REK_LOKASI_ID]));
            entIklanMasterMain.setStart_date(rs.getDate(PstIklanMasterMain.fieldNames[PstIklanMasterMain.FLD_START_DATE]));
            entIklanMasterMain.setEnd_date(rs.getDate(PstIklanMasterMain.fieldNames[PstIklanMasterMain.FLD_END_DATE]));
            entIklanMasterMain.setReg_date(rs.getDate(PstIklanMasterMain.fieldNames[PstIklanMasterMain.FLD_REG_DATE]));
            entIklanMasterMain.setEdit_date(rs.getDate(PstIklanMasterMain.fieldNames[PstIklanMasterMain.FLD_EDIT_DATE]));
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
            String sql = "SELECT * FROM " + TBL_IKLAN_MASTER_MAIN;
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
                IklanMasterMain entIklanMasterMain = new IklanMasterMain();
                resultToObject(rs, entIklanMasterMain);
                lists.add(entIklanMasterMain);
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
    
    //menghitung data reklame main dari periode
    public static int countDataMain(int limitStart, int recordToGet, String whereClause, String order) {
        int data = 0;
        DBResultSet dbrs = null;
        try {
            String sql = "SELECT COUNT(*) FROM " + TBL_IKLAN_MASTER_MAIN;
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
                data = rs.getInt(1);
            }
            rs.close();
            return data;
        } catch (Exception e) {
            System.out.println(e);
        } finally {
            DBResultSet.close(dbrs);
        }
        return data;
    }

    public static boolean checkOID(long entIklanMasterMainId) {
        DBResultSet dbrs = null;
        boolean result = false;
        try {
            String sql = "SELECT * FROM " + TBL_IKLAN_MASTER_MAIN + " WHERE "
                    + PstIklanMasterMain.fieldNames[PstIklanMasterMain.FLD_REK_MAIN_ID] + " = " + entIklanMasterMainId;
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
            String sql = "SELECT COUNT(" + PstIklanMasterMain.fieldNames[PstIklanMasterMain.FLD_REK_MAIN_ID] + ") FROM " + TBL_IKLAN_MASTER_MAIN;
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
                    IklanMasterMain entIklanMasterMain = (IklanMasterMain) list.get(ls);
                    if (oid == entIklanMasterMain.getOID()) {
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
    
    //delete by  main_id
    public static synchronized long deleteMainId(String whereClause) throws DBException {
       String sql = "";
        try {
            sql = "DELETE FROM "+PstIklanMasterMain.TBL_IKLAN_MASTER_MAIN+" "
                    + "WHERE "+whereClause;
            DBHandler.execUpdate(sql);
        }catch (Exception e) {
            throw new DBException(new PstIklanMasterMain(0), DBException.UNKNOWN);
        }
        return 1;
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
