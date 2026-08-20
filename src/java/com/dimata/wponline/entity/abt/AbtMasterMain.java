package com.dimata.wponline.entity.abt;

import com.dimata.qdep.entity.Entity;
import java.util.Date;

public class AbtMasterMain extends Entity {

    /**
     * @return the pARENT_ABT
     */
    public long getpARENT_ABT() {
        return pARENT_ABT;
    }

    /**
     * @param pARENT_ABT the pARENT_ABT to set
     */
    public void setpARENT_ABT(long pARENT_ABT) {
        this.pARENT_ABT = pARENT_ABT;
    }

private long aBT_ID = 0;
private long aBT_JANGKAUAN = 0;
private Date sTART_DATE = null;
private Date eND_DATE = null;
private int rANGE_START = 0;
private int rANGE_END = 0;
private long pARENT_ABT = 0;

public long getABT_ID(){
return aBT_ID;
}

public void setABT_ID(long aBT_ID){
this.aBT_ID = aBT_ID;
}

public long getABT_JANGKAUAN(){
return aBT_JANGKAUAN;
}

public void setABT_JANGKAUAN(long aBT_JANGKAUAN){
this.aBT_JANGKAUAN = aBT_JANGKAUAN;
}

public Date getSTART_DATE(){
return sTART_DATE;
}

public void setSTART_DATE(Date sTART_DATE){
this.sTART_DATE = sTART_DATE;
}

public Date getEND_DATE(){
return eND_DATE;
}

public void setEND_DATE(Date eND_DATE){
this.eND_DATE = eND_DATE;
}

public int getRANGE_START(){
return rANGE_START;
}

public void setRANGE_START(int rANGE_START){
this.rANGE_START = rANGE_START;
}

public int getRANGE_END(){
return rANGE_END;
}

public void setRANGE_END(int rANGE_END){
this.rANGE_END = rANGE_END;
}

}