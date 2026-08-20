/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.dimata.wpupload.entity.esptpd;

/**
 *
 * @author Asus
 */
public class ViewPembayaran {

    /**
     * @return the SERVICES
     */
    public double getSERVICES() {
        return SERVICES;
    }

    /**
     * @param SERVICES the SERVICES to set
     */
    public void setSERVICES(double SERVICES) {
        this.SERVICES = SERVICES;
    }
    private String NPWPD = "";
    private String nama = "";
    private String MASA_PAJAK = "";
    private String TAHUN_PAJAK = "";
    private double JUMLAH_PAJAK = 0;
    private double SERVICES = 0;
    private double DENDA = 0;
    private double HARUS_DIBAYAR = 0;
    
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
