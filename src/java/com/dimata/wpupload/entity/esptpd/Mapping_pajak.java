package com.dimata.wpupload.entity.esptpd;


import com.dimata.abt_pdam.entity.jenisPajak.JenisPajak;
import com.dimata.abt_pdam.entity.jenisPajak.PstJenisPajak;
import com.dimata.qdep.entity.Entity;
import com.dimata.wpupload.ajax.masterData.jenisKetetapan;
import com.dimata.wpupload.entity.ketetapan.JenisKetetapan;
import com.dimata.wpupload.entity.ketetapan.PstJenisKetetapan;

public class Mapping_pajak extends Entity {

    private long mapping_id = 0;
    private long pajak_id = 0;
    private long ketetapan_id = 0;

    public long getMapping_id() {
        return mapping_id;
    }

    public void setMapping_id(long mapping_id) {
        this.mapping_id = mapping_id;
    }

    public long getPajak_id() {
        return pajak_id;
    }

    public void setPajak_id(long pajak_id) {
        this.pajak_id = pajak_id;
    }

    public long getKetetapan_id() {
        return ketetapan_id;
    }

    public void setKetetapan_id(long ketetapan_id) {
        this.ketetapan_id = ketetapan_id;
    }
    
    public String getData(Mapping_pajak mapping_pajak){
        String data = "";
        try {
            JenisPajak jnsPajak = PstJenisPajak.fetchExc(mapping_pajak.getPajak_id());
            JenisKetetapan jeKetetapan = PstJenisKetetapan.fetchExc(mapping_pajak.getKetetapan_id());
            
            data = ""+jnsPajak.getNama()+" | "+jeKetetapan.getJenisKetetapanName();
        } catch (Exception e) {
            System.out.println("Mapping_pajak -> getData ='"+e.getMessage()+"'");
        }
        return data;
    }

}
