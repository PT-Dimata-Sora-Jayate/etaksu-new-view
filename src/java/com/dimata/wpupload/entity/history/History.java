package com.dimata.wpupload.entity.history;
import com.dimata.qdep.entity.Entity;
import java.util.Date;

public class History extends Entity {

private long lOG_ID = 0;
private long lOG_DOCUMENT_ID = 0;
private long lOG_USER_ID = 0;
private String lOG_LOGIN_NAME = "";
private String lOG_DOCUMENT_NUMBER = "";
private String lOG_DOCUMENT_TYPE = "";
private String lOG_USER_ACTION = "";
private String lOG_OPEN_URL = "";
private Date lOG_UPDATE_DATE = null;
private String lOG_APPLICATION = "";
private String lOG_DETAIL = "";

public long getLOG_ID(){
return lOG_ID;
}

public void setLOG_ID(long lOG_ID){
this.lOG_ID = lOG_ID;
}

public long getLOG_DOCUMENT_ID(){
return lOG_DOCUMENT_ID;
}

public void setLOG_DOCUMENT_ID(long lOG_DOCUMENT_ID){
this.lOG_DOCUMENT_ID = lOG_DOCUMENT_ID;
}

public long getLOG_USER_ID(){
return lOG_USER_ID;
}

public void setLOG_USER_ID(long lOG_USER_ID){
this.lOG_USER_ID = lOG_USER_ID;
}

public String getLOG_LOGIN_NAME(){
return lOG_LOGIN_NAME;
}

public void setLOG_LOGIN_NAME(String lOG_LOGIN_NAME){
this.lOG_LOGIN_NAME = lOG_LOGIN_NAME;
}

public String getLOG_DOCUMENT_NUMBER(){
return lOG_DOCUMENT_NUMBER;
}

public void setLOG_DOCUMENT_NUMBER(String lOG_DOCUMENT_NUMBER){
this.lOG_DOCUMENT_NUMBER = lOG_DOCUMENT_NUMBER;
}

public String getLOG_DOCUMENT_TYPE(){
return lOG_DOCUMENT_TYPE;
}

public void setLOG_DOCUMENT_TYPE(String lOG_DOCUMENT_TYPE){
this.lOG_DOCUMENT_TYPE = lOG_DOCUMENT_TYPE;
}

public String getLOG_USER_ACTION(){
return lOG_USER_ACTION;
}

public void setLOG_USER_ACTION(String lOG_USER_ACTION){
this.lOG_USER_ACTION = lOG_USER_ACTION;
}

public String getLOG_OPEN_URL(){
return lOG_OPEN_URL;
}

public void setLOG_OPEN_URL(String lOG_OPEN_URL){
this.lOG_OPEN_URL = lOG_OPEN_URL;
}

public Date getLOG_UPDATE_DATE(){
return lOG_UPDATE_DATE;
}

public void setLOG_UPDATE_DATE(Date lOG_UPDATE_DATE){
this.lOG_UPDATE_DATE = lOG_UPDATE_DATE;
}

public String getLOG_APPLICATION(){
return lOG_APPLICATION;
}

public void setLOG_APPLICATION(String lOG_APPLICATION){
this.lOG_APPLICATION = lOG_APPLICATION;
}

public String getLOG_DETAIL(){
return lOG_DETAIL;
}

public void setLOG_DETAIL(String lOG_DETAIL){
this.lOG_DETAIL = lOG_DETAIL;
}

}