package com.dimata.eSptpd.entity.pendaftaran;


import com.dimata.qdep.entity.Entity;
import java.util.Date;

public class Pendaftaran extends Entity {

    private long nomor = 0;
    private String npwpd = "";
    private String nama_usaha = "";
    private String merek_usaha = "";
    private String kd_kab_usaha = "";
    private String kd_kec_usaha = "";
    private String kd_kel_usaha = "";
    private String kd_br_usaha = "";
    private String alamat_usaha = "";
    private String tlp_usaha = "";
    private String kode_pos_usaha = "";
    private String bidang_usaha = "";
    private String nama_pemilik = "";
    private String jabatan = "";
    private String alamat = "";
    private String tlp_pemilik = "";
    private Date tmt = null;
    private Date tgl_daftar = null;
    private int jml_kamar = 0;
    private int hrg_kamar = 0;
    private int jml_meja = 0;
    private int jml_kursi = 0;
    private double harga_porsi = 0;
    private double rata2_sewa = 0;
    private double penjualan = 0;
    private String status = "";
    private Date tgl = null;
    private String password = "";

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

    public String getNama_usaha() {
        return nama_usaha;
    }

    public void setNama_usaha(String nama_usaha) {
        this.nama_usaha = nama_usaha;
    }

    public String getMerek_usaha() {
        return merek_usaha;
    }

    public void setMerek_usaha(String merek_usaha) {
        this.merek_usaha = merek_usaha;
    }

    public String getKd_kab_usaha() {
        return kd_kab_usaha;
    }

    public void setKd_kab_usaha(String kd_kab_usaha) {
        this.kd_kab_usaha = kd_kab_usaha;
    }

    public String getKd_kec_usaha() {
        return kd_kec_usaha;
    }

    public void setKd_kec_usaha(String kd_kec_usaha) {
        this.kd_kec_usaha = kd_kec_usaha;
    }

    public String getKd_kel_usaha() {
        return kd_kel_usaha;
    }

    public void setKd_kel_usaha(String kd_kel_usaha) {
        this.kd_kel_usaha = kd_kel_usaha;
    }

    public String getKd_br_usaha() {
        return kd_br_usaha;
    }

    public void setKd_br_usaha(String kd_br_usaha) {
        this.kd_br_usaha = kd_br_usaha;
    }

    public String getAlamat_usaha() {
        return alamat_usaha;
    }

    public void setAlamat_usaha(String alamat_usaha) {
        this.alamat_usaha = alamat_usaha;
    }

    public String getTlp_usaha() {
        return tlp_usaha;
    }

    public void setTlp_usaha(String tlp_usaha) {
        this.tlp_usaha = tlp_usaha;
    }

    public String getKode_pos_usaha() {
        return kode_pos_usaha;
    }

    public void setKode_pos_usaha(String kode_pos_usaha) {
        this.kode_pos_usaha = kode_pos_usaha;
    }

    public String getBidang_usaha() {
        return bidang_usaha;
    }

    public void setBidang_usaha(String bidang_usaha) {
        this.bidang_usaha = bidang_usaha;
    }

    public String getNama_pemilik() {
        return nama_pemilik;
    }

    public void setNama_pemilik(String nama_pemilik) {
        this.nama_pemilik = nama_pemilik;
    }

    public String getJabatan() {
        return jabatan;
    }

    public void setJabatan(String jabatan) {
        this.jabatan = jabatan;
    }

    public String getAlamat() {
        return alamat;
    }

    public void setAlamat(String alamat) {
        this.alamat = alamat;
    }

    public String getTlp_pemilik() {
        return tlp_pemilik;
    }

    public void setTlp_pemilik(String tlp_pemilik) {
        this.tlp_pemilik = tlp_pemilik;
    }

    public Date getTmt() {
        return tmt;
    }

    public void setTmt(Date tmt) {
        this.tmt = tmt;
    }

    public Date getTgl_daftar() {
        return tgl_daftar;
    }

    public void setTgl_daftar(Date tgl_daftar) {
        this.tgl_daftar = tgl_daftar;
    }

    public int getJml_kamar() {
        return jml_kamar;
    }

    public void setJml_kamar(int jml_kamar) {
        this.jml_kamar = jml_kamar;
    }

    public int getHrg_kamar() {
        return hrg_kamar;
    }

    public void setHrg_kamar(int hrg_kamar) {
        this.hrg_kamar = hrg_kamar;
    }

    public int getJml_meja() {
        return jml_meja;
    }

    public void setJml_meja(int jml_meja) {
        this.jml_meja = jml_meja;
    }

    public int getJml_kursi() {
        return jml_kursi;
    }

    public void setJml_kursi(int jml_kursi) {
        this.jml_kursi = jml_kursi;
    }

    public double getHarga_porsi() {
        return harga_porsi;
    }

    public void setHarga_porsi(double harga_porsi) {
        this.harga_porsi = harga_porsi;
    }

    public double getRata2_sewa() {
        return rata2_sewa;
    }

    public void setRata2_sewa(double rata2_sewa) {
        this.rata2_sewa = rata2_sewa;
    }

    public double getPenjualan() {
        return penjualan;
    }

    public void setPenjualan(double penjualan) {
        this.penjualan = penjualan;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Date getTgl() {
        return tgl;
    }

    public void setTgl(Date tgl) {
        this.tgl = tgl;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

}
