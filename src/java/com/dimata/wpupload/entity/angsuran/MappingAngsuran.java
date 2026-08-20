package com.dimata.wpupload.entity.angsuran;


import com.dimata.qdep.entity.Entity;

public class MappingAngsuran extends Entity {

    private long idAngsur = 0;
    private long idSptpd = 0;
    private long idParent = 0;

    public long getIdAngsur() {
        return idAngsur;
    }

    public void setIdAngsur(long idAngsur) {
        this.idAngsur = idAngsur;
    }

    public long getIdSptpd() {
        return idSptpd;
    }

    public void setIdSptpd(long idSptpd) {
        this.idSptpd = idSptpd;
    }

    public long getIdParent() {
        return idParent;
    }

    public void setIdParent(long idParent) {
        this.idParent = idParent;
    }

}
