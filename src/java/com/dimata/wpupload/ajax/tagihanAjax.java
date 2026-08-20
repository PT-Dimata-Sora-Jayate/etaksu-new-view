/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.dimata.wpupload.ajax;

import com.dimata.dtaxintegration.entity.payment.PaymentPhrforOpenPhr;
import com.dimata.dtaxintegration.entity.payment.PstPaymentPhrforOpenPhr;
import com.dimata.qdep.form.FRMQueryString;
import com.dimata.util.Command;
import com.dimata.webclient.AppSetting;
import com.dimata.wpupload.entity.esptpd.PstESPTPD;
import com.dimata.wpupload.entity.esptpd.PstMapping_pajak;
import com.dimata.wpupload.entity.esptpd.PstReklameSkpdMain;
import com.dimata.wpupload.entity.esptpd.PstReklame_jbb;
import com.dimata.wpupload.entity.reklame.PstReklamedenda;
import com.dimata.wpupload.entity.wpnamabadan.PstNamaBadan;
import java.io.IOException;
import java.io.PrintWriter;
import java.text.DecimalFormat;
import java.util.HashMap;
import java.util.Vector;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/**
 *
 * @author Asus
 */
public class tagihanAjax extends HttpServlet {
    private String searchTerm;
    private String colName;
    private int colOrder;
    private String dir;
    private int start;
    private int amount;
    
    private String[] indoMonth = {
            "",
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
    
    //table all tagihan tglawal 
    public JSONObject listAlltagihan(HttpServletRequest request, HttpServletResponse response,String user){
        JSONObject result = new JSONObject();
        String tglawal = FRMQueryString.requestString(request,"schDateFrom");
        String tglakhir = FRMQueryString.requestString(request,"schDateTo");
        String jenisPajak = FRMQueryString.requestString(request,"schJenisPajak");
        String jenisDokumen = FRMQueryString.requestString(request,"schDocType");
        String abtJenis = FRMQueryString.requestString(request,"schAbtJenis");
        String statusRek = FRMQueryString.requestString(request,"schStatusRek");
        String jenisUsaha = FRMQueryString.requestString(request,"schJenisUsaha");
        String blnBulan = FRMQueryString.requestString(request,"schBulanBln");
        String blnTahun = FRMQueryString.requestString(request,"schTahunBln");
        String tahun = FRMQueryString.requestString(request,"schTahun");
        String jthBulan = FRMQueryString.requestString(request,"schJthBulan");
        String jthTahun = FRMQueryString.requestString(request,"schJthTahun");
        
        String typeSearch = FRMQueryString.requestString(request,"typeSearch");
        
        String[] cols = {""+PstESPTPD.fieldNames[PstESPTPD.FLD_NPWPD]+"", 
                        "Tagihan", 
                        ""+PstESPTPD.fieldNames[PstESPTPD.FLD_TGL_INPUT]+"", 
                        ""+PstESPTPD.fieldNames[PstESPTPD.FLD_ID_NAMA_BADAN]+"", 
                        ""+PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_PAJAK]+"", 
                        ""+PstESPTPD.fieldNames[PstESPTPD.FLD_MASA_PAJAK]+"",
                        ""+PstESPTPD.fieldNames[PstESPTPD.FLD_TAHUN_PAJAK]+"",
                        ""+PstESPTPD.fieldNames[PstESPTPD.FLD_JUMLAH_PAJAK]+"",
                        ""+PstESPTPD.fieldNames[PstESPTPD.FLD_DENDA]+"",
                        ""+PstESPTPD.fieldNames[PstESPTPD.FLD_HARUS_DIBAYAR]+"",
                        "Total Bayar",
                        "Status",
                        "Action"};
      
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
            if (amount < 9) {
                start = 0;
                amount = 0;
            }else if(amount <10){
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
        
        String whereClause ="";
        
        if (this.searchTerm == null){
            if(!tglawal.equals("0") && !tglakhir.equals("0") && typeSearch.equals("1")){
                whereClause += " VESD.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_TGL_INPUT]+"` BETWEEN '"+tglawal+"' AND '"+tglakhir+" 23:59:59' "; 
            }             
        }else{
            whereClause +=" (VESD."+PstESPTPD.fieldNames[PstESPTPD.FLD_NPWPD]+" like '%"+this.searchTerm+"%'";
            whereClause +=" or VESD."+PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_PAJAK]+" like '%"+this.searchTerm+"%'";
            whereClause +=" or VESD."+PstESPTPD.fieldNames[PstESPTPD.FLD_MASA_PAJAK]+" like '%"+this.searchTerm+"%'";
            whereClause +=" or VESD."+PstESPTPD.fieldNames[PstESPTPD.FLD_TAHUN_PAJAK]+" like '%"+this.searchTerm+"%'";
            whereClause +=" or VESD."+PstESPTPD.fieldNames[PstESPTPD.FLD_JUMLAH_PAJAK]+" like '%"+this.searchTerm+"%'";
            whereClause +=" or VESD."+PstESPTPD.fieldNames[PstESPTPD.FLD_DENDA]+" like '%"+this.searchTerm+"%'";
            whereClause +=" or VESD."+PstESPTPD.fieldNames[PstESPTPD.FLD_HARUS_DIBAYAR]+" like '%"+this.searchTerm+"%'";
            whereClause +=" or VESD."+PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_ID_ESPTPD]+" like '%"+this.searchTerm+"%'";
            whereClause +=" or VNB."+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NAMA_BADAN]+" like '%"+this.searchTerm+"%'";
            whereClause += ")";
            
            if(!tglawal.equals("0") && !tglakhir.equals("0") && typeSearch.equals("1")){
                whereClause += " AND VESD.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_TGL_INPUT]+"` BETWEEN '"+tglawal+"' AND '"+tglakhir+" 23:59:59' "; 
            }  
        }
        
        if(jenisPajak != ""){
           whereClause +=" And VESD."+PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_PAJAK]+"="+jenisPajak;
        }if(jenisDokumen != ""){
            whereClause +=" And VESD."+PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_LAPORAN]+"="+jenisDokumen;
        }if(abtJenis != "") {
           whereClause += " And VNB."+PstNamaBadan.fieldNames[PstNamaBadan.FLD_ABT_JENIS_ID]+"="+abtJenis;
        }if(statusRek != "" && statusRek.equals("3") && jenisPajak.equals(""+AppSetting.TYPE_REPORT_REKLAME)) {
           whereClause += " AND RSM."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_STATUS]+"="+statusRek+"";
        }else if(statusRek != "" && jenisPajak.equals(""+AppSetting.TYPE_REPORT_REKLAME)){
            whereClause += " And RSM."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_JENIS_PERMOHONAN]+"="+statusRek+"";
            whereClause += " AND RSM."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_STATUS]+"!=3";
        }if(jenisUsaha != ""){
            whereClause += " And VNB."+PstNamaBadan.fieldNames[PstNamaBadan.FLD_KODE_JENIS_USAHA]+"="+jenisUsaha;
        }if(jenisUsaha != ""){
            whereClause += " And VNB."+PstNamaBadan.fieldNames[PstNamaBadan.FLD_KODE_JENIS_USAHA]+"="+jenisUsaha;
        }if(blnBulan != "" && blnTahun != "" && typeSearch.equals("2")){
            whereClause += " And (VESD."+PstESPTPD.fieldNames[PstESPTPD.FLD_MASA_PAJAK]+"='"+blnBulan+"'";
            whereClause += " And VESD."+PstESPTPD.fieldNames[PstESPTPD.FLD_TAHUN_PAJAK]+"='"+blnTahun+"')";
        }if(tahun != "" && typeSearch.equals("3")){
            whereClause += " And VESD."+PstESPTPD.fieldNames[PstESPTPD.FLD_TAHUN_PAJAK]+"="+tahun;
        }
        whereClause += " And VESD."+PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_ID_ESPTPD]+" NOT IN ( SELECT `"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_NOID]+"` FROM `"+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"`)";
        
        String wrJthTempo = typeSearch+","+jthBulan+","+jthTahun;
        
        int total = -1;
        total = PstESPTPD.countJoinNamaBadan(0, 0, whereClause, "", wrJthTempo);
        
        try {
            result = getAlltagihan(total, request,user,whereClause);
        } catch(Exception ex){
            System.out.println(ex);
        }
       
       return result;
    }
    public JSONObject getAlltagihan(int total, HttpServletRequest request,String user,String whereClause) throws JSONException{
        int totalAfterFilter = total;
        JSONObject result = new JSONObject();
        JSONArray array = new JSONArray();
        String approot = request.getParameter("approot");
        String order ="";
        String kategori = FRMQueryString.requestString(request,"schDocType");
        String jthBulan = FRMQueryString.requestString(request,"schJthBulan");
        String jthTahun = FRMQueryString.requestString(request,"schJthTahun");
        String typeSearch = FRMQueryString.requestString(request,"typeSearch");
        
        //format decimal
        String pattern = "###,###.###";
        DecimalFormat rupiah = new DecimalFormat(pattern);

        if (this.colOrder>=0){
            order += "VESD."+colName+" "+dir+"";
        }
       
        double jumlahPajak = 0;
        double jumlahDenda = 0;
        double JumlahBayar = 0;
        double JumlahSdhBayar = 0;
        String wrJthTempo = typeSearch+","+jthBulan+","+jthTahun;
        Vector listAlltagihan = PstESPTPD.listJoinNamaBadan(start, amount, whereClause, order,wrJthTempo);
        
        for (int i =0 ; i<=listAlltagihan.size()-1;i++){
            HashMap<String,String> data = (HashMap<String,String>) listAlltagihan.get(i);
            JSONArray ja = new JSONArray();
                
            ja.put(data.get("npwpd"));
            String statusrek = "";
            if(data.get("jenispajak").equals(""+AppSetting.TYPE_REPORT_REKLAME) && data.get("statusrek").equals("3")){
                statusrek = " ( Turun ) ";
            }else if(data.get("jenispajak").equals(""+AppSetting.TYPE_REPORT_REKLAME)){
                statusrek = " ( "+data.get("permohonanrek")+" ) ";
            }
            
            ja.put(data.get("kodesptpd")+" "+statusrek);
//            ja.put(data.get("tglbayar"));
            ja.put(data.get("namabadan"));
            ja.put(data.get("jenisusaha"));
            
            
            ja.put(indoMonth[Integer.parseInt(data.get("bulan"))]);
            ja.put(data.get("tahun"));
            double jmlhPajak = Double.valueOf(data.get("jmlhpajak")) + Double.valueOf(data.get("services"));
            ja.put("Rp."+rupiah.format(jmlhPajak));
            jumlahPajak = jumlahPajak + jmlhPajak;
            ja.put("Rp."+rupiah.format(Double.valueOf(data.get("denda"))));
            jumlahDenda = jumlahDenda + Double.valueOf(data.get("denda"));
            ja.put("Rp."+rupiah.format(Double.valueOf(data.get("hrsbayar"))));
            JumlahBayar = JumlahBayar + Double.valueOf(data.get("hrsbayar"));
            
            //get total bayar and Status
            //button print reklame & penerangan jalan
            //String button = "<button class=\"btn btn-success dropdown-toggle printLaporan\" type=\"button\" id=\"menu1\">Print</button>";
            //get buttion print
            String button = "";
            Vector GetButton = PstMapping_pajak.list(0, 0, PstMapping_pajak.fieldNames[PstMapping_pajak.FLD_PAJAK_ID]+"="+data.get("kodesptpd"), "");
            kategori = (kategori == "" || kategori == null ? kategori : "0");
            
            Vector listDataSdhBayar = PstPaymentPhrforOpenPhr.list(0, 0, PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_NOID]+"="+data.get("kodesptpd")+"", "");
            if (listDataSdhBayar.size() > 0) {
                PaymentPhrforOpenPhr entPaymentPhrforOpenPhr = (PaymentPhrforOpenPhr)listDataSdhBayar.get(0);
                ja.put("Rp."+rupiah.format(entPaymentPhrforOpenPhr.getTagihan()));
                JumlahSdhBayar = JumlahSdhBayar + entPaymentPhrforOpenPhr.getTagihan();
                if(entPaymentPhrforOpenPhr.getStatusReversal()==0){
                    ja.put("Sudah Bayar");
                    if(entPaymentPhrforOpenPhr.getIdBank().equals("")){
                         button += "<span style='font-size:10px;color:redGENERATESSPD'>No SSPD Belum Terbuat</span>";
                    }else{
                         button += "<div class=\"dropdown\">\n" 
                        + "<button class=\"btn btn-success dropdown-toggle printLaporan\" type=\"button\" id=\"menu1\" data-toggle=\"dropdown\""
                        + "data-masa-pajak='"+data.get("bulan")+"' "
                        + "data-tahun-pajak='"+data.get("tahun")+"' "
                        + "data-npwpd='"+data.get("npwpd")+"' "
                        + "data-idbadan='"+data.get("badanid")+"' "
                        + "data-kategori='"+AppSetting.PRINT_SSPD+"' "
                        + "data-approot='/dTaxintegration'"
                        + "data-lampiran='1'"
                        + "role=\"presentation\">Print\n" 
                        + "</button>\n" ;
                    }
                   
                }else if (entPaymentPhrforOpenPhr.getStatusReversal()==1){
                    ja.put("Riversal");
                }
                
            }else{
                ja.put("Rp.0");
                ja.put("Belum Bayar");
                String massa = "";
                String tahun = "";
                String npwpd = "";
                String kodeEsptpd ="";
                String kategoris = "";
                if(data.get("jenispajak").equals(""+AppSetting.TYPE_REPORT_REKLAME)){
                    String wrDataPrint = "`"+PstReklame_jbb.TBL_REKLAME_JBB+"`.`"+PstReklame_jbb.fieldNames[PstReklame_jbb.FLD_KODE_SKPD]+"` = "+data.get("kodesptpd")+" OR "
                            + "`"+PstReklamedenda.TBL_REKLAMEDENDA+"`.`"+PstReklamedenda.fieldNames[PstReklamedenda.FLD_KODE_SKPD]+"` = "+data.get("kodesptpd")+" ";
                    Vector getDataPrint = PstESPTPD.listAllKetetapan(0, 0, wrDataPrint, "","");
                    if(getDataPrint.size()>0){
                        for (int a =0 ; a<=getDataPrint.size()-1;a++){
                            HashMap<String,String> dataPrint = (HashMap) getDataPrint.get(a);
                            massa = dataPrint.get("MASAPAJAK");
                            tahun = dataPrint.get("TAHUNPAJAK");
                            npwpd = dataPrint.get("NPWPD");
                            kodeEsptpd = dataPrint.get("KODEESPTPD");
                            kategoris = dataPrint.get("NOSPTPD");
                        }
                    }else{
                        massa = data.get("bulan");
                        tahun = data.get("tahun");
                        npwpd = data.get("npwpd");
                        kodeEsptpd = String.valueOf(data.get("kodesptpd"));
                        kategoris = kategori;
                    }
                }else{
                    massa = data.get("bulan");
                    tahun = data.get("tahun");
                    npwpd = data.get("npwpd");
                    kodeEsptpd = String.valueOf(data.get("kodesptpd"));
                    kategoris = kategori;
                }
                
                button += "<div class=\"dropdown\">\n" 
                    + "<button class=\"btn btn-success dropdown-toggle printLaporan\" type=\"button\" id=\"menu1\" data-toggle=\"dropdown\""
                    + "data-masa-pajak='"+massa+"'"//entEsptpd.getEMasaPajak()+"' "
                    + "data-tahun-pajak='"+tahun+"'"//'"+entEsptpd.getETahunPajak()+"' "
                    + "data-npwpd='"+npwpd+"'"//'"+entEsptpd.getENPWPD()+"' "
                    + "data-idbadan='"+kodeEsptpd+"'"//'"+entEsptpd.geteOid()+"' "
                    + "data-kategori='"+kategoris+"'"//'"+kategori+"' "
                    + "data-approot='/dTaxintegration'"
                    + "data-lampiran='1'"
                    + "role=\"presentation\">Print\n" 
                    + "</button>\n" ;
            }
            
            
           // button += "<button type='button' class='btn btn-warning btneditpelaporan' value='" + entEsptpd.geteOid()+ "' style=\"right:10px\" ><i class='fa fa-pencil'></i> Edit</button>";

//            if (GetButton.size()>0) {
//                    button = "<div class=\"dropdown\" style=\"float: left\">\n" +
//                    "<button class=\"btn btn-success dropdown-toggle\" type=\"button\" id=\"menu1\" data-toggle=\"dropdown\" data-masa-pajak=\"\" data-tahun-pajak=\"\" data-npwpd=\"\" data-idbadan=\"\" data-kategori=\"404\" data-approot=\"/dTaxintegration\" data-lampiran=\"1\" role=\"presentation\">Print\n" +
//                    "</button>\n"
//                    + "<ul class=\"dropdown-menu \" role=\"menu\" aria-labelledby=\"menu1\" style=\"position: absolute;top:-10%;margin-left:-200%\">\n";  
//                    for (int j = 0; j <=GetButton.size()-1; j++) {
//                        Mapping_pajak entMapping_pajak = (Mapping_pajak) GetButton.get(j);
//                        Vector getKetetapan = PstViewJenisKetetapan.listKetetapan(0, 0, PstViewJenisKetetapan.fieldNames[PstViewJenisKetetapan.FLD_JENIS_KETETAPAN_ID]+"="+entMapping_pajak.getKetetapan_id(), "");
//                        if (getKetetapan.size()>0) {
//                            for (int k = 0; k <=getKetetapan.size()-1; k++) {
//                                ViewJenisKetetapan enJenisKetetapan = (ViewJenisKetetapan) getKetetapan.get(k);
//                                button +=  "" +
//                                "        <li class=\"printLaporan\">\n" +
//                                "            <a role=\"menuitem\" tabindex=\"-1\" style=\"cursor:pointer\">\n" +
//                                "                <i class=\"icon icon-print\" data-oid='"+entEsptpd.getENoSPTPD()+"'></i> Cetak "+enJenisKetetapan.getKetetapan()+"</a>\n" +
//                                "        </li>\n" ;
//                            }
//                        }else{
//                            button +=  "" +
//                            "        <li>"+
//                            "            <a role=\"menuitem\" tabindex=\"-1\" style=\"cursor:pointer\">\n" +
//                            "                <i class=\"icon icon-print\"></i>Id Ketetapan Tidak Sesuai</a>\n" +
//                            "        </li>\n" ;
//                        }
//                    }
//                    button += "</ul></div>" ;
//            }else{
//                button = "-";
//            }
            
            ja.put(button);
            array.put(ja);
        }
        
        totalAfterFilter = total;
        
        try {
            result.put("iTotalRecords", total);
            result.put("iTotalDisplayRecords", totalAfterFilter);
            result.put("jumlahDenda", "Rp."+rupiah.format(jumlahDenda));
            result.put("jumlahPajak", "Rp."+rupiah.format(jumlahPajak));
            result.put("jumlahBayar", "Rp."+rupiah.format(JumlahBayar));
            result.put("jumlahSdhBayar", "Rp."+rupiah.format(JumlahSdhBayar));
            result.put("aaData", array);
        } catch (Exception e) {

        }
        
        return result;
    }
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
        int iCommand = Integer.parseInt(request.getParameter("command"));
        if (iCommand==Command.LOAD){
            int table = Integer.parseInt(request.getParameter("table"));
            if (table==13){
                //load all tagihan
                JSONObject result = new JSONObject();
                String user = request.getParameter("user");
                
                result = listAlltagihan(request, response,user);
                response.setContentType("application/json");
                response.setHeader("Cache-Control", "no-store");
                PrintWriter out = response.getWriter();
                out.print(result);
            }
        }else{
            processRequest(request, response);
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
