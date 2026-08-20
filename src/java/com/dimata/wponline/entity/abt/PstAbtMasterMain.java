package com.dimata.wponline.entity.abt;

import com.dimata.cmd_response;
import com.dimata.util.lang.I_Language;
import com.dimata.qdep.db.*;
import com.dimata.qdep.entity.*;
import com.dimata.util.Command;
import com.dimata.wpupload.logoffice.log_office;
import java.sql.ResultSet;
import java.text.SimpleDateFormat;
import java.util.Vector;

public class PstAbtMasterMain extends DBHandler implements I_DBInterface, I_DBType, I_PersintentExc, I_Language {

    public static final String TBL_ABT_MASTER_MAIN = "abt_master_main";
    public static final int FLD_ABT_ID = 0;
    public static final int FLD_ABT_JANGKAUAN = 1;
    public static final int FLD_START_DATE = 2;
    public static final int FLD_END_DATE = 3;
    public static final int FLD_RANGE_START = 4;
    public static final int FLD_RANGE_END = 5;
    public static final int FLD_PARENT_ABT = 6;

    public static String[] fieldNames = {
        "ABT_ID",
        "ABT_JANGKAUAN",
        "START_DATE",
        "END_DATE",
        "RANGE_START",
        "RANGE_END",
        "PARENT_ABT"
    };

    public static int[] fieldTypes = {
        TYPE_LONG + TYPE_PK + TYPE_ID,
        TYPE_LONG,
        TYPE_DATE,
        TYPE_DATE,
        TYPE_INT,
        TYPE_INT,
        TYPE_LONG
    };

    public PstAbtMasterMain() {
    }

    public PstAbtMasterMain(int i) throws DBException {
        super(new PstAbtMasterMain());
    }

    public PstAbtMasterMain(String sOid) throws DBException {
        super(new PstAbtMasterMain(0));
        if (!locate(sOid)) {
            throw new DBException(this, DBException.RECORD_NOT_FOUND);
        } else {
            return;
        }
    }

    public PstAbtMasterMain(long lOid) throws DBException {
        super(new PstAbtMasterMain(0));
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
        return TBL_ABT_MASTER_MAIN;
    }

    public String[] getFieldNames() {
        return fieldNames;
    }

    public int[] getFieldTypes() {
        return fieldTypes;
    }

    public String getPersistentName() {
        return new PstAbtMasterMain().getClass().getName();
    }

    public static AbtMasterMain fetchExc(long oid) throws DBException {
        try {
            AbtMasterMain entAbtMasterMain = new AbtMasterMain();
            PstAbtMasterMain pstAbtMasterMain = new PstAbtMasterMain(oid);
            entAbtMasterMain.setOID(oid);
            entAbtMasterMain.setABT_JANGKAUAN(pstAbtMasterMain.getlong(FLD_ABT_JANGKAUAN));
            entAbtMasterMain.setSTART_DATE(pstAbtMasterMain.getDate(FLD_START_DATE));
            entAbtMasterMain.setEND_DATE(pstAbtMasterMain.getDate(FLD_END_DATE));
            entAbtMasterMain.setRANGE_START(pstAbtMasterMain.getInt(FLD_RANGE_START));
            entAbtMasterMain.setRANGE_END(pstAbtMasterMain.getInt(FLD_RANGE_END));
            entAbtMasterMain.setpARENT_ABT(pstAbtMasterMain.getlong(FLD_PARENT_ABT));
            return entAbtMasterMain;
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstAbtMasterMain(0), DBException.UNKNOWN);
        }
    }

    public long fetchExc(Entity entity) throws Exception {
        AbtMasterMain entAbtMasterMain = fetchExc(entity.getOID());
        entity = (Entity) entAbtMasterMain;
        return entAbtMasterMain.getOID();
    }

    public static synchronized long updateExc(AbtMasterMain entAbtMasterMain) throws DBException {
        try {
            if (entAbtMasterMain.getOID() != 0) {
                PstAbtMasterMain pstAbtMasterMain = new PstAbtMasterMain(entAbtMasterMain.getOID());
                pstAbtMasterMain.setLong(FLD_ABT_JANGKAUAN, entAbtMasterMain.getABT_JANGKAUAN());
                pstAbtMasterMain.setDate(FLD_START_DATE, entAbtMasterMain.getSTART_DATE());
                pstAbtMasterMain.setDate(FLD_END_DATE, entAbtMasterMain.getEND_DATE());
                pstAbtMasterMain.setInt(FLD_RANGE_START, entAbtMasterMain.getRANGE_START());
                pstAbtMasterMain.setInt(FLD_RANGE_END, entAbtMasterMain.getRANGE_END());
                pstAbtMasterMain.update();
                return entAbtMasterMain.getOID();
            }
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstAbtMasterMain(0), DBException.UNKNOWN);
        }
        return 0;
    }
    
    //update start and end date parent in tbl master main
    public static synchronized long updatedateParent(AbtMasterMain entAbtMasterMain) throws DBException {
        DBResultSet dbrs = null;
        SimpleDateFormat simpledateformat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        String start_date = "DATE_FORMAT('" + simpledateformat.format(entAbtMasterMain.getSTART_DATE()) + "', '%Y-%m-%d %T')";
        String end_date = "DATE_FORMAT('" + simpledateformat.format(entAbtMasterMain.getEND_DATE()) + "', '%Y-%m-%d %T')";
        try {
            if (entAbtMasterMain.getOID() != 0) {
                String sql = "UPDATE "+PstAbtMasterMain.TBL_ABT_MASTER_MAIN+" \n" +
                            "SET "+PstAbtMasterMain.fieldNames[PstAbtMasterMain.FLD_START_DATE]+" = "+start_date+"\n" +
                            ","+PstAbtMasterMain.fieldNames[PstAbtMasterMain.FLD_END_DATE]+" = "+end_date+"\n"+
                            " WHERE \n" +
                            ""+PstAbtMasterMain.fieldNames[PstAbtMasterMain.FLD_ABT_ID]+" = "+entAbtMasterMain.getpARENT_ABT()+" \n";
                try {
                    DBHandler.execUpdate(sql);
                } catch (Exception e) {
                    return cmd_response.FAILED;
                }

            }
        } catch (Exception e) {
            throw new DBException(new PstAbtMasterMain(0), DBException.UNKNOWN);
        }finally {
            DBResultSet.close(dbrs);
        }
        return cmd_response.SUCCES;
    }
    
    //update start,end date and jangkauan child in tbl master main
    public static synchronized long updatedateChild(AbtMasterMain entAbtMasterMain, String old_jangkau) throws DBException {
        DBResultSet dbrs = null;
        SimpleDateFormat simpledateformat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        String start_date = "DATE_FORMAT('" + simpledateformat.format(entAbtMasterMain.getSTART_DATE()) + "', '%Y-%m-%d %T')";
        String end_date = "DATE_FORMAT('" + simpledateformat.format(entAbtMasterMain.getEND_DATE()) + "', '%Y-%m-%d %T')";
        try {
            if (entAbtMasterMain.getOID() != 0) {
                String sql = "UPDATE "+PstAbtMasterMain.TBL_ABT_MASTER_MAIN+" \n" +
                            "SET "+PstAbtMasterMain.fieldNames[PstAbtMasterMain.FLD_START_DATE]+" = "+start_date+"\n" +
                            ","+PstAbtMasterMain.fieldNames[PstAbtMasterMain.FLD_END_DATE]+" = "+end_date+"\n"
                            + "," +PstAbtMasterMain.fieldNames[PstAbtMasterMain.FLD_ABT_JANGKAUAN]+" = "+entAbtMasterMain.getABT_JANGKAUAN()+
                            " WHERE \n" +
                            ""+PstAbtMasterMain.fieldNames[PstAbtMasterMain.FLD_PARENT_ABT]+" = "+entAbtMasterMain.getpARENT_ABT()+" AND "
                            +PstAbtMasterMain.fieldNames[PstAbtMasterMain.FLD_ABT_JANGKAUAN]+" = "+old_jangkau;
                try {
                    DBHandler.execUpdate(sql);
                } catch (Exception e) {
                    return cmd_response.FAILED;
                }

            }
        } catch (Exception e) {
            throw new DBException(new PstAbtMasterMain(0), DBException.UNKNOWN);
        }finally {
            DBResultSet.close(dbrs);
        }
        return cmd_response.SUCCES;
    }
    //update range start and end
    public static synchronized long updaterange(AbtMasterMain entAbtMasterMain) throws DBException {
        try {
            if (entAbtMasterMain.getOID() != 0) {
                PstAbtMasterMain pstAbtMasterMain = new PstAbtMasterMain(entAbtMasterMain.getOID());
                pstAbtMasterMain.setInt(FLD_RANGE_START, entAbtMasterMain.getRANGE_START());
                pstAbtMasterMain.setInt(FLD_RANGE_END, entAbtMasterMain.getRANGE_END());
                pstAbtMasterMain.update();
                return entAbtMasterMain.getOID();
            }
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstAbtMasterMain(0), DBException.UNKNOWN);
        }
        return 0;
    }
    
     //update parent id
    public static synchronized long updateparent(AbtMasterMain entAbtMasterMain) throws DBException {
        try {
            if (entAbtMasterMain.getOID() != 0) {
                PstAbtMasterMain pstAbtMasterMain = new PstAbtMasterMain(entAbtMasterMain.getOID());
                pstAbtMasterMain.setLong(FLD_PARENT_ABT, entAbtMasterMain.getpARENT_ABT());
                pstAbtMasterMain.update();
                return entAbtMasterMain.getOID();
            }
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstAbtMasterMain(0), DBException.UNKNOWN);
        }
        return 0;
    }

    public long updateExc(Entity entity) throws Exception {
        return updateExc((AbtMasterMain) entity);
    }

    public static synchronized long deleteExc(long oid) throws DBException {
        AbtMasterMain oldAbtMasterMain = new AbtMasterMain();
        try {
            oldAbtMasterMain = PstAbtMasterMain.fetchExc(oid);
            PstAbtMasterMain pstAbtMasterMain = new PstAbtMasterMain(oid);
            pstAbtMasterMain.delete();
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstAbtMasterMain(0), DBException.UNKNOWN);
        }
        
         //log history
        String ditail = "Detail id "+oldAbtMasterMain.getABT_ID()+" | Tarif "+oldAbtMasterMain.getABT_ID();
        String urlaction = "http://localhost:8081/pdam/AbtAjax?usahaid=&command="+Command.SUBMIT+"&type=addAbtpdam&typefrom="+cmd_response.ADD_DATA_SAME+"&oidAbtPdam="+oldAbtMasterMain.getOID();
        log_office logSysHistory = new log_office();
        logSysHistory.insertLog(oid, ditail, PstAbtMasterMain.TBL_ABT_MASTER_MAIN , "", urlaction, 0);
        
        return oid;
    }
    //delete child
    public static synchronized long deleteChild(String whereClause) throws DBException {
        String sql = "";
        try {
            sql = "DELETE FROM "+PstAbtMasterMain.TBL_ABT_MASTER_MAIN+" "
                    + "WHERE "+whereClause;
            DBHandler.execUpdate(sql);
        }catch (Exception e) {
            throw new DBException(new PstAbtMasterMain(0), DBException.UNKNOWN);
        }
        return 1;
    }

    public long deleteExc(Entity entity) throws Exception {
        if (entity == null) {
            throw new DBException(this, DBException.RECORD_NOT_FOUND);
        }
        return deleteExc(entity.getOID());
    }

    public static synchronized long insertExc(AbtMasterMain entAbtMasterMain) throws DBException {
        try {
            PstAbtMasterMain pstAbtMasterMain = new PstAbtMasterMain(0);
            pstAbtMasterMain.setLong(FLD_ABT_JANGKAUAN, entAbtMasterMain.getABT_JANGKAUAN());
            pstAbtMasterMain.setDate(FLD_START_DATE, entAbtMasterMain.getSTART_DATE());
            pstAbtMasterMain.setDate(FLD_END_DATE, entAbtMasterMain.getEND_DATE());
            pstAbtMasterMain.setInt(FLD_RANGE_START, entAbtMasterMain.getRANGE_START());
            pstAbtMasterMain.setInt(FLD_RANGE_END, entAbtMasterMain.getRANGE_END());
            pstAbtMasterMain.setLong(FLD_PARENT_ABT, entAbtMasterMain.getpARENT_ABT());
            pstAbtMasterMain.insert();
            entAbtMasterMain.setOID(pstAbtMasterMain.getlong(FLD_ABT_ID));
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstAbtMasterMain(0), DBException.UNKNOWN);
        }
        return entAbtMasterMain.getOID();
    }

    public long insertExc(Entity entity) throws Exception {
        return insertExc((AbtMasterMain) entity);
    }

    public static void resultToObject(ResultSet rs, AbtMasterMain entAbtMasterMain) {
        try {
            entAbtMasterMain.setOID(rs.getLong(PstAbtMasterMain.fieldNames[PstAbtMasterMain.FLD_ABT_ID]));
            entAbtMasterMain.setABT_JANGKAUAN(rs.getLong(PstAbtMasterMain.fieldNames[PstAbtMasterMain.FLD_ABT_JANGKAUAN]));
            entAbtMasterMain.setSTART_DATE(rs.getDate(PstAbtMasterMain.fieldNames[PstAbtMasterMain.FLD_START_DATE]));
            entAbtMasterMain.setEND_DATE(rs.getDate(PstAbtMasterMain.fieldNames[PstAbtMasterMain.FLD_END_DATE]));
            entAbtMasterMain.setRANGE_START(rs.getInt(PstAbtMasterMain.fieldNames[PstAbtMasterMain.FLD_RANGE_START]));
            entAbtMasterMain.setRANGE_END(rs.getInt(PstAbtMasterMain.fieldNames[PstAbtMasterMain.FLD_RANGE_END]));
            entAbtMasterMain.setpARENT_ABT(rs.getLong(PstAbtMasterMain.fieldNames[PstAbtMasterMain.FLD_PARENT_ABT]));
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
            String sql = "SELECT * FROM " + TBL_ABT_MASTER_MAIN;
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
                AbtMasterMain entAbtMasterMain = new AbtMasterMain();
                resultToObject(rs, entAbtMasterMain);
                lists.add(entAbtMasterMain);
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
    
    //menggunakan group by
    public static Vector listgroupby (int limitStart, int recordToGet, String whereClause, String order) {
        Vector lists = new Vector();
        DBResultSet dbrs = null;
        try {
            String sql = "SELECT * FROM " + TBL_ABT_MASTER_MAIN+"";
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
                AbtMasterMain entAbtMasterMain = new AbtMasterMain();
                resultToObject(rs, entAbtMasterMain);
                lists.add(entAbtMasterMain);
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
    
    //get jangkauan
    public static Vector listjangkauan(int limitStart, int recordToGet, String whereClause, String order,String group) {
        Vector lists = new Vector();
        DBResultSet dbrs = null;
        try {
            String sql = "SELECT * FROM " + TBL_ABT_MASTER_MAIN;
            if (whereClause != null && whereClause.length() > 0) {
                sql = sql + " WHERE " + whereClause;
            }
            if (group != null && group.length() > 0) {
                sql = sql+" "+group;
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
                AbtMasterMain entAbtMasterMain = new AbtMasterMain();
                resultToObject(rs, entAbtMasterMain);
                lists.add(entAbtMasterMain);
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

    public static boolean checkOID(long entAbtMasterMainId) {
        DBResultSet dbrs = null;
        boolean result = false;
        try {
            String sql = "SELECT * FROM " + TBL_ABT_MASTER_MAIN + " WHERE "
                    + PstAbtMasterMain.fieldNames[PstAbtMasterMain.FLD_ABT_ID] + " = " + entAbtMasterMainId;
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
            String sql = "SELECT COUNT(" + PstAbtMasterMain.fieldNames[PstAbtMasterMain.FLD_ABT_ID] + ") FROM " + TBL_ABT_MASTER_MAIN;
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
                    AbtMasterMain entAbtMasterMain = (AbtMasterMain) list.get(ls);
                    if (oid == entAbtMasterMain.getOID()) {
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
