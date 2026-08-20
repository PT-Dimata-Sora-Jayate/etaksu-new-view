/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.dimata.wpupload.form.webServices;

import com.dimata.qdep.form.FRMHandler;
import com.dimata.qdep.form.FRMQueryString;
import com.dimata.qdep.form.I_FRMInterface;
import com.dimata.qdep.form.I_FRMType;
import com.dimata.wpupload.entity.esptpd.ESPTPD;
import java.text.DateFormat;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import javax.servlet.http.HttpServletRequest;

/**
 *
 * @author Ardiadi
 */
public class FrmESPTPD extends FRMHandler implements I_FRMInterface, I_FRMType {
  private ESPTPD entESPTPD;
  public static final String FRM_NAME_ESPTPD = "FRM_NAME_ESPTPD";
  public static final int FRM_FIELD_E_NPWPD = 0;
  public static final int FRM_FIELD_E_TGL_INPUT = 1;
  public static final int FRM_FIELD_E_MASA_PAJAK = 2;
  public static final int FRM_FIELD_E_TAHUN_PAJAK = 3;
  public static final int FRM_FIELD_E_TGL_REKAM = 4;
  public static final int FRM_FIELD_E_NIP_REKAM = 5;
  public static final int FRM_FIELD_E_ID_REKAM = 6;
  public static final int FRM_FIELD_E_TGL_UBAH = 7;
  public static final int FRM_FIELD_E_NIP_UBAH = 8;
  public static final int FRM_FIELD_E_ID_UBAH = 9;
  public static final int FRM_FIELD_E_JUMLAM_OMZET = 10;
  public static final int FRM_FIELD_E_TARIF = 11;
  public static final int FRM_FIELD_E_JUMLAH_PAJAK = 12;
  public static final int FRM_FIELD_E_SERVICE_TAX = 13;
  public static final int FRM_FIELD_E_DENDA = 14;
  public static final int FRM_FIELD_E_PENGURANGAN = 15;
  public static final int FRM_FIELD_E_HARUS_DIBAYAR = 16;
  public static final int FRM_FIELD_E_KETERANGAN = 17;
  public static final int FRM_FIELD_E_KODE_PAJAK = 18;
  public static final int FRM_FIELD_E_NO_REKENING = 19;
  public static final int FRM_FIELD_E_NO_SUBREKENING = 20;
  public static final int FRM_FIELD_E_KODE_LOKASI = 21;
  public static final int FRM_FIELD_E_NO_SPTPD = 22;
  public static final int FRM_FIELD_E_NO_SSPD = 23;
  public static final int FRM_FIELD_E_JUMLAM_SERVICE = 24;
  public static final int FRM_FIELD_STATUS_LAPOR = 25;
  public static final int FRM_FIELD_STATUS_DOC = 26;
  public static final int FRM_FIELD_ID_NAMA_BADAN = 27;
  public static final int FRM_FIELD_TYPE_LAPORAN = 28;
  //from official
  public static final int FRM_FIELD_TOTAL_PIUTANG = 29;
  public static final int FRM_FIELD_E_JUMLAM_ANGSURAN = 30;
  public static final int FRM_FIELD_E_FRMANGSUR = 30;
  public static final int FRM_FIELD_JATUH_TEMPO = 32;
   public static final int FRM_FIELD_TYPE_PAJAK = 33;
//add 311019 2017.132
public static final int FRM_FIELD_NO_SKPD = 34;
public static final int FRM_FIELD_OID_ABT_KODE =35;

public static String[] fieldNames = {
    "FRM_FIELD_E_NPWPD",//1
    "FRM_FIELD_E_TGL_INPUT",//2
    "FRM_FIELD_E_MASA_PAJAK",//3
    "FRM_FIELD_E_TAHUN_PAJAK",//4
    "FRM_FIELD_E_TGL_REKAM",//5
    "FRM_FIELD_E_NIP_REKAM",//6
    "FRM_FIELD_E_ID_REKAM",//7
    "FRM_FIELD_E_TGL_UBAH",//8
    "FRM_FIELD_E_NIP_UBAH",//9
    "FRM_FIELD_E_ID_UBAH",//10
    "FRM_FIELD_E_JUMLAM_OMZET",//11
    "FRM_FIELD_E_TARIF",//12
    "FRM_FIELD_E_JUMLAH_PAJAK",//13
    "FRM_FIELD_E_SERVICE_TAX",//14
    "FRM_FIELD_E_DENDA",//15
    "FRM_FIELD_E_PENGURANGAN",//16
    "FRM_FIELD_E_HARUS_DIBAYAR",//17
    "FRM_FIELD_E_KETERANGAN",//18
    "FRM_FIELD_E_KODE_PAJAK",//19
    "FRM_FIELD_E_NO_REKENING",//20
    "FRM_FIELD_E_NO_SUBREKENING",//21
    "FRM_FIELD_E_KODE_LOKASI",//22
    "FRM_FIELD_E_NO_SPTPD",//23
    "FRM_FIELD_E_NO_SSPD",//24
    "FRM_FIELD_E_JUMLAM_SERVICE",//25
    "FRM_FIELD_STATUS_LAPOR",//26
    "FRM_FIELD_STATUS_DOC",//27
    "FRM_FIELD_ID_NAMA_BADAN",//28
    "FRM_FIELD_TYPE_LAPORAN",//29
    //official from
    "TOTAL_PIUTANG",//30
    "JUMLAM_ANGSURAN",//31
    "FRMANGSUR",//32
    "JATUH_TEMPO",//33
    "tp-pajak",//34
    //add 311019 2017.132
    "NO_SKPD",//35
    "OID_ABT_KODE"//36
};

public static int[] fieldTypes = {
    TYPE_STRING,//1
    TYPE_DATE,//2
    TYPE_STRING,//3
    TYPE_STRING,//4
    TYPE_DATE,//5
    TYPE_STRING,//6
    TYPE_STRING,//7
    TYPE_DATE,//8
    TYPE_STRING,//9
    TYPE_STRING,//10
    TYPE_STRING,//11
    TYPE_FLOAT,//12
    TYPE_FLOAT,//13
    TYPE_FLOAT,//14
    TYPE_FLOAT,//15
    TYPE_FLOAT,//16
    TYPE_FLOAT,//17
    TYPE_STRING,//18
    TYPE_STRING,//19
    TYPE_STRING,//20
    TYPE_STRING,//21
    TYPE_STRING,//22
    TYPE_STRING,//23
    TYPE_STRING,//24
    TYPE_FLOAT,//25
    TYPE_INT,//26
    TYPE_INT,//27
    TYPE_LONG,//28
    TYPE_INT,//29
    //official from
    TYPE_FLOAT,//30
    TYPE_INT,//31
    TYPE_FLOAT,//32
    TYPE_DATE,//33
    TYPE_INT,//34
   //add 311019 2017.132
    TYPE_STRING,//35
    TYPE_LONG//36
};

public FrmESPTPD() {
}

public FrmESPTPD(ESPTPD entESPTPD) {
this.entESPTPD = entESPTPD;
}

public FrmESPTPD(HttpServletRequest request, ESPTPD entESPTPD) {
super(new FrmESPTPD(entESPTPD), request);
this.entESPTPD = entESPTPD;
}

public String getFormName() {
return FRM_NAME_ESPTPD;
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

public ESPTPD getEntityObject() {
return entESPTPD;
}

public void requestEntityObject(ESPTPD entESPTPD,int jmlhangsur,HttpServletRequest request,long oid, String noSkpd) {
try {
    this.requestParam();
    if (jmlhangsur!=0) {
        if(oid != 0){
            entESPTPD.seteOid(oid);
        }
        entESPTPD.setENPWPD(getString(FRM_FIELD_E_NPWPD));
        entESPTPD.setETglInput(getDate(FRM_FIELD_E_TGL_INPUT));
        entESPTPD.setEMasaPajak(request.getParameter("FRM_BULAN_ANGSUR"+jmlhangsur));
        entESPTPD.setETahunPajak(request.getParameter("FRM_TAHUN_ANGSUR"+jmlhangsur));
        entESPTPD.setETglRekam(getDate(FRM_FIELD_E_TGL_REKAM));
        entESPTPD.setENIPRekam(getString(FRM_FIELD_E_NIP_REKAM));
        entESPTPD.setEIdRekam(getString(FRM_FIELD_E_ID_REKAM));
        entESPTPD.setETglUbah(getDate(FRM_FIELD_E_TGL_UBAH));
        entESPTPD.setENIPUbah(getString(FRM_FIELD_E_NIP_UBAH));
        entESPTPD.setEIDUbah(getString(FRM_FIELD_E_ID_UBAH));
        entESPTPD.setEJumlahOmzet(getString(FRM_FIELD_E_JUMLAM_OMZET));//rubah
        entESPTPD.setETarif(getFloat(FRM_FIELD_E_TARIF));
        String jumlahPajak= request.getParameter("JUMLAM_ANGSURAN"+jmlhangsur);
        entESPTPD.setEJumlahPajak(Double.parseDouble(jumlahPajak));
        String serviceTax= getString(FRM_FIELD_E_SERVICE_TAX);
        entESPTPD.setEServiceTax(Double.parseDouble(serviceTax));
        entESPTPD.setEDenda(getFloat(FRM_FIELD_E_DENDA));
        entESPTPD.setEPengurangan(getFloat(FRM_FIELD_E_PENGURANGAN));
        String harusBayar = jumlahPajak;
        entESPTPD.setEHarusBayar(Double.parseDouble(harusBayar));
        entESPTPD.setEKeterangan(getString(FRM_FIELD_E_KETERANGAN));
        entESPTPD.setEKodePajak(getString(FRM_FIELD_E_KODE_PAJAK));
        entESPTPD.setENoRekening(getString(FRM_FIELD_E_NO_REKENING));
        entESPTPD.setENoSubrekening(getString(FRM_FIELD_E_NO_SUBREKENING));
        entESPTPD.setEKodeLokasi(getString(FRM_FIELD_E_KODE_LOKASI));
        entESPTPD.setENoSPTPD(getString(FRM_FIELD_E_NO_SPTPD));
        entESPTPD.setENoSSPD(getString(FRM_FIELD_E_NO_SSPD));
        entESPTPD.seteJumlahService(getDouble(FRM_FIELD_E_JUMLAM_SERVICE));
        entESPTPD.setStatusLapor(getInt(FRM_FIELD_STATUS_LAPOR));
        entESPTPD.setStatusDoc(1);
        entESPTPD.setIdNamaBadan(getLong(FRM_FIELD_ID_NAMA_BADAN));
        entESPTPD.setTypeLaporan(getInt(FRM_FIELD_TYPE_LAPORAN));
        //parse date
        DateFormat format = new SimpleDateFormat("dd/MM/yyyy");
        String  date_range = FRMQueryString.requestString(request,"jatuh_tempo");
        Date dtStart = format.parse(date_range);
        entESPTPD.setJatuh_tempo(dtStart);
        entESPTPD.setTypePajak(getInt(FRM_FIELD_TYPE_PAJAK));
        entESPTPD.seteNoSktpd(noSkpd);
    }else{
        if(oid != 0){
            entESPTPD.seteOid(oid);
        }
        entESPTPD.setTypePajak(getInt(FRM_FIELD_TYPE_PAJAK));
        int type_pelaporan = getInt(FRM_FIELD_TYPE_PAJAK);
        String back_name = "";
        String jumlahPajak="0";
        String serviceTax="0";
        String harusBayar="0";
        String Omset= getString(FRM_FIELD_E_JUMLAM_OMZET);
        if(type_pelaporan == 2){//abt
            entESPTPD.setETarif(Double.valueOf(FRMQueryString.requestString(request,"FRM_FIELD_E_TARIF_ABT")));//getFloat(FRM_FIELD_E_TARIF));
            jumlahPajak= FRMQueryString.requestString(request,"FRM_FIELD_E_JUMLAH_PAJAK_ABT");//getString(FRM_FIELD_E_JUMLAH_PAJAK);//
            serviceTax= FRMQueryString.requestString(request,"FRM_FIELD_E_SERVICE_TAX_ABT");//getString(FRM_FIELD_E_SERVICE_TAX);
            harusBayar= FRMQueryString.requestString(request,"FRM_FIELD_E_HARUS_DIBAYAR_ABT");//getString(FRM_FIELD_E_HARUS_DIBAYAR);
        }else if(type_pelaporan == 4){//reklame
            harusBayar= FRMQueryString.requestString(request,"Jmlh_Bayar_reklame");//getString(FRM_FIELD_E_HARUS_DIBAYAR);
        }else{
            entESPTPD.setETarif(getFloat(FRM_FIELD_E_TARIF));
            jumlahPajak= getString(FRM_FIELD_E_JUMLAH_PAJAK);//
            serviceTax= getString(FRM_FIELD_E_SERVICE_TAX);
            harusBayar= getString(FRM_FIELD_E_HARUS_DIBAYAR);
        }
        
        entESPTPD.setENPWPD(getString(FRM_FIELD_E_NPWPD));
        entESPTPD.setETglInput(getDate(FRM_FIELD_E_TGL_INPUT));
        entESPTPD.setEMasaPajak(getString(FRM_FIELD_E_MASA_PAJAK));
        entESPTPD.setETahunPajak(getString(FRM_FIELD_E_TAHUN_PAJAK));
        entESPTPD.setETglRekam(getDate(FRM_FIELD_E_TGL_REKAM));
        entESPTPD.setENIPRekam(getString(FRM_FIELD_E_NIP_REKAM));
        entESPTPD.setEIdRekam(getString(FRM_FIELD_E_ID_REKAM));
        entESPTPD.setETglUbah(getDate(FRM_FIELD_E_TGL_UBAH));
        entESPTPD.setENIPUbah(getString(FRM_FIELD_E_NIP_UBAH));
        entESPTPD.setEIDUbah(getString(FRM_FIELD_E_ID_UBAH));
        entESPTPD.setEJumlahOmzet(getString(FRM_FIELD_E_JUMLAM_OMZET));//rubah
//        entESPTPD.setETarif(getFloat(FRM_FIELD_E_TARIF));
//        String jumlahPajak= getString(FRM_FIELD_E_JUMLAH_PAJAK);//
        entESPTPD.setEJumlahPajak(Double.parseDouble(jumlahPajak));
//        String serviceTax= getString(FRM_FIELD_E_SERVICE_TAX);
        entESPTPD.setEServiceTax(Double.parseDouble(serviceTax));
        entESPTPD.setEDenda(getFloat(FRM_FIELD_E_DENDA));
        entESPTPD.setEPengurangan(getFloat(FRM_FIELD_E_PENGURANGAN));
//        String harusBayar= FRMQueryString.requestString(request,"FRM_FIELD_E_HARUS_DIBAYAR");//getString(FRM_FIELD_E_HARUS_DIBAYAR);
        entESPTPD.setEHarusBayar(Double.parseDouble(harusBayar));
        entESPTPD.setEKeterangan(getString(FRM_FIELD_E_KETERANGAN));
        entESPTPD.setEKodePajak(getString(FRM_FIELD_E_KODE_PAJAK));
        entESPTPD.setENoRekening(getString(FRM_FIELD_E_NO_REKENING));
        entESPTPD.setENoSubrekening(getString(FRM_FIELD_E_NO_SUBREKENING));
        entESPTPD.setEKodeLokasi(getString(FRM_FIELD_E_KODE_LOKASI));
        entESPTPD.setENoSPTPD(getString(FRM_FIELD_E_NO_SPTPD));
        entESPTPD.setENoSSPD(getString(FRM_FIELD_E_NO_SSPD));
        entESPTPD.seteJumlahService(getDouble(FRM_FIELD_E_JUMLAM_SERVICE));
        entESPTPD.setStatusLapor(getInt(FRM_FIELD_STATUS_LAPOR));
        entESPTPD.setStatusDoc(1);
        entESPTPD.setIdNamaBadan(getLong(FRM_FIELD_ID_NAMA_BADAN));
        entESPTPD.setTypeLaporan(getInt(FRM_FIELD_TYPE_LAPORAN));
        //parse date 
        DateFormat format = new SimpleDateFormat("dd/MM/yyyy");
        String  date_range = FRMQueryString.requestString(request,"jatuh_tempo");
        Date dtStart = format.parse(date_range);
        entESPTPD.setJatuh_tempo(dtStart);
        entESPTPD.seteNoSktpd(noSkpd);
        entESPTPD.seteKodeAbt(getInt(FRM_FIELD_OID_ABT_KODE));
    }
} catch (Exception e) {
System.out.println("Error on requestEntityObject : " + e.toString());
}
}

}
