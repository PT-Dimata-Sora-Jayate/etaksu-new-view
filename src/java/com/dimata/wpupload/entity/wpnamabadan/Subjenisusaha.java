package com.dimata.wpupload.entity.wpnamabadan;

import com.dimata.qdep.entity.Entity;
import com.dimata.wpupload.entity.kategoriUsaha.Kategori;
import com.dimata.wpupload.entity.kategoriUsaha.PstKategori;

public class Subjenisusaha extends Entity {

    /**
     * @return the kategori_usaha
     */
    public long getKategori_usaha() {
        return kategori_usaha;
    }

    /**
     * @param kategori_usaha the kategori_usaha to set
     */
    public void setKategori_usaha(long kategori_usaha) {
        this.kategori_usaha = kategori_usaha;
    }

    private long nomor = 0;
    private String kd1 = "";
    private String kd2 = "";
    private String nama = "";
    private int tarif = 0;
    private String rekening = "";
    private long kategori_usaha = 0;

    public long getNomor() {
        return nomor;
    }

    public void setNomor(long nomor) {
        this.nomor = nomor;
    }

    public String getKd1() {
        return kd1;
    }

    public void setKd1(String kd1) {
        this.kd1 = kd1;
    }

    public String getKd2() {
        return kd2;
    }

    public void setKd2(String kd2) {
        this.kd2 = kd2;
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public int getTarif() {
        return tarif;
    }

    public void setTarif(int tarif) {
        this.tarif = tarif;
    }

    public String getRekening() {
        return rekening;
    }

    public void setRekening(String rekening) {
        this.rekening = rekening;
    }
    
    public String getData(Subjenisusaha subjenisusaha){
        String data = "";
        try {
            JenisUsaha jenisUsaha = PstJenisUsaha.fetchExc(Long.parseLong(subjenisusaha.getKd1()));
            Kategori kategori = PstKategori.fetchExc(subjenisusaha.getKategori_usaha());
            data = ""+subjenisusaha.getNomor()+" | "+jenisUsaha.getNama()+" | "+kategori.getName()+" | "+subjenisusaha.getNama()+" | "+subjenisusaha.getTarif()+" | "+subjenisusaha.getRekening();
        } catch (Exception e) {
            System.out.println("Subjenisusaha -> getData "+e.getMessage());
        }
        return data;
    }
}
