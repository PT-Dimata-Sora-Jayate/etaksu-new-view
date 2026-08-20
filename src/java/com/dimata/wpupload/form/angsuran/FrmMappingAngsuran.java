package com.dimata.wpupload.form.angsuran;


import com.dimata.qdep.form.FRMHandler;
import com.dimata.qdep.form.I_FRMInterface;
import com.dimata.qdep.form.I_FRMType;
import com.dimata.wpupload.entity.angsuran.MappingAngsuran;
import javax.servlet.http.HttpServletRequest;

public class FrmMappingAngsuran extends FRMHandler implements I_FRMInterface, I_FRMType {

    private MappingAngsuran entMappingAngsuran;
    public static final String FRM_NAME_MAPPING_ANGSURAN = "FRM_NAME_MAPPING_ANGSURAN";
    public static final int FRM_FIELD_ID_ANGSUR = 0;
    public static final int FRM_FIELD_ID_SPTPD = 1;
    public static final int FRM_FIELD_ID_PARENT = 2;

    public static String[] fieldNames = {
        "FRM_FIELD_ID_ANGSUR",
        "FRM_FIELD_ID_SPTPD",
        "FRM_FIELD_ID_PARENT"
    };

    public static int[] fieldTypes = {
        TYPE_LONG,
        TYPE_LONG,
        TYPE_LONG
    };

    public FrmMappingAngsuran() {
    }

    public FrmMappingAngsuran(MappingAngsuran entMappingAngsuran) {
        this.entMappingAngsuran = entMappingAngsuran;
    }

    public FrmMappingAngsuran(HttpServletRequest request, MappingAngsuran entMappingAngsuran) {
        super(new FrmMappingAngsuran(entMappingAngsuran), request);
        this.entMappingAngsuran = entMappingAngsuran;
    }

    public String getFormName() {
        return FRM_NAME_MAPPING_ANGSURAN;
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

    public MappingAngsuran getEntityObject() {
        return entMappingAngsuran;
    }

    public void requestEntityObject(MappingAngsuran entMappingAngsuran) {
        try {
            this.requestParam();
            entMappingAngsuran.setIdAngsur(getLong(FRM_FIELD_ID_ANGSUR));
            entMappingAngsuran.setIdSptpd(getLong(FRM_FIELD_ID_SPTPD));
            entMappingAngsuran.setIdParent(getLong(FRM_FIELD_ID_PARENT));
        } catch (Exception e) {
            System.out.println("Error on requestEntityObject : " + e.toString());
        }
    }

}
