package com.dimata.wpupload.entity.reklame;


import com.dimata.qdep.entity.Entity;
import java.util.Date;

public class NoDocPeringatan extends Entity {

    private long idPeringatan = 0;
    private long idNotif = 0;
    private int no = 0;
    private Date tanggal = null;

    public long getIdPeringatan() {
        return idPeringatan;
    }

    public void setIdPeringatan(long idPeringatan) {
        this.idPeringatan = idPeringatan;
    }

    public long getIdNotif() {
        return idNotif;
    }

    public void setIdNotif(long idNotif) {
        this.idNotif = idNotif;
    }

    public int getNo() {
        return no;
    }

    public void setNo(int no) {
        this.no = no;
    }

    public Date getTanggal() {
        return tanggal;
    }

    public void setTanggal(Date tanggal) {
        this.tanggal = tanggal;
    }

}
