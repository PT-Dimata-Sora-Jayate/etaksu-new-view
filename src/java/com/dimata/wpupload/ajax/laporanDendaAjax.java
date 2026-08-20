/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.dimata.wpupload.ajax;

import com.dimata.common.entity.system.PstSystemProperty;
import com.dimata.dtaxintegration.entity.payment.PstPaymentPhrforPhrH;
import com.dimata.qdep.form.FRMQueryString;
import com.dimata.util.Command;
import com.dimata.webclient.AppSetting;
import com.dimata.wponline.entity.abt.PstABTJenis;
import com.dimata.wpupload.entity.esptpd.PstESPTPD;
import com.dimata.wpupload.entity.esptpd.PstReklameSkpdMain;
import com.dimata.wpupload.entity.esptpd.PstViewBelumBayar;
import com.dimata.wpupload.entity.esptpd.PstViewJenisKetetapan;
import com.dimata.wpupload.entity.esptpd.PstViewPembayaran;
import com.dimata.wpupload.entity.wpnamabadan.PstNamaBadan;
import com.dimata.wpupload.entity.wpnamabadan.PstSubjenisusaha;
import java.io.IOException;
import java.io.PrintWriter;
import java.text.DecimalFormat;
import java.util.HashMap;
import java.util.List;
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
public class laporanDendaAjax extends HttpServlet {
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
    //laoran Denda Abt detail
    public JSONObject listDendaAbtDetail (HttpServletRequest request, HttpServletResponse response,String user){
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
        String typeBayar = FRMQueryString.requestString(request,"schJenisPembayaraan");
        String jthBulan = FRMQueryString.requestString(request,"schJthBulan");
        String jthTahun = FRMQueryString.requestString(request,"schJthTahun");
        String searchRangeThAwal = FRMQueryString.requestString(request,"searchRangeThAwal");
        String searchRangeThAkhir = FRMQueryString.requestString(request,"searchRangeThAkhir");
        
        String typeSearch = FRMQueryString.requestString(request,"typeSearch");
        String shortBy = FRMQueryString.requestString(request,"searchpiutang");
        
        String[] cols = {   ""+PstViewBelumBayar.TBL_VIEW_E_SPTPD+"."+PstViewBelumBayar.fieldNames[PstViewBelumBayar.FLD_NPWPD]+"", 
                            "`"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_NO_SKPD]+"`", 
                            "`"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_TGL_INPUT]+"`", 
                            "`"+PstNamaBadan.TBL_NAMABADAN+"`.`"+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NAMA_BADAN]+"`",
                            "`"+PstSubjenisusaha.TBL_SUBJENISUSAHA+"`.`"+PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_NAMA]+"`", 
                            ""+PstViewJenisKetetapan.TBL_JENIS_KETETAPAN+"."+PstViewJenisKetetapan.fieldNames[PstViewJenisKetetapan.FLD_JENIS_KETETAPAN]+"",
                            "jabt."+PstABTJenis.fieldNames[PstABTJenis.FLD_ABT_JENIS_NAMA]+"",
                            "`"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_MASA_PAJAK]+"`",
                            "`"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_TAHUN_PAJAK]+"`",
                            "`"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_JUMLAH_OMZET]+"`",
                            "`"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_HARUS_DIBAYAR]+"`",
                            "bayar."+PstPaymentPhrforPhrH.fieldNames[PstPaymentPhrforPhrH.FLD_TAGIHAN]+"",
                            "`"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_HARUS_DIBAYAR]+"`"
                        };
      
        int amount = 10;
        int start = 0;
        int col = 0;
        String dir = "asc";
        String order = "";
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
                whereClause += " AND "+PstESPTPD.TBL_ESPTPD+".`TGL_INPUT` BETWEEN '"+tglawal+"' AND '"+tglakhir+" 23:59:59' "; 
            }                 
        }else{
            whereClause +=" AND ("+PstViewBelumBayar.TBL_VIEW_E_SPTPD+"."+PstViewBelumBayar.fieldNames[PstViewBelumBayar.FLD_NPWPD]+" like '%"+this.searchTerm+"%'";
            whereClause +=" or `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_NO_SKPD]+"` like '%"+this.searchTerm+"%'";
            whereClause +=" or `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_TGL_INPUT]+"` like '%"+this.searchTerm+"%'";
            whereClause +=" or `"+PstSubjenisusaha.TBL_SUBJENISUSAHA+"`.`"+PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_NAMA]+"` like '%"+this.searchTerm+"%'";
            whereClause +=" or `"+PstNamaBadan.TBL_NAMABADAN+"`.`"+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NAMA_BADAN]+"` like '%"+this.searchTerm+"%'";
            whereClause +=" or "+PstViewJenisKetetapan.TBL_JENIS_KETETAPAN+"."+PstViewJenisKetetapan.fieldNames[PstViewJenisKetetapan.FLD_JENIS_KETETAPAN]+" like '%"+this.searchTerm+"%'";
            whereClause +=" or jabt."+PstABTJenis.fieldNames[PstABTJenis.FLD_ABT_JENIS_NAMA]+" like '%"+this.searchTerm+"%'";
            whereClause +=" or `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_MASA_PAJAK]+"` like '%"+this.searchTerm+"%'";
            whereClause +=" or `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_TAHUN_PAJAK]+"` like '%"+this.searchTerm+"%'";
            whereClause +=" or `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_JUMLAH_OMZET]+"` like '%"+this.searchTerm+"%'";
            whereClause +=" or `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_HARUS_DIBAYAR]+"` like '%"+this.searchTerm+"%'";
            whereClause +=" or bayar."+PstPaymentPhrforPhrH.fieldNames[PstPaymentPhrforPhrH.FLD_TAGIHAN]+" like '%"+this.searchTerm+"%'";
            whereClause +=" or `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_HARUS_DIBAYAR]+"` like '%"+this.searchTerm+"%'";
            whereClause += ")";
            if(!tglawal.equals("0") && !tglakhir.equals("0") && typeSearch.equals("1")){
                whereClause += " And "+PstESPTPD.TBL_ESPTPD+".`TGL_INPUT` BETWEEN '"+tglawal+"' AND '"+tglakhir+" 23:59:59' "; 
            }
        }
        
//        whereClause += " AND bayar.`NO_ID` IS NULL";
        
        String WeCategory = " "+whereClause;
        WeCategory +=" And "+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_PAJAK]+"="+AppSetting.TYPE_REPORT_ABT;
//        if(jenisPajak != ""){
//           WeCategory +=" And "+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_PAJAK]+"="+jenisPajak;
//        }
        if(jenisDokumen != ""){
            WeCategory +=" And "+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_LAPORAN]+"="+jenisDokumen;
        }if(abtJenis != "") {
           WeCategory += " And "+PstNamaBadan.TBL_NAMABADAN+"."+PstNamaBadan.fieldNames[PstNamaBadan.FLD_ABT_JENIS_ID]+"="+abtJenis;
        }if(statusRek != "" && statusRek.equals("3") && jenisPajak.equals(""+AppSetting.TYPE_REPORT_REKLAME)) {
           WeCategory += " AND "+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_STATUS]+"="+statusRek+"";
        }else if(statusRek != "" && jenisPajak.equals(""+AppSetting.TYPE_REPORT_REKLAME)){
            WeCategory += " And "+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_JENIS_PERMOHONAN]+"="+statusRek+"";
             WeCategory += " AND "+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_STATUS]+"!=3";
        }if(jenisUsaha != ""){
            WeCategory += " And "+PstNamaBadan.TBL_NAMABADAN+"."+PstNamaBadan.fieldNames[PstNamaBadan.FLD_KODE_JENIS_USAHA]+"="+jenisUsaha;
        }if(blnBulan != "" && blnTahun != "" && typeSearch.equals("2")){
            WeCategory += " And ("+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_MASA_PAJAK]+"='"+blnBulan+"'";
            WeCategory += " And "+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_TAHUN_PAJAK]+"='"+blnTahun+"')";
        }if(tahun != "" && typeSearch.equals("3")){
            WeCategory += " And "+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_TAHUN_PAJAK]+"="+tahun;
        }if(searchRangeThAwal != "" && searchRangeThAkhir != "" && typeSearch.equals("5")){
            WeCategory += " And "+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_TAHUN_PAJAK]+" BETWEEN '"+searchRangeThAwal+"' AND '"+searchRangeThAkhir+"' ";
        }
        WeCategory += " And "+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_DENDA]+" != 0";
        String wrJthTempo = typeSearch+","+jthBulan+","+jthTahun;
        int total = -1;
        Vector listViewBelumBayar = PstViewBelumBayar.listDenda(0,0, WeCategory, "",wrJthTempo);
        total =listViewBelumBayar.size();
        
        try {
            result = getPiutangAbtDetail(total, request,user,WeCategory);
        } catch(Exception ex){
            System.out.println(ex);
        }
       
       return result;
    }
    public JSONObject getPiutangAbtDetail(int total, HttpServletRequest request,String user, String whereClause) throws JSONException{
        int totalAfterFilter = total;
        JSONObject result = new JSONObject();
        JSONArray array = new JSONArray();
        String approot = request.getParameter("approot");
        String jthBulan = FRMQueryString.requestString(request,"schJthBulan");
        String jthTahun = FRMQueryString.requestString(request,"schJthTahun");
        String typeSearch = FRMQueryString.requestString(request,"typeSearch");
        String order ="";
        
        //format decimal
        String format = PstSystemProperty.getValueByName("FORMAT_RUPAIAH");
        DecimalFormat rupiah = new DecimalFormat(format);

        if (this.colOrder>=0){
            order += ""+colName+" "+dir+"";
        }
      
        String wrJthTempo = typeSearch+","+jthBulan+","+jthTahun;
        Vector listViewBelumBayar = PstViewBelumBayar.listDenda(start, amount,whereClause,order,wrJthTempo);
        
        for (int i =0 ; i<=listViewBelumBayar.size()-1;i++){
            HashMap<String,String> data = (HashMap) listViewBelumBayar.get(i);
            JSONArray ja = new JSONArray();
            double piutang = Double.valueOf(""+data.get("DENDA")) -  Double.valueOf(""+data.get("DENDABAYAR"));
            ja.put(data.get("NPWPD"));
            ja.put(data.get("NOSKPD"));
            ja.put(data.get("TGLINPUT"));
            ja.put(data.get("NAMABADAN"));
            ja.put(data.get("JENISUSAHA"));
            ja.put(data.get("TYPELAPORANNAMA"));
            ja.put(data.get("KATEGORIABT"));
            ja.put(""+indoMonth[Integer.parseInt(data.get("MASAPAJAK"))-1]);
            ja.put(data.get("TAHUNPAJAK"));
            ja.put(data.get("OMZET"));
            ja.put("Rp."+rupiah.format(Double.valueOf(""+data.get("DENDA"))));
            ja.put("Rp."+rupiah.format(Double.valueOf(""+data.get("DENDABAYAR"))));
            ja.put("Rp."+rupiah.format(piutang));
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
    
    //denda abt badan
    public JSONObject listDendaAbtBadan (HttpServletRequest request, HttpServletResponse response,String user){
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
        String typeBayar = FRMQueryString.requestString(request,"schJenisPembayaraan");
        String jthBulan = FRMQueryString.requestString(request,"schJthBulan");
        String jthTahun = FRMQueryString.requestString(request,"schJthTahun");
        String searchRangeThAwal = FRMQueryString.requestString(request,"searchRangeThAwal");
        String searchRangeThAkhir = FRMQueryString.requestString(request,"searchRangeThAkhir");
        
        String typeSearch = FRMQueryString.requestString(request,"typeSearch");
        String shortBy = FRMQueryString.requestString(request,"searchpiutang");
        
        String[] cols = {   
                            "NPWPD",
                            "NAMABADAN",
                            "NMPAJAK",
                            "TAGIHAN",
                            "JMLHBAYAR",
                            "PIUTANG"
                        };
      
        int amount = 10;
        int start = 0;
        int col = 0;
        String dir = "asc";
        String order = "";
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
        
        
        String whereClause =" ";
        String whereClause2 ="1=1 GROUP BY BADAN_ID";
        if (this.searchTerm == null){
            if(!tglawal.equals("0") && !tglakhir.equals("0") && typeSearch.equals("1")){
                whereClause += " And tgh.`TGL_INPUT` BETWEEN '"+tglawal+"' AND '"+tglakhir+" 23:59:59' ";
            }                 
        }else{
            whereClause +=" AND (nm."+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NPWPD]+" like '%"+this.searchTerm+"%'";
            whereClause +=" or nm."+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NAMA_BADAN]+" like '%"+this.searchTerm+"%'";
            whereClause +=" or nm."+PstNamaBadan.fieldNames[PstNamaBadan.FLD_KODE_JENIS_WP]+" like '%"+this.searchTerm+"%'";
            whereClause += ")";
            if(!tglawal.equals("0") && !tglakhir.equals("0") && typeSearch.equals("1")){
                whereClause += " And tgh.`TGL_INPUT` BETWEEN '"+tglawal+"' AND '"+tglakhir+" 23:59:59' "; 
            }
        }
        
        String WeCategory = " "+whereClause;
        WeCategory +=" And tgh."+PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_PAJAK]+"="+AppSetting.TYPE_REPORT_ABT;
//        if(jenisPajak != ""){
//           WeCategory +=" And "+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_PAJAK]+"="+jenisPajak;
//        }
        if(jenisDokumen != ""){
            WeCategory +=" And tgh."+PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_LAPORAN]+"="+jenisDokumen;
        }if(abtJenis != "") {
           WeCategory += " And nm."+PstNamaBadan.fieldNames[PstNamaBadan.FLD_ABT_JENIS_ID]+"="+abtJenis;
        }
//        if(statusRek != "" && statusRek.equals("3") && jenisPajak.equals(""+AppSetting.TYPE_REPORT_REKLAME)) {
//           WeCategory += " AND "+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_STATUS]+"="+statusRek+"";
//        }else if(statusRek != "" && jenisPajak.equals(""+AppSetting.TYPE_REPORT_REKLAME)){
//            WeCategory += " And "+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_JENIS_PERMOHONAN]+"="+statusRek+"";
//            WeCategory += " AND "+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_STATUS]+"!=3";
//        }
        if(jenisUsaha != ""){
            WeCategory += " And nm."+PstNamaBadan.fieldNames[PstNamaBadan.FLD_KODE_JENIS_USAHA]+"="+jenisUsaha;
        }if(blnBulan != "" && blnTahun != "" && typeSearch.equals("2")){
            WeCategory += " And (tgh."+PstESPTPD.fieldNames[PstESPTPD.FLD_MASA_PAJAK]+"='"+blnBulan+"'";
            WeCategory += " And tgh."+PstESPTPD.fieldNames[PstESPTPD.FLD_TAHUN_PAJAK]+"='"+blnTahun+"')";
        }if(tahun != "" && typeSearch.equals("3")){
            WeCategory += " And tgh."+PstESPTPD.fieldNames[PstESPTPD.FLD_TAHUN_PAJAK]+"="+tahun;
        }if(searchRangeThAwal != "" && searchRangeThAkhir != "" && typeSearch.equals("5")){
            WeCategory += " And tgh."+PstESPTPD.fieldNames[PstESPTPD.FLD_TAHUN_PAJAK]+" BETWEEN '"+searchRangeThAwal+"' AND '"+searchRangeThAkhir+"' ";
        }
        String wrJthTempo = typeSearch+","+jthBulan+","+jthTahun;
//        WeCategory += " GROUP BY BADAN_ID";
        int total = -1;
        Vector listViewBelumBayar = PstViewBelumBayar.listDendaBadan(0,0, whereClause2,WeCategory, "",wrJthTempo);
        total =listViewBelumBayar.size();
        
        try {
            result = getDendaAbtBadan(total, request,user,WeCategory,whereClause2);
        } catch(Exception ex){
            System.out.println(ex);
        }
       
       return result;
    }
    public JSONObject getDendaAbtBadan(int total, HttpServletRequest request,String user, String whereClause,String whereClause2) throws JSONException{
        int totalAfterFilter = total;
        JSONObject result = new JSONObject();
        JSONArray array = new JSONArray();
        String approot = request.getParameter("approot");
        String jthBulan = FRMQueryString.requestString(request,"schJthBulan");
        String jthTahun = FRMQueryString.requestString(request,"schJthTahun");
        String typeSearch = FRMQueryString.requestString(request,"typeSearch");
        String order ="";
        
        //format decimal
        String format = PstSystemProperty.getValueByName("FORMAT_RUPAIAH");
        DecimalFormat rupiah = new DecimalFormat(format);

        if (this.colOrder>=0){
            order += ""+colName+" "+dir+"";
        }
      
        String wrJthTempo = typeSearch+","+jthBulan+","+jthTahun;
        Vector listViewBelumBayar = PstViewBelumBayar.listDendaBadan(start, amount,whereClause2,whereClause,order,wrJthTempo);
        
        for (int i =0 ; i<=listViewBelumBayar.size()-1;i++){
            HashMap<String,String> data = (HashMap) listViewBelumBayar.get(i);
            JSONArray ja = new JSONArray();
            ja.put(data.get("NPWPD"));
            ja.put(data.get("NAMABADAN"));
            ja.put(data.get("NMPAJAK"));
            ja.put("Rp."+rupiah.format(Double.valueOf(""+data.get("TAGIHAN"))));
            ja.put("Rp."+rupiah.format(Double.valueOf(""+data.get("JMLHBAYAR"))));
            ja.put("Rp."+rupiah.format(Double.valueOf(""+data.get("PIUTANG"))));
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
    
    //denda parkir badan
    public JSONObject listDendaParkirBadan (HttpServletRequest request, HttpServletResponse response,String user){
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
        String typeBayar = FRMQueryString.requestString(request,"schJenisPembayaraan");
        String jthBulan = FRMQueryString.requestString(request,"schJthBulan");
        String jthTahun = FRMQueryString.requestString(request,"schJthTahun");
        String searchRangeThAwal = FRMQueryString.requestString(request,"searchRangeThAwal");
        String searchRangeThAkhir = FRMQueryString.requestString(request,"searchRangeThAkhir");
        
        String typeSearch = FRMQueryString.requestString(request,"typeSearch");
        String shortBy = FRMQueryString.requestString(request,"searchpiutang");
        
        String[] cols = {   
                            "NPWPD",
                            "NAMABADAN",
                            "NMPAJAK",
                            "TAGIHAN",
                            "JMLHBAYAR",
                            "PIUTANG"
                        };
      
        int amount = 10;
        int start = 0;
        int col = 0;
        String dir = "asc";
        String order = "";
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
        
        
        String whereClause =" ";
        String whereClause2 ="1=1 GROUP BY BADAN_ID";
        if (this.searchTerm == null){
            if(!tglawal.equals("0") && !tglakhir.equals("0") && typeSearch.equals("1")){
                whereClause += " And tgh.`TGL_INPUT` BETWEEN '"+tglawal+"' AND '"+tglakhir+" 23:59:59' ";
            }                 
        }else{
            whereClause +=" AND (nm."+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NPWPD]+" like '%"+this.searchTerm+"%'";
            whereClause +=" or nm."+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NAMA_BADAN]+" like '%"+this.searchTerm+"%'";
            whereClause +=" or nm."+PstNamaBadan.fieldNames[PstNamaBadan.FLD_KODE_JENIS_WP]+" like '%"+this.searchTerm+"%'";
            whereClause += ")";
            if(!tglawal.equals("0") && !tglakhir.equals("0") && typeSearch.equals("1")){
                whereClause += " And tgh.`TGL_INPUT` BETWEEN '"+tglawal+"' AND '"+tglakhir+" 23:59:59' "; 
            }
        }
        
        String WeCategory = " "+whereClause;
        WeCategory +=" And tgh."+PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_PAJAK]+"="+AppSetting.TYPE_REPORT_PARKIR;
//        if(jenisPajak != ""){
//           WeCategory +=" And "+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_PAJAK]+"="+jenisPajak;
//        }
        if(jenisDokumen != ""){
            WeCategory +=" And tgh."+PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_LAPORAN]+"="+jenisDokumen;
        }if(abtJenis != "") {
           WeCategory += " And nm."+PstNamaBadan.fieldNames[PstNamaBadan.FLD_ABT_JENIS_ID]+"="+abtJenis;
        }
//        if(statusRek != "" && statusRek.equals("3") && jenisPajak.equals(""+AppSetting.TYPE_REPORT_REKLAME)) {
//           WeCategory += " AND "+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_STATUS]+"="+statusRek+"";
//        }else if(statusRek != "" && jenisPajak.equals(""+AppSetting.TYPE_REPORT_REKLAME)){
//            WeCategory += " And "+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_JENIS_PERMOHONAN]+"="+statusRek+"";
//            WeCategory += " AND "+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_STATUS]+"!=3";
//        }
        if(jenisUsaha != ""){
            WeCategory += " And nm."+PstNamaBadan.fieldNames[PstNamaBadan.FLD_KODE_JENIS_USAHA]+"="+jenisUsaha;
        }if(blnBulan != "" && blnTahun != "" && typeSearch.equals("2")){
            WeCategory += " And (tgh."+PstESPTPD.fieldNames[PstESPTPD.FLD_MASA_PAJAK]+"='"+blnBulan+"'";
            WeCategory += " And tgh."+PstESPTPD.fieldNames[PstESPTPD.FLD_TAHUN_PAJAK]+"='"+blnTahun+"')";
        }if(tahun != "" && typeSearch.equals("3")){
            WeCategory += " And tgh."+PstESPTPD.fieldNames[PstESPTPD.FLD_TAHUN_PAJAK]+"="+tahun;
        }if(searchRangeThAwal != "" && searchRangeThAkhir != "" && typeSearch.equals("5")){
            WeCategory += " And tgh."+PstESPTPD.fieldNames[PstESPTPD.FLD_TAHUN_PAJAK]+" BETWEEN '"+searchRangeThAwal+"' AND '"+searchRangeThAkhir+"' ";
        }
        String wrJthTempo = typeSearch+","+jthBulan+","+jthTahun;
//        WeCategory += " GROUP BY BADAN_ID";
        int total = -1;
        Vector listViewBelumBayar = PstViewBelumBayar.listDendaBadan(0,0, whereClause2,WeCategory, "",wrJthTempo);
        total =listViewBelumBayar.size();
        
        try {
            result = getDendaParkirBadan(total, request,user,WeCategory,whereClause2);
        } catch(Exception ex){
            System.out.println(ex);
        }
       
       return result;
    }
    public JSONObject getDendaParkirBadan(int total, HttpServletRequest request,String user, String whereClause,String whereClause2) throws JSONException{
        int totalAfterFilter = total;
        JSONObject result = new JSONObject();
        JSONArray array = new JSONArray();
        String approot = request.getParameter("approot");
        String jthBulan = FRMQueryString.requestString(request,"schJthBulan");
        String jthTahun = FRMQueryString.requestString(request,"schJthTahun");
        String typeSearch = FRMQueryString.requestString(request,"typeSearch");
        String order ="";
        
        //format decimal
        String format = PstSystemProperty.getValueByName("FORMAT_RUPAIAH");
        DecimalFormat rupiah = new DecimalFormat(format);

        if (this.colOrder>=0){
            order += ""+colName+" "+dir+"";
        }
      
        String wrJthTempo = typeSearch+","+jthBulan+","+jthTahun;
        Vector listViewBelumBayar = PstViewBelumBayar.listDendaBadan(start, amount,whereClause2,whereClause,order,wrJthTempo);
        
        for (int i =0 ; i<=listViewBelumBayar.size()-1;i++){
            HashMap<String,String> data = (HashMap) listViewBelumBayar.get(i);
            JSONArray ja = new JSONArray();
            ja.put(data.get("NPWPD"));
            ja.put(data.get("NAMABADAN"));
            ja.put(data.get("NMPAJAK"));
            ja.put("Rp."+rupiah.format(Double.valueOf(""+data.get("TAGIHAN"))));
            ja.put("Rp."+rupiah.format(Double.valueOf(""+data.get("JMLHBAYAR"))));
            ja.put("Rp."+rupiah.format(Double.valueOf(""+data.get("PIUTANG"))));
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
    
    //laoran Denda parkir detail
    public JSONObject listDendaParkirDetail (HttpServletRequest request, HttpServletResponse response,String user){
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
        String typeBayar = FRMQueryString.requestString(request,"schJenisPembayaraan");
        String jthBulan = FRMQueryString.requestString(request,"schJthBulan");
        String jthTahun = FRMQueryString.requestString(request,"schJthTahun");
        String searchRangeThAwal = FRMQueryString.requestString(request,"searchRangeThAwal");
        String searchRangeThAkhir = FRMQueryString.requestString(request,"searchRangeThAkhir");
        
        String typeSearch = FRMQueryString.requestString(request,"typeSearch");
        String shortBy = FRMQueryString.requestString(request,"searchpiutang");
        
        String[] cols = {   ""+PstViewBelumBayar.TBL_VIEW_E_SPTPD+"."+PstViewBelumBayar.fieldNames[PstViewBelumBayar.FLD_NPWPD]+"", 
                            "`"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_NO_SKPD]+"`", 
                            "`"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_TGL_INPUT]+"`", 
                            "`"+PstNamaBadan.TBL_NAMABADAN+"`.`"+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NAMA_BADAN]+"`",
                            "`"+PstSubjenisusaha.TBL_SUBJENISUSAHA+"`.`"+PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_NAMA]+"`", 
                            ""+PstViewJenisKetetapan.TBL_JENIS_KETETAPAN+"."+PstViewJenisKetetapan.fieldNames[PstViewJenisKetetapan.FLD_JENIS_KETETAPAN]+"",
                            "`"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_MASA_PAJAK]+"`",
                            "`"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_TAHUN_PAJAK]+"`",
                            "`"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_HARUS_DIBAYAR]+"`",
                            "bayar."+PstPaymentPhrforPhrH.fieldNames[PstPaymentPhrforPhrH.FLD_TAGIHAN]+"",
                            "`"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_HARUS_DIBAYAR]+"`"
                        };
      
        int amount = 10;
        int start = 0;
        int col = 0;
        String dir = "asc";
        String order = "";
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
                whereClause += " AND "+PstESPTPD.TBL_ESPTPD+".`TGL_INPUT` BETWEEN '"+tglawal+"' AND '"+tglakhir+" 23:59:59' "; 
            }                 
        }else{
            whereClause +=" AND ("+PstViewBelumBayar.TBL_VIEW_E_SPTPD+"."+PstViewBelumBayar.fieldNames[PstViewBelumBayar.FLD_NPWPD]+" like '%"+this.searchTerm+"%'";
            whereClause +=" or `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_NO_SKPD]+"` like '%"+this.searchTerm+"%'";
            whereClause +=" or `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_TGL_INPUT]+"` like '%"+this.searchTerm+"%'";
            whereClause +=" or `"+PstSubjenisusaha.TBL_SUBJENISUSAHA+"`.`"+PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_NAMA]+"` like '%"+this.searchTerm+"%'";
            whereClause +=" or `"+PstNamaBadan.TBL_NAMABADAN+"`.`"+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NAMA_BADAN]+"` like '%"+this.searchTerm+"%'";
            whereClause +=" or "+PstViewJenisKetetapan.TBL_JENIS_KETETAPAN+"."+PstViewJenisKetetapan.fieldNames[PstViewJenisKetetapan.FLD_JENIS_KETETAPAN]+" like '%"+this.searchTerm+"%'";
            whereClause +=" or jabt."+PstABTJenis.fieldNames[PstABTJenis.FLD_ABT_JENIS_NAMA]+" like '%"+this.searchTerm+"%'";
            whereClause +=" or `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_MASA_PAJAK]+"` like '%"+this.searchTerm+"%'";
            whereClause +=" or `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_TAHUN_PAJAK]+"` like '%"+this.searchTerm+"%'";
            whereClause +=" or `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_JUMLAH_OMZET]+"` like '%"+this.searchTerm+"%'";
            whereClause +=" or `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_HARUS_DIBAYAR]+"` like '%"+this.searchTerm+"%'";
            whereClause +=" or bayar."+PstPaymentPhrforPhrH.fieldNames[PstPaymentPhrforPhrH.FLD_TAGIHAN]+" like '%"+this.searchTerm+"%'";
            whereClause +=" or `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_HARUS_DIBAYAR]+"` like '%"+this.searchTerm+"%'";
            whereClause += ")";
            if(!tglawal.equals("0") && !tglakhir.equals("0") && typeSearch.equals("1")){
                whereClause += " And "+PstESPTPD.TBL_ESPTPD+".`TGL_INPUT` BETWEEN '"+tglawal+"' AND '"+tglakhir+" 23:59:59' "; 
            }
        }
        
//        whereClause += " AND bayar.`NO_ID` IS NULL";
        
        String WeCategory = " "+whereClause;
        WeCategory +=" And "+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_PAJAK]+"="+AppSetting.TYPE_REPORT_PARKIR;
//        if(jenisPajak != ""){
//           WeCategory +=" And "+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_PAJAK]+"="+jenisPajak;
//        }
        if(jenisDokumen != ""){
            WeCategory +=" And "+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_LAPORAN]+"="+jenisDokumen;
        }if(abtJenis != "") {
           WeCategory += " And "+PstNamaBadan.TBL_NAMABADAN+"."+PstNamaBadan.fieldNames[PstNamaBadan.FLD_ABT_JENIS_ID]+"="+abtJenis;
        }if(statusRek != "" && statusRek.equals("3") && jenisPajak.equals(""+AppSetting.TYPE_REPORT_REKLAME)) {
           WeCategory += " AND "+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_STATUS]+"="+statusRek+"";
        }else if(statusRek != "" && jenisPajak.equals(""+AppSetting.TYPE_REPORT_REKLAME)){
            WeCategory += " And "+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_JENIS_PERMOHONAN]+"="+statusRek+"";
             WeCategory += " AND "+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_STATUS]+"!=3";
        }if(jenisUsaha != ""){
            WeCategory += " And "+PstNamaBadan.TBL_NAMABADAN+"."+PstNamaBadan.fieldNames[PstNamaBadan.FLD_KODE_JENIS_USAHA]+"="+jenisUsaha;
        }if(blnBulan != "" && blnTahun != "" && typeSearch.equals("2")){
            WeCategory += " And ("+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_MASA_PAJAK]+"='"+blnBulan+"'";
            WeCategory += " And "+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_TAHUN_PAJAK]+"='"+blnTahun+"')";
        }if(tahun != "" && typeSearch.equals("3")){
            WeCategory += " And "+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_TAHUN_PAJAK]+"="+tahun;
        }if(searchRangeThAwal != "" && searchRangeThAkhir != "" && typeSearch.equals("5")){
            WeCategory += " And "+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_TAHUN_PAJAK]+" BETWEEN '"+searchRangeThAwal+"' AND '"+searchRangeThAkhir+"' ";
        }
        WeCategory += " And "+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_DENDA]+" != 0";
        String wrJthTempo = typeSearch+","+jthBulan+","+jthTahun;
        int total = -1;
        Vector listViewBelumBayar = PstViewBelumBayar.listDenda(0,0, WeCategory, "",wrJthTempo);
        total =listViewBelumBayar.size();
        
        try {
            result = getPiutangParkirDetail(total, request,user,WeCategory);
        } catch(Exception ex){
            System.out.println(ex);
        }
       
       return result;
    }
    public JSONObject getPiutangParkirDetail(int total, HttpServletRequest request,String user, String whereClause) throws JSONException{
        int totalAfterFilter = total;
        JSONObject result = new JSONObject();
        JSONArray array = new JSONArray();
        String approot = request.getParameter("approot");
        String jthBulan = FRMQueryString.requestString(request,"schJthBulan");
        String jthTahun = FRMQueryString.requestString(request,"schJthTahun");
        String typeSearch = FRMQueryString.requestString(request,"typeSearch");
        String order ="";
        
        //format decimal
        String format = PstSystemProperty.getValueByName("FORMAT_RUPAIAH");
        DecimalFormat rupiah = new DecimalFormat(format);

        if (this.colOrder>=0){
            order += ""+colName+" "+dir+"";
        }
      
        String wrJthTempo = typeSearch+","+jthBulan+","+jthTahun;
        Vector listViewBelumBayar = PstViewBelumBayar.listDenda(start, amount,whereClause,order,wrJthTempo);
        
        for (int i =0 ; i<=listViewBelumBayar.size()-1;i++){
            HashMap<String,String> data = (HashMap) listViewBelumBayar.get(i);
            JSONArray ja = new JSONArray();
            double piutang = Double.valueOf(""+data.get("DENDA")) -  Double.valueOf(""+data.get("DENDABAYAR"));
            ja.put(data.get("NPWPD"));
            ja.put(data.get("NOSPTPD"));
            ja.put(data.get("TGLINPUT"));
            ja.put(data.get("NAMABADAN"));
            ja.put(data.get("JENISUSAHA"));
            ja.put(data.get("TYPELAPORANNAMA"));
            ja.put(""+indoMonth[Integer.parseInt(data.get("MASAPAJAK"))-1]);
            ja.put(data.get("TAHUNPAJAK"));
            ja.put("Rp."+rupiah.format(Double.valueOf(""+data.get("DENDA"))));
            ja.put("Rp."+rupiah.format(Double.valueOf(""+data.get("DENDABAYAR"))));
            ja.put("Rp."+rupiah.format(piutang));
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
    
    //denda P.Jalan badan
    public JSONObject listDendaJalanBadan (HttpServletRequest request, HttpServletResponse response,String user){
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
        String typeBayar = FRMQueryString.requestString(request,"schJenisPembayaraan");
        String jthBulan = FRMQueryString.requestString(request,"schJthBulan");
        String jthTahun = FRMQueryString.requestString(request,"schJthTahun");
        String searchRangeThAwal = FRMQueryString.requestString(request,"searchRangeThAwal");
        String searchRangeThAkhir = FRMQueryString.requestString(request,"searchRangeThAkhir");
        
        String typeSearch = FRMQueryString.requestString(request,"typeSearch");
        String shortBy = FRMQueryString.requestString(request,"searchpiutang");
        
        String[] cols = {   
                            "NPWPD",
                            "NAMABADAN",
                            "NMPAJAK",
                            "TAGIHAN",
                            "JMLHBAYAR",
                            "PIUTANG"
                        };
      
        int amount = 10;
        int start = 0;
        int col = 0;
        String dir = "asc";
        String order = "";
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
        
        
        String whereClause =" ";
        String whereClause2 ="1=1 GROUP BY BADAN_ID";
        if (this.searchTerm == null){
            if(!tglawal.equals("0") && !tglakhir.equals("0") && typeSearch.equals("1")){
                whereClause += " And tgh.`TGL_INPUT` BETWEEN '"+tglawal+"' AND '"+tglakhir+" 23:59:59' ";
            }                 
        }else{
            whereClause +=" AND (nm."+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NPWPD]+" like '%"+this.searchTerm+"%'";
            whereClause +=" or nm."+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NAMA_BADAN]+" like '%"+this.searchTerm+"%'";
            whereClause +=" or nm."+PstNamaBadan.fieldNames[PstNamaBadan.FLD_KODE_JENIS_WP]+" like '%"+this.searchTerm+"%'";
            whereClause += ")";
            if(!tglawal.equals("0") && !tglakhir.equals("0") && typeSearch.equals("1")){
                whereClause += " And tgh.`TGL_INPUT` BETWEEN '"+tglawal+"' AND '"+tglakhir+" 23:59:59' "; 
            }
        }
        
        String WeCategory = " "+whereClause;
        WeCategory +=" And tgh."+PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_PAJAK]+"="+AppSetting.TYPE_REPORT_PENERANGAN_JALAN;
//        if(jenisPajak != ""){
//           WeCategory +=" And "+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_PAJAK]+"="+jenisPajak;
//        }
        if(jenisDokumen != ""){
            WeCategory +=" And tgh."+PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_LAPORAN]+"="+jenisDokumen;
        }if(abtJenis != "") {
           WeCategory += " And nm."+PstNamaBadan.fieldNames[PstNamaBadan.FLD_ABT_JENIS_ID]+"="+abtJenis;
        }
//        if(statusRek != "" && statusRek.equals("3") && jenisPajak.equals(""+AppSetting.TYPE_REPORT_REKLAME)) {
//           WeCategory += " AND "+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_STATUS]+"="+statusRek+"";
//        }else if(statusRek != "" && jenisPajak.equals(""+AppSetting.TYPE_REPORT_REKLAME)){
//            WeCategory += " And "+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_JENIS_PERMOHONAN]+"="+statusRek+"";
//            WeCategory += " AND "+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_STATUS]+"!=3";
//        }
        if(jenisUsaha != ""){
            WeCategory += " And nm."+PstNamaBadan.fieldNames[PstNamaBadan.FLD_KODE_JENIS_USAHA]+"="+jenisUsaha;
        }if(blnBulan != "" && blnTahun != "" && typeSearch.equals("2")){
            WeCategory += " And (tgh."+PstESPTPD.fieldNames[PstESPTPD.FLD_MASA_PAJAK]+"='"+blnBulan+"'";
            WeCategory += " And tgh."+PstESPTPD.fieldNames[PstESPTPD.FLD_TAHUN_PAJAK]+"='"+blnTahun+"')";
        }if(tahun != "" && typeSearch.equals("3")){
            WeCategory += " And tgh."+PstESPTPD.fieldNames[PstESPTPD.FLD_TAHUN_PAJAK]+"="+tahun;
        }if(searchRangeThAwal != "" && searchRangeThAkhir != "" && typeSearch.equals("5")){
            WeCategory += " And tgh."+PstESPTPD.fieldNames[PstESPTPD.FLD_TAHUN_PAJAK]+" BETWEEN '"+searchRangeThAwal+"' AND '"+searchRangeThAkhir+"' ";
        }
        String wrJthTempo = typeSearch+","+jthBulan+","+jthTahun;
//        WeCategory += " GROUP BY BADAN_ID";
        int total = -1;
        Vector listViewBelumBayar = PstViewBelumBayar.listDendaBadan(0,0, whereClause2,WeCategory, "",wrJthTempo);
        total =listViewBelumBayar.size();
        
        try {
            result = getDendaJalanBadan(total, request,user,WeCategory,whereClause2);
        } catch(Exception ex){
            System.out.println(ex);
        }
       
       return result;
    }
    public JSONObject getDendaJalanBadan(int total, HttpServletRequest request,String user, String whereClause,String whereClause2) throws JSONException{
        int totalAfterFilter = total;
        JSONObject result = new JSONObject();
        JSONArray array = new JSONArray();
        String approot = request.getParameter("approot");
        String jthBulan = FRMQueryString.requestString(request,"schJthBulan");
        String jthTahun = FRMQueryString.requestString(request,"schJthTahun");
        String typeSearch = FRMQueryString.requestString(request,"typeSearch");
        String order ="";
        
        //format decimal
        String format = PstSystemProperty.getValueByName("FORMAT_RUPAIAH");
        DecimalFormat rupiah = new DecimalFormat(format);

        if (this.colOrder>=0){
            order += ""+colName+" "+dir+"";
        }
      
        String wrJthTempo = typeSearch+","+jthBulan+","+jthTahun;
        Vector listViewBelumBayar = PstViewBelumBayar.listDendaBadan(start, amount,whereClause2,whereClause,order,wrJthTempo);
        
        for (int i =0 ; i<=listViewBelumBayar.size()-1;i++){
            HashMap<String,String> data = (HashMap) listViewBelumBayar.get(i);
            JSONArray ja = new JSONArray();
            ja.put(data.get("NPWPD"));
            ja.put(data.get("NAMABADAN"));
            ja.put(data.get("NMPAJAK"));
            ja.put("Rp."+rupiah.format(Double.valueOf(""+data.get("TAGIHAN"))));
            ja.put("Rp."+rupiah.format(Double.valueOf(""+data.get("JMLHBAYAR"))));
            ja.put("Rp."+rupiah.format(Double.valueOf(""+data.get("PIUTANG"))));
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
    
    //laoran Denda P.jalan detail
    public JSONObject listDendaJalanDetail (HttpServletRequest request, HttpServletResponse response,String user){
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
        String typeBayar = FRMQueryString.requestString(request,"schJenisPembayaraan");
        String jthBulan = FRMQueryString.requestString(request,"schJthBulan");
        String jthTahun = FRMQueryString.requestString(request,"schJthTahun");
        String searchRangeThAwal = FRMQueryString.requestString(request,"searchRangeThAwal");
        String searchRangeThAkhir = FRMQueryString.requestString(request,"searchRangeThAkhir");
        
        String typeSearch = FRMQueryString.requestString(request,"typeSearch");
        String shortBy = FRMQueryString.requestString(request,"searchpiutang");
        
        String[] cols = {   ""+PstViewBelumBayar.TBL_VIEW_E_SPTPD+"."+PstViewBelumBayar.fieldNames[PstViewBelumBayar.FLD_NPWPD]+"", 
                            "`"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_NO_SKPD]+"`", 
                            "`"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_TGL_INPUT]+"`", 
                            "`"+PstNamaBadan.TBL_NAMABADAN+"`.`"+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NAMA_BADAN]+"`",
                            "`"+PstSubjenisusaha.TBL_SUBJENISUSAHA+"`.`"+PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_NAMA]+"`", 
                            ""+PstViewJenisKetetapan.TBL_JENIS_KETETAPAN+"."+PstViewJenisKetetapan.fieldNames[PstViewJenisKetetapan.FLD_JENIS_KETETAPAN]+"",
                            "`"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_MASA_PAJAK]+"`",
                            "`"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_TAHUN_PAJAK]+"`",
                            "`"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_HARUS_DIBAYAR]+"`",
                            "bayar."+PstPaymentPhrforPhrH.fieldNames[PstPaymentPhrforPhrH.FLD_TAGIHAN]+"",
                            "`"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_HARUS_DIBAYAR]+"`"
                        };
      
        int amount = 10;
        int start = 0;
        int col = 0;
        String dir = "asc";
        String order = "";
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
                whereClause += " AND "+PstESPTPD.TBL_ESPTPD+".`TGL_INPUT` BETWEEN '"+tglawal+"' AND '"+tglakhir+" 23:59:59' "; 
            }                 
        }else{
            whereClause +=" AND ("+PstViewBelumBayar.TBL_VIEW_E_SPTPD+"."+PstViewBelumBayar.fieldNames[PstViewBelumBayar.FLD_NPWPD]+" like '%"+this.searchTerm+"%'";
            whereClause +=" or `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_NO_SKPD]+"` like '%"+this.searchTerm+"%'";
            whereClause +=" or `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_TGL_INPUT]+"` like '%"+this.searchTerm+"%'";
            whereClause +=" or `"+PstSubjenisusaha.TBL_SUBJENISUSAHA+"`.`"+PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_NAMA]+"` like '%"+this.searchTerm+"%'";
            whereClause +=" or `"+PstNamaBadan.TBL_NAMABADAN+"`.`"+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NAMA_BADAN]+"` like '%"+this.searchTerm+"%'";
            whereClause +=" or "+PstViewJenisKetetapan.TBL_JENIS_KETETAPAN+"."+PstViewJenisKetetapan.fieldNames[PstViewJenisKetetapan.FLD_JENIS_KETETAPAN]+" like '%"+this.searchTerm+"%'";
            whereClause +=" or jabt."+PstABTJenis.fieldNames[PstABTJenis.FLD_ABT_JENIS_NAMA]+" like '%"+this.searchTerm+"%'";
            whereClause +=" or `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_MASA_PAJAK]+"` like '%"+this.searchTerm+"%'";
            whereClause +=" or `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_TAHUN_PAJAK]+"` like '%"+this.searchTerm+"%'";
            whereClause +=" or `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_JUMLAH_OMZET]+"` like '%"+this.searchTerm+"%'";
            whereClause +=" or `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_HARUS_DIBAYAR]+"` like '%"+this.searchTerm+"%'";
            whereClause +=" or bayar."+PstPaymentPhrforPhrH.fieldNames[PstPaymentPhrforPhrH.FLD_TAGIHAN]+" like '%"+this.searchTerm+"%'";
            whereClause +=" or `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_HARUS_DIBAYAR]+"` like '%"+this.searchTerm+"%'";
            whereClause += ")";
            if(!tglawal.equals("0") && !tglakhir.equals("0") && typeSearch.equals("1")){
                whereClause += " And "+PstESPTPD.TBL_ESPTPD+".`TGL_INPUT` BETWEEN '"+tglawal+"' AND '"+tglakhir+" 23:59:59' "; 
            }
        }
        
//        whereClause += " AND bayar.`NO_ID` IS NULL";
        
        String WeCategory = " "+whereClause;
        WeCategory +=" And "+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_PAJAK]+"="+AppSetting.TYPE_REPORT_PENERANGAN_JALAN;
//        if(jenisPajak != ""){
//           WeCategory +=" And "+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_PAJAK]+"="+jenisPajak;
//        }
        if(jenisDokumen != ""){
            WeCategory +=" And "+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_LAPORAN]+"="+jenisDokumen;
        }if(abtJenis != "") {
           WeCategory += " And "+PstNamaBadan.TBL_NAMABADAN+"."+PstNamaBadan.fieldNames[PstNamaBadan.FLD_ABT_JENIS_ID]+"="+abtJenis;
        }if(statusRek != "" && statusRek.equals("3") && jenisPajak.equals(""+AppSetting.TYPE_REPORT_REKLAME)) {
           WeCategory += " AND "+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_STATUS]+"="+statusRek+"";
        }else if(statusRek != "" && jenisPajak.equals(""+AppSetting.TYPE_REPORT_REKLAME)){
            WeCategory += " And "+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_JENIS_PERMOHONAN]+"="+statusRek+"";
             WeCategory += " AND "+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_STATUS]+"!=3";
        }if(jenisUsaha != ""){
            WeCategory += " And "+PstNamaBadan.TBL_NAMABADAN+"."+PstNamaBadan.fieldNames[PstNamaBadan.FLD_KODE_JENIS_USAHA]+"="+jenisUsaha;
        }if(blnBulan != "" && blnTahun != "" && typeSearch.equals("2")){
            WeCategory += " And ("+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_MASA_PAJAK]+"='"+blnBulan+"'";
            WeCategory += " And "+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_TAHUN_PAJAK]+"='"+blnTahun+"')";
        }if(tahun != "" && typeSearch.equals("3")){
            WeCategory += " And "+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_TAHUN_PAJAK]+"="+tahun;
        }if(searchRangeThAwal != "" && searchRangeThAkhir != "" && typeSearch.equals("5")){
            WeCategory += " And "+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_TAHUN_PAJAK]+" BETWEEN '"+searchRangeThAwal+"' AND '"+searchRangeThAkhir+"' ";
        }
        WeCategory += " And "+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_DENDA]+" != 0";
        String wrJthTempo = typeSearch+","+jthBulan+","+jthTahun;
        int total = -1;
        Vector listViewBelumBayar = PstViewBelumBayar.listDenda(0,0, WeCategory, "",wrJthTempo);
        total =listViewBelumBayar.size();
        
        try {
            result = getPiutangParkirDetail(total, request,user,WeCategory);
        } catch(Exception ex){
            System.out.println(ex);
        }
       
       return result;
    }
    public JSONObject getPiutangJalanDetail(int total, HttpServletRequest request,String user, String whereClause) throws JSONException{
        int totalAfterFilter = total;
        JSONObject result = new JSONObject();
        JSONArray array = new JSONArray();
        String approot = request.getParameter("approot");
        String jthBulan = FRMQueryString.requestString(request,"schJthBulan");
        String jthTahun = FRMQueryString.requestString(request,"schJthTahun");
        String typeSearch = FRMQueryString.requestString(request,"typeSearch");
        String order ="";
        
        //format decimal
        String format = PstSystemProperty.getValueByName("FORMAT_RUPAIAH");
        DecimalFormat rupiah = new DecimalFormat(format);

        if (this.colOrder>=0){
            order += ""+colName+" "+dir+"";
        }
      
        String wrJthTempo = typeSearch+","+jthBulan+","+jthTahun;
        Vector listViewBelumBayar = PstViewBelumBayar.listDenda(start, amount,whereClause,order,wrJthTempo);
        
        for (int i =0 ; i<=listViewBelumBayar.size()-1;i++){
            HashMap<String,String> data = (HashMap) listViewBelumBayar.get(i);
            JSONArray ja = new JSONArray();
            double piutang = Double.valueOf(""+data.get("DENDA")) -  Double.valueOf(""+data.get("DENDABAYAR"));
            ja.put(data.get("NPWPD"));
            ja.put(data.get("NOSPTPD"));
            ja.put(data.get("TGLINPUT"));
            ja.put(data.get("NAMABADAN"));
            ja.put(data.get("JENISUSAHA"));
            ja.put(data.get("TYPELAPORANNAMA"));
            ja.put(""+indoMonth[Integer.parseInt(data.get("MASAPAJAK"))-1]);
            ja.put(data.get("TAHUNPAJAK"));
            ja.put("Rp."+rupiah.format(Double.valueOf(""+data.get("DENDA"))));
            ja.put("Rp."+rupiah.format(Double.valueOf(""+data.get("DENDABAYAR"))));
            ja.put("Rp."+rupiah.format(piutang));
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
    
    //denda phr badan
    public JSONObject listDendaPhrBadan (HttpServletRequest request, HttpServletResponse response,String user){
        JSONObject result = new JSONObject();
        String tglawal = FRMQueryString.requestString(request,"schDateFrom");
        String tglakhir = FRMQueryString.requestString(request,"schDateTo");
        String jenisPajak = FRMQueryString.requestString(request,"schJenisPajak");
        String[] jenisDokumens = request.getParameterValues("schDocType");
        String abtJenis = FRMQueryString.requestString(request,"schAbtJenis");
        String statusRek = FRMQueryString.requestString(request,"schStatusRek");
        String jenisUsaha = FRMQueryString.requestString(request,"schJenisUsaha");
        String blnBulan = FRMQueryString.requestString(request,"schBulanBln");
        String blnTahun = FRMQueryString.requestString(request,"schTahunBln");
        String tahun = FRMQueryString.requestString(request,"schTahun");
        String typeBayar = FRMQueryString.requestString(request,"schJenisPembayaraan");
        String jthBulan = FRMQueryString.requestString(request,"schJthBulan");
        String jthTahun = FRMQueryString.requestString(request,"schJthTahun");
        String searchRangeThAwal = FRMQueryString.requestString(request,"searchRangeThAwal");
        String searchRangeThAkhir = FRMQueryString.requestString(request,"searchRangeThAkhir");
        
        String typeSearch = FRMQueryString.requestString(request,"typeSearch");
        String shortBy = FRMQueryString.requestString(request,"searchpiutang");
        String baseOn = FRMQueryString.requestString(request,"baseOn");
        String multiSearch = FRMQueryString.requestString(request,"multisearch");
        
        String[] cols = {   
                            "NPWPD",
                            "NAMABADAN",
                            "NMPAJAK",
                            "TAGIHAN",
                            "JMLHBAYAR",
                            "PIUTANG"
                        };
      
        int amount = 10;
        int start = 0;
        int col = 0;
        String dir = "asc";
        String order = "";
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
        this.searchTerm = multiSearch;//request.getParameter("sSearch");
        this.colName = colName;
        this.dir = dir;
        this.start = start;
        this.colOrder = col;
        
        
        String whereClause =" ";
        String whereClause2 ="1=1 GROUP BY BADAN_ID";
        
        String perHari = "";
        if(!tglawal.equals("0") && !tglakhir.equals("0") && typeSearch.equals("1")){
            if(baseOn.equals("0")){
                perHari += " AND tgh.`MASA_PAJAK` BETWEEN MONTH('"+tglawal+"') AND MONTH('"+tglakhir+"') \n"; 
                perHari += " AND tgh.`TAHUN_PAJAK` BETWEEN YEAR('"+tglawal+"') AND YEAR('"+tglakhir+"') "; 
            }else{
                perHari += " AND tgh.`TGL_INPUT` BETWEEN '"+tglawal+"' AND '"+tglakhir+" 23:59:59' ";
            }
        }
        
        if (this.searchTerm == null){
            whereClause += perHari;
        }else{
            whereClause +=" AND (nm."+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NPWPD]+" like '%"+this.searchTerm+"%'";
            whereClause +=" or nm."+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NAMA_BADAN]+" like '%"+this.searchTerm+"%'";
            whereClause +=" or nm."+PstNamaBadan.fieldNames[PstNamaBadan.FLD_KODE_JENIS_WP]+" like '%"+this.searchTerm+"%'";
            whereClause += ")";
            whereClause += perHari;
        }
        
        String WeCategory = " "+whereClause;
        WeCategory +=" And tgh."+PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_PAJAK]+"="+AppSetting.TYPE_REPORT_PHR;
//        if(jenisPajak != ""){
//           WeCategory +=" And "+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_PAJAK]+"="+jenisPajak;
//        }
        if(jenisDokumens != null){
            String doc = "";
            for (int i = 0; i < jenisDokumens.length; i++) {
                if(i == jenisDokumens.length-1){
                    doc +=jenisDokumens[i];
                }else{
                    doc +=jenisDokumens[i]+",";
                }
                
            }
            WeCategory +=" And tgh."+PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_LAPORAN]+" IN ("+doc+") ";
        }if(abtJenis != "") {
           WeCategory += " And nm."+PstNamaBadan.fieldNames[PstNamaBadan.FLD_ABT_JENIS_ID]+"="+abtJenis;
        }
//        if(statusRek != "" && statusRek.equals("3") && jenisPajak.equals(""+AppSetting.TYPE_REPORT_REKLAME)) {
//           WeCategory += " AND "+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_STATUS]+"="+statusRek+"";
//        }else if(statusRek != "" && jenisPajak.equals(""+AppSetting.TYPE_REPORT_REKLAME)){
//            WeCategory += " And "+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_JENIS_PERMOHONAN]+"="+statusRek+"";
//            WeCategory += " AND "+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_STATUS]+"!=3";
//        }
        if(jenisUsaha != ""){
            WeCategory += " And nm."+PstNamaBadan.fieldNames[PstNamaBadan.FLD_KODE_JENIS_USAHA]+"="+jenisUsaha;
        }if(blnBulan != "" && blnTahun != "" && typeSearch.equals("2")){
            if(baseOn.equals("0")){
                WeCategory += " And (tgh."+PstESPTPD.fieldNames[PstESPTPD.FLD_MASA_PAJAK]+"='"+blnBulan+"'";
                WeCategory += " And tgh."+PstESPTPD.fieldNames[PstESPTPD.FLD_TAHUN_PAJAK]+"='"+blnTahun+"')"; 
            }else{
                WeCategory += " And (MONTH(tgh."+PstESPTPD.fieldNames[PstESPTPD.FLD_TGL_INPUT]+") = '"+blnBulan+"'";
                WeCategory += " And YEAR(tgh."+PstESPTPD.fieldNames[PstESPTPD.FLD_TGL_INPUT]+") = '"+blnTahun+"')";
            }
        }if(tahun != "" && typeSearch.equals("3")){
            if(baseOn.equals("0")){
                WeCategory += " And (tgh."+PstESPTPD.fieldNames[PstESPTPD.FLD_TAHUN_PAJAK]+"='"+tahun+"')"; 
            }else{
                WeCategory += " And YEAR(tgh."+PstESPTPD.fieldNames[PstESPTPD.FLD_TGL_INPUT]+") = '"+tahun+"'";
            }
        }if(searchRangeThAwal != "" && searchRangeThAkhir != "" && typeSearch.equals("5")){
            if(baseOn.equals("0")){
                WeCategory += " And tgh."+PstESPTPD.fieldNames[PstESPTPD.FLD_TAHUN_PAJAK]+" BETWEEN '"+searchRangeThAwal+"' AND '"+searchRangeThAkhir+"' ";
            }else{
                WeCategory += " And YEAR(tgh."+PstESPTPD.fieldNames[PstESPTPD.FLD_TGL_INPUT]+") BETWEEN '"+searchRangeThAwal+"' AND '"+searchRangeThAkhir+"' ";
            }
        }
        String wrJthTempo = typeSearch+","+jthBulan+","+jthTahun;
//        WeCategory += " GROUP BY BADAN_ID";
        int total = -1;
        Vector listViewBelumBayar = PstViewBelumBayar.listDendaBadan(0,0, whereClause2,WeCategory, "",wrJthTempo);
        total =listViewBelumBayar.size();
        
        try {
            result = getDendaPhrBadan(total, request,user,WeCategory,whereClause2);
        } catch(Exception ex){
            System.out.println(ex);
        }
       
       return result;
    }
    public JSONObject getDendaPhrBadan(int total, HttpServletRequest request,String user, String whereClause,String whereClause2) throws JSONException{
        int totalAfterFilter = total;
        JSONObject result = new JSONObject();
        JSONArray array = new JSONArray();
        String approot = request.getParameter("approot");
        String jthBulan = FRMQueryString.requestString(request,"schJthBulan");
        String jthTahun = FRMQueryString.requestString(request,"schJthTahun");
        String typeSearch = FRMQueryString.requestString(request,"typeSearch");
        String order ="";
        
        //format decimal
        String format = PstSystemProperty.getValueByName("FORMAT_RUPAIAH");
        DecimalFormat rupiah = new DecimalFormat(format);

        if (this.colOrder>=0){
            order += ""+colName+" "+dir+"";
        }
      
        String wrJthTempo = typeSearch+","+jthBulan+","+jthTahun;
        Vector listViewBelumBayar = PstViewBelumBayar.listDendaBadan(start, amount,whereClause2,whereClause,order,wrJthTempo);
        
        for (int i =0 ; i<=listViewBelumBayar.size()-1;i++){
            HashMap<String,String> data = (HashMap) listViewBelumBayar.get(i);
            JSONArray ja = new JSONArray();
            ja.put(data.get("NPWPD"));
            ja.put(data.get("NAMABADAN"));
            ja.put(data.get("NMPAJAK"));
            ja.put("Rp."+rupiah.format(Double.valueOf(""+data.get("TAGIHAN"))));
            ja.put("Rp."+rupiah.format(Double.valueOf(""+data.get("JMLHBAYAR"))));
            ja.put("Rp."+rupiah.format(Double.valueOf(""+data.get("PIUTANG"))));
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
    
    //laoran Denda phr detail
    public JSONObject listDendaPhrDetail (HttpServletRequest request, HttpServletResponse response,String user){
        JSONObject result = new JSONObject();
        String tglawal = FRMQueryString.requestString(request,"schDateFrom");
        String tglakhir = FRMQueryString.requestString(request,"schDateTo");
        String jenisPajak = FRMQueryString.requestString(request,"schJenisPajak");
        String[] jenisDokumens = request.getParameterValues("schDocType");
        String abtJenis = FRMQueryString.requestString(request,"schAbtJenis");
        String statusRek = FRMQueryString.requestString(request,"schStatusRek");
        String jenisUsaha = FRMQueryString.requestString(request,"schJenisUsaha");
        String blnBulan = FRMQueryString.requestString(request,"schBulanBln");
        String blnTahun = FRMQueryString.requestString(request,"schTahunBln");
        String tahun = FRMQueryString.requestString(request,"schTahun");
        String typeBayar = FRMQueryString.requestString(request,"schJenisPembayaraan");
        String jthBulan = FRMQueryString.requestString(request,"schJthBulan");
        String jthTahun = FRMQueryString.requestString(request,"schJthTahun");
        String searchRangeThAwal = FRMQueryString.requestString(request,"searchRangeThAwal");
        String searchRangeThAkhir = FRMQueryString.requestString(request,"searchRangeThAkhir");
        
        String typeSearch = FRMQueryString.requestString(request,"typeSearch");
        String shortBy = FRMQueryString.requestString(request,"searchpiutang");
        String baseOn = FRMQueryString.requestString(request,"baseOn");
        String multiSearch = FRMQueryString.requestString(request,"multisearch");
        
        String[] cols = {   "`"+PstESPTPD.TBL_ESPTPD+"`."+PstESPTPD.fieldNames[PstESPTPD.FLD_NPWPD]+"", 
                            "`"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_NO_SKPD]+"`", 
                            "`"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_TGL_INPUT]+"`", 
                            "`"+PstNamaBadan.TBL_NAMABADAN+"`.`"+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NAMA_BADAN]+"`",
                            "`"+PstSubjenisusaha.TBL_SUBJENISUSAHA+"`.`"+PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_NAMA]+"`", 
                            ""+PstViewJenisKetetapan.TBL_JENIS_KETETAPAN+"."+PstViewJenisKetetapan.fieldNames[PstViewJenisKetetapan.FLD_JENIS_KETETAPAN]+"",
                            "`"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_MASA_PAJAK]+"`",
                            "`"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_TAHUN_PAJAK]+"`",
                            "`"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_HARUS_DIBAYAR]+"`",
                            "bayar."+PstPaymentPhrforPhrH.fieldNames[PstPaymentPhrforPhrH.FLD_TAGIHAN]+"",
                            "`"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_HARUS_DIBAYAR]+"`"
                        };
      
        int amount = 10;
        int start = 0;
        int col = 0;
        String dir = "asc";
        String order = "";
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
        this.searchTerm = multiSearch;//request.getParameter("sSearch");
        this.colName = colName;
        this.dir = dir;
        this.start = start;
        this.colOrder = col;
        
        
        String whereClause =" 1=1 ";
        
        String perHari = "";
        if(!tglawal.equals("0") && !tglakhir.equals("0") && typeSearch.equals("1")){
            if(baseOn.equals("0")){
                perHari += " AND "+PstESPTPD.TBL_ESPTPD+".`MASA_PAJAK` BETWEEN MONTH('"+tglawal+"') AND MONTH('"+tglakhir+"') \n"; 
                perHari += " AND "+PstESPTPD.TBL_ESPTPD+".`TAHUN_PAJAK` BETWEEN YEAR('"+tglawal+"') AND YEAR('"+tglakhir+"') "; 
            }else{
                perHari += " AND "+PstESPTPD.TBL_ESPTPD+".`TGL_INPUT` BETWEEN '"+tglawal+"' AND '"+tglakhir+" 23:59:59' ";
            }
        }
        
        if (this.searchTerm == null){
            whereClause += perHari;              
        }else{
            whereClause +=" AND ("+PstViewBelumBayar.TBL_VIEW_E_SPTPD+"."+PstViewBelumBayar.fieldNames[PstViewBelumBayar.FLD_NPWPD]+" like '%"+this.searchTerm+"%'";
            whereClause +=" or `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_NO_SKPD]+"` like '%"+this.searchTerm+"%'";
            whereClause +=" or `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_TGL_INPUT]+"` like '%"+this.searchTerm+"%'";
            whereClause +=" or `"+PstSubjenisusaha.TBL_SUBJENISUSAHA+"`.`"+PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_NAMA]+"` like '%"+this.searchTerm+"%'";
            whereClause +=" or `"+PstNamaBadan.TBL_NAMABADAN+"`.`"+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NAMA_BADAN]+"` like '%"+this.searchTerm+"%'";
            whereClause +=" or "+PstViewJenisKetetapan.TBL_JENIS_KETETAPAN+"."+PstViewJenisKetetapan.fieldNames[PstViewJenisKetetapan.FLD_JENIS_KETETAPAN]+" like '%"+this.searchTerm+"%'";
            whereClause +=" or jabt."+PstABTJenis.fieldNames[PstABTJenis.FLD_ABT_JENIS_NAMA]+" like '%"+this.searchTerm+"%'";
            whereClause +=" or `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_MASA_PAJAK]+"` like '%"+this.searchTerm+"%'";
            whereClause +=" or `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_TAHUN_PAJAK]+"` like '%"+this.searchTerm+"%'";
            whereClause +=" or `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_JUMLAH_OMZET]+"` like '%"+this.searchTerm+"%'";
            whereClause +=" or `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_HARUS_DIBAYAR]+"` like '%"+this.searchTerm+"%'";
            whereClause +=" or bayar."+PstPaymentPhrforPhrH.fieldNames[PstPaymentPhrforPhrH.FLD_TAGIHAN]+" like '%"+this.searchTerm+"%'";
            whereClause +=" or `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_HARUS_DIBAYAR]+"` like '%"+this.searchTerm+"%'";
            whereClause += ")";
            whereClause += perHari;
        }
        
//        whereClause += " AND bayar.`NO_ID` IS NULL";
        
        String WeCategory = " "+whereClause;
        WeCategory +=" And "+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_PAJAK]+"="+AppSetting.TYPE_REPORT_PHR;
//        if(jenisPajak != ""){
//           WeCategory +=" And "+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_PAJAK]+"="+jenisPajak;
//        }
        if(jenisDokumens != null){
            String doc = "";
            for (int i = 0; i < jenisDokumens.length; i++) {
                if(i == jenisDokumens.length-1){
                    doc +=jenisDokumens[i];
                }else{
                    doc +=jenisDokumens[i]+",";
                }
                
            }
            WeCategory +=" And "+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_LAPORAN]+" IN ("+doc+") ";
        }if(abtJenis != "") {
           WeCategory += " And "+PstNamaBadan.TBL_NAMABADAN+"."+PstNamaBadan.fieldNames[PstNamaBadan.FLD_ABT_JENIS_ID]+"="+abtJenis;
        }if(statusRek != "" && statusRek.equals("3") && jenisPajak.equals(""+AppSetting.TYPE_REPORT_REKLAME)) {
           WeCategory += " AND "+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_STATUS]+"="+statusRek+"";
        }else if(statusRek != "" && jenisPajak.equals(""+AppSetting.TYPE_REPORT_REKLAME)){
            WeCategory += " And "+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_JENIS_PERMOHONAN]+"="+statusRek+"";
             WeCategory += " AND "+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_STATUS]+"!=3";
        }if(jenisUsaha != ""){
            WeCategory += " And "+PstNamaBadan.TBL_NAMABADAN+"."+PstNamaBadan.fieldNames[PstNamaBadan.FLD_KODE_JENIS_USAHA]+"="+jenisUsaha;
        }if(blnBulan != "" && blnTahun != "" && typeSearch.equals("2")){
            if(baseOn.equals("0")){
                WeCategory += " And ("+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_MASA_PAJAK]+"='"+blnBulan+"'";
                WeCategory += " And "+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_TAHUN_PAJAK]+"='"+blnTahun+"')"; 
            }else{
                WeCategory += " And (MONTH("+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_TGL_INPUT]+") = '"+blnBulan+"'";
                WeCategory += " And YEAR("+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_TGL_INPUT]+") = '"+blnTahun+"')";
            }
        }if(tahun != "" && typeSearch.equals("3")){
            if(baseOn.equals("0")){
                WeCategory += " And ("+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_TAHUN_PAJAK]+"='"+tahun+"')"; 
            }else{
                WeCategory += " And YEAR("+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_TGL_INPUT]+") = '"+tahun+"'";
            }
        }if(searchRangeThAwal != "" && searchRangeThAkhir != "" && typeSearch.equals("5")){
            if(baseOn.equals("0")){
                WeCategory += " And "+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_TAHUN_PAJAK]+" BETWEEN '"+searchRangeThAwal+"' AND '"+searchRangeThAkhir+"' ";
            }else{
                WeCategory += " And YEAR("+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_TGL_INPUT]+") BETWEEN '"+searchRangeThAwal+"' AND '"+searchRangeThAkhir+"' ";
            }
        }
        WeCategory += " And "+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_DENDA]+" != 0";
        String wrJthTempo = typeSearch+","+jthBulan+","+jthTahun;
        int total = -1;
        Vector listViewBelumBayar = PstViewBelumBayar.listDenda(0,0, WeCategory, "",wrJthTempo);
        total =listViewBelumBayar.size();
        
        try {
            result = getPiutangPhrDetail(total, request,user,WeCategory);
        } catch(Exception ex){
            System.out.println(ex);
        }
       
       return result;
    }
    public JSONObject getPiutangPhrDetail(int total, HttpServletRequest request,String user, String whereClause) throws JSONException{
        int totalAfterFilter = total;
        JSONObject result = new JSONObject();
        JSONArray array = new JSONArray();
        String approot = request.getParameter("approot");
        String jthBulan = FRMQueryString.requestString(request,"schJthBulan");
        String jthTahun = FRMQueryString.requestString(request,"schJthTahun");
        String typeSearch = FRMQueryString.requestString(request,"typeSearch");
        String order ="";
        
        //format decimal
        String format = PstSystemProperty.getValueByName("FORMAT_RUPAIAH");
        DecimalFormat rupiah = new DecimalFormat(format);

        if (this.colOrder>=0){
            order += ""+colName+" "+dir+"";
        }
      
        String wrJthTempo = typeSearch+","+jthBulan+","+jthTahun;
        Vector listViewBelumBayar = PstViewBelumBayar.listDenda(start, amount,whereClause,order,wrJthTempo);
        
        for (int i =0 ; i<=listViewBelumBayar.size()-1;i++){
            HashMap<String,String> data = (HashMap) listViewBelumBayar.get(i);
            JSONArray ja = new JSONArray();
            double piutang = Double.valueOf(""+data.get("DENDA")) -  Double.valueOf(""+data.get("DENDABAYAR"));
            ja.put(data.get("NPWPD"));
            ja.put(data.get("NOSKPD"));
            ja.put(data.get("TGLINPUT"));
            ja.put(data.get("NAMABADAN"));
            ja.put(data.get("JENISUSAHA"));
            ja.put(data.get("TYPELAPORANNAMA"));
            ja.put(""+indoMonth[Integer.parseInt(data.get("MASAPAJAK"))-1]);
            ja.put(data.get("TAHUNPAJAK"));
            ja.put("Rp."+rupiah.format(Double.valueOf(""+data.get("DENDA"))));
            ja.put("Rp."+rupiah.format(Double.valueOf(""+data.get("DENDABAYAR"))));
            ja.put("Rp."+rupiah.format(piutang));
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
    
    //piutang badan
    public JSONObject listDendaRekBadan (HttpServletRequest request, HttpServletResponse response,String user){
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
        String typeBayar = FRMQueryString.requestString(request,"schJenisPembayaraan");
        String jthBulan = FRMQueryString.requestString(request,"schJthBulan");
        String jthTahun = FRMQueryString.requestString(request,"schJthTahun");
        String searchRangeThAwal = FRMQueryString.requestString(request,"searchRangeThAwal");
        String searchRangeThAkhir = FRMQueryString.requestString(request,"searchRangeThAkhir");
        
        String typeSearch = FRMQueryString.requestString(request,"typeSearch");
        String shortBy = FRMQueryString.requestString(request,"searchpiutang");
        
        String[] cols = {   
                            "NPWPD",
                            "NAMA_BADAN",
                            "NAMA",
                            "POTENSI",
                            "REALISASI",
                            "PIUTANG"
                        };
      
        int amount = 10;
        int start = 0;
        int col = 0;
        String dir = "asc";
        String order = "";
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
        
        
        String whereClause =" ";
        if (this.searchTerm == null){
            if(!tglawal.equals("0") && !tglakhir.equals("0") && typeSearch.equals("1")){
                whereClause += " And rekmain."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_REG_DATE]+" BETWEEN '"+tglawal+"' AND '"+tglakhir+" 23:59:59' ";
            }                 
        }else{
            whereClause +=" AND (bdn."+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NPWPD]+" like '%"+this.searchTerm+"%'";
            whereClause +=" or bdn."+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NAMA_BADAN]+" like '%"+this.searchTerm+"%'";
            whereClause +=" or bdn."+PstNamaBadan.fieldNames[PstNamaBadan.FLD_KODE_JENIS_WP]+" like '%"+this.searchTerm+"%'";
            whereClause += ")";
            if(!tglawal.equals("0") && !tglakhir.equals("0") && typeSearch.equals("1")){
                whereClause += " And rekmain."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_REG_DATE]+" BETWEEN '"+tglawal+"' AND '"+tglakhir+" 23:59:59' "; 
            }
        }
        
        String WeCategory = " "+whereClause;
        WeCategory +=" And tgh."+PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_PAJAK]+"="+AppSetting.TYPE_REPORT_REKLAME;
//        if(jenisPajak != ""){
//           WeCategory +=" And "+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_PAJAK]+"="+jenisPajak;
//        }
        if(jenisDokumen != ""){
            WeCategory +=" And tgh."+PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_LAPORAN]+"="+jenisDokumen;
        }if(abtJenis != "") {
           WeCategory += " And bdn."+PstNamaBadan.fieldNames[PstNamaBadan.FLD_ABT_JENIS_ID]+"="+abtJenis;
        }
        if(statusRek != "" && statusRek.equals("3") && jenisPajak.equals(""+AppSetting.TYPE_REPORT_REKLAME)) {
           WeCategory += " AND rekmain."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_STATUS]+"="+statusRek+"";
        }else if(statusRek != "" && jenisPajak.equals(""+AppSetting.TYPE_REPORT_REKLAME)){
            WeCategory += " And rekmain."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_JENIS_PERMOHONAN]+"="+statusRek+"";
            WeCategory += " AND rekmain."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_STATUS]+"!=3";
        }
        if(jenisUsaha != ""){
            WeCategory += " And bdn."+PstNamaBadan.fieldNames[PstNamaBadan.FLD_KODE_JENIS_USAHA]+"="+jenisUsaha;
        }if(blnBulan != "" && blnTahun != "" && typeSearch.equals("2")){
            WeCategory += " And (MONTH(rekmain."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_REG_DATE]+")='"+blnBulan+"'";
            WeCategory += " And YEAR(rekmain."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_REG_DATE]+")='"+blnTahun+"')";
        }if(tahun != "" && typeSearch.equals("3")){
            WeCategory += " And YEAR(rekmain."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_REG_DATE]+")="+tahun;
        }if(searchRangeThAwal != "" && searchRangeThAkhir != "" && typeSearch.equals("5")){
            WeCategory += " And tgh."+PstESPTPD.fieldNames[PstESPTPD.FLD_TAHUN_PAJAK]+" BETWEEN '"+searchRangeThAwal+"' AND '"+searchRangeThAkhir+"' ";
        }
        WeCategory += " AND rekdenda.`JUMLAH_DENDA` !=0";
        String wrJthTempo = typeSearch+","+jthBulan+","+jthTahun;
        //WeCategory += " GROUP BY BADAN_ID";
        int total = -1;
        Vector listViewBelumBayar = PstViewBelumBayar.listDendaBadanRek(0,0,WeCategory,"",wrJthTempo);
        total =listViewBelumBayar.size();
        
        try {
            result = getDendaRekBadan(total, request,user,WeCategory);
        } catch(Exception ex){
            System.out.println(ex);
        }
       
       return result;
    }
    public JSONObject getDendaRekBadan(int total, HttpServletRequest request,String user, String whereClause) throws JSONException{
        int totalAfterFilter = total;
        JSONObject result = new JSONObject();
        JSONArray array = new JSONArray();
        String approot = request.getParameter("approot");
        String jthBulan = FRMQueryString.requestString(request,"schJthBulan");
        String jthTahun = FRMQueryString.requestString(request,"schJthTahun");
        String typeSearch = FRMQueryString.requestString(request,"typeSearch");
        String order ="";
        
        //format decimal
        String format = PstSystemProperty.getValueByName("FORMAT_RUPAIAH");
        DecimalFormat rupiah = new DecimalFormat(format);

        if (this.colOrder>=0){
            order += ""+colName+" "+dir+"";
        }
      
        String wrJthTempo = typeSearch+","+jthBulan+","+jthTahun;
        Vector listViewBelumBayar = PstViewBelumBayar.listDendaBadanRek(start, amount,whereClause,order,wrJthTempo);
        
        for (int i =0 ; i<=listViewBelumBayar.size()-1;i++){
            HashMap<String,String> data = (HashMap) listViewBelumBayar.get(i);
            JSONArray ja = new JSONArray();
            ja.put(data.get("NPWPD"));
            ja.put(data.get("NAMABADAN"));
            ja.put(data.get("KETETAPAN"));
            ja.put("Rp."+rupiah.format(Double.valueOf(""+data.get("POTENSI"))));
            ja.put("Rp."+rupiah.format(Double.valueOf(""+data.get("REALISASI"))));
            ja.put("Rp."+rupiah.format(Double.valueOf(""+data.get("PIUTANG"))));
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
    
    //table laporan piutang
    public JSONObject listDendaRekDetail (HttpServletRequest request, HttpServletResponse response,String user){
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
        String typeBayar = FRMQueryString.requestString(request,"schJenisPembayaraan");
        String jthBulan = FRMQueryString.requestString(request,"schJthBulan");
        String jthTahun = FRMQueryString.requestString(request,"schJthTahun");
        String searchRangeThAwal = FRMQueryString.requestString(request,"searchRangeThAwal");
        String searchRangeThAkhir = FRMQueryString.requestString(request,"searchRangeThAkhir");
        
        String typeSearch = FRMQueryString.requestString(request,"typeSearch");
        String shortBy = FRMQueryString.requestString(request,"searchpiutang");
        
        String[] cols = {   
                            "NPWPD",
                            "KODE_ID_ESPTPD",
                            "TGL_INPUT",
                            "NAMA_BADAN",
                            "USAHA",
                            "JENIS_KETETAPAN_NAME",
                            "MASA_PAJAK",
                            "TAHUN_PAJAK",
                            "POTENSI",
                            "REALISASI",
                            "PIUTANG"
                        };
      
        int amount = 10;
        int start = 0;
        int col = 0;
        String dir = "asc";
        String order = "";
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
                whereClause += " AND rekmain."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_REG_DATE]+" BETWEEN '"+tglawal+"' AND '"+tglakhir+" 23:59:59' "; 
            }                 
        }else{
            whereClause +=" AND (tgh."+PstESPTPD.fieldNames[PstESPTPD.FLD_NPWPD]+" like '%"+this.searchTerm+"%'";
            whereClause +=" or `tgh`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_ID_ESPTPD]+"` like '%"+this.searchTerm+"%'";
            whereClause +=" or `tgh`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_TGL_INPUT]+"` like '%"+this.searchTerm+"%'";
            whereClause +=" or  bdn.`"+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NAMA_BADAN]+"` like '%"+this.searchTerm+"%'";
            whereClause +=" or  ush.`"+PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_NAMA]+"` like '%"+this.searchTerm+"%'";
            whereClause +=" or ketetap."+PstViewJenisKetetapan.fieldNames[PstViewJenisKetetapan.FLD_JENIS_KETETAPAN]+" like '%"+this.searchTerm+"%'";
            whereClause +=" or `tgh`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_MASA_PAJAK]+"` like '%"+this.searchTerm+"%'";
            whereClause +=" or `tgh`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_TAHUN_PAJAK]+"` like '%"+this.searchTerm+"%'";
            whereClause += ")";
            if(!tglawal.equals("0") && !tglakhir.equals("0") && typeSearch.equals("1")){
                whereClause += " And rekmain."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_REG_DATE]+" BETWEEN '"+tglawal+"' AND '"+tglakhir+" 23:59:59' "; 
            }
        }
        
//        whereClause += " AND bayar.`NO_ID` IS NULL";
        
        String WeCategory = " "+whereClause;
        WeCategory +=" And tgh."+PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_PAJAK]+"="+AppSetting.TYPE_REPORT_REKLAME;
//        if(jenisPajak != ""){
//           WeCategory +=" And tgh."+PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_PAJAK]+"="+jenisPajak;
//        }
        if(jenisDokumen != ""){
            WeCategory +=" And tgh."+PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_LAPORAN]+"="+jenisDokumen;
        }if(abtJenis != "") {
           WeCategory += " And bdn."+PstNamaBadan.fieldNames[PstNamaBadan.FLD_ABT_JENIS_ID]+"="+abtJenis;
        }if(statusRek != "" && statusRek.equals("3") && jenisPajak.equals(""+AppSetting.TYPE_REPORT_REKLAME)) {
           WeCategory += " AND rekmain."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_STATUS]+"="+statusRek+"";
        }else if(statusRek != "" && jenisPajak.equals(""+AppSetting.TYPE_REPORT_REKLAME)){
            WeCategory += " And rekmain."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_JENIS_PERMOHONAN]+"="+statusRek+"";
             WeCategory += " AND rekmain."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_STATUS]+"!=3";
        }if(jenisUsaha != ""){
            WeCategory += " And bdn."+PstNamaBadan.fieldNames[PstNamaBadan.FLD_KODE_JENIS_USAHA]+"="+jenisUsaha;
        }if(blnBulan != "" && blnTahun != "" && typeSearch.equals("2")){
            WeCategory += " And (MONTH(rekmain."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_REG_DATE]+")='"+blnBulan+"'";
            WeCategory += " And YEAR(rekmain."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_REG_DATE]+")='"+blnTahun+"')";
        }if(tahun != "" && typeSearch.equals("3")){
            WeCategory += " And YEAR(rekmain."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_REG_DATE]+")="+tahun;
        }if(searchRangeThAwal != "" && searchRangeThAkhir != "" && typeSearch.equals("5")){
            WeCategory += " And tgh."+PstESPTPD.fieldNames[PstESPTPD.FLD_TAHUN_PAJAK]+" BETWEEN '"+searchRangeThAwal+"' AND '"+searchRangeThAkhir+"' ";
        }
        WeCategory += " And rekdenda.`JUMLAH_DENDA` != 0";
        String wrJthTempo = typeSearch+","+jthBulan+","+jthTahun;
        int total = -1;
        Vector listViewBelumBayar = PstViewBelumBayar.listDendaRek(0,0, WeCategory, "",wrJthTempo);
        total =listViewBelumBayar.size();
        
        try {
            result = getDendaRekDetail(total, request,user,WeCategory);
        } catch(Exception ex){
            System.out.println(ex);
        }
       
       return result;
    }
    public JSONObject getDendaRekDetail(int total, HttpServletRequest request,String user, String whereClause) throws JSONException{
        int totalAfterFilter = total;
        JSONObject result = new JSONObject();
        JSONArray array = new JSONArray();
        String approot = request.getParameter("approot");
        String jthBulan = FRMQueryString.requestString(request,"schJthBulan");
        String jthTahun = FRMQueryString.requestString(request,"schJthTahun");
        String typeSearch = FRMQueryString.requestString(request,"typeSearch");
        String order ="";
        
        //format decimal
        String format = PstSystemProperty.getValueByName("FORMAT_RUPAIAH");
        DecimalFormat rupiah = new DecimalFormat(format);

        if (this.colOrder>=0){
            order += ""+colName+" "+dir+"";
        }
      
        String wrJthTempo = typeSearch+","+jthBulan+","+jthTahun;
        Vector listViewBelumBayar = PstViewBelumBayar.listDendaRek(start, amount,whereClause,order,wrJthTempo);
        
        for (int i =0 ; i<=listViewBelumBayar.size()-1;i++){
            HashMap<String,String> data = (HashMap) listViewBelumBayar.get(i);
            JSONArray ja = new JSONArray();
            ja.put(data.get("NPWPD"));
            ja.put(data.get("KDDENDA"));
            ja.put(data.get("TGLINPUT"));
            ja.put(data.get("NAMABADAN"));
            ja.put(data.get("USAHA"));
            ja.put(data.get("KETETAPAN"));
            ja.put(""+indoMonth[Integer.parseInt(data.get("MASSA"))-1]);
            ja.put(data.get("TAHUN"));
            ja.put("Rp."+rupiah.format(Double.valueOf(""+data.get("POTENSI"))));
            ja.put("Rp."+rupiah.format(Double.valueOf(""+data.get("REALISASI"))));
            ja.put("Rp."+rupiah.format(Double.valueOf(""+data.get("PIUTANG"))));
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
    
    //table laporan denda
    public JSONObject listViewLaporanDenda (HttpServletRequest request, HttpServletResponse response,String user,String date_fd){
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
        String typeBayar = FRMQueryString.requestString(request,"schJenisPembayaraan");
        String jthBulan = FRMQueryString.requestString(request,"schJthBulan");
        String jthTahun = FRMQueryString.requestString(request,"schJthTahun");
        
        String typeSearch = FRMQueryString.requestString(request,"typeSearch");
        String shortBy = FRMQueryString.requestString(request,"searchpiutang");
       
        String[] cols = {"view_all_simpatda.NPWPD", 
                        "view_all_simpatda.NAMA", 
                        "view_all_simpatda.NAMA_USAHA", 
                        "view_all_simpatda.POTENSI", 
                        "view_all_simpatda.REALISASI",
                        "view_all_simpatda.PIUTANG"};
      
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
        
        String whereClause ="";
        if(user.equals("0")){
            if (this.searchTerm == null){
                if(!tglawal.equals("0") && !tglakhir.equals("0") && typeSearch.equals("1")){
                    whereClause += " And `TGL_INPUT` BETWEEN '"+tglawal+"' AND '"+tglakhir+" 23:59:59' "; 
                }           
            }else{
                if(!this.searchTerm.equals("")){
                    whereClause += " AND ( ";
                    whereClause += " view_all_simpatda.NPWPD like '%"+this.searchTerm+"%'";
                    whereClause += "OR `view_all_simpatda`.`NAMA` like '%"+this.searchTerm+"%'";
                    whereClause += "OR `tbu`.`nama` like '%"+this.searchTerm+"%'";
                    whereClause += ") ";
                }
                if(!tglawal.equals("0") && !tglakhir.equals("0") && typeSearch.equals("1")){
                    whereClause += " And `TGL_INPUT` BETWEEN '"+tglawal+"' AND '"+tglakhir+" 23:59:59' "; 
                } 
            }
        }
        
        String WeCategory = " "+whereClause;
        if(jenisPajak != ""){
           WeCategory +=" And `view_all_simpatda`.`TYPE_PAJAK` ="+jenisPajak;
        }if(jenisDokumen != ""){
            WeCategory +=" And view_all_simpatda.TYPE_LAPORAN ="+jenisDokumen;
        }if(abtJenis != "") {
           WeCategory += " And view_all_simpatda.ABT_JENIS ="+abtJenis;
        }if(jenisUsaha != ""){
            WeCategory += " And view_all_simpatda.KODE_PAJAK ="+jenisUsaha;
        }if(blnBulan != "" && blnTahun != "" && typeSearch.equals("2")){
            WeCategory += " And ( view_all_simpatda.MASA_PAJAK ='"+blnBulan+"'";
            WeCategory += " And view_all_simpatda.TAHUN_PAJAK ='"+blnTahun+"')";
        }if(tahun != "" && typeSearch.equals("3")){
            WeCategory += " And view_all_simpatda.TAHUN_PAJAK = "+tahun;
        }
        
        //group by
        String order = "";
        order = "GROUP BY `view_all_simpatda`.`BADAN_ID`";    
        
        int total = -1;
        List <JSONObject> listPelaporan = PstViewPembayaran.getAllPajakTagihanDenda(0, 0, WeCategory, order, "");
        total =listPelaporan.size();
        
        try {
            result = getDataViewLaporanDenda(total, request,user,WeCategory,order,sdir);
        } catch(Exception ex){
            System.out.println(ex);
        }
       
       return result;
    }
    public JSONObject getDataViewLaporanDenda(int total, HttpServletRequest request,String user, String whereClause, String order, String sdir) throws JSONException{
        int totalAfterFilter = total;
        JSONObject result = new JSONObject();
        JSONArray array = new JSONArray();
        
        //format decimal
        String format = PstSystemProperty.getValueByName("FORMAT_RUPAIAH");
        DecimalFormat rupiah = new DecimalFormat(format);
        
        String order2 = "";
        if (this.colOrder>=0){
            order2 += " ORDER BY  "+colName+" "+dir+"";
        }
        
        List <JSONObject> listPelaporan = PstViewPembayaran.getAllPajakTagihanDenda(start, amount, whereClause, order, order2);
        for (int i =0 ; i<=listPelaporan.size()-1;i++){
            JSONArray ja = new JSONArray();
            JSONObject dataPelaporan = (JSONObject) listPelaporan.get(i);
            
            ja.put(dataPelaporan.get("npwpd"));
            ja.put(dataPelaporan.get("nama"));
            ja.put(dataPelaporan.get("namajnsusaha"));
            ja.put("Rp."+rupiah.format(Double.valueOf(""+dataPelaporan.get("potensi"))));
            ja.put("Rp. "+rupiah.format(Double.valueOf(""+dataPelaporan.get("realisasi"))));//decimalFormat.format(Integer.valueOf(viewDenda.getTagihan_pajak())));
            ja.put("Rp. "+rupiah.format(Double.valueOf(""+dataPelaporan.get("piutang"))));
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
    
    //table laporan denda jsn usaha
    public JSONObject listViewDendaJns (HttpServletRequest request, HttpServletResponse response,String user){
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
        String typeBayar = FRMQueryString.requestString(request,"schJenisPembayaraan");
        String jthBulan = FRMQueryString.requestString(request,"schJthBulan");
        String jthTahun = FRMQueryString.requestString(request,"schJthTahun");
        
        String typeSearch = FRMQueryString.requestString(request,"typeSearch");
        String shortBy = FRMQueryString.requestString(request,"searchpiutang");
       
        String[] cols = {"view_all_simpatda.NAMA_JNS_USAHA", 
                        "view_all_simpatda.POTENSI", 
                        "view_all_simpatda.REALISASI",
                        "view_all_simpatda.PIUTANG"};
      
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
        
        String whereClause = "";
        
        whereClause = "";
        if (this.searchTerm == null){
            if(!tglawal.equals("0") && !tglakhir.equals("0") && typeSearch.equals("1")){
                whereClause += " And `TGL_INPUT` BETWEEN '"+tglawal+"' AND '"+tglakhir+" 23:59:59' "; 
            }                  
        }else{
            whereClause +=" AND (";
            whereClause +=" `tbu`.`nama` like '%"+this.searchTerm+"%'";
            whereClause += ")";
            if(!tglawal.equals("0") && !tglakhir.equals("0") && typeSearch.equals("1")){
                whereClause += " And `TGL_INPUT` BETWEEN '"+tglawal+"' AND '"+tglakhir+" 23:59:59' "; 
            }
        }
        String WeCategory = " "+whereClause;
        if(jenisPajak != ""){
           WeCategory +=" And `view_all_simpatda`.`TYPE_PAJAK` ="+jenisPajak;
        }if(jenisDokumen != ""){
            WeCategory +=" And view_all_simpatda.TYPE_LAPORAN ="+jenisDokumen;
        }if(abtJenis != "") {
           WeCategory += " And view_all_simpatda.ABT_JENIS ="+abtJenis;
        }if(jenisUsaha != ""){
            WeCategory += " And view_all_simpatda.KODE_PAJAK ="+jenisUsaha;
        }if(blnBulan != "" && blnTahun != "" && typeSearch.equals("2")){
            WeCategory += " And ( view_all_simpatda.MASA_PAJAK ='"+blnBulan+"'";
            WeCategory += " And view_all_simpatda.TAHUN_PAJAK ='"+blnTahun+"')";
        }if(tahun != "" && typeSearch.equals("3")){
            WeCategory += " And view_all_simpatda.TAHUN_PAJAK = "+tahun;
        }
        
        //group by
        String order = "";
        order = "GROUP BY `view_all_simpatda`.`KODE_PAJAK`";
        
        int total = -1;
        List <JSONObject> listPelaporan = PstViewPembayaran.getAllPajakTagihanDenda(0, 0, WeCategory, order, "");
        total =listPelaporan.size();
        
        try {
            result = getDataViewDendaJns(total, request,user,WeCategory,order,sdir);
        } catch(Exception ex){
            System.out.println(ex);
        }
       
       return result;
    }
    public JSONObject getDataViewDendaJns(int total, HttpServletRequest request,String user,String whereClause, String order,String sdir) throws JSONException{
        int totalAfterFilter = total;
        JSONObject result = new JSONObject();
        JSONArray array = new JSONArray();
        
        //format decimal
        String format = PstSystemProperty.getValueByName("FORMAT_RUPAIAH");
        DecimalFormat rupiah = new DecimalFormat(format);

        String order2 = "";
        if (this.colOrder>=0){
            order2 += " ORDER BY  "+colName+" "+dir+"";
        }
        
        List <JSONObject> listPelaporan = PstViewPembayaran.getAllPajakTagihanDenda(start, amount, whereClause, order, order2);
        for (int i =0 ; i<=listPelaporan.size()-1;i++){
            JSONArray ja = new JSONArray();
            JSONObject dataPelaporan = (JSONObject) listPelaporan.get(i);
            
            ja.put(dataPelaporan.get("namajnsusaha"));
            ja.put("Rp."+rupiah.format(Double.valueOf(""+dataPelaporan.get("potensi"))));
            ja.put("Rp. "+rupiah.format(Double.valueOf(""+dataPelaporan.get("realisasi"))));//decimalFormat.format(Integer.valueOf(viewDenda.getTagihan_pajak())));
            ja.put("Rp. "+rupiah.format(Double.valueOf(""+dataPelaporan.get("piutang"))));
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
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
                int iCommand = Integer.parseInt(request.getParameter("command"));
        if (iCommand==Command.LOAD){
            int table = Integer.parseInt(request.getParameter("table"));
            if (table==3){
                JSONObject result = new JSONObject();
                String user = request.getParameter("user");
                
                result = listDendaAbtDetail(request, response,user);
                response.setContentType("application/json");
                response.setHeader("Cache-Control", "no-store");
                PrintWriter out = response.getWriter();
                out.print(result);
            }else if (table==4){
                JSONObject result = new JSONObject();
                String user = request.getParameter("user");
                
                result = listDendaAbtBadan(request, response,user);
                response.setContentType("application/json");
                response.setHeader("Cache-Control", "no-store");
                PrintWriter out = response.getWriter();
                out.print(result);
            }else if (table==5){
                JSONObject result = new JSONObject();
                String user = request.getParameter("user");
                
                result = listDendaParkirBadan(request, response,user);
                response.setContentType("application/json");
                response.setHeader("Cache-Control", "no-store");
                PrintWriter out = response.getWriter();
                out.print(result);
            }else if (table==6){
                JSONObject result = new JSONObject();
                String user = request.getParameter("user");
                
                result = listDendaParkirDetail(request, response,user);
                response.setContentType("application/json");
                response.setHeader("Cache-Control", "no-store");
                PrintWriter out = response.getWriter();
                out.print(result);
            }else if (table==7){
                JSONObject result = new JSONObject();
                String user = request.getParameter("user");
                
                result = listDendaJalanBadan(request, response,user);
                response.setContentType("application/json");
                response.setHeader("Cache-Control", "no-store");
                PrintWriter out = response.getWriter();
                out.print(result);
            }else if (table==8){
                JSONObject result = new JSONObject();
                String user = request.getParameter("user");
                
                result = listDendaJalanDetail(request, response,user);
                response.setContentType("application/json");
                response.setHeader("Cache-Control", "no-store");
                PrintWriter out = response.getWriter();
                out.print(result);
            }else if (table==9){
                JSONObject result = new JSONObject();
                String user = request.getParameter("user");
                
                result = listDendaRekBadan(request, response,user);
                response.setContentType("application/json");
                response.setHeader("Cache-Control", "no-store");
                PrintWriter out = response.getWriter();
                out.print(result);
            }else if (table==10){
                JSONObject result = new JSONObject();
                String user = request.getParameter("user");
                
                result = listDendaRekDetail(request, response,user);
                response.setContentType("application/json");
                response.setHeader("Cache-Control", "no-store");
                PrintWriter out = response.getWriter();
                out.print(result);
            }else if (table==12){
                //load history
                JSONObject result = new JSONObject();
                String user = request.getParameter("user");
                
                result = listViewDendaJns(request, response,user);
                response.setContentType("application/json");
                response.setHeader("Cache-Control", "no-store");
                PrintWriter out = response.getWriter();
                out.print(result);
            }else if (table==13){
                JSONObject result = new JSONObject();
                String user = request.getParameter("user");
                
                result = listDendaPhrBadan(request, response,user);
                response.setContentType("application/json");
                response.setHeader("Cache-Control", "no-store");
                PrintWriter out = response.getWriter();
                out.print(result);
            }else if (table==14){
                JSONObject result = new JSONObject();
                String user = request.getParameter("user");
                
                result = listDendaPhrDetail(request, response,user);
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
