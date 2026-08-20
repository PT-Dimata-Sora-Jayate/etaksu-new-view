package com.dimata.eSptpd.form.pendaftaran;

import com.dimata.eSptpd.entity.pendaftaran.Pendaftaran;
import com.dimata.qdep.form.FRMHandler;
import com.dimata.qdep.form.I_FRMInterface;
import com.dimata.qdep.form.I_FRMType;
import javax.servlet.http.HttpServletRequest;

public class FrmPendaftaran extends FRMHandler implements I_FRMInterface, I_FRMType {

    private Pendaftaran entPendaftaran;
    public static final String FRM_NAME_PENDAFTARAN = "FRM_NAME_PENDAFTARAN";
    public static final int FRM_FIELD_NOMOR = 0;
    public static final int FRM_FIELD_NPWPD = 1;
    public static final int FRM_FIELD_NAMA_USAHA = 2;
    public static final int FRM_FIELD_MEREK_USAHA = 3;
    public static final int FRM_FIELD_KD_KAB_USAHA = 4;
    public static final int FRM_FIELD_KD_KEC_USAHA = 5;
    public static final int FRM_FIELD_KD_KEL_USAHA = 6;
    public static final int FRM_FIELD_KD_BR_USAHA = 7;
    public static final int FRM_FIELD_ALAMAT_USAHA = 8;
    public static final int FRM_FIELD_TLP_USAHA = 9;
    public static final int FRM_FIELD_KODE_POS_USAHA = 10;
    public static final int FRM_FIELD_BIDANG_USAHA = 11;
    public static final int FRM_FIELD_NAMA_PEMILIK = 12;
    public static final int FRM_FIELD_JABATAN = 13;
    public static final int FRM_FIELD_ALAMAT = 14;
    public static final int FRM_FIELD_TLP_PEMILIK = 15;
    public static final int FRM_FIELD_TMT = 16;
    public static final int FRM_FIELD_TGL_DAFTAR = 17;
    public static final int FRM_FIELD_JML_KAMAR = 18;
    public static final int FRM_FIELD_HRG_KAMAR = 19;
    public static final int FRM_FIELD_JML_MEJA = 20;
    public static final int FRM_FIELD_JML_KURSI = 21;
    public static final int FRM_FIELD_HARGA_PORSI = 22;
    public static final int FRM_FIELD_RATA2_SEWA = 23;
    public static final int FRM_FIELD_PENJUALAN = 24;
    public static final int FRM_FIELD_STATUS = 25;
    public static final int FRM_FIELD_TGL = 26;
    public static final int FRM_FIELD_PASSWORD = 27;

    public static String[] fieldNames = {
        "FRM_FIELD_NOMOR",
        "FRM_FIELD_NPWPD",
        "FRM_FIELD_NAMA_USAHA",
        "FRM_FIELD_MEREK_USAHA",
        "FRM_FIELD_KD_KAB_USAHA",
        "FRM_FIELD_KD_KEC_USAHA",
        "FRM_FIELD_KD_KEL_USAHA",
        "FRM_FIELD_KD_BR_USAHA",
        "FRM_FIELD_ALAMAT_USAHA",
        "FRM_FIELD_TLP_USAHA",
        "FRM_FIELD_KODE_POS_USAHA",
        "FRM_FIELD_BIDANG_USAHA",
        "FRM_FIELD_NAMA_PEMILIK",
        "FRM_FIELD_JABATAN",
        "FRM_FIELD_ALAMAT",
        "FRM_FIELD_TLP_PEMILIK",
        "FRM_FIELD_TMT",
        "FRM_FIELD_TGL_DAFTAR",
        "FRM_FIELD_JML_KAMAR",
        "FRM_FIELD_HRG_KAMAR",
        "FRM_FIELD_JML_MEJA",
        "FRM_FIELD_JML_KURSI",
        "FRM_FIELD_HARGA_PORSI",
        "FRM_FIELD_RATA2_SEWA",
        "FRM_FIELD_PENJUALAN",
        "FRM_FIELD_STATUS",
        "FRM_FIELD_TGL",
        "FRM_FIELD_PASSWORD"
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
        TYPE_STRING,
        TYPE_STRING,
        TYPE_STRING,
        TYPE_STRING,
        TYPE_STRING,
        TYPE_STRING,
        TYPE_STRING,
        TYPE_DATE,
        TYPE_DATE,
        TYPE_INT,
        TYPE_INT,
        TYPE_INT,
        TYPE_INT,
        TYPE_FLOAT,
        TYPE_FLOAT,
        TYPE_FLOAT,
        TYPE_STRING,
        TYPE_DATE,
        TYPE_STRING
    };

    public FrmPendaftaran() {
    }

    public FrmPendaftaran(Pendaftaran entPendaftaran) {
        this.entPendaftaran = entPendaftaran;
    }

    public FrmPendaftaran(HttpServletRequest request, Pendaftaran entPendaftaran) {
        super(new FrmPendaftaran(entPendaftaran), request);
        this.entPendaftaran = entPendaftaran;
    }

    public String getFormName() {
        return FRM_NAME_PENDAFTARAN;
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

    public Pendaftaran getEntityObject() {
        return entPendaftaran;
    }

    public void requestEntityObject(Pendaftaran entPendaftaran) {
        try {
            this.requestParam();
            entPendaftaran.setNomor(getLong(FRM_FIELD_NOMOR));
            entPendaftaran.setNpwpd(getString(FRM_FIELD_NPWPD));
            entPendaftaran.setNama_usaha(getString(FRM_FIELD_NAMA_USAHA));
            entPendaftaran.setMerek_usaha(getString(FRM_FIELD_MEREK_USAHA));
            entPendaftaran.setKd_kab_usaha(getString(FRM_FIELD_KD_KAB_USAHA));
            entPendaftaran.setKd_kec_usaha(getString(FRM_FIELD_KD_KEC_USAHA));
            entPendaftaran.setKd_kel_usaha(getString(FRM_FIELD_KD_KEL_USAHA));
            entPendaftaran.setKd_br_usaha(getString(FRM_FIELD_KD_BR_USAHA));
            entPendaftaran.setAlamat_usaha(getString(FRM_FIELD_ALAMAT_USAHA));
            entPendaftaran.setTlp_usaha(getString(FRM_FIELD_TLP_USAHA));
            entPendaftaran.setKode_pos_usaha(getString(FRM_FIELD_KODE_POS_USAHA));
            entPendaftaran.setBidang_usaha(getString(FRM_FIELD_BIDANG_USAHA));
            entPendaftaran.setNama_pemilik(getString(FRM_FIELD_NAMA_PEMILIK));
            entPendaftaran.setJabatan(getString(FRM_FIELD_JABATAN));
            entPendaftaran.setAlamat(getString(FRM_FIELD_ALAMAT));
            entPendaftaran.setTlp_pemilik(getString(FRM_FIELD_TLP_PEMILIK));
            entPendaftaran.setTmt(getDate(FRM_FIELD_TMT));
            entPendaftaran.setTgl_daftar(getDate(FRM_FIELD_TGL_DAFTAR));
            entPendaftaran.setJml_kamar(getInt(FRM_FIELD_JML_KAMAR));
            entPendaftaran.setHrg_kamar(getInt(FRM_FIELD_HRG_KAMAR));
            entPendaftaran.setJml_meja(getInt(FRM_FIELD_JML_MEJA));
            entPendaftaran.setJml_kursi(getInt(FRM_FIELD_JML_KURSI));
            entPendaftaran.setHarga_porsi(getFloat(FRM_FIELD_HARGA_PORSI));
            entPendaftaran.setRata2_sewa(getFloat(FRM_FIELD_RATA2_SEWA));
            entPendaftaran.setPenjualan(getFloat(FRM_FIELD_PENJUALAN));
            entPendaftaran.setStatus(getString(FRM_FIELD_STATUS));
            entPendaftaran.setTgl(getDate(FRM_FIELD_TGL));
            entPendaftaran.setPassword(getString(FRM_FIELD_PASSWORD));
        } catch (Exception e) {
            System.out.println("Error on requestEntityObject : " + e.toString());
        }
    }

}
