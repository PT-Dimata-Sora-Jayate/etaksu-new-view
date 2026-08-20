package com.dimata.wpupload.form.typeBayar;

import com.dimata.qdep.form.FRMHandler;
import com.dimata.qdep.form.I_FRMInterface;
import com.dimata.qdep.form.I_FRMType;
import com.dimata.wpupload.entity.typeBayar.Typebayar;
import javax.servlet.http.HttpServletRequest;

public class FrmTypebayar extends FRMHandler implements I_FRMInterface, I_FRMType {

    private Typebayar entTypebayar;
    public static final String FRM_NAME_TYPEBAYAR = "FRM_NAME_TYPEBAYAR";
    public static final int FRM_FIELD_TYPE_ID = 0;
    public static final int FRM_FIELD_NAMA = 1;

    public static String[] fieldNames = {
        "FRM_FIELD_TYPE_ID",
        "FRM_FIELD_NAMA"
    };

    public static int[] fieldTypes = {
        TYPE_LONG,
        TYPE_STRING
    };

    public FrmTypebayar() {
    }

    public FrmTypebayar(Typebayar entTypebayar) {
        this.entTypebayar = entTypebayar;
    }

    public FrmTypebayar(HttpServletRequest request, Typebayar entTypebayar) {
        super(new FrmTypebayar(entTypebayar), request);
        this.entTypebayar = entTypebayar;
    }

    public String getFormName() {
        return FRM_NAME_TYPEBAYAR;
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

    public Typebayar getEntityObject() {
        return entTypebayar;
    }

    public void requestEntityObject(Typebayar entTypebayar) {
        try {
            this.requestParam();
            entTypebayar.setType_id(getLong(FRM_FIELD_TYPE_ID));
            entTypebayar.setNama(getString(FRM_FIELD_NAMA));
        } catch (Exception e) {
            System.out.println("Error on requestEntityObject : " + e.toString());
        }
    }

}
