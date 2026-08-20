package com.dimata.abt_pdam.entity.jenisPajak;

import com.dimata.qdep.entity.Entity;

public class JenisPajak extends Entity {

    /**
     * @return the noRek
     */
    public String getNoRek() {
        return noRek;
    }

    /**
     * @param noRek the noRek to set
     */
    public void setNoRek(String noRek) {
        this.noRek = noRek;
    }

    /**
     * @return the nomor
     */
    public String getNomor() {
        return nomor;
    }

    /**
     * @param nomor the nomor to set
     */
    public void setNomor(String nomor) {
        this.nomor = nomor;
    }

    private long oid_jenis = 0;
    private String kode = "";
    private String nama = "";
    private String nomor = "";
    private String noRek = "";

    public long getOid_jenis() {
        return oid_jenis;
    }

    public void setOid_jenis(long oid_jenis) {
        this.oid_jenis = oid_jenis;
    }

    public String getKode() {
        return kode;
    }

    public void setKode(String kode) {
        this.kode = kode;
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

}
