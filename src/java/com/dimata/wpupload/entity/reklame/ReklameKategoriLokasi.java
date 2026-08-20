package com.dimata.wpupload.entity.reklame;


import com.dimata.qdep.entity.Entity;

public class ReklameKategoriLokasi extends Entity {

    private long idLokasi = 0;
    private String namaLokasi = "";
    private String keterangan = "";

    public long getIdLokasi() {
        return idLokasi;
    }

    public void setIdLokasi(long idLokasi) {
        this.idLokasi = idLokasi;
    }

    public String getNamaLokasi() {
        return namaLokasi;
    }

    public void setNamaLokasi(String namaLokasi) {
        this.namaLokasi = namaLokasi;
    }

    public String getKeterangan() {
        return keterangan;
    }

    public void setKeterangan(String keterangan) {
        this.keterangan = keterangan;
    }

}
