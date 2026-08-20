/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.dimata.wpupload.entity.esptpd;

import com.dimata.dtaxintegration.entity.loghistory.PstLogHistoryTransaksi;
import com.dimata.dtaxintegration.entity.payment.PstPaymentPhrforOpenPhr;
import com.dimata.qdep.db.DBException;
import com.dimata.qdep.db.DBHandler;
import com.dimata.qdep.db.DBResultSet;
import com.dimata.qdep.db.I_DBInterface;
import com.dimata.qdep.db.I_DBType;
import com.dimata.qdep.entity.Entity;
import com.dimata.qdep.entity.I_PersintentExc;
import com.dimata.util.Command;
import com.dimata.util.lang.I_Language;
import com.dimata.webclient.AppSetting;
import com.dimata.wpupload.entity.piutang.Piutang;
import com.dimata.wpupload.entity.wpnamabadan.PstNamaBadan;
import com.dimata.wpupload.entity.wpnamabadan.PstSubjenisusaha;
import com.dimata.wpupload.entity.wpuser.PstAppUserWP;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Vector;
import org.json.JSONArray;
import org.json.JSONObject;

/**
 *
 */
public class PstViewPembayaran extends DBHandler implements I_DBInterface, I_DBType, I_PersintentExc, I_Language {
    
    public static final String TBL_VIEW_SIMPAN_E_SPTPD = "view_nama_badan";
    public static final String TBL_VIEW_E_SPTPD = AppSetting.NAMA_VIEW_ESPTPD;//"view_e_sptpd";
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
    public static final int FLD_STATUS_DOC =25;
    public static final int FLD_ID_NAMA_BADAN =26;
    public static final int FLD_TYPE_LAPORAN =27;
    public static final int FLD_NAMA_BADAN = 28;
    
    public static final int FLD_POKOK = 29;
    public static final int FLD_JENISA_USAHA = 30;
        
    public static String[] fieldNames = {
        "NPWPD",
        "TGL_INPUT",
        "MASA_PAJAK",
        "TAHUN_PAJAK",
        "TGL_REKAM",
        "NIP_REKAM",
        "ID_REKAM",
        "TGL_UBAH",
        "NIP_UBAH",
        "ID_UBAH",
        "JUMLAH_OMZET",
        "TARIF",
        "JUMLAH_PAJAK",
        "SERVICE_TAX",
        "DENDA",
        "PENGURANGAN",
        "HARUS_DIBAYAR",
        "KETERANGAN",
        "KODE_PAJAK",
        "NO_REKENING",
        "NO_SUBREKENING",
        "KODE_LOKASI",
        "NO_SPTPD",
        "NO_SSPD",
        "STATUS_LAPOR",
        "STATUS_DOC",
        "ID_NAMA_BADAN",
        "TYPE_LAPORAN",
        "NAMA_BADAN",
        "POKOK",
        "JENIS_USAHA"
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
        TYPE_STRING,
        TYPE_FLOAT,
        TYPE_INT
    };

    public PstViewPembayaran() {
    }

    public PstViewPembayaran(int i) throws DBException {
        super(new PstViewPembayaran());
    }

    public PstViewPembayaran(String sOid) throws DBException {
        super(new PstViewPembayaran(0));
        if (!locate(sOid)) {
            throw new DBException(this, DBException.RECORD_NOT_FOUND);
        } else {
            return;
        }
    }

    public PstViewPembayaran(long lOid) throws DBException {
        super(new PstViewPembayaran(0));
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
        return TBL_VIEW_E_SPTPD;
    }

    public String[] getFieldNames() {
        return fieldNames;
    }

    public int[] getFieldTypes() {
        return fieldTypes;
    }

    public String getPersistentName() {
        return new PstViewPembayaran().getClass().getName();
    }

    public static updateDenda fetchExc(long oid) throws DBException {
        try {
            updateDenda entupdateDenda = new updateDenda();
            PstViewPembayaran pstUpdDenda = new PstViewPembayaran(oid);
            entupdateDenda.setENPWPD(pstUpdDenda.getString(FLD_NPWPD));
            entupdateDenda.setETglInput(pstUpdDenda.getDate(FLD_TGL_INPUT));
            entupdateDenda.setEMasaPajak(pstUpdDenda.getString(FLD_MASA_PAJAK));
            entupdateDenda.setETahunPajak(pstUpdDenda.getString(FLD_TAHUN_PAJAK));
            entupdateDenda.setETglRekam(pstUpdDenda.getDate(FLD_TGL_REKAM));
            entupdateDenda.setENIPRekam(pstUpdDenda.getString(FLD_NIP_REKAM));
            entupdateDenda.setEIdRekam(pstUpdDenda.getString(FLD_ID_REKAM));
            entupdateDenda.setETglUbah(pstUpdDenda.getDate(FLD_TGL_UBAH));
            entupdateDenda.setENIPUbah(pstUpdDenda.getString(FLD_NIP_UBAH));
            entupdateDenda.setEIDUbah(pstUpdDenda.getString(FLD_ID_UBAH));
            entupdateDenda.setEJumlahOmzet(pstUpdDenda.getString(FLD_JUMLAH_OMZET));
            entupdateDenda.setETarif(pstUpdDenda.getdouble(FLD_TARIF));
            entupdateDenda.setEJumlahPajak(pstUpdDenda.getdouble(FLD_JUMLAH_PAJAK));
            entupdateDenda.setEServiceTax(pstUpdDenda.getdouble(FLD_SERVICE_TAX));
            entupdateDenda.setEDenda(pstUpdDenda.getdouble(FLD_DENDA));
            entupdateDenda.setEPengurangan(pstUpdDenda.getdouble(FLD_PENGURANGAN));
            entupdateDenda.setEHarusBayar(pstUpdDenda.getdouble(FLD_HARUS_DIBAYAR));
            entupdateDenda.setEKeterangan(pstUpdDenda.getString(FLD_KETERANGAN));
            entupdateDenda.setEKodePajak(pstUpdDenda.getString(FLD_KODE_PAJAK));
            entupdateDenda.setENoRekening(pstUpdDenda.getString(FLD_NO_REKENING));
            entupdateDenda.setENoSubrekening(pstUpdDenda.getString(FLD_NO_SUBREKENING));
            entupdateDenda.setEKodeLokasi(pstUpdDenda.getString(FLD_KODE_LOKASI));
            entupdateDenda.setENoSPTPD(pstUpdDenda.getString(FLD_NO_SPTPD));
            entupdateDenda.setENoSSPD(pstUpdDenda.getString(FLD_NO_SSPD));
            entupdateDenda.setStatusDoc(pstUpdDenda.getInt(FLD_STATUS_DOC));
            entupdateDenda.setStatusLapor(pstUpdDenda.getInt(FLD_STATUS_LAPOR));
            entupdateDenda.setIdNamaBadan(pstUpdDenda.getLong(FLD_ID_NAMA_BADAN));
            entupdateDenda.setTypeLaporan(pstUpdDenda.getInt(FLD_TYPE_LAPORAN));
            return entupdateDenda;
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstViewPembayaran(0), DBException.UNKNOWN);
        }
    }

    public long fetchExc(Entity entity) throws Exception {
        updateDenda entupdateDenda = fetchExc(entity.getOID());
        entity = (Entity) entupdateDenda;
        return entupdateDenda.getOID();
    }

    public static synchronized long updateExc(updateDenda entupdateDenda) throws DBException {
        try {
            if (entupdateDenda.getOID() != 0) {
                PstViewPembayaran pstUpdDenda = new PstViewPembayaran(entupdateDenda.getOID());
                //pstESPTPD.setDate(FLD_TGL_INPUT, entESPTPD.getETglInput());
                //pstESPTPD.setString(FLD_MASA_PAJAK, entESPTPD.getEMasaPajak());
                //pstESPTPD.setString(FLD_TAHUN_PAJAK, entESPTPD.getETahunPajak());
                //pstESPTPD.setDate(FLD_TGL_REKAM, entESPTPD.getETglRekam());
                //pstESPTPD.setString(FLD_NIP_REKAM, entESPTPD.getENIPRekam());
                //pstESPTPD.setString(FLD_ID_REKAM, entESPTPD.getEIdRekam());
                pstUpdDenda.setDate(FLD_TGL_UBAH, entupdateDenda.getETglUbah());
                pstUpdDenda.setString(FLD_NIP_UBAH, entupdateDenda.getENIPUbah());
                pstUpdDenda.setString(FLD_ID_UBAH, entupdateDenda.getEIDUbah());
                pstUpdDenda.setString(FLD_JUMLAH_OMZET, entupdateDenda.getEJumlahOmzet());
                pstUpdDenda.setDouble(FLD_TARIF, entupdateDenda.getETarif());
                pstUpdDenda.setDouble(FLD_JUMLAH_PAJAK, entupdateDenda.getEJumlahPajak());
                pstUpdDenda.setDouble(FLD_SERVICE_TAX, entupdateDenda.getEServiceTax());
                pstUpdDenda.setDouble(FLD_DENDA, entupdateDenda.getEDenda());
                pstUpdDenda.setDouble(FLD_PENGURANGAN, entupdateDenda.getEPengurangan());
                pstUpdDenda.setDouble(FLD_HARUS_DIBAYAR, entupdateDenda.getEHarusBayar());
                pstUpdDenda.setString(FLD_KETERANGAN, entupdateDenda.getEKeterangan());
                pstUpdDenda.setString(FLD_KODE_PAJAK, entupdateDenda.getEKodePajak());
                pstUpdDenda.setString(FLD_NO_REKENING, entupdateDenda.getENoRekening());
                pstUpdDenda.setString(FLD_NO_SUBREKENING, entupdateDenda.getENoSubrekening());
                pstUpdDenda.setString(FLD_KODE_LOKASI, entupdateDenda.getEKodeLokasi());
                pstUpdDenda.setString(FLD_NO_SPTPD, entupdateDenda.getENoSPTPD());
                pstUpdDenda.setString(FLD_NO_SSPD, entupdateDenda.getENoSSPD());
                pstUpdDenda.setInt(FLD_STATUS_DOC, entupdateDenda.getStatusDoc());
                pstUpdDenda.setInt(FLD_STATUS_LAPOR, entupdateDenda.getStatusLapor());
                pstUpdDenda.setLong(FLD_ID_NAMA_BADAN, entupdateDenda.getIdNamaBadan());
                pstUpdDenda.update();
                return entupdateDenda.getOID();
            }
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstViewPembayaran(0), DBException.UNKNOWN);
        }
        return 0;
    }

    public static synchronized long updateExcCustom(updateDenda entupdateDenda) throws DBException {
        Connection connection = null;
        Statement statement = null;
        try {
            if (entupdateDenda.getENPWPD().length() != 0) {

                connection = getConnection();
                statement = getStatement(connection);
                SimpleDateFormat simpledateformat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
                String SqlUpdate = ""
                        + "UPDATE " + TBL_VIEW_E_SPTPD + " SET "
                        + fieldNames[FLD_TGL_UBAH] + " = TO_DATE('" + simpledateformat.format(entupdateDenda.getETglUbah()) + "', 'YYYY-MM-DD HH24:MI:SS'), "
                        + fieldNames[FLD_NIP_UBAH] + " = '" + entupdateDenda.getENIPUbah() + "', "
                        + fieldNames[FLD_ID_UBAH] + " = '" + entupdateDenda.getEIDUbah() + "', "
                        + fieldNames[FLD_JUMLAH_OMZET] + " = '" + entupdateDenda.getEJumlahOmzet() + "', "
                        + fieldNames[FLD_TARIF] + " = '" + entupdateDenda.getETarif() + "', "
                        + fieldNames[FLD_JUMLAH_PAJAK] + " = '" + entupdateDenda.getEJumlahPajak() + "', "
                        + fieldNames[FLD_SERVICE_TAX] + " = '" + entupdateDenda.getEServiceTax() + "', "
                        + fieldNames[FLD_HARUS_DIBAYAR] + " = '" + entupdateDenda.getEHarusBayar() + "', "
                        + fieldNames[FLD_KETERANGAN] + " = '" + entupdateDenda.getEKeterangan() + "', "
                        + fieldNames[FLD_KODE_PAJAK] + " = '" + entupdateDenda.getEKodePajak() + "', "
                        + fieldNames[FLD_NO_REKENING] + " = '" + entupdateDenda.getENoRekening() + "', "
                        + fieldNames[FLD_NO_SUBREKENING] + "= '" + entupdateDenda.getENoSubrekening() + "', "
                        + fieldNames[FLD_KODE_LOKASI] + "= '" + entupdateDenda.getEKodeLokasi() + "' "
                        + "WHERE " + fieldNames[FLD_NPWPD] + "= '" + entupdateDenda.getENPWPD() + "' "
                        + "AND " + fieldNames[FLD_MASA_PAJAK] + "= '" + entupdateDenda.getEMasaPajak() + "' "
                        + "AND " + fieldNames[FLD_TAHUN_PAJAK] + "= '" + entupdateDenda.getETahunPajak() + "'";
                statement.executeUpdate(SqlUpdate);
            }
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstViewPembayaran(0), DBException.UNKNOWN);
        }finally {
            DBHandler.closeConnection(connection);
        }
        return 0;
    }
    public static synchronized long updateStatusDoc(updateDenda entupdateDenda) throws DBException {
        Connection connection = null;
        Statement statement = null;
        try {
            if (entupdateDenda.getENPWPD().length() != 0) {

                connection = getConnection();
                statement = getStatement(connection);
                SimpleDateFormat simpledateformat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
                String SqlUpdate = ""
                        + "UPDATE " + TBL_VIEW_E_SPTPD + " SET "
                        + fieldNames[FLD_STATUS_DOC] + "='"+entupdateDenda.getStatusDoc()+"'"
                        + " WHERE " + fieldNames[FLD_NPWPD] + "= '" + entupdateDenda.getENPWPD() + "' "
                        + "AND " + fieldNames[FLD_MASA_PAJAK] + "= '" + entupdateDenda.getEMasaPajak() + "' "
                        + "AND " + fieldNames[FLD_TAHUN_PAJAK] + "= '" + entupdateDenda.getETahunPajak() + "'"
                        + "AND KODE_ID_ESPTPD= '" + entupdateDenda.getOID() + "'";
                statement.executeUpdate(SqlUpdate);
            }
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstViewPembayaran(0), DBException.UNKNOWN);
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
            PstViewPembayaran pstupdateDenda = new PstViewPembayaran(oid);
            pstupdateDenda.delete();
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstViewPembayaran(0), DBException.UNKNOWN);
        }
        return oid;
    }

    public long deleteExc(Entity entity) throws Exception {
        if (entity == null) {
            throw new DBException(this, DBException.RECORD_NOT_FOUND);
        }
        return deleteExc(entity.getOID());
    }

    public static synchronized long insertExc(ESPTPD entESPTPD) throws DBException {
        try {
            PstViewPembayaran pstupdDenda = new PstViewPembayaran(0);
            pstupdDenda.setString(FLD_NPWPD, entESPTPD.getENPWPD());
            pstupdDenda.setDate(FLD_TGL_INPUT, entESPTPD.getETglInput());
            pstupdDenda.setString(FLD_MASA_PAJAK, entESPTPD.getEMasaPajak());
            pstupdDenda.setString(FLD_TAHUN_PAJAK, entESPTPD.getETahunPajak());
            pstupdDenda.setDate(FLD_TGL_REKAM, entESPTPD.getETglRekam());
            pstupdDenda.setString(FLD_NIP_REKAM, entESPTPD.getENIPRekam());
            pstupdDenda.setString(FLD_ID_REKAM, entESPTPD.getEIdRekam());
            pstupdDenda.setDate(FLD_TGL_UBAH, entESPTPD.getETglUbah());
            pstupdDenda.setString(FLD_NIP_UBAH, entESPTPD.getENIPUbah());
            pstupdDenda.setString(FLD_ID_UBAH, entESPTPD.getEIDUbah());
            pstupdDenda.setString(FLD_JUMLAH_OMZET, entESPTPD.getEJumlahOmzet());
            pstupdDenda.setDouble(FLD_TARIF, entESPTPD.getETarif());
            pstupdDenda.setDouble(FLD_JUMLAH_PAJAK, entESPTPD.getEJumlahPajak());
            pstupdDenda.setDouble(FLD_SERVICE_TAX, entESPTPD.getEServiceTax());
            pstupdDenda.setDouble(FLD_DENDA, entESPTPD.getEDenda());
            pstupdDenda.setDouble(FLD_PENGURANGAN, entESPTPD.getEPengurangan());
            pstupdDenda.setDouble(FLD_HARUS_DIBAYAR, entESPTPD.getEHarusBayar());
            pstupdDenda.setString(FLD_KETERANGAN, entESPTPD.getEKeterangan());
            pstupdDenda.setString(FLD_KODE_PAJAK, entESPTPD.getEKodePajak());
            pstupdDenda.setString(FLD_NO_REKENING, entESPTPD.getENoRekening());
            pstupdDenda.setString(FLD_NO_SUBREKENING, entESPTPD.getENoSubrekening());
            pstupdDenda.setString(FLD_KODE_LOKASI, entESPTPD.getEKodeLokasi());
            pstupdDenda.setString(FLD_NO_SPTPD, entESPTPD.getENoSPTPD());
            pstupdDenda.setString(FLD_NO_SSPD, entESPTPD.getENoSSPD());
            pstupdDenda.setInt(FLD_STATUS_DOC, entESPTPD.getStatusDoc());
            pstupdDenda.setInt(FLD_STATUS_LAPOR, entESPTPD.getStatusLapor());
            pstupdDenda.setLong(FLD_ID_NAMA_BADAN, entESPTPD.getIdNamaBadan());
            pstupdDenda.setInt(FLD_TYPE_LAPORAN, entESPTPD.getTypeLaporan());
            pstupdDenda.insert();
            entESPTPD.setOID(123);
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstViewPembayaran(0), DBException.UNKNOWN);
        }
        return entESPTPD.getOID();
    }

    public long insertExc(Entity entity) throws Exception {
        return insertExc((ESPTPD) entity);
    }

    public static void resultToObject(ResultSet rs, updateDenda entupdateDenda) {
        try {
            entupdateDenda.setENPWPD(rs.getString(PstViewPembayaran.fieldNames[PstViewPembayaran.FLD_NPWPD]));
            entupdateDenda.setETglInput(rs.getDate(PstViewPembayaran.fieldNames[PstViewPembayaran.FLD_TGL_INPUT]));
            entupdateDenda.setEMasaPajak(rs.getString(PstViewPembayaran.fieldNames[PstViewPembayaran.FLD_MASA_PAJAK]));
            entupdateDenda.setETahunPajak(rs.getString(PstViewPembayaran.fieldNames[PstViewPembayaran.FLD_TAHUN_PAJAK]));
            entupdateDenda.setETglRekam(rs.getDate(PstViewPembayaran.fieldNames[PstViewPembayaran.FLD_TGL_REKAM]));
            entupdateDenda.setENIPRekam(rs.getString(PstViewPembayaran.fieldNames[PstViewPembayaran.FLD_NIP_REKAM]));
            entupdateDenda.setEIdRekam(rs.getString(PstViewPembayaran.fieldNames[PstViewPembayaran.FLD_ID_REKAM]));
            entupdateDenda.setETglUbah(rs.getDate(PstViewPembayaran.fieldNames[PstViewPembayaran.FLD_TGL_UBAH]));
            entupdateDenda.setENIPUbah(rs.getString(PstViewPembayaran.fieldNames[PstViewPembayaran.FLD_NIP_UBAH]));
            entupdateDenda.setEIDUbah(rs.getString(PstViewPembayaran.fieldNames[PstViewPembayaran.FLD_ID_UBAH]));
            entupdateDenda.setEJumlahOmzet(rs.getString(PstViewPembayaran.fieldNames[PstViewPembayaran.FLD_JUMLAH_OMZET]));
            entupdateDenda.setETarif(rs.getDouble(PstViewPembayaran.fieldNames[PstViewPembayaran.FLD_TARIF]));
            entupdateDenda.setEJumlahPajak(rs.getDouble(PstViewPembayaran.fieldNames[PstViewPembayaran.FLD_JUMLAH_PAJAK]));
            entupdateDenda.setEServiceTax(rs.getDouble(PstViewPembayaran.fieldNames[PstViewPembayaran.FLD_SERVICE_TAX]));
            entupdateDenda.setEDenda(rs.getDouble(PstViewPembayaran.fieldNames[PstViewPembayaran.FLD_DENDA]));
            entupdateDenda.setEPengurangan(rs.getDouble(PstViewPembayaran.fieldNames[PstViewPembayaran.FLD_PENGURANGAN]));
            entupdateDenda.setEHarusBayar(rs.getDouble(PstViewPembayaran.fieldNames[PstViewPembayaran.FLD_HARUS_DIBAYAR]));
            entupdateDenda.setEKeterangan(rs.getString(PstViewPembayaran.fieldNames[PstViewPembayaran.FLD_KETERANGAN]));
            entupdateDenda.setEKodePajak(rs.getString(PstViewPembayaran.fieldNames[PstViewPembayaran.FLD_KODE_PAJAK]));
            entupdateDenda.setENoRekening(rs.getString(PstViewPembayaran.fieldNames[PstViewPembayaran.FLD_NO_REKENING]));
            entupdateDenda.setENoSubrekening(rs.getString(PstViewPembayaran.fieldNames[PstViewPembayaran.FLD_NO_SUBREKENING]));
            entupdateDenda.setEKodeLokasi(rs.getString(PstViewPembayaran.fieldNames[PstViewPembayaran.FLD_KODE_LOKASI]));
            entupdateDenda.setENoSPTPD(rs.getString(PstViewPembayaran.fieldNames[PstViewPembayaran.FLD_NO_SPTPD]));
            entupdateDenda.setENoSSPD(rs.getString(PstViewPembayaran.fieldNames[PstViewPembayaran.FLD_NO_SSPD]));
            entupdateDenda.setStatusDoc(rs.getInt(PstViewPembayaran.fieldNames[PstViewPembayaran.FLD_STATUS_DOC]));
            entupdateDenda.setStatusLapor(rs.getInt(PstViewPembayaran.fieldNames[PstViewPembayaran.FLD_STATUS_LAPOR]));
            entupdateDenda.setIdNamaBadan(rs.getLong(PstViewPembayaran.fieldNames[PstViewPembayaran.FLD_ID_NAMA_BADAN]));
            entupdateDenda.setTypeLaporan(rs.getInt(PstViewPembayaran.fieldNames[PstViewPembayaran.FLD_TYPE_LAPORAN]));
        } catch (Exception e) {
        }
    }

    public static void resultToObjectJoin(ResultSet rs, ViewPembayaran entPembayaran) {
        try {
            entPembayaran.setNPWPD(rs.getString(PstViewPembayaran.fieldNames[PstViewPembayaran.FLD_NPWPD]));
            entPembayaran.setNama(rs.getString(PstViewPembayaran.fieldNames[PstViewPembayaran.FLD_NAMA_BADAN]));
            entPembayaran.setMASA_PAJAK(rs.getString(PstViewPembayaran.fieldNames[PstViewPembayaran.FLD_MASA_PAJAK]));
            entPembayaran.setTAHUN_PAJAK(rs.getString(PstViewPembayaran.fieldNames[PstViewPembayaran.FLD_TAHUN_PAJAK]));
            entPembayaran.setJUMLAH_PAJAK(rs.getDouble(PstViewPembayaran.fieldNames[PstViewPembayaran.FLD_POKOK]));
            entPembayaran.setDENDA(rs.getDouble(PstViewPembayaran.fieldNames[PstViewPembayaran.FLD_DENDA]));
            entPembayaran.setHARUS_DIBAYAR(rs.getDouble(PstViewPembayaran.fieldNames[PstViewPembayaran.FLD_HARUS_DIBAYAR]));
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
            String sql = "SELECT * FROM " + TBL_VIEW_E_SPTPD;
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
                updateDenda entupdateDenda = new updateDenda();
                resultToObject(rs, entupdateDenda);
                lists.add(entupdateDenda);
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

    public static Vector listJoin(int limitStart, int recordToGet, String whereClause, String order,String kategori,String tglawal,String tglakhir) {
        Vector lists = new Vector();
        DBResultSet dbrs = null;
        try {
            String sql = "";
            if(tglawal.equals("0") && tglakhir.equals("0")){
                sql = "SELECT view_e_sptpd.`NPWPD`,view_nama_badan.`NAMA_BADAN`,`MASA_PAJAK`,`TAHUN_PAJAK`,`integrasi_pembayaran_phr_bank`.`POKOK`,view_e_sptpd.`DENDA`,`HARUS_DIBAYAR`\n" +
                        "FROM `view_e_sptpd` " +
                        "INNER JOIN `integrasi_pembayaran_phr_bank` " +
                        "ON `view_e_sptpd`.`KODE_ID_ESPTPD` = `integrasi_pembayaran_phr_bank`.`NO_ID`" 
                        + "AND `STS_REVERSAL` <> 1 " +
                        "INNER JOIN `view_nama_badan` " +
                        "ON .view_e_sptpd.`NPWPD`=`view_nama_badan`.`NPWPD` " +
                        "AND `KODE_PAJAK`= view_nama_badan.`JENIS_USAHA` AND `TYPE_LAPORAN` = "+kategori+" ";
            }else{
                sql = "SELECT view_e_sptpd.`NPWPD`,view_nama_badan.`NAMA_BADAN`,`MASA_PAJAK`,`TAHUN_PAJAK`,`integrasi_pembayaran_phr_bank`.`POKOK`,view_e_sptpd.`DENDA`,`HARUS_DIBAYAR`\n" +
                        "FROM `view_e_sptpd` " +
                        "INNER JOIN `integrasi_pembayaran_phr_bank` " +
                        "ON `view_e_sptpd`.`KODE_ID_ESPTPD` = `integrasi_pembayaran_phr_bank`.`NO_ID` "
                        + "AND `STS_REVERSAL` <> 1 " +
                        "INNER JOIN `view_nama_badan` " +
                        "ON .view_e_sptpd.`NPWPD`=`view_nama_badan`.`NPWPD` " +
                        "AND `KODE_PAJAK`= view_nama_badan.`JENIS_USAHA` AND `TYPE_LAPORAN` = "+kategori+" "+
                        "AND view_e_sptpd.`TGL_INPUT` BETWEEN '"+tglawal+"' AND '"+tglakhir+"'";
            }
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
                ViewPembayaran entpembayaran = new ViewPembayaran();
                resultToObjectJoin(rs, entpembayaran);
                lists.add(entpembayaran);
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
    
    public static void resultToObjectJoinPiutang(ResultSet rs, Piutang entPiutang) {
        try {
            entPiutang.setId_nama_badan(rs.getLong(PstViewPembayaran.fieldNames[PstViewPembayaran.FLD_ID_NAMA_BADAN]));
            entPiutang.setNpwpd(rs.getString(PstViewPembayaran.fieldNames[PstViewPembayaran.FLD_NPWPD]));
            entPiutang.setNamausaha(rs.getString(PstViewPembayaran.fieldNames[PstViewPembayaran.FLD_NAMA_BADAN]));
            entPiutang.setJenisusaha(rs.getInt(PstViewPembayaran.fieldNames[PstViewPembayaran.FLD_JENISA_USAHA]));
        } catch (Exception e) {
        }
    }

    public static Vector listJoinPiutang(int limitStart, int recordToGet, String whereClause, String order) {
        Vector lists = new Vector();
        DBResultSet dbrs = null;
        try {
            String sql = "SELECT DISTINCT `ID_NAMA_BADAN`,`view_e_sptpd`.`NPWPD`,`NAMA_BADAN`,`JENIS_USAHA` FROM `view_e_sptpd` " +
                        "INNER JOIN `view_nama_badan` " +
                        "ON `view_e_sptpd`.`ID_NAMA_BADAN` = `view_nama_badan`.`BADAN_ID`";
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
                Piutang entPiutang = new Piutang();
                resultToObjectJoinPiutang(rs, entPiutang);
                lists.add(entPiutang);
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
    
    //laporan piutang
    public static Vector listLaporanPiutang(int limitStart, int recordToGet, String whereClause, String order,String date) {
        Vector lists = new Vector();
        DBResultSet dbrs = null;
        try {
            String sql = "select\n" +
                        "	`"+PstNamaBadan.TBL_NAMABADAN+"`.`"+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NPWPD]+"`,\n" +
                        "	`"+PstNamaBadan.TBL_NAMABADAN+"`.`"+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NAMA_BADAN]+"`,\n" +
                        "	`"+PstSubjenisusaha.TBL_SUBJENISUSAHA+"`.`"+PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_NAMA]+"`,\n" +
                        "	IFNULL((select sum(`"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_HARUS_DIBAYAR]+"`) "+
                        "                 from `"+PstESPTPD.TBL_ESPTPD+"` "+
                        "                 where `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_ID_NAMA_BADAN]+"` = `"+PstNamaBadan.TBL_NAMABADAN+"`.`"+PstNamaBadan.fieldNames[PstNamaBadan.FLD_BADAN_ID]+"` "+date+"),0) as potensi,\n" +
                        "	ifnull((select sum(`"+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"`.`"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_TAGIHAN]+"`) "+
                        "                     from `"+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"` "+
                        "                           inner join `"+PstESPTPD.TBL_ESPTPD+"` \n" +
                        "                           on `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_ID_ESPTPD]+"` = `"+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"`.`"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_NOID]+"` "+
                        "                     where `"+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"`.`"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_NPWPD]+"` = `"+PstNamaBadan.TBL_NAMABADAN+"`.`"+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NPWPD]+"` "+date+"),0) as realisasi,\n" +
                        "	(IFNULL((SELECT SUM(`"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_HARUS_DIBAYAR]+"`) "+
                        "                 FROM `"+PstESPTPD.TBL_ESPTPD+"` "+
                        "               WHERE `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_ID_NAMA_BADAN]+"` = `"+PstNamaBadan.TBL_NAMABADAN+"`.`"+PstNamaBadan.fieldNames[PstNamaBadan.FLD_BADAN_ID]+"` "+date+"),0) - \n" +
                        "	  IFNULL((select sum(`"+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"`.`"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_TAGIHAN]+"`) "+
                        "                   from `"+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"` "+
                        "                           inner join `"+PstESPTPD.TBL_ESPTPD+"` \n" +
                        "                           on `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_ID_ESPTPD]+"` = `"+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"`.`"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_NOID]+"` "+
                        "                     where `"+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"`.`"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_NPWPD]+"` = `"+PstNamaBadan.TBL_NAMABADAN+"`.`"+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NPWPD]+"` "+date+"),0)\n" +
                        "	) as piutang\n" +
                        "from `"+PstNamaBadan.TBL_NAMABADAN+"`\n" +
                        "	inner join `"+PstSubjenisusaha.TBL_SUBJENISUSAHA+"`\n" +
                        "		on `"+PstNamaBadan.TBL_NAMABADAN+"`.`"+PstNamaBadan.fieldNames[PstNamaBadan.FLD_KODE_JENIS_USAHA]+"` = `"+PstSubjenisusaha.TBL_SUBJENISUSAHA+"`.`"+PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_NOMOR]+"`\n";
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
                dataPiutang.put("npwpd", rs.getString(PstNamaBadan.fieldNames[PstNamaBadan.FLD_NPWPD]));
                dataPiutang.put("namaBadan", rs.getString(PstNamaBadan.fieldNames[PstNamaBadan.FLD_NAMA_BADAN]));
                dataPiutang.put("jenisUsaha", rs.getString(PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_NAMA]));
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
    
    //laporan denda
    public static Vector listLaporanDenda(int limitStart, int recordToGet, String whereClause, String order,String date) {
        Vector lists = new Vector();
        DBResultSet dbrs = null;
        try {
            String sql = "select\n" +
                        "	`"+PstNamaBadan.TBL_NAMABADAN+"`.`"+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NPWPD]+"`,\n" +
                        "	`"+PstNamaBadan.TBL_NAMABADAN+"`.`"+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NAMA_BADAN]+"`,\n" +
                        "	`"+PstSubjenisusaha.TBL_SUBJENISUSAHA+"`.`"+PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_NAMA]+"`,\n" +
                        "	IFNULL((select sum(`"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_DENDA]+"`) "+
                        "                 from `"+PstESPTPD.TBL_ESPTPD+"` "+
                        "                 where `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_ID_NAMA_BADAN]+"` = `"+PstNamaBadan.TBL_NAMABADAN+"`.`"+PstNamaBadan.fieldNames[PstNamaBadan.FLD_BADAN_ID]+"` "+date+"),0) as potensi,\n" +
                        "	ifnull((select sum(`"+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"`.`"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_DENDA]+"`) "+
                        "                     from `"+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"` "+
                        "                           inner join `"+PstESPTPD.TBL_ESPTPD+"` \n" +
                        "                           on `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_ID_ESPTPD]+"` = `"+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"`.`"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_NOID]+"` "+
                        "                     where `"+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"`.`"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_NPWPD]+"` = `"+PstNamaBadan.TBL_NAMABADAN+"`.`"+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NPWPD]+"` "+date+"),0) as realisasi,\n" +
                        "	(IFNULL((SELECT SUM(`"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_DENDA]+"`) "+
                        "                 FROM `"+PstESPTPD.TBL_ESPTPD+"` "+
                        "               WHERE `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_ID_NAMA_BADAN]+"` = `"+PstNamaBadan.TBL_NAMABADAN+"`.`"+PstNamaBadan.fieldNames[PstNamaBadan.FLD_BADAN_ID]+"` "+date+"),0) - \n" +
                        "	  IFNULL((select sum(`"+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"`.`"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_DENDA]+"`) "+
                        "                   from `"+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"` "+
                        "                           inner join `"+PstESPTPD.TBL_ESPTPD+"` \n" +
                        "                           on `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_ID_ESPTPD]+"` = `"+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"`.`"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_NOID]+"` "+
                        "                     where `"+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"`.`"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_NPWPD]+"` = `"+PstNamaBadan.TBL_NAMABADAN+"`.`"+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NPWPD]+"` "+date+"),0)\n" +
                        "	) as piutang\n" +
                        "from `"+PstNamaBadan.TBL_NAMABADAN+"`\n" +
                        "	inner join `"+PstSubjenisusaha.TBL_SUBJENISUSAHA+"`\n" +
                        "		on `"+PstNamaBadan.TBL_NAMABADAN+"`.`"+PstNamaBadan.fieldNames[PstNamaBadan.FLD_KODE_JENIS_USAHA]+"` = `"+PstSubjenisusaha.TBL_SUBJENISUSAHA+"`.`"+PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_NOMOR]+"`\n";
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
                dataPiutang.put("npwpd", rs.getString(PstNamaBadan.fieldNames[PstNamaBadan.FLD_NPWPD]));
                dataPiutang.put("namaBadan", rs.getString(PstNamaBadan.fieldNames[PstNamaBadan.FLD_NAMA_BADAN]));
                dataPiutang.put("jenisUsaha", rs.getString(PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_NAMA]));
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
    
    public static Vector listPiutangjsnbadan(int limitStart, int recordToGet, String whereClause, String order) {
        Vector lists = new Vector();
        DBResultSet dbrs = null;
        try {
            String sql = "SELECT DISTINCT `KODE_PAJAK` FROM `view_e_sptpd` " +
                        "INNER JOIN `tb_usaha` " +
                        "ON `tb_usaha`.`nomor` = `view_e_sptpd`.`KODE_PAJAK`";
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
                Piutang entPiutang = new Piutang();
                resultToObjectJoinPiutang(rs, entPiutang);
                lists.add(entPiutang);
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
    
    public static int checkExistData(int limitStart, int recordToGet, String whereClause, String order) {
        int countExistData = 0;
        DBResultSet dbrs = null;
        try {
            String sql = "SELECT COUNT(*) AS JUMLAH_DATA FROM view_all_simpatda ";// + TBL_ESPTPD;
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

    public static boolean checkOID(long entESPTPDId) {
        DBResultSet dbrs = null;
        boolean result = false;
        try {
            String sql = "SELECT * FROM " + TBL_VIEW_E_SPTPD + " WHERE "
                    + PstViewPembayaran.fieldNames[PstViewPembayaran.FLD_NPWPD] + " = " + entESPTPDId;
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
            String sql = "SELECT COUNT(" + PstViewPembayaran.fieldNames[PstViewPembayaran.FLD_NPWPD] + ") FROM " + TBL_VIEW_E_SPTPD;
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
            sql = sql + " WHERE ID='"+id+"' AND TAHUN='"+tahun+"' AND BULAN='"+bulan+"'";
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
            if(!tahun.equals("") && !masaPajak.equals("") && !npwpd.equals("") && !namaFile.equals("")){
                String sql ="UPDATE "+TBL_VIEW_E_SPTPD+" SET FILE_DOKUMENT_UPLOAD='"+namaFile+"' WHERE NPWPD='"+npwpd+"' AND MASA_PAJAK='"+masaPajak+"' AND TAHUN_PAJAK='"+tahun+"'";
                int result = execUpdate(sql);
}
        }
        catch(Exception e) {
        }
        return hasil;
    }
     
    public static boolean checkESPTDEXIST(String entESPTPDId) {
        DBResultSet dbrs = null;
        boolean result = false;
        try {
            String sql = "SELECT * FROM " + TBL_VIEW_E_SPTPD + " WHERE "+entESPTPDId;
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
    //view potensi,realisasi,piutang 
    public static List pajakPerBadan(int limitStart, int recordToGet,String whereClause ,String whereClause2, String order, String order2){
        List <JSONObject> dataTagihan = new ArrayList<>();
        DBResultSet dbrs = null;
        try {
            String sql = "SELECT\n" +
                "`KODE_ID`,\n" +
                "`NAMA`,\n" +
                "`BADAN_ID`,\n" +
                "`TYPE_PAJAK`,\n" +
                "`SUB_PAJAK`,\n" +
                "`KODE_PAJAK`,\n" +
                "`NPWPD`,\n" +
                "`TGL_INPUT`,\n" +
                "`NAMA_JNS_USAHA`,\n"+
                " IFNULL(SUM(POTENSI),'0') AS POTENSI,\n" +
                " IFNULL(SUM(REALISASI),'0') AS REALISASI,\n" +
                " IFNULL((SUM(POTENSI)-SUM(REALISASI)),'0') AS PIUTANG\n" +
                "  FROM(\n" +
                "SELECT\n" +
                "  0				      	AS `KODE_ID`,\n" +
                "  nm.`NAMA_BADAN`			AS `NAMA`,\n" +
                "  nm.`BADAN_ID`      			AS `BADAN_ID`,\n" +
                "  nm.`KODE_JENIS_WP`   			AS `TYPE_PAJAK`,\n" +
                "  nm.`KODE_JENIS_USAHA`     		AS `SUB_PAJAK`,\n" +
                "  nm.`KODE_JENIS_USAHA`   		AS `KODE_PAJAK`,\n" +
                "  nm.`NPWPD`         			AS `NPWPD`,\n" +
                "  0		     			AS `TGL_INPUT`,\n" +
                "  ush.`nama`				AS `NAMA_JNS_USAHA`,\n" +
                "  0					AS `POTENSI`,\n" +
                "  0                                   	AS `REALISASI`,\n" +
                "  0                                   	AS `PIUTANG`\n" +
                "FROM `view_nama_badan` nm \n" +
                " INNER JOIN `tb_usaha` ush\n" +
                "  ON ush.`nomor` = nm.`KODE_JENIS_USAHA`"+
                " WHERE nm.`PARENT_ID` !=0 "+
                " "+whereClause2+
                    
                " UNION\n" +
                "SELECT\n" +
                "  tgh.`KODE_ID_ESPTPD`		      	AS `KODE_ID`,\n" +
                "  nm.`NAMA_BADAN`			AS `NAMA`,\n" +
                "  nm.`BADAN_ID`      			AS `BADAN_ID`,\n" +
                "  nm.`KODE_JENIS_WP`                   AS `TYPE_PAJAK`,\n" +
                "  nm.`KODE_JENIS_USAHA`     		AS `SUB_PAJAK`,\n" +
                "  nm.`KODE_JENIS_USAHA`   		AS `KODE_PAJAK`,\n" +
                "  nm.`NPWPD`         			AS `NPWPD`,\n" +
                "  tgh.`TGL_INPUT`     			AS `TGL_INPUT`,\n" +
                "  ush.`nama`				AS `NAMA_JNS_USAHA`,\n" +
                "  SUM(tgh.`HARUS_DIBAYAR`)		AS `POTENSI`,\n" +
                "  0                                   	AS `REALISASI`,\n" +
                "  0                                   	AS `PIUTANG`\n" +
                "FROM `view_nama_badan` nm \n" +
                " LEFT JOIN `view_e_sptpd` tgh\n" +
                "  ON tgh.`ID_NAMA_BADAN` = nm.`BADAN_ID`\n" +
                " INNER JOIN `tb_usaha` ush\n" +
                "  ON ush.`nomor` = nm.`KODE_JENIS_USAHA`"+
                "WHERE 1=1 "+whereClause+
                " "+order+
                    
                "UNION\n" +
                "SELECT\n" +
                "  tgh.`KODE_ID_ESPTPD`		      	AS `KODE_ID`,\n" +
                "  nm.`NAMA_BADAN`			AS `NAMA`,\n" +
                "  nm.`BADAN_ID`      			AS `BADAN_ID`,\n" +
                "  tgh.`TYPE_PAJAK`    			AS `TYPE_PAJAK`,\n" +
                "  nm.`KODE_JENIS_USAHA`     		AS `SUB_PAJAK`,\n" +
                "  tgh.`KODE_PAJAK`    			AS `KODE_PAJAK`,\n" +
                "  tgh.`NPWPD`         			AS `NPWPD`,\n" +
                "  tgh.`TGL_INPUT`     			AS `TGL_INPUT`,\n" +
                "  ush.`nama`   			AS `NAMA_JNS_USAHA`,\n" +
                "  0                    		AS `POTENSI`,\n" +
                "  SUM(bayar.`TAGIHAN`)			AS `REALISASI`,\n" +
                "  0                                   	AS `PIUTANG`\n" +
                "FROM `view_e_sptpd` tgh\n" +
                " INNER JOIN `view_nama_badan` nm\n" +
                "  ON tgh.`ID_NAMA_BADAN` = nm.`BADAN_ID`\n" +
                " INNER JOIN `tb_usaha` ush\n" +
                "  ON ush.`nomor` = nm.`KODE_JENIS_USAHA`\n" +
                " INNER JOIN `integrasi_pembayaran_phr_bank` bayar\n" +
                "  ON bayar.`NO_ID` = tgh.`KODE_ID_ESPTPD`"+
                "       WHERE 1=1 "+whereClause+
                "       "+order+
                ")view_all_simpatda "+order2;
            if (limitStart == 0 && recordToGet == 0) {
                sql = sql + "";
            } else {
                sql = sql + " LIMIT " + limitStart + "," + recordToGet;
            }
            dbrs = DBHandler.execQueryResult(sql);
            ResultSet rs = dbrs.getResultSet();
            while (rs.next()) {
                JSONObject data = new JSONObject();
                data.put("kode_id", rs.getString("KODE_ID"));
                data.put("nama", rs.getString("NAMA"));
                data.put("namajnsusaha", rs.getString("NAMA_JNS_USAHA"));
                data.put("badanid", rs.getString("BADAN_ID"));
                data.put("tipepajak", rs.getString("TYPE_PAJAK"));
                data.put("subpajak", rs.getString("SUB_PAJAK"));
                data.put("kodekpajak", rs.getString("KODE_PAJAK"));
                data.put("npwpd", rs.getString("NPWPD"));
                data.put("tglinput", rs.getString("TGL_INPUT"));
                data.put("potensi", rs.getString("POTENSI"));
                data.put("realisasi", rs.getString("REALISASI"));
                data.put("piutang", rs.getString("PIUTANG"));
                dataTagihan.add(data);
            }
            rs.close();
            return dataTagihan;
        } catch (Exception e) {
            System.out.println(e);
        } finally {
            DBResultSet.close(dbrs);
        }
        return dataTagihan;
    }
    public static List pajakPerJenis(int limitStart, int recordToGet,String whereClause ,String whereClause2, String order, String order2){
        List <JSONObject> dataTagihan = new ArrayList<>();
        DBResultSet dbrs = null;
        try {
            String sql = "SELECT\n" +
                "`KODE_ID`,\n" +
                "`NAMA`,\n" +
                "`BADAN_ID`,\n" +
                "`TYPE_PAJAK`,\n" +
                "`SUB_PAJAK`,\n" +
                "`KODE_PAJAK`,\n" +
                "`NPWPD`,\n" +
                "`TGL_INPUT`,\n" +
                "`NAMA_JNS_USAHA`,\n"+
                " SUM(POTENSI) AS POTENSI,\n" +
                " SUM(REALISASI) AS REALISASI,\n" +
                " (SUM(POTENSI)-SUM(REALISASI)) AS PIUTANG\n" +
                "  FROM(\n" +
                "SELECT\n" +
                "  0				      	AS `KODE_ID`,\n" +
                "  nm.`NAMA_BADAN`			AS `NAMA`,\n" +
                "  nm.`BADAN_ID`      			AS `BADAN_ID`,\n" +
                "  nm.`KODE_JENIS_WP`   			AS `TYPE_PAJAK`,\n" +
                "  nm.`KODE_JENIS_USAHA`     		AS `SUB_PAJAK`,\n" +
                "  nm.`KODE_JENIS_USAHA`   		AS `KODE_PAJAK`,\n" +
                "  nm.`NPWPD`         			AS `NPWPD`,\n" +
                "  0		     			AS `TGL_INPUT`,\n" +
                "  ush.`nama`				AS `NAMA_JNS_USAHA`,\n" +
                "  0					AS `POTENSI`,\n" +
                "  0                                   	AS `REALISASI`,\n" +
                "  0                                   	AS `PIUTANG`\n" +
                "FROM `view_nama_badan` nm \n" +
                " INNER JOIN `tb_usaha` ush\n" +
                "  ON ush.`nomor` = nm.`KODE_JENIS_USAHA`"+
                " WHERE nm.`PARENT_ID` !=0 "+
                " "+whereClause2+
                    
                " UNION\n" +
                "SELECT\n" +
                "  tgh.`KODE_ID_ESPTPD`		      	AS `KODE_ID`,\n" +
                "  nm.`NAMA_BADAN`			AS `NAMA`,\n" +
                "  nm.`BADAN_ID`      			AS `BADAN_ID`,\n" +
                "  nm.`KODE_JENIS_WP`                   AS `TYPE_PAJAK`,\n" +
                "  nm.`KODE_JENIS_USAHA`     		AS `SUB_PAJAK`,\n" +
                "  nm.`KODE_JENIS_USAHA`   		AS `KODE_PAJAK`,\n" +
                "  nm.`NPWPD`         			AS `NPWPD`,\n" +
                "  tgh.`TGL_INPUT`     			AS `TGL_INPUT`,\n" +
                "  ush.`nama`				AS `NAMA_JNS_USAHA`,\n" +
                "  SUM(tgh.`HARUS_DIBAYAR`)		AS `POTENSI`,\n" +
                "  0                                   	AS `REALISASI`,\n" +
                "  0                                   	AS `PIUTANG`\n" +
                "FROM `view_nama_badan` nm \n" +
                " LEFT JOIN `view_e_sptpd` tgh\n" +
                "  ON tgh.`ID_NAMA_BADAN` = nm.`BADAN_ID`\n" +
                " INNER JOIN `tb_usaha` ush\n" +
                "  ON ush.`nomor` = nm.`KODE_JENIS_USAHA`"+
                "WHERE 1=1 "+whereClause+
                " "+order+
                    
                "UNION\n" +
                "SELECT\n" +
                "  tgh.`KODE_ID_ESPTPD`		      	AS `KODE_ID`,\n" +
                "  nm.`NAMA_BADAN`			AS `NAMA`,\n" +
                "  nm.`BADAN_ID`      			AS `BADAN_ID`,\n" +
                "  tgh.`TYPE_PAJAK`    			AS `TYPE_PAJAK`,\n" +
                "  nm.`KODE_JENIS_USAHA`     		AS `SUB_PAJAK`,\n" +
                "  tgh.`KODE_PAJAK`    			AS `KODE_PAJAK`,\n" +
                "  tgh.`NPWPD`         			AS `NPWPD`,\n" +
                "  tgh.`TGL_INPUT`     			AS `TGL_INPUT`,\n" +
                "  ush.`nama`   			AS `NAMA_JNS_USAHA`,\n" +
                "  0                    		AS `POTENSI`,\n" +
                "  SUM(bayar.`TAGIHAN`)			AS `REALISASI`,\n" +
                "  0                                   	AS `PIUTANG`\n" +
                "FROM `view_e_sptpd` tgh\n" +
                " INNER JOIN `view_nama_badan` nm\n" +
                "  ON tgh.`ID_NAMA_BADAN` = nm.`BADAN_ID`\n" +
                " INNER JOIN `tb_usaha` ush\n" +
                "  ON ush.`nomor` = nm.`KODE_JENIS_USAHA`\n" +
                " INNER JOIN `integrasi_pembayaran_phr_bank` bayar\n" +
                "  ON bayar.`NO_ID` = tgh.`KODE_ID_ESPTPD`"+
                "       WHERE 1=1 "+whereClause+
                "       "+order+
                ")view_all_simpatda "+order2;
            if (limitStart == 0 && recordToGet == 0) {
                sql = sql + "";
            } else {
                sql = sql + " LIMIT " + limitStart + "," + recordToGet;
            }
            dbrs = DBHandler.execQueryResult(sql);
            ResultSet rs = dbrs.getResultSet();
            while (rs.next()) {
                JSONObject data = new JSONObject();
                data.put("kode_id", rs.getString("KODE_ID"));
                data.put("nama", rs.getString("NAMA"));
                data.put("namajnsusaha", rs.getString("NAMA_JNS_USAHA"));
                data.put("badanid", rs.getString("BADAN_ID"));
                data.put("tipepajak", rs.getString("TYPE_PAJAK"));
                data.put("subpajak", rs.getString("SUB_PAJAK"));
                data.put("kodekpajak", rs.getString("KODE_PAJAK"));
                data.put("npwpd", rs.getString("NPWPD"));
                data.put("tglinput", rs.getString("TGL_INPUT"));
                data.put("potensi", rs.getString("POTENSI"));
                data.put("realisasi", rs.getString("REALISASI"));
                data.put("piutang", rs.getString("PIUTANG"));
                dataTagihan.add(data);
            }
            rs.close();
            return dataTagihan;
        } catch (Exception e) {
            System.out.println(e);
        } finally {
            DBResultSet.close(dbrs);
        }
        return dataTagihan;
    }
    
    //view potensi,realisasi,piutang DENDA
    public static List getAllPajakTagihanDenda(int limitStart, int recordToGet,String whereClause, String order, String order2){
        List <JSONObject> dataTagihan = new ArrayList<>();
        DBResultSet dbrs = null;
        try {
            String sql = "SELECT\n" +
                "`KODE_ID`,\n" +
                "`NAMA`,\n" +
                "`BADAN_ID`,\n" +
                "`TYPE_PAJAK`,\n" +
                "`SUB_PAJAK`,\n" +
                "`KODE_PAJAK`,\n" +
                "`NPWPD`,\n" +
                "`TGL_INPUT`,\n" +
                "`NAMA_JNS_USAHA`,\n"+
                " SUM(POTENSI) AS POTENSI,\n" +
                " SUM(REALISAI) AS REALISASI,\n" +
                " SUM(PIUTANG) AS PIUTANG\n" +
                "  FROM(\n" +
                "SELECT\n" +
                "  `view_all_simpatda`.`KODE_ID`       AS `KODE_ID`,\n" +
                "  `view_all_simpatda`.`NAMA`          AS `NAMA`,\n" +
                "  `view_all_simpatda`.`BADAN_ID`      AS `BADAN_ID`,\n" +
                "  `view_all_simpatda`.`TYPE_PAJAK`    AS `TYPE_PAJAK`,\n" +
                "  `view_all_simpatda`.`SUB_PAJAK`     AS `SUB_PAJAK`,\n" +
                "  `view_all_simpatda`.`KODE_PAJAK`    AS `KODE_PAJAK`,\n" +
                "  `view_all_simpatda`.`NPWPD`         AS `NPWPD`,\n" +
                "  `view_all_simpatda`.`TGL_INPUT`     AS `TGL_INPUT`,\n" +
                "  `tbu`.`nama`                        AS `NAMA_JNS_USAHA`,\n"+
                "  SUM(`view_all_simpatda`.`DENDA`)   AS `POTENSI`,\n" +
                "  0                                   AS `REALISAI`,\n" +
                "  0                                   AS `PIUTANG`\n" +
                "FROM `view_all_simpatda`\n" +
                " INNER JOIN `tb_usaha` tbu\n" +
                " ON tbu.`nomor` = view_all_simpatda.`KODE_PAJAK`\n"+
                "WHERE 1=1 "+whereClause+
                " "+order+
                "UNION\n" +
                "SELECT\n" +
                "  `view_all_simpatda`.`KODE_ID`       AS `KODE_ID`,\n" +
                "  `view_all_simpatda`.`NAMA`          AS `NAMA`,\n" +
                "  `view_all_simpatda`.`BADAN_ID`      AS `BADAN_ID`,\n" +
                "  `view_all_simpatda`.`TYPE_PAJAK`    AS `TYPE_PAJAK`,\n" +
                "  `view_all_simpatda`.`SUB_PAJAK`     AS `SUB_PAJAK`,\n" +
                "  `view_all_simpatda`.`KODE_PAJAK`    AS `KODE_PAJAK`,\n" +
                "  `view_all_simpatda`.`NPWPD`         AS `NPWPD`,\n" +
                "  `view_all_simpatda`.`TGL_INPUT`     AS `TGL_INPUT`,\n" +
                "  `tbu`.`nama`                        AS `NAMA_JNS_USAHA`,\n"+
                "  0                                   AS `POTENSI`,\n" +
                "  SUM(`integrasi_pembayaran_phr_bank`.`DENDA`)   AS `REALISAI`,\n" +
                "  0                                   AS `PIUTANG`\n" +
                "FROM\n" +
                "`view_all_simpatda`\n" +
                "INNER JOIN `integrasi_pembayaran_phr_bank`\n" +
                " ON `integrasi_pembayaran_phr_bank`.`NO_ID` = `view_all_simpatda`.`kode_id`\n" +
                "INNER JOIN `tb_usaha` tbu\n" +
                " ON tbu.`nomor` = view_all_simpatda.`KODE_PAJAK`"+
                "       WHERE 1=1 "+whereClause+
                "       "+order+
                "UNION\n" +
                "SELECT\n" +
                "  `view_all_simpatda`.`KODE_ID`       AS `KODE_ID`,\n" +
                "  `view_all_simpatda`.`NAMA`          AS `NAMA`,\n" +
                "  `view_all_simpatda`.`BADAN_ID`      AS `BADAN_ID`,\n" +
                "  `view_all_simpatda`.`TYPE_PAJAK`    AS `TYPE_PAJAK`,\n" +
                "  `view_all_simpatda`.`SUB_PAJAK`     AS `SUB_PAJAK`,\n" +
                "  `view_all_simpatda`.`KODE_PAJAK`    AS `KODE_PAJAK`,\n" +
                "  `view_all_simpatda`.`NPWPD`         AS `NPWPD`,\n" +
                "  `view_all_simpatda`.`TGL_INPUT`     AS `TGL_INPUT`,\n" +
                "  `tbu`.`nama`                        AS `NAMA_JNS_USAHA`,\n"+
                "  0                                   AS `POTENSI`,\n" +
                "  0				       AS `REALISAI`,\n" +
                "  SUM(`view_all_simpatda`.`DENDA`)   AS `PIUTANG`\n" +
                "FROM\n" +
                "`view_all_simpatda`\n" +
                " INNER JOIN `tb_usaha` tbu\n" +
                " ON tbu.`nomor` = view_all_simpatda.`KODE_PAJAK`\n"+
                "WHERE view_all_simpatda.`kode_id` \n" +
                "	NOT IN (SELECT `NO_ID` FROM `integrasi_pembayaran_phr_bank`)\n" +
                "       "+whereClause+
                "       "+order+
                "	)view_all_simpatda "+order+" "+order2;
            if (limitStart == 0 && recordToGet == 0) {
                sql = sql + "";
            } else {
                sql = sql + " LIMIT " + limitStart + "," + recordToGet;
            }
            dbrs = DBHandler.execQueryResult(sql);
            ResultSet rs = dbrs.getResultSet();
            while (rs.next()) {
                JSONObject data = new JSONObject();
                data.put("kode_id", rs.getString("KODE_ID"));
                data.put("nama", rs.getString("NAMA"));
                data.put("namajnsusaha", rs.getString("NAMA_JNS_USAHA"));
                data.put("badanid", rs.getString("BADAN_ID"));
                data.put("tipepajak", rs.getString("TYPE_PAJAK"));
                data.put("subpajak", rs.getString("SUB_PAJAK"));
                data.put("kodekpajak", rs.getString("KODE_PAJAK"));
                data.put("npwpd", rs.getString("NPWPD"));
                data.put("tglinput", rs.getString("TGL_INPUT"));
                data.put("potensi", rs.getString("POTENSI"));
                data.put("realisasi", rs.getString("REALISASI"));
                data.put("piutang", rs.getString("PIUTANG"));
                dataTagihan.add(data);
            }
            rs.close();
            return dataTagihan;
        } catch (Exception e) {
            System.out.println(e);
        } finally {
            DBResultSet.close(dbrs);
        }
        return dataTagihan;
    }
}
