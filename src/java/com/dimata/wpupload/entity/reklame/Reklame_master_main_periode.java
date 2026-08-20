package com.dimata.wpupload.entity.reklame;


import com.dimata.qdep.entity.Entity;
import java.util.Date;

public class Reklame_master_main_periode extends Entity {

    /**
     * @return the count
     */
    public long getCount() {
        return count;
    }

    /**
     * @param count the count to set
     */
    public void setCount(long count) {
        this.count = count;
    }

    private long oid_main_periode = 0;
    private String nama_periode = "";
    private Date create_date = null;
    private long count = 0;

    public long getOid_main_periode() {
        return oid_main_periode;
    }

    public void setOid_main_periode(long oid_main_periode) {
        this.oid_main_periode = oid_main_periode;
    }

    public String getNama_periode() {
        return nama_periode;
    }

    public void setNama_periode(String nama_periode) {
        this.nama_periode = nama_periode;
    }

    public Date getCreate_date() {
        return create_date;
    }

    public void setCreate_date(Date create_date) {
        this.create_date = create_date;
    }

}
