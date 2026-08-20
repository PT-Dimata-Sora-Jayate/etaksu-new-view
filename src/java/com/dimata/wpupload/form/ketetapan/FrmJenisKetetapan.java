package com.dimata.wpupload.form.ketetapan;

import com.dimata.qdep.form.FRMHandler;
import com.dimata.qdep.form.I_FRMInterface;
import com.dimata.qdep.form.I_FRMType;
import com.dimata.wpupload.entity.ketetapan.JenisKetetapan;
import javax.servlet.http.HttpServletRequest;

public class FrmJenisKetetapan extends FRMHandler implements I_FRMInterface, I_FRMType {

    private JenisKetetapan entJenisKetetapan;
    public static final String FRM_NAME_JENIS_KETETAPAN = "FRM_NAME_JENIS_KETETAPAN";
    public static final int FRM_FIELD_JENIS_KETETAPAN_ID = 0;
    public static final int FRM_FIELD_JENIS_KETETAPAN_KODE = 1;
    public static final int FRM_FIELD_JENIS_KETETAPAN_NAME = 2;
    public static final int FRM_FIELD_DESKRIPSI = 3;

    public static String[] fieldNames = {
        "FRM_FIELD_JENIS_KETETAPAN_ID",
        "FRM_FIELD_JENIS_KETETAPAN_KODE",
        "FRM_FIELD_JENIS_KETETAPAN_NAME",
        "FRM_FIELD_DESKRIPSI"
    };

    public static int[] fieldTypes = {
        TYPE_LONG,
        TYPE_STRING,
        TYPE_STRING,
        TYPE_STRING
    };

    public FrmJenisKetetapan() {
    }

    public FrmJenisKetetapan(JenisKetetapan entJenisKetetapan) {
        this.entJenisKetetapan = entJenisKetetapan;
    }

    public FrmJenisKetetapan(HttpServletRequest request, JenisKetetapan entJenisKetetapan) {
        super(new FrmJenisKetetapan(entJenisKetetapan), request);
        this.entJenisKetetapan = entJenisKetetapan;
    }

    public String getFormName() {
        return FRM_NAME_JENIS_KETETAPAN;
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

    public JenisKetetapan getEntityObject() {
        return entJenisKetetapan;
    }

    public void requestEntityObject(JenisKetetapan entJenisKetetapan) {
        try {
            this.requestParam();
            entJenisKetetapan.setJenisKetetapanId(getLong(FRM_FIELD_JENIS_KETETAPAN_ID));
            entJenisKetetapan.setJenisKetetapanKode(getString(FRM_FIELD_JENIS_KETETAPAN_KODE));
            entJenisKetetapan.setJenisKetetapanName(getString(FRM_FIELD_JENIS_KETETAPAN_NAME));
            entJenisKetetapan.setDeskripsi(getString(FRM_FIELD_DESKRIPSI));
        } catch (Exception e) {
            System.out.println("Error on requestEntityObject : " + e.toString());
        }
    }

}
