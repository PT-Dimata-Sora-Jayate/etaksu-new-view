package com.dimata.wpupload.form.esptpd;

import com.dimata.qdep.form.FRMHandler;
import com.dimata.qdep.form.I_FRMInterface;
import com.dimata.qdep.form.I_FRMType;
import com.dimata.wpupload.entity.esptpd.Reklame_jbb;
import javax.servlet.http.HttpServletRequest;

public class FrmReklame_jbb extends FRMHandler implements I_FRMInterface, I_FRMType {

    private Reklame_jbb entReklame_jbb;
    public static final String FRM_NAME_REKLAME_JBB = "FRM_NAME_REKLAME_JBB";
    public static final int FRM_FIELD_JBB_ID = 0;
    public static final int FRM_FIELD_SKPD_MAIN_ID = 1;
    public static final int FRM_FIELD_JBB_SETOR = 2;
    public static final int FRM_FIELD_JBB_TARIK = 3;
    public static final int FRM_FIELD_JBB_TGL_TARIK = 4;
    public static final int FRM_FIELD_JBB_TGL_SETOR = 5;
    public static final int FRM_FIELD_KODE_SKPD = 6;

    public static String[] fieldNames = {
        "FRM_FIELD_JBB_ID",
        "FRM_FIELD_SKPD_MAIN_ID",
        "FRM_FIELD_JBB_SETOR",
        "FRM_FIELD_JBB_TARIK",
        "FRM_FIELD_JBB_TGL_TARIK",
        "FRM_FIELD_JBB_TGL_SETOR",
        "FRM_FIELD_KODE_SKPD"
    };

    public static int[] fieldTypes = {
        TYPE_LONG,
        TYPE_LONG,
        TYPE_FLOAT,
        TYPE_FLOAT,
        TYPE_DATE,
        TYPE_DATE,
        TYPE_LONG
    };

    public FrmReklame_jbb() {
    }

    public FrmReklame_jbb(Reklame_jbb entReklame_jbb) {
        this.entReklame_jbb = entReklame_jbb;
    }

    public FrmReklame_jbb(HttpServletRequest request, Reklame_jbb entReklame_jbb) {
        super(new FrmReklame_jbb(entReklame_jbb), request);
        this.entReklame_jbb = entReklame_jbb;
    }

    public String getFormName() {
        return FRM_NAME_REKLAME_JBB;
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

    public Reklame_jbb getEntityObject() {
        return entReklame_jbb;
    }

    public void requestEntityObject(Reklame_jbb entReklame_jbb) {
        try {
            this.requestParam();
            entReklame_jbb.setJbb_id(getLong(FRM_FIELD_JBB_ID));
            entReklame_jbb.setSkpd_main_id(getLong(FRM_FIELD_SKPD_MAIN_ID));
            entReklame_jbb.setJbb_setor(getFloat(FRM_FIELD_JBB_SETOR));
            entReklame_jbb.setJbb_tarik(getFloat(FRM_FIELD_JBB_TARIK));
            entReklame_jbb.setJbb_tgl_tarik(getDate(FRM_FIELD_JBB_TGL_TARIK));
            entReklame_jbb.setJbb_tgl_setor(getDate(FRM_FIELD_JBB_TGL_SETOR));
        } catch (Exception e) {
            System.out.println("Error on requestEntityObject : " + e.toString());
        }
    }

}
