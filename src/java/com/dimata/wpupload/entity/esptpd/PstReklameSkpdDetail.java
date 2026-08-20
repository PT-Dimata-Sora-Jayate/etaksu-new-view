package com.dimata.wpupload.entity.esptpd;


import com.dimata.iklan.entity.jenis_rek.PstRekJenis;
import java.sql.*;
import com.dimata.util.lang.I_Language;
import com.dimata.qdep.db.*;
import com.dimata.qdep.entity.*;
import com.dimata.util.Command;
import java.util.HashMap;
import java.util.Vector;

public class PstReklameSkpdDetail extends DBHandler implements I_DBInterface, I_DBType, I_PersintentExc, I_Language {

    public static final String TBL_REKLAME_SKPD_DETAIL = "reklame_skpd_detail";
    public static final int FLD_SKPD_DETAIL_ID = 0;
    public static final int FLD_SKPD_MAIN_ID = 1;
    public static final int FLD_REK_JENIS_ID = 2;
    public static final int FLD_PANJANG = 3;
    public static final int FLD_LEBAR = 4;
    public static final int FLD_SISI = 5;
    public static final int FLD_JUMLAH = 6;
    public static final int FLD_TARIF = 7;
    public static final int FLD_NILAI_PAJAK = 8;
    public static final int FLD_TOTAL = 9;
    public static final int FLD_REG_DATE = 10;
    public static final int FLD_EDIT_DATE = 11;
    
    public static final int FLD_LOKASI_PEMASANGAN = 12;
    public static final int FLD_ID_KEC = 13;
    public static final int FLD_ID_KEL = 14;

    public static String[] fieldNames = {
        "SKPD_DETAIL_ID",
        "SKPD_MAIN_ID",
        "REK_JENIS_ID",
        "PANJANG",
        "LEBAR",
        "SISI",
        "JUMLAH",
        "TARIF",
        "NILAI_PAJAK",
        "TOTAL",
        "REG_DATE",
        "EDIT_DATE",
        
        
        "LOKASI_PEMASANGAN",
        "ID_KEC",
        "ID_KEL"
    };

    public static int[] fieldTypes = {
        TYPE_LONG + TYPE_PK + TYPE_ID,
        TYPE_LONG,
        TYPE_LONG,
        TYPE_FLOAT,
        TYPE_FLOAT,
        TYPE_INT,
        TYPE_INT,
        TYPE_FLOAT,
        TYPE_FLOAT,
        TYPE_FLOAT,
        TYPE_DATE,
        TYPE_DATE,
        
        TYPE_STRING,
        TYPE_LONG,
        TYPE_LONG
    };

    public PstReklameSkpdDetail() {
    }

    public PstReklameSkpdDetail(int i) throws DBException {
        super(new PstReklameSkpdDetail());
    }

    public PstReklameSkpdDetail(String sOid) throws DBException {
        super(new PstReklameSkpdDetail(0));
        if (!locate(sOid)) {
            throw new DBException(this, DBException.RECORD_NOT_FOUND);
        } else {
            return;
        }
    }

    public PstReklameSkpdDetail(long lOid) throws DBException {
        super(new PstReklameSkpdDetail(0));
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
        return TBL_REKLAME_SKPD_DETAIL;
    }

    public String[] getFieldNames() {
        return fieldNames;
    }

    public int[] getFieldTypes() {
        return fieldTypes;
    }

    public String getPersistentName() {
        return new PstReklameSkpdDetail().getClass().getName();
    }

    public static ReklameSkpdDetail fetchExc(long oid) throws DBException {
        try {
            ReklameSkpdDetail entReklameSkpdDetail = new ReklameSkpdDetail();
            PstReklameSkpdDetail pstReklameSkpdDetail = new PstReklameSkpdDetail(oid);
            entReklameSkpdDetail.setOID(oid);
            entReklameSkpdDetail.setSkpd_main_id(pstReklameSkpdDetail.getlong(FLD_SKPD_MAIN_ID));
            entReklameSkpdDetail.setRek_jenis_id(pstReklameSkpdDetail.getlong(FLD_REK_JENIS_ID));
            entReklameSkpdDetail.setPanjang(pstReklameSkpdDetail.getdouble(FLD_PANJANG));
            entReklameSkpdDetail.setLebar(pstReklameSkpdDetail.getdouble(FLD_LEBAR));
            entReklameSkpdDetail.setSisi(pstReklameSkpdDetail.getInt(FLD_SISI));
            entReklameSkpdDetail.setJumlah(pstReklameSkpdDetail.getInt(FLD_JUMLAH));
            entReklameSkpdDetail.setTarif(pstReklameSkpdDetail.getdouble(FLD_TARIF));
            entReklameSkpdDetail.setNilai_pajak(pstReklameSkpdDetail.getdouble(FLD_NILAI_PAJAK));
            entReklameSkpdDetail.setTotal(pstReklameSkpdDetail.getdouble(FLD_TOTAL));
            entReklameSkpdDetail.setReg_date(pstReklameSkpdDetail.getDate(FLD_REG_DATE));
            entReklameSkpdDetail.setEdit_date(pstReklameSkpdDetail.getDate(FLD_EDIT_DATE));
            
            entReklameSkpdDetail.setLokasiPemasangan(pstReklameSkpdDetail.getString(FLD_LOKASI_PEMASANGAN));
            entReklameSkpdDetail.setIdKec(pstReklameSkpdDetail.getlong(FLD_ID_KEC));
            entReklameSkpdDetail.setIdKel(pstReklameSkpdDetail.getlong(FLD_ID_KEL));
            return entReklameSkpdDetail;
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstReklameSkpdDetail(0), DBException.UNKNOWN);
        }
    }

    public long fetchExc(Entity entity) throws Exception {
        ReklameSkpdDetail entReklameSkpdDetail = fetchExc(entity.getOID());
        entity = (Entity) entReklameSkpdDetail;
        return entReklameSkpdDetail.getOID();
    }

    public static synchronized long updateExc(ReklameSkpdDetail entReklameSkpdDetail) throws DBException {
        try {
            if (entReklameSkpdDetail.getOID() != 0) {
                PstReklameSkpdDetail pstReklameSkpdDetail = new PstReklameSkpdDetail(entReklameSkpdDetail.getOID());
                pstReklameSkpdDetail.setLong(FLD_SKPD_MAIN_ID, entReklameSkpdDetail.getSkpd_main_id());
                pstReklameSkpdDetail.setLong(FLD_REK_JENIS_ID, entReklameSkpdDetail.getRek_jenis_id());
                pstReklameSkpdDetail.setDouble(FLD_PANJANG, entReklameSkpdDetail.getPanjang());
                pstReklameSkpdDetail.setDouble(FLD_LEBAR, entReklameSkpdDetail.getLebar());
                pstReklameSkpdDetail.setInt(FLD_SISI, entReklameSkpdDetail.getSisi());
                pstReklameSkpdDetail.setInt(FLD_JUMLAH, entReklameSkpdDetail.getJumlah());
                pstReklameSkpdDetail.setDouble(FLD_TARIF, entReklameSkpdDetail.getTarif());
                pstReklameSkpdDetail.setDouble(FLD_NILAI_PAJAK, entReklameSkpdDetail.getNilai_pajak());
                pstReklameSkpdDetail.setDouble(FLD_TOTAL, entReklameSkpdDetail.getTotal());
                pstReklameSkpdDetail.setDate(FLD_REG_DATE, entReklameSkpdDetail.getReg_date());
                pstReklameSkpdDetail.setDate(FLD_EDIT_DATE, entReklameSkpdDetail.getEdit_date());
                pstReklameSkpdDetail.setString(FLD_LOKASI_PEMASANGAN, entReklameSkpdDetail.getLokasiPemasangan());
                pstReklameSkpdDetail.setLong(FLD_ID_KEC, entReklameSkpdDetail.getIdKec());
                pstReklameSkpdDetail.setLong(FLD_ID_KEL, entReklameSkpdDetail.getIdKel());
                pstReklameSkpdDetail.update();
                return entReklameSkpdDetail.getOID();
            }
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstReklameSkpdDetail(0), DBException.UNKNOWN);
        }
        return 0;
    }

    public long updateExc(Entity entity) throws Exception {
        return updateExc((ReklameSkpdDetail) entity);
    }

    public static synchronized long deleteExc(long oid) throws DBException {
        try {
            PstReklameSkpdDetail pstReklameSkpdDetail = new PstReklameSkpdDetail(oid);
            pstReklameSkpdDetail.delete();
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstReklameSkpdDetail(0), DBException.UNKNOWN);
        }
        return oid;
    }

    public long deleteExc(Entity entity) throws Exception {
        if (entity == null) {
            throw new DBException(this, DBException.RECORD_NOT_FOUND);
        }
        return deleteExc(entity.getOID());
    }

    public static synchronized long insertExc(ReklameSkpdDetail entReklameSkpdDetail) throws DBException {
        try {
            PstReklameSkpdDetail pstReklameSkpdDetail = new PstReklameSkpdDetail(0);
            pstReklameSkpdDetail.setLong(FLD_SKPD_MAIN_ID, entReklameSkpdDetail.getSkpd_main_id());
            pstReklameSkpdDetail.setLong(FLD_REK_JENIS_ID, entReklameSkpdDetail.getRek_jenis_id());
            pstReklameSkpdDetail.setDouble(FLD_PANJANG, entReklameSkpdDetail.getPanjang());
            pstReklameSkpdDetail.setDouble(FLD_LEBAR, entReklameSkpdDetail.getLebar());
            pstReklameSkpdDetail.setInt(FLD_SISI, entReklameSkpdDetail.getSisi());
            pstReklameSkpdDetail.setInt(FLD_JUMLAH, entReklameSkpdDetail.getJumlah());
            pstReklameSkpdDetail.setDouble(FLD_TARIF, entReklameSkpdDetail.getTarif());
            pstReklameSkpdDetail.setDouble(FLD_NILAI_PAJAK, entReklameSkpdDetail.getNilai_pajak());
            pstReklameSkpdDetail.setDouble(FLD_TOTAL, entReklameSkpdDetail.getTotal());
            pstReklameSkpdDetail.setDate(FLD_REG_DATE, entReklameSkpdDetail.getReg_date());
            pstReklameSkpdDetail.setDate(FLD_EDIT_DATE, entReklameSkpdDetail.getEdit_date());
            
            pstReklameSkpdDetail.setString(FLD_LOKASI_PEMASANGAN, entReklameSkpdDetail.getLokasiPemasangan());
            pstReklameSkpdDetail.setLong(FLD_ID_KEC, entReklameSkpdDetail.getIdKec());
            pstReklameSkpdDetail.setLong(FLD_ID_KEL, entReklameSkpdDetail.getIdKel());
            pstReklameSkpdDetail.insert();
            entReklameSkpdDetail.setOID(pstReklameSkpdDetail.getlong(FLD_SKPD_DETAIL_ID));
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstReklameSkpdDetail(0), DBException.UNKNOWN);
        }
        return entReklameSkpdDetail.getOID();
    }
    //===================================membuat baru saat perpanjang=======================================
        public static synchronized long insertNewDetail(ReklameSkpdDetail oldReklameSkpdDetail,ReklameSkpdDetail upReklameSkpdDetail) throws DBException {
        try {
            PstReklameSkpdDetail pstReklameSkpdDetail = new PstReklameSkpdDetail(0);
            pstReklameSkpdDetail.setLong(FLD_SKPD_MAIN_ID, upReklameSkpdDetail.getSkpd_main_id());
            pstReklameSkpdDetail.setLong(FLD_REK_JENIS_ID, oldReklameSkpdDetail.getRek_jenis_id());
            pstReklameSkpdDetail.setDouble(FLD_PANJANG, oldReklameSkpdDetail.getPanjang());
            pstReklameSkpdDetail.setDouble(FLD_LEBAR, oldReklameSkpdDetail.getLebar());
            pstReklameSkpdDetail.setInt(FLD_SISI, oldReklameSkpdDetail.getSisi());
            pstReklameSkpdDetail.setInt(FLD_JUMLAH, oldReklameSkpdDetail.getJumlah());
            pstReklameSkpdDetail.setDouble(FLD_TARIF, upReklameSkpdDetail.getTarif());
            pstReklameSkpdDetail.setDouble(FLD_NILAI_PAJAK, upReklameSkpdDetail.getNilai_pajak());
            pstReklameSkpdDetail.setDouble(FLD_TOTAL, upReklameSkpdDetail.getTotal());
            pstReklameSkpdDetail.setDate(FLD_REG_DATE, upReklameSkpdDetail.getReg_date());
            pstReklameSkpdDetail.setDate(FLD_EDIT_DATE, upReklameSkpdDetail.getEdit_date());
            
            pstReklameSkpdDetail.setString(FLD_LOKASI_PEMASANGAN, oldReklameSkpdDetail.getLokasiPemasangan());
            pstReklameSkpdDetail.setLong(FLD_ID_KEC, oldReklameSkpdDetail.getIdKec());
            pstReklameSkpdDetail.setLong(FLD_ID_KEL, oldReklameSkpdDetail.getIdKel());
            pstReklameSkpdDetail.insert();
            oldReklameSkpdDetail.setOID(pstReklameSkpdDetail.getlong(FLD_SKPD_DETAIL_ID));
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstReklameSkpdDetail(0), DBException.UNKNOWN);
        }
        return oldReklameSkpdDetail.getOID();
    }

    public long insertExc(Entity entity) throws Exception {
        return insertExc((ReklameSkpdDetail) entity);
    }

    public static void resultToObject(ResultSet rs, ReklameSkpdDetail entReklameSkpdDetail) {
        try {
            entReklameSkpdDetail.setOID(rs.getLong(PstReklameSkpdDetail.fieldNames[PstReklameSkpdDetail.FLD_SKPD_DETAIL_ID]));
            entReklameSkpdDetail.setSkpd_main_id(rs.getLong(PstReklameSkpdDetail.fieldNames[PstReklameSkpdDetail.FLD_SKPD_MAIN_ID]));
            entReklameSkpdDetail.setRek_jenis_id(rs.getLong(PstReklameSkpdDetail.fieldNames[PstReklameSkpdDetail.FLD_REK_JENIS_ID]));
            entReklameSkpdDetail.setPanjang(rs.getDouble(PstReklameSkpdDetail.fieldNames[PstReklameSkpdDetail.FLD_PANJANG]));
            entReklameSkpdDetail.setLebar(rs.getDouble(PstReklameSkpdDetail.fieldNames[PstReklameSkpdDetail.FLD_LEBAR]));
            entReklameSkpdDetail.setSisi(rs.getInt(PstReklameSkpdDetail.fieldNames[PstReklameSkpdDetail.FLD_SISI]));
            entReklameSkpdDetail.setJumlah(rs.getInt(PstReklameSkpdDetail.fieldNames[PstReklameSkpdDetail.FLD_JUMLAH]));
            entReklameSkpdDetail.setTarif(rs.getDouble(PstReklameSkpdDetail.fieldNames[PstReklameSkpdDetail.FLD_TARIF]));
            entReklameSkpdDetail.setNilai_pajak(rs.getDouble(PstReklameSkpdDetail.fieldNames[PstReklameSkpdDetail.FLD_NILAI_PAJAK]));
            entReklameSkpdDetail.setTotal(rs.getDouble(PstReklameSkpdDetail.fieldNames[PstReklameSkpdDetail.FLD_TOTAL]));
            entReklameSkpdDetail.setReg_date(rs.getDate(PstReklameSkpdDetail.fieldNames[PstReklameSkpdDetail.FLD_REG_DATE]));
            entReklameSkpdDetail.setEdit_date(rs.getDate(PstReklameSkpdDetail.fieldNames[PstReklameSkpdDetail.FLD_EDIT_DATE]));
            
            entReklameSkpdDetail.setLokasiPemasangan(rs.getString(PstReklameSkpdDetail.fieldNames[PstReklameSkpdDetail.FLD_LOKASI_PEMASANGAN]));
            entReklameSkpdDetail.setIdKec(rs.getLong(PstReklameSkpdDetail.fieldNames[PstReklameSkpdDetail.FLD_ID_KEC]));
            entReklameSkpdDetail.setIdKel(rs.getLong(PstReklameSkpdDetail.fieldNames[PstReklameSkpdDetail.FLD_ID_KEL]));
        } catch (Exception e) {
        }
    }
    
    //delete by SKPD_MAIN_ID on reklame_skpd_detail
    public long DelAct(long entReklameSkpdDetailId) {
        DBResultSet dbrs = null;
        long result = 0;
        try {
            String sql = "DELETE FROM "+PstReklameSkpdDetail.TBL_REKLAME_SKPD_DETAIL+" "
                    + "WHERE `"+PstReklameSkpdDetail.fieldNames[PstReklameSkpdDetail.FLD_SKPD_MAIN_ID]+"` ="+entReklameSkpdDetailId;
            DBHandler.execUpdate(sql);
            result = entReklameSkpdDetailId;
        } catch (Exception e) {
            System.out.println("err : " + e.toString());
        } finally {
            DBResultSet.close(dbrs);
            return result;
        }
    }

    public static Vector listAll() {
        return list(0, 500, "", "");
    }

    /**
     * get data detail reklame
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
            String sql = "SELECT * FROM " + TBL_REKLAME_SKPD_DETAIL;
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
                ReklameSkpdDetail entReklameSkpdDetail = new ReklameSkpdDetail();
                resultToObject(rs, entReklameSkpdDetail);
                lists.add(entReklameSkpdDetail);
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
    
    /**
     * get rekalme detail
     * join jenis reklame.kecamaan,kelurahan
     * @param limitStart
     * @param recordToGet
     * @param whereClause
     * @param order
     * @return 
     */
    public static Vector listJoinReklameJenis(int limitStart, int recordToGet, String whereClause, String order) {
        Vector lists = new Vector();
        DBResultSet dbrs = null;
        try {
            String sql = "SELECT\n" +
                        "`"+TBL_REKLAME_SKPD_DETAIL+"`.`"+fieldNames[FLD_PANJANG]+"`,\n" +
                        "`"+TBL_REKLAME_SKPD_DETAIL+"`.`"+fieldNames[FLD_LEBAR]+"`,\n" +
                        "`"+TBL_REKLAME_SKPD_DETAIL+"`.`"+fieldNames[FLD_SISI]+"`,\n" +
                        "`"+TBL_REKLAME_SKPD_DETAIL+"`.`"+fieldNames[FLD_JUMLAH]+"`,\n" +
                        "`"+TBL_REKLAME_SKPD_DETAIL+"`.`"+fieldNames[FLD_NILAI_PAJAK]+"`,\n" +
                        "`"+TBL_REKLAME_SKPD_DETAIL+"`.`"+fieldNames[FLD_TOTAL]+"`,\n" +
                        "`"+TBL_REKLAME_SKPD_DETAIL+"`.`"+fieldNames[FLD_REK_JENIS_ID]+"`,\n" +
                        "`"+PstRekJenis.TBL_REK_JENIS+"`.`"+PstRekJenis.fieldNames[PstRekJenis.FLD_NAMA_REK_JENIS]+"`,\n" +
                        "`"+TBL_REKLAME_SKPD_DETAIL+"`.`"+fieldNames[FLD_LOKASI_PEMASANGAN]+"`,\n" +
                        "kec.`NAMA_KECAM`,\n" +
                    
                        "kel.`NAMA_KELURAHAN`,\n"+
                        "reklame_skpd_detail.`SKPD_DETAIL_ID`,"+
                        "`"+TBL_REKLAME_SKPD_DETAIL+"`.`"+fieldNames[FLD_ID_KEC]+"`,\n" +
                        "`"+TBL_REKLAME_SKPD_DETAIL+"`.`"+fieldNames[FLD_ID_KEL]+"`,\n" +
                        "`"+TBL_REKLAME_SKPD_DETAIL+"`.`"+fieldNames[FLD_LOKASI_PEMASANGAN]+"`\n" +
                        "FROM \n" +
                        "`"+TBL_REKLAME_SKPD_DETAIL+"`\n" +
                        "INNER JOIN\n" +
                        "`"+PstRekJenis.TBL_REK_JENIS+"`\n" +
                        "ON \n" +
                        "`"+TBL_REKLAME_SKPD_DETAIL+"`.`"+fieldNames[FLD_REK_JENIS_ID]+"` = "+
                        "`"+PstRekJenis.TBL_REK_JENIS+"`.`"+PstRekJenis.fieldNames[PstRekJenis.FLD_REK_JENIS_ID]+"`";
            sql +=      "INNER JOIN `hr_kecamatan` kec\n" +
                        " ON kec.`ID_KECAM` = reklame_skpd_detail.`ID_KEC`\n" +
                        "INNER JOIN `hr_kelurahan` kel\n" +
                        " ON kel.`ID_KELURAHAN` = reklame_skpd_detail.`ID_KEL`";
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
                HashMap<String,String> dataDetail = new HashMap<String,String>();
                dataDetail.put(""+fieldNames[FLD_PANJANG], rs.getString(fieldNames[FLD_PANJANG]));
                dataDetail.put(""+fieldNames[FLD_LEBAR], rs.getString(fieldNames[FLD_LEBAR]));
                dataDetail.put(""+fieldNames[FLD_SISI], rs.getString(fieldNames[FLD_SISI]));
                dataDetail.put(""+fieldNames[FLD_JUMLAH], rs.getString(fieldNames[FLD_JUMLAH]));
                dataDetail.put(""+fieldNames[FLD_NILAI_PAJAK], rs.getString(fieldNames[FLD_NILAI_PAJAK]));
                dataDetail.put(""+fieldNames[FLD_TOTAL],rs.getString(fieldNames[FLD_TOTAL]));
                dataDetail.put(""+fieldNames[FLD_REK_JENIS_ID],rs.getString(fieldNames[FLD_REK_JENIS_ID]));
                dataDetail.put(""+PstRekJenis.fieldNames[PstRekJenis.FLD_NAMA_REK_JENIS], rs.getString(PstRekJenis.fieldNames[PstRekJenis.FLD_NAMA_REK_JENIS]));
                dataDetail.put("LOKASI_REK",rs.getString(9));
                dataDetail.put("KEC",rs.getString(10));
                
                dataDetail.put("KEL",rs.getString(11));
                dataDetail.put("MAINID",rs.getString(12));
                dataDetail.put("ID_KEC",rs.getString(13));
                dataDetail.put("ID_KEL",rs.getString(14));
                lists.add(dataDetail);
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

    public static boolean checkOID(long entReklameSkpdDetailId) {
        DBResultSet dbrs = null;
        boolean result = false;
        try {
            String sql = "SELECT * FROM " + TBL_REKLAME_SKPD_DETAIL + " WHERE "
                    + PstReklameSkpdDetail.fieldNames[PstReklameSkpdDetail.FLD_SKPD_DETAIL_ID] + " = " + entReklameSkpdDetailId;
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
            String sql = "SELECT COUNT(" + PstReklameSkpdDetail.fieldNames[PstReklameSkpdDetail.FLD_SKPD_DETAIL_ID] + ") FROM " + TBL_REKLAME_SKPD_DETAIL;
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
                    ReklameSkpdDetail entReklameSkpdDetail = (ReklameSkpdDetail) list.get(ls);
                    if (oid == entReklameSkpdDetail.getOID()) {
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
    
    //delete by SKPD MAIN ID
    public static long delBySkpdMainId(long idSkpdMainId) {
        long result = 0;
        DBResultSet dbrs = null;
        try {
            String sql =    "DELETE\n" +
                            "FROM\n" +
                            "  `"+TBL_REKLAME_SKPD_DETAIL+"`"+
                            "WHERE `"+fieldNames[FLD_SKPD_MAIN_ID]+"` = "+idSkpdMainId+"";
            DBHandler.execUpdate(sql);
            return result;
        } catch (Exception e) {
            System.out.println(e);
        } finally {
            DBResultSet.close(dbrs);
        }
        return result;
    }
    
}
