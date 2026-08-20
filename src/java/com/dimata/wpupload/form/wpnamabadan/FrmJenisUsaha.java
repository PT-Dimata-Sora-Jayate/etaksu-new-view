/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.dimata.wpupload.form.wpnamabadan;

import com.dimata.qdep.form.FRMHandler;
import com.dimata.qdep.form.I_FRMInterface;
import com.dimata.qdep.form.I_FRMType;
import com.dimata.wpupload.entity.wpnamabadan.JenisUsaha;
import com.dimata.wpupload.entity.wpnamabadan.NamaBadan;
import com.dimata.wpupload.form.wpuser.FrmAppUserWP;
import javax.servlet.http.HttpServletRequest;

/**
 *
 * @author Ardiadi
 */
public class FrmJenisUsaha extends FRMHandler implements I_FRMInterface, I_FRMType {
  private JenisUsaha entJenisUsaha;
  public static final String FRM_JENIS_USAHA= "FRM_JENIS_USAHA";
  public static final int FRM_FIELD_NOMOR = 0;
  public static final int FRM_FIELD_KODE= 1;
  public static final int FRM_FIELD_NAMA = 2;
  public static final int FRM_FIELD_PAJAK_ID = 3;
  public static final int FRM_FIELD_REKENING = 4;


public static String[] fieldNames = {
    "FRM_FIELD_NOMOR",
    "FRM_FIELD_KODE",
    "FRM_FIELD_NAMA",
    "FRM_FIELD_PAJAK_ID",
    "FRM_FIELD_REKENING"
};

public static int[] fieldTypes = {
    TYPE_INT,
    TYPE_STRING,
    TYPE_STRING,
    TYPE_STRING,
    TYPE_STRING
};

public FrmJenisUsaha() {
}

public FrmJenisUsaha(JenisUsaha entJenisUsaha) {
this.entJenisUsaha = entJenisUsaha;
}

public FrmJenisUsaha(HttpServletRequest request, JenisUsaha entJenisUsaha) {
super(new FrmJenisUsaha(entJenisUsaha), request);
this.entJenisUsaha = entJenisUsaha;
}

public String getFormName() {
return FRM_JENIS_USAHA;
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

public JenisUsaha getEntityObject() {
return entJenisUsaha;
}

public void requestEntityObject(JenisUsaha entjJenisUsaha) {
try {
this.requestParam();
    entjJenisUsaha.setNomer(getInt(FRM_FIELD_NOMOR));
    entjJenisUsaha.setKode(getString(FRM_FIELD_KODE));
    entjJenisUsaha.setNama(getString(FRM_FIELD_NAMA));
    entjJenisUsaha.setJenis_pajak_id(getLong(FRM_FIELD_PAJAK_ID));
    entjJenisUsaha.setRekenig(getString(FRM_FIELD_REKENING));
} catch (Exception e) {
System.out.println("Error on requestEntityObject : " + e.toString());
}
}
}
