package com.dimata.wpupload.entity.reklame;


import com.dimata.qdep.entity.Entity;

public class Reklamepermohonan extends Entity {

    private long id_permohonan = 0;
    private String jenis_permohonan = "";

    public long getId_permohonan() {
        return id_permohonan;
    }

    public void setId_permohonan(long id_permohonan) {
        this.id_permohonan = id_permohonan;
    }

    public String getJenis_permohonan() {
        return jenis_permohonan;
    }

    public void setJenis_permohonan(String jenis_permohonan) {
        this.jenis_permohonan = jenis_permohonan;
    }

}
