/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.dimata.webclient;

import java.util.ArrayList;

/**
 *
 * @author dimata005
 */ 
public class AppSetting {
    
    public static final int DBSVR_MYSQL = 0;
    public static final int DBSVR_POSTGRESQL = 1;
    public static final int DBSVR_SYBASE = 2;
    public static final int DBSVR_ORACLE = 3;
    public static final int DBSVR_MSSQL = 4;
    
    public static int SQL_VERSION = DBSVR_MYSQL;
    
    public static final int DISPENDA_GIANYAR = 0;
    public static final int DISPENDA_KLUNGKUNG = 1;
    public static final int DISPENDA_TABANAN = 2;
    public static final int DISPENDA_BULELENG = 3;
    
    public static String NAMA_VIEW_BADAN ="view_nama_badan";
    public static String NAMA_VIEW_ESPTPD ="view_e_sptpd";
    public static String JENIS_KETETAPAN ="jenis_ketetapan";
//    public static String NAMA_KABUPATEN ="KABUPATEN TABANAN";
    public static String NAMA_KABUPATEN ="KABUPATEN A";
    public static String NAMA_BUPATI ="BUPATI BANGLI";
    
    public static int TYPE_KOP_WPONLINE = DISPENDA_TABANAN;
    public static int LAMPIRAN_PRINT = DISPENDA_TABANAN;
    
    public static String REPORT_INSTANSI ="PEMERINTAH KABUPATEN TABANAN";
    public static String REPORT_SUB_2_REKLAME ="BADAN KEUANGAN DAERAH KABUPATEN TABANAN";
    public static String REPORT_DINAS ="BADAN KEUANGAN PENDAPATAN DAN ASET DAERAH KABUPATEN TABANAN";
    public static String REPORT_INSTANSI_ALAMAT ="Jalan Pahlawan No. 19 Telp. (0361) 811312 TABANAN";
    
    public static final int APP_TYPE_GIANYAR=0; //pak nana
    public static final int APP_IPROTAX=1; // aplikasi bangli
    public static final int APP_OPEN_PHR=3; // aplikasi nuka
    public static final int APP_PHRH=4; // aplikasi telematika tabanan
    public static final int APP_DIMATA=5; // aplikasi telematika tabanan
    
    public static int TYPE_APP_BACKOFFICE=APP_PHRH;
    public static int TYPE_APP_BACKOFFICE_AUTOMATIS=APP_DIMATA;
    public static int TYPE_APP_BACKOFFICE_ABT=APP_DIMATA;
    public static int TYPE_APP_BACKOFFICE_PARKIR=APP_DIMATA;
    public static int TYPE_APP_BACKOFFICE_REKLAME=APP_DIMATA;
    public static int TYPE_APP_BACKOFFICE_JALAN=APP_DIMATA;
    
    public static String TARIF_ABT ="504404730508748501";//get tarif on syspro  
    public static String NO_ABT_FORMULA ="504404732737464553";//get tarif on syspro  
    public static String NO_SSPD_FORMULA ="504404732669332342";//get tarif on syspro 
    public static String TGL_UPDATE_DENDA ="504404721012714166";//get tarif on syspro 
    public static String NAMA_PENGESAH ="504404721015678023"; 
    public static String KODE_VA ="504404722753148352";
    public static String NO_SPTPD_VORMULA = "504404741034746716"; 
    //formula kode skpd reklame
    public static String FORMULA_REKLAME_SKPD = "504404745376468002"; 
    public static String FORMULA_REKLAME_SKPD_DENDA = "504404745379300880"; 
    public static String FORMULA_REKLAME_SKPD_JBB = "504404745379350886"; 
    
    public static String FORMULA_REKLAME_SKPDKB = "504404778451521384"; 
    public static String FORMULA_REKLAME_SKPD_DENDAKB = "504404778451521384"; 
    public static String FORMULA_REKLAME_SKPD_JBBKB = "504404778451634207"; 
    //TYPE PAJAK
    //PHR
    public static final int TYPE_REPORT_HOTEL = 4;
    public static final int TYPE_REPORT_RESTORAN = 5;
    public static final int TYPE_REPORT_HIBURAN = 6;
    public static final int TYPE_REPORT_LAIN_LAIN = 7;
    
    public static final int TYPE_REPORT_PHR = 1;
    public static final int TYPE_REPORT_ABT = 2;
    public static final int TYPE_REPORT_PARKIR = 3;
    public static final int TYPE_REPORT_REKLAME = 4;
    public static final int TYPE_REPORT_PENERANGAN_JALAN = 5;
    public static final int TYPE_REPORT_PBB = 6;
    public static final int TYPE_REPORT_BPHTB = 7;
    
    //type laporan
    public static final int TYPE_LAPORAN_SPTPD = 0;
    public static final int TYPE_LAPORAN_SPTPDN = 4;
    public static final int TYPE_LAPORAN_SKPD = 7;
    public static final int TYPE_LAPORAN_SKPDN = 5;
    public static final int TYPE_LAPORAN_STPD = 22;
    public static final int TYPE_LAPORAN_OFFICIAL = 3;
    public static final int TYPE_LAPORAN_SKPDKB = 1;
    
    //SYSPROP API STATUS
    //PHR
    public static final String STATUS_API_HOTEL = "504404731706841379";
    public static final String STATUS_API_RESTORAN = "504404731804240609";
    public static final String STATUS_API_HIBURAN = "504404731804254206";
    
    public static final String STATUS_API_ABT = "504404731805766680";
    public static final String STATUS_API_PARKIR = "504404731809594547";
    public static final String STATUS_API_REKLAME = "504404731809613710";
    public static final String STATUS_API_PENERANGAN_JALAN = "504404731809634940";
    public static final String STATUS_API_PBB = "504404731809652774";
    public static final String STATUS_API_BPHTB = "504404731809673915";
    
    public static final int SK_PENGUKUHAN = 2001;
    public static final int SK_PENUNJUKAN = 3001;
    public static final int KARTU_PENGENALAN = 4001;
    
    public static final int DATA_FROM_API = 1;
    public static final int DATA_FROM_LOCAL = 0;
    
    //STATUS API
    public static final int INTEGRATED_API = 1;
    public static final int INTEGRATED_LOCAL = 0;
    
    //SERIAL NUMBER LENGHT 
    public static final int LENGHT_SKPD = 4;
    public static final int LENGHT_SPTPD = 5;
    public static final int LENGHT_SSPD = 5;
    
    public static final int PRINT_SSPD = 1632;
    
    //JENIS pERMOHONAN
    public static final int JNS_PERMOHONAN_BARU = 1;
    public static final int JNS_PERMOHONAN_PERPANJANG = 2;
    public static final int JNS_PERMOHONAN_TURUN = 3;
    public static final int JNS_PERMOHONAN_BELUM = 4;
    
    //type laporan reklame
    public static final int JNS_PERMOHONAN_KURANG_BAYAR = 21;
    
    public static final String MASTER_FOLDER = "phrbackoffice";
    
     public static final ArrayList<String[]> TIPE_KREDIT = new ArrayList<String[]>(){{
        add(new String[]{"Harian", "Daily"});
        add(new String[]{"Mingguan", "Weekly"});
        add(new String[]{"Bulanan", "Monthly"});
        add(new String[]{"Musiman", "Term"});
      }};
    ///***JEMBRANA***///
    /*---------------------------------------------------------------------------*/
    /* development start 
    public static String IP_BANK_BPD ="http://192.168.201.78:89/index.asmx";
    
    public static String USERNAME_PBB ="PBB_JEMBRANA";
    public static String PWD_PBB ="123456";
    public static String INSTANSI_PBB ="PBB_JEMBRANA";
    public static String PBB_LOCATION_FILE ="C:\\Dimata\\File";
    public static String PBB_FILE_ZIP_NAME ="PBB_JEMBRANA.zip";
    
    public static String USERNAME_PHR ="PHR_BANGLI";
    public static String PWD_PHR ="123456";
    public static String INSTANSI_PHR ="PHR_BANGLI";
    public static String PHR_LOCATION_FILE ="C:\\Dimata\\File";
    public static String PHR_FILE_ZIP_NAME ="PHR_BANGLI.zip";
    
    public static String USERNAME_BPHTB ="BPHTB_JEMBRANA";
    public static String PWD_BPHTB ="123456";
    public static String INSTANSI_BPHTB ="BPHTB_JEMBRANA";
	public static String BPHTB_LOCATION_FILE ="C:\\Dimata\\File";
    public static String BPHTB_FILE_ZIP_NAME ="BPHTB_JEMBRANA.zip";
    
    public static String USERNAME_RETRIBUSI ="RETRIBUSI_BANGLI";
    public static String PWD_RETRIBUSI ="123456";
    public static String INSTANSI_RETRIBUSI ="RETRIBUSI_BANGLI";
    
    public static String WP_UPLOAD_LOCATION_FILE ="C:\\Dimata\\wpupload";
    
     development end*/
    
    /* development start
    public static String IP_BANK_BPD ="http://192.168.201.78:89/index.asmx";
    
    public static String USERNAME_PBB ="PBB_GIANYAR";
    public static String PWD_PBB ="123456";
    public static String INSTANSI_PBB ="PBB_GIANYAR";
    public static String PBB_LOCATION_FILE ="C:\\Dimata\\File_OpenPHR";
    public static String PBB_FILE_ZIP_NAME ="PBB_GIANYAR.zip";
    
    public static String USERNAME_PHR ="PHR_GIANYAR";
    public static String PWD_PHR ="gianyar123";
    public static String INSTANSI_PHR ="PHR_GIANYAR";
    public static String PHR_LOCATION_FILE ="C:\\Dimata\\File_OpenPHR";
    public static String PHR_FILE_ZIP_NAME ="PHR_GIANYAR.zip";
    
    public static String USERNAME_BPHTB ="BPHTB_GIANYAR";
    public static String PWD_BPHTB ="123456";
    public static String INSTANSI_BPHTB ="BPHTB_GIANYAR";
    
    public static String USERNAME_RETRIBUSI ="RETRIBUSI_GIANYAR";
    public static String PWD_RETRIBUSI ="123456";
    public static String INSTANSI_RETRIBUSI ="RETRIBUSI_GIANYAR";
    
    public static String WP_UPLOAD_LOCATION_FILE ="C:\\Dimata\\wpupload";
    
    development end*/
    
    /*produksi start 
     
    public static String IP_BANK_BPD ="http://192.168.202.166:99/index.asmx";
    
    public static String USERNAME_PBB ="PBB_GIANYAR";
    public static String PWD_PBB ="gyrpbb2014*";
    public static String INSTANSI_PBB ="PBB_GIANYAR";
    public static String PBB_LOCATION_FILE ="C:\\payment\\file";
    public static String PBB_FILE_ZIP_NAME ="PBB_GIANYAR.zip";
    
    public static String USERNAME_PHR ="PHR_GIANYAR";
    public static String PWD_PHR ="Gianyar0264825";
    public static String INSTANSI_PHR ="PHR_GIANYAR";
    public static String PHR_LOCATION_FILE ="C:\\payment\\file";
    public static String PHR_FILE_ZIP_NAME ="PHR_GIANYAR.zip";
    
    public static String USERNAME_BPHTB ="BPHTB_GIANYAR";
    public static String PWD_BPHTB ="Gianyar0264825";
    public static String INSTANSI_BPHTB ="BPHTB_GIANYAR";
    
    public static String USERNAME_RETRIBUSI ="RETRIBUSI_GIANYAR";
    public static String PWD_RETRIBUSI ="Gianyar0264825";
    public static String INSTANSI_RETRIBUSI ="RETRIBUSI_GIANYAR";
    
    
    public static String WP_UPLOAD_LOCATION_FILE ="C:\\Dimata\\wpupload";
    produksi end*/
    
    
    
    ///***BANGLI***///
    /*---------------------------------------------------------------------------*/
    /* development start */
//    public static String IP_BANK_BPD ="http://192.168.201.78:89/index.asmx";
//    
//    public static String USERNAME_PBB ="PBB_BANGLI";
//    public static String PWD_PBB ="123456";
//    public static String INSTANSI_PBB ="PBB_BANGLI";
//    public static String PBB_LOCATION_FILE ="C:\\Dimata\\File";
//    public static String PBB_FILE_ZIP_NAME ="PBB_BANGLI.zip";
//    
//    public static String USERNAME_PHR ="PHR_BANGLI";
//    public static String PWD_PHR ="123456";
//    public static String INSTANSI_PHR ="PHR_BANGLI";
//    public static String PHR_LOCATION_FILE ="C:\\Dimata\\File";
//    public static String PHR_FILE_ZIP_NAME ="PHR_BANGLI.zip";
//    
//    public static String USERNAME_BPHTB ="BPHTB_BANGLI";
//    public static String PWD_BPHTB ="123456";
//    public static String INSTANSI_BPHTB ="BPHTB_BANGLI";
//    
//    public static String USERNAME_RETRIBUSI ="RETRIBUSI_BANGLI";
//    public static String PWD_RETRIBUSI ="123456";
//    public static String INSTANSI_RETRIBUSI ="RETRIBUSI_BANGLI";
//    
//    public static String WP_UPLOAD_LOCATION_FILE ="C:\\Dimata\\wpupload";
    
    /* development end*/
    
    
    
     ///***KLUNGKUNG***///
    /*---------------------------------------------------------------------------*/
     /* development start 
    public static String IP_BANK_BPD ="http://192.168.201.78:89/index.asmx";
    
    public static String USERNAME_PBB ="PBB_KLUNGKUNG";
    public static String PWD_PBB ="123456";
    public static String INSTANSI_PBB ="PBB_KLUNGKUNG";
    public static String PBB_LOCATION_FILE ="C:\\Dimata\\File";
    public static String PBB_FILE_ZIP_NAME ="PBB_KLUNGKUNG.zip";
    
    public static String USERNAME_PHR ="dimata";
    public static String PWD_PHR ="123456";
    public static String INSTANSI_PHR ="PHR_KLUNGKUNG";
    public static String PHR_LOCATION_FILE ="C:\\Dimata\\File";
    public static String PHR_FILE_ZIP_NAME ="PHR_KLUNGKUNG.zip";
    
    public static String USERNAME_ABT ="dimata";
    public static String PWD_ABT ="123456";
    public static String INSTANSI_ABT ="ABT_KLUNGKUNG";
    public static String ABT_LOCATION_FILE ="C:\\Dimata\\File";
    public static String ABT_FILE_ZIP_NAME ="ABT_KLUNGKUNG.zip";
    
    public static String USERNAME_BPHTB ="BPHTB_KLUNGKUNG";
    public static String PWD_BPHTB ="123456";
    public static String INSTANSI_BPHTB ="BPHTB_KLUNGKUNG";
    
    public static String USERNAME_RETRIBUSI ="RETRIBUSI_KLUNGKUNG";
    public static String PWD_RETRIBUSI ="123456";
    public static String INSTANSI_RETRIBUSI ="RETRIBUSI_KLUNGKUNG";
    
    public static String WP_UPLOAD_LOCATION_FILE ="C:\\Dimata\\wpupload";
    
    development end*/
    
   
    /* development end*/
    
    
    
     ///***TABANAN***///
    /*---------------------------------------------------------------------------*/
    /* development start 
    public static String IP_BANK_BPD ="http://192.168.201.78:89/index.asmx";
    
    public static String USERNAME_PBB ="PBB_GIANYAR";
    public static String PWD_PBB ="123456";
    public static String INSTANSI_PBB ="PBB_GIANYAR";
    public static String PBB_LOCATION_FILE ="C:\\Dimata\\File_OpenPHR";
    public static String PBB_FILE_ZIP_NAME ="PBB_GIANYAR.zip";
    
    public static String USERNAME_PHR ="PHR_TABANAN";
    public static String PWD_PHR ="123456";
    public static String INSTANSI_PHR ="PHR_TABANAN";
    public static String PHR_LOCATION_FILE ="C:\\Dimata\\File";
    public static String PHR_FILE_ZIP_NAME ="PHR_TABANAN.zip";
    
    public static String USERNAME_BPHTB ="BPHTB_GIANYAR";
    public static String PWD_BPHTB ="123456";
    public static String INSTANSI_BPHTB ="BPHTB_GIANYAR";
    
    public static String USERNAME_RETRIBUSI ="RETRIBUSI_GIANYAR";
    public static String PWD_RETRIBUSI ="123456";
    public static String INSTANSI_RETRIBUSI ="RETRIBUSI_GIANYAR";
    
    public static String WP_UPLOAD_LOCATION_FILE ="C:\\Dimata\\wpupload";
    
   /*development end*/
    
//    produksi start
     
    //public static String IP_BANK_BPD ="https://portal.bpdbali.id/ws_bpd_payment/interkoneksi/v1/ws_interkoneksi.php";//"http://192.168.202.166:99/index.asmx";
//    public static String IP_BANK_BPD ="http://192.168.202.166:99/index.asmx"; 
     public static String IP_BANK_BPD ="http://wsgen1.bpdbali.co.id:99/index.asmx?wsdl"; 
    
    public static String USERNAME_PBB ="PBB_BANGLI";
    public static String PWD_PBB ="123456";
    public static String INSTANSI_PBB ="PBB_TABANAN";
    public static String PBB_LOCATION_FILE ="C:\\Dimata\\File";
    public static String PBB_FILE_ZIP_NAME ="PBB_BANGLI.zip";
    
    public static String USERNAME_PHR ="DIMATA";
    public static String PWD_PHR ="123456";
    public static String INSTANSI_PHR ="PHR_TABANAN";
    public static String PHR_LOCATION_FILE ="C:\\Dimata\\File";
    public static String PHR_FILE_ZIP_NAME ="PHR_TABANAN.zip";
    
    public static String USERNAME_ECHO ="DIMATA";
    public static String PWD_ECHO ="u8yrh2oBPD78y2r200-12";
    
    public static String USERNAME_ABT ="DIMATA";
    public static String PWD_ABT ="u8yrh2oBPD78y2r200-12";
    public static String INSTANSI_ABT ="AIR_TANAH_TABANAN";
    public static String ABT_LOCATION_FILE ="C:\\Dimata\\File";
    public static String ABT_FILE_ZIP_NAME ="AIR_TANAH_TABANAN.zip";
    
    public static String USERNAME_PARKIR ="DIMATA";
    public static String PWD_PARKIR ="u8yrh2oBPD78y2r200-12";
    public static String INSTANSI_PARKIR ="PARKIR_TABANAN";
    public static String PARKIR_LOCATION_FILE ="C:\\Dimata\\File";
    public static String PARKIR_FILE_ZIP_NAME ="PARKIR_BANGLI.zip";
    
    public static String USERNAME_REKLAME ="DIMATA";
    public static String PWD_REKLAME ="u8yrh2oBPD78y2r200-12";
    public static String INSTANSI_REKLAME ="REKLAME_TABANAN";
    public static String REKLAME_LOCATION_FILE ="C:\\Dimata\\File";
    public static String REKLAME_FILE_ZIP_NAME ="REKLAME_BANGLI.zip";
    
    public static String USERNAME_JALAN ="DIMATA";
    public static String PWD_JALAN ="u8yrh2oBPD78y2r200-12";
    public static String INSTANSI_JALAN ="PAJAK_PJ_TABANAN";
    public static String JALAN_LOCATION_FILE ="C:\\Dimata\\File";
    public static String JALAN_FILE_ZIP_NAME ="JALAN_BANGLI.zip";
        
    public static String USERNAME_BPHTB ="BPHTB_BANGLI";
    public static String PWD_BPHTB ="123456";
    public static String INSTANSI_BPHTB ="BPHTB_TABANAN";
    
    public static String USERNAME_RETRIBUSI ="RETRIBUSI_BANGLI";
    public static String PWD_RETRIBUSI ="123456";
    public static String INSTANSI_RETRIBUSI ="RETRIBUSI_TABANAN";
    
    public static String WP_UPLOAD_LOCATION_FILE ="/usr/share/apache-tomcat-6.0.30/webapps/taxintegration/imgupload";
    //public static String WP_UPLOAD_LOCATION_FILE ="D:\\Diani Opiari\\Project\\Java\\2016\\dTaxIntegration_2016\\build\\web\\wpupload\\document";
//    produksi end
    
//addd 200120 2017132
//action soap
    public static String TES_CONNECT = "ws_echo_test";
    public static String INSERT_TAGIHAN = "ws_inquiry_tagihan";
    
    public static String KEYACC = "cef23735bf8d58f50cbf9091cb7af15e";
}
