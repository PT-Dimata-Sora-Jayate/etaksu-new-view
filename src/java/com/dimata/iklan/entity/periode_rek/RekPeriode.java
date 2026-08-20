package com.dimata.iklan.entity.periode_rek;


import com.dimata.qdep.entity.Entity;
import java.util.Date;

public class RekPeriode extends Entity {

    /**
     * @return the qty_periode
     */
    public int getQty_periode() {
        return qty_periode;
    }

    /**
     * @param qty_periode the qty_periode to set
     */
    public void setQty_periode(int qty_periode) {
        this.qty_periode = qty_periode;
    }

    private long rek_periode_id = 0;
    private String kode_rek_periode = "";
    private String name_rek_periode = "";
    private Date create_date = null;
    private Date edit_date = null;
    private int qty_periode = 0;

    public long getRek_periode_id() {
        return rek_periode_id;
    }

    public void setRek_periode_id(long rek_periode_id) {
        this.rek_periode_id = rek_periode_id;
    }

    public String getKode_rek_periode() {
        return kode_rek_periode;
    }

    public void setKode_rek_periode(String kode_rek_periode) {
        this.kode_rek_periode = kode_rek_periode;
    }

    public String getName_rek_periode() {
        return name_rek_periode;
    }

    public void setName_rek_periode(String name_rek_periode) {
        this.name_rek_periode = name_rek_periode;
    }

    public Date getCreate_date() {
        return create_date;
    }

    public void setCreate_date(Date create_date) {
        this.create_date = create_date;
    }

    public Date getEdit_date() {
        return edit_date;
    }

    public void setEdit_date(Date edit_date) {
        this.edit_date = edit_date;
    }

}
