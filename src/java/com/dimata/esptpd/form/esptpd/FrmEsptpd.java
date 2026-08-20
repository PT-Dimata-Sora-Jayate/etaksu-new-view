package com.dimata.esptpd.form.esptpd;


import com.dimata.esptpd.entity.esptpd.Esptpd;
import com.dimata.qdep.form.FRMHandler;
import com.dimata.qdep.form.I_FRMInterface;
import com.dimata.qdep.form.I_FRMType;
import javax.servlet.http.HttpServletRequest;

public class FrmEsptpd extends FRMHandler implements I_FRMInterface, I_FRMType {

    private Esptpd entEsptpd;
    public static final String FRM_NAME_ESPTPD = "FRM_NAME_ESPTPD";
    public static final int FRM_FIELD_NOMOR = 0;
    public static final int FRM_FIELD_NPWPD = 1;
    public static final int FRM_FIELD_BULAN = 2;
    public static final int FRM_FIELD_TAHUN = 3;
    public static final int FRM_FIELD_NOKOHIR = 4;
    public static final int FRM_FIELD_KDKOHIR = 5;
    public static final int FRM_FIELD_KAMAR = 6;
    public static final int FRM_FIELD_MAKMIN = 7;
    public static final int FRM_FIELD_TEL = 8;
    public static final int FRM_FIELD_LOUNDRY = 9;
    public static final int FRM_FIELD_HIBURAN = 10;
    public static final int FRM_FIELD_LAIN = 11;
    public static final int FRM_FIELD_SERVICE = 12;
    public static final int FRM_FIELD_DPP = 13;
    public static final int FRM_FIELD_PAJAK = 14;
    public static final int FRM_FIELD_TOTAL = 15;
    public static final int FRM_FIELD_JATUH_TEMPO = 16;
    public static final int FRM_FIELD_TGL_KIRIM = 17;
    public static final int FRM_FIELD_TGL_TERIMA = 18;

    public static String[] fieldNames = {
        "FRM_FIELD_NOMOR",
        "FRM_FIELD_NPWPD",
        "FRM_FIELD_BULAN",
        "FRM_FIELD_TAHUN",
        "FRM_FIELD_NOKOHIR",
        "FRM_FIELD_KDKOHIR",
        "FRM_FIELD_KAMAR",
        "FRM_FIELD_MAKMIN",
        "FRM_FIELD_TEL",
        "FRM_FIELD_LOUNDRY",
        "FRM_FIELD_HIBURAN",
        "FRM_FIELD_LAIN",
        "FRM_FIELD_SERVICE",
        "FRM_FIELD_DPP",
        "FRM_FIELD_PAJAK",
        "FRM_FIELD_TOTAL",
        "FRM_FIELD_JATUH_TEMPO",
        "FRM_FIELD_TGL_KIRIM",
        "FRM_FIELD_TGL_TERIMA"
    };

    public static int[] fieldTypes = {
        TYPE_LONG,
        TYPE_STRING,
        TYPE_STRING,
        TYPE_STRING,
        TYPE_STRING,
        TYPE_STRING,
        TYPE_FLOAT,
        TYPE_FLOAT,
        TYPE_FLOAT,
        TYPE_FLOAT,
        TYPE_FLOAT,
        TYPE_FLOAT,
        TYPE_FLOAT,
        TYPE_FLOAT,
        TYPE_FLOAT,
        TYPE_FLOAT,
        TYPE_DATE,
        TYPE_DATE,
        TYPE_DATE
    };

    public FrmEsptpd() {
    }

    public FrmEsptpd(Esptpd entEsptpd) {
        this.entEsptpd = entEsptpd;
    }

    public FrmEsptpd(HttpServletRequest request, Esptpd entEsptpd) {
        super(new FrmEsptpd(entEsptpd), request);
        this.entEsptpd = entEsptpd;
    }

    public String getFormName() {
        return FRM_NAME_ESPTPD;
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

    public Esptpd getEntityObject() {
        return entEsptpd;
    }

    public void requestEntityObject(Esptpd entEsptpd) {
        try {
            this.requestParam();
            entEsptpd.setNomor(getLong(FRM_FIELD_NOMOR));
            entEsptpd.setNpwpd(getString(FRM_FIELD_NPWPD));
            entEsptpd.setBulan(getString(FRM_FIELD_BULAN));
            entEsptpd.setTahun(getString(FRM_FIELD_TAHUN));
            entEsptpd.setNokohir(getString(FRM_FIELD_NOKOHIR));
            entEsptpd.setKdkohir(getString(FRM_FIELD_KDKOHIR));
            entEsptpd.setKamar(getFloat(FRM_FIELD_KAMAR));
            entEsptpd.setMakmin(getFloat(FRM_FIELD_MAKMIN));
            entEsptpd.setTel(getFloat(FRM_FIELD_TEL));
            entEsptpd.setLoundry(getFloat(FRM_FIELD_LOUNDRY));
            entEsptpd.setHiburan(getFloat(FRM_FIELD_HIBURAN));
            entEsptpd.setLain(getFloat(FRM_FIELD_LAIN));
            entEsptpd.setService(getFloat(FRM_FIELD_SERVICE));
            entEsptpd.setDpp(getFloat(FRM_FIELD_DPP));
            entEsptpd.setPajak(getFloat(FRM_FIELD_PAJAK));
            entEsptpd.setTotal(getFloat(FRM_FIELD_TOTAL));
            entEsptpd.setJatuh_tempo(getDate(FRM_FIELD_JATUH_TEMPO));
            entEsptpd.setTgl_kirim(getDate(FRM_FIELD_TGL_KIRIM));
            entEsptpd.setTgl_terima(getDate(FRM_FIELD_TGL_TERIMA));
        } catch (Exception e) {
            System.out.println("Error on requestEntityObject : " + e.toString());
        }
    }

}
