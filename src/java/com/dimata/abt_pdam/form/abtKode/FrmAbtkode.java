package com.dimata.abt_pdam.form.abtKode;

import com.dimata.abt_pdam.entity.abtKode.Abtkode;
import com.dimata.qdep.form.FRMHandler;
import com.dimata.qdep.form.I_FRMInterface;
import com.dimata.qdep.form.I_FRMType;
import javax.servlet.http.HttpServletRequest;

public class FrmAbtkode extends FRMHandler implements I_FRMInterface, I_FRMType {

    private Abtkode entAbtkode;
    public static final String FRM_NAME_ABTKODE = "FRM_NAME_ABTKODE";
    public static final int FRM_FIELD_OID_ABT_KODE = 0;
    public static final int FRM_FIELD_ABT_KODE = 1;
    public static final int FRM_FIELD_NAME_ABT_KODE = 2;

    public static String[] fieldNames = {
        "FRM_FIELD_OID_ABT_KODE",
        "FRM_FIELD_ABT_KODE",
        "FRM_FIELD_NAME_ABT_KODE"
    };

    public static int[] fieldTypes = {
        TYPE_LONG,
        TYPE_STRING,
        TYPE_STRING
    };

    public FrmAbtkode() {
    }

    public FrmAbtkode(Abtkode entAbtkode) {
        this.entAbtkode = entAbtkode;
    }

    public FrmAbtkode(HttpServletRequest request, Abtkode entAbtkode) {
        super(new FrmAbtkode(entAbtkode), request);
        this.entAbtkode = entAbtkode;
    }

    public String getFormName() {
        return FRM_NAME_ABTKODE;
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

    public Abtkode getEntityObject() {
        return entAbtkode;
    }

    public void requestEntityObject(Abtkode entAbtkode) {
        try {
            this.requestParam();
            entAbtkode.setOid_abt_kode(getLong(FRM_FIELD_OID_ABT_KODE));
            entAbtkode.setAbt_kode(getString(FRM_FIELD_ABT_KODE));
            entAbtkode.setName_abt_kode(getString(FRM_FIELD_NAME_ABT_KODE));
        } catch (Exception e) {
            System.out.println("Error on requestEntityObject : " + e.toString());
        }
    }

}
