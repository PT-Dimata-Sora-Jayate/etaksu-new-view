package com.dimata.wpupload.entity.parkir;


import com.dimata.qdep.entity.Entity;
import java.util.Date;

public class TarifParkir extends Entity {

    private long idTarif = 0;
    private double tarif = 0;
    private Date tglBerlaku = new Date();

    public long getIdTarif() {
        return idTarif;
    }

    public void setIdTarif(long idTarif) {
        this.idTarif = idTarif;
    }

    public double getTarif() {
        return tarif;
    }

    public void setTarif(double tarif) {
        this.tarif = tarif;
    }

    public Date getTglBerlaku() {
        return tglBerlaku;
    }

    public void setTglBerlaku(Date tglBerlaku) {
        this.tglBerlaku = tglBerlaku;
    }

}
