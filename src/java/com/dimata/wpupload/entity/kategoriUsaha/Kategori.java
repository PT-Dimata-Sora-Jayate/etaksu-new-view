package com.dimata.wpupload.entity.kategoriUsaha;


import com.dimata.qdep.entity.Entity;

public class Kategori extends Entity {

    private long kategori_id = 0;
    private String kode = "";
    private String name = "";

    public long getKategori_id() {
        return kategori_id;
    }

    public void setKategori_id(long kategori_id) {
        this.kategori_id = kategori_id;
    }

    public String getKode() {
        return kode;
    }

    public void setKode(String kode) {
        this.kode = kode;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
    
    public String getData(Kategori kategori){
        String data = "";
        data = ""+kategori.getOID()+" | "+kategori.getKode()+" | "+kategori.getName()+"";
        return data;
    }
}
