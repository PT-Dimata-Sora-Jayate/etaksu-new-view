package com.dimata.wpupload.entity.piutang;

import com.dimata.qdep.entity.Entity;

public class Piutang extends Entity {

    /**
     * @return the id_nama_badan
     */
    public long getId_nama_badan() {
        return id_nama_badan;
    }

    /**
     * @param id_nama_badan the id_nama_badan to set
     */
    public void setId_nama_badan(long id_nama_badan) {
        this.id_nama_badan = id_nama_badan;
    }

private long id_nama_badan = 0;
private String npwpd = "";
private String namausaha = "";
private int jenisusaha = 0;

public String getNpwpd(){
return npwpd;
}

public void setNpwpd(String npwpd){
this.npwpd = npwpd;
}

public String getNamausaha(){
return namausaha;
}

public void setNamausaha(String namausaha){
this.namausaha = namausaha;
}

public int getJenisusaha(){
return jenisusaha;
}

public void setJenisusaha(int jenisusaha){
this.jenisusaha = jenisusaha;
}

}