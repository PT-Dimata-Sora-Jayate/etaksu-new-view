package com.dimata.iklan.entity.iklan_master_main;


import com.dimata.qdep.entity.Entity;
import java.util.Date;

public class IklanMasterMain extends Entity {

    /**
     * @return the oid_main_periode
     */
    public long getOid_main_periode() {
        return oid_main_periode;
    }

    /**
     * @param oid_main_periode the oid_main_periode to set
     */
    public void setOid_main_periode(long oid_main_periode) {
        this.oid_main_periode = oid_main_periode;
    }

    private long rek_main_id = 0;
    private long rek_jenis_id = 0;
    private long rek_lokasi = 0;
    private Date start_date = null;
    private Date end_date = null;
    private Date reg_date = null;
    private Date edit_date = null;
    private long oid_main_periode = 0;

    public long getRek_main_id() {
        return rek_main_id;
    }

    public void setRek_main_id(long rek_main_id) {
        this.rek_main_id = rek_main_id;
    }

    public long getRek_jenis_id() {
        return rek_jenis_id;
    }

    public void setRek_jenis_id(long rek_jenis_id) {
        this.rek_jenis_id = rek_jenis_id;
    }

    public long getRek_lokasi() {
        return rek_lokasi;
    }

    public void setRek_lokasi(long rek_lokasi) {
        this.rek_lokasi = rek_lokasi;
    }

    public Date getStart_date() {
        return start_date;
    }

    public void setStart_date(Date start_date) {
        this.start_date = start_date;
    }

    public Date getEnd_date() {
        return end_date;
    }

    public void setEnd_date(Date end_date) {
        this.end_date = end_date;
    }

    public Date getReg_date() {
        return reg_date;
    }

    public void setReg_date(Date reg_date) {
        this.reg_date = reg_date;
    }

    public Date getEdit_date() {
        return edit_date;
    }

    public void setEdit_date(Date edit_date) {
        this.edit_date = edit_date;
    }

}
