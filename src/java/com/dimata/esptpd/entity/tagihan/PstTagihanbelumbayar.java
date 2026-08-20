package com.dimata.esptpd.entity.tagihan;


import java.sql.*;
import com.dimata.util.lang.I_Language;
import com.dimata.qdep.db.*;
import com.dimata.qdep.entity.*;
import com.dimata.util.Command;
import com.dimata.wpupload.entity.esptpd.ESPTPD;
import java.util.HashMap;
import java.util.Vector;

public class PstTagihanbelumbayar extends DBHandler implements I_DBInterface, I_DBType, I_PersintentExc, I_Language {

    public static final String TBL_TAGIHANBELUMBAYAR = "dipenda_tabanan_bpd.tb_tagihan_belum_bayar";
    public static final int FLD_NO = 0;
    public static final int FLD_KODE_ID_ESPTPD = 1;
    public static final int FLD_KODE_ID = 2;
    public static final int FLD_NPWPD = 3;
    public static final int FLD_NAMA = 4;
    public static final int FLD_JENIS_USAHA = 5;
    public static final int FLD_ALAMAT = 6;
    public static final int FLD_BULAN = 7;
    public static final int FLD_TAHUN = 8;
    public static final int FLD_JATUH_TEMPO = 9;
    public static final int FLD_TAGIHAN_PAJAK = 10;
    public static final int FLD_TAGIHAN_ADMIN = 11;
    public static final int FLD_TAGIHAN_DENDA = 12;
    public static final int FLD_JUMLAH = 13;
    public static final int FLD_WAKTU = 14;
    public static final int FLD_STATUS = 15;

    public static String[] fieldNames = {
        "NO",
        "KODE_ID_ESPTPD",
        "KODE_ID",
        "NPWPD",
        "NAMA",
        "JENIS_USAHA",
        "ALAMAT",
        "BULAN",
        "TAHUN",
        "JATUH_TEMPO",
        "TAGIHAN_PAJAK",
        "TAGIHAN_ADMIN",
        "TAGIHAN_DENDA",
        "JUMLAH",
        "WAKTU",
        "STATUS"
    };

    public static int[] fieldTypes = {
        TYPE_LONG,
        TYPE_STRING,
        TYPE_STRING,
        TYPE_STRING,
        TYPE_STRING,
        TYPE_STRING,
        TYPE_STRING,
        TYPE_STRING,
        TYPE_STRING,
        TYPE_DATE,
        TYPE_FLOAT,
        TYPE_FLOAT,
        TYPE_FLOAT,
        TYPE_FLOAT,
        TYPE_DATE,
        TYPE_INT
    };

    public PstTagihanbelumbayar() {
    }

    public PstTagihanbelumbayar(int i) throws DBException {
        super(new PstTagihanbelumbayar());
    }

    public PstTagihanbelumbayar(String sOid) throws DBException {
        super(new PstTagihanbelumbayar(0));
        if (!locate(sOid)) {
            throw new DBException(this, DBException.RECORD_NOT_FOUND);
        } else {
            return;
        }
    }

    public PstTagihanbelumbayar(long lOid) throws DBException {
        super(new PstTagihanbelumbayar(0));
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
        return TBL_TAGIHANBELUMBAYAR;
    }

    public String[] getFieldNames() {
        return fieldNames;
    }

    public int[] getFieldTypes() {
        return fieldTypes;
    }

    public String getPersistentName() {
        return new PstTagihanbelumbayar().getClass().getName();
    }

    public static Tagihanbelumbayar fetchExc(long oid) throws DBException {
        try {
            Tagihanbelumbayar entTagihanbelumbayar = new Tagihanbelumbayar();
            PstTagihanbelumbayar pstTagihanbelumbayar = new PstTagihanbelumbayar(oid);
            entTagihanbelumbayar.setOID(oid);
            entTagihanbelumbayar.setKode_id_esptpd(pstTagihanbelumbayar.getString(FLD_KODE_ID_ESPTPD));
            entTagihanbelumbayar.setKode_id(pstTagihanbelumbayar.getString(FLD_KODE_ID));
            entTagihanbelumbayar.setNpwpd(pstTagihanbelumbayar.getString(FLD_NPWPD));
            entTagihanbelumbayar.setNama(pstTagihanbelumbayar.getString(FLD_NAMA));
            entTagihanbelumbayar.setJenis_usaha(pstTagihanbelumbayar.getString(FLD_JENIS_USAHA));
            entTagihanbelumbayar.setAlamat(pstTagihanbelumbayar.getString(FLD_ALAMAT));
            entTagihanbelumbayar.setBulan(pstTagihanbelumbayar.getString(FLD_BULAN));
            entTagihanbelumbayar.setTahun(pstTagihanbelumbayar.getString(FLD_TAHUN));
            entTagihanbelumbayar.setJatuh_tempo(pstTagihanbelumbayar.getDate(FLD_JATUH_TEMPO));
            entTagihanbelumbayar.setTagihan_pajak(pstTagihanbelumbayar.getdouble(FLD_TAGIHAN_PAJAK));
            entTagihanbelumbayar.setTagihan_admin(pstTagihanbelumbayar.getdouble(FLD_TAGIHAN_ADMIN));
            entTagihanbelumbayar.setTagihan_denda(pstTagihanbelumbayar.getdouble(FLD_TAGIHAN_DENDA));
            entTagihanbelumbayar.setJumlah(pstTagihanbelumbayar.getdouble(FLD_JUMLAH));
            entTagihanbelumbayar.setWaktu(pstTagihanbelumbayar.getDate(FLD_WAKTU));
            entTagihanbelumbayar.setStatus(pstTagihanbelumbayar.getInt(FLD_STATUS));
            return entTagihanbelumbayar;
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstTagihanbelumbayar(0), DBException.UNKNOWN);
        }
    }

    public long fetchExc(Entity entity) throws Exception {
        Tagihanbelumbayar entTagihanbelumbayar = fetchExc(entity.getOID());
        entity = (Entity) entTagihanbelumbayar;
        return entTagihanbelumbayar.getOID();
    }

    public static synchronized long updateExc(Tagihanbelumbayar entTagihanbelumbayar) throws DBException {
        try {
            if (entTagihanbelumbayar.getOID() != 0) {
                PstTagihanbelumbayar pstTagihanbelumbayar = new PstTagihanbelumbayar(entTagihanbelumbayar.getOID());
                pstTagihanbelumbayar.setString(FLD_KODE_ID_ESPTPD, entTagihanbelumbayar.getKode_id_esptpd());
                pstTagihanbelumbayar.setString(FLD_KODE_ID, entTagihanbelumbayar.getKode_id());
                pstTagihanbelumbayar.setString(FLD_NPWPD, entTagihanbelumbayar.getNpwpd());
                pstTagihanbelumbayar.setString(FLD_NAMA, entTagihanbelumbayar.getNama());
                pstTagihanbelumbayar.setString(FLD_JENIS_USAHA, entTagihanbelumbayar.getJenis_usaha());
                pstTagihanbelumbayar.setString(FLD_ALAMAT, entTagihanbelumbayar.getAlamat());
                pstTagihanbelumbayar.setString(FLD_BULAN, entTagihanbelumbayar.getBulan());
                pstTagihanbelumbayar.setString(FLD_TAHUN, entTagihanbelumbayar.getTahun());
                pstTagihanbelumbayar.setDate(FLD_JATUH_TEMPO, entTagihanbelumbayar.getJatuh_tempo());
                pstTagihanbelumbayar.setDouble(FLD_TAGIHAN_PAJAK, entTagihanbelumbayar.getTagihan_pajak());
                pstTagihanbelumbayar.setDouble(FLD_TAGIHAN_ADMIN, entTagihanbelumbayar.getTagihan_admin());
                pstTagihanbelumbayar.setDouble(FLD_TAGIHAN_DENDA, entTagihanbelumbayar.getTagihan_denda());
                pstTagihanbelumbayar.setDouble(FLD_JUMLAH, entTagihanbelumbayar.getJumlah());
                pstTagihanbelumbayar.setDate(FLD_WAKTU, entTagihanbelumbayar.getWaktu());
                pstTagihanbelumbayar.setInt(FLD_STATUS, entTagihanbelumbayar.getStatus());
                pstTagihanbelumbayar.update();
                return entTagihanbelumbayar.getOID();
            }
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstTagihanbelumbayar(0), DBException.UNKNOWN);
        }
        return 0;
    }

    public long updateExc(Entity entity) throws Exception {
        return updateExc((Tagihanbelumbayar) entity);
    }

    public static synchronized long deleteExc(long oid) throws DBException {
        try {
            PstTagihanbelumbayar pstTagihanbelumbayar = new PstTagihanbelumbayar(oid);
            pstTagihanbelumbayar.delete();
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstTagihanbelumbayar(0), DBException.UNKNOWN);
        }
        return oid;
    }

    public long deleteExc(Entity entity) throws Exception {
        if (entity == null) {
            throw new DBException(this, DBException.RECORD_NOT_FOUND);
        }
        return deleteExc(entity.getOID());
    }

    public static synchronized long insertExc(Tagihanbelumbayar entTagihanbelumbayar) throws DBException {
        try {
            PstTagihanbelumbayar pstTagihanbelumbayar = new PstTagihanbelumbayar(0);
            pstTagihanbelumbayar.setString(FLD_KODE_ID_ESPTPD, entTagihanbelumbayar.getKode_id_esptpd());
            pstTagihanbelumbayar.setString(FLD_KODE_ID, entTagihanbelumbayar.getKode_id());
            pstTagihanbelumbayar.setString(FLD_NPWPD, entTagihanbelumbayar.getNpwpd());
            pstTagihanbelumbayar.setString(FLD_NAMA, entTagihanbelumbayar.getNama());
            pstTagihanbelumbayar.setString(FLD_JENIS_USAHA, entTagihanbelumbayar.getJenis_usaha());
            pstTagihanbelumbayar.setString(FLD_ALAMAT, entTagihanbelumbayar.getAlamat());
            pstTagihanbelumbayar.setString(FLD_BULAN, entTagihanbelumbayar.getBulan());
            pstTagihanbelumbayar.setString(FLD_TAHUN, entTagihanbelumbayar.getTahun());
            pstTagihanbelumbayar.setDate(FLD_JATUH_TEMPO, entTagihanbelumbayar.getJatuh_tempo());
            pstTagihanbelumbayar.setDouble(FLD_TAGIHAN_PAJAK, entTagihanbelumbayar.getTagihan_pajak());
            pstTagihanbelumbayar.setDouble(FLD_TAGIHAN_ADMIN, entTagihanbelumbayar.getTagihan_admin());
            pstTagihanbelumbayar.setDouble(FLD_TAGIHAN_DENDA, entTagihanbelumbayar.getTagihan_denda());
            pstTagihanbelumbayar.setDouble(FLD_JUMLAH, entTagihanbelumbayar.getJumlah());
            pstTagihanbelumbayar.setDate(FLD_WAKTU, entTagihanbelumbayar.getWaktu());
            pstTagihanbelumbayar.setInt(FLD_STATUS, entTagihanbelumbayar.getStatus());
            pstTagihanbelumbayar.insert();
            entTagihanbelumbayar.setOID(pstTagihanbelumbayar.getLong(FLD_NO));
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstTagihanbelumbayar(0), DBException.UNKNOWN);
        }
        return entTagihanbelumbayar.getOID();
    }
    
    public static synchronized long insertExcEsptpd(String idbank,ESPTPD entESPTPD,HashMap DataList) throws DBException {
        long oid = 0;
        try {
            PstTagihanbelumbayar pstTagihanbelumbayar = new PstTagihanbelumbayar(0);
            pstTagihanbelumbayar.setString(FLD_KODE_ID_ESPTPD, "");
            pstTagihanbelumbayar.setString(FLD_KODE_ID, idbank);
            pstTagihanbelumbayar.setString(FLD_NPWPD, entESPTPD.getENPWPD());
            pstTagihanbelumbayar.setString(FLD_NAMA, String.valueOf(DataList.get("namausaha")));
            pstTagihanbelumbayar.setString(FLD_JENIS_USAHA, String.valueOf(DataList.get("namausahabd")));
            pstTagihanbelumbayar.setString(FLD_ALAMAT, String.valueOf(DataList.get("alamat")));
            pstTagihanbelumbayar.setString(FLD_BULAN, entESPTPD.getEMasaPajak());
            pstTagihanbelumbayar.setString(FLD_TAHUN, entESPTPD.getETahunPajak());
            pstTagihanbelumbayar.setDate(FLD_JATUH_TEMPO, entESPTPD.getJatuh_tempo());
            pstTagihanbelumbayar.setDouble(FLD_TAGIHAN_PAJAK, entESPTPD.getEJumlahPajak());
            pstTagihanbelumbayar.setDouble(FLD_TAGIHAN_ADMIN, 0);
            pstTagihanbelumbayar.setDouble(FLD_TAGIHAN_DENDA, entESPTPD.getEDenda());
            pstTagihanbelumbayar.setDouble(FLD_JUMLAH, entESPTPD.getEHarusBayar());
            pstTagihanbelumbayar.setDate(FLD_WAKTU, entESPTPD.getETglInput());
            pstTagihanbelumbayar.setInt(FLD_STATUS, 0); //0 = belum bayar
            pstTagihanbelumbayar.insert();
            entESPTPD.setOID(pstTagihanbelumbayar.getlong(FLD_NO));
            oid = 1;
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstTagihanbelumbayar(0), DBException.UNKNOWN);
        }
        return oid;
    }

    public long insertExc(Entity entity) throws Exception {
        return insertExc((Tagihanbelumbayar) entity);
    }

    public static void resultToObject(ResultSet rs, Tagihanbelumbayar entTagihanbelumbayar) {
        try {
            entTagihanbelumbayar.setOID(rs.getLong(PstTagihanbelumbayar.fieldNames[PstTagihanbelumbayar.FLD_NO]));
            entTagihanbelumbayar.setKode_id_esptpd(rs.getString(PstTagihanbelumbayar.fieldNames[PstTagihanbelumbayar.FLD_KODE_ID_ESPTPD]));
            entTagihanbelumbayar.setKode_id(rs.getString(PstTagihanbelumbayar.fieldNames[PstTagihanbelumbayar.FLD_KODE_ID]));
            entTagihanbelumbayar.setNpwpd(rs.getString(PstTagihanbelumbayar.fieldNames[PstTagihanbelumbayar.FLD_NPWPD]));
            entTagihanbelumbayar.setNama(rs.getString(PstTagihanbelumbayar.fieldNames[PstTagihanbelumbayar.FLD_NAMA]));
            entTagihanbelumbayar.setJenis_usaha(rs.getString(PstTagihanbelumbayar.fieldNames[PstTagihanbelumbayar.FLD_JENIS_USAHA]));
            entTagihanbelumbayar.setAlamat(rs.getString(PstTagihanbelumbayar.fieldNames[PstTagihanbelumbayar.FLD_ALAMAT]));
            entTagihanbelumbayar.setBulan(rs.getString(PstTagihanbelumbayar.fieldNames[PstTagihanbelumbayar.FLD_BULAN]));
            entTagihanbelumbayar.setTahun(rs.getString(PstTagihanbelumbayar.fieldNames[PstTagihanbelumbayar.FLD_TAHUN]));
            entTagihanbelumbayar.setJatuh_tempo(rs.getDate(PstTagihanbelumbayar.fieldNames[PstTagihanbelumbayar.FLD_JATUH_TEMPO]));
            entTagihanbelumbayar.setTagihan_pajak(rs.getDouble(PstTagihanbelumbayar.fieldNames[PstTagihanbelumbayar.FLD_TAGIHAN_PAJAK]));
            entTagihanbelumbayar.setTagihan_admin(rs.getDouble(PstTagihanbelumbayar.fieldNames[PstTagihanbelumbayar.FLD_TAGIHAN_ADMIN]));
            entTagihanbelumbayar.setTagihan_denda(rs.getDouble(PstTagihanbelumbayar.fieldNames[PstTagihanbelumbayar.FLD_TAGIHAN_DENDA]));
            entTagihanbelumbayar.setJumlah(rs.getDouble(PstTagihanbelumbayar.fieldNames[PstTagihanbelumbayar.FLD_JUMLAH]));
            entTagihanbelumbayar.setWaktu(rs.getDate(PstTagihanbelumbayar.fieldNames[PstTagihanbelumbayar.FLD_WAKTU]));
            entTagihanbelumbayar.setStatus(rs.getInt(PstTagihanbelumbayar.fieldNames[PstTagihanbelumbayar.FLD_STATUS]));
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
            String sql = "SELECT * FROM " + TBL_TAGIHANBELUMBAYAR;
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
                Tagihanbelumbayar entTagihanbelumbayar = new Tagihanbelumbayar();
                resultToObject(rs, entTagihanbelumbayar);
                lists.add(entTagihanbelumbayar);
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

    public static boolean checkOID(long entTagihanbelumbayarId) {
        DBResultSet dbrs = null;
        boolean result = false;
        try {
            String sql = "SELECT * FROM " + TBL_TAGIHANBELUMBAYAR + " WHERE "
                    + PstTagihanbelumbayar.fieldNames[PstTagihanbelumbayar.FLD_NO] + " = " + entTagihanbelumbayarId;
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
            String sql = "SELECT COUNT(" + PstTagihanbelumbayar.fieldNames[PstTagihanbelumbayar.FLD_NO] + ") FROM " + TBL_TAGIHANBELUMBAYAR;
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
                    Tagihanbelumbayar entTagihanbelumbayar = (Tagihanbelumbayar) list.get(ls);
                    if (oid == entTagihanbelumbayar.getOID()) {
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
