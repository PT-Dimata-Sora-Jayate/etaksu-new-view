/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.dimata.wponline.entity.abt;

import com.dimata.qdep.entity.Entity;

/**
 *
 * @author ESC
 */
public class ABTJenis extends Entity{

    /**
     * @return the abtJenisId
     */
    public long getAbtJenisId() {
        return abtJenisId;
    }

    /**
     * @param abtJenisId the abtJenisId to set
     */
    public void setAbtJenisId(long abtJenisId) {
        this.abtJenisId = abtJenisId;
    }

    /**
     * @return the abtJenisKd
     */
    public String getAbtJenisKd() {
        return abtJenisKd;
    }

    /**
     * @param abtJenisKd the abtJenisKd to set
     */
    public void setAbtJenisKd(String abtJenisKd) {
        this.abtJenisKd = abtJenisKd;
    }

    /**
     * @return the abtJenisNama
     */
    public String getAbtJenisNama() {
        return abtJenisNama;
    }

    /**
     * @param abtJenisNama the abtJenisNama to set
     */
    public void setAbtJenisNama(String abtJenisNama) {
        this.abtJenisNama = abtJenisNama;
    }
    private long abtJenisId = 0;
    private String abtJenisKd = "";
    private String abtJenisNama = "";
}
