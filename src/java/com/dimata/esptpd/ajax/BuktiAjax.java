/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.dimata.esptpd.ajax;

import com.dimata.common.entity.system.PstSystemProperty;
import com.dimata.dtaxintegration.entity.payment.PstPaymentPhrforOpenPhr;
import com.dimata.esptpd.entity.esptpd.PstEsptpd;
import com.dimata.esptpd.entity.pendaftaran.PstPendaftaran;
import com.dimata.esptpd.entity.tagihan.PstTagihanPajak;
import com.dimata.qdep.form.FRMQueryString;
import com.dimata.util.Command;
import com.dimata.webclient.AppSetting;
import java.io.IOException;
import java.io.PrintWriter;
import java.text.DecimalFormat;
import java.util.HashMap;
import java.util.Vector;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.apache.http.HttpEntity;
import org.apache.http.HttpResponse;
import org.apache.http.client.HttpClient;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.entity.ContentType;
import org.apache.http.entity.StringEntity;
import org.apache.http.impl.client.HttpClientBuilder;
import org.apache.http.util.EntityUtils;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/**
 *
 * @author Asus
 */
public class BuktiAjax extends HttpServlet {
    private String searchTerm;
    private String colName;
    private int colOrder;
    private String dir;
    private int start;
    private int amount;
    
    JSONObject respon = new JSONObject();
    JSONObject param = new JSONObject();
    
    String urlApi = PstSystemProperty.getValueByName("API_TAGIHAN_PHR");
    
    private String[] indoMonth = {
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
        "Desember"
    };
    /**
     * Processes requests for both HTTP <code>GET</code> and <code>POST</code>
     * methods.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
    }
    
    public JSONObject listTagihan (HttpServletRequest request, HttpServletResponse response,String user) {
        JSONObject result = new JSONObject();
        String order = "";
        String[] cols = {   "TSPT."+PstEsptpd.fieldNames[PstEsptpd.FLD_NPWPD]+"",
                            "TSPT."+PstEsptpd.fieldNames[PstEsptpd.FLD_NPWPD]+"",
                            "TSPT."+PstEsptpd.fieldNames[PstEsptpd.FLD_TOTAL]+"",
                            "TPNF."+PstPendaftaran.fieldNames[PstPendaftaran.FLD_NAMA_USAHA]+"",
                            "TSPT."+PstEsptpd.fieldNames[PstEsptpd.FLD_BULAN]+"",
                            "TSPT."+PstEsptpd.fieldNames[PstEsptpd.FLD_TAHUN]+"",
                            "TSPT."+PstEsptpd.fieldNames[PstEsptpd.FLD_DPP]+"",
                            "TSPT."+PstEsptpd.fieldNames[PstEsptpd.FLD_TOTAL]+"",
                            "TSPT."+PstEsptpd.fieldNames[PstEsptpd.FLD_TGL_KIRIM]+"",
                            "TSPT."+PstEsptpd.fieldNames[PstEsptpd.FLD_NPWPD]+""};
    
        
        int amount = 10;
        int start = 0;
        int col = 0;
        String dir = "asc";
        String sStart = request.getParameter("iDisplayStart");
        String sAmount = request.getParameter("iDisplayLength");
        String sCol = request.getParameter("iSortCol_0");
        String sdir = request.getParameter("sSortDir_0");

        if (sStart != null) {
            start = Integer.parseInt(sStart);
            if (start < 0) {
                start = 0;
            }
        }
        if (sAmount != null) {
            amount = Integer.parseInt(sAmount);
            if (amount < 10) {
                amount = 10;
            }
        }
        if (sCol != null) {
            col = Integer.parseInt(sCol);
            if (col < 0)
                col = 0;
        }
        if (sdir != null) {
            if (!sdir.equals("asc"))
            dir = "desc";
        }

        String colName = cols[col];
        this.amount = amount;
        this.searchTerm = request.getParameter("sSearch");
        this.colName = colName;
        this.dir = dir;
        this.start = start;
        this.colOrder = col;

        String tahunp = FRMQueryString.requestString(request, "tahunp");

        String whereClause = " 1=1 "; 
        if (this.searchTerm == null){
            whereClause += "";                  
        }else{
            whereClause +=" AND(";
            whereClause +=" TGP."+PstTagihanPajak.fieldNames[PstTagihanPajak.FLD_KODE_ID]+" like '%"+this.searchTerm+"%'";
            whereClause +=" OR TSPT."+PstEsptpd.fieldNames[PstEsptpd.FLD_NPWPD]+" like '%"+this.searchTerm+"%'";
            whereClause +=" OR TPNF."+PstPendaftaran.fieldNames[PstPendaftaran.FLD_NAMA_USAHA]+" like '%"+this.searchTerm+"%'";
            whereClause +=" OR TSPT."+PstEsptpd.fieldNames[PstEsptpd.FLD_BULAN]+" like '%"+this.searchTerm+"%'";
            whereClause +=" OR TSPT."+PstEsptpd.fieldNames[PstEsptpd.FLD_TAHUN]+" like '%"+this.searchTerm+"%'";
            whereClause +=" OR TSPT."+PstEsptpd.fieldNames[PstEsptpd.FLD_DPP]+" like '%"+this.searchTerm+"%'";
            whereClause +=" OR TSPT."+PstEsptpd.fieldNames[PstEsptpd.FLD_TOTAL]+" like '%"+this.searchTerm+"%'";
            whereClause += ")";
        }
        whereClause += " AND TSPT."+PstEsptpd.fieldNames[PstEsptpd.FLD_NPWPD]+"='"+user+"'";
        whereClause += " AND TSPT."+PstEsptpd.fieldNames[PstEsptpd.FLD_TAHUN]+"='"+tahunp+"'";
        whereClause += " AND TGP."+PstTagihanPajak.fieldNames[PstTagihanPajak.FLD_KODE_ID]+" NOT IN("
                        + "SELECT IPPB."+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_NOID]+" "
                        + "FROM dtaxintegration_tabanan."+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+" IPPB)";
        
        if (this.colOrder>0){
            order += ""+colName+" "+dir+"";
        }

        JSONArray listBelumBayar = new JSONArray();
        int size = 0;
        try {
            param.put("auth", AppSetting.KEYACC);
            param.put("action", "drawTagihan");
            param.put("start", start);
            param.put("amount", amount);
            param.put("wrclause", "");
            param.put("order", order);
            respon = postAPI(""+param, urlApi+"ketetapanPhr");
            listBelumBayar = new JSONArray(""+respon.get("data"));
            size = respon.getInt("size");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        int total = -1;
        total = size;

        try {
            result = getBelumBayarWp(total, request,user,listBelumBayar);
        } catch(Exception ex){
            System.out.println(ex);
        }
        
       
       return result;
    }
    
    public JSONObject getBelumBayarWp(int total, HttpServletRequest request,String user,JSONArray listBelumBayar) throws JSONException{
        
        int totalAfterFilter = total;
        JSONObject result = new JSONObject();
        JSONArray array = new JSONArray();
        String approot = request.getParameter("approot");
        
        
        //format decimal
        String pattern = "###,###.###";
        DecimalFormat decimalFormat = new DecimalFormat(pattern);

        
        int no = start+1;
        for (int i =0 ; i<=listBelumBayar.length()-1;i++){
            JSONObject data = (JSONObject) listBelumBayar.get(i);
            JSONArray ja = new JSONArray();
            
            //get no tagihan
            String wrNoTagihan = "  CONCAT("+PstTagihanPajak.fieldNames[PstTagihanPajak.FLD_NPWPD]+","+
                                    PstTagihanPajak.fieldNames[PstTagihanPajak.FLD_BULAN]+","
                                    +PstTagihanPajak.fieldNames[PstTagihanPajak.FLD_TAHUN]+") = '"+data.get("npwpd")+""+data.get("bulan")+""+data.get("tahun")+"'";
            String noTagihan = GetNoTagihan(wrNoTagihan);
                    
            ja.put(no);
            ja.put(data.get("npwpd"));
            ja.put(noTagihan);
            ja.put(data.get("namausaha"));
            ja.put(indoMonth[(Integer.valueOf(""+data.get("bulan"))-1)]);
            ja.put(data.get("tahun"));
            ja.put("Rp."+decimalFormat.format(Double.valueOf(""+data.get("dpp")) + Double.valueOf(""+data.get("services"))));
            ja.put("Rp.0");
            ja.put(""+data.get("tanggalKirim"));
            
            String button = "";
            button +=   "<center>"+
                        "   <div class=\"dropdown\" style=\"float: left\">\n" +
                        "   <button class=\"btn btn-success dropdown-toggle\" type=\"button\" id=\"menu1\" data-toggle=\"dropdown\" data-masa-pajak=\"\" data-tahun-pajak=\"\" data-npwpd=\"\" data-idbadan=\"\" data-kategori=\"404\" data-approot=\"/dTaxintegration\" data-lampiran=\"1\" role=\"presentation\">Aksi\n" +
                        "   </button>\n" +
                        "       <ul class=\"dropdown-menu \" role=\"menu\" aria-labelledby=\"menu1\" style=\"position: absolute;top:-10%;margin-left:-200%\">\n" +
                        "           <li class=\"uploadDocument\" "+
                        "               data-masapajak='"+data.get("bulan")+"' "+
                        "               data-tahunpajak='"+data.get("tahun")+"' "+
                        "               data-npwpd='"+data.get("npwpd")+"' "+
//                        "               data-kodebayar='"+data.get("kodeid")+"' "+
                        "               data-nomer='"+data.get("nomer")+"' "+
//                        "               data-dataoid='"+data.get("kodeid")+"'"+
                        "               data-lampiran=\"1\">\n" +
                        "               <a role=\"menuitem\" tabindex=\"-1\" style=\"cursor:pointer\">\n" +
                        "               <i class=\"icon icon-upload uploadDocument\" data-oid=\"00037/SPTPD/2020\"></i>Upload Document</a>\n" +
                        "           </li>\n" +
                        "           <li class=\"divider\"></li>"+
                        "           <li class=\"printLaporan\" "+
                        "               data-masapajak='"+data.get("bulan")+"' "+
                        "               data-tahunpajak='"+data.get("tahun")+"' "+
                        "               data-npwpd='"+data.get("npwpd")+"' "+
//                        "               data-kodebayar='"+data.get("kodeid")+"' "+
                        "               data-nomer='"+data.get("nomer")+"' "+
                        "               data-lampiran=\"1\">\n" +
                        "               <a role=\"menuitem\" tabindex=\"-1\" style=\"cursor:pointer\">\n" +
                        "               <i class=\"icon icon-print printLaporan\" data-oid=\"00037/SPTPD/2020\"></i> Cetak SPTPD</a>\n" +
                        "           </li>\n" +
                        "       </ul>"+
                        "   </div>"+
                        "</center>";
            ja.put(button);
            array.put(ja);
            
            no++;
        }
        
        totalAfterFilter = total;
        
        try {
            result.put("iTotalRecords", total);
            result.put("iTotalDisplayRecords", totalAfterFilter);
            result.put("aaData", array);
        } catch (Exception e) {
            System.out.print(e);
        }
        
        return result;
    }
    
    public String GetNoTagihan(String wrClause){
        String noTagihan = "";
        JSONObject param = new JSONObject();
        try {
            JSONArray getObject = new JSONArray();
            
            param.put("auth", AppSetting.KEYACC);
            param.put("wrclause", wrClause);
            respon = postAPI(""+param, urlApi+"getNoTagihan");
            getObject = new JSONArray(""+respon.get("data"));
            JSONObject getData = (JSONObject) getObject.get(0);
            noTagihan = ""+getData.get("kodeId");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        return  noTagihan;
    }
    
     public static JSONObject postAPI(String payload, String url) {
        JSONObject object = new JSONObject();
        StringEntity entity = new StringEntity(payload,
                ContentType.APPLICATION_FORM_URLENCODED);

        HttpClient httpClient = HttpClientBuilder.create().build();
        HttpPost httpRequest = new HttpPost(url);
        httpRequest.setEntity(entity);
        HttpResponse httpResponse;
        String httpResult = "";
        try {
            httpResponse = httpClient.execute(httpRequest);
            HttpEntity httpEntity = httpResponse.getEntity();
            if (httpEntity != null) {
                httpResult = EntityUtils.toString(httpResponse.getEntity());
                object = new JSONObject(httpResult);
            }
        } catch (Exception exc) {
        }
        return object;
    }
    // <editor-fold defaultstate="collapsed" desc="HttpServlet methods. Click on the + sign on the left to edit the code.">
    /**
     * Handles the HTTP <code>GET</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
        int iCommand = Integer.parseInt(request.getParameter("command"));
        PrintWriter out = response.getWriter();
        if (iCommand==Command.LOAD){
            int table = Integer.parseInt(request.getParameter("table"));
            if (table==1){
                //loadEcompareSptPd
                JSONObject result = new JSONObject();
                String user = request.getParameter("user");
                result = listTagihan(request, response,user);
                response.setContentType("application/json");
                response.setHeader("Cache-Control", "no-store");
                out.print(result);
            }else{
                out.print("Can't Access");
            }
        }else{
            out.print("Can't Access");
        }
    }

    /**
     * Handles the HTTP <code>POST</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    /**
     * Returns a short description of the servlet.
     *
     * @return a String containing servlet description
     */
    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}
