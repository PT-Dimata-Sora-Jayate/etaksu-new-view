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


public class DTaxMonitorPhr implements Runnable {
    
    private FileSent fileSent=null;
    private String Proggess="";
    
    public DTaxMonitorPhr() {
            
    }
    
    public DTaxMonitorPhr(FileSent fileSent) {
        try{
            this.fileSent = fileSent;
            
            this.Proggess ="";

        }catch(Exception e){
            System.out.println(" ! EXC : initiate thread =  "+e.toString());

        }

    }
    
    public void run() {

        System.out.println("start .... ");
    
        while (DTaxManagerPhr.running) {
            
            try {
                
                UploadFile upload = new UploadFile();
                
                String result = upload.actionPHR(fileSent);  
                
                Date newDate = new Date();
                
                DTaxManagerPhr.statusEnd =" Proses "+result+" date/time : "+Formater.formatDate(newDate, "dd-MM-yyyy kk:mm");
                
                                String message = "Dear Team, Berikut hasil proses pengiriman tagihan<br><br>";
				DTaxManagerPhr dTaxManagerPhr = new DTaxManagerPhr();
                                DTaxManagerPbb dTaxManagerPbb = new DTaxManagerPbb();
                                message+="Jumlah Yang Sudah ke Temporary : "+dTaxManagerPhr.getCountQuery()+" / "+dTaxManagerPhr.getCountTotal()+" <br><br>";
                                message+="Jumlah Yang Sudah ke File Data : "+dTaxManagerPhr.getCount()+" / "+dTaxManagerPhr.getCountTotal()+" <br><br>";
                                message+="Status  : "+dTaxManagerPhr.getStart()+" / "+dTaxManagerPhr.getEnd()+" <br><br>";
                                message+="Message : "+dTaxManagerPhr.getProses()+" <br><br>";
				message+=dTaxManagerPhr.getEnd()+"<br><br>";
				//message+="<small>"+dTaxManagerPhr.getStatus()+"</small>"+result+dTaxManagerPhr.getCountTotal()+"<br><br>Terima Kasih";
				message+="Terima Kasih";
                                
                                
				String subject = "";
				if (dTaxManagerPhr.getActStatus().equals("00")){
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
            DTaxManagerPhr.running=false;
        }
        System.out.println("stop .... ");
    }
}