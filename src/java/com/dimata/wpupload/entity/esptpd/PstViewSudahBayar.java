/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.dimata.wpupload.entity.esptpd;

import com.dimata.abt_pdam.entity.jenisPajak.PstJenisPajak;
import com.dimata.dtaxintegration.entity.loghistory.PstLogHistoryTransaksi;
import com.dimata.dtaxintegration.entity.payment.PaymentPhrforOpenPhr;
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
import com.dimata.wpupload.entity.reklame.PstReklamedenda;
import com.dimata.wpupload.entity.reklame.PstReklamepermohonan;
import com.dimata.wpupload.entity.typeBayar.PstTypebayar;
import com.dimata.wpupload.entity.wpnamabadan.NamaBadan;
import com.dimata.wpupload.entity.wpnamabadan.PstNamaBadan;
import com.dimata.wpupload.entity.wpnamabadan.PstSubjenisusaha;
import com.dimata.wpupload.entity.wpnamabadan.Subjenisusaha;
import com.dimata.wpupload.entity.wpuser.PstAppUserWP;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.text.SimpleDateFormat;
import java.util.HashMap;
import java.util.Vector;

/**
 *
 */
public class PstViewSudahBayar extends DBHandler implements I_DBInterface, I_DBType, I_PersintentExc, I_Language {
    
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
    //
    public static final int FLD_KODE_ID_ESPTPD = 29;
     public static final int FLD_TAGIHAN = 30;
    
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
        //
        "KODE_ID_ESPTPD",
        "TAGIHAN"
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
        TYPE_LONG,
        TYPE_FLOAT
    };

    public PstViewSudahBayar() {
    }

    public PstViewSudahBayar(int i) throws DBException {
        super(new PstViewSudahBayar());
    }

    public PstViewSudahBayar(String sOid) throws DBException {
        super(new PstViewSudahBayar(0));
        if (!locate(sOid)) {
            throw new DBException(this, DBException.RECORD_NOT_FOUND);
        } else {
            return;
        }
    }

    public PstViewSudahBayar(long lOid) throws DBException {
        super(new PstViewSudahBayar(0));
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
        return new PstViewSudahBayar().getClass().getName();
    }

    public static updateDenda fetchExc(long oid) throws DBException {
        try {
            updateDenda entupdateDenda = new updateDenda();
            PstViewSudahBayar pstUpdDenda = new PstViewSudahBayar(oid);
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
            throw new DBException(new PstViewSudahBayar(0), DBException.UNKNOWN);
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
                PstViewSudahBayar pstUpdDenda = new PstViewSudahBayar(entupdateDenda.getOID());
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
            throw new DBException(new PstViewSudahBayar(0), DBException.UNKNOWN);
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
            throw new DBException(new PstViewSudahBayar(0), DBException.UNKNOWN);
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
            throw new DBException(new PstViewSudahBayar(0), DBException.UNKNOWN);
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
            PstViewSudahBayar pstupdateDenda = new PstViewSudahBayar(oid);
            pstupdateDenda.delete();
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstViewSudahBayar(0), DBException.UNKNOWN);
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
            PstViewSudahBayar pstupdDenda = new PstViewSudahBayar(0);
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
            throw new DBException(new PstViewSudahBayar(0), DBException.UNKNOWN);
        }
        return entESPTPD.getOID();
    }

    public long insertExc(Entity entity) throws Exception {
        return insertExc((ESPTPD) entity);
    }

    public static void resultToObject(ResultSet rs, updateDenda entupdateDenda) {
        try {
            entupdateDenda.setENPWPD(rs.getString(PstViewSudahBayar.fieldNames[PstViewSudahBayar.FLD_NPWPD]));
            entupdateDenda.setETglInput(rs.getDate(PstViewSudahBayar.fieldNames[PstViewSudahBayar.FLD_TGL_INPUT]));
            entupdateDenda.setEMasaPajak(rs.getString(PstViewSudahBayar.fieldNames[PstViewSudahBayar.FLD_MASA_PAJAK]));
            entupdateDenda.setETahunPajak(rs.getString(PstViewSudahBayar.fieldNames[PstViewSudahBayar.FLD_TAHUN_PAJAK]));
            entupdateDenda.setETglRekam(rs.getDate(PstViewSudahBayar.fieldNames[PstViewSudahBayar.FLD_TGL_REKAM]));
            entupdateDenda.setENIPRekam(rs.getString(PstViewSudahBayar.fieldNames[PstViewSudahBayar.FLD_NIP_REKAM]));
            entupdateDenda.setEIdRekam(rs.getString(PstViewSudahBayar.fieldNames[PstViewSudahBayar.FLD_ID_REKAM]));
            entupdateDenda.setETglUbah(rs.getDate(PstViewSudahBayar.fieldNames[PstViewSudahBayar.FLD_TGL_UBAH]));
            entupdateDenda.setENIPUbah(rs.getString(PstViewSudahBayar.fieldNames[PstViewSudahBayar.FLD_NIP_UBAH]));
            entupdateDenda.setEIDUbah(rs.getString(PstViewSudahBayar.fieldNames[PstViewSudahBayar.FLD_ID_UBAH]));
            entupdateDenda.setEJumlahOmzet(rs.getString(PstViewSudahBayar.fieldNames[PstViewSudahBayar.FLD_JUMLAH_OMZET]));
            entupdateDenda.setETarif(rs.getDouble(PstViewSudahBayar.fieldNames[PstViewSudahBayar.FLD_TARIF]));
            entupdateDenda.setEJumlahPajak(rs.getDouble(PstViewSudahBayar.fieldNames[PstViewSudahBayar.FLD_JUMLAH_PAJAK]));
            entupdateDenda.setEServiceTax(rs.getDouble(PstViewSudahBayar.fieldNames[PstViewSudahBayar.FLD_SERVICE_TAX]));
            entupdateDenda.setEDenda(rs.getDouble(PstViewSudahBayar.fieldNames[PstViewSudahBayar.FLD_DENDA]));
            entupdateDenda.setEPengurangan(rs.getDouble(PstViewSudahBayar.fieldNames[PstViewSudahBayar.FLD_PENGURANGAN]));
            entupdateDenda.setEHarusBayar(rs.getDouble(PstViewSudahBayar.fieldNames[PstViewSudahBayar.FLD_HARUS_DIBAYAR]));
            entupdateDenda.setEKeterangan(rs.getString(PstViewSudahBayar.fieldNames[PstViewSudahBayar.FLD_KETERANGAN]));
            entupdateDenda.setEKodePajak(rs.getString(PstViewSudahBayar.fieldNames[PstViewSudahBayar.FLD_KODE_PAJAK]));
            entupdateDenda.setENoRekening(rs.getString(PstViewSudahBayar.fieldNames[PstViewSudahBayar.FLD_NO_REKENING]));
            entupdateDenda.setENoSubrekening(rs.getString(PstViewSudahBayar.fieldNames[PstViewSudahBayar.FLD_NO_SUBREKENING]));
            entupdateDenda.setEKodeLokasi(rs.getString(PstViewSudahBayar.fieldNames[PstViewSudahBayar.FLD_KODE_LOKASI]));
            entupdateDenda.setENoSPTPD(rs.getString(PstViewSudahBayar.fieldNames[PstViewSudahBayar.FLD_NO_SPTPD]));
            entupdateDenda.setENoSSPD(rs.getString(PstViewSudahBayar.fieldNames[PstViewSudahBayar.FLD_NO_SSPD]));
            entupdateDenda.setStatusDoc(rs.getInt(PstViewSudahBayar.fieldNames[PstViewSudahBayar.FLD_STATUS_DOC]));
            entupdateDenda.setStatusLapor(rs.getInt(PstViewSudahBayar.fieldNames[PstViewSudahBayar.FLD_STATUS_LAPOR]));
            entupdateDenda.setIdNamaBadan(rs.getLong(PstViewSudahBayar.fieldNames[PstViewSudahBayar.FLD_ID_NAMA_BADAN]));
            entupdateDenda.setTypeLaporan(rs.getInt(PstViewSudahBayar.fieldNames[PstViewSudahBayar.FLD_TYPE_LAPORAN]));
        } catch (Exception e) {
        }
    }

    public static void resultToObjectJoin(ResultSet rs, ViewSudahBayar entshdBayar) {
        try {
            entshdBayar.setKODE_ID_ESPTPD(rs.getString(PstViewSudahBayar.fieldNames[PstViewSudahBayar.FLD_KODE_ID_ESPTPD]));
            entshdBayar.setNPWPD(rs.getString(PstViewSudahBayar.fieldNames[PstViewSudahBayar.FLD_NPWPD]));
            entshdBayar.setNama(rs.getString(PstViewSudahBayar.fieldNames[PstViewSudahBayar.FLD_NAMA_BADAN]));
            entshdBayar.setMASA_PAJAK(rs.getString(PstViewSudahBayar.fieldNames[PstViewSudahBayar.FLD_MASA_PAJAK]));
            entshdBayar.setTAHUN_PAJAK(rs.getString(PstViewSudahBayar.fieldNames[PstViewSudahBayar.FLD_TAHUN_PAJAK]));
            entshdBayar.setJUMLAH_PAJAK(rs.getDouble(PstViewSudahBayar.fieldNames[PstViewSudahBayar.FLD_JUMLAH_PAJAK]));
            entshdBayar.setSERVICE(rs.getDouble(PstViewSudahBayar.fieldNames[PstViewSudahBayar.FLD_SERVICE_TAX]));
            entshdBayar.setDENDA(rs.getDouble(PstViewSudahBayar.fieldNames[PstViewSudahBayar.FLD_DENDA]));
            entshdBayar.setHARUS_DIBAYAR(rs.getDouble(PstViewSudahBayar.fieldNames[PstViewSudahBayar.FLD_HARUS_DIBAYAR]));
            entshdBayar.setID_NAMA_BADAN(rs.getString(PstNamaBadan.fieldNames[PstNamaBadan.FLD_BADAN_ID]));
            entshdBayar.setTGL_TX(rs.getDate("TGL_TX"));
            entshdBayar.setKET(rs.getString(PstViewSudahBayar.fieldNames[PstViewSudahBayar.FLD_KETERANGAN]));
            entshdBayar.setKODE_PAJAK(rs.getString(PstViewSudahBayar.fieldNames[PstViewSudahBayar.FLD_KODE_PAJAK]));
            entshdBayar.setOMSET(rs.getDouble(PstViewSudahBayar.fieldNames[PstViewSudahBayar.FLD_JUMLAH_OMZET]));
        } catch (Exception e) {
        }
    }
    
    public static void resultObjJoin(ResultSet rs, Vector temp) {
        try {
            ESPTPD entEsptpd = (ESPTPD) temp.get(0);
            NamaBadan entNamaBadan = (NamaBadan) temp.get(1);//1
            Subjenisusaha entSubjenisusaha = (Subjenisusaha) temp.get(2);//2
            PaymentPhrforOpenPhr entPaymentPhrforOpenPhr = (PaymentPhrforOpenPhr) temp.get(3); //3
            
            entEsptpd.seteOid(rs.getLong(PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_ID_ESPTPD]));
            entPaymentPhrforOpenPhr.setTglTransaksi(rs.getDate(PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_TGLTRANSAKSI]));
            entNamaBadan.setNbNamaBadan(rs.getString(PstNamaBadan.fieldNames[PstNamaBadan.FLD_NAMA_BADAN]));
            entSubjenisusaha.setNama(rs.getString(PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_NAMA]));
            entEsptpd.setENPWPD(rs.getString(PstESPTPD.fieldNames[PstESPTPD.FLD_NPWPD]));
            entEsptpd.setEMasaPajak(rs.getString(PstESPTPD.fieldNames[PstESPTPD.FLD_MASA_PAJAK]));
            entEsptpd.setETahunPajak(rs.getString(PstESPTPD.fieldNames[PstESPTPD.FLD_TAHUN_PAJAK]));
            entPaymentPhrforOpenPhr.setPokok(rs.getDouble(PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_POKOK]));
            entPaymentPhrforOpenPhr.setDenda(rs.getDouble(PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_DENDA]));
            entPaymentPhrforOpenPhr.setTagihan(rs.getDouble(PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_TAGIHAN]));
            entPaymentPhrforOpenPhr.setNoId(rs.getString(PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_NOID]));
            entPaymentPhrforOpenPhr.setType_bayar(rs.getString(PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_TYPE_BAYAR]));
            entEsptpd.setEServiceTax(rs.getDouble(PstESPTPD.fieldNames[PstESPTPD.FLD_SERVICE_TAX]));
            entEsptpd.setEKeterangan(rs.getString(PstESPTPD.fieldNames[PstESPTPD.FLD_KETERANGAN]));
            entEsptpd.setENoSSPD(rs.getString(PstESPTPD.fieldNames[PstESPTPD.FLD_NO_SSPD]));
            entEsptpd.setTypePajak(rs.getInt(PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_PAJAK]));
            entEsptpd.setENoSSPD(rs.getString(PstESPTPD.fieldNames[PstESPTPD.FLD_NO_SSPD]));
//            entshdBayar.setKODE_ID_ESPTPD(rs.getString(PstViewSudahBayar.fieldNames[PstViewSudahBayar.FLD_KODE_ID_ESPTPD]));
              
//            entshdBayar.setNama(rs.getString(PstViewSudahBayar.fieldNames[PstViewSudahBayar.FLD_NAMA_BADAN]));
//            entshdBayar.setMASA_PAJAK(rs.getString(PstViewSudahBayar.fieldNames[PstViewSudahBayar.FLD_MASA_PAJAK]));
//            entshdBayar.setTAHUN_PAJAK(rs.getString(PstViewSudahBayar.fieldNames[PstViewSudahBayar.FLD_TAHUN_PAJAK]));
//            entshdBayar.setJUMLAH_PAJAK(rs.getDouble(PstViewSudahBayar.fieldNames[PstViewSudahBayar.FLD_JUMLAH_PAJAK]));
//            entshdBayar.setSERVICE(rs.getDouble(PstViewSudahBayar.fieldNames[PstViewSudahBayar.FLD_SERVICE_TAX]));
//            entshdBayar.setDENDA(rs.getDouble(PstViewSudahBayar.fieldNames[PstViewSudahBayar.FLD_DENDA]));
//            entshdBayar.setHARUS_DIBAYAR(rs.getDouble(PstViewSudahBayar.fieldNames[PstViewSudahBayar.FLD_HARUS_DIBAYAR]));
//            entshdBayar.setID_NAMA_BADAN(rs.getString(PstNamaBadan.fieldNames[PstNamaBadan.FLD_BADAN_ID]));
//            entshdBayar.setTGL_TX(rs.getDate("TGL_TX"));
//            entshdBayar.setKET(rs.getString(PstViewSudahBayar.fieldNames[PstViewSudahBayar.FLD_KETERANGAN]));
//            entshdBayar.setKODE_PAJAK(rs.getString(PstViewSudahBayar.fieldNames[PstViewSudahBayar.FLD_KODE_PAJAK]));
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

    public static Vector getsudahbayar(int limitStart, int recordToGet, String whereClause, String order) {
    Vector lists = new Vector();
    DBResultSet dbrs = null;
        try {
            String sql = "SELECT  " +
"                        `view_e_sptpd`.`KODE_ID_ESPTPD`,view_e_sptpd.`NPWPD`,`view_nama_badan`.`NAMA_BADAN`,`MASA_PAJAK`,`TAHUN_PAJAK`,`JUMLAH_PAJAK`,`SERVICE_TAX`,`view_e_sptpd`.`DENDA`,`HARUS_DIBAYAR`,`view_e_sptpd`.`TYPE_LAPORAN`  " +
"                        FROM `view_e_sptpd` " +
"                        INNER JOIN `view_nama_badan` " +
"                        ON .view_e_sptpd.`NPWPD`=`view_nama_badan`.`NPWPD` " +
"                        INNER JOIN `integrasi_pembayaran_phr_bank` " +
"                        ON `NO_ID` = `view_e_sptpd`.`KODE_ID_ESPTPD` " +
"                         AND `KODE_PAJAK`= `view_nama_badan`.`JENIS_USAHA`  " +
"                        WHERE NOT EXISTS(SELECT*FROM `view_simpatda_belum_bayar` WHERE kode_id = `KODE_ID_ESPTPD`) " +
"                     AND `view_e_sptpd`.`STATUS_DOC` <> 2 ";
            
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
                ViewSudahBayar entshdBayar = new ViewSudahBayar();
                resultToObjectJoin(rs, entshdBayar);
                lists.add(entshdBayar);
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
    
    public static Vector listJoinNb(int limitStart, int recordToGet, String whereClause, String order,String kategori,String searchwhere) {
        Vector lists = new Vector();
        DBResultSet dbrs = null;
        String FindKategori = (kategori.equals("404") || kategori.equals(null) ? "" : " AND view_e_sptpd.`TYPE_LAPORAN` = "+kategori);
        try {
//            String sql = "";
//            if(tglawal.equals("0") && tglakhir.equals("0")){
//                sql = "SELECT " +
//                        "`view_e_sptpd`.`KODE_ID_ESPTPD`,view_e_sptpd.`NPWPD`,`view_nama_badan`.`NAMA_BADAN`,`MASA_PAJAK`,`TAHUN_PAJAK`,`JUMLAH_PAJAK`,`SERVICE_TAX`,`DENDA`,`HARUS_DIBAYAR`,`TYPE_LAPORAN` " +
//                        "FROM `view_e_sptpd` "
//                        + "INNER JOIN `view_nama_badan` "+
//                        "ON .view_e_sptpd.`NPWPD`=`view_nama_badan`.`NPWPD` "
//                        + "AND `KODE_PAJAK`=`JENIS_USAHA` " +
//                        "WHERE NOT EXISTS(SELECT*FROM `view_simpatda_belum_bayar` WHERE kode_id = `KODE_ID_ESPTPD`) "
//                        + "AND `TYPE_LAPORAN` = "+kategori+" ";
//            }else{

            String sql =    "SELECT"+
                            "  `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_ID_ESPTPD]+"`,\n" +
                            "  `"+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"`.`"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_TGLTRANSAKSI]+"`,\n" +
                            "  `"+PstNamaBadan.TBL_NAMABADAN+"`.`"+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NAMA_BADAN]+"`,\n" +
                            "  `"+PstSubjenisusaha.TBL_SUBJENISUSAHA+"`.`"+PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_NAMA]+"`,\n" +
                            "  `"+PstNamaBadan.TBL_NAMABADAN+"`.`"+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NPWPD]+"`,\n" +
                            "  `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_MASA_PAJAK]+"`,\n" +
                            "  `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_TAHUN_PAJAK]+"`,\n" +
                            "  `"+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"`.`"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_POKOK]+"`,\n" +
                            "  `"+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"`.`"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_DENDA]+"`,\n" +
                            "  `"+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"`.`"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_TAGIHAN]+"`,\n" +
                            "  `"+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"`.`"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_NOID]+"`,\n" +
                            "  `"+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"`.`"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_TYPE_BAYAR]+"`,\n" +
                            "  `"+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"`.`"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_IDBANK]+"`,\n" +
                            "  `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_KETERANGAN]+"`,\n" +
                            "  `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_SERVICE_TAX]+"`,"+
                            "  `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_ID_ESPTPD]+"`,"+
                            "  `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_PAJAK]+"`,"+
                            "  `"+PstNamaBadan.TBL_NAMABADAN+"`.`"+PstNamaBadan.fieldNames[PstNamaBadan.FLD_ABT_JENIS_ID]+"`,"+
                            "  `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_NO_SSPD]+"`"+
                            "FROM\n" +
                            "  `"+PstESPTPD.TBL_ESPTPD+"`\n" +
                            "  INNER JOIN "+
                            " `"+PstNamaBadan.TBL_NAMABADAN+"`\n" +
                            "    ON "+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_ID_NAMA_BADAN]+" = "+PstNamaBadan.TBL_NAMABADAN+"."+PstNamaBadan.fieldNames[PstNamaBadan.FLD_BADAN_ID]+"\n" +
                            "    AND "+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_PAJAK]+" = "+PstNamaBadan.TBL_NAMABADAN+"."+PstNamaBadan.fieldNames[PstNamaBadan.FLD_JENIS_USAHA]+"\n" +
                            "  INNER JOIN "+
                            "   `"+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"`\n" +
                            "    ON `"+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"`.`"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_NOID]+"` = `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_ID_ESPTPD]+"`\n" +
                            "  INNER JOIN\n" +
                            "  `"+PstSubjenisusaha.TBL_SUBJENISUSAHA+"`\n" +
                            "  ON\n" +
                            "  `"+PstSubjenisusaha.TBL_SUBJENISUSAHA+"`.`"+PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_NOMOR]+"` = `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_PAJAK]+"`"+
                            " WHERE NOT EXISTS\n" +
                            "  (SELECT\n" +
                            "    *\n" +
                            "  FROM\n" +
                            "    `"+PstViewBelumBayar.TBL_VIEW_SIMPAN_E_SPTPD+"`\n" +
                            "  WHERE `"+PstViewBelumBayar.TBL_VIEW_SIMPAN_E_SPTPD+"`.`kode_id` = `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_ID_ESPTPD]+"`) " +FindKategori+
                            "  AND `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_STATUS_DOC]+"` <> 2"
                    + searchwhere;
            //}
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
                Vector temp = new Vector();
                
                ESPTPD entEsptpd = new ESPTPD();//0
                temp.add(entEsptpd);
                
                NamaBadan entNamaBadan = new NamaBadan();//1
                temp.add(entNamaBadan);
                
                Subjenisusaha entSubjenisusaha = new Subjenisusaha();//2
                temp.add(entSubjenisusaha);
                
                PaymentPhrforOpenPhr entPaymentPhrforOpenPhr = new PaymentPhrforOpenPhr();//3
                temp.add(entPaymentPhrforOpenPhr);
                
                resultObjJoin(rs, temp);
                
                lists.add(temp);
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
    
    //list all ketetapan
    public static Vector listAllSudahBayar(int limitStart, int recordToGet, String whereClause, String order,String wrJthTempo) {
        Vector lists = new Vector();
        DBResultSet dbrs = null;
        try {
            String sql =    "SELECT "
                            + "`"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_NPWPD]+"`,\n" +
                            "  `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_ID_ESPTPD]+"`,\n" +
                            "  `"+PstNamaBadan.TBL_NAMABADAN+"`.`"+PstNamaBadan.fieldNames[PstNamaBadan.FLD_BADAN_ID]+"`,\n" +
                            "  `"+PstNamaBadan.TBL_NAMABADAN+"`.`"+PstNamaBadan.fieldNames[PstNamaBadan.FLD_KODE_JENIS_USAHA]+"`,\n" +
                            "  `"+PstNamaBadan.TBL_NAMABADAN+"`.`"+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NAMA_BADAN]+"`,\n" +
                            "  `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_MASA_PAJAK]+"`,\n" +
                            "  `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_TAHUN_PAJAK]+"`,\n" +
                            "  `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_JUMLAH_PAJAK]+"`,\n" +
                            "  `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_SERVICE_TAX]+"`,\n" +
                            "  `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_DENDA]+"`,\n" +
                    
                            "  `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_HARUS_DIBAYAR]+"`,\n" +
                            "  `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_NO_SSPD]+"`,\n" +
                            "  `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_NO_SPTPD]+"`,\n" +
                            "  `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_PAJAK]+"`,\n" +
                            "  `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_LAPORAN]+"`,\n" +
                            "  `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_TANGGAL_TERIMA]+"`,\n" +
                            "  0,"+//IFNULL(`"+PstReklamepermohonan.TBL_REKLAMEPERMOHONAN+"`.`"+PstReklamepermohonan.fieldNames[PstReklamepermohonan.FLD_JENIS_PERMOHONAN]+"`,'') AS "+PstReklamepermohonan.fieldNames[PstReklamepermohonan.FLD_JENIS_PERMOHONAN]+",\n" +
                            "  0,"+//IFNULL(`"+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_STATUS]+"`,'') AS "+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_STATUS]+",\n"+
                            "  `"+PstSubjenisusaha.TBL_SUBJENISUSAHA+"`.`"+PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_NAMA]+"`,\n" +
                            "  `"+PstJenisPajak.TBL_JENIS_PAJAK+"`.`"+PstJenisPajak.fieldNames[PstJenisPajak.FLD_NAMA]+"` AS NAMAPAJAK ,\n"+
                    
                            "  `"+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"`.`"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_TGLTRANSAKSI]+"` AS TANGGAlBAYAR,\n" +
                            "  `"+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"`.`"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_TAGIHAN]+"` AS JUMLAHBAYAR,\n" +
                            "  `"+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"`.`"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_DENDA]+"` AS DENDABAYAR,\n" +
                            "  `"+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"`.`"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_POKOK]+"` AS POKOKBAYAR,\n" +
                            "  `"+PstTypebayar.TBL_TYPEBAYAR+"`.`"+PstTypebayar.fieldNames[PstTypebayar.FLD_NAMA]+"` AS TYPEBAYAR,\n"+
                            "   "+PstViewJenisKetetapan.TBL_JENIS_KETETAPAN+"."+PstViewJenisKetetapan.fieldNames[PstViewJenisKetetapan.FLD_JENIS_KETETAPAN]+",\n"+
                            "  IFNULL(`"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_KETERANGAN]+"`,'-')\n" +
                    
                            " FROM "+PstESPTPD.TBL_ESPTPD+" \n"+
                            "INNER JOIN "+PstNamaBadan.TBL_NAMABADAN+" \n"+
                            "   ON "+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_ID_NAMA_BADAN]+" = "+
                            "   "+PstNamaBadan.TBL_NAMABADAN+"."+PstNamaBadan.fieldNames[PstNamaBadan.FLD_BADAN_ID]+" \n"+
                            "INNER JOIN `"+PstSubjenisusaha.TBL_SUBJENISUSAHA+"`\n" +
                            "	ON `"+PstNamaBadan.TBL_NAMABADAN+"`.`"+PstNamaBadan.fieldNames[PstNamaBadan.FLD_KODE_JENIS_USAHA]+"` = "+
                            "   `"+PstSubjenisusaha.TBL_SUBJENISUSAHA+"`.`"+PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_NOMOR]+"`\n" +
                            "INNER JOIN `"+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"`\n" +
                            "	ON `"+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"`.`"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_NOID]+"` = "+
                            "   `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_ID_ESPTPD]+"`\n"+
                            "INNER JOIN `"+PstTypebayar.TBL_TYPEBAYAR+"`\n" +
                            "	ON `"+PstTypebayar.TBL_TYPEBAYAR+"`.`"+PstTypebayar.fieldNames[PstTypebayar.FLD_TYPE_ID]+"` = "+
                            "   `"+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"`.`"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_TYPE_BAYAR]+"`"+
                            "INNER JOIN `"+PstJenisPajak.TBL_JENIS_PAJAK+"`\n" +
                            "	ON `"+PstJenisPajak.TBL_JENIS_PAJAK+"`.`"+PstJenisPajak.fieldNames[PstJenisPajak.FLD_OID_JENIS]+"` = "+
                            "   `"+PstNamaBadan.TBL_NAMABADAN+"`.`"+PstNamaBadan.fieldNames[PstNamaBadan.FLD_KODE_JENIS_WP]+"`\n"+
                            "INNER JOIN `"+PstViewJenisKetetapan.TBL_JENIS_KETETAPAN+"`\n" +
                            "	ON `"+PstViewJenisKetetapan.TBL_JENIS_KETETAPAN+"`.`"+PstViewJenisKetetapan.fieldNames[PstViewJenisKetetapan.FLD_JENIS_KETETAPAN_ID]+"` = "+
                            "   `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_LAPORAN]+"`";
//                sql +=      "LEFT JOIN `"+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"` " +
//                            "   ON `"+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_KODE_SKPD]+"` = "+
//                            "   `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_ID_ESPTPD]+"` \n";
//                sql +=      "LEFT JOIN `"+PstReklamepermohonan.TBL_REKLAMEPERMOHONAN+"`\n" +
//                            "   ON `"+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_JENIS_PERMOHONAN]+"` = "+
//                            "   `"+PstReklamepermohonan.TBL_REKLAMEPERMOHONAN+"`.`"+PstReklamepermohonan.fieldNames[PstReklamepermohonan.FLD_ID_PERMOHONAN]+"`\n";
            if (whereClause != null && whereClause.length() > 0) {
                //tidak menampilkan laporan angsuran child
                whereClause +=" AND `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_STATUS_DOC]+"` != 2";
                sql = sql + " WHERE " + whereClause;
                //sql = sql + " AND "+PstNamaBadan.TBL_NAMABADAN+"."+PstNamaBadan.fieldNames[PstNamaBadan.FLD_KODE_JENIS_WP]+"!="+AppSetting.TYPE_REPORT_REKLAME+"";
                
                if(!wrJthTempo.equals("")){
                    String[] jthTempo = wrJthTempo.split(",");
                    if(jthTempo[0].equals("4")){
                        sql = sql + " AND (MONTH("+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_JATUH_TEMPO]+") = "+Integer.valueOf(jthTempo[1])+"";
                        sql = sql + " AND YEAR("+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_JATUH_TEMPO]+") = "+Integer.valueOf(jthTempo[2])+")";
                    }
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
                HashMap<String,String> data = new HashMap<>();
                data.put("KODEESPTPD", rs.getString(PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_ID_ESPTPD]));
                data.put("NPWPD", rs.getString(PstESPTPD.fieldNames[PstESPTPD.FLD_NPWPD]));
                data.put("BADANID", rs.getString(PstNamaBadan.fieldNames[PstNamaBadan.FLD_BADAN_ID]));
                data.put("KODEJENISUSAHA", rs.getString(PstNamaBadan.fieldNames[PstNamaBadan.FLD_KODE_JENIS_USAHA]));
                data.put("NAMABADAN", rs.getString(PstNamaBadan.fieldNames[PstNamaBadan.FLD_NAMA_BADAN]));
                data.put("MASAPAJAK", rs.getString(PstESPTPD.fieldNames[PstESPTPD.FLD_MASA_PAJAK]));
                data.put("TAHUNPAJAK", rs.getString(PstESPTPD.fieldNames[PstESPTPD.FLD_TAHUN_PAJAK]));
                data.put("JMLHPAJAK", rs.getString(PstESPTPD.fieldNames[PstESPTPD.FLD_JUMLAH_PAJAK]));
                data.put("JMLHSERVICES", rs.getString(PstESPTPD.fieldNames[PstESPTPD.FLD_SERVICE_TAX]));
                data.put("DENDA", rs.getString(PstESPTPD.fieldNames[PstESPTPD.FLD_DENDA]));
                
                data.put("HARUSBAYAR", rs.getString(PstESPTPD.fieldNames[PstESPTPD.FLD_HARUS_DIBAYAR]));
                data.put("NOSSPD", rs.getString(PstESPTPD.fieldNames[PstESPTPD.FLD_NO_SSPD]));
                data.put("NOSPTPD", rs.getString(PstESPTPD.fieldNames[PstESPTPD.FLD_NO_SPTPD]));
                data.put("TYPEPAJAK", rs.getString(PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_PAJAK]));
                data.put("TYPELAPORAN", rs.getString(PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_LAPORAN]));
                data.put("TGLTERIMA", rs.getString(PstESPTPD.fieldNames[PstESPTPD.FLD_TANGGAL_TERIMA]));
                //data.put("JNSPERMOHONANREK", rs.getString(PstReklamepermohonan.fieldNames[PstReklamepermohonan.FLD_JENIS_PERMOHONAN]));
                //data.put("STATUSREK", rs.getString(PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_STATUS]));
                //data.put("JBBNOSKPD", rs.getString(PstReklamepermohonan.fieldNames[PstReklamepermohonan.FLD_JENIS_PERMOHONAN]));
                //data.put("STATUSREK", rs.getString(PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_STATUS]));
                
                data.put("JENISUSAHA", rs.getString(PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_NAMA]));
                data.put("JENISPAJAK", rs.getString("NAMAPAJAK"));
                data.put("TANGGAlBAYAR", rs.getString("TANGGAlBAYAR"));
                data.put("JUMLAHBAYAR", rs.getString("JUMLAHBAYAR"));
                data.put("DENDABAYAR", rs.getString("DENDABAYAR"));
                data.put("POKOKBAYAR", rs.getString("POKOKBAYAR"));
                data.put("TYPEBAYAR", rs.getString("TYPEBAYAR"));
                data.put("TYPELAPORANNAMA", rs.getString(PstViewJenisKetetapan.fieldNames[PstViewJenisKetetapan.FLD_JENIS_KETETAPAN]));
                data.put("KETERANGAN", rs.getString(27));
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
    public static int countAllSudahBayar(int limitStart, int recordToGet, String whereClause, String order,String wrJthTempo) {
        int countData = 0;
        DBResultSet dbrs = null;
        String[] jthTempo = wrJthTempo.split(",");
        try {
            String sql =    "SELECT "
                            + "COUNT(*)" +
                            "FROM "+PstESPTPD.TBL_ESPTPD+" \n"+
                            "INNER JOIN "+PstNamaBadan.TBL_NAMABADAN+" \n"+
                            "   ON "+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_ID_NAMA_BADAN]+" = "+
                            "   "+PstNamaBadan.TBL_NAMABADAN+"."+PstNamaBadan.fieldNames[PstNamaBadan.FLD_BADAN_ID]+" \n"+
                            "INNER JOIN `"+PstSubjenisusaha.TBL_SUBJENISUSAHA+"`\n" +
                            "	ON `"+PstNamaBadan.TBL_NAMABADAN+"`.`"+PstNamaBadan.fieldNames[PstNamaBadan.FLD_KODE_JENIS_USAHA]+"` = "+
                            "   `"+PstSubjenisusaha.TBL_SUBJENISUSAHA+"`.`"+PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_NOMOR]+"`\n" +
                            "INNER JOIN `"+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"`\n" +
                            "	ON `"+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"`.`"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_NOID]+"` = "+
                            "   `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_ID_ESPTPD]+"`\n"+
                            "INNER JOIN `"+PstTypebayar.TBL_TYPEBAYAR+"`\n" +
                            "	ON `"+PstTypebayar.TBL_TYPEBAYAR+"`.`"+PstTypebayar.fieldNames[PstTypebayar.FLD_TYPE_ID]+"` = "+
                            "   `"+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"`.`"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_TYPE_BAYAR]+"`"+
                            "INNER JOIN `"+PstJenisPajak.TBL_JENIS_PAJAK+"`\n" +
                            "	ON `"+PstJenisPajak.TBL_JENIS_PAJAK+"`.`"+PstJenisPajak.fieldNames[PstJenisPajak.FLD_OID_JENIS]+"` = "+
                            "   `"+PstNamaBadan.TBL_NAMABADAN+"`.`"+PstNamaBadan.fieldNames[PstNamaBadan.FLD_KODE_JENIS_WP]+"`\n"+
                            "INNER JOIN `"+PstViewJenisKetetapan.TBL_JENIS_KETETAPAN+"`\n" +
                            "	ON `"+PstViewJenisKetetapan.TBL_JENIS_KETETAPAN+"`.`"+PstViewJenisKetetapan.fieldNames[PstViewJenisKetetapan.FLD_JENIS_KETETAPAN_ID]+"` = "+
                            "   `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_LAPORAN]+"`"+
                            "LEFT JOIN `"+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"` " +
                            "   ON `"+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_KODE_SKPD]+"` = "+
                            "   `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_ID_ESPTPD]+"` \n"+
                            "LEFT JOIN `"+PstReklamepermohonan.TBL_REKLAMEPERMOHONAN+"`\n" +
                            "   ON `"+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_JENIS_PERMOHONAN]+"` = "+
                            "   `"+PstReklamepermohonan.TBL_REKLAMEPERMOHONAN+"`.`"+PstReklamepermohonan.fieldNames[PstReklamepermohonan.FLD_ID_PERMOHONAN]+"`\n";
            if (whereClause != null && whereClause.length() > 0) {
                sql = sql + " WHERE " + whereClause;
                sql = sql + " AND "+PstNamaBadan.TBL_NAMABADAN+"."+PstNamaBadan.fieldNames[PstNamaBadan.FLD_KODE_JENIS_WP]+"!="+AppSetting.TYPE_REPORT_REKLAME+"";
                if(jthTempo[0].equals("4")){
                    sql = sql + " AND (MONTH("+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_JATUH_TEMPO]+") = "+Integer.valueOf(jthTempo[1])+"";
                    sql = sql + " AND YEAR("+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_JATUH_TEMPO]+") = "+Integer.valueOf(jthTempo[2])+")";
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
             String sqlRek =   "SELECT "
                            + "COUNT(*)" +
                            "FROM "+PstESPTPD.TBL_ESPTPD+" \n"+
                            "INNER JOIN "+PstNamaBadan.TBL_NAMABADAN+" \n"+
                            "   ON "+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_ID_NAMA_BADAN]+" = "+
                            "   "+PstNamaBadan.TBL_NAMABADAN+"."+PstNamaBadan.fieldNames[PstNamaBadan.FLD_BADAN_ID]+" \n"+
                            "INNER JOIN `"+PstSubjenisusaha.TBL_SUBJENISUSAHA+"`\n" +
                            "	ON `"+PstNamaBadan.TBL_NAMABADAN+"`.`"+PstNamaBadan.fieldNames[PstNamaBadan.FLD_KODE_JENIS_USAHA]+"` = "+
                            "   `"+PstSubjenisusaha.TBL_SUBJENISUSAHA+"`.`"+PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_NOMOR]+"`\n" +
                            "INNER JOIN `"+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"`\n" +
                            "	ON `"+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"`.`"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_NOID]+"` = "+
                            "   `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_ID_ESPTPD]+"`\n"+
                            "INNER JOIN `"+PstTypebayar.TBL_TYPEBAYAR+"`\n" +
                            "	ON `"+PstTypebayar.TBL_TYPEBAYAR+"`.`"+PstTypebayar.fieldNames[PstTypebayar.FLD_TYPE_ID]+"` = "+
                            "   `"+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"`.`"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_TYPE_BAYAR]+"`"+
                            "INNER JOIN `"+PstJenisPajak.TBL_JENIS_PAJAK+"`\n" +
                            "	ON `"+PstJenisPajak.TBL_JENIS_PAJAK+"`.`"+PstJenisPajak.fieldNames[PstJenisPajak.FLD_OID_JENIS]+"` = "+
                            "   `"+PstNamaBadan.TBL_NAMABADAN+"`.`"+PstNamaBadan.fieldNames[PstNamaBadan.FLD_KODE_JENIS_WP]+"`\n"+
                            "INNER JOIN `"+PstViewJenisKetetapan.TBL_JENIS_KETETAPAN+"`\n" +
                            "	ON `"+PstViewJenisKetetapan.TBL_JENIS_KETETAPAN+"`.`"+PstViewJenisKetetapan.fieldNames[PstViewJenisKetetapan.FLD_JENIS_KETETAPAN_ID]+"` = "+
                            "   `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_LAPORAN]+"`"+
                            "INNER JOIN `"+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"` " +
                            "   ON `"+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_KODE_SKPD]+"` = "+
                            "   `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_ID_ESPTPD]+"` \n"+
                            "INNER JOIN `"+PstReklamepermohonan.TBL_REKLAMEPERMOHONAN+"`\n" +
                            "   ON `"+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_JENIS_PERMOHONAN]+"` = "+
                            "   `"+PstReklamepermohonan.TBL_REKLAMEPERMOHONAN+"`.`"+PstReklamepermohonan.fieldNames[PstReklamepermohonan.FLD_ID_PERMOHONAN]+"`\n";
            if (whereClause != null && whereClause.length() > 0) {
                sqlRek = sqlRek + " WHERE " + whereClause;
                sqlRek = sqlRek + " AND "+PstNamaBadan.TBL_NAMABADAN+"."+PstNamaBadan.fieldNames[PstNamaBadan.FLD_KODE_JENIS_WP]+"="+AppSetting.TYPE_REPORT_REKLAME+"";
                if(jthTempo[0].equals("4")){
                    sqlRek = sqlRek + " AND (MONTH("+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_TANGGAL_SELESAI_IJIN]+") = "+Integer.valueOf(jthTempo[1])+"";
                    sqlRek = sqlRek + " AND YEAR("+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_TANGGAL_SELESAI_IJIN]+") = "+Integer.valueOf(jthTempo[2])+")";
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
    
    public static Vector listJoin(int limitStart, int recordToGet, String whereClause, String order,String kategori,String searchwhere) {
        Vector lists = new Vector();
        DBResultSet dbrs = null;
        String FindKategori = (kategori.equals("404") || kategori.equals(null) ? "" : " AND view_e_sptpd.`TYPE_LAPORAN` = "+kategori);
        try {
//            String sql = "";
//            if(tglawal.equals("0") && tglakhir.equals("0")){
//                sql = "SELECT " +
//                        "`view_e_sptpd`.`KODE_ID_ESPTPD`,view_e_sptpd.`NPWPD`,`view_nama_badan`.`NAMA_BADAN`,`MASA_PAJAK`,`TAHUN_PAJAK`,`JUMLAH_PAJAK`,`SERVICE_TAX`,`DENDA`,`HARUS_DIBAYAR`,`TYPE_LAPORAN` " +
//                        "FROM `view_e_sptpd` "
//                        + "INNER JOIN `view_nama_badan` "+
//                        "ON .view_e_sptpd.`NPWPD`=`view_nama_badan`.`NPWPD` "
//                        + "AND `KODE_PAJAK`=`JENIS_USAHA` " +
//                        "WHERE NOT EXISTS(SELECT*FROM `view_simpatda_belum_bayar` WHERE kode_id = `KODE_ID_ESPTPD`) "
//                        + "AND `TYPE_LAPORAN` = "+kategori+" ";
//            }else{

            String sql = "SELECT" +
                        "`integrasi_pembayaran_phr_bank`.`TGL_TX`," +
                        "  `view_e_sptpd`.`KODE_ID_ESPTPD`," +
                        "  view_e_sptpd.`NPWPD`," +
                        "  `view_nama_badan`.`NAMA_BADAN`," +
                        "  `MASA_PAJAK`," +
                        "  `TAHUN_PAJAK`," +
                        "  `JUMLAH_PAJAK`," +
                        "  `SERVICE_TAX`," +
                        "  `view_e_sptpd`.`DENDA`," +
                        "  `HARUS_DIBAYAR`," +
                        "  `TYPE_LAPORAN`,"
                        + "`view_e_sptpd`.`KETERANGAN`," +
                        "`view_nama_badan`.`BADAN_ID`,"+
                        "`view_e_sptpd`.`KODE_PAJAK`"+
                        "FROM\n" +
                        "  `view_e_sptpd` " +
                        "  INNER JOIN `view_nama_badan` " +
                        "    ON .view_e_sptpd.`NPWPD` = `view_nama_badan`.`NPWPD` " +
                        "    AND `KODE_PAJAK` = `JENIS_USAHA` " +
                        "  INNER JOIN `integrasi_pembayaran_phr_bank` " +
                        "  ON `integrasi_pembayaran_phr_bank`.`NO_ID` = `view_e_sptpd`.`KODE_ID_ESPTPD` " +
                        "WHERE NOT EXISTS " +
                        "  (SELECT " +
                        "    * " +
                        "  FROM " +
                        "    `view_simpatda_belum_bayar` " +
                        "  WHERE kode_id = `KODE_ID_ESPTPD`) " +FindKategori+
                        "  AND `view_e_sptpd`.`STATUS_DOC` <> 2"
                    + searchwhere;
            //}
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
                ViewSudahBayar entshdBayar = new ViewSudahBayar();
                resultToObjectJoin(rs, entshdBayar);
                lists.add(entshdBayar);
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
    
    //add 2017132
    public static Vector listNamaBadanEsptpd(int limitStart, int recordToGet, String whereClause, String order) {
        Vector lists = new Vector();
        DBResultSet dbrs = null;
        try {
            String sql = "SELECT \n" +
                        "`"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_NPWPD]+"`,\n" +
                        "`"+PstNamaBadan.TBL_NAMABADAN+"`.`"+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NAMA_BADAN]+"`,\n" +
                        "`"+PstNamaBadan.TBL_NAMABADAN+"`.`"+PstNamaBadan.fieldNames[PstNamaBadan.FLD_BADAN_ID]+"`,\n" +
                        "`"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_MASA_PAJAK]+"`,\n" +
                        "`"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_TAHUN_PAJAK]+"`,\n" +
                        "`"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_JUMLAH_OMZET]+"`,\n" +
                        "`"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_TARIF]+"`,\n" +
                        "`"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_JUMLAH_PAJAK]+"`,\n" +
                        "`"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_SERVICE_TAX]+"`,\n" +
                        "`"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_DENDA]+"`,\n" +
                        "`"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_HARUS_DIBAYAR]+"`\n" +
                        "FROM\n" +
                        "`"+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"`\n" +
                        "INNER JOIN \n" +
                        "`"+PstESPTPD.TBL_ESPTPD+"`\n" +
                        "ON \n" +
                        "`"+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"`.`"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_NOID]+"` = `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_ID_ESPTPD]+"`\n" +
                        "INNER JOIN\n" +
                        "`"+PstNamaBadan.TBL_NAMABADAN+"`\n" +
                        "ON\n" +
                        "`"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_ID_NAMA_BADAN]+"` = `"+PstNamaBadan.TBL_NAMABADAN+"`.`"+PstNamaBadan.fieldNames[PstNamaBadan.FLD_BADAN_ID]+"`";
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
                HashMap<String,String> data = new HashMap<String,String>();
                data.put(PstESPTPD.fieldNames[PstESPTPD.FLD_NPWPD], rs.getString(PstESPTPD.fieldNames[PstESPTPD.FLD_NPWPD]));
                data.put(PstNamaBadan.fieldNames[PstNamaBadan.FLD_NAMA_BADAN], rs.getString(PstNamaBadan.fieldNames[PstNamaBadan.FLD_NAMA_BADAN]));
                data.put(PstNamaBadan.fieldNames[PstNamaBadan.FLD_BADAN_ID], rs.getString(PstNamaBadan.fieldNames[PstNamaBadan.FLD_BADAN_ID]));
                data.put(PstESPTPD.fieldNames[PstESPTPD.FLD_MASA_PAJAK], rs.getString(PstESPTPD.fieldNames[PstESPTPD.FLD_MASA_PAJAK]));
                data.put(PstESPTPD.fieldNames[PstESPTPD.FLD_TAHUN_PAJAK], rs.getString(PstESPTPD.fieldNames[PstESPTPD.FLD_TAHUN_PAJAK]));
                data.put(PstESPTPD.fieldNames[PstESPTPD.FLD_JUMLAH_OMZET], rs.getString(PstESPTPD.fieldNames[PstESPTPD.FLD_JUMLAH_OMZET]));
                data.put(PstESPTPD.fieldNames[PstESPTPD.FLD_TARIF], rs.getString(PstESPTPD.fieldNames[PstESPTPD.FLD_TARIF]));
                data.put(PstESPTPD.fieldNames[PstESPTPD.FLD_JUMLAH_PAJAK], rs.getString(PstESPTPD.fieldNames[PstESPTPD.FLD_JUMLAH_PAJAK]));
                data.put(PstESPTPD.fieldNames[PstESPTPD.FLD_SERVICE_TAX], rs.getString(PstESPTPD.fieldNames[PstESPTPD.FLD_SERVICE_TAX]));
                data.put(PstESPTPD.fieldNames[PstESPTPD.FLD_DENDA], rs.getString(PstESPTPD.fieldNames[PstESPTPD.FLD_DENDA]));
                data.put(PstESPTPD.fieldNames[PstESPTPD.FLD_HARUS_DIBAYAR], rs.getString(PstESPTPD.fieldNames[PstESPTPD.FLD_HARUS_DIBAYAR]));
                lists.add(data);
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
                    + PstViewSudahBayar.fieldNames[PstViewSudahBayar.FLD_NPWPD] + " = " + entESPTPDId;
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
            String sql = "SELECT COUNT(" + PstViewSudahBayar.fieldNames[PstViewSudahBayar.FLD_NPWPD] + ") FROM " + TBL_VIEW_E_SPTPD;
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
}
