/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.dimata.wpupload.entity.esptpd;

import com.dimata.qdep.entity.Entity;
import java.util.Date;

/**
 *
 * @author Ardiadi
 */
public class ESPTPD extends Entity {

    /**
     * @return the tanggal_terima
     */
    public Date getTanggal_terima() {
        return tanggal_terima;
    }

    /**
     * @param tanggal_terima the tanggal_terima to set
     */
    public void setTanggal_terima(Date tanggal_terima) {
        this.tanggal_terima = tanggal_terima;
    }

    /**
     * @return the nama_pengirim
     */
    public String getNama_pengirim() {
        return nama_pengirim;
    }

    /**
     * @param nama_pengirim the nama_pengirim to set
     */
    public void setNama_pengirim(String nama_pengirim) {
        this.nama_pengirim = nama_pengirim;
    }

    /**
     * @return the eKodeAbt
     */
    public long geteKodeAbt() {
        return eKodeAbt;
    }

    /**
     * @param eKodeAbt the eKodeAbt to set
     */
    public void seteKodeAbt(long eKodeAbt) {
        this.eKodeAbt = eKodeAbt;
    }

    /**
     * @return the eNoSktpd
     */
    public String geteNoSktpd() {
        return eNoSktpd;
    }

    /**
     * @param eNoSktpd the eNoSktpd to set
     */
    public void seteNoSktpd(String eNoSktpd) {
        this.eNoSktpd = eNoSktpd;
    }

    /**
     * @return the typePajak
     */
    public int getTypePajak() {
        return typePajak;
    }

    /**
     * @param typePajak the typePajak to set
     */
    public void setTypePajak(int typePajak) {
        this.typePajak = typePajak;
    }

    /**
     * @return the jatuh_tempo
     */
    public Date getJatuh_tempo() {
        return jatuh_tempo;
    }

    /**
     * @param jatuh_tempo the jatuh_tempo to set
     */
    public void setJatuh_tempo(Date jatuh_tempo) {
        this.jatuh_tempo = jatuh_tempo;
    }

    /**
     * @return the eOid
     */
    public long geteOid() {
        return eOid;
    }

    /**
     * @param eOid the eOid to set
     */
    public void seteOid(long eOid) {
        this.eOid = eOid;
    }

    /**
     * @return the idNamaBadan
     */
    public long getIdNamaBadan() {
        return idNamaBadan;
    }

    /**
     * @param idNamaBadan the idNamaBadan to set
     */
    public void setIdNamaBadan(long idNamaBadan) {
        this.idNamaBadan = idNamaBadan;
    }

    
private String eNPWPD = "";
private Date eTglInput = null;
private String eMasaPajak = "";
private String eTahunPajak = "";
private Date eTglRekam = null;
private String eNIPRekam = "";
private String eIdRekam = "";
private Date eTglUbah = null;
private String eNIPUbah = "";
private String eIDUbah = "";
private String eJumlahOmzet = "";
private double eTarif = 0;
private double eJumlahPajak = 0;
private double eServiceTax = 0;
private double eDenda = 0;
private double ePengurangan = 0;
private double eHarusBayar = 0;
private String eKeterangan = "";
private String eKodePajak = "";
private String eNoRekening = "";
private String eNoSubrekening = "";
private String eKodeLokasi = "";
private String eNoSPTPD = "";
private String eNoSSPD = "";
private String namaBadan="";
private double eJumlahService=0;
private int statusLapor=0;
private int statusDoc=0;
private long idNamaBadan=0;
private int typeLaporan=0;
private Date jatuh_tempo = null;
private long eOid=0;
private int typePajak=0;
//add 311019 2017.132
private String eNoSktpd ="";
private long eKodeAbt = 0;
private String uploadDocument="";
//add 170120 2017132
private Date tanggal_terima = null;
private String nama_pengirim = "";

public String getENPWPD(){
return eNPWPD;
}

public void setENPWPD(String eNPWPD){
this.eNPWPD = eNPWPD;
}

public Date getETglInput(){
return eTglInput;
}

public void setETglInput(Date eTglInput){
this.eTglInput = eTglInput;
}

public String getEMasaPajak(){
return eMasaPajak;
}

public void setEMasaPajak(String eMasaPajak){
this.eMasaPajak = eMasaPajak;
}

public String getETahunPajak(){
return eTahunPajak;
}

public void setETahunPajak(String eTahunPajak){
this.eTahunPajak = eTahunPajak;
}

public Date getETglRekam(){
return eTglRekam;
}

public void setETglRekam(Date eTglRekam){
this.eTglRekam = eTglRekam;
}

public String getENIPRekam(){
return eNIPRekam;
}

public void setENIPRekam(String eNIPRekam){
this.eNIPRekam = eNIPRekam;
}

public String getEIdRekam(){
return eIdRekam;
}

public void setEIdRekam(String eIdRekam){
this.eIdRekam = eIdRekam;
}

public Date getETglUbah(){
return eTglUbah;
}

public void setETglUbah(Date eTglUbah){
this.eTglUbah = eTglUbah;
}

public String getENIPUbah(){
return eNIPUbah;
}

public void setENIPUbah(String eNIPUbah){
this.eNIPUbah = eNIPUbah;
}

public String getEIDUbah(){
return eIDUbah;
}

public void setEIDUbah(String eIDUbah){
this.eIDUbah = eIDUbah;
}

public String getEJumlahOmzet(){
return eJumlahOmzet;
}

public void setEJumlahOmzet(String eJumlahOmzet){
this.eJumlahOmzet = eJumlahOmzet;
}

public double getETarif(){
return eTarif;
}

public void setETarif(double eTarif){
this.eTarif = eTarif;
}

public double getEJumlahPajak(){
return eJumlahPajak;
}

public void setEJumlahPajak(double eJumlahPajak){
this.eJumlahPajak = eJumlahPajak;
}

public double getEServiceTax(){
return eServiceTax;
}

public void setEServiceTax(double eServiceTax){
this.eServiceTax = eServiceTax;
}

public double getEDenda(){
return eDenda;
}

public void setEDenda(double eDenda){
this.eDenda = eDenda;
}

public double getEPengurangan(){
return ePengurangan;
}

public void setEPengurangan(double ePengurangan){
this.ePengurangan = ePengurangan;
}

public double getEHarusBayar(){
return eHarusBayar;
}

public void setEHarusBayar(double eHarusBayar){
this.eHarusBayar = eHarusBayar;
}

public String getEKeterangan(){
return eKeterangan;
}

public void setEKeterangan(String eKeterangan){
this.eKeterangan = eKeterangan;
}

public String getEKodePajak(){
return eKodePajak;
}

public void setEKodePajak(String eKodePajak){
this.eKodePajak = eKodePajak;
}

public String getENoRekening(){
return eNoRekening;
}

public void setENoRekening(String eNoRekening){
this.eNoRekening = eNoRekening;
}

public String getENoSubrekening(){
return eNoSubrekening;
}

public void setENoSubrekening(String eNoSubrekening){
this.eNoSubrekening = eNoSubrekening;
}

public String getEKodeLokasi(){
return eKodeLokasi;
}

public void setEKodeLokasi(String eKodeLokasi){
this.eKodeLokasi = eKodeLokasi;
}

public String getENoSPTPD(){
    if(eNoSPTPD==null|| eNoSPTPD.equals("")){
        eNoSPTPD="";
    }
    return eNoSPTPD;
}

public void setENoSPTPD(String eNoSPTPD){
    this.eNoSPTPD = eNoSPTPD;
}

public String getENoSSPD(){
return eNoSSPD;
}

public void setENoSSPD(String eNoSSPD){
this.eNoSSPD = eNoSSPD;
}

    /**
     * @return the namaBadan
     */
    public String getNamaBadan() {
        return namaBadan;
    }

    /**
     * @param namaBadan the namaBadan to set
     */
    public void setNamaBadan(String namaBadan) {
        this.namaBadan = namaBadan;
    }

    /**
     * @return the eJumlahService
     */
    public double geteJumlahService() {
        return eJumlahService;
    }

    /**
     * @param eJumlahService the eJumlahService to set
     */
    public void seteJumlahService(double eJumlahService) {
        this.eJumlahService = eJumlahService;
    }

    /**
     * @return the uploadDocument
     */
    public String getUploadDocument() {
        return uploadDocument;
}

    /**
     * @param uploadDocument the uploadDocument to set
     */
    public void setUploadDocument(String uploadDocument) {
        this.uploadDocument = uploadDocument;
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

    /**
     * @return the typeLaporan
     */
    public int getTypeLaporan() {
        return typeLaporan;
    }

    /**
     * @param typeLaporan the typeLaporan to set
     */
    public void setTypeLaporan(int typeLaporan) {
        this.typeLaporan = typeLaporan;
    }



}
