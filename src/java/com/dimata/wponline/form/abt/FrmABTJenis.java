/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.dimata.wponline.form.abt;

import com.dimata.qdep.form.FRMHandler;
import com.dimata.qdep.form.I_FRMInterface;
import com.dimata.qdep.form.I_FRMType;
import com.dimata.wponline.entity.abt.ABTJenis;
import javax.servlet.http.HttpServletRequest;

/**
 *
 * @author ESC
 */
public class FrmABTJenis extends FRMHandler implements I_FRMInterface, I_FRMType {

    private ABTJenis entABTJenis;
    public static final String FRM_NAME_ABT_JENIS = "FRM_NAME_ABT_JENIS";
    public static final int FRM_FIELD_ABT_JENIS_ID = 0;
    public static final int FRM_FIELD_ABT_JENIS_KD = 1;
    public static final int FRM_FIELD_ABT_JENIS_NAMA = 2;

    public static String[] fieldNames = {
        "FRM_FIELD_ABT_JENIS_ID",
        "FRM_FIELD_ABT_JENIS_KD",
        "FRM_FIELD_ABT_JENIS_NAMA"
    };

    public static int[] fieldTypes = {
        TYPE_LONG,
        TYPE_STRING,
        TYPE_STRING
    };

    public FrmABTJenis() {
    }

    public FrmABTJenis(ABTJenis entAbtJenis) {
        this.entABTJenis = entAbtJenis;
    }

    public FrmABTJenis(HttpServletRequest request, ABTJenis entABTJenis) {
        super(new FrmABTJenis(entABTJenis), request);
        this.entABTJenis = entABTJenis;
    }

    public String getFormName() {
        return FRM_NAME_ABT_JENIS;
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

    public ABTJenis getEntityObject() {
        return entABTJenis;
    }

    public void requestEntityObject(ABTJenis entAbtJenis) {
        try {
            this.requestParam();
            entAbtJenis.setAbtJenisId(getLong(FRM_FIELD_ABT_JENIS_ID));
            entAbtJenis.setAbtJenisKd(getString(FRM_FIELD_ABT_JENIS_KD));
            entAbtJenis.setAbtJenisNama(getString(FRM_FIELD_ABT_JENIS_NAMA));
        } catch (Exception e) {
            System.out.println("Error on requestEntityObject : " + e.toString());
        }
    }
}
