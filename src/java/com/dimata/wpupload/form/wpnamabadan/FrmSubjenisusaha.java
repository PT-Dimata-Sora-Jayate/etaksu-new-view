package com.dimata.wpupload.form.wpnamabadan;

import com.dimata.qdep.form.FRMHandler;
import com.dimata.qdep.form.I_FRMInterface;
import com.dimata.qdep.form.I_FRMType;
import com.dimata.wpupload.entity.wpnamabadan.Subjenisusaha;
import javax.servlet.http.HttpServletRequest;

public class FrmSubjenisusaha extends FRMHandler implements I_FRMInterface, I_FRMType {
  private Subjenisusaha entSubjenisusaha;
  public static final String FRM_NAME_SUBJENISUSAHA = "FRM_NAME_SUBJENISUSAHA";
  public static final int FRM_FIELD_NOMOR = 0;
  public static final int FRM_FIELD_KD1 = 1;
  public static final int FRM_FIELD_KD2 = 2;
  public static final int FRM_FIELD_NAMA = 3;
  public static final int FRM_FIELD_TARIF = 4;
  public static final int FRM_FIELD_REKENING = 5;
  public static final int FRM_FIELD_KATEGORI_ID = 6;

public static String[] fieldNames = {
    "FRM_FIELD_NOMOR",
    "FRM_FIELD_KD1",
    "FRM_FIELD_KD2",
    "FRM_FIELD_NAMA_USAHA",
    "FRM_FIELD_TARIF",
    "FRM_FIELD_REKENING",
    "FRM_FIELD_KATEGORI_ID"
};

public static int[] fieldTypes = {
    TYPE_LONG,
    TYPE_STRING,
    TYPE_STRING,
    TYPE_STRING,
    TYPE_INT,
    TYPE_STRING,
    TYPE_LONG
};

public FrmSubjenisusaha() {
}

public FrmSubjenisusaha(Subjenisusaha entSubjenisusaha) {
this.entSubjenisusaha = entSubjenisusaha;
}

public FrmSubjenisusaha(HttpServletRequest request, Subjenisusaha entSubjenisusaha) {
super(new FrmSubjenisusaha(entSubjenisusaha), request);
this.entSubjenisusaha = entSubjenisusaha;
}

public String getFormName() {
return FRM_NAME_SUBJENISUSAHA;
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

public Subjenisusaha getEntityObject() {
return entSubjenisusaha;
}

public void requestEntityObject(Subjenisusaha entSubjenisusaha) {
try {
this.requestParam();
    entSubjenisusaha.setNomor(getLong(FRM_FIELD_NOMOR));
    entSubjenisusaha.setKd1(getString(FRM_FIELD_KD1));
    entSubjenisusaha.setKd2(getString(FRM_FIELD_KD2));
    entSubjenisusaha.setNama(getString(FRM_FIELD_NAMA));
    entSubjenisusaha.setTarif(getInt(FRM_FIELD_TARIF));
    entSubjenisusaha.setKategori_usaha(getLong(FRM_FIELD_KATEGORI_ID));
    entSubjenisusaha.setRekening(getString(FRM_FIELD_REKENING));
} catch (Exception e) {
System.out.println("Error on requestEntityObject : " + e.toString());
}
}

}