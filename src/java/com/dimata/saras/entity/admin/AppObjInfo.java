/*
 * AppObjInfo.java
 *
 * Created on April 3, 2002, 4:09 PM
 * Modified on November 27, 2002, 10:14 AM by karya
 */

package com.dimata.saras.entity.admin;

import java.util.*;

/**
 *
 * @author  ktanjana
 * @version
 * @Purpose Describe application object as binary coded (integer)
 * @CodeMapping
 * bit 0 - 7   : command CMD
 * bit 8 - 15  : page , menu or other objects  OBJ
 * bit 16 - 23 :  level 2 sub-application G2
 * bit 24 - 31 :  level 1 sub-application G1
 */
public class AppObjInfo{
    
    /** Creates new AppObjInfo */
    public AppObjInfo() {
    }
    
    
    // filter code (contain of 32 bit)
    public static final int FILTER_CODE_G1= 0xFF000000;
    public static final int FILTER_CODE_G2= 0x00FF0000;
    public static final int FILTER_CODE_OBJ=0x0000FF00;
    public static final int FILTER_CODE_CMD=0x000000FF;
    
    public static final int SHIFT_CODE_G1= 24;   // untuk shift sampai 24 bit ke kiri dari belakang, sehingga kita mendapatkan 8 bit pertama/0xFF (G1)
    public static final int SHIFT_CODE_G2= 16;   // untuk shift sampai 16 bit ke kiri dari belakang, sehingga kita mendapatkan 8 bit pertama/0x00FF (G2)
    public static final int SHIFT_CODE_OBJ=8;    // untuk shift sampai 8 bit ke kiri dari belakang, sehingga kita mendapatkan 8 bit pertama/0x0000FF (OBJ)
    //public static final int SHIFT_CODE_CMD=0;
    
    
    // OBJECT COMMAND
    public static final int COMMAND_VIEW    = 0;
    public static final int COMMAND_ADD     = 1;
    public static final int COMMAND_UPDATE  = 2;
    public static final int COMMAND_DELETE  = 3;
    public static final int COMMAND_PRINT   = 4;
    public static final int COMMAND_SUBMIT  = 5;
    public static final int COMMAND_START   = 6;
    public static final int COMMAND_STOP    = 7;
    public static final int COMMAND_APPROVE = 8;
    public static final int COMMAND_VIEW_VALUE = 9; //update opie-eyek 20131201
    public static final int COMMAND_VIEW_STOCK = 10; //update opie-eyek 20131201
    public static final int COMMAND_FINAL = 11;
    public static final int COMMAND_UPLOAD = 12;
    public static final int COMMAND_DOWNLOAD = 13;
    
    /** untuk membatasi informasi yang ditampilkan */
   // public static final int SHOW_ALL_INFO   = 8;
    
    public static final String[] strCommand = {
        "View", "Add New", "Update", "Delete", "Print", "Submit","Start", "Stop", "Approve","View Price","View Stock","Final","Upload","Download" //update opie-eyek 20131201
    };
    
    //update made wira S 11 september 2019
     /**
     * ***** [6] MODULE MASTERDATA ******
     */
    public static final int G1_MASTERDATA = 6;
        public static final int G2_MD_COMPANY = 0;
            public static final int OBJ_DEPARTMENT = 0;
            public static final int OBJ_POSITION = 1;
            public static final int OBJ_SECTION = 2;
            public static final int OBJ_LOCKER_LOCATION = 3;
            public static final int OBJ_LOCKER_CONDITION = 4;
            public static final int OBJ_LEAVE_PERIOD = 5;
            public static final int OBJ_DIVISION = 6;
            public static final int OBJ_PUBLIC_HOLIDAY = 7;
            public static final int OBJ_COMMPANY = 8;
            public static final int OBJ_LEAVE_TARGET = 9;
            public static final int OBJ_LEAVE_CONFIGURATION = 10;
            public static final int OBJ_EMPLOYEE_AMOUNT = 11;
        public static final int G2_MD_EMPLOYEE = 1;
            public static final int OBJ_EMPLOYEE_EDUCATION = 0;
            public static final int OBJ_EMPLOYEE_LEVEL = 1;
            public static final int OBJ_EMPLOYEE_CATEGORY = 2;
            public static final int OBJ_EMPLOYEE_RELIGION = 3;
            public static final int OBJ_EMPLOYEE_MARITAL = 4;
            public static final int OBJ_EMPLOYEE_LANGUAGE = 5;
            public static final int OBJ_EMPLOYEE_RESIGNED_REASON = 6;
            public static final int OBJ_EMPLOYEE_TRAINING = 7;
            public static final int OBJ_EMPLOYEE_FAMILY_RELATION = 8;
            public static final int OBJ_EMPLOYEE_WARNING = 9;
            public static final int OBJ_EMPLOYEE_REPRIMAND = 10;
            public static final int OBJ_EMPLOYEE_RACE = 11;
            public static final int OBJ_EMPLOYEE_IMAGE_ASSIGN = 12;
            public static final int OBJ_EMPLOYEE_AWARD_TYPE = 13;
            public static final int OBJ_EMPLOYEE_ABSENCE_REASON = 14;
            //update by satrya 2014-06-13
            public static final int OBJ_EMPLOYEE_GRADE_LEVEL = 15;
            public static final int OBJ_EMPLOYEE_INFORMATION_HRD = 16;
            public static final int OBJ_EMPLOYEE_REWARD_PUNISMENT = 17;
            public static final int OBJ_EMPLOYEE_KOEFISIEN_POSITION = 18;
            public static final int OBJ_EMPLOYEE_ENTRI_OPNAME_SALES = 19;
        public static final int G2_MD_SCHEDULE = 2;
            public static final int OBJ_SCHEDULE_PERIOD = 0;
            public static final int OBJ_SCHEDULE_CATEGORY = 1;
            public static final int OBJ_SCHEDULE_SYMBOL = 2;
        public static final int G2_MD_PERFORMANCE_APPRAISAL = 3;
            public static final int OBJ_GROUP_RANK = 0;
            public static final int OBJ_CATEGORY_APPRAISAL = 1;
            public static final int OBJ_EVALUATION_CRITERIA = 2;
            public static final int OBJ_FORM_CREATOR = 3;
        public static final int G2_MD_CANTEEN = 4;
            public static final int OBJ_CHECK_LIST_GROUP = 0;
            public static final int OBJ_CHECK_LIST_ITEM = 1;
            public static final int OBJ_CHECK_LIST_MARK = 2;
            public static final int OBJ_MENU_ITEM = 3;
            public static final int OBJ_MEAL_TIME = 4;
            public static final int OBJ_COMMENT_GROUP = 5;
            public static final int OBJ_COMMENT_QUESTION = 6;
        public static final int G2_MD_RECRUITMENT = 5;
            public static final int OBJ_GENERAL_QUESTION = 0;
            public static final int OBJ_ILLNESS_TYPE = 1;
            public static final int OBJ_INTERVIEW_POINTS = 2;
            public static final int OBJ_INTERVIEWER = 3;
            public static final int OBJ_INTERVIEW_FACTOR = 4;
            public static final int OBJ_ORIENTATION_GROUP = 5;
            public static final int OBJ_ORIENTATION_ACTIVITY = 6;
        public static final int G2_MD_EMP_UPLOAD_DATA = 6;
            public static final int OBJ_EMP_UPLOAD_DATA_TRAINEE = 0;
            public static final int OBJ_EMP_UPLOAD_DATA_DW = 1;
        public static final int G2_MD_EMP_LEAVE_OPNAME = 7;
            public static final int OBJ_EMP_LEAVE_DP_OPNAME = 0;
            public static final int OBJ_EMP_LEAVE_AL_OPNAME = 1;
            public static final int OBJ_EMP_LEAVE_LL_OPNAME = 2;
        public static final int G2_MD_LOCKER_DATA = 8;
            public static final int OBJ_LOCKER_DATA_LOCATION = 0;
            public static final int OBJ_LOCKER_DATA_CONDITION = 1;
        public static final int G2_MD_ASSESSMENT = 9;
            public static final int OBJ_MD_ASSESSMENT_GROUP_RANK = 0;
            public static final int OBJ_MD_ASSESSMENT_EVALUATION_CRITERIA = 1;
            public static final int OBJ_MD_ASSESSMENT_FORM_CREATOR = 2;
        public static final int G2_MD_GEO_AREA = 10;
            public static final int OBJ_EMP_COUNTRY = 0;
            public static final int OBJ_EMP_PROVINCE = 1;
            public static final int OBJ_EMP_REGENCY = 2;
            public static final int OBJ_EMP_SUBREGENCY = 3;
        //update by satrya 2014-02-25
        public static final int G2_MD_LOCATION_OUTLET = 11;
            public static final int OBJ_LOCATION_OUTLET = 0;
            //update by satrya 2014-06-15
            public static final int OBJ_JENIS_SO = 1;
            public static final int OBJ_PERIODE_SO = 2;
  
    
    // *** Application Structure ****** //
    public static final int G1_LOGIN = 0;
    /**/public static final int G2_LOGIN = 0;
    /******/public static final int OBJ_LOGIN_LOGIN = 0;
    /******/public static final int OBJ_LOGIN_LOGOUT = 1;
    
     public static final int G1_ADMIN = 1;
    /**/public static final int G2_ADMIN_USER = 0;
    /******/public static final int OBJ_ADMIN_USER_PRIVILEGE = 0;
    /******/public static final int OBJ_ADMIN_USER_GROUP = 1;
    /******/public static final int OBJ_ADMIN_USER_USER = 2;
    
    /**/public static final int G2_ADMIN_SYSTEM = 1;
    /******/public static final int OBJ_ADMIN_SYSTEM_BACK_UP = 0;
    /******/public static final int OBJ_ADMIN_SYSTEM_APP_SET = 1;
    /******/public static final int OBJ_ADMIN_SYSTEM_TRANSFER_DATA = 2;
    /******/public static final int OBJ_ADMIN_SYSTEM_RESTORE_DATA = 3;
    /******/public static final int OBJ_ADMIN_SYSTEM_CLOSING_PERIOD = 4;
    
    public static final int G1_PROSES_INTEGRASI = 2;
    /**/public static final int G2_PHR = 0;
    /******/public static final int OBJ_UPLOAD_FILE_PHR = 0;
    /******/public static final int OBJ_UPLOAD_OTOMATIS_PHR = 1;
    /******/public static final int OBJ_UPLOAD_MANUAL_PHR = 2;
    /******/public static final int OBJ_DOWNLOAD_PAYMENT_PHR = 3;
    /******/public static final int OBJ_DOWNLOAD_ALL_PAYMENT = 4;
    /******/public static final int OBJ_DELETE_ALL_INSTANSI_PHR = 5;
    
    /**/public static final int G2_PBB = 1;
    /******/public static final int OBJ_UPLOAD_FILE_PBB = 0;
    /******/public static final int OBJ_UPLOAD_MANUAL_PBB = 1;
    /******/public static final int OBJ_DOWNLOAD_PAYMENT_PBB = 2;
    /******/public static final int OBJ_DELETE_ALL_INSTANSI_PBB = 3;
    
    /**/public static final int G2_BPHTB = 2;
    /******/public static final int OBJ_UPLOAD_OTOMATIS_BPHTB = 0;
    /******/public static final int OBJ_UPLOAD_MANUAL_BPHTB = 1;
    /******/public static final int OBJ_DOWNLOAD_PAYMENT_BPHTB = 2;
    /******/public static final int OBJ_DELETE_ALL_INSTANSI_BPHTB = 3;
    
    /**/public static final int G2_RETRIBUSI = 3;
    /******/public static final int OBJ_UPLOAD_OTOMATIS_RETRIBUSI = 0;
    /******/public static final int OBJ_UPLOAD_MANUAL_RETRIBUSI = 1;
    /******/public static final int OBJ_DOWNLOAD_PAYMENT_RETRIBUSI = 2;
    /******/public static final int OBJ_DELETE_ALL_INSTANSI_RETRIBUSI = 3;
    
    public static final int G1_REPORT = 3;
    /**/public static final int G2_REPORT_PHR = 0;
    /******/public static final int OBJ_REPORT_DETAIL_PHR = 0;
    /******/public static final int OBJ_REPORT_GLOBAL_PHR = 1;
    
    /**/public static final int G2_REPORT_PBB = 1;
    /******/public static final int OBJ_REPORT_DETAIL_PBB = 0;
    /******/public static final int OBJ_REPORT_GLOBAL_PBB = 1;
    
    /**/public static final int G2_REPORT_BPHTB = 2;
    /******/public static final int OBJ_REPORT_DETAIL_BPHTB = 0;
    /******/public static final int OBJ_REPORT_GLOBAL_BPHTB = 1;
    
    /**/public static final int G2_REPORT_RETRIBUSI = 3;
    /******/public static final int OBJ_REPORT_DETAIL_RETRIBUSI = 0;
    /******/public static final int OBJ_REPORT_GLOBAL_RETRIBUSI = 1;
    
    /**/public static final int G2_CETAK = 4;
    /******/public static final int OBJ_CETAK_PEMBAYARAN = 0;
    //ABT 29-11-2019 => 2017132
    /**/public static final int G2_REPORT_ABT = 5;
    /******/public static final int OBJ_REPORT_DETAIL_ABT = 0;
    /******/public static final int OBJ_REPORT_GLOBAL_ABT = 1;
    //PARKIR
    /**/public static final int G2_REPORT_PARKIR = 6;
    /******/public static final int OBJ_REPORT_DETAIL_PARKIR = 0;
    /******/public static final int OBJ_REPORT_GLOBAL_PARKIR = 1;
    //REKLAME
    /**/public static final int G2_REPORT_REKLAME = 7;
    /******/public static final int OBJ_REPORT_DETAIL_REKLAME = 0;
    /******/public static final int OBJ_REPORT_GLOBAL_REKLAME= 1;
    //PENERANGAN JALAN
    /**/public static final int G2_REPORT_JALAN = 8;
    /******/public static final int OBJ_REPORT_DETAIL_JALAN = 0;
    /******/public static final int OBJ_REPORT_GLOBAL_JALAN = 1;
    
    public static final int G1_WP_UPLOAD = 4;
    /**/public static final int G2_REPORT_WP_UPLOAD = 0;
    /******/public static final int OBJ_REPORT_WP_UPLOAD = 0;
    
    public static final int G1_WP_OFFICE = 5;
    /**/public static final int G2_BACKOFFICE = 0;
    /******/public static final int OBJ_HOME = 0;
    /******/public static final int OBJ_DATA_WAJIP_PAJAK = 1;
    /******/public static final int OBJ_PELAPORAN_PAJAK = 2;
    /******/public static final int OBJ_DAFTAR_PELAPORAN_PAJAK = 3;
    /******/public static final int OBJ_PANDUAN_PAJAK = 4;
    /******/public static final int OBJ_SYETEM_PROP = 5;
    /******/public static final int OBJ_LAPORAN_PIUTANG_POKOK = 6;
    /******/public static final int OBJ_LAPORAN_PIUTANG_BUNGA = 7;
    
    /******/public static final int OBJ_LIST_KETETAPAN = 8;
    /******/public static final int OBJ_TAGIHAN = 9;
    /******/public static final int OBJ_PEMBAYARAN = 10;
    /******/public static final int OBJ_BELUM_BAYAR = 11;
    /******/public static final int OBJ_SUDAH_BAYAR = 12;
    /******/public static final int OBJ_LAPORAN_PIUTANG = 13;
    /******/public static final int OBJ_LAPORAN_DENDA = 14;
    /******/public static final int OBJ_KOLEKTIBILITAS = 15;
    
    //untuk aplikasi d-tax intergration
    public static final int G1_DTAXINTERGRATION = 6;
    /**/public static final int G2_ABT = 0;
    /******/public static final int OBJ_UPLOAD_FILE_ABT = 0;
    /******/public static final int OBJ_UPLOAD_OTOMATIS_ABT = 1;
    /******/public static final int OBJ_UPLOAD_MANUAL_ABT = 2;
    /******/public static final int OBJ_DELETE_ALL_INSTANSI_ABT = 3;
    /******/public static final int OBJ_DOWNLOAD_ALL_PAYMENT_ABT = 4;
    /**/public static final int G2_PARKIR = 1;
    /******/public static final int OBJ_UPLOAD_FILE_PARKIR = 0;
    /******/public static final int OBJ_UPLOAD_OTOMATIS_PARKIR = 1;
    /******/public static final int OBJ_UPLOAD_MANUAL_PARKIR = 2;
    /******/public static final int OBJ_DELETE_ALL_INSTANSI_PARKIR = 3;
    /******/public static final int OBJ_DOWNLOAD_ALL_PAYMENT_PARKIR = 4;
    /**/public static final int G2_REKLAME = 2;
    /******/public static final int OBJ_UPLOAD_FILE_REKLAME = 0;
    /******/public static final int OBJ_UPLOAD_OTOMATIS_REKLAME = 1;
    /******/public static final int OBJ_UPLOAD_MANUAL_REKLAME = 2;
    /******/public static final int OBJ_DELETE_ALL_INSTANSI_REKLAME = 3;
    /******/public static final int OBJ_DOWNLOAD_ALL_PAYMENT_REKLAME = 4;
    /**/public static final int G2_P_JALAN = 3;
    /******/public static final int OBJ_UPLOAD_FILE_P_JALAN = 0;
    /******/public static final int OBJ_UPLOAD_OTOMATIS_P_JALAN = 1;
    /******/public static final int OBJ_UPLOAD_MANUAL_P_JALAN = 2;
    /******/public static final int OBJ_DELETE_ALL_INSTANSI_P_JALAN = 3;
    /******/public static final int OBJ_DOWNLOAD_ALL_PAYMENT_P_JALAN = 4;
    /**/public static final int G2_REPORT = 4;
    /******/public static final int OBJ_REPORT_SUMARRY = 0;
    /******/public static final int OBJ_REPORT_ABT = 1;
    /******/public static final int OBJ_REPORT_REKLAME = 2;
    /******/public static final int OBJ_REPORT_PARKIR = 3;
    /******/public static final int OBJ_REPORT_P_JALAN = 4;
    /**/public static final int G2_OTOMATIS_PAYMENT = 5;
    /******/public static final int OBJ_OTOMATIS_PAYMENT_ALL = 0;
    /**/public static final int G2_SISTEM = 6;
    /******/public static final int OBJ_USER = 0;
    /******/public static final int OBJ_GROUP_PRIVILAGE = 1;
    /******/public static final int OBJ_PRIVILAGE = 2;
    
    //I-TAKSU MENU
    public static final int G1_I_TAKSU = 7;
    /**/public static final int G2_HOME = 0;
    /******/public static final int OBJ_HOMES = 0;
    
    /**/public static final int G2_DATA_WAJIB_PAJAK = 1;
    /******/public static final int OBJ_WAJIP_PAJAK = 0;
    
    /**/public static final int G2_PAJAK = 2;
    /******/public static final int OBJ_PELAPORANPAJAK = 0;
    /******/public static final int OBJ_DATA_BANK = 1;
    /******/public static final int OBJ_DATA_BANK_REKLAME = 2;
    /******/public static final int OBJ_BUKTI_PELAPORAN = 3;
    
    /**/public static final int G2_PAY_MANUAL = 3;
    /******/public static final int OBJ_PAY_MANUAL = 0;
    
    /**/public static final int G2_PENGENBALIAN_JBB = 4;
    /******/public static final int OBJ_PENGENBALIAN_JBB = 0;
    
    /**/public static final int G2_MASTER_DATA = 5;
    /******/public static final int OBJ_MASTER_DATA = 0;
    
    /**/public static final int G2_SISTEM_DATA = 6;
    /******/public static final int OBJ_USERPENGGUNA = 0;
    /******/public static final int OBJ_SYSTEM_PROPERT = 1;
    /******/public static final int OBJ_HISTORY_USER = 2;
    
    //I-TAKSU INSTANSI
    public static final int G1_I_TAKSU_INSTANSI = 8;
    /**/public static final int G2_INSTANSI_PHR = 0;
    /******/public static final int OBJ_IN_PHR_KETETAPAN = 0;
    /******/public static final int OBJ_IN_PHR_BLM = 1;
    /******/public static final int OBJ_IN_PHR_SDH = 2;
    /******/public static final int OBJ_IN_PHR_PIUTANG_SUM = 3;
    /******/public static final int OBJ_IN_PHR_PIUTANG_DET = 4;
    /******/public static final int OBJ_IN_PHR_DENDA_SUM = 5;
    /******/public static final int OBJ_IN_PHR_DENDA_DET = 6;
    
    /**/public static final int G2_INSTANSI_ABT = 1;
    /******/public static final int OBJ_IN_ABT_KETETAPAN = 0;
    /******/public static final int OBJ_IN_ABT_BLM = 1;
    /******/public static final int OBJ_IN_ABT_SDH = 2;
    /******/public static final int OBJ_IN_ABT_PIUTANG_SUM = 3;
    /******/public static final int OBJ_IN_ABT_PIUTANG_DET = 4;
    /******/public static final int OBJ_IN_ABT_DENDA_SUM = 5;
    /******/public static final int OBJ_IN_ABT_DENDA_DET = 6;
    
    /**/public static final int G2_INSTANSI_PARKIR = 2;
    /******/public static final int OBJ_IN_PARKIR_KETETAPAN = 0;
    /******/public static final int OBJ_IN_PARKIR_BLM = 1;
    /******/public static final int OBJ_IN_PARKIR_SDH = 2;
    /******/public static final int OBJ_IN_PARKIR_PIUTANG_SUM = 3;
    /******/public static final int OBJ_IN_PARKIR_PIUTANG_DET = 4;
    /******/public static final int OBJ_IN_PARKIR_DENDA_SUM = 5;
    /******/public static final int OBJ_IN_PARKIR_DENDA_DET = 6;
    
    /**/public static final int G2_INSTANSI_P_JALAN = 3;
    /******/public static final int OBJ_IN_PJALAN_KETETAPAN = 0;
    /******/public static final int OBJ_IN_PJALAN_BLM = 1;
    /******/public static final int OBJ_IN_PJALAN_SDH = 2;
    /******/public static final int OBJ_IN_PJALAN_PIUTANG_SUM = 3;
    /******/public static final int OBJ_IN_PJALAN_PIUTANG_DET = 4;
    /******/public static final int OBJ_IN_PJALAN_DENDA_SUM = 5;
    /******/public static final int OBJ_IN_PJALAN_DENDA_DET = 6;
    
    /**/public static final int G2_INSTANSI_REKLAME = 4;
    /******/public static final int OBJ_IN_REKLAME_KETETAPAN = 0;
    /******/public static final int OBJ_IN_REKLAME_BLM = 1;
    /******/public static final int OBJ_IN_REKLAME_SDH = 2;
    /******/public static final int OBJ_IN_REKLAME_JTH_TEMPO = 3;
    /******/public static final int OBJ_IN_REKLAME_PEN_DIMUKA = 4;
    
    /******/public static final int OBJ_IN_JBB_KETETAPAN = 5;
    /******/public static final int OBJ_IN_JBB_BLM = 6;
    /******/public static final int OBJ_IN_JBB_SDH = 7;
    /******/public static final int OBJ_IN_JBB_BLM_PENGEM = 8;
    /******/public static final int OBJ_IN_JBB_SDH_PENGEM = 9;
    /******/public static final int OBJ_IN_JBB_TURUN = 10;
    
    /******/public static final int OBJ_IN_REKLAME_PIUTANG_SUM = 11;
    /******/public static final int OBJ_IN_REKLAME_PIUTANG_DET = 12;
    /******/public static final int OBJ_IN_REKLAME_DENDA_SUM = 13;
    /******/public static final int OBJ_IN_REKLAME_DENDA_DET = 14;
    
    public static final String[] titleG1 = {
        "Login Access",
        "Admin",
        "Masterdata Pajak",
        "Report",
        "Wajib Pajak Online",
        "Wajib Pajak backoffice",
        "Dtaxintergration",
        "I-TAXSU-MENU",
        "I-TAXSU-INSTANSI"
    };
    
    
    public static final String[][] titleG2 = {
        /* login */ {"Login Access"},
        /* admin */ {"User Management", "System Management"},
        /* pajak */ {"PHR","PBB","BPHTB","RETRIBUSI","ABT","PARKIR","REKLAME","PEJERANGAN JALAN"},
        /* report */{"Report PHR","Report PBB","Report BPHTB", "Report Retribusi", "Cetak Pembayaan","Report ABT","Report Reklame","Report Parkir","Report Penerangan Jalan"},
        /* WP Upload */ {"Report"},
        /*back office*/{"Backoffice"},
        {"Intergrasi ABT","Intergrasi Parkir","Intergrasi Reklame","Intergrasi Penerangan Jalan","Report","Otomatis Payment","Sistem"},
        {
            "Home",
            "Data Wajip Pajak",
            "Pelaporan",
            "Pembayaran Manual",
            "Pengembalian Jbb",
            "Master Data",
            "System Setting"
        },
        {
            "PHR",
            "ABT",
            "PARKIR",
            "PENERANGAN JALAN",
            "REKLAME"
        }
    };
    
    
    public static final String[][][] objectTitles = {
        // Login
        {   // Login
            {"Login Page", "Logout page"}
        },
        // Admin
        {   // User
            {"Pivilege", "Group", "User"},
            // System
            {"Data Backup", "Application Setting", "Transfer Data", "Restore Data", "Closing Period"}
        },
        {   // PHR
            {"Upload File PHR","Upload Otomatis PHR","Upload Manual PHR","Download Payment PHR","Download All Payment","Delete Tagihan per Instansi PHR"},
            //PBB
            {"Upload File PBB","Upload Manual PBB","Download Payment PBB","Delete Tagihan per Instansi PBB"},
            //BPHTB
            {"Upload Otomatis BPHTB","Upload Manual BPHTB","Download Payment BPHTB","Delete Tagihan per Instansi BPHTB"},
            //Retribusi
            {"Upload Otomatis Retribusi","Upload Manual Retribusi","Download Payment Retribusi","Delete Tagihan per Instansi Retribusi"}
        },
        {   // PHR
            {"Report Detail PHR","Report Global PHR"},
            //PBB
            {"Report Detail PBB","Report Global PBB"},
            //BPHTB
            {"Report Detail BPHTB","Report Global BPHTB"},
            //RETRIBUSI
            {"Report Detail Retribusi","Report Global Retribusi"},
            //other report
            {"Cetak Pembayaran"},
            //abt 29-11-2019 2017132
            {"Report Detail ABT","Report Global ABT"},
            //reklame 29-11-2019 2017132
            {"Report Detail Reklame","Report Global Reklame"},
            //parkir 29-11-2019 2017132
            {"Report Detail Parkir","Report Global Parkir"},
            //penerangan jalan 29-11-2019 2017132
            {"Report Detail Penerangan Jalan","Report Global Penerangan Jalan"}
        },
        {
            {"Report Wajib Pajak Online"}
        },
         {   // OFFICE
            {
                "Home",
                "Data Wajip Pajak",
                "Pelaporan Pajak",
                "Daftar Pelaporan Pajak",
                "Pandua Pajak",
                "System Property",
                "Laporan Piutang Bunga",//pada sub menu daftar pelaporan pajak
                "Laporan Piutang Pokok",//pada sub menu daftar pelaporan pajak
                "List Ketetapan",//pada sub menu daftar pelaporan pajak
                "Tagihan",//pada sub menu daftar pelaporan pajak
                "Pembayaran",//pada sub menu daftar pelaporan pajak
                "Belum Bayar",//pada sub menu daftar pelaporan pajak
                "Sudah Bayar",//pada sub menu daftar pelaporan pajak
                "Laporan Piutang",//pada sub menu daftar pelaporan pajak
                "Laporan Denda",//pada sub menu daftar pelaporan pajak
                "Kolektibilitas"//master kolektibilitas
            }
        },
        {
            {"Upload File ABT","Upload Otomatis ABT","Upload Manual ABT","Delete All Tagihan ABT","Download Payment ABT"},
            {"Upload File PARKIR","Upload Otomatis PARKIR","Upload Manual PARKIR","Delete All Tagihan PARKIR","Download Payment PARKIR"},
            {"Upload File REKLAME","Upload Otomatis REKLAME","Upload Manual REKLAME","Delete All Tagihan REKLAME","Download Payment REKLAME"},
            {"Upload File PENERANGAN JALAN","Upload Otomatis PENERANGAN JALAN","Upload Manual PENERANGAN JALAN","Delete All Tagihan PENERANGAN JALAN","Download Payment PENERANGAN JALAN"},
            {"Summary Report","Report Abt,Harian,Global","Report Reklame,Harian,Global","Report Parkir,Harian,Global","Report Penerangan Jalan,Harian,Global"},
            {"Otomatis Payment ABT,Parkir,Reklame & Penerangan Jalan"},
            {"USer","Group Privilage","Privilage"}
        },
        //I-Taksu-menu
        {
            {"Home"},
            {"Data Wajip Pajak"},
            {"Lapor Pajak","Data Bank","Data Bank Reklame","Bukti Pelaporan"},
            {"Pembayaran Manual"},
            {"Pengembalian Jbb"},
            {"Master Data"},
            {"Master User","System Property","History User"}
        },
        {
            {"PHR Ketetapan","PHR Belum Bayar","PHR Sudah Bayar","PHR Piutang Summary","PHR Piutang Detai","PHR Denda Summary","PHR Denda Detai"},
            {"ABT Ketetapan","ABT Belum Bayar","ABT Sudah Bayar","ABT Piutang Summary","ABT Piutang Detai","ABT Denda Summary","ABT Denda Detai"},
            {"PARKIR Ketetapan","PARKIR Belum Bayar","PARKIR Sudah Bayar","PARKIR Piutang Summary","PARKIR Piutang Detai","PARKIR Denda Summary","PARKIR Denda Detai"},
            {"PJALAN Ketetapan","PJALAN Belum Bayar","PJALAN Sudah Bayar","PJALAN Piutang Summary","PJALAN Piutang Detai","PJALAN Denda Summary","PJALAN Denda Detai"},
            {
                "REKLAME Ketetapan","REKLAME Belum Bayar","REKLAME Sudah Bayar","REKLAEM Jatuh Tempo","REKLAME Pendapan Dimuka",
                "JBB Ketetapan","JBB Belum Bayar","JBB Sudah Bayar","JBB Belum Pengembalian","JBB Sudah Pengembalian","Turun",
                "REKLAME Piutang Summary","REKLAME Piutang Detai","REKLAME Denda Summary","REKLAME Denda Detai"
            }
        }
    };
    
    
    public static final int[][][][] objectCommands = {
        // Login
        {   // Login
            {
                //Login Page
                {COMMAND_VIEW, COMMAND_SUBMIT} ,
                //"Logout page"
                {COMMAND_VIEW, COMMAND_SUBMIT}
            }
        },
        
        // Admin
        {   // user
            {
                //"Pivilege"
                {COMMAND_VIEW, COMMAND_ADD, COMMAND_DELETE, COMMAND_UPDATE},
                //"Group"
                {COMMAND_VIEW, COMMAND_ADD, COMMAND_DELETE, COMMAND_UPDATE},
                //"User"
                {COMMAND_VIEW, COMMAND_ADD, COMMAND_DELETE, COMMAND_UPDATE}
            },
            // system
            {
                //"Data Backup"
                {COMMAND_VIEW, COMMAND_START, COMMAND_STOP},
                //"Application Setting"
                {COMMAND_VIEW, COMMAND_ADD, COMMAND_UPDATE, COMMAND_DELETE},
                // Transfer Data
                {COMMAND_VIEW, COMMAND_START},
                // Restore Data
                {COMMAND_VIEW, COMMAND_START},
                // Closing Period
                {COMMAND_VIEW, COMMAND_START}
            }
        },
        
        {   // PHR
            {
                //"PHR"
                {COMMAND_VIEW, COMMAND_UPLOAD},
                {COMMAND_VIEW, COMMAND_UPLOAD},
                {COMMAND_VIEW, COMMAND_UPLOAD, COMMAND_DELETE},
                {COMMAND_VIEW, COMMAND_DOWNLOAD},
                {COMMAND_VIEW, COMMAND_UPLOAD},
                {COMMAND_VIEW}
            },
            {
                //"PBB"
                {COMMAND_VIEW, COMMAND_UPLOAD},
                {COMMAND_VIEW, COMMAND_UPLOAD, COMMAND_DELETE},
                {COMMAND_VIEW, COMMAND_DOWNLOAD},
                {COMMAND_VIEW}
            },
            {
                //"BPHTB"
                {COMMAND_VIEW, COMMAND_UPLOAD},
                {COMMAND_VIEW, COMMAND_UPLOAD, COMMAND_DELETE},
                {COMMAND_VIEW, COMMAND_DOWNLOAD},
                {COMMAND_VIEW}
            },
            {
                //"Retribusi"
                {COMMAND_VIEW, COMMAND_UPLOAD},
                {COMMAND_VIEW, COMMAND_UPLOAD, COMMAND_DELETE},
                {COMMAND_VIEW, COMMAND_DOWNLOAD},
                {COMMAND_VIEW}
            },
            {
                //"ABT"29-11-2019 2017132
                {COMMAND_VIEW, COMMAND_UPLOAD},
                {COMMAND_VIEW, COMMAND_UPLOAD, COMMAND_DELETE},
                {COMMAND_VIEW, COMMAND_DOWNLOAD},
                {COMMAND_VIEW}
            },
            {
                //"REKLAME"29-11-2019 2017132
                {COMMAND_VIEW, COMMAND_UPLOAD},
                {COMMAND_VIEW, COMMAND_UPLOAD, COMMAND_DELETE},
                {COMMAND_VIEW, COMMAND_DOWNLOAD},
                {COMMAND_VIEW}
            },
            {
                //"PARKIR"29-11-2019 2017132
                {COMMAND_VIEW, COMMAND_UPLOAD},
                {COMMAND_VIEW, COMMAND_UPLOAD, COMMAND_DELETE},
                {COMMAND_VIEW, COMMAND_DOWNLOAD},
                {COMMAND_VIEW}
            },
            {
                //"PENERANGAN JALAN"29-11-2019 2017132
                {COMMAND_VIEW, COMMAND_UPLOAD},
                {COMMAND_VIEW, COMMAND_UPLOAD, COMMAND_DELETE},
                {COMMAND_VIEW, COMMAND_DOWNLOAD},
                {COMMAND_VIEW}
            }
        },
        {   // Report
            {
                //PHR
                {COMMAND_VIEW,COMMAND_PRINT},
                {COMMAND_VIEW,COMMAND_PRINT}
            },
            {
                //PBB
                {COMMAND_VIEW,COMMAND_PRINT},
                {COMMAND_VIEW,COMMAND_PRINT}
            },
            {
                //BPHTB
                {COMMAND_VIEW,COMMAND_PRINT},
                {COMMAND_VIEW,COMMAND_PRINT}
            },
            {
                //Retribusi
                {COMMAND_VIEW,COMMAND_PRINT},
                {COMMAND_VIEW,COMMAND_PRINT}
            },
            {  //Other report
                {COMMAND_VIEW,COMMAND_PRINT}
            },
            {
                //ABT 29-11-2019 2017132
                {COMMAND_VIEW,COMMAND_PRINT},
                {COMMAND_VIEW,COMMAND_PRINT}
            },
            {
                //REKLAME 29-11-2019 2017132
                {COMMAND_VIEW,COMMAND_PRINT},
                {COMMAND_VIEW,COMMAND_PRINT}
            },
            {
                //PARKIR 29-11-2019 2017132
                {COMMAND_VIEW,COMMAND_PRINT},
                {COMMAND_VIEW,COMMAND_PRINT}
            },
            {
                //PENERANGAN JALAN 29-11-2019 2017132
                {COMMAND_VIEW,COMMAND_PRINT},
                {COMMAND_VIEW,COMMAND_PRINT}
            },
        },
        {
            {
                {COMMAND_VIEW}
            }
        },
        {
            {//backoffice
                {COMMAND_VIEW},
                {COMMAND_VIEW},
                {COMMAND_VIEW},
                {COMMAND_VIEW},
                {COMMAND_VIEW},
                {COMMAND_VIEW},
                {COMMAND_VIEW,COMMAND_PRINT},
                {COMMAND_VIEW,COMMAND_PRINT},
                {COMMAND_VIEW,COMMAND_PRINT},
                {COMMAND_VIEW,COMMAND_PRINT},
                {COMMAND_VIEW,COMMAND_PRINT},
                {COMMAND_VIEW,COMMAND_PRINT},
                {COMMAND_VIEW,COMMAND_PRINT},
                {COMMAND_VIEW,COMMAND_PRINT},
                {COMMAND_VIEW,COMMAND_PRINT},
                {COMMAND_VIEW,COMMAND_PRINT}
            }
        },
        {
            {
                {COMMAND_VIEW,COMMAND_START,COMMAND_STOP},
                {COMMAND_VIEW,COMMAND_START,COMMAND_STOP},
                {COMMAND_VIEW,COMMAND_SUBMIT,COMMAND_DELETE},
                {COMMAND_VIEW,COMMAND_START,COMMAND_STOP},
                {COMMAND_VIEW,COMMAND_SUBMIT,COMMAND_DOWNLOAD}
            },
            {
                {COMMAND_VIEW,COMMAND_START,COMMAND_STOP},
                {COMMAND_VIEW,COMMAND_START,COMMAND_STOP},
                {COMMAND_VIEW,COMMAND_SUBMIT,COMMAND_DELETE},
                {COMMAND_VIEW,COMMAND_START,COMMAND_STOP},
                {COMMAND_VIEW,COMMAND_SUBMIT,COMMAND_DOWNLOAD}
            },
            {
                {COMMAND_VIEW,COMMAND_START,COMMAND_STOP},
                {COMMAND_VIEW,COMMAND_START,COMMAND_STOP},
                {COMMAND_VIEW,COMMAND_SUBMIT,COMMAND_DELETE},
                {COMMAND_VIEW,COMMAND_START,COMMAND_STOP},
                {COMMAND_VIEW,COMMAND_SUBMIT,COMMAND_DOWNLOAD}
            },
            {
                {COMMAND_VIEW,COMMAND_START,COMMAND_STOP},
                {COMMAND_VIEW,COMMAND_START,COMMAND_STOP},
                {COMMAND_VIEW,COMMAND_SUBMIT,COMMAND_DELETE},
                {COMMAND_VIEW,COMMAND_START,COMMAND_STOP},
                {COMMAND_VIEW,COMMAND_SUBMIT,COMMAND_DOWNLOAD}
            },
            {
                {COMMAND_VIEW,COMMAND_SUBMIT,COMMAND_PRINT},
                {COMMAND_VIEW,COMMAND_SUBMIT,COMMAND_PRINT},
                {COMMAND_VIEW,COMMAND_SUBMIT,COMMAND_PRINT},
                {COMMAND_VIEW,COMMAND_SUBMIT,COMMAND_PRINT},
                {COMMAND_VIEW,COMMAND_SUBMIT,COMMAND_PRINT}
            },
            {
                {COMMAND_VIEW,COMMAND_START,COMMAND_STOP}
            },
            {
                {COMMAND_VIEW,COMMAND_SUBMIT,COMMAND_DELETE,COMMAND_UPDATE},
                {COMMAND_VIEW,COMMAND_SUBMIT,COMMAND_DELETE,COMMAND_UPDATE},
                {COMMAND_VIEW,COMMAND_SUBMIT,COMMAND_DELETE,COMMAND_UPDATE}
            }
        },
        //I-TAKSU
        {
            {
                {COMMAND_VIEW}//HOME
            },
            {
                {COMMAND_VIEW,COMMAND_SUBMIT,COMMAND_DELETE,COMMAND_UPDATE,COMMAND_PRINT}//Data Wajip Pajak
            },
            {
                {COMMAND_VIEW,COMMAND_SUBMIT},//Lapor Pajak
                {COMMAND_VIEW,COMMAND_PRINT},//Data Bank
                {COMMAND_VIEW,COMMAND_PRINT},//Data Bank Reklame
                {COMMAND_VIEW,COMMAND_PRINT}//Bukti Pelaporan
            },
            {
                {COMMAND_VIEW,COMMAND_SUBMIT}//pembayran manual
            },
            {
                {COMMAND_VIEW,COMMAND_SUBMIT}//pengenbalian jbb
            },
            {
                {COMMAND_VIEW,COMMAND_SUBMIT}//Master Data
            },
            {
                {COMMAND_VIEW,COMMAND_SUBMIT,COMMAND_DELETE,COMMAND_UPDATE,COMMAND_PRINT},//USER
                {COMMAND_VIEW,COMMAND_SUBMIT,COMMAND_DELETE,COMMAND_UPDATE,COMMAND_PRINT},//SISTEM PROPERTY
                {COMMAND_VIEW,COMMAND_SUBMIT,COMMAND_DELETE,COMMAND_UPDATE,COMMAND_PRINT}//LOG USER
            }
        },
        //I-TAKSU-INSTANSI
        {
            {//PHR
                {COMMAND_VIEW,COMMAND_DELETE,COMMAND_UPDATE,COMMAND_PRINT},
                {COMMAND_VIEW,COMMAND_DELETE,COMMAND_UPDATE,COMMAND_PRINT},
                {COMMAND_VIEW,COMMAND_UPDATE,COMMAND_PRINT},
                {COMMAND_VIEW,COMMAND_PRINT},
                {COMMAND_VIEW,COMMAND_PRINT},
                {COMMAND_VIEW,COMMAND_PRINT},
                {COMMAND_VIEW,COMMAND_PRINT}
            },
            {//ABT
                {COMMAND_VIEW,COMMAND_DELETE,COMMAND_UPDATE,COMMAND_PRINT},
                {COMMAND_VIEW,COMMAND_DELETE,COMMAND_UPDATE,COMMAND_PRINT},
                {COMMAND_VIEW,COMMAND_UPDATE,COMMAND_PRINT},
                {COMMAND_VIEW,COMMAND_PRINT},
                {COMMAND_VIEW,COMMAND_PRINT},
                {COMMAND_VIEW,COMMAND_PRINT},
                {COMMAND_VIEW,COMMAND_PRINT}
            },
            {//PARKIR
                {COMMAND_VIEW,COMMAND_DELETE,COMMAND_UPDATE,COMMAND_PRINT},
                {COMMAND_VIEW,COMMAND_DELETE,COMMAND_UPDATE,COMMAND_PRINT},
                {COMMAND_VIEW,COMMAND_UPDATE,COMMAND_PRINT},
                {COMMAND_VIEW,COMMAND_PRINT},
                {COMMAND_VIEW,COMMAND_PRINT},
                {COMMAND_VIEW,COMMAND_PRINT},
                {COMMAND_VIEW,COMMAND_PRINT}
            },
            {//P JALAN
                {COMMAND_VIEW,COMMAND_DELETE,COMMAND_UPDATE,COMMAND_PRINT},
                {COMMAND_VIEW,COMMAND_DELETE,COMMAND_UPDATE,COMMAND_PRINT},
                {COMMAND_VIEW,COMMAND_UPDATE,COMMAND_PRINT},
                {COMMAND_VIEW,COMMAND_PRINT},
                {COMMAND_VIEW,COMMAND_PRINT},
                {COMMAND_VIEW,COMMAND_PRINT},
                {COMMAND_VIEW,COMMAND_PRINT}
            },
            {//REKLAME
                {COMMAND_VIEW,COMMAND_DELETE,COMMAND_UPDATE,COMMAND_PRINT},
                {COMMAND_VIEW,COMMAND_DELETE,COMMAND_UPDATE,COMMAND_PRINT},
                {COMMAND_VIEW,COMMAND_UPDATE,COMMAND_PRINT},
                {COMMAND_VIEW,COMMAND_PRINT},
                {COMMAND_VIEW,COMMAND_PRINT},
                
                {COMMAND_VIEW,COMMAND_PRINT},
                {COMMAND_VIEW,COMMAND_PRINT},
                {COMMAND_VIEW,COMMAND_PRINT},
                {COMMAND_VIEW,COMMAND_PRINT},
                {COMMAND_VIEW,COMMAND_PRINT},
                {COMMAND_VIEW,COMMAND_PRINT},
                
                {COMMAND_VIEW,COMMAND_PRINT},
                {COMMAND_VIEW,COMMAND_PRINT},
                {COMMAND_VIEW,COMMAND_PRINT},
                {COMMAND_VIEW,COMMAND_PRINT}
            }
        }
    };
    
    
    public static String getStrCommand(int command){
        if((command<0) || (command > strCommand.length) ){
            System.out.println(" ERR: getStrCommand - commmand out of range");
            return "";
        }
        return strCommand[command];
        
    }
    
    public static boolean existObject(int g1, int g2, int objIdx){
        if( (g1<0) || (g1> titleG1.length)){
            System.out.println(" ERR: composeCode g1 out of range");
            return false;
        }
        
        if((g2<0) || (g2 > (titleG2[g1]).length))  {
            System.out.println(" ERR: composeCode g2 out of range");
            return false;
        }
        
        if((objIdx<0) || (objIdx> (objectTitles[g1][g2]).length)){
            System.out.println(" ERR: composeCode objIdx out of range");
            return false;
        }
        
        return true;
    }
    
    public static int composeCode(int g1, int g2, int objIdx, int command) {
        if(!existObject(g1,g2, objIdx))
            return -1;
        
        if((command<0) || (command > strCommand.length)){
            System.out.println(" ERR: composeCode commmand out of range");
            return -1;
        }
        
        if(!privExistCommand(g1,g2, objIdx, command)){
            System.out.println(" ERR: composeCode commmand out not exist on object "+
            getTitleGroup1(g1)+"-"+getTitleGroup2(g2)+"-"+getTitleObject(objIdx));
            return -1;
        }
        
        return (g1 << SHIFT_CODE_G1) + (g2 << SHIFT_CODE_G2) + (objIdx << SHIFT_CODE_OBJ ) + command;
    }
    
    public static int composeCode(int objCode, int command) {
        if((command<0) || (command > strCommand.length) ){
            System.out.println(" ERR: composeCode commmand out of range");
            return -1;
        }
        //System.out.println("objCode + command ="+objCode + command);
        return objCode + command;
    }
    
    public static int composeObjCode(int g1, int g2, int objIdx) {
        if(!existObject(g1,g2, objIdx))
            return -1;
        
        return (g1 << SHIFT_CODE_G1) + (g2 << SHIFT_CODE_G2) + (objIdx << SHIFT_CODE_OBJ);
    }
    
   public static int composeObjCode(int g1, int g2) {
        if ((g1 < 0) || (g1 > titleG1.length)) {
            System.out.println(" ERR: composeCode g1 out of range");
            return -1;
        }

        if ((g2 < 0) || (g2 > (titleG2[g1]).length)) {
            System.out.println(" ERR: composeCode g2 out of range");
            return -1;
        }

        return (g1 << SHIFT_CODE_G1) + (g2 << SHIFT_CODE_G2) ;
    }
    
      public static int composeObjCode(int g1) {
            if ((g1 < 0) || (g1 > titleG1.length)) {
                System.out.println(" ERR: composeCode g1 out of range");
                return -1;
            }

            return (g1 << SHIFT_CODE_G1) ;
        }    
    
    private static boolean privExistCommand(int g1, int g2, int objIdx, int command){
        for(int i=0; i< objectCommands[g1][g2][objIdx].length;i++){
            if(objectCommands[g1][g2][objIdx][i]==command)
                return true;
        }
        return false;
    }
    
    public static boolean existCommand(int g1, int g2, int objIdx, int command){
        if(!existObject(g1,g2, objIdx))
            return false;
        
        return privExistCommand(g1,g2, objIdx, command);
    }
    
    public static int getG1G2ObjIdx(int code){
        return (code & (FILTER_CODE_G1 + FILTER_CODE_G2 + FILTER_CODE_OBJ));
    }
    
    public static int getCommand(int code){
        return (code & FILTER_CODE_CMD);
    }
    
    public static int getIdxGroup1(int code){
        int g1 = (code & FILTER_CODE_G1) >> SHIFT_CODE_G1;
        if( (g1<0) || (g1> titleG1.length)){
            System.out.println(" ERR: getIdxGroup1 g1 on code out of range");
            return -1;
        }
        return g1;
    }
    
    public static String getTitleGroup1(int code){
        int g1 = getIdxGroup1(code);
        if(g1<0)
            return "";
        
        return titleG1[g1];
    }
    
    public static int getIdxGroup2(int code){
        int g1 = getIdxGroup1(code);
        if(g1<0)
            return -1;
        
        int g2 = (code & FILTER_CODE_G2) >> SHIFT_CODE_G2;
        if( (g2<0) || (g2> titleG2[g1].length)){
            System.out.println(" ERR: getIdxGroup2 g2 on code out of range");
            return -1;
        }
        return g2;
    }
    
    public static String getTitleGroup2(int code){
        int g1 = getIdxGroup1(code);
        if(g1<0)
            return "";
        
        int g2 = getIdxGroup2(code);
        if(g2<0)
            return "";
        
        return titleG2[g1][g2];
    }
    
    public static int getIdxObject(int code){
        int g1 = getIdxGroup1(code);
        if(g1<0)
            return -1;
        
        int g2 = getIdxGroup2(code);
        if(g2<0)
            return -1;
        
        int oidx = (code & FILTER_CODE_OBJ) >> SHIFT_CODE_OBJ;
        if( (oidx<0) || (oidx> objectTitles[g1][g2].length)){
            System.out.println(" ERR: getIdxObject, oidx on code out of range");
            return -1;
        }
        return oidx;
    }
    
    public static String getTitleObject(int code){
        int g1 = getIdxGroup1(code);
        if(g1<0)
            return "";
        
        int g2 = getIdxGroup2(code);
        if(g2<0)
            return "";
        
        int oidx = getIdxObject(code);
        if(oidx<0)
            return "";
        
        return objectTitles[g1][g2][oidx];
    }
    
    /*
     * parse privobj code into title/string of g1, g2, objidx and command
     * return Vector of String: 0=g1, 1=g, 2=objIdx, 3=command, 4=Integer error code (0=false, -1=falses),
     *
     */
    public static Vector parseStringCode(int code){
        Vector titleCodes= new Vector(4,1);
        titleCodes.add(new String(""));
        titleCodes.add(new String(""));
        titleCodes.add(new String(""));
        titleCodes.add(new String(""));
        titleCodes.add(new Integer(0));
        
        int g1 = getIdxGroup1(code);
        if(g1<0){
            titleCodes.set(0, "Invalid G1 Idx");
            titleCodes.set(4, new Integer(-1));
            return titleCodes;
        }
        titleCodes.set(0, titleG1[g1]);
        
        int g2 = getIdxGroup2(code);
        if(g2<0){
            titleCodes.set(1, "Invalid G2 Idx");
            titleCodes.set(4, new Integer(-1));
            return titleCodes;
        }
        titleCodes.set(1, titleG2[g1][g2]);
        
        int oidx = getIdxObject(code);
        if(oidx<0){
            titleCodes.set(2, "Invalid Obj. Idx");
            titleCodes.set(4, new Integer(-1));
            return titleCodes;
        }
        titleCodes.set(2, objectTitles[g1][g2][oidx]);
        
        int cmd = getCommand(code);
        if(cmd<0){
            titleCodes.set(3, "Invalid Command");
            titleCodes.set(4, new Integer(-1));
            return titleCodes;
        }
        titleCodes.set(3, strCommand[cmd]);
        
        return titleCodes;
    }
    
}
