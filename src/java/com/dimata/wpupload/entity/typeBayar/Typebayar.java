package com.dimata.wpupload.entity.typeBayar;


import com.dimata.qdep.entity.Entity;

public class Typebayar extends Entity {

    private long type_id = 0;
    private String nama = "";

    public long getType_id() {
        return type_id;
    }

    public void setType_id(long type_id) {
        this.type_id = type_id;
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

}
