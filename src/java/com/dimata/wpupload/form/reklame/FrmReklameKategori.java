package com.dimata.wpupload.form.reklame;

import com.dimata.qdep.form.FRMHandler;
import com.dimata.qdep.form.I_FRMInterface;
import com.dimata.qdep.form.I_FRMType;
import com.dimata.wpupload.entity.reklame.ReklameKategori;
import javax.servlet.http.HttpServletRequest;

public class FrmReklameKategori extends FRMHandler implements I_FRMInterface, I_FRMType {

    private ReklameKategori entReklameKategori;
    public static final String FRM_NAME_REKLAME_KATEGORI = "FRM_NAME_REKLAME_KATEGORI";
    public static final int FRM_FIELD_ID_KATEGORI = 0;
    public static final int FRM_FIELD_NAMA = 1;
    public static final int FRM_FIELD_KETERANGAN = 2;

    public static String[] fieldNames = {
        "FRM_FIELD_ID_KATEGORI",
        "FRM_FIELD_NAMA",
        "FRM_FIELD_KETERANGAN"
    };

    public static int[] fieldTypes = {
        TYPE_LONG,
        TYPE_STRING,
        TYPE_STRING
    };

    public FrmReklameKategori() {
    }

    public FrmReklameKategori(ReklameKategori entReklameKategori) {
        this.entReklameKategori = entReklameKategori;
    }

    public FrmReklameKategori(HttpServletRequest request, ReklameKategori entReklameKategori) {
        super(new FrmReklameKategori(entReklameKategori), request);
        this.entReklameKategori = entReklameKategori;
    }

    public String getFormName() {
        return FRM_NAME_REKLAME_KATEGORI;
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

    public ReklameKategori getEntityObject() {
        return entReklameKategori;
    }

    public void requestEntityObject(ReklameKategori entReklameKategori) {
        try {
            this.requestParam();
            entReklameKategori.setId_kategori(getLong(FRM_FIELD_ID_KATEGORI));
            entReklameKategori.setNama(getString(FRM_FIELD_NAMA));
            entReklameKategori.setKeterangan(getString(FRM_FIELD_KETERANGAN));
        } catch (Exception e) {
            System.out.println("Error on requestEntityObject : " + e.toString());
        }
    }

}
