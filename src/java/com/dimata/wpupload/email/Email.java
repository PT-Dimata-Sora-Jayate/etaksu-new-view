/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.dimata.wpupload.email;

import com.dimata.wpupload.entity.compareesptpd.CompareEsptpd;
import com.dimata.wpupload.entity.compareesptpd.PstCompareEsptpd;
import com.dimata.wpupload.entity.esptpd.PstESPTPD;
import com.dimata.wpupload.entity.wpnamabadan.NamaBadan;
import com.dimata.wpupload.entity.wpnamabadan.PstNamaBadan;
import com.dimata.wpupload.entity.wpuser.PstAppUserWP;
import java.text.DecimalFormat;
import java.util.Date;
import java.util.Properties;
import java.util.Vector;
import javax.mail.Message;
import javax.mail.Session;
import javax.mail.Transport;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeMessage;

/**
 *
 * @author Asus
 */
public class Email {
    /**
     * send email
     * @param Email
     * @param EmialPass
     * @param Emailto
     * @param npwpd
     * @param id_badan
     * @param Kategori
     * @param typSend
     * @param subjects 
     */
    public void SendEmail(String Email,String EmialPass, String Emailto,String npwpd,String id_badan,String Kategori,String typSend,String subjects){
        Vector listNamaBadan = new Vector(1,1);
        Vector listCompareESPTPD = new Vector(1,1);
        String whereclause = "`"+PstESPTPD.TBL_ESPTPD+"`."+PstESPTPD.fieldNames[PstESPTPD.FLD_NPWPD]+" = '"+npwpd+"' AND `ID_NAMA_BADAN` = "+id_badan+" ";
        CompareEsptpd compareEsptpd = new CompareEsptpd();
        NamaBadan namaBadan = new NamaBadan();
        
        String[] indoMonth = {
        "",
        "Januari",
        "Februari",
        "Maret",
        "April",
        "Mei",
        "Juni",
        "Juli",
        "Agustus",
        "September",
        "Oktober",
        "November",
        "Desember"};
            
        String pattern = "###,###.###";
        DecimalFormat rpformat = new DecimalFormat(pattern);
        
        listNamaBadan = PstNamaBadan.listJoinSpt(0, 0, 
	    "viewUser."+PstAppUserWP.fieldNames[PstAppUserWP.FLD_USER_ID]+"='"+ npwpd +"'", "");
        listCompareESPTPD = PstCompareEsptpd.listJoin(0, 0, whereclause, "" ,Kategori,"0","0");
        
        if(listNamaBadan.size() != 0){
	namaBadan = (NamaBadan) listNamaBadan.get(0);
        
        }
          
        if (listCompareESPTPD.size()!=0){
        compareEsptpd = (CompareEsptpd) listCompareESPTPD.get(0);
        }
        
        String titletgld = compareEsptpd.getCompareEMasaPajak();
        String[] titletgl1 = titletgld.split("");
        String chek = titletgl1[0];
        int blntit = 0;
        if(typSend.equals("1")){
            if(chek.equals("0")){
                blntit = Integer.valueOf(titletgl1[1]);
            }else{
                blntit = Integer.valueOf(titletgld);
            }
        }
        
        String tglla = compareEsptpd.getCompareEIdRekam();String[] tgllapor = tglla.split("-");  
        int tglc = 0;
        if(typSend.equals("1")){
        String tgla = tgllapor[1];
        String[] tglb = tgla.split("");
        String tgld = tglb[0];
            if(tgld.equals("0")){
                tglc = Integer.valueOf(tglb[1]);
            }else{
                tglc = Integer.valueOf(tgllapor[1]);
            }
        }
        
        int ctahun = 0; 
        int btstahun = 0;
        if(typSend.equals("1")){
            ctahun = Integer.valueOf(tgllapor[0]);
            if(tglc+1>=12){
                btstahun = ctahun+1;
            }else{
                btstahun = Integer.valueOf(tgllapor[0]);
            }
        }
        String displayMasaPajak = "";
        String tahunPajak = "";
        if(blntit > 11){
		displayMasaPajak = indoMonth[1];
		tahunPajak = String.valueOf(Integer.valueOf(compareEsptpd.getCompareETahunPajak())+1);
	    }else{
		displayMasaPajak = indoMonth[blntit+1];
		tahunPajak = compareEsptpd.getCompareETahunPajak();
	    }
        
        try{
            String host ="smtp.gmail.com" ;
            String user = "wirasubawa18@gmail.com";//email
            String pass = "18wira18subawa18";//pas email
            String to = ""+Emailto;//dari
            String cc = "";
            String from = "wirasubawa18@gmail.com";//untuk
            String subject = subjects;
            String messageText = "";
            if (typSend.equals("1")) {
                messageText = ""
                        + "     Tagihan SPTPD "+displayMasaPajak+" 2019\n"
                        + "\n"
                        + "NPWPD                      :   "+npwpd+"\n"
                        + "Nama WP / Usaha    :   "+compareEsptpd.getCompareENamaUsaha()+"\n" +
                          "Nama Pemilik            :   "+namaBadan.getNbNama()+"\n" +
                          "masa Pajak                 :   "+indoMonth[blntit]+" "+compareEsptpd.getCompareETahunPajak()+"\n" +
                          "Tgl pelaporan             :   "+tgllapor[2]+" "+indoMonth[tglc]+" "+tgllapor[0]+"\n" +
                          "Batas Akhir                 :   15 "+displayMasaPajak+" "+tahunPajak+"\n" +
                          "Kode Pembayaran     :   "+compareEsptpd.getKodeId()+"\n"+
                          "\n"+
                        "Total Pajak          Rp. "+rpformat.format(compareEsptpd.getCompareEJumlahPajak()+compareEsptpd.getCompareEServiceTax())+"\n"+
                        "Total Denda        Rp. "+rpformat.format(compareEsptpd.getCompareEDenda())+"\n"+
                        "Harus Bayar        Rp. "+rpformat.format(compareEsptpd.getCompareEHarusBayar())+"\n"+
                        "\n"
                        + "Terima Kasih Sudah Melaporkan Kewajiban Pajak Anda \n"
                        + "Catatan :\n" +
                          "Pembayaran dapat dilakukan melalui Kantor layanan dan Mobile Banking Bank BPD Bali dengan menggunakan kode pembayaran ataupun melalui transfer dengan tujuan Virtual account Bank BPD Bali dengan nomor \n" +
                          "VA : 1.20.07.00.00.4.1.1.01.12";
            }else{
                messageText =""+typSend;
            }
            boolean sessionDebug = false;

            Properties props = System.getProperties();

            props.put("mail.smtp.starttls.enable", "true");
            props.put("mail.smtp.host", host);
            props.put("mail.smtp.port", "587");
            props.put("mail.smtp.auth", "true");
            props.put("mail.smtp.starttls.required", "true");

            java.security.Security.addProvider(new com.sun.net.ssl.internal.ssl.Provider());
            Session mailSession = Session.getDefaultInstance(props, null);
            mailSession.setDebug(sessionDebug);
            Message msg = new MimeMessage(mailSession);
            msg.setFrom(new InternetAddress(from));
            InternetAddress[] address = {new InternetAddress(to)};
            msg.setRecipients(Message.RecipientType.TO, address);
            msg.setSubject(subject); msg.setSentDate(new Date());
            msg.setText(messageText);

           Transport transport=mailSession.getTransport("smtp");
           transport.connect(host, user, pass);
           transport.sendMessage(msg, msg.getAllRecipients());
           transport.close();
           System.out.println("message send successfully");
        }catch(Exception ex)
        {
            System.out.println(ex);
        }

    }
    
    public String notifReklame(String massage,String e_host,String e_user,String e_pass,String e_to,
            String e_from,String e_subject,String e_cc,String e_port,String e_htmlBase){
        String status = "";
        if(!massage.equals("")){
            try{
                String typSend = "1";
                String messageText = "";
                String host = e_host;//"smtp.gmail.com";
                String user = e_user;//"notifikasipajak@gmail.com";//email
                String pass = e_pass;//"stylish666";//pas email
                String to = e_to;//"wirasubawa12@gmail.com";//dari
                String cc = e_cc;
                String from = e_from;//untuk
                String subject = e_subject;

                if (typSend.equals("1")) {
                    messageText +=massage;
                }else{
                    messageText +=""+typSend;
                }
                boolean sessionDebug = false;

                Properties props = System.getProperties();

                props.put("mail.smtp.starttls.enable", "true");
                props.put("mail.smtp.host", host);
                props.put("mail.smtp.port", e_port);//587
                props.put("mail.smtp.auth", "true");
                props.put("mail.smtp.starttls.required", "true");

                java.security.Security.addProvider(new com.sun.net.ssl.internal.ssl.Provider());
                Session mailSession = Session.getDefaultInstance(props, null);
                mailSession.setDebug(sessionDebug);
                Message msg = new MimeMessage(mailSession);
                msg.setFrom(new InternetAddress(from));
                InternetAddress[] address = {new InternetAddress(to)};
                msg.setRecipients(Message.RecipientType.TO, address);
                msg.setRecipients(Message.RecipientType.BCC, (InternetAddress.parse(cc)));
                msg.setSubject(subject); msg.setSentDate(new Date());
                if (e_htmlBase.equals("1")) { 
                    msg.setContent(messageText,"text/html");
                }else{
                    msg.setText(messageText);
                }

                Transport transport=mailSession.getTransport("smtp");
                transport.connect(host, user, pass);
                transport.sendMessage(msg, msg.getAllRecipients());
                transport.close();
                System.out.println("message send successfully");
                status = "0";
            }catch(Exception ex){
                status = ex.getMessage();
            }
        }else{
            status = "Pesan Tidak Boleh Kosong";
        }
        return status;
    }
}
