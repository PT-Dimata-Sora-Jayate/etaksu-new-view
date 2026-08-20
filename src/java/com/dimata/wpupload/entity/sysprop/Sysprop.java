package com.dimata.wpupload.entity.sysprop;
        
import com.dimata.qdep.entity.Entity;
import java.util.Date;

public class Sysprop extends Entity {

private long sYSPROP_ID = 0;
private String nAME = "";
private String vALUEPROP = "";
private String vALTYPE = "";
private String gROUPPROP = "";
private String dISTYPE = "";
private String nOTE = "";
private int pO_TYPE = 0;
private Date lAST_UPDATE = null;

public long getSYSPROP_ID(){
return sYSPROP_ID;
}

public void setSYSPROP_ID(long sYSPROP_ID){
this.sYSPROP_ID = sYSPROP_ID;
}

public String getNAME(){
return nAME;
}

public void setNAME(String nAME){
this.nAME = nAME;
}

public String getVALUEPROP(){
return vALUEPROP;
}

public void setVALUEPROP(String vALUEPROP){
this.vALUEPROP = vALUEPROP;
}

public String getVALTYPE(){
return vALTYPE;
}

public void setVALTYPE(String vALTYPE){
this.vALTYPE = vALTYPE;
}

public String getGROUPPROP(){
return gROUPPROP;
}

public void setGROUPPROP(String gROUPPROP){
this.gROUPPROP = gROUPPROP;
}

public String getDISTYPE(){
return dISTYPE;
}

public void setDISTYPE(String dISTYPE){
this.dISTYPE = dISTYPE;
}

public String getNOTE(){
return nOTE;
}

public void setNOTE(String nOTE){
this.nOTE = nOTE;
}

public int getPO_TYPE(){
return pO_TYPE;
}

public void setPO_TYPE(int pO_TYPE){
this.pO_TYPE = pO_TYPE;
}

public Date getLAST_UPDATE(){
return lAST_UPDATE;
}

public void setLAST_UPDATE(Date lAST_UPDATE){
this.lAST_UPDATE = lAST_UPDATE;
}

}