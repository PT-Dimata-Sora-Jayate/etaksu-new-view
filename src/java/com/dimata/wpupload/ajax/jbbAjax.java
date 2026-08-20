/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.dimata.wpupload.ajax;

import com.dimata.abt_pdam.entity.jenisPajak.JenisPajak;
import com.dimata.abt_pdam.entity.jenisPajak.PstJenisPajak;
import com.dimata.common.entity.system.PstSystemProperty;
import com.dimata.dtaxintegration.entity.inquery.InqueryProses;
import com.dimata.dtaxintegration.entity.payment.PaymentAbtforAbtH;
import com.dimata.dtaxintegration.entity.payment.PstPaymentPhrforOpenPhr;
import com.dimata.dtaxintegration.entity.payment.PstPaymentPhrforPhrH;
import com.dimata.dtaxintegration.entity.tagihan.TagihanDelete;
import com.dimata.gui.jsp.ControlCombo;
import com.dimata.iklan.entity.jbbReturn.PstJbbRetun;
import com.dimata.qdep.form.FRMQueryString;
import com.dimata.util.Command;
import com.dimata.webclient.AppSetting;
import com.dimata.webclient.EchoLaporanPayment;
import com.dimata.webclient.EchoTagihanDeleteById;
import com.dimata.wpupload.entity.esptpd.PstESPTPD;
import com.dimata.wpupload.entity.esptpd.PstReklameSkpdDetail;
import com.dimata.wpupload.entity.esptpd.PstReklameSkpdMain;
import com.dimata.wpupload.entity.esptpd.PstReklame_jbb;
import com.dimata.wpupload.entity.esptpd.PstViewJenisKetetapan;
import com.dimata.wpupload.entity.esptpd.PstViewSudahBayar;
import com.dimata.wpupload.entity.esptpd.Reklame_jbb;
import com.dimata.wpupload.entity.ketetapan.PstJenisKetetapan;
import com.dimata.wpupload.entity.reklame.PstReklamepermohonan;
import com.dimata.wpupload.entity.typeBayar.PstTypebayar;
import com.dimata.wpupload.entity.typeBayar.Typebayar;
import com.dimata.wpupload.entity.wpnamabadan.PstNamaBadan;
import com.dimata.wpupload.form.esptpd.FrmESPTPD;
import com.dimata.wpupload.form.esptpd.FrmReklameSkpdMain;
import com.dimata.wpupload.form.esptpd.FrmReklame_jbb;
import com.dimata.wpupload.logoffice.log_office;
import java.io.IOException;
import java.io.PrintWriter;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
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
public class jbbAjax extends HttpServlet {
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
        String action = FRMQueryString.requestString(request, "action");
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
        Long userId = FRMQueryString.requestLong(request, "userid");
        
        //format decimal
        String format = PstSystemProperty.getValueByName("FORMAT_RUPAIAH");
        DecimalFormat rupiah = new DecimalFormat(format);
        
        Calendar cal = Calendar.getInstance(); 
        String url = request.getContextPath();
        
        if(iCommand == Command.LOAD){
            JSONObject Jrespon = new JSONObject();
            String msgStatus = "";
            String respon = "";
            String dataHtml = "";
            
            if(action.equals("formTarikJbb")){
                String html = "";
                String oidJbb = FRMQueryString.requestString(request, "oidJbb");
                Date nowDate = new Date();
                String dateNowFormat = dateFormat.format(nowDate);
                
                try {
                    Reklame_jbb entReklame_jbb = PstReklame_jbb.fetchExc(Long.valueOf(oidJbb));
                    html +=""+
                    "<div class=\"form-horizontal\"> \n" +
                    "     <div class=\"span6\">\n" +
                    "        <div class=\"control-group\"> \n" +
                    "            <label class=\"control-label\" for=\"FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_NPWPD]\">Jumlah Setor</label> \n" +
                    "            <div class=\"controls\"> \n" +
                    "                <input type=\"hidden\" id=\"oidTagigan\" name='"+FrmReklame_jbb.fieldNames[FrmReklame_jbb.FRM_FIELD_JBB_ID]+"' value='"+entReklame_jbb.getOID()+"'> \n" +
                    "                <input type=\"TEXT\" autocomplete=\"off\" name='"+FrmReklame_jbb.fieldNames[FrmReklame_jbb.FRM_FIELD_JBB_SETOR]+"' class=\"span4\" value='"+rupiah.format(entReklame_jbb.getJbb_setor())+"' disabled> \n" +
                    "            </div> \n" +
                    "        </div>\n" +
                    "         <div class=\"control-group\"> \n" +
                    "            <label class=\"control-label\" >Jumlah Tarik</label> \n" +
                    "            <div class=\"controls\"> \n" +
                    "                <input type=\"TEXT\" autocomplete=\"off\" id='"+FrmReklame_jbb.fieldNames[FrmReklame_jbb.FRM_FIELD_JBB_TARIK]+"_VIEW' name='"+FrmReklame_jbb.fieldNames[FrmReklame_jbb.FRM_FIELD_JBB_TARIK]+"_VIEW' class=\"span4\" value='"+rupiah.format(entReklame_jbb.getJbb_setor())+"'> \n" +
                    "                <input type='hidden' autocomplete=\"off\" id='"+FrmReklame_jbb.fieldNames[FrmReklame_jbb.FRM_FIELD_JBB_TARIK]+"' name='"+FrmReklame_jbb.fieldNames[FrmReklame_jbb.FRM_FIELD_JBB_TARIK]+"' class=\"span4\" value='"+entReklame_jbb.getJbb_setor()+"'> \n" +
                    "            </div> \n" +
                    "        </div>\n" +
                    "         <div class=\"control-group\"> \n" +
                    "            <label class=\"control-label\">Tanggal Tarik</label> \n" +
                    "            <div class=\"controls\"> \n" +
                    "                <input type=\"date\" autocomplete=\"off\" name='"+FrmReklame_jbb.fieldNames[FrmReklame_jbb.FRM_FIELD_JBB_TGL_TARIK]+"' class=\"span4\" value='"+dateNowFormat+"'> \n" +
                    "            </div> \n" +
                    "        </div>\n" +
                    "     </div> \n" +
                    "</div>";
                    Jrespon.put("htmldata", html);
                    Jrespon.put("status", "success");
                } catch (Exception e) {
                    try {
                        Jrespon.put("htmldata",""+e.getMessage());
                        Jrespon.put("status", "error");
                    } catch (JSONException ex) {
                    }
                }
                response.getWriter().print(Jrespon);
            }else if(action.equals("frmCariTagihan")){
                try {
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
                    int currentYear = cal.get(Calendar.YEAR);
                    Vector years_key = new Vector(1,1);
                    Vector years_value = new Vector(1,1);
                    for(int i=currentYear-5;i<=currentYear;i++){
                        //if(currentYear == i){
                            years_key.add(""+i);
                            years_value.add(""+i);
                        //}
                    }

                    String modal = "";
                    modal +=    "<div class=\"row\">"+
                                    "<div class=\"col-xl-12\">"+
                                        "<div class=\"card-body\">"+
                                            "<div class=\"form-row\">";
                    modal +=                    "<div class=\"col-md-4\">\n" +
                                                    "<div class=\"form-group\">"+
                                                        "<label class=\"control-label\">NPWPD/Kode Pajak</label>" +
                                                        "<div class=\"input-group mb-3\">"+
                                                            "<input TYPE='hidden' id='oidTagigan'  NAME='oidTagigan'  VALUE=''> \n" +
                                                            "<input TYPE='TEXT' id='searchPayment' name='searchPayment' autocomplete=\"off\"  NAME='' class='form-control form-control-sm searchPayment ui-autocomplete-input' placeholder='cari tagihan'> \n" +
                                                            "<button class=\"btn btn btn-warning btn-sm\" type=\"button\" id='btndetailsearch'><i class=\"fas fa-search\"></i></button>"+
                                                        "</div>"+
                                                        "<div style=\"z-index: 1000;position: absolute;width:106%;left: -6.5%;top: 80%;\" >\n" +
                                                            "<ul style=\"list-style:none;\" id=\"dataList\">\n" +
                                                            "</ul>\n" +
                                                        "</div>"+
                                                    "</div>"+
                                                "</div>";
                    modal +=                    "<div class=\"col-md-4\">\n" +
                                                    "<div class=\"form-group\">"+
                                                        "<label class=\"control-label\">Tahun</label>" +
                                                        ControlCombo.drawBootsratap(FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_TAHUN_PAJAK], null, String.valueOf(currentYear), years_key, years_value, "", "form-control form-control-sm")+
                                                    "</div>"+
                                                "</div>";
                    modal +=                    "<div class=\"col-md-4\">\n" +
                                                    "<div class=\"form-group\">"+
                                                        "<label class=\"control-label\">Masa Pajak</label>" +
                                                        ControlCombo.drawBootsratap(FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_MASA_PAJAK], null, String.valueOf(masaPajak), month_key, month_value, "", "form-control form-control-sm")+
                                                    "</div>"+
                                                "</div>";
                    modal +=                "</div>"+
                                            "<div id='contentManualPay'>"+
                                        "</div>"+
                                    "</div>"+
                                "</div>";
//                    modal += "<div class='form-horizontal'> \n" +
//            "                                     <div class=\"span6\">\n" +
//            "                                         <div class='control-group'> \n" +
//            "                                            <label class='control-label'>NPWPD/Kode Pajak</label> \n" +
//            "                                            <div class='controls'> \n" +
//            "                                                <input TYPE='hidden' id='oidTagigan'  NAME='oidTagigan'  VALUE=''> \n" +
//            "                                                <input TYPE='TEXT' id='searchPayment' name='searchPayment' autocomplete=\"off\"  NAME='' class='span4 searchPayment ui-autocomplete-input' placeholder='cari tagihan'> \n" +
//            "                                                <div style=\"position: absolute;left: 13%;width: 394px\" >\n" +
//            "                                                    <ul style=\"list-style:none;\" id=\"dataList\">\n" +
//            "                                                    </ul>\n" +
//            "                                                </div>"+
//            "                                            </div> \n" +
//            "                                        </div>\n" +
//            "                                     </div>\n" +
//            "                                     <div class=\"span6\">\n" +
//            "                                         <div class=\"span6\">\n" +
//            "                                             <div class='control-group'> \n" +
//            "                                                 <label class='control-label'>Tahun</label> \n" +
//            "                                                 <div class='controls'> \n";
//            modal += ControlCombo.drawBootsratap(FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_TAHUN_PAJAK], null, String.valueOf(currentYear), years_key, years_value, "", "");        
//            modal +="                                         </div> \n" +
//            "                                             </div>\n" +
//            "                                         </div>\n" +
//            "                                         <div class=\"span6\">\n" +
//            "                                             <div class='control-group'> \n" +
//            "                                                 <label class='control-label' >Masa Pajak</label> \n" +
//            "                                                 <div class='controls'> \n";
//            modal += ControlCombo.drawBootsratap(FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_MASA_PAJAK], null, String.valueOf(masaPajak), month_key, month_value, "", "");
//            modal += "                                        </div> \n" +
//            "                                             </div>\n" +
//            "                                         </div>\n" +
//            "                                     </div>\n" +
//            "                                     <div id='contentManualPay'>"+
//            "                   </div>";
                    Jrespon.put("htmldata", modal);
                    Jrespon.put("status", "0");
                } catch (Exception e) {
                    try {
                        Jrespon.put("htmldata", e.getMessage());
                        Jrespon.put("status", "1");
                    } catch (Exception ex) {
                    }
                }
                
                response.getWriter().print(Jrespon);
            }else if(action.equals("findTagihanJbb")){
                String dataDwPayMent = "";
                try {
                    String dataPayment = FRMQueryString.requestString(request, "dataPayment");
                    String getoidSdhBayar = gOidSdhBayar(""+AppSetting.TYPE_REPORT_REKLAME, "", "", "", "", "", "");
                    String wrPayment = "(tb_rekmain.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_KODE_SKPD]+"` LIKE '%"+dataPayment+"%'";
                           wrPayment += " OR tb_tagihan.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_NPWPD]+"` LIKE '%"+dataPayment+"%')";
                           wrPayment += " AND tb_rekmain.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_KODE_SKPD]+"` NOT IN "+
                                        "("+getoidSdhBayar+")";
                    ArrayList tagihanJbb = PstReklame_jbb.listFindJbb(0, 5, wrPayment, "");
                    if(tagihanJbb.size()>0){
                        for (int i = 0; i < tagihanJbb.size(); i++) {
                            HashMap<String,String> data = (HashMap) tagihanJbb.get(i);
                            dataDwPayMent +="<li><center><button type='button' id='getDataPaymnet' class='getDataPaymnet' data-masa='"+Integer.valueOf(data.get("MASSAPAJAK"))+"' data-tahun='"+data.get("TAHUNPAJAK")+"' data-npwpd='"+data.get("NPWPD")+"' value='"+data.get("NOSKPD")+"'>"+data.get("NPWPD")+" | "+data.get("NOSKPDMAIN")+"</button></center></li>";
                        }
                    }else{
                        dataDwPayMent +="<li><center>Data Tidak Di Temukan</center></li>";
                    }
                    Jrespon.put("htmldata", dataDwPayMent);
                } catch (Exception e) {
                    try {
                        Jrespon.put("htmldata", e.getMessage());
                    } catch (Exception ex) {
                    }
                }
                response.getWriter().print(Jrespon);
            }else if(action.equals("formatRupiah")){
                String jumlahTarik = FRMQueryString.requestString(request, "jumlahTarik");
                String[] findPoin = jumlahTarik.split("");
                try {
                    String tagihan = "";
                    if(!findPoin[findPoin.length-1].equals(".") && (!findPoin[findPoin.length-2].equals(".") && !findPoin[findPoin.length-1].equals("0"))){
                        if(!jumlahTarik.equals("")){
                            tagihan = rupiah.format(Double.valueOf(jumlahTarik));
                        }
                    }else{
                        tagihan = jumlahTarik;
                    }
                    Jrespon.put("htmldata", tagihan);
                    Jrespon.put("status", "success");
                } catch (Exception e) {
                    try {
                        Jrespon.put("htmldata",""+e.getMessage());
                        Jrespon.put("status", "error");
                    } catch (JSONException ex) {
                    }
                }
                response.getWriter().print(Jrespon);
            }else if(action.equals("formmanualpayment")){
                String modal = "";
                String oidPayment = FRMQueryString.requestString(request, "oidTagigan");
                String oidPaymentNpwpd = FRMQueryString.requestString(request, "searchPayment"); 
                String tahun = FRMQueryString.requestString(request, FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_TAHUN_PAJAK]);
                String masa = FRMQueryString.requestString(request, FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_MASA_PAJAK]);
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
                            
                            Date nowDate = new Date();
                            String dateNowFormat = dateFormat.format(nowDate);

                            JenisPajak entJenisPajak = PstJenisPajak.fetchExc(Long.valueOf(getDataTagigan.get(PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_PAJAK])));
                            
                            modal =  "<div class=\"row\">"+
                                        "<div class=\"col-xl-12\">"+
                                            "<div class=\"form-row\">";
                            modal +=            "<div class=\"col-md-6\">\n" +
                                                    "<div class=\"form-group\">"+
                                                        "<label class=\"control-label\">No Dokumen</label>" +
                                                        "<input TYPE='hidden' id='"+FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_KODE_PAJAK]+"'  name='"+FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_KODE_PAJAK]+"' class='span4' VALUE='"+getDataTagigan.get(PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_ID_ESPTPD])+"'> \n" +
                                                        "<input TYPE='hidden' id='"+FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_TYPE_PAJAK]+"'  name='"+FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_TYPE_PAJAK]+"' class='span4' VALUE='"+getDataTagigan.get(PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_PAJAK])+"'> \n" +
                                                        "<input TYPE='TEXT' NAME='' class='form-control form-control-sm' VALUE='"+getDataTagigan.get("NO_SKPD")+"' readonly> \n" +
                                                    "</div>"+
                                                "</div>";
                            modal +=            "<div class=\"col-md-6\">\n" +
                                                    "<div class=\"form-group\">"+
                                                        "<label class=\"control-label\" >Kode Bayar</label>" +
                                                        "<input TYPE='TEXT' NAME='' class='form-control form-control-sm' VALUE='"+getDataTagigan.get(PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_ID_ESPTPD])+"' readonly> \n" +
                                                    "</div>"+
                                                "</div>"+
                                            "</div>"+
                                            "<div class=\"form-row\">";
                            modal +=            "<div class=\"col-md-6\">\n" +
                                                    "<div class=\"form-group\">"+
                                                        "<label class=\"control-label\">NPWPD</label>" +
                                                        "<input TYPE='TEXT' NAME='' class='form-control form-control-sm' VALUE='"+getDataTagigan.get(PstESPTPD.fieldNames[PstESPTPD.FLD_NPWPD])+"' readonly> \n" +
                                                    "</div>"+
                                                "</div>";
                            modal +=            "<div class=\"col-md-6\">\n" +
                                                    "<div class=\"form-group\">"+
                                                        "<label class=\"control-label\" >Nama Pemilik</label>" +
                                                        "<input TYPE='TEXT' NAME='' class='form-control form-control-sm' VALUE='"+getDataTagigan.get(PstNamaBadan.fieldNames[PstNamaBadan.FLD_NAMA])+"' readonly> \n" +
                                                    "</div>"+
                                                "</div>"+
                                            "</div>"+
                                            "<div class=\"form-row\">";
                            modal +=            "<div class=\"col-md-6\">\n" +
                                                    "<div class=\"form-group\">"+
                                                        "<label class=\"control-label\">Tahun</label>" +
                                                        "<input TYPE='TEXT' NAME='' class='form-control form-control-sm' VALUE='"+getDataTagigan.get(PstESPTPD.fieldNames[PstESPTPD.FLD_TAHUN_PAJAK])+"' readonly> \n" +
                                                    "</div>"+
                                                "</div>";
                            modal +=            "<div class=\"col-md-6\">\n" +
                                                    "<div class=\"form-group\">"+
                                                        "<label class=\"control-label\" >Masa Pajak</label>" +
                                                        "<input TYPE='TEXT' NAME='' class='form-control form-control-sm' VALUE='"+getDataTagigan.get(PstESPTPD.fieldNames[PstESPTPD.FLD_MASA_PAJAK])+"' readonly> \n" +
                                                    "</div>"+
                                                "</div>"+
                                            "</div>"+
                                            "<div class=\"form-row\">";
                            modal +=            "<div class=\"col-md-6\">\n" +
                                                    "<div class=\"form-group\">"+
                                                        "<label class=\"control-label\">Jenis Pajak</label>" +
                                                        "<input TYPE='TEXT' NAME='' class='form-control form-control-sm' VALUE='"+entJenisPajak.getNama()+"' readonly> \n" +
                                                    "</div>"+
                                                "</div>";
                            modal +=            "<div class=\"col-md-6\">\n" +
                                                    "<div class=\"form-group\">"+
                                                        "<label class=\"control-label\" >Nama Usaha</label>" +
                                                        "<input TYPE='TEXT' NAME='' class='form-control form-control-sm' VALUE='"+getDataTagigan.get(PstNamaBadan.fieldNames[PstNamaBadan.FLD_NAMA_BADAN])+"' readonly> \n" +
                                                    "</div>"+
                                                "</div>"+
                                            "</div>"+
                                            "<div class=\"form-row\">";
                            modal +=            "<div class=\"col-md-6\">\n" +
                                                    "<div class=\"form-group\">"+
                                                        "<label class=\"control-label\">Type Pembayaran</label>" +
                                                        ControlCombo.drawBootsratap("typeBayar", null, "", jnsBayar_key, jnsBayar_value, "", "form-control form-control-sm")+
                                                    "</div>"+
                                                "</div>";
                            modal +=            "<div class=\"col-md-6\">\n" +
                                                    "<div class=\"form-group\">"+
                                                        "<label class=\"control-label\" >Tagihan</label>" +
                                                        " <input TYPE='TEXT' id='tagihanNb'  NAME='tagihanNb' class='form-control form-control-sm' VALUE='"+rupiah.format(Double.valueOf(""+getDataTagigan.get(PstESPTPD.fieldNames[PstESPTPD.FLD_HARUS_DIBAYAR])))+"' readonly> \n" +
                                                    "</div>"+
                                                "</div>"+
                                            "</div>"+
                                            "<div class=\"form-row\">";
                            modal +=            "<div class=\"col-md-6\">\n" +
                                                    "<div class=\"form-group\">"+
                                                        "<label class=\"control-label\">Tanggal Bayar</label>" +
                                                        "<input type=\"date\" id='tamggalBayar' class='form-control form-control-sm tamggalBayar' name='tamggalBayar' value='"+dateNowFormat+"' >" +
                                                    "</div>"+
                                                "</div>";
                            modal +=            "<div class=\"col-md-6\">\n" +
                                                    "<div class=\"form-group\">"+
                                                        "<label class=\"control-label\" >Jumlah Bayar</label>" +
                                                        "<input TYPE='hidden' id='tagihanHide'  NAME='tagihanHide' class='span4' VALUE='"+getDataTagigan.get(PstESPTPD.fieldNames[PstESPTPD.FLD_HARUS_DIBAYAR])+"'> \n" +
                                                        "<input TYPE='TEXT' id='tagihan'  NAME='tagihan' class='form-control form-control-sm' VALUE='"+rupiah.format(Double.valueOf(""+getDataTagigan.get(PstESPTPD.fieldNames[PstESPTPD.FLD_HARUS_DIBAYAR])))+"'> \n"+
                                                    "</div>"+
                                                "</div>"+
                                            "</div>";
                            modal +="   </div>"+
                                    "</div>";
                            Jrespon.put("htmldata", modal);
                            Jrespon.put("staus", "0");
                        }else{
                            modal = "<div class=\"span12\" style=\"margin-bottom: 50px\"></center>Data Tidak Di Temukan</center></div>";
                            Jrespon.put("htmldata", modal);
                            Jrespon.put("staus", "1");
                        }
                    }else{
                        modal = "<div class=\"span12\" style=\"margin-bottom: 50px\"></center>Data Tidak Di Temukan</center></div>";
                        Jrespon.put("htmldata", modal);
                        Jrespon.put("staus", "1");
                    }
                    
                } catch(Exception e){
                    try {
                        Jrespon.put("htmldata", e.getMessage());
                        Jrespon.put("staus", "1");
                    } catch (Exception ex) {
                    }
                }
                response.getWriter().print(Jrespon);
            }else if(action.equals("editreturnjbb")){
                String oidPayment = FRMQueryString.requestString(request, "rekmaindata");
                
                try {
                    String wrPengem = "rekMain.SKPD_MAIN_ID = "+oidPayment;
                    ArrayList <HashMap> dataJbb = PstReklame_jbb.listJbbJoinPengembalian(0, 0, wrPengem, "");
                    HashMap<String,String> data = new HashMap<>();
                    if(dataJbb.size()>0){
                        for (int i = 0; i < dataJbb.size(); i++) {
                            data = (HashMap) dataJbb.get(i);
                        }
                    }
                    
                    dataHtml += "<div class=\"form-row\">\n" +
                                    "<div class=\"col-md-6\">\n" +
                                        "<div class=\"form-group\">\n" +
                                            "<label class=\"control-label\">NPWPD</label>\n" +
                                            "<input type=\"hidden\" value='"+data.get("JBBID")+"' id='JBB_ID' name='JBB_ID' class=\"span4 JBB_ID\"> \n" +
                                            "<input type=\"TEXT\" id=\"FRM_FIELD_NPWPD\" name=\"FRM_FIELD_NPWPD\" class=\"form-control form-control-sm\" value='"+data.get("NPWPD")+"' required=\"required\" readonly=\"\"> \n" +
                                        "</div>\n" +
                                        "<div class=\"form-group\">\n" +
                                            "<label class=\"control-label\">Nama Badan</label>\n" +
                                            "<input type=\"TEXT\" id=\"FRM_FIELD_NAMA_BADAN\" name=\"FRM_FIELD_NAMA_BADAN\" class=\"form-control form-control-sm\" value='"+data.get("NAMAUSAHA")+"' required=\"required\" readonly=\"\">\n" +
                                        "</div>\n" +
                                        "<div class=\"form-group\">\n" +
                                            "<label class=\"control-label\">Mulai Massa Pajak</label>\n" +
                                            "<input type=\"TEXT\" id=\"FRM_MULAI_IJIN\" name=\"FRM_MULAI_IJIN\" class=\"form-control form-control-sm\" value='"+data.get("MULAIIJIN")+"' required=\"required\" readonly=\"\">\n" +
                                        "</div>\n" +
                                        "<div class=\"form-group\">\n" +
                                            "<label class=\"control-label\">Tanggal Setor</label>\n" +
                                            "<input type=\"TEXT\" id=\"FRM_TGL_SETOR\" name=\"FRM_TGL_SETOR\" class=\"form-control form-control-sm\" value='"+data.get("TGLSETOR")+"' required=\"required\" readonly=\"\">\n" +
                                        "</div>\n" +
                                        "<div class=\"form-group\">\n" +
                                            "<label class=\"control-label\">Tanggal Tarik</label>\n" +
                                            "<input type=\"DATE\" id=\"FRM_TGL_TARIK\" name=\"FRM_TGL_TARIK\" class=\"form-control form-control-sm\" value='"+data.get("TGLTARIK")+"' required=\"required\">\n" +
                                        "</div>\n" +
                                    "</div>\n" +
                                    "<div class=\"col-md-6\">\n" +
                                        "<div class=\"form-group\">\n" +
                                            "<label class=\"control-label\">No.Wajip Pajak</label>\n" +
                                            "<input type=\"TEXT\" id=\"FRM_NO_PAJAK\" name=\"FRM_NO_PAJAK\" class=\"form-control form-control-sm\" value='"+data.get("NOPAJAK")+"' required=\"required\" readonly=\"\">\n" +
                                        "</div>\n" +
                                        "<div class=\"form-group\">\n" +
                                            "<label class=\"control-label\">Alamat Usaha</label>\n" +
                                            "<input type=\"TEXT\" id=\"FRM_ALAMAT_USAHA\" name=\"FRM_ALAMAT_USAHA\" class=\"form-control form-control-sm\" value='"+data.get("ALAMATUSAHA")+"' required=\"required\" readonly=\"\">\n" +
                                        "</div>\n" +
                                        "<div class=\"form-group\">\n" +
                                            "<label class=\"control-label\">Akhir Massa Pajak</label>\n" +
                                            "<input type=\"TEXT\" id=\"FRM_AKHIR_IJIN\" name=\"FRM_AKHIR_IJIN\" class=\"form-control form-control-sm\" value='"+data.get("AKHIRIJIN")+"' required=\"required\" readonly=\"\">\n" +
                                        "</div>\n" +
                                        "<div class=\"form-group\">\n" +
                                            "<label class=\"control-label\">Total Setor</label>\n" +
                                            "<input type=\"TEXT\" id=\"FRM_TOTAL_SETOR\" name=\"FRM_TOTAL_SETOR\" class=\"form-control form-control-sm\" value='"+data.get("JBB")+"' required=\"required\" readonly=\"\">\n" +
                                        "</div>\n" +
                                        "<div class=\"form-group\">\n" +
                                            "<label class=\"control-label\">Total Tarik</label>\n" +
                                            "<input type=\"TEXT\" id=\"FRM_TOTAL_TARIK\" name=\"FRM_TOTAL_TARIK\" class=\"form-control form-control-sm\" value='"+data.get("JUMLHTARIK")+"' required=\"required\">\n" +
                                        "</div>\n" +
                                    "</div>\n" +
                                "</div>";    
                    msgStatus = "success";
                } catch (Exception e) {
                    dataHtml = e.getMessage();
                    msgStatus = "error";
                }
                
                try {
                    Jrespon.put("datahtml",dataHtml);
                    Jrespon.put("status", msgStatus);
                } catch (JSONException ex) {
                }
                response.getWriter().print(Jrespon);
            }
        }else if(iCommand == Command.SAVE){
            JSONObject Jrespon = new JSONObject();
            String msgStatus = "";
            String respon = "";
            String dataHtml = "";
            
            if(action.equals("tarikJbb")){
                Long oidJbb = FRMQueryString.requestLong(request, FrmReklame_jbb.fieldNames[FrmReklame_jbb.FRM_FIELD_JBB_ID]);
                double jumlahTarik = FRMQueryString.requestDouble(request, FrmReklame_jbb.fieldNames[FrmReklame_jbb.FRM_FIELD_JBB_TARIK]);
                String tglTarik = FRMQueryString.requestString(request, FrmReklame_jbb.fieldNames[FrmReklame_jbb.FRM_FIELD_JBB_TGL_TARIK]);
                try {
                    if(oidJbb != 0){
                        Reklame_jbb entReklame_jbb = PstReklame_jbb.fetchExc(Long.valueOf(oidJbb));
                        
                        Date dateTarik = dateFormat.parse(tglTarik);
                        entReklame_jbb.setJbb_tarik(jumlahTarik);
                        entReklame_jbb.setJbb_tgl_tarik(dateTarik);
                        long status = PstReklame_jbb.updateExc(entReklame_jbb);
                        if(status != 0){
                            respon = "Berhasil Tarik Jbb";
                            msgStatus = "0";
                        }else{
                            respon = "Gagal Tarik Jbb";
                            msgStatus = "1";
                        }
                    }else{
                        respon = "Data Target Kosong";
                        msgStatus = "1";
                    }
                } catch (Exception e) {
                    msgStatus = ""+e.getMessage();
                    msgStatus = "1";
                }
                try {
                    Jrespon.put("htmldata", msgStatus);
                    Jrespon.put("status", msgStatus);
                    Jrespon.put("respon", respon);
                } catch (JSONException ex) {
                    System.out.println("com.dimata.wpupload.ajax.jbbAjax.processRequest() => "+ex.getMessage());
                }
                response.getWriter().print(Jrespon);
            }else if(action.equals("manualpayment")){
                long oid = 0;
                String typeBayar = FRMQueryString.requestString(request, "typeBayar");
                String tagihan = FRMQueryString.requestString(request, "tagihan");
                String noTagihan = FRMQueryString.requestString(request, ""+FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_KODE_PAJAK]);
                String tanggalTransaksi = FRMQueryString.requestString(request, "tamggalBayar");
                String jenisPajak = FRMQueryString.requestString(request, "tp-pajak");

                String wrGetTAgihan = ""+PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_ID_ESPTPD]+"="+noTagihan+"";
                PaymentAbtforAbtH paymentPhrforOpenPhr = new PaymentAbtforAbtH();

                Vector dataTagihan = PstESPTPD.listJoinNamaBadanHash(0, 0, wrGetTAgihan, "");
                if(dataTagihan.size()>0){
//                    try {
//                        HashMap<String,String> getDataTagigan = (HashMap) dataTagihan.get(0);
//                        String instansi = "";
//                        if(getDataTagigan.get(PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_PAJAK]).equals(""+AppSetting.TYPE_REPORT_REKLAME)){
//                            instansi = AppSetting.INSTANSI_REKLAME;
//                        }else if(getDataTagigan.get(PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_PAJAK]).equals(""+AppSetting.TYPE_REPORT_ABT)){
//                            instansi =  AppSetting.INSTANSI_ABT;
//                        }else if(getDataTagigan.get(PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_PAJAK]).equals(""+AppSetting.TYPE_REPORT_PENERANGAN_JALAN)){
//                            instansi = AppSetting.INSTANSI_JALAN;
//                        }else if(getDataTagigan.get(PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_PAJAK]).equals(""+AppSetting.TYPE_REPORT_PARKIR)){
//                            instansi = AppSetting.INSTANSI_PARKIR;
//                        }
//
//                        SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
//
//                        paymentPhrforOpenPhr.setIdBank("1234");
//                        paymentPhrforOpenPhr.setInstansi(instansi);
//                        paymentPhrforOpenPhr.setNoId(noTagihan);
//                        paymentPhrforOpenPhr.setNama(getDataTagigan.get(PstNamaBadan.fieldNames[PstNamaBadan.FLD_NAMA_BADAN]));
//                        paymentPhrforOpenPhr.setTagihan(Double.valueOf(getDataTagigan.get(PstESPTPD.fieldNames[PstESPTPD.FLD_HARUS_DIBAYAR])));
//                        paymentPhrforOpenPhr.setKetTagihan("-");
//                        paymentPhrforOpenPhr.setTagihanLain(0);
//                        paymentPhrforOpenPhr.setBiayaAdm(0);
//                        paymentPhrforOpenPhr.setAlamat(getDataTagigan.get(PstNamaBadan.fieldNames[PstNamaBadan.FLD_ALAMAT_USAHA]));
//                        paymentPhrforOpenPhr.setBulan(getDataTagigan.get(PstESPTPD.fieldNames[PstESPTPD.FLD_MASA_PAJAK]));
//                        paymentPhrforOpenPhr.setTahun(getDataTagigan.get(PstESPTPD.fieldNames[PstESPTPD.FLD_TAHUN_PAJAK]));
//                        paymentPhrforOpenPhr.setPokok(Double.valueOf(getDataTagigan.get(PstESPTPD.fieldNames[PstESPTPD.FLD_HARUS_DIBAYAR])));
//                        paymentPhrforOpenPhr.setDenda(Double.valueOf(getDataTagigan.get(PstESPTPD.fieldNames[PstESPTPD.FLD_DENDA])));
//                        paymentPhrforOpenPhr.setNpwpd(getDataTagigan.get(PstESPTPD.fieldNames[PstESPTPD.FLD_NPWPD]));
//                        paymentPhrforOpenPhr.setJenis_usaha(getDataTagigan.get(PstNamaBadan.fieldNames[PstNamaBadan.FLD_JENIS_USAHA]));
//
//                        String getJatuhTempo = getDataTagigan.get(PstESPTPD.fieldNames[PstESPTPD.FLD_JATUH_TEMPO]);
//                        if(getJatuhTempo !=null){
//                            Date jatuhTempo = formatter.parse(getDataTagigan.get(PstESPTPD.fieldNames[PstESPTPD.FLD_JATUH_TEMPO]));
//                            paymentPhrforOpenPhr.setTglJatuhTemp(jatuhTempo);
//                        }else{
//                            paymentPhrforOpenPhr.setTglJatuhTemp(null);
//                        }
//
//                        //get date now
//                        String Time = new SimpleDateFormat("HH:mm:ss").format(new Date());
//                        Date dateNow = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(tanggalTransaksi+" "+Time);
//
//                        paymentPhrforOpenPhr.setTglTransaksi(dateNow);
//                        paymentPhrforOpenPhr.setStatusBayar(1);
//                        paymentPhrforOpenPhr.setKdCab("");
//                        paymentPhrforOpenPhr.setKdUser("");
//                        paymentPhrforOpenPhr.setStatusReversal(0);
//                        paymentPhrforOpenPhr.setType_Bayar(typeBayar);
//
//                        oid = PstPaymentAbtforAbtH.insertExcManualPay(paymentPhrforOpenPhr);
//
//                        if(oid>0){
//                            //delete data di bank
//                            String ChekData = "00";
//                            if(chekTagihanDiBank(noTagihan, jenisPajak).equals("00")){//chep apakah ada dibank atau tidak
//                                //delete tagihan di bank
//                                ChekData = DeleteTagihanDiBank(noTagihan, jenisPajak);
//                            }
//                            if(ChekData.equals("00")){
//                                msgStatus = "0";
//                                respon = "Berhasil Menambah Pembayaran";
//                            }else{
//                                msgStatus = "1";
//                                respon = "Gagal Menghapus Pembayaran Di Bank";
//                            }
//                        }else{
//                            msgStatus = "1";
//                            respon = "Gagal Menambah Pembayaran";
//                        }
//                    } catch (ParseException ex) {
//                        msgStatus = "1";
//                        respon = ""+ex.getMessage();
//                    } catch (DBException ex) {
//                        msgStatus = "1";
//                        respon = ""+ex.getMessage();
//                    }
                }
                
                try {
                    Jrespon.put("status", msgStatus);
                    Jrespon.put("respon", respon);
                } catch (JSONException ex) {
                    System.out.println("com.dimata.wpupload.ajax.jbbAjax.processRequest() => "+ex.getMessage());
                }
                response.getWriter().print(Jrespon);
            }else if(action.equals("editjbbreturn")){
                long jbbid = FRMQueryString.requestLong(request, "JBB_ID");
                String tgltarik = FRMQueryString.requestString(request, "FRM_TGL_TARIK");
                double totalTarik = FRMQueryString.requestDouble(request, "FRM_TOTAL_TARIK");
                log_office logSysHistory = new log_office();
                
                try {
                    if(jbbid != 0){
                        Reklame_jbb entReklame_jbb = PstReklame_jbb.fetchExc(Long.valueOf(jbbid));
                        
                        Date dateTarik = dateFormat.parse(tgltarik);
                        entReklame_jbb.setJbb_tarik(totalTarik);
                        entReklame_jbb.setJbb_tgl_tarik(dateTarik);
                        long status = PstReklame_jbb.updateExc(entReklame_jbb);
                        if(status != 0){
                            respon = "Berhasil Ubah Pengembalian Jbb";
                            msgStatus = "success";
                            
                            //log
                            String ditail2 = "Tgl tarik : "+tgltarik+" | Jumlah tarik : "+totalTarik;
                            String urlaction2 = url+""+AppSetting.MASTER_FOLDER+"/wp-rekjbb-sudah-pengembalian.jsp";
                            logSysHistory.updatetLog(jbbid, ditail2, PstReklame_jbb.TBL_REKLAME_JBB, "", urlaction2, userId);
                        }else{
                            respon = "Gagal Ubah Pengembalian Jbb";
                            msgStatus = "error";
                        }
                    }else{
                        respon = "Data Target Kosong";
                        msgStatus = "error";
                    }
                } catch (Exception e) {
                    msgStatus = ""+e.getMessage();
                    msgStatus = "error";
                }
                
                try {
                    Jrespon.put("status", msgStatus);
                    Jrespon.put("respon", respon);
                } catch (JSONException ex) {
                    System.out.println("com.dimata.wpupload.ajax.jbbAjax.processRequest() => "+ex.getMessage());
                }
                response.getWriter().print(Jrespon);
            }
        }else if(iCommand == Command.DELETE){
            JSONObject Jrespon = new JSONObject();
            String msgStatus = "";
            String respon = "";
            String dataHtml = "";
            if(action.equals("delReturnJbb")){
                long jbbid = FRMQueryString.requestLong(request, "jbbid");
                try {
                    Reklame_jbb jbbrek = PstReklame_jbb.fetchExc(jbbid);
                    jbbrek.setJbb_tgl_tarik(null);
                    jbbrek.setJbb_tarik(0);
                    long status = PstReklame_jbb.updateExc(jbbrek);
                    if(status !=0 ){
                        respon = "Berhasil Hapus Penarikan";
                        msgStatus = "success";
                    }else{
                        respon = "Gagal Hapus Penarikan";
                        msgStatus = "error";
                    }
                } catch (Exception e) {
                    respon = e.getMessage();
                    msgStatus = "error";
                }
                
                try {
                    Jrespon.put("status", msgStatus);
                    Jrespon.put("respon", respon);
                    Jrespon.put("dataHtml", dataHtml);
                } catch (JSONException ex) {
                    System.out.println("com.dimata.wpupload.ajax.jbbAjax.processRequest() => "+ex.getMessage());
                }
                response.getWriter().print(Jrespon);
            }
        }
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
    //table all ketetapan 
    public JSONObject listJbb(HttpServletRequest request, HttpServletResponse response,String user){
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
        String statusTagihan = FRMQueryString.requestString(request,"statusTagihan");
        String noPajak = FRMQueryString.requestString(request,"noPajak");
        int kecamatan = FRMQueryString.requestInt(request,FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_KEC_ID]);
        int kelurahan = FRMQueryString.requestInt(request,FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_KEL_ID]);
        Long kategoriRek = FRMQueryString.requestLong(request,FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_ID_KATEGORI]);
        String allsearch = FRMQueryString.requestString(request,"multisearch");
        
        String typeSearch = FRMQueryString.requestString(request,"typeSearch");
        
        String[] cols = {"namabadan.`"+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NPWPD]+"`", 
                        "payment.`"+PstPaymentPhrforPhrH.fieldNames[PstPaymentPhrforPhrH.FLD_TGLTRANSAKSI]+"`",
                        "namabadan.`"+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NAMA]+"`", 
                        "tagihan.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_MASA_PAJAK]+"`", 
                        "tagihan.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_TAHUN_PAJAK]+"`",
                        "tb_jbb.`"+PstReklame_jbb.fieldNames[PstReklame_jbb.FLD_JBB_SETOR]+"`",
                        "tb_jbb.`"+PstReklame_jbb.fieldNames[PstReklame_jbb.FLD_JBB_TGL_SETOR]+"`",
                        "tb_jbb.`"+PstReklame_jbb.fieldNames[PstReklame_jbb.FLD_JBB_TARIK]+"`",
                        "tb_jbb.`"+PstReklame_jbb.fieldNames[PstReklame_jbb.FLD_JBB_TGL_TARIK]+"`"};
      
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
        this.searchTerm = allsearch;//request.getParameter("sSearch");
        this.colName = colName;
        this.dir = dir;
        this.start = start;
        this.colOrder = col;
        
        
        String whereClause =" 1=1 ";
        
        if (this.searchTerm == null){       
            whereClause += "";
        }else{
            whereClause +=" AND (tagihan."+PstESPTPD.fieldNames[PstESPTPD.FLD_NPWPD]+" like '%"+this.searchTerm+"%'";
            whereClause +=" or payment."+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_TGLTRANSAKSI]+" like '%"+this.searchTerm+"%'";
            whereClause +=" or namabadan."+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NAMA_BADAN]+" like '%"+this.searchTerm+"%'";
            whereClause +=" or rekMain."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_NOMER_PAJAK]+" like '%"+this.searchTerm+"%'";
            whereClause +=" or ketetapan."+PstJenisKetetapan.fieldNames[PstJenisKetetapan.FLD_JENIS_KETETAPAN_NAME]+" like '%"+this.searchTerm+"%'";
            whereClause +=" or rekPermo."+PstReklamepermohonan.fieldNames[PstReklamepermohonan.FLD_JENIS_PERMOHONAN]+" like '%"+this.searchTerm+"%'";
            whereClause +=" or rekMain."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_REKLAME_ISI]+" like '%"+this.searchTerm+"%'";
            whereClause += ")";
        }
        
        //per hari
        if(!tglawal.equals("0") && !tglakhir.equals("0") && typeSearch.equals("1")){
            if(statusTagihan.equals("1")){//belum bayar
                whereClause += " AND `rekMain`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_TANGGAL_SELESAI_IJIN]+"` BETWEEN '"+tglawal+"' AND '"+tglakhir+" 23:59:59' \n";
            }else if(statusTagihan.equals("2")){//sudah bayar
                whereClause += " And `payment`.`"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_TGLTRANSAKSI]+"` BETWEEN '"+tglawal+"' AND '"+tglakhir+" 23:59:59' \n"; 
            }else{
                whereClause += " AND `rekMain`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_REG_DATE]+"` BETWEEN '"+tglawal+"' AND '"+tglakhir+" 23:59:59' \n";
            }
        }
       
        String WeCategory = " "+whereClause;
        if(jenisPajak != ""){
           WeCategory +=" And "+PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_PAJAK]+"="+jenisPajak+"\n";
        }
        if(jenisDokumen != ""){
            WeCategory +=" And "+PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_LAPORAN]+"="+jenisDokumen+"\n";
        }
        if(abtJenis != "") {
           WeCategory += " And "+PstNamaBadan.fieldNames[PstNamaBadan.FLD_ABT_JENIS_ID]+"="+abtJenis+"\n";
        }
        if(jenisUsaha != ""){
            WeCategory += " And "+PstNamaBadan.fieldNames[PstNamaBadan.FLD_KODE_JENIS_USAHA]+"="+jenisUsaha+"\n";
        }
        //kategori rek
        if(kategoriRek != 0){
            WeCategory += " AND rekMain."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_ID_KATEGORI]+"="+kategoriRek+"\n";
        }
        //per bulan
        if(blnBulan != "" && blnTahun != "" && typeSearch.equals("2")){
            if(statusTagihan.equals("1")){
                WeCategory += " And (MONTH(`rekMain`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_TANGGAL_SELESAI_IJIN]+"`) = '"+blnBulan+"'";
                WeCategory += " And YEAR(`rekMain`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_TANGGAL_SELESAI_IJIN]+"`)='"+blnTahun+"')\n";
            }else if(statusTagihan.equals("2")){
                WeCategory += " And (MONTH(`payment`.`"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_TGLTRANSAKSI]+"`) = '"+blnBulan+"'";
                WeCategory += " And YEAR(`payment`.`"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_TGLTRANSAKSI]+"`)='"+blnTahun+"')\n";
            }else{
                WeCategory += " And (MONTH(`rekMain`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_REG_DATE]+"`) = '"+blnBulan+"'";
                WeCategory += " And YEAR(`rekMain`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_REG_DATE]+"`)='"+blnTahun+"')\n";
            }
        }
        //pertahun
        if(tahun != "" && typeSearch.equals("3")){
            if(statusTagihan.equals("1")){
                WeCategory += " And YEAR(`rekMain`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_TANGGAL_SELESAI_IJIN]+"`)='"+tahun+"'\n";
            }else if(statusTagihan.equals("2")){
                WeCategory += " And YEAR(`payment`.`"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_TGLTRANSAKSI]+"`)='"+tahun+"'\n";
            }else{
                WeCategory += " And YEAR(`rekMain`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_REG_DATE]+"`)='"+tahun+"'\n";
            }
        }
        //jatuh tempo
        if(jthTahun != "" && jthBulan != "" && typeSearch.equals("4")){
            WeCategory += " And MONTH(`rekMain`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_TANGGAL_SELESAI_IJIN]+"`) = "+jthBulan;
            WeCategory += " And YEAR(`rekMain`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_TANGGAL_SELESAI_IJIN]+"`) = "+jthTahun+"\n";
        }
        if(statusRek != "" && statusRek.equals("3") ){//&& jenisPajak.equals(""+AppSetting.TYPE_REPORT_REKLAME)) {
           WeCategory += " AND rekMain."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_STATUS]+"="+statusRek+"\n";
        }else if(statusRek != ""){// && jenisPajak.equals(""+AppSetting.TYPE_REPORT_REKLAME)){
            if(statusRek.equals("4")){
                WeCategory += " AND "+PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_ID_ESPTPD]+" NOT IN (SELECT "+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_NOID]+" FROM "+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+")\n";
            }else{
                WeCategory += " And rekMain."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_JENIS_PERMOHONAN]+"="+statusRek+"\n";
                WeCategory += " AND rekMain."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_STATUS]+"!=3\n";
            }
        }
        //mencari berdasrkan no pajak
        if(!noPajak.equals("")){
            WeCategory += " AND rekMain."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_NOMER_PAJAK]+"="+noPajak+"\n";
        }
        //mencari kecamatan
        if(kecamatan != 0){
            WeCategory += " AND rekdetail."+PstReklameSkpdDetail.fieldNames[PstReklameSkpdDetail.FLD_ID_KEC]+"="+kecamatan+"\n";
        }
        //mencari kecamatan
        if(kelurahan != 0){
            WeCategory += " AND rekdetail."+PstReklameSkpdDetail.fieldNames[PstReklameSkpdDetail.FLD_ID_KEL]+"="+kelurahan+"\n";
        }
        //mencari berdasarkan status tagihan blm bayar /sedah bayar
        if(statusTagihan.equals("2")){
            WeCategory += " AND tagihan.`KODE_ID_ESPTPD` IN ( SELECT `NO_ID` FROM `integrasi_pembayaran_phr_bank`)\n";
        }else if(statusTagihan.equals("1")){
            WeCategory += " AND tagihan.`KODE_ID_ESPTPD` NOT IN ( SELECT `NO_ID` FROM `integrasi_pembayaran_phr_bank`)\n";
        }
      
        int total = -1;
        ArrayList <HashMap> dataJbb = PstReklame_jbb.listJbbJoin(0, 0, WeCategory, "");
        total = dataJbb.size();
        
        try {
             result = getListReklame(total, request,WeCategory);
        } catch(Exception ex){
            System.out.println(ex);
        }
       
       return result;
    }
    public JSONObject getListReklame(int total, HttpServletRequest request,String whereClause) throws JSONException{
        int totalAfterFilter = total;
        JSONObject result = new JSONObject();
        JSONArray array = new JSONArray();
        String order = "";
        //format decimal
        String format = PstSystemProperty.getValueByName("FORMAT_RUPAIAH");
        DecimalFormat rupiah = new DecimalFormat(format);
        
        if (this.colOrder>=0){
            order += ""+colName+" "+dir+"";
        }
        
        String btnStlye = "style=\"width: 90%;margin: 0 0 5px 6px;\"";
        
        ArrayList <HashMap> dataJbb = PstReklame_jbb.listJbbJoin(start, amount, whereClause, order);
        
        for (int i =0 ; i<=dataJbb.size()-1;i++){
            HashMap<String,String> data = (HashMap) dataJbb.get(i);
            JSONArray ja = new JSONArray();
            String button = "";
            
            ja.put(""+data.get("NPWPD"));
            ja.put(data.get("TGLTRANS"));
            ja.put(data.get("NAMAUSAHA"));
            ja.put(data.get("NOPAJAK"));
            ja.put(data.get("TYPELAPORANNAME"));
            String statusRek = "";
            if(data.get("STATUSREK").equals("3")){
                statusRek = "Turun";
            }else{
                statusRek = ""+data.get("PERMOHONAN")+"";
            }
            if(data.get("TGLTRANS").equals("")){
                statusRek +=" (Belum)";
            }
            ja.put(""+statusRek);
            ja.put(""+data.get("REKISI"));
            ja.put("Rp."+rupiah.format(Double.valueOf(""+data.get("SETOR"))));
            ja.put(""+data.get("TGLSETOR"));
            button = ""+
                    "<div class=\"dropdown print\" id='print' style=\"float: left\">\n" +
                    "<button class=\"btn btn-success btn-sm dropdown-toggle\" "
                    + "type=\"button\" "
                    + "id=\"menu1\" "
                    + "data-toggle=\"dropdown\" "
                    + "role=\"presentation\""
                    + ">Print</button>\n" +
                    " <ul class=\"dropdown-menu \" role=\"menu\" aria-labelledby=\"menu1\" style=\"position: absolute;margin-top:-50%;margin-left:-288%\">\n" +
                    "        <li class=\"printLaporan\" "
                                + "data-masapajak='"+data.get("MASSAPAJAK")+"' "
                                + "data-tahunpajak='"+data.get("TAHUNPAJAK")+"' "
                                + "data-npwpd='"+data.get("NPWPD")+"' "
                                + "data-idbadan='"+data.get("KODESKPD")+"' "
                                + "data-kategori='"+data.get("TYPELAPORAN")+"' "
                                + "data-typepajak='"+data.get("TYPEPAJAK")+"' "
                                + "data-approot=\"/dTaxintegration\" data-lampiran=\"1\">\n" +
                    "            <a role=\"menuitem\" tabindex=\"-1\" class=\"btn btn-success btn-sm\" "+btnStlye+">\n" +
                    "                <i class=\"icon icon-print printLaporan\" data-oid=\"\"></i>"+data.get("TYPELAPORANNAME")+"</a>\n" +
                    "        </li>\n" +
                    "</ul></div>";
            String checkTurun = "rekMain.`BADAN_ID` = "+data.get("BADANID")+" AND rekMain.`NOMER_PAJAK` = "+data.get("NOPAJAK")+" AND rekMain.`STATUS` = 3";
            if(PstReklame_jbb.checkRekTurun(checkTurun) && Double.valueOf(""+data.get("SETOR")) != 0){
                button += "<button type=\"button\" class=\"btn btn-warning btn-sm btnTarikJbb\" id='btnTarikJbb' value='"+data.get("JBBID")+"' style=\"right:10px;font-size:10px\"><i class=\"fa fa-pencil\"></i>Tarik Jbb</button>";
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
    
    //table belum bayar
    public JSONObject listJbbBlmBayar(HttpServletRequest request, HttpServletResponse response,String user){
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
        String statusTagihan = FRMQueryString.requestString(request,"statusTagihan");
        String noPajak = FRMQueryString.requestString(request,"noPajak");
        int kecamatan = FRMQueryString.requestInt(request,FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_KEC_ID]);
        int kelurahan = FRMQueryString.requestInt(request,FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_KEL_ID]);
        Long kategoriRek = FRMQueryString.requestLong(request,FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_ID_KATEGORI]);
        String allsearch = FRMQueryString.requestString(request,"multisearch");
        
        String typeSearch = FRMQueryString.requestString(request,"typeSearch");
        
        String[] cols = {"namabadan.`"+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NPWPD]+"`", 
                        "payment.`"+PstPaymentPhrforPhrH.fieldNames[PstPaymentPhrforPhrH.FLD_TGLTRANSAKSI]+"`",
                        "namabadan.`"+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NAMA]+"`", 
                        "tagihan.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_MASA_PAJAK]+"`", 
                        "tagihan.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_TAHUN_PAJAK]+"`",
                        "tb_jbb.`"+PstReklame_jbb.fieldNames[PstReklame_jbb.FLD_JBB_SETOR]+"`",
                        "tb_jbb.`"+PstReklame_jbb.fieldNames[PstReklame_jbb.FLD_JBB_TGL_SETOR]+"`",
                        "tb_jbb.`"+PstReklame_jbb.fieldNames[PstReklame_jbb.FLD_JBB_TARIK]+"`",
                        "tb_jbb.`"+PstReklame_jbb.fieldNames[PstReklame_jbb.FLD_JBB_TGL_TARIK]+"`"};
      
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
        this.searchTerm = allsearch;//request.getParameter("sSearch");
        this.colName = colName;
        this.dir = dir;
        this.start = start;
        this.colOrder = col;
        
        
        String whereClause =" 1=1 ";
        
        if (this.searchTerm == null){       
            whereClause += "";
        }else{
            whereClause +=" AND (tagihan."+PstESPTPD.fieldNames[PstESPTPD.FLD_NPWPD]+" like '%"+searchTerm+"%'";
            whereClause +=" or payment."+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_TGLTRANSAKSI]+" like '%"+searchTerm+"%'";
            whereClause +=" or namabadan."+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NAMA_BADAN]+" like '%"+searchTerm+"%'";
            whereClause +=" or rekMain."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_NOMER_PAJAK]+" like '%"+searchTerm+"%'";
            whereClause +=" or ketetapan."+PstJenisKetetapan.fieldNames[PstJenisKetetapan.FLD_JENIS_KETETAPAN_NAME]+" like '%"+searchTerm+"%'";
            whereClause +=" or rekPermo."+PstReklamepermohonan.fieldNames[PstReklamepermohonan.FLD_JENIS_PERMOHONAN]+" like '%"+searchTerm+"%'";
            whereClause +=" or rekMain."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_REKLAME_ISI]+" like '%"+searchTerm+"%'";
            whereClause += ")";
        }
        
        //per hari
        if(!tglawal.equals("0") && !tglakhir.equals("0") && typeSearch.equals("1")){
            if(statusTagihan.equals("1")){
                whereClause += " And `rekMain`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_REG_DATE]+"` BETWEEN '"+tglawal+"' AND '"+tglakhir+" 23:59:59' "; 
            }else if(statusTagihan.equals("2")){
                whereClause += " And `payment`.`"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_TGLTRANSAKSI]+"` BETWEEN '"+tglawal+"' AND '"+tglakhir+" 23:59:59' \n"; 
            }else{
                whereClause += " And `rekMain`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_REG_DATE]+"` BETWEEN '"+tglawal+"' AND '"+tglakhir+" 23:59:59' "; 
            }
        }
       
        String WeCategory = " "+whereClause;
        if(jenisPajak != ""){
           WeCategory +=" And "+PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_PAJAK]+"="+jenisPajak;
        }
        if(jenisDokumen != ""){
            WeCategory +=" And "+PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_LAPORAN]+"="+jenisDokumen;
        }
        if(abtJenis != "") {
           WeCategory += " And "+PstNamaBadan.fieldNames[PstNamaBadan.FLD_ABT_JENIS_ID]+"="+abtJenis;
        }
        if(jenisUsaha != ""){
            WeCategory += " And "+PstNamaBadan.fieldNames[PstNamaBadan.FLD_KODE_JENIS_USAHA]+"="+jenisUsaha;
        }
        if(jenisUsaha != ""){
            WeCategory += " And "+PstNamaBadan.fieldNames[PstNamaBadan.FLD_KODE_JENIS_USAHA]+"="+jenisUsaha;
        }
        //kategori rek
        if(kategoriRek != 0){
            WeCategory += " AND rekMain."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_ID_KATEGORI]+"="+kategoriRek+"\n";
        }
        //per bulan
        if(blnBulan != "" && blnTahun != "" && typeSearch.equals("2")){
            if(statusTagihan.equals("1")){//belum bayar
                WeCategory += " And (MONTH(`rekMain`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_REG_DATE]+"`) = '"+blnBulan+"'";
                WeCategory += " And YEAR(`rekMain`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_REG_DATE]+"`)='"+blnTahun+"')\n";
            }else if(statusTagihan.equals("2")){//sudah bayar
                WeCategory += " And (MONTH(`payment`.`"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_TGLTRANSAKSI]+"`) = '"+blnBulan+"'";
                WeCategory += " And YEAR(`payment`.`"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_TGLTRANSAKSI]+"`)='"+blnTahun+"')\n";
            }else{// all
                WeCategory += " And (MONTH(`rekMain`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_REG_DATE]+"`) = '"+blnBulan+"'";
                WeCategory += " And YEAR(`rekMain`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_REG_DATE]+"`)='"+blnTahun+"')\n";
            }
        }
        //pertahun
        if(tahun != "" && typeSearch.equals("3")){
            if(statusTagihan.equals("1")){
                WeCategory += " And YEAR(`rekMain`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_REG_DATE]+"`) = "+tahun;
            }else if(statusTagihan.equals("2")){
                WeCategory += " And YEAR(`payment`.`"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_TGLTRANSAKSI]+"`)='"+tahun+"'\n";
            }else{
                WeCategory += " And YEAR(`rekMain`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_REG_DATE]+"`) = "+tahun;
            }
        }
        //jatuh tempo
        if(jthTahun != "" && jthBulan != "" && typeSearch.equals("4")){
            WeCategory += " And MONTH(`rekMain`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_TANGGAL_SELESAI_IJIN]+"`) = "+jthBulan;
            WeCategory += " And YEAR(`rekMain`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_TANGGAL_SELESAI_IJIN]+"`) = "+jthTahun;
        }
        if(!statusRek.equals("") && statusRek.equals("3") ){//&& jenisPajak.equals(""+AppSetting.TYPE_REPORT_REKLAME)) {
           WeCategory += " AND rekMain."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_STATUS]+"="+statusRek+"\n";
        }else if(!statusRek.equals("")){// && jenisPajak.equals(""+AppSetting.TYPE_REPORT_REKLAME)){
            if(statusRek.equals("4")){
                WeCategory += " AND "+PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_ID_ESPTPD]+" NOT IN (SELECT "+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_NOID]+" FROM "+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+")\n";
            }else{
                WeCategory += " And rekMain."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_JENIS_PERMOHONAN]+"="+statusRek+"\n";
                WeCategory += " AND rekMain."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_STATUS]+"!=3\n";
            }
        }else{
            WeCategory += " AND rekMain."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_STATUS]+"!=3\n";
        }
        
        //mencari berdasrkan no pajak
        if(!noPajak.equals("")){
            WeCategory += " AND rekMain."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_NOMER_PAJAK]+"="+noPajak+"\n";
        }
        //mencari kecamatan
        if(kecamatan != 0){
            WeCategory += " AND rekdetail."+PstReklameSkpdDetail.fieldNames[PstReklameSkpdDetail.FLD_ID_KEC]+"="+kecamatan+"\n";
        }
        //mencari kecamatan
        if(kelurahan != 0){
            WeCategory += " AND rekdetail."+PstReklameSkpdDetail.fieldNames[PstReklameSkpdDetail.FLD_ID_KEL]+"="+kelurahan+"\n";
        }
        //mencari berdasarkan status tagihan blm bayar /sedah bayar
        if(statusTagihan.equals("2")){
            WeCategory += " AND tagihan.`KODE_ID_ESPTPD` IN ( SELECT `NO_ID` FROM `integrasi_pembayaran_phr_bank`)\n";
        }else if(statusTagihan.equals("1")){
            WeCategory += " AND tagihan.`KODE_ID_ESPTPD` NOT IN ( SELECT `NO_ID` FROM `integrasi_pembayaran_phr_bank`)\n";
        }
      
        int total = -1;
        ArrayList <HashMap> dataJbb = PstReklame_jbb.listJbbJoin(0, 0, WeCategory, "");
        total = dataJbb.size();
        
        try {
             result = getListReklameBlmBayar(total, request,WeCategory);
        } catch(Exception ex){
            System.out.println(ex);
        }
       
       return result;
    }
    public JSONObject getListReklameBlmBayar(int total, HttpServletRequest request,String whereClause) throws JSONException{
        int totalAfterFilter = total;
        JSONObject result = new JSONObject();
        JSONArray array = new JSONArray();
        String order = "";
        //format decimal
        String format = PstSystemProperty.getValueByName("FORMAT_RUPAIAH");
        DecimalFormat rupiah = new DecimalFormat(format);
        
        if (this.colOrder>=0){
            order += ""+colName+" "+dir+"";
        }
        
        String btnStlye = "style=\"width: 90%;margin: 0 0 5px 6px;\"";
        
        ArrayList <HashMap> dataJbb = PstReklame_jbb.listJbbJoin(start, amount, whereClause, order);
        
        for (int i =0 ; i<=dataJbb.size()-1;i++){
            HashMap<String,String> data = (HashMap) dataJbb.get(i);
            JSONArray ja = new JSONArray();
            String button = "";
            
            ja.put(""+data.get("NPWPD"));
            ja.put(data.get("TGLTRANS"));
            ja.put(data.get("NAMAUSAHA"));
            ja.put(data.get("NOPAJAK"));
            ja.put(data.get("TYPELAPORANNAME"));
            String statusRek = "";
            if(data.get("STATUSREK").equals("3")){
                statusRek = "Turun";
            }else{
                statusRek = ""+data.get("PERMOHONAN")+"";
            }
            if(data.get("TGLTRANS").equals("") && !data.get("STATUSREK").equals("3")){
                statusRek +=" (Belum)";
            }
            ja.put(""+statusRek);
            ja.put(data.get("REKISI"));
            ja.put("Rp."+rupiah.format(Double.valueOf(""+data.get("SETOR"))));
            ja.put(data.get("TGLTRANS"));
            //ja.put(""+data.get("TGLSETOR"));
            button = ""+
                    "<div class=\"dropdown print\" id='print' style=\"float: left\">\n" +
                    "<button class=\"btn btn-success btn-sm dropdown-toggle\" "
                    + "type=\"button\" "
                    + "id=\"menu1\" "
                    + "data-toggle=\"dropdown\" "
                    + "role=\"presentation\""
                    + ">Print</button>\n" +
                    " <ul class=\"dropdown-menu \" role=\"menu\" aria-labelledby=\"menu1\" style=\"position: absolute;margin-top:-50%;margin-left:-288%\">\n" +
                    "        <li class=\"printLaporan\" "
                                + "data-masapajak='"+data.get("MASSAPAJAK")+"' "
                                + "data-tahunpajak='"+data.get("TAHUNPAJAK")+"' "
                                + "data-npwpd='"+data.get("NPWPD")+"' "
                                + "data-idbadan='"+data.get("KODESKPD")+"' "
                                + "data-kategori='"+data.get("TYPELAPORAN")+"' "
                                + "data-typepajak='"+data.get("TYPEPAJAK")+"' "
                                + "data-approot=\"/dTaxintegration\" data-lampiran=\"1\">\n" +
                    "            <a role=\"menuitem\" tabindex=\"-1\" class=\"btn btn-success btn-sm\" "+btnStlye+">\n" +
                    "                <i class=\"icon icon-print printLaporan\" data-oid=\"\"></i>"+data.get("TYPELAPORANNAME")+"</a>\n" +
                    "        </li>\n" +
                    "</ul></div>";
            String checkTurun = "rekMain.`BADAN_ID` = "+data.get("BADANID")+" AND rekMain.`NOMER_PAJAK` = "+data.get("NOPAJAK")+" AND rekMain.`STATUS` = 3";
            if(PstReklame_jbb.checkRekTurun(checkTurun) && Double.valueOf(""+data.get("SETOR")) != 0){
                button += "<button type=\"button\" class=\"btn btn-warning btn-sm btnTarikJbb\" id='btnTarikJbb' value='"+data.get("JBBID")+"' style=\"right:10px;font-size:10px\"><i class=\"fa fa-pencil\"></i>Tarik Jbb</button>";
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
    public JSONObject listJbbSdhBayar(HttpServletRequest request, HttpServletResponse response,String user){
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
        String statusTagihan = FRMQueryString.requestString(request,"statusTagihan");
        String noPajak = FRMQueryString.requestString(request,"noPajak");
        int kecamatan = FRMQueryString.requestInt(request,FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_KEC_ID]);
        int kelurahan = FRMQueryString.requestInt(request,FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_KEL_ID]);
        Long kategoriRek = FRMQueryString.requestLong(request,FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_ID_KATEGORI]);
        String typeSearch = FRMQueryString.requestString(request,"typeSearch");
        String allsearch = FRMQueryString.requestString(request,"multisearch");
        
        String[] cols = {"namabadan.`"+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NPWPD]+"`", 
                        "payment.`"+PstPaymentPhrforPhrH.fieldNames[PstPaymentPhrforPhrH.FLD_TGLTRANSAKSI]+"`",
                        "namabadan.`"+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NAMA]+"`", 
                        "rekMain.`NOMER_PAJAK`",
                        "ketetapan.`"+PstViewJenisKetetapan.fieldNames[PstViewJenisKetetapan.FLD_JENIS_KETETAPAN]+"`", 
                        "tagihan.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_TAHUN_PAJAK]+"`",
                        "tb_jbb.`"+PstReklame_jbb.fieldNames[PstReklame_jbb.FLD_JBB_SETOR]+"`",
                        "tb_jbb.`"+PstReklame_jbb.fieldNames[PstReklame_jbb.FLD_JBB_TGL_SETOR]+"`",
                        "tb_jbb.`"+PstReklame_jbb.fieldNames[PstReklame_jbb.FLD_JBB_TARIK]+"`",
                        "tb_jbb.`"+PstReklame_jbb.fieldNames[PstReklame_jbb.FLD_JBB_TGL_TARIK]+"`"};
      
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
        this.searchTerm = allsearch;//request.getParameter("sSearch");
        this.colName = colName;
        this.dir = dir;
        this.start = start;
        this.colOrder = col;
        
        
        String whereClause =" 1=1 ";
        
        if (this.searchTerm == null){       
            whereClause += "";
        }else{
            whereClause +=" AND (tagihan."+PstESPTPD.fieldNames[PstESPTPD.FLD_NPWPD]+" like '%"+searchTerm+"%'";
            whereClause +=" or payment."+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_TGLTRANSAKSI]+" like '%"+searchTerm+"%'";
            whereClause +=" or namabadan."+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NAMA_BADAN]+" like '%"+searchTerm+"%'";
            whereClause +=" or rekMain."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_NOMER_PAJAK]+" like '%"+searchTerm+"%'";
            whereClause +=" or ketetapan."+PstJenisKetetapan.fieldNames[PstJenisKetetapan.FLD_JENIS_KETETAPAN_NAME]+" like '%"+searchTerm+"%'";
            whereClause +=" or rekPermo."+PstReklamepermohonan.fieldNames[PstReklamepermohonan.FLD_JENIS_PERMOHONAN]+" like '%"+searchTerm+"%'";
            whereClause +=" or rekMain."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_REKLAME_ISI]+" like '%"+searchTerm+"%'";
            whereClause += ")";
        }
        
        //per hari
        if(!tglawal.equals("0") && !tglakhir.equals("0") && typeSearch.equals("1")){
            if(statusTagihan.equals("1")){
                whereClause += " AND `rekMain`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_TANGGAL_SELESAI_IJIN]+"` BETWEEN '"+tglawal+"' AND '"+tglakhir+" 23:59:59' \n";
            }else if(statusTagihan.equals("2")){
                whereClause += " And `payment`.`"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_TGLTRANSAKSI]+"` BETWEEN '"+tglawal+"' AND '"+tglakhir+" 23:59:59' \n"; 
            }else{
                whereClause += " And tagihan.`TGL_INPUT` BETWEEN '"+tglawal+"' AND '"+tglakhir+" 23:59:59' "; 
            }
        }
       
        String WeCategory = " "+whereClause;
        if(jenisPajak != ""){
           WeCategory +=" And "+PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_PAJAK]+"="+jenisPajak;
        }
        if(jenisDokumen != ""){
            WeCategory +=" And "+PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_LAPORAN]+"="+jenisDokumen;
        }
        if(abtJenis != "") {
           WeCategory += " And "+PstNamaBadan.fieldNames[PstNamaBadan.FLD_ABT_JENIS_ID]+"="+abtJenis;
        }
        if(jenisUsaha != ""){
            WeCategory += " And "+PstNamaBadan.fieldNames[PstNamaBadan.FLD_KODE_JENIS_USAHA]+"="+jenisUsaha;
        }
        if(jenisUsaha != ""){
            WeCategory += " And "+PstNamaBadan.fieldNames[PstNamaBadan.FLD_KODE_JENIS_USAHA]+"="+jenisUsaha;
        }
        //kategori rek
        if(kategoriRek != 0){
            WeCategory += " AND rekMain."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_ID_KATEGORI]+"="+kategoriRek+"\n";
        }
        //per bulan
        if(blnBulan != "" && blnTahun != "" && typeSearch.equals("2")){
            if(statusTagihan.equals("1")){
                WeCategory += " And (MONTH(`rekMain`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_TANGGAL_SELESAI_IJIN]+"`) = '"+blnBulan+"'";
                WeCategory += " And YEAR(`rekMain`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_TANGGAL_SELESAI_IJIN]+"`)='"+blnTahun+"')\n";
            }else if(statusTagihan.equals("2")){
                WeCategory += " And (MONTH(`payment`.`"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_TGLTRANSAKSI]+"`) = '"+blnBulan+"'";
                WeCategory += " And YEAR(`payment`.`"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_TGLTRANSAKSI]+"`)='"+blnTahun+"')\n";
            }else{
                WeCategory += " And (MONTH(tagihan."+PstESPTPD.fieldNames[PstESPTPD.FLD_TGL_INPUT]+") = '"+blnBulan+"'";
                WeCategory += " And YEAR(tagihan."+PstESPTPD.fieldNames[PstESPTPD.FLD_TGL_INPUT]+") = '"+blnTahun+"')";
            }
        }
        //pertahun
        if(tahun != "" && typeSearch.equals("3")){
            if(statusTagihan.equals("1")){
                WeCategory += " And YEAR(`rekMain`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_TANGGAL_SELESAI_IJIN]+"`)='"+tahun+"'\n";
            }else if(statusTagihan.equals("2")){
                WeCategory += " And YEAR(`payment`.`"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_TGLTRANSAKSI]+"`)='"+tahun+"'\n";
            }else{
                WeCategory += " And YEAR(tagihan."+PstESPTPD.fieldNames[PstESPTPD.FLD_TGL_INPUT]+") = "+tahun;
            }
        }
        //jatuh tempo
        if(jthTahun != "" && jthBulan != "" && typeSearch.equals("4")){
            WeCategory += " And MONTH(`rekMain`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_TANGGAL_SELESAI_IJIN]+"`) = "+jthBulan;
            WeCategory += " And YEAR(`rekMain`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_TANGGAL_SELESAI_IJIN]+"`) = "+jthTahun;
        }
        if(statusRek != "" && statusRek.equals("3") ){//&& jenisPajak.equals(""+AppSetting.TYPE_REPORT_REKLAME)) {
           WeCategory += " AND rekMain."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_STATUS]+"="+statusRek+"\n";
        }else if(statusRek != ""){// && jenisPajak.equals(""+AppSetting.TYPE_REPORT_REKLAME)){
            if(statusRek.equals("4")){
                WeCategory += " AND "+PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_ID_ESPTPD]+" NOT IN (SELECT "+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_NOID]+" FROM "+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+")\n";
            }else{
                WeCategory += " And rekMain."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_JENIS_PERMOHONAN]+"="+statusRek+"\n";
                WeCategory += " AND rekMain."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_STATUS]+"!=3\n";
            }
        }
        //mencari berdasrkan no pajak
        if(!noPajak.equals("")){
            WeCategory += " AND rekMain."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_NOMER_PAJAK]+"="+noPajak+"\n";
        }
        //mencari kecamatan
        if(kecamatan != 0){
            WeCategory += " AND rekdetail."+PstReklameSkpdDetail.fieldNames[PstReklameSkpdDetail.FLD_ID_KEC]+"="+kecamatan+"\n";
        }
        //mencari kecamatan
        if(kelurahan != 0){
            WeCategory += " AND rekdetail."+PstReklameSkpdDetail.fieldNames[PstReklameSkpdDetail.FLD_ID_KEL]+"="+kelurahan+"\n";
        }
        //mencari berdasarkan status tagihan blm bayar /sedah bayar
        if(statusTagihan.equals("2")){
            //WeCategory += " AND tagihan.`KODE_ID_ESPTPD` IN ( SELECT `NO_ID` FROM `integrasi_pembayaran_phr_bank`)\n";
        }else if(statusTagihan.equals("1")){
            WeCategory += " AND tagihan.`KODE_ID_ESPTPD` NOT IN ( SELECT `NO_ID` FROM `integrasi_pembayaran_phr_bank`)\n";
        }
      
        int total = -1;
        ArrayList <HashMap> dataJbb = PstReklame_jbb.listJbbJoinSdhBayar(0, 0, WeCategory, "");
        total = dataJbb.size();
        
        try {
             result = getListReklameSdhBayar(total, request,WeCategory);
        } catch(Exception ex){
            System.out.println(ex);
        }
       
       return result;
    }
    public JSONObject getListReklameSdhBayar(int total, HttpServletRequest request,String whereClause) throws JSONException{
        int totalAfterFilter = total;
        JSONObject result = new JSONObject();
        JSONArray array = new JSONArray();
        String order = "";
        //format decimal
        String format = PstSystemProperty.getValueByName("FORMAT_RUPAIAH");
        DecimalFormat rupiah = new DecimalFormat(format);
        
        if (this.colOrder>=0){
            order += ""+colName+" "+dir+"";
        }
        
        ArrayList <HashMap> dataJbb = PstReklame_jbb.listJbbJoinSdhBayar(start, amount, whereClause, order);
         
        for (int i =0 ; i<=dataJbb.size()-1;i++){
            HashMap<String,String> data = (HashMap) dataJbb.get(i);
            JSONArray ja = new JSONArray();
            String button = "";
            
            ja.put(""+data.get("NPWPD"));
            ja.put(data.get("TGLTRANS"));
            ja.put(data.get("NAMAUSAHA"));
            ja.put(data.get("NOPAJAK"));
            ja.put(data.get("TYPELAPORANNAME"));
            String statusRek = "";
            if(data.get("STATUSREK").equals("3")){
                statusRek = "Turun";
            }else{
                statusRek = ""+data.get("PERMOHONAN")+"";
            }
            if(data.get("TGLTRANS").equals("")){
                statusRek +=" (Belum)";
            }
            ja.put(""+statusRek);
            ja.put(data.get("REKISI"));
            ja.put("Rp."+rupiah.format(Double.valueOf(""+data.get("SETOR"))));
            ja.put(data.get("TGLTRANS"));
            //ja.put(""+data.get("TGLSETOR"));
            button = ""+
                    "<div class=\"dropdown\" style=\"float: left\">\n" +
                    "<button class=\"btn btn-success btn-sm dropdown-toggle\" "
                    + "type=\"button\" "
                    + "id=\"menu1\" "
                    + "data-toggle=\"dropdown\" "
                    + "role=\"presentation\""
                    + ">Print</button>\n" +
                    " <ul class=\"dropdown-menu \" role=\"menu\" aria-labelledby=\"menu1\" style=\"position: absolute;margin-top:-50%;margin-left:-288%\">\n" +
                    "        <li class=\"printLaporan\" "
                                + "data-masapajak='"+data.get("MASSAPAJAK")+"' "
                                + "data-tahunpajak='"+data.get("TAHUNPAJAK")+"' "
                                + "data-npwpd='"+data.get("NPWPD")+"' "
                                + "data-idbadan='"+data.get("KODESKPD")+"' "
                                + "data-kategori='"+data.get("TYPELAPORAN")+"' "
                                + "data-typepajak='"+data.get("TYPEPAJAK")+"' "
                                + "data-approot=\"/dTaxintegration\" data-lampiran=\"1\">\n" +
                    "            <a role=\"menuitem\" tabindex=\"-1\" class=\"btn btn-outline-success\" style=\"cursor:pointer;border:none;width:100%\">\n" +
                    "                <i class=\"icon icon-print printLaporan\" data-oid=\"\"></i>"+data.get("TYPELAPORANNAME")+"</a>\n" +
                    "        </li>\n" +
                    "</ul></div>";
            //String checkTurun = "rekMain.`BADAN_ID` = "+data.get("BADANID")+" AND rekMain.`NOMER_PAJAK` = "+data.get("NOPAJAK")+" AND rekMain.`STATUS` = 3";
//            if(PstReklame_jbb.checkRekTurun(checkTurun) && Double.valueOf(""+data.get("SETOR")) != 0){
//                button += "<button type=\"button\" class=\"btn btn-warning btn-sm btnTarikJbb\" id='btnTarikJbb' value='"+data.get("JBBID")+"' style=\"right:10px;font-size:10px\"><i class=\"fa fa-pencil\"></i>Tarik Jbb</button>";
//            }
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
    public JSONObject listTghJbbParent(HttpServletRequest request, HttpServletResponse response,String user){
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
        String statusTagihan = FRMQueryString.requestString(request,"statusTagihan");
        String noPajak = FRMQueryString.requestString(request,"noPajak");
        String kecamatan = FRMQueryString.requestString(request,FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_KEC_ID]);
        String kelurahan = FRMQueryString.requestString(request,FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_KEL_ID]);
        
        String typeSearch = FRMQueryString.requestString(request,"typeSearch");
        
        String[] cols = {
                            "bdn.`"+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NPWPD]+"`", 
                            "tb_rekmain.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_KODE_SKPD]+"`",
                            "tb_rekmain.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_NOMER_PAJAK]+"`",
                            "bdn.`"+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NAMA]+"`", 
                            "pajak.`"+PstJenisPajak.fieldNames[PstJenisPajak.FLD_NAMA]+"`",
                            "ketetapan.`"+PstViewJenisKetetapan.fieldNames[PstViewJenisKetetapan.FLD_JENIS_KETETAPAN]+"`"
                        };
      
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
            whereClause += "";
        }else{
            whereClause +=" AND (bdn.`"+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NPWPD]+"` like '%"+this.searchTerm+"%'";
            whereClause +=" or tb_rekmain.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_KODE_SKPD]+"` like '%"+this.searchTerm+"%'";
            whereClause +=" or tb_rekmain.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_NOMER_PAJAK]+"` like '%"+this.searchTerm+"%'";
            whereClause +=" or bdn.`"+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NAMA]+"` like '%"+this.searchTerm+"%'";
            whereClause +=" or pajak.`"+PstJenisPajak.fieldNames[PstJenisPajak.FLD_NAMA]+"` like '%"+this.searchTerm+"%'";
            whereClause +=" or ketetapan.`"+PstViewJenisKetetapan.fieldNames[PstViewJenisKetetapan.FLD_JENIS_KETETAPAN]+"` like '%"+this.searchTerm+"%'";
            whereClause += ")";

            
        }
        
        String getoidSdhBayar = gOidSdhBayar(""+AppSetting.TYPE_REPORT_REKLAME, "", "", "", "", "", "");
       whereClause += " AND tb_rekmain.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_KODE_SKPD]+"` NOT IN "+
                    "("+getoidSdhBayar+")";
        int total = -1;
        ArrayList tagihanJbb = PstReklame_jbb.listFindJbb(0, 5, whereClause, "");
        total = tagihanJbb.size();
        
        try {
             result = getTghJbbParent(total, request,whereClause);
        } catch(Exception ex){
            System.out.println(ex);
        }
       
       return result;
    }
    public JSONObject getTghJbbParent(int total, HttpServletRequest request,String whereClause) throws JSONException{
        int totalAfterFilter = total;
        JSONObject result = new JSONObject();
        JSONArray array = new JSONArray();
        String order = "";
        //format decimal
        String format = PstSystemProperty.getValueByName("FORMAT_RUPAIAH");
        DecimalFormat rupiah = new DecimalFormat(format);
        
        if (this.colOrder>=0){
            order += ""+colName+" "+dir+"";
        }
        
         ArrayList tagihanJbb = PstReklame_jbb.listFindJbb(start, amount, whereClause, "");
        
        for (int i =0 ; i<=tagihanJbb.size()-1;i++){
            HashMap<String,String> data = (HashMap) tagihanJbb.get(i);
            JSONArray ja = new JSONArray();
            String button = "";
            
            ja.put(""+data.get("NPWPD"));
            ja.put(data.get("NOSKPDMAIN"));
            ja.put(data.get("NOWP"));
            ja.put(data.get("NAMA"));
            ja.put(data.get("PAJAK"));
            ja.put(data.get("KETETAPAN"));
            ja.put(data.get("KETETAPAN"));
            button += "<button data-jenis='"+data.get("TYPEPAJAK")+"' type='button' class='btn btn-warning btn-sm btnCheck'"
                    + " data-masa='"+Integer.valueOf(data.get("MASSAPAJAK"))+"'"
                    + " data-tahun='"+data.get("TAHUNPAJAK")+"'"
                    + " data-npwpd='"+data.get("NPWPD")+"'"
                    + " value='"+data.get("NOSKPD")+ "'><i class=\"fas fa-check\"></i></button>";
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
    
    //table belum bayar
    public JSONObject listJbbBlmPengembalian(HttpServletRequest request, HttpServletResponse response,String user){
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
        String statusTagihan = FRMQueryString.requestString(request,"statusTagihan");
        String noPajak = FRMQueryString.requestString(request,"noPajak");
        int kecamatan = FRMQueryString.requestInt(request,FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_KEC_ID]);
        int kelurahan = FRMQueryString.requestInt(request,FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_KEL_ID]);
        Long kategoriRek = FRMQueryString.requestLong(request,FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_ID_KATEGORI]);
        String allsearch = FRMQueryString.requestString(request,"multisearch");
        
        String typeSearch = FRMQueryString.requestString(request,"typeSearch");
        
        String[] cols = {"namabadan.`"+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NPWPD]+"`", 
                        "payment.`"+PstPaymentPhrforPhrH.fieldNames[PstPaymentPhrforPhrH.FLD_TGLTRANSAKSI]+"`",
                        "namabadan.`"+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NAMA]+"`", 
                        "tagihan.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_MASA_PAJAK]+"`", 
                        "tagihan.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_TAHUN_PAJAK]+"`",
                        "tb_jbb.`"+PstReklame_jbb.fieldNames[PstReklame_jbb.FLD_JBB_SETOR]+"`",
                        "tb_jbb.`"+PstReklame_jbb.fieldNames[PstReklame_jbb.FLD_JBB_TGL_SETOR]+"`",
                        "tb_jbb.`"+PstReklame_jbb.fieldNames[PstReklame_jbb.FLD_JBB_TARIK]+"`",
                        "tb_jbb.`"+PstReklame_jbb.fieldNames[PstReklame_jbb.FLD_JBB_TGL_TARIK]+"`"};
      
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
        this.searchTerm = allsearch;//request.getParameter("sSearch");
        this.colName = colName;
        this.dir = dir;
        this.start = start;
        this.colOrder = col;
        
        
        String whereClause =" 1=1 ";
        
        if (this.searchTerm == null){       
            whereClause += "";
        }else{
            whereClause +=" AND (tagihan."+PstESPTPD.fieldNames[PstESPTPD.FLD_NPWPD]+" like '%"+searchTerm+"%'";
            whereClause +=" or namabadan."+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NAMA_BADAN]+" like '%"+searchTerm+"%'";
            whereClause +=" or rekMain."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_NOMER_PAJAK]+" like '%"+searchTerm+"%'";
            whereClause +=" or ketetapan."+PstJenisKetetapan.fieldNames[PstJenisKetetapan.FLD_JENIS_KETETAPAN_NAME]+" like '%"+searchTerm+"%'";
            whereClause +=" or rekPermo."+PstReklamepermohonan.fieldNames[PstReklamepermohonan.FLD_JENIS_PERMOHONAN]+" like '%"+searchTerm+"%'";
            whereClause +=" or rekMain."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_REKLAME_ISI]+" like '%"+searchTerm+"%'";
            whereClause += ")";
        }
        
        //per hari
        if(!tglawal.equals("0") && !tglakhir.equals("0") && typeSearch.equals("1")){
            if(statusTagihan.equals("1")){
                whereClause += " And `rekMain`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_REG_DATE]+"` BETWEEN '"+tglawal+"' AND '"+tglakhir+" 23:59:59' "; 
            }else if(statusTagihan.equals("2")){
                whereClause += " And `payment`.`"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_TGLTRANSAKSI]+"` BETWEEN '"+tglawal+"' AND '"+tglakhir+" 23:59:59' \n"; 
            }else{
                whereClause += " And `rekMain`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_REG_DATE]+"` BETWEEN '"+tglawal+"' AND '"+tglakhir+" 23:59:59' "; 
            }
        }
       
        String WeCategory = " "+whereClause;
        if(jenisPajak != ""){
           WeCategory +=" And "+PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_PAJAK]+"="+jenisPajak;
        }
        if(jenisDokumen != ""){
            WeCategory +=" And "+PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_LAPORAN]+"="+jenisDokumen;
        }
        if(abtJenis != "") {
           WeCategory += " And "+PstNamaBadan.fieldNames[PstNamaBadan.FLD_ABT_JENIS_ID]+"="+abtJenis;
        }
        if(jenisUsaha != ""){
            WeCategory += " And "+PstNamaBadan.fieldNames[PstNamaBadan.FLD_KODE_JENIS_USAHA]+"="+jenisUsaha;
        }
        if(jenisUsaha != ""){
            WeCategory += " And "+PstNamaBadan.fieldNames[PstNamaBadan.FLD_KODE_JENIS_USAHA]+"="+jenisUsaha;
        }
        //kategori rek
        if(kategoriRek != 0){
            WeCategory += " AND rekMain."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_ID_KATEGORI]+"="+kategoriRek+"\n";
        }
        //per bulan
        if(blnBulan != "" && blnTahun != "" && typeSearch.equals("2")){
            if(statusTagihan.equals("1")){//belum bayar
                WeCategory += " And (MONTH(`rekMain`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_REG_DATE]+"`) = '"+blnBulan+"'";
                WeCategory += " And YEAR(`rekMain`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_REG_DATE]+"`)='"+blnTahun+"')\n";
            }else if(statusTagihan.equals("2")){//sudah bayar
                WeCategory += " And (MONTH(`rekMain`.`"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_TGLTRANSAKSI]+"`) = '"+blnBulan+"'";
                WeCategory += " And YEAR(`rekMain`.`"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_TGLTRANSAKSI]+"`)='"+blnTahun+"')\n";
            }else{// all
                WeCategory += " And (MONTH(`rekMain`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_REG_DATE]+"`) = '"+blnBulan+"'";
                WeCategory += " And YEAR(`rekMain`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_REG_DATE]+"`)='"+blnTahun+"')\n";
            }
        }
        //pertahun
        if(tahun != "" && typeSearch.equals("3")){
            if(statusTagihan.equals("1")){
                WeCategory += " And YEAR(`rekMain`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_REG_DATE]+"`) = "+tahun;
            }else if(statusTagihan.equals("2")){
                WeCategory += " And YEAR(`payment`.`"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_TGLTRANSAKSI]+"`)='"+tahun+"'\n";
            }else{
                WeCategory += " And YEAR(`rekMain`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_REG_DATE]+"`) = "+tahun;
            }
        }
        //jatuh tempo
        if(jthTahun != "" && jthBulan != "" && typeSearch.equals("4")){
            WeCategory += " And MONTH(`rekMain`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_TANGGAL_SELESAI_IJIN]+"`) = "+jthBulan;
            WeCategory += " And YEAR(`rekMain`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_TANGGAL_SELESAI_IJIN]+"`) = "+jthTahun;
        }
        if(statusRek != "" && statusRek.equals("3") ){//&& jenisPajak.equals(""+AppSetting.TYPE_REPORT_REKLAME)) {
           WeCategory += " AND rekMain."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_STATUS]+"="+statusRek+"\n";
        }else if(statusRek != ""){// && jenisPajak.equals(""+AppSetting.TYPE_REPORT_REKLAME)){
            if(statusRek.equals("4")){
                WeCategory += " AND "+PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_ID_ESPTPD]+" NOT IN (SELECT "+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_NOID]+" FROM "+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+")\n";
            }else{
                WeCategory += " And rekMain."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_JENIS_PERMOHONAN]+"="+statusRek+"\n";
                WeCategory += " AND rekMain."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_STATUS]+"!=3\n";
            }
        }
        //mencari berdasrkan no pajak
        if(!noPajak.equals("")){
            WeCategory += " AND rekMain."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_NOMER_PAJAK]+"="+noPajak+"\n";
        }
        //mencari kecamatan
        if(kecamatan != 0){
            WeCategory += " AND rekdetail."+PstReklameSkpdDetail.fieldNames[PstReklameSkpdDetail.FLD_ID_KEC]+"="+kecamatan+"\n";
        }
        //mencari kecamatan
        if(kelurahan != 0){
            WeCategory += " AND rekdetail."+PstReklameSkpdDetail.fieldNames[PstReklameSkpdDetail.FLD_ID_KEL]+"="+kelurahan+"\n";
        }
        
        WeCategory += " AND `rekMain`.`STATUS` = "+AppSetting.JNS_PERMOHONAN_TURUN+"\n";
        WeCategory += " AND ISNULL(tb_jbb."+PstReklame_jbb.fieldNames[PstReklame_jbb.FLD_JBB_TGL_TARIK]+")\n";
        WeCategory += " AND tb_jbb."+PstReklame_jbb.fieldNames[PstReklame_jbb.FLD_JBB_TARIK]+"=0\n";
        WeCategory += " AND rekMain.`SKPD_MAIN_ID` NOT IN (SELECT `ID_SKPD_TURUN` FROM `reklame_jbb_return` )";
        
        int total = -1;
        ArrayList <HashMap> dataJbb = PstReklame_jbb.listJbbJoinPengembalian(0, 0, WeCategory, "");
        total = dataJbb.size();
        
        try {
             result = getJbbBlmPengembalian(total, request,WeCategory);
        } catch(Exception ex){
            System.out.println(ex);
        }
       
       return result;
    }
    public JSONObject getJbbBlmPengembalian(int total, HttpServletRequest request,String whereClause) throws JSONException{
        int totalAfterFilter = total;
        JSONObject result = new JSONObject();
        JSONArray array = new JSONArray();
        String order = "";
        //format decimal
        String format = PstSystemProperty.getValueByName("FORMAT_RUPAIAH");
        DecimalFormat rupiah = new DecimalFormat(format);
        
        if (this.colOrder>=0){
            order += ""+colName+" "+dir+"";
        }
        
        ArrayList <HashMap> dataJbb = PstReklame_jbb.listJbbJoinPengembalian(start, amount, whereClause, order);
        
        for (int i =0 ; i<=dataJbb.size()-1;i++){
            HashMap<String,String> data = (HashMap) dataJbb.get(i);
            JSONArray ja = new JSONArray();
            String button = "";
            
            String setor = "0";
            String tarik = "0";
            String tglSetor = "";
            String tglTarik = "";
            String skpdMain = "0";
            String skpdParent = data.get("SKPDPARENT");
            boolean chek = true;
            while (chek) { 
                String WrGetOld = " rekMain."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_NOMER_PAJAK]+"="+data.get("NOPAJAK");
                WrGetOld += " AND rekMain."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_SKPD_MAIN_ID]+"="+skpdParent;//baru
                ArrayList <HashMap> getOldData = PstReklame_jbb.listJbbJoin(0, 0, WrGetOld, "");
                if(getOldData.size()>0){
                    HashMap<String,String> dataOld = (HashMap) getOldData.get(0);
                    setor = ""+dataOld.get("SETOR");
                    tglSetor = ""+dataOld.get("TGLSETOR");
                    tglTarik = ""+dataOld.get("TGLTARIK");
                    skpdMain = ""+dataOld.get("SKPDMAINID");
                    tarik = ""+dataOld.get("TARIK");
                    skpdParent = ""+dataOld.get("SKPDPARENT");
                    if(String.valueOf(dataOld.get("JNSPERMO")).equals("1")){
                        skpdParent = skpdMain;
                        chek = false;
                    }
                }else{
                    chek = false;
                }
            }
            
            ja.put(""+data.get("NPWPD"));
            ja.put(data.get("NAMAUSAHA"));
            ja.put(data.get("NOPAJAK"));
            ja.put(data.get("KETETAPANNAME"));
            ja.put(data.get("REKLMAEISI"));
            ja.put(data.get("MULAIIJIN"));
            ja.put(data.get("AKHIRIJIN"));
            ja.put(""+tglSetor);
            ja.put("Rp."+rupiah.format(Double.valueOf(""+setor)));
            ja.put(""+tglTarik);
            ja.put("Rp."+rupiah.format(Double.valueOf(""+tarik)));
            double saldo = Double.valueOf(""+setor) - Double.valueOf(""+tarik);
            ja.put("Rp."+rupiah.format(saldo));
            button = "";
            
            button += "<div class=\"dropdown print\" id='print' style=\"float: left\">\n" +
            "<button class=\"btn btn-success btn-sm dropdown-toggle\" type=\"button\" id=\"menu1\" data-toggle=\"dropdown\" data-masa-pajak=\"\" data-tahun-pajak=\"\" data-npwpd=\"\" data-idbadan=\"\" data-kategori=\"404\" data-approot=\"/dTaxintegration\" data-lampiran=\"1\" role=\"presentation\">\n" +
            "Print"+
            "</button>\n"
            + "<ul class=\"dropdown-menu \" role=\"menu\" aria-labelledby=\"menu1\" style=\"position: absolute;margin-top: -54%;margin-left: -288%;\">\n";  
                //Vector getKetetapan = PstViewJenisKetetapan.listKetetapan(0, 0, PstViewJenisKetetapan.fieldNames[PstViewJenisKetetapan.FLD_JENIS_KETETAPAN_ID]+"="+data.get("TYPELAPORAN"), "");
                    String typepajak = "0";
                    button +=  "" +
                    "        <li class=\"printLaporan\" "
                    + "data-masapajak='"+data.get("MASSAPAJAK")+"'"
                    + "data-tahun-pajak='"+data.get("TAHUNPAJAK")+"'"
                    + "data-npwpd='"+data.get("NPWPD")+"'"
                    + "data-idbadan='"+data.get("KODESKPD")+"' "
                    + "data-typepajak='"+typepajak+"' "
                    + "data-kategori='0' "
                    + "data-approot='/dTaxintegration'"
                    + "data-lampiran='1'"
                    + ">\n" +
                                "<a role=\"menuitem\" tabindex=\"-1\" class='btn btn-outline-success' style=\"cursor:pointer;border:none;width:100%\">\n" +
                                "<i class=\"icon icon-print printLaporan\" ></i> Cetak "+data.get("KETETAPANNAME")+"</a>\n" +
                            "</li>\n";
            button +=   "</ul>";
            button +="</div>" ;
            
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
    
    //table belum bayar
    public JSONObject listJbbPengem(HttpServletRequest request, HttpServletResponse response,String user){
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
        String statusTagihan = FRMQueryString.requestString(request,"statusTagihan");
        String noPajak = FRMQueryString.requestString(request,"noPajak");
        String kecamatan = FRMQueryString.requestString(request,FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_KEC_ID]);
        String kelurahan = FRMQueryString.requestString(request,FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_KEL_ID]);
        Long kategoriRek = FRMQueryString.requestLong(request,FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_ID_KATEGORI]);
        
        String typeSearch = FRMQueryString.requestString(request,"typeSearch");
        
        String[] cols = {"namabadan.`"+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NPWPD]+"`", 
                        "payment.`"+PstPaymentPhrforPhrH.fieldNames[PstPaymentPhrforPhrH.FLD_TGLTRANSAKSI]+"`",
                        "namabadan.`"+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NAMA]+"`", 
                        "tagihan.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_MASA_PAJAK]+"`", 
                        "tagihan.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_TAHUN_PAJAK]+"`",
                        "tb_jbb.`"+PstReklame_jbb.fieldNames[PstReklame_jbb.FLD_JBB_SETOR]+"`",
                        "tb_jbb.`"+PstReklame_jbb.fieldNames[PstReklame_jbb.FLD_JBB_TGL_SETOR]+"`",
                        "tb_jbb.`"+PstReklame_jbb.fieldNames[PstReklame_jbb.FLD_JBB_TARIK]+"`",
                        "tb_jbb.`"+PstReklame_jbb.fieldNames[PstReklame_jbb.FLD_JBB_TGL_TARIK]+"`"};
      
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
            whereClause += "";
        }else{
            whereClause +=" AND (tagihan."+PstESPTPD.fieldNames[PstESPTPD.FLD_NPWPD]+" like '%"+searchTerm+"%'";
            whereClause +=" or namabadan."+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NAMA_BADAN]+" like '%"+searchTerm+"%'";
            whereClause +=" or rekMain."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_NOMER_PAJAK]+" like '%"+searchTerm+"%'";
            whereClause +=" or ketetapan."+PstJenisKetetapan.fieldNames[PstJenisKetetapan.FLD_JENIS_KETETAPAN_NAME]+" like '%"+searchTerm+"%'";
            whereClause +=" or rekPermo."+PstReklamepermohonan.fieldNames[PstReklamepermohonan.FLD_JENIS_PERMOHONAN]+" like '%"+searchTerm+"%'";
            whereClause +=" or rekMain."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_REKLAME_ISI]+" like '%"+searchTerm+"%'";
            whereClause += ")";
        }
        
        //per hari
        if(!tglawal.equals("0") && !tglakhir.equals("0") && typeSearch.equals("1")){
            if(statusTagihan.equals("1")){
                whereClause += " And `rekMain`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_REG_DATE]+"` BETWEEN '"+tglawal+"' AND '"+tglakhir+" 23:59:59' "; 
            }else if(statusTagihan.equals("2")){
                whereClause += " And `payment`.`"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_TGLTRANSAKSI]+"` BETWEEN '"+tglawal+"' AND '"+tglakhir+" 23:59:59' \n"; 
            }else{
                whereClause += " And `rekMain`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_REG_DATE]+"` BETWEEN '"+tglawal+"' AND '"+tglakhir+" 23:59:59' "; 
            }
        }
       
        String WeCategory = " "+whereClause;
        if(jenisPajak != ""){
           WeCategory +=" And "+PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_PAJAK]+"="+jenisPajak;
        }
        if(jenisDokumen != ""){
            WeCategory +=" And "+PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_LAPORAN]+"="+jenisDokumen;
        }
        if(abtJenis != "") {
           WeCategory += " And "+PstNamaBadan.fieldNames[PstNamaBadan.FLD_ABT_JENIS_ID]+"="+abtJenis;
        }
        if(jenisUsaha != ""){
            WeCategory += " And "+PstNamaBadan.fieldNames[PstNamaBadan.FLD_KODE_JENIS_USAHA]+"="+jenisUsaha;
        }
        if(jenisUsaha != ""){
            WeCategory += " And "+PstNamaBadan.fieldNames[PstNamaBadan.FLD_KODE_JENIS_USAHA]+"="+jenisUsaha;
        }
        //kategori rek
        if(kategoriRek != 0){
            WeCategory += " AND rekMain."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_ID_KATEGORI]+"="+kategoriRek+"\n";
        }
        //per bulan
        if(blnBulan != "" && blnTahun != "" && typeSearch.equals("2")){
            if(statusTagihan.equals("1")){//belum bayar
                WeCategory += " And (MONTH(`rekMain`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_REG_DATE]+"`) = '"+blnBulan+"'";
                WeCategory += " And YEAR(`rekMain`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_REG_DATE]+"`)='"+blnTahun+"')\n";
            }else if(statusTagihan.equals("2")){//sudah bayar
                WeCategory += " And (MONTH(`rekMain`.`"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_TGLTRANSAKSI]+"`) = '"+blnBulan+"'";
                WeCategory += " And YEAR(`rekMain`.`"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_TGLTRANSAKSI]+"`)='"+blnTahun+"')\n";
            }else{// all
                WeCategory += " And (MONTH(`rekMain`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_REG_DATE]+"`) = '"+blnBulan+"'";
                WeCategory += " And YEAR(`rekMain`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_REG_DATE]+"`)='"+blnTahun+"')\n";
            }
        }
        //pertahun
        if(tahun != "" && typeSearch.equals("3")){
            if(statusTagihan.equals("1")){
                WeCategory += " And YEAR(`rekMain`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_REG_DATE]+"`) = "+tahun;
            }else if(statusTagihan.equals("2")){
                WeCategory += " And YEAR(`payment`.`"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_TGLTRANSAKSI]+"`)='"+tahun+"'\n";
            }else{
                WeCategory += " And YEAR(`rekMain`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_REG_DATE]+"`) = "+tahun;
            }
        }
        //jatuh tempo
        if(jthTahun != "" && jthBulan != "" && typeSearch.equals("4")){
            WeCategory += " And MONTH(`rekMain`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_TANGGAL_SELESAI_IJIN]+"`) = "+jthBulan;
            WeCategory += " And YEAR(`rekMain`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_TANGGAL_SELESAI_IJIN]+"`) = "+jthTahun;
        }
        if(statusRek != "" && statusRek.equals("3") ){//&& jenisPajak.equals(""+AppSetting.TYPE_REPORT_REKLAME)) {
           WeCategory += " AND rekMain."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_STATUS]+"="+statusRek+"\n";
        }else if(statusRek != ""){// && jenisPajak.equals(""+AppSetting.TYPE_REPORT_REKLAME)){
            if(statusRek.equals("4")){
                WeCategory += " AND "+PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_ID_ESPTPD]+" NOT IN (SELECT "+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_NOID]+" FROM "+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+")\n";
            }else{
                WeCategory += " And rekMain."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_JENIS_PERMOHONAN]+"="+statusRek+"\n";
                WeCategory += " AND rekMain."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_STATUS]+"!=3\n";
            }
        }
        //mencari berdasrkan no pajak
        if(!noPajak.equals("")){
            WeCategory += " AND rekMain."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_NOMER_PAJAK]+" like '%"+noPajak+"%'\n";
        }
        //mencari kecamatan
        if(!kecamatan.equals("")){
            WeCategory += " AND rekdetail."+PstReklameSkpdDetail.fieldNames[PstReklameSkpdDetail.FLD_ID_KEC]+"="+kecamatan+"\n";
        }
        //mencari kecamatan
        if(!kelurahan.equals("")){
            WeCategory += " AND rekdetail."+PstReklameSkpdDetail.fieldNames[PstReklameSkpdDetail.FLD_ID_KEL]+"="+kelurahan+"\n";
        }
        
        WeCategory += "   AND `rekMain`.`STATUS` = "+AppSetting.JNS_PERMOHONAN_TURUN+"\n";
        WeCategory += " AND ISNULL(tb_jbb."+PstReklame_jbb.fieldNames[PstReklame_jbb.FLD_JBB_TGL_TARIK]+")\n";
        WeCategory += " AND tb_jbb."+PstReklame_jbb.fieldNames[PstReklame_jbb.FLD_JBB_TARIK]+"=0\n";
        WeCategory += " AND rekMain.`SKPD_MAIN_ID` NOT IN (SELECT `ID_SKPD_TURUN` FROM `reklame_jbb_return` )";
        
        int total = -1;
        ArrayList <HashMap> dataJbb = PstReklame_jbb.listJbbJoinPengembalian(0, 0, WeCategory, "");
        total = dataJbb.size();
        
        try {
             result = listJbbPengem(total, request,WeCategory);
        } catch(Exception ex){
            System.out.println(ex);
        }
       
       return result;
    }
    public JSONObject listJbbPengem(int total, HttpServletRequest request,String whereClause) throws JSONException{
        String noPajak = FRMQueryString.requestString(request,"noPajak");
        int totalAfterFilter = total;
        JSONObject result = new JSONObject();
        JSONArray array = new JSONArray();
        String order = "";
        //format decimal
        String format = PstSystemProperty.getValueByName("FORMAT_RUPAIAH");
        DecimalFormat rupiah = new DecimalFormat(format);
        
        if (this.colOrder>=0){
            order += ""+colName+" "+dir+"";
        }
        
        ArrayList <HashMap> dataJbb = PstReklame_jbb.listJbbJoinPengembalian(start, amount, whereClause, order);
        
        for (int i =0 ; i<=dataJbb.size()-1;i++){
            HashMap<String,String> data = (HashMap) dataJbb.get(i);
            JSONArray ja = new JSONArray();
            String button = "";
            
            String setor = "0";
            String tarik = "0";
            String tglSetor = "";
            String tglTarik = "";
            String skpdMain = "0";
            String skpdParent = data.get("SKPDPARENT");
            boolean chek = true;
            while (chek) { 
                String WrGetOld = " rekMain."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_NOMER_PAJAK]+"="+data.get("NOPAJAK");
                WrGetOld += " AND rekMain."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_SKPD_MAIN_ID]+"="+skpdParent;//baru
                ArrayList <HashMap> getOldData = PstReklame_jbb.listJbbJoin(0, 0, WrGetOld, "");
                if(getOldData.size()>0){
                    HashMap<String,String> dataOld = (HashMap) getOldData.get(0);
                    setor = ""+dataOld.get("SETOR");
                    tglSetor = ""+dataOld.get("TGLSETOR");
                    tglTarik = ""+dataOld.get("TGLTARIK");
                    skpdMain = ""+dataOld.get("SKPDMAINID");
                    skpdParent = ""+dataOld.get("SKPDPARENT");
                    tarik = ""+dataOld.get("TARIK");
                    if(String.valueOf(dataOld.get("JNSPERMO")).equals("1")){
                        chek = false;
                    }
                }else{
                    chek = false;
                }
            }
            
            ja.put(""+data.get("NPWPD"));
            ja.put(data.get("NOPAJAK"));
            ja.put(data.get("NAMAUSAHA"));
            ja.put(data.get("KETETAPANNAME"));
            ja.put(data.get("REKLMAEISI"));
            ja.put(""+tglSetor);
            ja.put("Rp."+rupiah.format(Double.valueOf(""+setor)));
            String datas = "data-nowp='"+data.get("NOPAJAK")+"' ";
            datas += " data-jbbid='"+data.get("JBBID")+"' ";
            datas += " data-skpdturun='"+data.get("SKPDMAINID")+"' ";
            button += "<button "+datas+" type='button' class='btn btn-warning btn-sm btnCheck'"
                    + " value='"+skpdMain+ "'><i class='fas fa-check'></i></button>";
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
    
    public JSONObject listJbbSdhPengembalian(HttpServletRequest request, HttpServletResponse response,String user){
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
        String statusTagihan = FRMQueryString.requestString(request,"statusTagihan");
        String noPajak = FRMQueryString.requestString(request,"noPajak");
        int kecamatan = FRMQueryString.requestInt(request,FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_KEC_ID]);
        int kelurahan = FRMQueryString.requestInt(request,FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_KEL_ID]);
        Long kategoriRek = FRMQueryString.requestLong(request,FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_ID_KATEGORI]);
        String allsearch = FRMQueryString.requestString(request,"multisearch");
        
        String typeSearch = FRMQueryString.requestString(request,"typeSearch");
        
        String[] cols = {"namabadan.`"+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NPWPD]+"`", 
                        "payment.`"+PstPaymentPhrforPhrH.fieldNames[PstPaymentPhrforPhrH.FLD_TGLTRANSAKSI]+"`",
                        "namabadan.`"+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NAMA]+"`", 
                        "tagihan.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_MASA_PAJAK]+"`", 
                        "tagihan.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_TAHUN_PAJAK]+"`",
                        "tb_jbb.`"+PstReklame_jbb.fieldNames[PstReklame_jbb.FLD_JBB_SETOR]+"`",
                        "tb_jbb.`"+PstReklame_jbb.fieldNames[PstReklame_jbb.FLD_JBB_TGL_SETOR]+"`",
                        "tb_jbb.`"+PstReklame_jbb.fieldNames[PstReklame_jbb.FLD_JBB_TARIK]+"`",
                        "tb_jbb.`"+PstReklame_jbb.fieldNames[PstReklame_jbb.FLD_JBB_TGL_TARIK]+"`"};
      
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
        this.searchTerm = allsearch;//request.getParameter("sSearch");
        this.colName = colName;
        this.dir = dir;
        this.start = start;
        this.colOrder = col;
        
        
        String whereClause =" 1=1 ";
        
        if (this.searchTerm == null){       
            whereClause += "";
        }else{
            whereClause +=" AND (tagihan."+PstESPTPD.fieldNames[PstESPTPD.FLD_NPWPD]+" like '%"+searchTerm+"%'";
            whereClause +=" or namabadan."+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NAMA_BADAN]+" like '%"+searchTerm+"%'";
            whereClause +=" or rekMain."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_NOMER_PAJAK]+" like '%"+searchTerm+"%'";
            whereClause +=" or ketetapan."+PstJenisKetetapan.fieldNames[PstJenisKetetapan.FLD_JENIS_KETETAPAN_NAME]+" like '%"+searchTerm+"%'";
            whereClause +=" or rekPermo."+PstReklamepermohonan.fieldNames[PstReklamepermohonan.FLD_JENIS_PERMOHONAN]+" like '%"+searchTerm+"%'";
            whereClause +=" or rekMain."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_REKLAME_ISI]+" like '%"+searchTerm+"%'";
            whereClause += ")";
        }
        
        //per hari
        if(!tglawal.equals("0") && !tglakhir.equals("0") && typeSearch.equals("1")){
            if(statusTagihan.equals("1")){
                whereClause += " And `jbbreturn`.`"+PstJbbRetun.fieldNames[PstJbbRetun.FLD_TGL_TARIK]+"` BETWEEN '"+tglawal+"' AND '"+tglakhir+" 23:59:59' "; 
//                whereClause += " And `rekmain2`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_REG_DATE]+"` BETWEEN '"+tglawal+"' AND '"+tglakhir+" 23:59:59' "; 
            }else if(statusTagihan.equals("2")){
                whereClause += " And `payment`.`"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_TGLTRANSAKSI]+"` BETWEEN '"+tglawal+"' AND '"+tglakhir+" 23:59:59' \n"; 
            }else{
                whereClause += " And `rekMain`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_REG_DATE]+"` BETWEEN '"+tglawal+"' AND '"+tglakhir+" 23:59:59' "; 
            }
        }
       
        String WeCategory = " "+whereClause;
        if(jenisPajak != ""){
           WeCategory +=" And "+PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_PAJAK]+"="+jenisPajak;
        }
        if(jenisDokumen != ""){
            WeCategory +=" And "+PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_LAPORAN]+"="+jenisDokumen;
        }
        if(abtJenis != "") {
           WeCategory += " And "+PstNamaBadan.fieldNames[PstNamaBadan.FLD_ABT_JENIS_ID]+"="+abtJenis;
        }
        if(jenisUsaha != ""){
            WeCategory += " And "+PstNamaBadan.fieldNames[PstNamaBadan.FLD_KODE_JENIS_USAHA]+"="+jenisUsaha;
        }
        if(jenisUsaha != ""){
            WeCategory += " And "+PstNamaBadan.fieldNames[PstNamaBadan.FLD_KODE_JENIS_USAHA]+"="+jenisUsaha;
        }
        //kategori rek
        if(kategoriRek != 0){
            WeCategory += " AND rekmain2."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_ID_KATEGORI]+"="+kategoriRek+"\n";
        }
        //per bulan
        if(blnBulan != "" && blnTahun != "" && typeSearch.equals("2")){
            if(statusTagihan.equals("1")){//belum bayar
                WeCategory += " And (MONTH(`jbbreturn`.`"+PstJbbRetun.fieldNames[PstJbbRetun.FLD_TGL_TARIK]+"`) = '"+blnBulan+"'";
                WeCategory += " And YEAR(`jbbreturn`.`"+PstJbbRetun.fieldNames[PstJbbRetun.FLD_TGL_TARIK]+"`) ='"+blnTahun+"')\n";
//                WeCategory += " And (MONTH(`rekmain2`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_REG_DATE]+"`) = '"+blnBulan+"'";
//                WeCategory += " And YEAR(`rekmain2`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_REG_DATE]+"`)='"+blnTahun+"')\n";
            }else if(statusTagihan.equals("2")){//sudah bayar
                WeCategory += " And (MONTH(`rekMain`.`"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_TGLTRANSAKSI]+"`) = '"+blnBulan+"'";
                WeCategory += " And YEAR(`rekMain`.`"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_TGLTRANSAKSI]+"`)='"+blnTahun+"')\n";
            }else{// all
                WeCategory += " And (MONTH(`rekMain`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_REG_DATE]+"`) = '"+blnBulan+"'";
                WeCategory += " And YEAR(`rekMain`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_REG_DATE]+"`)='"+blnTahun+"')\n";
            }
        }
        //pertahun
        if(tahun != "" && typeSearch.equals("3")){
            if(statusTagihan.equals("1")){
                WeCategory += " And YEAR(`jbbreturn`.`"+PstJbbRetun.fieldNames[PstJbbRetun.FLD_TGL_TARIK]+"`) = "+tahun;
//                WeCategory += " And YEAR(`rekmain2`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_REG_DATE]+"`) = "+tahun;
            }else if(statusTagihan.equals("2")){
                WeCategory += " And YEAR(`payment`.`"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_TGLTRANSAKSI]+"`)='"+tahun+"'\n";
            }else{
                WeCategory += " And YEAR(`rekMain`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_REG_DATE]+"`) = "+tahun;
            }
        }
        //jatuh tempo
        if(jthTahun != "" && jthBulan != "" && typeSearch.equals("4")){
            WeCategory += " And MONTH(`rekMain`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_TANGGAL_SELESAI_IJIN]+"`) = "+jthBulan;
            WeCategory += " And YEAR(`rekMain`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_TANGGAL_SELESAI_IJIN]+"`) = "+jthTahun;
        }
        if(statusRek != "" && statusRek.equals("3") ){//&& jenisPajak.equals(""+AppSetting.TYPE_REPORT_REKLAME)) {
           WeCategory += " AND rekMain."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_STATUS]+"="+statusRek+"\n";
        }else if(statusRek != ""){// && jenisPajak.equals(""+AppSetting.TYPE_REPORT_REKLAME)){
            if(statusRek.equals("4")){
                WeCategory += " AND "+PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_ID_ESPTPD]+" NOT IN (SELECT "+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_NOID]+" FROM "+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+")\n";
            }else{
                WeCategory += " And rekMain."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_JENIS_PERMOHONAN]+"="+statusRek+"\n";
                WeCategory += " AND rekMain."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_STATUS]+"!=3\n";
            }
        }
        //mencari berdasrkan no pajak
        if(!noPajak.equals("")){
            WeCategory += " AND rekMain."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_NOMER_PAJAK]+"="+noPajak+"\n";
        }
        //mencari kecamatan
        if(kecamatan != 0){
            WeCategory += " AND rekdetail."+PstReklameSkpdDetail.fieldNames[PstReklameSkpdDetail.FLD_ID_KEC]+"="+kecamatan+"\n";
        }
        //mencari kecamatan
        if(kelurahan != 0){
            WeCategory += " AND rekdetail."+PstReklameSkpdDetail.fieldNames[PstReklameSkpdDetail.FLD_ID_KEL]+"="+kelurahan+"\n";
        }
        
        WeCategory += " AND `rekMain`.`STATUS` = "+AppSetting.JNS_PERMOHONAN_TURUN+"\n";
        
        int total = -1;
        ArrayList <HashMap> dataJbb = PstReklame_jbb.listJbbSdhPengenbalian(0, 0, WeCategory, "");
        total = dataJbb.size();
        
        try {
             result = getJbbSdhPengembalian(total, request,WeCategory);
        } catch(Exception ex){
            System.out.println(ex);
        }
       
       return result;
    }
    public JSONObject getJbbSdhPengembalian(int total, HttpServletRequest request,String whereClause) throws JSONException{
        int totalAfterFilter = total;
        JSONObject result = new JSONObject();
        JSONArray array = new JSONArray();
        String order = "";
        //format decimal
        String format = PstSystemProperty.getValueByName("FORMAT_RUPAIAH");
        DecimalFormat rupiah = new DecimalFormat(format);
        
        if (this.colOrder>=0){
            order += ""+colName+" "+dir+"";
        }
        
        String btnStlye = "style=\"width: 90%;margin: 0 0 5px 6px;\"";
        
        ArrayList <HashMap> dataJbb = PstReklame_jbb.listJbbSdhPengenbalian(start, amount, whereClause, order);
        
        for (int i =0 ; i<=dataJbb.size()-1;i++){
            HashMap<String,String> data = (HashMap) dataJbb.get(i);
            JSONArray ja = new JSONArray();
            String button = "";
            
            String setor = "0";
            String tarik = "0";
            String tglSetor = "";
            String tglTarik = "";
            String skpdMain = "0";
            String awalIjin = "-";
            String akhirIjin = "-";
            String Noreg = "0";
            String jlmhPjk= "0";
            String skpdParent = data.get("SKPDPARENT");
            boolean chek = true;
            while (chek) { 
                String WrGetOld = " rekMain."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_NOMER_PAJAK]+"="+data.get("NOPAJAK");
                WrGetOld += " AND rekMain."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_SKPD_MAIN_ID]+"="+skpdParent;//baru
                ArrayList <HashMap> getOldData = PstReklame_jbb.listJbbJoin(0, 0, WrGetOld, "");
                if(getOldData.size()>0){
                    HashMap<String,String> dataOld = (HashMap) getOldData.get(0);
                    setor = ""+dataOld.get("SETOR");
                    tglSetor = ""+dataOld.get("TGLSETOR");
                    tglTarik = ""+dataOld.get("TGLTARIK");
                    skpdMain = ""+dataOld.get("SKPDMAINID");
                    tarik = ""+dataOld.get("TARIK");
                    awalIjin = ""+dataOld.get("AKHIRIJIN");
                    akhirIjin = ""+dataOld.get("SELESAIIJIN");
                    skpdParent = ""+dataOld.get("SKPDPARENT");
                    Noreg = ""+dataOld.get("NOREGISTER");
                    jlmhPjk = ""+dataOld.get("JMLHPJK");
                    if(String.valueOf(dataOld.get("JNSPERMO")).equals("1")){
                        skpdParent = skpdMain;
                        chek = false;
                    }
                }else{
                    chek = false;
                }
            }
            
            ja.put(""+data.get("NPWPD"));
            ja.put(data.get("NAMAUSAHA"));
            ja.put(data.get("NOPAJAK"));
            ja.put(data.get("KETETAPANNAME"));
            ja.put(data.get("REKLMAEISI"));
            ja.put(awalIjin);
            ja.put(akhirIjin);
            ja.put(""+tglSetor);
            ja.put("Rp."+rupiah.format(Double.valueOf(""+setor)));
            ja.put(""+data.get("TGLTARIKJBB"));
            ja.put("Rp."+rupiah.format(Double.valueOf(""+data.get("JMLHTARIKJBB"))));
            double saldo = Double.valueOf(""+setor) - Double.valueOf(""+data.get("JMLHTARIKJBB"));
            ja.put("Rp."+rupiah.format(saldo));
            button = "";
            
            button += "<div class=\"dropdown print\" id='print' style=\"float: left\">\n" +
            "<button class=\"btn btn-success btn-sm dropdown-toggle\" type=\"button\" id=\"menu1\" data-toggle=\"dropdown\" data-masa-pajak=\"\" data-tahun-pajak=\"\" data-npwpd=\"\" data-idbadan=\"\" data-kategori=\"404\" data-approot=\"/dTaxintegration\" data-lampiran=\"1\" role=\"presentation\">\n" +
            "Print"+
            "</button>\n"
            + "<ul class=\"dropdown-menu \" role=\"menu\" aria-labelledby=\"menu1\" style=\"position: absolute;margin-top: -54%;margin-left: -288%;\">\n";  
                //Vector getKetetapan = PstViewJenisKetetapan.listKetetapan(0, 0, PstViewJenisKetetapan.fieldNames[PstViewJenisKetetapan.FLD_JENIS_KETETAPAN_ID]+"="+data.get("TYPELAPORAN"), "");
                    String typepajak = "0";
                    button +=  "" +
                    "        <li class=\"printLaporan\" "
                    + "data-masapajak='"+data.get("MASSAPAJAK")+"'"
                    + "data-tahun-pajak='"+data.get("TAHUNPAJAK")+"'"
                    + "data-npwpd='"+data.get("NPWPD")+"'"
                    + "data-idbadan='"+data.get("KODESKPD")+"' "
                    + "data-typepajak='"+typepajak+"' "
                    + "data-kategori='0' "
                    + "data-approot='/dTaxintegration'"
                    + "data-lampiran='1'"
                    + ">\n" +
                                "<a role=\"menuitem\" tabindex=\"-1\" class='btn btn-outline-success' style=\"cursor:pointer;border:none;width:100%\">\n" +
                                "<i class=\"icon icon-print printLaporan\" ></i> Cetak "+data.get("KETETAPANNAME")+"</a>\n" +
                            "</li>\n";
            button +=   "</ul>";
            button +="</div>" ;
            
            button += 
                    "<div class=\"dropdown\" style=\"float: left;margin-left: 2px;\">\n" +
                        "<button class=\"btn btn-primary btn-sm dropdown-toggle\" type=\"button\" id=\"menu1\" data-toggle=\"dropdown\" data-masa-pajak=\"\" data-tahun-pajak=\"\" data-npwpd=\"\" data-idbadan=\"\" data-kategori=\"404\" data-approot=\"/dTaxintegration\" data-lampiran=\"1\" role=\"presentation\">\n" +
                            "Action"+
                        "</button>\n"+
                        "<ul class=\"dropdown-menu \" role=\"menu\" aria-labelledby=\"menu1\" style=\"position: absolute;margin-top: -50%;margin-left: -288%;\">\n";
            
            button +=       "<li>";
            button +=           "<button "+btnStlye+" data-jenis='4' type='button' class='btn btn-sm btn-danger btnHapusReturn' value='"+data.get("JBBID")+ "' style='margin-left:10px;' >Hapus</button>";
            button +=       "</li>";
            button +=       "<li>"+
                                "<button "+btnStlye+" value='"+data.get("SKPDMAINID")+"' class='btn btn-sm btn-warning btneditjbb' id='btneditjbb' type='button'>Edit</button>\n"+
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

        }
        
        return result;
    }
    
    public JSONObject listJbbTurun(HttpServletRequest request, HttpServletResponse response,String user){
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
        String statusTagihan = FRMQueryString.requestString(request,"statusTagihan");
        String noPajak = FRMQueryString.requestString(request,"noPajak");
        int kecamatan = FRMQueryString.requestInt(request,FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_KEC_ID]);
        int kelurahan = FRMQueryString.requestInt(request,FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_KEL_ID]);
        Long kategoriRek = FRMQueryString.requestLong(request,FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_ID_KATEGORI]);
        String allsearch = FRMQueryString.requestString(request,"multisearch");
        
        String typeSearch = FRMQueryString.requestString(request,"typeSearch");
        
        String[] cols = {"namabadan.`"+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NPWPD]+"`", 
                        "namabadan.`"+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NAMA_BADAN]+"`", 
                        "payment.`"+PstPaymentPhrforPhrH.fieldNames[PstPaymentPhrforPhrH.FLD_TGLTRANSAKSI]+"`",
                        "namabadan.`"+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NAMA]+"`", 
                        "tagihan.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_MASA_PAJAK]+"`", 
                        "tagihan.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_TAHUN_PAJAK]+"`",
                        "tb_jbb.`"+PstReklame_jbb.fieldNames[PstReklame_jbb.FLD_JBB_SETOR]+"`",
                        "tb_jbb.`"+PstReklame_jbb.fieldNames[PstReklame_jbb.FLD_JBB_TGL_SETOR]+"`",
                        "tb_jbb.`"+PstReklame_jbb.fieldNames[PstReklame_jbb.FLD_JBB_TARIK]+"`",
                        "tb_jbb.`"+PstReklame_jbb.fieldNames[PstReklame_jbb.FLD_JBB_TGL_TARIK]+"`"};
      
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
        this.searchTerm = allsearch;//request.getParameter("sSearch");
        this.colName = colName;
        this.dir = dir;
        this.start = start;
        this.colOrder = col;
        
        
        String whereClause =" 1=1 ";
        
        if (this.searchTerm == null){       
            whereClause += "";
        }else{
            whereClause +=" AND (tagihan."+PstESPTPD.fieldNames[PstESPTPD.FLD_NPWPD]+" like '%"+searchTerm+"%'";
            whereClause +=" or namabadan."+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NAMA_BADAN]+" like '%"+searchTerm+"%'";
            whereClause +=" or rekMain."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_NOMER_PAJAK]+" like '%"+searchTerm+"%'";
            whereClause +=" or ketetapan."+PstJenisKetetapan.fieldNames[PstJenisKetetapan.FLD_JENIS_KETETAPAN_NAME]+" like '%"+searchTerm+"%'";
            whereClause +=" or rekPermo."+PstReklamepermohonan.fieldNames[PstReklamepermohonan.FLD_JENIS_PERMOHONAN]+" like '%"+searchTerm+"%'";
            whereClause +=" or rekMain."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_REKLAME_ISI]+" like '%"+searchTerm+"%'";
            whereClause += ")";
        }
        
        //per hari
        if(!tglawal.equals("0") && !tglakhir.equals("0") && typeSearch.equals("1")){
            if(statusTagihan.equals("1")){
                whereClause += " And `rekMain`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_REG_DATE]+"` BETWEEN '"+tglawal+"' AND '"+tglakhir+" 23:59:59' "; 
            }else if(statusTagihan.equals("2")){
                whereClause += " And `payment`.`"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_TGLTRANSAKSI]+"` BETWEEN '"+tglawal+"' AND '"+tglakhir+" 23:59:59' \n"; 
            }else{
                whereClause += " And `rekMain`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_REG_DATE]+"` BETWEEN '"+tglawal+"' AND '"+tglakhir+" 23:59:59' "; 
            }
        }
       
        String WeCategory = " "+whereClause;
        if(jenisPajak != ""){
           WeCategory +=" And "+PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_PAJAK]+"="+jenisPajak;
        }
        if(jenisDokumen != ""){
            WeCategory +=" And "+PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_LAPORAN]+"="+jenisDokumen;
        }
        if(abtJenis != "") {
           WeCategory += " And "+PstNamaBadan.fieldNames[PstNamaBadan.FLD_ABT_JENIS_ID]+"="+abtJenis;
        }
        if(jenisUsaha != ""){
            WeCategory += " And "+PstNamaBadan.fieldNames[PstNamaBadan.FLD_KODE_JENIS_USAHA]+"="+jenisUsaha;
        }
        if(jenisUsaha != ""){
            WeCategory += " And "+PstNamaBadan.fieldNames[PstNamaBadan.FLD_KODE_JENIS_USAHA]+"="+jenisUsaha;
        }
        //kategori rek
        if(kategoriRek != 0){
            WeCategory += " AND rekMain."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_ID_KATEGORI]+"="+kategoriRek+"\n";
        }
        //per bulan
        if(blnBulan != "" && blnTahun != "" && typeSearch.equals("2")){
            if(statusTagihan.equals("1")){//belum bayar
                WeCategory += " And (MONTH(`rekMain`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_REG_DATE]+"`) = '"+blnBulan+"'";
                WeCategory += " And YEAR(`rekMain`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_REG_DATE]+"`)='"+blnTahun+"')\n";
            }else if(statusTagihan.equals("2")){//sudah bayar
                WeCategory += " And (MONTH(`rekMain`.`"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_TGLTRANSAKSI]+"`) = '"+blnBulan+"'";
                WeCategory += " And YEAR(`rekMain`.`"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_TGLTRANSAKSI]+"`)='"+blnTahun+"')\n";
            }else{// all
                WeCategory += " And (MONTH(`rekMain`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_REG_DATE]+"`) = '"+blnBulan+"'";
                WeCategory += " And YEAR(`rekMain`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_REG_DATE]+"`)='"+blnTahun+"')\n";
            }
        }
        //pertahun
        if(tahun != "" && typeSearch.equals("3")){
            if(statusTagihan.equals("1")){
                WeCategory += " And YEAR(`rekMain`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_REG_DATE]+"`) = "+tahun;
            }else if(statusTagihan.equals("2")){
                WeCategory += " And YEAR(`payment`.`"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_TGLTRANSAKSI]+"`)='"+tahun+"'\n";
            }else{
                WeCategory += " And YEAR(`rekMain`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_REG_DATE]+"`) = "+tahun;
            }
        }
        //jatuh tempo
        if(jthTahun != "" && jthBulan != "" && typeSearch.equals("4")){
            WeCategory += " And MONTH(`rekMain`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_TANGGAL_SELESAI_IJIN]+"`) = "+jthBulan;
            WeCategory += " And YEAR(`rekMain`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_TANGGAL_SELESAI_IJIN]+"`) = "+jthTahun;
        }
        if(statusRek != "" && statusRek.equals("3") ){//&& jenisPajak.equals(""+AppSetting.TYPE_REPORT_REKLAME)) {
           WeCategory += " AND rekMain."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_STATUS]+"="+statusRek+"\n";
        }else if(statusRek != ""){// && jenisPajak.equals(""+AppSetting.TYPE_REPORT_REKLAME)){
            if(statusRek.equals("4")){
                WeCategory += " AND "+PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_ID_ESPTPD]+" NOT IN (SELECT "+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_NOID]+" FROM "+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+")\n";
            }else{
                WeCategory += " And rekMain."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_JENIS_PERMOHONAN]+"="+statusRek+"\n";
                WeCategory += " AND rekMain."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_STATUS]+"!=3\n";
            }
        }
        //mencari berdasrkan no pajak
        if(!noPajak.equals("")){
            WeCategory += " AND rekMain."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_NOMER_PAJAK]+"="+noPajak+"\n";
        }
        //mencari kecamatan
        if(kecamatan != 0){
            WeCategory += " AND rekdetail."+PstReklameSkpdDetail.fieldNames[PstReklameSkpdDetail.FLD_ID_KEC]+"="+kecamatan+"\n";
        }
        //mencari kecamatan
        if(kelurahan != 0){
            WeCategory += " AND rekdetail."+PstReklameSkpdDetail.fieldNames[PstReklameSkpdDetail.FLD_ID_KEL]+"="+kelurahan+"\n";
        }
        
        WeCategory += " AND `rekMain`.`STATUS` = "+AppSetting.JNS_PERMOHONAN_TURUN+"\n";
        
        int total = -1;
        ArrayList <HashMap> dataJbb = PstReklame_jbb.listJbbJoinPengembalian(0, 0, WeCategory, "");
        total = dataJbb.size();
        
        try {
             result = getJbbTurun(total, request,WeCategory);
        } catch(Exception ex){
            System.out.println(ex);
        }
       
       return result;
    }
    public JSONObject getJbbTurun(int total, HttpServletRequest request,String whereClause) throws JSONException{
        int totalAfterFilter = total;
        JSONObject result = new JSONObject();
        JSONArray array = new JSONArray();
        String order = "";
        //format decimal
        String format = PstSystemProperty.getValueByName("FORMAT_RUPAIAH");
        DecimalFormat rupiah = new DecimalFormat(format);
        
        if (this.colOrder>=0){
            order += ""+colName+" "+dir+"";
        }
        
        String btnStlye = "style=\"width: 90%;margin: 0 0 5px 6px;\"";
        
        ArrayList <HashMap> dataJbb = PstReklame_jbb.listJbbJoinPengembalian(start, amount, whereClause, order);
        
        for (int i =0 ; i<=dataJbb.size()-1;i++){
            HashMap<String,String> data = (HashMap) dataJbb.get(i);
            JSONArray ja = new JSONArray();
            String button = "";
            
            ja.put(""+data.get("NPWPD"));
            ja.put(data.get("NAMAUSAHA"));
            ja.put(data.get("NOPAJAK"));
            ja.put(data.get("KETETAPANNAME"));
            ja.put(data.get("REKLMAEISI"));
            ja.put(data.get("MULAIIJIN"));
            ja.put(data.get("AKHIRIJIN"));
            ja.put(""+data.get("TGLSETOR"));
            ja.put("Rp."+rupiah.format(Double.valueOf(""+data.get("JBB"))));
            ja.put(""+data.get("TGLTARIK"));
            ja.put("Rp."+rupiah.format(Double.valueOf(""+data.get("JUMLHTARIK"))));
            double saldo = Double.valueOf(""+data.get("JBB")) - Double.valueOf(""+data.get("JUMLHTARIK"));
            ja.put("Rp."+rupiah.format(saldo));
            button = "";
            
            button += "<div class=\"dropdown print\" id='print' style=\"float: left\">\n" +
            "<button class=\"btn btn-success btn-sm dropdown-toggle\" type=\"button\" id=\"menu1\" data-toggle=\"dropdown\" data-masa-pajak=\"\" data-tahun-pajak=\"\" data-npwpd=\"\" data-idbadan=\"\" data-kategori=\"404\" data-approot=\"/dTaxintegration\" data-lampiran=\"1\" role=\"presentation\">\n" +
            "Print"+
            "</button>\n"
            + "<ul class=\"dropdown-menu \" role=\"menu\" aria-labelledby=\"menu1\" style=\"position: absolute;margin-top: -54%;margin-left: -288%;\">\n";  
                //Vector getKetetapan = PstViewJenisKetetapan.listKetetapan(0, 0, PstViewJenisKetetapan.fieldNames[PstViewJenisKetetapan.FLD_JENIS_KETETAPAN_ID]+"="+data.get("TYPELAPORAN"), "");
                    String typepajak = "0";
                    button +=  "" +
                    "        <li class=\"printLaporan\" "
                    + "data-masapajak='"+data.get("MASSAPAJAK")+"'"
                    + "data-tahun-pajak='"+data.get("TAHUNPAJAK")+"'"
                    + "data-npwpd='"+data.get("NPWPD")+"'"
                    + "data-idbadan='"+data.get("KODESKPD")+"' "
                    + "data-typepajak='"+typepajak+"' "
                    + "data-kategori='0' "
                    + "data-approot='/dTaxintegration'"
                    + "data-lampiran='1'"
                    + ">\n" +
                                "<a role=\"menuitem\" tabindex=\"-1\" class='btn btn-outline-success' style=\"cursor:pointer;border:none;width:100%\">\n" +
                                "<i class=\"icon icon-print printLaporan\" ></i> Cetak "+data.get("KETETAPANNAME")+"</a>\n" +
                            "</li>\n";
            button +=   "</ul>";
            button +="</div>" ;
            
//            button += 
//                    "<div class=\"dropdown\" style=\"float: left;margin-left: 2px;\">\n" +
//                        "<button class=\"btn btn-primary btn-sm dropdown-toggle\" type=\"button\" id=\"menu1\" data-toggle=\"dropdown\" data-masa-pajak=\"\" data-tahun-pajak=\"\" data-npwpd=\"\" data-idbadan=\"\" data-kategori=\"404\" data-approot=\"/dTaxintegration\" data-lampiran=\"1\" role=\"presentation\">\n" +
//                            "Action"+
//                        "</button>\n"+
//                        "<ul class=\"dropdown-menu \" role=\"menu\" aria-labelledby=\"menu1\" style=\"position: absolute;margin-top: -50%;margin-left: -288%;\">\n";
//            
//            button +=       "<li>";
//            button +=           "<button "+btnStlye+" data-jenis='4' type='button' class='btn btn-sm btn-danger btnHapusReturn' value='"+data.get("JBBID")+ "' style='margin-left:10px;' >Hapus</button>";
//            button +=       "</li>";
//            button +=       "<li>"+
//                                "<button "+btnStlye+" value='"+data.get("SKPDMAINID")+"' class='btn btn-sm btn-warning btneditjbb' id='btneditjbb' type='button'>Edit</button>\n"+
//                            "</li>\n" ;
//            
//            button +=   "</ul>"+
//                    "</div>" ;
            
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
    
    //chek tagihan ke bank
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
    
    //delete tagihan di bank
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
    
    public String gOidSdhBayar(String pajak,String tglawal,String tglakhir,String tahun,String typeSearch,String jthBulan,String jthTahun){
        String kdtagihan = "";
        String wrJthTempo = "";
        String whereClause = " 1=1 ";
        if(!tglawal.equals("0") && !tglakhir.equals("0") && typeSearch.equals("1")){
            whereClause += " AND "+PstESPTPD.TBL_ESPTPD+".`TGL_INPUT` BETWEEN '"+tglawal+"' AND '"+tglakhir+" 23:59:59' "; 
        }if(tahun != "" && typeSearch.equals("3")){
            whereClause += " And "+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_TAHUN_PAJAK]+"="+tahun;
        }if(pajak != ""){
            whereClause +=" And "+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_PAJAK]+"="+pajak;
        }if(!typeSearch.equals("") && !jthBulan.equals("") && !jthTahun.equals("")){
            wrJthTempo = typeSearch+","+jthBulan+","+jthTahun;
        }
        Vector gSdhBayar = PstViewSudahBayar.listAllSudahBayar(0, 0, whereClause, "", wrJthTempo);
        if (gSdhBayar.size()>0) {
            for (int i = 0; i <=gSdhBayar.size()-1; i++) {
                HashMap<String,String> data = (HashMap) gSdhBayar.get(i);
                if(i == gSdhBayar.size()-1){
                    kdtagihan +=data.get("KODEESPTPD")+"";
                }else{
                    kdtagihan +=data.get("KODEESPTPD")+",";
                }
            }
        }
        return kdtagihan;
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

                result = listJbb(request, response,user);
                response.setContentType("application/json");
                response.setHeader("Cache-Control", "no-store");
                PrintWriter out = response.getWriter();
                out.print(result);
            }else if (table==2){
                //load all tagihan blm bayar
                JSONObject result = new JSONObject();
                String user = request.getParameter("user");

                result = listJbbBlmBayar(request, response,user);
                response.setContentType("application/json");
                response.setHeader("Cache-Control", "no-store");
                PrintWriter out = response.getWriter();
                out.print(result);
            }else if (table==3){
                //load all tagihan sdh bayar
                JSONObject result = new JSONObject();
                String user = request.getParameter("user");

                result = listJbbSdhBayar(request, response,user);
                response.setContentType("application/json");
                response.setHeader("Cache-Control", "no-store");
                PrintWriter out = response.getWriter();
                out.print(result);
            }else if (table==4){
                //load all tagihan
                JSONObject result = new JSONObject();
                String user = request.getParameter("user");

                result = listTghJbbParent(request, response,user);
                response.setContentType("application/json");
                response.setHeader("Cache-Control", "no-store");
                PrintWriter out = response.getWriter();
                out.print(result);
            }else if (table==5){
                //load all tagihan blm pengem
                JSONObject result = new JSONObject();
                String user = request.getParameter("user");

                result = listJbbBlmPengembalian(request, response,user);
                response.setContentType("application/json");
                response.setHeader("Cache-Control", "no-store");
                PrintWriter out = response.getWriter();
                out.print(result);
            }else if (table==6){
                //load all tagihan
                JSONObject result = new JSONObject();
                String user = request.getParameter("user");

                result = listJbbPengem(request, response,user);
                response.setContentType("application/json");
                response.setHeader("Cache-Control", "no-store");
                PrintWriter out = response.getWriter();
                out.print(result);
            }else if (table==7){
                //load all tagihan sdh pengem
                JSONObject result = new JSONObject();
                String user = request.getParameter("user");

                result = listJbbSdhPengembalian(request, response,user);
                response.setContentType("application/json");
                response.setHeader("Cache-Control", "no-store");
                PrintWriter out = response.getWriter();
                out.print(result);
            }else if (table==8){
                //load all tagihan
                JSONObject result = new JSONObject();
                String user = request.getParameter("user");

                result = listJbbTurun(request, response,user);
                response.setContentType("application/json");
                response.setHeader("Cache-Control", "no-store");
                PrintWriter out = response.getWriter();
                out.print(result);
            }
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
