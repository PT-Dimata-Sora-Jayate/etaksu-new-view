/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com;

import com.dimata.dtaxintegration.entity.inquery.Payment;
import com.dimata.dtaxintegration.entity.laporan.LaporanPayment;
import com.dimata.util.Command;
import com.dimata.webclient.AppSetting;
import static com.dimata.webclient.EchoLaporanPaymentDetail.createSOAPRequest;
import java.io.ByteArrayOutputStream;
import java.io.*;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Vector;
import javax.xml.soap.MessageFactory;
import javax.xml.soap.MimeHeaders;
import javax.xml.soap.SOAPBody;
import javax.xml.soap.SOAPConnection;
import javax.xml.soap.SOAPConnectionFactory;
import javax.xml.soap.SOAPElement;
import javax.xml.soap.SOAPEnvelope;
import javax.xml.soap.SOAPMessage;
import javax.xml.soap.SOAPPart;
import javax.xml.transform.Source;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMResult;
import org.apache.commons.lang.StringUtils;
import org.json.JSONArray;
import org.json.JSONObject;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

/**
 *
 * @author Asus
 */
public class api {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        try {
                URL obj = new URL("http://localhost:8081/pdam/serviceViewSptpd");
                Map<String,Object> params = new LinkedHashMap<>();
                params.put("dataType", "1001");
                params.put("typePajak", "5");
                params.put("jenisUsaha", "0");
                params.put("Periode", "2019");
                params.put("Bulan", "0");
                params.put("WhClause", "20");

                StringBuilder postData = new StringBuilder();
                for (Map.Entry<String,Object> param : params.entrySet()) {
                        if (postData.length() != 0) postData.append('&');
                        postData.append(URLEncoder.encode(param.getKey(), "UTF-8"));
                        postData.append('=');
                        postData.append(URLEncoder.encode(String.valueOf(param.getValue()), "UTF-8"));
                }
                //System.out.println(postData);
                byte[] postDataBytes = postData.toString().getBytes("UTF-8");

                HttpURLConnection conn = (HttpURLConnection)obj.openConnection();
                conn.setRequestMethod("POST");
                conn.setRequestProperty("cti-auth-token", "vARIvmKf8dmTnB0TH7DVHNol0OGkOzOzxDHiNZ0FNwb5e8TfwLaiFN0p7G9GfIeVzPQ0efEyFm3QW8vYADc0rWmBNIwHfdIbj585DWtgPBpdfRnsTguM3QuIWwsbxLPIWPqpeHuZIdqy4ny5oKiZ7kohoq4PBBGGrjlw7d6mXS4khlDvfq5z5eOKQLWnK3gnLDXlV7gQ");
                conn.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");
                conn.setRequestProperty("Content-Length", String.valueOf(postDataBytes.length));
                conn.setDoOutput(true);
                conn.getOutputStream().write(postDataBytes);
                BufferedReader in = new BufferedReader(new InputStreamReader(conn.getInputStream()));
                String inputLine;
                StringBuilder response = new StringBuilder();
                while ((inputLine = in.readLine()) != null) {
                    response.append(inputLine);
                }
                in.close();
//                System.out.println(response.toString());
                //cek status error
                JSONObject jsonarray = new JSONObject(response.toString());
                JSONArray dataApi = jsonarray.getJSONArray("data");
                JSONObject dataApi2 = (JSONObject) dataApi.get(0);
                System.out.println(dataApi2.get("jumlahall"));
//                if(dataApi.length()>0){
//                    for (int i = 0; i <=dataApi.length()-1; i++) {
//                        try {
//                            JSONObject dataApi2 = (JSONObject) dataApi.get(i);
//                            System.out.println("Januari     =   "+dataApi2.get("januari"));
//                            System.out.println("Februari    =   "+dataApi2.get("februari"));
//                            System.out.println("Maret       =   "+dataApi2.get("maret"));
//                            System.out.println("April       =   "+dataApi2.get("april"));
//                            System.out.println("Mei         =   "+dataApi2.get("mei"));
//                            System.out.println("juni        =   "+dataApi2.get("juni"));
//                            System.out.println("juli        =   "+dataApi2.get("juli"));
//                            System.out.println("agustus     =   "+dataApi2.get("agustus"));
//                            System.out.println("september   =   "+dataApi2.get("september"));
//                            System.out.println("oktober     =   "+dataApi2.get("oktober"));
//                            System.out.println("november    =   "+dataApi2.get("november"));
//                            System.out.println("desember    =   "+dataApi2.get("desember"));
//                        } catch (Exception e) {
//                        }
//                    }
//                }

        } catch (Exception exc){
            System.out.println(exc);
        }
    }
}
