package com.dimata.wponline.form.abt;


import com.dimata.qdep.form.FRMHandler;
import com.dimata.qdep.form.FRMQueryString;
import com.dimata.qdep.form.I_FRMInterface;
import com.dimata.qdep.form.I_FRMType;
import com.dimata.wponline.entity.abt.AbtMasterMain;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import javax.servlet.http.HttpServletRequest;

public class FrmAbtMasterMain extends FRMHandler implements I_FRMInterface, I_FRMType {
  private AbtMasterMain entAbtMasterMain;
  public static final String FRM_NAME_ABT_MASTER_MAIN = "FRM_NAME_ABT_MASTER_MAIN";
  public static final int FRM_FIELD_ABT_ID = 0;
  public static final int FRM_FIELD_ABT_JANGKAUAN = 1;
  public static final int FRM_FIELD_START_DATE = 2;
  public static final int FRM_FIELD_END_DATE = 3;
  public static final int FRM_FIELD_RANGE_START = 4;
  public static final int FRM_FIELD_RANGE_END = 5;
  public static final int FRM_FIELD_PARENT_ABT = 6;


public static String[] fieldNames = {
    "FRM_FIELD_ABT_ID",
    "FRM_FIELD_ABT_JANGKAUAN",
    "FRM_FIELD_START_DATE",
    "FRM_FIELD_END_DATE",
    "FRM_FIELD_RANGE_START",
    "FRM_FIELD_RANGE_END",
    "FRM_FIELD_PARENT_ABT"
};

public static int[] fieldTypes = {
    TYPE_LONG,
    TYPE_LONG,
    TYPE_DATE,
    TYPE_DATE,
    TYPE_INT,
    TYPE_INT,
    TYPE_LONG
};

public FrmAbtMasterMain() {
}

public FrmAbtMasterMain(AbtMasterMain entAbtMasterMain) {
this.entAbtMasterMain = entAbtMasterMain;
}

public FrmAbtMasterMain(HttpServletRequest request, AbtMasterMain entAbtMasterMain) {
super(new FrmAbtMasterMain(entAbtMasterMain), request);
this.entAbtMasterMain = entAbtMasterMain;
}

public String getFormName() {
return FRM_NAME_ABT_MASTER_MAIN;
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

public AbtMasterMain getEntityObject() {
return entAbtMasterMain;
}

public void requestEntityObject(AbtMasterMain entAbtMasterMain,HttpServletRequest request) {
    DateFormat format = new SimpleDateFormat("yyyy-MM-dd");
try {
this.requestParam();
    entAbtMasterMain.setABT_ID(getLong(FRM_FIELD_ABT_ID));
    entAbtMasterMain.setABT_JANGKAUAN(getLong(FRM_FIELD_ABT_JANGKAUAN));
    
    //parse date 
    String  date_start = FRMQueryString.requestString(request,FrmAbtMasterMain.fieldNames[FrmAbtMasterMain.FRM_FIELD_START_DATE]);
    Date dtStart = format.parse(date_start);
    entAbtMasterMain.setSTART_DATE(dtStart);
    //pase date
    //parse date 
    String  date_end = FRMQueryString.requestString(request,FrmAbtMasterMain.fieldNames[FrmAbtMasterMain.FRM_FIELD_END_DATE]);
    Date dtEnd = format.parse(date_end);
    
    entAbtMasterMain.setEND_DATE(dtEnd);
    entAbtMasterMain.setRANGE_START(getInt(FRM_FIELD_RANGE_START));
    entAbtMasterMain.setRANGE_END(getInt(FRM_FIELD_RANGE_END));
    entAbtMasterMain.setpARENT_ABT(getLong(FRM_FIELD_PARENT_ABT));
} catch (Exception e) {
System.out.println("Error on requestEntityObject : " + e.toString());
}
}

}