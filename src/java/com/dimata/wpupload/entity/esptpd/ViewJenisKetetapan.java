

package com.dimata.wpupload.entity.esptpd;

import com.dimata.qdep.entity.Entity;

public class ViewJenisKetetapan {

    /**
     * @return the ketetapanKd
     */
    public String getKetetapanKd() {
        return ketetapanKd;
    }

    /**
     * @param ketetapanKd the ketetapanKd to set
     */
    public void setKetetapanKd(String ketetapanKd) {
        this.ketetapanKd = ketetapanKd;
    }

    /**
     * @return the ketetapanDesc
     */
    public String getKetetapanDesc() {
        return ketetapanDesc;
    }

    /**
     * @param ketetapanDesc the ketetapanDesc to set
     */
    public void setKetetapanDesc(String ketetapanDesc) {
        this.ketetapanDesc = ketetapanDesc;
    }
    
    private int id_ketetapan = 0;
    private String ketetapan = "";
    private String ketetapanKd = "";
    private String ketetapanDesc = "";
    
    /**
     * @return the id_ketetapan
     */
    public int getId_ketetapan() {
        return id_ketetapan;
    }

    /**
     * @param id_ketetapan the id_ketetapan to set
     */
    public void setId_ketetapan(int id_ketetapan) {
        this.id_ketetapan = id_ketetapan;
    }
    
    /**
     * @return the ketetapan
     */
    public String getKetetapan() {
        return ketetapan;
    }

    /**
     * @param ketetapan the ketetapan to set
     */
    public void setKetetapan(String ketetapan) {
        this.ketetapan = ketetapan;
    }

}
