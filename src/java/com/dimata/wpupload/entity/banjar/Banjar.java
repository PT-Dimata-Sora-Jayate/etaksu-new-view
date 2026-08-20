package com.dimata.wpupload.entity.banjar;


import com.dimata.qdep.entity.Entity;

public class Banjar extends Entity {

    private long id_banjar = 0;
    private String kd_kec = "";
    private String kd_kel = "";
    private String kd_br = "";
    private String nama_banjar = "";

    public long getId_banjar() {
        return id_banjar;
    }

    public void setId_banjar(long id_banjar) {
        this.id_banjar = id_banjar;
    }

    public String getKd_kec() {
        return kd_kec;
    }

    public void setKd_kec(String kd_kec) {
        this.kd_kec = kd_kec;
    }

    public String getKd_kel() {
        return kd_kel;
    }

    public void setKd_kel(String kd_kel) {
        this.kd_kel = kd_kel;
    }

    public String getKd_br() {
        return kd_br;
    }

    public void setKd_br(String kd_br) {
        this.kd_br = kd_br;
    }

    public String getNama_banjar() {
        return nama_banjar;
    }

    public void setNama_banjar(String nama_banjar) {
        this.nama_banjar = nama_banjar;
    }

}
