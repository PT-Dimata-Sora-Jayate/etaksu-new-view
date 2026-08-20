package com.dimata.wpupload.form.esptpd;


import com.dimata.wpupload.entity.esptpd.Mapping_pajak;
import com.dimata.qdep.form.FRMHandler;
import com.dimata.qdep.form.I_FRMInterface;
import com.dimata.qdep.form.I_FRMType;
import javax.servlet.http.HttpServletRequest;

public class FrmMapping_pajak extends FRMHandler implements I_FRMInterface, I_FRMType {

    private Mapping_pajak entMapping_pajak;
    public static final String FRM_NAME_MAPPING_PAJAK = "FRM_NAME_MAPPING_PAJAK";
    public static final int FRM_FIELD_MAPPING_ID = 0;
    public static final int FRM_FIELD_PAJAK_ID = 1;
    public static final int FRM_FIELD_KETETAPAN_ID = 2;

    public static String[] fieldNames = {
        "FRM_FIELD_MAPPING_ID",
        "FRM_FIELD_PAJAK_ID",
        "FRM_FIELD_KETETAPAN_ID"
    };

    public static int[] fieldTypes = {
        TYPE_LONG,
        TYPE_LONG,
        TYPE_LONG
    };

    public FrmMapping_pajak() {
    }

    public FrmMapping_pajak(Mapping_pajak entMapping_pajak) {
        this.entMapping_pajak = entMapping_pajak;
    }

    public FrmMapping_pajak(HttpServletRequest request, Mapping_pajak entMapping_pajak) {
        super(new FrmMapping_pajak(entMapping_pajak), request);
        this.entMapping_pajak = entMapping_pajak;
    }

    public String getFormName() {
        return FRM_NAME_MAPPING_PAJAK;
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

    public Mapping_pajak getEntityObject() {
        return entMapping_pajak;
    }

    public void requestEntityObject(Mapping_pajak entMapping_pajak) {
        try {
            this.requestParam();
            entMapping_pajak.setMapping_id(getLong(FRM_FIELD_MAPPING_ID));
            entMapping_pajak.setPajak_id(getLong(FRM_FIELD_PAJAK_ID));
            entMapping_pajak.setKetetapan_id(getLong(FRM_FIELD_KETETAPAN_ID));
        } catch (Exception e) {
            System.out.println("Error on requestEntityObject : " + e.toString());
        }
    }

}
