/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.dimata.wpupload.entity.wpnamabadan;

import com.dimata.abt_pdam.entity.jenisPajak.JenisPajak;
import com.dimata.abt_pdam.entity.jenisPajak.PstJenisPajak;
import com.dimata.qdep.entity.Entity;
import java.util.Date;

/**
 *
 * @author 2017-132
 */
public class JenisUsaha extends Entity{

    /**
     * @return the rekenig
     */
    public String getRekenig() {
        return rekenig;
    }

    /**
     * @param rekenig the rekenig to set
     */
    public void setRekenig(String rekenig) {
        this.rekenig = rekenig;
    }

    /**
     * @return the jenis_pajak_id
     */
    public long getJenis_pajak_id() {
        return jenis_pajak_id;
    }

    /**
     * @param jenis_pajak_id the jenis_pajak_id to set
     */
    public void setJenis_pajak_id(long jenis_pajak_id) {
        this.jenis_pajak_id = jenis_pajak_id;
    }

    /**
     * @return the nomer
     */
    public int getNomer() {
        return nomer;
    }

    /**
     * @param nomer the nomer to set
     */
    public void setNomer(int nomer) {
        this.nomer = nomer;
    }

    /**
     * @return the kode
     */
    public String getKode() {
        return kode;
    }

    /**
     * @param kode the kode to set
     */
    public void setKode(String kode) {
        this.kode = kode;
    }

    /**
     * @return the nama
     */
    public String getNama() {
        return nama;
    }

    /**
     * @param nama the nama to set
     */
    public void setNama(String nama) {
        this.nama = nama;
    }
    
    private int nomer = 0;
    private String kode = "";
    private String nama = "";
    private long jenis_pajak_id = 0;
    private String rekenig = "";
    
    public  String getData(JenisUsaha jenisUsaha){
        String data = "";
        try {
            JenisPajak enJenisPajak = PstJenisPajak.fetchExc(jenisUsaha.getJenis_pajak_id());
            data = ""+jenisUsaha.getNomer()+" | "+jenisUsaha.getKode()+" | "+jenisUsaha.getNama()+" | "+enJenisPajak.getNama()+" | "+jenisUsaha.getRekenig();
        } catch (Exception e) {
            System.out.println("JenisUsaha -> getData "+e.getMessage());
        }
        return data;
    }
}
