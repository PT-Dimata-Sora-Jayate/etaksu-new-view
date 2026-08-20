package com.dimata.wpupload.form.namaKabid;

import com.dimata.qdep.form.FRMHandler;
import com.dimata.qdep.form.I_FRMInterface;
import com.dimata.qdep.form.I_FRMType;
import com.dimata.util.Formater;
import com.dimata.wpupload.entity.namaKabid.NamaKabid;
import javax.servlet.http.HttpServletRequest;

public class FrmNamaKabid extends FRMHandler implements I_FRMInterface, I_FRMType {

    private NamaKabid entNamaKabid;
    public static final String FRM_NAME_NAMA_KABID = "FRM_NAME_NAMA_KABID";
    public static final int FRM_FIELD_ID_KABID = 0;
    public static final int FRM_FIELD_NAMA_KABID = 1;
    public static final int FRM_FIELD_NIP = 2;
    public static final int FRM_FIELD_TANGGAL_BERLAKU = 3;

    public static String[] fieldNames = {
        "FRM_FIELD_ID_KABID",
        "FRM_FIELD_NAMA_KABID",
        "FRM_FIELD_NIP",
        "FRM_FIELD_TANGGAL_BERLAKU"
    };

    public static int[] fieldTypes = {
        TYPE_LONG,
        TYPE_STRING,
        TYPE_STRING,
        TYPE_STRING
    };

    public FrmNamaKabid() {
    }

    public FrmNamaKabid(NamaKabid entNamaKabid) {
        this.entNamaKabid = entNamaKabid;
    }

    public FrmNamaKabid(HttpServletRequest request, NamaKabid entNamaKabid) {
        super(new FrmNamaKabid(entNamaKabid), request);
        this.entNamaKabid = entNamaKabid;
    }

    public String getFormName() {
        return FRM_NAME_NAMA_KABID;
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

    public NamaKabid getEntityObject() {
        return entNamaKabid;
    }

    public void requestEntityObject(NamaKabid entNamaKabid) {
        try {
            this.requestParam();
            entNamaKabid.setId_kabid(getLong(FRM_FIELD_ID_KABID));
            entNamaKabid.setNama_kabid(getString(FRM_FIELD_NAMA_KABID));
            entNamaKabid.setNip(getString(FRM_FIELD_NIP));
            String data = getString(FRM_FIELD_TANGGAL_BERLAKU);
            entNamaKabid.setTanggal_berlaku(Formater.formatDate(data, "yyyy-MM-dd"));
        } catch (Exception e) {
            System.out.println("Error on requestEntityObject : " + e.toString());
        }
    }

}
