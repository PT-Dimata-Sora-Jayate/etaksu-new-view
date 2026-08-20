package com.dimata.wpupload.entity.esptpd;


import com.dimata.qdep.entity.Entity;
import java.util.Date;

public class ReklameSkpdMain extends Entity {

    /**
     * @return the alamatPemohon
     */
    public String getAlamatPemohon() {
        return alamatPemohon;
    }

    /**
     * @param alamatPemohon the alamatPemohon to set
     */
    public void setAlamatPemohon(String alamatPemohon) {
        this.alamatPemohon = alamatPemohon;
    }

    /**
     * @return the namaPemohon
     */
    public String getNamaPemohon() {
        return namaPemohon;
    }

    /**
     * @param namaPemohon the namaPemohon to set
     */
    public void setNamaPemohon(String namaPemohon) {
        this.namaPemohon = namaPemohon;
    }

    /**
     * @return the id_skpd_parent
     */
    public long getId_skpd_parent() {
        return id_skpd_parent;
    }

    /**
     * @param id_skpd_parent the id_skpd_parent to set
     */
    public void setId_skpd_parent(long id_skpd_parent) {
        this.id_skpd_parent = id_skpd_parent;
    }

    /**
     * @return the id_kategori
     */
    public long getId_kategori() {
        return id_kategori;
    }

    /**
     * @param id_kategori the id_kategori to set
     */
    public void setId_kategori(long id_kategori) {
        this.id_kategori = id_kategori;
    }

    /**
     * @return the tgl_pasang_rek
     */
    public Date getTgl_pasang_rek() {
        return tgl_pasang_rek;
    }

    /**
     * @param tgl_pasang_rek the tgl_pasang_rek to set
     */
    public void setTgl_pasang_rek(Date tgl_pasang_rek) {
        this.tgl_pasang_rek = tgl_pasang_rek;
    }

    /**
     * @return the kel_id
     */
    public long getKel_id() {
        return kel_id;
    }

    /**
     * @param kel_id the kel_id to set
     */
    public void setKel_id(long kel_id) {
        this.kel_id = kel_id;
    }

    /**
     * @return the nomer_register
     */
    public long getNomer_register() {
        return nomer_register;
    }

    /**
     * @param nomer_register the nomer_register to set
     */
    public void setNomer_register(long nomer_register) {
        this.nomer_register = nomer_register;
    }

    /**
     * @return the skpdkb_kd_parent
     */
    public long getSkpdkb_kd_parent() {
        return skpdkb_kd_parent;
    }

    /**
     * @param skpdkb_kd_parent the skpdkb_kd_parent to set
     */
    public void setSkpdkb_kd_parent(long skpdkb_kd_parent) {
        this.skpdkb_kd_parent = skpdkb_kd_parent;
    }

    /**
     * @return the status
     */
    public long getStatus() {
        return status;
    }

    /**
     * @param status the status to set
     */
    public void setStatus(long status) {
        this.status = status;
    }

    /**
     * @return the nomer_pajak
     */
    public long getNomer_pajak() {
        return nomer_pajak;
    }

    /**
     * @param nomer_pajak the nomer_pajak to set
     */
    public void setNomer_pajak(long nomer_pajak) {
        this.nomer_pajak = nomer_pajak;
    }

    /**
     * @return the nilai_strategis
     */
    public int getNilai_strategis() {
        return nilai_strategis;
    }

    /**
     * @param nilai_strategis the nilai_strategis to set
     */
    public void setNilai_strategis(int nilai_strategis) {
        this.nilai_strategis = nilai_strategis;
    }

    private long skpd_main_id = 0;
    private long kode_skpd = 0;
    private long nomer_pajak = 0;// add 2017132
    private long badan_id = 0;
    private int jenis_permohonan = 0;
    private int durasi = 0;
    private long rek_periode_id = 0;
    private Date tanggal_mulai_ijin = null;
    private Date tanggal_selesai_ijin = null;
    private String reklame_isi = "";
    private long kec_id = 0;
    private String lokasi = "";
    private int kelas_jalan = 0;
    private double jumlah = 0;
    private Date reg_date = null;
    private Date edit_date = null;
    private int nilai_strategis = 0;
    private long status = 0;
    private long skpdkb_kd_parent = 0;
    private long nomer_register = 0;
    private long kel_id = 0;
    private Date tgl_pasang_rek = null;
    private long id_kategori = 0;
    private long id_skpd_parent = 0;
    private String namaPemohon = "";
    private String alamatPemohon = "";

    public long getSkpd_main_id() {
        return skpd_main_id;
    }

    public void setSkpd_main_id(long skpd_main_id) {
        this.skpd_main_id = skpd_main_id;
    }

    public long getKode_skpd() {
        return kode_skpd;
    }

    public void setKode_skpd(long kode_skpd) {
        this.kode_skpd = kode_skpd;
    }

    public long getBadan_id() {
        return badan_id;
    }

    public void setBadan_id(long badan_id) {
        this.badan_id = badan_id;
    }

    public int getJenis_permohonan() {
        return jenis_permohonan;
    }

    public void setJenis_permohonan(int jenis_permohonan) {
        this.jenis_permohonan = jenis_permohonan;
    }

    public int getDurasi() {
        return durasi;
    }

    public void setDurasi(int durasi) {
        this.durasi = durasi;
    }

    public long getRek_periode_id() {
        return rek_periode_id;
    }

    public void setRek_periode_id(long rek_periode_id) {
        this.rek_periode_id = rek_periode_id;
    }

    public Date getTanggal_mulai_ijin() {
        return tanggal_mulai_ijin;
    }

    public void setTanggal_mulai_ijin(Date tanggal_mulai_ijin) {
        this.tanggal_mulai_ijin = tanggal_mulai_ijin;
    }

    public Date getTanggal_selesai_ijin() {
        return tanggal_selesai_ijin;
    }

    public void setTanggal_selesai_ijin(Date tanggal_selesai_ijin) {
        this.tanggal_selesai_ijin = tanggal_selesai_ijin;
    }

    public String getReklame_isi() {
        return reklame_isi;
    }

    public void setReklame_isi(String reklame_isi) {
        this.reklame_isi = reklame_isi;
    }

    public long getKec_id() {
        return kec_id;
    }

    public void setKec_id(long kec_id) {
        this.kec_id = kec_id;
    }

    public String getLokasi() {
        return lokasi;
    }

    public void setLokasi(String lokasi) {
        this.lokasi = lokasi;
    }

    public int getKelas_jalan() {
        return kelas_jalan;
    }

    public void setKelas_jalan(int kelas_jalan) {
        this.kelas_jalan = kelas_jalan;
    }

    public double getJumlah() {
        return jumlah;
    }

    public void setJumlah(double jumlah) {
        this.jumlah = jumlah;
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
