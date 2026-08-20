package com.dimata.wpupload.entity.esptpd;


import com.dimata.abt_pdam.entity.jenisPajak.JenisPajak;
import com.dimata.abt_pdam.entity.jenisPajak.PstJenisPajak;
import java.sql.*;
import com.dimata.util.lang.I_Language;
import com.dimata.qdep.db.*;
import com.dimata.qdep.entity.*;
import com.dimata.util.Command;
import com.dimata.wpupload.entity.wpnamabadan.JenisUsaha;
import com.dimata.wpupload.entity.wpnamabadan.PstJenisUsaha;
import com.ibm.db2.jcc.am.rn;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Vector;

public class PstTarget extends DBHandler implements I_DBInterface, I_DBType, I_PersintentExc, I_Language {

    public static final String TBL_TARGET = "Target";
    public static final int FLD_TARGET_ID = 0;
    public static final int FLD_JENIS_PAJAK = 1;
    public static final int FLD_JENIS_USAHA = 2;
    public static final int FLD_MASA_PAJAK = 3;
    public static final int FLD_TAHUN_PAJAK = 4;
    public static final int FLD_TARGET = 5;
    public static final int FLD_REG_DATE = 6;

    public static String[] fieldNames = {
        "TARGET_ID",
        "JENIS_PAJAK",
        "JENIS_USAHA",
        "MASA_PAJAK",
        "TAHUN_PAJAK",
        "TARGET",
        "REG_DATE"
    };

    public static int[] fieldTypes = {
        TYPE_LONG + TYPE_PK + TYPE_ID,
        TYPE_LONG,
        TYPE_LONG,
        TYPE_STRING,
        TYPE_STRING,
        TYPE_FLOAT,
        TYPE_DATE
    };

    public PstTarget() {
    }

    public PstTarget(int i) throws DBException {
        super(new PstTarget());
    }

    public PstTarget(String sOid) throws DBException {
        super(new PstTarget(0));
        if (!locate(sOid)) {
            throw new DBException(this, DBException.RECORD_NOT_FOUND);
        } else {
            return;
        }
    }

    public PstTarget(long lOid) throws DBException {
        super(new PstTarget(0));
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
        return TBL_TARGET;
    }

    public String[] getFieldNames() {
        return fieldNames;
    }

    public int[] getFieldTypes() {
        return fieldTypes;
    }

    public String getPersistentName() {
        return new PstTarget().getClass().getName();
    }

    public static Target fetchExc(long oid) throws DBException {
        try {
            Target entTarget = new Target();
            PstTarget pstTarget = new PstTarget(oid);
            entTarget.setOID(oid);
            entTarget.setJenis_pajak(pstTarget.getlong(FLD_JENIS_PAJAK));
            entTarget.setJenis_usaha(pstTarget.getlong(FLD_JENIS_USAHA));
            entTarget.setMasa_pajak(pstTarget.getString(FLD_MASA_PAJAK));
            entTarget.setTahun_pajak(pstTarget.getString(FLD_TAHUN_PAJAK));
            entTarget.setTarget(pstTarget.getdouble(FLD_TARGET));
           
            //entTarget.setReg_date(dateobj);
            return entTarget;
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstTarget(0), DBException.UNKNOWN);
        }
    }

    public long fetchExc(Entity entity) throws Exception {
        Target entTarget = fetchExc(entity.getOID());
        entity = (Entity) entTarget;
        return entTarget.getOID();
    }

    public static synchronized long updateExc(Target entTarget) throws DBException {
        try {
            if (entTarget.getOID() != 0) {
                PstTarget pstTarget = new PstTarget(entTarget.getOID());
                pstTarget.setLong(FLD_JENIS_PAJAK, entTarget.getJenis_pajak());
                pstTarget.setLong(FLD_JENIS_USAHA, entTarget.getJenis_usaha());
                pstTarget.setString(FLD_MASA_PAJAK, entTarget.getMasa_pajak());
                pstTarget.setString(FLD_TAHUN_PAJAK, entTarget.getTahun_pajak());
                pstTarget.setDouble(FLD_TARGET, entTarget.getTarget());
                //pstTarget.setDate(FLD_REG_DATE, entTarget.getReg_date());
                pstTarget.update();
                return entTarget.getOID();
            }
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstTarget(0), DBException.UNKNOWN);
        }
        return 0;
    }

    public long updateExc(Entity entity) throws Exception {
        return updateExc((Target) entity);
    }

    public static synchronized long deleteExc(long oid) throws DBException {
        try {
            PstTarget pstTarget = new PstTarget(oid);
            pstTarget.delete();
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstTarget(0), DBException.UNKNOWN);
        }
        return oid;
    }

    public long deleteExc(Entity entity) throws Exception {
        if (entity == null) {
            throw new DBException(this, DBException.RECORD_NOT_FOUND);
        }
        return deleteExc(entity.getOID());
    }

    public static synchronized long insertExc(Target entTarget) throws DBException {
        try {
            PstTarget pstTarget = new PstTarget(0);
            pstTarget.setLong(FLD_JENIS_PAJAK, entTarget.getJenis_pajak());
            pstTarget.setLong(FLD_JENIS_USAHA, entTarget.getJenis_usaha());
            pstTarget.setString(FLD_MASA_PAJAK, entTarget.getMasa_pajak());
            pstTarget.setString(FLD_TAHUN_PAJAK, entTarget.getTahun_pajak());
            pstTarget.setDouble(FLD_TARGET, entTarget.getTarget());
            pstTarget.setDate(FLD_REG_DATE, entTarget.getReg_date());
            pstTarget.insert();
            entTarget.setOID(pstTarget.getlong(FLD_TARGET_ID));
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstTarget(0), DBException.UNKNOWN);
        }
        return entTarget.getOID();
    }
    
     public static synchronized long insertExcAuto12Month(Target entTarget) throws DBException {
        try {
            PstTarget pstTarget = new PstTarget(0);
            pstTarget.setLong(FLD_JENIS_PAJAK, entTarget.getJenis_pajak());
            pstTarget.setLong(FLD_JENIS_USAHA, entTarget.getJenis_usaha());
            pstTarget.setString(FLD_MASA_PAJAK, entTarget.getMasa_pajak());
            pstTarget.setString(FLD_TAHUN_PAJAK, entTarget.getTahun_pajak());
            pstTarget.setDouble(FLD_TARGET, entTarget.getTarget());
            pstTarget.setDate(FLD_REG_DATE, entTarget.getReg_date());
            pstTarget.insert();
            entTarget.setOID(pstTarget.getlong(FLD_TARGET_ID));
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstTarget(0), DBException.UNKNOWN);
        }
        return entTarget.getOID();
    }

    public long insertExc(Entity entity) throws Exception {
        return insertExc((Target) entity);
    }

    public static void resultToObject(ResultSet rs, Target entTarget) {
        try {
            entTarget.setOID(rs.getLong(PstTarget.fieldNames[PstTarget.FLD_TARGET_ID]));
            entTarget.setJenis_pajak(rs.getLong(PstTarget.fieldNames[PstTarget.FLD_JENIS_PAJAK]));
            entTarget.setJenis_usaha(rs.getLong(PstTarget.fieldNames[PstTarget.FLD_JENIS_USAHA]));
            entTarget.setMasa_pajak(rs.getString(PstTarget.fieldNames[PstTarget.FLD_MASA_PAJAK]));
            entTarget.setTahun_pajak(rs.getString(PstTarget.fieldNames[PstTarget.FLD_TAHUN_PAJAK]));
            entTarget.setTarget(rs.getDouble(PstTarget.fieldNames[PstTarget.FLD_TARGET]));
            entTarget.setReg_date(rs.getDate(PstTarget.fieldNames[PstTarget.FLD_REG_DATE]));
        } catch (Exception e) {
        }
    }
    
    public static void rtoJoin(ResultSet rs, Vector tmp) {
        try {
            Target entTarget = (Target) tmp.get(0);
            JenisPajak entJenisPajak = (JenisPajak) tmp.get(1);
            JenisUsaha entJenisUsaha = (JenisUsaha) tmp.get(2);
            
            entTarget.setOID(rs.getLong(PstTarget.fieldNames[PstTarget.FLD_TARGET_ID]));
            entTarget.setJenis_pajak(rs.getLong(PstTarget.fieldNames[PstTarget.FLD_JENIS_PAJAK]));
            entTarget.setJenis_usaha(rs.getLong(PstTarget.fieldNames[PstTarget.FLD_JENIS_USAHA]));
            entTarget.setMasa_pajak(rs.getString(PstTarget.fieldNames[PstTarget.FLD_MASA_PAJAK]));
            entTarget.setTahun_pajak(rs.getString(PstTarget.fieldNames[PstTarget.FLD_TAHUN_PAJAK]));
            entTarget.setTarget(rs.getDouble(PstTarget.fieldNames[PstTarget.FLD_TARGET]));
            entTarget.setReg_date(rs.getDate(PstTarget.fieldNames[PstTarget.FLD_REG_DATE]));
            
            entJenisPajak.setNama(rs.getString("namaPajak"));
            entJenisUsaha.setNama(rs.getString(PstJenisUsaha.fieldNames[PstJenisUsaha.FLD_NAMA]));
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
            String sql = "SELECT * FROM " + TBL_TARGET;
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
                Target entTarget = new Target();
                resultToObject(rs, entTarget);
                lists.add(entTarget);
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
    
    //4-12-2019 2017132
    public static Vector listJoin(int limitStart, int recordToGet, String whereClause, String order) {
        Vector lists = new Vector();
        DBResultSet dbrs = null;
        try {
            String sql = "SELECT\n" +
                        "`"+PstJenisPajak.TBL_JENIS_PAJAK+"`.`"+PstJenisPajak.fieldNames[PstJenisPajak.FLD_NAMA]+"` AS namaPajak,\n" +
                        "IFNULL(`"+PstJenisUsaha.TBL_JENIS_USAHA+"`.`"+PstJenisUsaha.fieldNames[PstJenisPajak.FLD_NAMA]+"`,'-')AS nama,\n" +
                        "`"+PstTarget.TBL_TARGET+"`.`"+PstTarget.fieldNames[PstTarget.FLD_TARGET_ID]+"`,\n" +
                        "`"+PstTarget.TBL_TARGET+"`.`"+PstTarget.fieldNames[PstTarget.FLD_JENIS_PAJAK]+"`,\n" +
                        "`"+PstTarget.TBL_TARGET+"`.`"+PstTarget.fieldNames[PstTarget.FLD_JENIS_USAHA]+"`,"+
                        "`"+PstTarget.TBL_TARGET+"`.`"+PstTarget.fieldNames[PstTarget.FLD_MASA_PAJAK]+"`,\n" +
                        "`"+PstTarget.TBL_TARGET+"`.`"+PstTarget.fieldNames[PstTarget.FLD_TAHUN_PAJAK]+"`,\n" +
                        "`"+PstTarget.TBL_TARGET+"`.`"+PstTarget.fieldNames[PstTarget.FLD_TARGET]+"`,\n" +
                        "`"+PstTarget.TBL_TARGET+"`.`"+PstTarget.fieldNames[PstTarget.FLD_REG_DATE]+"`\n" +
                        "FROM \n" +
                        "`"+PstTarget.TBL_TARGET+"`\n" +
                        "LEFT JOIN \n" +
                        "`"+PstJenisPajak.TBL_JENIS_PAJAK+"`\n" +
                        "ON `"+PstTarget.TBL_TARGET+"`.`"+PstTarget.fieldNames[PstTarget.FLD_JENIS_PAJAK]+"`=`"+PstJenisPajak.TBL_JENIS_PAJAK+"`.`"+PstJenisPajak.fieldNames[PstJenisPajak.FLD_OID_JENIS]+"`\n" +
                        "LEFT JOIN\n" +
                        "`"+PstJenisUsaha.TBL_JENIS_USAHA+"`\n" +
                        "ON\n" +
                        "`"+PstTarget.TBL_TARGET+"`.`"+PstTarget.fieldNames[PstTarget.FLD_JENIS_USAHA]+"`=`"+PstJenisUsaha.TBL_JENIS_USAHA+"`.`"+PstJenisUsaha.fieldNames[PstJenisUsaha.FLD_NOMER]+"`";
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
                Vector tmp = new Vector();
                
                Target entTarget = new Target();
                tmp.add(entTarget);
                JenisPajak entJenisPajak = new JenisPajak();
                tmp.add(entJenisPajak);
                JenisUsaha entJenisUsaha = new JenisUsaha();
                tmp.add(entJenisUsaha);
                
                rtoJoin(rs, tmp);
                lists.add(tmp);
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

    public static boolean checkOID(long entTargetId) {
        DBResultSet dbrs = null;
        boolean result = false;
        try {
            String sql = "SELECT * FROM " + TBL_TARGET + " WHERE "
                    + PstTarget.fieldNames[PstTarget.FLD_TARGET_ID] + " = " + entTargetId;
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
            String sql = "SELECT COUNT(" + PstTarget.fieldNames[PstTarget.FLD_TARGET_ID] + ") FROM " + TBL_TARGET;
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
                    Target entTarget = (Target) list.get(ls);
                    if (oid == entTarget.getOID()) {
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
