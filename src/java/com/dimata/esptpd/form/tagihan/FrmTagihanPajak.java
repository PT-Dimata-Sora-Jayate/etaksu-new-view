package com.dimata.esptpd.form.tagihan;


import com.dimata.qdep.form.FRMHandler;
import com.dimata.qdep.form.I_FRMInterface;
import com.dimata.qdep.form.I_FRMType;
import com.dimata.esptpd.entity.tagihan.TagihanPajak;
import javax.servlet.http.HttpServletRequest;

public class FrmTagihanPajak extends FRMHandler implements I_FRMInterface, I_FRMType {

    private TagihanPajak entTagihanPajak;
    public static final String FRM_NAME_TAGIHANPAJAK = "FRM_NAME_TAGIHANPAJAK";
    public static final int FRM_FIELD_NO = 0;
    public static final int FRM_FIELD_KODE_ID_ESPTPD = 1;
    public static final int FRM_FIELD_KODE_ID = 2;
    public static final int FRM_FIELD_NPWPD = 3;
    public static final int FRM_FIELD_NAMA = 4;
    public static final int FRM_FIELD_JENIS_USAHA = 5;
    public static final int FRM_FIELD_ALAMAT = 6;
    public static final int FRM_FIELD_BULAN = 7;
    public static final int FRM_FIELD_TAHUN = 8;
    public static final int FRM_FIELD_JATUH_TEMPO = 9;
    public static final int FRM_FIELD_TAGIHAN_PAJAK = 10;
    public static final int FRM_FIELD_TAGIHAN_ADMIN = 11;
    public static final int FRM_FIELD_TAGIHAN_DENDA = 12;
    public static final int FRM_FIELD_JUMLAH = 13;
    public static final int FRM_FIELD_WAKTU = 14;
    public static final int FRM_FIELD_STATUS = 15;

    public static String[] fieldNames = {
        "FRM_FIELD_NO",
        "FRM_FIELD_KODE_ID_ESPTPD",
        "FRM_FIELD_KODE_ID",
        "FRM_FIELD_NPWPD",
        "FRM_FIELD_NAMA",
        "FRM_FIELD_JENIS_USAHA",
        "FRM_FIELD_ALAMAT",
        "FRM_FIELD_BULAN",
        "FRM_FIELD_TAHUN",
        "FRM_FIELD_JATUH_TEMPO",
        "FRM_FIELD_TAGIHAN_PAJAK",
        "FRM_FIELD_TAGIHAN_ADMIN",
        "FRM_FIELD_TAGIHAN_DENDA",
        "FRM_FIELD_JUMLAH",
        "FRM_FIELD_WAKTU",
        "FRM_FIELD_STATUS"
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

    public FrmTagihanPajak() {
    }

    public FrmTagihanPajak(TagihanPajak entTagihanPajak) {
        this.entTagihanPajak = entTagihanPajak;
    }

    public FrmTagihanPajak(HttpServletRequest request, TagihanPajak entTagihanPajak) {
        super(new FrmTagihanPajak(entTagihanPajak), request);
        this.entTagihanPajak = entTagihanPajak;
    }

    public String getFormName() {
        return FRM_NAME_TAGIHANPAJAK;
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

    public TagihanPajak getEntityObject() {
        return entTagihanPajak;
    }

    public void requestEntityObject(TagihanPajak entTagihanPajak) {
        try {
            this.requestParam();
            entTagihanPajak.setNo(getInt(FRM_FIELD_NO));
            entTagihanPajak.setKode_id_esptpd(getString(FRM_FIELD_KODE_ID_ESPTPD));
            entTagihanPajak.setKode_id(getString(FRM_FIELD_KODE_ID));
            entTagihanPajak.setNpwpd(getString(FRM_FIELD_NPWPD));
            entTagihanPajak.setNama(getString(FRM_FIELD_NAMA));
            entTagihanPajak.setJenis_usaha(getString(FRM_FIELD_JENIS_USAHA));
            entTagihanPajak.setAlamat(getString(FRM_FIELD_ALAMAT));
            entTagihanPajak.setBulan(getString(FRM_FIELD_BULAN));
            entTagihanPajak.setTahun(getString(FRM_FIELD_TAHUN));
            entTagihanPajak.setJatuh_tempo(getDate(FRM_FIELD_JATUH_TEMPO));
            entTagihanPajak.setTagihan_pajak(getFloat(FRM_FIELD_TAGIHAN_PAJAK));
            entTagihanPajak.setTagihan_admin(getFloat(FRM_FIELD_TAGIHAN_ADMIN));
            entTagihanPajak.setTagihan_denda(getFloat(FRM_FIELD_TAGIHAN_DENDA));
            entTagihanPajak.setJumlah(getFloat(FRM_FIELD_JUMLAH));
            entTagihanPajak.setWaktu(getDate(FRM_FIELD_WAKTU));
            entTagihanPajak.setStatus(getInt(FRM_FIELD_STATUS));
        } catch (Exception e) {
            System.out.println("Error on requestEntityObject : " + e.toString());
        }
    }

}
