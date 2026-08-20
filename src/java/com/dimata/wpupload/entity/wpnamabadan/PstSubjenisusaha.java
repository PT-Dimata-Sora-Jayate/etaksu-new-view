package com.dimata.wpupload.entity.wpnamabadan;

import com.dimata.dtaxintegration.entity.payment.PstPaymentPhrforOpenPhr;
import com.dimata.util.lang.I_Language;
import com.dimata.qdep.db.*;
import com.dimata.qdep.entity.*;
import com.dimata.util.Command;
import com.dimata.wpupload.entity.esptpd.PstESPTPD;
import java.util.Vector;
import com.dimata.wpupload.entity.wpnamabadan.Subjenisusaha;
import java.sql.ResultSet;
import java.util.HashMap;

public class PstSubjenisusaha extends DBHandler implements I_DBInterface, I_DBType, I_PersintentExc, I_Language {

    public static final String TBL_SUBJENISUSAHA = "tb_usaha";
    public static final int FLD_NOMOR = 0;
    public static final int FLD_KD1 = 1;
    public static final int FLD_KD2 = 2;
    public static final int FLD_NAMA = 3;
    public static final int FLD_TARIF = 4;
    public static final int FLD_REKENING = 5;
    public static final int FLD_KATEGORI_ID = 6;

    public static String[] fieldNames = {
        "NOMOR",
        "KD1",
        "KD2",
        "nama",
        "TARIF",
        "REKENING",
        "KATEGORI_ID"
    };

    public static int[] fieldTypes = {
        TYPE_PK + TYPE_LONG + TYPE_ID,
        TYPE_STRING,
        TYPE_STRING,
        TYPE_STRING,
        TYPE_INT,
        TYPE_STRING,
        TYPE_LONG
    };

    public PstSubjenisusaha() {
    }

    public PstSubjenisusaha(int i) throws DBException {
        super(new PstSubjenisusaha());
    }

    public PstSubjenisusaha(String sOid) throws DBException {
        super(new PstSubjenisusaha(0));
        if (!locate(sOid)) {
            throw new DBException(this, DBException.RECORD_NOT_FOUND);
        } else {
            return;
        }
    }

    public PstSubjenisusaha(long lOid) throws DBException {
        super(new PstSubjenisusaha(0));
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
        return TBL_SUBJENISUSAHA;
    }

    public String[] getFieldNames() {
        return fieldNames;
    }

    public int[] getFieldTypes() {
        return fieldTypes;
    }

    public String getPersistentName() {
        return new PstSubjenisusaha().getClass().getName();
    }

    public static Subjenisusaha fetchExc(long oid) throws DBException {
        try {
            Subjenisusaha entSubjenisusaha = new Subjenisusaha();
            PstSubjenisusaha pstSubjenisusaha = new PstSubjenisusaha(oid);
            entSubjenisusaha.setOID(oid);
            entSubjenisusaha.setKd1(pstSubjenisusaha.getString(FLD_KD1));
            entSubjenisusaha.setKd2(pstSubjenisusaha.getString(FLD_KD2));
            entSubjenisusaha.setNama(pstSubjenisusaha.getString(FLD_NAMA));
            entSubjenisusaha.setTarif(pstSubjenisusaha.getInt(FLD_TARIF));
            entSubjenisusaha.setKategori_usaha(pstSubjenisusaha.getlong(FLD_KATEGORI_ID));
            entSubjenisusaha.setRekening(pstSubjenisusaha.getString(FLD_REKENING));
            return entSubjenisusaha;
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstSubjenisusaha(0), DBException.UNKNOWN);
        }
    }

    public long fetchExc(Entity entity) throws Exception {
        Subjenisusaha entSubjenisusaha = fetchExc(entity.getOID());
        entity = (Entity) entSubjenisusaha;
        return entSubjenisusaha.getOID();
    }

    public static synchronized long updateExc(Subjenisusaha entSubjenisusaha) throws DBException {
        try {
            if (entSubjenisusaha.getOID() != 0) {
                PstSubjenisusaha pstSubjenisusaha = new PstSubjenisusaha(entSubjenisusaha.getOID());
                pstSubjenisusaha.setString(FLD_KD1, entSubjenisusaha.getKd1());
                pstSubjenisusaha.setString(FLD_KD2, entSubjenisusaha.getKd2());
                pstSubjenisusaha.setString(FLD_NAMA, entSubjenisusaha.getNama());
                pstSubjenisusaha.setInt(FLD_TARIF, entSubjenisusaha.getTarif());
                pstSubjenisusaha.setLong(FLD_KATEGORI_ID, entSubjenisusaha.getKategori_usaha());
                pstSubjenisusaha.setString(FLD_REKENING, entSubjenisusaha.getRekening());
                pstSubjenisusaha.update();
                return entSubjenisusaha.getOID();
            }
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstSubjenisusaha(0), DBException.UNKNOWN);
        }
        return 0;
    }

    public long updateExc(Entity entity) throws Exception {
        return updateExc((Subjenisusaha) entity);
    }

    public static synchronized long deleteExc(long oid) throws DBException {
        try {
            PstSubjenisusaha pstSubjenisusaha = new PstSubjenisusaha(oid);
            pstSubjenisusaha.delete();
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstSubjenisusaha(0), DBException.UNKNOWN);
        }
        return oid;
    }

    public long deleteExc(Entity entity) throws Exception {
        if (entity == null) {
            throw new DBException(this, DBException.RECORD_NOT_FOUND);
        }
        return deleteExc(entity.getOID());
    }

    public static synchronized long insertExc(Subjenisusaha entSubjenisusaha) throws DBException {
        try {
            PstSubjenisusaha pstSubjenisusaha = new PstSubjenisusaha(0);
            pstSubjenisusaha.setString(FLD_KD1, entSubjenisusaha.getKd1());
            pstSubjenisusaha.setString(FLD_KD2, entSubjenisusaha.getKd2());
            pstSubjenisusaha.setString(FLD_NAMA, entSubjenisusaha.getNama());
            pstSubjenisusaha.setInt(FLD_TARIF, entSubjenisusaha.getTarif());
            pstSubjenisusaha.setLong(FLD_KATEGORI_ID, entSubjenisusaha.getKategori_usaha());
            pstSubjenisusaha.setString(FLD_REKENING, entSubjenisusaha.getRekening());
            pstSubjenisusaha.insert();
            entSubjenisusaha.setOID(pstSubjenisusaha.getlong(FLD_NOMOR));
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstSubjenisusaha(0), DBException.UNKNOWN);
        }
        return entSubjenisusaha.getOID();
    }

    public long insertExc(Entity entity) throws Exception {
        return insertExc((Subjenisusaha) entity);
    }

    public static void resultToObject(ResultSet rs, Subjenisusaha entSubjenisusaha) {
        try {
            entSubjenisusaha.setNomor(rs.getLong(PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_NOMOR]));
            entSubjenisusaha.setKd1(rs.getString(PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_KD1]));
            entSubjenisusaha.setKd2(rs.getString(PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_KD2]));
            entSubjenisusaha.setNama(rs.getString(PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_NAMA]));
            entSubjenisusaha.setTarif(rs.getInt(PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_TARIF]));
            entSubjenisusaha.setRekening(rs.getString(PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_REKENING]));
            entSubjenisusaha.setKategori_usaha(rs.getLong(PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_KATEGORI_ID]));
        } catch (Exception e) {
        }
    }
    
    public static void rtoGetJenisUsaha(ResultSet rs, Subjenisusaha entSubjenisusaha) {        try {
//            entSubjenisusaha.setNomor(rs.getLong(PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_NOMOR]));
//            entSubjenisusaha.setKd1(rs.getString(PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_KD1]));
//            entSubjenisusaha.setKd2(rs.getString(PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_KD2]));
            entSubjenisusaha.setNama(rs.getString(PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_NAMA]));
//            entSubjenisusaha.setTarif(rs.getInt(PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_TARIF]));
//            entSubjenisusaha.setRekening(rs.getString(PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_REKENING]));
//            entSubjenisusaha.setKategori_usaha(rs.getLong(PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_KATEGORI_ID]));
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
            String sql = "SELECT * FROM " + TBL_SUBJENISUSAHA;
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
                Subjenisusaha entSubjenisusaha = new Subjenisusaha();
                resultToObject(rs, entSubjenisusaha);
                lists.add(entSubjenisusaha);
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

    public static Vector listPiutangjsnbadan(int limitStart, int recordToGet, String whereClause, String order) {
        Vector lists = new Vector();
        DBResultSet dbrs = null;
        try {
//            String sql = "SELECT DISTINCT "
//                        + "`tb_usaha`.`nomor`,`tb_usaha`.`kd1`,`tb_usaha`.`kd2`,`tb_usaha`.`nama`,`tb_usaha`.`tarif`,`tb_usaha`.`rekening` "
//                        + " FROM `view_e_sptpd` " +
//                        "INNER JOIN `tb_usaha` " +
//                        "ON `tb_usaha`.`nomor` = `view_e_sptpd`.`KODE_PAJAK`";
            String sql = "SELECT*FROM `tb_usaha`";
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
                Subjenisusaha entSubjenisusaha = new Subjenisusaha();
                resultToObject(rs, entSubjenisusaha);
                lists.add(entSubjenisusaha);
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

    //get jenis usaha 03-12-2019 2017132
    public static Vector getJenisUsaha(int limitStart, int recordToGet, String whereClause, String order) {
        Vector lists = new Vector();
        DBResultSet dbrs = null;
        try {
            String sql = "SELECT \n" +
                        "`"+PstSubjenisusaha.TBL_SUBJENISUSAHA+"`.`"+PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_NAMA]+"`\n" +
                        "FROM \n" +
                        "`"+PstJenisUsaha.TBL_JENIS_USAHA+"`\n" +
                        "INNER JOIN\n" +
                        "`"+PstSubjenisusaha.TBL_SUBJENISUSAHA+"`\n" +
                        "ON\n" +
                        "`"+PstSubjenisusaha.TBL_SUBJENISUSAHA+"`.`"+PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_KD1]+"`=`"+PstJenisUsaha.TBL_JENIS_USAHA+"`.`"+PstJenisUsaha.fieldNames[PstJenisUsaha.FLD_NOMER]+"`";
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
                Subjenisusaha entSubjenisusaha = new Subjenisusaha();
                rtoGetJenisUsaha(rs, entSubjenisusaha);
                lists.add(entSubjenisusaha);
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
    //end jenis usah
    
    //laporan piutang
    public static Vector listLaporanPiutangPerJenis(int limitStart, int recordToGet, String whereClause, String order,String date) {
        Vector lists = new Vector();
        DBResultSet dbrs = null;
        try {
            String sql = "SELECT\n" +
                            "	`"+PstSubjenisusaha.TBL_SUBJENISUSAHA+"`.`"+PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_NAMA]+"`,\n" +
                            "	IFNULL((SELECT SUM(`"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_HARUS_DIBAYAR]+"`) \n" +
                            "		FROM `"+PstESPTPD.TBL_ESPTPD+"` \n" +
                            "           INNER JOIN `"+PstNamaBadan.TBL_NAMABADAN+"` \n" +
"                                           ON `"+PstNamaBadan.TBL_NAMABADAN+"`.`"+PstNamaBadan.fieldNames[PstNamaBadan.FLD_BADAN_ID]+"` = `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_ID_NAMA_BADAN]+"`"+
                            "		WHERE `"+PstNamaBadan.TBL_NAMABADAN+"`.`"+PstNamaBadan.fieldNames[PstNamaBadan.FLD_KODE_JENIS_USAHA]+"` = `"+PstSubjenisusaha.TBL_SUBJENISUSAHA+"`.`"+PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_NOMOR]+"` "+date+"),0) AS potensi,\n" +
                            "	IFNULL((SELECT SUM(`"+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"`.`"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_TAGIHAN]+"`) \n" +
                            "		FROM `"+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"` \n" +
                            "			INNER JOIN `"+PstESPTPD.TBL_ESPTPD+"`\n" +
                            "				ON `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_ID_ESPTPD]+"` = `"+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"`.`"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_NOID]+"`\n" +
                            "                   INNER JOIN `"+PstNamaBadan.TBL_NAMABADAN+"` \n" +
"                                                       ON `"+PstNamaBadan.TBL_NAMABADAN+"`.`"+PstNamaBadan.fieldNames[PstNamaBadan.FLD_BADAN_ID]+"` = `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_ID_NAMA_BADAN]+"`"+
                            "		WHERE `"+PstNamaBadan.TBL_NAMABADAN+"`.`"+PstNamaBadan.fieldNames[PstNamaBadan.FLD_KODE_JENIS_USAHA]+"` = `"+PstSubjenisusaha.TBL_SUBJENISUSAHA+"`.`"+PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_NOMOR]+"` "+date+"),0)AS realisasi,\n" +
                            "	(IFNULL((SELECT SUM(`"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_HARUS_DIBAYAR]+"`) \n" +
                            "		FROM `"+PstESPTPD.TBL_ESPTPD+"` \n" +
                            "           INNER JOIN `"+PstNamaBadan.TBL_NAMABADAN+"` \n" +
"                                           ON `"+PstNamaBadan.TBL_NAMABADAN+"`.`"+PstNamaBadan.fieldNames[PstNamaBadan.FLD_BADAN_ID]+"` = `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_ID_NAMA_BADAN]+"`"+
                            "		WHERE `"+PstNamaBadan.TBL_NAMABADAN+"`.`"+PstNamaBadan.fieldNames[PstNamaBadan.FLD_KODE_JENIS_USAHA]+"` = `"+PstSubjenisusaha.TBL_SUBJENISUSAHA+"`.`"+PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_NOMOR]+"` "+date+"),0) -\n" +
                            "	IFNULL((SELECT SUM(`"+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"`.`"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_TAGIHAN]+"`) \n" +
                            "		FROM `"+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"` \n" +
                            "			INNER JOIN `"+PstESPTPD.TBL_ESPTPD+"`\n" +
                            "				ON `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_ID_ESPTPD]+"` = `"+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"`.`"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_NOID]+"`\n" +
                            "                   INNER JOIN `"+PstNamaBadan.TBL_NAMABADAN+"` \n" +
"                                                       ON `"+PstNamaBadan.TBL_NAMABADAN+"`.`"+PstNamaBadan.fieldNames[PstNamaBadan.FLD_BADAN_ID]+"` = `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_ID_NAMA_BADAN]+"`"+
                            "		WHERE `"+PstNamaBadan.TBL_NAMABADAN+"`.`"+PstNamaBadan.fieldNames[PstNamaBadan.FLD_KODE_JENIS_USAHA]+"` = `"+PstSubjenisusaha.TBL_SUBJENISUSAHA+"`.`"+PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_NOMOR]+"` "+date+"),0)) AS piutang\n" +
                            "	\n" +
                            "FROM `"+PstSubjenisusaha.TBL_SUBJENISUSAHA+"`";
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
                HashMap<String,String> dataPiutang = new HashMap();
                dataPiutang.put("namausaha", rs.getString(PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_NAMA]));
                dataPiutang.put("potensi", rs.getString("potensi"));
                dataPiutang.put("realisasi", rs.getString("realisasi"));
                dataPiutang.put("piutang", rs.getString("piutang"));
                lists.add(dataPiutang);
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
    
    //laporan Denda
    public static Vector listLaporanDendaPerJenis(int limitStart, int recordToGet, String whereClause, String order,String date) {
        Vector lists = new Vector();
        DBResultSet dbrs = null;
        try {
            String sql = "SELECT\n" +
                            "	`"+PstSubjenisusaha.TBL_SUBJENISUSAHA+"`.`"+PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_NAMA]+"`,\n" +
                            "	IFNULL((SELECT SUM(`"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_DENDA]+"`) \n" +
                            "		FROM `"+PstESPTPD.TBL_ESPTPD+"` \n" +
                            "           INNER JOIN `"+PstNamaBadan.TBL_NAMABADAN+"` \n" +
"                                           ON `"+PstNamaBadan.TBL_NAMABADAN+"`.`"+PstNamaBadan.fieldNames[PstNamaBadan.FLD_BADAN_ID]+"` = `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_ID_NAMA_BADAN]+"`"+
                            "		WHERE `"+PstNamaBadan.TBL_NAMABADAN+"`.`"+PstNamaBadan.fieldNames[PstNamaBadan.FLD_KODE_JENIS_USAHA]+"` = `"+PstSubjenisusaha.TBL_SUBJENISUSAHA+"`.`"+PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_NOMOR]+"` "+date+"),0) AS potensi,\n" +
                            "	IFNULL((SELECT SUM(`"+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"`.`"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_DENDA]+"`) \n" +
                            "		FROM `"+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"` \n" +
                            "			INNER JOIN `"+PstESPTPD.TBL_ESPTPD+"`\n" +
                            "				ON `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_ID_ESPTPD]+"` = `"+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"`.`"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_NOID]+"`\n" +
                            "                   INNER JOIN `"+PstNamaBadan.TBL_NAMABADAN+"` \n" +
"                                                       ON `"+PstNamaBadan.TBL_NAMABADAN+"`.`"+PstNamaBadan.fieldNames[PstNamaBadan.FLD_BADAN_ID]+"` = `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_ID_NAMA_BADAN]+"`"+
                            "		WHERE `"+PstNamaBadan.TBL_NAMABADAN+"`.`"+PstNamaBadan.fieldNames[PstNamaBadan.FLD_KODE_JENIS_USAHA]+"` = `"+PstSubjenisusaha.TBL_SUBJENISUSAHA+"`.`"+PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_NOMOR]+"` "+date+"),0)AS realisasi,\n" +
                            "	(IFNULL((SELECT SUM(`"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_DENDA]+"`) \n" +
                            "		FROM `"+PstESPTPD.TBL_ESPTPD+"` \n" +
                            "           INNER JOIN `"+PstNamaBadan.TBL_NAMABADAN+"` \n" +
"                                           ON `"+PstNamaBadan.TBL_NAMABADAN+"`.`"+PstNamaBadan.fieldNames[PstNamaBadan.FLD_BADAN_ID]+"` = `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_ID_NAMA_BADAN]+"`"+
                            "		WHERE `"+PstNamaBadan.TBL_NAMABADAN+"`.`"+PstNamaBadan.fieldNames[PstNamaBadan.FLD_KODE_JENIS_USAHA]+"` = `"+PstSubjenisusaha.TBL_SUBJENISUSAHA+"`.`"+PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_NOMOR]+"` "+date+"),0) -\n" +
                            "	IFNULL((SELECT SUM(`"+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"`.`"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_DENDA]+"`) \n" +
                            "		FROM `"+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"` \n" +
                            "			INNER JOIN `"+PstESPTPD.TBL_ESPTPD+"`\n" +
                            "				ON `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_ID_ESPTPD]+"` = `"+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"`.`"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_NOID]+"`\n" +
                            "                   INNER JOIN `"+PstNamaBadan.TBL_NAMABADAN+"` \n" +
"                                                       ON `"+PstNamaBadan.TBL_NAMABADAN+"`.`"+PstNamaBadan.fieldNames[PstNamaBadan.FLD_BADAN_ID]+"` = `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_ID_NAMA_BADAN]+"`"+
                            "		WHERE `"+PstNamaBadan.TBL_NAMABADAN+"`.`"+PstNamaBadan.fieldNames[PstNamaBadan.FLD_KODE_JENIS_USAHA]+"` = `"+PstSubjenisusaha.TBL_SUBJENISUSAHA+"`.`"+PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_NOMOR]+"` "+date+"),0)) AS piutang\n" +
                            "	\n" +
                            "FROM `"+PstSubjenisusaha.TBL_SUBJENISUSAHA+"`";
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
                HashMap<String,String> dataPiutang = new HashMap();
                dataPiutang.put("namausaha", rs.getString(PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_NAMA]));
                dataPiutang.put("potensi", rs.getString("potensi"));
                dataPiutang.put("realisasi", rs.getString("realisasi"));
                dataPiutang.put("piutang", rs.getString("piutang"));
                lists.add(dataPiutang);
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
    
    public static boolean checkOID(long entSubjenisusahaId) {
        DBResultSet dbrs = null;
        boolean result = false;
        try {
            String sql = "SELECT * FROM " + TBL_SUBJENISUSAHA + " WHERE "
                    + PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_NOMOR] + " = " + entSubjenisusahaId;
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
            String sql = "SELECT COUNT(" + PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_NOMOR] + ") FROM " + TBL_SUBJENISUSAHA;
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
                    Subjenisusaha entSubjenisusaha = (Subjenisusaha) list.get(ls);
                    if (oid == entSubjenisusaha.getOID()) {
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
