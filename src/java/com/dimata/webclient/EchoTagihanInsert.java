/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package com.dimata.webclient;

import com.dimata.dtaxintegration.entity.tagihan.TagihanInsert;
import static com.dimata.dtaxintegration.session.DTaxIntegrationMonitor.setLogErorPosting;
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
public class EchoTagihanInsert {


//    public static void main(String[] args) {
//        String resp_status = new String();
//        String resp_code = new String();
//        TagihanInsert tagihanInsert = new TagihanInsert();
//        try {
//            // TODO code application logic here
//            ByteArrayOutputStream out = new ByteArrayOutputStream();
//            SOAPConnectionFactory soapConnectionFactory = SOAPConnectionFactory.newInstance();
//            SOAPConnection soapConnection = soapConnectionFactory.createConnection();
//            String url = AppSetting.IP_BANK_BPD;//"http://192.168.201.78:88/index.asmx";
//            
//            tagihanInsert.setsUser("PHR_GIANYAR");//1
//            tagihanInsert.setSPassword("123456");//2
//            tagihanInsert.setSNoId("19891229001");//3
//            tagihanInsert.setSNama("Putu A");//4
//            tagihanInsert.setJumTagihan(Double.valueOf("100000"));//5
//            tagihanInsert.setSInstansi("PHR_GIANYAR");//6
//            tagihanInsert.setSKet_1("");//ALAMAT//7
//            tagihanInsert.setSKet_2("");//BULAN//8
//            tagihanInsert.setSKet_3("");//TAHUN//9
//            tagihanInsert.setSKet_4("");//POKOK//10
//            tagihanInsert.setSKet_5("");//11
//            tagihanInsert.setSKet_6("");//12
//            tagihanInsert.setSKet_7("");//13
//            tagihanInsert.setSKet_8("");//14
//            tagihanInsert.setSKet_9("");
//            tagihanInsert.setSKet_10("");
//            tagihanInsert.setSKet_11("");
//            tagihanInsert.setSKet_12("");
//            tagihanInsert.setSKet_13("");
//            SOAPMessage soapResponse = soapConnection.call(createSOAPRequest(tagihanInsert), url);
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
//            ex.printStackTrace();
//        }
//    }

    /**
     * upload tagihan ke bank
     * @param tagihanInsert
     * @return 
     */
    public synchronized String action(TagihanInsert tagihanInsert){
        String resp_code = new String();
        String resp_message = new String();
        try {
            // TODO code application logic here
            ByteArrayOutputStream out = new ByteArrayOutputStream();
            SOAPConnectionFactory soapConnectionFactory = SOAPConnectionFactory.newInstance();
            SOAPConnection soapConnection = soapConnectionFactory.createConnection();
            final boolean isHttps;
            String url = AppSetting.IP_BANK_BPD;//"http://192.168.201.78:88/index.asmx";
            isHttps = url.toLowerCase().startsWith("https");
//            if (isHttps) {
//                trustAllCertificates(url);
//            }
            SOAPMessage soapResponse = soapConnection.call(createSOAPRequest(tagihanInsert), url);
            soapResponse.writeTo(System.out);

            soapResponse.writeTo(out);
            String raw_respon = new String(out.toByteArray());
            System.out.println("SOAP Respon = "+raw_respon);
            JSONObject responSoap = new JSONObject(getRespon(out));
            resp_code = responSoap.getString("code");
            resp_message = responSoap.getString("message");
            System.out.println("=============================================");
            System.out.println("GET STATUS");
            System.out.println("Respone Code = "+ responSoap.getString("code"));
            System.out.println("status = "+responSoap.getString("message"));
            System.out.println("=============================================");

        } catch (Exception ex) {
            ex.printStackTrace();
            setLogErorPosting("<div style=\"background-color: red;color:white;height:20px\">"+" Posting Data Pajak : "+" Gagal Cek Koneksi "+resp_code +" Message : "+ex.getMessage()+"</div>");
        }
        return resp_code;
    }
    
    //add 20171321 210120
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
    
    /**
     * mengkoneksi pada isis bank dan melakukan upload tagihan
     * @param tagihanInsert
     * @return
     * @throws Exception 
     */
    public static SOAPMessage createSOAPRequest(TagihanInsert tagihanInsert) throws Exception {

        MessageFactory messageFactory = MessageFactory.newInstance();
        SOAPMessage soapMessage = messageFactory.createMessage();
        SOAPPart soapPart = soapMessage.getSOAPPart();

         String serverURI = "urn:tagihanInsert";
        // SOAP Envelope
        SOAPEnvelope envelope = soapPart.getEnvelope();
        envelope.addNamespaceDeclaration("urn", serverURI);

        // SOAP Body
        SOAPBody soapBody = envelope.getBody();
        SOAPBodyElement element = soapBody.addBodyElement(envelope.createName("ws_tagihan_insert", "urn", ""));
        element.addChildElement("username").addTextNode("" + tagihanInsert.getsUser());
        element.addChildElement("password").addTextNode("" + tagihanInsert.getSPassword());
        element.addChildElement("noid").addTextNode("" + tagihanInsert.getSNoId());
        element.addChildElement("nama").addTextNode("" + tagihanInsert.getSNama());
        element.addChildElement("tagihan").addTextNode("" + tagihanInsert.getJumTagihan());
        element.addChildElement("instansi").addTextNode("" + tagihanInsert.getSInstansi());
        element.addChildElement("ket_1_val").addTextNode("" + tagihanInsert.getSKet_1());
        element.addChildElement("ket_2_val").addTextNode("" + tagihanInsert.getSKet_2());
        element.addChildElement("ket_3_val").addTextNode("" + tagihanInsert.getSKet_3());
        element.addChildElement("ket_4_val").addTextNode("" + tagihanInsert.getSKet_4());
        element.addChildElement("ket_5_val").addTextNode("" + tagihanInsert.getSKet_5());
        element.addChildElement("ket_6_val").addTextNode("" + tagihanInsert.getSKet_6());
        element.addChildElement("ket_7_val").addTextNode("" + tagihanInsert.getSKet_7());
        element.addChildElement("ket_8_val").addTextNode("" + tagihanInsert.getSKet_8());
        element.addChildElement("ket_9_val").addTextNode("" + tagihanInsert.getSKet_9());
        element.addChildElement("ket_10_val").addTextNode("" + tagihanInsert.getSKet_10());
        element.addChildElement("ket_11_val").addTextNode("" + tagihanInsert.getSKet_11());
        element.addChildElement("ket_12_val").addTextNode("" + tagihanInsert.getSKet_12());
        element.addChildElement("ket_13_val").addTextNode("" + tagihanInsert.getSKet_13());
        element.addChildElement("ket_14_val").addTextNode("" + tagihanInsert.getSKet_14());
        element.addChildElement("ket_15_val").addTextNode("" + tagihanInsert.getSKet_15());
        element.addChildElement("ket_16_val").addTextNode("" + tagihanInsert.getSKet_16());
        element.addChildElement("ket_17_val").addTextNode("" + tagihanInsert.getSKet_17());
        element.addChildElement("ket_18_val").addTextNode("" + tagihanInsert.getSKet_18());
        element.addChildElement("ket_19_val").addTextNode("" + tagihanInsert.getSKet_19());
        element.addChildElement("ket_20_val").addTextNode("" + tagihanInsert.getSKet_20());
        element.addChildElement("ket_21_val").addTextNode("" + tagihanInsert.getSKet_21());
        element.addChildElement("ket_22_val").addTextNode("" + tagihanInsert.getSKet_22());
        element.addChildElement("ket_23_val").addTextNode("" + tagihanInsert.getSKet_23());
        element.addChildElement("ket_24_val").addTextNode("" + tagihanInsert.getSKet_24());
        element.addChildElement("ket_25_val").addTextNode("" + tagihanInsert.getSKet_25());

        MimeHeaders headers = soapMessage.getMimeHeaders();
        headers.addHeader("SOAPAction", serverURI  + "tagihan_insert");

        soapMessage.saveChanges();

        /* Print the request message */
        System.out.print("n/Request SOAP Message: n/");
        soapMessage.writeTo(System.out);
        System.out.println();

        return soapMessage;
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
