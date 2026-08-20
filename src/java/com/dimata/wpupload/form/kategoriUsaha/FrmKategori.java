package com.dimata.wpupload.form.kategoriUsaha;

import com.dimata.qdep.form.FRMHandler;
import com.dimata.qdep.form.I_FRMInterface;
import com.dimata.qdep.form.I_FRMType;
import com.dimata.wpupload.entity.kategoriUsaha.Kategori;
import javax.servlet.http.HttpServletRequest;

public class FrmKategori extends FRMHandler implements I_FRMInterface, I_FRMType {

    private Kategori entKategori;
    public static final String FRM_NAME_KATEGORI = "FRM_NAME_KATEGORI";
    public static final int FRM_FIELD_KATEGORI_ID = 0;
    public static final int FRM_FIELD_KODE = 1;
    public static final int FRM_FIELD_NAME = 2;

    public static String[] fieldNames = {
        "FRM_FIELD_KATEGORI_ID",
        "FRM_FIELD_KODE",
        "FRM_FIELD_NAME"
    };

    public static int[] fieldTypes = {
        TYPE_LONG,
        TYPE_STRING,
        TYPE_STRING
    };

    public FrmKategori() {
    }

    public FrmKategori(Kategori entKategori) {
        this.entKategori = entKategori;
    }

    public FrmKategori(HttpServletRequest request, Kategori entKategori) {
        super(new FrmKategori(entKategori), request);
        this.entKategori = entKategori;
    }

    public String getFormName() {
        return FRM_NAME_KATEGORI;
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

    public Kategori getEntityObject() {
        return entKategori;
    }

    public void requestEntityObject(Kategori entKategori) {
        try {
            this.requestParam();
            entKategori.setKategori_id(getLong(FRM_FIELD_KATEGORI_ID));
            entKategori.setKode(getString(FRM_FIELD_KODE));
            entKategori.setName(getString(FRM_FIELD_NAME));
        } catch (Exception e) {
            System.out.println("Error on requestEntityObject : " + e.toString());
        }
    }

}
