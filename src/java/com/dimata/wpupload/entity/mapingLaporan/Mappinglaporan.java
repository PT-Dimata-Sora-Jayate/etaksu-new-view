package com.dimata.wpupload.entity.mapingLaporan;


import com.dimata.qdep.entity.Entity;

public class Mappinglaporan extends Entity {

    private long mapping_oid_laporan = 0;
    private long oid_pajak = 0;
    private long oid_ketetapan = 0;
    private long oid_laporan = 0;

    public long getMapping_oid_laporan() {
        return mapping_oid_laporan;
    }

    public void setMapping_oid_laporan(long mapping_oid_laporan) {
        this.mapping_oid_laporan = mapping_oid_laporan;
    }

    public long getOid_pajak() {
        return oid_pajak;
    }

    public void setOid_pajak(long oid_pajak) {
        this.oid_pajak = oid_pajak;
    }

    public long getOid_ketetapan() {
        return oid_ketetapan;
    }

    public void setOid_ketetapan(long oid_ketetapan) {
        this.oid_ketetapan = oid_ketetapan;
    }

    public long getOid_laporan() {
        return oid_laporan;
    }

    public void setOid_laporan(long oid_laporan) {
        this.oid_laporan = oid_laporan;
    }

}
