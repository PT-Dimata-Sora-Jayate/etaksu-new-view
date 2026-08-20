package com.dimata.esptpd.entity.tagihan;


import java.sql.*;
import com.dimata.util.lang.I_Language;
import com.dimata.qdep.db.*;
import com.dimata.qdep.entity.*;
import com.dimata.util.Command;
import com.dimata.wpupload.entity.esptpd.ESPTPD;
import java.util.HashMap;
import java.util.Vector;

public class PstTagihanPajak extends DBHandler implements I_DBInterface, I_DBType, I_PersintentExc, I_Language {

    public static final String TBL_TAGIHANPAJAK = "dipenda_tabanan_bpd.tb_tagihan_pajak";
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
        "no", 
	"kode_id_esptpd", 
	"kode_id", 
	"npwpd", 
	"nama", 
	"jenis_usaha", 
	"alamat", 
	"bulan", 
	"tahun", 
	"jatuh_tempo", 
	"tagihan_pajak", 
	"tagihan_admin", 
	"tagihan_denda", 
	"jumlah", 
	"waktu", 
	"status"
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

    public PstTagihanPajak() {
    }

    public PstTagihanPajak(int i) throws DBException {
        super(new PstTagihanPajak());
    }

    public PstTagihanPajak(String sOid) throws DBException {
        super(new PstTagihanPajak(0));
        if (!locate(sOid)) {
            throw new DBException(this, DBException.RECORD_NOT_FOUND);
        } else {
            return;
        }
    }

    public PstTagihanPajak(long lOid) throws DBException {
        super(new PstTagihanPajak(0));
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
        return TBL_TAGIHANPAJAK;
    }

    public String[] getFieldNames() {
        return fieldNames;
    }

    public int[] getFieldTypes() {
        return fieldTypes;
    }

    public String getPersistentName() {
        return new PstTagihanPajak().getClass().getName();
    }

    public static TagihanPajak fetchExc(long oid) throws DBException {
        try {
            TagihanPajak entTagihanPajak = new TagihanPajak();
            PstTagihanPajak pstTagihanPajak = new PstTagihanPajak(oid);
            entTagihanPajak.setOID(oid);
            entTagihanPajak.setKode_id_esptpd(pstTagihanPajak.getString(FLD_KODE_ID_ESPTPD));
            entTagihanPajak.setKode_id(pstTagihanPajak.getString(FLD_KODE_ID));
            entTagihanPajak.setNpwpd(pstTagihanPajak.getString(FLD_NPWPD));
            entTagihanPajak.setNama(pstTagihanPajak.getString(FLD_NAMA));
            entTagihanPajak.setJenis_usaha(pstTagihanPajak.getString(FLD_JENIS_USAHA));
            entTagihanPajak.setAlamat(pstTagihanPajak.getString(FLD_ALAMAT));
            entTagihanPajak.setBulan(pstTagihanPajak.getString(FLD_BULAN));
            entTagihanPajak.setTahun(pstTagihanPajak.getString(FLD_TAHUN));
            entTagihanPajak.setJatuh_tempo(pstTagihanPajak.getDate(FLD_JATUH_TEMPO));
            entTagihanPajak.setTagihan_pajak(pstTagihanPajak.getdouble(FLD_TAGIHAN_PAJAK));
            entTagihanPajak.setTagihan_admin(pstTagihanPajak.getdouble(FLD_TAGIHAN_ADMIN));
            entTagihanPajak.setTagihan_denda(pstTagihanPajak.getdouble(FLD_TAGIHAN_DENDA));
            entTagihanPajak.setJumlah(pstTagihanPajak.getdouble(FLD_JUMLAH));
            entTagihanPajak.setWaktu(pstTagihanPajak.getDate(FLD_WAKTU));
            entTagihanPajak.setStatus(pstTagihanPajak.getInt(FLD_STATUS));
            return entTagihanPajak;
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstTagihanPajak(0), DBException.UNKNOWN);
        }
    }

    public long fetchExc(Entity entity) throws Exception {
        TagihanPajak entTagihanPajak = fetchExc(entity.getOID());
        entity = (Entity) entTagihanPajak;
        return entTagihanPajak.getOID();
    }

    public static synchronized long updateExc(TagihanPajak entTagihanPajak) throws DBException {
        try {
            if (entTagihanPajak.getOID() != 0) {
                PstTagihanPajak pstTagihanPajak = new PstTagihanPajak(entTagihanPajak.getOID());
                pstTagihanPajak.setString(FLD_KODE_ID_ESPTPD, entTagihanPajak.getKode_id_esptpd());
                pstTagihanPajak.setString(FLD_KODE_ID, entTagihanPajak.getKode_id());
                pstTagihanPajak.setString(FLD_NPWPD, entTagihanPajak.getNpwpd());
                pstTagihanPajak.setString(FLD_NAMA, entTagihanPajak.getNama());
                pstTagihanPajak.setString(FLD_JENIS_USAHA, entTagihanPajak.getJenis_usaha());
                pstTagihanPajak.setString(FLD_ALAMAT, entTagihanPajak.getAlamat());
                pstTagihanPajak.setString(FLD_BULAN, entTagihanPajak.getBulan());
                pstTagihanPajak.setString(FLD_TAHUN, entTagihanPajak.getTahun());
                pstTagihanPajak.setDate(FLD_JATUH_TEMPO, entTagihanPajak.getJatuh_tempo());
                pstTagihanPajak.setDouble(FLD_TAGIHAN_PAJAK, entTagihanPajak.getTagihan_pajak());
                pstTagihanPajak.setDouble(FLD_TAGIHAN_ADMIN, entTagihanPajak.getTagihan_admin());
                pstTagihanPajak.setDouble(FLD_TAGIHAN_DENDA, entTagihanPajak.getTagihan_denda());
                pstTagihanPajak.setDouble(FLD_JUMLAH, entTagihanPajak.getJumlah());
                pstTagihanPajak.setDate(FLD_WAKTU, entTagihanPajak.getWaktu());
                pstTagihanPajak.setInt(FLD_STATUS, entTagihanPajak.getStatus());
                pstTagihanPajak.update();
                return entTagihanPajak.getOID();
            }
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstTagihanPajak(0), DBException.UNKNOWN);
        }
        return 0;
    }

    public long updateExc(Entity entity) throws Exception {
        return updateExc((TagihanPajak) entity);
    }

    public static synchronized long deleteExc(long oid) throws DBException {
        try {
            PstTagihanPajak pstTagihanPajak = new PstTagihanPajak(oid);
            pstTagihanPajak.delete();
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstTagihanPajak(0), DBException.UNKNOWN);
        }
        return oid;
    }

    public long deleteExc(Entity entity) throws Exception {
        if (entity == null) {
            throw new DBException(this, DBException.RECORD_NOT_FOUND);
        }
        return deleteExc(entity.getOID());
    }

    public static synchronized long insertExc(TagihanPajak entTagihanPajak) throws DBException {
        try {
            PstTagihanPajak pstTagihanPajak = new PstTagihanPajak(0);
            pstTagihanPajak.setString(FLD_KODE_ID_ESPTPD, entTagihanPajak.getKode_id_esptpd());
            pstTagihanPajak.setString(FLD_KODE_ID, entTagihanPajak.getKode_id());
            pstTagihanPajak.setString(FLD_NPWPD, entTagihanPajak.getNpwpd());
            pstTagihanPajak.setString(FLD_NAMA, entTagihanPajak.getNama());
            pstTagihanPajak.setString(FLD_JENIS_USAHA, entTagihanPajak.getJenis_usaha());
            pstTagihanPajak.setString(FLD_ALAMAT, entTagihanPajak.getAlamat());
            pstTagihanPajak.setString(FLD_BULAN, entTagihanPajak.getBulan());
            pstTagihanPajak.setString(FLD_TAHUN, entTagihanPajak.getTahun());
            pstTagihanPajak.setDate(FLD_JATUH_TEMPO, entTagihanPajak.getJatuh_tempo());
            pstTagihanPajak.setDouble(FLD_TAGIHAN_PAJAK, entTagihanPajak.getTagihan_pajak());
            pstTagihanPajak.setDouble(FLD_TAGIHAN_ADMIN, entTagihanPajak.getTagihan_admin());
            pstTagihanPajak.setDouble(FLD_TAGIHAN_DENDA, entTagihanPajak.getTagihan_denda());
            pstTagihanPajak.setDouble(FLD_JUMLAH, entTagihanPajak.getJumlah());
            pstTagihanPajak.setDate(FLD_WAKTU, entTagihanPajak.getWaktu());
            pstTagihanPajak.setInt(FLD_STATUS, entTagihanPajak.getStatus());
            pstTagihanPajak.insert();
            entTagihanPajak.setOID(pstTagihanPajak.getLong(FLD_NO));
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstTagihanPajak(0), DBException.UNKNOWN);
        }
        return entTagihanPajak.getOID();
    }

    public long insertExc(Entity entity) throws Exception {
        return insertExc((TagihanPajak) entity);
    }

    public static void resultToObject(ResultSet rs, TagihanPajak entTagihanPajak) {
        try {
            entTagihanPajak.setOID(rs.getLong(PstTagihanPajak.fieldNames[PstTagihanPajak.FLD_NO]));
            entTagihanPajak.setKode_id_esptpd(rs.getString(PstTagihanPajak.fieldNames[PstTagihanPajak.FLD_KODE_ID_ESPTPD]));
            entTagihanPajak.setKode_id(rs.getString(PstTagihanPajak.fieldNames[PstTagihanPajak.FLD_KODE_ID]));
            entTagihanPajak.setNpwpd(rs.getString(PstTagihanPajak.fieldNames[PstTagihanPajak.FLD_NPWPD]));
            entTagihanPajak.setNama(rs.getString(PstTagihanPajak.fieldNames[PstTagihanPajak.FLD_NAMA]));
            entTagihanPajak.setJenis_usaha(rs.getString(PstTagihanPajak.fieldNames[PstTagihanPajak.FLD_JENIS_USAHA]));
            entTagihanPajak.setAlamat(rs.getString(PstTagihanPajak.fieldNames[PstTagihanPajak.FLD_ALAMAT]));
            entTagihanPajak.setBulan(rs.getString(PstTagihanPajak.fieldNames[PstTagihanPajak.FLD_BULAN]));
            entTagihanPajak.setTahun(rs.getString(PstTagihanPajak.fieldNames[PstTagihanPajak.FLD_TAHUN]));
            entTagihanPajak.setJatuh_tempo(rs.getDate(PstTagihanPajak.fieldNames[PstTagihanPajak.FLD_JATUH_TEMPO]));
            entTagihanPajak.setTagihan_pajak(rs.getDouble(PstTagihanPajak.fieldNames[PstTagihanPajak.FLD_TAGIHAN_PAJAK]));
            entTagihanPajak.setTagihan_admin(rs.getDouble(PstTagihanPajak.fieldNames[PstTagihanPajak.FLD_TAGIHAN_ADMIN]));
            entTagihanPajak.setTagihan_denda(rs.getDouble(PstTagihanPajak.fieldNames[PstTagihanPajak.FLD_TAGIHAN_DENDA]));
            entTagihanPajak.setJumlah(rs.getDouble(PstTagihanPajak.fieldNames[PstTagihanPajak.FLD_JUMLAH]));
            entTagihanPajak.setWaktu(rs.getDate(PstTagihanPajak.fieldNames[PstTagihanPajak.FLD_WAKTU]));
            entTagihanPajak.setStatus(rs.getInt(PstTagihanPajak.fieldNames[PstTagihanPajak.FLD_STATUS]));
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
            String sql = "SELECT * FROM " + TBL_TAGIHANPAJAK;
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
                TagihanPajak entTagihanPajak = new TagihanPajak();
                resultToObject(rs, entTagihanPajak);
                lists.add(entTagihanPajak);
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

    public static boolean checkOID(long entTagihanPajakId) {
        DBResultSet dbrs = null;
        boolean result = false;
        try {
            String sql = "SELECT * FROM " + TBL_TAGIHANPAJAK + " WHERE "
                    + PstTagihanPajak.fieldNames[PstTagihanPajak.FLD_NO] + " = " + entTagihanPajakId;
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
            String sql = "SELECT COUNT(" + PstTagihanPajak.fieldNames[PstTagihanPajak.FLD_NO] + ") FROM " + TBL_TAGIHANPAJAK;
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
                    TagihanPajak entTagihanPajak = (TagihanPajak) list.get(ls);
                    if (oid == entTagihanPajak.getOID()) {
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
    
    public static synchronized long insertExcEsptpd(String idbank,ESPTPD entESPTPD,HashMap DataList) throws DBException {
            long oid = 0;
        try {
            PstTagihanPajak PstTagihanPajak = new PstTagihanPajak(0);
            PstTagihanPajak.setString(FLD_KODE_ID_ESPTPD, "");
            PstTagihanPajak.setString(FLD_KODE_ID, idbank);
            PstTagihanPajak.setString(FLD_NPWPD, entESPTPD.getENPWPD());
            PstTagihanPajak.setString(FLD_NAMA, String.valueOf(DataList.get("namausaha")));
            PstTagihanPajak.setString(FLD_JENIS_USAHA, String.valueOf(DataList.get("namausahabd")));
            PstTagihanPajak.setString(FLD_ALAMAT, String.valueOf(DataList.get("alamat")));
            PstTagihanPajak.setString(FLD_BULAN, entESPTPD.getEMasaPajak());
            PstTagihanPajak.setString(FLD_TAHUN, entESPTPD.getETahunPajak());
            PstTagihanPajak.setDate(FLD_JATUH_TEMPO, entESPTPD.getJatuh_tempo());
            PstTagihanPajak.setDouble(FLD_TAGIHAN_PAJAK, entESPTPD.getEJumlahPajak());
            PstTagihanPajak.setDouble(FLD_TAGIHAN_ADMIN, 0);
            PstTagihanPajak.setDouble(FLD_TAGIHAN_DENDA, entESPTPD.getEDenda());
            PstTagihanPajak.setDouble(FLD_JUMLAH, entESPTPD.getEHarusBayar());
            PstTagihanPajak.setDate(FLD_WAKTU, entESPTPD.getETglInput());
            PstTagihanPajak.setInt(FLD_STATUS, 0); //0 = belum bayar
            PstTagihanPajak.insert();
            entESPTPD.setOID(PstTagihanPajak.getlong(FLD_NO));
            oid = Long.valueOf(idbank);
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstTagihanbelumbayar(0), DBException.UNKNOWN);
        }
        return oid;
    }
}
