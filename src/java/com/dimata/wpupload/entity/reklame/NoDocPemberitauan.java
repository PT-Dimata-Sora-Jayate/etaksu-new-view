package com.dimata.wpupload.entity.reklame;


import com.dimata.qdep.entity.Entity;
import java.util.Date;

public class NoDocPemberitauan extends Entity {

    /**
     * @return the notif
     */
    public int getNotif() {
        return notif;
    }

    /**
     * @param notif the notif to set
     */
    public void setNotif(int notif) {
        this.notif = notif;
    }

    private long idNotif = 0;
    private long idSkpdMain = 0;
    private int no = 0;
    private Date tanggal = null;
    private int notif = 0;

    public long getIdNotif() {
        return idNotif;
    }

    public void setIdNotif(long idNotif) {
        this.idNotif = idNotif;
    }

    public long getIdSkpdMain() {
        return idSkpdMain;
    }

    public void setIdSkpdMain(long idSkpdMain) {
        this.idSkpdMain = idSkpdMain;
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
