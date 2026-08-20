package com.dimata.wpupload.form.reklame;

import com.dimata.qdep.form.FRMHandler;
import com.dimata.qdep.form.I_FRMInterface;
import com.dimata.qdep.form.I_FRMType;
import com.dimata.wpupload.entity.reklame.Reklamedenda;
import javax.servlet.http.HttpServletRequest;

public class FrmReklamedenda extends FRMHandler implements I_FRMInterface, I_FRMType {

    private Reklamedenda entReklamedenda;
    public static final String FRM_NAME_REKLAMEDENDA = "FRM_NAME_REKLAMEDENDA";
    public static final int FRM_FIELD_DENDA_ID = 0;
    public static final int FRM_FIELD_SKPD_MAIN_ID = 1;
    public static final int FRM_FIELD_JUMLAH_DENDA = 2; 
    public static final int FRM_FIELD_KODE_SKPD = 3;
    public static final int FRM_FIELD_BESAR_DENDA = 4;

    public static String[] fieldNames = {
        "FRM_FIELD_DENDA_ID",
        "FRM_FIELD_SKPD_MAIN_ID",
        "FRM_FIELD_JUMLAH_DENDA",
        "FRM_FIELD_KODE_SKPD_DENDA",
        "BESAR_DENDA"
    };

    public static int[] fieldTypes = {
        TYPE_LONG,
        TYPE_LONG,
        TYPE_FLOAT,
        TYPE_LONG,
        TYPE_INT
    };

    public FrmReklamedenda() {
    }

    public FrmReklamedenda(Reklamedenda entReklamedenda) {
        this.entReklamedenda = entReklamedenda;
    }

    public FrmReklamedenda(HttpServletRequest request, Reklamedenda entReklamedenda) {
        super(new FrmReklamedenda(entReklamedenda), request);
        this.entReklamedenda = entReklamedenda;
    }

    public String getFormName() {
        return FRM_NAME_REKLAMEDENDA;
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

    public Reklamedenda getEntityObject() {
        return entReklamedenda;
    }

    /**
     * get data denda dari form
     * @param entReklamedenda 
     */
    public void requestEntityObject(Reklamedenda entReklamedenda) {
        try {
            this.requestParam();
            entReklamedenda.setDenda_id(getLong(FRM_FIELD_DENDA_ID));
            entReklamedenda.setSkpd_main_id(getLong(FRM_FIELD_SKPD_MAIN_ID));
            entReklamedenda.setJumlah_denda(getFloat(FRM_FIELD_JUMLAH_DENDA));
            entReklamedenda.setBesar_denda(getInt(FRM_FIELD_BESAR_DENDA));
            entReklamedenda.setKode_skpd(getLong(FRM_FIELD_KODE_SKPD));
        } catch (Exception e) {
            System.out.println("Error on requestEntityObject : " + e.toString());
        }
    }

}
