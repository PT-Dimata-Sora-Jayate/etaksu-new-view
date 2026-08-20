package com.dimata.iklan.form.iklan_master_detail;

import com.dimata.iklan.entity.iklan_master_detail.IklanMasterDetail;
import com.dimata.qdep.form.FRMHandler;
import com.dimata.qdep.form.I_FRMInterface;
import com.dimata.qdep.form.I_FRMType;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import javax.servlet.http.HttpServletRequest;

public class FrmIklanMasterDetail extends FRMHandler implements I_FRMInterface, I_FRMType {

    private IklanMasterDetail entIklanMasterDetail;
    public static final String FRM_NAME_IKLAN_MASTER_DETAIL = "FRM_NAME_IKLAN_MASTER_DETAIL";
    public static final int FRM_FIELD_REK_DETAIL_ID = 0;
    public static final int FRM_FIELD_REK_MAIN_ID = 1;
    public static final int FRM_FIELD_PERIODE_ID = 2;
    public static final int FRM_FIELD_SATUAN_ID = 3;
    public static final int FRM_FIELD_NILAI_STRATEGIS = 4;
    public static final int FRM_FIELD_NJOP = 5;
    public static final int FRM_FIELD_NILAI_SEWA = 6;
    public static final int FRM_FIELD_TARIF = 7;
    public static final int FRM_FIELD_JUMLAH_PAJAK = 8;
    public static final int FRM_FIELD_REG_DATE = 9;
    public static final int FRM_FIELD_EDIT_DATE = 10;

    public static String[] fieldNames = {
        "FRM_FIELD_REK_DETAIL_ID",
        "FRM_FIELD_REK_MAIN_ID",
        "FRM_FIELD_PERIODE_ID",
        "FRM_FIELD_SATUAN_ID",
        "FRM_FIELD_NILAI_STRATEGIS",
        "FRM_FIELD_NJOP",
        "FRM_FIELD_NILAI_SEWA",
        "FRM_FIELD_TARIF",
        "FRM_FIELD_JUMLAH_PAJAK",
        "FRM_FIELD_REG_DATE",
        "FRM_FIELD_EDIT_DATE"
    };

    public static int[] fieldTypes = {
        TYPE_LONG,
        TYPE_LONG,
        TYPE_LONG,
        TYPE_LONG,
        TYPE_FLOAT,
        TYPE_FLOAT,
        TYPE_FLOAT,
        TYPE_FLOAT,
        TYPE_FLOAT,
        TYPE_DATE,
        TYPE_DATE
    };

    public FrmIklanMasterDetail() {
    }

    public FrmIklanMasterDetail(IklanMasterDetail entIklanMasterDetail) {
        this.entIklanMasterDetail = entIklanMasterDetail;
    }

    public FrmIklanMasterDetail(HttpServletRequest request, IklanMasterDetail entIklanMasterDetail) {
        super(new FrmIklanMasterDetail(entIklanMasterDetail), request);
        this.entIklanMasterDetail = entIklanMasterDetail;
    }

    public String getFormName() {
        return FRM_NAME_IKLAN_MASTER_DETAIL;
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

    public IklanMasterDetail getEntityObject() {
        return entIklanMasterDetail;
    }

    public void requestEntityObject(IklanMasterDetail entIklanMasterDetail) {
        try {
            this.requestParam();
            entIklanMasterDetail.setRek_detail_id(getLong(FRM_FIELD_REK_DETAIL_ID));
            entIklanMasterDetail.setRek_main_id(getLong(FRM_FIELD_REK_MAIN_ID));
            entIklanMasterDetail.setPeriode_id(getLong(FRM_FIELD_PERIODE_ID));
            entIklanMasterDetail.setSatuan_id(getLong(FRM_FIELD_SATUAN_ID));
            entIklanMasterDetail.setNilai_strategis(getFloat(FRM_FIELD_NILAI_STRATEGIS));
            entIklanMasterDetail.setNjop(getFloat(FRM_FIELD_NJOP));
            entIklanMasterDetail.setNilai_sewa(getFloat(FRM_FIELD_NILAI_SEWA));
            entIklanMasterDetail.setTarif(getFloat(FRM_FIELD_TARIF));
            entIklanMasterDetail.setJumlahPajak(getFloat(FRM_FIELD_JUMLAH_PAJAK));
            //set date
            DateFormat df = new SimpleDateFormat("dd-MM-yy HH:mm:ss");
            Date dateobj = new Date();
            entIklanMasterDetail.setReg_date(dateobj);//getDate(FRM_FIELD_REG_DATE));
            entIklanMasterDetail.setEdit_date(dateobj);//getDate(FRM_FIELD_EDIT_DATE));
        } catch (Exception e) {
            System.out.println("Error on requestEntityObject : " + e.toString());
        }
    }

}
