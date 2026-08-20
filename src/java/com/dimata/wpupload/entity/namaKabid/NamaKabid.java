package com.dimata.wpupload.entity.namaKabid;


import com.dimata.qdep.entity.Entity;
import java.util.Date;

public class NamaKabid extends Entity {

    /**
     * @return the validasiError
     */
    public boolean isValidasiError() {
        return validasiError;
    }

    /**
     * @param validasiError the validasiError to set
     */
    public void setValidasiError(boolean validasiError) {
        this.validasiError = validasiError;
    }

    /**
     * @return the validNamaKabid
     */
    public String getValidNamaKabid() {
        return validNamaKabid;
    }

    /**
     * @param validNamaKabid the validNamaKabid to set
     */
    public void setValidNamaKabid(String validNamaKabid) {
        this.validNamaKabid = validNamaKabid;
    }

    /**
     * @return the validNip
     */
    public String getValidNip() {
        return validNip;
    }

    /**
     * @param validNip the validNip to set
     */
    public void setValidNip(String validNip) {
        this.validNip = validNip;
    }

    /**
     * @return the validTglBerlaku
     */
    public String getValidTglBerlaku() {
        return validTglBerlaku;
    }

    /**
     * @param validTglBerlaku the validTglBerlaku to set
     */
    public void setValidTglBerlaku(String validTglBerlaku) {
        this.validTglBerlaku = validTglBerlaku;
    }

    private long id_kabid = 0;
    private String nama_kabid = "";
    private String nip = "";
    private Date tanggal_berlaku = null;
    
    private String validNamaKabid = "";
    private String validNip = "";
    private String validTglBerlaku = "";
    
    private boolean validasiError = false;

    public long getId_kabid() {
        return id_kabid;
    }

    public void setId_kabid(long id_kabid) {
        this.id_kabid = id_kabid;
    }

    public String getNama_kabid() {
        return nama_kabid;
    }

    public void setNama_kabid(String nama_kabid) {
        this.nama_kabid = nama_kabid;
    }

    public String getNip() {
        return nip;
    }

    public void setNip(String nip) {
        this.nip = nip;
    }

    public Date getTanggal_berlaku() {
        return tanggal_berlaku;
    }

    public void setTanggal_berlaku(Date tanggal_berlaku) {
        this.tanggal_berlaku = tanggal_berlaku;
    }

    //untuk vaidasi form
    public void ValidasiForm(Entity validasi){
        NamaKabid kabidValidasi = (NamaKabid)validasi;
        
        if(kabidValidasi.getNama_kabid().equals("") || kabidValidasi.getNama_kabid() == null){
            kabidValidasi.setValidNamaKabid("Nama Kabid Masih Kosong !!");
            kabidValidasi.setValidasiError(true);
        }
        
        if(kabidValidasi.getNip().equals("") || kabidValidasi.getNip() == null){
            kabidValidasi.setValidNip("NIP Kabid Masih Kosong !!");
            kabidValidasi.setValidasiError(true);
        }
        
        if(kabidValidasi.getNip().length() <= 17){
            kabidValidasi.setValidNip("NIP Harus 18 Digit");
            kabidValidasi.setValidasiError(true);
        }
        
        if(kabidValidasi.getTanggal_berlaku() == null){
            kabidValidasi.setValidTglBerlaku("Tanggal Berlaku Masih Kosong !!");
            kabidValidasi.setValidasiError(true);
        }
    }
}
