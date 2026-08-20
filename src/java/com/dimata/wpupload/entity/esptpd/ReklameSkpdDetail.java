package com.dimata.wpupload.entity.esptpd;


import com.dimata.qdep.entity.Entity;
import java.util.Date;

public class ReklameSkpdDetail extends Entity {

    /**
     * @return the lokasiPemasangan
     */
    public String getLokasiPemasangan() {
        return lokasiPemasangan;
    }

    /**
     * @param lokasiPemasangan the lokasiPemasangan to set
     */
    public void setLokasiPemasangan(String lokasiPemasangan) {
        this.lokasiPemasangan = lokasiPemasangan;
    }

    /**
     * @return the idKec
     */
    public long getIdKec() {
        return idKec;
    }

    /**
     * @param idKec the idKec to set
     */
    public void setIdKec(long idKec) {
        this.idKec = idKec;
    }

    /**
     * @return the idKel
     */
    public long getIdKel() {
        return idKel;
    }

    /**
     * @param idKel the idKel to set
     */
    public void setIdKel(long idKel) {
        this.idKel = idKel;
    }

    private long skpd_detail_id = 0;
    private long skpd_main_id = 0;
    private long rek_jenis_id = 0;
    private double panjang = 0;
    private double lebar = 0;
    private int sisi = 0;
    private int jumlah = 0;
    private double tarif = 0;
    private double nilai_pajak = 0;
    private double total = 0;
    private Date reg_date = null;
    private Date edit_date = null;
    
    private String lokasiPemasangan = "";
    private long idKec = 0;
    private long idKel = 0;

    public long getSkpd_detail_id() {
        return skpd_detail_id;
    }

    public void setSkpd_detail_id(long skpd_detail_id) {
        this.skpd_detail_id = skpd_detail_id;
    }

    public long getSkpd_main_id() {
        return skpd_main_id;
    }

    public void setSkpd_main_id(long skpd_main_id) {
        this.skpd_main_id = skpd_main_id;
    }

    public long getRek_jenis_id() {
        return rek_jenis_id;
    }

    public void setRek_jenis_id(long rek_jenis_id) {
        this.rek_jenis_id = rek_jenis_id;
    }

    public double getPanjang() {
        return panjang;
    }

    public void setPanjang(double panjang) {
        this.panjang = panjang;
    }

    public double getLebar() {
        return lebar;
    }

    public void setLebar(double lebar) {
        this.lebar = lebar;
    }

    public int getSisi() {
        return sisi;
    }

    public void setSisi(int sisi) {
        this.sisi = sisi;
    }

    public int getJumlah() {
        return jumlah;
    }

    public void setJumlah(int jumlah) {
        this.jumlah = jumlah;
    }

    public double getTarif() {
        return tarif;
    }

    public void setTarif(double tarif) {
        this.tarif = tarif;
    }

    public double getNilai_pajak() {
        return nilai_pajak;
    }

    public void setNilai_pajak(double nilai_pajak) {
        this.nilai_pajak = nilai_pajak;
    }

    public double getTotal() {
        return total;
    }

    public void setTotal(double total) {
        this.total = total;
    }

    public Date getReg_date() {
        return reg_date;
    }

    public void setReg_date(Date reg_date) {
        this.reg_date = reg_date;
    }

    public Date getEdit_date() {
        return edit_date;
    }

    public void setEdit_date(Date edit_date) {
        this.edit_date = edit_date;
    }

}
