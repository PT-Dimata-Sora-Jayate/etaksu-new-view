package com.dimata.iklan.entity.jenis_rek;


import com.dimata.qdep.entity.Entity;
import java.util.Date;

public class RekJenis extends Entity {

    /**
     * @return the id_kategori
     */
    public long getId_kategori() {
        return id_kategori;
    }

    /**
     * @param id_kategori the id_kategori to set
     */
    public void setId_kategori(long id_kategori) {
        this.id_kategori = id_kategori;
    }

    private long rek_jenis_id = 0;
    private String kode_rek_jenis = "";
    private String nama_rek_jenis = "";
    private int tarif_rek_jenis = 0;
    private Date create_date = null;
    private Date edit_date = null;
    private long id_kategori = 0;

    public long getRek_jenis_id() {
        return rek_jenis_id;
    }

    public void setRek_jenis_id(long rek_jenis_id) {
        this.rek_jenis_id = rek_jenis_id;
    }

    public String getKode_rek_jenis() {
        return kode_rek_jenis;
    }

    public void setKode_rek_jenis(String kode_rek_jenis) {
        this.kode_rek_jenis = kode_rek_jenis;
    }

    public String getNama_rek_jenis() {
        return nama_rek_jenis;
    }

    public void setNama_rek_jenis(String nama_rek_jenis) {
        this.nama_rek_jenis = nama_rek_jenis;
    }

    public int getTarif_rek_jenis() {
        return tarif_rek_jenis;
    }

    public void setTarif_rek_jenis(int tarif_rek_jenis) {
        this.tarif_rek_jenis = tarif_rek_jenis;
    }

    public Date getCreate_date() {
        return create_date;
    }

    public void setCreate_date(Date create_date) {
        this.create_date = create_date;
    }

    public Date getEdit_date() {
        return edit_date;
    }

    public void setEdit_date(Date edit_date) {
        this.edit_date = edit_date;
    }

}
