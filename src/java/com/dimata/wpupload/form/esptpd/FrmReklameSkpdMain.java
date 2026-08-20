package com.dimata.wpupload.form.esptpd;

import com.dimata.qdep.form.FRMHandler;
import com.dimata.qdep.form.FRMQueryString;
import com.dimata.qdep.form.I_FRMInterface;
import com.dimata.qdep.form.I_FRMType;
import com.dimata.wpupload.entity.esptpd.ReklameSkpdMain;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import javax.servlet.http.HttpServletRequest;

public class FrmReklameSkpdMain extends FRMHandler implements I_FRMInterface, I_FRMType {

    private ReklameSkpdMain entReklameSkpdMain;
    public static final String FRM_NAME_REKLAME_SKPD_MAIN = "FRM_NAME_REKLAME_SKPD_MAIN";
    public static final int FRM_FIELD_SKPD_MAIN_ID = 0;
    public static final int FRM_FIELD_KODE_SKPD = 1;
    public static final int FRM_FIELD_BADAN_ID = 2;
    public static final int FRM_FIELD_JENIS_PERMOHONAN = 3;
    public static final int FRM_FIELD_DURASI = 4;
    public static final int FRM_FIELD_REK_PERIODE_ID = 5;
    public static final int FRM_FIELD_TANGGAL_MULAI_IJIN = 6;
    public static final int FRM_FIELD_TANGGAL_SELESAI_IJIN = 7;
    public static final int FRM_FIELD_REKLAME_ISI = 8;
    public static final int FRM_FIELD_KEC_ID = 9;
    
    public static final int FRM_FIELD_LOKASI = 10;
    public static final int FRM_FIELD_KELAS_JALAN = 11;
    public static final int FRM_FIELD_JUMLAH = 12;
    public static final int FRM_FIELD_REG_DATE = 13;
    public static final int FRM_FIELD_EDIT_DATE = 14;
    public static final int FRM_FIELD_NILAI_STRATEGIS = 15;
    public static final int FRM_FIELD_NOMER_PAJAK = 16;//add 2017132
    public static final int FRM_FIELD_STATUS = 17;//add 2017132
    public static final int FRM_FIELD_SKPDKB_KD_PARENT = 18;//add 2017132
    public static final int FRM_FIELD_NOMER_REGISTER = 19;//add 2017132
    
    public static final int FRM_FIELD_KEL_ID = 20;
    public static final int FRM_FIELD_TGL_PASANG_REK = 21;
    public static final int FRM_FIELD_ID_KATEGORI = 22;
    public static final int FRM_FIELD_NAMA_PEMOHON = 23;
    public static final int FRM_FIELD_ALAMAT_PEMOHON = 24;
    
    public static final int FRM_FIELD_ID_MAIN_SKPD_PARENT = 25;

    public static String[] fieldNames = {
        "FRM_FIELD_SKPD_MAIN_ID",
        "FRM_FIELD_KODE_SKPD",
        "FRM_FIELD_BADAN_ID",
        "FRM_FIELD_JENIS_PERMOHONAN",
        "FRM_FIELD_DURASI",
        "FRM_FIELD_REK_PERIODE_ID",
        "FRM_FIELD_TANGGAL_MULAI_IJIN",
        "FRM_FIELD_TANGGAL_SELESAI_IJIN",
        "FRM_FIELD_REKLAME_ISI",
        "FRM_FIELD_KEC_ID",
        "FRM_FIELD_LOKASI",
        "FRM_FIELD_KELAS_JALAN",
        "FRM_FIELD_JUMLAH",
        "FRM_FIELD_REG_DATE",
        "FRM_FIELD_EDIT_DATE",
        "FRM_FIELD_NILAI_STRATEGIS",
        "FRM_FIELD_NOMER_PAJAK",//add 2017132
        "FRM_FIELD_STATUS",//add 2017132
        "FRM_FIELD_SKPDKB_KD_PARENT",//add 2017132
        "FRM_FIELD_NOMER_REGISTER",//add 2017132
        "FRM_FIELD_KEL_ID",
        
        "FRM_FIELD_TGL_PASANG_REK",
        "FRM_FIELD_ID_KATEGORI",
        "FRM_FIELD_NAMA_PEMOHON",
        "FRM_FIELD_ALAMAT_PEMOHON",
        
        "FRM_FIELD_ID_MAIN_SKPD_PARENT"
    };

    public static int[] fieldTypes = {
        TYPE_LONG,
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
        TYPE_LONG,//add 2017132
        TYPE_LONG,//add 2017132
        TYPE_LONG,//add 2017132
        
        TYPE_LONG,//add 2017132
        TYPE_DATE,
        TYPE_LONG,
        TYPE_STRING,
        TYPE_STRING,
        
        TYPE_LONG
    };

    public FrmReklameSkpdMain() {
    }

    public FrmReklameSkpdMain(ReklameSkpdMain entReklameSkpdMain) {
        this.entReklameSkpdMain = entReklameSkpdMain;
    }

    public FrmReklameSkpdMain(HttpServletRequest request, ReklameSkpdMain entReklameSkpdMain) {
        super(new FrmReklameSkpdMain(entReklameSkpdMain), request);
        this.entReklameSkpdMain = entReklameSkpdMain;
    }

    public String getFormName() {
        return FRM_NAME_REKLAME_SKPD_MAIN;
    }

    public int[] getFieldTypes() {
        return fieldTypes;
    }

    public String[] getFieldNames() {
        return fieldNames;
    }

    public int getFieldSize() {
        return fieldNames.length;
    }

    public ReklameSkpdMain getEntityObject() {
        return entReklameSkpdMain;
    }

    public void requestEntityObject(ReklameSkpdMain entReklameSkpdMain,HttpServletRequest request) {
        try {
            this.requestParam();
            entReklameSkpdMain.setSkpd_main_id(getLong(FRM_FIELD_SKPD_MAIN_ID));
            entReklameSkpdMain.setKode_skpd(getLong(FRM_FIELD_KODE_SKPD));
            entReklameSkpdMain.setBadan_id(getLong(FRM_FIELD_BADAN_ID));
            entReklameSkpdMain.setJenis_permohonan(getInt(FRM_FIELD_JENIS_PERMOHONAN));
            entReklameSkpdMain.setDurasi(getInt(FRM_FIELD_DURASI));
            entReklameSkpdMain.setRek_periode_id(getLong(FRM_FIELD_REK_PERIODE_ID));
            DateFormat format = new SimpleDateFormat("yyyy-MM-dd");
            
            String startDate = FRMQueryString.requestString(request,FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_TANGGAL_MULAI_IJIN]);
            Date CstartDate = format.parse(startDate);
            String endDate = FRMQueryString.requestString(request,FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_TANGGAL_SELESAI_IJIN]);
            Date CendDate = format.parse(endDate);
            entReklameSkpdMain.setTanggal_mulai_ijin(CstartDate);
            entReklameSkpdMain.setTanggal_selesai_ijin(CendDate);
            entReklameSkpdMain.setReklame_isi(getString(FRM_FIELD_REKLAME_ISI));
            entReklameSkpdMain.setKec_id(getLong(FRM_FIELD_KEC_ID));
            entReklameSkpdMain.setLokasi(getString(FRM_FIELD_LOKASI));
            entReklameSkpdMain.setKelas_jalan(getInt(FRM_FIELD_KELAS_JALAN));
            entReklameSkpdMain.setJumlah(getFloat(FRM_FIELD_JUMLAH));
            
            //set date
            String fldTglRek = FRMQueryString.requestString(request,FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_TGL_PASANG_REK]);
            Date tglRek = format.parse(fldTglRek);
            entReklameSkpdMain.setReg_date(tglRek);
            entReklameSkpdMain.setEdit_date(tglRek);
            
            entReklameSkpdMain.setNilai_strategis(getInt(FRM_FIELD_NILAI_STRATEGIS));
            entReklameSkpdMain.setNomer_pajak(getLong(FRM_FIELD_NOMER_PAJAK));
            entReklameSkpdMain.setStatus(getLong(FRM_FIELD_STATUS));
            entReklameSkpdMain.setNomer_register(getLong(FRM_FIELD_NOMER_REGISTER));
            entReklameSkpdMain.setKel_id(getLong(FRM_FIELD_KEL_ID));
            entReklameSkpdMain.setId_kategori(getLong(FRM_FIELD_ID_KATEGORI));
            
            String useTglPasang = FRMQueryString.requestString(request,"useTglPasang");
            if(!useTglPasang.equals("")){
                String tanggalPasang = FRMQueryString.requestString(request,FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_TGL_PASANG_REK]);
                Date parseTglPasang = format.parse(tanggalPasang);
                entReklameSkpdMain.setTgl_pasang_rek(parseTglPasang);
            }
            entReklameSkpdMain.setNamaPemohon(getString(FRM_FIELD_NAMA_PEMOHON));
            entReklameSkpdMain.setAlamatPemohon(getString(FRM_FIELD_ALAMAT_PEMOHON));
            entReklameSkpdMain.setSkpd_main_id(getLong(FRM_FIELD_ID_MAIN_SKPD_PARENT));
        } catch (Exception e) {
            System.out.println("Error on requestEntityObject : " + e.toString());
        }
    }

}
