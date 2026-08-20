package com.dimata.wpupload.form.reklame;

import com.dimata.qdep.form.FRMHandler;
import com.dimata.qdep.form.I_FRMInterface;
import com.dimata.qdep.form.I_FRMType;
import com.dimata.wpupload.entity.reklame.ReklameKategoriLokasi;
import javax.servlet.http.HttpServletRequest;

public class FrmReklameKategoriLokasi extends FRMHandler implements I_FRMInterface, I_FRMType {

    private ReklameKategoriLokasi entReklameKategoriLokasi;
    public static final String FRM_NAME_REKLAME_KATEGORI_LOKASI = "FRM_NAME_REKLAME_KATEGORI_LOKASI";
    public static final int FRM_FIELD_ID_LOKASI = 0;
    public static final int FRM_FIELD_NAMA_LOKASI = 1;
    public static final int FRM_FIELD_KETERANGAN = 2;

    public static String[] fieldNames = {
        "FRM_FIELD_ID_LOKASI",
        "FRM_FIELD_NAMA_LOKASI",
        "FRM_FIELD_KETERANGAN"
    };

    public static int[] fieldTypes = {
        TYPE_LONG,
        TYPE_STRING,
        TYPE_STRING
    };

    public FrmReklameKategoriLokasi() {
    }

    public FrmReklameKategoriLokasi(ReklameKategoriLokasi entReklameKategoriLokasi) {
        this.entReklameKategoriLokasi = entReklameKategoriLokasi;
    }

    public FrmReklameKategoriLokasi(HttpServletRequest request, ReklameKategoriLokasi entReklameKategoriLokasi) {
        super(new FrmReklameKategoriLokasi(entReklameKategoriLokasi), request);
        this.entReklameKategoriLokasi = entReklameKategoriLokasi;
    }

    public String getFormName() {
        return FRM_NAME_REKLAME_KATEGORI_LOKASI;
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

    public ReklameKategoriLokasi getEntityObject() {
        return entReklameKategoriLokasi;
    }

    public void requestEntityObject(ReklameKategoriLokasi entReklameKategoriLokasi) {
        try {
            this.requestParam();
            entReklameKategoriLokasi.setIdLokasi(getLong(FRM_FIELD_ID_LOKASI));
            entReklameKategoriLokasi.setNamaLokasi(getString(FRM_FIELD_NAMA_LOKASI));
            entReklameKategoriLokasi.setKeterangan(getString(FRM_FIELD_KETERANGAN));
        } catch (Exception e) {
            System.out.println("Error on requestEntityObject : " + e.toString());
        }
    }

}
