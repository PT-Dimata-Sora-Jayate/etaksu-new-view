package com.dimata.esptpd.entity.esptpd;

import java.sql.*;
import com.dimata.util.lang.I_Language;
import com.dimata.qdep.db.*;
import com.dimata.qdep.entity.*;
import com.dimata.util.Command;
import java.util.Vector;

public class PstEsptpd extends DBHandler implements I_DBInterface, I_DBType, I_PersintentExc, I_Language {

    public static final String TBL_ESPTPD = "tb_sptpd";
    public static final int FLD_NOMOR = 0;
    public static final int FLD_NPWPD = 1;
    public static final int FLD_BULAN = 2;
    public static final int FLD_TAHUN = 3;
    public static final int FLD_NOKOHIR = 4;
    public static final int FLD_KDKOHIR = 5;
    public static final int FLD_KAMAR = 6;
    public static final int FLD_MAKMIN = 7;
    public static final int FLD_TEL = 8;
    public static final int FLD_LOUNDRY = 9;
    public static final int FLD_HIBURAN = 10;
    public static final int FLD_LAIN = 11;
    public static final int FLD_SERVICE = 12;
    public static final int FLD_DPP = 13;
    public static final int FLD_PAJAK = 14;
    public static final int FLD_TOTAL = 15;
    public static final int FLD_JATUH_TEMPO = 16;
    public static final int FLD_TGL_KIRIM = 17;
    public static final int FLD_TGL_TERIMA = 18;

    public static String[] fieldNames = {
        "nomor",
        "npwpd",
        "bulan",
        "tahun",
        "nokohir",
        "kdkohir",
        "kamar",
        "makmin",
        "tel",
        "loundry",
        "hiburan",
        "lain",
        "service",
        "dpp",
        "pajak",
        "total",
        "jatuh_tempo",
        "tgl_kirim",
        "tgl_terima"
    };

    public static int[] fieldTypes = {
        TYPE_LONG + TYPE_PK + TYPE_ID,
        TYPE_STRING,
        TYPE_STRING,
        TYPE_STRING,
        TYPE_STRING,
        TYPE_STRING,
        TYPE_FLOAT,
        TYPE_FLOAT,
        TYPE_FLOAT,
        TYPE_FLOAT,
        TYPE_FLOAT,
        TYPE_FLOAT,
        TYPE_FLOAT,
        TYPE_FLOAT,
        TYPE_FLOAT,
        TYPE_FLOAT,
        TYPE_DATE,
        TYPE_DATE,
        TYPE_DATE
    };

    public PstEsptpd() {
    }

    public PstEsptpd(int i) throws DBException {
        super(new PstEsptpd());
    }

    public PstEsptpd(String sOid) throws DBException {
        super(new PstEsptpd(0));
        if (!locate(sOid)) {
            throw new DBException(this, DBException.RECORD_NOT_FOUND);
        } else {
            return;
        }
    }

    public PstEsptpd(long lOid) throws DBException {
        super(new PstEsptpd(0));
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
        return TBL_ESPTPD;
    }

    public String[] getFieldNames() {
        return fieldNames;
    }

    public int[] getFieldTypes() {
        return fieldTypes;
    }

    public String getPersistentName() {
        return new PstEsptpd().getClass().getName();
    }

    public static Esptpd fetchExc(long oid) throws DBException {
        try {
            Esptpd entEsptpd = new Esptpd();
            PstEsptpd pstEsptpd = new PstEsptpd(oid);
            entEsptpd.setOID(oid);
            entEsptpd.setNpwpd(pstEsptpd.getString(FLD_NPWPD));
            entEsptpd.setBulan(pstEsptpd.getString(FLD_BULAN));
            entEsptpd.setTahun(pstEsptpd.getString(FLD_TAHUN));
            entEsptpd.setNokohir(pstEsptpd.getString(FLD_NOKOHIR));
            entEsptpd.setKdkohir(pstEsptpd.getString(FLD_KDKOHIR));
            entEsptpd.setKamar(pstEsptpd.getdouble(FLD_KAMAR));
            entEsptpd.setMakmin(pstEsptpd.getdouble(FLD_MAKMIN));
            entEsptpd.setTel(pstEsptpd.getdouble(FLD_TEL));
            entEsptpd.setLoundry(pstEsptpd.getdouble(FLD_LOUNDRY));
            entEsptpd.setHiburan(pstEsptpd.getdouble(FLD_HIBURAN));
            entEsptpd.setLain(pstEsptpd.getdouble(FLD_LAIN));
            entEsptpd.setService(pstEsptpd.getdouble(FLD_SERVICE));
            entEsptpd.setDpp(pstEsptpd.getdouble(FLD_DPP));
            entEsptpd.setPajak(pstEsptpd.getdouble(FLD_PAJAK));
            entEsptpd.setTotal(pstEsptpd.getdouble(FLD_TOTAL));
            entEsptpd.setJatuh_tempo(pstEsptpd.getDate(FLD_JATUH_TEMPO));
            entEsptpd.setTgl_kirim(pstEsptpd.getDate(FLD_TGL_KIRIM));
            entEsptpd.setTgl_terima(pstEsptpd.getDate(FLD_TGL_TERIMA));
            return entEsptpd;
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstEsptpd(0), DBException.UNKNOWN);
        }
    }

    public long fetchExc(Entity entity) throws Exception {
        Esptpd entEsptpd = fetchExc(entity.getOID());
        entity = (Entity) entEsptpd;
        return entEsptpd.getOID();
    }

    public static synchronized long updateExc(Esptpd entEsptpd) throws DBException {
        try {
            if (entEsptpd.getOID() != 0) {
                PstEsptpd pstEsptpd = new PstEsptpd(entEsptpd.getOID());
                pstEsptpd.setString(FLD_NPWPD, entEsptpd.getNpwpd());
                pstEsptpd.setString(FLD_BULAN, entEsptpd.getBulan());
                pstEsptpd.setString(FLD_TAHUN, entEsptpd.getTahun());
                pstEsptpd.setString(FLD_NOKOHIR, entEsptpd.getNokohir());
                pstEsptpd.setString(FLD_KDKOHIR, entEsptpd.getKdkohir());
                pstEsptpd.setDouble(FLD_KAMAR, entEsptpd.getKamar());
                pstEsptpd.setDouble(FLD_MAKMIN, entEsptpd.getMakmin());
                pstEsptpd.setDouble(FLD_TEL, entEsptpd.getTel());
                pstEsptpd.setDouble(FLD_LOUNDRY, entEsptpd.getLoundry());
                pstEsptpd.setDouble(FLD_HIBURAN, entEsptpd.getHiburan());
                pstEsptpd.setDouble(FLD_LAIN, entEsptpd.getLain());
                pstEsptpd.setDouble(FLD_SERVICE, entEsptpd.getService());
                pstEsptpd.setDouble(FLD_DPP, entEsptpd.getDpp());
                pstEsptpd.setDouble(FLD_PAJAK, entEsptpd.getPajak());
                pstEsptpd.setDouble(FLD_TOTAL, entEsptpd.getTotal());
                pstEsptpd.setDate(FLD_JATUH_TEMPO, entEsptpd.getJatuh_tempo());
                pstEsptpd.setDate(FLD_TGL_KIRIM, entEsptpd.getTgl_kirim());
                pstEsptpd.setDate(FLD_TGL_TERIMA, entEsptpd.getTgl_terima());
                pstEsptpd.update();
                return entEsptpd.getOID();
            }
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstEsptpd(0), DBException.UNKNOWN);
        }
        return 0;
    }

    public long updateExc(Entity entity) throws Exception {
        return updateExc((Esptpd) entity);
    }

    public static synchronized long deleteExc(long oid) throws DBException {
        try {
            PstEsptpd pstEsptpd = new PstEsptpd(oid);
            pstEsptpd.delete();
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstEsptpd(0), DBException.UNKNOWN);
        }
        return oid;
    }

    public long deleteExc(Entity entity) throws Exception {
        if (entity == null) {
            throw new DBException(this, DBException.RECORD_NOT_FOUND);
        }
        return deleteExc(entity.getOID());
    }

    public static synchronized long insertExc(Esptpd entEsptpd) throws DBException {
        try {
            PstEsptpd pstEsptpd = new PstEsptpd(0);
            pstEsptpd.setString(FLD_NPWPD, entEsptpd.getNpwpd());
            pstEsptpd.setString(FLD_BULAN, entEsptpd.getBulan());
            pstEsptpd.setString(FLD_TAHUN, entEsptpd.getTahun());
            pstEsptpd.setString(FLD_NOKOHIR, entEsptpd.getNokohir());
            pstEsptpd.setString(FLD_KDKOHIR, entEsptpd.getKdkohir());
            pstEsptpd.setDouble(FLD_KAMAR, entEsptpd.getKamar());
            pstEsptpd.setDouble(FLD_MAKMIN, entEsptpd.getMakmin());
            pstEsptpd.setDouble(FLD_TEL, entEsptpd.getTel());
            pstEsptpd.setDouble(FLD_LOUNDRY, entEsptpd.getLoundry());
            pstEsptpd.setDouble(FLD_HIBURAN, entEsptpd.getHiburan());
            pstEsptpd.setDouble(FLD_LAIN, entEsptpd.getLain());
            pstEsptpd.setDouble(FLD_SERVICE, entEsptpd.getService());
            pstEsptpd.setDouble(FLD_DPP, entEsptpd.getDpp());
            pstEsptpd.setDouble(FLD_PAJAK, entEsptpd.getPajak());
            pstEsptpd.setDouble(FLD_TOTAL, entEsptpd.getTotal());
            pstEsptpd.setDate(FLD_JATUH_TEMPO, entEsptpd.getJatuh_tempo());
            pstEsptpd.setDate(FLD_TGL_KIRIM, entEsptpd.getTgl_kirim());
            pstEsptpd.setDate(FLD_TGL_TERIMA, entEsptpd.getTgl_terima());
            pstEsptpd.insert();
            entEsptpd.setOID(pstEsptpd.getLong(FLD_NOMOR));
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstEsptpd(0), DBException.UNKNOWN);
        }
        return entEsptpd.getOID();
    }

    public long insertExc(Entity entity) throws Exception {
        return insertExc((Esptpd) entity);
    }

    public static void resultToObject(ResultSet rs, Esptpd entEsptpd) {
        try {
            entEsptpd.setOID(rs.getLong(PstEsptpd.fieldNames[PstEsptpd.FLD_NOMOR]));
            entEsptpd.setNpwpd(rs.getString(PstEsptpd.fieldNames[PstEsptpd.FLD_NPWPD]));
            entEsptpd.setBulan(rs.getString(PstEsptpd.fieldNames[PstEsptpd.FLD_BULAN]));
            entEsptpd.setTahun(rs.getString(PstEsptpd.fieldNames[PstEsptpd.FLD_TAHUN]));
            entEsptpd.setNokohir(rs.getString(PstEsptpd.fieldNames[PstEsptpd.FLD_NOKOHIR]));
            entEsptpd.setKdkohir(rs.getString(PstEsptpd.fieldNames[PstEsptpd.FLD_KDKOHIR]));
            entEsptpd.setKamar(rs.getDouble(PstEsptpd.fieldNames[PstEsptpd.FLD_KAMAR]));
            entEsptpd.setMakmin(rs.getDouble(PstEsptpd.fieldNames[PstEsptpd.FLD_MAKMIN]));
            entEsptpd.setTel(rs.getDouble(PstEsptpd.fieldNames[PstEsptpd.FLD_TEL]));
            entEsptpd.setLoundry(rs.getDouble(PstEsptpd.fieldNames[PstEsptpd.FLD_LOUNDRY]));
            entEsptpd.setHiburan(rs.getDouble(PstEsptpd.fieldNames[PstEsptpd.FLD_HIBURAN]));
            entEsptpd.setLain(rs.getDouble(PstEsptpd.fieldNames[PstEsptpd.FLD_LAIN]));
            entEsptpd.setService(rs.getDouble(PstEsptpd.fieldNames[PstEsptpd.FLD_SERVICE]));
            entEsptpd.setDpp(rs.getDouble(PstEsptpd.fieldNames[PstEsptpd.FLD_DPP]));
            entEsptpd.setPajak(rs.getDouble(PstEsptpd.fieldNames[PstEsptpd.FLD_PAJAK]));
            entEsptpd.setTotal(rs.getDouble(PstEsptpd.fieldNames[PstEsptpd.FLD_TOTAL]));
            entEsptpd.setJatuh_tempo(rs.getDate(PstEsptpd.fieldNames[PstEsptpd.FLD_JATUH_TEMPO]));
            entEsptpd.setTgl_kirim(rs.getDate(PstEsptpd.fieldNames[PstEsptpd.FLD_TGL_KIRIM]));
            entEsptpd.setTgl_terima(rs.getDate(PstEsptpd.fieldNames[PstEsptpd.FLD_TGL_TERIMA]));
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
            String sql = "SELECT * FROM " + TBL_ESPTPD;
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
                Esptpd entEsptpd = new Esptpd();
                resultToObject(rs, entEsptpd);
                lists.add(entEsptpd);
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
    
    public static boolean checkOID(long entEsptpdId) {
        DBResultSet dbrs = null;
        boolean result = false;
        try {
            String sql = "SELECT * FROM " + TBL_ESPTPD + " WHERE "
                    + PstEsptpd.fieldNames[PstEsptpd.FLD_NOMOR] + " = " + entEsptpdId;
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
            String sql = "SELECT COUNT(" + PstEsptpd.fieldNames[PstEsptpd.FLD_NOMOR] + ") FROM " + TBL_ESPTPD;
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
                    Esptpd entEsptpd = (Esptpd) list.get(ls);
                    if (oid == entEsptpd.getOID()) {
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
