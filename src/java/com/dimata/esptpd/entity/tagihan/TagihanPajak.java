package com.dimata.esptpd.entity.tagihan;


import com.dimata.qdep.entity.Entity;
import java.util.Date;

/**
 *
 * @author Asus
 */
public class TagihanPajak extends Entity {

    private int no = 0;
    private String kode_id_esptpd = "";
    private String kode_id = "";
    private String npwpd = "";
    private String nama = "";
    private String jenis_usaha = "";
    private String alamat = "";
    private String bulan = "";
    private String tahun = "";
    private Date jatuh_tempo = null;
    private double tagihan_pajak = 0;
    private double tagihan_admin = 0;
    private double tagihan_denda = 0;
    private double jumlah = 0;
    private Date waktu = null;
    private int status = 0;

    public int getNo() {
        return no;
    }

    public void setNo(int no) {
        this.no = no;
    }

    public String getKode_id_esptpd() {
        return kode_id_esptpd;
    }

    public void setKode_id_esptpd(String kode_id_esptpd) {
        this.kode_id_esptpd = kode_id_esptpd;
    }

    public String getKode_id() {
        return kode_id;
    }

    public void setKode_id(String kode_id) {
        this.kode_id = kode_id;
    }

    public String getNpwpd() {
        return npwpd;
    }

    public void setNpwpd(String npwpd) {
        this.npwpd = npwpd;
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public String getJenis_usaha() {
        return jenis_usaha;
    }

    public void setJenis_usaha(String jenis_usaha) {
        this.jenis_usaha = jenis_usaha;
    }

    public String getAlamat() {
        return alamat;
    }

    public void setAlamat(String alamat) {
        this.alamat = alamat;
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

    public Date getJatuh_tempo() {
        return jatuh_tempo;
    }

    public void setJatuh_tempo(Date jatuh_tempo) {
        this.jatuh_tempo = jatuh_tempo;
    }

    public double getTagihan_pajak() {
        return tagihan_pajak;
    }

    public void setTagihan_pajak(double tagihan_pajak) {
        this.tagihan_pajak = tagihan_pajak;
    }

    public double getTagihan_admin() {
        return tagihan_admin;
    }

    public void setTagihan_admin(double tagihan_admin) {
        this.tagihan_admin = tagihan_admin;
    }

    public double getTagihan_denda() {
        return tagihan_denda;
    }

    public void setTagihan_denda(double tagihan_denda) {
        this.tagihan_denda = tagihan_denda;
    }

    public double getJumlah() {
        return jumlah;
    }

    public void setJumlah(double jumlah) {
        this.jumlah = jumlah;
    }

    public Date getWaktu() {
        return waktu;
    }

    public void setWaktu(Date waktu) {
        this.waktu = waktu;
    }

    public int getStatus() {
        return status;
    }

    public void setStatus(int status) {
        this.status = status;
    }

}
