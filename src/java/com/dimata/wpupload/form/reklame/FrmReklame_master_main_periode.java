package com.dimata.wpupload.form.reklame;

import com.dimata.qdep.form.FRMHandler;
import com.dimata.qdep.form.I_FRMInterface;
import com.dimata.qdep.form.I_FRMType;
import com.dimata.wpupload.entity.reklame.Reklame_master_main_periode;
import java.text.SimpleDateFormat;
import java.util.Date;
import javax.servlet.http.HttpServletRequest;

public class FrmReklame_master_main_periode extends FRMHandler implements I_FRMInterface, I_FRMType {

    private Reklame_master_main_periode entReklame_master_main_periode;
    public static final String FRM_NAME_REKLAME_MASTER_MAIN_PERIODE = "FRM_NAME_REKLAME_MASTER_MAIN_PERIODE";
    public static final int FRM_FIELD_OID_MAIN_PERIODE = 0;
    public static final int FRM_FIELD_NAMA_PERIODE = 1;
    public static final int FRM_FIELD_CREATE_DATE = 2;
    public static final int FRM_FIELD_COUNT = 3;

    public static String[] fieldNames = {
        "FRM_FIELD_OID_MAIN_PERIODE",
        "FRM_FIELD_NAMA_PERIODE",
        "FRM_FIELD_CREATE_DATE",
        "FRM_FIELD_COUNT"
    };

    public static int[] fieldTypes = {
        TYPE_LONG,
        TYPE_STRING,
        TYPE_DATE,
        TYPE_LONG
    };

    public FrmReklame_master_main_periode() {
    }

    public FrmReklame_master_main_periode(Reklame_master_main_periode entReklame_master_main_periode) {
        this.entReklame_master_main_periode = entReklame_master_main_periode;
    }

    public FrmReklame_master_main_periode(HttpServletRequest request, Reklame_master_main_periode entReklame_master_main_periode) {
        super(new FrmReklame_master_main_periode(entReklame_master_main_periode), request);
        this.entReklame_master_main_periode = entReklame_master_main_periode;
    }

    public String getFormName() {
        return FRM_NAME_REKLAME_MASTER_MAIN_PERIODE;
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

    public Reklame_master_main_periode getEntityObject() {
        return entReklame_master_main_periode;
    }

    public void requestEntityObject(Reklame_master_main_periode entReklame_master_main_periode) {
        try {
            this.requestParam();
            entReklame_master_main_periode.setOid_main_periode(getLong(FRM_FIELD_OID_MAIN_PERIODE));
            entReklame_master_main_periode.setNama_periode(getString(FRM_FIELD_NAMA_PERIODE));
            SimpleDateFormat formatter = new SimpleDateFormat("dd/MM/yyyy hh:mm:ss.SSS");
            Date currentDate = new Date();
            entReklame_master_main_periode.setCreate_date(currentDate);//getDate(FRM_FIELD_CREATE_DATE));
        } catch (Exception e) {
            System.out.println("Error on requestEntityObject : " + e.toString());
        }
    }

}
