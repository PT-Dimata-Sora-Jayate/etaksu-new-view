/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.dimata.wpupload.entity.esptpd;

import com.dimata.dtaxintegration.entity.loghistory.PstLogHistoryTransaksi;
import com.dimata.dtaxintegration.entity.payment.PaymentPhrforOpenPhr;
import com.dimata.dtaxintegration.entity.payment.PstPaymentPhrforOpenPhr;
import com.dimata.iklan.entity.periode_rek.PstRekPeriode;
import com.dimata.qdep.db.DBException;
import com.dimata.qdep.db.DBHandler;
import com.dimata.qdep.db.DBResultSet;
import com.dimata.qdep.db.I_DBInterface;
import com.dimata.qdep.db.I_DBType;
import com.dimata.qdep.entity.Entity;
import com.dimata.qdep.entity.I_PersintentExc;
import com.dimata.util.Command;
import com.dimata.util.Formater;
import com.dimata.util.lang.I_Language;
import com.dimata.webclient.AppSetting;
import com.dimata.wpupload.entity.reklame.PstReklameKategori;
import com.dimata.wpupload.entity.reklame.PstReklamedenda;
import com.dimata.wpupload.entity.reklame.PstReklamepermohonan;
import com.dimata.wpupload.entity.wpnamabadan.PstJenisUsaha;
import com.dimata.wpupload.entity.wpnamabadan.PstNamaBadan;
import com.dimata.wpupload.entity.wpnamabadan.PstSubjenisusaha;
import com.dimata.wpupload.entity.wpuser.PstAppUserWP;
import com.dimata.wpupload.logoffice.log_office;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Vector;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/**
 *
 * @author Ardiadi 
 */
public class PstESPTPD extends DBHandler implements I_DBInterface, I_DBType, I_PersintentExc, I_Language {

    public static final String TBL_ESPTPD = AppSetting.NAMA_VIEW_ESPTPD;//"view_e_sptpd";
    public static final int FLD_NPWPD = 0;
    public static final int FLD_TGL_INPUT = 1;
    public static final int FLD_MASA_PAJAK = 2;
    public static final int FLD_TAHUN_PAJAK = 3;
    public static final int FLD_TGL_REKAM = 4;
    public static final int FLD_NIP_REKAM = 5;
    public static final int FLD_ID_REKAM = 6;
    public static final int FLD_TGL_UBAH = 7;
    public static final int FLD_NIP_UBAH = 8;
    public static final int FLD_ID_UBAH = 9;
    public static final int FLD_JUMLAH_OMZET = 10;
    public static final int FLD_TARIF = 11;
    public static final int FLD_JUMLAH_PAJAK = 12;
    public static final int FLD_SERVICE_TAX = 13;
    public static final int FLD_DENDA = 14;
    public static final int FLD_PENGURANGAN = 15;
    public static final int FLD_HARUS_DIBAYAR = 16;
    public static final int FLD_KETERANGAN = 17;
    public static final int FLD_KODE_PAJAK = 18;
    public static final int FLD_NO_REKENING = 19;
    public static final int FLD_NO_SUBREKENING = 20;
    public static final int FLD_KODE_LOKASI = 21;
    public static final int FLD_NO_SPTPD = 22;
    public static final int FLD_NO_SSPD = 23;
    public static final int FLD_STATUS_LAPOR = 24;
    public static final int FLD_STATUS_DOC = 25;
    public static final int FLD_ID_NAMA_BADAN = 26;
    public static final int FLD_TYPE_LAPORAN = 27;
    //KODE_ID_ESPTPD
    public static final int FLD_KODE_ID_ESPTPD = 28;
    public static final int FLD_JATUH_TEMPO = 29;
    public static final int FLD_TYPE_PAJAK = 30;
    //add 311019 2017.132
    public static final int FLD_NO_SKPD = 31;
    public static final int FLD_OID_ABT_KODE = 32;
    //add 170120 2017132
    public static final int FLD_TANGGAL_TERIMA = 33;
    public static final int FLD_NAMA_PENGIRIM = 34;

    public static String[] fieldNames = {
        "NPWPD",//1
        "TGL_INPUT",//2
        "MASA_PAJAK",//3
        "TAHUN_PAJAK",//4
        "TGL_REKAM",//5
        "NIP_REKAM",//6
        "ID_REKAM",//7
        "TGL_UBAH",//8
        "NIP_UBAH",//9
        "ID_UBAH",//10
        "JUMLAH_OMZET",//11
        "TARIF",//12
        "JUMLAH_PAJAK",//13
        "SERVICE_TAX",//14
        "DENDA",//15
        "PENGURANGAN",//16
        "HARUS_DIBAYAR",//17
        "KETERANGAN",//18
        "KODE_PAJAK",//19
        "NO_REKENING",//20
        "NO_SUBREKENING",//21
        "KODE_LOKASI",//22
        "NO_SPTPD",//23
        "NO_SSPD",//24
        "STATUS_LAPOR",//25
        "STATUS_DOC",//26
        "ID_NAMA_BADAN",//27
        "TYPE_LAPORAN",//28
        //
        "KODE_ID_ESPTPD",//29
        "JATUH_TEMPO",//30
        "TYPE_PAJAK",//31
        //add 311019 2017.132
        "NO_SKPD",//32
        "OID_ABT_KODE",//33
        //add 170120 2017132
        "TANGGAL_TERIMA",//34
        "NAMA_PENGIRIM"
    };

    public static int[] fieldTypes = {
        TYPE_STRING,
        TYPE_DATE,
        TYPE_STRING,
        TYPE_STRING,
        TYPE_DATE,
        TYPE_STRING,
        TYPE_STRING,
        TYPE_DATE,
        TYPE_STRING,
        TYPE_STRING,
        TYPE_STRING,
        TYPE_FLOAT,
        TYPE_FLOAT,
        TYPE_FLOAT,
        TYPE_FLOAT,
        TYPE_FLOAT,
        TYPE_FLOAT,
        TYPE_STRING,
        TYPE_STRING,
        TYPE_STRING,
        TYPE_STRING,
        TYPE_STRING,
        TYPE_STRING,
        TYPE_STRING,
        TYPE_INT,
        TYPE_INT,
        TYPE_LONG,
        TYPE_INT,
        //
        TYPE_INT,
        TYPE_DATE,
        TYPE_INT,
        //add 311019 2017.132
        TYPE_STRING,
        TYPE_LONG,
        //add 170120 2017
        TYPE_DATE,
        TYPE_STRING
    };

    public PstESPTPD() {
    }

    public PstESPTPD(int i) throws DBException {
        super(new PstESPTPD());
    }

    public PstESPTPD(String sOid) throws DBException {
        super(new PstESPTPD(0));
        if (!locate(sOid)) {
            throw new DBException(this, DBException.RECORD_NOT_FOUND);
        } else {
            return;
        }
    }

    public PstESPTPD(long lOid) throws DBException {
        super(new PstESPTPD(0));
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
        return new PstESPTPD().getClass().getName();
    }

    /**
     * get data tagihan
     * @param oid
     * @return
     * @throws DBException 
     */
    public static ESPTPD fetchExc(long oid) throws DBException {
        try {
            ESPTPD entESPTPD = new ESPTPD();
            PstESPTPD pstESPTPD = new PstESPTPD(oid);
            entESPTPD.setENPWPD(pstESPTPD.getString(FLD_NPWPD));
            entESPTPD.setETglInput(pstESPTPD.getDate(FLD_TGL_INPUT));
            entESPTPD.setEMasaPajak(pstESPTPD.getString(FLD_MASA_PAJAK));
            entESPTPD.setETahunPajak(pstESPTPD.getString(FLD_TAHUN_PAJAK));
            entESPTPD.setETglRekam(pstESPTPD.getDate(FLD_TGL_REKAM));
            entESPTPD.setENIPRekam(pstESPTPD.getString(FLD_NIP_REKAM));
            entESPTPD.setEIdRekam(pstESPTPD.getString(FLD_ID_REKAM));
            entESPTPD.setETglUbah(pstESPTPD.getDate(FLD_TGL_UBAH));
            entESPTPD.setENIPUbah(pstESPTPD.getString(FLD_NIP_UBAH));
            entESPTPD.setEIDUbah(pstESPTPD.getString(FLD_ID_UBAH));
            entESPTPD.setEJumlahOmzet(pstESPTPD.getString(FLD_JUMLAH_OMZET));
            entESPTPD.setETarif(pstESPTPD.getdouble(FLD_TARIF));
            entESPTPD.setEJumlahPajak(pstESPTPD.getdouble(FLD_JUMLAH_PAJAK));
            entESPTPD.setEServiceTax(pstESPTPD.getdouble(FLD_SERVICE_TAX));
            entESPTPD.setEDenda(pstESPTPD.getdouble(FLD_DENDA));
            entESPTPD.setEPengurangan(pstESPTPD.getdouble(FLD_PENGURANGAN));
            entESPTPD.setEHarusBayar(pstESPTPD.getdouble(FLD_HARUS_DIBAYAR));
            entESPTPD.setEKeterangan(pstESPTPD.getString(FLD_KETERANGAN));
            entESPTPD.setEKodePajak(pstESPTPD.getString(FLD_KODE_PAJAK));
            entESPTPD.setENoRekening(pstESPTPD.getString(FLD_NO_REKENING));
            entESPTPD.setENoSubrekening(pstESPTPD.getString(FLD_NO_SUBREKENING));
            entESPTPD.setEKodeLokasi(pstESPTPD.getString(FLD_KODE_LOKASI));
            entESPTPD.setENoSPTPD(pstESPTPD.getString(FLD_NO_SPTPD));
            entESPTPD.setENoSSPD(pstESPTPD.getString(FLD_NO_SSPD));
            entESPTPD.setStatusDoc(pstESPTPD.getInt(FLD_STATUS_DOC));
            entESPTPD.setStatusLapor(pstESPTPD.getInt(FLD_STATUS_LAPOR));
            entESPTPD.setIdNamaBadan(pstESPTPD.getLong(FLD_ID_NAMA_BADAN));
            entESPTPD.setTypeLaporan(pstESPTPD.getInt(FLD_TYPE_LAPORAN));
            //add 170120 2017132
            entESPTPD.setTanggal_terima(pstESPTPD.getDate(FLD_TANGGAL_TERIMA));
            entESPTPD.setNama_pengirim(pstESPTPD.getString(FLD_NAMA_PENGIRIM));
            entESPTPD.setNama_pengirim(pstESPTPD.getString(FLD_NO_SKPD));
            return entESPTPD;
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstESPTPD(0), DBException.UNKNOWN);
        }
    }

    public long fetchExc(Entity entity) throws Exception {
        ESPTPD entESPTPD = fetchExc(entity.getOID());
        entity = (Entity) entESPTPD;
        return entESPTPD.getOID();
    }

    public static synchronized long updateangsuran(ESPTPD entESPTPD, long id_badan) throws DBException {
        DBResultSet dbrs = null;
        int result = 1;
        try {
            String sql = "UPDATE "
                    + "`view_e_sptpd` "
                    + "INNER JOIN `view_simpatda_belum_bayar` "
                    + "SET `STATUS_DOC` = 2 "
                    + "WHERE `ID_NAMA_BADAN` = " + id_badan + " "
                    + "AND `view_simpatda_belum_bayar`.`kode_id` = `view_e_sptpd`.`KODE_ID_ESPTPD`";
            int Result = DBHandler.execUpdate(sql);

        } catch (Exception e) {
            result = 0;
        } finally {
            DBResultSet.close(dbrs);
        }
        return result;
    }

    /**
     * mengecek data tagihan
     * @param WhereClause
     * @return
     * @throws DBException 
     */
    public static synchronized boolean checkDatatagihan(String WhereClause) throws DBException {
        Vector lists = new Vector();
        DBResultSet dbrs = null;
        boolean status = false;
        try {
            String sql = "select\n"
                    + "`" + PstESPTPD.fieldNames[PstESPTPD.FLD_NPWPD] + "`,\n"
                    + "`" + PstESPTPD.fieldNames[PstESPTPD.FLD_MASA_PAJAK] + "`,\n"
                    + "`" + PstESPTPD.fieldNames[PstESPTPD.FLD_TAHUN_PAJAK] + "`\n"
                    + "from\n"
                    + "`" + PstESPTPD.TBL_ESPTPD + "`\n"
                    + "where\n" + WhereClause;
            dbrs = DBHandler.execQueryResult(sql);
            ResultSet rs = dbrs.getResultSet();
            while (rs.next()) {
                status = true;
            }
            rs.close();
            dbrs.closeConnection();
            //return lists;
        } catch (Exception e) {
            System.out.println(e);
        } finally {
            DBResultSet.close(dbrs);
        }
        return status;
    }

    //get pajak buy year 2017132
    public static synchronized Vector getTagihanByYear(String WhereClause) throws DBException {
        Vector lists = new Vector();
        DBResultSet dbrs = null;
        double tagihan = 0;
        try {
            String sql = "select\n"
                    + "`" + PstESPTPD.fieldNames[PstESPTPD.FLD_JUMLAH_OMZET] + "`, "
                    + "`" + PstESPTPD.fieldNames[PstESPTPD.FLD_SERVICE_TAX] + "` "
                    + "from\n"
                    + "`" + PstESPTPD.TBL_ESPTPD + "`\n"
                    + "where\n" + WhereClause;
            dbrs = DBHandler.execQueryResult(sql);
            ResultSet rs = dbrs.getResultSet();
            while (rs.next()) {
                HashMap<String, String> data = new HashMap<>();
                data.put("tagihan", rs.getString("" + fieldNames[FLD_JUMLAH_OMZET]));
                data.put("service", rs.getString("" + fieldNames[FLD_SERVICE_TAX]));
                lists.add(data);
            }
            rs.close();
            dbrs.closeConnection();
            //return lists;
        } catch (Exception e) {
            System.out.println(e);
        } finally {
            DBResultSet.close(dbrs);
        }
        return lists;
    }
    
    /**
     * mengubah status doc pada tagihan
     * @param whereClause
     * @return
     * @throws DBException 
     */
    public static synchronized long upStatusDocSkpdkb(String whereClause) throws DBException {
        DBResultSet dbrs = null;
        int result = 1;
        try {
            String sql = "update\n"
                    + "`" + PstESPTPD.TBL_ESPTPD + "`\n"
                    + "set\n"
                    + "`" + PstESPTPD.fieldNames[PstESPTPD.FLD_STATUS_DOC] + "` = 2 WHERE " + whereClause;
            result = DBHandler.execUpdate(sql);

        } catch (Exception e) {
            result = 0;
        } finally {
            DBResultSet.close(dbrs);
        }
        return result;
    }

    public static synchronized int setNomerSspd(String Nosspd, ESPTPD entEsptpd) throws DBException {
        DBResultSet dbrs = null;
        int result = 1;
        try {
            String sql = "UPDATE "
                    + "`view_e_sptpd` "
                    + "SET "
                    + "`view_e_sptpd`.`NO_SSPD` = '" + Nosspd + "'"
                    + "WHERE "
                    + "`view_e_sptpd`.`KODE_ID_ESPTPD` = " + entEsptpd.getOID() + "";
            int Result = DBHandler.execUpdate(sql);

        } catch (Exception e) {
            result = 0;
        } finally {
            DBResultSet.close(dbrs);
        }
        return result;
    }

    /**
     * update data tagihan
     * @param entESPTPD
     * @return
     * @throws DBException 
     */
    public static synchronized long updateExc(ESPTPD entESPTPD) throws DBException {
        try {
            if (entESPTPD.getOID() != 0) {
                PstESPTPD pstESPTPD = new PstESPTPD(entESPTPD.getOID());
                //pstESPTPD.setDate(FLD_TGL_INPUT, entESPTPD.getETglInput());
                //pstESPTPD.setString(FLD_MASA_PAJAK, entESPTPD.getEMasaPajak());
                //pstESPTPD.setString(FLD_TAHUN_PAJAK, entESPTPD.getETahunPajak());
                //pstESPTPD.setDate(FLD_TGL_REKAM, entESPTPD.getETglRekam());
                //pstESPTPD.setString(FLD_NIP_REKAM, entESPTPD.getENIPRekam());
                //pstESPTPD.setString(FLD_ID_REKAM, entESPTPD.getEIdRekam());
                pstESPTPD.setDate(FLD_TGL_UBAH, entESPTPD.getETglUbah());
                pstESPTPD.setString(FLD_NIP_UBAH, entESPTPD.getENIPUbah());
                pstESPTPD.setString(FLD_ID_UBAH, entESPTPD.getEIDUbah());
                pstESPTPD.setString(FLD_JUMLAH_OMZET, entESPTPD.getEJumlahOmzet());
                pstESPTPD.setDouble(FLD_TARIF, entESPTPD.getETarif());
                pstESPTPD.setDouble(FLD_JUMLAH_PAJAK, entESPTPD.getEJumlahPajak());
                pstESPTPD.setDouble(FLD_SERVICE_TAX, entESPTPD.getEServiceTax());
                pstESPTPD.setDouble(FLD_DENDA, entESPTPD.getEDenda());
                pstESPTPD.setDouble(FLD_PENGURANGAN, entESPTPD.getEPengurangan());
                pstESPTPD.setDouble(FLD_HARUS_DIBAYAR, entESPTPD.getEHarusBayar());
                pstESPTPD.setString(FLD_KETERANGAN, entESPTPD.getEKeterangan());
                pstESPTPD.setString(FLD_KODE_PAJAK, entESPTPD.getEKodePajak());
                pstESPTPD.setString(FLD_NO_REKENING, entESPTPD.getENoRekening());
                pstESPTPD.setString(FLD_NO_SUBREKENING, entESPTPD.getENoSubrekening());
                pstESPTPD.setString(FLD_KODE_LOKASI, entESPTPD.getEKodeLokasi());
                pstESPTPD.setString(FLD_NO_SPTPD, entESPTPD.getENoSPTPD());
                pstESPTPD.setString(FLD_NO_SSPD, entESPTPD.getENoSSPD());
                pstESPTPD.setInt(FLD_STATUS_DOC, entESPTPD.getStatusDoc());
                pstESPTPD.setInt(FLD_STATUS_LAPOR, entESPTPD.getStatusLapor());
                pstESPTPD.setLong(FLD_ID_NAMA_BADAN, entESPTPD.getIdNamaBadan());
                pstESPTPD.update();
                return entESPTPD.getOID();
            }
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstESPTPD(0), DBException.UNKNOWN);
        }
        return 0;
    }

    /**
     * update data
     * @param entESPTPD
     * @return
     * @throws DBException 
     */
    public static synchronized long updateExcCustom(ESPTPD entESPTPD) throws DBException {
        Connection connection = null;
        Statement statement = null;
        try {
            if (entESPTPD.getENPWPD().length() != 0) {

                connection = getConnection();
                statement = getStatement(connection);
                SimpleDateFormat simpledateformat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
                String SqlUpdate = ""
                        + "UPDATE " + TBL_ESPTPD + " SET "
                        + fieldNames[FLD_TGL_UBAH] + " = TO_DATE('" + simpledateformat.format(entESPTPD.getETglUbah()) + "', 'YYYY-MM-DD HH24:MI:SS'), "
                        + fieldNames[FLD_NIP_UBAH] + " = '" + entESPTPD.getENIPUbah() + "', "
                        + fieldNames[FLD_ID_UBAH] + " = '" + entESPTPD.getEIDUbah() + "', "
                        + fieldNames[FLD_JUMLAH_OMZET] + " = '" + entESPTPD.getEJumlahOmzet() + "', "
                        + fieldNames[FLD_TARIF] + " = '" + entESPTPD.getETarif() + "', "
                        + fieldNames[FLD_JUMLAH_PAJAK] + " = '" + entESPTPD.getEJumlahPajak() + "', "
                        + fieldNames[FLD_SERVICE_TAX] + " = '" + entESPTPD.getEServiceTax() + "', "
                        + fieldNames[FLD_HARUS_DIBAYAR] + " = '" + entESPTPD.getEHarusBayar() + "', "
                        + fieldNames[FLD_KETERANGAN] + " = '" + entESPTPD.getEKeterangan() + "', "
                        + fieldNames[FLD_KODE_PAJAK] + " = '" + entESPTPD.getEKodePajak() + "', "
                        + fieldNames[FLD_NO_REKENING] + " = '" + entESPTPD.getENoRekening() + "', "
                        + fieldNames[FLD_NO_SUBREKENING] + "= '" + entESPTPD.getENoSubrekening() + "', "
                        + fieldNames[FLD_KODE_LOKASI] + "= '" + entESPTPD.getEKodeLokasi() + "' "
                        + "WHERE " + fieldNames[FLD_NPWPD] + "= '" + entESPTPD.getENPWPD() + "' "
                        + "AND " + fieldNames[FLD_MASA_PAJAK] + "= '" + entESPTPD.getEMasaPajak() + "' "
                        + "AND " + fieldNames[FLD_TAHUN_PAJAK] + "= '" + entESPTPD.getETahunPajak() + "'";
                statement.executeUpdate(SqlUpdate);
            }
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstESPTPD(0), DBException.UNKNOWN);
        }finally {
            DBHandler.closeConnection(connection);
        }
        return 0;
    }

    public static synchronized long updateStatusDoc(ESPTPD entESPTPD) throws DBException {
        Connection connection = null;
        Statement statement = null;
        try {
            if (entESPTPD.getENPWPD().length() != 0) {

                connection = getConnection();
                statement = getStatement(connection);
                SimpleDateFormat simpledateformat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
                String SqlUpdate = ""
                        + "UPDATE " + TBL_ESPTPD + " SET "
                        + fieldNames[FLD_STATUS_DOC] + "='" + entESPTPD.getStatusDoc() + "'"
                        + " WHERE " + fieldNames[FLD_NPWPD] + "= '" + entESPTPD.getENPWPD() + "' "
                        + "AND " + fieldNames[FLD_MASA_PAJAK] + "= '" + entESPTPD.getEMasaPajak() + "' "
                        + "AND " + fieldNames[FLD_TAHUN_PAJAK] + "= '" + entESPTPD.getETahunPajak() + "'"
                        + "AND KODE_ID_ESPTPD= '" + entESPTPD.getOID() + "'";
                statement.executeUpdate(SqlUpdate);
            }
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstESPTPD(0), DBException.UNKNOWN);
        }finally {
            DBHandler.closeConnection(connection);
        }
        return 0;
    }

    public static long updatedenda(ESPTPD entESPTPD, String user, String userid) throws DBException {
        DBResultSet dbrs = null;
        try {
            if (entESPTPD.getENPWPD().length() != 0) {
//                Connection connection = null;
//                Statement statement = null;
//                connection = getConnection();
//                statement = getStatement(connection);
                SimpleDateFormat simpledateformat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
                String SqlUpdate = "";
                SqlUpdate = ""
                        + "UPDATE view_e_sptpd SET "
                        + fieldNames[FLD_DENDA] + "= " + entESPTPD.getEDenda() + ","
                        + fieldNames[FLD_HARUS_DIBAYAR] + "= " + entESPTPD.getEHarusBayar() + " "
                        + " WHERE "
                        + "KODE_ID_ESPTPD= " + entESPTPD.getOID() + " ";

                try {
                    DBHandler.execUpdate(SqlUpdate);

                } catch (Exception e) {

                }
                String ditail = "Denda : " + entESPTPD.getEDenda() + " |Harus Bayar : " + entESPTPD.getEHarusBayar() + " ";
                String urlaction = "http://localhost:8080/dTaxintegration/phrbackoffice/wp-hitungdenda.jsp&command=80&username=" + user + "&userid=" + userid + "";
                log_office logSysHistory = new log_office();
                logSysHistory.updatetLog(entESPTPD.getOID(), ditail, TBL_ESPTPD, user, urlaction, Long.parseLong(userid));

//                statement.close();
//                connection.close();
            }
        } catch (Exception e) {
            System.out.println("Exc in getListAP >>> " + e.toString());
        } finally {
            DBResultSet.close(dbrs);
        }
        return 0;
    }

    //update laporan  esptpd
    public static synchronized long updatemasapajak(ESPTPD entESPTPD, String user, String userid) throws DBException {
        Connection connection = null;
        Statement statement = null;
        try {
            if (entESPTPD.getENPWPD().length() != 0) {
                String dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(entESPTPD.getETglInput());
                String jatuhtempo = new SimpleDateFormat("yyyy-MM-dd").format(entESPTPD.getJatuh_tempo());
                connection = getConnection();
                statement = getStatement(connection);
                SimpleDateFormat simpledateformat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
                String SqlUpdate = ""
                        + "UPDATE view_e_sptpd SET "
                        + fieldNames[FLD_MASA_PAJAK] + "= '" + entESPTPD.getEMasaPajak() + "',"
                        + fieldNames[FLD_TAHUN_PAJAK] + "= '" + entESPTPD.getETahunPajak() + "', "
                        + fieldNames[FLD_TGL_INPUT] + "= '" + dateFormat + "', "
                        + fieldNames[FLD_JUMLAH_OMZET] + "= " + entESPTPD.getEJumlahOmzet() + ", "
                        + fieldNames[FLD_SERVICE_TAX] + "= " + entESPTPD.geteJumlahService() + ", "
                        + fieldNames[FLD_JUMLAH_PAJAK] + "= " + entESPTPD.getEJumlahPajak() + ", "
                        + fieldNames[FLD_DENDA] + "= " + entESPTPD.getEDenda() + ", "
                        + fieldNames[FLD_NO_SKPD] + "= '" + entESPTPD.geteNoSktpd() + "', "
                        + fieldNames[FLD_NO_SPTPD] + "= '" + entESPTPD.getENoSPTPD() + "', "
                        + fieldNames[FLD_JATUH_TEMPO] + "= '" + jatuhtempo + "', "
                        + fieldNames[FLD_HARUS_DIBAYAR] + "= " + entESPTPD.getEHarusBayar() + " "
                        + " WHERE "
                        + "KODE_ID_ESPTPD= " + entESPTPD.getOID() + " ";
                statement.executeUpdate(SqlUpdate);
            }
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstESPTPD(0), DBException.UNKNOWN);
        }finally {
            DBHandler.closeConnection(connection);
        }
        return 0;
    }

    //update laporan payment
    public static synchronized long updateLaporanPayment(PaymentPhrforOpenPhr laporanPayment, String user, String userid) throws DBException {
        String dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(laporanPayment.getTglTransaksi());
        Connection connection = null;
        Statement statement = null;
        try {
            if (String.valueOf(laporanPayment.getOID()).length() != 0) {
                connection = getConnection();
                statement = getStatement(connection);
                String SqlUpdate = ""
                        + "UPDATE `" + PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR + "` SET\n"
                        + "`" + PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR + "`.`" + PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_BULAN] + "` = '" + laporanPayment.getBulan() + "',\n"
                        + "`" + PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR + "`.`" + PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_TAHUN] + "` = '" + laporanPayment.getTahun() + "',\n"
                        + "`" + PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR + "`.`" + PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_TAGIHAN] + "` = " + laporanPayment.getTagihan() + " ,\n"
                        + "`" + PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR + "`.`" + PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_POKOK] + "` = " + laporanPayment.getPokok() + " ,\n"
                        + "`" + PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR + "`.`" + PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_DENDA] + "` = " + laporanPayment.getDenda() + " ,\n"
                        + "`" + PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR + "`.`" + PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_TGLTRANSAKSI] + "` = '" + dateFormat + "' \n"
                        + "WHERE\n"
                        + "`" + PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR + "`.`" + PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_NOID] + "` = '" + laporanPayment.getOID() + "'";
                statement.executeUpdate(SqlUpdate);
            }
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstESPTPD(0), DBException.UNKNOWN);
        }finally {
            DBHandler.closeConnection(connection);
        }
        return 0;
    }

    //update laporan payment
    //hanya tanggal bayar
    public static synchronized long updatePayTglTx(PaymentPhrforOpenPhr laporanPayment, String user, String userid) throws DBException {
        String dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(laporanPayment.getTglTransaksi());
        Connection connection = null;
        Statement statement = null;
        try {
            if (String.valueOf(laporanPayment.getOID()).length() != 0) {
                connection = getConnection();
                statement = getStatement(connection);
                String SqlUpdate = ""
                        + "UPDATE `" + PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR + "` SET\n"
                        + "`" + PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR + "`.`" + PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_TGLTRANSAKSI] + "` = '" + dateFormat + "' \n"
                        + "WHERE\n"
                        + "`" + PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR + "`.`" + PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_NOID] + "` = '" + laporanPayment.getOID() + "'";
                statement.executeUpdate(SqlUpdate);
            }
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstESPTPD(0), DBException.UNKNOWN);
        }finally {
            DBHandler.closeConnection(connection);
        }
        return 0;
    }

    public long updateExc(Entity entity) throws Exception {
        return updateExc((ESPTPD) entity);
    }

    public static synchronized long deleteExc(long oid) throws DBException {
        try {
            PstESPTPD pstESPTPD = new PstESPTPD(oid);
            pstESPTPD.delete();
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstESPTPD(0), DBException.UNKNOWN);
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
     * menambah tagihan pada db
     * @param entESPTPD
     * @param jmlhangsur
     * @return
     * @throws DBException 
     */
    public static synchronized long insertExc(ESPTPD entESPTPD, int jmlhangsur) throws DBException {
        try {
            PstESPTPD pstESPTPD = new PstESPTPD(0);
            pstESPTPD.setLong(FLD_KODE_ID_ESPTPD, entESPTPD.geteOid());
            pstESPTPD.setString(FLD_NPWPD, entESPTPD.getENPWPD());
            pstESPTPD.setDate(FLD_TGL_INPUT, entESPTPD.getETglInput());
            pstESPTPD.setString(FLD_MASA_PAJAK, entESPTPD.getEMasaPajak());
            pstESPTPD.setString(FLD_TAHUN_PAJAK, entESPTPD.getETahunPajak());
            pstESPTPD.setDate(FLD_TGL_REKAM, entESPTPD.getETglRekam());
            pstESPTPD.setString(FLD_NIP_REKAM, entESPTPD.getENIPRekam());
            pstESPTPD.setString(FLD_ID_REKAM, entESPTPD.getEIdRekam());
            pstESPTPD.setDate(FLD_TGL_UBAH, entESPTPD.getETglUbah());
            pstESPTPD.setString(FLD_NIP_UBAH, entESPTPD.getENIPUbah());
            pstESPTPD.setString(FLD_ID_UBAH, entESPTPD.getEIDUbah());
            pstESPTPD.setString(FLD_JUMLAH_OMZET, entESPTPD.getEJumlahOmzet());//hilangkan koma
            pstESPTPD.setDouble(FLD_TARIF, entESPTPD.getETarif());
            pstESPTPD.setDouble(FLD_JUMLAH_PAJAK, entESPTPD.getEJumlahPajak());
            pstESPTPD.setDouble(FLD_SERVICE_TAX, entESPTPD.getEServiceTax());
            pstESPTPD.setDouble(FLD_DENDA, entESPTPD.getEDenda());
            pstESPTPD.setDouble(FLD_PENGURANGAN, entESPTPD.getEPengurangan());
            pstESPTPD.setDouble(FLD_HARUS_DIBAYAR, entESPTPD.getEHarusBayar());
            pstESPTPD.setString(FLD_KETERANGAN, entESPTPD.getEKeterangan());
            pstESPTPD.setString(FLD_KODE_PAJAK, entESPTPD.getEKodePajak());
            pstESPTPD.setString(FLD_NO_REKENING, entESPTPD.getENoRekening());
            pstESPTPD.setString(FLD_NO_SUBREKENING, entESPTPD.getENoSubrekening());
            pstESPTPD.setString(FLD_KODE_LOKASI, entESPTPD.getEKodeLokasi());
            pstESPTPD.setString(FLD_NO_SPTPD, entESPTPD.getENoSPTPD());
            pstESPTPD.setString(FLD_NO_SSPD, entESPTPD.getENoSSPD());
            pstESPTPD.setInt(FLD_STATUS_DOC, entESPTPD.getStatusDoc());
            pstESPTPD.setInt(FLD_STATUS_LAPOR, entESPTPD.getStatusLapor());
            pstESPTPD.setLong(FLD_ID_NAMA_BADAN, entESPTPD.getIdNamaBadan());
            pstESPTPD.setInt(FLD_TYPE_LAPORAN, entESPTPD.getTypeLaporan());
            pstESPTPD.setDate(FLD_JATUH_TEMPO, entESPTPD.getJatuh_tempo());
            pstESPTPD.setInt(FLD_TYPE_PAJAK, entESPTPD.getTypePajak());
            pstESPTPD.setString(FLD_NO_SKPD, entESPTPD.geteNoSktpd());
            pstESPTPD.setLong(FLD_OID_ABT_KODE, entESPTPD.geteKodeAbt());
            //add 170120 2017132
            pstESPTPD.setDate(FLD_TANGGAL_TERIMA, entESPTPD.getTanggal_terima());
            pstESPTPD.setString(FLD_NAMA_PENGIRIM, entESPTPD.getNama_pengirim());

            pstESPTPD.insert();
            if (jmlhangsur != 0) {
                entESPTPD.setOID(0);
            } else {
                entESPTPD.setOID(pstESPTPD.getlong(FLD_KODE_ID_ESPTPD));
            }
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstESPTPD(0), DBException.UNKNOWN);
        }
        return entESPTPD.getOID();
    }

    public long insertExc(Entity entity) throws Exception {
        return insertExc((ESPTPD) entity);
    }

    public static void resultToObject(ResultSet rs, ESPTPD entESPTPD) {
        try {
            entESPTPD.setENPWPD(rs.getString(PstESPTPD.fieldNames[PstESPTPD.FLD_NPWPD]));
            entESPTPD.setETglInput(rs.getDate(PstESPTPD.fieldNames[PstESPTPD.FLD_TGL_INPUT]));
            entESPTPD.setEMasaPajak(rs.getString(PstESPTPD.fieldNames[PstESPTPD.FLD_MASA_PAJAK]));
            entESPTPD.setETahunPajak(rs.getString(PstESPTPD.fieldNames[PstESPTPD.FLD_TAHUN_PAJAK]));
            entESPTPD.setETglRekam(rs.getDate(PstESPTPD.fieldNames[PstESPTPD.FLD_TGL_REKAM]));
            entESPTPD.setENIPRekam(rs.getString(PstESPTPD.fieldNames[PstESPTPD.FLD_NIP_REKAM]));
            entESPTPD.setEIdRekam(rs.getString(PstESPTPD.fieldNames[PstESPTPD.FLD_ID_REKAM]));
            entESPTPD.setETglUbah(rs.getDate(PstESPTPD.fieldNames[PstESPTPD.FLD_TGL_UBAH]));
            entESPTPD.setENIPUbah(rs.getString(PstESPTPD.fieldNames[PstESPTPD.FLD_NIP_UBAH]));
            entESPTPD.setEIDUbah(rs.getString(PstESPTPD.fieldNames[PstESPTPD.FLD_ID_UBAH]));
            entESPTPD.setEJumlahOmzet(rs.getString(PstESPTPD.fieldNames[PstESPTPD.FLD_JUMLAH_OMZET]));
            entESPTPD.setETarif(rs.getDouble(PstESPTPD.fieldNames[PstESPTPD.FLD_TARIF]));
            entESPTPD.setEJumlahPajak(rs.getDouble(PstESPTPD.fieldNames[PstESPTPD.FLD_JUMLAH_PAJAK]));
            entESPTPD.setEServiceTax(rs.getDouble(PstESPTPD.fieldNames[PstESPTPD.FLD_SERVICE_TAX]));
            entESPTPD.setEDenda(rs.getDouble(PstESPTPD.fieldNames[PstESPTPD.FLD_DENDA]));
            entESPTPD.setEPengurangan(rs.getDouble(PstESPTPD.fieldNames[PstESPTPD.FLD_PENGURANGAN]));
            entESPTPD.setEHarusBayar(rs.getDouble(PstESPTPD.fieldNames[PstESPTPD.FLD_HARUS_DIBAYAR]));
            entESPTPD.setEKeterangan(rs.getString(PstESPTPD.fieldNames[PstESPTPD.FLD_KETERANGAN]));
            entESPTPD.setEKodePajak(rs.getString(PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_PAJAK]));
            entESPTPD.setENoRekening(rs.getString(PstESPTPD.fieldNames[PstESPTPD.FLD_NO_REKENING]));
            entESPTPD.setENoSubrekening(rs.getString(PstESPTPD.fieldNames[PstESPTPD.FLD_NO_SUBREKENING]));
            entESPTPD.setEKodeLokasi(rs.getString(PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_LOKASI]));
            entESPTPD.setENoSPTPD(rs.getString(PstESPTPD.fieldNames[PstESPTPD.FLD_NO_SPTPD]));
            entESPTPD.setENoSSPD(rs.getString(PstESPTPD.fieldNames[PstESPTPD.FLD_NO_SSPD]));
            entESPTPD.seteNoSktpd(rs.getString(PstESPTPD.fieldNames[PstESPTPD.FLD_NO_SKPD]));
            entESPTPD.setStatusDoc(rs.getInt(PstESPTPD.fieldNames[PstESPTPD.FLD_STATUS_DOC]));
            entESPTPD.setStatusLapor(rs.getInt(PstESPTPD.fieldNames[PstESPTPD.FLD_STATUS_LAPOR]));
            entESPTPD.setIdNamaBadan(rs.getLong(PstESPTPD.fieldNames[PstESPTPD.FLD_ID_NAMA_BADAN]));
            entESPTPD.setTypeLaporan(rs.getInt(PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_LAPORAN]));
            entESPTPD.seteOid(rs.getInt(PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_ID_ESPTPD]));
            entESPTPD.setTypePajak(rs.getInt(PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_PAJAK]));
            //add 170102 2017132
            entESPTPD.setTanggal_terima(rs.getDate(PstESPTPD.fieldNames[PstESPTPD.FLD_TANGGAL_TERIMA]));
            entESPTPD.setJatuh_tempo(rs.getDate(PstESPTPD.fieldNames[PstESPTPD.FLD_JATUH_TEMPO]));
            entESPTPD.setNama_pengirim(rs.getString(PstESPTPD.fieldNames[PstESPTPD.FLD_NAMA_PENGIRIM]));
            entESPTPD.seteKodeAbt(rs.getLong(PstESPTPD.fieldNames[PstESPTPD.FLD_OID_ABT_KODE]));
        } catch (Exception e) {
        }
    }

    public static void rtoPiutangBunga(ResultSet rs, ESPTPD entESPTPD) {
        try {
            entESPTPD.setEHarusBayar(rs.getDouble("total"));
        } catch (Exception e) {
        }
    }

    public static void resultToObjectOid(ResultSet rs, ESPTPD entESPTPD) {
        try {

            entESPTPD.seteOid(rs.getLong(PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_ID_ESPTPD]));
        } catch (Exception e) {
        }
    }

    public static void resultToObjectNoSkpd(ResultSet rs, ESPTPD entESPTPD) {
        try {
            entESPTPD.setENoSPTPD(rs.getString(PstESPTPD.fieldNames[PstESPTPD.FLD_NO_SPTPD]));
            entESPTPD.seteNoSktpd(rs.getString(PstESPTPD.fieldNames[PstESPTPD.FLD_NO_SKPD]));
            entESPTPD.seteOid(rs.getLong(PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_ID_ESPTPD]));
        } catch (Exception e) {
        }
    }

    public static void resultToObjectJoin(ResultSet rs, ESPTPD entESPTPD) {
        try {

            entESPTPD.setEMasaPajak(rs.getString(PstESPTPD.fieldNames[PstESPTPD.FLD_MASA_PAJAK]));
            entESPTPD.setETahunPajak(rs.getString(PstESPTPD.fieldNames[PstESPTPD.FLD_TAHUN_PAJAK]));
            entESPTPD.setETglRekam(rs.getDate(PstESPTPD.fieldNames[PstESPTPD.FLD_TGL_REKAM]));
            entESPTPD.setEIdRekam(rs.getString(PstESPTPD.fieldNames[PstESPTPD.FLD_ID_REKAM]));
            entESPTPD.setEJumlahOmzet(rs.getString(PstESPTPD.fieldNames[PstESPTPD.FLD_JUMLAH_OMZET]));
            entESPTPD.setETarif(rs.getDouble(PstESPTPD.fieldNames[PstESPTPD.FLD_TARIF]));
            entESPTPD.setEJumlahPajak(rs.getDouble(PstESPTPD.fieldNames[PstESPTPD.FLD_JUMLAH_PAJAK]));
            entESPTPD.setEServiceTax(rs.getDouble(PstESPTPD.fieldNames[PstESPTPD.FLD_SERVICE_TAX]));
            entESPTPD.setEHarusBayar(rs.getDouble(PstESPTPD.fieldNames[PstESPTPD.FLD_HARUS_DIBAYAR]));
            entESPTPD.setENoRekening(rs.getString(PstESPTPD.fieldNames[PstESPTPD.FLD_NO_REKENING]));
            entESPTPD.setEKodeLokasi(rs.getString(PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_LOKASI]));
            entESPTPD.setENoSPTPD(rs.getString(PstESPTPD.fieldNames[PstESPTPD.FLD_NO_SPTPD]));
            entESPTPD.setEKeterangan(rs.getString(PstESPTPD.fieldNames[PstESPTPD.FLD_KETERANGAN]));
            entESPTPD.setENPWPD(rs.getString(PstESPTPD.fieldNames[PstESPTPD.FLD_NPWPD]));
            entESPTPD.setENIPRekam(rs.getString(PstESPTPD.fieldNames[PstESPTPD.FLD_NIP_REKAM]));
            entESPTPD.setEIdRekam(rs.getString(PstESPTPD.fieldNames[PstESPTPD.FLD_ID_REKAM]));
            entESPTPD.setEKodePajak(rs.getString(PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_PAJAK]));
            entESPTPD.setENoSubrekening(rs.getString(PstESPTPD.fieldNames[PstESPTPD.FLD_NO_SUBREKENING]));
        } catch (Exception e) {
        }
    }

    public static void resultPembayaran(ResultSet rs, ESPTPD entESPTPD) {
        try {
            entESPTPD.setEHarusBayar(rs.getDouble(PstViewSudahBayar.fieldNames[PstViewSudahBayar.FLD_TAGIHAN]));
            entESPTPD.setENPWPD(rs.getString(PstNamaBadan.fieldNames[PstNamaBadan.FLD_NPWPD]));
            entESPTPD.setNamaBadan(rs.getString(PstNamaBadan.fieldNames[PstNamaBadan.FLD_NAMA_BADAN]));
        } catch (Exception e) {
        }
    }

    public static void resultDataRealisai(ResultSet rs, ESPTPD entESPTPD) {
        try {
            entESPTPD.setIdNamaBadan(rs.getLong(PstESPTPD.fieldNames[PstESPTPD.FLD_ID_NAMA_BADAN]));
        } catch (Exception e) {
        }
    }

    public static void rtoBunga(ResultSet rs, CountBunga entCountBunga) {
        try {
            entCountBunga.setPiutangPsptpdHot(rs.getDouble("PsptpdHot"));
            entCountBunga.setPiutangPsptpdRes(rs.getDouble("PsptpdRes"));
            entCountBunga.setPiutangRampungHot(rs.getDouble("RampungHot"));
            entCountBunga.setPiutangRampungRes(rs.getDouble("RampungRes"));
            entCountBunga.setPiutangOffiHot(rs.getDouble("OffiHot"));
            entCountBunga.setPiutangOffiRes(rs.getDouble("OffiRes"));
            entCountBunga.setPiutangDendaHot(rs.getDouble("DendaHot"));
            entCountBunga.setPiutangDendaRes(rs.getDouble("DendaRes"));

        } catch (Exception e) {
        }
    }

    public static void rtoPokok(ResultSet rs, CountBunga entCountBunga) {
        try {
            entCountBunga.setPiutangPsptpdHot(rs.getDouble("PsptpdHot"));
            entCountBunga.setPiutangPsptpdRes(rs.getDouble("PsptpdRes"));
            entCountBunga.setPiutangRampungHot(rs.getDouble("RampungHot"));
            entCountBunga.setPiutangRampungRes(rs.getDouble("RampungRes"));
            entCountBunga.setPiutangOffiHot(rs.getDouble("OffiHot"));
            entCountBunga.setPiutangOffiRes(rs.getDouble("OffiRes"));

        } catch (Exception e) {
        }
    }

    public static Vector listAll() {
        return list(0, 500, "", "");
    }

    //sudah bayar
    public static double PembayaranTbpiutang(String Periode, String Jenis, String Kategori, long oidJenis, long oidBadan, String Bulan, String WhClause) {
        Vector lists = new Vector();
        DBResultSet dbrs = null;
        double result = 0;
        String WcPeriode = Periode + "-01-01";
        String Wcjenis = "";
        String Wckategori = "";
        String WcOidJenis = "";
        String WcIdbadan = "";
        String WhClauseTime = "";
        if (WhClause.equals("20")) {
            WhClauseTime = "(`integrasi_pembayaran_phr_bank`.`TGL_TX` between '" + WcPeriode + "' and now())";
        } else if (WhClause.equals("30")) {
            WhClauseTime = "`integrasi_pembayaran_phr_bank`.`TGL_TX` like '%" + Periode + "-" + Bulan + "%'";
        } else if (WhClause.equals("40")) {
            WhClauseTime = "(`integrasi_pembayaran_phr_bank`.`TGL_TX` between '" + WcPeriode + "' and '" + Periode + "-" + Bulan + "-31')";
        }
        if (Jenis != "") {
            Wcjenis = " AND `tb_usaha`.`kd1` =" + Jenis;
        }
        if (Kategori != "") {
            Wckategori = " AND `view_e_sptpd`.`TYPE_PAJAK`=" + Kategori;
        }
        if (oidJenis != 0) {
            WcOidJenis = "AND `view_e_sptpd`.`KODE_PAJAK` =" + oidJenis;
        }
        if (oidBadan != 0) {
            WcIdbadan = " AND `view_nama_badan`.`BADAN_ID`=" + oidBadan;
        }
        try {
            String sql = ""
                    + "SELECT "
                    + "SUM(`TAGIHAN`) AS HarusBayar "
                    + //                    "`view_nama_badan`.`NPWPD`,\n" +
                    //                    "`view_nama_badan`.`NAMA_BADAN`,\n" +
                    //                    "`integrasi_pembayaran_phr_bank`.`TAGIHAN` \n" +
                    "FROM \n"
                    + "`view_e_sptpd`\n"
                    + "INNER JOIN\n"
                    + "`integrasi_pembayaran_phr_bank`\n"
                    + "ON \n"
                    + "`view_e_sptpd`.`KODE_ID_ESPTPD` = `integrasi_pembayaran_phr_bank`.`NO_ID`\n"
                    + "INNER JOIN\n"
                    + "`tb_usaha`\n"
                    + "ON\n"
                    + "`tb_usaha`.`nomor` = `view_e_sptpd`.`KODE_PAJAK`\n"
                    + "INNER JOIN\n"
                    + "`view_nama_badan`\n"
                    + "ON\n"
                    + "`view_e_sptpd`.`ID_NAMA_BADAN`=`view_nama_badan`.`BADAN_ID`\n"
                    + "WHERE\n"
                    + WhClauseTime + " " + Wcjenis + " " + Wckategori + " " + WcOidJenis + " " + WcIdbadan;
            dbrs = DBHandler.execQueryResult(sql);
            ResultSet rs = dbrs.getResultSet();
            while (rs.next()) {
//                ESPTPD entESPTPD = new ESPTPD();
//                resultPembayaran(rs, entESPTPD);
//                lists.add(entESPTPD);
                result = rs.getDouble("HarusBayar");
            }
            rs.close();
            dbrs.closeConnection();
            //return lists;
        } catch (Exception e) {
            System.out.println(e);
        } finally {
            DBResultSet.close(dbrs);
        }
        return result;
    }

    //get data view_simpatda
    //sudah bayar
    public static HashMap listFromViewSipatdata(String WhClause) {
        DBResultSet dbrs = null;
        double result = 0;
        HashMap<String, String> dataViewSimpatdata = new HashMap<String, String>();
        try {
            String sql = "SELECT \n"
                    + "`view_simpatda`.`npwpd`,\n"
                    + "`view_simpatda`.`bulan`,\n"
                    + "`view_simpatda`.`tahun`,\n"
                    + "`view_simpatda`.`jenis_usaha`\n"
                    + "FROM\n"
                    + "`view_simpatda` \n"
                    + "WHERE `view_simpatda`.`kode_id` = " + WhClause + "";
            dbrs = DBHandler.execQueryResult(sql);
            ResultSet rs = dbrs.getResultSet();
            while (rs.next()) {
                dataViewSimpatdata.put("npwpd", rs.getString("npwpd"));
                dataViewSimpatdata.put("bulan", rs.getString("bulan"));
                dataViewSimpatdata.put("tahun", rs.getString("tahun"));
                dataViewSimpatdata.put("jenis_usaha", rs.getString("jenis_usaha"));
            }
            rs.close();
            dbrs.closeConnection();
        } catch (Exception e) {
            System.out.println(e);
        } finally {
            DBResultSet.close(dbrs);
        }
        return dataViewSimpatdata;
    }

    //realisasi
    public static double DataRealisaiPiutang(String Periode, String Jenis, String Kategori, long oidJenis, long oidBadan, String Bulan, String WhClause) {
        Vector lists = new Vector();
        DBResultSet dbrs = null;
        double result = 0;
        String WcPeriode = Periode + "-01-01";
        String Wcjenis = "";
        String Wckategori = "";
        String WcOidJenis = "";
        String WcIdbadan = "";
        String WhClauseTime = "";
        if (WhClause.equals("20")) {
            WhClauseTime = "(`TGL_INPUT` between '" + WcPeriode + "' and now())";
        } else if (WhClause.equals("30")) {
            WhClauseTime = "`TGL_INPUT` like '%" + Periode + "-" + Bulan + "%'";
        } else if (WhClause.equals("40")) {
            WhClauseTime = "(`TGL_INPUT` between '" + WcPeriode + "' and '" + Periode + "-" + Bulan + "-31')";
        }

        if (Jenis != "") {
            Wcjenis = " AND `tb_usaha`.`kd1` =" + Jenis;
        }
        if (Kategori != "") {
            Wckategori = " AND `view_e_sptpd`.`TYPE_PAJAK`=" + Kategori;
        }
        if (oidJenis != 0) {
            WcOidJenis = "AND `view_e_sptpd`.`KODE_PAJAK` =" + oidJenis;
        }
        if (oidBadan != 0) {
            WcIdbadan = " AND `view_nama_badan`.`BADAN_ID`=" + oidBadan;
        }
        try {
            String sql = ""
                    + "SELECT "
                    + //                    + "`view_nama_badan`.`NPWPD`,\n" +
                    //                    "`view_nama_badan`.`NAMA_BADAN`,\n" +
                    "SUM(`view_e_sptpd`.`HARUS_DIBAYAR`) AS HarusBayar "
                    + "FROM \n"
                    + "`view_e_sptpd`\n"
                    + "INNER JOIN\n"
                    + "`tb_usaha`\n"
                    + "ON\n"
                    + "`tb_usaha`.`nomor` = `view_e_sptpd`.`KODE_PAJAK`\n"
                    + "INNER JOIN\n"
                    + "`view_nama_badan`\n"
                    + "ON\n"
                    + "`view_e_sptpd`.`ID_NAMA_BADAN`=`view_nama_badan`.`BADAN_ID`\n"
                    + "WHERE\n"
                    + WhClauseTime + " " + "" + Wcjenis + " " + Wckategori + " " + WcOidJenis + " " + WcIdbadan;
            dbrs = DBHandler.execQueryResult(sql);
            ResultSet rs = dbrs.getResultSet();
            while (rs.next()) {
//                ESPTPD entESPTPD = new ESPTPD();
//                resultDataRealisai(rs, entESPTPD);
//                lists.add(entESPTPD);
                result = rs.getDouble("HarusBayar");
            }
            rs.close();
            dbrs.closeConnection();
            //return lists;
        } catch (Exception e) {
            System.out.println(e);
        } finally {
            DBResultSet.close(dbrs);
        }
        return result;
    }

    //datarealisai
    public static Vector DataRealisai(String Periode, String Jenis, String Kategori, long oidJenis, long oidBadan) {
        Vector lists = new Vector();
        DBResultSet dbrs = null;
        double result = 0;
        String WcPeriode = Periode + "-01-01";
        String Wcjenis = "";
        String Wckategori = "";
        String WcOidJenis = "";
        String WcIdbadan = "";
        if (Jenis != "") {
            Wcjenis = " AND `tb_usaha`.`kd1` =" + Jenis;
        }
        if (Kategori != "") {
            Wckategori = " AND `view_e_sptpd`.`TYPE_PAJAK`=" + Kategori;
        }
        if (oidJenis != 0) {
            WcOidJenis = "AND `view_e_sptpd`.`KODE_PAJAK` =" + oidJenis;
        }
        if (oidBadan != 0) {
            WcIdbadan = " AND `view_nama_badan`.`BADAN_ID`=" + oidBadan;
        }
        try {
            String sql = ""
                    + "SELECT "
                    //                    + "`view_nama_badan`.`NPWPD`,\n" +
                    //                    "`view_nama_badan`.`NAMA_BADAN`,\n" +
                    //                    "`view_e_sptpd`.`HARUS_DIBAYAR`"
                    + "DISTINCT (`view_e_sptpd`.`ID_NAMA_BADAN`)"
                    + "FROM \n"
                    + "`view_e_sptpd`\n"
                    + "INNER JOIN\n"
                    + "`tb_usaha`\n"
                    + "ON\n"
                    + "`tb_usaha`.`nomor` = `view_e_sptpd`.`KODE_PAJAK`\n"
                    + "INNER JOIN\n"
                    + "`view_nama_badan`\n"
                    + "ON\n"
                    + "`view_e_sptpd`.`ID_NAMA_BADAN`=`view_nama_badan`.`BADAN_ID`\n"
                    + "WHERE\n"
                    + "(`view_e_sptpd`.`TGL_INPUT` BETWEEN '" + WcPeriode + "' AND NOW()) " + "" + Wcjenis + " " + Wckategori + " " + WcOidJenis + " " + WcIdbadan;
            dbrs = DBHandler.execQueryResult(sql);
            ResultSet rs = dbrs.getResultSet();
            while (rs.next()) {
                ESPTPD entESPTPD = new ESPTPD();
                resultDataRealisai(rs, entESPTPD);
                lists.add(entESPTPD);
            }
            rs.close();
            dbrs.closeConnection();
            return lists;
        } catch (Exception e) {
            System.out.println(e);
        } finally {
            DBResultSet.close(dbrs);
        }
        return new Vector();
    }

    //list join to Tb nama_badan for get abt jenis
    public static Vector listJoinNamaBadan(int limitStart, int recordToGet, String whereClause, String order, String wrJthTempo) {
        Vector lists = new Vector();
        DBResultSet dbrs = null;
        String[] jthTempo = wrJthTempo.split(",");
        try {
            String sql = "SELECT\n"
                    + "  VESD.`" + PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_ID_ESPTPD] + "`,\n"
                    + "  VESD.`" + PstESPTPD.fieldNames[PstESPTPD.FLD_NPWPD] + "`,\n"
                    + "  VESD.`" + PstESPTPD.fieldNames[PstESPTPD.FLD_NPWPD] + "`,\n"
                    + "  IFNULL(IPPB.`" + PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_TGLTRANSAKSI] + "`,''),\n"
                    + "  VNB.`" + PstNamaBadan.fieldNames[PstNamaBadan.FLD_NAMA_BADAN] + "`,\n"
                    + "  TBU.`" + PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_NAMA] + "`,\n"
                    + "  VESD.`" + PstESPTPD.fieldNames[PstESPTPD.FLD_MASA_PAJAK] + "`,\n"
                    + "  VESD.`" + PstESPTPD.fieldNames[PstESPTPD.FLD_TAHUN_PAJAK] + "`,\n"
                    + "  VESD.`" + PstESPTPD.fieldNames[PstESPTPD.FLD_JUMLAH_PAJAK] + "`,\n"
                    + "  VESD.`" + PstESPTPD.fieldNames[PstESPTPD.FLD_SERVICE_TAX] + "`,\n"
                    + "  VESD.`" + PstESPTPD.fieldNames[PstESPTPD.FLD_DENDA] + "`,\n"
                    +//10
                    "  VESD.`" + PstESPTPD.fieldNames[PstESPTPD.FLD_HARUS_DIBAYAR] + "`,\n"
                    + "  RP.`" + PstReklamepermohonan.fieldNames[PstReklamepermohonan.FLD_JENIS_PERMOHONAN] + "`,\n"
                    + "  RSM.`" + PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_STATUS] + "`,"
                    + "  VNB." + PstNamaBadan.fieldNames[PstNamaBadan.FLD_KODE_JENIS_WP] + ","
                    + "  VNB." + PstNamaBadan.fieldNames[PstNamaBadan.FLD_BADAN_ID] + " "
                    + "FROM\n"
                    + "  " + PstESPTPD.TBL_ESPTPD + " VESD\n"
                    + "  LEFT JOIN `" + PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN + "` RSM\n"
                    + "    ON RSM.`" + PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_KODE_SKPD] + "` "
                    + "= VESD." + PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_ID_ESPTPD] + "\n"
                    + "  LEFT JOIN `" + PstReklamepermohonan.TBL_REKLAMEPERMOHONAN + "` RP\n"
                    + "	ON RP.`" + PstReklamepermohonan.fieldNames[PstReklamepermohonan.FLD_ID_PERMOHONAN] + "` "
                    + "= RSM.`" + PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_JENIS_PERMOHONAN] + "`\n"
                    + "  LEFT JOIN `" + PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR + "` IPPB\n"
                    + "	ON IPPB.`" + PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_NOID] + "` "
                    + "= VESD.`" + PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_ID_ESPTPD] + "`\n"
                    + "  INNER JOIN `" + PstNamaBadan.TBL_NAMABADAN + "` VNB\n"
                    + "	ON VNB.`" + PstNamaBadan.fieldNames[PstNamaBadan.FLD_BADAN_ID] + "` "
                    + "= VESD.`" + PstESPTPD.fieldNames[PstESPTPD.FLD_ID_NAMA_BADAN] + "`\n"
                    + "  INNER JOIN `" + PstSubjenisusaha.TBL_SUBJENISUSAHA + "` TBU\n"
                    + "	ON TBU.`" + PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_NOMOR] + "` "
                    + "= VNB.`" + PstNamaBadan.fieldNames[PstNamaBadan.FLD_KODE_JENIS_USAHA] + "`";
            if (whereClause != null && whereClause.length() > 0) {
                sql = sql + " WHERE " + whereClause;
                sql = sql + " AND VNB." + PstNamaBadan.fieldNames[PstNamaBadan.FLD_KODE_JENIS_WP] + "!=" + AppSetting.TYPE_REPORT_REKLAME + "";
                if (jthTempo[0].equals("4")) {
                    sql = sql + " AND (MONTH(VESD." + PstESPTPD.fieldNames[PstESPTPD.FLD_JATUH_TEMPO] + ") = " + Integer.valueOf(jthTempo[1]) + "";
                    sql = sql + " AND YEAR(VESD." + PstESPTPD.fieldNames[PstESPTPD.FLD_JATUH_TEMPO] + ") = " + Integer.valueOf(jthTempo[2]) + ")";
                }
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
                HashMap<String, String> data = new HashMap<String, String>();
                data.put("kodesptpd", rs.getString(1));
                data.put("npwpd", rs.getString(2));
                data.put("tglbayar", rs.getString(3));
                data.put("namabadan", rs.getString(4));
                data.put("jenisusaha", rs.getString(5));
                data.put("bulan", rs.getString(6));
                data.put("tahun", rs.getString(7));
                data.put("jmlhpajak", rs.getString(8));
                data.put("services", rs.getString(9));
                data.put("denda", rs.getString(10));
                data.put("hrsbayar", rs.getString(11));
                data.put("permohonanrek", rs.getString(12));
                data.put("statusrek", rs.getString(13));
                data.put("jenispajak", rs.getString(14));
                data.put("badanid", rs.getString(15));
                lists.add(data);
            }

            //reklame
            String sqlRek = "SELECT\n"
                    + "  VESD.`" + PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_ID_ESPTPD] + "`,\n"
                    + "  VESD.`" + PstESPTPD.fieldNames[PstESPTPD.FLD_NPWPD] + "`,\n"
                    + "  IPPB.`" + PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_TGLTRANSAKSI] + "`,\n"
                    + "  VNB.`" + PstNamaBadan.fieldNames[PstNamaBadan.FLD_NAMA_BADAN] + "`,\n"
                    + "  TBU.`" + PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_NOMOR] + "`,\n"
                    + "  VESD.`" + PstESPTPD.fieldNames[PstESPTPD.FLD_MASA_PAJAK] + "`,\n"
                    + "  VESD.`" + PstESPTPD.fieldNames[PstESPTPD.FLD_TAHUN_PAJAK] + "`,\n"
                    + "  VESD.`" + PstESPTPD.fieldNames[PstESPTPD.FLD_JUMLAH_PAJAK] + "`,\n"
                    + "  VESD.`" + PstESPTPD.fieldNames[PstESPTPD.FLD_SERVICE_TAX] + "`,\n"
                    + "  VESD.`" + PstESPTPD.fieldNames[PstESPTPD.FLD_DENDA] + "`,\n"
                    +//10
                    "  VESD.`" + PstESPTPD.fieldNames[PstESPTPD.FLD_HARUS_DIBAYAR] + "`,\n"
                    + "  RP.`" + PstReklamepermohonan.fieldNames[PstReklamepermohonan.FLD_JENIS_PERMOHONAN] + "`,\n"
                    + "  RSM.`" + PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_STATUS] + "`,"
                    + "  VNB." + PstNamaBadan.fieldNames[PstNamaBadan.FLD_KODE_JENIS_WP] + ","
                    + "  VNB." + PstNamaBadan.fieldNames[PstNamaBadan.FLD_BADAN_ID] + " "
                    + "FROM\n"
                    + "  " + PstESPTPD.TBL_ESPTPD + " VESD\n"
                    + "  INNER JOIN `" + PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN + "` RSM\n"
                    + "    ON RSM.`" + PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_KODE_SKPD] + "` "
                    + "= VESD." + PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_ID_ESPTPD] + "\n"
                    + "  INNER JOIN `" + PstReklamepermohonan.TBL_REKLAMEPERMOHONAN + "` RP\n"
                    + "	ON RP.`" + PstReklamepermohonan.fieldNames[PstReklamepermohonan.FLD_ID_PERMOHONAN] + "` "
                    + "= RSM.`" + PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_JENIS_PERMOHONAN] + "`\n"
                    + "  LEFT JOIN `" + PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR + "` IPPB\n"
                    + "	ON IPPB.`" + PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_NOID] + "` "
                    + "= VESD.`" + PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_ID_ESPTPD] + "`\n"
                    + "  INNER JOIN `" + PstNamaBadan.TBL_NAMABADAN + "` VNB\n"
                    + "	ON VNB.`" + PstNamaBadan.fieldNames[PstNamaBadan.FLD_BADAN_ID] + "` "
                    + "= VESD.`" + PstESPTPD.fieldNames[PstESPTPD.FLD_ID_NAMA_BADAN] + "`\n"
                    + "  INNER JOIN `" + PstSubjenisusaha.TBL_SUBJENISUSAHA + "` TBU\n"
                    + "	ON TBU.`" + PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_NOMOR] + "` "
                    + "= VNB.`" + PstNamaBadan.fieldNames[PstNamaBadan.FLD_KODE_JENIS_USAHA] + "`";
            if (whereClause != null && whereClause.length() > 0) {
                sqlRek = sqlRek + " WHERE " + whereClause;
                sqlRek = sqlRek + " AND VNB." + PstNamaBadan.fieldNames[PstNamaBadan.FLD_KODE_JENIS_WP] + "=" + AppSetting.TYPE_REPORT_REKLAME + "";
                if (jthTempo[0].equals("4")) {
                    sqlRek = sqlRek + " AND (MONTH(RSM." + PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_TANGGAL_SELESAI_IJIN] + ") = " + Integer.valueOf(jthTempo[1]) + "";
                    sqlRek = sqlRek + " AND YEAR(RSM." + PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_TANGGAL_SELESAI_IJIN] + ") = " + Integer.valueOf(jthTempo[2]) + ")";
                }
            }
            if (order != null && order.length() > 0) {
                sqlRek = sqlRek + " ORDER BY " + order;
            }
            if (limitStart == 0 && recordToGet == 0) {
                sqlRek = sqlRek + "";
            } else {
                sqlRek = sqlRek + " LIMIT " + limitStart + "," + recordToGet;
            }
            dbrs = DBHandler.execQueryResult(sqlRek);
            rs = dbrs.getResultSet();
            while (rs.next()) {
                HashMap<String, String> data = new HashMap<String, String>();
                data.put("kodesptpd", rs.getString(1));
                data.put("npwpd", rs.getString(2));
                data.put("tglbayar", rs.getString(3));
                data.put("namabadan", rs.getString(4));
                data.put("jenisusaha", rs.getString(5));
                data.put("bulan", rs.getString(6));
                data.put("tahun", rs.getString(7));
                data.put("jmlhpajak", rs.getString(8));
                data.put("services", rs.getString(9));
                data.put("denda", rs.getString(10));
                data.put("hrsbayar", rs.getString(11));
                data.put("permohonanrek", rs.getString(12));
                data.put("statusrek", rs.getString(13));
                data.put("jenispajak", rs.getString(14));
                data.put("badanid", rs.getString(15));
                lists.add(data);
            }

            rs.close();
            dbrs.closeConnection();
            return lists;
        } catch (Exception e) {
            System.out.println(e);
        } finally {
            DBResultSet.close(dbrs);
        }
        return new Vector();
    }

    public static int countJoinNamaBadan(int limitStart, int recordToGet, String whereClause, String order, String wrJthTempo) {
        int countData = 0;
        DBResultSet dbrs = null;
        String[] jthTempo = wrJthTempo.split(",");
        try {
            String sql = "SELECT\n"
                    + "  COUNT(*)"
                    + "FROM\n"
                    + "  " + PstESPTPD.TBL_ESPTPD + " VESD\n"
                    + "  LEFT JOIN `" + PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN + "` RSM\n"
                    + "    ON RSM.`" + PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_KODE_SKPD] + "` "
                    + "= VESD." + PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_ID_ESPTPD] + "\n"
                    + "  LEFT JOIN `" + PstReklamepermohonan.TBL_REKLAMEPERMOHONAN + "` RP\n"
                    + "	ON RP.`" + PstReklamepermohonan.fieldNames[PstReklamepermohonan.FLD_ID_PERMOHONAN] + "` "
                    + "= RSM.`" + PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_JENIS_PERMOHONAN] + "`\n"
                    + "  LEFT JOIN `" + PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR + "` IPPB\n"
                    + "	ON IPPB.`" + PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_NOID] + "` "
                    + "= VESD.`" + PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_ID_ESPTPD] + "`\n"
                    + "  INNER JOIN `" + PstNamaBadan.TBL_NAMABADAN + "` VNB\n"
                    + "	ON VNB.`" + PstNamaBadan.fieldNames[PstNamaBadan.FLD_BADAN_ID] + "` "
                    + "= VESD.`" + PstESPTPD.fieldNames[PstESPTPD.FLD_ID_NAMA_BADAN] + "`\n"
                    + "  INNER JOIN `" + PstSubjenisusaha.TBL_SUBJENISUSAHA + "` TBU\n"
                    + "	ON TBU.`" + PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_NOMOR] + "` "
                    + "= VNB.`" + PstNamaBadan.fieldNames[PstNamaBadan.FLD_KODE_JENIS_USAHA] + "`";
            if (whereClause != null && whereClause.length() > 0) {
                sql = sql + " WHERE " + whereClause;
                sql = sql + " AND VNB." + PstNamaBadan.fieldNames[PstNamaBadan.FLD_KODE_JENIS_WP] + "!=" + AppSetting.TYPE_REPORT_REKLAME + "";
                if (jthTempo[0].equals("4")) {
                    sql = sql + " AND (MONTH(VESD." + PstESPTPD.fieldNames[PstESPTPD.FLD_JATUH_TEMPO] + ") = " + Integer.valueOf(jthTempo[1]) + "";
                    sql = sql + " AND YEAR(VESD." + PstESPTPD.fieldNames[PstESPTPD.FLD_JATUH_TEMPO] + ") = " + Integer.valueOf(jthTempo[2]) + ")";
                }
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
                countData = rs.getInt(1);
            }

            //reklame
            String sqlRek = "SELECT\n"
                    + "  COUNT(*)"
                    + "FROM\n"
                    + "  " + PstESPTPD.TBL_ESPTPD + " VESD\n"
                    + "  INNER JOIN `" + PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN + "` RSM\n"
                    + "    ON RSM.`" + PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_KODE_SKPD] + "` "
                    + "= VESD." + PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_ID_ESPTPD] + "\n"
                    + "  INNER JOIN `" + PstReklamepermohonan.TBL_REKLAMEPERMOHONAN + "` RP\n"
                    + "	ON RP.`" + PstReklamepermohonan.fieldNames[PstReklamepermohonan.FLD_ID_PERMOHONAN] + "` "
                    + "= RSM.`" + PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_JENIS_PERMOHONAN] + "`\n"
                    + "  LEFT JOIN `" + PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR + "` IPPB\n"
                    + "	ON IPPB.`" + PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_NOID] + "` "
                    + "= VESD.`" + PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_ID_ESPTPD] + "`\n"
                    + "  INNER JOIN `" + PstNamaBadan.TBL_NAMABADAN + "` VNB\n"
                    + "	ON VNB.`" + PstNamaBadan.fieldNames[PstNamaBadan.FLD_BADAN_ID] + "` "
                    + "= VESD.`" + PstESPTPD.fieldNames[PstESPTPD.FLD_ID_NAMA_BADAN] + "`\n"
                    + "  INNER JOIN `" + PstSubjenisusaha.TBL_SUBJENISUSAHA + "` TBU\n"
                    + "	ON TBU.`" + PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_NOMOR] + "` "
                    + "= VNB.`" + PstNamaBadan.fieldNames[PstNamaBadan.FLD_KODE_JENIS_USAHA] + "`";
            if (whereClause != null && whereClause.length() > 0) {
                sqlRek = sqlRek + " WHERE " + whereClause;
                sqlRek = sqlRek + " AND VNB." + PstNamaBadan.fieldNames[PstNamaBadan.FLD_KODE_JENIS_WP] + "=" + AppSetting.TYPE_REPORT_REKLAME + "";
                if (jthTempo[0].equals("4")) {
                    sqlRek = sqlRek + " AND (MONTH(RSM." + PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_TANGGAL_SELESAI_IJIN] + ") = " + Integer.valueOf(jthTempo[1]) + "";
                    sqlRek = sqlRek + " AND YEAR(RSM." + PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_TANGGAL_SELESAI_IJIN] + ") = " + Integer.valueOf(jthTempo[2]) + ")";
                }
            }
            if (order != null && order.length() > 0) {
                sqlRek = sqlRek + " ORDER BY " + order;
            }
            if (limitStart == 0 && recordToGet == 0) {
                sqlRek = sqlRek + "";
            } else {
                sqlRek = sqlRek + " LIMIT " + limitStart + "," + recordToGet;
            }
            dbrs = DBHandler.execQueryResult(sqlRek);
            rs = dbrs.getResultSet();
            while (rs.next()) {
                countData = countData + rs.getInt(1);
            }

            rs.close();
            dbrs.closeConnection();
            return countData;
        } catch (Exception e) {
            System.out.println(e);
        } finally {
            DBResultSet.close(dbrs);
        }
        return countData;
    }

    //list all ketetapan
    public static Vector listAllKetetapan(int limitStart, int recordToGet, String whereClause, String order, String wrJthTempo) {
        Vector lists = new Vector();
        DBResultSet dbrs = null;
        String[] jthTempo = wrJthTempo.split(",");
        try {
            String sql = "SELECT "
                    + "  `" + TBL_ESPTPD + "`.`" + fieldNames[FLD_NPWPD] + "`,\n"
                    + "  `" + TBL_ESPTPD + "`.`" + fieldNames[FLD_KODE_ID_ESPTPD] + "`,\n"
                    + "  `" + TBL_ESPTPD + "`.`" + fieldNames[FLD_NO_SKPD] + "`,\n"
                    + "  `" + PstNamaBadan.TBL_NAMABADAN + "`.`" + PstNamaBadan.fieldNames[PstNamaBadan.FLD_BADAN_ID] + "`,\n"
                    + "  `" + PstNamaBadan.TBL_NAMABADAN + "`.`" + PstNamaBadan.fieldNames[PstNamaBadan.FLD_KODE_JENIS_USAHA] + "`,\n"
                    + "  `" + PstNamaBadan.TBL_NAMABADAN + "`.`" + PstNamaBadan.fieldNames[PstNamaBadan.FLD_NAMA_BADAN] + "`,\n"
                    + "  `" + TBL_ESPTPD + "`.`" + fieldNames[FLD_MASA_PAJAK] + "`,\n"
                    + "  `" + TBL_ESPTPD + "`.`" + fieldNames[FLD_TAHUN_PAJAK] + "`,\n"
                    + "  `" + TBL_ESPTPD + "`.`" + fieldNames[FLD_JUMLAH_PAJAK] + "`,\n"
                    + "  `" + TBL_ESPTPD + "`.`" + fieldNames[FLD_DENDA] + "`,\n"
                    + "  `" + TBL_ESPTPD + "`.`" + fieldNames[FLD_HARUS_DIBAYAR] + "`,\n"
                    + "  IFNULL(`" + TBL_ESPTPD + "`.`" + fieldNames[FLD_NO_SSPD] + "`,0),\n"
                    + "  `" + TBL_ESPTPD + "`.`" + fieldNames[FLD_NO_SPTPD] + "`,\n"
                    + "  `" + TBL_ESPTPD + "`.`" + fieldNames[FLD_TYPE_PAJAK] + "`,\n"
                    + "  `" + TBL_ESPTPD + "`.`" + fieldNames[FLD_TYPE_LAPORAN] + "`,\n"
                    + "  `" + TBL_ESPTPD + "`.`" + fieldNames[FLD_TANGGAL_TERIMA] + "`,\n"
                    + "  0,"
                    +//IFNULL(`"+PstReklamepermohonan.TBL_REKLAMEPERMOHONAN+"`.`"+PstReklamepermohonan.fieldNames[PstReklamepermohonan.FLD_JENIS_PERMOHONAN]+"`,'') AS "+PstReklamepermohonan.fieldNames[PstReklamepermohonan.FLD_JENIS_PERMOHONAN]+",\n" +
                    "  0,"
                    +//IFNULL(`"+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_STATUS]+"`,'') AS "+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_STATUS]+",\n"+
                    "  0,"
                    +//IFNULL(`"+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_NOMER_PAJAK]+"`,'') AS NOMERPAJAK,\n"+
                    "  0,"
                    +//IFNULL("+PstReklame_jbb.TBL_REKLAME_JBB+"."+PstReklame_jbb.fieldNames[PstReklame_jbb.FLD_KODE_SKPD]+",'0') AS JBB_NO_SKPD,\n" +
                    "  0,"
                    +//IFNULL("+PstReklamedenda.TBL_REKLAMEDENDA+"."+PstReklamedenda.fieldNames[PstReklamedenda.FLD_KODE_SKPD]+",'0') AS DENDA_NO_SKPD,\n"+
                    "   " + PstViewJenisKetetapan.TBL_JENIS_KETETAPAN + "." + PstViewJenisKetetapan.fieldNames[PstViewJenisKetetapan.FLD_JENIS_KETETAPAN] + ",\n"
                    + "  IFNULL(DATE(`" + PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR + "`.`" + PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_TGLTRANSAKSI] + "`),''),\n"
                    + "  `" + PstSubjenisusaha.TBL_SUBJENISUSAHA + "`.`" + PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_NAMA] + "`,\n"
                    + "  `" + TBL_ESPTPD + "`.`" + fieldNames[FLD_SERVICE_TAX] + "`,\n"
                    + "  `" + PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR + "`.`" + PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_STATUSREVERSAL] + "`,\n"
                    + "  IFNULL(`" + PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR + "`.`" + PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_TAGIHAN] + "`,'0')\n,"
                    + "  0,"
                    +//IFNULL(DATE(`"+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_TANGGAL_MULAI_IJIN]+"`),'') AS MULAI_IJIN,\n"+
                    "  0,"
                    +//IFNULL(DATE(`"+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_TANGGAL_SELESAI_IJIN]+"`),'') AS AKHIR_IJIN,\n"+
                    "  0,"
                    +//tbrekperod.`"+PstRekPeriode.fieldNames[PstRekPeriode.FLD_NAME_REK_PERIODE]+"` AS NMPERIODE,"+
                    "  0,"
                    +//`"+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_DURASI]+"` AS DURASIREK,\n"+
                    "  0,"
                    +//IFNULL(`"+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_SKPD_MAIN_ID]+"`,'0') AS REKMAINSKPD,\n"+
                    "  `" + PstNamaBadan.TBL_NAMABADAN + "`.`" + PstNamaBadan.fieldNames[PstNamaBadan.FLD_EMAIL] + "`,\n"
                    + "  IFNULL(`" + PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR + "`.`" + PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_NOID] + "`,'0')\n"
                    + " FROM " + PstESPTPD.TBL_ESPTPD + " \n"
                    + "INNER JOIN " + PstNamaBadan.TBL_NAMABADAN + " \n"
                    + "   ON " + PstESPTPD.TBL_ESPTPD + "." + PstESPTPD.fieldNames[PstESPTPD.FLD_ID_NAMA_BADAN] + " = "
                    + "   " + PstNamaBadan.TBL_NAMABADAN + "." + PstNamaBadan.fieldNames[PstNamaBadan.FLD_BADAN_ID] + " \n"
                    + "INNER JOIN `" + PstViewJenisKetetapan.TBL_JENIS_KETETAPAN + "`\n"
                    + "	ON `" + PstViewJenisKetetapan.TBL_JENIS_KETETAPAN + "`.`" + PstViewJenisKetetapan.fieldNames[PstViewJenisKetetapan.FLD_JENIS_KETETAPAN_ID] + "` = "
                    + "   `" + PstESPTPD.TBL_ESPTPD + "`.`" + PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_LAPORAN] + "`\n";
            sql += " LEFT JOIN `" + PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR + "`\n"
                    + "	ON `" + PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR + "`.`" + PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_NOID] + "` = "
                    + "   `" + PstESPTPD.TBL_ESPTPD + "`.`" + PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_ID_ESPTPD] + "`\n";
            sql += " INNER JOIN `" + PstSubjenisusaha.TBL_SUBJENISUSAHA + "`\n"
                    + "	ON `" + PstSubjenisusaha.TBL_SUBJENISUSAHA + "`.`" + PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_NOMOR] + "` = "
                    + "   `" + PstNamaBadan.TBL_NAMABADAN + "`.`" + PstNamaBadan.fieldNames[PstNamaBadan.FLD_KODE_JENIS_USAHA] + "`\n";
            if (whereClause != null && whereClause.length() > 0) {
                //tidak menampilkan laporan angsuran child
                whereClause += " AND `" + TBL_ESPTPD + "`.`" + fieldNames[FLD_STATUS_DOC] + "` != 2";
                sql = sql + " WHERE " + whereClause;
                if (jthTempo[0].equals("4")) {
                    sql = sql + " AND (MONTH(" + PstESPTPD.TBL_ESPTPD + "." + PstESPTPD.fieldNames[PstESPTPD.FLD_JATUH_TEMPO] + ") = " + Integer.valueOf(jthTempo[1]) + "\n";
                    sql = sql + " AND YEAR(" + PstESPTPD.TBL_ESPTPD + "." + PstESPTPD.fieldNames[PstESPTPD.FLD_JATUH_TEMPO] + ") = " + Integer.valueOf(jthTempo[2]) + ")\n";
                }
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
                HashMap<String, String> data = new HashMap<>();
                data.put("KODEESPTPD", rs.getString(fieldNames[FLD_KODE_ID_ESPTPD]));
                data.put("NPWPD", rs.getString(fieldNames[FLD_NPWPD]));
                data.put("NOSKPD", rs.getString(fieldNames[FLD_NO_SKPD]));
                data.put("BADANID", rs.getString(PstNamaBadan.fieldNames[PstNamaBadan.FLD_BADAN_ID]));                
                data.put("KODEJENISUSAHA", rs.getString(PstNamaBadan.fieldNames[PstNamaBadan.FLD_KODE_JENIS_USAHA]));
                data.put("NAMABADAN", rs.getString(PstNamaBadan.fieldNames[PstNamaBadan.FLD_NAMA_BADAN]));
                data.put("MASAPAJAK", rs.getString(fieldNames[FLD_MASA_PAJAK]));
                data.put("TAHUNPAJAK", rs.getString(fieldNames[FLD_TAHUN_PAJAK]));
                data.put("JMLHPAJAK", rs.getString(fieldNames[FLD_JUMLAH_PAJAK]));
                data.put("DENDA", rs.getString(fieldNames[FLD_DENDA]));
                data.put("HARUSBAYAR", rs.getString(fieldNames[FLD_HARUS_DIBAYAR]));

                data.put("NOSSPD", rs.getString(12));
                data.put("NOSPTPD", rs.getString(fieldNames[FLD_NO_SPTPD]));
                data.put("TYPEPAJAK", rs.getString(fieldNames[FLD_TYPE_PAJAK]));
                data.put("TYPELAPORAN", rs.getString(fieldNames[FLD_TYPE_LAPORAN]));
                data.put("TGLTERIMA", rs.getString(fieldNames[FLD_TANGGAL_TERIMA]));
                data.put("TYPELAPORANNAMA", rs.getString(PstViewJenisKetetapan.fieldNames[PstViewJenisKetetapan.FLD_JENIS_KETETAPAN]));
                data.put("TGLTRANSAKSI", rs.getString(23));
                data.put("JNSUSAHA", rs.getString(24));
                data.put("SERVICESTAX", rs.getString(25));
                data.put("STSREVERSAL", rs.getString(26));
                data.put("JMLHBAYAR", rs.getString(27));
                data.put("MULAI_IJIN", rs.getString(28));
                data.put("AKHIR_IJIN", rs.getString(29));

                data.put("NMPERIODE", rs.getString(30));
                data.put("DURASIREK", rs.getString(31));
                data.put("REKMAINSKPD", rs.getString(32));

                data.put("NOMERPAJAK", rs.getString(19));
                data.put("EMAIL", rs.getString(33));
                data.put("BUKTIBAYAR", rs.getString(34));
                lists.add(data);
            }
            rs.close();
            dbrs.closeConnection();
            return lists;
        } catch (Exception e) {
            System.out.println(e);
        } finally {
            DBResultSet.close(dbrs);
        }
        return new Vector();
    }

    //list all ketetapan reklame
    public static Vector listAllTagihanRek(int limitStart, int recordToGet, String whereClause, String order, String wrJthTempo) {
        Vector lists = new Vector();
        DBResultSet dbrs = null;
        String[] jthTempo = wrJthTempo.split(",");
        try {
            String sql = "SELECT "
                    + "  `" + TBL_ESPTPD + "`.`" + fieldNames[FLD_NPWPD] + "`,\n"
                    + "  `" + TBL_ESPTPD + "`.`" + fieldNames[FLD_KODE_ID_ESPTPD] + "`,\n"
                    + "  `" + PstNamaBadan.TBL_NAMABADAN + "`.`" + PstNamaBadan.fieldNames[PstNamaBadan.FLD_BADAN_ID] + "`,\n"
                    + "  `" + PstNamaBadan.TBL_NAMABADAN + "`.`" + PstNamaBadan.fieldNames[PstNamaBadan.FLD_KODE_JENIS_USAHA] + "`,\n"
                    + "  `" + PstNamaBadan.TBL_NAMABADAN + "`.`" + PstNamaBadan.fieldNames[PstNamaBadan.FLD_NAMA_BADAN] + "`,\n"
                    + "  `" + TBL_ESPTPD + "`.`" + fieldNames[FLD_MASA_PAJAK] + "`,\n"
                    + "  `" + TBL_ESPTPD + "`.`" + fieldNames[FLD_TAHUN_PAJAK] + "`,\n"
                    + "  `" + TBL_ESPTPD + "`.`" + fieldNames[FLD_JUMLAH_PAJAK] + "`,\n"
                    + "  `" + TBL_ESPTPD + "`.`" + fieldNames[FLD_DENDA] + "`,\n"
                    + "  `" + TBL_ESPTPD + "`.`" + fieldNames[FLD_HARUS_DIBAYAR] + "`,\n"
                    + "  `" + TBL_ESPTPD + "`.`" + fieldNames[FLD_NO_SSPD] + "`,\n"
                    + "  `" + TBL_ESPTPD + "`.`" + fieldNames[FLD_NO_SPTPD] + "`,\n"
                    + "  `" + TBL_ESPTPD + "`.`" + fieldNames[FLD_TYPE_PAJAK] + "`,\n"
                    + "  `" + TBL_ESPTPD + "`.`" + fieldNames[FLD_TYPE_LAPORAN] + "`,\n"
                    + "  `" + TBL_ESPTPD + "`.`" + fieldNames[FLD_TANGGAL_TERIMA] + "`,\n"
                    + "  IFNULL(`" + PstReklamepermohonan.TBL_REKLAMEPERMOHONAN + "`.`" + PstReklamepermohonan.fieldNames[PstReklamepermohonan.FLD_JENIS_PERMOHONAN] + "`,'') AS " + PstReklamepermohonan.fieldNames[PstReklamepermohonan.FLD_JENIS_PERMOHONAN] + ",\n"
                    + "  IFNULL(`" + PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN + "`.`" + PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_STATUS] + "`,'') AS " + PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_STATUS] + ",\n"
                    + "  IFNULL(`" + PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN + "`.`" + PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_NOMER_PAJAK] + "`,'') AS NOMERPAJAK,\n"
                    + "  " + PstReklame_jbb.TBL_REKLAME_JBB + "." + PstReklame_jbb.fieldNames[PstReklame_jbb.FLD_KODE_SKPD] + " AS JBB_NO_SKPD,\n"
                    + "  " + PstReklamedenda.TBL_REKLAMEDENDA + "." + PstReklamedenda.fieldNames[PstReklamedenda.FLD_KODE_SKPD] + " AS DENDA_NO_SKPD,\n"
                    + "   " + PstViewJenisKetetapan.TBL_JENIS_KETETAPAN + "." + PstViewJenisKetetapan.fieldNames[PstViewJenisKetetapan.FLD_JENIS_KETETAPAN] + ",\n"
                    + "  IFNULL(DATE(`" + PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR + "`.`" + PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_TGLTRANSAKSI] + "`),''),\n"
                    + "  `" + PstSubjenisusaha.TBL_SUBJENISUSAHA + "`.`" + PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_NAMA] + "`,\n"
                    + "  `" + TBL_ESPTPD + "`.`" + fieldNames[FLD_SERVICE_TAX] + "`,\n"
                    + "  `" + PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR + "`.`" + PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_STATUSREVERSAL] + "`,\n"
                    + "  `" + PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR + "`.`" + PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_TAGIHAN] + "`\n,"
                    + "  IFNULL(DATE(`" + PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN + "`.`" + PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_TANGGAL_MULAI_IJIN] + "`),'') AS MULAI_IJIN,\n"
                    + "  IFNULL(DATE(`" + PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN + "`.`" + PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_TANGGAL_SELESAI_IJIN] + "`),'') AS AKHIR_IJIN,\n"
                    + "  tbrekperod.`" + PstRekPeriode.fieldNames[PstRekPeriode.FLD_NAME_REK_PERIODE] + "` AS NMPERIODE,"
                    + "  `" + PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN + "`.`" + PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_DURASI] + "` AS DURASIREK,\n"
                    + "  `" + PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN + "`.`" + PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_SKPD_MAIN_ID] + "` AS REKMAINSKPD,\n"
                    + "  `" + PstNamaBadan.TBL_NAMABADAN + "`.`" + PstNamaBadan.fieldNames[PstNamaBadan.FLD_EMAIL] + "`,\n"
                    + "  `" + PstNamaBadan.TBL_NAMABADAN + "`.`" + PstNamaBadan.fieldNames[PstNamaBadan.FLD_ALAMAT_USAHA] + "`,\n"
                    + "  `" + TBL_ESPTPD + "`.`" + fieldNames[FLD_NO_SKPD] + "`,\n"
                    + "  `" + PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN + "`.`" + PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_NOMER_REGISTER] + "`,\n"
                    + "  `" + TBL_ESPTPD + "`.`" + fieldNames[FLD_NO_SKPD] + "`,\n"
                    + "  kec.`NAMA_KECAM`,\n"
                    + "  kel.`NAMA_KELURAHAN`,\n"
                    + "  " + PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN + ".`" + PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_REKLAME_ISI] + "`,\n"
                    + "  rekkat.`"+PstReklameKategori.fieldNames[PstReklameKategori.FLD_NAMA]+"` AS REKKAT,\n"
                    + "  `" + TBL_ESPTPD + "`.`" + fieldNames[FLD_TANGGAL_TERIMA] + "`\n"
                    + " FROM " + PstESPTPD.TBL_ESPTPD + " \n"
                    + "INNER JOIN " + PstNamaBadan.TBL_NAMABADAN + " \n"
                    + "   ON " + PstESPTPD.TBL_ESPTPD + "." + PstESPTPD.fieldNames[PstESPTPD.FLD_ID_NAMA_BADAN] + " = "
                    + "   " + PstNamaBadan.TBL_NAMABADAN + "." + PstNamaBadan.fieldNames[PstNamaBadan.FLD_BADAN_ID] + " \n"
                    + "INNER JOIN `" + PstViewJenisKetetapan.TBL_JENIS_KETETAPAN + "`\n"
                    + "	ON `" + PstViewJenisKetetapan.TBL_JENIS_KETETAPAN + "`.`" + PstViewJenisKetetapan.fieldNames[PstViewJenisKetetapan.FLD_JENIS_KETETAPAN_ID] + "` = "
                    + "   `" + PstESPTPD.TBL_ESPTPD + "`.`" + PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_LAPORAN] + "`\n"
                    + "INNER JOIN `" + PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN + "`\n"
                    + "   ON `" + PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN + "`.`" + PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_KODE_SKPD] + "` = "
                    + "`" + TBL_ESPTPD + "`.`" + fieldNames[FLD_KODE_ID_ESPTPD] + "` \n"
                    + "INNER JOIN `" + PstReklamepermohonan.TBL_REKLAMEPERMOHONAN + "`\n"
                    + "   ON `" + PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN + "`.`" + PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_JENIS_PERMOHONAN] + "` = "
                    + "`" + PstReklamepermohonan.TBL_REKLAMEPERMOHONAN + "`.`" + PstReklamepermohonan.fieldNames[PstReklamepermohonan.FLD_ID_PERMOHONAN] + "`\n";
            sql += " INNER JOIN `" + PstReklame_jbb.TBL_REKLAME_JBB + "`\n"
                    + "   ON `" + PstReklame_jbb.TBL_REKLAME_JBB + "`.`" + PstReklame_jbb.fieldNames[PstReklame_jbb.FLD_SKPD_MAIN_ID] + "` = "
                    + " `" + PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN + "`.`" + PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_SKPD_MAIN_ID] + "`\n";
            sql += " INNER JOIN `" + PstReklamedenda.TBL_REKLAMEDENDA + "`\n"
                    + "   ON `" + PstReklamedenda.TBL_REKLAMEDENDA + "`.`" + PstReklamedenda.fieldNames[PstReklamedenda.FLD_SKPD_MAIN_ID] + "` = "
                    + " `" + PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN + "`.`" + PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_SKPD_MAIN_ID] + "`\n";
            sql += " LEFT JOIN `" + PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR + "`\n"
                    + "	ON `" + PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR + "`.`" + PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_NOID] + "` = "
                    + "   `" + PstESPTPD.TBL_ESPTPD + "`.`" + PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_ID_ESPTPD] + "`\n";
            sql += " INNER JOIN `" + PstSubjenisusaha.TBL_SUBJENISUSAHA + "`\n"
                    + "	ON `" + PstSubjenisusaha.TBL_SUBJENISUSAHA + "`.`" + PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_NOMOR] + "` = "
                    + "   `" + PstNamaBadan.TBL_NAMABADAN + "`.`" + PstNamaBadan.fieldNames[PstNamaBadan.FLD_KODE_JENIS_USAHA] + "`\n";
            sql += "INNER JOIN `" + PstRekPeriode.TBL_REK_PERIODE + "` tbrekperod\n"
                    + "	ON tbrekperod.`" + PstRekPeriode.fieldNames[PstRekPeriode.FLD_REK_PERIODE_ID] + "` = "
                    + "" + PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN + ".`" + PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_REK_PERIODE_ID] + "`\n";
            sql += "INNER JOIN `reklame_skpd_detail` rekdetail\n" +
                    "	on `rekdetail`.`SKPD_MAIN_ID` = reklame_skpd_main.`SKPD_MAIN_ID`\n";
            sql +=  "inner join  `hr_kecamatan` kec\n" +
                    "	on kec.`ID_KECAM` = rekdetail.`ID_KEC`\n";
            sql +=  "inner join `hr_kelurahan` kel\n" +
                    "	on kel.`ID_KELURAHAN` = rekdetail.`ID_KEL`\n";
            sql +=  "INNER JOIN `"+PstReklameKategori.TBL_REKLAME_KATEGORI+"` rekkat\n" +
                    "	ON `rekkat`.`"+PstReklameKategori.fieldNames[PstReklameKategori.FLD_ID_KATEGORI]+"` = "
                    + ""+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN + ".`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_ID_KATEGORI]+"`\n";
            if (whereClause != null && whereClause.length() > 0) {
                sql = sql + " WHERE " + whereClause;
                //sql = sql + " AND "+PstNamaBadan.TBL_NAMABADAN+"."+PstNamaBadan.fieldNames[PstNamaBadan.FLD_KODE_JENIS_WP]+"!="+AppSetting.TYPE_REPORT_REKLAME+"";
                sql = sql + "  AND " + PstESPTPD.TBL_ESPTPD + ".`" + PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_ID_ESPTPD] + "` NOT IN (SELECT `" + PstReklame_jbb.fieldNames[PstReklame_jbb.FLD_KODE_SKPD] + "` FROM `" + PstReklame_jbb.TBL_REKLAME_JBB + "`)\n";
                sql = sql + "  AND " + PstESPTPD.TBL_ESPTPD + ".`" + PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_ID_ESPTPD] + "` NOT IN (SELECT `" + PstReklamedenda.fieldNames[PstReklamedenda.FLD_KODE_SKPD] + "`FROM `" + PstReklamedenda.TBL_REKLAMEDENDA + "`)\n";
                if (jthTempo[0].equals("4")) {
                    sql = sql + " AND (MONTH(" + PstESPTPD.TBL_ESPTPD + "." + PstESPTPD.fieldNames[PstESPTPD.FLD_JATUH_TEMPO] + ") = " + Integer.valueOf(jthTempo[1]) + "\n";
                    sql = sql + " AND YEAR(" + PstESPTPD.TBL_ESPTPD + "." + PstESPTPD.fieldNames[PstESPTPD.FLD_JATUH_TEMPO] + ") = " + Integer.valueOf(jthTempo[2]) + ")\n";
                }
            }
            sql += " GROUP BY view_e_sptpd.`KODE_ID_ESPTPD`\n";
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
                HashMap<String, String> data = new HashMap<>();
                data.put("KODEESPTPD", rs.getString(fieldNames[FLD_KODE_ID_ESPTPD]));
                data.put("NPWPD", rs.getString(fieldNames[FLD_NPWPD]));
                data.put("BADANID", rs.getString(PstNamaBadan.fieldNames[PstNamaBadan.FLD_BADAN_ID]));
                data.put("KODEJENISUSAHA", rs.getString(PstNamaBadan.fieldNames[PstNamaBadan.FLD_KODE_JENIS_USAHA]));
                data.put("NAMABADAN", rs.getString(PstNamaBadan.fieldNames[PstNamaBadan.FLD_NAMA_BADAN]));
                data.put("MASAPAJAK", rs.getString(fieldNames[FLD_MASA_PAJAK]));
                data.put("TAHUNPAJAK", rs.getString(fieldNames[FLD_TAHUN_PAJAK]));
                data.put("JMLHPAJAK", rs.getString(fieldNames[FLD_JUMLAH_PAJAK]));
                data.put("DENDA", rs.getString(fieldNames[FLD_DENDA]));
                data.put("HARUSBAYAR", rs.getString(fieldNames[FLD_HARUS_DIBAYAR]));

                data.put("NOSSPD", rs.getString(fieldNames[FLD_NO_SSPD]));
                data.put("NOSPTPD", rs.getString(fieldNames[FLD_NO_SPTPD]));
                data.put("TYPEPAJAK", rs.getString(fieldNames[FLD_TYPE_PAJAK]));
                data.put("TYPELAPORAN", rs.getString(fieldNames[FLD_TYPE_LAPORAN]));
                data.put("TGLTERIMA", rs.getString(fieldNames[FLD_TANGGAL_TERIMA]));
                data.put("JNSPERMOHONANREK", rs.getString(PstReklamepermohonan.fieldNames[PstReklamepermohonan.FLD_JENIS_PERMOHONAN]));
                data.put("STATUSREK", rs.getString(PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_STATUS]));
                data.put("JBBNOSKPD", rs.getString(PstReklamepermohonan.fieldNames[PstReklamepermohonan.FLD_JENIS_PERMOHONAN]));
                data.put("STATUSREK", rs.getString(PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_STATUS]));
                data.put("JBB_NO_SKPD", rs.getString("JBB_NO_SKPD"));

                data.put("DENDA_NO_SKPD", rs.getString("DENDA_NO_SKPD"));
                data.put("NOMER_PAJAK", rs.getString("NOMERPAJAK"));
                data.put("TYPELAPORANNAMA", rs.getString(PstViewJenisKetetapan.fieldNames[PstViewJenisKetetapan.FLD_JENIS_KETETAPAN]));
                data.put("TGLTRANSAKSI", rs.getString(22));
                data.put("JNSUSAHA", rs.getString(23));
                data.put("SERVICESTAX", rs.getString(24));
                data.put("STSREVERSAL", rs.getString(25));
                data.put("JMLHBAYAR", rs.getString(26));
                data.put("MULAI_IJIN", rs.getString(27));
                data.put("AKHIR_IJIN", rs.getString(28));

                data.put("NMPERIODE", rs.getString(29));
                data.put("DURASIREK", rs.getString(30));
                data.put("REKMAINSKPD", rs.getString(31));

                data.put("NOMERPAJAK", rs.getString(18));
                data.put("EMAIL", rs.getString(32));
                data.put("ALAMATUSAHA", rs.getString(33));
                data.put("NOSKPD", rs.getString(34));
                data.put("NOREGISTER", rs.getString(35));
                data.put("NOSKPD", rs.getString(36));
                data.put("KEC", rs.getString(37));
                data.put("KEL", rs.getString(38));
                data.put("REKISI", rs.getString(39));
                data.put("REKKAT", rs.getString(40));
                
                data.put("TGLTERIMA", rs.getString(41));
                lists.add(data);
            }
            rs.close();
            dbrs.closeConnection();
            return lists;
        } catch (Exception e) {
            System.out.println(e);
        } finally {
            DBResultSet.close(dbrs);
        }
        return new Vector();
    }

    public static Vector listAllTagihanRek_2(int limitStart, int recordToGet, String whereClause, String order, String wrJthTempo) {
        Vector lists = new Vector();
        DBResultSet dbrs = null;
        String[] jthTempo = wrJthTempo.split(",");
        if (jthTempo[0].equals("4")) {
            whereClause += " AND (MONTH(" + PstESPTPD.TBL_ESPTPD + "." + PstESPTPD.fieldNames[PstESPTPD.FLD_JATUH_TEMPO] + ") = " + Integer.valueOf(jthTempo[1]) + "\n";
            whereClause += " AND YEAR(" + PstESPTPD.TBL_ESPTPD + "." + PstESPTPD.fieldNames[PstESPTPD.FLD_JATUH_TEMPO] + ") = " + Integer.valueOf(jthTempo[2]) + ")\n";
        }
        try {
            String sql = ""
                    + "SELECT\n"
                    + "NPWPD,\n"
                    + "KODE_ID_ESPTPD,\n"
                    + "BADAN_ID,\n"
                    + "KODE_JENIS_USAHA,\n"
                    + "NAMA_BADAN,\n"
                    + "MASA_PAJAK,\n"
                    + "TAHUN_PAJAK,\n"
                    + "JUMLAH_PAJAK,\n"
                    + "DENDA,\n"
                    + "HARUS_DIBAYAR,\n"
                    
                    + "NO_SSPD,\n"
                    + "NO_SPTPD,\n"
                    + "TYPE_PAJAK,\n"
                    + "TYPE_LAPORAN,\n"
                    + "TANGGAL_TERIMA,\n"
                    + "JENIS_PERMOHONAN,\n"
                    + "STATUS,\n"
                    + "NOMERPAJAK,\n"
                    + "JBB_NO_SKPD,\n"
                    + "DENDA_NO_SKPD,\n"
                    
                    + "JNSKETETAPAN,\n"
                    + "TGLBAYAR,\n"
                    + "JENISUSAHA,\n"
                    + "TAX,\n"
                    + "STSREVERSAL,\n"
                    + "TAGIHAN,\n"
                    + "MULAI_IJIN,\n"
                    + "AKHIR_IJIN,\n"
                    + "NMPERIODE,\n"
                    + "DURASIREK,\n"
                    
                    + "REKMAINSKPD,\n"
                    + "EMAIL,\n"
                    + "ALAMAT_USAHA,\n"
                    + "NAMA_KECAM,\n"
                    + "NAMA_KELURAHAN,\n"
                    + "NO_SKPD,\n"
                    + "NOREGISTER,\n"
                    + "REKLAME_ISI,\n"
                    + "REKKAT,\n"
                    + "`KET`\n"
                    + "FROM\n"
                    + "(\n"
                    + "SELECT   \n"
                    + "  `view_e_sptpd`.`NPWPD`,\n"
                    + "  `view_e_sptpd`.`KODE_ID_ESPTPD`,\n"
                    + "  `view_nama_badan`.`BADAN_ID`,\n"
                    + "  `view_nama_badan`.`KODE_JENIS_USAHA`,\n"
                    + "  `view_nama_badan`.`NAMA_BADAN`,\n"
                    + "  `view_e_sptpd`.`MASA_PAJAK`,\n"
                    + "  `view_e_sptpd`.`TAHUN_PAJAK`,\n"
                    + "  `view_e_sptpd`.`JUMLAH_PAJAK`,\n"
                    + "  `view_e_sptpd`.`DENDA`,\n"
                    + "  `view_e_sptpd`.`HARUS_DIBAYAR`,\n"
                    + "  `view_e_sptpd`.`NO_SSPD`,\n"
                    + "  `view_e_sptpd`.`NO_SPTPD`,\n"
                    + "  `view_e_sptpd`.`TYPE_PAJAK`,\n"
                    + "  `view_e_sptpd`.`TYPE_LAPORAN`,\n"
                    + "  `view_e_sptpd`.`TANGGAL_TERIMA`,\n"
                    + "  IFNULL(`reklame_permohonan`.`JENIS_PERMOHONAN`,'') AS JENIS_PERMOHONAN,\n"
                    + "  IFNULL(`reklame_skpd_main`.`STATUS`,'') AS STATUS,\n"
                    + "  CAST(IFNULL(`reklame_skpd_main`.`NOMER_PAJAK`,'') as UNSIGNED) AS NOMERPAJAK,\n"
                    + "  reklame_jbb.KODE_SKPD AS JBB_NO_SKPD,\n"
                    + "  reklame_denda.KODE_SKPD_DENDA AS DENDA_NO_SKPD,\n"
                    + "   jenis_ketetapan.JENIS_KETETAPAN_NAME AS JNSKETETAPAN,\n"
                    + "   '' AS TGLBAYAR,\n"
                    + "  `tb_usaha`.`nama` AS JENISUSAHA,\n"
                    + "  `view_e_sptpd`.`SERVICE_TAX` AS TAX,\n"
                    + "  '' AS STSREVERSAL,\n"
                    + "  '0' AS TAGIHAN,\n"
                    + "  IFNULL(DATE(`reklame_skpd_main`.`TANGGAL_MULAI_IJIN`),'') AS MULAI_IJIN,\n"
                    + "  IFNULL(DATE(`reklame_skpd_main`.`TANGGAL_SELESAI_IJIN`),'') AS AKHIR_IJIN,\n"
                    + "  tbrekperod.`NAME_REK_PERIODE` AS NMPERIODE,  `reklame_skpd_main`.`DURASI` AS DURASIREK,\n"
                    + "  `reklame_skpd_main`.`SKPD_MAIN_ID` AS REKMAINSKPD,\n"
                    + "  `view_nama_badan`.`EMAIL`,\n"
                    + "  `view_nama_badan`.`ALAMAT_USAHA`,\n"
                    + "  kec.`NAMA_KECAM`,\n"
                    + "  kel.`NAMA_KELURAHAN`,\n"
                    + "  view_e_sptpd.`NO_SKPD`,\n"
                    + "  CAST(IFNULL(`reklame_skpd_main`.`NOMER_REGISTER`,'') as UNSIGNED) AS NOREGISTER,\n"
                    + "  reklame_skpd_main.REKLAME_ISI,\n"
                    + "  rekkat.`NAMA` AS REKKAT,\n"
                    + "  reklame_skpd_main.`KET`\n"
                    + " FROM view_e_sptpd \n"
                    + "INNER JOIN view_nama_badan \n"
                    + "   ON view_e_sptpd.ID_NAMA_BADAN =    view_nama_badan.BADAN_ID \n"
                    + "INNER JOIN `jenis_ketetapan`\n"
                    + "	ON `jenis_ketetapan`.`JENIS_KETETAPAN_ID` =    `view_e_sptpd`.`TYPE_LAPORAN`\n"
                    + "INNER JOIN `reklame_skpd_main`\n"
                    + "   ON `reklame_skpd_main`.`KODE_SKPD` = `view_e_sptpd`.`KODE_ID_ESPTPD` \n"
                    + "INNER JOIN `reklame_permohonan`\n"
                    + "   ON `reklame_skpd_main`.`JENIS_PERMOHONAN` = `reklame_permohonan`.`ID_PERMOHONAN`\n"
                    + " INNER JOIN `reklame_jbb`\n"
                    + "   ON `reklame_jbb`.`SKPD_MAIN_ID` =  `reklame_skpd_main`.`SKPD_MAIN_ID`\n"
                    + " INNER JOIN `reklame_denda`\n"
                    + "   ON `reklame_denda`.`SKPD_MAIN_ID` =  `reklame_skpd_main`.`SKPD_MAIN_ID`\n"
                    + " INNER JOIN `tb_usaha`\n"
                    + "	ON `tb_usaha`.`NOMOR` =    `view_nama_badan`.`KODE_JENIS_USAHA`\n"
                    + "INNER JOIN `reklame_periode` tbrekperod\n"
                    + "	ON tbrekperod.`REK_PERIODE_ID` = reklame_skpd_main.`REK_PERIODE_ID` \n"
                    + "INNER JOIN `reklame_skpd_detail` rekdetail\n"
                    + "	ON rekdetail.`SKPD_MAIN_ID` = reklame_skpd_main.`SKPD_MAIN_ID`\n" 
                    + "INNER JOIN  `hr_kecamatan` kec\n" 
                    + "	ON kec.`ID_KECAM` = rekdetail.`ID_KEC`\n" 
                    + "INNER JOIN `hr_kelurahan` kel\n" 
                    + "	ON kel.`ID_KELURAHAN` = rekdetail.`ID_KEL`\n"
                    + "INNER JOIN `reklame_kategori` rekkat\n" 
                    + "	ON `rekkat`.`ID_KATEGORI` = reklame_skpd_main.`ID_KATEGORI`"
                    + "WHERE \n"
                    + " NOT EXISTS\n"
                    + "(SELECT 1 FROM `integrasi_pembayaran_phr_bank` bayar INNER JOIN `reklame_skpd_main` rmain ON bayar.`NO_ID` = rmain.`KODE_SKPD`\n"
                    + "WHERE bayar.NO_ID = view_e_sptpd.KODE_ID_ESPTPD)\n"
                    + whereClause + " \n"
                    + "GROUP BY KODE_ID_ESPTPD\n"
                    + "\n"
                    + "UNION\n"
                    + "SELECT   \n"
                    + "  `view_e_sptpd`.`NPWPD`,\n"
                    + "  `view_e_sptpd`.`KODE_ID_ESPTPD`,\n"
                    + "  `view_nama_badan`.`BADAN_ID`,\n"
                    + "  `view_nama_badan`.`KODE_JENIS_USAHA`,\n"
                    + "  `view_nama_badan`.`NAMA_BADAN`,\n"
                    + "  `view_e_sptpd`.`MASA_PAJAK`,\n"
                    + "  `view_e_sptpd`.`TAHUN_PAJAK`,\n"
                    + "  `view_e_sptpd`.`JUMLAH_PAJAK`,\n"
                    + "  `view_e_sptpd`.`DENDA`,\n"
                    + "  `view_e_sptpd`.`HARUS_DIBAYAR`,\n"
                    + "  `view_e_sptpd`.`NO_SSPD`,\n"
                    + "  `view_e_sptpd`.`NO_SPTPD`,\n"
                    + "  `view_e_sptpd`.`TYPE_PAJAK`,\n"
                    + "  `view_e_sptpd`.`TYPE_LAPORAN`,\n"
                    + "  `view_e_sptpd`.`TANGGAL_TERIMA`,\n"
                    + "  IFNULL(`reklame_permohonan`.`JENIS_PERMOHONAN`,'') AS JENIS_PERMOHONAN,\n"
                    + "  IFNULL(`reklame_skpd_main`.`STATUS`,'') AS STATUS,\n"
                    + "  CAST(IFNULL(`reklame_skpd_main`.`NOMER_PAJAK`,'') as UNSIGNED) AS NOMERPAJAK,\n"
                    + "  reklame_jbb.KODE_SKPD AS JBB_NO_SKPD,\n"
                    + "  reklame_denda.KODE_SKPD_DENDA AS DENDA_NO_SKPD,\n"
                    + "   jenis_ketetapan.JENIS_KETETAPAN_NAME  AS JNSKETETAPAN,\n"
                    + "  IFNULL(DATE(`integrasi_pembayaran_phr_bank`.`TGL_TX`),'') AS TGLBAYAR,\n"
                    + "  `tb_usaha`.`nama` AS JENISUSAHA,\n"
                    + "  `view_e_sptpd`.`SERVICE_TAX` AS TAX,\n"
                    + "  `integrasi_pembayaran_phr_bank`.`STS_REVERSAL` AS STSREVERSAL,\n"
                    + "  `integrasi_pembayaran_phr_bank`.`TAGIHAN` AS TAGIHAN,\n"
                    + "  IFNULL(DATE(`reklame_skpd_main`.`TANGGAL_MULAI_IJIN`),'') AS MULAI_IJIN,\n"
                    + "  IFNULL(DATE(`reklame_skpd_main`.`TANGGAL_SELESAI_IJIN`),'') AS AKHIR_IJIN,\n"
                    + "  tbrekperod.`NAME_REK_PERIODE` AS NMPERIODE,\n"
                    + "`reklame_skpd_main`.`DURASI` AS DURASIREK,\n"
                    + "  `reklame_skpd_main`.`SKPD_MAIN_ID` AS REKMAINSKPD,\n"
                    + "  `view_nama_badan`.`EMAIL`,\n"
                    + "  `view_nama_badan`.`ALAMAT_USAHA`,\n"
                    + "  kec.`NAMA_KECAM`,\n"
                    + "  kel.`NAMA_KELURAHAN`,\n"
                    + "  view_e_sptpd.`NO_SKPD`,\n"
                    + "  CAST(IFNULL(`reklame_skpd_main`.`NOMER_REGISTER`,'') as UNSIGNED) AS NOREGISTER,\n"
                    + "  reklame_skpd_main.REKLAME_ISI,\n"
                    + "  rekkat.`NAMA` AS REKKAT,\n"
                    + "  reklame_skpd_main.`KET`\n"
                    + " FROM view_e_sptpd \n"
                    + "INNER JOIN view_nama_badan \n"
                    + "   ON view_e_sptpd.ID_NAMA_BADAN =    view_nama_badan.BADAN_ID \n"
                    + "INNER JOIN `jenis_ketetapan`\n"
                    + "	ON `jenis_ketetapan`.`JENIS_KETETAPAN_ID` =    `view_e_sptpd`.`TYPE_LAPORAN`\n"
                    + "INNER JOIN `reklame_skpd_main`\n"
                    + "   ON `reklame_skpd_main`.`KODE_SKPD` = `view_e_sptpd`.`KODE_ID_ESPTPD` \n"
                    + "INNER JOIN `reklame_permohonan`\n"
                    + "   ON `reklame_skpd_main`.`JENIS_PERMOHONAN` = `reklame_permohonan`.`ID_PERMOHONAN`\n"
                    + " INNER JOIN `reklame_jbb`\n"
                    + "   ON `reklame_jbb`.`SKPD_MAIN_ID` =  `reklame_skpd_main`.`SKPD_MAIN_ID`\n"
                    + " INNER JOIN `reklame_denda`\n"
                    + "   ON `reklame_denda`.`SKPD_MAIN_ID` =  `reklame_skpd_main`.`SKPD_MAIN_ID`\n"
                    + " INNER JOIN `integrasi_pembayaran_phr_bank`\n"
                    + "	ON `integrasi_pembayaran_phr_bank`.`NO_ID` =    `view_e_sptpd`.`KODE_ID_ESPTPD`\n"
                    + " INNER JOIN `tb_usaha`\n"
                    + "	ON `tb_usaha`.`NOMOR` =    `view_nama_badan`.`KODE_JENIS_USAHA`\n"
                    + "INNER JOIN `reklame_periode` tbrekperod\n"
                    + "	ON tbrekperod.`REK_PERIODE_ID` = reklame_skpd_main.`REK_PERIODE_ID`\n"
                    + "INNER JOIN `reklame_skpd_detail` rekdetail\n"
                    + "	ON rekdetail.`SKPD_MAIN_ID` = reklame_skpd_main.`SKPD_MAIN_ID`\n" 
                    + "INNER JOIN  `hr_kecamatan` kec\n" 
                    + "	ON kec.`ID_KECAM` = rekdetail.`ID_KEC`\n" 
                    + "INNER JOIN `hr_kelurahan` kel\n" 
                    + "	ON kel.`ID_KELURAHAN` = rekdetail.`ID_KEL`\n"
                    + "INNER JOIN `reklame_kategori` rekkat\n" 
                    + "	ON `rekkat`.`ID_KATEGORI` = reklame_skpd_main.`ID_KATEGORI`"
                    + " WHERE   1=1 \n"
                    + whereClause + " \n"
                    + "GROUP BY KODE_ID_ESPTPD\n"
                    + " ) AS view_e_sptpd";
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
                HashMap<String, String> data = new HashMap<>();
                data.put("KODEESPTPD", rs.getString(fieldNames[FLD_KODE_ID_ESPTPD]));
                data.put("NPWPD", rs.getString(fieldNames[FLD_NPWPD]));
                data.put("BADANID", rs.getString(PstNamaBadan.fieldNames[PstNamaBadan.FLD_BADAN_ID]));
                data.put("KODEJENISUSAHA", rs.getString(PstNamaBadan.fieldNames[PstNamaBadan.FLD_KODE_JENIS_USAHA]));
                data.put("NAMABADAN", rs.getString(PstNamaBadan.fieldNames[PstNamaBadan.FLD_NAMA_BADAN]));
                data.put("MASAPAJAK", rs.getString(fieldNames[FLD_MASA_PAJAK]));
                data.put("TAHUNPAJAK", rs.getString(fieldNames[FLD_TAHUN_PAJAK]));
                data.put("JMLHPAJAK", rs.getString(fieldNames[FLD_JUMLAH_PAJAK]));
                data.put("DENDA", rs.getString(fieldNames[FLD_DENDA]));
                data.put("HARUSBAYAR", rs.getString(fieldNames[FLD_HARUS_DIBAYAR]));

                data.put("NOSSPD", rs.getString(fieldNames[FLD_NO_SSPD]));
                data.put("NOSPTPD", rs.getString(fieldNames[FLD_NO_SPTPD]));
                data.put("TYPEPAJAK", rs.getString(fieldNames[FLD_TYPE_PAJAK]));
                data.put("TYPELAPORAN", rs.getString(fieldNames[FLD_TYPE_LAPORAN]));
                data.put("TGLTERIMA", rs.getString(fieldNames[FLD_TANGGAL_TERIMA]));
                data.put("JNSPERMOHONANREK", rs.getString(PstReklamepermohonan.fieldNames[PstReklamepermohonan.FLD_JENIS_PERMOHONAN]));
                data.put("STATUSREK", rs.getString(PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_STATUS]));
                data.put("JBBNOSKPD", rs.getString(PstReklamepermohonan.fieldNames[PstReklamepermohonan.FLD_JENIS_PERMOHONAN]));
                data.put("STATUSREK", rs.getString(PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_STATUS]));
                data.put("JBB_NO_SKPD", rs.getString("JBB_NO_SKPD"));

                data.put("DENDA_NO_SKPD", rs.getString("DENDA_NO_SKPD"));
                data.put("NOMER_PAJAK", rs.getString("NOMERPAJAK"));
                data.put("TYPELAPORANNAMA", rs.getString(21));
                data.put("TGLTRANSAKSI", rs.getString(22));
                data.put("JNSUSAHA", rs.getString(23));
                data.put("SERVICESTAX", rs.getString(24));
                data.put("STSREVERSAL", rs.getString(25));
                data.put("JMLHBAYAR", rs.getString(26));
                data.put("MULAI_IJIN", rs.getString(27));
                data.put("AKHIR_IJIN", rs.getString(28));

                data.put("NMPERIODE", rs.getString(29));
                data.put("DURASIREK", rs.getString(30));
                data.put("REKMAINSKPD", rs.getString(31));

                data.put("NOMERPAJAK", rs.getString(18));
                data.put("EMAIL", rs.getString(32));
                data.put("ALAMATUSAHA", rs.getString(33));
                data.put("KEC", rs.getString(34));
                data.put("KEL", rs.getString(35));
                data.put("NOSKPD", rs.getString(36));
                data.put("NOREGISTER", rs.getString(37));
                data.put("ISIREK", rs.getString(38));
                data.put("KATREK", rs.getString(39));
                data.put("KET", rs.getString(40));
                lists.add(data);
            }
            rs.close();
            dbrs.closeConnection();
            return lists;
        } catch (Exception e) {
            System.out.println(e);
        } finally {
            DBResultSet.close(dbrs);
        }
        return new Vector();
    }

    public static int countAllKetetapan(int limitStart, int recordToGet, String whereClause, String order, String wrJthTempo) {
        int countData = 0;
        DBResultSet dbrs = null;
        String[] jthTempo = wrJthTempo.split(",");
        try {
            String sql = "SELECT "
                    + "  count(`" + TBL_ESPTPD + "`.`" + fieldNames[FLD_NPWPD] + "`)"
                    + " FROM " + PstESPTPD.TBL_ESPTPD + " \n"
                    + "INNER JOIN " + PstNamaBadan.TBL_NAMABADAN + " \n"
                    + "   ON " + PstESPTPD.TBL_ESPTPD + "." + PstESPTPD.fieldNames[PstESPTPD.FLD_ID_NAMA_BADAN] + " = "
                    + "   " + PstNamaBadan.TBL_NAMABADAN + "." + PstNamaBadan.fieldNames[PstNamaBadan.FLD_BADAN_ID] + " \n"
                    + " INNER JOIN `" + PstViewJenisKetetapan.TBL_JENIS_KETETAPAN + "`\n"
                    + "	ON `" + PstViewJenisKetetapan.TBL_JENIS_KETETAPAN + "`.`" + PstViewJenisKetetapan.fieldNames[PstViewJenisKetetapan.FLD_JENIS_KETETAPAN_ID] + "` = "
                    + "   `" + PstESPTPD.TBL_ESPTPD + "`.`" + PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_LAPORAN] + "`"
                    + "LEFT JOIN `" + PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN + "` "
                    + "   ON `" + PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN + "`.`" + PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_KODE_SKPD] + "` = "
                    + "`" + TBL_ESPTPD + "`.`" + fieldNames[FLD_KODE_ID_ESPTPD] + "` \n"
                    + "LEFT JOIN `" + PstReklamepermohonan.TBL_REKLAMEPERMOHONAN + "`\n"
                    + "   ON `" + PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN + "`.`" + PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_JENIS_PERMOHONAN] + "` = "
                    + "`" + PstReklamepermohonan.TBL_REKLAMEPERMOHONAN + "`.`" + PstReklamepermohonan.fieldNames[PstReklamepermohonan.FLD_ID_PERMOHONAN] + "`\n";
            sql += " LEFT JOIN `" + PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR + "`\n"
                    + "	ON `" + PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR + "`.`" + PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_NOID] + "` = "
                    + "   `" + PstESPTPD.TBL_ESPTPD + "`.`" + PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_ID_ESPTPD] + "`\n";
//                            " LEFT JOIN `"+PstReklame_jbb.TBL_REKLAME_JBB+"`\n" +
//                            "   ON `"+PstReklame_jbb.TBL_REKLAME_JBB+"`.`"+PstReklame_jbb.fieldNames[PstReklame_jbb.FLD_SKPD_MAIN_ID]+"` = "+
//                            " `"+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_SKPD_MAIN_ID]+"`\n" +
//                            " LEFT JOIN `"+PstReklamedenda.TBL_REKLAMEDENDA+"`\n" +
//                            "   ON `"+PstReklamedenda.TBL_REKLAMEDENDA+"`.`"+PstReklamedenda.fieldNames[PstReklamedenda.FLD_SKPD_MAIN_ID]+"` = "+
//                            " `"+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_SKPD_MAIN_ID]+"`\n";
            if (whereClause != null && whereClause.length() > 0) {
                sql = sql + " WHERE " + whereClause;
                //sql = sql + " AND "+PstNamaBadan.TBL_NAMABADAN+"."+PstNamaBadan.fieldNames[PstNamaBadan.FLD_KODE_JENIS_WP]+"!="+AppSetting.TYPE_REPORT_REKLAME+"";
                sql = sql + "  AND " + PstESPTPD.TBL_ESPTPD + ".`" + PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_ID_ESPTPD] + "` NOT IN (SELECT `" + PstReklame_jbb.fieldNames[PstReklame_jbb.FLD_KODE_SKPD] + "` FROM `" + PstReklame_jbb.TBL_REKLAME_JBB + "`)\n";
                sql = sql + "  AND " + PstESPTPD.TBL_ESPTPD + ".`" + PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_ID_ESPTPD] + "` NOT IN (SELECT `" + PstReklamedenda.fieldNames[PstReklamedenda.FLD_KODE_SKPD] + "`FROM `" + PstReklamedenda.TBL_REKLAMEDENDA + "`)\n";
                if (jthTempo[0].equals("4")) {
                    sql = sql + " AND (MONTH(" + PstESPTPD.TBL_ESPTPD + "." + PstESPTPD.fieldNames[PstESPTPD.FLD_JATUH_TEMPO] + ") = " + Integer.valueOf(jthTempo[1]) + "";
                    sql = sql + " AND YEAR(" + PstESPTPD.TBL_ESPTPD + "." + PstESPTPD.fieldNames[PstESPTPD.FLD_JATUH_TEMPO] + ") = " + Integer.valueOf(jthTempo[2]) + ")";
                }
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
                countData = rs.getInt(1);
            }
            rs.close();
            dbrs.closeConnection();
            return countData;
        } catch (Exception e) {
            System.out.println(e);
        } finally {
            DBResultSet.close(dbrs);
        }
        return countData;
    }

    //list join to Tb nama_badan for get abt jenis 
    public static Vector listBungaPiutang(int limitStart, int recordToGet, String whereClause, String order) {
        Vector lists = new Vector();
        DBResultSet dbrs = null;
        try {
            String sql = "SELECT\n"
                    + "" + PstESPTPD.TBL_ESPTPD + ".`" + PstESPTPD.fieldNames[PstESPTPD.FLD_NPWPD] + "`,\n"
                    + "" + PstESPTPD.TBL_ESPTPD + ".`" + PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_LAPORAN] + "`,\n"
                    + "" + PstNamaBadan.TBL_NAMABADAN + ".`" + PstNamaBadan.fieldNames[PstNamaBadan.FLD_NAMA_BADAN] + "`,\n"
                    + "" + PstNamaBadan.TBL_NAMABADAN + ".`" + PstNamaBadan.fieldNames[PstNamaBadan.FLD_ALAMAT_USAHA] + "`,\n"
                    + "" + PstESPTPD.TBL_ESPTPD + ".`" + PstESPTPD.fieldNames[PstESPTPD.FLD_TGL_INPUT] + "`,\n"
                    + "" + PstSubjenisusaha.TBL_SUBJENISUSAHA + ".`" + PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_NAMA] + "`,\n"
                    + "`" + PstJenisUsaha.TBL_JENIS_USAHA + "`.`" + PstJenisUsaha.fieldNames[PstJenisUsaha.FLD_NOMER] + "`,\n"
                    + "SUM(" + PstESPTPD.TBL_ESPTPD + ".`" + PstESPTPD.fieldNames[PstESPTPD.FLD_HARUS_DIBAYAR] + "`) AS total\n"
                    + "FROM " + PstNamaBadan.TBL_NAMABADAN + "\n"
                    + "INNER JOIN\n"
                    + "" + PstESPTPD.TBL_ESPTPD + "\n"
                    + "ON \n"
                    + "" + PstNamaBadan.TBL_NAMABADAN + ".`" + PstNamaBadan.fieldNames[PstNamaBadan.FLD_NPWPD] + "` = " + PstESPTPD.TBL_ESPTPD + ".`" + PstESPTPD.fieldNames[PstESPTPD.FLD_NPWPD] + "`\n"
                    + "INNER JOIN\n"
                    + "" + PstSubjenisusaha.TBL_SUBJENISUSAHA + "\n"
                    + "ON\n"
                    + "" + PstSubjenisusaha.TBL_SUBJENISUSAHA + ".`" + PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_NOMOR] + "` = " + PstNamaBadan.TBL_NAMABADAN + ".`" + PstNamaBadan.fieldNames[PstNamaBadan.FLD_KODE_JENIS_USAHA] + "`\n"
                    + "INNER JOIN\n"
                    + "`" + PstJenisUsaha.TBL_JENIS_USAHA + "`\n"
                    + "ON\n"
                    + "`" + PstJenisUsaha.TBL_JENIS_USAHA + "`.`" + PstJenisUsaha.fieldNames[PstJenisUsaha.FLD_NOMER] + "` = " + PstSubjenisusaha.TBL_SUBJENISUSAHA + ".`" + PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_KD1] + "`\n"
                    + "WHERE \n"
                    + "NOT EXISTS (SELECT*FROM `" + PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR + "` WHERE `" + PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR + "`.`NO_ID`=" + PstESPTPD.TBL_ESPTPD + ".`" + PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_ID_ESPTPD] + "`)\n"
                    + "AND " + PstNamaBadan.TBL_NAMABADAN + ".`" + PstNamaBadan.fieldNames[PstNamaBadan.FLD_PARENT_ID] + "` != 0\n";

            if (whereClause != null && whereClause.length() > 0) {
                sql = sql + " AND " + whereClause;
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
                ESPTPD entESPTPD = new ESPTPD();
                rtoPiutangBunga(rs, entESPTPD);
                lists.add(entESPTPD);
            }
            rs.close();
            dbrs.closeConnection();
            return lists;
        } catch (Exception e) {
            System.out.println(e);
        } finally {
            DBResultSet.close(dbrs);
        }
        return new Vector();
    }

    /**
     * get data tagihan 
     * @param limitStart -> mulai data di ambil
     * @param recordToGet -> jumlah yang di ambil
     * @param whereClause
     * @param order
     * @return 
     */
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
                ESPTPD entESPTPD = new ESPTPD();
                resultToObject(rs, entESPTPD);
                lists.add(entESPTPD);
            }
            rs.close();
            dbrs.closeConnection();
            return lists;
        } catch (Exception e) {
            System.out.println(e);
        } finally {
            DBResultSet.close(dbrs);
        }
        return new Vector();
    }

    /**
     * mengambil oid tagihan
     * @param limitStart
     * @param recordToGet
     * @param entESPTPD
     * @param WrKode
     * @return 
     */
    public static Vector getOid(int limitStart, int recordToGet, ESPTPD entESPTPD, String WrKode) {
        Vector lists = new Vector();
        DBResultSet dbrs = null;
        try {
            String sql = "SELECT "
                    + "`" + PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_ID_ESPTPD] + "`"
                    + "FROM `"+PstESPTPD.TBL_ESPTPD+"` "
                    + WrKode + " "
                    + "ORDER BY `"+fieldNames[FLD_KODE_ID_ESPTPD]+"` DESC LIMIT 1";
            dbrs = DBHandler.execQueryResult(sql);
            ResultSet rs = dbrs.getResultSet();
            while (rs.next()) {
                resultToObjectOid(rs, entESPTPD);
                lists.add(entESPTPD);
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

    /***
     * mencari tagihan
     * JOIN view_namabadan,jenis_ketetapan
     * @param limitStart
     * @param recordToGet
     * @param whereClause
     * @param order
     * @return 
     */
    public static Vector listJoinNamaBadanHash(int limitStart, int recordToGet, String whereClause, String order) {
        Vector lists = new Vector();
        DBResultSet dbrs = null;
        try {
            String sql = "SELECT\n"
                    + "`" + TBL_ESPTPD + "`.`" + fieldNames[FLD_NPWPD] + "`,\n"
                    + "`" + TBL_ESPTPD + "`.`" + fieldNames[FLD_TAHUN_PAJAK] + "`,\n"
                    + "`" + TBL_ESPTPD + "`.`" + fieldNames[FLD_MASA_PAJAK] + "`,\n"
                    + "`" + TBL_ESPTPD + "`.`" + fieldNames[FLD_HARUS_DIBAYAR] + "`,\n"
                    + "`" + TBL_ESPTPD + "`.`" + fieldNames[FLD_DENDA] + "`,\n"
                    + "`" + TBL_ESPTPD + "`.`" + fieldNames[FLD_TYPE_PAJAK] + "`,\n"
                    + "`" + TBL_ESPTPD + "`.`" + fieldNames[FLD_KODE_ID_ESPTPD] + "`,\n"
                    + "`" + TBL_ESPTPD + "`.`" + fieldNames[FLD_JATUH_TEMPO] + "`,\n"
                    + "`" + PstNamaBadan.TBL_NAMABADAN + "`.`" + PstNamaBadan.fieldNames[PstNamaBadan.FLD_NAMA_BADAN] + "`,\n"
                    + "`" + PstNamaBadan.TBL_NAMABADAN + "`.`" + PstNamaBadan.fieldNames[PstNamaBadan.FLD_NAMA] + "`,\n"
                    + "`" + PstNamaBadan.TBL_NAMABADAN + "`.`" + PstNamaBadan.fieldNames[PstNamaBadan.FLD_JENIS_USAHA] + "`,\n"
                    + "`" + PstNamaBadan.TBL_NAMABADAN + "`.`" + PstNamaBadan.fieldNames[PstNamaBadan.FLD_ALAMAT_USAHA] + "`,\n"
                    + "`" + TBL_ESPTPD + "`.`" + fieldNames[FLD_NO_SKPD] + "`,\n"
                    + "  jnsktp.`JENIS_KETETAPAN_NAME`,\n"
                    + "`" + TBL_ESPTPD + "`.`" + fieldNames[FLD_TYPE_LAPORAN] + "`\n"
                    + "FROM `" + TBL_ESPTPD + "`\n";
            sql += "INNER JOIN `" + PstNamaBadan.TBL_NAMABADAN + "`\n"
                    + " ON `" + TBL_ESPTPD + "`.`" + fieldNames[FLD_ID_NAMA_BADAN] + "` = `" + PstNamaBadan.TBL_NAMABADAN + "`.`" + PstNamaBadan.fieldNames[PstNamaBadan.FLD_BADAN_ID] + "`";
            sql += "INNER JOIN `jenis_ketetapan` jnsktp\n"
                    + " ON `jnsktp`.`JENIS_KETETAPAN_ID` = view_e_sptpd.`TYPE_LAPORAN`";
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
                HashMap<String, String> dataPAy = new HashMap<String, String>();
                dataPAy.put(fieldNames[FLD_NPWPD], rs.getString(fieldNames[FLD_NPWPD]));
                dataPAy.put(fieldNames[FLD_TAHUN_PAJAK], rs.getString(fieldNames[FLD_TAHUN_PAJAK]));
                dataPAy.put(fieldNames[FLD_MASA_PAJAK], rs.getString(fieldNames[FLD_MASA_PAJAK]));
                dataPAy.put(fieldNames[FLD_HARUS_DIBAYAR], rs.getString(fieldNames[FLD_HARUS_DIBAYAR]));
                dataPAy.put(fieldNames[FLD_DENDA], rs.getString(fieldNames[FLD_DENDA]));
                dataPAy.put(fieldNames[FLD_TYPE_PAJAK], rs.getString(fieldNames[FLD_TYPE_PAJAK]));
                dataPAy.put(fieldNames[FLD_KODE_ID_ESPTPD], rs.getString(fieldNames[FLD_KODE_ID_ESPTPD]));
                dataPAy.put(fieldNames[FLD_JATUH_TEMPO], rs.getString(fieldNames[FLD_JATUH_TEMPO]));
                dataPAy.put(PstNamaBadan.fieldNames[PstNamaBadan.FLD_NAMA_BADAN], rs.getString(PstNamaBadan.fieldNames[PstNamaBadan.FLD_NAMA_BADAN]));
                dataPAy.put(PstNamaBadan.fieldNames[PstNamaBadan.FLD_NAMA], rs.getString(PstNamaBadan.fieldNames[PstNamaBadan.FLD_NAMA]));

                dataPAy.put(PstNamaBadan.fieldNames[PstNamaBadan.FLD_ALAMAT_USAHA], rs.getString(PstNamaBadan.fieldNames[PstNamaBadan.FLD_ALAMAT_USAHA]));
                dataPAy.put(PstNamaBadan.fieldNames[PstNamaBadan.FLD_JENIS_USAHA], rs.getString(PstNamaBadan.fieldNames[PstNamaBadan.FLD_JENIS_USAHA]));
                dataPAy.put("NO_SKPD", rs.getString(fieldNames[FLD_NO_SKPD]));
                dataPAy.put("JNSKETETAPAN", rs.getString(14));
                dataPAy.put("TYPELAPORAN", rs.getString(15));
                lists.add(dataPAy);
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

    public static Vector getNoSkpd(int limitStart, int recordToGet, ESPTPD entESPTPD) {
        Vector lists = new Vector();
        DBResultSet dbrs = null;
        try {
            String sql = "SELECT\n"
                    + "`" + PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_ID_ESPTPD] + "`,\n"
                    + "`" + PstESPTPD.fieldNames[PstESPTPD.FLD_NO_SKPD] + "`,\n"
                    + "`" + PstESPTPD.fieldNames[PstESPTPD.FLD_NO_SPTPD] + "`\n"
                    + "FROM \n"
                    + "`" + PstESPTPD.TBL_ESPTPD + "`\n"
                    + "WHERE\n"
                    + "`" + PstESPTPD.fieldNames[PstESPTPD.FLD_NO_SKPD] + "` <> \"\" "
                    + "AND `" + PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_PAJAK] + "` = " + AppSetting.TYPE_REPORT_ABT + " "
                    + "ORDER BY \n"
                    + "`" + PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_ID_ESPTPD] + "` DESC LIMIT 1";
            dbrs = DBHandler.execQueryResult(sql);
            ResultSet rs = dbrs.getResultSet();
            while (rs.next()) {
                resultToObjectNoSkpd(rs, entESPTPD);
                lists.add(entESPTPD);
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

    public static Vector getNoSptd(int limitStart, int recordToGet, ESPTPD entESPTPD) {
        Vector lists = new Vector();
        DBResultSet dbrs = null;
        try {
            String sql = "SELECT\n"
                    + "`" + PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_ID_ESPTPD] + "`,\n"
                    + "`" + PstESPTPD.fieldNames[PstESPTPD.FLD_NO_SKPD] + "`,\n"
                    + "`" + PstESPTPD.fieldNames[PstESPTPD.FLD_NO_SPTPD] + "`\n"
                    + "FROM \n"
                    + "`" + PstESPTPD.TBL_ESPTPD + "`\n"
                    + "WHERE\n"
                    + "`" + PstESPTPD.fieldNames[PstESPTPD.FLD_NO_SPTPD] + "` <> \"\" "
                    + "AND `" + PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_PAJAK] + "` = " + AppSetting.TYPE_REPORT_PARKIR + " "
                    + "ORDER BY \n"
                    + "`" + PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_ID_ESPTPD] + "` DESC LIMIT 1";
            dbrs = DBHandler.execQueryResult(sql);
            ResultSet rs = dbrs.getResultSet();
            while (rs.next()) {
                resultToObjectNoSkpd(rs, entESPTPD);
                lists.add(entESPTPD);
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

    public static Vector listJoin(int limitStart, int recordToGet, String whereClause, String order) {
        Vector lists = new Vector();
        DBResultSet dbrs = null;
        try {
            String sql = "SELECT sptpd." + fieldNames[FLD_TGL_REKAM] + ","
                    + "sptpd." + fieldNames[FLD_ID_REKAM] + ","
                    + "sptpd." + fieldNames[FLD_NO_SPTPD] + ","
                    + "sptpd." + fieldNames[FLD_MASA_PAJAK] + ", "
                    + "sptpd." + fieldNames[FLD_TAHUN_PAJAK] + ","
                    + "sptpd." + fieldNames[FLD_JUMLAH_OMZET] + ", "
                    + "sptpd." + fieldNames[FLD_TARIF] + ","
                    + "sptpd." + fieldNames[FLD_JUMLAH_PAJAK] + ","
                    + "sptpd." + fieldNames[FLD_SERVICE_TAX] + ","
                    + "sptpd." + fieldNames[FLD_HARUS_DIBAYAR] + ","
                    + "sptpd." + fieldNames[FLD_NO_REKENING] + ","
                    + "sptpd." + fieldNames[FLD_KODE_LOKASI] + ","
                    + "sptpd." + fieldNames[FLD_KETERANGAN] + ","
                    + "sptpd." + fieldNames[FLD_NPWPD] + ", "
                    + "sptpd." + fieldNames[FLD_NIP_REKAM] + ", "
                    + "sptpd." + fieldNames[FLD_KODE_PAJAK] + ", "
                    + "sptpd." + fieldNames[FLD_KODE_LOKASI] + ","
                    + "sptpd." + fieldNames[FLD_NO_SUBREKENING] + " "
                    + "FROM " + PstAppUserWP.TBL_APPUSERWP + " viewUser "
                    + "INNER JOIN " + TBL_ESPTPD + " sptpd "
                    + "ON viewUser." + PstAppUserWP.fieldNames[PstAppUserWP.FLD_NPWPD] + "=sptpd." + fieldNames[FLD_NPWPD];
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
                ESPTPD entESPTPD = new ESPTPD();
                resultToObjectJoin(rs, entESPTPD);
                lists.add(entESPTPD);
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
     * mengecek apakah tagihan sudah ada
     * @param limitStart
     * @param recordToGet
     * @param whereClause
     * @param order
     * @return 
     */
    public static int checkExistData(int limitStart, int recordToGet, String whereClause, String order) {
        int countExistData = 0;
        DBResultSet dbrs = null;
        try {
            String sql = "SELECT COUNT(*) AS JUMLAH_DATA FROM view_all_simpatda "
                    + "INNER JOIN `"+TBL_ESPTPD+"` ON `"+TBL_ESPTPD+"`.`"+fieldNames[FLD_KODE_ID_ESPTPD]+"` = `view_all_simpatda`.`KODE_ID`";// + TBL_ESPTPD;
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
                countExistData = rs.getInt("JUMLAH_DATA");
            }
            rs.close();
            return countExistData;
        } catch (Exception e) {
            System.out.println(e);
        } finally {
            DBResultSet.close(dbrs);
        }
        return countExistData;
    }

    //All data pelaporan
    public double getJumlah(long typePajak, long jenisUsaha, String Periode, String Bulan, String WhClause) {
        DBResultSet dbrs = null;
        double result = 0;
        String DtPeriode = Periode + "-01-01";
        String whereClause = "";
        String WctypePajak = "";
        String WhClauseTime = "";
        if (WhClause.equals("20")) {
            WhClauseTime = "(`TGL_INPUT` between '" + DtPeriode + "' and now())";
        } else if (WhClause.equals("30")) {
            WhClauseTime = "`TGL_INPUT` like '%" + Periode + "-" + Bulan + "%'";
        }
        if (jenisUsaha != 0) {
            whereClause = "and `tb_usaha`.`kd1` = " + jenisUsaha + "";
        }
        if (typePajak != 0) {

            WctypePajak = " and `view_e_sptpd`.`TYPE_PAJAK`=" + typePajak;
        }
        try {
            String sql = "select sum(`HARUS_DIBAYAR`) AS JmlhBayar from `view_e_sptpd` \n"
                    + "inner join \n"
                    + "`tb_usaha`\n"
                    + "on `nomor` = `KODE_PAJAK`\n"
                    + "where "
                    + WhClauseTime + " " + whereClause + " " + WctypePajak;
            dbrs = DBHandler.execQueryResult(sql);
            ResultSet rs = dbrs.getResultSet();
            while (rs.next()) {
                result = rs.getDouble("JmlhBayar");
            }
            rs.close();
        } catch (Exception e) {
            System.out.println("err : " + e.toString());
        } finally {
            DBResultSet.close(dbrs);
            return result;
        }
    }

    //data Sudah bayar
    public double getSdhBayar(long typePajak, long jenisUsaha, String Periode, String Bulan, String WhClause) {
        DBResultSet dbrs = null;
        double result = 0;
        String DtPeriode = Periode + "-01-01";
        String whereClause = "";
        String WcTypPajak = "";
        String WhClauseTime = "";
        if (WhClause.equals("20")) {
            WhClauseTime = "(`integrasi_pembayaran_phr_bank`.`TGL_TX` between '" + DtPeriode + "' and now())";
        } else if (WhClause.equals("30")) {
            WhClauseTime = "`integrasi_pembayaran_phr_bank`.`TGL_TX` like '%" + Periode + "-" + Bulan + "%'";
        }
        if (jenisUsaha != 0) {
            whereClause = "and `tb_usaha`.`kd1` = " + jenisUsaha + "";
        }
        if (typePajak != 0) {
            WcTypPajak = " AND `view_e_sptpd`.`TYPE_PAJAK`= " + typePajak + " ";
        }
        try {
            String sql = "SELECT SUM(`integrasi_pembayaran_phr_bank`.`TAGIHAN`) AS JmlhBayar FROM \n"
                    + "`view_e_sptpd` \n"
                    + "INNER JOIN \n"
                    + "`tb_usaha`\n"
                    + "ON `nomor` = `KODE_PAJAK`\n"
                    + "INNER JOIN\n"
                    + "`integrasi_pembayaran_phr_bank`\n"
                    + "ON `NO_ID` = `KODE_ID_ESPTPD`\n"
                    + "WHERE\n"
                    + "`view_e_sptpd`.`STATUS_DOC` <> 2\n"
                    + "AND " + WhClauseTime + " " + whereClause + " " + WcTypPajak;
            dbrs = DBHandler.execQueryResult(sql);
            ResultSet rs = dbrs.getResultSet();
            while (rs.next()) {
                result = rs.getDouble("JmlhBayar");
            }
            rs.close();
        } catch (Exception e) {
            System.out.println("err : " + e.toString());
        } finally {
            DBResultSet.close(dbrs);
            return result;
        }
    }

    public static boolean checkOID(long entESPTPDId) {
        DBResultSet dbrs = null;
        boolean result = false;
        try {
            String sql = "SELECT * FROM " + TBL_ESPTPD + " WHERE "
                    + PstESPTPD.fieldNames[PstESPTPD.FLD_NPWPD] + " = " + entESPTPDId;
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
            String sql = "SELECT COUNT(" + PstESPTPD.fieldNames[PstESPTPD.FLD_NPWPD] + ") FROM " + TBL_ESPTPD;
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

    //select * from log_history_transaksi where id='10000091001201' and tahun='2017' and bulan='01';
    public static boolean getCountHistory(String id, String tahun, String bulan) {
        DBResultSet dbrs = null;
        boolean count = false;
        try {
            String sql = "SELECT (ID) FROM " + PstLogHistoryTransaksi.TBL_LOGHISTORYTRANSAKSI;
            sql = sql + " WHERE ID='" + id + "' AND TAHUN='" + tahun + "' AND BULAN='" + bulan + "'";
            dbrs = DBHandler.execQueryResult(sql);
            ResultSet rs = dbrs.getResultSet();

            while (rs.next()) {
                return count = true;
            }
            rs.close();
            return count;
        } catch (Exception e) {
            return count;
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
                    ESPTPD entESPTPD = (ESPTPD) list.get(ls);
                    if (oid == entESPTPD.getOID()) {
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

    public static long updateDataEsptpd(String tahun, String masaPajak, String npwpd, String namaFile) throws DBException {
        long hasil = 0;
        try {
            if (!tahun.equals("") && !masaPajak.equals("") && !npwpd.equals("") && !namaFile.equals("")) {
                String sql = "UPDATE " + TBL_ESPTPD + " SET FILE_DOKUMENT_UPLOAD='" + namaFile + "' WHERE NPWPD='" + npwpd + "' AND MASA_PAJAK='" + masaPajak + "' AND TAHUN_PAJAK='" + tahun + "'";
                int result = execUpdate(sql);
            }
        } catch (Exception e) {
        }
        return hasil;
    }

    public static boolean checkESPTDEXIST(String entESPTPDId) {
        DBResultSet dbrs = null;
        boolean result = false;
        try {
            String sql = "SELECT * FROM " + TBL_ESPTPD + " WHERE " + entESPTPDId;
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

    //add 170120 2017132
    public static long updateJatuhTempo(ESPTPD entESPTPD, String user, String userid) throws DBException {
        DBResultSet dbrs = null;
        try {
            if (entESPTPD.geteOid() != 0) {
                DateFormat format = new SimpleDateFormat("yyyy-MM-dd");
                String SqlUpdate = "";
                try {
                    Connection connection = null;
                    Statement statement = null;

                    connection = getConnection();
                    statement = getStatement(connection);
                    SimpleDateFormat simpledateformat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
                    SqlUpdate = ""
                            + "UPDATE view_e_sptpd SET "
                            + fieldNames[FLD_JATUH_TEMPO] + "= DATE_FORMAT('" + simpledateformat.format(entESPTPD.getJatuh_tempo()) + "', '%Y-%m-%d %T'),"
                            + fieldNames[FLD_TANGGAL_TERIMA] + "= DATE_FORMAT('" + simpledateformat.format(entESPTPD.getTanggal_terima()) + "', '%Y-%m-%d %T') "
                            + " WHERE "
                            + "KODE_ID_ESPTPD= " + entESPTPD.geteOid() + " ";

                    DBHandler.execUpdate(SqlUpdate);

                } catch (Exception e) {

                }
                String ditail = "Denda : " + entESPTPD.getEDenda() + " |Harus Bayar : " + entESPTPD.getEHarusBayar() + " ";
                String urlaction = "http://localhost:8080/dTaxintegration/PelaporanPajakHandler?command=" + Command.SAVE + "modul=" + Command.MOD_TANGGAL_TERIMA + "&DataOid=" + entESPTPD.getOID() + "";
                log_office logSysHistory = new log_office();
                logSysHistory.updatetLog(entESPTPD.getOID(), ditail, TBL_ESPTPD, user, urlaction, Long.parseLong(userid));
            }
        } catch (Exception e) {
            System.out.println("Exc in getListAP >>> " + e.toString());
        } finally {
            DBResultSet.close(dbrs);
        }
        return 0;
    }

    //menghapu tagihan 
    public static long delTagihan(String whereClause) {
        long result = 0;
        DBResultSet dbrs = null;
        try {
            String sql = "DELETE\n"
                    + "FROM\n"
                    + "  `" + TBL_ESPTPD + "`";
            if (whereClause != null && whereClause.length() > 0) {
                sql = sql + " WHERE " + whereClause;
            }
            DBHandler.execUpdate(sql);
            return 1;
        } catch (Exception e) {
            System.out.println(e);
        } finally {
            DBResultSet.close(dbrs);
        }
        return result;
    }

    //list detail reklme
    public static Vector listDetailReklame(int limitStart, int recordToGet, String whereClause, String order, String wrJthTempo) {
        Vector lists = new Vector();
        DBResultSet dbrs = null;
        String[] jthTempo = wrJthTempo.split(",");
        try {
            String sql = "SELECT "
                    + "  `" + TBL_ESPTPD + "`.`" + fieldNames[FLD_NPWPD] + "`,\n"
                    + "  `" + TBL_ESPTPD + "`.`" + fieldNames[FLD_KODE_ID_ESPTPD] + "`,\n"
                    + "  `" + PstNamaBadan.TBL_NAMABADAN + "`.`" + PstNamaBadan.fieldNames[PstNamaBadan.FLD_BADAN_ID] + "`,\n"
                    + "  `" + PstNamaBadan.TBL_NAMABADAN + "`.`" + PstNamaBadan.fieldNames[PstNamaBadan.FLD_KODE_JENIS_USAHA] + "`,\n"
                    + "  `" + PstNamaBadan.TBL_NAMABADAN + "`.`" + PstNamaBadan.fieldNames[PstNamaBadan.FLD_NAMA_BADAN] + "`,\n"
                    + "  `" + TBL_ESPTPD + "`.`" + fieldNames[FLD_MASA_PAJAK] + "`,\n"
                    + "  `" + TBL_ESPTPD + "`.`" + fieldNames[FLD_TAHUN_PAJAK] + "`,\n"
                    + "  `" + TBL_ESPTPD + "`.`" + fieldNames[FLD_JUMLAH_PAJAK] + "`,\n"
                    + "  `" + TBL_ESPTPD + "`.`" + fieldNames[FLD_DENDA] + "`,\n"
                    + "  `" + TBL_ESPTPD + "`.`" + fieldNames[FLD_HARUS_DIBAYAR] + "`,\n"
                    + "  `" + TBL_ESPTPD + "`.`" + fieldNames[FLD_NO_SSPD] + "`,\n"
                    + "  `" + TBL_ESPTPD + "`.`" + fieldNames[FLD_NO_SPTPD] + "`,\n"
                    + "  `" + TBL_ESPTPD + "`.`" + fieldNames[FLD_TYPE_PAJAK] + "`,\n"
                    + "  `" + TBL_ESPTPD + "`.`" + fieldNames[FLD_TYPE_LAPORAN] + "`,\n"
                    + "  `" + TBL_ESPTPD + "`.`" + fieldNames[FLD_TANGGAL_TERIMA] + "`,\n"
                    + "  IFNULL(`" + PstReklamepermohonan.TBL_REKLAMEPERMOHONAN + "`.`" + PstReklamepermohonan.fieldNames[PstReklamepermohonan.FLD_JENIS_PERMOHONAN] + "`,'') AS " + PstReklamepermohonan.fieldNames[PstReklamepermohonan.FLD_JENIS_PERMOHONAN] + ",\n"
                    + "  IFNULL(`" + PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN + "`.`" + PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_STATUS] + "`,'') AS " + PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_STATUS] + ",\n"
                    + "  IFNULL(`" + PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN + "`.`" + PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_NOMER_PAJAK] + "`,'') AS NOMERPAJAK,\n"
                    + "  " + PstReklame_jbb.TBL_REKLAME_JBB + "." + PstReklame_jbb.fieldNames[PstReklame_jbb.FLD_KODE_SKPD] + " AS JBB_NO_SKPD,\n"
                    + "  " + PstReklamedenda.TBL_REKLAMEDENDA + "." + PstReklamedenda.fieldNames[PstReklamedenda.FLD_KODE_SKPD] + " AS DENDA_NO_SKPD,\n"
                    + "   " + PstViewJenisKetetapan.TBL_JENIS_KETETAPAN + "." + PstViewJenisKetetapan.fieldNames[PstViewJenisKetetapan.FLD_JENIS_KETETAPAN] + ",\n"
                    + "  IFNULL(DATE(`" + PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR + "`.`" + PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_TGLTRANSAKSI] + "`),''),\n"
                    + "  `" + PstSubjenisusaha.TBL_SUBJENISUSAHA + "`.`" + PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_NAMA] + "`,\n"
                    + "  `" + TBL_ESPTPD + "`.`" + fieldNames[FLD_SERVICE_TAX] + "`,\n"
                    + "  `" + PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR + "`.`" + PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_STATUSREVERSAL] + "`,\n"
                    + "  `" + PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR + "`.`" + PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_TAGIHAN] + "`\n,"
                    + "  IFNULL(DATE(`" + PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN + "`.`" + PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_TANGGAL_MULAI_IJIN] + "`),'') AS MULAI_IJIN,\n"
                    + "  IFNULL(DATE(`" + PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN + "`.`" + PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_TANGGAL_SELESAI_IJIN] + "`),'') AS AKHIR_IJIN,\n"
                    + "  tbrekperod.`" + PstRekPeriode.fieldNames[PstRekPeriode.FLD_NAME_REK_PERIODE] + "` AS NMPERIODE,"
                    + "  `" + PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN + "`.`" + PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_DURASI] + "` AS DURASIREK,\n"
                    + "  `" + PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN + "`.`" + PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_SKPD_MAIN_ID] + "` AS REKMAINSKPD\n"
                    + " FROM " + PstESPTPD.TBL_ESPTPD + " \n"
                    + "INNER JOIN " + PstNamaBadan.TBL_NAMABADAN + " \n"
                    + "   ON " + PstESPTPD.TBL_ESPTPD + "." + PstESPTPD.fieldNames[PstESPTPD.FLD_ID_NAMA_BADAN] + " = "
                    + "   " + PstNamaBadan.TBL_NAMABADAN + "." + PstNamaBadan.fieldNames[PstNamaBadan.FLD_BADAN_ID] + " \n"
                    + "INNER JOIN `" + PstViewJenisKetetapan.TBL_JENIS_KETETAPAN + "`\n"
                    + "	ON `" + PstViewJenisKetetapan.TBL_JENIS_KETETAPAN + "`.`" + PstViewJenisKetetapan.fieldNames[PstViewJenisKetetapan.FLD_JENIS_KETETAPAN_ID] + "` = "
                    + "   `" + PstESPTPD.TBL_ESPTPD + "`.`" + PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_LAPORAN] + "`\n"
                    + "LEFT JOIN `" + PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN + "`\n"
                    + "   ON `" + PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN + "`.`" + PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_KODE_SKPD] + "` = "
                    + "`" + TBL_ESPTPD + "`.`" + fieldNames[FLD_KODE_ID_ESPTPD] + "` \n"
                    + "LEFT JOIN `" + PstReklamepermohonan.TBL_REKLAMEPERMOHONAN + "`\n"
                    + "   ON `" + PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN + "`.`" + PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_JENIS_PERMOHONAN] + "` = "
                    + "`" + PstReklamepermohonan.TBL_REKLAMEPERMOHONAN + "`.`" + PstReklamepermohonan.fieldNames[PstReklamepermohonan.FLD_ID_PERMOHONAN] + "`\n";
            sql += " LEFT JOIN `" + PstReklame_jbb.TBL_REKLAME_JBB + "`\n"
                    + "   ON `" + PstReklame_jbb.TBL_REKLAME_JBB + "`.`" + PstReklame_jbb.fieldNames[PstReklame_jbb.FLD_SKPD_MAIN_ID] + "` = "
                    + " `" + PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN + "`.`" + PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_SKPD_MAIN_ID] + "`\n";
            sql += " LEFT JOIN `" + PstReklamedenda.TBL_REKLAMEDENDA + "`\n"
                    + "   ON `" + PstReklamedenda.TBL_REKLAMEDENDA + "`.`" + PstReklamedenda.fieldNames[PstReklamedenda.FLD_SKPD_MAIN_ID] + "` = "
                    + " `" + PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN + "`.`" + PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_SKPD_MAIN_ID] + "`\n";
            sql += " LEFT JOIN `" + PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR + "`\n"
                    + "	ON `" + PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR + "`.`" + PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_NOID] + "` = "
                    + "   `" + PstESPTPD.TBL_ESPTPD + "`.`" + PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_ID_ESPTPD] + "`\n";
            sql += " INNER JOIN `" + PstSubjenisusaha.TBL_SUBJENISUSAHA + "`\n"
                    + "	ON `" + PstSubjenisusaha.TBL_SUBJENISUSAHA + "`.`" + PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_NOMOR] + "` = "
                    + "   `" + PstNamaBadan.TBL_NAMABADAN + "`.`" + PstNamaBadan.fieldNames[PstNamaBadan.FLD_KODE_JENIS_USAHA] + "`\n";
            sql += "LEFT JOIN `" + PstRekPeriode.TBL_REK_PERIODE + "` tbrekperod\n"
                    + "	ON tbrekperod.`" + PstRekPeriode.fieldNames[PstRekPeriode.FLD_REK_PERIODE_ID] + "` = "
                    + "" + PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN + ".`" + PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_REK_PERIODE_ID] + "`";
            if (whereClause != null && whereClause.length() > 0) {
                sql = sql + " WHERE " + whereClause;
                //sql = sql + " AND "+PstNamaBadan.TBL_NAMABADAN+"."+PstNamaBadan.fieldNames[PstNamaBadan.FLD_KODE_JENIS_WP]+"!="+AppSetting.TYPE_REPORT_REKLAME+"";
                if (jthTempo[0].equals("4")) {
                    sql = sql + " AND (MONTH(" + PstESPTPD.TBL_ESPTPD + "." + PstESPTPD.fieldNames[PstESPTPD.FLD_JATUH_TEMPO] + ") = " + Integer.valueOf(jthTempo[1]) + "";
                    sql = sql + " AND YEAR(" + PstESPTPD.TBL_ESPTPD + "." + PstESPTPD.fieldNames[PstESPTPD.FLD_JATUH_TEMPO] + ") = " + Integer.valueOf(jthTempo[2]) + ")";
                }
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
                HashMap<String, String> data = new HashMap<>();
                data.put("KODEESPTPD", rs.getString(fieldNames[FLD_KODE_ID_ESPTPD]));
                data.put("NPWPD", rs.getString(fieldNames[FLD_NPWPD]));
                data.put("BADANID", rs.getString(PstNamaBadan.fieldNames[PstNamaBadan.FLD_BADAN_ID]));
                data.put("KODEJENISUSAHA", rs.getString(PstNamaBadan.fieldNames[PstNamaBadan.FLD_KODE_JENIS_USAHA]));
                data.put("NAMABADAN", rs.getString(PstNamaBadan.fieldNames[PstNamaBadan.FLD_NAMA_BADAN]));
                data.put("MASAPAJAK", rs.getString(fieldNames[FLD_MASA_PAJAK]));
                data.put("TAHUNPAJAK", rs.getString(fieldNames[FLD_TAHUN_PAJAK]));
                data.put("JMLHPAJAK", rs.getString(fieldNames[FLD_JUMLAH_PAJAK]));
                data.put("DENDA", rs.getString(fieldNames[FLD_DENDA]));
                data.put("HARUSBAYAR", rs.getString(fieldNames[FLD_HARUS_DIBAYAR]));

                data.put("NOSSPD", rs.getString(fieldNames[FLD_NO_SSPD]));
                data.put("NOSPTPD", rs.getString(fieldNames[FLD_NO_SPTPD]));
                data.put("TYPEPAJAK", rs.getString(fieldNames[FLD_TYPE_PAJAK]));
                data.put("TYPELAPORAN", rs.getString(fieldNames[FLD_TYPE_LAPORAN]));
                data.put("TGLTERIMA", rs.getString(fieldNames[FLD_TANGGAL_TERIMA]));
                data.put("JNSPERMOHONANREK", rs.getString(PstReklamepermohonan.fieldNames[PstReklamepermohonan.FLD_JENIS_PERMOHONAN]));
                data.put("STATUSREK", rs.getString(PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_STATUS]));
                data.put("JBBNOSKPD", rs.getString(PstReklamepermohonan.fieldNames[PstReklamepermohonan.FLD_JENIS_PERMOHONAN]));
                data.put("STATUSREK", rs.getString(PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_STATUS]));
                data.put("JBB_NO_SKPD", rs.getString("JBB_NO_SKPD"));

                data.put("DENDA_NO_SKPD", rs.getString("DENDA_NO_SKPD"));
                data.put("NOMER_PAJAK", rs.getString("NOMERPAJAK"));
                data.put("TYPELAPORANNAMA", rs.getString(PstViewJenisKetetapan.fieldNames[PstViewJenisKetetapan.FLD_JENIS_KETETAPAN]));
                data.put("TGLTRANSAKSI", rs.getString(22));
                data.put("JNSUSAHA", rs.getString(23));
                data.put("SERVICESTAX", rs.getString(24));
                data.put("STSREVERSAL", rs.getString(25));
                data.put("JMLHBAYAR", rs.getString(26));
                data.put("MULAI_IJIN", rs.getString(27));
                data.put("AKHIR_IJIN", rs.getString(28));
                data.put("NMPERIODE", rs.getString(29));
                data.put("DURASIREK", rs.getString(30));
                data.put("REKMAINSKPD", rs.getString(31));
                lists.add(data);
            }
            rs.close();
            dbrs.closeConnection();
            return lists;
        } catch (Exception e) {
            System.out.println(e);
        } finally {
            DBResultSet.close(dbrs);
        }
        return new Vector();
    }

    //untuk pembuatan laporan
    //list all ketetapan reklame
    public static Vector getRekMain(int limitStart, int recordToGet, String whereClause, String order, String wrJthTempo) {
        Vector lists = new Vector();
        DBResultSet dbrs = null;
        String[] jthTempo = wrJthTempo.split(",");
        try {
            String sql = "SELECT\n"
                    + "IFNULL(tgh.`HARUS_DIBAYAR`,'0') AS pajak,\n"
                    + "IFNULL(rekdenda.`JUMLAH_DENDA`,'0'),\n"
                    + "rekjenis.`NAMA_REK_JENIS`,\n"
                    + "rekmain.`TANGGAL_SELESAI_IJIN`,\n"
                    + "rekmain.`NOMER_PAJAK`,\n"
                    + "rekmain.`LOKASI`,\n"
                    + "rekmain.`REKLAME_ISI`,\n"
                    + "IFNULL(rekmain.`SKPDKB_KD_PARENT`,'0'),\n"
                    + "IFNULL(rekmain.`SKPD_MAIN_ID`,'0'),\n"
                    + "IFNULL(rekjbb.`JBB_SETOR`,'0'),\n"
                    + "rekmain.`DURASI`,\n"
                    + "rekmain.`STATUS`\n"
                    + "FROM\n"
                    + "`reklame_skpd_detail` rekdetail\n"
                    + "INNER JOIN `reklame_skpd_main` rekmain\n"
                    + "ON rekmain.`SKPD_MAIN_ID` = rekdetail.`SKPD_MAIN_ID`\n"
                    + "INNER JOIN `reklame_denda` rekdenda\n"
                    + "ON rekdenda.`SKPD_MAIN_ID` = rekmain.`SKPD_MAIN_ID`\n"
                    + "INNER JOIN `reklame_jenis` rekjenis\n"
                    + "ON rekdetail.`REK_JENIS_ID` = rekjenis.`REK_JENIS_ID`\n";
            sql +=  "INNER JOIN `reklame_jbb` rekjbb\n"
                    + "ON rekjbb.`SKPD_MAIN_ID` = rekmain.`SKPD_MAIN_ID`";
            sql +=  "inner join `view_e_sptpd` tgh\n" +
                    "on tgh.`KODE_ID_ESPTPD` = rekmain.`KODE_SKPD`";
            
            if (whereClause != null && whereClause.length() > 0) {
                sql = sql + " WHERE " + whereClause +"\n";
            }
            sql += "GROUP BY rekmain.`SKPD_MAIN_ID`\n";
            if (order != null && order.length() > 0) {
                sql = sql + " ORDER BY " + order +"\n";
            }
            if (limitStart == 0 && recordToGet == 0) {
                sql = sql + "";
            } else {
                sql = sql + " LIMIT " + limitStart + "," + recordToGet;
            }
            dbrs = DBHandler.execQueryResult(sql);
            ResultSet rs = dbrs.getResultSet();
            while (rs.next()) {
                HashMap<String, String> data = new HashMap<>();
                data.put("PAJAK", rs.getString(1));
                data.put("DENDA", rs.getString(2));
                data.put("REKJENIS", rs.getString(3));
                data.put("TGlAKHIR", rs.getString(4));
                data.put("NOPAJAK", rs.getString(5));
                data.put("LOKASI", rs.getString(6));
                data.put("ISIREK", rs.getString(7));
                data.put("SKPDKBPARENT", rs.getString(8));
                data.put("SKPDMAINID", rs.getString(9));
                data.put("JBB", rs.getString(10));

                data.put("DURASI", rs.getString(11));
                data.put("STATUS", rs.getString(12));
                lists.add(data);
            }
            rs.close();
            dbrs.closeConnection();
            return lists;
        } catch (Exception e) {
            System.out.println(e);
        } finally {
            DBResultSet.close(dbrs);
        }
        return new Vector();
    }

    //list all ketetapan reklame
    public static Vector listTghRekSdhBayar(int limitStart, int recordToGet, String whereClause, String order, String wrJthTempo) {
        Vector lists = new Vector();
        DBResultSet dbrs = null;
        String[] jthTempo = wrJthTempo.split(",");
        try {
            String sql = "SELECT*FROM(SELECT "
                    + "  `" + TBL_ESPTPD + "`.`" + fieldNames[FLD_NPWPD] + "`,\n"
                    + "  `" + TBL_ESPTPD + "`.`" + fieldNames[FLD_KODE_ID_ESPTPD] + "`,\n"
                    + "  `" + PstNamaBadan.TBL_NAMABADAN + "`.`" + PstNamaBadan.fieldNames[PstNamaBadan.FLD_BADAN_ID] + "`,\n"
                    + "  `" + PstNamaBadan.TBL_NAMABADAN + "`.`" + PstNamaBadan.fieldNames[PstNamaBadan.FLD_KODE_JENIS_USAHA] + "`,\n"
                    + "  `" + PstNamaBadan.TBL_NAMABADAN + "`.`" + PstNamaBadan.fieldNames[PstNamaBadan.FLD_NAMA_BADAN] + "`,\n"
                    + "  `" + TBL_ESPTPD + "`.`" + fieldNames[FLD_MASA_PAJAK] + "`,\n"
                    + "  `" + TBL_ESPTPD + "`.`" + fieldNames[FLD_TAHUN_PAJAK] + "`,\n"
                    + "  `" + TBL_ESPTPD + "`.`" + fieldNames[FLD_JUMLAH_PAJAK] + "`,\n"
                    + "  `" + TBL_ESPTPD + "`.`" + fieldNames[FLD_DENDA] + "`,\n"
                    + "  `" + TBL_ESPTPD + "`.`" + fieldNames[FLD_HARUS_DIBAYAR] + "`,\n"
                    
                    + "  `" + TBL_ESPTPD + "`.`" + fieldNames[FLD_NO_SSPD] + "`,\n"
                    + "  `" + TBL_ESPTPD + "`.`" + fieldNames[FLD_NO_SPTPD] + "`,\n"
                    + "  `" + TBL_ESPTPD + "`.`" + fieldNames[FLD_TYPE_PAJAK] + "`,\n"
                    + "  `" + TBL_ESPTPD + "`.`" + fieldNames[FLD_TYPE_LAPORAN] + "`,\n"
                    + "  `" + TBL_ESPTPD + "`.`" + fieldNames[FLD_TANGGAL_TERIMA] + "`,\n"
                    + "  IFNULL(`" + PstReklamepermohonan.TBL_REKLAMEPERMOHONAN + "`.`" + PstReklamepermohonan.fieldNames[PstReklamepermohonan.FLD_JENIS_PERMOHONAN] + "`,'') AS " + PstReklamepermohonan.fieldNames[PstReklamepermohonan.FLD_JENIS_PERMOHONAN] + ",\n"
                    + "  IFNULL(`" + PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN + "`.`" + PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_STATUS] + "`,'') AS " + PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_STATUS] + ",\n"
                    + "  IFNULL(`" + PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN + "`.`" + PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_NOMER_PAJAK] + "`,'') AS NOMERPAJAK,\n"
                    + "  " + PstReklame_jbb.TBL_REKLAME_JBB + "." + PstReklame_jbb.fieldNames[PstReklame_jbb.FLD_KODE_SKPD] + " AS JBB_NO_SKPD,\n"
                    + "  " + PstReklamedenda.TBL_REKLAMEDENDA + "." + PstReklamedenda.fieldNames[PstReklamedenda.FLD_KODE_SKPD] + " AS DENDA_NO_SKPD,\n"
                    
                    + "   " + PstViewJenisKetetapan.TBL_JENIS_KETETAPAN + "." + PstViewJenisKetetapan.fieldNames[PstViewJenisKetetapan.FLD_JENIS_KETETAPAN] + ",\n"
                    + "  IFNULL(DATE(`" + PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR + "`.`" + PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_TGLTRANSAKSI] + "`),''),\n"
                    + "  `" + PstSubjenisusaha.TBL_SUBJENISUSAHA + "`.`" + PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_NAMA] + "`,\n"
                    + "  `" + TBL_ESPTPD + "`.`" + fieldNames[FLD_SERVICE_TAX] + "`,\n"
                    + "  `" + PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR + "`.`" + PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_STATUSREVERSAL] + "`,\n"
                    + "  `" + PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR + "`.`" + PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_TAGIHAN] + "`\n,"
                    + "  IFNULL(DATE(`" + PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN + "`.`" + PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_TANGGAL_MULAI_IJIN] + "`),'') AS MULAI_IJIN,\n"
                    + "  IFNULL(DATE(`" + PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN + "`.`" + PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_TANGGAL_SELESAI_IJIN] + "`),'') AS AKHIR_IJIN,\n"
                    + "  tbrekperod.`" + PstRekPeriode.fieldNames[PstRekPeriode.FLD_NAME_REK_PERIODE] + "` AS NMPERIODE,"
                    + "  `" + PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN + "`.`" + PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_DURASI] + "` AS DURASIREK,\n"
                    
                    + "  `" + PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN + "`.`" + PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_SKPD_MAIN_ID] + "` AS REKMAINSKPD,\n"
                    + "  `" + PstNamaBadan.TBL_NAMABADAN + "`.`" + PstNamaBadan.fieldNames[PstNamaBadan.FLD_EMAIL] + "`,\n"
                    + "  `" + PstNamaBadan.TBL_NAMABADAN + "`.`" + PstNamaBadan.fieldNames[PstNamaBadan.FLD_ALAMAT_USAHA] + "`,\n"
                    + "  `" + TBL_ESPTPD + "`.`" + fieldNames[FLD_NO_SKPD] + "`,\n"
                    + "  `" + PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN + "`.`" + PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_NOMER_REGISTER] + "`,\n"
                    + "  `" + TBL_ESPTPD + "`.`" + fieldNames[FLD_NO_SKPD] + "` AS TMP,\n"
                    + "  kec.`NAMA_KECAM`,\n"
                    + "  kel.`NAMA_KELURAHAN`,\n"
                    + "  `" + PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN + "`.`" + PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_REKLAME_ISI] + "`,\n"
                    + "  rekkat.`NAMA` AS REKKAT,\n"
                    
                    + "  IF(reklame_denda.`JUMLAH_DENDA` = 0,'2',IF(btk_denda.`NO_ID` IS NULL,'1','2')) AS STS_DENDA,\n" 
                    + "  IF(reklame_jbb.`JBB_SETOR` = 0,'2',IF(btk_jbb.`NO_ID` IS NULL,'1','2')) AS STS_JBB,"
                    + "  `" + PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN + "`.`" + PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_KET] + "` AS KET\n"
                    
                    + " FROM " + PstESPTPD.TBL_ESPTPD + " \n"
                    + "INNER JOIN " + PstNamaBadan.TBL_NAMABADAN + " \n"
                    + "   ON " + PstESPTPD.TBL_ESPTPD + "." + PstESPTPD.fieldNames[PstESPTPD.FLD_ID_NAMA_BADAN] + " = "
                    + "   " + PstNamaBadan.TBL_NAMABADAN + "." + PstNamaBadan.fieldNames[PstNamaBadan.FLD_BADAN_ID] + " \n"
                    + "INNER JOIN `" + PstViewJenisKetetapan.TBL_JENIS_KETETAPAN + "`\n"
                    + "	ON `" + PstViewJenisKetetapan.TBL_JENIS_KETETAPAN + "`.`" + PstViewJenisKetetapan.fieldNames[PstViewJenisKetetapan.FLD_JENIS_KETETAPAN_ID] + "` = "
                    + "   `" + PstESPTPD.TBL_ESPTPD + "`.`" + PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_LAPORAN] + "`\n"
                    + "INNER JOIN `" + PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN + "`\n"
                    + "   ON `" + PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN + "`.`" + PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_KODE_SKPD] + "` = "
                    + "`" + TBL_ESPTPD + "`.`" + fieldNames[FLD_KODE_ID_ESPTPD] + "` \n"
                    + "INNER JOIN `" + PstReklamepermohonan.TBL_REKLAMEPERMOHONAN + "`\n"
                    + "   ON `" + PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN + "`.`" + PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_JENIS_PERMOHONAN] + "` = "
                    + "`" + PstReklamepermohonan.TBL_REKLAMEPERMOHONAN + "`.`" + PstReklamepermohonan.fieldNames[PstReklamepermohonan.FLD_ID_PERMOHONAN] + "`\n";
            sql += " INNER JOIN `" + PstReklame_jbb.TBL_REKLAME_JBB + "`\n"
                    + "   ON `" + PstReklame_jbb.TBL_REKLAME_JBB + "`.`" + PstReklame_jbb.fieldNames[PstReklame_jbb.FLD_SKPD_MAIN_ID] + "` = "
                    + " `" + PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN + "`.`" + PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_SKPD_MAIN_ID] + "`\n";
            sql += " INNER JOIN `" + PstReklamedenda.TBL_REKLAMEDENDA + "`\n"
                    + "   ON `" + PstReklamedenda.TBL_REKLAMEDENDA + "`.`" + PstReklamedenda.fieldNames[PstReklamedenda.FLD_SKPD_MAIN_ID] + "` = "
                    + " `" + PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN + "`.`" + PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_SKPD_MAIN_ID] + "`\n";
            sql += " INNER JOIN `" + PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR + "`\n"
                    + "	ON `" + PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR + "`.`" + PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_NOID] + "` = "
                    + "   `" + PstESPTPD.TBL_ESPTPD + "`.`" + PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_ID_ESPTPD] + "`\n";
            sql += " INNER JOIN `" + PstSubjenisusaha.TBL_SUBJENISUSAHA + "`\n"
                    + "	ON `" + PstSubjenisusaha.TBL_SUBJENISUSAHA + "`.`" + PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_NOMOR] + "` = "
                    + "   `" + PstNamaBadan.TBL_NAMABADAN + "`.`" + PstNamaBadan.fieldNames[PstNamaBadan.FLD_KODE_JENIS_USAHA] + "`\n";
            sql += "INNER JOIN `" + PstRekPeriode.TBL_REK_PERIODE + "` tbrekperod\n"
                    + "	ON tbrekperod.`" + PstRekPeriode.fieldNames[PstRekPeriode.FLD_REK_PERIODE_ID] + "` = "
                    + "" + PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN + ".`" + PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_REK_PERIODE_ID] + "`\n";
            sql += "INNER JOIN `reklame_skpd_detail` rekdetail\n" +
                    "	on `rekdetail`.`SKPD_MAIN_ID` = reklame_skpd_main.`SKPD_MAIN_ID`\n";
            sql +=  "inner join  `hr_kecamatan` kec\n" +
                    "	on kec.`ID_KECAM` = rekdetail.`ID_KEC`\n";
            sql +=  "inner join `hr_kelurahan` kel\n" +
                    "	on kel.`ID_KELURAHAN` = rekdetail.`ID_KEL`\n";
            sql += "INNER JOIN `"+PstReklameKategori.TBL_REKLAME_KATEGORI+"` rekkat\n" +
                    "	ON `rekkat`.`"+PstReklameKategori.fieldNames[PstReklameKategori.FLD_ID_KATEGORI]+"` = "+
                    "" + PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN + ".`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_ID_KATEGORI]+"`";
            sql +=  "   LEFT JOIN `integrasi_pembayaran_phr_bank` btk_denda\n" +
                    "    ON `btk_denda`.`NO_ID` = `reklame_denda`.`KODE_SKPD_DENDA`\n";
            sql +=  "   LEFT JOIN `integrasi_pembayaran_phr_bank` btk_jbb\n" +
                    "    ON `btk_jbb`.`NO_ID` = `reklame_jbb`.`KODE_SKPD`\n";
            if (whereClause != null && whereClause.length() > 0) {
                sql = sql + " WHERE " + whereClause;
                //sql = sql + " AND "+PstNamaBadan.TBL_NAMABADAN+"."+PstNamaBadan.fieldNames[PstNamaBadan.FLD_KODE_JENIS_WP]+"!="+AppSetting.TYPE_REPORT_REKLAME+"";
                sql = sql + "  AND " + PstESPTPD.TBL_ESPTPD + ".`" + PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_ID_ESPTPD] + "` NOT IN (SELECT `" + PstReklame_jbb.fieldNames[PstReklame_jbb.FLD_KODE_SKPD] + "` FROM `" + PstReklame_jbb.TBL_REKLAME_JBB + "`)\n";
                sql = sql + "  AND " + PstESPTPD.TBL_ESPTPD + ".`" + PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_ID_ESPTPD] + "` NOT IN (SELECT `" + PstReklamedenda.fieldNames[PstReklamedenda.FLD_KODE_SKPD] + "`FROM `" + PstReklamedenda.TBL_REKLAMEDENDA + "`)\n";
                if (jthTempo[0].equals("4")) {
                    sql = sql + " AND (MONTH(" + PstESPTPD.TBL_ESPTPD + "." + PstESPTPD.fieldNames[PstESPTPD.FLD_JATUH_TEMPO] + ") = " + Integer.valueOf(jthTempo[1]) + "\n";
                    sql = sql + " AND YEAR(" + PstESPTPD.TBL_ESPTPD + "." + PstESPTPD.fieldNames[PstESPTPD.FLD_JATUH_TEMPO] + ") = " + Integer.valueOf(jthTempo[2]) + ")\n";
                }
            }
            sql += "GROUP BY "+PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_ID_ESPTPD] ;
            
            sql += ")AS DATA WHERE STS_DENDA = 2";
            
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
                HashMap<String, String> data = new HashMap<>();
                data.put("KODEESPTPD", rs.getString(fieldNames[FLD_KODE_ID_ESPTPD]));
                data.put("NPWPD", rs.getString(fieldNames[FLD_NPWPD]));
                data.put("BADANID", rs.getString(PstNamaBadan.fieldNames[PstNamaBadan.FLD_BADAN_ID]));
                data.put("KODEJENISUSAHA", rs.getString(PstNamaBadan.fieldNames[PstNamaBadan.FLD_KODE_JENIS_USAHA]));
                data.put("NAMABADAN", rs.getString(PstNamaBadan.fieldNames[PstNamaBadan.FLD_NAMA_BADAN]));
                data.put("MASAPAJAK", rs.getString(fieldNames[FLD_MASA_PAJAK]));
                data.put("TAHUNPAJAK", rs.getString(fieldNames[FLD_TAHUN_PAJAK]));
                data.put("JMLHPAJAK", rs.getString(fieldNames[FLD_JUMLAH_PAJAK]));
                data.put("DENDA", rs.getString(fieldNames[FLD_DENDA]));
                data.put("HARUSBAYAR", rs.getString(fieldNames[FLD_HARUS_DIBAYAR]));

                data.put("NOSSPD", rs.getString(fieldNames[FLD_NO_SSPD]));
                data.put("NOSPTPD", rs.getString(fieldNames[FLD_NO_SPTPD]));
                data.put("TYPEPAJAK", rs.getString(fieldNames[FLD_TYPE_PAJAK]));
                data.put("TYPELAPORAN", rs.getString(fieldNames[FLD_TYPE_LAPORAN]));
                data.put("TGLTERIMA", rs.getString(fieldNames[FLD_TANGGAL_TERIMA]));
                data.put("JNSPERMOHONANREK", rs.getString(PstReklamepermohonan.fieldNames[PstReklamepermohonan.FLD_JENIS_PERMOHONAN]));
                data.put("STATUSREK", rs.getString(PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_STATUS]));
                data.put("JBBNOSKPD", rs.getString(PstReklamepermohonan.fieldNames[PstReklamepermohonan.FLD_JENIS_PERMOHONAN]));
                data.put("STATUSREK", rs.getString(PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_STATUS]));
                data.put("JBB_NO_SKPD", rs.getString("JBB_NO_SKPD"));

                data.put("DENDA_NO_SKPD", rs.getString("DENDA_NO_SKPD"));
                data.put("NOMER_PAJAK", rs.getString("NOMERPAJAK"));
                data.put("TYPELAPORANNAMA", rs.getString(PstViewJenisKetetapan.fieldNames[PstViewJenisKetetapan.FLD_JENIS_KETETAPAN]));
                data.put("TGLTRANSAKSI", rs.getString(22));
                data.put("JNSUSAHA", rs.getString(23));
                data.put("SERVICESTAX", rs.getString(24));
                data.put("STSREVERSAL", rs.getString(25));
                data.put("JMLHBAYAR", rs.getString(26));
                data.put("MULAI_IJIN", rs.getString(27));
                data.put("AKHIR_IJIN", rs.getString(28));

                data.put("NMPERIODE", rs.getString(29));
                data.put("DURASIREK", rs.getString(30));
                data.put("REKMAINSKPD", rs.getString(31));

                data.put("NOMERPAJAK", rs.getString(18));
                data.put("EMAIL", rs.getString(32));
                data.put("ALAMATUSAHA", rs.getString(33));
                data.put("NOSKPD", rs.getString(34));
                data.put("NOREGISTER", rs.getString(35));
                data.put("KEC", rs.getString(37));
                data.put("KEL", rs.getString(38));
                data.put("REKISI", rs.getString(39));
                data.put("KATREK", rs.getString(40));
               
                data.put("KET", rs.getString(43));
                lists.add(data);
            }
            rs.close();
            dbrs.closeConnection();
            return lists;
        } catch (Exception e) {
            System.out.println(e);
        } finally {
            DBResultSet.close(dbrs);
        }
        return new Vector();
    }
    
    //list all ketetapan reklame 
    public static Vector ListJatuhTempo(int limitStart, int recordToGet, String whereClause, String order, String wrJthTempo) {
        Vector lists = new Vector();
        DBResultSet dbrs = null;
        String[] jthTempo = wrJthTempo.split(",");
        try {
            String sql = "SELECT "
                    + "  `" + TBL_ESPTPD + "`.`" + fieldNames[FLD_NPWPD] + "`,\n"
                    + "  `" + TBL_ESPTPD + "`.`" + fieldNames[FLD_KODE_ID_ESPTPD] + "`,\n"
                    + "  `" + PstNamaBadan.TBL_NAMABADAN + "`.`" + PstNamaBadan.fieldNames[PstNamaBadan.FLD_BADAN_ID] + "`,\n"
                    + "  `" + PstNamaBadan.TBL_NAMABADAN + "`.`" + PstNamaBadan.fieldNames[PstNamaBadan.FLD_KODE_JENIS_USAHA] + "`,\n"
                    + "  `" + PstNamaBadan.TBL_NAMABADAN + "`.`" + PstNamaBadan.fieldNames[PstNamaBadan.FLD_NAMA_BADAN] + "`,\n"
                    + "  `" + TBL_ESPTPD + "`.`" + fieldNames[FLD_MASA_PAJAK] + "`,\n"
                    + "  `" + TBL_ESPTPD + "`.`" + fieldNames[FLD_TAHUN_PAJAK] + "`,\n"
                    + "  `" + TBL_ESPTPD + "`.`" + fieldNames[FLD_JUMLAH_PAJAK] + "`,\n"
                    + "  `" + TBL_ESPTPD + "`.`" + fieldNames[FLD_DENDA] + "`,\n"
                    + "  `" + TBL_ESPTPD + "`.`" + fieldNames[FLD_HARUS_DIBAYAR] + "`,\n"
                    
                    + "  `" + TBL_ESPTPD + "`.`" + fieldNames[FLD_NO_SSPD] + "`,\n"
                    + "  `" + TBL_ESPTPD + "`.`" + fieldNames[FLD_NO_SPTPD] + "`,\n"
                    + "  `" + TBL_ESPTPD + "`.`" + fieldNames[FLD_TYPE_PAJAK] + "`,\n"
                    + "  `" + TBL_ESPTPD + "`.`" + fieldNames[FLD_TYPE_LAPORAN] + "`,\n"
                    + "  `" + TBL_ESPTPD + "`.`" + fieldNames[FLD_TANGGAL_TERIMA] + "`,\n"
                    + "  IFNULL(`" + PstReklamepermohonan.TBL_REKLAMEPERMOHONAN + "`.`" + PstReklamepermohonan.fieldNames[PstReklamepermohonan.FLD_JENIS_PERMOHONAN] + "`,'') AS " + PstReklamepermohonan.fieldNames[PstReklamepermohonan.FLD_JENIS_PERMOHONAN] + ",\n"
                    + "  IFNULL(`" + PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN + "`.`" + PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_STATUS] + "`,'') AS " + PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_STATUS] + ",\n"
                    + "  IFNULL(`" + PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN + "`.`" + PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_NOMER_PAJAK] + "`,'') AS NOMERPAJAK,\n"
                    + "  " + PstReklame_jbb.TBL_REKLAME_JBB + "." + PstReklame_jbb.fieldNames[PstReklame_jbb.FLD_KODE_SKPD] + " AS JBB_NO_SKPD,\n"
                    + "  " + PstReklamedenda.TBL_REKLAMEDENDA + "." + PstReklamedenda.fieldNames[PstReklamedenda.FLD_KODE_SKPD] + " AS DENDA_NO_SKPD,\n"
                    
                    + "   " + PstViewJenisKetetapan.TBL_JENIS_KETETAPAN + "." + PstViewJenisKetetapan.fieldNames[PstViewJenisKetetapan.FLD_JENIS_KETETAPAN] + ",\n"
                    + "  IFNULL(DATE(`" + PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR + "`.`" + PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_TGLTRANSAKSI] + "`),''),\n"
                    + "  `" + PstSubjenisusaha.TBL_SUBJENISUSAHA + "`.`" + PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_NAMA] + "`,\n"
                    + "  `" + TBL_ESPTPD + "`.`" + fieldNames[FLD_SERVICE_TAX] + "`,\n"
                    + "  `" + PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR + "`.`" + PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_STATUSREVERSAL] + "`,\n"
                    + "  `" + PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR + "`.`" + PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_TAGIHAN] + "`\n,"
                    + "  IFNULL(DATE(`" + PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN + "`.`" + PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_TANGGAL_MULAI_IJIN] + "`),'') AS MULAI_IJIN,\n"
                    + "  IFNULL(DATE(`" + PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN + "`.`" + PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_TANGGAL_SELESAI_IJIN] + "`),'') AS AKHIR_IJIN,\n"
                    + "  tbrekperod.`" + PstRekPeriode.fieldNames[PstRekPeriode.FLD_NAME_REK_PERIODE] + "` AS NMPERIODE,"
                    + "  `" + PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN + "`.`" + PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_DURASI] + "` AS DURASIREK,\n"
                    
                    + "  `" + PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN + "`.`" + PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_SKPD_MAIN_ID] + "` AS REKMAINSKPD,\n"
                    + "  `" + PstNamaBadan.TBL_NAMABADAN + "`.`" + PstNamaBadan.fieldNames[PstNamaBadan.FLD_EMAIL] + "`,\n"
                    + "  `" + PstNamaBadan.TBL_NAMABADAN + "`.`" + PstNamaBadan.fieldNames[PstNamaBadan.FLD_ALAMAT_USAHA] + "`,\n"
                    + "  `" + TBL_ESPTPD + "`.`" + fieldNames[FLD_NO_SKPD] + "`,\n"
                    + "  `" + PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN + "`.`" + PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_NOMER_REGISTER] + "`,\n"
                    + "  `" + TBL_ESPTPD + "`.`" + fieldNames[FLD_NO_SKPD] + "` AS TMP,\n"
                    + "  kec.`NAMA_KECAM`,\n"
                    + "  kel.`NAMA_KELURAHAN`,\n"
                    + "  `" + PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN + "`.`" + PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_REKLAME_ISI] + "`,\n"
                    + "  rekkat.`NAMA` AS REKKAT\n"
                    
                    + " FROM " + PstESPTPD.TBL_ESPTPD + " \n"
                    + "INNER JOIN " + PstNamaBadan.TBL_NAMABADAN + " \n"
                    + "   ON " + PstESPTPD.TBL_ESPTPD + "." + PstESPTPD.fieldNames[PstESPTPD.FLD_ID_NAMA_BADAN] + " = "
                    + "   " + PstNamaBadan.TBL_NAMABADAN + "." + PstNamaBadan.fieldNames[PstNamaBadan.FLD_BADAN_ID] + " \n"
                    + "INNER JOIN `" + PstViewJenisKetetapan.TBL_JENIS_KETETAPAN + "`\n"
                    + "	ON `" + PstViewJenisKetetapan.TBL_JENIS_KETETAPAN + "`.`" + PstViewJenisKetetapan.fieldNames[PstViewJenisKetetapan.FLD_JENIS_KETETAPAN_ID] + "` = "
                    + "   `" + PstESPTPD.TBL_ESPTPD + "`.`" + PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_LAPORAN] + "`\n"
                    + "INNER JOIN `" + PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN + "`\n"
                    + "   ON `" + PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN + "`.`" + PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_KODE_SKPD] + "` = "
                    + "`" + TBL_ESPTPD + "`.`" + fieldNames[FLD_KODE_ID_ESPTPD] + "` \n"
                    + "INNER JOIN `" + PstReklamepermohonan.TBL_REKLAMEPERMOHONAN + "`\n"
                    + "   ON `" + PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN + "`.`" + PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_JENIS_PERMOHONAN] + "` = "
                    + "`" + PstReklamepermohonan.TBL_REKLAMEPERMOHONAN + "`.`" + PstReklamepermohonan.fieldNames[PstReklamepermohonan.FLD_ID_PERMOHONAN] + "`\n";
            sql += " INNER JOIN `" + PstReklame_jbb.TBL_REKLAME_JBB + "`\n"
                    + "   ON `" + PstReklame_jbb.TBL_REKLAME_JBB + "`.`" + PstReklame_jbb.fieldNames[PstReklame_jbb.FLD_SKPD_MAIN_ID] + "` = "
                    + " `" + PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN + "`.`" + PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_SKPD_MAIN_ID] + "`\n";
            sql += " INNER JOIN `" + PstReklamedenda.TBL_REKLAMEDENDA + "`\n"
                    + "   ON `" + PstReklamedenda.TBL_REKLAMEDENDA + "`.`" + PstReklamedenda.fieldNames[PstReklamedenda.FLD_SKPD_MAIN_ID] + "` = "
                    + " `" + PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN + "`.`" + PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_SKPD_MAIN_ID] + "`\n";
            sql += " INNER JOIN `" + PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR + "`\n"
                    + "	ON `" + PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR + "`.`" + PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_NOID] + "` = "
                    + "   `" + PstESPTPD.TBL_ESPTPD + "`.`" + PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_ID_ESPTPD] + "`\n";
            sql += " INNER JOIN `" + PstSubjenisusaha.TBL_SUBJENISUSAHA + "`\n"
                    + "	ON `" + PstSubjenisusaha.TBL_SUBJENISUSAHA + "`.`" + PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_NOMOR] + "` = "
                    + "   `" + PstNamaBadan.TBL_NAMABADAN + "`.`" + PstNamaBadan.fieldNames[PstNamaBadan.FLD_KODE_JENIS_USAHA] + "`\n";
            sql += "INNER JOIN `" + PstRekPeriode.TBL_REK_PERIODE + "` tbrekperod\n"
                    + "	ON tbrekperod.`" + PstRekPeriode.fieldNames[PstRekPeriode.FLD_REK_PERIODE_ID] + "` = "
                    + "" + PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN + ".`" + PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_REK_PERIODE_ID] + "`\n";
            sql += "INNER JOIN `reklame_skpd_detail` rekdetail\n" +
                    "	on `rekdetail`.`SKPD_MAIN_ID` = reklame_skpd_main.`SKPD_MAIN_ID`\n";
            sql +=  "inner join  `hr_kecamatan` kec\n" +
                    "	on kec.`ID_KECAM` = rekdetail.`ID_KEC`\n";
            sql +=  "inner join `hr_kelurahan` kel\n" +
                    "	on kel.`ID_KELURAHAN` = rekdetail.`ID_KEL`\n";
            sql += "INNER JOIN `"+PstReklameKategori.TBL_REKLAME_KATEGORI+"` rekkat\n" +
                    "	ON `rekkat`.`"+PstReklameKategori.fieldNames[PstReklameKategori.FLD_ID_KATEGORI]+"` = "+
                    "" + PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN + ".`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_ID_KATEGORI]+"`";
            if (whereClause != null && whereClause.length() > 0) {
                sql = sql + " WHERE " + whereClause;
                //sql = sql + " AND "+PstNamaBadan.TBL_NAMABADAN+"."+PstNamaBadan.fieldNames[PstNamaBadan.FLD_KODE_JENIS_WP]+"!="+AppSetting.TYPE_REPORT_REKLAME+"";
                sql = sql + "  AND " + PstESPTPD.TBL_ESPTPD + ".`" + PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_ID_ESPTPD] + "` NOT IN (SELECT `" + PstReklame_jbb.fieldNames[PstReklame_jbb.FLD_KODE_SKPD] + "` FROM `" + PstReklame_jbb.TBL_REKLAME_JBB + "`)\n";
                sql = sql + "  AND " + PstESPTPD.TBL_ESPTPD + ".`" + PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_ID_ESPTPD] + "` NOT IN (SELECT `" + PstReklamedenda.fieldNames[PstReklamedenda.FLD_KODE_SKPD] + "`FROM `" + PstReklamedenda.TBL_REKLAMEDENDA + "`)\n";
                if (jthTempo[0].equals("4")) {
                    sql = sql + " AND (MONTH(" + PstESPTPD.TBL_ESPTPD + "." + PstESPTPD.fieldNames[PstESPTPD.FLD_JATUH_TEMPO] + ") = " + Integer.valueOf(jthTempo[1]) + "\n";
                    sql = sql + " AND YEAR(" + PstESPTPD.TBL_ESPTPD + "." + PstESPTPD.fieldNames[PstESPTPD.FLD_JATUH_TEMPO] + ") = " + Integer.valueOf(jthTempo[2]) + ")\n";
                }
            }
            sql += "GROUP BY "+PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_ID_ESPTPD];
            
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
                HashMap<String, String> data = new HashMap<>();
                data.put("KODEESPTPD", rs.getString(fieldNames[FLD_KODE_ID_ESPTPD]));
                data.put("NPWPD", rs.getString(fieldNames[FLD_NPWPD]));
                data.put("BADANID", rs.getString(PstNamaBadan.fieldNames[PstNamaBadan.FLD_BADAN_ID]));
                data.put("KODEJENISUSAHA", rs.getString(PstNamaBadan.fieldNames[PstNamaBadan.FLD_KODE_JENIS_USAHA]));
                data.put("NAMABADAN", rs.getString(PstNamaBadan.fieldNames[PstNamaBadan.FLD_NAMA_BADAN]));
                data.put("MASAPAJAK", rs.getString(fieldNames[FLD_MASA_PAJAK]));
                data.put("TAHUNPAJAK", rs.getString(fieldNames[FLD_TAHUN_PAJAK]));
                data.put("JMLHPAJAK", rs.getString(fieldNames[FLD_JUMLAH_PAJAK]));
                data.put("DENDA", rs.getString(fieldNames[FLD_DENDA]));
                data.put("HARUSBAYAR", rs.getString(fieldNames[FLD_HARUS_DIBAYAR]));

                data.put("NOSSPD", rs.getString(fieldNames[FLD_NO_SSPD]));
                data.put("NOSPTPD", rs.getString(fieldNames[FLD_NO_SPTPD]));
                data.put("TYPEPAJAK", rs.getString(fieldNames[FLD_TYPE_PAJAK]));
                data.put("TYPELAPORAN", rs.getString(fieldNames[FLD_TYPE_LAPORAN]));
                data.put("TGLTERIMA", rs.getString(fieldNames[FLD_TANGGAL_TERIMA]));
                data.put("JNSPERMOHONANREK", rs.getString(PstReklamepermohonan.fieldNames[PstReklamepermohonan.FLD_JENIS_PERMOHONAN]));
                data.put("STATUSREK", rs.getString(PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_STATUS]));
                data.put("JBBNOSKPD", rs.getString(PstReklamepermohonan.fieldNames[PstReklamepermohonan.FLD_JENIS_PERMOHONAN]));
                data.put("STATUSREK", rs.getString(PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_STATUS]));
                data.put("JBB_NO_SKPD", rs.getString("JBB_NO_SKPD"));

                data.put("DENDA_NO_SKPD", rs.getString("DENDA_NO_SKPD"));
                data.put("NOMER_PAJAK", rs.getString("NOMERPAJAK"));
                data.put("TYPELAPORANNAMA", rs.getString(PstViewJenisKetetapan.fieldNames[PstViewJenisKetetapan.FLD_JENIS_KETETAPAN]));
                data.put("TGLTRANSAKSI", rs.getString(22));
                data.put("JNSUSAHA", rs.getString(23));
                data.put("SERVICESTAX", rs.getString(24));
                data.put("STSREVERSAL", rs.getString(25));
                data.put("JMLHBAYAR", rs.getString(26));
                data.put("MULAI_IJIN", rs.getString(27));
                data.put("AKHIR_IJIN", rs.getString(28));

                data.put("NMPERIODE", rs.getString(29));
                data.put("DURASIREK", rs.getString(30));
                data.put("REKMAINSKPD", rs.getString(31));

                data.put("NOMERPAJAK", rs.getString(18));
                data.put("EMAIL", rs.getString(32));
                data.put("ALAMATUSAHA", rs.getString(33));
                data.put("NOSKPD", rs.getString(34));
                data.put("NOREGISTER", rs.getString(35));
                data.put("KEC", rs.getString(37));
                data.put("KEL", rs.getString(38));
                data.put("REKISI", rs.getString(39));
                data.put("KATREK", rs.getString(40));
                lists.add(data);
            }
            rs.close();
            dbrs.closeConnection();
            return lists;
        } catch (Exception e) {
            System.out.println(e);
        } finally {
            DBResultSet.close(dbrs);
        }
        return new Vector();
    }

    //list all ketetapan reklame
    //kurang bayar ada pada kolom terpisah
    public static Vector listTghRekPendimuka(int limitStart, int recordToGet, String whereClause, String order, String wrJthTempo) {
        Vector lists = new Vector();
        DBResultSet dbrs = null;
        String[] jthTempo = wrJthTempo.split(",");
        try {
            String sql = ""+
                    "SELECT\n" +
                    
                    "NPWPD,\n" +
                    "KODE_ID_ESPTPD,\n" +
                    "BADAN_ID,\n" +
                    "KODE_JENIS_USAHA,\n" +
                    "NAMA_BADAN,\n" +
                    "MASA_PAJAK,\n" +
                    "TAHUN_PAJAK,\n" +
                    "JUMLAH_PAJAK,\n" +
                    "HARUS_DIBAYAR,\n" +
                    "NO_SSPD,\n" +
                    
                    "DENDA,\n" +
                    "HARUS_DIBAYAR,\n" +
                    "NO_SSPD,\n" +
                    "NO_SPTPD,\n" +
                    "TYPE_PAJAK,\n" +
                    "TYPE_LAPORAN,\n" +
                    "TANGGAL_TERIMA,\n" +
                    "JENIS_PERMOHONAN,\n" +
                    "STATUS,\n" +
                    "CAST(NOMERPAJAK AS UNSIGNED) as NOMERPAJAK,\n" +
                    
                    "JBB_NO_SKPD,\n" +
                    "DENDA_NO_SKPD,\n" +
                    "JENIS_KETETAPAN_NAME,\n" +
                    "TGL_BAYAR,\n" +
                    "nama,\n" +
                    "SERVICE_TAX,\n" +
                    "STS_REVERSAL,\n" +
                    "TAGIHAN,\n" +
                    "MULAI_IJIN,\n" +
                    "AKHIR_IJIN,\n" +
                    
                    "DURASIREK,\n" +
                    "REKMAINSKPD,\n" +
                    "EMAIL,\n" +
                    "ALAMAT_USAHA,\n" +
                    "NO_SKPD,\n" +
                    "NOMER_REGISTER,\n" +
                    "NAMA_KECAM,\n" +
                    "NAMA_KELURAHAN,\n" +
                    "QTY_PERIODE,\n" +
                    "NO_SKPD_DIV,\n" +
                    
                    "SUM(KURANG_BAYAR)\n" +
                    "FROM\n" +
                    "(\n" +
                    "SELECT   \n" +
                    "  `view_e_sptpd`.`NPWPD`,\n" +
                    "  `view_e_sptpd`.`KODE_ID_ESPTPD`,\n" +
                    "  `view_nama_badan`.`BADAN_ID`,\n" +
                    "  `view_nama_badan`.`KODE_JENIS_USAHA`,\n" +
                    "  `view_nama_badan`.`NAMA_BADAN`,\n" +
                    "  `view_e_sptpd`.`MASA_PAJAK`,\n" +
                    "  `view_e_sptpd`.`TAHUN_PAJAK`,\n" +
                    "  `view_e_sptpd`.`JUMLAH_PAJAK`,\n" +
                    "  `view_e_sptpd`.`DENDA`,\n" +
                    "  `view_e_sptpd`.`HARUS_DIBAYAR`,\n" +
                    "  `view_e_sptpd`.`NO_SSPD`,\n" +
                    "  `view_e_sptpd`.`NO_SPTPD`,\n" +
                    "  `view_e_sptpd`.`TYPE_PAJAK`,\n" +
                    "  `view_e_sptpd`.`TYPE_LAPORAN`,\n" +
                    "  `view_e_sptpd`.`TANGGAL_TERIMA`,\n" +
                    "  IFNULL(`reklame_permohonan`.`JENIS_PERMOHONAN`,'') AS JENIS_PERMOHONAN,\n" +
                    "  IFNULL(`reklame_skpd_main`.`STATUS`,'') AS STATUS,\n" +
                    "  IFNULL(`reklame_skpd_main`.`NOMER_PAJAK`,'') AS NOMERPAJAK,\n" +
                    "  reklame_jbb.KODE_SKPD AS JBB_NO_SKPD,\n" +
                    "  reklame_denda.KODE_SKPD_DENDA AS DENDA_NO_SKPD,\n" +
                    "   jenis_ketetapan.JENIS_KETETAPAN_NAME,\n" +
                    "  IFNULL(DATE(`integrasi_pembayaran_phr_bank`.`TGL_TX`),'') AS TGL_BAYAR,\n" +
                    "  `tb_usaha`.`nama`,\n" +
                    "  `view_e_sptpd`.`SERVICE_TAX`,\n" +
                    "  `integrasi_pembayaran_phr_bank`.`STS_REVERSAL`,\n" +
                    "  `integrasi_pembayaran_phr_bank`.`TAGIHAN`\n" +
                    ",  IFNULL(DATE(`reklame_skpd_main`.`TANGGAL_MULAI_IJIN`),'') AS MULAI_IJIN,\n" +
                    "  IFNULL(DATE(`reklame_skpd_main`.`TANGGAL_SELESAI_IJIN`),'') AS AKHIR_IJIN,\n" +
                    "  tbrekperod.`NAME_REK_PERIODE` AS NMPERIODE,  `reklame_skpd_main`.`DURASI` AS DURASIREK,\n" +
                    "  `reklame_skpd_main`.`SKPD_MAIN_ID` AS REKMAINSKPD,\n" +
                    "  `view_nama_badan`.`EMAIL`,\n" +
                    "  `view_nama_badan`.`ALAMAT_USAHA`,\n" +
                    "  `view_e_sptpd`.`NO_SKPD`,\n" +
                    "  `reklame_skpd_main`.`NOMER_REGISTER`,\n" +
                    "  kec.`NAMA_KECAM`,\n" +
                    "  kel.`NAMA_KELURAHAN`,\n" +
                    "  masperiod.QTY_PERIODE,\n" +
                    "  `reklame_skpd_main`.`KODE_SKPD` AS NO_SKPD_DIV,\n" +
                    "  0 AS KURANG_BAYAR\n" +
                    "  \n" +
                    "  FROM view_e_sptpd \n" +
                    "INNER JOIN view_nama_badan \n" +
                    "   ON view_e_sptpd.ID_NAMA_BADAN =    view_nama_badan.BADAN_ID \n" +
                    "INNER JOIN `jenis_ketetapan`\n" +
                    "	ON `jenis_ketetapan`.`JENIS_KETETAPAN_ID` =    `view_e_sptpd`.`TYPE_LAPORAN`\n" +
                    "INNER JOIN `reklame_skpd_main`\n" +
                    "   ON `reklame_skpd_main`.`KODE_SKPD` = `view_e_sptpd`.`KODE_ID_ESPTPD` \n" +
                    "INNER JOIN `reklame_permohonan`\n" +
                    "   ON `reklame_skpd_main`.`JENIS_PERMOHONAN` = `reklame_permohonan`.`ID_PERMOHONAN`\n" +
                    " INNER JOIN `reklame_jbb`\n" +
                    "   ON `reklame_jbb`.`SKPD_MAIN_ID` =  `reklame_skpd_main`.`SKPD_MAIN_ID`\n" +
                    " INNER JOIN `reklame_denda`\n" +
                    "   ON `reklame_denda`.`SKPD_MAIN_ID` =  `reklame_skpd_main`.`SKPD_MAIN_ID`\n" +
                    " INNER JOIN `integrasi_pembayaran_phr_bank`\n" +
                    "	ON `integrasi_pembayaran_phr_bank`.`NO_ID` =    `view_e_sptpd`.`KODE_ID_ESPTPD`\n" +
                    " INNER JOIN `tb_usaha`\n" +
                    "	ON `tb_usaha`.`NOMOR` =    `view_nama_badan`.`KODE_JENIS_USAHA`\n" +
                    "INNER JOIN `reklame_periode` tbrekperod\n" +
                    "	ON tbrekperod.`REK_PERIODE_ID` = reklame_skpd_main.`REK_PERIODE_ID`\n" +
                    "INNER JOIN  `hr_kecamatan` kec\n" +
                    "	ON kec.`ID_KECAM` = reklame_skpd_main.`KEC_ID`\n" +
                    "INNER JOIN `hr_kelurahan` kel\n" +
                    "	ON kel.`ID_KELURAHAN` = reklame_skpd_main.`KEL_ID`\n" +
                    "INNER JOIN `reklame_periode` masperiod\n" +
                    "	ON masperiod.`REK_PERIODE_ID` = reklame_skpd_main.`REK_PERIODE_ID`\n";
            
            if (whereClause != null && whereClause.length() > 0) {
                sql = sql + " WHERE " + whereClause;
                //sql = sql + " AND "+PstNamaBadan.TBL_NAMABADAN+"."+PstNamaBadan.fieldNames[PstNamaBadan.FLD_KODE_JENIS_WP]+"!="+AppSetting.TYPE_REPORT_REKLAME+"";
                sql = sql + "  AND " + PstESPTPD.TBL_ESPTPD + ".`" + PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_ID_ESPTPD] + "` NOT IN (SELECT `" + PstReklame_jbb.fieldNames[PstReklame_jbb.FLD_KODE_SKPD] + "` FROM `" + PstReklame_jbb.TBL_REKLAME_JBB + "`)\n";
                sql = sql + "  AND " + PstESPTPD.TBL_ESPTPD + ".`" + PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_ID_ESPTPD] + "` NOT IN (SELECT `" + PstReklamedenda.fieldNames[PstReklamedenda.FLD_KODE_SKPD] + "`FROM `" + PstReklamedenda.TBL_REKLAMEDENDA + "`)\n";
                if (jthTempo[0].equals("4")) {
                    sql = sql + " AND (MONTH(" + PstESPTPD.TBL_ESPTPD + "." + PstESPTPD.fieldNames[PstESPTPD.FLD_JATUH_TEMPO] + ") = " + Integer.valueOf(jthTempo[1]) + "\n";
                    sql = sql + " AND YEAR(" + PstESPTPD.TBL_ESPTPD + "." + PstESPTPD.fieldNames[PstESPTPD.FLD_JATUH_TEMPO] + ") = " + Integer.valueOf(jthTempo[2]) + ")\n";
                }
            }
                    
            sql +=  "AND `reklame_skpd_main`.`SKPDKB_KD_PARENT` = 0\n" +
                    "\n" +
                    "UNION\n" +
                    "\n" +
                    "SELECT   \n" +
                    "  `view_e_sptpd`.`NPWPD`,\n" +
                    "  `view_e_sptpd`.`KODE_ID_ESPTPD`,\n" +
                    "  `view_nama_badan`.`BADAN_ID`,\n" +
                    "  `view_nama_badan`.`KODE_JENIS_USAHA`,\n" +
                    "  `view_nama_badan`.`NAMA_BADAN`,\n" +
                    "  `view_e_sptpd`.`MASA_PAJAK`,\n" +
                    "  `view_e_sptpd`.`TAHUN_PAJAK`,\n" +
                    "  `view_e_sptpd`.`JUMLAH_PAJAK`,\n" +
                    "  `view_e_sptpd`.`DENDA`,\n" +
                    "  `view_e_sptpd`.`HARUS_DIBAYAR`,\n" +
                    "  `view_e_sptpd`.`NO_SSPD`,\n" +
                    "  `view_e_sptpd`.`NO_SPTPD`,\n" +
                    "  `view_e_sptpd`.`TYPE_PAJAK`,\n" +
                    "  `view_e_sptpd`.`TYPE_LAPORAN`,\n" +
                    "  `view_e_sptpd`.`TANGGAL_TERIMA`,\n" +
                    "  IFNULL(`reklame_permohonan`.`JENIS_PERMOHONAN`,'') AS JENIS_PERMOHONAN,\n" +
                    "  IFNULL(`reklame_skpd_main`.`STATUS`,'') AS STATUS,\n" +
                    "  IFNULL(`reklame_skpd_main`.`NOMER_PAJAK`,'') AS NOMERPAJAK,\n" +
                    "  reklame_jbb.KODE_SKPD AS JBB_NO_SKPD,\n" +
                    "  reklame_denda.KODE_SKPD_DENDA AS DENDA_NO_SKPD,\n" +
                    "   jenis_ketetapan.JENIS_KETETAPAN_NAME,\n" +
                    "  IFNULL(DATE(`integrasi_pembayaran_phr_bank`.`TGL_TX`),'') AS TGL_BAYAR,\n" +
                    "  `tb_usaha`.`nama`,\n" +
                    "  `view_e_sptpd`.`SERVICE_TAX`,\n" +
                    "  `integrasi_pembayaran_phr_bank`.`STS_REVERSAL`,\n" +
                    "  `integrasi_pembayaran_phr_bank`.`TAGIHAN`\n" +
                    ",  IFNULL(DATE(`reklame_skpd_main`.`TANGGAL_MULAI_IJIN`),'') AS MULAI_IJIN,\n" +
                    "  IFNULL(DATE(`reklame_skpd_main`.`TANGGAL_SELESAI_IJIN`),'') AS AKHIR_IJIN,\n" +
                    "  tbrekperod.`NAME_REK_PERIODE` AS NMPERIODE,  `reklame_skpd_main`.`DURASI` AS DURASIREK,\n" +
                    "  `reklame_skpd_main`.`SKPD_MAIN_ID` AS REKMAINSKPD,\n" +
                    "  `view_nama_badan`.`EMAIL`,\n" +
                    "  `view_nama_badan`.`ALAMAT_USAHA`,\n" +
                    "  `view_e_sptpd`.`NO_SKPD`,\n" +
                    "  `reklame_skpd_main`.`NOMER_REGISTER`,\n" +
                    "  kec.`NAMA_KECAM`,\n" +
                    "  kel.`NAMA_KELURAHAN`,\n" +
                    "  masperiod.QTY_PERIODE,\n" +
                    "  `reklame_skpd_main`.`SKPDKB_KD_PARENT` AS NO_SKPD_DIV,\n" +
                    "  `view_e_sptpd`.`HARUS_DIBAYAR` AS KURANG_BAYAR\n" +
                    "  \n" +
                    "  FROM view_e_sptpd \n" +
                    "INNER JOIN view_nama_badan \n" +
                    "   ON view_e_sptpd.ID_NAMA_BADAN =    view_nama_badan.BADAN_ID \n" +
                    "INNER JOIN `jenis_ketetapan`\n" +
                    "	ON `jenis_ketetapan`.`JENIS_KETETAPAN_ID` =    `view_e_sptpd`.`TYPE_LAPORAN`\n" +
                    "INNER JOIN `reklame_skpd_main`\n" +
                    "   ON `reklame_skpd_main`.`KODE_SKPD` = `view_e_sptpd`.`KODE_ID_ESPTPD` \n" +
                    "INNER JOIN `reklame_permohonan`\n" +
                    "   ON `reklame_skpd_main`.`JENIS_PERMOHONAN` = `reklame_permohonan`.`ID_PERMOHONAN`\n" +
                    " INNER JOIN `reklame_jbb`\n" +
                    "   ON `reklame_jbb`.`SKPD_MAIN_ID` =  `reklame_skpd_main`.`SKPD_MAIN_ID`\n" +
                    " INNER JOIN `reklame_denda`\n" +
                    "   ON `reklame_denda`.`SKPD_MAIN_ID` =  `reklame_skpd_main`.`SKPD_MAIN_ID`\n" +
                    " INNER JOIN `integrasi_pembayaran_phr_bank`\n" +
                    "	ON `integrasi_pembayaran_phr_bank`.`NO_ID` =    `view_e_sptpd`.`KODE_ID_ESPTPD`\n" +
                    " INNER JOIN `tb_usaha`\n" +
                    "	ON `tb_usaha`.`NOMOR` =    `view_nama_badan`.`KODE_JENIS_USAHA`\n" +
                    "INNER JOIN `reklame_periode` tbrekperod\n" +
                    "	ON tbrekperod.`REK_PERIODE_ID` = reklame_skpd_main.`REK_PERIODE_ID`\n" +
                    "INNER JOIN  `hr_kecamatan` kec\n" +
                    "	ON kec.`ID_KECAM` = reklame_skpd_main.`KEC_ID`\n" +
                    "INNER JOIN `hr_kelurahan` kel\n" +
                    "	ON kel.`ID_KELURAHAN` = reklame_skpd_main.`KEL_ID`\n" +
                    "INNER JOIN `reklame_periode` masperiod\n" +
                    "	ON masperiod.`REK_PERIODE_ID` = reklame_skpd_main.`REK_PERIODE_ID`\n";
            if (whereClause != null && whereClause.length() > 0) {
                sql = sql + " WHERE " + whereClause;
                //sql = sql + " AND "+PstNamaBadan.TBL_NAMABADAN+"."+PstNamaBadan.fieldNames[PstNamaBadan.FLD_KODE_JENIS_WP]+"!="+AppSetting.TYPE_REPORT_REKLAME+"";
                sql = sql + "  AND " + PstESPTPD.TBL_ESPTPD + ".`" + PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_ID_ESPTPD] + "` NOT IN (SELECT `" + PstReklame_jbb.fieldNames[PstReklame_jbb.FLD_KODE_SKPD] + "` FROM `" + PstReklame_jbb.TBL_REKLAME_JBB + "`)\n";
                sql = sql + "  AND " + PstESPTPD.TBL_ESPTPD + ".`" + PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_ID_ESPTPD] + "` NOT IN (SELECT `" + PstReklamedenda.fieldNames[PstReklamedenda.FLD_KODE_SKPD] + "`FROM `" + PstReklamedenda.TBL_REKLAMEDENDA + "`)\n";
                if (jthTempo[0].equals("4")) {
                    sql = sql + " AND (MONTH(" + PstESPTPD.TBL_ESPTPD + "." + PstESPTPD.fieldNames[PstESPTPD.FLD_JATUH_TEMPO] + ") = " + Integer.valueOf(jthTempo[1]) + "\n";
                    sql = sql + " AND YEAR(" + PstESPTPD.TBL_ESPTPD + "." + PstESPTPD.fieldNames[PstESPTPD.FLD_JATUH_TEMPO] + ") = " + Integer.valueOf(jthTempo[2]) + ")\n";
                }
            }
            sql +=  "AND `reklame_skpd_main`.`SKPDKB_KD_PARENT` != 0\n" +
                    ")view_e_sptpd GROUP BY NO_SKPD_DIV";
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
                HashMap<String, String> data = new HashMap<>();
                data.put("KODEESPTPD", rs.getString(fieldNames[FLD_KODE_ID_ESPTPD]));
                data.put("NPWPD", rs.getString(fieldNames[FLD_NPWPD]));
                data.put("BADANID", rs.getString(PstNamaBadan.fieldNames[PstNamaBadan.FLD_BADAN_ID]));
                data.put("KODEJENISUSAHA", rs.getString(PstNamaBadan.fieldNames[PstNamaBadan.FLD_KODE_JENIS_USAHA]));
                data.put("NAMABADAN", rs.getString(PstNamaBadan.fieldNames[PstNamaBadan.FLD_NAMA_BADAN]));
                data.put("MASAPAJAK", rs.getString(fieldNames[FLD_MASA_PAJAK]));
                data.put("TAHUNPAJAK", rs.getString(fieldNames[FLD_TAHUN_PAJAK]));
                data.put("JMLHPAJAK", rs.getString(fieldNames[FLD_JUMLAH_PAJAK]));
                data.put("DENDA", rs.getString(fieldNames[FLD_DENDA]));
                data.put("HARUSBAYAR", rs.getString(fieldNames[FLD_HARUS_DIBAYAR]));

                data.put("NOSSPD", rs.getString(fieldNames[FLD_NO_SSPD]));
                data.put("NOSPTPD", rs.getString(fieldNames[FLD_NO_SPTPD]));
                data.put("TYPEPAJAK", rs.getString(fieldNames[FLD_TYPE_PAJAK]));
                data.put("TYPELAPORAN", rs.getString(fieldNames[FLD_TYPE_LAPORAN]));
                data.put("TGLTERIMA", rs.getString(fieldNames[FLD_TANGGAL_TERIMA]));
                data.put("JNSPERMOHONANREK", rs.getString(PstReklamepermohonan.fieldNames[PstReklamepermohonan.FLD_JENIS_PERMOHONAN]));
                data.put("STATUSREK", rs.getString(PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_STATUS]));
                data.put("JBBNOSKPD", rs.getString(PstReklamepermohonan.fieldNames[PstReklamepermohonan.FLD_JENIS_PERMOHONAN]));
                data.put("STATUSREK", rs.getString(PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_STATUS]));
                data.put("JBB_NO_SKPD", rs.getString("JBB_NO_SKPD"));

                data.put("DENDA_NO_SKPD", rs.getString("DENDA_NO_SKPD"));
                data.put("NOMER_PAJAK", rs.getString("NOMERPAJAK"));
                data.put("TYPELAPORANNAMA", rs.getString(PstViewJenisKetetapan.fieldNames[PstViewJenisKetetapan.FLD_JENIS_KETETAPAN]));
                data.put("TGLTRANSAKSI", rs.getString(24));
                data.put("JNSUSAHA", rs.getString(23));
                data.put("SERVICESTAX", rs.getString(24));
                data.put("STSREVERSAL", rs.getString(25));
                data.put("JMLHBAYAR", rs.getString(26));
                data.put("MULAI_IJIN", rs.getString(29));
                data.put("AKHIR_IJIN", rs.getString(30));

                data.put("NMPERIODE", rs.getString(29));
                data.put("DURASIREK", rs.getString(30));
                data.put("REKMAINSKPD", rs.getString(32));

                data.put("NOMERPAJAK", rs.getString(20));
                data.put("EMAIL", rs.getString(32));
                data.put("ALAMATUSAHA", rs.getString(34));
                data.put("NOSKPD", rs.getString(34));
                data.put("NOREGISTER", rs.getString(36));
                data.put("NOSKPD", rs.getString(36));
                data.put("KEC", rs.getString(37));
                data.put("KEL", rs.getString(38));
                data.put("JMLHHARI", rs.getString(39));
                data.put("JMLHKURANGBAYAR", rs.getString(41));
                lists.add(data);
            }
            rs.close();
            dbrs.closeConnection();
            return lists;
        } catch (Exception e) {
            System.out.println(e);
        } finally {
            DBResultSet.close(dbrs);
        }
        return new Vector();
    }
    
    //list all ketetapan reklame
    //kurang bayar ada pada kolom terpisah
    public static Vector listTghRekPendimuka2(int limitStart, int recordToGet, String whereClause, String order, String wrJthTempo) {
        Vector lists = new Vector();
        DBResultSet dbrs = null;
        String[] jthTempo = wrJthTempo.split(",");
        try {
            String sql = ""+
                    "SELECT   \n" +
                    "  `view_e_sptpd`.`NPWPD`,\n" +
                    "  `view_e_sptpd`.`KODE_ID_ESPTPD`,\n" +
                    "  `view_nama_badan`.`BADAN_ID`,\n" +
                    "  `view_nama_badan`.`KODE_JENIS_USAHA`,\n" +
                    "  `view_nama_badan`.`NAMA_BADAN`,\n" +
                    "  `view_e_sptpd`.`MASA_PAJAK`,\n" +
                    "  `view_e_sptpd`.`TAHUN_PAJAK`,\n" +
                    "  `view_e_sptpd`.`JUMLAH_PAJAK`,\n" +
                    "  `view_e_sptpd`.`DENDA`,\n" +
                    "  `view_e_sptpd`.`HARUS_DIBAYAR`,\n" +
                    
                    "  `view_e_sptpd`.`NO_SSPD`,\n" +
                    "  `view_e_sptpd`.`NO_SPTPD`,\n" +
                    "  `view_e_sptpd`.`TYPE_PAJAK`,\n" +
                    "  `view_e_sptpd`.`TYPE_LAPORAN`,\n" +
                    "  `view_e_sptpd`.`TANGGAL_TERIMA`,\n" +
                    "  IFNULL(`reklame_permohonan`.`JENIS_PERMOHONAN`,'') AS JENIS_PERMOHONAN,\n" +
                    "  IFNULL(`reklame_skpd_main`.`STATUS`,'') AS STATUS,\n" +
                    "  IFNULL(`reklame_skpd_main`.`NOMER_PAJAK`,'') AS NOMERPAJAK,\n" +
                    "  reklame_jbb.KODE_SKPD AS JBB_NO_SKPD,\n" +
                    "  reklame_denda.KODE_SKPD_DENDA AS DENDA_NO_SKPD,\n" +
                    
                    "   jenis_ketetapan.JENIS_KETETAPAN_NAME,\n" +
                    "  IFNULL(DATE(`integrasi_pembayaran_phr_bank`.`TGL_TX`),'') AS TGL_BAYAR,\n" +
                    "  `tb_usaha`.`nama`,\n" +
                    "  `view_e_sptpd`.`SERVICE_TAX`,\n" +
                    "  `integrasi_pembayaran_phr_bank`.`STS_REVERSAL`,\n" +
                    "  `integrasi_pembayaran_phr_bank`.`TAGIHAN`,\n" +
                    "  IFNULL(DATE(`reklame_skpd_main`.`TANGGAL_MULAI_IJIN`),'') AS MULAI_IJIN,\n" +
                    "  IFNULL(DATE(`reklame_skpd_main`.`TANGGAL_SELESAI_IJIN`),'') AS AKHIR_IJIN,\n" +
                    "  tbrekperod.`NAME_REK_PERIODE` AS NMPERIODE,  "
                    + "`reklame_skpd_main`.`DURASI` AS DURASIREK,\n" +
                    
                    "  `reklame_skpd_main`.`SKPD_MAIN_ID` AS REKMAINSKPD,\n" +
                    "  `view_nama_badan`.`EMAIL`,\n" +
                    "  `view_nama_badan`.`ALAMAT_USAHA`,\n" +
                    "  `view_e_sptpd`.`NO_SKPD`,\n" +
                    "  `reklame_skpd_main`.`NOMER_REGISTER`,\n" +
                    "  kec.`NAMA_KECAM`,\n" +
                    "  kel.`NAMA_KELURAHAN`,\n" +
                    "  masperiod.QTY_PERIODE,\n" +
                    "  `reklame_skpd_main`.`KODE_SKPD` AS NO_SKPD_DIV,\n" +
                    "  0 AS KURANG_BAYAR,\n" +
                    
                    "  reklame_skpd_main.`REKLAME_ISI`,\n"+
                    "  rekkat.`NAMA`\n"+
                    
                    "  \n" +
                    "  FROM view_e_sptpd \n" +
                    "INNER JOIN view_nama_badan \n" +
                    "   ON view_e_sptpd.ID_NAMA_BADAN =    view_nama_badan.BADAN_ID \n" +
                    "INNER JOIN `jenis_ketetapan`\n" +
                    "	ON `jenis_ketetapan`.`JENIS_KETETAPAN_ID` =    `view_e_sptpd`.`TYPE_LAPORAN`\n" +
                    "INNER JOIN `reklame_skpd_main`\n" +
                    "   ON `reklame_skpd_main`.`KODE_SKPD` = `view_e_sptpd`.`KODE_ID_ESPTPD` \n" +
                    "INNER JOIN `reklame_permohonan`\n" +
                    "   ON `reklame_skpd_main`.`JENIS_PERMOHONAN` = `reklame_permohonan`.`ID_PERMOHONAN`\n" +
                    " INNER JOIN `reklame_jbb`\n" +
                    "   ON `reklame_jbb`.`SKPD_MAIN_ID` =  `reklame_skpd_main`.`SKPD_MAIN_ID`\n" +
                    " INNER JOIN `reklame_denda`\n" +
                    "   ON `reklame_denda`.`SKPD_MAIN_ID` =  `reklame_skpd_main`.`SKPD_MAIN_ID`\n" +
                    " INNER JOIN `integrasi_pembayaran_phr_bank`\n" +
                    "	ON `integrasi_pembayaran_phr_bank`.`NO_ID` =    `view_e_sptpd`.`KODE_ID_ESPTPD`\n" +
                    " INNER JOIN `tb_usaha`\n" +
                    "	ON `tb_usaha`.`NOMOR` =    `view_nama_badan`.`KODE_JENIS_USAHA`\n" +
                    "INNER JOIN `reklame_periode` tbrekperod\n" +
                    "	ON tbrekperod.`REK_PERIODE_ID` = reklame_skpd_main.`REK_PERIODE_ID`\n" +
                    "INNER JOIN `reklame_skpd_detail` rekdetail\n" +
                    "	ON `rekdetail`.`SKPD_MAIN_ID` =  reklame_skpd_main.`SKPD_MAIN_ID`\n" +
                    "INNER JOIN  `hr_kecamatan` kec\n" +
                    "	ON kec.`ID_KECAM` = rekdetail.`ID_KEC`\n" +
                    "INNER JOIN `hr_kelurahan` kel\n" +
                    "	ON kel.`ID_KELURAHAN` = rekdetail.`ID_KEL`" +
                    "INNER JOIN `reklame_periode` masperiod\n" +
                    "	ON masperiod.`REK_PERIODE_ID` = reklame_skpd_main.`REK_PERIODE_ID`\n";
            sql +=  "INNER JOIN `reklame_kategori` rekkat\n" +
                    "	ON `rekkat`.`ID_KATEGORI` = reklame_skpd_main.`ID_KATEGORI`";
            
            if (whereClause != null && whereClause.length() > 0) {
                sql = sql + " WHERE " + whereClause;
                //sql = sql + " AND "+PstNamaBadan.TBL_NAMABADAN+"."+PstNamaBadan.fieldNames[PstNamaBadan.FLD_KODE_JENIS_WP]+"!="+AppSetting.TYPE_REPORT_REKLAME+"";
                sql = sql + "  AND " + PstESPTPD.TBL_ESPTPD + ".`" + PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_ID_ESPTPD] + "` NOT IN (SELECT `" + PstReklame_jbb.fieldNames[PstReklame_jbb.FLD_KODE_SKPD] + "` FROM `" + PstReklame_jbb.TBL_REKLAME_JBB + "`)\n";
                sql = sql + "  AND " + PstESPTPD.TBL_ESPTPD + ".`" + PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_ID_ESPTPD] + "` NOT IN (SELECT `" + PstReklamedenda.fieldNames[PstReklamedenda.FLD_KODE_SKPD] + "`FROM `" + PstReklamedenda.TBL_REKLAMEDENDA + "`)\n";
                if (jthTempo[0].equals("4")) {
                    sql = sql + " AND (MONTH(" + PstESPTPD.TBL_ESPTPD + "." + PstESPTPD.fieldNames[PstESPTPD.FLD_JATUH_TEMPO] + ") = " + Integer.valueOf(jthTempo[1]) + "\n";
                    sql = sql + " AND YEAR(" + PstESPTPD.TBL_ESPTPD + "." + PstESPTPD.fieldNames[PstESPTPD.FLD_JATUH_TEMPO] + ") = " + Integer.valueOf(jthTempo[2]) + ")\n";
                }
            }
            
            sql += " GROUP BY `KODE_ID_ESPTPD` \n";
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
                HashMap<String, String> data = new HashMap<>();
                data.put("KODEESPTPD", rs.getString(2));
                data.put("NPWPD", rs.getString(1));
                data.put("BADANID", rs.getString(3));
                data.put("KODEJENISUSAHA", rs.getString(4));
                data.put("NAMABADAN", rs.getString(5));
                data.put("MASAPAJAK", rs.getString(6));
                data.put("TAHUNPAJAK", rs.getString(7));
                data.put("JMLHPAJAK", rs.getString(8));
                data.put("DENDA", rs.getString(9));
                data.put("HARUSBAYAR", rs.getString(10));

                data.put("NOSSPD", rs.getString(11));
                data.put("NOSPTPD", rs.getString(12));
                data.put("TYPEPAJAK", rs.getString(13));
                data.put("TYPELAPORAN", rs.getString(14));
                data.put("TGLTERIMA", rs.getString(15));
                data.put("JNSPERMOHONANREK", rs.getString(16));
                data.put("STATUSREK", rs.getString(17));
                data.put("NOMERPAJAK", rs.getString(18));
                data.put("JBB_NO_SKPD", rs.getString(19));
                data.put("DENDA_NO_SKPD", rs.getString(20));
                
                data.put("TYPELAPORANNAMA", rs.getString(21));
                data.put("TGLTRANSAKSI", rs.getString(22));
                data.put("JNSUSAHA", rs.getString(23));
                data.put("SERVICESTAX", rs.getString(24));
                data.put("STSREVERSAL", rs.getString(25));
                data.put("JMLHBAYAR", rs.getString(26));
                data.put("MULAI_IJIN", rs.getString(27));
                data.put("AKHIR_IJIN", rs.getString(28));
                data.put("NMPERIODE", rs.getString(29));
                data.put("DURASIREK", rs.getString(30));
                
                data.put("REKMAINSKPD", rs.getString(31));
                data.put("EMAIL", rs.getString(32));
                data.put("ALAMATUSAHA", rs.getString(33));
                data.put("NOSKPD", rs.getString(34));
                data.put("NOREGISTER", rs.getString(35));
                data.put("KEC", rs.getString(36));
                data.put("KEL", rs.getString(37));
                data.put("JMLHHARI", rs.getString(38));
                data.put("ISIREKLAME", rs.getString(41));
                data.put("REKKAT", rs.getString(42));
                lists.add(data);
            }
            rs.close();
            dbrs.closeConnection();
            return lists;
        } catch (Exception e) {
            System.out.println(e);
        } finally {
            DBResultSet.close(dbrs);
        }
        return new Vector();
    }
    
    //untuk menu print rekalme
    public static Vector getTghRekBySkpdMain(int limitStart, int recordToGet, String whereClause, String order) {
        Vector lists = new Vector();
        DBResultSet dbrs = null;
        try {
            String sql = "SELECT\n" +
                        "HARUS_DIBAYAR,\n" +
                        "KODE_SKPD,\n" +
                        "TYPE_LAPORAN\n" +
                        "FROM(\n" +
                        "SELECT\n" +
                        "tgh.`HARUS_DIBAYAR`,\n" +
                        "rekmain.`KODE_SKPD`,\n" +
                        "tgh.`TYPE_LAPORAN`\n" +
                        "FROM\n" +
                        "`view_e_sptpd` tgh\n" +
                        "INNER JOIN `reklame_skpd_main` rekmain\n" +
                        " ON `rekmain`.`KODE_SKPD` = tgh.`KODE_ID_ESPTPD`\n" +
                        "\n" +
                        "UNION\n" +
                        "\n" +
                        "SELECT\n" +
                        "tgh.`HARUS_DIBAYAR`,\n" +
                        "rekmain.`KODE_SKPD`,\n" +
                        "tgh.`TYPE_LAPORAN`\n" +
                        "FROM\n" +
                        "`view_e_sptpd` tgh\n" +
                        "INNER JOIN `reklame_jbb` jbb\n" +
                        " ON jbb.`KODE_SKPD` = tgh.`KODE_ID_ESPTPD`\n" +
                        "INNER JOIN `reklame_skpd_main` rekmain\n" +
                        " ON  jbb.`SKPD_MAIN_ID` = rekmain.`SKPD_MAIN_ID`\n" +
                        " \n" +
                        " UNION\n" +
                        " \n" +
                        " SELECT\n" +
                        "tgh.`HARUS_DIBAYAR`,\n" +
                        "rekmain.`KODE_SKPD`,\n" +
                        "tgh.`TYPE_LAPORAN`\n" +
                        "FROM\n" +
                        "`view_e_sptpd` tgh\n" +
                        "INNER JOIN `reklame_denda` denda\n" +
                        " ON denda.`KODE_SKPD_DENDA` = tgh.`KODE_ID_ESPTPD`\n" +
                        "INNER JOIN `reklame_skpd_main` rekmain\n" +
                        " ON  denda.`SKPD_MAIN_ID` = rekmain.`SKPD_MAIN_ID`\n" +
                        " )view_e_sptpd";
            
            if (whereClause != null && whereClause.length() > 0) {
                sql = sql + " WHERE " + whereClause;
            }
            
            sql += " GROUP BY `KODE_ID_ESPTPD` \n";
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
                HashMap<String, String> data = new HashMap<>();
                data.put("HARUSBAYAR", rs.getString(2));
                data.put("SKPD", rs.getString(1));
                data.put("TIPELAPORAN", rs.getString(3));
                lists.add(data);
            }
            rs.close();
            dbrs.closeConnection();
            return lists;
        } catch (Exception e) {
            System.out.println(e);
        } finally {
            DBResultSet.close(dbrs);
        }
        return new Vector();
    }
    
    //data bank untuk reklame
    public static JSONObject getDataBankRek(int limitStart, int recordToGet, String whereClause, String order) {
        JSONObject data = new JSONObject();
        JSONArray list = new JSONArray();
        DBResultSet dbrs = null;
        try {
            String sql = "SELECT\n" +
                        " KODE_SKPD,\n" +
                        " NOMER_PAJAK,\n" +
                        " BADAN_ID,\n" +
                        " JENIS_KETETAPAN_NAME,\n" +
                        " JENIS_PERMOHONAN,\n" +
                        " STATUS,\n" +
                        " DATE(TANGGAL_MULAI_IJIN),\n" +
                        " DATE(TANGGAL_SELESAI_IJIN),\n" +
                        " SUM(pajak),\n" +
                        " SUM(denda),\n" +
                        " SUM(jbb)\n" +
                        "FROM(\n" +
                        "SELECT\n" +
                        " main.`KODE_SKPD`,\n" +
                        " ketetapan.`JENIS_KETETAPAN_NAME`,\n" +
                        " main.`NOMER_PAJAK`,\n" +
                        " main.`BADAN_ID`,\n" +
                        " main.`JENIS_PERMOHONAN`,\n" +
                        " main.`STATUS`,\n" +
                        " main.`TANGGAL_MULAI_IJIN`,\n" +
                        " main.`TANGGAL_SELESAI_IJIN`,\n" +
                        " ppajak.`HARUS_DIBAYAR` AS pajak,\n" +
                        " 0 AS denda,\n" +
                        " 0 AS jbb\n" +
                        "FROM\n" +
                        "`reklame_skpd_main` main\n" +
                        "INNER JOIN `view_e_sptpd` ppajak\n" +
                        " ON `ppajak`.`KODE_ID_ESPTPD` = `main`.`KODE_SKPD`\n" +
                        "INNER JOIN `jenis_ketetapan` ketetapan\n" +
                        " ON `ppajak`.`TYPE_LAPORAN` = ketetapan.`JENIS_KETETAPAN_ID`\n" +
                        " \n" +
                        " UNION\n" +
                        "SELECT\n" +
                        " main.`KODE_SKPD`,\n" +
                        " ketetapan.`JENIS_KETETAPAN_NAME`,\n" +
                        " main.`NOMER_PAJAK`,\n" +
                        " main.`BADAN_ID`,\n" +
                        " main.`JENIS_PERMOHONAN`,\n" +
                        " main.`STATUS`,\n" +
                        " main.`TANGGAL_MULAI_IJIN`,\n" +
                        " main.`TANGGAL_SELESAI_IJIN`,\n" +
                        " 0 AS pajak,\n" +
                        " pdenda.`HARUS_DIBAYAR` AS denda,\n" +
                        " 0 AS jbb\n" +
                        "FROM\n" +
                        "`reklame_skpd_main` main\n" +
                        "INNER JOIN `reklame_denda` denda\n" +
                        " ON denda.`SKPD_MAIN_ID` = main.`SKPD_MAIN_ID`\n" +
                        "INNER JOIN `view_e_sptpd` pdenda\n" +
                        " ON `pdenda`.`KODE_ID_ESPTPD` = denda.`KODE_SKPD_DENDA`\n" +
                        "INNER JOIN `jenis_ketetapan` ketetapan\n" +
                        " ON `pdenda`.`TYPE_LAPORAN` = ketetapan.`JENIS_KETETAPAN_ID`\n" +
                        " \n" +
                        "  UNION\n" +
                        "SELECT\n" +
                        " main.`KODE_SKPD`,\n" +
                        " ketetapan.`JENIS_KETETAPAN_NAME`,\n" +
                        " main.`NOMER_PAJAK`,\n" +
                        " main.`BADAN_ID`,\n" +
                        " main.`JENIS_PERMOHONAN`,\n" +
                        " main.`STATUS`,\n" +
                        " main.`TANGGAL_MULAI_IJIN`,\n" +
                        " main.`TANGGAL_SELESAI_IJIN`,\n" +
                        " 0 AS pajak,\n" +
                        " 0 AS denda,\n" +
                        " pjbb.`HARUS_DIBAYAR` AS jbb\n" +
                        "FROM\n" +
                        "`reklame_skpd_main` main\n" +
                        "INNER JOIN `reklame_jbb` jbb\n" +
                        " ON jbb.`SKPD_MAIN_ID` = main.`SKPD_MAIN_ID`\n" +
                        "INNER JOIN `view_e_sptpd` pjbb\n" +
                        " ON `pjbb`.`KODE_ID_ESPTPD` = jbb.`KODE_SKPD`\n" +
                        "INNER JOIN `jenis_ketetapan` ketetapan\n" +
                        " ON `pjbb`.`TYPE_LAPORAN` = ketetapan.`JENIS_KETETAPAN_ID`\n" +
                        "\n" +
                        ")view_e_sptpd ";
            
            if (whereClause != null && whereClause.length() > 0) {
                sql = sql + " WHERE " + whereClause;
            }
            
            sql += " GROUP BY `KODE_SKPD` \n";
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
                JSONObject dataList = new JSONObject();
                dataList.put("KDSKPD", rs.getString(1));
                dataList.put("NOPAJAK", rs.getString(2));
                dataList.put("BADANID", rs.getString(3));
                dataList.put("JNSKETETAPAN", rs.getString(4));
                dataList.put("JNSPERMO", rs.getString(5));
                dataList.put("STATUS", rs.getString(6));
                dataList.put("TGLMULAI", rs.getString(7));
                dataList.put("TGLSELESAI", rs.getString(8));
                dataList.put("PAJAK", rs.getString(9));
                dataList.put("DENDA", rs.getString(10));
                dataList.put("JBB", rs.getString(11));
                list.put(dataList);
            }
            rs.close();
            dbrs.closeConnection();
            data.put("Massage", "");
            data.put("Status", "Berhasil");
            data.put("data", list);
            return data;
        } catch (Exception e) {
            System.out.println(e);
            try {
                data.put("Massage", e.getMessage());
                data.put("Status", "Gagal");
                data.put("data", list);
            } catch (JSONException ex) {
            }
        } finally {
            DBResultSet.close(dbrs);
        }
        return data;
    }
    
     public static JSONObject getJnsKetetapan(int limitStart, int recordToGet, String whereClause, String order) {
        JSONObject data = new JSONObject();
        JSONArray list = new JSONArray();
        DBResultSet dbrs = null;
        try {
            String sql =    "SELECT\n" +
                            " tgh.`KODE_ID_ESPTPD`,\n" +
                            " ktpn.`JENIS_KETETAPAN_NAME`\n" +
                            "FROM\n" +
                            "`view_e_sptpd` tgh\n" +
                            "INNER JOIN `jenis_ketetapan` ktpn\n" +
                            " ON `ktpn`.`JENIS_KETETAPAN_ID` = tgh.`TYPE_LAPORAN` ";
            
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
                JSONObject dataList = new JSONObject();
                dataList.put("KDSKPD", rs.getString(1));
                dataList.put("JNSKTP", rs.getString(2));
                list.put(dataList);
            }
            rs.close();
            dbrs.closeConnection();
            data.put("Massage", "");
            data.put("Status", "Berhasil");
            data.put("data", list);
            return data;
        } catch (Exception e) {
            System.out.println(e);
            try {
                data.put("Massage", e.getMessage());
                data.put("Status", "Gagal");
                data.put("data", list);
            } catch (JSONException ex) {
            }
        } finally {
            DBResultSet.close(dbrs);
        }
        return data;
    }
    
    //list all ketetapan reklame
    public static Vector listTagihanRekBlmBayar(int limitStart, int recordToGet, String whereClause, String order, String wrJthTempo) {
        Vector lists = new Vector();
        DBResultSet dbrs = null;
        String[] jthTempo = wrJthTempo.split(",");
        try {
            String sql = "SELECT*FROM(SELECT "
                    + "  `" + TBL_ESPTPD + "`.`" + fieldNames[FLD_NPWPD] + "`,\n"
                    + "  `" + TBL_ESPTPD + "`.`" + fieldNames[FLD_KODE_ID_ESPTPD] + "`,\n"
                    + "  `" + PstNamaBadan.TBL_NAMABADAN + "`.`" + PstNamaBadan.fieldNames[PstNamaBadan.FLD_BADAN_ID] + "`,\n"
                    + "  `" + PstNamaBadan.TBL_NAMABADAN + "`.`" + PstNamaBadan.fieldNames[PstNamaBadan.FLD_KODE_JENIS_USAHA] + "`,\n"
                    + "  `" + PstNamaBadan.TBL_NAMABADAN + "`.`" + PstNamaBadan.fieldNames[PstNamaBadan.FLD_NAMA_BADAN] + "`,\n"
                    + "  `" + TBL_ESPTPD + "`.`" + fieldNames[FLD_MASA_PAJAK] + "`,\n"
                    + "  `" + TBL_ESPTPD + "`.`" + fieldNames[FLD_TAHUN_PAJAK] + "`,\n"
                    + "  `" + TBL_ESPTPD + "`.`" + fieldNames[FLD_JUMLAH_PAJAK] + "`,\n"
                    + "  `" + TBL_ESPTPD + "`.`" + fieldNames[FLD_DENDA] + "`,\n"
                    + "  `" + TBL_ESPTPD + "`.`" + fieldNames[FLD_HARUS_DIBAYAR] + "`,\n"
                    
                    + "  `" + TBL_ESPTPD + "`.`" + fieldNames[FLD_NO_SSPD] + "`,\n"
                    + "  `" + TBL_ESPTPD + "`.`" + fieldNames[FLD_NO_SPTPD] + "`,\n"
                    + "  `" + TBL_ESPTPD + "`.`" + fieldNames[FLD_TYPE_PAJAK] + "`,\n"
                    + "  `" + TBL_ESPTPD + "`.`" + fieldNames[FLD_TYPE_LAPORAN] + "`,\n"
                    + "  `" + TBL_ESPTPD + "`.`" + fieldNames[FLD_TANGGAL_TERIMA] + "`,\n"
                    + "  IFNULL(`" + PstReklamepermohonan.TBL_REKLAMEPERMOHONAN + "`.`" + PstReklamepermohonan.fieldNames[PstReklamepermohonan.FLD_JENIS_PERMOHONAN] + "`,'') AS " + PstReklamepermohonan.fieldNames[PstReklamepermohonan.FLD_JENIS_PERMOHONAN] + ",\n"
                    + "  IFNULL(`" + PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN + "`.`" + PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_STATUS] + "`,'') AS " + PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_STATUS] + ",\n"
                    + "  IFNULL(`" + PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN + "`.`" + PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_NOMER_PAJAK] + "`,'') AS NOMERPAJAK,\n"
                    + "  " + PstReklame_jbb.TBL_REKLAME_JBB + "." + PstReklame_jbb.fieldNames[PstReklame_jbb.FLD_KODE_SKPD] + " AS JBB_NO_SKPD,\n"
                    + "  " + PstReklamedenda.TBL_REKLAMEDENDA + "." + PstReklamedenda.fieldNames[PstReklamedenda.FLD_KODE_SKPD] + " AS DENDA_NO_SKPD,\n"
                    
                    + "   " + PstViewJenisKetetapan.TBL_JENIS_KETETAPAN + "." + PstViewJenisKetetapan.fieldNames[PstViewJenisKetetapan.FLD_JENIS_KETETAPAN] + ",\n"
                    + "  IFNULL(DATE(`" + PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR + "`.`" + PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_TGLTRANSAKSI] + "`),''),\n"
                    + "  `" + PstSubjenisusaha.TBL_SUBJENISUSAHA + "`.`" + PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_NAMA] + "`,\n"
                    + "  `" + TBL_ESPTPD + "`.`" + fieldNames[FLD_SERVICE_TAX] + "`,\n"
                    + "  `" + PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR + "`.`" + PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_STATUSREVERSAL] + "`,\n"
                    + "  IFNULL(`" + PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR + "`.`" + PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_TAGIHAN] + "`,0)\n,"
                    + "  IFNULL(DATE(`" + PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN + "`.`" + PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_TANGGAL_MULAI_IJIN] + "`),'') AS MULAI_IJIN,\n"
                    + "  IFNULL(DATE(`" + PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN + "`.`" + PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_TANGGAL_SELESAI_IJIN] + "`),'') AS AKHIR_IJIN,\n"
                    + "  tbrekperod.`" + PstRekPeriode.fieldNames[PstRekPeriode.FLD_NAME_REK_PERIODE] + "` AS NMPERIODE,"
                    + "  `" + PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN + "`.`" + PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_DURASI] + "` AS DURASIREK,\n"
                    
                    + "  `" + PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN + "`.`" + PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_SKPD_MAIN_ID] + "` AS REKMAINSKPD,\n"
                    + "  `" + PstNamaBadan.TBL_NAMABADAN + "`.`" + PstNamaBadan.fieldNames[PstNamaBadan.FLD_EMAIL] + "`,\n"
                    + "  `" + PstNamaBadan.TBL_NAMABADAN + "`.`" + PstNamaBadan.fieldNames[PstNamaBadan.FLD_ALAMAT_USAHA] + "`,\n"
                    + "  `" + TBL_ESPTPD + "`.`" + fieldNames[FLD_NO_SKPD] + "`,\n"
                    + "  `" + PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN + "`.`" + PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_NOMER_REGISTER] + "`,\n"
                    + "  `" + TBL_ESPTPD + "`.`" + fieldNames[FLD_NO_SKPD] + "` AS TMP,\n"
                    + "  kec.`NAMA_KECAM`,\n"
                    + "  kel.`NAMA_KELURAHAN`,\n"
                    + "  " + PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN + ".`" + PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_REKLAME_ISI] + "`,\n"
                    + "  rekkat.`"+PstReklameKategori.fieldNames[PstReklameKategori.FLD_NAMA]+"` AS REKKAT,\n"
                    
                    + "  `" + TBL_ESPTPD + "`.`" + fieldNames[FLD_TANGGAL_TERIMA] + "` AS TMP2,\n" 
                    + "IF(reklame_denda.`JUMLAH_DENDA`=0,'2',IF(btk_denda.`NO_ID`IS NULL,'1','2'))STS_DENDA,\n" 
                    + "IF(reklame_jbb.`JBB_SETOR`=0,'2',IF(btk_jbb.`NO_ID`IS NULL,'1','2'))STS_JBB,\n" 
                    + "IF(view_e_sptpd.`HARUS_DIBAYAR`=0,IF(`reklame_skpd_main`.`STATUS` = 3,'1','2'),IF(integrasi_pembayaran_phr_bank.`NO_ID`IS NULL,'1','2'))STS_PAJAK"
                    
                    + " FROM " + PstESPTPD.TBL_ESPTPD + " \n"
                    + "INNER JOIN " + PstNamaBadan.TBL_NAMABADAN + " \n"
                    + "   ON " + PstESPTPD.TBL_ESPTPD + "." + PstESPTPD.fieldNames[PstESPTPD.FLD_ID_NAMA_BADAN] + " = "
                    + "   " + PstNamaBadan.TBL_NAMABADAN + "." + PstNamaBadan.fieldNames[PstNamaBadan.FLD_BADAN_ID] + " \n"
                    + "INNER JOIN `" + PstViewJenisKetetapan.TBL_JENIS_KETETAPAN + "`\n"
                    + "	ON `" + PstViewJenisKetetapan.TBL_JENIS_KETETAPAN + "`.`" + PstViewJenisKetetapan.fieldNames[PstViewJenisKetetapan.FLD_JENIS_KETETAPAN_ID] + "` = "
                    + "   `" + PstESPTPD.TBL_ESPTPD + "`.`" + PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_LAPORAN] + "`\n"
                    + "INNER JOIN `" + PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN + "`\n"
                    + "   ON `" + PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN + "`.`" + PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_KODE_SKPD] + "` = "
                    + "`" + TBL_ESPTPD + "`.`" + fieldNames[FLD_KODE_ID_ESPTPD] + "` \n"
                    + "INNER JOIN `" + PstReklamepermohonan.TBL_REKLAMEPERMOHONAN + "`\n"
                    + "   ON `" + PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN + "`.`" + PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_JENIS_PERMOHONAN] + "` = "
                    + "`" + PstReklamepermohonan.TBL_REKLAMEPERMOHONAN + "`.`" + PstReklamepermohonan.fieldNames[PstReklamepermohonan.FLD_ID_PERMOHONAN] + "`\n";
            sql += " INNER JOIN `" + PstReklame_jbb.TBL_REKLAME_JBB + "`\n"
                    + "   ON `" + PstReklame_jbb.TBL_REKLAME_JBB + "`.`" + PstReklame_jbb.fieldNames[PstReklame_jbb.FLD_SKPD_MAIN_ID] + "` = "
                    + " `" + PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN + "`.`" + PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_SKPD_MAIN_ID] + "`\n";
            sql += " INNER JOIN `" + PstReklamedenda.TBL_REKLAMEDENDA + "`\n"
                    + "   ON `" + PstReklamedenda.TBL_REKLAMEDENDA + "`.`" + PstReklamedenda.fieldNames[PstReklamedenda.FLD_SKPD_MAIN_ID] + "` = "
                    + " `" + PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN + "`.`" + PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_SKPD_MAIN_ID] + "`\n";
            sql += " LEFT JOIN `" + PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR + "`\n"
                    + "	ON `" + PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR + "`.`" + PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_NOID] + "` = "
                    + "   `" + PstESPTPD.TBL_ESPTPD + "`.`" + PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_ID_ESPTPD] + "`\n";
            sql += " INNER JOIN `" + PstSubjenisusaha.TBL_SUBJENISUSAHA + "`\n"
                    + "	ON `" + PstSubjenisusaha.TBL_SUBJENISUSAHA + "`.`" + PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_NOMOR] + "` = "
                    + "   `" + PstNamaBadan.TBL_NAMABADAN + "`.`" + PstNamaBadan.fieldNames[PstNamaBadan.FLD_KODE_JENIS_USAHA] + "`\n";
            sql += "INNER JOIN `" + PstRekPeriode.TBL_REK_PERIODE + "` tbrekperod\n"
                    + "	ON tbrekperod.`" + PstRekPeriode.fieldNames[PstRekPeriode.FLD_REK_PERIODE_ID] + "` = "
                    + "" + PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN + ".`" + PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_REK_PERIODE_ID] + "`\n";
            sql += "INNER JOIN `reklame_skpd_detail` rekdetail\n" +
                    "	on `rekdetail`.`SKPD_MAIN_ID` = reklame_skpd_main.`SKPD_MAIN_ID`\n";
            sql +=  "inner join  `hr_kecamatan` kec\n" +
                    "	on kec.`ID_KECAM` = rekdetail.`ID_KEC`\n";
            sql +=  "inner join `hr_kelurahan` kel\n" +
                    "	on kel.`ID_KELURAHAN` = rekdetail.`ID_KEL`\n";
            sql +=  "INNER JOIN `"+PstReklameKategori.TBL_REKLAME_KATEGORI+"` rekkat\n" +
                    "	ON `rekkat`.`"+PstReklameKategori.fieldNames[PstReklameKategori.FLD_ID_KATEGORI]+"` = "
                    + ""+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN + ".`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_ID_KATEGORI]+"`\n";
            sql +=  "LEFT JOIN `integrasi_pembayaran_phr_bank` btk_denda\n" +
                    "   ON `btk_denda`.`NO_ID` = `reklame_denda`.`KODE_SKPD_DENDA`\n" ;
            sql +=  "LEFT JOIN `integrasi_pembayaran_phr_bank` btk_jbb\n" +
                    "   ON `btk_jbb`.`NO_ID` = `reklame_jbb`.`KODE_SKPD`\n";
            if (whereClause != null && whereClause.length() > 0) {
                sql = sql + " WHERE " + whereClause;
                //sql = sql + " AND "+PstNamaBadan.TBL_NAMABADAN+"."+PstNamaBadan.fieldNames[PstNamaBadan.FLD_KODE_JENIS_WP]+"!="+AppSetting.TYPE_REPORT_REKLAME+"";
                sql = sql + "  AND " + PstESPTPD.TBL_ESPTPD + ".`" + PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_ID_ESPTPD] + "` NOT IN (SELECT `" + PstReklame_jbb.fieldNames[PstReklame_jbb.FLD_KODE_SKPD] + "` FROM `" + PstReklame_jbb.TBL_REKLAME_JBB + "`)\n";
                sql = sql + "  AND " + PstESPTPD.TBL_ESPTPD + ".`" + PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_ID_ESPTPD] + "` NOT IN (SELECT `" + PstReklamedenda.fieldNames[PstReklamedenda.FLD_KODE_SKPD] + "`FROM `" + PstReklamedenda.TBL_REKLAMEDENDA + "`)\n";
                if (jthTempo[0].equals("4")) {
                    sql = sql + " AND (MONTH(" + PstESPTPD.TBL_ESPTPD + "." + PstESPTPD.fieldNames[PstESPTPD.FLD_JATUH_TEMPO] + ") = " + Integer.valueOf(jthTempo[1]) + "\n";
                    sql = sql + " AND YEAR(" + PstESPTPD.TBL_ESPTPD + "." + PstESPTPD.fieldNames[PstESPTPD.FLD_JATUH_TEMPO] + ") = " + Integer.valueOf(jthTempo[2]) + ")\n";
                }
            }
            sql += " GROUP BY view_e_sptpd.`KODE_ID_ESPTPD`\n";
            sql += ") AS DATA WHERE (STS_DENDA = 1 OR STS_PAJAK=1) ";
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
                HashMap<String, String> data = new HashMap<>();
                data.put("KODEESPTPD", rs.getString(fieldNames[FLD_KODE_ID_ESPTPD]));
                data.put("NPWPD", rs.getString(fieldNames[FLD_NPWPD]));
                data.put("BADANID", rs.getString(PstNamaBadan.fieldNames[PstNamaBadan.FLD_BADAN_ID]));
                data.put("KODEJENISUSAHA", rs.getString(PstNamaBadan.fieldNames[PstNamaBadan.FLD_KODE_JENIS_USAHA]));
                data.put("NAMABADAN", rs.getString(PstNamaBadan.fieldNames[PstNamaBadan.FLD_NAMA_BADAN]));
                data.put("MASAPAJAK", rs.getString(fieldNames[FLD_MASA_PAJAK]));
                data.put("TAHUNPAJAK", rs.getString(fieldNames[FLD_TAHUN_PAJAK]));
                data.put("JMLHPAJAK", rs.getString(fieldNames[FLD_JUMLAH_PAJAK]));
                data.put("DENDA", rs.getString(fieldNames[FLD_DENDA]));
                data.put("HARUSBAYAR", rs.getString(fieldNames[FLD_HARUS_DIBAYAR]));

                data.put("NOSSPD", rs.getString(fieldNames[FLD_NO_SSPD]));
                data.put("NOSPTPD", rs.getString(fieldNames[FLD_NO_SPTPD]));
                data.put("TYPEPAJAK", rs.getString(fieldNames[FLD_TYPE_PAJAK]));
                data.put("TYPELAPORAN", rs.getString(fieldNames[FLD_TYPE_LAPORAN]));
                data.put("TGLTERIMA", rs.getString(fieldNames[FLD_TANGGAL_TERIMA]));
                data.put("JNSPERMOHONANREK", rs.getString(PstReklamepermohonan.fieldNames[PstReklamepermohonan.FLD_JENIS_PERMOHONAN]));
                data.put("STATUSREK", rs.getString(PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_STATUS]));
                data.put("JBBNOSKPD", rs.getString(PstReklamepermohonan.fieldNames[PstReklamepermohonan.FLD_JENIS_PERMOHONAN]));
                data.put("STATUSREK", rs.getString(PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_STATUS]));
                data.put("JBB_NO_SKPD", rs.getString("JBB_NO_SKPD"));

                data.put("DENDA_NO_SKPD", rs.getString("DENDA_NO_SKPD"));
                data.put("NOMER_PAJAK", rs.getString("NOMERPAJAK"));
                data.put("TYPELAPORANNAMA", rs.getString(PstViewJenisKetetapan.fieldNames[PstViewJenisKetetapan.FLD_JENIS_KETETAPAN]));
                data.put("TGLTRANSAKSI", rs.getString(22));
                data.put("JNSUSAHA", rs.getString(23));
                data.put("SERVICESTAX", rs.getString(24));
                data.put("STSREVERSAL", rs.getString(25));
                data.put("JMLHBAYAR", rs.getString(26));
                data.put("MULAI_IJIN", rs.getString(27));
                data.put("AKHIR_IJIN", rs.getString(28));

                data.put("NMPERIODE", rs.getString(29));
                data.put("DURASIREK", rs.getString(30));
                data.put("REKMAINSKPD", rs.getString(31));

                data.put("NOMERPAJAK", rs.getString(18));
                data.put("EMAIL", rs.getString(32));
                data.put("ALAMATUSAHA", rs.getString(33));
                data.put("NOSKPD", rs.getString(34));
                data.put("NOREGISTER", rs.getString(35));
                data.put("KEC", rs.getString(37));
                data.put("KEL", rs.getString(38));
                data.put("REKISI", rs.getString(39));
                data.put("REKKAT", rs.getString(40));
                
                data.put("TGLTERIMA", rs.getString(41));
                lists.add(data);
            }
            rs.close();
            dbrs.closeConnection();
            return lists;
        } catch (Exception e) {
            System.out.println(e);
        } finally {
            DBResultSet.close(dbrs);
        }
        return new Vector();
    }
    
    //update data TGL_INPUT, TGL_UBAH, JATUH_TEMPO
     public static boolean updateTanggalTagihan(String tgl, String tglJthTempo,String kodeIdEsptpf) throws DBException {
        Connection connection = null;
        Statement statement = null;
        try {
            connection = getConnection();
            statement = getStatement(connection);
            String sql ="UPDATE \n" +
                        "`view_e_sptpd`\n" +
                        "SET\n" +
                        "`TGL_INPUT` = '"+tgl+"',\n" +
                        "`TGL_UBAH` = '"+Formater.formatDate(new Date(), "yyyy-MM-dd hh:mm:ss")+"',\n" +
                        "`JATUH_TEMPO` = '"+tglJthTempo+"'\n" +
                        "WHERE `KODE_ID_ESPTPD` IN ("+kodeIdEsptpf+")";
            
            statement.executeUpdate(sql);
        } catch (Exception e) {
            System.out.println(e);
            return false;
        } finally {
            DBHandler.closeConnection(connection);
        }
        return true;
    }
}
