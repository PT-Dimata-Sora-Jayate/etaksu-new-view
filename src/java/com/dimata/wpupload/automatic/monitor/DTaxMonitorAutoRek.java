/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.dimata.wpupload.automatic.monitor;

import com.dimata.common.entity.system.PstSystemProperty;
import com.dimata.dtaxintegration.entity.inquery.InqueryProses;
import com.dimata.dtaxintegration.entity.payment.PstPaymentPhrforOpenPhr;
import com.dimata.dtaxintegration.entity.tagihan.TagihanDelete;
import com.dimata.qdep.db.DBException;
import com.dimata.webclient.AppSetting;
import com.dimata.webclient.EchoLaporanPayment;
import com.dimata.webclient.EchoTagihanDeleteById;
import com.dimata.wpupload.automatic.manager.DTaxManagerAutoRek;
import com.dimata.wpupload.entity.esptpd.ESPTPD;
import com.dimata.wpupload.entity.esptpd.PstESPTPD;
import com.dimata.wpupload.entity.esptpd.PstReklameSkpdDetail;
import com.dimata.wpupload.entity.esptpd.PstReklameSkpdMain;
import com.dimata.wpupload.entity.esptpd.PstReklame_jbb;
import com.dimata.wpupload.entity.esptpd.ReklameSkpdMain;
import com.dimata.wpupload.entity.esptpd.Reklame_jbb;
import com.dimata.wpupload.entity.reklame.PstReklamedenda;
import com.dimata.wpupload.entity.reklame.Reklamedenda;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Vector;

/**
 *
 * @author dimata005
 */
public class DTaxMonitorAutoRek implements Runnable {
    
    public DTaxMonitorAutoRek() {

    }
    
    public void run() {
        System.out.println("start .... ");
        while (DTaxManagerAutoRek.running) {
            try {
                SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd");
                SimpleDateFormat time = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss");

                Calendar calendar = Calendar.getInstance();
                calendar.add(Calendar.DAY_OF_MONTH, -1);

                Date dateNow = new Date();

                String time1 = format.format(calendar.getTime())+" 23:59:00";
                Calendar now = Calendar.getInstance();
                now.set(Calendar.HOUR_OF_DAY, 00);
                now.set(Calendar.MINUTE, 30);
                now.set(Calendar.SECOND, 0);

                //search data
                System.out.println(""+now.getTime());
                if(now.getTime().after(dateNow) && time.parse(time1).before(dateNow)){
                    String whereClause = PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_TANGGAL_TERIMA]+" IN ('"+format.format(calendar.getTime())+"','"+format.format(dateNow)+"')";
                    whereClause += " AND `"+PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_LAPORAN]+"` in ('7','18','19')";
                    whereClause += " AND `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_ID_ESPTPD]+"` "
                        + "NOT IN ( SELECT `"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_NOID]+"` "
                        + "FROM `"+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"`)\n";
                    whereClause += " AND "+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+".`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_STATUS]+"` != 3 ";
                    Vector listAlltagihan = PstESPTPD.listAllTagihanRek(0, 0, whereClause, "", "");
                    if(listAlltagihan.size() > 0){
                        HashMap<String,String> data = (HashMap) listAlltagihan.get(0);
                        String StatusDel = DelTagihanTelat(Long.valueOf(data.get("KODEESPTPD")));
                        System.out.println(""+StatusDel);
                    }
                }else{
                    System.err.println("false");
                }
                
                Thread.sleep((long) (0.1 * 60000));
            } catch (Exception e) {
                System.out.println("Interrupted " + e);
                DTaxManagerAutoRek.Status = "Internal Server Error";
            }
        }
        System.out.println("stop .... ");
    }
    
    public String DelTagihanTelat(long oidTagihan){
        String respon = "";
        try {
            String wrEsptpd = PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_ID_ESPTPD]+"="+oidTagihan;
            Vector getEsptpd = PstESPTPD.list(0, 0, wrEsptpd, "");
            if(getEsptpd.size()>0){
                ESPTPD entEsptpd = (ESPTPD) getEsptpd.get(0);
                //get from reklame_master_main
                String wrSkpdMain = PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_KODE_SKPD]+"="+oidTagihan;
                Vector skpdMain = PstReklameSkpdMain.list(0, 0, wrSkpdMain, "");
                if(skpdMain.size()>0){
                    ReklameSkpdMain entReklameSkpdMain = (ReklameSkpdMain)skpdMain.get(0);

                    //del from reklame_skpd_main
                    long stSkpdMain = PstReklameSkpdMain.deleteExc(entReklameSkpdMain.getOID());
                    //delete data di bank
                    String UPLOAD_BANK = PstSystemProperty.getValueByName("UPLOAD_ON_BANK");
                    if(UPLOAD_BANK.equals("1")){
                        if(chekTagihanDiBank(String.valueOf(oidTagihan), String.valueOf(entEsptpd.getTypePajak())).equals("00")){//chep apakah ada dibank atau tidak
                            //delete tagihan di bank
                            DeleteTagihanDiBank(String.valueOf(oidTagihan), String.valueOf(entEsptpd.getTypePajak()));
                        }
                    }

                    if(stSkpdMain > 0){
                        //del from reklame_skpd_detail
                        PstReklameSkpdDetail.delBySkpdMainId(entReklameSkpdMain.getOID());
                        //delete data di bank
                        if(UPLOAD_BANK.equals("1")){
                            if(chekTagihanDiBank(String.valueOf(entReklameSkpdMain.getOID()), String.valueOf(entEsptpd.getTypePajak())).equals("00")){//chep apakah ada dibank atau tidak
                                //delete tagihan di bank
                                DeleteTagihanDiBank(String.valueOf(entReklameSkpdMain.getOID()), String.valueOf(entEsptpd.getTypePajak()));
                            }
                        }

                        //get from reklame_jbb
                        String wrJbbRek = PstReklame_jbb.fieldNames[PstReklame_jbb.FLD_SKPD_MAIN_ID]+"="+entReklameSkpdMain.getOID();
                        Reklame_jbb entReklame_jbb = new Reklame_jbb();
                        Vector getJbb = PstReklame_jbb.list(0, 0, wrJbbRek, "");
                        //del from reklame_jbb
                        if(getJbb.size()>0){
                            entReklame_jbb = (Reklame_jbb) getJbb.get(0);
                            PstReklame_jbb.deleteExc(entReklame_jbb.getOID());
                            //delete data di bank
                            if(UPLOAD_BANK.equals("1")){
                                if(chekTagihanDiBank(String.valueOf(entReklame_jbb.getKode_skpd()), String.valueOf(entEsptpd.getTypePajak())).equals("00")){//chep apakah ada dibank atau tidak
                                    //delete tagihan di bank
                                    DeleteTagihanDiBank(String.valueOf(entReklame_jbb.getKode_skpd()), String.valueOf(entEsptpd.getTypePajak()));
                                }
                            }
                        }

                        //get from reklame_denda
                        String wrDenda = PstReklamedenda.fieldNames[PstReklamedenda.FLD_SKPD_MAIN_ID]+"="+entReklameSkpdMain.getOID();
                        Reklamedenda entReklamedenda =  new Reklamedenda();
                        Vector getDenda = PstReklamedenda.list(0, 0, wrDenda, "");
                        //del from reklame_denda
                        if(getDenda.size()>0){
                            entReklamedenda = (Reklamedenda) getDenda.get(0);
                            PstReklamedenda.deleteExc(entReklamedenda.getOID());
                            //delete data di bank
                            if(UPLOAD_BANK.equals("1")){
                                if(chekTagihanDiBank(String.valueOf(entReklamedenda.getKode_skpd()), String.valueOf(entEsptpd.getTypePajak())).equals("00")){//chep apakah ada dibank atau tidak
                                    //delete tagihan di bank
                                    DeleteTagihanDiBank(String.valueOf(entReklamedenda.getKode_skpd()), String.valueOf(entEsptpd.getTypePajak()));
                                }
                            }
                        }

                        //del from view_e_sptpd
                        String wrTagihan = PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_ID_ESPTPD]+" IN ("+entReklameSkpdMain.getKode_skpd()+","+entReklame_jbb.getKode_skpd()+","+entReklamedenda.getKode_skpd()+")";
                        long delTagihan = PstESPTPD.delTagihan(wrTagihan);
                        if(delTagihan>0){
                            respon = "Berhasil Hapus Tagihan";
                        }
                    }
                }
            }
        }catch (DBException ex) {
            respon = ex.getMessage();
        }
        return respon;
    }
    
    //chek tagihan ke bank
    public synchronized String chekTagihanDiBank(String noTagihan,String jenisPajak){
        System.out.println("No.Tagihan : "+noTagihan+" & Jenis Pajak : "+jenisPajak);
        String res ="";
        InqueryProses inqueryProses = new InqueryProses();
        if(jenisPajak.equals(""+AppSetting.TYPE_REPORT_REKLAME)){
            inqueryProses.setsUser(AppSetting.USERNAME_REKLAME);
            inqueryProses.setsPassword(AppSetting.PWD_REKLAME);
            inqueryProses.setsInstansi(AppSetting.INSTANSI_REKLAME);
        }else if(jenisPajak.equals(""+AppSetting.TYPE_REPORT_ABT)){
            inqueryProses.setsUser(AppSetting.USERNAME_ABT);
            inqueryProses.setsPassword(AppSetting.PWD_ABT);
            inqueryProses.setsInstansi(AppSetting.INSTANSI_ABT);
        }else if(jenisPajak.equals(""+AppSetting.TYPE_REPORT_PENERANGAN_JALAN)){
            inqueryProses.setsUser(AppSetting.USERNAME_JALAN);
            inqueryProses.setsPassword(AppSetting.PWD_JALAN);
            inqueryProses.setsInstansi(AppSetting.INSTANSI_JALAN);
        }else if(jenisPajak.equals(""+AppSetting.TYPE_REPORT_PARKIR)){
            inqueryProses.setsUser(AppSetting.USERNAME_PARKIR);
            inqueryProses.setsPassword(AppSetting.PWD_PARKIR);
            inqueryProses.setsInstansi(AppSetting.INSTANSI_PARKIR);
        }
        inqueryProses.setsNoId(noTagihan);
        inqueryProses.setsNoInvoice("");
        EchoLaporanPayment echoLaporanPayment = new EchoLaporanPayment();
        System.out.println(inqueryProses);
        res = echoLaporanPayment.chekTaggihan(inqueryProses);
        return res;
    }
    
    public synchronized String DeleteTagihanDiBank(String noTagihan,String jenisPajak){
        String res ="";
        TagihanDelete inqueryProses = new TagihanDelete();
        if(jenisPajak.equals(""+AppSetting.TYPE_REPORT_REKLAME)){
            inqueryProses.setsUser(AppSetting.USERNAME_REKLAME);
            inqueryProses.setsPassword(AppSetting.PWD_REKLAME);
            inqueryProses.setsInstansi(AppSetting.INSTANSI_REKLAME);
        }else if(jenisPajak.equals(""+AppSetting.TYPE_REPORT_ABT)){
            inqueryProses.setsUser(AppSetting.USERNAME_ABT);
            inqueryProses.setsPassword(AppSetting.PWD_ABT);
            inqueryProses.setsInstansi(AppSetting.INSTANSI_ABT);
        }else if(jenisPajak.equals(""+AppSetting.TYPE_REPORT_PENERANGAN_JALAN)){
            inqueryProses.setsUser(AppSetting.USERNAME_JALAN);
            inqueryProses.setsPassword(AppSetting.PWD_JALAN);
            inqueryProses.setsInstansi(AppSetting.INSTANSI_JALAN);
        }else if(jenisPajak.equals(""+AppSetting.TYPE_REPORT_PARKIR)){
            inqueryProses.setsUser(AppSetting.USERNAME_PARKIR);
            inqueryProses.setsPassword(AppSetting.PWD_PARKIR);
            inqueryProses.setsInstansi(AppSetting.INSTANSI_PARKIR);
        }
        inqueryProses.setsNoId(noTagihan);
        EchoTagihanDeleteById echoTagihanDeleteById = new EchoTagihanDeleteById();
        res = echoTagihanDeleteById.action(inqueryProses);
        return res;
    }
}
