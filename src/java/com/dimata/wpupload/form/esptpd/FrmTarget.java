package com.dimata.wpupload.form.esptpd;

import com.dimata.qdep.form.FRMHandler;
import com.dimata.qdep.form.I_FRMInterface;
import com.dimata.qdep.form.I_FRMType;
import com.dimata.wpupload.entity.esptpd.Target;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import javax.servlet.http.HttpServletRequest;

public class FrmTarget extends FRMHandler implements I_FRMInterface, I_FRMType {

    private Target entTarget;
    public static final String FRM_NAME_TARGET = "FRM_NAME_TARGET";
    public static final int FRM_FIELD_TARGET_ID = 0;
    public static final int FRM_FIELD_JENIS_PAJAK = 1;
    public static final int FRM_FIELD_JENIS_USAHA = 2;
    public static final int FRM_FIELD_MASA_PAJAK = 3;
    public static final int FRM_FIELD_TAHUN_PAJAK = 4;
    public static final int FRM_FIELD_TARGET = 5;
    public static final int FRM_FIELD_REG_DATE = 6;

    public static String[] fieldNames = {
        "FRM_FIELD_TARGET_ID",
        "FRM_FIELD_JENIS_PAJAK",
        "FRM_FIELD_JENIS_USAHA",
        "FRM_FIELD_MASA_PAJAK",
        "FRM_FIELD_TAHUN_PAJAK",
        "FRM_FIELD_TARGET",
        "FRM_FIELD_REG_DATE"
    };

    public static int[] fieldTypes = {
        TYPE_LONG,
        TYPE_LONG+ENTRY_REQUIRED,
        TYPE_LONG,
        TYPE_STRING,
        TYPE_STRING+ENTRY_REQUIRED,
        TYPE_FLOAT,
        TYPE_DATE
    };

    public FrmTarget() {
    }

    public FrmTarget(Target entTarget) {
        this.entTarget = entTarget;
    }

    public FrmTarget(HttpServletRequest request, Target entTarget) {
        super(new FrmTarget(entTarget), request);
        this.entTarget = entTarget;
    }

    public String getFormName() {
        return FRM_NAME_TARGET;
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

    public Target getEntityObject() {
        return entTarget;
    }

    public void requestEntityObject(Target entTarget) {
        try {
            this.requestParam();
            entTarget.setTarget_id(getLong(FRM_FIELD_TARGET_ID));
            entTarget.setJenis_pajak(getLong(FRM_FIELD_JENIS_PAJAK));
            entTarget.setJenis_usaha(getLong(FRM_FIELD_JENIS_USAHA));
            entTarget.setMasa_pajak(getString(FRM_FIELD_MASA_PAJAK));
            entTarget.setTahun_pajak(getString(FRM_FIELD_TAHUN_PAJAK));
            entTarget.setTarget(getFloat(FRM_FIELD_TARGET));
             //set date
            DateFormat df = new SimpleDateFormat("dd-MM-yy HH:mm:ss");
            Date dateobj = new Date();
            entTarget.setReg_date(dateobj);
        } catch (Exception e) {
            System.out.println("Error on requestEntityObject : " + e.toString());
        }
    }

}
