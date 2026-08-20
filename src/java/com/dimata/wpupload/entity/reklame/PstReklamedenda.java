package com.dimata.wpupload.entity.reklame;


import java.sql.*;
import com.dimata.util.lang.I_Language;
import com.dimata.qdep.db.*;
import com.dimata.qdep.entity.*;
import com.dimata.util.Command;
import com.dimata.wpupload.entity.esptpd.PstReklameSkpdMain;
import java.util.Vector;

public class PstReklamedenda extends DBHandler implements I_DBInterface, I_DBType, I_PersintentExc, I_Language {

    public static final String TBL_REKLAMEDENDA = "reklame_denda";
    public static final int FLD_DENDA_ID = 0;
    public static final int FLD_SKPD_MAIN_ID = 1;
    public static final int FLD_JUMLAH_DENDA = 2;
    public static final int FLD_KODE_SKPD = 3;
    public static final int FLD_BESAR_DENDA = 4;

    public static String[] fieldNames = {
        "DENDA_ID",
        "SKPD_MAIN_ID",
        "JUMLAH_DENDA",
        "KODE_SKPD_DENDA",
        "BESAR_DENDA"
    };

    public static int[] fieldTypes = {
        TYPE_LONG + TYPE_PK + TYPE_ID,
        TYPE_LONG,
        TYPE_FLOAT,
        TYPE_LONG,
        TYPE_INT
    };

    public PstReklamedenda() {
    }

    public PstReklamedenda(int i) throws DBException {
        super(new PstReklamedenda());
    }

    public PstReklamedenda(String sOid) throws DBException {
        super(new PstReklamedenda(0));
        if (!locate(sOid)) {
            throw new DBException(this, DBException.RECORD_NOT_FOUND);
        } else {
            return;
        }
    }

    public PstReklamedenda(long lOid) throws DBException {
        super(new PstReklamedenda(0));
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
        return TBL_REKLAMEDENDA;
    }

    public String[] getFieldNames() {
        return fieldNames;
    }

    public int[] getFieldTypes() {
        return fieldTypes;
    }

    public String getPersistentName() {
        return new PstReklamedenda().getClass().getName();
    }
    
    /**
     * get data denda berdasarkan oid
     * @param oid
     * @return
     * @throws DBException 
     */
    public static Reklamedenda fetchExc(long oid) throws DBException {
        try {
            Reklamedenda entReklamedenda = new Reklamedenda();
            PstReklamedenda pstReklamedenda = new PstReklamedenda(oid);
            entReklamedenda.setOID(oid);
            entReklamedenda.setSkpd_main_id(pstReklamedenda.getLong(FLD_SKPD_MAIN_ID));
            entReklamedenda.setJumlah_denda(pstReklamedenda.getdouble(FLD_JUMLAH_DENDA));
            entReklamedenda.setKode_skpd(pstReklamedenda.getLong(FLD_KODE_SKPD));
            return entReklamedenda;
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstReklamedenda(0), DBException.UNKNOWN);
        }
    }

    public long fetchExc(Entity entity) throws Exception {
        Reklamedenda entReklamedenda = fetchExc(entity.getOID());
        entity = (Entity) entReklamedenda;
        return entReklamedenda.getOID();
    }

    /**
     * update data reklame
     * @param entReklamedenda
     * @return
     * @throws DBException 
     */
    public static synchronized long updateExc(Reklamedenda entReklamedenda) throws DBException {
        try {
            if (entReklamedenda.getOID() != 0) {
                PstReklamedenda pstReklamedenda = new PstReklamedenda(entReklamedenda.getOID());
                pstReklamedenda.setLong(FLD_SKPD_MAIN_ID, entReklamedenda.getSkpd_main_id());
                pstReklamedenda.setDouble(FLD_JUMLAH_DENDA, entReklamedenda.getJumlah_denda());
                pstReklamedenda.setLong(FLD_KODE_SKPD, entReklamedenda.getKode_skpd());
                pstReklamedenda.update();
                return entReklamedenda.getOID();
            }
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstReklamedenda(0), DBException.UNKNOWN);
        }
        return 0;
    }

    public long updateExc(Entity entity) throws Exception {
        return updateExc((Reklamedenda) entity);
    }

    public static synchronized long deleteExc(long oid) throws DBException {
        try {
            PstReklamedenda pstReklamedenda = new PstReklamedenda(oid);
            pstReklamedenda.delete();
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstReklamedenda(0), DBException.UNKNOWN);
        }
        return oid;
    }

    public long deleteExc(Entity entity) throws Exception {
        if (entity == null) {
            throw new DBException(this, DBException.RECORD_NOT_FOUND);
        }
        return deleteExc(entity.getOID());
    }

    /**
     * Insert data tagihan
     * @param entReklamedenda
     * @return
     * @throws DBException 
     */
    public static synchronized long insertExc(Reklamedenda entReklamedenda) throws DBException {
        try {
            PstReklamedenda pstReklamedenda = new PstReklamedenda(0);
            pstReklamedenda.setLong(FLD_SKPD_MAIN_ID, entReklamedenda.getSkpd_main_id());
            pstReklamedenda.setInt(FLD_BESAR_DENDA, entReklamedenda.getBesar_denda());
            pstReklamedenda.setDouble(FLD_JUMLAH_DENDA, entReklamedenda.getJumlah_denda());
            pstReklamedenda.setLong(FLD_KODE_SKPD, entReklamedenda.getKode_skpd());
            pstReklamedenda.insert();
            entReklamedenda.setOID(pstReklamedenda.getlong(FLD_DENDA_ID));
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstReklamedenda(0), DBException.UNKNOWN);
        }
        return entReklamedenda.getOID();
    }

    public long insertExc(Entity entity) throws Exception {
        return insertExc((Reklamedenda) entity);
    }

    public static void resultToObject(ResultSet rs, Reklamedenda entReklamedenda) {
        try {
            entReklamedenda.setOID(rs.getLong(PstReklamedenda.fieldNames[PstReklamedenda.FLD_DENDA_ID]));
            entReklamedenda.setSkpd_main_id(rs.getLong(PstReklamedenda.fieldNames[PstReklamedenda.FLD_SKPD_MAIN_ID]));
            entReklamedenda.setBesar_denda(rs.getInt(PstReklamedenda.fieldNames[PstReklamedenda.FLD_BESAR_DENDA]));
            entReklamedenda.setJumlah_denda(rs.getDouble(PstReklamedenda.fieldNames[PstReklamedenda.FLD_JUMLAH_DENDA]));
            entReklamedenda.setKode_skpd(rs.getLong(PstReklamedenda.fieldNames[PstReklamedenda.FLD_KODE_SKPD]));
        } catch (Exception e) {
        }
    }

    public static Vector listAll() {
        return list(0, 500, "", "");
    }

    /**
     * Get List Denda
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
            String sql = "SELECT * FROM " + TBL_REKLAMEDENDA;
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
                Reklamedenda entReklamedenda = new Reklamedenda();
                resultToObject(rs, entReklamedenda);
                lists.add(entReklamedenda);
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
    
    public static double listBySkpdMain(String skpdMainId) {
        Vector lists = new Vector();
        DBResultSet dbrs = null;
        double denda = 0.0;
        try {
            String sql = "SELECT SUM(`"+fieldNames[FLD_JUMLAH_DENDA]+"`) FROM `"+TBL_REKLAMEDENDA+"`\n" +
                        "INNER JOIN\n" +
                        "`"+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"`\n" +
                        "ON `"+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_SKPD_MAIN_ID]+"` = "
                            + "`"+TBL_REKLAMEDENDA+"`.`"+fieldNames[FLD_SKPD_MAIN_ID]+"`\n" +
                        "WHERE `"+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_KODE_SKPD]+"` = "+skpdMainId;
            dbrs = DBHandler.execQueryResult(sql);
            ResultSet rs = dbrs.getResultSet();
            while (rs.next()) {
                denda = rs.getDouble(1);
            }
            rs.close();
            return denda;
        } catch (Exception e) {
            System.out.println(e);
        } finally {
            DBResultSet.close(dbrs);
        }
        return denda;
    }
    
    /**
     * update data kode skpd pada denda reklame
     * @param dataTarget
     * @param NoSkpd
     * @return
     * @throws DBException 
     */
    public static synchronized long updateSkpd(long dataTarget,long NoSkpd) throws DBException {
        DBResultSet dbrs = null;
        try {
            if (NoSkpd != 0) {
                String SqlUpdate = "";
                try {
                 Connection connection = null;
                Statement statement = null;

                connection = getConnection();
                statement = getStatement(connection);
                SqlUpdate = "update\n" +
                            "`"+TBL_REKLAMEDENDA+"`\n" +
                            "set `"+fieldNames[FLD_KODE_SKPD]+"` = "+NoSkpd+"\n" +
                            "where\n" +
                            "`"+fieldNames[FLD_DENDA_ID]+"` = "+dataTarget+"";
                    DBHandler.execUpdate(SqlUpdate);

                } catch (Exception e) {

                }
            }
        } catch (Exception e) {
            System.out.println("Exc in getListAP >>> " + e.toString());
        } finally {
            DBResultSet.close(dbrs);
        }
        return 0;
    }

    public static boolean checkOID(long entReklamedendaId) {
        DBResultSet dbrs = null;
        boolean result = false;
        try {
            String sql = "SELECT * FROM " + TBL_REKLAMEDENDA + " WHERE "
                    + PstReklamedenda.fieldNames[PstReklamedenda.FLD_DENDA_ID] + " = " + entReklamedendaId;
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
            String sql = "SELECT COUNT(" + PstReklamedenda.fieldNames[PstReklamedenda.FLD_DENDA_ID] + ") FROM " + TBL_REKLAMEDENDA;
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
                    Reklamedenda entReklamedenda = (Reklamedenda) list.get(ls);
                    if (oid == entReklamedenda.getOID()) {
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
    
    //delete by SKPD_MAIN_ID on reklame_denda
    public long deldendabymain(long idrekmain) {
        DBResultSet dbrs = null;
        long result = 0;
        try {
            String sql = "DELETE FROM "+PstReklamedenda.TBL_REKLAMEDENDA+" "
                    + "WHERE `"+PstReklamedenda.fieldNames[PstReklamedenda.FLD_SKPD_MAIN_ID]+"` ="+idrekmain;
            DBHandler.execUpdate(sql);
            result = idrekmain;
        } catch (Exception e) {
            System.out.println("err : " + e.toString());
        } finally {
            DBResultSet.close(dbrs);
            return result;
        }
    }
}
