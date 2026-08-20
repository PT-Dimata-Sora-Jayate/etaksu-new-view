package com.dimata.abt_pdam.entity.abtKode;


import com.dimata.qdep.entity.Entity;

public class Abtkode extends Entity {

    private long oid_abt_kode = 0;
    private String abt_kode = "";
    private String name_abt_kode = "";

    public long getOid_abt_kode() {
        return oid_abt_kode;
    }

    public void setOid_abt_kode(long oid_abt_kode) {
        this.oid_abt_kode = oid_abt_kode;
    }

    public String getAbt_kode() {
        return abt_kode;
    }

    public void setAbt_kode(String abt_kode) {
        this.abt_kode = abt_kode;
    }

    public String getName_abt_kode() {
        return name_abt_kode;
    }

    public void setName_abt_kode(String name_abt_kode) {
        this.name_abt_kode = name_abt_kode;
    }

}
