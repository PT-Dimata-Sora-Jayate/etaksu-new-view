package com.dimata.wpupload.entity.ketetapan;


import com.dimata.qdep.entity.Entity;

public class JenisKetetapan extends Entity {

    private long jenisKetetapanId = 0;
    private String jenisKetetapanKode = "";
    private String jenisKetetapanName = "";
    private String deskripsi = "";

    public long getJenisKetetapanId() {
        return jenisKetetapanId;
    }

    public void setJenisKetetapanId(long jenisKetetapanId) {
        this.jenisKetetapanId = jenisKetetapanId;
    }

    public String getJenisKetetapanKode() {
        return jenisKetetapanKode;
    }

    public void setJenisKetetapanKode(String jenisKetetapanKode) {
        this.jenisKetetapanKode = jenisKetetapanKode;
    }

    public String getJenisKetetapanName() {
        return jenisKetetapanName;
    }

    public void setJenisKetetapanName(String jenisKetetapanName) {
        this.jenisKetetapanName = jenisKetetapanName;
    }

    public String getDeskripsi() {
        return deskripsi;
    }

    public void setDeskripsi(String deskripsi) {
        this.deskripsi = deskripsi;
    }
    
    public String getData(JenisKetetapan jenisKetetapan){
        String data = "";
        data += ""+jenisKetetapan.getJenisKetetapanKode()+" | "+jenisKetetapan.getJenisKetetapanName()+" | "+jenisKetetapan.getDeskripsi();
        return data;
    }
}
