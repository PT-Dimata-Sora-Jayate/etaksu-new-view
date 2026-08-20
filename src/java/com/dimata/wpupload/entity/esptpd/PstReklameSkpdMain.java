package com.dimata.wpupload.entity.esptpd;


import com.dimata.harisma.entity.masterdata.PstKecamatan;
import com.dimata.harisma.entity.masterdata.PstKelurahan;
import com.dimata.iklan.entity.periode_rek.PstRekPeriode;
import java.sql.*;
import com.dimata.util.lang.I_Language;
import com.dimata.qdep.db.*;
import com.dimata.qdep.entity.*;
import com.dimata.util.Command;
import com.dimata.util.Formater;
import com.dimata.webclient.AppSetting;
import java.text.SimpleDateFormat;
import java.util.HashMap;
import java.util.Vector;
import org.json.JSONArray;
import org.json.JSONObject;

public class PstReklameSkpdMain extends DBHandler implements I_DBInterface, I_DBType, I_PersintentExc, I_Language {

    public static final String TBL_REKLAME_SKPD_MAIN = "reklame_skpd_main";
    public static final int FLD_SKPD_MAIN_ID = 0;
    public static final int FLD_KODE_SKPD = 1;
    public static final int FLD_BADAN_ID = 2;
    public static final int FLD_JENIS_PERMOHONAN = 3;
    public static final int FLD_DURASI = 4;
    public static final int FLD_REK_PERIODE_ID = 5;
    public static final int FLD_TANGGAL_MULAI_IJIN = 6;
    public static final int FLD_TANGGAL_SELESAI_IJIN = 7;
    public static final int FLD_REKLAME_ISI = 8;
    public static final int FLD_KEC_ID = 9;
    public static final int FLD_LOKASI = 10;
    
    public static final int FLD_KELAS_JALAN = 11;
    public static final int FLD_JUMLAH = 12;
    public static final int FLD_REG_DATE = 13;
    public static final int FLD_EDIT_DATE = 14;
    public static final int FLD_NILAI_STRATEGIS = 15;
    public static final int FLD_NOMER_PAJAK = 16;//add 2017132
    public static final int FLD_STATUS = 17;//add 2017132
    public static final int FLD_SKPDKB_KD_PARENT = 18;//add 2017132
    public static final int FLD_NOMER_REGISTER = 19;//add 2017132
    public static final int FLD_KEL_ID = 20;
    
    public static final int FLD_TGL_PASANG_REK = 21;
    public static final int FLD_ID_KATEGORI = 22;
    public static final int FLD_ID_SKPD_PARENT = 23;
    public static final int FLD_NAMA_PEMOHON = 24;
    public static final int FLD_ALAMAT_PEMOHON = 25;
    public static final int FLD_KET = 26;

    public static String[] fieldNames = {
        "SKPD_MAIN_ID",
        "KODE_SKPD",
        "BADAN_ID",
        "JENIS_PERMOHONAN",
        "DURASI",
        "REK_PERIODE_ID",
        "TANGGAL_MULAI_IJIN",
        "TANGGAL_SELESAI_IJIN",
        "REKLAME_ISI",
        "KEC_ID",
        
        "LOKASI",
        "KELAS_JALAN",
        "JUMLAH",
        "REG_DATE",
        "EDIT_DATE",
        "NILAI_STRATEGIS",
        "NOMER_PAJAK",//add 2017132
        "STATUS",//add 2017132
        "SKPDKB_KD_PARENT",
        "NOMER_REGISTER",
        
        "KEL_ID",
        "TGL_PASANG_REK",
        "ID_KATEGORI",
        "ID_MAIN_SKPD_PARENT",
        "NAMA_PEMOHON",
        "ALAMAT_PEMOHON",
        "KET"
    };

    public static int[] fieldTypes = {
        TYPE_LONG + TYPE_PK + TYPE_ID,
        TYPE_LONG,
        TYPE_LONG,
        TYPE_INT,
        TYPE_INT,
        TYPE_LONG,
        TYPE_DATE,
        TYPE_DATE,
        TYPE_STRING,
        TYPE_LONG,
        
        TYPE_STRING,
        TYPE_INT,
        TYPE_FLOAT,
        TYPE_DATE,
        TYPE_DATE,
        TYPE_INT,
        TYPE_LONG,//add 2017132
        TYPE_LONG,
        TYPE_LONG,
        TYPE_LONG,
        
        TYPE_LONG,
        TYPE_DATE,
        TYPE_LONG,
        TYPE_LONG,
        TYPE_STRING,
        TYPE_STRING,
        TYPE_STRING
    };
    
    public static String[] nStrategisVal = {
        "Strategis",
        "Kurang Strategis"
    };
    public static String[] nStrategiskey = {
        "1",
        "2"
    };

    public PstReklameSkpdMain() {
    }

    public PstReklameSkpdMain(int i) throws DBException {
        super(new PstReklameSkpdMain());
    }

    public PstReklameSkpdMain(String sOid) throws DBException {
        super(new PstReklameSkpdMain(0));
        if (!locate(sOid)) {
            throw new DBException(this, DBException.RECORD_NOT_FOUND);
        } else {
            return;
        }
    }

    public PstReklameSkpdMain(long lOid) throws DBException {
        super(new PstReklameSkpdMain(0));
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
        return TBL_REKLAME_SKPD_MAIN;
    }

    public String[] getFieldNames() {
        return fieldNames;
    }

    public int[] getFieldTypes() {
        return fieldTypes;
    }

    public String getPersistentName() {
        return new PstReklameSkpdMain().getClass().getName();
    }

    /**
     * mengambil data main reklame berdasarkan oid
     * @param oid
     * @return
     * @throws DBException 
     */
    public static ReklameSkpdMain fetchExc(long oid) throws DBException {
        try {
            ReklameSkpdMain entReklameSkpdMain = new ReklameSkpdMain();
            PstReklameSkpdMain pstReklameSkpdMain = new PstReklameSkpdMain(oid);
            entReklameSkpdMain.setOID(oid);
            entReklameSkpdMain.setKode_skpd(pstReklameSkpdMain.getlong(FLD_KODE_SKPD));
            entReklameSkpdMain.setBadan_id(pstReklameSkpdMain.getlong(FLD_BADAN_ID));
            entReklameSkpdMain.setJenis_permohonan(pstReklameSkpdMain.getInt(FLD_JENIS_PERMOHONAN));
            entReklameSkpdMain.setDurasi(pstReklameSkpdMain.getInt(FLD_DURASI));
            entReklameSkpdMain.setRek_periode_id(pstReklameSkpdMain.getlong(FLD_REK_PERIODE_ID));
            entReklameSkpdMain.setTanggal_mulai_ijin(pstReklameSkpdMain.getDate(FLD_TANGGAL_MULAI_IJIN));
            entReklameSkpdMain.setTanggal_selesai_ijin(pstReklameSkpdMain.getDate(FLD_TANGGAL_SELESAI_IJIN));
            entReklameSkpdMain.setReklame_isi(pstReklameSkpdMain.getString(FLD_REKLAME_ISI));
            entReklameSkpdMain.setKec_id(pstReklameSkpdMain.getlong(FLD_KEC_ID));
            entReklameSkpdMain.setLokasi(pstReklameSkpdMain.getString(FLD_LOKASI));
            entReklameSkpdMain.setKelas_jalan(pstReklameSkpdMain.getInt(FLD_KELAS_JALAN));
            entReklameSkpdMain.setJumlah(pstReklameSkpdMain.getdouble(FLD_JUMLAH));
            entReklameSkpdMain.setReg_date(pstReklameSkpdMain.getDate(FLD_REG_DATE));
            entReklameSkpdMain.setEdit_date(pstReklameSkpdMain.getDate(FLD_EDIT_DATE));
            entReklameSkpdMain.setNilai_strategis(pstReklameSkpdMain.getInt(FLD_NILAI_STRATEGIS));
            entReklameSkpdMain.setNomer_pajak(pstReklameSkpdMain.getInt(FLD_NOMER_PAJAK));
            entReklameSkpdMain.setNomer_register(pstReklameSkpdMain.getInt(FLD_NOMER_REGISTER));
            entReklameSkpdMain.setKel_id(pstReklameSkpdMain.getlong(FLD_KEL_ID));
            entReklameSkpdMain.setTgl_pasang_rek(pstReklameSkpdMain.getDate(FLD_TGL_PASANG_REK));
            entReklameSkpdMain.setId_kategori(pstReklameSkpdMain.getlong(FLD_ID_KATEGORI));
            entReklameSkpdMain.setNamaPemohon(pstReklameSkpdMain.getString(FLD_NAMA_PEMOHON));
            return entReklameSkpdMain;
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstReklameSkpdMain(0), DBException.UNKNOWN);
        }
    }

    public long fetchExc(Entity entity) throws Exception {
        ReklameSkpdMain entReklameSkpdMain = fetchExc(entity.getOID());
        entity = (Entity) entReklameSkpdMain;
        return entReklameSkpdMain.getOID();
    }

    public static synchronized long updateExc(ReklameSkpdMain entReklameSkpdMain) throws DBException {
        try {
            if (entReklameSkpdMain.getOID() != 0) {
                PstReklameSkpdMain pstReklameSkpdMain = new PstReklameSkpdMain(entReklameSkpdMain.getOID());
                pstReklameSkpdMain.setLong(FLD_KODE_SKPD, entReklameSkpdMain.getKode_skpd());
                pstReklameSkpdMain.setLong(FLD_BADAN_ID, entReklameSkpdMain.getBadan_id());
                pstReklameSkpdMain.setInt(FLD_JENIS_PERMOHONAN, entReklameSkpdMain.getJenis_permohonan());
                pstReklameSkpdMain.setInt(FLD_DURASI, entReklameSkpdMain.getDurasi());
                pstReklameSkpdMain.setLong(FLD_REK_PERIODE_ID, entReklameSkpdMain.getRek_periode_id());
                pstReklameSkpdMain.setDate(FLD_TANGGAL_MULAI_IJIN, entReklameSkpdMain.getTanggal_mulai_ijin());
                pstReklameSkpdMain.setDate(FLD_TANGGAL_SELESAI_IJIN, entReklameSkpdMain.getTanggal_selesai_ijin());
                pstReklameSkpdMain.setString(FLD_REKLAME_ISI, entReklameSkpdMain.getReklame_isi());
                pstReklameSkpdMain.setLong(FLD_KEC_ID, entReklameSkpdMain.getKec_id());
                pstReklameSkpdMain.setString(FLD_LOKASI, entReklameSkpdMain.getLokasi());
                pstReklameSkpdMain.setInt(FLD_KELAS_JALAN, entReklameSkpdMain.getKelas_jalan());
                pstReklameSkpdMain.setDouble(FLD_JUMLAH, entReklameSkpdMain.getJumlah());
                pstReklameSkpdMain.setDate(FLD_REG_DATE, entReklameSkpdMain.getReg_date());
                pstReklameSkpdMain.setDate(FLD_EDIT_DATE, entReklameSkpdMain.getEdit_date());
                pstReklameSkpdMain.setInt(FLD_NILAI_STRATEGIS, entReklameSkpdMain.getNilai_strategis());
                pstReklameSkpdMain.setLong(FLD_NOMER_PAJAK, entReklameSkpdMain.getNomer_pajak());
                pstReklameSkpdMain.setLong(FLD_STATUS, entReklameSkpdMain.getStatus());
                pstReklameSkpdMain.setLong(FLD_KEL_ID, entReklameSkpdMain.getKel_id());
                pstReklameSkpdMain.setDate(FLD_TGL_PASANG_REK, entReklameSkpdMain.getTgl_pasang_rek());
                pstReklameSkpdMain.setLong(FLD_ID_KATEGORI, entReklameSkpdMain.getId_kategori());
                pstReklameSkpdMain.update();
                return entReklameSkpdMain.getOID();
            }
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstReklameSkpdMain(0), DBException.UNKNOWN);
        }
        return 0;
    }

    public long updateExc(Entity entity) throws Exception {
        return updateExc((ReklameSkpdMain) entity);
    }
    
    /**
     * update data no skpd pada tagihan pajak
     * @param dataTarget
     * @param NoSkpd
     * @return
     * @throws DBException 
     */
    public static synchronized long updateSkpd(long dataTarget,long NoSkpd) throws DBException {
        DBResultSet dbrs = null;
        try {
            if (NoSkpd != 0) {
                String SqlUpdate = "";
                try {
                 Connection connection = null;
                Statement statement = null;

                connection = getConnection();
                statement = getStatement(connection);
                SqlUpdate = "UPDATE `"+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"` "
                        + "SET `"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_KODE_SKPD]+"` = "+NoSkpd+" "
                        + "WHERE `"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_SKPD_MAIN_ID]+"` = "+dataTarget+ "";
                    DBHandler.execUpdate(SqlUpdate);

                } catch (Exception e) {

                }
            }
        } catch (Exception e) {
            System.out.println("Exc in getListAP >>> " + e.toString());
        } finally {
            DBResultSet.close(dbrs);
        }
        return 0;
    }
    
    public static synchronized long deleteExc(long oid) throws DBException {
        try {
            PstReklameSkpdMain pstReklameSkpdMain = new PstReklameSkpdMain(oid);
            pstReklameSkpdMain.delete();
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstReklameSkpdMain(0), DBException.UNKNOWN);
        }
        return oid;
    }

    public long deleteExc(Entity entity) throws Exception {
        if (entity == null) {
            throw new DBException(this, DBException.RECORD_NOT_FOUND);
        }
        return deleteExc(entity.getOID());
    }

    public static synchronized long insertExc(ReklameSkpdMain entReklameSkpdMain) throws DBException {
        try {
            PstReklameSkpdMain pstReklameSkpdMain = new PstReklameSkpdMain(0);
            pstReklameSkpdMain.setLong(FLD_KODE_SKPD, entReklameSkpdMain.getKode_skpd());
            pstReklameSkpdMain.setLong(FLD_BADAN_ID, entReklameSkpdMain.getBadan_id());
            pstReklameSkpdMain.setInt(FLD_JENIS_PERMOHONAN, entReklameSkpdMain.getJenis_permohonan());
            pstReklameSkpdMain.setInt(FLD_DURASI, entReklameSkpdMain.getDurasi());
            pstReklameSkpdMain.setLong(FLD_REK_PERIODE_ID, entReklameSkpdMain.getRek_periode_id());
            pstReklameSkpdMain.setDate(FLD_TANGGAL_MULAI_IJIN, entReklameSkpdMain.getTanggal_mulai_ijin());
            pstReklameSkpdMain.setDate(FLD_TANGGAL_SELESAI_IJIN, entReklameSkpdMain.getTanggal_selesai_ijin());
            pstReklameSkpdMain.setString(FLD_REKLAME_ISI, entReklameSkpdMain.getReklame_isi());
            pstReklameSkpdMain.setLong(FLD_KEC_ID, entReklameSkpdMain.getKec_id());
            pstReklameSkpdMain.setString(FLD_LOKASI, entReklameSkpdMain.getLokasi());
            pstReklameSkpdMain.setInt(FLD_KELAS_JALAN, entReklameSkpdMain.getKelas_jalan());
            pstReklameSkpdMain.setDouble(FLD_JUMLAH, entReklameSkpdMain.getJumlah());
            pstReklameSkpdMain.setDate(FLD_REG_DATE, entReklameSkpdMain.getReg_date());
            pstReklameSkpdMain.setDate(FLD_EDIT_DATE, entReklameSkpdMain.getEdit_date());
            pstReklameSkpdMain.setInt(FLD_NILAI_STRATEGIS, entReklameSkpdMain.getNilai_strategis());
            pstReklameSkpdMain.setLong(FLD_NOMER_PAJAK, entReklameSkpdMain.getNomer_pajak());//add 2017132
            pstReklameSkpdMain.setLong(FLD_STATUS, entReklameSkpdMain.getStatus());//add 2017132
            pstReklameSkpdMain.setLong(FLD_NOMER_REGISTER, entReklameSkpdMain.getNomer_register());//add 2017132
            pstReklameSkpdMain.setLong(FLD_KEL_ID, entReklameSkpdMain.getKel_id());
            pstReklameSkpdMain.setDate(FLD_TGL_PASANG_REK, entReklameSkpdMain.getTgl_pasang_rek());
            pstReklameSkpdMain.setLong(FLD_ID_KATEGORI, entReklameSkpdMain.getId_kategori());
            pstReklameSkpdMain.setString(FLD_NAMA_PEMOHON, entReklameSkpdMain.getNamaPemohon());
            pstReklameSkpdMain.setString(FLD_ALAMAT_PEMOHON, entReklameSkpdMain.getAlamatPemohon());
            
            pstReklameSkpdMain.setLong(FLD_ID_SKPD_PARENT, entReklameSkpdMain.getId_skpd_parent());
            pstReklameSkpdMain.insert();
            entReklameSkpdMain.setOID(pstReklameSkpdMain.getlong(FLD_SKPD_MAIN_ID));
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstReklameSkpdMain(0), DBException.UNKNOWN);
        }
        return entReklameSkpdMain.getOID();
    }
    
    //==========================perpanjang=================================================
    public static synchronized long insertPerpanjang(ReklameSkpdMain entReklameSkpdMain,ReklameSkpdMain UpReklameSkpdMain) throws DBException {
        try {
            PstReklameSkpdMain pstReklameSkpdMain = new PstReklameSkpdMain(0);
            pstReklameSkpdMain.setLong(FLD_KODE_SKPD, UpReklameSkpdMain.getKode_skpd());
            pstReklameSkpdMain.setLong(FLD_BADAN_ID, entReklameSkpdMain.getBadan_id());
            pstReklameSkpdMain.setLong(FLD_NOMER_PAJAK, entReklameSkpdMain.getNomer_pajak());
            if(UpReklameSkpdMain.getJenis_permohonan() == AppSetting.JNS_PERMOHONAN_TURUN){
                pstReklameSkpdMain.setInt(FLD_JENIS_PERMOHONAN, entReklameSkpdMain.getJenis_permohonan());
                pstReklameSkpdMain.setLong(FLD_STATUS, UpReklameSkpdMain.getJenis_permohonan());
            }else{
                pstReklameSkpdMain.setInt(FLD_JENIS_PERMOHONAN, UpReklameSkpdMain.getJenis_permohonan());
                pstReklameSkpdMain.setLong(FLD_STATUS, entReklameSkpdMain.getStatus());
            }
            pstReklameSkpdMain.setInt(FLD_DURASI, UpReklameSkpdMain.getDurasi());
            pstReklameSkpdMain.setLong(FLD_REK_PERIODE_ID, UpReklameSkpdMain.getRek_periode_id());
            pstReklameSkpdMain.setDate(FLD_TANGGAL_MULAI_IJIN, UpReklameSkpdMain.getTanggal_mulai_ijin());
            pstReklameSkpdMain.setDate(FLD_TANGGAL_SELESAI_IJIN, UpReklameSkpdMain.getTanggal_selesai_ijin());
            pstReklameSkpdMain.setString(FLD_REKLAME_ISI, entReklameSkpdMain.getReklame_isi());
            pstReklameSkpdMain.setLong(FLD_KEC_ID, entReklameSkpdMain.getKec_id());
            pstReklameSkpdMain.setString(FLD_LOKASI, entReklameSkpdMain.getLokasi());
            pstReklameSkpdMain.setInt(FLD_KELAS_JALAN, entReklameSkpdMain.getKelas_jalan());
            pstReklameSkpdMain.setDouble(FLD_JUMLAH, entReklameSkpdMain.getJumlah());
            pstReklameSkpdMain.setDate(FLD_REG_DATE,UpReklameSkpdMain.getReg_date());
            pstReklameSkpdMain.setDate(FLD_EDIT_DATE, UpReklameSkpdMain.getEdit_date());
            pstReklameSkpdMain.setInt(FLD_NILAI_STRATEGIS, entReklameSkpdMain.getNilai_strategis());
            pstReklameSkpdMain.setLong(FLD_NOMER_REGISTER, entReklameSkpdMain.getNomer_register());
            pstReklameSkpdMain.setDate(FLD_TGL_PASANG_REK, entReklameSkpdMain.getTgl_pasang_rek());
            pstReklameSkpdMain.setLong(FLD_KEL_ID, entReklameSkpdMain.getKel_id());
            pstReklameSkpdMain.setLong(FLD_ID_KATEGORI, entReklameSkpdMain.getId_kategori());
            pstReklameSkpdMain.setLong(FLD_ID_SKPD_PARENT, UpReklameSkpdMain.getId_skpd_parent());
            pstReklameSkpdMain.setString(FLD_NAMA_PEMOHON, UpReklameSkpdMain.getNamaPemohon());
            pstReklameSkpdMain.setString(FLD_ALAMAT_PEMOHON, UpReklameSkpdMain.getAlamatPemohon());
            pstReklameSkpdMain.insert();
            UpReklameSkpdMain.setOID(pstReklameSkpdMain.getlong(FLD_SKPD_MAIN_ID));
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstReklameSkpdMain(0), DBException.UNKNOWN);
        }
        return entReklameSkpdMain.getOID();
    }
    //====================================insert kurang bayar main skpd=======================================
    public static synchronized long insertMainSkpdkb(ReklameSkpdMain entReklameSkpdMain,ReklameSkpdMain UpReklameSkpdMain) throws DBException {
        try {
            PstReklameSkpdMain pstReklameSkpdMain = new PstReklameSkpdMain(0);
            pstReklameSkpdMain.setLong(FLD_KODE_SKPD, UpReklameSkpdMain.getKode_skpd());
            pstReklameSkpdMain.setLong(FLD_BADAN_ID, entReklameSkpdMain.getBadan_id());
            pstReklameSkpdMain.setLong(FLD_NOMER_PAJAK, entReklameSkpdMain.getNomer_pajak());
            pstReklameSkpdMain.setInt(FLD_JENIS_PERMOHONAN, entReklameSkpdMain.getJenis_permohonan());
            pstReklameSkpdMain.setInt(FLD_DURASI, entReklameSkpdMain.getDurasi());
            pstReklameSkpdMain.setLong(FLD_REK_PERIODE_ID, entReklameSkpdMain.getRek_periode_id());
            pstReklameSkpdMain.setDate(FLD_TANGGAL_MULAI_IJIN, entReklameSkpdMain.getTanggal_mulai_ijin());
            pstReklameSkpdMain.setDate(FLD_TANGGAL_SELESAI_IJIN, entReklameSkpdMain.getTanggal_selesai_ijin());
            pstReklameSkpdMain.setString(FLD_REKLAME_ISI, entReklameSkpdMain.getReklame_isi());
            pstReklameSkpdMain.setLong(FLD_KEC_ID, entReklameSkpdMain.getKec_id());
            pstReklameSkpdMain.setString(FLD_LOKASI, entReklameSkpdMain.getLokasi());
            pstReklameSkpdMain.setInt(FLD_KELAS_JALAN, entReklameSkpdMain.getKelas_jalan());
            pstReklameSkpdMain.setDouble(FLD_JUMLAH, entReklameSkpdMain.getJumlah());
            pstReklameSkpdMain.setDate(FLD_REG_DATE,entReklameSkpdMain.getReg_date());
            pstReklameSkpdMain.setDate(FLD_EDIT_DATE, entReklameSkpdMain.getEdit_date());
            pstReklameSkpdMain.setInt(FLD_NILAI_STRATEGIS, entReklameSkpdMain.getNilai_strategis());
            pstReklameSkpdMain.setLong(FLD_STATUS, UpReklameSkpdMain.getStatus());
            pstReklameSkpdMain.setLong(FLD_SKPDKB_KD_PARENT, entReklameSkpdMain.getKode_skpd());
            pstReklameSkpdMain.setLong(FLD_NOMER_REGISTER, entReklameSkpdMain.getNomer_register());
            pstReklameSkpdMain.setDate(FLD_TGL_PASANG_REK, entReklameSkpdMain.getTgl_pasang_rek());
            pstReklameSkpdMain.setLong(FLD_KEL_ID, entReklameSkpdMain.getKel_id());
            pstReklameSkpdMain.setLong(FLD_ID_KATEGORI, entReklameSkpdMain.getId_kategori());
            pstReklameSkpdMain.insert();
            UpReklameSkpdMain.setOID(pstReklameSkpdMain.getlong(FLD_SKPD_MAIN_ID));
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstReklameSkpdMain(0), DBException.UNKNOWN);
        }
        return entReklameSkpdMain.getOID();
    }
    

    public long insertExc(Entity entity) throws Exception {
        return insertExc((ReklameSkpdMain) entity);
    }

    public static void resultToObject(ResultSet rs, ReklameSkpdMain entReklameSkpdMain) {
        try {
            entReklameSkpdMain.setOID(rs.getLong(PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_SKPD_MAIN_ID]));
            entReklameSkpdMain.setKode_skpd(rs.getLong(PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_KODE_SKPD]));
            entReklameSkpdMain.setNomer_pajak(rs.getLong(PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_NOMER_PAJAK]));
            entReklameSkpdMain.setBadan_id(rs.getLong(PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_BADAN_ID]));
            entReklameSkpdMain.setJenis_permohonan(rs.getInt(PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_JENIS_PERMOHONAN]));
            entReklameSkpdMain.setDurasi(rs.getInt(PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_DURASI]));
            entReklameSkpdMain.setRek_periode_id(rs.getLong(PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_REK_PERIODE_ID]));
            entReklameSkpdMain.setTanggal_mulai_ijin(rs.getDate(PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_TANGGAL_MULAI_IJIN]));
            entReklameSkpdMain.setTanggal_selesai_ijin(rs.getDate(PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_TANGGAL_SELESAI_IJIN]));
            entReklameSkpdMain.setReklame_isi(rs.getString(PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_REKLAME_ISI]));
            entReklameSkpdMain.setKec_id(rs.getLong(PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_KEC_ID]));
            entReklameSkpdMain.setLokasi(rs.getString(PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_LOKASI]));
            entReklameSkpdMain.setKelas_jalan(rs.getInt(PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_KELAS_JALAN]));
            entReklameSkpdMain.setJumlah(rs.getDouble(PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_JUMLAH]));
            entReklameSkpdMain.setReg_date(rs.getDate(PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_REG_DATE]));
            entReklameSkpdMain.setEdit_date(rs.getDate(PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_EDIT_DATE]));
            entReklameSkpdMain.setNilai_strategis(rs.getInt(PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_NILAI_STRATEGIS]));
            entReklameSkpdMain.setStatus(rs.getLong(PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_STATUS]));
            entReklameSkpdMain.setSkpdkb_kd_parent(rs.getLong(PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_SKPDKB_KD_PARENT]));
            entReklameSkpdMain.setNomer_register(rs.getLong(PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_NOMER_REGISTER]));
            entReklameSkpdMain.setTgl_pasang_rek(rs.getDate(PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_TGL_PASANG_REK]));
            entReklameSkpdMain.setKel_id(rs.getLong(PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_KEL_ID]));
            entReklameSkpdMain.setId_kategori(rs.getLong(PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_ID_KATEGORI]));
            entReklameSkpdMain.setId_skpd_parent(rs.getLong(PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_ID_SKPD_PARENT]));
            entReklameSkpdMain.setNamaPemohon(rs.getString(PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_NAMA_PEMOHON]));
            entReklameSkpdMain.setAlamatPemohon(rs.getString(PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_ALAMAT_PEMOHON]));
        } catch (Exception e) {
        }
    }

    public static Vector listAll() {
        return list(0, 500, "", "");
    }

    /**
     * mengambil data reklame main 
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
            String sql = "SELECT * FROM " + TBL_REKLAME_SKPD_MAIN;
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
                ReklameSkpdMain entReklameSkpdMain = new ReklameSkpdMain();
                resultToObject(rs, entReklameSkpdMain);
                lists.add(entReklameSkpdMain);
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
    
    public static double listGetJumlahBayar(String noSkpd) {
        double jumlah = 0.0;
        Vector lists = new Vector();
        DBResultSet dbrs = null;
        try {
            String sql = "SELECT SUM("+PstReklameSkpdDetail.TBL_REKLAME_SKPD_DETAIL+".`"+PstReklameSkpdDetail.fieldNames[PstReklameSkpdDetail.FLD_TOTAL]+"`)" +
                        "FROM \n" +
                        "`"+TBL_REKLAME_SKPD_MAIN+"`\n" +
                        "INNER JOIN\n" +
                        "`"+PstReklameSkpdDetail.TBL_REKLAME_SKPD_DETAIL+"`\n" +
                        "ON `"+PstReklameSkpdDetail.TBL_REKLAME_SKPD_DETAIL+"`.`"+PstReklameSkpdDetail.fieldNames[PstReklameSkpdDetail.FLD_SKPD_MAIN_ID]+"` = "
                            + "`"+TBL_REKLAME_SKPD_MAIN+"`.`"+fieldNames[FLD_SKPD_MAIN_ID]+"`\n" +
                        "WHERE\n" +
                        "`"+TBL_REKLAME_SKPD_MAIN+"`.`"+fieldNames[FLD_KODE_SKPD]+"` = "+noSkpd;
            dbrs = DBHandler.execQueryResult(sql);
            ResultSet rs = dbrs.getResultSet();
            while (rs.next()) {
                jumlah = rs.getDouble(1);
            }
            rs.close();
            return jumlah;
        } catch (Exception e) {
            System.out.println(e);
        } finally {
            DBResultSet.close(dbrs);
        }
        return jumlah;
    }
    
    /**
     * get skpd main join periode
     * @param limitStart
     * @param recordToGet
     * @param whereClause
     * @param order
     * @return 
     */
    public static Vector listJoinPeriode(int limitStart, int recordToGet, String whereClause, String order) {
        Vector lists = new Vector();
        DBResultSet dbrs = null;
        try {
            String sql = "SELECT\n" +
                        "`"+TBL_REKLAME_SKPD_MAIN+"`.`"+fieldNames[FLD_DURASI]+"`,\n" +
                        "`"+PstRekPeriode.TBL_REK_PERIODE+"`.`"+PstRekPeriode.fieldNames[PstRekPeriode.FLD_NAME_REK_PERIODE]+"`,\n" +
                        "DATE(`"+TBL_REKLAME_SKPD_MAIN+"`.`"+fieldNames[FLD_TANGGAL_MULAI_IJIN]+"`),\n" +
                        "DATE(`"+TBL_REKLAME_SKPD_MAIN+"`.`"+fieldNames[FLD_TANGGAL_SELESAI_IJIN]+"`),\n" +
                        "`"+TBL_REKLAME_SKPD_MAIN+"`.`"+fieldNames[FLD_LOKASI]+"`,\n" +
                        "`"+TBL_REKLAME_SKPD_MAIN+"`.`"+fieldNames[FLD_REKLAME_ISI]+"`,\n" +
                        "`"+TBL_REKLAME_SKPD_MAIN+"`.`"+fieldNames[FLD_NILAI_STRATEGIS]+"`,\n" +
                        "`"+TBL_REKLAME_SKPD_MAIN+"`.`"+fieldNames[FLD_REK_PERIODE_ID]+"`,\n" +
                        "`"+TBL_REKLAME_SKPD_MAIN+"`.`"+fieldNames[FLD_JENIS_PERMOHONAN]+"`,\n" +
                        "`"+TBL_REKLAME_SKPD_MAIN+"`.`"+fieldNames[FLD_STATUS]+"`,\n" +
                    
                        "`"+TBL_REKLAME_SKPD_MAIN+"`.`"+fieldNames[FLD_NOMER_REGISTER]+"`,\n" +
                        "`"+TBL_REKLAME_SKPD_MAIN+"`.`"+fieldNames[FLD_KODE_SKPD]+"`,\n" +
                        "`"+TBL_REKLAME_SKPD_MAIN+"`.`"+fieldNames[FLD_BADAN_ID]+"`,\n" +
                        "`"+TBL_REKLAME_SKPD_MAIN+"`.`"+fieldNames[FLD_SKPD_MAIN_ID]+"`,\n" +
                        "`"+TBL_REKLAME_SKPD_MAIN+"`.`"+fieldNames[FLD_KEC_ID]+"`,\n" +
                        "`"+TBL_REKLAME_SKPD_MAIN+"`.`"+fieldNames[FLD_KEL_ID]+"`,\n" +
                        "`"+TBL_REKLAME_SKPD_MAIN+"`.`"+fieldNames[FLD_REG_DATE]+"`,\n" +
                        "`"+TBL_REKLAME_SKPD_MAIN+"`.`"+fieldNames[FLD_NOMER_PAJAK]+"`,\n" +
                        "IFNULL(`"+TBL_REKLAME_SKPD_MAIN+"`.`"+fieldNames[FLD_NAMA_PEMOHON]+"`,''),\n" +
                        "IFNULL(`"+TBL_REKLAME_SKPD_MAIN+"`.`"+fieldNames[FLD_ALAMAT_PEMOHON]+"`,''),\n" +
                    
                        "`"+TBL_REKLAME_SKPD_MAIN+"`.`"+fieldNames[FLD_NILAI_STRATEGIS]+"`,\n" +
                        "`"+TBL_REKLAME_SKPD_MAIN+"`.`"+fieldNames[FLD_REK_PERIODE_ID]+"`\n" +
                    
                        "FROM `"+TBL_REKLAME_SKPD_MAIN+"`\n" +
                        "INNER JOIN\n" +
                        "`"+PstRekPeriode.TBL_REK_PERIODE+"`\n" +
                        "ON \n" +
                        "`"+TBL_REKLAME_SKPD_MAIN+"`.`"+fieldNames[FLD_REK_PERIODE_ID]+"` = "+
                        "`"+PstRekPeriode.TBL_REK_PERIODE+"`.`"+PstRekPeriode.fieldNames[PstRekPeriode.FLD_REK_PERIODE_ID]+"`";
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
                data.put(fieldNames[FLD_DURASI], rs.getString(fieldNames[FLD_DURASI]));
                data.put(PstRekPeriode.fieldNames[PstRekPeriode.FLD_NAME_REK_PERIODE], rs.getString(PstRekPeriode.fieldNames[PstRekPeriode.FLD_NAME_REK_PERIODE]));
                data.put(fieldNames[FLD_TANGGAL_MULAI_IJIN], rs.getString(3));
                data.put(fieldNames[FLD_TANGGAL_SELESAI_IJIN], rs.getString(4));
                data.put(fieldNames[FLD_LOKASI], rs.getString(fieldNames[FLD_LOKASI]));
                data.put(fieldNames[FLD_REKLAME_ISI], rs.getString(fieldNames[FLD_REKLAME_ISI]));
                data.put(fieldNames[FLD_STATUS], rs.getString(fieldNames[FLD_STATUS]));
                data.put(fieldNames[FLD_NILAI_STRATEGIS], rs.getString(fieldNames[FLD_NILAI_STRATEGIS]));
                data.put(fieldNames[FLD_REK_PERIODE_ID], rs.getString(fieldNames[FLD_REK_PERIODE_ID]));
                data.put(fieldNames[FLD_JENIS_PERMOHONAN], rs.getString(fieldNames[FLD_JENIS_PERMOHONAN]));
                
                data.put("NOREGISTER", rs.getString(11));
                data.put("KODESKPD", rs.getString(12));
                data.put("BADANID", rs.getString(13));
                data.put("IDREKMAIN", rs.getString(14));
                data.put("KEC", rs.getString(15));
                data.put("KEL", rs.getString(16));
                data.put("TGLPROSES", rs.getString(17));
                data.put("NOPAJAK", rs.getString(18));
                data.put("NAMAPEMOHON", rs.getString(19));
                data.put("ALAMATPEMOHON", rs.getString(20));
                
                data.put("NILAI_STRATEGIS", rs.getString(21));
                data.put("REK_PERIODE_ID", rs.getString(22));
                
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
    
    public static synchronized long updateStatusReklame(String oidSkpdMain,String status) throws DBException {
        DBResultSet dbrs = null;
        long oid = 0;
        try {
            if (!oidSkpdMain.equals("") && !oidSkpdMain.equals("0") && !status.equals("")) {
                String SqlUpdate = "";
                try {
                Connection connection = null;
                connection = getConnection();
                SqlUpdate = "UPDATE "
                        + "`"+TBL_REKLAME_SKPD_MAIN+"` "
                        + "SET `"+fieldNames[FLD_STATUS]+"` = "+status+" "
                        + "WHERE "
                        + "`"+fieldNames[FLD_SKPD_MAIN_ID]+"` = "+oidSkpdMain+"";
                    DBHandler.execUpdate(SqlUpdate);
                } catch (Exception e) {

                }
            }
            oid = Long.valueOf(oidSkpdMain);
        } catch (Exception e) {
            System.out.println("Exc in getListAP >>> " + e.toString());
        } finally {
            DBResultSet.close(dbrs);
        }
        return oid;
    }
    
    /**
     * update nomer register
     * @param oidSkpdMain
     * @param NoReg
     * @return
     * @throws DBException 
     */
    public static long updateNoReg(String oidSkpdMain,String NoReg) throws DBException {
        DBResultSet dbrs = null;
        long oid = 0;
        try {
            if (!oidSkpdMain.equals("") && !oidSkpdMain.equals("0") && !NoReg.equals("")) {
                String SqlUpdate = "";
                try {
                Connection connection = null;
                connection = getConnection();
                SqlUpdate = "UPDATE "
                        + "`"+TBL_REKLAME_SKPD_MAIN+"` "
                        + "SET `"+fieldNames[FLD_NOMER_REGISTER]+"` = "+NoReg+" "
                        + "WHERE "
                        + "`"+fieldNames[FLD_SKPD_MAIN_ID]+"` = "+oidSkpdMain+"";
                    DBHandler.execUpdate(SqlUpdate);
                } catch (Exception e) {

                }
            }
            oid = Long.valueOf(oidSkpdMain);
        } catch (Exception e) {
            System.out.println("Exc in getListAP >>> " + e.toString());
        } finally {
            DBResultSet.close(dbrs);
        }
        return oid;
    }
    
    public static Vector listSudahBayar(int limitStart, int recordToGet, String whereClause, String order) {
        Vector lists = new Vector();
        DBResultSet dbrs = null;
        try {
            String sql = "SELECT * FROM " + TBL_REKLAME_SKPD_MAIN;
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
                ReklameSkpdMain entReklameSkpdMain = new ReklameSkpdMain();
                resultToObject(rs, entReklameSkpdMain);
                lists.add(entReklameSkpdMain);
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

    public static boolean checkOID(long entReklameSkpdMainId) {
        DBResultSet dbrs = null;
        boolean result = false;
        try {
            String sql = "SELECT * FROM " + TBL_REKLAME_SKPD_MAIN + " WHERE "
                    + PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_SKPD_MAIN_ID] + " = " + entReklameSkpdMainId;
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
            String sql = "SELECT COUNT(" + PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_SKPD_MAIN_ID] + ") FROM " + TBL_REKLAME_SKPD_MAIN;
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
                    ReklameSkpdMain entReklameSkpdMain = (ReklameSkpdMain) list.get(ls);
                    if (oid == entReklameSkpdMain.getOID()) {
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
    
    public static Vector getByChildSkpd(int limitStart, int recordToGet, String whereClause, String order) {
        Vector lists = new Vector();
        DBResultSet dbrs = null;
        try {
            String sql = ""+
                        "SELECT\n" +
                        " tbmain.*\n" +
                        "FROM \n" +
                        "`reklame_skpd_main` tbmain\n" +
                        "INNER JOIN `reklame_jbb` tbjbb \n" +
                        " ON `tbjbb`.`SKPD_MAIN_ID` =  `tbmain`.`SKPD_MAIN_ID`\n" +
                        "INNER JOIN `reklame_denda` tbdenda\n" +
                        " ON `tbdenda`.`SKPD_MAIN_ID` = `tbmain`.`SKPD_MAIN_ID`";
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
                ReklameSkpdMain entReklameSkpdMain = new ReklameSkpdMain();
                resultToObject(rs, entReklameSkpdMain);
                lists.add(entReklameSkpdMain);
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
     * mencari no tagihan berdasarkan No WP untuk reklame
     * @param limitStart
     * @param recordToGet
     * @param whereClause
     * @param order
     * @return 
     */
    public static JSONArray getNoTghByNoWp(int limitStart, int recordToGet, String whereClause, String order) {
        JSONArray lists = new JSONArray();
        DBResultSet dbrs = null;
        try {
            String sql = ""+
                        "select\n" +
                        "NOMER_PAJAK,\n" +
                        "KODE_ID_ESPTPD\n" +
                        "from(\n" +
                        "select\n" +
                        "rekMain.`NOMER_PAJAK`,\n" +
                        "pjk.`KODE_ID_ESPTPD`\n" +
                        "from `view_e_sptpd` pjk\n" +
                        "inner join `reklame_skpd_main` rekMain\n" +
                        " on `rekMain`.`KODE_SKPD` = pjk.`KODE_ID_ESPTPD`\n" +
                        " union\n" +
                        "SELECT\n" +
                        "rekMain.`NOMER_PAJAK`,\n" +
                        "pjk.`KODE_ID_ESPTPD`\n" +
                        "FROM `view_e_sptpd` pjk\n" +
                        "INNER JOIN `reklame_denda` denda\n" +
                        " ON `denda`.`KODE_SKPD_DENDA` = pjk.`KODE_ID_ESPTPD`\n" +
                        "INNER JOIN `reklame_skpd_main` rekMain\n" +
                        " ON `rekMain`.`SKPD_MAIN_ID` = denda.`SKPD_MAIN_ID`\n" +
                        " union\n" +
                        "SELECT\n" +
                        "rekMain.`NOMER_PAJAK`,\n" +
                        "pjk.`KODE_ID_ESPTPD`\n" +
                        "FROM `view_e_sptpd` pjk\n" +
                        "INNER JOIN `reklame_jbb` jbb\n" +
                        " ON `jbb`.`KODE_SKPD` = pjk.`KODE_ID_ESPTPD`\n" +
                        "INNER JOIN `reklame_skpd_main` rekMain\n" +
                        " ON `rekMain`.`SKPD_MAIN_ID` = jbb.`SKPD_MAIN_ID`\n" +
                        " ) view_e_sptpd";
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
                data.put("NOPAJAK", rs.getString(1));
                data.put("KODESPTPD", rs.getString(2));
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
    
    //untuk mencari kode bayar menggunakan reklame main 
    //mendapatkan Reklame pajak, denda ,jbb
    public static JSONArray getKodePajakByRekMain(int limitStart, int recordToGet, String whereClause, String order) {
        JSONArray lists = new JSONArray();
        DBResultSet dbrs = null;
        try {
            String sql = ""+
                        "select\n" +
                        "SKPD_MAIN_ID,\n" +
                        "KODE_ID_ESPTPD\n" +
                        "from(\n" +
                        "select\n" +
                        "rekmain.`SKPD_MAIN_ID`,\n" +
                        "tgh.`KODE_ID_ESPTPD`\n" +
                        "from \n" +
                        "`reklame_skpd_main` rekmain\n" +
                        "inner join `view_e_sptpd` tgh\n" +
                        " on tgh.`KODE_ID_ESPTPD` = rekmain.`KODE_SKPD`\n" +
                        "\n" +
                        " UNION\n" +
                        "SELECT\n" +
                        "rekmain.`SKPD_MAIN_ID`,\n" +
                        "tgh.`KODE_ID_ESPTPD`\n" +
                        "FROM \n" +
                        "`reklame_skpd_main` rekmain\n" +
                        "INNER JOIN `reklame_denda` rekdenda\n" +
                        " ON rekdenda.`SKPD_MAIN_ID` = rekmain.`SKPD_MAIN_ID`\n" +
                        "INNER JOIN `view_e_sptpd` tgh\n" +
                        " ON tgh.`KODE_ID_ESPTPD` = rekdenda.`KODE_SKPD_DENDA` \n" +
                        "\n" +
                        "union\n" +
                        "SELECT\n" +
                        "rekmain.`SKPD_MAIN_ID`,\n" +
                        "tgh.`KODE_ID_ESPTPD`\n" +
                        "FROM \n" +
                        "`reklame_skpd_main` rekmain\n" +
                        "INNER JOIN `reklame_jbb` rekjbb\n" +
                        " ON rekjbb.`SKPD_MAIN_ID` = rekmain.`SKPD_MAIN_ID`\n" +
                        "INNER JOIN `view_e_sptpd` tgh\n" +
                        " ON tgh.`KODE_ID_ESPTPD` = rekjbb.`KODE_SKPD`\n" +
                        " \n" +
                        " )view_e_sptpd";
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
                data.put("IDREKMAIN", rs.getString(1));
                data.put("KODESPTPD", rs.getString(2));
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
    
    //undate reklame main
    //pada isi,lokasi kecamatan dan kelurahan
    public static synchronized long updateRekMain(ReklameSkpdMain rekUpdate,String whereClause) throws DBException {
        DBResultSet dbrs = null;
        SimpleDateFormat date = new SimpleDateFormat("yyyy-MM-dd");
        long oid = 0;
        try {
            String SqlUpdate = "";
            try {
            Connection connection = null;
            connection = getConnection();
            SqlUpdate = "UPDATE `reklame_skpd_main` rekmain "+
                        "SET\n" +
                        "rekmain.`KEC_ID` = '"+rekUpdate.getKec_id()+"',\n" +
                        "rekmain.`KEL_ID` = '"+rekUpdate.getKel_id()+"',\n" +
                        "rekmain.`LOKASI` = '"+rekUpdate.getLokasi()+"',\n" +
                        "rekmain.`REG_DATE` = '"+date.format(rekUpdate.getReg_date())+"',\n" +
                        "rekmain.`EDIT_DATE` = '"+date.format(rekUpdate.getReg_date())+"',\n" +
                        "rekmain.`REKLAME_ISI` = '"+rekUpdate.getReklame_isi()+"',\n" +
                    
                        "rekmain.`TANGGAL_MULAI_IJIN` = '"+Formater.formatDate(rekUpdate.getTanggal_mulai_ijin(), "yyyy-MM-dd")+"',\n" +
                        "rekmain.`TANGGAL_SELESAI_IJIN` = '"+Formater.formatDate(rekUpdate.getTanggal_selesai_ijin(), "yyyy-MM-dd")+"'\n" +
                        "WHERE\n" +whereClause;
                DBHandler.execUpdate(SqlUpdate);
            } catch (Exception e) {
                System.out.print(e.getMessage());
            }
            oid = Long.valueOf(rekUpdate.getOID());
        } catch (Exception e) {
            System.out.println("Exc in getListAP >>> " + e.toString());
        } finally {
            DBResultSet.close(dbrs);
        }
        return oid;
    }
    
    //update Nama pemohon
    //this function only edit nama pemohon
    public static synchronized long updateNamaPemo(ReklameSkpdMain rekUpdate,String whereClause) throws DBException {
        DBResultSet dbrs = null;
        SimpleDateFormat date = new SimpleDateFormat("yyyy-MM-dd");
        long oid = 0;
        try {
            String SqlUpdate = "";
            try {
            Connection connection = null;
            connection = getConnection();
            SqlUpdate = "UPDATE `reklame_skpd_main` rekmain "+
                        "SET\n" +
                        "rekmain.`NAMA_PEMOHON` = '"+rekUpdate.getNamaPemohon()+"'\n" +
                        ",rekmain.`ALAMAT_PEMOHON` = '"+rekUpdate.getAlamatPemohon()+"'\n" +
                        "WHERE\n" +whereClause;
                DBHandler.execUpdate(SqlUpdate);
            } catch (Exception e) {
                System.out.print(e.getMessage());
            }
            oid = Long.valueOf(rekUpdate.getOID());
        } catch (Exception e) {
            System.out.println("Exc in getListAP >>> " + e.toString());
        } finally {
            DBResultSet.close(dbrs);
        }
        return oid;
    }
    
    //mencari tagihan baru berdasarkan kode wp
    public static JSONArray getTagihanNew(int limitStart, int recordToGet, String whereClause, String order) {
        JSONArray lists = new JSONArray();
        DBResultSet dbrs = null;
        try {
            String sql = ""+
                        "SELECT\n" +
                        "NOWP,\n" +
                        "IFNULL(SUM(pajak),0),\n" +
                        "IFNULL(SUM(denda),0),\n" +
                        "IFNULL(SUM(jbb),0)\n" +
                        "FROM(\n" +
                        "SELECT\n" +
                        "main.`NOMER_PAJAK` AS NOWP,\n" +
                        "pajak.`HARUS_DIBAYAR` AS pajak,\n" +
                        "0 AS denda,\n" +
                        "0 AS jbb\n" +
                        "FROM\n" +
                        "`reklame_skpd_main` main\n" +
                        "INNER JOIN `view_e_sptpd` pajak\n" +
                        " ON `main`.`KODE_SKPD` = `pajak`.`KODE_ID_ESPTPD`\n";
            if (whereClause != null && whereClause.length() > 0) {
                sql = sql + " WHERE " + whereClause;
            }
            sql +=      " \n" +
                        "UNION\n" +
                        "SELECT\n" +
                        "main.`NOMER_PAJAK` AS NOWP,\n" +
                        "0 AS pajak,\n" +
                        "pajak.`HARUS_DIBAYAR` AS denda,\n" +
                        "0 AS jbb\n" +
                        "FROM\n" +
                        "`reklame_denda` denda\n" +
                        "INNER JOIN `reklame_skpd_main` main\n" +
                        " ON `main`.`SKPD_MAIN_ID` = denda.`SKPD_MAIN_ID`\n" +
                        "INNER JOIN `view_e_sptpd` pajak\n" +
                        " ON denda.`KODE_SKPD_DENDA` = `pajak`.`KODE_ID_ESPTPD`\n";
            if (whereClause != null && whereClause.length() > 0) {
                sql = sql + " WHERE " + whereClause;
            }
            sql +=      " \n" +
                        " UNION\n" +
                        "SELECT\n" +
                        "main.`NOMER_PAJAK` AS NOWP,\n" +
                        "0 AS pajak,\n" +
                        "0 AS denda,\n" +
                        "pajak.`HARUS_DIBAYAR` AS jbb\n" +
                        "FROM\n" +
                        "`reklame_jbb` jbb\n" +
                        "INNER JOIN `reklame_skpd_main` main\n" +
                        " ON `main`.`SKPD_MAIN_ID` = jbb.`SKPD_MAIN_ID`\n" +
                        "INNER JOIN `view_e_sptpd` pajak\n" +
                        " ON jbb.`KODE_SKPD` = `pajak`.`KODE_ID_ESPTPD`\n";
            if (whereClause != null && whereClause.length() > 0) {
                sql = sql + " WHERE " + whereClause;
            }
            sql +=       " )view_e_sptpd";
            
            dbrs = DBHandler.execQueryResult(sql);
            ResultSet rs = dbrs.getResultSet();
            while (rs.next()) {
                JSONObject data =  new JSONObject();
                data.put("NOPAJAK", rs.getString(1));
                data.put("PAJAK", rs.getString(2));
                data.put("DENDA", rs.getString(3));
                data.put("JBB", rs.getString(4));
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
     * Menghitung jumlah reklame per nomer Wp
     * @param badanId
     * @return
     * @throws DBException 
     */
    public static int countReklame(Long badanId) throws DBException {
        DBResultSet dbrs = null;
        int data = 0;
        String sql = "";
        try {
            sql =     "SELECT\n" +
                            "SUM(JUMLAH)\n" +
                            "FROM(\n" +
                            "SELECT`detail`.`JUMLAH`\n" +
                            "FROM\n" +
                            "`reklame_skpd_detail` detail \n" +
                            "INNER JOIN (SELECT * FROM `reklame_skpd_main` WHERE `BADAN_ID` = '"+badanId+"' GROUP BY `NOMER_PAJAK`) AS rkmain\n" +
                            "ON `rkmain`.`SKPD_MAIN_ID` = detail.`SKPD_MAIN_ID`" +
                            "WHERE rkmain.`BADAN_ID` = '"+badanId+"'\n" +
                            ") AS DATA";
            dbrs = DBHandler.execQueryResult(sql);
            ResultSet rs = dbrs.getResultSet();
            while (rs.next()) {
                data = rs.getInt(1);
            }
        } catch (Exception e) {
            System.out.print(e.getMessage());
        }
        return data;
    }
    
    /**
     * get data kepemilikan berdasarkan badan id
     * @param badanId
     * @return
     * @throws DBException 
     */
    public static Vector getDataKepemilikan(String where, String order, long badanId) throws DBException {
        DBResultSet dbrs = null;
        
        Vector data = new Vector();
        String sql = "";
        try {
            sql =       "SELECT\n" +
                        "main.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_BADAN_ID]+"`,\n" +
                        "detail.`"+PstReklameSkpdDetail.fieldNames[PstReklameSkpdDetail.FLD_ID_KEC]+"`,\n" +
                        "kec.`"+PstKecamatan.fieldNames[PstKecamatan.FLD_NM_KECAMATAN]+"`,\n" +
                        "detail.`"+PstReklameSkpdDetail.fieldNames[PstReklameSkpdDetail.FLD_ID_KEL]+"`,\n" +
                        "kel.`"+PstKelurahan.fieldNames[PstKelurahan.FLD_NM_KELURAHAN]+"`,\n" +
                        "detail.`"+PstReklameSkpdDetail.fieldNames[PstReklameSkpdDetail.FLD_LOKASI_PEMASANGAN]+"`,\n" +
                        "detail.`"+PstReklameSkpdDetail.fieldNames[PstReklameSkpdDetail.FLD_PANJANG]+"`,\n" +
                        "detail.`"+PstReklameSkpdDetail.fieldNames[PstReklameSkpdDetail.FLD_LEBAR]+"`,\n" +
                        "detail.`"+PstReklameSkpdDetail.fieldNames[PstReklameSkpdDetail.FLD_SISI]+"`,\n" +
                        "detail.`"+PstReklameSkpdDetail.fieldNames[PstReklameSkpdDetail.FLD_JUMLAH]+"`\n" +
                        "\n" +
                        "FROM `"+PstReklameSkpdDetail.TBL_REKLAME_SKPD_DETAIL+"` detail\n" +
                        "INNER JOIN (SELECT*FROM `reklame_skpd_main` main WHERE `BADAN_ID` = '"+badanId+"' GROUP BY NOMER_PAJAK) AS main\n" +
                        "ON main.`SKPD_MAIN_ID` = detail.`SKPD_MAIN_ID`\n" +
                        "INNER JOIN `"+PstKecamatan.TBL_HR_KECAMATAN+"` kec\n" +
                        "ON kec.`ID_KECAM` = detail.`ID_KEC`\n" +
                        "INNER JOIN `"+PstKelurahan.TBL_HR_KELURAHAN+"` kel\n" +
                        "ON kel.`ID_KELURAHAN` = detail.`ID_KEL`\n";
            if(!where.equals("")){
                sql += " WHERE "+where;
            }
            if(!order.equals("")){
                sql += " "+order;
            }
            dbrs = DBHandler.execQueryResult(sql); 
            ResultSet rs = dbrs.getResultSet();
            while (rs.next()) {
                HashMap<String,String> dataRek = new HashMap<>();
                dataRek.put("BADANID", rs.getString(1));
                dataRek.put("IDKEC", rs.getString(2));
                dataRek.put("NMKEC", rs.getString(3));
                dataRek.put("IDKEL", rs.getString(4));
                dataRek.put("NMKEL", rs.getString(5));
                dataRek.put("LOKASI", rs.getString(6));
                dataRek.put("PANJANG", rs.getString(7));
                dataRek.put("LEBAR", rs.getString(8));
                dataRek.put("SISI", rs.getString(9));
                dataRek.put("JUMLAH", rs.getString(10));
                data.add(dataRek);
            }
        } catch (Exception e) {
            System.out.print(e.getMessage());
        }
        return data;
    }
    
    /**
     * get status reklame turun atau sudah pengembalian
     * @param where
     * @param order
     * @param badanId
     * @return
     * @throws DBException 
     */ 
    public static String getStsRek(String noWp, String idWp) throws DBException {
        DBResultSet dbrs = null;
        
        String data = "";
        String sql = "";
        try {
            sql =   "SELECT\n" +
                    "IF(!ISNULL(p.ID_SKPD_TURUN),\"PENGEMBALIAN\",\"TURUN\") AS STS,\n" +
                    "p.ID_SKPD_TURUN\n" +
                    "FROM reklame_skpd_main main\n" +
                    "LEFT JOIN reklame_jbb_return p\n" +
                    " ON main.SKPD_MAIN_ID = p.ID_SKPD_TURUN\n" +
                    "WHERE main.NOMER_PAJAK = '"+noWp+"'\n" +
                    "AND main.`BADAN_ID` = '"+idWp+"'\n" +
                    "AND main.`STATUS` = 3";
            
            dbrs = DBHandler.execQueryResult(sql); 
            ResultSet rs = dbrs.getResultSet();
            while (rs.next()) {
                data = "("+rs.getString("STS")+")";
            }
        } catch (Exception e) {
            System.out.print(e.getMessage());
        }
        return data;
    }
}
