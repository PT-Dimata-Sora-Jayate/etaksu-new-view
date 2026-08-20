package com.dimata.wpupload.form.reklame;


import com.dimata.qdep.form.FRMHandler;
import com.dimata.qdep.form.I_FRMInterface;
import com.dimata.qdep.form.I_FRMType;
import com.dimata.wpupload.entity.reklame.Reklamepermohonan;
import javax.servlet.http.HttpServletRequest;

public class FrmReklamepermohonan extends FRMHandler implements I_FRMInterface, I_FRMType {

    private Reklamepermohonan entReklamepermohonan;
    public static final String FRM_NAME_REKLAMEPERMOHONAN = "FRM_NAME_REKLAMEPERMOHONAN";
    public static final int FRM_FIELD_ID_PERMOHONAN = 0;
    public static final int FRM_FIELD_JENIS_PERMOHONAN = 1;

    public static String[] fieldNames = {
        "FRM_FIELD_ID_PERMOHONAN",
        "FRM_FIELD_JENIS_PERMOHONAN"
    };

    public static int[] fieldTypes = {
        TYPE_LONG,
        TYPE_STRING
    };

    public FrmReklamepermohonan() {
    }

    public FrmReklamepermohonan(Reklamepermohonan entReklamepermohonan) {
        this.entReklamepermohonan = entReklamepermohonan;
    }

    public FrmReklamepermohonan(HttpServletRequest request, Reklamepermohonan entReklamepermohonan) {
        super(new FrmReklamepermohonan(entReklamepermohonan), request);
        this.entReklamepermohonan = entReklamepermohonan;
    }

    public String getFormName() {
        return FRM_NAME_REKLAMEPERMOHONAN;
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

    public Reklamepermohonan getEntityObject() {
        return entReklamepermohonan;
    }

    public void requestEntityObject(Reklamepermohonan entReklamepermohonan) {
        try {
            this.requestParam();
            entReklamepermohonan.setId_permohonan(getLong(FRM_FIELD_ID_PERMOHONAN));
            entReklamepermohonan.setJenis_permohonan(getString(FRM_FIELD_JENIS_PERMOHONAN));
        } catch (Exception e) {
            System.out.println("Error on requestEntityObject : " + e.toString());
        }
    }

}
