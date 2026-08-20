package com.dimata.iklan.entity.iklan_master_detail;


import com.dimata.qdep.entity.Entity;
import java.util.Date;

public class IklanMasterDetail extends Entity {

    private long rek_detail_id = 0;
    private long rek_main_id = 0;
    private long periode_id = 0;
    private long satuan_id = 0;
    private double nilai_strategis = 0;
    private double njop = 0;
    private double nilai_sewa = 0;
    private double tarif = 0;
    private double jumlahPajak = 0;
    private Date reg_date = null;
    private Date edit_date = null;

    public long getRek_detail_id() {
        return rek_detail_id;
    }

    public void setRek_detail_id(long rek_detail_id) {
        this.rek_detail_id = rek_detail_id;
    }

    public long getRek_main_id() {
        return rek_main_id;
    }

    public void setRek_main_id(long rek_main_id) {
        this.rek_main_id = rek_main_id;
    }

    public long getPeriode_id() {
        return periode_id;
    }

    public void setPeriode_id(long periode_id) {
        this.periode_id = periode_id;
    }

    public long getSatuan_id() {
        return satuan_id;
    }

    public void setSatuan_id(long satuan_id) {
        this.satuan_id = satuan_id;
    }

    public double getNilai_strategis() {
        return nilai_strategis;
    }

    public void setNilai_strategis(double nilai_strategis) {
        this.nilai_strategis = nilai_strategis;
    }

    public double getNjop() {
        return njop;
    }

    public void setNjop(double njop) {
        this.njop = njop;
    }

    public double getNilai_sewa() {
        return nilai_sewa;
    }

    public void setNilai_sewa(double nilai_sewa) {
        this.nilai_sewa = nilai_sewa;
    }

    public double getTarif() {
        return tarif;
    }

    public void setTarif(double tarif) {
        this.tarif = tarif;
    }

    public double getJumlahPajak() {
        return jumlahPajak;
    }

    public void setJumlahPajak(double jumlahPajak) {
        this.jumlahPajak = jumlahPajak;
    }

    public Date getReg_date() {
        return reg_date;
    }

    public void setReg_date(Date reg_date) {
        this.reg_date = reg_date;
    }

    public Date getEdit_date() {
        return edit_date;
    }

    public void setEdit_date(Date edit_date) {
        this.edit_date = edit_date;
    }

}
