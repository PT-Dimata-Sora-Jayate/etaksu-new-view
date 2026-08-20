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
public class ABTMasterDetail extends Entity {

    /**
     * @return the abtDetailId
     */
    public long getAbtDetailId() {
        return abtDetailId;
    }

    /**
     * @param abtDetailId the abtDetailId to set
     */
    public void setAbtDetailId(long abtDetailId) {
        this.abtDetailId = abtDetailId;
    }

    /**
     * @return the abtMainId
     */
    public long getAbtMainId() {
        return abtMainId;
    }

    /**
     * @param abtMainId the abtMainId to set
     */
    public void setAbtMainId(long abtMainId) {
        this.abtMainId = abtMainId;
    }

    /**
     * @return the abtTarif
     */
    public int getAbtTarif() {
        return abtTarif;
    }

    /**
     * @param abtTarif the abtTarif to set
     */
    public void setAbtTarif(int abtTarif) {
        this.abtTarif = abtTarif;
    }

    /**
     * @return the usahaId
     */
    public long getUsahaId() {
        return usahaId;
    }

    /**
     * @param usahaId the usahaId to set
     */
    public void setUsahaId(long usahaId) {
        this.usahaId = usahaId;
    }
    private long abtDetailId = 0;
    private long abtMainId = 0;
    private int abtTarif = 0;
    private long usahaId = 0;
}
