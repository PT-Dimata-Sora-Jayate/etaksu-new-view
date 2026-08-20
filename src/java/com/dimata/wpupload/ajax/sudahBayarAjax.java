package com.dimata.wpupload.ajax;

/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

import com.dimata.abt_pdam.entity.jenisPajak.JenisPajak;
import com.dimata.abt_pdam.entity.jenisPajak.PstJenisPajak;
import com.dimata.common.entity.system.PstSystemProperty;
import com.dimata.common.entity.system.SystemProperty;
import com.dimata.dtaxintegration.entity.inquery.InqueryProses;
import com.dimata.dtaxintegration.entity.payment.PaymentAbtforAbtH;
import com.dimata.dtaxintegration.entity.payment.PaymentPhrforOpenPhr;
import com.dimata.dtaxintegration.entity.payment.PstPaymentAbtforAbtH;
import com.dimata.dtaxintegration.entity.payment.PstPaymentPhrforOpenPhr;
import com.dimata.dtaxintegration.entity.tagihan.TagihanDelete;
import com.dimata.dtaxintegration.form.payment.FrmPaymentPhr;
import com.dimata.gui.jsp.ControlCombo;
import com.dimata.qdep.db.DBException;
import com.dimata.qdep.form.FRMQueryString;
import com.dimata.util.Command;
import com.dimata.webclient.AppSetting;
import com.dimata.webclient.EchoLaporanPayment;
import com.dimata.webclient.EchoTagihanDeleteById;
import com.dimata.wponline.entity.abt.ABTMasterDetail;
import com.dimata.wponline.entity.abt.AbtMasterMain;
import com.dimata.wponline.entity.abt.PstABTMasterDetail;
import com.dimata.wponline.entity.abt.PstAbtMasterMain;
import com.dimata.wpupload.entity.esptpd.ESPTPD;
import com.dimata.wpupload.entity.esptpd.PstESPTPD;
import static com.dimata.wpupload.entity.esptpd.PstESPTPD.TBL_ESPTPD;
import com.dimata.wpupload.entity.esptpd.PstReklameSkpdMain;
import com.dimata.wpupload.entity.esptpd.PstReklame_jbb;
import com.dimata.wpupload.entity.esptpd.PstViewBelumBayar;
import com.dimata.wpupload.entity.esptpd.PstViewSudahBayar;
import com.dimata.wpupload.entity.esptpd.ReklameSkpdMain;
import com.dimata.wpupload.entity.esptpd.Reklame_jbb;
import com.dimata.wpupload.entity.ketetapan.PstJenisKetetapan;
import com.dimata.wpupload.entity.parkir.PstTarifParkir;
import com.dimata.wpupload.entity.parkir.TarifParkir;
import com.dimata.wpupload.entity.reklame.PstReklamedenda;
import com.dimata.wpupload.entity.reklame.Reklamedenda;
import com.dimata.wpupload.entity.typeBayar.PstTypebayar;
import com.dimata.wpupload.entity.typeBayar.Typebayar;
import com.dimata.wpupload.entity.wpnamabadan.NamaBadan;
import com.dimata.wpupload.entity.wpnamabadan.PstNamaBadan;
import com.dimata.wpupload.entity.wpnamabadan.PstSubjenisusaha;
import com.dimata.wpupload.form.esptpd.FrmESPTPD;
import com.dimata.wpupload.logoffice.log_office;
import java.io.IOException;
import java.io.PrintWriter;
import java.text.DateFormat;
import java.text.DecimalFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Vector;
import java.util.logging.Level;
import java.util.logging.Logger;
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
public class sudahBayarAjax extends HttpServlet {
    private String searchTerm;
    private String colName;
    private int colOrder;
    private String dir;
    private int start;
    private int amount;
    private SystemProperty  systemProperty;
    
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
        PrintWriter out = response.getWriter();
                
        //get parameter
        int iCommand = FRMQueryString.requestCommand(request);
        String dwType = FRMQueryString.requestString(request, "dwType");
        String typeModal = FRMQueryString.requestString(request, "typeModal");
        String userid = FRMQueryString.requestString(request,"userid");
        String user = FRMQueryString.requestString(request,"username");
        
        //GET CURRENT MONTH
	Calendar cal = Calendar.getInstance();
        
        //dropDwon
        if(iCommand == Command.SHOW_DROP_DOWN){
            if(dwType.equals(""+Command.DW_TYPE_BAYAR)){
                String dataDw = "";
                Vector typeBayar_key = new Vector(1,1);
                Vector typeBayar_value = new Vector(1,1);
                typeBayar_key.add("");
                typeBayar_value.add("---show all---");
                Vector typeBayar = PstTypebayar.list(0, 0, "", "");
                for(int i=0;i<typeBayar.size();i++){
                    Typebayar entTypebayar = (Typebayar) typeBayar.get(i);
                    typeBayar_key.add(""+entTypebayar.getOID());
                    typeBayar_value.add(""+entTypebayar.getNama());
                }
                dataDw = "<label style=\"float: left;margin-left: 10px;margin-right: 10px\" class=\"control-label\" for=\"FRM_FIELD_KELURAHAN\">Type Bayar</label>  "+ControlCombo.drawBootsratap(FrmPaymentPhr.fieldNames[FrmPaymentPhr.FRM_TYPE_BAYAR], null, "style=\"float: left;\"", typeBayar_key, typeBayar_value, "", "");
                out.print(dataDw);
            }
        }
        
        //modal
        if(iCommand == Command.SHOW_MODAL){
            if(typeModal.equals(""+Command.MOD_MANUAL_PAY)){
                //masa Pajak
                int masaPajak = cal.get(Calendar.MONTH)+1;
                String monthDisplay = "";
                if(masaPajak<10){
                    monthDisplay="0"+masaPajak;
                }else{
                    monthDisplay=""+masaPajak;
                }
                Vector month_key = new Vector(1,1);
                Vector month_value = new Vector(1,1);
                for(int i=0;i<12;i++){
                    int getDisplayKey = i+1;
                    //if(masaPajak == getDisplayKey){
                        if(getDisplayKey<10){
                            month_key.add("0"+getDisplayKey);
                        }else{
                            month_key.add(""+getDisplayKey);
                        }
                        month_value.add(""+indoMonth[i]);
                    //}
                }
                
                //tahun pajak
                int limit = Integer.parseInt(PstSystemProperty.getValueByName("LIMIT_FIND_BY_YEAR"));
                int currentYear = cal.get(Calendar.YEAR);
                Vector years_key = new Vector(1,1);
                Vector years_value = new Vector(1,1);
                for(int i=currentYear-limit;i<=currentYear;i++){
                    //if(currentYear == i){
                        years_key.add(""+i);
                        years_value.add(""+i);
                    //}
                }
                
                String modal = "";
                modal =  "<div class=\"row\">"+
                            "<div class=\"col-xl-12\">"+
                               "<div class=\"card-body\">"+
                                    "<div class=\"form-row\">";
                modal +=                 "<div class=\"col-md-4\">\n" +
                                            "<div class=\"form-group\">"+
                                                "<label class=\"control-label\">NPWPD/Kode Bayar</label>" +
                                                "<input TYPE='hidden' id='oidTagigan'  NAME='oidTagigan'  VALUE=''> \n" +
                                                "<input TYPE='TEXT' id='searchPayment' autocomplete=\"off\"  NAME='' class='form-control form-control-sm searchPayment ui-autocomplete-input' VALUE=''> \n" +
                                                "<div style=\"z-index: 1000;position: absolute;width:109%;left: -10%;top: 80%;\" >\n" +
                                                    "<ul style=\"list-style:none;\" id=\"dataList\">\n" +
                                                    "</ul>\n" +
                                                "</div>"+
                                            "</div>"+
                                       "</div>";
               modal +=                 "<div class=\"col-md-4\">\n" +
                                           "<div class=\"form-group\">"+
                                               "<label class=\"control-label\" >Tahun</label>" +
                                               ControlCombo.drawBootsratap(FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_TAHUN_PAJAK]+"_FIND", null, String.valueOf(currentYear), years_key, years_value, "", "form-control form-control-sm")+        
                                           "</div>"+
                                       "</div>";
                modal +=                "<div class=\"col-md-4\">\n" +
                                           "<div class=\"form-group\">"+
                                               "<label class=\"control-label\" >Bulan</label>" +
                                               ControlCombo.drawBootsratap(FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_MASA_PAJAK]+"_FIND", null, String.valueOf(masaPajak), month_key, month_value, "", "form-control form-control-sm")+
                                           "</div>"+
                                       "</div>"+
                                   "</div>"+
                                   "<div class=\"form-row\">";
                modal +=                "<div class=\"col-md-10\">\n" +
                                            "<div class=\"form-group\">"+
                                            "</div>"+
                                        "</div>";
                modal +=                "<div class=\"col-md-2\">\n" +
                                           "<div class=\"form-group float-end\">"+
                                               "<button type=\"button\" value=\"0\" class=\"btn btn-success pull-left btnCariTagihan\" id=\"btnCariTagihan\" style='float: right;'>Cari Tagihan</button>\n" +
                                           "</div>"+
                                       "</div>"+
                                   "</div>"+
                                   "<div id='contentManualPay'></div>"+
                                "</div>"+
                            "</div>"+
                        "</div>";
                out.print(modal);
            }else if(typeModal.equals(""+Command.MOD_CONTENT_MANUAL_PAY)){
                String modal = "";
                String modalFooter = "";
                JSONObject respon = new JSONObject();
                
                String oidPayment = FRMQueryString.requestString(request, "oidPayment");
                String oidPaymentNpwpd = FRMQueryString.requestString(request, "oidPaymentNpwpd"); 
                String tahun = FRMQueryString.requestString(request, "tahun");
                String masa = FRMQueryString.requestString(request, "masa");
                String btnhide = FRMQueryString.requestString(request, "btnhide");
                try {
                    //jenis pembayaran 
                    Vector jnsBayar_key = new Vector(1,1);
                    Vector jnsBayar_value = new Vector(1,1);
                    Vector typeBayar = PstTypebayar.list(0, 0, "", "");
                    for(int i=0;i<typeBayar.size();i++){
                        Typebayar entTypebayar = (Typebayar) typeBayar.get(i);
                        jnsBayar_key.add(""+entTypebayar.getOID());
                        jnsBayar_value.add(""+entTypebayar.getNama());
                    }

                    if(!oidPayment.equals("") || !oidPaymentNpwpd.equals("")){
                        String wrGetTAgihan = ""+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_NPWPD]+"='"+oidPaymentNpwpd+"' AND "
                                + ""+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_MASA_PAJAK]+"='"+masa+"' AND "
                                + ""+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_TAHUN_PAJAK]+"='"+tahun+"'";
                        if(!oidPayment.equals("")){
                            wrGetTAgihan +=" AND "+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_ID_ESPTPD]+"="+oidPayment+"";
                        }

                        Vector dataTagihan = PstESPTPD.listJoinNamaBadanHash(0, 0, wrGetTAgihan, "");
                        if(dataTagihan.size()>0){
                            HashMap<String,String> getDataTagigan = (HashMap) dataTagihan.get(0);
                            String btnHapusTagihan = "";
//                            if(chekTagihanDiBank(getDataTagigan.get(PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_ID_ESPTPD]), getDataTagigan.get(PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_PAJAK])).equals("00")){
//                                btnHapusTagihan = " <button data-jenis='"+getDataTagigan.get(PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_PAJAK])+"' value='"+getDataTagigan.get(PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_ID_ESPTPD])+"' type=\"button\" value=\"0\" class=\"btn btn-danger pull-left btnDelTagihanDiBank\" id=\"btnDelTagihanDiBank\">Hapus Tagihan Di Bank</button>\n";
//                            }
                            //get instanasi
                            String instansi = "";
                            if(getDataTagigan.get(PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_PAJAK]).equals(""+AppSetting.TYPE_REPORT_REKLAME)){
                                instansi = AppSetting.INSTANSI_REKLAME;
                            }else if(getDataTagigan.get(PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_PAJAK]).equals(""+AppSetting.TYPE_REPORT_ABT)){
                                instansi =AppSetting.INSTANSI_ABT;
                            }else if(getDataTagigan.get(PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_PAJAK]).equals(""+AppSetting.TYPE_REPORT_PENERANGAN_JALAN)){
                                instansi = AppSetting.INSTANSI_JALAN;
                            }else if(getDataTagigan.get(PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_PAJAK]).equals(""+AppSetting.TYPE_REPORT_PARKIR)){
                                instansi =AppSetting.INSTANSI_PARKIR;
                            }     
                            
                            int jnsBayar = 0;
                            if(getDataTagigan.get("TYPELAPORAN").equals("21") ||getDataTagigan.get("TYPELAPORAN").equals("19")){
                                jnsBayar = 4;
                            }
                            
                            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd");
                            String date = simpleDateFormat.format(new Date());

                            JenisPajak entJenisPajak = PstJenisPajak.fetchExc(Long.valueOf(getDataTagigan.get(PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_PAJAK])));
                            
                            modal =  "<hr><div class=\"row\">"+
                                        "<div class=\"col-xl-12\">";
//                                            "<div class=\"card-body\">"+
                            modal +=            "<div class=\"form-row\">"+
                                                    "<div class=\"col-md-6\">\n" +
                                                        "<div class=\"form-group\">"+
                                                            "<h2><b>"+getDataTagigan.get("JNSKETETAPAN")+"</b></h2>"+
                                                        "</div>"+
                                                    "</div>"+
                                                "</div>";
                            modal +=            "<div class=\"form-row mt-3\">"+
                                                    "<div class=\"col-md-6\">\n" +
                                                        "<div class=\"form-group\">"+
                                                            "<label class=\"control-label\">NPWPD</label>" +
                                                            "<input TYPE='TEXT' id=''  NAME='' class='form-control form-control-sm' VALUE='"+getDataTagigan.get(PstESPTPD.fieldNames[PstESPTPD.FLD_NPWPD])+"' readonly> \n" +
                                                        "</div>"+
                                                    "</div>";
                            modal +=                 "<div class=\"col-md-6\">\n" +
                                                        "<div class=\"form-group\">"+
                                                            "<label class=\"control-label\" >Kode Bayar</label>" +
                                                            "<input TYPE='TEXT' id=''  NAME='' class='form-control form-control-sm' VALUE='"+getDataTagigan.get(PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_ID_ESPTPD])+"' readonly> \n" +
                                                        "</div>"+
                                                    "</div>"+
                                                "</div>";
                            modal +=            "<div class=\"form-row\">"+
                                                    "<div class=\"col-md-6\">\n" +
                                                        "<div class=\"form-group\">"+
                                                            "<label class=\"control-label\">Tahun</label>" +
                                                            "<input TYPE='TEXT' id=''  NAME='' class='form-control form-control-sm' VALUE='"+getDataTagigan.get(PstESPTPD.fieldNames[PstESPTPD.FLD_TAHUN_PAJAK])+"' readonly> \n" +
                                                        "</div>"+
                                                    "</div>";
                            modal +=                 "<div class=\"col-md-6\">\n" +
                                                        "<div class=\"form-group\">"+
                                                            "<label class=\"control-label\" >Masa Pajak</label>" +
                                                            "<input TYPE='TEXT' id=''  NAME='' class='form-control form-control-sm' VALUE='"+getDataTagigan.get(PstESPTPD.fieldNames[PstESPTPD.FLD_MASA_PAJAK])+"' readonly> \n" +
                                                        "</div>"+
                                                    "</div>"+
                                                "</div>"+
                                                "<div class=\"form-row\">";
                            modal +=                 "<div class=\"col-md-6\">\n" +
                                                        "<div class=\"form-group\">"+
                                                            "<label class=\"control-label\">Nama Usaha</label>" +
                                                            "<input TYPE='TEXT' id=''  NAME='' class='form-control form-control-sm' VALUE='"+getDataTagigan.get(PstNamaBadan.fieldNames[PstNamaBadan.FLD_NAMA_BADAN])+"' readonly> \n" +
                                                        "</div>"+
                                                    "</div>";
                            modal +=                 "<div class=\"col-md-6\">\n" +
                                                        "<div class=\"form-group\">"+
                                                            "<label class=\"control-label\" >Nama Pemilik</label>" +
                                                            "<input TYPE='TEXT' id=''  NAME='' class='form-control form-control-sm' VALUE='"+getDataTagigan.get(PstNamaBadan.fieldNames[PstNamaBadan.FLD_NAMA])+"' readonly> \n" +
                                                        "</div>"+
                                                    "</div>"+
                                                "</div>"+
                                                "<div class=\"form-row\">";
                            modal +=                 "<div class=\"col-md-6\">\n" +
                                                        "<div class=\"form-group\">"+
                                                            "<label class=\"control-label\">Jenis Pajak</label>" +
                                                            "<input TYPE='TEXT' id=''  NAME='' class='form-control form-control-sm' VALUE='"+entJenisPajak.getNama()+"' readonly> \n" +
                                                        "</div>"+
                                                    "</div>";
                            modal +=                 "<div class=\"col-md-6\">\n" +
                                                        "<div class=\"form-group\">"+
                                                            "<label class=\"control-label\" >Tagihan</label>" +
                                                            "<input TYPE='TEXT' id='tagihanNb'  NAME='tagihanNb' class='form-control form-control-sm' VALUE='"+getDataTagigan.get(PstESPTPD.fieldNames[PstESPTPD.FLD_HARUS_DIBAYAR])+"' readonly> \n" +
                                                        "</div>"+
                                                    "</div>"+
                                                "</div>"+
                                                "<div class=\"form-row\">";
                            modal +=                 "<div class=\"col-md-6\">\n" +
                                                        "<div class=\"form-group\">"+
                                                            "<label class=\"control-label\">Type Bayar</label>" +
                                                            ControlCombo.drawBootsratap("typeBayar", null, ""+jnsBayar, jnsBayar_key, jnsBayar_value, "", "form-control form-control-sm")+
                                                        "</div>"+
                                                    "</div>";
                            modal +=                 "<div class=\"col-md-6\">\n" +
                                                        "<div class=\"form-group\">"+
                                                            "<label class=\"control-label\" >Jumlah Bayar</label>" +
                                                            "<input TYPE='hidden' id='tagihanHide'  NAME='tagihanHide' class='span4' VALUE='"+getDataTagigan.get(PstESPTPD.fieldNames[PstESPTPD.FLD_HARUS_DIBAYAR])+"'> \n" +
                                                            "<input TYPE='TEXT' id='tagihan'  NAME='tagihan' class='form-control form-control-sm' VALUE='"+getDataTagigan.get(PstESPTPD.fieldNames[PstESPTPD.FLD_HARUS_DIBAYAR])+"'> \n"+
                                                        "</div>"+
                                                    "</div>"+
                                                "</div>"+
                                                "<div class=\"form-row\">";
                            modal +=                 "<div class=\"col-md-6\">\n" +
                                                        "<div class=\"form-group\">"+
                                                            "<label class=\"control-label\" >Tanggal Bayar</label>" +
                                                            "<input type=\"date\" id='tamggalBayar' class='form-control form-control-sm tamggalBayar' name='tamggalBayar' value='"+date+"' >" +
                                                        "</div>"+
                                                    "</div>";
                            modal +=                 "<div class=\"col-md-6\">\n" +
                                                        "<div class=\"form-group\">"+
                                                        "</div>"+
                                                    "</div>"+
                                                "</div>"+
//                                            "</div>"+
                                        "</div>"+
                                    "</div>";
                            if(btnhide.equals("")){
                                modalFooter =   "<button data-jenis='"+getDataTagigan.get(PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_PAJAK])+"' type=\"button\" value='"+getDataTagigan.get(PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_ID_ESPTPD])+"' class=\"btn btn-success pull-left btnTambahBayar\" id=\"btnTambahBayar\">Tambah Pembayaran</button>\n";
                                modalFooter +="<button type='button' data-dismiss='modal' class='btn btn-danger'>Tutup</button>";
                            }else{
                                modalFooter =   "<button data-jenis='"+getDataTagigan.get(PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_PAJAK])+"' type=\"button\" value='"+getDataTagigan.get(PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_ID_ESPTPD])+"' class=\"btn btn-success pull-left btnTambahBayar\" id=\"btnTambahBayar\" style='float:right'>Tambah Pembayaran</button>\n";
                            }
                        }else{
                            modal = "<div class=\"span12\" style=\"margin-bottom: 50px\"></center>Data Tidak Di Temukan</center></div>";
                        }
                    }else{
                        modal = "<div class=\"span12\" style=\"margin-bottom: 50px\"></center>Data Tidak Di Temukan</center></div>";
                    }
                } catch (DBException ex) {
                    Logger.getLogger(sudahBayarAjax.class.getName()).log(Level.SEVERE, null, ex);
                }
                try {
                    respon.put("modal", modal);
                    respon.put("modalFooter", modalFooter);
                } catch (Exception e) {
                }
                
                out.print(respon);
            }else if(typeModal.equals("1632")){
                //masa Pajak
                int masaPajak = cal.get(Calendar.MONTH)+1;
                String monthDisplay = "";
                if(masaPajak<10){
                    monthDisplay="0"+masaPajak;
                }else{
                    monthDisplay=""+masaPajak;
                }
                Vector month_key = new Vector(1,1);
                Vector month_value = new Vector(1,1);
                for(int i=0;i<12;i++){
                    int getDisplayKey = i+1;
                    //if(masaPajak == getDisplayKey){
                        if(getDisplayKey<10){
                            month_key.add("0"+getDisplayKey);
                        }else{
                            month_key.add(""+getDisplayKey);
                        }
                        month_value.add(""+indoMonth[i]);
                    //}
                }
                
                //tahun pajak
                int limit = Integer.parseInt(PstSystemProperty.getValueByName("LIMIT_FIND_BY_YEAR"));
                int currentYear = cal.get(Calendar.YEAR);
                Vector years_key = new Vector(1,1);
                Vector years_value = new Vector(1,1);
                for(int i=currentYear-limit;i<=currentYear;i++){
                    //if(currentYear == i){
                        years_key.add(""+i);
                        years_value.add(""+i);
                    //}
                }
                
                String modal = "";
                modal =  "<div class=\"row\">"+
                            "<div class=\"col-xl-12\">"+
                               "<div class=\"card-body\">"+
                                    "<div class=\"form-row\">";
                modal +=                "<div class=\"col-md-4\">\n" +
                                            "<div class=\"form-group\">"+
                                                "<label class=\"control-label\">NPWPD/Kode Bayar</label>" +
                                                "<div class=\"input-group mb-3\">"+
                                                    "<input TYPE='hidden' id='oidTagigan'  NAME='oidTagigan'  VALUE=''> \n" +
                                                    "<input TYPE='hidden' id='tmpJnsPajakfield'  NAME='tmpJnsPajakfield'  VALUE=''> \n" +
                                                    "<input TYPE='hidden' id='tmpNoPajkfield'  NAME='tmpNoPajkfield'  VALUE=''> \n" +
                                                    "<input TYPE='TEXT' id='searchPayment' autocomplete=\"off\"  NAME='' class='form-control form-control-sm searchPayment ui-autocomplete-input' VALUE=''> \n" +
                                                    "<button class=\"btn btn btn-warning btn-sm\" type=\"button\" id='btndetailsearch'><i class=\"fas fa-search\"></i></button>"+
                                                "</div>"+
                                                "<div style=\"z-index: 1000;position: absolute;width:106%;left: -7%;top: 80%;\" >\n" +
                                                    "<ul style=\"list-style:none;\" id=\"dataList\">\n" +
                                                    "</ul>\n" +
                                                "</div>"+
                                            "</div>"+
                                       "</div>";
               modal +=                 "<div class=\"col-md-4\">\n" +
                                           "<div class=\"form-group\">"+
                                               "<label class=\"control-label\" >Tahun</label>" +
                                               ControlCombo.drawBootsratap(FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_TAHUN_PAJAK]+"_FIND", null, String.valueOf(currentYear), years_key, years_value, "", "form-control form-control-sm")+        
                                           "</div>"+
                                       "</div>";
                modal +=                "<div class=\"col-md-4\">\n" +
                                           "<div class=\"form-group\">"+
                                               "<label class=\"control-label\" >Bulan</label>" +
                                               ControlCombo.drawBootsratap(FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_MASA_PAJAK]+"_FIND", null, String.valueOf(masaPajak), month_key, month_value, "", "form-control form-control-sm")+
                                           "</div>"+
                                       "</div>"+
                                   "</div>"+
                                   "<div class=\"form-row\">";
                modal +=                "<div class=\"col-md-10\">\n" +
                                            "<div class=\"form-group\">"+
                                            "</div>"+
                                        "</div>";
                modal +=                "<div class=\"col-md-2\">\n" +
                                           "<div class=\"form-group float-end\">"+
                                               "<button type=\"button\" value=\"0\" class=\"btn btn-success pull-left btnCariTagihan\" id=\"btnCariTagihan\" style='float: right;'>Cari Tagihan</button>\n" +
                                           "</div>"+
                                       "</div>"+
                                   "</div>"+
                                   "<div id='contentManualPay'></div>"+
                                "</div>"+
                            "</div>"+
                        "</div>";
                out.print(modal);
            }
        }
        
        if(iCommand == Command.POST){
            String pattern = "#.##";
            DecimalFormat totValfrmt = new DecimalFormat(pattern);
            
            String patterns = "###,###.###";
            DecimalFormat rupiah = new DecimalFormat(patterns);
            
            String oidbadan = FRMQueryString.requestString(request,"oidbadan");
            String dataproses = FRMQueryString.requestString(request,"dataproses");
            double totalVal = Double.valueOf(FRMQueryString.requestString(request,"totalVal"));
            NamaBadan entBadan = new NamaBadan();
            AbtMasterMain entAbtMasterMain = new AbtMasterMain();
            ABTMasterDetail entABTMasterDetail = new ABTMasterDetail();
            
            JSONObject result = new JSONObject();
            JSONArray array = new JSONArray();
            JSONArray ja = new JSONArray();
            
            double total = 0.0;
            double tPajakTerutang  = 0.0;
            double pajak = 0.0;
            double valtmp = 0.0;
            String data = "";
            
            //2600
            double partotalVal = Double.valueOf(totValfrmt.format(totalVal));
            if (dataproses.equals("coutvolume")) {
                data+="<center>\n" +
"                                                    <table border=\"1\" width='100%'><tr>\n" +
"                                                        <td>Range</td>\n" +
"                                                        <td>Volume</td>\n" +
"                                                        <td>Tarif</td>\n" +
"                                                        <td>NPAT</td>\n" +
"                                                    </tr>\n";
                Vector listgetabtjenis = PstNamaBadan.list(0, 0, PstNamaBadan.fieldNames[PstNamaBadan.FLD_BADAN_ID]+"="+oidbadan+"", "");
                 if (listgetabtjenis.size() > 0) {
                    entBadan = (NamaBadan) listgetabtjenis.get(0);
                    //get range
                    Vector listtypeabt = PstAbtMasterMain.list(0, 0, PstAbtMasterMain.fieldNames[PstAbtMasterMain.FLD_ABT_JANGKAUAN]+"="+entBadan.getAbtJenisId()+"", "");
                    for (int i =0 ; i<=listtypeabt.size()-1;i++){
                        entAbtMasterMain = (AbtMasterMain) listtypeabt.get(i);
                        //get tarif
                        Vector listtarif = PstABTMasterDetail.list(0, 0, PstABTMasterDetail.fieldNames[PstABTMasterDetail.FLD_ABT_MAIN_ID]+"="+entAbtMasterMain.getOID()+" AND "+PstABTMasterDetail.fieldNames[PstABTMasterDetail.FLD_USAHA_ID]+"="+entBadan.getNbJenisUsaha()+"", "");
                        entABTMasterDetail = (ABTMasterDetail) listtarif.get(0);
                        //50 <= 600, 500 <= 600:100, 1000 <= 600
                        if(entAbtMasterMain.getRANGE_END() <= partotalVal){
                            if(entAbtMasterMain.getRANGE_END() != 0){
                                data +=  "<tr>"
                                        + "<td>"+entAbtMasterMain.getRANGE_START()+"s/d"+entAbtMasterMain.getRANGE_END()+"</td>"
                                        + "<td>"+(entAbtMasterMain.getRANGE_END()-valtmp)+"</td>"
                                        + "<td>"+entABTMasterDetail.getAbtTarif()+"</td>"
                                        + "<td>"+rupiah.format(((entAbtMasterMain.getRANGE_END()-valtmp)*entABTMasterDetail.getAbtTarif()))+"</td>"
                                       + "</tr>";
                                
                                total += ((entAbtMasterMain.getRANGE_END()-valtmp)*entABTMasterDetail.getAbtTarif());
                                valtmp = entAbtMasterMain.getRANGE_END();
                            } else {
                                if((partotalVal-valtmp) == 0){
                                    break;
                                }else{
                                    data +=  "<tr>"
                                            + "<td> > "+entAbtMasterMain.getRANGE_START()+"</td>"
                                            + "<td>"+(partotalVal-valtmp)+"</td>"
                                            + "<td>"+entABTMasterDetail.getAbtTarif()+"</td>"
                                            + "<td>"+rupiah.format(((partotalVal-valtmp)*entABTMasterDetail.getAbtTarif()))+"</td>"
                                           + "</tr>";
                                    total += ((partotalVal-valtmp)*entABTMasterDetail.getAbtTarif());
                                    break;
                                }
                            }
                        } else {
                            if((partotalVal-valtmp) == 0){
                                break;
                            }else{
                                data +=  "<tr>"
                                        + "<td>"+entAbtMasterMain.getRANGE_START()+"s/d"+entAbtMasterMain.getRANGE_END()+"</td>"
                                        + "<td>"+(partotalVal-valtmp)+"</td>"
                                        + "<td>"+entABTMasterDetail.getAbtTarif()+"</td>"
                                        + "<td>"+rupiah.format(((partotalVal-valtmp)*entABTMasterDetail.getAbtTarif()))+"</td>"
                                       + "</tr>";
                                total += ((partotalVal-valtmp)*entABTMasterDetail.getAbtTarif());
                                break;
                            }
                        }
//                        
//                        if(partotalVal < entAbtMasterMain.getRANGE_END()){
//                            if (entAbtMasterMain.getRANGE_END() == 0 && partotalVal > entAbtMasterMain.getRANGE_START()) {
//                                data +=  "<tr>"
//                                    + "<td> > "+entAbtMasterMain.getRANGE_START()+"</td>"
//                                    + "<td>"+(partotalVal-valtmp)+"</td>"
//                                    + "<td>"+entABTMasterDetail.getAbtTarif()+"</td>"
//                                    + "<td>"+rupiah.format((partotalVal-valtotal)*entABTMasterDetail.getAbtTarif())+"</td>"
//                                   + "</tr>";
//                                total += ((partotalVal-valtotal)*entABTMasterDetail.getAbtTarif());
//                                break;
//                            }else{
//                                data +=  "<tr>"
//                                        + "<td>"+entAbtMasterMain.getRANGE_START()+"s/d"+entAbtMasterMain.getRANGE_END()+"</td>"
//                                        + "<td>"+((entAbtMasterMain.getRANGE_END()-valtotal))+"</td>"
//                                        + "<td>"+entABTMasterDetail.getAbtTarif()+"</td>"
//                                        + "<td>"+rupiah.format((entAbtMasterMain.getRANGE_END()-valtotal)*entABTMasterDetail.getAbtTarif())+"</td>"
//                                       + "</tr>";
//
//                                valtotal = (entAbtMasterMain.getRANGE_END() - valtotal)+valtmp;
//                                
//                                endtotal = endtotal - entAbtMasterMain.getRANGE_END();
//                                total += ((entAbtMasterMain.getRANGE_END()-valtmp)*entABTMasterDetail.getAbtTarif());
//                                valtmp = entAbtMasterMain.getRANGE_END();
//                            }
//                        }else{
////                            data +=  "<tr>"
////                                    + "<td>"+entAbtMasterMain.getRANGE_START()+"s/d"+entAbtMasterMain.getRANGE_END()+"</td>"
////                                    + "<td>"+(valtmp)+"</td>"
////                                    + "<td>"+entABTMasterDetail.getAbtTarif()+"</td>"
////                                    + "<td>"+rupiah.format((partotalVal-valtotal)*entABTMasterDetail.getAbtTarif())+"</td>"
////                                   + "</tr>";
////                            total += endtotal*entABTMasterDetail.getAbtTarif();
////                            break;
//                        }
                    }
                 }else{
                 
                 }
                data +="\n" +
"                                                    <tr>\n" +
"                                                        <td colspan=\"3\">Total</td>\n" +
"                                                        <td colspan=\"\">"+rupiah.format(total)+"</td>\n" +
"                                                    </tr>\n" +
"                                                </center>";
                
                pajak = (total*20)/100;
                
                ja.put(data);
                array.put(""+rupiah.format(pajak));
                try {
                    result.put("datatable",ja);
                    result.put("jmlpajak",array);
                } catch (JSONException ex) {
                    Logger.getLogger(PelaporanPajakHandler.class.getName()).log(Level.SEVERE, null, ex);
                }
                response.getWriter().print(result);
            }
        }
        
        if(iCommand == 1345){
            ESPTPD ubahlapor = new ESPTPD();
            ReklameSkpdMain entMain = new ReklameSkpdMain();
            Reklamedenda entDenda = new Reklamedenda();
            Reklame_jbb entJbb = new Reklame_jbb();
                
            Vector listlapor = PstESPTPD.list(0,0,"`KODE_ID_ESPTPD`="+userid+"","");
            if(listlapor.size()>0){
                ubahlapor= (ESPTPD) listlapor.get(0);
            }
            
            Vector listnama = PstViewSudahBayar.listNamaBadanEsptpd(0, 0, PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_ID_ESPTPD]+"="+userid+" ", "");
            HashMap<String,String> data = new HashMap<String,String>();
            if(listnama.size()>0){
                data = (HashMap<String,String>) listnama.get(0);
            }
            //get tarif
            NamaBadan entNamaBadan = new NamaBadan();
            Vector getTarif = PstNamaBadan.list(0, 0, PstNamaBadan.fieldNames[PstNamaBadan.FLD_BADAN_ID]+"="+ubahlapor.getIdNamaBadan(), "");
            if (getTarif.size()>0) {
                entNamaBadan = (NamaBadan) getTarif.get(0);
            }
            
            String pattern = "###,###.###";
            DecimalFormat decimalFormat = new DecimalFormat(pattern);
        
            //omset
            double jmlhOmset = 0;
            if(entNamaBadan.getNbKDJenisWP().equals("4")){
                jmlhOmset = Double.valueOf(data.get(PstESPTPD.fieldNames[PstESPTPD.FLD_HARUS_DIBAYAR]));
            }else{
                jmlhOmset = Double.valueOf(data.get(PstESPTPD.fieldNames[PstESPTPD.FLD_JUMLAH_OMZET]));
            }
            //services
            double dataServices = 0;
            double services = 0;
            if(Double.valueOf(data.get(PstESPTPD.fieldNames[PstESPTPD.FLD_SERVICE_TAX]))!=0){
                dataServices = (Double.valueOf(data.get(PstESPTPD.fieldNames[PstESPTPD.FLD_SERVICE_TAX]))/entNamaBadan.getNbTarif())*100;
                services = (dataServices == Double.NaN) ?  0 : dataServices;
            }
            
            //get tanggal transaksi
            String date = "";
            Vector tglTransaksi = PstPaymentPhrforOpenPhr.list(0, 0, ""+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_NOID]+"="+userid, "");
            if(tglTransaksi.size()>0){
                PaymentPhrforOpenPhr entPaymentPhrforOpenPhr = new PaymentPhrforOpenPhr();
                entPaymentPhrforOpenPhr = (PaymentPhrforOpenPhr) tglTransaksi.get(0);
                date = ""+entPaymentPhrforOpenPhr.getTglTransaksi();
                
            }
            
            //proses tanggal input 
            String tglInput = "";
            SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");  
            tglInput = formatter.format(ubahlapor.getETglInput());
            
            //gettarif
            String tarif = "";
            if(entNamaBadan.getNbKDJenisWP().equals(""+AppSetting.TYPE_REPORT_PARKIR)){
                int massa = Integer.valueOf(""+ubahlapor.getEMasaPajak());
                int tahun = Integer.valueOf(""+ubahlapor.getETahunPajak());
                try {
                    String wrGetTarif = "YEAR(`"+PstTarifParkir.fieldNames[PstTarifParkir.FLD_TGL_BERLAKU]+"`) <= '"+tahun+"' ";
                           wrGetTarif += " AND MONTH(`"+PstTarifParkir.fieldNames[PstTarifParkir.FLD_TGL_BERLAKU]+"`) <= '"+massa+"'";
                    String order = PstTarifParkir.fieldNames[PstTarifParkir.FLD_TGL_BERLAKU]+" DESC";
                    Vector getTarifParkir = PstTarifParkir.list(0, 1, wrGetTarif, order);
                    tarif = "0";
                    if(getTarifParkir.size()>0){
                        TarifParkir entpar = (TarifParkir) getTarifParkir.get(0);
                        tarif = ""+entpar.getTarif();
                    }
                } catch (Exception e) {
                    tarif = "0";
                }
            }else{
                tarif = ""+entNamaBadan.getNbTarif();
            }
            
            
            //change title omset
            String titleOmset = "Jumlah Omset";
            String disabled = "";
            String disabledReklame = "";
            if(entNamaBadan.getNbKDJenisWP().equals(""+AppSetting.TYPE_REPORT_ABT)){
                titleOmset = "Total Volume";
                disabled = "readonly";
            }if(entNamaBadan.getNbKDJenisWP().equals(""+AppSetting.TYPE_REPORT_REKLAME)){
                disabledReklame = "readonly";
                
                String wrClause = ""+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_KODE_SKPD]+"='"+userid+"'";
                Vector getMain = PstReklameSkpdMain.list(0, 0, wrClause, "");
                if(getMain.size()>0){
                    entMain = (ReklameSkpdMain) getMain.get(0);
                }
                
                String wrGetDenda = PstReklamedenda.fieldNames[PstReklamedenda.FLD_SKPD_MAIN_ID]+"="+entMain.getOID();
                Vector dataDenda = PstReklamedenda.list(0, 0, wrGetDenda, "");
                if(dataDenda.size()>0){
                    entDenda = (Reklamedenda) dataDenda.get(0);
                }
                
                String wrgetJbb = PstReklame_jbb.fieldNames[PstReklame_jbb.FLD_SKPD_MAIN_ID]+"="+entMain.getOID();
                Vector dataJbb = PstReklame_jbb.list(0, 0, wrgetJbb, "");
                if(dataJbb.size()>0){
                    entJbb = (Reklame_jbb) dataJbb.get(0);
                }
                
                tglInput = formatter.format(entMain.getReg_date());
            }
            
            String form = "";
            
            if(entNamaBadan.getNbKDJenisWP().equals(""+AppSetting.TYPE_REPORT_REKLAME)){
                form =  "<div class=\"row\">"+
                            "<div class=\"col-xl-12\">"+
                                //"<div class=\"card-body\">"+
                                    "<div class=\"form-row\">";
                form +=                 "<div class=\"col-md-6\">\n" +
                                            "<div class=\"form-group\">"+
                                                "<label class=\"control-label\">NPWPD</label>" +
                                                "<input TYPE='hidden' id='jenisWp' NAME='jenisWp' class='span4' VALUE='"+entNamaBadan.getNbKDJenisWP()+"'> \n" +
                                                "<input TYPE='hidden' id='getOid' NAME='getOid' class='span4' VALUE='"+userid+"'> \n" +
                                                "<input TYPE='hidden' id='skpdmainid' NAME='skpdmainid' class='span4' VALUE='"+entMain.getOID()+"'> \n" +
                                                "<input TYPE='hidden' id='badanid' NAME='badanid' class='span4' VALUE='"+data.get(PstNamaBadan.fieldNames[PstNamaBadan.FLD_BADAN_ID])+"'> \n" +
                                                "<input TYPE='hidden' id='oid_badan' NAME='oid_badan' class='span4' VALUE='"+data.get(PstNamaBadan.fieldNames[PstNamaBadan.FLD_BADAN_ID])+"'> \n" +        
                                                "<input TYPE='TEXT' id='"+FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_NPWPD]+"'  NAME='"+FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_NPWPD]+"' class='form-control form-control-sm' VALUE='"+ubahlapor.getENPWPD()+"' required='required' readonly> \n"+
                                            "</div>"+
                                        "</div>";
                form +=                 "<div class=\"col-md-6\">\n" +
                                            "<div class=\"form-group\">"+
                                                "<label class=\"control-label\" >Nama</label>" +
                                                "<input TYPE='TEXT' id='nama'  NAME='nama' class='form-control form-control-sm' VALUE='"+data.get(PstNamaBadan.fieldNames[PstNamaBadan.FLD_NAMA_BADAN])+"' required='required' readonly> \n" +
                                            "</div>"+
                                        "</div>"+
                                    "</div>"+
                                    "<div class=\"form-row\">";
                form +=                 "<div class=\"col-md-6\">\n" +
                                            "<div class=\"form-group\">"+
                                                "<label class=\"control-label\">Tahun</label>";
                                                int currentYear =  cal.get(Calendar.YEAR);
                                                Vector years_key = new Vector(1,1);
                                                Vector years_value = new Vector(1,1);
                                                for(int i=currentYear-5;i<=currentYear;i++){
                                                    years_key.add(""+i);
                                                    years_value.add(""+i);
                                                }
                form +=                         ControlCombo.drawBootsratap("edt_"+FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_TAHUN_PAJAK] ,"", ubahlapor.getETahunPajak(), years_key, years_value, "required='required' "+disabledReklame, "form-control form-control-sm period");
                form +=                     "</div>"+
                                        "</div>";
                form +=                 "<div class=\"col-md-6\">\n" +
                                            "<div class=\"form-group\">"+
                                                "<label class=\"control-label\" >Bulan</label>";
                                                Vector month_key = new Vector(1,1);
                                                Vector month_value = new Vector(1,1);
                                                for(int i=0;i<12;i++){
                                                    int getDisplayKey = i+1;
                                                    if(getDisplayKey<10){
                                                        month_key.add("0"+getDisplayKey);
                                                    }else{
                                                        month_key.add(""+getDisplayKey);
                                                    }
                                                    month_value.add(""+indoMonth[i]);
                                                }
                form +=                         ControlCombo.drawBootsratap("edt_"+FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_MASA_PAJAK],"", ubahlapor.getEMasaPajak(), month_key, month_value, ""+disabledReklame, "massa_pajak form-control form-control-sm period");
                form +=                     "</div>"+
                                        "</div>"+
                                    "</div>"+
                                    "<div class=\"form-row\">";
                form +=                 "<div class=\"col-md-6\">\n" +
                                            "<div class=\"form-group\">"+
                                                "<label class=\"control-label\">Tanggal Input</label>"+
                                                "<input type=\"date\" value='"+tglInput+"' id='"+FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_TGL_INPUT]+"' name='"+FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_TGL_INPUT]+"' class='form-control form-control-sm' required=\"required\" "+disabledReklame+">\n" +
                                            "</div>"+
                                        "</div>";
                form +=                 "<div class=\"col-md-6\">\n" +
                                            "<div class=\"form-group\">"+
                                                "<label class=\"control-label\" >Jumlah Pajak</label>";
                form +="                        <input TYPE='TEXT' id='"+FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_JUMLAM_OMZET]+"'  NAME='"+FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_JUMLAM_OMZET]+"' class='form-control form-control-sm calPajak' VALUE='"+decimalFormat.format(jmlhOmset)+"' required='required' "+disabledReklame+"> \n";
                form +=                         "</div>"+
                                        "</div>"+
                                    "</div>";
                form +=             "<div class=\"form-row\">"+
                                        "<div class=\"col-md-6\">\n" +
                                            "<div class=\"form-group\">"+
                                                "<label class=\"control-label\">Denda(<b><span id='n_denda' name=\"n_denda\"></span>%</b>)</label>"+
                                                "<input TYPE='TEXT' id='"+FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_DENDA]+"'  NAME='"+FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_DENDA]+"' class='form-control form-control-sm' VALUE='"+decimalFormat.format(Double.valueOf(entDenda.getJumlah_denda()))+"' required='required' readonly> \n" +
                                            "</div>"+
                                        "</div>";
                form +=                 "<div class=\"col-md-6\">\n" +
                                            "<div class=\"form-group\">"+
                                                "<label class=\"control-label\" >Jbb</label>"+
                                                "<input TYPE='TEXT' id='"+FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_HARUS_DIBAYAR]+"'  NAME='"+FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_HARUS_DIBAYAR]+"' class='form-control form-control-sm hrsbayar' VALUE='"+decimalFormat.format(Double.valueOf(entJbb.getJbb_setor()))+"' required='required' readonly> \n" +
                                            "</div>"+
                                        "</div>"+
                                    "</div>"+
                                    "<div class=\"form-row\">";
                form +=                 "<div class=\"col-md-6\">\n" +
                                            "<div class=\"form-group\">"+
                                                "<label class=\"control-label\">Tanggal Bayar</label>"+
                                                "<input type=\"date\" class='form-control form-control-sm' id='tanggalBayar' name='tanggalBayar' value='"+date+"' >"+
                                            "</div>"+
                                        "</div>";
                form +=                 "<div class=\"col-md-6\">\n" +
                                            "<div class=\"form-group\">"+
                                            "</div>"+
                                        "</div>"+
                                    "</div>"+
                                //"</div>"+
                            "</div>"+
                        "</div>";
            
            }else{
                form =  "<div class=\"row\">"+
                            "<div class=\"col-xl-12\">"+
                                //"<div class=\"card-body\">"+
                                    "<div class=\"form-row\">";
                form +=                 "<div class=\"col-md-6\">\n" +
                                            "<div class=\"form-group\">"+
                                                "<label class=\"control-label\">NPWPD</label>" +
                                                "<input TYPE='hidden' id='jenisWp' NAME='jenisWp' class='span4' VALUE='"+entNamaBadan.getNbKDJenisWP()+"'> \n" +
                                                "<input TYPE='hidden' id='getOid' NAME='getOid' class='span4' VALUE='"+userid+"'> \n" +
                                                "<input TYPE='hidden' id='badanid' NAME='badanid' class='span4' VALUE='"+data.get(PstNamaBadan.fieldNames[PstNamaBadan.FLD_BADAN_ID])+"'> \n" +
                                                "<input TYPE='hidden' id='oid_badan' NAME='oid_badan' class='span4' VALUE='"+data.get(PstNamaBadan.fieldNames[PstNamaBadan.FLD_BADAN_ID])+"'> \n" +        
                                                "<input TYPE='TEXT' id='"+FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_NPWPD]+"'  NAME='"+FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_NPWPD]+"' class='form-control form-control-sm' VALUE='"+ubahlapor.getENPWPD()+"' required='required' readonly> \n"+
                                            "</div>"+
                                        "</div>";
                form +=                 "<div class=\"col-md-6\">\n" +
                                            "<div class=\"form-group\">"+
                                                "<label class=\"control-label\" >Nama</label>" +
                                                "<input TYPE='TEXT' id='nama'  NAME='nama' class='form-control form-control-sm' VALUE='"+data.get(PstNamaBadan.fieldNames[PstNamaBadan.FLD_NAMA_BADAN])+"' required='required' readonly> \n" +
                                            "</div>"+
                                        "</div>"+
                                    "</div>"+
                                    "<div class=\"form-row\">";
                form +=                 "<div class=\"col-md-6\">\n" +
                                            "<div class=\"form-group\">"+
                                                "<label class=\"control-label\">Tahun</label>";
                                                int currentYear =  cal.get(Calendar.YEAR);
                                                Vector years_key = new Vector(1,1);
                                                Vector years_value = new Vector(1,1);
                                                for(int i=currentYear-5;i<=currentYear;i++){
                                                    years_key.add(""+i);
                                                    years_value.add(""+i);
                                                }
                form +=                         ControlCombo.drawBootsratap("edt_"+FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_TAHUN_PAJAK] ,"", ubahlapor.getETahunPajak(), years_key, years_value, "required='required' "+disabledReklame, "form-control form-control-sm period");
                form +=                     "</div>"+
                                        "</div>";
                form +=                 "<div class=\"col-md-6\">\n" +
                                            "<div class=\"form-group\">"+
                                                "<label class=\"control-label\" >Bulan</label>";
                                                Vector month_key = new Vector(1,1);
                                                Vector month_value = new Vector(1,1);
                                                for(int i=0;i<12;i++){
                                                    int getDisplayKey = i+1;
                                                    if(getDisplayKey<10){
                                                        month_key.add("0"+getDisplayKey);
                                                    }else{
                                                        month_key.add(""+getDisplayKey);
                                                    }
                                                    month_value.add(""+indoMonth[i]);
                                                }
                form +=                         ControlCombo.drawBootsratap("edt_"+FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_MASA_PAJAK],"", ubahlapor.getEMasaPajak(), month_key, month_value, ""+disabledReklame, "massa_pajak form-control form-control-sm period");
                form +=                     "</div>"+
                                        "</div>"+
                                    "</div>"+
                                    "<div class=\"form-row\">";
                form +=                 "<div class=\"col-md-6\">\n" +
                                            "<div class=\"form-group\">"+
                                                "<label class=\"control-label\">Tanggal Input</label>"+
                                                "<input type=\"date\" value='"+tglInput+"' id='"+FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_TGL_INPUT]+"' name='"+FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_TGL_INPUT]+"' class='form-control form-control-sm' required=\"required\" "+disabledReklame+">\n" +
                                            "</div>"+
                                        "</div>";
                form +=                 "<div class=\"col-md-6\">\n" +
                                            "<div class=\"form-group\">"+
                                                "<label class=\"control-label\" >"+titleOmset+"</label>";
                if(entNamaBadan.getNbKDJenisWP().equals(""+AppSetting.TYPE_REPORT_ABT)){
                form +="                        <input TYPE='TEXT' id='"+FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_JUMLAM_OMZET]+"_ABT'  NAME='"+FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_JUMLAM_OMZET]+"_ABT' class='form-control form-control-sm calPajak totalvolume' VALUE='"+decimalFormat.format(jmlhOmset)+"' required='required'> \n";
                }else{
                form +="                        <input TYPE='TEXT' id='"+FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_JUMLAM_OMZET]+"'  NAME='"+FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_JUMLAM_OMZET]+"' class='form-control form-control-sm calPajak' VALUE='"+decimalFormat.format(jmlhOmset)+"' required='required' "+disabledReklame+"> \n";
                }
                form +=                         "</div>"+
                                        "</div>"+
                                    "</div>";
                if(entNamaBadan.getNbKDJenisWP().equals(""+AppSetting.TYPE_REPORT_ABT)){
                form +=             "<div class=\"form-row\">"+
                                        "<div class=\"col-md-12\">\n" +
                                            "<div class=\"form-group detailabt\">";
                form +=                         countAbt(jmlhOmset, entNamaBadan.getOID());
                form +=                     "</div>"+
                                        "</div>"+
                                    "</div>";
                }
                form +=             "<div class=\"form-row\">"+
                                        "<div class=\"col-md-6\">\n" +
                                            "<div class=\"form-group\">"+
                                                "<label class=\"control-label\">Jumlah Services</label>"+
                                                "<input TYPE='TEXT' id='"+FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_JUMLAM_SERVICE]+"'  NAME='IN_"+FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_JUMLAM_SERVICE]+"' class='form-control form-control-sm calPajak' VALUE='"+decimalFormat.format(services)+"' required='required' "+disabled+" "+disabledReklame+"> \n" +
                                            "</div>"+
                                        "</div>";
                form +=                 "<div class=\"col-md-6\">\n" +
                                            "<div class=\"form-group\">"+
                                                "<label class=\"control-label\" >Tarif</label>"+
                                                "<input TYPE='TEXT' id='"+FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_TARIF]+"'  NAME='"+FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_TARIF]+"' class='form-control form-control-sm' VALUE='"+tarif+"' required='required' readonly> \n" +
                                            "</div>"+
                                        "</div>"+
                                    "</div>"+
                                    "<div class=\"form-row\">";
                form +=                 "<div class=\"col-md-6\">\n" +
                                            "<div class=\"form-group\">"+
                                                "<label class=\"control-label\">Jumlah Pajak</label>"+
                                                "<input TYPE='TEXT' id='"+FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_JUMLAH_PAJAK]+"'  NAME='"+FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_JUMLAH_PAJAK]+"' class='form-control form-control-sm jmlpajak' VALUE='"+decimalFormat.format(Double.valueOf(data.get(PstESPTPD.fieldNames[PstESPTPD.FLD_JUMLAH_PAJAK])))+"' required='required' readonly> \n" +
                                            "</div>"+
                                        "</div>";
                form +=                 "<div class=\"col-md-6\">\n" +
                                            "<div class=\"form-group\">"+
                                                "<label class=\"control-label\" >Service Tax</label>"+
                                                "<input TYPE='TEXT' id='"+FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_SERVICE_TAX]+"'  NAME='"+FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_SERVICE_TAX]+"' class='form-control form-control-sm' VALUE='"+decimalFormat.format(Double.valueOf(data.get(PstESPTPD.fieldNames[PstESPTPD.FLD_SERVICE_TAX])))+"' required='required' readonly> \n" +
                                            "</div>"+
                                        "</div>"+
                                    "</div>"+
                                    "<div class=\"form-row\">";
                form +=                 "<div class=\"col-md-6\">\n" +
                                            "<div class=\"form-group\">"+
                                                "<label class=\"control-label\">Denda(<b><span id='n_denda' name=\"n_denda\"></span>%</b>)</label>"+
                                                "<input TYPE='TEXT' id='"+FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_DENDA]+"'  NAME='"+FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_DENDA]+"' class='form-control form-control-sm' VALUE='"+decimalFormat.format(Double.valueOf(data.get(PstESPTPD.fieldNames[PstESPTPD.FLD_DENDA])))+"' required='required' readonly> \n" +
                                            "</div>"+
                                        "</div>";
                form +=                 "<div class=\"col-md-6\">\n" +
                                            "<div class=\"form-group\">"+
                                                "<label class=\"control-label\" >Total Bayar</label>"+
                                                "<input TYPE='TEXT' id='"+FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_HARUS_DIBAYAR]+"'  NAME='"+FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_HARUS_DIBAYAR]+"' class='form-control form-control-sm hrsbayar' VALUE='"+decimalFormat.format(Double.valueOf(data.get(PstESPTPD.fieldNames[PstESPTPD.FLD_HARUS_DIBAYAR])))+"' required='required' readonly> \n" +
                                            "</div>"+
                                        "</div>"+
                                    "</div>"+
                                    "<div class=\"form-row\">";
                form +=                 "<div class=\"col-md-6\">\n" +
                                            "<div class=\"form-group\">"+
                                                "<label class=\"control-label\">Tanggal Bayar</label>"+
                                                "<input type=\"date\" class='form-control form-control-sm' id='tanggalBayar' name='tanggalBayar' value='"+date+"' >"+
                                            "</div>"+
                                        "</div>";
                form +=                 "<div class=\"col-md-6\">\n" +
                                            "<div class=\"form-group\">"+
                                            "</div>"+
                                        "</div>"+
                                    "</div>"+
                                //"</div>"+
                            "</div>"+
                        "</div>";
            }
            response.getWriter().print(form);
        }
        
        //edit laporan
        if(iCommand == 1346){
            String msgstring = "";
            ESPTPD entEsptpd = new ESPTPD();
            ESPTPD entEsptpdOld = new ESPTPD();
            //deleye tagihan di bank
            TagihanDelete tagihanDelete = new TagihanDelete();
            EchoTagihanDeleteById echoTagihanDeleteById = new EchoTagihanDeleteById();
            try{
                //get data old 
                long oidTagihan = FRMQueryString.requestLong(request, "kodeoid");
                Vector listlapor = PstESPTPD.list(0,0,"`KODE_ID_ESPTPD`="+oidTagihan+"","");
                if(listlapor.size()>0){
                    entEsptpdOld= (ESPTPD) listlapor.get(0);
                }
                
                String jenisWp = FRMQueryString.requestString(request, "jenisWp");
                String tglTx = FRMQueryString.requestString(request, "tanggalBayar");
                String Time = new SimpleDateFormat("HH:mm:ss").format(new Date());
                
                if(jenisWp.equals(""+AppSetting.TYPE_REPORT_REKLAME)){
                    JSONObject data = new JSONObject();
                    long skpdmainId = FRMQueryString.requestLong(request, "skpdmainid");
                    String getDataUpdate = ""+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_SKPD_MAIN_ID]+"="+skpdmainId;
                    JSONArray getData = PstReklameSkpdMain.getKodePajakByRekMain(0, 0, getDataUpdate, "");
                    if(getData.length()>0){
                        for (int i = 0; i < getData.length(); i++) {
                            data = (JSONObject) getData.get(i);
                            String msgEsptpd = updateTglTx(Long.valueOf(""+data.getString("KODESPTPD")), user, userid,tglTx+" "+Time);
                            if(msgEsptpd.equals(""+Command.UPDATE_SUCCES)){
                                msgstring = ""+Command.UPDATE_SUCCES;
                            }
                        }
                    }
                }else{
                    entEsptpd.setOID(Long.valueOf(FRMQueryString.requestString(request, "kodeoid")));
                    entEsptpd.setEMasaPajak(FRMQueryString.requestString(request, "edt_"+FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_MASA_PAJAK]));
                    entEsptpd.setETahunPajak(FRMQueryString.requestString(request, "edt_"+FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_TAHUN_PAJAK]));

                    DateFormat format1 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
                    //get time now
                    SimpleDateFormat formatter = new SimpleDateFormat("HH:mm:ss");  
                    Date date = new Date();
                    //get date
                    String  date_input = FRMQueryString.requestString(request,"FRM_FIELD_E_TGL_INPUT")+" "+formatter.format(date);
                    Date tanggalinput = format1.parse(date_input);
                    entEsptpd.setETglInput(tanggalinput);

                    if(jenisWp.equals(""+AppSetting.TYPE_REPORT_ABT)){
                        entEsptpd.setEJumlahOmzet(FRMQueryString.requestString(request, FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_JUMLAM_OMZET]+"_ABT"));
                    }else{
                        entEsptpd.setEJumlahOmzet(FRMQueryString.requestString(request, FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_JUMLAM_OMZET]));
                    }

                    entEsptpd.setEServiceTax(Double.valueOf(FRMQueryString.requestString(request, FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_SERVICE_TAX])));
                    entEsptpd.setEJumlahPajak(Double.valueOf(FRMQueryString.requestString(request, FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_JUMLAH_PAJAK])));
                    entEsptpd.setEDenda(Double.valueOf(FRMQueryString.requestString(request, FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_DENDA])));
                    entEsptpd.setEHarusBayar(Double.valueOf(FRMQueryString.requestString(request, FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_HARUS_DIBAYAR])));

                    String idesptpd = FRMQueryString.requestString(request, "kodeoid");
                    String masaPajakup = FRMQueryString.requestString(request, FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_MASA_PAJAK]);
                    String tahunPajakup = FRMQueryString.requestString(request, FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_TAHUN_PAJAK]);

                    //ubah jatuh tempo
                    String jthTempoNew= "";
                    int mothTempo = Integer.valueOf(entEsptpd.getEMasaPajak())+1;
                    int tahun = Integer.valueOf(entEsptpd.getETahunPajak());
                    if(mothTempo==13){
                        jthTempoNew = ""+(tahun+1)+"-01-01";
                    }else{
                        jthTempoNew = ""+entEsptpd.getETahunPajak()+"-"+mothTempo+"-01";
                    }
                    SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
                    Date jthTempo = dateFormat.parse(jthTempoNew);
                    Calendar calendar = Calendar.getInstance();  
                    calendar.setTime(jthTempo);  
                    calendar.add(Calendar.MONTH, 1);  
                    calendar.set(Calendar.DAY_OF_MONTH, 1);  
                    calendar.add(Calendar.DATE, -1);  
                    Date lastDayOfMonth = calendar.getTime(); 
                    entEsptpd.setJatuh_tempo(lastDayOfMonth);

                    //update no skpd
                    if(jenisWp.equals(""+AppSetting.TYPE_REPORT_ABT)){
                        String Nobulan = gnNumToRow(Integer.parseInt(entEsptpd.getEMasaPajak()));
                        String[] NoSkpd = entEsptpdOld.geteNoSktpd().split("/");
                        String newNoSkpd = "";
                        for (int i = 0; i < NoSkpd.length; i++) {
                            if(i==1){
                                newNoSkpd += Nobulan;
                            }else if(i == 4){
                                newNoSkpd += entEsptpd.getETahunPajak();
                            }else{
                                newNoSkpd += NoSkpd[i];
                            }
                            if(i+1 == NoSkpd.length){
                                newNoSkpd += "";
                            }else{
                                newNoSkpd += "/";
                            }
                        }
                        entEsptpd.seteNoSktpd(newNoSkpd);
                    }else if(jenisWp.equals(""+AppSetting.TYPE_REPORT_PARKIR) || jenisWp.equals(""+AppSetting.TYPE_REPORT_PENERANGAN_JALAN) || jenisWp.equals(""+AppSetting.TYPE_REPORT_PHR)){
                        String[] NoSkpd = entEsptpdOld.getENoSPTPD().split("/");
                        String newNoSkpd = "";
                        for (int i = 0; i < NoSkpd.length; i++) {
                            if(i == 2){
                                newNoSkpd += entEsptpd.getETahunPajak();
                            }else{
                                newNoSkpd += NoSkpd[i];
                            }
                            if(i+1 == NoSkpd.length){
                                newNoSkpd += "";
                            }else{
                                newNoSkpd += "/";
                            }
                        }
                        entEsptpd.setENoSPTPD(newNoSkpd);
                    }else{
                        entEsptpd.seteNoSktpd(entEsptpdOld.geteNoSktpd());
                        entEsptpd.setENoSPTPD(entEsptpdOld.getENoSPTPD());
                    }

                    //update on aplikasi
                    String msgEsptpd = updatelaporEsptpd(entEsptpd, user, userid);
                    String msgPayment = updatelaporPay(entEsptpd, user, userid,tglTx+" "+Time);
                    if(msgEsptpd.equals(""+Command.UPDATE_SUCCES) && msgPayment.equals(""+Command.UPDATE_SUCCES)){
                        msgstring = ""+Command.UPDATE_SUCCES;
                    }
                }
            }catch(Exception err){
                msgstring = err.getMessage();
            }
            response.getWriter().print(msgstring);
        }
        
        //auto payment
        if(iCommand == Command.AUTO_COMPLETE){
            String dataDwPayMent = "";
            String dataPayment = FRMQueryString.requestString(request, "dataPayment");
            String pajak = FRMQueryString.requestString(request, "pajak");
            if(!pajak.equals("")){
                String  wrPayment = "("+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_NPWPD]+" LIKE '%"+dataPayment+"%' OR "
                                    + ""+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_ID_ESPTPD]+" LIKE '%"+dataPayment+"%')";
                        wrPayment += " AND "+PstNamaBadan.TBL_NAMABADAN+"."+PstNamaBadan.fieldNames[PstNamaBadan.FLD_KODE_JENIS_WP]+"="+pajak+" ";
                        wrPayment += " AND view_e_sptpd.`KODE_ID_ESPTPD` NOT IN \n" +
                                    "(SELECT `NO_ID` \n" +
                                    "FROM `integrasi_pembayaran_phr_bank` bayar \n" +
                                    "INNER JOIN `view_e_sptpd` byr\n" +
                                    "ON bayar.`NO_ID` = byr.`KODE_ID_ESPTPD` WHERE byr.TYPE_PAJAK="+pajak+")\n";
                Vector Payment = PstViewBelumBayar.listAllBelumBayar(0, 5,wrPayment,"","");
                if(Payment.size()>0){
                    for (int i = 0; i < Payment.size(); i++) {
                        HashMap<String,String> data = (HashMap) Payment.get(i);
                        dataDwPayMent +="<li><center><button type='button' class='no-npwpd' id='getDataPaymnet' data-masa='"+Integer.parseInt(data.get("MASAPAJAK"))+"' data-tahun='"+data.get("TAHUNPAJAK")+"' data-npwpd='"+data.get("NPWPD")+"' value='"+data.get("KODEESPTPD")+"'>"+data.get("NPWPD")+" | "+data.get("KODEESPTPD")+"</button></center></li>";
                    }
                }else{
                    dataDwPayMent +="<li><center>Data Tidak Di Temukan</center></li>";
                }
            }else{
                dataDwPayMent +="<li><center>Data Kurang Lengkap</center></li>";
            }
            out.print(dataDwPayMent);
        }
        if(iCommand == 1612){
            String dataDwPayMent = "";
            String dataPayment = FRMQueryString.requestString(request, "dataPayment");
            String pajak = FRMQueryString.requestString(request, "pajak");
            long jnsUserPjk = FRMQueryString.requestLong(request, "jnsUserPjk");
            String  wrPayment = "("+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_NPWPD]+" LIKE '%"+dataPayment+"%' OR "
                                + ""+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_ID_ESPTPD]+" LIKE '%"+dataPayment+"%')";
                    if (jnsUserPjk !=0){
                        wrPayment += " AND `" + PstJenisPajak.TBL_JENIS_PAJAK+"`.`"+PstJenisPajak.fieldNames[PstJenisPajak.FLD_OID_JENIS]+"` = "+jnsUserPjk;
                    }
                    wrPayment += " AND view_e_sptpd.`KODE_ID_ESPTPD` NOT IN \n" +
                                "(SELECT `NO_ID` \n" +
                                "FROM `integrasi_pembayaran_phr_bank` bayar \n" +
                                "INNER JOIN `view_e_sptpd` byr\n" +
                                "ON bayar.`NO_ID` = byr.`KODE_ID_ESPTPD`)\n";
            Vector Payment = PstViewBelumBayar.listAllBelumBayar(0, 5,wrPayment,"","");
            if(Payment.size()>0){
                for (int i = 0; i < Payment.size(); i++) {
                    HashMap<String,String> data = (HashMap) Payment.get(i);
                    dataDwPayMent +="<li><center><button type='button' class='no-npwpd' id='getDataPaymnet' data-masa='"+Integer.parseInt(data.get("MASAPAJAK"))+"' data-tahun='"+data.get("TAHUNPAJAK")+"' data-npwpd='"+data.get("NPWPD")+"' value='"+data.get("KODEESPTPD")+"'>"+data.get("NPWPD")+" | "+data.get("KODEESPTPD")+"</button></center></li>";
                }
            }else{
                dataDwPayMent +="<li><center>Data Tidak Di Temukan</center></li>";
            }
            out.print(dataDwPayMent);
        }
        
        //delete 
        if(iCommand == Command.DELETE){
            String typeDel = FRMQueryString.requestString(request, "typeDel");
            String oidTagihan = FRMQueryString.requestString(request, "oidTagihan");
            String jenisPajak = FRMQueryString.requestString(request, "jenisPajak");
            if(typeDel.equals(""+Command.DELETE_TO_BANK)){
                String res = DeleteTagihanDiBank(oidTagihan, jenisPajak);
                out.print(res);
            }
        }
        
        //addd
        if(iCommand == Command.SAVE){
            String typeSave = FRMQueryString.requestString(request, "typeSave");
            String status = "";
            String respon = "";
            JSONObject data = new JSONObject();
            if(typeSave.equals(""+Command.ADD_PAYMENT)){
                long oid = 0;
                    String typeBayar = FRMQueryString.requestString(request, "typeBayar");
                    String tagihan = FRMQueryString.requestString(request, "tagihan");
                    String noTagihan = FRMQueryString.requestString(request, "noTagihan");
                    String tanggalTransaksi = FRMQueryString.requestString(request, "tanggalTransaksi");
                    String jenisPajak = FRMQueryString.requestString(request, "jenisPajak");
                    
                    String wrGetTAgihan = ""+PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_ID_ESPTPD]+"="+noTagihan+"";
                    PaymentAbtforAbtH paymentPhrforOpenPhr = new PaymentAbtforAbtH();
                    
                    Vector dataTagihan = PstESPTPD.listJoinNamaBadanHash(0, 0, wrGetTAgihan, "");
                    if(dataTagihan.size()>0){
                        try {
                            HashMap<String,String> getDataTagigan = (HashMap) dataTagihan.get(0);
                            String instansi = "";
                            if(getDataTagigan.get(PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_PAJAK]).equals(""+AppSetting.TYPE_REPORT_REKLAME)){
                                instansi = AppSetting.INSTANSI_REKLAME;
                            }else if(getDataTagigan.get(PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_PAJAK]).equals(""+AppSetting.TYPE_REPORT_ABT)){
                                instansi =  AppSetting.INSTANSI_ABT;
                            }else if(getDataTagigan.get(PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_PAJAK]).equals(""+AppSetting.TYPE_REPORT_PENERANGAN_JALAN)){
                                instansi = AppSetting.INSTANSI_JALAN;
                            }else if(getDataTagigan.get(PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_PAJAK]).equals(""+AppSetting.TYPE_REPORT_PARKIR)){
                                instansi = AppSetting.INSTANSI_PARKIR;
                            }else if(getDataTagigan.get(PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_PAJAK]).equals(""+AppSetting.TYPE_REPORT_PHR)){
                                instansi = AppSetting.INSTANSI_PHR;
                            }

                            SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
                            
                            paymentPhrforOpenPhr.setIdBank("1234");
                            paymentPhrforOpenPhr.setInstansi(instansi);
                            paymentPhrforOpenPhr.setNoId(noTagihan);
                            paymentPhrforOpenPhr.setNama(getDataTagigan.get(PstNamaBadan.fieldNames[PstNamaBadan.FLD_NAMA_BADAN]));
                            paymentPhrforOpenPhr.setTagihan(Double.valueOf(getDataTagigan.get(PstESPTPD.fieldNames[PstESPTPD.FLD_HARUS_DIBAYAR])));
                            paymentPhrforOpenPhr.setKetTagihan("-");
                            paymentPhrforOpenPhr.setTagihanLain(0);
                            paymentPhrforOpenPhr.setBiayaAdm(0);
                            paymentPhrforOpenPhr.setAlamat(getDataTagigan.get(PstNamaBadan.fieldNames[PstNamaBadan.FLD_ALAMAT_USAHA]));
                            paymentPhrforOpenPhr.setBulan(getDataTagigan.get(PstESPTPD.fieldNames[PstESPTPD.FLD_MASA_PAJAK]));
                            paymentPhrforOpenPhr.setTahun(getDataTagigan.get(PstESPTPD.fieldNames[PstESPTPD.FLD_TAHUN_PAJAK]));
                            paymentPhrforOpenPhr.setPokok(Double.valueOf(getDataTagigan.get(PstESPTPD.fieldNames[PstESPTPD.FLD_HARUS_DIBAYAR])));
                            paymentPhrforOpenPhr.setDenda(Double.valueOf(getDataTagigan.get(PstESPTPD.fieldNames[PstESPTPD.FLD_DENDA])));
                            paymentPhrforOpenPhr.setNpwpd(getDataTagigan.get(PstESPTPD.fieldNames[PstESPTPD.FLD_NPWPD]));
                            paymentPhrforOpenPhr.setJenis_usaha(getDataTagigan.get(PstNamaBadan.fieldNames[PstNamaBadan.FLD_JENIS_USAHA]));

                            String getJatuhTempo = getDataTagigan.get(PstESPTPD.fieldNames[PstESPTPD.FLD_JATUH_TEMPO]);
                            if(getJatuhTempo !=null){
                                Date jatuhTempo = formatter.parse(getDataTagigan.get(PstESPTPD.fieldNames[PstESPTPD.FLD_JATUH_TEMPO]));
                                paymentPhrforOpenPhr.setTglJatuhTemp(jatuhTempo);
                            }else{
                                paymentPhrforOpenPhr.setTglJatuhTemp(null);
                            }

                            //get date now
                            String Time = new SimpleDateFormat("HH:mm:ss").format(new Date());
                            Date dateNow = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(tanggalTransaksi+" "+Time);

                            paymentPhrforOpenPhr.setTglTransaksi(dateNow);
                            paymentPhrforOpenPhr.setStatusBayar(1);
                            paymentPhrforOpenPhr.setKdCab("");
                            paymentPhrforOpenPhr.setKdUser("");
                            paymentPhrforOpenPhr.setStatusReversal(0);
                            paymentPhrforOpenPhr.setType_Bayar(typeBayar);

                            try {
                                oid = PstPaymentAbtforAbtH.insertExcManualPay(paymentPhrforOpenPhr);
                            } catch (DBException ex) {
                                Logger.getLogger(sudahBayarAjax.class.getName()).log(Level.SEVERE, null, ex);
                            }

                            if(oid>0){
                                //delete data di bank
                                String ChekData = "00";
                                if(chekTagihanDiBank(noTagihan, jenisPajak).equals("00")){//chep apakah ada dibank atau tidak
                                    //delete tagihan di bank
                                    ChekData = DeleteTagihanDiBank(noTagihan, jenisPajak);
                                }
                                if(ChekData.equals("00")){
                                    status = "0";
                                    respon = "Berhasil Menambah Pembayaran";
                                }else{
                                    status = "1";
                                    respon = "Gagal Menghapus Pembayaran Di Bank";
                                    PstPaymentPhrforOpenPhr.deleteExc(oid);
                                }
                            }else{
                                status = "1";
                                respon = "Gagal Menambah Pembayaran";
                            }
                        } catch (ParseException ex) {
                            Logger.getLogger(sudahBayarAjax.class.getName()).log(Level.SEVERE, null, ex);
                        } catch (DBException ex) {
                            Logger.getLogger(sudahBayarAjax.class.getName()).log(Level.SEVERE, null, ex);
                        }
                    }
                    try {
                        data.put("status", status);
                        data.put("respon", respon);
                    } catch (JSONException ex) {
                        Logger.getLogger(sudahBayarAjax.class.getName()).log(Level.SEVERE, null, ex);
                    }
                out.print(""+data);
            }
        }
    }

    //list table sudah bayar
    public JSONObject listSdhBayarAbt (HttpServletRequest request, HttpServletResponse response,String user){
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
        
        String[] cols = {""+PstESPTPD.fieldNames[PstESPTPD.FLD_NPWPD]+"",
                        ""+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_TGLTRANSAKSI]+"", 
                        ""+PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_ID_ESPTPD]+"", 
                        ""+PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_LAPORAN]+"", 
                        ""+PstViewSudahBayar.fieldNames[PstViewSudahBayar.FLD_NAMA_BADAN]+"",
                        ""+PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_NAMA]+"",
                        ""+PstESPTPD.fieldNames[PstESPTPD.FLD_MASA_PAJAK]+"", 
                        ""+PstESPTPD.fieldNames[PstESPTPD.FLD_TAHUN_PAJAK]+"",
                        ""+PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_PAJAK]+"",
                        ""+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_TYPE_BAYAR]+"",
                        ""+PstESPTPD.fieldNames[PstESPTPD.FLD_JUMLAH_PAJAK]+"",
                        ""+PstESPTPD.fieldNames[PstESPTPD.FLD_DENDA]+"",
                        ""+PstESPTPD.fieldNames[PstESPTPD.FLD_HARUS_DIBAYAR]+"",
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
        
        String whereClause = " 1=1 ";
        if (this.searchTerm == null){
            if(!tglawal.equals("0") && !tglakhir.equals("0") && typeSearch.equals("1")){
                whereClause += " AND "+PstESPTPD.TBL_ESPTPD+".`TGL_INPUT` BETWEEN '"+tglawal+"' AND '"+tglakhir+" 23:59:59' "; 
            }               
        }else{
            whereClause +=" AND ("+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"."+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_TGLTRANSAKSI]+" like '%"+this.searchTerm+"%'";
            whereClause +=" or `"+PstNamaBadan.TBL_NAMABADAN+"`.`"+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NPWPD]+"` like '%"+this.searchTerm+"%'";
            whereClause +=" or `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_ID_ESPTPD]+"` like '%"+this.searchTerm+"%'";
            whereClause +=" or `"+PstJenisKetetapan.TBL_JENIS_KETETAPAN+"`.`"+PstJenisKetetapan.fieldNames[PstJenisKetetapan.FLD_JENIS_KETETAPAN_NAME]+"` like '%"+this.searchTerm+"%'";
            whereClause +=" or `"+PstNamaBadan.TBL_NAMABADAN+"`.`"+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NAMA_BADAN]+"` like '%"+this.searchTerm+"%'";
            whereClause +=" or `"+PstSubjenisusaha.TBL_SUBJENISUSAHA+"`.`"+PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_NAMA]+"` like '%"+this.searchTerm+"%'";
            whereClause +=" or `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_MASA_PAJAK]+"` like '%"+this.searchTerm+"%'";
            whereClause +=" or `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_TAHUN_PAJAK]+"` like '%"+this.searchTerm+"%'";
            whereClause +=" or `"+PstJenisPajak.TBL_JENIS_PAJAK+"`.`"+PstJenisPajak.fieldNames[PstJenisPajak.FLD_NAMA]+"` like '%"+this.searchTerm+"%'";
            whereClause +=" or `"+PstTypebayar.TBL_TYPEBAYAR+"`.`"+PstTypebayar.fieldNames[PstTypebayar.FLD_NAMA]+"` like '%"+this.searchTerm+"%'";
            whereClause +=" or `"+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"`.`"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_POKOK]+"` like '%"+this.searchTerm+"%'";
            whereClause +=" or `"+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"`.`"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_DENDA]+"` like '%"+this.searchTerm+"%'";
            whereClause +=" or `"+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"`.`"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_TAGIHAN]+"` like '%"+this.searchTerm+"%'";
            whereClause += ")";
            if(!tglawal.equals("0") && !tglakhir.equals("0") && typeSearch.equals("1")){
                whereClause += " And "+PstESPTPD.TBL_ESPTPD+".`TGL_INPUT` BETWEEN '"+tglawal+"' AND '"+tglakhir+" 23:59:59' "; 
            }
        }
        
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
        }if(typeBayar != "" ){
            WeCategory += " And "+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"."+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_TYPE_BAYAR]+"='"+typeBayar+"'";
        }
        
        WeCategory += " AND `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_STATUS_DOC]+"` <> 2";
        String wrJthTempo = typeSearch+","+jthBulan+","+jthTahun;
        
        int total = -1;
        Vector listViewSudahBayar = PstViewSudahBayar.listAllSudahBayar(0,0, WeCategory, "",wrJthTempo);
        total = listViewSudahBayar.size();
        
        try {
            result = getSdhBayarAbt(total, request,WeCategory);
        } catch(Exception ex){
            System.out.println(ex);
        }
       
       return result;
    }
    public JSONObject getSdhBayarAbt(int total, HttpServletRequest request,String whereClause) throws JSONException{
        int totalAfterFilter = total;
        JSONObject result = new JSONObject();
        JSONArray array = new JSONArray();
        String approot = request.getParameter("approot");
        String jthBulan = FRMQueryString.requestString(request,"schJthBulan");
        String jthTahun = FRMQueryString.requestString(request,"schJthTahun");
        String typeSearch = FRMQueryString.requestString(request,"typeSearch");
        
        String order ="";
        
        //format decimal
        String pattern = "###,###.###";
        DecimalFormat rupiah = new DecimalFormat(pattern);
        
        SimpleDateFormat unparseDate = new SimpleDateFormat("yyyy-MM-dd hh:mmm:ss");
        SimpleDateFormat formatDate = new SimpleDateFormat("yyyy-MM-dd");
        
        if (this.colOrder>=0){
            order += ""+colName+" "+dir+"";
        }
        
        String btnStlye = "style=\"width: 90%;margin: 0 0 5px 6px;\"";
        
        String wrJthTempo = typeSearch+","+jthBulan+","+jthTahun;
        Vector listViewSudahBayar = PstViewSudahBayar.listAllSudahBayar(start, amount,whereClause,order,wrJthTempo);
        String button= new String();
        int jumlah = 0;
        for (int i =0 ; i<=listViewSudahBayar.size()-1;i++){
            HashMap<String,String> data = (HashMap) listViewSudahBayar.get(i);
            
            button ="";
            JSONArray ja = new JSONArray(); 
            
            ja.put(data.get("NPWPD"));
            try {
                ja.put(formatDate.format(unparseDate.parse(""+data.get("TANGGAlBAYAR"))));
            } catch (ParseException ex) {
                Logger.getLogger(sudahBayarAjax.class.getName()).log(Level.SEVERE, null, ex);
            }
            
            ja.put(data.get("KODEESPTPD")+"");
            ja.put(data.get("TYPELAPORANNAMA"));
            ja.put(data.get("NAMABADAN"));
            ja.put(data.get("JENISUSAHA"));
            
            ja.put(indoMonth[Integer.parseInt(data.get("MASAPAJAK"))-1]);
            ja.put(data.get("TAHUNPAJAK"));
            ja.put(data.get("JENISPAJAK"));
            ja.put(data.get("TYPEBAYAR"));
            double jmlhPajak = Double.valueOf(data.get("JMLHSERVICES")) + Double.valueOf(data.get("JMLHPAJAK"));
            ja.put("Rp. "+rupiah.format(jmlhPajak));
            ja.put("Rp."+rupiah.format(Double.valueOf(""+data.get("DENDA"))));
            ja.put("Rp."+rupiah.format(Double.valueOf(""+data.get("JUMLAHBAYAR"))));
            
            button += ""+
                    "<div class=\"dropdown print\" id='print' style=\"float: left\">\n" +
                        "<button class=\"btn btn-success btn-sm dropdown-toggle\" type=\"button\" id=\"menu1\" data-toggle=\"dropdown\" style=\"right:10px;\" data-kategori=\"404\" data-approot=\"/dTaxintegration\" data-lampiran=\"1\" role=\"presentation\">Print\n" +
                        "</button>\n"+
                            "<ul class=\"dropdown-menu \" role=\"menu\" aria-labelledby=\"menu1\" style='position: absolute;margin-left:-288%;margin-top: -50%;'>\n";  
            button +=           "<li class=\"printLaporan\" "
                                        + "data-masa-pajak='"+data.get("MASAPAJAK")+"'"
                                        + "data-tahun-pajak='"+data.get("TAHUNPAJAK")+"' "
                                        + "data-npwpd='"+data.get("NPWPD")+"' "
                                        + "value='"+data.get("KODEESPTPD")+"' "
                                        + "data-kategori='6' "
                                        + "data-approot='/dTaxintegration'"
                                        + "data-lampiran='1'"
                                        + ">\n" +
                                    "<a role=\"menuitem\" tabindex=\"-1\" style='cursor:pointer;border:none;width:100%' class='btn btn-outline-success btn-sm' >\n" +
                                        "<i class=\"icon icon-print printLaporan\"></i> Cetak "+data.get("TYPELAPORANNAMA")+""+
                                    "</a>\n" +
                                "</li>\n";
            button +=   "</ul>"+
                    "</div>" ;
            
            button += 
                    "<div class=\"dropdown\" style=\"float: left;margin-left: 2px;\">\n" +
                        "<button class=\"btn btn-primary btn-sm dropdown-toggle\" type=\"button\" id=\"menu1\" data-toggle=\"dropdown\" data-masa-pajak=\"\" data-tahun-pajak=\"\" data-npwpd=\"\" data-idbadan=\"\" data-kategori=\"404\" data-approot=\"/dTaxintegration\" data-lampiran=\"1\" role=\"presentation\">\n" +
                            "Action"+
                        "</button>\n"+
                        "<ul class=\"dropdown-menu \" role=\"menu\" aria-labelledby=\"menu1\" style=\"position: absolute;margin-top: -50%;margin-left: -288%;\">\n";
            
            button +=       "<li>"+
                                "<button "+btnStlye+" type='button' class='btn btn-warning btn-sm btneditpelaporan' value='"+data.get("KODEESPTPD")+"' style=\"right:10px\" >Edit</button>"+
                            "</li>\n" ;
            
            button +=   "</ul>"+
                    "</div>" ;
            
            ja.put(button);
            array.put(ja);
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
    
    //list table sudah bayar
    public JSONObject listSdhBayarParkir(HttpServletRequest request, HttpServletResponse response,String user){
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
        
        String[] cols = {""+PstESPTPD.fieldNames[PstESPTPD.FLD_NPWPD]+"",
                        ""+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_TGLTRANSAKSI]+"", 
                        ""+PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_ID_ESPTPD]+"", 
                        ""+PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_LAPORAN]+"", 
                        ""+PstViewSudahBayar.fieldNames[PstViewSudahBayar.FLD_NAMA_BADAN]+"",
                        ""+PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_NAMA]+"",
                        ""+PstESPTPD.fieldNames[PstESPTPD.FLD_MASA_PAJAK]+"", 
                        ""+PstESPTPD.fieldNames[PstESPTPD.FLD_TAHUN_PAJAK]+"",
                        ""+PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_PAJAK]+"",
                        ""+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_TYPE_BAYAR]+"",
                        ""+PstESPTPD.fieldNames[PstESPTPD.FLD_JUMLAH_PAJAK]+"",
                        ""+PstESPTPD.fieldNames[PstESPTPD.FLD_DENDA]+"",
                        ""+PstESPTPD.fieldNames[PstESPTPD.FLD_HARUS_DIBAYAR]+"",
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
        
        String whereClause = " 1=1 ";
        if (this.searchTerm == null){
            if(!tglawal.equals("0") && !tglakhir.equals("0") && typeSearch.equals("1")){
                whereClause += " AND "+PstESPTPD.TBL_ESPTPD+".`TGL_INPUT` BETWEEN '"+tglawal+"' AND '"+tglakhir+" 23:59:59' "; 
            }               
        }else{
            whereClause +=" AND ("+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"."+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_TGLTRANSAKSI]+" like '%"+this.searchTerm+"%'";
            whereClause +=" or `"+PstNamaBadan.TBL_NAMABADAN+"`.`"+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NAMA_BADAN]+"` like '%"+this.searchTerm+"%'";
            whereClause +=" or `"+PstSubjenisusaha.TBL_SUBJENISUSAHA+"`.`"+PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_NAMA]+"` like '%"+this.searchTerm+"%'";
            whereClause +=" or `"+PstNamaBadan.TBL_NAMABADAN+"`.`"+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NPWPD]+"` like '%"+this.searchTerm+"%'";
            whereClause +=" or `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_MASA_PAJAK]+"` like '%"+this.searchTerm+"%'";
            whereClause +=" or `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_TAHUN_PAJAK]+"` like '%"+this.searchTerm+"%'";
            whereClause +=" or `"+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"`.`"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_POKOK]+"` like '%"+this.searchTerm+"%'";
            whereClause +=" or `"+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"`.`"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_DENDA]+"` like '%"+this.searchTerm+"%'";
            whereClause +=" or `"+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"`.`"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_TAGIHAN]+"` like '%"+this.searchTerm+"%'";
            whereClause +=" or `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_ID_ESPTPD]+"` like '%"+this.searchTerm+"%'";
            whereClause += ")";
            if(!tglawal.equals("0") && !tglakhir.equals("0") && typeSearch.equals("1")){
                whereClause += " And "+PstESPTPD.TBL_ESPTPD+".`TGL_INPUT` BETWEEN '"+tglawal+"' AND '"+tglakhir+" 23:59:59' "; 
            }
        }
        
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
        }if(typeBayar != "" ){
            WeCategory += " And "+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"."+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_TYPE_BAYAR]+"='"+typeBayar+"'";
        }
        
        WeCategory += " AND `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_STATUS_DOC]+"` <> 2";
        String wrJthTempo = typeSearch+","+jthBulan+","+jthTahun;
        
        int total = -1;
        Vector listViewSudahBayar = PstViewSudahBayar.listAllSudahBayar(0, 0,WeCategory,"",wrJthTempo);
        total = listViewSudahBayar.size();
       
        try {
            result = getSdhBayarParkir(total, request,WeCategory);
        } catch(Exception ex){
            System.out.println(ex);
        }
       
       return result;
    }
    public JSONObject getSdhBayarParkir(int total, HttpServletRequest request,String whereClause) throws JSONException{
        int totalAfterFilter = total;
        JSONObject result = new JSONObject();
        JSONArray array = new JSONArray();
        String approot = request.getParameter("approot");
        String jthBulan = FRMQueryString.requestString(request,"schJthBulan");
        String jthTahun = FRMQueryString.requestString(request,"schJthTahun");
        String typeSearch = FRMQueryString.requestString(request,"typeSearch");
        
        String order ="";
        
        //format decimal
        String pattern = "###,###.###";
        DecimalFormat rupiah = new DecimalFormat(pattern);
        
        SimpleDateFormat unparseDate = new SimpleDateFormat("yyyy-MM-dd hh:mmm:ss");
        SimpleDateFormat formatDate = new SimpleDateFormat("yyyy-MM-dd");
        
        if (this.colOrder>=0){
            order += ""+colName+" "+dir+"";
        }
        
        String btnStlye = "style=\"width: 90%;margin: 0 0 5px 6px;\"";
        
        String wrJthTempo = typeSearch+","+jthBulan+","+jthTahun;
        Vector listViewSudahBayar = PstViewSudahBayar.listAllSudahBayar(start, amount,whereClause,order,wrJthTempo);
        String button= new String();
        int jumlah = 0;
        for (int i =0 ; i<=listViewSudahBayar.size()-1;i++){
            HashMap<String,String> data = (HashMap) listViewSudahBayar.get(i);
            
            button ="";
            JSONArray ja = new JSONArray(); 
            
            ja.put(data.get("NPWPD"));
            try {
                ja.put(formatDate.format(unparseDate.parse(""+data.get("TANGGAlBAYAR"))));
            } catch (ParseException ex) {
                Logger.getLogger(sudahBayarAjax.class.getName()).log(Level.SEVERE, null, ex);
            }
            String statusRek = "";
            if(data.get("TYPEPAJAK").equals(""+AppSetting.TYPE_REPORT_REKLAME)){
                if(data.get("STATUSREK").equals("3")){
                    statusRek = "(Tutup)";
                }else if(data.get("STATUSREK").equals("1") || data.get("TYPELAPORAN").equals("1")){
                    statusRek = "(SKPDKB)";
                }else{
                    if(!String.valueOf(data.get("JNSPERMOHONANREK")).equals("")){
                        statusRek = "("+data.get("JNSPERMOHONANREK")+")";
                    }else{
                        String wrGetStatus = "`"+PstReklame_jbb.TBL_REKLAME_JBB+"`.`"+PstReklame_jbb.fieldNames[PstReklame_jbb.FLD_KODE_SKPD]+"` = "+data.get("KODEESPTPD")+" OR "
                                            + "`"+PstReklamedenda.TBL_REKLAMEDENDA+"`.`"+PstReklamedenda.fieldNames[PstReklamedenda.FLD_KODE_SKPD]+"` = "+data.get("KODEESPTPD");
                        Vector getStatus = PstESPTPD.listAllKetetapan(0, 0, wrGetStatus, "","");
                        for (int a =0 ; a<=getStatus.size()-1;a++){
                            HashMap<String,String> dataStatus = (HashMap) getStatus.get(a);
                            statusRek = "("+dataStatus.get("JNSPERMOHONANREK")+")";
                        }
                    }
                }
            }
            ja.put(data.get("KODEESPTPD")+" "+statusRek+"");
            ja.put(data.get("TYPELAPORANNAMA"));
            ja.put(data.get("NAMABADAN"));
            ja.put(data.get("JENISUSAHA"));
            
            ja.put(indoMonth[Integer.parseInt(data.get("MASAPAJAK"))-1]);
            ja.put(data.get("TAHUNPAJAK"));
            ja.put(data.get("JENISPAJAK"));
            ja.put(data.get("TYPEBAYAR"));
            double jmlhPajak = Double.valueOf(data.get("JMLHSERVICES")) + Double.valueOf(data.get("JMLHPAJAK"));
            ja.put("Rp. "+rupiah.format(jmlhPajak));
            ja.put("Rp."+rupiah.format(Double.valueOf(""+data.get("DENDA"))));
            ja.put("Rp."+rupiah.format(Double.valueOf(""+data.get("JUMLAHBAYAR"))));
            
            button += ""+
                    "<div class=\"dropdown print\" id='print' style=\"float: left\">\n" +
                        "<button class=\"btn btn-success btn-sm dropdown-toggle\" type=\"button\" id=\"menu1\" data-toggle=\"dropdown\" style=\"right:10px;\" data-kategori=\"404\" data-approot=\"/dTaxintegration\" data-lampiran=\"1\" role=\"presentation\">Print\n" +
                        "</button>\n"+
                            "<ul class=\"dropdown-menu \" role=\"menu\" aria-labelledby=\"menu1\" style='position: absolute;margin-left:-288%;margin-top: -50%;'>\n";  
                    button +=  "<li class=\"printLaporan\" "
                                        + "data-masa-pajak='"+data.get("MASAPAJAK")+"'"
                                        + "data-tahun-pajak='"+data.get("TAHUNPAJAK")+"' "
                                        + "data-npwpd='"+data.get("NPWPD")+"' "
                                        + "value='"+data.get("KODEESPTPD")+"' "
                                        + "data-kategori='6' "
                                        + "data-approot='/dTaxintegration'"
                                        + "data-lampiran='1'"
                                        + ">\n" +
                                    "<a role=\"menuitem\" tabindex=\"-1\" style='cursor:pointer;border:none;width:100%' class='btn btn-outline-success btn-sm' >\n" +
                                        "<i class=\"icon icon-print printLaporan\"></i> Cetak "+data.get("TYPELAPORANNAMA")+""+
                                    "</a>\n" +
                                "</li>\n";
            button +=   "</ul>"+
                    "</div>" ;
            
            button += 
                    "<div class=\"dropdown\" style=\"float: left;margin-left: 2px;\">\n" +
                        "<button class=\"btn btn-primary btn-sm dropdown-toggle\" type=\"button\" id=\"menu1\" data-toggle=\"dropdown\" data-masa-pajak=\"\" data-tahun-pajak=\"\" data-npwpd=\"\" data-idbadan=\"\" data-kategori=\"404\" data-approot=\"/dTaxintegration\" data-lampiran=\"1\" role=\"presentation\">\n" +
                            "Action"+
                        "</button>\n"+
                        "<ul class=\"dropdown-menu \" role=\"menu\" aria-labelledby=\"menu1\" style=\"position: absolute;margin-top: -50%;margin-left: -288%;\">\n";
            
            button +=       "<li>"+
                                "<button "+btnStlye+" type='button' class='btn btn-warning btn-sm btneditpelaporan' value='"+data.get("KODEESPTPD")+"' style=\"right:10px\" >Edit</button>"+
                            "</li>\n" ;
            
            ja.put(button);
            array.put(ja);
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
    
    //list table sudah bayar
    public JSONObject listSdhBayarJalan(HttpServletRequest request, HttpServletResponse response,String user){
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
        
        String[] cols = {""+PstESPTPD.fieldNames[PstESPTPD.FLD_NPWPD]+"",
                        ""+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_TGLTRANSAKSI]+"", 
                        ""+PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_ID_ESPTPD]+"", 
                        ""+PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_LAPORAN]+"", 
                        ""+PstViewSudahBayar.fieldNames[PstViewSudahBayar.FLD_NAMA_BADAN]+"",
                        ""+PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_NAMA]+"",
                        ""+PstESPTPD.fieldNames[PstESPTPD.FLD_MASA_PAJAK]+"", 
                        ""+PstESPTPD.fieldNames[PstESPTPD.FLD_TAHUN_PAJAK]+"",
                        ""+PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_PAJAK]+"",
                        ""+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_TYPE_BAYAR]+"",
                        ""+PstESPTPD.fieldNames[PstESPTPD.FLD_JUMLAH_PAJAK]+"",
                        ""+PstESPTPD.fieldNames[PstESPTPD.FLD_DENDA]+"",
                        ""+PstESPTPD.fieldNames[PstESPTPD.FLD_HARUS_DIBAYAR]+"",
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
        
        String whereClause = " 1=1 ";
        if (this.searchTerm == null){
            if(!tglawal.equals("0") && !tglakhir.equals("0") && typeSearch.equals("1")){
                whereClause += " AND "+PstESPTPD.TBL_ESPTPD+".`TGL_INPUT` BETWEEN '"+tglawal+"' AND '"+tglakhir+" 23:59:59' "; 
            }               
        }else{
            whereClause +=" AND ("+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"."+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_TGLTRANSAKSI]+" like '%"+this.searchTerm+"%'";
            whereClause +=" or `"+PstNamaBadan.TBL_NAMABADAN+"`.`"+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NAMA_BADAN]+"` like '%"+this.searchTerm+"%'";
            whereClause +=" or `"+PstSubjenisusaha.TBL_SUBJENISUSAHA+"`.`"+PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_NAMA]+"` like '%"+this.searchTerm+"%'";
            whereClause +=" or `"+PstNamaBadan.TBL_NAMABADAN+"`.`"+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NPWPD]+"` like '%"+this.searchTerm+"%'";
            whereClause +=" or `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_MASA_PAJAK]+"` like '%"+this.searchTerm+"%'";
            whereClause +=" or `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_TAHUN_PAJAK]+"` like '%"+this.searchTerm+"%'";
            whereClause +=" or `"+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"`.`"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_POKOK]+"` like '%"+this.searchTerm+"%'";
            whereClause +=" or `"+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"`.`"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_DENDA]+"` like '%"+this.searchTerm+"%'";
            whereClause +=" or `"+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"`.`"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_TAGIHAN]+"` like '%"+this.searchTerm+"%'";
            whereClause +=" or `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_ID_ESPTPD]+"` like '%"+this.searchTerm+"%'";
            whereClause += ")";
            if(!tglawal.equals("0") && !tglakhir.equals("0") && typeSearch.equals("1")){
                whereClause += " And "+PstESPTPD.TBL_ESPTPD+".`TGL_INPUT` BETWEEN '"+tglawal+"' AND '"+tglakhir+" 23:59:59' "; 
            }
        }
        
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
        }if(typeBayar != "" ){
            WeCategory += " And "+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"."+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_TYPE_BAYAR]+"='"+typeBayar+"'";
        }
        
        WeCategory += " AND `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_STATUS_DOC]+"` <> 2";
        String wrJthTempo = typeSearch+","+jthBulan+","+jthTahun;
        
        int total = -1;
        Vector listViewSudahBayar = PstViewSudahBayar.listAllSudahBayar(0, 0,WeCategory,"",wrJthTempo);
        total = listViewSudahBayar.size();
       
        try {
            result = getSdhBayarJalan(total, request,WeCategory);
        } catch(Exception ex){
            System.out.println(ex);
        }
       
       return result;
    }
    public JSONObject getSdhBayarJalan(int total, HttpServletRequest request,String whereClause) throws JSONException{
        int totalAfterFilter = total;
        JSONObject result = new JSONObject();
        JSONArray array = new JSONArray();
        String approot = request.getParameter("approot");
        String jthBulan = FRMQueryString.requestString(request,"schJthBulan");
        String jthTahun = FRMQueryString.requestString(request,"schJthTahun");
        String typeSearch = FRMQueryString.requestString(request,"typeSearch");
        
        String order ="";
        
        //format decimal
        String pattern = "###,###.###";
        DecimalFormat rupiah = new DecimalFormat(pattern);
        
        SimpleDateFormat unparseDate = new SimpleDateFormat("yyyy-MM-dd hh:mmm:ss");
        SimpleDateFormat formatDate = new SimpleDateFormat("yyyy-MM-dd");
        
        if (this.colOrder>=0){
            order += ""+colName+" "+dir+"";
        }
        
        String btnStlye = "style=\"width: 90%;margin: 0 0 5px 6px;\"";
        
        String wrJthTempo = typeSearch+","+jthBulan+","+jthTahun;
        Vector listViewSudahBayar = PstViewSudahBayar.listAllSudahBayar(start, amount,whereClause,order,wrJthTempo);
        String button= new String();
        int jumlah = 0;
        for (int i =0 ; i<=listViewSudahBayar.size()-1;i++){
            HashMap<String,String> data = (HashMap) listViewSudahBayar.get(i);
            
            button ="";
            JSONArray ja = new JSONArray(); 
            
            ja.put(data.get("NPWPD"));
            try {
                ja.put(formatDate.format(unparseDate.parse(""+data.get("TANGGAlBAYAR"))));
            } catch (ParseException ex) {
                Logger.getLogger(sudahBayarAjax.class.getName()).log(Level.SEVERE, null, ex);
            }
            String statusRek = "";
            if(data.get("TYPEPAJAK").equals(""+AppSetting.TYPE_REPORT_REKLAME)){
                if(data.get("STATUSREK").equals("3")){
                    statusRek = "(Tutup)";
                }else if(data.get("STATUSREK").equals("1") || data.get("TYPELAPORAN").equals("1")){
                    statusRek = "(SKPDKB)";
                }else{
                    if(!String.valueOf(data.get("JNSPERMOHONANREK")).equals("")){
                        statusRek = "("+data.get("JNSPERMOHONANREK")+")";
                    }else{
                        String wrGetStatus = "`"+PstReklame_jbb.TBL_REKLAME_JBB+"`.`"+PstReklame_jbb.fieldNames[PstReklame_jbb.FLD_KODE_SKPD]+"` = "+data.get("KODEESPTPD")+" OR "
                                            + "`"+PstReklamedenda.TBL_REKLAMEDENDA+"`.`"+PstReklamedenda.fieldNames[PstReklamedenda.FLD_KODE_SKPD]+"` = "+data.get("KODEESPTPD");
                        Vector getStatus = PstESPTPD.listAllKetetapan(0, 0, wrGetStatus, "","");
                        for (int a =0 ; a<=getStatus.size()-1;a++){
                            HashMap<String,String> dataStatus = (HashMap) getStatus.get(a);
                            statusRek = "("+dataStatus.get("JNSPERMOHONANREK")+")";
                        }
                    }
                }
            }
            ja.put(data.get("KODEESPTPD")+" "+statusRek+"");
            ja.put(data.get("TYPELAPORANNAMA"));
            ja.put(data.get("NAMABADAN"));
            ja.put(data.get("JENISUSAHA"));
            
            ja.put(indoMonth[Integer.parseInt(data.get("MASAPAJAK"))-1]);
            ja.put(data.get("TAHUNPAJAK"));
            ja.put(data.get("JENISPAJAK"));
            ja.put(data.get("TYPEBAYAR"));
            double jmlhPajak = Double.valueOf(data.get("JMLHSERVICES")) + Double.valueOf(data.get("JMLHPAJAK"));
            ja.put("Rp. "+rupiah.format(jmlhPajak));
            ja.put("Rp."+rupiah.format(Double.valueOf(""+data.get("DENDA"))));
            ja.put("Rp."+rupiah.format(Double.valueOf(""+data.get("JUMLAHBAYAR"))));
            
            button += ""+
                    "<div class=\"dropdown print\" id='print' style=\"float: left\">\n" +
                        "<button class=\"btn btn-success btn-sm dropdown-toggle\" type=\"button\" id=\"menu1\" data-toggle=\"dropdown\" style=\"right:10px;\" data-kategori=\"404\" data-approot=\"/dTaxintegration\" data-lampiran=\"1\" role=\"presentation\">Print\n" +
                        "</button>\n"+
                            "<ul class=\"dropdown-menu \" role=\"menu\" aria-labelledby=\"menu1\" style='position: absolute;margin-left:-288%;margin-top: -50%;'>\n";  
                    button +=  "<li class=\"printLaporan\" "
                                        + "data-masa-pajak='"+data.get("MASAPAJAK")+"'"
                                        + "data-tahun-pajak='"+data.get("TAHUNPAJAK")+"' "
                                        + "data-npwpd='"+data.get("NPWPD")+"' "
                                        + "value='"+data.get("KODEESPTPD")+"' "
                                        + "data-kategori='6' "
                                        + "data-approot='/dTaxintegration'"
                                        + "data-lampiran='1'"
                                        + ">\n" +
                                    "<a role=\"menuitem\" tabindex=\"-1\" style='cursor:pointer;border:none;width:100%' class='btn btn-outline-success btn-sm' >\n" +
                                        "<i class=\"icon icon-print printLaporan\"></i> Cetak "+data.get("TYPELAPORANNAMA")+""+
                                    "</a>\n" +
                                "</li>\n";
            button +=   "</ul>"+
                    "</div>" ;
            
            button += 
                    "<div class=\"dropdown\" style=\"float: left;margin-left: 2px;\">\n" +
                        "<button class=\"btn btn-primary btn-sm dropdown-toggle\" type=\"button\" id=\"menu1\" data-toggle=\"dropdown\" data-masa-pajak=\"\" data-tahun-pajak=\"\" data-npwpd=\"\" data-idbadan=\"\" data-kategori=\"404\" data-approot=\"/dTaxintegration\" data-lampiran=\"1\" role=\"presentation\">\n" +
                            "Action"+
                        "</button>\n"+
                        "<ul class=\"dropdown-menu \" role=\"menu\" aria-labelledby=\"menu1\" style=\"position: absolute;margin-top: -50%;margin-left: -288%;\">\n";
            
            button +=       "<li>"+
                                "<button "+btnStlye+" type='button' class='btn btn-warning btn-sm btneditpelaporan' value='"+data.get("KODEESPTPD")+"' style=\"right:10px\" >Edit</button>"+
                            "</li>\n" ;
            
            ja.put(button);
            array.put(ja);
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
    
    //list table sudah bayar
    public JSONObject listSdhBayarPhr(HttpServletRequest request, HttpServletResponse response,String user){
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
        String baseOn = FRMQueryString.requestString(request,"baseOn");
        String multisearch = FRMQueryString.requestString(request,"multisearch");
        
        String[] cols = {""+PstESPTPD.fieldNames[PstESPTPD.FLD_NPWPD]+"",
                        ""+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_TGLTRANSAKSI]+"", 
                        ""+PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_ID_ESPTPD]+"", 
                        ""+PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_LAPORAN]+"", 
                        ""+PstViewSudahBayar.fieldNames[PstViewSudahBayar.FLD_NAMA_BADAN]+"",
                        ""+PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_NAMA]+"",
                        ""+PstESPTPD.fieldNames[PstESPTPD.FLD_MASA_PAJAK]+"", 
                        ""+PstESPTPD.fieldNames[PstESPTPD.FLD_TAHUN_PAJAK]+"",
                        ""+PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_PAJAK]+"",
                        ""+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_TYPE_BAYAR]+"",
                        ""+PstESPTPD.fieldNames[PstESPTPD.FLD_JUMLAH_PAJAK]+"",
                        ""+PstESPTPD.fieldNames[PstESPTPD.FLD_DENDA]+"",
                        ""+PstESPTPD.fieldNames[PstESPTPD.FLD_HARUS_DIBAYAR]+"",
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
        
        String whereClause = " 1=1 ";
        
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
            whereClause +=" AND ("+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"."+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_TGLTRANSAKSI]+" like '%"+this.searchTerm+"%'";
            whereClause +=" or `"+PstNamaBadan.TBL_NAMABADAN+"`.`"+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NAMA_BADAN]+"` like '%"+this.searchTerm+"%'";
            whereClause +=" or `"+PstSubjenisusaha.TBL_SUBJENISUSAHA+"`.`"+PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_NAMA]+"` like '%"+this.searchTerm+"%'";
            whereClause +=" or `"+PstNamaBadan.TBL_NAMABADAN+"`.`"+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NPWPD]+"` like '%"+this.searchTerm+"%'";
            whereClause +=" or `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_MASA_PAJAK]+"` like '%"+this.searchTerm+"%'";
            whereClause +=" or `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_TAHUN_PAJAK]+"` like '%"+this.searchTerm+"%'";
            whereClause +=" or `"+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"`.`"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_POKOK]+"` like '%"+this.searchTerm+"%'";
            whereClause +=" or `"+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"`.`"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_DENDA]+"` like '%"+this.searchTerm+"%'";
            whereClause +=" or `"+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"`.`"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_TAGIHAN]+"` like '%"+this.searchTerm+"%'";
            whereClause +=" or `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_ID_ESPTPD]+"` like '%"+this.searchTerm+"%'";
            whereClause += ")";
            
            whereClause += perHari; 
        }
        
        String WeCategory = " "+whereClause;
        WeCategory +=" And "+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_PAJAK]+"="+AppSetting.TYPE_REPORT_PHR;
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
        }if(typeBayar != "" ){
            WeCategory += " And "+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"."+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_TYPE_BAYAR]+"='"+typeBayar+"'";
        }
        
        WeCategory += " AND `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_STATUS_DOC]+"` <> 2";
        String wrJthTempo = typeSearch+","+jthBulan+","+jthTahun;
        
        int total = -1;
        Vector listViewSudahBayar = PstViewSudahBayar.listAllSudahBayar(0, 0,WeCategory,"",wrJthTempo);
        total = listViewSudahBayar.size();
       
        try {
            result = getSdhBayarPhr(total, request,WeCategory);
        } catch(Exception ex){
            System.out.println(ex);
        }
       
       return result;
    }
    public JSONObject getSdhBayarPhr(int total, HttpServletRequest request,String whereClause) throws JSONException{
        int totalAfterFilter = total;
        JSONObject result = new JSONObject();
        JSONArray array = new JSONArray();
        String approot = request.getParameter("approot");
        String jthBulan = FRMQueryString.requestString(request,"schJthBulan");
        String jthTahun = FRMQueryString.requestString(request,"schJthTahun");
        String typeSearch = FRMQueryString.requestString(request,"typeSearch");
        
        String order ="";
        
        //format decimal
        String pattern = "###,###.###";
        DecimalFormat rupiah = new DecimalFormat(pattern);
        
        SimpleDateFormat unparseDate = new SimpleDateFormat("yyyy-MM-dd hh:mmm:ss");
        SimpleDateFormat formatDate = new SimpleDateFormat("yyyy-MM-dd");
        
        String btnStlye = "style=\"width: 90%;margin: 0 0 5px 6px;\"";
        
        if (this.colOrder>=0){
            order += ""+colName+" "+dir+"";
        }
        String wrJthTempo = typeSearch+","+jthBulan+","+jthTahun;
        Vector listViewSudahBayar = PstViewSudahBayar.listAllSudahBayar(start, amount,whereClause,order,wrJthTempo);
        String button= new String();
        int jumlah = 0;
        for (int i =0 ; i<=listViewSudahBayar.size()-1;i++){
            HashMap<String,String> data = (HashMap) listViewSudahBayar.get(i);
            
            button ="";
            JSONArray ja = new JSONArray(); 
            
            ja.put(data.get("NPWPD"));
            try {
                ja.put(formatDate.format(unparseDate.parse(""+data.get("TANGGAlBAYAR"))));
            } catch (ParseException ex) {
                Logger.getLogger(sudahBayarAjax.class.getName()).log(Level.SEVERE, null, ex);
            }
            String statusRek = "";
            if(data.get("TYPEPAJAK").equals(""+AppSetting.TYPE_REPORT_REKLAME)){
                if(data.get("STATUSREK").equals("3")){
                    statusRek = "(Tutup)";
                }else if(data.get("STATUSREK").equals("1") || data.get("TYPELAPORAN").equals("1")){
                    statusRek = "(SKPDKB)";
                }else{
                    if(!String.valueOf(data.get("JNSPERMOHONANREK")).equals("")){
                        statusRek = "("+data.get("JNSPERMOHONANREK")+")";
                    }else{
                        String wrGetStatus = "`"+PstReklame_jbb.TBL_REKLAME_JBB+"`.`"+PstReklame_jbb.fieldNames[PstReklame_jbb.FLD_KODE_SKPD]+"` = "+data.get("KODEESPTPD")+" OR "
                                            + "`"+PstReklamedenda.TBL_REKLAMEDENDA+"`.`"+PstReklamedenda.fieldNames[PstReklamedenda.FLD_KODE_SKPD]+"` = "+data.get("KODEESPTPD");
                        Vector getStatus = PstESPTPD.listAllKetetapan(0, 0, wrGetStatus, "","");
                        for (int a =0 ; a<=getStatus.size()-1;a++){
                            HashMap<String,String> dataStatus = (HashMap) getStatus.get(a);
                            statusRek = "("+dataStatus.get("JNSPERMOHONANREK")+")";
                        }
                    }
                }
            }
            ja.put(data.get("KODEESPTPD")+" "+statusRek+"");
            ja.put(data.get("TYPELAPORANNAMA"));
            ja.put(data.get("NAMABADAN"));
            ja.put(data.get("JENISUSAHA"));
            
            ja.put(indoMonth[Integer.parseInt(data.get("MASAPAJAK"))-1]);
            ja.put(data.get("TAHUNPAJAK"));
            ja.put(data.get("JENISPAJAK"));
            ja.put(data.get("TYPEBAYAR"));
            double jmlhPajak = Double.valueOf(data.get("JMLHSERVICES")) + Double.valueOf(data.get("JMLHPAJAK"));
            ja.put("Rp. "+rupiah.format(jmlhPajak));
            ja.put("Rp."+rupiah.format(Double.valueOf(""+data.get("DENDA"))));
            ja.put("Rp."+rupiah.format(Double.valueOf(""+data.get("JUMLAHBAYAR"))));
            
            button += ""+
                    "<div class=\"dropdown print\" id='print' style=\"float: left\">\n" +
                        "<button class=\"btn btn-success btn-sm dropdown-toggle\" type=\"button\" id=\"menu1\" data-toggle=\"dropdown\" style=\"right:10px;\" data-kategori=\"404\" data-approot=\"/dTaxintegration\" data-lampiran=\"1\" role=\"presentation\">Print\n" +
                        "</button>\n"+
                        "<ul class=\"dropdown-menu \" role=\"menu\" aria-labelledby=\"menu1\" style='position: absolute;margin-left:-288%;margin-top: -50%;'>\n";  
                        
            button +=       "<li class=\"printLaporan\" "
                                    + "data-masa-pajak='"+data.get("MASAPAJAK")+"'"
                                    + "data-tahun-pajak='"+data.get("TAHUNPAJAK")+"' "
                                    + "data-npwpd='"+data.get("NPWPD")+"' "
                                    + "value='"+data.get("KODEESPTPD")+"' "
                                    + "data-kategori='6' "
                                    + "data-approot='/dTaxintegration'"
                                    + "data-lampiran='1'"
                                    + ">\n" +
                                "<a role=\"menuitem\" tabindex=\"-1\" style='cursor:pointer;border:none;width:100%' class='btn btn-outline-success btn-sm' >\n" +
                                    "<i class=\"icon icon-print printLaporan\"></i> Cetak "+data.get("TYPELAPORANNAMA")+""+
                                "</a>\n" +
                            "</li>\n";
            button +=   "</ul>"+
                    "</div>" ;
            
            button += 
                    "<div class=\"dropdown\" style=\"float: left;margin-left: 2px;\">\n" +
                        "<button class=\"btn btn-primary btn-sm dropdown-toggle\" type=\"button\" id=\"menu1\" data-toggle=\"dropdown\" data-masa-pajak=\"\" data-tahun-pajak=\"\" data-npwpd=\"\" data-idbadan=\"\" data-kategori=\"404\" data-approot=\"/dTaxintegration\" data-lampiran=\"1\" role=\"presentation\">\n" +
                            "Action"+
                        "</button>\n"+
                        "<ul class=\"dropdown-menu \" role=\"menu\" aria-labelledby=\"menu1\" style=\"position: absolute;margin-top: -50%;margin-left: -288%;\">\n";
            
            button +=       "<li>"+
                                "<button "+btnStlye+" type='button' class='btn btn-warning btn-sm btneditpelaporan' value='"+data.get("KODEESPTPD")+"' style=\"right:10px\" >Edit</button>"+
                            "</li>\n" ;
            
            button +=   "</ul>"+
                    "</div>" ;
//                    + "<ul class=\"dropdown-menu \" role=\"menu\" aria-labelledby=\"menu1\" style=\"position: absolute;top:-10%;margin-left:-200%\">\n"
//                    + "<li class='printLaporan' data-masa-pajak='"+viewSudahBayar.getMASA_PAJAK()+"'"
//                    + "data-tahun-pajak='"+viewSudahBayar.getTAHUN_PAJAK()+"' "
//                    + "data-npwpd='"+viewSudahBayar.getNPWPD()+"' "
//                    + "data-idbadan='"+viewSudahBayar.getKODE_ID_ESPTPD()+"' "
//                    + "data-kategori='"+kategori+"' "
//                    + "data-approot='/dTaxintegration'"
//                    + "data-lampiran='1'"
//                    + "role=\"presentation\"><a role=\"menuitem\" tabindex=\"-1\" style='cursor:pointer'>"
//                    + "<i class=\"icon icon-print\"></i> Cetak Lampiran 1</a></li></div>" ;
            ja.put(button);
            array.put(ja);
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
    
    
    //    update laporan
    public synchronized String updatelaporEsptpd(ESPTPD entEsptpd,String user,String userid){
        String msgstatus = "";
        try {
            Vector listESPTPD = PstESPTPD.list(0, 0, "KODE_ID_ESPTPD='"+entEsptpd.getOID()+"'", "");
            if(listESPTPD.size()>0){
                try{
                    ESPTPD updateDenda = (ESPTPD)listESPTPD.get(0);
                    updateDenda.setOID(entEsptpd.getOID());
                    updateDenda.setEMasaPajak(entEsptpd.getEMasaPajak());
                    updateDenda.setETahunPajak(entEsptpd.getETahunPajak());
                    updateDenda.setETglInput(entEsptpd.getETglInput());
                    updateDenda.setEJumlahOmzet(entEsptpd.getEJumlahOmzet());
                    updateDenda.seteJumlahService(entEsptpd.getEServiceTax());
                    updateDenda.setEJumlahPajak(entEsptpd.getEJumlahPajak());
                    updateDenda.setEDenda(entEsptpd.getEDenda());
                    updateDenda.setEHarusBayar(entEsptpd.getEHarusBayar());
                    updateDenda.seteNoSktpd(entEsptpd.geteNoSktpd());
                    updateDenda.setENoSPTPD(entEsptpd.getENoSPTPD());
                    updateDenda.setJatuh_tempo(entEsptpd.getJatuh_tempo());
                    long oid = PstESPTPD.updatemasapajak(updateDenda,user,userid);
                    if(oid==0){
                        msgstatus = ""+Command.UPDATE_SUCCES;
                        
                        String ditail = "Masa Pajak : "+entEsptpd.getEMasaPajak()+" | Tahun Pajak : "+entEsptpd.getETahunPajak()+" | Jumlah Omset="+entEsptpd.getEJumlahOmzet()+" | Jumlah Services="+entEsptpd.geteJumlahService();
                        String urlaction = "http://localhost:8080/dTaxintegration/PelaporanPajakHandler?command=1346&kodeoid="+entEsptpd.getOID()+"&username="+user+"&userid="+userid+"";
                        log_office logSysHistory = new log_office();
                        logSysHistory.updatetLog( entEsptpd.getOID(), ditail, TBL_ESPTPD, user, urlaction, Long.parseLong(userid));
                    }
                }catch(Exception ec){
                }
            }
        } catch (Exception ex) {
             System.out.println(ex);
        }
        return msgstatus;
    }
    
    //update laporan
    //update pajak
    public synchronized String updatelaporPay(ESPTPD entEsptpd,String user,String userid,String tglTx){
        String msgstatus = "";
        try {
            String wrPayment = ""+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_NOID]+"='"+entEsptpd.getOID()+"'";
            Vector listPayment = PstPaymentPhrforOpenPhr.list(0, 0, wrPayment, "");
            if(listPayment.size()>0){
                try{
                    PaymentPhrforOpenPhr updateLaporan = new PaymentPhrforOpenPhr();
                    updateLaporan.setOID(entEsptpd.getOID());
                    updateLaporan.setBulan(entEsptpd.getEMasaPajak());
                    updateLaporan.setTahun(entEsptpd.getETahunPajak());
                    updateLaporan.setTagihan(entEsptpd.getEHarusBayar());
                    updateLaporan.setPokok(entEsptpd.getEHarusBayar());
                    updateLaporan.setDenda(entEsptpd.getEDenda());
                    Date tglTransaksi = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(tglTx);
                    updateLaporan.setTglTransaksi(tglTransaksi);
                    long oid = PstESPTPD.updateLaporanPayment(updateLaporan,user,userid);
                    if(oid==0){
                        msgstatus = ""+Command.UPDATE_SUCCES;
                        
                        String ditail = "Masa Pajak : "+entEsptpd.getEMasaPajak()+" | Tahun Pajak : "+entEsptpd.getETahunPajak()+" | Jumlah Omset="+entEsptpd.getEJumlahOmzet()+" | Jumlah Services="+entEsptpd.geteJumlahService();
                        String urlaction = "http://localhost:8080/dTaxintegration/PelaporanPajakHandler?command=1346&kodeoid="+entEsptpd.getOID()+"&username="+user+"&userid="+userid+"";
                        log_office logSysHistory = new log_office();
                        logSysHistory.updatetLog( entEsptpd.getOID(), ditail, TBL_ESPTPD, user, urlaction, Long.parseLong(userid));
                    }
                }catch(Exception ec){
                }
            }
        } catch (Exception ex) {
             System.out.println(ex);
        }
        return msgstatus;
    }
    
    //update only tgl bayar
    //untuk reklame
    public synchronized String updateTglTx(Long KodeSptpd,String user,String userid,String tglTx){
        String msgstatus = "";
        try {
            String wrPayment = ""+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_NOID]+"='"+KodeSptpd+"'";
            Vector listPayment = PstPaymentPhrforOpenPhr.list(0, 0, wrPayment, "");
            if(listPayment.size()>0){
                try{
                    PaymentPhrforOpenPhr updateLaporan = new PaymentPhrforOpenPhr();
                    Date tglTransaksi = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(tglTx);
                    updateLaporan.setOID(KodeSptpd);
                    updateLaporan.setTglTransaksi(tglTransaksi);
                    long oid = PstESPTPD.updatePayTglTx(updateLaporan,user,userid);
                    if(oid==0){
                        msgstatus = ""+Command.UPDATE_SUCCES;
                        
                        String ditail = "Tanggal Bayar = "+updateLaporan.getTglTransaksi();
                        String urlaction = "E-TAXU-new/"+AppSetting.MASTER_FOLDER+"/wp-reklame-sudah-bayar.jsp";
                        log_office logSysHistory = new log_office();
                        logSysHistory.updatetLog(KodeSptpd, ditail, TBL_ESPTPD, user, urlaction, Long.parseLong(userid));
                    }
                }catch(Exception ec){
                }
            }
        } catch (Exception ex) {
             System.out.println(ex);
        }
        return msgstatus;
    }
    
    //hitung besar denda
    public double denda_perbln(int tempo_bulan,int bts_tahun){
        int bts_bulan = tempo_bulan;
        int tahun = 12;
        int persenDenda = 2;
        
        Vector listViewSysProp = PstSystemProperty.list(0, 0, "`SYSPROP_ID`=504404721012714166", ""); 
        systemProperty = (SystemProperty) listViewSysProp.get(0);
    
        int tglBatasDenda = Integer.parseInt(systemProperty.getValue());

        Calendar cal = Calendar.getInstance();
        cal.setTime(new Date());
        int nowDate = cal.get(Calendar.DATE);
        int currentYear = cal.get(Calendar.YEAR);
        int month = cal.get(Calendar.MONTH);

        int nowMonth = month+1;

        int totTahun = (currentYear - bts_tahun)*tahun;
        //alert(totTahun);
        int totBulan = (totTahun - bts_bulan) + nowMonth;
        
        if(nowDate < tglBatasDenda){
            totBulan=totBulan-1;
        }
        int totPersenDenda = totBulan*2; 
        //alert(totPersenDenda);
        //maksimal denda 48%
        
        String min = String.valueOf(totPersenDenda);
        String[] dendas = min.split("");
        
//        if (nowMonth<=tempo_bulan || currentYear<bts_tahun) {
//            totPersenDenda = 0;
//        }
        
        if (totPersenDenda>=48){totPersenDenda = 48;}
        return totPersenDenda;
    }
    
    /***
     * chek tagihan apakah ada di sisi bank
     * @param noTagihan
     * @param jenisPajak
     * @return 
     */
    public synchronized String chekTagihanDiBank(String noTagihan,String jenisPajak){
        System.out.println("No.Tagihan : "+noTagihan+" & Jenis Pajak : "+jenisPajak);
        String res ="";
        InqueryProses inqueryProses = new InqueryProses();
        if(jenisPajak.equals(""+AppSetting.TYPE_REPORT_REKLAME)){
            inqueryProses.setsUser(AppSetting.USERNAME_REKLAME);
            inqueryProses.setsPassword(AppSetting.PWD_REKLAME);
            inqueryProses.setsInstansi(AppSetting.INSTANSI_REKLAME);
        }else if(jenisPajak.equals(""+AppSetting.TYPE_REPORT_ABT)){
            inqueryProses.setsUser(AppSetting.USERNAME_ABT);
            inqueryProses.setsPassword(AppSetting.PWD_ABT);
            inqueryProses.setsInstansi(AppSetting.INSTANSI_ABT);
        }else if(jenisPajak.equals(""+AppSetting.TYPE_REPORT_PENERANGAN_JALAN)){
            inqueryProses.setsUser(AppSetting.USERNAME_JALAN);
            inqueryProses.setsPassword(AppSetting.PWD_JALAN);
            inqueryProses.setsInstansi(AppSetting.INSTANSI_JALAN);
        }else if(jenisPajak.equals(""+AppSetting.TYPE_REPORT_PARKIR)){
            inqueryProses.setsUser(AppSetting.USERNAME_PARKIR);
            inqueryProses.setsPassword(AppSetting.PWD_PARKIR);
            inqueryProses.setsInstansi(AppSetting.INSTANSI_PARKIR);
        }
        inqueryProses.setsNoId(noTagihan);
        inqueryProses.setsNoInvoice("");
        EchoLaporanPayment echoLaporanPayment = new EchoLaporanPayment();
        System.out.println(inqueryProses);
        res = echoLaporanPayment.chekTaggihan(inqueryProses);
        return res;
    }
    
    /***
     * menghapus tagihan pada sisi bank
     * @param noTagihan
     * @param jenisPajak
     * @return 
     */
    public synchronized String DeleteTagihanDiBank(String noTagihan,String jenisPajak){
        String res ="";
        TagihanDelete inqueryProses = new TagihanDelete();
        if(jenisPajak.equals(""+AppSetting.TYPE_REPORT_REKLAME)){
            inqueryProses.setsUser(AppSetting.USERNAME_REKLAME);
            inqueryProses.setsPassword(AppSetting.PWD_REKLAME);
            inqueryProses.setsInstansi(AppSetting.INSTANSI_REKLAME);
        }else if(jenisPajak.equals(""+AppSetting.TYPE_REPORT_ABT)){
            inqueryProses.setsUser(AppSetting.USERNAME_ABT);
            inqueryProses.setsPassword(AppSetting.PWD_ABT);
            inqueryProses.setsInstansi(AppSetting.INSTANSI_ABT);
        }else if(jenisPajak.equals(""+AppSetting.TYPE_REPORT_PENERANGAN_JALAN)){
            inqueryProses.setsUser(AppSetting.USERNAME_JALAN);
            inqueryProses.setsPassword(AppSetting.PWD_JALAN);
            inqueryProses.setsInstansi(AppSetting.INSTANSI_JALAN);
        }else if(jenisPajak.equals(""+AppSetting.TYPE_REPORT_PARKIR)){
            inqueryProses.setsUser(AppSetting.USERNAME_PARKIR);
            inqueryProses.setsPassword(AppSetting.PWD_PARKIR);
            inqueryProses.setsInstansi(AppSetting.INSTANSI_PARKIR);
        }
        inqueryProses.setsNoId(noTagihan);
        EchoTagihanDeleteById echoTagihanDeleteById = new EchoTagihanDeleteById();
        res = echoTagihanDeleteById.action(inqueryProses);
        return res;
    }
    
    public String gnNumToRow(int bil){
        String hasil = "";
        //String[] lambang={“M”,”CM”,”D”,”ID”,””};
        //while(bil>0);
        do //for(int i=1;i<=(bil+1);i++)
        {
            if (bil >= 1000) {
                hasil += "M";
                bil = bil - 1000;
            } else if (bil >= 900) {
                hasil += "CM";
                bil = bil - 900;
            } else if (bil >= 500) {
                hasil += "D";
                bil = bil - 500;
            } else if (bil >= 400) {
                hasil += "CD";
                bil = bil - 400;
            } else if (bil >= 100) {
                hasil += "C";
                bil = bil - 100;
            } else if (bil >= 90) {
                hasil += "XC";
                bil = bil - 90;
            } else if (bil >= 50) {
                hasil += "L";
                bil = bil - 50;
            } else if (bil >= 40) {
                hasil += "XL";
                bil = bil - 40;
            } else if (bil >= 10) {
                hasil += "X";
                bil = bil - 10;
            } else if (bil >= 9) {
                hasil += "IX";
                bil = bil - 9;
            } else if (bil >= 5) {
                hasil += "V";
                bil = bil - 5;
            } else if (bil >= 4) {
                hasil += "IV";
                bil = bil - 4;
            } else if (bil >= 1) {
                hasil += "I";
                bil = bil - 1;
            }
        } 
        while (bil > 0);
        hasil += "";
        return hasil;
    }
    
    public String countAbt(double abtVal, long badanId){
        String dataHtml = "";
        
        String data = "";
        NamaBadan entBadan = new NamaBadan();
        AbtMasterMain entAbtMasterMain = new AbtMasterMain();
        ABTMasterDetail entABTMasterDetail = new ABTMasterDetail();
        double valtmp = 0.0;
        String patterns = "###,###.###";
        DecimalFormat rupiah = new DecimalFormat(patterns);
        double total = 0.0;
        double pajak = 0.0;
            
        data+="<table border=\"1\" width='100%'>"+
                "<tr>\n" +
                    "<td>Range</td>\n" +
                    "<td>Volume</td>\n" +
                    "<td>Tarif</td>\n" +
                    "<td>NPAT</td>\n" +
                "</tr>\n";
        Vector listgetabtjenis = PstNamaBadan.list(0, 0, PstNamaBadan.fieldNames[PstNamaBadan.FLD_BADAN_ID]+"="+badanId+"", "");
        if (listgetabtjenis.size() > 0) {
            entBadan = (NamaBadan) listgetabtjenis.get(0);
            //get range
            Vector listtypeabt = PstAbtMasterMain.list(0, 0, PstAbtMasterMain.fieldNames[PstAbtMasterMain.FLD_ABT_JANGKAUAN]+"="+entBadan.getAbtJenisId()+"", "");
            for (int i =0 ; i<=listtypeabt.size()-1;i++){
                entAbtMasterMain = (AbtMasterMain) listtypeabt.get(i);
                //get tarif
                Vector listtarif = PstABTMasterDetail.list(0, 0, PstABTMasterDetail.fieldNames[PstABTMasterDetail.FLD_ABT_MAIN_ID]+"="+entAbtMasterMain.getOID()+" AND "+PstABTMasterDetail.fieldNames[PstABTMasterDetail.FLD_USAHA_ID]+"="+entBadan.getNbJenisUsaha()+"", "");
                entABTMasterDetail = (ABTMasterDetail) listtarif.get(0);
                //50 <= 600, 500 <= 600:100, 1000 <= 600
                if(entAbtMasterMain.getRANGE_END() <= abtVal){
                    if(entAbtMasterMain.getRANGE_END() != 0){
        data += "<tr>"+
                    "<td>"+entAbtMasterMain.getRANGE_START()+"s/d"+entAbtMasterMain.getRANGE_END()+"</td>"+
                    "<td>"+(entAbtMasterMain.getRANGE_END()-valtmp)+"</td>"+
                    "<td>"+entABTMasterDetail.getAbtTarif()+"</td>"+"<td>"+rupiah.format(((entAbtMasterMain.getRANGE_END()-valtmp)*entABTMasterDetail.getAbtTarif()))+"</td>"+
                "</tr>";
                                
                        total += ((entAbtMasterMain.getRANGE_END()-valtmp)*entABTMasterDetail.getAbtTarif());
                        valtmp = entAbtMasterMain.getRANGE_END();
                    }else {
                        if((abtVal-valtmp) == 0){
                            break;
                        }else{
        data +="<tr>"+
                    "<td> > "+entAbtMasterMain.getRANGE_START()+"</td>"+
                    "<td>"+(abtVal-valtmp)+"</td>"+
                    "<td>"+entABTMasterDetail.getAbtTarif()+"</td>"+
                    "<td>"+rupiah.format(((abtVal-valtmp)*entABTMasterDetail.getAbtTarif()))+"</td>"+
               "</tr>";
                            total += ((abtVal-valtmp)*entABTMasterDetail.getAbtTarif());
                            break;
                        }
                    }
                } else {
                    if((abtVal-valtmp) == 0){
                        break;
                    }else{
        data += "<tr>"+
                    "<td>"+entAbtMasterMain.getRANGE_START()+"s/d"+entAbtMasterMain.getRANGE_END()+"</td>"+
                    "<td>"+(abtVal-valtmp)+"</td>"+
                    "<td>"+entABTMasterDetail.getAbtTarif()+"</td>"+
                    "<td>"+rupiah.format(((abtVal-valtmp)*entABTMasterDetail.getAbtTarif()))+"</td>"+
                "</tr>";
                        total += ((abtVal-valtmp)*entABTMasterDetail.getAbtTarif());
                        break;
                    }
                }
                        
            }
        }else{

        }
                data +="\n" +
                "<tr>\n" +
                    "<td colspan=\"3\">Total</td>\n" +
                    "<td colspan=\"\">"+rupiah.format(total)+"</td>\n" +
                    "</tr>\n"+
                "</table>";
                
                pajak = (total*20)/100;
        dataHtml = data;
        return dataHtml;
    }
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
        int iCommand = Integer.parseInt(request.getParameter("command"));
        if (iCommand==Command.LOAD){
            int table = Integer.parseInt(request.getParameter("table"));
            if (table==2){
                //load View sudah bayar
                JSONObject result = new JSONObject();
                String user = request.getParameter("user");
                
                result = listSdhBayarAbt(request, response,user);
                response.setContentType("application/json");
                response.setHeader("Cache-Control", "no-store");
                PrintWriter out = response.getWriter();
                out.print(result);
            }else if (table==3){
                //load View sudah bayar
                JSONObject result = new JSONObject();
                String user = request.getParameter("user");
                
                result = listSdhBayarParkir(request, response,user);
                response.setContentType("application/json");
                response.setHeader("Cache-Control", "no-store");
                PrintWriter out = response.getWriter();
                out.print(result);
            }else if (table==4){
                //load View sudah bayar
                JSONObject result = new JSONObject();
                String user = request.getParameter("user");
                
                result = listSdhBayarJalan(request, response,user);
                response.setContentType("application/json");
                response.setHeader("Cache-Control", "no-store");
                PrintWriter out = response.getWriter();
                out.print(result);
            }else if (table==5){
                //load View sudah bayar
                JSONObject result = new JSONObject();
                String user = request.getParameter("user");
                
                result = listSdhBayarPhr(request, response,user);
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
