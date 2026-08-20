package com.dimata.harisma.entity.masterdata;
import com.dimata.qdep.entity.Entity;

public class HrBanjar extends Entity {

    private long idBanjar = 0;
    private String kdBanjar = "";
    private String namaBanjar = "";
    private long idKelurahan = 0;

    public long getIdBanjar() {
        return idBanjar;
    }

    public void setIdBanjar(long idBanjar) {
        this.idBanjar = idBanjar;
    }

    public String getKdBanjar() {
        return kdBanjar;
    }

    public void setKdBanjar(String kdBanjar) {
        this.kdBanjar = kdBanjar;
    }

    public String getNamaBanjar() {
        return namaBanjar;
    }

    public void setNamaBanjar(String namaBanjar) {
        this.namaBanjar = namaBanjar;
    }

    public long getIdKelurahan() {
        return idKelurahan;
    }

    public void setIdKelurahan(long idKelurahan) {
        this.idKelurahan = idKelurahan;
    }

}
