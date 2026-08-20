package com.dimata.wpupload.entity.reklame;


import com.dimata.qdep.entity.Entity;

public class ReklameKategori extends Entity {

    private long id_kategori = 0;
    private String nama = "";
    private String keterangan = "";

    public long getId_kategori() {
        return id_kategori;
    }

    public void setId_kategori(long id_kategori) {
        this.id_kategori = id_kategori;
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public String getKeterangan() {
        return keterangan;
    }

    public void setKeterangan(String keterangan) {
        this.keterangan = keterangan;
    }

}
