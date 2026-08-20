/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.dimata.wpupload.ajax;

import com.dimata.common.entity.location.Kecamatan;
import com.dimata.common.entity.location.PstKecamatan;
import com.dimata.common.entity.system.PstSystemProperty;
import com.dimata.dtaxintegration.entity.payment.PaymentPhrforOpenPhr;
import com.dimata.dtaxintegration.entity.payment.PstPaymentPhrforOpenPhr;
import com.dimata.gui.jsp.ControlCombo;
import com.dimata.harisma.entity.masterdata.Kelurahan;
import com.dimata.harisma.entity.masterdata.PstKelurahan;
import com.dimata.iklan.entity.jbbReturn.JbbRetun;
import com.dimata.iklan.entity.jbbReturn.PstJbbRetun;
import com.dimata.iklan.entity.jenis_rek.PstRekJenis;
import com.dimata.iklan.entity.jenis_rek.RekJenis;
import com.dimata.qdep.form.FRMQueryString;
import com.dimata.util.Command;
import com.dimata.util.Formater;
import com.dimata.webclient.AppSetting;
import com.dimata.wpupload.entity.esptpd.ESPTPD;
import com.dimata.wpupload.entity.esptpd.PstESPTPD;
import com.dimata.wpupload.entity.esptpd.PstReklameSkpdDetail;
import com.dimata.wpupload.entity.esptpd.PstReklameSkpdMain;
import com.dimata.wpupload.entity.esptpd.PstReklame_jbb;
import com.dimata.wpupload.entity.esptpd.ReklameSkpdDetail;
import com.dimata.wpupload.entity.esptpd.ReklameSkpdMain;
import com.dimata.wpupload.entity.esptpd.Reklame_jbb;
import com.dimata.wpupload.entity.ketetapan.PstJenisKetetapan;
import com.dimata.wpupload.entity.mapingLaporan.PstMappinglaporan;
import com.dimata.wpupload.entity.reklame.NoDocPemberitauan;
import com.dimata.wpupload.entity.reklame.NoDocPeringatan;
import com.dimata.wpupload.entity.reklame.PstNoDocPemberitauan;
import com.dimata.wpupload.entity.reklame.PstNoDocPeringatan;
import com.dimata.wpupload.entity.reklame.PstReklamedenda;
import com.dimata.wpupload.entity.reklame.PstReklamepermohonan;
import com.dimata.wpupload.entity.reklame.Reklamedenda;
import com.dimata.wpupload.entity.wpnamabadan.NamaBadan;
import com.dimata.wpupload.entity.wpnamabadan.PstNamaBadan;
import com.dimata.wpupload.form.esptpd.FrmESPTPD;
import com.dimata.wpupload.form.esptpd.FrmReklameSkpdDetail;
import com.dimata.wpupload.form.esptpd.FrmReklameSkpdMain;
import com.dimata.wpupload.form.esptpd.FrmReklame_jbb;
import com.dimata.wpupload.form.reklame.FrmReklamedenda;
import com.dimata.wpupload.form.wpnamabadan.FrmNamaBadan;
import com.dimata.wpupload.logoffice.log_office;
import java.io.IOException;
import java.io.PrintWriter;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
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
public class listReklameAjax extends HttpServlet {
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
        int iCommand = FRMQueryString.requestCommand(request);
        String action = FRMQueryString.requestString(request,"action");
        Long userId = FRMQueryString.requestLong(request, "userid");
        
        String pattern = "###,###.###";
        SimpleDateFormat date = new SimpleDateFormat("yyyy-MM-dd");
        SimpleDateFormat month = new SimpleDateFormat("MM");
        SimpleDateFormat day = new SimpleDateFormat("dd");
        SimpleDateFormat datetime = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss"); 
        String url = request.getContextPath();
        
        if(iCommand == Command.LOAD){
            JSONObject Jrespon = new JSONObject();
            String Status = "";
            String respon = "";
            String dataHtml = "";
            if(action.equals("detailSkpd")){
                long oidSkpdMain = FRMQueryString.requestLong(request,"oidSkpdMain");
                try {
                    String wrGetMain = ""+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_SKPD_MAIN_ID]+"="+oidSkpdMain;
                    HashMap<String,String> dataSkpd = new HashMap<String,String>();
                    Vector dataMain = PstReklameSkpdMain.listJoinPeriode(0, 0, wrGetMain, "");
                    if(dataMain.size()>0){
                        dataSkpd = (HashMap) dataMain.get(0);
                    }
                    
                    String getDetail = ""+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_ID_ESPTPD]+"="+dataSkpd.get("KODESKPD");
                    HashMap<String,String> dataTagihan = new HashMap<>();
                    Vector listAlltagihan = PstESPTPD.listAllKetetapan(0, 0, getDetail, "", "");
                    if(dataMain.size()>0){
                        dataTagihan = (HashMap) listAlltagihan.get(0);
                    }
                    
                    NamaBadan entBadan = PstNamaBadan.fetchExc(Long.valueOf(dataTagihan.get("BADANID")));
                    
                    String getJumlahRek = ""+PstReklameSkpdDetail.fieldNames[PstReklameSkpdDetail.FLD_SKPD_MAIN_ID]+"="+oidSkpdMain;
                    int jumlahReklame = PstReklameSkpdDetail.getCount(getJumlahRek);
                    dataHtml += ""+ 
                                "<div class=\"form-row\">\n" +
                                    "<div class=\"col-md-6\">"+
                                        "<div class=\"form-group\">\n" +
                                            "<label class=\"small mb-1\" for=\"inputEmailAddress\"><h3>Detail Wp</h3></label>\n" +
                                        "</div>"+
                                    "</div>"+
                                    "<div class=\"col-md-6\">"+
                                        "<div class=\"form-group\">\n" +
                                            "<label class=\"small mb-1\" for=\"inputEmailAddress\"><h3>Reklame Pemasangan</h3></label>\n" +
                                        "</div>"+
                                    "</div>"+
                                "</div>"+
                                "<div class=\"form-row\">\n" +
                                    "<div class=\"col-md-6\">"+
                                        "<div class=\"form-row\">\n" +
                                            "<div class=\"col-md-3\">"+
                                                "<div class=\"form-group\">\n" +
                                                    "<b>NPWPD</b>\n" +
                                                "</div>"+
                                            "</div>"+
                                            "<div class=\"col-md-1\">"+
                                                "<div class=\"form-group\">\n" +
                                                    ":\n" +
                                                "</div>"+
                                            "</div>"+
                                            "<div class=\"col-md-8\">"+
                                                "<div class=\"form-group\">\n" +
                                                    ""+entBadan.getNbNPWPD()+" "+
                                                "</div>"+
                                            "</div>"+
                                        "</div>"+
                                        "<div class=\"form-row\">\n" +
                                            "<div class=\"col-md-3\">"+
                                                "<div class=\"form-group\">\n" +
                                                    "<b>Alamat Usaha</b>\n" +
                                                "</div>"+
                                            "</div>"+
                                            "<div class=\"col-md-1\">"+
                                                "<div class=\"form-group\">\n" +
                                                    ":\n" +
                                                "</div>"+
                                            "</div>"+
                                            "<div class=\"col-md-8\">"+
                                                "<div class=\"form-group\">\n" +
                                                    ""+entBadan.getNbAlamatUsaha()+" "+
                                                "</div>"+
                                            "</div>"+
                                        "</div>"+
                                        "<div class=\"form-row\">\n" +
                                            "<div class=\"col-md-3\">"+
                                                "<div class=\"form-group\">\n" +
                                                    "<b>Email</b>\n" +
                                                "</div>"+
                                            "</div>"+
                                            "<div class=\"col-md-1\">"+
                                                "<div class=\"form-group\">\n" +
                                                    ":\n" +
                                                "</div>"+
                                            "</div>"+
                                            "<div class=\"col-md-8\">"+
                                                "<div class=\"form-group\">\n" +
                                                    ""+entBadan.getNemail()+" "+
                                                "</div>"+
                                            "</div>"+
                                        "</div>"+
                                        "<div class=\"form-row\">\n" +
                                            "<div class=\"col-md-3\">"+
                                                "<div class=\"form-group\">\n" +
                                                    "<b>Nama Usaha</b>\n" +
                                                "</div>"+
                                            "</div>"+
                                            "<div class=\"col-md-1\">"+
                                                "<div class=\"form-group\">\n" +
                                                    ":\n" +
                                                "</div>"+
                                            "</div>"+
                                            "<div class=\"col-md-8\">"+
                                                "<div class=\"form-group\">\n" +
                                                    ""+entBadan.getNbNamaBadan()+
                                                "</div>"+
                                            "</div>"+
                                        "</div>"+
                                        "<div class=\"form-row\">\n" +
                                            "<div class=\"col-md-3\">"+
                                                "<div class=\"form-group\">\n" +
                                                    "<b>Tanggal Daftar</b>\n" +
                                                "</div>"+
                                            "</div>"+
                                            "<div class=\"col-md-1\">"+
                                                "<div class=\"form-group\">\n" +
                                                    ":\n" +
                                                "</div>"+
                                            "</div>"+
                                            "<div class=\"col-md-8\">"+
                                                "<div class=\"form-group\">\n" +
                                                    ""+entBadan.getCreateDate()+
                                                "</div>"+
                                            "</div>"+
                                        "</div>"+
                                    "</div>"+
                                    "<div class=\"col-md-6\">"+
                                        "<div class=\"form-row\">\n" +
                                            "<div class=\"col-md-3\">"+
                                                "<div class=\"form-group\">\n" +
                                                    "<b>Jumlah Reklame</b>\n" +
                                                "</div>"+
                                            "</div>"+
                                            "<div class=\"col-md-1\">"+
                                                "<div class=\"form-group\">\n" +
                                                    ":\n" +
                                                "</div>"+
                                            "</div>"+
                                            "<div class=\"col-md-8\">"+
                                                "<div class=\"form-group\">\n" +
                                                    ""+jumlahReklame+" Buah"+
                                                "</div>"+
                                            "</div>"+
                                        "</div>"+
                                        "<div class=\"form-row\">\n" +
                                            "<div class=\"col-md-3\">"+
                                                "<div class=\"form-group\">\n" +
                                                    "<b>Isi Reklame</b>\n" +
                                                "</div>"+
                                            "</div>"+
                                            "<div class=\"col-md-1\">"+
                                                "<div class=\"form-group\">\n" +
                                                    ":\n" +
                                                "</div>"+
                                            "</div>"+
                                            "<div class=\"col-md-8\">"+
                                                "<div class=\"form-group\">\n" +
                                                    ""+dataSkpd.get("REKLAME_ISI")+
                                                "</div>"+
                                            "</div>"+
                                        "</div>"+
                                        "<div class=\"form-row\">\n" +
                                            "<div class=\"col-md-3\">"+
                                                "<div class=\"form-group\">\n" +
                                                    "<b>Durasi Pemasangan</b>\n" +
                                                "</div>"+
                                            "</div>"+
                                            "<div class=\"col-md-1\">"+
                                                "<div class=\"form-group\">\n" +
                                                    ":\n" +
                                                "</div>"+
                                            "</div>"+
                                            "<div class=\"col-md-8\">"+
                                                "<div class=\"form-group\">\n" +
                                                    ""+dataSkpd.get("DURASI")+" "+dataSkpd.get("NAME_REK_PERIODE")+
                                                "</div>"+
                                            "</div>"+
                                        "</div>"+
                                        "<div class=\"form-row\">\n" +
                                            "<div class=\"col-md-3\">"+
                                                "<div class=\"form-group\">\n" +
                                                    "<b>Lokasi Pemasangan</b>\n" +
                                                "</div>"+
                                            "</div>"+
                                            "<div class=\"col-md-1\">"+
                                                "<div class=\"form-group\">\n" +
                                                    ":\n" +
                                                "</div>"+
                                            "</div>"+
                                            "<div class=\"col-md-8\">"+
                                                "<div class=\"form-group\">\n" +
                                                    ""+dataSkpd.get("LOKASI")+
                                                "</div>"+
                                            "</div>"+
                                        "</div>"+
                                        "<div class=\"form-row\">\n" +
                                            "<div class=\"col-md-3\">"+
                                                "<div class=\"form-group\">\n" +
                                                    "<b>Awal Ijin</b>\n" +
                                                "</div>"+
                                            "</div>"+
                                            "<div class=\"col-md-1\">"+
                                                "<div class=\"form-group\">\n" +
                                                    ":\n" +
                                                "</div>"+
                                            "</div>"+
                                            "<div class=\"col-md-8\">"+
                                                "<div class=\"form-group\">\n" +
                                                    ""+dataSkpd.get("TANGGAL_MULAI_IJIN")+
                                                "</div>"+
                                            "</div>"+
                                        "</div>"+
                                        "<div class=\"form-row\">\n" +
                                            "<div class=\"col-md-3\">"+
                                                "<div class=\"form-group\">\n" +
                                                    "<b>Akhir Ijin</b>\n" +
                                                "</div>"+
                                            "</div>"+
                                            "<div class=\"col-md-1\">"+
                                                "<div class=\"form-group\">\n" +
                                                    ":\n" +
                                                "</div>"+
                                            "</div>"+
                                            "<div class=\"col-md-8\">"+
                                                "<div class=\"form-group\">\n" +
                                                    ""+dataSkpd.get("TANGGAL_SELESAI_IJIN")+
                                                "</div>"+
                                            "</div>"+
                                        "</div>"+
                                    "</div>"+
                                "</div>"+
                                "<div class=\"form-row\">\n" +
                                    "<div class=\"col-md-12\">"+
                                        "<div class=\"form-group\">\n" +
                                            "<hr>\n" +
                                        "</div>"+
                                    "</div>"+
                                "</div>"+
                            "";
                    respon = "berhasil";
                    Status = "0";
                } catch (Exception e) {
                    respon = e.getMessage();
                    Status = "1";
                }
                
                try {
                    Jrespon.put("htmldata",dataHtml);
                    Jrespon.put("status", Status);
                    Jrespon.put("respon", respon);
                } catch (JSONException ex) {
                }
                response.getWriter().print(Jrespon);
            }else if(action.equals("edittagihan")){
                long rekmain = FRMQueryString.requestLong(request, "rekmain");
                HashMap<String,String> dataSkpd = new HashMap<String,String>();
                String form = "";
                DecimalFormat rupiah = new DecimalFormat(pattern);
                String defaulKab = PstSystemProperty.getValueByName("LOKASI_REKLAME_KAB");

                try {
                    if(rekmain != 0){
                        String wrGetMain = ""+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_SKPD_MAIN_ID]+"="+rekmain;
                        Vector dataMain = PstReklameSkpdMain.listJoinPeriode(0, 0, wrGetMain, "");
                        if(dataMain.size()>0){
                            dataSkpd = (HashMap) dataMain.get(0);
                        }
                    }
                    //get nama badan
                    NamaBadan entBadan = PstNamaBadan.fetchExc(Long.valueOf(dataSkpd.get("BADANID")));
                    //get pajak
                    ESPTPD entPajak = new ESPTPD();
                    String wrPajak = PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_ID_ESPTPD]+"="+dataSkpd.get("KODESKPD");
                    Vector jmlhpajak = PstESPTPD.list(0, 0, wrPajak, "");
                    if(jmlhpajak.size()>0){
                        entPajak = (ESPTPD) jmlhpajak.get(0);
                    }
                    //get denda
                    double denda = PstReklamedenda.listBySkpdMain(dataSkpd.get("KODESKPD"));
                    //get jbb
                    double jbb = PstReklame_jbb.listBySkpdMain(dataSkpd.get("KODESKPD"));
                    //get kecamatan
                    Vector kec_key = new Vector(1,1);
                    Vector kec_val = new Vector(1,1);
                    String wrKec = PstKecamatan.fieldNames[PstKecamatan.FLD_ID_KABUPATEN]+"="+defaulKab;
                    Vector listkec = PstKecamatan.list(0, 0, wrKec, "");
                    for(int i=0;i<listkec.size();i++){
                        Kecamatan kec = (Kecamatan) listkec.get(i);
                        kec_key.add(""+kec.getOID());
                        kec_val.add(""+kec.getNmKecamatan());
                    }
                    //get kelurahan
                    Vector kel_key = new Vector(1,1);
                    Vector kel_val = new Vector(1,1);
                    String wrkel = PstKelurahan.fieldNames[PstKelurahan.FLD_ID_KECAMATAN]+"="+dataSkpd.get("KEC");
                    Vector listkel = PstKelurahan.list(0, 0, wrkel, "");
                    for(int i=0;i<listkel.size();i++){
                        Kelurahan kel = (Kelurahan) listkel.get(i);
                        kel_key.add(""+kel.getOID());
                        kel_val.add(""+kel.getNmKelurahan());
                    }
                    //tgl proses
                    Date tglProsees = datetime.parse(""+dataSkpd.get("TGLPROSES"));
                    //get tgl bayar
                    String wrSdhBayar = PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_NOID]+"="+dataSkpd.get("KODESKPD");
                    Vector getSdhBayar = PstPaymentPhrforOpenPhr.list(0, 0, wrSdhBayar, "");
                    PaymentPhrforOpenPhr entBayar = new PaymentPhrforOpenPhr();
                    String ststusByr = "";
                    for (int i = 0; i < getSdhBayar.size(); i++) {
                        entBayar = (PaymentPhrforOpenPhr) getSdhBayar.get(i);
                        ststusByr = "true";
                    }
                    
                    form =  "<div class=\"row\">"+
                                "<div class=\"col-xl-12\">"+
                                    "<div class=\"card-body\">";
                    form +=             "<div class=\"form-row\">";
                    form +=                 "<div class=\"col-md-6\">\n" +
                                                "<div class=\"form-group\">"+
                                                    "<label class=\"control-label\"><b><h3>No.Wajip Pajak "+dataSkpd.get("NOPAJAK")+"</h3></b></label>" +
                                                "</div>"+
                                            "</div>"+
                                        "</div>";
                    form +=             "<div class=\"form-row\">";
                    form +=                 "<div class=\"col-md-6\">\n" +
                                                "<div class=\"form-group\">"+
                                                    "<label class=\"control-label\">NPWPD</label>" +
                                                    "<input TYPE='hidden' value='"+rekmain+"' id='"+FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_SKPD_MAIN_ID]+"' NAME='"+FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_SKPD_MAIN_ID]+"' class='span4'> \n" +   
                                                    "<input TYPE='hidden' value='"+ststusByr+"' id='statusbayar' NAME='statusbayar' class='span4'> \n" +   
                                                    "<input TYPE='TEXT' id='"+FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_NPWPD]+"'  NAME='"+FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_NPWPD]+"' class='form-control form-control-sm' VALUE='"+entBadan.getNbNPWPD()+"' required='required' readonly> \n" +
                                                    "<input TYPE='hidden' value='"+dataSkpd.get("NILAI_STRATEGIS")+"' id='"+FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_NILAI_STRATEGIS]+"' NAME='"+FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_NILAI_STRATEGIS]+"' class='span4'> \n" + 
                                                    "<input TYPE='hidden' value='"+dataSkpd.get("REK_PERIODE_ID")+"' id='"+FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_REK_PERIODE_ID]+"' NAME='"+FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_REK_PERIODE_ID]+"' class='span4'> \n" + 
                                                    "<input TYPE='hidden' value='"+dataSkpd.get("DURASI")+"' id='"+FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_DURASI]+"' NAME='"+FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_DURASI]+"' class='span4'> \n" + 
                                                "</div>"+
                                            "</div>";
                    form +=                 "<div class=\"col-md-6\">\n" +
                                                "<div class=\"form-group\">"+
                                                    "<label class=\"control-label\" >Nama</label>" +
                                                    "<input TYPE='TEXT' id='"+FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_NAMA_BADAN]+"'  NAME='"+FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_NAMA_BADAN]+"' class='form-control form-control-sm' VALUE='"+entBadan.getNbNamaBadan()+"' required='required' readonly> \n" +
                                                "</div>"+
                                            "</div>"+
                                        "</div>"+
                                         "<div class=\"form-row\">" ;
                    form +=                 "<div class=\"col-md-6\">\n" +
                                                "<div class=\"form-group\">"+
                                                    "<label class=\"control-label\" >Mulai Massa Pajak</label>"+
                                                    "<input TYPE='date' id='"+FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_TANGGAL_MULAI_IJIN]+"'  NAME='"+FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_TANGGAL_MULAI_IJIN]+"' class='form-control form-control-sm "+FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_TANGGAL_MULAI_IJIN]+"' VALUE='"+dataSkpd.get("TANGGAL_MULAI_IJIN")+"' required='required'> \n";
                    form +=                     "</div>"+
                                            "</div>";
                    form +=                 "<div class=\"col-md-6\">\n" +
                                                "<div class=\"form-group\">"+
                                                    "<label class=\"control-label\" >Akhir Massa Pajak</label>"+
                                                    "<input TYPE='date' id='"+FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_TANGGAL_SELESAI_IJIN]+"'  NAME='"+FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_TANGGAL_SELESAI_IJIN]+"' class='form-control form-control-sm' VALUE='"+dataSkpd.get("TANGGAL_SELESAI_IJIN")+"' required='required' readonly> \n";
                    form +=                     "</div>"+
                                            "</div>"+
                                        "</div>"+
                                        "<div class=\"form-row\">";
                    form +=                 "<div class=\"col-md-6\">\n" +
                                                "<div class=\"form-group\">"+
                                                    "<label class=\"control-label\">Durasi</label>" +
                                                    "<input type=\"TEXT\" value='"+dataSkpd.get("DURASI")+" "+dataSkpd.get("NAME_REK_PERIODE")+"' id='durasi' name='durasi' class=\"form-control form-control-sm\" required=\"required\" readonly>\n" +
                                                "</div>"+
                                            "</div>";
                    form +=                 "<div class=\"col-md-6\">\n" +
                                                "<div class=\"form-group\">"+
                                                    "<label class=\"control-label\" >Pajak</label>";
                    form +="                        <input type=\"TEXT\" value='"+rupiah.format(entPajak.getEHarusBayar())+"' id='"+FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_HARUS_DIBAYAR]+"' name='"+FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_HARUS_DIBAYAR]+"' class=\"form-control form-control-sm\" required=\"required\" readonly>\n";
                    form +=                     "</div>"+
                                            "</div>"+
                                        "</div>";
                    form +=             "<div class=\"form-row\">"+
                                            "<div class=\"col-md-6\">\n" +
                                                "<div class=\"form-group\">"+
                                                    "<label class=\"control-label\">Denda</label>" +
                                                    "<input TYPE='TEXT' value='"+rupiah.format(denda)+"' id='"+FrmReklamedenda.fieldNames[FrmReklamedenda.FRM_FIELD_JUMLAH_DENDA]+"'  NAME='"+FrmReklamedenda.fieldNames[FrmReklamedenda.FRM_FIELD_JUMLAH_DENDA]+"' class='form-control form-control-sm totalvolume' required='required' readonly> \n"+                     
                                                "</div>"+
                                            "</div>";
                    form +=                 "<div class=\"col-md-6\">\n" +
                                                "<div class=\"form-group\">"+
                                                    "<label class=\"control-label\" >Jbb</label>" +
                                                    "<input TYPE='TEXT' value='"+rupiah.format(jbb)+"' id='"+FrmReklame_jbb.fieldNames[FrmReklame_jbb.FRM_FIELD_JBB_SETOR]+"'  NAME='"+FrmReklame_jbb.fieldNames[FrmReklame_jbb.FRM_FIELD_JBB_SETOR]+"' class='form-control form-control-sm calPajak' required='required' readonly> \n" +
                                                "</div>"+
                                            "</div>"+
                                        "</div>";
                    form +=             "<div class=\"form-row\">";
                    form +=                 "<div class=\"col-md-6\">\n" +
                                                "<div class=\"form-group\">"+
                                                    "<label class=\"control-label\" >Nama Pemohon</label>" + 
                                                    "<input TYPE='text' value='"+dataSkpd.get("NAMAPEMOHON")+"' id='"+FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_NAMA_PEMOHON]+"'  NAME='"+FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_NAMA_PEMOHON]+"' class='form-control form-control-sm' required='required'> \n" +
                                                "</div>"+
                                            "</div>";
                    form +=                 "<div class=\"col-md-6\">\n" +
                                                "<div class=\"form-group\">"+
                                                    "<label class=\"control-label\">Alamat Pemohon</label>" +
                                                    "<input TYPE='text' value='"+dataSkpd.get("ALAMATPEMOHON")+"' id='"+FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_ALAMAT_PEMOHON]+"'  NAME='"+FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_ALAMAT_PEMOHON]+"' class='form-control form-control-sm' required='required'> \n" +
                                                "</div>"+
                                            "</div>";
                    form +=             "</div>";
                    form +=             "<div class=\"form-row\">";
                    form +=                 "<div class=\"col-md-6\">\n" +
                                                "<div class=\"form-group\">"+
                                                    "<label class=\"control-label\">Tanggal Proses</label>" +
                                                    "<input TYPE='date' value='"+date.format(tglProsees)+"' id='"+FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_REG_DATE]+"'  NAME='"+FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_REG_DATE]+"' class='form-control form-control-sm' required='required'> \n" +
                                                "</div>"+
                                            "</div>";
                    form +=                 "<div class=\"col-md-6\">\n" +
                                                "<div class=\"form-group\">"+
                                                    "<label class=\"control-label\" >Reklame Isi</label>" +
                                                    "<input TYPE='TEXT' value='"+dataSkpd.get("REKLAME_ISI")+"' id='"+FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_REKLAME_ISI]+"'  NAME='"+FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_REKLAME_ISI]+"' class='form-control form-control-sm hrsbayar' required='required'> \n" +
                                                "</div>"+
                                            "</div>";
                    form +=             "</div>";
                    if(getSdhBayar.size()>0){
                    form +=             "<div class=\"form-row\">";
                    form +=                 "<div class=\"col-md-6\">\n" +
                                                "<div class=\"form-group\">"+
                                                    "<label class=\"control-label\">Tanggal Bayar</label>" +
                                                    "<input TYPE='date' value='"+date.format(entBayar.getTglTransaksi())+"' id='FRM_TANGGAL_BAYAR'  NAME='FRM_TANGGAL_BAYAR' class='form-control form-control-sm' required='required'> \n" +
                                                "</div>"+
                                            "</div>";
                    form +=             "</div>";
                    }
                    form +=             "<div class=\"form-row\">";
                    form +=                  "<div class=\"col-md-12\" id='divDetailRekEdit'>\n" +
                                             "</div>";
                    form +=             "</div>";
                    form +=         "</div>"+
                                "</div>"+
                            "</div>";
                } catch (Exception e) {
                    form = e.getMessage();
                }


                response.getWriter().print(form);
            }else if(action.equals("listdetailrekedit")){
                String form = "";
                
                try {
                    long rekmain = FRMQueryString.requestLong(request, "rekmain");
                    HashMap<String,String> dataSkpd = new HashMap<String,String>();
                    
                    if(rekmain != 0){
                        String wrGetMain = ""+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_SKPD_MAIN_ID]+"="+rekmain;
                        Vector dataMain = PstReklameSkpdMain.listJoinPeriode(0, 0, wrGetMain, "");
                        if(dataMain.size()>0){
                            dataSkpd = (HashMap) dataMain.get(0);
                        }
                    }
                    
                    //get detial reklame
                    HashMap<String,String> dataDetail = new HashMap<String,String>();
                    String wrDetail = "`"+PstReklameSkpdDetail.TBL_REKLAME_SKPD_DETAIL+"`."+PstReklameSkpdDetail.fieldNames[PstReklameSkpdDetail.FLD_SKPD_MAIN_ID]+"="+dataSkpd.get("IDREKMAIN");
                    Vector rekDetail = PstReklameSkpdDetail.listJoinReklameJenis(0, 0, wrDetail, "");
                    form +="<center>"+
                                "<table border='1' width='100%'>"+
                                    "<tr>"+
                                        "<td>No.</td>"+
                                        "<td>Ukuran</td>"+
                                        "<td>Jenis Reklame</td>"+
                                        "<td>Lokasi</td>"+
                                        "<td>Kec</td>"+
                                        "<td>Kelurahan</td>"+
                                        "<td>Action</td>"+
                                    "</tr>";
                    int no = 1;
                    for (int i = 0; i < rekDetail.size(); i++) {
                        dataDetail = (HashMap) rekDetail.get(i);
                    form +="        <tr>"+
                                        "<td>"+no+"</td>"+
                                        "<td>"+dataDetail.get("PANJANG")+" x "+dataDetail.get("LEBAR")+" x "+dataDetail.get("SISI")+" x "+dataDetail.get("JUMLAH")+" x "+dataDetail.get("NILAI_PAJAK")+"</td>"+
                                        "<td>"+dataDetail.get("NAMA_REK_JENIS")+"</td>"+
                                        "<td>"+dataDetail.get("LOKASI_REK")+"</td>"+
                                        "<td>"+dataDetail.get("KEC")+"</td>"+
                                        "<td>"+dataDetail.get("KEL")+"</td>"+
                                        "<td><center><button type=\"button\" value='"+dataDetail.get("MAINID")+"' class=\"btn btn-warning btnEditRek\" style='margin: 2'>Edit</button></center></td>"+
                                    "</tr>";
                        no++;
                    }
                    form +=     "</table>"+
                            "</center>";
                } catch (Exception e) {
                    form = e.getMessage();
                }
                
                response.getWriter().print(form);
            
            }else if(action.equals("formeditdetail")){
                String form = "";
                long rekmain = FRMQueryString.requestLong(request, "rekmain");
                long rekdetail = FRMQueryString.requestLong(request, "rekdetailid");
                try {
                    //get detial reklame
                    HashMap<String,String> dataDetail = new HashMap<String,String>();
                    String wrDetail = "`"+PstReklameSkpdDetail.TBL_REKLAME_SKPD_DETAIL+"`."+PstReklameSkpdDetail.fieldNames[PstReklameSkpdDetail.FLD_SKPD_DETAIL_ID]+"="+rekdetail;
                    Vector rekDetail = PstReklameSkpdDetail.listJoinReklameJenis(0, 0, wrDetail, "");
                    dataDetail = (HashMap) rekDetail.get(0);
                    
                    Vector kec_key = new Vector(1,1);
                    Vector kec_value = new Vector(1,1);
                    String wrKecamatan = "ID_KAB = 1";
                    Vector getKecamatan = PstKecamatan.list(0, 0, wrKecamatan, PstKecamatan.fieldNames[PstKecamatan.FLD_NM_KECAMATAN]+" ASC");
                    for (int i = 0; i <=getKecamatan.size()-1; i++) {
                        Kecamatan entKecamatan = (Kecamatan) getKecamatan.get(i);  
                        kec_key.add(""+entKecamatan.getOID());
                        kec_value.add(""+entKecamatan.getNmKecamatan());
                    }
                    
                    Vector kel_key = new Vector(1,1);
                    Vector kel_value = new Vector(1,1);
                    kel_key.add("");
                    kel_value.add("--- pilih ---");
                    String wrKelurahan = ""+PstKelurahan.fieldNames[PstKelurahan.FLD_ID_KECAMATAN]+"="+dataDetail.get("ID_KEC");
                    Vector getKelurahan = PstKelurahan.list(0, 0, wrKelurahan, PstKelurahan.fieldNames[PstKelurahan.FLD_NM_KELURAHAN]+" ASC");
                    for (int i = 0; i <=getKelurahan.size()-1; i++) {
                        Kelurahan entKelurahan = (Kelurahan) getKelurahan.get(i);  
                        kel_key.add(""+entKelurahan.getOID());
                        kel_value.add(""+entKelurahan.getNmKelurahan());
                    }
                    
                    Vector jsn_iklan_key = new Vector(1,1);
                    Vector jsn_iklan_value = new Vector(1,1);
                    jsn_iklan_key.add("");
                    jsn_iklan_value.add("--- pilih ---");
                    String wrJnsRek = "";
                    Vector getJnsIkaln = PstRekJenis.list(0, 0, "", "");
                    for (int i = 0; i <=getJnsIkaln.size()-1; i++) {
                        RekJenis entRekJenis = (RekJenis) getJnsIkaln.get(i);  
                        jsn_iklan_key.add(""+entRekJenis.getOID());
                        jsn_iklan_value.add(""+entRekJenis.getNama_rek_jenis());
                    }
                    
                    if(rekDetail.size()>0){
                        form = 
                        "<div class=\"col-md-12\">\n" +
                            "<div class=\"form-row\">\n" +
                                "<div class=\"col-md-3\">\n" +
                                    "<div class=\"form-group\">\n" +
                                         "<b>Jenis Reklame</b>\n" +
                                    "</div>\n" +
                                "</div>\n" +
                                "<div class=\"col-md-8\">\n" +
                                    "<div class=\"form-group\">\n" +
                                        "<input type=\"hidden\" name=\"idskpdmainedt\" id=\"idskpdmainedt\" class=\"form-control\" value='"+rekmain+"'>   \n" +
                                        "<input type=\"hidden\" name=\"idskpddetailedt\" id=\"idskpddetailedt\" class=\"form-control\" value='"+rekdetail+"'>   \n" +
                                        ControlCombo.drawBootsratap(FrmReklameSkpdDetail.fieldNames[FrmReklameSkpdDetail.FRM_FIELD_REK_JENIS_ID], null,dataDetail.get("REK_JENIS_ID"), jsn_iklan_key, jsn_iklan_value, "required='required' disabled", "form-control form-control-sm period")+
                                    "</div>\n" +
                                "</div>\n" +
                            "</div>\n" +
                            "<div class=\"form-row\">\n" +
                                "<div class=\"col-md-3\">\n" +
                                    "<div class=\"form-group\">\n" +
                                         "<b>Pajang</b>\n" +
                                    "</div>\n" +
                                "</div>\n" +
                                "<div class=\"col-md-8\">\n" +
                                    "<div class=\"form-group\">\n" +
                                        "<input type=\"text\" name='"+FrmReklameSkpdDetail.fieldNames[FrmReklameSkpdDetail.FRM_FIELD_PANJANG]+"' id='"+FrmReklameSkpdDetail.fieldNames[FrmReklameSkpdDetail.FRM_FIELD_PANJANG]+"' class=\"form-control noNotif\" value='"+dataDetail.get("PANJANG")+"' disabled>   \n" +
                                    "</div>\n" +
                                "</div>\n" +
                            "</div>\n" +
                            "<div class=\"form-row\">\n" +
                                "<div class=\"col-md-3\">\n" +
                                    "<div class=\"form-group\">\n" +
                                         "<b>Lebar</b>\n" +
                                    "</div>\n" +
                                "</div>\n" +
                                "<div class=\"col-md-8\">\n" +
                                    "<div class=\"form-group\">\n" +
                                        "<input type=\"text\" name='"+FrmReklameSkpdDetail.fieldNames[FrmReklameSkpdDetail.FRM_FIELD_LEBAR]+"' id='"+FrmReklameSkpdDetail.fieldNames[FrmReklameSkpdDetail.FRM_FIELD_LEBAR]+"' class=\"form-control noNotif\" value='"+dataDetail.get("LEBAR")+"' disabled>   \n" +
                                    "</div>\n" +
                                "</div>\n" +
                            "</div>\n" +
                            "<div class=\"form-row\">\n" +
                                "<div class=\"col-md-3\">\n" +
                                    "<div class=\"form-group\">\n" +
                                         "<b>Sisi</b>\n" +
                                    "</div>\n" +
                                "</div>\n" +
                                "<div class=\"col-md-8\">\n" +
                                    "<div class=\"form-group\">\n" +
                                        "<input type=\"text\" name='"+FrmReklameSkpdDetail.fieldNames[FrmReklameSkpdDetail.FRM_FIELD_SISI]+"' id='"+FrmReklameSkpdDetail.fieldNames[FrmReklameSkpdDetail.FRM_FIELD_SISI]+"' class=\"form-control noNotif\" value='"+dataDetail.get("SISI")+"' disabled>   \n" +
                                    "</div>\n" +
                                "</div>\n" +
                            "</div>\n" +
                            "<div class=\"form-row\">\n" +
                                "<div class=\"col-md-3\">\n" +
                                    "<div class=\"form-group\">\n" +
                                         "<b>Jumlah</b>\n" +
                                    "</div>\n" +
                                "</div>\n" +
                                "<div class=\"col-md-8\">\n" +
                                    "<div class=\"form-group\">\n" +
                                        "<input type=\"text\" name='"+FrmReklameSkpdDetail.fieldNames[FrmReklameSkpdDetail.FRM_FIELD_JUMLAH]+"' id='"+FrmReklameSkpdDetail.fieldNames[FrmReklameSkpdDetail.FRM_FIELD_JUMLAH]+"' class=\"form-control noNotif\" value='"+dataDetail.get("JUMLAH")+"' disabled>   \n" +
                                    "</div>\n" +
                                "</div>\n" +
                            "</div>\n" +
                            "<div class=\"form-row\">\n" +
                                "<div class=\"col-md-3\">\n" +
                                    "<div class=\"form-group\">\n" +
                                         "<b>Nilai Pajak</b>\n" +
                                    "</div>\n" +
                                "</div>\n" +
                                "<div class=\"col-md-8\">\n" +
                                    "<div class=\"form-group\">\n" +
                                        "<input type=\"text\" name='"+FrmReklameSkpdDetail.fieldNames[FrmReklameSkpdDetail.FRM_FIELD_NILAI_PAJAK]+"' id='"+FrmReklameSkpdDetail.fieldNames[FrmReklameSkpdDetail.FRM_FIELD_NILAI_PAJAK]+"' class=\"form-control noNotif\" value='"+dataDetail.get("NILAI_PAJAK")+"' disabled>   \n" +
                                    "</div>\n" +
                                "</div>\n" +
                            "</div>\n" +
                            "<div class=\"form-row\">\n" +
                                "<div class=\"col-md-3\">\n" +
                                    "<div class=\"form-group\">\n" +
                                         "<b>Total</b>\n" +
                                    "</div>\n" +
                                "</div>\n" +
                                "<div class=\"col-md-8\">\n" +
                                    "<div class=\"form-group\">\n" +
                                        "<input type=\"text\" name='"+FrmReklameSkpdDetail.fieldNames[FrmReklameSkpdDetail.FRM_FIELD_TOTAL]+"' id='"+FrmReklameSkpdDetail.fieldNames[FrmReklameSkpdDetail.FRM_FIELD_TOTAL]+"' class=\"form-control noNotif\" value='"+dataDetail.get("TOTAL")+"' disabled>   \n" +
                                    "</div>\n" +
                                "</div>\n" +
                            "</div>\n" +
                            "<div class=\"form-row\">\n" +
                                "<div class=\"col-md-3\">\n" +
                                    "<div class=\"form-group\">\n" +
                                         "<b>Lokasi</b>\n" +
                                    "</div>\n" +
                                "</div>\n" +
                                "<div class=\"col-md-8\">\n" +
                                    "<div class=\"form-group\">\n" +
                                        "<input type=\"text\" name='"+FrmReklameSkpdDetail.fieldNames[FrmReklameSkpdDetail.FRM_FIELD_LOKASI_PEMASANGAN_DETAIL]+"' id='"+FrmReklameSkpdDetail.fieldNames[FrmReklameSkpdDetail.FRM_FIELD_LOKASI_PEMASANGAN_DETAIL]+"' class=\"form-control noNotif\" value='"+dataDetail.get("LOKASI_REK")+"'>   \n" +
                                    "</div>\n" +
                                "</div>\n" +
                            "</div>\n" +
                            "<div class=\"form-row\">\n" +
                                "<div class=\"col-md-3\">\n" +
                                    "<div class=\"form-group\">\n" +
                                         "<b>Kecamatan</b>\n" +
                                    "</div>\n" +
                                "</div>\n" +
                                "<div class=\"col-md-8\">\n" +
                                    "<div class=\"form-group\">\n" +
                                        ControlCombo.drawBootsratap(FrmReklameSkpdDetail.fieldNames[FrmReklameSkpdDetail.FRM_FIELD_ID_KEC_DETAIL], null,dataDetail.get("ID_KEC"), kec_key, kec_value, "required='required'", "form-control form-control-sm period")+
                                    "</div>\n" +
                                "</div>\n" +
                            "</div>\n" +
                            "<div class=\"form-row\">\n" +
                                "<div class=\"col-md-3\">\n" +
                                    "<div class=\"form-group\">\n" +
                                         "<b>Kelurahan</b>\n" +
                                    "</div>\n" +
                                "</div>\n" +
                                "<div class=\"col-md-8\">\n" +
                                    "<div class=\"form-group\">\n" +
                                        ControlCombo.drawBootsratap(FrmReklameSkpdDetail.fieldNames[FrmReklameSkpdDetail.FRM_FIELD_ID_KEL_DETAIL], null,dataDetail.get("ID_KEL"),kel_key, kel_value, "required='required'", "form-control form-control-sm period")+
                                    "</div>\n" +
                                "</div>\n" +
                            "</div>\n" +
                        "</div>";
                    }
                } catch (Exception e) {
                    form = e.getMessage();
                }
                
                response.getWriter().print(form);
            
            }else if(action.equals("frmdocpemberitahuan")){
                long oidLaporan = FRMQueryString.requestLong(request, "oidLaporan");
                long oidRekMain = FRMQueryString.requestLong(request, "oidRekMain");
                long badanid = FRMQueryString.requestLong(request, "badanid");
                int notif = FRMQueryString.requestInt(request, "notif");
                
                String form = "";
                Date now = new Date();

                try {
                    String wrNotifchk = PstNoDocPemberitauan.fieldNames[PstNoDocPemberitauan.FLD_ID_SKPD_MAIN]+"="+oidRekMain;
                    wrNotifchk += " AND "+PstNoDocPemberitauan.fieldNames[PstNoDocPemberitauan.FLD_NOTIF]+"=1";
                    Vector listNotifchk = PstNoDocPemberitauan.list(0, 0, wrNotifchk, "");
                    if ((listNotifchk.size()>0 && notif == 2) || notif == 1) { 
                    
                        NamaBadan entbadan = new  NamaBadan();
                        if(badanid != 0){
                            entbadan = PstNamaBadan.fetchExc(badanid);
                        }

                        String tanggalTerbit = "";
                        NoDocPemberitauan entNotif = new NoDocPemberitauan();
                        String wrNotif = PstNoDocPemberitauan.fieldNames[PstNoDocPemberitauan.FLD_ID_SKPD_MAIN]+"="+oidRekMain;
                        wrNotif += " AND "+PstNoDocPemberitauan.fieldNames[PstNoDocPemberitauan.FLD_NOTIF]+"="+notif;
                        Vector listNotif = PstNoDocPemberitauan.list(0, 0, wrNotif, "");
                        if (listNotif.size()>0) {
                            entNotif = (NoDocPemberitauan) listNotif.get(0);
                            tanggalTerbit = date.format(entNotif.getTanggal());
                        }else{
                            tanggalTerbit = date.format(now);
                        }

                        form += ""+
                        "<input type=\"hidden\" name=\"oidTagihan\" id=\"oidTagihan\" value='"+oidLaporan+"'>   \n" +
                        "<input type=\"hidden\" name=\"oidrekmain\" id=\"oidrekmain\" value='"+oidRekMain+"'>   \n" +
                        "<input type=\"hidden\" name=\"email\" id=\"email\" value='"+entbadan.getNemail()+"'>   \n" +
                        "<input type=\"hidden\" name=\"notif\" id=\"notif\" value='"+notif+"'>   \n" +
                        "<div class=\"col-md-12\">\n" +
                            "<div class=\"form-row\">\n" +
                                "<div class=\"col-md-3\">\n" +
                                    "<div class=\"form-group\">\n" +
                                         "<b>Nomer</b>\n" +
                                    "</div>\n" +
                                "</div>\n" +
                                "<div class=\"col-md-8\">\n" +
                                    "<div class=\"form-group\">\n" +
                                        "<input type=\"text\" name=\"noNotif\" id=\"noNotif\" class=\"form-control noNotif\" value='"+entNotif.getNo()+"'>   \n" +
                                    "</div>\n" +
                                "</div>\n" +
                            "</div>\n" +
                            "<div class=\"form-row\">\n" +
                                "<div class=\"col-md-3\">\n" +
                                    "<div class=\"form-group\">\n" +
                                        "<b>Tanggal Terbit</b>\n" +
                                    "</div>\n" +
                                "</div>\n" +
                                "<div class=\"col-md-8\">\n" +
                                    "<div class=\"form-group\">\n" +
                                        "<input type=\"date\" name=\"tglterbit\" id=\"tglterbit\" class=\"form-control\" value='"+tanggalTerbit+"'>   \n" +
                                    "</div>\n" +
                                "</div>\n" +
                            "</div>\n" +
                        "</div>";
                    }else{
                        form = "false";
                    }
                } catch (Exception e) {
                    form = e.getMessage();
                }


                response.getWriter().print(form);
            }else if(action.equals("frmdocperingatan")){
                long oidLaporan = FRMQueryString.requestLong(request, "oidLaporan");
                long oidRekMain = FRMQueryString.requestLong(request, "oidRekMain");
                long badanid = FRMQueryString.requestLong(request, "badanid");
                
                String form = "";
                Date now = new Date();
                String idNotif = "0";
                String No = "0";

                try {
                    //get perberitahuan
                    NoDocPemberitauan entNotif = new NoDocPemberitauan();
                    String wrNotif = PstNoDocPemberitauan.fieldNames[PstNoDocPemberitauan.FLD_ID_SKPD_MAIN]+"="+oidRekMain;
                    Vector listNotif = PstNoDocPemberitauan.list(0, 0, wrNotif, "");
                    if (listNotif.size()>0) {
                        entNotif = (NoDocPemberitauan) listNotif.get(0);
                    }
                    
                    String wrNotifchk = PstNoDocPemberitauan.fieldNames[PstNoDocPemberitauan.FLD_ID_SKPD_MAIN]+"="+oidRekMain;
                    wrNotifchk += " AND "+PstNoDocPemberitauan.fieldNames[PstNoDocPemberitauan.FLD_NOTIF]+" = 2";
                    Vector listNotifchk = PstNoDocPemberitauan.list(0, 0, wrNotifchk, "");
                    if (listNotifchk.size()>0) {
                        NamaBadan entbadan = new  NamaBadan();
                        if(badanid != 0){
                            entbadan = PstNamaBadan.fetchExc(badanid);
                        }

                        String tanggalTerbit = "";
                        JSONObject data = new JSONObject();
                        String wrNotif2 = "notif."+PstNoDocPemberitauan.fieldNames[PstNoDocPemberitauan.FLD_ID_NOTIF]+"="+entNotif.getOID();
                        JSONArray listNotif2 = PstNoDocPeringatan.listJoinNotif(0, 0, wrNotif2, "");
                        if (listNotif2.length()>0) {
                            data = (JSONObject) listNotif2.get(0);
                            tanggalTerbit = date.format(date.parse(""+data.get("TANGGAL")));
                            idNotif = ""+data.getString("IDNOTIF");
                            No = ""+data.get("NO");
                        }else{
                            tanggalTerbit = date.format(now);
                        }

                        form += ""+
                        "<input type=\"hidden\" name=\"oidTagihan\" id=\"oidTagihan\" value='"+oidLaporan+"'>   \n" +
                        "<input type=\"hidden\" name=\"oidrekmain\" id=\"oidrekmain\" value='"+oidRekMain+"'>   \n" +
                        "<input type=\"hidden\" name=\"oidnotif\" id=\"oidnotif\" value='"+entNotif.getOID()+"'>   \n" +
                        "<input type=\"hidden\" name=\"email\" id=\"email\" value='"+entbadan.getNemail()+"'>   \n" +
                        "<div class=\"col-md-12\">\n" +
                            "<div class=\"form-row\">\n" +
                                "<div class=\"col-md-3\">\n" +
                                    "<div class=\"form-group\">\n" +
                                         "<b>Nomer</b>\n" +
                                    "</div>\n" +
                                "</div>\n" +
                                "<div class=\"col-md-8\">\n" +
                                    "<div class=\"form-group\">\n" +
                                        "<input type=\"text\" name=\"noNotif\" id=\"noNotif\" class=\"form-control noNotif\" value='"+No+"'>   \n" +
                                    "</div>\n" +
                                "</div>\n" +
                            "</div>\n" +
                            "<div class=\"form-row\">\n" +
                                "<div class=\"col-md-3\">\n" +
                                    "<div class=\"form-group\">\n" +
                                        "<b>Tanggal Terbit</b>\n" +
                                    "</div>\n" +
                                "</div>\n" +
                                "<div class=\"col-md-8\">\n" +
                                    "<div class=\"form-group\">\n" +
                                        "<input type=\"date\" name=\"tglterbit\" id=\"tglterbit\" class=\"form-control\" value='"+tanggalTerbit+"'>   \n" +
                                    "</div>\n" +
                                "</div>\n" +
                            "</div>\n" +
                        "</div>";
                    }else{
                        form += "false";
                    }
                } catch (Exception e) {
                    form = e.getMessage();
                }

                response.getWriter().print(form);
            }else if(action.equals("formpengembalianjbb")){
                //masa Pajak
                String monthDisplay = "";
                if(12<10){
                    monthDisplay="0"+12;
                }else{
                    monthDisplay=""+12;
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
                Vector years_key = new Vector(1,1);
                Vector years_value = new Vector(1,1);
                for(int i=2021-limit;i<=2021;i++){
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
                                                "<label class=\"control-label\">NO. Wajip Pajak</label>" +
                                                "<div class=\"input-group mb-3\">"+
                                                    "<input TYPE='hidden' id='oidrekmain'  NAME='oidrekmain'  VALUE=''> \n" +
                                                    "<input TYPE='hidden' id='jbbid'  NAME='jbbid'  VALUE=''> \n" +
                                                    "<input TYPE='hidden' id='skpdTurun'  NAME='skpdTurun'  VALUE=''> \n" +
                                                    "<input TYPE='hidden' id='skpdNew'  NAME='skpdNew'  VALUE=''> \n" +
                                                    "<input TYPE='TEXT' id='searchpengambilan' autocomplete=\"off\"  NAME='searchpengambilan' class='form-control form-control-sm searchpengambilan ui-autocomplete-input' VALUE=''> \n" +
                                                    "<button class=\"btn btn btn-warning btn-sm\" type=\"button\" id='btndetailsearch'><i class=\"fas fa-search\"></i></button>"+
                                                "</div>"+
                                                "<div style=\"z-index: 1000;position: absolute;width:106%;left: -7%;top: 80%;\" >\n" +
                                                    "<ul style=\"list-style:none;\" id=\"dataList\">\n" +
                                                    "</ul>\n" +
                                                "</div>"+
                                            "</div>"+
                                       "</div>"+
                                   "</div>";
                modal +=            "<div class=\"form-row\">"+
                                        "<div class=\"col-md-10\">\n" +
                                            "<div class=\"form-group\">"+
                                            "</div>"+
                                        "</div>";
                modal +=                "<div class=\"col-md-2\">\n" +
                                           "<div class=\"form-group float-end\">"+
//                                               "<button type=\"button\" value=\"0\" class=\"btn btn-success pull-left btnCariTagihan\" id=\"btnCariTagihan\" style='float: right;'>Cari Jbb</button>\n" +
                                           "</div>"+
                                       "</div>"+
                                   "</div>"+
                                   "<div id='contentReturn'></div>"+
                                "</div>"+
                            "</div>"+
                        "</div>";
                response.getWriter().print(modal);
            }else if(action.equals("autocompletejbb")){
                String dataPengambalian = "";
                String datasearch = FRMQueryString.requestString(request, "datasearch");
                String wrPengem = "1=1";
                if(!datasearch.equals("")){
                    wrPengem += "   AND (`rekMain`.`NOMER_PAJAK` LIKE '%"+datasearch+"%'\n";
                    wrPengem += "   OR `namabadan`.`NAMA_BADAN` LIKE '%"+datasearch+"%'\n";
                    wrPengem += ")\n";
                }
                wrPengem += "   AND `rekMain`.`STATUS` = "+AppSetting.JNS_PERMOHONAN_TURUN+"\n";
                wrPengem += " AND ISNULL(tb_jbb."+PstReklame_jbb.fieldNames[PstReklame_jbb.FLD_JBB_TGL_TARIK]+")\n";
                wrPengem += " AND tb_jbb."+PstReklame_jbb.fieldNames[PstReklame_jbb.FLD_JBB_TARIK]+"=0\n";
                wrPengem += " AND rekMain."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_SKPD_MAIN_ID]+" NOT IN (SELECT ID_SKPD_TURUN FROM "+PstJbbRetun.TBL_JBB_RETUN+")\n";
                
                ArrayList <HashMap> dataJbb = PstReklame_jbb.listJbbJoinPengembalian(0, 5, wrPengem, "");
                if(dataJbb.size()>0){
                    for (int i = 0; i < dataJbb.size(); i++) {
                        HashMap<String,String> data = (HashMap) dataJbb.get(i);
                        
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
                        
                        String dataString = " data-noWp='"+data.get("NOPAJAK")+"' ";
                        dataString += " data-jbbid='"+data.get("JBBID")+"' ";
                        dataString += " data-skpdturun='"+data.get("SKPDMAINID")+"' ";
                        dataPengambalian +="<li><center><button type='button' class='listdatapengem' id='listdatapengem' "+dataString+" value='"+skpdMain+"'>"+data.get("NOPAJAK")+" | "+data.get("NAMAUSAHA")+"</button></center></li>";
                    }
                }else{
                    dataPengambalian +="<li><center>Data Tidak Di Temukan</center></li>";
                }
                response.getWriter().print(dataPengambalian);
            }else if(action.equals("modalpengembalian")){
                String modal = "";
                String modalFooter = "";
                JSONObject respons = new JSONObject();
                Date nowDate = new Date();
                
                String oidPayment = FRMQueryString.requestString(request, "rekmaindata");
                try {
                    String wrPengem = "rekMain.SKPD_MAIN_ID = "+oidPayment;
                    ArrayList <HashMap> dataJbb = PstReklame_jbb.listJbbJoin(0, 0, wrPengem, "");
                    HashMap<String,String> data = new HashMap<>();
                    if(dataJbb.size()>0){
                        for (int i = 0; i < dataJbb.size(); i++) {
                            data = (HashMap) dataJbb.get(i);
                        }
                    }
                    
                    modal =  "<hr><div class=\"row\">"+
                                "<div class=\"col-xl-12\">";
                    modal +=            "<div class=\"form-row mt-3\">"+
                                            "<div class=\"col-md-6\">\n" +
                                                "<div class=\"form-group\">"+
                                                    "<label class=\"control-label\">NPWPD</label>" +
                                                    "<input TYPE='TEXT'  NAME='' class='form-control form-control-sm' VALUE='"+data.get("NPWPD")+"' readonly> \n" +
                                                "</div>"+
                                            "</div>";
                    modal +=                 "<div class=\"col-md-6\">\n" +
                                                "<div class=\"form-group\">"+
                                                    "<label class=\"control-label\" >No.Wajip Pajak</label>" +
                                                    "<input TYPE='TEXT'  NAME='' class='form-control form-control-sm' VALUE='"+data.get("NOPAJAK")+"' readonly> \n" +
                                                "</div>"+
                                            "</div>"+
                                        "</div>";
                    modal +=            "<div class=\"form-row\">"+
                                            "<div class=\"col-md-6\">\n" +
                                                "<div class=\"form-group\">"+
                                                    "<label class=\"control-label\">Awal Massa Pajak</label>" +
                                                    "<input TYPE='TEXT'  NAME='' class='form-control form-control-sm' VALUE='"+data.get("AKHIRIJIN")+"' readonly> \n" +
                                                "</div>"+
                                            "</div>";
                    modal +=                 "<div class=\"col-md-6\">\n" +
                                                "<div class=\"form-group\">"+
                                                    "<label class=\"control-label\" >Akhir Massa Pajak</label>" +
                                                    "<input TYPE='TEXT'  NAME='' class='form-control form-control-sm' VALUE='"+data.get("SELESAIIJIN")+"' readonly> \n" +
                                                "</div>"+
                                            "</div>"+
                                        "</div>"+
                                        "<div class=\"form-row\">";
                    modal +=                 "<div class=\"col-md-6\">\n" +
                                                "<div class=\"form-group\">"+
                                                    "<label class=\"control-label\">Nama Usaha</label>" +
                                                    "<input TYPE='TEXT'  NAME='' class='form-control form-control-sm' VALUE='"+data.get("NAMAUSAHA")+"' readonly> \n" +
                                                "</div>"+
                                            "</div>";
                    modal +=                 "<div class=\"col-md-6\">\n" +
                                                "<div class=\"form-group\">"+
                                                    "<label class=\"control-label\" >Alamat Usaha</label>" +
                                                    "<input TYPE='TEXT'  NAME='' class='form-control form-control-sm' VALUE='"+data.get("ALAMATUSAHA")+"' readonly> \n" +
                                                "</div>"+
                                            "</div>"+
                                        "</div>"+
                                        "<div class=\"form-row\">";
                    modal +=                 "<div class=\"col-md-6\">\n" +
                                                "<div class=\"form-group\">"+
                                                    "<label class=\"control-label\">Tanggal Turun</label>" +
                                                    "<input TYPE='TEXT' id=''  NAME='' class='form-control form-control-sm' VALUE='"+data.get("ALAMATUSAHA")+"' readonly> \n" +
                                                "</div>"+
                                            "</div>";
                    modal +=                 "<div class=\"col-md-6\">\n" +
                                                "<div class=\"form-group\">"+
                                                    "<label class=\"control-label\" >Jumlah Jbb</label>" +
                                                    "<input TYPE='TEXT' id='jumlahjbb'  NAME='jumlahjbb' class='form-control form-control-sm' VALUE='"+data.get("SETOR")+"' readonly> \n" +
                                                "</div>"+
                                            "</div>"+
                                        "</div>"+
                                        "<div class=\"form-row\">";
                    modal +=                 "<div class=\"col-md-6\">\n" +
                                                "<div class=\"form-group\">"+
                                                    "<label class=\"control-label\">Tanggal Pengembalian</label>" +
                                                    "<input type=\"date\" id='tglpengenbalian' name='tglpengenbalian' class='form-control form-control-sm tglpengenbalian' value='"+date.format(nowDate)+"' >" +
                                                "</div>"+
                                            "</div>";
                    modal +=                 "<div class=\"col-md-6\">\n" +
                                                "<div class=\"form-group\">"+
                                                    "<label class=\"control-label\" >Jumlah Pengembalian</label>" +
                                                    "<input TYPE='TEXT' id='jumlahjbbkembali'  NAME='jumlahjbbkembali' class='form-control form-control-sm'VALUE='"+data.get("SETOR")+"'> \n"+
                                                "</div>"+
                                            "</div>"+
                                        "</div>";
                    modal +=    "</div>"+
                            "</div>";
                    if(Double.valueOf(""+data.get("SETOR")) > 0){
                        modalFooter =   "<button type=\"button\" value='' class=\"btn btn-success pull-left btnTambahBayar\" id=\"btnTambahBayar\" style='float: right;'>Tambah Pengembalian</button>\n";
                    }else{
                        modalFooter =   "<button type=\"button\" value='' class=\"btn btn-success pull-left\" id=\"\" style='float: right;'>Tidak Bisa Melakukan Pengembalian</button>\n";
                    }
                } catch (Exception ex) {
                    Logger.getLogger(sudahBayarAjax.class.getName()).log(Level.SEVERE, null, ex);
                }
                try {
                    respons.put("modal", modal);
                    respons.put("modalFooter", modalFooter);
                } catch (Exception e) {
                }
                
                response.getWriter().print(respons);
            }else if(action.equals("chooseDoc")){
                String modal = "";
                JSONObject respons = new JSONObject();
                //format decimal
                String format = PstSystemProperty.getValueByName("FORMAT_RUPAIAH");
                DecimalFormat rupiah = new DecimalFormat(format);
                
                long idTgh = FRMQueryString.requestLong(request, "idTgh");
                try {
                    if(idTgh !=0){
                        ESPTPD entEsptpd = new ESPTPD();
                        String wrClause = PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_ID_ESPTPD]+" = "+idTgh;
                        Vector dataEsptpd = PstESPTPD.list(0, 0, wrClause, "");
                        entEsptpd = (ESPTPD) dataEsptpd.get(0);
                        
                        String whereClause = " KODE_SKPD = "+idTgh;
                        JSONArray getDocument = PstMappinglaporan.getPaymentPrice(0, 0, whereClause, "");
                        if (getDocument.length()> 0) {
                            for (int i = 0; i < getDocument.length(); i++) {
                                String wrClause1 = " HARUS_DIBAYAR = "+idTgh;
                                wrClause1 += " AND TYPE_LAPORAN = ";
                                Vector dataRek = PstESPTPD.getTghRekBySkpdMain(0, 0, wrClause1, "");
                                JSONObject data = (JSONObject) getDocument.get(i);
                                modal +=     "<div class=\"input-group mb-3\">\n" +
                                                "<div class=\"input-group-prepend\">\n" +
                                                    "<div class=\"input-group-text\">\n" +
                                                        "<input type=\"checkbox\" id='chklaporanDoc'  value='"+data.getString("OID_LAPORAN")+"' checked>\n" +
                                                    "</div>\n" +
                                                "</div>\n" +
                                                "<input type=\"text\" class=\"form-control\" disabled value='"+data.getString("DOC_TITLE")+"'>\n" +
                                                "<input type=\"text\" class=\"form-control\" disabled value='Rp."+rupiah.format(Double.valueOf(data.getString("HARUS_DIBAYAR")))+"'>\n" +
                                            "</div>";
                            }
                        }
                    }else{
                        modal = "System Internal Error";
                        System.out.println("oid Kosong");
                    }
                } catch (Exception ex) {
                    modal = "System Internal Error";
                    System.out.println(ex.getMessage());
                }
                try {
                    respons.put("modal", modal);
                } catch (Exception e) {
                }
                
                response.getWriter().print(respons);
            }
        }else if(iCommand == Command.SAVE){
            JSONObject Jrespon = new JSONObject();
            String Status = "";
            String respon = "";
            String dataHtml = "";
            if(action.equals("edirreklamemain")){
                try {
                    long skpdMain = FRMQueryString.requestLong(request,FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_SKPD_MAIN_ID]);
                    String statusbayar = FRMQueryString.requestString(request,"statusbayar");
                    ReklameSkpdMain entRek = PstReklameSkpdMain.fetchExc(skpdMain);
                    Reklamedenda denda = new Reklamedenda();
                    Reklame_jbb jbb = new Reklame_jbb();
                    
                    //data update\
                    String rekisis = FRMQueryString.requestString(request,FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_REKLAME_ISI]);
                    String reklokasi = FRMQueryString.requestString(request,FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_LOKASI]);
                    long rekkec = FRMQueryString.requestLong(request,FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_KEC_ID]);
                    long rekkel = FRMQueryString.requestLong(request,FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_KEL_ID]);
                    String tanggalProses = FRMQueryString.requestString(request,FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_REG_DATE]);
                    String tglbayar = FRMQueryString.requestString(request,"FRM_TANGGAL_BAYAR");
                    String namaPemo = FRMQueryString.requestString(request,FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_NAMA_PEMOHON]);
                    String alamatPemo = FRMQueryString.requestString(request,FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_ALAMAT_PEMOHON]);
                    
                    String awalPajak = FRMQueryString.requestString(request,FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_TANGGAL_MULAI_IJIN]);
                    String akhirPajak = FRMQueryString.requestString(request,FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_TANGGAL_SELESAI_IJIN]);
                    
                    ReklameSkpdMain updateRek = new ReklameSkpdMain();
                    updateRek.setReklame_isi(rekisis);
                    updateRek.setLokasi(reklokasi);
                    updateRek.setKec_id(rekkec);
                    updateRek.setKel_id(rekkel);
                    updateRek.setReg_date(date.parse(tanggalProses));
                    updateRek.setNamaPemohon(namaPemo);
                    updateRek.setAlamatPemohon(alamatPemo);
                    updateRek.setOID(skpdMain);
                    updateRek.setTanggal_mulai_ijin(Formater.formatDate(awalPajak, "yyyy-MM-dd"));
                    updateRek.setTanggal_selesai_ijin(Formater.formatDate(akhirPajak, "yyyy-MM-dd"));
                    
                    Date awalmassa = datetime.parse(""+entRek.getTanggal_mulai_ijin());
                    String wrUpdateRek = "";
                    wrUpdateRek += "rekmain.`NOMER_PAJAK` = '"+entRek.getNomer_pajak()+"'\n";
                    wrUpdateRek += "AND MONTH(rekmain.`TANGGAL_MULAI_IJIN`) = '"+month.format(awalmassa)+"'\n";
                    wrUpdateRek += "AND DAY(rekmain.`TANGGAL_MULAI_IJIN`) = '"+day.format(awalmassa)+"'\n";
                    wrUpdateRek += "AND rekmain.`ID_KATEGORI` = '"+entRek.getId_kategori()+"'";
                    wrUpdateRek += "AND rekmain.`SKPD_MAIN_ID` = '"+updateRek.getOID()+"'";
                    
                    long status = PstReklameSkpdMain.updateRekMain(updateRek, wrUpdateRek);
                    if(status!=0){
                        String oidTagihan = "";
                        oidTagihan += ""+entRek.getKode_skpd();
                        //update nama pemohon
                        String wrupNamaPemo = ""+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_SKPD_MAIN_ID]+"="+updateRek.getOID();
                        PstReklameSkpdMain.updateNamaPemo(updateRek, wrupNamaPemo);
                        //log
                        String ditail = "Kecamatan : "+rekkec+" | Kelurahan : "+rekkel+" | Isi Reklame : "+rekisis+" | Lokasi : "+reklokasi+" | Nama Pemohon : "+namaPemo;
                        String urlaction = url+""+AppSetting.MASTER_FOLDER+"/wp-reklame-laporan.jsp";
                        log_office logSysHistory = new log_office();
                        logSysHistory.updatetLog(skpdMain, ditail, PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN, "", urlaction, userId);
                        
                        //get jbb
                        Vector skpdJbb = PstReklame_jbb.list(0, 0, PstReklame_jbb.fieldNames[PstReklame_jbb.FLD_SKPD_MAIN_ID]+"="+entRek.getOID(), "");
                        if(skpdJbb.size()>0){
                            jbb = (Reklame_jbb) skpdJbb.get(0);
                            jbb.setJbb_tgl_setor(updateRek.getReg_date());
                            PstReklame_jbb.updateExc(jbb);
                            oidTagihan += ","+jbb.getKode_skpd();
                        }
                        
                        //get denda
                        Vector skpdDenda = PstReklamedenda.list(0, 0, PstReklamedenda.fieldNames[PstReklamedenda.FLD_SKPD_MAIN_ID]+"="+entRek.getOID(), "");
                        if(skpdDenda.size()>0){
                            denda = (Reklamedenda) skpdDenda.get(0);
                            oidTagihan += ","+denda.getKode_skpd();
                        }
                        
                        //update pada table view_e_sptpd tanggal 
                        boolean statusUpdate = PstESPTPD.updateTanggalTagihan(tanggalProses, akhirPajak, oidTagihan);
                        
                        if(statusbayar.equals("true") && statusUpdate){
                            PaymentPhrforOpenPhr updateBayarRek = new PaymentPhrforOpenPhr();
                            updateBayarRek.setTglTransaksi(date.parse(tglbayar));
                            
                            //update tgl bayar
                            String wrGetSdhBayar = "`NO_ID` IN("+entRek.getKode_skpd()+","+denda.getKode_skpd()+","+jbb.getKode_skpd()+")";
                            PstPaymentPhrforOpenPhr.updateTglTx(updateBayarRek,wrGetSdhBayar);
                            
                            //log
                            String ditail2 = "Tgl Bayar : "+tglbayar+" where No tagihan => "+entRek.getKode_skpd()+","+denda.getKode_skpd()+","+jbb.getKode_skpd()+"";
                            String urlaction2 = url+""+AppSetting.MASTER_FOLDER+"/wp-reklame-laporan.jsp";
                            logSysHistory.updatetLog(skpdMain, ditail2, PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR, "", urlaction2, userId);
                        }
                        dataHtml = "Berhasil Merubah Tagihan";
                        Status = "0";
                    }else{
                        dataHtml = "Gagal Merubah Tagihan";
                        Status = "1";
                    }
                } catch (Exception e) {
                    dataHtml = e.getMessage();
                    Status = "1";
                }
                
                try {
                    Jrespon.put("htmldata",dataHtml);
                    Jrespon.put("status", Status);
                    Jrespon.put("respon", respon);
                } catch (JSONException ex) {
                }
                response.getWriter().print(Jrespon);
            }else if(action.equals("editnopemberiatauan")){
                try {
                    long skpdMain = FRMQueryString.requestLong(request,"oidrekmain");
                    int no = FRMQueryString.requestInt(request,"noNotif");
                    String dateTerbit = FRMQueryString.requestString(request,"tglterbit");
                    int notif = FRMQueryString.requestInt(request,"notif");
                    log_office logSysHistory = new log_office();
                    
                    String chkNoNotif = "";  
                    chkNoNotif += PstNoDocPemberitauan.fieldNames[PstNoDocPemberitauan.FLD_ID_SKPD_MAIN]+"="+skpdMain;
                    chkNoNotif += " AND "+PstNoDocPemberitauan.fieldNames[PstNoDocPemberitauan.FLD_NOTIF]+"="+notif;
                    Vector chkdata = PstNoDocPemberitauan.list(0, 0, chkNoNotif, "");
                    if(chkdata.size()> 0){
                        NoDocPemberitauan datain = (NoDocPemberitauan) chkdata.get(0);
                        datain.setNo(no);
                        datain.setTanggal(date.parse(dateTerbit));
                        datain.setNotif(notif);
                        long status = PstNoDocPemberitauan.updateExc(datain);
                        if(status ==0){
                            dataHtml = "Gagal Menambah Nomer Dokumen";
                            Status = "1";
                        }
                        
                        //log
                        String ditail2 = "No : "+datain.getNo()+" | TGL : "+datain.getTanggal();
                        String urlaction2 = url+""+AppSetting.MASTER_FOLDER+"/wp-reklame-jatuh-tempo.jsp";
                        logSysHistory.updatetLog(skpdMain, ditail2, PstNoDocPemberitauan.TBL_NO_DOC_PEMBERITAUAN, "", urlaction2, userId);
                    }else{
                        NoDocPemberitauan datain = new NoDocPemberitauan();
                        datain.setNo(no);
                        datain.setIdSkpdMain(skpdMain);
                        datain.setTanggal(date.parse(dateTerbit));
                        datain.setNotif(notif);
                        long status = PstNoDocPemberitauan.insertExc(datain);
                        if(status ==0){
                            dataHtml = "Gagal Menambah Nomer Dokumen";
                            Status = "1";
                        }
                        
                        //log
                        String ditail2 = "No : "+datain.getNo()+" | TGL : "+datain.getTanggal();
                        String urlaction2 = url+""+AppSetting.MASTER_FOLDER+"/wp-reklame-jatuh-tempo.jsp";
                        logSysHistory.insertLog(skpdMain, ditail2, PstNoDocPemberitauan.TBL_NO_DOC_PEMBERITAUAN, "", urlaction2, userId);
                    }
                } catch (Exception e) {
                    dataHtml = e.getMessage();
                    Status = "1";
                }
                
                try {
                    Jrespon.put("htmldata",dataHtml);
                    Jrespon.put("status", Status);
                    Jrespon.put("respon", respon);
                } catch (JSONException ex) {
                }
                response.getWriter().print(Jrespon);
            }else if(action.equals("editnoperingatan")){
                try {
                    long skpdMain = FRMQueryString.requestLong(request,"oidrekmain");
                    int no = FRMQueryString.requestInt(request,"noNotif");
                    String dateTerbit = FRMQueryString.requestString(request,"tglterbit");
                    String oidnotif = FRMQueryString.requestString(request,"oidnotif");
                    log_office logSysHistory = new log_office();
                    
                    String chkNoPeringat = "";
                    chkNoPeringat += PstNoDocPeringatan.fieldNames[PstNoDocPeringatan.FLD_ID_NOTIF]+"="+oidnotif;
                    Vector chkdata = PstNoDocPeringatan.list(0, 0, chkNoPeringat, "");
                    if(chkdata.size()> 0){
                        NoDocPeringatan datain = (NoDocPeringatan) chkdata.get(0);
                        datain.setNo(no);
                        datain.setTanggal(date.parse(dateTerbit));
                        long status = PstNoDocPeringatan.updateExc(datain);
                        if(status ==0){
                            dataHtml = "Gagal Menambah Nomer Dokumen";
                            Status = "1";
                        }
                        
                        //log
                        String ditail2 = "ID Notif : "+skpdMain+" | No : "+datain.getNo()+" | TGL : "+datain.getTanggal();
                        String urlaction2 = url+""+AppSetting.MASTER_FOLDER+"/wp-reklame-jatuh-tempo.jsp";
                        logSysHistory.updatetLog(skpdMain, ditail2, PstNoDocPeringatan.TBL_NO_DOC_PERINGATAN, "", urlaction2, userId);
                    }else{
                        NoDocPeringatan datain = new NoDocPeringatan();
                        datain.setNo(no);
                        datain.setIdNotif(Long.valueOf(oidnotif));
                        datain.setTanggal(date.parse(dateTerbit));
                        long status = PstNoDocPeringatan.insertExc(datain);
                        if(status ==0){
                            dataHtml = "Gagal Menambah Nomer Dokumen";
                            Status = "1";
                        }
                        
                        //log
                        String ditail2 = "No : "+datain.getNo()+" | TGL : "+datain.getTanggal();
                        String urlaction2 = url+""+AppSetting.MASTER_FOLDER+"/wp-reklame-jatuh-tempo.jsp";
                        logSysHistory.insertLog(skpdMain, ditail2, PstNoDocPeringatan.TBL_NO_DOC_PERINGATAN, "", urlaction2, userId);
                    }
                } catch (Exception e) {
                    dataHtml = e.getMessage();
                    Status = "1";
                }
                
                try {
                    Jrespon.put("htmldata",dataHtml);
                    Jrespon.put("status", Status);
                    Jrespon.put("respon", respon);
                } catch (JSONException ex) {
                }
                response.getWriter().print(Jrespon);
            }else if(action.equals("jbbreturn")){
                try {
                    long jbbid = FRMQueryString.requestLong(request,"jbbid");
                    long skpdTurun = FRMQueryString.requestLong(request,"skpdTurun");
                    long skpdNew = FRMQueryString.requestLong(request,"skpdNew");
                    String tglReturn = FRMQueryString.requestString(request,"tglpengenbalian");
                    String jumlahreturn = FRMQueryString.requestString(request,"jumlahjbbkembali");
                    Date tglParse = new SimpleDateFormat("yyyy-MM-dd").parse(""+tglReturn);  
                    
                    if(jbbid !=0 ){
                        JbbRetun entJbbRetun = new JbbRetun();
                        entJbbRetun.setIdSkpdTurun(skpdTurun);
                        entJbbRetun.setIdSkpd(skpdNew);
                        entJbbRetun.setJmlhTarik(Double.valueOf(""+jumlahreturn));
                        entJbbRetun.setTglTarik(tglParse);
                        
                        long status = PstJbbRetun.insertExc(entJbbRetun);
                        if(status !=0 ){
                            Status = "0";
                            respon = "Berhasil Di Tarik";
                            log_office logSysHistory = new log_office();
                            //log
                            String ditail2 = "ID Jbb : "+status+" | Tgl Tarik : "+tglReturn+" | Jumlah : "+jumlahreturn;
                            String urlaction2 = url+""+AppSetting.MASTER_FOLDER+"/wp-pengembalian-jbb.jsp";
                            logSysHistory.insertLog(status, ditail2, PstReklame_jbb.TBL_REKLAME_JBB, "", urlaction2, userId);
                        }else{
                            Status = "1";
                            respon = "Gagal Melakukan Penarikan";
                        }
                    }else{
                        Status = "1";
                        respon = "Error Internal System";
                    }
                    
                } catch (Exception e) {
                    dataHtml = e.getMessage();
                    Status = "1";
                }
                
                try {
                    Jrespon.put("htmldata",dataHtml);
                    Jrespon.put("status", Status);
                    Jrespon.put("respon", respon);
                } catch (JSONException ex) {
                }
                response.getWriter().print(Jrespon);
            }else if(action.equals("saveeditdetail")){
                try {
                    long rekdetailid = FRMQueryString.requestLong(request,"rekdetailid");
                    
                    String lokasi = FRMQueryString.requestString(request,FrmReklameSkpdDetail.fieldNames[FrmReklameSkpdDetail.FRM_FIELD_LOKASI_PEMASANGAN_DETAIL]);
                    long idKec = FRMQueryString.requestLong(request,FrmReklameSkpdDetail.fieldNames[FrmReklameSkpdDetail.FRM_FIELD_ID_KEC_DETAIL]);
                    long idKel = FRMQueryString.requestLong(request,FrmReklameSkpdDetail.fieldNames[FrmReklameSkpdDetail.FRM_FIELD_ID_KEL_DETAIL]);
                    
                    if(rekdetailid !=0 ){
                        ReklameSkpdDetail rekDetail = PstReklameSkpdDetail.fetchExc(rekdetailid);
                        rekDetail.setLokasiPemasangan(lokasi);
                        rekDetail.setIdKec(idKec);
                        rekDetail.setIdKel(idKel);
                        
                        long status = PstReklameSkpdDetail.updateExc(rekDetail);
                        if(status !=0 ){
                            Status = "0";
                            respon = "Berhasil Di Rubah";
                            log_office logSysHistory = new log_office();
                            //log
                            String ditail2 = "ID Jbb : "+rekDetail.getOID()+" | Lokasi : "+rekDetail.getLokasiPemasangan()+" | Kecamatan : "+rekDetail.getIdKec()+" | Kelurahan : "+rekDetail.getIdKel()+"";
                            String urlaction2 = url+""+AppSetting.MASTER_FOLDER+"/wp-reklame-laporan.jsp";
                            logSysHistory.updatetLog(rekDetail.getOID(), ditail2, PstReklameSkpdDetail.TBL_REKLAME_SKPD_DETAIL, "", urlaction2, userId);
                        }else{
                            Status = "1";
                            respon = "Gagal Di Rubah";
                        }
                    }else{
                        Status = "1";
                        respon = "Error Internal System";
                    }
                    
                } catch (Exception e) {
                    dataHtml = e.getMessage();
                    Status = "1";
                }
                
                try {
                    Jrespon.put("htmldata",dataHtml);
                    Jrespon.put("status", Status);
                    Jrespon.put("respon", respon);
                } catch (JSONException ex) {
                }
                response.getWriter().print(Jrespon);
            }
        }
    }

    //table all ketetapan 
    public JSONObject listReklame(HttpServletRequest request, HttpServletResponse response,String user){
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
        String allsearch = FRMQueryString.requestString(request,"multisearch");
        String kecamatan = FRMQueryString.requestString(request,FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_KEC_ID]);
        String kelurahan = FRMQueryString.requestString(request,FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_KEL_ID]);
        Long kategoriRek = FRMQueryString.requestLong(request,FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_ID_KATEGORI]);
        Long jenisRek = FRMQueryString.requestLong(request,FrmReklameSkpdDetail.fieldNames[FrmReklameSkpdDetail.FRM_FIELD_REK_JENIS_ID]);
        
        String typeSearch = FRMQueryString.requestString(request,"typeSearch");
        
        String[] cols = {
                            "NPWPD",
                            "KODE_ID_ESPTPD",
                            "NOMERPAJAK",
                            "STATUS",
                            "TYPE_LAPORAN",
                            "NAMA_BADAN",
                            "DURASIREK",
                            "ISIREK",
                            "AKHIR_IJIN",
                            "TGLBAYAR"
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
        this.searchTerm = allsearch;//request.getParameter("sSearch");
        this.colName = colName;
        this.dir = dir;
        this.start = start;
        this.colOrder = col;
        
        
        String whereClause ="";
        
        if (allsearch == null || allsearch == ""){
            whereClause +="";
        }else{
            whereClause +=" AND ("+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_NPWPD]+" like '%"+this.searchTerm+"%'";
            whereClause +=" or "+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_ID_ESPTPD]+" like '%"+this.searchTerm+"%'";
            whereClause +=" or "+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_NOMER_PAJAK]+" like '%"+this.searchTerm+"%'";
            whereClause +=" or "+PstReklamepermohonan.TBL_REKLAMEPERMOHONAN+"."+PstReklamepermohonan.fieldNames[PstReklamepermohonan.FLD_JENIS_PERMOHONAN]+" like '%"+this.searchTerm+"%'";
            whereClause +=" or "+PstJenisKetetapan.TBL_JENIS_KETETAPAN+"."+PstJenisKetetapan.fieldNames[PstJenisKetetapan.FLD_JENIS_KETETAPAN_NAME]+" like '%"+this.searchTerm+"%'";
            whereClause +=" or "+PstNamaBadan.TBL_NAMABADAN+"."+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NAMA_BADAN]+" like '%"+this.searchTerm+"%'";
            whereClause +=" or "+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_REKLAME_ISI]+" like '%"+this.searchTerm+"%'";
            whereClause +=" or "+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_TANGGAL_SELESAI_IJIN]+" like '%"+this.searchTerm+"%'";
            whereClause += ")\n";
        }
        
        if(!tglawal.equals("0") && !tglakhir.equals("0") && typeSearch.equals("1")){
            if(statusTagihan.equals("1")){
                whereClause += " AND`"+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_TANGGAL_SELESAI_IJIN]+"` BETWEEN '"+tglawal+"' AND '"+tglakhir+" 23:59:59' \n";
            }else if(statusTagihan.equals("2")){
                whereClause += " And `"+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"`.`"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_TGLTRANSAKSI]+"` BETWEEN '"+tglawal+"' AND '"+tglakhir+" 23:59:59' \n"; 
            }else if(statusRek.equals("4")){
                whereClause += " AND`"+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_TANGGAL_SELESAI_IJIN]+"` BETWEEN '"+tglawal+"' AND '"+tglakhir+" 23:59:59' \n";
            }else{
                //whereClause += " And view_e_sptpd.`TGL_INPUT` BETWEEN '"+tglawal+"' AND '"+tglakhir+" 23:59:59' \n"; 
                whereClause += " AND`"+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_REG_DATE]+"` BETWEEN '"+tglawal+"' AND '"+tglakhir+" 23:59:59' \n";
            }
        }
       
        String WeCategory = " "+whereClause;
        if(jenisPajak != ""){
           WeCategory +=" And "+PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_PAJAK]+"="+jenisPajak+"\n";
        }if(jenisDokumen != ""){
            WeCategory +=" And "+PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_LAPORAN]+"="+jenisDokumen+"\n";
        }if(abtJenis != "") {
           WeCategory += " And "+PstNamaBadan.fieldNames[PstNamaBadan.FLD_ABT_JENIS_ID]+"="+abtJenis+"\n";
        }if(statusRek != "" && statusRek.equals("3") ){//&& jenisPajak.equals(""+AppSetting.TYPE_REPORT_REKLAME)) {
           WeCategory += " AND "+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_STATUS]+"="+statusRek+"\n";
        }else if(statusRek != ""){// && jenisPajak.equals(""+AppSetting.TYPE_REPORT_REKLAME)){
            if(statusRek.equals("4")){
                WeCategory  += " AND "+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_SKPD_MAIN_ID]+" "
                            + "NOT IN (SELECT rekchild."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_ID_SKPD_PARENT]+" \n"
                            + "FROM "+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+" rekchild \n"
                            + "WHERE rekchild."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_NOMER_PAJAK]+" = "
                            + ""+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_NOMER_PAJAK]+")\n";
                WeCategory  += " AND "+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_STATUS]+" != "+AppSetting.JNS_PERMOHONAN_TURUN+"\n";
            }else{
                WeCategory += " And "+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_JENIS_PERMOHONAN]+"="+statusRek+"\n";
                WeCategory += " AND "+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_STATUS]+"!=3\n";
            }
        }
        //jenis usaha
        if(jenisUsaha != ""){
            WeCategory += " And "+PstNamaBadan.fieldNames[PstNamaBadan.FLD_KODE_JENIS_USAHA]+"="+jenisUsaha+"\n";
        }
        //per bulan
        if(blnBulan != "" && blnTahun != "" && typeSearch.equals("2")){
            if(statusTagihan.equals("1")){
                WeCategory += " And (MONTH(`"+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_TANGGAL_SELESAI_IJIN]+"`) = '"+blnBulan+"'";
                WeCategory += " And YEAR(`"+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_TANGGAL_SELESAI_IJIN]+"`)='"+blnTahun+"')\n";
            }else if(statusTagihan.equals("2")){
                WeCategory += " And (MONTH(`"+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"`.`"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_TGLTRANSAKSI]+"`) = '"+blnBulan+"'";
                WeCategory += " And YEAR(`"+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"`.`"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_TGLTRANSAKSI]+"`)='"+blnTahun+"')\n";
            }else if(statusRek.equals("4")){
                WeCategory += " And (MONTH(`"+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_TANGGAL_SELESAI_IJIN]+"`) = '"+blnBulan+"'";
                WeCategory += " And YEAR(`"+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_TANGGAL_SELESAI_IJIN]+"`)='"+blnTahun+"')\n";
            }else{
                //WeCategory += " And (MONTH(`"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_TGL_INPUT]+"`) = '"+blnBulan+"'";
                //WeCategory += " And YEAR(`"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_TGL_INPUT]+"`)='"+blnTahun+"')\n";
                WeCategory += " And (MONTH(`"+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_REG_DATE]+"`) = '"+blnBulan+"'";
                WeCategory += " And YEAR(`"+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_REG_DATE]+"`)='"+blnTahun+"')\n";
            }
        }
        //pertahun
        if(tahun != "" && typeSearch.equals("3")){
            if(statusTagihan.equals("1")){
                WeCategory += " And YEAR(`"+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_TANGGAL_SELESAI_IJIN]+"`)='"+tahun+"'\n";
            }else if(statusTagihan.equals("2")){
                WeCategory += " And YEAR(`"+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"`.`"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_TGLTRANSAKSI]+"`)='"+tahun+"'\n";
            }else if(statusRek.equals("4")){
                WeCategory += " And YEAR(`"+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_TANGGAL_SELESAI_IJIN]+"`)='"+tahun+"'\n";
            }else{
                //WeCategory += " And "+PstESPTPD.fieldNames[PstESPTPD.FLD_TAHUN_PAJAK]+"="+tahun+"\n";
                WeCategory += " And YEAR(`"+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_REG_DATE]+"`)='"+tahun+"'\n";
            }
        }
        //mencari hanya reklame
        WeCategory += " And "+PstNamaBadan.fieldNames[PstNamaBadan.FLD_KODE_JENIS_WP]+"="+AppSetting.TYPE_REPORT_REKLAME+"\n";
        WeCategory += " And "+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_PAJAK]+"="+AppSetting.TYPE_REPORT_REKLAME+"\n";
        //mencari berdasarkan status tagihan blm bayar /sedah bayar
        if(statusTagihan.equals("2")){
            WeCategory  += " AND `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_ID_ESPTPD]+"` "
                        + "IN ( SELECT `"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_NOID]+"` "
                        + "FROM `"+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"`)\n";
        }else if(statusTagihan.equals("1")){
            WeCategory  += " AND `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_ID_ESPTPD]+"` "
                        + "NOT IN ( SELECT `"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_NOID]+"` "
                        + "FROM `"+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"`)\n";
        }
        //mencari berdasrkan no pajak
        if(!noPajak.equals("")){
            WeCategory += " AND "+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_NOMER_PAJAK]+"="+noPajak+"\n";
        }
        //mencari kecamatan
        if(!kecamatan.equals("") && !kecamatan.equals("0")){
            WeCategory += " AND rekdetail."+PstReklameSkpdDetail.fieldNames[PstReklameSkpdDetail.FLD_ID_KEC]+"="+kecamatan+"\n";
        }
        //mencari kecamatan 
        if(!kelurahan.equals("") && !kelurahan.equals("0")){
            WeCategory += " AND rekdetail."+PstReklameSkpdDetail.fieldNames[PstReklameSkpdDetail.FLD_ID_KEL]+"="+kelurahan+"\n";
        }
        //kategori rek
        if(kategoriRek != 0){
            WeCategory += " AND "+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_ID_KATEGORI]+"="+kategoriRek+"\n";
        }
        //jenis reklame 
        if(jenisRek != 0){
            WeCategory += " AND rekdetail."+PstReklameSkpdDetail.fieldNames[PstReklameSkpdDetail.FLD_REK_JENIS_ID]+"="+jenisRek+"\n";
        }

        String wrJthTempo = typeSearch+","+jthBulan+","+jthTahun;
      
        int total = -1;
        Vector listAlltagihan = PstESPTPD.listAllTagihanRek_2(0, 0, WeCategory, "",wrJthTempo);
        total = listAlltagihan.size();
        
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
        String kategori = FRMQueryString.requestString(request,"schDocType");
        String jthBulan = FRMQueryString.requestString(request,"schJthBulan");
        String jthTahun = FRMQueryString.requestString(request,"schJthTahun");
        String typeSearch = FRMQueryString.requestString(request,"typeSearch");
        int statusReks = FRMQueryString.requestInt(request,"schStatusRek");
        
        if (this.colOrder>=0){
            order += ""+colName+" "+dir+"";
        }
        
        String btnStlye = "style=\"width: 90%;margin: 0 0 5px 6px;\"";
        
        String wrJthTempo = typeSearch+","+jthBulan+","+jthTahun;
        
        Vector listAlltagihan = PstESPTPD.listAllTagihanRek_2(start, amount, whereClause, order, wrJthTempo);
        
        for (int i =0 ; i<=listAlltagihan.size()-1;i++){
            HashMap<String,String> data = (HashMap) listAlltagihan.get(i);
            JSONArray ja = new JSONArray();
            String nomerWpRek = "";
            String statusRek = "";
            
            ja.put("<font>"+data.get("NPWPD")+""+nomerWpRek+"</font>");
            ja.put(data.get("KODEESPTPD"));
            ja.put(data.get("NOMERPAJAK"));
            if(data.get("TYPEPAJAK").equals(""+AppSetting.TYPE_REPORT_REKLAME) && data.get("STATUSREK").equals("3")){
                statusRek = "TURUN";
            }else if(data.get("TYPEPAJAK").equals(""+AppSetting.TYPE_REPORT_REKLAME)){
                statusRek = ""+data.get("JNSPERMOHONANREK")+"";
            }
            if(statusReks == AppSetting.JNS_PERMOHONAN_BELUM){
                statusRek +="(Belum)";
            }
            ja.put(""+statusRek);
            ja.put(data.get("TYPELAPORANNAMA"));
            ja.put(data.get("NAMABADAN"));
            ja.put(data.get("DURASIREK")+" "+data.get("NMPERIODE"));
            ja.put(data.get("ISIREK"));
            ja.put(data.get("AKHIR_IJIN"));
            ja.put(data.get("TGLTRANSAKSI"));
            
            kategori = (kategori == "" || kategori == null ? kategori : "0");String button = "";
            if(data.get("TYPEPAJAK").equals("1") && data.get("TYPELAPORAN").equals("1") && data.get("TGLTERIMA").equals(null)){
                button += "<button style=\"margin-left: 0px;margin-top:5px\" type=\"button\" value='"+data.get("KODEESPTPD")+"' class=\"btn btn-success pull-left btnAddtglTerima\" id=\"btnAddtglTerima\">Atur</button>";
            }
            button += "<div class=\"dropdown print\" id='print' style=\"float: left\">\n" +
            "<button class=\"btn btn-success btn-sm dropdown-toggle\" type=\"button\" id=\"menu1\" data-toggle=\"dropdown\" data-masa-pajak=\"\" data-tahun-pajak=\"\" data-npwpd=\"\" data-idbadan=\"\" data-kategori=\"404\" data-approot=\"/dTaxintegration\" data-lampiran=\"1\" role=\"presentation\">\n" +
            "Print"+
            "</button>\n"
            + "<ul class=\"dropdown-menu \" role=\"menu\" aria-labelledby=\"menu1\" style=\"position: absolute;margin-top: -54%;margin-left: -288%;\">\n";  
                //Vector getKetetapan = PstViewJenisKetetapan.listKetetapan(0, 0, PstViewJenisKetetapan.fieldNames[PstViewJenisKetetapan.FLD_JENIS_KETETAPAN_ID]+"="+data.get("TYPELAPORAN"), "");
                
                String massa = "";
                String tahun = "";
                String npwpd = "";
                String kodeEsptpd ="";
                String noSptpd = "";
                String typepajak = "0";
//                if (getKetetapan.size()>0) {
//                    for (int k = 0; k <=getKetetapan.size()-1; k++) {
//                        ViewJenisKetetapan enJenisKetetapan = (ViewJenisKetetapan) getKetetapan.get(k);
//                        if(data.get("TYPEPAJAK").equals(""+AppSetting.TYPE_REPORT_REKLAME)){
//                            String wrDataPrint = "";//`"+PstReklame_jbb.TBL_REKLAME_JBB+"`.`"+PstReklame_jbb.fieldNames[PstReklame_jbb.FLD_KODE_SKPD]+"` = "+data.get("KODEESPTPD")+" OR "
//                                    //+ "`"+PstReklamedenda.TBL_REKLAMEDENDA+"`.`"+PstReklamedenda.fieldNames[PstReklamedenda.FLD_KODE_SKPD]+"` = "+data.get("KODEESPTPD")+" ";
//                            Vector getDataPrint = new Vector();//PstESPTPD.listAllKetetapan(0, 0, wrDataPrint, "","");
//                            if(getDataPrint.size()>0){
//                                for (int a =0 ; a<=getDataPrint.size()-1;a++){
//                                    HashMap<String,String> dataPrint = (HashMap) getDataPrint.get(a);
//                                    massa = dataPrint.get("MASAPAJAK");
//                                    tahun = dataPrint.get("TAHUNPAJAK");
//                                    npwpd = dataPrint.get("NPWPD");
//                                    kodeEsptpd = dataPrint.get("KODEESPTPD");
//                                    noSptpd = dataPrint.get("NOSPTPD");
//                                }
//                            }else{
                                massa = data.get("MASAPAJAK");
                                tahun = data.get("TAHUNPAJAK");
                                npwpd = data.get("NPWPD");
                                kodeEsptpd = data.get("KODEESPTPD");
                                noSptpd = data.get("NOSPTPD");
//                            }
//                        }else{
//                            massa = data.get("MASAPAJAK");
//                            tahun = data.get("TAHUNPAJAK");
//                            npwpd = data.get("NPWPD");
//                            kodeEsptpd = data.get("KODEESPTPD");
//                            noSptpd = data.get("NOSPTPD");
//                            noSptpd = data.get("NOSPTPD");
//                            typepajak = data.get("TYPEPAJAK");
//                        }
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
                        "            <a role=\"menuitem\" tabindex=\"-1\" class='btn btn btn-success btn-sm' "+btnStlye+">\n" +
                        "                <i class=\"icon icon-print printLaporan\"data-oid='"+noSptpd+"'></i> Cetak "+data.get("TYPELAPORANNAMA")+"</a>\n" +
                        "        </li>\n";
                    //}
//                }else{
//                    button +=  "" +
//                    "        <li>"+
//                    "            <a role=\"menuitem\" tabindex=\"-1\" style=\"cursor:pointer\">\n" +
//                    "                <i class=\"icon icon-print\"></i>Id Ketetapan Tidak Sesuai</a>\n" +
//                    "        </li>\n" ;
//                }
             if(statusReks == AppSetting.JNS_PERMOHONAN_BELUM){
                button +=  "" +
                            "        <li class = 'printPemberitahuan' "+
                            "        data-oid='"+kodeEsptpd+"' >"+
                            "            <a role=\"menuitem\" tabindex=\"-1\" class='btn btn-outline-success' style=\"cursor:pointer;border:none;width:100%\">\n" +
                            "                <i class=\"icon icon-print\"></i> Pemberitahuan</a>\n" +
                            "        </li>\n" ;
                button +=  "" +
                "        <li class = 'printPemberitahuanEmail' "+
                "        data-email='"+data.get("EMAIL")+"'"+
                "        data-oid='"+kodeEsptpd+"' >"+
                "            <a role=\"menuitem\" tabindex=\"-1\" class='btn btn-outline-success' style=\"cursor:pointer;border:none;width:100%\">\n" +
                "                <i class=\"icon icon-print\"></i>Pemberitahuan Email</a>\n" +
                "        </li>\n" ;
            }
            button += "</ul></div>" ;
            
            button += 
                    "<div class=\"dropdown\" style=\"float: left;margin-left: 2px;\">\n" +
                        "<button class=\"btn btn-primary btn-sm dropdown-toggle\" type=\"button\" id=\"menu1\" data-toggle=\"dropdown\" data-masa-pajak=\"\" data-tahun-pajak=\"\" data-npwpd=\"\" data-idbadan=\"\" data-kategori=\"404\" data-approot=\"/dTaxintegration\" data-lampiran=\"1\" role=\"presentation\">\n" +
                            "Action"+
                        "</button>\n"+
                        "<ul class=\"dropdown-menu \" role=\"menu\" aria-labelledby=\"menu1\" style=\"position: absolute;margin-top: -50%;margin-left: -288%;\">\n";
            
            button +=       "<li>";
            if(data.get("TGLTRANSAKSI").equals("")){
            button +=           "<button "+btnStlye+" data-jenis='"+data.get("TYPEPAJAK")+"' type='button' class='btn btn-sm btn-danger btnHapusLaporan' value='"+data.get("KODEESPTPD")+ "' style='margin-left:10px;' >Hapus</button>";
            }
            button +=       "</li>";
            
            button +=       "<li>"+
                                "<button "+btnStlye+" value='"+data.get("REKMAINSKPD")+"' class='btn btn-sm btn-warning btneditpelaporan' id='btneditpelaporan' type='button'>Edit</button>\n"+
                            "</li>\n" ;
            
            button +=       "<li>"+
                                "<button "+btnStlye+" value='"+data.get("REKMAINSKPD")+"' class='btn btn-sm btn-secondary detailTagihan' id='detailTagihan' type='button'>Detail</button>\n"+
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
    
    //table blm bayar 
    public JSONObject listRekBlmBayar(HttpServletRequest request, HttpServletResponse response,String user){
        JSONObject result = new JSONObject();
        String tglawal = FRMQueryString.requestString(request,"schDateFrom");
        String tglakhir = FRMQueryString.requestString(request,"schDateTo");
        String jenisPajak = FRMQueryString.requestString(request,"schJenisPajak");
        String jenisDokumen = FRMQueryString.requestString(request,"schDocType");
        String abtJenis = FRMQueryString.requestString(request,"schAbtJenis");
        int statusRek = FRMQueryString.requestInt(request,"schStatusRek");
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
        String allsearch = FRMQueryString.requestString(request,"multisearch");
        Long jenisRek = FRMQueryString.requestLong(request,FrmReklameSkpdDetail.fieldNames[FrmReklameSkpdDetail.FRM_FIELD_REK_JENIS_ID]);
        
        
        
        String typeSearch = FRMQueryString.requestString(request,"typeSearch");
        
//        String[] cols = {""+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_NPWPD]+"", 
//                        ""+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_ID_ESPTPD]+"",
//                        "`"+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_NOMER_PAJAK]+"`",
//                        "`"+PstReklamepermohonan.TBL_REKLAMEPERMOHONAN+"`.`"+PstReklamepermohonan.fieldNames[PstReklamepermohonan.FLD_JENIS_PERMOHONAN]+"`",
//                        ""+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_LAPORAN]+"",
//                        ""+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NAMA_BADAN]+"", 
//                        "`"+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_DURASI]+"`",
//                        "`"+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_REKLAME_ISI]+"`",
//                        "`"+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_TANGGAL_SELESAI_IJIN]+"`",
//                        "`"+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"`.`"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_TGLTRANSAKSI]+"`",
//                        "Action"};
        
        String[] cols = {""+PstESPTPD.fieldNames[PstESPTPD.FLD_NPWPD]+"", 
                        ""+PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_ID_ESPTPD]+"",
                        "`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_NOMER_PAJAK]+"`",
                        "`"+PstReklamepermohonan.fieldNames[PstReklamepermohonan.FLD_JENIS_PERMOHONAN]+"`",
                        ""+PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_LAPORAN]+"",
                        ""+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NAMA_BADAN]+"", 
                        "`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_DURASI]+"`",
                        "`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_REKLAME_ISI]+"`",
                        "`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_TANGGAL_SELESAI_IJIN]+"`",
                        "`"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_TGLTRANSAKSI]+"`",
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
        this.searchTerm = allsearch;//request.getParameter("sSearch");
        this.colName = colName;
        this.dir = dir;
        this.start = start;
        this.colOrder = col;
        
        
        String whereClause =" 1=1 \n";
        
        if (this.searchTerm == null){
            whereClause +="";
        }else{
            whereClause +=" AND ("+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_NPWPD]+" like '%"+this.searchTerm+"%'";
            whereClause +=" or "+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_ID_ESPTPD]+" like '%"+this.searchTerm+"%'";
            whereClause +=" or "+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_NOMER_PAJAK]+" like '%"+this.searchTerm+"%'";
            whereClause +=" or "+PstReklamepermohonan.TBL_REKLAMEPERMOHONAN+"."+PstReklamepermohonan.fieldNames[PstReklamepermohonan.FLD_JENIS_PERMOHONAN]+" like '%"+this.searchTerm+"%'";
            whereClause +=" or "+PstJenisKetetapan.TBL_JENIS_KETETAPAN+"."+PstJenisKetetapan.fieldNames[PstJenisKetetapan.FLD_JENIS_KETETAPAN_NAME]+" like '%"+this.searchTerm+"%'";
            whereClause +=" or "+PstNamaBadan.TBL_NAMABADAN+"."+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NAMA_BADAN]+" like '%"+this.searchTerm+"%'";
            whereClause +=" or "+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_REKLAME_ISI]+" like '%"+this.searchTerm+"%'";
            whereClause +=" or "+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_TANGGAL_SELESAI_IJIN]+" like '%"+this.searchTerm+"%'";
            whereClause += ")\n";
        }
        
        if(!tglawal.equals("0") && !tglakhir.equals("0") && typeSearch.equals("1")){
            if(statusRek == AppSetting.JNS_PERMOHONAN_BELUM){
                whereClause += " AND`"+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_TANGGAL_SELESAI_IJIN]+"` BETWEEN '"+tglawal+"' AND '"+tglakhir+" 23:59:59' \n";
            }else{
                if(statusTagihan.equals("1")){
                    whereClause += " AND`"+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_REG_DATE]+"` BETWEEN '"+tglawal+"' AND '"+tglakhir+" 23:59:59' \n";
//                    whereClause += " And view_e_sptpd.`TGL_INPUT` BETWEEN '"+tglawal+"' AND '"+tglakhir+" 23:59:59' \n"; 
                }else if(statusTagihan.equals("2")){
                    whereClause += " And `"+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"`.`"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_TGLTRANSAKSI]+"` BETWEEN '"+tglawal+"' AND '"+tglakhir+" 23:59:59' \n"; 
                }else{
                    whereClause += " And view_e_sptpd.`TGL_INPUT` BETWEEN '"+tglawal+"' AND '"+tglakhir+" 23:59:59' \n"; 
                }
            }
        }
       
        String WeCategory = " "+whereClause;
        if(jenisPajak != ""){
           WeCategory +=" And "+PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_PAJAK]+"="+jenisPajak+"\n";
        }if(jenisDokumen != ""){
            WeCategory +=" And "+PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_LAPORAN]+"="+jenisDokumen+"\n";
        }if(abtJenis != "") {
           WeCategory += " And "+PstNamaBadan.fieldNames[PstNamaBadan.FLD_ABT_JENIS_ID]+"="+abtJenis+"\n";
        }if(statusRek != 0 && statusRek == AppSetting.JNS_PERMOHONAN_TURUN){//&& jenisPajak.equals(""+AppSetting.TYPE_REPORT_REKLAME)) {
           WeCategory += " AND "+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_STATUS]+"="+statusRek+"\n";
        }else if(statusRek != 0){// && jenisPajak.equals(""+AppSetting.TYPE_REPORT_REKLAME)){
            if(statusRek == AppSetting.JNS_PERMOHONAN_BELUM){
                WeCategory  += " AND "+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_SKPD_MAIN_ID]+" "
                            + "NOT IN (SELECT rekchild."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_ID_SKPD_PARENT]+" \n"
                            + "FROM "+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+" rekchild \n"
                            + "WHERE rekchild."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_NOMER_PAJAK]+" = "
                            + ""+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_NOMER_PAJAK]+")\n";
                WeCategory  += " AND "+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_STATUS]+" != "+AppSetting.JNS_PERMOHONAN_TURUN+"\n";
            }else{
                WeCategory += " And "+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_JENIS_PERMOHONAN]+"="+statusRek+"\n";
                WeCategory += " AND "+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_STATUS]+"!=3\n";
            }
        }else{
            WeCategory += " AND "+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_STATUS]+"!=3\n";
        }
        //jenis usaha
        if(jenisUsaha != ""){
            WeCategory += " And "+PstNamaBadan.fieldNames[PstNamaBadan.FLD_KODE_JENIS_USAHA]+"="+jenisUsaha+"\n";
        }
        //per bulan
        if(blnBulan != "" && blnTahun != "" && typeSearch.equals("2")){
            if(statusRek == AppSetting.JNS_PERMOHONAN_BELUM){
                    WeCategory += " And (MONTH(`"+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_TANGGAL_SELESAI_IJIN]+"`) = '"+blnBulan+"'";
                    WeCategory += " And YEAR(`"+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_TANGGAL_SELESAI_IJIN]+"`)='"+blnTahun+"')\n";
            }else{
                if(statusTagihan.equals("1")){
                    WeCategory += " And (MONTH(`"+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_REG_DATE]+"`) = '"+blnBulan+"'";
                    WeCategory += " And YEAR(`"+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_REG_DATE]+"`)='"+blnTahun+"')\n";

//                    WeCategory += " And (MONTH(`"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_TGL_INPUT]+"`) = '"+blnBulan+"'";
//                    WeCategory += " And YEAR(`"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_TGL_INPUT]+"`)='"+blnTahun+"')\n";
                }else if(statusTagihan.equals("2")){
                    WeCategory += " And (MONTH(`"+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"`.`"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_TGLTRANSAKSI]+"`) = '"+blnBulan+"'";
                    WeCategory += " And YEAR(`"+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"`.`"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_TGLTRANSAKSI]+"`)='"+blnTahun+"')\n";
                }else{
                    WeCategory += " And (MONTH(`"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_TGL_INPUT]+"`) = '"+blnBulan+"'";
                    WeCategory += " And YEAR(`"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_TGL_INPUT]+"`)='"+blnTahun+"')\n";
                }
            }
        }
        //pertahun
        if(tahun != "" && typeSearch.equals("3")){
            if(statusRek == AppSetting.JNS_PERMOHONAN_BELUM){
                WeCategory += " And YEAR(`"+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_TANGGAL_SELESAI_IJIN]+"`)='"+tahun+"'\n";
            }else{
                if(statusTagihan.equals("1")){
                    WeCategory += " And YEAR(`"+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_REG_DATE]+"`)='"+tahun+"'\n";
//                    WeCategory += " And "+PstESPTPD.fieldNames[PstESPTPD.FLD_TAHUN_PAJAK]+"="+tahun+"\n";
                }else if(statusTagihan.equals("2")){
                    WeCategory += " And YEAR(`"+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"`.`"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_TGLTRANSAKSI]+"`)='"+tahun+"'\n";
                }else{
                    WeCategory += " And "+PstESPTPD.fieldNames[PstESPTPD.FLD_TAHUN_PAJAK]+"="+tahun+"\n";
                }
            }
        }
        //mencari hanya reklame
        WeCategory += " And "+PstNamaBadan.fieldNames[PstNamaBadan.FLD_KODE_JENIS_WP]+"="+AppSetting.TYPE_REPORT_REKLAME+"\n";
        WeCategory += " And "+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_PAJAK]+"="+AppSetting.TYPE_REPORT_REKLAME+"\n";
        //mencari berdasarkan status tagihan blm bayar /sedah bayar
//        if(statusTagihan.equals("2")){
//            WeCategory  += " AND `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_ID_ESPTPD]+"` "
//                        + "IN ( SELECT `"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_NOID]+"` "
//                        + "FROM `"+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"`)\n";
//        }else if(statusTagihan.equals("1")){
//            WeCategory  += " AND `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_ID_ESPTPD]+"` "
//                        + "NOT IN ( SELECT `"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_NOID]+"` "
//                        + "FROM `"+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"`)\n";
//        }
        //mencari berdasrkan no pajak
        if(!noPajak.equals("")){
            WeCategory += " AND "+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_NOMER_PAJAK]+"="+noPajak+"\n";
        }
        //mencari kecamatan
        if(!kecamatan.equals("") && !kecamatan.equals("0")){
            WeCategory += " AND rekdetail."+PstReklameSkpdDetail.fieldNames[PstReklameSkpdDetail.FLD_ID_KEC]+"="+kecamatan+"\n";
        }
        //mencari kecamatan 
        if(!kelurahan.equals("") && !kelurahan.equals("0")){
            WeCategory += " AND rekdetail."+PstReklameSkpdDetail.fieldNames[PstReklameSkpdDetail.FLD_ID_KEL]+"="+kelurahan+"\n";
        }
        //kategori rek
        if(kategoriRek != 0){
            WeCategory += " AND "+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_ID_KATEGORI]+"="+kategoriRek+"\n";
        }
        //jenis reklame 
        if(kategoriRek != 0 && jenisRek != 0){
            WeCategory += " AND rekdetail."+PstReklameSkpdDetail.fieldNames[PstReklameSkpdDetail.FLD_REK_JENIS_ID]+"="+jenisRek+"\n";
        }
        String wrJthTempo = typeSearch+","+jthBulan+","+jthTahun;
      
        int total = -1;
        Vector listAlltagihan = PstESPTPD.listTagihanRekBlmBayar(0, 0, WeCategory, "",wrJthTempo);
        total = listAlltagihan.size();
        try {
             result = getRekBlmBayar(total, request,WeCategory);
        } catch(Exception ex){
            System.out.println(ex);
        }
       
        return result;
    }
    public JSONObject getRekBlmBayar(int total, HttpServletRequest request,String whereClause) throws JSONException{
        int totalAfterFilter = total;
        JSONObject result = new JSONObject();
        JSONArray array = new JSONArray();
        String order = "";
        String kategori = FRMQueryString.requestString(request,"schDocType");
        String jthBulan = FRMQueryString.requestString(request,"schJthBulan");
        String jthTahun = FRMQueryString.requestString(request,"schJthTahun");
        String typeSearch = FRMQueryString.requestString(request,"typeSearch");
        
        if (this.colOrder>=0){
            order += ""+colName+" "+dir+"";
        }
        
        String btnStlye = "style=\"width: 90%;margin: 0 0 5px 6px;\"";
        
        String wrJthTempo = typeSearch+","+jthBulan+","+jthTahun;
        
        Vector listAlltagihan = PstESPTPD.listTagihanRekBlmBayar(start, amount, whereClause, order, wrJthTempo);
        
        for (int i =0 ; i<=listAlltagihan.size()-1;i++){
            HashMap<String,String> data = (HashMap) listAlltagihan.get(i);
            JSONArray ja = new JSONArray();
            String nomerWpRek = "";
            String statusRek = "";
            
            ja.put("<font>"+data.get("NPWPD")+""+nomerWpRek+"</font>");
            ja.put(data.get("KODEESPTPD"));
            ja.put(data.get("NOMERPAJAK"));
            if(data.get("TYPEPAJAK").equals(""+AppSetting.TYPE_REPORT_REKLAME) && data.get("STATUSREK").equals("3")){
                statusRek = "Turun";
            }else if(data.get("TYPEPAJAK").equals(""+AppSetting.TYPE_REPORT_REKLAME)){
                statusRek = ""+data.get("JNSPERMOHONANREK")+"";
            }
            ja.put(""+statusRek);
            ja.put(data.get("TYPELAPORANNAMA"));
            ja.put(data.get("NAMABADAN"));
            ja.put(data.get("DURASIREK")+" "+data.get("NMPERIODE"));
            ja.put(data.get("REKISI"));
            ja.put(data.get("AKHIR_IJIN"));
            ja.put(data.get("TGLTRANSAKSI"));
            
            kategori = (kategori == "" || kategori == null ? kategori : "0");String button = "";
            if(data.get("TYPEPAJAK").equals("1") && data.get("TYPELAPORAN").equals("1") && data.get("TGLTERIMA").equals(null)){
                button += "<button style=\"margin-left: 0px;margin-top:5px\" type=\"button\" value='"+data.get("KODEESPTPD")+"' class=\"btn btn-success pull-left btnAddtglTerima\" id=\"btnAddtglTerima\">Atur</button>";
            }
            button += "<div class=\"dropdown print\" id='print' style=\"float: left\">\n" +
            "<button class=\"btn btn-success btn-sm dropdown-toggle\" type=\"button\" id=\"menu1\" data-toggle=\"dropdown\" data-masa-pajak=\"\" data-tahun-pajak=\"\" data-npwpd=\"\" data-idbadan=\"\" data-kategori=\"404\" data-approot=\"/dTaxintegration\" data-lampiran=\"1\" role=\"presentation\">\n" +
            "Print"+
            "</button>\n"
            + "<ul class=\"dropdown-menu \" role=\"menu\" aria-labelledby=\"menu1\" style=\"position: absolute;margin-top: -50%;margin-left: -288%;\">\n";  
                //Vector getKetetapan = PstViewJenisKetetapan.listKetetapan(0, 0, PstViewJenisKetetapan.fieldNames[PstViewJenisKetetapan.FLD_JENIS_KETETAPAN_ID]+"="+data.get("TYPELAPORAN"), "");
                
                String massa = "";
                String tahun = "";
                String npwpd = "";
                String kodeEsptpd ="";
                String noSptpd = "";
                String typepajak = "0";
                //if (getKetetapan.size()>0) {
                    //for (int k = 0; k <=getKetetapan.size()-1; k++) {
//                        ViewJenisKetetapan enJenisKetetapan = (ViewJenisKetetapan) getKetetapan.get(k);
//                        if(data.get("TYPEPAJAK").equals(""+AppSetting.TYPE_REPORT_REKLAME)){
//                            String wrDataPrint = "`"+PstReklame_jbb.TBL_REKLAME_JBB+"`.`"+PstReklame_jbb.fieldNames[PstReklame_jbb.FLD_KODE_SKPD]+"` = "+data.get("KODEESPTPD")+" OR "
//                                    + "`"+PstReklamedenda.TBL_REKLAMEDENDA+"`.`"+PstReklamedenda.fieldNames[PstReklamedenda.FLD_KODE_SKPD]+"` = "+data.get("KODEESPTPD")+" ";
//                            Vector getDataPrint = PstESPTPD.listAllKetetapan(0, 0, wrDataPrint, "","");
//                            if(getDataPrint.size()>0){
//                                for (int a =0 ; a<=getDataPrint.size()-1;a++){
//                                    HashMap<String,String> dataPrint = (HashMap) getDataPrint.get(a);
//                                    massa = dataPrint.get("MASAPAJAK");
//                                    tahun = dataPrint.get("TAHUNPAJAK");
//                                    npwpd = dataPrint.get("NPWPD");
//                                    kodeEsptpd = dataPrint.get("KODEESPTPD");
//                                    noSptpd = dataPrint.get("NOSPTPD");
//                                }
//                            }else{
                                massa = data.get("MASAPAJAK");
                                tahun = data.get("TAHUNPAJAK");
                                npwpd = data.get("NPWPD");
                                kodeEsptpd = data.get("KODEESPTPD");
                                noSptpd = data.get("NOSPTPD");
//                            }
//                        }else{
//                            massa = data.get("MASAPAJAK");
//                            tahun = data.get("TAHUNPAJAK");
//                            npwpd = data.get("NPWPD");
//                            kodeEsptpd = data.get("KODEESPTPD");
//                            noSptpd = data.get("NOSPTPD");
//                            noSptpd = data.get("NOSPTPD");
//                            typepajak = data.get("TYPEPAJAK");
//                        }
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
                        "            <a role=\"menuitem\" tabindex=\"-1\" class='btn btn btn-success btn-sm' "+btnStlye+">\n" +
                        "                <i class=\"icon icon-print printLaporan\"data-oid='"+noSptpd+"'></i> Cetak "+data.get("TYPELAPORANNAMA")+"</a>\n" +
                        "        </li>\n";
                    //}
//                }else{
//                    button +=  "" +
//                    "        <li>"+
//                    "            <a role=\"menuitem\" tabindex=\"-1\" style=\"cursor:pointer\">\n" +
//                    "                <i class=\"icon icon-print\"></i>Id Ketetapan Tidak Sesuai</a>\n" +
//                    "        </li>\n" ;
//                }
//            if(data.get("TGLTRANSAKSI").equals("")){
//                button +=  "" +
//                "        <li class = 'printPemberitahuan' "+
//                "        data-oid='"+kodeEsptpd+"' >"+
//                "            <a role=\"menuitem\" tabindex=\"-1\" class='btn btn-outline-success' style=\"cursor:pointer;border:none;width:100%\">\n" +
//                "                <i class=\"icon icon-print\"></i> Pemberitahuan</a>\n" +
//                "        </li>\n" ;
//                button +=  "" +
//                "        <li class = 'printPemberitahuanEmail' "+
//                "        data-email='"+data.get("EMAIL")+"'"+
//                "        data-oid='"+kodeEsptpd+"' >"+
//                "            <a role=\"menuitem\" tabindex=\"-1\" class='btn btn-outline-success' style=\"cursor:pointer;border:none;width:100%\">\n" +
//                "                <i class=\"icon icon-print\"></i>Pemberitahuan Email</a>\n" +
//                "        </li>\n" ;
//            }
            button += "</ul></div>" ;
            
            button += 
                    "<div class=\"dropdown\" style=\"float: left;margin-left: 2px;\">\n" +
                        "<button class=\"btn "+(data.get("STATUSREK").equals("3") ? "btn-primary" : "btn-danger")+" btn-sm dropdown-toggle\" type=\"button\" id=\"menu1\" data-toggle=\"dropdown\" data-masa-pajak=\"\" data-tahun-pajak=\"\" data-npwpd=\"\" data-idbadan=\"\" data-kategori=\"404\" data-approot=\"/dTaxintegration\" data-lampiran=\"1\" role=\"presentation\">\n" +
                            "Action"+
                        "</button>\n"+
                        "<ul class=\"dropdown-menu \" role=\"menu\" aria-labelledby=\"menu1\" style=\"position: absolute;margin-top: -50%;margin-left: -288%;\">\n";
            
            button +=       "<li>";
            if(data.get("TGLTRANSAKSI").equals("")){
            button +=           "<button "+btnStlye+" data-jenis='"+data.get("TYPEPAJAK")+"' type='button' class='btn btn-sm btn-danger btnHapusLaporan' value='"+data.get("KODEESPTPD")+ "' style='margin-left:10px;' >Hapus</button>";
            }
            button +=       "</li>";
            
            button +=       "<li>"+
                                "<button "+btnStlye+" value='"+data.get("REKMAINSKPD")+"' class='btn btn-sm btn-warning btneditpelaporan' id='btneditpelaporan' type='button'>Edit</button>\n"+
                            "</li>\n" ;
            
            button +=       "<li>"+
                                "<button "+btnStlye+" style='margin-left: 10px;' value='"+data.get("REKMAINSKPD")+"' class='btn btn-sm "+(data.get("STATUSREK").equals("3") ? "btn-secondary" : "btn-danger")+" detailTagihan' id='detailTagihan' type='button'>Detail</button>\n"+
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
    
    //table all ketetapan 
    public JSONObject listRekSdhBayar(HttpServletRequest request, HttpServletResponse response,String user){
        JSONObject result = new JSONObject();
        String tglawal = FRMQueryString.requestString(request,"schDateFrom");
        String tglakhir = FRMQueryString.requestString(request,"schDateTo");
        String jenisPajak = FRMQueryString.requestString(request,"schJenisPajak");
        String jenisDokumen = FRMQueryString.requestString(request,"schDocType");
        String abtJenis = FRMQueryString.requestString(request,"schAbtJenis");
        int statusRek = FRMQueryString.requestInt(request,"schStatusRek");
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
        String allsearch = FRMQueryString.requestString(request,"multisearch");
        Long jenisRek = FRMQueryString.requestLong(request,FrmReklameSkpdDetail.fieldNames[FrmReklameSkpdDetail.FRM_FIELD_REK_JENIS_ID]);
        
        
        
        String typeSearch = FRMQueryString.requestString(request,"typeSearch");
        
//        String[] cols = {""+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_NPWPD]+"", 
//                        ""+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_ID_ESPTPD]+"",
//                        "`"+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_NOMER_PAJAK]+"`",
//                        "`"+PstReklamepermohonan.TBL_REKLAMEPERMOHONAN+"`.`"+PstReklamepermohonan.fieldNames[PstReklamepermohonan.FLD_JENIS_PERMOHONAN]+"`",
//                        ""+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_LAPORAN]+"",
//                        ""+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NAMA_BADAN]+"", 
//                        "`"+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_DURASI]+"`",
//                        "`"+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_TANGGAL_MULAI_IJIN]+"`",
//                        "`"+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_TANGGAL_SELESAI_IJIN]+"`",
//                        "`"+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"`.`"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_TGLTRANSAKSI]+"`",
//                        "Action"};
        
        String[] cols = {""+PstESPTPD.fieldNames[PstESPTPD.FLD_NPWPD]+"", 
                        ""+PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_ID_ESPTPD]+"",
                        "`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_NOMER_PAJAK]+"`",
                        "`"+PstReklamepermohonan.fieldNames[PstReklamepermohonan.FLD_JENIS_PERMOHONAN]+"`",
                        ""+PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_LAPORAN]+"",
                        ""+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NAMA_BADAN]+"", 
                        "`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_DURASI]+"`",
                        "`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_TANGGAL_MULAI_IJIN]+"`",
                        "`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_TANGGAL_SELESAI_IJIN]+"`",
                        "`"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_TGLTRANSAKSI]+"`",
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
        this.searchTerm = allsearch;//request.getParameter("sSearch");
        this.colName = colName;
        this.dir = dir;
        this.start = start;
        this.colOrder = col;
        
        
        String whereClause =" 1=1 \n";
        
        if (this.searchTerm == null){
            whereClause +="";
        }else{
            whereClause +=" AND ("+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_NPWPD]+" like '%"+this.searchTerm+"%'";
            whereClause +=" or "+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_ID_ESPTPD]+" like '%"+this.searchTerm+"%'";
            whereClause +=" or "+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_NOMER_PAJAK]+" like '%"+this.searchTerm+"%'";
            whereClause +=" or "+PstReklamepermohonan.TBL_REKLAMEPERMOHONAN+"."+PstReklamepermohonan.fieldNames[PstReklamepermohonan.FLD_JENIS_PERMOHONAN]+" like '%"+this.searchTerm+"%'";
            whereClause +=" or "+PstJenisKetetapan.TBL_JENIS_KETETAPAN+"."+PstJenisKetetapan.fieldNames[PstJenisKetetapan.FLD_JENIS_KETETAPAN_NAME]+" like '%"+this.searchTerm+"%'";
            whereClause +=" or "+PstNamaBadan.TBL_NAMABADAN+"."+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NAMA_BADAN]+" like '%"+this.searchTerm+"%'";
            whereClause +=" or "+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_REKLAME_ISI]+" like '%"+this.searchTerm+"%'";
            whereClause +=" or "+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_TANGGAL_SELESAI_IJIN]+" like '%"+this.searchTerm+"%'";
            whereClause += ")\n";
        }
        
        if(!tglawal.equals("0") && !tglakhir.equals("0") && typeSearch.equals("1")){
            if(statusRek == AppSetting.JNS_PERMOHONAN_BELUM){
                whereClause += " AND`"+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_TANGGAL_SELESAI_IJIN]+"` BETWEEN '"+tglawal+"' AND '"+tglakhir+" 23:59:59' \n";
            }else{
                if(statusTagihan.equals("1")){
                    whereClause += " AND`"+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_TANGGAL_SELESAI_IJIN]+"` BETWEEN '"+tglawal+"' AND '"+tglakhir+" 23:59:59' \n";
                }else if(statusTagihan.equals("2")){
                    whereClause += " And `"+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"`.`"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_TGLTRANSAKSI]+"` BETWEEN '"+tglawal+"' AND '"+tglakhir+" 23:59:59' \n"; 
                }else{
                    whereClause += " And view_e_sptpd.`TGL_INPUT` BETWEEN '"+tglawal+"' AND '"+tglakhir+" 23:59:59' \n"; 
                }
            }
        }
       
        String WeCategory = " "+whereClause;
        if(jenisPajak != ""){
           WeCategory +=" And "+PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_PAJAK]+"="+jenisPajak+"\n";
        }if(jenisDokumen != ""){
            WeCategory +=" And "+PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_LAPORAN]+"="+jenisDokumen+"\n";
        }if(abtJenis != "") {
           WeCategory += " And "+PstNamaBadan.fieldNames[PstNamaBadan.FLD_ABT_JENIS_ID]+"="+abtJenis+"\n";
        }if(statusRek != 0 && statusRek == AppSetting.JNS_PERMOHONAN_TURUN){//&& jenisPajak.equals(""+AppSetting.TYPE_REPORT_REKLAME)) {
           WeCategory += " AND "+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_STATUS]+"="+statusRek+"\n";
        }else if(statusRek != 0){// && jenisPajak.equals(""+AppSetting.TYPE_REPORT_REKLAME)){
            if(statusRek == AppSetting.JNS_PERMOHONAN_BELUM){
                WeCategory  += " AND "+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_SKPD_MAIN_ID]+" "
                            + "NOT IN (SELECT rekchild."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_ID_SKPD_PARENT]+" \n"
                            + "FROM "+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+" rekchild \n"
                            + "WHERE rekchild."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_NOMER_PAJAK]+" = "
                            + ""+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_NOMER_PAJAK]+")\n";
                WeCategory  += " AND "+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_STATUS]+" != "+AppSetting.JNS_PERMOHONAN_TURUN+"\n";
            }else{
                WeCategory += " And "+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_JENIS_PERMOHONAN]+"="+statusRek+"\n";
                WeCategory += " AND "+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_STATUS]+"!=3\n";
            }
        }
        //jenis usaha
        if(jenisUsaha != ""){
            WeCategory += " And "+PstNamaBadan.fieldNames[PstNamaBadan.FLD_KODE_JENIS_USAHA]+"="+jenisUsaha+"\n";
        }
        //per bulan
        if(blnBulan != "" && blnTahun != "" && typeSearch.equals("2")){
            if(statusRek == AppSetting.JNS_PERMOHONAN_BELUM){
                    WeCategory += " And (MONTH(`"+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_TANGGAL_SELESAI_IJIN]+"`) = '"+blnBulan+"'";
                    WeCategory += " And YEAR(`"+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_TANGGAL_SELESAI_IJIN]+"`)='"+blnTahun+"')\n";
            }else{
                if(statusTagihan.equals("1")){
                    WeCategory += " And (MONTH(`"+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_TANGGAL_SELESAI_IJIN]+"`) = '"+blnBulan+"'";
                    WeCategory += " And YEAR(`"+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_TANGGAL_SELESAI_IJIN]+"`)='"+blnTahun+"')\n";
                }else if(statusTagihan.equals("2")){
                    WeCategory += " And (MONTH(`"+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"`.`"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_TGLTRANSAKSI]+"`) = '"+blnBulan+"'";
                    WeCategory += " And YEAR(`"+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"`.`"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_TGLTRANSAKSI]+"`)='"+blnTahun+"')\n";
                }else{
                    WeCategory += " And (MONTH(`"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_TGL_INPUT]+"`) = '"+blnBulan+"'";
                    WeCategory += " And YEAR(`"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_TGL_INPUT]+"`)='"+blnTahun+"')\n";
                }
            }
        }
        //pertahun
        if(tahun != "" && typeSearch.equals("3")){
            if(statusRek == AppSetting.JNS_PERMOHONAN_BELUM){
                    WeCategory += " And YEAR(`"+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_TANGGAL_SELESAI_IJIN]+"`)='"+tahun+"'\n";
            }else{
                if(statusTagihan.equals("1")){
                    WeCategory += " And YEAR(`"+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_TANGGAL_SELESAI_IJIN]+"`)='"+tahun+"'\n";
                }else if(statusTagihan.equals("2")){
                    WeCategory += " And YEAR(`"+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"`.`"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_TGLTRANSAKSI]+"`)='"+tahun+"'\n";
                }else{
                    WeCategory += " And "+PstESPTPD.fieldNames[PstESPTPD.FLD_TAHUN_PAJAK]+"="+tahun+"\n";
                }
            }
        }
        //mencari hanya reklame
        WeCategory += " And "+PstNamaBadan.fieldNames[PstNamaBadan.FLD_KODE_JENIS_WP]+"="+AppSetting.TYPE_REPORT_REKLAME+"\n";
        WeCategory += " And "+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_PAJAK]+"="+AppSetting.TYPE_REPORT_REKLAME+"\n";
        //mencari berdasarkan status tagihan blm bayar /sedah bayar
//        if(statusTagihan.equals("2")){
//            WeCategory  += " AND `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_ID_ESPTPD]+"` "
//                        + "IN ( SELECT `"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_NOID]+"` "
//                        + "FROM `"+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"`)\n";
//        }else if(statusTagihan.equals("1")){
//            WeCategory  += " AND `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_ID_ESPTPD]+"` "
//                        + "NOT IN ( SELECT `"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_NOID]+"` "
//                        + "FROM `"+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"`)\n";
//        }
        
        //mencari berdasrkan no pajak
        if(!noPajak.equals("")){
            WeCategory += " AND "+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_NOMER_PAJAK]+"="+noPajak+"\n";
        }
        //mencari kecamatan
        if(!kecamatan.equals("") && !kecamatan.equals("0")){
            WeCategory += " AND rekdetail."+PstReklameSkpdDetail.fieldNames[PstReklameSkpdDetail.FLD_ID_KEC]+"="+kecamatan+"\n";
        }
        //mencari kecamatan
        if(!kelurahan.equals("") && !kelurahan.equals("0")){
            WeCategory += " AND rekdetail."+PstReklameSkpdDetail.fieldNames[PstReklameSkpdDetail.FLD_ID_KEL]+"="+kelurahan+"\n";
        }
        //kategori rek
        if(kategoriRek != 0){
            WeCategory += " AND "+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_ID_KATEGORI]+"="+kategoriRek+"\n";
        }
        //jenis reklame 
        if(kategoriRek != 0 && jenisRek != 0){
            WeCategory += " AND rekdetail."+PstReklameSkpdDetail.fieldNames[PstReklameSkpdDetail.FLD_REK_JENIS_ID]+"="+jenisRek+"\n";
        }
        
        String wrJthTempo = typeSearch+","+jthBulan+","+jthTahun;
      
        int total = -1;
        Vector listAlltagihan = PstESPTPD.listTghRekSdhBayar(0, 0, WeCategory, "",wrJthTempo);
        total = listAlltagihan.size();
        try {
             result = getRekSdhBayar(total, request,WeCategory);
        } catch(Exception ex){
            System.out.println(ex);
        }
       
        return result;
    }
    public JSONObject getRekSdhBayar(int total, HttpServletRequest request,String whereClause) throws JSONException{
        int totalAfterFilter = total;
        JSONObject result = new JSONObject();
        JSONArray array = new JSONArray();
        String order = "";
        String kategori = FRMQueryString.requestString(request,"schDocType");
        String jthBulan = FRMQueryString.requestString(request,"schJthBulan");
        String jthTahun = FRMQueryString.requestString(request,"schJthTahun");
        String typeSearch = FRMQueryString.requestString(request,"typeSearch");
        int statusReks = FRMQueryString.requestInt(request,"schStatusRek");
        
        if (this.colOrder>=0){
            order += ""+colName+" "+dir+"";
        }
        
        String btnStlye = "style=\"width: 90%;margin: 0 0 5px 6px;\"";
        
        String wrJthTempo = typeSearch+","+jthBulan+","+jthTahun;
        
        Vector listAlltagihan = PstESPTPD.listTghRekSdhBayar(start, amount, whereClause, order, wrJthTempo);
        
        for (int i =0 ; i<=listAlltagihan.size()-1;i++){
            HashMap<String,String> data = (HashMap) listAlltagihan.get(i);
            JSONArray ja = new JSONArray();
            String nomerWpRek = "";
            String statusRek = "";
            
            ja.put("<font>"+data.get("NPWPD")+""+nomerWpRek+"</font>");
            ja.put(data.get("KODEESPTPD"));
            ja.put(data.get("NOMERPAJAK"));
            if(data.get("TYPEPAJAK").equals(""+AppSetting.TYPE_REPORT_REKLAME) && data.get("STATUSREK").equals("3")){
                statusRek = "Turun";
            }else if(data.get("TYPEPAJAK").equals(""+AppSetting.TYPE_REPORT_REKLAME)){
                statusRek = ""+data.get("JNSPERMOHONANREK")+"";
            }
            if(statusReks == AppSetting.JNS_PERMOHONAN_BELUM){
                statusRek +="(Belum)";
            }
            ja.put(""+statusRek);
            ja.put(data.get("TYPELAPORANNAMA"));
            ja.put(data.get("NAMABADAN"));
            ja.put(data.get("DURASIREK")+" "+data.get("NMPERIODE"));
            ja.put(data.get("REKISI"));
            ja.put(data.get("AKHIR_IJIN"));
            ja.put(data.get("TGLTRANSAKSI"));
            
            kategori = (kategori == "" || kategori == null ? kategori : "0");String button = "";
            if(data.get("TYPEPAJAK").equals("1") && data.get("TYPELAPORAN").equals("1") && data.get("TGLTERIMA").equals(null)){
                button += "<button style=\"margin-left: 0px;margin-top:5px\" type=\"button\" value='"+data.get("KODEESPTPD")+"' class=\"btn btn-success pull-left btnAddtglTerima\" id=\"btnAddtglTerima\">Atur</button>";
            }
            button += "<div class=\"dropdown print\" id='print' style=\"float: left\">\n" +
            "<button class=\"btn btn-success btn-sm dropdown-toggle\" type=\"button\" id=\"menu1\" data-toggle=\"dropdown\" data-masa-pajak=\"\" data-tahun-pajak=\"\" data-npwpd=\"\" data-idbadan=\"\" data-kategori=\"404\" data-approot=\"/dTaxintegration\" data-lampiran=\"1\" role=\"presentation\">\n" +
            "Print"+
            "</button>\n"
            + "<ul class=\"dropdown-menu \" role=\"menu\" aria-labelledby=\"menu1\" style=\"position: absolute;margin-top: -50%;margin-left: -288%;\">\n";  
                //Vector getKetetapan = PstViewJenisKetetapan.listKetetapan(0, 0, PstViewJenisKetetapan.fieldNames[PstViewJenisKetetapan.FLD_JENIS_KETETAPAN_ID]+"="+data.get("TYPELAPORAN"), "");
                
                String massa = "";
                String tahun = "";
                String npwpd = "";
                String kodeEsptpd ="";
                String noSptpd = "";
                String typepajak = "0";
                //if (getKetetapan.size()>0) {
                    //for (int k = 0; k <=getKetetapan.size()-1; k++) {
//                        ViewJenisKetetapan enJenisKetetapan = (ViewJenisKetetapan) getKetetapan.get(k);
//                        if(data.get("TYPEPAJAK").equals(""+AppSetting.TYPE_REPORT_REKLAME)){
//                            String wrDataPrint = "`"+PstReklame_jbb.TBL_REKLAME_JBB+"`.`"+PstReklame_jbb.fieldNames[PstReklame_jbb.FLD_KODE_SKPD]+"` = "+data.get("KODEESPTPD")+" OR "
//                                    + "`"+PstReklamedenda.TBL_REKLAMEDENDA+"`.`"+PstReklamedenda.fieldNames[PstReklamedenda.FLD_KODE_SKPD]+"` = "+data.get("KODEESPTPD")+" ";
//                            Vector getDataPrint = PstESPTPD.listAllKetetapan(0, 0, wrDataPrint, "","");
//                            if(getDataPrint.size()>0){
//                                for (int a =0 ; a<=getDataPrint.size()-1;a++){
//                                    HashMap<String,String> dataPrint = (HashMap) getDataPrint.get(a);
//                                    massa = dataPrint.get("MASAPAJAK");
//                                    tahun = dataPrint.get("TAHUNPAJAK");
//                                    npwpd = dataPrint.get("NPWPD");
//                                    kodeEsptpd = dataPrint.get("KODEESPTPD");
//                                    noSptpd = dataPrint.get("NOSPTPD");
//                                }
//                            }else{
                                massa = data.get("MASAPAJAK");
                                tahun = data.get("TAHUNPAJAK");
                                npwpd = data.get("NPWPD");
                                kodeEsptpd = data.get("KODEESPTPD");
                                noSptpd = data.get("NOSPTPD");
                            //}
//                        }else{
//                            massa = data.get("MASAPAJAK");
//                            tahun = data.get("TAHUNPAJAK");
//                            npwpd = data.get("NPWPD");
//                            kodeEsptpd = data.get("KODEESPTPD");
//                            noSptpd = data.get("NOSPTPD");
//                            noSptpd = data.get("NOSPTPD");
//                            typepajak = data.get("TYPEPAJAK");
//                        }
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
                        "            <a role=\"menuitem\" tabindex=\"-1\" class='btn btn-success btn-sm' "+btnStlye+">\n" +
                        "                <i class=\"icon icon-print printLaporan\"data-oid='"+noSptpd+"'></i> Cetak "+data.get("TYPELAPORANNAMA")+"</a>\n" +
                        "        </li>\n";
                   // }
//                }else{
//                    button +=  "" +
//                    "        <li>"+
//                    "            <a role=\"menuitem\" tabindex=\"-1\" style=\"cursor:pointer\">\n" +
//                    "                <i class=\"icon icon-print\"></i>Id Ketetapan Tidak Sesuai</a>\n" +
//                    "        </li>\n" ;
//                }
            if(statusReks == AppSetting.JNS_PERMOHONAN_BELUM){
//                button +=  "" +
//                            "        <li class = 'printPemberitahuan' "+
//                            "        data-oid='"+kodeEsptpd+"' >"+
//                            "            <a role=\"menuitem\" tabindex=\"-1\" class='btn btn-outline-success' style=\"cursor:pointer;border:none;width:100%\">\n" +
//                            "                <i class=\"icon icon-print\"></i> Pemberitahuan</a>\n" +
//                            "        </li>\n" ;
//                button +=  "" +
//                "        <li class = 'printPemberitahuanEmail' "+
//                "        data-email='"+data.get("EMAIL")+"'"+
//                "        data-oid='"+kodeEsptpd+"' >"+
//                "            <a role=\"menuitem\" tabindex=\"-1\" class='btn btn-outline-success' style=\"cursor:pointer;border:none;width:100%\">\n" +
//                "                <i class=\"icon icon-print\"></i>Pemberitahuan Email</a>\n" +
//                "        </li>\n" ;
            }
            button += "</ul></div>" ;
            
            button += 
                    "<div class=\"dropdown\" style=\"float: left;margin-left: 2px;\">\n" +
                        "<button class=\"btn btn-primary btn-sm dropdown-toggle\" type=\"button\" id=\"menu1\" data-toggle=\"dropdown\" data-masa-pajak=\"\" data-tahun-pajak=\"\" data-npwpd=\"\" data-idbadan=\"\" data-kategori=\"404\" data-approot=\"/dTaxintegration\" data-lampiran=\"1\" role=\"presentation\">\n" +
                            "Action"+
                        "</button>\n"+
                        "<ul class=\"dropdown-menu \" role=\"menu\" aria-labelledby=\"menu1\" style=\"position: absolute;margin-top: -50%;margin-left: -288%;\">\n";
            
            button +=       "<li>";
            if(data.get("TGLTRANSAKSI").equals("")){
            button +=           "<button "+btnStlye+" data-jenis='"+data.get("TYPEPAJAK")+"' type='button' class='btn btn-sm btn-danger btnHapusLaporan' value='"+data.get("KODEESPTPD")+ "' style='margin-left:10px;' >Hapus</button>";
            }
            button +=       "</li>";
            
            button +=       "<li>"+
                                "<button "+btnStlye+" value='"+data.get("REKMAINSKPD")+"' class='btn btn-sm btn-warning btneditpelaporan' id='btneditpelaporan' type='button'>Edit</button>\n"+
                            "</li>\n" ;
            
            button +=       "<li>"+
                                "<button "+btnStlye+" style='margin-left: 10px;' value='"+data.get("REKMAINSKPD")+"' class='btn btn-sm btn-secondary detailTagihan' id='detailTagihan' type='button'>Detail</button>\n"+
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
    
    public JSONObject getDetailTagihan(HttpServletRequest request, HttpServletResponse response,String user) throws JSONException{
        int totalAfterFilter = 3;
        int total = 3;
        JSONObject result = new JSONObject();
        JSONArray array = new JSONArray();
        String order = "";
        String kategori = FRMQueryString.requestString(request,"schDocType");
        String oidSkpdMain = FRMQueryString.requestString(request,"dataSkpdMain");
        
        //format decimal
        String format = PstSystemProperty.getValueByName("FORMAT_RUPAIAH");
        DecimalFormat rupiah = new DecimalFormat(format);
        
        if (this.colOrder>=0){
            order += ""+colName+" "+dir+"";
        }
        
        String wrSkpd = "`"+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_SKPD_MAIN_ID]+"`="+oidSkpdMain;
        Vector getSkpd = PstESPTPD.listDetailReklame(0, 0, wrSkpd, "", "");
        array.put(setDataDetailRek(getSkpd, kategori,0));
        
        Reklamedenda entReklamedenda = new Reklamedenda();
        String wrDenda = "`"+PstReklamedenda.TBL_REKLAMEDENDA+"`.`"+PstReklamedenda.fieldNames[PstReklamedenda.FLD_SKPD_MAIN_ID]+"`="+oidSkpdMain;
        Vector getDenda = PstReklamedenda.list(0, 0, wrDenda, "");
        if(getDenda.size()>0){
            entReklamedenda = (Reklamedenda) getDenda.get(0);
        }
        
        Reklame_jbb entReklame_jbb = new Reklame_jbb();
        String wrJbb = "`"+PstReklame_jbb.TBL_REKLAME_JBB+"`.`"+PstReklame_jbb.fieldNames[PstReklame_jbb.FLD_SKPD_MAIN_ID]+"`="+oidSkpdMain;
        Vector getJbb = PstReklame_jbb.list(0, 0, wrJbb, "");
        if(getJbb.size()>0){
            entReklame_jbb = (Reklame_jbb) getJbb.get(0);
        }
        
        String erJbbDenda = "`"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_ID_ESPTPD]+"` IN ("+entReklame_jbb.getKode_skpd()+","+entReklamedenda.getKode_skpd()+")";
        Vector getJbbDenda = PstESPTPD.listDetailReklame(0, 0, erJbbDenda, "", "");
        if(getJbbDenda.size()>0){
            for (int i =0 ; i<getJbbDenda.size();i++){
                array.put(setDataDetailRek(getJbbDenda, kategori,i));
            }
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
    
    public JSONArray setDataDetailRek(Vector getSkpd,String kategori,int i){
        JSONArray ja = new JSONArray();
        HashMap<String,String> data = (HashMap) getSkpd.get(i);
        String nomerWpRek = "";
        //format decimal
        String format = PstSystemProperty.getValueByName("FORMAT_RUPAIAH");
        DecimalFormat rupiah = new DecimalFormat(format);

        ja.put("<font>"+data.get("NPWPD")+""+nomerWpRek+"</font>");
        ja.put(data.get("KODEESPTPD"));
        ja.put(data.get("TYPELAPORANNAMA"));
        ja.put(data.get("NAMABADAN"));
        ja.put("Rp."+rupiah.format(Double.valueOf(data.get("HARUSBAYAR")))+"");
        ja.put(data.get("TGLTRANSAKSI"));
        if(!data.get("TGLTRANSAKSI").equals("")){
            ja.put("Sudah Bayar");
        }else{
            if(data.get("HARUSBAYAR").equals("0")){
                ja.put("Belum Bayar");
            }else{
                ja.put("<button type='button' class=\"btn btn-danger\">Belum Bayar</button>");
            }
        }
        return ja;
    }
    
    //table all ketetapan 
    public JSONObject listPenDimuka(HttpServletRequest request, HttpServletResponse response,String user){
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
        Long kategoriRek = FRMQueryString.requestLong(request,FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_ID_KATEGORI]);
        String kecamatan = FRMQueryString.requestString(request,FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_KEC_ID]);
        String kelurahan = FRMQueryString.requestString(request,FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_KEL_ID]);
        
        
        
        String typeSearch = FRMQueryString.requestString(request,"typeSearch");
        
        String[] cols = {
                            "NPWPD", 
                            "NOMERPAJAK",
                            "JENIS_PERMOHONAN",
                            "JENIS_KETETAPAN_NAME",
                            "NAMA_BADAN", 
                            "MULAI_IJIN",
                            "AKHIR_IJIN",
                            "TGL_BAYAR"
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
        //this.searchTerm = request.getParameter("sSearch");
        this.searchTerm = request.getParameter("multisearch");
        this.colName = colName;
        this.dir = dir;
        this.start = start;
        this.colOrder = col;
        
        
        String whereClause =" 1=1 \n";
        
        if (this.searchTerm == null){
            whereClause +="";
        }else{
            whereClause +=" AND ("+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_NPWPD]+" like '%"+this.searchTerm+"%'";
            whereClause +=" or "+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_NOMER_PAJAK]+" like '%"+this.searchTerm+"%'";
            whereClause +=" or "+PstReklamepermohonan.TBL_REKLAMEPERMOHONAN+"."+PstReklamepermohonan.fieldNames[PstReklamepermohonan.FLD_JENIS_PERMOHONAN]+" like '%"+this.searchTerm+"%'";
            whereClause +=" or "+PstJenisKetetapan.TBL_JENIS_KETETAPAN+"."+PstJenisKetetapan.fieldNames[PstJenisKetetapan.FLD_JENIS_KETETAPAN_NAME]+" like '%"+this.searchTerm+"%'";
            whereClause +=" or "+PstNamaBadan.TBL_NAMABADAN+"."+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NAMA_BADAN]+" like '%"+this.searchTerm+"%'";
            whereClause +=" or "+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_REKLAME_ISI]+" like '%"+this.searchTerm+"%'";
            whereClause +=" or "+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_TANGGAL_MULAI_IJIN]+" like '%"+this.searchTerm+"%'";
            whereClause +=" or "+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_TANGGAL_SELESAI_IJIN]+" like '%"+this.searchTerm+"%'";
            whereClause +=" or `"+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"`.`"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_TGLTRANSAKSI]+"` like '%"+this.searchTerm+"%'";
            whereClause += ")\n";
        }
        
        if(!tglawal.equals("0") && !tglakhir.equals("0") && typeSearch.equals("1")){
            if(statusTagihan.equals("1")){
                whereClause += " AND `"+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_REG_DATE]+"` BETWEEN '"+tglawal+"' AND '"+tglakhir+" 23:59:59' \n";
            }else if(statusTagihan.equals("2")){
                whereClause += " And `"+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"`.`"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_TGLTRANSAKSI]+"` BETWEEN '"+tglawal+"' AND '"+tglakhir+" 23:59:59' \n"; 
            }else{
                whereClause += " And `"+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_REG_DATE]+"` BETWEEN '"+tglawal+"' AND '"+tglakhir+" 23:59:59' \n"; 
            }
        }
       
        String WeCategory = " "+whereClause;
        if(jenisPajak != ""){
           WeCategory +=" And "+PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_PAJAK]+"="+jenisPajak+"\n";
        }if(jenisDokumen != ""){
            WeCategory +=" And "+PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_LAPORAN]+"="+jenisDokumen+"\n";
        }if(abtJenis != "") {
           WeCategory += " And "+PstNamaBadan.fieldNames[PstNamaBadan.FLD_ABT_JENIS_ID]+"="+abtJenis+"\n";
        }if(statusRek != "" && statusRek.equals("3") ){//&& jenisPajak.equals(""+AppSetting.TYPE_REPORT_REKLAME)) {
           WeCategory += " AND "+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_STATUS]+"="+statusRek+"\n";
        }else if(statusRek != ""){// && jenisPajak.equals(""+AppSetting.TYPE_REPORT_REKLAME)){
            if(statusRek.equals("4")){
                WeCategory  += " AND "+PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_ID_ESPTPD]+" "
                            + "NOT IN (SELECT "+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_NOID]+" "
                            + "FROM "+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+")\n";
            }else{
                WeCategory += " And "+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_JENIS_PERMOHONAN]+"="+statusRek+"\n";
                WeCategory += " AND "+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_STATUS]+"!=3\n";
            }
        }
        //jenis usaha
        if(jenisUsaha != ""){
            WeCategory += " And "+PstNamaBadan.fieldNames[PstNamaBadan.FLD_KODE_JENIS_USAHA]+"="+jenisUsaha+"\n";
        }
        //per bulan
        if(blnBulan != "" && blnTahun != "" && typeSearch.equals("2")){
            if(statusTagihan.equals("1")){
                WeCategory += " And (MONTH(`"+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_REG_DATE]+"`) = '"+blnBulan+"'";
                WeCategory += " And YEAR(`"+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_REG_DATE]+"`)='"+blnTahun+"')\n";
            }else if(statusTagihan.equals("2")){
                WeCategory += " And (MONTH(`"+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"`.`"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_TGLTRANSAKSI]+"`) = '"+blnBulan+"'";
                WeCategory += " And YEAR(`"+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"`.`"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_TGLTRANSAKSI]+"`)='"+blnTahun+"')\n";
            }else{
                WeCategory += " And (MONTH(`"+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_REG_DATE]+"`) = '"+blnBulan+"'";
                WeCategory += " And YEAR(`"+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_REG_DATE]+"`)='"+blnTahun+"')\n";
            }
        }
        //pertahun
        if(tahun != "" && typeSearch.equals("3")){
            if(statusTagihan.equals("1")){
                WeCategory += " And YEAR(`"+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_REG_DATE]+"`)='"+tahun+"'\n";
            }else if(statusTagihan.equals("2")){
                WeCategory += " And YEAR(`"+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"`.`"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_TGLTRANSAKSI]+"`)='"+tahun+"'\n";
            }else{
                WeCategory += " And YEAR(`"+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_REG_DATE]+"`) = "+tahun+"\n";
            }
        }
        //mencari hanya reklame
        WeCategory += " And "+PstNamaBadan.fieldNames[PstNamaBadan.FLD_KODE_JENIS_WP]+"="+AppSetting.TYPE_REPORT_REKLAME+"\n";
        WeCategory += " And "+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_PAJAK]+"="+AppSetting.TYPE_REPORT_REKLAME+"\n";
        //mencari berdasarkan status tagihan blm bayar /sedah bayar
        if(statusTagihan.equals("2")){
            WeCategory  += " AND `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_ID_ESPTPD]+"` "
                        + "IN ( SELECT `"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_NOID]+"` "
                        + "FROM `"+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"`)\n";
        }else if(statusTagihan.equals("1")){
            WeCategory  += " AND `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_ID_ESPTPD]+"` "
                        + "NOT IN ( SELECT `"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_NOID]+"` "
                        + "FROM `"+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"`)\n";
        }
        //mencari berdasrkan no pajak
        if(!noPajak.equals("")){
            WeCategory += " AND "+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_NOMER_PAJAK]+"="+noPajak+"\n";
        }
        //mencari kecamatan
        if(!kecamatan.equals("")){
            WeCategory += " AND "+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_KEC_ID]+"="+kecamatan+"\n";
        }
        //mencari kecamatan
        if(!kelurahan.equals("")){
            WeCategory += " AND "+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_KEL_ID]+"="+kelurahan+"\n";
        }
        //kategori rek
        if(kategoriRek != 0){
            WeCategory += " AND "+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_ID_KATEGORI]+"="+kategoriRek+"\n";
        }
        
        String wrJthTempo = typeSearch+","+jthBulan+","+jthTahun;
      
        int total = -1;
        Vector listAlltagihan = PstESPTPD.listTghRekPendimuka2(0, 0, WeCategory, "",wrJthTempo);
        total = listAlltagihan.size();
        try {
             result = getPenDimuka(total, request,WeCategory);
        } catch(Exception ex){
            System.out.println(ex);
        }
       
        return result;
    }
    public JSONObject getPenDimuka(int total, HttpServletRequest request,String whereClause) throws JSONException{
        int totalAfterFilter = total;
        JSONObject result = new JSONObject();
        JSONArray array = new JSONArray();
        String order = "";
        String kategori = FRMQueryString.requestString(request,"schDocType");
        String jthBulan = FRMQueryString.requestString(request,"schJthBulan");
        String jthTahun = FRMQueryString.requestString(request,"schJthTahun");
        String typeSearch = FRMQueryString.requestString(request,"typeSearch");
        
        if (this.colOrder>=0){
            order += ""+colName+" "+dir+"";
        }
        
        String wrJthTempo = typeSearch+","+jthBulan+","+jthTahun;
        
        Vector listAlltagihan = PstESPTPD.listTghRekPendimuka2(start, amount, whereClause, order, wrJthTempo);
        
        for (int i =0 ; i<=listAlltagihan.size()-1;i++){
            HashMap<String,String> data = (HashMap) listAlltagihan.get(i);
            JSONArray ja = new JSONArray();
            String nomerWpRek = "";
            String statusRek = "";
            
            ja.put("<font>"+data.get("NPWPD")+""+nomerWpRek+"</font>");
            ja.put(data.get("NOMERPAJAK"));
            if(data.get("TYPEPAJAK").equals(""+AppSetting.TYPE_REPORT_REKLAME) && data.get("STATUSREK").equals("3")){
                statusRek = "Turun";
            }else if(data.get("TYPEPAJAK").equals(""+AppSetting.TYPE_REPORT_REKLAME)){
                statusRek = ""+data.get("JNSPERMOHONANREK")+"";
            }
            if(data.get("TGLTRANSAKSI").equals("")){
                statusRek +="(Belum)";
            }
            ja.put(""+statusRek);
            ja.put(data.get("TYPELAPORANNAMA"));
            ja.put(data.get("NAMABADAN"));
            ja.put(data.get("ISIREKLAME"));
            ja.put(data.get("MULAI_IJIN"));
            ja.put(data.get("AKHIR_IJIN"));
            ja.put(data.get("TGLTRANSAKSI"));
            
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
    
    //list jatuh tempo
    //table all ketetapan 
    public JSONObject listRekJthTempo(HttpServletRequest request, HttpServletResponse response,String user){
        JSONObject result = new JSONObject();
        String tglawal = FRMQueryString.requestString(request,"schDateFrom");
        String tglakhir = FRMQueryString.requestString(request,"schDateTo");
        String jenisPajak = FRMQueryString.requestString(request,"schJenisPajak");
        String jenisDokumen = FRMQueryString.requestString(request,"schDocType");
        String abtJenis = FRMQueryString.requestString(request,"schAbtJenis");
        int statusRek = FRMQueryString.requestInt(request,"schStatusRek");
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
        String allsearch = FRMQueryString.requestString(request,"multisearch");
        int statusRek2 = FRMQueryString.requestInt(request,"FRM_FIELD_STATUS");
        
        
        String typeSearch = FRMQueryString.requestString(request,"typeSearch");
        
        String[] cols = {""+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_NPWPD]+"", 
                        ""+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_ID_ESPTPD]+"",
                        "`"+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_NOMER_PAJAK]+"`",
                        "`"+PstReklamepermohonan.TBL_REKLAMEPERMOHONAN+"`.`"+PstReklamepermohonan.fieldNames[PstReklamepermohonan.FLD_JENIS_PERMOHONAN]+"`",
                        ""+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_LAPORAN]+"",
                        ""+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NAMA_BADAN]+"", 
                        "`"+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_DURASI]+"`",
                        "`"+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_TANGGAL_MULAI_IJIN]+"`",
                        "`"+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_TANGGAL_SELESAI_IJIN]+"`",
                        "`"+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"`.`"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_TGLTRANSAKSI]+"`",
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
        this.searchTerm = allsearch;//request.getParameter("sSearch");
        this.colName = colName;
        this.dir = dir;
        this.start = start;
        this.colOrder = col;
        
        
        String whereClause =" 1=1 \n";
        
        if (this.searchTerm == null){
            whereClause +="";
        }else{
            whereClause +=" AND ("+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_NPWPD]+" like '%"+this.searchTerm+"%'";
            whereClause +=" or "+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_ID_ESPTPD]+" like '%"+this.searchTerm+"%'";
            whereClause +=" or "+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_NOMER_PAJAK]+" like '%"+this.searchTerm+"%'";
            whereClause +=" or "+PstReklamepermohonan.TBL_REKLAMEPERMOHONAN+"."+PstReklamepermohonan.fieldNames[PstReklamepermohonan.FLD_JENIS_PERMOHONAN]+" like '%"+this.searchTerm+"%'";
            whereClause +=" or "+PstJenisKetetapan.TBL_JENIS_KETETAPAN+"."+PstJenisKetetapan.fieldNames[PstJenisKetetapan.FLD_JENIS_KETETAPAN_NAME]+" like '%"+this.searchTerm+"%'";
            whereClause +=" or "+PstNamaBadan.TBL_NAMABADAN+"."+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NAMA_BADAN]+" like '%"+this.searchTerm+"%'";
            whereClause +=" or "+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_REKLAME_ISI]+" like '%"+this.searchTerm+"%'";
            whereClause +=" or "+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_TANGGAL_SELESAI_IJIN]+" like '%"+this.searchTerm+"%'";
            whereClause += ")\n";
        }
        
        if(!tglawal.equals("0") && !tglakhir.equals("0") && typeSearch.equals("1")){
            if(statusRek == AppSetting.JNS_PERMOHONAN_BELUM){
                whereClause += " AND`"+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_TANGGAL_SELESAI_IJIN]+"` BETWEEN '"+tglawal+"' AND '"+tglakhir+" 23:59:59' \n";
            }else{
                if(statusTagihan.equals("1")){
                    whereClause += " AND`"+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_TANGGAL_SELESAI_IJIN]+"` BETWEEN '"+tglawal+"' AND '"+tglakhir+" 23:59:59' \n";
                }else if(statusTagihan.equals("2")){
                    whereClause += " And `"+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"`.`"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_TGLTRANSAKSI]+"` BETWEEN '"+tglawal+"' AND '"+tglakhir+" 23:59:59' \n"; 
                }else{
                    whereClause += " AND`"+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_TANGGAL_SELESAI_IJIN]+"` BETWEEN '"+tglawal+"' AND '"+tglakhir+" 23:59:59' \n"; 
                }
            }
        }
       
        String WeCategory = " "+whereClause;
        if(jenisPajak != ""){
           WeCategory +=" And "+PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_PAJAK]+"="+jenisPajak+"\n";
        }if(jenisDokumen != ""){
            WeCategory +=" And "+PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_LAPORAN]+"="+jenisDokumen+"\n";
        }if(abtJenis != "") {
           WeCategory += " And "+PstNamaBadan.fieldNames[PstNamaBadan.FLD_ABT_JENIS_ID]+"="+abtJenis+"\n";
        }if(statusRek != 0 && statusRek == AppSetting.JNS_PERMOHONAN_TURUN){//&& jenisPajak.equals(""+AppSetting.TYPE_REPORT_REKLAME)) {
           WeCategory += " AND "+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_STATUS]+"="+statusRek+"\n";
        }else if(statusRek != 0){// && jenisPajak.equals(""+AppSetting.TYPE_REPORT_REKLAME)){
            String clausa = " NOT ";
            if(statusRek2 == 2){
                clausa = "";
            }
            if(statusRek == AppSetting.JNS_PERMOHONAN_BELUM){
                WeCategory  += " AND "+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_SKPD_MAIN_ID]+" "
                            + clausa+" IN (SELECT IFNULL(rekchild."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_ID_SKPD_PARENT]+",0) \n"
                            + "FROM "+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+" rekchild \n"
                            + "WHERE rekchild."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_NOMER_PAJAK]+" = "
                            + ""+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_NOMER_PAJAK]+")\n";
                WeCategory  += " AND "+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_STATUS]+" != "+AppSetting.JNS_PERMOHONAN_TURUN+"\n";
            }else{
                WeCategory += " And "+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_JENIS_PERMOHONAN]+"="+statusRek+"\n";
                WeCategory += " AND "+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_STATUS]+"!=3\n";
            }
        }
        //jenis usaha
        if(jenisUsaha != ""){
            WeCategory += " And "+PstNamaBadan.fieldNames[PstNamaBadan.FLD_KODE_JENIS_USAHA]+"="+jenisUsaha+"\n";
        }
        //per bulan
        if(blnBulan != "" && blnTahun != "" && typeSearch.equals("2")){
            if(statusRek == AppSetting.JNS_PERMOHONAN_BELUM){
                    WeCategory += " And (MONTH(`"+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_TANGGAL_SELESAI_IJIN]+"`) = '"+blnBulan+"'";
                    WeCategory += " And YEAR(`"+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_TANGGAL_SELESAI_IJIN]+"`)='"+blnTahun+"')\n";
            }else{
                if(statusTagihan.equals("1")){
                    WeCategory += " And (MONTH(`"+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_TANGGAL_SELESAI_IJIN]+"`) = '"+blnBulan+"'";
                    WeCategory += " And YEAR(`"+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_TANGGAL_SELESAI_IJIN]+"`)='"+blnTahun+"')\n";
                }else if(statusTagihan.equals("2")){
                    WeCategory += " And (MONTH(`"+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"`.`"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_TGLTRANSAKSI]+"`) = '"+blnBulan+"'";
                    WeCategory += " And YEAR(`"+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"`.`"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_TGLTRANSAKSI]+"`)='"+blnTahun+"')\n";
                }else{
                    WeCategory += " And (MONTH(`"+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_TANGGAL_SELESAI_IJIN]+"`) = '"+blnBulan+"'";
                    WeCategory += " And YEAR(`"+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_TANGGAL_SELESAI_IJIN]+"`)='"+blnTahun+"')\n";
                }
            }
        }
        //pertahun
        if(tahun != "" && typeSearch.equals("3")){
            if(statusRek == AppSetting.JNS_PERMOHONAN_BELUM){
                    WeCategory += " And YEAR(`"+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_TANGGAL_SELESAI_IJIN]+"`)='"+tahun+"'\n";
            }else{
                if(statusTagihan.equals("1")){
                    WeCategory += " And YEAR(`"+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_TANGGAL_SELESAI_IJIN]+"`)='"+tahun+"'\n";
                }else if(statusTagihan.equals("2")){
                    WeCategory += " And YEAR(`"+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"`.`"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_TGLTRANSAKSI]+"`)='"+tahun+"'\n";
                }else{
                    WeCategory += " And YEAR(`"+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_TANGGAL_SELESAI_IJIN]+"`)='"+tahun+"'\n";
                }
            }
        }
        //mencari hanya reklame
        WeCategory += " And "+PstNamaBadan.fieldNames[PstNamaBadan.FLD_KODE_JENIS_WP]+"="+AppSetting.TYPE_REPORT_REKLAME+"\n";
        WeCategory += " And "+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_PAJAK]+"="+AppSetting.TYPE_REPORT_REKLAME+"\n";
        //mencari berdasarkan status tagihan blm bayar /sedah bayar
        if(statusTagihan.equals("2")){
            WeCategory  += " AND `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_ID_ESPTPD]+"` "
                        + "IN ( SELECT `"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_NOID]+"` "
                        + "FROM `"+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"`)\n";
        }
        
        //mencari berdasrkan no pajak
        if(!noPajak.equals("")){
            WeCategory += " AND "+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_NOMER_PAJAK]+"="+noPajak+"\n";
        }
        //mencari kecamatan
        if(!kecamatan.equals("") && !kecamatan.equals("0")){
            WeCategory += " AND rekdetail."+PstReklameSkpdDetail.fieldNames[PstReklameSkpdDetail.FLD_ID_KEC]+"="+kecamatan+"\n";
        }
        //mencari kecamatan
        if(!kelurahan.equals("") && !kelurahan.equals("0")){
            WeCategory += " AND rekdetail."+PstReklameSkpdDetail.fieldNames[PstReklameSkpdDetail.FLD_ID_KEL]+"="+kelurahan+"\n";
        }
        //kategori rek
        if(kategoriRek != 0){
            WeCategory += " AND "+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_ID_KATEGORI]+"="+kategoriRek+"\n";
        }
        
        WeCategory += " AND "+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_SKPDKB_KD_PARENT]+"= 0 \n";
        
        String wrJthTempo = typeSearch+","+jthBulan+","+jthTahun;
      
        int total = -1;
        Vector listAlltagihan = PstESPTPD.ListJatuhTempo(0, 0, WeCategory, "",wrJthTempo);
        total = listAlltagihan.size();
        try {
             result = getRekJthTempo(total, request,WeCategory);
        } catch(Exception ex){
            System.out.println(ex);
        }
       
        return result;
    }
    public JSONObject getRekJthTempo(int total, HttpServletRequest request,String whereClause) throws JSONException{
        int totalAfterFilter = total;
        JSONObject result = new JSONObject();
        JSONArray array = new JSONArray();
        String order = "";
        String kategori = FRMQueryString.requestString(request,"schDocType");
        String jthBulan = FRMQueryString.requestString(request,"schJthBulan");
        String jthTahun = FRMQueryString.requestString(request,"schJthTahun");
        String typeSearch = FRMQueryString.requestString(request,"typeSearch");
        int statusReks = FRMQueryString.requestInt(request,"schStatusRek");
        int statusRek2 = FRMQueryString.requestInt(request,"FRM_FIELD_STATUS");
        
        if (this.colOrder>=0){
            order += ""+colName+" "+dir+"";
        }
        
        String btnStlye = "style=\"width: 90%;margin: 0 0 5px 6px;\"";
        String btnStlyeprint = "style=\"width: 90%;margin: 0 0 5px 6px;\"";
        
        String wrJthTempo = typeSearch+","+jthBulan+","+jthTahun;
         
        Vector listAlltagihan = PstESPTPD.ListJatuhTempo(start, amount, whereClause, order, wrJthTempo);
        
        for (int i =0 ; i<=listAlltagihan.size()-1;i++){
            HashMap<String,String> data = (HashMap) listAlltagihan.get(i);
            JSONArray ja = new JSONArray();
            String nomerWpRek = "";
            String statusRek = "";
            
            ja.put("<font>"+data.get("NPWPD")+""+nomerWpRek+"</font>");
            ja.put(data.get("KODEESPTPD"));
            ja.put(data.get("NOMERPAJAK"));
            if(data.get("TYPEPAJAK").equals(""+AppSetting.TYPE_REPORT_REKLAME) && data.get("STATUSREK").equals("3")){
                statusRek = "Turun";
            }else if(data.get("TYPEPAJAK").equals(""+AppSetting.TYPE_REPORT_REKLAME)){
                statusRek = ""+data.get("JNSPERMOHONANREK")+"";
            }
            if(statusReks == AppSetting.JNS_PERMOHONAN_BELUM && statusRek2 == 1){
                statusRek +="(Belum)";
            }
            ja.put(""+statusRek);
            ja.put(data.get("TYPELAPORANNAMA"));
            ja.put(data.get("NAMABADAN"));
            ja.put(data.get("DURASIREK")+" "+data.get("NMPERIODE"));
            ja.put(data.get("REKISI"));
            ja.put(data.get("MULAI_IJIN"));
            ja.put(data.get("AKHIR_IJIN"));
            ja.put(data.get("TGLTRANSAKSI"));
            
            kategori = (kategori == "" || kategori == null ? kategori : "0");String button = "";
            if(data.get("TYPEPAJAK").equals("1") && data.get("TYPELAPORAN").equals("1") && data.get("TGLTERIMA").equals(null)){
                button += "<button style=\"margin-left: 0px;margin-top:5px\" type=\"button\" value='"+data.get("KODEESPTPD")+"' class=\"btn btn-success pull-left btnAddtglTerima\" id=\"btnAddtglTerima\">Atur</button>";
            }
            button += "<div class=\"dropdown print\" id='print' style=\"float: left\">\n" +
            "<button class=\"btn btn-success btn-sm dropdown-toggle\" type=\"button\" id=\"menu1\" data-toggle=\"dropdown\" data-masa-pajak=\"\" data-tahun-pajak=\"\" data-npwpd=\"\" data-idbadan=\"\" data-kategori=\"404\" data-approot=\"/dTaxintegration\" data-lampiran=\"1\" role=\"presentation\">\n" +
            "Print"+
            "</button>\n"
            + "<ul class=\"dropdown-menu \" role=\"menu\" aria-labelledby=\"menu1\" style=\"position: absolute;margin-top: -50%;margin-left: -288%;\">\n";  
                //Vector getKetetapan = PstViewJenisKetetapan.listKetetapan(0, 0, PstViewJenisKetetapan.fieldNames[PstViewJenisKetetapan.FLD_JENIS_KETETAPAN_ID]+"="+data.get("TYPELAPORAN"), "");
                
                String massa = "";
                String tahun = "";
                String npwpd = "";
                String kodeEsptpd ="";
                String noSptpd = "";
                String typepajak = "0";
                //if (getKetetapan.size()>0) {
                    //for (int k = 0; k <=getKetetapan.size()-1; k++) {
//                        ViewJenisKetetapan enJenisKetetapan = (ViewJenisKetetapan) getKetetapan.get(k);
//                        if(data.get("TYPEPAJAK").equals(""+AppSetting.TYPE_REPORT_REKLAME)){
//                            String wrDataPrint = "`"+PstReklame_jbb.TBL_REKLAME_JBB+"`.`"+PstReklame_jbb.fieldNames[PstReklame_jbb.FLD_KODE_SKPD]+"` = "+data.get("KODEESPTPD")+" OR "
//                                    + "`"+PstReklamedenda.TBL_REKLAMEDENDA+"`.`"+PstReklamedenda.fieldNames[PstReklamedenda.FLD_KODE_SKPD]+"` = "+data.get("KODEESPTPD")+" ";
//                            Vector getDataPrint = PstESPTPD.listAllKetetapan(0, 0, wrDataPrint, "","");
//                            if(getDataPrint.size()>0){
//                                for (int a =0 ; a<=getDataPrint.size()-1;a++){
//                                    HashMap<String,String> dataPrint = (HashMap) getDataPrint.get(a);
//                                    massa = dataPrint.get("MASAPAJAK");
//                                    tahun = dataPrint.get("TAHUNPAJAK");
//                                    npwpd = dataPrint.get("NPWPD");
//                                    kodeEsptpd = dataPrint.get("KODEESPTPD");
//                                    noSptpd = dataPrint.get("NOSPTPD");
//                                }
//                            }else{
                                massa = data.get("MASAPAJAK");
                                tahun = data.get("TAHUNPAJAK");
                                npwpd = data.get("NPWPD");
                                kodeEsptpd = data.get("KODEESPTPD");
                                noSptpd = data.get("NOSPTPD");
                            //}
//                        }else{
//                            massa = data.get("MASAPAJAK");
//                            tahun = data.get("TAHUNPAJAK");
//                            npwpd = data.get("NPWPD");
//                            kodeEsptpd = data.get("KODEESPTPD");
//                            noSptpd = data.get("NOSPTPD");
//                            noSptpd = data.get("NOSPTPD");
//                            typepajak = data.get("TYPEPAJAK");
//                        }
                        button +=  "" +
                         "        <button class=\"printLaporan btn btn-secondary\" "
                                + "data-masapajak='"+massa+"'"
                                + "data-tahun-pajak='"+tahun+"'"
                                + "data-npwpd='"+npwpd+"'"
                                + "data-idbadan='"+kodeEsptpd+"' "
                                + "data-kategori='"+kategori+"' "
                                + "data-typepajak='"+typepajak+"' "
                                + "data-approot='/dTaxintegration'"
                                + "data-lampiran='1'"
                                + " "+btnStlyeprint+" >\n" +
                        "            Cetak "+data.get("TYPELAPORANNAMA")+"\n" +
                        "        </button>\n";
                   // }
//                }else{
//                    button +=  "" +
//                    "        <li>"+
//                    "            <a role=\"menuitem\" tabindex=\"-1\" style=\"cursor:pointer\">\n" +
//                    "                <i class=\"icon icon-print\"></i>Id Ketetapan Tidak Sesuai</a>\n" +
//                    "        </li>\n" ;
//                }
            if(statusReks == AppSetting.JNS_PERMOHONAN_BELUM){
                button +=  "" +
                "        <button class = 'printPemberitahuan btn btn-secondary' "+
                "        data-badanid='"+data.get("BADANID")+"'"+
                "        data-skpdmain='"+data.get("REKMAINSKPD")+"'"+
                "        data-oid='"+kodeEsptpd+"' "+btnStlyeprint+">"+
                "            Pemberitahuan\n" +
                "        </button>\n" ;
                button +=  "" +
                "        <button class = 'printPemberitahuan2 btn btn-secondary' "+
                "        data-badanid='"+data.get("BADANID")+"'"+
                "        data-skpdmain='"+data.get("REKMAINSKPD")+"'"+
                "        data-oid='"+kodeEsptpd+"' "+btnStlyeprint+">"+
                "            Pemberitahuan Ke Dua\n" +
                "        </button>\n" ;
                button +=  "" +
                "        <button class = 'printPeringatan btn btn-secondary' "+
                "        data-badanid='"+data.get("BADANID")+"'"+
                "        data-skpdmain='"+data.get("REKMAINSKPD")+"'"+
                "        data-oid='"+kodeEsptpd+"' "+btnStlyeprint+">"+
                "            Peringatan\n" +
                "        </button>\n" ;
            }
            button += "</ul></div>" ;
            
            button += 
                    "<div class=\"dropdown\" style=\"float: left;margin-left: 2px;\">\n" +
                        "<button class=\"btn btn-primary btn-sm dropdown-toggle\" type=\"button\" id=\"menu1\" data-toggle=\"dropdown\" data-masa-pajak=\"\" data-tahun-pajak=\"\" data-npwpd=\"\" data-idbadan=\"\" data-kategori=\"404\" data-approot=\"/dTaxintegration\" data-lampiran=\"1\" role=\"presentation\">\n" +
                            "Action"+
                        "</button>\n"+
                        "<ul class=\"dropdown-menu \" role=\"menu\" aria-labelledby=\"menu1\" style=\"position: absolute;margin-top: -50%;margin-left: -288%;\">\n";
            
            button +=       "<li>";
            if(data.get("TGLTRANSAKSI").equals("")){
            button +=           "<button "+btnStlye+" data-jenis='"+data.get("TYPEPAJAK")+"' type='button' class='btn btn-sm btn-danger btnHapusLaporan' value='"+data.get("KODEESPTPD")+ "' style='margin-left:10px;' >Hapus</button>";
            }
            button +=       "</li>";
            
            button +=       "<li>"+
                                "<button "+btnStlye+" value='"+data.get("REKMAINSKPD")+"' class='btn btn-sm btn-warning btneditpelaporan' id='btneditpelaporan' type='button'>Edit</button>\n"+
                            "</li>\n" ;
            
            button +=       "<li>"+
                                "<button "+btnStlye+" style='margin-left: 10px;' value='"+data.get("REKMAINSKPD")+"' class='btn btn-sm btn-secondary detailTagihan' id='detailTagihan' type='button'>Detail</button>\n"+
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
    
    //table all ketetapan 
    public JSONObject ListHsitoryReklame(HttpServletRequest request, HttpServletResponse response,String user){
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
        String allsearch = FRMQueryString.requestString(request,"multisearch");
        String kecamatan = FRMQueryString.requestString(request,FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_KEC_ID]);
        String kelurahan = FRMQueryString.requestString(request,FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_KEL_ID]);
        Long kategoriRek = FRMQueryString.requestLong(request,FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_ID_KATEGORI]);
        Long jenisRek = FRMQueryString.requestLong(request,FrmReklameSkpdDetail.fieldNames[FrmReklameSkpdDetail.FRM_FIELD_REK_JENIS_ID]);
        
        String typeSearch = FRMQueryString.requestString(request,"typeSearch");
        
        String[] cols = {
                            "NPWPD",
                            "KODE_ID_ESPTPD",
                            "NOMERPAJAK",
                            "STATUS",
                            "TYPE_LAPORAN",
                            "NAMA_BADAN",
                            "DURASIREK",
                            "ISIREK",
                            "AKHIR_IJIN",
                            "TGLBAYAR"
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
        this.searchTerm = allsearch;//request.getParameter("sSearch");
        this.colName = colName;
        this.dir = dir;
        this.start = start;
        this.colOrder = col;
        
        
        String whereClause ="";
        
        if (allsearch == null || allsearch == ""){
            whereClause +="";
        }else{
            whereClause +=" AND ("+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_NPWPD]+" like '%"+this.searchTerm+"%'";
            whereClause +=" or "+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_ID_ESPTPD]+" like '%"+this.searchTerm+"%'";
            whereClause +=" or "+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_NOMER_PAJAK]+" like '%"+this.searchTerm+"%'";
            whereClause +=" or "+PstReklamepermohonan.TBL_REKLAMEPERMOHONAN+"."+PstReklamepermohonan.fieldNames[PstReklamepermohonan.FLD_JENIS_PERMOHONAN]+" like '%"+this.searchTerm+"%'";
            whereClause +=" or "+PstJenisKetetapan.TBL_JENIS_KETETAPAN+"."+PstJenisKetetapan.fieldNames[PstJenisKetetapan.FLD_JENIS_KETETAPAN_NAME]+" like '%"+this.searchTerm+"%'";
            whereClause +=" or "+PstNamaBadan.TBL_NAMABADAN+"."+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NAMA_BADAN]+" like '%"+this.searchTerm+"%'";
            whereClause +=" or "+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_REKLAME_ISI]+" like '%"+this.searchTerm+"%'";
            whereClause +=" or "+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_TANGGAL_SELESAI_IJIN]+" like '%"+this.searchTerm+"%'";
            whereClause += ")\n";
        }
        
        if(!tglawal.equals("0") && !tglakhir.equals("0") && typeSearch.equals("1")){
            if(statusTagihan.equals("1")){
                whereClause += " AND`"+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_TANGGAL_SELESAI_IJIN]+"` BETWEEN '"+tglawal+"' AND '"+tglakhir+" 23:59:59' \n";
            }else if(statusTagihan.equals("2")){
                whereClause += " And `"+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"`.`"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_TGLTRANSAKSI]+"` BETWEEN '"+tglawal+"' AND '"+tglakhir+" 23:59:59' \n"; 
            }else if(statusRek.equals("4")){
                whereClause += " AND`"+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_TANGGAL_SELESAI_IJIN]+"` BETWEEN '"+tglawal+"' AND '"+tglakhir+" 23:59:59' \n";
            }else{
                //whereClause += " And view_e_sptpd.`TGL_INPUT` BETWEEN '"+tglawal+"' AND '"+tglakhir+" 23:59:59' \n"; 
                whereClause += " AND`"+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_REG_DATE]+"` BETWEEN '"+tglawal+"' AND '"+tglakhir+" 23:59:59' \n";
            }
        }
       
        String WeCategory = " "+whereClause;
        if(jenisPajak != ""){
           WeCategory +=" And "+PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_PAJAK]+"="+jenisPajak+"\n";
        }if(jenisDokumen != ""){
            WeCategory +=" And "+PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_LAPORAN]+"="+jenisDokumen+"\n";
        }if(abtJenis != "") {
           WeCategory += " And "+PstNamaBadan.fieldNames[PstNamaBadan.FLD_ABT_JENIS_ID]+"="+abtJenis+"\n";
        }if(statusRek != "" && statusRek.equals("3") ){//&& jenisPajak.equals(""+AppSetting.TYPE_REPORT_REKLAME)) {
           WeCategory += " AND "+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_STATUS]+"="+statusRek+"\n";
        }else if(statusRek != ""){// && jenisPajak.equals(""+AppSetting.TYPE_REPORT_REKLAME)){
            if(statusRek.equals("4")){
                WeCategory  += " AND "+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_SKPD_MAIN_ID]+" "
                            + "NOT IN (SELECT rekchild."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_ID_SKPD_PARENT]+" \n"
                            + "FROM "+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+" rekchild \n"
                            + "WHERE rekchild."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_NOMER_PAJAK]+" = "
                            + ""+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_NOMER_PAJAK]+")\n";
                WeCategory  += " AND "+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_STATUS]+" != "+AppSetting.JNS_PERMOHONAN_TURUN+"\n";
            }else{
                WeCategory += " And "+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_JENIS_PERMOHONAN]+"="+statusRek+"\n";
                WeCategory += " AND "+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_STATUS]+"!=3\n";
            }
        }
        //jenis usaha
        if(jenisUsaha != ""){
            WeCategory += " And "+PstNamaBadan.fieldNames[PstNamaBadan.FLD_KODE_JENIS_USAHA]+"="+jenisUsaha+"\n";
        }
        //per bulan
        if(blnBulan != "" && blnTahun != "" && typeSearch.equals("2")){
            if(statusTagihan.equals("1")){
                WeCategory += " And (MONTH(`"+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_TANGGAL_SELESAI_IJIN]+"`) = '"+blnBulan+"'";
                WeCategory += " And YEAR(`"+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_TANGGAL_SELESAI_IJIN]+"`)='"+blnTahun+"')\n";
            }else if(statusTagihan.equals("2")){
                WeCategory += " And (MONTH(`"+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"`.`"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_TGLTRANSAKSI]+"`) = '"+blnBulan+"'";
                WeCategory += " And YEAR(`"+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"`.`"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_TGLTRANSAKSI]+"`)='"+blnTahun+"')\n";
            }else if(statusRek.equals("4")){
                WeCategory += " And (MONTH(`"+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_TANGGAL_SELESAI_IJIN]+"`) = '"+blnBulan+"'";
                WeCategory += " And YEAR(`"+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_TANGGAL_SELESAI_IJIN]+"`)='"+blnTahun+"')\n";
            }else{
                //WeCategory += " And (MONTH(`"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_TGL_INPUT]+"`) = '"+blnBulan+"'";
                //WeCategory += " And YEAR(`"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_TGL_INPUT]+"`)='"+blnTahun+"')\n";
                WeCategory += " And (MONTH(`"+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_REG_DATE]+"`) = '"+blnBulan+"'";
                WeCategory += " And YEAR(`"+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_REG_DATE]+"`)='"+blnTahun+"')\n";
            }
        }
        //pertahun
        if(tahun != "" && typeSearch.equals("3")){
            if(statusTagihan.equals("1")){
                WeCategory += " And YEAR(`"+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_TANGGAL_SELESAI_IJIN]+"`)='"+tahun+"'\n";
            }else if(statusTagihan.equals("2")){
                WeCategory += " And YEAR(`"+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"`.`"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_TGLTRANSAKSI]+"`)='"+tahun+"'\n";
            }else if(statusRek.equals("4")){
                WeCategory += " And YEAR(`"+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_TANGGAL_SELESAI_IJIN]+"`)='"+tahun+"'\n";
            }else{
                //WeCategory += " And "+PstESPTPD.fieldNames[PstESPTPD.FLD_TAHUN_PAJAK]+"="+tahun+"\n";
                WeCategory += " And YEAR(`"+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_REG_DATE]+"`)='"+tahun+"'\n";
            }
        }
        //mencari hanya reklame
        WeCategory += " And "+PstNamaBadan.fieldNames[PstNamaBadan.FLD_KODE_JENIS_WP]+"="+AppSetting.TYPE_REPORT_REKLAME+"\n";
        WeCategory += " And "+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_PAJAK]+"="+AppSetting.TYPE_REPORT_REKLAME+"\n";
        //mencari berdasarkan status tagihan blm bayar /sedah bayar
        if(statusTagihan.equals("2")){
            WeCategory  += " AND `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_ID_ESPTPD]+"` "
                        + "IN ( SELECT `"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_NOID]+"` "
                        + "FROM `"+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"`)\n";
        }else if(statusTagihan.equals("1")){
            WeCategory  += " AND `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_ID_ESPTPD]+"` "
                        + "NOT IN ( SELECT `"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_NOID]+"` "
                        + "FROM `"+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"`)\n";
        }
        //mencari berdasrkan no pajak
        if(!noPajak.equals("")){
            WeCategory += " AND "+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_NOMER_PAJAK]+"="+noPajak+"\n";
        }
        //mencari kecamatan
        if(!kecamatan.equals("") && !kecamatan.equals("0")){
            WeCategory += " AND rekdetail."+PstReklameSkpdDetail.fieldNames[PstReklameSkpdDetail.FLD_ID_KEC]+"="+kecamatan+"\n";
        }
        //mencari kecamatan 
        if(!kelurahan.equals("") && !kelurahan.equals("0")){
            WeCategory += " AND rekdetail."+PstReklameSkpdDetail.fieldNames[PstReklameSkpdDetail.FLD_ID_KEL]+"="+kelurahan+"\n";
        }
        //kategori rek
        if(kategoriRek != 0){
            WeCategory += " AND "+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_ID_KATEGORI]+"="+kategoriRek+"\n";
        }
        //jenis reklame 
        if(jenisRek != 0){
            WeCategory += " AND rekdetail."+PstReklameSkpdDetail.fieldNames[PstReklameSkpdDetail.FLD_REK_JENIS_ID]+"="+jenisRek+"\n";
        }

        String wrJthTempo = typeSearch+","+jthBulan+","+jthTahun;
      
        int total = -1;
        Vector listAlltagihan = PstESPTPD.listAllTagihanRek_2(0, 0, WeCategory, "",wrJthTempo);
        total = listAlltagihan.size();
        
        try {
             result = getListReklame(total, request,WeCategory);
        } catch(Exception ex){
            System.out.println(ex);
        }
       
        return result;
    }
    public JSONObject getListHsitoryReklame(int total, HttpServletRequest request,String whereClause) throws JSONException{
        int totalAfterFilter = total;
        JSONObject result = new JSONObject();
        JSONArray array = new JSONArray();
        String order = "";
        String kategori = FRMQueryString.requestString(request,"schDocType");
        String jthBulan = FRMQueryString.requestString(request,"schJthBulan");
        String jthTahun = FRMQueryString.requestString(request,"schJthTahun");
        String typeSearch = FRMQueryString.requestString(request,"typeSearch");
        int statusReks = FRMQueryString.requestInt(request,"schStatusRek");
        
        if (this.colOrder>=0){
            order += ""+colName+" "+dir+"";
        }
        
        String btnStlye = "style=\"width: 90%;margin: 0 0 5px 6px;\"";
        
        String wrJthTempo = typeSearch+","+jthBulan+","+jthTahun;
        
        Vector listAlltagihan = PstESPTPD.listAllTagihanRek_2(start, amount, whereClause, order, wrJthTempo);
        
        for (int i =0 ; i<=listAlltagihan.size()-1;i++){
            HashMap<String,String> data = (HashMap) listAlltagihan.get(i);
            JSONArray ja = new JSONArray();
            String nomerWpRek = "";
            String statusRek = "";
            
            ja.put("<font>"+data.get("NPWPD")+""+nomerWpRek+"</font>");
            ja.put(data.get("KODEESPTPD"));
            ja.put(data.get("NOMERPAJAK"));
            if(data.get("TYPEPAJAK").equals(""+AppSetting.TYPE_REPORT_REKLAME) && data.get("STATUSREK").equals("3")){
                statusRek = "TURUN";
            }else if(data.get("TYPEPAJAK").equals(""+AppSetting.TYPE_REPORT_REKLAME)){
                statusRek = ""+data.get("JNSPERMOHONANREK")+"";
            }
            if(statusReks == AppSetting.JNS_PERMOHONAN_BELUM){
                statusRek +="(Belum)";
            }
            ja.put(""+statusRek);
            ja.put(data.get("TYPELAPORANNAMA"));
            ja.put(data.get("NAMABADAN"));
            ja.put(data.get("DURASIREK")+" "+data.get("NMPERIODE"));
            ja.put(data.get("ISIREK"));
            ja.put(data.get("AKHIR_IJIN"));
            ja.put(data.get("TGLTRANSAKSI"));
            
            kategori = (kategori == "" || kategori == null ? kategori : "0");String button = "";
            if(data.get("TYPEPAJAK").equals("1") && data.get("TYPELAPORAN").equals("1") && data.get("TGLTERIMA").equals(null)){
                button += "<button style=\"margin-left: 0px;margin-top:5px\" type=\"button\" value='"+data.get("KODEESPTPD")+"' class=\"btn btn-success pull-left btnAddtglTerima\" id=\"btnAddtglTerima\">Atur</button>";
            }
            button += "<div class=\"dropdown print\" id='print' style=\"float: left\">\n" +
            "<button class=\"btn btn-success btn-sm dropdown-toggle\" type=\"button\" id=\"menu1\" data-toggle=\"dropdown\" data-masa-pajak=\"\" data-tahun-pajak=\"\" data-npwpd=\"\" data-idbadan=\"\" data-kategori=\"404\" data-approot=\"/dTaxintegration\" data-lampiran=\"1\" role=\"presentation\">\n" +
            "Print"+
            "</button>\n"
            + "<ul class=\"dropdown-menu \" role=\"menu\" aria-labelledby=\"menu1\" style=\"position: absolute;margin-top: -54%;margin-left: -288%;\">\n";  
                //Vector getKetetapan = PstViewJenisKetetapan.listKetetapan(0, 0, PstViewJenisKetetapan.fieldNames[PstViewJenisKetetapan.FLD_JENIS_KETETAPAN_ID]+"="+data.get("TYPELAPORAN"), "");
                
                String massa = "";
                String tahun = "";
                String npwpd = "";
                String kodeEsptpd ="";
                String noSptpd = "";
                String typepajak = "0";
//                if (getKetetapan.size()>0) {
//                    for (int k = 0; k <=getKetetapan.size()-1; k++) {
//                        ViewJenisKetetapan enJenisKetetapan = (ViewJenisKetetapan) getKetetapan.get(k);
//                        if(data.get("TYPEPAJAK").equals(""+AppSetting.TYPE_REPORT_REKLAME)){
//                            String wrDataPrint = "";//`"+PstReklame_jbb.TBL_REKLAME_JBB+"`.`"+PstReklame_jbb.fieldNames[PstReklame_jbb.FLD_KODE_SKPD]+"` = "+data.get("KODEESPTPD")+" OR "
//                                    //+ "`"+PstReklamedenda.TBL_REKLAMEDENDA+"`.`"+PstReklamedenda.fieldNames[PstReklamedenda.FLD_KODE_SKPD]+"` = "+data.get("KODEESPTPD")+" ";
//                            Vector getDataPrint = new Vector();//PstESPTPD.listAllKetetapan(0, 0, wrDataPrint, "","");
//                            if(getDataPrint.size()>0){
//                                for (int a =0 ; a<=getDataPrint.size()-1;a++){
//                                    HashMap<String,String> dataPrint = (HashMap) getDataPrint.get(a);
//                                    massa = dataPrint.get("MASAPAJAK");
//                                    tahun = dataPrint.get("TAHUNPAJAK");
//                                    npwpd = dataPrint.get("NPWPD");
//                                    kodeEsptpd = dataPrint.get("KODEESPTPD");
//                                    noSptpd = dataPrint.get("NOSPTPD");
//                                }
//                            }else{
                                massa = data.get("MASAPAJAK");
                                tahun = data.get("TAHUNPAJAK");
                                npwpd = data.get("NPWPD");
                                kodeEsptpd = data.get("KODEESPTPD");
                                noSptpd = data.get("NOSPTPD");
//                            }
//                        }else{
//                            massa = data.get("MASAPAJAK");
//                            tahun = data.get("TAHUNPAJAK");
//                            npwpd = data.get("NPWPD");
//                            kodeEsptpd = data.get("KODEESPTPD");
//                            noSptpd = data.get("NOSPTPD");
//                            noSptpd = data.get("NOSPTPD");
//                            typepajak = data.get("TYPEPAJAK");
//                        }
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
                        "            <a role=\"menuitem\" tabindex=\"-1\" class='btn btn btn-success btn-sm' "+btnStlye+">\n" +
                        "                <i class=\"icon icon-print printLaporan\"data-oid='"+noSptpd+"'></i> Cetak "+data.get("TYPELAPORANNAMA")+"</a>\n" +
                        "        </li>\n";
                    //}
//                }else{
//                    button +=  "" +
//                    "        <li>"+
//                    "            <a role=\"menuitem\" tabindex=\"-1\" style=\"cursor:pointer\">\n" +
//                    "                <i class=\"icon icon-print\"></i>Id Ketetapan Tidak Sesuai</a>\n" +
//                    "        </li>\n" ;
//                }
             if(statusReks == AppSetting.JNS_PERMOHONAN_BELUM){
                button +=  "" +
                            "        <li class = 'printPemberitahuan' "+
                            "        data-oid='"+kodeEsptpd+"' >"+
                            "            <a role=\"menuitem\" tabindex=\"-1\" class='btn btn-outline-success' style=\"cursor:pointer;border:none;width:100%\">\n" +
                            "                <i class=\"icon icon-print\"></i> Pemberitahuan</a>\n" +
                            "        </li>\n" ;
                button +=  "" +
                "        <li class = 'printPemberitahuanEmail' "+
                "        data-email='"+data.get("EMAIL")+"'"+
                "        data-oid='"+kodeEsptpd+"' >"+
                "            <a role=\"menuitem\" tabindex=\"-1\" class='btn btn-outline-success' style=\"cursor:pointer;border:none;width:100%\">\n" +
                "                <i class=\"icon icon-print\"></i>Pemberitahuan Email</a>\n" +
                "        </li>\n" ;
            }
            button += "</ul></div>" ;
            
            button += 
                    "<div class=\"dropdown\" style=\"float: left;margin-left: 2px;\">\n" +
                        "<button class=\"btn btn-primary btn-sm dropdown-toggle\" type=\"button\" id=\"menu1\" data-toggle=\"dropdown\" data-masa-pajak=\"\" data-tahun-pajak=\"\" data-npwpd=\"\" data-idbadan=\"\" data-kategori=\"404\" data-approot=\"/dTaxintegration\" data-lampiran=\"1\" role=\"presentation\">\n" +
                            "Action"+
                        "</button>\n"+
                        "<ul class=\"dropdown-menu \" role=\"menu\" aria-labelledby=\"menu1\" style=\"position: absolute;margin-top: -50%;margin-left: -288%;\">\n";
            
            button +=       "<li>";
            if(data.get("TGLTRANSAKSI").equals("")){
            button +=           "<button "+btnStlye+" data-jenis='"+data.get("TYPEPAJAK")+"' type='button' class='btn btn-sm btn-danger btnHapusLaporan' value='"+data.get("KODEESPTPD")+ "' style='margin-left:10px;' >Hapus</button>";
            }
            button +=       "</li>";
            
            button +=       "<li>"+
                                "<button "+btnStlye+" value='"+data.get("REKMAINSKPD")+"' class='btn btn-sm btn-warning btneditpelaporan' id='btneditpelaporan' type='button'>Edit</button>\n"+
                            "</li>\n" ;
            
            button +=       "<li>"+
                                "<button "+btnStlye+" value='"+data.get("REKMAINSKPD")+"' class='btn btn-sm btn-secondary detailTagihan' id='detailTagihan' type='button'>Detail</button>\n"+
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
        if (iCommand==Command.LOAD){
            int table = Integer.parseInt(request.getParameter("table"));
            if (table==1){
                //load all tagihan 
                JSONObject result = new JSONObject();
                String user = request.getParameter("user");

                result = listReklame(request, response,user);
                response.setContentType("application/json");
                response.setHeader("Cache-Control", "no-store");
                PrintWriter out = response.getWriter();
                out.print(result);
            }else if (table==2){
                //detail tagihan
                JSONObject result = new JSONObject();
                String user = request.getParameter("user");

                try {
                    result = getDetailTagihan(request, response,user);
                } catch (JSONException ex) {
                    Logger.getLogger(listReklameAjax.class.getName()).log(Level.SEVERE, null, ex);
                }
                response.setContentType("application/json");
                response.setHeader("Cache-Control", "no-store");
                PrintWriter out = response.getWriter();
                out.print(result);
            }else if (table==3){
                //belum bayar
                JSONObject result = new JSONObject();
                String user = request.getParameter("user");

                result = listRekBlmBayar(request, response,user);
                response.setContentType("application/json");
                response.setHeader("Cache-Control", "no-store");
                PrintWriter out = response.getWriter();
                out.print(result);
            }else if (table==4){
                //sudah bayar
                JSONObject result = new JSONObject();
                String user = request.getParameter("user");

                result = listRekSdhBayar(request, response,user);
                response.setContentType("application/json");
                response.setHeader("Cache-Control", "no-store");
                PrintWriter out = response.getWriter();
                out.print(result);
            }else if (table==5){
                //pen dimuka
                JSONObject result = new JSONObject();
                String user = request.getParameter("user");

                result = listPenDimuka(request, response,user);
                response.setContentType("application/json");
                response.setHeader("Cache-Control", "no-store");
                PrintWriter out = response.getWriter();
                out.print(result);
            }else if (table==6){
                //pen dimuka
                JSONObject result = new JSONObject();
                String user = request.getParameter("user");

                result = listRekJthTempo(request, response,user);
                response.setContentType("application/json");
                response.setHeader("Cache-Control", "no-store");
                PrintWriter out = response.getWriter();
                out.print(result);
            }else if (table==7){
                //History Reklame
                JSONObject result = new JSONObject();
                String user = request.getParameter("user");

                result = ListHsitoryReklame(request, response,user);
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

