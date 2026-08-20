/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package com.dimata.webclient;

/**
 *
 * @author dimata005
 */

import java.io.ByteArrayOutputStream;
import java.net.URL;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.net.ssl.TrustManager;
import javax.xml.soap.MessageFactory;
import javax.xml.soap.MimeHeaders;
import javax.xml.soap.SOAPBody;
import javax.xml.soap.SOAPBodyElement;
import javax.xml.soap.SOAPConnection;
import javax.xml.soap.SOAPConnectionFactory;
import javax.xml.soap.SOAPElement;
import javax.xml.soap.SOAPEnvelope;
import javax.xml.soap.SOAPMessage;
import javax.xml.soap.SOAPPart;
import org.apache.commons.lang.StringUtils;
import org.json.JSONArray;
import org.json.JSONObject;
/**
 *
 * @author Goes
 */
public class EchoTest {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        java.lang.System.setProperty("https.protocols", "TLSv1,TLSv1.1,TLSv1.2");
        String resp_status = new String();
        String resp_code = new String();
        try {
            
              String Str = new String("1.0113.04.01");

              System.out.print("Return Value :" );
              System.out.println(Str.substring(10) );

              System.out.print("Return Value :" );
              //System.out.println(Str.substring(10, 15) );
              
              System.out.print("Return Value :" );
              System.out.println(Str.substring(0,2) );
            
//            // TODO code application logic here
//            ByteArrayOutputStream out = new ByteArrayOutputStream();
//            SOAPConnectionFactory soapConnectionFactory = SOAPConnectionFactory.newInstance();
//            SOAPConnection soapConnection = soapConnectionFactory.createConnection();
//            String url = AppSetting.IP_BANK_BPD;//"http://192.168.201.78:88/index.asmx";
//            SOAPMessage soapResponse = soapConnection.call(createSOAPRequest(), url);
//            soapResponse.writeTo(System.out);
//
//            soapResponse.writeTo(out);
//            String raw_respon = new String(out.toByteArray());
//            System.out.println("SOAP Respon = "+raw_respon);
//            resp_code = StringUtils.substringBetween(raw_respon,"<code>","</code>");
//
//            System.out.println("=============================================");
//            System.out.println("GET STATUS");
//            System.out.println("Respone Code = "+ resp_code);
//            System.out.println("status = "+ resp_status);
//            System.out.println("=============================================");

        } catch (Exception ex) {

            ex.printStackTrace();

          }
      }
    
      public String action(){
            String resp_status = new String();
            String raw_respon ="";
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
                SOAPMessage soapResponse = soapConnection.call(createSOAPRequest(), url);
                soapResponse.writeTo(System.out);

                soapResponse.writeTo(out);
                raw_respon = new String(out.toByteArray());
                System.out.println("SOAP Respon = "+raw_respon);
                JSONObject responSoap = new JSONObject(getRespon(out));
                
                System.out.println("=============================================");
                System.out.println("GET STATUS");
                System.out.println("Respone Code = "+ responSoap.getString("code"));
                System.out.println("status = "+responSoap.getString("message"));
                System.out.println("=============================================");
                if(responSoap.getString("code").equals("00")){
                    raw_respon="TERHUBUNG DENGAN BAIK";
                } else if(responSoap.getString("code").equals("01")){    
                    raw_respon="GAGAL";  
                }else{
                    raw_respon="Tidak memiliki wewenang akses";    
                }
              } catch (Exception ex) {
                raw_respon =" TIDAK TER KONEKSI DENGAN PAYMENT POINT BANK BPD BALI "+ex.getMessage();
                ex.printStackTrace();
              }
              return raw_respon;
      } 
    public String chekKoneksiKeBank(){
            java.lang.System.setProperty("https.protocols", "TLSv1,TLSv1.1,TLSv1.2");
            String resp_status = new String();
            String raw_respon ="";
            try {
                // TODO code application logic here
                ByteArrayOutputStream out = new ByteArrayOutputStream();
                SOAPConnectionFactory soapConnectionFactory = SOAPConnectionFactory.newInstance();
                SOAPConnection soapConnection = soapConnectionFactory.createConnection();
                final boolean isHttps;
                String url = ""+AppSetting.IP_BANK_BPD;//"http://192.168.201.78:88/index.asmx";
                isHttps = url.toLowerCase().startsWith("https");
//                if (isHttps) {
//                    trustAllCertificates(url);
//                }
                SOAPMessage soapResponse = soapConnection.call(createSOAPRequest(), url);
                soapResponse.writeTo(System.out);

                soapResponse.writeTo(out);
                System.out.println("SOAP Respon = "+raw_respon);
                JSONObject responSoap = new JSONObject(getRespon(out));
                raw_respon = responSoap.getString("code");
                
                System.out.println("=============================================");
                System.out.println("GET STATUS");
                System.out.println("Respone Code = "+ responSoap.getString("code"));
                System.out.println("status = "+responSoap.getString("message"));
                System.out.println("=============================================");
              } catch (Exception ex) {
                raw_respon ="01";
                ex.printStackTrace();
              }
              return raw_respon;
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
    
    
     public static SOAPMessage createSOAPRequest() throws Exception {

//        MessageFactory messageFactory = MessageFactory.newInstance();
//        SOAPMessage soapMessage = messageFactory.createMessage();
//        SOAPPart soapPart = soapMessage.getSOAPPart();
//
//        String serverURI = "urn:echotest";//"http://tempuri.org/";
//
//        // SOAP Envelope
//        SOAPEnvelope envelope = soapPart.getEnvelope();
//        envelope.addNamespaceDeclaration("urn",serverURI);
//
//        // SOAP Body
//        SOAPBody soapBody = envelope.getBody();
//        SOAPElement soapBodyElem = soapBody.addChildElement(envelope.createName(""+AppSetting.TES_CONNECT, "urn", ""));
//        soapBodyElem.addChildElement("username").addTextNode(""+AppSetting.USERNAME_PHR);
//        soapBodyElem.addChildElement("password").addTextNode(""+AppSetting.PWD_PHR);
//
//        MimeHeaders headers = soapMessage.getMimeHeaders();
//        headers.addHeader("SOAPAction", serverURI  + "" + AppSetting.TES_CONNECT);
//
//        soapMessage.saveChanges();
//
//        /* Print the request message */
//        System.out.print("n/Request SOAP Message: n/");
//        soapMessage.writeTo(System.out);
//        System.out.println();

        MessageFactory messageFactory = MessageFactory.newInstance();
        SOAPMessage soapMessage = messageFactory.createMessage();
        SOAPPart soapPart = soapMessage.getSOAPPart();

        String serverURI = "urn:echoTest";
        // SOAP Envelope
        SOAPEnvelope envelope = soapPart.getEnvelope();
        envelope.addNamespaceDeclaration("urn", serverURI);

        // SOAP Body
        SOAPBody soapBody = envelope.getBody();
        SOAPBodyElement element = soapBody.addBodyElement(envelope.createName("ws_echo_test", "urn", ""));
        element.addChildElement("username").addTextNode(AppSetting.USERNAME_ECHO);
        element.addChildElement("password").addTextNode(AppSetting.PWD_ECHO);

        soapMessage.saveChanges();
        return soapMessage;
    }

}
