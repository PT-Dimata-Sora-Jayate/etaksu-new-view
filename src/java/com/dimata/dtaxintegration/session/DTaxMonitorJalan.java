/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.dimata.dtaxintegration.session;

import com.dimata.common.session.email.SessEmail;
import com.dimata.dtaxintegration.entity.tagihan.FileSent;
import com.dimata.util.Formater;
import com.dimata.webclient.UploadFile;
import com.dimata.wpupload.ajax.PelaporanPajakHandler;
import com.dimata.wpupload.email.PstEmail;
import com.dimata.wpupload.email.SessEmailStatus;
import com.dimata.wpupload.email.emailconf;
import java.util.Date;
import java.util.Vector;


public class DTaxMonitorJalan implements Runnable {
    
    private FileSent fileSent=null;
    private String Proggess="";
    
    public DTaxMonitorJalan() {
            
    }
    
    public DTaxMonitorJalan(FileSent fileSent) {
        try{
            this.fileSent = fileSent;
            
            this.Proggess ="";

        }catch(Exception e){
            System.out.println(" ! EXC : initiate thread =  "+e.toString());

        }

    }
    
    public void run() {

        System.out.println("start .... ");
    
        while (DTaxManagerJalan.running) {
            
            try {
                
                UploadFile upload = new UploadFile();
                
                String result = upload.actionJalan(fileSent);  
                
                Date newDate = new Date();
                
                DTaxManagerJalan.statusEnd =" Proses "+result+" date/time : "+Formater.formatDate(newDate, "dd-MM-yyyy kk:mm");
                
                                String message = "Dear Team, Berikut hasil proses pengiriman tagihan<br><br>";
				DTaxManagerJalan dTaxManagerJalan = new DTaxManagerJalan();
                                DTaxManagerPbb dTaxManagerPbb = new DTaxManagerPbb();
                                message+="Jumlah Yang Sudah ke Temporary : "+dTaxManagerJalan.getCountQuery()+" / "+dTaxManagerJalan.getCountTotal()+" <br><br>";
                                message+="Jumlah Yang Sudah ke File Data : "+dTaxManagerJalan.getCount()+" / "+dTaxManagerJalan.getCountTotal()+" <br><br>";
                                message+="Status  : "+dTaxManagerJalan.getStart()+" / "+dTaxManagerJalan.getEnd()+" <br><br>";
                                message+="Message : "+dTaxManagerJalan.getProses()+" <br><br>";
				message+=dTaxManagerJalan.getEnd()+"<br><br>";
				//message+="<small>"+dTaxManagerJalan.getStatus()+"</small>"+result+dTaxManagerJalan.getCountTotal()+"<br><br>Terima Kasih";
				message+="Terima Kasih";
                                
                                
				String subject = "";
				if (dTaxManagerJalan.getActStatus().equals("00")){
					subject+="[BERHASIL]";
				} else {
					subject+="[GAGAL]";
				}
				subject+=" Notifikasi Pengiriman Integrasi Pajak PHR BANGLI PHR_BANGLI_"+Formater.formatDate(new Date(), "yyyyMMdd");
				
				SessEmailStatus sessEmail = new SessEmailStatus();
				String resultEmail = sessEmail.sendEamil("wirasubawa18@gmail.com", subject, message);
                
            } catch (Exception e) {
                System.out.println("Interrupted " + e);
            }
            DTaxManagerJalan.running=false;
        }
        System.out.println("stop .... ");
    }
}