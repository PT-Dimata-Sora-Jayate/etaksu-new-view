/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.dimata.wpupload.ajax;

import com.dimata.common.entity.system.PstSystemProperty;
import com.dimata.dtaxintegration.entity.payment.PaymentPhrforOpenPhr;
import com.dimata.dtaxintegration.entity.payment.PstPaymentPhrforOpenPhr;
import com.dimata.qdep.form.FRMQueryString;
import com.dimata.util.Command;
import com.dimata.webclient.AppSetting;
import com.dimata.wpupload.entity.esptpd.PstESPTPD;
import com.dimata.wpupload.entity.esptpd.PstReklameSkpdMain;
import com.dimata.wpupload.entity.esptpd.PstReklame_jbb;
import com.dimata.wpupload.entity.esptpd.PstViewJenisKetetapan;
import com.dimata.wpupload.entity.esptpd.ViewJenisKetetapan;
import com.dimata.wpupload.entity.reklame.PstReklamedenda;
import com.dimata.wpupload.entity.reklame.PstReklamepermohonan;
import com.dimata.wpupload.entity.reklame.Reklamepermohonan;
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
public class ketetapanAjax extends HttpServlet {
    private String searchTerm;
    private String colName;
    private int colOrder;
    private String dir;
    private int start;
    private int amount;
    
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
        //GET REQUEST
	int iCommand = FRMQueryString.requestCommand(request);
        
         if(iCommand == 1000){
             JSONObject result = new JSONObject();
                result = dropDownStatusReklame(request, response);
                response.getWriter().print(result);
         }
    }
    
    //table all ketetapan 
    public JSONObject listKetetapanAbt(HttpServletRequest request, HttpServletResponse response,String user){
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
        
        String[] cols = {""+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_NPWPD]+"", 
                        ""+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_ID_ESPTPD]+"",
                        ""+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_LAPORAN]+"", 
                        ""+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"."+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_TGLTRANSAKSI]+"", 
                        ""+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NAMA_BADAN]+"", 
                        ""+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_PAJAK]+"", 
                        ""+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_MASA_PAJAK]+"",
                        ""+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_TAHUN_PAJAK]+"",
                        ""+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_JUMLAH_PAJAK]+"",
                        ""+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_DENDA]+"",
                        ""+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_HARUS_DIBAYAR]+"",
                        ""+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_HARUS_DIBAYAR]+"",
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
        
        String whereClause =" 1=1 ";
        
        if (this.searchTerm == null){
            if(!tglawal.equals("0") && !tglakhir.equals("0") && typeSearch.equals("1")){
                whereClause += " AND view_e_sptpd.`TGL_INPUT` BETWEEN '"+tglawal+"' AND '"+tglakhir+" 23:59:59' "; 
            }            
        }else{
            whereClause +=" AND ("+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_NPWPD]+" like '%"+this.searchTerm+"%'";
            whereClause +=" or "+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_ID_ESPTPD]+" like '%"+this.searchTerm+"%'";
            whereClause +=" or "+PstViewJenisKetetapan.TBL_JENIS_KETETAPAN+"."+PstViewJenisKetetapan.fieldNames[PstViewJenisKetetapan.FLD_JENIS_KETETAPAN]+" like '%"+this.searchTerm+"%'";
            whereClause +=" or "+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"."+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_TGLTRANSAKSI]+" like '%"+this.searchTerm+"%'";
            whereClause +=" or "+PstNamaBadan.TBL_NAMABADAN+"."+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NAMA_BADAN]+" like '%"+this.searchTerm+"%'";
            whereClause +=" or "+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_MASA_PAJAK]+" like '%"+this.searchTerm+"%'";
            whereClause +=" or "+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_TAHUN_PAJAK]+" like '%"+this.searchTerm+"%'";
            whereClause +=" or "+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_JUMLAH_PAJAK]+" like '%"+this.searchTerm+"%'";
            whereClause +=" or "+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_DENDA]+" like '%"+this.searchTerm+"%'";
            whereClause +=" or "+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_HARUS_DIBAYAR]+" like '%"+this.searchTerm+"%'";
            whereClause +=" or "+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"."+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_TAGIHAN]+" like '%"+this.searchTerm+"%'";
            whereClause += ")";

            if(!tglawal.equals("0") && !tglakhir.equals("0") && typeSearch.equals("1")){
                whereClause += " And view_e_sptpd.`TGL_INPUT` BETWEEN '"+tglawal+"' AND '"+tglakhir+" 23:59:59' "; 
            }
        }
       
        String WeCategory = " "+whereClause;
        WeCategory +=" And "+PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_PAJAK]+"="+AppSetting.TYPE_REPORT_ABT;
//        if(jenisPajak != ""){
//           WeCategory +=" And "+PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_PAJAK]+"="+jenisPajak;
//        }
        if(jenisDokumen != ""){
            WeCategory +=" And "+PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_LAPORAN]+"="+jenisDokumen;
        }if(abtJenis != "") {
           WeCategory += " And "+PstNamaBadan.fieldNames[PstNamaBadan.FLD_ABT_JENIS_ID]+"="+abtJenis;
        }if(statusRek != "" && statusRek.equals("3") && jenisPajak.equals(""+AppSetting.TYPE_REPORT_REKLAME)) {
           WeCategory += " AND "+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_STATUS]+"="+statusRek+"";
        }else if(statusRek != "" && jenisPajak.equals(""+AppSetting.TYPE_REPORT_REKLAME)){
            WeCategory += " And "+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_JENIS_PERMOHONAN]+"="+statusRek+"";
             WeCategory += " AND "+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_STATUS]+"!=3";
        }if(jenisUsaha != ""){
            WeCategory += " And "+PstNamaBadan.fieldNames[PstNamaBadan.FLD_KODE_JENIS_USAHA]+"="+jenisUsaha;
        }if(jenisUsaha != ""){
            WeCategory += " And "+PstNamaBadan.fieldNames[PstNamaBadan.FLD_KODE_JENIS_USAHA]+"="+jenisUsaha;
        }if(blnBulan != "" && blnTahun != "" && typeSearch.equals("2")){
            WeCategory += " And ("+PstESPTPD.fieldNames[PstESPTPD.FLD_MASA_PAJAK]+"='"+blnBulan+"'";
            WeCategory += " And "+PstESPTPD.fieldNames[PstESPTPD.FLD_TAHUN_PAJAK]+"='"+blnTahun+"')";
        }if(tahun != "" && typeSearch.equals("3")){
            WeCategory += " And "+PstESPTPD.fieldNames[PstESPTPD.FLD_TAHUN_PAJAK]+"="+tahun;
        }
        
        String wrJthTempo = typeSearch+","+jthBulan+","+jthTahun;
      
        int total = -1;
        total = PstESPTPD.countAllKetetapan(0, 0, WeCategory, "",wrJthTempo);
        
        try {
             result = getKetetapanAbt(total, request,WeCategory);
        } catch(Exception ex){
            System.out.println(ex);
        }
       
       return result;
    }
    public JSONObject getKetetapanAbt(int total, HttpServletRequest request,String whereClause) throws JSONException{
        int totalAfterFilter = total;
        JSONObject result = new JSONObject();
        JSONArray array = new JSONArray();
        String order = "";
        String kategori = FRMQueryString.requestString(request,"schDocType");
        String jthBulan = FRMQueryString.requestString(request,"schJthBulan");
        String jthTahun = FRMQueryString.requestString(request,"schJthTahun");
        String typeSearch = FRMQueryString.requestString(request,"typeSearch");
        
        //format decimal
        String format = PstSystemProperty.getValueByName("FORMAT_RUPAIAH");
        DecimalFormat rupiah = new DecimalFormat(format);
        
        if (this.colOrder>=0){
            order += ""+colName+" "+dir+"";
        }
        
        String btnStlye = "style=\"width: 90%;margin: 0 0 5px 6px;\"";
        
        String wrJthTempo = typeSearch+","+jthBulan+","+jthTahun;
        
        Vector listAlltagihan = PstESPTPD.listAllKetetapan(start, amount, whereClause, order, wrJthTempo);
        
        for (int i =0 ; i<=listAlltagihan.size()-1;i++){
            HashMap<String,String> data = (HashMap) listAlltagihan.get(i);
            JSONArray ja = new JSONArray();
            
            String nomerWpRek = "";
            
            ja.put("<font>"+data.get("NPWPD")+""+nomerWpRek+"</font>");
            String statusRek = "";
            if(data.get("TYPEPAJAK").equals(""+AppSetting.TYPE_REPORT_REKLAME) && data.get("STATUSREK").equals("3")){
                statusRek = " ( Turun ) ";
            }else if(data.get("TYPEPAJAK").equals(""+AppSetting.TYPE_REPORT_REKLAME)){
                statusRek = " ( "+data.get("JNSPERMOHONANREK")+" ) ";
            }
            ja.put(data.get("KODEESPTPD")+""+statusRek+"");
            ja.put(data.get("TYPELAPORANNAMA"));
            String wrGetSudahBayar = PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_NOID]+"="+data.get("KODEESPTPD")+" AND "
                    + ""+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_STATUSREVERSAL]+" != 1";
            Vector listDataSdhBayar = PstPaymentPhrforOpenPhr.list(0, 0, wrGetSudahBayar, "");
            if (listDataSdhBayar.size() > 0) {
                PaymentPhrforOpenPhr entPaymentPhrforOpenPhr = (PaymentPhrforOpenPhr)listDataSdhBayar.get(0);
                ja.put(entPaymentPhrforOpenPhr.getTglTransaksi());
            }else{
                ja.put("-");
            }
            ja.put(data.get("NAMABADAN"));
            ja.put(data.get("JNSUSAHA"));
            
            ja.put(indoMonth[Integer.parseInt(data.get("MASAPAJAK"))-1]);
            ja.put(data.get("TAHUNPAJAK"));
            double jumlahPajak = Double.valueOf(""+data.get("JMLHPAJAK")) + Double.valueOf(""+data.get("SERVICESTAX"));
            ja.put("Rp."+rupiah.format(jumlahPajak));
            ja.put("Rp."+rupiah.format(Double.valueOf(""+data.get("DENDA"))));
            ja.put("Rp."+rupiah.format(Double.valueOf(""+data.get("HARUSBAYAR"))));
            
            //get total bayar 
            String btnSSPD = "";
            
            if (listDataSdhBayar.size() > 0) {
                PaymentPhrforOpenPhr entPaymentPhrforOpenPhr = (PaymentPhrforOpenPhr)listDataSdhBayar.get(0);
                ja.put("Rp."+rupiah.format(Double.valueOf(data.get("JMLHBAYAR"))));
                if(entPaymentPhrforOpenPhr.getStatusReversal()==0){
                    if(data.get("NOSSPD").equals("")){
                        btnSSPD +=  "" +
                         "        <li class=\"\" "
                                + ">\n" +
                        "            <a role=\"menuitem\" class='btn btn-outline-success btn-sm' tabindex=\"-1\" style=\"cursor:pointer;border:none;width:100%\">\n" +
                        "                <i class=\"icon icon-prin\"></i>SSPD Belum Terbuat</a>" +
                        "        </li>\n" ;
                    }else{
                        btnSSPD +=  "" +
                         "        <li class=\"printLaporan\" "
                                + "data-masapajak='"+data.get("MASAPAJAK")+"'"
                                + "data-tahun-pajak='"+data.get("TAHUNPAJAK")+"'"
                                + "data-npwpd='"+data.get("NPWPD")+"'"
                                + "data-idbadan='"+data.get("KODEESPTPD")+"' "
                                + "data-kategori='"+AppSetting.PRINT_SSPD+"' "
                                + "data-approot='/dTaxintegration'"
                                + "data-lampiran='1'"
                                + ">\n" +
                        "            <a role=\"menuitem\" class='btn btn-outline-success btn-sm' tabindex=\"-1\" style=\"cursor:pointer;border:none;width:100%\">\n" +
                        "                <i class=\"icon icon-print printLaporan\"data-oid='"+data.get("NOSPTPD")+"'></i> Cetak SSPD</a>\n" +
                        "        </li>\n" ;
                    }
                }else if (entPaymentPhrforOpenPhr.getStatusReversal()==1){
                    //ja.put("Riversal");
                }
            }else{
                ja.put("0");
            }
            
            kategori = (kategori == "" || kategori == null ? kategori : "0");String button = "";
            if(data.get("TYPEPAJAK").equals("1") && data.get("TYPELAPORAN").equals("1") && data.get("TGLTERIMA").equals(null)){
                button += "<button style=\"margin-left: 0px;margin-top:5px\" type=\"button\" value='"+data.get("KODEESPTPD")+"' class=\"btn btn-success pull-left btnAddtglTerima\" id=\"btnAddtglTerima\">Atur</button>";
            }
            button += "<div class=\"dropdown print\" id='print' style=\"float: left\">\n" +
            "<button class=\"btn btn-success dropdown-toggle\" type=\"button\" id=\"menu1\" data-toggle=\"dropdown\" data-masa-pajak=\"\" data-tahun-pajak=\"\" data-npwpd=\"\" data-idbadan=\"\" data-kategori=\"404\" data-approot=\"/dTaxintegration\" data-lampiran=\"1\" role=\"presentation\">Print\n" +
            "</button>\n"
            + "<ul class=\"dropdown-menu \" role=\"menu\" aria-labelledby=\"menu1\" style='position: absolute;margin-left:-288%;margin-top: -50%;'>\n";  
                Vector getKetetapan = PstViewJenisKetetapan.listKetetapan(0, 0, PstViewJenisKetetapan.fieldNames[PstViewJenisKetetapan.FLD_JENIS_KETETAPAN_ID]+"="+data.get("TYPELAPORAN"), "");
                
                String massa = "";
                String tahun = "";
                String npwpd = "";
                String kodeEsptpd ="";
                String noSptpd = "";
                String typepajak = "0";
                if (getKetetapan.size()>0) {
                    for (int k = 0; k <=getKetetapan.size()-1; k++) {
                        ViewJenisKetetapan enJenisKetetapan = (ViewJenisKetetapan) getKetetapan.get(k);
                        if(data.get("TYPEPAJAK").equals(""+AppSetting.TYPE_REPORT_REKLAME)){
                            String wrDataPrint = "`"+PstReklame_jbb.TBL_REKLAME_JBB+"`.`"+PstReklame_jbb.fieldNames[PstReklame_jbb.FLD_KODE_SKPD]+"` = "+data.get("KODEESPTPD")+" OR "
                                    + "`"+PstReklamedenda.TBL_REKLAMEDENDA+"`.`"+PstReklamedenda.fieldNames[PstReklamedenda.FLD_KODE_SKPD]+"` = "+data.get("KODEESPTPD")+" ";
                            Vector getDataPrint = PstESPTPD.listAllKetetapan(0, 0, wrDataPrint, "","");
                            if(getDataPrint.size()>0){
                                for (int a =0 ; a<=getDataPrint.size()-1;a++){
                                    HashMap<String,String> dataPrint = (HashMap) getDataPrint.get(a);
                                    massa = dataPrint.get("MASAPAJAK");
                                    tahun = dataPrint.get("TAHUNPAJAK");
                                    npwpd = dataPrint.get("NPWPD");
                                    kodeEsptpd = dataPrint.get("KODEESPTPD");
                                    noSptpd = dataPrint.get("NOSPTPD");
                                }
                            }else{
                                massa = data.get("MASAPAJAK");
                                tahun = data.get("TAHUNPAJAK");
                                npwpd = data.get("NPWPD");
                                kodeEsptpd = data.get("KODEESPTPD");
                                noSptpd = data.get("NOSPTPD");
                            }
                        }else{
                            massa = data.get("MASAPAJAK");
                            tahun = data.get("TAHUNPAJAK");
                            npwpd = data.get("NPWPD");
                            kodeEsptpd = data.get("KODEESPTPD");
                            noSptpd = data.get("NOSPTPD");
                            noSptpd = data.get("NOSPTPD");
                            typepajak = data.get("TYPEPAJAK");
                        }
                        button +=  "" +
                         "        <li class=\"printLaporan\" "
                                + "data-masapajak='"+massa+"'"
                                + "data-tahun-pajak='"+tahun+"'"
                                + "data-npwpd='"+npwpd+"'"
                                + "data-idbadan='"+kodeEsptpd+"' "
                                + "data-kategori='"+kategori+"' "
                                + "data-typepajak='"+typepajak+"' "
                                + "data-approot='/dTaxintegration'"
                                + "data-lampiran='1'"
                                + ">\n" +
                        "            <a role=\"menuitem\" class='btn btn-outline-success btn-sm' tabindex=\"-1\" style=\"cursor:pointer;border:none;width:100%\">\n" +
                        "                <i class=\"icon icon-print printLaporan\"data-oid='"+noSptpd+"'></i> Cetak "+enJenisKetetapan.getKetetapan()+"</a>\n" +
                        "        </li>\n" +btnSSPD;
                    }
                }else{
                    button +=  "" +
                    "        <li>"+
                    "            <a role=\"menuitem\" class='btn btn-outline-success btn-sm' tabindex=\"-1\" style=\"cursor:pointer;border:none;width:100%\">\n" +
                    "                <i class=\"icon icon-print\"></i>Id Ketetapan Tidak Sesuai</a>\n" +
                    "        </li>\n" ;
                }
            button += "</ul></div>" ;
            
            if(listDataSdhBayar.size()==0){
                button += 
                        "<div class=\"dropdown\" style=\"float: left;margin-left: 2px;\">\n" +
                            "<button class=\"btn btn-primary btn-sm dropdown-toggle\" type=\"button\" id=\"menu1\" data-toggle=\"dropdown\" data-masa-pajak=\"\" data-tahun-pajak=\"\" data-npwpd=\"\" data-idbadan=\"\" data-kategori=\"404\" data-approot=\"/dTaxintegration\" data-lampiran=\"1\" role=\"presentation\">\n" +
                                "Action"+
                            "</button>\n"+
                            "<ul class=\"dropdown-menu \" role=\"menu\" aria-labelledby=\"menu1\" style=\"position: absolute;margin-top: -50%;margin-left: -288%;\">\n";
                if(Integer.valueOf(""+data.get("BUKTIBAYAR")) == 0){ 

                button +=       "<li>"+
                                    "<button "+btnStlye+" type='button' class='btn btn-warning btn-sm btneditpelaporanblm' value='"+data.get("KODEESPTPD")+ "' style='margin-left:10px;' >Edit</button>"+
                                "</li>\n" ;  

                button +=       "<li>"+
                                    "<button "+btnStlye+" data-jenis='"+data.get("TYPEPAJAK")+"' type='button' class='btn btn-danger btn-sm btnHapusLaporan' value='"+data.get("KODEESPTPD")+ "' style='margin-left:10px;' >Hapus</button>"+
                                "</li>\n" ;
                }else{
                button +=       "<li>"+
                                    "<button "+btnStlye+" type='button' class='btn btn-warning btn-sm btneditpelaporan' value='"+data.get("KODEESPTPD")+"' style=\"right:10px\" >Edit</button>"+
                                "</li>\n" ;
                }
            }
            
            
            button +=   "</ul>"+
                    "</div>" ;
            ja.put(button);
            
            ja.put(button);
            array.put(ja);
        }
        
        totalAfterFilter = total;
        
        try {
            result.put("iTotalRecords", total);
            result.put("iTotalDisplayRecords", totalAfterFilter);
            result.put("aaData", array);
        } catch (Exception e) {

        }
        
        return result;
    }
    
    //table all ketetapan 
    public JSONObject listKetetapanParkir(HttpServletRequest request, HttpServletResponse response,String user){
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
        
        String[] cols = {""+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_NPWPD]+"", 
                        ""+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_ID_ESPTPD]+"",
                        ""+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_LAPORAN]+"", 
                        ""+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"."+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_TGLTRANSAKSI]+"", 
                        ""+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NAMA_BADAN]+"", 
                        ""+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_PAJAK]+"", 
                        ""+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_MASA_PAJAK]+"",
                        ""+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_TAHUN_PAJAK]+"",
                        ""+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_JUMLAH_PAJAK]+"",
                        ""+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_DENDA]+"",
                        ""+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_HARUS_DIBAYAR]+"",
                        ""+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_HARUS_DIBAYAR]+"",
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
        
        String whereClause =" 1=1 ";
        
        if (this.searchTerm == null){
            if(!tglawal.equals("0") && !tglakhir.equals("0") && typeSearch.equals("1")){
                whereClause += " AND view_e_sptpd.`TGL_INPUT` BETWEEN '"+tglawal+"' AND '"+tglakhir+" 23:59:59' "; 
            }            
        }else{
            whereClause +=" AND ("+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_NPWPD]+" like '%"+this.searchTerm+"%'";
            whereClause +=" or "+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_ID_ESPTPD]+" like '%"+this.searchTerm+"%'";
            whereClause +=" or "+PstNamaBadan.TBL_NAMABADAN+"."+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NAMA_BADAN]+" like '%"+this.searchTerm+"%'";
            whereClause +=" or "+PstViewJenisKetetapan.TBL_JENIS_KETETAPAN+"."+PstViewJenisKetetapan.fieldNames[PstViewJenisKetetapan.FLD_JENIS_KETETAPAN]+" like '%"+this.searchTerm+"%'";
            whereClause +=" or "+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_MASA_PAJAK]+" like '%"+this.searchTerm+"%'";
            whereClause +=" or "+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_TAHUN_PAJAK]+" like '%"+this.searchTerm+"%'";
            whereClause +=" or "+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_JUMLAH_PAJAK]+" like '%"+this.searchTerm+"%'";
            whereClause +=" or "+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_DENDA]+" like '%"+this.searchTerm+"%'";
            whereClause +=" or "+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_HARUS_DIBAYAR]+" like '%"+this.searchTerm+"%'";
            whereClause +=" or "+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"."+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_TGLTRANSAKSI]+" like '%"+this.searchTerm+"%'";
            whereClause += ")";

            if(!tglawal.equals("0") && !tglakhir.equals("0") && typeSearch.equals("1")){
                whereClause += " And view_e_sptpd.`TGL_INPUT` BETWEEN '"+tglawal+"' AND '"+tglakhir+" 23:59:59' "; 
            }
        }
       
        String WeCategory = " "+whereClause;
        WeCategory +=" And "+PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_PAJAK]+"="+AppSetting.TYPE_REPORT_PARKIR;
//        if(jenisPajak != ""){
//           WeCategory +=" And "+PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_PAJAK]+"="+jenisPajak;
//        }
        if(jenisDokumen != ""){
            WeCategory +=" And "+PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_LAPORAN]+"="+jenisDokumen;
        }if(abtJenis != "") {
           //WeCategory += " And "+PstNamaBadan.fieldNames[PstNamaBadan.FLD_ABT_JENIS_ID]+"="+abtJenis;
        }if(statusRek != "" && statusRek.equals("3") && jenisPajak.equals(""+AppSetting.TYPE_REPORT_REKLAME)) {
           WeCategory += " AND "+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_STATUS]+"="+statusRek+"";
        }else if(statusRek != "" && jenisPajak.equals(""+AppSetting.TYPE_REPORT_REKLAME)){
            WeCategory += " And "+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_JENIS_PERMOHONAN]+"="+statusRek+"";
             WeCategory += " AND "+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_STATUS]+"!=3";
        }if(jenisUsaha != ""){
            WeCategory += " And "+PstNamaBadan.fieldNames[PstNamaBadan.FLD_KODE_JENIS_USAHA]+"="+jenisUsaha;
        }if(jenisUsaha != ""){
            WeCategory += " And "+PstNamaBadan.fieldNames[PstNamaBadan.FLD_KODE_JENIS_USAHA]+"="+jenisUsaha;
        }if(blnBulan != "" && blnTahun != "" && typeSearch.equals("2")){
            WeCategory += " And ("+PstESPTPD.fieldNames[PstESPTPD.FLD_MASA_PAJAK]+"='"+blnBulan+"'";
            WeCategory += " And "+PstESPTPD.fieldNames[PstESPTPD.FLD_TAHUN_PAJAK]+"='"+blnTahun+"')";
        }if(tahun != "" && typeSearch.equals("3")){
            WeCategory += " And "+PstESPTPD.fieldNames[PstESPTPD.FLD_TAHUN_PAJAK]+"="+tahun;
        }
        
        String wrJthTempo = typeSearch+","+jthBulan+","+jthTahun;
      
        int total = -1;
        total = PstESPTPD.countAllKetetapan(0, 0, WeCategory, "",wrJthTempo);
        
        try {
             result = getKetetapanParkir(total, request,WeCategory);
        } catch(Exception ex){
            System.out.println(ex);
        }
       
       return result;
    }
    public JSONObject getKetetapanParkir(int total, HttpServletRequest request,String whereClause) throws JSONException{
        int totalAfterFilter = total;
        JSONObject result = new JSONObject();
        JSONArray array = new JSONArray();
        String order = "";
        String kategori = FRMQueryString.requestString(request,"schDocType");
        String jthBulan = FRMQueryString.requestString(request,"schJthBulan");
        String jthTahun = FRMQueryString.requestString(request,"schJthTahun");
        String typeSearch = FRMQueryString.requestString(request,"typeSearch");
        
        //format decimal
        String format = PstSystemProperty.getValueByName("FORMAT_RUPAIAH");
        DecimalFormat rupiah = new DecimalFormat(format);
        
        if (this.colOrder>=0){
            order += ""+colName+" "+dir+"";
        }
        
        String btnStlye = "style=\"width: 90%;margin: 0 0 5px 6px;\"";
        
        String wrJthTempo = typeSearch+","+jthBulan+","+jthTahun;
        
        Vector listAlltagihan = PstESPTPD.listAllKetetapan(start, amount, whereClause, order, wrJthTempo);
        
        for (int i =0 ; i<=listAlltagihan.size()-1;i++){
            HashMap<String,String> data = (HashMap) listAlltagihan.get(i);
            JSONArray ja = new JSONArray();
            
            String nomerWpRek = "";
            
            ja.put("<font>"+data.get("NPWPD")+""+nomerWpRek+"</font>");
            String statusRek = "";
            if(data.get("TYPEPAJAK").equals(""+AppSetting.TYPE_REPORT_REKLAME) && data.get("STATUSREK").equals("3")){
                statusRek = " ( Turun ) ";
            }else if(data.get("TYPEPAJAK").equals(""+AppSetting.TYPE_REPORT_REKLAME)){
                statusRek = " ( "+data.get("JNSPERMOHONANREK")+" ) ";
            }
            ja.put(data.get("KODEESPTPD")+""+statusRek+"");
            ja.put(data.get("TYPELAPORANNAMA"));
            String wrGetSudahBayar = PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_NOID]+"="+data.get("KODEESPTPD")+" AND "
                    + ""+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_STATUSREVERSAL]+" != 1";
            Vector listDataSdhBayar = PstPaymentPhrforOpenPhr.list(0, 0, wrGetSudahBayar, "");
            if (listDataSdhBayar.size() > 0) {
                PaymentPhrforOpenPhr entPaymentPhrforOpenPhr = (PaymentPhrforOpenPhr)listDataSdhBayar.get(0);
                ja.put(entPaymentPhrforOpenPhr.getTglTransaksi());
            }else{
                ja.put("-");
            }
            ja.put(data.get("NAMABADAN"));
            ja.put(data.get("JNSUSAHA"));
            
            ja.put(indoMonth[Integer.parseInt(data.get("MASAPAJAK"))-1]);
            ja.put(data.get("TAHUNPAJAK"));
            double jumlahPajak = Double.valueOf(""+data.get("JMLHPAJAK")) + Double.valueOf(""+data.get("SERVICESTAX"));
            ja.put("Rp."+rupiah.format(jumlahPajak));
            ja.put("Rp."+rupiah.format(Double.valueOf(""+data.get("DENDA"))));
            ja.put("Rp."+rupiah.format(Double.valueOf(""+data.get("HARUSBAYAR"))));
            
            //get total bayar 
            String btnSSPD = "";
            
            if (listDataSdhBayar.size() > 0) {
                PaymentPhrforOpenPhr entPaymentPhrforOpenPhr = (PaymentPhrforOpenPhr)listDataSdhBayar.get(0);
                ja.put("Rp."+rupiah.format(Double.valueOf(data.get("JMLHBAYAR"))));
                if(entPaymentPhrforOpenPhr.getStatusReversal()==0){
                    if(data.get("NOSSPD").equals("")){
                        btnSSPD +=  "" +
                         "        <li class=\"\" "
                                + ">\n" +
                        "            <a role=\"menuitem\" class='btn btn-outline-success btn-sm' tabindex=\"-1\" style=\"cursor:pointer;border:none;width:100%\">\n" +
                        "                <i class=\"icon icon-prin\"></i>SSPD Belum Terbuat</a>" +
                        "        </li>\n" ;
                    }else{
                        btnSSPD +=  "" +
                         "        <li class=\"printLaporan\" "
                                + "data-masapajak='"+data.get("MASAPAJAK")+"'"
                                + "data-tahun-pajak='"+data.get("TAHUNPAJAK")+"'"
                                + "data-npwpd='"+data.get("NPWPD")+"'"
                                + "data-idbadan='"+data.get("KODEESPTPD")+"' "
                                + "data-kategori='"+AppSetting.PRINT_SSPD+"' "
                                + "data-approot='/dTaxintegration'"
                                + "data-lampiran='1'"
                                + ">\n" +
                        "            <a role=\"menuitem\" class='btn btn-outline-success btn-sm' tabindex=\"-1\" style=\"cursor:pointer;border:none;width:100%\">\n" +
                        "                <i class=\"icon icon-print printLaporan\"data-oid='"+data.get("NOSPTPD")+"'></i> Cetak SSPD</a>\n" +
                        "        </li>\n" ;
                    }
                }else if (entPaymentPhrforOpenPhr.getStatusReversal()==1){
                    //ja.put("Riversal");
                }
            }else{
                ja.put("0");
            }
            
            kategori = (kategori == "" || kategori == null ? kategori : "0");String button = "";
            if(data.get("TYPEPAJAK").equals("1") && data.get("TYPELAPORAN").equals("1") && data.get("TGLTERIMA").equals(null)){
                button += "<button style=\"margin-left: 0px;margin-top:5px\" type=\"button\" value='"+data.get("KODEESPTPD")+"' class=\"btn btn-success pull-left btnAddtglTerima\" id=\"btnAddtglTerima\">Atur</button>";
            }
            button += "<div class=\"dropdown print\" id='print' style=\"float: left\">\n" +
            "<button class=\"btn btn-success dropdown-toggle\" type=\"button\" id=\"menu1\" data-toggle=\"dropdown\" data-masa-pajak=\"\" data-tahun-pajak=\"\" data-npwpd=\"\" data-idbadan=\"\" data-kategori=\"404\" data-approot=\"/dTaxintegration\" data-lampiran=\"1\" role=\"presentation\">Print\n" +
            "</button>\n"
            + "<ul class=\"dropdown-menu \" role=\"menu\" aria-labelledby=\"menu1\" style='position: absolute;margin-left:-288%;margin-top: -50%;'>\n";  
                Vector getKetetapan = PstViewJenisKetetapan.listKetetapan(0, 0, PstViewJenisKetetapan.fieldNames[PstViewJenisKetetapan.FLD_JENIS_KETETAPAN_ID]+"="+data.get("TYPELAPORAN"), "");
                
                String massa = "";
                String tahun = "";
                String npwpd = "";
                String kodeEsptpd ="";
                String noSptpd = "";
                String typepajak = "0";
                if (getKetetapan.size()>0) {
                    for (int k = 0; k <=getKetetapan.size()-1; k++) {
                        ViewJenisKetetapan enJenisKetetapan = (ViewJenisKetetapan) getKetetapan.get(k);
                        if(data.get("TYPEPAJAK").equals(""+AppSetting.TYPE_REPORT_REKLAME)){
                            String wrDataPrint = "`"+PstReklame_jbb.TBL_REKLAME_JBB+"`.`"+PstReklame_jbb.fieldNames[PstReklame_jbb.FLD_KODE_SKPD]+"` = "+data.get("KODEESPTPD")+" OR "
                                    + "`"+PstReklamedenda.TBL_REKLAMEDENDA+"`.`"+PstReklamedenda.fieldNames[PstReklamedenda.FLD_KODE_SKPD]+"` = "+data.get("KODEESPTPD")+" ";
                            Vector getDataPrint = PstESPTPD.listAllKetetapan(0, 0, wrDataPrint, "","");
                            if(getDataPrint.size()>0){
                                for (int a =0 ; a<=getDataPrint.size()-1;a++){
                                    HashMap<String,String> dataPrint = (HashMap) getDataPrint.get(a);
                                    massa = dataPrint.get("MASAPAJAK");
                                    tahun = dataPrint.get("TAHUNPAJAK");
                                    npwpd = dataPrint.get("NPWPD");
                                    kodeEsptpd = dataPrint.get("KODEESPTPD");
                                    noSptpd = dataPrint.get("NOSPTPD");
                                }
                            }else{
                                massa = data.get("MASAPAJAK");
                                tahun = data.get("TAHUNPAJAK");
                                npwpd = data.get("NPWPD");
                                kodeEsptpd = data.get("KODEESPTPD");
                                noSptpd = data.get("NOSPTPD");
                            }
                        }else{
                            massa = data.get("MASAPAJAK");
                            tahun = data.get("TAHUNPAJAK");
                            npwpd = data.get("NPWPD");
                            kodeEsptpd = data.get("KODEESPTPD");
                            noSptpd = data.get("NOSPTPD");
                            noSptpd = data.get("NOSPTPD");
                            typepajak = data.get("TYPEPAJAK");
                        }
                        button +=  "" +
                         "        <li class=\"printLaporan\" "
                                + "data-masapajak='"+massa+"'"
                                + "data-tahun-pajak='"+tahun+"'"
                                + "data-npwpd='"+npwpd+"'"
                                + "data-idbadan='"+kodeEsptpd+"' "
                                + "data-kategori='"+kategori+"' "
                                + "data-typepajak='"+typepajak+"' "
                                + "data-approot='/dTaxintegration'"
                                + "data-lampiran='1'"
                                + ">\n" +
                        "            <a role=\"menuitem\" class='btn btn-outline-success btn-sm' tabindex=\"-1\" style=\"cursor:pointer;border:none;width:100%\">\n" +
                        "                <i class=\"icon icon-print printLaporan\"data-oid='"+noSptpd+"'></i> Cetak "+enJenisKetetapan.getKetetapan()+"</a>\n" +
                        "        </li>\n" +btnSSPD;
                    }
                }else{
                    button +=  "" +
                    "        <li>"+
                    "            <a role=\"menuitem\" class='btn btn-outline-success btn-sm' tabindex=\"-1\" style=\"cursor:pointer;border:none;width:100%\">\n" +
                    "                <i class=\"icon icon-print\"></i>Id Ketetapan Tidak Sesuai</a>\n" +
                    "        </li>\n" ;
                }
            button += "</ul></div>" ;
            
            if(listDataSdhBayar.size()==0){
                button += 
                        "<div class=\"dropdown\" style=\"float: left;margin-left: 2px;\">\n" +
                            "<button class=\"btn btn-primary btn-sm dropdown-toggle\" type=\"button\" id=\"menu1\" data-toggle=\"dropdown\" data-masa-pajak=\"\" data-tahun-pajak=\"\" data-npwpd=\"\" data-idbadan=\"\" data-kategori=\"404\" data-approot=\"/dTaxintegration\" data-lampiran=\"1\" role=\"presentation\">\n" +
                                "Action"+
                            "</button>\n"+
                            "<ul class=\"dropdown-menu \" role=\"menu\" aria-labelledby=\"menu1\" style=\"position: absolute;margin-top: -50%;margin-left: -288%;\">\n";

                button +=       "<li>"+
                                    "<button "+btnStlye+" type='button' class='btn btn-warning btn-sm btneditpelaporan' value='"+data.get("KODEESPTPD")+ "' style='margin-left:10px;' >Edit</button>"+
                                "</li>\n" ;

                button +=       "<li>"+
                                    "<button "+btnStlye+" data-jenis='"+data.get("TYPEPAJAK")+"' type='button' class='btn btn-danger btn-sm btnHapusLaporan' value='"+data.get("KODEESPTPD")+ "' style='margin-left:10px;' >Hapus</button>"+
                                "</li>\n" ;
            }
            
             ja.put(button);
            array.put(ja);
        }
        
        totalAfterFilter = total;
        
        try {
            result.put("iTotalRecords", total);
            result.put("iTotalDisplayRecords", totalAfterFilter);
            result.put("aaData", array);
        } catch (Exception e) {

        }
        
        return result;
    }
    
    //table all ketetapan 
    public JSONObject listKetetapanJalan(HttpServletRequest request, HttpServletResponse response,String user){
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
        
        String[] cols = {""+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_NPWPD]+"", 
                        ""+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_ID_ESPTPD]+"",
                        ""+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_LAPORAN]+"", 
                        ""+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"."+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_TGLTRANSAKSI]+"", 
                        ""+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NAMA_BADAN]+"", 
                        ""+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_PAJAK]+"", 
                        ""+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_MASA_PAJAK]+"",
                        ""+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_TAHUN_PAJAK]+"",
                        ""+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_JUMLAH_PAJAK]+"",
                        ""+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_DENDA]+"",
                        ""+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_HARUS_DIBAYAR]+"",
                        ""+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_HARUS_DIBAYAR]+"",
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
        
        String whereClause =" 1=1 ";
        
        if (this.searchTerm == null){
            if(!tglawal.equals("0") && !tglakhir.equals("0") && typeSearch.equals("1")){
                whereClause += " AND view_e_sptpd.`TGL_INPUT` BETWEEN '"+tglawal+"' AND '"+tglakhir+" 23:59:59' "; 
            }            
        }else{
            whereClause +=" AND ("+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_NPWPD]+" like '%"+this.searchTerm+"%'";
            whereClause +=" or "+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_ID_ESPTPD]+" like '%"+this.searchTerm+"%'";
            whereClause +=" or "+PstNamaBadan.TBL_NAMABADAN+"."+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NAMA_BADAN]+" like '%"+this.searchTerm+"%'";
            whereClause +=" or "+PstViewJenisKetetapan.TBL_JENIS_KETETAPAN+"."+PstViewJenisKetetapan.fieldNames[PstViewJenisKetetapan.FLD_JENIS_KETETAPAN]+" like '%"+this.searchTerm+"%'";
            whereClause +=" or "+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_MASA_PAJAK]+" like '%"+this.searchTerm+"%'";
            whereClause +=" or "+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_TAHUN_PAJAK]+" like '%"+this.searchTerm+"%'";
            whereClause +=" or "+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_JUMLAH_PAJAK]+" like '%"+this.searchTerm+"%'";
            whereClause +=" or "+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_DENDA]+" like '%"+this.searchTerm+"%'";
            whereClause +=" or "+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_HARUS_DIBAYAR]+" like '%"+this.searchTerm+"%'";
            whereClause +=" or "+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"."+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_TGLTRANSAKSI]+" like '%"+this.searchTerm+"%'";
            whereClause += ")";

            if(!tglawal.equals("0") && !tglakhir.equals("0") && typeSearch.equals("1")){
                whereClause += " And view_e_sptpd.`TGL_INPUT` BETWEEN '"+tglawal+"' AND '"+tglakhir+" 23:59:59' "; 
            }
        }
       
        String WeCategory = " "+whereClause;
        WeCategory +=" And "+PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_PAJAK]+"="+AppSetting.TYPE_REPORT_PENERANGAN_JALAN;
//        if(jenisPajak != ""){
//           WeCategory +=" And "+PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_PAJAK]+"="+jenisPajak;
//        }
        if(jenisDokumen != ""){
            WeCategory +=" And "+PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_LAPORAN]+"="+jenisDokumen;
        }if(abtJenis != "") {
           //WeCategory += " And "+PstNamaBadan.fieldNames[PstNamaBadan.FLD_ABT_JENIS_ID]+"="+abtJenis;
        }if(statusRek != "" && statusRek.equals("3") && jenisPajak.equals(""+AppSetting.TYPE_REPORT_REKLAME)) {
           WeCategory += " AND "+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_STATUS]+"="+statusRek+"";
        }else if(statusRek != "" && jenisPajak.equals(""+AppSetting.TYPE_REPORT_REKLAME)){
            WeCategory += " And "+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_JENIS_PERMOHONAN]+"="+statusRek+"";
             WeCategory += " AND "+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_STATUS]+"!=3";
        }if(jenisUsaha != ""){
            WeCategory += " And "+PstNamaBadan.fieldNames[PstNamaBadan.FLD_KODE_JENIS_USAHA]+"="+jenisUsaha;
        }if(jenisUsaha != ""){
            WeCategory += " And "+PstNamaBadan.fieldNames[PstNamaBadan.FLD_KODE_JENIS_USAHA]+"="+jenisUsaha;
        }if(blnBulan != "" && blnTahun != "" && typeSearch.equals("2")){
            WeCategory += " And ("+PstESPTPD.fieldNames[PstESPTPD.FLD_MASA_PAJAK]+"='"+blnBulan+"'";
            WeCategory += " And "+PstESPTPD.fieldNames[PstESPTPD.FLD_TAHUN_PAJAK]+"='"+blnTahun+"')";
        }if(tahun != "" && typeSearch.equals("3")){
            WeCategory += " And "+PstESPTPD.fieldNames[PstESPTPD.FLD_TAHUN_PAJAK]+"="+tahun;
        }
        
        String wrJthTempo = typeSearch+","+jthBulan+","+jthTahun;
      
        int total = -1;
        total = PstESPTPD.countAllKetetapan(0, 0, WeCategory, "",wrJthTempo);
        
        try {
             result = getKetetapanJalan(total, request,WeCategory);
        } catch(Exception ex){
            System.out.println(ex);
        }
       
       return result;
    }
    public JSONObject getKetetapanJalan(int total, HttpServletRequest request,String whereClause) throws JSONException{
        int totalAfterFilter = total;
        JSONObject result = new JSONObject();
        JSONArray array = new JSONArray();
        String order = "";
        String kategori = FRMQueryString.requestString(request,"schDocType");
        String jthBulan = FRMQueryString.requestString(request,"schJthBulan");
        String jthTahun = FRMQueryString.requestString(request,"schJthTahun");
        String typeSearch = FRMQueryString.requestString(request,"typeSearch");
        
        //format decimal
        String format = PstSystemProperty.getValueByName("FORMAT_RUPAIAH");
        DecimalFormat rupiah = new DecimalFormat(format);
        
        if (this.colOrder>=0){
            order += ""+colName+" "+dir+"";
        }
        
        String wrJthTempo = typeSearch+","+jthBulan+","+jthTahun;
        
        String btnStlye = "style=\"width: 90%;margin: 0 0 5px 6px;\"";
        
        Vector listAlltagihan = PstESPTPD.listAllKetetapan(start, amount, whereClause, order, wrJthTempo);
        
        for (int i =0 ; i<=listAlltagihan.size()-1;i++){
            HashMap<String,String> data = (HashMap) listAlltagihan.get(i);
            JSONArray ja = new JSONArray();
            
            String nomerWpRek = "";
            
            ja.put("<font>"+data.get("NPWPD")+""+nomerWpRek+"</font>");
            String statusRek = "";
            if(data.get("TYPEPAJAK").equals(""+AppSetting.TYPE_REPORT_REKLAME) && data.get("STATUSREK").equals("3")){
                statusRek = " ( Turun ) ";
            }else if(data.get("TYPEPAJAK").equals(""+AppSetting.TYPE_REPORT_REKLAME)){
                statusRek = " ( "+data.get("JNSPERMOHONANREK")+" ) ";
            }
            ja.put(data.get("KODEESPTPD")+""+statusRek+"");
            ja.put(data.get("TYPELAPORANNAMA"));
            String wrGetSudahBayar = PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_NOID]+"="+data.get("KODEESPTPD")+" AND "
                    + ""+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_STATUSREVERSAL]+" != 1";
            Vector listDataSdhBayar = PstPaymentPhrforOpenPhr.list(0, 0, wrGetSudahBayar, "");
            if (listDataSdhBayar.size() > 0) {
                PaymentPhrforOpenPhr entPaymentPhrforOpenPhr = (PaymentPhrforOpenPhr)listDataSdhBayar.get(0);
                ja.put(entPaymentPhrforOpenPhr.getTglTransaksi());
            }else{
                ja.put("-");
            }
            ja.put(data.get("NAMABADAN"));
            ja.put(data.get("JNSUSAHA"));
            
            ja.put(indoMonth[Integer.parseInt(data.get("MASAPAJAK"))-1]);
            ja.put(data.get("TAHUNPAJAK"));
            double jumlahPajak = Double.valueOf(""+data.get("JMLHPAJAK")) + Double.valueOf(""+data.get("SERVICESTAX"));
            ja.put("Rp."+rupiah.format(jumlahPajak));
            ja.put("Rp."+rupiah.format(Double.valueOf(""+data.get("DENDA"))));
            ja.put("Rp."+rupiah.format(Double.valueOf(""+data.get("HARUSBAYAR"))));
            
            //get total bayar 
            String btnSSPD = "";
            
            if (listDataSdhBayar.size() > 0) {
                PaymentPhrforOpenPhr entPaymentPhrforOpenPhr = (PaymentPhrforOpenPhr)listDataSdhBayar.get(0);
                ja.put("Rp."+rupiah.format(Double.valueOf(data.get("JMLHBAYAR"))));
                if(entPaymentPhrforOpenPhr.getStatusReversal()==0){
                    if(data.get("NOSSPD").equals("")){
                        btnSSPD +=  "" +
                         "        <li class=\"\" "
                                + ">\n" +
                        "            <a role=\"menuitem\" class='btn btn-outline-success btn-sm' tabindex=\"-1\" style=\"cursor:pointer;border:none;width:100%\">\n" +
                        "                <i class=\"icon icon-prin\"></i>SSPD Belum Terbuat</a>" +
                        "        </li>\n" ;
                    }else{
                        btnSSPD +=  "" +
                         "        <li class=\"printLaporan\" "
                                + "data-masapajak='"+data.get("MASAPAJAK")+"'"
                                + "data-tahun-pajak='"+data.get("TAHUNPAJAK")+"'"
                                + "data-npwpd='"+data.get("NPWPD")+"'"
                                + "data-idbadan='"+data.get("KODEESPTPD")+"' "
                                + "data-kategori='"+AppSetting.PRINT_SSPD+"' "
                                + "data-approot='/dTaxintegration'"
                                + "data-lampiran='1'"
                                + ">\n" +
                        "            <a role=\"menuitem\" class='btn btn-outline-success btn-sm' tabindex=\"-1\" style=\"cursor:pointer;border:none;width:100%\">\n" +
                        "                <i class=\"icon icon-print printLaporan\"data-oid='"+data.get("NOSPTPD")+"'></i> Cetak SSPD</a>\n" +
                        "        </li>\n" ;
                    }
                }else if (entPaymentPhrforOpenPhr.getStatusReversal()==1){
                    //ja.put("Riversal");
                }
            }else{
                ja.put("0");
            }
            
            kategori = (kategori == "" || kategori == null ? kategori : "0");String button = "";
            if(data.get("TYPEPAJAK").equals("1") && data.get("TYPELAPORAN").equals("1") && data.get("TGLTERIMA").equals(null)){
                button += "<button style=\"margin-left: 0px;margin-top:5px\" type=\"button\" value='"+data.get("KODEESPTPD")+"' class=\"btn btn-success pull-left btnAddtglTerima\" id=\"btnAddtglTerima\">Atur</button>";
            }
            button += "<div class=\"dropdown print\" id='print' style=\"float: left\">\n" +
            "<button class=\"btn btn-success dropdown-toggle\" type=\"button\" id=\"menu1\" data-toggle=\"dropdown\" data-masa-pajak=\"\" data-tahun-pajak=\"\" data-npwpd=\"\" data-idbadan=\"\" data-kategori=\"404\" data-approot=\"/dTaxintegration\" data-lampiran=\"1\" role=\"presentation\">Print\n" +
            "</button>\n"
            + "<ul class=\"dropdown-menu \" role=\"menu\" aria-labelledby=\"menu1\" style='position: absolute;margin-left:-288%;margin-top: -50%;'>\n";  
                Vector getKetetapan = PstViewJenisKetetapan.listKetetapan(0, 0, PstViewJenisKetetapan.fieldNames[PstViewJenisKetetapan.FLD_JENIS_KETETAPAN_ID]+"="+data.get("TYPELAPORAN"), "");
                
                String massa = "";
                String tahun = "";
                String npwpd = "";
                String kodeEsptpd ="";
                String noSptpd = "";
                String typepajak = "0";
                if (getKetetapan.size()>0) {
                    for (int k = 0; k <=getKetetapan.size()-1; k++) {
                        ViewJenisKetetapan enJenisKetetapan = (ViewJenisKetetapan) getKetetapan.get(k);
                        if(data.get("TYPEPAJAK").equals(""+AppSetting.TYPE_REPORT_REKLAME)){
                            String wrDataPrint = "`"+PstReklame_jbb.TBL_REKLAME_JBB+"`.`"+PstReklame_jbb.fieldNames[PstReklame_jbb.FLD_KODE_SKPD]+"` = "+data.get("KODEESPTPD")+" OR "
                                    + "`"+PstReklamedenda.TBL_REKLAMEDENDA+"`.`"+PstReklamedenda.fieldNames[PstReklamedenda.FLD_KODE_SKPD]+"` = "+data.get("KODEESPTPD")+" ";
                            Vector getDataPrint = PstESPTPD.listAllKetetapan(0, 0, wrDataPrint, "","");
                            if(getDataPrint.size()>0){
                                for (int a =0 ; a<=getDataPrint.size()-1;a++){
                                    HashMap<String,String> dataPrint = (HashMap) getDataPrint.get(a);
                                    massa = dataPrint.get("MASAPAJAK");
                                    tahun = dataPrint.get("TAHUNPAJAK");
                                    npwpd = dataPrint.get("NPWPD");
                                    kodeEsptpd = dataPrint.get("KODEESPTPD");
                                    noSptpd = dataPrint.get("NOSPTPD");
                                }
                            }else{
                                massa = data.get("MASAPAJAK");
                                tahun = data.get("TAHUNPAJAK");
                                npwpd = data.get("NPWPD");
                                kodeEsptpd = data.get("KODEESPTPD");
                                noSptpd = data.get("NOSPTPD");
                            }
                        }else{
                            massa = data.get("MASAPAJAK");
                            tahun = data.get("TAHUNPAJAK");
                            npwpd = data.get("NPWPD");
                            kodeEsptpd = data.get("KODEESPTPD");
                            noSptpd = data.get("NOSPTPD");
                            noSptpd = data.get("NOSPTPD");
                            typepajak = data.get("TYPEPAJAK");
                        }
                        button +=  "" +
                         "        <li class=\"printLaporan\" "
                                + "data-masapajak='"+massa+"'"
                                + "data-tahun-pajak='"+tahun+"'"
                                + "data-npwpd='"+npwpd+"'"
                                + "data-idbadan='"+kodeEsptpd+"' "
                                + "data-kategori='"+kategori+"' "
                                + "data-typepajak='"+typepajak+"' "
                                + "data-approot='/dTaxintegration'"
                                + "data-lampiran='1'"
                                + ">\n" +
                        "            <a role=\"menuitem\" class='btn btn-outline-success btn-sm' tabindex=\"-1\" style=\"cursor:pointer;border:none;width:100%\">\n" +
                        "                <i class=\"icon icon-print printLaporan\"data-oid='"+noSptpd+"'></i> Cetak "+enJenisKetetapan.getKetetapan()+"</a>\n" +
                        "        </li>\n" +btnSSPD;
                    }
                }else{
                    button +=  "" +
                    "        <li>"+
                    "            <a role=\"menuitem\" class='btn btn-outline-success btn-sm' tabindex=\"-1\" style=\"cursor:pointer;border:none;width:100%\">\n" +
                    "                <i class=\"icon icon-print\"></i>Id Ketetapan Tidak Sesuai</a>\n" +
                    "        </li>\n" ;
                }
            button += "</ul></div>" ;
            
            if(listDataSdhBayar.size()==0){
                button += 
                        "<div class=\"dropdown\" style=\"float: left;margin-left: 2px;\">\n" +
                            "<button class=\"btn btn-primary btn-sm dropdown-toggle\" type=\"button\" id=\"menu1\" data-toggle=\"dropdown\" data-masa-pajak=\"\" data-tahun-pajak=\"\" data-npwpd=\"\" data-idbadan=\"\" data-kategori=\"404\" data-approot=\"/dTaxintegration\" data-lampiran=\"1\" role=\"presentation\">\n" +
                                "Action"+
                            "</button>\n"+
                            "<ul class=\"dropdown-menu \" role=\"menu\" aria-labelledby=\"menu1\" style=\"position: absolute;margin-top: -50%;margin-left: -288%;\">\n";

                button +=       "<li>"+
                                    "<button "+btnStlye+" type='button' class='btn btn-warning btn-sm btneditpelaporan' value='"+data.get("KODEESPTPD")+ "' style='margin-left:10px;' >Edit</button>"+
                                "</li>\n" ;

                button +=       "<li>"+
                                    "<button "+btnStlye+" data-jenis='"+data.get("TYPEPAJAK")+"' type='button' class='btn btn-danger btn-sm btnHapusLaporan' value='"+data.get("KODEESPTPD")+ "' style='margin-left:10px;' >Hapus</button>"+
                                "</li>\n" ;
            }

            
             ja.put(button);
            array.put(ja);
        }
        
        totalAfterFilter = total;
        
        try {
            result.put("iTotalRecords", total);
            result.put("iTotalDisplayRecords", totalAfterFilter);
            result.put("aaData", array);
        } catch (Exception e) {

        }
        
        return result;
    }
    
    //table all ketetapan 
    public JSONObject listKetetapanPhr(HttpServletRequest request, HttpServletResponse response,String user){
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
        String baseOn = FRMQueryString.requestString(request,"baseOn");
        String multisearch = FRMQueryString.requestString(request,"multisearch");
        
        String[] cols = {""+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_NPWPD]+"", 
                        ""+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_ID_ESPTPD]+"",
                        ""+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_LAPORAN]+"", 
                        ""+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"."+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_TGLTRANSAKSI]+"", 
                        ""+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NAMA_BADAN]+"", 
                        ""+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_PAJAK]+"", 
                        ""+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_MASA_PAJAK]+"",
                        ""+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_TAHUN_PAJAK]+"",
                        ""+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_JUMLAH_PAJAK]+"",
                        ""+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_DENDA]+"",
                        ""+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_HARUS_DIBAYAR]+"",
                        ""+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_HARUS_DIBAYAR]+"",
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
        this.searchTerm = multisearch;//request.getParameter("sSearch");
        this.colName = colName;
        this.dir = dir;
        this.start = start;
        this.colOrder = col;
        
        String whereClause =" 1=1 ";
        
        String perHari = "";
        if(!tglawal.equals("0") && !tglakhir.equals("0") && typeSearch.equals("1")){
            if(baseOn.equals("0")){
                perHari += " AND view_e_sptpd.`MASA_PAJAK` BETWEEN MONTH('"+tglawal+"') AND MONTH('"+tglakhir+"') \n"; 
                perHari += " AND view_e_sptpd.`TAHUN_PAJAK` BETWEEN YEAR('"+tglawal+"') AND YEAR('"+tglakhir+"') "; 
            }else{
                perHari += " AND view_e_sptpd.`TGL_INPUT` BETWEEN '"+tglawal+"' AND '"+tglakhir+" 23:59:59' ";
            }
        }
        
        if (this.searchTerm == null){
            whereClause += perHari;         
        }else{
            whereClause +=" AND ("+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_NPWPD]+" like '%"+this.searchTerm+"%'";
            whereClause +=" or "+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_ID_ESPTPD]+" like '%"+this.searchTerm+"%'";
            whereClause +=" or "+PstNamaBadan.TBL_NAMABADAN+"."+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NAMA_BADAN]+" like '%"+this.searchTerm+"%'";
            whereClause +=" or "+PstViewJenisKetetapan.TBL_JENIS_KETETAPAN+"."+PstViewJenisKetetapan.fieldNames[PstViewJenisKetetapan.FLD_JENIS_KETETAPAN]+" like '%"+this.searchTerm+"%'";
            whereClause +=" or "+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_MASA_PAJAK]+" like '%"+this.searchTerm+"%'";
            whereClause +=" or "+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_TAHUN_PAJAK]+" like '%"+this.searchTerm+"%'";
            whereClause +=" or "+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_JUMLAH_PAJAK]+" like '%"+this.searchTerm+"%'";
            whereClause +=" or "+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_DENDA]+" like '%"+this.searchTerm+"%'";
            whereClause +=" or "+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_HARUS_DIBAYAR]+" like '%"+this.searchTerm+"%'";
            whereClause +=" or "+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"."+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_TGLTRANSAKSI]+" like '%"+this.searchTerm+"%'";
            whereClause += ")";

            whereClause += perHari; 
            
        }
       
        String WeCategory = " "+whereClause;
        WeCategory +=" And "+PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_PAJAK]+"="+AppSetting.TYPE_REPORT_PHR;
//        if(jenisPajak != ""){
//           WeCategory +=" And "+PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_PAJAK]+"="+jenisPajak;
//        }
        if(jenisDokumen != ""){
            WeCategory +=" And "+PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_LAPORAN]+"="+jenisDokumen;
        }if(abtJenis != "") {
           //WeCategory += " And "+PstNamaBadan.fieldNames[PstNamaBadan.FLD_ABT_JENIS_ID]+"="+abtJenis;
        }if(statusRek != "" && statusRek.equals("3") && jenisPajak.equals(""+AppSetting.TYPE_REPORT_REKLAME)) {
           WeCategory += " AND "+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_STATUS]+"="+statusRek+"";
        }else if(statusRek != "" && jenisPajak.equals(""+AppSetting.TYPE_REPORT_REKLAME)){
            WeCategory += " And "+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_JENIS_PERMOHONAN]+"="+statusRek+"";
             WeCategory += " AND "+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_STATUS]+"!=3";
        }if(jenisUsaha != ""){
            WeCategory += " And "+PstNamaBadan.fieldNames[PstNamaBadan.FLD_KODE_JENIS_USAHA]+"="+jenisUsaha;
        }if(jenisUsaha != ""){
            WeCategory += " And "+PstNamaBadan.fieldNames[PstNamaBadan.FLD_KODE_JENIS_USAHA]+"="+jenisUsaha;
        }if(blnBulan != "" && blnTahun != "" && typeSearch.equals("2")){
            if(baseOn.equals("0")){
                WeCategory += " And ("+PstESPTPD.fieldNames[PstESPTPD.FLD_MASA_PAJAK]+"='"+blnBulan+"'";
                WeCategory += " And "+PstESPTPD.fieldNames[PstESPTPD.FLD_TAHUN_PAJAK]+"='"+blnTahun+"')"; 
            }else{
                WeCategory += " And (MONTH("+PstESPTPD.fieldNames[PstESPTPD.FLD_TGL_INPUT]+") = '"+blnBulan+"'";
                WeCategory += " And YEAR("+PstESPTPD.fieldNames[PstESPTPD.FLD_TGL_INPUT]+") = '"+blnTahun+"')";
            }
        }if(tahun != "" && typeSearch.equals("3")){
            if(baseOn.equals("0")){
                WeCategory += " And ("+PstESPTPD.fieldNames[PstESPTPD.FLD_TAHUN_PAJAK]+"='"+tahun+"')"; 
            }else{
                WeCategory += " And YEAR("+PstESPTPD.fieldNames[PstESPTPD.FLD_TGL_INPUT]+") = '"+tahun+"'";
            }
        }
        
        String wrJthTempo = typeSearch+","+jthBulan+","+jthTahun;
      
        int total = -1;
        Vector listAlltagihan = PstESPTPD.listAllKetetapan(0, 0, WeCategory, "", wrJthTempo);
        total = listAlltagihan.size();
        
        try {
             result = getKetetapanPhr(total, request,WeCategory);
        } catch(Exception ex){
            System.out.println(ex);
        }
       
       return result;
    }
    public JSONObject getKetetapanPhr(int total, HttpServletRequest request,String whereClause) throws JSONException{
        int totalAfterFilter = total;
        JSONObject result = new JSONObject();
        JSONArray array = new JSONArray();
        String order = "";
        String kategori = FRMQueryString.requestString(request,"schDocType");
        String jthBulan = FRMQueryString.requestString(request,"schJthBulan");
        String jthTahun = FRMQueryString.requestString(request,"schJthTahun");
        String typeSearch = FRMQueryString.requestString(request,"typeSearch");
        
        //format decimal
        String format = PstSystemProperty.getValueByName("FORMAT_RUPAIAH");
        DecimalFormat rupiah = new DecimalFormat(format);
        
        if (this.colOrder>=0){
            order += ""+colName+" "+dir+"";
        }
      
        String btnStlye = "style=\"width: 90%;margin: 0 0 5px 6px;\"";
        
        String wrJthTempo = typeSearch+","+jthBulan+","+jthTahun;
        
        Vector listAlltagihan = PstESPTPD.listAllKetetapan(start, amount, whereClause, order, wrJthTempo);
        
        for (int i =0 ; i<=listAlltagihan.size()-1;i++){
            HashMap<String,String> data = (HashMap) listAlltagihan.get(i);
            JSONArray ja = new JSONArray();
            
            String nomerWpRek = "";
            
            ja.put("<font>"+data.get("NPWPD")+""+nomerWpRek+"</font>");
            String statusRek = "";
            if(data.get("TYPEPAJAK").equals(""+AppSetting.TYPE_REPORT_REKLAME) && data.get("STATUSREK").equals("3")){
                statusRek = " ( Turun ) ";
            }else if(data.get("TYPEPAJAK").equals(""+AppSetting.TYPE_REPORT_REKLAME)){
                statusRek = " ( "+data.get("JNSPERMOHONANREK")+" ) ";
            }
            ja.put(data.get("KODEESPTPD")+""+statusRek+"");
            ja.put(data.get("TYPELAPORANNAMA"));
            String wrGetSudahBayar = PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_NOID]+"="+data.get("KODEESPTPD")+" AND "
                    + ""+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_STATUSREVERSAL]+" != 1";
            Vector listDataSdhBayar = PstPaymentPhrforOpenPhr.list(0, 0, wrGetSudahBayar, "");
            if (listDataSdhBayar.size() > 0) {
                PaymentPhrforOpenPhr entPaymentPhrforOpenPhr = (PaymentPhrforOpenPhr)listDataSdhBayar.get(0);
                ja.put(entPaymentPhrforOpenPhr.getTglTransaksi());
            }else{
                ja.put("-");
            }
            ja.put(data.get("NAMABADAN"));
            ja.put(data.get("JNSUSAHA"));
            
            ja.put(indoMonth[Integer.parseInt(data.get("MASAPAJAK"))-1]);
            ja.put(data.get("TAHUNPAJAK"));
            double jumlahPajak = Double.valueOf(""+data.get("JMLHPAJAK")) + Double.valueOf(""+data.get("SERVICESTAX"));
            ja.put("Rp."+rupiah.format(jumlahPajak));
            ja.put("Rp."+rupiah.format(Double.valueOf(""+data.get("DENDA"))));
            ja.put("Rp."+rupiah.format(Double.valueOf(""+data.get("HARUSBAYAR"))));
            
            //get total bayar 
            String btnSSPD = "";
            
            if (listDataSdhBayar.size() > 0) {
                PaymentPhrforOpenPhr entPaymentPhrforOpenPhr = (PaymentPhrforOpenPhr)listDataSdhBayar.get(0);
                ja.put("Rp."+rupiah.format(Double.valueOf(data.get("JMLHBAYAR"))));
                if(entPaymentPhrforOpenPhr.getStatusReversal()==0){
                    if(data.get("NOSSPD").equals("")){
                        btnSSPD +=  "" +
                         "        <li class=\"\" "
                                + ">\n" +
                        "            <a role=\"menuitem\" class='btn btn-outline-success btn-sm' tabindex=\"-1\" style=\"cursor:pointer;border:none;width:100%\">\n" +
                        "                <i class=\"icon icon-prin\"></i>SSPD Belum Terbuat</a>" +
                        "        </li>\n" ;
                    }else{
                        btnSSPD +=  "" +
                         "        <li class=\"printLaporan\" "
                                + "data-masapajak='"+data.get("MASAPAJAK")+"'"
                                + "data-tahun-pajak='"+data.get("TAHUNPAJAK")+"'"
                                + "data-npwpd='"+data.get("NPWPD")+"'"
                                + "data-idbadan='"+data.get("KODEESPTPD")+"' "
                                + "data-kategori='"+AppSetting.PRINT_SSPD+"' "
                                + "data-approot='/dTaxintegration'"
                                + "data-lampiran='1'"
                                + ">\n" +
                        "            <a role=\"menuitem\" class='btn btn-outline-success btn-sm' tabindex=\"-1\" style=\"cursor:pointer;border:none;width:100%\">\n" +
                        "                <i class=\"icon icon-print printLaporan\"data-oid='"+data.get("NOSPTPD")+"'></i> Cetak SSPD</a>\n" +
                        "        </li>\n" ;
                    }
                }else if (entPaymentPhrforOpenPhr.getStatusReversal()==1){
                    //ja.put("Riversal");
                }
            }else{
                ja.put("0");
            }
            
            kategori = (kategori == "" || kategori == null ? kategori : "0");String button = "";
            if(data.get("TYPEPAJAK").equals("1") && data.get("TYPELAPORAN").equals("1") && data.get("TGLTERIMA").equals(null)){
                button += "<button style=\"margin-left: 0px;margin-top:5px\" type=\"button\" value='"+data.get("KODEESPTPD")+"' class=\"btn btn-success pull-left btnAddtglTerima\" id=\"btnAddtglTerima\">Atur</button>";
            }
            button += "<div class=\"dropdown print\" id='print' style=\"float: left\">\n" +
            "<button class=\"btn btn-success dropdown-toggle\" type=\"button\" id=\"menu1\" data-toggle=\"dropdown\" data-masa-pajak=\"\" data-tahun-pajak=\"\" data-npwpd=\"\" data-idbadan=\"\" data-kategori=\"404\" data-approot=\"/dTaxintegration\" data-lampiran=\"1\" role=\"presentation\">Print\n" +
            "</button>\n"
            + "<ul class=\"dropdown-menu \" role=\"menu\" aria-labelledby=\"menu1\" style='position: absolute;margin-left:-288%;margin-top: -50%;'>\n";  
                Vector getKetetapan = PstViewJenisKetetapan.listKetetapan(0, 0, PstViewJenisKetetapan.fieldNames[PstViewJenisKetetapan.FLD_JENIS_KETETAPAN_ID]+"="+data.get("TYPELAPORAN"), "");
                
                String massa = "";
                String tahun = "";
                String npwpd = "";
                String kodeEsptpd ="";
                String noSptpd = "";
                String typepajak = "0";
                if (getKetetapan.size()>0) {
                    for (int k = 0; k <=getKetetapan.size()-1; k++) {
                        ViewJenisKetetapan enJenisKetetapan = (ViewJenisKetetapan) getKetetapan.get(k);
                        if(data.get("TYPEPAJAK").equals(""+AppSetting.TYPE_REPORT_REKLAME)){
                            String wrDataPrint = "`"+PstReklame_jbb.TBL_REKLAME_JBB+"`.`"+PstReklame_jbb.fieldNames[PstReklame_jbb.FLD_KODE_SKPD]+"` = "+data.get("KODEESPTPD")+" OR "
                                    + "`"+PstReklamedenda.TBL_REKLAMEDENDA+"`.`"+PstReklamedenda.fieldNames[PstReklamedenda.FLD_KODE_SKPD]+"` = "+data.get("KODEESPTPD")+" ";
                            Vector getDataPrint = PstESPTPD.listAllKetetapan(0, 0, wrDataPrint, "","");
                            if(getDataPrint.size()>0){
                                for (int a =0 ; a<=getDataPrint.size()-1;a++){
                                    HashMap<String,String> dataPrint = (HashMap) getDataPrint.get(a);
                                    massa = dataPrint.get("MASAPAJAK");
                                    tahun = dataPrint.get("TAHUNPAJAK");
                                    npwpd = dataPrint.get("NPWPD");
                                    kodeEsptpd = dataPrint.get("KODEESPTPD");
                                    noSptpd = dataPrint.get("NOSPTPD");
                                }
                            }else{
                                massa = data.get("MASAPAJAK");
                                tahun = data.get("TAHUNPAJAK");
                                npwpd = data.get("NPWPD");
                                kodeEsptpd = data.get("KODEESPTPD");
                                noSptpd = data.get("NOSPTPD");
                            }
                        }else{
                            massa = data.get("MASAPAJAK");
                            tahun = data.get("TAHUNPAJAK");
                            npwpd = data.get("NPWPD");
                            kodeEsptpd = data.get("KODEESPTPD");
                            noSptpd = data.get("NOSPTPD");
                            noSptpd = data.get("NOSPTPD");
                            typepajak = data.get("TYPEPAJAK");
                        }
                        button +=  "" +
                         "        <li class=\"printLaporan\" "
                                + "data-masapajak='"+massa+"'"
                                + "data-tahun-pajak='"+tahun+"'"
                                + "data-npwpd='"+npwpd+"'"
                                + "data-idbadan='"+kodeEsptpd+"' "
                                + "data-kategori='"+kategori+"' "
                                + "data-typepajak='"+typepajak+"' "
                                + "data-approot='/dTaxintegration'"
                                + "data-lampiran='1'"
                                + ">\n" +
                        "            <a role=\"menuitem\" class='btn btn-outline-success btn-sm' tabindex=\"-1\" style=\"cursor:pointer;border:none;width:100%\">\n" +
                        "                <i class=\"icon icon-print printLaporan\"data-oid='"+noSptpd+"'></i> Cetak "+enJenisKetetapan.getKetetapan()+"</a>\n" +
                        "        </li>\n" +btnSSPD;
                    }
                }else{
                    button +=  "" +
                    "        <li>"+
                    "            <a role=\"menuitem\" class='btn btn-outline-success btn-sm' tabindex=\"-1\" style=\"cursor:pointer;border:none;width:100%\">\n" +
                    "                <i class=\"icon icon-print\"></i>Id Ketetapan Tidak Sesuai</a>\n" +
                    "        </li>\n" ;
                }
            button += "</ul></div>" ;
            if(listDataSdhBayar.size()==0){
                button += 
                        "<div class=\"dropdown action\" id='action' style=\"float: left;margin-left: 2px;\">\n" +
                            "<button class=\"btn btn-primary btn-sm dropdown-toggle\" type=\"button\" id=\"menu1\" data-toggle=\"dropdown\" data-masa-pajak=\"\" data-tahun-pajak=\"\" data-npwpd=\"\" data-idbadan=\"\" data-kategori=\"404\" data-approot=\"/dTaxintegration\" data-lampiran=\"1\" role=\"presentation\">\n" +
                                "Action"+
                            "</button>\n"+
                            "<ul class=\"dropdown-menu \" role=\"menu\" aria-labelledby=\"menu1\" style=\"position: absolute;margin-top: -50%;margin-left: -288%;\">\n";

                button +=       "<li>"+
                                    "<button "+btnStlye+" type='button' class='btn btn-warning btn-sm btneditpelaporan' id='btneditpelaporan' value='"+data.get("KODEESPTPD")+ "' style='margin-left:10px;' >Edit</button>"+
                                "</li>\n" ;

                button +=       "<li>"+
                                    "<button "+btnStlye+" data-jenis='"+data.get("TYPEPAJAK")+"' type='button' class='btn btn-danger btn-sm btnHapusLaporan' id='btnHapusLaporan' value='"+data.get("KODEESPTPD")+ "' style='margin-left:10px;' >Hapus</button>"+
                                "</li>\n" ;

                button +=   "</ul>"+
                        "</div>" ;
            }

            
            ja.put(button);
            array.put(ja);
        }
        
        totalAfterFilter = total;
        
        try {
            result.put("iTotalRecords", total);
            result.put("iTotalDisplayRecords", totalAfterFilter);
            result.put("aaData", array);
        } catch (Exception e) {

        }
        
        return result;
    }
    
    //drop down status reklame
    public JSONObject dropDownStatusReklame (HttpServletRequest request, HttpServletResponse response){
        JSONObject result = new JSONObject();
        JSONArray array = new JSONArray();
        
        Vector getStatusReklame = PstReklamepermohonan.list(0, 0, "", "");
        if (getStatusReklame.size()>0) {
            for (int i = 0; i <getStatusReklame.size(); i++) {
                JSONArray ja = new JSONArray();
                Reklamepermohonan enReklamepermohonan = (Reklamepermohonan) getStatusReklame.get(i);
                ja.put("<option id='ketepanname' value='"+enReklamepermohonan.getOID()+"'>"+enReklamepermohonan.getJenis_permohonan()+"</option>");
                array.put(ja);
            }
            try {
                result.put("aaData", array);
            } catch (Exception e) {

            }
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
            if (table==1){
                //load all tagihan
                JSONObject result = new JSONObject();
                String user = request.getParameter("user");

                result = listKetetapanAbt(request, response,user);
                response.setContentType("application/json");
                response.setHeader("Cache-Control", "no-store");
                PrintWriter out = response.getWriter();
                out.print(result);
            }else if (table==2){
                //load all tagihan
                JSONObject result = new JSONObject();
                String user = request.getParameter("user");

                result = listKetetapanParkir(request, response,user);
                response.setContentType("application/json");
                response.setHeader("Cache-Control", "no-store");
                PrintWriter out = response.getWriter();
                out.print(result);
            }else if (table==3){
                //load all tagihan
                JSONObject result = new JSONObject();
                String user = request.getParameter("user");

                result = listKetetapanJalan(request, response,user);
                response.setContentType("application/json");
                response.setHeader("Cache-Control", "no-store");
                PrintWriter out = response.getWriter();
                out.print(result);
            }else if (table==4){
                //load all tagihan
                JSONObject result = new JSONObject();
                String user = request.getParameter("user");

                result = listKetetapanPhr(request, response,user);
                response.setContentType("application/json");
                response.setHeader("Cache-Control", "no-store");
                PrintWriter out = response.getWriter();
                out.print(result);
            }
        }
    }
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
