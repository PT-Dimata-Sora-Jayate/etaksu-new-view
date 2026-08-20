/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.dimata.wpupload.entity.esptpd;

import java.util.Date;

/**
 *
 * @author Asus
 */
public class ViewSudahBayar {

    /**
     * @return the OMSET
     */
    public double getOMSET() {
        return OMSET;
    }

    /**
     * @param OMSET the OMSET to set
     */
    public void setOMSET(double OMSET) {
        this.OMSET = OMSET;
    }

    /**
     * @return the KODE_PAJAK
     */
    public String getKODE_PAJAK() {
        return KODE_PAJAK;
    }

    /**
     * @param KODE_PAJAK the KODE_PAJAK to set
     */
    public void setKODE_PAJAK(String KODE_PAJAK) {
        this.KODE_PAJAK = KODE_PAJAK;
    }

    /**
     * @return the ID_NAMA_BADAN
     */
    public String getID_NAMA_BADAN() {
        return ID_NAMA_BADAN;
    }

    /**
     * @param ID_NAMA_BADAN the ID_NAMA_BADAN to set
     */
    public void setID_NAMA_BADAN(String ID_NAMA_BADAN) {
        this.ID_NAMA_BADAN = ID_NAMA_BADAN;
    }

    /**
     * @return the KET
     */
    public String getKET() {
        return KET;
    }

    /**
     * @param KET the KET to set
     */
    public void setKET(String KET) {
        this.KET = KET;
    }

    /**
     * @return the TGL_TX
     */
    public Date getTGL_TX() {
        return TGL_TX;
    }

    /**
     * @param TGL_TX the TGL_TX to set
     */
    public void setTGL_TX(Date TGL_TX) {
        this.TGL_TX = TGL_TX;
    }

    /**
     * @return the KODE_ID_ESPTPD
     */
    public String getKODE_ID_ESPTPD() {
        return KODE_ID_ESPTPD;
    }

    /**
     * @param KODE_ID_ESPTPD the KODE_ID_ESPTPD to set
     */
    public void setKODE_ID_ESPTPD(String KODE_ID_ESPTPD) {
        this.KODE_ID_ESPTPD = KODE_ID_ESPTPD;
    }

    /**
     * @return the KODE_ID_ESPTPD
     */
    /**
     * @return the SERVICE
     */
    public double getSERVICE() {
        return SERVICE;
    }

    /**
     * @param SERVICE the SERVICE to set
     */
    public void setSERVICE(double SERVICE) {
        this.SERVICE = SERVICE;
    }
    private String NPWPD = "";
    private String nama = "";
    private String MASA_PAJAK = "";
    private String TAHUN_PAJAK = "";
    private String KODE_PAJAK = "";
    private double HARUS_DIBAYAR = 0;
    private double JUMLAH_PAJAK = 0;
    private double SERVICE = 0;
    private double DENDA = 0;
    private String KODE_ID_ESPTPD = "";
    private Date TGL_TX ;
    private String KET = "";
    private String ID_NAMA_BADAN = "";
    private double OMSET = 0;
    
    /**
     * @return the nama
     */
    public String getNama() {
        return nama;
    }

    /**
     * @param nama the nama to set
     */
    public void setNama(String nama) {
        this.nama = nama;
    }
    
    /**
     * @return the NPWPD
     */
    public String getNPWPD() {
        return NPWPD;
    }

    /**
     * @param NPWPD the NPWPD to set
     */
    public void setNPWPD(String NPWPD) {
        this.NPWPD = NPWPD;
    }

    /**
     * @return the MASA_PAJAK
     */
    public String getMASA_PAJAK() {
        return MASA_PAJAK;
    }

    /**
     * @param MASA_PAJAK the MASA_PAJAK to set
     */
    public void setMASA_PAJAK(String MASA_PAJAK) {
        this.MASA_PAJAK = MASA_PAJAK;
    }

    /**
     * @return the TAHUN_PAJAK
     */
    public String getTAHUN_PAJAK() {
        return TAHUN_PAJAK;
    }

    /**
     * @param TAHUN_PAJAK the TAHUN_PAJAK to set
     */
    public void setTAHUN_PAJAK(String TAHUN_PAJAK) {
        this.TAHUN_PAJAK = TAHUN_PAJAK;
    }

    /**
     * @return the JUMLAH_PAJAK
     */
    public double getJUMLAH_PAJAK() {
        return JUMLAH_PAJAK;
    }

    /**
     * @param JUMLAH_PAJAK the JUMLAH_PAJAK to set
     */
    public void setJUMLAH_PAJAK(double JUMLAH_PAJAK) {
        this.JUMLAH_PAJAK = JUMLAH_PAJAK;
    }

    /**
     * @return the DENDA
     */
    public double getDENDA() {
        return DENDA;
    }

    /**
     * @param DENDA the DENDA to set
     */
    public void setDENDA(double DENDA) {
        this.DENDA = DENDA;
    }

    /**
     * @return the HARUS_DIBAYAR
     */
    public double getHARUS_DIBAYAR() {
        return HARUS_DIBAYAR;
    }

    /**
     * @param HARUS_DIBAYAR the HARUS_DIBAYAR to set
     */
    public void setHARUS_DIBAYAR(double HARUS_DIBAYAR) {
        this.HARUS_DIBAYAR = HARUS_DIBAYAR;
    }
}
