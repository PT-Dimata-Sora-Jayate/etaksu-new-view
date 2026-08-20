package com.dimata.wpupload.entity.reklame;


import com.dimata.qdep.entity.Entity;

public class Reklamedenda extends Entity {

    /**
     * @return the besar_denda
     */
    public int getBesar_denda() {
        return besar_denda;
    }

    /**
     * @param besar_denda the besar_denda to set
     */
    public void setBesar_denda(int besar_denda) {
        this.besar_denda = besar_denda;
    }

    private long denda_id = 0;
    private long skpd_main_id = 0;
    private double jumlah_denda = 0;
    private long kode_skpd_denda = 0;
    private int besar_denda= 0;

    public long getDenda_id() {
        return denda_id;
    }

    public void setDenda_id(long denda_id) {
        this.denda_id = denda_id;
    }

    public long getSkpd_main_id() {
        return skpd_main_id;
    }

    public void setSkpd_main_id(long skpd_main_id) {
        this.skpd_main_id = skpd_main_id;
    }

    public double getJumlah_denda() {
        return jumlah_denda;
    }

    public void setJumlah_denda(double jumlah_denda) {
        this.jumlah_denda = jumlah_denda;
    }

    public long getKode_skpd() {
        return kode_skpd_denda;
    }

    public void setKode_skpd(long kode_skpd) {
        this.kode_skpd_denda = kode_skpd;
    }

}
