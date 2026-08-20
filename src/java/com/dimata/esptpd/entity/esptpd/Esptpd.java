package com.dimata.esptpd.entity.esptpd;


import com.dimata.qdep.entity.Entity;
import java.util.Date;

public class Esptpd extends Entity {

    private long nomor = 0;
    private String npwpd = "";
    private String bulan = "";
    private String tahun = "";
    private String nokohir = "";
    private String kdkohir = "";
    private double kamar = 0;
    private double makmin = 0;
    private double tel = 0;
    private double loundry = 0;
    private double hiburan = 0;
    private double lain = 0;
    private double service = 0;
    private double dpp = 0;
    private double pajak = 0;
    private double total = 0;
    private Date jatuh_tempo = null;
    private Date tgl_kirim = null;
    private Date tgl_terima = null;

    public long getNomor() {
        return nomor;
    }

    public void setNomor(long nomor) {
        this.nomor = nomor;
    }

    public String getNpwpd() {
        return npwpd;
    }

    public void setNpwpd(String npwpd) {
        this.npwpd = npwpd;
    }

    public String getBulan() {
        return bulan;
    }

    public void setBulan(String bulan) {
        this.bulan = bulan;
    }

    public String getTahun() {
        return tahun;
    }

    public void setTahun(String tahun) {
        this.tahun = tahun;
    }

    public String getNokohir() {
        return nokohir;
    }

    public void setNokohir(String nokohir) {
        this.nokohir = nokohir;
    }

    public String getKdkohir() {
        return kdkohir;
    }

    public void setKdkohir(String kdkohir) {
        this.kdkohir = kdkohir;
    }

    public double getKamar() {
        return kamar;
    }

    public void setKamar(double kamar) {
        this.kamar = kamar;
    }

    public double getMakmin() {
        return makmin;
    }

    public void setMakmin(double makmin) {
        this.makmin = makmin;
    }

    public double getTel() {
        return tel;
    }

    public void setTel(double tel) {
        this.tel = tel;
    }

    public double getLoundry() {
        return loundry;
    }

    public void setLoundry(double loundry) {
        this.loundry = loundry;
    }

    public double getHiburan() {
        return hiburan;
    }

    public void setHiburan(double hiburan) {
        this.hiburan = hiburan;
    }

    public double getLain() {
        return lain;
    }

    public void setLain(double lain) {
        this.lain = lain;
    }

    public double getService() {
        return service;
    }

    public void setService(double service) {
        this.service = service;
    }

    public double getDpp() {
        return dpp;
    }

    public void setDpp(double dpp) {
        this.dpp = dpp;
    }

    public double getPajak() {
        return pajak;
    }

    public void setPajak(double pajak) {
        this.pajak = pajak;
    }

    public double getTotal() {
        return total;
    }

    public void setTotal(double total) {
        this.total = total;
    }

    public Date getJatuh_tempo() {
        return jatuh_tempo;
    }

    public void setJatuh_tempo(Date jatuh_tempo) {
        this.jatuh_tempo = jatuh_tempo;
    }

    public Date getTgl_kirim() {
        return tgl_kirim;
    }

    public void setTgl_kirim(Date tgl_kirim) {
        this.tgl_kirim = tgl_kirim;
    }

    public Date getTgl_terima() {
        return tgl_terima;
    }

    public void setTgl_terima(Date tgl_terima) {
        this.tgl_terima = tgl_terima;
    }

}
