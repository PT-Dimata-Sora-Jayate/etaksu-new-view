/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.dimata.dtaxintegration.session;

import com.dimata.common.session.email.SessEmail;
import com.dimata.dtaxintegration.entity.tagihan.FileSent;
import com.dimata.util.Formater;
import com.dimata.webclient.UploadFile;
import java.util.Date;


public class DTaxMonitorPbb implements Runnable {
    
    private FileSent fileSent=null;
    private String Proggess="";
    
    public DTaxMonitorPbb() {
            
    }
    
     public DTaxMonitorPbb(FileSent fileSent) {
        try{
            this.fileSent = fileSent;
            
            this.Proggess ="";

        }catch(Exception e){
            System.out.println(" ! EXC : initiate thread =  "+e.toString());

        }

    }
    
    public void run() {

        System.out.println("start .... ");
    
        while (DTaxManagerPbb.running) {
            
            try {
                
                UploadFile upload = new UploadFile();
                
                String result = upload.actionPBB(fileSent);  
                
                Date newDate = new Date();
                
                DTaxManagerPbb.statusEnd =" Proses "+result+" datae/time : "+Formater.formatDate(newDate, "dd-MM-yyyy kk:mm");
				
				String message = "Dear Team, Berikut hasil proses pengiriman tagihan<br><br>";
				DTaxManagerPbb dTaxManagerPbb = new DTaxManagerPbb();
				message+=dTaxManagerPbb.getProses()+"<br>";
				message+=dTaxManagerPbb.getEnd()+"<br><br>";
				message+="<small>"+dTaxManagerPbb.getResponStatus()+"</small>"+result+dTaxManagerPbb.getCountTotal()+"<br>Terima Kasih";
				
				String subject = "";
				if (dTaxManagerPbb.getResponStatus().equals("00")){
					subject+="[BERHASIL]";
				} else {
					subject+="[GAGAL]";
				}
				subject+=" Notifikasi Pengiriman Integrasi Pajak PBB PBB_JEMBRANA_"+Formater.formatDate(new Date(), "yyyyMMdd");
				
				SessEmail sessEmail = new SessEmail();
				
				String resultEmail = sessEmail.sendEamil("notifikasipajak@gmail.com", subject, message);
                
            } catch (Exception e) {
                System.out.println("Interrupted " + e);
            }
            DTaxManagerPbb.running=false;
        }
        System.out.println("stop .... ");
    }
}
