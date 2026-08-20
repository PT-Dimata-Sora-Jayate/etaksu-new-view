package com.dimata.wpupload.form.reklame;

import com.dimata.qdep.form.FRMHandler;
import com.dimata.qdep.form.I_FRMInterface;
import com.dimata.qdep.form.I_FRMType;
import com.dimata.wpupload.entity.reklame.NoDocPemberitauan;
import javax.servlet.http.HttpServletRequest;

public class FrmNoDocPemberitauan extends FRMHandler implements I_FRMInterface, I_FRMType {

    private NoDocPemberitauan entNoDocPemberitauan;
    public static final String FRM_NAME_NO_DOC_PEMBERITAUAN = "FRM_NAME_NO_DOC_PEMBERITAUAN";
    public static final int FRM_FIELD_ID_NOTIF = 0;
    public static final int FRM_FIELD_ID_SKPD_MAIN = 1;
    public static final int FRM_FIELD_NO = 2;
    public static final int FRM_FIELD_TANGGAL = 3;

    public static String[] fieldNames = {
        "FRM_FIELD_ID_NOTIF",
        "FRM_FIELD_ID_SKPD_MAIN",
        "FRM_FIELD_NO",
        "FRM_FIELD_TANGGAL"
    };

    public static int[] fieldTypes = {
        TYPE_LONG,
        TYPE_LONG,
        TYPE_INT,
        TYPE_DATE
    };

    public FrmNoDocPemberitauan() {
    }

    public FrmNoDocPemberitauan(NoDocPemberitauan entNoDocPemberitauan) {
        this.entNoDocPemberitauan = entNoDocPemberitauan;
    }

    public FrmNoDocPemberitauan(HttpServletRequest request, NoDocPemberitauan entNoDocPemberitauan) {
        super(new FrmNoDocPemberitauan(entNoDocPemberitauan), request);
        this.entNoDocPemberitauan = entNoDocPemberitauan;
    }

    public String getFormName() {
        return FRM_NAME_NO_DOC_PEMBERITAUAN;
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

    public NoDocPemberitauan getEntityObject() {
        return entNoDocPemberitauan;
    }

    public void requestEntityObject(NoDocPemberitauan entNoDocPemberitauan) {
        try {
            this.requestParam();
            entNoDocPemberitauan.setIdNotif(getLong(FRM_FIELD_ID_NOTIF));
            entNoDocPemberitauan.setIdSkpdMain(getLong(FRM_FIELD_ID_SKPD_MAIN));
            entNoDocPemberitauan.setNo(getInt(FRM_FIELD_NO));
            entNoDocPemberitauan.setTanggal(getDate(FRM_FIELD_TANGGAL));
        } catch (Exception e) {
            System.out.println("Error on requestEntityObject : " + e.toString());
        }
    }

}
