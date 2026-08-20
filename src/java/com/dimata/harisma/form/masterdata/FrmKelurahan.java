/* 
 * Form Name  	:  FrmKecamatan.java
 * Created on 	:  [date] [time] AM/PM 
 * 
 * @author  	:  [authorName] 
 * @version  	:  [version] 
 */
/*******************************************************************
 * Class Description 	: [project description ... ] 
 * Imput Parameters 	: [input parameter ...] 
 * Output 		: [output ...] 
 *******************************************************************/
package com.dimata.harisma.form.masterdata;

/* java package */
import com.dimata.harisma.form.masterdata.*;
import com.dimata.qdep.form.FRMHandler;
import com.dimata.qdep.form.I_FRMInterface;
import com.dimata.qdep.form.I_FRMType;
import com.dimata.harisma.entity.masterdata.Kelurahan;

import javax.servlet.http.HttpServletRequest;

public class FrmKelurahan extends FRMHandler implements I_FRMInterface, I_FRMType {

    private Kelurahan kelurahan;
    public static final String FRM_NAME_KELURAHAN = "FRM_NAME_KELURAHAN";
    public static final int FRM_FIELD_ID_KELURAHAN = 0;
    public static final int FRM_FIELD_KD_KELURAHAN = 1;
    public static final int FRM_FIELD_NM_KELURAHAN = 2;
    public static final int FRM_FIELD_ID_KECAMATAN = 3;
//    public static final int FRM_FIELD_ID_KABUPATEN = 4;
//    public static final int FRM_FIELD_ID_PROPINSI = 5;
//    public static final int FRM_FIELD_ID_NEGARA = 6;
    public static String[] fieldNames = {
        "FRM_FIELD_ID_KELURAHAN", "FRM_FIELD_KD_KELURAHAN",
        "FRM_FIELD_NM_KELURAHAN", "FRM_FIELD_ID_KECAMATAN"//,"FRM_FIELD_ID_KABUPATEN","FRM_FIELD_ID_PROPINSI", "FRM_FIELD_ID_NEGARA"
    };
    public static int[] fieldTypes = {
        TYPE_LONG, TYPE_STRING,
        TYPE_STRING + ENTRY_REQUIRED, TYPE_LONG + ENTRY_REQUIRED//, TYPE_LONG + ENTRY_REQUIRED, TYPE_LONG + ENTRY_REQUIRED, TYPE_LONG + ENTRY_REQUIRED
    };

    public FrmKelurahan() {
    }

    public FrmKelurahan(Kelurahan kelurahan) {
        this.kelurahan = kelurahan;
    }

    public FrmKelurahan(HttpServletRequest request, Kelurahan kelurahan) {
        super(new FrmKelurahan(kelurahan), request);
        this.kelurahan = kelurahan;
    }

    public String getFormName() {
        return FRM_NAME_KELURAHAN;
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

    public Kelurahan getEntityObject() {
        return kelurahan;
    }

    public void requestEntityObject(Kelurahan kelurahan) {
        try {
            this.requestParam();
            kelurahan.setKdKelurahan(getString(FRM_FIELD_KD_KELURAHAN));
            kelurahan.setNmKelurahan(getString(FRM_FIELD_NM_KELURAHAN));
            kelurahan.setIdKecamatan(getLong(FRM_FIELD_ID_KECAMATAN));
//            kelurahan.setIdKabupaten(getLong(FRM_FIELD_ID_KABUPATEN));
//            kelurahan.setIdPropinsi(getLong(FRM_FIELD_ID_PROPINSI));
//            kelurahan.setIdNegara(getLong(FRM_FIELD_ID_NEGARA));
        } catch (Exception e) {
            System.out.println("Error on requestEntityObject : " + e.toString());
        }
    }
}
