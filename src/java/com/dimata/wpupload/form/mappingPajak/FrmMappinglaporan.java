package com.dimata.wpupload.form.mappingPajak;

import com.dimata.qdep.form.FRMHandler;
import com.dimata.qdep.form.I_FRMInterface;
import com.dimata.qdep.form.I_FRMType;
import com.dimata.wpupload.entity.mapingLaporan.Mappinglaporan;
import javax.servlet.http.HttpServletRequest;

public class FrmMappinglaporan extends FRMHandler implements I_FRMInterface, I_FRMType {

    private Mappinglaporan entMappinglaporan;
    public static final String FRM_NAME_MAPPINGLAPORAN = "FRM_NAME_MAPPINGLAPORAN";
    public static final int FRM_FIELD_MAPPING_OID_LAPORAN = 0;
    public static final int FRM_FIELD_OID_PAJAK = 1;
    public static final int FRM_FIELD_OID_KETETAPAN = 2;
    public static final int FRM_FIELD_OID_LAPORAN = 3;

    public static String[] fieldNames = {
        "FRM_FIELD_MAPPING_OID_LAPORAN",
        "FRM_FIELD_OID_PAJAK",
        "FRM_FIELD_OID_KETETAPAN",
        "FRM_FIELD_OID_LAPORAN"
    };

    public static int[] fieldTypes = {
        TYPE_LONG,
        TYPE_LONG,
        TYPE_LONG,
        TYPE_LONG
    };

    public FrmMappinglaporan() {
    }

    public FrmMappinglaporan(Mappinglaporan entMappinglaporan) {
        this.entMappinglaporan = entMappinglaporan;
    }

    public FrmMappinglaporan(HttpServletRequest request, Mappinglaporan entMappinglaporan) {
        super(new FrmMappinglaporan(entMappinglaporan), request);
        this.entMappinglaporan = entMappinglaporan;
    }

    public String getFormName() {
        return FRM_NAME_MAPPINGLAPORAN;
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

    public Mappinglaporan getEntityObject() {
        return entMappinglaporan;
    }

    public void requestEntityObject(Mappinglaporan entMappinglaporan) {
        try {
            this.requestParam();
            entMappinglaporan.setMapping_oid_laporan(getLong(FRM_FIELD_MAPPING_OID_LAPORAN));
            entMappinglaporan.setOid_pajak(getLong(FRM_FIELD_OID_PAJAK));
            entMappinglaporan.setOid_ketetapan(getLong(FRM_FIELD_OID_KETETAPAN));
            entMappinglaporan.setOid_laporan(getLong(FRM_FIELD_OID_LAPORAN));
        } catch (Exception e) {
            System.out.println("Error on requestEntityObject : " + e.toString());
        }
    }

}
