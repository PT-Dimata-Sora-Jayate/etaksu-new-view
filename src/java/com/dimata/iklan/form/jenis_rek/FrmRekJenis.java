package com.dimata.iklan.form.jenis_rek;

import com.dimata.iklan.entity.jenis_rek.RekJenis;
import com.dimata.qdep.form.FRMHandler;
import com.dimata.qdep.form.I_FRMInterface;
import com.dimata.qdep.form.I_FRMType;
import javax.servlet.http.HttpServletRequest;

public class FrmRekJenis extends FRMHandler implements I_FRMInterface, I_FRMType {

    private RekJenis entRekJenis;
    public static final String FRM_NAME_REK_JENIS = "FRM_NAME_REK_JENIS";
    public static final int FRM_FIELD_REK_JENIS_ID = 0;
    public static final int FRM_FIELD_KODE_REK_JENIS = 1;
    public static final int FRM_FIELD_NAMA_REK_JENIS = 2;
    public static final int FRM_FIELD_TARIF_REK_JENIS = 3;
    public static final int FRM_FIELD_CREATE_DATE = 4;
    public static final int FRM_FIELD_EDIT_DATE = 5;
    public static final int FRM_FIELD_ID_KATEGORI = 6;

    public static String[] fieldNames = {
        "FRM_FIELD_REK_JENIS_ID",
        "FRM_FIELD_KODE_REK_JENIS",
        "FRM_FIELD_NAMA_REK_JENIS",
        "FRM_FIELD_TARIF_REK_JENIS",
        "FRM_FIELD_CREATE_DATE",
        "FRM_FIELD_EDIT_DATE",
        "FRM_FIELD_ID_KATEGORI"
    };

    public static int[] fieldTypes = {
        TYPE_LONG,
        TYPE_STRING,
        TYPE_STRING,
        TYPE_INT,
        TYPE_DATE,
        TYPE_DATE,
        TYPE_LONG
    };

    public FrmRekJenis() {
    }

    public FrmRekJenis(RekJenis entRekJenis) {
        this.entRekJenis = entRekJenis;
    }

    public FrmRekJenis(HttpServletRequest request, RekJenis entRekJenis) {
        super(new FrmRekJenis(entRekJenis), request);
        this.entRekJenis = entRekJenis;
    }

    public String getFormName() {
        return FRM_NAME_REK_JENIS;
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

    public RekJenis getEntityObject() {
        return entRekJenis;
    }

    public void requestEntityObject(RekJenis entRekJenis) {
        try {
            this.requestParam();
            entRekJenis.setRek_jenis_id(getLong(FRM_FIELD_REK_JENIS_ID));
            entRekJenis.setKode_rek_jenis(getString(FRM_FIELD_KODE_REK_JENIS));
            entRekJenis.setNama_rek_jenis(getString(FRM_FIELD_NAMA_REK_JENIS));
            entRekJenis.setTarif_rek_jenis(getInt(FRM_FIELD_TARIF_REK_JENIS));
            entRekJenis.setCreate_date(getDate(FRM_FIELD_CREATE_DATE));
            entRekJenis.setEdit_date(getDate(FRM_FIELD_EDIT_DATE));
            entRekJenis.setId_kategori(getLong(FRM_FIELD_ID_KATEGORI));
        } catch (Exception e) {
            System.out.println("Error on requestEntityObject : " + e.toString());
        }
    }

}
