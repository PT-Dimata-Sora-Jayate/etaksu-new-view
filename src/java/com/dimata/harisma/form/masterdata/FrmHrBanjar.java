package com.dimata.harisma.form.masterdata;

import com.dimata.harisma.entity.masterdata.HrBanjar;
import com.dimata.qdep.form.FRMHandler;
import com.dimata.qdep.form.I_FRMInterface;
import com.dimata.qdep.form.I_FRMType;
import javax.servlet.http.HttpServletRequest;

public class FrmHrBanjar extends FRMHandler implements I_FRMInterface, I_FRMType {

    private HrBanjar entHrBanjar;
    public static final String FRM_NAME_HR_BANJAR = "FRM_NAME_HR_BANJAR";
    public static final int FRM_FIELD_ID_BANJAR = 0;
    public static final int FRM_FIELD_KD_BANJAR = 1;
    public static final int FRM_FIELD_NAMA_BANJAR = 2;
    public static final int FRM_FIELD_ID_KELURAHAN = 3;

    public static String[] fieldNames = {
        "FRM_FIELD_ID_BANJAR",
        "FRM_FIELD_KD_BANJAR",
        "FRM_FIELD_NAMA_BANJAR",
        "FRM_FIELD_ID_KELURAHAN"
    };

    public static int[] fieldTypes = {
        TYPE_LONG,
        TYPE_STRING,
        TYPE_STRING,
        TYPE_LONG
    };

    public FrmHrBanjar() {
    }

    public FrmHrBanjar(HrBanjar entHrBanjar) {
        this.entHrBanjar = entHrBanjar;
    }

    public FrmHrBanjar(HttpServletRequest request, HrBanjar entHrBanjar) {
        super(new FrmHrBanjar(entHrBanjar), request);
        this.entHrBanjar = entHrBanjar;
    }

    public String getFormName() {
        return FRM_NAME_HR_BANJAR;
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

    public HrBanjar getEntityObject() {
        return entHrBanjar;
    }

    public void requestEntityObject(HrBanjar entHrBanjar) {
        try {
            this.requestParam();
            entHrBanjar.setIdBanjar(getLong(FRM_FIELD_ID_BANJAR));
            entHrBanjar.setKdBanjar(getString(FRM_FIELD_KD_BANJAR));
            entHrBanjar.setNamaBanjar(getString(FRM_FIELD_NAMA_BANJAR));
            entHrBanjar.setIdKelurahan(getLong(FRM_FIELD_ID_KELURAHAN));
        } catch (Exception e) {
            System.out.println("Error on requestEntityObject : " + e.toString());
        }
    }

}
