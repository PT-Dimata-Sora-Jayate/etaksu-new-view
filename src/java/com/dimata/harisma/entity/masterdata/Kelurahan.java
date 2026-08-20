/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package com.dimata.harisma.entity.masterdata;

/**
 *
 * @author Wiweka
 */
/* package qdep */
import com.dimata.qdep.entity.Entity;

public class Kelurahan extends Entity {

    /**
     * @return the nmKecamatan
     */
    public String getNmKecamatan() {
        return nmKecamatan;
    }

    /**
     * @param nmKecamatan the nmKecamatan to set
     */
    public void setNmKecamatan(String nmKecamatan) {
        this.nmKecamatan = nmKecamatan;
    }

    /**
     * @return the idNegara
     */
    public long getIdNegara() {
        return idNegara;
    }

    /**
     * @param idNegara the idNegara to set
     */
    public void setIdNegara(long idNegara) {
        this.idNegara = idNegara;
    }

    /**
     * @return the idPropinsi
     */
    public long getIdPropinsi() {
        return idPropinsi;
    }

    /**
     * @param idPropinsi the idPropinsi to set
     */
    public void setIdPropinsi(long idPropinsi) {
        this.idPropinsi = idPropinsi;
    }

    /**
     * @return the idKabupaten
     */
    public long getIdKabupaten() {
        return idKabupaten;
    }

    /**
     * @param idKabupaten the idKabupaten to set
     */
    public void setIdKabupaten(long idKabupaten) {
        this.idKabupaten = idKabupaten;
    }

        private long idNegara = 0;
        private long idPropinsi = 0;
        private long idKabupaten = 0;
        private long idKecamatan = 0;
        
	private String kdKelurahan = "";
	private String nmKelurahan = "";
        private String nmKecamatan = "";

    public String getKdKelurahan(){
		return kdKelurahan;
	}

	public void setKdKelurahan(String kdKelurahan){
		if ( kdKelurahan == null ) {
			kdKelurahan = "";
		}
		this.kdKelurahan = kdKelurahan;
	}

	public String getNmKelurahan(){
		return nmKelurahan;
	}

	public void setNmKelurahan(String nmKelurahan){
		if ( nmKelurahan == null ) {
			nmKelurahan = "";
		}
		this.nmKelurahan = nmKelurahan;
	}

    /**
     * @return the idKecamatan
     */
    public long getIdKecamatan() {
        return idKecamatan;
    }

    /**
     * @param idKecamatan the idKecamatan to set
     */
    public void setIdKecamatan(long idKecamatan) {
        this.idKecamatan = idKecamatan;
    }

}
