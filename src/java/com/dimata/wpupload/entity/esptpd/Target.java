package com.dimata.wpupload.entity.esptpd;


import com.dimata.qdep.entity.Entity;
import java.util.Date;

public class Target extends Entity {

    private long target_id = 0;
    private long jenis_pajak = 0;
    private long jenis_usaha = 0;
    private String masa_pajak = "";
    private String tahun_pajak = "";
    private double target = 0;
    private Date reg_date = null;

    public long getTarget_id() {
        return target_id;
    }

    public void setTarget_id(long target_id) {
        this.target_id = target_id;
    }

    public long getJenis_pajak() {
        return jenis_pajak;
    }

    public void setJenis_pajak(long jenis_pajak) {
        this.jenis_pajak = jenis_pajak;
    }

    public long getJenis_usaha() {
        return jenis_usaha;
    }

    public void setJenis_usaha(long jenis_usaha) {
        this.jenis_usaha = jenis_usaha;
    }

    public String getMasa_pajak() {
        return masa_pajak;
    }

    public void setMasa_pajak(String masa_pajak) {
        this.masa_pajak = masa_pajak;
    }

    public String getTahun_pajak() {
        return tahun_pajak;
    }

    public void setTahun_pajak(String tahun_pajak) {
        this.tahun_pajak = tahun_pajak;
    }

    public double getTarget() {
        return target;
    }

    public void setTarget(double target) {
        this.target = target;
    }

    public Date getReg_date() {
        return reg_date;
    }

    public void setReg_date(Date reg_date) {
        this.reg_date = reg_date;
    }

}
