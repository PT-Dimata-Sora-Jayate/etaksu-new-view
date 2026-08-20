

package com.dimata.wpupload.entity.esptpd;

import com.dimata.qdep.entity.Entity;

public class ViewAllSimpatda {

    /**
     * @return the service
     */
    public double getService() {
        return service;
    }

    /**
     * @param service the service to set
     */
    public void setService(double service) {
        this.service = service;
    }

    /**
     * @return the jumlahbayar
     */
    public double getJumlahbayar() {
        return jumlahbayar;
    }

    /**
     * @param jumlahbayar the jumlahbayar to set
     */
    public void setJumlahbayar(double jumlahbayar) {
        this.jumlahbayar = jumlahbayar;
    }

    /**
     * @return the kodeId
     */
    public String getKodeId() {
        return kodeId;
    }

    /**
     * @param kodeId the kodeId to set
     */
    public void setKodeId(String kodeId) {
        this.kodeId = kodeId;
    }

    /**
     * @return the statusLapor
     */
    public int getStatusLapor() {
        return statusLapor;
    }

    /**
     * @param statusLapor the statusLapor to set
     */
    public void setStatusLapor(int statusLapor) {
        this.statusLapor = statusLapor;
    }

    /**
     * @return the statusDoc
     */
    public int getStatusDoc() {
        return statusDoc;
    }

    /**
     * @param statusDoc the statusDoc to set
     */
    public void setStatusDoc(int statusDoc) {
        this.statusDoc = statusDoc;
    }
   private String id="";
   private String npwpd="";
   private String masaPajak ="";
   private String tahunPajak ="";
   private String nama ="";
   private String alamat="";
   private double pokok =0;
   private double denda =0;
   private double jumlah =0;
   private String instansi ="";
   private String idKey="";
   private int statusLapor=0;
   private int statusDoc=0;
   private String kodeId="";
   private double jumlahbayar =0;
   private double service =0;

   
    public String getId() {
        return id;
    }

    
    public void setId(String id) {
        this.id = id;
    }

   
    public String getNpwpd() {
        return npwpd;
    }

    public void setNpwpd(String npwpd) {
        this.npwpd = npwpd;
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

   
    public String getNama() {
        return nama;
    }

   
    public void setNama(String nama) {
        this.nama = nama;
    }

  
    public String getAlamat() {
        return alamat;
    }

   
    public void setAlamat(String alamat) {
        this.alamat = alamat;
    }

  
    public double getPokok() {
        return pokok;
    }

   
    public void setPokok(double pokok) {
        this.pokok = pokok;
    }

    public double getDenda() {
        return denda;
    }

   
    public void setDenda(double denda) {
        this.denda = denda;
    }

    public double getJumlah() {
        return jumlah;
    }

  
    public void setJumlah(double jumlah) {
        this.jumlah = jumlah;
    }

   
    public String getInstansi() {
        return instansi;
    }

    
    public void setInstansi(String instansi) {
        this.instansi = instansi;
    }

  
    public String getIdKey() {
        return idKey;
    }

   
    public void setIdKey(String idKey) {
        this.idKey = idKey;
    }
    
}
