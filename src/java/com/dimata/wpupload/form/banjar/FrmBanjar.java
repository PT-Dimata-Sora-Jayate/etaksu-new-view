package com.dimata.wpupload.form.banjar;

import com.dimata.qdep.form.FRMHandler;
import com.dimata.qdep.form.I_FRMInterface;
import com.dimata.qdep.form.I_FRMType;
import com.dimata.wpupload.entity.banjar.Banjar;
import javax.servlet.http.HttpServletRequest;

public class FrmBanjar extends FRMHandler implements I_FRMInterface, I_FRMType {

    private Banjar entBanjar;
    public static final String FRM_NAME_BANJAR = "FRM_NAME_BANJAR";
    public static final int FRM_FIELD_ID_BANJAR = 0;
    public static final int FRM_FIELD_KD_KEC = 1;
    public static final int FRM_FIELD_KD_KEL = 2;
    public static final int FRM_FIELD_KD_BR = 3;
    public static final int FRM_FIELD_NAMA_BANJAR = 4;

    public static String[] fieldNames = {
        "FRM_FIELD_ID_BANJAR",
        "FRM_FIELD_KD_KEC",
        "FRM_FIELD_KD_KEL",
        "FRM_FIELD_KD_BR",
        "FRM_FIELD_NAMA_BANJAR"
    };

    public static int[] fieldTypes = {
        TYPE_LONG,
        TYPE_STRING,
        TYPE_STRING,
        TYPE_STRING,
        TYPE_STRING
    };

    public FrmBanjar() {
    }

    public FrmBanjar(Banjar entBanjar) {
        this.entBanjar = entBanjar;
    }

    public FrmBanjar(HttpServletRequest request, Banjar entBanjar) {
        super(new FrmBanjar(entBanjar), request);
        this.entBanjar = entBanjar;
    }

    public String getFormName() {
        return FRM_NAME_BANJAR;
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

    public Banjar getEntityObject() {
        return entBanjar;
    }

    public void requestEntityObject(Banjar entBanjar) {
        try {
            this.requestParam();
            entBanjar.setId_banjar(getLong(FRM_FIELD_ID_BANJAR));
            entBanjar.setKd_kec(getString(FRM_FIELD_KD_KEC));
            entBanjar.setKd_kel(getString(FRM_FIELD_KD_KEL));
            entBanjar.setKd_br(getString(FRM_FIELD_KD_BR));
            entBanjar.setNama_banjar(getString(FRM_FIELD_NAMA_BANJAR));
        } catch (Exception e) {
            System.out.println("Error on requestEntityObject : " + e.toString());
        }
    }

}
