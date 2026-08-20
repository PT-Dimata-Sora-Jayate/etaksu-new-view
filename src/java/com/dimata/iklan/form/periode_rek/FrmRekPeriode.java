package com.dimata.iklan.form.periode_rek;

import com.dimata.iklan.entity.periode_rek.RekPeriode;
import com.dimata.qdep.form.FRMHandler;
import com.dimata.qdep.form.I_FRMInterface;
import com.dimata.qdep.form.I_FRMType;
import javax.servlet.http.HttpServletRequest;

public class FrmRekPeriode extends FRMHandler implements I_FRMInterface, I_FRMType {

    private RekPeriode entRekPeriode;
    public static final String FRM_NAME_REK_PERIODE = "FRM_NAME_REK_PERIODE";
    public static final int FRM_FIELD_REK_PERIODE_ID = 0;
    public static final int FRM_FIELD_KODE_REK_PERIODE = 1;
    public static final int FRM_FIELD_NAME_REK_PERIODE = 2;
    public static final int FRM_FIELD_CREATE_DATE = 3;
    public static final int FRM_FIELD_EDIT_DATE = 4;
    public static final int FRM_FIELD_QTY_PERIODE = 5;

    public static String[] fieldNames = {
        "FRM_FIELD_REK_PERIODE_ID",
        "FRM_FIELD_KODE_REK_PERIODE",
        "FRM_FIELD_NAME_REK_PERIODE",
        "FRM_FIELD_CREATE_DATE",
        "FRM_FIELD_EDIT_DATE",
        "FRM_FIELD_QTY_PERIODE"
    };

    public static int[] fieldTypes = {
        TYPE_LONG,
        TYPE_STRING,
        TYPE_STRING,
        TYPE_DATE,
        TYPE_DATE,
        TYPE_INT
    };

    public FrmRekPeriode() {
    }

    public FrmRekPeriode(RekPeriode entRekPeriode) {
        this.entRekPeriode = entRekPeriode;
    }

    public FrmRekPeriode(HttpServletRequest request, RekPeriode entRekPeriode) {
        super(new FrmRekPeriode(entRekPeriode), request);
        this.entRekPeriode = entRekPeriode;
    }

    public String getFormName() {
        return FRM_NAME_REK_PERIODE;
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

    public RekPeriode getEntityObject() {
        return entRekPeriode;
    }

    public void requestEntityObject(RekPeriode entRekPeriode) {
        try {
            this.requestParam();
            entRekPeriode.setRek_periode_id(getLong(FRM_FIELD_REK_PERIODE_ID));
            entRekPeriode.setKode_rek_periode(getString(FRM_FIELD_KODE_REK_PERIODE));
            entRekPeriode.setName_rek_periode(getString(FRM_FIELD_NAME_REK_PERIODE));
            entRekPeriode.setCreate_date(getDate(FRM_FIELD_CREATE_DATE));
            entRekPeriode.setEdit_date(getDate(FRM_FIELD_EDIT_DATE));
            entRekPeriode.setQty_periode(getInt(FRM_FIELD_QTY_PERIODE));
        } catch (Exception e) {
            System.out.println("Error on requestEntityObject : " + e.toString());
        }
    }

}
