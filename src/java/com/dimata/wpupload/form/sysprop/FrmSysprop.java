package com.dimata.wpupload.form.sysprop;

import static com.dimata.qdep.db.I_DBType.TYPE_TIMESTAMP;
import com.dimata.qdep.form.FRMHandler;
import com.dimata.qdep.form.I_FRMInterface;
import com.dimata.qdep.form.I_FRMType;
import com.dimata.wpupload.entity.sysprop.Sysprop;
import javax.servlet.http.HttpServletRequest;

public class FrmSysprop extends FRMHandler implements I_FRMInterface, I_FRMType {
  private Sysprop entSysprop;
  public static final String FRM_NAME_SYSPROP = "FRM_NAME_SYSPROP";
  public static final int FRM_FIELD_SYSPROP_ID = 0;
  public static final int FRM_FIELD_NAME = 1;
  public static final int FRM_FIELD_VALUEPROP = 2;
  public static final int FRM_FIELD_VALTYPE = 3;
  public static final int FRM_FIELD_GROUPPROP = 4;
  public static final int FRM_FIELD_DISTYPE = 5;
  public static final int FRM_FIELD_NOTE = 6;
  public static final int FRM_FIELD_PO_TYPE = 7;
  public static final int FRM_FIELD_LAST_UPDATE = 8;


public static String[] fieldNames = {
    "FRM_FIELD_SYSPROP_ID",
    "FRM_FIELD_NAME",
    "FRM_FIELD_VALUEPROP",
    "FRM_FIELD_VALTYPE",
    "FRM_FIELD_GROUPPROP",
    "FRM_FIELD_DISTYPE",
    "FRM_FIELD_NOTE",
    "FRM_FIELD_PO_TYPE",
    "FRM_FIELD_LAST_UPDATE"
};

public static int[] fieldTypes = {
    TYPE_LONG,
    TYPE_STRING,
    TYPE_STRING,
    TYPE_STRING,
    TYPE_STRING,
    TYPE_STRING,
    TYPE_STRING,
    TYPE_INT,
    TYPE_TIMESTAMP
};

public FrmSysprop() {
}

public FrmSysprop(Sysprop entSysprop) {
this.entSysprop = entSysprop;
}

public FrmSysprop(HttpServletRequest request, Sysprop entSysprop) {
super(new FrmSysprop(entSysprop), request);
this.entSysprop = entSysprop;
}

public String getFormName() {
return FRM_NAME_SYSPROP;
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

public Sysprop getEntityObject() {
return entSysprop;
}

public void requestEntityObject(Sysprop entSysprop) {
try {
this.requestParam();
    entSysprop.setSYSPROP_ID(getLong(FRM_FIELD_SYSPROP_ID));
    entSysprop.setNAME(getString(FRM_FIELD_NAME));
    entSysprop.setVALUEPROP(getString(FRM_FIELD_VALUEPROP));
    entSysprop.setVALTYPE(getString(FRM_FIELD_VALTYPE));
    entSysprop.setGROUPPROP(getString(FRM_FIELD_GROUPPROP));
    entSysprop.setDISTYPE(getString(FRM_FIELD_DISTYPE));
    entSysprop.setNOTE(getString(FRM_FIELD_NOTE));
    entSysprop.setPO_TYPE(getInt(FRM_FIELD_PO_TYPE));
    entSysprop.setLAST_UPDATE(getDate(FRM_FIELD_LAST_UPDATE));
} catch (Exception e) {
System.out.println("Error on requestEntityObject : " + e.toString());
}
}

}