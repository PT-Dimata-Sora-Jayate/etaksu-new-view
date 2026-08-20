package com.dimata.wpupload.form.parkir;

import com.dimata.qdep.form.FRMHandler;
import com.dimata.qdep.form.I_FRMInterface;
import com.dimata.qdep.form.I_FRMType;
import com.dimata.wpupload.entity.parkir.TarifParkir;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import javax.servlet.http.HttpServletRequest;

public class FrmTarifParkir extends FRMHandler implements I_FRMInterface, I_FRMType {

    private TarifParkir entTarifParkir;
    public static final String FRM_NAME_TARIF_PARKIR = "FRM_NAME_TARIF_PARKIR";
    public static final int FRM_FIELD_ID_TARIF = 0;
    public static final int FRM_FIELD_TARIF = 1;
    public static final int FRM_FIELD_TGL_BERLAKU = 2;

    public static String[] fieldNames = {
        "FRM_FIELD_ID_TARIF",
        "FRM_FIELD_TARIF",
        "FRM_FIELD_TGL_BERLAKU"
    };

    public static int[] fieldTypes = {
        TYPE_LONG,
        TYPE_FLOAT,
        TYPE_STRING
    };

    public FrmTarifParkir() {
    }

    public FrmTarifParkir(TarifParkir entTarifParkir) {
        this.entTarifParkir = entTarifParkir;
    }

    public FrmTarifParkir(HttpServletRequest request, TarifParkir entTarifParkir) {
        super(new FrmTarifParkir(entTarifParkir), request);
        this.entTarifParkir = entTarifParkir;
    }

    public String getFormName() {
        return FRM_NAME_TARIF_PARKIR;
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

    public TarifParkir getEntityObject() {
        return entTarifParkir;
    }
    
    public void requestEntityObject(TarifParkir entTarifParkir) {
        try {
            this.requestParam();
            
            DateFormat dateformat = new SimpleDateFormat("yyyy-MM-dd");
            String tglBerlaku = getString(FRM_FIELD_TGL_BERLAKU);
            Date prsDate = dateformat.parse(tglBerlaku);
            
            entTarifParkir.setIdTarif(getLong(FRM_FIELD_ID_TARIF));
            entTarifParkir.setTarif(getFloat(FRM_FIELD_TARIF));
            entTarifParkir.setTglBerlaku(prsDate);
        } catch (Exception e) {
            System.out.println("Error on requestEntityObject : " + e.toString());
        }
    }

}
