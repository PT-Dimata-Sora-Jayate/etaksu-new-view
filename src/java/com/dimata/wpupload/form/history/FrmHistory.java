package com.dimata.wpupload.form.history;

import com.dimata.qdep.form.FRMHandler;
import com.dimata.qdep.form.I_FRMInterface;
import com.dimata.qdep.form.I_FRMType;
import com.dimata.wpupload.entity.history.History;
import javax.servlet.http.HttpServletRequest;

public class FrmHistory extends FRMHandler implements I_FRMInterface, I_FRMType {
  private History entHistory;
  public static final String FRM_NAME_HISTORY = "FRM_NAME_HISTORY";
  public static final int FRM_FIELD_LOG_ID = 0;
  public static final int FRM_FIELD_LOG_DOCUMENT_ID = 1;
  public static final int FRM_FIELD_LOG_USER_ID = 2;
  public static final int FRM_FIELD_LOG_LOGIN_NAME = 3;
  public static final int FRM_FIELD_LOG_DOCUMENT_NUMBER = 4;
  public static final int FRM_FIELD_LOG_DOCUMENT_TYPE = 5;
  public static final int FRM_FIELD_LOG_USER_ACTION = 6;
  public static final int FRM_FIELD_LOG_OPEN_URL = 7;
  public static final int FRM_FIELD_LOG_UPDATE_DATE = 8;
  public static final int FRM_FIELD_LOG_APPLICATION = 9;
  public static final int FRM_FIELD_LOG_DETAIL = 10;


public static String[] fieldNames = {
    "FRM_FIELD_LOG_ID",
    "FRM_FIELD_LOG_DOCUMENT_ID",
    "FRM_FIELD_LOG_USER_ID",
    "FRM_FIELD_LOG_LOGIN_NAME",
    "FRM_FIELD_LOG_DOCUMENT_NUMBER",
    "FRM_FIELD_LOG_DOCUMENT_TYPE",
    "FRM_FIELD_LOG_USER_ACTION",
    "FRM_FIELD_LOG_OPEN_URL",
    "FRM_FIELD_LOG_UPDATE_DATE",
    "FRM_FIELD_LOG_APPLICATION",
    "FRM_FIELD_LOG_DETAIL"
};

public static int[] fieldTypes = {
    TYPE_LONG,
    TYPE_LONG,
    TYPE_LONG,
    TYPE_STRING,
    TYPE_STRING,
    TYPE_STRING,
    TYPE_STRING,
    TYPE_STRING,
    TYPE_DATE,
    TYPE_STRING,
    TYPE_STRING
};

public FrmHistory() {
}

public FrmHistory(History entHistory) {
this.entHistory = entHistory;
}

public FrmHistory(HttpServletRequest request, History entHistory) {
super(new FrmHistory(entHistory), request);
this.entHistory = entHistory;
}

public String getFormName() {
return FRM_NAME_HISTORY;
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

public History getEntityObject() {
return entHistory;
}

public void requestEntityObject(History entHistory) {
try {
this.requestParam();
    entHistory.setLOG_ID(getLong(FRM_FIELD_LOG_ID));
    entHistory.setLOG_DOCUMENT_ID(getLong(FRM_FIELD_LOG_DOCUMENT_ID));
    entHistory.setLOG_USER_ID(getLong(FRM_FIELD_LOG_USER_ID));
    entHistory.setLOG_LOGIN_NAME(getString(FRM_FIELD_LOG_LOGIN_NAME));
    entHistory.setLOG_DOCUMENT_NUMBER(getString(FRM_FIELD_LOG_DOCUMENT_NUMBER));
    entHistory.setLOG_DOCUMENT_TYPE(getString(FRM_FIELD_LOG_DOCUMENT_TYPE));
    entHistory.setLOG_USER_ACTION(getString(FRM_FIELD_LOG_USER_ACTION));
    entHistory.setLOG_OPEN_URL(getString(FRM_FIELD_LOG_OPEN_URL));
    entHistory.setLOG_UPDATE_DATE(getDate(FRM_FIELD_LOG_UPDATE_DATE));
    entHistory.setLOG_APPLICATION(getString(FRM_FIELD_LOG_APPLICATION));
    entHistory.setLOG_DETAIL(getString(FRM_FIELD_LOG_DETAIL));
} catch (Exception e) {
System.out.println("Error on requestEntityObject : " + e.toString());
}
}

}
