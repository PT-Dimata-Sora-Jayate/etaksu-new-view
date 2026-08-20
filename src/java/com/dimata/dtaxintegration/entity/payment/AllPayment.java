/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.dimata.dtaxintegration.entity.payment;

/**
 *
 * @author dimata005
 */
import com.dimata.qdep.entity.Entity;
import java.util.Date;

public class AllPayment extends Entity{

    /**
     * @return the kd_cab
     */
    public String getKd_cab() {
        return kd_cab;
    }

    /**
     * @param kd_cab the kd_cab to set
     */
    public void setKd_cab(String kd_cab) {
        this.kd_cab = kd_cab;
    }

    /**
     * @return the kd_user
     */
    public String getKd_user() {
        return kd_user;
    }

    /**
     * @param kd_user the kd_user to set
     */
    public void setKd_user(String kd_user) {
        this.kd_user = kd_user;
    }

    /**
     * @return the waktu
     */
    public String getWaktu() {
        return waktu;
    }

    /**
     * @param waktu the waktu to set
     */
    public void setWaktu(String waktu) {
        this.waktu = waktu;
    }

    /**
     * @return the tanggal_awal
     */
    public String getTanggal_awal() {
        return tanggal_awal;
    }

    /**
     * @param tanggal_awal the tanggal_awal to set
     */
    public void setTanggal_awal(String tanggal_awal) {
        this.tanggal_awal = tanggal_awal;
    }

    /**
     * @return the sts_bayar
     */
    public String getSts_bayar() {
        return sts_bayar;
    }

    /**
     * @param sts_bayar the sts_bayar to set
     */
    public void setSts_bayar(String sts_bayar) {
        this.sts_bayar = sts_bayar;
    }

    /**
     * @return the val_entri_1_tagihan_lain
     */
    public long getVal_entri_1_tagihan_lain() {
        return val_entri_1_tagihan_lain;
    }

    /**
     * @param val_entri_1_tagihan_lain the val_entri_1_tagihan_lain to set
     */
    public void setVal_entri_1_tagihan_lain(long val_entri_1_tagihan_lain) {
        this.val_entri_1_tagihan_lain = val_entri_1_tagihan_lain;
    }

    /**
     * @return the tanggal_jatuh_tempo
     */
    public Date getTanggal_jatuh_tempo() {
        return tanggal_jatuh_tempo;
    }

    /**
     * @param tanggal_jatuh_tempo the tanggal_jatuh_tempo to set
     */
    public void setTanggal_jatuh_tempo(Date tanggal_jatuh_tempo) {
        this.tanggal_jatuh_tempo = tanggal_jatuh_tempo;
    }

    /**
     * @return the jenis_usaha
     */
    public String getJenis_usaha() {
        return jenis_usaha;
    }

    /**
     * @param jenis_usaha the jenis_usaha to set
     */
    public void setJenis_usaha(String jenis_usaha) {
        this.jenis_usaha = jenis_usaha;
    }

    /**
     * @return the tagihan_lain
     */
    public double getTagihan_lain() {
        return tagihan_lain;
    }

    /**
     * @param tagihan_lain the tagihan_lain to set
     */
    public void setTagihan_lain(double tagihan_lain) {
        this.tagihan_lain = tagihan_lain;
    }

    /**
     * @return the keterangan
     */
    public String getKeterangan() {
        return keterangan;
    }

    /**
     * @param keterangan the keterangan to set
     */
    public void setKeterangan(String keterangan) {
        this.keterangan = keterangan;
    }

    /**
     * @return the no_id
     */
    public long getNo_id() {
        return no_id;
    }

    /**
     * @param no_id the no_id to set
     */
    public void setNo_id(long no_id) {
        this.no_id = no_id;
    }

    /**
     * @return the isntansi
     */
    public String getIsntansi() {
        return isntansi;
    }

    /**
     * @param isntansi the isntansi to set
     */
    public void setIsntansi(String isntansi) {
        this.isntansi = isntansi;
    }

    private String noSspd = "";
    private String npwpd = "";
    private String masaPajak = "";
    private String tahunPajak = "";
    private double jumlahBayar = 0;
    private String nama = "";
    private double biayaAdministrasi = 0;
    private Date tanggal = new Date();
    private Date tanggal_jatuh_tempo = new Date();
    private String idPayment = "";
    private String status = "";
    private double pokok=0;
    private double denda=0;
    private double tagihan_lain=0;
    private Date tglRekam= new Date();
    private String idRekam="";
    private String idKey="";
    private String alamat="";
    private String isntansi="";
    private long no_id=0;
    private String keterangan="";
    private String jenis_usaha="";
    private long val_entri_1_tagihan_lain=0;
    private String sts_bayar="";
    private String kd_cab="";
    private String kd_user="";
    private String waktu="";
    private String tanggal_awal="";
    
    public String getNoSspd() {
        return noSspd;
    }

    public void setNoSspd(String noSspd) {
        this.noSspd = noSspd;
    }



    public String getMasaPajak() {
        return masaPajak;
    }

    public void setMasaPajak(String masaPajak) {
        this.masaPajak = masaPajak;
    }

    public String getTahunPajak() {
        return tahunPajak;
    }

    public void setTahunPajak(String tahunPajak) {
        this.tahunPajak = tahunPajak;
    }

    public double getJumlahBayar() {
        return jumlahBayar;
    }

    public void setJumlahBayar(double jumlahBayar) {
        this.jumlahBayar = jumlahBayar;
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public double getBiayaAdministrasi() {
        return biayaAdministrasi;
    }

    public void setBiayaAdministrasi(double biayaAdministrasi) {
        this.biayaAdministrasi = biayaAdministrasi;
    }

    public Date getTanggal() {
        return tanggal;
    }

    public void setTanggal(Date tanggal) {
        this.tanggal = tanggal;
    }

    public String getIdPayment() {
        return idPayment;
    }

    public void setIdPayment(String idPayment) {
        this.idPayment = idPayment;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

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
     * @return the pokok
     */
    public double getPokok() {
        return pokok;
    }

    /**
     * @param pokok the pokok to set
     */
    public void setPokok(double pokok) {
        this.pokok = pokok;
    }

    /**
     * @return the denda
     */
    public double getDenda() {
        return denda;
    }

    /**
     * @param denda the denda to set
     */
    public void setDenda(double denda) {
        this.denda = denda;
    }

    /**
     * @return the tglRekam
     */
    public Date getTglRekam() {
        return tglRekam;
    }

    /**
     * @param tglRekam the tglRekam to set
     */
    public void setTglRekam(Date tglRekam) {
        this.tglRekam = tglRekam;
    }

    /**
     * @return the idRekam
     */
    public String getIdRekam() {
        return idRekam;
    }

    /**
     * @param idRekam the idRekam to set
     */
    public void setIdRekam(String idRekam) {
        this.idRekam = idRekam;
    }

    /**
     * @return the idKey
     */
    public String getIdKey() {
        return idKey;
    }

    /**
     * @param idKey the idKey to set
     */
    public void setIdKey(String idKey) {
        this.idKey = idKey;
    }

    /**
     * @return the alamat
     */
    public String getAlamat() {
        return alamat;
    }

    /**
     * @param alamat the alamat to set
     */
    public void setAlamat(String alamat) {
        this.alamat = alamat;
    }

}