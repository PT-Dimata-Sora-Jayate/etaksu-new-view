package com.dimata.wpupload.entity.esptpd;


import com.dimata.qdep.entity.Entity;
import java.util.Date;

public class Reklame_jbb extends Entity {

    /**
     * @return the kode_skpd
     */
    public long getKode_skpd() {
        return kode_skpd;
    }

    /**
     * @param kode_skpd the kode_skpd to set
     */
    public void setKode_skpd(long kode_skpd) {
        this.kode_skpd = kode_skpd;
    }

    private long jbb_id = 0;
    private long skpd_main_id = 0;
    private double jbb_setor = 0;
    private double jbb_tarik = 0;
    private Date jbb_tgl_tarik = null;
    private Date jbb_tgl_setor = null;
    private long kode_skpd = 0;

    public long getJbb_id() {
        return jbb_id;
    }

    public void setJbb_id(long jbb_id) {
        this.jbb_id = jbb_id;
    }

    public long getSkpd_main_id() {
        return skpd_main_id;
    }

    public void setSkpd_main_id(long skpd_main_id) {
        this.skpd_main_id = skpd_main_id;
    }

    public double getJbb_setor() {
        return jbb_setor;
    }

    public void setJbb_setor(double jbb_setor) {
        this.jbb_setor = jbb_setor;
    }

    public double getJbb_tarik() {
        return jbb_tarik;
    }

    public void setJbb_tarik(double jbb_tarik) {
        this.jbb_tarik = jbb_tarik;
    }

    public Date getJbb_tgl_tarik() {
        return jbb_tgl_tarik;
    }

    public void setJbb_tgl_tarik(Date jbb_tgl_tarik) {
        this.jbb_tgl_tarik = jbb_tgl_tarik;
    }

    public Date getJbb_tgl_setor() {
        return jbb_tgl_setor;
    }

    public void setJbb_tgl_setor(Date jbb_tgl_setor) {
        this.jbb_tgl_setor = jbb_tgl_setor;
    }

}
