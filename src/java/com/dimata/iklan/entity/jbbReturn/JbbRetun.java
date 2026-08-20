package com.dimata.iklan.entity.jbbReturn;

import com.dimata.qdep.entity.Entity;
import java.util.Date;


public class JbbRetun extends Entity {

    private long idJbbReturn = 0;
    private long idSkpd = 0;
    private long idSkpdTurun = 0;
    private Date tglTarik = null;
    private double jmlhTarik = 0;

    public long getIdJbbReturn() {
        return idJbbReturn;
    }

    public void setIdJbbReturn(long idJbbReturn) {
        this.idJbbReturn = idJbbReturn;
    }

    public long getIdSkpd() {
        return idSkpd;
    }

    public void setIdSkpd(long idSkpd) {
        this.idSkpd = idSkpd;
    }

    public long getIdSkpdTurun() {
        return idSkpdTurun;
    }

    public void setIdSkpdTurun(long idSkpdTurun) {
        this.idSkpdTurun = idSkpdTurun;
    }

    public Date getTglTarik() {
        return tglTarik;
    }

    public void setTglTarik(Date tglTarik) {
        this.tglTarik = tglTarik;
    }

    public double getJmlhTarik() {
        return jmlhTarik;
    }

    public void setJmlhTarik(double jmlhTarik) {
        this.jmlhTarik = jmlhTarik;
    }

}
