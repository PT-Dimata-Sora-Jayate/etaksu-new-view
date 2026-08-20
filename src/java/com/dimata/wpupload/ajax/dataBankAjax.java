/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.dimata.wpupload.ajax;

import com.dimata.common.entity.system.PstSystemProperty;
import com.dimata.dtaxintegration.entity.payment.PaymentPhrforOpenPhr;
import com.dimata.dtaxintegration.entity.payment.PstPaymentPhrforOpenPhr;
import com.dimata.gui.jsp.ControlCombo;
import com.dimata.qdep.db.DBException;
import com.dimata.qdep.form.FRMQueryString;
import com.dimata.util.Command;
import com.dimata.webclient.AppSetting;
import com.dimata.wpupload.entity.angsuran.PstMappingAngsuran;
import com.dimata.wpupload.entity.esptpd.ESPTPD;
import com.dimata.wpupload.entity.esptpd.PstESPTPD;
import com.dimata.wpupload.entity.esptpd.PstReklameSkpdMain;
import com.dimata.wpupload.entity.esptpd.ReklameSkpdMain;
import com.dimata.wpupload.entity.reklame.PstReklamepermohonan;
import com.dimata.wpupload.entity.reklame.Reklamepermohonan;
import com.dimata.wpupload.entity.wpnamabadan.NamaBadan;
import com.dimata.wpupload.entity.wpnamabadan.PstJenisUsaha;
import com.dimata.wpupload.entity.wpnamabadan.PstNamaBadan;
import com.dimata.wpupload.entity.wpnamabadan.PstSubjenisusaha;
import com.dimata.wpupload.entity.wpnamabadan.Subjenisusaha;
import java.io.IOException;
import java.io.PrintWriter;
import java.text.DecimalFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Vector;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.json.JSONArray;
import org.json.JSONObject;

/**
 *
 * @author Asus
 */
public class dataBankAjax extends HttpServlet {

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
        PrintWriter out = response.getWriter();
        int iCommand = FRMQueryString.requestCommand(request);
        
        
        if(iCommand == Command.MOD_DATA_BANK){
            String dataTahun = FRMQueryString.requestString(request,"tahun");
            String idNamaBadan = FRMQueryString.requestString(request,"idBadan");
            
            //get nama badan
            NamaBadan entNamaBadan = new NamaBadan();
            if(!idNamaBadan.equals("0")){
                try {
                    entNamaBadan = PstNamaBadan.fetchExc(Long.valueOf(idNamaBadan));
                } catch (DBException ex) {
                    Logger.getLogger(dataBankAjax.class.getName()).log(Level.SEVERE, null, ex);
                }
            }
            
            int limitYearFind = Integer.valueOf(PstSystemProperty.getValueByName("LIMIT_FIND_BY_YEAR"));
            String modDataBank = "";
            Calendar cal = Calendar.getInstance();
            cal.setTime(new Date());
            int currentYear =  cal.get(Calendar.YEAR);//Calendar.getInstance().get(Calendar.YEAR);
            Vector years_key = new Vector(1,1);
            Vector years_value = new Vector(1,1);
            for(int i=currentYear-limitYearFind;i<=currentYear;i++){
                years_key.add(""+i);
                years_value.add(""+i);
            }
            
            String displayTahun = ""+currentYear;
            if(!dataTahun.equals(""+currentYear) && !dataTahun.equals("")){
                displayTahun = dataTahun;
            }
            
            //get jenis usaha 
            Subjenisusaha entSubjenisusaha = new Subjenisusaha();
            if(!idNamaBadan.equals("0")){
                Vector jenisUsaha = PstSubjenisusaha.list(0, 0, PstJenisUsaha.fieldNames[PstJenisUsaha.FLD_NOMER]+"="+entNamaBadan.getNbJenisUsaha()+"", "");
                if(jenisUsaha.size()>0){
                    entSubjenisusaha = (Subjenisusaha) jenisUsaha.get(0);
                }
            }
            
            modDataBank =   "<div class=\"mb-12 row mt-4\">\n" +
                                "<div class=\"col-sm-2\">\n" +
                                    "NPWPD\n" +
                                "</div>\n" +
                                "<div class=\"col-sm-4\">\n" +
                                    "<input type=\"hidden\" id='jenisPajak' name='jenisPajak' class=\"span4 jenisPajak\" value='"+entNamaBadan.getNbKDJenisWP()+"'>\n" +
                                    "<input type=\"hidden\" id='dataIdBadan' name='dataIdBadan' class=\"span4\" value='"+idNamaBadan+"'>\n" +
                                    "<input type=\"text\" autocomplete=\"off\" id='dataNPWPD' name='dataNPWPD' class=\"form-control form-control-sm\" value='"+entNamaBadan.getNbNPWPD()+"'>\n"+
                                    "<div style=\"z-index: 1000;position: absolute;width: 100%;left: -5%;\">\n" +
                                        "<ul style=\"list-style:none;\" id=\"dataList\">\n" +
                                        "</ul>\n" +
                                    "</div>" +
                                "</div>\n" +
                                "<div class=\"col-sm-2\">\n" +
                                    "Jenis Usaha\n" +
                                "</div>\n" +
                                "<div class=\"col-sm-4\">\n" +
                                    "<input type=\"text\" id='' name='' class=\"form-control form-control-sm\" value='"+entSubjenisusaha.getNama()+"' readonly>"+
                                "</div>\n" +
                            "</div>";
            modDataBank +=   "<div class=\"mb-12 row mt-4\">\n" +
                                "<div class=\"col-sm-2\">\n" +
                                    "Nama Usaha\n" +
                                "</div>\n" +
                                "<div class=\"col-sm-4\">\n" +
                                    "<input type=\"text\" id='' name='' class=\"form-control form-control-sm\" value='"+entNamaBadan.getNbNamaBadan()+"' readonly>\n" +
                                "</div>\n" +
                                "<div class=\"col-sm-2\">\n" +
                                    "Nama Pemilik\n" +
                                "</div>\n" +
                                "<div class=\"col-sm-4\">\n" +
                                    "<input type=\"text\" id='' name='' class=\"form-control form-control-sm\" value='"+entNamaBadan.getNbNama()+"' readonly>\n" +
                                "</div>\n" +
                            "</div>";
            modDataBank +=   "<div class=\"mb-12 row mt-4\">\n" +
                                "<div class=\"col-sm-2\">\n" +
                                    "Alamat\n" +
                                "</div>\n" +
                                "<div class=\"col-sm-4\">\n" +
                                    "<input type=\"text\" id='' name='' class=\"form-control form-control-sm\" value='"+entNamaBadan.getNbAlamatUsaha()+"' readonly>\n" +
                                "</div>\n" +
                                "<div class=\"col-sm-2\">\n" +
                                    "Tahun\n" +
                                "</div>\n" +
                                "<div class=\"col-sm-4\">\n" +
                                    ControlCombo.drawBootsratap("dataTahun", null, displayTahun, years_key, years_value, "required='required'", "form-control form-control-sm period")+    
                                "</div>\n" +
                            "</div>";
            response.getWriter().print(modDataBank);
        }else if(iCommand == 8012){ //data bank untuk reklame
            String dataTahun = FRMQueryString.requestString(request,"tahun");
            String idNamaBadan = FRMQueryString.requestString(request,"idBadan");
            
            //get nama badan
            NamaBadan entNamaBadan = new NamaBadan();
            if(!idNamaBadan.equals("0")){
                try {
                    entNamaBadan = PstNamaBadan.fetchExc(Long.valueOf(idNamaBadan));
                } catch (DBException ex) {
                    Logger.getLogger(dataBankAjax.class.getName()).log(Level.SEVERE, null, ex);
                }
            }
            
            int limitYearFind = Integer.valueOf(PstSystemProperty.getValueByName("LIMIT_FIND_BY_YEAR"));
            String modDataBank = "";
            Calendar cal = Calendar.getInstance();
            cal.setTime(new Date());
            int currentYear =  cal.get(Calendar.YEAR);//Calendar.getInstance().get(Calendar.YEAR);
            Vector years_key = new Vector(1,1);
            Vector years_value = new Vector(1,1);
            years_key.add("0");
            years_value.add("Semua");
            for(int i=currentYear-limitYearFind;i<=currentYear;i++){
                years_key.add(""+i);
                years_value.add(""+i);
            }
            
            String displayTahun = ""+currentYear;
            if(!dataTahun.equals(""+currentYear) && !dataTahun.equals("")){
                displayTahun = dataTahun;
            }
            
            //get jenis usaha 
            Subjenisusaha entSubjenisusaha = new Subjenisusaha();
            if(!idNamaBadan.equals("0")){
                Vector jenisUsaha = PstSubjenisusaha.list(0, 0, PstJenisUsaha.fieldNames[PstJenisUsaha.FLD_NOMER]+"="+entNamaBadan.getNbJenisUsaha()+"", "");
                if(jenisUsaha.size()>0){
                    entSubjenisusaha = (Subjenisusaha) jenisUsaha.get(0);
                }
            }
            
            modDataBank =   "<div class=\"mb-12 row mt-4\">\n" +
                                "<div class=\"col-sm-2\">\n" +
                                    "Nama Badan\n" +
                                "</div>\n" +
                                "<div class=\"col-sm-4\">\n" +
                                    "<input type=\"hidden\" id='jenisPajak' name='jenisPajak' class=\"span4 jenisPajak\" value='"+entNamaBadan.getNbKDJenisWP()+"'>\n" +
                                    "<input type=\"hidden\" id='dataIdBadan' name='dataIdBadan' class=\"span4\" value='"+idNamaBadan+"'>\n" +
                                    "<input type=\"text\" autocomplete=\"off\" id='dataNPWPD' name='dataNPWPD' class=\"form-control form-control-sm\" value='"+entNamaBadan.getNbNPWPD()+"'>\n"+
                                    "<div style=\"z-index: 1000;position: absolute;width: 100%;left: -5%;\">\n" +
                                        "<ul style=\"list-style:none;\" id=\"dataList\">\n" +
                                        "</ul>\n" +
                                    "</div>" +
                                "</div>\n" +
                                "<div class=\"col-sm-2\">\n" +
                                    "Jenis Usaha\n" +
                                "</div>\n" +
                                "<div class=\"col-sm-4\">\n" +
                                    "<input type=\"text\" id='' name='' class=\"form-control form-control-sm\" value='"+entSubjenisusaha.getNama()+"' readonly>"+
                                "</div>\n" +
                            "</div>";
            modDataBank +=   "<div class=\"mb-12 row mt-4\">\n" +
                                "<div class=\"col-sm-2\">\n" +
                                    "Nama Usaha\n" +
                                "</div>\n" +
                                "<div class=\"col-sm-4\">\n" +
                                    "<input type=\"text\" id='' name='' class=\"form-control form-control-sm\" value='"+entNamaBadan.getNbNamaBadan()+"' readonly>\n" +
                                "</div>\n" +
                                "<div class=\"col-sm-2\">\n" +
                                    "Nama Pemilik\n" +
                                "</div>\n" +
                                "<div class=\"col-sm-4\">\n" +
                                    "<input type=\"text\" id='' name='' class=\"form-control form-control-sm\" value='"+entNamaBadan.getNbNama()+"' readonly>\n" +
                                "</div>\n" +
                            "</div>";
            modDataBank +=   "<div class=\"mb-12 row mt-4\">\n" +
                                "<div class=\"col-sm-2\">\n" +
                                    "Alamat\n" +
                                "</div>\n" +
                                "<div class=\"col-sm-4\">\n" +
                                    "<input type=\"text\" id='' name='' class=\"form-control form-control-sm\" value='"+entNamaBadan.getNbAlamatUsaha()+"' readonly>\n" +
                                "</div>\n" +
                                "<div class=\"col-sm-2\">\n" +
                                    "Tahun\n" +
                                "</div>\n" +
                                "<div class=\"col-sm-4\">\n" +
                                    ControlCombo.drawBootsratap("dataTahun", null, displayTahun, years_key, years_value, "required='required'", "form-control form-control-sm period")+    
                                "</div>\n" +
                            "</div>";
            modDataBank +=   "<div class=\"mb-12 row\">\n" +
                                "<div class=\"col-sm-2\">\n" +
                                    "NO. Wajib Pajak\n" +
                                "</div>\n" +
                                "<div class=\"col-sm-4\">\n" +
                                    "<input type=\"text\" id='nowprek' name='nowprek' class=\"form-control form-control-sm\">\n" +
                                    "<div style=\"z-index: 1000;position: absolute;width: 100%;left: -5%;\">\n" +
                                        "<ul style=\"list-style:none;\" id=\"dataListNowp\">\n" +
                                        "</ul>\n" +
                                    "</div>" +
                                "</div>\n" +
                            "</div>";
            response.getWriter().print(modDataBank);
        }
        
        //auto payment
        if(iCommand == Command.AUTO_COMPLETE){
            String dataDwPayMent = "";
            String dataSearch = FRMQueryString.requestString(request,"dataSerarch");
            String wrNamaBAdan = "(`"+PstNamaBadan.TBL_NAMABADAN+"`.`"+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NPWPD]+"` LIKE '%"+dataSearch+"%' "
                                    + "OR `"+PstNamaBadan.TBL_NAMABADAN+"`.`"+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NAMA_BADAN]+"` LIKE '%"+dataSearch+"%') \n" +
                                    "AND `"+PstNamaBadan.TBL_NAMABADAN+"`.`"+PstNamaBadan.fieldNames[PstNamaBadan.FLD_PARENT_ID]+"` != 0";
            Vector namaBAdan = PstNamaBadan.list(0, 5, wrNamaBAdan, "");
            if(namaBAdan.size()>0){
                for (int i = 0; i < namaBAdan.size(); i++) {
                    NamaBadan entNamaBadan = (NamaBadan) namaBAdan.get(i);
                    dataDwPayMent +="<li><center><button type='button' id='getDataPaymnet' data-jnspajak='"+entNamaBadan.getNbKDJenisWP()+"' data-npwpd='"+entNamaBadan.getNbNPWPD()+"' value='"+entNamaBadan.getOID()+"'>"+entNamaBadan.getNbNPWPD()+"  |  "+entNamaBadan.getNbNamaBadan()+"</button></center></li>";
                }
            }else{
                dataDwPayMent +="<li><center>Data Tidak Di Temukan</center></li>";
            }
            out.print(dataDwPayMent);
        }else if(iCommand == 8013){//nama wp reklame
            String dataDwPayMent = "";
            String dataSearch = FRMQueryString.requestString(request,"dataSerarch");
            try {
                
            String wrNamaBAdan = "(`nmbadan`.`"+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NPWPD]+"` LIKE '%"+dataSearch+"%' "+
                                    "OR main.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_NOMER_PAJAK]+"` LIKE '%"+dataSearch+"%' \n"+
                                    "OR `nmbadan`.`"+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NAMA_BADAN]+"` LIKE '%"+dataSearch+"%') \n" +
                                    "AND `nmbadan`.`"+PstNamaBadan.fieldNames[PstNamaBadan.FLD_PARENT_ID]+"` != 0";
                    wrNamaBAdan += "  AND `nmbadan`.`"+PstNamaBadan.fieldNames[PstNamaBadan.FLD_KODE_JENIS_WP]+"` = "+AppSetting.TYPE_REPORT_REKLAME;
                    wrNamaBAdan += " GROUP BY NPWPD ";
            JSONObject data = PstNamaBadan.findDataBankRek(0, 5, wrNamaBAdan, "");
            JSONArray array = data.getJSONArray("Data");
            
            if(array.length()>0){
                for(int i = 0 ; i < array.length() ; i++){
                    JSONObject dataParsing = (JSONObject) array.get(i);
                    dataDwPayMent +="<li><center><button type='button' id='getDataPaymnet' data-jnspajak='"+dataParsing.get("KDJENISWP")+"' data-npwpd='"+dataParsing.get("NPWPD")+"' value='"+dataParsing.get("BADANID")+"'>"+dataParsing.get("NPWPD")+"  |  "+dataParsing.get("NAMABADAN")+"</button></center></li>";
                }
            }else{
                dataDwPayMent +="<li><center>Data Tidak Di Temukan</center></li>";
            }
            } catch (Exception e) {
                dataDwPayMent = e.getMessage();
            }
            out.print(dataDwPayMent);
        }else if(iCommand == 8014){//nomer pajak reklame
            String dataDwPayMent = "";
            String dataTahun = FRMQueryString.requestString(request,"tahun");
            String idNamaBadan = FRMQueryString.requestString(request,"idBadan");
            String nowprek = FRMQueryString.requestString(request,"nowprek");
            
            try {
                
            String wrNamaBAdan = "  `"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_BADAN_ID]+"` = "+idNamaBadan+"\n";
            if(!dataTahun.equals("0")){
                wrNamaBAdan +=" AND YEAR(`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_TANGGAL_MULAI_IJIN]+"`) = "+dataTahun;
            }
                wrNamaBAdan +=" AND `"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_NOMER_PAJAK]+"` like '%"+nowprek+"%'";
                wrNamaBAdan += " GROUP BY `"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_NOMER_PAJAK]+"` ";
            Vector data = PstReklameSkpdMain.list(0, 6, wrNamaBAdan, PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_NOMER_PAJAK]+" ASC");
            if(data.size()>0){
                dataDwPayMent +="<li><center><button type='button' id='getDataWp' value=''>Tampil Semua</button></center></li>";
                for(int i = 0 ; i < data.size() ; i++){
                    ReklameSkpdMain entMain = (ReklameSkpdMain) data.get(i);
                    dataDwPayMent +="<li><center><button type='button' id='getDataWp' value='"+entMain.getNomer_pajak()+"'>"+entMain.getNomer_pajak()+"</button></center></li>";
                }
            }else{
                dataDwPayMent +="<li><button type='button' id='getDataWp' value=''><center>Data Tidak Di Temukan</center></button></li>";
            }
            } catch (Exception e) {
                dataDwPayMent = e.getMessage();
            }
            out.print(dataDwPayMent);
        }
        
        //show data bank  
        if(iCommand == Command.TB_DATA_BANK){
            String idNamaBadan = FRMQueryString.requestString(request,"idNamaBadan");
            String tahunPajak = FRMQueryString.requestString(request,"tahunPajak");
            String jenisPajak = FRMQueryString.requestString(request,"jenisPajak");
            
            String patterns = "###,###.###";
            DecimalFormat rupiah = new DecimalFormat(patterns);
            
            String tbDataBank = "";
            
            tbDataBank +="<table class=\"example table table-striped table-bordered table-hover display\" width=\"100%\">\n" +
"                                            <thead>\n" +
"                                                <tr>\n" +
"                                                    <th>NO</th>\n" +
"                                                    <th>BULAN</th>\n" +
"                                                    <th>TGL LAPOR</th>\n";
            if(jenisPajak.equals(""+AppSetting.TYPE_REPORT_ABT)){
                tbDataBank +="                       <th>VOLUME</th>\n";
            }
            tbDataBank +="                           <th>PAJAK</th>\n" +
"                                                    <th>TGL BAYAR</th>\n" +
"                                                    <th>JUMLAH BAYAR</th>\n" +
"                                                    <th>SISA</th>\n" +
"                                                </tr>\n" +
"                                            </thead>\n" +
"                                            <tbody>\n";
            for (int i =1 ; i<=12;i++){
                //manage bulan
                String bulan = "";
                if(i<10){
                    bulan = "0"+i;
                }else{
                    bulan = ""+i;
                }
                
//              get tagihan
                ESPTPD entEsptpd = new ESPTPD();
                String wrTagigan = PstESPTPD.fieldNames[PstESPTPD.FLD_ID_NAMA_BADAN]+"= "+idNamaBadan+""
                        + " AND "+PstESPTPD.fieldNames[PstESPTPD.FLD_MASA_PAJAK]+"='"+bulan+"' "
                        + " AND "+PstESPTPD.fieldNames[PstESPTPD.FLD_STATUS_DOC]+" != 3"
                        + " AND "+PstESPTPD.fieldNames[PstESPTPD.FLD_TAHUN_PAJAK]+"='"+tahunPajak+"'";
                Vector dataTagihan = PstESPTPD.list(0, 0, wrTagigan, "");
                if(dataTagihan.size()>0){
                    entEsptpd = (ESPTPD) dataTagihan.get(0);
                }
                //cegah tanggal lapor null
                String tglInput = ""+entEsptpd.getETglInput();
                if(tglInput.equals("null")){
                    tglInput = "";
                }else{
                    tglInput = ""+entEsptpd.getETglInput();
                }
                //get tagihan sudah bayar
                PaymentPhrforOpenPhr entPaymentPhrforOpenPhr = new PaymentPhrforOpenPhr();
                String wrTagihanSdhBAyar = ""+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_NOID]+"="+entEsptpd.geteOid();
                Vector dataSdhBayar = PstPaymentPhrforOpenPhr.list(0, 0, wrTagihanSdhBAyar, "");
                String tglBayar = "";
                
                //hitung sisa
                double sisaTagihan = entEsptpd.getEHarusBayar();
                double bayar = 0;
                
                if(dataSdhBayar.size()>0){
                    entPaymentPhrforOpenPhr = (PaymentPhrforOpenPhr) dataSdhBayar.get(0);
                    
                    //cegah tanggal bayar null
                    if(tglBayar.equals("null")){
                        tglBayar = "";
                    }else{
                        tglBayar = ""+entPaymentPhrforOpenPhr.getTglTransaksi();
                    }
                    sisaTagihan -= entPaymentPhrforOpenPhr.getTagihan();
                    bayar = entPaymentPhrforOpenPhr.getTagihan();
                }else{
                    String wrAngsuran = ""+PstMappingAngsuran.fieldNames[PstMappingAngsuran.FLD_ID_PARENT]+"="+entEsptpd.geteOid();
                    try {
                        JSONArray list = PstMappingAngsuran.angSdhbayar(0, 0, wrAngsuran, "");
                        if(list.length()>0){
                            for (int j = 0; j < list.length(); j++) {
                                JSONObject data = (JSONObject)  list.get(j);
                                sisaTagihan -= Double.valueOf(""+data.getString("JMLHBAYAR"));
                                bayar +=  Double.valueOf(""+data.getString("JMLHBAYAR"));
                                if(j == list.length()-1){
                                    tglBayar +=""+data.getString("TGLBAYAR");
                                }else{
                                    tglBayar +=""+data.getString("TGLBAYAR")+",";
                                }
                            }
                        }
                    } catch (Exception e) {
                    }
                }
                
tbDataBank +="                                  <tr>\n" +
"                                                    <td>"+i+"</td>\n" +
"                                                    <td>"+indoMonth[i]+"</td>\n" +
"                                                    <td><center>"+tglInput+"</center></td>\n";
                if(jenisPajak.equals(""+AppSetting.TYPE_REPORT_ABT)){
                    tbDataBank +="                   <th>"+entEsptpd.getEJumlahOmzet()+"</th>\n";
                }
tbDataBank +="                                       <td><div style=\"float: right\">"+rupiah.format(entEsptpd.getEHarusBayar())+"</div></td>\n" +
"                                                    <td><center>"+tglBayar+"</center></td>\n" +
"                                                    <td><div style=\"float: right\">"+rupiah.format(bayar)+"</div></td>\n" +
"                                                    <td><div style=\"float: right\">"+rupiah.format(sisaTagihan)+"</div></td>\n" +
"                                                </tr>\n";
            }
tbDataBank +="                                            </tbody>\n" +
"                                        </table>";
           
            out.print(tbDataBank);
        }else if(iCommand == Command.TB_DATA_BANK_REKAME){
            String idNamaBadan = FRMQueryString.requestString(request,"idNamaBadan");
            String tahunPajak = FRMQueryString.requestString(request,"tahunPajak");
            String jenisPajak = FRMQueryString.requestString(request,"jenisPajak");
            int noWp = FRMQueryString.requestInt(request,"noWp");
            
            String patterns = "###,###.###";
            DecimalFormat rupiah = new DecimalFormat(patterns);
            String tbDataBank = "";
            
            try {
                String wrClause = " BADAN_ID = "+idNamaBadan;
                if(noWp!=0){
                    wrClause += " AND NOMER_PAJAK = "+noWp;
                }
                if(!tahunPajak.equals("0")){
                    wrClause += " AND YEAR(TANGGAL_MULAI_IJIN) = "+tahunPajak;
                }
                JSONObject data = PstESPTPD.getDataBankRek(0, 0, wrClause, " NOMER_PAJAK,TANGGAL_MULAI_IJIN ASC ");

                tbDataBank +=""+
                            "<table class=\"table table-bordered\" style=\"font-size:  14px\" id=\"tabledatalist\" width=\"100%\" cellspacing=\"0\">\n" +
                                "<thead>\n" +
                                    "<tr>\n" +
                                        "<td>No</td>\n" +
                                        "<td>Jenis Laporan</td>\n" +
                                        "<td>No.Wp</td>\n" +
                                        "<td>Status</td>\n" +
                                        "<td>Awal Masa Pajak</td>\n" +
                                        "<td>Akhir Masa Pajak</td>\n" +
                                        "<td>Pajak</td>\n" +
                                        "<td>Denda</td>\n" +
                                        "<td>Jbb</td>\n" +
                                    "</tr>\n";
                int no = 1;
                JSONArray dataArry = (JSONArray) data.getJSONArray("data");
                if(dataArry.length() >0 ){
                    for (int i = 0; i < dataArry.length(); i++) {
                        JSONObject list = (JSONObject) dataArry.get(i);
                        String Status = "";
                        String dtStatus = ""+list.getString("STATUS");
                        if(dtStatus.equals("3")){
                            Status = "TURUN";
                        }else{
                            String wrcalusePermo = " "+PstReklamepermohonan.fieldNames[PstReklamepermohonan.FLD_ID_PERMOHONAN]+"="+list.getString("JNSPERMO");
                            Vector jsnPemo = PstReklamepermohonan.list(0, 0, wrcalusePermo, "");
                            if(jsnPemo.size()>0){
                                for (int j = 0; j < jsnPemo.size(); j++) {
                                    Reklamepermohonan entReklamepermohonan = (Reklamepermohonan) jsnPemo.get(j);
                                    Status = entReklamepermohonan.getJenis_permohonan();
                                }
                            }
                        }
                        
                        //get jenis ketetapan
                        String wrGetKetetap = "";
                        String nameKete = "";
                        JSONObject dataKetetap = PstESPTPD.getJnsKetetapan(0, 0, wrGetKetetap, "");
                        JSONArray dataArryKetetap = (JSONArray) dataKetetap.getJSONArray("data");
                        if(dataArryKetetap.length() >0 ){
                            JSONObject listKetetap = (JSONObject) dataArryKetetap.get(0);
                            nameKete = listKetetap.getString("JNSKTP");
                        }
                        
                        tbDataBank +=   "<tr>\n" +
                                            "<td>"+no+"</td>\n" +
                                            "<td>"+nameKete+"</td>\n" +
                                            "<td>"+list.getString("NOPAJAK")+"</td>\n" +
                                            "<td>"+Status+"</td>\n" +
                                            "<td>"+list.getString("TGLMULAI")+"</td>\n" +
                                            "<td>"+list.getString("TGLSELESAI")+"</td>\n" +
                                            "<td>"+rupiah.format(Double.valueOf(list.getString("PAJAK")))+"</td>\n" +
                                            "<td>"+rupiah.format(Double.valueOf(list.getString("DENDA")))+"</td>\n" +
                                            "<td>"+rupiah.format(Double.valueOf(list.getString("JBB")))+"</td>\n" +
                                        "</tr>\n";
                        no++;
                    }
                }else{
                    tbDataBank +=   "<tr>\n" +
                                        "<td colspan = '9'><center>Data Tidak Ada</center></td>\n" +
                                    "</tr>\n";
                }
                tbDataBank +=   "</thead>\n" +
                            "</table>";
                
            } catch (Exception e) {
            }
            
            out.print(tbDataBank);
        }
    }
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
            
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
