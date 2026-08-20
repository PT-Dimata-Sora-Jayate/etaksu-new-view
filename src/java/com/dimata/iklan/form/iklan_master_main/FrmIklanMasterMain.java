package com.dimata.iklan.form.iklan_master_main;

import com.dimata.iklan.entity.iklan_master_main.IklanMasterMain;
import com.dimata.qdep.form.FRMHandler;
import com.dimata.qdep.form.FRMQueryString;
import com.dimata.qdep.form.I_FRMInterface;
import com.dimata.qdep.form.I_FRMType;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import javax.servlet.http.HttpServletRequest;

public class FrmIklanMasterMain extends FRMHandler implements I_FRMInterface, I_FRMType {

    private IklanMasterMain entIklanMasterMain;
    public static final String FRM_NAME_IKLAN_MASTER_MAIN = "FRM_NAME_IKLAN_MASTER_MAIN";
    public static final int FRM_FIELD_REK_MAIN_ID = 0;
    public static final int FRM_FIELD_REK_JENIS_ID = 1;
    public static final int FRM_FIELD_REK_LOKASI_ID = 2;
    public static final int FRM_FIELD_START_DATE = 3;
    public static final int FRM_FIELD_END_DATE = 4;
    public static final int FRM_FIELD_REG_DATE = 5;
    public static final int FRM_FIELD_EDIT_DATE = 6;
    public static final int FRM_FIELD_OID_MAIN_PERIODE = 7;

    public static String[] fieldNames = {
        "FRM_FIELD_REK_MAIN_ID",
        "FRM_FIELD_REK_JENIS_ID",
        "FRM_FIELD_REK_LOKASI_ID",
        "FRM_FIELD_START_DATE",
        "FRM_FIELD_END_DATE",
        "FRM_FIELD_REG_DATE",
        "FRM_FIELD_EDIT_DATE",
        "FRM_FIELD_OID_MAIN_PERIODE"
    };

    public static int[] fieldTypes = {
        TYPE_LONG,
        TYPE_LONG,
        TYPE_LONG,
        TYPE_DATE,
        TYPE_DATE,
        TYPE_DATE,
        TYPE_DATE,
        TYPE_LONG
    };

    public FrmIklanMasterMain() {
    }

    public FrmIklanMasterMain(IklanMasterMain entIklanMasterMain) {
        this.entIklanMasterMain = entIklanMasterMain;
    }

    public FrmIklanMasterMain(HttpServletRequest request, IklanMasterMain entIklanMasterMain) {
        super(new FrmIklanMasterMain(entIklanMasterMain), request);
        this.entIklanMasterMain = entIklanMasterMain;
    }

    public String getFormName() {
        return FRM_NAME_IKLAN_MASTER_MAIN;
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

    public IklanMasterMain getEntityObject() {
        return entIklanMasterMain;
    }

    public void requestEntityObject(IklanMasterMain entIklanMasterMain) {
        try {
            this.requestParam();
            entIklanMasterMain.setRek_main_id(getLong(FRM_FIELD_REK_MAIN_ID));
            entIklanMasterMain.setRek_jenis_id(getLong(FRM_FIELD_REK_JENIS_ID));
            entIklanMasterMain.setRek_lokasi(getLong(FRM_FIELD_REK_LOKASI_ID));
            entIklanMasterMain.setStart_date(getDate(FRM_FIELD_START_DATE));
            entIklanMasterMain.setEnd_date(getDate(FRM_FIELD_END_DATE));
            entIklanMasterMain.setReg_date(getDate(FRM_FIELD_REG_DATE));
            entIklanMasterMain.setEdit_date(getDate(FRM_FIELD_EDIT_DATE));
        } catch (Exception e) {
            System.out.println("Error on requestEntityObject : " + e.toString());
        }
    }
    
    public void requestEntityObject1(IklanMasterMain entIklanMasterMain,HttpServletRequest request) {
        try {
            DateFormat format = new SimpleDateFormat("yyyy-MM-dd");
            this.requestParam();
            entIklanMasterMain.setRek_main_id(getLong(FRM_FIELD_REK_MAIN_ID));
            entIklanMasterMain.setRek_jenis_id(getLong(FRM_FIELD_REK_JENIS_ID));
            entIklanMasterMain.setRek_lokasi(getLong(FRM_FIELD_REK_LOKASI_ID));
            String Statr_date = FRMQueryString.requestString(request,FrmIklanMasterMain.fieldNames[FrmIklanMasterMain.FRM_FIELD_START_DATE]);
            Date dtStart = format.parse(Statr_date);
            entIklanMasterMain.setStart_date(dtStart);
            String End_date = FRMQueryString.requestString(request,FrmIklanMasterMain.fieldNames[FrmIklanMasterMain.FRM_FIELD_END_DATE]);
            Date dtend = format.parse(End_date);
            entIklanMasterMain.setEnd_date(dtend);
            entIklanMasterMain.setReg_date(getDate(FRM_FIELD_REG_DATE));
            entIklanMasterMain.setEdit_date(getDate(FRM_FIELD_EDIT_DATE));
            entIklanMasterMain.setOid_main_periode(getLong(FRM_FIELD_OID_MAIN_PERIODE));
        } catch (Exception e) {
            System.out.println("Error on requestEntityObject : " + e.toString());
        }
    }
}
