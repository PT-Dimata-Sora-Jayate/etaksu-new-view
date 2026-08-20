/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.dimata.wpupload.form.wpnamabadan;

import com.dimata.qdep.form.FRMHandler;
import com.dimata.qdep.form.I_FRMInterface;
import com.dimata.qdep.form.I_FRMType;
import com.dimata.wpupload.entity.wpnamabadan.NamaBadan;
import com.dimata.wpupload.form.wpuser.FrmAppUserWP;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import javax.servlet.http.HttpServletRequest;

/**
 *
 * @author Ardiadi
 */
public class FrmNamaBadan extends FRMHandler implements I_FRMInterface, I_FRMType {
  private NamaBadan entNamaBadan;
  public static final String FRM_NAME_NAMABADAN = "FRM_NAME_NAMABADAN";
  public static final int FRM_FIELD_NPWPD = 0;
  public static final int FRM_FIELD_NAMA = 1;
  public static final int FRM_FIELD_ALAMAT = 2;
  public static final int FRM_FIELD_RT = 3;
  public static final int FRM_FIELD_RW = 4;
  public static final int FRM_FIELD_KELURAHAN = 5;
  public static final int FRM_FIELD_KECAMATAN = 6;
  public static final int FRM_FIELD_KABUPATEN = 7;
  public static final int FRM_FIELD_NAMA_BADAN = 8;
  public static final int FRM_FIELD_JENIS_USAHA = 9;
  public static final int FRM_FIELD_ALAMAT_USAHA = 10;
  public static final int FRM_FIELD_KODE_JENIS_USAHA = 11;
  public static final int FRM_FIELD_KODE_JENIS_WP = 12;
  public static final int FRM_FIELD_SUBJENIS_WP = 13;
  public static final int FRM_FIELD_KD_LOKASI = 14;
  public static final int FRM_FIELD_TARIF = 15;
  public static final int FRM_FIELD_BADAN_ID = 16;
  public static final int FRM_FIELD_PARENT_ID = 17;
  public static final int FRM_FIELD_TAHUN_DAFTAR = 18;
  public static final int FRM_FIELD_NO_IJIN = 19;
  public static final int FRM_FIELD_TAHUN_BEROPERASI = 20;
  public static final int FRM_FIELD_STATUS_USAHA = 21;
  public static final int FRM_FIELD_KETERANGAN = 22;
  public static final int FRM_FIELD_NO_IDENTITAS = 23;
  public static final int FRM_FIELD_NO_TELEPON = 24;
  public static final int FRM_FIELD_EMAIL = 25;
  public static final int FRM_CREATE_DATE = 26;
  public static final int FRM_FIELD_ABT_JENIS = 27;
  public static final int FRM_FIELD_REG_STATUS = 28;
  
  //add 2017132
  public static final int FRM_FIELD_BANJAR = 29;
  public static final int FRM_FIELD_TMT = 30;
  public static final int FRM_FIELD_JABATAN = 31;
  

public static String[] fieldNames = {
    "FRM_FIELD_NPWPD",
    "FRM_FIELD_NAMA",
    "FRM_FIELD_ALAMAT",
    "FRM_FIELD_RT",
    "FRM_FIELD_RW",
    "FRM_FIELD_KELURAHAN",
    "FRM_FIELD_KECAMATAN",
    "FRM_FIELD_KABUPATEN",
    "FRM_FIELD_NAMA_BADAN",
    "FRM_FIELD_JENIS_USAHA",
    "FRM_FIELD_ALAMAT_USAHA",//10
    "FRM_FIELD_KODE_JENIS_USAHA",
    "FRM_FIELD_KODE_JENIS_WP",
    "FRM_FIELD_SUBJENIS_WP",
    "FRM_FIELD_KD_LOKASI",
    "FRM_FIELD_TARIF",
    "FRM_FIELD_BADAN_ID",
    "FRM_FIELD_PARENT_ID",
    "FRM_FIELD_TAHUN_DAFTAR",
    "FRM_FIELD_NO_IJIN",
    "FRM_FIELD_TAHUN_BEROPERASI",//20
    "FRM_FIELD_STATUS_USAHA",
    "FRM_FIELD_KETERANGAN",
    "FRM_FIELD_NO_IDENTITAS",
    "FRM_FIELD_NO_TELEPON",
    "FRM_FIELD_EMAIL",
    "CREATE_DATE",
    "FRM_FIELD_ABT_JENIS",
    "FRM_FIELD_REG_STATUS",
    //add 2017132
    "FRM_FIELD_BANJAR",
    "FRM_FIELD_TMT",
    "FRM_FIELD_JABATAN"
};

public static int[] fieldTypes = {
    TYPE_STRING,
    TYPE_STRING,
    TYPE_STRING,
    TYPE_STRING,
    TYPE_STRING,
    TYPE_STRING,
    TYPE_STRING,
    TYPE_STRING,
    TYPE_STRING,
    TYPE_STRING,
    TYPE_STRING,
    TYPE_STRING,
    TYPE_STRING,
    TYPE_STRING,
    TYPE_STRING,
    TYPE_FLOAT,
    TYPE_LONG,
    TYPE_LONG,
    TYPE_STRING,
    TYPE_STRING,
    TYPE_STRING,
    TYPE_INT,
    TYPE_STRING,
    TYPE_STRING,
    TYPE_STRING,
    TYPE_STRING,
    TYPE_STRING,
    TYPE_LONG,
    TYPE_INT,
    //add 2017132
    TYPE_STRING,
    TYPE_STRING,
    TYPE_STRING
};

public FrmNamaBadan() {
}

public FrmNamaBadan(NamaBadan entNamaBadan) {
this.entNamaBadan = entNamaBadan;
}

public FrmNamaBadan(HttpServletRequest request, NamaBadan entNamaBadan) {
super(new FrmNamaBadan(entNamaBadan), request);
this.entNamaBadan = entNamaBadan;
}

public String getFormName() {
return FRM_NAME_NAMABADAN;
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

public NamaBadan getEntityObject() {
return entNamaBadan;
}

public void requestEntityObject(NamaBadan entNamaBadan) {
try {
this.requestParam();
    DateFormat format = new SimpleDateFormat("yyyy-MM-dd");
    entNamaBadan.setNbNPWPD(getString(FRM_FIELD_NPWPD));
    entNamaBadan.setNbNama(getString(FRM_FIELD_NAMA));
    entNamaBadan.setNbAlamat(getString(FRM_FIELD_ALAMAT));
    entNamaBadan.setNbRT(getString(FRM_FIELD_RT));
    entNamaBadan.setNbRW(getString(FRM_FIELD_RW));
    entNamaBadan.setNbKelurahan(getString(FRM_FIELD_KELURAHAN));
    entNamaBadan.setNbKecamatan(getString(FRM_FIELD_KECAMATAN));
    entNamaBadan.setNbKabupaten(getString(FRM_FIELD_KABUPATEN));
    entNamaBadan.setNbNamaBadan(getString(FRM_FIELD_NAMA_BADAN));
    entNamaBadan.setNbJenisUsaha(getString(FRM_FIELD_JENIS_USAHA));
    entNamaBadan.setNbAlamatUsaha(getString(FRM_FIELD_ALAMAT_USAHA));
    entNamaBadan.setNbKDJenisUsaha(getString(FRM_FIELD_JENIS_USAHA));//(getString(FRM_FIELD_KODE_JENIS_USAHA));
    entNamaBadan.setNbKDJenisWP(getString(FRM_FIELD_KODE_JENIS_WP));
    entNamaBadan.setNbSubjenisWP(getString(FRM_FIELD_SUBJENIS_WP));
    entNamaBadan.setNbKDLokasi(getString(FRM_FIELD_KD_LOKASI));
    entNamaBadan.setNbTarif(getDouble(FRM_FIELD_TARIF));
    entNamaBadan.setParentId(getLong(FRM_FIELD_PARENT_ID));
    //entNamaBadan.setTahunDaftar(getString(FRM_FIELD_TAHUN_DAFTAR));
    entNamaBadan.setNoIjin(getString(FRM_FIELD_NO_IJIN));
    entNamaBadan.setTahunBeroperasi(getString(FRM_FIELD_TAHUN_BEROPERASI));
    entNamaBadan.setStatusUsaha(getInt(FRM_FIELD_STATUS_USAHA));
    entNamaBadan.setKeterangan(getString(FRM_FIELD_KETERANGAN));
    entNamaBadan.setNoIdentitas(getString(FRM_FIELD_NO_IDENTITAS));
    entNamaBadan.setnNoTelepon(getString(FRM_FIELD_NO_TELEPON));
    entNamaBadan.setNemail(getString(FRM_FIELD_EMAIL));
    
    entNamaBadan.setAbtJenisId(getLong(FRM_FIELD_ABT_JENIS));
    entNamaBadan.setRegStatus(getInt(FRM_FIELD_REG_STATUS));
    
    //add 2017132
    entNamaBadan.setBanjar(getString(FRM_FIELD_BANJAR));
    
    
    String TMT = String.valueOf(getString(FRM_FIELD_TMT));
   
    //Date dateTMT = format.parse(TMT);
    entNamaBadan.setTmt(TMT);
    
    String createDate = String.valueOf(getString(FRM_CREATE_DATE));
    Date createDate1 = format.parse(createDate);
    entNamaBadan.setCreateDate(createDate1);
    
    entNamaBadan.setJabatan(getString(FRM_FIELD_JABATAN));
} catch (Exception e) {
System.out.println("Error on requestEntityObject : " + e.toString());
}
}
}
