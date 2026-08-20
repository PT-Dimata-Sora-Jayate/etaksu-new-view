package com.dimata.wpupload.form.esptpd;

import com.dimata.qdep.form.FRMHandler;
import com.dimata.qdep.form.I_FRMInterface;
import com.dimata.qdep.form.I_FRMType;
import com.dimata.wpupload.entity.esptpd.ReklameSkpdDetail;
import javax.servlet.http.HttpServletRequest; 

public class FrmReklameSkpdDetail extends FRMHandler implements I_FRMInterface, I_FRMType {

    private ReklameSkpdDetail entReklameSkpdDetail;
    public static final String FRM_NAME_REKLAME_SKPD_DETAIL = "FRM_NAME_REKLAME_SKPD_DETAIL";
    public static final int FRM_FIELD_SKPD_DETAIL_ID = 0;
    public static final int FRM_FIELD_SKPD_MAIN_ID = 1;
    public static final int FRM_FIELD_REK_JENIS_ID = 2;
    public static final int FRM_FIELD_PANJANG = 3;
    public static final int FRM_FIELD_LEBAR = 4;
    public static final int FRM_FIELD_SISI = 5;
    public static final int FRM_FIELD_JUMLAH = 6;
    public static final int FRM_FIELD_TARIF = 7;
    public static final int FRM_FIELD_NILAI_PAJAK = 8;
    public static final int FRM_FIELD_TOTAL = 9;
    public static final int FRM_FIELD_REG_DATE = 10;
    public static final int FRM_FIELD_EDIT_DATE = 11;
    
    public static final int FRM_FIELD_LOKASI_PEMASANGAN_DETAIL = 12;
    public static final int FRM_FIELD_ID_KEC_DETAIL = 13;
    public static final int FRM_FIELD_ID_KEL_DETAIL = 14;

    public static String[] fieldNames = {
        "FRM_FIELD_SKPD_DETAIL_ID",
        "FRM_FIELD_SKPD_MAIN_ID",
        "FRM_FIELD_REK_JENIS_ID",
        "FRM_FIELD_PANJANG",
        "FRM_FIELD_LEBAR",
        "FRM_FIELD_SISI",
        "FRM_FIELD_JUMLAH",
        "FRM_FIELD_TARIF",
        "FRM_FIELD_NILAI_PAJAK",
        "FRM_FIELD_TOTAL",
        "FRM_FIELD_REG_DATE",
        "FRM_FIELD_EDIT_DATE",
        
        "FRM_FIELD_LOCKASI_PEMSANGAN_DETAIL",
        "FRM_FIELD_ID_KEC_DETAIL",
        "FRM_FIELD_ID_KEL_DETAIL"
        
    };

    public static int[] fieldTypes = {
        TYPE_LONG,
        TYPE_LONG,
        TYPE_LONG,
        TYPE_FLOAT,
        TYPE_FLOAT,
        TYPE_INT,
        TYPE_INT,
        TYPE_FLOAT,
        TYPE_FLOAT,
        TYPE_FLOAT,
        TYPE_DATE,
        TYPE_DATE,
        
        TYPE_STRING,
        TYPE_LONG,
        TYPE_LONG
        
    };

    public FrmReklameSkpdDetail() {
    }

    public FrmReklameSkpdDetail(ReklameSkpdDetail entReklameSkpdDetail) {
        this.entReklameSkpdDetail = entReklameSkpdDetail;
    }

    public FrmReklameSkpdDetail(HttpServletRequest request, ReklameSkpdDetail entReklameSkpdDetail) {
        super(new FrmReklameSkpdDetail(entReklameSkpdDetail), request);
        this.entReklameSkpdDetail = entReklameSkpdDetail;
    }

    public String getFormName() {
        return FRM_NAME_REKLAME_SKPD_DETAIL;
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

    public ReklameSkpdDetail getEntityObject() {
        return entReklameSkpdDetail;
    }

    public void requestEntityObject(ReklameSkpdDetail entReklameSkpdDetail) {
        try {
            this.requestParam();
            entReklameSkpdDetail.setSkpd_detail_id(getLong(FRM_FIELD_SKPD_DETAIL_ID));
            entReklameSkpdDetail.setSkpd_main_id(getLong(FRM_FIELD_SKPD_MAIN_ID));
            entReklameSkpdDetail.setRek_jenis_id(getLong(FRM_FIELD_REK_JENIS_ID));
            entReklameSkpdDetail.setPanjang(getDouble(FRM_FIELD_PANJANG));
            entReklameSkpdDetail.setLebar(getDouble(FRM_FIELD_LEBAR));
            entReklameSkpdDetail.setSisi(getInt(FRM_FIELD_SISI));
            entReklameSkpdDetail.setJumlah(getInt(FRM_FIELD_JUMLAH));
            entReklameSkpdDetail.setTarif(getFloat(FRM_FIELD_TARIF));
            entReklameSkpdDetail.setNilai_pajak(getFloat(FRM_FIELD_NILAI_PAJAK));
            entReklameSkpdDetail.setTotal(getDouble(FRM_FIELD_TOTAL));
            entReklameSkpdDetail.setReg_date(getDate(FRM_FIELD_REG_DATE));
            entReklameSkpdDetail.setEdit_date(getDate(FRM_FIELD_EDIT_DATE));
            
            entReklameSkpdDetail.setLokasiPemasangan(getString(FRM_FIELD_LOKASI_PEMASANGAN_DETAIL));
            entReklameSkpdDetail.setIdKec(getLong(FRM_FIELD_ID_KEC_DETAIL));
            entReklameSkpdDetail.setIdKel(getLong(FRM_FIELD_ID_KEL_DETAIL));
        } catch (Exception e) {
            System.out.println("Error on requestEntityObject : " + e.toString());
        }
    }

}
