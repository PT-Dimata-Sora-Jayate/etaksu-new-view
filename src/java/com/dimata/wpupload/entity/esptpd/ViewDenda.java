

package com.dimata.wpupload.entity.esptpd;

import com.dimata.qdep.entity.Entity;

public class ViewDenda {

    /**
     * @return the kode_id
     */
    public long getKode_id() {
        return kode_id;
    }

    /**
     * @param kode_id the kode_id to set
     */
    public void setKode_id(long kode_id) {
        this.kode_id = kode_id;
    }
    private String npwpd = "";
    private int bulan = 0;
    private String tahun = "";
    private double tagihan_pajak = 0;
    private double tagihan_denda = 0;
    private double jumlah = 0;
    private long kode_id = 0;
    /**
     * @return the npwpd
     */
    public String getNpwpd() {
        return npwpd;
    }

    /**
     * @param npwpd the npwpd to set
     */
    public void setNpwpd(String npwpd) {
        this.npwpd = npwpd;
    }

    /**
     * @return the bulan
     */
    public int getBulan() {
        return bulan;
    }

    /**
     * @param bulan the bulan to set
     */
    public void setBulan(int bulan) {
        this.bulan = bulan;
    }

    /**
     * @return the tahun
     */
    public String getTahun() {
        return tahun;
    }

    /**
     * @param tahun the tahun to set
     */
    public void setTahun(String tahun) {
        this.tahun = tahun;
    }

    /**
     * @return the tagihan_pajak
     */
    public double getTagihan_pajak() {
        return tagihan_pajak;
    }

    /**
     * @param tagihan_pajak the tagihan_pajak to set
     */
    public void setTagihan_pajak(double tagihan_pajak) {
        this.tagihan_pajak = tagihan_pajak;
    }

    /**
     * @return the tagihan_denda
     */
    public double getTagihan_denda() {
        return tagihan_denda;
    }

    /**
     * @param tagihan_denda the tagihan_denda to set
     */
    public void setTagihan_denda(double tagihan_denda) {
        this.tagihan_denda = tagihan_denda;
    }

    /**
     * @return the jumlah
     */
    public double getJumlah() {
        return jumlah;
    }

    /**
     * @param jumlah the jumlah to set
     */
    public void setJumlah(double jumlah) {
        this.jumlah = jumlah;
    }


}
