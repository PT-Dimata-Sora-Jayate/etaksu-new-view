/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package com.dimata.webclient;
import com.dimata.dtaxintegration.entity.tagihan.TagihanDelete;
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
import org.json.JSONObject;
/**
 *
 * @author dimata005
 */
public class EchoTagihanDeleteById {
    
//            public static void main(String[] args) {
//
//        String resp_status = new String();
//        String resp_code = new String();
//        try {
//            // TODO code application logic here
//            ByteArrayOutputStream out = new ByteArrayOutputStream();
//            SOAPConnectionFactory soapConnectionFactory = SOAPConnectionFactory.newInstance();
//            SOAPConnection soapConnection = soapConnectionFactory.createConnection();
//            String url = AppSetting.IP_BANK_BPD;//"http://192.168.201.78:88/index.asmx";
//            TagihanDelete tagihanDeleteInstansi = new TagihanDelete();
//            tagihanDeleteInstansi.setsUser(AppSetting.USERNAME_PBB);
//            tagihanDeleteInstansi.setsPassword(AppSetting.PWD_PBB);
//            tagihanDeleteInstansi.setsInstansi(AppSetting.INSTANSI_PBB);
//            tagihanDeleteInstansi.setsNoId("0");
//            SOAPMessage soapResponse = soapConnection.call(createSOAPRequest(tagihanDeleteInstansi), url);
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
//
//        } catch (Exception ex) {
//
//            ex.printStackTrace();
//
//          }
//      }
    private static String logErorDeteleDataTagihan="";

    /**
     * @return the logErorDeteleDataTagihan
     */
    public static String getLogErorDeteleDataTagihan() {
        return logErorDeteleDataTagihan;
    }

    /**
     * @param aLogErorDeteleDataTagihan the logErorDeteleDataTagihan to set
     */
    public static void setLogErorDeteleDataTagihan(String aLogErorDeteleDataTagihan) {
        logErorDeteleDataTagihan = aLogErorDeteleDataTagihan;
    }
    
    public synchronized String action(TagihanDelete tagihanDeleteInstansi){
        java.lang.System.setProperty("https.protocols", "TLSv1,TLSv1.1,TLSv1.2");
        String resp_code = new String();
        String resp_message = new String();
        setLogErorDeteleDataTagihan("");
         String raw_respon ="";
        try {
            // TODO code application logic here
            ByteArrayOutputStream out = new ByteArrayOutputStream();
            SOAPConnectionFactory soapConnectionFactory = SOAPConnectionFactory.newInstance();
            SOAPConnection soapConnection = soapConnectionFactory.createConnection();
            final boolean isHttps;
            String url = ""+AppSetting.IP_BANK_BPD;//"http://192.168.201.78:88/index.asmx";
            isHttps = url.toLowerCase().startsWith("https");
//            if (isHttps) {
//                trustAllCertificates(url);
//            }
            SOAPMessage soapResponse = soapConnection.call(createSOAPRequest(tagihanDeleteInstansi), url);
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
            resp_code =  responSoap.getString("code");
            if(resp_code.equals("00")){
                setLogErorDeteleDataTagihan("Data Berhasil di Hapus");
            }else{
                setLogErorDeteleDataTagihan("Data Gagal di Hapus");
            }
            
        } catch (Exception ex) {
            ex.printStackTrace();
            setLogErorDeteleDataTagihan("<div style=\"background-color: red;color:white;height:20px\">Data Gagal di Hapus, Eror "+ex+" Respon : "+raw_respon+"</div>");
        }
        return resp_code;
    }

    public static SOAPMessage createSOAPRequest(TagihanDelete tagihanDeleteInstansi) throws Exception {

        MessageFactory messageFactory = MessageFactory.newInstance();
        SOAPMessage soapMessage = messageFactory.createMessage();
        SOAPPart soapPart = soapMessage.getSOAPPart();

        String serverURI = "urn:tagihanDeleteById";
        // SOAP Envelope
        SOAPEnvelope envelope = soapPart.getEnvelope();
        envelope.addNamespaceDeclaration("urn", serverURI);

        // SOAP Body
        SOAPBody soapBody = envelope.getBody();
        SOAPBodyElement soapBodyElem = soapBody.addBodyElement(envelope.createName("ws_tagihan_delete_by_id", "urn", ""));
        soapBodyElem.addChildElement("username").addTextNode(""+tagihanDeleteInstansi.getsUser());
        soapBodyElem.addChildElement("password").addTextNode(""+tagihanDeleteInstansi.getsPassword());
        soapBodyElem.addChildElement("instansi").addTextNode(""+tagihanDeleteInstansi.getsInstansi());
        soapBodyElem.addChildElement("noid").addTextNode(""+tagihanDeleteInstansi.getsNoId());

        MimeHeaders headers = soapMessage.getMimeHeaders();
        headers.addHeader("SOAPAction", serverURI  + "tagihan_delete_by_id");

        soapMessage.saveChanges();

        /* Print the request message */
        System.out.print("n/Request SOAP Message: n/");
        soapMessage.writeTo(System.out);
        System.out.println();

        return soapMessage;
    }
    
    //add 211020 20171321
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
