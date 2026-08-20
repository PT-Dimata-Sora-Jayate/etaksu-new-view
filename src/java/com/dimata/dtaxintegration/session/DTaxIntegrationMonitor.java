/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.dimata.dtaxintegration.session;

import com.dimata.dtaxintegration.entity.bi.PajakTypeDetail;
import com.dimata.dtaxintegration.entity.bi.PstPajakTypeDetail;
import com.dimata.dtaxintegration.entity.bi.SearchDataPajak;
import com.dimata.dtaxintegration.entity.inquery.Bphtb;
import com.dimata.dtaxintegration.entity.inquery.BphtbIprotax;
import com.dimata.dtaxintegration.entity.inquery.InqueryProses;
import com.dimata.dtaxintegration.entity.inquery.Payment;
import com.dimata.dtaxintegration.entity.inquery.Pbb;
import com.dimata.dtaxintegration.entity.inquery.PbbIprotax;
import com.dimata.dtaxintegration.entity.inquery.PstPbbIprotax;
import com.dimata.dtaxintegration.entity.inquery.Retribusi;
import com.dimata.dtaxintegration.entity.inquery.Simpatda;
import com.dimata.dtaxintegration.entity.laporan.LaporanPayment;
import com.dimata.dtaxintegration.entity.loghistory.LogHistoryTransaksi;
import com.dimata.dtaxintegration.entity.loghistory.PstLogHistoryTransaksi;
import com.dimata.dtaxintegration.entity.payment.AllPayment;
import com.dimata.dtaxintegration.entity.payment.PaymentAbt;
import com.dimata.dtaxintegration.entity.payment.PaymentAbtforAbtH;
import com.dimata.dtaxintegration.entity.payment.PaymentAbtforOpenAbt;
import com.dimata.dtaxintegration.entity.payment.PaymentBphtb;
import com.dimata.dtaxintegration.entity.payment.PaymentBphtbIprotax;
import com.dimata.dtaxintegration.entity.payment.PaymentJalan;
import com.dimata.dtaxintegration.entity.payment.PaymentJalanforJalanH;
import com.dimata.dtaxintegration.entity.payment.PaymentJalanforOpenJalan;
import com.dimata.dtaxintegration.entity.payment.PaymentParkir;
import com.dimata.dtaxintegration.entity.payment.PaymentParkirforOpenParkir;
import com.dimata.dtaxintegration.entity.payment.PaymentParkirforParkirH;
import com.dimata.dtaxintegration.entity.payment.PaymentPbb;
import com.dimata.dtaxintegration.entity.payment.PaymentPbbIprotax;
import com.dimata.dtaxintegration.entity.payment.PaymentPhr;
import com.dimata.dtaxintegration.entity.payment.PaymentPhrforOpenPhr;
import com.dimata.dtaxintegration.entity.payment.PaymentPhrforPhrH;
import com.dimata.dtaxintegration.entity.payment.PaymentReklame;
import com.dimata.dtaxintegration.entity.payment.PaymentReklameforOpenReklame;
import com.dimata.dtaxintegration.entity.payment.PaymentReklameforReklameH;
import com.dimata.dtaxintegration.entity.payment.PaymentRetribusi;
import com.dimata.dtaxintegration.entity.payment.PstPaymentAbt;
import com.dimata.dtaxintegration.entity.payment.PstPaymentAbtAll;
import com.dimata.dtaxintegration.entity.payment.PstPaymentAbtforAbtH;
import com.dimata.dtaxintegration.entity.payment.PstPaymentAbtforOpenAbt;
import com.dimata.dtaxintegration.entity.payment.PstPaymentBphtb;
import com.dimata.dtaxintegration.entity.payment.PstPaymentBphtbIprotax;
import com.dimata.dtaxintegration.entity.payment.PstPaymentJalan;
import com.dimata.dtaxintegration.entity.payment.PstPaymentJalanAll;
import com.dimata.dtaxintegration.entity.payment.PstPaymentJalanforJalanH;
import com.dimata.dtaxintegration.entity.payment.PstPaymentJalanforOpenJalan;
import com.dimata.dtaxintegration.entity.payment.PstPaymentParkir;
import com.dimata.dtaxintegration.entity.payment.PstPaymentParkirAll;
import com.dimata.dtaxintegration.entity.payment.PstPaymentParkirforOpenParkir;
import com.dimata.dtaxintegration.entity.payment.PstPaymentParkirforParkirH;
import com.dimata.dtaxintegration.entity.payment.PstPaymentPbb;
import com.dimata.dtaxintegration.entity.payment.PstPaymentPbbHistory;
import com.dimata.dtaxintegration.entity.payment.PstPaymentPbbIprotax;
import com.dimata.dtaxintegration.entity.payment.PstPaymentPhr;
import com.dimata.dtaxintegration.entity.payment.PstPaymentPhrAll;
import com.dimata.dtaxintegration.entity.payment.PstPaymentPhrforOpenPhr;
import com.dimata.dtaxintegration.entity.payment.PstPaymentPhrforPhrH;
import com.dimata.dtaxintegration.entity.payment.PstPaymentReklame;
import com.dimata.dtaxintegration.entity.payment.PstPaymentReklameAll;
import com.dimata.dtaxintegration.entity.payment.PstPaymentReklameforOpenReklame;
import com.dimata.dtaxintegration.entity.payment.PstPaymentReklameforReklameH;
import com.dimata.dtaxintegration.entity.payment.PstPaymentRetribusi;
import com.dimata.dtaxintegration.entity.tagihan.TagihanDelete;
import com.dimata.dtaxintegration.entity.tagihan.TagihanInsert;
import com.dimata.qdep.db.DBException;
import com.dimata.qdep.db.DBHandler;
import com.dimata.qdep.db.DBResultSet;
import com.dimata.qdep.form.FRMHandler;
import com.dimata.util.Formater;
import com.dimata.webclient.AppSetting;
import com.dimata.webclient.EchoLaporanPaymentDetail;
import com.dimata.webclient.EchoLaporanPaymentDetailSetelahNoBukti;
import com.dimata.webclient.EchoTagihanDeleteById;
import com.dimata.webclient.EchoTagihanInsert;
import com.dimata.webclient.Inquery;
import com.dimata.wpupload.entity.esptpd.PstESPTPD;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.Vector;


public class DTaxIntegrationMonitor implements Runnable {

    /**
     * @return the logErorPosting
     */
    public static String getLogErorPosting() {
        return logErorPosting;
    }

    /**
     * @param aLogErorPosting the logErorPosting to set
     */
    public static void setLogErorPosting(String aLogErorPosting) {
        logErorPosting = aLogErorPosting;
    }
    private boolean updateFinish=false;
    private long sleepTimeMinute=(1*3600); //menit per 6 jam
    public static String massage="";
    private static String logErorPosting="";
    Inquery inquery = new Inquery();
    public DTaxIntegrationMonitor() {

    }

    public void run() {

        System.out.println("start .... ");

    
        while (DTaxIntegrationManager.running) {
            try {
               Date newDay=new Date();
               String startDate = Formater.formatDate(newDay,"yyyy-MM-dd");
               switch (AppSetting.TYPE_APP_BACKOFFICE_AUTOMATIS) {
                    case AppSetting.APP_OPEN_PHR:
//                        inputPaymentPHRforOpenPHR(startDate,"");
//                        break;
//                    case AppSetting.APP_PHRH:
//                        inputPaymentPHRforPhrH(startDate,"");
//                        break;
//                    default:
                        //inputPaymentPHR(startDate,"");
                        inputPaymentABT(startDate,"");
                        inputPaymentJALAN(startDate,"");
                        inputPaymentREKLAME(startDate,"");
                        inputPaymentPARKIR(startDate,"");
                        break;
                }
               
               Thread.sleep((long) (2 * 60000));//milisecond tiap 4 jam = 240 menit
               
            } catch (Exception e) {
                System.out.println("Interrupted " + e);
            }
        }
        DTaxIntegrationManager.running=false;
        System.out.println("stop .... ");
        DTaxIntegrationManager.codeProses = "00";
    }
    
   public void prosesSimpatda(String var) {
       
            String[] splits = var.split(",");
            int count=0;
            String idTagihan="";
            String tahun="";
            String bulan="";
            String jumlah="";
            String idkey="";
            for(String asset: splits){
                if(asset!=""){
                       String[] splitsDua = asset.split(";");
                       for(String value: splitsDua){
                           count=count+1;
                           if(count==1){
                               idTagihan=value;
                           }
                           if(count==2){
                               tahun=value;
                           }
                           if(count==3){
                               bulan=value;
                           }
                           if(count==4){
                               //idkey=value;
                               jumlah=value;
                           }
                           if(count==5){
                               
                               String whereSent= " WHERE no_tagihan='"+idTagihan+"' AND bulan='"+bulan+"' AND tahun='"+tahun+"' AND jum_tagihan='"+jumlah+"'";
                               sentSimpatda(whereSent);
                               count=0;
                           }
                       } 
                }
            }
    }
   
   /**
    * get tagihan ABT
    * @param var 
    */
   public void prosesSimpatdaAbtByid(String var) {
       String whereSent= " WHERE no_tagihan='"+var+"'";
       sentSimpatda(whereSent);
    }
   public void prosesSimpatdaParkir(String var) {
       
            String[] splits = var.split(",");
            int count=0;
            String idTagihan="";
            String tahun="";
            String bulan="";
            String jumlah="";
            String idkey="";
            for(String asset: splits){
                if(asset!=""){
                       String[] splitsDua = asset.split(";");
                       for(String value: splitsDua){
                           count=count+1;
                           if(count==1){
                               idTagihan=value;
                           }
                           if(count==2){
                               tahun=value;
                           }
                           if(count==3){
                               bulan=value;
                           }
                           if(count==4){
                               //idkey=value;
                               jumlah=value;
                           }
                           if(count==5){
                               
                               String whereSent= " WHERE no_tagihan='"+idTagihan+"' AND bulan='"+bulan+"' AND tahun='"+tahun+"' AND jum_tagihan='"+jumlah+"'";
                               sentSimpatdaParkir(whereSent);
                               count=0;
                           }
                       } 
                }
            }
    }
   
   /**
    * upload tagihan parkit pada bank
    * @param var 
    */
   public void prosesSimpatdaParkirById(String var) {
       String whereSent= " WHERE no_tagihan='"+var+"'";
       sentSimpatdaParkir(whereSent);
    }
   
    public void prosesSimpatdaReklame(String var) {
       
            String[] splits = var.split(",");
            int count=0;
            String idTagihan="";
            String tahun="";
            String bulan="";
            String jumlah="";
            String idkey="";
            for(String asset: splits){
                if(asset!=""){
                       String[] splitsDua = asset.split(";");
                       for(String value: splitsDua){
                           count=count+1;
                           if(count==1){
                               idTagihan=value;
                           }
                           if(count==2){
                               tahun=value;
                           }
                           if(count==3){
                               bulan=value;
                           }
                           if(count==4){
                               //idkey=value;
                               jumlah=value;
                           }
                           if(count==5){
                               
                               String whereSent= " WHERE no_tagihan='"+idTagihan+"' AND bulan='"+bulan+"' AND tahun='"+tahun+"' AND jumlah_tagihan='"+jumlah+"'";
                               sentSimpatdaReklame(whereSent);
                               count=0;
                           }
                       } 
                }
            }
    }
    
    /**
     * upload tagihan reklame pada bank
     * @param var -> nomer tagihan
     */
    public void prosesSimpatdaReklameByid(String var) {
       String whereSent= " AND no_tagihan='"+var+"'";
       sentSimpatdaReklame(whereSent);
    }
    
    public void prosesSimpatdaJalan(String var) {
       
            String[] splits = var.split(",");
            int count=0;
            String idTagihan="";
            String tahun="";
            String bulan="";
            String jumlah="";
            String idkey="";
            for(String asset: splits){
                if(asset!=""){
                       String[] splitsDua = asset.split(";");
                       for(String value: splitsDua){
                           count=count+1;
                           if(count==1){
                               idTagihan=value;
                           }
                           if(count==2){
                               tahun=value;
                           }
                           if(count==3){
                               bulan=value;
                           }
                           if(count==4){
                               //idkey=value;
                               jumlah=value;
                           }
                           if(count==5){
                               
                               String whereSent= " WHERE kode_pembayaran='"+idTagihan+"' AND bulan='"+bulan+"' AND tahun='"+tahun+"' AND jumlah_tagihan='"+jumlah+"'";
                               sentJalan(whereSent);
                               count=0;
                           }
                       } 
                }
            }
    }
    /**
     * upload tagihan penerangan jalan
     * @param var -> id tagihan
     */
    public void prosesSimpatdaJalanById(String var) {
       String whereSent= " WHERE kode_pembayaran='"+var+"'";
       sentJalan(whereSent);
    }
   
    public synchronized void prosesSimpatdaOpenPhr(String var) {
        String[] splits = var.split(",");
        int count=0;
        String idTagihan="";
        String tahun="";
        String bulan="";
        String jumlah="";
        String idkey="";
        for(String asset: splits){
            if(asset!=""){
            String[] splitsDua = asset.split(";");
                for(String value: splitsDua){
                    count=count+1;
                    if(count==1){
                        idTagihan=value;
                    }
                    if(count==2){
                        tahun=value;
                    }
                    if(count==3){
                        bulan=value;
                    }
                    if(count==4){
                        idkey=value;
                    }
                    if(count==5){
                        jumlah=value;
                        String whereSent= " WHERE sNoId='"+idTagihan+"'";
                        sentSimpatdaOpenPhr(whereSent);
                        count=0;
                    }
                } 
            }
        }
    }
    //27-11-2019 => 2017132
    public synchronized void prosesSimpatdaOpenAbt(String var) {
        String[] splits = var.split(",");
        int count=0;
        String idTagihan="";
        String tahun="";
        String bulan="";
        String jumlah="";
        String idkey="";
        for(String asset: splits){
            if(asset!=""){
            String[] splitsDua = asset.split(";");
                for(String value: splitsDua){
                    count=count+1;
                    if(count==1){
                        idTagihan=value;
                    }
                    if(count==2){
                        tahun=value;
                    }
                    if(count==3){
                        bulan=value;
                    }
                    if(count==4){
                        idkey=value;
                    }
                    if(count==5){
                        jumlah=value;
                        String whereSent= " WHERE sNoId='"+idTagihan+"'";
                        sentSimpatdaOpenPhr(whereSent);
                        count=0;
                    }
                } 
            }
        }
    }
    //28-11-2019 => 2017132
    public synchronized void prosesSimpatdaOpenParkir(String var) {
        String[] splits = var.split(",");
        int count=0;
        String idTagihan="";
        String tahun="";
        String bulan="";
        String jumlah="";
        String idkey="";
        for(String asset: splits){
            if(asset!=""){
            String[] splitsDua = asset.split(";");
                for(String value: splitsDua){
                    count=count+1;
                    if(count==1){
                        idTagihan=value;
                    }
                    if(count==2){
                        tahun=value;
                    }
                    if(count==3){
                        bulan=value;
                    }
                    if(count==4){
                        idkey=value;
                    }
                    if(count==5){
                        jumlah=value;
                        String whereSent= " WHERE sNoId='"+idTagihan+"'";
                        sentSimpatdaOpenPhr(whereSent);
                        count=0;
                    }
                } 
            }
        }
    }
    //28-11-2019 => 2017132
    public synchronized void prosesSimpatdaOpenReklame(String var) {
        String[] splits = var.split(",");
        int count=0;
        String idTagihan="";
        String tahun="";
        String bulan="";
        String jumlah="";
        String idkey="";
        for(String asset: splits){
            if(asset!=""){
            String[] splitsDua = asset.split(";");
                for(String value: splitsDua){
                    count=count+1;
                    if(count==1){
                        idTagihan=value;
                    }
                    if(count==2){
                        tahun=value;
                    }
                    if(count==3){
                        bulan=value;
                    }
                    if(count==4){
                        idkey=value;
                    }
                    if(count==5){
                        jumlah=value;
                        String whereSent= " WHERE sNoId='"+idTagihan+"'";
                        sentSimpatdaOpenPhr(whereSent);
                        count=0;
                    }
                } 
            }
        }
    }
    //28-11-2019 => 2017132
    public synchronized void prosesSimpatdaOpenJalan(String var) {
        String[] splits = var.split(",");
        int count=0;
        String idTagihan="";
        String tahun="";
        String bulan="";
        String jumlah="";
        String idkey="";
        for(String asset: splits){
            if(asset!=""){
            String[] splitsDua = asset.split(";");
                for(String value: splitsDua){
                    count=count+1;
                    if(count==1){
                        idTagihan=value;
                    }
                    if(count==2){
                        tahun=value;
                    }
                    if(count==3){
                        bulan=value;
                    }
                    if(count==4){
                        idkey=value;
                    }
                    if(count==5){
                        jumlah=value;
                        String whereSent= " WHERE sNoId='"+idTagihan+"'";
                        sentSimpatdaOpenPhr(whereSent);
                        count=0;
                    }
                } 
            }
        }
    }
    
    
    public synchronized void prosesSimpatdaPhrH(String var) {
        String[] splits = var.split(",");
        int count=0;
        String idTagihan="";
        String tahun="";
        String bulan="";
        String jumlah="";
        String idkey="";
        for(String asset: splits){
            if(asset!=""){
            String[] splitsDua = asset.split(";");
                for(String value: splitsDua){
                    count=count+1;
                    if(count==1){
                        idTagihan=value;
                    }
                    if(count==2){
                        tahun=value;
                    }
                    if(count==3){
                        bulan=value;
                    }
                    if(count==4){
                        idkey=value;
                    }
                    if(count==5){
                        jumlah=value;
                        String whereSent= " WHERE kode_id='"+idTagihan+"'";
                        sentSimpatdaPhrH(whereSent);
                        count=0;
                    }
                } 
            }
        }
    }
    
    //27-11-2019 => 2017132
    public synchronized void prosesSimpatdaAbtH(String var) {
        String[] splits = var.split(",");
        int count=0;
        String idTagihan="";
        String tahun="";
        String bulan="";
        String jumlah="";
        String idkey="";
        for(String asset: splits){
            if(asset!=""){
            String[] splitsDua = asset.split(";");
                for(String value: splitsDua){
                    count=count+1;
                    if(count==1){
                        idTagihan=value;
                    }
                    if(count==2){
                        tahun=value;
                    }
                    if(count==3){
                        bulan=value;
                    }
                    if(count==4){
                        idkey=value;
                    }
                    if(count==5){
                        jumlah=value;
                        String whereSent= " WHERE kode_id='"+idTagihan+"'";
                        sentSimpatdaPhrH(whereSent);
                        count=0;
                    }
                } 
            }
        }
    }
    //28-11-2019 => 2017132
    public synchronized void prosesSimpatdaParkirH(String var) {
        String[] splits = var.split(",");
        int count=0;
        String idTagihan="";
        String tahun="";
        String bulan="";
        String jumlah="";
        String idkey="";
        for(String asset: splits){
            if(asset!=""){
            String[] splitsDua = asset.split(";");
                for(String value: splitsDua){
                    count=count+1;
                    if(count==1){
                        idTagihan=value;
                    }
                    if(count==2){
                        tahun=value;
                    }
                    if(count==3){
                        bulan=value;
                    }
                    if(count==4){
                        idkey=value;
                    }
                    if(count==5){
                        jumlah=value;
                        String whereSent= " WHERE kode_id='"+idTagihan+"'";
                        sentSimpatdaPhrH(whereSent);
                        count=0;
                    }
                } 
            }
        }
    }
    //28-11-2019 => 2017132
    public synchronized void prosesSimpatdaReklameH(String var) {
        String[] splits = var.split(",");
        int count=0;
        String idTagihan="";
        String tahun="";
        String bulan="";
        String jumlah="";
        String idkey="";
        for(String asset: splits){
            if(asset!=""){
            String[] splitsDua = asset.split(";");
                for(String value: splitsDua){
                    count=count+1;
                    if(count==1){
                        idTagihan=value;
                    }
                    if(count==2){
                        tahun=value;
                    }
                    if(count==3){
                        bulan=value;
                    }
                    if(count==4){
                        idkey=value;
                    }
                    if(count==5){
                        jumlah=value;
                        String whereSent= " WHERE kode_id='"+idTagihan+"'";
                        sentSimpatdaPhrH(whereSent);
                        count=0;
                    }
                } 
            }
        }
    }
    //28-11-2019 => 2017132
    public synchronized void prosesSimpatdaJalanH(String var) {
        String[] splits = var.split(",");
        int count=0;
        String idTagihan="";
        String tahun="";
        String bulan="";
        String jumlah="";
        String idkey="";
        for(String asset: splits){
            if(asset!=""){
            String[] splitsDua = asset.split(";");
                for(String value: splitsDua){
                    count=count+1;
                    if(count==1){
                        idTagihan=value;
                    }
                    if(count==2){
                        tahun=value;
                    }
                    if(count==3){
                        bulan=value;
                    }
                    if(count==4){
                        idkey=value;
                    }
                    if(count==5){
                        jumlah=value;
                        String whereSent= " WHERE kode_id='"+idTagihan+"'";
                        sentSimpatdaPhrH(whereSent);
                        count=0;
                    }
                } 
            }
        }
    }
   
    /**
     * get tagihan ABT
     * @param where 
     */
    public void sentSimpatda(String where) {
        
            try {
                 try{
                       //proses query and sent simpatda ke server
                        Vector vSimpatda = new Vector();
                        vSimpatda=SessSimpatda.getListSimpatda(where);
                        /*
                         *  
                         *  id --> sNoId   
                            nama --> sNama   
                            jum_tagihan --> jum_tagihan   
                            instansi --> sInstansi: PHR_GIANYAR   
                            Alamat --> sKet_1   
                            Bulan --> sKet_2
                            Tahun --> sKet_3   
                            Pokok --> sKet_4   
                            Denda --> sKet_5   
                            No SSPD --> sKet_6   
                            Keterangan --> sKet_7

                         */
                        EchoTagihanInsert echo = new EchoTagihanInsert();
                        if(vSimpatda.size()>0){
                            for (int i = 0; i < vSimpatda.size(); i++) {
                                    Simpatda simpatda = (Simpatda) vSimpatda.get(i);
                                    
                                    TagihanInsert tagihanInsert = new TagihanInsert();
                                    tagihanInsert.setsUser(AppSetting.USERNAME_ABT);//1
                                    tagihanInsert.setSPassword(AppSetting.PWD_ABT);//2
                                    tagihanInsert.setSNoId(""+simpatda.getId());//3
                                    tagihanInsert.setSNama(""+simpatda.getNamaSimpatda());//4
                                    tagihanInsert.setJumTagihan(Double.valueOf(simpatda.getJumlahPajakSimpatda()));//5
                                    tagihanInsert.setSInstansi(AppSetting.INSTANSI_ABT);//6
                                    tagihanInsert.setSKet_1(""+simpatda.getNpwpd());//ALAMAT//7
                                    tagihanInsert.setSKet_2(""+simpatda.getJenisUsaha());//BULAN//8
                                    tagihanInsert.setSKet_3(""+simpatda.getTahunSimpatda());//TAHUN//9
                                    tagihanInsert.setSKet_4(""+simpatda.getBulanSimpatda());//POKOK//10
                                    tagihanInsert.setSKet_5(""+simpatda.getNamaPemilik());//11
                                    tagihanInsert.setSKet_6(""+simpatda.getAlamat());//12
                                    tagihanInsert.setSKet_7(""+simpatda.getPokok());//13
                                    tagihanInsert.setSKet_8(""+simpatda.getDenda());//14
                                    tagihanInsert.setSKet_9(""+simpatda.getKeterangan());
                                    tagihanInsert.setSKet_10("");
                                    tagihanInsert.setSKet_11("");
                                    tagihanInsert.setSKet_12("");
                                    tagihanInsert.setSKet_13("");
                                    
                                    String resp_code ="";
                                    ///cek apakah di history
                                    boolean cekHistory=false;
                                    //cekHistory = SessSimpatda.check(simpatda.getId(),simpatda.getTahunSimpatda(),simpatda.getJumlahPajakSimpatda(),simpatda.getBulanSimpatda(),simpatda.getInstansi());
                                    //jika history datanya tidak berubah dan tidak ada di history insertkan (false)
                                    if(!cekHistory){
                                        resp_code = echo.action(tagihanInsert);
                                        massage="Insert ID "+simpatda.getNpwpd()+" Proses : "+resp_code;
                                        if(resp_code.equals("00")){
                                            //insert history
                                            LogHistoryTransaksi logHistory = new LogHistoryTransaksi();
                                            logHistory.setId(simpatda.getId());
                                            logHistory.setNama(simpatda.getNamaSimpatda());
                                            if(!simpatda.getJumlahPajakSimpatda().equals("")){
                                                logHistory.setJumlahPajak(Double.valueOf(simpatda.getJumlahPajakSimpatda()));
                                            }else{
                                                logHistory.setJumlahPajak(0);
                                            }
                                            logHistory.setTahun(simpatda.getTahunSimpatda());
                                            logHistory.setBulan(simpatda.getBulanSimpatda());
                                            logHistory.setInstansi(simpatda.getInstansi());
                                            if(!simpatda.getDenda().equals("")){
                                                logHistory.setDenda(Double.valueOf(simpatda.getDenda()));
                                            }else{
                                                logHistory.setDenda(0);
                                            }
                                            
                                            if(!simpatda.getPokok().equals("")){
                                                logHistory.setPokok(Double.valueOf(simpatda.getPokok()));
                                            }else{
                                                logHistory.setPokok(0);
                                            }
                                            logHistory.setAlamat(simpatda.getAlamat());
                                            
                                            long oid = PstLogHistoryTransaksi.insertExc(logHistory);
                                        }
                                    }
                            }
                        }
                 }  catch (Exception e) {
                    System.out.println("Err Sent CDR :" + e);
                 }
            } catch (Exception e) {
                System.out.println("Err Err Sent CDR :" + e);
            }
    }
    
    /**
     * upload tagihan parkit pada bank
     * @param where 
     */
    public void sentSimpatdaParkir(String where) {
        
            try {
                 try{
                       //proses query and sent simpatda ke server
                        Vector vSimpatda = new Vector();
                        vSimpatda=SessSimpatda.getListParkir(where);
                        /*
                         *  
                         *  id --> sNoId   
                            nama --> sNama   
                            jum_tagihan --> jum_tagihan   
                            instansi --> sInstansi: PHR_GIANYAR   
                            Alamat --> sKet_1   
                            Bulan --> sKet_2
                            Tahun --> sKet_3   
                            Pokok --> sKet_4   
                            Denda --> sKet_5   
                            No SSPD --> sKet_6   
                            Keterangan --> sKet_7

                         */
                        EchoTagihanInsert echo = new EchoTagihanInsert();
                        if(vSimpatda.size()>0){
                            for (int i = 0; i < vSimpatda.size(); i++) {
                                    Simpatda simpatda = (Simpatda) vSimpatda.get(i);
                                    
                                    TagihanInsert tagihanInsert = new TagihanInsert();
                                    tagihanInsert.setsUser(AppSetting.USERNAME_PARKIR);//1
                                    tagihanInsert.setSPassword(AppSetting.PWD_PARKIR);//2
                                    tagihanInsert.setSNoId(""+simpatda.getId());//3
                                    tagihanInsert.setSNama(""+simpatda.getNamaSimpatda());//4
                                    tagihanInsert.setJumTagihan(Double.valueOf(simpatda.getJumlahPajakSimpatda()));//5
                                    tagihanInsert.setSInstansi(AppSetting.INSTANSI_PARKIR);//6
                                    tagihanInsert.setSKet_1(""+simpatda.getNpwpd());//ALAMAT//7
                                    tagihanInsert.setSKet_2(""+simpatda.getJenisUsaha());//BULAN//8
                                    tagihanInsert.setSKet_3(""+simpatda.getAlamat());//TAHUN//9
                                    tagihanInsert.setSKet_4(""+simpatda.getTahunSimpatda());//POKOK//10
                                    tagihanInsert.setSKet_5(""+simpatda.getBulanSimpatda());//11
                                    tagihanInsert.setSKet_6(""+simpatda.getJatuhTempo());//12
                                    tagihanInsert.setSKet_7(""+simpatda.getPokok());//13
                                    tagihanInsert.setSKet_8(""+simpatda.getTagihanAdmin());//14
                                    tagihanInsert.setSKet_9(""+simpatda.getDenda());
                                    tagihanInsert.setSKet_10(""+simpatda.getWaktu());
                                    tagihanInsert.setSKet_11(""+simpatda.getKeterangan());
                                    tagihanInsert.setSKet_12("");
                                    tagihanInsert.setSKet_13("");
                                    
                                    String resp_code ="";
                                    ///cek apakah di history
                                    boolean cekHistory=false;
                                    //cekHistory = SessSimpatda.check(simpatda.getId(),simpatda.getTahunSimpatda(),simpatda.getJumlahPajakSimpatda(),simpatda.getBulanSimpatda(),simpatda.getInstansi());
                                    //jika history datanya tidak berubah dan tidak ada di history insertkan (false)
                                    if(!cekHistory){
                                        resp_code = echo.action(tagihanInsert);
                                        massage="Insert ID "+simpatda.getNpwpd()+" Proses : "+resp_code;
                                        if(resp_code.equals("00")){
                                            //insert history
                                            LogHistoryTransaksi logHistory = new LogHistoryTransaksi();
                                            logHistory.setId(simpatda.getId());
                                            logHistory.setNama(simpatda.getNamaSimpatda());
                                            if(!simpatda.getJumlahPajakSimpatda().equals("")){
                                                logHistory.setJumlahPajak(Double.valueOf(simpatda.getJumlahPajakSimpatda()));
                                            }else{
                                                logHistory.setJumlahPajak(0);
                                            }
                                            logHistory.setTahun(simpatda.getTahunSimpatda());
                                            logHistory.setBulan(simpatda.getBulanSimpatda());
                                            logHistory.setInstansi(simpatda.getInstansi());
                                            if(!simpatda.getDenda().equals("")){
                                                logHistory.setDenda(Double.valueOf(simpatda.getDenda()));
                                            }else{
                                                logHistory.setDenda(0);
                                            }
                                            
                                            if(!simpatda.getPokok().equals("")){
                                                logHistory.setPokok(Double.valueOf(simpatda.getPokok()));
                                            }else{
                                                logHistory.setPokok(0);
                                            }
                                            logHistory.setAlamat(simpatda.getAlamat());
                                            
                                            long oid = PstLogHistoryTransaksi.insertExc(logHistory);
                                        }
                                    }
                            }
                        }
                 }  catch (Exception e) {
                    System.out.println("Err Sent CDR :" + e);
                 }
            } catch (Exception e) {
                System.out.println("Err Err Sent CDR :" + e);
            }
    }
    
    /**
     * upload tagihan reklame pada bank
     * @param where 
     */
    public void sentSimpatdaReklame(String where) {
        
            try {
                 try{
                       //proses query and sent simpatda ke server
                        Vector vSimpatda = new Vector();
                        vSimpatda=SessSimpatda.getTagihanReklame(where);
                        /*
                         *  
                         *  id --> sNoId   
                            nama --> sNama   
                            jum_tagihan --> jum_tagihan   
                            instansi --> sInstansi: PHR_GIANYAR   
                            Alamat --> sKet_1   
                            Bulan --> sKet_2
                            Tahun --> sKet_3   
                            Pokok --> sKet_4   
                            Denda --> sKet_5   
                            No SSPD --> sKet_6   
                            Keterangan --> sKet_7

                         */
                        EchoTagihanInsert echo = new EchoTagihanInsert();
                        if(vSimpatda.size()>0){
                            for (int i = 0; i < vSimpatda.size(); i++) {
                                    HashMap<String,String> simpatda = (HashMap) vSimpatda.get(i);
                                    
                                    TagihanInsert tagihanInsert = new TagihanInsert();
                                    tagihanInsert.setsUser(AppSetting.USERNAME_REKLAME);//1
                                    tagihanInsert.setSPassword(AppSetting.PWD_REKLAME);//2
                                    tagihanInsert.setSNoId(""+simpatda.get("no_tagihan"));//3
                                    tagihanInsert.setSNama(""+simpatda.get("nama"));//4
                                    tagihanInsert.setJumTagihan(Double.valueOf(simpatda.get("jumlah_tagihan")));//5
                                    tagihanInsert.setSInstansi(AppSetting.INSTANSI_REKLAME);//6
                                    tagihanInsert.setSKet_1(""+simpatda.get("lokasi_rek"));//ALAMAT//7
                                    tagihanInsert.setSKet_2(""+simpatda.get("jenis_reklame"));//BULAN//8
                                    tagihanInsert.setSKet_3(""+simpatda.get("luas_reklame"));//TAHUN//9
                                    tagihanInsert.setSKet_4(""+simpatda.get("sisi"));//POKOK//10
                                    tagihanInsert.setSKet_5(""+simpatda.get("jumlah"));//11
                                    tagihanInsert.setSKet_6(""+simpatda.get("tanggal_mulai"));//12
                                    tagihanInsert.setSKet_7(""+simpatda.get("tanggal_selesai"));//13
                                    tagihanInsert.setSKet_8(""+simpatda.get("namaPemohon"));//14
                                    tagihanInsert.setSKet_9(""+simpatda.get("alamatPemohon"));
                                    tagihanInsert.setSKet_10(""+simpatda.get("tanggalDaftar"));
                                    tagihanInsert.setSKet_11(""+simpatda.get("tanggalPenetapan"));
                                    tagihanInsert.setSKet_12(""+simpatda.get("jenis_permohonan"));
                                    tagihanInsert.setSKet_13(""+simpatda.get("pokok"));
                                    tagihanInsert.setSKet_14(""+simpatda.get("denda"));
                                    tagihanInsert.setSKet_15(""+simpatda.get("keterangan"));
                                    
                                    String resp_code ="";
                                    ///cek apakah di history
                                    boolean cekHistory=false;
                                    //cekHistory = SessSimpatda.check(simpatda.getId(),simpatda.getTahunSimpatda(),simpatda.getJumlahPajakSimpatda(),simpatda.getBulanSimpatda(),simpatda.getInstansi());
                                    //jika history datanya tidak berubah dan tidak ada di history insertkan (false)
                                    if(!cekHistory){
                                        resp_code = echo.action(tagihanInsert);
                                        massage="Insert ID "+simpatda.get("npwpd")+" Proses : "+resp_code;
                                        if(resp_code.equals("00")){
                                            //insert history
                                            LogHistoryTransaksi logHistory = new LogHistoryTransaksi();
                                            logHistory.setId(simpatda.get("lokasi_rek"));
                                            logHistory.setNama(simpatda.get("nama"));
                                            if(!simpatda.get("no_tagihan").equals("")){
                                                logHistory.setJumlahPajak(Double.valueOf(simpatda.get("no_tagihan")));
                                            }else{
                                                logHistory.setJumlahPajak(0);
                                            }
                                            logHistory.setTahun(simpatda.get("tahun"));
                                            logHistory.setBulan(simpatda.get("bulan"));
                                            logHistory.setInstansi(simpatda.get("kode_instansi"));
                                            if(!simpatda.get("denda").equals("")){
                                                logHistory.setDenda(Double.valueOf(simpatda.get("denda")));
                                            }else{
                                                logHistory.setDenda(0);
                                            }
                                            
                                            if(!simpatda.get("pokok").equals("")){
                                                logHistory.setPokok(Double.valueOf(simpatda.get("pokok")));
                                            }else{
                                                logHistory.setPokok(0);
                                            }
                                            logHistory.setAlamat(simpatda.get("alamatPemohon"));
                                            
                                            long oid = PstLogHistoryTransaksi.insertExc(logHistory);
                                        }
                                    }
                            }
                        }
                 }  catch (Exception e) {
                    System.out.println("Err Sent CDR :" + e);
                 }
            } catch (Exception e) {
                System.out.println("Err Err Sent CDR :" + e);
            }
    }
    
    /**
     * uploada tagihan pada bank
     * @param where 
     */
    public void sentJalan(String where) {
        
            try {
                 try{
                       //proses query and sent simpatda ke server
                        Vector vSimpatda = new Vector();
                        vSimpatda=SessSimpatda.getListJalan(where);
                        /*
                         *  
                         *  id --> sNoId   
                            nama --> sNama   
                            jum_tagihan --> jum_tagihan   
                            instansi --> sInstansi: PHR_GIANYAR   
                            Alamat --> sKet_1   
                            Bulan --> sKet_2
                            Tahun --> sKet_3   
                            Pokok --> sKet_4   
                            Denda --> sKet_5   
                            No SSPD --> sKet_6   
                            Keterangan --> sKet_7

                         */
                        EchoTagihanInsert echo = new EchoTagihanInsert();
                        if(vSimpatda.size()>0){
                            for (int i = 0; i < vSimpatda.size(); i++) {
                                    Simpatda simpatda = (Simpatda) vSimpatda.get(i);
                                    
                                    TagihanInsert tagihanInsert = new TagihanInsert();
                                    tagihanInsert.setsUser(AppSetting.USERNAME_JALAN);//1
                                    tagihanInsert.setSPassword(AppSetting.PWD_JALAN);//2
                                    tagihanInsert.setSNoId(""+simpatda.getId());//3
                                    tagihanInsert.setSNama(""+simpatda.getNamaSimpatda());//4
                                    tagihanInsert.setJumTagihan(Double.valueOf(simpatda.getJumlahPajakSimpatda()));//5
                                    tagihanInsert.setSInstansi(AppSetting.INSTANSI_JALAN);//6
                                    tagihanInsert.setSKet_1(""+simpatda.getNpwpd());//ALAMAT//7
                                    tagihanInsert.setSKet_2(""+simpatda.getJenisUsaha());//BULAN//8
                                    tagihanInsert.setSKet_3(""+simpatda.getAlamat());//TAHUN//9
                                    tagihanInsert.setSKet_4(""+simpatda.getTahunSimpatda());//POKOK//10
                                    tagihanInsert.setSKet_5(""+simpatda.getBulanSimpatda());//11
                                    tagihanInsert.setSKet_6(""+simpatda.getJatuhTempo());//12
                                    tagihanInsert.setSKet_7(""+simpatda.getPokok());//13
                                    tagihanInsert.setSKet_8(""+simpatda.getTagihanAdmin());//14
                                    tagihanInsert.setSKet_9(""+simpatda.getDenda());
                                    tagihanInsert.setSKet_10(""+simpatda.getWaktu());
                                    tagihanInsert.setSKet_11(""+simpatda.getKeterangan());
                                    tagihanInsert.setSKet_12("");
                                    tagihanInsert.setSKet_13("");
                                    
                                    String resp_code ="";
                                    ///cek apakah di history
                                    boolean cekHistory=false;
                                    //cekHistory = SessSimpatda.check(simpatda.getId(),simpatda.getTahunSimpatda(),simpatda.getJumlahPajakSimpatda(),simpatda.getBulanSimpatda(),simpatda.getInstansi());
                                    //jika history datanya tidak berubah dan tidak ada di history insertkan (false)
                                    if(!cekHistory){
                                        resp_code = echo.action(tagihanInsert);
                                        massage="Insert ID "+simpatda.getNpwpd()+" Proses : "+resp_code;
                                        if(resp_code.equals("00")){
                                            //insert history
                                            LogHistoryTransaksi logHistory = new LogHistoryTransaksi();
                                            logHistory.setId(simpatda.getId());
                                            logHistory.setNama(simpatda.getNamaSimpatda());
                                            if(!simpatda.getJumlahPajakSimpatda().equals("")){
                                                logHistory.setJumlahPajak(Double.valueOf(simpatda.getJumlahPajakSimpatda()));
                                            }else{
                                                logHistory.setJumlahPajak(0);
                                            }
                                            logHistory.setTahun(simpatda.getTahunSimpatda());
                                            logHistory.setBulan(simpatda.getBulanSimpatda());
                                            logHistory.setInstansi(simpatda.getInstansi());
                                            if(!simpatda.getDenda().equals("")){
                                                logHistory.setDenda(Double.valueOf(simpatda.getDenda()));
                                            }else{
                                                logHistory.setDenda(0);
                                            }
                                            
                                            if(!simpatda.getPokok().equals("")){
                                                logHistory.setPokok(Double.valueOf(simpatda.getPokok()));
                                            }else{
                                                logHistory.setPokok(0);
                                            }
                                            logHistory.setAlamat(simpatda.getAlamat());
                                            
                                            long oid = PstLogHistoryTransaksi.insertExc(logHistory);
                                        }
                                    }
                            }
                        }
                 }  catch (Exception e) {
                    System.out.println("Err Sent CDR :" + e);
                 }
            } catch (Exception e) {
                System.out.println("Err Err Sent CDR :" + e);
            }
    }
    
     public void sentSimpatdaOpenPhr(String where) {
        
            try {
                 try{
                       //proses query and sent simpatda ke server
                        Vector vSimpatda = new Vector();
                        vSimpatda=SessSimpatda.getListSimpatdaOpenPhr(where);
                        /*
                         *  
                         *  id --> sNoId   
                            nama --> sNama   
                            jum_tagihan --> jum_tagihan   
                            instansi --> sInstansi: PHR_GIANYAR   
                            Alamat --> sKet_1   
                            Bulan --> sKet_2
                            Tahun --> sKet_3   
                            Pokok --> sKet_4   
                            Denda --> sKet_5   
                            No SSPD --> sKet_6   
                            Keterangan --> sKet_7

                         */
                        EchoTagihanInsert echo = new EchoTagihanInsert();
                        if(vSimpatda.size()>0){
                            for (int i = 0; i < vSimpatda.size(); i++) {
                                    Simpatda simpatda = (Simpatda) vSimpatda.get(i);
                                    
                                    TagihanInsert tagihanInsert = new TagihanInsert();
                                    tagihanInsert.setsUser(AppSetting.USERNAME_PHR);//1
                                    tagihanInsert.setSPassword(AppSetting.PWD_PHR);//2
                                    tagihanInsert.setSNoId(""+simpatda.getId());//3
                                    tagihanInsert.setSNama(""+simpatda.getNamaSimpatda());//4
                                    tagihanInsert.setJumTagihan(Double.valueOf(simpatda.getJumlahPajakSimpatda()));//5
                                    tagihanInsert.setSInstansi(AppSetting.INSTANSI_PHR);//6
                                    tagihanInsert.setSKet_1(""+simpatda.getAlamat());//ALAMAT//7  //1
                                    tagihanInsert.setSKet_2(""+simpatda.getBulanSimpatda());//BULAN//8  //2
                                    tagihanInsert.setSKet_3(""+simpatda.getTahunSimpatda());//TAHUN//9  //3
                                    tagihanInsert.setSKet_4(""+simpatda.getPokok());//POKOK//10  //4
                                    tagihanInsert.setSKet_5(""+simpatda.getDenda());//11  //5
                                    tagihanInsert.setSKet_6(""+simpatda.getKeterangan());//12  //6
                                    tagihanInsert.setSKet_7(""+simpatda.getNpwpd());//13  //7
                                    tagihanInsert.setSKet_8(""+simpatda.getTanggalAwal());//14  //8
                                    tagihanInsert.setSKet_9(""+simpatda.getTanggalAkhir()); //9
                                    tagihanInsert.setSKet_10("");
                                    tagihanInsert.setSKet_11("");
                                    tagihanInsert.setSKet_12("");
                                    tagihanInsert.setSKet_13("");
                                    
                                    String resp_code ="";
                                    ///cek apakah di history
                                    boolean cekHistory=false;
                                    //cekHistory = SessSimpatda.check(simpatda.getId(),simpatda.getTahunSimpatda(),simpatda.getJumlahPajakSimpatda(),simpatda.getBulanSimpatda(),simpatda.getInstansi());
                                    //jika history datanya tidak berubah dan tidak ada di history insertkan (false)
                                    if(!cekHistory){
                                        resp_code = echo.action(tagihanInsert);
                                        massage="Insert ID "+simpatda.getNpwpd()+" Proses : "+resp_code;
                                        if(resp_code.equals("00")){
                                            //insert history
                                            LogHistoryTransaksi logHistory = new LogHistoryTransaksi();
                                            logHistory.setId(simpatda.getId());
                                            logHistory.setNama(simpatda.getNamaSimpatda());
                                            if(!simpatda.getJumlahPajakSimpatda().equals("")){
                                                logHistory.setJumlahPajak(Double.valueOf(simpatda.getJumlahPajakSimpatda()));
                                            }else{
                                                logHistory.setJumlahPajak(0);
                                            }
                                            logHistory.setTahun(simpatda.getTahunSimpatda());
                                            logHistory.setBulan(simpatda.getBulanSimpatda());
                                            logHistory.setInstansi(simpatda.getInstansi());
                                            //logHistory.set
                                            if(!simpatda.getDenda().equals("")){
                                                logHistory.setDenda(Double.valueOf(simpatda.getDenda()));
                                            }else{
                                                logHistory.setDenda(0);
                                            }
                                            
                                            if(!simpatda.getPokok().equals("")){
                                                logHistory.setPokok(Double.valueOf(simpatda.getPokok()));
                                            }else{
                                                logHistory.setPokok(0);
                                            }
                                            logHistory.setAlamat(simpatda.getAlamat());
                                            
                                            long oid = PstLogHistoryTransaksi.insertExc(logHistory);
                                        }
                                    }
                            }
                        }
                 }  catch (Exception e) {
                    System.out.println("Err Sent CDR :" + e);
                 }
            } catch (Exception e) {
                System.out.println("Err Err Sent CDR :" + e);
            }
    }
     
     
    public synchronized void sentSimpatdaPhrH(String where) {
            setLogErorPosting("");
            try {
                 try{
                       //proses query and sent simpatda ke server
                        Vector vSimpatda = new Vector();
                        vSimpatda=SessSimpatda.getListSimpatdaPhrH(where);
                        /* id --> sNoId   
                            nama --> sNama   
                            jum_tagihan --> jum_tagihan   
                            instansi --> sInstansi: PHR_GIANYAR   
                            Alamat --> sKet_1   
                            Bulan --> sKet_2
                            Tahun --> sKet_3   
                            Pokok --> sKet_4   
                            Denda --> sKet_5   
                            No SSPD --> sKet_6   
                            Keterangan --> sKet_7
                         */
                        EchoTagihanInsert echo = new EchoTagihanInsert();
                        if(vSimpatda.size()>0){
                            for (int i = 0; i < vSimpatda.size(); i++) {
                                    Simpatda simpatda = (Simpatda) vSimpatda.get(i);
                                    
                                    TagihanInsert tagihanInsert = new TagihanInsert();
                                    tagihanInsert.setsUser(AppSetting.USERNAME_PHR);//1
                                    tagihanInsert.setSPassword(AppSetting.PWD_PHR);//2
                                    tagihanInsert.setSNoId(""+simpatda.getId());//3
                                    tagihanInsert.setSNama(""+simpatda.getNamaSimpatda());//4
                                    tagihanInsert.setJumTagihan(Double.valueOf(simpatda.getJumlahPajakSimpatda()));//5
                                    tagihanInsert.setSInstansi(AppSetting.INSTANSI_PHR);//6
                                    tagihanInsert.setSKet_1(""+simpatda.getNpwpd());//ALAMAT//7  //1
                                    tagihanInsert.setSKet_2(""+simpatda.getJenisUsaha());//BULAN//8  //2
                                    tagihanInsert.setSKet_3(""+simpatda.getAlamat());//TAHUN//9  //3
                                    tagihanInsert.setSKet_4(""+simpatda.getBulanSimpatda());//POKOK//10  //4
                                    tagihanInsert.setSKet_5(""+simpatda.getTahunSimpatda());//11  //5
                                    tagihanInsert.setSKet_6(""+simpatda.getJatuhTempo());//12  //6
                                    tagihanInsert.setSKet_7(""+simpatda.getPokok());//13  //7
                                    tagihanInsert.setSKet_8(""+simpatda.getTagihanAdmin());//14  //8
                                    tagihanInsert.setSKet_9(""+simpatda.getDenda()); //9
                                    tagihanInsert.setSKet_10(""+simpatda.getWaktu());//10
                                    tagihanInsert.setSKet_11("");
                                    tagihanInsert.setSKet_12("");
                                    tagihanInsert.setSKet_13("");
                                    
                                    String resp_code ="";
                                    ///cek apakah di history
                                    boolean cekHistory=false;
                                    //cekHistory = SessSimpatda.check(simpatda.getId(),simpatda.getTahunSimpatda(),simpatda.getJumlahPajakSimpatda(),simpatda.getBulanSimpatda(),simpatda.getInstansi());
                                    //jika history datanya tidak berubah dan tidak ada di history insertkan (false)
                                    if(!cekHistory){
                                        resp_code = echo.action(tagihanInsert);
                                        massage="Insert ID "+simpatda.getNpwpd()+" Proses : "+resp_code;
                                        if(resp_code.equals("00")){
                                            //insert history
                                            setLogErorPosting(""+" Posting Data Pajak : "+" Berhasil");
                                            LogHistoryTransaksi logHistory = new LogHistoryTransaksi();
                                            logHistory.setId(simpatda.getId());
                                            logHistory.setNama(simpatda.getNamaSimpatda());
                                            if(!simpatda.getJumlahPajakSimpatda().equals("")){
                                                logHistory.setJumlahPajak(Double.valueOf(simpatda.getJumlahPajakSimpatda()));
                                            }else{
                                                logHistory.setJumlahPajak(0);
                                            }
                                            logHistory.setTahun(simpatda.getTahunSimpatda());
                                            logHistory.setBulan(simpatda.getBulanSimpatda());
                                            logHistory.setInstansi(simpatda.getInstansi());
                                            //logHistory.set
                                            if(!simpatda.getDenda().equals("")){
                                                logHistory.setDenda(Double.valueOf(simpatda.getDenda()));
                                            }else{
                                                logHistory.setDenda(0);
                                            }
                                            
                                            if(!simpatda.getPokok().equals("")){
                                                logHistory.setPokok(Double.valueOf(simpatda.getPokok()));
                                            }else{
                                                logHistory.setPokok(0);
                                            }
                                            logHistory.setAlamat(simpatda.getAlamat());
                                            
                                            long oid = PstLogHistoryTransaksi.insertExc(logHistory);
                                        }else{
                                            setLogErorPosting(""+" Posting Data Pajak : "+" Gagal");
                                        }
                                }
                            }
                        }
                 }  catch (Exception e) {
                    System.out.println("Err Sent CDR :" + e);
                    setLogErorPosting(""+" Posting Data Pajak : "+" Gagal "+e);
                 }
            } catch (Exception e) {
                System.out.println("Err Err Sent CDR :" + e);
                setLogErorPosting(""+" Posting Data Pajak : "+" Gagal "+e);
            }
    } 
     
     
    public void sentAutoOpenPhr(String where) {
        
            try {
                 try{
                       //proses query and sent simpatda ke server
                        Vector vSimpatda = new Vector();
                        vSimpatda=SessSimpatda.getListSimpatdaOpenPhrAuto(where);
                        /*
                         *  
                         *  id --> sNoId   
                            nama --> sNama   
                            jum_tagihan --> jum_tagihan   
                            instansi --> sInstansi: PHR_GIANYAR   
                            Alamat --> sKet_1   
                            Bulan --> sKet_2
                            Tahun --> sKet_3   
                            Pokok --> sKet_4   
                            Denda --> sKet_5   
                            No SSPD --> sKet_6   
                            Keterangan --> sKet_7

                         */
                        EchoTagihanInsert echo = new EchoTagihanInsert();
                        if(vSimpatda.size()>0){
                            for (int i = 0; i < vSimpatda.size(); i++) {
                                    Simpatda simpatda = (Simpatda) vSimpatda.get(i);
                                    
                                    TagihanInsert tagihanInsert = new TagihanInsert();
                                    tagihanInsert.setsUser(AppSetting.USERNAME_PHR);//1
                                    tagihanInsert.setSPassword(AppSetting.PWD_PHR);//2
                                    tagihanInsert.setSNoId(""+simpatda.getId());//3
                                    tagihanInsert.setSNama(""+simpatda.getNamaSimpatda());//4
                                    tagihanInsert.setJumTagihan(Double.valueOf(simpatda.getJumlahPajakSimpatda()));//5
                                    tagihanInsert.setSInstansi(AppSetting.INSTANSI_PHR);//6
                                    tagihanInsert.setSKet_1(""+simpatda.getAlamat());//ALAMAT//7  //1
                                    tagihanInsert.setSKet_2(""+simpatda.getBulanSimpatda());//BULAN//8  //2
                                    tagihanInsert.setSKet_3(""+simpatda.getTahunSimpatda());//TAHUN//9  //3
                                    tagihanInsert.setSKet_4(""+simpatda.getPokok());//POKOK//10  //4
                                    tagihanInsert.setSKet_5(""+simpatda.getDenda());//11  //5
                                    tagihanInsert.setSKet_6(""+simpatda.getKeterangan());//12  //6
                                    tagihanInsert.setSKet_7(""+simpatda.getNpwpd());//13  //7
                                    tagihanInsert.setSKet_8(""+simpatda.getTanggalAwal());//14  //8
                                    tagihanInsert.setSKet_9(""+simpatda.getTanggalAkhir()); //9
                                    tagihanInsert.setSKet_10("");
                                    tagihanInsert.setSKet_11("");
                                    tagihanInsert.setSKet_12("");
                                    tagihanInsert.setSKet_13("");
                                    
                                    String resp_code ="";
                                    ///cek apakah di history
                                    boolean cekHistory=false;
                                    //cekHistory = SessSimpatda.check(simpatda.getId(),simpatda.getTahunSimpatda(),simpatda.getJumlahPajakSimpatda(),simpatda.getBulanSimpatda(),simpatda.getInstansi());
                                    //jika history datanya tidak berubah dan tidak ada di history insertkan (false)
                                    if(!cekHistory){
                                        resp_code = echo.action(tagihanInsert);
                                        massage="Insert ID "+simpatda.getNpwpd()+" Proses : "+resp_code;
                                        if(resp_code.equals("00")){
                                            //insert history
                                            LogHistoryTransaksi logHistory = new LogHistoryTransaksi();
                                            logHistory.setId(simpatda.getId());
                                            logHistory.setNama(simpatda.getNamaSimpatda());
                                            if(!simpatda.getJumlahPajakSimpatda().equals("")){
                                                logHistory.setJumlahPajak(Double.valueOf(simpatda.getJumlahPajakSimpatda()));
                                            }else{
                                                logHistory.setJumlahPajak(0);
                                            }
                                            logHistory.setTahun(simpatda.getTahunSimpatda());
                                            logHistory.setBulan(simpatda.getBulanSimpatda());
                                            logHistory.setInstansi(simpatda.getInstansi());
                                            //logHistory.set
                                            if(!simpatda.getDenda().equals("")){
                                                logHistory.setDenda(Double.valueOf(simpatda.getDenda()));
                                            }else{
                                                logHistory.setDenda(0);
                                            }
                                            
                                            if(!simpatda.getPokok().equals("")){
                                                logHistory.setPokok(Double.valueOf(simpatda.getPokok()));
                                            }else{
                                                logHistory.setPokok(0);
                                            }
                                            logHistory.setAlamat(simpatda.getAlamat());
                                            
                                            long oid = PstLogHistoryTransaksi.insertExc(logHistory);
                                        }
                                    }
                            }
                        }
                 }  catch (Exception e) {
                    System.out.println("Err Sent CDR :" + e);
                 }
            } catch (Exception e) {
                System.out.println("Err Err Sent CDR :" + e);
            }
    } 
    //27-11-2019 => 2017132
    public void sentAutoOpenAbt(String where) {
        
            try {
                 try{
                       //proses query and sent simpatda ke server
                        Vector vSimpatda = new Vector();
                        vSimpatda=SessSimpatda.getListSimpatdaOpenAbtAuto(where);
                        /*
                         *  
                         *  id --> sNoId   
                            nama --> sNama   
                            jum_tagihan --> jum_tagihan   
                            instansi --> sInstansi: PHR_GIANYAR   
                            Alamat --> sKet_1   
                            Bulan --> sKet_2
                            Tahun --> sKet_3   
                            Pokok --> sKet_4   
                            Denda --> sKet_5   
                            No SSPD --> sKet_6   
                            Keterangan --> sKet_7

                         */
                        EchoTagihanInsert echo = new EchoTagihanInsert();
                        if(vSimpatda.size()>0){
                            for (int i = 0; i < vSimpatda.size(); i++) {
                                    Simpatda simpatda = (Simpatda) vSimpatda.get(i);
                                    
                                    TagihanInsert tagihanInsert = new TagihanInsert();
                                    tagihanInsert.setsUser(AppSetting.USERNAME_ABT);//1
                                    tagihanInsert.setSPassword(AppSetting.PWD_ABT);//2
                                    tagihanInsert.setSNoId(""+simpatda.getId());//3
                                    tagihanInsert.setSNama(""+simpatda.getNamaSimpatda());//4
                                    tagihanInsert.setJumTagihan(Double.valueOf(simpatda.getJumlahPajakSimpatda()));//5
                                    tagihanInsert.setSInstansi(AppSetting.INSTANSI_ABT);//6
                                    tagihanInsert.setSKet_1(""+simpatda.getAlamat());//ALAMAT//7  //1
                                    tagihanInsert.setSKet_2(""+simpatda.getBulanSimpatda());//BULAN//8  //2
                                    tagihanInsert.setSKet_3(""+simpatda.getTahunSimpatda());//TAHUN//9  //3
                                    tagihanInsert.setSKet_4(""+simpatda.getPokok());//POKOK//10  //4
                                    tagihanInsert.setSKet_5(""+simpatda.getDenda());//11  //5
                                    tagihanInsert.setSKet_6(""+simpatda.getKeterangan());//12  //6
                                    tagihanInsert.setSKet_7(""+simpatda.getNpwpd());//13  //7
                                    tagihanInsert.setSKet_8(""+simpatda.getTanggalAwal());//14  //8
                                    tagihanInsert.setSKet_9(""+simpatda.getTanggalAkhir()); //9
                                    tagihanInsert.setSKet_10("");
                                    tagihanInsert.setSKet_11("");
                                    tagihanInsert.setSKet_12("");
                                    tagihanInsert.setSKet_13("");
                                    
                                    String resp_code ="";
                                    ///cek apakah di history
                                    boolean cekHistory=false;
                                    //cekHistory = SessSimpatda.check(simpatda.getId(),simpatda.getTahunSimpatda(),simpatda.getJumlahPajakSimpatda(),simpatda.getBulanSimpatda(),simpatda.getInstansi());
                                    //jika history datanya tidak berubah dan tidak ada di history insertkan (false)
                                    if(!cekHistory){
                                        resp_code = echo.action(tagihanInsert);
                                        massage="Insert ID "+simpatda.getNpwpd()+" Proses : "+resp_code;
                                        if(resp_code.equals("00")){
                                            //insert history
                                            LogHistoryTransaksi logHistory = new LogHistoryTransaksi();
                                            logHistory.setId(simpatda.getId());
                                            logHistory.setNama(simpatda.getNamaSimpatda());
                                            if(!simpatda.getJumlahPajakSimpatda().equals("")){
                                                logHistory.setJumlahPajak(Double.valueOf(simpatda.getJumlahPajakSimpatda()));
                                            }else{
                                                logHistory.setJumlahPajak(0);
                                            }
                                            logHistory.setTahun(simpatda.getTahunSimpatda());
                                            logHistory.setBulan(simpatda.getBulanSimpatda());
                                            logHistory.setInstansi(simpatda.getInstansi());
                                            //logHistory.set
                                            if(!simpatda.getDenda().equals("")){
                                                logHistory.setDenda(Double.valueOf(simpatda.getDenda()));
                                            }else{
                                                logHistory.setDenda(0);
                                            }
                                            
                                            if(!simpatda.getPokok().equals("")){
                                                logHistory.setPokok(Double.valueOf(simpatda.getPokok()));
                                            }else{
                                                logHistory.setPokok(0);
                                            }
                                            logHistory.setAlamat(simpatda.getAlamat());
                                            
                                            long oid = PstLogHistoryTransaksi.insertExc(logHistory);
                                        }
                                    }
                            }
                        }
                 }  catch (Exception e) {
                    System.out.println("Err Sent CDR :" + e);
                 }
            } catch (Exception e) {
                System.out.println("Err Err Sent CDR :" + e);
            }
    } 
    
    //28-11-2019 => 2017132
    public void sentAutoOpenParkir(String where) {
        
            try {
                 try{
                       //proses query and sent simpatda ke server
                        Vector vSimpatda = new Vector();
                        vSimpatda=SessSimpatda.getListSimpatdaOpenParkirAuto(where);
                        /*
                         *  
                         *  id --> sNoId   
                            nama --> sNama   
                            jum_tagihan --> jum_tagihan   
                            instansi --> sInstansi: PHR_GIANYAR   
                            Alamat --> sKet_1   
                            Bulan --> sKet_2
                            Tahun --> sKet_3   
                            Pokok --> sKet_4   
                            Denda --> sKet_5   
                            No SSPD --> sKet_6   
                            Keterangan --> sKet_7

                         */
                        EchoTagihanInsert echo = new EchoTagihanInsert();
                        if(vSimpatda.size()>0){
                            for (int i = 0; i < vSimpatda.size(); i++) {
                                    Simpatda simpatda = (Simpatda) vSimpatda.get(i);
                                    
                                    TagihanInsert tagihanInsert = new TagihanInsert();
                                    tagihanInsert.setsUser(AppSetting.USERNAME_PARKIR);//1
                                    tagihanInsert.setSPassword(AppSetting.PWD_PARKIR);//2
                                    tagihanInsert.setSNoId(""+simpatda.getId());//3
                                    tagihanInsert.setSNama(""+simpatda.getNamaSimpatda());//4
                                    tagihanInsert.setJumTagihan(Double.valueOf(simpatda.getJumlahPajakSimpatda()));//5
                                    tagihanInsert.setSInstansi(AppSetting.INSTANSI_PARKIR);//6
                                    tagihanInsert.setSKet_1(""+simpatda.getAlamat());//ALAMAT//7  //1
                                    tagihanInsert.setSKet_2(""+simpatda.getBulanSimpatda());//BULAN//8  //2
                                    tagihanInsert.setSKet_3(""+simpatda.getTahunSimpatda());//TAHUN//9  //3
                                    tagihanInsert.setSKet_4(""+simpatda.getPokok());//POKOK//10  //4
                                    tagihanInsert.setSKet_5(""+simpatda.getDenda());//11  //5
                                    tagihanInsert.setSKet_6(""+simpatda.getKeterangan());//12  //6
                                    tagihanInsert.setSKet_7(""+simpatda.getNpwpd());//13  //7
                                    tagihanInsert.setSKet_8(""+simpatda.getTanggalAwal());//14  //8
                                    tagihanInsert.setSKet_9(""+simpatda.getTanggalAkhir()); //9
                                    tagihanInsert.setSKet_10("");
                                    tagihanInsert.setSKet_11("");
                                    tagihanInsert.setSKet_12("");
                                    tagihanInsert.setSKet_13("");
                                    
                                    String resp_code ="";
                                    ///cek apakah di history
                                    boolean cekHistory=false;
                                    //cekHistory = SessSimpatda.check(simpatda.getId(),simpatda.getTahunSimpatda(),simpatda.getJumlahPajakSimpatda(),simpatda.getBulanSimpatda(),simpatda.getInstansi());
                                    //jika history datanya tidak berubah dan tidak ada di history insertkan (false)
                                    if(!cekHistory){
                                        resp_code = echo.action(tagihanInsert);
                                        massage="Insert ID "+simpatda.getNpwpd()+" Proses : "+resp_code;
                                        if(resp_code.equals("00")){
                                            //insert history
                                            LogHistoryTransaksi logHistory = new LogHistoryTransaksi();
                                            logHistory.setId(simpatda.getId());
                                            logHistory.setNama(simpatda.getNamaSimpatda());
                                            if(!simpatda.getJumlahPajakSimpatda().equals("")){
                                                logHistory.setJumlahPajak(Double.valueOf(simpatda.getJumlahPajakSimpatda()));
                                            }else{
                                                logHistory.setJumlahPajak(0);
                                            }
                                            logHistory.setTahun(simpatda.getTahunSimpatda());
                                            logHistory.setBulan(simpatda.getBulanSimpatda());
                                            logHistory.setInstansi(simpatda.getInstansi());
                                            //logHistory.set
                                            if(!simpatda.getDenda().equals("")){
                                                logHistory.setDenda(Double.valueOf(simpatda.getDenda()));
                                            }else{
                                                logHistory.setDenda(0);
                                            }
                                            
                                            if(!simpatda.getPokok().equals("")){
                                                logHistory.setPokok(Double.valueOf(simpatda.getPokok()));
                                            }else{
                                                logHistory.setPokok(0);
                                            }
                                            logHistory.setAlamat(simpatda.getAlamat());
                                            
                                            long oid = PstLogHistoryTransaksi.insertExc(logHistory);
                                        }
                                    }
                            }
                        }
                 }  catch (Exception e) {
                    System.out.println("Err Sent CDR :" + e);
                 }
            } catch (Exception e) {
                System.out.println("Err Err Sent CDR :" + e);
            }
    } 
    //28-11-2019 => 2017132
    public void sentAutoOpenReklame(String where) {
        
            try {
                 try{
                       //proses query and sent simpatda ke server
                        Vector vSimpatda = new Vector();
                        vSimpatda=SessSimpatda.getListSimpatdaOpenReklameAuto(where);
                        /*
                         *  
                         *  id --> sNoId   
                            nama --> sNama   
                            jum_tagihan --> jum_tagihan   
                            instansi --> sInstansi: PHR_GIANYAR   
                            Alamat --> sKet_1   
                            Bulan --> sKet_2
                            Tahun --> sKet_3   
                            Pokok --> sKet_4   
                            Denda --> sKet_5   
                            No SSPD --> sKet_6   
                            Keterangan --> sKet_7

                         */
                        EchoTagihanInsert echo = new EchoTagihanInsert();
                        if(vSimpatda.size()>0){
                            for (int i = 0; i < vSimpatda.size(); i++) {
                                    Simpatda simpatda = (Simpatda) vSimpatda.get(i);
                                    
                                    TagihanInsert tagihanInsert = new TagihanInsert();
                                    tagihanInsert.setsUser(AppSetting.USERNAME_REKLAME);//1
                                    tagihanInsert.setSPassword(AppSetting.PWD_REKLAME);//2
                                    tagihanInsert.setSNoId(""+simpatda.getId());//3
                                    tagihanInsert.setSNama(""+simpatda.getNamaSimpatda());//4
                                    tagihanInsert.setJumTagihan(Double.valueOf(simpatda.getJumlahPajakSimpatda()));//5
                                    tagihanInsert.setSInstansi(AppSetting.INSTANSI_REKLAME);//6
                                    tagihanInsert.setSKet_1(""+simpatda.getAlamat());//ALAMAT//7  //1
                                    tagihanInsert.setSKet_2(""+simpatda.getBulanSimpatda());//BULAN//8  //2
                                    tagihanInsert.setSKet_3(""+simpatda.getTahunSimpatda());//TAHUN//9  //3
                                    tagihanInsert.setSKet_4(""+simpatda.getPokok());//POKOK//10  //4
                                    tagihanInsert.setSKet_5(""+simpatda.getDenda());//11  //5
                                    tagihanInsert.setSKet_6(""+simpatda.getKeterangan());//12  //6
                                    tagihanInsert.setSKet_7(""+simpatda.getNpwpd());//13  //7
                                    tagihanInsert.setSKet_8(""+simpatda.getTanggalAwal());//14  //8
                                    tagihanInsert.setSKet_9(""+simpatda.getTanggalAkhir()); //9
                                    tagihanInsert.setSKet_10("");
                                    tagihanInsert.setSKet_11("");
                                    tagihanInsert.setSKet_12("");
                                    tagihanInsert.setSKet_13("");
                                    
                                    String resp_code ="";
                                    ///cek apakah di history
                                    boolean cekHistory=false;
                                    //cekHistory = SessSimpatda.check(simpatda.getId(),simpatda.getTahunSimpatda(),simpatda.getJumlahPajakSimpatda(),simpatda.getBulanSimpatda(),simpatda.getInstansi());
                                    //jika history datanya tidak berubah dan tidak ada di history insertkan (false)
                                    if(!cekHistory){
                                        resp_code = echo.action(tagihanInsert);
                                        massage="Insert ID "+simpatda.getNpwpd()+" Proses : "+resp_code;
                                        if(resp_code.equals("00")){
                                            //insert history
                                            LogHistoryTransaksi logHistory = new LogHistoryTransaksi();
                                            logHistory.setId(simpatda.getId());
                                            logHistory.setNama(simpatda.getNamaSimpatda());
                                            if(!simpatda.getJumlahPajakSimpatda().equals("")){
                                                logHistory.setJumlahPajak(Double.valueOf(simpatda.getJumlahPajakSimpatda()));
                                            }else{
                                                logHistory.setJumlahPajak(0);
                                            }
                                            logHistory.setTahun(simpatda.getTahunSimpatda());
                                            logHistory.setBulan(simpatda.getBulanSimpatda());
                                            logHistory.setInstansi(simpatda.getInstansi());
                                            //logHistory.set
                                            if(!simpatda.getDenda().equals("")){
                                                logHistory.setDenda(Double.valueOf(simpatda.getDenda()));
                                            }else{
                                                logHistory.setDenda(0);
                                            }
                                            
                                            if(!simpatda.getPokok().equals("")){
                                                logHistory.setPokok(Double.valueOf(simpatda.getPokok()));
                                            }else{
                                                logHistory.setPokok(0);
                                            }
                                            logHistory.setAlamat(simpatda.getAlamat());
                                            
                                            long oid = PstLogHistoryTransaksi.insertExc(logHistory);
                                        }
                                    }
                            }
                        }
                 }  catch (Exception e) {
                    System.out.println("Err Sent CDR :" + e);
                 }
            } catch (Exception e) {
                System.out.println("Err Err Sent CDR :" + e);
            }
    } 
    //28-11-2019 => 2017132
    public void sentAutoOpenJalan(String where) {
        
            try {
                 try{
                       //proses query and sent simpatda ke server
                        Vector vSimpatda = new Vector();
                        vSimpatda=SessSimpatda.getListSimpatdaOpenJalanAuto(where);
                        /*
                         *  
                         *  id --> sNoId   
                            nama --> sNama   
                            jum_tagihan --> jum_tagihan   
                            instansi --> sInstansi: PHR_GIANYAR   
                            Alamat --> sKet_1   
                            Bulan --> sKet_2
                            Tahun --> sKet_3   
                            Pokok --> sKet_4   
                            Denda --> sKet_5   
                            No SSPD --> sKet_6   
                            Keterangan --> sKet_7

                         */
                        EchoTagihanInsert echo = new EchoTagihanInsert();
                        if(vSimpatda.size()>0){
                            for (int i = 0; i < vSimpatda.size(); i++) {
                                    Simpatda simpatda = (Simpatda) vSimpatda.get(i);
                                    
                                    TagihanInsert tagihanInsert = new TagihanInsert();
                                    tagihanInsert.setsUser(AppSetting.USERNAME_JALAN);//1
                                    tagihanInsert.setSPassword(AppSetting.PWD_JALAN);//2
                                    tagihanInsert.setSNoId(""+simpatda.getId());//3
                                    tagihanInsert.setSNama(""+simpatda.getNamaSimpatda());//4
                                    tagihanInsert.setJumTagihan(Double.valueOf(simpatda.getJumlahPajakSimpatda()));//5
                                    tagihanInsert.setSInstansi(AppSetting.INSTANSI_JALAN);//6
                                    tagihanInsert.setSKet_1(""+simpatda.getAlamat());//ALAMAT//7  //1
                                    tagihanInsert.setSKet_2(""+simpatda.getBulanSimpatda());//BULAN//8  //2
                                    tagihanInsert.setSKet_3(""+simpatda.getTahunSimpatda());//TAHUN//9  //3
                                    tagihanInsert.setSKet_4(""+simpatda.getPokok());//POKOK//10  //4
                                    tagihanInsert.setSKet_5(""+simpatda.getDenda());//11  //5
                                    tagihanInsert.setSKet_6(""+simpatda.getKeterangan());//12  //6
                                    tagihanInsert.setSKet_7(""+simpatda.getNpwpd());//13  //7
                                    tagihanInsert.setSKet_8(""+simpatda.getTanggalAwal());//14  //8
                                    tagihanInsert.setSKet_9(""+simpatda.getTanggalAkhir()); //9
                                    tagihanInsert.setSKet_10("");
                                    tagihanInsert.setSKet_11("");
                                    tagihanInsert.setSKet_12("");
                                    tagihanInsert.setSKet_13("");
                                    
                                    String resp_code ="";
                                    ///cek apakah di history
                                    boolean cekHistory=false;
                                    //cekHistory = SessSimpatda.check(simpatda.getId(),simpatda.getTahunSimpatda(),simpatda.getJumlahPajakSimpatda(),simpatda.getBulanSimpatda(),simpatda.getInstansi());
                                    //jika history datanya tidak berubah dan tidak ada di history insertkan (false)
                                    if(!cekHistory){
                                        resp_code = echo.action(tagihanInsert);
                                        massage="Insert ID "+simpatda.getNpwpd()+" Proses : "+resp_code;
                                        if(resp_code.equals("00")){
                                            //insert history
                                            LogHistoryTransaksi logHistory = new LogHistoryTransaksi();
                                            logHistory.setId(simpatda.getId());
                                            logHistory.setNama(simpatda.getNamaSimpatda());
                                            if(!simpatda.getJumlahPajakSimpatda().equals("")){
                                                logHistory.setJumlahPajak(Double.valueOf(simpatda.getJumlahPajakSimpatda()));
                                            }else{
                                                logHistory.setJumlahPajak(0);
                                            }
                                            logHistory.setTahun(simpatda.getTahunSimpatda());
                                            logHistory.setBulan(simpatda.getBulanSimpatda());
                                            logHistory.setInstansi(simpatda.getInstansi());
                                            //logHistory.set
                                            if(!simpatda.getDenda().equals("")){
                                                logHistory.setDenda(Double.valueOf(simpatda.getDenda()));
                                            }else{
                                                logHistory.setDenda(0);
                                            }
                                            
                                            if(!simpatda.getPokok().equals("")){
                                                logHistory.setPokok(Double.valueOf(simpatda.getPokok()));
                                            }else{
                                                logHistory.setPokok(0);
                                            }
                                            logHistory.setAlamat(simpatda.getAlamat());
                                            
                                            long oid = PstLogHistoryTransaksi.insertExc(logHistory);
                                        }
                                    }
                            }
                        }
                 }  catch (Exception e) {
                    System.out.println("Err Sent CDR :" + e);
                 }
            } catch (Exception e) {
                System.out.println("Err Err Sent CDR :" + e);
            }
    } 
    
    
      public synchronized void sentAutoPhrH(String where) {
        if(DTaxIntegrationManager.running){    
            try {
                 try{
                       //proses query and sent simpatda ke server
                        Vector vSimpatda = new Vector();
                        vSimpatda=SessSimpatda.getListSimpatdaPhrHAuto(where);
                        /*
                         *  
                         *  id --> sNoId   
                            nama --> sNama   
                            jum_tagihan --> jum_tagihan   
                            instansi --> sInstansi: PHR_GIANYAR   
                            Alamat --> sKet_1   
                            Bulan --> sKet_2
                            Tahun --> sKet_3   
                            Pokok --> sKet_4   
                            Denda --> sKet_5   
                            No SSPD --> sKet_6   
                            Keterangan --> sKet_7

                         */
                        EchoTagihanInsert echo = new EchoTagihanInsert();
                        if(vSimpatda.size()>0){
                            for (int i = 0; i < vSimpatda.size(); i++) {
                                    Simpatda simpatda = (Simpatda) vSimpatda.get(i);
                                    TagihanInsert tagihanInsert = new TagihanInsert();
                                    
                                    //proses hapus tagihan di bank
                                    TagihanDelete tagihanDelete = new TagihanDelete();    
                                    if(!simpatda.getId().equals("")){
                                        EchoTagihanDeleteById echoTagihanDeleteById = new EchoTagihanDeleteById();
                                        echoTagihanDeleteById.setLogErorDeteleDataTagihan(""); 
                                        tagihanDelete.setsUser(AppSetting.USERNAME_PHR);
                                        tagihanDelete.setsPassword(AppSetting.PWD_PHR);
                                        tagihanDelete.setsInstansi(AppSetting.INSTANSI_PHR);
                                        tagihanDelete.setsNoId(simpatda.getId());
                                        tagihanDelete.setsRecordId("");
                                        echoTagihanDeleteById.action(tagihanDelete);
                                        try{
                                            int xxx = PstLogHistoryTransaksi.deleteloghistoryperid(simpatda.getId());
                                        }catch(Exception ex){
                                        }
                                    }
                                    
                                    tagihanInsert.setsUser(AppSetting.USERNAME_PHR);//1
                                    tagihanInsert.setSPassword(AppSetting.PWD_PHR);//2
                                    tagihanInsert.setSNoId(""+simpatda.getId());//3
                                    tagihanInsert.setSNama(""+simpatda.getNamaSimpatda());//4
                                    tagihanInsert.setJumTagihan(Double.valueOf(simpatda.getJumlahPajakSimpatda()));//5
                                    tagihanInsert.setSInstansi(AppSetting.INSTANSI_PHR);//6
                                    tagihanInsert.setSKet_1(""+simpatda.getNpwpd());//ALAMAT//7  //1
                                    tagihanInsert.setSKet_2(""+simpatda.getJenisUsaha());//BULAN//8  //2
                                    tagihanInsert.setSKet_3(""+simpatda.getAlamat());//TAHUN//9  //3
                                    tagihanInsert.setSKet_4(""+simpatda.getBulanSimpatda());//POKOK//10  //4
                                    tagihanInsert.setSKet_5(""+simpatda.getTahunSimpatda());//11  //5
                                    tagihanInsert.setSKet_6(""+simpatda.getJatuhTempo());//12  //6
                                    tagihanInsert.setSKet_7(""+simpatda.getPokok());//13  //7
                                    tagihanInsert.setSKet_8(""+simpatda.getTagihanAdmin());//14  //8
                                    tagihanInsert.setSKet_9(""+simpatda.getDenda()); //9
                                    tagihanInsert.setSKet_10(""+simpatda.getWaktu());//10
                                    tagihanInsert.setSKet_11("");
                                    tagihanInsert.setSKet_12("");
                                    tagihanInsert.setSKet_13("");
                                    
                                    String resp_code ="";
                                    ///cek apakah di history
                                    boolean cekHistory=false;
                                    //cekHistory = SessSimpatda.check(simpatda.getId(),simpatda.getTahunSimpatda(),simpatda.getJumlahPajakSimpatda(),simpatda.getBulanSimpatda(),simpatda.getInstansi());
                                    //jika history datanya tidak berubah dan tidak ada di history insertkan (false)
                                    if(!cekHistory){
                                        resp_code = echo.action(tagihanInsert);
                                        massage="Insert ID "+simpatda.getNpwpd()+" Proses : "+resp_code;
                                        if(resp_code.equals("00")){
                                            //insert history
                                            LogHistoryTransaksi logHistory = new LogHistoryTransaksi();
                                            logHistory.setId(simpatda.getId());
                                            logHistory.setNama(simpatda.getNamaSimpatda());
                                            if(!simpatda.getJumlahPajakSimpatda().equals("")){
                                                logHistory.setJumlahPajak(Double.valueOf(simpatda.getJumlahPajakSimpatda()));
                                            }else{
                                                logHistory.setJumlahPajak(0);
                                            }
                                            logHistory.setTahun(simpatda.getTahunSimpatda());
                                            logHistory.setBulan(simpatda.getBulanSimpatda());
                                            logHistory.setInstansi(simpatda.getInstansi());
                                            //logHistory.set
                                            if(!simpatda.getDenda().equals("")){
                                                logHistory.setDenda(Double.valueOf(simpatda.getDenda()));
                                            }else{
                                                logHistory.setDenda(0);
                                            }
                                            
                                            if(!simpatda.getPokok().equals("")){
                                                logHistory.setPokok(Double.valueOf(simpatda.getPokok()));
                                            }else{
                                                logHistory.setPokok(0);
                                            }
                                            logHistory.setAlamat(simpatda.getAlamat());
                                            
                                            long oid = PstLogHistoryTransaksi.insertExc(logHistory);
                                        }
                                    }
                            }
                        }
                 }  catch (Exception e) {
                    System.out.println("Err Sent CDR :" + e);
                 }
            } catch (Exception e) {
                System.out.println("Err Err Sent CDR :" + e);
            }
        }    
    }
    //27-11-2019 => 2017132
    public synchronized void sentAutoAbtH(String where) {
        if(DTaxIntegrationManager.running){    
            try {
                 try{
                       //proses query and sent simpatda ke server
                        Vector vSimpatda = new Vector();
                        vSimpatda=SessSimpatda.getListSimpatdaAbtHAuto(where);
                        /*
                         *  
                         *  id --> sNoId   
                            nama --> sNama   
                            jum_tagihan --> jum_tagihan   
                            instansi --> sInstansi: PHR_GIANYAR   
                            Alamat --> sKet_1   
                            Bulan --> sKet_2
                            Tahun --> sKet_3   
                            Pokok --> sKet_4   
                            Denda --> sKet_5   
                            No SSPD --> sKet_6   
                            Keterangan --> sKet_7

                         */
                        EchoTagihanInsert echo = new EchoTagihanInsert();
                        if(vSimpatda.size()>0){
                            for (int i = 0; i < vSimpatda.size(); i++) {
                                    Simpatda simpatda = (Simpatda) vSimpatda.get(i);
                                    TagihanInsert tagihanInsert = new TagihanInsert();
                                    
                                    //proses hapus tagihan di bank
                                    TagihanDelete tagihanDelete = new TagihanDelete();    
                                    if(!simpatda.getId().equals("")){
                                        EchoTagihanDeleteById echoTagihanDeleteById = new EchoTagihanDeleteById();
                                        echoTagihanDeleteById.setLogErorDeteleDataTagihan(""); 
                                        tagihanDelete.setsUser(AppSetting.USERNAME_ABT);
                                        tagihanDelete.setsPassword(AppSetting.PWD_ABT);
                                        tagihanDelete.setsInstansi(AppSetting.INSTANSI_ABT);
                                        tagihanDelete.setsNoId(simpatda.getId());
                                        tagihanDelete.setsRecordId("");
                                        echoTagihanDeleteById.action(tagihanDelete);
                                        try{
                                            int xxx = PstLogHistoryTransaksi.deleteloghistoryperid(simpatda.getId());
                                        }catch(Exception ex){
                                        }
                                    }
                                    
                                    tagihanInsert.setsUser(AppSetting.USERNAME_ABT);//1
                                    tagihanInsert.setSPassword(AppSetting.PWD_ABT);//2
                                    tagihanInsert.setSNoId(""+simpatda.getId());//3
                                    tagihanInsert.setSNama(""+simpatda.getNamaSimpatda());//4
                                    tagihanInsert.setJumTagihan(Double.valueOf(simpatda.getJumlahPajakSimpatda()));//5
                                    tagihanInsert.setSInstansi(AppSetting.INSTANSI_ABT);//6
                                    tagihanInsert.setSKet_1(""+simpatda.getNpwpd());//ALAMAT//7  //1
                                    tagihanInsert.setSKet_2(""+simpatda.getJenisUsaha());//BULAN//8  //2
                                    tagihanInsert.setSKet_3(""+simpatda.getAlamat());//TAHUN//9  //3
                                    tagihanInsert.setSKet_4(""+simpatda.getBulanSimpatda());//POKOK//10  //4
                                    tagihanInsert.setSKet_5(""+simpatda.getTahunSimpatda());//11  //5
                                    tagihanInsert.setSKet_6(""+simpatda.getJatuhTempo());//12  //6
                                    tagihanInsert.setSKet_7(""+simpatda.getPokok());//13  //7
                                    tagihanInsert.setSKet_8(""+simpatda.getTagihanAdmin());//14  //8
                                    tagihanInsert.setSKet_9(""+simpatda.getDenda()); //9
                                    tagihanInsert.setSKet_10(""+simpatda.getWaktu());//10
                                    tagihanInsert.setSKet_11("");
                                    tagihanInsert.setSKet_12("");
                                    tagihanInsert.setSKet_13("");
                                    
                                    String resp_code ="";
                                    ///cek apakah di history
                                    boolean cekHistory=false;
                                    //cekHistory = SessSimpatda.check(simpatda.getId(),simpatda.getTahunSimpatda(),simpatda.getJumlahPajakSimpatda(),simpatda.getBulanSimpatda(),simpatda.getInstansi());
                                    //jika history datanya tidak berubah dan tidak ada di history insertkan (false)
                                    if(!cekHistory){
                                        resp_code = echo.action(tagihanInsert);
                                        massage="Insert ID "+simpatda.getNpwpd()+" Proses : "+resp_code;
                                        if(resp_code.equals("00")){
                                            //insert history
                                            LogHistoryTransaksi logHistory = new LogHistoryTransaksi();
                                            logHistory.setId(simpatda.getId());
                                            logHistory.setNama(simpatda.getNamaSimpatda());
                                            if(!simpatda.getJumlahPajakSimpatda().equals("")){
                                                logHistory.setJumlahPajak(Double.valueOf(simpatda.getJumlahPajakSimpatda()));
                                            }else{
                                                logHistory.setJumlahPajak(0);
                                            }
                                            logHistory.setTahun(simpatda.getTahunSimpatda());
                                            logHistory.setBulan(simpatda.getBulanSimpatda());
                                            logHistory.setInstansi(simpatda.getInstansi());
                                            //logHistory.set
                                            if(!simpatda.getDenda().equals("")){
                                                logHistory.setDenda(Double.valueOf(simpatda.getDenda()));
                                            }else{
                                                logHistory.setDenda(0);
                                            }
                                            
                                            if(!simpatda.getPokok().equals("")){
                                                logHistory.setPokok(Double.valueOf(simpatda.getPokok()));
                                            }else{
                                                logHistory.setPokok(0);
                                            }
                                            logHistory.setAlamat(simpatda.getAlamat());
                                            
                                            long oid = PstLogHistoryTransaksi.insertExc(logHistory);
                                        }
                                    }
                            }
                        }
                 }  catch (Exception e) {
                    System.out.println("Err Sent CDR :" + e);
                 }
            } catch (Exception e) {
                System.out.println("Err Err Sent CDR :" + e);
            }
        }    
    }
    
    //28-11-2019 => 2017132
    public synchronized void sentAutoParkirH(String where) {
        if(DTaxIntegrationManager.running){    
            try {
                 try{
                       //proses query and sent simpatda ke server
                        Vector vSimpatda = new Vector();
                        vSimpatda=SessSimpatda.getListSimpatdaParkirHAuto(where);
                        /*
                         *  
                         *  id --> sNoId   
                            nama --> sNama   
                            jum_tagihan --> jum_tagihan   
                            instansi --> sInstansi: PHR_GIANYAR   
                            Alamat --> sKet_1   
                            Bulan --> sKet_2
                            Tahun --> sKet_3   
                            Pokok --> sKet_4   
                            Denda --> sKet_5   
                            No SSPD --> sKet_6   
                            Keterangan --> sKet_7

                         */
                        EchoTagihanInsert echo = new EchoTagihanInsert();
                        if(vSimpatda.size()>0){
                            for (int i = 0; i < vSimpatda.size(); i++) {
                                    Simpatda simpatda = (Simpatda) vSimpatda.get(i);
                                    TagihanInsert tagihanInsert = new TagihanInsert();
                                    
                                    //proses hapus tagihan di bank
                                    TagihanDelete tagihanDelete = new TagihanDelete();    
                                    if(!simpatda.getId().equals("")){
                                        EchoTagihanDeleteById echoTagihanDeleteById = new EchoTagihanDeleteById();
                                        echoTagihanDeleteById.setLogErorDeteleDataTagihan(""); 
                                        tagihanDelete.setsUser(AppSetting.USERNAME_PARKIR);
                                        tagihanDelete.setsPassword(AppSetting.PWD_PARKIR);
                                        tagihanDelete.setsInstansi(AppSetting.INSTANSI_PARKIR);
                                        tagihanDelete.setsNoId(simpatda.getId());
                                        tagihanDelete.setsRecordId("");
                                        echoTagihanDeleteById.action(tagihanDelete);
                                        try{
                                            int xxx = PstLogHistoryTransaksi.deleteloghistoryperid(simpatda.getId());
                                        }catch(Exception ex){
                                        }
                                    }
                                    
                                    tagihanInsert.setsUser(AppSetting.USERNAME_PARKIR);//1
                                    tagihanInsert.setSPassword(AppSetting.PWD_PARKIR);//2
                                    tagihanInsert.setSNoId(""+simpatda.getId());//3
                                    tagihanInsert.setSNama(""+simpatda.getNamaSimpatda());//4
                                    tagihanInsert.setJumTagihan(Double.valueOf(simpatda.getJumlahPajakSimpatda()));//5
                                    tagihanInsert.setSInstansi(AppSetting.INSTANSI_PARKIR);//6
                                    tagihanInsert.setSKet_1(""+simpatda.getNpwpd());//ALAMAT//7  //1
                                    tagihanInsert.setSKet_2(""+simpatda.getJenisUsaha());//BULAN//8  //2
                                    tagihanInsert.setSKet_3(""+simpatda.getAlamat());//TAHUN//9  //3
                                    tagihanInsert.setSKet_4(""+simpatda.getBulanSimpatda());//POKOK//10  //4
                                    tagihanInsert.setSKet_5(""+simpatda.getTahunSimpatda());//11  //5
                                    tagihanInsert.setSKet_6(""+simpatda.getJatuhTempo());//12  //6
                                    tagihanInsert.setSKet_7(""+simpatda.getPokok());//13  //7
                                    tagihanInsert.setSKet_8(""+simpatda.getTagihanAdmin());//14  //8
                                    tagihanInsert.setSKet_9(""+simpatda.getDenda()); //9
                                    tagihanInsert.setSKet_10(""+simpatda.getWaktu());//10
                                    tagihanInsert.setSKet_11("");
                                    tagihanInsert.setSKet_12("");
                                    tagihanInsert.setSKet_13("");
                                    
                                    String resp_code ="";
                                    ///cek apakah di history
                                    boolean cekHistory=false;
                                    //cekHistory = SessSimpatda.check(simpatda.getId(),simpatda.getTahunSimpatda(),simpatda.getJumlahPajakSimpatda(),simpatda.getBulanSimpatda(),simpatda.getInstansi());
                                    //jika history datanya tidak berubah dan tidak ada di history insertkan (false)
                                    if(!cekHistory){
                                        resp_code = echo.action(tagihanInsert);
                                        massage="Insert ID "+simpatda.getNpwpd()+" Proses : "+resp_code;
                                        if(resp_code.equals("00")){
                                            //insert history
                                            LogHistoryTransaksi logHistory = new LogHistoryTransaksi();
                                            logHistory.setId(simpatda.getId());
                                            logHistory.setNama(simpatda.getNamaSimpatda());
                                            if(!simpatda.getJumlahPajakSimpatda().equals("")){
                                                logHistory.setJumlahPajak(Double.valueOf(simpatda.getJumlahPajakSimpatda()));
                                            }else{
                                                logHistory.setJumlahPajak(0);
                                            }
                                            logHistory.setTahun(simpatda.getTahunSimpatda());
                                            logHistory.setBulan(simpatda.getBulanSimpatda());
                                            logHistory.setInstansi(simpatda.getInstansi());
                                            //logHistory.set
                                            if(!simpatda.getDenda().equals("")){
                                                logHistory.setDenda(Double.valueOf(simpatda.getDenda()));
                                            }else{
                                                logHistory.setDenda(0);
                                            }
                                            
                                            if(!simpatda.getPokok().equals("")){
                                                logHistory.setPokok(Double.valueOf(simpatda.getPokok()));
                                            }else{
                                                logHistory.setPokok(0);
                                            }
                                            logHistory.setAlamat(simpatda.getAlamat());
                                            
                                            long oid = PstLogHistoryTransaksi.insertExc(logHistory);
                                        }
                                    }
                            }
                        }
                 }  catch (Exception e) {
                    System.out.println("Err Sent CDR :" + e);
                 }
            } catch (Exception e) {
                System.out.println("Err Err Sent CDR :" + e);
            }
        }    
    }
    //28-11-2019 => 2017132
    public synchronized void sentAutoReklameH(String where) {
        if(DTaxIntegrationManager.running){    
            try {
                 try{
                       //proses query and sent simpatda ke server
                        Vector vSimpatda = new Vector();
                        vSimpatda=SessSimpatda.getListSimpatdaReklameHAuto(where);
                        /*
                         *  
                         *  id --> sNoId   
                            nama --> sNama   
                            jum_tagihan --> jum_tagihan   
                            instansi --> sInstansi: PHR_GIANYAR   
                            Alamat --> sKet_1   
                            Bulan --> sKet_2
                            Tahun --> sKet_3   
                            Pokok --> sKet_4   
                            Denda --> sKet_5   
                            No SSPD --> sKet_6   
                            Keterangan --> sKet_7

                         */
                        EchoTagihanInsert echo = new EchoTagihanInsert();
                        if(vSimpatda.size()>0){
                            for (int i = 0; i < vSimpatda.size(); i++) {
                                    Simpatda simpatda = (Simpatda) vSimpatda.get(i);
                                    TagihanInsert tagihanInsert = new TagihanInsert();
                                    
                                    //proses hapus tagihan di bank
                                    TagihanDelete tagihanDelete = new TagihanDelete();    
                                    if(!simpatda.getId().equals("")){
                                        EchoTagihanDeleteById echoTagihanDeleteById = new EchoTagihanDeleteById();
                                        echoTagihanDeleteById.setLogErorDeteleDataTagihan(""); 
                                        tagihanDelete.setsUser(AppSetting.USERNAME_REKLAME);
                                        tagihanDelete.setsPassword(AppSetting.PWD_REKLAME);
                                        tagihanDelete.setsInstansi(AppSetting.INSTANSI_REKLAME);
                                        tagihanDelete.setsNoId(simpatda.getId());
                                        tagihanDelete.setsRecordId("");
                                        echoTagihanDeleteById.action(tagihanDelete);
                                        try{
                                            int xxx = PstLogHistoryTransaksi.deleteloghistoryperid(simpatda.getId());
                                        }catch(Exception ex){
                                        }
                                    }
                                    
                                    tagihanInsert.setsUser(AppSetting.USERNAME_REKLAME);//1
                                    tagihanInsert.setSPassword(AppSetting.PWD_REKLAME);//2
                                    tagihanInsert.setSNoId(""+simpatda.getId());//3
                                    tagihanInsert.setSNama(""+simpatda.getNamaSimpatda());//4
                                    tagihanInsert.setJumTagihan(Double.valueOf(simpatda.getJumlahPajakSimpatda()));//5
                                    tagihanInsert.setSInstansi(AppSetting.INSTANSI_REKLAME);//6
                                    tagihanInsert.setSKet_1(""+simpatda.getNpwpd());//ALAMAT//7  //1
                                    tagihanInsert.setSKet_2(""+simpatda.getJenisUsaha());//BULAN//8  //2
                                    tagihanInsert.setSKet_3(""+simpatda.getAlamat());//TAHUN//9  //3
                                    tagihanInsert.setSKet_4(""+simpatda.getBulanSimpatda());//POKOK//10  //4
                                    tagihanInsert.setSKet_5(""+simpatda.getTahunSimpatda());//11  //5
                                    tagihanInsert.setSKet_6(""+simpatda.getJatuhTempo());//12  //6
                                    tagihanInsert.setSKet_7(""+simpatda.getPokok());//13  //7
                                    tagihanInsert.setSKet_8(""+simpatda.getTagihanAdmin());//14  //8
                                    tagihanInsert.setSKet_9(""+simpatda.getDenda()); //9
                                    tagihanInsert.setSKet_10(""+simpatda.getWaktu());//10
                                    tagihanInsert.setSKet_11("");
                                    tagihanInsert.setSKet_12("");
                                    tagihanInsert.setSKet_13("");
                                    
                                    String resp_code ="";
                                    ///cek apakah di history
                                    boolean cekHistory=false;
                                    //cekHistory = SessSimpatda.check(simpatda.getId(),simpatda.getTahunSimpatda(),simpatda.getJumlahPajakSimpatda(),simpatda.getBulanSimpatda(),simpatda.getInstansi());
                                    //jika history datanya tidak berubah dan tidak ada di history insertkan (false)
                                    if(!cekHistory){
                                        resp_code = echo.action(tagihanInsert);
                                        massage="Insert ID "+simpatda.getNpwpd()+" Proses : "+resp_code;
                                        if(resp_code.equals("00")){
                                            //insert history
                                            LogHistoryTransaksi logHistory = new LogHistoryTransaksi();
                                            logHistory.setId(simpatda.getId());
                                            logHistory.setNama(simpatda.getNamaSimpatda());
                                            if(!simpatda.getJumlahPajakSimpatda().equals("")){
                                                logHistory.setJumlahPajak(Double.valueOf(simpatda.getJumlahPajakSimpatda()));
                                            }else{
                                                logHistory.setJumlahPajak(0);
                                            }
                                            logHistory.setTahun(simpatda.getTahunSimpatda());
                                            logHistory.setBulan(simpatda.getBulanSimpatda());
                                            logHistory.setInstansi(simpatda.getInstansi());
                                            //logHistory.set
                                            if(!simpatda.getDenda().equals("")){
                                                logHistory.setDenda(Double.valueOf(simpatda.getDenda()));
                                            }else{
                                                logHistory.setDenda(0);
                                            }
                                            
                                            if(!simpatda.getPokok().equals("")){
                                                logHistory.setPokok(Double.valueOf(simpatda.getPokok()));
                                            }else{
                                                logHistory.setPokok(0);
                                            }
                                            logHistory.setAlamat(simpatda.getAlamat());
                                            
                                            long oid = PstLogHistoryTransaksi.insertExc(logHistory);
                                        }
                                    }
                            }
                        }
                 }  catch (Exception e) {
                    System.out.println("Err Sent CDR :" + e);
                 }
            } catch (Exception e) {
                System.out.println("Err Err Sent CDR :" + e);
            }
        }    
    }
    //28-11-2019 => 2017132
    public synchronized void sentAutoJalanH(String where) {
        if(DTaxIntegrationManager.running){    
            try {
                 try{
                       //proses query and sent simpatda ke server
                        Vector vSimpatda = new Vector();
                        vSimpatda=SessSimpatda.getListSimpatdaJalanHAuto(where);
                        /*
                         *  
                         *  id --> sNoId   
                            nama --> sNama   
                            jum_tagihan --> jum_tagihan   
                            instansi --> sInstansi: PHR_GIANYAR   
                            Alamat --> sKet_1   
                            Bulan --> sKet_2
                            Tahun --> sKet_3   
                            Pokok --> sKet_4   
                            Denda --> sKet_5   
                            No SSPD --> sKet_6   
                            Keterangan --> sKet_7

                         */
                        EchoTagihanInsert echo = new EchoTagihanInsert();
                        if(vSimpatda.size()>0){
                            for (int i = 0; i < vSimpatda.size(); i++) {
                                    Simpatda simpatda = (Simpatda) vSimpatda.get(i);
                                    TagihanInsert tagihanInsert = new TagihanInsert();
                                    
                                    //proses hapus tagihan di bank
                                    TagihanDelete tagihanDelete = new TagihanDelete();    
                                    if(!simpatda.getId().equals("")){
                                        EchoTagihanDeleteById echoTagihanDeleteById = new EchoTagihanDeleteById();
                                        echoTagihanDeleteById.setLogErorDeteleDataTagihan(""); 
                                        tagihanDelete.setsUser(AppSetting.USERNAME_JALAN);
                                        tagihanDelete.setsPassword(AppSetting.PWD_JALAN);
                                        tagihanDelete.setsInstansi(AppSetting.INSTANSI_JALAN);
                                        tagihanDelete.setsNoId(simpatda.getId());
                                        tagihanDelete.setsRecordId("");
                                        echoTagihanDeleteById.action(tagihanDelete);
                                        try{
                                            int xxx = PstLogHistoryTransaksi.deleteloghistoryperid(simpatda.getId());
                                        }catch(Exception ex){
                                        }
                                    }
                                    
                                    tagihanInsert.setsUser(AppSetting.USERNAME_JALAN);//1
                                    tagihanInsert.setSPassword(AppSetting.PWD_JALAN);//2
                                    tagihanInsert.setSNoId(""+simpatda.getId());//3
                                    tagihanInsert.setSNama(""+simpatda.getNamaSimpatda());//4
                                    tagihanInsert.setJumTagihan(Double.valueOf(simpatda.getJumlahPajakSimpatda()));//5
                                    tagihanInsert.setSInstansi(AppSetting.INSTANSI_JALAN);//6
                                    tagihanInsert.setSKet_1(""+simpatda.getNpwpd());//ALAMAT//7  //1
                                    tagihanInsert.setSKet_2(""+simpatda.getJenisUsaha());//BULAN//8  //2
                                    tagihanInsert.setSKet_3(""+simpatda.getAlamat());//TAHUN//9  //3
                                    tagihanInsert.setSKet_4(""+simpatda.getBulanSimpatda());//POKOK//10  //4
                                    tagihanInsert.setSKet_5(""+simpatda.getTahunSimpatda());//11  //5
                                    tagihanInsert.setSKet_6(""+simpatda.getJatuhTempo());//12  //6
                                    tagihanInsert.setSKet_7(""+simpatda.getPokok());//13  //7
                                    tagihanInsert.setSKet_8(""+simpatda.getTagihanAdmin());//14  //8
                                    tagihanInsert.setSKet_9(""+simpatda.getDenda()); //9
                                    tagihanInsert.setSKet_10(""+simpatda.getWaktu());//10
                                    tagihanInsert.setSKet_11("");
                                    tagihanInsert.setSKet_12("");
                                    tagihanInsert.setSKet_13("");
                                    
                                    String resp_code ="";
                                    ///cek apakah di history
                                    boolean cekHistory=false;
                                    //cekHistory = SessSimpatda.check(simpatda.getId(),simpatda.getTahunSimpatda(),simpatda.getJumlahPajakSimpatda(),simpatda.getBulanSimpatda(),simpatda.getInstansi());
                                    //jika history datanya tidak berubah dan tidak ada di history insertkan (false)
                                    if(!cekHistory){
                                        resp_code = echo.action(tagihanInsert);
                                        massage="Insert ID "+simpatda.getNpwpd()+" Proses : "+resp_code;
                                        if(resp_code.equals("00")){
                                            //insert history
                                            LogHistoryTransaksi logHistory = new LogHistoryTransaksi();
                                            logHistory.setId(simpatda.getId());
                                            logHistory.setNama(simpatda.getNamaSimpatda());
                                            if(!simpatda.getJumlahPajakSimpatda().equals("")){
                                                logHistory.setJumlahPajak(Double.valueOf(simpatda.getJumlahPajakSimpatda()));
                                            }else{
                                                logHistory.setJumlahPajak(0);
                                            }
                                            logHistory.setTahun(simpatda.getTahunSimpatda());
                                            logHistory.setBulan(simpatda.getBulanSimpatda());
                                            logHistory.setInstansi(simpatda.getInstansi());
                                            //logHistory.set
                                            if(!simpatda.getDenda().equals("")){
                                                logHistory.setDenda(Double.valueOf(simpatda.getDenda()));
                                            }else{
                                                logHistory.setDenda(0);
                                            }
                                            
                                            if(!simpatda.getPokok().equals("")){
                                                logHistory.setPokok(Double.valueOf(simpatda.getPokok()));
                                            }else{
                                                logHistory.setPokok(0);
                                            }
                                            logHistory.setAlamat(simpatda.getAlamat());
                                            
                                            long oid = PstLogHistoryTransaksi.insertExc(logHistory);
                                        }
                                    }
                            }
                        }
                 }  catch (Exception e) {
                    System.out.println("Err Sent CDR :" + e);
                 }
            } catch (Exception e) {
                System.out.println("Err Err Sent CDR :" + e);
            }
        }    
    }
      
    
    public void prosesBrr(String var) {
            String[] splits = var.split(",");
            int count=0;
            String idTagihan="";
            String tahun="";
            String bulan="";
            for(String asset: splits){
                if(asset!=""){
                       String[] splitsDua = asset.split(";");
                       for(String value: splitsDua){
                           count=count+1;
                           if(count==1){
                               idTagihan=value;
                           }
                           if(count==2){
                               tahun=value;
                               //String whereSent= " WHERE NPWPD='"+idTagihan+"' AND BULAN='"+bulan+"' AND TAHUN='"+tahun+"'";
                               String whereSent=" WHERE NOP='"+idTagihan+"' AND TAHUN='"+tahun+"'";
                               if(AppSetting.USERNAME_PBB.equals("PBB_JEMBRANA")){
                                   sentPBBIpRotax(whereSent);
                               }else{
                                   sentPBB(whereSent);
                               }
                               
                               count=0;
                           }
                       } 
                }
            }
    }
    
     public void sentPBB(String where) {
        
            try {
                 try{
                       //proses query and sent simpatda ke server
                        Vector vPBB = new Vector();
                        vPBB=SessSimpatda.getListPBB(where);
                        /*
                            Nop:517101000100200380	--> sNoId
                            nama:PANDE PUTU NITA AGUSTINI	--> sNama
                            jum_tagihan:370680.00	--> jum_tagihan
                            instansi:PBB_BADUNG	--> sInstansi
                            NPWP:1234	--> sKet_1
                            Alamat WP:JL KARTINI 77A RT 000 RW 00	--> sKet_2
                            Letak Objek Pajak:JL GN SARI GG DADI	--> sKet_3
                            Tahun:2013	--> sKet_4
                            Tgl Jatuh Tempo:28 Agustus 2013	--> sKet_5
                            Luas Bumi:400	--> sKet_6
                            Luas Bangunan:260	--> sKet_7
                            NJOP Bumi:134,000,000	--> sKet_8
                            NJOP Bangunan:251,680,000	--> sKet_9
                            NJOPTKP:15.000.000	--> sKet_10
                            Denda:0	--> sKet_11
                            Formula:(NJOP Bumi + NJOP Bangunan - NJOPTKP) X 0,1 Persen + Denda--> sKet_12
                            Terbilang:Tiga ratus tujuh puluh ribu enam ratus delapan puluh rupiah	--> sKet_13


                         */
                        EchoTagihanInsert echo = new EchoTagihanInsert();
                        if(vPBB.size()>0){
                            for (int i = 0; i < vPBB.size(); i++) {
                                
                                    Pbb pbb = (Pbb) vPBB.get(i);
                                    TagihanInsert tagihanInsert = new TagihanInsert();
                                    tagihanInsert.setsUser(AppSetting.USERNAME_PBB);//1
                                    tagihanInsert.setSPassword(AppSetting.PWD_PBB);//2
                                    tagihanInsert.setSNoId(""+pbb.getId());//3//sNoId
                                    tagihanInsert.setSNama(""+pbb.getNama());//4//sNama
                                    tagihanInsert.setJumTagihan(Double.valueOf(pbb.getJumlahTagihan()));//5 jum_tagihan
                                    tagihanInsert.setSInstansi(AppSetting.INSTANSI_PBB);//6//sInstansi
                                    tagihanInsert.setSKet_1(""+pbb.getNpwpd());//NPWP//7 //sKet_1
                                    tagihanInsert.setSKet_2(""+pbb.getAlamat());//sKet_2//Alamat
                                    tagihanInsert.setSKet_3(""+pbb.getLetakObjectPajak());//Letak Objek Pajak
                                    tagihanInsert.setSKet_4(""+pbb.getTahun());//tahun//10
                                    tagihanInsert.setSKet_5(""+pbb.getTglJatuhTempo());//11//jatuh tempo
                                    tagihanInsert.setSKet_6(""+pbb.getLuasBumi());//12//luas bangunan
                                    tagihanInsert.setSKet_7(""+pbb.getLuasBangunan());//13
                                    tagihanInsert.setSKet_8(""+pbb.getnJOPBumi());//14
                                    tagihanInsert.setSKet_9(""+pbb.getnJOPBangunan());
                                    tagihanInsert.setSKet_10(""+pbb.getnJOPTKP());
                                    tagihanInsert.setSKet_11(""+pbb.getDenda());
                                    tagihanInsert.setSKet_12(""+pbb.getFormula());
                                    
                                    if(!pbb.getJumlahTagihan().equals("")){
                                           double total = Double.valueOf(pbb.getJumlahTagihan());
                                           long mylong = (long)(total);
                                           ConvertAngkaToHuruf convert = new ConvertAngkaToHuruf(mylong);
                                           pbb.setTerbilang(convert.getText());
                                           tagihanInsert.setSKet_13(""+pbb.getTerbilang());
                                    }else{
                                       tagihanInsert.setSKet_13(""+pbb.getTerbilang());
                                    }
                                    
//                                  String resp_code = echo.action(tagihanInsert);
//                                  massage="Insert ID "+pbb.getNpwpd()+" Proses : "+resp_code;
                                    String resp_code ="";
                                    boolean cekHistory=false;
                                    //cekHistory = SessSimpatda.check(pbb.getId(),pbb.getTahun(),pbb.getJumlahTagihan(),"",pbb.getInstansi());
                                    
                                    if(!cekHistory){
                                        resp_code = echo.action(tagihanInsert);
                                        massage="Insert ID "+pbb.getNpwpd()+" Proses : "+resp_code;
                                        if(resp_code.equals("00")){
                                            //insert history
                                            LogHistoryTransaksi logHistory = new LogHistoryTransaksi();
                                            logHistory.setId(pbb.getId());
                                            logHistory.setNama(pbb.getNama());
                                            if(!pbb.getJumlahTagihan().equals("")){
                                                logHistory.setJumlahPajak(Double.valueOf(pbb.getJumlahTagihan()));
                                            }else{
                                                logHistory.setJumlahPajak(0);
                                            }
                                            logHistory.setTahun(pbb.getTahun());
                                            logHistory.setBulan("");
                                            logHistory.setInstansi(pbb.getInstansi());
                                            if(!pbb.getDenda().equals("")){
                                                logHistory.setDenda(Double.valueOf(pbb.getDenda()));
                                            }else{
                                                logHistory.setDenda(0);
                                            }
                                            
                                            logHistory.setAlamat(pbb.getAlamat());
                                            logHistory.setLetakObjeckPajak(pbb.getLetakObjectPajak());

                                            if(!pbb.getLuasBangunan().equals("")){
                                                logHistory.setLuasBangunan(Double.valueOf(pbb.getLuasBangunan()));
                                            }else{
                                                logHistory.setLuasBangunan(0);
                                            }

                                            if(!pbb.getLuasBumi().equals("")){
                                                logHistory.setLuasBumi(Double.valueOf(pbb.getLuasBumi()));
                                            }else{
                                                logHistory.setLuasBumi(0);
                                            }

                                            if(!pbb.getnJOPBangunan().equals("")){
                                                logHistory.setnJOPBangunan(Double.valueOf(pbb.getnJOPBangunan()));
                                            }else{
                                                logHistory.setnJOPBangunan(0);
                                            }

                                            if(!pbb.getnJOPBumi().equals("")){
                                                logHistory.setnJOPBumi(Double.valueOf(pbb.getnJOPBumi()));
                                            }else{
                                                logHistory.setnJOPBumi(0);
                                            }

                                            if(!pbb.getnJOPTKP().equals("")){
                                                logHistory.setnJOPTKP(Double.valueOf(pbb.getnJOPTKP()));
                                            }else{
                                                logHistory.setnJOPTKP(0);
                                            }
                                            
                                            long oid = PstLogHistoryTransaksi.insertExc(logHistory);
                                        }
                                    }
                            }
                        }
                 }  catch (Exception e) {
                    System.out.println("Err Sent CDR :" + e);
                 }
            } catch (Exception e) {
                System.out.println("Err Err Sent CDR :" + e);
            }
    }
     
        public void sentPBBIpRotax(String where) {
        
            try {
                 try{
                       //proses query and sent simpatda ke server
                        Vector vPBB = new Vector();
                        vPBB=SessSimpatda.getListPBBIprotax(where);
                        /*
                            Nop:517101000100200380	--> sNoId
                            nama:PANDE PUTU NITA AGUSTINI	--> sNama
                            jum_tagihan:370680.00	--> jum_tagihan
                            instansi:PBB_BADUNG	--> sInstansi
                            NPWP:1234	--> sKet_1
                            Alamat WP:JL KARTINI 77A RT 000 RW 00	--> sKet_2
                            Letak Objek Pajak:JL GN SARI GG DADI	--> sKet_3
                            Tahun:2013	--> sKet_4
                            Tgl Jatuh Tempo:28 Agustus 2013	--> sKet_5
                            Luas Bumi:400	--> sKet_6
                            Luas Bangunan:260	--> sKet_7
                            NJOP Bumi:134,000,000	--> sKet_8
                            NJOP Bangunan:251,680,000	--> sKet_9
                            NJOPTKP:15.000.000	--> sKet_10
                            Denda:0	--> sKet_11
                            Formula:(NJOP Bumi + NJOP Bangunan - NJOPTKP) X 0,1 Persen + Denda--> sKet_12
                            Terbilang:Tiga ratus tujuh puluh ribu enam ratus delapan puluh rupiah	--> sKet_13


                         */
                        EchoTagihanInsert echo = new EchoTagihanInsert();
                        if(vPBB.size()>0){
                            for (int i = 0; i < vPBB.size(); i++) {
                                
                                    Pbb pbb = (Pbb) vPBB.get(i);
                                    
                                     /*get previous payment on this SPPT, count faktor pengurang*/
                                    double totPambayaran = Double.valueOf(pbb.getJumlahTagihan());//SessPbbIprotax.PerhitunganPbbYangHarusDibayar(pbb.getId(), pbb.getTahun(), pbb.getJumlahTagihan());

                                    /*count denda adm sppt*/
                                    double denda=Math.ceil(Double.valueOf(pbb.getDenda()));//SessPbbIprotax.PerhitunganDenda(pbb.getId(),  pbb.getTahun(), pbb.getTglJatuhTempo(), pbb.getJumlahTagihan(), totPambayaran);
                                    
                                    /*total yang harus dibayarkan*/
                                    double ygHarusDibayar=totPambayaran+denda;
                                    
                                    try{
                                        pbb.setJumlahTagihan(String.valueOf(ygHarusDibayar));
                                    }catch(Exception ex){
                                    }
                                    
                                    
                                    TagihanInsert tagihanInsert = new TagihanInsert();
                                    tagihanInsert.setsUser(AppSetting.USERNAME_PBB);//1
                                    tagihanInsert.setSPassword(AppSetting.PWD_PBB);//2
                                    tagihanInsert.setSNoId(""+pbb.getId());//3//sNoId
                                    tagihanInsert.setSNama(""+pbb.getNama());//4//sNama
                                    tagihanInsert.setJumTagihan(ygHarusDibayar);//5 jum_tagihan
                                    tagihanInsert.setSInstansi(AppSetting.INSTANSI_PBB);//6//sInstansi
                                    tagihanInsert.setSKet_1(""+pbb.getNpwpd());//NPWP//7 //sKet_1
                                    tagihanInsert.setSKet_2(""+pbb.getAlamat());//sKet_2//Alamat
                                    tagihanInsert.setSKet_3(""+pbb.getLetakObjectPajak());//Letak Objek Pajak
                                    tagihanInsert.setSKet_4(""+pbb.getTahun());//tahun//10
                                    tagihanInsert.setSKet_5(""+pbb.getTglJatuhTempo());//11//jatuh tempo
                                    tagihanInsert.setSKet_6(""+pbb.getLuasBumi());//12//luas bangunan
                                    tagihanInsert.setSKet_7(""+pbb.getLuasBangunan());//13
                                    tagihanInsert.setSKet_8(""+pbb.getnJOPBumi());//14
                                    tagihanInsert.setSKet_9(""+pbb.getnJOPBangunan());
                                    tagihanInsert.setSKet_10(""+pbb.getnJOPTKP());
                                    
                                    //proses denda
                                    //step 1 cari total pembayaran yang pernah dilakukan
                                    try{
                                        pbb.setDenda(Formater.formatNumber(denda, "#,###,##0"));
                                    }catch(Exception ex){
                                    }
                                    
                                    tagihanInsert.setSKet_11(""+pbb.getDenda());
                                    
                                    //proses formula
                                    pbb.setFormula("("+pbb.getnJOPBumi()+" + "+pbb.getnJOPBangunan()+" - "+pbb.getnJOPTKP()+") X "+(pbb.getTarifSppt()*(pbb.getNjkpSppt()/100))+" % + "+pbb.getDenda());
                                    tagihanInsert.setSKet_12(""+pbb.getFormula());
                                    
                                    if(!pbb.getJumlahTagihan().equals("")){
                                           double total = Double.valueOf(pbb.getJumlahTagihan());
                                           long mylong = (long)(total);
                                           ConvertAngkaToHuruf convert = new ConvertAngkaToHuruf(mylong);
                                           pbb.setTerbilang(convert.getText() +" rupiah ");
                                           tagihanInsert.setSKet_13(""+pbb.getTerbilang());
                                    }else{
                                       tagihanInsert.setSKet_13(""+pbb.getTerbilang());
                                    }
                                    
//                                  String resp_code = echo.action(tagihanInsert);
//                                  massage="Insert ID "+pbb.getNpwpd()+" Proses : "+resp_code;
                                    String resp_code ="";
                                    boolean cekHistory=false;
                                    //cekHistory = SessSimpatda.check(pbb.getId(),pbb.getTahun(),pbb.getJumlahTagihan(),"",pbb.getInstansi());
                                    
                                    if(!cekHistory){
                                        resp_code = echo.action(tagihanInsert);
                                        massage="Insert ID "+pbb.getNpwpd()+" Proses : "+resp_code;
                                        if(resp_code.equals("00")){
                                            //insert history
                                            LogHistoryTransaksi logHistory = new LogHistoryTransaksi();
                                            logHistory.setId(pbb.getId());
                                            logHistory.setNama(pbb.getNama());
                                            if(!pbb.getJumlahTagihan().equals("")){
                                                logHistory.setJumlahPajak(Double.valueOf(pbb.getJumlahTagihan()));
                                            }else{
                                                logHistory.setJumlahPajak(0);
                                            }
                                            logHistory.setTahun(pbb.getTahun());
                                            logHistory.setBulan("");
                                            logHistory.setInstansi(pbb.getInstansi());
                                            if(!pbb.getDenda().equals("")){
                                                logHistory.setDenda(denda);
                                            }else{
                                                logHistory.setDenda(0);
                                            }
                                            
                                            logHistory.setAlamat(pbb.getAlamat());
                                            logHistory.setLetakObjeckPajak(pbb.getLetakObjectPajak());

                                            if(!pbb.getLuasBangunan().equals("")){
                                                logHistory.setLuasBangunan(pbb.getDluasBangunan());
                                            }else{
                                                logHistory.setLuasBangunan(0);
                                            }

                                            if(!pbb.getLuasBumi().equals("")){
                                                logHistory.setLuasBumi(pbb.getDluasBumi());
                                            }else{
                                                logHistory.setLuasBumi(0);
                                            }

                                            if(!pbb.getnJOPBangunan().equals("")){
                                                logHistory.setnJOPBangunan(pbb.getDnJOPBangunan());
                                            }else{
                                                logHistory.setnJOPBangunan(0);
                                            }

                                            if(!pbb.getnJOPBumi().equals("")){
                                                logHistory.setnJOPBumi(pbb.getDnJOPBumi());
                                            }else{
                                                logHistory.setnJOPBumi(0);
                                            }

                                            if(!pbb.getnJOPTKP().equals("")){
                                                logHistory.setnJOPTKP(pbb.getDnJOPTKP());
                                            }else{
                                                logHistory.setnJOPTKP(0);
                                            }
                                            
                                            long oid = PstLogHistoryTransaksi.insertExc(logHistory);
                                        }
                                    }
                            }
                        }
                 }  catch (Exception e) {
                    System.out.println("Err Sent CDR :" + e);
                 }
            } catch (Exception e) {
                System.out.println("Err Err Sent CDR :" + e);
            }
    }
    
    public void prosesBphtb(String var) {
            String[] splits = var.split(",");
            int count=0;
            String idTagihan="";
            String tahun="";
            String bulan="";
            for(String asset: splits){
                if(asset!=""){
                       String[] splitsDua = asset.split(";");
                       for(String value: splitsDua){
                           count=count+1;
                           if(count==1){
                               idTagihan=value;
                           }
                           if(count==2){
                               tahun=value;
                               //String whereSent= " WHERE NPWPD='"+idTagihan+"' AND BULAN='"+bulan+"' AND TAHUN='"+tahun+"'";
                               //String whereSent=" WHERE NOP='"+idTagihan+"' AND TAHUN='"+tahun+"'";
                               String whereSent= " WHERE ID='"+idTagihan+"' AND NOP='"+tahun+"'";
                               sentBphtb(whereSent);
                               count=0;
                           }
                       } 
                }
            }
    }
	
	public void prosesBphtbIprotax(String var) {
            String[] splits = var.split(",");
            int count=0;
            String idTagihan="";
            String tahun="";
            String bulan="";
            for(String asset: splits){
                if(asset!=""){
                       String[] splitsDua = asset.split(";");
                       for(String value: splitsDua){
                           count=count+1;
                           if(count==1){
                               idTagihan=value;
                           }
                           if(count==2){
                               tahun=value;
                               //String whereSent= " WHERE NPWPD='"+idTagihan+"' AND BULAN='"+bulan+"' AND TAHUN='"+tahun+"'";
                               //String whereSent=" WHERE NOP='"+idTagihan+"' AND TAHUN='"+tahun+"'";
                               String whereSent= " WHERE NO_ID='"+idTagihan+"' AND SNOID='"+tahun+"'";
                               sentBphtbIprotax(whereSent);
                               count=0;
                           }
                       } 
                }
            }
    }
    
    public void sentBphtb(String where) {
        
            try {
                 try{
                       //proses query and sent simpatda ke server
                        Vector vSimpatda = new Vector();
                        vSimpatda=SessSimpatda.getListBphtb(where);
                        /*
                         id --> sNoId   
                         nama --> sNama   
                         jum_tagihan --> jum_tagihan   
                         instansi --> sInstansi: BPHTB_GIANYAR   
                         NOP --> sKet_1
                         Letak Objek Pajak --> sKet2
                         */
                        EchoTagihanInsert echo = new EchoTagihanInsert();
                        if(vSimpatda.size()>0){
                            for (int i = 0; i < vSimpatda.size(); i++) {
                                    Bphtb bphtb = (Bphtb) vSimpatda.get(i);
                                    
                                    TagihanInsert tagihanInsert = new TagihanInsert();
                                    tagihanInsert.setsUser(AppSetting.USERNAME_BPHTB);//1
                                    tagihanInsert.setSPassword(AppSetting.PWD_BPHTB);//2
                                    tagihanInsert.setSNoId(""+bphtb.getId());//3
                                    tagihanInsert.setSNama(""+bphtb.getNama());//4
                                    tagihanInsert.setJumTagihan(Double.valueOf(bphtb.getJumlahTagihan()));//5
                                    tagihanInsert.setSInstansi(AppSetting.INSTANSI_BPHTB);//6
                                    tagihanInsert.setSKet_1(""+bphtb.getNop());//ALAMAT//7
                                    tagihanInsert.setSKet_2(""+bphtb.getLetakObjectPajak());//BULAN//8
                                    
                                    //tagihanInsert.setSKet_3(""+bphtb.getPokok());//TAHUN//9
                                    //tagihanInsert.setSKet_4(""+bphtb.getDenda());//POKOK//10
                                    String valStr = Formater.formatNumber(Double.valueOf(bphtb.getPokok()), "#,###");
                                    tagihanInsert.setSKet_3(""+valStr);//TAHUN//9
                                    
                                    String denda="0";
                                    if(!bphtb.getDenda().equals("")){
                                        denda = Formater.formatNumber(Double.valueOf(bphtb.getDenda()), "#,###");
                                    }
                                    tagihanInsert.setSKet_4(""+denda);//POKOK//10
                                    
                                    tagihanInsert.setSKet_5("");//11
                                    tagihanInsert.setSKet_6("");//12
                                    tagihanInsert.setSKet_7("");//13
                                    tagihanInsert.setSKet_8("");//14
                                    tagihanInsert.setSKet_9("");
                                    tagihanInsert.setSKet_10("");
                                    tagihanInsert.setSKet_11("");
                                    tagihanInsert.setSKet_12("");
                                    tagihanInsert.setSKet_13("");
                                    
//                                    String resp_code = echo.action(tagihanInsert);
//                                    massage="Insert ID "+bphtb.getId()+" Proses : "+resp_code;
                                    String resp_code ="";
                                    boolean cekHistory=false;
                                    //cekHistory = SessSimpatda.check(bphtb.getId(),"",bphtb.getJumlahTagihan(),"",bphtb.getInstansi());
                                    
                                    if(!cekHistory){
                                        resp_code = echo.action(tagihanInsert);
                                        massage="Insert ID "+bphtb.getId()+" Proses : "+resp_code;
                                        if(resp_code.equals("00")){
                                            //insert history
                                            LogHistoryTransaksi logHistory = new LogHistoryTransaksi();
                                            logHistory.setId(bphtb.getId());
                                            logHistory.setNama(bphtb.getNama());
                                            if(!bphtb.getJumlahTagihan().equals("")){
                                                logHistory.setJumlahPajak(Double.valueOf(bphtb.getJumlahTagihan()));
                                            }else{
                                                logHistory.setJumlahPajak(0);
                                            }
                                            logHistory.setTahun("");
                                            logHistory.setBulan("");
                                            logHistory.setInstansi(bphtb.getInstansi());
                                            logHistory.setDenda(0);
                                            
                                            long oid = PstLogHistoryTransaksi.insertExc(logHistory);
                                        }
                                    } 
                                   
                            }
                        }
                 }  catch (Exception e) {
                    System.out.println("Err Sent CDR :" + e);
                 }
            } catch (Exception e) {
                System.out.println("Err Err Sent CDR :" + e);
            }
    } 
	
	public void sentBphtbIprotax(String where) {
        
            try {
                 try{
                       //proses query and sent simpatda ke server
                        Vector vSimpatda = new Vector();
                        vSimpatda=SessSimpatda.getListBphtbIprotax(where);
                        /*
                         id --> sNoId   
                         nama --> sNama   
                         jum_tagihan --> jum_tagihan   
                         instansi --> sInstansi: BPHTB_GIANYAR   
                         NOP --> sKet_1
                         Letak Objek Pajak --> sKet2
                         */
                        EchoTagihanInsert echo = new EchoTagihanInsert();
                        if(vSimpatda.size()>0){
                            for (int i = 0; i < vSimpatda.size(); i++) {
                                    BphtbIprotax bphtb = (BphtbIprotax) vSimpatda.get(i);
                                    
                                    TagihanInsert tagihanInsert = new TagihanInsert();
                                    tagihanInsert.setsUser(AppSetting.USERNAME_BPHTB);//1
                                    tagihanInsert.setSPassword(AppSetting.PWD_BPHTB);//2
                                    tagihanInsert.setSNoId(""+bphtb.getNoId());//3
                                    tagihanInsert.setSNama(""+bphtb.getNama());//4
                                    tagihanInsert.setJumTagihan(Double.valueOf(bphtb.getJumTagihan()));//5
                                    tagihanInsert.setSInstansi(AppSetting.INSTANSI_BPHTB);//6
                                    tagihanInsert.setSKet_1(""+bphtb.getsNoId());//ALAMAT//7
                                    tagihanInsert.setSKet_2(""+bphtb.getPpat());//BULAN//8
                                    if(!bphtb.getJumTagihan().equals("")){
                                           double total = Double.valueOf(bphtb.getJumTagihan());
                                           long mylong = (long)(total);
                                           ConvertAngkaToHuruf convert = new ConvertAngkaToHuruf(mylong);
                                           bphtb.setTerbilang(convert.getText());
                                           tagihanInsert.setSKet_3(""+bphtb.getTerbilang());
                                    }else{
                                       tagihanInsert.setSKet_3(""+bphtb.getTerbilang());
                                    }
                                    
                                    tagihanInsert.setSKet_4("");//POKOK//10
                                    
                                    tagihanInsert.setSKet_5("");//11
                                    tagihanInsert.setSKet_6("");//12
                                    tagihanInsert.setSKet_7("");//13
                                    tagihanInsert.setSKet_8("");//14
                                    tagihanInsert.setSKet_9("");
                                    tagihanInsert.setSKet_10("");
                                    tagihanInsert.setSKet_11("");
                                    tagihanInsert.setSKet_12("");
                                    tagihanInsert.setSKet_13("");
                                    
//                                    String resp_code = echo.action(tagihanInsert);
//                                    massage="Insert ID "+bphtb.getId()+" Proses : "+resp_code;
                                    String resp_code ="";
                                    boolean cekHistory=false;
                                    //cekHistory = SessSimpatda.check(bphtb.getId(),"",bphtb.getJumlahTagihan(),"",bphtb.getInstansi());
                                    
                                    if(!cekHistory){
                                        resp_code = echo.action(tagihanInsert);
                                        massage="Insert ID "+bphtb.getNoId()+" Proses : "+resp_code;
                                        if(resp_code.equals("00")){
                                            //insert history
                                            LogHistoryTransaksi logHistory = new LogHistoryTransaksi();
                                            logHistory.setId(bphtb.getNoId());
                                            logHistory.setNama(bphtb.getNama());
                                            if(!bphtb.getJumTagihan().equals("")){
                                                logHistory.setJumlahPajak(Double.valueOf(bphtb.getJumTagihan()));
                                            }else{
                                                logHistory.setJumlahPajak(0);
                                            }
                                            logHistory.setTahun("");
                                            logHistory.setBulan("");
                                            logHistory.setInstansi(bphtb.getInstansi());
                                            logHistory.setDenda(0);
                                            
                                            long oid = PstLogHistoryTransaksi.insertExc(logHistory);
                                        }
                                    } 
                                   
                            }
                        }
                 }  catch (Exception e) {
                    System.out.println("Err Sent CDR :" + e);
                 }
            } catch (Exception e) {
                System.out.println("Err Err Sent CDR :" + e);
            }
    }
    
    
    public void sentAutoBphtb(String where) {
        
            try {
                 try{
                       //proses query and sent simpatda ke server
                        Vector vSimpatda = new Vector();
                        vSimpatda=SessSimpatda.getListAutoBphtb(where);
                        /*
                         id --> sNoId   
                         nama --> sNama   
                         jum_tagihan --> jum_tagihan   
                         instansi --> sInstansi: BPHTB_GIANYAR   
                         NOP --> sKet_1
                         Letak Objek Pajak --> sKet2
                         */
                        EchoTagihanInsert echo = new EchoTagihanInsert();
                        if(vSimpatda.size()>0){
                            for (int i = 0; i < vSimpatda.size(); i++) {
                                    Bphtb bphtb = (Bphtb) vSimpatda.get(i);
                                    
                                    TagihanInsert tagihanInsert = new TagihanInsert();
                                    tagihanInsert.setsUser(AppSetting.USERNAME_BPHTB);//1
                                    tagihanInsert.setSPassword(AppSetting.PWD_BPHTB);//2
                                    tagihanInsert.setSNoId(""+bphtb.getId());//3
                                    tagihanInsert.setSNama(""+bphtb.getNama());//4
                                    tagihanInsert.setJumTagihan(Double.valueOf(bphtb.getJumlahTagihan()));//5
                                    tagihanInsert.setSInstansi(AppSetting.INSTANSI_BPHTB);//6
                                    tagihanInsert.setSKet_1(""+bphtb.getNop());//ALAMAT//7
                                    tagihanInsert.setSKet_2(""+bphtb.getLetakObjectPajak());//BULAN//8
                                    
                                    String valStr = Formater.formatNumber(Double.valueOf(bphtb.getPokok()), "#,###");
                                    tagihanInsert.setSKet_3(""+valStr);//TAHUN//9
                                    
                                    String denda="0";
                                    if(!bphtb.getDenda().equals("")){
                                        denda = Formater.formatNumber(Double.valueOf(bphtb.getDenda()), "#,###");
                                    }
                                    tagihanInsert.setSKet_4(""+denda);//POKOK//10
                                    tagihanInsert.setSKet_5("");//11
                                    tagihanInsert.setSKet_6("");//12
                                    tagihanInsert.setSKet_7("");//13
                                    tagihanInsert.setSKet_8("");//14
                                    tagihanInsert.setSKet_9("");
                                    tagihanInsert.setSKet_10("");
                                    tagihanInsert.setSKet_11("");
                                    tagihanInsert.setSKet_12("");
                                    tagihanInsert.setSKet_13("");
                                    
//                                    String resp_code = echo.action(tagihanInsert);
//                                    massage="Insert ID "+bphtb.getId()+" Proses : "+resp_code;
                                    String resp_code ="";
                                    boolean cekHistory=false;
                                    //cekHistory = SessSimpatda.check(bphtb.getId(),"",bphtb.getJumlahTagihan(),"",bphtb.getInstansi());
                                    
                                    if(!cekHistory){
                                        resp_code = echo.action(tagihanInsert);
                                        massage="Insert ID "+bphtb.getId()+" Proses : "+resp_code;
                                        if(resp_code.equals("00")){
                                            //insert history
                                            LogHistoryTransaksi logHistory = new LogHistoryTransaksi();
                                            logHistory.setId(bphtb.getId());
                                            logHistory.setTib(Long.parseLong(bphtb.getId()));
                                            logHistory.setNama(bphtb.getNama());
                                            if(!bphtb.getJumlahTagihan().equals("")){
                                                logHistory.setJumlahPajak(Double.valueOf(bphtb.getJumlahTagihan()));
                                            }else{
                                                logHistory.setJumlahPajak(0);
                                            }
                                            logHistory.setTahun("");
                                            logHistory.setBulan("");
                                            logHistory.setInstansi(bphtb.getInstansi());
                                            logHistory.setDenda(0);
                                            
                                            long oid = PstLogHistoryTransaksi.insertExc(logHistory);
                                        }
                                    } 
                                   
                            }
                        }
                 }  catch (Exception e) {
                    System.out.println("Err Sent CDR :" + e);
                 }
            } catch (Exception e) {
                System.out.println("Err Err Sent CDR :" + e);
            }
    }
    
    
    
    
    public void sentAutoPhr(String where) {
        
            try {
                
                try{
                       //proses query and sent simpatda ke server
                        Vector vSimpatda = new Vector();
                        vSimpatda=SessSimpatda.getListSimpatdaAuto(where);
                        EchoTagihanInsert echo = new EchoTagihanInsert();
                        if(vSimpatda.size()>0){
                            for (int i = 0; i < vSimpatda.size(); i++) {
                                    Simpatda simpatda = (Simpatda) vSimpatda.get(i);
                                    
                                    TagihanInsert tagihanInsert = new TagihanInsert();
                                    tagihanInsert.setsUser(AppSetting.USERNAME_PHR);//1
                                    tagihanInsert.setSPassword(AppSetting.PWD_PHR);//2
                                    tagihanInsert.setSNoId(""+simpatda.getId());//3
                                    tagihanInsert.setSNama(""+simpatda.getNamaSimpatda());//4
                                    tagihanInsert.setJumTagihan(Double.valueOf(simpatda.getJumlahPajakSimpatda()));//5
                                    tagihanInsert.setSInstansi(AppSetting.INSTANSI_PHR);//6
                                    tagihanInsert.setSKet_1(""+simpatda.getAlamat());//ALAMAT//7
                                    tagihanInsert.setSKet_2(""+simpatda.getBulanSimpatda());//BULAN//8
                                    tagihanInsert.setSKet_3(""+simpatda.getTahunSimpatda());//TAHUN//9
                                    tagihanInsert.setSKet_4(""+simpatda.getPokok());//POKOK//10
                                    tagihanInsert.setSKet_5(""+simpatda.getDenda());//11
                                    tagihanInsert.setSKet_6(""+simpatda.getNoSspdSimpatda());//12
                                    tagihanInsert.setSKet_7(""+simpatda.getKeterangan());//13
                                    tagihanInsert.setSKet_8("");//14
                                    tagihanInsert.setSKet_9("");
                                    tagihanInsert.setSKet_10("");
                                    tagihanInsert.setSKet_11("");
                                    tagihanInsert.setSKet_12("");
                                    tagihanInsert.setSKet_13("");
                                    
                                    String resp_code ="";
                                    ///cek apakah di history
                                    boolean cekHistory=false;
                                    if(!cekHistory){
                                        try{
                                            resp_code = echo.action(tagihanInsert);
                                            massage="Insert ID "+simpatda.getNpwpd()+" Proses : "+resp_code;
                                            if(resp_code.equals("00")){
                                                //insert history
                                                LogHistoryTransaksi logHistory = new LogHistoryTransaksi();
                                                logHistory.setId(simpatda.getId());
                                                logHistory.setNama(simpatda.getNamaSimpatda());
                                                if(!simpatda.getJumlahPajakSimpatda().equals("")){
                                                    logHistory.setJumlahPajak(Double.valueOf(simpatda.getJumlahPajakSimpatda()));
                                                }else{
                                                    logHistory.setJumlahPajak(0);
                                                }
                                                logHistory.setTahun(simpatda.getTahunSimpatda());
                                                logHistory.setBulan(simpatda.getBulanSimpatda());
                                                logHistory.setInstansi(simpatda.getInstansi());

                                                try{
                                                    if(!simpatda.getDenda().equals("")){
                                                        logHistory.setDenda(Double.valueOf(simpatda.getDenda()));
                                                    }else{
                                                        logHistory.setDenda(0);
                                                    }
                                                }catch(Exception ex){
                                                    logHistory.setDenda(0);
                                                }   

                                                try{
                                                    if(!simpatda.getPokok().equals("")){
                                                        logHistory.setPokok(Double.valueOf(simpatda.getPokok()));
                                                    }else{
                                                        logHistory.setPokok(0);
                                                    }
                                                }catch(Exception ex){
                                                    logHistory.setPokok(0);
                                                }
                                                logHistory.setAlamat(simpatda.getAlamat());

                                                long oid = PstLogHistoryTransaksi.insertExc(logHistory);
                                            }
                                        }catch(Exception ex){
                                            DTaxManagerAutomaticPhr.running=false;
                                            DTaxManagerAutomaticPhr.note=" Service Stop Cek NPWPD : "+tagihanInsert.getSNoId();
                                        }
                                    }
                            }
                        }
                 }  catch (Exception e) {
                    System.out.println("Err Sent CDR :" + e);
                    DTaxManagerAutomaticPhr.running=false;
                    DTaxManagerAutomaticPhr.note=" Service Stop Database view Compare";
                 }
                
            } catch (Exception e) {
                System.out.println("Err Err Sent CDR :" + e);
                 DTaxManagerAutomaticPhr.running=false;
            }
    }
    
    //28-11-2019 2017132
    public void sentAutoAbt(String where) {
            try {
                try{
                       //proses query and sent simpatda ke server
                        Vector vSimpatda = new Vector();
                        vSimpatda=SessSimpatda.getTagihanAbt(where);
                        EchoTagihanInsert echo = new EchoTagihanInsert();
                        if(vSimpatda.size()>0){
                            for (int i = 0; i < vSimpatda.size(); i++) {
                                    HashMap<String,String> simpatda = (HashMap) vSimpatda.get(i);
                                    
                                    TagihanInsert tagihanInsert = new TagihanInsert();
                                    tagihanInsert.setsUser(AppSetting.USERNAME_ABT);//1
                                    tagihanInsert.setSPassword(AppSetting.PWD_ABT);//2
                                    tagihanInsert.setSNoId(""+simpatda.get("no_tagihan"));//3
                                    tagihanInsert.setSNama(""+simpatda.get("nama"));//4
                                    tagihanInsert.setJumTagihan(Double.valueOf(simpatda.get("jum_tagihan")));//5
                                    tagihanInsert.setSInstansi(AppSetting.INSTANSI_ABT);//6
                                    tagihanInsert.setSKet_1(""+simpatda.get("npwpd"));//ALAMAT//7
                                    tagihanInsert.setSKet_2(""+simpatda.get("pajak_usaha"));//BULAN//8
                                    tagihanInsert.setSKet_3(""+simpatda.get("tahun"));//TAHUN//9
                                    tagihanInsert.setSKet_4(""+simpatda.get("bulan"));//POKOK//10
                                    tagihanInsert.setSKet_5(""+simpatda.get("nama_pemilik"));//11
                                    tagihanInsert.setSKet_6(""+simpatda.get("alamat"));//12
                                    tagihanInsert.setSKet_7(""+simpatda.get("pokok"));//13
                                    tagihanInsert.setSKet_8(""+simpatda.get("denda"));//14
                                    tagihanInsert.setSKet_9(""+simpatda.get("keterangan"));
                                    tagihanInsert.setSKet_10("");
                                    tagihanInsert.setSKet_11("");
                                    tagihanInsert.setSKet_12("");
                                    tagihanInsert.setSKet_13("");
                                    
                                    String resp_code ="";
                                    ///cek apakah di history
                                    boolean cekHistory=false;
                                    if(!cekHistory){
                                        try{
                                            InqueryProses inqueryProses = new InqueryProses();
                                            inqueryProses.setsUser(tagihanInsert.getsUser());
                                            inqueryProses.setsPassword(tagihanInsert.getSPassword());
                                            inqueryProses.setsInstansi(tagihanInsert.getSInstansi());
                                            inqueryProses.setsNoId(tagihanInsert.getSNoId());
                                            if(!inquery.checkTagihan(inqueryProses).equals("00")){
                                                resp_code = echo.action(tagihanInsert);
                                            }
                                            massage="Insert ID "+simpatda.get("npwpd")+" Proses : "+resp_code;
                                            if(resp_code.equals("00")){
                                                //insert history
                                                LogHistoryTransaksi logHistory = new LogHistoryTransaksi();
                                                logHistory.setId(simpatda.get("no_tagihan"));
                                                logHistory.setNama(simpatda.get("nama"));
                                                if(!simpatda.get("jum_tagihan").equals("")){
                                                    logHistory.setJumlahPajak(Double.valueOf(simpatda.get("jum_tagihan")));
                                                }else{
                                                    logHistory.setJumlahPajak(0);
                                                }
                                                logHistory.setTahun(simpatda.get("tahun"));
                                                logHistory.setBulan(simpatda.get("bulan"));
                                                logHistory.setInstansi(AppSetting.INSTANSI_ABT);

                                                try{
                                                    if(!simpatda.get("denda").equals("")){
                                                        logHistory.setDenda(Double.valueOf(simpatda.get("denda")));
                                                    }else{
                                                        logHistory.setDenda(0);
                                                    }
                                                }catch(Exception ex){
                                                    logHistory.setDenda(0);
                                                }   

                                                try{
                                                    if(!simpatda.get("pokok").equals("")){
                                                        logHistory.setPokok(Double.valueOf(simpatda.get("pokok")));
                                                    }else{
                                                        logHistory.setPokok(0);
                                                    }
                                                }catch(Exception ex){
                                                    logHistory.setPokok(0);
                                                }
                                                logHistory.setAlamat(simpatda.get("alamat"));

                                                long oid = PstLogHistoryTransaksi.insertExc(logHistory);
                                            }
                                        }catch(Exception ex){
                                            DTaxManagerAutomaticAbt.running=false;
                                            DTaxManagerAutomaticAbt.note=" Service Stop Cek NPWPD : "+tagihanInsert.getSNoId();
                                        }
                                    }
                            }
                        }
                 }  catch (Exception e) {
                    System.out.println("Err Sent CDR :" + e);
                    DTaxManagerAutomaticAbt.running=false;
                    DTaxManagerAutomaticAbt.note=" Service Stop Database view Compare";
                 }
                
            } catch (Exception e) {
                System.out.println("Err Err Sent CDR :" + e);
                 DTaxManagerAutomaticAbt.running=false;
            }
        DTaxManagerAutomaticAbt.running=false;
    }
    
    //28-11-2019 2017132
    public void sentAutoParkir(String where) {
            try {
                try{
                       //proses query and sent simpatda ke server
                        Vector vSimpatda = new Vector();
                        vSimpatda=SessSimpatda.getTagihanParkir(where);
                        EchoTagihanInsert echo = new EchoTagihanInsert();
                        if(vSimpatda.size()>0){
                            for (int i = 0; i < vSimpatda.size(); i++) {
                                    HashMap<String,String> simpatda = (HashMap) vSimpatda.get(i);
                                    
                                    TagihanInsert tagihanInsert = new TagihanInsert();
                                    tagihanInsert.setsUser(AppSetting.USERNAME_PARKIR);//1
                                    tagihanInsert.setSPassword(AppSetting.PWD_PARKIR);//2
                                    tagihanInsert.setSNoId(""+simpatda.get("no_tagihan"));//3
                                    tagihanInsert.setSNama(""+simpatda.get("nama"));//4
                                    tagihanInsert.setJumTagihan(Double.valueOf(simpatda.get("jum_tagihan")));//5
                                    tagihanInsert.setSInstansi(AppSetting.INSTANSI_PARKIR);//6
                                    tagihanInsert.setSKet_1(""+simpatda.get("npwpd"));//ALAMAT//7
                                    tagihanInsert.setSKet_2(""+simpatda.get("jenis_usaha"));//BULAN//8
                                    tagihanInsert.setSKet_3(""+simpatda.get("alamat"));//TAHUN//9
                                    tagihanInsert.setSKet_4(""+simpatda.get("tahun"));//POKOK//10
                                    tagihanInsert.setSKet_5(""+simpatda.get("bulan"));//11
                                    tagihanInsert.setSKet_6(""+simpatda.get("jatuh_tempo"));//12
                                    tagihanInsert.setSKet_7(""+simpatda.get("tagihan_pajak"));//13
                                    tagihanInsert.setSKet_8(""+simpatda.get("tagihan_admin"));//14
                                    tagihanInsert.setSKet_9(""+simpatda.get("tagihan_denda"));
                                    tagihanInsert.setSKet_10(""+simpatda.get("waktu"));
                                    tagihanInsert.setSKet_11(""+simpatda.get("keterangan"));
                                    tagihanInsert.setSKet_12("");
                                    tagihanInsert.setSKet_13("");
                                    
                                    String resp_code ="";
                                    ///cek apakah di history
                                    boolean cekHistory=false;
                                    if(!cekHistory){
                                        try{
                                             InqueryProses inqueryProses = new InqueryProses();
                                            inqueryProses.setsUser(tagihanInsert.getsUser());
                                            inqueryProses.setsPassword(tagihanInsert.getSPassword());
                                            inqueryProses.setsInstansi(tagihanInsert.getSInstansi());
                                            inqueryProses.setsNoId(tagihanInsert.getSNoId());
                                            if(!inquery.checkTagihan(inqueryProses).equals("00")){
                                                resp_code = echo.action(tagihanInsert);
                                            }
                                            massage="Insert ID "+simpatda.get("npwpd")+" Proses : "+resp_code;
                                            if(resp_code.equals("00")){
                                                //insert history
                                                LogHistoryTransaksi logHistory = new LogHistoryTransaksi();
                                                logHistory.setId(simpatda.get("npwpd"));
                                                logHistory.setNama(simpatda.get("nama"));
                                                if(!simpatda.get("jum_tagihan").equals("")){
                                                    logHistory.setJumlahPajak(Double.valueOf(simpatda.get("jum_tagihan")));
                                                }else{
                                                    logHistory.setJumlahPajak(0);
                                                }
                                                logHistory.setTahun(simpatda.get("tahun"));
                                                logHistory.setBulan(simpatda.get("bulan"));
                                                logHistory.setInstansi(simpatda.get("kode_instansi"));

                                                try{
                                                    if(!simpatda.get("tagihan_denda").equals("")){
                                                        logHistory.setDenda(Double.valueOf(simpatda.get("tagihan_denda")));
                                                    }else{
                                                        logHistory.setDenda(0);
                                                    }
                                                }catch(Exception ex){
                                                    logHistory.setDenda(0);
                                                }   

                                                try{
                                                    if(!simpatda.get("tagihan_pajak").equals("")){
                                                        logHistory.setPokok(Double.valueOf(simpatda.get("tagihan_pajak")));
                                                    }else{
                                                        logHistory.setPokok(0);
                                                    }
                                                }catch(Exception ex){
                                                    logHistory.setPokok(0);
                                                }
                                                logHistory.setAlamat(simpatda.get("alamat"));

                                                long oid = PstLogHistoryTransaksi.insertExc(logHistory);
                                            }
                                        }catch(Exception ex){
                                            DTaxManagerAutomaticParkir.running=false;
                                            DTaxManagerAutomaticParkir.note=" Service Stop Cek NPWPD : "+tagihanInsert.getSNoId();
                                        }
                                    }
                            }
                        }
                 }  catch (Exception e) {
                    System.out.println("Err Sent CDR :" + e);
                    DTaxManagerAutomaticParkir.running=false;
                    DTaxManagerAutomaticParkir.note=" Service Stop Database view Compare";
                 }
                
            } catch (Exception e) {
                System.out.println("Err Err Sent CDR :" + e);
                 DTaxManagerAutomaticParkir.running=false;
            }
        DTaxManagerAutomaticParkir.running=false;
    }
    //28-11-2019 2017132
    public void sentAutoReklame(String where) {
        
            try {
                
                try{
                       //proses query and sent simpatda ke server
                        Vector vSimpatda = new Vector();
                        vSimpatda=SessSimpatda.getTagihanReklame(where);
                        EchoTagihanInsert echo = new EchoTagihanInsert();
                        if(vSimpatda.size()>0){
                            for (int i = 0; i < vSimpatda.size(); i++) {
                                    HashMap<String,String> simpatda = (HashMap) vSimpatda.get(i);
                                    
                                    TagihanInsert tagihanInsert = new TagihanInsert();
                                    tagihanInsert.setsUser(AppSetting.USERNAME_REKLAME);//1
                                    tagihanInsert.setSPassword(AppSetting.PWD_REKLAME);//2
                                    tagihanInsert.setSNoId(""+simpatda.get("no_tagihan"));//3
                                    tagihanInsert.setSNama(""+simpatda.get("nama"));//4
                                    tagihanInsert.setJumTagihan(Double.valueOf(simpatda.get("jumlah_tagihan")));//5
                                    tagihanInsert.setSInstansi(AppSetting.INSTANSI_REKLAME);//6
                                    tagihanInsert.setSKet_1(""+simpatda.get("lokasi_rek"));//ALAMAT//7
                                    tagihanInsert.setSKet_2(""+simpatda.get("jenis_reklame"));//BULAN//8
                                    tagihanInsert.setSKet_3(""+simpatda.get("luas_reklame"));//TAHUN//9
                                    tagihanInsert.setSKet_4(""+simpatda.get("sisi"));//POKOK//10
                                    tagihanInsert.setSKet_5(""+simpatda.get("jumlah"));//11
                                    tagihanInsert.setSKet_6(""+simpatda.get("tanggal_mulai"));//12
                                    tagihanInsert.setSKet_7(""+simpatda.get("tanggal_selesai"));//13
                                    tagihanInsert.setSKet_8(""+simpatda.get("namaPemohon"));//14
                                    tagihanInsert.setSKet_9(""+simpatda.get("alamatPemohon"));
                                    tagihanInsert.setSKet_10(""+simpatda.get("tanggalDaftar"));
                                    tagihanInsert.setSKet_11(""+simpatda.get("tanggalPenetapan"));
                                    tagihanInsert.setSKet_12(""+simpatda.get("jenis_permohonan"));
                                    tagihanInsert.setSKet_13(""+simpatda.get("pokok"));
                                    tagihanInsert.setSKet_14(""+simpatda.get("denda"));
                                    tagihanInsert.setSKet_15(""+simpatda.get("keterangan"));
                                    
                                    String resp_code ="";
                                    ///cek apakah di history
                                    boolean cekHistory=false;
                                    if(!cekHistory){
                                        try{
                                            InqueryProses inqueryProses = new InqueryProses();
                                            inqueryProses.setsUser(tagihanInsert.getsUser());
                                            inqueryProses.setsPassword(tagihanInsert.getSPassword());
                                            inqueryProses.setsInstansi(tagihanInsert.getSInstansi());
                                            inqueryProses.setsNoId(tagihanInsert.getSNoId());
                                            if(!inquery.checkTagihan(inqueryProses).equals("00")){
                                                resp_code = echo.action(tagihanInsert);
                                            }
                                            massage="Insert ID "+simpatda.get("npwpd")+" Proses : "+resp_code;
                                            if(resp_code.equals("00")){
                                                //insert history
                                                LogHistoryTransaksi logHistory = new LogHistoryTransaksi();
                                                logHistory.setId(simpatda.get("no_tagihan"));
                                                logHistory.setNama(simpatda.get("nama"));
                                                if(!simpatda.get("jumlah_tagihan").equals("")){
                                                    logHistory.setJumlahPajak(Double.valueOf(simpatda.get("jumlah_tagihan")));
                                                }else{
                                                    logHistory.setJumlahPajak(0);
                                                }
                                                logHistory.setTahun(simpatda.get("tahun"));
                                                logHistory.setBulan(simpatda.get("bulan"));
                                                logHistory.setInstansi(simpatda.get("kode_instansi"));

                                                try{
                                                    if(!simpatda.get("denda").equals("")){
                                                        logHistory.setDenda(Double.valueOf(simpatda.get("denda")));
                                                    }else{
                                                        logHistory.setDenda(0);
                                                    }
                                                }catch(Exception ex){
                                                    logHistory.setDenda(0);
                                                }   

                                                try{
                                                    if(!simpatda.get("pokok").equals("")){
                                                        logHistory.setPokok(Double.valueOf(simpatda.get("pokok")));
                                                    }else{
                                                        logHistory.setPokok(0);
                                                    }
                                                }catch(Exception ex){
                                                    logHistory.setPokok(0);
                                                }
                                                logHistory.setAlamat(simpatda.get("alamat"));

                                                long oid = PstLogHistoryTransaksi.insertExc(logHistory);
                                            }
                                        }catch(Exception ex){
                                            DTaxManagerAutomaticReklame.running=false;
                                            DTaxManagerAutomaticReklame.note=" Service Stop Cek NPWPD : "+tagihanInsert.getSNoId();
                                        }
                                    }
                            }
                        }
                 }  catch (Exception e) {
                    System.out.println("Err Sent CDR :" + e);
                    DTaxManagerAutomaticReklame.running=false;
                    DTaxManagerAutomaticReklame.note=" Service Stop Database view Compare";
                 }
                
            } catch (Exception e) {
                System.out.println("Err Err Sent CDR :" + e);
                 DTaxManagerAutomaticReklame.running=false;
            }
        DTaxManagerAutomaticReklame.running=false;
    }
    //28-11-2019 2017132
    public void sentAutoJalan(String where) {
        
            try {
                
                try{
                       //proses query and sent simpatda ke server
                        Vector vSimpatda = new Vector();
                        vSimpatda=SessSimpatda.getTagihanJalan(where);
                        EchoTagihanInsert echo = new EchoTagihanInsert();
                        if(vSimpatda.size()>0){
                            for (int i = 0; i < vSimpatda.size(); i++) {
                                    HashMap<String,String> simpatda = (HashMap) vSimpatda.get(i);
                                    
                                    TagihanInsert tagihanInsert = new TagihanInsert();
                                    tagihanInsert.setsUser(AppSetting.USERNAME_JALAN);//1
                                    tagihanInsert.setSPassword(AppSetting.PWD_JALAN);//2
                                    tagihanInsert.setSNoId(""+simpatda.get("kode_pembayaran"));//3
                                    tagihanInsert.setSNama(""+simpatda.get("nama"));//4
                                    tagihanInsert.setJumTagihan(Double.valueOf(simpatda.get("jumlah_tagihan")));//5
                                    tagihanInsert.setSInstansi(AppSetting.INSTANSI_JALAN);//6
                                    tagihanInsert.setSKet_1(""+simpatda.get("npwpd"));//ALAMAT//7
                                    tagihanInsert.setSKet_2(""+simpatda.get("jenis_usaha"));//BULAN//8
                                    tagihanInsert.setSKet_3(""+simpatda.get("alamat"));//TAHUN//9
                                    tagihanInsert.setSKet_4(""+simpatda.get("tahun"));//POKOK//10
                                    tagihanInsert.setSKet_5(""+simpatda.get("bulan"));//11
                                    tagihanInsert.setSKet_6(""+simpatda.get("jatuh_tempo"));//12
                                    tagihanInsert.setSKet_7(""+simpatda.get("tagihan_pajak"));//13
                                    tagihanInsert.setSKet_8(""+simpatda.get("tagihan_admin"));//14
                                    tagihanInsert.setSKet_9(""+simpatda.get("tagihan_denda"));
                                    tagihanInsert.setSKet_10(""+simpatda.get("waktu"));
                                    tagihanInsert.setSKet_11(""+simpatda.get("keterangan"));
                                    tagihanInsert.setSKet_12("");
                                    tagihanInsert.setSKet_13("");
                                    
                                    String resp_code ="";
                                    ///cek apakah di history
                                    boolean cekHistory=false;
                                    if(!cekHistory){
                                        try{
                                            InqueryProses inqueryProses = new InqueryProses();
                                            inqueryProses.setsUser(tagihanInsert.getsUser());
                                            inqueryProses.setsPassword(tagihanInsert.getSPassword());
                                            inqueryProses.setsInstansi(tagihanInsert.getSInstansi());
                                            inqueryProses.setsNoId(tagihanInsert.getSNoId());
                                            if(!inquery.checkTagihan(inqueryProses).equals("00")){
                                                resp_code = echo.action(tagihanInsert);
                                            }
                                            massage="Insert ID "+simpatda.get("npwpd")+" Proses : "+resp_code;
                                            if(resp_code.equals("00")){
                                                //insert history
                                                LogHistoryTransaksi logHistory = new LogHistoryTransaksi();
                                                logHistory.setId(simpatda.get("npwpd"));
                                                logHistory.setNama(simpatda.get("nama"));
                                                if(!simpatda.get("jumlah_tagihan").equals("")){
                                                    logHistory.setJumlahPajak(Double.valueOf(simpatda.get("jumlah_tagihan")));
                                                }else{
                                                    logHistory.setJumlahPajak(0);
                                                }
                                                logHistory.setTahun(simpatda.get("tahun"));
                                                logHistory.setBulan(simpatda.get("bulan"));
                                                logHistory.setInstansi(simpatda.get("kode_instansi"));

                                                try{
                                                    if(!simpatda.get("tagihan_denda").equals("")){
                                                        logHistory.setDenda(Double.valueOf(simpatda.get("tagihan_denda")));
                                                    }else{
                                                        logHistory.setDenda(0);
                                                    }
                                                }catch(Exception ex){
                                                    logHistory.setDenda(0);
                                                }   

                                                try{
                                                    if(!simpatda.get("tagihan_pajak").equals("")){
                                                        logHistory.setPokok(Double.valueOf(simpatda.get("tagihan_pajak")));
                                                    }else{
                                                        logHistory.setPokok(0);
                                                    }
                                                }catch(Exception ex){
                                                    logHistory.setPokok(0);
                                                }
                                                logHistory.setAlamat(simpatda.get("alamat"));

                                                long oid = PstLogHistoryTransaksi.insertExc(logHistory);
                                            }
                                        }catch(Exception ex){
                                            DTaxManagerAutomaticJalan.running=false;
                                            DTaxManagerAutomaticJalan.note=" Service Stop Cek NPWPD : "+tagihanInsert.getSNoId();
                                        }
                                    }
                            }
                        }
                 }  catch (Exception e) {
                    System.out.println("Err Sent CDR :" + e);
                    DTaxManagerAutomaticJalan.running=false;
                    DTaxManagerAutomaticJalan.note=" Service Stop Database view Compare";
                 }
                
            } catch (Exception e) {
                System.out.println("Err Err Sent CDR :" + e);
                 DTaxManagerAutomaticJalan.running=false;
            }
        DTaxManagerAutomaticJalan.running=false;
    }
    
    public void prosesRetribusi(String var) {
            String[] splits = var.split(",");
            int count=0;
            String idTagihan="";
            String tahun="";
            String bulan="";
            for(String asset: splits){
                if(asset!=""){
                       String[] splitsDua = asset.split(";");
                       for(String value: splitsDua){
                           count=count+1;
                           if(count==1){
                               idTagihan=value;
                           }
                           if(count==2){
                               tahun=value;
                               //String whereSent= " WHERE NPWPD='"+idTagihan+"' AND BULAN='"+bulan+"' AND TAHUN='"+tahun+"'";
                               //String whereSent=" WHERE NOP='"+idTagihan+"' AND TAHUN='"+tahun+"'";
                               //String whereSent= " WHERE ID='"+idTagihan+"' AND NOP='"+tahun+"'";
                               String whereSent= " WHERE ID='"+idTagihan+"'";
                               sentRetribusi(whereSent);
                               count=0;
                           }
                       } 
                }
            }
    }
    
    public void sentRetribusi(String where) {
        
            try {
                 try{
                       //proses query and sent simpatda ke server
                        Vector vRetribusi = new Vector();
                        vRetribusi=SessSimpatda.getListRetribusi(where);
                        /*
                         id --> sNoId   
                         nama --> sNama   
                         jum_tagihan --> jum_tagihan   
                         instansi --> sInstansi: RETRIBUSI_GIANYAR   
                         tanggal_penerimaan --> sKet_1
                         */
                        EchoTagihanInsert echo = new EchoTagihanInsert();
                        if(vRetribusi.size()>0){
                            for (int i = 0; i < vRetribusi.size(); i++) {
                                    Retribusi retribusi = (Retribusi) vRetribusi.get(i);
                                    
                                    TagihanInsert tagihanInsert = new TagihanInsert();
                                    tagihanInsert.setsUser(AppSetting.USERNAME_RETRIBUSI);//1
                                    tagihanInsert.setSPassword(AppSetting.PWD_RETRIBUSI);//2
                                    tagihanInsert.setSNoId(""+retribusi.getNoRekening());//3
                                    tagihanInsert.setSNama(""+retribusi.getNama());//4
                                    tagihanInsert.setJumTagihan(Double.valueOf(retribusi.getJumlahTagihan()));//5
                                    tagihanInsert.setSInstansi(AppSetting.INSTANSI_RETRIBUSI);//6
                                    tagihanInsert.setSKet_1(""+retribusi.getTanggalPenerimaan());//Tanggal
                                    tagihanInsert.setSKet_2("");//BULAN//8
                                    tagihanInsert.setSKet_3("");//TAHUN//9
                                    tagihanInsert.setSKet_4("");//POKOK//10
                                    tagihanInsert.setSKet_5("");//11
                                    tagihanInsert.setSKet_6("");//12
                                    tagihanInsert.setSKet_7("");//13
                                    tagihanInsert.setSKet_8("");//14
                                    tagihanInsert.setSKet_9("");
                                    tagihanInsert.setSKet_10("");
                                    tagihanInsert.setSKet_11("");
                                    tagihanInsert.setSKet_12("");
                                    tagihanInsert.setSKet_13("");
                                    
//                                  String resp_code = echo.action(tagihanInsert);
//                                  massage="Insert ID "+bphtb.getId()+" Proses : "+resp_code;
                                    String resp_code ="";
                                    boolean cekHistory=false;
                                    cekHistory = SessSimpatda.checkHistoryRetribusi(retribusi.getNoRekening(),retribusi.getTahun(),retribusi.getBulan(),retribusi.getTanggal());
                                    
                                    if(!cekHistory){
                                        resp_code = echo.action(tagihanInsert);
                                        massage="Insert ID "+retribusi.getNoRekening()+" Proses : "+resp_code;
                                        
                                        if(resp_code.equals("00")){
                                            
                                            //insert history
                                            LogHistoryTransaksi logHistory = new LogHistoryTransaksi();
                                            logHistory.setId(retribusi.getNoRekening());
                                            logHistory.setNama(retribusi.getNama());
                                            
                                            if(!retribusi.getJumlahTagihan().equals("")){
                                                logHistory.setJumlahPajak(Double.valueOf(retribusi.getJumlahTagihan()));
                                            }else{
                                                logHistory.setJumlahPajak(0);
                                            }
                                            
                                            logHistory.setTahun(retribusi.getTahun());
                                            logHistory.setBulan(retribusi.getBulan());
                                            logHistory.setTanggal(retribusi.getTanggal());
                                            logHistory.setInstansi(retribusi.getInstansi());
                                            logHistory.setIdKey(retribusi.getIdKey());
                                            
                                            SimpleDateFormat formatter = new SimpleDateFormat("dd-MMM-yy");
                                            String dateStringTransaksi = ""+retribusi.getTanggalPenerimaan();
                                            try {
                                                    Date transaksiDate = formatter.parse(dateStringTransaksi);
                                                    logHistory.setTanggalRetribusi(transaksiDate);
                                            } catch (Exception e) {
                                                    e.printStackTrace();
                                            }
                                            
                                            logHistory.setDenda(0);
                                            
                                            long oid = PstLogHistoryTransaksi.insertExc(logHistory);
                                            
                                        }
                                        
                                    } 
                            }
                        }
                 }  catch (Exception e) {
                    System.out.println("Err Sent CDR :" + e);
                 }
            } catch (Exception e) {
                System.out.println("Err Err Sent CDR :" + e);
            }
    }
    
    /**
     * PAYMENT PROSES
     */
    
    
    public void inputPaymentPHR(String dateLaporan, String noID) {
        
            try {
                 try{
                        
                        Vector vPaymentPhr = new Vector();
                        EchoLaporanPaymentDetail echoLaporan = new EchoLaporanPaymentDetail();
                        Date newDay=new Date();
                        LaporanPayment laporanPayment = new LaporanPayment();
                        
                        laporanPayment.setsUser(AppSetting.USERNAME_PHR);
                        laporanPayment.setsPassword(AppSetting.PWD_PHR);
                        laporanPayment.setsInstansi(AppSetting.INSTANSI_PHR);
                        laporanPayment.setsNoId(""+noID);
                        laporanPayment.setsDate(""+dateLaporan);
                        vPaymentPhr = echoLaporan.getListPaymentDetailPHR(laporanPayment);
                        System.out.println(" data berhasil di ambil dari server ");
                        if(vPaymentPhr.size()>0){
                            for (int i = 0; i < vPaymentPhr.size(); i++) {
                                    System.out.println(" proses pengambilan data ");
                                    Payment payment = (Payment) vPaymentPhr.get(i);
                                    PaymentPhr paymentPhr = new PaymentPhr();
                                    paymentPhr.setNoSspd(payment.getId());
                                    paymentPhr.setNpwpd(payment.getNoId());//?
                                    paymentPhr.setMasaPajak(""+payment.getBulan());
                                    paymentPhr.setTahunPajak(""+payment.getTahun());
                                    double absoluteTagihan=0;
                                    if(!payment.getTagihan().equals("")){
                                        paymentPhr.setJumlahBayar(Double.valueOf(payment.getTagihan()));
                                        absoluteTagihan= Math.abs(paymentPhr.getJumlahBayar());
                                    }else{
                                        paymentPhr.setJumlahBayar(0);
                                    }
                                    paymentPhr.setNama(payment.getNama());
                                    
                                    if(!payment.getBiayaAdm().equals("")){
                                        paymentPhr.setBiayaAdministrasi(Double.valueOf(payment.getBiayaAdm()));
                                    }else{
                                        paymentPhr.setBiayaAdministrasi(0);
                                    }
                                    
                                    if(!payment.getDenda().equals("")){
                                        paymentPhr.setDenda(Double.valueOf(payment.getDenda()));
                                    }else{
                                        paymentPhr.setDenda(0);
                                    }
                                    if(!payment.getPokok().equals("")){
                                        paymentPhr.setPokok(Double.valueOf(payment.getPokok()));
                                    }else{
                                        paymentPhr.setPokok(0);
                                    }
                                    
                                    SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
                                    String dateStringTransaksi = ""+payment.getTglTx();
                                    try {
                                            Date transaksiDate = formatter.parse(dateStringTransaksi);
                                            
                                            paymentPhr.setTglRekam(transaksiDate);
                                            paymentPhr.setTanggal(transaksiDate);
                                            
                                    } catch (Exception e) {
                                            e.printStackTrace();
                                    }
                                    
                                    
                                    paymentPhr.setIdPayment(payment.getId());
                                    
                                    paymentPhr.setStatus(payment.getStsReversal());
                                    
                                    paymentPhr.setIdRekam("090909090");
                                    
                                    try{
                                        
                                        boolean cekHistory = SessSimpatda.checkPaymentPhr(payment.getId());
                                        if(cekHistory){
                                            String idKey = SessSimpatda.checkKeyId(payment.getNoId(), payment.getTahun(), payment.getBulan(), absoluteTagihan);
                                            paymentPhr.setIdKey(idKey);
                                            long oid = PstPaymentPhr.insertExc(paymentPhr);
                                            long oid2 = PstPaymentPhrAll.insertExc(paymentPhr);
                                            if(payment.getStsReversal().equals("1")){
                                                String update = SessSimpatda.updateStatusRaversal(payment.getNoId(), payment.getTahun(), payment.getBulan(), absoluteTagihan);
                                                String update_sll = SessSimpatda.updateStatusRaversalPhrAll(payment.getNoId(), payment.getTahun(), payment.getBulan(), absoluteTagihan);
                                            }
                                        }
                                    }catch(Exception ex){
                                        System.out.print("Tidak bisa proses input payment");
                                    }         
                            }
                        }
                 }  catch (Exception e) {
                    System.out.println("Err Sent CDR :" + e);
                 }
            } catch (Exception e) {
                System.out.println("Err Err Sent CDR :" + e);
            }
    }
    
    //27-11-2019 => 2017132
    public void inputPaymentABT(String dateLaporan, String noID) {
        
            try {
                 try{
                        
                        Vector vPaymentAbt = new Vector();
                        EchoLaporanPaymentDetail echoLaporan = new EchoLaporanPaymentDetail();
                        Date newDay=new Date();
                        LaporanPayment laporanPayment = new LaporanPayment();
                        
                        laporanPayment.setsUser(AppSetting.USERNAME_ABT);
                        laporanPayment.setsPassword(AppSetting.PWD_ABT);
                        laporanPayment.setsInstansi(AppSetting.INSTANSI_ABT);
                        laporanPayment.setsNoId(""+noID);
                        laporanPayment.setsDate(""+dateLaporan);
                        vPaymentAbt = echoLaporan.getListPaymentDetailABT(laporanPayment);
                        System.out.println(" data berhasil di ambil dari server ");
                        if(vPaymentAbt.size()>0){
                            for (int i = 0; i < vPaymentAbt.size(); i++) {
                                    System.out.println(" proses pengambilan data ");
                                    Payment payment = (Payment) vPaymentAbt.get(i);
                                    PaymentAbtforAbtH paymentAbt = new PaymentAbtforAbtH();
                                    paymentAbt.setIdBank(payment.getNoId());//id_bank
                                    paymentAbt.setInstansi(payment.getInstansi());//instansi
                                    paymentAbt.setNoId(payment.getId());//no_id(no_tagihan)
                                    paymentAbt.setNama(payment.getNama());//nama
                                    double absoluteTagihan=0;//tagihan
                                    if(!payment.getTagihan().equals("")){
                                        paymentAbt.setTagihan(Double.valueOf(payment.getTagihan()));
                                        absoluteTagihan= Math.abs(Double.valueOf(paymentAbt.getTagihan()));
                                    }else{
                                        paymentAbt.setTagihan(0);
                                    }
                                    paymentAbt.setKetTagihan(payment.getKeterangan());//keterangan
                                    paymentAbt.setTagihanLain(Double.valueOf(payment.getTagihanLain()));//tagihan lain
                                    if(!payment.getBiayaAdm().equals("")){
                                        paymentAbt.setBiayaAdm(Double.valueOf(payment.getBiayaAdm()));//biaya admin
                                    }else{
                                        paymentAbt.setBiayaAdm(0);
                                    }
                                    paymentAbt.setAlamat(payment.getAlamatWp());//alamat
                                    paymentAbt.setBulan(payment.getBulan());//bulan
                                    paymentAbt.setTahun(payment.getTahun());//tahun
                                    if(!payment.getPokok().equals("")){
                                        paymentAbt.setPokok(Double.valueOf(payment.getPokok()));//pokok
                                    }else{
                                        paymentAbt.setPokok(0);
                                    }
                                    if(!payment.getDenda().equals("")){
                                        paymentAbt.setDenda(Double.valueOf(payment.getDenda()));//denda
                                    }else{
                                        paymentAbt.setDenda(0);
                                    }
                                    paymentAbt.setNpwpd(payment.getNpwp());//npwpd
                                    paymentAbt.setJenis_usaha(payment.getJenis_usaha());//jenis usaha
                                    paymentAbt.setTglJatuhTemp(null);//tanggal jauh tempo
                                    paymentAbt.setValEntry(0);//val entry
                                    SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
                                    String dateStringTransaksi = ""+payment.getTglTx();
                                    try {
                                            Date transaksiDate = formatter.parse(dateStringTransaksi);//tgl_tx
                                            
                                            paymentAbt.setTglTransaksi(transaksiDate);
                                            paymentAbt.setTglAwal(transaksiDate);
                                            
                                    } catch (Exception e) {
                                            e.printStackTrace();
                                    }
                                    paymentAbt.setStatusBayar(Integer.valueOf(payment.getStsBayar()));
                                    paymentAbt.setKdCab(payment.getKdCab());//kd_cabag
                                    paymentAbt.setKdUser(payment.getKdUser());
                                    if(payment.getStsReversal().equals("0")){
                                        paymentAbt.setStatusReversal(0);
                                    }else{
                                        paymentAbt.setStatusReversal(1);
                                    }
                                    paymentAbt.setWaktu(null);
                                    paymentAbt.setTglAwal(null);
                                    try{
                                        
                                        boolean cekHistory = PstPaymentAbtforOpenAbt.checkPayment(payment.getId());
                                        if(cekHistory){
//                                            String idKey = SessSimpatda.checkKeyId(payment.getId(), payment.getTahun(), payment.getBulan(), absoluteTagihan);
//                                            paymentAbt.setIdKey(idKey);
                                            Vector checkData = PstPaymentAbtforAbtH.checkPayment(" "+PstPaymentAbtforAbtH.fieldNames[PstPaymentAbtforAbtH.FLD_IDBANK]+"="+paymentAbt.getIdBank()+" AND "+PstPaymentAbtforAbtH.fieldNames[PstPaymentAbtforAbtH.FLD_STATUSREVERSAL]+"="+paymentAbt.getStatusReversal());
                                            if(checkData.size()>0){
                                                long oid = PstPaymentAbtforAbtH.updateExc(paymentAbt);
                                            }else{
                                                long oid = PstPaymentAbtforAbtH.insertExc(paymentAbt);
                                            }
//                                            long oid2 = PstPaymentAbtAll.insertExc(paymentAbt);
                                            if(payment.getStsReversal().equals("1")){
                                                String update = SessSimpatda.updateStatusRaversal(payment.getId(), payment.getTahun(), payment.getBulan(), absoluteTagihan);
//                                                String update_sll = SessSimpatda.updateStatusRaversalAbtAll(payment.getNoId(), payment.getTahun(), payment.getBulan(), absoluteTagihan);
                                            }
                                        }
                                    }catch(Exception ex){
                                        System.out.print("Tidak bisa proses input payment");
                                    }         
                            }
                        }
                 }  catch (Exception e) {
                    System.out.println("Err Sent CDR :" + e);
                 }
            } catch (Exception e) {
                System.out.println("Err Err Sent CDR :" + e);
            }
    }
    //28-11-2019 => 2017132
    public void inputPaymentPARKIR(String dateLaporan, String noID) {
        
            try {
                 try{
                        
                        Vector vPaymentParkir = new Vector();
                        EchoLaporanPaymentDetail echoLaporan = new EchoLaporanPaymentDetail();
                        Date newDay=new Date();
                        LaporanPayment laporanPayment = new LaporanPayment();
                        
                        laporanPayment.setsUser(AppSetting.USERNAME_PARKIR);
                        laporanPayment.setsPassword(AppSetting.PWD_PARKIR);
                        laporanPayment.setsInstansi(AppSetting.INSTANSI_PARKIR);
                        laporanPayment.setsNoId(""+noID);
                        laporanPayment.setsDate(""+dateLaporan);
                        vPaymentParkir = echoLaporan.getListPaymentDetailPARKIR(laporanPayment);
                        System.out.println(" data berhasil di ambil dari server ");
                        if(vPaymentParkir.size()>0){
                            for (int i = 0; i < vPaymentParkir.size(); i++) {
                                   System.out.println(" proses pengambilan data ");
                                    Payment payment = (Payment) vPaymentParkir.get(i);
                                    PaymentParkirforParkirH paymentAbt = new PaymentParkirforParkirH();
                                    paymentAbt.setIdBank(payment.getNoId());//id_bank
                                    paymentAbt.setInstansi(payment.getInstansi());//instansi
                                    paymentAbt.setNoId(payment.getId());//no_id(no_tagihan)
                                    paymentAbt.setNama(payment.getNama());//nama
                                    double absoluteTagihan=0;//tagihan
                                    if(!payment.getTagihan().equals("")){
                                        paymentAbt.setTagihan(Double.valueOf(payment.getTagihan()));
                                        absoluteTagihan= Math.abs(Double.valueOf(paymentAbt.getTagihan()));
                                    }else{
                                        paymentAbt.setTagihan(0);
                                    }
                                    paymentAbt.setKetTagihan(payment.getKeterangan());//keterangan
                                    paymentAbt.setTagihanLain(Double.valueOf(payment.getTagihanLain()));//tagihan lain
                                    if(!payment.getBiayaAdm().equals("")){
                                        paymentAbt.setBiayaAdm(Double.valueOf(payment.getBiayaAdm()));//biaya admin
                                    }else{
                                        paymentAbt.setBiayaAdm(0);
                                    }
                                    paymentAbt.setAlamat(payment.getAlamatWp());//alamat
                                    paymentAbt.setBulan(payment.getBulan());//bulan
                                    paymentAbt.setTahun(payment.getTahun());//tahun
                                    if(!payment.getPokok().equals("")){
                                        paymentAbt.setPokok(Double.valueOf(payment.getPokok()));//pokok
                                    }else{
                                        paymentAbt.setPokok(0);
                                    }
                                    if(!payment.getDenda().equals("")){
                                        paymentAbt.setDenda(Double.valueOf(payment.getDenda()));//denda
                                    }else{
                                        paymentAbt.setDenda(0);
                                    }
                                    paymentAbt.setNpwpd(payment.getNpwp());//npwpd
                                    paymentAbt.setJenis_usaha(payment.getJenis_usaha());//jenis usaha
                                    paymentAbt.setTglJatuhTemp(null);//tanggal jauh tempo
                                    paymentAbt.setValEntry(0);//val entry
                                    SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
                                    String dateStringTransaksi = ""+payment.getTglTx();
                                    try {
                                            Date transaksiDate = formatter.parse(dateStringTransaksi);//tgl_tx
                                            
                                            paymentAbt.setTglTransaksi(transaksiDate);
                                            paymentAbt.setTglAwal(transaksiDate);
                                            
                                    } catch (Exception e) {
                                            e.printStackTrace();
                                    }
                                    paymentAbt.setStatusBayar(Integer.valueOf(payment.getStsBayar()));
                                    paymentAbt.setKdCab(payment.getKdCab());//kd_cabag
                                    paymentAbt.setKdUser(payment.getKdUser());
                                     if(payment.getStsReversal().equals("0")){
                                        paymentAbt.setStatusReversal(0);
                                    }else{
                                        paymentAbt.setStatusReversal(1);
                                    }
                                    paymentAbt.setWaktu(null);
                                    paymentAbt.setTglAwal(null);
                                     try{
                                        
                                        boolean cekHistory = PstPaymentAbtforOpenAbt.checkPayment(payment.getId());
                                        if(cekHistory){
//                                            String idKey = SessSimpatda.checkKeyId(payment.getId(), payment.getTahun(), payment.getBulan(), absoluteTagihan);
//                                            paymentAbt.setIdKey(idKey);
                                            Vector checkData = PstPaymentParkirforParkirH.checkPayment(" "+PstPaymentAbtforAbtH.fieldNames[PstPaymentAbtforAbtH.FLD_IDBANK]+"="+paymentAbt.getIdBank()+" AND "+PstPaymentAbtforAbtH.fieldNames[PstPaymentAbtforAbtH.FLD_STATUSREVERSAL]+"="+paymentAbt.getStatusReversal());
                                            if(checkData.size()>0){
                                                long oid = PstPaymentParkirforParkirH.updateExc(paymentAbt);
                                            }else{
                                                long oid = PstPaymentParkirforParkirH.insertExc(paymentAbt);
                                            }
//                                            long oid2 = PstPaymentAbtAll.insertExc(paymentAbt);
                                            if(payment.getStsReversal().equals("1")){
                                                String update = SessSimpatda.updateStatusRaversal(payment.getId(), payment.getTahun(), payment.getBulan(), absoluteTagihan);
//                                                String update_sll = SessSimpatda.updateStatusRaversalAbtAll(payment.getNoId(), payment.getTahun(), payment.getBulan(), absoluteTagihan);
                                            }
                                        }
                                    }catch(Exception ex){
                                        System.out.print("Tidak bisa proses input payment");
                                    }           
                            }
                        }
                 }  catch (Exception e) {
                    System.out.println("Err Sent CDR :" + e);
                 }
            } catch (Exception e) {
                System.out.println("Err Err Sent CDR :" + e);
            }
        DTaxIntegrationManager.running=false;
    }
    //28-11-2019 => 2017132
    public void inputPaymentREKLAME(String dateLaporan, String noID) {
        
            try {
                 try{
                        
                        Vector vPaymentReklame = new Vector();
                        EchoLaporanPaymentDetail echoLaporan = new EchoLaporanPaymentDetail();
                        Date newDay=new Date();
                        LaporanPayment laporanPayment = new LaporanPayment();
                        
                        laporanPayment.setsUser(AppSetting.USERNAME_REKLAME);
                        laporanPayment.setsPassword(AppSetting.PWD_REKLAME);
                        laporanPayment.setsInstansi(AppSetting.INSTANSI_REKLAME);
                        laporanPayment.setsNoId(""+noID);
                        laporanPayment.setsDate(""+dateLaporan);
                        vPaymentReklame = echoLaporan.getListPaymentDetailREKLAME(laporanPayment);
                        System.out.println(" data berhasil di ambil dari server ");
                        if(vPaymentReklame.size()>0){
                            for (int i = 0; i < vPaymentReklame.size(); i++) {
                                    System.out.println(" proses pengambilan data ");
                                    Payment payment = (Payment) vPaymentReklame.get(i);
                                    PaymentReklameforReklameH paymentAbt = new PaymentReklameforReklameH();
                                    paymentAbt.setIdBank(payment.getNoId());//id_bank
                                    paymentAbt.setInstansi(payment.getInstansi());//instansi
                                    paymentAbt.setNoId(payment.getId());//no_id(no_tagihan)
                                    paymentAbt.setNama(payment.getNama());//nama
                                    double absoluteTagihan=0;//tagihan
                                    if(!payment.getTagihan().equals("")){
                                        paymentAbt.setTagihan(Double.valueOf(payment.getTagihan()));
                                        absoluteTagihan= Math.abs(Double.valueOf(paymentAbt.getTagihan()));
                                    }else{
                                        paymentAbt.setTagihan(0);
                                    }
                                    paymentAbt.setKetTagihan(payment.getKeterangan());//keterangan
                                    paymentAbt.setTagihanLain(Double.valueOf(payment.getTagihanLain()));//tagihan lain
                                    if(!payment.getBiayaAdm().equals("")){
                                        paymentAbt.setBiayaAdm(Double.valueOf(payment.getBiayaAdm()));//biaya admin
                                    }else{
                                        paymentAbt.setBiayaAdm(0);
                                    }
                                    paymentAbt.setAlamat(payment.getAlamatWp());//alamat
                                    paymentAbt.setBulan(payment.getBulan());//bulan
                                    paymentAbt.setTahun(payment.getTahun());//tahun
                                    if(!payment.getPokok().equals("")){
                                        paymentAbt.setPokok(Double.valueOf(payment.getPokok()));//pokok
                                    }else{
                                        paymentAbt.setPokok(0);
                                    }
                                    if(!payment.getDenda().equals("")){
                                        paymentAbt.setDenda(Double.valueOf(payment.getDenda()));//denda
                                    }else{
                                        paymentAbt.setDenda(0);
                                    }
                                    paymentAbt.setNpwpd(payment.getNpwp());//npwpd
                                    paymentAbt.setJenis_usaha(payment.getJenis_usaha());//jenis usaha
                                    paymentAbt.setTglJatuhTemp(null);//tanggal jauh tempo
                                    paymentAbt.setValEntry(0);//val entry
                                    SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
                                    String dateStringTransaksi = ""+payment.getTglTx();
                                    try {
                                            Date transaksiDate = formatter.parse(dateStringTransaksi);//tgl_tx
                                            
                                            paymentAbt.setTglTransaksi(transaksiDate);
                                            paymentAbt.setTglAwal(transaksiDate);
                                            
                                    } catch (Exception e) {
                                            e.printStackTrace();
                                    }
                                    paymentAbt.setStatusBayar(Integer.valueOf(payment.getStsBayar()));
                                    paymentAbt.setKdCab(payment.getKdCab());//kd_cabag
                                    paymentAbt.setKdUser(payment.getKdUser());
                                     if(payment.getStsReversal().equals("0")){
                                        paymentAbt.setStatusReversal(0);
                                    }else{
                                        paymentAbt.setStatusReversal(1);
										
                                    }
                                    paymentAbt.setWaktu(null);
                                    paymentAbt.setTglAwal(null);
                                    
                                     try{
                                        
                                        boolean cekHistory = PstPaymentAbtforOpenAbt.checkPayment(payment.getId());
                                        if(cekHistory){
//                                            String idKey = SessSimpatda.checkKeyId(payment.getId(), payment.getTahun(), payment.getBulan(), absoluteTagihan);
//                                            paymentAbt.setIdKey(idKey);
                                            Vector checkData = PstPaymentReklameforReklameH.checkPayment(" "+PstPaymentAbtforAbtH.fieldNames[PstPaymentAbtforAbtH.FLD_IDBANK]+"="+paymentAbt.getIdBank()+" AND "+PstPaymentAbtforAbtH.fieldNames[PstPaymentAbtforAbtH.FLD_STATUSREVERSAL]+"="+paymentAbt.getStatusReversal());
                                            if(checkData.size()>0){
                                                long oid = PstPaymentReklameforReklameH.updateExc(paymentAbt);
                                            }else{
                                                long oid = PstPaymentReklameforReklameH.insertExc(paymentAbt);
                                            }
                                            
//                                            long oid2 = PstPaymentAbtAll.insertExc(paymentAbt);
                                            if(payment.getStsReversal().equals("1")){
                                                String update = SessSimpatda.updateStatusRaversal(payment.getId(), payment.getTahun(), payment.getBulan(), absoluteTagihan);
//                                                String update_sll = SessSimpatda.updateStatusRaversalAbtAll(payment.getNoId(), payment.getTahun(), payment.getBulan(), absoluteTagihan);
                                            }
                                        }
                                    }catch(Exception ex){
                                        System.out.print("Tidak bisa proses input payment");
                                    }          
                            }
                        }
                 }  catch (Exception e) {
                    System.out.println("Err Sent CDR :" + e);
                 }
            } catch (Exception e) {
                System.out.println("Err Err Sent CDR :" + e);
            }
    }
    //28-11-2019 => 2017132
    public void inputPaymentJALAN(String dateLaporan, String noID) {
        
            try {
                 try{
                        
                        Vector vPaymentReklame = new Vector();
                        EchoLaporanPaymentDetail echoLaporan = new EchoLaporanPaymentDetail();
                        Date newDay=new Date();
                        LaporanPayment laporanPayment = new LaporanPayment();
                        
                        laporanPayment.setsUser(AppSetting.USERNAME_JALAN);
                        laporanPayment.setsPassword(AppSetting.PWD_JALAN);
                        laporanPayment.setsInstansi(AppSetting.INSTANSI_JALAN);
                        laporanPayment.setsNoId(""+noID);
                        laporanPayment.setsDate(""+dateLaporan);
                        vPaymentReklame = echoLaporan.getListPaymentDetailJALAN(laporanPayment);
                        System.out.println(" data berhasil di ambil dari server ");
                        if(vPaymentReklame.size()>0){
                            for (int i = 0; i < vPaymentReklame.size(); i++) {
                                    System.out.println(" proses pengambilan data ");
                                    Payment payment = (Payment) vPaymentReklame.get(i);
                                    PaymentJalanforJalanH paymentAbt = new PaymentJalanforJalanH();
                                    paymentAbt.setIdBank(payment.getNoId());//id_bank
                                    paymentAbt.setInstansi(payment.getInstansi());//instansi
                                    paymentAbt.setNoId(payment.getId());//no_id(no_tagihan)
                                    paymentAbt.setNama(payment.getNama());//nama
                                    double absoluteTagihan=0;//tagihan
                                    if(!payment.getTagihan().equals("")){
                                        paymentAbt.setTagihan(Double.valueOf(payment.getTagihan()));
                                        absoluteTagihan= Math.abs(Double.valueOf(paymentAbt.getTagihan()));
                                    }else{
                                        paymentAbt.setTagihan(0);
                                    }
                                    paymentAbt.setKetTagihan(payment.getKeterangan());//keterangan
                                    paymentAbt.setTagihanLain(Double.valueOf(payment.getTagihanLain()));//tagihan lain
                                    if(!payment.getBiayaAdm().equals("")){
                                        paymentAbt.setBiayaAdm(Double.valueOf(payment.getBiayaAdm()));//biaya admin
                                    }else{
                                        paymentAbt.setBiayaAdm(0);
                                    }
                                    paymentAbt.setAlamat(payment.getAlamatWp());//alamat
                                    paymentAbt.setBulan(payment.getBulan());//bulan
                                    paymentAbt.setTahun(payment.getTahun());//tahun
                                    if(!payment.getPokok().equals("")){
                                        paymentAbt.setPokok(Double.valueOf(payment.getPokok()));//pokok
                                    }else{
                                        paymentAbt.setPokok(0);
                                    }
                                    if(!payment.getDenda().equals("")){
                                        paymentAbt.setDenda(Double.valueOf(payment.getDenda()));//denda
                                    }else{
                                        paymentAbt.setDenda(0);
                                    }
                                    paymentAbt.setNpwpd(payment.getNpwp());//npwpd
                                    paymentAbt.setJenis_usaha(payment.getJenis_usaha());//jenis usaha
                                    paymentAbt.setTglJatuhTemp(null);//tanggal jauh tempo
                                    paymentAbt.setValEntry(0);//val entry
                                    SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
                                    String dateStringTransaksi = ""+payment.getTglTx();
                                    try {
                                            Date transaksiDate = formatter.parse(dateStringTransaksi);//tgl_tx
                                            
                                            paymentAbt.setTglTransaksi(transaksiDate);
                                            paymentAbt.setTglAwal(transaksiDate);
                                            
                                    } catch (Exception e) {
                                            e.printStackTrace();
                                    }
                                    paymentAbt.setStatusBayar(Integer.valueOf(payment.getStsBayar()));
                                    paymentAbt.setKdCab(payment.getKdCab());//kd_cabag
                                    paymentAbt.setKdUser(payment.getKdUser());
                                     if(payment.getStsReversal().equals("0")){
                                        paymentAbt.setStatusReversal(0);
                                    }else{
                                        paymentAbt.setStatusReversal(1);
										
                                    }
                                    paymentAbt.setWaktu(null);
                                    paymentAbt.setTglAwal(null);
                                    try{
                                        
                                        boolean cekHistory = PstPaymentAbtforOpenAbt.checkPayment(payment.getId());
                                        if(cekHistory){
//                                            String idKey = SessSimpatda.checkKeyId(payment.getId(), payment.getTahun(), payment.getBulan(), absoluteTagihan);
//                                            paymentAbt.setIdKey(idKey);
                                            Vector checkData = PstPaymentJalanforJalanH.checkPayment(" "+PstPaymentAbtforAbtH.fieldNames[PstPaymentAbtforAbtH.FLD_IDBANK]+"="+paymentAbt.getIdBank()+" AND "+PstPaymentAbtforAbtH.fieldNames[PstPaymentAbtforAbtH.FLD_STATUSREVERSAL]+"="+paymentAbt.getStatusReversal());
                                            if(checkData.size()>0){
                                                long oid = PstPaymentJalanforJalanH.updateExc(paymentAbt);
                                            }else{
                                                long oid = PstPaymentJalanforJalanH.insertExc(paymentAbt);
                                            }
//                                            long oid2 = PstPaymentAbtAll.insertExc(paymentAbt);
                                            if(payment.getStsReversal().equals("1")){
                                                String update = SessSimpatda.updateStatusRaversal(payment.getId(), payment.getTahun(), payment.getBulan(), absoluteTagihan);
//                                                String update_sll = SessSimpatda.updateStatusRaversalAbtAll(payment.getNoId(), payment.getTahun(), payment.getBulan(), absoluteTagihan);
                                            }
                                        }
                                    }catch(Exception ex){
                                        System.out.print("Tidak bisa proses input payment");
                                    }        
                            }
                        }
                 }  catch (Exception e) {
                    System.out.println("Err Sent CDR :" + e);
                 }
            } catch (Exception e) {
                System.out.println("Err Err Sent CDR :" + e);
            }
    }
    
    
    public void inputPaymentPHRforOpenPHR(String dateLaporan, String noID) {
        
            try {
                 try{
                        
                        Vector vPaymentPhr = new Vector();
                        EchoLaporanPaymentDetail echoLaporan = new EchoLaporanPaymentDetail();
                        Date newDay=new Date();
                        LaporanPayment laporanPayment = new LaporanPayment();
                        
                        laporanPayment.setsUser(AppSetting.USERNAME_PHR);
                        laporanPayment.setsPassword(AppSetting.PWD_PHR);
                        laporanPayment.setsInstansi(AppSetting.INSTANSI_PHR);
                        laporanPayment.setsNoId(""+noID);
                        laporanPayment.setsDate(""+dateLaporan);
                        vPaymentPhr = echoLaporan.getListPaymentDetailPHRforOpenPhr(laporanPayment);

                        if(vPaymentPhr.size()>0){
                            for (int i = 0; i < vPaymentPhr.size(); i++) {
                                    Payment payment = (Payment) vPaymentPhr.get(i);
                                    PaymentPhrforOpenPhr paymentPhr = new PaymentPhrforOpenPhr();
                                    paymentPhr.setIdBank(payment.getId());
                                    paymentPhr.setInstansi(payment.getInstansi());
                                    paymentPhr.setNoId(payment.getNoId());
                                    paymentPhr.setNama(payment.getNama());
                                    try{
                                        if(!payment.getTagihan().equals("")){
                                            paymentPhr.setTagihan(Double.valueOf(payment.getTagihan()));
                                        }else{
                                            paymentPhr.setTagihan(0);
                                        }
                                    }catch(Exception ex){
                                    }
                                    
                                    
                                    paymentPhr.setKetTagihan(payment.getKetTagihan());
                                    
                                    try{
                                        if(!payment.getTagihanLain().equals("")){
                                            paymentPhr.setTagihanLain(Double.valueOf(payment.getTagihanLain()));
                                        }else{
                                            paymentPhr.setTagihanLain(0);
                                        }
                                    }catch(Exception ex){
                                    }
                                    
                                    try{
                                        if(!payment.getBiayaAdm().equals("")){
                                            paymentPhr.setBiayaAdm(Double.valueOf(payment.getBiayaAdm()));
                                        }else{
                                            paymentPhr.setBiayaAdm(0);
                                        }
                                    }catch(Exception ex){
                                    }
                                    paymentPhr.setAlamat(payment.getAlamatWp());
                                    paymentPhr.setBulan(""+payment.getBulan());
                                    paymentPhr.setTahun(""+payment.getTahun());
                                    
                                    if(!payment.getPokok().equals("")){
                                        paymentPhr.setPokok(Double.valueOf(payment.getPokok()));
                                    }else{
                                        paymentPhr.setPokok(0);
                                    }
                                    
                                    if(!payment.getDenda().equals("")){
                                        paymentPhr.setDenda(Double.valueOf(payment.getDenda()));
                                    }else{
                                        paymentPhr.setDenda(0);
                                    }
                                    paymentPhr.setKeterangan(payment.getKeterangan());
                                    paymentPhr.setNpwpd(payment.getNpwp());//?
                                    
                                    SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
                                    
                                    paymentPhr.setTanggalAkhir(newDay);
                                    
                                    String dateStringTanggalAwal = ""+payment.getTglAwal();
                                    try {
                                            Date transaksiDate = formatter.parse(dateStringTanggalAwal);
                                            paymentPhr.setTanggalAwal(transaksiDate);
                                    } catch (Exception e) {
                                            e.printStackTrace();
                                    }
                                    
                                    String dateStringTanggalAkhir = ""+payment.getTglAkhir();
                                    try {
                                            Date transaksiDate = formatter.parse(dateStringTanggalAkhir);
                                            paymentPhr.setTanggalAkhir(transaksiDate);
                                    } catch (Exception e) {
                                            e.printStackTrace();
                                    }
                                    
                                    
                                    
                                    String dateStringTransaksi = ""+payment.getTglTx();
                                    try {
                                            Date transaksiDate = formatter.parse(dateStringTransaksi);
                                            paymentPhr.setTglTransaksi(transaksiDate);
                                    } catch (Exception e) {
                                            e.printStackTrace();
                                    }
                                    
                                    paymentPhr.setStatusBayar(Integer.parseInt(payment.getStsBayar()));
                                    paymentPhr.setKdCab(payment.getKdCab());
                                    paymentPhr.setKdUser(payment.getKdUser());
                                    paymentPhr.setStatusReversal(Integer.parseInt(payment.getStsReversal()));
                                    
                                    try{
                                        boolean cekHistory = SessSimpatda.checkPaymentPhrOpenPhr(payment.getId());
                                        if(cekHistory){
                                            long oid = PstPaymentPhrforOpenPhr.insertExc(paymentPhr);
                                            if(payment.getStsReversal().equals("1")){
                                                String update = SessSimpatda.updateStatusRaversalOpenPhr(payment.getNoId());
                                            }
                                        }
                                          
                                    }catch(Exception ex){
                                        System.out.print("Tidak bisa proses input payment");
                                    }         
                            }
                        }
                 }  catch (Exception e) {
                    System.out.println("Err Sent CDR :" + e);
                 }
            } catch (Exception e) {
                System.out.println("Err Err Sent CDR :" + e);
            }
    }
    
    //27-11-2019 => 2017132
    public void inputPaymentABRforOpenABT(String dateLaporan, String noID) {
        
            try {
                 try{
                        
                        Vector vPaymentAbt = new Vector();
                        EchoLaporanPaymentDetail echoLaporan = new EchoLaporanPaymentDetail();
                        Date newDay=new Date();
                        LaporanPayment laporanPayment = new LaporanPayment();
                        
                        laporanPayment.setsUser(AppSetting.USERNAME_ABT);
                        laporanPayment.setsPassword(AppSetting.PWD_ABT);
                        laporanPayment.setsInstansi(AppSetting.INSTANSI_ABT);
                        laporanPayment.setsNoId(""+noID);
                        laporanPayment.setsDate(""+dateLaporan);
                        vPaymentAbt = echoLaporan.getListPaymentDetailABTforOpenABT(laporanPayment);//PHRforOpenPhr(laporanPayment);

                        if(vPaymentAbt.size()>0){
                            for (int i = 0; i < vPaymentAbt.size(); i++) {
                                    Payment payment = (Payment) vPaymentAbt.get(i);
                                    PaymentAbtforOpenAbt paymentAbt = new PaymentAbtforOpenAbt();//PhrforOpenPhr paymentPhr = new PaymentPhrforOpenPhr();
                                    paymentAbt.setIdBank(payment.getId());
                                    paymentAbt.setInstansi(payment.getInstansi());
                                    paymentAbt.setNoId(payment.getNoId());
                                    paymentAbt.setNama(payment.getNama());
                                    try{
                                        if(!payment.getTagihan().equals("")){
                                            paymentAbt.setTagihan(Double.valueOf(payment.getTagihan()));
                                        }else{
                                            paymentAbt.setTagihan(0);
                                        }
                                    }catch(Exception ex){
                                    }
                                    
                                    
                                    paymentAbt.setKetTagihan(payment.getKetTagihan());
                                    
                                    try{
                                        if(!payment.getTagihanLain().equals("")){
                                            paymentAbt.setTagihanLain(Double.valueOf(payment.getTagihanLain()));
                                        }else{
                                            paymentAbt.setTagihanLain(0);
                                        }
                                    }catch(Exception ex){
                                    }
                                    
                                    try{
                                        if(!payment.getBiayaAdm().equals("")){
                                            paymentAbt.setBiayaAdm(Double.valueOf(payment.getBiayaAdm()));
                                        }else{
                                            paymentAbt.setBiayaAdm(0);
                                        }
                                    }catch(Exception ex){
                                    }
                                    paymentAbt.setAlamat(payment.getAlamatWp());
                                    paymentAbt.setBulan(""+payment.getBulan());
                                    paymentAbt.setTahun(""+payment.getTahun());
                                    
                                    if(!payment.getPokok().equals("")){
                                        paymentAbt.setPokok(Double.valueOf(payment.getPokok()));
                                    }else{
                                        paymentAbt.setPokok(0);
                                    }
                                    
                                    if(!payment.getDenda().equals("")){
                                        paymentAbt.setDenda(Double.valueOf(payment.getDenda()));
                                    }else{
                                        paymentAbt.setDenda(0);
                                    }
                                    paymentAbt.setKeterangan(payment.getKeterangan());
                                    paymentAbt.setNpwpd(payment.getNpwp());//?
                                    
                                    SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
                                    
                                    paymentAbt.setTanggalAkhir(newDay);
                                    
                                    String dateStringTanggalAwal = ""+payment.getTglAwal();
                                    try {
                                            Date transaksiDate = formatter.parse(dateStringTanggalAwal);
                                            paymentAbt.setTanggalAwal(transaksiDate);
                                    } catch (Exception e) {
                                            e.printStackTrace();
                                    }
                                    
                                    String dateStringTanggalAkhir = ""+payment.getTglAkhir();
                                    try {
                                            Date transaksiDate = formatter.parse(dateStringTanggalAkhir);
                                            paymentAbt.setTanggalAkhir(transaksiDate);
                                    } catch (Exception e) {
                                            e.printStackTrace();
                                    }
                                    
                                    
                                    
                                    String dateStringTransaksi = ""+payment.getTglTx();
                                    try {
                                            Date transaksiDate = formatter.parse(dateStringTransaksi);
                                            paymentAbt.setTglTransaksi(transaksiDate);
                                    } catch (Exception e) {
                                            e.printStackTrace();
                                    }
                                    
                                    paymentAbt.setStatusBayar(Integer.parseInt(payment.getStsBayar()));
                                    paymentAbt.setKdCab(payment.getKdCab());
                                    paymentAbt.setKdUser(payment.getKdUser());
                                    paymentAbt.setStatusReversal(Integer.parseInt(payment.getStsReversal()));
                                    
                                    try{
                                        boolean cekHistory = SessSimpatda.checkPaymentPhrOpenPhr(payment.getId());
                                        if(cekHistory){
                                            long oid = PstPaymentAbtforOpenAbt.insertExc(paymentAbt);
                                            if(payment.getStsReversal().equals("1")){
                                                String update = SessSimpatda.updateStatusRaversalOpenAbt(payment.getNoId());
                                            }
                                        }
                                          
                                    }catch(Exception ex){
                                        System.out.print("Tidak bisa proses input payment");
                                    }         
                            }
                        }
                 }  catch (Exception e) {
                    System.out.println("Err Sent CDR :" + e);
                 }
            } catch (Exception e) {
                System.out.println("Err Err Sent CDR :" + e);
            }
    }
    //27-11-2019 => 2017132
    public void inputPaymentPARKIRforOpenPARKIR(String dateLaporan, String noID) {
        
            try {
                 try{
                        
                        Vector vPaymentAbt = new Vector();
                        EchoLaporanPaymentDetail echoLaporan = new EchoLaporanPaymentDetail();
                        Date newDay=new Date();
                        LaporanPayment laporanPayment = new LaporanPayment();
                        
                        laporanPayment.setsUser(AppSetting.USERNAME_PARKIR);
                        laporanPayment.setsPassword(AppSetting.PWD_PARKIR);
                        laporanPayment.setsInstansi(AppSetting.INSTANSI_PARKIR);
                        laporanPayment.setsNoId(""+noID);
                        laporanPayment.setsDate(""+dateLaporan);
                        vPaymentAbt = echoLaporan.getListPaymentDetailPARKIRforOpenPARKIR(laporanPayment);//PHRforOpenPhr(laporanPayment);

                        if(vPaymentAbt.size()>0){
                            for (int i = 0; i < vPaymentAbt.size(); i++) {
                                    Payment payment = (Payment) vPaymentAbt.get(i);
                                    PaymentParkirforOpenParkir paymentParkir = new PaymentParkirforOpenParkir();//PhrforOpenPhr paymentPhr = new PaymentPhrforOpenPhr();
                                    paymentParkir.setIdBank(payment.getId());
                                    paymentParkir.setInstansi(payment.getInstansi());
                                    paymentParkir.setNoId(payment.getNoId());
                                    paymentParkir.setNama(payment.getNama());
                                    try{
                                        if(!payment.getTagihan().equals("")){
                                            paymentParkir.setTagihan(Double.valueOf(payment.getTagihan()));
                                        }else{
                                            paymentParkir.setTagihan(0);
                                        }
                                    }catch(Exception ex){
                                    }
                                    
                                    
                                    paymentParkir.setKetTagihan(payment.getKetTagihan());
                                    
                                    try{
                                        if(!payment.getTagihanLain().equals("")){
                                            paymentParkir.setTagihanLain(Double.valueOf(payment.getTagihanLain()));
                                        }else{
                                            paymentParkir.setTagihanLain(0);
                                        }
                                    }catch(Exception ex){
                                    }
                                    
                                    try{
                                        if(!payment.getBiayaAdm().equals("")){
                                            paymentParkir.setBiayaAdm(Double.valueOf(payment.getBiayaAdm()));
                                        }else{
                                            paymentParkir.setBiayaAdm(0);
                                        }
                                    }catch(Exception ex){
                                    }
                                    paymentParkir.setAlamat(payment.getAlamatWp());
                                    paymentParkir.setBulan(""+payment.getBulan());
                                    paymentParkir.setTahun(""+payment.getTahun());
                                    
                                    if(!payment.getPokok().equals("")){
                                        paymentParkir.setPokok(Double.valueOf(payment.getPokok()));
                                    }else{
                                        paymentParkir.setPokok(0);
                                    }
                                    
                                    if(!payment.getDenda().equals("")){
                                        paymentParkir.setDenda(Double.valueOf(payment.getDenda()));
                                    }else{
                                        paymentParkir.setDenda(0);
                                    }
                                    paymentParkir.setKeterangan(payment.getKeterangan());
                                    paymentParkir.setNpwpd(payment.getNpwp());//?
                                    
                                    SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
                                    
                                    paymentParkir.setTanggalAkhir(newDay);
                                    
                                    String dateStringTanggalAwal = ""+payment.getTglAwal();
                                    try {
                                            Date transaksiDate = formatter.parse(dateStringTanggalAwal);
                                            paymentParkir.setTanggalAwal(transaksiDate);
                                    } catch (Exception e) {
                                            e.printStackTrace();
                                    }
                                    
                                    String dateStringTanggalAkhir = ""+payment.getTglAkhir();
                                    try {
                                            Date transaksiDate = formatter.parse(dateStringTanggalAkhir);
                                            paymentParkir.setTanggalAkhir(transaksiDate);
                                    } catch (Exception e) {
                                            e.printStackTrace();
                                    }
                                    
                                    
                                    
                                    String dateStringTransaksi = ""+payment.getTglTx();
                                    try {
                                            Date transaksiDate = formatter.parse(dateStringTransaksi);
                                            paymentParkir.setTglTransaksi(transaksiDate);
                                    } catch (Exception e) {
                                            e.printStackTrace();
                                    }
                                    
                                    paymentParkir.setStatusBayar(Integer.parseInt(payment.getStsBayar()));
                                    paymentParkir.setKdCab(payment.getKdCab());
                                    paymentParkir.setKdUser(payment.getKdUser());
                                    paymentParkir.setStatusReversal(Integer.parseInt(payment.getStsReversal()));
                                    
                                    try{
                                        boolean cekHistory = SessSimpatda.checkPaymentPhrOpenPhr(payment.getId());
                                        if(cekHistory){
                                            long oid = PstPaymentParkirforOpenParkir.insertExc(paymentParkir);
                                            if(payment.getStsReversal().equals("1")){
                                                String update = SessSimpatda.updateStatusRaversalOpenParkir(payment.getNoId());
                                            }
                                        }
                                          
                                    }catch(Exception ex){
                                        System.out.print("Tidak bisa proses input payment");
                                    }         
                            }
                        }
                 }  catch (Exception e) {
                    System.out.println("Err Sent CDR :" + e);
                 }
            } catch (Exception e) {
                System.out.println("Err Err Sent CDR :" + e);
            }
    }
    //27-11-2019 => 2017132
    public void inputPaymentREKLAMEforOpenREKLAME(String dateLaporan, String noID) {
        
            try {
                 try{
                        
                        Vector vPaymentAbt = new Vector();
                        EchoLaporanPaymentDetail echoLaporan = new EchoLaporanPaymentDetail();
                        Date newDay=new Date();
                        LaporanPayment laporanPayment = new LaporanPayment();
                        
                        laporanPayment.setsUser(AppSetting.USERNAME_REKLAME);
                        laporanPayment.setsPassword(AppSetting.PWD_REKLAME);
                        laporanPayment.setsInstansi(AppSetting.INSTANSI_REKLAME);
                        laporanPayment.setsNoId(""+noID);
                        laporanPayment.setsDate(""+dateLaporan);
                        vPaymentAbt = echoLaporan.getListPaymentDetailREKLAMEforOpenREKLAME(laporanPayment);//PHRforOpenPhr(laporanPayment);

                        if(vPaymentAbt.size()>0){
                            for (int i = 0; i < vPaymentAbt.size(); i++) {
                                    Payment payment = (Payment) vPaymentAbt.get(i);
                                    PaymentReklameforOpenReklame paymentReklame = new PaymentReklameforOpenReklame();//PhrforOpenPhr paymentPhr = new PaymentPhrforOpenPhr();
                                    paymentReklame.setIdBank(payment.getId());
                                    paymentReklame.setInstansi(payment.getInstansi());
                                    paymentReklame.setNoId(payment.getNoId());
                                    paymentReklame.setNama(payment.getNama());
                                    try{
                                        if(!payment.getTagihan().equals("")){
                                            paymentReklame.setTagihan(Double.valueOf(payment.getTagihan()));
                                        }else{
                                            paymentReklame.setTagihan(0);
                                        }
                                    }catch(Exception ex){
                                    }
                                    
                                    
                                    paymentReklame.setKetTagihan(payment.getKetTagihan());
                                    
                                    try{
                                        if(!payment.getTagihanLain().equals("")){
                                            paymentReklame.setTagihanLain(Double.valueOf(payment.getTagihanLain()));
                                        }else{
                                            paymentReklame.setTagihanLain(0);
                                        }
                                    }catch(Exception ex){
                                    }
                                    
                                    try{
                                        if(!payment.getBiayaAdm().equals("")){
                                            paymentReklame.setBiayaAdm(Double.valueOf(payment.getBiayaAdm()));
                                        }else{
                                            paymentReklame.setBiayaAdm(0);
                                        }
                                    }catch(Exception ex){
                                    }
                                    paymentReklame.setAlamat(payment.getAlamatWp());
                                    paymentReklame.setBulan(""+payment.getBulan());
                                    paymentReklame.setTahun(""+payment.getTahun());
                                    
                                    if(!payment.getPokok().equals("")){
                                        paymentReklame.setPokok(Double.valueOf(payment.getPokok()));
                                    }else{
                                        paymentReklame.setPokok(0);
                                    }
                                    
                                    if(!payment.getDenda().equals("")){
                                        paymentReklame.setDenda(Double.valueOf(payment.getDenda()));
                                    }else{
                                        paymentReklame.setDenda(0);
                                    }
                                    paymentReklame.setKeterangan(payment.getKeterangan());
                                    paymentReklame.setNpwpd(payment.getNpwp());//?
                                    
                                    SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
                                    
                                    paymentReklame.setTanggalAkhir(newDay);
                                    
                                    String dateStringTanggalAwal = ""+payment.getTglAwal();
                                    try {
                                            Date transaksiDate = formatter.parse(dateStringTanggalAwal);
                                            paymentReklame.setTanggalAwal(transaksiDate);
                                    } catch (Exception e) {
                                            e.printStackTrace();
                                    }
                                    
                                    String dateStringTanggalAkhir = ""+payment.getTglAkhir();
                                    try {
                                            Date transaksiDate = formatter.parse(dateStringTanggalAkhir);
                                            paymentReklame.setTanggalAkhir(transaksiDate);
                                    } catch (Exception e) {
                                            e.printStackTrace();
                                    }
                                    
                                    
                                    
                                    String dateStringTransaksi = ""+payment.getTglTx();
                                    try {
                                            Date transaksiDate = formatter.parse(dateStringTransaksi);
                                            paymentReklame.setTglTransaksi(transaksiDate);
                                    } catch (Exception e) {
                                            e.printStackTrace();
                                    }
                                    
                                    paymentReklame.setStatusBayar(Integer.parseInt(payment.getStsBayar()));
                                    paymentReklame.setKdCab(payment.getKdCab());
                                    paymentReklame.setKdUser(payment.getKdUser());
                                    paymentReklame.setStatusReversal(Integer.parseInt(payment.getStsReversal()));
                                    
                                    try{
                                        boolean cekHistory = SessSimpatda.checkPaymentPhrOpenPhr(payment.getId());
                                        if(cekHistory){
                                            long oid = PstPaymentReklameforOpenReklame.insertExc(paymentReklame);
                                            if(payment.getStsReversal().equals("1")){
                                                String update = SessSimpatda.updateStatusRaversalOpenReklame(payment.getNoId());
                                            }
                                        }
                                          
                                    }catch(Exception ex){
                                        System.out.print("Tidak bisa proses input payment");
                                    }         
                            }
                        }
                 }  catch (Exception e) {
                    System.out.println("Err Sent CDR :" + e);
                 }
            } catch (Exception e) {
                System.out.println("Err Err Sent CDR :" + e);
            }
    }
    //28-11-2019 => 2017132
    public void inputPaymentJALANforOpenJALAN(String dateLaporan, String noID) {
        
            try {
                 try{
                        
                        Vector vPaymentAbt = new Vector();
                        EchoLaporanPaymentDetail echoLaporan = new EchoLaporanPaymentDetail();
                        Date newDay=new Date();
                        LaporanPayment laporanPayment = new LaporanPayment();
                        
                        laporanPayment.setsUser(AppSetting.USERNAME_JALAN);
                        laporanPayment.setsPassword(AppSetting.PWD_JALAN);
                        laporanPayment.setsInstansi(AppSetting.INSTANSI_JALAN);
                        laporanPayment.setsNoId(""+noID);
                        laporanPayment.setsDate(""+dateLaporan);
                        vPaymentAbt = echoLaporan.getListPaymentDetailJALANforOpenJALAN(laporanPayment);//PHRforOpenPhr(laporanPayment);

                        if(vPaymentAbt.size()>0){
                            for (int i = 0; i < vPaymentAbt.size(); i++) {
                                    Payment payment = (Payment) vPaymentAbt.get(i);
                                    PaymentJalanforOpenJalan paymentJalan = new PaymentJalanforOpenJalan();//PhrforOpenPhr paymentPhr = new PaymentPhrforOpenPhr();
                                    paymentJalan.setIdBank(payment.getId());
                                    paymentJalan.setInstansi(payment.getInstansi());
                                    paymentJalan.setNoId(payment.getNoId());
                                    paymentJalan.setNama(payment.getNama());
                                    try{
                                        if(!payment.getTagihan().equals("")){
                                            paymentJalan.setTagihan(Double.valueOf(payment.getTagihan()));
                                        }else{
                                            paymentJalan.setTagihan(0);
                                        }
                                    }catch(Exception ex){
                                    }
                                    
                                    
                                    paymentJalan.setKetTagihan(payment.getKetTagihan());
                                    
                                    try{
                                        if(!payment.getTagihanLain().equals("")){
                                            paymentJalan.setTagihanLain(Double.valueOf(payment.getTagihanLain()));
                                        }else{
                                            paymentJalan.setTagihanLain(0);
                                        }
                                    }catch(Exception ex){
                                    }
                                    
                                    try{
                                        if(!payment.getBiayaAdm().equals("")){
                                            paymentJalan.setBiayaAdm(Double.valueOf(payment.getBiayaAdm()));
                                        }else{
                                            paymentJalan.setBiayaAdm(0);
                                        }
                                    }catch(Exception ex){
                                    }
                                    paymentJalan.setAlamat(payment.getAlamatWp());
                                    paymentJalan.setBulan(""+payment.getBulan());
                                    paymentJalan.setTahun(""+payment.getTahun());
                                    
                                    if(!payment.getPokok().equals("")){
                                        paymentJalan.setPokok(Double.valueOf(payment.getPokok()));
                                    }else{
                                        paymentJalan.setPokok(0);
                                    }
                                    
                                    if(!payment.getDenda().equals("")){
                                        paymentJalan.setDenda(Double.valueOf(payment.getDenda()));
                                    }else{
                                        paymentJalan.setDenda(0);
                                    }
                                    paymentJalan.setKeterangan(payment.getKeterangan());
                                    paymentJalan.setNpwpd(payment.getNpwp());//?
                                    
                                    SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
                                    
                                    paymentJalan.setTanggalAkhir(newDay);
                                    
                                    String dateStringTanggalAwal = ""+payment.getTglAwal();
                                    try {
                                            Date transaksiDate = formatter.parse(dateStringTanggalAwal);
                                            paymentJalan.setTanggalAwal(transaksiDate);
                                    } catch (Exception e) {
                                            e.printStackTrace();
                                    }
                                    
                                    String dateStringTanggalAkhir = ""+payment.getTglAkhir();
                                    try {
                                            Date transaksiDate = formatter.parse(dateStringTanggalAkhir);
                                            paymentJalan.setTanggalAkhir(transaksiDate);
                                    } catch (Exception e) {
                                            e.printStackTrace();
                                    }
                                    
                                    
                                    
                                    String dateStringTransaksi = ""+payment.getTglTx();
                                    try {
                                            Date transaksiDate = formatter.parse(dateStringTransaksi);
                                            paymentJalan.setTglTransaksi(transaksiDate);
                                    } catch (Exception e) {
                                            e.printStackTrace();
                                    }
                                    
                                    paymentJalan.setStatusBayar(Integer.parseInt(payment.getStsBayar()));
                                    paymentJalan.setKdCab(payment.getKdCab());
                                    paymentJalan.setKdUser(payment.getKdUser());
                                    paymentJalan.setStatusReversal(Integer.parseInt(payment.getStsReversal()));
                                    
                                    try{
                                        boolean cekHistory = SessSimpatda.checkPaymentPhrOpenPhr(payment.getId());
                                        if(cekHistory){
                                            long oid = PstPaymentJalanforOpenJalan.insertExc(paymentJalan);
                                            if(payment.getStsReversal().equals("1")){
                                                String update = SessSimpatda.updateStatusRaversalOpenJalan(payment.getNoId());
                                            }
                                        }
                                          
                                    }catch(Exception ex){
                                        System.out.print("Tidak bisa proses input payment");
                                    }         
                            }
                        }
                 }  catch (Exception e) {
                    System.out.println("Err Sent CDR :" + e);
                 }
            } catch (Exception e) {
                System.out.println("Err Err Sent CDR :" + e);
            }
    }
    
    public synchronized void inputPaymentPHRforPhrH(String dateLaporan, String noID) {
        if(DTaxIntegrationManager.running){
            inputPaymentPHRforPhrH(dateLaporan,noID,"");
        }
    }
    
    public synchronized void inputPaymentPHRforPhrH(String dateLaporan, String noID, String noBuktiBank) {
        
            try {
                 try{
                        
                        Vector vPaymentPhr = new Vector();
                        EchoLaporanPaymentDetail echoLaporan = new EchoLaporanPaymentDetail();
                        EchoLaporanPaymentDetailSetelahNoBukti echoLaporanSetelahNoBukti = new EchoLaporanPaymentDetailSetelahNoBukti();
                        LaporanPayment laporanPayment = new LaporanPayment();
                        
                        laporanPayment.setsUser(AppSetting.USERNAME_PHR);
                        laporanPayment.setsPassword(AppSetting.PWD_PHR);
                        laporanPayment.setsInstansi(AppSetting.INSTANSI_PHR);
                        laporanPayment.setsNoId(""+noID);
                        laporanPayment.setsDate(""+dateLaporan);
                        
                        if(noBuktiBank.equals("")){
                            vPaymentPhr = echoLaporan.getListPaymentDetailPHRforPhrH(laporanPayment);
                        }else{
                            laporanPayment.setsNoBuktiBank(noBuktiBank);
                            vPaymentPhr = echoLaporanSetelahNoBukti.getListPaymentDetailPHRforPhrH(laporanPayment);
                        }
                        
                        if(vPaymentPhr.size()>0){
                            for (int i = 0; i < vPaymentPhr.size(); i++) {
                                    Payment payment = (Payment) vPaymentPhr.get(i);
                                    PaymentPhrforPhrH paymentPhr = new PaymentPhrforPhrH();
                                    paymentPhr.setIdBank(payment.getId());
                                    paymentPhr.setInstansi(payment.getInstansi());
                                    paymentPhr.setNoId(payment.getNoId());
                                    paymentPhr.setNama(payment.getNama());
                                    try{
                                        if(!payment.getTagihan().equals("")){
                                            paymentPhr.setTagihan(Double.valueOf(payment.getTagihan()));
                                        }else{
                                            paymentPhr.setTagihan(0);
                                        }
                                    }catch(Exception ex){
                                    }
                                    
                                    
                                    paymentPhr.setKetTagihan(payment.getKetTagihan());
                                    
                                    try{
                                        if(!payment.getTagihanLain().equals("")){
                                            paymentPhr.setTagihanLain(Double.valueOf(payment.getTagihanLain()));
                                        }else{
                                            paymentPhr.setTagihanLain(0);
                                        }
                                    }catch(Exception ex){
                                    }
                                    
                                    try{
                                        if(!payment.getBiayaAdm().equals("")){
                                            paymentPhr.setBiayaAdm(Double.valueOf(payment.getBiayaAdm()));
                                        }else{
                                            paymentPhr.setBiayaAdm(0);
                                        }
                                    }catch(Exception ex){
                                    }
                                    paymentPhr.setAlamat(payment.getAlamatWp());
                                    paymentPhr.setBulan(""+payment.getBulan());
                                    paymentPhr.setTahun(""+payment.getTahun());
                                    
                                    if(!payment.getPokok().equals("")){
                                        paymentPhr.setPokok(Double.valueOf(payment.getPokok()));
                                    }else{
                                        paymentPhr.setPokok(0);
                                    }
                                    
                                    if(!payment.getDenda().equals("")){
                                        paymentPhr.setDenda(Double.valueOf(payment.getDenda()));
                                    }else{
                                        paymentPhr.setDenda(0);
                                    }
                                    
                                    if(!payment.getTagihanAdmin().equals("")){
                                        paymentPhr.setTagihanAdmin(Double.valueOf(payment.getTagihanAdmin()));
                                    }else{
                                        paymentPhr.setTagihanAdmin(0);
                                    }
                                    
                                    paymentPhr.setNpwpd(payment.getNpwp());//?
                                    SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
                                    String dateStringJatuhTempo = ""+payment.getTglJatuhTempo();
                                    try {
                                            Date transaksiDate = formatter.parse(dateStringJatuhTempo);
                                            paymentPhr.setTglJatuhTemp(transaksiDate);
                                    } catch (Exception e) {
                                            e.printStackTrace();
                                    }
                                    
                                    String dateStringWaktu = ""+payment.getWaktu();
                                    try {
                                            Date transaksiDate = formatter.parse(dateStringWaktu);
                                            paymentPhr.setWaktu(transaksiDate);
                                    } catch (Exception e) {
                                            e.printStackTrace();
                                    }
                                    
                                    String dateStringTransaksi = ""+payment.getTglTx();
                                    try {
                                            Date transaksiDate = formatter.parse(dateStringTransaksi);
                                            paymentPhr.setTglTransaksi(transaksiDate);
                                    } catch (Exception e) {
                                            e.printStackTrace();
                                    }
                                    
                                    paymentPhr.setStatusBayar(Integer.parseInt(payment.getStsBayar()));
                                    paymentPhr.setKdCab(payment.getKdCab());
                                    paymentPhr.setKdUser(payment.getKdUser());
                                    paymentPhr.setStatusReversal(Integer.parseInt(payment.getStsReversal()));
                                    
                                    try{
                                        boolean cekHistory = SessSimpatda.checkPaymentPhrForPhrH(payment.getId());
                                        if(cekHistory){
                                            long oid = PstPaymentPhrforPhrH.insertExc(paymentPhr);
                                            if(payment.getStsReversal().equals("1")){
                                                String update = SessSimpatda.updateStatusRaversalPhrH(payment.getNoId());
                                            }
                                        }
                                          
                                    }catch(Exception ex){
                                        System.out.print("Tidak bisa proses input payment");
                                    }         
                            }
                        }
                 }  catch (Exception e) {
                    System.out.println("Err Sent CDR :" + e);
                 }
            } catch (Exception e) {
                System.out.println("Err Err Sent CDR :" + e);
            }
    }
    
    //27-11-2019 => 2017132
    public synchronized void inputPaymentABTforAbtH(String dateLaporan, String noID, String noBuktiBank) {
        
            try {
                 try{
                        
                        Vector vPaymentAbt = new Vector();
                        EchoLaporanPaymentDetail echoLaporan = new EchoLaporanPaymentDetail();
                        EchoLaporanPaymentDetailSetelahNoBukti echoLaporanSetelahNoBukti = new EchoLaporanPaymentDetailSetelahNoBukti();
                        LaporanPayment laporanPayment = new LaporanPayment();
                        
                        laporanPayment.setsUser(AppSetting.USERNAME_ABT);
                        laporanPayment.setsPassword(AppSetting.PWD_ABT);
                        laporanPayment.setsInstansi(AppSetting.INSTANSI_ABT);
                        laporanPayment.setsNoId(""+noID);
                        laporanPayment.setsDate(""+dateLaporan);
                        
                        if(noBuktiBank.equals("")){
                            vPaymentAbt = echoLaporan.getListPaymentDetailABTforAbtH(laporanPayment);
                        }else{
                            laporanPayment.setsNoBuktiBank(noBuktiBank);
                            vPaymentAbt = echoLaporanSetelahNoBukti.getListPaymentDetailABTforAbtH(laporanPayment);
                        }
                        
                        if(vPaymentAbt.size()>0){
                            for (int i = 0; i < vPaymentAbt.size(); i++) {
                                    Payment payment = (Payment) vPaymentAbt.get(i);
                                    PaymentAbtforAbtH paymentAbt = new PaymentAbtforAbtH();
                                    paymentAbt.setIdBank(payment.getId());
                                    paymentAbt.setInstansi(payment.getInstansi());
                                    paymentAbt.setNoId(payment.getNoId());
                                    paymentAbt.setNama(payment.getNama());
                                    try{
                                        if(!payment.getTagihan().equals("")){
                                            paymentAbt.setTagihan(Double.valueOf(payment.getTagihan()));
                                        }else{
                                            paymentAbt.setTagihan(0);
                                        }
                                    }catch(Exception ex){
                                    }
                                    
                                    
                                    paymentAbt.setKetTagihan(payment.getKetTagihan());
                                    
                                    try{
                                        if(!payment.getTagihanLain().equals("")){
                                            paymentAbt.setTagihanLain(Double.valueOf(payment.getTagihanLain()));
                                        }else{
                                            paymentAbt.setTagihanLain(0);
                                        }
                                    }catch(Exception ex){
                                    }
                                    
                                    try{
                                        if(!payment.getBiayaAdm().equals("")){
                                            paymentAbt.setBiayaAdm(Double.valueOf(payment.getBiayaAdm()));
                                        }else{
                                            paymentAbt.setBiayaAdm(0);
                                        }
                                    }catch(Exception ex){
                                    }
                                    paymentAbt.setAlamat(payment.getAlamatWp());
                                    paymentAbt.setBulan(""+payment.getBulan());
                                    paymentAbt.setTahun(""+payment.getTahun());
                                    
                                    if(!payment.getPokok().equals("")){
                                        paymentAbt.setPokok(Double.valueOf(payment.getPokok()));
                                    }else{
                                        paymentAbt.setPokok(0);
                                    }
                                    
                                    if(!payment.getDenda().equals("")){
                                        paymentAbt.setDenda(Double.valueOf(payment.getDenda()));
                                    }else{
                                        paymentAbt.setDenda(0);
                                    }
                                    
                                    if(!payment.getTagihanAdmin().equals("")){
                                        paymentAbt.setTagihanAdmin(Double.valueOf(payment.getTagihanAdmin()));
                                    }else{
                                        paymentAbt.setTagihanAdmin(0);
                                    }
                                    
                                    paymentAbt.setNpwpd(payment.getNpwp());//?
                                    SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
                                    String dateStringJatuhTempo = ""+payment.getTglJatuhTempo();
                                    try {
                                            Date transaksiDate = formatter.parse(dateStringJatuhTempo);
                                            paymentAbt.setTglJatuhTemp(transaksiDate);
                                    } catch (Exception e) {
                                            e.printStackTrace();
                                    }
                                    
                                    String dateStringWaktu = ""+payment.getWaktu();
                                    try {
                                            Date transaksiDate = formatter.parse(dateStringWaktu);
                                            paymentAbt.setWaktu(transaksiDate);
                                    } catch (Exception e) {
                                            e.printStackTrace();
                                    }
                                    
                                    String dateStringTransaksi = ""+payment.getTglTx();
                                    try {
                                            Date transaksiDate = formatter.parse(dateStringTransaksi);
                                            paymentAbt.setTglTransaksi(transaksiDate);
                                    } catch (Exception e) {
                                            e.printStackTrace();
                                    }
                                    
                                    paymentAbt.setStatusBayar(Integer.parseInt(payment.getStsBayar()));
                                    paymentAbt.setKdCab(payment.getKdCab());
                                    paymentAbt.setKdUser(payment.getKdUser());
                                    paymentAbt.setStatusReversal(Integer.parseInt(payment.getStsReversal()));
                                    
                                    try{
                                        boolean cekHistory = SessSimpatda.checkPaymentPhrForPhrH(payment.getId());
                                        if(cekHistory){
                                            long oid = PstPaymentAbtforAbtH.insertExc(paymentAbt);
                                            if(payment.getStsReversal().equals("1")){
                                                String update = SessSimpatda.updateStatusRaversalAbtH(payment.getNoId());
                                            }
                                        }
                                          
                                    }catch(Exception ex){
                                        System.out.print("Tidak bisa proses input payment");
                                    }         
                            }
                        }
                 }  catch (Exception e) {
                    System.out.println("Err Sent CDR :" + e);
                 }
            } catch (Exception e) {
                System.out.println("Err Err Sent CDR :" + e);
            }
    }
    //28-11-2019 => 2017132
    public synchronized void inputPaymentPARKIRforParkirH(String dateLaporan, String noID, String noBuktiBank) {
        
            try {
                 try{
                        
                        Vector vPaymentAbt = new Vector();
                        EchoLaporanPaymentDetail echoLaporan = new EchoLaporanPaymentDetail();
                        EchoLaporanPaymentDetailSetelahNoBukti echoLaporanSetelahNoBukti = new EchoLaporanPaymentDetailSetelahNoBukti();
                        LaporanPayment laporanPayment = new LaporanPayment();
                        
                        laporanPayment.setsUser(AppSetting.USERNAME_PARKIR);
                        laporanPayment.setsPassword(AppSetting.PWD_PARKIR);
                        laporanPayment.setsInstansi(AppSetting.INSTANSI_PARKIR);
                        laporanPayment.setsNoId(""+noID);
                        laporanPayment.setsDate(""+dateLaporan);
                        
                        if(noBuktiBank.equals("")){
                            vPaymentAbt = echoLaporan.getListPaymentDetailPARKIRforParkirH(laporanPayment);
                        }else{
                            laporanPayment.setsNoBuktiBank(noBuktiBank);
                            vPaymentAbt = echoLaporanSetelahNoBukti.getListPaymentDetailPARKIRforParkirH(laporanPayment);
                        }
                        
                        if(vPaymentAbt.size()>0){
                            for (int i = 0; i < vPaymentAbt.size(); i++) {
                                    Payment payment = (Payment) vPaymentAbt.get(i);
                                    PaymentParkirforParkirH paymentParkir = new PaymentParkirforParkirH();
                                    paymentParkir.setIdBank(payment.getId());
                                    paymentParkir.setInstansi(payment.getInstansi());
                                    paymentParkir.setNoId(payment.getNoId());
                                    paymentParkir.setNama(payment.getNama());
                                    try{
                                        if(!payment.getTagihan().equals("")){
                                            paymentParkir.setTagihan(Double.valueOf(payment.getTagihan()));
                                        }else{
                                            paymentParkir.setTagihan(0);
                                        }
                                    }catch(Exception ex){
                                    }
                                    
                                    
                                    paymentParkir.setKetTagihan(payment.getKetTagihan());
                                    
                                    try{
                                        if(!payment.getTagihanLain().equals("")){
                                            paymentParkir.setTagihanLain(Double.valueOf(payment.getTagihanLain()));
                                        }else{
                                            paymentParkir.setTagihanLain(0);
                                        }
                                    }catch(Exception ex){
                                    }
                                    
                                    try{
                                        if(!payment.getBiayaAdm().equals("")){
                                            paymentParkir.setBiayaAdm(Double.valueOf(payment.getBiayaAdm()));
                                        }else{
                                            paymentParkir.setBiayaAdm(0);
                                        }
                                    }catch(Exception ex){
                                    }
                                    paymentParkir.setAlamat(payment.getAlamatWp());
                                    paymentParkir.setBulan(""+payment.getBulan());
                                    paymentParkir.setTahun(""+payment.getTahun());
                                    
                                    if(!payment.getPokok().equals("")){
                                        paymentParkir.setPokok(Double.valueOf(payment.getPokok()));
                                    }else{
                                        paymentParkir.setPokok(0);
                                    }
                                    
                                    if(!payment.getDenda().equals("")){
                                        paymentParkir.setDenda(Double.valueOf(payment.getDenda()));
                                    }else{
                                        paymentParkir.setDenda(0);
                                    }
                                    
                                    if(!payment.getTagihanAdmin().equals("")){
                                        paymentParkir.setTagihanAdmin(Double.valueOf(payment.getTagihanAdmin()));
                                    }else{
                                        paymentParkir.setTagihanAdmin(0);
                                    }
                                    
                                    paymentParkir.setNpwpd(payment.getNpwp());//?
                                    SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
                                    String dateStringJatuhTempo = ""+payment.getTglJatuhTempo();
                                    try {
                                            Date transaksiDate = formatter.parse(dateStringJatuhTempo);
                                            paymentParkir.setTglJatuhTemp(transaksiDate);
                                    } catch (Exception e) {
                                            e.printStackTrace();
                                    }
                                    
                                    String dateStringWaktu = ""+payment.getWaktu();
                                    try {
                                            Date transaksiDate = formatter.parse(dateStringWaktu);
                                            paymentParkir.setWaktu(transaksiDate);
                                    } catch (Exception e) {
                                            e.printStackTrace();
                                    }
                                    
                                    String dateStringTransaksi = ""+payment.getTglTx();
                                    try {
                                            Date transaksiDate = formatter.parse(dateStringTransaksi);
                                            paymentParkir.setTglTransaksi(transaksiDate);
                                    } catch (Exception e) {
                                            e.printStackTrace();
                                    }
                                    
                                    paymentParkir.setStatusBayar(Integer.parseInt(payment.getStsBayar()));
                                    paymentParkir.setKdCab(payment.getKdCab());
                                    paymentParkir.setKdUser(payment.getKdUser());
                                    paymentParkir.setStatusReversal(Integer.parseInt(payment.getStsReversal()));
                                    
                                    try{
                                        boolean cekHistory = SessSimpatda.checkPaymentPhrForPhrH(payment.getId());
                                        if(cekHistory){
                                            long oid = PstPaymentParkirforParkirH.insertExc(paymentParkir);
                                            if(payment.getStsReversal().equals("1")){
                                                String update = SessSimpatda.updateStatusRaversalParkirH(payment.getNoId());
                                            }
                                        }
                                          
                                    }catch(Exception ex){
                                        System.out.print("Tidak bisa proses input payment");
                                    }         
                            }
                        }
                 }  catch (Exception e) {
                    System.out.println("Err Sent CDR :" + e);
                 }
            } catch (Exception e) {
                System.out.println("Err Err Sent CDR :" + e);
            }
    }
    //28-11-2019 => 2017132
    public synchronized void inputPaymentREKLAMEforParkirH(String dateLaporan, String noID, String noBuktiBank) {
        
            try {
                 try{
                        
                        Vector vPaymentReklame = new Vector();
                        EchoLaporanPaymentDetail echoLaporan = new EchoLaporanPaymentDetail();
                        EchoLaporanPaymentDetailSetelahNoBukti echoLaporanSetelahNoBukti = new EchoLaporanPaymentDetailSetelahNoBukti();
                        LaporanPayment laporanPayment = new LaporanPayment();
                        
                        laporanPayment.setsUser(AppSetting.USERNAME_REKLAME);
                        laporanPayment.setsPassword(AppSetting.PWD_REKLAME);
                        laporanPayment.setsInstansi(AppSetting.INSTANSI_REKLAME);
                        laporanPayment.setsNoId(""+noID);
                        laporanPayment.setsDate(""+dateLaporan);
                        
                        if(noBuktiBank.equals("")){
                            vPaymentReklame = echoLaporan.getListPaymentDetailREKLAMEforReklameH(laporanPayment);
                        }else{
                            laporanPayment.setsNoBuktiBank(noBuktiBank);
                            vPaymentReklame = echoLaporanSetelahNoBukti.getListPaymentDetailREKLAMEforParkirH(laporanPayment);
                        }
                        
                        if(vPaymentReklame.size()>0){
                            for (int i = 0; i < vPaymentReklame.size(); i++) {
                                    Payment payment = (Payment) vPaymentReklame.get(i);
                                    PaymentReklameforReklameH paymentReklame = new PaymentReklameforReklameH();
                                    paymentReklame.setIdBank(payment.getId());
                                    paymentReklame.setInstansi(payment.getInstansi());
                                    paymentReklame.setNoId(payment.getNoId());
                                    paymentReklame.setNama(payment.getNama());
                                    try{
                                        if(!payment.getTagihan().equals("")){
                                            paymentReklame.setTagihan(Double.valueOf(payment.getTagihan()));
                                        }else{
                                            paymentReklame.setTagihan(0);
                                        }
                                    }catch(Exception ex){
                                    }
                                    
                                    
                                    paymentReklame.setKetTagihan(payment.getKetTagihan());
                                    
                                    try{
                                        if(!payment.getTagihanLain().equals("")){
                                            paymentReklame.setTagihanLain(Double.valueOf(payment.getTagihanLain()));
                                        }else{
                                            paymentReklame.setTagihanLain(0);
                                        }
                                    }catch(Exception ex){
                                    }
                                    
                                    try{
                                        if(!payment.getBiayaAdm().equals("")){
                                            paymentReklame.setBiayaAdm(Double.valueOf(payment.getBiayaAdm()));
                                        }else{
                                            paymentReklame.setBiayaAdm(0);
                                        }
                                    }catch(Exception ex){
                                    }
                                    paymentReklame.setAlamat(payment.getAlamatWp());
                                    paymentReklame.setBulan(""+payment.getBulan());
                                    paymentReklame.setTahun(""+payment.getTahun());
                                    
                                    if(!payment.getPokok().equals("")){
                                        paymentReklame.setPokok(Double.valueOf(payment.getPokok()));
                                    }else{
                                        paymentReklame.setPokok(0);
                                    }
                                    
                                    if(!payment.getDenda().equals("")){
                                        paymentReklame.setDenda(Double.valueOf(payment.getDenda()));
                                    }else{
                                        paymentReklame.setDenda(0);
                                    }
                                    
                                    if(!payment.getTagihanAdmin().equals("")){
                                        paymentReklame.setTagihanAdmin(Double.valueOf(payment.getTagihanAdmin()));
                                    }else{
                                        paymentReklame.setTagihanAdmin(0);
                                    }
                                    
                                    paymentReklame.setNpwpd(payment.getNpwp());//?
                                    SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
                                    String dateStringJatuhTempo = ""+payment.getTglJatuhTempo();
                                    try {
                                            Date transaksiDate = formatter.parse(dateStringJatuhTempo);
                                            paymentReklame.setTglJatuhTemp(transaksiDate);
                                    } catch (Exception e) {
                                            e.printStackTrace();
                                    }
                                    
                                    String dateStringWaktu = ""+payment.getWaktu();
                                    try {
                                            Date transaksiDate = formatter.parse(dateStringWaktu);
                                            paymentReklame.setWaktu(transaksiDate);
                                    } catch (Exception e) {
                                            e.printStackTrace();
                                    }
                                    
                                    String dateStringTransaksi = ""+payment.getTglTx();
                                    try {
                                            Date transaksiDate = formatter.parse(dateStringTransaksi);
                                            paymentReklame.setTglTransaksi(transaksiDate);
                                    } catch (Exception e) {
                                            e.printStackTrace();
                                    }
                                    
                                    paymentReklame.setStatusBayar(Integer.parseInt(payment.getStsBayar()));
                                    paymentReklame.setKdCab(payment.getKdCab());
                                    paymentReklame.setKdUser(payment.getKdUser());
                                    paymentReklame.setStatusReversal(Integer.parseInt(payment.getStsReversal()));
                                    
                                    try{
                                        boolean cekHistory = SessSimpatda.checkPaymentPhrForPhrH(payment.getId());
                                        if(cekHistory){
                                            long oid = PstPaymentReklameforReklameH.insertExc(paymentReklame);
                                            if(payment.getStsReversal().equals("1")){
                                                String update = SessSimpatda.updateStatusRaversalReklameH(payment.getNoId());
                                            }
                                        }
                                          
                                    }catch(Exception ex){
                                        System.out.print("Tidak bisa proses input payment");
                                    }         
                            }
                        }
                 }  catch (Exception e) {
                    System.out.println("Err Sent CDR :" + e);
                 }
            } catch (Exception e) {
                System.out.println("Err Err Sent CDR :" + e);
            }
    }
    //28-11-2019 => 2017132
    public synchronized void inputPaymentJALANforJalanH(String dateLaporan, String noID, String noBuktiBank) {
        
            try {
                 try{
                        
                        Vector vPaymentJalan = new Vector();
                        EchoLaporanPaymentDetail echoLaporan = new EchoLaporanPaymentDetail();
                        EchoLaporanPaymentDetailSetelahNoBukti echoLaporanSetelahNoBukti = new EchoLaporanPaymentDetailSetelahNoBukti();
                        LaporanPayment laporanPayment = new LaporanPayment();
                        
                        laporanPayment.setsUser(AppSetting.USERNAME_JALAN);
                        laporanPayment.setsPassword(AppSetting.PWD_JALAN);
                        laporanPayment.setsInstansi(AppSetting.INSTANSI_JALAN);
                        laporanPayment.setsNoId(""+noID);
                        laporanPayment.setsDate(""+dateLaporan);
                        
                        if(noBuktiBank.equals("")){
                            //vPaymentJalan = echoLaporan.getListPaymentDetailJALANforReklameH(laporanPayment);
                        }else{
                            laporanPayment.setsNoBuktiBank(noBuktiBank);
                            vPaymentJalan = echoLaporanSetelahNoBukti.getListPaymentDetailJALANforJalanH(laporanPayment);
                        }
                        
                        if(vPaymentJalan.size()>0){
                            for (int i = 0; i < vPaymentJalan.size(); i++) {
                                    Payment payment = (Payment) vPaymentJalan.get(i);
                                    PaymentJalanforJalanH paymentJalan = new PaymentJalanforJalanH();
                                    paymentJalan.setIdBank(payment.getId());
                                    paymentJalan.setInstansi(payment.getInstansi());
                                    paymentJalan.setNoId(payment.getNoId());
                                    paymentJalan.setNama(payment.getNama());
                                    try{
                                        if(!payment.getTagihan().equals("")){
                                            paymentJalan.setTagihan(Double.valueOf(payment.getTagihan()));
                                        }else{
                                            paymentJalan.setTagihan(0);
                                        }
                                    }catch(Exception ex){
                                    }
                                    
                                    
                                    paymentJalan.setKetTagihan(payment.getKetTagihan());
                                    
                                    try{
                                        if(!payment.getTagihanLain().equals("")){
                                            paymentJalan.setTagihanLain(Double.valueOf(payment.getTagihanLain()));
                                        }else{
                                            paymentJalan.setTagihanLain(0);
                                        }
                                    }catch(Exception ex){
                                    }
                                    
                                    try{
                                        if(!payment.getBiayaAdm().equals("")){
                                            paymentJalan.setBiayaAdm(Double.valueOf(payment.getBiayaAdm()));
                                        }else{
                                            paymentJalan.setBiayaAdm(0);
                                        }
                                    }catch(Exception ex){
                                    }
                                    paymentJalan.setAlamat(payment.getAlamatWp());
                                    paymentJalan.setBulan(""+payment.getBulan());
                                    paymentJalan.setTahun(""+payment.getTahun());
                                    
                                    if(!payment.getPokok().equals("")){
                                        paymentJalan.setPokok(Double.valueOf(payment.getPokok()));
                                    }else{
                                        paymentJalan.setPokok(0);
                                    }
                                    
                                    if(!payment.getDenda().equals("")){
                                        paymentJalan.setDenda(Double.valueOf(payment.getDenda()));
                                    }else{
                                        paymentJalan.setDenda(0);
                                    }
                                    
                                    if(!payment.getTagihanAdmin().equals("")){
                                        paymentJalan.setTagihanAdmin(Double.valueOf(payment.getTagihanAdmin()));
                                    }else{
                                        paymentJalan.setTagihanAdmin(0);
                                    }
                                    
                                    paymentJalan.setNpwpd(payment.getNpwp());//?
                                    SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
                                    String dateStringJatuhTempo = ""+payment.getTglJatuhTempo();
                                    try {
                                            Date transaksiDate = formatter.parse(dateStringJatuhTempo);
                                            paymentJalan.setTglJatuhTemp(transaksiDate);
                                    } catch (Exception e) {
                                            e.printStackTrace();
                                    }
                                    
                                    String dateStringWaktu = ""+payment.getWaktu();
                                    try {
                                            Date transaksiDate = formatter.parse(dateStringWaktu);
                                            paymentJalan.setWaktu(transaksiDate);
                                    } catch (Exception e) {
                                            e.printStackTrace();
                                    }
                                    
                                    String dateStringTransaksi = ""+payment.getTglTx();
                                    try {
                                            Date transaksiDate = formatter.parse(dateStringTransaksi);
                                            paymentJalan.setTglTransaksi(transaksiDate);
                                    } catch (Exception e) {
                                            e.printStackTrace();
                                    }
                                    
                                    paymentJalan.setStatusBayar(Integer.parseInt(payment.getStsBayar()));
                                    paymentJalan.setKdCab(payment.getKdCab());
                                    paymentJalan.setKdUser(payment.getKdUser());
                                    paymentJalan.setStatusReversal(Integer.parseInt(payment.getStsReversal()));
                                    
                                    try{
                                        boolean cekHistory = SessSimpatda.checkPaymentPhrForPhrH(payment.getId());
                                        if(cekHistory){
                                            long oid = PstPaymentJalanforJalanH.insertExc(paymentJalan);
                                            if(payment.getStsReversal().equals("1")){
                                                String update = SessSimpatda.updateStatusRaversalJalanH(payment.getNoId());
                                            }
                                        }
                                          
                                    }catch(Exception ex){
                                        System.out.print("Tidak bisa proses input payment");
                                    }         
                            }
                        }
                 }  catch (Exception e) {
                    System.out.println("Err Sent CDR :" + e);
                 }
            } catch (Exception e) {
                System.out.println("Err Err Sent CDR :" + e);
            }
    }
    
    public void inputPaymentPBB(String dateLaporan, String noID) {
        
            try {
                 try{
                       //proses query and sent simpatda ke server
                        
                        Vector vPaymentPBB = new Vector();
                        EchoLaporanPaymentDetail echoLaporan = new EchoLaporanPaymentDetail();
                        Date newDay=new Date();
                        LaporanPayment laporanPayment = new LaporanPayment();
                        
                        laporanPayment.setsUser(AppSetting.USERNAME_PBB);
                        laporanPayment.setsPassword(AppSetting.PWD_PBB);
                        laporanPayment.setsInstansi(AppSetting.INSTANSI_PBB);
                        laporanPayment.setsNoId(""+noID);
                        laporanPayment.setsDate(""+dateLaporan);
                        vPaymentPBB = echoLaporan.getListPaymentDetailPBB(laporanPayment);

                        if(vPaymentPBB.size()>0){
                            for (int i = 0; i < vPaymentPBB.size(); i++) {
                                
                                    Payment payment = (Payment) vPaymentPBB.get(i);
                                    
                                    PaymentPbb paymentPbb = new PaymentPbb();
                                    
                                    paymentPbb.setIdPaymentBank(Long.parseLong(payment.getId()));
                                    
                                    paymentPbb.setKdPropinsi("");
                                    paymentPbb.setKdDati2("");
                                    paymentPbb.setKdKecamata("");
                                    paymentPbb.setKdKelurahan("");
                                    paymentPbb.setKdBlok("");
                                    paymentPbb.setNoUrut("");
                                    paymentPbb.setKdJnsOp("");
                                    
                                    paymentPbb.setThnPajakSppt(""+payment.getTahun());
                                    
                                    paymentPbb.setPembayaranSpptKe(0);
                                    paymentPbb.setKdKanwilBank("");
                                    paymentPbb.setKdKppbbBank("");
                                    paymentPbb.setKdBankTunggal("");
                                    paymentPbb.setKdBankPersepsi("");
                                    paymentPbb.setKdTp("");
                                    
                                    if(!payment.getDenda().equals("")){
                                        paymentPbb.setDendaSppt(Double.valueOf(payment.getDenda()));
                                    }
                                    if(!payment.getTagihan().equals("")){
                                        paymentPbb.setJmlSpptYgDibayar(Double.valueOf(payment.getTagihan()));
                                    } 
                                    
                                    SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
                                    //String dateInString = ""+payment.getTanggalTagihan();
                                    String dateStringTransaksi = ""+payment.getTglTx();
                                    try {
                                            //Date date = formatter.parse(dateInString);
                                            Date transaksiDate = formatter.parse(dateStringTransaksi);
                                            
                                            paymentPbb.setTglPembayaranSppt(transaksiDate);
                                            paymentPbb.setTglRekamByrSppt(transaksiDate);
                                            
                                    } catch (Exception e) {
                                            e.printStackTrace();
                                    }
                                    
                                    paymentPbb.setNop(Long.valueOf(payment.getNoId()));
                                    
                                    paymentPbb.setNipRekamByrSppt("090909090");
                                    
                                    paymentPbb.setStatus(Integer.parseInt(payment.getStsReversal()));
                                    
                                    try{
                                        
                                        boolean cekHistory = SessSimpatda.checkPaymentPBB(payment.getId());
                                        //if(cekHistory){
                                        //    long oid = PstPaymentPbb.insertExc(paymentPbb);  
                                        //}
                                        
                                         if(cekHistory){
                                            String idKey = SessSimpatda.checkKeyIdPbb(payment.getNoId(), payment.getTahun(), payment.getBulan(), 0);
                                            paymentPbb.setIdKey(idKey);
                                            try{
                                                long oidH = PstPaymentPbbHistory.insertExc(paymentPbb);
                                            }catch(Exception ex){
                                                System.err.println("tidak masuk history payment pbb");
                                            }
                                            long oid = PstPaymentPbb.insertExc(paymentPbb);  
                                            if(payment.getStsReversal().equals("1")){
                                                String update = SessSimpatda.updateStatusRaversalPbb(payment.getNoId(), payment.getTahun(), payment.getBulan(), 0);
                                            }
                                        }
                                        
                                    }catch(Exception ex){
                                        System.out.print("Tidak bisa proses input payment");
                                    }         
                            }
                        }
                 }  catch (Exception e) {
                    System.out.println("Err inputPaymentPBB :" + e);
                 }
            } catch (Exception e) {
                System.out.println("Err inputPaymentPBB :" + e);
            }
    }
    
    
    
    public void inputPaymentPBBIproTax(String dateLaporan, String noID) {
        
            try {
                 try{
                       //proses query and sent simpatda ke server
                        
                        Vector vPaymentPBB = new Vector();
                        EchoLaporanPaymentDetail echoLaporan = new EchoLaporanPaymentDetail();
                        Date newDay=new Date();
                        LaporanPayment laporanPayment = new LaporanPayment();
                        
                        laporanPayment.setsUser(AppSetting.USERNAME_PBB);
                        laporanPayment.setsPassword(AppSetting.PWD_PBB);
                        laporanPayment.setsInstansi(AppSetting.INSTANSI_PBB);
                        laporanPayment.setsNoId(""+noID);
                        laporanPayment.setsDate(""+dateLaporan);
                        vPaymentPBB = echoLaporan.getListPaymentDetailPBB(laporanPayment);

                        if(vPaymentPBB.size()>0){
                            for (int i = 0; i < vPaymentPBB.size(); i++) {
                                    Payment payment = (Payment) vPaymentPBB.get(i);
                                    PaymentPbbIprotax paymentPbb = new PaymentPbbIprotax();
                                    
                                    //cek detail data yang dibyarkan berdasarkan nop
                                    String nop = payment.getNoId();
                                    
                                    /*cek aplikasi*/
                                    PbbIprotax pbbIprotax = PstPbbIprotax.checkNOp(nop, payment.getTahun());
                                    paymentPbb.setKdProvinsi(pbbIprotax.getKdProvinsi());
                                    paymentPbb.setKdDati2(pbbIprotax.getKdDati2());
                                    paymentPbb.setKdKecamatan(pbbIprotax.getKdKecamatan());
                                    paymentPbb.setKdKelurahan(pbbIprotax.getKdKelurahan());
                                    paymentPbb.setKdBlock(pbbIprotax.getKdBlock());
                                    paymentPbb.setNoUrut(pbbIprotax.getNoUrut());
                                    paymentPbb.setNoJnsOp(pbbIprotax.getNoJnsOp());
                                    paymentPbb.setThnPajakSppt(""+payment.getTahun());
                                    
                                    //cek no urut pembayaran
                                    int noUrut = PstPaymentPbbIprotax.getCount(" NOP ='"+nop+"' AND THN_PAJAK_SPPT='"+payment.getTahun()+"'" );
                                    if(noUrut==0){
                                        noUrut=noUrut+1;
                                    }else{
                                        noUrut=noUrut+1;
                                    }
                                     paymentPbb.setPembayaranSpptKe(noUrut);
                                    if(!payment.getDenda().equals("")){
                                        //sVal = deFormatStringDecimal(sVal);  payment.getDenda()
                                        paymentPbb.setJmlDendaSppt(Double.parseDouble(FRMHandler.deFormatStringDecimal(payment.getDenda())));
                                    }
                                    if(!payment.getTagihan().equals("")){
                                        paymentPbb.setJmlPbbYgDibayar(Double.valueOf(payment.getTagihan()));
                                    } 
                                    paymentPbb.setUraianBayarSppt("");
                                    paymentPbb.setKdSumberData("0");
                                    SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
                                    String dateStringTransaksi = ""+payment.getTglTx();
                                    try {
                                            Date transaksiDate = formatter.parse(dateStringTransaksi);
                                            paymentPbb.setTglPembayaranSppt(transaksiDate);
                                            paymentPbb.setTglRekamByrSppt(transaksiDate);
                                    } catch (Exception e) {
                                            e.printStackTrace();
                                    }
                                    
                                    paymentPbb.setNoTransaksiByrSppt(""+payment.getKetTagihan());
                                    paymentPbb.setNoTransaksiByrSpptKolektif("");
                                    paymentPbb.setNoTransaksiByrSpptBank(""+payment.getId());
                                   
                                    paymentPbb.setKdBankTunggal(pbbIprotax.getKdBankTunggal());
                                    paymentPbb.setKdBankPersepsi(pbbIprotax.getKdBankPersepsi());
                                    paymentPbb.setKdTp(pbbIprotax.getKdTp());
                                    
                                    paymentPbb.setUserBankRekam("060000000");
                                    paymentPbb.setStatus(Integer.parseInt(payment.getStsReversal()));
                                    paymentPbb.setStatusRaversal(Integer.parseInt(payment.getStsReversal()));
                                    paymentPbb.setNamaPenyetor(payment.getNama());
                                    try{
                                        boolean cekHistory = PstPaymentPbbIprotax.checkPaymentPBBIprotax(payment.getId());
                                         if(true){
                                            if(payment.getStsReversal().equals("1")){
                                                //delete pembayaran
                                                if(paymentPbb.getJmlPbbYgDibayar()>0){
                                                    //cek apakah data sudah di inputkan di raversal
                                                    boolean cekRaversalData = SessPbbIprotax.checkPaymentPBBRaversalIprotax(payment.getId());
                                                    if(cekRaversalData){
                                                        //delete data pembayaran
                                                        int oid = SessPbbIprotax.DeleteDataPembayaran(payment.getId(), paymentPbb.getKdProvinsi(), paymentPbb.getKdDati2(), paymentPbb.getKdKecamatan(), paymentPbb.getKdKelurahan(), paymentPbb.getKdBlock(), paymentPbb.getNoUrut(), paymentPbb.getNoJnsOp(), paymentPbb.getThnPajakSppt(), "0");
                                                        
                                                        //update status tagihan
                                                        if(oid!=0){
                                                          long xxx = SessPbbIprotax.UpdateDataTagihan(paymentPbb.getKdProvinsi(), paymentPbb.getKdDati2(), paymentPbb.getKdKecamatan(), paymentPbb.getKdKelurahan(), paymentPbb.getKdBlock(), paymentPbb.getNoUrut(), paymentPbb.getNoJnsOp(), paymentPbb.getThnPajakSppt(), "0");
                                                        }
                                                        
                                                        
                                                    } else {
														//insert ke data raversal
                                                        boolean yy  = SessPbbIprotax.insertPaymentPbbRaversalIprotax(paymentPbb);
													} 
                                                }
                                            }else{
                                                //lakukan input pembayaran
                                                if(cekHistory){
                                                    long oid = PstPaymentPbbIprotax.insertExc(paymentPbb);  
                                                    //update data kalau sudah lunas
                                                    if(oid!=0){
                                                        long xxx = SessPbbIprotax.UpdateDataTagihan(paymentPbb.getKdProvinsi(), paymentPbb.getKdDati2(), paymentPbb.getKdKecamatan(), paymentPbb.getKdKelurahan(), paymentPbb.getKdBlock(), paymentPbb.getNoUrut(), paymentPbb.getNoJnsOp(), paymentPbb.getThnPajakSppt(), "1");
                                                    }
                                                }
                                            
                                            }
                                        }
                                        
                                    }catch(Exception ex){
                                        System.out.print("Tidak bisa proses input payment");
                                    }         
                            }
                        }
                 }  catch (Exception e) {
                    System.out.println("Err inputPaymentPBB :" + e);
                 }
            } catch (Exception e) {
                System.out.println("Err inputPaymentPBB :" + e);
            }
    }
    
    
     public void inputPaymentBphtb(String dateLaporan, String noID) {
        
            try {
                 try{
                       //proses query and sent simpatda ke server
                        Vector vPaymentBphtb = new Vector();
                        EchoLaporanPaymentDetail echoLaporan = new EchoLaporanPaymentDetail();
                        Date newDay=new Date();
                        LaporanPayment laporanPayment = new LaporanPayment();
                        
                        laporanPayment.setsUser(AppSetting.USERNAME_BPHTB);
                        laporanPayment.setsPassword(AppSetting.PWD_BPHTB);
                        laporanPayment.setsInstansi(AppSetting.INSTANSI_BPHTB);
                        laporanPayment.setsNoId(""+noID);
                        laporanPayment.setsDate(""+dateLaporan);
                        vPaymentBphtb = echoLaporan.getListPaymentDetailBPHTB(laporanPayment);

                        if(vPaymentBphtb.size()>0){
                            
                            for (int i = 0; i < vPaymentBphtb.size(); i++) {
                                    
                                    Payment payment = (Payment) vPaymentBphtb.get(i);
                                    PaymentBphtb paymentBphtb = new PaymentBphtb();
                                    paymentBphtb.setNoTib(Long.valueOf(payment.getNoId()));
                                    paymentBphtb.setIdPaymentBank(Long.valueOf(payment.getId()));
                                    if(!payment.getTagihan().equals("")){
                                        paymentBphtb.setJumlahBayar(Double.valueOf(payment.getTagihan()));
                                    }
                                    SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
                                    String dateStringTransaksi = ""+payment.getTglTx();
                                    try {
                                            Date transaksiDate = formatter.parse(dateStringTransaksi);
                                            paymentBphtb.setTglBayar(transaksiDate);
                                            
                                    } catch (Exception e) {
                                            e.printStackTrace();
                                    }
                                    
                                    paymentBphtb.setStatus(Integer.parseInt(payment.getStsReversal()));
                                    
                                    try{
                                        boolean cekHistory = SessSimpatda.checkPaymentBphtb(payment.getId());
                                        
                                        if(cekHistory){
                                            String idKey = SessSimpatda.checkKeyIdBphtb(payment.getNoId(), payment.getTahun(), payment.getBulan(), 0);
                                            paymentBphtb.setIdKey(idKey);
                                            long oid = PstPaymentBphtb.insertExc(paymentBphtb);   
                                            if(payment.getStsReversal().equals("1")){
                                                String update = SessSimpatda.updateStatusRaversalBphtb(payment.getNoId(), payment.getTahun(), payment.getBulan(), 0);
                                            }
                                        }
                                        
                                    }catch(Exception ex){
                                        System.out.print("Tidak bisa proses input payment");
                                    }         
                            }
                        }
                 }  catch (Exception e) {
                    System.out.println("inputPaymentBphtb :" + e);
                 }
            } catch (Exception e) {
                System.out.println("inputPaymentBphtb :" + e);
            }
    }
	 
	 public void inputPaymentBphtbIprotax(String dateLaporan, String noID) {
        
            try {
                 try{
                       //proses query and sent simpatda ke server
                        Vector vPaymentBphtb = new Vector();
                        EchoLaporanPaymentDetail echoLaporan = new EchoLaporanPaymentDetail();
                        Date newDay=new Date();
                        LaporanPayment laporanPayment = new LaporanPayment();
                        
                        laporanPayment.setsUser(AppSetting.USERNAME_BPHTB);
                        laporanPayment.setsPassword(AppSetting.PWD_BPHTB);
                        laporanPayment.setsInstansi(AppSetting.INSTANSI_BPHTB);
                        laporanPayment.setsNoId(""+noID);
                        laporanPayment.setsDate(""+dateLaporan);
                        vPaymentBphtb = echoLaporan.getListPaymentDetailIprotax(laporanPayment);

                        if(vPaymentBphtb.size()>0){
                            
                            for (int i = 0; i < vPaymentBphtb.size(); i++) {
                                    
                                    Payment payment = (Payment) vPaymentBphtb.get(i);
                                    PaymentBphtbIprotax paymentBphtb = new PaymentBphtbIprotax();
									
									//cek detail data yang dibyarkan berdasarkan nop
                                    String nop = payment.getNoId();
                                    
                                    /*cek aplikasi*/
                                    BphtbIprotax bphtbIprotax = PstPaymentBphtbIprotax.checkNOp(nop, payment.getTahun());
									
                                    paymentBphtb.setKdProvinsi(bphtbIprotax.getKdPropinsi());
									paymentBphtb.setKdDati2(bphtbIprotax.getKdDati2());
									paymentBphtb.setThbBphtb(bphtbIprotax.getThnBphtb());
									paymentBphtb.setBlnBphtb(bphtbIprotax.getBlnBphtb());
									paymentBphtb.setTglBphtb(bphtbIprotax.getTglBphtb());
									paymentBphtb.setNoUrutBphtb(bphtbIprotax.getNoUrutBphtb());
									paymentBphtb.setIndeksBphtb(bphtbIprotax.getIndeksBphtb());
									paymentBphtb.setKdPejabat(bphtbIprotax.getKdPejabat());
									paymentBphtb.setKdBankTunggal("00");
									paymentBphtb.setKdBankPersepsi("00");
									
                                    if(!payment.getTagihan().equals("")){
                                        paymentBphtb.setBphtbSdhBayar(Double.valueOf(payment.getTagihan()));
                                    }
                                    SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
                                    String dateStringTransaksi = ""+payment.getTglTx();
                                    try {
                                            Date transaksiDate = formatter.parse(dateStringTransaksi);
                                            paymentBphtb.setTglPembayaran(transaksiDate);
                                            
                                    } catch (Exception e) {
                                            e.printStackTrace();
                                    }
									paymentBphtb.setNoTransBayar("0");
									paymentBphtb.setNamaWP(bphtbIprotax.getNama());
									if(!bphtbIprotax.getJumTagihan().equals("")){
                                        paymentBphtb.setBphtbKurangBayar(Math.abs(Double.valueOf(bphtbIprotax.getJumTagihan())-paymentBphtb.getBphtbSdhBayar()));
                                    }
									paymentBphtb.setKdKecamatanOp(bphtbIprotax.getKdKecamatanOp());
									paymentBphtb.setKdKelurahanOp(bphtbIprotax.getKdKelurahanOp());
									paymentBphtb.setKdBlokOp(bphtbIprotax.getKdBlokOp());
									paymentBphtb.setNoUrutOp(bphtbIprotax.getNoUrutOp());
									paymentBphtb.setKdJnsOp(bphtbIprotax.getKdJenisOp());
									paymentBphtb.setKdTp("05");
									paymentBphtb.setUserBankRekam("060000000");
									paymentBphtb.setNmPenyetor("Interkoneksi");
									paymentBphtb.setKdSumberData("0");
									paymentBphtb.setNoTransaksiBayar("0");
									paymentBphtb.setNoTransaksiBayarBank(payment.getId());
                                    
                                    paymentBphtb.setStatus(Integer.parseInt(payment.getStsReversal()));
                                    
                                    try{
                                        boolean cekHistory = SessSimpatda.checkPaymentBphtb(payment.getId());
                                        
                                        if(cekHistory){
                                            String idKey = SessSimpatda.checkKeyIdBphtb(payment.getNoId(), payment.getTahun(), payment.getBulan(), 0);
                                            long oid = PstPaymentBphtbIprotax.insertExc(paymentBphtb);   
                                            if(payment.getStsReversal().equals("1")){
                                                String update = SessSimpatda.updateStatusRaversalBphtb(payment.getNoId(), payment.getTahun(), payment.getBulan(), 0);
                                            }
											String whereUpdate = "KD_PROPINSI = '" + bphtbIprotax.getKdPropinsi()+"' AND "
													+ "KD_DATI2 = '"+bphtbIprotax.getKdDati2()+"' AND THN_BPHTB = '"+bphtbIprotax.getThnBphtb()+"' "
													+ " AND BLN_BPHTB = '"+bphtbIprotax.getBlnBphtb()+"'  AND TGL_BPHTB = '"+bphtbIprotax.getTglBphtb()+"' "
													+ " AND NO_URUT_BPHTB = '"+bphtbIprotax.getNoUrutBphtb()+"' AND INDEKS_BPHTB = '"+bphtbIprotax.getIndeksBphtb()+"'";
											String sql = " UPDATE IPROTAXBPHTB.DAT_SSB_WP SET KD_BANK_TUNGGAL = '00', KD_BANK_PERSEPSI = '00'"
													+ ", TGL_BAYAR_SSB_WP = TO_DATE('" +paymentBphtb.getTglPembayaran()+"','YYYY-MM-DD') WHERE "+whereUpdate;
											try {
												int iResult = DBHandler.execUpdate(sql);
											} catch (DBException e) {
												e.printStackTrace();
											} 
											
                                        }
                                        
                                    }catch(Exception ex){
                                        System.out.print("Tidak bisa proses input payment");
                                    }         
                            }
                        }
                 }  catch (Exception e) {
                    System.out.println("inputPaymentBphtb :" + e);
                 }
            } catch (Exception e) {
                System.out.println("inputPaymentBphtb :" + e);
            }
    }

     
    
     public void inputPaymentRetribusi(String dateLaporan, String noID) {
        
            try {
                 try{
                       //proses query and sent simpatda ke server
                        Vector vPaymentRetribusi = new Vector();
                        EchoLaporanPaymentDetail echoLaporan = new EchoLaporanPaymentDetail();
                        Date newDay=new Date();
                        LaporanPayment laporanPayment = new LaporanPayment();
                        
                        laporanPayment.setsUser(AppSetting.USERNAME_RETRIBUSI);
                        laporanPayment.setsPassword(AppSetting.PWD_RETRIBUSI);
                        laporanPayment.setsInstansi(AppSetting.INSTANSI_RETRIBUSI);
                        laporanPayment.setsNoId(""+noID);
                        laporanPayment.setsDate(""+dateLaporan);
                        vPaymentRetribusi = echoLaporan.getListPaymentDetailRetribusi(laporanPayment);

                        if(vPaymentRetribusi.size()>0){
                            for (int i = 0; i < vPaymentRetribusi.size(); i++) {
                                    Payment payment = (Payment) vPaymentRetribusi.get(i);
                                    PaymentRetribusi paymentRetribusi = new PaymentRetribusi();
                                    
                                    //paymentBphtb.setNoTib(Long.valueOf(payment.getNoId()));
                                    paymentRetribusi.setIdPaymentBank(Long.parseLong(payment.getId()));
                                    paymentRetribusi.setNoRekening(payment.getNoId());
                                    paymentRetribusi.setNama(payment.getNama());
                                    
                                    
                                    SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
                                    //SimpleDateFormat formatter2 = new SimpleDateFormat("dd-MMM-yy", Locale.INDONESIA);
                                    DateFormat formatter2 = new SimpleDateFormat("dd-MM-yy");
                                    //DateFormat formatter2 = new SimpleDateFormat("dd-MMM-yy",Locale.US);
                                    String dateInString = ""+payment.getTanggalTagihan();
                                    String dateStringTransaksi = ""+payment.getTglTx();
                                    String dateSearch="";
                                    String strYear = "";
                                    String strMonth = "";
                                    String strDate ="";
                                    try {
                                            Date transaksiDate = formatter.parse(dateStringTransaksi);
                                            Date date = formatter2.parse(dateConvert(dateInString));
                                            
                                            paymentRetribusi.setTanggalTagihan(date);
                                            paymentRetribusi.setTanggalPembayaran(transaksiDate);
                                            dateSearch=Formater.formatDate(date, "yyyy-MM-dd");
                                            strYear = String.valueOf(date.getYear() + 1900);
                                            strMonth = String.valueOf(date.getMonth() + 1);
                                            strDate = String.valueOf(date.getDate());
                                            if(strMonth.length()==1){
                                                strMonth="0"+strMonth;
                                            }
                                            if(strDate.length()==1){
                                                strDate="0"+strDate;
                                            }
                                            paymentRetribusi.setMasaPajak(strMonth);
                                            paymentRetribusi.setTahun(strYear);
                                            
                                    } catch (Exception e) {
                                            e.printStackTrace();
                                    }
                                    
                                    if(!payment.getTagihanLain().equals("")){
                                        paymentRetribusi.setJumlahTagihan(Double.valueOf(payment.getTagihanLain()));
                                    } 
                                    paymentRetribusi.setIdRekam("090909090");
                                    paymentRetribusi.setStatusReversal(Integer.valueOf(payment.getStsReversal()));
                                    
                                    try{
                                        
                                        boolean cekHistory = SessSimpatda.checkPaymentRetribusi(payment.getId());
                                        if(cekHistory){
                                            String idKey = SessSimpatda.checkKeyIdRetribusi(payment.getNoId(),strYear,strMonth,strDate);
                                            paymentRetribusi.setIdKey(idKey);
                                            
                                            long oid = PstPaymentRetribusi.insertExc(paymentRetribusi);
                                            if(payment.getStsReversal().equals("1")){
                                                String update = SessSimpatda.updateStatusRaversalRetribusi(payment.getNoId(), dateSearch, payment.getBulan(), paymentRetribusi.getJumlahTagihan());
                                            }
                                        }
                                        
                                    }catch(Exception ex){
                                        System.out.print("Tidak bisa proses input payment");
                                    }         
                            }
                        }
                 }  catch (Exception e) {
                    System.out.println("inputPaymentBphtb :" + e);
                 }
            } catch (Exception e) {
                System.out.println("inputPaymentBphtb :" + e);
            }
    }
     
    public static int getIdleSleepTime(long current, long delay, long quarter, long day, long night) {

        long gap = 0;

        if (current < delay) {

            System.out.println("_______________ start service monitoy sebelum delay");

            gap = delay - current - 100;

            return (int) gap;

        } else {

            if (current == delay) {

                System.out.println("_______________ start service monitoy sama delay");

                return 0;

            } else {

                if (current > delay && current < quarter) {

                    System.out.println("_______________ start service monitoy sebelum quarter");

                    gap = quarter - current - 100;

                    return (int) gap;

                } else {

                    if (current == quarter) {

                        System.out.println("_______________  start service monitoy sama delay");

                        return 0;

                    } else {

                        if (current > quarter && current < day) {

                            System.out.println("_______________  start service monitoy sebelum day");

                            gap = day - current - 100;

                            return (int) gap;

                        } else {

                            if (current == day) {

                                System.out.println("_______________  start service monitoy sama day");

                                return 0;

                            } else {

                                if (current > day && current < night) {

                                    System.out.println("_______________  start service monitoy sebelum night");

                                    gap = night - current - 100;

                                    return (int) gap;

                                } else {

                                    if (current == night) {

                                        System.out.println("_______________  start service monitoy sama delay");

                                        return 0;

                                    } else {

                                        System.out.println("_______________  start service monitoy sebelum delay besoknya");

                                        gap = delay - current - 100;

                                        return (int) gap;

                                    }

                                }



                            }

                        }

                    }

                }

            }

        }

    }

     public void sentDataBI(String where) {

        try {
                SearchDataPajak searchDataPajak = new SearchDataPajak();
                Date dStartDate = new Date();
                String startDate="";
                String endDate="";
                try {
                    startDate = Formater.formatDate(dStartDate, "yyyy-MM-dd");
                } catch (Exception e) {
                    e.printStackTrace();
                }
                
                try {
                    endDate = Formater.formatDate(dStartDate, "yyyy-MM-dd");
                } catch (Exception e) {
                    e.printStackTrace();
                }
                
                //DTaxManagerAutomaticDataPajakBI.note = DTaxManagerAutomaticDataPajakBI.note+" Proses data per tanggal "+startDate+" <br>";
                
                Vector vPajakDetail = new Vector();
                vPajakDetail = PstPajakTypeDetail.list(0, 0, "","");
                if( vPajakDetail.size()>0){
                    for (int i = 0; i < vPajakDetail.size(); i++) {
                        PajakTypeDetail pajakTypeDetail = (PajakTypeDetail) vPajakDetail.get(i);
                        searchDataPajak = new SearchDataPajak();

                        searchDataPajak.setPajakDetailId(pajakTypeDetail.getOID());
                        searchDataPajak.setStartDate(startDate);
                        searchDataPajak.setEndDate(endDate);
                        searchDataPajak.setQueryPajak(pajakTypeDetail.getPajakQuery());
                        searchDataPajak.setColomDate(pajakTypeDetail.getColomDate());
                        
                        //hapus data
                        int hasilDelete = SessDataPajak.deleteDataPajak(searchDataPajak);
                        
                        //ambil data
                        Vector vDataPajak = SessDataPajak.getListDataPajak(searchDataPajak);
                        
                        //simpan data
                        try{
                            int xxx = SessDataPajak.action(4, searchDataPajak, vDataPajak, pajakTypeDetail);
                        }catch(Exception ex){
                        
                        }
                    }
                }
        } catch (Exception e) {
        }
    }

    public static String dateConvert(String dateString){
        String[] arr = dateString.split("-");
        String day = arr[0];
        String month = arr[1];
        String year = arr[2];
        String date="";
        String realMonth="";
        switch (month) {
            case "JAN":
                realMonth="01";
                break;
            case "FEB":
                realMonth="02";
                break;
            case "MAR":
                realMonth="03";
                break;
            case "APR":
                realMonth="04";
                break;
            case "MEI":
                realMonth="05";
                break;
            case "JUN":
                realMonth="06";
                break;
            case "JUL":
                realMonth="07";
                break;
            case "AGT":
                realMonth="08";
                break;
            case "SEP":
                realMonth="09";
                break;    
            case "OKT":
                realMonth="10";
                break;    
            case "NOV":
                realMonth="11";
                break;
            case "DES":
                realMonth="12";
                break;
            default:
        }
        date=day+"-"+realMonth+"-"+year;
        return date;
    }

    public static int getIdleSleepTime(long current, long delay) {

        long gap = 0;

        if (current < delay) {

            System.out.println("_______________ start service monitoy sebelum delay");

            gap = delay - current - 100;

            return (int) gap;

        } 
        return (int) gap;
    }

    /**
     * @return the sleepTimeMinute
     */
    public long getSleepTimeMinute() {
        return sleepTimeMinute;
    }

    /**
     * @param sleepTimeMinute the sleepTimeMinute to set
     */
    public void setSleepTimeMinute(long sleepTimeMinute) {
        this.sleepTimeMinute = sleepTimeMinute;
    }
    
    
}

