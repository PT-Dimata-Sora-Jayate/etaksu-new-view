package com.dimata.esptpd.form.tagihan;

import com.dimata.qdep.form.FRMHandler;
import com.dimata.qdep.form.I_FRMInterface;
import com.dimata.qdep.form.I_FRMType;
import com.dimata.esptpd.entity.tagihan.Tagihanbelumbayar;
import javax.servlet.http.HttpServletRequest;

public class FrmTagihanbelumbayar extends FRMHandler implements I_FRMInterface, I_FRMType {

    private Tagihanbelumbayar entTagihanbelumbayar;
    public static final String FRM_NAME_TAGIHANBELUMBAYAR = "FRM_NAME_TAGIHANBELUMBAYAR";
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

    public FrmTagihanbelumbayar() {
    }

    public FrmTagihanbelumbayar(Tagihanbelumbayar entTagihanbelumbayar) {
        this.entTagihanbelumbayar = entTagihanbelumbayar;
    }

    public FrmTagihanbelumbayar(HttpServletRequest request, Tagihanbelumbayar entTagihanbelumbayar) {
        super(new FrmTagihanbelumbayar(entTagihanbelumbayar), request);
        this.entTagihanbelumbayar = entTagihanbelumbayar;
    }

    public String getFormName() {
        return FRM_NAME_TAGIHANBELUMBAYAR;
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

    public Tagihanbelumbayar getEntityObject() {
        return entTagihanbelumbayar;
    }

    public void requestEntityObject(Tagihanbelumbayar entTagihanbelumbayar) {
        try {
            this.requestParam();
            entTagihanbelumbayar.setNo(getInt(FRM_FIELD_NO));
            entTagihanbelumbayar.setKode_id_esptpd(getString(FRM_FIELD_KODE_ID_ESPTPD));
            entTagihanbelumbayar.setKode_id(getString(FRM_FIELD_KODE_ID));
            entTagihanbelumbayar.setNpwpd(getString(FRM_FIELD_NPWPD));
            entTagihanbelumbayar.setNama(getString(FRM_FIELD_NAMA));
            entTagihanbelumbayar.setJenis_usaha(getString(FRM_FIELD_JENIS_USAHA));
            entTagihanbelumbayar.setAlamat(getString(FRM_FIELD_ALAMAT));
            entTagihanbelumbayar.setBulan(getString(FRM_FIELD_BULAN));
            entTagihanbelumbayar.setTahun(getString(FRM_FIELD_TAHUN));
            entTagihanbelumbayar.setJatuh_tempo(getDate(FRM_FIELD_JATUH_TEMPO));
            entTagihanbelumbayar.setTagihan_pajak(getFloat(FRM_FIELD_TAGIHAN_PAJAK));
            entTagihanbelumbayar.setTagihan_admin(getFloat(FRM_FIELD_TAGIHAN_ADMIN));
            entTagihanbelumbayar.setTagihan_denda(getFloat(FRM_FIELD_TAGIHAN_DENDA));
            entTagihanbelumbayar.setJumlah(getFloat(FRM_FIELD_JUMLAH));
            entTagihanbelumbayar.setWaktu(getDate(FRM_FIELD_WAKTU));
            entTagihanbelumbayar.setStatus(getInt(FRM_FIELD_STATUS));
        } catch (Exception e) {
            System.out.println("Error on requestEntityObject : " + e.toString());
        }
    }

}
