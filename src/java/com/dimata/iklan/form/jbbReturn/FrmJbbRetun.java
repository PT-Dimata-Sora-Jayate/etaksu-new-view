package com.dimata.iklan.form.jbbReturn;

import com.dimata.iklan.entity.jbbReturn.JbbRetun;
import com.dimata.qdep.form.FRMHandler;
import com.dimata.qdep.form.I_FRMInterface;
import com.dimata.qdep.form.I_FRMType;
import javax.servlet.http.HttpServletRequest;

public class FrmJbbRetun extends FRMHandler implements I_FRMInterface, I_FRMType {

    private JbbRetun entJbbRetun;
    public static final String FRM_NAME_JBB_RETUN = "FRM_NAME_JBB_RETUN";
    public static final int FRM_FIELD_ID_JBB_RETURN = 0;
    public static final int FRM_FIELD_ID_SKPD = 1;
    public static final int FRM_FIELD_ID_SKPD_TURUN = 2;
    public static final int FRM_FIELD_TGL_TARIK = 3;
    public static final int FRM_FIELD_JMLH_TARIK = 4;

    public static String[] fieldNames = {
        "FRM_FIELD_ID_JBB_RETURN",
        "FRM_FIELD_ID_SKPD",
        "FRM_FIELD_ID_SKPD_TURUN",
        "FRM_FIELD_TGL_TARIK",
        "FRM_FIELD_JMLH_TARIK"
    };

    public static int[] fieldTypes = {
        TYPE_LONG,
        TYPE_LONG,
        TYPE_LONG,
        TYPE_DATE,
        TYPE_FLOAT
    };

    public FrmJbbRetun() {
    }

    public FrmJbbRetun(JbbRetun entJbbRetun) {
        this.entJbbRetun = entJbbRetun;
    }

    public FrmJbbRetun(HttpServletRequest request, JbbRetun entJbbRetun) {
        super(new FrmJbbRetun(entJbbRetun), request);
        this.entJbbRetun = entJbbRetun;
    }

    public String getFormName() {
        return FRM_NAME_JBB_RETUN;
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

    public JbbRetun getEntityObject() {
        return entJbbRetun;
    }

    public void requestEntityObject(JbbRetun entJbbRetun) {
        try {
            this.requestParam();
            entJbbRetun.setIdJbbReturn(getLong(FRM_FIELD_ID_JBB_RETURN));
            entJbbRetun.setIdSkpd(getLong(FRM_FIELD_ID_SKPD));
            entJbbRetun.setIdSkpdTurun(getLong(FRM_FIELD_ID_SKPD_TURUN));
            entJbbRetun.setTglTarik(getDate(FRM_FIELD_TGL_TARIK));
            entJbbRetun.setJmlhTarik(getFloat(FRM_FIELD_JMLH_TARIK));
        } catch (Exception e) {
            System.out.println("Error on requestEntityObject : " + e.toString());
        }
    }

}
