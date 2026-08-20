/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.dimata.webclient;

/**
 *
 * @author dimata005
 */
import com.dimata.dtaxintegration.entity.tagihan.CreateFile;
import com.dimata.dtaxintegration.entity.tagihan.FileSent;
import com.dimata.dtaxintegration.session.DTaxManagerAbt;
import com.dimata.dtaxintegration.session.DTaxManagerBphtb;
import com.dimata.dtaxintegration.session.DTaxManagerJalan;
import com.dimata.dtaxintegration.session.DTaxManagerParkir;
import com.dimata.dtaxintegration.session.DTaxManagerPbb;
import com.dimata.dtaxintegration.session.DTaxManagerPhr;
import com.dimata.dtaxintegration.session.DTaxManagerReklame;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStream;
import javax.xml.soap.MessageFactory;
import javax.xml.soap.MimeHeaders;
import javax.xml.soap.SOAPBody;
import javax.xml.soap.SOAPConnection;
import javax.xml.soap.SOAPConnectionFactory;
import javax.xml.soap.SOAPElement;
import javax.xml.soap.SOAPEnvelope;
import javax.xml.soap.SOAPMessage;
import javax.xml.soap.SOAPPart;
import org.apache.commons.lang.StringUtils;
import com.oschrenk.io.Base64;
import java.net.URL;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.net.ssl.TrustManager;
import javax.xml.soap.SOAPBodyElement;
import org.json.JSONObject;

public class UploadFile {

// public static void main(String[] args){
//        String resp_status = new String();
//        String resp_code = new String();
//        FileSent fileSent = new FileSent();
//       
//        try {
//            // TODO code application logic here
//            ByteArrayOutputStream out = new ByteArrayOutputStream();
//            SOAPConnectionFactory soapConnectionFactory = SOAPConnectionFactory.newInstance();
//            SOAPConnection soapConnection = soapConnectionFactory.createConnection();
//            String url = AppSetting.IP_BANK_BPD;//"http://192.168.201.78:88/index.asmx";
//
//            fileSent.setsUser("PBB_GIANYAR");//1
//            fileSent.setsPassword("123456");//2
//            fileSent.setsInstansi("PBB_GIANYAR");//6
//            fileSent.setFileName("master_pbb_gianyar_2.zip");
//            String patchFileUpload = "";
//            try {
//                CreateFile sent = new CreateFile();
//                String lokasi = "";
//                patchFileUpload = "E:\\Dimata\\File\\master_pbb_gianyar_2.zip";//sent.sentPbb(lokasi);
//            } catch (Exception e) {
//                System.out.println(e.getMessage());
//                e.printStackTrace();
//            }
//
//            SOAPMessage soapResponse = soapConnection.call(createSOAPRequest(fileSent, patchFileUpload), url);
//            //soapResponse.writeTo(System.out);
//
//            soapResponse.writeTo(out);
//            String raw_respon = new String(out.toByteArray());
//            System.out.println("SOAP Respon = " + raw_respon);
//            resp_code = StringUtils.substringBetween(raw_respon, "<code>", "</code>");
//
//            System.out.println("=============================================");
//            System.out.println("GET STATUS");
//            System.out.println("Respone Code = " + resp_code);
//            System.out.println("status = " + resp_status);
//            System.out.println("=============================================");
//
//        } catch (Exception ex) {
//            ex.printStackTrace();
//        }
//    }

    public String actionPBB(FileSent fileSent) {
        String resp_status = new String();
        String resp_code = new String();
        DTaxManagerPbb dTaxManagerPbbx = new DTaxManagerPbb();
        try {
            // TODO code application logic here
            ByteArrayOutputStream out = new ByteArrayOutputStream();
            SOAPConnectionFactory soapConnectionFactory = SOAPConnectionFactory.newInstance();
            SOAPConnection soapConnection = soapConnectionFactory.createConnection();
            String url = AppSetting.IP_BANK_BPD;//"http://192.168.201.78:88/index.asmx";
            String patchFileUpload = "";
            String patchFileUploadZip = "";
            String statusProses="";
            try {
                CreateFile sent = new CreateFile();
                //cek type nya
                if(AppSetting.TYPE_APP_BACKOFFICE == AppSetting.APP_IPROTAX){
                     patchFileUpload = sent.sentPbbIpRotax(fileSent);
                }else{
                    patchFileUpload = sent.sentPbb(fileSent);
                }
                
                if(!DTaxManagerPbb.running){
                    resp_status="Stop";
                    return resp_status;
                }
                
                statusProses=" / Proses ZIP File on Location "+fileSent.getLocation();
                
                DTaxManagerPbb.statusProses = dTaxManagerPbbx.getProses() + "<br>"+ statusProses;
                
                patchFileUploadZip=sent.zipFile(new File(patchFileUpload),fileSent.getLocation(),fileSent.getsInstansi());
                
            } catch (Exception e) {
                System.out.println(e.getMessage());
                e.printStackTrace();
            }
            
//            stop dlu, uji coba create data saja
            if(!DTaxManagerPbb.running){
                resp_status="Stop";
                return resp_status;
            } 
            
            DTaxManagerPbb.statusProses = dTaxManagerPbbx.getProses() + "<br>"+" / Proses Transfer File to BPD Jangan di STOP! ";
            
            SOAPMessage soapResponse = soapConnection.call(createSOAPRequest(fileSent, patchFileUploadZip), url);
            soapResponse.writeTo(System.out);

            soapResponse.writeTo(out);
            String raw_respon = new String(out.toByteArray());
            System.out.println("SOAP Respon = " + raw_respon);
            resp_code = StringUtils.substringBetween(raw_respon, "<code>", "</code>");
            resp_status = StringUtils.substringBetween(raw_respon, "<message>", "</message>");
            System.out.println("=============================================");
            System.out.println("GET STATUS");
            System.out.println("Respone Code = " + resp_code);
            System.out.println("Berhasil  " + resp_status);
            System.out.println("=============================================");
			DTaxManagerPbb.resStatus = resp_code;

        } catch (Exception ex) {
            ex.printStackTrace();
            DTaxManagerPbb.statusProses = dTaxManagerPbbx.getProses() + "<br>"+ "Gagal Kirim";
        }
        return resp_status;
    }

    public  synchronized  String actionPHR(FileSent fileSent) {
        String resp_status = new String();
        String resp_code = new String();
        String statusProses="";
         String raw_respon="";
         DTaxManagerPhr dTaxManagerPhrx = new DTaxManagerPhr();
        try {
            // TODO code application logic here
            ByteArrayOutputStream out = new ByteArrayOutputStream();
            SOAPConnectionFactory soapConnectionFactory = SOAPConnectionFactory.newInstance();
            SOAPConnection soapConnection = soapConnectionFactory.createConnection();
            String url = AppSetting.IP_BANK_BPD;//"http://192.168.201.78:88/index.asmx";

            String patchFileUpload = "";
            String patchFileUploadZip="";
            
            try {
                switch (AppSetting.TYPE_APP_BACKOFFICE) {
                    
                    case AppSetting.APP_OPEN_PHR:
                        patchFileUpload = CreateFile.sentPhrOpenPhr(fileSent.getLocation());
                        break;
                    case AppSetting.APP_PHRH:
                        patchFileUpload = CreateFile.sentPhrPhrH(fileSent.getLocation());
                        break;
                    default:
                        patchFileUpload = CreateFile.sentPhr(fileSent.getLocation());
                        break;
                }
                 
                if(!DTaxManagerPhr.running){
                    resp_status="Stop";
                    return resp_status;
                } 
                statusProses=" / Proses ZIP File on Location "+fileSent.getLocation();
                DTaxManagerPhr.statusProses= statusProses;
                
                patchFileUploadZip=CreateFile.zipFile(new File(patchFileUpload),fileSent.getLocation(),fileSent.getsInstansi());
                
            } catch (Exception e) {
                System.out.println(e.getMessage());
                e.printStackTrace();
            }
            
            if(!DTaxManagerPhr.running){
                resp_status="Stop";
                return resp_status;
            }
            statusProses=statusProses+" / Proses Transfer File to BPD Jangan di STOP! ";
            DTaxManagerPhr.statusProses = statusProses;
            
            SOAPMessage soapResponse = soapConnection.call(createSOAPRequest(fileSent, patchFileUploadZip), url);
            soapResponse.writeTo(System.out);

            soapResponse.writeTo(out);
            raw_respon = new String(out.toByteArray());
            System.out.println("SOAP Respon = " + raw_respon);
            resp_code = StringUtils.substringBetween(raw_respon, "<code>", "</code>");
            resp_status = StringUtils.substringBetween(raw_respon, "<message>", "</message>");
            System.out.println("=============================================");
            System.out.println("GET STATUS");
            System.out.println("Respone Code = " + resp_code);
            System.out.println("status = " + resp_status);
            System.out.println("=============================================");
            
            DTaxManagerPhr.actStatus = resp_code;
            
            if(resp_code.equals("00")){
                 DTaxManagerPhr.statusProses = statusProses+" / Proses pengiriman Berhasil ";
            }else if(resp_code.equals("03")){
                DTaxManagerPhr.statusProses = statusProses+" / Proses pengiriman Gagal ";
            }else if(resp_code.equals("05")){
                DTaxManagerPhr.statusProses = statusProses+" / Format atau nama file tidak cocok ";
            }else if(resp_code.equals("01")){    
                DTaxManagerPhr.statusProses = statusProses+" / Tidak memiliki wewenang akses ";
            }else if(resp_code.equals("06")){    
                DTaxManagerPhr.statusProses = statusProses+" / Tidak diijinkan mengupload data pada jam operasional bank";
            }else{
                DTaxManagerPhr.statusProses = statusProses+" / Proses pengiriman Gagal ";
            }
            
        } catch (Exception ex) {
            ex.printStackTrace();
            DTaxManagerPhr.statusProses = statusProses+" Proses Gagal, Cek Koneksi Jaringan Respon :"+raw_respon;
        }
        return resp_status;
    }
    public  synchronized  String actionABT(FileSent fileSent) {
        String resp_status = new String();
        String resp_code = new String();
        String statusProses="";
         String raw_respon="";
         DTaxManagerAbt dTaxManagerAbtx = new DTaxManagerAbt();
        try {
            // TODO code application logic here
            ByteArrayOutputStream out = new ByteArrayOutputStream();
            SOAPConnectionFactory soapConnectionFactory = SOAPConnectionFactory.newInstance();
            SOAPConnection soapConnection = soapConnectionFactory.createConnection();
            final boolean isHttps;
            String url = ""+AppSetting.IP_BANK_BPD;//"http://192.168.201.78:88/index.asmx";
            isHttps = url.toLowerCase().startsWith("https");
            if (isHttps) {
                trustAllCertificates(url);
            }
	
            String patchFileUpload = "";
            String patchFileUploadZip="";
            
            try {
                switch (AppSetting.TYPE_APP_BACKOFFICE_ABT) {
                    case AppSetting.APP_DIMATA:
                        patchFileUpload = CreateFile.sentABT(fileSent.getLocation());
                        break;
                    default:
                        patchFileUpload = CreateFile.sentPhr(fileSent.getLocation());
                        break;
                }
                 
                if(!DTaxManagerAbt.running){
                    resp_status="Stop";
                    return resp_status;
                } 
                statusProses=" / Proses ZIP File on Location "+fileSent.getLocation();
                DTaxManagerAbt.statusProses= statusProses;
                
                patchFileUploadZip=CreateFile.zipFile(new File(patchFileUpload),fileSent.getLocation(),fileSent.getsInstansi());
                
            } catch (Exception e) {
                System.out.println(e.getMessage());
                e.printStackTrace();
            }
            
            if(!DTaxManagerAbt.running){
                resp_status="Stop";
                return resp_status;
            }
            statusProses=statusProses+" / Proses Transfer File to BPD Jangan di STOP! ";
            DTaxManagerAbt.statusProses = statusProses;
            
            SOAPMessage soapResponse = soapConnection.call(createSOAPRequest(fileSent, patchFileUploadZip), url);
            soapResponse.writeTo(System.out);

            soapResponse.writeTo(out);
            raw_respon = new String(out.toByteArray());
            System.out.println("SOAP Respon = " + raw_respon);
            
            JSONObject responSoap = new JSONObject(getRespon(out));
            resp_code = responSoap.getString("code");
            resp_status = responSoap.getString("message");
                
            System.out.println("=============================================");
            System.out.println("GET STATUS");
            System.out.println("Respone Code = "+ responSoap.getString("code"));
            System.out.println("status = "+responSoap.getString("message"));
            System.out.println("=============================================");
            
            DTaxManagerAbt.actStatus = resp_code;
            
            if(resp_code.equals("00")){
                 DTaxManagerAbt.statusProses = statusProses+" / Proses pengiriman Berhasil ";
            }else if(resp_code.equals("03")){
                DTaxManagerAbt.statusProses = statusProses+" / Proses pengiriman Gagal ";
            }else if(resp_code.equals("05")){
                DTaxManagerAbt.statusProses = statusProses+" / Format atau nama file tidak cocok ";
            }else if(resp_code.equals("01")){    
                DTaxManagerAbt.statusProses = statusProses+" / Tidak memiliki wewenang akses ";
            }else if(resp_code.equals("06")){    
                DTaxManagerAbt.statusProses = statusProses+" / Tidak diijinkan mengupload data pada jam operasional bank";
            }else{
                DTaxManagerAbt.statusProses = statusProses+" / Proses pengiriman Gagal ";
            }
            
        } catch (Exception ex) {
            ex.printStackTrace();
            DTaxManagerAbt.statusProses = statusProses+" Proses Gagal, Cek Koneksi Jaringan Respon :"+ex.getMessage();
        }
        return resp_status;
    }
    
    public  synchronized  String actionParkir(FileSent fileSent) {
        String resp_status = new String();
        String resp_code = new String();
        String statusProses="";
         String raw_respon="";
         DTaxManagerParkir dTaxManagerParkirx = new DTaxManagerParkir();
        try {
            // TODO code application logic here
            ByteArrayOutputStream out = new ByteArrayOutputStream();
            SOAPConnectionFactory soapConnectionFactory = SOAPConnectionFactory.newInstance();
            SOAPConnection soapConnection = soapConnectionFactory.createConnection();
            final boolean isHttps;
            String url = ""+AppSetting.IP_BANK_BPD;//"http://192.168.201.78:88/index.asmx";
            isHttps = url.toLowerCase().startsWith("https");
            if (isHttps) {
                trustAllCertificates(url);
            }

            String patchFileUpload = "";
            String patchFileUploadZip="";
            
            try {
                switch (AppSetting.TYPE_APP_BACKOFFICE_PARKIR) {
                    
                    case AppSetting.APP_DIMATA:
                        patchFileUpload = CreateFile.sentParkir(fileSent.getLocation());
                        break;
                    default:
                        //patchFileUpload = CreateFile.sentPhr(fileSent.getLocation());
                        break;
                }
                 
                if(!DTaxManagerParkir.running){
                    resp_status="Stop";
                    return resp_status;
                } 
                statusProses=" / Proses ZIP File on Location "+fileSent.getLocation();
                DTaxManagerParkir.statusProses= statusProses;
                
                patchFileUploadZip=CreateFile.zipFile(new File(patchFileUpload),fileSent.getLocation(),fileSent.getsInstansi());
                
            } catch (Exception e) {
                System.out.println(e.getMessage());
                e.printStackTrace();
            }
            
            if(!DTaxManagerParkir.running){
                resp_status="Stop";
                return resp_status;
            }
            statusProses=statusProses+" / Proses Transfer File to BPD Jangan di STOP! ";
            DTaxManagerParkir.statusProses = statusProses;
            
            SOAPMessage soapResponse = soapConnection.call(createSOAPRequest(fileSent, patchFileUploadZip), url);
            soapResponse.writeTo(System.out);

            soapResponse.writeTo(out);
            raw_respon = new String(out.toByteArray());
            System.out.println("SOAP Respon = " + raw_respon);
            
            //edit by 132
            JSONObject responSoap = new JSONObject(getRespon(out));
            resp_code = responSoap.getString("code");
            resp_status = responSoap.getString("message");
                
            System.out.println("=============================================");
            System.out.println("GET STATUS");
            System.out.println("Respone Code = "+ responSoap.getString("code"));
            System.out.println("status = "+responSoap.getString("message"));
            System.out.println("=============================================");
            
            DTaxManagerParkir.actStatus = resp_code;
            
            if(resp_code.equals("00")){
                 DTaxManagerParkir.statusProses = statusProses+" / Proses pengiriman Berhasil ";
            }else if(resp_code.equals("03")){
                DTaxManagerParkir.statusProses = statusProses+" / Proses pengiriman Gagal ";
            }else if(resp_code.equals("05")){
                DTaxManagerParkir.statusProses = statusProses+" / Format atau nama file tidak cocok ";
            }else if(resp_code.equals("01")){    
                DTaxManagerParkir.statusProses = statusProses+" / Tidak memiliki wewenang akses ";
            }else if(resp_code.equals("06")){    
                DTaxManagerParkir.statusProses = statusProses+" / Tidak diijinkan mengupload data pada jam operasional bank";
            }else{
                DTaxManagerParkir.statusProses = statusProses+" / Proses pengiriman Gagal ";
            }
            
        } catch (Exception ex) {
            ex.printStackTrace();
            DTaxManagerParkir.statusProses = statusProses+" Proses Gagal, Cek Koneksi Jaringan Respon :"+ex.getMessage();
        }
        return resp_status;
    }
    //add 220120 2017132
    public  synchronized  String actionReklame(FileSent fileSent) {
        String resp_status = new String();
        String resp_code = new String();
        String statusProses="";
         String raw_respon="";
         DTaxManagerReklame dTaxManagerReklamex = new DTaxManagerReklame();
        try {
            // TODO code application logic here
            ByteArrayOutputStream out = new ByteArrayOutputStream();
            SOAPConnectionFactory soapConnectionFactory = SOAPConnectionFactory.newInstance();
            SOAPConnection soapConnection = soapConnectionFactory.createConnection();
            final boolean isHttps;
            String url = ""+AppSetting.IP_BANK_BPD;//"http://192.168.201.78:88/index.asmx";
            isHttps = url.toLowerCase().startsWith("https");
            if (isHttps) {
                trustAllCertificates(url);
            }

            String patchFileUpload = "";
            String patchFileUploadZip="";
            
            try {
                switch (AppSetting.TYPE_APP_BACKOFFICE_REKLAME) {
                    
                    case AppSetting.APP_DIMATA:
                        patchFileUpload = CreateFile.sentReklame(fileSent.getLocation());
                        break;
                    default:
                        //patchFileUpload = CreateFile.sentPhr(fileSent.getLocation());
                        break;
                }
                 
                if(!DTaxManagerReklame.running){
                    resp_status="Stop";
                    return resp_status;
                } 
                statusProses=" / Proses ZIP File on Location "+fileSent.getLocation();
                DTaxManagerReklame.statusProses= statusProses;
                
                patchFileUploadZip=CreateFile.zipFile(new File(patchFileUpload),fileSent.getLocation(),fileSent.getsInstansi());
                
            } catch (Exception e) {
                System.out.println(e.getMessage());
                e.printStackTrace();
            }
            
            if(!DTaxManagerReklame.running){
                resp_status="Stop";
                return resp_status;
            }
            statusProses=statusProses+" / Proses Transfer File to BPD Jangan di STOP! ";
            DTaxManagerReklame.statusProses = statusProses;
            
            SOAPMessage soapResponse = soapConnection.call(createSOAPRequest(fileSent, patchFileUploadZip), url);
            soapResponse.writeTo(System.out);

            soapResponse.writeTo(out);
            raw_respon = new String(out.toByteArray());
            System.out.println("SOAP Respon = " + raw_respon);
            
            JSONObject responSoap = new JSONObject(getRespon(out));
            resp_code = responSoap.getString("code");
            resp_status = responSoap.getString("message");
                
            System.out.println("=============================================");
            System.out.println("GET STATUS");
            System.out.println("Respone Code = "+ responSoap.getString("code"));
            System.out.println("status = "+responSoap.getString("message"));
            System.out.println("=============================================");
            
            DTaxManagerAbt.actStatus = resp_code;
            
            if(resp_code.equals("00")){
                 DTaxManagerReklame.statusProses = statusProses+" / Proses pengiriman Berhasil ";
            }else if(resp_code.equals("03")){
                DTaxManagerReklame.statusProses = statusProses+" / Proses pengiriman Gagal ";
            }else if(resp_code.equals("05")){
                DTaxManagerReklame.statusProses = statusProses+" / Format atau nama file tidak cocok ";
            }else if(resp_code.equals("01")){    
                DTaxManagerReklame.statusProses = statusProses+" / Tidak memiliki wewenang akses ";
            }else if(resp_code.equals("06")){    
                DTaxManagerReklame.statusProses = statusProses+" / Tidak diijinkan mengupload data pada jam operasional bank";
            }else{
                DTaxManagerReklame.statusProses = statusProses+" / Proses pengiriman Gagal ";
            }
            
        } catch (Exception ex) {
            ex.printStackTrace();
            DTaxManagerReklame.statusProses = statusProses+" Proses Gagal, Cek Koneksi Jaringan Respon :"+ex.getMessage();
        }
        return resp_status;
    }
    
    public  synchronized  String actionJalan(FileSent fileSent) {
        String resp_status = new String();
        String resp_code = new String();
        String statusProses="";
         String raw_respon="";
         DTaxManagerJalan dTaxManagerJalanx = new DTaxManagerJalan();
        try {
            // TODO code application logic here
            ByteArrayOutputStream out = new ByteArrayOutputStream();
            SOAPConnectionFactory soapConnectionFactory = SOAPConnectionFactory.newInstance();
            SOAPConnection soapConnection = soapConnectionFactory.createConnection();
            final boolean isHttps;
            String url = ""+AppSetting.IP_BANK_BPD;//"http://192.168.201.78:88/index.asmx";
            isHttps = url.toLowerCase().startsWith("https");
            if (isHttps) {
                trustAllCertificates(url);
            }

            String patchFileUpload = "";
            String patchFileUploadZip="";
            
            try {
                switch (AppSetting.TYPE_APP_BACKOFFICE_JALAN) {
                    
                    case AppSetting.APP_OPEN_PHR:
                        patchFileUpload = CreateFile.sentPhrOpenPhr(fileSent.getLocation());
                        break;
                    case AppSetting.APP_PHRH:
                        patchFileUpload = CreateFile.sentPhrPhrH(fileSent.getLocation());
                        break;
                    default:
                        patchFileUpload = CreateFile.sentJalan(fileSent.getLocation());
                        break;
                }
                 
                if(!DTaxManagerJalan.running){
                    resp_status="Stop";
                    return resp_status;
                } 
                statusProses=" / Proses ZIP File on Location "+fileSent.getLocation();
                DTaxManagerJalan.statusProses= statusProses;
                
                patchFileUploadZip=CreateFile.zipFile(new File(patchFileUpload),fileSent.getLocation(),fileSent.getsInstansi());
                
            } catch (Exception e) {
                System.out.println(e.getMessage());
                e.printStackTrace();
            }
            
            if(!DTaxManagerJalan.running){
                resp_status="Stop";
                return resp_status;
            }
            statusProses=statusProses+" / Proses Transfer File to BPD Jangan di STOP! ";
            DTaxManagerJalan.statusProses = statusProses;
            
            SOAPMessage soapResponse = soapConnection.call(createSOAPRequest(fileSent, patchFileUploadZip), url);
            soapResponse.writeTo(System.out);

            soapResponse.writeTo(out);
            raw_respon = new String(out.toByteArray());
            System.out.println("SOAP Respon = " + raw_respon);
            JSONObject responSoap = new JSONObject(getRespon(out));
            resp_code = responSoap.getString("code");
            resp_status = responSoap.getString("message");
                
            System.out.println("=============================================");
            System.out.println("GET STATUS");
            System.out.println("Respone Code = "+ responSoap.getString("code"));
            System.out.println("status = "+responSoap.getString("message"));
            System.out.println("=============================================");
            
            DTaxManagerAbt.actStatus = resp_code;
            
            if(resp_code.equals("00")){
                 DTaxManagerJalan.statusProses = statusProses+" / Proses pengiriman Berhasil ";
            }else if(resp_code.equals("03")){
                DTaxManagerJalan.statusProses = statusProses+" / Proses pengiriman Gagal ";
            }else if(resp_code.equals("05")){
                DTaxManagerJalan.statusProses = statusProses+" / Format atau nama file tidak cocok ";
            }else if(resp_code.equals("01")){    
                DTaxManagerJalan.statusProses = statusProses+" / Tidak memiliki wewenang akses ";
            }else if(resp_code.equals("06")){    
                DTaxManagerJalan.statusProses = statusProses+" / Tidak diijinkan mengupload data pada jam operasional bank";
            }else{
                DTaxManagerJalan.statusProses = statusProses+" / Proses pengiriman Gagal ";
            }
            
        } catch (Exception ex) {
            ex.printStackTrace();
            DTaxManagerJalan.statusProses = statusProses+" Proses Gagal, Cek Koneksi Jaringan Respon :"+ex.getMessage();
        }
        return resp_status;
    }
	
	public String actionBPHTB(FileSent fileSent) {
        String resp_status = new String();
        String resp_code = new String();
        DTaxManagerBphtb dTaxManagerBphtbx = new DTaxManagerBphtb();
		String statusProses="";
        try {
            // TODO code application logic here
            ByteArrayOutputStream out = new ByteArrayOutputStream();
            SOAPConnectionFactory soapConnectionFactory = SOAPConnectionFactory.newInstance();
            SOAPConnection soapConnection = soapConnectionFactory.createConnection();
            String url = AppSetting.IP_BANK_BPD;//"http://192.168.201.78:88/index.asmx";
            String patchFileUpload = "";
            String patchFileUploadZip = "";
            
            try {
                CreateFile sent = new CreateFile();
                //cek type nya
                if(AppSetting.TYPE_APP_BACKOFFICE == AppSetting.APP_IPROTAX){
                     patchFileUpload = sent.sentBphtbIprotax(fileSent);
                }else{
                    patchFileUpload = sent.sentPbb(fileSent);
                }
                
                if(!DTaxManagerBphtb.running){
                    resp_status="Stop";
                    return resp_status;
                }
                
                statusProses=" / Proses ZIP File on Location "+fileSent.getLocation();
                
                DTaxManagerBphtb.statusProses = statusProses;
				
				patchFileUploadZip=sent.zipFile(new File(patchFileUpload),fileSent.getLocation(),fileSent.getsInstansi());
				
				
            } catch (Exception e) {
                System.out.println(e.getMessage());
                e.printStackTrace();
            }
            
//            stop dlu, uji coba create data saja
            if(!DTaxManagerBphtb.running){
                resp_status="Stop";
                return resp_status;
            } 
            
            DTaxManagerBphtb.statusProses = statusProses+ "<br>"+" / Proses Transfer File to BPD Jangan di STOP! ";
            
            SOAPMessage soapResponse = soapConnection.call(createSOAPRequest(fileSent, patchFileUploadZip), url);
            soapResponse.writeTo(System.out);

            soapResponse.writeTo(out);
            String raw_respon = new String(out.toByteArray());
            System.out.println("SOAP Respon = " + raw_respon);
            resp_code = StringUtils.substringBetween(raw_respon, "<code>", "</code>");
            resp_status = StringUtils.substringBetween(raw_respon, "<message>", "</message>");
            System.out.println("=============================================");
            System.out.println("GET STATUS");
            System.out.println("Respone Code = " + resp_code);
            System.out.println("Berhasil  " + resp_status);
            System.out.println("=============================================");
			DTaxManagerPbb.resStatus = resp_code;
			
			if(resp_code.equals("00")){
                 DTaxManagerBphtb.statusProses = statusProses+" / Proses pengiriman Berhasil ";
				}else if(resp_code.equals("03")){
					DTaxManagerBphtb.statusProses = statusProses+" / Proses pengiriman Gagal ";
				}else if(resp_code.equals("05")){
					DTaxManagerBphtb.statusProses = statusProses+" / Format atau nama file tidak cocok ";
				}else if(resp_code.equals("01")){    
					DTaxManagerBphtb.statusProses = statusProses+" / Tidak memiliki wewenang akses ";
				}else if(resp_code.equals("06")){    
					DTaxManagerBphtb.statusProses = statusProses+" / Tidak diijinkan mengupload data pada jam operasional bank";
				}else{
					DTaxManagerBphtb.statusProses = statusProses+" / Proses pengiriman Gagal ";
				}
                DTaxManagerBphtb.resStatus = resp_code;

        } catch (Exception ex) {
            ex.printStackTrace();
            DTaxManagerBphtb.statusProses = statusProses + "<br>"+ "Gagal Kirim";
        }
        return resp_status;
    }

    public static SOAPMessage createSOAPRequest(FileSent fileSent, String lokasi) throws Exception {

        MessageFactory messageFactory = MessageFactory.newInstance();
        SOAPMessage soapMessage = messageFactory.createMessage();
        SOAPPart soapPart = soapMessage.getSOAPPart();

        String serverURI = "urn:uploadBulk";
        System.out.println(" --------------------------------------- ");
        System.out.println(" LOKASI PATH "+lokasi);
        // SOAP Envelope
        SOAPEnvelope envelope = soapPart.getEnvelope();
        envelope.addNamespaceDeclaration("urn", serverURI);
        // SOAP Body
        // SOAP Body
        SOAPBody soapBody = envelope.getBody();
        SOAPBodyElement soapBodyElem = soapBody.addBodyElement(envelope.createName("ws_upload_bulk", "urn", ""));
        SOAPElement soapBodyElem1 = soapBodyElem.addChildElement("username").addTextNode("" + fileSent.getsUser());
        SOAPElement soapBodyElem2 = soapBodyElem.addChildElement("password").addTextNode("" + fileSent.getsPassword());
        SOAPElement soapBodyElem3 = soapBodyElem.addChildElement("instansi").addTextNode("" + fileSent.getsInstansi());
        
        File file = new File(lokasi);
        //byte[] imageBytes = new byte[(int) file.length()];
        //String test = "realhowto";
        //byte[] bFile = new byte[(int) file.length()];
        //String file = readFile(lokasi);
        //String file = readFile(lokasi);
        String res1 = Base64.encodeFromFile(lokasi);
        //SOAPElement soapBodyElem4 =soapBodyElem.addChildElement("Data", "example").addAttribute(new QName("EncodingType"), "http://docs.oasis-open.org/wss/2004/01/oasis-200401-wss-soap-message-security-1.0#Base64Binary");
        SOAPElement soapBodyElem4 = soapBodyElem.addChildElement("decodecontent").addTextNode(res1);
        
        
        SOAPElement soapBodyElem5 = soapBodyElem.addChildElement("namafile").addTextNode("" + fileSent.getFileName());

        MimeHeaders headers = soapMessage.getMimeHeaders();
        headers.addHeader("SOAPAction", serverURI + "upload_file");

        soapMessage.saveChanges();

        /* Print the request message */
        System.out.print("n/Request SOAP Message: n/");
        soapMessage.writeTo(System.out);
        System.out.println();

        return soapMessage;
    }
     private static String hexEncode(String in) {
        StringBuilder sb = new StringBuilder("");
        for (int i = 0; i < (in.length() - 2) + 1; i = i + 2) {
            int c = Integer.parseInt(in.substring(i, i + 2), 16);
            char chr = (char) c;
            sb.append(chr);
        }
        return sb.toString();
    }
    
    private static byte[] loadFile(File file) throws IOException {
        InputStream is = new FileInputStream(file);
        long length = file.length();
        if (length > Integer.MAX_VALUE) {
// File is too large
        }
        byte[] bytes = new byte[(int) length];
        int offset = 0;
        int numRead = 0;
        while (offset < bytes.length
                && (numRead = is.read(bytes, offset, bytes.length - offset)) >= 0) {
            offset += numRead;
        }

        if (offset < bytes.length) {
            throw new IOException("Could not completely read file " + file.getName());
        }

        is.close();
        return bytes;
    }
    
   private static String readFile(String fileName) throws IOException {
        BufferedReader br = new BufferedReader(new FileReader(fileName));
        try {
            StringBuilder sb = new StringBuilder();
            String line = br.readLine();

            while (line != null) {
                sb.append(line);
                sb.append("\n");
                line = br.readLine();
            }
            return sb.toString();
        } finally {
            br.close();
        }
    }
   
       //add 210120 20171321
    public String getRespon(ByteArrayOutputStream out){
        String jsonString = null;
        String raw_respon = new String(out.toByteArray());
        System.out.println("SOAP Response = " + raw_respon);

        //OLAH RESPON (AMBIL YG PENTING SAJA)
        jsonString = StringUtils.substringBetween(raw_respon, "<return xsi:type=\"xsd:string\">", "</return>");
        jsonString = jsonString.replaceAll("&quot;", "\"");
        System.out.println("Clean Response = " + jsonString);
        return jsonString;
    }
    
    //add 2101020 2017132
    public void trustAllCertificates(String url) throws Exception {
        HttpsURLConnection httpsConnection;
        SSLContext sslContext = SSLContext.getInstance("SSL");
        //FORCE SUPAYA DI ANGGAP SECURE
        TrustManager[] trustAll = new TrustManager[]{new TrustAllCertificates()};
        sslContext.init(null, trustAll, new java.security.SecureRandom());
        // Set trust all certificates context to HttpsURLConnection
        HttpsURLConnection.setDefaultSSLSocketFactory(sslContext.getSocketFactory());
        // Open HTTPS connection
        URL url1 = new URL(url);
        httpsConnection = (HttpsURLConnection) url1.openConnection();
        // Trust all hosts
        httpsConnection.setHostnameVerifier(new TrustAllHosts());
        // Connect
        httpsConnection.connect();
    }
}
