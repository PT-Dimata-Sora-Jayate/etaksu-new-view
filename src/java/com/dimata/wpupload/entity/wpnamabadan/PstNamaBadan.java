/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.dimata.wpupload.entity.wpnamabadan;

import com.dimata.abt_pdam.entity.jenisPajak.PstJenisPajak;
import com.dimata.common.entity.location.PstKecamatan;
import com.dimata.dtaxintegration.entity.payment.PstPaymentPhrforOpenPhr;
import com.dimata.harisma.entity.masterdata.PstKabupaten;
import com.dimata.harisma.entity.masterdata.PstKelurahan;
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
import com.dimata.wpupload.entity.banjar.PstBanjar;
import com.dimata.wpupload.entity.esptpd.CountBunga;
import com.dimata.wpupload.entity.esptpd.PstESPTPD;
import com.dimata.wpupload.entity.wpuser.PstAppUserWP;
import java.sql.ResultSet;
import java.util.HashMap;
import java.util.Vector;
import org.json.JSONArray;
import org.json.JSONObject;

/**
 *
 * @author Ardiadi
 */
public class PstNamaBadan extends DBHandler implements I_DBInterface, I_DBType, I_PersintentExc, I_Language {

    public static final String TBL_NAMABADAN = AppSetting.NAMA_VIEW_BADAN;//view_nama_badan
    public static final int FLD_NPWPD = 0;
    public static final int FLD_NAMA = 1;
    public static final int FLD_ALAMAT = 2;
    public static final int FLD_RT = 3;
    public static final int FLD_RW = 4;
    public static final int FLD_KELURAHAN = 5;
    public static final int FLD_KECAMATAN = 6;
    public static final int FLD_KABUPATEN = 7;
    public static final int FLD_NAMA_BADAN = 8;
    public static final int FLD_JENIS_USAHA = 9;
    public static final int FLD_ALAMAT_USAHA = 10;
    public static final int FLD_KODE_JENIS_USAHA = 11;
    public static final int FLD_KODE_JENIS_WP = 12;
    public static final int FLD_SUBJENIS_WP = 13;
    public static final int FLD_KD_LOKASI = 14;
    public static final int FLD_TARIF = 15;
    public static final int FLD_NO_TLP = 16;
    public static final int FLD_BADAN_ID = 17;
    public static final int FLD_PARENT_ID = 18;
    public static final int FLD_TAHUN_DAFTAR = 19;
    public static final int FLD_NO_IJIN = 20;
    public static final int FLD_TAHUN_BEROPERASI = 21;
    public static final int FLD_STATUS_USAHA = 22;
    public static final int FLD_KETERANGAN = 23;
    public static final int FLD_NO_IDENTITAS = 24;
    public static final int FLD_EMAIL = 25;
    public static final int FLD_CREATE_DATA = 26;
    public static final int FLD_ABT_JENIS_ID = 27;
    public static final int FLD_REG_STATUS = 28;
    
    //ADD 2017132
    public static final int FLD_BANJAR = 29;
    public static final int FLD_TMT = 30;

    public static final int FLD_JABATAN = 31;
    
    public static String[] fieldNames = {
        "NPWPD",
        "NAMA",
        "ALAMAT",
        "RT",
        "RW",
        "KELURAHAN",
        "KECAMATAN",
        "KABUPATEN",
        "NAMA_BADAN",
        "JENIS_USAHA",
        "ALAMAT_USAHA",
        "KODE_JENIS_USAHA",
        "KODE_JENIS_WP",
        "SUBJENIS_WP",
        "KD_LOKASI",
        "TARIF",
        "NO_TELPON",
        "BADAN_ID",
        "PARENT_ID",
        "TAHUN_DAFTAR",
        "NO_IJIN",
        "TAHUN_BEROPERASI",
        "STATUS_USAHA",
        "KETERANGAN",
        "NO_IDENTITAS",
        "EMAIL",
        "CREATE_DATE",
        "ABT_JENIS_ID",
        "REG_STATUS",
        
        //ADD BY 2017132
        "BANJAR",
        "TMT",
        "JABATAN"
    };

    public static int[] fieldTypes = {
        TYPE_STRING,
        TYPE_STRING,
        TYPE_STRING,
        TYPE_STRING,
        TYPE_STRING,
        TYPE_STRING,
        TYPE_STRING,
        TYPE_STRING,
        TYPE_STRING,
        TYPE_STRING,
        TYPE_STRING,
        TYPE_STRING,
        TYPE_STRING,
        TYPE_STRING,
        TYPE_STRING,
        TYPE_FLOAT,
        TYPE_STRING,
        TYPE_LONG + TYPE_PK + TYPE_ID,
        TYPE_LONG,
        TYPE_STRING,
        TYPE_STRING,
        TYPE_STRING,
        TYPE_INT,
        TYPE_STRING,
        TYPE_STRING,
        TYPE_STRING,
        TYPE_DATE,
        TYPE_LONG,
        TYPE_INT,
        
        // ADD 2017132
        TYPE_STRING,
        TYPE_STRING,
        TYPE_STRING
    };

    public PstNamaBadan() {
    }

    public PstNamaBadan(int i) throws DBException {
        super(new PstNamaBadan());
    }

    public PstNamaBadan(String sOid) throws DBException {
        super(new PstNamaBadan(0));
        if (!locate(sOid)) {
            throw new DBException(this, DBException.RECORD_NOT_FOUND);
        } else {
            return;
        }
    }

    public PstNamaBadan(long lOid) throws DBException {
        super(new PstNamaBadan(0));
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
        return TBL_NAMABADAN;
    }

    public String[] getFieldNames() {
        return fieldNames;
    }

    public int[] getFieldTypes() {
        return fieldTypes;
    }

    public String getPersistentName() {
        return new PstNamaBadan().getClass().getName();
    }

    public static NamaBadan fetchExc(long oid) throws DBException {
        try {
            NamaBadan entNamaBadan = new NamaBadan();
            PstNamaBadan pstNamaBadan = new PstNamaBadan(oid);
            entNamaBadan.setNbNPWPD(pstNamaBadan.getString(FLD_NPWPD));
            entNamaBadan.setNbNama(pstNamaBadan.getString(FLD_NAMA));
            entNamaBadan.setNbAlamat(pstNamaBadan.getString(FLD_ALAMAT));
            entNamaBadan.setNbRT(pstNamaBadan.getString(FLD_RT));
            entNamaBadan.setNbRW(pstNamaBadan.getString(FLD_RW));
            entNamaBadan.setNbKelurahan(pstNamaBadan.getString(FLD_KELURAHAN));
            entNamaBadan.setNbKecamatan(pstNamaBadan.getString(FLD_KECAMATAN));
            entNamaBadan.setNbKabupaten(pstNamaBadan.getString(FLD_KABUPATEN));
            entNamaBadan.setNbNamaBadan(pstNamaBadan.getString(FLD_NAMA_BADAN));
            entNamaBadan.setNbJenisUsaha(pstNamaBadan.getString(FLD_JENIS_USAHA));
            entNamaBadan.setNbAlamatUsaha(pstNamaBadan.getString(FLD_ALAMAT_USAHA));
            entNamaBadan.setNbKDJenisUsaha(pstNamaBadan.getString(FLD_KODE_JENIS_USAHA));
            entNamaBadan.setNbKDJenisWP(pstNamaBadan.getString(FLD_KODE_JENIS_WP));
            entNamaBadan.setNbSubjenisWP(pstNamaBadan.getString(FLD_SUBJENIS_WP));
            entNamaBadan.setNbKDLokasi(pstNamaBadan.getString(FLD_KD_LOKASI));
            entNamaBadan.setNbTarif(pstNamaBadan.getdouble(FLD_TARIF));
            entNamaBadan.setnNoTelepon(pstNamaBadan.getString(FLD_NO_TLP));
            entNamaBadan.setParentId(pstNamaBadan.getlong(FLD_PARENT_ID));
            entNamaBadan.setTahunDaftar(pstNamaBadan.getString(FLD_TAHUN_DAFTAR));
            entNamaBadan.setNoIjin(pstNamaBadan.getString(FLD_NO_IJIN));
            entNamaBadan.setTahunBeroperasi(pstNamaBadan.getString(FLD_TAHUN_BEROPERASI));
            entNamaBadan.setStatusUsaha(pstNamaBadan.getInt(FLD_STATUS_USAHA));
            entNamaBadan.setKeterangan(pstNamaBadan.getString(FLD_KETERANGAN));
            entNamaBadan.setNoIdentitas(pstNamaBadan.getString(FLD_NO_IDENTITAS));
            entNamaBadan.setNemail(pstNamaBadan.getString(FLD_EMAIL));
            entNamaBadan.setCreateDate(pstNamaBadan.getDate(FLD_CREATE_DATA));
            entNamaBadan.setAbtJenisId(pstNamaBadan.getlong(FLD_ABT_JENIS_ID));
            entNamaBadan.setBanjar(pstNamaBadan.getString(FLD_BANJAR));
            entNamaBadan.setTmt(pstNamaBadan.getString(FLD_TMT));
            entNamaBadan.setOID(oid);
            return entNamaBadan;
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstNamaBadan(0), DBException.UNKNOWN);
        }
    }

    public long fetchExc(Entity entity) throws Exception {
        NamaBadan entNamaBadan = fetchExc(entity.getOID());
        entity = (Entity) entNamaBadan;
        return entNamaBadan.getOID();
    }

    public static synchronized long updateExc(NamaBadan entNamaBadan,String typein) throws DBException {
        try {
            if (entNamaBadan.getOID() != 0) {
                PstNamaBadan pstNamaBadan = new PstNamaBadan(entNamaBadan.getOID());
                if(typein.equals("WajipPajak")){
                    pstNamaBadan.setString(FLD_NAMA, entNamaBadan.getNbNama());
                    pstNamaBadan.setString(FLD_ALAMAT, entNamaBadan.getNbAlamat());
                    pstNamaBadan.setString(FLD_NAMA_BADAN, entNamaBadan.getNbNamaBadan());
                    pstNamaBadan.setString(FLD_ALAMAT_USAHA, entNamaBadan.getNbAlamatUsaha());
                    //pstNamaBadan.setLong(FLD_PARENT_ID, entNamaBadan.getParentId());
                }
                if(typein.equals("NamaBadan")){
                    pstNamaBadan.setString(FLD_NAMA, entNamaBadan.getNbNama());
                    pstNamaBadan.setString(FLD_ALAMAT, entNamaBadan.getNbAlamat());
                    pstNamaBadan.setString(FLD_NAMA_BADAN, entNamaBadan.getNbNamaBadan());
                    pstNamaBadan.setString(FLD_ALAMAT_USAHA, entNamaBadan.getNbAlamatUsaha());
                    //pstNamaBadan.setLong(FLD_PARENT_ID, parentid);
                }
                pstNamaBadan.setString(FLD_NPWPD, entNamaBadan.getNbNPWPD());
                //pstNamaBadan.setString(FLD_NAMA, entNamaBadan.getNbNama());
                //pstNamaBadan.setString(FLD_ALAMAT, entNamaBadan.getNbAlamat());
                pstNamaBadan.setString(FLD_RT, entNamaBadan.getNbRT());
                pstNamaBadan.setString(FLD_RW, entNamaBadan.getNbRW());
                pstNamaBadan.setString(FLD_KELURAHAN, entNamaBadan.getNbKelurahan());
                pstNamaBadan.setString(FLD_KECAMATAN, entNamaBadan.getNbKecamatan());
                pstNamaBadan.setString(FLD_KABUPATEN, entNamaBadan.getNbKabupaten());
                //pstNamaBadan.setString(FLD_NAMA_BADAN, entNamaBadan.getNbNamaBadan());
                pstNamaBadan.setString(FLD_JENIS_USAHA, entNamaBadan.getNbJenisUsaha());
                //pstNamaBadan.setString(FLD_ALAMAT_USAHA, entNamaBadan.getNbAlamatUsaha());
                pstNamaBadan.setString(FLD_KODE_JENIS_USAHA, entNamaBadan.getNbKDJenisUsaha());
                pstNamaBadan.setString(FLD_KODE_JENIS_WP, entNamaBadan.getNbKDJenisWP());
                pstNamaBadan.setString(FLD_SUBJENIS_WP, entNamaBadan.getNbSubjenisWP());
                pstNamaBadan.setString(FLD_KD_LOKASI, entNamaBadan.getNbKDLokasi());
                pstNamaBadan.setDouble(FLD_TARIF, entNamaBadan.getNbTarif());
                pstNamaBadan.setString(FLD_NO_TLP, entNamaBadan.getnNoTelepon());
                //pstNamaBadan.setLong(FLD_PARENT_ID, entNamaBadan.getParentId());
                pstNamaBadan.setString(FLD_TAHUN_DAFTAR, entNamaBadan.getTahunDaftar());
                pstNamaBadan.setString(FLD_NO_IJIN, entNamaBadan.getNoIjin());
                pstNamaBadan.setString(FLD_TAHUN_BEROPERASI, entNamaBadan.getTahunBeroperasi());
                pstNamaBadan.setInt(FLD_STATUS_USAHA, entNamaBadan.getStatusUsaha());
                pstNamaBadan.setString(FLD_KETERANGAN, entNamaBadan.getKeterangan());
                pstNamaBadan.setString(FLD_NO_IDENTITAS, entNamaBadan.getNoIdentitas());
                pstNamaBadan.setString(FLD_EMAIL, entNamaBadan.getNemail());
                pstNamaBadan.setLong(FLD_ABT_JENIS_ID, entNamaBadan.getAbtJenisId());
                pstNamaBadan.setInt(FLD_REG_STATUS, entNamaBadan.getRegStatus());
                
                //add 2017132
                pstNamaBadan.setDate(FLD_CREATE_DATA, entNamaBadan.getCreateDate());
                pstNamaBadan.setString(FLD_BANJAR, entNamaBadan.getBanjar());
                if(entNamaBadan.getTmt().equals("")){
                    pstNamaBadan.setString(FLD_TMT, null);
                }else{
                    pstNamaBadan.setString(FLD_TMT, entNamaBadan.getTmt());
                }
                pstNamaBadan.setString(FLD_JABATAN, entNamaBadan.getJabatan());
                pstNamaBadan.update();
                
                return entNamaBadan.getOID();
            }
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstNamaBadan(0), DBException.UNKNOWN);
        }
        return 0;
    }
    
    public static synchronized long updateExcRegStatus(NamaBadan entNamaBadan,long dataOid) throws DBException {
        try {
            if (dataOid != 0) {
                PstNamaBadan pstNamaBadan = new PstNamaBadan(dataOid);
                pstNamaBadan.setInt(FLD_REG_STATUS, entNamaBadan.getRegStatus());
                pstNamaBadan.update();
                
                return dataOid;
            }
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstNamaBadan(0), DBException.UNKNOWN);
        }
        return 0;
    }

    public long updateExc(Entity entity) throws Exception {
        return updateExc((NamaBadan) entity);
    }

    public static synchronized long deleteExc(long oid) throws DBException {
        try {
            PstNamaBadan pstNamaBadan = new PstNamaBadan(oid);
            pstNamaBadan.delete();
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstNamaBadan(0), DBException.UNKNOWN);
        }
        return oid;
    }

    public long deleteExc(Entity entity) throws Exception {
        if (entity == null) {
            throw new DBException(this, DBException.RECORD_NOT_FOUND);
        }
        return deleteExc(entity.getOID());
    }
        public static synchronized long insertExc(NamaBadan entNamaBadan,String username,String userid,String typein,long parentid) throws DBException {
        try {
            PstNamaBadan pstNamaBadan = new PstNamaBadan(0);
            if(typein.equals("WajipPajak")){
                pstNamaBadan.setString(FLD_NAMA, entNamaBadan.getNbNama());
                pstNamaBadan.setString(FLD_ALAMAT, entNamaBadan.getNbAlamat());
                pstNamaBadan.setString(FLD_ALAMAT_USAHA, entNamaBadan.getNbAlamatUsaha());
                pstNamaBadan.setLong(FLD_PARENT_ID, entNamaBadan.getParentId());
            }
            if(typein.equals("NamaBadan")){
                pstNamaBadan.setString(FLD_NAMA, entNamaBadan.getNbNama());
                pstNamaBadan.setString(FLD_NAMA_BADAN, entNamaBadan.getNbNamaBadan());
                pstNamaBadan.setString(FLD_ALAMAT_USAHA, entNamaBadan.getNbAlamatUsaha());
                pstNamaBadan.setString(FLD_ALAMAT, entNamaBadan.getNbAlamat());
                pstNamaBadan.setLong(FLD_PARENT_ID, parentid);
            }
            pstNamaBadan.setString(FLD_NPWPD, entNamaBadan.getNbNPWPD());
            //pstNamaBadan.setString(FLD_NAMA, entNamaBadan.getNbNama());
            //pstNamaBadan.setString(FLD_ALAMAT, entNamaBadan.getNbAlamat());
            pstNamaBadan.setString(FLD_RT, entNamaBadan.getNbRT());
            pstNamaBadan.setString(FLD_RW, entNamaBadan.getNbRW());
            pstNamaBadan.setString(FLD_KELURAHAN, entNamaBadan.getNbKelurahan());
            pstNamaBadan.setString(FLD_KECAMATAN, entNamaBadan.getNbKecamatan());
            pstNamaBadan.setString(FLD_KABUPATEN, entNamaBadan.getNbKabupaten());
            //pstNamaBadan.setString(FLD_NAMA_BADAN, entNamaBadan.getNbNamaBadan());
            pstNamaBadan.setString(FLD_JENIS_USAHA, entNamaBadan.getNbKDJenisUsaha());
            //pstNamaBadan.setString(FLD_ALAMAT_USAHA, entNamaBadan.getNbAlamatUsaha());
            pstNamaBadan.setString(FLD_KODE_JENIS_USAHA, entNamaBadan.getNbKDJenisUsaha());
            pstNamaBadan.setString(FLD_KODE_JENIS_WP, entNamaBadan.getNbKDJenisWP());
            pstNamaBadan.setString(FLD_SUBJENIS_WP, entNamaBadan.getNbSubjenisWP());
            pstNamaBadan.setString(FLD_KD_LOKASI, entNamaBadan.getNbKDLokasi());
            pstNamaBadan.setDouble(FLD_TARIF, entNamaBadan.getNbTarif());
            pstNamaBadan.setString(FLD_NO_TLP, entNamaBadan.getnNoTelepon());
            //pstNamaBadan.setLong(FLD_PARENT_ID, entNamaBadan.getParentId());
            //pstNamaBadan.setString(FLD_TAHUN_DAFTAR, entNamaBadan.getTahunDaftar());
            pstNamaBadan.setString(FLD_NO_IJIN, entNamaBadan.getNoIjin());
            pstNamaBadan.setString(FLD_TAHUN_BEROPERASI, entNamaBadan.getTahunBeroperasi());
            pstNamaBadan.setInt(FLD_STATUS_USAHA, entNamaBadan.getStatusUsaha());
            pstNamaBadan.setString(FLD_KETERANGAN, entNamaBadan.getKeterangan());
            pstNamaBadan.setString(FLD_NO_IDENTITAS, entNamaBadan.getNoIdentitas());
            pstNamaBadan.setString(FLD_EMAIL, entNamaBadan.getNemail());
            pstNamaBadan.setDate(FLD_CREATE_DATA, entNamaBadan.getCreateDate());
            pstNamaBadan.setLong(FLD_ABT_JENIS_ID, entNamaBadan.getAbtJenisId());
            pstNamaBadan.setInt(FLD_REG_STATUS, entNamaBadan.getRegStatus());
            
            //add 2017132
            pstNamaBadan.setString(FLD_BANJAR, entNamaBadan.getBanjar());
            pstNamaBadan.setString(FLD_TMT, entNamaBadan.getTmt());
            
            pstNamaBadan.setString(FLD_JABATAN, entNamaBadan.getJabatan());
            pstNamaBadan.insert();
            entNamaBadan.setOID(pstNamaBadan.getlong(FLD_BADAN_ID));
            
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstNamaBadan(0), DBException.UNKNOWN);
        }
        return entNamaBadan.getOID();
    }
    
//    public static synchronized long insertvewuser(NamaBadan entNamaBadan,String username,String userid,String typein) throws DBException {
//        try {
//                PstNamaBadan pstNamaBadan = new PstNamaBadan(0);
//                
//                pstNamaBadan.setString(FLD_NPWPD, entNamaBadan.getNbNPWPD());
//                pstNamaBadan.setString(FLD_NAMA, entNamaBadan.getNbNama());
//                pstNamaBadan.setString(FLD_ALAMAT, entNamaBadan.getNbAlamat());
//                pstNamaBadan.setString(FLD_RT, "-");
//                pstNamaBadan.setString(FLD_RW, "-");
//                pstNamaBadan.setString(FLD_KELURAHAN, entNamaBadan.getNbKelurahan());
//                pstNamaBadan.setString(FLD_KECAMATAN, entNamaBadan.getNbKecamatan());
//                pstNamaBadan.setString(FLD_KABUPATEN, entNamaBadan.getNbKabupaten());
//                pstNamaBadan.setString(FLD_NAMA_BADAN, "-");
//                pstNamaBadan.setString(FLD_JENIS_USAHA, "-");
//                pstNamaBadan.setString(FLD_ALAMAT_USAHA, "-");
//                pstNamaBadan.setString(FLD_KODE_JENIS_USAHA, "-");
//                pstNamaBadan.setString(FLD_KODE_JENIS_WP, "-");
//                pstNamaBadan.setString(FLD_SUBJENIS_WP, "-");
//                pstNamaBadan.setString(FLD_KD_LOKASI, "-");
//                pstNamaBadan.setDouble(FLD_TARIF, 0.0);
//                pstNamaBadan.setString(FLD_NO_TLP, entNamaBadan.getnNoTelepon());
//                pstNamaBadan.setLong(FLD_PARENT_ID, 0);
//                pstNamaBadan.setString(FLD_TAHUN_DAFTAR, "-");
//                pstNamaBadan.setString(FLD_NO_IJIN, "-");
//                pstNamaBadan.setString(FLD_TAHUN_BEROPERASI, "-");
//                pstNamaBadan.setInt(FLD_STATUS_USAHA, 0);
//                pstNamaBadan.setString(FLD_KETERANGAN, "-");
//                pstNamaBadan.setString(FLD_NO_IDENTITAS, entNamaBadan.getNoIdentitas());
//                pstNamaBadan.setString(FLD_EMAIL, "-");
//                
//                entNamaBadan.setOID(pstNamaBadan.getLong(FLD_BADAN_ID));
//            
//            pstNamaBadan.insert();
//            
//        } catch (DBException dbe) {
//            throw dbe;
//        } catch (Exception e) {
//            throw new DBException(new PstNamaBadan(0), DBException.UNKNOWN);
//        }
//        return entNamaBadan.getOID();
//    }

    public long insertExc(Entity entity) throws Exception {
        return insertExc((NamaBadan) entity);
    }

    public static void resultToObject(ResultSet rs, NamaBadan entNamaBadan) {
        try {
            entNamaBadan.setOID(rs.getLong(PstNamaBadan.fieldNames[PstNamaBadan.FLD_BADAN_ID]));
            entNamaBadan.setNbNPWPD(rs.getString(PstNamaBadan.fieldNames[PstNamaBadan.FLD_NPWPD]));
            entNamaBadan.setNbNama(rs.getString(PstNamaBadan.fieldNames[PstNamaBadan.FLD_NAMA]));
            entNamaBadan.setNbAlamat(rs.getString(PstNamaBadan.fieldNames[PstNamaBadan.FLD_ALAMAT]));
            entNamaBadan.setNbRT(rs.getString(PstNamaBadan.fieldNames[PstNamaBadan.FLD_RT]));
            entNamaBadan.setNbRW(rs.getString(PstNamaBadan.fieldNames[PstNamaBadan.FLD_RW]));
            entNamaBadan.setNbKelurahan(rs.getString(PstNamaBadan.fieldNames[PstNamaBadan.FLD_KELURAHAN]));
            entNamaBadan.setNbKecamatan(rs.getString(PstNamaBadan.fieldNames[PstNamaBadan.FLD_KECAMATAN]));
            entNamaBadan.setNbKabupaten(rs.getString(PstNamaBadan.fieldNames[PstNamaBadan.FLD_KABUPATEN]));
            entNamaBadan.setNbNamaBadan(rs.getString(PstNamaBadan.fieldNames[PstNamaBadan.FLD_NAMA_BADAN]));
            entNamaBadan.setNbJenisUsaha(rs.getString(PstNamaBadan.fieldNames[PstNamaBadan.FLD_JENIS_USAHA]));
            entNamaBadan.setNbAlamatUsaha(rs.getString(PstNamaBadan.fieldNames[PstNamaBadan.FLD_ALAMAT_USAHA]));
            entNamaBadan.setNbKDJenisUsaha(rs.getString(PstNamaBadan.fieldNames[PstNamaBadan.FLD_KODE_JENIS_USAHA]));
            entNamaBadan.setNbKDJenisWP(rs.getString(PstNamaBadan.fieldNames[PstNamaBadan.FLD_KODE_JENIS_WP]));
            entNamaBadan.setNbSubjenisWP(rs.getString(PstNamaBadan.fieldNames[PstNamaBadan.FLD_SUBJENIS_WP]));
            entNamaBadan.setNbKDLokasi(rs.getString(PstNamaBadan.fieldNames[PstNamaBadan.FLD_KD_LOKASI]));
            entNamaBadan.setNbTarif(rs.getDouble(PstNamaBadan.fieldNames[PstNamaBadan.FLD_TARIF]));
            entNamaBadan.setnNoTelepon(rs.getString(PstNamaBadan.fieldNames[PstNamaBadan.FLD_NO_TLP]));
            entNamaBadan.setParentId(rs.getLong(PstNamaBadan.fieldNames[PstNamaBadan.FLD_PARENT_ID]));
            entNamaBadan.setTahunDaftar(rs.getString(PstNamaBadan.fieldNames[PstNamaBadan.FLD_TAHUN_DAFTAR]));
            entNamaBadan.setNoIjin(rs.getString(PstNamaBadan.fieldNames[PstNamaBadan.FLD_NO_IJIN]));
            entNamaBadan.setTahunBeroperasi(rs.getString(PstNamaBadan.fieldNames[PstNamaBadan.FLD_TAHUN_BEROPERASI]));
            entNamaBadan.setStatusUsaha(rs.getInt(PstNamaBadan.fieldNames[PstNamaBadan.FLD_STATUS_USAHA]));
            entNamaBadan.setKeterangan(rs.getString(PstNamaBadan.fieldNames[PstNamaBadan.FLD_KETERANGAN]));
            entNamaBadan.setNoIdentitas(rs.getString(PstNamaBadan.fieldNames[PstNamaBadan.FLD_NO_IDENTITAS]));
            entNamaBadan.setNemail(rs.getString(PstNamaBadan.fieldNames[PstNamaBadan.FLD_EMAIL]));
            entNamaBadan.setAbtJenisId(rs.getLong(PstNamaBadan.fieldNames[PstNamaBadan.FLD_ABT_JENIS_ID]));
            entNamaBadan.setRegStatus(rs.getInt(PstNamaBadan.fieldNames[PstNamaBadan.FLD_REG_STATUS]));
            entNamaBadan.setCreateDate(rs.getDate(PstNamaBadan.fieldNames[PstNamaBadan.FLD_CREATE_DATA]));
            entNamaBadan.setTmt(rs.getString(PstNamaBadan.fieldNames[PstNamaBadan.FLD_TMT]));
            entNamaBadan.setJabatan(rs.getString(PstNamaBadan.fieldNames[PstNamaBadan.FLD_JABATAN]));
        } catch (Exception e) {
        }
    }

    public static void resultToObjectJoin(ResultSet rs, NamaBadan entNamaBadan) {
        try {
            entNamaBadan.setNbNPWPD(rs.getString(PstNamaBadan.fieldNames[PstNamaBadan.FLD_NPWPD]));
            entNamaBadan.setNbNama(rs.getString(PstNamaBadan.fieldNames[PstNamaBadan.FLD_NAMA]));
            entNamaBadan.setNbAlamat(rs.getString(PstNamaBadan.fieldNames[PstNamaBadan.FLD_ALAMAT]));
            entNamaBadan.setNbKelurahan(rs.getString(PstNamaBadan.fieldNames[PstNamaBadan.FLD_KELURAHAN]));
            entNamaBadan.setNbKecamatan(rs.getString(PstNamaBadan.fieldNames[PstNamaBadan.FLD_KECAMATAN]));
            entNamaBadan.setNbKabupaten(rs.getString(PstNamaBadan.fieldNames[PstNamaBadan.FLD_KABUPATEN]));
            entNamaBadan.setNbNamaBadan(rs.getString(PstNamaBadan.fieldNames[PstNamaBadan.FLD_NAMA_BADAN]));
            entNamaBadan.setNbTarif(rs.getDouble(PstNamaBadan.fieldNames[PstNamaBadan.FLD_TARIF]));
            entNamaBadan.setNbKDJenisUsaha(rs.getString(PstNamaBadan.fieldNames[PstNamaBadan.FLD_KODE_JENIS_USAHA]));
            entNamaBadan.setNbJenisUsaha(rs.getString(PstNamaBadan.fieldNames[PstNamaBadan.FLD_JENIS_USAHA]));
            entNamaBadan.setNbKDJenisWP(rs.getString(PstNamaBadan.fieldNames[PstNamaBadan.FLD_KODE_JENIS_WP]));
            entNamaBadan.setNbSubjenisWP(rs.getString(PstNamaBadan.fieldNames[PstNamaBadan.FLD_SUBJENIS_WP]));
            entNamaBadan.setNbUserId(rs.getString(PstAppUserWP.fieldNames[PstAppUserWP.FLD_USER_ID]));
            entNamaBadan.setNbNip(rs.getString(PstAppUserWP.fieldNames[PstAppUserWP.FLD_NIP]));
            entNamaBadan.setnUserName(rs.getString(PstAppUserWP.fieldNames[PstAppUserWP.FLD_USER_NAMA]));
            entNamaBadan.setNoSubRekening(rs.getString("NO_SUBREKENING"));
            entNamaBadan.setNamaJenisWP(rs.getString("JENIS_WP"));
            entNamaBadan.setKdLokasi(rs.getString("KODE_LOKASI"));
            entNamaBadan.setNemail(rs.getString("EMAIL"));
            entNamaBadan.setOID(rs.getLong(PstNamaBadan.fieldNames[PstNamaBadan.FLD_BADAN_ID]));

        } catch (Exception e) {
        }
    }
    
    public static void rtoBunga(ResultSet rs, NamaBadan entNamaBadan) {
        try {
            entNamaBadan.setNbNPWPD(rs.getString(PstNamaBadan.fieldNames[PstNamaBadan.FLD_NPWPD]));
            entNamaBadan.setNbNamaBadan(rs.getString(PstNamaBadan.fieldNames[PstNamaBadan.FLD_NAMA_BADAN]));
            entNamaBadan.setNbAlamatUsaha(rs.getString(PstNamaBadan.fieldNames[PstNamaBadan.FLD_ALAMAT_USAHA]));
            entNamaBadan.setNbKDJenisUsaha(rs.getString(PstNamaBadan.fieldNames[PstNamaBadan.FLD_KODE_JENIS_USAHA]));
        } catch (Exception e) {
        }
    }
    
    public static void setoidin(ResultSet rs, NamaBadan entNamaBadan) {
        try {
            entNamaBadan.setOID(rs.getLong(PstNamaBadan.fieldNames[PstNamaBadan.FLD_BADAN_ID]));
        } catch (Exception e) {
        }
    }
    
    public static void resultToObjectJoinSpt(ResultSet rs, NamaBadan entNamaBadan) {
        try {
            entNamaBadan.setOID(rs.getLong(PstNamaBadan.fieldNames[PstNamaBadan.FLD_BADAN_ID]));
            entNamaBadan.setNbNPWPD(rs.getString(PstNamaBadan.fieldNames[PstNamaBadan.FLD_NPWPD]));
            entNamaBadan.setNbNama(rs.getString(PstNamaBadan.fieldNames[PstNamaBadan.FLD_NAMA]));
            entNamaBadan.setNbAlamat(rs.getString(PstNamaBadan.fieldNames[PstNamaBadan.FLD_ALAMAT]));
            entNamaBadan.setNbAlamatUsaha(rs.getString(PstNamaBadan.fieldNames[PstNamaBadan.FLD_ALAMAT_USAHA]));
            entNamaBadan.setNbKelurahan(rs.getString(PstNamaBadan.fieldNames[PstNamaBadan.FLD_KELURAHAN]));
            entNamaBadan.setNbKecamatan(rs.getString(PstNamaBadan.fieldNames[PstNamaBadan.FLD_KECAMATAN]));
            entNamaBadan.setNbKabupaten(rs.getString(PstNamaBadan.fieldNames[PstNamaBadan.FLD_KABUPATEN]));
            entNamaBadan.setNbNamaBadan(rs.getString(PstNamaBadan.fieldNames[PstNamaBadan.FLD_NAMA_BADAN]));
            entNamaBadan.setNbTarif(rs.getDouble(PstNamaBadan.fieldNames[PstNamaBadan.FLD_TARIF]));
            entNamaBadan.setNbKDJenisUsaha(rs.getString(PstNamaBadan.fieldNames[PstNamaBadan.FLD_KODE_JENIS_USAHA]));
            entNamaBadan.setNbJenisUsaha(rs.getString(PstNamaBadan.fieldNames[PstNamaBadan.FLD_JENIS_USAHA]));
            entNamaBadan.setNbKDJenisWP(rs.getString(PstNamaBadan.fieldNames[PstNamaBadan.FLD_KODE_JENIS_WP]));
            entNamaBadan.setNbSubjenisWP(rs.getString(PstNamaBadan.fieldNames[PstNamaBadan.FLD_SUBJENIS_WP]));
            entNamaBadan.setNbUserId(rs.getString(PstAppUserWP.fieldNames[PstAppUserWP.FLD_USER_ID]));
            entNamaBadan.setNbNip(rs.getString(PstAppUserWP.fieldNames[PstAppUserWP.FLD_NIP]));
            entNamaBadan.setnUserName(rs.getString(PstAppUserWP.fieldNames[PstAppUserWP.FLD_USER_NAMA]));
            entNamaBadan.setnNoTelepon(rs.getString(PstNamaBadan.fieldNames[PstNamaBadan.FLD_NO_TLP]));
            entNamaBadan.setParentId(rs.getLong(PstNamaBadan.fieldNames[PstNamaBadan.FLD_PARENT_ID]));
            entNamaBadan.setKeterangan(rs.getString(PstNamaBadan.fieldNames[PstNamaBadan.FLD_KETERANGAN]));
            entNamaBadan.setCreateDate(rs.getDate(PstNamaBadan.fieldNames[PstNamaBadan.FLD_CREATE_DATA]));
            entNamaBadan.setJabatan(rs.getString(PstNamaBadan.fieldNames[PstNamaBadan.FLD_JABATAN]));
        } catch (Exception e) {
        }
    }

    public static Vector listAll() {
        return list(0, 500, "", "");
    }

    /**
     * list nama wp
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
            String sql = "SELECT * FROM " + TBL_NAMABADAN;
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
                NamaBadan entNamaBadan = new NamaBadan();
                resultToObject(rs, entNamaBadan);
                lists.add(entNamaBadan);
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
    
    //14032020 2017132
    public static Vector listPrinWp(int limitStart, int recordToGet, String whereClause, String order) {
        Vector lists = new Vector();
        DBResultSet dbrs = null;
        try {
            String sql = "SELECT\n" +
            "`"+TBL_NAMABADAN+"`.`"+fieldNames[FLD_NPWPD]+"`,\n" +
            "(SELECT `"+PstJenisPajak.fieldNames[PstJenisPajak.FLD_NAMA]+"`\n" +
            "	FROM `"+PstJenisPajak.TBL_JENIS_PAJAK+"`\n" +
            "	WHERE `"+PstJenisPajak.TBL_JENIS_PAJAK+"`.`"+PstJenisPajak.fieldNames[PstJenisPajak.FLD_OID_JENIS]+"` = "
                    + "`"+TBL_NAMABADAN+"`.`"+fieldNames[FLD_KODE_JENIS_WP]+"`) AS JENISPAJAK,\n" +
            "`"+TBL_NAMABADAN+"`.`"+fieldNames[FLD_KODE_JENIS_WP]+"`,"+
            "`"+TBL_NAMABADAN+"`.`"+fieldNames[FLD_NAMA]+"`,\n" +
            "`"+TBL_NAMABADAN+"`.`"+fieldNames[FLD_NAMA_BADAN]+"`,\n" +
            "`"+TBL_NAMABADAN+"`.`"+fieldNames[FLD_ALAMAT]+"`,\n" +
            "`"+TBL_NAMABADAN+"`.`"+fieldNames[FLD_ALAMAT_USAHA]+"`,\n" +
            "`"+TBL_NAMABADAN+"`.`"+fieldNames[FLD_EMAIL]+"`,\n" +
            "`"+TBL_NAMABADAN+"`.`"+fieldNames[FLD_NO_TLP]+"` AS NOTLP,\n" +
            "`"+PstKabupaten.TBL_HR_KABUPATEN+"`.`"+PstKabupaten.fieldNames[PstKabupaten.FLD_NM_KABUPATEN]+"`,\n" +
            "`"+TBL_NAMABADAN+"`.`"+fieldNames[FLD_KABUPATEN]+"` AS KDKAB,\n" +
            "(SELECT `"+PstKecamatan.fieldNames[PstKecamatan.FLD_NM_KECAMATAN]+"` \n" +
            "	FROM `"+PstKecamatan.TBL_HR_KECAMATAN+"`\n" +
            "	WHERE `"+PstKecamatan.TBL_HR_KECAMATAN+"`.`"+PstKecamatan.fieldNames[PstKecamatan.FLD_ID_KECAMATAN]+"` = "
                    + "`"+TBL_NAMABADAN+"`.`"+fieldNames[FLD_KECAMATAN]+"` \n" +
            "	AND `"+PstKecamatan.TBL_HR_KECAMATAN+"`.`"+PstKecamatan.fieldNames[PstKecamatan.FLD_ID_KABUPATEN]+"` = "
                    + "`"+TBL_NAMABADAN+"`.`"+fieldNames[FLD_KABUPATEN]+"`) AS KEC,\n" +
            "(SELECT `"+PstKecamatan.fieldNames[PstKecamatan.FLD_KD_KECAMATAN]+"`\n" +
            "	FROM `"+PstKecamatan.TBL_HR_KECAMATAN+"`\n" +
            "	WHERE `"+PstKecamatan.TBL_HR_KECAMATAN+"`.`"+PstKecamatan.fieldNames[PstKecamatan.FLD_ID_KECAMATAN]+"` = "
                    + "`"+TBL_NAMABADAN+"`.`"+fieldNames[FLD_KECAMATAN]+"` \n" +
            "	AND `"+PstKecamatan.TBL_HR_KECAMATAN+"`.`"+PstKecamatan.fieldNames[PstKecamatan.FLD_ID_KABUPATEN]+"` = "
                    + "`"+TBL_NAMABADAN+"`.`"+fieldNames[FLD_KABUPATEN]+"`) AS KDKEC,\n" +
            "(SELECT `"+PstKelurahan.fieldNames[PstKelurahan.FLD_NM_KELURAHAN]+"`\n" +
            "	FROM `"+PstKelurahan.TBL_HR_KELURAHAN+"`\n" +
            "	WHERE `"+PstKelurahan.TBL_HR_KELURAHAN+"`.`"+PstKelurahan.fieldNames[PstKelurahan.FLD_ID_KELURAHAN]+"` = "
                    + "`"+TBL_NAMABADAN+"`.`"+fieldNames[FLD_KELURAHAN]+"`\n" +
            "	AND `"+PstKelurahan.TBL_HR_KELURAHAN+"`.`"+PstKelurahan.fieldNames[PstKelurahan.FLD_ID_KECAMATAN]+"` = "
                    + "`"+PstKecamatan.TBL_HR_KECAMATAN+"`.`"+PstKecamatan.fieldNames[PstKecamatan.FLD_ID_KECAMATAN]+"`) AS KEL,\n" +
            "(SELECT `"+PstKelurahan.fieldNames[PstKelurahan.FLD_KD_KELURAHAN]+"`\n" +
            "	FROM `"+PstKelurahan.TBL_HR_KELURAHAN+"`\n" +
            "	WHERE `"+PstKelurahan.TBL_HR_KELURAHAN+"`.`"+PstKelurahan.fieldNames[PstKelurahan.FLD_ID_KELURAHAN]+"` = "
                    + "`"+TBL_NAMABADAN+"`.`"+fieldNames[FLD_KELURAHAN]+"`\n" +
            "	AND `"+PstKelurahan.TBL_HR_KELURAHAN+"`.`"+PstKelurahan.fieldNames[PstKelurahan.FLD_ID_KECAMATAN]+"` = "
                    + "`"+PstKecamatan.TBL_HR_KECAMATAN+"`.`"+PstKecamatan.fieldNames[PstKecamatan.FLD_ID_KECAMATAN]+"`) AS KDKEL,\n" +
            "IFNULL((SELECT `"+PstBanjar.fieldNames[PstBanjar.FLD_NAMA_BANJAR]+"`\n" +
            "	FROM `"+PstBanjar.TBL_BANJAR+"`\n" +
            "	WHERE `"+PstBanjar.TBL_BANJAR+"`.`"+PstBanjar.fieldNames[PstBanjar.FLD_KD_KEC]+"` "
                    + "= KDKEC"+//`"+TBL_NAMABADAN+"`.`"+fieldNames[FLD_KECAMATAN]+"`\n" +
            "	AND `"+PstBanjar.TBL_BANJAR+"`.`"+PstBanjar.fieldNames[PstBanjar.FLD_KD_KEL]+"`"
                    + " = KDKEL"+//`"+TBL_NAMABADAN+"`.`"+fieldNames[FLD_KELURAHAN]+"`\n" +
            "	AND `"+PstBanjar.TBL_BANJAR+"`.`"+PstBanjar.fieldNames[PstBanjar.FLD_ID_BANJAR]+"` "
                    + "= `"+TBL_NAMABADAN+"`.`"+fieldNames[FLD_BANJAR]+"`),'') AS BANJAR,\n" +
            "IFNULL(`"+TBL_NAMABADAN+"`.`"+fieldNames[FLD_BANJAR]+"`,'') AS KDBANJAR,\n" +
            "`"+TBL_NAMABADAN+"`.`"+fieldNames[FLD_NO_IJIN]+"`,\n" +
            "(SELECT `"+PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_NAMA]+"` \n" +
            "	FROM `"+PstSubjenisusaha.TBL_SUBJENISUSAHA+"`\n" +
            "	WHERE `"+PstSubjenisusaha.TBL_SUBJENISUSAHA+"`.`"+PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_NOMOR]+"` = "
                    + "`"+TBL_NAMABADAN+"`.`"+fieldNames[FLD_JENIS_USAHA]+"`) AS JENISUSAHA,\n" +
            "`"+TBL_NAMABADAN+"`.`"+fieldNames[FLD_JENIS_USAHA]+"` AS KDJNSUSAHA,\n" +
            "`"+TBL_NAMABADAN+"`.`"+fieldNames[FLD_TARIF]+"`,\n" +
            "IF(`"+TBL_NAMABADAN+"`.`"+fieldNames[FLD_STATUS_USAHA]+"`=0,'Aktif','tutup') AS STATUS,\n" +
            "`"+TBL_NAMABADAN+"`.`"+fieldNames[FLD_STATUS_USAHA]+"` AS KDSTATUS,\n" +
            "`"+TBL_NAMABADAN+"`.`"+fieldNames[FLD_CREATE_DATA]+"` AS CREATEDATE,\n" +
            "IFNULL(`"+TBL_NAMABADAN+"`.`"+fieldNames[FLD_TMT]+"`,'') AS TMT\n" +
            "\n" +
            "FROM`"+TBL_NAMABADAN+"`\n" +
            "INNER JOIN `"+PstKabupaten.TBL_HR_KABUPATEN+"`\n" +
            "ON `"+PstKabupaten.TBL_HR_KABUPATEN+"`.`"+PstKabupaten.fieldNames[PstKabupaten.FLD_ID_KABUPATEN]+"` "
                    + "= `"+TBL_NAMABADAN+"`.`"+fieldNames[FLD_KABUPATEN]+"`\n" +
            "INNER JOIN `"+PstKecamatan.TBL_HR_KECAMATAN+"`\n" +
            "ON`"+PstKecamatan.TBL_HR_KECAMATAN+"`.`"+PstKecamatan.fieldNames[PstKecamatan.FLD_ID_KECAMATAN]+"` "
                    + "= `"+TBL_NAMABADAN+"`.`"+fieldNames[FLD_KECAMATAN]+"`\n" +
            "INNER JOIN `"+PstKelurahan.TBL_HR_KELURAHAN+"`\n" +
            "ON `"+PstKelurahan.TBL_HR_KELURAHAN+"`.`"+PstKelurahan.fieldNames[PstKelurahan.FLD_ID_KELURAHAN]+"` = "
                    + "`"+TBL_NAMABADAN+"`.`"+fieldNames[FLD_KELURAHAN]+"`\n" +
            "LEFT JOIN `"+PstBanjar.TBL_BANJAR+"`\n" +
            "ON `"+PstBanjar.TBL_BANJAR+"`.`"+PstBanjar.fieldNames[PstBanjar.FLD_ID_BANJAR]+"` "
                    + "= `"+TBL_NAMABADAN+"`.`"+fieldNames[FLD_BANJAR]+"`\n" +
            "INNER JOIN `"+PstSubjenisusaha.TBL_SUBJENISUSAHA+"`\n" +
            "ON `"+PstSubjenisusaha.TBL_SUBJENISUSAHA+"`.`"+PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_NOMOR]+"` = "
                    + "`"+TBL_NAMABADAN+"`.`"+fieldNames[FLD_JENIS_USAHA]+"`\n"+
            "INNER JOIN `"+PstJenisPajak.TBL_JENIS_PAJAK+"`\n" +
                "ON `"+PstJenisPajak.TBL_JENIS_PAJAK+"`.`"+PstJenisPajak.fieldNames[PstJenisPajak.FLD_OID_JENIS]+"` = "
                    + "`"+TBL_NAMABADAN+"`.`"+fieldNames[FLD_KODE_JENIS_WP]+"`";
            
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
                data.put("NPWPD", rs.getString("NPWPD"));
                data.put("JENISPAJAK", rs.getString("JENISPAJAK"));
                data.put("KODE_JENIS_WP", rs.getString("KODE_JENIS_WP"));
                data.put("NAMA", rs.getString("NAMA"));
                data.put("NAMA_BADAN", rs.getString("NAMA_BADAN"));
                data.put("ALAMAT", rs.getString("ALAMAT"));
                data.put("ALAMAT_USAHA", rs.getString("ALAMAT_USAHA"));
                data.put("EMAIL", rs.getString("EMAIL"));
                data.put("NOTLP", rs.getString("NOTLP"));
                data.put("NAMA_KAB", rs.getString("NAMA_KAB"));
                data.put("KDKAB", rs.getString("KDKAB"));
                data.put("KEC", rs.getString("KEC"));
                data.put("KDKEC", rs.getString("KDKEC"));
                data.put("KEL", rs.getString("KEL"));
                data.put("KDKEL", rs.getString("KDKEL"));
                data.put("BANJAR", rs.getString("BANJAR"));
                data.put("KDBANJAR", rs.getString("KDBANJAR"));
                data.put("NO_IJIN", rs.getString("NO_IJIN"));
                data.put("JENISUSAHA", rs.getString("JENISUSAHA"));
                data.put("KDJNSUSAHA", rs.getString("KDJNSUSAHA"));
                data.put("TARIF", rs.getString("TARIF"));
                data.put("STATUS", rs.getString("STATUS"));
                data.put("KDSTATUS", rs.getString("KDSTATUS"));
                data.put("CREATEDATE", rs.getString("CREATEDATE"));
                data.put("TMT", rs.getString("TMT"));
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
    
    //10-12-2019 2017132
    public static Vector piutangBunga(int limitStart, int recordToGet, String whereClause, String order,String WrPotensi,String WrRealisai) {
        Vector lists = new Vector(); 
        DBResultSet dbrs = null;
        try {
            String INNERJOIN = "INNER JOIN `"+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"` ON `"+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"`.`"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_NOID]+"`=`"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_ID_ESPTPD]+"`";
            String sql = "SELECT\n" +
                        "`"+PstNamaBadan.TBL_NAMABADAN+"`.`"+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NAMA_BADAN]+"`,\n" +
                        "`"+PstNamaBadan.TBL_NAMABADAN+"`.`"+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NPWPD]+"`,\n" +
                        "`"+PstNamaBadan.TBL_NAMABADAN+"`.`"+PstNamaBadan.fieldNames[PstNamaBadan.FLD_ALAMAT_USAHA]+"`,\n" +
                        "`"+PstNamaBadan.TBL_NAMABADAN+"`.`"+PstNamaBadan.fieldNames[PstNamaBadan.FLD_KODE_JENIS_USAHA]+"`,\n" +
                        "((SELECT IFNULL(SUM(`"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_HARUS_DIBAYAR]+"`),0) FROM `"+PstESPTPD.TBL_ESPTPD+"` WHERE `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_LAPORAN]+"`='10' AND `"+PstJenisUsaha.TBL_JENIS_USAHA+"`.`"+PstJenisUsaha.fieldNames[PstJenisUsaha.FLD_NOMER]+"` = 4 AND `"+PstNamaBadan.TBL_NAMABADAN+"`.`"+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NPWPD]+"` = `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_NPWPD]+"` "+WrPotensi+")-\n" +
                        "(SELECT IFNULL(SUM(`"+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"`.`"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_TAGIHAN]+"`),0) FROM `"+PstESPTPD.TBL_ESPTPD+"` "+INNERJOIN+" WHERE  `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_LAPORAN]+"`='10' AND `"+PstJenisUsaha.TBL_JENIS_USAHA+"`.`"+PstJenisUsaha.fieldNames[PstJenisUsaha.FLD_NOMER]+"` = 4 AND `"+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"`.`"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_NPWPD]+"`=`"+PstNamaBadan.TBL_NAMABADAN+"`.`"+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NPWPD]+"` "+WrRealisai+")) AS PsptpdHot,\n" +
                        
                        "((SELECT IFNULL(SUM(`"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_HARUS_DIBAYAR]+"`),0) FROM `"+PstESPTPD.TBL_ESPTPD+"` WHERE `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_LAPORAN]+"`='10' AND `"+PstJenisUsaha.TBL_JENIS_USAHA+"`.`"+PstJenisUsaha.fieldNames[PstJenisUsaha.FLD_NOMER]+"` = 5 AND `"+PstNamaBadan.TBL_NAMABADAN+"`.`"+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NPWPD]+"` = `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_NPWPD]+"` "+WrPotensi+")-\n" +
                        "(SELECT IFNULL(SUM(`"+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"`.`"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_TAGIHAN]+"`),0) FROM `"+PstESPTPD.TBL_ESPTPD+"` "+INNERJOIN+" WHERE  `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_LAPORAN]+"`='10' AND `"+PstJenisUsaha.TBL_JENIS_USAHA+"`.`"+PstJenisUsaha.fieldNames[PstJenisUsaha.FLD_NOMER]+"` = 5 AND `"+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"`.`"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_NPWPD]+"`=`"+PstNamaBadan.TBL_NAMABADAN+"`.`"+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NPWPD]+"` "+WrRealisai+")) AS PsptpdRes,\n" +
                    
                        "((SELECT IFNULL(SUM(`"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_HARUS_DIBAYAR]+"`),0) FROM `"+PstESPTPD.TBL_ESPTPD+"` WHERE `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_LAPORAN]+"`='12' AND `"+PstJenisUsaha.TBL_JENIS_USAHA+"`.`"+PstJenisUsaha.fieldNames[PstJenisUsaha.FLD_NOMER]+"` = 4 AND `"+PstNamaBadan.TBL_NAMABADAN+"`.`"+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NPWPD]+"` = `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_NPWPD]+"` "+WrPotensi+")-\n" +
                        "(SELECT IFNULL(SUM(`"+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"`.`"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_TAGIHAN]+"`),0) FROM `"+PstESPTPD.TBL_ESPTPD+"` "+INNERJOIN+" WHERE  `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_LAPORAN]+"`='12' AND `"+PstJenisUsaha.TBL_JENIS_USAHA+"`.`"+PstJenisUsaha.fieldNames[PstJenisUsaha.FLD_NOMER]+"` = 4 AND `"+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"`.`"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_NPWPD]+"`=`"+PstNamaBadan.TBL_NAMABADAN+"`.`"+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NPWPD]+"` "+WrRealisai+")) AS RampungHot,\n" +
                    
                        "((SELECT IFNULL(SUM(`"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_HARUS_DIBAYAR]+"`),0) FROM `"+PstESPTPD.TBL_ESPTPD+"` WHERE `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_LAPORAN]+"`='12' AND `"+PstJenisUsaha.TBL_JENIS_USAHA+"`.`"+PstJenisUsaha.fieldNames[PstJenisUsaha.FLD_NOMER]+"` = 5 AND `"+PstNamaBadan.TBL_NAMABADAN+"`.`"+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NPWPD]+"` = `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_NPWPD]+"` "+WrPotensi+")-\n" +
                        "(SELECT IFNULL(SUM(`"+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"`.`"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_TAGIHAN]+"`),0) FROM `"+PstESPTPD.TBL_ESPTPD+"` "+INNERJOIN+" WHERE  `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_LAPORAN]+"`='12' AND `"+PstJenisUsaha.TBL_JENIS_USAHA+"`.`"+PstJenisUsaha.fieldNames[PstJenisUsaha.FLD_NOMER]+"` = 5 AND `"+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"`.`"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_NPWPD]+"`=`"+PstNamaBadan.TBL_NAMABADAN+"`.`"+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NPWPD]+"` "+WrRealisai+")) AS RampungRes,\n" +
                        
                        "((SELECT IFNULL(SUM(`"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_HARUS_DIBAYAR]+"`),0) FROM `"+PstESPTPD.TBL_ESPTPD+"` WHERE `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_LAPORAN]+"`='11' AND `"+PstJenisUsaha.TBL_JENIS_USAHA+"`.`"+PstJenisUsaha.fieldNames[PstJenisUsaha.FLD_NOMER]+"` = 4 AND `"+PstNamaBadan.TBL_NAMABADAN+"`.`"+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NPWPD]+"` = `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_NPWPD]+"` "+WrPotensi+")-\n" +
                        "(SELECT IFNULL(SUM(`"+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"`.`"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_TAGIHAN]+"`),0) FROM `"+PstESPTPD.TBL_ESPTPD+"` "+INNERJOIN+" WHERE  `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_LAPORAN]+"`='11' AND `"+PstJenisUsaha.TBL_JENIS_USAHA+"`.`"+PstJenisUsaha.fieldNames[PstJenisUsaha.FLD_NOMER]+"` = 4 AND `"+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"`.`"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_NPWPD]+"`=`"+PstNamaBadan.TBL_NAMABADAN+"`.`"+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NPWPD]+"` "+WrRealisai+")) AS OffiHot,\n" +
                    
                        "((SELECT IFNULL(SUM(`"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_HARUS_DIBAYAR]+"`),0) FROM `"+PstESPTPD.TBL_ESPTPD+"` WHERE `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_LAPORAN]+"`='11' AND `"+PstJenisUsaha.TBL_JENIS_USAHA+"`.`"+PstJenisUsaha.fieldNames[PstJenisUsaha.FLD_NOMER]+"` = 5 AND `"+PstNamaBadan.TBL_NAMABADAN+"`.`"+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NPWPD]+"` = `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_NPWPD]+"` "+WrPotensi+")-\n" +
                        "(SELECT IFNULL(SUM(`"+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"`.`"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_TAGIHAN]+"`),0) FROM `"+PstESPTPD.TBL_ESPTPD+"` "+INNERJOIN+" WHERE  `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_LAPORAN]+"`='11' AND `"+PstJenisUsaha.TBL_JENIS_USAHA+"`.`"+PstJenisUsaha.fieldNames[PstJenisUsaha.FLD_NOMER]+"` = 5 AND `"+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"`.`"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_NPWPD]+"`=`"+PstNamaBadan.TBL_NAMABADAN+"`.`"+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NPWPD]+"` "+WrRealisai+")) AS OffiRes,\n" +
                        
                        "((SELECT IFNULL(SUM(`"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_HARUS_DIBAYAR]+"`),0) FROM `"+PstESPTPD.TBL_ESPTPD+"` WHERE `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_LAPORAN]+"`='13' AND `"+PstJenisUsaha.TBL_JENIS_USAHA+"`.`"+PstJenisUsaha.fieldNames[PstJenisUsaha.FLD_NOMER]+"` = 4 AND `"+PstNamaBadan.TBL_NAMABADAN+"`.`"+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NPWPD]+"` = `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_NPWPD]+"` "+WrPotensi+")-\n" +
                        "(SELECT IFNULL(SUM(`"+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"`.`"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_TAGIHAN]+"`),0) FROM `"+PstESPTPD.TBL_ESPTPD+"` "+INNERJOIN+" WHERE  `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_LAPORAN]+"`='13' AND `"+PstJenisUsaha.TBL_JENIS_USAHA+"`.`"+PstJenisUsaha.fieldNames[PstJenisUsaha.FLD_NOMER]+"` = 4 AND `"+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"`.`"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_NPWPD]+"`=`"+PstNamaBadan.TBL_NAMABADAN+"`.`"+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NPWPD]+"` "+WrRealisai+")) AS DendaHot,\n" +
                    
                        "((SELECT IFNULL(SUM(`"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_HARUS_DIBAYAR]+"`),0) FROM `"+PstESPTPD.TBL_ESPTPD+"` WHERE `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_LAPORAN]+"`='13' AND `"+PstJenisUsaha.TBL_JENIS_USAHA+"`.`"+PstJenisUsaha.fieldNames[PstJenisUsaha.FLD_NOMER]+"` = 5 AND `"+PstNamaBadan.TBL_NAMABADAN+"`.`"+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NPWPD]+"` = `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_NPWPD]+"` "+WrPotensi+")-\n" +
                        "(SELECT IFNULL(SUM(`"+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"`.`"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_TAGIHAN]+"`),0) FROM `"+PstESPTPD.TBL_ESPTPD+"` "+INNERJOIN+" WHERE  `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_LAPORAN]+"`='13' AND `"+PstJenisUsaha.TBL_JENIS_USAHA+"`.`"+PstJenisUsaha.fieldNames[PstJenisUsaha.FLD_NOMER]+"` = 5 AND `"+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"`.`"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_NPWPD]+"`=`"+PstNamaBadan.TBL_NAMABADAN+"`.`"+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NPWPD]+"` "+WrRealisai+")) AS DendaRes\n" +
                        "FROM \n" +
                        "`"+PstNamaBadan.TBL_NAMABADAN+"`\n" +
                        "LEFT JOIN\n" +
                        "`"+PstESPTPD.TBL_ESPTPD+"`\n" +
                        "ON\n" +
                        "`"+PstNamaBadan.TBL_NAMABADAN+"`.`"+PstNamaBadan.fieldNames[PstNamaBadan.FLD_BADAN_ID]+"` = `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_ID_NAMA_BADAN]+"`\n" +
                        "LEFT JOIN\n" +
                        ""+PstSubjenisusaha.TBL_SUBJENISUSAHA+"\n" +
                        "ON\n" +
                        ""+PstSubjenisusaha.TBL_SUBJENISUSAHA+".`"+PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_NOMOR]+"` = "+PstNamaBadan.TBL_NAMABADAN+".`"+PstNamaBadan.fieldNames[PstNamaBadan.FLD_KODE_JENIS_USAHA]+"`\n" +
                        "LEFT JOIN\n" +
                        "`"+PstJenisUsaha.TBL_JENIS_USAHA+"`\n" +
                        "ON\n" +
                        "`"+PstJenisUsaha.TBL_JENIS_USAHA+"`.`"+PstJenisUsaha.fieldNames[PstJenisUsaha.FLD_NOMER]+"` = "+PstSubjenisusaha.TBL_SUBJENISUSAHA+".`"+PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_KD1]+"`\n" +
                        "LEFT JOIN\n" +
                        "`"+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"`\n" +
                        "ON `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_ID_ESPTPD]+"` = `"+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"`.`"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_NOID]+"`\n" +
                        "WHERE\n" +
                        ""+PstNamaBadan.TBL_NAMABADAN+".`"+PstNamaBadan.fieldNames[PstNamaBadan.FLD_PARENT_ID]+"` != 0";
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
                Vector tmp = new Vector();
                
                NamaBadan entNamaBadan = new NamaBadan();
                rtoBunga(rs, entNamaBadan);
                tmp.add(entNamaBadan);
                
                CountBunga entCountBunga = new CountBunga();
                PstESPTPD.rtoBunga(rs, entCountBunga);
                tmp.add(entCountBunga);
                
                lists.add(tmp);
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
    
    //10-12-2019 2017132
    public static Vector piutangPokok(int limitStart, int recordToGet, String whereClause, String order,String WrPotensi,String WrRealisai) {
        Vector lists = new Vector();      
        DBResultSet dbrs = null;
        try {
            String INNERJOIN = "INNER JOIN `"+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"` ON `"+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"`.`"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_NOID]+"`=`"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_ID_ESPTPD]+"`";
            String sql = "SELECT\n" +
                        "`"+PstNamaBadan.TBL_NAMABADAN+"`.`"+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NAMA_BADAN]+"`,\n" +
                        "`"+PstNamaBadan.TBL_NAMABADAN+"`.`"+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NPWPD]+"`,\n" +
                        "`"+PstNamaBadan.TBL_NAMABADAN+"`.`"+PstNamaBadan.fieldNames[PstNamaBadan.FLD_ALAMAT_USAHA]+"`,\n" +
                        "`"+PstNamaBadan.TBL_NAMABADAN+"`.`"+PstNamaBadan.fieldNames[PstNamaBadan.FLD_KODE_JENIS_USAHA]+"`,\n" +
                        "((SELECT IFNULL(SUM(`"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_HARUS_DIBAYAR]+"`),0) FROM `"+PstESPTPD.TBL_ESPTPD+"` WHERE `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_LAPORAN]+"`='0' AND `"+PstJenisUsaha.TBL_JENIS_USAHA+"`.`"+PstJenisUsaha.fieldNames[PstJenisUsaha.FLD_NOMER]+"` = 4 AND `"+PstNamaBadan.TBL_NAMABADAN+"`.`"+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NPWPD]+"` = `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_NPWPD]+"` "+WrPotensi+")-\n" +
                        "(SELECT IFNULL(SUM(`"+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"`.`"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_TAGIHAN]+"`),0) FROM `"+PstESPTPD.TBL_ESPTPD+"` "+INNERJOIN+" WHERE  `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_LAPORAN]+"`='0' AND `"+PstJenisUsaha.TBL_JENIS_USAHA+"`.`"+PstJenisUsaha.fieldNames[PstJenisUsaha.FLD_NOMER]+"` = 4 AND `"+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"`.`"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_NPWPD]+"`=`"+PstNamaBadan.TBL_NAMABADAN+"`.`"+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NPWPD]+"` "+WrRealisai+")) AS PsptpdHot,\n" +
                        
                        "((SELECT IFNULL(SUM(`"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_HARUS_DIBAYAR]+"`),0) FROM `"+PstESPTPD.TBL_ESPTPD+"` WHERE `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_LAPORAN]+"`='0' AND `"+PstJenisUsaha.TBL_JENIS_USAHA+"`.`"+PstJenisUsaha.fieldNames[PstJenisUsaha.FLD_NOMER]+"` = 5 AND `"+PstNamaBadan.TBL_NAMABADAN+"`.`"+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NPWPD]+"` = `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_NPWPD]+"` "+WrPotensi+")-\n" +
                        "(SELECT IFNULL(SUM(`"+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"`.`"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_TAGIHAN]+"`),0) FROM `"+PstESPTPD.TBL_ESPTPD+"` "+INNERJOIN+" WHERE  `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_LAPORAN]+"`='0' AND `"+PstJenisUsaha.TBL_JENIS_USAHA+"`.`"+PstJenisUsaha.fieldNames[PstJenisUsaha.FLD_NOMER]+"` = 5 AND `"+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"`.`"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_NPWPD]+"`=`"+PstNamaBadan.TBL_NAMABADAN+"`.`"+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NPWPD]+"` "+WrRealisai+")) AS PsptpdRes,\n" +
                    
                        "((SELECT IFNULL(SUM(`"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_HARUS_DIBAYAR]+"`),0) FROM `"+PstESPTPD.TBL_ESPTPD+"` WHERE `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_LAPORAN]+"`='14' AND `"+PstJenisUsaha.TBL_JENIS_USAHA+"`.`"+PstJenisUsaha.fieldNames[PstJenisUsaha.FLD_NOMER]+"` = 4 AND `"+PstNamaBadan.TBL_NAMABADAN+"`.`"+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NPWPD]+"` = `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_NPWPD]+"` "+WrPotensi+")-\n" +
                        "(SELECT IFNULL(SUM(`"+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"`.`"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_TAGIHAN]+"`),0) FROM `"+PstESPTPD.TBL_ESPTPD+"` "+INNERJOIN+" WHERE  `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_LAPORAN]+"`='14' AND `"+PstJenisUsaha.TBL_JENIS_USAHA+"`.`"+PstJenisUsaha.fieldNames[PstJenisUsaha.FLD_NOMER]+"` = 4 AND `"+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"`.`"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_NPWPD]+"`=`"+PstNamaBadan.TBL_NAMABADAN+"`.`"+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NPWPD]+"` "+WrRealisai+")) AS RampungHot,\n" +
                    
                        "((SELECT IFNULL(SUM(`"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_HARUS_DIBAYAR]+"`),0) FROM `"+PstESPTPD.TBL_ESPTPD+"` WHERE `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_LAPORAN]+"`='14' AND `"+PstJenisUsaha.TBL_JENIS_USAHA+"`.`"+PstJenisUsaha.fieldNames[PstJenisUsaha.FLD_NOMER]+"` = 5 AND `"+PstNamaBadan.TBL_NAMABADAN+"`.`"+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NPWPD]+"` = `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_NPWPD]+"` "+WrPotensi+")-\n" +
                        "(SELECT IFNULL(SUM(`"+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"`.`"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_TAGIHAN]+"`),0) FROM `"+PstESPTPD.TBL_ESPTPD+"` "+INNERJOIN+" WHERE  `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_LAPORAN]+"`='14' AND `"+PstJenisUsaha.TBL_JENIS_USAHA+"`.`"+PstJenisUsaha.fieldNames[PstJenisUsaha.FLD_NOMER]+"` = 5 AND `"+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"`.`"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_NPWPD]+"`=`"+PstNamaBadan.TBL_NAMABADAN+"`.`"+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NPWPD]+"` "+WrRealisai+")) AS RampungRes,\n" +
                        
                        "((SELECT IFNULL(SUM(`"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_HARUS_DIBAYAR]+"`),0) FROM `"+PstESPTPD.TBL_ESPTPD+"` WHERE `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_LAPORAN]+"`='3' AND `"+PstJenisUsaha.TBL_JENIS_USAHA+"`.`"+PstJenisUsaha.fieldNames[PstJenisUsaha.FLD_NOMER]+"` = 4 AND `"+PstNamaBadan.TBL_NAMABADAN+"`.`"+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NPWPD]+"` = `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_NPWPD]+"` "+WrPotensi+")-\n" +
                        "(SELECT IFNULL(SUM(`"+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"`.`"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_TAGIHAN]+"`),0) FROM `"+PstESPTPD.TBL_ESPTPD+"` "+INNERJOIN+" WHERE  `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_LAPORAN]+"`='3' AND `"+PstJenisUsaha.TBL_JENIS_USAHA+"`.`"+PstJenisUsaha.fieldNames[PstJenisUsaha.FLD_NOMER]+"` = 4 AND `"+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"`.`"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_NPWPD]+"`=`"+PstNamaBadan.TBL_NAMABADAN+"`.`"+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NPWPD]+"` "+WrRealisai+")) AS OffiHot,\n" +
                    
                        "((SELECT IFNULL(SUM(`"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_HARUS_DIBAYAR]+"`),0) FROM `"+PstESPTPD.TBL_ESPTPD+"` WHERE `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_LAPORAN]+"`='3' AND `"+PstJenisUsaha.TBL_JENIS_USAHA+"`.`"+PstJenisUsaha.fieldNames[PstJenisUsaha.FLD_NOMER]+"` = 5 AND `"+PstNamaBadan.TBL_NAMABADAN+"`.`"+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NPWPD]+"` = `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_NPWPD]+"` "+WrPotensi+")-\n" +
                        "(SELECT IFNULL(SUM(`"+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"`.`"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_TAGIHAN]+"`),0) FROM `"+PstESPTPD.TBL_ESPTPD+"` "+INNERJOIN+" WHERE  `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_LAPORAN]+"`='3' AND `"+PstJenisUsaha.TBL_JENIS_USAHA+"`.`"+PstJenisUsaha.fieldNames[PstJenisUsaha.FLD_NOMER]+"` = 5 AND `"+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"`.`"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_NPWPD]+"`=`"+PstNamaBadan.TBL_NAMABADAN+"`.`"+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NPWPD]+"` "+WrRealisai+")) AS OffiRes\n" +
                        
                        "FROM \n" +
                        "`"+PstNamaBadan.TBL_NAMABADAN+"`\n" +
                        "LEFT JOIN\n" +
                        "`"+PstESPTPD.TBL_ESPTPD+"`\n" +
                        "ON\n" +
                        "`"+PstNamaBadan.TBL_NAMABADAN+"`.`"+PstNamaBadan.fieldNames[PstNamaBadan.FLD_BADAN_ID]+"` = `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_ID_NAMA_BADAN]+"`\n" +
                        "LEFT JOIN\n" +
                        ""+PstSubjenisusaha.TBL_SUBJENISUSAHA+"\n" +
                        "ON\n" +
                        ""+PstSubjenisusaha.TBL_SUBJENISUSAHA+".`"+PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_NOMOR]+"` = "+PstNamaBadan.TBL_NAMABADAN+".`"+PstNamaBadan.fieldNames[PstNamaBadan.FLD_KODE_JENIS_USAHA]+"`\n" +
                        "LEFT JOIN\n" +
                        "`"+PstJenisUsaha.TBL_JENIS_USAHA+"`\n" +
                        "ON\n" +
                        "`"+PstJenisUsaha.TBL_JENIS_USAHA+"`.`"+PstJenisUsaha.fieldNames[PstJenisUsaha.FLD_NOMER]+"` = "+PstSubjenisusaha.TBL_SUBJENISUSAHA+".`"+PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_KD1]+"`\n" +
                        "LEFT JOIN\n" +
                        "`"+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"`\n" +
                        "ON `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_ID_ESPTPD]+"` = `"+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"`.`"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_NOID]+"`\n" +
                        "WHERE\n" +
                        ""+PstNamaBadan.TBL_NAMABADAN+".`"+PstNamaBadan.fieldNames[PstNamaBadan.FLD_PARENT_ID]+"` != 0 ";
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
                Vector tmp = new Vector();
                
                NamaBadan entNamaBadan = new NamaBadan();
                rtoBunga(rs, entNamaBadan);
                tmp.add(entNamaBadan);
                
                CountBunga entCountBunga = new CountBunga();
                PstESPTPD.rtoBunga(rs, entCountBunga);
                tmp.add(entCountBunga);
                
                lists.add(tmp);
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
    
    
//     public static HashMap list2(int limitStart, int recordToGet, String whereClause, String order) {
//        Vector lists = new Vector();
//         HashMap<Integer,NamaBadan> listss=new HashMap<Integer,NamaBadan>();       
//        DBResultSet dbrs = null;
//        try {
//            String sql = "SELECT * FROM " + TBL_NAMABADAN;
//            if (whereClause != null && whereClause.length() > 0) {
//                sql = sql + " WHERE " + whereClause;
//            }
//            if (order != null && order.length() > 0) {
//                sql = sql + " ORDER BY " + order;
//            }
//            if (limitStart == 0 && recordToGet == 0) {
//                sql = sql + "";
//            } else {
//                sql = sql + " LIMIT " + limitStart + "," + recordToGet;
//            }
//            dbrs = DBHandler.execQueryResult(sql);
//            ResultSet rs = dbrs.getResultSet();
//            int i = 0;
//            while (rs.next()) {
//                NamaBadan entNamaBadan = new NamaBadan();
//                resultToObject(rs, entNamaBadan);
//                listss.put(i, entNamaBadan);
//                //lists.add(entNamaBadan);
//                i++;
//            }
//            rs.close();
//            
//        } catch (Exception e) {
//            System.out.println(e);
//        } finally {
//            DBResultSet.close(dbrs);
//        }
//        return listss;
//    }
    
    /**
     * mencari data induk
     * @param entNamaBada
     * @return 
     */
     public static Vector selectOidin(NamaBadan entNamaBada) {
        Vector lists = new Vector();
        DBResultSet dbrs = null;
        try {
            String sql = "SELECT `"+PstNamaBadan.fieldNames[PstNamaBadan.FLD_BADAN_ID]+"` "
                    + "FROM `"+PstNamaBadan.TBL_NAMABADAN+"` "
                    + "ORDER BY `"+PstNamaBadan.fieldNames[PstNamaBadan.FLD_BADAN_ID]+"` DESC LIMIT 1";
           
            dbrs = DBHandler.execQueryResult(sql);
            ResultSet rs = dbrs.getResultSet();
            while (rs.next()) {
                setoidin(rs, entNamaBada);
                lists.add(entNamaBada);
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
            String sql = "SELECT namaBadan." + fieldNames[FLD_NPWPD] + ", "
                    + "namaBadan." + fieldNames[FLD_NAMA] + ", "
                    + "namaBadan." + fieldNames[FLD_NAMA_BADAN] + ", "
                    + "namaBadan." + fieldNames[FLD_ALAMAT] + ", "
                    + "namaBadan." + fieldNames[FLD_KELURAHAN] + ", "
                    + "namaBadan." + fieldNames[FLD_KECAMATAN] + ", "
                    + "namaBadan." + fieldNames[FLD_KABUPATEN] + ","
                    + "namaBadan." + fieldNames[FLD_JENIS_USAHA] + ", "
                    + "namaBadan." + fieldNames[FLD_SUBJENIS_WP] + ", "
                    + "namaBadan." + fieldNames[FLD_KODE_JENIS_USAHA] + ", "
                    + "namaBadan." + fieldNames[FLD_KODE_JENIS_WP] + ", "
                    + "namaBadan." + fieldNames[FLD_TARIF] + ", "
                    + "namaBadan." + fieldNames[FLD_BADAN_ID] + ", "
                    +  PstAppUserWP.fieldNames[PstAppUserWP.FLD_USER_ID] + ", "
                    +  PstAppUserWP.fieldNames[PstAppUserWP.FLD_NIP] + ", "
                    + "namaBadan."+PstAppUserWP.fieldNames[PstAppUserWP.FLD_USER_NAMA] + ", "
                    + "namaBadan.NO_SUBREKENING, "
                    + "namaBadan.JENIS_WP, "
                    + "namaBadan.KODE_LOKASI ,"
                    + "namaBadan.EMAIL "
                    + "FROM " + PstAppUserWP.TBL_APPUSERWP + " viewUser "
                    + "INNER JOIN " + TBL_NAMABADAN + " namaBadan "
                    + "ON viewUser." + PstAppUserWP.fieldNames[PstAppUserWP.FLD_NPWPD] + "=namaBadan." + fieldNames[FLD_NPWPD];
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
                NamaBadan entNamaBadan = new NamaBadan();
                resultToObjectJoin(rs, entNamaBadan);
                lists.add(entNamaBadan);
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
     * get user 
     * @param limitStart
     * @param recordToGet
     * @param whereClause
     * @param order
     * @return 
     */
    public static Vector listJoinSpt(int limitStart, int recordToGet, String whereClause, String order) {
        Vector lists = new Vector();
        DBResultSet dbrs = null;
        try {
            String sql = "SELECT namaBadan." + fieldNames[FLD_NPWPD] + ", "
                    + "namaBadan." + fieldNames[FLD_BADAN_ID] + ", "
                    + "namaBadan." + fieldNames[FLD_NAMA] + ", "
                    + "namaBadan." + fieldNames[FLD_NAMA_BADAN] + ", "
                    + "namaBadan." + fieldNames[FLD_ALAMAT] + ", "
                    + "namaBadan." + fieldNames[FLD_ALAMAT_USAHA] + ", "
                    + "namaBadan." + fieldNames[FLD_KELURAHAN] + ", "
                    + "namaBadan." + fieldNames[FLD_KECAMATAN] + ", "
                    + "namaBadan." + fieldNames[FLD_KABUPATEN] + ","
                    + "namaBadan." + fieldNames[FLD_JENIS_USAHA] + ", "
                    + "namaBadan." + fieldNames[FLD_PARENT_ID] + ", "
                    + "namaBadan." + fieldNames[FLD_SUBJENIS_WP] + ", "
                    + "namaBadan." + fieldNames[FLD_KODE_JENIS_USAHA] + ", "
                    + "namaBadan." + fieldNames[FLD_KODE_JENIS_WP] + ", "
                    + "namaBadan." + fieldNames[FLD_TARIF] + ", "
                    + "namaBadan." + fieldNames[FLD_NO_TLP] + ", "
                    + "namaBadan." + fieldNames[FLD_KETERANGAN] + ", "
                    + "namaBadan." + fieldNames[FLD_CREATE_DATA] + ", "
                    + "namaBadan." + fieldNames[FLD_JABATAN] + ", "
                    + "viewUser." + PstAppUserWP.fieldNames[PstAppUserWP.FLD_USER_ID] + ", "
                    + "viewUser." + PstAppUserWP.fieldNames[PstAppUserWP.FLD_NIP] + ", "
                    + "viewUser." + PstAppUserWP.fieldNames[PstAppUserWP.FLD_USER_NAMA] + " "
                    + "FROM " + PstAppUserWP.TBL_APPUSERWP + " viewUser "
                    + "INNER JOIN " + TBL_NAMABADAN + " namaBadan "
                    + "ON viewUser." + PstAppUserWP.fieldNames[PstAppUserWP.FLD_NPWPD] + "=namaBadan." + fieldNames[FLD_NPWPD];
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
                NamaBadan entNamaBadan = new NamaBadan();
                resultToObjectJoinSpt(rs, entNamaBadan);
                lists.add(entNamaBadan);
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

    public static boolean checkOID(long entNamaBadanId) {
        DBResultSet dbrs = null;
        boolean result = false;
        try {
            String sql = "SELECT * FROM " + TBL_NAMABADAN + " WHERE "
                    + PstNamaBadan.fieldNames[PstNamaBadan.FLD_NPWPD] + " = " + entNamaBadanId;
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
            String sql = "SELECT COUNT(" + PstNamaBadan.fieldNames[PstNamaBadan.FLD_NPWPD] + ") FROM " + TBL_NAMABADAN;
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
                    NamaBadan entNamaBadan = (NamaBadan) list.get(ls);
                    if (oid == entNamaBadan.getOID()) {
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
        } else if (start == (vectSize - recordToGet)) {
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
        return cmd;
    }
    
    /**
     * menghapus data induk dan anak
     * @param oidWp -> oid wp yang di hapus
     * @return 
     */
    public static long deleteWp(long oidWp) {
        long status = 0;
        try {
            String sql = "DELETE FROM `"+TBL_NAMABADAN+"` "
                    + "WHERE `"+fieldNames[FLD_BADAN_ID]+"` ="+oidWp+" OR `"+fieldNames[FLD_PARENT_ID]+"` ="+oidWp+"";
           
            DBHandler.execUpdate(sql);
            return oidWp;
        } catch (Exception e) {
            System.out.println(e);
        }
        return status;
    }
    
    /**
     * menganbil data pada database sesuai dengan where clause
     * @param limitStart
     * @param recordToGet
     * @param whereClause
     * @param order
     * @return 
     */
    public static JSONArray listNamaBadan(int limitStart, int recordToGet, String whereClause, String order) {
        JSONArray lists = new JSONArray();
        DBResultSet dbrs = null;
        try {
            String sql = "";
            sql =   "SELECT\n" +
                    " nmbadan.`"+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NPWPD]+"`,\n" +
                    " nmbadan.`"+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NAMA_BADAN]+"`,\n" +
                    " nmbadan.`"+PstNamaBadan.fieldNames[PstNamaBadan.FLD_ALAMAT_USAHA]+"`,\n" +
                    " jnsush.`"+PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_NAMA]+"`,\n" +
                    " pjk.`"+PstJenisPajak.fieldNames[PstJenisPajak.FLD_NAMA]+"`,\n" +
                    " nmbadan.`"+PstNamaBadan.fieldNames[PstNamaBadan.FLD_STATUS_USAHA]+"`,\n" +
                    " nmbadan.`"+PstNamaBadan.fieldNames[PstNamaBadan.FLD_BADAN_ID]+"`,\n"+
                    " nmbadan.`"+PstNamaBadan.fieldNames[PstNamaBadan.FLD_PARENT_ID]+"`,\n" +
                    " pjk."+PstJenisPajak.fieldNames[PstJenisPajak.FLD_OID_JENIS]+"\n"+
                    
                    "FROM\n" +
                    "`"+PstNamaBadan.TBL_NAMABADAN+"` nmbadan\n" +
                    "INNER JOIN `"+PstSubjenisusaha.TBL_SUBJENISUSAHA+"` jnsush\n" +
                    " ON jnsush.`"+PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_NOMOR]+"` = nmbadan.`"+PstNamaBadan.fieldNames[PstNamaBadan.FLD_KODE_JENIS_USAHA]+"`\n" +
                    "INNER JOIN `"+PstJenisPajak.TBL_JENIS_PAJAK+"` pjk\n" +
                    " ON pjk.`"+PstJenisPajak.fieldNames[PstJenisPajak.FLD_OID_JENIS]+"` = nmbadan.`"+PstNamaBadan.fieldNames[PstNamaBadan.FLD_KODE_JENIS_WP]+"`";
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
                JSONObject data =  new JSONObject();
                data.put("NPWPD", rs.getString(1));
                data.put("NAMABADAN", rs.getString(2));
                data.put("ALAMATUSAHA", rs.getString(3));
                data.put("JENISUSAHA", rs.getString(4));
                data.put("JENISPAJAK", rs.getString(5));
                data.put("STATUSUSAHA", rs.getString(6));
                data.put("OIDBADAN", rs.getString(7));
                data.put("PARENTID", rs.getString(8));
                data.put("KODEPAJAK", rs.getString(9));
                lists.put(data);
            }
            rs.close();
            return lists;
        } catch (Exception e) {
            System.out.println(e);
        } finally {
            DBResultSet.close(dbrs);
        }
        return new JSONArray();
    }
    
    /**
     * find data bank wp
     * @param limitStart
     * @param recordToGet
     * @param whereClause
     * @param order
     * @return 
     */
    public static JSONObject findDataBankRek(int limitStart, int recordToGet, String whereClause, String order) {
        JSONObject data = new JSONObject();
        JSONArray lists = new JSONArray();
        DBResultSet dbrs = null;
        
        try {
            data.put("Desc", "data bank reklame");
            data.put("Status", "true");
            
            String sql = "";
            sql =   "SELECT\n" +
                    "  nmbadan.`NPWPD`,\n" +
                    "  nmbadan.`NAMA_BADAN`,\n" +
                    "  nmbadan.`BADAN_ID`,\n" +
                    "  nmbadan.`KODE_JENIS_WP`"+
                    
                    "FROM\n" +
                    "`view_nama_badan` nmbadan\n" +
                    "INNER JOIN `tb_usaha` jnsush\n" +
                    " ON jnsush.`nomor` = nmbadan.`KODE_JENIS_USAHA`\n" +
                    "INNER JOIN `jenis_pajak` pjk\n" +
                    " ON pjk.`OID_JENIS` = nmbadan.`KODE_JENIS_WP`\n"+
                    "INNER JOIN `reklame_skpd_main` main\n" +
                    " ON main.`BADAN_ID` = `nmbadan`.`BADAN_ID`\n";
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
                JSONObject datalist =  new JSONObject();
                datalist.put("NPWPD", rs.getString(1));
                datalist.put("NAMABADAN", rs.getString(2));
                datalist.put("BADANID", rs.getString(3));
                datalist.put("KDJENISWP", rs.getString(4));
                lists.put(datalist);
            }
            rs.close();
            data.put("Data", lists);
            return data;
        } catch (Exception e) {
            System.out.println(e);
        } finally {
            DBResultSet.close(dbrs);
        }
        return new JSONObject();
    }
}
