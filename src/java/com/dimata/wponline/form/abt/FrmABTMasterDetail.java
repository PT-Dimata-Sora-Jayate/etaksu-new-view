/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.dimata.wponline.form.abt;

import com.dimata.qdep.form.FRMHandler;
import com.dimata.qdep.form.I_FRMInterface;
import com.dimata.qdep.form.I_FRMType;
import com.dimata.wponline.entity.abt.ABTMasterDetail;
import javax.servlet.http.HttpServletRequest;

/**
 *
 * @author ESC
 */
public class FrmABTMasterDetail extends FRMHandler implements I_FRMInterface, I_FRMType {

    private ABTMasterDetail entABTMasterDetail;
    public static final String FRM_NAME_ABT_MASTER_DETAIL = "FRM_NAME_ABT_MASTER_DETAIL";
    public static final int FRM_FIELD_ABT_DETAIL_ID = 0;
    public static final int FRM_FIELD_ABT_MAIN_ID = 1;
    public static final int FRM_FIELD_ABT_TARIF = 2;
    public static final int FRM_FIELD_USAHA_ID = 3;

    public static String[] fieldNames = {
        "FRM_FIELD_ABT_DETAIL_ID",
        "FRM_FIELD_ABT_MAIN_ID",
        "FRM_FIELD_ABT_TARIF",
        "FRM_FIELD_USAHA_ID"
    };

    public static int[] fieldTypes = {
        TYPE_LONG,
        TYPE_LONG,
        TYPE_INT,
        TYPE_LONG
    };

    public FrmABTMasterDetail() {
    }

    public FrmABTMasterDetail(ABTMasterDetail entABTMasterDetail) {
        this.entABTMasterDetail = entABTMasterDetail;
    }

    public FrmABTMasterDetail(HttpServletRequest request, ABTMasterDetail entABTMasterDetail) {
        super(new FrmABTMasterDetail(entABTMasterDetail), request);
        this.entABTMasterDetail = entABTMasterDetail;
    }

    public String getFormName() {
        return FRM_NAME_ABT_MASTER_DETAIL;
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

    public ABTMasterDetail getEntityObject() {
        return entABTMasterDetail;
    }

    public void requestEntityObject(ABTMasterDetail entABTMasterDetail) {
        try {
            this.requestParam();
            entABTMasterDetail.setAbtDetailId(getLong(FRM_FIELD_ABT_DETAIL_ID));
            entABTMasterDetail.setAbtMainId(getLong(FRM_FIELD_ABT_MAIN_ID));
            entABTMasterDetail.setAbtTarif(getInt(FRM_FIELD_ABT_TARIF));
            entABTMasterDetail.setUsahaId(getLong(FRM_FIELD_USAHA_ID));
        } catch (Exception e) {
            System.out.println("Error on requestEntityObject : " + e.toString());
        }
    }
}
