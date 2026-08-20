package com.dimata.wpupload.form.reklame;

import com.dimata.qdep.form.FRMHandler;
import com.dimata.qdep.form.I_FRMInterface;
import com.dimata.qdep.form.I_FRMType;
import com.dimata.wpupload.entity.reklame.NoDocPeringatan;
import javax.servlet.http.HttpServletRequest;

public class FrmNoDocPeringatan extends FRMHandler implements I_FRMInterface, I_FRMType {

    private NoDocPeringatan entNoDocPeringatan;
    public static final String FRM_NAME_NO_DOC_PERINGATAN = "FRM_NAME_NO_DOC_PERINGATAN";
    public static final int FRM_FIELD_ID_PERINGATAN = 0;
    public static final int FRM_FIELD_ID_NOTIF = 1;
    public static final int FRM_FIELD_NO = 2;
    public static final int FRM_FIELD_TANGGAL = 3;

    public static String[] fieldNames = {
        "FRM_FIELD_ID_PERINGATAN",
        "FRM_FIELD_ID_NOTIF",
        "FRM_FIELD_NO",
        "FRM_FIELD_TANGGAL"
    };

    public static int[] fieldTypes = {
        TYPE_LONG,
        TYPE_LONG,
        TYPE_INT,
        TYPE_DATE
    };

    public FrmNoDocPeringatan() {
    }

    public FrmNoDocPeringatan(NoDocPeringatan entNoDocPeringatan) {
        this.entNoDocPeringatan = entNoDocPeringatan;
    }

    public FrmNoDocPeringatan(HttpServletRequest request, NoDocPeringatan entNoDocPeringatan) {
        super(new FrmNoDocPeringatan(entNoDocPeringatan), request);
        this.entNoDocPeringatan = entNoDocPeringatan;
    }

    public String getFormName() {
        return FRM_NAME_NO_DOC_PERINGATAN;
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

    public NoDocPeringatan getEntityObject() {
        return entNoDocPeringatan;
    }

    public void requestEntityObject(NoDocPeringatan entNoDocPeringatan) {
        try {
            this.requestParam();
            entNoDocPeringatan.setIdPeringatan(getLong(FRM_FIELD_ID_PERINGATAN));
            entNoDocPeringatan.setIdNotif(getLong(FRM_FIELD_ID_NOTIF));
            entNoDocPeringatan.setNo(getInt(FRM_FIELD_NO));
            entNoDocPeringatan.setTanggal(getDate(FRM_FIELD_TANGGAL));
        } catch (Exception e) {
            System.out.println("Error on requestEntityObject : " + e.toString());
        }
    }

}
