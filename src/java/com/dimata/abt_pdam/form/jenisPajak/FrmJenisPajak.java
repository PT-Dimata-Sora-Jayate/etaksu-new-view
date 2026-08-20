package com.dimata.abt_pdam.form.jenisPajak;

import com.dimata.abt_pdam.entity.jenisPajak.JenisPajak;
import com.dimata.qdep.form.FRMHandler;
import com.dimata.qdep.form.I_FRMInterface;
import com.dimata.qdep.form.I_FRMType;
import javax.servlet.http.HttpServletRequest;

public class FrmJenisPajak extends FRMHandler implements I_FRMInterface, I_FRMType {
  private JenisPajak entJenisPajak;
  public static final String FRM_NAME_JENIS_PAJAK = "FRM_NAME_JENIS_PAJAK";
  public static final int FRM_FIELD_OID_JENIS = 0;
  public static final int FRM_FIELD_KODE = 1;
  public static final int FRM_FIELD_NAMA = 2;
  public static final int FRM_FIELD_NOMER = 3;
  public static final int FRM_FIELD_NO_REK = 4;


public static String[] fieldNames = {
    "FRM_FIELD_OID_JENIS",
    "FRM_FIELD_KODE",
    "FRM_FIELD_NAMA",
    "FRM_FIELD_NOMER",
    "FRM_FIELD_REKENING"
};

public static int[] fieldTypes = {
    TYPE_LONG,
    TYPE_STRING,
    TYPE_STRING,
    TYPE_STRING,
    TYPE_STRING
    
};

public FrmJenisPajak() {
}

public FrmJenisPajak(JenisPajak entJenisPajak) {
this.entJenisPajak = entJenisPajak;
}

public FrmJenisPajak(HttpServletRequest request, JenisPajak entJenisPajak) {
super(new FrmJenisPajak(entJenisPajak), request);
this.entJenisPajak = entJenisPajak;
}

public String getFormName() {
return FRM_NAME_JENIS_PAJAK;
}

public int[] getFieldTypes() {
return fieldTypes;
}

public String[] getFieldNames() {
return fieldNames;
}

public int getFieldSize() {
return fieldNames.length;
}

public JenisPajak getEntityObject() {
return entJenisPajak;
}

public void requestEntityObject(JenisPajak entJenisPajak) {
try {
this.requestParam();
    entJenisPajak.setOid_jenis(getLong(FRM_FIELD_OID_JENIS));
    entJenisPajak.setKode(getString(FRM_FIELD_KODE));
    entJenisPajak.setNama(getString(FRM_FIELD_NAMA));
    entJenisPajak.setNomor(getString(FRM_FIELD_NOMER));
    entJenisPajak.setNoRek(getString(FRM_FIELD_NO_REK));
} catch (Exception e) {
System.out.println("Error on requestEntityObject : " + e.toString());
}
}

}