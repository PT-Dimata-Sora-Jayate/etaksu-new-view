/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.dimata.wpupload.entity.esptpd;

import com.dimata.abt_pdam.entity.jenisPajak.PstJenisPajak;
import com.dimata.dtaxintegration.entity.loghistory.PstLogHistoryTransaksi;
import com.dimata.dtaxintegration.entity.payment.PstPaymentPhrforPhrH;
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
import com.dimata.wponline.entity.abt.PstABTJenis;
import com.dimata.wpupload.entity.reklame.PstReklamedenda;
import com.dimata.wpupload.entity.reklame.PstReklamepermohonan;
import com.dimata.wpupload.entity.wpnamabadan.NamaBadan;
import com.dimata.wpupload.entity.wpnamabadan.PstJenisUsaha;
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
public class PstViewBelumBayar extends DBHandler implements I_DBInterface, I_DBType, I_PersintentExc, I_Language {

    public static final String TBL_VIEW_SIMPAN_E_SPTPD = "view_simpatda_belum_bayar";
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
    //
    public static final int FLD_nama = 28;
    public static final int FLD_KODE_ID_ESPTPD =29;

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
        //
        "nama",
        "KODE_ID_ESPTPD"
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
        TYPE_INT
    };

    public PstViewBelumBayar() {
    }

    public PstViewBelumBayar(int i) throws DBException {
        super(new PstViewBelumBayar());
    }

    public PstViewBelumBayar(String sOid) throws DBException {
        super(new PstViewBelumBayar(0));
        if (!locate(sOid)) {
            throw new DBException(this, DBException.RECORD_NOT_FOUND);
        } else {
            return;
        }
    }

    public PstViewBelumBayar(long lOid) throws DBException {
        super(new PstViewBelumBayar(0));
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
        return new PstViewBelumBayar().getClass().getName();
    }

    public static updateDenda fetchExc(long oid) throws DBException {
        try {
            updateDenda entupdateDenda = new updateDenda();
            PstViewBelumBayar pstUpdDenda = new PstViewBelumBayar(oid);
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
            throw new DBException(new PstViewBelumBayar(0), DBException.UNKNOWN);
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
                PstViewBelumBayar pstUpdDenda = new PstViewBelumBayar(entupdateDenda.getOID());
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
            throw new DBException(new PstViewBelumBayar(0), DBException.UNKNOWN);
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
            throw new DBException(new PstViewBelumBayar(0), DBException.UNKNOWN);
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
            throw new DBException(new PstViewBelumBayar(0), DBException.UNKNOWN);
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
            PstViewBelumBayar pstupdateDenda = new PstViewBelumBayar(oid);
            pstupdateDenda.delete();
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstViewBelumBayar(0), DBException.UNKNOWN);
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
            PstViewBelumBayar pstupdDenda = new PstViewBelumBayar(0);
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
            throw new DBException(new PstViewBelumBayar(0), DBException.UNKNOWN);
        }
        return entESPTPD.getOID();
    }

    public long insertExc(Entity entity) throws Exception {
        return insertExc((ESPTPD) entity);
    }

    public static void resultToObject(ResultSet rs, updateDenda entupdateDenda) {
        try {
            entupdateDenda.setENPWPD(rs.getString(PstViewBelumBayar.fieldNames[PstViewBelumBayar.FLD_NPWPD]));
            entupdateDenda.setETglInput(rs.getDate(PstViewBelumBayar.fieldNames[PstViewBelumBayar.FLD_TGL_INPUT]));
            entupdateDenda.setEMasaPajak(rs.getString(PstViewBelumBayar.fieldNames[PstViewBelumBayar.FLD_MASA_PAJAK]));
            entupdateDenda.setETahunPajak(rs.getString(PstViewBelumBayar.fieldNames[PstViewBelumBayar.FLD_TAHUN_PAJAK]));
            entupdateDenda.setETglRekam(rs.getDate(PstViewBelumBayar.fieldNames[PstViewBelumBayar.FLD_TGL_REKAM]));
            entupdateDenda.setENIPRekam(rs.getString(PstViewBelumBayar.fieldNames[PstViewBelumBayar.FLD_NIP_REKAM]));
            entupdateDenda.setEIdRekam(rs.getString(PstViewBelumBayar.fieldNames[PstViewBelumBayar.FLD_ID_REKAM]));
            entupdateDenda.setETglUbah(rs.getDate(PstViewBelumBayar.fieldNames[PstViewBelumBayar.FLD_TGL_UBAH]));
            entupdateDenda.setENIPUbah(rs.getString(PstViewBelumBayar.fieldNames[PstViewBelumBayar.FLD_NIP_UBAH]));
            entupdateDenda.setEIDUbah(rs.getString(PstViewBelumBayar.fieldNames[PstViewBelumBayar.FLD_ID_UBAH]));
            entupdateDenda.setEJumlahOmzet(rs.getString(PstViewBelumBayar.fieldNames[PstViewBelumBayar.FLD_JUMLAH_OMZET]));
            entupdateDenda.setETarif(rs.getDouble(PstViewBelumBayar.fieldNames[PstViewBelumBayar.FLD_TARIF]));
            entupdateDenda.setEJumlahPajak(rs.getDouble(PstViewBelumBayar.fieldNames[PstViewBelumBayar.FLD_JUMLAH_PAJAK]));
            entupdateDenda.setEServiceTax(rs.getDouble(PstViewBelumBayar.fieldNames[PstViewBelumBayar.FLD_SERVICE_TAX]));
            entupdateDenda.setEDenda(rs.getDouble(PstViewBelumBayar.fieldNames[PstViewBelumBayar.FLD_DENDA]));
            entupdateDenda.setEPengurangan(rs.getDouble(PstViewBelumBayar.fieldNames[PstViewBelumBayar.FLD_PENGURANGAN]));
            entupdateDenda.setEHarusBayar(rs.getDouble(PstViewBelumBayar.fieldNames[PstViewBelumBayar.FLD_HARUS_DIBAYAR]));
            entupdateDenda.setEKeterangan(rs.getString(PstViewBelumBayar.fieldNames[PstViewBelumBayar.FLD_KETERANGAN]));
            entupdateDenda.setEKodePajak(rs.getString(PstViewBelumBayar.fieldNames[PstViewBelumBayar.FLD_KODE_PAJAK]));
            entupdateDenda.setENoRekening(rs.getString(PstViewBelumBayar.fieldNames[PstViewBelumBayar.FLD_NO_REKENING]));
            entupdateDenda.setENoSubrekening(rs.getString(PstViewBelumBayar.fieldNames[PstViewBelumBayar.FLD_NO_SUBREKENING]));
            entupdateDenda.setEKodeLokasi(rs.getString(PstViewBelumBayar.fieldNames[PstViewBelumBayar.FLD_KODE_LOKASI]));
            entupdateDenda.setENoSPTPD(rs.getString(PstViewBelumBayar.fieldNames[PstViewBelumBayar.FLD_NO_SPTPD]));
            entupdateDenda.setENoSSPD(rs.getString(PstViewBelumBayar.fieldNames[PstViewBelumBayar.FLD_NO_SSPD]));
            entupdateDenda.setStatusDoc(rs.getInt(PstViewBelumBayar.fieldNames[PstViewBelumBayar.FLD_STATUS_DOC]));
            entupdateDenda.setStatusLapor(rs.getInt(PstViewBelumBayar.fieldNames[PstViewBelumBayar.FLD_STATUS_LAPOR]));
            entupdateDenda.setIdNamaBadan(rs.getLong(PstViewBelumBayar.fieldNames[PstViewBelumBayar.FLD_ID_NAMA_BADAN]));
            entupdateDenda.setTypeLaporan(rs.getInt(PstViewBelumBayar.fieldNames[PstViewBelumBayar.FLD_TYPE_LAPORAN]));
        } catch (Exception e) {
        }
    }

    public static void resultToObjectJoin(ResultSet rs, ViewBelumBayar entblmbayar) {
        try {
entblmbayar.setNPWPD(rs.getString(PstViewBelumBayar.fieldNames[PstViewBelumBayar.FLD_NPWPD]));
            entblmbayar.setNama(rs.getString(PstViewBelumBayar.fieldNames[PstViewBelumBayar.FLD_nama]));
            entblmbayar.setMASA_PAJAK(rs.getString(PstViewBelumBayar.fieldNames[PstViewBelumBayar.FLD_MASA_PAJAK]));
            entblmbayar.setTAHUN_PAJAK(rs.getString(PstViewBelumBayar.fieldNames[PstViewBelumBayar.FLD_TAHUN_PAJAK]));
            entblmbayar.setJUMLAH_PAJAK(rs.getDouble(PstViewBelumBayar.fieldNames[PstViewBelumBayar.FLD_JUMLAH_PAJAK]));
            entblmbayar.setSERVICE(rs.getDouble(PstViewBelumBayar.fieldNames[PstViewBelumBayar.FLD_SERVICE_TAX]));
            entblmbayar.setOMSET(rs.getDouble(PstViewBelumBayar.fieldNames[PstViewBelumBayar.FLD_JUMLAH_OMZET]));
            entblmbayar.setDENDA(rs.getDouble(PstViewBelumBayar.fieldNames[PstViewBelumBayar.FLD_DENDA]));
            entblmbayar.setHARUS_DIBAYAR(rs.getDouble(PstViewBelumBayar.fieldNames[PstViewBelumBayar.FLD_HARUS_DIBAYAR]));
            entblmbayar.setID_BADAN(rs.getString(PstViewBelumBayar.fieldNames[PstViewBelumBayar.FLD_ID_NAMA_BADAN]));
            entblmbayar.setKODE_ID_ESPTPD(rs.getString(PstViewBelumBayar.fieldNames[PstViewBelumBayar.FLD_KODE_ID_ESPTPD]));
            entblmbayar.setKODE_PAJAK(rs.getString(PstViewBelumBayar.fieldNames[PstViewBelumBayar.FLD_KODE_PAJAK]));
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
    
    public static Vector listJoin(int limitStart, int recordToGet, String whereClause, String order) {
        Vector lists = new Vector();
        DBResultSet dbrs = null;
        try {
              String sql = "SELECT \n" +
"                        view_e_sptpd.`NPWPD`,view_simpatda_belum_bayar.`nama`,`view_e_sptpd`.`JUMLAH_OMZET`,`MASA_PAJAK`,`TAHUN_PAJAK`,`JUMLAH_PAJAK`,`SERVICE_TAX`,`DENDA`,`HARUS_DIBAYAR`,`KODE_ID_ESPTPD`,`view_e_sptpd`.`ID_NAMA_BADAN` " +
"                        FROM `view_e_sptpd` " +
"                        INNER JOIN `view_simpatda_belum_bayar` "+
"                        ON `KODE_ID_ESPTPD` = kode_id ";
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
                ViewBelumBayar entblmbayar = new ViewBelumBayar();
                resultToObjectJoin(rs, entblmbayar);
                lists.add(entblmbayar);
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
        try {
            String sql =    "SELECT*FROM\n" +
                            "  `"+PstESPTPD.TBL_ESPTPD+"`\n" +
                            "  INNER JOIN \n" +
                            "  `"+PstViewBelumBayar.TBL_VIEW_SIMPAN_E_SPTPD+"`\n" +
                            "  ON \n" +
                            "  "+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_ID_ESPTPD]+" = "+PstViewBelumBayar.TBL_VIEW_SIMPAN_E_SPTPD+".kode_id " +
                            "  INNER JOIN \n" +
                            "  `"+PstNamaBadan.TBL_NAMABADAN+"`\n" +
                            "  ON\n" +
                            "  "+PstNamaBadan.TBL_NAMABADAN+"."+PstNamaBadan.fieldNames[PstNamaBadan.FLD_BADAN_ID]+" = "+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_ID_NAMA_BADAN]+"\n" +
                            "  INNER JOIN\n" +
                            "  "+PstSubjenisusaha.TBL_SUBJENISUSAHA+"\n" +
                            "  ON\n" +
                            "  "+PstSubjenisusaha.TBL_SUBJENISUSAHA+"."+PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_NOMOR]+" = "+
                            ""+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_PAJAK]+"";
            //}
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
                Vector temp = new Vector();
                ESPTPD entEsptpd = new ESPTPD();//0
                PstESPTPD.resultToObject(rs, entEsptpd);
                temp.add(entEsptpd);
                   
                Subjenisusaha entSubjenisusaha = new Subjenisusaha();//2
                PstSubjenisusaha.resultToObject(rs, entSubjenisusaha);
                temp.add(entSubjenisusaha);
                
                NamaBadan entBadan = new NamaBadan();//3
                PstNamaBadan.resultToObject(rs, entBadan);
                temp.add(entBadan);
                
                
                
                //resultToObjectJoin(rs, entblmbayar);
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
    
    /**
     * list semua tagihan belum bayar
     * @param limitStart
     * @param recordToGet
     * @param whereClause
     * @param order
     * @param wrJthTempo
     * @return 
     */
    public static Vector listAllBelumBayar(int limitStart, int recordToGet, String whereClause, String order,String wrJthTempo) {
        Vector lists = new Vector();
        DBResultSet dbrs = null;
        try {
            String sql =    "SELECT "
                            + "`"+PstNamaBadan.TBL_NAMABADAN+"`.`"+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NPWPD]+"`,\n" +
                            "  `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_ID_ESPTPD]+"`,\n" +
                            "  `"+PstNamaBadan.TBL_NAMABADAN+"`.`"+PstNamaBadan.fieldNames[PstNamaBadan.FLD_BADAN_ID]+"`,\n" +
                            "  `"+PstNamaBadan.TBL_NAMABADAN+"`.`"+PstNamaBadan.fieldNames[PstNamaBadan.FLD_KODE_JENIS_USAHA]+"`,\n" +
                            "  `"+PstNamaBadan.TBL_NAMABADAN+"`.`"+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NAMA_BADAN]+"`,\n" +
                            "  `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_MASA_PAJAK]+"`,\n" +
                            "  `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_TAHUN_PAJAK]+"`,\n" +
                            "  `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_JUMLAH_PAJAK]+"`,\n" +
                            "  `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_SERVICE_TAX]+"`,\n" +
                            "  `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_DENDA]+"`,\n" +//10
                    
                            "  `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_HARUS_DIBAYAR]+"`,\n" +
                            "  `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_NO_SSPD]+"`,\n" +
                            "  `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_NO_SPTPD]+"`,\n" +
                            "  `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_PAJAK]+"`,\n" +
                            "  `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_LAPORAN]+"`,\n" +
                            "  `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_TANGGAL_TERIMA]+"`,\n" +
                            "  0,"+//IFNULL(`"+PstReklamepermohonan.TBL_REKLAMEPERMOHONAN+"`.`"+PstReklamepermohonan.fieldNames[PstReklamepermohonan.FLD_JENIS_PERMOHONAN]+"`,'') AS "+PstReklamepermohonan.fieldNames[PstReklamepermohonan.FLD_JENIS_PERMOHONAN]+",\n" +
                            "  0,"+//IFNULL(`"+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_STATUS]+"`,'') AS "+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_STATUS]+","+
                            "  `"+PstSubjenisusaha.TBL_SUBJENISUSAHA+"`.`"+PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_NAMA]+"`,\n" +
                            "  `"+PstJenisPajak.TBL_JENIS_PAJAK+"`.`"+PstJenisPajak.fieldNames[PstJenisPajak.FLD_NAMA]+"` AS NAMAPAJAK,\n"+
                    
                            "  "+PstViewJenisKetetapan.TBL_JENIS_KETETAPAN+"."+PstViewJenisKetetapan.fieldNames[PstViewJenisKetetapan.FLD_JENIS_KETETAPAN]+",\n"+
                            "  0,"+//`"+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_STATUS]+"`,"+
                            "  `"+PstNamaBadan.TBL_NAMABADAN+"`.`"+PstNamaBadan.fieldNames[PstNamaBadan.FLD_EMAIL]+"`\n" +
                    
                            " FROM "+PstESPTPD.TBL_ESPTPD+" "+
                            "INNER JOIN "+PstNamaBadan.TBL_NAMABADAN+" "+
                            "   ON "+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_ID_NAMA_BADAN]+" = "+
                            "   "+PstNamaBadan.TBL_NAMABADAN+"."+PstNamaBadan.fieldNames[PstNamaBadan.FLD_BADAN_ID]+" "+
                            "INNER JOIN `"+PstSubjenisusaha.TBL_SUBJENISUSAHA+"`\n" +
                            "	ON `"+PstNamaBadan.TBL_NAMABADAN+"`.`"+PstNamaBadan.fieldNames[PstNamaBadan.FLD_KODE_JENIS_USAHA]+"` = "+
                            "   `"+PstSubjenisusaha.TBL_SUBJENISUSAHA+"`.`"+PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_NOMOR]+"`\n" +
                            "INNER JOIN `"+PstJenisPajak.TBL_JENIS_PAJAK+"`\n" +
                            "	ON `"+PstJenisPajak.TBL_JENIS_PAJAK+"`.`"+PstJenisPajak.fieldNames[PstJenisPajak.FLD_OID_JENIS]+"` = "+
                            "   `"+PstNamaBadan.TBL_NAMABADAN+"`.`"+PstNamaBadan.fieldNames[PstNamaBadan.FLD_KODE_JENIS_WP]+"`";
                    sql +=  " INNER JOIN `"+PstViewJenisKetetapan.TBL_JENIS_KETETAPAN+"`\n" +
                            "	ON `"+PstViewJenisKetetapan.TBL_JENIS_KETETAPAN+"`.`"+PstViewJenisKetetapan.fieldNames[PstViewJenisKetetapan.FLD_JENIS_KETETAPAN_ID]+"` = "+
                            "   `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_LAPORAN]+"`";
            if (whereClause != null && whereClause.length() > 0) {
                //tidak menampilkan laporan angsuran child
                whereClause +=" AND `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_STATUS_DOC]+"` != 2";
                sql = sql + " WHERE " + whereClause;
//                sql = sql + " AND "+PstNamaBadan.TBL_NAMABADAN+"."+PstNamaBadan.fieldNames[PstNamaBadan.FLD_KODE_JENIS_WP]+"!="+AppSetting.TYPE_REPORT_REKLAME+"";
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
                //data.put("JBBNOSKPD", rs.getString(PstReklamepermohonan.fieldNames[PstReklamepermohonan.FLD_JENIS_PERMOHONAN]));
                data.put("JENISUSAHA", rs.getString(PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_NAMA]));
                data.put("JENISPAJAK", rs.getString("NAMAPAJAK"));
                
                data.put("TYPELAPORANNAMA", rs.getString(PstViewJenisKetetapan.fieldNames[PstViewJenisKetetapan.FLD_JENIS_KETETAPAN]));
                data.put("STATUSREK", rs.getString(22));
                data.put("EMAIL", rs.getString(23));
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
    
    public static Vector listJoinNamaBadan(int limitStart, int recordToGet, String whereClause, String order,String kategori,String searchwhere) {
        Vector lists = new Vector();
        DBResultSet dbrs = null;
        String FindKategori = (kategori.equals("404") || kategori.equals(null) ? "" : " AND view_e_sptpd.`TYPE_LAPORAN` = "+kategori);
        try {
        
                            String sql = "SELECT \n" +
"                        view_e_sptpd.`NPWPD`,"
                      + "view_simpatda_belum_bayar.`nama`,"
                      + "`view_e_sptpd`.`KODE_PAJAK`,"
                      + "`MASA_PAJAK`,"
                      + "`TAHUN_PAJAK`,"
                      + "`JUMLAH_PAJAK`,"
                      + "`SERVICE_TAX`,"
                      + "`DENDA`,"
                      + "`HARUS_DIBAYAR`,"
                      + "`KODE_ID_ESPTPD`,"
                      + "`view_e_sptpd`.`ID_NAMA_BADAN` " +
"                        FROM `view_e_sptpd` " +
"                        INNER JOIN `view_simpatda_belum_bayar` "+
"                        ON `KODE_ID_ESPTPD` = kode_id "+FindKategori+" "+
                         searchwhere;
            //}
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
                ViewBelumBayar entblmbayar = new ViewBelumBayar();
                resultToObjectJoin(rs, entblmbayar);
                lists.add(entblmbayar);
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
                    + PstViewBelumBayar.fieldNames[PstViewBelumBayar.FLD_NPWPD] + " = " + entESPTPDId;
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
            String sql = "SELECT COUNT(" + PstViewBelumBayar.fieldNames[PstViewBelumBayar.FLD_NPWPD] + ") FROM " + TBL_VIEW_E_SPTPD;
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
    
    //list all piutang
    public static Vector listPiutang(int limitStart, int recordToGet, String whereClause, String order,String wrJthTempo) {
        Vector lists = new Vector();
        DBResultSet dbrs = null;
        String[] jthTempo = wrJthTempo.split(",");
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
                            "  `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_DENDA]+"`,\n" +//10
                    
                            "  `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_HARUS_DIBAYAR]+"`,\n" +
                            "  `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_NO_SSPD]+"`,\n" +
                            "  `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_NO_SPTPD]+"`,\n" +
                            "  `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_PAJAK]+"`,\n" +
                            "  `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_LAPORAN]+"`,\n" +
                            "  `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_TANGGAL_TERIMA]+"`,\n" +
                            "  `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_NO_SKPD]+"`,\n" +
                            "  DATE(`"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_TGL_INPUT]+"`),\n" +
                            "  `"+PstSubjenisusaha.TBL_SUBJENISUSAHA+"`.`"+PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_NAMA]+"`,\n" +
                            "  `"+PstJenisPajak.TBL_JENIS_PAJAK+"`.`"+PstJenisPajak.fieldNames[PstJenisPajak.FLD_NAMA]+"` AS NAMAPAJAK,\n"+//20
                    
                            "  "+PstViewJenisKetetapan.TBL_JENIS_KETETAPAN+"."+PstViewJenisKetetapan.fieldNames[PstViewJenisKetetapan.FLD_JENIS_KETETAPAN]+",\n"+
                            "  jabt."+PstABTJenis.fieldNames[PstABTJenis.FLD_ABT_JENIS_NAMA]+" AS JENISABT,"+
                            "  `"+PstNamaBadan.TBL_NAMABADAN+"`.`"+PstNamaBadan.fieldNames[PstNamaBadan.FLD_EMAIL]+"`,\n" +
                            "  `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_JUMLAH_OMZET]+"`,\n" +
                            "  IFNULL(bayar."+PstPaymentPhrforPhrH.fieldNames[PstPaymentPhrforPhrH.FLD_TAGIHAN]+",'0'),\n" +
                            "  `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_NO_SPTPD]+"`,\n" +
                            "  `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_NO_SKPD]+"`\n" +
                    
                            " FROM "+PstESPTPD.TBL_ESPTPD+" \n"+
                            "INNER JOIN "+PstNamaBadan.TBL_NAMABADAN+" \n"+
                            "   ON "+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_ID_NAMA_BADAN]+" = "+
                            "   "+PstNamaBadan.TBL_NAMABADAN+"."+PstNamaBadan.fieldNames[PstNamaBadan.FLD_BADAN_ID]+" \n"+
                            "INNER JOIN `"+PstSubjenisusaha.TBL_SUBJENISUSAHA+"`\n" +
                            "	ON `"+PstNamaBadan.TBL_NAMABADAN+"`.`"+PstNamaBadan.fieldNames[PstNamaBadan.FLD_KODE_JENIS_USAHA]+"` = "+
                            "   `"+PstSubjenisusaha.TBL_SUBJENISUSAHA+"`.`"+PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_NOMOR]+"`\n" +
                            "INNER JOIN `"+PstJenisPajak.TBL_JENIS_PAJAK+"`\n" +
                            "	ON `"+PstJenisPajak.TBL_JENIS_PAJAK+"`.`"+PstJenisPajak.fieldNames[PstJenisPajak.FLD_OID_JENIS]+"` = "+
                            "   `"+PstNamaBadan.TBL_NAMABADAN+"`.`"+PstNamaBadan.fieldNames[PstNamaBadan.FLD_KODE_JENIS_WP]+"`\n";
                    sql +=  " INNER JOIN `"+PstViewJenisKetetapan.TBL_JENIS_KETETAPAN+"`\n" +
                            "	ON `"+PstViewJenisKetetapan.TBL_JENIS_KETETAPAN+"`.`"+PstViewJenisKetetapan.fieldNames[PstViewJenisKetetapan.FLD_JENIS_KETETAPAN_ID]+"` = "+
                            "   `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_LAPORAN]+"`\n";
                    sql +=  " LEFT JOIN "+PstPaymentPhrforPhrH.TBL_PAYMENTPHRFORPHRH+" bayar\n"+
                            " ON bayar."+PstPaymentPhrforPhrH.fieldNames[PstPaymentPhrforPhrH.FLD_NOID]+" "
                            + "= "+PstESPTPD.TBL_ESPTPD+".`"+PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_ID_ESPTPD]+"`";
                    sql +=  " LEFT JOIN "+PstABTJenis.TBL_ABT_JENIS+" jabt\n"+
                            " ON jabt."+PstABTJenis.fieldNames[PstABTJenis.FLD_ABT_JENIS_ID]+" "
                            + "= "+PstNamaBadan.TBL_NAMABADAN+"."+PstNamaBadan.fieldNames[PstNamaBadan.FLD_ABT_JENIS_ID]+"";
            if (whereClause != null && whereClause.length() > 0) {
                //tidak menampilkan laporan angsuran child
                whereClause +=" AND `"+PstESPTPD.TBL_ESPTPD+"`.`"+fieldNames[FLD_STATUS_DOC]+"` != 2";
                sql = sql + " WHERE " + whereClause;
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
                data.put("JENISUSAHA", rs.getString(PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_NAMA]));
                data.put("JENISPAJAK", rs.getString("NAMAPAJAK"));
                
                data.put("TYPELAPORANNAMA", rs.getString(PstViewJenisKetetapan.fieldNames[PstViewJenisKetetapan.FLD_JENIS_KETETAPAN]));
                data.put("NOSKPD", rs.getString(17));
                data.put("TGLINPUT", rs.getString(18));
                data.put("KATEGORIABT", rs.getString(22));
                data.put("EMAIL", rs.getString(23));
                data.put("OMZET", rs.getString(24));
                data.put("JUMLAHBAYAR", rs.getString(25));
                data.put("NOSPTPD", rs.getString(26));
                data.put("NOSKPD", rs.getString(27));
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
    
    //list all piutang badan
    public static Vector listPiutangBadan(int limitStart, int recordToGet, String whereClause, String whereClause2, String order,String wrJthTempo) {
        Vector lists = new Vector();
        DBResultSet dbrs = null;
        String[] jthTempo = wrJthTempo.split(",");
        //tidak menampilkan laporan angsuran child
        whereClause2 +=" AND tgh.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_STATUS_DOC]+"` != 2";
        try {
            String  sql =""+
                            "SELECT\n" +
                            "NPWPD,\n" +
                            "KODE_JENIS_WP,\n" +
                            "BADAN_ID,\n" +
                            "NAMABADAN,\n" +
                            "DATE(TGLINPUT) AS TGLINPUT,\n" +
                            "BULAN,\n" +
                            "TAHUN,\n" +
                            "ABTJENIS,\n" +
                            "JTHTEMPO,\n" +
                            "TYPLAPORAN,\n" +
                            "KDJNSUSAHA,\n" +
                            "SUM(TAGIHAN)			AS TAGIHAN,\n" +
                            "SUM(JMLHBAYAR)			AS JMLHBAYAR,\n" +
                            "(SUM(TAGIHAN)-SUM(JMLHBAYAR)) 	AS PIUTANG,\n" +
                            "NMPAJAK\n" +
                            "FROM(\n" +
                            "	SELECT\n" +
                            "	nm.`NPWPD` 								AS NPWPD,\n" +
                            "	nm.KODE_JENIS_WP							AS KODE_JENIS_WP,\n" +
                            "	nm.BADAN_ID								AS BADAN_ID,\n" +
                            "	nm.`NAMA_BADAN`								AS NAMABADAN,\n" +
                            "	tgh.`TGL_INPUT`								AS TGLINPUT,\n" +
                            "	tgh.`MASA_PAJAK`							AS BULAN,\n" +
                            "	tgh.`TAHUN_PAJAK`							AS TAHUN,\n" +
                            "	tgh.`JATUH_TEMPO`							AS JTHTEMPO,\n" +
                            "	nm.`ABT_JENIS_ID`							AS ABTJENIS,\n" +
                            "	tgh.`TYPE_LAPORAN`							AS TYPLAPORAN,\n" +
                            "	nm.`KODE_JENIS_USAHA`							AS KDJNSUSAHA,\n" +
                            "	IFNULL(tgh.`HARUS_DIBAYAR`,'0')					AS TAGIHAN,\n" +
                            "	0									AS JMLHBAYAR,\n" +
                            "	pajak.`NAMA`								AS NMPAJAK,\n" +
                            "	tgh.`KODE_ID_ESPTPD`							AS KODE_ID_ESPTPD\n" +
                            "	FROM `view_e_sptpd` tgh\n" +
                            "	INNER JOIN `view_nama_badan` nm\n" +
                            "	 ON tgh.`ID_NAMA_BADAN` = nm.`BADAN_ID`\n" +
                            "	INNER JOIN `jenis_pajak` pajak\n" +
                            "	 ON pajak.`OID_JENIS` = nm.`KODE_JENIS_WP`\n" +
                            "	WHERE tgh.`HARUS_DIBAYAR` != 0\n" +
                            "	"+whereClause2+"\n" +
                            "	\n" +
                            "	UNION\n" +
                            "	SELECT\n" +
                            "	nm.`NPWPD` 								AS NPWPD,\n" +
                            "	nm.KODE_JENIS_WP							AS KODE_JENIS_WP,\n" +
                            "	nm.BADAN_ID								AS BADAN_ID,\n" +
                            "	nm.`NAMA_BADAN`								AS NAMABADAN,\n" +
                            "	tgh.`TGL_INPUT`								AS TGLINPUT,\n" +
                            "	tgh.`MASA_PAJAK`							AS BULAN,\n" +
                            "	tgh.`TAHUN_PAJAK`							AS TAHUN,\n" +
                            "	tgh.`JATUH_TEMPO`							AS JTHTEMPO,\n" +
                            "	nm.`ABT_JENIS_ID`							AS ABTJENIS,\n" +
                            "	tgh.`TYPE_LAPORAN`							AS TYPLAPORAN,\n" +
                            "	nm.`KODE_JENIS_USAHA`							AS KDJNSUSAHA,\n" +
                            "	0									AS TAGIHAN,\n" +
                            "	bayar.`TAGIHAN`								AS JMLHBAYAR,\n" +
                            "	pajak.`NAMA`								AS NMPAJAK,\n" +
                            "	tgh.`KODE_ID_ESPTPD`							AS KODE_ID_ESPTPD\n" +
                            "	FROM `view_e_sptpd` tgh\n" +
                            "	INNER JOIN `view_nama_badan` nm\n" +
                            "	 ON tgh.`ID_NAMA_BADAN` = nm.`BADAN_ID`\n" +
                            "	INNER JOIN `integrasi_pembayaran_phr_bank` bayar\n" +
                            "	 ON bayar.`NO_ID` = tgh.`KODE_ID_ESPTPD`\n" +
                            "	INNER JOIN `jenis_pajak` pajak\n" +
                            "	 ON pajak.`OID_JENIS` = nm.`KODE_JENIS_WP`\n" +
                            "	WHERE tgh.`HARUS_DIBAYAR` != 0\n" +
                            "	"+whereClause2+"\n" +
                            ") AS view_e_sptpd\n";
            if (whereClause != null && whereClause.length() > 0) {
                sql = sql + " WHERE " + whereClause;
                if(jthTempo[0].equals("4")){
                    sql = sql + " AND (MONTH(JTHTEMPO = "+Integer.valueOf(jthTempo[1])+")";
                    sql = sql + " AND YEAR(JTHTEMPO = "+Integer.valueOf(jthTempo[2])+"))";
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
                data.put("NPWPD", rs.getString(1));
                data.put("KODEJENISWP", rs.getString(2));
                data.put("BADANID", rs.getString(3));
                data.put("NAMABADAN", rs.getString(4));
                data.put("TGLINPUT", rs.getString(5));
                data.put("BULAN", rs.getString(6));
                data.put("TAHUN", rs.getString(7));
                data.put("ABTJENIS", rs.getString(8));
                data.put("JTHTEMPO", rs.getString(9));
                data.put("TYPLAPORAN", rs.getString(10));
                data.put("KDJNSUSAHA", rs.getString(11));
                data.put("TAGIHAN", rs.getString(12));
                data.put("JMLHBAYAR", rs.getString(13));
                data.put("PIUTANG", rs.getString(14));
                data.put("NMPAJAK", rs.getString(15));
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
    
    //list all denda
    public static Vector listDenda(int limitStart, int recordToGet, String whereClause, String order,String wrJthTempo) {
        Vector lists = new Vector();
        DBResultSet dbrs = null;
        String[] jthTempo = wrJthTempo.split(",");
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
                            "  `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_DENDA]+"`,\n" +//10
                    
                            "  `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_HARUS_DIBAYAR]+"`,\n" +
                            "  `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_NO_SSPD]+"`,\n" +
                            "  `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_NO_SPTPD]+"`,\n" +
                            "  `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_PAJAK]+"`,\n" +
                            "  `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_LAPORAN]+"`,\n" +
                            "  `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_TANGGAL_TERIMA]+"`,\n" +
                            "  `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_NO_SKPD]+"`,\n" +
                            "  DATE(`"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_TGL_INPUT]+"`),\n" +
                            "  `"+PstSubjenisusaha.TBL_SUBJENISUSAHA+"`.`"+PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_NAMA]+"`,\n" +
                            "  `"+PstJenisPajak.TBL_JENIS_PAJAK+"`.`"+PstJenisPajak.fieldNames[PstJenisPajak.FLD_NAMA]+"` AS NAMAPAJAK,\n"+//20
                    
                            "  "+PstViewJenisKetetapan.TBL_JENIS_KETETAPAN+"."+PstViewJenisKetetapan.fieldNames[PstViewJenisKetetapan.FLD_JENIS_KETETAPAN]+",\n"+
                            "  jabt."+PstABTJenis.fieldNames[PstABTJenis.FLD_ABT_JENIS_NAMA]+" AS JENISABT,"+
                            "  `"+PstNamaBadan.TBL_NAMABADAN+"`.`"+PstNamaBadan.fieldNames[PstNamaBadan.FLD_EMAIL]+"`,\n" +
                            "  `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_JUMLAH_OMZET]+"`,\n" +
                            "  IFNULL(bayar."+PstPaymentPhrforPhrH.fieldNames[PstPaymentPhrforPhrH.FLD_TAGIHAN]+",'0'),\n" +
                            "  IFNULL(bayar."+PstPaymentPhrforPhrH.fieldNames[PstPaymentPhrforPhrH.FLD_DENDA]+",'0'),\n" +
                            "  `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_NO_SPTPD]+"`\n" +
                    
                            " FROM "+PstESPTPD.TBL_ESPTPD+" \n"+
                            "INNER JOIN "+PstNamaBadan.TBL_NAMABADAN+" \n"+
                            "   ON "+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_ID_NAMA_BADAN]+" = "+
                            "   "+PstNamaBadan.TBL_NAMABADAN+"."+PstNamaBadan.fieldNames[PstNamaBadan.FLD_BADAN_ID]+" \n"+
                            "INNER JOIN `"+PstSubjenisusaha.TBL_SUBJENISUSAHA+"`\n" +
                            "	ON `"+PstNamaBadan.TBL_NAMABADAN+"`.`"+PstNamaBadan.fieldNames[PstNamaBadan.FLD_KODE_JENIS_USAHA]+"` = "+
                            "   `"+PstSubjenisusaha.TBL_SUBJENISUSAHA+"`.`"+PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_NOMOR]+"`\n" +
                            "INNER JOIN `"+PstJenisPajak.TBL_JENIS_PAJAK+"`\n" +
                            "	ON `"+PstJenisPajak.TBL_JENIS_PAJAK+"`.`"+PstJenisPajak.fieldNames[PstJenisPajak.FLD_OID_JENIS]+"` = "+
                            "   `"+PstNamaBadan.TBL_NAMABADAN+"`.`"+PstNamaBadan.fieldNames[PstNamaBadan.FLD_KODE_JENIS_WP]+"`\n";
                    sql +=  " INNER JOIN `"+PstViewJenisKetetapan.TBL_JENIS_KETETAPAN+"`\n" +
                            "	ON `"+PstViewJenisKetetapan.TBL_JENIS_KETETAPAN+"`.`"+PstViewJenisKetetapan.fieldNames[PstViewJenisKetetapan.FLD_JENIS_KETETAPAN_ID]+"` = "+
                            "   `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_LAPORAN]+"`\n";
                    sql +=  " LEFT JOIN "+PstPaymentPhrforPhrH.TBL_PAYMENTPHRFORPHRH+" bayar\n"+
                            " ON bayar."+PstPaymentPhrforPhrH.fieldNames[PstPaymentPhrforPhrH.FLD_NOID]+" "
                            + "= "+PstESPTPD.TBL_ESPTPD+".`"+PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_ID_ESPTPD]+"`";
                    sql +=  " LEFT JOIN "+PstABTJenis.TBL_ABT_JENIS+" jabt\n"+
                            " ON jabt."+PstABTJenis.fieldNames[PstABTJenis.FLD_ABT_JENIS_ID]+" "
                            + "= "+PstNamaBadan.TBL_NAMABADAN+"."+PstNamaBadan.fieldNames[PstNamaBadan.FLD_ABT_JENIS_ID]+"";
            if (whereClause != null && whereClause.length() > 0) {
                sql = sql + " WHERE " + whereClause;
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
                data.put("JENISUSAHA", rs.getString(PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_NAMA]));
                data.put("JENISPAJAK", rs.getString("NAMAPAJAK"));
                
                data.put("TYPELAPORANNAMA", rs.getString(PstViewJenisKetetapan.fieldNames[PstViewJenisKetetapan.FLD_JENIS_KETETAPAN]));
                data.put("NOSKPD", rs.getString(17));
                data.put("TGLINPUT", rs.getString(18));
                data.put("KATEGORIABT", rs.getString(22));
                data.put("EMAIL", rs.getString(23));
                data.put("OMZET", rs.getString(24));
                data.put("JUMLAHBAYAR", rs.getString(25));
                data.put("DENDABAYAR", rs.getString(26));
                data.put("NOSPTPD", rs.getString(27));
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
    //list all denda badan
    public static Vector listDendaBadan(int limitStart, int recordToGet, String whereClause, String whereClause2, String order,String wrJthTempo) {
        Vector lists = new Vector();
        DBResultSet dbrs = null;
        String[] jthTempo = wrJthTempo.split(",");
        try {
            String  sql =""+
                            "SELECT\n" +
                            "NPWPD,\n" +
                            "KODE_JENIS_WP,\n" +
                            "BADAN_ID,\n" +
                            "NAMABADAN,\n" +
                            "DATE(TGLINPUT) AS TGLINPUT,\n" +
                            "BULAN,\n" +
                            "TAHUN,\n" +
                            "ABTJENIS,\n" +
                            "JTHTEMPO,\n" +
                            "TYPLAPORAN,\n" +
                            "KDJNSUSAHA,\n" +
                            "SUM(TAGIHAN)			AS TAGIHAN,\n" +
                            "SUM(JMLHBAYAR)			AS JMLHBAYAR,\n" +
                            "(SUM(TAGIHAN)-SUM(JMLHBAYAR)) 	AS PIUTANG,\n" +
                            "NMPAJAK\n" +
                            "FROM(\n" +
                            "	SELECT\n" +
                            "	nm.`NPWPD` 								AS NPWPD,\n" +
                            "	nm.KODE_JENIS_WP							AS KODE_JENIS_WP,\n" +
                            "	nm.BADAN_ID								AS BADAN_ID,\n" +
                            "	nm.`NAMA_BADAN`								AS NAMABADAN,\n" +
                            "	tgh.`TGL_INPUT`								AS TGLINPUT,\n" +
                            "	tgh.`MASA_PAJAK`							AS BULAN,\n" +
                            "	tgh.`TAHUN_PAJAK`							AS TAHUN,\n" +
                            "	tgh.`JATUH_TEMPO`							AS JTHTEMPO,\n" +
                            "	nm.`ABT_JENIS_ID`							AS ABTJENIS,\n" +
                            "	tgh.`TYPE_LAPORAN`							AS TYPLAPORAN,\n" +
                            "	nm.`KODE_JENIS_USAHA`							AS KDJNSUSAHA,\n" +
                            "	IFNULL(tgh.`DENDA`,'0')					AS TAGIHAN,\n" +
                            "	0									AS JMLHBAYAR,\n" +
                            "	pajak.`NAMA`								AS NMPAJAK\n" +
                            "	FROM `view_e_sptpd` tgh\n" +
                            "	INNER JOIN `view_nama_badan` nm\n" +
                            "	 ON tgh.`ID_NAMA_BADAN` = nm.`BADAN_ID`\n" +
                            "	INNER JOIN `jenis_pajak` pajak\n" +
                            "	 ON pajak.`OID_JENIS` = nm.`KODE_JENIS_WP`\n" +
                            "	WHERE tgh.`DENDA` != 0\n" +
                            "	"+whereClause2+"\n" +
                            "	\n" +
                            "	UNION\n" +
                            "	SELECT\n" +
                            "	nm.`NPWPD` 								AS NPWPD,\n" +
                            "	nm.KODE_JENIS_WP							AS KODE_JENIS_WP,\n" +
                            "	nm.BADAN_ID								AS BADAN_ID,\n" +
                            "	nm.`NAMA_BADAN`								AS NAMABADAN,\n" +
                            "	tgh.`TGL_INPUT`								AS TGLINPUT,\n" +
                            "	tgh.`MASA_PAJAK`							AS BULAN,\n" +
                            "	tgh.`TAHUN_PAJAK`							AS TAHUN,\n" +
                            "	tgh.`JATUH_TEMPO`							AS JTHTEMPO,\n" +
                            "	nm.`ABT_JENIS_ID`							AS ABTJENIS,\n" +
                            "	tgh.`TYPE_LAPORAN`							AS TYPLAPORAN,\n" +
                            "	nm.`KODE_JENIS_USAHA`							AS KDJNSUSAHA,\n" +
                            "	0									AS TAGIHAN,\n" +
                            "	bayar.`DENDA`								AS JMLHBAYAR,\n" +
                            "	pajak.`NAMA`								AS NMPAJAK\n" +
                            "	FROM `view_e_sptpd` tgh\n" +
                            "	INNER JOIN `view_nama_badan` nm\n" +
                            "	 ON tgh.`ID_NAMA_BADAN` = nm.`BADAN_ID`\n" +
                            "	INNER JOIN `integrasi_pembayaran_phr_bank` bayar\n" +
                            "	 ON bayar.`NO_ID` = tgh.`KODE_ID_ESPTPD`\n" +
                            "	INNER JOIN `jenis_pajak` pajak\n" +
                            "	 ON pajak.`OID_JENIS` = nm.`KODE_JENIS_WP`\n" +
                            "	WHERE tgh.`DENDA` != 0\n" +
                            "	"+whereClause2+"\n" +
                            ") AS view_e_sptpd\n";
            if (whereClause != null && whereClause.length() > 0) {
                sql = sql + " WHERE " + whereClause;
                if(jthTempo[0].equals("4")){
                    sql = sql + " AND (MONTH(JTHTEMPO = "+Integer.valueOf(jthTempo[1])+")";
                    sql = sql + " AND YEAR(JTHTEMPO = "+Integer.valueOf(jthTempo[2])+"))";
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
                data.put("NPWPD", rs.getString(1));
                data.put("KODEJENISWP", rs.getString(2));
                data.put("BADANID", rs.getString(3));
                data.put("NAMABADAN", rs.getString(4));
                data.put("TGLINPUT", rs.getString(5));
                data.put("BULAN", rs.getString(6));
                data.put("TAHUN", rs.getString(7));
                data.put("ABTJENIS", rs.getString(8));
                data.put("JTHTEMPO", rs.getString(9));
                data.put("TYPLAPORAN", rs.getString(10));
                data.put("KDJNSUSAHA", rs.getString(11));
                data.put("TAGIHAN", rs.getString(12));
                data.put("JMLHBAYAR", rs.getString(13));
                data.put("PIUTANG", rs.getString(14));
                data.put("NMPAJAK", rs.getString(15));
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
    
    //list all piutang badan
    public static Vector listPiutangBadanRek(int limitStart, int recordToGet, String whereClause, String order,String wrJthTempo) {
        Vector lists = new Vector();
        DBResultSet dbrs = null;
        String[] jthTempo = wrJthTempo.split(",");
        if(jthTempo[0].equals("4")){
            whereClause += " AND (MONTH(rekmain.TANGGAL_SELESAI_IJIN = "+Integer.valueOf(jthTempo[1])+")";
            whereClause += " AND YEAR(rekmain.TANGGAL_SELESAI_IJIN = "+Integer.valueOf(jthTempo[2])+"))";
        }
        try {
            String  sql =""+
                            "SELECT\n" +
                            " NPWPD,\n" +
                            " KODE_ID_ESPTPD,\n" +
                            " JENIS_KETETAPAN_NAME,\n" +
                            " SUM(POTEN + DPOTEN) 				AS POTENSI,\n" +
                            " SUM(BAYAR + DBAYAR) 				AS REALISASI,\n" +
                            " SUM(((POTEN + DPOTEN)-(BAYAR + DBAYAR)))	AS PIUTANG,\n" +
                            " `BADAN_ID`,\n" +
                            " NAMA_BADAN,\n" +
                            " NAMA\n" +
                            "FROM (\n" +
                            "SELECT\n" +
                            " tgh.`NPWPD`,\n" +
                            " tgh.`KODE_ID_ESPTPD`,\n" +
                            " ketetap.`JENIS_KETETAPAN_NAME`,\n" +
                            " tgh.`HARUS_DIBAYAR` AS POTEN,\n" +
                            " rekdenda.`JUMLAH_DENDA` AS DPOTEN,\n" +
                            " 0 AS BAYAR,\n" +
                            " 0 AS DBAYAR,\n" +
                            " 0 AS PIUTANG,\n" +
                            " 0 AS DPIUTANG,\n" +
                            " bdn.`BADAN_ID`,\n" +
                            " bdn.`NAMA_BADAN`,\n" +
                            " pjk.`NAMA`\n" +
                            "FROM\n" +
                            "`view_e_sptpd` tgh\n" +
                            "INNER JOIN `reklame_skpd_main` rekmain\n" +
                            " ON rekmain.`KODE_SKPD` = tgh.`KODE_ID_ESPTPD`\n" +
                            "INNER JOIN `reklame_denda` rekdenda\n" +
                            " ON rekmain.`SKPD_MAIN_ID` = rekdenda.`SKPD_MAIN_ID`\n" +
                            "INNER JOIN `jenis_ketetapan` ketetap\n" +
                            " ON `ketetap`.`JENIS_KETETAPAN_ID` = tgh.`TYPE_LAPORAN`\n" +
                            "INNER JOIN `view_nama_badan` bdn\n" +
                            " ON bdn.`BADAN_ID` = tgh.`ID_NAMA_BADAN`\n" +
                            " INNER JOIN `jenis_pajak` pjk\n" +
                            " ON pjk.`OID_JENIS` = bdn.`KODE_JENIS_WP`\n" +
                            ""+whereClause+" \n"+
                            " \n" +
                            " UNION\n" +
                            "SELECT\n" +
                            " tgh.`NPWPD`,\n" +
                            " tgh.`KODE_ID_ESPTPD`,\n" +
                            " ketetap.`JENIS_KETETAPAN_NAME`,\n" +
                            " 0 AS POTEN,\n" +
                            " 0 AS DPOTEN,\n" +
                            " byr.`TAGIHAN` AS BAYAR,\n" +
                            " rekdenda.`JUMLAH_DENDA` AS DBAYAR,\n" +
                            " 0 AS PIUTANG,\n" +
                            " 0 AS DPIUTANG,\n" +
                            " bdn.`BADAN_ID`,\n" +
                            " bdn.`NAMA_BADAN`,\n" +
                            " pjk.`NAMA`\n" +
                            "FROM\n" +
                            "`view_e_sptpd` tgh\n" +
                            "INNER JOIN `reklame_skpd_main` rekmain\n" +
                            " ON rekmain.`KODE_SKPD` = tgh.`KODE_ID_ESPTPD`\n" +
                            "INNER JOIN `reklame_denda` rekdenda\n" +
                            " ON rekmain.`SKPD_MAIN_ID` = rekdenda.`SKPD_MAIN_ID`\n" +
                            "INNER JOIN `jenis_ketetapan` ketetap\n" +
                            " ON `ketetap`.`JENIS_KETETAPAN_ID` = tgh.`TYPE_LAPORAN`\n" +
                            "INNER JOIN `integrasi_pembayaran_phr_bank` byr\n" +
                            " ON byr.`NO_ID` = tgh.`KODE_ID_ESPTPD`\n" +
                            "INNER JOIN `view_nama_badan` bdn\n" +
                            " ON bdn.`BADAN_ID` = tgh.`ID_NAMA_BADAN`\n" +
                            "INNER JOIN `jenis_pajak` pjk\n" +
                            " ON pjk.`OID_JENIS` = bdn.`KODE_JENIS_WP`\n" +
                            ""+whereClause+" \n"+
                            " ) AS view_e_sptpd GROUP BY BADAN_ID ";
            
//            if (whereClause != null && whereClause.length() > 0) {
//                sql = sql + " WHERE " + whereClause;
//            }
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
                data.put("NPWPD", rs.getString(1));
                data.put("KODESPTPD", rs.getString(2));
                data.put("KETETAPAN", rs.getString(3));
                data.put("POTENSI", rs.getString(4));
                data.put("REALISASI", rs.getString(5));
                data.put("PIUTANG", rs.getString(6));
                data.put("BADANID", rs.getString(7));
                data.put("NAMABADAN", rs.getString(8));
                data.put("PAJAK", rs.getString(9));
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
    
    //list all piutang
    public static Vector listPiutangRek(int limitStart, int recordToGet, String whereClause, String order,String wrJthTempo) {
        Vector lists = new Vector();
        DBResultSet dbrs = null;
        String[] jthTempo = wrJthTempo.split(",");
        if(jthTempo[0].equals("4")){
            whereClause += " AND (MONTH("+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_JATUH_TEMPO]+") = "+Integer.valueOf(jthTempo[1])+"";
            whereClause += " AND YEAR("+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_JATUH_TEMPO]+") = "+Integer.valueOf(jthTempo[2])+")";
        }
        try {
            String sql =    ""+
                            "SELECT\n" +
                            " NPWPD,\n" +
                            " KODE_ID_ESPTPD,\n" +
                            " JENIS_KETETAPAN_NAME,\n" +
                            " SUM(POTEN + DPOTEN) 				AS POTENSI,\n" +
                            " SUM(BAYAR + DBAYAR) 				AS REALISASI,\n" +
                            " SUM(((POTEN + DPOTEN)-(BAYAR + DBAYAR)))	AS PIUTANG,\n" +
                            " `BADAN_ID`,\n" +
                            " NAMA_BADAN,\n" +
                            " NAMA,\n" +
                            " NOMER_PAJAK,\n" +
                    
                            " JENIS_PERMOHONAN,\n" +
                            " DURASI,\n" +
                            " NAME_REK_PERIODE,\n" +
                            " TANGGAL_MULAI_IJIN,\n" +
                            " TANGGAL_SELESAI_IJIN,\n" +
                            " TGLBAYAR,\n" +
                            " USAHA,\n" +
                            " TAHUN_PAJAK,\n" +
                            " MASA_PAJAK,\n" +
                            " DATE(TGL_INPUT),\n" +
                    
                            " NO_SKPD\n"+
                            "FROM (\n" +
                            "SELECT\n" +
                            " tgh.`NPWPD`,\n" +
                            " tgh.`KODE_ID_ESPTPD`,\n" +
                            " ketetap.`JENIS_KETETAPAN_NAME`,\n" +
                            " tgh.`HARUS_DIBAYAR` AS POTEN,\n" +
                            " rekdenda.`JUMLAH_DENDA` AS DPOTEN,\n" +
                            " 0 AS BAYAR,\n" +
                            " 0 AS DBAYAR,\n" +
                            " 0 AS PIUTANG,\n" +
                            " 0 AS DPIUTANG,\n" +
                            " bdn.`BADAN_ID`,\n" +
                            " bdn.`NAMA_BADAN`,\n" +
                            " pjk.`NAMA`,\n" +
                            " rekmain.`NOMER_PAJAK`,\n" +
                            " stus.`JENIS_PERMOHONAN`,\n" +
                            " rekmain.`DURASI`,\n" +
                            " prd.`NAME_REK_PERIODE`,\n" +
                            " rekmain.`TANGGAL_MULAI_IJIN`,\n" +
                            " rekmain.`TANGGAL_SELESAI_IJIN`,\n" +
                            " 0 AS TGLBAYAR,\n" +
                            " ush.`nama` AS USAHA,\n" +
                            " tgh.`TAHUN_PAJAK`,\n" +
                            " tgh.`MASA_PAJAK`,\n" +
                            " tgh.`TGL_INPUT`,\n" +
                            " tgh.`NO_SKPD`\n" +
                            "FROM\n" +
                            "`view_e_sptpd` tgh\n" +
                            "INNER JOIN `reklame_skpd_main` rekmain\n" +
                            " ON rekmain.`KODE_SKPD` = tgh.`KODE_ID_ESPTPD`\n" +
                            "INNER JOIN `reklame_denda` rekdenda\n" +
                            " ON rekmain.`SKPD_MAIN_ID` = rekdenda.`SKPD_MAIN_ID`\n" +
                            "INNER JOIN `jenis_ketetapan` ketetap\n" +
                            " ON `ketetap`.`JENIS_KETETAPAN_ID` = tgh.`TYPE_LAPORAN`\n" +
                            "INNER JOIN `view_nama_badan` bdn\n" +
                            " ON bdn.`BADAN_ID` = tgh.`ID_NAMA_BADAN`\n" +
                            "INNER JOIN `jenis_pajak` pjk\n" +
                            " ON pjk.`OID_JENIS` = bdn.`KODE_JENIS_WP`\n" +
                            "INNER JOIN reklame_permohonan stus\n" +
                            "  ON stus.`ID_PERMOHONAN` = rekmain.`JENIS_PERMOHONAN`\n" +
                            "INNER JOIN `reklame_periode` prd\n" +
                            "  ON prd.`REK_PERIODE_ID` = rekmain.`REK_PERIODE_ID`\n" +
                            "INNER JOIN `tb_usaha` ush\n" +
                            "  ON ush.`nomor` = bdn.`KODE_JENIS_USAHA`\n" +
                            " WHERE "+whereClause+" \n"+
                            " \n" +
                            " UNION\n" +
                            "SELECT\n" +
                            " tgh.`NPWPD`,\n" +
                            " tgh.`KODE_ID_ESPTPD`,\n" +
                            " ketetap.`JENIS_KETETAPAN_NAME`,\n" +
                            " 0 AS POTEN,\n" +
                            " 0 AS DPOTEN,\n" +
                            " byr.`TAGIHAN` AS BAYAR,\n" +
                            " rekdenda.`JUMLAH_DENDA` AS DBAYAR,\n" +
                            " 0 AS PIUTANG,\n" +
                            " 0 AS DPIUTANG,\n" +
                            " bdn.`BADAN_ID`,\n" +
                            " bdn.`NAMA_BADAN`,\n" +
                            " pjk.`NAMA`,\n" +
                            " rekmain.`NOMER_PAJAK`,\n" +
                            " stus.`JENIS_PERMOHONAN`,\n" +
                            " rekmain.`DURASI`,\n" +
                            " prd.`NAME_REK_PERIODE`,\n" +
                            "  rekmain.`TANGGAL_MULAI_IJIN`,\n" +
                            " rekmain.`TANGGAL_SELESAI_IJIN`,\n" +
                            " byr.`TGL_TX` AS TGLBAYAR,\n" +
                            " ush.`nama` AS USAHA,\n" +
                            " tgh.`TAHUN_PAJAK`,\n" +
                            " tgh.`MASA_PAJAK`,\n" +
                            " tgh.`TGL_INPUT`,\n" +
                            " tgh.`NO_SKPD`\n" +
                            "FROM\n" +
                            "`view_e_sptpd` tgh\n" +
                            "INNER JOIN `reklame_skpd_main` rekmain\n" +
                            " ON rekmain.`KODE_SKPD` = tgh.`KODE_ID_ESPTPD`\n" +
                            "INNER JOIN `reklame_denda` rekdenda\n" +
                            " ON rekmain.`SKPD_MAIN_ID` = rekdenda.`SKPD_MAIN_ID`\n" +
                            "INNER JOIN `jenis_ketetapan` ketetap\n" +
                            " ON `ketetap`.`JENIS_KETETAPAN_ID` = tgh.`TYPE_LAPORAN`\n" +
                            "INNER JOIN `integrasi_pembayaran_phr_bank` byr\n" +
                            " ON byr.`NO_ID` = tgh.`KODE_ID_ESPTPD`\n" +
                            "INNER JOIN `view_nama_badan` bdn\n" +
                            " ON bdn.`BADAN_ID` = tgh.`ID_NAMA_BADAN`\n" +
                            "INNER JOIN `jenis_pajak` pjk\n" +
                            " ON pjk.`OID_JENIS` = bdn.`KODE_JENIS_WP`\n" +
                            "INNER JOIN reklame_permohonan stus\n" +
                            "  ON stus.`ID_PERMOHONAN` = rekmain.`JENIS_PERMOHONAN`\n" +
                            "INNER JOIN `reklame_periode` prd\n" +
                            "  ON prd.`REK_PERIODE_ID` = rekmain.`REK_PERIODE_ID`\n" +
                            "INNER JOIN `tb_usaha` ush\n" +
                            "  ON ush.`nomor` = bdn.`KODE_JENIS_USAHA`\n" +
                            " WHERE "+whereClause+" \n"+
                            " ) AS view_e_sptpd GROUP BY KODE_ID_ESPTPD";
//            if (whereClause != null && whereClause.length() > 0) {
//                sql = sql + " WHERE " + whereClause;
//            }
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
                data.put("NPWPD", rs.getString(1));
                data.put("KDSPTPD", rs.getString(2));
                data.put("KETETAPAN", rs.getString(3));
                data.put("POTENSI", rs.getString(4));
                data.put("REALISASI", rs.getString(5));
                data.put("PIUTANG", rs.getString(6));
                data.put("BADANID", rs.getString(7));
                data.put("NAMABADAN", rs.getString(8));
                data.put("PAJAK", rs.getString(9));
                data.put("NOPAJAK", rs.getString(10));
                data.put("PERMOHONAN", rs.getString(11));
                data.put("DURASI", rs.getString(12));
                data.put("PERIODE", rs.getString(13));
                data.put("MULAIIJIN", rs.getString(14));
                data.put("AKHIRIJIN", rs.getString(15));
                data.put("TGLBAYAR", rs.getString(16));
                data.put("USAHA", rs.getString(17));
                data.put("TAHUN", rs.getString(18));
                data.put("MASSA", rs.getString(19));
                data.put("TGLINPUT", rs.getString(20));
                data.put("NOSKPD", rs.getString(21));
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
    
    //list all piutang badan
    public static Vector listDendaBadanRek(int limitStart, int recordToGet, String whereClause, String order,String wrJthTempo) {
        Vector lists = new Vector();
        DBResultSet dbrs = null;
        String[] jthTempo = wrJthTempo.split(",");
        if(jthTempo[0].equals("4")){
            whereClause += " AND (MONTH(rekmain.TANGGAL_SELESAI_IJIN = "+Integer.valueOf(jthTempo[1])+")";
            whereClause += " AND YEAR(rekmain.TANGGAL_SELESAI_IJIN = "+Integer.valueOf(jthTempo[2])+"))";
        }
        try {
            String  sql =""+
                            "SELECT\n" +
                            " NPWPD,\n" +
                            " KODE_ID_ESPTPD,\n" +
                            " JENIS_KETETAPAN_NAME,\n" +
                            " SUM(DPOTEN) 			AS POTENSI,\n" +
                            " SUM(DBAYAR) 			AS REALISASI,\n" +
                            " SUM(((DPOTEN)-(DBAYAR)))          AS PIUTANG,\n" +
                            " `BADAN_ID`,\n" +
                            " NAMA_BADAN,\n" +
                            " NAMA\n" +
                            "FROM (\n" +
                            "SELECT\n" +
                            " tgh.`NPWPD`,\n" +
                            " tgh.`KODE_ID_ESPTPD`,\n" +
                            " ketetap.`JENIS_KETETAPAN_NAME`,\n" +
                            " tgh.`HARUS_DIBAYAR` AS POTEN,\n" +
                            " rekdenda.`JUMLAH_DENDA` AS DPOTEN,\n" +
                            " 0 AS BAYAR,\n" +
                            " 0 AS DBAYAR,\n" +
                            " 0 AS PIUTANG,\n" +
                            " 0 AS DPIUTANG,\n" +
                            " bdn.`BADAN_ID`,\n" +
                            " bdn.`NAMA_BADAN`,\n" +
                            " pjk.`NAMA`\n" +
                            "FROM\n" +
                            "`view_e_sptpd` tgh\n" +
                            "INNER JOIN `reklame_skpd_main` rekmain\n" +
                            " ON rekmain.`KODE_SKPD` = tgh.`KODE_ID_ESPTPD`\n" +
                            "INNER JOIN `reklame_denda` rekdenda\n" +
                            " ON rekmain.`SKPD_MAIN_ID` = rekdenda.`SKPD_MAIN_ID`\n" +
                            "INNER JOIN `jenis_ketetapan` ketetap\n" +
                            " ON `ketetap`.`JENIS_KETETAPAN_ID` = tgh.`TYPE_LAPORAN`\n" +
                            "INNER JOIN `view_nama_badan` bdn\n" +
                            " ON bdn.`BADAN_ID` = tgh.`ID_NAMA_BADAN`\n" +
                            " INNER JOIN `jenis_pajak` pjk\n" +
                            " ON pjk.`OID_JENIS` = bdn.`KODE_JENIS_WP`\n" +
                            ""+whereClause+" \n"+
                            " \n" +
                            " UNION\n" +
                            "SELECT\n" +
                            " tgh.`NPWPD`,\n" +
                            " tgh.`KODE_ID_ESPTPD`,\n" +
                            " ketetap.`JENIS_KETETAPAN_NAME`,\n" +
                            " 0 AS POTEN,\n" +
                            " 0 AS DPOTEN,\n" +
                            " byr.`TAGIHAN` AS BAYAR,\n" +
                            " rekdenda.`JUMLAH_DENDA` AS DBAYAR,\n" +
                            " 0 AS PIUTANG,\n" +
                            " 0 AS DPIUTANG,\n" +
                            " bdn.`BADAN_ID`,\n" +
                            " bdn.`NAMA_BADAN`,\n" +
                            " pjk.`NAMA`\n" +
                            "FROM\n" +
                            "`view_e_sptpd` tgh\n" +
                            "INNER JOIN `reklame_skpd_main` rekmain\n" +
                            " ON rekmain.`KODE_SKPD` = tgh.`KODE_ID_ESPTPD`\n" +
                            "INNER JOIN `reklame_denda` rekdenda\n" +
                            " ON rekmain.`SKPD_MAIN_ID` = rekdenda.`SKPD_MAIN_ID`\n" +
                            "INNER JOIN `jenis_ketetapan` ketetap\n" +
                            " ON `ketetap`.`JENIS_KETETAPAN_ID` = tgh.`TYPE_LAPORAN`\n" +
                            "INNER JOIN `integrasi_pembayaran_phr_bank` byr\n" +
                            " ON byr.`NO_ID` = tgh.`KODE_ID_ESPTPD`\n" +
                            "INNER JOIN `view_nama_badan` bdn\n" +
                            " ON bdn.`BADAN_ID` = tgh.`ID_NAMA_BADAN`\n" +
                            "INNER JOIN `jenis_pajak` pjk\n" +
                            " ON pjk.`OID_JENIS` = bdn.`KODE_JENIS_WP`\n" +
                            ""+whereClause+" \n"+
                            " ) AS view_e_sptpd GROUP BY BADAN_ID ";
            
//            if (whereClause != null && whereClause.length() > 0) {
//                sql = sql + " WHERE " + whereClause;
//            }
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
                data.put("NPWPD", rs.getString(1));
                data.put("KODESPTPD", rs.getString(2));
                data.put("KETETAPAN", rs.getString(3));
                data.put("POTENSI", rs.getString(4));
                data.put("REALISASI", rs.getString(5));
                data.put("PIUTANG", rs.getString(6));
                data.put("BADANID", rs.getString(7));
                data.put("NAMABADAN", rs.getString(8));
                data.put("PAJAK", rs.getString(9));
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
    
    //list all piutang
    public static Vector listDendaRek(int limitStart, int recordToGet, String whereClause, String order,String wrJthTempo) {
        Vector lists = new Vector();
        DBResultSet dbrs = null;
        String[] jthTempo = wrJthTempo.split(",");
        if(jthTempo[0].equals("4")){
            whereClause += " AND (MONTH("+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_JATUH_TEMPO]+") = "+Integer.valueOf(jthTempo[1])+"";
            whereClause += " AND YEAR("+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_JATUH_TEMPO]+") = "+Integer.valueOf(jthTempo[2])+")";
        }
        try {
            String sql =    ""+
                            "SELECT\n" +
                            " NPWPD,\n" +
                            " KODE_ID_ESPTPD,\n" +
                            " JENIS_KETETAPAN_NAME,\n" +
                            " SUM(DPOTEN)                   AS POTENSI,\n" +
                            " SUM(DBAYAR)                   AS REALISASI,\n" +
                            " SUM(((DPOTEN)-(DBAYAR)))      AS PIUTANG,\n" +
                            " `BADAN_ID`,\n" +
                            " NAMA_BADAN,\n" +
                            " NAMA,\n" +
                            " NOMER_PAJAK,\n" +
                            " JENIS_PERMOHONAN,\n" +
                            " DURASI,\n" +
                            " NAME_REK_PERIODE,\n" +
                            " TANGGAL_MULAI_IJIN,\n" +
                            " TANGGAL_SELESAI_IJIN,\n" +
                            " TGLBAYAR,\n" +
                            " USAHA,\n" +
                            " TAHUN_PAJAK,\n" +
                            " MASA_PAJAK,\n" +
                            " DATE(TGL_INPUT),\n"+
                            " KODE_SKPD_DENDA AS KDDENDA\n"+
                            "FROM (\n" +
                            "SELECT\n" +
                            " tgh.`NPWPD`,\n" +
                            " tgh.`KODE_ID_ESPTPD`,\n" +
                            " ketetap.`JENIS_KETETAPAN_NAME`,\n" +
                            " tgh.`HARUS_DIBAYAR` AS POTEN,\n" +
                            " rekdenda.`JUMLAH_DENDA` AS DPOTEN,\n" +
                            " 0 AS BAYAR,\n" +
                            " 0 AS DBAYAR,\n" +
                            " 0 AS PIUTANG,\n" +
                            " 0 AS DPIUTANG,\n" +
                            " bdn.`BADAN_ID`,\n" +
                            " bdn.`NAMA_BADAN`,\n" +
                            " pjk.`NAMA`,\n" +
                            " rekmain.`NOMER_PAJAK`,\n" +
                            " stus.`JENIS_PERMOHONAN`,\n" +
                            " rekmain.`DURASI`,\n" +
                            " prd.`NAME_REK_PERIODE`,\n" +
                            " rekmain.`TANGGAL_MULAI_IJIN`,\n" +
                            " rekmain.`TANGGAL_SELESAI_IJIN`,\n" +
                            " 0 AS TGLBAYAR,\n" +
                            " ush.`nama` AS USAHA,\n" +
                            " tgh.`TAHUN_PAJAK`,\n" +
                            " tgh.`MASA_PAJAK`,\n" +
                            " tgh.`TGL_INPUT`,\n" +
                            " rekdenda.`KODE_SKPD_DENDA`\n" +
                            "FROM\n" +
                            "`view_e_sptpd` tgh\n" +
                            "INNER JOIN `reklame_skpd_main` rekmain\n" +
                            " ON rekmain.`KODE_SKPD` = tgh.`KODE_ID_ESPTPD`\n" +
                            "INNER JOIN `reklame_denda` rekdenda\n" +
                            " ON rekmain.`SKPD_MAIN_ID` = rekdenda.`SKPD_MAIN_ID`\n" +
                            "INNER JOIN `jenis_ketetapan` ketetap\n" +
                            " ON `ketetap`.`JENIS_KETETAPAN_ID` = tgh.`TYPE_LAPORAN`\n" +
                            "INNER JOIN `view_nama_badan` bdn\n" +
                            " ON bdn.`BADAN_ID` = tgh.`ID_NAMA_BADAN`\n" +
                            "INNER JOIN `jenis_pajak` pjk\n" +
                            " ON pjk.`OID_JENIS` = bdn.`KODE_JENIS_WP`\n" +
                            "INNER JOIN reklame_permohonan stus\n" +
                            "  ON stus.`ID_PERMOHONAN` = rekmain.`JENIS_PERMOHONAN`\n" +
                            "INNER JOIN `reklame_periode` prd\n" +
                            "  ON prd.`REK_PERIODE_ID` = rekmain.`REK_PERIODE_ID`\n" +
                            "INNER JOIN `tb_usaha` ush\n" +
                            "  ON ush.`nomor` = bdn.`KODE_JENIS_USAHA`\n" +
                            " WHERE "+whereClause+" \n"+
                            " \n" +
                            " UNION\n" +
                            "SELECT\n" +
                            " tgh.`NPWPD`,\n" +
                            " tgh.`KODE_ID_ESPTPD`,\n" +
                            " ketetap.`JENIS_KETETAPAN_NAME`,\n" +
                            " 0 AS POTEN,\n" +
                            " 0 AS DPOTEN,\n" +
                            " byr.`TAGIHAN` AS BAYAR,\n" +
                            " rekdenda.`JUMLAH_DENDA` AS DBAYAR,\n" +
                            " 0 AS PIUTANG,\n" +
                            " 0 AS DPIUTANG,\n" +
                            " bdn.`BADAN_ID`,\n" +
                            " bdn.`NAMA_BADAN`,\n" +
                            " pjk.`NAMA`,\n" +
                            " rekmain.`NOMER_PAJAK`,\n" +
                            " stus.`JENIS_PERMOHONAN`,\n" +
                            " rekmain.`DURASI`,\n" +
                            " prd.`NAME_REK_PERIODE`,\n" +
                            "  rekmain.`TANGGAL_MULAI_IJIN`,\n" +
                            " rekmain.`TANGGAL_SELESAI_IJIN`,\n" +
                            " byr.`TGL_TX` AS TGLBAYAR,\n" +
                            " ush.`nama` AS USAHA,\n" +
                            " tgh.`TAHUN_PAJAK`,\n" +
                            " tgh.`MASA_PAJAK`,\n" +
                            " tgh.`TGL_INPUT`,\n" +
                            " rekdenda.`KODE_SKPD_DENDA`\n" +
                            "FROM\n" +
                            "`view_e_sptpd` tgh\n" +
                            "INNER JOIN `reklame_skpd_main` rekmain\n" +
                            " ON rekmain.`KODE_SKPD` = tgh.`KODE_ID_ESPTPD`\n" +
                            "INNER JOIN `reklame_denda` rekdenda\n" +
                            " ON rekmain.`SKPD_MAIN_ID` = rekdenda.`SKPD_MAIN_ID`\n" +
                            "INNER JOIN `jenis_ketetapan` ketetap\n" +
                            " ON `ketetap`.`JENIS_KETETAPAN_ID` = tgh.`TYPE_LAPORAN`\n" +
                            "INNER JOIN `integrasi_pembayaran_phr_bank` byr\n" +
                            " ON byr.`NO_ID` = tgh.`KODE_ID_ESPTPD`\n" +
                            "INNER JOIN `view_nama_badan` bdn\n" +
                            " ON bdn.`BADAN_ID` = tgh.`ID_NAMA_BADAN`\n" +
                            "INNER JOIN `jenis_pajak` pjk\n" +
                            " ON pjk.`OID_JENIS` = bdn.`KODE_JENIS_WP`\n" +
                            "INNER JOIN reklame_permohonan stus\n" +
                            "  ON stus.`ID_PERMOHONAN` = rekmain.`JENIS_PERMOHONAN`\n" +
                            "INNER JOIN `reklame_periode` prd\n" +
                            "  ON prd.`REK_PERIODE_ID` = rekmain.`REK_PERIODE_ID`\n" +
                            "INNER JOIN `tb_usaha` ush\n" +
                            "  ON ush.`nomor` = bdn.`KODE_JENIS_USAHA`\n" +
                            " WHERE "+whereClause+" \n"+
                            " ) AS view_e_sptpd GROUP BY KODE_ID_ESPTPD";
//            if (whereClause != null && whereClause.length() > 0) {
//                sql = sql + " WHERE " + whereClause;
//            }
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
                data.put("NPWPD", rs.getString(1));
                data.put("KDSPTPD", rs.getString(2));
                data.put("KETETAPAN", rs.getString(3));
                data.put("POTENSI", rs.getString(4));
                data.put("REALISASI", rs.getString(5));
                data.put("PIUTANG", rs.getString(6));
                data.put("BADANID", rs.getString(7));
                data.put("NAMABADAN", rs.getString(8));
                data.put("PAJAK", rs.getString(9));
                data.put("NOPAJAK", rs.getString(10));
                data.put("PERMOHONAN", rs.getString(11));
                data.put("DURASI", rs.getString(12));
                data.put("PERIODE", rs.getString(13));
                data.put("MULAIIJIN", rs.getString(14));
                data.put("AKHIRIJIN", rs.getString(15));
                data.put("TGLBAYAR", rs.getString(16));
                data.put("USAHA", rs.getString(17));
                data.put("TAHUN", rs.getString(18));
                data.put("MASSA", rs.getString(19));
                data.put("TGLINPUT", rs.getString(20));
                data.put("KDDENDA", rs.getString(21));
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
    
    //get kode tagihan sudah bayar
    //untuk memebanding kan tagihan yang belum bayar
    public static String gOidSdhBayar(String pajak,String tglawal,String tglakhir,String tahun,String typeSearch,String jthBulan,String jthTahun){
        String kdtagihan = "";
        String wrJthTempo = "";
        String whereClause = " 1=1 ";
        if(!tglawal.equals("0") && !tglakhir.equals("0") && typeSearch.equals("1")){
            whereClause += " AND "+PstESPTPD.TBL_ESPTPD+".`TGL_INPUT` BETWEEN '"+tglawal+"' AND '"+tglakhir+" 23:59:59' "; 
        }if(tahun != "" && typeSearch.equals("3")){
            whereClause += " And "+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_TAHUN_PAJAK]+"="+tahun;
        }if(pajak != ""){
            whereClause +=" And "+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_PAJAK]+"="+pajak;
        }if(!typeSearch.equals("") && !jthBulan.equals("") && !jthTahun.equals("")){
            wrJthTempo = typeSearch+","+jthBulan+","+jthTahun;
        }
        Vector gSdhBayar = PstViewSudahBayar.listAllSudahBayar(0, 0, whereClause, "", wrJthTempo);
        if (gSdhBayar.size()>0) {
            for (int i = 0; i <=gSdhBayar.size()-1; i++) {
                HashMap<String,String> data = (HashMap) gSdhBayar.get(i);
                if(i == gSdhBayar.size()-1){
                    kdtagihan +=data.get("KODEESPTPD")+"";
                }else{
                    kdtagihan +=data.get("KODEESPTPD")+",";
                }
            }
        }else{
            kdtagihan += "0";
        }
        return kdtagihan;
    }
}
