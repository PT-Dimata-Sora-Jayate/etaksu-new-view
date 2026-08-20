/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.dimata.webclient;

import com.dimata.dtaxintegration.entity.inquery.InqueryProses;
import com.dimata.dtaxintegration.entity.inquery.Simpatda;
import com.dimata.dtaxintegration.entity.tagihan.Tagihan;
import com.dimata.dtaxintegration.session.SessSimpatda;
import com.dimata.wpupload.entity.esptpd.PstESPTPD;
import java.io.ByteArrayOutputStream;
import java.net.URL;
import java.util.HashMap;
import java.util.Vector;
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
import javax.xml.transform.Source;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMResult;
import org.apache.commons.lang.StringUtils;
import org.json.JSONArray;
import org.json.JSONObject;

import org.w3c.dom.*;

/**
 *
 * @author dimata005
 */
public class Inquery {

//    public static void main(String[] args) {
//        String resp_status = new String();
//        String resp_code = new String();
//        InqueryProses inqueryProses = new InqueryProses();
//        try {
//            // TODO code application logic here
//            ByteArrayOutputStream out = new ByteArrayOutputStream();
//            SOAPConnectionFactory soapConnectionFactory = SOAPConnectionFactory.newInstance();
//            SOAPConnection soapConnection = soapConnectionFactory.createConnection();
//            String url = AppSetting.IP_BANK_BPD;//"http://192.168.201.78:88/index.asmx";
//            inqueryProses.setsUser(AppSetting.USERNAME_PBB);
//            inqueryProses.setsPassword(AppSetting.PWD_PBB);
//            inqueryProses.setsInstansi(AppSetting.INSTANSI_PBB);
//            inqueryProses.setsNoId("510400200500003827");
//            SOAPMessage soapResponse = soapConnection.call(createSOAPRequest(inqueryProses), url);
//            soapResponse.writeTo(System.out);
//
//            soapResponse.writeTo(out);
//            String raw_respon = new String(out.toByteArray());
//            System.out.println("SOAP Respon = "+raw_respon);
//            resp_code = StringUtils.substringBetween(raw_respon,"<code>","</code>");
//            resp_status = StringUtils.substringBetween(raw_respon,"<message>","</message>");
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
    private static String logErorInquery="";
    public static int countTotal = 0;

    /**
     * @return the logErorInquery
     */
    public static String getLogErorInquery() {
        return logErorInquery;
    }

    /**
     * @param aLogErorInquery the logErorInquery to set
     */
    public static void setLogErorInquery(String aLogErorInquery) {
        logErorInquery = aLogErorInquery;
    }
    
    public String action(InqueryProses inqueryProses) {
        String resp_code = new String();
        String resp_message = new String();
        try {
            // TODO code application logic here
            ByteArrayOutputStream out = new ByteArrayOutputStream();
            SOAPConnectionFactory soapConnectionFactory = SOAPConnectionFactory.newInstance();
            SOAPConnection soapConnection = soapConnectionFactory.createConnection();
            String url = AppSetting.IP_BANK_BPD;//"http://192.168.201.78:88/index.asmx";
            SOAPMessage soapResponse = soapConnection.call(createSOAPRequest(inqueryProses), url);
            soapResponse.writeTo(System.out);

            soapResponse.writeTo(out);
            String raw_respon = new String(out.toByteArray());
            System.out.println("SOAP Respon = " + raw_respon);
            resp_code = StringUtils.substringBetween(raw_respon, "<code>", "</code>");
            resp_message = StringUtils.substringBetween(raw_respon, "<message>", "</message>");

            System.out.println("=============================================");
            System.out.println("GET STATUS");
            System.out.println("Respone Code = " + resp_code);
            System.out.println("Respone Code = " + resp_message);
            System.out.println("=============================================");

        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return resp_code;
    }

    public Vector InqueryPHR(InqueryProses inqueryProses) {
        String resp_code = new String();
        String resp_message = new String();
        Vector listTagihan = new Vector();
        setLogErorInquery("Proses Inquery : ");
        if (AppSetting.TYPE_APP_BACKOFFICE == AppSetting.APP_OPEN_PHR) {
            //cek list semua invoice di 
            String whereClause = ""; 
            if(!inqueryProses.getsNoId().equals("")){
                    whereClause = " WHERE npwpd='"+inqueryProses.getsNoId()+"' ";
            }
            
            if(!inqueryProses.getsNoInvoice().equals("")){
                if(whereClause.equals("")){
                        whereClause = "  WHERE sNoId='"+inqueryProses.getsNoInvoice()+"' ";
                }else{
                        whereClause = " AND sNoId='"+inqueryProses.getsNoInvoice()+"' ";
                }
            }else{
                /*if(whereClause.equals("")){
                        whereClause = "  WHERE sNoId='"+inqueryProses.getsNoInvoice()+"' ";
                }*/
            }
            
            Vector listTagihanPhr = SessSimpatda.getListSimpatdaOpenPhr(whereClause);
            for (int i = 0; i < listTagihanPhr.size(); i++) {
                Simpatda simpatda = (Simpatda) listTagihanPhr.get(i);
                inqueryProses.setsNoId(simpatda.getId());
                String raw_respon = "";
                try {
                    // TODO code application logic here
                    ByteArrayOutputStream out = new ByteArrayOutputStream();
                    SOAPConnectionFactory soapConnectionFactory = SOAPConnectionFactory.newInstance();
                    SOAPConnection soapConnection = soapConnectionFactory.createConnection();
                    String url = AppSetting.IP_BANK_BPD;//"http://192.168.201.78:88/index.asmx";
                    SOAPMessage soapResponse = soapConnection.call(createSOAPRequest(inqueryProses), url);
                    soapResponse.writeTo(System.out);

                    soapResponse.writeTo(out);
                    raw_respon = new String(out.toByteArray());
                    System.out.println("SOAP Respon = " + raw_respon);
                    resp_code = StringUtils.substringBetween(raw_respon, "<code>", "</code>");
                    resp_message = StringUtils.substringBetween(raw_respon, "<message>", "</message>");

                    System.out.println("=============================================");
                    System.out.println("GET STATUS");
                    System.out.println("Respone Code = " + resp_code);
                    System.out.println("Respone Code = " + resp_message);
                    System.out.println("=============================================");

                    Source sourceContent = soapResponse.getSOAPPart().getContent();
                    TransformerFactory tf = TransformerFactory.newInstance();
                    Transformer transformer = tf.newTransformer();
                    DOMResult result = new DOMResult();
                    transformer.transform(sourceContent, result);
                    Document doc = (Document) result.getNode();
                    String tag = "Table";
                    String attr = "diffgr:id";
                    String attrValue = "Table1";
                    NodeList list = doc.getElementsByTagName("Table");
                    Element tableNode = null;
                    int count = 0;

                    for (int k = 0; k < list.getLength(); k++) {

                        Tagihan tagihan = new Tagihan();

                        count = count + 1;
                        tableNode = ((Element) list.item(k));

                        String childId = "id";
                        Node nodeId = (Node) tableNode.getElementsByTagName(childId).item(0);
                        String id = nodeId.getTextContent();

                        String childNoId = "no_id";
                        Node nodeNoId = (Node) tableNode.getElementsByTagName(childNoId).item(0);
                        String no_id = nodeNoId.getTextContent();

                        String childNama = "nama";
                        Node nodeNama = (Node) tableNode.getElementsByTagName(childNama).item(0);
                        String nama = nodeNama.getTextContent();

                        String childTagihan = "tagihan";
                        Node nodeTagihan = (Node) tableNode.getElementsByTagName(childTagihan).item(0);
                        String tagihanPajak = nodeTagihan.getTextContent();

                        String childInstansi = "instansi_id";
                        Node nodeInstansi = (Node) tableNode.getElementsByTagName(childInstansi).item(0);
                        String instansi = nodeInstansi.getTextContent();

                        String childAlamat = "Alamat";
                        Node nodeAlamat = (Node) tableNode.getElementsByTagName(childAlamat).item(0);
                        String Alamat = nodeAlamat.getTextContent();

                        String childBulan = "Bulan";
                        Node nodeBulan = (Node) tableNode.getElementsByTagName(childBulan).item(0);
                        String Bulan = nodeBulan.getTextContent();

                        String childTahun = "Tahun";
                        Node nodeTahun = (Node) tableNode.getElementsByTagName(childTahun).item(0);
                        String Tahun = nodeTahun.getTextContent();

                        String childPokok = "Pokok";
                        Node nodePokok = (Node) tableNode.getElementsByTagName(childPokok).item(0);
                        String Pokok = nodePokok.getTextContent();

                        String childDenda = "Denda";
                        Node nodeDenda = (Node) tableNode.getElementsByTagName(childDenda).item(0);
                        String Denda = nodeDenda.getTextContent();

                        String childsts_bayar = "sts_bayar";
                        Node nodests_bayar = (Node) tableNode.getElementsByTagName(childsts_bayar).item(0);
                        String sts_bayar = nodests_bayar.getTextContent();
                        
                        String childsts_tglawal = "TanggalAwal";
                        Node nodests_tglawal = (Node) tableNode.getElementsByTagName(childsts_tglawal).item(0);
                        String tglAwal = nodests_tglawal.getTextContent();
                        
                        String childsts_tglakhir = "TanggalAkhir";
                        Node nodests_akhir = (Node) tableNode.getElementsByTagName(childsts_tglakhir).item(0);
                        String tglAkhir = nodests_akhir.getTextContent();
                        
                        String childsts_keterangan = "Keterangan";
                        Node nodests_keterangan = (Node) tableNode.getElementsByTagName(childsts_keterangan).item(0);
                        String keterangan = nodests_keterangan.getTextContent();
                        
                        String childsts_npwpd = "NPWPD";
                        Node nodests_npwpd = (Node) tableNode.getElementsByTagName(childsts_npwpd).item(0);
                        String npwpd = nodests_npwpd.getTextContent();

                        tagihan.setId(id);//1
                        tagihan.setNoId(no_id);
                        tagihan.setNama(nama);//2
                        tagihan.setTagihan(tagihanPajak);//3
                        tagihan.setInstansiId(instansi);//4
                        tagihan.setAlamat(Alamat);//5
                        tagihan.setBulan(Bulan);//6
                        tagihan.setTahun(Tahun);//7
                        tagihan.setPokok(Pokok);//8
                        tagihan.setDenda(Denda);//9
                        tagihan.setStsBayar(sts_bayar);//1
                        tagihan.setTanggalAwal(tglAwal);
                        tagihan.setTanggalAkhir(tglAkhir);
                        tagihan.setNpwpd(npwpd);
                        tagihan.setKetTagihanLain(keterangan);
                        listTagihan.add(tagihan);
                    }
                    setLogErorInquery(""+getLogErorInquery()+" Berhasil ");
                } catch (Exception ex) {
                    ex.printStackTrace();
                    setLogErorInquery("  Gagal Cek Koneksi, Respon : "+raw_respon+" Exception : "+ex);
                }
            }
            
        } else if (AppSetting.TYPE_APP_BACKOFFICE == AppSetting.APP_PHRH){
            //cek list semua invoice di 
            String whereClause = ""; 
            if(!inqueryProses.getsNoId().equals("")){
                    whereClause = " WHERE npwpd_search='"+inqueryProses.getsNoId()+"' ";
            }
            
            if(!inqueryProses.getsNoInvoice().equals("")){
                if(whereClause.equals("")){
                        whereClause = "  WHERE kode_id='"+inqueryProses.getsNoInvoice()+"' ";
                }else{
                        whereClause += " AND kode_id='"+inqueryProses.getsNoInvoice()+"' ";
                }
            }else{
                if(whereClause.equals("")){
                        whereClause = "  WHERE kode_id='"+inqueryProses.getsNoInvoice()+"' ";
                }
            }
            
            Vector listTagihanPhr = SessSimpatda.getListSimpatdaPhrHLengkap(whereClause);
            for (int i = 0; i < listTagihanPhr.size(); i++) {
                Simpatda simpatda = (Simpatda) listTagihanPhr.get(i);
                inqueryProses.setsNoId(simpatda.getId());
                String raw_respon ="";
                try {
                    // TODO code application logic here
                    ByteArrayOutputStream out = new ByteArrayOutputStream();
                    SOAPConnectionFactory soapConnectionFactory = SOAPConnectionFactory.newInstance();
                    SOAPConnection soapConnection = soapConnectionFactory.createConnection();
                    String url = AppSetting.IP_BANK_BPD;//"http://192.168.201.78:88/index.asmx";
                    SOAPMessage soapResponse = soapConnection.call(createSOAPRequest(inqueryProses), url);
                    soapResponse.writeTo(System.out);

                    soapResponse.writeTo(out);
                    raw_respon = new String(out.toByteArray());
                    System.out.println("SOAP Respon = " + raw_respon);
                    resp_code = StringUtils.substringBetween(raw_respon, "<code>", "</code>");
                    resp_message = StringUtils.substringBetween(raw_respon, "<message>", "</message>");

                    System.out.println("=============================================");
                    System.out.println("GET STATUS");
                    System.out.println("Respone Code = " + resp_code);
                    System.out.println("Respone Code = " + resp_message);
                    System.out.println("=============================================");
                    
                    Source sourceContent = soapResponse.getSOAPPart().getContent();
                    TransformerFactory tf = TransformerFactory.newInstance();
                    Transformer transformer = tf.newTransformer();
                    DOMResult result = new DOMResult();
                    transformer.transform(sourceContent, result);
                    Document doc = (Document) result.getNode();
                    String tag = "Table";
                    String attr = "diffgr:id";
                    String attrValue = "Table1";
                    NodeList list = doc.getElementsByTagName("Table");
                    Element tableNode = null;
                    int count = 0;

                    for (int k = 0; k < list.getLength(); k++) {

                        Tagihan tagihan = new Tagihan();

                        count = count + 1;
                        tableNode = ((Element) list.item(k));

                        String childId = "id";
                        Node nodeId = (Node) tableNode.getElementsByTagName(childId).item(0);
                        String id = nodeId.getTextContent();

                        String childNoId = "no_id";
                        Node nodeNoId = (Node) tableNode.getElementsByTagName(childNoId).item(0);
                        String no_id = nodeNoId.getTextContent();

                        String childNama = "nama";
                        Node nodeNama = (Node) tableNode.getElementsByTagName(childNama).item(0);
                        String nama = nodeNama.getTextContent();

                        String childTagihan = "tagihan";
                        Node nodeTagihan = (Node) tableNode.getElementsByTagName(childTagihan).item(0);
                        String tagihanPajak = nodeTagihan.getTextContent();

                        String childInstansi = "instansi_id";
                        Node nodeInstansi = (Node) tableNode.getElementsByTagName(childInstansi).item(0);
                        String instansi = nodeInstansi.getTextContent();

                        String childAlamat = "Alamat";
                        Node nodeAlamat = (Node) tableNode.getElementsByTagName(childAlamat).item(0);
                        String Alamat = nodeAlamat.getTextContent();

                        String childBulan = "Bulan";
                        Node nodeBulan = (Node) tableNode.getElementsByTagName(childBulan).item(0);
                        String Bulan = nodeBulan.getTextContent();

                        String childTahun = "Tahun";
                        Node nodeTahun = (Node) tableNode.getElementsByTagName(childTahun).item(0);
                        String Tahun = nodeTahun.getTextContent();

                        String childPokok = "TagihanPajak";
                        Node nodePokok = (Node) tableNode.getElementsByTagName(childPokok).item(0);
                        String Pokok = nodePokok.getTextContent();

                        String childDenda = "TagihanDenda";
                        Node nodeDenda = (Node) tableNode.getElementsByTagName(childDenda).item(0);
                        String Denda = nodeDenda.getTextContent();
                        
                        String childTagihanAdmn = "TagihanAdmin";
                        Node nodeTagAdmin = (Node) tableNode.getElementsByTagName(childTagihanAdmn).item(0);
                        String TagihanAdmin = nodeTagAdmin.getTextContent();

                        String childsts_bayar = "sts_bayar";
                        Node nodests_bayar = (Node) tableNode.getElementsByTagName(childsts_bayar).item(0);
                        String sts_bayar = nodests_bayar.getTextContent();
                        
                        String childsts_JenisUsaha = "JenisUsaha";
                        Node nodests_JenisUsaha = (Node) tableNode.getElementsByTagName(childsts_JenisUsaha).item(0);
                        String jenisUsaha = nodests_JenisUsaha.getTextContent();
                        
                        String childsts_npwpd = "NPWPD";
                        Node nodests_npwpd = (Node) tableNode.getElementsByTagName(childsts_npwpd).item(0);
                        String npwpd = nodests_npwpd.getTextContent();
                        
                        String childsts_jatuhTempo = "TanggalJatuhTempo";
                        Node nodests_jatuhTempo = (Node) tableNode.getElementsByTagName(childsts_jatuhTempo).item(0);
                        String tglJatuhTempo = nodests_jatuhTempo.getTextContent();
                        
                        String childsts_waktu = "Waktu";
                        Node nodests_waktu = (Node) tableNode.getElementsByTagName(childsts_waktu).item(0);
                        String waktu = nodests_waktu.getTextContent();

                        tagihan.setId(id);//1
                        tagihan.setNoId(no_id);
                        tagihan.setNama(nama);//2
                        tagihan.setTagihan(tagihanPajak);//3
                        tagihan.setInstansiId(instansi);//4
                        tagihan.setAlamat(Alamat);//5
                        tagihan.setBulan(Bulan);//6
                        tagihan.setTahun(Tahun);//7
                        tagihan.setPokok(Pokok);//8
                        tagihan.setDenda(Denda);//9
                        tagihan.setStsBayar(sts_bayar);//1
                        tagihan.setNpwpd(npwpd);
                        tagihan.setJenisUsaha(jenisUsaha);
                        tagihan.setTagihanAdmin(TagihanAdmin);
                        tagihan.setWaktu(waktu);
                        
                        tagihan.setTanggalJatuhTempo(tglJatuhTempo);
                        
                        listTagihan.add(tagihan);
                    }
                    setLogErorInquery(""+getLogErorInquery()+" Berhasil ");
                } catch (Exception ex) {
                    ex.printStackTrace();
                    setLogErorInquery(" Gagal Cek Koneksi, Respon : "+raw_respon+" Exception : "+ex);
                }
            }
        }else {
            String raw_respon="";
            try {
                // TODO code application logic here
                ByteArrayOutputStream out = new ByteArrayOutputStream();
                SOAPConnectionFactory soapConnectionFactory = SOAPConnectionFactory.newInstance();
                SOAPConnection soapConnection = soapConnectionFactory.createConnection();
                String url = AppSetting.IP_BANK_BPD;//"http://192.168.201.78:88/index.asmx";
                SOAPMessage soapResponse = soapConnection.call(createSOAPRequest(inqueryProses), url);
                soapResponse.writeTo(System.out);

                soapResponse.writeTo(out);
                raw_respon = new String(out.toByteArray());
                System.out.println("SOAP Respon = " + raw_respon);
                resp_code = StringUtils.substringBetween(raw_respon, "<code>", "</code>");
                resp_message = StringUtils.substringBetween(raw_respon, "<message>", "</message>");

                System.out.println("=============================================");
                System.out.println("GET STATUS");
                System.out.println("Respone Code = " + resp_code);
                System.out.println("Respone Code = " + resp_message);
                System.out.println("=============================================");

                Source sourceContent = soapResponse.getSOAPPart().getContent();
                TransformerFactory tf = TransformerFactory.newInstance();
                Transformer transformer = tf.newTransformer();
                DOMResult result = new DOMResult();
                transformer.transform(sourceContent, result);
                Document doc = (Document) result.getNode();
                String tag = "Table";
                String attr = "diffgr:id";
                String attrValue = "Table1";
                NodeList list = doc.getElementsByTagName("Table");
                Element tableNode = null;
                int count = 0;

                for (int i = 0; i < list.getLength(); i++) {

                    Tagihan tagihan = new Tagihan();

                    count = count + 1;
                    tableNode = ((Element) list.item(i));

                    String childId = "id";
                    Node nodeId = (Node) tableNode.getElementsByTagName(childId).item(0);
                    String id = nodeId.getTextContent();

                    String childNoId = "no_id";
                    Node nodeNoId = (Node) tableNode.getElementsByTagName(childNoId).item(0);
                    String no_id = nodeNoId.getTextContent();

                    String childNama = "nama";
                    Node nodeNama = (Node) tableNode.getElementsByTagName(childNama).item(0);
                    String nama = nodeNama.getTextContent();

                    String childTagihan = "tagihan";
                    Node nodeTagihan = (Node) tableNode.getElementsByTagName(childTagihan).item(0);
                    String tagihanPajak = nodeTagihan.getTextContent();

                    String childInstansi = "instansi_id";
                    Node nodeInstansi = (Node) tableNode.getElementsByTagName(childInstansi).item(0);
                    String instansi = nodeInstansi.getTextContent();

                    String childAlamat = "Alamat";
                    Node nodeAlamat = (Node) tableNode.getElementsByTagName(childAlamat).item(0);
                    String Alamat = nodeAlamat.getTextContent();

                    String childBulan = "Bulan";
                    Node nodeBulan = (Node) tableNode.getElementsByTagName(childBulan).item(0);
                    String Bulan = nodeBulan.getTextContent();

                    String childTahun = "Tahun";
                    Node nodeTahun = (Node) tableNode.getElementsByTagName(childTahun).item(0);
                    String Tahun = nodeTahun.getTextContent();

                    String childPokok = "Pokok";
                    Node nodePokok = (Node) tableNode.getElementsByTagName(childPokok).item(0);
                    String Pokok = nodePokok.getTextContent();

                    String childDenda = "Denda";
                    Node nodeDenda = (Node) tableNode.getElementsByTagName(childDenda).item(0);
                    String Denda = nodeDenda.getTextContent();

                    String childsts_bayar = "sts_bayar";
                    Node nodests_bayar = (Node) tableNode.getElementsByTagName(childsts_bayar).item(0);
                    String sts_bayar = nodests_bayar.getTextContent();

                    tagihan.setId(id);//1
                    tagihan.setNoId(no_id);
                    tagihan.setNama(nama);//2
                    tagihan.setTagihan(tagihanPajak);//3
                    tagihan.setInstansiId(instansi);//4
                    tagihan.setAlamat(Alamat);//5
                    tagihan.setBulan(Bulan);//6
                    tagihan.setTahun(Tahun);//7
                    tagihan.setPokok(Pokok);//8
                    tagihan.setDenda(Denda);//9
                    tagihan.setStsBayar(sts_bayar);//1

                    listTagihan.add(tagihan);
                }
                setLogErorInquery(""+getLogErorInquery()+" Berhasil ");
            } catch (Exception ex) {
                ex.printStackTrace();
                 setLogErorInquery(" Gagal Cek Koneksi, Respon : "+raw_respon+" Exception : "+ex);
            }
        }

        return listTagihan;
    }
    //28-11-2019 2017132
    public Vector InqueryABT(InqueryProses inqueryProses) {
        String resp_code = new String();
        String resp_message = new String();
        Vector listTagihan = new Vector();
        setLogErorInquery("Proses Inquery : ");
        if (AppSetting.TYPE_APP_BACKOFFICE_ABT == AppSetting.APP_OPEN_PHR) {
            //cek list semua invoice di 
            String whereClause = ""; 
            if(!inqueryProses.getsNoId().equals("")){
                    whereClause = " WHERE npwpd='"+inqueryProses.getsNoId()+"' ";
            }
            
            if(!inqueryProses.getsNoInvoice().equals("")){
                if(whereClause.equals("")){
                        whereClause = "  WHERE sNoId='"+inqueryProses.getsNoInvoice()+"' ";
                }else{
                        whereClause = " AND sNoId='"+inqueryProses.getsNoInvoice()+"' ";
                }
            }else{
                /*if(whereClause.equals("")){
                        whereClause = "  WHERE sNoId='"+inqueryProses.getsNoInvoice()+"' ";
                }*/
            }
            
            Vector listTagihanAbt = SessSimpatda.getListSimpatdaOpenAbt(whereClause);
            for (int i = 0; i < listTagihanAbt.size(); i++) {
                Simpatda simpatda = (Simpatda) listTagihanAbt.get(i);
                inqueryProses.setsNoId(simpatda.getId());
                String raw_respon = "";
                try {
                    // TODO code application logic here
                    ByteArrayOutputStream out = new ByteArrayOutputStream();
                    SOAPConnectionFactory soapConnectionFactory = SOAPConnectionFactory.newInstance();
                    SOAPConnection soapConnection = soapConnectionFactory.createConnection();
                    String url = AppSetting.IP_BANK_BPD;//"http://192.168.201.78:88/index.asmx";
                    SOAPMessage soapResponse = soapConnection.call(createSOAPRequest(inqueryProses), url);
                    soapResponse.writeTo(System.out);

                    soapResponse.writeTo(out);
                    raw_respon = new String(out.toByteArray());
                    System.out.println("SOAP Respon = " + raw_respon);
                    resp_code = StringUtils.substringBetween(raw_respon, "<code>", "</code>");
                    resp_message = StringUtils.substringBetween(raw_respon, "<message>", "</message>");

                    System.out.println("=============================================");
                    System.out.println("GET STATUS");
                    System.out.println("Respone Code = " + resp_code);
                    System.out.println("Respone Code = " + resp_message);
                    System.out.println("=============================================");

                    Source sourceContent = soapResponse.getSOAPPart().getContent();
                    TransformerFactory tf = TransformerFactory.newInstance();
                    Transformer transformer = tf.newTransformer();
                    DOMResult result = new DOMResult();
                    transformer.transform(sourceContent, result);
                    Document doc = (Document) result.getNode();
                    String tag = "Table";
                    String attr = "diffgr:id";
                    String attrValue = "Table1";
                    NodeList list = doc.getElementsByTagName("Table");
                    Element tableNode = null;
                    int count = 0;

                    for (int k = 0; k < list.getLength(); k++) {

                        Tagihan tagihan = new Tagihan();

                        count = count + 1;
                        tableNode = ((Element) list.item(k));

                        String childId = "id";
                        Node nodeId = (Node) tableNode.getElementsByTagName(childId).item(0);
                        String id = nodeId.getTextContent();

                        String childNoId = "no_id";
                        Node nodeNoId = (Node) tableNode.getElementsByTagName(childNoId).item(0);
                        String no_id = nodeNoId.getTextContent();

                        String childNama = "nama";
                        Node nodeNama = (Node) tableNode.getElementsByTagName(childNama).item(0);
                        String nama = nodeNama.getTextContent();

                        String childTagihan = "tagihan";
                        Node nodeTagihan = (Node) tableNode.getElementsByTagName(childTagihan).item(0);
                        String tagihanPajak = nodeTagihan.getTextContent();

                        String childInstansi = "instansi_id";
                        Node nodeInstansi = (Node) tableNode.getElementsByTagName(childInstansi).item(0);
                        String instansi = nodeInstansi.getTextContent();

                        String childAlamat = "Alamat";
                        Node nodeAlamat = (Node) tableNode.getElementsByTagName(childAlamat).item(0);
                        String Alamat = nodeAlamat.getTextContent();

                        String childBulan = "Bulan";
                        Node nodeBulan = (Node) tableNode.getElementsByTagName(childBulan).item(0);
                        String Bulan = nodeBulan.getTextContent();

                        String childTahun = "Tahun";
                        Node nodeTahun = (Node) tableNode.getElementsByTagName(childTahun).item(0);
                        String Tahun = nodeTahun.getTextContent();

                        String childPokok = "Pokok";
                        Node nodePokok = (Node) tableNode.getElementsByTagName(childPokok).item(0);
                        String Pokok = nodePokok.getTextContent();

                        String childDenda = "Denda";
                        Node nodeDenda = (Node) tableNode.getElementsByTagName(childDenda).item(0);
                        String Denda = nodeDenda.getTextContent();

                        String childsts_bayar = "sts_bayar";
                        Node nodests_bayar = (Node) tableNode.getElementsByTagName(childsts_bayar).item(0);
                        String sts_bayar = nodests_bayar.getTextContent();
                        
                        String childsts_tglawal = "TanggalAwal";
                        Node nodests_tglawal = (Node) tableNode.getElementsByTagName(childsts_tglawal).item(0);
                        String tglAwal = nodests_tglawal.getTextContent();
                        
                        String childsts_tglakhir = "TanggalAkhir";
                        Node nodests_akhir = (Node) tableNode.getElementsByTagName(childsts_tglakhir).item(0);
                        String tglAkhir = nodests_akhir.getTextContent();
                        
                        String childsts_keterangan = "Keterangan";
                        Node nodests_keterangan = (Node) tableNode.getElementsByTagName(childsts_keterangan).item(0);
                        String keterangan = nodests_keterangan.getTextContent();
                        
                        String childsts_npwpd = "NPWPD";
                        Node nodests_npwpd = (Node) tableNode.getElementsByTagName(childsts_npwpd).item(0);
                        String npwpd = nodests_npwpd.getTextContent();

                        tagihan.setId(id);//1
                        tagihan.setNoId(no_id);
                        tagihan.setNama(nama);//2
                        tagihan.setTagihan(tagihanPajak);//3
                        tagihan.setInstansiId(instansi);//4
                        tagihan.setAlamat(Alamat);//5
                        tagihan.setBulan(Bulan);//6
                        tagihan.setTahun(Tahun);//7
                        tagihan.setPokok(Pokok);//8
                        tagihan.setDenda(Denda);//9
                        tagihan.setStsBayar(sts_bayar);//1
                        tagihan.setTanggalAwal(tglAwal);
                        tagihan.setTanggalAkhir(tglAkhir);
                        tagihan.setNpwpd(npwpd);
                        tagihan.setKetTagihanLain(keterangan);
                        listTagihan.add(tagihan);
                    }
                    setLogErorInquery(""+getLogErorInquery()+" Berhasil ");
                } catch (Exception ex) {
                    ex.printStackTrace();
                    setLogErorInquery("  <font style=\"color: red\">Gagal Cek Koneksi, Respon : "+raw_respon+" Exception : "+ex+"</font>");
                }
            }
            
        } else if (AppSetting.TYPE_APP_BACKOFFICE_ABT == AppSetting.APP_PHRH){
            //cek list semua invoice di 
            String whereClause = ""; 
            if(!inqueryProses.getsNoId().equals("")){
                    whereClause = " WHERE npwpd_search='"+inqueryProses.getsNoId()+"' ";
            }
            
            if(!inqueryProses.getsNoInvoice().equals("")){
                if(whereClause.equals("")){
                        whereClause = "  WHERE kode_id='"+inqueryProses.getsNoInvoice()+"' ";
                }else{
                        whereClause += " AND kode_id='"+inqueryProses.getsNoInvoice()+"' ";
                }
            }else{
                if(whereClause.equals("")){
                        whereClause = "  WHERE kode_id='"+inqueryProses.getsNoInvoice()+"' ";
                }
            }
            
            Vector listTagihanAbt = SessSimpatda.getListSimpatdaAbtHLengkap(whereClause);
            for (int i = 0; i < listTagihanAbt.size(); i++) {
                Simpatda simpatda = (Simpatda) listTagihanAbt.get(i);
                inqueryProses.setsNoId(simpatda.getId());
                String raw_respon ="";
                try {
                    // TODO code application logic here
                    ByteArrayOutputStream out = new ByteArrayOutputStream();
                    SOAPConnectionFactory soapConnectionFactory = SOAPConnectionFactory.newInstance();
                    SOAPConnection soapConnection = soapConnectionFactory.createConnection();
                    String url = AppSetting.IP_BANK_BPD;//"http://192.168.201.78:88/index.asmx";
                    SOAPMessage soapResponse = soapConnection.call(createSOAPRequest(inqueryProses), url);
                    soapResponse.writeTo(System.out);

                    soapResponse.writeTo(out);
                    raw_respon = new String(out.toByteArray());
                    System.out.println("SOAP Respon = " + raw_respon);
                    resp_code = StringUtils.substringBetween(raw_respon, "<code>", "</code>");
                    resp_message = StringUtils.substringBetween(raw_respon, "<message>", "</message>");

                    System.out.println("=============================================");
                    System.out.println("GET STATUS");
                    System.out.println("Respone Code = " + resp_code);
                    System.out.println("Respone Code = " + resp_message);
                    System.out.println("=============================================");
                    
                    Source sourceContent = soapResponse.getSOAPPart().getContent();
                    TransformerFactory tf = TransformerFactory.newInstance();
                    Transformer transformer = tf.newTransformer();
                    DOMResult result = new DOMResult();
                    transformer.transform(sourceContent, result);
                    Document doc = (Document) result.getNode();
                    String tag = "Table";
                    String attr = "diffgr:id";
                    String attrValue = "Table1";
                    NodeList list = doc.getElementsByTagName("Table");
                    Element tableNode = null;
                    int count = 0;

                    for (int k = 0; k < list.getLength(); k++) {

                        Tagihan tagihan = new Tagihan();

                        count = count + 1;
                        tableNode = ((Element) list.item(k));

                        String childId = "id";
                        Node nodeId = (Node) tableNode.getElementsByTagName(childId).item(0);
                        String id = nodeId.getTextContent();

                        String childNoId = "no_id";
                        Node nodeNoId = (Node) tableNode.getElementsByTagName(childNoId).item(0);
                        String no_id = nodeNoId.getTextContent();

                        String childNama = "nama";
                        Node nodeNama = (Node) tableNode.getElementsByTagName(childNama).item(0);
                        String nama = nodeNama.getTextContent();

                        String childTagihan = "tagihan";
                        Node nodeTagihan = (Node) tableNode.getElementsByTagName(childTagihan).item(0);
                        String tagihanPajak = nodeTagihan.getTextContent();

                        String childInstansi = "instansi_id";
                        Node nodeInstansi = (Node) tableNode.getElementsByTagName(childInstansi).item(0);
                        String instansi = nodeInstansi.getTextContent();

                        String childAlamat = "Alamat";
                        Node nodeAlamat = (Node) tableNode.getElementsByTagName(childAlamat).item(0);
                        String Alamat = nodeAlamat.getTextContent();

                        String childBulan = "Bulan";
                        Node nodeBulan = (Node) tableNode.getElementsByTagName(childBulan).item(0);
                        String Bulan = nodeBulan.getTextContent();

                        String childTahun = "Tahun";
                        Node nodeTahun = (Node) tableNode.getElementsByTagName(childTahun).item(0);
                        String Tahun = nodeTahun.getTextContent();

                        String childPokok = "TagihanPajak";
                        Node nodePokok = (Node) tableNode.getElementsByTagName(childPokok).item(0);
                        String Pokok = nodePokok.getTextContent();

                        String childDenda = "TagihanDenda";
                        Node nodeDenda = (Node) tableNode.getElementsByTagName(childDenda).item(0);
                        String Denda = nodeDenda.getTextContent();
                        
                        String childTagihanAdmn = "TagihanAdmin";
                        Node nodeTagAdmin = (Node) tableNode.getElementsByTagName(childTagihanAdmn).item(0);
                        String TagihanAdmin = nodeTagAdmin.getTextContent();

                        String childsts_bayar = "sts_bayar";
                        Node nodests_bayar = (Node) tableNode.getElementsByTagName(childsts_bayar).item(0);
                        String sts_bayar = nodests_bayar.getTextContent();
                        
                        String childsts_JenisUsaha = "JenisUsaha";
                        Node nodests_JenisUsaha = (Node) tableNode.getElementsByTagName(childsts_JenisUsaha).item(0);
                        String jenisUsaha = nodests_JenisUsaha.getTextContent();
                        
                        String childsts_npwpd = "NPWPD";
                        Node nodests_npwpd = (Node) tableNode.getElementsByTagName(childsts_npwpd).item(0);
                        String npwpd = nodests_npwpd.getTextContent();
                        
                        String childsts_jatuhTempo = "TanggalJatuhTempo";
                        Node nodests_jatuhTempo = (Node) tableNode.getElementsByTagName(childsts_jatuhTempo).item(0);
                        String tglJatuhTempo = nodests_jatuhTempo.getTextContent();
                        
                        String childsts_waktu = "Waktu";
                        Node nodests_waktu = (Node) tableNode.getElementsByTagName(childsts_waktu).item(0);
                        String waktu = nodests_waktu.getTextContent();

                        tagihan.setId(id);//1
                        tagihan.setNoId(no_id);
                        tagihan.setNama(nama);//2
                        tagihan.setTagihan(tagihanPajak);//3
                        tagihan.setInstansiId(instansi);//4
                        tagihan.setAlamat(Alamat);//5
                        tagihan.setBulan(Bulan);//6
                        tagihan.setTahun(Tahun);//7
                        tagihan.setPokok(Pokok);//8
                        tagihan.setDenda(Denda);//9
                        tagihan.setStsBayar(sts_bayar);//1
                        tagihan.setNpwpd(npwpd);
                        tagihan.setJenisUsaha(jenisUsaha);
                        tagihan.setTagihanAdmin(TagihanAdmin);
                        tagihan.setWaktu(waktu);
                        
                        tagihan.setTanggalJatuhTempo(tglJatuhTempo);
                        
                        listTagihan.add(tagihan);
                    }
                    setLogErorInquery(""+getLogErorInquery()+" Berhasil ");
                } catch (Exception ex) {
                    ex.printStackTrace();
                    setLogErorInquery(" Gagal Cek Koneksi, Respon : "+raw_respon+" Exception : "+ex);
                }
            }
        }else {
            String raw_respon="";
            JSONObject responSoap = new JSONObject();
            String respon = "";
            try {
                // TODO code application logic here
                ByteArrayOutputStream out = new ByteArrayOutputStream();
                SOAPConnectionFactory soapConnectionFactory = SOAPConnectionFactory.newInstance();
                SOAPConnection soapConnection = soapConnectionFactory.createConnection();
                final boolean isHttps;
                String url = ""+AppSetting.IP_BANK_BPD;
                isHttps = url.toLowerCase().startsWith("https");
                if (isHttps) {
                    trustAllCertificates(url);
                }
                SOAPMessage soapResponse = soapConnection.call(createSOAPRequest(inqueryProses), url);
                soapResponse.writeTo(System.out);

                soapResponse.writeTo(out);
                raw_respon = new String(out.toByteArray());
                System.out.println("SOAP Respon = " + raw_respon);
                responSoap = new JSONObject(getRespon(out));
                JSONArray responObj = (JSONArray) responSoap.get("data");
                respon = responSoap.getString("message");
                System.out.println("=============================================");
                System.out.println("GET STATUS");
                System.out.println("Respone Code = " + responSoap.getString("code"));
                System.out.println("Respone Code = " + responSoap.getString("message"));
                System.out.println("=============================================");
                
                for (int i = 0; i < responObj.length(); i++) {
                    JSONObject data = (JSONObject) responObj.get(i);
                    
                    Tagihan tagihan = new Tagihan();
                    
                    tagihan.setId(data.getString("recordId"));//1
                    tagihan.setNoId(data.getString("Nomor Tagihan"));
                    tagihan.setNama(data.getString("nama"));//2
                    tagihan.setTagihan(data.getString("tagihan"));//3
                    tagihan.setInstansiId(data.getString("instansi"));//4
                    tagihan.setAlamat(data.getString("Alamat Usaha"));//5
                    tagihan.setBulan(data.getString("Bulan"));//6
                    tagihan.setTahun(data.getString("Tahun"));//7
                    tagihan.setPokok(data.getString("Pokok"));//8
                    tagihan.setDenda(data.getString("Denda"));//9
                    tagihan.setStsBayar(data.getString("sts_bayar"));//10
                    tagihan.setNpwpd(data.getString("NPWPD"));//11

                    listTagihan.add(tagihan);
                }
                setLogErorInquery(""+getLogErorInquery()+" Berhasil ");
            } catch (Exception ex) {
                ex.printStackTrace();
                 setLogErorInquery("<div style=\"background-color: red;color:white;height:20px\"> Gagal Cek Koneksi, Respon : "+respon+" Exception : "+ex.getMessage()+"</div>");
            }
        }

        return listTagihan;
    }
    
    //28-11-2019 2017132
    public Vector InqueryPARKIR(InqueryProses inqueryProses) {
        String resp_code = new String();
        String resp_message = new String();
        Vector listTagihan = new Vector();
        setLogErorInquery("Proses Inquery : ");
        if (AppSetting.TYPE_APP_BACKOFFICE_PARKIR == AppSetting.APP_OPEN_PHR) {
            //cek list semua invoice di 
            String whereClause = ""; 
            if(!inqueryProses.getsNoId().equals("")){
                    whereClause = " WHERE npwpd='"+inqueryProses.getsNoId()+"' ";
            }
            
            if(!inqueryProses.getsNoInvoice().equals("")){
                if(whereClause.equals("")){
                        whereClause = "  WHERE sNoId='"+inqueryProses.getsNoInvoice()+"' ";
                }else{
                        whereClause = " AND sNoId='"+inqueryProses.getsNoInvoice()+"' ";
                }
            }else{
                /*if(whereClause.equals("")){
                        whereClause = "  WHERE sNoId='"+inqueryProses.getsNoInvoice()+"' ";
                }*/
            }
            
            Vector listTagihanParkir = SessSimpatda.getListSimpatdaOpenParkir(whereClause);
            for (int i = 0; i < listTagihanParkir.size(); i++) {
                Simpatda simpatda = (Simpatda) listTagihanParkir.get(i);
                inqueryProses.setsNoId(simpatda.getId());
                String raw_respon = "";
                try {
                    // TODO code application logic here
                    ByteArrayOutputStream out = new ByteArrayOutputStream();
                    SOAPConnectionFactory soapConnectionFactory = SOAPConnectionFactory.newInstance();
                    SOAPConnection soapConnection = soapConnectionFactory.createConnection();
                    String url = AppSetting.IP_BANK_BPD;//"http://192.168.201.78:88/index.asmx";
                    SOAPMessage soapResponse = soapConnection.call(createSOAPRequest(inqueryProses), url);
                    soapResponse.writeTo(System.out);

                    soapResponse.writeTo(out);
                    raw_respon = new String(out.toByteArray());
                    System.out.println("SOAP Respon = " + raw_respon);
                    resp_code = StringUtils.substringBetween(raw_respon, "<code>", "</code>");
                    resp_message = StringUtils.substringBetween(raw_respon, "<message>", "</message>");

                    System.out.println("=============================================");
                    System.out.println("GET STATUS");
                    System.out.println("Respone Code = " + resp_code);
                    System.out.println("Respone Code = " + resp_message);
                    System.out.println("=============================================");

                    Source sourceContent = soapResponse.getSOAPPart().getContent();
                    TransformerFactory tf = TransformerFactory.newInstance();
                    Transformer transformer = tf.newTransformer();
                    DOMResult result = new DOMResult();
                    transformer.transform(sourceContent, result);
                    Document doc = (Document) result.getNode();
                    String tag = "Table";
                    String attr = "diffgr:id";
                    String attrValue = "Table1";
                    NodeList list = doc.getElementsByTagName("Table");
                    Element tableNode = null;
                    int count = 0;

                    for (int k = 0; k < list.getLength(); k++) {

                        Tagihan tagihan = new Tagihan();

                        count = count + 1;
                        tableNode = ((Element) list.item(k));

                        String childId = "id";
                        Node nodeId = (Node) tableNode.getElementsByTagName(childId).item(0);
                        String id = nodeId.getTextContent();

                        String childNoId = "no_id";
                        Node nodeNoId = (Node) tableNode.getElementsByTagName(childNoId).item(0);
                        String no_id = nodeNoId.getTextContent();

                        String childNama = "nama";
                        Node nodeNama = (Node) tableNode.getElementsByTagName(childNama).item(0);
                        String nama = nodeNama.getTextContent();

                        String childTagihan = "tagihan";
                        Node nodeTagihan = (Node) tableNode.getElementsByTagName(childTagihan).item(0);
                        String tagihanPajak = nodeTagihan.getTextContent();

                        String childInstansi = "instansi_id";
                        Node nodeInstansi = (Node) tableNode.getElementsByTagName(childInstansi).item(0);
                        String instansi = nodeInstansi.getTextContent();

                        String childAlamat = "Alamat";
                        Node nodeAlamat = (Node) tableNode.getElementsByTagName(childAlamat).item(0);
                        String Alamat = nodeAlamat.getTextContent();

                        String childBulan = "Bulan";
                        Node nodeBulan = (Node) tableNode.getElementsByTagName(childBulan).item(0);
                        String Bulan = nodeBulan.getTextContent();

                        String childTahun = "Tahun";
                        Node nodeTahun = (Node) tableNode.getElementsByTagName(childTahun).item(0);
                        String Tahun = nodeTahun.getTextContent();

                        String childPokok = "Pokok";
                        Node nodePokok = (Node) tableNode.getElementsByTagName(childPokok).item(0);
                        String Pokok = nodePokok.getTextContent();

                        String childDenda = "Denda";
                        Node nodeDenda = (Node) tableNode.getElementsByTagName(childDenda).item(0);
                        String Denda = nodeDenda.getTextContent();

                        String childsts_bayar = "sts_bayar";
                        Node nodests_bayar = (Node) tableNode.getElementsByTagName(childsts_bayar).item(0);
                        String sts_bayar = nodests_bayar.getTextContent();
                        
                        String childsts_tglawal = "TanggalAwal";
                        Node nodests_tglawal = (Node) tableNode.getElementsByTagName(childsts_tglawal).item(0);
                        String tglAwal = nodests_tglawal.getTextContent();
                        
                        String childsts_tglakhir = "TanggalAkhir";
                        Node nodests_akhir = (Node) tableNode.getElementsByTagName(childsts_tglakhir).item(0);
                        String tglAkhir = nodests_akhir.getTextContent();
                        
                        String childsts_keterangan = "Keterangan";
                        Node nodests_keterangan = (Node) tableNode.getElementsByTagName(childsts_keterangan).item(0);
                        String keterangan = nodests_keterangan.getTextContent();
                        
                        String childsts_npwpd = "NPWPD";
                        Node nodests_npwpd = (Node) tableNode.getElementsByTagName(childsts_npwpd).item(0);
                        String npwpd = nodests_npwpd.getTextContent();

                        tagihan.setId(id);//1
                        tagihan.setNoId(no_id);
                        tagihan.setNama(nama);//2
                        tagihan.setTagihan(tagihanPajak);//3
                        tagihan.setInstansiId(instansi);//4
                        tagihan.setAlamat(Alamat);//5
                        tagihan.setBulan(Bulan);//6
                        tagihan.setTahun(Tahun);//7
                        tagihan.setPokok(Pokok);//8
                        tagihan.setDenda(Denda);//9
                        tagihan.setStsBayar(sts_bayar);//1
                        tagihan.setTanggalAwal(tglAwal);
                        tagihan.setTanggalAkhir(tglAkhir);
                        tagihan.setNpwpd(npwpd);
                        tagihan.setKetTagihanLain(keterangan);
                        listTagihan.add(tagihan);
                    }
                    setLogErorInquery(""+getLogErorInquery()+" Berhasil ");
                } catch (Exception ex) {
                    ex.printStackTrace();
                    setLogErorInquery("  Gagal Cek Koneksi, Respon : "+raw_respon+" Exception : "+ex);
                }
            }
            
        } else if (AppSetting.TYPE_APP_BACKOFFICE_PARKIR == AppSetting.APP_PHRH){
            //cek list semua invoice di 
            String whereClause = ""; 
            if(!inqueryProses.getsNoId().equals("")){
                    whereClause = " WHERE npwpd_search='"+inqueryProses.getsNoId()+"' ";
            }
            
            if(!inqueryProses.getsNoInvoice().equals("")){
                if(whereClause.equals("")){
                        whereClause = "  WHERE kode_id='"+inqueryProses.getsNoInvoice()+"' ";
                }else{
                        whereClause += " AND kode_id='"+inqueryProses.getsNoInvoice()+"' ";
                }
            }else{
                if(whereClause.equals("")){
                        whereClause = "  WHERE kode_id='"+inqueryProses.getsNoInvoice()+"' ";
                }
            }
            
            Vector listTagihanParkir = SessSimpatda.getListSimpatdaParkirHLengkap(whereClause);
            for (int i = 0; i < listTagihanParkir.size(); i++) {
                Simpatda simpatda = (Simpatda) listTagihanParkir.get(i);
                inqueryProses.setsNoId(simpatda.getId());
                String raw_respon ="";
                try {
                    // TODO code application logic here
                    ByteArrayOutputStream out = new ByteArrayOutputStream();
                    SOAPConnectionFactory soapConnectionFactory = SOAPConnectionFactory.newInstance();
                    SOAPConnection soapConnection = soapConnectionFactory.createConnection();
                    String url = AppSetting.IP_BANK_BPD;//"http://192.168.201.78:88/index.asmx";
                    SOAPMessage soapResponse = soapConnection.call(createSOAPRequest(inqueryProses), url);
                    soapResponse.writeTo(System.out);

                    soapResponse.writeTo(out);
                    raw_respon = new String(out.toByteArray());
                    System.out.println("SOAP Respon = " + raw_respon);
                    resp_code = StringUtils.substringBetween(raw_respon, "<code>", "</code>");
                    resp_message = StringUtils.substringBetween(raw_respon, "<message>", "</message>");

                    System.out.println("=============================================");
                    System.out.println("GET STATUS");
                    System.out.println("Respone Code = " + resp_code);
                    System.out.println("Respone Code = " + resp_message);
                    System.out.println("=============================================");
                    
                    Source sourceContent = soapResponse.getSOAPPart().getContent();
                    TransformerFactory tf = TransformerFactory.newInstance();
                    Transformer transformer = tf.newTransformer();
                    DOMResult result = new DOMResult();
                    transformer.transform(sourceContent, result);
                    Document doc = (Document) result.getNode();
                    String tag = "Table";
                    String attr = "diffgr:id";
                    String attrValue = "Table1";
                    NodeList list = doc.getElementsByTagName("Table");
                    Element tableNode = null;
                    int count = 0;

                    for (int k = 0; k < list.getLength(); k++) {

                        Tagihan tagihan = new Tagihan();

                        count = count + 1;
                        tableNode = ((Element) list.item(k));

                        String childId = "id";
                        Node nodeId = (Node) tableNode.getElementsByTagName(childId).item(0);
                        String id = nodeId.getTextContent();

                        String childNoId = "no_id";
                        Node nodeNoId = (Node) tableNode.getElementsByTagName(childNoId).item(0);
                        String no_id = nodeNoId.getTextContent();

                        String childNama = "nama";
                        Node nodeNama = (Node) tableNode.getElementsByTagName(childNama).item(0);
                        String nama = nodeNama.getTextContent();

                        String childTagihan = "tagihan";
                        Node nodeTagihan = (Node) tableNode.getElementsByTagName(childTagihan).item(0);
                        String tagihanPajak = nodeTagihan.getTextContent();

                        String childInstansi = "instansi_id";
                        Node nodeInstansi = (Node) tableNode.getElementsByTagName(childInstansi).item(0);
                        String instansi = nodeInstansi.getTextContent();

                        String childAlamat = "Alamat";
                        Node nodeAlamat = (Node) tableNode.getElementsByTagName(childAlamat).item(0);
                        String Alamat = nodeAlamat.getTextContent();

                        String childBulan = "Bulan";
                        Node nodeBulan = (Node) tableNode.getElementsByTagName(childBulan).item(0);
                        String Bulan = nodeBulan.getTextContent();

                        String childTahun = "Tahun";
                        Node nodeTahun = (Node) tableNode.getElementsByTagName(childTahun).item(0);
                        String Tahun = nodeTahun.getTextContent();

                        String childPokok = "TagihanPajak";
                        Node nodePokok = (Node) tableNode.getElementsByTagName(childPokok).item(0);
                        String Pokok = nodePokok.getTextContent();

                        String childDenda = "TagihanDenda";
                        Node nodeDenda = (Node) tableNode.getElementsByTagName(childDenda).item(0);
                        String Denda = nodeDenda.getTextContent();
                        
                        String childTagihanAdmn = "TagihanAdmin";
                        Node nodeTagAdmin = (Node) tableNode.getElementsByTagName(childTagihanAdmn).item(0);
                        String TagihanAdmin = nodeTagAdmin.getTextContent();

                        String childsts_bayar = "sts_bayar";
                        Node nodests_bayar = (Node) tableNode.getElementsByTagName(childsts_bayar).item(0);
                        String sts_bayar = nodests_bayar.getTextContent();
                        
                        String childsts_JenisUsaha = "JenisUsaha";
                        Node nodests_JenisUsaha = (Node) tableNode.getElementsByTagName(childsts_JenisUsaha).item(0);
                        String jenisUsaha = nodests_JenisUsaha.getTextContent();
                        
                        String childsts_npwpd = "NPWPD";
                        Node nodests_npwpd = (Node) tableNode.getElementsByTagName(childsts_npwpd).item(0);
                        String npwpd = nodests_npwpd.getTextContent();
                        
                        String childsts_jatuhTempo = "TanggalJatuhTempo";
                        Node nodests_jatuhTempo = (Node) tableNode.getElementsByTagName(childsts_jatuhTempo).item(0);
                        String tglJatuhTempo = nodests_jatuhTempo.getTextContent();
                        
                        String childsts_waktu = "Waktu";
                        Node nodests_waktu = (Node) tableNode.getElementsByTagName(childsts_waktu).item(0);
                        String waktu = nodests_waktu.getTextContent();

                        tagihan.setId(id);//1
                        tagihan.setNoId(no_id);
                        tagihan.setNama(nama);//2
                        tagihan.setTagihan(tagihanPajak);//3
                        tagihan.setInstansiId(instansi);//4
                        tagihan.setAlamat(Alamat);//5
                        tagihan.setBulan(Bulan);//6
                        tagihan.setTahun(Tahun);//7
                        tagihan.setPokok(Pokok);//8
                        tagihan.setDenda(Denda);//9
                        tagihan.setStsBayar(sts_bayar);//1
                        tagihan.setNpwpd(npwpd);
                        tagihan.setJenisUsaha(jenisUsaha);
                        tagihan.setTagihanAdmin(TagihanAdmin);
                        tagihan.setWaktu(waktu);
                        
                        tagihan.setTanggalJatuhTempo(tglJatuhTempo);
                        
                        listTagihan.add(tagihan);
                    }
                    setLogErorInquery(""+getLogErorInquery()+" Berhasil ");
                } catch (Exception ex) {
                    ex.printStackTrace();
                    setLogErorInquery(" Gagal Cek Koneksi, Respon : "+raw_respon+" Exception : "+ex);
                }
            }
        }else {
            String raw_respon="";
            try {
                // TODO code application logic here
                ByteArrayOutputStream out = new ByteArrayOutputStream();
                SOAPConnectionFactory soapConnectionFactory = SOAPConnectionFactory.newInstance();
                SOAPConnection soapConnection = soapConnectionFactory.createConnection();
                final boolean isHttps;
                String url = AppSetting.IP_BANK_BPD;//"http://192.168.201.78:88/index.asmx";
                isHttps = url.toLowerCase().startsWith("https");
                if (isHttps) {
                    trustAllCertificates(url);
                }
                SOAPMessage soapResponse = soapConnection.call(createSOAPRequest(inqueryProses), url);
                soapResponse.writeTo(System.out);

                soapResponse.writeTo(out);
                raw_respon = new String(out.toByteArray());
                System.out.println("SOAP Respon = " + raw_respon);
                JSONObject responSoap = new JSONObject(getRespon(out));
                JSONArray responObj = (JSONArray) responSoap.get("data");
                raw_respon = responSoap.getString("message");
                System.out.println("=============================================");
                System.out.println("GET STATUS");
                System.out.println("Respone Code = " + responSoap.getString("code"));
                System.out.println("Respone Code = " + responSoap.getString("message"));
                System.out.println("=============================================");
                
                for (int i = 0; i < responObj.length(); i++) {
                    JSONObject data = (JSONObject) responObj.get(i);
                    
                    Tagihan tagihan = new Tagihan();
                    tagihan.setId(data.getString("recordId"));//1
                    tagihan.setNoId(data.getString("Nomor Tagihan"));
                    tagihan.setNama(data.getString("nama"));//2
                    tagihan.setTagihan(data.getString("tagihan"));//3
                    tagihan.setInstansiId(data.getString("instansi"));//4
                    tagihan.setAlamat(data.getString("Alamat"));//5
                    tagihan.setBulan(data.getString("Bulan"));//6
                    tagihan.setTahun(data.getString("Tahun"));//7
                    tagihan.setPokok(data.getString("Tagihan Pajak"));//8
                    tagihan.setDenda(data.getString("Tagihan Denda"));//9
                    tagihan.setStsBayar(data.getString("sts_bayar"));//10
                    tagihan.setNpwpd(data.getString("NPWPD"));//11

                    listTagihan.add(tagihan);
                }
                setLogErorInquery(""+getLogErorInquery()+" Berhasil ");
            } catch (Exception ex) {
                ex.printStackTrace();
                 setLogErorInquery("<div style=\"background-color: red;color:white;height:20px\"> Gagal Cek Koneksi, Respon : "+raw_respon+" Exception : "+ex.getMessage()+"</div>");
            }
        }

        return listTagihan;
    }
    //28-11-2019 2017132
    public Vector InqueryREKLAME(InqueryProses inqueryProses) {
        String resp_code = new String();
        String resp_message = new String();
        Vector listTagihan = new Vector();
        setLogErorInquery("Proses Inquery : ");
        if (AppSetting.TYPE_APP_BACKOFFICE_REKLAME == AppSetting.APP_OPEN_PHR) {
            //cek list semua invoice di 
            String whereClause = ""; 
            if(!inqueryProses.getsNoId().equals("")){
                    whereClause = " WHERE npwpd='"+inqueryProses.getsNoId()+"' ";
            }
            
            if(!inqueryProses.getsNoInvoice().equals("")){
                if(whereClause.equals("")){
                        whereClause = "  WHERE sNoId='"+inqueryProses.getsNoInvoice()+"' ";
                }else{
                        whereClause = " AND sNoId='"+inqueryProses.getsNoInvoice()+"' ";
                }
            }else{
                /*if(whereClause.equals("")){
                        whereClause = "  WHERE sNoId='"+inqueryProses.getsNoInvoice()+"' ";
                }*/
            }
            
            Vector listTagihanReklame = SessSimpatda.getListSimpatdaOpenReklame(whereClause);
            for (int i = 0; i < listTagihanReklame.size(); i++) {
                Simpatda simpatda = (Simpatda) listTagihanReklame.get(i);
                inqueryProses.setsNoId(simpatda.getId());
                String raw_respon = "";
                try {
                    // TODO code application logic here
                    ByteArrayOutputStream out = new ByteArrayOutputStream();
                    SOAPConnectionFactory soapConnectionFactory = SOAPConnectionFactory.newInstance();
                    SOAPConnection soapConnection = soapConnectionFactory.createConnection();
                    String url = AppSetting.IP_BANK_BPD;//"http://192.168.201.78:88/index.asmx";
                    SOAPMessage soapResponse = soapConnection.call(createSOAPRequest(inqueryProses), url);
                    soapResponse.writeTo(System.out);

                    soapResponse.writeTo(out);
                    raw_respon = new String(out.toByteArray());
                    System.out.println("SOAP Respon = " + raw_respon);
                    resp_code = StringUtils.substringBetween(raw_respon, "<code>", "</code>");
                    resp_message = StringUtils.substringBetween(raw_respon, "<message>", "</message>");

                    System.out.println("=============================================");
                    System.out.println("GET STATUS");
                    System.out.println("Respone Code = " + resp_code);
                    System.out.println("Respone Code = " + resp_message);
                    System.out.println("=============================================");

                    Source sourceContent = soapResponse.getSOAPPart().getContent();
                    TransformerFactory tf = TransformerFactory.newInstance();
                    Transformer transformer = tf.newTransformer();
                    DOMResult result = new DOMResult();
                    transformer.transform(sourceContent, result);
                    Document doc = (Document) result.getNode();
                    String tag = "Table";
                    String attr = "diffgr:id";
                    String attrValue = "Table1";
                    NodeList list = doc.getElementsByTagName("Table");
                    Element tableNode = null;
                    int count = 0;

                    for (int k = 0; k < list.getLength(); k++) {

                        Tagihan tagihan = new Tagihan();

                        count = count + 1;
                        tableNode = ((Element) list.item(k));

                        String childId = "id";
                        Node nodeId = (Node) tableNode.getElementsByTagName(childId).item(0);
                        String id = nodeId.getTextContent();

                        String childNoId = "no_id";
                        Node nodeNoId = (Node) tableNode.getElementsByTagName(childNoId).item(0);
                        String no_id = nodeNoId.getTextContent();

                        String childNama = "nama";
                        Node nodeNama = (Node) tableNode.getElementsByTagName(childNama).item(0);
                        String nama = nodeNama.getTextContent();

                        String childTagihan = "tagihan";
                        Node nodeTagihan = (Node) tableNode.getElementsByTagName(childTagihan).item(0);
                        String tagihanPajak = nodeTagihan.getTextContent();

                        String childInstansi = "instansi_id";
                        Node nodeInstansi = (Node) tableNode.getElementsByTagName(childInstansi).item(0);
                        String instansi = nodeInstansi.getTextContent();

                        String childAlamat = "Alamat";
                        Node nodeAlamat = (Node) tableNode.getElementsByTagName(childAlamat).item(0);
                        String Alamat = nodeAlamat.getTextContent();

                        String childBulan = "Bulan";
                        Node nodeBulan = (Node) tableNode.getElementsByTagName(childBulan).item(0);
                        String Bulan = nodeBulan.getTextContent();

                        String childTahun = "Tahun";
                        Node nodeTahun = (Node) tableNode.getElementsByTagName(childTahun).item(0);
                        String Tahun = nodeTahun.getTextContent();

                        String childPokok = "Pokok";
                        Node nodePokok = (Node) tableNode.getElementsByTagName(childPokok).item(0);
                        String Pokok = nodePokok.getTextContent();

                        String childDenda = "Denda";
                        Node nodeDenda = (Node) tableNode.getElementsByTagName(childDenda).item(0);
                        String Denda = nodeDenda.getTextContent();

                        String childsts_bayar = "sts_bayar";
                        Node nodests_bayar = (Node) tableNode.getElementsByTagName(childsts_bayar).item(0);
                        String sts_bayar = nodests_bayar.getTextContent();
                        
                        String childsts_tglawal = "TanggalAwal";
                        Node nodests_tglawal = (Node) tableNode.getElementsByTagName(childsts_tglawal).item(0);
                        String tglAwal = nodests_tglawal.getTextContent();
                        
                        String childsts_tglakhir = "TanggalAkhir";
                        Node nodests_akhir = (Node) tableNode.getElementsByTagName(childsts_tglakhir).item(0);
                        String tglAkhir = nodests_akhir.getTextContent();
                        
                        String childsts_keterangan = "Keterangan";
                        Node nodests_keterangan = (Node) tableNode.getElementsByTagName(childsts_keterangan).item(0);
                        String keterangan = nodests_keterangan.getTextContent();
                        
                        String childsts_npwpd = "NPWPD";
                        Node nodests_npwpd = (Node) tableNode.getElementsByTagName(childsts_npwpd).item(0);
                        String npwpd = nodests_npwpd.getTextContent();

                        tagihan.setId(id);//1
                        tagihan.setNoId(no_id);
                        tagihan.setNama(nama);//2
                        tagihan.setTagihan(tagihanPajak);//3
                        tagihan.setInstansiId(instansi);//4
                        tagihan.setAlamat(Alamat);//5
                        tagihan.setBulan(Bulan);//6
                        tagihan.setTahun(Tahun);//7
                        tagihan.setPokok(Pokok);//8
                        tagihan.setDenda(Denda);//9
                        tagihan.setStsBayar(sts_bayar);//1
                        tagihan.setTanggalAwal(tglAwal);
                        tagihan.setTanggalAkhir(tglAkhir);
                        tagihan.setNpwpd(npwpd);
                        tagihan.setKetTagihanLain(keterangan);
                        listTagihan.add(tagihan);
                    }
                    setLogErorInquery(""+getLogErorInquery()+" Berhasil ");
                } catch (Exception ex) {
                    ex.printStackTrace();
                    setLogErorInquery("  Gagal Cek Koneksi, Respon : "+raw_respon+" Exception : "+ex);
                }
            }
            
        } else if (AppSetting.TYPE_APP_BACKOFFICE_REKLAME == AppSetting.APP_PHRH){
            //cek list semua invoice di 
            String whereClause = ""; 
            if(!inqueryProses.getsNoId().equals("")){
                    whereClause = " WHERE npwpd_search='"+inqueryProses.getsNoId()+"' ";
            }
            
            if(!inqueryProses.getsNoInvoice().equals("")){
                if(whereClause.equals("")){
                        whereClause = "  WHERE kode_id='"+inqueryProses.getsNoInvoice()+"' ";
                }else{
                        whereClause += " AND kode_id='"+inqueryProses.getsNoInvoice()+"' ";
                }
            }else{
                if(whereClause.equals("")){
                        whereClause = "  WHERE kode_id='"+inqueryProses.getsNoInvoice()+"' ";
                }
            }
            
            Vector listTagihanReklame = SessSimpatda.getListSimpatdaReklameHLengkap(whereClause);
            for (int i = 0; i < listTagihanReklame.size(); i++) {
                Simpatda simpatda = (Simpatda) listTagihanReklame.get(i);
                inqueryProses.setsNoId(simpatda.getId());
                String raw_respon ="";
                try {
                    // TODO code application logic here
                    ByteArrayOutputStream out = new ByteArrayOutputStream();
                    SOAPConnectionFactory soapConnectionFactory = SOAPConnectionFactory.newInstance();
                    SOAPConnection soapConnection = soapConnectionFactory.createConnection();
                    String url = AppSetting.IP_BANK_BPD;//"http://192.168.201.78:88/index.asmx";
                    SOAPMessage soapResponse = soapConnection.call(createSOAPRequest(inqueryProses), url);
                    soapResponse.writeTo(System.out);

                    soapResponse.writeTo(out);
                    raw_respon = new String(out.toByteArray());
                    System.out.println("SOAP Respon = " + raw_respon);
                    resp_code = StringUtils.substringBetween(raw_respon, "<code>", "</code>");
                    resp_message = StringUtils.substringBetween(raw_respon, "<message>", "</message>");

                    System.out.println("=============================================");
                    System.out.println("GET STATUS");
                    System.out.println("Respone Code = " + resp_code);
                    System.out.println("Respone Code = " + resp_message);
                    System.out.println("=============================================");
                    
                    Source sourceContent = soapResponse.getSOAPPart().getContent();
                    TransformerFactory tf = TransformerFactory.newInstance();
                    Transformer transformer = tf.newTransformer();
                    DOMResult result = new DOMResult();
                    transformer.transform(sourceContent, result);
                    Document doc = (Document) result.getNode();
                    String tag = "Table";
                    String attr = "diffgr:id";
                    String attrValue = "Table1";
                    NodeList list = doc.getElementsByTagName("Table");
                    Element tableNode = null;
                    int count = 0;

                    for (int k = 0; k < list.getLength(); k++) {

                        Tagihan tagihan = new Tagihan();

                        count = count + 1;
                        tableNode = ((Element) list.item(k));

                        String childId = "id";
                        Node nodeId = (Node) tableNode.getElementsByTagName(childId).item(0);
                        String id = nodeId.getTextContent();

                        String childNoId = "no_id";
                        Node nodeNoId = (Node) tableNode.getElementsByTagName(childNoId).item(0);
                        String no_id = nodeNoId.getTextContent();

                        String childNama = "nama";
                        Node nodeNama = (Node) tableNode.getElementsByTagName(childNama).item(0);
                        String nama = nodeNama.getTextContent();

                        String childTagihan = "tagihan";
                        Node nodeTagihan = (Node) tableNode.getElementsByTagName(childTagihan).item(0);
                        String tagihanPajak = nodeTagihan.getTextContent();

                        String childInstansi = "instansi_id";
                        Node nodeInstansi = (Node) tableNode.getElementsByTagName(childInstansi).item(0);
                        String instansi = nodeInstansi.getTextContent();

                        String childAlamat = "Alamat";
                        Node nodeAlamat = (Node) tableNode.getElementsByTagName(childAlamat).item(0);
                        String Alamat = nodeAlamat.getTextContent();

                        String childBulan = "Bulan";
                        Node nodeBulan = (Node) tableNode.getElementsByTagName(childBulan).item(0);
                        String Bulan = nodeBulan.getTextContent();

                        String childTahun = "Tahun";
                        Node nodeTahun = (Node) tableNode.getElementsByTagName(childTahun).item(0);
                        String Tahun = nodeTahun.getTextContent();

                        String childPokok = "TagihanPajak";
                        Node nodePokok = (Node) tableNode.getElementsByTagName(childPokok).item(0);
                        String Pokok = nodePokok.getTextContent();

                        String childDenda = "TagihanDenda";
                        Node nodeDenda = (Node) tableNode.getElementsByTagName(childDenda).item(0);
                        String Denda = nodeDenda.getTextContent();
                        
                        String childTagihanAdmn = "TagihanAdmin";
                        Node nodeTagAdmin = (Node) tableNode.getElementsByTagName(childTagihanAdmn).item(0);
                        String TagihanAdmin = nodeTagAdmin.getTextContent();

                        String childsts_bayar = "sts_bayar";
                        Node nodests_bayar = (Node) tableNode.getElementsByTagName(childsts_bayar).item(0);
                        String sts_bayar = nodests_bayar.getTextContent();
                        
                        String childsts_JenisUsaha = "JenisUsaha";
                        Node nodests_JenisUsaha = (Node) tableNode.getElementsByTagName(childsts_JenisUsaha).item(0);
                        String jenisUsaha = nodests_JenisUsaha.getTextContent();
                        
                        String childsts_npwpd = "NPWPD";
                        Node nodests_npwpd = (Node) tableNode.getElementsByTagName(childsts_npwpd).item(0);
                        String npwpd = nodests_npwpd.getTextContent();
                        
                        String childsts_jatuhTempo = "TanggalJatuhTempo";
                        Node nodests_jatuhTempo = (Node) tableNode.getElementsByTagName(childsts_jatuhTempo).item(0);
                        String tglJatuhTempo = nodests_jatuhTempo.getTextContent();
                        
                        String childsts_waktu = "Waktu";
                        Node nodests_waktu = (Node) tableNode.getElementsByTagName(childsts_waktu).item(0);
                        String waktu = nodests_waktu.getTextContent();

                        tagihan.setId(id);//1
                        tagihan.setNoId(no_id);
                        tagihan.setNama(nama);//2
                        tagihan.setTagihan(tagihanPajak);//3
                        tagihan.setInstansiId(instansi);//4
                        tagihan.setAlamat(Alamat);//5
                        tagihan.setBulan(Bulan);//6
                        tagihan.setTahun(Tahun);//7
                        tagihan.setPokok(Pokok);//8
                        tagihan.setDenda(Denda);//9
                        tagihan.setStsBayar(sts_bayar);//1
                        tagihan.setNpwpd(npwpd);
                        tagihan.setJenisUsaha(jenisUsaha);
                        tagihan.setTagihanAdmin(TagihanAdmin);
                        tagihan.setWaktu(waktu);
                        
                        tagihan.setTanggalJatuhTempo(tglJatuhTempo);
                        
                        listTagihan.add(tagihan);
                    }
                    setLogErorInquery(""+getLogErorInquery()+" Berhasil ");
                } catch (Exception ex) {
                    ex.printStackTrace();
                    setLogErorInquery(" Gagal Cek Koneksi, Respon : "+raw_respon+" Exception : "+ex);
                }
            }
        }else {
            String raw_respon="";
            try {
                // TODO code application logic here
                ByteArrayOutputStream out = new ByteArrayOutputStream();
                SOAPConnectionFactory soapConnectionFactory = SOAPConnectionFactory.newInstance();
                SOAPConnection soapConnection = soapConnectionFactory.createConnection();
                final boolean isHttps;
                String url = ""+AppSetting.IP_BANK_BPD;
                isHttps = url.toLowerCase().startsWith("https");
                if (isHttps) {
                    trustAllCertificates(url);
                }
                SOAPMessage soapResponse = soapConnection.call(createSOAPRequest(inqueryProses), url);
                soapResponse.writeTo(System.out);

               soapResponse.writeTo(out);
                raw_respon = new String(out.toByteArray());
                System.out.println("SOAP Respon = " + raw_respon);
                JSONObject responSoap = new JSONObject(getRespon(out));
                JSONArray responObj = (JSONArray) responSoap.get("data");
                raw_respon = responSoap.getString("message");
                System.out.println("=============================================");
                System.out.println("GET STATUS");
                System.out.println("Respone Code = " + responSoap.getString("code"));
                System.out.println("Respone Code = " + responSoap.getString("message"));
                System.out.println("=============================================");
                
                for (int i = 0; i < responObj.length(); i++) {
                    JSONObject data = (JSONObject) responObj.get(i);
                    
                    Tagihan tagihan = new Tagihan();
                    HashMap<String,String> dataViewSimpatdata = PstESPTPD.listFromViewSipatdata(data.getString("Nomor Tagihan"));
                    
                    tagihan.setId(data.getString("recordId"));//1
                    tagihan.setNoId(data.getString("Nomor Tagihan"));
                    tagihan.setNama(data.getString("nama"));//2
                    tagihan.setTagihan(data.getString("tagihan"));//3
                    tagihan.setInstansiId(data.getString("instansi"));//4
                    tagihan.setAlamat(data.getString("Alamat Pemohon"));//5
                    tagihan.setBulan(dataViewSimpatdata.get("bulan"));//6
                    tagihan.setTahun(dataViewSimpatdata.get("tahun"));//7
                    tagihan.setPokok(data.getString("Pokok"));//8
                    tagihan.setDenda(data.getString("Denda"));//9
                    tagihan.setStsBayar(data.getString("sts_bayar"));//10
                    tagihan.setNpwpd(dataViewSimpatdata.get("npwpd"));//11

                    listTagihan.add(tagihan);
                }
                setLogErorInquery(""+getLogErorInquery()+" Berhasil ");
            } catch (Exception ex) {
                ex.printStackTrace();
                 setLogErorInquery("<div style=\"background-color: red;color:white;height:20px\"> Gagal Cek Koneksi, Respon : "+raw_respon+" Exception : "+ex.getMessage()+"</div>");
            }
        }

        return listTagihan;
    }
    //28-11-2019 2017132
    public Vector InqueryJALAN(InqueryProses inqueryProses) {
        String resp_code = new String();
        String resp_message = new String();
        Vector listTagihan = new Vector();
        setLogErorInquery("Proses Inquery : ");
        if (AppSetting.TYPE_APP_BACKOFFICE_JALAN == AppSetting.APP_OPEN_PHR) {
            //cek list semua invoice di 
            String whereClause = ""; 
            if(!inqueryProses.getsNoId().equals("")){
                    whereClause = " WHERE npwpd='"+inqueryProses.getsNoId()+"' ";
            }
            
            if(!inqueryProses.getsNoInvoice().equals("")){
                if(whereClause.equals("")){
                        whereClause = "  WHERE sNoId='"+inqueryProses.getsNoInvoice()+"' ";
                }else{
                        whereClause = " AND sNoId='"+inqueryProses.getsNoInvoice()+"' ";
                }
            }else{
                /*if(whereClause.equals("")){
                        whereClause = "  WHERE sNoId='"+inqueryProses.getsNoInvoice()+"' ";
                }*/
            }
            
            Vector listTagihanJalan = SessSimpatda.getListSimpatdaOpenJalan(whereClause);
            for (int i = 0; i < listTagihanJalan.size(); i++) {
                Simpatda simpatda = (Simpatda) listTagihanJalan.get(i);
                inqueryProses.setsNoId(simpatda.getId());
                String raw_respon = "";
                try {
                    // TODO code application logic here
                    ByteArrayOutputStream out = new ByteArrayOutputStream();
                    SOAPConnectionFactory soapConnectionFactory = SOAPConnectionFactory.newInstance();
                    SOAPConnection soapConnection = soapConnectionFactory.createConnection();
                    String url = AppSetting.IP_BANK_BPD;//"http://192.168.201.78:88/index.asmx";
                    SOAPMessage soapResponse = soapConnection.call(createSOAPRequest(inqueryProses), url);
                    soapResponse.writeTo(System.out);

                    soapResponse.writeTo(out);
                    raw_respon = new String(out.toByteArray());
                    System.out.println("SOAP Respon = " + raw_respon);
                    resp_code = StringUtils.substringBetween(raw_respon, "<code>", "</code>");
                    resp_message = StringUtils.substringBetween(raw_respon, "<message>", "</message>");

                    System.out.println("=============================================");
                    System.out.println("GET STATUS");
                    System.out.println("Respone Code = " + resp_code);
                    System.out.println("Respone Code = " + resp_message);
                    System.out.println("=============================================");

                    Source sourceContent = soapResponse.getSOAPPart().getContent();
                    TransformerFactory tf = TransformerFactory.newInstance();
                    Transformer transformer = tf.newTransformer();
                    DOMResult result = new DOMResult();
                    transformer.transform(sourceContent, result);
                    Document doc = (Document) result.getNode();
                    String tag = "Table";
                    String attr = "diffgr:id";
                    String attrValue = "Table1";
                    NodeList list = doc.getElementsByTagName("Table");
                    Element tableNode = null;
                    int count = 0;

                    for (int k = 0; k < list.getLength(); k++) {

                        Tagihan tagihan = new Tagihan();

                        count = count + 1;
                        tableNode = ((Element) list.item(k));

                        String childId = "id";
                        Node nodeId = (Node) tableNode.getElementsByTagName(childId).item(0);
                        String id = nodeId.getTextContent();

                        String childNoId = "no_id";
                        Node nodeNoId = (Node) tableNode.getElementsByTagName(childNoId).item(0);
                        String no_id = nodeNoId.getTextContent();

                        String childNama = "nama";
                        Node nodeNama = (Node) tableNode.getElementsByTagName(childNama).item(0);
                        String nama = nodeNama.getTextContent();

                        String childTagihan = "tagihan";
                        Node nodeTagihan = (Node) tableNode.getElementsByTagName(childTagihan).item(0);
                        String tagihanPajak = nodeTagihan.getTextContent();

                        String childInstansi = "instansi_id";
                        Node nodeInstansi = (Node) tableNode.getElementsByTagName(childInstansi).item(0);
                        String instansi = nodeInstansi.getTextContent();

                        String childAlamat = "Alamat";
                        Node nodeAlamat = (Node) tableNode.getElementsByTagName(childAlamat).item(0);
                        String Alamat = nodeAlamat.getTextContent();

                        String childBulan = "Bulan";
                        Node nodeBulan = (Node) tableNode.getElementsByTagName(childBulan).item(0);
                        String Bulan = nodeBulan.getTextContent();

                        String childTahun = "Tahun";
                        Node nodeTahun = (Node) tableNode.getElementsByTagName(childTahun).item(0);
                        String Tahun = nodeTahun.getTextContent();

                        String childPokok = "Pokok";
                        Node nodePokok = (Node) tableNode.getElementsByTagName(childPokok).item(0);
                        String Pokok = nodePokok.getTextContent();

                        String childDenda = "Denda";
                        Node nodeDenda = (Node) tableNode.getElementsByTagName(childDenda).item(0);
                        String Denda = nodeDenda.getTextContent();

                        String childsts_bayar = "sts_bayar";
                        Node nodests_bayar = (Node) tableNode.getElementsByTagName(childsts_bayar).item(0);
                        String sts_bayar = nodests_bayar.getTextContent();
                        
                        String childsts_tglawal = "TanggalAwal";
                        Node nodests_tglawal = (Node) tableNode.getElementsByTagName(childsts_tglawal).item(0);
                        String tglAwal = nodests_tglawal.getTextContent();
                        
                        String childsts_tglakhir = "TanggalAkhir";
                        Node nodests_akhir = (Node) tableNode.getElementsByTagName(childsts_tglakhir).item(0);
                        String tglAkhir = nodests_akhir.getTextContent();
                        
                        String childsts_keterangan = "Keterangan";
                        Node nodests_keterangan = (Node) tableNode.getElementsByTagName(childsts_keterangan).item(0);
                        String keterangan = nodests_keterangan.getTextContent();
                        
                        String childsts_npwpd = "NPWPD";
                        Node nodests_npwpd = (Node) tableNode.getElementsByTagName(childsts_npwpd).item(0);
                        String npwpd = nodests_npwpd.getTextContent();

                        tagihan.setId(id);//1
                        tagihan.setNoId(no_id);
                        tagihan.setNama(nama);//2
                        tagihan.setTagihan(tagihanPajak);//3
                        tagihan.setInstansiId(instansi);//4
                        tagihan.setAlamat(Alamat);//5
                        tagihan.setBulan(Bulan);//6
                        tagihan.setTahun(Tahun);//7
                        tagihan.setPokok(Pokok);//8
                        tagihan.setDenda(Denda);//9
                        tagihan.setStsBayar(sts_bayar);//1
                        tagihan.setTanggalAwal(tglAwal);
                        tagihan.setTanggalAkhir(tglAkhir);
                        tagihan.setNpwpd(npwpd);
                        tagihan.setKetTagihanLain(keterangan);
                        listTagihan.add(tagihan);
                    }
                    setLogErorInquery(""+getLogErorInquery()+" Berhasil ");
                } catch (Exception ex) {
                    ex.printStackTrace();
                    setLogErorInquery("  Gagal Cek Koneksi, Respon : "+raw_respon+" Exception : "+ex);
                }
            }
            
        } else if (AppSetting.TYPE_APP_BACKOFFICE_JALAN == AppSetting.APP_PHRH){
            //cek list semua invoice di 
            String whereClause = ""; 
            if(!inqueryProses.getsNoId().equals("")){
                    whereClause = " WHERE npwpd_search='"+inqueryProses.getsNoId()+"' ";
            }
            
            if(!inqueryProses.getsNoInvoice().equals("")){
                if(whereClause.equals("")){
                        whereClause = "  WHERE kode_id='"+inqueryProses.getsNoInvoice()+"' ";
                }else{
                        whereClause += " AND kode_id='"+inqueryProses.getsNoInvoice()+"' ";
                }
            }else{
                if(whereClause.equals("")){
                        whereClause = "  WHERE kode_id='"+inqueryProses.getsNoInvoice()+"' ";
                }
            }
            
            Vector listTagihanJalan = SessSimpatda.getListSimpatdaJalanHLengkap(whereClause);
            for (int i = 0; i < listTagihanJalan.size(); i++) {
                Simpatda simpatda = (Simpatda) listTagihanJalan.get(i);
                inqueryProses.setsNoId(simpatda.getId());
                String raw_respon ="";
                try {
                    // TODO code application logic here
                    ByteArrayOutputStream out = new ByteArrayOutputStream();
                    SOAPConnectionFactory soapConnectionFactory = SOAPConnectionFactory.newInstance();
                    SOAPConnection soapConnection = soapConnectionFactory.createConnection();
                    String url = AppSetting.IP_BANK_BPD;//"http://192.168.201.78:88/index.asmx";
                    SOAPMessage soapResponse = soapConnection.call(createSOAPRequest(inqueryProses), url);
                    soapResponse.writeTo(System.out);

                    soapResponse.writeTo(out);
                    raw_respon = new String(out.toByteArray());
                    System.out.println("SOAP Respon = " + raw_respon);
                    resp_code = StringUtils.substringBetween(raw_respon, "<code>", "</code>");
                    resp_message = StringUtils.substringBetween(raw_respon, "<message>", "</message>");

                    System.out.println("=============================================");
                    System.out.println("GET STATUS");
                    System.out.println("Respone Code = " + resp_code);
                    System.out.println("Respone Code = " + resp_message);
                    System.out.println("=============================================");
                    
                    Source sourceContent = soapResponse.getSOAPPart().getContent();
                    TransformerFactory tf = TransformerFactory.newInstance();
                    Transformer transformer = tf.newTransformer();
                    DOMResult result = new DOMResult();
                    transformer.transform(sourceContent, result);
                    Document doc = (Document) result.getNode();
                    String tag = "Table";
                    String attr = "diffgr:id";
                    String attrValue = "Table1";
                    NodeList list = doc.getElementsByTagName("Table");
                    Element tableNode = null;
                    int count = 0;

                    for (int k = 0; k < list.getLength(); k++) {

                        Tagihan tagihan = new Tagihan();

                        count = count + 1;
                        tableNode = ((Element) list.item(k));

                        String childId = "id";
                        Node nodeId = (Node) tableNode.getElementsByTagName(childId).item(0);
                        String id = nodeId.getTextContent();

                        String childNoId = "no_id";
                        Node nodeNoId = (Node) tableNode.getElementsByTagName(childNoId).item(0);
                        String no_id = nodeNoId.getTextContent();

                        String childNama = "nama";
                        Node nodeNama = (Node) tableNode.getElementsByTagName(childNama).item(0);
                        String nama = nodeNama.getTextContent();

                        String childTagihan = "tagihan";
                        Node nodeTagihan = (Node) tableNode.getElementsByTagName(childTagihan).item(0);
                        String tagihanPajak = nodeTagihan.getTextContent();

                        String childInstansi = "instansi_id";
                        Node nodeInstansi = (Node) tableNode.getElementsByTagName(childInstansi).item(0);
                        String instansi = nodeInstansi.getTextContent();

                        String childAlamat = "Alamat";
                        Node nodeAlamat = (Node) tableNode.getElementsByTagName(childAlamat).item(0);
                        String Alamat = nodeAlamat.getTextContent();

                        String childBulan = "Bulan";
                        Node nodeBulan = (Node) tableNode.getElementsByTagName(childBulan).item(0);
                        String Bulan = nodeBulan.getTextContent();

                        String childTahun = "Tahun";
                        Node nodeTahun = (Node) tableNode.getElementsByTagName(childTahun).item(0);
                        String Tahun = nodeTahun.getTextContent();

                        String childPokok = "TagihanPajak";
                        Node nodePokok = (Node) tableNode.getElementsByTagName(childPokok).item(0);
                        String Pokok = nodePokok.getTextContent();

                        String childDenda = "TagihanDenda";
                        Node nodeDenda = (Node) tableNode.getElementsByTagName(childDenda).item(0);
                        String Denda = nodeDenda.getTextContent();
                        
                        String childTagihanAdmn = "TagihanAdmin";
                        Node nodeTagAdmin = (Node) tableNode.getElementsByTagName(childTagihanAdmn).item(0);
                        String TagihanAdmin = nodeTagAdmin.getTextContent();

                        String childsts_bayar = "sts_bayar";
                        Node nodests_bayar = (Node) tableNode.getElementsByTagName(childsts_bayar).item(0);
                        String sts_bayar = nodests_bayar.getTextContent();
                        
                        String childsts_JenisUsaha = "JenisUsaha";
                        Node nodests_JenisUsaha = (Node) tableNode.getElementsByTagName(childsts_JenisUsaha).item(0);
                        String jenisUsaha = nodests_JenisUsaha.getTextContent();
                        
                        String childsts_npwpd = "NPWPD";
                        Node nodests_npwpd = (Node) tableNode.getElementsByTagName(childsts_npwpd).item(0);
                        String npwpd = nodests_npwpd.getTextContent();
                        
                        String childsts_jatuhTempo = "TanggalJatuhTempo";
                        Node nodests_jatuhTempo = (Node) tableNode.getElementsByTagName(childsts_jatuhTempo).item(0);
                        String tglJatuhTempo = nodests_jatuhTempo.getTextContent();
                        
                        String childsts_waktu = "Waktu";
                        Node nodests_waktu = (Node) tableNode.getElementsByTagName(childsts_waktu).item(0);
                        String waktu = nodests_waktu.getTextContent();

                        tagihan.setId(id);//1
                        tagihan.setNoId(no_id);
                        tagihan.setNama(nama);//2
                        tagihan.setTagihan(tagihanPajak);//3
                        tagihan.setInstansiId(instansi);//4
                        tagihan.setAlamat(Alamat);//5
                        tagihan.setBulan(Bulan);//6
                        tagihan.setTahun(Tahun);//7
                        tagihan.setPokok(Pokok);//8
                        tagihan.setDenda(Denda);//9
                        tagihan.setStsBayar(sts_bayar);//1
                        tagihan.setNpwpd(npwpd);
                        tagihan.setJenisUsaha(jenisUsaha);
                        tagihan.setTagihanAdmin(TagihanAdmin);
                        tagihan.setWaktu(waktu);
                        
                        tagihan.setTanggalJatuhTempo(tglJatuhTempo);
                        
                        listTagihan.add(tagihan);
                    }
                    setLogErorInquery(""+getLogErorInquery()+" Berhasil ");
                } catch (Exception ex) {
                    ex.printStackTrace();
                    setLogErorInquery(" Gagal Cek Koneksi, Respon : "+raw_respon+" Exception : "+ex);
                }
            }
        }else {
            String raw_respon="";
            try {
                // TODO code application logic here
                ByteArrayOutputStream out = new ByteArrayOutputStream();
                SOAPConnectionFactory soapConnectionFactory = SOAPConnectionFactory.newInstance();
                SOAPConnection soapConnection = soapConnectionFactory.createConnection();
                final boolean isHttps;
                String url = ""+AppSetting.IP_BANK_BPD;
                isHttps = url.toLowerCase().startsWith("https");
                if (isHttps) {
                    trustAllCertificates(url);
                }
                SOAPMessage soapResponse = soapConnection.call(createSOAPRequest(inqueryProses), url);
                soapResponse.writeTo(System.out);

                soapResponse.writeTo(out);
                raw_respon = new String(out.toByteArray());
                System.out.println("SOAP Respon = " + raw_respon);
                JSONObject responSoap = new JSONObject(getRespon(out));
                JSONArray responObj = (JSONArray) responSoap.get("data");
                raw_respon = responSoap.getString("message");
                System.out.println("=============================================");
                System.out.println("GET STATUS");
                System.out.println("Respone Code = " + responSoap.getString("code"));
                System.out.println("Respone Code = " + responSoap.getString("message"));
                System.out.println("=============================================");
                int count = 0;

                for (int i = 0; i < responObj.length(); i++) {
                    JSONObject data = (JSONObject) responObj.get(i);
                    
                    Tagihan tagihan = new Tagihan();
                    
                    tagihan.setId(data.getString("recordId"));//1
                    tagihan.setNoId(data.getString("Nomor Tagihan"));
                    tagihan.setNama(data.getString("nama"));//2
                    tagihan.setTagihan(data.getString("tagihan"));//3
                    tagihan.setInstansiId(data.getString("instansi"));//4
                    tagihan.setAlamat(data.getString("Alamat"));//5
                    tagihan.setBulan(data.getString("Bulan"));//6
                    tagihan.setTahun(data.getString("Tahun"));//7
                    tagihan.setPokok(data.getString("Tagihan Pajak"));//8
                    tagihan.setDenda(data.getString("Tagihan Denda"));//9
                    tagihan.setStsBayar(data.getString("sts_bayar"));//10
                    tagihan.setNpwpd(data.getString("NPWPD"));//11

                    listTagihan.add(tagihan);
                }
                setLogErorInquery(""+getLogErorInquery()+" Berhasil ");
            } catch (Exception ex) {
                ex.printStackTrace();
                 setLogErorInquery("<div style=\"background-color: red;color:white;height:20px\"> Gagal Cek Koneksi, Respon : "+raw_respon+" Exception : "+ex.getMessage()+"</div>");
            }
        }

        return listTagihan;
    }

    public Vector InqueryPBB(InqueryProses inqueryProses) {
        String resp_code = new String();
        String resp_message = new String();
        Vector listTagihan = new Vector();
        try {
            // TODO code application logic here
            ByteArrayOutputStream out = new ByteArrayOutputStream();
            SOAPConnectionFactory soapConnectionFactory = SOAPConnectionFactory.newInstance();
            SOAPConnection soapConnection = soapConnectionFactory.createConnection();
            String url = AppSetting.IP_BANK_BPD;//"http://192.168.201.78:88/index.asmx";
            SOAPMessage soapResponse = soapConnection.call(createSOAPRequest(inqueryProses), url);
            soapResponse.writeTo(System.out);

            soapResponse.writeTo(out);
            String raw_respon = new String(out.toByteArray());
            System.out.println("SOAP Respon = " + raw_respon);
            resp_code = StringUtils.substringBetween(raw_respon, "<code>", "</code>");
            resp_message = StringUtils.substringBetween(raw_respon, "<message>", "</message>");

            System.out.println("=============================================");
            System.out.println("GET STATUS");
            System.out.println("Respone Code = " + resp_code);
            System.out.println("Respone Code = " + resp_message);
            System.out.println("=============================================");

            Source sourceContent = soapResponse.getSOAPPart().getContent();
            TransformerFactory tf = TransformerFactory.newInstance();
            Transformer transformer = tf.newTransformer();
            DOMResult result = new DOMResult();
            transformer.transform(sourceContent, result);
            Document doc = (Document) result.getNode();
            String tag = "Table";
            String attr = "diffgr:id";
            String attrValue = "Table1";
            NodeList list = doc.getElementsByTagName("Table");
            Element tableNode = null;
            int count = 0;

            for (int i = 0; i < list.getLength(); i++) {

                Tagihan tagihan = new Tagihan();

                count = count + 1;
                tableNode = ((Element) list.item(i));

                String childId = "id";
                Node nodeId = (Node) tableNode.getElementsByTagName(childId).item(0);
                String id = nodeId.getTextContent();

                String childInstansi = "instansi_id";
                Node nodeInstansi = (Node) tableNode.getElementsByTagName(childInstansi).item(0);
                String instansi = nodeInstansi.getTextContent();

                String childNoId = "no_id";
                Node nodeNoId = (Node) tableNode.getElementsByTagName(childNoId).item(0);
                String no_id = nodeNoId.getTextContent();

                String childNama = "nama";
                Node nodeNama = (Node) tableNode.getElementsByTagName(childNama).item(0);
                String nama = nodeNama.getTextContent();

                String childTagihan = "tagihan";
                Node nodeTagihan = (Node) tableNode.getElementsByTagName(childTagihan).item(0);
                String tagihanPajak = nodeTagihan.getTextContent();

                String childAlamat = "AlamatWP";
                Node nodeAlamat = (Node) tableNode.getElementsByTagName(childAlamat).item(0);
                String Alamat = nodeAlamat.getTextContent();

                String childNPWP = "NPWP";
                Node nodeNPWP = (Node) tableNode.getElementsByTagName(childNPWP).item(0);
                String NPWP = nodeNPWP.getTextContent();

                String childLetakObjekPajak = "LetakObjekPajak";
                Node nodeLetakObjekPajak = (Node) tableNode.getElementsByTagName(childLetakObjekPajak).item(0);
                String LetakObjekPajak = nodeLetakObjekPajak.getTextContent();

                String childTahun = "Tahun";
                Node nodeTahun = (Node) tableNode.getElementsByTagName(childTahun).item(0);
                String Tahun = nodeTahun.getTextContent();

                String childTglJatuhTempo = "TglJatuhTempo";
                Node nodeTglJatuhTempo = (Node) tableNode.getElementsByTagName(childTglJatuhTempo).item(0);
                String TglJatuhTempo = nodeTglJatuhTempo.getTextContent();

                String childLuasBumi = "LuasBumi";
                Node nodeLuasBumi = (Node) tableNode.getElementsByTagName(childLuasBumi).item(0);
                String luasBumi = nodeLuasBumi.getTextContent();

                String childLuasBangunan = "LuasBangunan";
                Node nodeLuasBangunan = (Node) tableNode.getElementsByTagName(childLuasBangunan).item(0);
                String LuasBangunan = nodeLuasBangunan.getTextContent();

                String childNJOPBumi = "NJOPBumi";
                Node nodeNJOPBumi = (Node) tableNode.getElementsByTagName(childNJOPBumi).item(0);
                String NJOPBumi = nodeNJOPBumi.getTextContent();

                String childNJOPBangunan = "NJOPBangunan";
                Node nodechildNJOPBangunan = (Node) tableNode.getElementsByTagName(childNJOPBangunan).item(0);
                String nJOPBangunan = nodechildNJOPBangunan.getTextContent();

                String childNJOPTKP = "NJOPTKP";
                Node nodeNJOPTKP = (Node) tableNode.getElementsByTagName(childNJOPTKP).item(0);
                String nJOPTKP = nodeNJOPTKP.getTextContent();

                String childDenda = "Denda";
                Node nodeDenda = (Node) tableNode.getElementsByTagName(childDenda).item(0);
                String denda = nodeDenda.getTextContent();

                String childFormula = "Formula";
                Node nodeFormula = (Node) tableNode.getElementsByTagName(childFormula).item(0);
                String formula = nodeFormula.getTextContent();

                String childTerbilang = "Terbilang";
                Node nodeTerbilang = (Node) tableNode.getElementsByTagName(childTerbilang).item(0);
                String terbilang = nodeTerbilang.getTextContent();

                String childsts_bayar = "sts_bayar";
                Node nodests_bayar = (Node) tableNode.getElementsByTagName(childsts_bayar).item(0);
                String sts_bayar = nodests_bayar.getTextContent();

                tagihan.setId(id);//1
                tagihan.setNoId(no_id);
                tagihan.setNama(nama);//2
                tagihan.setTagihan(tagihanPajak);//3
                tagihan.setInstansiId(instansi);//4
                tagihan.setAlamat(Alamat);//5
                tagihan.setnPWP(NPWP);
                tagihan.setLetakObjekPajak(LetakObjekPajak);
                tagihan.setTahun(Tahun);//7
                tagihan.setTglJatuhTempo(TglJatuhTempo);
                tagihan.setLuasBumi(luasBumi);
                tagihan.setLuasBangunan(LuasBangunan);
                tagihan.setnJOPBumi(NJOPBumi);
                tagihan.setnJOPBangunan(nJOPBangunan);
                tagihan.setnJOPTKP(nJOPTKP);
                tagihan.setDenda(denda);//9
                tagihan.setFormula(formula);
                tagihan.setTerbilang(terbilang);
                tagihan.setStsBayar(sts_bayar);//1

                listTagihan.add(tagihan);
            }

        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return listTagihan;
    }

    public Vector InqueryBPHTB(InqueryProses inqueryProses) {
        String resp_code = new String();
        String resp_message = new String();
        Vector listTagihan = new Vector();
        try {
            // TODO code application logic here
            ByteArrayOutputStream out = new ByteArrayOutputStream();
            SOAPConnectionFactory soapConnectionFactory = SOAPConnectionFactory.newInstance();
            SOAPConnection soapConnection = soapConnectionFactory.createConnection();
            String url = AppSetting.IP_BANK_BPD;//"http://192.168.201.78:88/index.asmx";
            SOAPMessage soapResponse = soapConnection.call(createSOAPRequest(inqueryProses), url);
            soapResponse.writeTo(System.out);

            soapResponse.writeTo(out);
            String raw_respon = new String(out.toByteArray());
            System.out.println("SOAP Respon = " + raw_respon);
            resp_code = StringUtils.substringBetween(raw_respon, "<code>", "</code>");
            resp_message = StringUtils.substringBetween(raw_respon, "<message>", "</message>");

            System.out.println("=============================================");
            System.out.println("GET STATUS");
            System.out.println("Respone Code = " + resp_code);
            System.out.println("Respone Code = " + resp_message);
            System.out.println("=============================================");

            Source sourceContent = soapResponse.getSOAPPart().getContent();
            TransformerFactory tf = TransformerFactory.newInstance();
            Transformer transformer = tf.newTransformer();
            DOMResult result = new DOMResult();
            transformer.transform(sourceContent, result);
            Document doc = (Document) result.getNode();
            String tag = "Table";
            String attr = "diffgr:id";
            String attrValue = "Table1";
            NodeList list = doc.getElementsByTagName("Table");
            Element tableNode = null;
            int count = 0;

            for (int i = 0; i < list.getLength(); i++) {

                Tagihan tagihan = new Tagihan();

                count = count + 1;
                tableNode = ((Element) list.item(i));

                String childId = "id";
                Node nodeId = (Node) tableNode.getElementsByTagName(childId).item(0);
                String id = nodeId.getTextContent();

                String childInstansi = "instansi_id";
                Node nodeInstansi = (Node) tableNode.getElementsByTagName(childInstansi).item(0);
                String instansi = nodeInstansi.getTextContent();

                String childNoId = "no_id";
                Node nodeNoId = (Node) tableNode.getElementsByTagName(childNoId).item(0);
                String no_id = nodeNoId.getTextContent();

                String childNama = "nama";
                Node nodeNama = (Node) tableNode.getElementsByTagName(childNama).item(0);
                String nama = nodeNama.getTextContent();

                String childTagihan = "tagihan";
                Node nodeTagihan = (Node) tableNode.getElementsByTagName(childTagihan).item(0);
                String tagihanPajak = nodeTagihan.getTextContent();

                String childNOP = "NOP";
                Node nodeNOP = (Node) tableNode.getElementsByTagName(childNOP).item(0);
                String NOP = nodeNOP.getTextContent();

                String childLetakObjekPajak = "LetakObjekPajak";
                Node nodeLetakObjekPajak = (Node) tableNode.getElementsByTagName(childLetakObjekPajak).item(0);
                String LetakObjekPajak = nodeLetakObjekPajak.getTextContent();

                String childPokok = "Pokok";
                Node nodePokok = (Node) tableNode.getElementsByTagName(childPokok).item(0);
                String pokok = nodePokok.getTextContent();

                String childDenda = "Denda";
                Node nodeDenda = (Node) tableNode.getElementsByTagName(childDenda).item(0);
                String denda = nodeDenda.getTextContent();

                String childsts_bayar = "sts_bayar";
                Node nodests_bayar = (Node) tableNode.getElementsByTagName(childsts_bayar).item(0);
                String sts_bayar = nodests_bayar.getTextContent();

                tagihan.setId(id);//1
                tagihan.setNoId(no_id);
                tagihan.setNama(nama);//2
                tagihan.setTagihan(tagihanPajak);//3
                tagihan.setInstansiId(instansi);//4
                tagihan.setNop(NOP);
                tagihan.setLetakObjekPajak(LetakObjekPajak);
                tagihan.setPokok(pokok);
                tagihan.setDenda(denda);
                tagihan.setStsBayar(sts_bayar);

                listTagihan.add(tagihan);
            }

        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return listTagihan;
    }
	
	public Vector InqueryBPHTBIprotax(InqueryProses inqueryProses) {
        String resp_code = new String();
        String resp_message = new String();
        Vector listTagihan = new Vector();
        try {
            // TODO code application logic here
            ByteArrayOutputStream out = new ByteArrayOutputStream();
            SOAPConnectionFactory soapConnectionFactory = SOAPConnectionFactory.newInstance();
            SOAPConnection soapConnection = soapConnectionFactory.createConnection();
            String url = AppSetting.IP_BANK_BPD;//"http://192.168.201.78:88/index.asmx";
            SOAPMessage soapResponse = soapConnection.call(createSOAPRequest(inqueryProses), url);
            soapResponse.writeTo(System.out);

            soapResponse.writeTo(out);
            String raw_respon = new String(out.toByteArray());
            System.out.println("SOAP Respon = " + raw_respon);
            resp_code = StringUtils.substringBetween(raw_respon, "<code>", "</code>");
            resp_message = StringUtils.substringBetween(raw_respon, "<message>", "</message>");

            System.out.println("=============================================");
            System.out.println("GET STATUS");
            System.out.println("Respone Code = " + resp_code);
            System.out.println("Respone Code = " + resp_message);
            System.out.println("=============================================");

            Source sourceContent = soapResponse.getSOAPPart().getContent();
            TransformerFactory tf = TransformerFactory.newInstance();
            Transformer transformer = tf.newTransformer();
            DOMResult result = new DOMResult();
            transformer.transform(sourceContent, result);
            Document doc = (Document) result.getNode();
            String tag = "Table";
            String attr = "diffgr:id";
            String attrValue = "Table1";
            NodeList list = doc.getElementsByTagName("Table");
            Element tableNode = null;
            int count = 0;

            for (int i = 0; i < list.getLength(); i++) {

                Tagihan tagihan = new Tagihan();

                count = count + 1;
                tableNode = ((Element) list.item(i));

                String childId = "id";
                Node nodeId = (Node) tableNode.getElementsByTagName(childId).item(0);
                String id = nodeId.getTextContent();

                String childNoId = "no_id";
                Node nodeNoId = (Node) tableNode.getElementsByTagName(childNoId).item(0);
                String no_id = nodeNoId.getTextContent();

                String childNama = "nama";
                Node nodeNama = (Node) tableNode.getElementsByTagName(childNama).item(0);
                String nama = nodeNama.getTextContent();

                String childTagihan = "tagihan";
                Node nodeTagihan = (Node) tableNode.getElementsByTagName(childTagihan).item(0);
                String tagihanPajak = nodeTagihan.getTextContent();
				
				String childInstansi = "instansi_id";
                Node nodeInstansi = (Node) tableNode.getElementsByTagName(childInstansi).item(0);
                String instansi = nodeInstansi.getTextContent();

                String childNOP = "NOP";
                Node nodeNOP = (Node) tableNode.getElementsByTagName(childNOP).item(0);
                String NOP = nodeNOP.getTextContent();

                String childPPAT = "PPAT";
                Node nodePPAT = (Node) tableNode.getElementsByTagName(childPPAT).item(0);
                String PPAT = nodePPAT.getTextContent();

                String childsts_bayar = "sts_bayar";
                Node nodests_bayar = (Node) tableNode.getElementsByTagName(childsts_bayar).item(0);
                String sts_bayar = nodests_bayar.getTextContent();

                tagihan.setId(id);//1
                tagihan.setNoId(no_id);
                tagihan.setNama(nama);//2
                tagihan.setTagihan(tagihanPajak);//3
                tagihan.setInstansiId(instansi);//4
                tagihan.setNop(NOP);
                tagihan.setPpat(PPAT);
                tagihan.setStsBayar(sts_bayar);

                listTagihan.add(tagihan);
            }

        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return listTagihan;
    }

    public Vector InqueryRetribusi(InqueryProses inqueryProses) {
        String resp_code = new String();
        String resp_message = new String();
        Vector listPayment = new Vector();
        try {
            // TODO code application logic here
            ByteArrayOutputStream out = new ByteArrayOutputStream();
            SOAPConnectionFactory soapConnectionFactory = SOAPConnectionFactory.newInstance();
            SOAPConnection soapConnection = soapConnectionFactory.createConnection();
            String url = AppSetting.IP_BANK_BPD;//"http://192.168.201.78:88/index.asmx";
            SOAPMessage soapResponse = soapConnection.call(createSOAPRequest(inqueryProses), url);
            soapResponse.writeTo(System.out);

            soapResponse.writeTo(out);
            String raw_respon = new String(out.toByteArray());
            System.out.println("SOAP Respon = " + raw_respon);
            resp_code = StringUtils.substringBetween(raw_respon, "<code>", "</code>");
            resp_message = StringUtils.substringBetween(raw_respon, "<message>", "</message>");

            System.out.println("=============================================");
            System.out.println("GET STATUS");
            System.out.println("Respone Code = " + resp_code);
            System.out.println("Respone Code = " + resp_message);
            System.out.println("=============================================");

            Source sourceContent = soapResponse.getSOAPPart().getContent();
            TransformerFactory tf = TransformerFactory.newInstance();
            Transformer transformer = tf.newTransformer();
            DOMResult result = new DOMResult();
            transformer.transform(sourceContent, result);
            Document doc = (Document) result.getNode();
            String tag = "Table";
            String attr = "diffgr:id";
            String attrValue = "Table1";
            NodeList list = doc.getElementsByTagName("Table");
            Element tableNode = null;
            int count = 0;

            for (int i = 0; i < list.getLength(); i++) {

                Tagihan tagihan = new Tagihan();

                count = count + 1;
                tableNode = ((Element) list.item(i));

                String childId = "id";
                Node nodeId = (Node) tableNode.getElementsByTagName(childId).item(0);
                String id = nodeId.getTextContent();

                String childInstansi = "instansi_id";
                Node nodeInstansi = (Node) tableNode.getElementsByTagName(childInstansi).item(0);
                String instansi = nodeInstansi.getTextContent();

                String childNoId = "no_id";
                Node nodeNoId = (Node) tableNode.getElementsByTagName(childNoId).item(0);
                String no_id = nodeNoId.getTextContent();

                String childNama = "nama";
                Node nodeNama = (Node) tableNode.getElementsByTagName(childNama).item(0);
                String nama = nodeNama.getTextContent();

                String childTagihan = "tagihan";
                Node nodeTagihan = (Node) tableNode.getElementsByTagName(childTagihan).item(0);
                String tagihanPajak = nodeTagihan.getTextContent();

                String childKetTagihanLain = "ket_tagihan_lain";
                Node nodeKetTagihanLain = (Node) tableNode.getElementsByTagName(childKetTagihanLain).item(0);
                String ketTagihanLain = nodeKetTagihanLain.getTextContent();

                String childTagihanLain = "tagihan_lain";
                Node nodeTagihanLain = (Node) tableNode.getElementsByTagName(childTagihanLain).item(0);
                String tagihanLain = nodeTagihanLain.getTextContent();

                String childTanggalTagihan = "TanggalTagihan";
                Node nodeTanggalTagihan = (Node) tableNode.getElementsByTagName(childTanggalTagihan).item(0);
                String TanggalTagihan = nodeTanggalTagihan.getTextContent();

                String childsts_bayar = "sts_bayar";
                Node nodests_bayar = (Node) tableNode.getElementsByTagName(childsts_bayar).item(0);
                String sts_bayar = nodests_bayar.getTextContent();

                tagihan.setId(id);//1
                tagihan.setNoId(no_id);
                tagihan.setNama(nama);//2
                tagihan.setTagihan(tagihanPajak);//3
                tagihan.setInstansiId(instansi);//4
                tagihan.setKetTagihanLain(ketTagihanLain);
                tagihan.setTagihan(tagihanLain);
                tagihan.setTanggalTagihan(TanggalTagihan);
                tagihan.setStsBayar(sts_bayar);//1

                listPayment.add(tagihan);
            }

        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return listPayment;
    }

    public static SOAPMessage createSOAPRequest(InqueryProses inqueryProses) throws Exception {

        MessageFactory messageFactory = MessageFactory.newInstance();
        SOAPMessage soapMessage = messageFactory.createMessage();
        SOAPPart soapPart = soapMessage.getSOAPPart();

        String serverURI = "urn:inquiryTagihan";
        // SOAP Envelope
        SOAPEnvelope envelope = soapPart.getEnvelope();
        envelope.addNamespaceDeclaration("urn", serverURI);

        // SOAP Body
        SOAPBody soapBody = envelope.getBody();
        SOAPBodyElement soapBodyElem = soapBody.addBodyElement(envelope.createName("ws_inquiry_tagihan", "urn", ""));
        soapBodyElem.addChildElement("username").addTextNode("" + inqueryProses.getsUser());
        soapBodyElem.addChildElement("password").addTextNode("" + inqueryProses.getsPassword());
        soapBodyElem.addChildElement("instansi").addTextNode("" + inqueryProses.getsInstansi());
        soapBodyElem.addChildElement("noid").addTextNode("" + inqueryProses.getsNoId());

        MimeHeaders headers = soapMessage.getMimeHeaders();
        headers.addHeader("SOAPAction", serverURI + "inquery");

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
    
    //add 210120 2017132 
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
    
    public String checkTagihan(InqueryProses inqueryProses){
        String respon = "";
        try {
                // TODO code application logic here
                ByteArrayOutputStream out = new ByteArrayOutputStream();
                SOAPConnectionFactory soapConnectionFactory = SOAPConnectionFactory.newInstance();
                SOAPConnection soapConnection = soapConnectionFactory.createConnection();
                final boolean isHttps;
                String url = ""+AppSetting.IP_BANK_BPD;
                isHttps = url.toLowerCase().startsWith("https");
                if (isHttps) {
                    trustAllCertificates(url);
                }
                SOAPMessage soapResponse = soapConnection.call(createSOAPRequest(inqueryProses), url);
                soapResponse.writeTo(System.out);

                soapResponse.writeTo(out);
                JSONObject responSoap = new JSONObject(getRespon(out));
                JSONArray responObj = (JSONArray) responSoap.get("data");
                respon = responSoap.getString("code");
                System.out.println("=============================================");
                System.out.println("GET STATUS");
                System.out.println("Respone Code = " + responSoap.getString("code"));
                System.out.println("Respone Code = " + responSoap.getString("message"));
                System.out.println("=============================================");
                
                setLogErorInquery(""+getLogErorInquery()+" Berhasil ");
            } catch (Exception ex) {
                ex.printStackTrace();
                 setLogErorInquery(" Gagal Cek Koneksi, Respon  Exception : "+ex);
            }
        return respon;
    }
}
