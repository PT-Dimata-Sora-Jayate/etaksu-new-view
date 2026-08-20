/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.dimata.wpupload.entity.esptpd;

/**
 *
 * @author made wira
 */
public class hitungDenda {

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

    //`KODE_ID_ESPTPD`,`MASA_PAJAK`,`TAHUN_PAJAK`,`JUMLAH_PAJAK`,`DENDA`,`HARUS_DIBAYAR`
    private long KODE_ID_ESPTPD = 0;
    private int MASA_PAJAK = 0;
    private int TAHUN_PAJAK = 0;
    private double JUMLAH_PAJAK = 0;
    private double SERVICES = 0;
    private double DENDA = 0;
    private double HARUS_DIBAYAR = 0;
    private String NPWPD = "";
    /**
     * @return the KODE_ID_ESPTPD
     */
    public long getKODE_ID_ESPTPD() {
        return KODE_ID_ESPTPD;
    }

    /**
     * @param KODE_ID_ESPTPD the KODE_ID_ESPTPD to set
     */
    public void setKODE_ID_ESPTPD(long KODE_ID_ESPTPD) {
        this.KODE_ID_ESPTPD = KODE_ID_ESPTPD;
    }

    /**
     * @return the MASA_PAJAK
     */
    public int getMASA_PAJAK() {
        return MASA_PAJAK;
    }

    /**
     * @param MASA_PAJAK the MASA_PAJAK to set
     */
    public void setMASA_PAJAK(int MASA_PAJAK) {
        this.MASA_PAJAK = MASA_PAJAK;
    }

    /**
     * @return the TAHUN_PAJAK
     */
    public int getTAHUN_PAJAK() {
        return TAHUN_PAJAK;
    }

    /**
     * @param TAHUN_PAJAK the TAHUN_PAJAK to set
     */
    public void setTAHUN_PAJAK(int TAHUN_PAJAK) {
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
